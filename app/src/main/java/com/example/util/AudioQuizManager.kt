package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.example.data.local.PaperQuestionEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import java.util.UUID
import kotlin.coroutines.resume

enum class AudioQuizPhase { IDLE, READING_QUESTION, THINKING, READING_ANSWER, PAUSED, COMPLETED }

data class AudioQuizState(
    val sourceTitle: String = "",
    val questions: List<PaperQuestionEntity> = emptyList(),
    val currentIndex: Int = 0,
    val phase: AudioQuizPhase = AudioQuizPhase.IDLE,
    val thinkSecondsRemaining: Int = 0,
    val pauseDurationSeconds: Int = 8,
    val isPlaying: Boolean = false,
    val gotItCount: Int = 0,
    val missedCount: Int = 0
) {
    val currentQuestion: PaperQuestionEntity?
        get() = questions.getOrNull(currentIndex)
}

class AudioQuizManager(context: Context) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var loopJob: Job? = null
    private var activeResume: ((Unit) -> Unit)? = null

    private val _state = MutableStateFlow(AudioQuizState())
    val state: StateFlow<AudioQuizState> = _state.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
            if (ttsReady) {
                tts?.language = Locale("en", "IN")
                tts?.setSpeechRate(0.95f)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        activeResume?.invoke(Unit)
                        activeResume = null
                    }
                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        activeResume?.invoke(Unit)
                        activeResume = null
                    }
                })
            }
        }
    }

    fun startQueue(
        title: String,
        questions: List<PaperQuestionEntity>,
        languageCode: String,
        pauseSeconds: Int = 8
    ) {
        if (questions.isEmpty()) return
        stop()
        if (ttsReady) {
            tts?.language = if (languageCode == "hi") Locale("hi", "IN") else Locale("en", "IN")
        }
        _state.value = AudioQuizState(
            sourceTitle = title,
            questions = questions,
            currentIndex = 0,
            phase = AudioQuizPhase.READING_QUESTION,
            pauseDurationSeconds = pauseSeconds,
            isPlaying = true
        )
        runLoop()
    }

    fun setPauseDuration(seconds: Int) {
        _state.update { it.copy(pauseDurationSeconds = seconds.coerceIn(3, 25)) }
    }

    fun togglePause() {
        val cur = _state.value
        if (cur.questions.isEmpty()) return
        if (cur.isPlaying) {
            loopJob?.cancel()
            tts?.stop()
            activeResume = null
            _state.update { it.copy(isPlaying = false, phase = AudioQuizPhase.PAUSED) }
        } else {
            _state.update { it.copy(isPlaying = true) }
            runLoop()
        }
    }

    fun skipNext() {
        val cur = _state.value
        if (cur.questions.isEmpty()) return
        loopJob?.cancel()
        tts?.stop()
        activeResume = null
        if (cur.currentIndex < cur.questions.lastIndex) {
            _state.update { it.copy(currentIndex = cur.currentIndex + 1, isPlaying = true, thinkSecondsRemaining = 0) }
            runLoop()
        } else {
            _state.update { it.copy(isPlaying = false, phase = AudioQuizPhase.COMPLETED) }
        }
    }

    fun skipPrev() {
        val cur = _state.value
        if (cur.questions.isEmpty()) return
        loopJob?.cancel()
        tts?.stop()
        activeResume = null
        val prevIdx = (cur.currentIndex - 1).coerceAtLeast(0)
        _state.update { it.copy(currentIndex = prevIdx, isPlaying = true, thinkSecondsRemaining = 0) }
        runLoop()
    }

    fun markSelfGrade(gotIt: Boolean) {
        _state.update {
            if (gotIt) it.copy(gotItCount = it.gotItCount + 1)
            else it.copy(missedCount = it.missedCount + 1)
        }
    }

    fun stop() {
        loopJob?.cancel()
        tts?.stop()
        activeResume = null
        _state.update {
            it.copy(
                isPlaying = false,
                phase = AudioQuizPhase.IDLE,
                thinkSecondsRemaining = 0
            )
        }
    }

    private fun runLoop() {
        loopJob?.cancel()
        loopJob = scope.launch {
            while (true) {
                val cur = _state.value
                if (!cur.isPlaying) break
                val q = cur.currentQuestion ?: break
                val labels = listOf("A", "B", "C", "D")
                val opts = listOf(q.optionA, q.optionB, q.optionC, q.optionD)
                val qSpeech = "Question ${cur.currentIndex + 1}. ${q.questionText}. " +
                    "Option A: ${opts[0]}. Option B: ${opts[1]}. Option C: ${opts[2]}. Option D: ${opts[3]}."

                _state.update { it.copy(phase = AudioQuizPhase.READING_QUESTION, thinkSecondsRemaining = 0) }
                speakAndWait(qSpeech)
                if (!_state.value.isPlaying) break

                val pauseSec = _state.value.pauseDurationSeconds
                _state.update { it.copy(phase = AudioQuizPhase.THINKING, thinkSecondsRemaining = pauseSec) }
                for (rem in pauseSec downTo 1) {
                    if (!_state.value.isPlaying) break
                    _state.update { it.copy(thinkSecondsRemaining = rem) }
                    delay(1000L)
                }
                if (!_state.value.isPlaying) break

                val ansLabel = labels.getOrElse(q.correctIndex) { "A" }
                val ansText = opts.getOrElse(q.correctIndex) { "" }
                val aSpeech = "Correct answer is Option $ansLabel: $ansText. ${q.explanation}"
                _state.update { it.copy(phase = AudioQuizPhase.READING_ANSWER, thinkSecondsRemaining = 0) }
                speakAndWait(aSpeech)
                if (!_state.value.isPlaying) break

                delay(1200L)
                val nextIdx = _state.value.currentIndex + 1
                if (nextIdx < _state.value.questions.size) {
                    _state.update { it.copy(currentIndex = nextIdx) }
                } else {
                    _state.update { it.copy(isPlaying = false, phase = AudioQuizPhase.COMPLETED) }
                    break
                }
            }
        }
    }

    private suspend fun speakAndWait(text: String) {
        if (!ttsReady) {
            delay(2500L)
            return
        }
        suspendCancellableCoroutine { cont ->
            val id = "aq_${UUID.randomUUID()}"
            activeResume = {
                if (cont.isActive) cont.resume(Unit)
            }
            val code = tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, id)
            if (code != TextToSpeech.SUCCESS) {
                activeResume = null
                if (cont.isActive) cont.resume(Unit)
            }
            cont.invokeOnCancellation {
                activeResume = null
                tts?.stop()
            }
        }
    }

    fun shutdown() {
        loopJob?.cancel()
        tts?.stop()
        tts?.shutdown()
        tts = null
        scope.cancel()
    }
}
