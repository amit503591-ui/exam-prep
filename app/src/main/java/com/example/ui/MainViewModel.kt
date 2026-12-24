package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.DailyPulseApp
import com.example.data.local.BookmarkedMcqEntity
import com.example.data.local.CurrentAffairEntity
import com.example.data.local.CustomCardEntity
import com.example.data.local.FlashcardReviewEntity
import com.example.data.local.MathFormulaEntity
import com.example.data.local.PaperQuestionEntity
import com.example.data.local.QuestionPaperEntity
import com.example.data.local.QuestionTelemetryEntity
import com.example.data.local.ScienceNoteEntity
import com.example.data.local.StateExamNoteEntity
import com.example.data.local.StaticGkEntity
import com.example.data.local.StudyFolderItemEntity
import com.example.data.local.StudySessionEntity
import com.example.data.local.SyllabusItemEntity
import com.example.notifications.NotificationHelper
import com.example.ui.state.ActivePaperSession
import com.example.ui.state.AffairPeriod
import com.example.ui.state.AppTab
import com.example.ui.state.EditingNoteTarget
import com.example.ui.state.MainUiState
import com.example.ui.state.PapersMode
import com.example.ui.state.StudySection
import com.example.ui.state.SubjectScore
import com.example.data.local.JobVacancyEntity
import com.example.data.local.StudyLibraryEntity
import com.example.ui.state.AppUpdateUiState
import com.example.util.AppUpdateManager
import com.example.util.AudioQuizManager
import com.example.util.BriefTtsManager
import com.example.util.ContentLangMode
import com.example.util.LocalBackupManager
import com.example.util.PdfDigestExporter
import com.example.util.ReadingItem
import com.example.util.ScorecardSharer
import com.example.util.SolvedPaperPdfExporter
import com.example.util.UpdateCheckResult
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as DailyPulseApp
    private val repository = app.repository
    private val prefsManager = app.preferencesManager
    private val ttsManager = BriefTtsManager(app)
    private val audioQuizManager = AudioQuizManager(app)

    private val _uiState = MutableStateFlow(MainUiState(isOffline = !repository.isNetworkAvailable()))
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    init {
        _uiState.update { it.copy(feedSourceNames = repository.feedSources.map { s -> "${s.name} (${s.defaultCategory})" }) }
        viewModelScope.launch {
            repository.seedIfNeeded()
            val counts = repository.seedHeavyLibraryIfNeeded()
            val quotes = repository.getAllQuotes()
            val dayOfYear = SimpleDateFormat("D", Locale.US).format(Date()).toIntOrNull() ?: 1
            val pickedQuote = if (quotes.isNotEmpty()) quotes[dayOfYear % quotes.size] else null
            val mShort = SimpleDateFormat("MMM", Locale.US).format(Date())
            val dStr = SimpleDateFormat("dd", Locale.US).format(Date())
            val todayAlm = repository.getAlmanacForDate(mShort, dStr)
                .ifEmpty { repository.getAlmanacByMonth(mShort).take(3) }
            _uiState.update {
                it.copy(
                    libraryCounts = counts,
                    dailyQuote = pickedQuote,
                    todayAlmanacItems = todayAlm
                )
            }
            // Stream-seed the 51,500+ additional unique bilingual records in background chunks
            var latestCounts = counts
            if (latestCounts.vaultCount < 58000) {
                _uiState.update { it.copy(isBuildingFiftyK = true, fiftyKInserted = 0) }
                latestCounts = repository.seedFiftyKVaultIfNeeded { inserted, target ->
                    _uiState.update {
                        it.copy(
                            isBuildingFiftyK = true,
                            fiftyKInserted = inserted,
                            fiftyKTarget = target.coerceAtLeast(inserted)
                        )
                    }
                }
                _uiState.update {
                    it.copy(
                        libraryCounts = latestCounts,
                        isBuildingFiftyK = false,
                        fiftyKInserted = latestCounts.vaultCount,
                        fiftyKTarget = latestCounts.vaultCount
                    )
                }
            }
            // Stream-seed the 54,000+ unique bilingual Facts & Important Points pack (guarded by "f50_" prefix)
            val factsUpdatedCounts = repository.seedFactsPointsVaultIfNeeded { inserted, target ->
                _uiState.update {
                    it.copy(
                        isBuildingFactsVault = true,
                        factsInserted = inserted,
                        factsTarget = target.coerceAtLeast(inserted)
                    )
                }
            }
            _uiState.update {
                it.copy(
                    libraryCounts = factsUpdatedCounts,
                    isBuildingFactsVault = false,
                    factsInserted = factsUpdatedCounts.vaultCount,
                    factsTarget = factsUpdatedCounts.vaultCount
                )
            }
        }
        viewModelScope.launch {
            repository.libraryBookmarkCount.collect { cnt ->
                _uiState.update { it.copy(libraryBookmarkCount = cnt) }
            }
        }

        viewModelScope.launch {
            ttsManager.state.collect { playback ->
                _uiState.update { it.copy(ttsState = playback) }
            }
        }

        viewModelScope.launch {
            audioQuizManager.state.collect { aq ->
                _uiState.update { it.copy(audioQuizState = aq) }
            }
        }

        viewModelScope.launch {
            combine(
                repository.customCards,
                repository.questionTelemetry,
                repository.jobVacancies
            ) { cards, tel, jobs -> Triple(cards, tel, jobs) }
                .collect { (cards, tel, jobs) ->
                    _uiState.update { it.copy(customCards = cards, questionTelemetry = tel, jobVacancies = jobs) }
                }
        }

        // Auto-check GitHub Releases once per 12h if enabled and configured
        viewModelScope.launch {
            val prefs = prefsManager.preferencesFlow.first()
            val twelveHoursMs = 12L * 60L * 60L * 1000L
            val now = System.currentTimeMillis()
            if (prefs.autoCheckUpdates &&
                AppUpdateManager.isValidRepoSlug(prefs.updateRepoSlug) &&
                repository.isNetworkAvailable() &&
                (now - prefs.lastUpdateCheckMillis > twelveHoursMs)
            ) {
                checkForAppUpdate(prefs.updateRepoSlug, isAutoCheck = true)
            }
        }

        viewModelScope.launch {
            val contentFlow = combine(
                repository.currentAffairs,
                repository.staticGk,
                repository.stateExamNotes,
                repository.scienceNotes,
                repository.mathFormulas
            ) { affairs, gk, stateNotes, science, maths ->
                ContentBundle(affairs, gk, stateNotes, science, maths)
            }

            val trackingFlow = combine(
                repository.questionPapers,
                repository.mistakes,
                repository.attemptHistory,
                repository.personalNotes
            ) { papers, mistakes, history, notes ->
                TrackingBundle(papers, mistakes, history, notes.associateBy { it.itemKey })
            }

            val toolsFlow = combine(
                repository.flashcardReviews,
                repository.folderItems,
                repository.syllabusItems,
                repository.studySessions,
                repository.bookmarkedMcqs
            ) { reviews, folders, syllabus, sessions, mcqs ->
                ToolsBundle(
                    reviewsMap = reviews.associateBy { it.cardId },
                    folderItems = folders,
                    syllabusItems = syllabus,
                    studySessions = sessions,
                    bookmarkedMcqs = mcqs.associateBy { it.questionId }
                )
            }

            combine(
                contentFlow,
                trackingFlow,
                toolsFlow,
                prefsManager.preferencesFlow
            ) { content, tracking, tools, prefs ->
                QuadBundle(content, tracking, tools, prefs)
            }.collect { (content, tracking, tools, prefs) ->
                _uiState.update { state ->
                    state.copy(
                        currentAffairs = content.affairs,
                        staticGk = content.gk,
                        stateExamNotes = content.stateNotes,
                        scienceNotes = content.science,
                        mathFormulas = content.maths,
                        questionPapers = tracking.papers,
                        mistakes = tracking.mistakes,
                        attemptHistory = tracking.history,
                        personalNotes = tracking.notesMap,
                        flashcardReviews = tools.reviewsMap,
                        folderItems = tools.folderItems,
                        syllabusItems = tools.syllabusItems,
                        studySessions = tools.studySessions,
                        bookmarkedMcqs = tools.bookmarkedMcqs,
                        preferences = prefs,
                        isOffline = !repository.isNetworkAvailable()
                    )
                }
            }
        }
    }

    private data class ContentBundle(
        val affairs: List<CurrentAffairEntity>,
        val gk: List<StaticGkEntity>,
        val stateNotes: List<StateExamNoteEntity>,
        val science: List<ScienceNoteEntity>,
        val maths: List<MathFormulaEntity>
    )

    private data class TrackingBundle(
        val papers: List<QuestionPaperEntity>,
        val mistakes: List<com.example.data.local.MistakeQuestionEntity>,
        val history: List<com.example.data.local.AttemptHistoryEntity>,
        val notesMap: Map<String, com.example.data.local.PersonalNoteEntity>
    )

    private data class ToolsBundle(
        val reviewsMap: Map<String, FlashcardReviewEntity>,
        val folderItems: List<StudyFolderItemEntity>,
        val syllabusItems: List<SyllabusItemEntity>,
        val studySessions: List<StudySessionEntity>,
        val bookmarkedMcqs: Map<String, BookmarkedMcqEntity>
    )

    private data class QuadBundle(
        val content: ContentBundle,
        val tracking: TrackingBundle,
        val tools: ToolsBundle,
        val prefs: com.example.data.local.UserPreferences
    )

    // --- Navigation & Overlay controls ---
    private fun MainUiState.clearOverlays(): MainUiState = copy(
        showBookmarksAndSettings = false,
        showFlashcards = false,
        showAnalytics = false,
        showGlobalSearch = false,
        showCsTools = false,
        showPlanner = false,
        showOmrReader = false,
        showCustomDecks = false,
        showAudioQuiz = false,
        showDailyPlan = false,
        showJobVacancies = false,
        showSchoolBooks = false,
        showCourseSyllabus = false,
        showQuotesAlmanac = false,
        showVaultBrowser = false,
        showExpectedQuestions = false,
        showShortTricks = false,
        showReadingMode = false,
        showEligibilityMatcher = false,
        showSalaryCalculator = false,
        showDeadlineCalendar = false,
        showTypingTest = false,
        showFactsQuiz = false,
        showCutoffTracker = false,
        showFitnessTracker = false,
        showAiTutor = false,
        showLiveTopicBank = false
    )

    fun selectTab(tab: AppTab) {
        _uiState.update { it.clearOverlays().copy(selectedTab = tab) }
    }

    fun openStudySection(section: StudySection) {
        _uiState.update {
            it.clearOverlays().copy(selectedTab = AppTab.STUDY, selectedStudySection = section)
        }
    }

    fun openRpscComputerInstructor() = openStateFilter("RPSC CI")

    fun openStateFilter(filterName: String) {
        _uiState.update {
            it.clearOverlays().copy(
                selectedTab = AppTab.STUDY,
                selectedStudySection = StudySection.STATE_EXAMS,
                selectedStateFilter = filterName,
                studySearchQuery = ""
            )
        }
    }

    fun openPapersWithMode(mode: PapersMode) {
        _uiState.update {
            it.clearOverlays().copy(selectedTab = AppTab.PAPERS, selectedPapersMode = mode)
        }
    }

    fun openAffairsWithPeriod(period: AffairPeriod) {
        _uiState.update {
            it.clearOverlays().copy(
                selectedTab = AppTab.AFFAIRS,
                selectedPeriod = period,
                selectedCalendarDate = null
            )
        }
    }

    fun setShowBookmarksAndSettings(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showBookmarksAndSettings = show) }
    }

    fun setShowFlashcards(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showFlashcards = show) }
    }

    fun setShowAnalytics(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showAnalytics = show) }
    }

    fun setShowGlobalSearch(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showGlobalSearch = show) }
    }

    fun setShowCsTools(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showCsTools = show) }
    }

    fun setShowPlanner(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showPlanner = show) }
    }

    fun setShowOmrReader(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showOmrReader = show) }
    }

    fun setShowCustomDecks(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showCustomDecks = show) }
    }

    fun setShowAudioQuiz(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showAudioQuiz = show) }
    }

    fun setShowDailyPlan(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showDailyPlan = show) }
    }

    fun setShowJobVacancies(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showJobVacancies = show) }
    }

    fun setShowSchoolBooks(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showSchoolBooks = show) }
    }

    fun setShowCourseSyllabus(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showCourseSyllabus = show) }
    }

    fun setShowQuotesAlmanac(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showQuotesAlmanac = show) }
    }

    fun setShowVaultBrowser(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showVaultBrowser = show) }
    }

    fun setShowExpectedQuestions(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showExpectedQuestions = show) }
        if (show) analyzeExpectedQuestions(_uiState.value.expectedExamFilter)
    }

    fun setShowShortTricks(show: Boolean, initialCategory: String = "All") {
        _uiState.update {
            it.clearOverlays().copy(
                showShortTricks = show,
                shortTricksInitialCategory = initialCategory
            )
        }
    }

    fun setShowCustomMockBuilder(show: Boolean) {
        _uiState.update { it.copy(showCustomMockBuilder = show) }
    }

    fun setShowEligibilityMatcher(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showEligibilityMatcher = show) }
    }

    fun setShowSalaryCalculator(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showSalaryCalculator = show) }
    }

    fun setShowDeadlineCalendar(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showDeadlineCalendar = show) }
    }

    fun setShowTypingTest(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showTypingTest = show) }
    }

    fun setShowFactsQuiz(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showFactsQuiz = show) }
    }

    fun setShowCutoffTracker(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showCutoffTracker = show) }
    }

    fun setShowFitnessTracker(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showFitnessTracker = show) }
    }

    fun setShowAiTutor(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showAiTutor = show) }
    }

    fun setShowLiveTopicBank(show: Boolean) {
        _uiState.update { it.clearOverlays().copy(showLiveTopicBank = show) }
    }

    // --- Filters ---
    fun selectPeriod(period: AffairPeriod) = _uiState.update { it.copy(selectedPeriod = period, selectedCalendarDate = null) }
    fun selectCalendarDate(dateIso: String?) = _uiState.update { it.copy(selectedCalendarDate = dateIso, selectedPeriod = AffairPeriod.DAILY) }
    fun selectExam(exam: String) {
        _uiState.update { it.copy(selectedExam = exam) }
        viewModelScope.launch { prefsManager.setPrimaryExam(exam) }
    }
    fun selectCategory(category: String) = _uiState.update { it.copy(selectedCategory = category) }
    fun updateSearchQuery(query: String) = _uiState.update { it.copy(searchQuery = query) }
    fun selectStudySection(section: StudySection) = _uiState.update { it.copy(selectedStudySection = section) }
    fun selectGkSection(section: String) = _uiState.update { it.copy(selectedGkSection = section) }
    fun selectStateFilter(stateName: String) = _uiState.update { it.copy(selectedStateFilter = stateName) }
    fun selectScienceBranch(branch: String) = _uiState.update { it.copy(selectedScienceBranch = branch) }
    fun selectMathTopic(topic: String) = _uiState.update { it.copy(selectedMathTopic = topic) }
    fun selectPapersMode(mode: PapersMode) = _uiState.update { it.copy(selectedPapersMode = mode) }
    fun selectPaperExam(exam: String) = _uiState.update { it.copy(selectedPaperExam = exam) }
    fun updateStudySearch(query: String) = _uiState.update { it.copy(studySearchQuery = query) }
    fun clearBannerMessage() = _uiState.update { it.copy(statusBannerMessage = null) }

    // --- Personal Notes ---
    fun openNoteEditor(itemKey: String, itemTitle: String) {
        val existing = _uiState.value.personalNotes[itemKey]?.noteText.orEmpty()
        _uiState.update { it.copy(editingNoteTarget = EditingNoteTarget(itemKey, itemTitle, existing)) }
    }

    fun closeNoteEditor() = _uiState.update { it.copy(editingNoteTarget = null) }

    fun savePersonalNote(itemKey: String, itemTitle: String, text: String) {
        viewModelScope.launch {
            repository.savePersonalNote(itemKey, itemTitle, text)
            _uiState.update {
                it.copy(
                    editingNoteTarget = null,
                    statusBannerMessage = if (text.isBlank()) "Personal note removed" else "Personal note saved offline"
                )
            }
        }
    }

    // --- Sync, Bookmarks, Read Status ---
    fun syncDailyAffairs() {
        if (_uiState.value.isSyncing) return
        viewModelScope.launch {
            _uiState.update { it.copy(isSyncing = true, statusBannerMessage = null) }
            val outcome = repository.syncDailyAffairs()
            _uiState.update {
                it.copy(
                    isSyncing = false,
                    isOffline = !repository.isNetworkAvailable(),
                    statusBannerMessage = outcome.message
                )
            }
        }
    }

    fun toggleAffairBookmark(id: String, current: Boolean) = viewModelScope.launch { repository.toggleAffairBookmark(id, !current) }
    fun toggleAffairRead(id: String, current: Boolean) = viewModelScope.launch { repository.toggleAffairRead(id, !current) }
    fun toggleGkBookmark(id: String, current: Boolean) = viewModelScope.launch { repository.toggleGkBookmark(id, !current) }
    fun toggleStateExamBookmark(id: String, current: Boolean) = viewModelScope.launch { repository.toggleStateExamBookmark(id, !current) }
    fun toggleScienceBookmark(id: String, current: Boolean) = viewModelScope.launch { repository.toggleScienceBookmark(id, !current) }
    fun toggleMathBookmark(id: String, current: Boolean) = viewModelScope.launch { repository.toggleMathBookmark(id, !current) }
    fun toggleJobBookmark(id: String, current: Boolean) = viewModelScope.launch { repository.toggleJobBookmark(id, !current) }

    // --- GitHub Releases Self-Update (Auto + Manual + Over-Install) ---
    fun saveUpdateSettings(repoSlug: String, autoCheck: Boolean) {
        val cleaned = AppUpdateManager.sanitizeRepoSlug(repoSlug)
        viewModelScope.launch { prefsManager.setUpdateSettings(cleaned, autoCheck) }
    }

    fun checkForAppUpdate(repoSlug: String = _uiState.value.preferences.updateRepoSlug, isAutoCheck: Boolean = false) {
        val cleanSlug = AppUpdateManager.sanitizeRepoSlug(repoSlug)
        if (_uiState.value.updateState.isChecking || _uiState.value.updateState.isDownloading) return
        if (!AppUpdateManager.isValidRepoSlug(cleanSlug)) {
            if (!isAutoCheck) {
                _uiState.update {
                    it.copy(updateState = it.updateState.copy(statusMessage = "Enter a valid GitHub repo (e.g. owner/DailyPulse)."))
                }
            }
            return
        }
        viewModelScope.launch {
            _uiState.update {
                it.copy(updateState = it.updateState.copy(isChecking = true, statusMessage = null))
            }
            val result = AppUpdateManager.checkGitHubRelease(cleanSlug)
            prefsManager.recordUpdateCheck(System.currentTimeMillis())
            when (result) {
                is UpdateCheckResult.Success -> {
                    val info = result.info
                    val msg = when {
                        info.isUpdateAvailable && info.apkDownloadUrl.isNotBlank() ->
                            "New version ${info.tagName} available!"
                        info.isUpdateAvailable ->
                            "Release ${info.tagName} found, but no .apk asset is attached."
                        else -> "You are on the latest version (v${com.example.BuildConfig.VERSION_NAME})."
                    }
                    _uiState.update {
                        it.copy(
                            updateState = AppUpdateUiState(
                                releaseInfo = info,
                                statusMessage = msg,
                                showUpdateDialog = info.isUpdateAvailable && info.apkDownloadUrl.isNotBlank()
                            )
                        )
                    }
                }
                is UpdateCheckResult.Error -> {
                    _uiState.update {
                        it.copy(
                            updateState = it.updateState.copy(
                                isChecking = false,
                                statusMessage = if (isAutoCheck) null else result.message
                            )
                        )
                    }
                }
            }
        }
    }

    fun downloadAndInstallUpdate() {
        val info = _uiState.value.updateState.releaseInfo ?: return
        if (info.apkDownloadUrl.isBlank() || _uiState.value.updateState.isDownloading) return
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    updateState = it.updateState.copy(
                        isDownloading = true,
                        downloadProgressPct = 0,
                        showUpdateDialog = false,
                        statusMessage = "Downloading ${info.tagName}…"
                    )
                )
            }
            val result = AppUpdateManager.downloadApk(app, info.apkDownloadUrl) { pct ->
                _uiState.update {
                    it.copy(updateState = it.updateState.copy(downloadProgressPct = pct))
                }
            }
            result.fold(
                onSuccess = { apkFile ->
                    val canInstall = AppUpdateManager.canRequestPackageInstalls(app)
                    _uiState.update {
                        it.copy(
                            updateState = it.updateState.copy(
                                isDownloading = false,
                                downloadProgressPct = 100,
                                downloadedApkFile = apkFile,
                                needsInstallPermission = !canInstall,
                                statusMessage = if (canInstall) {
                                    "Update downloaded. Launching installer…"
                                } else {
                                    "Allow unknown app installs for DailyPulse, then tap Install."
                                }
                            )
                        )
                    }
                    if (canInstall) {
                        AppUpdateManager.launchApkInstaller(app, apkFile)
                    }
                },
                onFailure = { err ->
                    _uiState.update {
                        it.copy(
                            updateState = it.updateState.copy(
                                isDownloading = false,
                                statusMessage = "Download failed: ${err.localizedMessage ?: "unknown error"}"
                            )
                        )
                    }
                }
            )
        }
    }

    fun installDownloadedApk() {
        val file = _uiState.value.updateState.downloadedApkFile ?: return
        if (!file.exists()) {
            _uiState.update { it.copy(statusBannerMessage = "Update APK missing — please download again") }
            return
        }
        val launched = AppUpdateManager.launchApkInstaller(app, file)
        if (!launched) {
            _uiState.update { it.copy(statusBannerMessage = "Could not open Android package installer") }
        }
    }

    fun dismissUpdateDialog() {
        _uiState.update { it.copy(updateState = it.updateState.copy(showUpdateDialog = false)) }
    }

    fun togglePaperDownloaded(paperId: String, current: Boolean) {
        viewModelScope.launch {
            repository.togglePaperDownloaded(paperId, !current)
            _uiState.update { it.copy(statusBannerMessage = if (!current) "Saved offline" else "Offline copy removed") }
        }
    }

    // --- TTS Audio Briefings ---
    fun startAudioBrief(items: List<CurrentAffairEntity>) {
        val target = items.ifEmpty { _uiState.value.currentAffairs }.take(12)
        if (target.isEmpty()) return
        val queue = target.map { it.title to "${it.category}. ${it.oneLiner}" }
        ttsManager.startBrief(queue, _uiState.value.preferences.languageCode)
    }

    fun nextAudioItem() = ttsManager.next()
    fun stopAudioBrief() = ttsManager.stop()

    // --- PDF Export ---
    fun exportPdfDigest(period: AffairPeriod) {
        val all = _uiState.value.currentAffairs
        if (all.isEmpty()) return
        val (title, subset) = when (period) {
            AffairPeriod.WEEKLY -> {
                val wk = all.maxOfOrNull { it.weekKey }
                val filtered = all.filter { it.weekKey == wk }
                "DailyPulse Weekly Digest" to filtered
            }
            AffairPeriod.MONTHLY -> {
                val mk = all.maxOfOrNull { it.monthKey }
                val filtered = all.filter { it.monthKey == mk }
                "DailyPulse Monthly Digest" to filtered
            }
            AffairPeriod.YEARLY -> "DailyPulse Yearly Digest" to all
            AffairPeriod.DAILY -> {
                val dk = all.maxOfOrNull { it.dateIso }
                val filtered = all.filter { it.dateIso == dk }
                "DailyPulse Daily Digest" to filtered
            }
        }
        viewModelScope.launch {
            val today = SimpleDateFormat("d MMM yyyy", Locale.US).format(Date())
            val result = PdfDigestExporter.exportAndShare(
                app,
                title,
                "${subset.size} exam one-liners · Exported $today",
                subset
            )
            _uiState.update {
                it.copy(
                    statusBannerMessage = if (result.isSuccess) {
                        "PDF digest ready to share or print"
                    } else {
                        "Could not export PDF digest"
                    }
                )
            }
        }
    }

    // --- Mock Tests, Old Papers, Daily CA Quiz, Mistake Book Drill, Custom Mock ---
    fun startPaperPractice(paperId: String) {
        val paper = _uiState.value.questionPapers.firstOrNull { it.id == paperId } ?: return
        viewModelScope.launch {
            val questions = repository.getQuestions(paperId)
            if (questions.isNotEmpty()) launchSession(paper, questions)
        }
    }

    fun startDailyCurrentAffairsQuiz() {
        val built = repository.buildDailyCurrentAffairsQuiz(_uiState.value.currentAffairs)
        if (built == null) {
            _uiState.update { it.copy(statusBannerMessage = "Need at least 4 cached one-liners to generate a quiz") }
            return
        }
        launchSession(built.first, built.second)
    }

    fun startMistakesDrill() {
        val mistakes = _uiState.value.mistakes
        if (mistakes.isEmpty()) {
            _uiState.update { it.copy(statusBannerMessage = "No saved mistakes yet — great work!") }
            return
        }
        val paper = QuestionPaperEntity(
            id = "mistake_drill_${System.currentTimeMillis()}",
            exam = "Revision",
            title = "Mistake Book Revision Drill",
            year = 2026,
            durationMinutes = mistakes.size.coerceAtLeast(3),
            totalMarks = mistakes.size,
            questionCount = mistakes.size,
            isMockTest = false,
            marksPerCorrect = 1.0,
            negativeMark = 0.0,
            patternSummary = "Targeted Weak-Area Revision",
            sectionsSummary = "${mistakes.size} previously missed questions"
        )
        val questions = mistakes.mapIndexed { idx, m ->
            PaperQuestionEntity(
                id = m.id,
                paperId = paper.id,
                questionNumber = idx + 1,
                subject = m.subject,
                questionText = m.questionText,
                optionA = m.optionA,
                optionB = m.optionB,
                optionC = m.optionC,
                optionD = m.optionD,
                correctIndex = m.correctIndex,
                explanation = m.explanation
            )
        }
        _uiState.update { it.copy(showAnalytics = false) }
        launchSession(paper, questions)
    }

    fun removeMistake(id: String) = viewModelScope.launch { repository.removeMistake(id) }
    fun clearAllMistakes() = viewModelScope.launch { repository.clearAllMistakes() }

    fun startCustomMock(
        selectedSubjects: Set<String>,
        questionCount: Int,
        durationMinutes: Int,
        marksPerCorrect: Double,
        negativeMark: Double
    ) {
        viewModelScope.launch {
            val allQs = repository.getAllQuestions()
            val pool = if (selectedSubjects.isEmpty()) {
                allQs
            } else {
                allQs.filter { q ->
                    selectedSubjects.any { sel -> q.subject.contains(sel, ignoreCase = true) }
                }.ifEmpty { allQs }
            }
            val chosen = pool.shuffled().take(questionCount.coerceAtMost(pool.size))
                .mapIndexed { idx, q -> q.copy(questionNumber = idx + 1) }

            val paper = QuestionPaperEntity(
                id = "custom_${System.currentTimeMillis()}",
                exam = "Custom",
                title = "Custom Pattern Mock (${chosen.size} Qs)",
                year = 2026,
                durationMinutes = durationMinutes,
                totalMarks = (chosen.size * marksPerCorrect).toInt(),
                questionCount = chosen.size,
                isMockTest = true,
                marksPerCorrect = marksPerCorrect,
                negativeMark = negativeMark,
                patternSummary = "+${formatScore(marksPerCorrect)} / −${formatScore(negativeMark)} · Custom Pattern",
                sectionsSummary = if (selectedSubjects.isEmpty()) "All Subjects Mixed" else selectedSubjects.joinToString(" · ")
            )
            _uiState.update { it.copy(showCustomMockBuilder = false) }
            launchSession(paper, chosen)
        }
    }

    private fun launchSession(paper: QuestionPaperEntity, questions: List<PaperQuestionEntity>) {
        _uiState.update {
            it.copy(
                activePaperSession = ActivePaperSession(
                    paper = paper,
                    questions = questions,
                    remainingSeconds = paper.durationMinutes * 60,
                    visitedIndices = setOf(0)
                )
            )
        }
        startTimerIfNeeded(paper)
    }

    private fun startTimerIfNeeded(paper: QuestionPaperEntity) {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val session = _uiState.value.activePaperSession ?: break
                if (session.isSubmitted) break
                if (session.isPaused) continue
                val currentQ = session.questions.getOrNull(session.currentIndex)
                val nextTimes = if (currentQ != null) {
                    session.questionTimeSeconds + (currentQ.id to ((session.questionTimeSeconds[currentQ.id] ?: 0) + 1))
                } else {
                    session.questionTimeSeconds
                }
                if (paper.isMockTest) {
                    val next = session.remainingSeconds - 1
                    if (next <= 0) {
                        submitPaperSession()
                        break
                    } else {
                        _uiState.update { st ->
                            val cur = st.activePaperSession ?: return@update st
                            st.copy(
                                activePaperSession = cur.copy(
                                    remainingSeconds = next,
                                    questionTimeSeconds = nextTimes
                                )
                            )
                        }
                    }
                } else {
                    _uiState.update { st ->
                        val cur = st.activePaperSession ?: return@update st
                        st.copy(activePaperSession = cur.copy(questionTimeSeconds = nextTimes))
                    }
                }
            }
        }
    }

    fun togglePauseSession() {
        _uiState.update { state ->
            val session = state.activePaperSession ?: return@update state
            if (session.isSubmitted || !session.paper.isMockTest) return@update state
            state.copy(activePaperSession = session.copy(isPaused = !session.isPaused))
        }
    }

    fun toggleFlagQuestion(questionId: String) {
        _uiState.update { state ->
            val session = state.activePaperSession ?: return@update state
            val updated = if (questionId in session.flaggedQuestions) {
                session.flaggedQuestions - questionId
            } else {
                session.flaggedQuestions + questionId
            }
            state.copy(activePaperSession = session.copy(flaggedQuestions = updated))
        }
    }

    fun closePaperPractice() {
        timerJob?.cancel()
        _uiState.update { it.copy(activePaperSession = null) }
    }

    fun selectAnswer(questionId: String, optionIndex: Int) {
        _uiState.update { state ->
            val session = state.activePaperSession ?: return@update state
            if (session.isSubmitted || session.isPaused) return@update state
            state.copy(activePaperSession = session.copy(selectedAnswers = session.selectedAnswers + (questionId to optionIndex)))
        }
    }

    fun toggleRevealAnswer(questionId: String) {
        _uiState.update { state ->
            val session = state.activePaperSession ?: return@update state
            val updated = if (questionId in session.revealedQuestions) {
                session.revealedQuestions - questionId
            } else {
                session.revealedQuestions + questionId
            }
            state.copy(activePaperSession = session.copy(revealedQuestions = updated))
        }
    }

    fun goToQuestion(index: Int) {
        _uiState.update { state ->
            val session = state.activePaperSession ?: return@update state
            val clamped = index.coerceIn(0, (session.questions.size - 1).coerceAtLeast(0))
            state.copy(
                activePaperSession = session.copy(
                    currentIndex = clamped,
                    visitedIndices = session.visitedIndices + clamped
                )
            )
        }
    }

    fun submitPaperSession() {
        timerJob?.cancel()
        val session = _uiState.value.activePaperSession ?: return
        if (session.isSubmitted) return

        val paper = session.paper
        var correct = 0
        var wrong = 0
        var unattempted = 0
        val breakdownMap = linkedMapOf<String, Pair<Int, Int>>()
        val wrongPairs = mutableListOf<Pair<PaperQuestionEntity, Int>>()
        val correctIds = mutableListOf<String>()

        session.questions.forEach { q ->
            val picked = session.selectedAnswers[q.id]
            val prev = breakdownMap[q.subject] ?: (0 to 0)
            when {
                picked == null -> {
                    unattempted++
                    breakdownMap[q.subject] = prev.first to (prev.second + 1)
                }
                picked == q.correctIndex -> {
                    correct++
                    correctIds.add(q.id)
                    breakdownMap[q.subject] = (prev.first + 1) to (prev.second + 1)
                }
                else -> {
                    wrong++
                    wrongPairs.add(q to picked)
                    breakdownMap[q.subject] = prev.first to (prev.second + 1)
                }
            }
        }

        val positive = correct * paper.marksPerCorrect
        val penalty = wrong * paper.negativeMark
        val finalScore = (positive - penalty).coerceAtLeast(0.0)
        val maxMarks = session.questions.size * paper.marksPerCorrect
        val formatted = formatScore(finalScore)
        val scoreInt = (finalScore * 100).toInt()

        val telemetryList = session.questions.mapNotNull { q ->
            val picked = session.selectedAnswers[q.id] ?: return@mapNotNull null
            QuestionTelemetryEntity(
                questionId = q.id,
                subject = q.subject,
                isCorrect = picked == q.correctIndex,
                timeSeconds = (session.questionTimeSeconds[q.id] ?: 0).coerceAtLeast(1),
                timestampMillis = System.currentTimeMillis()
            )
        }

        viewModelScope.launch {
            repository.recordPaperAttempt(paper, scoreInt, formatted, correct, wrong, session.questions.size, finalScore, maxMarks)
            repository.recordQuestionTelemetry(telemetryList)
            wrongPairs.forEach { (q, wrongIdx) -> repository.recordMistake(q, paper.title, wrongIdx) }
            // Auto-remove mastered questions when answered right inside Mistake Drill
            if (paper.id.startsWith("mistake_drill_")) {
                correctIds.forEach { repository.removeMistake(it) }
            }
        }

        _uiState.update {
            it.copy(
                activePaperSession = session.copy(
                    isSubmitted = true,
                    isPaused = false,
                    correctCount = correct,
                    wrongCount = wrong,
                    unattemptedCount = unattempted,
                    positiveMarks = positive,
                    negativePenalty = penalty,
                    finalScore = finalScore,
                    subjectBreakdown = breakdownMap.map { (subj, counts) -> SubjectScore(subj, counts.first, counts.second) },
                    revealedQuestions = session.questions.map { q -> q.id }.toSet()
                )
            )
        }
    }

    fun restartPaperSession() {
        val session = _uiState.value.activePaperSession ?: return
        launchSession(session.paper, session.questions)
    }

    // --- Settings ---
    fun updateReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            prefsManager.setReminder(enabled, hour, minute)
            if (enabled) {
                NotificationHelper.scheduleDailyReminder(app, hour, minute)
                val formatted = String.format(Locale.US, "%02d:%02d", hour, minute)
                _uiState.update { it.copy(statusBannerMessage = "Daily reminder scheduled for $formatted") }
            } else {
                NotificationHelper.cancelDailyReminder(app)
                _uiState.update { it.copy(statusBannerMessage = "Daily reminder paused") }
            }
        }
    }

    fun sendTestNotification() {
        val highlight = _uiState.value.currentAffairs.firstOrNull { !it.isRead }
            ?: _uiState.value.currentAffairs.firstOrNull()
        val body = highlight?.oneLiner ?: "Your daily current affairs brief is ready offline."
        val posted = NotificationHelper.showDigestNotification(app, "DailyPulse · Daily Brief Preview", body)
        _uiState.update {
            it.copy(statusBannerMessage = if (posted) "Preview notification sent" else "Enable notification permission first")
        }
    }

    fun setThemeMode(mode: String) { viewModelScope.launch { prefsManager.setThemeMode(mode) } }
    fun setLanguageCode(code: String) { viewModelScope.launch { prefsManager.setLanguageCode(code) } }
    fun setFontScale(scale: String) { viewModelScope.launch { prefsManager.setFontScale(scale) } }
    fun setReadingComfort(comfort: String) { viewModelScope.launch { prefsManager.setReadingComfort(comfort) } }
    fun setDailyGoal(goal: Int) { viewModelScope.launch { prefsManager.setDailyGoal(goal) } }
    fun setAdsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            prefsManager.setAdsEnabled(enabled)
            val isHi = _uiState.value.preferences.languageCode == "hi"
            _uiState.update {
                it.copy(
                    statusBannerMessage = if (enabled) {
                        if (isHi) "बैनर विज्ञापन चालू किए गए" else "Banner ads enabled"
                    } else {
                        if (isHi) "विज्ञापन बंद — अब विज्ञापन-मुक्त मोड" else "Ads disabled — distraction-free mode active"
                    }
                )
            }
        }
    }
    fun setTargetExam(name: String, dateIso: String) {
        viewModelScope.launch {
            prefsManager.setTargetExam(name, dateIso)
            _uiState.update { it.copy(statusBannerMessage = "Countdown updated: $name") }
        }
    }

    // --- SM-2 Spaced Repetition ---
    fun rateFlashcard(cardId: String, deck: String, quality: Int) {
        viewModelScope.launch {
            repository.rateFlashcard(cardId, deck, quality)
            val msg = when (quality) {
                1 -> "Scheduled again in 10 min"
                3 -> "Marked Hard — review soon"
                else -> "Marked Easy — interval boosted"
            }
            _uiState.update { it.copy(statusBannerMessage = msg) }
        }
    }

    // --- Custom Study Folders ---
    fun assignBookmarkToFolder(folderName: String, itemKey: String, itemTitle: String, itemBadge: String) {
        viewModelScope.launch {
            repository.assignToFolder(folderName, itemKey, itemTitle, itemBadge)
            _uiState.update { it.copy(statusBannerMessage = "Added to '$folderName'") }
        }
    }

    fun removeBookmarkFromFolder(folderName: String, itemKey: String) {
        viewModelScope.launch {
            repository.removeFromFolder(folderName, itemKey)
        }
    }

    // --- Syllabus & Focus Timer ---
    fun toggleSyllabusItem(itemId: String, completed: Boolean) {
        viewModelScope.launch { repository.toggleSyllabusItem(itemId, completed) }
    }

    fun logStudySession(subject: String, durationMinutes: Int, mode: String) {
        viewModelScope.launch {
            repository.logStudySession(subject, durationMinutes, mode)
            _uiState.update {
                it.copy(statusBannerMessage = "Logged ${durationMinutes}m focus session ($subject)")
            }
        }
    }

    // --- Bookmarked MCQs, Grammar Quizzes & Exports ---
    fun toggleBookmarkMcq(question: PaperQuestionEntity, paperTitle: String) {
        val isSaved = question.id in _uiState.value.bookmarkedMcqs
        viewModelScope.launch {
            repository.toggleBookmarkMcq(question, paperTitle, !isSaved)
            _uiState.update {
                it.copy(statusBannerMessage = if (!isSaved) "Question bookmarked" else "Question removed from bookmarks")
            }
        }
    }

    fun removeBookmarkedMcq(questionId: String) {
        viewModelScope.launch { repository.removeBookmarkedMcq(questionId) }
    }

    fun practiceBookmarkedMcqs() {
        val saved = _uiState.value.bookmarkedMcqs.values.toList()
        if (saved.isEmpty()) {
            _uiState.update { it.copy(statusBannerMessage = "No bookmarked MCQs yet") }
            return
        }
        val paper = QuestionPaperEntity(
            id = "saved_mcqs_${System.currentTimeMillis()}",
            exam = "Saved MCQs",
            title = "Bookmarked MCQs Drill",
            year = 2026,
            durationMinutes = saved.size.coerceAtLeast(3),
            totalMarks = saved.size,
            questionCount = saved.size,
            isMockTest = false,
            marksPerCorrect = 1.0,
            negativeMark = 0.0,
            patternSummary = "Saved High-Yield Questions",
            sectionsSummary = "${saved.size} bookmarked MCQs"
        )
        val questions = saved.mapIndexed { idx, b ->
            PaperQuestionEntity(
                id = b.questionId,
                paperId = paper.id,
                questionNumber = idx + 1,
                subject = b.subject,
                questionText = b.questionText,
                optionA = b.optionA,
                optionB = b.optionB,
                optionC = b.optionC,
                optionD = b.optionD,
                correctIndex = b.correctIndex,
                explanation = b.explanation
            )
        }
        _uiState.update { it.clearOverlays() }
        launchSession(paper, questions)
    }

    fun startGrammarQuiz(language: String) {
        val (paper, questions) = repository.buildGrammarQuiz(language)
        _uiState.update { it.clearOverlays() }
        launchSession(paper, questions)
    }

    fun shareScorecardImage(session: ActivePaperSession) {
        viewModelScope.launch {
            val res = ScorecardSharer.shareScorecard(app, session)
            if (res.isFailure) {
                _uiState.update { it.copy(statusBannerMessage = "Could not share scorecard image") }
            }
        }
    }

    fun exportSolvedPaperPdf(session: ActivePaperSession) {
        viewModelScope.launch {
            val res = SolvedPaperPdfExporter.exportAndShare(app, session)
            _uiState.update {
                it.copy(
                    statusBannerMessage = if (res.isSuccess) "Solved Paper PDF ready" else "Could not export Solved Paper PDF"
                )
            }
        }
    }

    // --- Custom Decks, CSV Import, Backup/Restore, OMR Key Loader, Audio Quiz ---
    fun saveCustomCard(card: CustomCardEntity) {
        viewModelScope.launch {
            repository.saveCustomCard(card)
            _uiState.update { it.copy(statusBannerMessage = "Saved to '${card.deck}' deck") }
        }
    }

    fun importCustomCards(cards: List<CustomCardEntity>) {
        viewModelScope.launch {
            repository.saveCustomCards(cards)
            _uiState.update { it.copy(statusBannerMessage = "Imported ${cards.size} cards from CSV") }
        }
    }

    fun deleteCustomCard(id: String) {
        viewModelScope.launch { repository.deleteCustomCard(id) }
    }

    fun practiceCustomMcqs() {
        val customMcqs = _uiState.value.customCards.filter { it.cardType == "MCQ" }
        if (customMcqs.isEmpty()) {
            _uiState.update { it.copy(statusBannerMessage = "Add at least 1 custom MCQ first") }
            return
        }
        val paper = QuestionPaperEntity(
            id = "custom_deck_${System.currentTimeMillis()}",
            exam = "Custom Deck",
            title = "My Custom MCQs (${customMcqs.size} Qs)",
            year = 2026,
            durationMinutes = customMcqs.size.coerceAtLeast(3),
            totalMarks = customMcqs.size,
            questionCount = customMcqs.size,
            isMockTest = false,
            marksPerCorrect = 1.0,
            negativeMark = 0.0,
            patternSummary = "Personal MCQ Deck",
            sectionsSummary = "${customMcqs.size} user-authored questions"
        )
        val questions = customMcqs.mapIndexed { idx, c ->
            PaperQuestionEntity(
                id = c.id,
                paperId = paper.id,
                questionNumber = idx + 1,
                subject = c.deck,
                questionText = c.frontOrQuestion,
                optionA = c.optionA,
                optionB = c.optionB,
                optionC = c.optionC,
                optionD = c.optionD,
                correctIndex = c.correctIndex.coerceIn(0, 3),
                explanation = c.backOrExplanation.ifBlank { "Custom MCQ answer" }
            )
        }
        _uiState.update { it.clearOverlays() }
        launchSession(paper, questions)
    }

    fun exportBackupJson(uri: Uri) {
        viewModelScope.launch {
            val outcome = LocalBackupManager.exportToUri(app, uri, app.database)
            _uiState.update { it.copy(statusBannerMessage = outcome.message) }
        }
    }

    fun importBackupJson(uri: Uri) {
        viewModelScope.launch {
            val outcome = LocalBackupManager.importFromUri(app, uri, app.database)
            _uiState.update { it.copy(statusBannerMessage = outcome.message) }
        }
    }

    suspend fun loadPaperAnswerKey(paperId: String): Map<Int, Int> {
        return repository.getQuestions(paperId).associate { it.questionNumber to it.correctIndex }
    }

    fun startAudioQuizSource(sourceKey: String) {
        val state = _uiState.value
        val lang = state.preferences.languageCode
        viewModelScope.launch {
            val (title, questions) = when {
                sourceKey == "DAILY_CA" -> {
                    val built = repository.buildDailyCurrentAffairsQuiz(state.currentAffairs)
                    if (built != null) built.first.title to built.second else "" to emptyList()
                }
                sourceKey == "MISTAKES" -> {
                    val qs = state.mistakes.mapIndexed { idx, m ->
                        PaperQuestionEntity(
                            id = m.id, paperId = "aq_m", questionNumber = idx + 1, subject = m.subject,
                            questionText = m.questionText, optionA = m.optionA, optionB = m.optionB,
                            optionC = m.optionC, optionD = m.optionD, correctIndex = m.correctIndex,
                            explanation = m.explanation
                        )
                    }
                    "Mistake Book Audio Drill" to qs
                }
                sourceKey == "SAVED_MCQS" -> {
                    val qs = state.bookmarkedMcqs.values.mapIndexed { idx, b ->
                        PaperQuestionEntity(
                            id = b.questionId, paperId = "aq_b", questionNumber = idx + 1, subject = b.subject,
                            questionText = b.questionText, optionA = b.optionA, optionB = b.optionB,
                            optionC = b.optionC, optionD = b.optionD, correctIndex = b.correctIndex,
                            explanation = b.explanation
                        )
                    }
                    "Bookmarked MCQs Audio Drill" to qs
                }
                sourceKey == "HINDI" -> {
                    val (p, qs) = repository.buildGrammarQuiz("hindi")
                    p.title to qs
                }
                sourceKey == "ENGLISH" -> {
                    val (p, qs) = repository.buildGrammarQuiz("english")
                    p.title to qs
                }
                sourceKey.startsWith("PAPER:") -> {
                    val pid = sourceKey.removePrefix("PAPER:")
                    val pTitle = state.questionPapers.firstOrNull { it.id == pid }?.title ?: "Paper Audio Quiz"
                    pTitle to repository.getQuestions(pid)
                }
                else -> "" to emptyList()
            }
            if (questions.isEmpty()) {
                _uiState.update { it.copy(statusBannerMessage = "No questions available in this source") }
            } else {
                audioQuizManager.startQueue(title, questions, lang, state.audioQuizState.pauseDurationSeconds)
            }
        }
    }

    fun setAudioQuizPauseDuration(sec: Int) = audioQuizManager.setPauseDuration(sec)
    fun toggleAudioQuizPause() = audioQuizManager.togglePause()
    fun skipAudioQuizPrev() = audioQuizManager.skipPrev()
    fun skipAudioQuizNext() = audioQuizManager.skipNext()
    fun stopAudioQuiz() = audioQuizManager.stop()

    fun gradeAudioQuizItem(gotIt: Boolean, question: PaperQuestionEntity) {
        audioQuizManager.markSelfGrade(gotIt)
        if (!gotIt) {
            viewModelScope.launch {
                val wrongOpt = (question.correctIndex + 1) % 4
                repository.recordMistake(question, _uiState.value.audioQuizState.sourceTitle.ifBlank { "Audio Quiz" }, wrongOpt)
                _uiState.update { it.copy(statusBannerMessage = "Added to Mistake Book") }
            }
        }
    }

    // --- 10,000+ Offline Library Queries & Bookmarks ---
    suspend fun querySchoolBooks(
        board: String, level: String, stream: String, query: String, savedOnly: Boolean, limit: Int
    ): List<StudyLibraryEntity> = repository.queryLibrary("SCHOOL", board, level, stream, query, savedOnly, limit)

    suspend fun queryCourseSyllabus(
        univ: String, level: String, query: String, savedOnly: Boolean, limit: Int
    ): List<StudyLibraryEntity> = repository.queryLibrary("COURSE", univ, level, "All", query, savedOnly, limit)

    suspend fun queryVaultItems(
        category: String,
        query: String,
        savedOnly: Boolean,
        factsOnly: Boolean,
        limit: Int
    ): List<StudyLibraryEntity> = repository.queryLibrary(
        hubType = "VAULT",
        boardOrUniv = category,
        levelOrClass = if (factsOnly) com.example.data.local.MegaFactsPointsSeed.LEVEL_TAG else "All",
        streamOrBranch = "All",
        query = query,
        bookmarkedOnly = savedOnly,
        limit = limit
    )

    fun runVaultDuplicateAudit() {
        if (_uiState.value.isAuditingDuplicates) return
        viewModelScope.launch {
            _uiState.update { it.copy(isAuditingDuplicates = true, duplicateAuditSummary = null) }
            val report = repository.auditAndDeduplicateVault()
            val refreshedCounts = repository.getLibraryCounts()
            val isHi = _uiState.value.preferences.languageCode == "hi"
            val summary = report.summaryText(isHi)
            _uiState.update {
                it.copy(
                    isAuditingDuplicates = false,
                    duplicateAuditSummary = summary,
                    duplicateAuditRemoved = report.duplicatesRemoved,
                    libraryCounts = refreshedCounts,
                    statusBannerMessage = summary
                )
            }
        }
    }

    suspend fun queryShortTricks(
        category: String, query: String, savedOnly: Boolean, limit: Int
    ): List<StudyLibraryEntity> = repository.queryLibrary("TRICK", category, "All", "All", query, savedOnly, limit)

    fun selectExpectedExamFilter(exam: String) {
        _uiState.update { it.copy(expectedExamFilter = exam) }
        analyzeExpectedQuestions(exam)
    }

    fun analyzeExpectedQuestions(exam: String = _uiState.value.expectedExamFilter) {
        if (_uiState.value.isAnalyzingExpected) return
        viewModelScope.launch {
            _uiState.update { it.copy(isAnalyzingExpected = true) }
            val state = _uiState.value
            val allQuestions = repository.getAllQuestions()
            val report = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) {
                com.example.util.ExamQuestionPredictor.analyze(
                    papers = state.questionPapers,
                    allQuestions = allQuestions,
                    currentAffairs = state.currentAffairs,
                    mistakes = state.mistakes,
                    telemetry = state.questionTelemetry,
                    selectedExam = exam
                )
            }
            _uiState.update { it.copy(isAnalyzingExpected = false, examPredictionReport = report) }
        }
    }

    fun startExpectedQuestionsQuiz(questions: List<PaperQuestionEntity>, title: String) {
        if (questions.isEmpty()) return
        val numbered = questions.mapIndexed { idx, q -> q.copy(questionNumber = idx + 1) }
        val paper = QuestionPaperEntity(
            id = "custom_expected_${System.currentTimeMillis()}",
            exam = "Predicted",
            title = title,
            year = 2026,
            durationMinutes = (numbered.size * 1.2).toInt().coerceAtLeast(10),
            totalMarks = numbered.size,
            questionCount = numbered.size,
            isMockTest = true,
            marksPerCorrect = 1.0,
            negativeMark = 0.25,
            patternSummary = "+1.0 / −0.25 · Auto-Compared High-Yield Set",
            sectionsSummary = "Top ${numbered.size} expected questions from PYQs, mocks & live news"
        )
        _uiState.update { it.clearOverlays() }
        launchSession(paper, numbered)
    }

    suspend fun loadAllQuotes(): List<StudyLibraryEntity> = repository.getAllQuotes()
    suspend fun loadAlmanacByMonth(monthShort: String): List<StudyLibraryEntity> = repository.getAlmanacByMonth(monthShort)

    fun toggleLibraryBookmark(item: StudyLibraryEntity) {
        viewModelScope.launch { repository.toggleLibraryBookmark(item.id, item.isBookmarked) }
    }

    // --- Bilingual Content Display & Distraction-Free Reading Mode ---
    fun setContentLangMode(mode: ContentLangMode) {
        viewModelScope.launch { prefsManager.setContentLangMode(mode.code) }
    }

    fun openReadingMode(items: List<ReadingItem>, initialIndex: Int = 0) {
        if (items.isEmpty()) return
        _uiState.update {
            it.copy(
                showReadingMode = true,
                readingQueue = items,
                readingInitialIndex = initialIndex.coerceIn(0, items.lastIndex)
            )
        }
    }

    fun closeReadingMode() {
        _uiState.update { it.copy(showReadingMode = false) }
    }

    fun speakReadingItem(item: ReadingItem, mode: ContentLangMode) {
        val speakText = when (mode) {
            ContentLangMode.HI -> "${item.titleHi}. ${item.bodyHi}"
            ContentLangMode.EN -> "${item.titleEn}. ${item.bodyEn}"
            ContentLangMode.BOTH -> "${item.titleEn}. ${item.bodyEn}. ${item.titleHi}. ${item.bodyHi}"
        }
        val langCode = if (mode == ContentLangMode.HI) "hi" else "en"
        val headline = if (mode == ContentLangMode.HI) item.titleHi else item.titleEn
        ttsManager.startBrief(listOf(headline to speakText.take(3500)), langCode)
    }

    fun stopReadingItem() {
        ttsManager.stop()
    }

    fun toggleReadingItemBookmark(item: ReadingItem) {
        val nextBookmarked = !item.isBookmarked
        _uiState.update { st ->
            st.copy(
                readingQueue = st.readingQueue.map {
                    if (it.id == item.id) it.copy(isBookmarked = nextBookmarked) else it
                }
            )
        }
        viewModelScope.launch {
            when {
                item.libraryEntity != null ->
                    repository.toggleLibraryBookmark(item.libraryEntity.id, item.isBookmarked)
                item.id.startsWith("ca_") ->
                    repository.toggleAffairBookmark(item.id.removePrefix("ca_"), nextBookmarked)
                item.id.startsWith("gk_") ->
                    repository.toggleGkBookmark(item.id.removePrefix("gk_"), nextBookmarked)
                item.id.startsWith("st_") ->
                    repository.toggleStateExamBookmark(item.id.removePrefix("st_"), nextBookmarked)
                item.id.startsWith("sci_") ->
                    repository.toggleScienceBookmark(item.id.removePrefix("sci_"), nextBookmarked)
                item.id.startsWith("math_") ->
                    repository.toggleMathBookmark(item.id.removePrefix("math_"), nextBookmarked)
            }
        }
    }

    override fun onCleared() {
        timerJob?.cancel()
        ttsManager.shutdown()
        audioQuizManager.shutdown()
        super.onCleared()
    }

    companion object {
        fun formatScore(value: Double): String {
            return if (value % 1.0 == 0.0) value.toInt().toString() else String.format(Locale.US, "%.2f", value)
        }
    }
}
