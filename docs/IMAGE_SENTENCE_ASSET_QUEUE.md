# Antrean Aset Gambar — `IMAGE_SENTENCE_COMPLETE`

> **Status Kuota Image-Gen (Nano Banana):** **COOLDOWN ~4 jam 55 menit** (`HTTP 429 RESOURCE_EXHAUSTED` setelah berhasil men-generate **12/12 scene Bab 1**). Bab 1 sudah tersedia penuh di Android (`app/src/main/res/drawable/scene_bab1_s*.webp`) dan Web (`web/public/assets/scenes/scene_bab1_s*.webp`). Bab 2 akan dilanjutkan otomatis setelah cooldown berakhir.

---

## 1. Ringkasan Audit Codebase

| Metrik | Jumlah |
|---|---|
| Total Bab (`Bab*Stage*Data.kt`) | **275 Bab** (HSK 1–6) |
| Total Stage | **1.944 Stage** |
| Total Slot Gambar (`2 gambar × 1.944 stage`) | **3.888 Slot** |
| **Prioritas 1 — HSK 1 (Bab 1–16)** | **16 Bab · 115 Stage · 230 Slot Gambar** |
| Aset Kartun Eksisting (`res/drawable/art_*.webp`) | **163 Aset** (siap pakai ulang untuk topik konkret) |

### Strategi Efisiensi Aset (Rekomendasi Designer)
Karena total slot penuh mencapai **3.888**, sangat disarankan menggunakan **Shared Semantic Scene Library** (1 ilustrasi adegan `16:10` dapat dipakai lintas bab/stage yang bertema serupa, misal kafe, stasiun, kelas, kantor, rumah sakit, keluarga) + memanfaatkan **163 aset `art_*.webp`** yang sudah ada. Dengan pendekatan ini, kebutuhan generasi baru untuk **HSK 1 (230 slot)** dapat dipangkas signifikan menjadi **~80–120 scene unik 16:10** yang sangat ekspresif & konsisten dengan brand HaloHanzi.

---

## 2. Antrean Prioritas 1 — HSK 1 (Bab 1–16 · 115 Stage · 230 Slot)

Standar aset `IMAGE_SENTENCE_COMPLETE`:
- **Format:** WebP `16:10` (misal `800×500` px), gaya kartun 2D storybook HaloHanzi (`#FF7A1A`, `#FFC933`, `#25B5BD`, `#2E140B`), **0% teks/huruf/Hanzi/angka**, tanpa clipping.
- **Konvensi Nama:** `scene_bab{N}_s{M}_{1|2}.webp` (atau semantic shared `scene_<topic>.webp`).

| Bab | Jumlah Stage | Slot Gambar (2/stage) | Status |
|---:|---:|---:|---|
| Bab 1 | 6 | 12 | **SELESAI (12/12 WebP `800×500` di `feat/assets`)** |
| Bab 2 | 6 | 12 | Antrean Batch A |
| Bab 3 | 8 | 16 | Antrean Batch A |
| Bab 4 | 8 | 16 | Antrean Batch A |
| Bab 5 | 7 | 14 | Antrean Batch B |
| Bab 6 | 8 | 16 | Antrean Batch B |
| Bab 7 | 7 | 14 | Antrean Batch B |
| Bab 8 | 8 | 16 | Antrean Batch B |
| Bab 9 | 8 | 16 | Antrean Batch C |
| Bab 10 | 5 | 10 | Antrean Batch C |
| Bab 11 | 8 | 16 | Antrean Batch C |
| Bab 12 | 7 | 14 | Antrean Batch C |
| Bab 13 | 5 | 10 | Antrean Batch D |
| Bab 14 | 8 | 16 | Antrean Batch D |
| Bab 15 | 8 | 16 | Antrean Batch D |
| Bab 16 | 8 | 16 | Antrean Batch D |
| **Total HSK 1** | **115** | **230** | **Siap eksekusi setelah reset kuota (~51 jam)** |

---

## 3. Aset Eksisting Siap Pakai Ulang (`res/drawable/art_*.webp` — 163 Aset)
Kelompok aset `art_*.webp` yang sudah lolos QA visual dan bisa dipakai sementara/permanen sebagai fallback visual konkret sebelum scene `16:10` penuh di-generate:
- **Sapaan & Orang:** `art_greet_*`, `art_person_*`, `art_family_*`
- **Makanan & Minuman:** `art_food_*`, `art_drink_*`
- **Tempat & Transportasi:** `art_place_*`, `art_trans_*`
- **Aktivitas & Sekolah/Kerja:** `art_action_*`, `art_edu_*`, `art_work_*`
- **Alam, Waktu & Angka:** `art_nature_*`, `art_time_*`, `art_num_*`, `art_weather_*`
