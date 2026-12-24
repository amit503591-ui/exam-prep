package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings

private data class CutoffRecord(
    val exam: String,
    val maxMarks: Int,
    val gen: Int,
    val obc: Int,
    val ews: Int,
    val sc: Int,
    val st: Int,
    val year: String
)

private val cutoffRows = listOf(
    CutoffRecord("UPSC CSE Prelims (GS)", 200, 88, 84, 82, 74, 69, "PYQ Trend"),
    CutoffRecord("SSC CGL Tier-I", 200, 153, 146, 142, 126, 118, "PYQ Trend"),
    CutoffRecord("SSC CHSL Tier-I", 200, 157, 151, 148, 134, 125, "PYQ Trend"),
    CutoffRecord("SSC GD Constable (Avg)", 160, 128, 122, 118, 108, 99, "PYQ Trend"),
    CutoffRecord("SSC CPO Paper-I (Male)", 200, 138, 131, 133, 110, 109, "PYQ Trend"),
    CutoffRecord("RRB NTPC CBT-1 (Norm.)", 100, 78, 73, 71, 65, 58, "PYQ Trend"),
    CutoffRecord("RRB ALP CBT-1", 75, 56, 51, 49, 43, 38, "PYQ Trend"),
    CutoffRecord("IBPS PO Prelims", 100, 54, 52, 51, 46, 40, "PYQ Trend"),
    CutoffRecord("SBI PO Prelims", 100, 59, 57, 56, 50, 44, "PYQ Trend"),
    CutoffRecord("IBPS Clerk Prelims", 100, 76, 73, 72, 66, 59, "PYQ Trend"),
    CutoffRecord("RPSC RAS Prelims", 200, 101, 101, 101, 82, 78, "PYQ Trend"),
    CutoffRecord("RPSC CI (Basic)", 200, 103, 96, 94, 84, 80, "PYQ Trend"),
    CutoffRecord("UPPSC PCS Prelims", 200, 125, 124, 126, 108, 95, "PYQ Trend"),
    CutoffRecord("BPSC CCE Prelims", 150, 91, 87, 86, 75, 68, "PYQ Trend")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CutoffTrackerScreen(
    averageMockAccuracy: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current
    var category by remember { mutableStateOf("Gen") }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "कट-ऑफ़ ट्रैकर व संभावना" else "Historical Cutoff Tracker") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("cutoff_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            if (isHi) "आपकी वर्तमान मॉक सटीकता: $averageMockAccuracy%"
                            else "Your Current Mock Accuracy: $averageMockAccuracy%",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (isHi) "अपनी श्रेणी चुनें और पिछले वर्षों के अनुमानित कट-ऑफ़ से तुलना करें।"
                            else "Select your category to compare indicative PYQ cutoffs with your mock accuracy.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                        ) {
                            listOf("Gen", "OBC", "EWS", "SC", "ST").forEach { cat ->
                                FilterChip(
                                    selected = category == cat,
                                    onClick = { category = cat },
                                    label = { Text(cat) }
                                )
                            }
                        }
                    }
                }
            }

            items(cutoffRows, key = { it.exam }) { row ->
                val catScore = when (category) {
                    "OBC" -> row.obc
                    "EWS" -> row.ews
                    "SC" -> row.sc
                    "ST" -> row.st
                    else -> row.gen
                }
                val cutoffPct = (catScore * 100) / row.maxMarks
                val gap = averageMockAccuracy - cutoffPct
                val verdict = when {
                    averageMockAccuracy == 0 -> (if (isHi) "मॉक टेस्ट दें" else "Take a Mock")
                    gap >= 5 -> (if (isHi) "उच्च संभावना" else "Strong Chance")
                    gap >= -5 -> (if (isHi) "लक्ष्य के करीब" else "Borderline")
                    else -> (if (isHi) "अधिक अभ्यास" else "Needs Push")
                }
                val pillBg = when {
                    averageMockAccuracy == 0 -> MaterialTheme.colorScheme.secondaryContainer
                    gap >= 5 -> accents.emeraldSoft
                    gap >= -5 -> accents.saffronSoft
                    else -> accents.roseSoft
                }
                val pillFg = when {
                    averageMockAccuracy == 0 -> MaterialTheme.colorScheme.onSecondaryContainer
                    gap >= 5 -> accents.emerald
                    gap >= -5 -> accents.saffronInk
                    else -> accents.rose
                }
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                row.exam,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            TagPill(verdict, pillBg, pillFg)
                        }
                        Text(
                            "$category Cutoff: $catScore / ${row.maxMarks} ($cutoffPct%) · ${row.year}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LinearProgressIndicator(
                            progress = { (cutoffPct / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text(
                            "Gen ${row.gen} · OBC ${row.obc} · EWS ${row.ews} · SC ${row.sc} · ST ${row.st}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
