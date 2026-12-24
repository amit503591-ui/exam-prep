package com.example.ui.state

import com.example.data.local.AttemptHistoryEntity
import com.example.data.local.BookmarkedMcqEntity
import com.example.data.local.CurrentAffairEntity
import com.example.data.local.CustomCardEntity
import com.example.data.local.FlashcardReviewEntity
import com.example.data.local.MathFormulaEntity
import com.example.data.local.MistakeQuestionEntity
import com.example.data.local.PaperQuestionEntity
import com.example.data.local.PersonalNoteEntity
import com.example.data.local.QuestionPaperEntity
import com.example.data.local.QuestionTelemetryEntity
import com.example.data.local.ScienceNoteEntity
import com.example.data.local.StateExamNoteEntity
import com.example.data.local.StaticGkEntity
import com.example.data.local.StudyFolderItemEntity
import com.example.data.local.StudySessionEntity
import com.example.data.local.SyllabusItemEntity
import com.example.data.local.JobVacancyEntity
import com.example.data.local.LibraryCounts
import com.example.data.local.StudyLibraryEntity
import com.example.data.local.UserPreferences
import com.example.util.AppReleaseInfo
import com.example.util.AudioQuizState
import com.example.util.ExamPredictionReport
import com.example.util.ReadingItem
import com.example.util.TtsPlaybackState
import java.io.File

data class AppUpdateUiState(
    val isChecking: Boolean = false,
    val isDownloading: Boolean = false,
    val downloadProgressPct: Int = 0,
    val releaseInfo: AppReleaseInfo? = null,
    val statusMessage: String? = null,
    val downloadedApkFile: File? = null,
    val needsInstallPermission: Boolean = false,
    val showUpdateDialog: Boolean = false
)

enum class AppTab(val label: String) {
    HOME("Home"),
    AFFAIRS("Affairs"),
    STUDY("Study"),
    PAPERS("Tests")
}

enum class AffairPeriod(val label: String) {
    DAILY("Daily"),
    WEEKLY("Weekly"),
    MONTHLY("Monthly"),
    YEARLY("Yearly")
}

enum class StudySection(val label: String) {
    STATIC_GK("Static GA"),
    STATE_EXAMS("State"),
    SCIENCE("Science"),
    MATHS("Maths")
}

enum class PapersMode(val label: String) {
    MOCK_TESTS("Mock Tests"),
    OLD_PAPERS("Old Papers")
}

object StudyFilters {
    val exams = listOf("All", "UPSC", "SSC", "Banking", "Railways", "Defence", "State PSC")
    val categories = listOf(
        "All", "National", "International", "Economy",
        "Science & Tech", "Defence", "Environment", "Awards", "Sports"
    )
    val gkSections = listOf("All", "Polity", "History", "Geography", "Economy", "Organisations", "Culture")
    val scienceBranches = listOf("All", "Physics", "Chemistry", "Biology")
    val mathTopics = listOf("All", "Arithmetic", "Algebra", "Geometry", "Trigonometry", "Mensuration", "Probability")
    val stateNames = listOf(
        "All", "RPSC CI", "Rajasthan GK", "Hindi Grammar", "English Grammar",
        "Uttar Pradesh", "Bihar", "Rajasthan", "Madhya Pradesh",
        "Maharashtra", "West Bengal", "Tamil Nadu", "Karnataka", "Gujarat", "Haryana & Punjab"
    )
    val customMockSubjects = listOf(
        "Polity", "Geography", "History", "Economy", "Science", "Physics",
        "Chemistry", "Biology", "Quant", "Maths", "Reasoning", "UP Special",
        "Rajasthan GK", "Static GK", "Current Affairs",
        "Operating Systems", "DBMS", "SQL", "Networks", "Subnetting",
        "DSA", "OOPs", "Automata", "MS Office", "Pedagogy"
    )
    val defaultStudyFolders = listOf("Last-Minute Revision", "High Priority", "Formula Traps")
}

data class SubjectScore(
    val subject: String,
    val correct: Int,
    val total: Int
)

data class EditingNoteTarget(
    val itemKey: String,
    val itemTitle: String,
    val currentText: String
)

data class ActivePaperSession(
    val paper: QuestionPaperEntity,
    val questions: List<PaperQuestionEntity>,
    val currentIndex: Int = 0,
    val selectedAnswers: Map<String, Int> = emptyMap(),
    val revealedQuestions: Set<String> = emptySet(),
    val flaggedQuestions: Set<String> = emptySet(),
    val questionTimeSeconds: Map<String, Int> = emptyMap(),
    val visitedIndices: Set<Int> = setOf(0),
    val isPaused: Boolean = false,
    val remainingSeconds: Int = paper.durationMinutes * 60,
    val isSubmitted: Boolean = false,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val unattemptedCount: Int = 0,
    val positiveMarks: Double = 0.0,
    val negativePenalty: Double = 0.0,
    val finalScore: Double = 0.0,
    val subjectBreakdown: List<SubjectScore> = emptyList()
)

data class MainUiState(
    val selectedTab: AppTab = AppTab.HOME,
    val showBookmarksAndSettings: Boolean = false,
    val showFlashcards: Boolean = false,
    val showAnalytics: Boolean = false,
    val showGlobalSearch: Boolean = false,
    val showCsTools: Boolean = false,
    val showPlanner: Boolean = false,
    val showOmrReader: Boolean = false,
    val showCustomDecks: Boolean = false,
    val showAudioQuiz: Boolean = false,
    val showDailyPlan: Boolean = false,
    val showJobVacancies: Boolean = false,
    val showSchoolBooks: Boolean = false,
    val showCourseSyllabus: Boolean = false,
    val showQuotesAlmanac: Boolean = false,
    val showVaultBrowser: Boolean = false,
    val showExpectedQuestions: Boolean = false,
    val showShortTricks: Boolean = false,
    val showReadingMode: Boolean = false,
    val showEligibilityMatcher: Boolean = false,
    val showSalaryCalculator: Boolean = false,
    val showDeadlineCalendar: Boolean = false,
    val showTypingTest: Boolean = false,
    val showFactsQuiz: Boolean = false,
    val showCutoffTracker: Boolean = false,
    val showFitnessTracker: Boolean = false,
    val showAiTutor: Boolean = false,
    val showLiveTopicBank: Boolean = false,
    val readingQueue: List<ReadingItem> = emptyList(),
    val readingInitialIndex: Int = 0,
    val isBuildingFiftyK: Boolean = false,
    val fiftyKInserted: Int = 0,
    val fiftyKTarget: Int = 54000,
    val isBuildingFactsVault: Boolean = false,
    val factsInserted: Int = 0,
    val factsTarget: Int = 55000,
    val isAuditingDuplicates: Boolean = false,
    val duplicateAuditSummary: String? = null,
    val duplicateAuditRemoved: Int = 0,
    val shortTricksInitialCategory: String = "All",
    val expectedExamFilter: String = "All",
    val isAnalyzingExpected: Boolean = false,
    val examPredictionReport: ExamPredictionReport? = null,
    val showCustomMockBuilder: Boolean = false,
    val editingNoteTarget: EditingNoteTarget? = null,
    val selectedPeriod: AffairPeriod = AffairPeriod.DAILY,
    val selectedCalendarDate: String? = null,
    val selectedExam: String = "All",
    val selectedCategory: String = "All",
    val searchQuery: String = "",
    val selectedStudySection: StudySection = StudySection.STATIC_GK,
    val selectedGkSection: String = "All",
    val selectedStateFilter: String = "All",
    val selectedScienceBranch: String = "All",
    val selectedMathTopic: String = "All",
    val selectedPapersMode: PapersMode = PapersMode.MOCK_TESTS,
    val selectedPaperExam: String = "All",
    val studySearchQuery: String = "",
    val isSyncing: Boolean = false,
    val statusBannerMessage: String? = null,
    val currentAffairs: List<CurrentAffairEntity> = emptyList(),
    val staticGk: List<StaticGkEntity> = emptyList(),
    val stateExamNotes: List<StateExamNoteEntity> = emptyList(),
    val scienceNotes: List<ScienceNoteEntity> = emptyList(),
    val mathFormulas: List<MathFormulaEntity> = emptyList(),
    val questionPapers: List<QuestionPaperEntity> = emptyList(),
    val mistakes: List<MistakeQuestionEntity> = emptyList(),
    val attemptHistory: List<AttemptHistoryEntity> = emptyList(),
    val personalNotes: Map<String, PersonalNoteEntity> = emptyMap(),
    val flashcardReviews: Map<String, FlashcardReviewEntity> = emptyMap(),
    val folderItems: List<StudyFolderItemEntity> = emptyList(),
    val syllabusItems: List<SyllabusItemEntity> = emptyList(),
    val studySessions: List<StudySessionEntity> = emptyList(),
    val bookmarkedMcqs: Map<String, BookmarkedMcqEntity> = emptyMap(),
    val customCards: List<CustomCardEntity> = emptyList(),
    val questionTelemetry: List<QuestionTelemetryEntity> = emptyList(),
    val jobVacancies: List<JobVacancyEntity> = emptyList(),
    val libraryCounts: LibraryCounts = LibraryCounts(),
    val libraryBookmarkCount: Int = 0,
    val dailyQuote: StudyLibraryEntity? = null,
    val todayAlmanacItems: List<StudyLibraryEntity> = emptyList(),
    val feedSourceNames: List<String> = emptyList(),
    val activePaperSession: ActivePaperSession? = null,
    val preferences: UserPreferences = UserPreferences(),
    val ttsState: TtsPlaybackState = TtsPlaybackState(),
    val audioQuizState: AudioQuizState = AudioQuizState(),
    val updateState: AppUpdateUiState = AppUpdateUiState(),
    val isOffline: Boolean = false
) {
    val totalBookmarks: Int
        get() = currentAffairs.count { it.isBookmarked } +
            staticGk.count { it.isBookmarked } +
            stateExamNotes.count { it.isBookmarked } +
            scienceNotes.count { it.isBookmarked } +
            mathFormulas.count { it.isBookmarked } +
            jobVacancies.count { it.isBookmarked } +
            libraryBookmarkCount +
            bookmarkedMcqs.size

    val activeJobsCount: Int
        get() = jobVacancies.count { it.status == "Active" || it.status == "Closing Soon" }

    val totalVaultItems: Int
        get() = currentAffairs.size + staticGk.size + stateExamNotes.size +
            scienceNotes.size + mathFormulas.size + jobVacancies.size +
            questionPapers.sumOf { it.questionCount } +
            libraryCounts.totalCount

    val customFolders: List<String>
        get() = (StudyFilters.defaultStudyFolders + folderItems.map { it.folderName }).distinct()

    val dueFlashcardCount: Int
        get() {
            val now = System.currentTimeMillis()
            return flashcardReviews.values.count { it.nextReviewMillis <= now }
        }

    val readAffairsCount: Int
        get() = currentAffairs.count { it.isRead }

    val mockTestsCount: Int
        get() = questionPapers.count { it.isMockTest }

    val oldPapersCount: Int
        get() = questionPapers.count { !it.isMockTest }

    val averageAccuracy: Int
        get() = if (attemptHistory.isEmpty()) 0 else attemptHistory.map { it.accuracyPercent }.average().toInt()
}
