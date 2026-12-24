package com.example.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalContext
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

private val schoolBoards = listOf("All", "CBSE", "RBSE", "ICSE", "KV")
private val schoolClasses = listOf("All") + (1..12).map { "Class $it" }
private val schoolStreams = listOf("All", "General", "Science PCM", "Science PCB", "Commerce", "Arts")

@Composable
fun SchoolBooksScreen(
    totalCount: Int,
    contentLangMode: ContentLangMode = ContentLangMode.BOTH,
    onChangeContentLangMode: (ContentLangMode) -> Unit = {},
    onOpenReadingMode: (List<ReadingItem>, Int) -> Unit = { _, _ -> },
    onQuery: suspend (board: String, level: String, stream: String, query: String, savedOnly: Boolean, limit: Int) -> List<StudyLibraryEntity>,
    onToggleBookmark: (StudyLibraryEntity) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current

    var selectedBoard by remember { mutableStateOf("All") }
    var selectedClass by remember { mutableStateOf("All") }
    var selectedStream by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }
    var savedOnly by remember { mutableStateOf(false) }
    var limit by remember { mutableStateOf(80) }
    var items by remember { mutableStateOf<List<StudyLibraryEntity>>(emptyList()) }

    LaunchedEffect(selectedBoard, selectedClass, selectedStream, searchQuery, savedOnly, limit) {
        items = onQuery(selectedBoard, selectedClass, selectedStream, searchQuery, savedOnly, limit)
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("school_back_btn")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(strings.schoolBooksTitle, style = MaterialTheme.typography.titleLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(
                    "${strings.schoolBooksSubtitle} · $totalCount ${strings.itemsLabel}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (items.isNotEmpty()) {
                IconButton(
                    onClick = { onOpenReadingMode(items.map(BilingualContentHelper::fromLibrary), 0) },
                    modifier = Modifier.testTag("school_read_mode_btn")
                ) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = strings.readingModeTitle, tint = accents.saffron)
                }
            }
            FilterChip(
                selected = savedOnly,
                onClick = { savedOnly = !savedOnly },
                label = { Text(strings.bookmarkedOnlyLabel) },
                leadingIcon = {
                    Icon(
                        if (savedOnly) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                modifier = Modifier.padding(end = 8.dp).testTag("school_saved_chip")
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
                .testTag("school_search_input")
        )

        Spacer(Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(strings.contentLangTitle, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            ContentLangModeBar(selected = contentLangMode, onSelect = onChangeContentLangMode)
        }
        Spacer(Modifier.height(6.dp))
        FilterChipRow(
            items = schoolBoards,
            selectedItem = selectedBoard,
            onSelected = { selectedBoard = it; limit = 80 },
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(6.dp))
        FilterChipRow(
            items = schoolClasses,
            selectedItem = selectedClass,
            onSelected = { selectedClass = it; limit = 80 },
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(6.dp))
        FilterChipRow(
            items = schoolStreams,
            selectedItem = selectedStream,
            onSelected = { selectedStream = it; limit = 80 },
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item(key = "school_disclaimer") {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = accents.goldSoft,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = strings.schoolDisclaimer,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            if (items.isEmpty()) {
                item(key = "school_empty") {
                    Text(
                        text = strings.noResults,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(24.dp)
                    )
                }
            } else {
                itemsIndexed(items, key = { _, it -> it.id }) { idx, item ->
                    val title = when (contentLangMode) {
                        ContentLangMode.HI -> item.titleHi.ifBlank { item.titleEn }
                        ContentLangMode.EN -> item.titleEn
                        ContentLangMode.BOTH -> "${item.titleEn} · ${item.titleHi}"
                    }
                    val body = when (contentLangMode) {
                        ContentLangMode.HI -> item.bodyHi.ifBlank { item.bodyEn }
                        ContentLangMode.EN -> item.bodyEn
                        ContentLangMode.BOTH -> "${item.bodyEn}\n\n${item.bodyHi}"
                    }
                    EditorialCard(
                        onClick = { onOpenReadingMode(items.map(BilingualContentHelper::fromLibrary), idx) }
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                TagPill(item.boardOrUniv, accents.tealSoft, accents.tealInk)
                                TagPill(item.levelOrClass, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                if (item.streamOrBranch != "General") {
                                    TagPill(strings.translateLabel(item.streamOrBranch), accents.saffronSoft, accents.saffronInk)
                                }
                                Spacer(Modifier.weight(1f))
                                IconButton(
                                    onClick = {
                                        onToggleBookmark(item)
                                        items = items.map { if (it.id == item.id) it.copy(isBookmarked = !it.isBookmarked) else it }
                                    },
                                    modifier = Modifier.testTag("bm_${item.id}")
                                ) {
                                    Icon(
                                        if (item.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = strings.saved,
                                        tint = if (item.isBookmarked) accents.saffron else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = accents.teal, modifier = Modifier.size(18.dp))
                                Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
                            }
                            Text(
                                text = body,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = item.metaTag,
                                style = MaterialTheme.typography.labelSmall,
                                color = accents.saffronInk
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (item.officialUrl.startsWith("https://")) {
                                    OutlinedButton(
                                        onClick = {
                                            runCatching {
                                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.officialUrl)))
                                            }
                                        },
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.size(6.dp))
                                        Text(strings.officialPortalBtn)
                                    }
                                }
                                OutlinedButton(
                                    onClick = {
                                        val shareText = "$title\n\n$body\n${item.officialUrl}"
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }
                                        context.startActivity(Intent.createChooser(intent, strings.share))
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(),
                                    modifier = Modifier.height(48.dp)
                                ) {
                                    Icon(Icons.Rounded.Share, contentDescription = strings.share, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(6.dp))
                                    Text(strings.share)
                                }
                            }
                        }
                    }
                }

                if (items.size >= limit) {
                    item(key = "school_load_more") {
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
