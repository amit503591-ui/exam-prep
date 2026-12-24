package com.example.util

import androidx.room.withTransaction
import com.example.data.local.AppDatabase
import com.example.data.local.SimpleFingerprintRow
import com.example.data.local.StudyLibraryDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.security.MessageDigest
import java.util.Locale

data class DuplicateAuditReport(
    val totalScanned: Int,
    val uniqueCount: Int,
    val duplicatesRemoved: Int,
    val breakdownByCategory: Map<String, Int> = emptyMap(),
    val tableBreakdown: Map<String, Pair<Int, Int>> = emptyMap(), // table -> (scanned, removed)
    val completedAtMillis: Long = System.currentTimeMillis()
) {
    fun summaryText(isHindi: Boolean): String {
        val topTables = tableBreakdown.entries
            .filter { it.value.second > 0 }
            .sortedByDescending { it.value.second }
            .take(4)
            .joinToString(", ") { "${it.key}: -${it.value.second}" }
        val tableCount = tableBreakdown.size
        return if (isHindi) {
            if (duplicatesRemoved > 0) {
                "$tableCount तालिकाओं में $totalScanned रिकॉर्ड जाँचे गए · $duplicatesRemoved डुप्लीकेट हटाए गए · $uniqueCount यूनिक बचे" +
                    if (topTables.isNotEmpty()) " ($topTables)" else ""
            } else {
                "$tableCount तालिकाओं में $totalScanned रिकॉर्ड जाँचे गए · 0 डुप्लीकेट मिले · पूरा डेटाबेस 100% यूनिक है!"
            }
        } else {
            if (duplicatesRemoved > 0) {
                "Scanned $totalScanned items across $tableCount tables · Removed $duplicatesRemoved duplicates · $uniqueCount unique kept" +
                    if (topTables.isNotEmpty()) " ($topTables)" else ""
            } else {
                "Scanned $totalScanned items across $tableCount tables · 0 duplicates found · All $uniqueCount items are 100% unique!"
            }
        }
    }
}

/**
 * Full multi-table duplicate auditor & cleaner covering ALL offline tables:
 * study_library_items (VAULT, SCHOOL, COURSE, QUOTE, ALMANAC, TRICK),
 * current_affairs, static_gk, science_notes, math_formulas,
 * state_exam_notes, job_vacancies, and paper_questions.
 */
object VaultDeduplicator {
    private val trailingCopyNumberRegex = Regex("""\s*\(#\d+\)\s*$|\s+#\d+\s*$""")
    private val multiSpaceRegex = Regex("""\s+""")

    suspend fun auditAndDeduplicateVault(
        database: AppDatabase,
        libraryDao: StudyLibraryDao,
        pageSize: Int = 2500
    ): DuplicateAuditReport = withContext(Dispatchers.IO) {
        val categoryDupCounts = HashMap<String, Int>()
        val tableStats = LinkedHashMap<String, Pair<Int, Int>>()

        var grandScanned = 0
        var grandRemoved = 0

        // 1. Paged scan over ALL hub types in study_library_items
        val seenLib = HashMap<Long, String>(120_000)
        val libToDelete = ArrayList<String>(2048)
        var offset = 0
        var libScanned = 0
        while (true) {
            val page = libraryDao.getVaultFingerprintPage(offset = offset, limit = pageSize)
            if (page.isEmpty()) break
            for (row in page) {
                libScanned++
                val key = fingerprint("${row.hubType}|${row.boardOrUniv}", row.bodyEn)
                val existingId = seenLib[key]
                if (existingId == null) {
                    seenLib[key] = row.id
                } else {
                    if (row.isBookmarked) {
                        libToDelete.add(existingId)
                        seenLib[key] = row.id
                    } else {
                        libToDelete.add(row.id)
                    }
                    val cat = "${row.hubType}:${row.boardOrUniv}"
                    categoryDupCounts[cat] = (categoryDupCounts[cat] ?: 0) + 1
                }
            }
            if (page.size < pageSize) break
            offset += pageSize
        }
        if (libToDelete.isNotEmpty()) {
            libToDelete.chunked(400).forEach { chunk ->
                database.withTransaction { libraryDao.deleteByIds(chunk) }
            }
        }
        tableStats["Library"] = libScanned to libToDelete.size
        grandScanned += libScanned
        grandRemoved += libToDelete.size

        // 2. Scan earlier seeded tables
        suspend fun scanSimple(
            tableName: String,
            rows: List<SimpleFingerprintRow>,
            deleteBlock: suspend (List<String>) -> Unit
        ) {
            val seen = HashMap<Long, String>(rows.size + 16)
            val dups = ArrayList<String>()
            for (row in rows) {
                val key = fingerprint(row.label, row.body)
                val existingId = seen[key]
                if (existingId == null) {
                    seen[key] = row.id
                } else {
                    if (row.isBookmarked) {
                        dups.add(existingId)
                        seen[key] = row.id
                    } else {
                        dups.add(row.id)
                    }
                    categoryDupCounts[tableName] = (categoryDupCounts[tableName] ?: 0) + 1
                }
            }
            if (dups.isNotEmpty()) {
                dups.chunked(400).forEach { chunk ->
                    database.withTransaction { deleteBlock(chunk) }
                }
            }
            tableStats[tableName] = rows.size to dups.size
            grandScanned += rows.size
            grandRemoved += dups.size
        }

        scanSimple("Affairs", database.currentAffairDao().getAllFingerprints()) {
            database.currentAffairDao().deleteByIds(it)
        }
        scanSimple("Static GK", database.staticGkDao().getAllFingerprints()) {
            database.staticGkDao().deleteByIds(it)
        }
        scanSimple("Science", database.scienceNoteDao().getAllFingerprints()) {
            database.scienceNoteDao().deleteByIds(it)
        }
        scanSimple("Maths", database.mathFormulaDao().getAllFingerprints()) {
            database.mathFormulaDao().deleteByIds(it)
        }
        scanSimple("State/Grammar", database.stateExamNoteDao().getAllFingerprints()) {
            database.stateExamNoteDao().deleteByIds(it)
        }
        scanSimple("Govt Jobs", database.jobVacancyDao().getAllFingerprints()) {
            database.jobVacancyDao().deleteByIds(it)
        }
        scanSimple("MCQs", database.questionPaperDao().getQuestionFingerprints()) {
            database.questionPaperDao().deleteQuestionsByIds(it)
        }

        DuplicateAuditReport(
            totalScanned = grandScanned,
            uniqueCount = (grandScanned - grandRemoved).coerceAtLeast(0),
            duplicatesRemoved = grandRemoved,
            breakdownByCategory = categoryDupCounts,
            tableBreakdown = tableStats
        )
    }

    private fun fingerprint(category: String, bodyText: String): Long {
        val cleaned = bodyText
            .lowercase(Locale.US)
            .replace(trailingCopyNumberRegex, "")
            .replace(multiSpaceRegex, " ")
            .trim()
        val payload = "${category.lowercase(Locale.US)}|$cleaned"
        val digest = MessageDigest.getInstance("SHA-256").digest(payload.toByteArray(Charsets.UTF_8))
        var hash = 0L
        for (i in 0 until 8) {
            hash = (hash shl 8) or (digest[i].toLong() and 0xFFL)
        }
        return hash
    }
}
