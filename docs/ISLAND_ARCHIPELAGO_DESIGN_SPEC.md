# Spesifikasi Resmi Desain Peta Kepulauan 2.5D Flat-Vector HaloHanzi (HSK 1–6)

Dokumen ini mengunci standar desain visual & teknis **Peta Kepulauan 2.5D Flat-Vector Native Jetpack Compose** yang telah disetujui Fidel untuk digunakan oleh `designer`, `dev1`, dan `dev2` saat memperluas kurikulum ke HSK 5, HSK 6, maupun tema bab baru.

---

## 1. Arsitektur & Komponen Utama
- **Implementasi Native 60fps (Zero Raster Seams, Zero AI Slop)**:
  - [IslandWorldMapComponents.kt](file:///mnt/c/Users/Pongo/AndroidStudioProjects/ChineseLearning/app/src/main/java/com/example/chineselearning/ui/components/IslandWorldMapComponents.kt)
  - [HomeScreen.kt](file:///mnt/c/Users/Pongo/AndroidStudioProjects/ChineseLearning/app/src/main/java/com/example/chineselearning/ui/screens/HomeScreen.kt)
- **Elemen UI yang Dikunci (WAJIB DIPERTAHANKAN)**:
  1. **Top Bar HaloHanzi**: 2 pil putih melayang di atas peta — pil pemilih `HSK 1–6` di kiri (badge hijau hutan `ForestBanner`) & pil `Streak | Skor` di kanan.
  2. **Era Chapter Banner**: Banner gradien unik sesuai palet bioma tiap bab (`ERA I–VI · Bab X · Nama Pulau`) tepat di atas kepulauan bab.
  3. **Bottom Navigation Bar**: [HaloHanziNavBar.kt](file:///mnt/c/Users/Pongo/AndroidStudioProjects/ChineseLearning/app/src/main/java/com/example/chineselearning/ui/components/HaloHanziNavBar.kt) **JANGAN DIUBAH** dan **JANGAN** menambah kartu bab melayang di atas navbar (biarkan peta mengalir lega sampai tepat di atas navbar).

---

## 2. Aturan Desain Pulau, Jalur & Tombol Stage
1. **Tombol Stage Heksagon (`HexagonStageNode`)**:
   - Bentuk heksagon membulat (`RoundedHexagonShape`) duduk langsung di atas jalur berliku.
   - **Stage Selesai**: Pinggiran **Emas Terang Mengkilap** (`#FFE57F` → `#FFC107` → `#E89B00`) + isi krem hangat + centang ungu `✓` pada pill putih di bawah heksagon.
   - **Stage Aktif**: Pinggiran putih tebal + aksen warna Era + balon gelap **`"Mulai!"`** di atas heksagon.
   - **Stage Terkunci**: Pinggiran putih + isi abu lembut + ikon gembok.
   - **Checkpoint Akhir Bab (Rule 19)**: 1 node `CHEST` (`Review & Checkpoint Bab X`) di akhir bab, **ZERO `REST_AREA`**.

2. **6 Bentuk Siluet & Formasi Kepulauan Bervariasi (`IslandCoastShape` & `layoutStyle`)**:
   - Setiap bab wajib bervariasi bentuk daratannya (tidak monoton oval sama): `CLASSIC_ROUND`, `CRESCENT_COVE`, `STAR_PENINSULA`, `DIAGONAL_RIDGE`, `FJORD_BAY`, `TWIN_LOBED` yang dipadukan dalam 6 formasi kepulauan (`CLASSIC_ARCHIPELAGO`, `STEPPING_CHAIN`, `GRAND_FJORD_CONTINENT`, `TWIN_CRESCENT_ATOLL`, `STAR_PENINSULA_CLUSTER`, `DIAGONAL_ISLAND_HOP`).

3. **Palet Warna Bioma Kontras Per Bab**:
   - Tidak boleh memakai satu warna hijau monoton untuk semua bab. Setiap bab wajib memakai `BiomeSwatch` yang kontras sesuai tema pulaunya (contoh: rumput embun pagi, padang mint, giok bambu, pasir pantai emas, kebun buah/tomat tanah merah, gandum kuning, taman sakura pink, pulau pinus bersalju, gurun Sphinx, kota jam tembaga, lab es kuantum, stasiun neon ungu, istana awan giok/emas).

4. **Aturan Ketat Penempatan Aset (`IslandBody.pointInside` + `safeIslandPoint`)**:
   - **Semua aset darat** (rumah, kabin, gubuk, pohon, semak, bunga, pagar, menara, piramida, lampu jalan, rambu) **WAJIB** dihitung dari `IslandBody.pointInside(angleDeg, radiusFrac <= 0.62)` + jarak aman dari `nodePoints` sehingga **100% menapak di atas daratan pulau** (nol aset mengambang di laut & nol tumpang tindih tombol).
   - **Kepadatan Aset**: ~22–28 aset berlapis per bab (landmark utama 2.5D 2-sisi terang-bayangan + mikro-aset: semak berbunga, jamur, batu, lampu jalan, burung camar, awan tipis, perahu layar, & animasi 60fps ringan pada kincir angin/roda gigi/asap/perahu).

5. **Aturan Mutual Exclusion Jalan Krem vs Jembatan & Pintu Masuk Bab Pertama**:
   - **Segmen di atas daratan**: HANYA gambar **jalan krem bergaris putus-putus** (nol jembatan).
   - **Segmen melintasi air laut terbuka (`isCrossingOpenWater`)**: HANYA gambar **jembatan kayu** atau **batu pijakan** (hilangkan jalan krem di bawahnya!).
   - **Bab pertama di setiap HSK (`!hasPreviousChapter`: Bab 1, 17, 31, 56, 106, 186)**: **ZERO jalan/jembatan masuk di atas Stage 1** — peta dimulai bersih langsung dari tombol Stage 1 sebagai dunia pertama!

---

## 3. Panduan Perluasan HSK 5 & HSK 6 untuk `designer`
Saat menambahkan bab baru di HSK 5 (`unit_106`–`unit_185`) dan HSK 6 (`unit_186`–`unit_275`):
1. Daftarkan nama pulau unik bab baru di `IslandWorldRegistry.curatedIslandNames` (mengacu ke Master Plan 275 Pulau).
2. Pastikan tiap bab mendapatkan kombinasi unik dari **BiomeSwatch** (Era V Futuristik / Era VI Mitologi & Kosmos), **IslandCoastShape** (`unitNumber % 6`), dan **Landmark Tematik** (kubah kaca, menara neon, panel surya, landasan roket, pagoda giok, kristal kosmik, pelangi/bintang, dll).
3. Pastikan kepatuhan **Rule 15** (zero nama kompetitor/referensi) dan verifikasi `gradlew.bat compileDebugKotlin testDebugUnitTest assembleDebug` hingga `BUILD SUCCESSFUL`.
