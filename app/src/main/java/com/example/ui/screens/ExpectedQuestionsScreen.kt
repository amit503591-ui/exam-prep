package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.PaperQuestionEntity
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.EditorialCard
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.FilterChipRow
import com.example.ui.components.TagPill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import com.example.util.ExamPredictionReport
import com.example.util.ExamQuestionPredictor
import com.example.util.ExpectedQuestionItem
import com.example.util.LocalAppStrings
import com.example.util.SubjectComparisonRow

@Composable
fun ExpectedQuestionsScreen(
    report: ExamPredictionReport?,
    isLoading: Boolean,
    selectedExam: String,
    bookmarkedMcqIds: Set<String>,
    onSelectExam: (String) -> Unit,
    onRefreshAnalysis: () -> Unit,
    onStartExpectedQuiz: (List<PaperQuestionEntity>, String) -> Unit,
    onToggleBookmarkMcq: (PaperQuestionEntity, String) -> Unit,
    onOpenShortTricksForTopic: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Expected Qs, 1 = Compare Matrix

    LaunchedEffect(Unit) {
        if (report == null) onRefreshAnalysis()
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Top App Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("expected_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.expectedQuestionsTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = strings.expectedQuestionsSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            IconButton(onClick = onRefreshAnalysis, modifier = Modifier.testTag("refresh_expected_button")) {
                Icon(Icons.Rounded.Refresh, contentDescription = strings.retry, tint = accents.saffron)
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Hero Auto-Comparison Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(accents.heroTint, Color(0xFF154E45))
                            )
                        )
                        .padding(18.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = Color(0xFFF6D28B),
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = strings.autoCompareBadge,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFF6D28B),
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PredictionStatPill(
                                value = "${report?.totalQuestionsAnalyzed ?: 0}",
                                label = strings.questionsLabel,
                                modifier = Modifier.weight(1f)
                            )
                            PredictionStatPill(
                                value = "${report?.totalPapersCompared ?: 0}",
                                label = if (strings.isHindi) "पेपर" else "Papers",
                                modifier = Modifier.weight(1f)
                            )
                            PredictionStatPill(
                                value = "${report?.newsLinkedQuestionCount ?: 0}",
                                label = if (strings.isHindi) "समाचार लिंक" else "News Link",
                                modifier = Modifier.weight(1f)
                            )
                        }

                        val top15 = report?.expectedQuestions?.take(15)?.map { it.question }.orEmpty()
                        Button(
                            onClick = {
                                if (top15.isNotEmpty()) {
                                    val title = if (selectedExam == "All") {
                                        "Top ${top15.size} Most Expected Questions"
                                    } else {
                                        "$selectedExam · Top ${top15.size} Expected Mock"
                                    }
                                    onStartExpectedQuiz(top15, title)
                                }
                            },
                            enabled = top15.isNotEmpty() && !isLoading,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFE06D36),
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("practice_expected_quiz_button")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = strings.practiceTopExpected,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }

            // Exam Filter Chips
            item {
                FilterChipRow(
                    items = ExamQuestionPredictor.examFilters,
                    selectedItem = selectedExam,
                    onSelected = onSelectExam,
                    useAccentSelection = true
                )
            }

            // Segmented Tabs: Expected Questions vs Compare Matrix
            item {
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    val tabs = listOf(strings.expectedQsTab, strings.compareMatrixTab)
                    tabs.forEachIndexed { idx, label ->
                        SegmentedButton(
                            selected = selectedTab == idx,
                            onClick = { selectedTab = idx },
                            shape = SegmentedButtonDefaults.itemShape(index = idx, count = tabs.size),
                            colors = SegmentedButtonDefaults.colors(
                                activeContainerColor = accents.teal,
                                activeContentColor = Color.White,
                                inactiveContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                                inactiveContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag("expected_tab_$idx")
                        ) {
                            Text(label, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                        }
                    }
                }
            }

            if (isLoading || report == null) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = accents.saffron)
                            Text(
                                text = if (strings.isHindi) {
                                    "PYQ, मॉक, समाचार और गलतियों की तुलना हो रही है…"
                                } else {
                                    "Comparing PYQs, mocks, live news & mistakes…"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else if (selectedTab == 0) {
                if (report.expectedQuestions.isEmpty()) {
                    item {
                        EmptyStateCard(
                            icon = Icons.Rounded.CompareArrows,
                            title = strings.noResults,
                            message = if (strings.isHindi) "अन्य परीक्षा फ़िल्टर चुनकर पुनः प्रयास करें।" else "Try switching to another exam filter."
                        )
                    }
                } else {
                    itemsIndexed(
                        items = report.expectedQuestions,
                        key = { _, item -> item.question.id }
                    ) { index, item ->
                        ExpectedQuestionCard(
                            rank = index + 1,
                            item = item,
                            isBookmarked = item.question.id in bookmarkedMcqIds,
                            onToggleBookmark = { onToggleBookmarkMcq(item.question, item.sourcePaperTitle) },
                            onOpenTrick = { onOpenShortTricksForTopic(item.trickCategory) },
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                }
            } else {
                // Compare Matrix Tab
                item {
                    EditorialCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (strings.isHindi) "तुलना पद्धति (Scoring Model)" else "Auto-Comparison Formula",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (strings.isHindi) {
                                    "• PYQ आवृत्ति व भार: अधिकतम 35 अंक\n• बहु-परीक्षा समानता: अधिकतम 25 अंक\n• ताज़ा करेंट अफेयर्स लिंक: अधिकतम 25 अंक\n• आपकी कमजोर विषय/गलतियाँ: अधिकतम 15 अंक"
                                } else {
                                    "• PYQ recurrence & subject weight: up to 35 pts\n• Cross-exam overlap (SSC/UPSC/RPSC): up to 25 pts\n• Live & cached Current Affairs link: up to 25 pts\n• Your mistakes & weak-topic accuracy: up to 15 pts"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                itemsIndexed(
                    items = report.subjectComparisons,
                    key = { _, row -> row.subject }
                ) { _, row ->
                    SubjectComparisonCard(
                        row = row,
                        onOpenTrick = { onOpenShortTricksForTopic(ExamQuestionPredictor.mapSubjectToTrickCategory(row.subject)) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PredictionStatPill(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = 0.12f))
            .padding(vertical = 8.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.8f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExpectedQuestionCard(
    rank: Int,
    item: ExpectedQuestionItem,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onOpenTrick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    var expanded by remember(item.question.id) { mutableStateOf(false) }

    val (scoreBg, scoreFg) = when {
        item.expectedScore >= 80 -> accents.tealSoft to accents.tealInk
        item.expectedScore >= 65 -> accents.saffronSoft to accents.saffronInk
        else -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
    }

    EditorialCard(modifier = modifier, onClick = { expanded = !expanded }) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "#$rank",
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = accents.saffron
                    )
                    TagPill(
                        text = "${item.expectedScore}% ${if (strings.isHindi) "अपेक्षित" else "Expected"}",
                        containerColor = scoreBg,
                        contentColor = scoreFg
                    )
                    TagPill(
                        text = item.question.subject,
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BookmarkIconButton(isBookmarked = isBookmarked, onToggle = onToggleBookmark)
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Text(
                text = item.question.questionText,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface
            )

            // Reason badges (PYQ 3×, 2 Exams, News Linked, Weak Topic)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                item.reasons.forEach { reason ->
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = accents.goldSoft,
                        border = BorderStroke(0.5.dp, accents.gold.copy(alpha = 0.35f))
                    ) {
                        Text(
                            text = reason,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = accents.gold,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                }
                if (item.matchedExams.size > 1) {
                    Text(
                        text = item.matchedExams.joinToString(" · "),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            // Linked Live News Box
            if (!item.linkedAffairTitle.isNullOrBlank()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(accents.tealSoft)
                        .padding(horizontal = 10.dp, vertical = 7.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Newspaper,
                        contentDescription = null,
                        tint = accents.teal,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${if (strings.isHindi) "लिंक्ड समाचार" else "Linked News"}: ${item.linkedAffairTitle}",
                        style = MaterialTheme.typography.bodySmall,
                        color = accents.tealInk,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Mini score breakdown bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ScoreChip("PYQ ${item.pyqScore}/35")
                ScoreChip("Overlap ${item.crossExamScore}/25")
                ScoreChip("News ${item.newsScore}/25")
                if (item.personalScore > 0) ScoreChip("Weak +${item.personalScore}")
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val options = listOf(
                        item.question.optionA,
                        item.question.optionB,
                        item.question.optionC,
                        item.question.optionD
                    )
                    options.forEachIndexed { idx, opt ->
                        val isCorrect = idx == item.question.correctIndex
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    if (isCorrect) accents.tealSoft else MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.6f)
                                )
                                .padding(horizontal = 10.dp, vertical = 7.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${('A' + idx)}.",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrect) accents.tealInk else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = if (isCorrect) FontWeight.Bold else FontWeight.Normal,
                                color = if (isCorrect) accents.tealInk else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    if (item.question.explanation.isNotBlank()) {
                        Text(
                            text = "${strings.explanationLabel}: ${item.question.explanation}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.sourcePaperTitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = onOpenTrick) {
                            Icon(Icons.Rounded.Bolt, contentDescription = null, tint = accents.saffron, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(strings.viewShortTrick, style = MaterialTheme.typography.labelMedium, color = accents.saffron)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScoreChip(text: String) {
    Text(
        text = text,
        fontFamily = JetBrainsMonoFontFamily,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.8f))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    )
}

@Composable
private fun SubjectComparisonCard(
    row: SubjectComparisonRow,
    onOpenTrick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    EditorialCard(modifier = modifier) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = row.subject,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                TagPill(
                    text = "${if (strings.isHindi) "प्राथमिकता" else "Priority"} ${row.expectedWeightPct}%",
                    containerColor = accents.saffronSoft,
                    contentColor = accents.saffronInk
                )
            }
            LinearProgressIndicator(
                progress = { (row.expectedWeightPct / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = accents.saffron,
                trackColor = accents.saffronSoft
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("PYQ: ${row.pyqCount}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Mock: ${row.mockCount}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("News: ${row.newsLinkCount}", style = MaterialTheme.typography.labelSmall, color = accents.tealInk)
                Text(
                    text = if (row.userAccuracyPct != null) "Acc: ${row.userAccuracyPct}%" else "Acc: —",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (row.userAccuracyPct != null && row.userAccuracyPct < 60) accents.saffron else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onOpenTrick) {
                    Icon(Icons.Rounded.Bolt, contentDescription = null, tint = accents.teal, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(strings.viewShortTrick, style = MaterialTheme.typography.labelMedium, color = accents.teal)
                }
            }
        }
    }
}
