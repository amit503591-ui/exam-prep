package com.example

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Newspaper
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MainViewModel
import com.example.ui.components.AdsterraBanner
import com.example.ui.components.AudioBriefBar
import com.example.ui.components.NoteEditorDialog
import com.example.ui.components.TargetExamDialog
import com.example.ui.screens.AnalyticsAndMistakesScreen
import com.example.ui.screens.AudioQuizScreen
import com.example.ui.screens.BookmarksAndSettingsScreen
import com.example.ui.screens.CsToolsScreen
import com.example.ui.screens.CurrentAffairsScreen
import com.example.ui.screens.CustomDeckScreen
import com.example.ui.screens.CustomMockSheet
import com.example.ui.screens.DailyPlanScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.JobVacanciesScreen
import com.example.ui.screens.OmrReaderScreen
import com.example.ui.screens.CoursesSyllabusScreen
import com.example.ui.screens.PaperPracticeScreen
import com.example.ui.screens.PapersScreen
import com.example.ui.screens.PlannerScreen
import com.example.ui.screens.QuotesAlmanacScreen
import com.example.ui.screens.SchoolBooksScreen
import com.example.ui.screens.ExpectedQuestionsScreen
import com.example.ui.screens.ReadingModeScreen
import com.example.ui.screens.ShortTricksScreen
import com.example.ui.screens.StudyHubScreen
import com.example.cloud.configureAppCheck
import com.example.ui.screens.AiTutorScreen
import com.example.ui.screens.CutoffTrackerScreen
import com.example.ui.screens.DeadlineCalendarScreen
import com.example.ui.screens.EligibilityMatcherScreen
import com.example.ui.screens.FactsQuizScreen
import com.example.ui.screens.FitnessTrackerScreen
import com.example.ui.screens.LiveTopicBankScreen
import com.example.ui.screens.SalaryCalculatorScreen
import com.example.ui.screens.TypingTestScreen
import com.example.ui.screens.VaultBrowserScreen
import com.example.ui.state.AffairPeriod
import com.example.ui.state.AppTab
import com.example.ui.state.MainUiState
import com.example.ui.state.PapersMode
import com.example.ui.theme.DailyPulseTheme
import com.example.ui.theme.LocalAccents
import com.example.util.ContentLangMode
import com.example.util.LocalAppStrings
import com.example.util.stringsForLanguage

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Must run before setContent, ViewModels, or any Firebase call
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        handleIntentTab(intent)

        setContent {
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            val appStrings = remember(state.preferences.languageCode) {
                stringsForLanguage(state.preferences.languageCode)
            }
            CompositionLocalProvider(LocalAppStrings provides appStrings) {
                DailyPulseTheme(
                    themeMode = state.preferences.themeMode,
                    fontScale = state.preferences.fontScale,
                    readingComfort = state.preferences.readingComfort
                ) {
                    DailyPulseRoot(state = state, viewModel = viewModel)
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIntentTab(intent)
    }

    private fun handleIntentTab(intent: Intent?) {
        when (intent?.getStringExtra("open_tab")) {
            "affairs" -> viewModel.selectTab(AppTab.AFFAIRS)
            "daily_quiz" -> viewModel.startDailyCurrentAffairsQuiz()
            "omr_reader" -> viewModel.setShowOmrReader(true)
            "cs_tools" -> viewModel.setShowCsTools(true)
            "planner" -> viewModel.setShowPlanner(true)
            "jobs" -> viewModel.setShowJobVacancies(true)
        }
    }
}

private data class NavDestination(
    val tab: AppTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val navDestinations = listOf(
    NavDestination(AppTab.HOME, Icons.Rounded.Home, Icons.Outlined.Home),
    NavDestination(AppTab.AFFAIRS, Icons.Rounded.Newspaper, Icons.Outlined.Newspaper),
    NavDestination(AppTab.STUDY, Icons.Rounded.AutoStories, Icons.Outlined.AutoStories),
    NavDestination(AppTab.PAPERS, Icons.Rounded.Description, Icons.Outlined.Description)
)

@Composable
private fun DailyPulseRoot(
    state: MainUiState,
    viewModel: MainViewModel
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var showTargetExamDialog by remember { mutableStateOf(false) }

    LaunchedEffect(state.statusBannerMessage) {
        val msg = state.statusBannerMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.clearBannerMessage()
    }

    val showChrome = state.activePaperSession == null &&
        !state.showBookmarksAndSettings &&
        !state.showFlashcards &&
        !state.showAnalytics &&
        !state.showGlobalSearch &&
        !state.showCsTools &&
        !state.showPlanner &&
        !state.showOmrReader &&
        !state.showCustomDecks &&
        !state.showAudioQuiz &&
        !state.showDailyPlan &&
        !state.showJobVacancies &&
        !state.showSchoolBooks &&
        !state.showCourseSyllabus &&
        !state.showQuotesAlmanac &&
        !state.showVaultBrowser &&
        !state.showExpectedQuestions &&
        !state.showShortTricks &&
        !state.showReadingMode &&
        !state.showEligibilityMatcher &&
        !state.showSalaryCalculator &&
        !state.showDeadlineCalendar &&
        !state.showTypingTest &&
        !state.showFactsQuiz &&
        !state.showCutoffTracker &&
        !state.showFitnessTracker &&
        !state.showAiTutor &&
        !state.showLiveTopicBank

    if (showChrome && state.selectedTab != AppTab.HOME) {
        BackHandler { viewModel.selectTab(AppTab.HOME) }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                Column {
                    AudioBriefBar(
                        ttsState = state.ttsState,
                        onNext = viewModel::nextAudioItem,
                        onStop = viewModel::stopAudioBrief
                    )
                    if (showChrome && !state.isOffline && state.preferences.adsEnabled) {
                        AdsterraBanner()
                    }
                    if (showChrome && !useRail) {
                        BottomNavBar(selectedTab = state.selectedTab, onSelectTab = viewModel::selectTab)
                    }
                }
            }
        ) { innerPadding ->
            Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                if (showChrome && useRail) {
                    SideNavRail(selectedTab = state.selectedTab, onSelectTab = viewModel::selectTab)
                }
                Box(modifier = Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.TopCenter) {
                    val contentModifier = Modifier.fillMaxSize().widthIn(max = 860.dp)

                    when {
                        state.showReadingMode && state.readingQueue.isNotEmpty() -> {
                            ReadingModeScreen(
                                items = state.readingQueue,
                                initialIndex = state.readingInitialIndex,
                                initialLangMode = ContentLangMode.fromCode(state.preferences.contentLangMode),
                                isSpeaking = state.ttsState.isPlaying,
                                onChangeLangMode = viewModel::setContentLangMode,
                                onToggleBookmark = viewModel::toggleReadingItemBookmark,
                                onSpeakItem = viewModel::speakReadingItem,
                                onStopSpeaking = viewModel::stopReadingItem,
                                onClose = viewModel::closeReadingMode,
                                modifier = contentModifier
                            )
                        }
                        state.activePaperSession != null -> {
                            PaperPracticeScreen(
                                session = state.activePaperSession,
                                bookmarkedMcqIds = state.bookmarkedMcqs.keys,
                                onClose = viewModel::closePaperPractice,
                                onSelectOption = viewModel::selectAnswer,
                                onToggleReveal = viewModel::toggleRevealAnswer,
                                onGoToQuestion = viewModel::goToQuestion,
                                onToggleFlag = viewModel::toggleFlagQuestion,
                                onToggleBookmarkMcq = viewModel::toggleBookmarkMcq,
                                onTogglePause = viewModel::togglePauseSession,
                                onSubmit = viewModel::submitPaperSession,
                                onRestart = viewModel::restartPaperSession,
                                onShareScorecard = { viewModel.shareScorecardImage(state.activePaperSession) },
                                onExportSolvedPdf = { viewModel.exportSolvedPaperPdf(state.activePaperSession) },
                                modifier = contentModifier
                            )
                        }
                        state.showGlobalSearch -> {
                            GlobalSearchScreen(
                                state = state,
                                onBack = { viewModel.setShowGlobalSearch(false) },
                                onOpenAffairs = { viewModel.openAffairsWithPeriod(AffairPeriod.DAILY) },
                                onOpenStudySection = viewModel::openStudySection,
                                onOpenStateFilter = viewModel::openStateFilter,
                                onStartPaper = { paperId ->
                                    viewModel.setShowGlobalSearch(false)
                                    viewModel.startPaperPractice(paperId)
                                },
                                modifier = contentModifier
                            )
                        }
                        state.showCsTools -> {
                            CsToolsScreen(
                                onBack = { viewModel.setShowCsTools(false) },
                                onStartGrammarQuiz = viewModel::startGrammarQuiz,
                                modifier = contentModifier
                            )
                        }
                        state.showPlanner -> {
                            PlannerScreen(
                                state = state,
                                onBack = { viewModel.setShowPlanner(false) },
                                onToggleSyllabus = viewModel::toggleSyllabusItem,
                                onLogFocusSession = viewModel::logStudySession,
                                modifier = contentModifier
                            )
                        }
                        state.showOmrReader -> {
                            OmrReaderScreen(
                                papers = state.questionPapers,
                                onLoadPaperAnswerKey = viewModel::loadPaperAnswerKey,
                                onBack = { viewModel.setShowOmrReader(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showCustomDecks -> {
                            CustomDeckScreen(
                                cards = state.customCards,
                                onBack = { viewModel.setShowCustomDecks(false) },
                                onSaveCard = viewModel::saveCustomCard,
                                onImportCards = viewModel::importCustomCards,
                                onDeleteCard = viewModel::deleteCustomCard,
                                onPracticeCustomMcqs = viewModel::practiceCustomMcqs,
                                modifier = contentModifier
                            )
                        }
                        state.showAudioQuiz -> {
                            AudioQuizScreen(
                                quizState = state.audioQuizState,
                                papers = state.questionPapers,
                                mistakeCount = state.mistakes.size,
                                savedMcqCount = state.bookmarkedMcqs.size,
                                onBack = { viewModel.setShowAudioQuiz(false) },
                                onStartSource = viewModel::startAudioQuizSource,
                                onSetPauseDuration = viewModel::setAudioQuizPauseDuration,
                                onTogglePause = viewModel::toggleAudioQuizPause,
                                onPrev = viewModel::skipAudioQuizPrev,
                                onNext = viewModel::skipAudioQuizNext,
                                onStop = viewModel::stopAudioQuiz,
                                onGradeCurrent = viewModel::gradeAudioQuizItem,
                                modifier = contentModifier
                            )
                        }
                        state.showDailyPlan -> {
                            DailyPlanScreen(
                                state = state,
                                onBack = { viewModel.setShowDailyPlan(false) },
                                onOpenFlashcards = { viewModel.setShowFlashcards(true) },
                                onPracticeMistakes = viewModel::startMistakesDrill,
                                onOpenDailyAffairs = { viewModel.openAffairsWithPeriod(AffairPeriod.DAILY) },
                                onToggleSyllabus = viewModel::toggleSyllabusItem,
                                onOpenAudioQuiz = { viewModel.setShowAudioQuiz(true) },
                                onOpenOmrReader = { viewModel.setShowOmrReader(true) },
                                onStartDailyQuiz = viewModel::startDailyCurrentAffairsQuiz,
                                modifier = contentModifier
                            )
                        }
                        state.showJobVacancies -> {
                            JobVacanciesScreen(
                                vacancies = state.jobVacancies,
                                onToggleBookmark = { viewModel.toggleJobBookmark(it.id, it.isBookmarked) },
                                onBack = { viewModel.setShowJobVacancies(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showSchoolBooks -> {
                            SchoolBooksScreen(
                                totalCount = state.libraryCounts.schoolCount,
                                contentLangMode = ContentLangMode.fromCode(state.preferences.contentLangMode),
                                onChangeContentLangMode = viewModel::setContentLangMode,
                                onOpenReadingMode = viewModel::openReadingMode,
                                onQuery = viewModel::querySchoolBooks,
                                onToggleBookmark = viewModel::toggleLibraryBookmark,
                                onBack = { viewModel.setShowSchoolBooks(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showCourseSyllabus -> {
                            CoursesSyllabusScreen(
                                totalCount = state.libraryCounts.courseCount,
                                contentLangMode = ContentLangMode.fromCode(state.preferences.contentLangMode),
                                onChangeContentLangMode = viewModel::setContentLangMode,
                                onOpenReadingMode = viewModel::openReadingMode,
                                onQuery = viewModel::queryCourseSyllabus,
                                onToggleBookmark = viewModel::toggleLibraryBookmark,
                                onBack = { viewModel.setShowCourseSyllabus(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showQuotesAlmanac -> {
                            QuotesAlmanacScreen(
                                contentLangMode = ContentLangMode.fromCode(state.preferences.contentLangMode),
                                onChangeContentLangMode = viewModel::setContentLangMode,
                                onOpenReadingMode = viewModel::openReadingMode,
                                onLoadQuotes = viewModel::loadAllQuotes,
                                onLoadAlmanac = viewModel::loadAlmanacByMonth,
                                onToggleBookmark = viewModel::toggleLibraryBookmark,
                                onBack = { viewModel.setShowQuotesAlmanac(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showVaultBrowser -> {
                            VaultBrowserScreen(
                                totalCount = state.totalVaultItems,
                                contentLangMode = ContentLangMode.fromCode(state.preferences.contentLangMode),
                                isBuildingFiftyK = state.isBuildingFiftyK,
                                fiftyKInserted = state.fiftyKInserted,
                                fiftyKTarget = state.fiftyKTarget,
                                isBuildingFactsVault = state.isBuildingFactsVault,
                                factsInserted = state.factsInserted,
                                factsTarget = state.factsTarget,
                                isAuditingDuplicates = state.isAuditingDuplicates,
                                duplicateAuditSummary = state.duplicateAuditSummary,
                                onRunDuplicateAudit = viewModel::runVaultDuplicateAudit,
                                onChangeContentLangMode = viewModel::setContentLangMode,
                                onOpenReadingMode = viewModel::openReadingMode,
                                onQuery = viewModel::queryVaultItems,
                                onToggleBookmark = viewModel::toggleLibraryBookmark,
                                onBack = { viewModel.setShowVaultBrowser(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showExpectedQuestions -> {
                            ExpectedQuestionsScreen(
                                report = state.examPredictionReport,
                                isLoading = state.isAnalyzingExpected,
                                selectedExam = state.expectedExamFilter,
                                bookmarkedMcqIds = state.bookmarkedMcqs.keys,
                                onSelectExam = viewModel::selectExpectedExamFilter,
                                onRefreshAnalysis = { viewModel.analyzeExpectedQuestions(state.expectedExamFilter) },
                                onStartExpectedQuiz = viewModel::startExpectedQuestionsQuiz,
                                onToggleBookmarkMcq = viewModel::toggleBookmarkMcq,
                                onOpenShortTricksForTopic = { topic -> viewModel.setShowShortTricks(true, topic) },
                                onBack = { viewModel.setShowExpectedQuestions(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showShortTricks -> {
                            ShortTricksScreen(
                                initialCategory = state.shortTricksInitialCategory,
                                totalCount = state.libraryCounts.trickCount,
                                contentLangMode = ContentLangMode.fromCode(state.preferences.contentLangMode),
                                onChangeContentLangMode = viewModel::setContentLangMode,
                                onOpenReadingMode = viewModel::openReadingMode,
                                onQuery = viewModel::queryShortTricks,
                                onToggleBookmark = viewModel::toggleLibraryBookmark,
                                onBack = { viewModel.setShowShortTricks(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showEligibilityMatcher -> {
                            EligibilityMatcherScreen(
                                vacancies = state.jobVacancies,
                                onOpenJobs = { viewModel.setShowJobVacancies(true) },
                                onBack = { viewModel.setShowEligibilityMatcher(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showSalaryCalculator -> {
                            SalaryCalculatorScreen(
                                onBack = { viewModel.setShowSalaryCalculator(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showDeadlineCalendar -> {
                            DeadlineCalendarScreen(
                                vacancies = state.jobVacancies,
                                onBack = { viewModel.setShowDeadlineCalendar(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showTypingTest -> {
                            TypingTestScreen(
                                onBack = { viewModel.setShowTypingTest(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showFactsQuiz -> {
                            FactsQuizScreen(
                                staticGk = state.staticGk,
                                onBack = { viewModel.setShowFactsQuiz(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showCutoffTracker -> {
                            CutoffTrackerScreen(
                                averageMockAccuracy = state.averageAccuracy,
                                onBack = { viewModel.setShowCutoffTracker(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showFitnessTracker -> {
                            FitnessTrackerScreen(
                                onBack = { viewModel.setShowFitnessTracker(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showAiTutor -> {
                            AiTutorScreen(
                                onBack = { viewModel.setShowAiTutor(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showLiveTopicBank -> {
                            LiveTopicBankScreen(
                                contentLangMode = ContentLangMode.fromCode(state.preferences.contentLangMode),
                                onOpenReadingMode = viewModel::openReadingMode,
                                onBack = { viewModel.setShowLiveTopicBank(false) },
                                modifier = contentModifier
                            )
                        }
                        state.showFlashcards -> {
                            FlashcardsScreen(
                                state = state,
                                onBack = { viewModel.setShowFlashcards(false) },
                                onRateCard = viewModel::rateFlashcard,
                                modifier = contentModifier
                            )
                        }
                        state.showAnalytics -> {
                            AnalyticsAndMistakesScreen(
                                state = state,
                                onBack = { viewModel.setShowAnalytics(false) },
                                onPracticeMistakes = viewModel::startMistakesDrill,
                                onRemoveMistake = viewModel::removeMistake,
                                onClearMistakes = viewModel::clearAllMistakes,
                                modifier = contentModifier
                            )
                        }
                        state.showBookmarksAndSettings -> {
                            BookmarksAndSettingsScreen(
                                state = state,
                                onBack = { viewModel.setShowBookmarksAndSettings(false) },
                                onUpdateReminder = viewModel::updateReminder,
                                onSendTestNotification = viewModel::sendTestNotification,
                                onSelectTheme = viewModel::setThemeMode,
                                onSelectLanguage = viewModel::setLanguageCode,
                                onSelectFontScale = viewModel::setFontScale,
                                onSelectReadingComfort = viewModel::setReadingComfort,
                                onUpdateDailyGoal = viewModel::setDailyGoal,
                                onEditTargetExam = { showTargetExamDialog = true },
                                onExportWeeklyPdf = { viewModel.exportPdfDigest(AffairPeriod.WEEKLY) },
                                onExportMonthlyPdf = { viewModel.exportPdfDigest(AffairPeriod.MONTHLY) },
                                onExportBackup = viewModel::exportBackupJson,
                                onImportBackup = viewModel::importBackupJson,
                                onSyncNow = viewModel::syncDailyAffairs,
                                onAssignToFolder = viewModel::assignBookmarkToFolder,
                                onRemoveFromFolder = viewModel::removeBookmarkFromFolder,
                                onPracticeBookmarkedMcqs = viewModel::practiceBookmarkedMcqs,
                                onRemoveBookmarkedMcq = viewModel::removeBookmarkedMcq,
                                onRemoveAffairBookmark = { id -> viewModel.toggleAffairBookmark(id, true) },
                                onRemoveGkBookmark = { id -> viewModel.toggleGkBookmark(id, true) },
                                onRemoveStateExamBookmark = { id -> viewModel.toggleStateExamBookmark(id, true) },
                                onRemoveScienceBookmark = { id -> viewModel.toggleScienceBookmark(id, true) },
                                onRemoveMathBookmark = { id -> viewModel.toggleMathBookmark(id, true) },
                                onRemoveJobBookmark = { id -> viewModel.toggleJobBookmark(id, true) },
                                onSaveUpdateSettings = viewModel::saveUpdateSettings,
                                onCheckForUpdate = { slug -> viewModel.checkForAppUpdate(slug, isAutoCheck = false) },
                                onDownloadAndInstallUpdate = viewModel::downloadAndInstallUpdate,
                                onInstallDownloadedApk = viewModel::installDownloadedApk,
                                onToggleAds = viewModel::setAdsEnabled,
                                onSelectContentLangMode = viewModel::setContentLangMode,
                                onRunDuplicateAudit = viewModel::runVaultDuplicateAudit,
                                modifier = contentModifier
                            )
                        }
                        else -> when (state.selectedTab) {
                            AppTab.HOME -> DashboardScreen(
                                state = state,
                                onOpenPeriod = viewModel::openAffairsWithPeriod,
                                onOpenStudySection = viewModel::openStudySection,
                                onOpenRpscCi = viewModel::openRpscComputerInstructor,
                                onOpenStateFilter = viewModel::openStateFilter,
                                onOpenPapers = { viewModel.openPapersWithMode(PapersMode.OLD_PAPERS) },
                                onOpenMockTests = { viewModel.openPapersWithMode(PapersMode.MOCK_TESTS) },
                                onOpenBookmarksSettings = { viewModel.setShowBookmarksAndSettings(true) },
                                onStartDailyQuiz = viewModel::startDailyCurrentAffairsQuiz,
                                onOpenFlashcards = { viewModel.setShowFlashcards(true) },
                                onOpenAnalytics = { viewModel.setShowAnalytics(true) },
                                onOpenGlobalSearch = { viewModel.setShowGlobalSearch(true) },
                                onOpenCsTools = { viewModel.setShowCsTools(true) },
                                onOpenPlanner = { viewModel.setShowPlanner(true) },
                                onOpenOmrReader = { viewModel.setShowOmrReader(true) },
                                onOpenCustomDecks = { viewModel.setShowCustomDecks(true) },
                                onOpenAudioQuiz = { viewModel.setShowAudioQuiz(true) },
                                onOpenDailyPlan = { viewModel.setShowDailyPlan(true) },
                                onOpenJobVacancies = { viewModel.setShowJobVacancies(true) },
                                onOpenSchoolBooks = { viewModel.setShowSchoolBooks(true) },
                                onOpenCourseSyllabus = { viewModel.setShowCourseSyllabus(true) },
                                onOpenQuotesAlmanac = { viewModel.setShowQuotesAlmanac(true) },
                                onOpenVaultBrowser = { viewModel.setShowVaultBrowser(true) },
                                onOpenExpectedQuestions = { viewModel.setShowExpectedQuestions(true) },
                                onOpenShortTricks = { viewModel.setShowShortTricks(true, "All") },
                                onStartAudioBrief = { viewModel.startAudioBrief(state.currentAffairs) },
                                onToggleLanguage = {
                                    val next = if (state.preferences.languageCode == "hi") "en" else "hi"
                                    viewModel.setLanguageCode(next)
                                },
                                onToggleTheme = {
                                    val next = if (state.preferences.themeMode == "dark") "light" else "dark"
                                    viewModel.setThemeMode(next)
                                },
                                onEditTargetExam = { showTargetExamDialog = true },
                                onSelectExam = viewModel::selectExam,
                                onSync = viewModel::syncDailyAffairs,
                                onCheckForUpdates = { viewModel.checkForAppUpdate(state.preferences.updateRepoSlug, isAutoCheck = false) },
                                onOpenEligibilityMatcher = { viewModel.setShowEligibilityMatcher(true) },
                                onOpenSalaryCalculator = { viewModel.setShowSalaryCalculator(true) },
                                onOpenDeadlineCalendar = { viewModel.setShowDeadlineCalendar(true) },
                                onOpenTypingTest = { viewModel.setShowTypingTest(true) },
                                onOpenFactsQuiz = { viewModel.setShowFactsQuiz(true) },
                                onOpenCutoffTracker = { viewModel.setShowCutoffTracker(true) },
                                onOpenFitnessTracker = { viewModel.setShowFitnessTracker(true) },
                                onOpenAiTutor = { viewModel.setShowAiTutor(true) },
                                onOpenLiveTopicBank = { viewModel.setShowLiveTopicBank(true) },
                                onRunDuplicateAudit = viewModel::runVaultDuplicateAudit,
                                onToggleAffairBookmark = { viewModel.toggleAffairBookmark(it.id, it.isBookmarked) },
                                onToggleAffairRead = { viewModel.toggleAffairRead(it.id, it.isRead) },
                                modifier = contentModifier
                            )
                            AppTab.AFFAIRS -> CurrentAffairsScreen(
                                state = state,
                                onSelectPeriod = viewModel::selectPeriod,
                                onSelectCalendarDate = viewModel::selectCalendarDate,
                                onSelectExam = viewModel::selectExam,
                                onSelectCategory = viewModel::selectCategory,
                                onQueryChange = viewModel::updateSearchQuery,
                                onSync = viewModel::syncDailyAffairs,
                                onStartAudio = viewModel::startAudioBrief,
                                onExportPdf = viewModel::exportPdfDigest,
                                onEditNote = viewModel::openNoteEditor,
                                onToggleBookmark = { viewModel.toggleAffairBookmark(it.id, it.isBookmarked) },
                                onToggleRead = { viewModel.toggleAffairRead(it.id, it.isRead) },
                                onOpenReadingMode = viewModel::openReadingMode,
                                modifier = contentModifier
                            )
                            AppTab.STUDY -> StudyHubScreen(
                                state = state,
                                onSelectSection = viewModel::selectStudySection,
                                onSelectGkSection = viewModel::selectGkSection,
                                onSelectStateFilter = viewModel::selectStateFilter,
                                onSelectScienceBranch = viewModel::selectScienceBranch,
                                onSelectMathTopic = viewModel::selectMathTopic,
                                onQueryChange = viewModel::updateStudySearch,
                                onToggleGkBookmark = { viewModel.toggleGkBookmark(it.id, it.isBookmarked) },
                                onToggleStateExamBookmark = { viewModel.toggleStateExamBookmark(it.id, it.isBookmarked) },
                                onToggleScienceBookmark = { viewModel.toggleScienceBookmark(it.id, it.isBookmarked) },
                                onToggleMathBookmark = { viewModel.toggleMathBookmark(it.id, it.isBookmarked) },
                                onOpenFlashcards = { viewModel.setShowFlashcards(true) },
                                onOpenShortTricks = { topic -> viewModel.setShowShortTricks(true, topic) },
                                onOpenReadingMode = viewModel::openReadingMode,
                                onChangeContentLangMode = viewModel::setContentLangMode,
                                onEditNote = viewModel::openNoteEditor,
                                modifier = contentModifier
                            )
                            AppTab.PAPERS -> PapersScreen(
                                state = state,
                                onSelectMode = viewModel::selectPapersMode,
                                onSelectExam = viewModel::selectPaperExam,
                                onToggleDownload = { viewModel.togglePaperDownloaded(it.id, it.isDownloaded) },
                                onStartPractice = { viewModel.startPaperPractice(it.id) },
                                onOpenCustomMock = { viewModel.setShowCustomMockBuilder(true) },
                                onOpenAnalytics = { viewModel.setShowAnalytics(true) },
                                modifier = contentModifier
                            )
                        }
                    }
                }
            }
        }
    }

    // Modal Overlays
    if (state.showCustomMockBuilder) {
        CustomMockSheet(
            onDismiss = { viewModel.setShowCustomMockBuilder(false) },
            onCreate = viewModel::startCustomMock
        )
    }

    state.editingNoteTarget?.let { target ->
        NoteEditorDialog(
            target = target,
            onDismiss = viewModel::closeNoteEditor,
            onSave = { text -> viewModel.savePersonalNote(target.itemKey, target.itemTitle, text) }
        )
    }

    if (showTargetExamDialog) {
        TargetExamDialog(
            currentName = state.preferences.targetExamName,
            currentDateIso = state.preferences.targetExamDateIso,
            onDismiss = { showTargetExamDialog = false },
            onSave = { name, dateIso ->
                showTargetExamDialog = false
                viewModel.setTargetExam(name, dateIso)
            }
        )
    }

    val updRelease = state.updateState.releaseInfo
    if (state.updateState.showUpdateDialog && updRelease != null && updRelease.isUpdateAvailable) {
        val strings = LocalAppStrings.current
        AlertDialog(
            onDismissRequest = viewModel::dismissUpdateDialog,
            title = { Text("${strings.updateAvailableTitle}: ${updRelease.tagName}") },
            text = {
                Text("${strings.releaseNotesLabel}:\n${updRelease.releaseNotes.take(400)}\n\n${strings.updateSideloadNote}")
            },
            confirmButton = {
                Button(onClick = viewModel::downloadAndInstallUpdate) {
                    Text(strings.updateNow)
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissUpdateDialog) {
                    Text(strings.updateLater)
                }
            }
        )
    }
}

@Composable
private fun BottomNavBar(selectedTab: AppTab, onSelectTab: (AppTab) -> Unit) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest, tonalElevation = 0.dp) {
        navDestinations.forEach { dest ->
            val selected = dest.tab == selectedTab
            val label = when (dest.tab) {
                AppTab.HOME -> strings.navHome
                AppTab.AFFAIRS -> strings.navAffairs
                AppTab.STUDY -> strings.navStudy
                AppTab.PAPERS -> strings.navTests
            }
            NavigationBarItem(
                selected = selected,
                onClick = { onSelectTab(dest.tab) },
                icon = { Icon(if (selected) dest.selectedIcon else dest.unselectedIcon, contentDescription = label) },
                label = { Text(label, style = MaterialTheme.typography.labelLarge) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = accents.saffronInk,
                    selectedTextColor = MaterialTheme.colorScheme.onBackground,
                    indicatorColor = accents.saffronSoft,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier.testTag("nav_${dest.tab.name.lowercase()}")
            )
        }
    }
}

@Composable
private fun SideNavRail(selectedTab: AppTab, onSelectTab: (AppTab) -> Unit) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    NavigationRail(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest, modifier = Modifier.fillMaxHeight()) {
        Spacer(modifier = Modifier.weight(1f))
        navDestinations.forEach { dest ->
            val selected = dest.tab == selectedTab
            val label = when (dest.tab) {
                AppTab.HOME -> strings.navHome
                AppTab.AFFAIRS -> strings.navAffairs
                AppTab.STUDY -> strings.navStudy
                AppTab.PAPERS -> strings.navTests
            }
            NavigationRailItem(
                selected = selected,
                onClick = { onSelectTab(dest.tab) },
                icon = { Icon(if (selected) dest.selectedIcon else dest.unselectedIcon, contentDescription = label) },
                label = { Text(label, style = MaterialTheme.typography.labelLarge) },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = accents.saffronInk,
                    selectedTextColor = MaterialTheme.colorScheme.onBackground,
                    indicatorColor = accents.saffronSoft,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
        Spacer(modifier = Modifier.weight(1f))
    }
}
