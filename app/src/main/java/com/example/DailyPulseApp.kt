package com.example

import android.app.Application
import com.example.data.local.AppDatabase
import com.example.data.local.PreferencesManager
import com.example.data.repository.StudyRepository
import com.example.notifications.NotificationHelper

class DailyPulseApp : Application() {
    lateinit var database: AppDatabase
        private set
    lateinit var preferencesManager: PreferencesManager
        private set
    lateinit var repository: StudyRepository
        private set

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.getInstance(this)
        preferencesManager = PreferencesManager(this)
        repository = StudyRepository(this, database, preferencesManager)
        NotificationHelper.createNotificationChannel(this)
    }
}
