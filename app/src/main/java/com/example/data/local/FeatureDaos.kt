package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FlashcardReviewDao {
    @Query("SELECT * FROM flashcard_reviews")
    fun observeAll(): Flow<List<FlashcardReviewEntity>>

    @Query("SELECT * FROM flashcard_reviews WHERE cardId = :cardId LIMIT 1")
    suspend fun getById(cardId: String): FlashcardReviewEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: FlashcardReviewEntity)
}

@Dao
interface StudyFolderDao {
    @Query("SELECT * FROM study_folder_items ORDER BY createdAtMillis DESC")
    fun observeAll(): Flow<List<StudyFolderItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: StudyFolderItemEntity)

    @Query("DELETE FROM study_folder_items WHERE folderName = :folderName AND itemKey = :itemKey")
    suspend fun deleteFromFolder(folderName: String, itemKey: String)

    @Query("DELETE FROM study_folder_items WHERE folderName = :folderName")
    suspend fun deleteFolder(folderName: String)
}

@Dao
interface SyllabusDao {
    @Query("SELECT * FROM syllabus_items ORDER BY examName ASC, moduleName ASC, itemId ASC")
    fun observeAll(): Flow<List<SyllabusItemEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(items: List<SyllabusItemEntity>)

    @Query("SELECT COUNT(*) FROM syllabus_items")
    suspend fun count(): Int

    @Query("UPDATE syllabus_items SET isCompleted = :completed, updatedAtMillis = :updatedAt WHERE itemId = :itemId")
    suspend fun setCompleted(itemId: String, completed: Boolean, updatedAt: Long)
}

@Dao
interface StudySessionDao {
    @Query("SELECT * FROM study_sessions ORDER BY timestampMillis DESC LIMIT 60")
    fun observeRecent(): Flow<List<StudySessionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: StudySessionEntity)
}

@Dao
interface BookmarkedMcqDao {
    @Query("SELECT * FROM bookmarked_mcqs ORDER BY savedAtMillis DESC")
    fun observeAll(): Flow<List<BookmarkedMcqEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: BookmarkedMcqEntity)

    @Query("DELETE FROM bookmarked_mcqs WHERE questionId = :questionId")
    suspend fun deleteById(questionId: String)
}
