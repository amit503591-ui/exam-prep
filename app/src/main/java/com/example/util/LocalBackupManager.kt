package com.example.util

import android.content.Context
import android.net.Uri
import com.example.data.local.AppDatabase
import com.example.data.local.AttemptHistoryEntity
import com.example.data.local.BookmarkedMcqEntity
import com.example.data.local.CustomCardEntity
import com.example.data.local.FlashcardReviewEntity
import com.example.data.local.MistakeQuestionEntity
import com.example.data.local.PersonalNoteEntity
import com.example.data.local.QuestionTelemetryEntity
import com.example.data.local.StudyFolderItemEntity
import com.example.data.local.StudySessionEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

data class BackupOutcome(
    val success: Boolean,
    val message: String
)

object LocalBackupManager {

    suspend fun exportToUri(context: Context, uri: Uri, db: AppDatabase): BackupOutcome =
        withContext(Dispatchers.IO) {
            try {
                val root = JSONObject()
                root.put("app", "DailyPulse")
                root.put("version", 1)
                root.put("exportedAtMillis", System.currentTimeMillis())

                // Bookmarked IDs across all 5 study tables
                val bookmarks = JSONObject()
                bookmarks.put("affairs", JSONArray(db.currentAffairDao().observeAll().first().filter { it.isBookmarked }.map { it.id }))
                bookmarks.put("staticGk", JSONArray(db.staticGkDao().observeAll().first().filter { it.isBookmarked }.map { it.id }))
                bookmarks.put("stateExams", JSONArray(db.stateExamNoteDao().observeAll().first().filter { it.isBookmarked }.map { it.id }))
                bookmarks.put("science", JSONArray(db.scienceNoteDao().observeAll().first().filter { it.isBookmarked }.map { it.id }))
                bookmarks.put("maths", JSONArray(db.mathFormulaDao().observeAll().first().filter { it.isBookmarked }.map { it.id }))
                root.put("bookmarks", bookmarks)

                // Syllabus completed IDs
                val completedSyllabus = db.syllabusDao().observeAll().first().filter { it.isCompleted }.map { it.itemId }
                root.put("completedSyllabus", JSONArray(completedSyllabus))

                // Personal notes
                val notesArr = JSONArray()
                db.personalNoteDao().observeAll().first().forEach { n ->
                    notesArr.put(JSONObject().apply {
                        put("itemKey", n.itemKey)
                        put("itemTitle", n.itemTitle)
                        put("noteText", n.noteText)
                        put("updatedAtMillis", n.updatedAtMillis)
                    })
                }
                root.put("personalNotes", notesArr)

                // SM-2 Flashcard reviews
                val reviewsArr = JSONArray()
                db.flashcardReviewDao().observeAll().first().forEach { r ->
                    reviewsArr.put(JSONObject().apply {
                        put("cardId", r.cardId)
                        put("deck", r.deck)
                        put("reps", r.reps)
                        put("intervalDays", r.intervalDays)
                        put("easeFactor", r.easeFactor)
                        put("lapses", r.lapses)
                        put("nextReviewMillis", r.nextReviewMillis)
                        put("lastReviewedMillis", r.lastReviewedMillis)
                    })
                }
                root.put("flashcardReviews", reviewsArr)

                // Study folders
                val foldersArr = JSONArray()
                db.studyFolderDao().observeAll().first().forEach { f ->
                    foldersArr.put(JSONObject().apply {
                        put("id", f.id)
                        put("folderName", f.folderName)
                        put("itemKey", f.itemKey)
                        put("itemTitle", f.itemTitle)
                        put("itemBadge", f.itemBadge)
                        put("createdAtMillis", f.createdAtMillis)
                    })
                }
                root.put("folderItems", foldersArr)

                // Focus sessions
                val sessionsArr = JSONArray()
                db.studySessionDao().observeRecent().first().forEach { s ->
                    sessionsArr.put(JSONObject().apply {
                        put("subject", s.subject)
                        put("durationMinutes", s.durationMinutes)
                        put("mode", s.mode)
                        put("timestampMillis", s.timestampMillis)
                    })
                }
                root.put("studySessions", sessionsArr)

                // Bookmarked MCQs
                val mcqArr = JSONArray()
                db.bookmarkedMcqDao().observeAll().first().forEach { m ->
                    mcqArr.put(JSONObject().apply {
                        put("questionId", m.questionId)
                        put("paperTitle", m.paperTitle)
                        put("subject", m.subject)
                        put("questionText", m.questionText)
                        put("optionA", m.optionA)
                        put("optionB", m.optionB)
                        put("optionC", m.optionC)
                        put("optionD", m.optionD)
                        put("correctIndex", m.correctIndex)
                        put("explanation", m.explanation)
                        put("savedAtMillis", m.savedAtMillis)
                    })
                }
                root.put("bookmarkedMcqs", mcqArr)

                // Mistakes
                val mistakeArr = JSONArray()
                db.mistakeDao().observeAll().first().forEach { m ->
                    mistakeArr.put(JSONObject().apply {
                        put("id", m.id)
                        put("sourceTitle", m.sourceTitle)
                        put("subject", m.subject)
                        put("questionText", m.questionText)
                        put("optionA", m.optionA)
                        put("optionB", m.optionB)
                        put("optionC", m.optionC)
                        put("optionD", m.optionD)
                        put("correctIndex", m.correctIndex)
                        put("lastWrongIndex", m.lastWrongIndex)
                        put("explanation", m.explanation)
                        put("wrongCount", m.wrongCount)
                        put("updatedAtMillis", m.updatedAtMillis)
                    })
                }
                root.put("mistakes", mistakeArr)

                // Attempt History
                val historyArr = JSONArray()
                db.attemptHistoryDao().observeRecent().first().forEach { h ->
                    historyArr.put(JSONObject().apply {
                        put("paperId", h.paperId)
                        put("paperTitle", h.paperTitle)
                        put("exam", h.exam)
                        put("isMockTest", h.isMockTest)
                        put("correctCount", h.correctCount)
                        put("wrongCount", h.wrongCount)
                        put("totalQuestions", h.totalQuestions)
                        put("finalScore", h.finalScore)
                        put("maxMarks", h.maxMarks)
                        put("accuracyPercent", h.accuracyPercent)
                        put("timestampMillis", h.timestampMillis)
                    })
                }
                root.put("attemptHistory", historyArr)

                // Custom cards & MCQs
                val customArr = JSONArray()
                db.customCardDao().observeAll().first().forEach { c ->
                    customArr.put(JSONObject().apply {
                        put("id", c.id)
                        put("cardType", c.cardType)
                        put("deck", c.deck)
                        put("frontOrQuestion", c.frontOrQuestion)
                        put("backOrExplanation", c.backOrExplanation)
                        put("tip", c.tip)
                        put("optionA", c.optionA)
                        put("optionB", c.optionB)
                        put("optionC", c.optionC)
                        put("optionD", c.optionD)
                        put("correctIndex", c.correctIndex)
                        put("createdAtMillis", c.createdAtMillis)
                    })
                }
                root.put("customCards", customArr)

                // Telemetry
                val telArr = JSONArray()
                db.questionTelemetryDao().observeRecent().first().forEach { t ->
                    telArr.put(JSONObject().apply {
                        put("questionId", t.questionId)
                        put("subject", t.subject)
                        put("isCorrect", t.isCorrect)
                        put("timeSeconds", t.timeSeconds)
                        put("timestampMillis", t.timestampMillis)
                    })
                }
                root.put("telemetry", telArr)

                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(root.toString(2).toByteArray(Charsets.UTF_8))
                } ?: return@withContext BackupOutcome(false, "Could not open destination file")

                BackupOutcome(true, "Offline backup exported successfully")
            } catch (e: Exception) {
                BackupOutcome(false, "Backup export failed: ${e.localizedMessage ?: "unknown error"}")
            }
        }

    suspend fun importFromUri(context: Context, uri: Uri, db: AppDatabase): BackupOutcome =
        withContext(Dispatchers.IO) {
            try {
                val jsonText = context.contentResolver.openInputStream(uri)?.use { input ->
                    input.bufferedReader(Charsets.UTF_8).readText()
                } ?: return@withContext BackupOutcome(false, "Could not read backup file")

                val root = JSONObject(jsonText)
                if (root.optString("app") != "DailyPulse") {
                    return@withContext BackupOutcome(false, "Invalid file: not a DailyPulse backup")
                }

                var restoredItems = 0

                root.optJSONObject("bookmarks")?.let { bm ->
                    bm.optJSONArray("affairs")?.let { arr ->
                        for (i in 0 until arr.length()) { db.currentAffairDao().setBookmarked(arr.getString(i), true); restoredItems++ }
                    }
                    bm.optJSONArray("staticGk")?.let { arr ->
                        for (i in 0 until arr.length()) { db.staticGkDao().setBookmarked(arr.getString(i), true); restoredItems++ }
                    }
                    bm.optJSONArray("stateExams")?.let { arr ->
                        for (i in 0 until arr.length()) { db.stateExamNoteDao().setBookmarked(arr.getString(i), true); restoredItems++ }
                    }
                    bm.optJSONArray("science")?.let { arr ->
                        for (i in 0 until arr.length()) { db.scienceNoteDao().setBookmarked(arr.getString(i), true); restoredItems++ }
                    }
                    bm.optJSONArray("maths")?.let { arr ->
                        for (i in 0 until arr.length()) { db.mathFormulaDao().setBookmarked(arr.getString(i), true); restoredItems++ }
                    }
                }

                root.optJSONArray("completedSyllabus")?.let { arr ->
                    val now = System.currentTimeMillis()
                    for (i in 0 until arr.length()) {
                        db.syllabusDao().setCompleted(arr.getString(i), true, now)
                        restoredItems++
                    }
                }

                root.optJSONArray("personalNotes")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        db.personalNoteDao().upsert(
                            PersonalNoteEntity(
                                itemKey = o.getString("itemKey"),
                                itemTitle = o.optString("itemTitle"),
                                noteText = o.optString("noteText"),
                                updatedAtMillis = o.optLong("updatedAtMillis", System.currentTimeMillis())
                            )
                        )
                        restoredItems++
                    }
                }

                root.optJSONArray("flashcardReviews")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        db.flashcardReviewDao().upsert(
                            FlashcardReviewEntity(
                                cardId = o.getString("cardId"),
                                deck = o.optString("deck"),
                                reps = o.optInt("reps"),
                                intervalDays = o.optInt("intervalDays"),
                                easeFactor = o.optDouble("easeFactor", 2.5),
                                lapses = o.optInt("lapses"),
                                nextReviewMillis = o.optLong("nextReviewMillis"),
                                lastReviewedMillis = o.optLong("lastReviewedMillis")
                            )
                        )
                        restoredItems++
                    }
                }

                root.optJSONArray("folderItems")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        db.studyFolderDao().upsert(
                            StudyFolderItemEntity(
                                id = o.getString("id"),
                                folderName = o.optString("folderName"),
                                itemKey = o.optString("itemKey"),
                                itemTitle = o.optString("itemTitle"),
                                itemBadge = o.optString("itemBadge"),
                                createdAtMillis = o.optLong("createdAtMillis", System.currentTimeMillis())
                            )
                        )
                        restoredItems++
                    }
                }

                root.optJSONArray("studySessions")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        db.studySessionDao().insert(
                            StudySessionEntity(
                                subject = o.optString("subject", "General"),
                                durationMinutes = o.optInt("durationMinutes", 25),
                                mode = o.optString("mode", "Pomodoro"),
                                timestampMillis = o.optLong("timestampMillis", System.currentTimeMillis())
                            )
                        )
                        restoredItems++
                    }
                }

                root.optJSONArray("bookmarkedMcqs")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        db.bookmarkedMcqDao().upsert(
                            BookmarkedMcqEntity(
                                questionId = o.getString("questionId"),
                                paperTitle = o.optString("paperTitle"),
                                subject = o.optString("subject"),
                                questionText = o.optString("questionText"),
                                optionA = o.optString("optionA"),
                                optionB = o.optString("optionB"),
                                optionC = o.optString("optionC"),
                                optionD = o.optString("optionD"),
                                correctIndex = o.optInt("correctIndex", 0),
                                explanation = o.optString("explanation"),
                                savedAtMillis = o.optLong("savedAtMillis", System.currentTimeMillis())
                            )
                        )
                        restoredItems++
                    }
                }

                root.optJSONArray("mistakes")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        db.mistakeDao().upsert(
                            MistakeQuestionEntity(
                                id = o.getString("id"),
                                sourceTitle = o.optString("sourceTitle"),
                                subject = o.optString("subject"),
                                questionText = o.optString("questionText"),
                                optionA = o.optString("optionA"),
                                optionB = o.optString("optionB"),
                                optionC = o.optString("optionC"),
                                optionD = o.optString("optionD"),
                                correctIndex = o.optInt("correctIndex", 0),
                                lastWrongIndex = o.optInt("lastWrongIndex", 0),
                                explanation = o.optString("explanation"),
                                wrongCount = o.optInt("wrongCount", 1),
                                updatedAtMillis = o.optLong("updatedAtMillis", System.currentTimeMillis())
                            )
                        )
                        restoredItems++
                    }
                }

                root.optJSONArray("attemptHistory")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        db.attemptHistoryDao().insert(
                            AttemptHistoryEntity(
                                paperId = o.optString("paperId"),
                                paperTitle = o.optString("paperTitle"),
                                exam = o.optString("exam"),
                                isMockTest = o.optBoolean("isMockTest", true),
                                correctCount = o.optInt("correctCount"),
                                wrongCount = o.optInt("wrongCount"),
                                totalQuestions = o.optInt("totalQuestions"),
                                finalScore = o.optDouble("finalScore"),
                                maxMarks = o.optDouble("maxMarks"),
                                accuracyPercent = o.optInt("accuracyPercent"),
                                timestampMillis = o.optLong("timestampMillis", System.currentTimeMillis())
                            )
                        )
                        restoredItems++
                    }
                }

                root.optJSONArray("customCards")?.let { arr ->
                    val cards = mutableListOf<CustomCardEntity>()
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        cards.add(
                            CustomCardEntity(
                                id = o.getString("id"),
                                cardType = o.optString("cardType", "FLASHCARD"),
                                deck = o.optString("deck", "Custom"),
                                frontOrQuestion = o.optString("frontOrQuestion"),
                                backOrExplanation = o.optString("backOrExplanation"),
                                tip = o.optString("tip"),
                                optionA = o.optString("optionA"),
                                optionB = o.optString("optionB"),
                                optionC = o.optString("optionC"),
                                optionD = o.optString("optionD"),
                                correctIndex = o.optInt("correctIndex", 0),
                                createdAtMillis = o.optLong("createdAtMillis", System.currentTimeMillis())
                            )
                        )
                        restoredItems++
                    }
                    if (cards.isNotEmpty()) db.customCardDao().upsertAll(cards)
                }

                root.optJSONArray("telemetry")?.let { arr ->
                    val list = mutableListOf<QuestionTelemetryEntity>()
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        list.add(
                            QuestionTelemetryEntity(
                                questionId = o.optString("questionId"),
                                subject = o.optString("subject"),
                                isCorrect = o.optBoolean("isCorrect"),
                                timeSeconds = o.optInt("timeSeconds"),
                                timestampMillis = o.optLong("timestampMillis", System.currentTimeMillis())
                            )
                        )
                        restoredItems++
                    }
                    if (list.isNotEmpty()) db.questionTelemetryDao().insertAll(list)
                }

                BackupOutcome(true, "Restored $restoredItems study records")
            } catch (e: Exception) {
                BackupOutcome(false, "Restore failed: ${e.localizedMessage ?: "invalid JSON"}")
            }
        }
}
