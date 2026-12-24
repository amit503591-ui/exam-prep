package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Landscape
import androidx.compose.material.icons.rounded.LibraryAdd
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.R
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
    onToggleAffairBookmark: (CurrentAffairEntity) -> Unit,
    onToggleAffairRead: (CurrentAffairEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    val todayFormatted = remember {
        SimpleDateFormat("EEE, d MMM yyyy", Locale.US).format(Date())
    }
    val daysUntilExam = remember(state.preferences.targetExamDateIso) {
        try {
            val target = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(state.preferences.targetExamDateIso)
            if (target != null) {
                val diff = target.time - System.currentTimeMillis()
                TimeUnit.MILLISECONDS.toDays(diff).coerceAtLeast(0L)
            } else 0L
        } catch (_: Exception) { 0L }
    }

    val filteredHighlights = remember(state.currentAffairs, state.selectedExam) {
        state.currentAffairs.filter { item ->
            state.selectedExam == "All" || item.examTags.split(",").any { it.trim() == state.selectedExam }
        }.take(4)
    }

    val goalTarget = state.preferences.dailyReadGoal.coerceAtLeast(1)
    val goalProgress = (state.preferences.todayReadCount.toFloat() / goalTarget.toFloat()).coerceIn(0f, 1f)
    val dailyCount = remember(state.currentAffairs) {
        val latest = state.currentAffairs.maxOfOrNull { it.dateIso }
        state.currentAffairs.count { it.dateIso == latest }
    }
    val weeklyCount = remember(state.currentAffairs) {
        val latestWeek = state.currentAffairs.maxOfOrNull { it.weekKey }
        state.currentAffairs.count { it.weekKey == latestWeek }
    }
    val monthlyCount = remember(state.currentAffairs) {
        val latestMonth = state.currentAffairs.maxOfOrNull { it.monthKey }
        state.currentAffairs.count { it.monthKey == latestMonth }
    }

    PullToRefreshBox(
        isRefreshing = state.isSyncing,
        onRefresh = onSync,
        modifier = modifier.fillMaxSize().testTag("dashboard_pull_refresh")
    ) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header with EN/HI toggle, offline pill & bell
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 8.dp, top = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(todayFormatted.uppercase(Locale.US), style = MaterialTheme.typography.labelMedium, color = accents.saffron, maxLines = 1)
                        OfflineStatusPill(isOffline = state.isOffline)
                    }
                    Text(
                        strings.appTitle,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onOpenGlobalSearch,
                        modifier = Modifier.testTag("open_global_search_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Global Search",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    val isDark = state.preferences.themeMode == "dark"
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = if (isDark) "Switch to Light Mode" else "Switch to Dark Mode",
                            tint = if (isDark) accents.gold else MaterialTheme.colorScheme.primary
                        )
                    }
                    Surface(
                        onClick = onToggleLanguage,
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier
                            .height(34.dp)
                            .testTag("lang_toggle_button")
                    ) {
                        Box(modifier = Modifier.padding(horizontal = 8.dp), contentAlignment = Alignment.Center) {
                            Text(
                                text = if (strings.isHindi) "EN" else "हिं",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    IconButton(onClick = onOpenBookmarksSettings, modifier = Modifier.testTag("open_bookmarks_settings_button")) {
                        BadgedBox(
                            badge = {
                                if (state.totalBookmarks > 0) {
                                    Badge(containerColor = accents.saffron, contentColor = Color.White) {
                                        Text("${state.totalBookmarks}")
                                    }
                                }
                            }
                        ) {
                            Icon(Icons.Outlined.NotificationsActive, contentDescription = "Bookmarks and reminders")
                        }
                    }
                }
            }
        }

        // Hero Brief Card with Daily Goal Ring
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(188.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(accents.heroTint)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_brief),
                    contentDescription = "Daily current affairs banner",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    accents.heroTint.copy(alpha = 0.94f),
                                    accents.heroTint.copy(alpha = 0.72f),
                                    accents.heroTint.copy(alpha = 0.25f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(strings.dailyBriefing, style = MaterialTheme.typography.labelSmall, color = Color(0xFFF3B76B))
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (strings.isHindi) "$dailyCount ताज़ा वन-लाइनर तैयार" else "$dailyCount fresh one-liners ready",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White
                            )
                            Text(
                                text = "${state.totalVaultItems}+ ${strings.offlineVaultBadge} · ${state.preferences.lastSyncSummary}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Box(modifier = Modifier.size(60.dp), contentAlignment = Alignment.Center) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                drawArc(
                                    color = Color.White.copy(alpha = 0.22f),
                                    startAngle = -90f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round)
                                )
                                drawArc(
                                    color = Color(0xFF7BE0C3),
                                    startAngle = -90f,
                                    sweepAngle = 360f * goalProgress,
                                    useCenter = false,
                                    style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round)
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "${state.preferences.todayReadCount}/$goalTarget",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                                Text(
                                    text = if (strings.isHindi) "लक्ष्य" else "goal",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { onOpenPeriod(AffairPeriod.DAILY) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE06D36), contentColor = Color.White),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.height(48.dp)
                        ) { Text(strings.readToday, style = MaterialTheme.typography.labelLarge) }

                        Surface(
                            onClick = onStartAudioBrief,
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Rounded.GraphicEq, contentDescription = "Audio brief", tint = Color.White, modifier = Modifier.size(18.dp))
                                Text(strings.listenBrief, style = MaterialTheme.typography.labelLarge, color = Color.White)
                            }
                        }

                        Surface(
                            onClick = onSync,
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (state.isSyncing) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), color = Color.White, strokeWidth = 2.dp)
                                } else {
                                    Icon(Icons.Rounded.Refresh, contentDescription = "Sync", tint = Color.White, modifier = Modifier.size(18.dp))
                                }
                                Text(strings.syncLabel, style = MaterialTheme.typography.labelLarge, color = Color.White)
                            }
                        }
                    }
                }
            }
        }

        // Streak + Target Exam Countdown Row
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                EditorialCard(modifier = Modifier.weight(1f), onClick = onOpenAnalytics) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(accents.saffronSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.LocalFireDepartment, contentDescription = null, tint = accents.saffron, modifier = Modifier.size(20.dp))
                        }
                        Column {
                            Text("${state.preferences.streakDays} ${strings.streakLabel}", style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = if (strings.isHindi) "${state.averageAccuracy}% औसत सटीकता" else "${state.averageAccuracy}% avg accuracy",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                EditorialCard(modifier = Modifier.weight(1f), onClick = onEditTargetExam) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(accents.tealSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.Event, contentDescription = null, tint = accents.teal, modifier = Modifier.size(20.dp))
                        }
                        Column {
                            Text("$daysUntilExam ${strings.daysLeft}", style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = state.preferences.targetExamName,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Daily Quiz / Flashcards / Analytics Quick Row
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickToolChip(strings.dailyQuiz, Icons.Rounded.Quiz, accents.saffron, accents.saffronSoft, onStartDailyQuiz, Modifier.weight(1f))
                QuickToolChip(strings.flashcards, Icons.Rounded.Style, accents.teal, accents.tealSoft, onOpenFlashcards, Modifier.weight(1f))
                QuickToolChip(
                    label = if (state.mistakes.isNotEmpty()) "${strings.mistakeBook} (${state.mistakes.size})" else strings.analytics,
                    icon = Icons.Rounded.BarChart,
                    tint = MaterialTheme.colorScheme.primary,
                    bg = MaterialTheme.colorScheme.primaryContainer,
                    onClick = onOpenAnalytics,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickToolChip(
                    label = strings.csLab,
                    icon = Icons.Rounded.Memory,
                    tint = MaterialTheme.colorScheme.primary,
                    bg = MaterialTheme.colorScheme.primaryContainer,
                    onClick = onOpenCsTools,
                    modifier = Modifier.weight(1f).testTag("open_cs_tools_chip")
                )
                val sylDone = state.syllabusItems.count { it.isCompleted }
                val sylTotal = state.syllabusItems.size
                QuickToolChip(
                    label = if (sylTotal > 0) "${strings.studyPlanner} ($sylDone/$sylTotal)" else strings.studyPlanner,
                    icon = Icons.Rounded.Checklist,
                    tint = accents.teal,
                    bg = accents.tealSoft,
                    onClick = onOpenPlanner,
                    modifier = Modifier.weight(1f).testTag("open_planner_chip")
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickToolChip(
                    label = strings.dailyPlan,
                    icon = Icons.Rounded.Today,
                    tint = accents.gold,
                    bg = accents.goldSoft,
                    onClick = onOpenDailyPlan,
                    modifier = Modifier.weight(1f).testTag("open_daily_plan_chip")
                )
                QuickToolChip(
                    label = strings.omrReader,
                    icon = Icons.Rounded.DocumentScanner,
                    tint = accents.saffron,
                    bg = accents.saffronSoft,
                    onClick = onOpenOmrReader,
                    modifier = Modifier.weight(1f).testTag("open_omr_reader_chip")
                )
                QuickToolChip(
                    label = strings.audioQuiz,
                    icon = Icons.Rounded.Headphones,
                    tint = accents.teal,
                    bg = accents.tealSoft,
                    onClick = onOpenAudioQuiz,
                    modifier = Modifier.weight(1f).testTag("open_audio_quiz_chip")
                )
                QuickToolChip(
                    label = strings.customDecks,
                    icon = Icons.Rounded.LibraryAdd,
                    tint = MaterialTheme.colorScheme.primary,
                    bg = MaterialTheme.colorScheme.primaryContainer,
                    onClick = onOpenCustomDecks,
                    modifier = Modifier.weight(1f).testTag("open_custom_decks_chip")
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            EditorialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("open_govt_jobs_card"),
                onClick = onOpenJobVacancies
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(accents.saffronSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WorkOutline,
                            contentDescription = strings.govtJobs,
                            tint = accents.saffronInk,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${strings.govtJobs} · ${state.activeJobsCount} ${strings.activeJobsLabel}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = strings.govtJobsSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = strings.govtJobs,
                        tint = accents.saffronInk,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            // Prominent one-tap Check for Updates card on Home Dashboard
            val upd = state.updateState
            EditorialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("home_check_updates_card"),
                onClick = onCheckForUpdates
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (upd.releaseInfo?.isUpdateAvailable == true) accents.saffronSoft else accents.tealSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        if (upd.isChecking) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = accents.tealInk
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Rounded.SystemUpdate,
                                contentDescription = strings.checkForUpdates,
                                tint = if (upd.releaseInfo?.isUpdateAvailable == true) accents.saffronInk else accents.tealInk,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (upd.releaseInfo?.isUpdateAvailable == true) {
                                "${strings.updateAvailableTitle}: v${upd.releaseInfo.versionName}"
                            } else {
                                "${strings.appUpdatesTitle} · v${BuildConfig.VERSION_NAME}"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = upd.statusMessage
                                ?: if (strings.isHindi) "GitHub से नया साइन APK जाँचें व ओवर-इंस्टॉल करें"
                                else "Tap to check GitHub for the latest signed APK",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Button(
                        onClick = onCheckForUpdates,
                        enabled = !upd.isChecking && !upd.isDownloading,
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(48.dp).testTag("home_check_updates_button")
                    ) {
                        Text(
                            text = if (upd.isChecking) strings.checkingUpdates.take(10) else strings.checkUpdateShort,
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            // High-Impact Predictor & Short Tricks Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                EditorialCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("open_expected_questions_card"),
                    onClick = onOpenExpectedQuestions
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(accents.tealSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CompareArrows,
                                contentDescription = strings.expectedQuestionsTitle,
                                tint = accents.tealInk,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (strings.isHindi) "संभावित प्रश्न" else "Expected Qs",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (strings.isHindi) "ऑटो-कम्पेयर" else "Auto-Compare",
                                style = MaterialTheme.typography.bodySmall,
                                color = accents.tealInk,
                                maxLines = 1
                            )
                        }
                    }
                }
                EditorialCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("open_short_tricks_card"),
                    onClick = onOpenShortTricks
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(accents.goldSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = strings.shortTricksTitle,
                                tint = accents.gold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (strings.isHindi) "शॉर्ट ट्रिक्स" else "Short Tricks",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (state.libraryCounts.trickCount > 0) "${state.libraryCounts.trickCount} · 20 Topics" else "20 Topics",
                                style = MaterialTheme.typography.bodySmall,
                                color = accents.gold,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            // 2x2 Offline Library Hubs: Class 1-12, Courses/Univ, Quotes & Days, 10k+ Vault
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuickToolChip(
                        label = if (state.libraryCounts.schoolCount > 0) "${strings.schoolBooksTitle.substringBefore(" &")} (${state.libraryCounts.schoolCount})" else strings.schoolBooksTitle.substringBefore(" &"),
                        icon = Icons.AutoMirrored.Rounded.MenuBook,
                        tint = accents.teal,
                        bg = accents.tealSoft,
                        onClick = onOpenSchoolBooks,
                        modifier = Modifier.weight(1f).testTag("open_school_books_chip")
                    )
                    QuickToolChip(
                        label = if (state.libraryCounts.courseCount > 0) "${if (strings.isHindi) "डिप्लोमा/डिग्री" else "Univ Syllabus"} (${state.libraryCounts.courseCount})" else if (strings.isHindi) "डिप्लोमा/डिग्री" else "Univ Syllabus",
                        icon = Icons.Rounded.School,
                        tint = MaterialTheme.colorScheme.primary,
                        bg = MaterialTheme.colorScheme.primaryContainer,
                        onClick = onOpenCourseSyllabus,
                        modifier = Modifier.weight(1f).testTag("open_courses_chip")
                    )
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuickToolChip(
                        label = strings.quotesAlmanacTitle,
                        icon = Icons.Rounded.FormatQuote,
                        tint = accents.gold,
                        bg = accents.goldSoft,
                        onClick = onOpenQuotesAlmanac,
                        modifier = Modifier.weight(1f).testTag("open_quotes_almanac_chip")
                    )
                    QuickToolChip(
                        label = "${state.totalVaultItems}+ ${if (strings.isHindi) "ऑफ़लाइन" else "Vault"}",
                        icon = Icons.Rounded.AutoAwesome,
                        tint = accents.saffron,
                        bg = accents.saffronSoft,
                        onClick = onOpenVaultBrowser,
                        modifier = Modifier.weight(1f).testTag("open_vault_browser_chip")
                    )
                }
            }
            val dq = state.dailyQuote
            if (dq != null) {
                Spacer(modifier = Modifier.height(10.dp))
                EditorialCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("dashboard_daily_quote_card"),
                    onClick = onOpenQuotesAlmanac
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.FormatQuote, contentDescription = null, tint = accents.saffron, modifier = Modifier.size(18.dp))
                            Text(strings.quoteOfDay, style = MaterialTheme.typography.labelMedium, color = accents.saffronInk, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.weight(1f))
                            TagPill("HI + EN", accents.tealSoft, accents.tealInk)
                        }
                        Text(dq.bodyHi, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), maxLines = 2, overflow = TextOverflow.Ellipsis)
                        Text(dq.bodyEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        val firstAlm = state.todayAlmanacItems.firstOrNull()
                        if (firstAlm != null) {
                            Text(
                                text = "📅 ${if (strings.isHindi) firstAlm.titleHi else firstAlm.titleEn}",
                                style = MaterialTheme.typography.labelSmall,
                                color = accents.tealInk,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Timeline Strip
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                EditorialSectionHeader(title = strings.timelineTitle)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    HorizonTile(strings.periodDaily, "$dailyCount", accents.saffron, accents.saffronSoft, { onOpenPeriod(AffairPeriod.DAILY) }, Modifier.weight(1f))
                    HorizonTile(strings.periodWeekly, "$weeklyCount", MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer, { onOpenPeriod(AffairPeriod.WEEKLY) }, Modifier.weight(1f))
                    HorizonTile(strings.periodMonthly, "$monthlyCount", accents.teal, accents.tealSoft, { onOpenPeriod(AffairPeriod.MONTHLY) }, Modifier.weight(1f))
                    HorizonTile(strings.periodYearly, "${state.currentAffairs.size}", accents.gold, accents.goldSoft, { onOpenPeriod(AffairPeriod.YEARLY) }, Modifier.weight(1f))
                }
            }
        }

        // Study Vault Grid
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                EditorialSectionHeader(title = "${strings.studyVaultTitle} (${state.totalVaultItems}+)")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    VaultTile(strings.studyStaticGa, "${state.staticGk.size} ${strings.itemsLabel}", Icons.Rounded.Public, MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer, { onOpenStudySection(StudySection.STATIC_GK) }, Modifier.weight(1f))
                    VaultTile(strings.studyScience, "${state.scienceNotes.size} ${strings.itemsLabel}", Icons.Rounded.Science, accents.teal, accents.tealSoft, { onOpenStudySection(StudySection.SCIENCE) }, Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    VaultTile(strings.studyMaths, "${state.mathFormulas.size} ${strings.itemsLabel}", Icons.Rounded.Calculate, accents.gold, accents.goldSoft, { onOpenStudySection(StudySection.MATHS) }, Modifier.weight(1f))
                    VaultTile(strings.studyState, "${state.stateExamNotes.size} ${strings.itemsLabel}", Icons.Rounded.Public, accents.teal, accents.tealSoft, { onOpenStudySection(StudySection.STATE_EXAMS) }, Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    VaultTile(strings.mockTests, "${state.mockTestsCount} ${strings.itemsLabel}", Icons.Rounded.AutoAwesome, accents.saffron, accents.saffronSoft, onOpenMockTests, Modifier.weight(1f))
                    VaultTile(strings.oldPapers, "${state.oldPapersCount} ${strings.itemsLabel}", Icons.Rounded.Description, MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer, onOpenPapers, Modifier.weight(1f))
                }
                val rpscCiCount = remember(state.stateExamNotes) {
                    state.stateExamNotes.count { it.examBody.contains("Computer Instructor", ignoreCase = true) }
                }
                EditorialCard(
                    modifier = Modifier.fillMaxWidth().testTag("open_rpsc_ci_card"),
                    onClick = onOpenRpscCi
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier.size(42.dp).clip(RoundedCornerShape(12.dp)).background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.Computer, contentDescription = "RPSC Basic Computer Instructor", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("RPSC Basic Computer Instructor", style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(
                                "$rpscCiCount Paper-I & II modules · Examples, GK & Mocks",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Open RPSC notes",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuickToolChip(
                        label = strings.translateLabel("Rajasthan GK"),
                        icon = Icons.Rounded.Landscape,
                        tint = accents.saffron,
                        bg = accents.saffronSoft,
                        onClick = { onOpenStateFilter("Rajasthan GK") },
                        modifier = Modifier.weight(1f).testTag("open_raj_gk_chip")
                    )
                    QuickToolChip(
                        label = strings.translateLabel("Hindi Grammar"),
                        icon = Icons.Rounded.Translate,
                        tint = accents.teal,
                        bg = accents.tealSoft,
                        onClick = { onOpenStateFilter("Hindi Grammar") },
                        modifier = Modifier.weight(1f).testTag("open_hindi_chip")
                    )
                    QuickToolChip(
                        label = strings.translateLabel("English Grammar"),
                        icon = Icons.AutoMirrored.Rounded.MenuBook,
                        tint = MaterialTheme.colorScheme.primary,
                        bg = MaterialTheme.colorScheme.primaryContainer,
                        onClick = { onOpenStateFilter("English Grammar") },
                        modifier = Modifier.weight(1f).testTag("open_english_chip")
                    )
                }
            }
        }

        // Exam Filter Bar
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                EditorialSectionHeader(
                    title = strings.filterByExam,
                    actionLabel = strings.viewAll,
                    onActionClick = { onOpenPeriod(AffairPeriod.DAILY) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                FilterChipRow(StudyFilters.exams, state.selectedExam, onSelectExam, useAccentSelection = true)
            }
        }

        items(filteredHighlights, key = { it.id }) { affair ->
            DashboardOneLinerCard(
                affair = affair,
                onToggleBookmark = { onToggleAffairBookmark(affair) },
                onToggleRead = { onToggleAffairRead(affair) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
    }
}

@Composable
private fun QuickToolChip(
    label: String,
    icon: ImageVector,
    tint: Color,
    bg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = bg,
        border = BorderStroke(1.dp, tint.copy(alpha = 0.22f)),
        modifier = modifier.height(54.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.height(2.dp))
            Text(label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = tint, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun HorizonTile(
    title: String,
    count: String,
    accent: Color,
    bg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(70.dp).testTag("horizon_${title.lowercase()}"),
        shape = RoundedCornerShape(14.dp),
        color = bg,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.22f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(count, style = MaterialTheme.typography.titleLarge, color = accent)
            Text(title, style = MaterialTheme.typography.labelSmall, color = accent.copy(alpha = 0.9f), maxLines = 1)
        }
    }
}

@Composable
private fun VaultTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    EditorialCard(modifier = modifier, onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier.size(42.dp).clip(RoundedCornerShape(12.dp)).background(iconBg),
                contentAlignment = Alignment.Center
            ) { Icon(icon, contentDescription = title, tint = iconTint, modifier = Modifier.size(21.dp)) }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
            }
        }
    }
}

@Composable
private fun DashboardOneLinerCard(
    affair: CurrentAffairEntity,
    onToggleBookmark: () -> Unit,
    onToggleRead: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    EditorialCard(modifier = modifier, onClick = onToggleRead) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    TagPill(
                        text = affair.category,
                        containerColor = if (affair.isFromLiveFeed) accents.saffronSoft else MaterialTheme.colorScheme.primaryContainer,
                        contentColor = if (affair.isFromLiveFeed) accents.saffronInk else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(affair.dateIso, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (affair.isRead) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Read", tint = accents.teal, modifier = Modifier.size(16.dp))
                    }
                    BookmarkIconButton(isBookmarked = affair.isBookmarked, onToggle = onToggleBookmark)
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(affair.oneLiner, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(13.dp))
                Text(affair.examTags.replace(",", " · "), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}
