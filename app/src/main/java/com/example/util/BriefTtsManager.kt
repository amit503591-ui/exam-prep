package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

data class TtsPlaybackState(
    val isPlaying: Boolean = false,
    val currentIndex: Int = 0,
    val totalCount: Int = 0,
    val currentHeadline: String = ""
)

class BriefTtsManager(context: Context) {
    private var tts: TextToSpeech? = null
    private var ready = false
    private var queue: List<Pair<String, String>> = emptyList()
    private var currentIdx = 0

    private val _state = MutableStateFlow(TtsPlaybackState())
    val state: StateFlow<TtsPlaybackState> = _state.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            ready = status == TextToSpeech.SUCCESS
            if (ready) {
                tts?.language = Locale("en", "IN")
                tts?.setSpeechRate(0.95f)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        advanceOrFinish()
                    }
                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        advanceOrFinish()
                    }
                })
            }
        }
    }

    fun startBrief(items: List<Pair<String, String>>, languageCode: String) {
        if (items.isEmpty()) return
        queue = items
        currentIdx = 0
        if (ready) {
            tts?.language = if (languageCode == "hi") Locale("hi", "IN") else Locale("en", "IN")
        }
        speakCurrent()
    }

    fun next() {
        if (queue.isEmpty()) return
        if (currentIdx < queue.lastIndex) {
            currentIdx++
            speakCurrent()
        } else {
            stop()
        }
    }

    fun stop() {
        tts?.stop()
        queue = emptyList()
        currentIdx = 0
        _state.value = TtsPlaybackState()
    }

    private fun speakCurrent() {
        val item = queue.getOrNull(currentIdx) ?: run {
            stop()
            return
        }
        _state.value = TtsPlaybackState(
            isPlaying = true,
            currentIndex = currentIdx,
            totalCount = queue.size,
            currentHeadline = item.first
        )
        if (ready) {
            tts?.speak(item.second, TextToSpeech.QUEUE_FLUSH, null, "brief_$currentIdx")
        }
    }

    private fun advanceOrFinish() {
        if (currentIdx < queue.lastIndex && _state.value.isPlaying) {
            currentIdx++
            speakCurrent()
        } else {
            _state.value = TtsPlaybackState()
            queue = emptyList()
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
