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
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.state.AffairPeriod
import com.example.ui.state.MainUiState
import com.example.ui.state.StudySection
import com.example.ui.theme.LocalAccents

private data class GlobalSearchHit(
    val id: String,
    val type: String,
    val badge: String,
    val title: String,
    val snippet: String,
    val paperId: String? = null,
    val stateFilter: String? = null,
    val studySection: StudySection? = null
)

@Composable
fun GlobalSearchScreen(
    state: MainUiState,
    onBack: () -> Unit,
    onOpenAffairs: () -> Unit,
    onOpenStudySection: (StudySection) -> Unit,
    onOpenStateFilter: (String) -> Unit,
    onStartPaper: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val accents = LocalAccents.current
    var query by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf("All") }
    val typeFilters = listOf("All", "Affairs", "Notes", "Science", "Maths", "Tests")

    val allHits = remember(
        state.currentAffairs,
        state.staticGk,
        state.stateExamNotes,
        state.scienceNotes,
        state.mathFormulas,
        state.questionPapers,
        query,
        selectedType
    ) {
        val q = query.trim().lowercase()
        val results = mutableListOf<GlobalSearchHit>()

        if (selectedType == "All" || selectedType == "Affairs") {
            state.currentAffairs.forEach { item ->
                if (q.isEmpty() || item.title.lowercase().contains(q) ||
                    item.oneLiner.lowercase().contains(q) ||
                    item.category.lowercase().contains(q)
                ) {
                    results.add(
                        GlobalSearchHit("ca_${item.id}", "Affairs", item.category, item.title, item.oneLiner)
                    )
                }
            }
        }
        if (selectedType == "All" || selectedType == "Notes") {
            state.staticGk.forEach { item ->
                if (q.isEmpty() || item.title.lowercase().contains(q) ||
                    item.keyFact.lowercase().contains(q) ||
                    item.bulletPoints.lowercase().contains(q) ||
                    item.section.lowercase().contains(q)
                ) {
                    results.add(
                        GlobalSearchHit("gk_${item.id}", "Notes", item.section, item.title, item.keyFact, studySection = StudySection.STATIC_GK)
                    )
                }
            }
            state.stateExamNotes.forEach { item ->
                if (q.isEmpty() || item.title.lowercase().contains(q) ||
                    item.keyPoints.lowercase().contains(q) ||
                    item.quickFacts.lowercase().contains(q) ||
                    item.stateName.lowercase().contains(q) ||
                    item.examBody.lowercase().contains(q)
                ) {
                    val targetFilter = when {
                        item.examBody.contains("Computer Instructor", ignoreCase = true) -> "RPSC CI"
                        item.examBody.equals("Rajasthan Static GK", ignoreCase = true) -> "Rajasthan GK"
                        item.examBody.equals("Hindi Grammar", ignoreCase = true) -> "Hindi Grammar"
                        item.examBody.equals("English Grammar", ignoreCase = true) -> "English Grammar"
                        else -> item.stateName
                    }
                    results.add(
                        GlobalSearchHit("st_${item.id}", "Notes", targetFilter, item.title, item.keyPoints.replace("\n", " · "), stateFilter = targetFilter)
                    )
                }
            }
        }
        if (selectedType == "All" || selectedType == "Science") {
            state.scienceNotes.forEach { item ->
                if (q.isEmpty() || item.title.lowercase().contains(q) ||
                    item.summary.lowercase().contains(q) ||
                    item.keyFacts.lowercase().contains(q) ||
                    item.branch.lowercase().contains(q)
                ) {
                    results.add(
                        GlobalSearchHit("sc_${item.id}", "Science", item.branch, item.title, item.summary, studySection = StudySection.SCIENCE)
                    )
                }
            }
        }
        if (selectedType == "All" || selectedType == "Maths") {
            state.mathFormulas.forEach { item ->
                if (q.isEmpty() || item.title.lowercase().contains(q) ||
                    item.formula.lowercase().contains(q) ||
                    item.exampleQuestion.lowercase().contains(q) ||
                    item.exampleSteps.lowercase().contains(q) ||
                    item.topic.lowercase().contains(q)
                ) {
                    results.add(
                        GlobalSearchHit("m_${item.id}", "Maths", item.topic, item.title, "${item.formula}  •  ${item.exampleQuestion}", studySection = StudySection.MATHS)
                    )
                }
            }
        }
        if (selectedType == "All" || selectedType == "Tests") {
            state.questionPapers.forEach { p ->
                if (q.isEmpty() || p.title.lowercase().contains(q) ||
                    p.exam.lowercase().contains(q) ||
                    p.sectionsSummary.lowercase().contains(q)
                ) {
                    results.add(
                        GlobalSearchHit("p_${p.id}", "Tests", if (p.isMockTest) "Mock · ${p.exam}" else "Paper · ${p.exam}", p.title, p.sectionsSummary, paperId = p.id)
                    )
                }
            }
        }
        if (q.isEmpty()) results.take(30) else results.take(80)
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("global_search_back")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Global Search",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Search CA, RPSC CI, Rajasthan GK, Grammar, Science, Maths & Tests",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Try: OSI, संधि, Kalibangan, Ohm, Bayes, Mock...") },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                focusedBorderColor = accents.saffron,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("global_search_input")
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(typeFilters) { type ->
                FilterChip(
                    selected = selectedType == type,
                    onClick = { selectedType = type },
                    label = { Text(type) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = accents.saffronSoft,
                        selectedLabelColor = accents.saffronInk
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = if (query.isBlank()) "Quick preview (${allHits.size} items)" else "${allHits.size} matches for \"$query\"",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
        )

        if (allHits.isEmpty()) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("No matches found", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Try shorter keywords like 'DBMS', 'Article', 'Thar', 'संधि' or switch filter to All.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(allHits, key = { it.id }) { hit ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                when {
                                    hit.paperId != null -> onStartPaper(hit.paperId)
                                    hit.stateFilter != null -> onOpenStateFilter(hit.stateFilter)
                                    hit.studySection != null -> onOpenStudySection(hit.studySection)
                                    else -> onOpenAffairs()
                                }
                            },
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (hit.type == "Tests") accents.tealSoft else accents.saffronSoft
                                ) {
                                    Text(
                                        text = hit.badge,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (hit.type == "Tests") accents.tealInk else accents.saffronInk,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                if (hit.paperId != null) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            Icons.Rounded.PlayArrow,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp),
                                            tint = accents.teal
                                        )
                                        Spacer(modifier = Modifier.width(2.dp))
                                        Text("Start", style = MaterialTheme.typography.labelSmall, color = accents.teal, fontWeight = FontWeight.Bold)
                                    }
                                } else {
                                    Text(hit.type, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = hit.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = hit.snippet,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}
