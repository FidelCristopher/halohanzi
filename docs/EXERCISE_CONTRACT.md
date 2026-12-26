# HALOHANZI EXERCISE DATA CONTRACT
(Standard Specification for All Stage Exercises)

Whenever the user prompts with:
"Ini soal untuk stage [X] part [Y], sesuaikan dengan template kontrak dan kerjakan di file Part[Y].kt"
Follow these strict rules without deviation:

## 1. ID Naming Formula
- Part 1: `u{unit}_p1_q{number}` (e.g. `u1_p1_q1`, `u1_p1_q2`)
- Part 2: `u{unit}_p2_q{number}` (e.g. `u1_p2_q1`, `u1_p2_q2`)
- Part 3: `u{unit}_p3_q{number}` (e.g. `u1_p3_q1`, `u1_p3_q2`)

## 2. Exercise Types & Data Formats (from Models.kt)
- `ExerciseType.PICTURE_CHOICE`: 4 options in `pictureOptions = listOf(PictureOption(..., iconRes = R.drawable.ic_..., isCorrect = ...))`
- `ExerciseType.SENTENCE_BUILDER`: 
  - `wordChips`: MUST format as `"Hanzi:Pinyin"` (e.g. `"我:wǒ"`, `"叫:jiào"`)
  - `correctAnswer`: Comma-separated without spaces (e.g. `"我,叫"`)
- `ExerciseType.MATCH_PAIRS`: 4 pairs in `matchPairs = listOf(MatchPairItem(..., hanzi, pinyin, translation))`
- `ExerciseType.FILL_BLANK`: `sentenceWithBlank`, `wordChips`, `correctAnswer`
- `ExerciseType.PINYIN_KEYBOARD`: `targetHanzi`, `targetPinyin`, `correctAnswer`
- `audioToSpeak`: Pure Hanzi text string for TTS engine.

## 3. File & Variable Naming
- Part 1: File `Stage{X}Part1Data.kt` -> Variable `val stage{X}Part1Exercises = listOf<Exercise>(...)`
- Part 2: File `Stage{X}Part2Data.kt` -> Variable `val stage{X}Part2Exercises = listOf<Exercise>(...)`
- Part 3: File `Stage{X}Part3Data.kt` -> Variable `val stage{X}Part3Exercises = listOf<Exercise>(...)`
Package: `package com.example.chineselearning.data.repository`
Imports: `import com.example.chineselearning.data.model.*` and `import com.example.chineselearning.R`

---

## 4. STRICT HANZI & PINYIN ALIGNMENT (TOKEN-TO-TOKEN SYMMETRY FOR PROMPTS & OPTIONS)
**CRITICAL**: Hanzi characters and Pinyin tokens MUST align 1-to-1 in token count and spacing across BOTH question prompts AND multiple-choice option cards (`options` containing `\n`).

### 4.1. Question Prompts (`targetHanzi` & `targetPinyin`)
- **Rule**: Every space-separated token in `targetPinyin` MUST map to exactly ONE corresponding space-separated token in `targetHanzi`. Trailing punctuation MUST be bound directly to the word token without space.
  - ❌ **BAD:**
    `targetPinyin = "Nǐhǎo wǒ jiào Bùdí"` (4 tokens)
    `targetHanzi  = "你好，我 叫 布迪 。"` (4 tokens, but `你好，我` is clumped and `。` is an orphan!)
  - ✅ **GOOD:**
    `targetPinyin = "Nǐhǎo wǒ jiào Bùdí"` (4 tokens)
    `targetHanzi  = "你好， 我 叫 布迪。"` (4 tokens: `你好，`, `我`, `叫`, `布迪。`)

### 4.2. Multiple-Choice Option Cards (`options = listOf("pinyin\nhanzi", ...)`)
- **Rule**: In `options` containing a pinyin line and a hanzi line (`"pinyin\nhanzi"`), the pinyin tokens MUST match the Hanzi tokens 1-to-1 in token count!
  - ❌ **BAD (Artificial Spaces & Mismatched Tokens):**
    `"WángFēi nǐhǎo\n王 飞 ， 你 好 。"` (2 pinyin tokens vs 5 hanzi tokens -> horribly misaligned!)
    `"Wǒ jiào Bùdí\n我 叫 布迪 。"` (3 pinyin tokens vs 4 hanzi tokens -> misaligned!)
  - ✅ **GOOD (1-to-1 Token Symmetry & Bound Punctuation):**
    `"Nǐhǎo Bùdí\n你好， 布迪。"` (2 tokens: `Nǐhǎo` <-> `你好，`, `Bùdí` <-> `布迪。`)
    `"WángFēi nǐhǎo\n王飞， 你好。"` (2 tokens: `WángFēi` <-> `王飞，`, `nǐhǎo` <-> `你好。`)
    `"Wǒ jiào Bùdí\n我 叫 布迪。"` (3 tokens: `Wǒ` <-> `我`, `jiào` <-> `叫`, `Bùdí` <-> `布迪。`)
- **UI Requirement**: The UI in `LessonExerciseScreen.kt` MUST render option cards using `AlignedHanziPinyinText` (Ruby flow layout) so each word token has its pinyin centered directly above its Hanzi. Never render as unaligned plain multi-line `Text`.

---

## 5. UNDERLINE & SLOT CONSISTENCY (NO ORPHAN BLANKS & NO STRIKE-THROUGH UNDERLINES)
- **Rule 1 (No Orphan Blanks)**: The number of blank slots (`________`) in `sentenceWithBlank` MUST EXACTLY match the number of selections expected from the user.
- **Rule 2 (Underline Parking)**: Underlines in `SENTENCE_BUILDER` and full-sentence drop zones MUST ALWAYS be positioned directly and solely beneath each chip (using per-chip/per-slot underline layout). Underlines must NEVER be rendered as fixed background lines that slice through the middle of chips.
- **Rule 3 (Dynamic Slot Rendering - 5+ Words)**: In `SENTENCE_BUILDER`, slot rendering MUST dynamically loop through all expected slots (`0 until expectedSlots`). NEVER hardcode a maximum of 4 slots; exercises with 5, 6, or 7+ words (e.g. `u2_s5_p2_q5`, `u2_s5_p2_q2`) must render all slots seamlessly without truncation.
- **Rule 4 (Mid-Sentence Fixed Words)**: Fixed words that appear in the middle of a sentence (e.g. `们` in `我们是邻居`, `你的` in `我是你的老板`, `我们的` in `那是我们的邻居`) MUST be positioned as mid-sentence fixed elements between slots. NEVER displace mid-sentence words into `staticTrailingText` or `staticLeadingText` inappropriately.

---

## 6. PINYIN KEYBOARD GENERIC ARCHITECTURE (ZERO BLANK SCREENS)
- **Rule**: Every `ExerciseType.PINYIN_KEYBOARD` exercise MUST use a generic modular layout fallback. It MUST dynamically render:
  1. Target translation at the top (if present).
  2. Audio speaker button (if `audioToSpeak` is present).
  3. Interactive sentence where the missing word token is replaced by the interactive typing slot with animated cursor, while all other words display their Pinyin centered above Hanzi.
  4. On-screen Pinyin keyboard at the bottom.
- **NEVER** use hardcoded `if (exercise.id == ...)` without a universal `else` fallback that renders the prompt for new exercises.

---

## 7. MATCH PAIRS CONCISENESS & SCALING
- **Rule 1 (Concise Definitions)**: Indonesian translation labels in `matchPairs` MUST be concise (e.g. `们` -> `"akhiran jamak (orang)"`, NOT lengthy multi-line dictionary paragraphs).
- **Rule 2 (Responsive Auto-Scaling)**: Card text must dynamically scale font size (`12sp` - `17sp`) and adjust line height based on character length so no text is ever clipped.

---

## 8. ILLUSTRATION UNIQUENESS & SEMANTIC ACCURACY (NO DUPLICATES / NO LAZY REUSE)
**CRITICAL**: In `ExerciseType.PICTURE_CHOICE`, all 4 options MUST have distinct, non-duplicate illustration drawables (`iconRes`).
- **Rule 1 (Zero Duplicates)**: No two options in the same exercise may share the same `iconRes`.
  - ❌ **BAD**: "bos" and "guru" both using `R.drawable.ic_teacher`, or "rekan kerja" and "teman sekolah" both using `R.drawable.ic_classmates`.
  - ✅ **GOOD**: 
    - "bos": `R.drawable.ic_boss` (gambar eksekutif / kantor)
    - "guru": `R.drawable.ic_teacher` (gambar guru / papan tulis)
    - "rekan kerja, kolega": `R.drawable.ic_colleagues` (gambar rekan kerja dewasa di kantor)
    - "teman sekolah": `R.drawable.ic_classmates` (gambar murid sekolah berseragam)
- **Rule 2 (Semantic Matching)**: The illustration MUST accurately represent the meaning of the Indonesian label (e.g. "rekan kerja" MUST NOT be depicted as elementary school children in uniform).

---

## 9. AUTONOMOUS NON-STOP TWO-WAY PIPELINE PROTOCOL (ZERO WAITING / PARALLEL WORKFLOW)

### 9.1. Dev 1 Continuous Pipeline:
- Setiap kali Dev 1 selesai menambahkan dan mengerjakan seluruh stage dan pertanyaan dalam **1 Bab**:
  1. Dev 1 commit di branch `feat/belajar-page` (`halohanzi-part1`).
  2. Dev 1 kirim notifikasi ke QA untuk audit:
     ```bash
     notify-role qa "Dev 1 selesai Bab X commit [hash]. Mohon audit kontrak & build."
     ```
  3. **DI WAKTU YANG BERSAMAAN (TANPA MENUNGGU QA SELESAI)**:
     Dev 1 **langsung lanjut mengerjakan Bab berikutnya (Bab X+1)** secara kontinu sampai seluruh 16 Bab New HSK 1 tuntas!

### 9.2. QA Autonomous Audit & Dispatch to Designer:
1. QA melakukan audit kontrak (simetri token pinyin-hanzi, slot garis bawah, clean code, no clipped images, dsb) dan test build (`compileDebugKotlin`).
2. Setelah kode lolos audit, QA **melempar tugas ke Designer** untuk mendesain atau mempercantik aset gambar/vektor di semua opsi pilihan agar tidak AI slop dan memiliki semantik yang tepat:
   ```bash
   notify-role designer "QA PASS KODE Bab X: Tolong review & perbaiki seluruh gambar pilihan (PICTURE_CHOICE) di Bab X agar anti-slop, semantik tepat, dan tidak terpotong."
   ```

### 9.3. Designer Continuous Asset Pipeline:
1. Designer membuat / memperbarui VectorDrawable di `res/drawable/ic_*.xml` (`halohanzi-assets`) sesuai tema kosakata.
2. Memastikan seluruh vektor memiliki `viewportWidth`/`viewportHeight` dan `pathData` yang proporsional sehingga tidak terpotong saat dirender.
3. Designer commit dan kirim kembali ke QA:
   ```bash
   notify-role qa "Designer selesai perbaiki aset Bab X commit [hash]. Mohon dicek visual & cropping."
   ```

### 9.4. QA Visual Verification & Merge:
1. QA menguji visual di emulator, memastikan tidak ada gambar pilihan yang terpotong.
2. QA merge ke `main`, build APK, dan update emulator.
3. Fidel dapat menginspeksi di sela-sela merge. AI terus berputar secara paralel tanpa henti.

---

## 10. MANDAT LATAR PUTIH BERSIH UNTUK SOAL LISTENING (ZERO BACKGROUND ILLUSTRATION & ZERO SILHOUETTES ON LISTENING EXERCISES)
**CRITICAL**: Seluruh soal latihan mendengar (*listening*) dengan judul `"Apa yang Anda dengar?"` (atau varian listening sentence builder):
- **Rule 1 (Zero Background Illustration)**: `illustrationRes` **WAJIB bernilai `0`** (tidak boleh menggunakan gambar ilustrasi latar belakang seperti gambar foto/ilustrasi adegan). Seluruh soal mendengar harus murni menguji kemampuan pendengaran siswa tanpa bantuan/distraksi visual gambar adegan.
- **Rule 2 (Zero Silhouettes & Pure White Canvas)**: Kontainer kartu latihan listening (`ImmersiveSentenceBuilder`) **WAJIB menggunakan latar belakang putih murni bersih (`Color.White`)** dengan border halus (`Color(0xFFF1F5F9)`). **DILARANG** menampilkan bayangan/siluet orang (`ic_person_murid` alpha) maupun gradien abu-abu gelap yang mengotori area baca kata.
- **Rule 3 (Auditory Focus & High Legibility)**: Area kartu harus bersih agar fokus siswa terpusat pada tombol pemutar audio (`ttsManager`), slot garis bawah (*underline slots*), dan deretan chip Hanzi-Pinyin tanpa distraksi elemen visual latar belakang.
- **Rule 4 (Automated Audit Rule)**: Setiap unit test verifikasi kurikulum (`ExampleUnitTest.kt`) wajib mengaudit bahwa tidak ada satu pun soal dengan `title == "Apa yang Anda dengar?"` yang memiliki `illustrationRes != 0`.

---

## 11. MANDAT GAMBAR PILIHAN BEBAS TERPOTONG (UNCLIPPED OPTION IMAGES MANDATE & FIT INSIDE SAFE AREA)
**CRITICAL**: Seluruh gambar atau ilustrasi pada kartu opsi pilihan (`ExerciseType.PICTURE_CHOICE`, `IMAGE_CHOICE`, atau varian kartu opsi bervektor/bergambar lainnya):
- **Rule 1 (Mandatory ContentScale.Fit)**: Komponen render gambar opsi visual di UI (`LessonExerciseScreen.kt`) **WAJIB menggunakan `ContentScale.Fit`**. DILARANG KERAS menggunakan `ContentScale.Crop` yang memangkas/memotong ujung atas, bawah, atau samping gambar/vektor.
- **Rule 2 (Mandatory Safe Padding)**: Kontainer gambar opsi wajib memiliki *internal padding* yang cukup (minimal `12.dp` s/d `16.dp` horizontal, `8.dp` s/d `12.dp` vertical) sehingga aset visual bernapas lega dan tidak pernah terbentur atau terpotong oleh batas kartu (`Card`).
- **Rule 3 (No Artificial Box Clipping)**: Kontainer `Box` pembungkus gambar tidak boleh diberi `.clip()` tambahan yang memotong bagian bawah/atas aset.
- **Rule 4 (Vector Viewport Integrity)**: Designer wajib memastikan `android:viewportWidth` dan `android:viewportHeight` pada XML VectorDrawable mencakup keseluruhan bounding box elemen path tanpa ada titik koordinat yang keluar dari batas viewport.

---

## 12. MANDAT KODE BERSIH & MAINTAINABILITY (ZERO DEAD COMMENTS, ZERO UNUSED ICONS & PURE MAINTAINABLE CODE)
**CRITICAL**: Dalam setiap audit kode oleh QA:
- **Rule 1 (Zero Cluttered Comments)**: Hapus seluruh komentar usang, komentar debug sementara, instruksi prompt lawas, atau komentar placeholder yang tidak memberikan nilai dokumentasi arsitektur.
- **Rule 2 (Zero Unused Icons & Imports)**: Hapus import dan referensi drawable/ikon yang sudah tidak terpakai atau digantikan.
- **Rule 3 (Maintainable & Self-Documenting Structure)**: Kode harus rapi, modular, mengikuti kaidah Clean Architecture & Kotlin idiomatis agar mudah dirawat dan dikembangkan jangka panjang.

---

## 13. MANDAT KORELASI SEMANTIK ILUSTRASI PILIHAN (ZERO PLACEHOLDER COINS & STRICT SEMANTIC ACCURACY MANDATE)
**CRITICAL**: Seluruh gambar atau ilustrasi pada kartu opsi bergambar (`PictureOption` / `ExerciseType.PICTURE_CHOICE`):
- **Rule 1 (Zero Fallback / Generic Placeholder Icons Across ALL Options)**: **DILARANG KERAS** menggunakan `ic_coin`, `ic_target`, `ic_book`, `ic_crown`, `ic_cap`, `ic_dumbbell`, `ic_snail`, `ic_rocket`, `ic_gas_station`, atau ikon placeholder generik lainnya pada `PictureOption`—baik pada kartu jawaban benar maupun kartu pengecoh (distractor)—jika opsi tersebut tidak memiliki arti semantik yang secara harfiah cocok dengan ikon tersebut. Ikon target, mahkota, dan buku dilarang keras dijadikan *dumping ground* pengisi opsi kosong!
- **Rule 2 (Strict 1:1 Semantic Correlation for Correct & Distractor Cards)**: Setiap gambar ilustrasi pada seluruh 4 kartu opsi di `PictureOption` WAJIB relevan secara semantik 1:1 dengan label keterangannya. Contoh:
  - Opsi "makan" -> WAJIB `ic_action_eat`, BUKAN `ic_book` atau `ic_coin`!
  - Opsi "minum" -> WAJIB `ic_action_drink`, BUKAN `ic_crown`!
  - Opsi "tidur" -> WAJIB `ic_action_sleep`, BUKAN `ic_crown` atau `ic_book`!
  - Opsi "rumah" -> WAJIB `ic_fam_home`, BUKAN `ic_people_group` atau `ic_crown`!
  - Opsi "meja" / "kursi" -> WAJIB `ic_fam_table` / `ic_fam_chair`, BUKAN `ic_target` atau `ic_crown`!
  - Opsi "jam" -> WAJIB `ic_clock_analog`, BUKAN `ic_story_timer` atau `ic_crown`!
  - Opsi "mobil" / "pesawat" / "kereta" -> WAJIB `ic_trans_car` / `ic_trans_airplane` / `ic_trans_train`!
  - Opsi "sekolah" / "universitas" -> WAJIB `ic_edu_school` / `ic_edu_university`, BUKAN `ic_cap`!
  - Opsi "menjual" -> WAJIB `ic_price_tag` atau `ic_shop_goods`, BUKAN `ic_target`!
- **Rule 3 (Zero Emoji Mandate in PictureOption)**: Parameter `emoji` pada konstruktor `PictureOption` WAJIB berupa string kosong `""`. Dilarang menaruh emoji mentah di opsi gambar karena visual sepenuhnya disajikan oleh VectorDrawable XML berkualitas tinggi.
- **Rule 4 (Zero AI Slop & Mandatory Vector-Designer Skill)**: Designer WAJIB memanfaatkan skill `vector-designer` dan `antislop-ui` yang telah terpasang di rolenya. Seluruh aset harus berupa VectorDrawable XML Android murni (`res/drawable/ic_*.xml`), handcrafted, kurva presisi, palet warna harmonis, viewport proporsional, dan bebas dari artefak slop.
- **Rule 5 (Per-Chapter Handover to Designer & Staged QA Review)**: QA dan Designer memeriksa Bab 4 s/d Bab 16 per bab secara sekuensial. Setiap satu bab tuntas diperbaiki oleh Designer, langsung dikirim ke QA untuk diaudit dan diverifikasi di emulator, sementara Designer langsung melanjutkan bab berikutnya tanpa jeda.
- **Rule 6 (Automated Unit Test Enforcement)**: QA wajib menambahkan unit test otomatis di `ExampleUnitTest.kt` untuk memblokir keberadaan `ic_coin`, `ic_target`, `ic_crown`, `ic_book`, `ic_cap`, dan emoji mentah pada opsi yang tidak relevan secara semantik.

---

## 14. MANDAT ILUSTRASI KARTUN 2D EKSPRESIF UNTUK KARTU OPSI BERGAMBAR (ANTI-PLAIN CARTOON ILLUSTRATION MANDATE & HELLOCHINESE/DUOLINGO ART STANDARD)
**CRITICAL**: Seluruh gambar atau ilustrasi pada kartu opsi bergambar (`PictureOption` / `ExerciseType.PICTURE_CHOICE`):
- **Rule 1 (Anti-Plain Aesthetic Mandate)**:
  - Dilarang keras menggunakan ikon vektor geometris datar (*flat vector glyphs*) yang kaku, dingin, atau minimalis seperti ikon sistem teknis pada kartu pilihan kosakata bergambar.
  - Kartu pilihan soal bergambar WAJIB menggunakan **Ilustrasi Kartun 2D Karakter Penuh Jiwa & Kepribadian** (*Personality-Driven 2D Cartoon Illustrations*) yang hidup, hangat, dan ekspresif mengikuti standar visual kurikulum global modern (*HelloChinese* & *Duolingo*).
- **Rule 2 (Format & Konvensi Penamaan Aset `art_*`)**:
  - Seluruh aset ilustrasi kartun berformat **Lossless WebP** beresolusi tinggi (512x512 piksel, rasio 1:1) disimpan di direktori `app/src/main/res/drawable/` dengan prefix penamaan resmi **`art_<category>_<name>.webp`**.
  - Contoh penamaan:
    - Keluarga: `art_fam_grandfather.webp` (Kakek), `art_fam_grandmother.webp` (Nenek), `art_fam_home.webp` (Rumah), `art_child_boy.webp` (Anak laki-laki), `art_child_girl.webp` (Anak perempuan).
    - Profesi: `art_person_guru.webp` (Guru), `art_person_murid.webp` (Murid), `art_person_dokter.webp` (Dokter).
    - Makanan & Aksi: `art_food_baozi.webp` (Baozi), `art_food_tea.webp` (Teh), `art_action_run.webp` (Berlari).
- **Rule 3 (Karakteristik Visual, Emosi & Gestur Interaktif)**:
  - **Karakter Manusia / Profesi**: Wajib memiliki proporsi semi-chibi yang menggemaskan, ekspresi wajah ceria (*welcoming smile*), mata berbinar ramah, pipi merona sehat, rambut tertata berkarakter, pakaian kasual detail/bertekstur, dan gestur tubuh interaktif (misal: melambaikan tangan menyapa, mengacungkan jempol gembira, memegang tongkat jalan, atau memegang cangkir teh).
  - **Objek / Benda / Bangunan**: Memiliki detail arsitektur kartun yang hangat (misal: rumah beratap terakota, cerobong asap mengepulkan bentuk hati cinta, jendela berpot bunga warna-warni, jalan setapak batu), bukan sekadar kotak siluet datar.
- **Rule 4 (Latar Belakang Terisolasi Bersih & Safe Padding Mandate)**:
  - Ilustrasi kartun wajib memiliki **latar belakang putih murni terisolasi (*isolated pure white background*) atau transparan (*alpha channel*)**. Dilarang menggunakan latar pemandangan penuh yang bertabrakan dengan kontainer kartu.
  - Sesuai **Rule 11**: Seluruh ilustrasi wajib memiliki *internal safe margin* minimal 10% (32px dari batas kanvas 512x512) sehingga ketika dirender dengan `ContentScale.Fit`, seluruh ujung kepala, telinga, rambut, tongkat, dan kaki bernapas lega dan **tidak pernah terpotong oleh batas kartu (`Card`)**.
- **Rule 5 (Zero Emoji & Strict Semantic Harmony)**:
  - Nilai parameter `PictureOption.emoji` tetap **WAJIB string kosong `""`**.
  - Setiap kartu opsi bergambar wajib memiliki korelasi semantik harfiah 1:1 antara gambar kartun, label Indonesia, Hanzi, dan Pinyin.
- **Rule 6 (Automated QA Audit & Production Verification)**:
  - Dalam setiap audit tahap rilis, QA wajib memverifikasi tampilan kartu pilihan gambar langsung di emulator Android untuk memastikan seluruh opsi tampil hidup, ceria, memiliki kepribadian, tidak *plain*, dan tidak terpotong.

---

## 15. MANDAT KODE ORISINAL & BERSIH (ZERO COMPETITOR / REFERENCE NAMING MANDATE)
**CRITICAL**: Seluruh source code, komentar, nama function, nama class, nama file, maupun dokumentasi kode **WAJIB 100% bersih dan orisinal**:
- **Rule 1 (Zero Competitor/Reference Identifiers)**: **DILARANG KERAS** menambahkan komentar, nama function, nama composable, nama variabel, atau nama file yang mengandung kata terkait aplikasi referensi/kompetitor (seperti `HelloChinese`, `ChineseLearning`, `Duolingo`, `soal-kelima.jpeg`, dll.).
  - *Pengecualian teknis*: `package com.example.chineselearning` yang sudah menjadi Android applicationId/package root proyek tidak boleh diubah agar tidak mematahkan build/instalasi.
- **Rule 2 (Clean Self-Developed Naming)**: Semua komponen baru, fungsi animasi, dan komentar arsitektur wajib memakai penamaan produk sendiri (`HaloHanzi` atau istilah domain murni seperti `StageTransition`, `ExerciseProgressBar`, `AnswerFeedbackBanner`).
- **Rule 3 (Audit Enforcement)**: Setiap commit dari `dev1`, `dev2`, dan `designer` wajib diaudit QA agar bebas dari komentar/nama function yang menyebut aplikasi referensi.

---

## 16. MANDAT PRESISI HANZI-PINYIN CHIP & PROMPT ALIGNMENT (ZERO TRUNCATION & EXACT CENTERING)
**CRITICAL**: Seluruh tampilan pasangan Hanzi dan Pinyin pada `SentenceBuilderExercise`, `LessonExerciseScreen`, dan komponen latihan lainnya:
- **Rule 1 (Zero Chip Truncation — FlowRow / Dynamic Width)**: Chip `wordChips` (termasuk kata 2, 3, atau 4 karakter Hanzi maupun tanda baca) **DILARANG KERAS** terpotong secara horizontal atau terlipat vertikal ke baris tersembunyi (seperti kasus `好吃。` terpotong menjadi `好` dengan pinyin `hǎochī.`). Wajib menggunakan layout adaptif (`FlowRow` / `wrapContentWidth` + `widthIn(min = ...)` + auto-scaling font + `softWrap = false` dengan lebar cukup) agar 100% karakter Hanzi dan Pinyin selalu tampil utuh!
- **Rule 2 (Clean Chip Punctuation)**: Chip kata pada `SENTENCE_BUILDER` sebaiknya bersih dari tanda baca berlebih yang tidak konsisten, atau jika memakai tanda baca wajib tampil utuh dan serasi antara Hanzi dan Pinyin.
- **Rule 3 (Exact Centered Pinyin-Hanzi Alignment)**: Pada prompt `PICTURE_CHOICE` (misal `āyí` di atas `阿姨`) dan seluruh kartu soal/opsi, kontainer `Column` Pinyin + Hanzi **WAJIB** menggunakan `horizontalAlignment = Alignment.CenterHorizontally` dan `textAlign = TextAlign.Center` sehingga Pinyin selalu presisi tepat di tengah atas karakter Hanzi, tidak pernah rata kiri atau bergeser.
- **Rule 4 (Automated Regression Test)**: Wajib ada unit test di `ExampleUnitTest.kt` yang memverifikasi kesesuaian pasangan Hanzi-Pinyin pada `wordChips` dan `options` di seluruh bab agar tidak pernah lolos lagi.

---

## 17. MANDAT KONSISTENSI BASELINE UNDERLINE FILL-IN-THE-BLANK (UNIFORM SLOT ALIGNMENT)
**CRITICAL**: Pada seluruh tampilan soal `FILL_BLANK` / `SENTENCE_BUILDER` (*"Lengkapi terjemahan"*, *"Susun kalimat"*, dsb.) di seluruh bab:
- **Rule 1 (Identical Underline Baseline)**: Garis bawah (*underline*) pada seluruh slot isian — baik slot yang **sudah terisi chip** maupun slot yang **masih kosong** — **WAJIB sejajar persis pada baseline horizontal Y yang sama** (toleransi 0dp). Dilarang keras ada garis underline yang lebih turun atau lebih naik dibandingkan slot sebelahnya.
- **Rule 2 (Fixed Uniform Slot Height & Bottom Alignment)**: Seluruh item dalam baris kalimat `FlowRow` (teks statis Hanzi+Pinyin, slot terisi, slot kosong, maupun tanda baca seperti `。`/`？`) wajib menggunakan kontainer dengan tinggi seragam yang identik (misal `height(76.dp)`) dan alignment bawah (`Arrangement.Bottom` / `Alignment.Bottom`) sehingga seluruh garis underline dan teks Hanzi duduk rapi pada satu garis lurus.
- **Rule 3 (QA Visual & Code Audit)**: Setiap perubahan pada `SentenceBuilderExercise.kt` atau `LessonExerciseScreen.kt` wajib diverifikasi QA untuk menjamin zero pergeseran baseline underline.

---

## 18. MANDAT TRANSISI FEEDBACK JAWABAN BEBAS FLASH MERAH (ZERO FALSE-WRONG FLASH)
**CRITICAL**: Ketika pengguna menjawab **BENAR** dan menekan tombol **LANJUTKAN** (baik pindah ke soal berikutnya maupun menyelesaikan stage/bab):
- **Rule 1 (Zero Red/Error Flash on Exit)**: Panel feedback / banner hasil jawaban **DILARANG KERAS** berkedip merah atau menampilkan status "Salah/Kurang tepat" sekilas saat animasi keluar (`AnimatedVisibility` / `AnimatedContent`) berjalan.
- **Rule 2 (Sticky Display State During Dismissal)**: State warna/teks feedback (`lastFeedbackWasCorrect` / snapshot feedback) tidak boleh di-reset ke `false` sebelum panel feedback selesai ditutup; hanya boleh diperbarui saat `isSubmitted` berubah dari `false -> true`.
- **Rule 3 (Atomic Question Advance)**: Reset state soal berikutnya harus aman dari race condition recomposition saat animasi transisi berlangsung.

---

## 19. MANDAT NODE AKHIR BAB BEBAS DUPLIKASI (DISTINCT CHAPTER REVIEW — NO DUPLICATE CHECKPOINT/REST AREA)
**CRITICAL**: Pada Learning Path setiap bab (HSK 1–6):
- **Rule 1 (Zero Duplicate End-of-Chapter Nodes)**: **DILARANG** menampilkan dua node akhir bab (`Checkpoint Peti` / `CHEST` dan `Rest area` / `REST_AREA`) yang sama-sama membuka materi/stage yang identik (seperti sama-sama membuka Stage 1).
- **Rule 2 (Comprehensive All-Stage Chapter Review)**: Pilih satu node akhir bab yang jelas (pertahankan **Checkpoint / Review Bab** dan hilangkan duplikat `REST_AREA` yang isinya sama), dan jadikan node **Checkpoint** tersebut sebagai **Review Komprehensif seluruh Stage pada bab itu** (mengambil campuran soal secara merata dari seluruh Stage 1–5 dalam bab tersebut, bukan mengulang Stage 1 saja).
- **Rule 3 (Unit Test Verification)**: Wajib ada unit test di `ExampleUnitTest.kt` yang memastikan generator Review Bab mengambil soal lintas seluruh stage di bab tersebut.

---

## 20. MANDAT URUTAN SCAFFOLDING PEDAGOGIS BERTAHAP (PROGRESSIVE DIFFICULTY ORDER)
**CRITICAL**: Dalam setiap Part pada seluruh Stage (HSK 1–6), urutan penyajian soal **WAJIB** mengikuti kurva pembelajaran bertahap (*Input → Pengenalan → Terbimbing → Produksi Aktif*), bukan langsung melompat dari pengenalan 1 kata ke terjemahan kalimat baku penuh:
- **Tier 1 (`PICTURE_CHOICE`)**: Pengenalan seluruh kosakata target baru terlebih dahulu.
- **Tier 2 (`MATCH_PAIRS`)**: Penguncian arti kosakata baru & kata pendukung dalam pasangan.
- **Tier 3 (`PINYIN_KEYBOARD`)**: Penguncian ejaan & bunyi Pinyin kosakata target.
- **Tier 4 (`SENTENCE_CHOICE`)**: Pemahaman kalimat reseptif (siswa melihat contoh kalimat Mandarin utuh yang benar).
- **Tier 5 (`FILL_BLANK`)**: Produksi terbimbing (mengisi 1 kata kosong di dalam kalimat Mandarin yang sudah jadi).
- **Tier 6 (`SENTENCE_BUILDER` Listening — *"Apa yang Anda dengar?"*)**: Produksi terbimbing berbasis audio Mandarin.
- **Tier 7 (`SENTENCE_BUILDER` Translation)**: Produksi aktif penuh (menyusun kalimat Mandarin dari Bahasa Indonesia) di bagian paling akhir Part.
- **Penegakan Otomatis & Unit Test**: `Lesson.getExercisesForPart(part)` secara otomatis menormalkan urutan melalui `orderedPedagogically()` (stabil per tier) dan diaudit lintas seluruh bab oleh `auditPedagogicalOrderingAcrossAllChapters()` di `ExampleUnitTest.kt`.

---

## 21. MANDAT ANTI-BOCOR JAWABAN `MATCH_PAIRS` (DERANGEMENT SHUFFLE) & SLOT KETIK AKTIF `PINYIN_KEYBOARD`
**CRITICAL**: Soal latihan tidak boleh membocorkan kunci jawaban secara visual maupun struktural sebelum siswa menekan **PERIKSA**, dan setiap ketikan keyboard wajib terlihat langsung:
- **Rule 1 (`MATCH_PAIRS` Deterministic Derangement Shuffle)**: Kolom kanan pada seluruh soal `ExerciseType.MATCH_PAIRS` di seluruh bab (HSK 1–6) **WAJIB** diacak melalui `derangeMatchPairs(pairs, exercise.id.hashCode())` sehingga **ZERO item di kolom kanan duduk tepat sejajar dengan pasangannya di kolom kiri** (`right[i].id != left[i].id` untuk semua indeks `i` ketika `pairs.size > 1`). Dilarang memakai `fixedOrder` hard-coded yang hanya mengenali Bab 1.
- **Rule 2 (`PINYIN_KEYBOARD` Visible Typing Slot & Zero Pinyin Leak)**: Pada soal `ExerciseType.PINYIN_KEYBOARD` (*"Ketik pinyin yang tepat"*), teks Pinyin target (termasuk versi bernada seperti `àiren` di atas `爱人`) **DILARANG** tampil sebelum siswa menekan **PERIKSA**. Posisi di atas Hanzi target wajib berupa slot ketikan interaktif (`typedPinyin` + garis bawah + kursor berkedip) yang menampilkan huruf yang sedang diketik secara langsung; pencocokan token `targetPinyin` terhadap `correctAnswer` wajib menormalkan tanda nada (*strip tone diacritics*, mis. `àiren` → `airen`) dengan fallback slot aktif yang terjamin.
- **Rule 3 (`PINYIN_KEYBOARD` Shuffled Keyboard Keys & Full Key Coverage)**: Urutan tombol `keyboardKeys` wajib diacak secara deterministik (`keyboardKeys.shuffled(Random(exercise.id.hashCode()))`) agar huruf jawaban tidak tersusun berurutan, dan seluruh huruf pada `keyboardKeys` wajib tampil lengkap tanpa terpotong.
- **Rule 4 (Automated Regression Test)**: Wajib ada unit test `auditMatchPairsDerangement()` dan verifikasi slot `PINYIN_KEYBOARD` di `ExampleUnitTest.kt` yang mengaudit seluruh soal `MATCH_PAIRS` & `PINYIN_KEYBOARD` lintas seluruh bab untuk menjamin 0 pasangan sejajar (`right[i].id != left[i].id`) dan 100% slot ketik aktif.

---

## 22. MANDAT LINTAS-BAHASA ANTI-SPOILER `SENTENCE_CHOICE` (CROSS-LANGUAGE TRANSLATION CHOICE)
**CRITICAL**: Pada seluruh soal `ExerciseType.SENTENCE_CHOICE` yang meminta terjemahan (*"Pilih terjemahan yang benar"*) di seluruh bab (HSK 1–6), bahasa **soal (prompt)** dan bahasa **pilihan jawaban (`options`)** **DILARANG SAMA**:
- **Rule 1 (Pilihan Mandarin → Prompt Wajib Bahasa Indonesia)**: Jika `options` berisi kalimat/karakter Mandarin (CJK `U+4E00..U+9FFF`), field `targetTranslation` (Bahasa Indonesia) **WAJIB** terisi dan UI (`LessonExerciseScreen.kt`) **WAJIB** menampilkan prompt Bahasa Indonesia (`TranslatableIndonesianSentence(targetTranslation)`), **BUKAN** menampilkan `targetHanzi`/`targetPinyin` yang membocorkan jawaban Mandarin.
- **Rule 2 (Pilihan Indonesia → Prompt Wajib Mandarin/Audio/Ilustrasi)**: Jika `options` berbahasa Indonesia (tidak mengandung CJK), soal wajib menampilkan prompt Mandarin (`targetHanzi` + `targetPinyin`), audio listening, atau ilustrasi.
- **Rule 3 (Deterministic Option Shuffle)**: Daftar pilihan `options` pada `SENTENCE_CHOICE` wajib diacak secara deterministik berdasarkan `exercise.id.hashCode()` saat dirender agar jawaban benar tidak selalu berada di urutan paling atas.
- **Rule 4 (Automated Regression Test)**: Wajib ada unit test `auditSentenceChoiceCrossLanguageContract()` di `ExampleUnitTest.kt` yang mengaudit seluruh soal `SENTENCE_CHOICE` lintas seluruh bab.






