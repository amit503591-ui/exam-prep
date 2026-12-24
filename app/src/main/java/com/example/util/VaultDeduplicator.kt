package com.example.util

import androidx.room.withTransaction
import com.example.data.local.AppDatabase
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
    val completedAtMillis: Long = System.currentTimeMillis()
) {
    fun summaryText(isHindi: Boolean): String {
        val topCats = breakdownByCategory.entries
            .sortedByDescending { it.value }
            .take(4)
            .joinToString(", ") { "${it.key}: ${it.value}" }
        return if (isHindi) {
            if (duplicatesRemoved > 0) {
                "$totalScanned कार्ड जाँचे गए · $duplicatesRemoved डुप्लीकेट हटाए गए · $uniqueCount यूनिक बचे" +
                    if (topCats.isNotEmpty()) " ($topCats)" else ""
            } else {
                "$totalScanned कार्ड जाँचे गए · 0 डुप्लीकेट मिले · सभी $uniqueCount कार्ड 100% यूनिक हैं!"
            }
        } else {
            if (duplicatesRemoved > 0) {
                "Scanned $totalScanned cards · Removed $duplicatesRemoved duplicates · $uniqueCount unique kept" +
                    if (topCats.isNotEmpty()) " ($topCats)" else ""
            } else {
                "Scanned $totalScanned cards · 0 duplicates found · All $uniqueCount cards are 100% unique!"
            }
        }
    }
}

/**
 * Low-memory paged duplicate auditor & cleaner for the offline Study Vault.
 * Uses compact 64-bit SHA-256 content hashes over (category + normalized body text)
 * with trailing synthetic suffixes like "(#12)" or "#12" stripped so near-exact
 * repeated templates are detected accurately without loading all rows into RAM.
 */
object VaultDeduplicator {
    private val trailingCopyNumberRegex = Regex("""\s*\(#\d+\)\s*$|\s+#\d+\s*$""")
    private val multiSpaceRegex = Regex("""\s+""")

    suspend fun auditAndDeduplicateVault(
        database: AppDatabase,
        libraryDao: StudyLibraryDao,
        pageSize: Int = 2500
    ): DuplicateAuditReport = withContext(Dispatchers.IO) {
        val seenHashes = HashMap<Long, String>(120_000)
        val idsToDelete = ArrayList<String>(2048)
        val categoryDupCounts = HashMap<String, Int>()

        var offset = 0
        var totalScanned = 0

        while (true) {
            val page = libraryDao.getVaultFingerprintPage(offset = offset, limit = pageSize)
            if (page.isEmpty()) break

            for (row in page) {
                totalScanned++
                val key = fingerprint(row.boardOrUniv, row.bodyEn)
                val existingId = seenHashes[key]
                if (existingId == null) {
                    seenHashes[key] = row.id
                } else {
                    // Preserve bookmarked entries whenever possible; otherwise keep the first seen id
                    if (row.isBookmarked) {
                        idsToDelete.add(existingId)
                        seenHashes[key] = row.id
                    } else {
                        idsToDelete.add(row.id)
                    }
                    categoryDupCounts[row.boardOrUniv] = (categoryDupCounts[row.boardOrUniv] ?: 0) + 1
                }
            }

            if (page.size < pageSize) break
            offset += pageSize
        }

        // Delete duplicates in safe SQLite bind-parameter chunks (<= 500 IDs per statement)
        if (idsToDelete.isNotEmpty()) {
            idsToDelete.chunked(400).forEach { chunk ->
                database.withTransaction {
                    libraryDao.deleteByIds(chunk)
                }
            }
        }

        val uniqueRemaining = (totalScanned - idsToDelete.size).coerceAtLeast(0)
        DuplicateAuditReport(
            totalScanned = totalScanned,
            uniqueCount = uniqueRemaining,
            duplicatesRemoved = idsToDelete.size,
            breakdownByCategory = categoryDupCounts
        )
    }

    private fun fingerprint(category: String, bodyEn: String): Long {
        val cleaned = bodyEn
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
