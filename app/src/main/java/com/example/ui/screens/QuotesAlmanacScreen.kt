package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val quoteThemes = listOf("All", "Study", "Success", "Courage", "Wisdom", "Life", "Leadership")
private val almanacTypes = listOf("All", "National Day", "International Day", "Birthday", "Death", "Invention")
private val monthsShort = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")

@Composable
fun QuotesAlmanacScreen(
    contentLangMode: ContentLangMode = ContentLangMode.BOTH,
    onChangeContentLangMode: (ContentLangMode) -> Unit = {},
    onOpenReadingMode: (List<ReadingItem>, Int) -> Unit = { _, _ -> },
    onLoadQuotes: suspend () -> List<StudyLibraryEntity>,
    onLoadAlmanac: suspend (monthShort: String) -> List<StudyLibraryEntity>,
    onToggleBookmark: (StudyLibraryEntity) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current

    var selectedTab by remember { mutableIntStateOf(0) } // 0=Quotes, 1=Almanac
    var quotes by remember { mutableStateOf<List<StudyLibraryEntity>>(emptyList()) }
    var quoteTheme by remember { mutableStateOf("All") }
    var featuredIdx by remember { mutableIntStateOf(0) }

    val currentMonth = remember { SimpleDateFormat("MMM", Locale.US).format(Date()) }
    var selectedMonth by remember { mutableStateOf(if (currentMonth in monthsShort) currentMonth else "Dec") }
    var selectedType by remember { mutableStateOf("All") }
    var almanacList by remember { mutableStateOf<List<StudyLibraryEntity>>(emptyList()) }

    LaunchedEffect(Unit) {
        quotes = onLoadQuotes()
        if (quotes.isNotEmpty()) {
            val dayOfYear = SimpleDateFormat("D", Locale.US).format(Date()).toIntOrNull() ?: 1
            featuredIdx = dayOfYear % quotes.size
        }
    }

    LaunchedEffect(selectedMonth) {
        almanacList = onLoadAlmanac(selectedMonth)
    }

    val filteredQuotes = remember(quotes, quoteTheme) {
        if (quoteTheme == "All") quotes else quotes.filter { it.boardOrUniv == quoteTheme }
    }
    val filteredAlmanac = remember(almanacList, selectedType) {
        if (selectedType == "All") almanacList else almanacList.filter { it.boardOrUniv == selectedType }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("quotes_back_btn")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(strings.quotesAlmanacTitle, style = MaterialTheme.typography.titleLarge)
                Text(
                    strings.quotesAlmanacSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            val currentList = if (selectedTab == 0) filteredQuotes else filteredAlmanac
            if (currentList.isNotEmpty()) {
                IconButton(
                    onClick = { onOpenReadingMode(currentList.map(BilingualContentHelper::fromLibrary), 0) },
                    modifier = Modifier.testTag("quotes_read_mode_btn")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = strings.readingModeTitle, tint = accents.saffron)
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(strings.contentLangTitle, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            ContentLangModeBar(selected = contentLangMode, onSelect = onChangeContentLangMode)
        }

        PrimaryTabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text(strings.quotesTab) },
                modifier = Modifier.testTag("tab_quotes")
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text(strings.almanacTab) },
                modifier = Modifier.testTag("tab_almanac")
            )
        }

        if (selectedTab == 0) {
            val featured = quotes.getOrNull(featuredIdx)
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (featured != null) {
                    item(key = "featured_quote") {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .background(Brush.linearGradient(listOf(accents.heroTint, accents.tealInk)))
                                    .padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.FormatQuote, contentDescription = null, tint = Color(0xFFF3B76B))
                                    Text(strings.quoteOfDay.uppercase(Locale.US), style = MaterialTheme.typography.labelMedium, color = Color(0xFFF3B76B))
                                }
                                Text(featured.bodyHi, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold), color = Color.White)
                                Text(featured.bodyEn, style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic), color = Color.White.copy(alpha = 0.9f))
                                Text("— ${featured.titleHi} (${featured.titleEn})", style = MaterialTheme.typography.labelMedium, color = Color(0xFF8FD8C8))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = { if (quotes.isNotEmpty()) featuredIdx = (featuredIdx + 1) % quotes.size },
                                        colors = ButtonDefaults.buttonColors(containerColor = accents.saffron, contentColor = Color.White),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.size(6.dp))
                                        Text(strings.nextQuote)
                                    }
                                    OutlinedButton(
                                        onClick = { copyAndToast(context, "${featured.bodyHi}\n${featured.bodyEn}\n— ${featured.titleEn}", strings.copiedLabel) },
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Icon(Icons.Rounded.ContentCopy, contentDescription = strings.copyQuoteLabel, tint = Color.White, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.size(6.dp))
                                        Text(strings.copyQuoteLabel, color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }

                item(key = "quote_filters") {
                    FilterChipRow(items = quoteThemes, selectedItem = quoteTheme, onSelected = { quoteTheme = it })
                }

                items(filteredQuotes, key = { it.id }) { q ->
                    val idx = filteredQuotes.indexOf(q).coerceAtLeast(0)
                    EditorialCard(
                        onClick = { onOpenReadingMode(filteredQuotes.map(BilingualContentHelper::fromLibrary), idx) }
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                TagPill(strings.translateLabel(q.boardOrUniv), accents.saffronSoft, accents.saffronInk)
                                Spacer(Modifier.weight(1f))
                                IconButton(
                                    onClick = {
                                        onToggleBookmark(q)
                                        quotes = quotes.map { if (it.id == q.id) it.copy(isBookmarked = !it.isBookmarked) else it }
                                    }
                                ) {
                                    Icon(
                                        if (q.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = strings.saved,
                                        tint = if (q.isBookmarked) accents.saffron else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(onClick = {
                                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_TEXT, "${q.bodyHi}\n\n${q.bodyEn}\n— ${q.titleEn}")
                                    }
                                    context.startActivity(Intent.createChooser(shareIntent, strings.share))
                                }) {
                                    Icon(Icons.Rounded.Share, contentDescription = strings.share)
                                }
                            }
                            if (contentLangMode == ContentLangMode.HI || contentLangMode == ContentLangMode.BOTH) {
                                Text(q.bodyHi, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = MaterialTheme.colorScheme.onSurface)
                            }
                            if (contentLangMode == ContentLangMode.EN || contentLangMode == ContentLangMode.BOTH) {
                                Text(q.bodyEn, style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text("— ${q.titleHi} · ${q.titleEn}", style = MaterialTheme.typography.labelMedium, color = accents.tealInk)
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "almanac_months") {
                    FilterChipRow(items = monthsShort, selectedItem = selectedMonth, onSelected = { selectedMonth = it })
                }
                item(key = "almanac_types") {
                    FilterChipRow(items = almanacTypes, selectedItem = selectedType, onSelected = { selectedType = it })
                }
                if (filteredAlmanac.isEmpty()) {
                    item(key = "almanac_empty") {
                        Text(strings.noResults, modifier = Modifier.padding(24.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                } else {
                    items(filteredAlmanac, key = { it.id }) { e ->
                        val idx = filteredAlmanac.indexOf(e).coerceAtLeast(0)
                        val badgeColor = when (e.boardOrUniv) {
                            "National Day" -> accents.saffronSoft to accents.saffronInk
                            "International Day" -> accents.tealSoft to accents.tealInk
                            "Birthday" -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
                            "Invention" -> accents.goldSoft to MaterialTheme.colorScheme.onSurface
                            else -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
                        }
                        EditorialCard(
                            onClick = { onOpenReadingMode(filteredAlmanac.map(BilingualContentHelper::fromLibrary), idx) }
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    TagPill(strings.translateLabel(e.boardOrUniv), badgeColor.first, badgeColor.second)
                                    Spacer(Modifier.size(6.dp))
                                    if (e.subject.isNotBlank()) {
                                        TagPill(e.subject, MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Spacer(Modifier.weight(1f))
                                    IconButton(
                                        onClick = {
                                            onToggleBookmark(e)
                                            almanacList = almanacList.map { if (it.id == e.id) it.copy(isBookmarked = !it.isBookmarked) else it }
                                        }
                                    ) {
                                        Icon(
                                            if (e.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                            contentDescription = strings.saved,
                                            tint = if (e.isBookmarked) accents.saffron else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                if (contentLangMode == ContentLangMode.EN || contentLangMode == ContentLangMode.BOTH) {
                                    Text(e.titleEn, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
                                    Text(e.bodyEn, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (contentLangMode == ContentLangMode.HI || contentLangMode == ContentLangMode.BOTH) {
                                    Text(e.titleHi, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = accents.saffronInk)
                                    Text(e.bodyHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun copyAndToast(context: Context, text: String, toastMsg: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    cm?.setPrimaryClip(ClipData.newPlainText("DailyPulse Quote", text))
    Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show()
}
