package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed as gridItemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.MainViewModel
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.state.ActivePaperSession
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaperPracticeScreen(
    session: ActivePaperSession,
    bookmarkedMcqIds: Set<String>,
    onClose: () -> Unit,
    onSelectOption: (String, Int) -> Unit,
    onToggleReveal: (String) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onToggleFlag: (String) -> Unit,
    onToggleBookmarkMcq: (com.example.data.local.PaperQuestionEntity, String) -> Unit,
    onTogglePause: () -> Unit,
    onSubmit: () -> Unit,
    onRestart: () -> Unit,
    onShareScorecard: () -> Unit,
    onExportSolvedPdf: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onClose() }
    val accents = LocalAccents.current
    var showPaletteSheet by remember { mutableStateOf(false) }
    var omrGridMode by remember { mutableStateOf(false) }
    val paper = session.paper
    val question = session.questions[session.currentIndex]
    val selectedOption = session.selectedAnswers[question.id]
    val revealed = question.id in session.revealedQuestions || session.isSubmitted
    val options = listOf(question.optionA, question.optionB, question.optionC, question.optionD)
    val labels = listOf("A", "B", "C", "D")
    val progress = (session.selectedAnswers.size.toFloat() / session.questions.size.coerceAtLeast(1).toFloat())

    val mins = (session.remainingSeconds / 60).coerceAtLeast(0)
    val secs = (session.remainingSeconds % 60).coerceAtLeast(0)
    val timerText = String.format(Locale.US, "%02d:%02d", mins, secs)
    val lowTime = session.remainingSeconds <= 120

    Column(modifier = modifier.fillMaxSize()) {
        // Top Header with Live Timer for Mock Tests
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onClose,
                modifier = Modifier.testTag("practice_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = paper.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1
                )
                Text(
                    text = "Q${session.currentIndex + 1}/${session.questions.size} · ${paper.patternSummary}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            if (paper.isMockTest && !session.isSubmitted) {
                IconButton(onClick = onTogglePause, modifier = Modifier.testTag("pause_timer_button")) {
                    Icon(
                        imageVector = if (session.isPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                        contentDescription = if (session.isPaused) "Resume timer" else "Pause timer",
                        tint = accents.saffron
                    )
                }
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (lowTime) accents.saffronSoft else MaterialTheme.colorScheme.primaryContainer)
                        .padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Timer,
                        contentDescription = "Time remaining",
                        tint = if (lowTime) accents.saffron else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = timerText,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (lowTime) accents.saffronInk else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            if (!session.isSubmitted) {
                TextButton(
                    onClick = { omrGridMode = !omrGridMode },
                    modifier = Modifier.testTag("toggle_omr_mode_button")
                ) {
                    Text(
                        text = if (omrGridMode) "Card" else "OMR",
                        style = MaterialTheme.typography.labelLarge,
                        color = accents.teal
                    )
                }
                IconButton(
                    onClick = { showPaletteSheet = true },
                    modifier = Modifier.testTag("open_palette_sheet_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.GridView,
                        contentDescription = "Question palette",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                TextButton(
                    onClick = onSubmit,
                    modifier = Modifier.testTag("submit_paper_button")
                ) {
                    Text(
                        text = "Submit",
                        style = MaterialTheme.typography.labelLarge,
                        color = accents.saffron
                    )
                }
            }
        }

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp),
            color = accents.teal,
            trackColor = MaterialTheme.colorScheme.surfaceContainer
        )

        // Question Palette Row
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(session.questions) { idx, q ->
                val isCurrent = idx == session.currentIndex
                val isFlagged = q.id in session.flaggedQuestions
                val ans = session.selectedAnswers[q.id]
                val bg = when {
                    session.isSubmitted && ans == q.correctIndex -> accents.teal
                    session.isSubmitted && ans != null && ans != q.correctIndex -> accents.saffron
                    isCurrent -> MaterialTheme.colorScheme.primary
                    isFlagged -> accents.goldSoft
                    ans != null -> accents.tealSoft
                    else -> MaterialTheme.colorScheme.surfaceContainerLowest
                }
                val fg = when {
                    session.isSubmitted && ans != null -> Color.White
                    isCurrent -> MaterialTheme.colorScheme.onPrimary
                    isFlagged -> accents.gold
                    ans != null -> accents.tealInk
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
                Surface(
                    onClick = { onGoToQuestion(idx) },
                    shape = CircleShape,
                    color = bg,
                    border = BorderStroke(if (isFlagged) 2.dp else 1.dp, if (isFlagged) accents.gold else if (isCurrent) bg else accents.cardBorder),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = if (isFlagged && !session.isSubmitted) "${idx + 1}*" else "${idx + 1}",
                            style = MaterialTheme.typography.labelLarge,
                            color = fg
                        )
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Detailed Exam-Pattern Scorecard on Submit
            if (session.isSubmitted) {
                val maxMarks = session.questions.size * paper.marksPerCorrect
                val pct = ((session.finalScore / maxMarks.coerceAtLeast(1.0)) * 100).toInt()
                val formattedFinal = MainViewModel.formatScore(session.finalScore)
                val formattedMax = MainViewModel.formatScore(maxMarks)
                val formattedPos = MainViewModel.formatScore(session.positiveMarks)
                val formattedNeg = MainViewModel.formatScore(session.negativePenalty)

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = accents.heroTint,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = "Final score",
                                    tint = Color(0xFFF6D28B),
                                    modifier = Modifier.size(30.dp)
                                )
                                Column {
                                    Text(
                                        text = "$formattedFinal / $formattedMax marks ($pct%)",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "+$formattedPos correct · −$formattedNeg penalty",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White.copy(alpha = 0.8f)
                                    )
                                }
                            }
                            OutlinedButton(
                                onClick = onRestart,
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.4f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Retry")
                            }
                        }

                        val avgSec = if (session.questions.isNotEmpty()) {
                            session.questionTimeSeconds.values.sum() / session.questions.size
                        } else 0
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ScoreMiniStat("Correct", "${session.correctCount}", Color(0xFF7BE0C3), Modifier.weight(1f))
                            ScoreMiniStat("Wrong", "${session.wrongCount}", Color(0xFFF5A078), Modifier.weight(1f))
                            ScoreMiniStat("Skipped", "${session.unattemptedCount}", Color.White.copy(alpha = 0.8f), Modifier.weight(1f))
                            ScoreMiniStat("Avg/Q", "${avgSec}s", Color(0xFFF6D28B), Modifier.weight(1f))
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = onShareScorecard,
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.45f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                                modifier = Modifier.weight(1f).height(44.dp).testTag("share_scorecard_image_button")
                            ) {
                                Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Share Image", style = MaterialTheme.typography.labelMedium)
                            }
                            OutlinedButton(
                                onClick = onExportSolvedPdf,
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.45f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                                modifier = Modifier.weight(1f).height(44.dp).testTag("export_solved_pdf_button")
                            ) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Solved PDF", style = MaterialTheme.typography.labelMedium)
                            }
                        }

                        if (session.subjectBreakdown.isNotEmpty()) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "SECTION BREAKDOWN",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFF6D28B)
                                )
                                session.subjectBreakdown.forEach { sec ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = sec.subject,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.White.copy(alpha = 0.9f)
                                        )
                                        Text(
                                            text = "${sec.correct}/${sec.total}",
                                            fontFamily = JetBrainsMonoFontFamily,
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (session.isPaused) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = accents.goldSoft,
                    border = BorderStroke(1.dp, accents.gold),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 28.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.Pause, contentDescription = null, tint = accents.gold, modifier = Modifier.size(40.dp))
                        Text("Test Paused", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
                        Text("Timer is frozen at $timerText. Resume whenever you're ready.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Button(onClick = onTogglePause, shape = RoundedCornerShape(12.dp), modifier = Modifier.height(48.dp)) {
                            Text("Resume Test")
                        }
                    }
                }
            } else if (omrGridMode && !session.isSubmitted) {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Interactive OMR Bubble Sheet", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            TagPill(
                                text = "${session.selectedAnswers.size}/${session.questions.size} filled",
                                containerColor = accents.tealSoft,
                                contentColor = accents.tealInk
                            )
                        }
                        session.questions.forEachIndexed { qIdx, qItem ->
                            val pickedIdx = session.selectedAnswers[qItem.id]
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Q${qIdx + 1}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.labelLarge,
                                    modifier = Modifier
                                        .width(44.dp)
                                        .clickable {
                                            onGoToQuestion(qIdx)
                                            omrGridMode = false
                                        }
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    labels.forEachIndexed { optIdx, lbl ->
                                        val isPicked = pickedIdx == optIdx
                                        Box(
                                            modifier = Modifier
                                                .size(38.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (isPicked) MaterialTheme.colorScheme.primary
                                                    else MaterialTheme.colorScheme.surfaceContainer
                                                )
                                                .clickable { onSelectOption(qItem.id, optIdx) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = lbl,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isPicked) MaterialTheme.colorScheme.onPrimary
                                                else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                val isFlaggedNow = question.id in session.flaggedQuestions
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TagPill(
                                text = question.subject,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                val spentSec = session.questionTimeSeconds[question.id] ?: 0
                                TagPill(
                                    text = "${spentSec}s",
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                IconButton(
                                    onClick = { onToggleBookmarkMcq(question, paper.title) },
                                    modifier = Modifier.testTag("bookmark_mcq_button")
                                ) {
                                    val saved = question.id in bookmarkedMcqIds
                                    Icon(
                                        imageVector = if (saved) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                        contentDescription = if (saved) "Remove MCQ bookmark" else "Bookmark question",
                                        tint = if (saved) accents.saffron else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                if (!session.isSubmitted) {
                                    IconButton(onClick = { onToggleFlag(question.id) }) {
                                        Icon(
                                            imageVector = if (isFlaggedNow) Icons.Rounded.Flag else Icons.Outlined.Flag,
                                            contentDescription = if (isFlaggedNow) "Remove review flag" else "Mark for review",
                                            tint = if (isFlaggedNow) accents.gold else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                        Text(
                            text = question.questionText,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            if (!omrGridMode || session.isSubmitted) {
            options.forEachIndexed { idx, optionText ->
                val isSelected = selectedOption == idx
                val isCorrect = idx == question.correctIndex
                val bg = when {
                    revealed && isCorrect -> accents.tealSoft
                    revealed && isSelected && !isCorrect -> accents.saffronSoft
                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surfaceContainerLowest
                }
                val border = when {
                    revealed && isCorrect -> accents.teal
                    revealed && isSelected && !isCorrect -> accents.saffron
                    isSelected -> MaterialTheme.colorScheme.primary
                    else -> accents.cardBorder
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable(enabled = !session.isSubmitted) {
                            onSelectOption(question.id, idx)
                        }
                        .testTag("option_$idx"),
                    shape = RoundedCornerShape(14.dp),
                    color = bg,
                    border = BorderStroke(if (isSelected || (revealed && isCorrect)) 1.5.dp else 1.dp, border)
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
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(border.copy(alpha = if (isSelected || (revealed && isCorrect)) 1f else 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = labels[idx],
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected || (revealed && isCorrect)) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (revealed && isCorrect) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Correct answer",
                                tint = accents.teal,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            } // end options loop
            } // end if (!omrGridMode || session.isSubmitted)

            if (!omrGridMode && !session.isSubmitted && !paper.isMockTest) {
                TextButton(
                    onClick = { onToggleReveal(question.id) },
                    modifier = Modifier.align(Alignment.Start)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = accents.gold,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (revealed) "Hide Solution" else "Check Answer & Explanation",
                        style = MaterialTheme.typography.labelLarge,
                        color = accents.gold
                    )
                }
            }

            AnimatedVisibility(visible = revealed) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = accents.tealSoft,
                    border = BorderStroke(1.dp, accents.teal.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "EXPLANATION · ANSWER: ${labels[question.correctIndex]}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = accents.tealInk
                        )
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Bottom Prev / Next Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { onGoToQuestion(session.currentIndex - 1) },
                enabled = session.currentIndex > 0,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Text("Previous")
            }
            if (session.currentIndex < session.questions.lastIndex) {
                Button(
                    onClick = { onGoToQuestion(session.currentIndex + 1) },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Next Question")
                }
            } else if (!session.isSubmitted) {
                Button(
                    onClick = onSubmit,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accents.saffron,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Submit Test")
                }
            } else {
                Button(
                    onClick = onClose,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Done")
                }
            }
        }
    }

    if (showPaletteSheet) {
        val answeredCount = session.selectedAnswers.size
        val flaggedCount = session.flaggedQuestions.size
        val ansAndFlagged = session.questions.count { it.id in session.flaggedQuestions && it.id in session.selectedAnswers }
        val unansweredCount = session.questions.size - answeredCount
        ModalBottomSheet(onDismissRequest = { showPaletteSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Question Palette", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PaletteLegendChip("Answered ($answeredCount)", accents.tealSoft, accents.tealInk)
                    PaletteLegendChip("Left ($unansweredCount)", MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.colorScheme.onSurfaceVariant)
                    PaletteLegendChip("Review ($flaggedCount)", accents.goldSoft, accents.gold)
                }
                if (ansAndFlagged > 0) {
                    Text(
                        "$ansAndFlagged question(s) answered & marked for review (teal ring with gold dot).",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 52.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    gridItemsIndexed(session.questions) { idx, q ->
                        val isCurrent = idx == session.currentIndex
                        val isFlagged = q.id in session.flaggedQuestions
                        val answered = q.id in session.selectedAnswers
                        val bg = when {
                            isCurrent -> MaterialTheme.colorScheme.primary
                            answered && isFlagged -> accents.tealSoft
                            isFlagged -> accents.goldSoft
                            answered -> accents.tealSoft
                            else -> MaterialTheme.colorScheme.surfaceContainerLowest
                        }
                        val fg = when {
                            isCurrent -> MaterialTheme.colorScheme.onPrimary
                            isFlagged && !answered -> accents.gold
                            answered -> accents.tealInk
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                        Surface(
                            onClick = {
                                onGoToQuestion(idx)
                                showPaletteSheet = false
                            },
                            shape = CircleShape,
                            color = bg,
                            border = BorderStroke(if (isFlagged) 2.dp else 1.dp, if (isFlagged) accents.gold else accents.cardBorder),
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = if (isFlagged) "${idx + 1}*" else "${idx + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = fg
                                )
                            }
                        }
                    }
                }
                Text(
                    "Visited ${session.visitedIndices.size} of ${session.questions.size} questions · Marking: +${MainViewModel.formatScore(paper.marksPerCorrect)} / −${MainViewModel.formatScore(paper.negativeMark)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun PaletteLegendChip(label: String, bg: Color, fg: Color) {
    Surface(shape = RoundedCornerShape(8.dp), color = bg) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun ScoreMiniStat(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White.copy(alpha = 0.1f))
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.78f)
        )
    }
}
