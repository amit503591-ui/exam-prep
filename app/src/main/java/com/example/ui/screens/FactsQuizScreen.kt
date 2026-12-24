package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.StaticGkEntity
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import kotlin.random.Random

private data class RapidFactQ(
    val topic: String,
    val statement: String,
    val isTrue: Boolean,
    val explanation: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FactsQuizScreen(
    staticGk: List<StaticGkEntity>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current

    var seed by remember { mutableIntStateOf(1) }
    val questions = remember(staticGk, seed) {
        val rng = Random(seed)
        val pool = staticGk.shuffled(rng).take(12)
        if (pool.size < 4) {
            listOf(
                RapidFactQ("Polity", "Article 32 is called the Heart and Soul of the Indian Constitution.", true, "Dr. B.R. Ambedkar described Article 32 (Right to Constitutional Remedies) this way."),
                RapidFactQ("Science", "The SI unit of electric current is the Volt.", false, "The SI unit of electric current is the Ampere (A); Volt is for potential difference."),
                RapidFactQ("Geography", "Tropic of Cancer passes through 8 Indian states.", true, "Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram."),
                RapidFactQ("Economy", "RBI was nationalized in 1949.", true, "RBI was established in 1935 and nationalized on 1 Jan 1949.")
            )
        } else {
            pool.mapIndexed { idx, item ->
                val makeTrue = idx % 2 == 0
                val stmt = if (makeTrue) {
                    "${item.title}: ${item.keyFact}"
                } else {
                    val swap = pool[(idx + 1) % pool.size]
                    "${item.title}: ${swap.keyFact}"
                }
                RapidFactQ(
                    topic = item.section,
                    statement = stmt,
                    isTrue = makeTrue,
                    explanation = "${item.title} — ${item.keyFact}"
                )
            }
        }
    }

    var currentIdx by remember(seed) { mutableIntStateOf(0) }
    var score by remember(seed) { mutableIntStateOf(0) }
    var answered by remember(seed) { mutableStateOf<Boolean?>(null) }

    val done = currentIdx >= questions.size
    val current = if (!done) questions[currentIdx] else null

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "तथ्य-से-क्विज़ (रैपिड फ़ायर)" else "Facts-to-Quiz Rapid Fire") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("factsquiz_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
                    }
                },
                actions = {
                    IconButton(onClick = { seed++ }) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "New Set")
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
            if (done) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = accents.emeraldSoft),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                if (isHi) "क्विज़ समाप्त!" else "Quiz Complete!",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (isHi) "स्कोर: $score / ${questions.size}" else "Score: $score / ${questions.size}",
                                style = MaterialTheme.typography.titleLarge,
                                color = accents.emerald
                            )
                            Button(onClick = { seed++ }, modifier = Modifier.fillMaxWidth()) {
                                Text(if (isHi) "नया सेट खेलें" else "Play New Random Set")
                            }
                        }
                    }
                }
            } else if (current != null) {
                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        TagPill("${currentIdx + 1} / ${questions.size}", accents.saffronSoft, accents.saffronInk)
                        TagPill("${if (isHi) "स्कोर" else "Score"}: $score", accents.emeraldSoft, accents.emerald)
                    }
                }
                item {
                    EditorialCard {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            TagPill(current.topic, MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
                            Text(
                                if (isHi) "क्या यह कथन सही है या गलत?" else "True or False?",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(current.statement, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(
                            onClick = {
                                if (answered == null) {
                                    answered = true
                                    if (current.isTrue) score++
                                }
                            },
                            enabled = answered == null,
                            modifier = Modifier.weight(1f).testTag("factsquiz_true_btn")
                        ) { Text(if (isHi) "✓ सही (True)" else "✓ True") }
                        OutlinedButton(
                            onClick = {
                                if (answered == null) {
                                    answered = false
                                    if (!current.isTrue) score++
                                }
                            },
                            enabled = answered == null,
                            modifier = Modifier.weight(1f).testTag("factsquiz_false_btn")
                        ) { Text(if (isHi) "✗ गलत (False)" else "✗ False") }
                    }
                }
                if (answered != null) {
                    val isCorrect = answered == current.isTrue
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isCorrect) accents.emeraldSoft else accents.roseSoft),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    if (isCorrect) (if (isHi) "सही उत्तर!" else "Correct!")
                                    else (if (isHi) "गलत! सही उत्तर: ${if (current.isTrue) "सही" else "गलत"}" else "Incorrect! Correct answer: ${if (current.isTrue) "True" else "False"}"),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(current.explanation, style = MaterialTheme.typography.bodySmall)
                                Button(
                                    onClick = {
                                        currentIdx++
                                        answered = null
                                    },
                                    modifier = Modifier.fillMaxWidth().testTag("factsquiz_next_btn")
                                ) { Text(if (isHi) "अगला प्रश्न →" else "Next Question →") }
                            }
                        }
                    }
                }
            }
        }
    }
}
