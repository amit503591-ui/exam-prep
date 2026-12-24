package com.example.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(
    tableName = "study_library_items",
    indices = [
        Index(value = ["hubType", "boardOrUniv", "levelOrClass"]),
        Index(value = ["hubType", "streamOrBranch"]),
        Index(value = ["hubType", "isBookmarked"])
    ]
)
data class StudyLibraryEntity(
    @PrimaryKey val id: String,
    val hubType: String,        // SCHOOL, COURSE, QUOTE, ALMANAC, VAULT
    val boardOrUniv: String,    // CBSE/RBSE/ICSE/KV, university name, quote theme, almanac type, vault category
    val levelOrClass: String,   // Class 1..12, Certificate/Diploma/UG/PG, Jan..Dec, etc.
    val streamOrBranch: String, // General/PCM/PCB/Commerce/Arts, course/sem, day of month, etc.
    val subject: String,        // Subject, book title, author, etc.
    val titleEn: String,
    val titleHi: String,
    val bodyEn: String,
    val bodyHi: String,
    val metaTag: String = "",   // Textbook, year, credits, atomic info, exam tip
    val officialUrl: String = "",
    val isBookmarked: Boolean = false
)

data class LibraryCounts(
    val schoolCount: Int = 0,
    val courseCount: Int = 0,
    val quoteCount: Int = 0,
    val almanacCount: Int = 0,
    val vaultCount: Int = 0,
    val trickCount: Int = 0,
    val totalCount: Int = 0
)

@Dao
interface StudyLibraryDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(items: List<StudyLibraryEntity>)

    @Query("SELECT COUNT(*) FROM study_library_items WHERE hubType = :hubType")
    suspend fun countByHub(hubType: String): Int

    @Query("SELECT COUNT(*) FROM study_library_items")
    suspend fun totalCount(): Int

    @Query("SELECT COUNT(*) FROM study_library_items WHERE isBookmarked = 1")
    fun observeBookmarkCount(): Flow<Int>

    @Query("SELECT * FROM study_library_items WHERE isBookmarked = 1 ORDER BY hubType ASC, titleEn ASC LIMIT 200")
    fun observeBookmarked(): Flow<List<StudyLibraryEntity>>

    @Query("UPDATE study_library_items SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: String, bookmarked: Boolean)

    @Query(
        """
        SELECT * FROM study_library_items
        WHERE hubType = :hubType
          AND (:boardOrUniv = 'All' OR boardOrUniv = :boardOrUniv)
          AND (:levelOrClass = 'All' OR levelOrClass = :levelOrClass)
          AND (:streamOrBranch = 'All' OR streamOrBranch = :streamOrBranch)
          AND (:bookmarkedOnly = 0 OR isBookmarked = 1)
          AND (
              :query = ''
              OR titleEn LIKE '%' || :query || '%'
              OR titleHi LIKE '%' || :query || '%'
              OR bodyEn LIKE '%' || :query || '%'
              OR bodyHi LIKE '%' || :query || '%'
              OR subject LIKE '%' || :query || '%'
              OR metaTag LIKE '%' || :query || '%'
              OR boardOrUniv LIKE '%' || :query || '%'
          )
        ORDER BY levelOrClass ASC, boardOrUniv ASC, subject ASC, id ASC
        LIMIT :limit
        """
    )
    suspend fun queryItems(
        hubType: String,
        boardOrUniv: String = "All",
        levelOrClass: String = "All",
        streamOrBranch: String = "All",
        query: String = "",
        bookmarkedOnly: Boolean = false,
        limit: Int = 100
    ): List<StudyLibraryEntity>

    @Query(
        """
        SELECT * FROM study_library_items
        WHERE hubType = 'ALMANAC' AND levelOrClass = :monthShort
        ORDER BY CAST(streamOrBranch AS INTEGER) ASC, id ASC
        LIMIT 80
        """
    )
    suspend fun getAlmanacByMonth(monthShort: String): List<StudyLibraryEntity>

    @Query("SELECT * FROM study_library_items WHERE hubType = 'QUOTE' ORDER BY id ASC")
    suspend fun getAllQuotes(): List<StudyLibraryEntity>

    @Query(
        """
        SELECT * FROM study_library_items
        WHERE hubType = 'ALMANAC' AND levelOrClass = :monthShort AND streamOrBranch = :dayStr
        ORDER BY id ASC
        """
    )
    suspend fun getAlmanacForDate(monthShort: String, dayStr: String): List<StudyLibraryEntity>

    @Query("SELECT DISTINCT boardOrUniv FROM study_library_items WHERE hubType = :hubType ORDER BY boardOrUniv ASC")
    suspend fun getDistinctBoards(hubType: String): List<String>

    @Query("SELECT DISTINCT subject FROM study_library_items WHERE hubType = :hubType AND (:boardOrUniv = 'All' OR boardOrUniv = :boardOrUniv) ORDER BY subject ASC LIMIT 50")
    suspend fun getDistinctSubjects(hubType: String, boardOrUniv: String = "All"): List<String>

    @Query("SELECT COUNT(*) FROM study_library_items WHERE id LIKE :prefix || '%'")
    suspend fun countByIdPrefix(prefix: String): Int

    @Query("SELECT COUNT(*) FROM study_library_items WHERE hubType = :hubType AND levelOrClass = :level")
    suspend fun countByLevel(hubType: String, level: String): Int

    @Query(
        """
        SELECT id, hubType, boardOrUniv, titleEn, bodyEn, isBookmarked FROM study_library_items
        ORDER BY id ASC
        LIMIT :limit OFFSET :offset
        """
    )
    suspend fun getVaultFingerprintPage(offset: Int, limit: Int): List<VaultFingerprintRow>

    @Query("DELETE FROM study_library_items WHERE id IN (:ids)")
    suspend fun deleteByIds(ids: List<String>)
}

data class VaultFingerprintRow(
    val id: String,
    val hubType: String,
    val boardOrUniv: String,
    val titleEn: String,
    val bodyEn: String,
    val isBookmarked: Boolean
)

