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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.ProceduralTopicGenerator
import com.example.data.local.StudyLibraryEntity
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.ContentLangMode
import com.example.util.LocalAppStrings
import com.example.util.ReadingItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiveTopicBankScreen(
    contentLangMode: ContentLangMode,
    onOpenReadingMode: (List<ReadingItem>, Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current

    var selectedTopic by remember { mutableStateOf(ProceduralTopicGenerator.topics.first()) }
    var startIndex by remember { mutableIntStateOf(1) }
    var jumpText by remember { mutableStateOf("1") }
    val pageSize = 25

    val pageItems: List<StudyLibraryEntity> = remember(selectedTopic, startIndex) {
        ProceduralTopicGenerator.generatePage(selectedTopic, startIndex, pageSize)
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "100K+/विषय लाइव बैंक" else "100K+ Per Topic Bank") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("livebank_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val reading = pageItems.map { item ->
                            ReadingItem(
                                id = item.id,
                                badge = item.boardOrUniv,
                                titleEn = item.titleEn,
                                titleHi = item.titleHi,
                                bodyEn = item.bodyEn,
                                bodyHi = item.bodyHi,
                                metaLine = item.metaTag,
                                isBookmarked = false
                            )
                        }
                        onOpenReadingMode(reading, 0)
                    }) {
                        Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = "Reading Mode")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            if (isHi) "हर विषय में 1,00,000+ यूनिक तथ्य व अभ्यास बिंदु (शून्य अतिरिक्त स्टोरेज!)"
                            else "100,000+ Unique Bilingual Points per Topic (Zero Storage Bloat)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (isHi) "किसी भी विषय को चुनें और #1 से #1,00,000 तक तुरंत खोलें। 115K+ ऑफ़लाइन कार्ड डेटाबेस में भी सुरक्षित हैं।"
                            else "Pick any of the ${ProceduralTopicGenerator.topics.size} topics and jump directly to any index from #1 to #100,000 without filling device storage.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = jumpText,
                                onValueChange = { if (it.length <= 6 && it.all(Char::isDigit)) jumpText = it },
                                label = { Text("#1–100000") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            Button(onClick = {
                                startIndex = (jumpText.toIntOrNull() ?: 1).coerceIn(1, ProceduralTopicGenerator.ITEMS_PER_TOPIC - pageSize + 1)
                            }) { Text(if (isHi) "जाएँ" else "Jump") }
                        }
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(ProceduralTopicGenerator.topics) { topic ->
                        FilterChip(
                            selected = selectedTopic == topic,
                            onClick = { selectedTopic = topic; startIndex = 1; jumpText = "1" },
                            label = { Text(topic) }
                        )
                    }
                }
            }

            items(pageItems, key = { it.id }) { item ->
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            TagPill(item.streamOrBranch, accents.saffronSoft, accents.saffronInk)
                            TagPill(item.metaTag, MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
                        }
                        if (contentLangMode != ContentLangMode.HI) {
                            Text(item.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(item.bodyEn, style = MaterialTheme.typography.bodySmall)
                        }
                        if (contentLangMode != ContentLangMode.EN) {
                            Text(item.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, color = accents.saffronInk)
                            Text(item.bodyHi, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    OutlinedButton(
                        enabled = startIndex > 1,
                        onClick = {
                            startIndex = (startIndex - pageSize).coerceAtLeast(1)
                            jumpText = startIndex.toString()
                        }
                    ) { Text("← ${if (isHi) "पिछला" else "Prev"}") }
                    Button(
                        enabled = startIndex + pageSize <= ProceduralTopicGenerator.ITEMS_PER_TOPIC,
                        onClick = {
                            startIndex = (startIndex + pageSize).coerceAtMost(ProceduralTopicGenerator.ITEMS_PER_TOPIC - pageSize + 1)
                            jumpText = startIndex.toString()
                        }
                    ) {
                        Text(if (isHi) "अगला 25" else "Next 25")
                        Spacer(Modifier.height(0.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                    }
                }
            }
        }
    }
}
