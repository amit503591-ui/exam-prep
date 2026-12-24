package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.data.local.StudyLibraryEntity
import com.example.ui.components.EditorialCard
import com.example.ui.components.FilterChipRow
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.BilingualContentHelper
import com.example.util.ContentLangMode
import com.example.util.ContentLangModeBar
import com.example.util.LocalAppStrings
import com.example.util.ReadingItem
import com.example.util.translateLabel

private val vaultCategories = listOf(
    "All", "Quant Drill", "CS & IT", "Reasoning", "Physics", "Chemistry",
    "Conversions", "Constitution", "History", "World GK", "Economy", "Biology",
    "English Grammar", "Hindi Grammar", "Static GK", "Rajasthan GK", "Pedagogy",
    "Periodic Table", "Bilingual Vocab"
)

@Composable
fun VaultBrowserScreen(
    totalCount: Int,
    contentLangMode: ContentLangMode,
    isBuildingFiftyK: Boolean = false,
    fiftyKInserted: Int = 0,
    fiftyKTarget: Int = 54000,
    isBuildingFactsVault: Boolean = false,
    factsInserted: Int = 0,
    factsTarget: Int = 55000,
    isAuditingDuplicates: Boolean = false,
    duplicateAuditSummary: String? = null,
    onRunDuplicateAudit: () -> Unit = {},
    onChangeContentLangMode: (ContentLangMode) -> Unit,
    onOpenReadingMode: (List<ReadingItem>, Int) -> Unit,
    onQuery: suspend (category: String, query: String, savedOnly: Boolean, factsOnly: Boolean, limit: Int) -> List<StudyLibraryEntity>,
    onToggleBookmark: (StudyLibraryEntity) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current

    var selectedCat by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }
    var savedOnly by remember { mutableStateOf(false) }
    var factsOnly by remember { mutableStateOf(false) }
    var limit by remember { mutableStateOf(80) }
    var items by remember { mutableStateOf<List<StudyLibraryEntity>>(emptyList()) }

    LaunchedEffect(selectedCat, searchQuery, savedOnly, factsOnly, limit, isBuildingFiftyK, isBuildingFactsVault, isAuditingDuplicates) {
        items = onQuery(selectedCat, searchQuery, savedOnly, factsOnly, limit)
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("vault_back_btn")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(strings.vaultBrowserTitle, style = MaterialTheme.typography.titleLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(
                    "$totalCount+ ${strings.itemsLabel} · ${strings.offlineVaultBadge}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (items.isNotEmpty()) {
                IconButton(
                    onClick = { onOpenReadingMode(items.map(BilingualContentHelper::fromLibrary), 0) },
                    modifier = Modifier.testTag("vault_read_mode_btn")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = strings.readingModeTitle, tint = accents.saffron)
                }
            }
            FilterChip(
                selected = savedOnly,
                onClick = { savedOnly = !savedOnly },
                label = { Text(strings.bookmarkedOnlyLabel) },
                modifier = Modifier.padding(end = 8.dp).testTag("vault_saved_chip")
            )
        }

        // Live background seeding status strip (50k drill pack or 54k Facts & Points pack)
        val showBuildStrip = isBuildingFiftyK || isBuildingFactsVault
        val activeLabel = if (isBuildingFactsVault) strings.vaultBuildingFactsLabel else strings.vaultBuildingLabel
        val activeDone = if (isBuildingFactsVault) factsInserted else fiftyKInserted
        val activeTarget = if (isBuildingFactsVault) factsTarget else fiftyKTarget
        AnimatedVisibility(visible = showBuildStrip) {
            Surface(
                color = accents.tealSoft,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = activeLabel,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = accents.tealInk,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "$activeDone / $activeTarget",
                            style = MaterialTheme.typography.labelSmall,
                            color = accents.tealInk
                        )
                    }
                    LinearProgressIndicator(
                        progress = { (activeDone.toFloat() / activeTarget.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth().height(5.dp),
                        color = accents.teal
                    )
                }
            }
        }

        AnimatedVisibility(visible = duplicateAuditSummary != null) {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Text(
                    text = duplicateAuditSummary ?: "",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }
        }

        // Search + EN / HI / BOTH Selector Row
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it; limit = 80 },
                placeholder = { Text(strings.searchHint, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = strings.search) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Rounded.Close, contentDescription = strings.clear)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f).testTag("vault_search_input")
            )
        }

        Spacer(Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.contentLangTitle,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            ContentLangModeBar(selected = contentLangMode, onSelect = onChangeContentLangMode)
        }

        Spacer(Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilterChip(
                selected = factsOnly,
                onClick = { factsOnly = !factsOnly; limit = 80 },
                label = { Text(strings.factsPointsOnlyLabel, maxLines = 1) },
                modifier = Modifier.testTag("vault_facts_only_chip")
            )
            OutlinedButton(
                onClick = onRunDuplicateAudit,
                enabled = !isAuditingDuplicates,
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                modifier = Modifier.height(48.dp).testTag("vault_audit_duplicates_btn")
            ) {
                Text(
                    if (isAuditingDuplicates) strings.auditingDuplicatesLabel else strings.auditDuplicatesLabel,
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 1
                )
            }
        }

        Spacer(Modifier.height(4.dp))
        FilterChipRow(
            items = vaultCategories,
            selectedItem = selectedCat,
            onSelected = { selectedCat = it; limit = 80 },
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(6.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (items.isEmpty()) {
                item(key = "vault_empty") {
                    Text(strings.noResults, modifier = Modifier.padding(24.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                itemsIndexed(items, key = { _, it -> it.id }) { idx, item ->
                    EditorialCard(
                        onClick = { onOpenReadingMode(items.map(BilingualContentHelper::fromLibrary), idx) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    TagPill(strings.translateLabel(item.boardOrUniv), accents.tealSoft, accents.tealInk)
                                    TagPill(item.levelOrClass, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                }
                                if (contentLangMode == ContentLangMode.EN || contentLangMode == ContentLangMode.BOTH) {
                                    Text(item.titleEn, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                                    Text(item.bodyEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (contentLangMode == ContentLangMode.BOTH) {
                                    HorizontalDivider(color = accents.cardBorder.copy(alpha = 0.5f))
                                }
                                if (contentLangMode == ContentLangMode.HI || contentLangMode == ContentLangMode.BOTH) {
                                    Text(
                                        item.titleHi.ifBlank { item.titleEn },
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = accents.saffronInk
                                    )
                                    Text(
                                        item.bodyHi.ifBlank { item.bodyEn },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                IconButton(
                                    onClick = {
                                        onToggleBookmark(item)
                                        items = items.map { if (it.id == item.id) it.copy(isBookmarked = !it.isBookmarked) else it }
                                    }
                                ) {
                                    Icon(
                                        if (item.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = strings.saved,
                                        tint = if (item.isBookmarked) accents.saffron else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(
                                    onClick = { onOpenReadingMode(items.map(BilingualContentHelper::fromLibrary), idx) }
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Rounded.MenuBook,
                                        contentDescription = strings.readingModeTitle,
                                        tint = accents.teal,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                }
                if (items.size >= limit) {
                    item(key = "vault_load_more") {
                        OutlinedButton(
                            onClick = { limit += 80 },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text(strings.loadMoreLabel)
                        }
                    }
                }
            }
        }
    }
}

