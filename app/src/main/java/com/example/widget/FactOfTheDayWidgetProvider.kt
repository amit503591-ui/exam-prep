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
import java.util.Calendar

class FactOfTheDayWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val db = AppDatabase.getInstance(context)
                val gkList = db.staticGkDao().observeAll().firstOrNull().orEmpty()
                val daySeed = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
                val fact = if (gkList.isNotEmpty()) gkList[daySeed % gkList.size] else null

                val intent = Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    putExtra("open_tab", "daily_quiz")
                }
                val pendingIntent = PendingIntent.getActivity(
                    context,
                    4002,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                val quotes = db.studyLibraryDao().getAllQuotes()
                val quote = if (quotes.isNotEmpty()) quotes[daySeed % quotes.size] else null
                appWidgetIds.forEach { widgetId ->
                    val views = RemoteViews(context.packageName, R.layout.widget_fact_of_day).apply {
                        setTextViewText(R.id.fact_widget_section, fact?.section ?: "Daily Exam Prep")
                        setTextViewText(
                            R.id.fact_widget_title,
                            fact?.title ?: quote?.subject ?: "Daily Exam Prep Fact"
                        )
                        setTextViewText(
                            R.id.fact_widget_body,
                            fact?.keyFact ?: quote?.bodyEn ?: "Tap to launch your quick Daily Quiz offline."
                        )
                        setOnClickPendingIntent(R.id.fact_widget_root, pendingIntent)
                    }
                    appWidgetManager.updateAppWidget(widgetId, views)
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
