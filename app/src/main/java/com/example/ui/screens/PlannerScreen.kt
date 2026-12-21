package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.ui.state.MainUiState
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PlannerScreen(
    state: MainUiState,
    onBack: () -> Unit,
    onToggleSyllabus: (String, Boolean) -> Unit,
    onLogFocusSession: (String, Int, String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val accents = LocalAccents.current
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("planner_back")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column {
                Text(LocalAppStrings.current.plannerTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(
                    "Track syllabus completion & log Pomodoro focus sessions",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                label = { Text("Syllabus Checklist") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = accents.tealSoft,
                    selectedLabelColor = accents.tealInk
                ),
                modifier = Modifier.testTag("planner_tab_syllabus")
            )
            FilterChip(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                label = { Text("Pomodoro Timer") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = accents.saffronSoft,
                    selectedLabelColor = accents.saffronInk
                ),
                modifier = Modifier.testTag("planner_tab_pomodoro")
            )
        }

        if (selectedTab == 0) {
            SyllabusChecklistContent(state = state, onToggleSyllabus = onToggleSyllabus)
        } else {
            PomodoroTimerContent(state = state, onLogFocusSession = onLogFocusSession)
        }
    }
}

@Composable
private fun SyllabusChecklistContent(
    state: MainUiState,
    onToggleSyllabus: (String, Boolean) -> Unit
) {
    val accents = LocalAccents.current
    val exams = remember(state.syllabusItems) { state.syllabusItems.map { it.examName }.distinct() }
    var selectedExam by remember(exams) { mutableStateOf(exams.firstOrNull() ?: "RPSC CI") }
    val items = remember(state.syllabusItems, selectedExam) {
        state.syllabusItems.filter { it.examName == selectedExam }
    }
    val completedCount = items.count { it.isCompleted }
    val progress = if (items.isNotEmpty()) completedCount.toFloat() / items.size else 0f

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(exams) { exam ->
                    FilterChip(
                        selected = selectedExam == exam,
                        onClick = { selectedExam = exam },
                        label = { Text(exam) }
                    )
                }
            }
        }

        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("$selectedExam Progress", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("${(progress * 100).toInt()}%", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = accents.tealInk)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(8.dp)),
                        color = accents.teal,
                        trackColor = MaterialTheme.colorScheme.surfaceContainer
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        "$completedCount of ${items.size} syllabus topics mastered",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        val grouped = items.groupBy { it.moduleName }
        grouped.forEach { (moduleName, moduleItems) ->
            item(key = "hdr_$moduleName") {
                Text(
                    moduleName,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = accents.saffronInk,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
            items(moduleItems, key = { it.itemId }) { item ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onToggleSyllabus(item.itemId, !item.isCompleted) },
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = item.isCompleted,
                            onCheckedChange = { onToggleSyllabus(item.itemId, it) }
                        )
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.bodyMedium,
                            textDecoration = if (item.isCompleted) TextDecoration.LineThrough else null,
                            color = if (item.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f).padding(end = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PomodoroTimerContent(
    state: MainUiState,
    onLogFocusSession: (String, Int, String) -> Unit
) {
    val accents = LocalAccents.current
    val presets = listOf("25/5" to 25, "50/10" to 50, "15/3" to 15)
    val subjects = listOf("RPSC CI", "Rajasthan GK", "Current Affairs", "Hindi/English", "Maths & Science", "Mock Review")

    var selectedPreset by remember { mutableStateOf("25/5") }
    var targetMinutes by remember { mutableIntStateOf(25) }
    var remainingSeconds by remember { mutableIntStateOf(25 * 60) }
    var isRunning by remember { mutableStateOf(false) }
    var selectedSubject by remember { mutableStateOf("RPSC CI") }

    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
        } else if (isRunning && remainingSeconds == 0) {
            isRunning = false
            onLogFocusSession(selectedSubject, targetMinutes, "Pomodoro $selectedPreset")
        }
    }

    val mm = remainingSeconds / 60
    val ss = remainingSeconds % 60
    val progress = 1f - (remainingSeconds.toFloat() / (targetMinutes * 60).coerceAtLeast(1))
    val weekCutoff = System.currentTimeMillis() - 7L * 86_400_000L
    val weeklyMinutes = state.studySessions.filter { it.timestampMillis >= weekCutoff }.sumOf { it.durationMinutes }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        presets.forEach { (label, mins) ->
                            FilterChip(
                                selected = selectedPreset == label,
                                onClick = {
                                    isRunning = false
                                    selectedPreset = label
                                    targetMinutes = mins
                                    remainingSeconds = mins * 60
                                },
                                label = { Text(label) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                    Text(
                        text = String.format(Locale.US, "%02d:%02d", mm, ss),
                        style = MaterialTheme.typography.displayLarge,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        color = accents.heroTint
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { progress.coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(8.dp)),
                        color = accents.saffron,
                        trackColor = MaterialTheme.colorScheme.surfaceContainer
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Text("Subject Tag", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(subjects) { subj ->
                            FilterChip(
                                selected = selectedSubject == subj,
                                onClick = { selectedSubject = subj },
                                label = { Text(subj) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { isRunning = !isRunning },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            modifier = Modifier.testTag("pomodoro_start_pause")
                        ) {
                            Icon(if (isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isRunning) "Pause" else "Start")
                        }
                        OutlinedButton(
                            onClick = {
                                isRunning = false
                                remainingSeconds = targetMinutes * 60
                            },
                            modifier = Modifier.testTag("pomodoro_reset")
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Reset")
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            isRunning = false
                            val elapsedMins = ((targetMinutes * 60 - remainingSeconds) / 60).coerceAtLeast(targetMinutes)
                            onLogFocusSession(selectedSubject, elapsedMins, "Focus Log ($selectedPreset)")
                            remainingSeconds = targetMinutes * 60
                        },
                        modifier = Modifier.testTag("pomodoro_log_now")
                    ) {
                        Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Log Completed Session (${targetMinutes}m)")
                    }
                }
            }
        }

        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = accents.tealSoft
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Timer, contentDescription = null, tint = accents.tealInk)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Last 7 Days Focus", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = accents.tealInk)
                    }
                    Text(
                        String.format(Locale.US, "%.1f hrs (%dm)", weeklyMinutes / 60f, weeklyMinutes),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = accents.tealInk
                    )
                }
            }
        }

        if (state.studySessions.isNotEmpty()) {
            item {
                Text("Recent Sessions", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            items(state.studySessions.take(10), key = { it.id }) { s ->
                val dateStr = remember(s.timestampMillis) {
                    SimpleDateFormat("dd MMM · hh:mm a", Locale.US).format(Date(s.timestampMillis))
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = accents.teal, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(s.subject, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                Text("${s.mode} · $dateStr", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Text("${s.durationMinutes} min", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = accents.saffronInk)
                    }
                }
            }
        }
    }
}
