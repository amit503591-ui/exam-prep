package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material3.Button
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.local.JobVacancyEntity
import com.example.notifications.DeadlineAlertReceiver
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeadlineCalendarScreen(
    vacancies: List<JobVacancyEntity>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current
    val context = LocalContext.current

    var scheduledIds by remember { mutableStateOf(setOf<String>()) }
    val notifPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted) {
            Toast.makeText(
                context,
                if (isHi) "अलर्ट के लिए सूचना अनुमति आवश्यक है।" else "Notification permission is required for deadline alerts.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    val bookmarked = remember(vacancies) { vacancies.filter { it.isBookmarked } }
    val activeUrgent = remember(vacancies) {
        vacancies.filter { it.status == "Closing Soon" || it.status == "Active" }.take(20)
    }
    val displayList = if (bookmarked.isNotEmpty()) bookmarked else activeUrgent

    fun scheduleFor(job: JobVacancyEntity, daysFromNow: Long, label: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            return
        }
        val baseId = (job.id.hashCode() and 0x0FFFFFFF)
        val trigger = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(daysFromNow)
        DeadlineAlertReceiver.scheduleAlert(
            context = context,
            notifId = baseId + daysFromNow.toInt(),
            triggerAtMillis = trigger,
            title = if (isHi) "परीक्षा समय-सीमा ($label)" else "Exam Deadline ($label)",
            body = "${job.title} — ${job.formLastDate} (${job.examDate})"
        )
        scheduledIds = scheduledIds + job.id
        Toast.makeText(
            context,
            if (isHi) "$label का रिमाइंडर सेट हुआ: ${job.title}" else "Alert set ($label): ${job.title}",
            Toast.LENGTH_SHORT
        ).show()
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "समय-सीमा कैलेंडर व अलर्ट" else "Deadline Calendar & Alerts") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("deadline_back_btn")) {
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
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            if (bookmarked.isNotEmpty())
                                (if (isHi) "आपकी सहेजी गई ${bookmarked.size} भर्तियाँ" else "Your ${bookmarked.size} Bookmarked Vacancies")
                            else
                                (if (isHi) "सक्रिय व शीघ्र बंद होने वाली भर्तियाँ" else "Active & Closing Soon Vacancies"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (isHi) "फॉर्म की अंतिम तिथि व परीक्षा से 7 दिन, 2 दिन या 1 दिन पहले स्थानीय अलर्ट सेट करें।"
                            else "Schedule local reminders for 7d, 2d, or 1d checkpoints on any exam.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            items(displayList, key = { it.id }) { job ->
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TagPill(job.status, if (job.status == "Closing Soon") accents.roseSoft else accents.saffronSoft, if (job.status == "Closing Soon") accents.rose else accents.saffronInk)
                            if (job.id in scheduledIds) {
                                TagPill(if (isHi) "अलर्ट सेट" else "Alert Set", accents.emeraldSoft, accents.emerald)
                            }
                        }
                        Text(job.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(
                            "${if (isHi) "अंतिम तिथि" else "Last Date"}: ${job.formLastDate} · ${if (isHi) "परीक्षा" else "Exam"}: ${job.examDate}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            OutlinedButton(
                                onClick = { scheduleFor(job, 1, "1d") },
                                modifier = Modifier.weight(1f).testTag("alert_1d_${job.id}")
                            ) { Text("1d") }
                            OutlinedButton(
                                onClick = { scheduleFor(job, 2, "2d") },
                                modifier = Modifier.weight(1f).testTag("alert_2d_${job.id}")
                            ) { Text("2d") }
                            Button(
                                onClick = { scheduleFor(job, 7, "7d") },
                                modifier = Modifier.weight(1.2f).testTag("alert_7d_${job.id}")
                            ) {
                                Icon(Icons.Rounded.NotificationsActive, contentDescription = null)
                                Spacer(Modifier.height(0.dp))
                                Text(" 7d")
                            }
                        }
                    }
                }
            }
        }
    }
}
