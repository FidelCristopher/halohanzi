# HaloHanzi Web — Duolingo Web Layout & 100% APK Visual Parity Spec

> **Target:** 100% visual & brand parity antara **HaloHanzi Web** (`web/src/`) dan **Android APK terbaru** (Rebrand HaloHanzi Orange + Red Panda + Unifikasi Soal), dengan struktur desktop **Duolingo Web 3-Kolom**.

---

## 1. Exact CSS Brand Tokens (`web/src/index.css`)

```css
:root {
  /* Brand Primary & Secondary */
  --halo-orange: #FF7A1A;
  --halo-orange-dark: #E06008;
  --halo-orange-pill: #FF9447;
  --halo-coral-red: #F25444;
  --halo-sunny-yellow: #FFC933;
  --halo-soft-yellow: #FFEFB5;
  --halo-teal: #25B5BD;
  --halo-teal-dark: #1D939A;

  /* Ink & Surfaces */
  --halo-espresso: #2E140B;
  --halo-muted-ink: #7A6E67;
  --halo-cream-canvas: #FFFDF6;
  --halo-peach-path: #FFEBD6;
  --halo-scene-bg: #FFF4E6;
  --halo-border: #F0E4D7;
  --halo-border-strong: #D9C6B2;

  /* Feedback (Green strictly for correct feedback) */
  --halo-success: #22C55E;
  --halo-success-bg: #DCFCE7;
  --halo-error: #EF4444;
  --halo-error-bg: #FEE2E2;

  /* Typography */
  --font-display: 'Nunito', 'Plus Jakarta Sans', system-ui, sans-serif;
}
```

- **Tipografi Global:** Wajib `Nunito` (weight `600`, `700`, `800`). **0% font tipis** pada soal, chip, keyboard pinyin, tombol, dan feedback banner.

---

## 2. Layout 3-Kolom Duolingo Web (`AppShell.tsx`)

### A. Desktop (`>= 1024px`)
`grid-cols-[240px_1fr_320px]` (atau `240px_1fr` pada tablet `1024px–1279px`, `320px` right sidebar muncul di `>= 1280px`):

1. **Left Sidebar Navbar (`240px`, sticky `top-0 h-screen`, bg `#FFFFFF`, `border-r border-[#F0E4D7]`)**:
   - **Header Logo:** Ikon/maskot HaloHanzi (`36px`) + wordmark `HaloHanzi` (`#FF7A1A`, `22px`, `font-extrabold`).
   - **5 Menu Utama** (`Belajar`, `Latihan`, `Cerita`, `Imersi`, `Saya`):
     - Height `52px`, `rounded-2xl` (`16px`), `px-4`, `gap-3`.
     - **Active:** `bg-[#FFEFB5]`, `border-2 border-[#FFC933]`, ikon filled `#FF7A1A` (`24px`), teks `#2E140B` (`15px`, `font-extrabold`).
     - **Inactive:** `bg-transparent hover:bg-[#FFF4E6]`, ikon outline `#7A6E67` (`24px`), teks `#7A6E67` (`15px`, `font-bold`).
2. **Center Main Column (`max-w-[680px] mx-auto w-full px-6 py-6`, bg `#FFFDF6`)**:
   - Tempat konten aktif tab (`Belajar`, `Latihan`, `Cerita`, `Imersi`, `Saya`).
3. **Right Sidebar (`320px`, sticky `top-0 h-screen px-5 py-6`, `hidden xl:flex flex-col gap-5`)**:
   - **Top Stats Strip:** Pill Streak Flame (`#FF7A1A`), Pill XP/Gem (`#FFC933`), Pill Hearts (`#F25444`).
   - **Kartu Target Harian:** `bg-white rounded-2xl border-2 border-[#F0E4D7] p-5`, progress bar `#FF7A1A` + `#FFC933`, status `X / Y XP hari ini`.
   - **Kartu Ringkasan HSK / Latihan Cepat:** Shortcut ke kosakata tersimpan & progres Bab aktif.

### B. Mobile (`< 768px`)
- Left & Right Sidebar tersembunyi; tampil **Floating White Pill Bottom Nav** identik APK (`height: 68px`, `rounded-full`, `bg-white`, `border border-[#F0E4D7]`, `shadow-[0_12px_24px_rgba(46,20,11,0.08)]`, tab aktif dibungkus pill `#FFEFB5` dengan ikon `#FF7A1A` + label `#2E140B`).

---

## 3. Spesifikasi Per Tab (100% APK Parity)

### 1. `BelajarTab.tsx` (Sticky Chapter Banner + Winding Path + Red Panda)
- **Sticky Top Chapter Banner (`sticky top-4 z-20`):**
  - `bg-[#FF7A1A]`, `rounded-[24px]`, `shadow-[0_4px_0_#E06008]`, `p-5`.
  - **Baris Atas:** Langsung pill dropdown `HSK 1 v` (`bg-[#FF9447] text-white rounded-full px-3.5 py-1.5 font-extrabold`) — **tanpa lingkaran `H` dan tanpa ikon bookmark**.
  - **Judul Bab:** Subjudul `BAB N · HSK X` (`uppercase text-white/85 text-xs font-bold`) + Judul besar putih ExtraBold + pill miring `UNIT N` (`bg-[#25B5BD] text-white -rotate-6 rounded-full px-3 py-0.5 text-xs font-extrabold`).
  - **Segmented Yellow Progress Bar:** Track `bg-white/25`, fill `#FFC933`, label `X dari Y tahap`.
- **Winding Path & Red Panda:**
  - Pita berliku `#FFEBD6` (`strokeWidth: 56`) + garis putus-putus putih di tengah di atas kanvas `#FFFDF6`.
  - Maskot `mascot_red_panda` (`88px`) + speech bubble putih ramah.
- **Stage Node & Solid+Dashed Progress Ring:**
  - **Selesai:** Lingkaran `#FF7A1A` + centang putih.
  - **Aktif:** Outer ring **Solid + Dashed** (`84px`) menampilkan progres bagian tepat 1/3 = `120deg`, 2/3 = `240deg`, 3/3 = `360deg` + inner circle `#FFC933` (`66px`) + bintang `#FF7A1A` + callout card putih `MULAI · Bagian X/3`.
  - **Terkunci:** Lingkaran putih `#FFFFFF` + border `#D9C6B2` + ikon gembok `#7A6E67`.

### 2. `StoryTab.tsx` (Cerita — Book Cover Library + Sky Gradient)
- **Header Atas:** Gradien biru langit lembut (`linear-gradient(180deg, #C8E9FF 0%, #E6F5FF 65%, #FFFFFF 100%)`) + awan putih lembut (`opacity: 0.65`) + `mascot_red_panda_branch.png` di pojok kanan bawah header (**dahan melengkung + 2 rumpun daun + Panda Merah tiduran, tanpa batang pohon vertikal**).
- **Book Cover Library Grid:** `grid-cols-2 sm:grid-cols-3 gap-5`, setiap buku `aspect-[3/4] rounded-2xl` dengan efek punggung buku (left spine highlight), badge level HSK (`#25B5BD`), judul Bold `#2E140B`, dan indikator baca.

### 3. `LatihanTab.tsx` (Padding Lega Identik `SavedVocabScreen`)
- Padding kontainer luar `24px` (`p-6`), padding kartu `20px` (`p-5`), jarak antar kartu `16px` (`gap-4`), border `2px solid #F0E4D7`, tombol utama `#FF7A1A` dengan `shadow-[0_4px_0_#E06008]`.

### 4. `LessonExerciseView.tsx` (Unifikasi Halaman Soal + 2 Tipe Baru)
- **Tombol Speaker:** 100% seragam **Teal `#25B5BD`** (`hover:bg-[#1D939A]`).
- **State Selected / Hold / Active Underline:** 100% seragam **HaloHanzi Orange `#FF7A1A`** dengan latar `#FFF4E6`. Hijau `#22C55E` khusus feedback jawaban benar.
- **Hanzi & Pinyin Sejajar Per-Karakter:**
  ```tsx
  <div className="flex flex-wrap items-end gap-x-2.5 gap-y-2">
    {chars.map((c, i) => (
      <span key={i} className="inline-flex flex-col items-center leading-tight">
        <span className="text-xs font-bold text-[#7A6E67]">{c.pinyin}</span>
        <span className="text-2xl font-extrabold text-[#2E140B]">{c.hanzi}</span>
      </span>
    ))}
  </div>
  ```
- **`DIALOGUE_COMPLETE`:** Gelembung dialog karakter A & B dengan per-character Pinyin-Hanzi alignment, slot kosong dashed `#FF7A1A` (`bg-[#FFF4E6]`), dan chip kata Hanzi+Pinyin Bold.
- **`IMAGE_SENTENCE_COMPLETE`:**
  - Kartu gambar `aspect-[16/10] w-full rounded-2xl overflow-hidden border-2 border-[#F0E4D7] bg-[#F1F5F9]` memuat `/assets/scenes/scene_bab{N}_s{M}_{1|2}.webp` (fallback placeholder abu-abu bersih `#F1F5F9` jika aset bab belum tersedia).
  - Kalimat Mandarin dengan slot kosong dashed + chip kata Hanzi+Pinyin Bold.
  - Tombol aksi bawah: full-width 3D button `Periksa` (`bg-[#FF7A1A] shadow-[0_4px_0_#E06008] text-white font-extrabold rounded-2xl py-3.5`).
