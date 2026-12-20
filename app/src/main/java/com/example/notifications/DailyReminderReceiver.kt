package com.example.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.local.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class DailyReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val db = AppDatabase.getInstance(context)
                val items = db.currentAffairDao().observeAll().firstOrNull().orEmpty()
                val highlight = items.firstOrNull { !it.isRead } ?: items.firstOrNull()
                val title = "DailyPulse · Today's One-Liner"
                val body = highlight?.oneLiner
                    ?: "Open DailyPulse to revise today's current affairs, static GK, science notes & formulas."
                NotificationHelper.showDigestNotification(context, title, body)
            } finally {
                pendingResult.finish()
            }
        }
    }
}
