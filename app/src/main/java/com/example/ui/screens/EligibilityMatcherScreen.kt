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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.VerifiedUser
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.JobVacancyEntity
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.EducationJobMatcher
import com.example.util.EducationOption
import com.example.util.LocalAppStrings

private data class EligibilityMatch(
    val job: JobVacancyEntity,
    val yearsLeft: Int,
    val effectiveMaxAge: Int,
    val minAge: Int,
    val qualFit: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EligibilityMatcherScreen(
    vacancies: List<JobVacancyEntity>,
    onOpenJobs: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current

    var ageText by remember { mutableStateOf("24") }
    var category by remember { mutableStateOf("Gen") }
    var qualification by remember { mutableStateOf(EducationOption.GRADUATE) }
    var homeState by remember { mutableStateOf("All India") }

    val age = ageText.toIntOrNull()?.coerceIn(15, 65) ?: 24
    val relaxation = when (category) {
        "OBC" -> 3
        "SC/ST" -> 5
        "PwBD" -> 10
        "EWS" -> 0
        else -> 0
    }

    val matches = remember(vacancies, age, relaxation, qualification, homeState) {
        vacancies.mapNotNull { job ->
            val (minA, maxA) = parseAgeRange(job.ageLimit)
            val isStateBoost = (job.category.contains("Rajasthan") && homeState == "Rajasthan") ||
                (job.title.contains("UP ") && homeState == "UP") ||
                (job.title.contains("Bihar") && homeState == "Bihar")
            val stateBonus = if (isStateBoost && relaxation > 0) 2 else 0
            val effMax = maxA + relaxation + stateBonus
            val ageOk = age >= minA && age <= effMax
            val qualOk = EducationJobMatcher.matches(job, qualification)
            if (ageOk && qualOk) {
                EligibilityMatch(
                    job = job,
                    yearsLeft = (effMax - age).coerceAtLeast(0),
                    effectiveMaxAge = effMax,
                    minAge = minA,
                    qualFit = job.qualification
                )
            } else null
        }.sortedByDescending { it.yearsLeft }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "स्मार्ट पात्रता मैचर" else "Smart Eligibility Matcher") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("eligibility_back_btn")) {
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
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            if (isHi) "अपनी प्रोफ़ाइल भरें" else "Enter Your Candidate Profile",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = ageText,
                            onValueChange = { if (it.length <= 2 && it.all(Char::isDigit)) ageText = it },
                            label = { Text(if (isHi) "वर्तमान आयु (वर्ष)" else "Current Age (years)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("eligibility_age_input")
                        )
                        Text(if (isHi) "श्रेणी (आयु छूट)" else "Category (Age Relaxation)", style = MaterialTheme.typography.labelLarge)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                        ) {
                            listOf("Gen", "EWS", "OBC", "SC/ST", "PwBD").forEach { cat ->
                                FilterChip(
                                    selected = category == cat,
                                    onClick = { category = cat },
                                    label = { Text(cat) }
                                )
                            }
                        }
                        Text(if (isHi) "योग्यता" else "Highest Qualification", style = MaterialTheme.typography.labelLarge)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                        ) {
                            EducationOption.entries.filter { it != EducationOption.ALL }.forEach { q ->
                                FilterChip(
                                    selected = qualification == q,
                                    onClick = { qualification = q },
                                    label = { Text(q.label(isHi)) }
                                )
                            }
                        }
                        Text(if (isHi) "राज्य" else "Domicile State", style = MaterialTheme.typography.labelLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            listOf("All India", "Rajasthan", "UP", "Bihar").forEach { st ->
                                FilterChip(
                                    selected = homeState == st,
                                    onClick = { homeState = st },
                                    label = { Text(st) }
                                )
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = accents.emeraldSoft),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Rounded.VerifiedUser, contentDescription = null, tint = accents.emerald)
                        Column {
                            Text(
                                if (isHi) "${matches.size} परीक्षाएँ आपके लिए पात्र हैं" else "${matches.size} Exams Match Your Profile",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (isHi) "आयु छूट लागू: +$relaxation वर्ष ($category)" else "Age relaxation applied: +$relaxation yrs ($category)",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            items(matches, key = { it.job.id }) { m ->
                EditorialCard(onClick = onOpenJobs) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TagPill(m.job.category, MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
                            TagPill(
                                if (m.yearsLeft >= 40) (if (isHi) "कोई आयु सीमा नहीं" else "No Max Age")
                                else (if (isHi) "${m.yearsLeft} वर्ष शेष" else "${m.yearsLeft} yrs left"),
                                accents.emeraldSoft,
                                accents.emerald
                            )
                        }
                        Text(m.job.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(
                            "${m.job.organization} · ${if (isHi) "योग्यता" else "Qual"}: ${m.qualFit}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = accents.emerald)
                            Text(
                                if (isHi) "पात्र आयु: ${m.minAge}–${m.effectiveMaxAge} वर्ष · वेतन: ${m.job.salaryScale}"
                                else "Eligible age: ${m.minAge}–${m.effectiveMaxAge} yrs · Pay: ${m.job.salaryScale}",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

private fun parseAgeRange(raw: String): Pair<Int, Int> {
    if (raw.contains("No Upper", ignoreCase = true) || raw.contains("As per", ignoreCase = true)) {
        return 18 to 65
    }
    val nums = Regex("""\d{2}""").findAll(raw).mapNotNull { it.value.toIntOrNull() }.toList()
    return when {
        nums.size >= 2 -> nums.first().coerceIn(16, 40) to nums.last().coerceIn(21, 60)
        nums.size == 1 -> 18 to nums.first().coerceIn(21, 60)
        else -> 18 to 35
    }
}
