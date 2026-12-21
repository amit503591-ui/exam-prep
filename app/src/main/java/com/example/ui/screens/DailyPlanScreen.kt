package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.EditorialCard
import com.example.ui.state.MainUiState
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings

@Composable
fun DailyPlanScreen(
    state: MainUiState,
    onBack: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onPracticeMistakes: () -> Unit,
    onOpenDailyAffairs: () -> Unit,
    onToggleSyllabus: (String, Boolean) -> Unit,
    onOpenAudioQuiz: () -> Unit,
    onOpenOmrReader: () -> Unit,
    onStartDailyQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val accents = LocalAccents.current
    val unreadAffairs = state.currentAffairs.count { !it.isRead }
    val nextSyllabus = state.syllabusItems.filter { !it.isCompleted }.take(3)
    val doneSyllabus = state.syllabusItems.count { it.isCompleted }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("daily_plan_back")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column {
                Text(LocalAppStrings.current.dailyPlanTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Smart daily queue built from your activity", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(shape = RoundedCornerShape(20.dp), color = accents.heroTint, modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = Color(0xFFF6D28B), modifier = Modifier.size(32.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Target: ${state.preferences.targetExamName}", style = MaterialTheme.typography.titleMedium, color = Color.White)
                            Text(
                                "Streak: ${state.preferences.streakDays} days · Syllabus: $doneSyllabus/${state.syllabusItems.size}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }

            item {
                PlanActionRow(
                    title = if (state.dueFlashcardCount > 0) "Revise ${state.dueFlashcardCount} Due SM-2 Flashcards" else "Review Flashcards Deck",
                    subtitle = "Spaced repetition keeps formulas & facts fresh",
                    icon = Icons.Rounded.Style,
                    tint = accents.teal,
                    bg = accents.tealSoft,
                    done = state.dueFlashcardCount == 0 && state.flashcardReviews.isNotEmpty(),
                    onClick = onOpenFlashcards
                )
            }

            item {
                PlanActionRow(
                    title = if (state.mistakes.isNotEmpty()) "Clear ${state.mistakes.size} Mistake Book Questions" else "Mistake Book Clear!",
                    subtitle = if (state.mistakes.isNotEmpty()) "Correct answers auto-remove items from Mistake Book" else "Keep practicing mocks to catch weak spots",
                    icon = Icons.Rounded.Quiz,
                    tint = accents.saffron,
                    bg = accents.saffronSoft,
                    done = state.mistakes.isEmpty(),
                    onClick = if (state.mistakes.isNotEmpty()) onPracticeMistakes else onStartDailyQuiz
                )
            }

            item {
                PlanActionRow(
                    title = "Read Today's Current Affairs ($unreadAffairs unread)",
                    subtitle = "Stay updated with cached daily one-liners offline",
                    icon = Icons.Rounded.Newspaper,
                    tint = MaterialTheme.colorScheme.primary,
                    bg = MaterialTheme.colorScheme.primaryContainer,
                    done = unreadAffairs == 0,
                    onClick = onOpenDailyAffairs
                )
            }

            if (nextSyllabus.isNotEmpty()) {
                item {
                    Text("Next Syllabus Milestones (check off inline)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                }
                items(nextSyllabus.size) { idx ->
                    val syl = nextSyllabus[idx]
                    EditorialCard(onClick = { onToggleSyllabus(syl.itemId, !syl.isCompleted) }) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = syl.isCompleted,
                                onCheckedChange = { onToggleSyllabus(syl.itemId, it) }
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(syl.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                Text("${syl.examName} · ${syl.moduleName}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }

            item {
                Text("Quick Power Tools", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    PlanToolTile("Audio Quiz", "Hands-free TTS", Icons.Rounded.Headphones, accents.teal, accents.tealSoft, onOpenAudioQuiz, Modifier.weight(1f))
                    PlanToolTile("OMR Reader", "Upload / Camera", Icons.Rounded.DocumentScanner, accents.saffron, accents.saffronSoft, onOpenOmrReader, Modifier.weight(1f))
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun PlanActionRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    bg: Color,
    done: Boolean,
    onClick: () -> Unit
) {
    EditorialCard(onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(shape = RoundedCornerShape(12.dp), color = bg) {
                Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.padding(10.dp).size(22.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(
                imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.PlayArrow,
                contentDescription = if (done) "Done" else "Start",
                tint = if (done) tint else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PlanToolTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    bg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    EditorialCard(modifier = modifier, onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Surface(shape = RoundedCornerShape(10.dp), color = bg) {
                Icon(icon, contentDescription = title, tint = tint, modifier = Modifier.padding(8.dp).size(20.dp))
            }
            Column {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
