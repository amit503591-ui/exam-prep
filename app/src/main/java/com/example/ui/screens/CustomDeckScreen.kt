package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.FileUpload
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.CustomCardEntity
import com.example.ui.components.EditorialCard
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import java.util.UUID

@Composable
fun CustomDeckScreen(
    cards: List<CustomCardEntity>,
    onBack: () -> Unit,
    onSaveCard: (CustomCardEntity) -> Unit,
    onImportCards: (List<CustomCardEntity>) -> Unit,
    onDeleteCard: (String) -> Unit,
    onPracticeCustomMcqs: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val accents = LocalAccents.current

    var selectedTab by remember { mutableIntStateOf(0) } // 0=Flashcards, 1=MCQs
    var showAddDialog by remember { mutableStateOf(false) }

    val csvPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        try {
            val lines = context.contentResolver.openInputStream(uri)?.bufferedReader()?.readLines().orEmpty()
            val imported = mutableListOf<CustomCardEntity>()
            lines.forEach { raw ->
                val line = raw.trim()
                if (line.isEmpty() || line.startsWith("#")) return@forEach
                val parts = line.split(",").map { it.trim().removeSurrounding("\"") }
                if (parts.size >= 7 && parts[0].equals("MCQ", ignoreCase = true)) {
                    val ansIdx = parts.getOrNull(6)?.toIntOrNull()?.coerceIn(0, 3) ?: 0
                    imported.add(
                        CustomCardEntity(
                            id = "csv_${UUID.randomUUID()}",
                            cardType = "MCQ",
                            deck = parts.getOrNull(7).orEmpty().ifBlank { "Custom" },
                            frontOrQuestion = parts[1],
                            optionA = parts[2],
                            optionB = parts[3],
                            optionC = parts[4],
                            optionD = parts[5],
                            correctIndex = ansIdx,
                            backOrExplanation = parts.getOrNull(8).orEmpty(),
                            tip = "",
                            createdAtMillis = System.currentTimeMillis()
                        )
                    )
                } else if (parts.size >= 2) {
                    imported.add(
                        CustomCardEntity(
                            id = "csv_${UUID.randomUUID()}",
                            cardType = "FLASHCARD",
                            deck = parts.getOrNull(2).orEmpty().ifBlank { "Custom" },
                            frontOrQuestion = parts[0],
                            backOrExplanation = parts[1],
                            tip = parts.getOrNull(3).orEmpty(),
                            optionA = "", optionB = "", optionC = "", optionD = "", correctIndex = 0,
                            createdAtMillis = System.currentTimeMillis()
                        )
                    )
                }
            }
            if (imported.isNotEmpty()) onImportCards(imported)
        } catch (_: Exception) {
        }
    }

    val flashcards = remember(cards) { cards.filter { it.cardType == "FLASHCARD" } }
    val mcqs = remember(cards) { cards.filter { it.cardType == "MCQ" } }
    val shown = if (selectedTab == 0) flashcards else mcqs

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = accents.saffron,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.testTag("custom_deck_add_fab")
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Add custom card")
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("custom_deck_back")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(LocalAppStrings.current.customDecksTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Add personal flashcards/MCQs offline", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = { csvPicker.launch(arrayOf("text/*", "text/csv", "text/comma-separated-values")) }) {
                    Icon(Icons.Rounded.FileUpload, contentDescription = "Import CSV", tint = accents.teal)
                }
            }

            Row(modifier = Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    label = { Text("Flashcards (${flashcards.size})") }
                )
                FilterChip(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    label = { Text("MCQs (${mcqs.size})") }
                )
            }

            if (selectedTab == 1 && mcqs.isNotEmpty()) {
                Button(
                    onClick = onPracticeCustomMcqs,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).height(48.dp)
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Practice Custom MCQs (${mcqs.size})")
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (shown.isEmpty()) {
                    item {
                        EmptyStateCard(
                            icon = Icons.Rounded.Style,
                            title = if (selectedTab == 0) "No custom flashcards yet" else "No custom MCQs yet",
                            message = "Tap + to create one, or import a CSV (front,back,deck,tip or MCQ,q,A,B,C,D,idx,deck,exp)."
                        )
                    }
                } else {
                    items(shown, key = { it.id }) { card ->
                        EditorialCard {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(14.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    TagPill(card.deck, accents.saffronSoft, accents.saffronInk)
                                    Text(card.frontOrQuestion, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    if (card.cardType == "FLASHCARD") {
                                        Text(card.backOrExplanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    } else {
                                        val opts = listOf(card.optionA, card.optionB, card.optionC, card.optionD)
                                        val ans = listOf("A", "B", "C", "D").getOrElse(card.correctIndex) { "A" }
                                        Text("Answer $ans: ${opts.getOrElse(card.correctIndex) { "" }}", style = MaterialTheme.typography.bodySmall, color = accents.tealInk)
                                    }
                                }
                                IconButton(onClick = { onDeleteCard(card.id) }) {
                                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete card")
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(64.dp)) }
            }
        }
    }

    if (showAddDialog) {
        AddCustomCardDialog(
            initialIsMcq = selectedTab == 1,
            onDismiss = { showAddDialog = false },
            onSave = {
                onSaveCard(it)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun AddCustomCardDialog(
    initialIsMcq: Boolean,
    onDismiss: () -> Unit,
    onSave: (CustomCardEntity) -> Unit
) {
    var isMcq by remember { mutableStateOf(initialIsMcq) }
    var deck by remember { mutableStateOf("Custom") }
    var front by remember { mutableStateOf("") }
    var back by remember { mutableStateOf("") }
    var tip by remember { mutableStateOf("") }
    var optA by remember { mutableStateOf("") }
    var optB by remember { mutableStateOf("") }
    var optC by remember { mutableStateOf("") }
    var optD by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isMcq) "New Custom MCQ" else "New Custom Flashcard") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = !isMcq, onClick = { isMcq = false }, label = { Text("Flashcard") })
                    FilterChip(selected = isMcq, onClick = { isMcq = true }, label = { Text("MCQ") })
                }
                OutlinedTextField(value = deck, onValueChange = { deck = it }, label = { Text("Deck / Subject") }, singleLine = true)
                OutlinedTextField(value = front, onValueChange = { front = it }, label = { Text(if (isMcq) "Question" else "Front (Prompt)") })
                if (!isMcq) {
                    OutlinedTextField(value = back, onValueChange = { back = it }, label = { Text("Back (Answer)") })
                    OutlinedTextField(value = tip, onValueChange = { tip = it }, label = { Text("Memory Tip (optional)") })
                } else {
                    OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, singleLine = true)
                    OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, singleLine = true)
                    OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, singleLine = true)
                    OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, singleLine = true)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("A", "B", "C", "D").forEachIndexed { idx, lbl ->
                            FilterChip(selected = correctIdx == idx, onClick = { correctIdx = idx }, label = { Text(lbl) })
                        }
                    }
                    OutlinedTextField(value = back, onValueChange = { back = it }, label = { Text("Explanation (optional)") })
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (front.isNotBlank()) {
                        onSave(
                            CustomCardEntity(
                                id = "cust_${UUID.randomUUID()}",
                                cardType = if (isMcq) "MCQ" else "FLASHCARD",
                                deck = deck.trim().ifBlank { "Custom" },
                                frontOrQuestion = front.trim(),
                                backOrExplanation = back.trim(),
                                tip = tip.trim(),
                                optionA = optA.trim(),
                                optionB = optB.trim(),
                                optionC = optC.trim(),
                                optionD = optD.trim(),
                                correctIndex = correctIdx,
                                createdAtMillis = System.currentTimeMillis()
                            )
                        )
                    }
                }
            ) { Text("Save") }
        },
        dismissButton = { OutlinedButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
