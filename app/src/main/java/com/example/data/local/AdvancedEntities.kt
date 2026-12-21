package com.example.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "custom_cards")
data class CustomCardEntity(
    @PrimaryKey val id: String,
    val cardType: String, // "FLASHCARD" or "MCQ"
    val deck: String,
    val frontOrQuestion: String,
    val backOrExplanation: String,
    val tip: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val createdAtMillis: Long
)

@Entity(tableName = "question_telemetry")
data class QuestionTelemetryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val questionId: String,
    val subject: String,
    val isCorrect: Boolean,
    val timeSeconds: Int,
    val timestampMillis: Long
)

@Dao
interface CustomCardDao {
    @Query("SELECT * FROM custom_cards ORDER BY createdAtMillis DESC")
    fun observeAll(): Flow<List<CustomCardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(card: CustomCardEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(cards: List<CustomCardEntity>)

    @Query("DELETE FROM custom_cards WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface QuestionTelemetryDao {
    @Query("SELECT * FROM question_telemetry ORDER BY timestampMillis DESC LIMIT 500")
    fun observeRecent(): Flow<List<QuestionTelemetryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<QuestionTelemetryEntity>)

    @Query("DELETE FROM question_telemetry")
    suspend fun clearAll()
}
