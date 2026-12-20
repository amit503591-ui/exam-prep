package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ui.state.StudyFilters
import com.example.ui.theme.LocalAccents

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CustomMockSheet(
    onDismiss: () -> Unit,
    onCreate: (subjects: Set<String>, count: Int, minutes: Int, marksPerQ: Double, negMark: Double) -> Unit
) {
    val accents = LocalAccents.current
    var selectedSubjects by remember { mutableStateOf(setOf<String>()) }
    var questionCount by remember { mutableIntStateOf(8) }
    var durationMinutes by remember { mutableIntStateOf(10) }
    var patternIndex by remember { mutableIntStateOf(0) }

    val patterns = listOf(
        Triple("UPSC (+2 / −0.66)", 2.0, 0.66),
        Triple("SSC (+2 / −0.50)", 2.0, 0.50),
        Triple("Banking (+1 / −0.25)", 1.0, 0.25),
        Triple("No Negative (+1 / 0)", 1.0, 0.0)
    )

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("Custom Mock Builder", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Pick exam marking rules, subjects, and length. Leave subjects blank to mix all topics.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text("Marking Pattern", style = MaterialTheme.typography.titleSmall)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                patterns.forEachIndexed { idx, p ->
                    FilterChip(
                        selected = patternIndex == idx,
                        onClick = { patternIndex = idx },
                        label = { Text(p.first, style = MaterialTheme.typography.labelLarge) }
                    )
                }
            }

            Text("Question Count", style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(5, 8, 10, 12).forEach { count ->
                    FilterChip(
                        selected = questionCount == count,
                        onClick = { questionCount = count },
                        label = { Text("$count Qs") }
                    )
                }
            }

            Text("Timer (Minutes)", style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(5, 8, 10, 15).forEach { mins ->
                    FilterChip(
                        selected = durationMinutes == mins,
                        onClick = { durationMinutes = mins },
                        label = { Text("${mins} min") }
                    )
                }
            }

            Text("Subjects (${if (selectedSubjects.isEmpty()) "All Mixed" else "${selectedSubjects.size} selected"})", style = MaterialTheme.typography.titleSmall)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StudyFilters.customMockSubjects.forEach { subj ->
                    val chosen = subj in selectedSubjects
                    FilterChip(
                        selected = chosen,
                        onClick = {
                            selectedSubjects = if (chosen) selectedSubjects - subj else selectedSubjects + subj
                        },
                        label = { Text(subj) }
                    )
                }
            }

            Button(
                onClick = {
                    val chosenPattern = patterns[patternIndex]
                    onCreate(selectedSubjects, questionCount, durationMinutes, chosenPattern.second, chosenPattern.third)
                },
                colors = ButtonDefaults.buttonColors(containerColor = accents.saffron, contentColor = Color.White),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Start Custom Mock Test")
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
