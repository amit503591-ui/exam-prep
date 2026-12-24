package com.example.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "job_vacancies")
data class JobVacancyEntity(
    @PrimaryKey val id: String,
    val title: String,
    val organization: String,
    val category: String,          // UPSC, SSC, Railways, Banking, Rajasthan / RPSC, Defence, State PSC, Teaching
    val vacanciesCount: String,
    val formStartDate: String,
    val formLastDate: String,
    val examDate: String,
    val qualification: String,
    val ageLimit: String,
    val applicationFee: String,
    val salaryScale: String,
    val selectionProcess: String,
    val notificationUrl: String,
    val applyUrl: String,
    val resultUrl: String,
    val admitCardUrl: String,
    val status: String,            // Active, Closing Soon, Upcoming, Result Out
    val isBookmarked: Boolean = false,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Dao
interface JobVacancyDao {
    @Query("SELECT * FROM job_vacancies ORDER BY CASE status WHEN 'Closing Soon' THEN 0 WHEN 'Active' THEN 1 WHEN 'Result Out' THEN 2 ELSE 3 END, id ASC")
    fun observeAll(): Flow<List<JobVacancyEntity>>

    @Query("SELECT COUNT(*) FROM job_vacancies")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(items: List<JobVacancyEntity>)

    @Query("UPDATE job_vacancies SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: String, bookmarked: Boolean)

    @Query("SELECT id, organization AS label, title AS body, isBookmarked FROM job_vacancies ORDER BY id ASC")
    suspend fun getAllFingerprints(): List<SimpleFingerprintRow>

    @Query("DELETE FROM job_vacancies WHERE id IN (:ids)")
    suspend fun deleteByIds(ids: List<String>)
}
