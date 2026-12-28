# STORY_CONTRACT.md — Kontrak Data & Aturan QA Halaman Cerita (HaloHanzi)

Dokumen ini menjadi aturan baku permanen bagi **QA**, **Dev 1**, dan **Dev 2** setiap kali menambahkan batch cerita baru ke halaman **Cerita** (`MandarinBeanStoriesPart*.kt`).

---

## 1. Gerbang Deduplikasi QA (WAJIB Sebelum Development)
1. Sebelum membagi tugas ke Dev 1 & Dev 2, **QA wajib mengaudit seluruh folder cerita baru** terhadap seluruh cerita eksisting di `MandarinBeanStoriesPart*.kt` lintas **semua level HSK** (HSK 1–6).
2. Pengecekan wajib mencakup **judul Hanzi** (dinormalisasi tanpa tanda baca) dan **judul Inggris/Indonesia** — karena MandarinBean sering menerbitkan cerita yang sama di dua level HSK berbeda atau dengan terjemahan judul Inggris yang sedikit berbeda.
3. Jika ditemukan duplikat atau anomali folder (misal cover berada di urutan screenshot ke-2), QA wajib melaporkannya ke user terlebih dahulu sebelum mendelegasikan ke Dev 1 / Dev 2. Folder duplikat **wajib di-skip**.

---

## 2. Kontrak Data `Story`, `Sentence`, & `WordToken`
1. **Pinyin Lengkap 100% (Anti Hanzi Polos)**:
   - Setiap `Sentence.pinyin` **WAJIB** memuat pinyin lengkap untuk seluruh karakter Hanzi di `Sentence.hanzi` dengan tanda nada yang akurat.
   - `KaraokeSentenceCard.kt` wajib menampilkan pinyin di atas **setiap karakter Hanzi** saat mode Pinyin aktif — baik kata yang masuk `Sentence.tokens` maupun Hanzi di luar `Sentence.tokens` (melalui alignment `PinyinSyllableSplitter`).
2. **Integritas `WordToken` (Anti Token Yatim)**:
   - Setiap `WordToken.hanzi` di dalam `Sentence.tokens` **WAJIB** merupakan substring persis yang benar-benar ada di dalam `Sentence.hanzi`.
   - Dilarang memasukkan kosakata terkait yang bentuk Hanzi-nya berbeda dari teks kalimat (contoh terlarang: menaruh token `检查` padahal teks kalimat memakai `检修`).
   - `KaraokeSentenceCard.kt` tidak boleh menyisipkan token yatim yang merusak teks asli `Sentence.hanzi`.
3. **Bahasa & Kualitas Konten**:
   - `level` harus sesuai (misal `"HSK 3"`, `"HSK 4"`, dst.).
   - `titleTranslation`, `description`, `Sentence.translation`, `WordToken.meaning`, dan `StoryQuestion` wajib menggunakan Bahasa Indonesia yang natural dan akurat.
4. **Cover Image & Resource**:
   - Foto cover di-crop bersih dari kartu screenshot (tanpa border kartu, tanpa badge level, tanpa teks judul) ke `app/src/main/res/drawable/cover_story_<slug>.jpg` (ukuran > 2 KB, proporsional).
   - Setiap `Story.id` wajib unik secara global (0 duplikat di seluruh `MandarinBeanStoriesPart*.kt`).

---

## 3. Pembagian Kerja Paralel (Zero Konflik)
- Setiap batch besar dibagi dua secara seimbang antara **Dev 1** (`feat/belajar-page`) dan **Dev 2** (`feat/cerita-page`).
- QA menetapkan rentang nomor file `MandarinBeanStoriesPart<N>.kt` yang **saling lepas (disjoint)** antara Dev 1 dan Dev 2 agar tidak terjadi konflik file data; QA menyatukan registrasi seluruh part baru di `MandarinBeanStories.kt` saat merge ke `main`.

---

## 4. Checklist Audit QA Sebelum Merge ke `main`
- [ ] `syntax_err = 0` di seluruh `MandarinBeanStoriesPart*.kt`
- [ ] `missing_res = 0` (seluruh `R.drawable.cover_story_*` tersedia)
- [ ] `dup_story_ids = 0` lintas seluruh cerita di aplikasi
- [ ] Seluruh `Sentence.pinyin` terisi penuh & selaras dengan `Sentence.hanzi`
- [ ] Seluruh `WordToken.hanzi` adalah substring valid dari `Sentence.hanzi`
- [ ] Seluruh part baru terdaftar di `MandarinBeanStories.kt`
