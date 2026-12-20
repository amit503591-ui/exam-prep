package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        CurrentAffairEntity::class,
        StaticGkEntity::class,
        ScienceNoteEntity::class,
        MathFormulaEntity::class,
        StateExamNoteEntity::class,
        QuestionPaperEntity::class,
        PaperQuestionEntity::class,
        MistakeQuestionEntity::class,
        AttemptHistoryEntity::class,
        PersonalNoteEntity::class,
        FlashcardReviewEntity::class,
        StudyFolderItemEntity::class,
        SyllabusItemEntity::class,
        StudySessionEntity::class,
        BookmarkedMcqEntity::class
    ],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun currentAffairDao(): CurrentAffairDao
    abstract fun staticGkDao(): StaticGkDao
    abstract fun scienceNoteDao(): ScienceNoteDao
    abstract fun mathFormulaDao(): MathFormulaDao
    abstract fun stateExamNoteDao(): StateExamNoteDao
    abstract fun questionPaperDao(): QuestionPaperDao
    abstract fun mistakeDao(): MistakeDao
    abstract fun attemptHistoryDao(): AttemptHistoryDao
    abstract fun personalNoteDao(): PersonalNoteDao
    abstract fun flashcardReviewDao(): FlashcardReviewDao
    abstract fun studyFolderDao(): StudyFolderDao
    abstract fun syllabusDao(): SyllabusDao
    abstract fun studySessionDao(): StudySessionDao
    abstract fun bookmarkedMcqDao(): BookmarkedMcqDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `flashcard_reviews` (
                        `cardId` TEXT NOT NULL,
                        `deck` TEXT NOT NULL,
                        `reps` INTEGER NOT NULL,
                        `intervalDays` INTEGER NOT NULL,
                        `easeFactor` REAL NOT NULL,
                        `lapses` INTEGER NOT NULL,
                        `nextReviewMillis` INTEGER NOT NULL,
                        `lastReviewedMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`cardId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `study_folder_items` (
                        `id` TEXT NOT NULL,
                        `folderName` TEXT NOT NULL,
                        `itemKey` TEXT NOT NULL,
                        `itemTitle` TEXT NOT NULL,
                        `itemBadge` TEXT NOT NULL,
                        `createdAtMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `syllabus_items` (
                        `itemId` TEXT NOT NULL,
                        `examName` TEXT NOT NULL,
                        `moduleName` TEXT NOT NULL,
                        `title` TEXT NOT NULL,
                        `isCompleted` INTEGER NOT NULL,
                        `updatedAtMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`itemId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `study_sessions` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `subject` TEXT NOT NULL,
                        `durationMinutes` INTEGER NOT NULL,
                        `mode` TEXT NOT NULL,
                        `timestampMillis` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `bookmarked_mcqs` (
                        `questionId` TEXT NOT NULL,
                        `paperTitle` TEXT NOT NULL,
                        `subject` TEXT NOT NULL,
                        `questionText` TEXT NOT NULL,
                        `optionA` TEXT NOT NULL,
                        `optionB` TEXT NOT NULL,
                        `optionC` TEXT NOT NULL,
                        `optionD` TEXT NOT NULL,
                        `correctIndex` INTEGER NOT NULL,
                        `explanation` TEXT NOT NULL,
                        `savedAtMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`questionId`)
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "daily_pulse_db"
                )
                    .addMigrations(MIGRATION_3_4)
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
