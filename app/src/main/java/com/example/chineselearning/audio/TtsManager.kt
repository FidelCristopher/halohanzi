package com.example.chineselearning.audio

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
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
                tts?.let { selectBestChineseVoice(it) }
                tts?.setSpeechRate(0.80f) // Kecepatan ramah pembelajar Mandarin agar nada jelas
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

    private fun selectBestChineseVoice(engine: TextToSpeech) {
        try {
            val allVoices = engine.voices
            if (allVoices.isNullOrEmpty()) {
                Log.i("TtsManager", "No TTS voices list available, using default SIMPLIFIED_CHINESE locale")
                return
            }

            val zhVoices = allVoices.filter { v ->
                val lang = v.locale?.language?.lowercase(Locale.ROOT) ?: ""
                val name = v.name.lowercase(Locale.ROOT)
                (lang == "zh" || lang == "cmn" || name.contains("zh-") || name.contains("cmn-")) &&
                    !v.features.contains(TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED)
            }

            if (zhVoices.isEmpty()) {
                Log.i("TtsManager", "No installed zh-CN voices found, keeping default locale")
                return
            }

            fun scoreVoice(v: Voice): Int {
                var score = 0
                val country = v.locale?.country?.uppercase(Locale.ROOT) ?: ""
                val name = v.name.lowercase(Locale.ROOT)

                // Prefer Mainland China Mandarin (zh-CN / cmn-CN)
                if (country == "CN" || name.contains("zh-cn") || name.contains("cmn-cn")) {
                    score += 120
                }

                // Prefer highest audio quality (neural / very high > high > normal)
                score += when {
                    v.quality >= Voice.QUALITY_VERY_HIGH -> 400
                    v.quality >= Voice.QUALITY_HIGH -> 250
                    v.quality >= Voice.QUALITY_NORMAL -> 100
                    else -> 0
                }

                // Prefer modern neural/network voices over legacy robotic local voices
                if (name.contains("neural") || name.contains("network") || name.contains("wavenet") || name.contains("hd")) {
                    score += 120
                }
                if (!name.contains("local")) {
                    score += 40
                }

                // Slight tie-breaker for offline availability when quality is equal
                if (!v.isNetworkConnectionRequired) {
                    score += 20
                }
                return score
            }

            val bestVoice = zhVoices.maxByOrNull { scoreVoice(it) }
            if (bestVoice != null) {
                engine.voice = bestVoice
                Log.i(
                    "TtsManager",
                    "Selected zh-CN voice: ${bestVoice.name} (locale=${bestVoice.locale}, quality=${bestVoice.quality}, network=${bestVoice.isNetworkConnectionRequired})"
                )
            }
        } catch (e: Exception) {
            Log.w("TtsManager", "Failed to select optimal zh-CN voice, using fallback: ${e.message}")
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
