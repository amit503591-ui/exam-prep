package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.EditorialCard
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import kotlinx.coroutines.delay

private val englishPassages = listOf(
    "The Constitution of India came into force on twenty sixth January nineteen fifty and established a sovereign socialist secular democratic republic. Public administration requires integrity transparency and timely service delivery to every citizen across urban and rural regions.",
    "Digital public infrastructure including unified payments interface and Aadhaar enabled services has transformed governance efficiency across India. Candidates preparing for SSC CHSL CGL and state clerk exams must maintain both steady speed and high typing accuracy under exam pressure."
)

private val hindiPassages = listOf(
    "भारत का संविधान छब्बीस जनवरी उन्नीस सौ पचास को लागू हुआ और इसने प्रत्येक नागरिक को मौलिक अधिकार एवं न्याय की गारंटी प्रदान की। सरकारी सेवाओं में सफलता के लिए निरंतर अभ्यास, सटीकता और समय प्रबंधन सबसे महत्वपूर्ण हैं।",
    "प्रशासनिक दक्षता बढ़ाने के लिए डिजिटल इंडिया अभियान ने ग्रामीण और शहरी क्षेत्रों में पारदर्शी सेवाएँ उपलब्ध कराई हैं। प्रतियोगी परीक्षाओं की टाइपिंग परीक्षा में शुद्धता और गति दोनों पर समान ध्यान देना आवश्यक होता है।"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TypingTestScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current

    var lang by remember { mutableStateOf("EN") }
    var durationMin by remember { mutableIntStateOf(2) }
    var passageIdx by remember { mutableIntStateOf(0) }
    var typedText by remember { mutableStateOf("") }
    var isRunning by remember { mutableStateOf(false) }
    var remainingSec by remember { mutableIntStateOf(durationMin * 60) }
    var isFinished by remember { mutableStateOf(false) }

    val passage = if (lang == "EN") {
        englishPassages[passageIdx % englishPassages.size]
    } else {
        hindiPassages[passageIdx % hindiPassages.size]
    }

    LaunchedEffect(isRunning, remainingSec) {
        if (isRunning && remainingSec > 0) {
            delay(1000L)
            remainingSec -= 1
            if (remainingSec == 0) {
                isRunning = false
                isFinished = true
            }
        }
    }

    val elapsedSec = (durationMin * 60 - remainingSec).coerceAtLeast(1)
    val elapsedMin = elapsedSec / 60.0
    val refWords = remember(passage) { passage.split(" ").filter { it.isNotBlank() } }
    val typedWords = typedText.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    val correctWords = typedWords.indices.count { i -> i < refWords.size && typedWords[i] == refWords[i] }
    val wrongWords = (typedWords.size - correctWords).coerceAtLeast(0)
    val grossWpm = if (typedText.isEmpty()) 0 else ((typedText.length / 5.0) / elapsedMin).toInt()
    val netWpm = if (typedText.isEmpty()) 0 else ((correctWords.toDouble()) / elapsedMin).toInt()
    val accuracy = if (typedWords.isEmpty()) 100 else ((correctWords * 100) / typedWords.size).coerceIn(0, 100)
    val errorPct = 100 - accuracy

    fun resetTest(newDur: Int = durationMin) {
        durationMin = newDur
        remainingSec = newDur * 60
        typedText = ""
        isRunning = false
        isFinished = false
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "टाइपिंग स्पीड टेस्ट (EN + HI)" else "Typing Speed Test (EN + HI)") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("typing_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
                    }
                },
                actions = {
                    IconButton(onClick = { passageIdx++; resetTest() }) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Reset")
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
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                ) {
                    listOf("EN" to "English (35 WPM)", "HI" to "हिंदी (30 WPM)").forEach { (code, lbl) ->
                        FilterChip(
                            selected = lang == code,
                            onClick = { lang = code; resetTest() },
                            label = { Text(lbl) }
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                ) {
                    listOf(1, 2, 5, 10, 15).forEach { m ->
                        FilterChip(
                            selected = durationMin == m,
                            onClick = { resetTest(m) },
                            label = { Text("${m}m") }
                        )
                    }
                }
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StatMini("Time", "${remainingSec / 60}:${(remainingSec % 60).toString().padStart(2, '0')}")
                        StatMini("Gross WPM", "$grossWpm")
                        StatMini("Net WPM", "$netWpm")
                        StatMini("Accuracy", "$accuracy%")
                        StatMini("Error%", "$errorPct%")
                    }
                }
            }

            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            if (isHi) "दिया गया गद्यांश (${typedText.length} कुंजी दबाव / key depressions)"
                            else "Reference Passage (${typedText.length} key depressions)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            passage,
                            style = MaterialTheme.typography.bodyLarge.copy(fontFamily = if (lang == "EN") JetBrainsMonoFontFamily else MaterialTheme.typography.bodyLarge.fontFamily)
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = typedText,
                    onValueChange = {
                        if (!isFinished) {
                            if (!isRunning && it.isNotEmpty()) isRunning = true
                            typedText = it
                        }
                    },
                    label = { Text(if (isHi) "यहाँ टाइप करना शुरू करें..." else "Start typing here (timer auto-starts)...") },
                    minLines = 5,
                    enabled = !isFinished,
                    modifier = Modifier.fillMaxWidth().testTag("typing_input_box")
                )
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = { isRunning = false; isFinished = true },
                        enabled = typedText.isNotBlank() && !isFinished,
                        modifier = Modifier.weight(1f).testTag("typing_finish_btn")
                    ) { Text(if (isHi) "परिणाम देखें" else "Finish & Score") }
                    Button(
                        onClick = { resetTest() },
                        modifier = Modifier.weight(1f)
                    ) { Text(if (isHi) "फिर से शुरू" else "Restart") }
                }
            }

            if (isFinished) {
                item {
                    val passed = if (lang == "EN") netWpm >= 35 && errorPct <= 7 else netWpm >= 30 && errorPct <= 7
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (passed) accents.emeraldSoft else accents.roseSoft),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                if (passed) (if (isHi) "उत्तीर्ण! SSC/LDC मानक पूरा" else "QUALIFIED! Meets SSC/LDC Speed Standard")
                                else (if (isHi) "अधिक अभ्यास करें (लक्ष्य: ${if (lang == "EN") 35 else 30} WPM, ≤7% त्रुटि)" else "Keep Practicing (Target: ${if (lang == "EN") 35 else 30} WPM, ≤7% error)"),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text("Correct words: $correctWords · Wrong: $wrongWords · Key depressions: ${typedText.length}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatMini(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    }
}
