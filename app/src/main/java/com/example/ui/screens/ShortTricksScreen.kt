package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.ShortTricksSeed
import com.example.data.local.StudyLibraryEntity
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.EditorialCard
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.FilterChipRow
import com.example.ui.components.SearchInputField
import com.example.ui.components.TagPill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import com.example.util.BilingualContentHelper
import com.example.util.ContentLangMode
import com.example.util.ContentLangModeBar
import com.example.util.LocalAppStrings
import com.example.util.ReadingItem
import com.example.util.translateLabel

@Composable
fun ShortTricksScreen(
    initialCategory: String = "All",
    totalCount: Int,
    contentLangMode: ContentLangMode = ContentLangMode.BOTH,
    onChangeContentLangMode: (ContentLangMode) -> Unit = {},
    onOpenReadingMode: (List<ReadingItem>, Int) -> Unit = { _, _ -> },
    onQuery: suspend (category: String, query: String, savedOnly: Boolean, limit: Int) -> List<StudyLibraryEntity>,
    onToggleBookmark: (StudyLibraryEntity) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current

    var selectedCategory by remember(initialCategory) {
        mutableStateOf(
            if (initialCategory in ShortTricksSeed.categories) initialCategory else "All"
        )
    }
    var searchQuery by remember { mutableStateOf("") }
    var savedOnly by remember { mutableStateOf(false) }
    var items by remember { mutableStateOf<List<StudyLibraryEntity>>(emptyList()) }
    var refreshKey by remember { mutableStateOf(0) }

    LaunchedEffect(selectedCategory, searchQuery, savedOnly, refreshKey) {
        items = onQuery(selectedCategory, searchQuery, savedOnly, 200)
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Header Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("short_tricks_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.shortTricksTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = strings.shortTricksSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (items.isNotEmpty()) {
                IconButton(
                    onClick = { onOpenReadingMode(items.map(BilingualContentHelper::fromLibrary), 0) },
                    modifier = Modifier.testTag("tricks_read_mode_btn")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = strings.readingModeTitle, tint = accents.saffron)
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(accents.heroTint, Color(0xFF4A2E1A))
                            )
                        )
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.White.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = Color(0xFFF6D28B),
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (strings.isHindi) "सभी 20 विषयों की शॉर्ट ट्रिक्स" else "20 Exam Topics · Bilingual",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (strings.isHindi) {
                                    "$totalCount ऑफ़लाइन ट्रिक्स, सूत्र व मेमोरी कोड (HI + EN)"
                                } else {
                                    "$totalCount offline mnemonics, formulas & exam shortcuts"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }

            // Search + Saved toggle
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SearchInputField(
                        query = searchQuery,
                        onQueryChange = { searchQuery = it },
                        placeholder = if (strings.isHindi) "ट्रिक, सूत्र या विषय खोजें…" else "Search trick, formula, mnemonic…",
                        modifier = Modifier.weight(1f),
                        testTag = "tricks_search_input"
                    )
                    FilterChip(
                        selected = savedOnly,
                        onClick = { savedOnly = !savedOnly },
                        label = { Text(strings.bookmarkedOnlyLabel) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = accents.saffron,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("tricks_saved_only_chip")
                    )
                }
            }

            // Topic Categories Row + Bilingual Mode
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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
                    FilterChipRow(
                        items = ShortTricksSeed.categories,
                        selectedItem = selectedCategory,
                        onSelected = { selectedCategory = it },
                        useAccentSelection = true
                    )
                }
            }

            if (items.isEmpty()) {
                item {
                    EmptyStateCard(
                        icon = Icons.Rounded.Bolt,
                        title = strings.noResults,
                        message = if (savedOnly) {
                            if (strings.isHindi) "अभी कोई ट्रिक बुकमार्क नहीं की गई।" else "Bookmark any short trick to pin it here."
                        } else {
                            if (strings.isHindi) "खोज शब्द बदलें या 'सभी' चुनें।" else "Try clearing search or picking 'All' topics."
                        }
                    )
                }
            } else {
                items(items, key = { it.id }) { trick ->
                    val idx = items.indexOf(trick).coerceAtLeast(0)
                    ShortTrickCard(
                        trick = trick,
                        contentLangMode = contentLangMode,
                        isHindi = strings.isHindi,
                        onOpenReader = { onOpenReadingMode(items.map(BilingualContentHelper::fromLibrary), idx) },
                        onToggleBookmark = {
                            onToggleBookmark(trick)
                            refreshKey++
                        },
                        onCopy = {
                            val title = if (strings.isHindi) trick.titleHi else trick.titleEn
                            val body = if (strings.isHindi) trick.bodyHi else trick.bodyEn
                            val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            cm.setPrimaryClip(ClipData.newPlainText(title, "$title\n[${trick.metaTag}]\n$body"))
                            Toast.makeText(context, strings.copiedTrickLabel, Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ShortTrickCard(
    trick: StudyLibraryEntity,
    contentLangMode: ContentLangMode,
    isHindi: Boolean,
    onOpenReader: () -> Unit,
    onToggleBookmark: () -> Unit,
    onCopy: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    var showOtherLang by remember(trick.id, contentLangMode) {
        mutableStateOf(contentLangMode == ContentLangMode.BOTH)
    }

    EditorialCard(modifier = modifier, onClick = { showOtherLang = !showOtherLang }) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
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
                        text = strings.translateLabel(trick.boardOrUniv),
                        containerColor = accents.saffronSoft,
                        contentColor = accents.saffronInk
                    )
                    TagPill(
                        text = trick.levelOrClass,
                        containerColor = accents.tealSoft,
                        contentColor = accents.tealInk
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onOpenReader) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = strings.readingModeTitle,
                            tint = accents.teal,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(onClick = onCopy, modifier = Modifier.testTag("copy_trick_${trick.id}")) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = strings.copyQuoteLabel,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    BookmarkIconButton(isBookmarked = trick.isBookmarked, onToggle = onToggleBookmark)
                }
            }

            Text(
                text = if (isHindi) trick.titleHi else trick.titleEn,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )

            // High-Contrast Mnemonic / Formula Slate
            if (trick.metaTag.isNotBlank()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(accents.heroTint)
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Bolt,
                            contentDescription = null,
                            tint = Color(0xFFF6D28B),
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = trick.metaTag,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleSmall,
                            color = Color(0xFFF6D28B)
                        )
                    }
                }
            }

            Text(
                text = if (isHindi) trick.bodyHi else trick.bodyEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Bilingual Toggle Preview
            AnimatedVisibility(visible = showOtherLang) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.7f))
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = if (isHindi) "ENGLISH" else "हिंदी अनुवाद",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = accents.tealInk
                    )
                    Text(
                        text = if (isHindi) trick.titleEn else trick.titleHi,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isHindi) trick.bodyEn else trick.bodyHi,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${trick.subject} · ${trick.streamOrBranch.replace(",", " · ")}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(6.dp))
                Icon(
                    imageVector = if (showOtherLang) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (showOtherLang) "Hide translation" else "Show translation",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
