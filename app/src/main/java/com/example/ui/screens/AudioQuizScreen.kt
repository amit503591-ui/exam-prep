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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.PaperQuestionEntity
import com.example.data.local.QuestionPaperEntity
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.AudioQuizPhase
import com.example.util.AudioQuizState
import com.example.util.LocalAppStrings

@Composable
fun AudioQuizScreen(
    quizState: AudioQuizState,
    papers: List<QuestionPaperEntity>,
    mistakeCount: Int,
    savedMcqCount: Int,
    onBack: () -> Unit,
    onStartSource: (String) -> Unit,
    onSetPauseDuration: (Int) -> Unit,
    onTogglePause: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onStop: () -> Unit,
    onGradeCurrent: (gotIt: Boolean, question: PaperQuestionEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val accents = LocalAccents.current
    val curQ = quizState.currentQuestion
    val optLabels = listOf("A", "B", "C", "D")

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("audio_quiz_back")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column {
                Text(LocalAppStrings.current.audioQuizTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Listen to Q → A–D → Pause → Answer", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Player Card
            item {
                Surface(shape = RoundedCornerShape(22.dp), color = accents.heroTint, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.Headphones, contentDescription = null, tint = Color(0xFFF6D28B))
                            Text(
                                text = quizState.sourceTitle.ifBlank { "Pick a quiz source below" },
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White,
                                modifier = Modifier.weight(1f)
                            )
                            if (quizState.questions.isNotEmpty()) {
                                TagPill(
                                    "${quizState.currentIndex + 1}/${quizState.questions.size}",
                                    Color.White.copy(alpha = 0.16f),
                                    Color.White
                                )
                            }
                        }

                        val phaseText = when (quizState.phase) {
                            AudioQuizPhase.READING_QUESTION -> "Reading question & options…"
                            AudioQuizPhase.THINKING -> "Think time: ${quizState.thinkSecondsRemaining}s left"
                            AudioQuizPhase.READING_ANSWER -> "Reading correct answer & explanation…"
                            AudioQuizPhase.PAUSED -> "Paused"
                            AudioQuizPhase.COMPLETED -> "Session completed! ✓ ${quizState.gotItCount} got it · ${quizState.missedCount} missed"
                            AudioQuizPhase.IDLE -> "Ready for commute revision"
                        }
                        Text(phaseText, style = MaterialTheme.typography.labelMedium, color = Color(0xFF7BE0C3))

                        if (curQ != null) {
                            Text(curQ.questionText, style = MaterialTheme.typography.titleMedium, color = Color.White)
                            val opts = listOf(curQ.optionA, curQ.optionB, curQ.optionC, curQ.optionD)
                            if (quizState.phase == AudioQuizPhase.READING_ANSWER || quizState.phase == AudioQuizPhase.COMPLETED) {
                                Text(
                                    "Answer ${optLabels[curQ.correctIndex]}: ${opts[curQ.correctIndex]}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFF6D28B)
                                )
                                Text(curQ.explanation, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.85f))
                            }
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = onPrev, enabled = curQ != null) {
                                Icon(Icons.Rounded.SkipPrevious, contentDescription = "Previous", tint = Color.White)
                            }
                            Button(
                                onClick = onTogglePause,
                                enabled = curQ != null,
                                colors = ButtonDefaults.buttonColors(containerColor = accents.saffron, contentColor = Color.White),
                                modifier = Modifier.height(48.dp)
                            ) {
                                Icon(if (quizState.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (quizState.isPlaying) "Pause" else "Play")
                            }
                            IconButton(onClick = onNext, enabled = curQ != null) {
                                Icon(Icons.Rounded.SkipNext, contentDescription = "Next", tint = Color.White)
                            }
                            IconButton(onClick = onStop, enabled = curQ != null) {
                                Icon(Icons.Rounded.Stop, contentDescription = "Stop", tint = Color.White)
                            }
                        }

                        if (curQ != null) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = { onGradeCurrent(false, curQ) },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.Close, contentDescription = null, tint = Color(0xFFF5A078), modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Missed (${quizState.missedCount})", color = Color.White)
                                }
                                OutlinedButton(
                                    onClick = { onGradeCurrent(true, curQ) },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = Color(0xFF7BE0C3), modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Got It (${quizState.gotItCount})", color = Color.White)
                                }
                            }
                        }
                    }
                }
            }

            // Think Pause Control
            item {
                EditorialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Thinking Pause Before Answer", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(5, 8, 10, 15).forEach { sec ->
                                FilterChip(
                                    selected = quizState.pauseDurationSeconds == sec,
                                    onClick = { onSetPauseDuration(sec) },
                                    label = { Text("${sec}s") }
                                )
                            }
                        }
                    }
                }
            }

            // Quick Sources
            item {
                Text("Start Audio Quiz From", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        Button(onClick = { onStartSource("DAILY_CA") }) { Text("Daily CA") }
                    }
                    item {
                        OutlinedButton(onClick = { onStartSource("MISTAKES") }, enabled = mistakeCount > 0) {
                            Text("Mistakes ($mistakeCount)")
                        }
                    }
                    item {
                        OutlinedButton(onClick = { onStartSource("SAVED_MCQS") }, enabled = savedMcqCount > 0) {
                            Text("Saved MCQs ($savedMcqCount)")
                        }
                    }
                    item {
                        OutlinedButton(onClick = { onStartSource("HINDI") }) { Text("Hindi Gram.") }
                    }
                    item {
                        OutlinedButton(onClick = { onStartSource("ENGLISH") }) { Text("English Gram.") }
                    }
                }
            }

            items(papers.take(8), key = { it.id }) { paper ->
                EditorialCard(onClick = { onStartSource("PAPER:${paper.id}") }) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(paper.title, style = MaterialTheme.typography.titleSmall)
                            Text("${paper.exam} · ${paper.questionCount} questions", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Icon(Icons.Rounded.PlayArrow, contentDescription = "Start audio quiz", tint = accents.saffron)
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
