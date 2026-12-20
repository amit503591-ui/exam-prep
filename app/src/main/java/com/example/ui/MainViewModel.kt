package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.DailyPulseApp
import com.example.data.local.BookmarkedMcqEntity
import com.example.data.local.CurrentAffairEntity
import com.example.data.local.FlashcardReviewEntity
import com.example.data.local.MathFormulaEntity
import com.example.data.local.PaperQuestionEntity
import com.example.data.local.QuestionPaperEntity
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
import com.example.util.BriefTtsManager
import com.example.util.PdfDigestExporter
import com.example.util.ScorecardSharer
import com.example.util.SolvedPaperPdfExporter
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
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

    private val _uiState = MutableStateFlow(MainUiState(isOffline = !repository.isNetworkAvailable()))
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch { repository.seedIfNeeded() }

        viewModelScope.launch {
            ttsManager.state.collect { playback ->
                _uiState.update { it.copy(ttsState = playback) }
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
        showPlanner = false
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

    fun setShowCustomMockBuilder(show: Boolean) {
        _uiState.update { it.copy(showCustomMockBuilder = show) }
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

        viewModelScope.launch {
            repository.recordPaperAttempt(paper, scoreInt, formatted, correct, wrong, session.questions.size, finalScore, maxMarks)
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

    override fun onCleared() {
        timerJob?.cancel()
        ttsManager.shutdown()
        super.onCleared()
    }

    companion object {
        fun formatScore(value: Double): String {
            return if (value % 1.0 == 0.0) value.toInt().toString() else String.format(Locale.US, "%.2f", value)
        }
    }
}
