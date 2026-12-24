package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.MathFormulaEntity
import com.example.data.local.ScienceNoteEntity
import com.example.data.local.StateExamNoteEntity
import com.example.data.local.StaticGkEntity
import androidx.compose.material.icons.rounded.AccountBalance
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.EditorialCard
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.FilterChipRow
import com.example.ui.components.SearchInputField
import com.example.ui.components.TagPill
import com.example.ui.state.MainUiState
import com.example.ui.state.StudyFilters
import com.example.ui.state.StudySection
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import com.example.util.BilingualContentHelper
import com.example.util.ContentLangMode
import com.example.util.ContentLangModeBar
import com.example.util.LocalAppStrings
import com.example.util.ReadingItem
import com.example.util.translateLabel

@Composable
fun StudyHubScreen(
    state: MainUiState,
    onSelectSection: (StudySection) -> Unit,
    onSelectGkSection: (String) -> Unit,
    onSelectStateFilter: (String) -> Unit,
    onSelectScienceBranch: (String) -> Unit,
    onSelectMathTopic: (String) -> Unit,
    onQueryChange: (String) -> Unit,
    onToggleGkBookmark: (StaticGkEntity) -> Unit,
    onToggleStateExamBookmark: (StateExamNoteEntity) -> Unit,
    onToggleScienceBookmark: (ScienceNoteEntity) -> Unit,
    onToggleMathBookmark: (MathFormulaEntity) -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenShortTricks: (String) -> Unit,
    onOpenReadingMode: (List<ReadingItem>, Int) -> Unit = { _, _ -> },
    onChangeContentLangMode: (ContentLangMode) -> Unit = {},
    onEditNote: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    val q = state.studySearchQuery.trim().lowercase()

    val filteredGk = remember(state.staticGk, state.selectedGkSection, q) {
        state.staticGk.filter {
            (state.selectedGkSection == "All" || it.section == state.selectedGkSection) &&
                (q.isEmpty() || it.title.lowercase().contains(q) || it.keyFact.lowercase().contains(q) || it.bulletPoints.lowercase().contains(q))
        }
    }

    val filteredStateNotes = remember(state.stateExamNotes, state.selectedStateFilter, q) {
        state.stateExamNotes.filter {
            val matchFilter = when (state.selectedStateFilter) {
                "All" -> true
                "RPSC CI" -> it.examBody.contains("Computer Instructor", ignoreCase = true)
                "Rajasthan GK" -> it.examBody.equals("Rajasthan Static GK", ignoreCase = true)
                "Hindi Grammar" -> it.examBody.equals("Hindi Grammar", ignoreCase = true)
                "English Grammar" -> it.examBody.equals("English Grammar", ignoreCase = true)
                else -> it.stateName == state.selectedStateFilter
            }
            matchFilter && (q.isEmpty() || it.stateName.lowercase().contains(q) || it.examBody.lowercase().contains(q) ||
                it.title.lowercase().contains(q) || it.keyPoints.lowercase().contains(q) ||
                it.schemesAndRivers.lowercase().contains(q))
        }
    }

    val filteredScience = remember(state.scienceNotes, state.selectedScienceBranch, q) {
        state.scienceNotes.filter {
            (state.selectedScienceBranch == "All" || it.branch == state.selectedScienceBranch) &&
                (q.isEmpty() || it.title.lowercase().contains(q) || it.summary.lowercase().contains(q) || it.keyFacts.lowercase().contains(q))
        }
    }

    val filteredMaths = remember(state.mathFormulas, state.selectedMathTopic, q) {
        state.mathFormulas.filter {
            (state.selectedMathTopic == "All" || it.topic == state.selectedMathTopic) &&
                (q.isEmpty() || it.title.lowercase().contains(q) || it.formula.lowercase().contains(q) || it.exampleQuestion.lowercase().contains(q))
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Editorial Study Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp)
                    .height(128.dp)
                    .clip(RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_study_hub),
                    contentDescription = "Study hub banner for static GK, science, and maths",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    Color(0xFF0E3932).copy(alpha = 0.92f),
                                    Color(0xFF0E3932).copy(alpha = 0.6f),
                                    Color.Transparent
                                )
                            )
                        )
                )
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (strings.isHindi) "ऑफ़लाइन रिवीज़न संग्रह" else "OFFLINE REVISION VAULT",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFF3C677)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (strings.isHindi) "स्टैटिक GK, राज्य, विज्ञान व गणित" else "Static GA, States, Science & Maths",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White,
                            maxLines = 2
                        )
                        Text(
                            text = "${state.staticGk.size + state.stateExamNotes.size + state.scienceNotes.size + state.mathFormulas.size}+ ${strings.itemsLabel}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                    Spacer(modifier = Modifier.size(8.dp))
                    androidx.compose.material3.Button(
                        onClick = onOpenFlashcards,
                        shape = RoundedCornerShape(12.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE06D36),
                            contentColor = Color.White
                        ),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text(strings.flashcards, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }

        // Section Segmented Tabs
        item {
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                StudySection.entries.forEachIndexed { idx, section ->
                    SegmentedButton(
                        selected = state.selectedStudySection == section,
                        onClick = { onSelectSection(section) },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = idx,
                            count = StudySection.entries.size
                        ),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = accents.teal,
                            activeContentColor = Color.White,
                            inactiveContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            inactiveContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("study_tab_${section.name.lowercase()}")
                    ) {
                        Text(
                            text = strings.translateLabel(section.label),
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        item {
            SearchInputField(
                query = state.studySearchQuery,
                onQueryChange = onQueryChange,
                placeholder = strings.searchHint,
                modifier = Modifier.padding(horizontal = 16.dp),
                testTag = "study_search_input"
            )
        }

        item {
            when (state.selectedStudySection) {
                StudySection.STATIC_GK -> FilterChipRow(
                    items = StudyFilters.gkSections,
                    selectedItem = state.selectedGkSection,
                    onSelected = onSelectGkSection
                )
                StudySection.STATE_EXAMS -> FilterChipRow(
                    items = StudyFilters.stateNames,
                    selectedItem = state.selectedStateFilter,
                    onSelected = onSelectStateFilter,
                    useAccentSelection = true
                )
                StudySection.SCIENCE -> FilterChipRow(
                    items = StudyFilters.scienceBranches,
                    selectedItem = state.selectedScienceBranch,
                    onSelected = onSelectScienceBranch
                )
                StudySection.MATHS -> FilterChipRow(
                    items = StudyFilters.mathTopics,
                    selectedItem = state.selectedMathTopic,
                    onSelected = onSelectMathTopic,
                    useAccentSelection = true
                )
            }
        }

        // Contextual Short Trick Launcher for the Active Topic
        item {
            val trickTopic = when (state.selectedStudySection) {
                StudySection.STATIC_GK -> when (state.selectedGkSection) {
                    "Polity", "History", "Geography", "Economy" -> state.selectedGkSection
                    else -> "Static GK"
                }
                StudySection.STATE_EXAMS -> when (state.selectedStateFilter) {
                    "RPSC CI" -> "Computer & CS"
                    "Rajasthan GK" -> "Rajasthan GK"
                    "Hindi Grammar" -> "Hindi Grammar"
                    "English Grammar" -> "English Grammar"
                    "All" -> "State Special"
                    else -> "State Special"
                }
                StudySection.SCIENCE -> when (state.selectedScienceBranch) {
                    "Physics", "Chemistry", "Biology" -> state.selectedScienceBranch
                    else -> "Physics"
                }
                StudySection.MATHS -> "Maths"
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                androidx.compose.material3.Surface(
                    onClick = { onOpenShortTricks(trickTopic) },
                    shape = RoundedCornerShape(14.dp),
                    color = accents.goldSoft,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("study_open_topic_tricks")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = strings.shortTricksTitle,
                                tint = accents.gold,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (strings.isHindi) {
                                    "${strings.translateLabel(trickTopic)} ट्रिक्स"
                                } else {
                                    "$trickTopic Short Tricks"
                                },
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1
                            )
                        }
                        Text(
                            text = "→",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = accents.gold
                        )
                    }
                }
                androidx.compose.material3.Surface(
                    onClick = {
                        val queue = when (state.selectedStudySection) {
                            StudySection.STATIC_GK -> filteredGk.map(BilingualContentHelper::fromStaticGk)
                            StudySection.STATE_EXAMS -> filteredStateNotes.map(BilingualContentHelper::fromStateNote)
                            StudySection.SCIENCE -> filteredScience.map(BilingualContentHelper::fromScience)
                            StudySection.MATHS -> filteredMaths.map(BilingualContentHelper::fromMath)
                        }
                        onOpenReadingMode(queue, 0)
                    },
                    shape = RoundedCornerShape(14.dp),
                    color = accents.tealSoft,
                    modifier = Modifier.testTag("study_open_reading_mode")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = strings.readingModeTitle,
                            tint = accents.tealInk,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = strings.readModeLabel,
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = accents.tealInk,
                            maxLines = 1
                        )
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(strings.contentLangTitle, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                ContentLangModeBar(
                    selected = ContentLangMode.fromCode(state.preferences.contentLangMode),
                    onSelect = onChangeContentLangMode
                )
            }
        }

        when (state.selectedStudySection) {
            StudySection.STATIC_GK -> {
                if (filteredGk.isEmpty()) {
                    item {
                        EmptyStateCard(
                            icon = Icons.Outlined.MenuBook,
                            title = "No Static GA notes found",
                            message = "Clear your search or choose another subject tab."
                        )
                    }
                } else {
                    items(filteredGk, key = { it.id }) { note ->
                        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                            StaticGkCard(
                                note = note,
                                onToggleBookmark = { onToggleGkBookmark(note) }
                            )
                            PersonalNoteFooter(
                                noteText = state.personalNotes["gk_${note.id}"]?.noteText,
                                onEdit = { onEditNote("gk_${note.id}", note.title) }
                            )
                        }
                    }
                }
            }
            StudySection.STATE_EXAMS -> {
                if (filteredStateNotes.isEmpty()) {
                    item {
                        EmptyStateCard(
                            icon = Icons.Outlined.MenuBook,
                            title = "No State Exam notes found",
                            message = "Clear your search or select another state."
                        )
                    }
                } else {
                    items(filteredStateNotes, key = { it.id }) { note ->
                        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                            StateExamCard(
                                note = note,
                                onToggleBookmark = { onToggleStateExamBookmark(note) }
                            )
                            PersonalNoteFooter(
                                noteText = state.personalNotes["st_${note.id}"]?.noteText,
                                onEdit = { onEditNote("st_${note.id}", note.title) }
                            )
                        }
                    }
                }
            }
            StudySection.SCIENCE -> {
                if (filteredScience.isEmpty()) {
                    item {
                        EmptyStateCard(
                            icon = Icons.Outlined.MenuBook,
                            title = "No Science notes found",
                            message = "Clear your search or switch branch filter."
                        )
                    }
                } else {
                    items(filteredScience, key = { it.id }) { note ->
                        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                            ScienceNoteCard(
                                note = note,
                                onToggleBookmark = { onToggleScienceBookmark(note) }
                            )
                            PersonalNoteFooter(
                                noteText = state.personalNotes["sci_${note.id}"]?.noteText,
                                onEdit = { onEditNote("sci_${note.id}", note.title) }
                            )
                        }
                    }
                }
            }
            StudySection.MATHS -> {
                if (filteredMaths.isEmpty()) {
                    item {
                        EmptyStateCard(
                            icon = Icons.Outlined.MenuBook,
                            title = "No formulas found",
                            message = "Clear your search or choose another maths topic."
                        )
                    }
                } else {
                    items(filteredMaths, key = { it.id }) { formula ->
                        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                            MathFormulaCard(
                                item = formula,
                                onToggleBookmark = { onToggleMathBookmark(formula) }
                            )
                            PersonalNoteFooter(
                                noteText = state.personalNotes["math_${formula.id}"]?.noteText,
                                onEdit = { onEditNote("math_${formula.id}", formula.title) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StaticGkCard(
    note: StaticGkEntity,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    EditorialCard(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TagPill(
                    text = note.section,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
                BookmarkIconButton(
                    isBookmarked = note.isBookmarked,
                    onToggle = onToggleBookmark
                )
            }
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = note.keyFact,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                note.bulletPoints.split("\n").filter { it.isNotBlank() }.forEach { bullet ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = LocalAccents.current.saffron
                        )
                        Text(
                            text = bullet,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Exams: ${note.examTags.replace(",", " · ")}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ScienceNoteCard(
    note: ScienceNoteEntity,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val (bg, fg) = when (note.branch) {
        "Physics" -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        "Chemistry" -> accents.goldSoft to accents.gold
        else -> accents.tealSoft to accents.tealInk
    }
    EditorialCard(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TagPill(text = note.branch, containerColor = bg, contentColor = fg)
                    TagPill(
                        text = note.topic,
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                BookmarkIconButton(
                    isBookmarked = note.isBookmarked,
                    onToggle = onToggleBookmark
                )
            }
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = note.summary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                note.keyFacts.split("\n").filter { it.isNotBlank() }.forEach { fact ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "▸",
                            color = accents.teal,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = fact,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(accents.goldSoft)
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = "Memory tip",
                    tint = accents.gold,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = note.memoryTip,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun MathFormulaCard(
    item: MathFormulaEntity,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showExample by remember(item.id) { mutableStateOf(false) }
    val accents = LocalAccents.current

    EditorialCard(
        modifier = modifier,
        onClick = { showExample = !showExample }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TagPill(
                    text = item.topic,
                    containerColor = accents.saffronSoft,
                    contentColor = accents.saffronInk
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BookmarkIconButton(
                        isBookmarked = item.isBookmarked,
                        onToggle = onToggleBookmark
                    )
                    Icon(
                        imageVector = if (showExample) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (showExample) "Hide example" else "Show example",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(10.dp))

            // Monospace Formula Slate
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(accents.heroTint)
                    .padding(14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = item.formula,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleSmall,
                        color = Color(0xFFF6D28B)
                    )
                    Text(
                        text = item.variables,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.78f)
                    )
                }
            }

            AnimatedVisibility(visible = showExample) {
                Column(
                    modifier = Modifier.padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "WORKED EXAMPLE",
                        style = MaterialTheme.typography.labelSmall,
                        color = accents.teal
                    )
                    Text(
                        text = item.exampleQuestion,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.7f))
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        item.exampleSteps.split("\n").filter { it.isNotBlank() }.forEach { step ->
                            Text(
                                text = step,
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(accents.tealSoft)
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Speed,
                            contentDescription = "Exam shortcut",
                            tint = accents.teal,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Shortcut: ${item.shortcutTip}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = accents.tealInk
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StateExamCard(
    note: StateExamNoteEntity,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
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
                        text = note.stateName,
                        containerColor = accents.saffronSoft,
                        contentColor = accents.saffronInk
                    )
                    TagPill(
                        text = note.examBody,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                BookmarkIconButton(
                    isBookmarked = note.isBookmarked,
                    onToggle = onToggleBookmark
                )
            }
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.7f))
                    .padding(10.dp)
            ) {
                Text(
                    text = note.quickFacts,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                note.keyPoints.split("\n").filter { it.isNotBlank() }.forEach { point ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = accents.saffron
                        )
                        Text(
                            text = point,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(accents.tealSoft)
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Rounded.AccountBalance,
                    contentDescription = "Rivers and schemes",
                    tint = accents.teal,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = note.schemesAndRivers,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                    color = accents.tealInk
                )
            }
        }
    }
}

@Composable
private fun PersonalNoteFooter(
    noteText: String?,
    onEdit: () -> Unit
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 6.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (!noteText.isNullOrBlank()) {
            Text(
                text = "${strings.personalNote}: $noteText",
                style = MaterialTheme.typography.bodySmall,
                color = accents.gold,
                maxLines = 2,
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            )
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }
        TextButton(onClick = onEdit) {
            Icon(
                imageVector = if (noteText.isNullOrBlank()) Icons.Outlined.EditNote else Icons.Rounded.EditNote,
                contentDescription = strings.personalNote,
                tint = if (noteText.isNullOrBlank()) MaterialTheme.colorScheme.onSurfaceVariant else accents.gold,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.size(4.dp))
            Text(
                text = strings.personalNote,
                style = MaterialTheme.typography.labelLarge,
                color = if (noteText.isNullOrBlank()) MaterialTheme.colorScheme.onSurfaceVariant else accents.gold
            )
        }
    }
}

