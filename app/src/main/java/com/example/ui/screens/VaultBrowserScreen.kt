package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import com.example.util.LocalAppStrings
import com.example.util.translateLabel

private val vaultCategories = listOf(
    "All", "Periodic Table", "World GK", "Constitution",
    "Bilingual Vocab", "Hindi Grammar", "CS & IT", "Conversions", "Quant Drill"
)

@Composable
fun VaultBrowserScreen(
    totalCount: Int,
    onQuery: suspend (category: String, query: String, savedOnly: Boolean, limit: Int) -> List<StudyLibraryEntity>,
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
    var limit by remember { mutableStateOf(80) }
    var items by remember { mutableStateOf<List<StudyLibraryEntity>>(emptyList()) }

    LaunchedEffect(selectedCat, searchQuery, savedOnly, limit) {
        items = onQuery(selectedCat, searchQuery, savedOnly, limit)
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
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
            FilterChip(
                selected = savedOnly,
                onClick = { savedOnly = !savedOnly },
                label = { Text(strings.bookmarkedOnlyLabel) },
                modifier = Modifier.padding(end = 8.dp).testTag("vault_saved_chip")
            )
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it; limit = 80 },
            placeholder = { Text(strings.searchHint) },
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
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("vault_search_input")
        )

        Spacer(Modifier.height(8.dp))
        FilterChipRow(
            items = vaultCategories,
            selectedItem = selectedCat,
            onSelected = { selectedCat = it; limit = 80 },
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(8.dp))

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
                items(items, key = { it.id }) { item ->
                    val title = if (strings.isHindi) item.titleHi else item.titleEn
                    val body = if (strings.isHindi) item.bodyHi else item.bodyEn
                    EditorialCard {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    TagPill(strings.translateLabel(item.boardOrUniv), accents.tealSoft, accents.tealInk)
                                    TagPill(item.levelOrClass, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                }
                                Text(title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                                Text(body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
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
