package com.example.util

import androidx.compose.runtime.staticCompositionLocalOf

data class AppStrings(
    val isHindi: Boolean,
    val appTitle: String,
    val dailyBriefing: String,
    val readToday: String,
    val syncLabel: String,
    val timelineTitle: String,
    val studyVaultTitle: String,
    val filterByExam: String,
    val navHome: String,
    val navAffairs: String,
    val navStudy: String,
    val navTests: String,
    val affairsTitle: String,
    val dailyQuiz: String,
    val flashcards: String,
    val analytics: String,
    val mistakeBook: String,
    val listenBrief: String,
    val exportPdf: String,
    val customMock: String,
    val mockTests: String,
    val oldPapers: String,
    val streakLabel: String,
    val dailyGoal: String,
    val examCountdown: String,
    val daysLeft: String,
    val personalNote: String,
    val saveNote: String
)

private val EnglishStrings = AppStrings(
    isHindi = false,
    appTitle = "DailyPulse",
    dailyBriefing = "DAILY BRIEFING",
    readToday = "Read Today",
    syncLabel = "Sync",
    timelineTitle = "Current Affairs Timeline",
    studyVaultTitle = "Study Vault",
    filterByExam = "Filter by Exam",
    navHome = "Home",
    navAffairs = "Affairs",
    navStudy = "Study",
    navTests = "Tests",
    affairsTitle = "Current Affairs",
    dailyQuiz = "Daily CA Quiz",
    flashcards = "Flashcards",
    analytics = "Analytics",
    mistakeBook = "Mistakes",
    listenBrief = "Listen",
    exportPdf = "PDF",
    customMock = "Build Custom Mock",
    mockTests = "Mock Tests",
    oldPapers = "Old Papers",
    streakLabel = "Day Streak",
    dailyGoal = "Daily Goal",
    examCountdown = "Target Exam",
    daysLeft = "days left",
    personalNote = "Personal Note",
    saveNote = "Save Note"
)

private val HindiStrings = AppStrings(
    isHindi = true,
    appTitle = "DailyPulse · हिंदी",
    dailyBriefing = "दैनिक समसामयिकी",
    readToday = "आज पढ़ें",
    syncLabel = "सिंक",
    timelineTitle = "समसामयिकी समयरेखा",
    studyVaultTitle = "अध्ययन संग्रह",
    filterByExam = "परीक्षा चुनें",
    navHome = "होम",
    navAffairs = "करेंट",
    navStudy = "अध्ययन",
    navTests = "टेस्ट",
    affairsTitle = "करेंट अफेयर्स",
    dailyQuiz = "दैनिक क्विज़",
    flashcards = "फ्लैशकार्ड",
    analytics = "विश्लेषण",
    mistakeBook = "गलत प्रश्न",
    listenBrief = "सुनें",
    exportPdf = "PDF",
    customMock = "कस्टम मॉक बनाएँ",
    mockTests = "मॉक टेस्ट",
    oldPapers = "पुराने पेपर",
    streakLabel = "दिन स्ट्रीक",
    dailyGoal = "दैनिक लक्ष्य",
    examCountdown = "लक्ष्य परीक्षा",
    daysLeft = "दिन शेष",
    personalNote = "व्यक्तिगत नोट",
    saveNote = "सेव करें"
)

fun stringsForLanguage(code: String): AppStrings =
    if (code == "hi") HindiStrings else EnglishStrings

val LocalAppStrings = staticCompositionLocalOf { EnglishStrings }
