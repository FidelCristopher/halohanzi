package com.example.chineselearning.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import java.util.concurrent.atomic.AtomicLong

/**
 * Plays bundled offline story narration MP3 files from:
 *   assets/story_audio/{storyId}/{sentenceId}.mp3
 *
 * Supports variable playback speed via PlaybackParams (API 23+) and
 * automatically falls back to [TtsManager] if the bundled MP3 is missing.
 */
class StoryAudioPlayer(
    private val context: Context,
    private val fallbackTts: TtsManager? = null
) {
    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val playSeq = AtomicLong(0L)

    @Volatile
    private var activePlayId: Long = 0L

    private var mediaPlayer: MediaPlayer? = null

    fun play(
        storyId: String,
        sentenceId: String,
        fallbackText: String,
        speedRate: Float = 1.0f,
        onDone: (() -> Unit)? = null
    ) {
        stop()
        val playId = playSeq.incrementAndGet()
        activePlayId = playId

        val assetPath = "story_audio/$storyId/$sentenceId.mp3"
        try {
            val afd = appContext.assets.openFd(assetPath)
            val mp = MediaPlayer()
            mediaPlayer = mp
            mp.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            mp.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            afd.close()

            mp.setOnCompletionListener {
                if (activePlayId == playId) {
                    activePlayId = 0L
                    releasePlayerQuietly(mp)
                    if (mediaPlayer === mp) mediaPlayer = null
                    mainHandler.post { onDone?.invoke() }
                }
            }

            mp.setOnErrorListener { _, what, extra ->
                Log.w("StoryAudioPlayer", "MediaPlayer error ($what/$extra) for $assetPath, falling back to TTS")
                releasePlayerQuietly(mp)
                if (mediaPlayer === mp) mediaPlayer = null
                if (activePlayId == playId) {
                    playFallback(fallbackText, speedRate, onDone)
                }
                true
            }

            mp.prepare()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                try {
                    val safeSpeed = speedRate.coerceIn(0.5f, 2.0f)
                    mp.playbackParams = PlaybackParams().setSpeed(safeSpeed)
                } catch (e: Exception) {
                    Log.w("StoryAudioPlayer", "PlaybackParams speed ignored: ${e.message}")
                }
            }
            mp.start()
        } catch (e: Exception) {
            Log.i("StoryAudioPlayer", "Asset $assetPath unavailable (${e.javaClass.simpleName}), using TtsManager fallback")
            if (activePlayId == playId) {
                playFallback(fallbackText, speedRate, onDone)
            }
        }
    }

    private fun playFallback(
        text: String,
        speedRate: Float,
        onDone: (() -> Unit)?
    ) {
        if (fallbackTts != null) {
            // Bundled audio is pre-generated at -30% (~0.75x); scale fallback TTS accordingly
            fallbackTts.speak(
                text = text,
                speedRate = (speedRate * 0.78f).coerceIn(0.5f, 1.5f),
                onDone = onDone
            )
        } else {
            mainHandler.post { onDone?.invoke() }
        }
    }

    fun stop() {
        activePlayId = 0L
        fallbackTts?.stop()
        val mp = mediaPlayer
        mediaPlayer = null
        if (mp != null) {
            releasePlayerQuietly(mp)
        }
    }

    fun release() {
        stop()
    }

    private fun releasePlayerQuietly(mp: MediaPlayer) {
        try {
            if (mp.isPlaying) mp.stop()
        } catch (_: Exception) {
        }
        try {
            mp.reset()
        } catch (_: Exception) {
        }
        try {
            mp.release()
        } catch (_: Exception) {
        }
    }
}
