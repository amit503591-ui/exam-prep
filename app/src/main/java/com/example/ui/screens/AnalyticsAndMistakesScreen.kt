package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.MainViewModel
import com.example.ui.components.EditorialCard
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.TagPill
import com.example.ui.state.MainUiState
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings

@Composable
fun AnalyticsAndMistakesScreen(
    state: MainUiState,
    onBack: () -> Unit,
    onPracticeMistakes: () -> Unit,
    onRemoveMistake: (String) -> Unit,
    onClearMistakes: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val accents = LocalAccents.current

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("analytics_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Text("${LocalAppStrings.current.analyticsTitle} · ${LocalAppStrings.current.mistakeBookTitle}", style = MaterialTheme.typography.headlineSmall)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Summary KPI Row
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = accents.heroTint,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.LocalFireDepartment, contentDescription = null, tint = Color(0xFFF08B5A))
                            Text(
                                text = "${state.preferences.streakDays}-Day Study Streak",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AnalyticsStatTile("Attempts", "${state.attemptHistory.size}", Color(0xFFF6D28B), Modifier.weight(1f))
                            AnalyticsStatTile("Avg Accuracy", "${state.averageAccuracy}%", Color(0xFF7BE0C3), Modifier.weight(1f))
                            AnalyticsStatTile("Mistakes", "${state.mistakes.size}", Color(0xFFF5A078), Modifier.weight(1f))
                        }
                    }
                }
            }

            // Weekly Focus Hours Card
            item {
                val weekCutoff = System.currentTimeMillis() - 7L * 86_400_000L
                val weekMins = state.studySessions.filter { it.timestampMillis >= weekCutoff }.sumOf { it.durationMinutes }
                val totalSessions = state.studySessions.size
                val masteredSyllabus = state.syllabusItems.count { it.isCompleted }
                val totalSyllabus = state.syllabusItems.size.coerceAtLeast(1)
                EditorialCard {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(accents.tealSoft),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Rounded.Timer, contentDescription = null, tint = accents.teal)
                            }
                            Column {
                                Text("Weekly Focus Hours", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "$totalSessions sessions · $masteredSyllabus/$totalSyllabus syllabus done",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text(
                            text = String.format(java.util.Locale.US, "%.1f hrs", weekMins / 60f),
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = accents.tealInk
                        )
                    }
                }
            }

            // Per-Subject Mastery Progress Bars (SM-2)
            item {
                val decks = listOf(
                    "RPSC CI" to state.stateExamNotes.count { it.examBody.contains("Computer Instructor", ignoreCase = true) },
                    "Rajasthan GK" to state.stateExamNotes.count { it.examBody.equals("Rajasthan Static GK", ignoreCase = true) },
                    "Hindi" to state.stateExamNotes.count { it.examBody.equals("Hindi Grammar", ignoreCase = true) },
                    "English" to state.stateExamNotes.count { it.examBody.equals("English Grammar", ignoreCase = true) },
                    "Static GA" to state.staticGk.size,
                    "Science" to state.scienceNotes.size,
                    "Maths" to state.mathFormulas.size
                )
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        EditorialSectionHeader(
                            title = "Subject Mastery Tracker",
                            subtitle = "SM-2 cards reviewed (interval ≥ 1d)"
                        )
                        decks.forEach { (deck, total) ->
                            val mastered = state.flashcardReviews.values.count {
                                it.deck == deck && it.intervalDays >= 1
                            }
                            val frac = if (total > 0) (mastered.toFloat() / total).coerceIn(0f, 1f) else 0f
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(deck, style = MaterialTheme.typography.labelLarge)
                                    Text(
                                        "$mastered/$total (${(frac * 100).toInt()}%)",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { frac },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(4.dp)),
                                    color = accents.teal,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainer
                                )
                            }
                        }
                    }
                }
            }

            // Speed vs Accuracy 4-Quadrant Card
            item {
                val mastered = state.questionTelemetry.count { it.isCorrect && it.timeSeconds <= 45 }
                val needsSpeed = state.questionTelemetry.count { it.isCorrect && it.timeSeconds > 45 }
                val silly = state.questionTelemetry.count { !it.isCorrect && it.timeSeconds <= 45 }
                val conceptGap = state.questionTelemetry.count { !it.isCorrect && it.timeSeconds > 45 }
                val totalTel = state.questionTelemetry.size
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        EditorialSectionHeader(
                            title = "Speed vs Accuracy Quadrant",
                            subtitle = if (totalTel == 0) "Submit a mock test to classify speed (45s cutoff)" else "$totalTel questions analyzed (45s threshold)"
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            QuadrantCell("Mastered", "Fast + Right", "$mastered", accents.tealSoft, accents.tealInk, Modifier.weight(1f))
                            QuadrantCell("Needs Speed", "Slow + Right", "$needsSpeed", accents.goldSoft, accents.gold, Modifier.weight(1f))
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            QuadrantCell("Silly Mistake", "Fast + Wrong", "$silly", accents.saffronSoft, accents.saffronInk, Modifier.weight(1f))
                            QuadrantCell("Concept Gap", "Slow + Wrong", "$conceptGap", MaterialTheme.colorScheme.errorContainer, MaterialTheme.colorScheme.onErrorContainer, Modifier.weight(1f))
                        }
                    }
                }
            }

            // 30-Day Activity Heatmap
            item {
                val dayMs = 86_400_000L
                val todayBucket = System.currentTimeMillis() / dayMs
                val counts = remember(state.studySessions, state.attemptHistory, state.flashcardReviews) {
                    val map = mutableMapOf<Long, Int>()
                    state.studySessions.forEach { b ->
                        val k = b.timestampMillis / dayMs
                        map[k] = (map[k] ?: 0) + 1
                    }
                    state.attemptHistory.forEach { a ->
                        val k = a.timestampMillis / dayMs
                        map[k] = (map[k] ?: 0) + 2
                    }
                    state.flashcardReviews.values.forEach { r ->
                        val k = r.lastReviewedMillis / dayMs
                        map[k] = (map[k] ?: 0) + 1
                    }
                    map
                }
                val activeDays = (0L..29L).count { (counts[todayBucket - it] ?: 0) > 0 }
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        EditorialSectionHeader(
                            title = "30-Day Study Heatmap",
                            subtitle = "$activeDays active days in the last 30 days"
                        )
                        val rows = (29L downTo 0L).chunked(10)
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            rows.forEach { rowOffsets ->
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    rowOffsets.forEach { offset ->
                                        val intensity = counts[todayBucket - offset] ?: 0
                                        val cellColor = when {
                                            intensity == 0 -> MaterialTheme.colorScheme.surfaceContainer
                                            intensity == 1 -> accents.teal.copy(alpha = 0.28f)
                                            intensity in 2..3 -> accents.teal.copy(alpha = 0.58f)
                                            else -> accents.teal
                                        }
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(24.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(cellColor)
                                        )
                                    }
                                }
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("30 days ago", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("Less ■ ■ ■ More", style = MaterialTheme.typography.labelSmall, color = accents.tealInk)
                            Text("Today", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            // Accuracy Trend Bar Chart
            if (state.attemptHistory.isNotEmpty()) {
                item {
                    val chartItems = state.attemptHistory.take(8).reversed()
                    val barColor = accents.teal
                    val trackColor = MaterialTheme.colorScheme.surfaceContainer
                    EditorialCard {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            EditorialSectionHeader(
                                title = "Recent Accuracy Trend",
                                subtitle = "Last ${chartItems.size} mock tests & paper attempts"
                            )
                            Canvas(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(120.dp)
                            ) {
                                val count = chartItems.size.coerceAtLeast(1)
                                val gap = 12.dp.toPx()
                                val barWidth = ((size.width - gap * (count - 1)) / count).coerceAtLeast(12f)
                                chartItems.forEachIndexed { idx, attempt ->
                                    val left = idx * (barWidth + gap)
                                    drawRoundRect(
                                        color = trackColor,
                                        topLeft = Offset(left, 0f),
                                        size = Size(barWidth, size.height),
                                        cornerRadius = CornerRadius(12f, 12f)
                                    )
                                    val frac = (attempt.accuracyPercent / 100f).coerceIn(0.06f, 1f)
                                    val h = size.height * frac
                                    drawRoundRect(
                                        color = barColor,
                                        topLeft = Offset(left, size.height - h),
                                        size = Size(barWidth, h),
                                        cornerRadius = CornerRadius(12f, 12f)
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                chartItems.forEach {
                                    Text(
                                        text = "${it.accuracyPercent}%",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Recent Attempts List
            if (state.attemptHistory.isNotEmpty()) {
                item {
                    EditorialSectionHeader(title = "Attempt History")
                }
                items(state.attemptHistory.take(5), key = { it.id }) { attempt ->
                    EditorialCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = attempt.paperTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${attempt.correctCount} right · ${attempt.wrongCount} wrong · ${attempt.exam}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "${MainViewModel.formatScore(attempt.finalScore)}/${MainViewModel.formatScore(attempt.maxMarks)}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = accents.teal
                                )
                                Text(
                                    text = "${attempt.accuracyPercent}% acc",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Wrong-Answer Mistake Book
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Mistake Book", style = MaterialTheme.typography.headlineSmall)
                        Text(
                            text = "${state.mistakes.size} missed questions saved automatically",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (state.mistakes.isNotEmpty()) {
                        TextButton(onClick = onClearMistakes) {
                            Text("Clear", color = accents.saffron)
                        }
                    }
                }
            }

            if (state.mistakes.isNotEmpty()) {
                item {
                    Button(
                        onClick = onPracticeMistakes,
                        colors = ButtonDefaults.buttonColors(containerColor = accents.saffron, contentColor = Color.White),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("practice_mistakes_button")
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Practice All Mistakes (${state.mistakes.size})")
                    }
                }

                items(state.mistakes, key = { it.id }) { m ->
                    val correctOpt = listOf(m.optionA, m.optionB, m.optionC, m.optionD)[m.correctIndex]
                    EditorialCard {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    TagPill(m.subject, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                    TagPill("Missed ×${m.wrongCount}", accents.saffronSoft, accents.saffronInk)
                                }
                                IconButton(onClick = { onRemoveMistake(m.id) }) {
                                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Mark mastered")
                                }
                            }
                            Text(m.questionText, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = accents.teal, modifier = Modifier.size(16.dp))
                                Text(correctOpt, style = MaterialTheme.typography.bodySmall, color = accents.tealInk)
                            }
                            Text(m.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            } else {
                item {
                    EmptyStateCard(
                        icon = Icons.Outlined.FactCheck,
                        title = "Mistake Book is empty",
                        message = "Whenever you miss a question in a mock test, past paper, or daily quiz, it will appear here automatically."
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun AnalyticsStatTile(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = 0.1f))
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.8f)
        )
    }
}

@Composable
private fun QuadrantCell(
    title: String,
    subtitle: String,
    count: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = bg,
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(count, fontFamily = JetBrainsMonoFontFamily, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = fg)
            Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = fg)
            Text(subtitle, style = MaterialTheme.typography.labelSmall, color = fg.copy(alpha = 0.82f))
        }
    }
}
