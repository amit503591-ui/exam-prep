package com.example.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "current_affairs")
data class CurrentAffairEntity(
    @PrimaryKey val id: String,
    val title: String,
    val oneLiner: String,
    val detail: String,
    val dateIso: String,       // YYYY-MM-DD
    val weekKey: String,       // e.g. "2026-W51"
    val weekLabel: String,     // e.g. "Week 51 · Dec 14–20, 2026"
    val monthKey: String,      // e.g. "2026-12"
    val monthLabel: String,    // e.g. "December 2026"
    val year: Int,
    val category: String,      // National, International, Economy, Science & Tech, Sports, Awards, Defence, Environment
    val examTags: String,      // comma-separated e.g. "UPSC,SSC,Banking"
    val source: String,
    val sourceUrl: String = "",
    val isBookmarked: Boolean = false,
    val isRead: Boolean = false,
    val isFromLiveFeed: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "static_gk")
data class StaticGkEntity(
    @PrimaryKey val id: String,
    val section: String,       // Polity, History, Geography, Economy, Culture, Organisations, Books, Days
    val title: String,
    val keyFact: String,
    val bulletPoints: String,  // newline-separated
    val examTags: String,
    val isBookmarked: Boolean = false
)

@Entity(tableName = "science_notes")
data class ScienceNoteEntity(
    @PrimaryKey val id: String,
    val branch: String,        // Physics, Chemistry, Biology
    val topic: String,
    val title: String,
    val summary: String,
    val keyFacts: String,      // newline-separated
    val memoryTip: String,
    val isBookmarked: Boolean = false
)

@Entity(tableName = "math_formulas")
data class MathFormulaEntity(
    @PrimaryKey val id: String,
    val topic: String,         // Arithmetic, Algebra, Geometry, Trigonometry, Mensuration, Probability
    val title: String,
    val formula: String,
    val variables: String,
    val exampleQuestion: String,
    val exampleSteps: String,  // newline-separated
    val shortcutTip: String,
    val isBookmarked: Boolean = false
)

@Entity(tableName = "state_exam_notes")
data class StateExamNoteEntity(
    @PrimaryKey val id: String,
    val stateName: String,     // Uttar Pradesh, Bihar, Rajasthan, Madhya Pradesh, Maharashtra, West Bengal, Tamil Nadu, Karnataka, Gujarat, Haryana & Punjab
    val examBody: String,      // UPPSC / UPSSSC, BPSC, RPSC, MPPSC, MPSC, etc.
    val title: String,
    val quickFacts: String,    // Capital · Formation · Districts / Symbols
    val keyPoints: String,     // newline-separated high-yield points
    val schemesAndRivers: String,
    val isBookmarked: Boolean = false
)

@Entity(tableName = "question_papers")
data class QuestionPaperEntity(
    @PrimaryKey val id: String,
    val exam: String,          // UPSC, SSC, Banking, Railways, Defence, State PSC
    val title: String,
    val year: Int,
    val durationMinutes: Int,
    val totalMarks: Int,
    val questionCount: Int,
    val isDownloaded: Boolean = true,
    val bestScore: Int? = null,
    val bestScoreFormatted: String? = null,
    val attempts: Int = 0,
    val lastAttemptMillis: Long = 0L,
    val isMockTest: Boolean = false,
    val marksPerCorrect: Double = 2.0,
    val negativeMark: Double = 0.0,
    val patternSummary: String = "Standard Objective Pattern",
    val sectionsSummary: String = "General Awareness",
    val stateName: String = ""
)

@Entity(
    tableName = "paper_questions",
    foreignKeys = [
        ForeignKey(
            entity = QuestionPaperEntity::class,
            parentColumns = ["id"],
            childColumns = ["paperId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("paperId")]
)
data class PaperQuestionEntity(
    @PrimaryKey val id: String,
    val paperId: String,
    val questionNumber: Int,
    val subject: String,
    val questionText: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,     // 0=A, 1=B, 2=C, 3=D
    val explanation: String
)

@Entity(tableName = "mistake_questions")
data class MistakeQuestionEntity(
    @PrimaryKey val id: String,
    val sourceTitle: String,
    val subject: String,
    val questionText: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val lastWrongIndex: Int,
    val explanation: String,
    val wrongCount: Int = 1,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "attempt_history")
data class AttemptHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val paperId: String,
    val paperTitle: String,
    val exam: String,
    val isMockTest: Boolean,
    val correctCount: Int,
    val wrongCount: Int,
    val totalQuestions: Int,
    val finalScore: Double,
    val maxMarks: Double,
    val accuracyPercent: Int,
    val timestampMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "personal_notes")
data class PersonalNoteEntity(
    @PrimaryKey val itemKey: String, // e.g., "ca_<id>", "gk_<id>", "sci_<id>", "math_<id>", "st_<id>"
    val itemTitle: String,
    val noteText: String,
    val updatedAtMillis: Long = System.currentTimeMillis()
)
