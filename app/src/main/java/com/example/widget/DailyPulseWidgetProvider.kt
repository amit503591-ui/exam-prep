package com.example.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.example.MainActivity
import com.example.R
import com.example.data.local.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class DailyPulseWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val db = AppDatabase.getInstance(context)
                val affair = db.currentAffairDao().observeAll().firstOrNull()?.firstOrNull()
                val formula = db.mathFormulaDao().observeAll().firstOrNull()?.firstOrNull()

                val intent = Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    putExtra("open_tab", "affairs")
                }
                val pendingIntent = PendingIntent.getActivity(
                    context,
                    4001,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                val prefs = com.example.data.local.PreferencesManager(context)
                val userPrefs = prefs.preferencesFlow.firstOrNull()
                val streak = userPrefs?.streakDays ?: 0
                val targetName = userPrefs?.targetExamName ?: "Exam"
                appWidgetIds.forEach { widgetId ->
                    val views = RemoteViews(context.packageName, R.layout.widget_daily_pulse).apply {
                        setTextViewText(R.id.widget_date, "${affair?.dateIso ?: "Offline"} · 🔥$streak · $targetName")
                        setTextViewText(
                            R.id.widget_one_liner,
                            affair?.oneLiner ?: "Open Daily Exam Prep to load today's exam digest."
                        )
                        setTextViewText(
                            R.id.widget_formula,
                            "Formula: ${(formula?.formula ?: "A = P(1 + R/100)ⁿ").replace("\n", " · ")}"
                        )
                        setOnClickPendingIntent(R.id.widget_root, pendingIntent)
                    }
                    appWidgetManager.updateAppWidget(widgetId, views)
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
