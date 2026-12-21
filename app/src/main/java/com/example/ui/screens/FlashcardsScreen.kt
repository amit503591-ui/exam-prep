package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.components.FilterChipRow
import com.example.ui.components.TagPill
import com.example.ui.state.MainUiState
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings

private data class Flashcard(
    val id: String,
    val deck: String,
    val tag: String,
    val front: String,
    val back: String,
    val tip: String,
    val isMono: Boolean = false
)

@Composable
fun FlashcardsScreen(
    state: MainUiState,
    onBack: () -> Unit,
    onRateCard: (cardId: String, deck: String, quality: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val accents = LocalAccents.current
    val decks = listOf("All", "Custom", "RPSC CI", "Rajasthan GK", "Hindi", "English", "Static GA", "State Exams", "Science", "Maths")
    var selectedDeck by remember { mutableStateOf("All") }
    var dueOnly by remember { mutableStateOf(false) }
    var shuffleSeed by remember { mutableIntStateOf(0) }
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    val nowMillis = remember(state.flashcardReviews) { System.currentTimeMillis() }

    val cards = remember(
        state.staticGk, state.stateExamNotes, state.scienceNotes, state.mathFormulas,
        state.customCards, state.flashcardReviews, selectedDeck, dueOnly, shuffleSeed
    ) {
        val list = buildList {
            state.customCards.filter { it.cardType == "FLASHCARD" }.forEach {
                add(Flashcard("cu_${it.id}", "Custom", it.deck, it.frontOrQuestion, it.backOrExplanation, it.tip))
            }
            state.staticGk.forEach {
                add(Flashcard("gk_${it.id}", "Static GA", it.section, it.title, it.keyFact, it.bulletPoints.split("\n").firstOrNull().orEmpty()))
            }
            state.stateExamNotes.forEach {
                val deckName = when {
                    it.examBody.contains("Computer Instructor", ignoreCase = true) -> "RPSC CI"
                    it.examBody.equals("Rajasthan Static GK", ignoreCase = true) -> "Rajasthan GK"
                    it.examBody.equals("Hindi Grammar", ignoreCase = true) -> "Hindi"
                    it.examBody.equals("English Grammar", ignoreCase = true) -> "English"
                    else -> "State Exams"
                }
                val tag = when (deckName) {
                    "RPSC CI" -> "Paper-I/II"
                    "Rajasthan GK" -> "Rajasthan"
                    "Hindi" -> "व्याकरण"
                    "English" -> "Grammar"
                    else -> it.stateName
                }
                add(
                    Flashcard(
                        "st_${it.id}",
                        deckName,
                        tag,
                        it.title,
                        it.quickFacts,
                        it.schemesAndRivers
                    )
                )
            }
            state.scienceNotes.forEach {
                add(Flashcard("sc_${it.id}", "Science", it.branch, it.title, it.keyFacts.split("\n").take(2).joinToString("\n"), it.memoryTip))
            }
            state.mathFormulas.forEach {
                add(Flashcard("ma_${it.id}", "Maths", it.topic, it.title, it.formula, "Shortcut: ${it.shortcutTip}", isMono = true))
            }
        }.filter { card ->
            val deckMatches = selectedDeck == "All" ||
                card.deck == selectedDeck ||
                (selectedDeck == "State Exams" && (card.deck == "RPSC CI" || card.deck == "Rajasthan GK"))
            val dueMatches = !dueOnly || (state.flashcardReviews[card.id]?.let { it.nextReviewMillis <= nowMillis } ?: true)
            deckMatches && dueMatches
        }
        if (shuffleSeed > 0) list.shuffled() else list
    }

    val safeIndex = index.coerceIn(0, (cards.size - 1).coerceAtLeast(0))
    val currentCard = cards.getOrNull(safeIndex)
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(durationMillis = 360),
        label = "flashcard_flip"
    )

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("flashcards_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            val strings = LocalAppStrings.current
            Column(modifier = Modifier.weight(1f)) {
                Text(strings.flashcardsTitle, style = MaterialTheme.typography.headlineSmall)
                Text(
                    text = if (cards.isEmpty()) "0 cards" else "Card ${safeIndex + 1} of ${cards.size} · Tap card to flip",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = {
                shuffleSeed++
                index = 0
                flipped = false
            }) {
                Icon(Icons.Rounded.Shuffle, contentDescription = "Shuffle cards", tint = accents.saffron)
            }
        }

        FilterChipRow(
            items = decks,
            selectedItem = selectedDeck,
            onSelected = {
                selectedDeck = it
                index = 0
                flipped = false
            },
            useAccentSelection = true
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilterChip(
                selected = dueOnly,
                onClick = {
                    dueOnly = !dueOnly
                    index = 0
                    flipped = false
                },
                label = { Text("Due Today (SM-2)") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = accents.tealSoft,
                    selectedLabelColor = accents.tealInk
                ),
                modifier = Modifier.testTag("flashcards_due_filter")
            )
            val reviewedCount = state.flashcardReviews.size
            Text(
                text = "$reviewedCount reviewed · ${state.dueFlashcardCount} due",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        if (cards.isNotEmpty()) {
            LinearProgressIndicator(
                progress = { (safeIndex + 1).toFloat() / cards.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(4.dp),
                color = accents.teal,
                trackColor = MaterialTheme.colorScheme.surfaceContainer
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            if (currentCard != null) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .graphicsLayer {
                            rotationY = rotation
                            cameraDistance = 12f * density
                        }
                        .clickable { flipped = !flipped }
                        .testTag("flashcard_surface"),
                    shape = RoundedCornerShape(26.dp),
                    color = if (rotation <= 90f) MaterialTheme.colorScheme.surfaceContainerLowest else accents.heroTint,
                    border = BorderStroke(1.5.dp, if (rotation <= 90f) accents.cardBorder else accents.saffron.copy(alpha = 0.5f)),
                    tonalElevation = 2.dp
                ) {
                    if (rotation <= 90f) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                TagPill(currentCard.deck, accents.saffronSoft, accents.saffronInk)
                                TagPill(currentCard.tag, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                val review = state.flashcardReviews[currentCard.id]
                                if (review != null && review.intervalDays > 0) {
                                    TagPill("${review.intervalDays}d", accents.tealSoft, accents.tealInk)
                                }
                            }
                            Text(
                                text = currentCard.front,
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.Flip, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
                                Text(
                                    text = "Tap to reveal answer",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    } else {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer { rotationY = 180f }
                                .padding(24.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "KEY REVISION FACT",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFF3B76B)
                            )
                            Text(
                                text = currentCard.back,
                                fontFamily = if (currentCard.isMono) JetBrainsMonoFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                            if (currentCard.tip.isNotBlank()) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color.White.copy(alpha = 0.12f), RoundedCornerShape(12.dp))
                                        .padding(12.dp)
                                ) {
                                    Text(
                                        text = currentCard.tip,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF8FD8C8),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            } else {
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                        }
                    }
                }
            }
        }

        if (flipped && currentCard != null) {
            val prevInterval = state.flashcardReviews[currentCard.id]?.intervalDays ?: 0
            val hardLabel = if (prevInterval <= 0) "1d" else "${(prevInterval * 1.2).toInt().coerceAtLeast(prevInterval + 1)}d"
            val easyLabel = if (prevInterval <= 0) "4d" else "${(prevInterval * 2.5 * 1.2).toInt().coerceAtLeast(prevInterval + 3)}d"
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "Rate your recall (SM-2 Spaced Repetition)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            onRateCard(currentCard.id, currentCard.deck, 1)
                            index = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                            flipped = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = accents.saffron, contentColor = Color.White),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).height(50.dp).testTag("sm2_again_button")
                    ) {
                        Text("Again\n10m", style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center)
                    }
                    Button(
                        onClick = {
                            onRateCard(currentCard.id, currentCard.deck, 3)
                            index = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                            flipped = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = accents.gold, contentColor = Color.White),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).height(50.dp).testTag("sm2_hard_button")
                    ) {
                        Text("Hard\n$hardLabel", style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center)
                    }
                    Button(
                        onClick = {
                            onRateCard(currentCard.id, currentCard.deck, 5)
                            index = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                            flipped = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = accents.teal, contentColor = Color.White),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).height(50.dp).testTag("sm2_easy_button")
                    ) {
                        Text("Easy\n$easyLabel", style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center)
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        index = (safeIndex - 1).coerceAtLeast(0)
                        flipped = false
                    },
                    enabled = safeIndex > 0,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Previous")
                }
                Button(
                    onClick = {
                        index = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                        flipped = false
                    },
                    enabled = cards.isNotEmpty(),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text(if (safeIndex < cards.lastIndex) "Next Card" else "Start Over")
                }
            }
        }
    }
}
