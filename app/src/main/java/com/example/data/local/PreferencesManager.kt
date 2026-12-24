package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

private val Context.dailyPulsePrefs: DataStore<Preferences> by preferencesDataStore(name = "daily_pulse_prefs")

data class UserPreferences(
    val reminderEnabled: Boolean = true,
    val reminderHour: Int = 7,
    val reminderMinute: Int = 30,
    val themeMode: String = "light", // light, dark, system
    val languageCode: String = "en",  // en, hi
    val primaryExam: String = "All",
    val lastSyncMillis: Long = 0L,
    val lastSyncSummary: String = "Offline bank ready",
    val streakDays: Int = 1,
    val lastActiveDateIso: String = "",
    val todayReadCount: Int = 0,
    val dailyReadGoal: Int = 8,
    val targetExamName: String = "UPSC Prelims",
    val targetExamDateIso: String = "2027-05-23",
    val fontScale: String = "normal",       // small, normal, large
    val readingComfort: String = "default", // default, sepia
    val updateRepoSlug: String = "amit503591-ui/exam-prep", // GitHub Releases updater default
    val autoCheckUpdates: Boolean = true,
    val lastUpdateCheckMillis: Long = 0L,
    val adsEnabled: Boolean = true,
    val contentLangMode: String = "both" // en, hi, both
)

class PreferencesManager(private val context: Context) {
    private object Keys {
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val LANGUAGE_CODE = stringPreferencesKey("language_code")
        val PRIMARY_EXAM = stringPreferencesKey("primary_exam")
        val LAST_SYNC_MILLIS = longPreferencesKey("last_sync_millis")
        val LAST_SYNC_SUMMARY = stringPreferencesKey("last_sync_summary")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LAST_ACTIVE_DATE = stringPreferencesKey("last_active_date_iso")
        val TODAY_READ_COUNT = intPreferencesKey("today_read_count")
        val DAILY_READ_GOAL = intPreferencesKey("daily_read_goal")
        val TARGET_EXAM_NAME = stringPreferencesKey("target_exam_name")
        val TARGET_EXAM_DATE = stringPreferencesKey("target_exam_date_iso")
        val FONT_SCALE = stringPreferencesKey("font_scale")
        val READING_COMFORT = stringPreferencesKey("reading_comfort")
        val UPDATE_REPO_SLUG = stringPreferencesKey("update_repo_slug")
        val AUTO_CHECK_UPDATES = booleanPreferencesKey("auto_check_updates")
        val LAST_UPDATE_CHECK_MILLIS = longPreferencesKey("last_update_check_millis")
        val ADS_ENABLED = booleanPreferencesKey("ads_enabled")
        val CONTENT_LANG_MODE = stringPreferencesKey("content_lang_mode")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dailyPulsePrefs.data.map { prefs ->
        val today = todayIso()
        val lastActive = prefs[Keys.LAST_ACTIVE_DATE].orEmpty()
        val readToday = if (lastActive == today) (prefs[Keys.TODAY_READ_COUNT] ?: 0) else 0
        UserPreferences(
            reminderEnabled = prefs[Keys.REMINDER_ENABLED] ?: true,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 7,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 30,
            themeMode = prefs[Keys.THEME_MODE] ?: "light",
            languageCode = prefs[Keys.LANGUAGE_CODE] ?: "en",
            primaryExam = prefs[Keys.PRIMARY_EXAM] ?: "All",
            lastSyncMillis = prefs[Keys.LAST_SYNC_MILLIS] ?: 0L,
            lastSyncSummary = prefs[Keys.LAST_SYNC_SUMMARY] ?: "Offline bank ready",
            streakDays = prefs[Keys.STREAK_DAYS] ?: 1,
            lastActiveDateIso = lastActive,
            todayReadCount = readToday,
            dailyReadGoal = prefs[Keys.DAILY_READ_GOAL] ?: 8,
            targetExamName = prefs[Keys.TARGET_EXAM_NAME] ?: "UPSC Prelims",
            targetExamDateIso = prefs[Keys.TARGET_EXAM_DATE] ?: "2027-05-23",
            fontScale = prefs[Keys.FONT_SCALE] ?: "normal",
            readingComfort = prefs[Keys.READING_COMFORT] ?: "default",
            updateRepoSlug = prefs[Keys.UPDATE_REPO_SLUG]?.takeIf { it.isNotBlank() } ?: "amit503591-ui/exam-prep",
            autoCheckUpdates = prefs[Keys.AUTO_CHECK_UPDATES] ?: true,
            lastUpdateCheckMillis = prefs[Keys.LAST_UPDATE_CHECK_MILLIS] ?: 0L,
            adsEnabled = prefs[Keys.ADS_ENABLED] ?: true,
            contentLangMode = prefs[Keys.CONTENT_LANG_MODE] ?: "both"
        )
    }

    suspend fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        context.dailyPulsePrefs.edit { prefs ->
            prefs[Keys.REMINDER_ENABLED] = enabled
            prefs[Keys.REMINDER_HOUR] = hour
            prefs[Keys.REMINDER_MINUTE] = minute
        }
    }

    suspend fun setThemeMode(mode: String) {
        context.dailyPulsePrefs.edit { it[Keys.THEME_MODE] = mode }
    }

    suspend fun setLanguageCode(code: String) {
        context.dailyPulsePrefs.edit { it[Keys.LANGUAGE_CODE] = code }
    }

    suspend fun setPrimaryExam(exam: String) {
        context.dailyPulsePrefs.edit { it[Keys.PRIMARY_EXAM] = exam }
    }

    suspend fun setDailyGoal(goal: Int) {
        context.dailyPulsePrefs.edit { it[Keys.DAILY_READ_GOAL] = goal.coerceIn(3, 30) }
    }

    suspend fun setTargetExam(name: String, dateIso: String) {
        context.dailyPulsePrefs.edit { prefs ->
            prefs[Keys.TARGET_EXAM_NAME] = name
            prefs[Keys.TARGET_EXAM_DATE] = dateIso
        }
    }

    suspend fun setFontScale(scale: String) {
        context.dailyPulsePrefs.edit { it[Keys.FONT_SCALE] = scale }
    }

    suspend fun setReadingComfort(comfort: String) {
        context.dailyPulsePrefs.edit { it[Keys.READING_COMFORT] = comfort }
    }

    suspend fun setUpdateSettings(repoSlug: String, autoCheck: Boolean) {
        context.dailyPulsePrefs.edit { prefs ->
            prefs[Keys.UPDATE_REPO_SLUG] = repoSlug.trim()
            prefs[Keys.AUTO_CHECK_UPDATES] = autoCheck
        }
    }

    suspend fun recordUpdateCheck(timestampMillis: Long) {
        context.dailyPulsePrefs.edit { it[Keys.LAST_UPDATE_CHECK_MILLIS] = timestampMillis }
    }

    suspend fun setAdsEnabled(enabled: Boolean) {
        context.dailyPulsePrefs.edit { it[Keys.ADS_ENABLED] = enabled }
    }

    suspend fun setContentLangMode(mode: String) {
        context.dailyPulsePrefs.edit { it[Keys.CONTENT_LANG_MODE] = mode }
    }

    suspend fun recordDailyStudyActivity(incrementRead: Boolean = true) {
        val today = todayIso()
        val yesterday = yesterdayIso()
        context.dailyPulsePrefs.edit { prefs ->
            val lastActive = prefs[Keys.LAST_ACTIVE_DATE].orEmpty()
            val curStreak = prefs[Keys.STREAK_DAYS] ?: 0
            val newStreak = when {
                lastActive == today -> curStreak.coerceAtLeast(1)
                lastActive == yesterday -> curStreak + 1
                else -> 1
            }
            val curTodayRead = if (lastActive == today) (prefs[Keys.TODAY_READ_COUNT] ?: 0) else 0
            prefs[Keys.LAST_ACTIVE_DATE] = today
            prefs[Keys.STREAK_DAYS] = newStreak
            if (incrementRead) {
                prefs[Keys.TODAY_READ_COUNT] = curTodayRead + 1
            }
        }
    }

    suspend fun recordSync(timestamp: Long, summary: String) {
        context.dailyPulsePrefs.edit { prefs ->
            prefs[Keys.LAST_SYNC_MILLIS] = timestamp
            prefs[Keys.LAST_SYNC_SUMMARY] = summary
        }
    }

    private fun todayIso(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun yesterdayIso(): String {
        val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }
}
