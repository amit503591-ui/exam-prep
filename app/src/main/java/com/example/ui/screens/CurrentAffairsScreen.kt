package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Newspaper
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.CurrentAffairEntity
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.CalendarDateStrip
import com.example.ui.components.EditorialCard
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.FilterChipRow
import com.example.ui.components.SearchInputField
import com.example.ui.components.TagPill
import com.example.ui.state.AffairPeriod
import com.example.ui.state.MainUiState
import com.example.ui.state.StudyFilters
import com.example.ui.theme.LocalAccents
import com.example.util.BilingualContentHelper
import com.example.util.LocalAppStrings
import com.example.util.ReadingItem
import com.example.util.translateLabel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrentAffairsScreen(
    state: MainUiState,
    onSelectPeriod: (AffairPeriod) -> Unit,
    onSelectCalendarDate: (String?) -> Unit,
    onSelectExam: (String) -> Unit,
    onSelectCategory: (String) -> Unit,
    onQueryChange: (String) -> Unit,
    onSync: () -> Unit,
    onStartAudio: (List<CurrentAffairEntity>) -> Unit,
    onExportPdf: (AffairPeriod) -> Unit,
    onEditNote: (String, String) -> Unit,
    onToggleBookmark: (CurrentAffairEntity) -> Unit,
    onToggleRead: (CurrentAffairEntity) -> Unit,
    onOpenReadingMode: (List<ReadingItem>, Int) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    val context = LocalContext.current

    val calendarDates = remember(state.currentAffairs) {
        state.currentAffairs.groupBy { it.dateIso }
            .entries.sortedByDescending { it.key }
            .take(14)
            .map { (date, list) -> date to list.any { !it.isRead } }
    }

    val filtered = remember(
        state.currentAffairs,
        state.selectedExam,
        state.selectedCategory,
        state.selectedCalendarDate,
        state.searchQuery
    ) {
        val q = state.searchQuery.trim().lowercase()
        state.currentAffairs.filter { item ->
            val matchDate = state.selectedCalendarDate == null || item.dateIso == state.selectedCalendarDate
            val matchExam = state.selectedExam == "All" ||
                item.examTags.split(",").any { it.trim() == state.selectedExam }
            val matchCat = state.selectedCategory == "All" || item.category == state.selectedCategory
            val matchQuery = q.isEmpty() ||
                item.title.lowercase().contains(q) ||
                item.oneLiner.lowercase().contains(q) ||
                item.category.lowercase().contains(q)
            matchDate && matchExam && matchCat && matchQuery
        }
    }

    val grouped: List<Pair<String, List<CurrentAffairEntity>>> = remember(filtered, state.selectedPeriod) {
        when (state.selectedPeriod) {
            AffairPeriod.DAILY -> filtered.groupBy { it.dateIso }.entries
                .sortedByDescending { it.key }
                .map { it.key to it.value }
            AffairPeriod.WEEKLY -> filtered.groupBy { it.weekKey to it.weekLabel }.entries
                .sortedByDescending { it.key.first }
                .map { it.key.second to it.value }
            AffairPeriod.MONTHLY -> filtered.groupBy { it.monthKey to it.monthLabel }.entries
                .sortedByDescending { it.key.first }
                .map { it.key.second to it.value }
            AffairPeriod.YEARLY -> filtered.groupBy { it.year }.entries
                .sortedByDescending { it.key }
                .map { "${it.key} Yearly Compilation" to it.value }
        }
    }

    PullToRefreshBox(
        isRefreshing = state.isSyncing,
        onRefresh = onSync,
        modifier = modifier.fillMaxSize().testTag("affairs_pull_refresh")
    ) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 4.dp, top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(strings.affairsTitle, style = MaterialTheme.typography.headlineLarge)
                    Text(
                        text = "${filtered.size} ${strings.itemsLabel} · ${strings.translateLabel(state.selectedPeriod.label)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (filtered.isNotEmpty()) {
                        IconButton(
                            onClick = { onOpenReadingMode(filtered.map(BilingualContentHelper::fromAffair), 0) },
                            modifier = Modifier.testTag("affairs_read_mode_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = strings.readingModeTitle, tint = accents.saffron)
                        }
                    }
                    IconButton(onClick = { onStartAudio(filtered) }) {
                        Icon(Icons.Rounded.GraphicEq, contentDescription = "Listen to current affairs", tint = accents.teal)
                    }
                    IconButton(onClick = { onExportPdf(state.selectedPeriod) }) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export PDF digest", tint = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = onSync, modifier = Modifier.testTag("affairs_sync_button")) {
                        if (state.isSyncing) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        } else {
                            Icon(Icons.Rounded.Refresh, contentDescription = "Sync live headlines", tint = accents.saffron)
                        }
                    }
                }
            }
        }

        // Daily / Weekly / Monthly / Yearly Segmented Tabs
        item {
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                AffairPeriod.entries.forEachIndexed { idx, period ->
                    SegmentedButton(
                        selected = state.selectedPeriod == period && state.selectedCalendarDate == null,
                        onClick = { onSelectPeriod(period) },
                        shape = SegmentedButtonDefaults.itemShape(idx, AffairPeriod.entries.size),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = MaterialTheme.colorScheme.primary,
                            activeContentColor = MaterialTheme.colorScheme.onPrimary,
                            inactiveContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            inactiveContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("period_${period.name.lowercase()}")
                    ) {
                        Text(strings.translateLabel(period.label), style = MaterialTheme.typography.labelLarge, maxLines = 1)
                    }
                }
            }
        }

        // Calendar Date Strip with Unread Dots
        item {
            CalendarDateStrip(
                datesWithUnread = calendarDates,
                selectedDate = state.selectedCalendarDate,
                onSelectDate = onSelectCalendarDate
            )
        }

        item {
            SearchInputField(
                query = state.searchQuery,
                onQueryChange = onQueryChange,
                placeholder = if (strings.isHindi) "वन-लाइनर, विषय, तिथि खोजें…" else "Search one-liners, topics, dates…",
                modifier = Modifier.padding(horizontal = 16.dp),
                testTag = "affairs_search_input"
            )
        }

        item { FilterChipRow(StudyFilters.exams, state.selectedExam, onSelectExam, useAccentSelection = true) }
        item { FilterChipRow(StudyFilters.categories, state.selectedCategory, onSelectCategory) }

        if (grouped.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Outlined.Newspaper,
                    title = strings.noResults,
                    message = if (strings.isHindi) "तिथि, परीक्षा या श्रेणी फ़िल्टर बदलकर देखें।" else "Try changing the date, exam, or category filter."
                )
            }
        } else {
            grouped.forEach { (groupHeader, groupItems) ->
                item(key = "hdr_$groupHeader") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, top = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = groupHeader,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainer)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text("${groupItems.size} ${strings.itemsLabel}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                items(groupItems, key = { it.id }) { affair ->
                    val note = state.personalNotes["ca_${affair.id}"]?.noteText
                    ExpandableOneLinerCard(
                        affair = affair,
                        personalNote = note,
                        onOpenReader = {
                            val idx = filtered.indexOfFirst { it.id == affair.id }.coerceAtLeast(0)
                            onOpenReadingMode(filtered.map(BilingualContentHelper::fromAffair), idx)
                        },
                        onToggleBookmark = { onToggleBookmark(affair) },
                        onToggleRead = { onToggleRead(affair) },
                        onEditNote = { onEditNote("ca_${affair.id}", affair.title) },
                        onShare = {
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(
                                    Intent.EXTRA_TEXT,
                                    "📌 ${affair.dateIso} · ${affair.category}\n${affair.oneLiner}\n\nExams: ${affair.examTags}\n— Shared via DailyPulse"
                                )
                            }
                            context.startActivity(Intent.createChooser(sendIntent, "Share One-Liner"))
                        },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
    }
}

@Composable
private fun ExpandableOneLinerCard(
    affair: CurrentAffairEntity,
    personalNote: String?,
    onOpenReader: () -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleRead: () -> Unit,
    onEditNote: () -> Unit,
    onShare: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember(affair.id) { mutableStateOf(false) }
    val accents = LocalAccents.current

    EditorialCard(modifier = modifier, onClick = { expanded = !expanded }) {
        Column(modifier = Modifier.padding(14.dp)) {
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
                        text = affair.category,
                        containerColor = if (affair.isFromLiveFeed) accents.saffronSoft else MaterialTheme.colorScheme.primaryContainer,
                        contentColor = if (affair.isFromLiveFeed) accents.saffronInk else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    if (affair.isFromLiveFeed) {
                        TagPill("LIVE", accents.tealSoft, accents.tealInk)
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = affair.oneLiner,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = if (affair.isRead) FontWeight.Normal else FontWeight.Medium
                )
            )

            if (!personalNote.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(accents.goldSoft)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "Note: $personalNote",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.65f))
                            .padding(12.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("EXAM CONTEXT", style = MaterialTheme.typography.labelSmall, color = accents.saffron)
                            Text(affair.detail, style = MaterialTheme.typography.bodyMedium)
                            Text("Source: ${affair.source} · ${affair.dateIso}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = affair.examTags.replace(",", " · "),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onOpenReader) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = "Open Reading Mode",
                            tint = accents.saffron,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(onClick = onEditNote) {
                        Icon(
                            imageVector = if (personalNote.isNullOrBlank()) Icons.Outlined.EditNote else Icons.Rounded.EditNote,
                            contentDescription = "Add or edit personal note",
                            tint = if (personalNote.isNullOrBlank()) MaterialTheme.colorScheme.onSurfaceVariant else accents.gold,
                            modifier = Modifier.size(21.dp)
                        )
                    }
                    IconButton(onClick = onToggleRead) {
                        Icon(
                            imageVector = if (affair.isRead) Icons.Rounded.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = if (affair.isRead) "Mark unread" else "Mark read",
                            tint = if (affair.isRead) accents.teal else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    BookmarkIconButton(isBookmarked = affair.isBookmarked, onToggle = onToggleBookmark)
                    IconButton(onClick = onShare) {
                        Icon(Icons.Rounded.Share, contentDescription = "Share", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(19.dp))
                    }
                }
            }
        }
    }
}
