package com.example.ui.screens

import android.Manifest
import android.os.Build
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.CreateNewFolder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.notifications.NotificationHelper
import com.example.ui.components.EditorialCard
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.TagPill
import com.example.ui.state.MainUiState
import com.example.ui.theme.LocalAccents
import com.example.util.AppUpdateManager
import com.example.util.ContentLangMode
import com.example.util.ContentLangModeBar
import com.example.util.LocalAppStrings
import com.example.util.translateLabel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private data class SavedItem(
    val id: String,
    val badge: String,
    val title: String,
    val subtitle: String,
    val onRemove: () -> Unit
)

@Composable
fun BookmarksAndSettingsScreen(
    state: MainUiState,
    onBack: () -> Unit,
    onUpdateReminder: (Boolean, Int, Int) -> Unit,
    onSendTestNotification: () -> Unit,
    onSelectTheme: (String) -> Unit,
    onSelectLanguage: (String) -> Unit,
    onSelectFontScale: (String) -> Unit,
    onSelectReadingComfort: (String) -> Unit,
    onUpdateDailyGoal: (Int) -> Unit,
    onEditTargetExam: () -> Unit,
    onExportWeeklyPdf: () -> Unit,
    onExportMonthlyPdf: () -> Unit,
    onExportBackup: (android.net.Uri) -> Unit,
    onImportBackup: (android.net.Uri) -> Unit,
    onSyncNow: () -> Unit,
    onAssignToFolder: (folderName: String, itemKey: String, itemTitle: String, itemBadge: String) -> Unit,
    onRemoveFromFolder: (folderName: String, itemKey: String) -> Unit,
    onPracticeBookmarkedMcqs: () -> Unit,
    onRemoveBookmarkedMcq: (String) -> Unit,
    onRemoveAffairBookmark: (String) -> Unit,
    onRemoveGkBookmark: (String) -> Unit,
    onRemoveStateExamBookmark: (String) -> Unit,
    onRemoveScienceBookmark: (String) -> Unit,
    onRemoveMathBookmark: (String) -> Unit,
    onRemoveJobBookmark: (String) -> Unit,
    onSaveUpdateSettings: (repoSlug: String, autoCheck: Boolean) -> Unit,
    onCheckForUpdate: (repoSlug: String) -> Unit,
    onDownloadAndInstallUpdate: () -> Unit,
    onInstallDownloadedApk: () -> Unit,
    onToggleAds: (Boolean) -> Unit,
    onSelectContentLangMode: (ContentLangMode) -> Unit = {},
    onRunDuplicateAudit: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    var repoSlugInput by remember(state.preferences.updateRepoSlug) {
        mutableStateOf(state.preferences.updateRepoSlug)
    }
    var hasNotifPerm by remember {
        mutableStateOf(NotificationHelper.hasNotificationPermission(context))
    }
    var selectedFolderFilter by remember { mutableStateOf("All") }
    var showNewFolderDialog by remember { mutableStateOf(false) }
    var newFolderName by remember { mutableStateOf("") }
    var assigningItem by remember { mutableStateOf<SavedItem?>(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasNotifPerm = granted
        if (granted) {
            onUpdateReminder(true, state.preferences.reminderHour, state.preferences.reminderMinute)
        }
    }

    val backupExportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri -> if (uri != null) onExportBackup(uri) }

    val backupImportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri -> if (uri != null) onImportBackup(uri) }

    val savedItems = remember(
        state.currentAffairs,
        state.staticGk,
        state.stateExamNotes,
        state.scienceNotes,
        state.mathFormulas,
        state.jobVacancies
    ) {
        buildList {
            state.currentAffairs.filter { it.isBookmarked }.forEach {
                add(SavedItem("ca_${it.id}", it.category, it.oneLiner, "${it.dateIso} · ${strings.affairsTitle}") {
                    onRemoveAffairBookmark(it.id)
                })
            }
            state.staticGk.filter { it.isBookmarked }.forEach {
                add(SavedItem("gk_${it.id}", it.section, it.title, it.keyFact) {
                    onRemoveGkBookmark(it.id)
                })
            }
            state.stateExamNotes.filter { it.isBookmarked }.forEach {
                add(SavedItem("st_${it.id}", it.stateName, it.title, it.examBody) {
                    onRemoveStateExamBookmark(it.id)
                })
            }
            state.scienceNotes.filter { it.isBookmarked }.forEach {
                add(SavedItem("sci_${it.id}", it.branch, it.title, it.memoryTip) {
                    onRemoveScienceBookmark(it.id)
                })
            }
            state.mathFormulas.filter { it.isBookmarked }.forEach {
                add(SavedItem("math_${it.id}", it.topic, it.title, it.formula) {
                    onRemoveMathBookmark(it.id)
                })
            }
            state.jobVacancies.filter { it.isBookmarked }.forEach {
                add(SavedItem("job_${it.id}", it.category, it.title, "${it.organization} · ${it.formLastDate}") {
                    onRemoveJobBookmark(it.id)
                })
            }
        }
    }

    val presets = listOf(6 to 30, 7 to 30, 9 to 0, 20 to 30)

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("settings_back_button")) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = strings.back
                )
            }
            Text(
                text = strings.bookmarksAndSettings,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Daily Push Notification Card
            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.NotificationsActive,
                                    contentDescription = null,
                                    tint = accents.saffron
                                )
                                Column {
                                    Text(
                                        text = strings.dailyReminderTitle,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    val timeStr = String.format(
                                        Locale.US,
                                        "%02d:%02d",
                                        state.preferences.reminderHour,
                                        state.preferences.reminderMinute
                                    )
                                    Text(
                                        text = if (state.preferences.reminderEnabled) "Scheduled daily at $timeStr" else "Paused",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = state.preferences.reminderEnabled,
                                onCheckedChange = { enable ->
                                    if (enable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasNotifPerm) {
                                        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        onUpdateReminder(
                                            enable,
                                            state.preferences.reminderHour,
                                            state.preferences.reminderMinute
                                        )
                                    }
                                },
                                modifier = Modifier.testTag("reminder_switch")
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            presets.forEach { (h, m) ->
                                val label = String.format(Locale.US, "%02d:%02d", h, m)
                                val selected = state.preferences.reminderHour == h && state.preferences.reminderMinute == m
                                FilterChip(
                                    selected = selected,
                                    onClick = { onUpdateReminder(true, h, m) },
                                    label = { Text(label, style = MaterialTheme.typography.labelMedium) }
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasNotifPerm) {
                                        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        onSendTestNotification()
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = accents.saffron,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("send_test_notification_button")
                            ) {
                                Text(strings.sendPreviewNotif)
                            }
                        }
                    }
                }
            }

            // Theme, Language & Study Goals Card
            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Palette, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(strings.appearanceTitle, style = MaterialTheme.typography.titleMedium)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("system" to strings.themeSystem, "light" to strings.themeLight, "dark" to strings.themeDark).forEach { (key, label) ->
                                FilterChip(
                                    selected = state.preferences.themeMode == key,
                                    onClick = { onSelectTheme(key) },
                                    label = { Text(label) }
                                )
                            }
                        }
                        Text(strings.languageTitle, style = MaterialTheme.typography.labelLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("en" to strings.langEnglish, "hi" to strings.langHindi).forEach { (code, label) ->
                                FilterChip(
                                    selected = state.preferences.languageCode == code,
                                    onClick = { onSelectLanguage(code) },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag("settings_lang_$code")
                                )
                            }
                        }
                        Text(strings.contentLangTitle, style = MaterialTheme.typography.labelLarge)
                        ContentLangModeBar(
                            selected = ContentLangMode.fromCode(state.preferences.contentLangMode),
                            onSelect = onSelectContentLangMode
                        )
                        Text(strings.fontSizeLabel, style = MaterialTheme.typography.labelLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("small" to "A− ${strings.fontSmall}", "normal" to "A ${strings.fontNormal}", "large" to "A+ ${strings.fontLarge}").forEach { (scale, label) ->
                                FilterChip(
                                    selected = state.preferences.fontScale == scale,
                                    onClick = { onSelectFontScale(scale) },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag("font_scale_$scale")
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("default" to strings.defaultComfort, "sepia" to strings.sepiaComfort).forEach { (comfort, label) ->
                                FilterChip(
                                    selected = state.preferences.readingComfort == comfort,
                                    onClick = { onSelectReadingComfort(comfort) },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag("comfort_$comfort")
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${strings.dailyGoal}: ${state.preferences.dailyReadGoal}", style = MaterialTheme.typography.bodyMedium)
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                OutlinedButton(onClick = { onUpdateDailyGoal(state.preferences.dailyReadGoal - 1) }) { Text("−") }
                                OutlinedButton(onClick = { onUpdateDailyGoal(state.preferences.dailyReadGoal + 1) }) { Text("+") }
                            }
                        }
                        OutlinedButton(
                            onClick = onEditTargetExam,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text("${strings.examCountdown}: ${state.preferences.targetExamName} (${state.preferences.targetExamDateIso})")
                        }
                    }
                }
            }

            // Ads & Distraction-Free Mode Toggle Card
            item(key = "ads_toggle_card") {
                EditorialCard {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = strings.adsSectionTitle,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = if (state.preferences.adsEnabled) strings.adsEnabledNote else strings.adsDisabledNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (state.preferences.adsEnabled) {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                } else {
                                    accents.tealInk
                                }
                            )
                        }
                        Switch(
                            checked = state.preferences.adsEnabled,
                            onCheckedChange = onToggleAds,
                            modifier = Modifier.testTag("ads_enabled_switch")
                        )
                    }
                }
            }

            // App Auto/Manual Update Card (GitHub Releases APK over-install)
            item(key = "app_updates_card") {
                val upd = state.updateState
                val lastCheckText = remember(state.preferences.lastUpdateCheckMillis) {
                    if (state.preferences.lastUpdateCheckMillis <= 0L) "" else {
                        SimpleDateFormat("d MMM, HH:mm", Locale.US).format(Date(state.preferences.lastUpdateCheckMillis))
                    }
                }
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.SystemUpdate, contentDescription = strings.appUpdatesTitle, tint = accents.saffron)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(strings.appUpdatesTitle, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = "${strings.currentVersionLabel}: v${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})" +
                                        if (lastCheckText.isNotEmpty()) " · ${strings.lastCheckedLabel}: $lastCheckText" else "",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        OutlinedTextField(
                            value = repoSlugInput,
                            onValueChange = { repoSlugInput = it },
                            label = { Text(strings.githubRepoLabel) },
                            placeholder = { Text(strings.githubRepoHint) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("update_repo_input"),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = strings.autoCheckUpdatesLabel,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.weight(1f)
                            )
                            Switch(
                                checked = state.preferences.autoCheckUpdates,
                                onCheckedChange = { enabled ->
                                    onSaveUpdateSettings(repoSlugInput.trim(), enabled)
                                },
                                modifier = Modifier.testTag("auto_update_switch")
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    onSaveUpdateSettings(repoSlugInput.trim(), state.preferences.autoCheckUpdates)
                                    onCheckForUpdate(repoSlugInput.trim())
                                },
                                enabled = !upd.isChecking && !upd.isDownloading,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f).height(48.dp).testTag("check_updates_button")
                            ) {
                                if (upd.isChecking) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                    Spacer(Modifier.width(8.dp))
                                    Text(strings.checkingUpdates)
                                } else {
                                    Text(strings.checkForUpdates)
                                }
                            }
                        }

                        upd.statusMessage?.let { msg ->
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (upd.releaseInfo?.isUpdateAvailable == true) accents.teal else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        if (upd.isDownloading) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "${strings.downloadingApk}: ${upd.downloadProgressPct}%",
                                    style = MaterialTheme.typography.labelMedium
                                )
                                LinearProgressIndicator(
                                    progress = { upd.downloadProgressPct / 100f },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }

                        val rel = upd.releaseInfo
                        if (rel != null && rel.isUpdateAvailable) {
                            Text(
                                text = "${strings.updateAvailableTitle}: ${rel.tagName}\n${strings.releaseNotesLabel}: ${rel.releaseNotes.take(240)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (upd.downloadedApkFile != null && upd.downloadedApkFile.exists()) {
                                Button(
                                    onClick = {
                                        if (!AppUpdateManager.canRequestPackageInstalls(context)) {
                                            AppUpdateManager.openInstallPermissionSettings(context)
                                        } else {
                                            onInstallDownloadedApk()
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = accents.teal, contentColor = Color.White),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("install_apk_button")
                                ) {
                                    Text(
                                        if (AppUpdateManager.canRequestPackageInstalls(context)) {
                                            strings.installUpdateNow
                                        } else {
                                            strings.allowInstallPermission
                                        }
                                    )
                                }
                            } else if (rel.apkDownloadUrl.isNotBlank() && !upd.isDownloading) {
                                Button(
                                    onClick = onDownloadAndInstallUpdate,
                                    colors = ButtonDefaults.buttonColors(containerColor = accents.saffron, contentColor = Color.White),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("download_update_button")
                                ) {
                                    Text(strings.downloadAndInstall)
                                }
                            }
                        }

                        Text(
                            text = strings.updateSideloadNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Content Sources (27+ RSS/Atom Feeds + Deduplication)
            item(key = "content_sources_card") {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${strings.sourcesTitle} (${state.feedSourceNames.size})",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = strings.sourcesActiveNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${strings.lastSyncedLabel}: ${state.preferences.lastSyncSummary}",
                            style = MaterialTheme.typography.labelSmall,
                            color = accents.tealInk
                        )
                        if (state.feedSourceNames.isNotEmpty()) {
                            Text(
                                text = state.feedSourceNames.joinToString(" · "),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // PDF Digest Export Card
            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(strings.backupRestoreTitle, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = if (strings.isHindi) {
                                "प्रिंट या शेयर करने के लिए साफ़ ऑफ़लाइन PDF डाइजेस्ट तैयार करें।"
                            } else {
                                "Generate a clean, printable offline PDF compilation to revise or share."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = onExportWeeklyPdf,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f).height(48.dp)
                            ) { Text(strings.exportWeeklyPdf) }
                            OutlinedButton(
                                onClick = onExportMonthlyPdf,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f).height(48.dp)
                            ) { Text(strings.exportMonthlyPdf) }
                        }
                    }
                }
            }

            // Local Backup & Restore (SAF JSON)
            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(strings.backupRestoreTitle, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = if (strings.isHindi) {
                                "बुकमार्क, नोट्स, SM-2 प्रगति, कस्टम डेक, गलत प्रश्न और सिलेबस को सुरक्षित निर्यात/रीस्टोर करें। कोई स्टोरेज अनुमति आवश्यक नहीं।"
                            } else {
                                "Safely export or restore bookmarks, notes, SM-2 progress, custom decks, mistakes, syllabus & telemetry. Zero storage permission required."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { backupExportLauncher.launch("dailypulse_backup.json") },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f).height(48.dp).testTag("export_backup_button")
                            ) { Text(strings.exportBackupJson) }
                            OutlinedButton(
                                onClick = { backupImportLauncher.launch(arrayOf("application/json", "text/*")) },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f).height(48.dp).testTag("import_backup_button")
                            ) { Text(strings.importBackupJson) }
                        }
                    }
                }
            }

            // Offline Storage Summary
            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Storage,
                                contentDescription = null,
                                tint = accents.teal
                            )
                            Text("${strings.offlineVaultBadge} (${state.totalVaultItems}+)", style = MaterialTheme.typography.titleMedium)
                        }
                        Text(
                            text = "${state.currentAffairs.size} ${strings.navAffairs} · ${state.staticGk.size} ${strings.studyStaticGa} · " +
                                "${state.stateExamNotes.size} ${strings.studyState} · ${state.scienceNotes.size} ${strings.studyScience} · " +
                                "${state.mathFormulas.size} ${strings.studyMaths} · ${state.jobVacancies.size} ${strings.govtJobs} · " +
                                "${state.mockTestsCount} ${strings.mockTests} · ${state.oldPapersCount} ${strings.oldPapers}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = onSyncNow,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f).height(48.dp)
                            ) {
                                Text(if (state.isSyncing) "${strings.syncLabel}…" else strings.syncOfflineData, maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = onRunDuplicateAudit,
                                enabled = !state.isAuditingDuplicates,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f).height(48.dp).testTag("settings_audit_duplicates_btn")
                            ) {
                                Text(
                                    if (state.isAuditingDuplicates) strings.auditingDuplicatesLabel else strings.auditDuplicatesLabel,
                                    maxLines = 1
                                )
                            }
                        }
                        if (state.duplicateAuditSummary != null) {
                            Text(
                                text = state.duplicateAuditSummary,
                                style = MaterialTheme.typography.labelSmall,
                                color = accents.tealInk
                            )
                        }
                    }
                }
            }

            // Saved Bookmarks & Custom Folders
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    EditorialSectionHeader(
                        title = strings.bookmarksTab,
                        subtitle = "${savedItems.size} ${strings.itemsLabel} · ${state.bookmarkedMcqs.size} MCQs",
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = { showNewFolderDialog = true },
                        modifier = Modifier.testTag("create_folder_button")
                    ) {
                        Icon(Icons.Rounded.CreateNewFolder, contentDescription = strings.foldersTab, tint = accents.saffron)
                    }
                }
            }

            item {
                val folderChoices = listOf("All") + state.customFolders
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(folderChoices) { folder ->
                        val count = if (folder == "All") {
                            savedItems.size
                        } else {
                            state.folderItems.count { it.folderName == folder && !it.itemKey.startsWith("__meta__::") }
                        }
                        FilterChip(
                            selected = selectedFolderFilter == folder,
                            onClick = { selectedFolderFilter = folder },
                            label = { Text("${strings.translateLabel(folder)} ($count)") }
                        )
                    }
                }
            }

            if (state.bookmarkedMcqs.isNotEmpty()) {
                item {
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
                                Text("Bookmarked MCQs (${state.bookmarkedMcqs.size})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Button(
                                    onClick = onPracticeBookmarkedMcqs,
                                    colors = ButtonDefaults.buttonColors(containerColor = accents.teal, contentColor = Color.White),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.height(40.dp).testTag("practice_saved_mcqs_button")
                                ) {
                                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Practice", style = MaterialTheme.typography.labelMedium)
                                }
                            }
                            state.bookmarkedMcqs.values.take(5).forEach { mcq ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "[${mcq.subject}] ${mcq.questionText}",
                                        style = MaterialTheme.typography.bodySmall,
                                        maxLines = 2,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(onClick = { onRemoveBookmarkedMcq(mcq.questionId) }) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove MCQ", modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            val folderKeys = if (selectedFolderFilter == "All") null else {
                state.folderItems.filter { it.folderName == selectedFolderFilter }.map { it.itemKey }.toSet()
            }
            val displayedSaved = if (folderKeys == null) savedItems else savedItems.filter { it.id in folderKeys }

            if (displayedSaved.isEmpty()) {
                item {
                    EmptyStateCard(
                        icon = Icons.Outlined.BookmarkBorder,
                        title = if (selectedFolderFilter == "All") "No bookmarks saved yet" else "Folder '$selectedFolderFilter' is empty",
                        message = if (selectedFolderFilter == "All") {
                            "Tap the bookmark icon on any one-liner, GK card, science note, or maths formula to pin it here."
                        } else {
                            "Tap the folder icon on any saved bookmark below to add it into '$selectedFolderFilter'."
                        }
                    )
                }
            } else {
                items(displayedSaved, key = { it.id }) { item ->
                    val assignedFolders = state.folderItems.filter { it.itemKey == item.id }.map { it.folderName }
                    EditorialCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    TagPill(
                                        text = item.badge,
                                        containerColor = accents.saffronSoft,
                                        contentColor = accents.saffronInk
                                    )
                                    assignedFolders.take(2).forEach { fn ->
                                        TagPill(
                                            text = fn,
                                            containerColor = accents.tealSoft,
                                            contentColor = accents.tealInk
                                        )
                                    }
                                }
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = item.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2
                                )
                            }
                            Column {
                                IconButton(onClick = { assigningItem = item }) {
                                    Icon(
                                        imageVector = Icons.Rounded.Folder,
                                        contentDescription = "Assign to folder",
                                        tint = accents.teal
                                    )
                                }
                                IconButton(onClick = item.onRemove) {
                                    Icon(
                                        imageVector = Icons.Rounded.DeleteOutline,
                                        contentDescription = "Remove bookmark",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Google Play Compliance: Non-Affiliation Disclaimer & Privacy Card
            item {
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = "Disclaimer and privacy",
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text("Disclaimer & Privacy Policy", style = MaterialTheme.typography.titleMedium)
                        }
                        Text(
                            text = "Non-Affiliation Notice: DailyPulse is an independent educational study app. It is NOT affiliated with, endorsed by, authorized by, or representing any government entity, including UPSC, SSC, RPSC, UPPSC, BPSC, MPPSC, MPSC, or any other State PSC/exam board.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Sources: Live news headlines are fetched over HTTPS from ${state.feedSourceNames.size} public RSS/Atom feeds (The Hindu, Indian Express, PIB, BBC, NASA, UN, Amar Ujala, BBC Hindi & more). Static GK, science, maths, and syllabus checklists are curated for self-study reference.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Privacy & Data Safety: No account and no personal profile tracking. Your bookmarks, folders, notes, mistakes, syllabus progress, and focus logs stay strictly on your device. Optional labeled 320×50 banner ads can be disabled anytime above.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }

    if (showNewFolderDialog) {
        AlertDialog(
            onDismissRequest = { showNewFolderDialog = false },
            title = { Text("Create Study Folder") },
            text = {
                OutlinedTextField(
                    value = newFolderName,
                    onValueChange = { newFolderName = it },
                    label = { Text("Folder name (e.g. RPSC Revision)") },
                    singleLine = true
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val trimmed = newFolderName.trim()
                        if (trimmed.isNotEmpty()) {
                            onAssignToFolder(trimmed, "__meta__::$trimmed", trimmed, "Folder")
                            selectedFolderFilter = trimmed
                            newFolderName = ""
                        }
                        showNewFolderDialog = false
                    }
                ) { Text("Create") }
            },
            dismissButton = {
                TextButton(onClick = { showNewFolderDialog = false }) { Text("Cancel") }
            }
        )
    }

    assigningItem?.let { target ->
        AlertDialog(
            onDismissRequest = { assigningItem = null },
            title = { Text("Organize in Folder") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(target.title, style = MaterialTheme.typography.bodySmall, maxLines = 2)
                    state.customFolders.forEach { folder ->
                        val inside = state.folderItems.any { it.folderName == folder && it.itemKey == target.id }
                        FilterChip(
                            selected = inside,
                            onClick = {
                                if (inside) {
                                    onRemoveFromFolder(folder, target.id)
                                } else {
                                    onAssignToFolder(folder, target.id, target.title, target.badge)
                                }
                            },
                            label = { Text(if (inside) "✓ $folder" else "+ $folder") }
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { assigningItem = null }) { Text("Done") }
            }
        )
    }
}
