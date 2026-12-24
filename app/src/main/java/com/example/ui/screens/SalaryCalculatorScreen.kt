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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.EditorialCard
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.pow
import kotlin.math.roundToInt

private data class PayLevelInfo(val level: String, val baseBasic: Int, val examplePosts: String)

private val payLevels = listOf(
    PayLevelInfo("L-1", 18000, "SSC MTS, Railway Group-D"),
    PayLevelInfo("L-2", 19900, "SSC CHSL LDC, RRB ALP/Clerk"),
    PayLevelInfo("L-3", 21700, "SSC GD, Delhi/UP Constable, RPF"),
    PayLevelInfo("L-4", 25500, "Tax Assistant, PA/SA, Steno Gr-D"),
    PayLevelInfo("L-5", 29200, "Auditor, Accountant, EPFO SSA"),
    PayLevelInfo("L-6", 35400, "SSC CPO SI, RRB JE, UP/RPF SI"),
    PayLevelInfo("L-7", 44900, "Inspector (IT/Excise), ASO, AIIMS NORCET"),
    PayLevelInfo("L-8", 47600, "AAO (CAG), EPFO EO/AO, RPSC CI"),
    PayLevelInfo("L-10", 56100, "UPSC IAS/IPS, CDS, CAPF AC, RAS/PCS"),
    PayLevelInfo("L-11", 67700, "Senior Scale / Dy. Director"),
    PayLevelInfo("L-12", 78800, "Under Secretary / Major"),
    PayLevelInfo("L-13", 123100, "Director / Col."),
    PayLevelInfo("L-14", 144200, "Joint Secretary"),
    PayLevelInfo("L-18", 250000, "Cabinet Secretary")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalaryCalculatorScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current
    val inr = remember { NumberFormat.getCurrencyInstance(Locale("en", "IN")).apply { maximumFractionDigits = 0 } }

    var selectedLevelIdx by remember { mutableIntStateOf(6) } // Default Level 7
    var incrementYears by remember { mutableFloatStateOf(0f) }
    var cityTier by remember { mutableStateOf("X") } // X (30%), Y (20%), Z (10%)
    var daPercent by remember { mutableFloatStateOf(55f) }

    val levelInfo = payLevels[selectedLevelIdx]
    val basic = (levelInfo.baseBasic * 1.03.pow(incrementYears.toDouble()) / 100.0).roundToInt() * 100
    val da = (basic * daPercent / 100.0).roundToInt()
    val hraPct = when (cityTier) {
        "X" -> 30
        "Y" -> 20
        else -> 10
    }
    val hra = (basic * hraPct / 100.0).roundToInt()
    val taBase = when {
        selectedLevelIdx <= 0 -> if (cityTier == "X") 1350 else 900
        selectedLevelIdx <= 6 -> if (cityTier == "X") 3600 else 1800
        else -> if (cityTier == "X") 7200 else 3600
    }
    val ta = (taBase * (1.0 + daPercent / 100.0)).roundToInt()
    val gross = basic + da + hra + ta

    val nps = ((basic + da) * 0.10).roundToInt()
    val cghs = when {
        selectedLevelIdx <= 3 -> 250
        selectedLevelIdx <= 6 -> 450
        else -> 650
    }
    val profTax = 200
    val annualTaxable = (gross * 12 - 75_000).coerceAtLeast(0)
    val estMonthlyTax = if (annualTaxable > 1_200_000) ((annualTaxable - 1_200_000) * 0.15 / 12.0).roundToInt() else 0
    val totalDeductions = nps + cghs + profTax + estMonthlyTax
    val netInHand = gross - totalDeductions

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "इन-हैंड वेतन कैलकुलेटर" else "In-Hand Salary Calculator") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("salary_back_btn")) {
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
                Card(
                    colors = CardDefaults.cardColors(containerColor = accents.emeraldSoft),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            if (isHi) "अनुमानित मासिक इन-हैंड वेतन" else "Estimated Monthly In-Hand Salary",
                            style = MaterialTheme.typography.labelLarge
                        )
                        Text(
                            inr.format(netInHand),
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = accents.emerald
                        )
                        Text(
                            "${levelInfo.level} · ${levelInfo.examplePosts}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(if (isHi) "वेतन स्तर (7th CPC)" else "Pay Level (7th CPC)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(payLevels.indices.toList()) { idx ->
                                FilterChip(
                                    selected = selectedLevelIdx == idx,
                                    onClick = { selectedLevelIdx = idx },
                                    label = { Text(payLevels[idx].level) }
                                )
                            }
                        }

                        Text(if (isHi) "शहर श्रेणी (HRA%)" else "City Tier (HRA%)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("X" to "X (30%)", "Y" to "Y (20%)", "Z" to "Z (10%)").forEach { (code, lbl) ->
                                FilterChip(
                                    selected = cityTier == code,
                                    onClick = { cityTier = code },
                                    label = { Text(lbl) }
                                )
                            }
                        }

                        Text("${if (isHi) "महंगाई भत्ता (DA)" else "DA Rate"}: ${daPercent.roundToInt()}%", style = MaterialTheme.typography.labelLarge)
                        Slider(value = daPercent, onValueChange = { daPercent = it }, valueRange = 46f..70f)

                        Text("${if (isHi) "वार्षिक वेतन वृद्धि (इंक्रीमेंट)" else "Years of Increment"}: ${incrementYears.roundToInt()} yrs", style = MaterialTheme.typography.labelLarge)
                        Slider(value = incrementYears, onValueChange = { incrementYears = it }, valueRange = 0f..15f)
                    }
                }
            }

            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(if (isHi) "वेतन विवरण (मासिक)" else "Salary Breakdown (Monthly)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        SalaryRow(if (isHi) "मूल वेतन (Basic Pay)" else "Basic Pay", inr.format(basic))
                        SalaryRow("DA (${daPercent.roundToInt()}%)", inr.format(da))
                        SalaryRow("HRA ($hraPct%)", inr.format(hra))
                        SalaryRow(if (isHi) "यातायात भत्ता (TA + DA)" else "Transport Allowance (TA+DA)", inr.format(ta))
                        HorizontalDivider()
                        SalaryRow(if (isHi) "कुल सकल वेतन (Gross)" else "Gross Monthly Pay", inr.format(gross), bold = true)
                        Spacer(Modifier.height(4.dp))
                        SalaryRow("NPS (10% Basic+DA)", "−${inr.format(nps)}")
                        SalaryRow("CGHS / Medical", "−${inr.format(cghs)}")
                        SalaryRow("Prof. Tax", "−${inr.format(profTax)}")
                        SalaryRow(if (isHi) "अनुमानित आयकर (New Regime)" else "Est. Income Tax", "−${inr.format(estMonthlyTax)}")
                        HorizontalDivider()
                        SalaryRow(if (isHi) "नेट इन-हैंड वेतन" else "Net In-Hand Pay", inr.format(netInHand), bold = true)
                    }
                }
            }

            item {
                Text(
                    if (isHi) "नोट: यह 7वें वेतन आयोग पर आधारित अनुमानित गणना है; राज्य व विभाग अनुसार भत्ते अलग हो सकते हैं।"
                    else "Note: Indicative 7th CPC calculation; state allowances and tax rebates may vary.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun SalaryRow(label: String, amount: String, bold: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            amount,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Medium
        )
    }
}
