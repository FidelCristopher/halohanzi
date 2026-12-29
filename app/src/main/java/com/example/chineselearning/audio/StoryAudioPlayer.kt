package com.example.chineselearning.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicLong

/**
 * Plays story narration MP3 files (`zh-CN-XiaoxiaoNeural`, -30%) using a cache-first strategy:
 *   1. Local permanent cache: `filesDir/story_audio/{storyId}/{sentenceId}.mp3`
 *   2. One-time background download from Cloudflare R2 CDN into local cache (atomic .tmp -> .mp3)
 *   3. Automatic fallback to [TtsManager] if offline or download/playback fails.
 *
 * Supports variable playback speed via PlaybackParams (API 23+).
 */
class StoryAudioPlayer(
    context: Context,
    private val fallbackTts: TtsManager? = null
) {
    companion object {
        private const val TAG = "StoryAudioPlayer"
        private const val BASE_URL = "https://pub-621c0767a2494f3d8788c2845f633b7a.r2.dev/story_audio"
        private const val MIN_VALID_BYTES = 1024L
        private const val CONNECT_TIMEOUT_MS = 5_000
        private const val READ_TIMEOUT_MS = 10_000
    }

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val downloadExecutor = Executors.newSingleThreadExecutor()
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

        val cacheDir = File(appContext.filesDir, "story_audio/$storyId")
        val cacheFile = File(cacheDir, "$sentenceId.mp3")

        // 1. Cache-first: play immediately if already cached locally
        if (cacheFile.exists() && cacheFile.length() > MIN_VALID_BYTES) {
            playLocalFile(cacheFile, playId, fallbackText, speedRate, onDone)
            return
        }

        // 2. Download once on background thread, then play if still active
        downloadExecutor.execute {
            val downloaded = downloadToCache(storyId, sentenceId, cacheFile)
            if (activePlayId != playId) return@execute

            mainHandler.post {
                if (activePlayId != playId) return@post
                if (downloaded && cacheFile.exists() && cacheFile.length() > MIN_VALID_BYTES) {
                    playLocalFile(cacheFile, playId, fallbackText, speedRate, onDone)
                } else {
                    playFallback(fallbackText, speedRate, onDone)
                }
            }
        }
    }

    private fun downloadToCache(storyId: String, sentenceId: String, targetFile: File): Boolean {
        val urlStr = "$BASE_URL/$storyId/$sentenceId.mp3"
        val tmpFile = File(targetFile.parentFile, "$sentenceId.mp3.tmp")
        var conn: HttpURLConnection? = null
        return try {
            targetFile.parentFile?.mkdirs()
            conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = CONNECT_TIMEOUT_MS
                readTimeout = READ_TIMEOUT_MS
                instanceFollowRedirects = true
            }
            val code = conn.responseCode
            if (code != HttpURLConnection.HTTP_OK) {
                Log.w(TAG, "R2 HTTP $code for $urlStr")
                return false
            }

            conn.inputStream.use { input ->
                FileOutputStream(tmpFile).use { output ->
                    val buffer = ByteArray(8192)
                    while (true) {
                        val read = input.read(buffer)
                        if (read <= 0) break
                        output.write(buffer, 0, read)
                    }
                    output.flush()
                }
            }

            if (tmpFile.length() <= MIN_VALID_BYTES) {
                tmpFile.delete()
                Log.w(TAG, "Downloaded file too small (${tmpFile.length()} bytes) for $urlStr")
                return false
            }

            if (targetFile.exists()) targetFile.delete()
            if (!tmpFile.renameTo(targetFile)) {
                tmpFile.copyTo(targetFile, overwrite = true)
                tmpFile.delete()
            }
            true
        } catch (e: Exception) {
            tmpFile.delete()
            Log.i(TAG, "R2 download failed for $urlStr (${e.javaClass.simpleName}: ${e.message}), using TTS fallback")
            false
        } finally {
            conn?.disconnect()
        }
    }

    private fun playLocalFile(
        file: File,
        playId: Long,
        fallbackText: String,
        speedRate: Float,
        onDone: (() -> Unit)?
    ) {
        try {
            val mp = MediaPlayer()
            mediaPlayer = mp
            mp.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            mp.setDataSource(file.absolutePath)

            mp.setOnCompletionListener {
                if (activePlayId == playId) {
                    activePlayId = 0L
                    releasePlayerQuietly(mp)
                    if (mediaPlayer === mp) mediaPlayer = null
                    mainHandler.post { onDone?.invoke() }
                }
            }

            mp.setOnErrorListener { _, what, extra ->
                Log.w(TAG, "MediaPlayer error ($what/$extra) for ${file.name}, falling back to TTS")
                releasePlayerQuietly(mp)
                if (mediaPlayer === mp) mediaPlayer = null
                // Delete potentially corrupted cache file so next play re-downloads cleanly
                try { file.delete() } catch (_: Exception) {}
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
                    Log.w(TAG, "PlaybackParams speed ignored: ${e.message}")
                }
            }
            mp.start()
        } catch (e: Exception) {
            Log.w(TAG, "Failed to play cached file ${file.name} (${e.message}), falling back to TTS")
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
            // R2 audio is pre-generated at -30% (~0.75x); scale fallback TTS accordingly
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
        downloadExecutor.shutdownNow()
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
