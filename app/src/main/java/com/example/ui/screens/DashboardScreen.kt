package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Landscape
import androidx.compose.material.icons.rounded.LibraryAdd
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.data.local.CurrentAffairEntity
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.EditorialCard
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.FilterChipRow
import com.example.ui.components.OfflineStatusPill
import com.example.ui.components.TagPill
import com.example.ui.state.AffairPeriod
import com.example.ui.state.MainUiState
import com.example.ui.state.StudyFilters
import com.example.ui.state.StudySection
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import com.example.util.translateLabel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

private enum class HubCategory {
    EXAMS_JOBS,
    PRACTICE_SKILLS,
    AI_CLOUD,
    LIBRARY_TOOLS
}

private data class HubToolItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val testTag: String,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    state: MainUiState,
    onOpenPeriod: (AffairPeriod) -> Unit,
    onOpenStudySection: (StudySection) -> Unit,
    onOpenRpscCi: () -> Unit,
    onOpenStateFilter: (String) -> Unit,
    onOpenPapers: () -> Unit,
    onOpenMockTests: () -> Unit,
    onOpenBookmarksSettings: () -> Unit,
    onStartDailyQuiz: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenAnalytics: () -> Unit,
    onOpenGlobalSearch: () -> Unit,
    onOpenCsTools: () -> Unit,
    onOpenPlanner: () -> Unit,
    onOpenOmrReader: () -> Unit,
    onOpenCustomDecks: () -> Unit,
    onOpenAudioQuiz: () -> Unit,
    onOpenDailyPlan: () -> Unit,
    onOpenJobVacancies: () -> Unit,
    onOpenSchoolBooks: () -> Unit,
    onOpenCourseSyllabus: () -> Unit,
    onOpenQuotesAlmanac: () -> Unit,
    onOpenVaultBrowser: () -> Unit,
    onOpenExpectedQuestions: () -> Unit,
    onOpenShortTricks: () -> Unit,
    onStartAudioBrief: () -> Unit,
    onToggleLanguage: () -> Unit,
    onToggleTheme: () -> Unit,
    onEditTargetExam: () -> Unit,
    onSelectExam: (String) -> Unit,
    onSync: () -> Unit,
    onCheckForUpdates: () -> Unit = {},
    onOpenEligibilityMatcher: () -> Unit = {},
    onOpenSalaryCalculator: () -> Unit = {},
    onOpenDeadlineCalendar: () -> Unit = {},
    onOpenTypingTest: () -> Unit = {},
    onOpenFactsQuiz: () -> Unit = {},
    onOpenCutoffTracker: () -> Unit = {},
    onOpenFitnessTracker: () -> Unit = {},
    onOpenAiTutor: () -> Unit = {},
    onOpenLiveTopicBank: () -> Unit = {},
    onRunDuplicateAudit: () -> Unit = {},
    onToggleAffairBookmark: (CurrentAffairEntity) -> Unit,
    onToggleAffairRead: (CurrentAffairEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    val isHi = state.preferences.languageCode == "hi"
    var activeSheet by remember { mutableStateOf<HubCategory?>(null) }

    val todayFormatted = remember {
        SimpleDateFormat("EEE, d MMM", Locale.US).format(Date())
    }
    val daysUntilExam = remember(state.preferences.targetExamDateIso) {
        try {
            val target = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(state.preferences.targetExamDateIso)
            if (target != null) {
                TimeUnit.MILLISECONDS.toDays(target.time - System.currentTimeMillis()).coerceAtLeast(0L)
            } else 0L
        } catch (_: Exception) { 0L }
    }
    val goalTarget = state.preferences.dailyReadGoal.coerceAtLeast(1)
    val goalProgress = (state.preferences.todayReadCount.toFloat() / goalTarget.toFloat()).coerceIn(0f, 1f)

    val filteredHighlights = remember(state.currentAffairs, state.selectedExam) {
        state.currentAffairs.filter { item ->
            state.selectedExam == "All" || item.examTags.split(",").any { it.trim() == state.selectedExam }
        }.take(3)
    }

    PullToRefreshBox(
        isRefreshing = state.isSyncing,
        onRefresh = onSync,
        modifier = modifier.fillMaxSize().testTag("dashboard_pull_refresh")
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Compact Top Bar
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 6.dp, top = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.appTitle,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "$todayFormatted · v${BuildConfig.VERSION_NAME}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontFamily = JetBrainsMonoFontFamily
                            )
                            OfflineStatusPill(isOffline = state.isOffline)
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onOpenGlobalSearch,
                            modifier = Modifier.testTag("home_search_button")
                        ) {
                            Icon(Icons.Rounded.Search, contentDescription = "Search")
                        }
                        IconButton(
                            onClick = onToggleTheme,
                            modifier = Modifier.testTag("home_theme_button")
                        ) {
                            Icon(
                                if (state.preferences.themeMode == "dark") Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                contentDescription = "Toggle theme"
                            )
                        }
                        IconButton(
                            onClick = onToggleLanguage,
                            modifier = Modifier.testTag("home_lang_button")
                        ) {
                            Icon(Icons.Rounded.Translate, contentDescription = "Switch language")
                        }
                        IconButton(
                            onClick = onOpenBookmarksSettings,
                            modifier = Modifier.testTag("home_settings_button")
                        ) {
                            Icon(Icons.Rounded.Settings, contentDescription = "Settings & bookmarks")
                        }
                    }
                }
            }

            // Hero Target Exam & Goal Card
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f)
                                    )
                                )
                            )
                            .padding(16.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Surface(
                                        shape = RoundedCornerShape(999.dp),
                                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                                        modifier = Modifier
                                            .clickable(onClick = onEditTargetExam)
                                            .testTag("hero_target_exam")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                Icons.Rounded.LocalFireDepartment,
                                                contentDescription = null,
                                                tint = accents.warning,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Text(
                                                text = "${state.preferences.streakDays}d · ${state.preferences.targetExamName} · ${daysUntilExam}d",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.SemiBold,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        text = if (isHi) "आज का लक्ष्य: ${state.preferences.todayReadCount}/$goalTarget पढ़े"
                                        else "Daily Goal: ${state.preferences.todayReadCount}/$goalTarget read",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (isHi) "${state.totalVaultItems}+ ऑफ़लाइन · 18 विषयों में 1L+/विषय · ${state.feedSourceNames.size} स्रोत"
                                        else "${state.totalVaultItems}+ offline · 100K+/topic × 18 · ${state.feedSourceNames.size} feeds",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                GoalProgressRing(
                                    progress = goalProgress,
                                    percentText = "${(goalProgress * 100).toInt()}%",
                                    trackColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                                    indicatorColor = MaterialTheme.colorScheme.primary
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = onCheckForUpdates,
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("home_check_updates_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp)
                                ) {
                                    if (state.updateState.isChecking) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(16.dp),
                                            strokeWidth = 2.dp,
                                            color = MaterialTheme.colorScheme.onPrimary
                                        )
                                    } else {
                                        Icon(Icons.Rounded.SystemUpdate, contentDescription = null, modifier = Modifier.size(17.dp))
                                    }
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        if (isHi) "अपडेट जांचें" else "Check Updates",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                                OutlinedButton(
                                    onClick = onStartAudioBrief,
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("home_audio_brief_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                                    ),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp)
                                ) {
                                    Icon(Icons.Rounded.GraphicEq, contentDescription = null, modifier = Modifier.size(17.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        if (isHi) "ऑडियो ब्रीफ" else "Audio Brief",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Duplicate audit status banner (only visible while running or after run)
            if (state.isAuditingDuplicates || state.duplicateAuditSummary != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (state.isAuditingDuplicates) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                Text(
                                    if (isHi) "सभी 8 टेबल में डुप्लीकेट जांच जारी..." else "Scanning all 8 tables for duplicates...",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium
                                )
                            } else {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = accents.success, modifier = Modifier.size(18.dp))
                                Text(
                                    state.duplicateAuditSummary.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }

            // 4 Quick Primary Actions
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuickActionPill(
                        label = if (isHi) "दैनिक क्विज़" else "Daily Quiz",
                        icon = Icons.Rounded.Quiz,
                        accent = MaterialTheme.colorScheme.primary,
                        onClick = onStartDailyQuiz,
                        testTag = "quick_daily_quiz",
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionPill(
                        label = if (isHi) "जॉब्स (${state.activeJobsCount})" else "Jobs (${state.activeJobsCount})",
                        icon = Icons.Rounded.WorkOutline,
                        accent = accents.success,
                        onClick = onOpenJobVacancies,
                        testTag = "quick_jobs",
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionPill(
                        label = if (isHi) "1L+/विषय" else "100K/Topic",
                        icon = Icons.Rounded.AutoStories,
                        accent = MaterialTheme.colorScheme.tertiary,
                        onClick = onOpenLiveTopicBank,
                        testTag = "quick_100k_bank",
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionPill(
                        label = if (isHi) "AI ट्यूटर" else "AI Tutor",
                        icon = Icons.Rounded.AutoAwesome,
                        accent = accents.warning,
                        onClick = onOpenAiTutor,
                        testTag = "quick_ai_tutor",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Simplified 2×2 Prep Hub Grid
            item {
                EditorialSectionHeader(
                    title = if (isHi) "प्रिप हब" else "Prep Hubs",
                    subtitle = if (isHi) "सभी टूल 4 साफ़ श्रेणियों में" else "All tools organized into 4 calm hubs",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PrepHubCard(
                            title = if (isHi) "परीक्षा और जॉब्स" else "Exams & Jobs",
                            subtitle = if (isHi) "${state.jobVacancies.size} भर्ती · पात्रता · सैलरी · कटऑफ़" else "${state.jobVacancies.size} jobs · Eligibility · Salary · Cutoff",
                            icon = Icons.Rounded.WorkOutline,
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                            accentColor = MaterialTheme.colorScheme.primary,
                            onClick = { activeSheet = HubCategory.EXAMS_JOBS },
                            testTag = "hub_exams_jobs",
                            modifier = Modifier.weight(1f)
                        )
                        PrepHubCard(
                            title = if (isHi) "अभ्यास व कौशल" else "Practice & Skills",
                            subtitle = if (isHi) "रैपिड क्विज़ · टाइपिंग · OMR · PET" else "Rapid Quiz · Typing · OMR · PET",
                            icon = Icons.Rounded.Bolt,
                            containerColor = accents.success.copy(alpha = 0.14f),
                            accentColor = accents.success,
                            onClick = { activeSheet = HubCategory.PRACTICE_SKILLS },
                            testTag = "hub_practice_skills",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PrepHubCard(
                            title = if (isHi) "AI और अपडेट्स" else "AI & Updates",
                            subtitle = if (isHi) "डाउट सॉल्वर · अपडेट · डुप्लीकेट जांच" else "Doubt Solver · Updates · Dedupe",
                            icon = Icons.Rounded.AutoAwesome,
                            containerColor = accents.warning.copy(alpha = 0.14f),
                            accentColor = accents.warning,
                            onClick = { activeSheet = HubCategory.AI_CLOUD },
                            testTag = "hub_ai_cloud",
                            modifier = Modifier.weight(1f)
                        )
                        PrepHubCard(
                            title = if (isHi) "लाइब्रेरी व टूल्स" else "Library & Tools",
                            subtitle = if (isHi) "1L+/विषय · NCERT · कोर्स · ट्रिक्स" else "100K/topic · Books · Courses · Tricks",
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                            accentColor = MaterialTheme.colorScheme.tertiary,
                            onClick = { activeSheet = HubCategory.LIBRARY_TOOLS },
                            testTag = "hub_library_tools",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Daily Quote & Almanac compact preview
            if (state.dailyQuote != null || state.todayAlmanacItems.isNotEmpty()) {
                item {
                    EditorialCard(
                        onClick = onOpenQuotesAlmanac,
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .testTag("home_quote_almanac_card")
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.FormatQuote,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    if (isHi) "आज का विचार और पंचांग" else "Quote & Today in History",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            state.dailyQuote?.let { quote ->
                                Text(
                                    text = if (isHi && quote.bodyHi.isNotBlank()) quote.bodyHi else quote.bodyEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            state.todayAlmanacItems.firstOrNull()?.let { day ->
                                Text(
                                    text = if (isHi && day.titleHi.isNotBlank()) "आज: ${day.titleHi}" else "Today: ${day.titleEn}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            // Current Affairs Highlights
            item {
                EditorialSectionHeader(
                    title = if (isHi) "प्रमुख करंट अफेयर्स" else "Top Headlines",
                    subtitle = "${state.currentAffairs.size} ${if (isHi) "समाचार" else "items"} · ${state.feedSourceNames.size} ${if (isHi) "स्रोत" else "RSS feeds"}",
                    actionLabel = if (isHi) "सभी देखें" else "View All",
                    onActionClick = { onOpenPeriod(AffairPeriod.DAILY) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
            item {
                FilterChipRow(
                    items = StudyFilters.exams,
                    selectedItem = state.selectedExam,
                    onSelected = onSelectExam
                )
            }
            items(filteredHighlights, key = { it.id }) { affair ->
                EditorialCard(
                    onClick = { onOpenPeriod(AffairPeriod.DAILY) },
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .testTag("home_affair_${affair.id}")
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TagPill(
                                    text = strings.translateLabel(affair.category),
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text(
                                    text = affair.dateIso,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontFamily = JetBrainsMonoFontFamily
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = { onToggleAffairRead(affair) },
                                    modifier = Modifier.testTag("home_affair_read_${affair.id}")
                                ) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = "Mark read",
                                        tint = if (affair.isRead) accents.success else MaterialTheme.colorScheme.outlineVariant
                                    )
                                }
                                BookmarkIconButton(
                                    isBookmarked = affair.isBookmarked,
                                    onToggle = { onToggleAffairBookmark(affair) },
                                    modifier = Modifier.testTag("home_affair_bookmark_${affair.id}")
                                )
                            }
                        }
                        Text(
                            text = affair.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = affair.oneLiner,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }

    // Category Modal Sheet
    activeSheet?.let { category ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val (title, tools) = when (category) {
            HubCategory.EXAMS_JOBS -> Pair(
                if (isHi) "परीक्षा और सरकारी नौकरियां" else "Exams & Jobs",
                listOf(
                    HubToolItem(
                        if (isHi) "सरकारी नौकरी (${state.jobVacancies.size}+)" else "Govt Jobs (${state.jobVacancies.size}+)",
                        if (isHi) "तिथि, योग्यता, आयु सीमा, सिलेबस, वेतन" else "Dates, syllabus, age limit, salary & links",
                        Icons.Rounded.WorkOutline, "sheet_jobs", onOpenJobVacancies
                    ),
                    HubToolItem(
                        if (isHi) "पात्रता जांच (Eligibility Matcher)" else "Eligibility Matcher",
                        if (isHi) "उम्र व शिक्षा के अनुसार योग्य परीक्षाएं" else "Match exams by age, degree & category",
                        Icons.Rounded.FactCheck, "sheet_eligibility", onOpenEligibilityMatcher
                    ),
                    HubToolItem(
                        if (isHi) "इन-हैंड सैलरी कैलकुलेटर" else "In-Hand Salary Calculator",
                        if (isHi) "DA, HRA, NPS के साथ वास्तविक वेतन" else "7th CPC Basic + DA + HRA - NPS breakdown",
                        Icons.Rounded.Payments, "sheet_salary", onOpenSalaryCalculator
                    ),
                    HubToolItem(
                        if (isHi) "कटऑफ़ ट्रैकर" else "Historical Cutoff Tracker",
                        if (isHi) "पिछले वर्षों के कटऑफ़ बनाम आपका स्कोर" else "Past exam cutoffs vs your accuracy",
                        Icons.Rounded.TrendingUp, "sheet_cutoff", onOpenCutoffTracker
                    ),
                    HubToolItem(
                        if (isHi) "अंतिम तिथि कैलेंडर व अलर्ट" else "Deadline Calendar & Alerts",
                        if (isHi) "फॉर्म की अंतिम तिथि पर रिमाइंडर सेट करें" else "Local reminders before last dates",
                        Icons.Rounded.CalendarMonth, "sheet_deadline", onOpenDeadlineCalendar
                    ),
                    HubToolItem(
                        if (isHi) "संभावित प्रश्न (Expected)" else "Expected Questions",
                        if (isHi) "पिछले पेपरों की तुलना से अनुमानित प्रश्न" else "Auto-compared high-probability topics",
                        Icons.Rounded.CompareArrows, "sheet_expected", onOpenExpectedQuestions
                    ),
                    HubToolItem(
                        if (isHi) "मॉक टेस्ट (${state.mockTestsCount})" else "Mock Tests (${state.mockTestsCount})",
                        if (isHi) "नेगेटिव मार्किंग के साथ फुल प्रैक्टिस" else "Timed mocks with detailed scoring",
                        Icons.Rounded.Checklist, "sheet_mocks", onOpenMockTests
                    ),
                    HubToolItem(
                        if (isHi) "पुराने पेपर (${state.oldPapersCount})" else "Previous Year Papers (${state.oldPapersCount})",
                        if (isHi) "हल सहित पिछले वर्षों के प्रश्न पत्र" else "Solved PYQs for revision",
                        Icons.Rounded.Description, "sheet_papers", onOpenPapers
                    )
                )
            )
            HubCategory.PRACTICE_SKILLS -> Pair(
                if (isHi) "अभ्यास और कौशल" else "Practice & Skills",
                listOf(
                    HubToolItem(
                        if (isHi) "फैक्ट्स रैपिड-फायर क्विज़" else "Facts Rapid-Fire Quiz",
                        if (isHi) "GK तथ्यों से तुरंत MCQ ड्रिल" else "Instant MCQs generated from static facts",
                        Icons.Rounded.Bolt, "sheet_facts_quiz", onOpenFactsQuiz
                    ),
                    HubToolItem(
                        if (isHi) "टाइपिंग स्पीड टेस्ट (EN/HI)" else "Typing Speed Test (EN/HI)",
                        if (isHi) "SSC/RRB टाइपिंग के लिए WPM और सटीकता" else "Live WPM & accuracy for SSC/RRB tests",
                        Icons.Rounded.Keyboard, "sheet_typing", onOpenTypingTest
                    ),
                    HubToolItem(
                        if (isHi) "OMR शीट रीडर" else "OMR Sheet Reader",
                        if (isHi) "प्रिंटेड OMR स्कोर जांचें" else "Grade practice OMR answer sheets",
                        Icons.Rounded.DocumentScanner, "sheet_omr", onOpenOmrReader
                    ),
                    HubToolItem(
                        if (isHi) "PET/PST फिजिकल ट्रैकर" else "PET/PST Fitness Tracker",
                        if (isHi) "पुलिस/आर्मी दौड़, ऊँचाई व छाती मानक" else "Run timers & physical standard logs",
                        Icons.Rounded.FitnessCenter, "sheet_fitness", onOpenFitnessTracker
                    ),
                    HubToolItem(
                        if (isHi) "ऑडियो क्विज़" else "Audio Quiz",
                        if (isHi) "सुनकर उत्तर देने का अभ्यास" else "Hands-free spoken MCQ revision",
                        Icons.Rounded.Headphones, "sheet_audio_quiz", onOpenAudioQuiz
                    ),
                    HubToolItem(
                        if (isHi) "फ्लैशकार्ड्स (${state.dueFlashcardCount} देय)" else "Flashcards (${state.dueFlashcardCount} due)",
                        if (isHi) "स्पेस्ड रिपीटिशन रिवीजन" else "Spaced repetition memory deck",
                        Icons.Rounded.Style, "sheet_flashcards", onOpenFlashcards
                    ),
                    HubToolItem(
                        if (isHi) "कस्टम डेक" else "Custom Decks",
                        if (isHi) "अपने स्वयं के नोट्स व कार्ड बनाएं" else "Build your own flashcards & MCQs",
                        Icons.Rounded.LibraryAdd, "sheet_custom_decks", onOpenCustomDecks
                    ),
                    HubToolItem(
                        if (isHi) "एनालिटिक्स और गलतियाँ" else "Analytics & Mistakes",
                        if (isHi) "सटीकता ग्राफ व गलत प्रश्नों का अभ्यास" else "Accuracy trends & mistake book",
                        Icons.Rounded.BarChart, "sheet_analytics", onOpenAnalytics
                    )
                )
            )
            HubCategory.AI_CLOUD -> Pair(
                if (isHi) "AI और अपडेट्स" else "AI & Updates",
                listOf(
                    HubToolItem(
                        if (isHi) "AI डाउट सॉल्वर व मेन्स ग्रेडर" else "AI Doubt Solver & Mains Grader",
                        if (isHi) "टेक्स्ट, फ़ोटो अपलोड या कैमरा से तुरंत हल" else "Text, image upload, or camera capture",
                        Icons.Rounded.AutoAwesome, "sheet_ai_tutor", onOpenAiTutor
                    ),
                    HubToolItem(
                        if (isHi) "ऐप अपडेट जांचें (GitHub)" else "Check App Updates (GitHub)",
                        if (isHi) "amit503591-ui/exam-prep से नवीनतम APK" else "Install latest release over current app",
                        Icons.Rounded.SystemUpdate, "sheet_update", onCheckForUpdates
                    ),
                    HubToolItem(
                        if (isHi) "डुप्लीकेट जांचें (सभी 8 टेबल)" else "Deduplicate All 8 Tables",
                        if (isHi) "पुराने व नए सभी रिकॉर्ड से डुप्लीकेट हटाएं" else "Clean duplicate rows in legacy & new data",
                        Icons.Rounded.CleaningServices, "sheet_dedupe", onRunDuplicateAudit
                    ),
                    HubToolItem(
                        if (isHi) "दैनिक अध्ययन योजना" else "Today's Study Plan",
                        if (isHi) "स्मार्ट लक्ष्य और त्वरित कार्यसूची" else "Smart daily checklist for exam prep",
                        Icons.Rounded.Today, "sheet_daily_plan", onOpenDailyPlan
                    ),
                    HubToolItem(
                        if (isHi) "सेटिंग्स और बुकमार्क" else "Settings & Bookmarks",
                        if (isHi) "भाषा, थीम, विज्ञापन बंद करें, PDF बैकअप" else "Language, theme, ads toggle & PDF backup",
                        Icons.Rounded.Settings, "sheet_settings", onOpenBookmarksSettings
                    )
                )
            )
            HubCategory.LIBRARY_TOOLS -> Pair(
                if (isHi) "लाइब्रेरी और टूल्स" else "Library & Tools",
                listOf(
                    HubToolItem(
                        if (isHi) "100K+/विषय लाइव बैंक (18 विषय)" else "100K+/Topic Live Bank (18 Topics)",
                        if (isHi) "हर विषय में 1,00,000 द्विभाषी बिंदु (तेज़ व हल्का)" else "100,000 bilingual points/topic, zero DB bloat",
                        Icons.Rounded.AutoStories, "sheet_100k_bank", onOpenLiveTopicBank
                    ),
                    HubToolItem(
                        if (isHi) "ऑफ़लाइन वॉल्ट (${state.totalVaultItems}+)" else "Offline Vault (${state.totalVaultItems}+)",
                        if (isHi) "स्टोर किए गए तथ्य, GK, साइंस व मैथ्स" else "Browse stored facts, GK, Science & Maths",
                        Icons.AutoMirrored.Rounded.MenuBook, "sheet_vault", onOpenVaultBrowser
                    ),
                    HubToolItem(
                        if (isHi) "स्कूल पुस्तकें (कक्षा 1-12)" else "School Books (Class 1–12)",
                        if (isHi) "CBSE, RBSE, ICSE, KV सभी स्ट्रीम" else "CBSE, RBSE, ICSE & KV all streams",
                        Icons.Rounded.School, "sheet_school_books", onOpenSchoolBooks
                    ),
                    HubToolItem(
                        if (isHi) "डिग्री / डिप्लोमा सिलेबस" else "University & Diploma Courses",
                        if (isHi) "विभिन्न विश्वविद्यालयों का पाठ्यक्रम" else "Degree, diploma & certificate syllabi",
                        Icons.Rounded.Public, "sheet_courses", onOpenCourseSyllabus
                    ),
                    HubToolItem(
                        if (isHi) "शॉर्ट ट्रिक्स (सभी विषय)" else "Short Tricks (All Topics)",
                        if (isHi) "तेज़ याद करने की मेमोरी ट्रिक्स" else "Fast mnemonics & exam shortcuts",
                        Icons.Rounded.Calculate, "sheet_tricks", onOpenShortTricks
                    ),
                    HubToolItem(
                        if (isHi) "सुविचार व दैनिक पंचांग" else "Quotes & Daily Almanac",
                        if (isHi) "प्रेरणादायक विचार व इतिहास की तारीखें" else "Hindi-English quotes, birthdays & events",
                        Icons.Rounded.FormatQuote, "sheet_quotes", onOpenQuotesAlmanac
                    ),
                    HubToolItem(
                        if (isHi) "CS / SQL लैब" else "CS / SQL Practice Lab",
                        if (isHi) "DBMS, OS, नेटवर्क व SQL टूल्स" else "DBMS, OS, Networks & SQL helpers",
                        Icons.Rounded.Computer, "sheet_cs_tools", onOpenCsTools
                    ),
                    HubToolItem(
                        if (isHi) "स्टडी प्लानर व सिलेबस" else "Study Planner & Syllabus",
                        if (isHi) "विषय-वार प्रगति व टाइमर" else "Track topic completion & sessions",
                        Icons.Rounded.Event, "sheet_planner", onOpenPlanner
                    ),
                    HubToolItem(
                        if (isHi) "RPSC कंप्यूटर अनुदेशक हब" else "RPSC CI Special Hub",
                        if (isHi) "RPSC CI एवं राजस्थान GK नोट्स" else "Dedicated RPSC CI & Rajasthan GK",
                        Icons.Rounded.Landscape, "sheet_rpsc", onOpenRpscCi
                    ),
                    HubToolItem(
                        if (isHi) "स्टेट GK और व्याकरण" else "State GK & Grammar",
                        if (isHi) "सभी राज्य विशेष व हिंदी/अंग्रेज़ी व्याकरण" else "State specials plus Hindi & English grammar",
                        Icons.Rounded.Translate, "sheet_state_gk", { onOpenStudySection(StudySection.STATE_EXAMS) }
                    )
                )
            )
        }

        ModalBottomSheet(
            onDismissRequest = { activeSheet = null },
            sheetState = sheetState,
            modifier = Modifier.testTag("hub_modal_sheet")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                tools.forEach { tool ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
                        onClick = {
                            activeSheet = null
                            tool.onClick()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp)
                            .testTag(tool.testTag)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    tool.icon,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    tool.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    tool.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickActionPill(
    label: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
        modifier = modifier
            .heightIn(min = 66.dp)
            .testTag(testTag)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                icon,
                contentDescription = label,
                tint = accent,
                modifier = Modifier.size(21.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun PrepHubCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    accentColor: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = containerColor,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.22f)),
        modifier = modifier
            .heightIn(min = 122.dp)
            .testTag(testTag)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(21.dp)
                    )
                }
                Icon(
                    Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = accentColor.copy(alpha = 0.85f),
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun GoalProgressRing(
    progress: Float,
    percentText: String,
    trackColor: Color,
    indicatorColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.size(60.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 6.dp.toPx()
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
            drawArc(
                color = indicatorColor,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
        Text(
            text = percentText,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            fontFamily = JetBrainsMonoFontFamily
        )
    }
}
