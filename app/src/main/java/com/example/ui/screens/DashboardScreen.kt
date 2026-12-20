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
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Landscape
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Translate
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
    onStartAudioBrief: () -> Unit,
    onToggleLanguage: () -> Unit,
    onToggleTheme: () -> Unit,
    onEditTargetExam: () -> Unit,
    onSelectExam: (String) -> Unit,
    onSync: () -> Unit,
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
                                text = "$dailyCount fresh one-liners ready",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White
                            )
                            Text(
                                text = state.preferences.lastSyncSummary,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.8f),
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
                                Text("goal", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.7f))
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
                            Text("${state.averageAccuracy}% avg accuracy", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                    label = "CS & Grammar Tools",
                    icon = Icons.Rounded.Memory,
                    tint = MaterialTheme.colorScheme.primary,
                    bg = MaterialTheme.colorScheme.primaryContainer,
                    onClick = onOpenCsTools,
                    modifier = Modifier.weight(1f).testTag("open_cs_tools_chip")
                )
                val sylDone = state.syllabusItems.count { it.isCompleted }
                val sylTotal = state.syllabusItems.size
                QuickToolChip(
                    label = if (sylTotal > 0) "Planner ($sylDone/$sylTotal)" else "Study Planner",
                    icon = Icons.Rounded.Checklist,
                    tint = accents.teal,
                    bg = accents.tealSoft,
                    onClick = onOpenPlanner,
                    modifier = Modifier.weight(1f).testTag("open_planner_chip")
                )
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
                    HorizonTile("Daily", "$dailyCount", accents.saffron, accents.saffronSoft, { onOpenPeriod(AffairPeriod.DAILY) }, Modifier.weight(1f))
                    HorizonTile("Weekly", "$weeklyCount", MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer, { onOpenPeriod(AffairPeriod.WEEKLY) }, Modifier.weight(1f))
                    HorizonTile("Monthly", "$monthlyCount", accents.teal, accents.tealSoft, { onOpenPeriod(AffairPeriod.MONTHLY) }, Modifier.weight(1f))
                    HorizonTile("Yearly", "${state.currentAffairs.size}", accents.gold, accents.goldSoft, { onOpenPeriod(AffairPeriod.YEARLY) }, Modifier.weight(1f))
                }
            }
        }

        // Study Vault Grid
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                EditorialSectionHeader(title = strings.studyVaultTitle)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    VaultTile("Static GA", "${state.staticGk.size} topics", Icons.Rounded.Public, MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer, { onOpenStudySection(StudySection.STATIC_GK) }, Modifier.weight(1f))
                    VaultTile("Science", "${state.scienceNotes.size} notes", Icons.Rounded.Science, accents.teal, accents.tealSoft, { onOpenStudySection(StudySection.SCIENCE) }, Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    VaultTile("Maths Formulas", "${state.mathFormulas.size} + ex.", Icons.Rounded.Calculate, accents.gold, accents.goldSoft, { onOpenStudySection(StudySection.MATHS) }, Modifier.weight(1f))
                    VaultTile("State Exams", "${state.stateExamNotes.size} states GK", Icons.Rounded.Public, accents.teal, accents.tealSoft, { onOpenStudySection(StudySection.STATE_EXAMS) }, Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    VaultTile("Mock Tests", "${state.mockTestsCount} patterns", Icons.Rounded.AutoAwesome, accents.saffron, accents.saffronSoft, onOpenMockTests, Modifier.weight(1f))
                    VaultTile("Old Papers", "${state.oldPapersCount} past sets", Icons.Rounded.Description, MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer, onOpenPapers, Modifier.weight(1f))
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
                        label = "Rajasthan GK",
                        icon = Icons.Rounded.Landscape,
                        tint = accents.saffron,
                        bg = accents.saffronSoft,
                        onClick = { onOpenStateFilter("Rajasthan GK") },
                        modifier = Modifier.weight(1f).testTag("open_raj_gk_chip")
                    )
                    QuickToolChip(
                        label = "Hindi Grammar",
                        icon = Icons.Rounded.Translate,
                        tint = accents.teal,
                        bg = accents.tealSoft,
                        onClick = { onOpenStateFilter("Hindi Grammar") },
                        modifier = Modifier.weight(1f).testTag("open_hindi_chip")
                    )
                    QuickToolChip(
                        label = "English Gram.",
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
                    actionLabel = "See All",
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
