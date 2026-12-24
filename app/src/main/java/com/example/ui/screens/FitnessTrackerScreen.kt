package com.example.ui.screens

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings

private data class PetStandard(
    val exam: String,
    val runMale: String,
    val runFemale: String,
    val heightMale: String,
    val chestMale: String
)

private val petStandards = listOf(
    PetStandard("SSC GD Constable", "5 km in 24 min", "1.6 km in 8.5 min", "170 cm (ST 162.5)", "80–85 cm"),
    PetStandard("SSC CPO (SI)", "1.6 km in 6.5 min + 100m/16s", "800m in 4 min + 100m/18s", "170 cm", "80–85 cm"),
    PetStandard("Delhi Police Constable", "1.6 km in 6 min + Long Jump 14ft", "1.6 km in 8 min + LJ 10ft", "170 cm", "81–85 cm"),
    PetStandard("UP Police Constable / SI", "4.8 km in 25–28 min", "2.4 km in 14–16 min", "168 cm", "79–84 cm"),
    PetStandard("Rajasthan Police", "5 km in 25 min", "5 km in 35 min", "168 cm", "81–86 cm"),
    PetStandard("Agniveer Army GD", "1.6 km in 5m30s (Group-I)", "N/A (WMP separate)", "170 cm (region-wise)", "77–82 cm")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitnessTrackerScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("pet_fitness_prefs", Context.MODE_PRIVATE) }

    var distanceKm by remember { mutableStateOf(prefs.getString("last_km", "5.0") ?: "5.0") }
    var timeMin by remember { mutableStateOf(prefs.getString("last_min", "24.5") ?: "24.5") }
    var pushups by remember { mutableStateOf(prefs.getString("last_pushups", "30") ?: "30") }
    var savedCount by remember { mutableStateOf(prefs.getInt("log_count", 0)) }
    var logs by remember {
        mutableStateOf(
            prefs.getString("logs_csv", "")?.split("|")?.filter { it.isNotBlank() }.orEmpty()
        )
    }

    val km = distanceKm.toDoubleOrNull()?.coerceAtLeast(0.1) ?: 1.0
    val mins = timeMin.toDoubleOrNull()?.coerceAtLeast(0.1) ?: 1.0
    val pace = mins / km
    val gdReady = km >= 5.0 && mins <= 24.0

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "PET/PST फ़िटनेस ट्रैकर" else "PET/PST Fitness Tracker") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("fitness_back_btn")) {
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
                            if (isHi) "आज की दौड़ व अभ्यास लॉग करें" else "Log Today's Run & Workout",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = distanceKm,
                                onValueChange = { distanceKm = it },
                                label = { Text("km") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = timeMin,
                                onValueChange = { timeMin = it },
                                label = { Text("min") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = pushups,
                                onValueChange = { pushups = it },
                                label = { Text("Pushups") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            TagPill("Pace: ${"%.2f".format(pace)} min/km", accents.saffronSoft, accents.saffronInk)
                            TagPill(
                                if (gdReady) "SSC GD Ready!" else "Keep Building",
                                if (gdReady) accents.emeraldSoft else MaterialTheme.colorScheme.secondaryContainer,
                                if (gdReady) accents.emerald else MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        Button(
                            onClick = {
                                val entry = "${distanceKm}km in ${timeMin}m · ${"%.2f".format(pace)}/km · $pushups pushups"
                                val next = (listOf(entry) + logs).take(12)
                                logs = next
                                savedCount += 1
                                prefs.edit()
                                    .putString("last_km", distanceKm)
                                    .putString("last_min", timeMin)
                                    .putString("last_pushups", pushups)
                                    .putInt("log_count", savedCount)
                                    .putString("logs_csv", next.joinToString("|"))
                                    .apply()
                            },
                            modifier = Modifier.fillMaxWidth().testTag("fitness_log_btn")
                        ) {
                            Text(if (isHi) "वर्कआउट सेव करें ($savedCount कुल)" else "Save Workout Log ($savedCount total)")
                        }
                    }
                }
            }

            if (logs.isNotEmpty()) {
                item {
                    EditorialCard {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(if (isHi) "हालिया लॉग" else "Recent Logs", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            logs.forEach { line ->
                                Text("• $line", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    if (isHi) "प्रमुख परीक्षा शारीरिक मानक (PET/PST)" else "Official PET / PST Standards",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            items(petStandards, key = { it.exam }) { std ->
                EditorialCard {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(std.exam, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Male Run: ${std.runMale}", style = MaterialTheme.typography.bodySmall)
                        Text("Female Run: ${std.runFemale}", style = MaterialTheme.typography.bodySmall)
                        Text("Height: ${std.heightMale} · Chest: ${std.chestMale}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
