package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.state.EditingNoteTarget
import com.example.ui.theme.LocalAccents
import com.example.util.TtsPlaybackState

@Composable
fun AudioBriefBar(
    ttsState: TtsPlaybackState,
    onNext: () -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!ttsState.isPlaying) return
    val accents = LocalAccents.current
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(14.dp),
        color = accents.heroTint,
        tonalElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.GraphicEq,
                contentDescription = "Reading aloud",
                tint = Color(0xFFF3B76B),
                modifier = Modifier.size(20.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Audio Brief · ${ttsState.currentIndex + 1}/${ttsState.totalCount}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFF3B76B)
                )
                Text(
                    text = ttsState.currentHeadline,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            IconButton(onClick = onNext) {
                Icon(Icons.Rounded.SkipNext, contentDescription = "Next headline", tint = Color.White)
            }
            IconButton(onClick = onStop) {
                Icon(Icons.Rounded.Close, contentDescription = "Stop audio", tint = Color.White)
            }
        }
    }
}

@Composable
fun CalendarDateStrip(
    datesWithUnread: List<Pair<String, Boolean>>,
    selectedDate: String?,
    onSelectDate: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            val allSel = selectedDate == null
            Surface(
                onClick = { onSelectDate(null) },
                shape = RoundedCornerShape(12.dp),
                color = if (allSel) accents.saffron else MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, if (allSel) accents.saffron else accents.cardBorder),
                modifier = Modifier.height(52.dp)
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "All\nDates",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (allSel) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        items(datesWithUnread, key = { it.first }) { (iso, hasUnread) ->
            val selected = iso == selectedDate
            val parts = iso.split("-")
            val shortLabel = if (parts.size == 3) "${parts[2]}/${parts[1]}" else iso
            Surface(
                onClick = { onSelectDate(if (selected) null else iso) },
                shape = RoundedCornerShape(12.dp),
                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, if (selected) MaterialTheme.colorScheme.primary else accents.cardBorder),
                modifier = Modifier.height(52.dp)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = shortLabel,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    hasUnread && selected -> Color(0xFFF3B76B)
                                    hasUnread -> accents.saffron
                                    else -> Color.Transparent
                                }
                            )
                    )
                }
            }
        }
    }
}

@Composable
fun NoteEditorDialog(
    target: EditingNoteTarget,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var draft by remember(target.itemKey) { mutableStateOf(target.currentText) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Personal Note", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = target.itemTitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    placeholder = { Text("Add a memory hook, date, or extra exam fact…") },
                    minLines = 3,
                    maxLines = 6,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onSave(draft) }) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun TargetExamDialog(
    currentName: String,
    currentDateIso: String,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var examName by remember { mutableStateOf(currentName) }
    var dateIso by remember { mutableStateOf(currentDateIso) }
    val presets = listOf(
        "UPSC Prelims" to "2027-05-23",
        "SSC CGL" to "2027-09-12",
        "IBPS PO" to "2027-10-18",
        "BPSC / UPPSC" to "2027-06-27"
    )
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Target Exam Countdown", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    presets.take(2).forEach { (name, dt) ->
                        FilterChip(selected = examName == name, onClick = { examName = name; dateIso = dt }, label = { Text(name) })
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    presets.drop(2).forEach { (name, dt) ->
                        FilterChip(selected = examName == name, onClick = { examName = name; dateIso = dt }, label = { Text(name) })
                    }
                }
                OutlinedTextField(
                    value = examName,
                    onValueChange = { examName = it },
                    label = { Text("Exam Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = dateIso,
                    onValueChange = { dateIso = it },
                    label = { Text("Exam Date (YYYY-MM-DD)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onSave(examName.ifBlank { "Target Exam" }, dateIso.trim()) }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
