package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "flashcard_reviews")
data class FlashcardReviewEntity(
    @PrimaryKey val cardId: String,
    val deck: String,
    val reps: Int,
    val intervalDays: Int,
    val easeFactor: Double,
    val lapses: Int,
    val nextReviewMillis: Long,
    val lastReviewedMillis: Long
)

@Entity(tableName = "study_folder_items")
data class StudyFolderItemEntity(
    @PrimaryKey val id: String,
    val folderName: String,
    val itemKey: String,
    val itemTitle: String,
    val itemBadge: String,
    val createdAtMillis: Long
)

@Entity(tableName = "syllabus_items")
data class SyllabusItemEntity(
    @PrimaryKey val itemId: String,
    val examName: String,
    val moduleName: String,
    val title: String,
    val isCompleted: Boolean,
    val updatedAtMillis: Long
)

@Entity(tableName = "study_sessions")
data class StudySessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val subject: String,
    val durationMinutes: Int,
    val mode: String,
    val timestampMillis: Long
)

@Entity(tableName = "bookmarked_mcqs")
data class BookmarkedMcqEntity(
    @PrimaryKey val questionId: String,
    val paperTitle: String,
    val subject: String,
    val questionText: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val explanation: String,
    val savedAtMillis: Long
)
