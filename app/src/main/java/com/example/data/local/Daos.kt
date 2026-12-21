package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CurrentAffairDao {
    @Query("SELECT * FROM current_affairs ORDER BY dateIso DESC, isFromLiveFeed DESC, createdAtMillis DESC")
    fun observeAll(): Flow<List<CurrentAffairEntity>>

    @Query("SELECT COUNT(*) FROM current_affairs")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(items: List<CurrentAffairEntity>): List<Long>

    @Query("UPDATE current_affairs SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: String, bookmarked: Boolean)

    @Query("UPDATE current_affairs SET isRead = :read WHERE id = :id")
    suspend fun setRead(id: String, read: Boolean)

    @Query("SELECT title FROM current_affairs")
    suspend fun getAllTitles(): List<String>

    @Query("DELETE FROM current_affairs WHERE isFromLiveFeed = 1 AND isBookmarked = 0 AND dateIso < :olderThanIso")
    suspend fun pruneOldLiveItems(olderThanIso: String)
}

@Dao
interface StaticGkDao {
    @Query("SELECT * FROM static_gk ORDER BY section ASC, id ASC")
    fun observeAll(): Flow<List<StaticGkEntity>>

    @Query("SELECT COUNT(*) FROM static_gk")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(items: List<StaticGkEntity>)

    @Query("UPDATE static_gk SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: String, bookmarked: Boolean)
}

@Dao
interface ScienceNoteDao {
    @Query("SELECT * FROM science_notes ORDER BY branch ASC, id ASC")
    fun observeAll(): Flow<List<ScienceNoteEntity>>

    @Query("SELECT COUNT(*) FROM science_notes")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(items: List<ScienceNoteEntity>)

    @Query("UPDATE science_notes SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: String, bookmarked: Boolean)
}

@Dao
interface MathFormulaDao {
    @Query("SELECT * FROM math_formulas ORDER BY topic ASC, id ASC")
    fun observeAll(): Flow<List<MathFormulaEntity>>

    @Query("SELECT COUNT(*) FROM math_formulas")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(items: List<MathFormulaEntity>)

    @Query("UPDATE math_formulas SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: String, bookmarked: Boolean)
}

@Dao
interface StateExamNoteDao {
    @Query("SELECT * FROM state_exam_notes ORDER BY stateName ASC, id ASC")
    fun observeAll(): Flow<List<StateExamNoteEntity>>

    @Query("SELECT COUNT(*) FROM state_exam_notes")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(items: List<StateExamNoteEntity>)

    @Query("UPDATE state_exam_notes SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: String, bookmarked: Boolean)
}

@Dao
interface QuestionPaperDao {
    @Query("SELECT * FROM question_papers ORDER BY isMockTest DESC, year DESC, exam ASC")
    fun observeAllPapers(): Flow<List<QuestionPaperEntity>>

    @Query("SELECT * FROM paper_questions WHERE paperId = :paperId ORDER BY questionNumber ASC")
    fun observeQuestionsForPaper(paperId: String): Flow<List<PaperQuestionEntity>>

    @Query("SELECT * FROM paper_questions WHERE paperId = :paperId ORDER BY questionNumber ASC")
    suspend fun getQuestionsForPaper(paperId: String): List<PaperQuestionEntity>

    @Query("SELECT * FROM paper_questions")
    suspend fun getAllQuestions(): List<PaperQuestionEntity>

    @Query("SELECT COUNT(*) FROM question_papers")
    suspend fun count(): Int

    @Query("SELECT COUNT(*) FROM question_papers WHERE isMockTest = 1")
    suspend fun mockTestCount(): Int

    @Query("SELECT COUNT(*) FROM paper_questions")
    suspend fun questionCount(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPapersIgnore(papers: List<QuestionPaperEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertQuestionsIgnore(questions: List<PaperQuestionEntity>)

    @Query("UPDATE question_papers SET isDownloaded = :downloaded WHERE id = :paperId")
    suspend fun setDownloaded(paperId: String, downloaded: Boolean)

    @Query(
        "UPDATE question_papers SET attempts = attempts + 1, " +
            "bestScore = CASE WHEN bestScore IS NULL OR :scoreInt > bestScore THEN :scoreInt ELSE bestScore END, " +
            "bestScoreFormatted = CASE WHEN bestScore IS NULL OR :scoreInt > bestScore THEN :scoreFormatted ELSE bestScoreFormatted END, " +
            "lastAttemptMillis = :timestamp WHERE id = :paperId"
    )
    suspend fun recordAttempt(paperId: String, scoreInt: Int, scoreFormatted: String, timestamp: Long)
}

@Dao
interface MistakeDao {
    @Query("SELECT * FROM mistake_questions ORDER BY updatedAtMillis DESC")
    fun observeAll(): Flow<List<MistakeQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: MistakeQuestionEntity)

    @Query("SELECT * FROM mistake_questions WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): MistakeQuestionEntity?

    @Query("DELETE FROM mistake_questions WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM mistake_questions")
    suspend fun clearAll()
}

@Dao
interface AttemptHistoryDao {
    @Query("SELECT * FROM attempt_history ORDER BY timestampMillis DESC LIMIT 30")
    fun observeRecent(): Flow<List<AttemptHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(attempt: AttemptHistoryEntity)
}

@Dao
interface PersonalNoteDao {
    @Query("SELECT * FROM personal_notes ORDER BY updatedAtMillis DESC")
    fun observeAll(): Flow<List<PersonalNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(note: PersonalNoteEntity)

    @Query("DELETE FROM personal_notes WHERE itemKey = :itemKey")
    suspend fun deleteByKey(itemKey: String)
}
