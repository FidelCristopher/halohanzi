# STORY_AUDIO_PLAN.md — Rencana Upgrade Audio Cerita (Opsi 2: Neural Audio + Local Cache)

Dokumen ini menyimpan rencana upgrade voice-over halaman **Cerita** (`StoryReaderScreen.kt`) dari Android native TTS (Opsi 1) ke **Pre-generated Neural Audio + Local Cache (Opsi 2)** agar dapat dilanjutkan kapan saja di sesi baru.

---

## Status Saat Ini
- **Opsi 1 (Sudah diterapkan)**: `TtsManager.kt` memilih voice `zh-CN` kualitas tertinggi (`QUALITY_VERY_HIGH` / `QUALITY_HIGH`) yang tersedia di perangkat + base speed ramah pembelajar di `StoryReaderScreen.kt`. Ini juga berfungsi sebagai **fallback offline**.

---

## Rencana Opsi 2: Pre-generated Edge-TTS Neural Audio + Local Cache

### 1. Generator Audio (Gratis, Kualitas Native)
- Engine: **`edge-tts`** (Microsoft Edge Neural TTS — gratis, nada Mandarin sangat natural & ekspresif).
- Pilihan suara:
  - Utama (narasi cerita): `zh-CN-XiaoxiaoNeural` (perempuan, hangat & natural) atau `zh-CN-YunxiNeural` (laki-laki, jelas & ekspresif).
  - Kecepatan generate: `-10%` atau `-15%` (`--rate=-12%`) agar ramah pembelajar HSK 1–3.
- Format & ukuran:
  - **OGG/Opus 24–32 kbps mono** (atau MP3 32 kbps mono).
  - Ukuran: **~250–400 KB per cerita** (~1–2 menit). Total 419 cerita ≈ **~120–150 MB** di server/CDN (0 MB tambahan ke ukuran APK!).
- Struktur file di CDN:
  - Per kalimat (untuk sinkronisasi karaoke & tap per kalimat 100% presisi): `stories/{storyId}/{sentenceId}.ogg` (atau 1 file per cerita + timestamp JSON).

### 2. Hosting / CDN (Pilih salah satu saat implementasi)
- **Cloudflare R2** (gratis 10 GB storage + **0 biaya egress/bandwidth** — paling direkomendasikan).
- **GitHub Releases / jsDelivr** (gratis untuk aset publik).
- **Firebase Storage** (mudah jika sudah pakai Firebase).

### 3. Arsitektur Client Android (`StoryAudioPlayer.kt`)
1. **Cache-first**: Cek `context.filesDir/story_audio/{storyId}/{sentenceId}.ogg`.
2. **Download 1×**: Jika belum ada dan perangkat online, unduh file `.ogg` sekali lalu simpan ke cache lokal; pemutaran berikutnya **100% offline (0 kuota)**.
3. **Playback**: Putar dengan `MediaPlayer` / `ExoPlayer` (`PlaybackParams.speed` mendukung tombol `0.75X / 1.0X / 1.25X` tanpa mengubah pitch).
4. **Auto-Fallback ke Opsi 1**: Jika perangkat sedang offline dan audio belum ter-cache (atau gagal unduh), otomatis fallback ke `TtsManager` (Android TTS) agar tidak pernah bisu/error.
5. **Manajemen Cache**: Opsi bersihkan cache audio di halaman Pengaturan (`Saya`) + indikator ikon kecil (sudah tersimpan offline vs online).
