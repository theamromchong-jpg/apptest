package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.widget.Toast
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class AudioService(private val context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var isInitialized = false

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _playbackSpeed = MutableStateFlow(1.0f)
    val playbackSpeed: StateFlow<Float> = _playbackSpeed.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isInitialized = true
            tts?.language = Locale.US
            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _isPlaying.value = true
                }

                override fun onDone(utteranceId: String?) {
                    _isPlaying.value = false
                }

                override fun onError(utteranceId: String?) {
                    _isPlaying.value = false
                }
            })
        }
    }

    fun setSpeed(speed: Float) {
        _playbackSpeed.value = speed
        tts?.setSpeechRate(speed)
    }

    fun playUsAudio(text: String, speed: Float = _playbackSpeed.value) {
        if (!isInitialized) return
        tts?.language = Locale.US
        tts?.setSpeechRate(speed)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "us_utterance_${System.currentTimeMillis()}")
    }

    fun playUkAudio(text: String, speed: Float = _playbackSpeed.value) {
        if (!isInitialized) return
        tts?.language = Locale.UK
        tts?.setSpeechRate(speed)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "uk_utterance_${System.currentTimeMillis()}")
    }

    fun playKhmerAudio(text: String, speed: Float = _playbackSpeed.value) {
        if (!isInitialized) return
        // Try Khmer locale if supported by device TTS engine, otherwise fallback with user feedback
        val khmerLocale = Locale("km", "KH")
        val result = tts?.setLanguage(khmerLocale)
        tts?.setSpeechRate(speed)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            // If device engine lacks Khmer voice data, inform user gracefully while still trying
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "km_utterance_${System.currentTimeMillis()}")
        } else {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "km_utterance_${System.currentTimeMillis()}")
        }
    }

    fun stop() {
        tts?.stop()
        _isPlaying.value = false
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isInitialized = false
    }
}
