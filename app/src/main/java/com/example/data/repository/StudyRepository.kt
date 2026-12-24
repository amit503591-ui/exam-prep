package com.example.data.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.data.local.AppDatabase
import com.example.data.local.AttemptHistoryEntity
import com.example.data.local.BookmarkedMcqEntity
import com.example.data.local.CurrentAffairEntity
import com.example.data.local.CustomCardEntity
import com.example.data.local.FlashcardReviewEntity
import com.example.data.local.MathFormulaEntity
import com.example.data.local.MistakeQuestionEntity
import com.example.data.local.PaperQuestionEntity
import com.example.data.local.PersonalNoteEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.QuestionPaperEntity
import com.example.data.local.QuestionTelemetryEntity
import com.example.data.local.ScienceNoteEntity
import com.example.data.local.SeedAdvancedTopics
import com.example.data.local.SeedComputerInstructor
import com.example.data.local.SeedCurrentAffairs
import com.example.data.local.SeedDeepFacts
import com.example.data.local.SeedExamplesAndSolutions
import com.example.data.local.SeedExpandedContent
import com.example.data.local.SeedExpandedPapers
import com.example.data.local.SeedGrammarAndSyllabus
import com.example.data.local.SeedMathsAndPapers
import com.example.data.local.SeedMockTests
import com.example.data.local.SeedRajasthanAndGrammar
import com.example.data.local.SeedStateExams
import com.example.data.local.SeedStaticAndScience
import com.example.data.local.StateExamNoteEntity
import com.example.data.local.StaticGkEntity
import com.example.data.local.StudyFolderItemEntity
import com.example.data.local.StudySessionEntity
import com.example.data.local.SyllabusItemEntity
import androidx.room.withTransaction
import com.example.data.local.ClassLibrarySeed
import com.example.data.local.CourseSyllabusSeed
import com.example.data.local.JobVacancyEntity
import com.example.data.local.LibraryCounts
import com.example.data.local.MegaFiftyKExpansionSeed
import com.example.data.local.MegaKnowledgeVaultSeed
import com.example.data.local.MegaSeedAffairsAndMcqs
import com.example.data.local.MegaSeedGk
import com.example.data.local.MegaSeedScienceAndMaths
import com.example.data.local.MegaSeedStateAndGrammar
import com.example.data.local.QuotesAndAlmanacSeed
import com.example.data.local.SeedJobVacancies
import com.example.data.local.StudyLibraryEntity
import com.example.data.remote.RssNewsFetcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

data class SyncOutcome(
    val success: Boolean,
    val newCount: Int,
    val message: String
)

class StudyRepository(
    private val context: Context,
    private val database: AppDatabase,
    private val preferencesManager: PreferencesManager,
    private val rssNewsFetcher: RssNewsFetcher = RssNewsFetcher()
) {
    private val affairDao = database.currentAffairDao()
    private val gkDao = database.staticGkDao()
    private val scienceDao = database.scienceNoteDao()
    private val mathDao = database.mathFormulaDao()
    private val stateExamDao = database.stateExamNoteDao()
    private val paperDao = database.questionPaperDao()
    private val mistakeDao = database.mistakeDao()
    private val attemptHistoryDao = database.attemptHistoryDao()
    private val noteDao = database.personalNoteDao()
    private val flashcardReviewDao = database.flashcardReviewDao()
    private val folderDao = database.studyFolderDao()
    private val syllabusDao = database.syllabusDao()
    private val sessionDao = database.studySessionDao()
    private val bookmarkedMcqDao = database.bookmarkedMcqDao()
    private val customCardDao = database.customCardDao()
    private val telemetryDao = database.questionTelemetryDao()
    private val jobVacancyDao = database.jobVacancyDao()
    private val libraryDao = database.studyLibraryDao()

    val feedSources get() = rssNewsFetcher.sources
    val libraryBookmarkCount: Flow<Int> = libraryDao.observeBookmarkCount()
    val bookmarkedLibraryItems: Flow<List<StudyLibraryEntity>> = libraryDao.observeBookmarked()

    val currentAffairs: Flow<List<CurrentAffairEntity>> = affairDao.observeAll()
    val staticGk: Flow<List<StaticGkEntity>> = gkDao.observeAll()
    val scienceNotes: Flow<List<ScienceNoteEntity>> = scienceDao.observeAll()
    val mathFormulas: Flow<List<MathFormulaEntity>> = mathDao.observeAll()
    val stateExamNotes: Flow<List<StateExamNoteEntity>> = stateExamDao.observeAll()
    val questionPapers: Flow<List<QuestionPaperEntity>> = paperDao.observeAllPapers()
    val mistakes: Flow<List<MistakeQuestionEntity>> = mistakeDao.observeAll()
    val attemptHistory: Flow<List<AttemptHistoryEntity>> = attemptHistoryDao.observeRecent()
    val personalNotes: Flow<List<PersonalNoteEntity>> = noteDao.observeAll()
    val flashcardReviews: Flow<List<FlashcardReviewEntity>> = flashcardReviewDao.observeAll()
    val folderItems: Flow<List<StudyFolderItemEntity>> = folderDao.observeAll()
    val syllabusItems: Flow<List<SyllabusItemEntity>> = syllabusDao.observeAll()
    val studySessions: Flow<List<StudySessionEntity>> = sessionDao.observeRecent()
    val bookmarkedMcqs: Flow<List<BookmarkedMcqEntity>> = bookmarkedMcqDao.observeAll()
    val customCards: Flow<List<CustomCardEntity>> = customCardDao.observeAll()
    val questionTelemetry: Flow<List<QuestionTelemetryEntity>> = telemetryDao.observeRecent()
    val jobVacancies: Flow<List<JobVacancyEntity>> = jobVacancyDao.observeAll()

    suspend fun getLibraryCounts(): LibraryCounts = withContext(Dispatchers.IO) {
        val school = libraryDao.countByHub("SCHOOL")
        val course = libraryDao.countByHub("COURSE")
        val quote = libraryDao.countByHub("QUOTE")
        val almanac = libraryDao.countByHub("ALMANAC")
        val vault = libraryDao.countByHub("VAULT")
        val tricks = libraryDao.countByHub("TRICK")
        LibraryCounts(school, course, quote, almanac, vault, tricks, school + course + quote + almanac + vault + tricks)
    }

    suspend fun queryLibrary(
        hubType: String,
        boardOrUniv: String = "All",
        levelOrClass: String = "All",
        streamOrBranch: String = "All",
        query: String = "",
        bookmarkedOnly: Boolean = false,
        limit: Int = 100
    ): List<StudyLibraryEntity> = withContext(Dispatchers.IO) {
        libraryDao.queryItems(hubType, boardOrUniv, levelOrClass, streamOrBranch, query.trim(), bookmarkedOnly, limit)
    }

    suspend fun getAllQuotes(): List<StudyLibraryEntity> = withContext(Dispatchers.IO) {
        libraryDao.getAllQuotes()
    }

    suspend fun getAlmanacForDate(monthShort: String, dayStr: String): List<StudyLibraryEntity> =
        withContext(Dispatchers.IO) { libraryDao.getAlmanacForDate(monthShort, dayStr) }

    suspend fun getAlmanacByMonth(monthShort: String): List<StudyLibraryEntity> =
        withContext(Dispatchers.IO) { libraryDao.getAlmanacByMonth(monthShort) }

    suspend fun toggleLibraryBookmark(id: String, current: Boolean) {
        libraryDao.setBookmarked(id, !current)
    }

    suspend fun getQuestions(paperId: String): List<PaperQuestionEntity> =
        paperDao.getQuestionsForPaper(paperId)

    suspend fun getAllQuestions(): List<PaperQuestionEntity> =
        withContext(Dispatchers.IO) { paperDao.getAllQuestions() }

    suspend fun seedIfNeeded() = withContext(Dispatchers.IO) {
        database.withTransaction {
            if (affairDao.count() == 0) {
                affairDao.insertAllIgnore(SeedCurrentAffairs.items())
            }
            if (gkDao.count() == 0) {
                gkDao.insertAllIgnore(SeedStaticAndScience.staticGkItems())
            }
            if (scienceDao.count() == 0) {
                scienceDao.insertAllIgnore(SeedStaticAndScience.scienceItems())
            }
            if (mathDao.count() == 0) {
                mathDao.insertAllIgnore(SeedMathsAndPapers.mathFormulas())
            }
            if (stateExamDao.count() == 0) {
                stateExamDao.insertAllIgnore(SeedStateExams.items())
            }
            if (paperDao.count() == 0) {
                paperDao.insertPapersIgnore(SeedMathsAndPapers.questionPapers())
                paperDao.insertQuestionsIgnore(SeedMathsAndPapers.paperQuestions())
            }
            if (paperDao.mockTestCount() == 0) {
                paperDao.insertPapersIgnore(SeedMockTests.mockPapersAndExtraStatePapers())
                paperDao.insertQuestionsIgnore(SeedMockTests.mockQuestions())
            }

            // Fast count-guarded baseline + advanced expansion packs (avoids redundant writes on repeat launches)
            if (stateExamDao.count() < 200) {
                stateExamDao.insertAllIgnore(SeedComputerInstructor.notes())
                stateExamDao.insertAllIgnore(SeedExpandedContent.rpscCiExtraNotes())
                stateExamDao.insertAllIgnore(SeedDeepFacts.rpscCiDeepFacts())
                stateExamDao.insertAllIgnore(SeedRajasthanAndGrammar.rajasthanStaticGk())
                stateExamDao.insertAllIgnore(SeedRajasthanAndGrammar.hindiGrammar())
                stateExamDao.insertAllIgnore(SeedRajasthanAndGrammar.englishGrammar())
                stateExamDao.insertAllIgnore(SeedExamplesAndSolutions.rpscCiSolvedExamples())
                stateExamDao.insertAllIgnore(SeedExamplesAndSolutions.grammarSolvedExamples())
                stateExamDao.insertAllIgnore(SeedAdvancedTopics.extraStateAndRpscNotes())
                stateExamDao.insertAllIgnore(MegaSeedStateAndGrammar.items())
            }
            if (gkDao.count() < 180) {
                gkDao.insertAllIgnore(SeedExpandedContent.extraStaticGk())
                gkDao.insertAllIgnore(SeedDeepFacts.staticGkDeepFacts())
                gkDao.insertAllIgnore(SeedAdvancedTopics.extraStaticGk())
                gkDao.insertAllIgnore(MegaSeedGk.items())
            }
            if (scienceDao.count() < 100) {
                scienceDao.insertAllIgnore(SeedExpandedContent.extraScience())
                scienceDao.insertAllIgnore(SeedDeepFacts.scienceDeepFacts())
                scienceDao.insertAllIgnore(SeedExamplesAndSolutions.scienceSolvedExamples())
                scienceDao.insertAllIgnore(SeedAdvancedTopics.extraScience())
                scienceDao.insertAllIgnore(MegaSeedScienceAndMaths.scienceNotes())
            }
            if (mathDao.count() < 90) {
                mathDao.insertAllIgnore(SeedExpandedContent.extraMathFormulas())
                mathDao.insertAllIgnore(SeedExamplesAndSolutions.mathsAndReasoningSolved())
                mathDao.insertAllIgnore(SeedAdvancedTopics.extraMathFormulas())
                mathDao.insertAllIgnore(MegaSeedScienceAndMaths.mathFormulas())
            }
            if (affairDao.count() < 130) {
                affairDao.insertAllIgnore(SeedDeepFacts.currentAffairsFactDigests())
                affairDao.insertAllIgnore(MegaSeedAffairsAndMcqs.currentAffairs())
            }
            if (syllabusDao.count() < 20) {
                syllabusDao.insertAllIgnore(SeedGrammarAndSyllabus.syllabusItems())
                syllabusDao.insertAllIgnore(SeedAdvancedTopics.extraSyllabusItems())
            }
            if (paperDao.questionCount() < 220) {
                paperDao.insertPapersIgnore(listOf(SeedComputerInstructor.mockPaper()))
                paperDao.insertQuestionsIgnore(SeedComputerInstructor.mockQuestions())
                paperDao.insertPapersIgnore(SeedExpandedPapers.papers())
                paperDao.insertQuestionsIgnore(SeedExpandedPapers.questions())
                paperDao.insertPapersIgnore(
                    listOf(
                        SeedGrammarAndSyllabus.hindiGrammarQuizPaper(),
                        SeedGrammarAndSyllabus.englishGrammarQuizPaper(),
                        SeedAdvancedTopics.grandRevisionPaper()
                    )
                )
                paperDao.insertQuestionsIgnore(SeedGrammarAndSyllabus.hindiGrammarQuizQuestions())
                paperDao.insertQuestionsIgnore(SeedGrammarAndSyllabus.englishGrammarQuizQuestions())
                paperDao.insertQuestionsIgnore(SeedAdvancedTopics.grandRevisionQuestions())
                val (megaPapers, megaQuestions) = MegaSeedAffairsAndMcqs.papersAndQuestions()
                paperDao.insertPapersIgnore(megaPapers)
                paperDao.insertQuestionsIgnore(megaQuestions)
            }
            if (jobVacancyDao.count() == 0) {
                jobVacancyDao.insertAllIgnore(SeedJobVacancies.items())
            }
        }
    }

    /** Seeds the 10,000+ offline study library asynchronously in fast indexed chunks without blocking launch. */
    suspend fun seedHeavyLibraryIfNeeded(): LibraryCounts = withContext(Dispatchers.IO) {
        if (libraryDao.countByHub("SCHOOL") < 500) {
            database.withTransaction {
                ClassLibrarySeed.items().chunked(400).forEach { libraryDao.insertAllIgnore(it) }
            }
        }
        if (libraryDao.countByHub("COURSE") < 150) {
            database.withTransaction {
                CourseSyllabusSeed.items().chunked(400).forEach { libraryDao.insertAllIgnore(it) }
            }
        }
        if (libraryDao.countByHub("QUOTE") < 60) {
            database.withTransaction {
                libraryDao.insertAllIgnore(QuotesAndAlmanacSeed.quoteItems())
            }
        }
        if (libraryDao.countByHub("ALMANAC") < 80) {
            database.withTransaction {
                libraryDao.insertAllIgnore(QuotesAndAlmanacSeed.almanacItems())
            }
        }
        if (libraryDao.countByHub("VAULT") < 8000) {
            val allVault = MegaKnowledgeVaultSeed.items()
            allVault.chunked(600).forEach { chunk ->
                database.withTransaction {
                    libraryDao.insertAllIgnore(chunk)
                }
            }
        }
        if (libraryDao.countByHub("TRICK") < 60) {
            database.withTransaction {
                libraryDao.insertAllIgnore(com.example.data.local.ShortTricksSeed.items())
            }
        }
        getLibraryCounts()
    }

    /**
     * Seeds the 51,500+ additional unique bilingual (EN+HI) vault records in
     * streamed 1,500-row SQLite transactions so memory stays flat and repeat
     * launches return immediately once count >= 58,000.
     */
    suspend fun seedFiftyKVaultIfNeeded(
        onProgress: (inserted: Int, target: Int) -> Unit
    ): LibraryCounts = withContext(Dispatchers.IO) {
        val current = libraryDao.countByIdPrefix("v50_")
        if (current < 45000) {
            var inserted = 0
            MegaFiftyKExpansionSeed.streamChunks(chunkSize = 1500) { chunk ->
                database.withTransaction {
                    libraryDao.insertAllIgnore(chunk)
                }
                inserted += chunk.size
                onProgress(inserted, MegaFiftyKExpansionSeed.ESTIMATED_TOTAL)
            }
        }
        getLibraryCounts()
    }

    /**
     * Streams the 54,000+ strictly unique bilingual Facts & Important Points pack
     * using its own "f50_" ID-prefix guard so upgrades from v2.0.0 seed reliably.
     */
    suspend fun seedFactsPointsVaultIfNeeded(
        onProgress: (inserted: Int, target: Int) -> Unit
    ): LibraryCounts = withContext(Dispatchers.IO) {
        val existingFacts = libraryDao.countByIdPrefix(com.example.data.local.MegaFactsPointsSeed.ID_PREFIX)
        if (existingFacts < 50000) {
            var inserted = 0
            com.example.data.local.MegaFactsPointsSeed.streamChunks(chunkSize = 1500) { chunk ->
                database.withTransaction {
                    libraryDao.insertAllIgnore(chunk)
                }
                inserted += chunk.size
                onProgress(inserted, com.example.data.local.MegaFactsPointsSeed.ESTIMATED_TOTAL)
            }
        }
        getLibraryCounts()
    }

    suspend fun auditAndDeduplicateVault(): com.example.util.DuplicateAuditReport =
        com.example.util.VaultDeduplicator.auditAndDeduplicateVault(database, libraryDao)

    suspend fun syncDailyAffairs(): SyncOutcome = withContext(Dispatchers.IO) {
        if (!isNetworkAvailable()) {
            return@withContext SyncOutcome(false, 0, "Offline mode — showing cached notes")
        }

        val existingTitles = affairDao.getAllTitles().toSet()
        val result = rssNewsFetcher.fetchDailyOneLiners(existingTitles)
        if (result.fetchedItems.isEmpty()) {
            val msg = if (result.successfulFeeds > 0) {
                "All ${result.successfulFeeds}/${result.totalFeeds} sources checked · ${result.duplicatesRemoved} duplicates skipped"
            } else {
                result.errorMessage ?: "No new headlines reachable right now"
            }
            if (result.successfulFeeds > 0) {
                preferencesManager.recordSync(System.currentTimeMillis(), msg)
            }
            return@withContext SyncOutcome(result.successfulFeeds > 0, 0, msg)
        }

        val insertedIds = affairDao.insertAllIgnore(result.fetchedItems)
        val newCount = insertedIds.count { it != -1L }

        val cutoffCal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -120) }
        val cutoffIso = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cutoffCal.time)
        affairDao.pruneOldLiveItems(cutoffIso)

        val summary = if (newCount > 0) {
            "Synced $newCount unique (${result.successfulFeeds}/${result.totalFeeds} sources, ${result.duplicatesRemoved} duplicates filtered)"
        } else {
            "Up to date (${result.successfulFeeds}/${result.totalFeeds} sources · ${result.duplicatesRemoved} duplicates skipped)"
        }
        preferencesManager.recordSync(System.currentTimeMillis(), summary)
        SyncOutcome(true, newCount, summary)
    }

    fun isNetworkAvailable(): Boolean {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            ?: return false
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    suspend fun toggleAffairBookmark(id: String, bookmarked: Boolean) =
        affairDao.setBookmarked(id, bookmarked)

    suspend fun toggleAffairRead(id: String, read: Boolean) {
        affairDao.setRead(id, read)
        if (read) preferencesManager.recordDailyStudyActivity(incrementRead = true)
    }

    suspend fun toggleGkBookmark(id: String, bookmarked: Boolean) =
        gkDao.setBookmarked(id, bookmarked)

    suspend fun toggleScienceBookmark(id: String, bookmarked: Boolean) =
        scienceDao.setBookmarked(id, bookmarked)

    suspend fun toggleMathBookmark(id: String, bookmarked: Boolean) =
        mathDao.setBookmarked(id, bookmarked)

    suspend fun toggleStateExamBookmark(id: String, bookmarked: Boolean) =
        stateExamDao.setBookmarked(id, bookmarked)

    suspend fun togglePaperDownloaded(paperId: String, downloaded: Boolean) =
        paperDao.setDownloaded(paperId, downloaded)

    suspend fun toggleJobBookmark(id: String, bookmarked: Boolean) =
        jobVacancyDao.setBookmarked(id, bookmarked)

    suspend fun recordPaperAttempt(
        paper: QuestionPaperEntity,
        scoreInt: Int,
        scoreFormatted: String,
        correctCount: Int,
        wrongCount: Int,
        totalQuestions: Int,
        finalScore: Double,
        maxMarks: Double
    ) {
        val isPersistedPaper = !paper.id.startsWith("custom_") &&
            !paper.id.startsWith("daily_quiz_") &&
            !paper.id.startsWith("mistake_drill_")
        if (isPersistedPaper) {
            paperDao.recordAttempt(paper.id, scoreInt, scoreFormatted, System.currentTimeMillis())
        }
        val accuracy = if (correctCount + wrongCount > 0) {
            ((correctCount.toDouble() / (correctCount + wrongCount)) * 100).toInt()
        } else 0

        attemptHistoryDao.insert(
            AttemptHistoryEntity(
                paperId = paper.id,
                paperTitle = paper.title,
                exam = paper.exam,
                isMockTest = paper.isMockTest,
                correctCount = correctCount,
                wrongCount = wrongCount,
                totalQuestions = totalQuestions,
                finalScore = finalScore,
                maxMarks = maxMarks,
                accuracyPercent = accuracy
            )
        )
        preferencesManager.recordDailyStudyActivity(incrementRead = true)
    }

    suspend fun recordMistake(
        question: PaperQuestionEntity,
        sourceTitle: String,
        wrongIndex: Int
    ) {
        val existing = mistakeDao.getById(question.id)
        mistakeDao.upsert(
            MistakeQuestionEntity(
                id = question.id,
                sourceTitle = sourceTitle,
                subject = question.subject,
                questionText = question.questionText,
                optionA = question.optionA,
                optionB = question.optionB,
                optionC = question.optionC,
                optionD = question.optionD,
                correctIndex = question.correctIndex,
                lastWrongIndex = wrongIndex,
                explanation = question.explanation,
                wrongCount = (existing?.wrongCount ?: 0) + 1,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun removeMistake(id: String) = mistakeDao.deleteById(id)

    suspend fun clearAllMistakes() = mistakeDao.clearAll()

    suspend fun savePersonalNote(itemKey: String, itemTitle: String, text: String) {
        if (text.isBlank()) {
            noteDao.deleteByKey(itemKey)
        } else {
            noteDao.upsert(
                PersonalNoteEntity(
                    itemKey = itemKey,
                    itemTitle = itemTitle,
                    noteText = text.trim(),
                    updatedAtMillis = System.currentTimeMillis()
                )
            )
        }
    }

    /** SM-2 spaced repetition scheduler: quality 1=Again, 3=Hard, 5=Easy */
    suspend fun rateFlashcard(cardId: String, deck: String, quality: Int) {
        val now = System.currentTimeMillis()
        val existing = flashcardReviewDao.getById(cardId)
        val prevReps = existing?.reps ?: 0
        val prevInterval = existing?.intervalDays ?: 0
        val prevEase = existing?.easeFactor ?: 2.5
        val prevLapses = existing?.lapses ?: 0

        val newReps: Int
        val newIntervalDays: Int
        val nextReviewMillis: Long
        val newLapses: Int
        var newEase = prevEase

        when (quality) {
            1 -> { // Again: repeat in 10 minutes
                newReps = 0
                newIntervalDays = 0
                newLapses = prevLapses + 1
                newEase = (prevEase - 0.2).coerceAtLeast(1.3)
                nextReviewMillis = now + 10L * 60L * 1000L
            }
            3 -> { // Hard: cautious growth
                newReps = prevReps + 1
                newLapses = prevLapses
                newIntervalDays = when (prevReps) {
                    0 -> 1
                    1 -> 2
                    else -> (prevInterval * 1.2).toInt().coerceAtLeast(prevInterval + 1)
                }
                newEase = (prevEase - 0.14).coerceAtLeast(1.3)
                nextReviewMillis = now + newIntervalDays.toLong() * 86_400_000L
            }
            else -> { // Easy (5): strong growth
                newReps = prevReps + 1
                newLapses = prevLapses
                newIntervalDays = when (prevReps) {
                    0 -> 4
                    1 -> 8
                    else -> (prevInterval * prevEase * 1.2).toInt().coerceAtLeast(prevInterval + 3)
                }
                newEase = (prevEase + 0.15).coerceAtMost(3.0)
                nextReviewMillis = now + newIntervalDays.toLong() * 86_400_000L
            }
        }

        flashcardReviewDao.upsert(
            FlashcardReviewEntity(
                cardId = cardId,
                deck = deck,
                reps = newReps,
                intervalDays = newIntervalDays,
                easeFactor = newEase,
                lapses = newLapses,
                nextReviewMillis = nextReviewMillis,
                lastReviewedMillis = now
            )
        )
        preferencesManager.recordDailyStudyActivity(incrementRead = false)
    }

    suspend fun assignToFolder(
        folderName: String,
        itemKey: String,
        itemTitle: String,
        itemBadge: String
    ) {
        val clean = folderName.trim()
        if (clean.isEmpty()) return
        folderDao.upsert(
            StudyFolderItemEntity(
                id = "$clean::$itemKey",
                folderName = clean,
                itemKey = itemKey,
                itemTitle = itemTitle,
                itemBadge = itemBadge,
                createdAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun removeFromFolder(folderName: String, itemKey: String) {
        folderDao.deleteFromFolder(folderName, itemKey)
    }

    suspend fun toggleSyllabusItem(itemId: String, completed: Boolean) {
        syllabusDao.setCompleted(itemId, completed, System.currentTimeMillis())
        if (completed) {
            preferencesManager.recordDailyStudyActivity(incrementRead = false)
        }
    }

    suspend fun logStudySession(subject: String, durationMinutes: Int, mode: String) {
        if (durationMinutes <= 0) return
        sessionDao.insert(
            StudySessionEntity(
                subject = subject,
                durationMinutes = durationMinutes,
                mode = mode,
                timestampMillis = System.currentTimeMillis()
            )
        )
        preferencesManager.recordDailyStudyActivity(incrementRead = false)
    }

    suspend fun toggleBookmarkMcq(question: PaperQuestionEntity, paperTitle: String, save: Boolean) {
        if (save) {
            bookmarkedMcqDao.upsert(
                BookmarkedMcqEntity(
                    questionId = question.id,
                    paperTitle = paperTitle,
                    subject = question.subject,
                    questionText = question.questionText,
                    optionA = question.optionA,
                    optionB = question.optionB,
                    optionC = question.optionC,
                    optionD = question.optionD,
                    correctIndex = question.correctIndex,
                    explanation = question.explanation,
                    savedAtMillis = System.currentTimeMillis()
                )
            )
        } else {
            bookmarkedMcqDao.deleteById(question.id)
        }
    }

    suspend fun removeBookmarkedMcq(questionId: String) {
        bookmarkedMcqDao.deleteById(questionId)
    }

    suspend fun saveCustomCard(card: CustomCardEntity) = customCardDao.upsert(card)

    suspend fun saveCustomCards(cards: List<CustomCardEntity>) {
        if (cards.isNotEmpty()) customCardDao.upsertAll(cards)
    }

    suspend fun deleteCustomCard(id: String) = customCardDao.deleteById(id)

    suspend fun recordQuestionTelemetry(items: List<QuestionTelemetryEntity>) {
        if (items.isNotEmpty()) telemetryDao.insertAll(items)
    }

    suspend fun clearTelemetry() = telemetryDao.clearAll()

    fun buildGrammarQuiz(language: String): Pair<QuestionPaperEntity, List<PaperQuestionEntity>> {
        return if (language.equals("hindi", ignoreCase = true)) {
            SeedGrammarAndSyllabus.hindiGrammarQuizPaper() to SeedGrammarAndSyllabus.hindiGrammarQuizQuestions()
        } else {
            SeedGrammarAndSyllabus.englishGrammarQuizPaper() to SeedGrammarAndSyllabus.englishGrammarQuizQuestions()
        }
    }

    /** Generates a 10-question Auto Daily CA Quiz from cached one-liners! */
    fun buildDailyCurrentAffairsQuiz(affairs: List<CurrentAffairEntity>): Pair<QuestionPaperEntity, List<PaperQuestionEntity>>? {
        if (affairs.size < 4) return null
        val pool = affairs.take(16).shuffled()
        val chosen = pool.take(minOf(10, pool.size))
        val paper = QuestionPaperEntity(
            id = "daily_quiz_ca",
            exam = "Current Affairs",
            title = "Daily 10-Q Current Affairs Quiz",
            year = 2026,
            durationMinutes = chosen.size,
            totalMarks = chosen.size,
            questionCount = chosen.size,
            isMockTest = true,
            marksPerCorrect = 1.0,
            negativeMark = 0.0,
            patternSummary = "+1.0 / 0 · Rapid Daily Recall",
            sectionsSummary = "Generated from cached daily & weekly one-liners"
        )

        val questions = chosen.mapIndexed { idx, item ->
            val askCategory = idx % 2 == 0
            if (askCategory) {
                val allCats = listOf("National", "International", "Economy", "Science & Tech", "Defence", "Environment", "Awards", "Sports")
                val distractors = allCats.filter { it != item.category }.shuffled().take(3)
                val opts = (distractors + item.category).shuffled()
                PaperQuestionEntity(
                    id = "caq_cat_${item.id}",
                    paperId = paper.id,
                    questionNumber = idx + 1,
                    subject = item.category,
                    questionText = "Which exam category best classifies this news update?\n\"${item.title}\"",
                    optionA = opts[0],
                    optionB = opts[1],
                    optionC = opts[2],
                    optionD = opts[3],
                    correctIndex = opts.indexOf(item.category),
                    explanation = "${item.oneLiner}\nDate: ${item.dateIso}"
                )
            } else {
                val distractors = affairs.filter { it.id != item.id && it.dateIso != item.dateIso }
                    .map { it.dateIso }
                    .distinct()
                    .shuffled()
                    .take(3)
                    .toMutableList()
                val fallbackDates = listOf("2026-11-26", "2026-10-31", "2026-12-01", "2025-08-23")
                for (fd in fallbackDates) {
                    if (distractors.size >= 3) break
                    if (fd != item.dateIso && fd !in distractors) distractors.add(fd)
                }
                val opts = (distractors.take(3) + item.dateIso).shuffled()
                PaperQuestionEntity(
                    id = "caq_dt_${item.id}",
                    paperId = paper.id,
                    questionNumber = idx + 1,
                    subject = "CA Dates",
                    questionText = "When was this event recorded in your DailyPulse digest?\n\"${item.title}\"",
                    optionA = opts[0],
                    optionB = opts[1],
                    optionC = opts[2],
                    optionD = opts[3],
                    correctIndex = opts.indexOf(item.dateIso),
                    explanation = "${item.oneLiner}\n(${item.weekLabel})"
                )
            }
        }
        return paper to questions
    }
}
