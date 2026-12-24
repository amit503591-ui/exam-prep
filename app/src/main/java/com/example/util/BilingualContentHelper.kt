package com.example.util

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.ui.unit.dp
import com.example.data.local.CurrentAffairEntity
import com.example.data.local.MathFormulaEntity
import com.example.data.local.ScienceNoteEntity
import com.example.data.local.StateExamNoteEntity
import com.example.data.local.StaticGkEntity
import com.example.data.local.StudyLibraryEntity
import com.example.ui.theme.LocalAccents

/** Display language preference for study content & Reading Mode. */
enum class ContentLangMode(val code: String, val shortLabel: String, val fullLabel: String) {
    EN("en", "EN", "English"),
    HI("hi", "हिं", "हिंदी"),
    BOTH("both", "EN+हिं", "Both (EN+HI)");

    companion object {
        fun fromCode(code: String): ContentLangMode =
            entries.firstOrNull { it.code == code } ?: BOTH
    }
}

/** Unified bilingual model consumed by Reading Mode and TTS read-aloud. */
data class ReadingItem(
    val id: String,
    val badge: String,
    val metaLine: String,
    val titleEn: String,
    val titleHi: String,
    val bodyEn: String,
    val bodyHi: String,
    val extraTipEn: String = "",
    val extraTipHi: String = "",
    val officialUrl: String = "",
    val isBookmarked: Boolean = false,
    val libraryEntity: StudyLibraryEntity? = null
)

object BilingualContentHelper {

    private val examTermPairs: List<Pair<String, String>> = listOf(
        "Current Affairs" to "समसामयिकी (करेंट अफेयर्स)",
        "National" to "राष्ट्रीय",
        "International" to "अंतर्राष्ट्रीय",
        "Economy" to "अर्थव्यवस्था",
        "Science & Tech" to "विज्ञान व प्रौद्योगिकी",
        "Defence" to "रक्षा",
        "Environment" to "पर्यावरण",
        "Awards" to "पुरस्कार",
        "Sports" to "खेल",
        "Polity" to "राजव्यवस्था",
        "Constitution" to "संविधान",
        "Parliament" to "संसद",
        "Supreme Court" to "सर्वोच्च न्यायालय",
        "Fundamental Rights" to "मौलिक अधिकार",
        "Directive Principles" to "नीति निदेशक तत्व",
        "President" to "राष्ट्रपति",
        "Prime Minister" to "प्रधानमंत्री",
        "Governor" to "राज्यपाल",
        "Amendment" to "संविधान संशोधन",
        "Schedule" to "अनुसूची",
        "Article" to "अनुच्छेद",
        "History" to "इतिहास",
        "Geography" to "भूगोल",
        "Physics" to "भौतिकी",
        "Chemistry" to "रसायन विज्ञान",
        "Biology" to "जीव विज्ञान",
        "Mathematics" to "गणित",
        "Maths" to "गणित",
        "Arithmetic" to "अंकगणित",
        "Algebra" to "बीजगणित",
        "Geometry" to "ज्यामिति",
        "Trigonometry" to "त्रिकोणमिति",
        "Mensuration" to "क्षेत्रमिति",
        "Probability" to "प्रायिकता",
        "Reasoning" to "रीज़निंग (तर्कशक्ति)",
        "Percentage" to "प्रतिशत",
        "Profit" to "लाभ",
        "Loss" to "हानि",
        "Discount" to "बट्टा (छूट)",
        "Simple Interest" to "साधारण ब्याज",
        "Compound Interest" to "चक्रवृद्धि ब्याज",
        "Average" to "औसत",
        "Ratio" to "अनुपात",
        "Speed" to "चाल",
        "Distance" to "दूरी",
        "Time" to "समय",
        "Velocity" to "वेग",
        "Acceleration" to "त्वरण",
        "Force" to "बल",
        "Momentum" to "संवेग",
        "Energy" to "ऊर्जा",
        "Power" to "शक्ति",
        "Pressure" to "दाब",
        "Frequency" to "आवृत्ति",
        "Wavelength" to "तरंगदैर्घ्य",
        "Voltage" to "विभवांतर",
        "Resistance" to "प्रतिरोध",
        "Current" to "विद्युत धारा",
        "Vitamin" to "विटामिन",
        "Cell" to "कोशिका",
        "Hormone" to "हार्मोन",
        "Enzyme" to "एंज़ाइम",
        "Inflation" to "मुद्रास्फीति (महंगाई)",
        "GDP" to "सकल घरेलू उत्पाद (GDP)",
        "Monetary Policy" to "मौद्रिक नीति",
        "Repo Rate" to "रेपो रेट",
        "Fiscal Policy" to "राजकोषीय नीति",
        "Budget" to "बजट",
        "Tax" to "कर",
        "Scheme" to "योजना",
        "Yojana" to "योजना",
        "Satellite" to "उपग्रह",
        "Mission" to "अभियान/मिशन",
        "Missile" to "मिसाइल",
        "Exercise" to "सैन्य अभ्यास",
        "Treaty" to "संधि",
        "Summit" to "शिखर सम्मेलन",
        "River" to "नदी",
        "Mountain" to "पर्वत",
        "Climate" to "जलवायु",
        "Biodiversity" to "जैव विविधता",
        "Wetland" to "आर्द्रभूमि",
        "National Park" to "राष्ट्रीय उद्यान",
        "Memory Tip" to "याद रखने की ट्रिक",
        "Shortcut" to "शॉर्टकट ट्रिक",
        "Formula" to "सूत्र",
        "Example" to "उदाहरण",
        "Exam" to "परीक्षा",
        "Operating System" to "ऑपरेटिंग सिस्टम",
        "Database" to "डेटाबेस",
        "Network" to "नेटवर्क",
        "Algorithm" to "एल्गोरिथ्म",
        "Normalization" to "नॉर्मलाइज़ेशन",
        "Pedagogy" to "शिक्षाशास्त्र"
    )

    private val termMap = examTermPairs.associate { it.first to it.second }

    /** Builds a clean Hindi-annotated study mirror for legacy English-only records. */
    fun buildHindiContextBlock(englishTitle: String, englishBody: String, category: String = ""): String {
        val catHi = translateCategoryHi(category)
        val combined = "$englishTitle $englishBody"
        val matchedGlossary = examTermPairs
            .filter { (en, _) -> en.length >= 4 && combined.contains(en, ignoreCase = true) }
            .distinctBy { it.first.lowercase() }
            .take(8)
        return buildString {
            if (catHi.isNotBlank()) {
                append("विषय: ").append(catHi).append("\n")
            }
            append("मुख्य बिंदु (English + हिंदी संदर्भ):\n")
            append(englishTitle).append("\n")
            if (matchedGlossary.isNotEmpty()) {
                append("\nप्रमुख शब्दावली (Hindi Key Terms):\n")
                matchedGlossary.forEach { (en, hi) ->
                    append("• ").append(en).append(" = ").append(hi).append("\n")
                }
            }
            append("\n").append(
                englishBody
                    .replace("Key Facts:", "मुख्य तथ्य:")
                    .replace("Formula:", "सूत्र:")
                    .replace("Shortcut:", "शॉर्टकट ट्रिक:")
                    .replace("Worked Example:", "हल उदाहरण:")
                    .replace("Memory Tip:", "याद रखने की ट्रिक:")
                    .replace("Exams:", "परीक्षाएँ:")
                    .replace("Source:", "स्रोत:")
            )
        }.trim()
    }

    fun translateCategoryHi(raw: String): String = when (raw.trim()) {
        "National" -> "राष्ट्रीय"
        "International" -> "अंतर्राष्ट्रीय"
        "Economy" -> "अर्थव्यवस्था"
        "Science & Tech" -> "विज्ञान व प्रौद्योगिकी"
        "Defence" -> "रक्षा"
        "Environment" -> "पर्यावरण"
        "Awards" -> "पुरस्कार"
        "Sports" -> "खेल"
        "Polity" -> "राजव्यवस्था"
        "History" -> "इतिहास"
        "Geography" -> "भूगोल"
        "Organisations" -> "संगठन"
        "Culture" -> "संस्कृति"
        "Physics" -> "भौतिकी"
        "Chemistry" -> "रसायन विज्ञान"
        "Biology" -> "जीव विज्ञान"
        "Arithmetic" -> "अंकगणित"
        "Algebra" -> "बीजगणित"
        "Geometry" -> "ज्यामिति"
        "Trigonometry" -> "त्रिकोणमिति"
        "Mensuration" -> "क्षेत्रमिति"
        "Probability" -> "प्रायिकता"
        "Maths" -> "गणित"
        "Reasoning" -> "रीज़निंग"
        "Computer & CS" -> "कंप्यूटर व CS"
        "Hindi Grammar" -> "हिंदी व्याकरण"
        "English Grammar" -> "अंग्रेज़ी व्याकरण"
        "Rajasthan GK" -> "राजस्थान GK"
        "Pedagogy" -> "शिक्षाशास्त्र"
        else -> termMap[raw.trim()] ?: raw
    }

    fun fromLibrary(item: StudyLibraryEntity): ReadingItem = ReadingItem(
        id = item.id,
        badge = item.boardOrUniv,
        metaLine = listOf(item.levelOrClass, item.streamOrBranch, item.subject)
            .filter { it.isNotBlank() && it != "All" }
            .joinToString(" · "),
        titleEn = item.titleEn,
        titleHi = item.titleHi.ifBlank { item.titleEn },
        bodyEn = item.bodyEn,
        bodyHi = item.bodyHi.ifBlank { item.bodyEn },
        extraTipEn = item.metaTag,
        extraTipHi = item.metaTag,
        officialUrl = item.officialUrl,
        isBookmarked = item.isBookmarked,
        libraryEntity = item
    )

    fun fromAffair(item: CurrentAffairEntity): ReadingItem = ReadingItem(
        id = "ca_${item.id}",
        badge = item.category,
        metaLine = "${item.dateIso} · ${item.source} · ${item.examTags.replace(",", " / ")}",
        titleEn = item.title,
        titleHi = "[${translateCategoryHi(item.category)}] ${item.title}",
        bodyEn = "${item.oneLiner}\n\n${item.detail}",
        bodyHi = buildHindiContextBlock(item.oneLiner, item.detail, item.category),
        extraTipEn = "Exams: ${item.examTags.replace(",", " · ")}",
        extraTipHi = "परीक्षाएँ: ${item.examTags.replace(",", " · ")}",
        officialUrl = item.sourceUrl,
        isBookmarked = item.isBookmarked
    )

    fun fromStaticGk(item: StaticGkEntity): ReadingItem = ReadingItem(
        id = "gk_${item.id}",
        badge = item.section,
        metaLine = "Static GA · ${item.examTags.replace(",", " / ")}",
        titleEn = item.title,
        titleHi = "[${translateCategoryHi(item.section)}] ${item.title}",
        bodyEn = "${item.keyFact}\n\n${item.bulletPoints}",
        bodyHi = buildHindiContextBlock(item.keyFact, item.bulletPoints, item.section),
        extraTipEn = "High-yield revision note for ${item.examTags}",
        extraTipHi = "प्रमुख परीक्षाओं के लिए महत्वपूर्ण रिवीज़न नोट: ${item.examTags}",
        isBookmarked = item.isBookmarked
    )

    fun fromStateNote(item: StateExamNoteEntity): ReadingItem = ReadingItem(
        id = "st_${item.id}",
        badge = item.stateName,
        metaLine = item.examBody,
        titleEn = item.title,
        titleHi = "[${item.stateName}] ${item.title}",
        bodyEn = "${item.quickFacts}\n\n${item.keyPoints}\n\nSchemes & Rivers:\n${item.schemesAndRivers}",
        bodyHi = buildHindiContextBlock(item.quickFacts, "${item.keyPoints}\n\nयोजनाएँ व नदियाँ:\n${item.schemesAndRivers}", item.stateName),
        isBookmarked = item.isBookmarked
    )

    fun fromScience(item: ScienceNoteEntity): ReadingItem = ReadingItem(
        id = "sci_${item.id}",
        badge = item.branch,
        metaLine = "Science · ${item.topic}",
        titleEn = item.title,
        titleHi = "[${translateCategoryHi(item.branch)}] ${item.title}",
        bodyEn = "${item.summary}\n\n${item.keyFacts}",
        bodyHi = buildHindiContextBlock(item.summary, item.keyFacts, item.branch),
        extraTipEn = "Memory Tip: ${item.memoryTip}",
        extraTipHi = "याद रखने की ट्रिक: ${item.memoryTip}",
        isBookmarked = item.isBookmarked
    )

    fun fromMath(item: MathFormulaEntity): ReadingItem = ReadingItem(
        id = "math_${item.id}",
        badge = item.topic,
        metaLine = "Maths Formula & Shortcut",
        titleEn = item.title,
        titleHi = "[${translateCategoryHi(item.topic)}] ${item.title}",
        bodyEn = "Formula: ${item.formula}\nNotation: ${item.variables}\n\nWorked Example:\n${item.exampleQuestion}\n${item.exampleSteps}",
        bodyHi = "सूत्र: ${item.formula}\nसंकेतन: ${item.variables}\n\nहल उदाहरण:\n${item.exampleQuestion}\n${item.exampleSteps}",
        extraTipEn = "Shortcut: ${item.shortcutTip}",
        extraTipHi = "शॉर्टकट ट्रिक: ${item.shortcutTip}",
        isBookmarked = item.isBookmarked
    )
}

/** Compact 3-way language display selector: EN | हिं | EN+हिं */
@Composable
fun ContentLangModeBar(
    selected: ContentLangMode,
    onSelect: (ContentLangMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val accents = LocalAccents.current
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContentLangMode.entries.forEach { mode ->
            val isSelected = mode == selected
            Surface(
                onClick = { onSelect(mode) },
                shape = RoundedCornerShape(8.dp),
                color = if (isSelected) accents.saffron else MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (isSelected) accents.saffron else accents.cardBorder.copy(alpha = 0.6f)
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .height(34.dp)
                    .testTag("lang_mode_${mode.code}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = mode.shortLabel,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
