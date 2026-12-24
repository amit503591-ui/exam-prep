package com.example.cloud

import android.graphics.Bitmap
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "AiStudyRepo"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf("unavailable", "overloaded", "high demand", "resource exhausted", "deadline exceeded")

sealed class AiStreamEvent {
    data class Chunk(val accumulatedText: String) : AiStreamEvent()
    data class Done(val finalText: String, val usedFallback: Boolean) : AiStreamEvent()
    data class Error(val message: String) : AiStreamEvent()
}

class AiStudyRepository {
    private val systemPrompt = content {
        text(
            "You are an expert Indian competitive government exam mentor for UPSC, RPSC RAS, SSC CGL/CHSL, RRB, IBPS, and State PSC exams. " +
                "Provide concise, accurate, step-by-step explanations with formulas, short tricks, and exam-relevant takeaways. " +
                "Always reply in the language requested by the user (English, Hindi, or Bilingual)."
        )
    }

    private val primaryModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = generationConfig {
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.LOW
                }
            },
            systemInstruction = systemPrompt
        )
    }

    private val fallbackModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = generationConfig {
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.MINIMAL
                }
            },
            systemInstruction = systemPrompt
        )
    }

    fun solveDoubtStream(
        question: String,
        image: Bitmap?,
        languageLabel: String
    ): Flow<AiStreamEvent> {
        val prompt = buildString {
            appendLine("Solve this competitive exam doubt clearly in $languageLabel:")
            appendLine("- Show step-by-step solution")
            appendLine("- Highlight the final answer clearly")
            appendLine("- Add 1 short trick / memory tip for fast revision")
            appendLine()
            append(question.trim().ifEmpty { "Analyze and solve the question shown in the attached image." })
        }
        return streamWithFailover(prompt, image)
    }

    fun gradeMainsAnswerStream(
        examName: String,
        questionPrompt: String,
        studentAnswer: String,
        maxMarks: Int,
        languageLabel: String
    ): Flow<AiStreamEvent> {
        val prompt = buildString {
            appendLine("Act as a strict $examName Mains examiner. Evaluate the answer below in $languageLabel out of $maxMarks marks:")
            appendLine("Provide structured headings:")
            appendLine("1. Estimated Score: X / $maxMarks")
            appendLine("2. Structure Check (Introduction, Body, Way Forward / Conclusion)")
            appendLine("3. Key Strengths")
            appendLine("4. Missing Keywords, Articles, Data or Examples")
            appendLine("5. 3-line Model Improvement Hint")
            appendLine()
            appendLine("Question: $questionPrompt")
            appendLine()
            appendLine("Student Answer: $studentAnswer")
        }
        return streamWithFailover(prompt, null)
    }

    private fun streamWithFailover(prompt: String, image: Bitmap?): Flow<AiStreamEvent> = flow {
        val inputContent = content {
            if (image != null) {
                image(image)
            }
            text(prompt)
        }

        val sb = StringBuilder()
        try {
            withTimeout(PRIMARY_TIMEOUT_MS) {
                primaryModel.generateContentStream(inputContent).collect { chunk ->
                    val piece = chunk.text
                    if (!piece.isNullOrEmpty()) {
                        sb.append(piece)
                        emit(AiStreamEvent.Chunk(sb.toString()))
                    }
                }
            }
            if (sb.isEmpty()) {
                emit(AiStreamEvent.Error("No answer text returned by AI model. Please retry."))
            } else {
                emit(AiStreamEvent.Done(sb.toString(), usedFallback = false))
            }
        } catch (e: TimeoutCancellationException) {
            Log.w(TAG, "Primary model timed out; trying fallback.", e)
            currentCoroutineContext().ensureActive()
            runFallback(inputContent, ::emit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (shouldFailover(e)) {
                Log.w(TAG, "Primary model transient error; trying fallback.", e)
                currentCoroutineContext().ensureActive()
                runFallback(inputContent, ::emit)
            } else {
                Log.e(TAG, "AI request failed (non-transient)", e)
                emit(AiStreamEvent.Error(e.localizedMessage ?: "AI request failed. Please check connection and retry."))
            }
        }
    }

    private suspend fun runFallback(
        inputContent: com.google.firebase.ai.type.Content,
        emitEvent: suspend (AiStreamEvent) -> Unit
    ) {
        val sb = StringBuilder()
        try {
            withTimeout(FALLBACK_TIMEOUT_MS) {
                fallbackModel.generateContentStream(inputContent).collect { chunk ->
                    val piece = chunk.text
                    if (!piece.isNullOrEmpty()) {
                        sb.append(piece)
                        emitEvent(AiStreamEvent.Chunk(sb.toString()))
                    }
                }
            }
            if (sb.isEmpty()) {
                emitEvent(AiStreamEvent.Error("AI service returned an empty response. Please try again."))
            } else {
                emitEvent(AiStreamEvent.Done(sb.toString(), usedFallback = true))
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Fallback AI model timed out", e)
            emitEvent(AiStreamEvent.Error("AI response timed out. Please try again with a shorter question."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Fallback AI model failed", e)
            emitEvent(AiStreamEvent.Error(e.localizedMessage ?: "AI service is currently unavailable."))
        }
    }

    private fun shouldFailover(error: Exception): Boolean {
        val msg = error.message.orEmpty().lowercase()
        if (NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) return false
        return error is QuotaExceededException ||
            error is RequestTimeoutException ||
            (error is ServerException && (
                TRANSIENT_HTTP_REGEX.containsMatchIn(msg) ||
                    TRANSIENT_PHRASES.any { msg.contains(it) }
                ))
    }
}
