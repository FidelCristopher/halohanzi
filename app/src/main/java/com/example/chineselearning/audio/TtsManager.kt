package com.example.chineselearning.audio

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import java.util.Locale
import java.util.concurrent.atomic.AtomicLong

class TtsManager(context: Context) {

    private var tts: TextToSpeech? = null
    @Volatile
    var isInitialized: Boolean = false
        private set

    private val mainHandler = Handler(Looper.getMainLooper())
    private val utteranceSeq = AtomicLong(0L)
    @Volatile
    private var activeUtteranceId: String? = null
    @Volatile
    private var onSpeechDoneCallback: (() -> Unit)? = null
    @Volatile
    private var pendingSpeak: Triple<String, Float, (() -> Unit)?>? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts?.setLanguage(Locale.SIMPLIFIED_CHINESE)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    // Fallback to standard Chinese or default
                    tts?.language = Locale.CHINA
                    Log.w("TtsManager", "SIMPLIFIED_CHINESE missing, using CHINA locale")
                }
                tts?.setSpeechRate(0.85f) // Kecepatan sedikit ramah pembelajar (natural)
                tts?.setPitch(1.0f)

                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}

                    override fun onDone(utteranceId: String?) {
                        notifyDoneIfActive(utteranceId)
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        notifyDoneIfActive(utteranceId)
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        notifyDoneIfActive(utteranceId)
                    }
                })

                isInitialized = true
                pendingSpeak?.let { (text, rate, onDone) ->
                    pendingSpeak = null
                    speak(text, rate, onDone)
                }
            } else {
                Log.e("TtsManager", "TTS initialization failed: $status")
            }
        }
    }

    private fun notifyDoneIfActive(utteranceId: String?) {
        if (utteranceId == null || utteranceId != activeUtteranceId) return
        val callback = onSpeechDoneCallback
        activeUtteranceId = null
        onSpeechDoneCallback = null
        if (callback != null) {
            mainHandler.post { callback.invoke() }
        }
    }

    fun speak(text: String, speedRate: Float = 0.85f, onDone: (() -> Unit)? = null) {
        if (text.isBlank()) {
            onDone?.invoke()
            return
        }
        if (!isInitialized || tts == null) {
            pendingSpeak = Triple(text, speedRate, onDone)
            return
        }
        val utteranceId = "utterance_${utteranceSeq.incrementAndGet()}"
        activeUtteranceId = utteranceId
        onSpeechDoneCallback = onDone
        tts?.setSpeechRate(speedRate)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stop() {
        pendingSpeak = null
        activeUtteranceId = null
        onSpeechDoneCallback = null
        tts?.stop()
    }

    fun shutdown() {
        pendingSpeak = null
        activeUtteranceId = null
        onSpeechDoneCallback = null
        isInitialized = false
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
