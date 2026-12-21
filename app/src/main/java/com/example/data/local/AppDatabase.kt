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
        BookmarkedMcqEntity::class,
        CustomCardEntity::class,
        QuestionTelemetryEntity::class,
        JobVacancyEntity::class,
        StudyLibraryEntity::class
    ],
    version = 7,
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
    abstract fun customCardDao(): CustomCardDao
    abstract fun questionTelemetryDao(): QuestionTelemetryDao
    abstract fun jobVacancyDao(): JobVacancyDao
    abstract fun studyLibraryDao(): StudyLibraryDao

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

        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `custom_cards` (
                        `id` TEXT NOT NULL,
                        `cardType` TEXT NOT NULL,
                        `deck` TEXT NOT NULL,
                        `frontOrQuestion` TEXT NOT NULL,
                        `backOrExplanation` TEXT NOT NULL,
                        `tip` TEXT NOT NULL,
                        `optionA` TEXT NOT NULL,
                        `optionB` TEXT NOT NULL,
                        `optionC` TEXT NOT NULL,
                        `optionD` TEXT NOT NULL,
                        `correctIndex` INTEGER NOT NULL,
                        `createdAtMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `question_telemetry` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `questionId` TEXT NOT NULL,
                        `subject` TEXT NOT NULL,
                        `isCorrect` INTEGER NOT NULL,
                        `timeSeconds` INTEGER NOT NULL,
                        `timestampMillis` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `job_vacancies` (
                        `id` TEXT NOT NULL,
                        `title` TEXT NOT NULL,
                        `organization` TEXT NOT NULL,
                        `category` TEXT NOT NULL,
                        `vacanciesCount` TEXT NOT NULL,
                        `formStartDate` TEXT NOT NULL,
                        `formLastDate` TEXT NOT NULL,
                        `examDate` TEXT NOT NULL,
                        `qualification` TEXT NOT NULL,
                        `ageLimit` TEXT NOT NULL,
                        `applicationFee` TEXT NOT NULL,
                        `salaryScale` TEXT NOT NULL,
                        `selectionProcess` TEXT NOT NULL,
                        `notificationUrl` TEXT NOT NULL,
                        `applyUrl` TEXT NOT NULL,
                        `resultUrl` TEXT NOT NULL,
                        `admitCardUrl` TEXT NOT NULL,
                        `status` TEXT NOT NULL,
                        `isBookmarked` INTEGER NOT NULL,
                        `updatedAtMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
            }
        }

        val MIGRATION_6_7 = object : Migration(6, 7) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `study_library_items` (
                        `id` TEXT NOT NULL,
                        `hubType` TEXT NOT NULL,
                        `boardOrUniv` TEXT NOT NULL,
                        `levelOrClass` TEXT NOT NULL,
                        `streamOrBranch` TEXT NOT NULL,
                        `subject` TEXT NOT NULL,
                        `titleEn` TEXT NOT NULL,
                        `titleHi` TEXT NOT NULL,
                        `bodyEn` TEXT NOT NULL,
                        `bodyHi` TEXT NOT NULL,
                        `metaTag` TEXT NOT NULL,
                        `officialUrl` TEXT NOT NULL,
                        `isBookmarked` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_study_library_items_hubType_boardOrUniv_levelOrClass` ON `study_library_items` (`hubType`, `boardOrUniv`, `levelOrClass`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_study_library_items_hubType_streamOrBranch` ON `study_library_items` (`hubType`, `streamOrBranch`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_study_library_items_hubType_isBookmarked` ON `study_library_items` (`hubType`, `isBookmarked`)")
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "daily_pulse_db"
                )
                    .addMigrations(MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6, MIGRATION_6_7)
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
