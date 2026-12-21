package com.example.ui.screens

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
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DownloadDone
import androidx.compose.material.icons.rounded.DownloadForOffline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.QuestionPaperEntity
import com.example.ui.components.EditorialCard
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.FilterChipRow
import com.example.ui.components.MetricBadge
import com.example.ui.components.TagPill
import com.example.ui.state.MainUiState
import com.example.ui.state.PapersMode
import com.example.ui.state.StudyFilters
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings

@Composable
fun PapersScreen(
    state: MainUiState,
    onSelectMode: (PapersMode) -> Unit,
    onSelectExam: (String) -> Unit,
    onToggleDownload: (QuestionPaperEntity) -> Unit,
    onStartPractice: (QuestionPaperEntity) -> Unit,
    onOpenCustomMock: () -> Unit,
    onOpenAnalytics: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    val filteredPapers = remember(state.questionPapers, state.selectedPapersMode, state.selectedPaperExam) {
        val wantMock = state.selectedPapersMode == PapersMode.MOCK_TESTS
        state.questionPapers.filter {
            it.isMockTest == wantMock &&
                (state.selectedPaperExam == "All" || it.exam == state.selectedPaperExam)
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = if (state.selectedPapersMode == PapersMode.MOCK_TESTS) strings.mockTests else strings.oldPapers,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = if (state.selectedPapersMode == PapersMode.MOCK_TESTS) {
                        "${state.mockTestsCount} ${strings.mockTests} · ${state.questionPapers.filter { it.isMockTest }.sumOf { it.questionCount }} ${strings.questionsLabel}"
                    } else {
                        "${state.oldPapersCount} ${strings.oldPapers} · ${state.questionPapers.filter { !it.isMockTest }.sumOf { it.questionCount }} ${strings.questionsLabel}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Mock Tests | Old Papers Segmented Toggle
        item {
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                PapersMode.entries.forEachIndexed { idx, mode ->
                    SegmentedButton(
                        selected = state.selectedPapersMode == mode,
                        onClick = { onSelectMode(mode) },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = idx,
                            count = PapersMode.entries.size
                        ),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = if (mode == PapersMode.MOCK_TESTS) accents.saffron else MaterialTheme.colorScheme.primary,
                            activeContentColor = Color.White,
                            inactiveContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            inactiveContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("papers_mode_${mode.name.lowercase()}")
                    ) {
                        Text(
                            text = if (mode == PapersMode.MOCK_TESTS) "${strings.mockTests} (${state.mockTestsCount})" else "${strings.oldPapers} (${state.oldPapersCount})",
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // Custom Mock Builder & Mistake Book Quick Strip
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onOpenCustomMock,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accents.heroTint,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("open_custom_mock_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.customMock, maxLines = 1)
                }
                Button(
                    onClick = onOpenAnalytics,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accents.tealSoft,
                        contentColor = accents.tealInk
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("open_mistakes_button")
                ) {
                    Text(
                        text = if (state.mistakes.isNotEmpty()) "${strings.mistakeBook} (${state.mistakes.size})" else strings.analytics,
                        maxLines = 1
                    )
                }
            }
        }

        item {
            FilterChipRow(
                items = StudyFilters.exams,
                selectedItem = state.selectedPaperExam,
                onSelected = onSelectExam,
                useAccentSelection = true
            )
        }

        if (filteredPapers.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Outlined.Description,
                    title = "No sets for this exam",
                    message = "Select 'All' to view every available mock test and past paper."
                )
            }
        } else {
            items(filteredPapers, key = { it.id }) { paper ->
                PaperCard(
                    paper = paper,
                    onToggleDownload = { onToggleDownload(paper) },
                    onStartPractice = { onStartPractice(paper) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun PaperCard(
    paper: QuestionPaperEntity,
    onToggleDownload: () -> Unit,
    onStartPractice: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    EditorialCard(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    TagPill(
                        text = paper.exam,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    if (paper.isMockTest) {
                        TagPill(
                            text = "MOCK",
                            containerColor = accents.saffronSoft,
                            contentColor = accents.saffronInk
                        )
                    } else {
                        TagPill(
                            text = "${paper.year}",
                            containerColor = accents.goldSoft,
                            contentColor = accents.gold
                        )
                    }
                    if (paper.stateName.isNotBlank()) {
                        TagPill(
                            text = paper.stateName,
                            containerColor = accents.tealSoft,
                            contentColor = accents.tealInk
                        )
                    }
                }
                IconButton(
                    onClick = onToggleDownload,
                    modifier = Modifier.testTag("download_${paper.id}")
                ) {
                    Icon(
                        imageVector = if (paper.isDownloaded) Icons.Rounded.DownloadDone else Icons.Rounded.DownloadForOffline,
                        contentDescription = if (paper.isDownloaded) "Saved offline" else "Save for offline",
                        tint = if (paper.isDownloaded) accents.teal else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = paper.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))
            // Exam Pattern Marking Ribbon
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (paper.isMockTest) accents.saffronSoft.copy(alpha = 0.7f)
                        else MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.75f)
                    )
                    .padding(horizontal = 10.dp, vertical = 7.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = if (paper.isMockTest) accents.saffron else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = paper.patternSummary,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (paper.isMockTest) accents.saffronInk else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = paper.sectionsSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                MetricBadge(
                    label = strings.questionsLabel,
                    value = "${paper.questionCount}",
                    color = MaterialTheme.colorScheme.onSurface,
                    backgroundColor = MaterialTheme.colorScheme.surfaceContainer
                )
                MetricBadge(
                    label = strings.marksLabel,
                    value = "${paper.totalMarks}",
                    color = MaterialTheme.colorScheme.onSurface,
                    backgroundColor = MaterialTheme.colorScheme.surfaceContainer
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Timer,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "${paper.durationMinutes}m",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val bestText = paper.bestScoreFormatted ?: paper.bestScore?.toString()
                if (bestText != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = "Best score",
                            tint = accents.gold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Best: $bestText/${paper.totalMarks}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                } else {
                    Text(
                        text = "Not attempted yet",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Button(
                    onClick = onStartPractice,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (paper.isMockTest) accents.saffron else MaterialTheme.colorScheme.primary,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("start_${paper.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = when {
                            paper.attempts > 0 -> strings.retakeTest
                            else -> strings.startTest
                        },
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
