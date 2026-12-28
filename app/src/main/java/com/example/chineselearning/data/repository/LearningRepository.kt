package com.example.chineselearning.data.repository

import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.ui.graphics.Color
import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

object LearningRepository {

    // --- KAMUS GLOBAL SEMUA 150 KOSAKATA RESMI HSK 1 ---
    private val globalWordDictionary = mutableMapOf<String, WordToken>()
    private val savedWords = mutableListOf<Word>()

    init {
        // 1. Kata Ganti (Pronouns)
        register("我", "wǒ", "Saya / Aku", "Kata ganti orang pertama tunggal.")
        register("你", "nǐ", "Kamu / Anda", "Kata ganti orang kedua tunggal.")
        register("您", "nín", "Anda (hormat)", "Bentuk sopan untuk menyapa yang lebih tua.")
        register("他", "tā", "Dia (laki-laki)", "Kata ganti orang ketiga laki-laki.")
        register("她", "tā", "Dia (perempuan)", "Kata ganti orang ketiga perempuan.")
        register("我们", "wǒmen", "Kami / Kita", "Kata ganti orang pertama jamak.")
        register("这", "zhè", "Ini", "Menunjuk benda atau hal yang dekat.")
        register("这儿", "zhèr", "Di sini", "Menunjuk lokasi dekat.")
        register("那", "nà", "Itu", "Menunjuk benda atau hal yang jauh.")
        register("那儿", "nàr", "Di sana", "Menunjuk lokasi jauh.")
        register("哪", "nǎ", "Yang mana", "Kata tanya pilihan.")
        register("哪儿", "nǎr", "Di mana", "Kata tanya lokasi.")
        register("谁", "shéi", "Siapa", "Kata tanya orang.")
        register("什么", "shénme", "Apa", "Kata tanya benda / aktivitas.")
        register("多少", "duōshao", "Berapa banyak", "Menanyakan jumlah (biasanya > 10).")
        register("几", "jǐ", "Berapa", "Menanyakan jumlah kecil (< 10).")
        register("怎么", "zěnme", "Bagaimana", "Menanyakan cara atau alasan.")
        register("怎么样", "zěnmeyàng", "Bagaimana keadaannya", "Menanyakan kondisi atau pendapat.")

        // 2. Angka & Bilangan (Numbers)
        register("一", "yī", "Satu (1)", "Angka satu.")
        register("二", "èr", "Dua (2)", "Angka dua.")
        register("三", "sān", "Tiga (3)", "Angka tiga.")
        register("四", "sì", "Empat (4)", "Angka empat.")
        register("五", "wǔ", "Lima (5)", "Angka lima.")
        register("六", "liù", "Enam (6)", "Angka enam.")
        register("七", "qī", "Tujuh (7)", "Angka tujuh.")
        register("八", "bā", "Delapan (8)", "Angka delapan.")
        register("九", "jiǔ", "Sembilan (9)", "Angka sembilan.")
        register("十", "shí", "Sepuluh (10)", "Angka sepuluh.")
        register("零", "líng", "Nol (0)", "Angka nol.")
        register("百", "bǎi", "Ratus / Ratusan", "Satuan ratusan.")

        // 3. Satuan Ukuran (Measure Words)
        register("个", "gè", "Buah / Orang (satuan umum)", "Kata penggolong paling umum.")
        register("岁", "suì", "Tahun (usia)", "Satuan umur.")
        register("本", "běn", "Jilid / Eksemplar (buku)", "Satuan untuk buku.")
        register("些", "xiē", "Beberapa", "Menyatakan jumlah jamak tidak tentu.")
        register("块", "kuài", "Yuan (uang)", "Satuan mata uang lisan.")

        // 4. Keterangan & Hubungan (Adverbs, Prepositions, Particles)
        register("不", "bù", "Tidak / Bukan", "Kata negasi.")
        register("没", "méi", "Tidak ada / Belum", "Negasi untuk kata kerja atau kepemilikan.")
        register("很", "hěn", "Sangat / Cukup", "Kata keterangan tingkat.")
        register("太", "tài", "Terlalu", "Menyatakan tingkat berlebih (太...了).")
        register("都", "dōu", "Semua / Semuanya", "Menyatakan kejamakan subjek.")
        register("和", "hé", "Dan / Dengan", "Kata hubung setara.")
        register("在", "zài", "Di / Sedang berada di", "Kata depan penunjuk tempat.")
        register("的", "de", "Milik / Yang", "Partikel kepemilikan dan deskripsi.")
        register("了", "le", "Sudah / Telah", "Partikel aspek perubahan keadaan.")
        register("吗", "ma", "Apakah? (tanya ya/tidak)", "Partikel tanya di akhir kalimat.")
        register("呢", "ne", "Bagaimana dengan...?", "Partikel tanya balik halus.")
        register("吧", "ba", "...kan? / Ayo", "Partikel saran atau konfirmasi.")

        // 5. Kesopanan & Sapaan
        register("喂", "wèi", "Halo (di telepon)", "Kata sapaan saat mengangkat telepon.")
        register("谢谢", "xièxie", "Terima kasih", "Ucapan syukur.")
        register("不客气", "bú kèqi", "Sama-sama", "Balasan ucapan terima kasih.")
        register("再见", "zàijiàn", "Sampai jumpa", "Salam perpisahan.")
        register("请", "qǐng", "Silakan / Tolong", "Kata santun memohon.")
        register("对不起", "duìbuqǐ", "Maaf / Permisi", "Permohonan maaf.")
        register("没关系", "méi guānxi", "Tidak apa-apa", "Balasan untuk permohonan maaf.")

        // 6. Waktu & Kalender
        register("现在", "xiànzài", "Sekarang", "Waktu saat ini.")
        register("点", "diǎn", "Jam (pukul)", "Penunjuk waktu jam.")
        register("分钟", "fēnzhōng", "Menit", "Satuan durasi menit.")
        register("今天", "jīntiān", "Hari ini", "Hari sekarang.")
        register("明天", "míngtiān", "Besok", "Hari berikutnya.")
        register("昨天", "zuótiān", "Kemarin", "Hari sebelumnya.")
        register("上午", "shàngwǔ", "Pagi menjelang siang", "Sebelum pukul 12 siang.")
        register("中午", "zhōngwǔ", "Tengah hari (siang)", "Sekitar pukul 12 siang.")
        register("下午", "xiàwǔ", "Sore hari", "Setelah pukul 12 siang.")
        register("年", "nián", "Tahun", "Satuan penanggalan tahun.")
        register("月", "yuè", "Bulan", "Bulan dalam kalender.")
        register("号", "hào", "Tanggal", "Nomor hari dalam bulan.")
        register("星期", "xīngqī", "Minggu / Pekan", "Hari dalam seminggu.")
        register("时候", "shíhou", "Waktu / Saat", "Contoh: 什么时候 (kapan).")

        // 7. Tempat & Arah
        register("上", "shàng", "Atas / Naik", "Arah atas atau menaiki kendaraan.")
        register("下", "xià", "Bawah / Turun", "Arah bawah atau menuruni.")
        register("前面", "qiánmiàn", "Bagian depan", "Posisi muka / depan.")
        register("后面", "hòumiàn", "Bagian belakang", "Posisi belakang.")
        register("里", "lǐ", "Dalam / Di dalam", "Posisi bagian dalam.")
        register("学校", "xuéxiào", "Sekolah", "Tempat menuntut ilmu.")
        register("饭馆", "fànguǎn", "Restoran / Rumah makan", "Tempat makan.")
        register("商店", "shāngdiàn", "Toko", "Tempat berbelanja.")
        register("医院", "yīyuàn", "Rumah Sakit", "Fasilitas kesehatan.")
        register("火车站", "huǒchēzhàn", "Stasiun Kereta Api", "Tempat naik kereta.")
        register("中国", "Zhōngguó", "Tiongkok (Negara)", "Negara Tiongkok.")
        register("北京", "Běijīng", "Beijing", "Ibukota Tiongkok.")
        register("印度尼西亚", "Yìndùníxīyà", "(negara) Indonesia", "Negara Indonesia.")
        register("印尼", "Yìnní", "Indonesia", "Singkatan populer Indonesia.")

        // 8. Orang & Hubungan
        register("爸爸", "bàba", "Ayah / Papa", "Orang tua laki-laki.")
        register("妈妈", "māma", "Ibu / Mama", "Orang tua perempuan.")
        register("儿子", "érzi", "Anak laki-laki", "Putra kandung.")
        register("女儿", "nǚ'ér", "Anak perempuan", "Putri kandung.")
        register("老师", "lǎoshī", "(Bapak atau Ibu) Guru", "Pendidik.")
        register("学生", "xuéshēng", "Murid / Siswa", "Pelajar.")
        register("同学", "tóngxué", "Teman sekelas", "Rekan belajar.")
        register("朋友", "péngyou", "Teman / Sahabat", "Sahabat dekat.")
        register("医生", "yīshēng", "Dokter", "Ahli medis.")
        register("人", "rén", "Orang / Manusia", "Sosok manusia.")
        register("名字", "míngzi", "Nama", "Nama panggilan seseorang.")

        // 9. Makanan, Minuman & Benda
        register("菜", "cài", "Sayur / Masakan / Lauk", "Hidangan makanan.")
        register("米饭", "mǐfàn", "Nasi putih", "Nasi yang sudah matang.")
        register("水果", "shuǐguǒ", "Buah-buahan", "Aneka buah.")
        register("苹果", "píngguǒ", "Apel", "Buah apel manis.")
        register("茶", "chá", "Teh", "Minuman teh.")
        register("水", "shuǐ", "Air", "Air minum.")
        register("杯子", "bēizi", "Gelas / Cangkir", "Wadah minum.")
        register("钱", "qián", "Uang", "Alat tukar.")
        register("飞机", "fēijī", "Pesawat terbang", "Kendaraan udara.")
        register("出租车", "chūzūchē", "Taksi", "Mobil angkutan sewa.")
        register("电视", "diànshì", "Televisi (TV)", "Pesawat TV.")
        register("电脑", "diànnǎo", "Komputer", "Perangkat komputer.")
        register("电影", "diànyǐng", "Film / Bioskop", "Tayangan film.")
        register("天气", "tiānqì", "Cuaca", "Kondisi cuaca harian.")
        register("猫", "māo", "Kucing", "Hewan peliharaan lucu.")
        register("狗", "gǒu", "Anjing", "Hewan peliharaan setia.")
        register("东西", "dōngxi", "Barang / Benda", "Objek fisik.")
        register("桌子", "zhuōzi", "Meja", "Perabot meja.")
        register("椅子", "yǐzi", "Kursi", "Perabot duduk.")
        register("汉语", "hànyǔ", "Bahasa Mandarin", "Bahasa Han.")
        register("字", "zì", "Karakter / Aksara Hanzi", "Tulisan huruf Mandarin.")
        register("书", "shū", "Buku", "Bahan bacaan.")

        // 10. Kata Kerja (Verbs)
        register("是", "shì", "Adalah / Ialah", "Kata kerja to be.")
        register("有", "yǒu", "Punya / Ada", "Kepemilikan atau eksistensi.")
        register("看", "kàn", "Melihat / Membaca / Menonton", "Aktivitas indera mata.")
        register("听", "tīng", "Mendengar / Menyimak", "Aktivitas pendengaran.")
        register("说话", "shuōhuà", "Berbicara / Ngobrol", "Aktivitas bertutur kata.")
        register("读", "dú", "Membaca nyaring", "Melafalkan teks.")
        register("写", "xiě", "Menulis", "Menggoreskan aksara.")
        register("看见", "kànjiàn", "Melihat / Tampak", "Hasil dari melihat.")
        register("叫", "jiào", "Bernama / Memanggil", "Menyebut nama.")
        register("来", "lái", "Datang", "Menuju ke arah pembicara.")
        register("回", "huí", "Kembali / Pulang", "Menuju tempat semula.")
        register("去", "qù", "Pergi", "Menjauh dari tempat pembicara.")
        register("吃", "chī", "Makan", "Mengonsumsi santapan.")
        register("喝", "hē", "Minum", "Meneguk minuman.")
        register("睡觉", "shuìjiào", "Tidur", "Beristirahat lelap.")
        register("打电话", "dǎ diànhuà", "Menelepon", "Melakukan panggilan telepon.")
        register("做", "zuò", "Membuat / Melakukan", "Melaksanakan aktivitas.")
        register("买", "mǎi", "Membeli", "Bertransaksi barang.")
        register("开", "kāi", "Mengemudi / Membuka", "Menyetir mobil atau membuka.")
        register("坐", "zuò", "Duduk / Naik (kendaraan)", "Posisi duduk atau naik bus/kereta.")
        register("住", "zhù", "Tinggal / Berdiam", "Menetap di tempat tinggal.")
        register("学习", "xuéxí", "Belajar", "Menuntut pengetahuan.")
        register("工作", "gōngzuò", "Bekerja", "Menjalankan profesi.")
        register("下雨", "xiàyǔ", "Turun hujan", "Kondisi hujan.")
        register("爱", "ài", "Cinta / Sangat suka", "Menyayangi sepenuh hati.")
        register("喜欢", "xǐhuan", "Suka / Gemar", "Menyenangi sesuatu.")
        register("想", "xiǎng", "Ingin / Rindu / Berpikir", "Keinginan batin.")
        register("认识", "rènshi", "Mengenal / Kenal", "Mengetahui sosok seseorang.")
        register("会", "huì", "Bisa / Mampu (hasil belajar)", "Keahlian yang dipelajari.")
        register("能", "néng", "Bisa / Dapat (kondisi memungkinkan)", "Kemampuan fisik atau izin.")

        // 11. Kata Sifat (Adjectives)
        register("好", "hǎo", "Baik / Bagus", "Kualitas positif.")
        register("大", "dà", "Besar", "Ukuran besar.")
        register("小", "xiǎo", "Kecil", "Ukuran mungil.")
        register("多", "duō", "Banyak", "Kuantitas berlimpah.")
        register("少", "shǎo", "Sedikit", "Kuantitas minim.")
        register("冷", "lěng", "Dingin", "Suhu rendah.")
        register("热", "rè", "Panas", "Suhu tinggi.")
        register("高兴", "gāoxìng", "Senang / Gembira", "Perasaan sukacita.")
        register("漂亮", "piàoliang", "Cantik / Indah", "Visual mempesona.")
    }

    private fun register(hanzi: String, pinyin: String, meaning: String, detail: String = "") {
        globalWordDictionary[hanzi] = WordToken(hanzi, pinyin, meaning, detail)
    }

    fun findToken(hanzi: String): WordToken {
        return globalWordDictionary[hanzi] ?: WordToken(
            hanzi = hanzi,
            pinyin = "",
            meaning = "Kosakata HSK 1",
            detail = "Klik dengarkan audio untuk melafalkan."
        )
    }

    fun getSavedWords(): List<Word> = savedWords

    val stageProgress = mutableStateMapOf<String, Int>()

    fun getStageProgress(nodeId: String): Int {
        return stageProgress.getOrPut(nodeId) { 1 } // Default is 1 -> "1/2"
    }

    fun toggleStageProgress(nodeId: String, maxParts: Int = 2): Int {
        val curr = getStageProgress(nodeId)
        val next = if (curr >= maxParts) 1 else curr + 1
        stageProgress[nodeId] = next
        return next
    }

    fun setStageProgress(nodeId: String, part: Int) {
        stageProgress[nodeId] = part
    }

    fun toggleSaveWord(word: Word): Boolean {
        val existingIndex = savedWords.indexOfFirst { it.hanzi == word.hanzi }
        return if (existingIndex >= 0) {
            savedWords.removeAt(existingIndex)
            false
        } else {
            savedWords.add(word.copy(isSaved = true))
            true
        }
    }

    fun isWordSaved(hanzi: String): Boolean = savedWords.any { it.hanzi == hanzi }

    // =========================================================================
    // CERITA BERJENJANG (GRADED READERS) RESMI MANDARIN BEAN
    // =========================================================================
    val stories: List<Story> by lazy {
        mandarinBeanStories
    }

    // =========================================================================
    // 6 BAB UTAMA (UNITS) KURIKULUM MANDARIN HSK 1
    // =========================================================================
    private val hsk1Units: List<UnitCourse> by lazy {
        listOf(
        // BAB 1: Sapaan, Identitas & Berteman
        UnitCourse(
            id = "unit_1",
            unitNumber = 1,
            title = "Sapaan & Perkenalan Diri",
            subtitle = "Sapaan & Asal Negara, Pelajar & Guru, Kamu & Tiongkok, Dia & Kata Tanya",
            bannerTitle = "Sapaan & Perkenalan Diri",
            emoji = "",
            level = "Level 1 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u1_n1", "Sapaan & Asal Negara", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u1_l1"),
                PathNode("u1_n2", "Pelajar & Guru", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u1_l2"),
                PathNode("u1_n3", "Kamu & Tiongkok", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u1_l3"),
                PathNode("u1_n4", "Dia & Kata Tanya", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u1_l4"),
                PathNode("u1_n5", "Dia (Perempuan) & Tidak", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u1_l5"),
                PathNode("u1_n6", "Dokter & Perpisahan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u1_l6"),
                PathNode("u1_n7", "Kuis Cerita Bab 1", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u1_l1"),
                PathNode("u1_n8", "Review & Checkpoint Bab 1", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u1_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u1_l1",
                    title = "Sapaan & Asal Negara",
                    subtitle = "Kosakata 你好, 印度尼西亚",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 你好, 印度尼西亚.",
                    newWords = listOf(
                        Word("w1_1", "你好", "nǐ hǎo", "halo", "Kosakata HSK 1", "你好我是琳达。", "Nǐhǎo wǒ shì Líndá", "Halo, saya Linda.", hskLevel = 1),
                        Word("w1_2", "印度尼西亚", "Yìndùníxīyà", "Indonesia", "Kosakata HSK 1", "你好我是琳达。", "Nǐhǎo wǒ shì Líndá", "Halo, saya Linda.", hskLevel = 1)
                    ),
                    exercises = bab1Stage1Part1Exercises,
                    exercisesPart1 = bab1Stage1Part1Exercises,
                    exercisesPart2 = bab1Stage1Part2Exercises
                ),
                Lesson(
                    id = "u1_l2",
                    title = "Pelajar & Guru",
                    subtitle = "Kosakata 学生, 老师",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 学生, 老师.",
                    newWords = listOf(
                        Word("w1_3", "学生", "xuéshēng", "pelajar / siswa", "Kosakata HSK 1", "我是大学学生。", "Wǒ shì dàxué xuéshēng", "Saya adalah mahasiswa.", hskLevel = 1),
                        Word("w1_4", "老师", "lǎoshī", "guru", "Kosakata HSK 1", "我是大学学生。", "Wǒ shì dàxué xuéshēng", "Saya adalah mahasiswa.", hskLevel = 1)
                    ),
                    exercises = bab1Stage2Part1Exercises,
                    exercisesPart1 = bab1Stage2Part1Exercises,
                    exercisesPart2 = bab1Stage2Part2Exercises
                ),
                Lesson(
                    id = "u1_l3",
                    title = "Kamu & Tiongkok",
                    subtitle = "Kosakata 你, 中国",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 你, 中国.",
                    newWords = listOf(
                        Word("w1_5", "你", "nǐ", "kamu", "Kosakata HSK 1", "你是哪国人。", "Nǐ shì nǎguó rén", "Kamu orang negara mana?", hskLevel = 1),
                        Word("w1_6", "中国", "Zhōngguó", "Tiongkok", "Kosakata HSK 1", "你是哪国人。", "Nǐ shì nǎguó rén", "Kamu orang negara mana?", hskLevel = 1)
                    ),
                    exercises = bab1Stage3Part1Exercises,
                    exercisesPart1 = bab1Stage3Part1Exercises,
                    exercisesPart2 = bab1Stage3Part2Exercises
                ),
                Lesson(
                    id = "u1_l4",
                    title = "Dia & Kata Tanya",
                    subtitle = "Kosakata 他, 吗",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 他, 吗.",
                    newWords = listOf(
                        Word("w1_7", "他", "tā", "dia (laki-laki)", "Kosakata HSK 1", "他是我哥哥。", "Tā shì wǒ gēge", "Dia adalah kakak laki-laki saya.", hskLevel = 1),
                        Word("w1_8", "吗", "ma", "apakah (partikel tanya)", "Kosakata HSK 1", "他是我哥哥。", "Tā shì wǒ gēge", "Dia adalah kakak laki-laki saya.", hskLevel = 1)
                    ),
                    exercises = bab1Stage4Part1Exercises,
                    exercisesPart1 = bab1Stage4Part1Exercises,
                    exercisesPart2 = bab1Stage4Part2Exercises
                ),
                Lesson(
                    id = "u1_l5",
                    title = "Dia (Perempuan) & Tidak",
                    subtitle = "Kosakata 她, 不",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 她, 不.",
                    newWords = listOf(
                        Word("w1_9", "她", "tā", "dia (perempuan)", "Kosakata HSK 1", "她是我姐姐。", "Tā shì wǒ jiějie", "Dia adalah kakak perempuan saya.", hskLevel = 1),
                        Word("w1_10", "不", "bù", "tidak / bukan", "Kosakata HSK 1", "她是我姐姐。", "Tā shì wǒ jiějie", "Dia adalah kakak perempuan saya.", hskLevel = 1)
                    ),
                    exercises = bab1Stage5Part1Exercises,
                    exercisesPart1 = bab1Stage5Part1Exercises,
                    exercisesPart2 = bab1Stage5Part2Exercises
                ),
                Lesson(
                    id = "u1_l6",
                    title = "Dokter & Perpisahan",
                    subtitle = "Kosakata 医生, 再见",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 医生, 再见.",
                    newWords = listOf(
                        Word("w1_11", "医生", "yīshēng", "dokter", "Kosakata HSK 1", "他是一名医生。", "Tā shì yìmíng yīshēng", "Dia adalah seorang dokter.", hskLevel = 1),
                        Word("w1_12", "再见", "zàijiàn", "sampai jumpa", "Kosakata HSK 1", "他是一名医生。", "Tā shì yìmíng yīshēng", "Dia adalah seorang dokter.", hskLevel = 1)
                    ),
                    exercises = bab1Stage6Part1Exercises,
                    exercisesPart1 = bab1Stage6Part1Exercises,
                    exercisesPart2 = bab1Stage6Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_2",
            unitNumber = 2,
            title = "Teman, Relasi & Lingkungan Sosial",
            subtitle = "Teman Sekelas & Sahabat, Jamak & Pasangan, Pacar Perempuan & Rekan Kerja, Bos & Ini",
            bannerTitle = "Teman, Relasi & Lingkungan Sosial",
            emoji = "",
            level = "Level 2 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u2_n1", "Teman Sekelas & Sahabat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u2_l1"),
                PathNode("u2_n2", "Jamak & Pasangan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u2_l2"),
                PathNode("u2_n3", "Pacar Perempuan & Rekan Kerja", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u2_l3"),
                PathNode("u2_n4", "Bos & Ini", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u2_l4"),
                PathNode("u2_n5", "Itu & Siapa", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u2_l5"),
                PathNode("u2_n6", "Tetangga, Teman Online & Sekamar", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u2_l6"),
                PathNode("u2_n7", "Kuis Cerita Bab 2", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u2_l1"),
                PathNode("u2_n8", "Review & Checkpoint Bab 2", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u2_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u2_l1",
                    title = "Teman Sekelas & Sahabat",
                    subtitle = "Kosakata 同学, 朋友",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 同学, 朋友.",
                    newWords = listOf(
                        Word("w2_1", "同学", "tóngxué", "teman sekelas", "Kosakata HSK 1", "他是我同学。", "Tā shì wǒ tóngxué", "Dia adalah teman sekelas saya.", hskLevel = 1),
                        Word("w2_2", "朋友", "péngyou", "teman", "Kosakata HSK 1", "他是我同学。", "Tā shì wǒ tóngxué", "Dia adalah teman sekelas saya.", hskLevel = 1)
                    ),
                    exercises = bab2Stage1Part1Exercises,
                    exercisesPart1 = bab2Stage1Part1Exercises,
                    exercisesPart2 = bab2Stage1Part2Exercises
                ),
                Lesson(
                    id = "u2_l2",
                    title = "Jamak & Pasangan",
                    subtitle = "Kosakata 们, 男朋友",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 们, 男朋友.",
                    newWords = listOf(
                        Word("w2_3", "们", "men", "akhiran jamak", "Kosakata HSK 1", "同学们早上好。", "Tóngxué men zǎoshang hǎo", "Selamat pagi teman-teman sekelas.", hskLevel = 1),
                        Word("w2_4", "男朋友", "nánpéngyou", "pacar laki-laki", "Kosakata HSK 1", "同学们早上好。", "Tóngxué men zǎoshang hǎo", "Selamat pagi teman-teman sekelas.", hskLevel = 1)
                    ),
                    exercises = bab2Stage2Part1Exercises,
                    exercisesPart1 = bab2Stage2Part1Exercises,
                    exercisesPart2 = bab2Stage2Part2Exercises
                ),
                Lesson(
                    id = "u2_l3",
                    title = "Pacar Perempuan & Rekan Kerja",
                    subtitle = "Kosakata 女朋友, 同事",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 女朋友, 同事.",
                    newWords = listOf(
                        Word("w2_5", "女朋友", "nǚpéngyou", "pacar perempuan", "Kosakata HSK 1", "她是我女朋友。", "Tā shì wǒ nǚpéngyou", "Dia adalah pacar perempuan saya.", hskLevel = 1),
                        Word("w2_6", "同事", "tóngshì", "rekan kerja", "Kosakata HSK 1", "她是我女朋友。", "Tā shì wǒ nǚpéngyou", "Dia adalah pacar perempuan saya.", hskLevel = 1)
                    ),
                    exercises = bab2Stage3Part1Exercises,
                    exercisesPart1 = bab2Stage3Part1Exercises,
                    exercisesPart2 = bab2Stage3Part2Exercises
                ),
                Lesson(
                    id = "u2_l4",
                    title = "Bos & Ini",
                    subtitle = "Kosakata 老板, 这",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 老板, 这.",
                    newWords = listOf(
                        Word("w2_7", "老板", "lǎobǎn", "bos / pemilik usaha", "Kosakata HSK 1", "老板买单谢谢您。", "Lǎobǎn mǎidān xièxie nín", "Bos, minta bonnya, terima kasih.", hskLevel = 1),
                        Word("w2_8", "这", "zhè", "ini", "Kosakata HSK 1", "老板买单谢谢您。", "Lǎobǎn mǎidān xièxie nín", "Bos, minta bonnya, terima kasih.", hskLevel = 1)
                    ),
                    exercises = bab2Stage4Part1Exercises,
                    exercisesPart1 = bab2Stage4Part1Exercises,
                    exercisesPart2 = bab2Stage4Part2Exercises
                ),
                Lesson(
                    id = "u2_l5",
                    title = "Itu & Siapa",
                    subtitle = "Kosakata 那, 谁",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 那, 谁.",
                    newWords = listOf(
                        Word("w2_9", "那", "nà", "itu", "Kosakata HSK 1", "那是我老师。", "Nà shì wǒ lǎoshī", "Itu adalah guru saya.", hskLevel = 1),
                        Word("w2_10", "谁", "shéi", "siapa", "Kosakata HSK 1", "那是我老师。", "Nà shì wǒ lǎoshī", "Itu adalah guru saya.", hskLevel = 1)
                    ),
                    exercises = bab2Stage5Part1Exercises,
                    exercisesPart1 = bab2Stage5Part1Exercises,
                    exercisesPart2 = bab2Stage5Part2Exercises
                ),
                Lesson(
                    id = "u2_l6",
                    title = "Tetangga, Teman Online & Sekamar",
                    subtitle = "Kosakata 邻居, 网友, 室友",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 邻居, 网友, 室友.",
                    newWords = listOf(
                        Word("w2_11", "邻居", "línjū", "tetangga", "Kosakata HSK 1", "我们邻居很热情。", "Wǒmen línjū hěn rèqíng", "Tetangga kami sangat ramah.", hskLevel = 1),
                        Word("w2_12", "网友", "wǎngyǒu", "teman internet", "Kosakata HSK 1", "我们邻居很热情。", "Wǒmen línjū hěn rèqíng", "Tetangga kami sangat ramah.", hskLevel = 1),
                        Word("w2_13", "室友", "shìyǒu", "teman sekamar", "Kosakata HSK 1", "我们邻居很热情。", "Wǒmen línjū hěn rèqíng", "Tetangga kami sangat ramah.", hskLevel = 1)
                    ),
                    exercises = bab2Stage6Part1Exercises,
                    exercisesPart1 = bab2Stage6Part1Exercises,
                    exercisesPart2 = bab2Stage6Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_3",
            unitNumber = 3,
            title = "Angka, Jumlah & Usia",
            subtitle = "Angka 1 & 2, Angka 3 & 4, Angka 5 & Kata Satuan, Dua (Kuantitas) & Nol",
            bannerTitle = "Angka, Jumlah & Usia",
            emoji = "",
            level = "Level 3 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u3_n1", "Angka 1 & 2", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u3_l1"),
                PathNode("u3_n2", "Angka 3 & 4", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u3_l2"),
                PathNode("u3_n3", "Angka 5 & Kata Satuan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u3_l3"),
                PathNode("u3_n4", "Dua (Kuantitas) & Nol", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u3_l4"),
                PathNode("u3_n5", "Ratusan & Ribuan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u3_l5"),
                PathNode("u3_n6", "Berapa (Kecil & Besar)", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u3_l6"),
                PathNode("u3_n7", "Satuan Mata Uang", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u3_l7"),
                PathNode("u3_n8", "Usia & Tahun Ini", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u3_l8"),
                PathNode("u3_n9", "Kuis Cerita Bab 3", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u3_l1"),
                PathNode("u3_n10", "Review & Checkpoint Bab 3", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u3_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u3_l1",
                    title = "Angka 1 & 2",
                    subtitle = "Kosakata 一, 二",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 一, 二.",
                    newWords = listOf(
                        Word("w3_1", "一", "yī", "satu", "Kosakata HSK 1", "我有一本书。", "Wǒ yǒu yì běnshū", "Saya punya satu buku.", hskLevel = 1),
                        Word("w3_2", "二", "èr", "dua", "Kosakata HSK 1", "我有一本书。", "Wǒ yǒu yì běnshū", "Saya punya satu buku.", hskLevel = 1)
                    ),
                    exercises = bab3Stage1Part1Exercises,
                    exercisesPart1 = bab3Stage1Part1Exercises,
                    exercisesPart2 = bab3Stage1Part2Exercises
                ),
                Lesson(
                    id = "u3_l2",
                    title = "Angka 3 & 4",
                    subtitle = "Kosakata 三, 四",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 三, 四.",
                    newWords = listOf(
                        Word("w3_3", "三", "sān", "tiga", "Kosakata HSK 1", "下午三点见。", "Xiàwǔ sān diǎn jiàn", "Sampai jumpa pukul tiga sore.", hskLevel = 1),
                        Word("w3_4", "四", "sì", "empat", "Kosakata HSK 1", "下午三点见。", "Xiàwǔ sān diǎn jiàn", "Sampai jumpa pukul tiga sore.", hskLevel = 1)
                    ),
                    exercises = bab3Stage2Part1Exercises,
                    exercisesPart1 = bab3Stage2Part1Exercises,
                    exercisesPart2 = bab3Stage2Part2Exercises
                ),
                Lesson(
                    id = "u3_l3",
                    title = "Angka 5 & Kata Satuan",
                    subtitle = "Kosakata 五, 个",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 五, 个.",
                    newWords = listOf(
                        Word("w3_5", "五", "wǔ", "lima", "Kosakata HSK 1", "我买五个。", "Wǒ mǎi wǔ gè", "Saya beli lima buah.", hskLevel = 1),
                        Word("w3_6", "个", "gè", "buah / orang (kata satuan)", "Kosakata HSK 1", "我买五个。", "Wǒ mǎi wǔ gè", "Saya beli lima buah.", hskLevel = 1)
                    ),
                    exercises = bab3Stage3Part1Exercises,
                    exercisesPart1 = bab3Stage3Part1Exercises,
                    exercisesPart2 = bab3Stage3Part2Exercises
                ),
                Lesson(
                    id = "u3_l4",
                    title = "Dua (Kuantitas) & Nol",
                    subtitle = "Kosakata 两, 零",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 两, 零.",
                    newWords = listOf(
                        Word("w3_7", "两", "liǎng", "dua (kuantitas)", "Kosakata HSK 1", "我有两个哥哥。", "Wǒ yǒu liǎng gè gēge", "Saya punya dua kakak laki-laki.", hskLevel = 1),
                        Word("w3_8", "零", "líng", "nol", "Kosakata HSK 1", "我有两个哥哥。", "Wǒ yǒu liǎng gè gēge", "Saya punya dua kakak laki-laki.", hskLevel = 1)
                    ),
                    exercises = bab3Stage4Part1Exercises,
                    exercisesPart1 = bab3Stage4Part1Exercises,
                    exercisesPart2 = bab3Stage4Part2Exercises
                ),
                Lesson(
                    id = "u3_l5",
                    title = "Ratusan & Ribuan",
                    subtitle = "Kosakata 百, 千",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 百, 千.",
                    newWords = listOf(
                        Word("w3_9", "百", "bǎi", "ratus", "Kosakata HSK 1", "这件一百块。", "Zhè jiàn yì bǎi kuài", "Baju ini seratus yuan.", hskLevel = 1),
                        Word("w3_10", "千", "qiān", "ribu", "Kosakata HSK 1", "这件一百块。", "Zhè jiàn yì bǎi kuài", "Baju ini seratus yuan.", hskLevel = 1)
                    ),
                    exercises = bab3Stage5Part1Exercises,
                    exercisesPart1 = bab3Stage5Part1Exercises,
                    exercisesPart2 = bab3Stage5Part2Exercises
                ),
                Lesson(
                    id = "u3_l6",
                    title = "Berapa (Kecil & Besar)",
                    subtitle = "Kosakata 几, 多少",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 几, 多少.",
                    newWords = listOf(
                        Word("w3_11", "几", "jǐ", "berapa (jumlah kecil)", "Kosakata HSK 1", "你家有几口人。", "Nǐ jiā yǒu jǐ kǒurén", "Di keluargamu ada berapa orang?", hskLevel = 1),
                        Word("w3_12", "多少", "duōshao", "berapa banyak / berapa harga", "Kosakata HSK 1", "你家有几口人。", "Nǐ jiā yǒu jǐ kǒurén", "Di keluargamu ada berapa orang?", hskLevel = 1)
                    ),
                    exercises = bab3Stage6Part1Exercises,
                    exercisesPart1 = bab3Stage6Part1Exercises,
                    exercisesPart2 = bab3Stage6Part2Exercises
                ),
                Lesson(
                    id = "u3_l7",
                    title = "Satuan Mata Uang",
                    subtitle = "Kosakata 块, 元",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 块, 元.",
                    newWords = listOf(
                        Word("w3_13", "块", "kuài", "yuan (lisan)", "Kosakata HSK 1", "这杯茶十块。", "Zhè bēi chá shí kuài", "Secangkir teh ini sepuluh yuan.", hskLevel = 1),
                        Word("w3_14", "元", "yuán", "yuan (resmi)", "Kosakata HSK 1", "这杯茶十块。", "Zhè bēi chá shí kuài", "Secangkir teh ini sepuluh yuan.", hskLevel = 1)
                    ),
                    exercises = bab3Stage7Part1Exercises,
                    exercisesPart1 = bab3Stage7Part1Exercises,
                    exercisesPart2 = bab3Stage7Part2Exercises
                ),
                Lesson(
                    id = "u3_l8",
                    title = "Usia & Tahun Ini",
                    subtitle = "Kosakata 岁, 今年",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 岁, 今年.",
                    newWords = listOf(
                        Word("w3_15", "岁", "suì", "tahun (usia)", "Kosakata HSK 1", "妹妹今年八岁。", "Mèimei jīnnián bā suì", "Adik perempuan tahun ini delapan tahun.", hskLevel = 1),
                        Word("w3_16", "今年", "jīnnián", "tahun ini", "Kosakata HSK 1", "妹妹今年八岁。", "Mèimei jīnnián bā suì", "Adik perempuan tahun ini delapan tahun.", hskLevel = 1)
                    ),
                    exercises = bab3Stage8Part1Exercises,
                    exercisesPart1 = bab3Stage8Part1Exercises,
                    exercisesPart2 = bab3Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_4",
            unitNumber = 4,
            title = "Waktu, Tanggal & Kalender",
            subtitle = "Hari Ini, Besok & Kemarin, Minggu & Hari Minggu, Tahun & Pergantian Tahun, Tahun Lalu, Bulan & Tanggal",
            bannerTitle = "Waktu, Tanggal & Kalender",
            emoji = "",
            level = "Level 4 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u4_n1", "Hari Ini, Besok & Kemarin", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u4_l1"),
                PathNode("u4_n2", "Minggu & Hari Minggu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u4_l2"),
                PathNode("u4_n3", "Tahun & Pergantian Tahun", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u4_l3"),
                PathNode("u4_n4", "Tahun Lalu, Bulan & Tanggal", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u4_l4"),
                PathNode("u4_n5", "Sekarang, Jam & Menit", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u4_l5"),
                PathNode("u4_n6", "Setengah & Durasi Jam", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u4_l6"),
                PathNode("u4_n7", "Waktu, Saat & Menit", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u4_l7"),
                PathNode("u4_n8", "Bertemu & Sampai Jumpa", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u4_l8"),
                PathNode("u4_n9", "Kuis Cerita Bab 4", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u4_l1"),
                PathNode("u4_n10", "Review & Checkpoint Bab 4", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u4_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u4_l1",
                    title = "Hari Ini, Besok & Kemarin",
                    subtitle = "Kosakata 今天, 明天, 昨天",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 今天, 明天, 昨天.",
                    newWords = listOf(
                        Word("w4_1", "今天", "jīntiān", "hari ini", "Kosakata HSK 1", "今天天气真好。", "Jīntiān tiānqì zhēn hǎo", "Cuaca hari ini benar-benar cerah.", hskLevel = 1),
                        Word("w4_2", "明天", "míngtiān", "besok", "Kosakata HSK 1", "今天天气真好。", "Jīntiān tiānqì zhēn hǎo", "Cuaca hari ini benar-benar cerah.", hskLevel = 1),
                        Word("w4_3", "昨天", "zuótiān", "kemarin", "Kosakata HSK 1", "今天天气真好。", "Jīntiān tiānqì zhēn hǎo", "Cuaca hari ini benar-benar cerah.", hskLevel = 1)
                    ),
                    exercises = bab4Stage1Part1Exercises,
                    exercisesPart1 = bab4Stage1Part1Exercises,
                    exercisesPart2 = bab4Stage1Part2Exercises
                ),
                Lesson(
                    id = "u4_l2",
                    title = "Minggu & Hari Minggu",
                    subtitle = "Kosakata 星期, 星期天",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 星期, 星期天.",
                    newWords = listOf(
                        Word("w4_4", "星期", "xīngqī", "pekan / hari", "Kosakata HSK 1", "今天星期几呀。", "Jīntiān xīngqī jǐ ya", "Hari ini hari apa ya?", hskLevel = 1),
                        Word("w4_5", "星期天", "xīngqītiān", "hari Minggu", "Kosakata HSK 1", "今天星期几呀。", "Jīntiān xīngqī jǐ ya", "Hari ini hari apa ya?", hskLevel = 1)
                    ),
                    exercises = bab4Stage2Part1Exercises,
                    exercisesPart1 = bab4Stage2Part1Exercises,
                    exercisesPart2 = bab4Stage2Part2Exercises
                ),
                Lesson(
                    id = "u4_l3",
                    title = "Tahun & Pergantian Tahun",
                    subtitle = "Kosakata 年, 今年, 明年",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 年, 今年, 明年.",
                    newWords = listOf(
                        Word("w4_6", "年", "nián", "tahun", "Kosakata HSK 1", "我来中国两年。", "Wǒ lái Zhōngguó liǎng nián", "Saya sudah di Tiongkok dua tahun.", hskLevel = 1),
                        Word("w4_7", "今年", "jīnnián", "tahun ini", "Kosakata HSK 1", "我来中国两年。", "Wǒ lái Zhōngguó liǎng nián", "Saya sudah di Tiongkok dua tahun.", hskLevel = 1),
                        Word("w4_8", "明年", "míngnián", "tahun depan", "Kosakata HSK 1", "我来中国两年。", "Wǒ lái Zhōngguó liǎng nián", "Saya sudah di Tiongkok dua tahun.", hskLevel = 1)
                    ),
                    exercises = bab4Stage3Part1Exercises,
                    exercisesPart1 = bab4Stage3Part1Exercises,
                    exercisesPart2 = bab4Stage3Part2Exercises
                ),
                Lesson(
                    id = "u4_l4",
                    title = "Tahun Lalu, Bulan & Tanggal",
                    subtitle = "Kosakata 去年, 月, 号",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 去年, 月, 号.",
                    newWords = listOf(
                        Word("w4_9", "去年", "qùnián", "tahun lalu", "Kosakata HSK 1", "去年我学汉语。", "Qùnián wǒ xué Hànyǔ", "Tahun lalu saya belajar bahasa Mandarin.", hskLevel = 1),
                        Word("w4_10", "月", "yuè", "bulan", "Kosakata HSK 1", "去年我学汉语。", "Qùnián wǒ xué Hànyǔ", "Tahun lalu saya belajar bahasa Mandarin.", hskLevel = 1),
                        Word("w4_11", "号", "hào", "tanggal", "Kosakata HSK 1", "去年我学汉语。", "Qùnián wǒ xué Hànyǔ", "Tahun lalu saya belajar bahasa Mandarin.", hskLevel = 1)
                    ),
                    exercises = bab4Stage4Part1Exercises,
                    exercisesPart1 = bab4Stage4Part1Exercises,
                    exercisesPart2 = bab4Stage4Part2Exercises
                ),
                Lesson(
                    id = "u4_l5",
                    title = "Sekarang, Jam & Menit",
                    subtitle = "Kosakata 现在, 点, 分",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 现在, 点, 分.",
                    newWords = listOf(
                        Word("w4_12", "现在", "xiànzài", "sekarang", "Kosakata HSK 1", "现在几点了。", "Xiànzài jǐ diǎn le", "Sekarang pukul berapa?", hskLevel = 1),
                        Word("w4_13", "点", "diǎn", "jam / pukul", "Kosakata HSK 1", "现在几点了。", "Xiànzài jǐ diǎn le", "Sekarang pukul berapa?", hskLevel = 1),
                        Word("w4_14", "分", "fēn", "menit", "Kosakata HSK 1", "现在几点了。", "Xiànzài jǐ diǎn le", "Sekarang pukul berapa?", hskLevel = 1)
                    ),
                    exercises = bab4Stage5Part1Exercises,
                    exercisesPart1 = bab4Stage5Part1Exercises,
                    exercisesPart2 = bab4Stage5Part2Exercises
                ),
                Lesson(
                    id = "u4_l6",
                    title = "Setengah & Durasi Jam",
                    subtitle = "Kosakata 半, 小时",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 半, 小时.",
                    newWords = listOf(
                        Word("w4_15", "半", "bàn", "setengah", "Kosakata HSK 1", "七点半起床。", "Qī diǎn bàn qǐchuáng", "Bangun tidur pukul setengah delapan.", hskLevel = 1),
                        Word("w4_16", "小时", "xiǎoshí", "jam (durasi)", "Kosakata HSK 1", "七点半起床。", "Qī diǎn bàn qǐchuáng", "Bangun tidur pukul setengah delapan.", hskLevel = 1)
                    ),
                    exercises = bab4Stage6Part1Exercises,
                    exercisesPart1 = bab4Stage6Part1Exercises,
                    exercisesPart2 = bab4Stage6Part2Exercises
                ),
                Lesson(
                    id = "u4_l7",
                    title = "Waktu, Saat & Menit",
                    subtitle = "Kosakata 时间, 时候, 分钟",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 时间, 时候, 分钟.",
                    newWords = listOf(
                        Word("w4_17", "时间", "shíjiān", "waktu", "Kosakata HSK 1", "你周末有时间吗。", "Nǐ zhōumò yǒu shíjiān ma", "Apakah kamu ada waktu akhir pekan ini?", hskLevel = 1),
                        Word("w4_18", "时候", "shíhou", "ketika / saat", "Kosakata HSK 1", "你周末有时间吗。", "Nǐ zhōumò yǒu shíjiān ma", "Apakah kamu ada waktu akhir pekan ini?", hskLevel = 1),
                        Word("w4_19", "分钟", "fēnzhōng", "menit (durasi)", "Kosakata HSK 1", "你周末有时间吗。", "Nǐ zhōumò yǒu shíjiān ma", "Apakah kamu ada waktu akhir pekan ini?", hskLevel = 1)
                    ),
                    exercises = bab4Stage7Part1Exercises,
                    exercisesPart1 = bab4Stage7Part1Exercises,
                    exercisesPart2 = bab4Stage7Part2Exercises
                ),
                Lesson(
                    id = "u4_l8",
                    title = "Bertemu & Sampai Jumpa",
                    subtitle = "Kosakata 见, 再见",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 见, 再见.",
                    newWords = listOf(
                        Word("w4_20", "见", "jiàn", "bertemu", "Kosakata HSK 1", "下午三点见。", "Xiàwǔ sān diǎn jiàn", "Sampai jumpa pukul tiga sore.", hskLevel = 1),
                        Word("w4_21", "再见", "zàijiàn", "sampai jumpa", "Kosakata HSK 1", "下午三点见。", "Xiàwǔ sān diǎn jiàn", "Sampai jumpa pukul tiga sore.", hskLevel = 1)
                    ),
                    exercises = bab4Stage8Part1Exercises,
                    exercisesPart1 = bab4Stage8Part1Exercises,
                    exercisesPart2 = bab4Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_5",
            unitNumber = 5,
            title = "Aktivitas Harian & Rutinitas",
            subtitle = "Pagi Hari & Pagi Sekali, Menjelang Siang & Tengah Hari, Sore & Malam Hari, Siang Hari & Bangun Tidur",
            bannerTitle = "Aktivitas Harian & Rutinitas",
            emoji = "",
            level = "Level 5 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u5_n1", "Pagi Hari & Pagi Sekali", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u5_l1"),
                PathNode("u5_n2", "Menjelang Siang & Tengah Hari", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u5_l2"),
                PathNode("u5_n3", "Sore & Malam Hari", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u5_l3"),
                PathNode("u5_n4", "Siang Hari & Bangun Tidur", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u5_l4"),
                PathNode("u5_n5", "Tidur & Beristirahat", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u5_l5"),
                PathNode("u5_n6", "Sarapan, Makan Siang & Malam", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u5_l6"),
                PathNode("u5_n7", "Sedang Berlangsung & Sebentar", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u5_l7"),
                PathNode("u5_n8", "Kuis Cerita Bab 5", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u5_l1"),
                PathNode("u5_n9", "Review & Checkpoint Bab 5", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u5_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u5_l1",
                    title = "Pagi Hari & Pagi Sekali",
                    subtitle = "Kosakata 早上, 早",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 早上, 早.",
                    newWords = listOf(
                        Word("w5_1", "早上", "zǎoshang", "pagi hari", "Kosakata HSK 1", "早上好精神真好。", "Zǎoshang hǎo jīngshen zhēn hǎo", "Selamat pagi, kelihatan segar sekali.", hskLevel = 1),
                        Word("w5_2", "早", "zǎo", "pagi / awal", "Kosakata HSK 1", "早上好精神真好。", "Zǎoshang hǎo jīngshen zhēn hǎo", "Selamat pagi, kelihatan segar sekali.", hskLevel = 1)
                    ),
                    exercises = bab5Stage1Part1Exercises,
                    exercisesPart1 = bab5Stage1Part1Exercises,
                    exercisesPart2 = bab5Stage1Part2Exercises
                ),
                Lesson(
                    id = "u5_l2",
                    title = "Menjelang Siang & Tengah Hari",
                    subtitle = "Kosakata 上午, 中午",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 上午, 中午.",
                    newWords = listOf(
                        Word("w5_3", "上午", "shàngwǔ", "pagi menjelang siang", "Kosakata HSK 1", "上午我有汉语课。", "Shàngwǔ wǒ yǒu Hànyǔkè", "Pagi menjelang siang saya ada kelas Mandarin.", hskLevel = 1),
                        Word("w5_4", "中午", "zhōngwǔ", "tengah hari / siang", "Kosakata HSK 1", "上午我有汉语课。", "Shàngwǔ wǒ yǒu Hànyǔkè", "Pagi menjelang siang saya ada kelas Mandarin.", hskLevel = 1)
                    ),
                    exercises = bab5Stage2Part1Exercises,
                    exercisesPart1 = bab5Stage2Part1Exercises,
                    exercisesPart2 = bab5Stage2Part2Exercises
                ),
                Lesson(
                    id = "u5_l3",
                    title = "Sore & Malam Hari",
                    subtitle = "Kosakata 下午, 晚上",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 下午, 晚上.",
                    newWords = listOf(
                        Word("w5_5", "下午", "xiàwǔ", "sore hari", "Kosakata HSK 1", "下午我去图书馆。", "Xiàwǔ wǒ qù túshūguǎn", "Sore ini saya pergi ke perpustakaan.", hskLevel = 1),
                        Word("w5_6", "晚上", "wǎnshang", "malam hari", "Kosakata HSK 1", "下午我去图书馆。", "Xiàwǔ wǒ qù túshūguǎn", "Sore ini saya pergi ke perpustakaan.", hskLevel = 1)
                    ),
                    exercises = bab5Stage3Part1Exercises,
                    exercisesPart1 = bab5Stage3Part1Exercises,
                    exercisesPart2 = bab5Stage3Part2Exercises
                ),
                Lesson(
                    id = "u5_l4",
                    title = "Siang Hari & Bangun Tidur",
                    subtitle = "Kosakata 白天, 起床",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 白天, 起床.",
                    newWords = listOf(
                        Word("w5_7", "白天", "báitiān", "siang hari", "Kosakata HSK 1", "白天我在公司上班。", "Báitiān wǒ zài gōngsī shàngbān", "Siang hari saya bekerja di kantor.", hskLevel = 1),
                        Word("w5_8", "起床", "qǐchuáng", "bangun tidur", "Kosakata HSK 1", "白天我在公司上班。", "Báitiān wǒ zài gōngsī shàngbān", "Siang hari saya bekerja di kantor.", hskLevel = 1)
                    ),
                    exercises = bab5Stage4Part1Exercises,
                    exercisesPart1 = bab5Stage4Part1Exercises,
                    exercisesPart2 = bab5Stage4Part2Exercises
                ),
                Lesson(
                    id = "u5_l5",
                    title = "Tidur & Beristirahat",
                    subtitle = "Kosakata 睡觉, 睡, 休息",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 睡觉, 睡, 休息.",
                    newWords = listOf(
                        Word("w5_9", "睡觉", "shuìjiào", "tidur", "Kosakata HSK 1", "太晚了快睡觉。", "Tài wǎn le kuài shuìjiào", "Sudah malam sekali, cepat tidur.", hskLevel = 1),
                        Word("w5_10", "睡", "shuì", "tidur (singkat)", "Kosakata HSK 1", "太晚了快睡觉。", "Tài wǎn le kuài shuìjiào", "Sudah malam sekali, cepat tidur.", hskLevel = 1),
                        Word("w5_11", "休息", "xiūxi", "istirahat", "Kosakata HSK 1", "太晚了快睡觉。", "Tài wǎn le kuài shuìjiào", "Sudah malam sekali, cepat tidur.", hskLevel = 1)
                    ),
                    exercises = bab5Stage5Part1Exercises,
                    exercisesPart1 = bab5Stage5Part1Exercises,
                    exercisesPart2 = bab5Stage5Part2Exercises
                ),
                Lesson(
                    id = "u5_l6",
                    title = "Sarapan, Makan Siang & Malam",
                    subtitle = "Kosakata 早饭, 午饭, 晚饭",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 早饭, 午饭, 晚饭.",
                    newWords = listOf(
                        Word("w5_12", "早饭", "zǎofàn", "sarapan", "Kosakata HSK 1", "你吃早饭了吗。", "Nǐ chī zǎofàn le ma", "Kamu sudah sarapan?", hskLevel = 1),
                        Word("w5_13", "午饭", "wǔfàn", "makan siang", "Kosakata HSK 1", "你吃早饭了吗。", "Nǐ chī zǎofàn le ma", "Kamu sudah sarapan?", hskLevel = 1),
                        Word("w5_14", "晚饭", "wǎnfàn", "makan malam", "Kosakata HSK 1", "你吃早饭了吗。", "Nǐ chī zǎofàn le ma", "Kamu sudah sarapan?", hskLevel = 1)
                    ),
                    exercises = bab5Stage6Part1Exercises,
                    exercisesPart1 = bab5Stage6Part1Exercises,
                    exercisesPart2 = bab5Stage6Part2Exercises
                ),
                Lesson(
                    id = "u5_l7",
                    title = "Sedang Berlangsung & Sebentar",
                    subtitle = "Kosakata 正在, 在, 一下",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 正在, 在, 一下.",
                    newWords = listOf(
                        Word("w5_15", "正在", "zhèngzài", "sedang", "Kosakata HSK 1", "他正在看书呢。", "Tā zhèngzài kàn shū ne", "Dia sedang membaca buku.", hskLevel = 1),
                        Word("w5_16", "在", "zài", "sedang / di", "Kosakata HSK 1", "他正在看书呢。", "Tā zhèngzài kàn shū ne", "Dia sedang membaca buku.", hskLevel = 1),
                        Word("w5_17", "一下", "yíxià", "sebentar / sekali", "Kosakata HSK 1", "他正在看书呢。", "Tā zhèngzài kàn shū ne", "Dia sedang membaca buku.", hskLevel = 1)
                    ),
                    exercises = bab5Stage7Part1Exercises,
                    exercisesPart1 = bab5Stage7Part1Exercises,
                    exercisesPart2 = bab5Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_6",
            unitNumber = 6,
            title = "Keluarga & Suasana Rumah",
            subtitle = "Ayah & Ibu, Kakak Laki-laki & Perempuan, Adik Laki-laki & Perempuan, Putra & Putri",
            bannerTitle = "Keluarga & Suasana Rumah",
            emoji = "",
            level = "Level 6 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u6_n1", "Ayah & Ibu", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u6_l1"),
                PathNode("u6_n2", "Kakak Laki-laki & Perempuan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u6_l2"),
                PathNode("u6_n3", "Adik Laki-laki & Perempuan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u6_l3"),
                PathNode("u6_n4", "Putra & Putri", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u6_l4"),
                PathNode("u6_n5", "Anak-anak & Anggota Keluarga", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u6_l5"),
                PathNode("u6_n6", "Rumah, Keluarga & Tinggal", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u6_l6"),
                PathNode("u6_n7", "Kamar & Meja", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u6_l7"),
                PathNode("u6_n8", "Kursi & Usia", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u6_l8"),
                PathNode("u6_n9", "Kuis Cerita Bab 6", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u6_l1"),
                PathNode("u6_n10", "Review & Checkpoint Bab 6", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u6_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u6_l1",
                    title = "Ayah & Ibu",
                    subtitle = "Kosakata 爸爸, 妈妈",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 爸爸, 妈妈.",
                    newWords = listOf(
                        Word("w6_1", "爸爸", "bàba", "ayah", "Kosakata HSK 1", "我爸爸是医生。", "Wǒ bàba shì yīshēng", "Ayah saya adalah dokter.", hskLevel = 1),
                        Word("w6_2", "妈妈", "māma", "ibu", "Kosakata HSK 1", "我爸爸是医生。", "Wǒ bàba shì yīshēng", "Ayah saya adalah dokter.", hskLevel = 1)
                    ),
                    exercises = bab6Stage1Part1Exercises,
                    exercisesPart1 = bab6Stage1Part1Exercises,
                    exercisesPart2 = bab6Stage1Part2Exercises
                ),
                Lesson(
                    id = "u6_l2",
                    title = "Kakak Laki-laki & Perempuan",
                    subtitle = "Kosakata 哥哥, 姐姐",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 哥哥, 姐姐.",
                    newWords = listOf(
                        Word("w6_3", "哥哥", "gēge", "kakak laki-laki", "Kosakata HSK 1", "哥哥在北京工作。", "Gēge zài Běijīng gōngzuò", "Kakak laki-laki bekerja di Beijing.", hskLevel = 1),
                        Word("w6_4", "姐姐", "jiějie", "kakak perempuan", "Kosakata HSK 1", "哥哥在北京工作。", "Gēge zài Běijīng gōngzuò", "Kakak laki-laki bekerja di Beijing.", hskLevel = 1)
                    ),
                    exercises = bab6Stage2Part1Exercises,
                    exercisesPart1 = bab6Stage2Part1Exercises,
                    exercisesPart2 = bab6Stage2Part2Exercises
                ),
                Lesson(
                    id = "u6_l3",
                    title = "Adik Laki-laki & Perempuan",
                    subtitle = "Kosakata 弟弟, 妹妹",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 弟弟, 妹妹.",
                    newWords = listOf(
                        Word("w6_5", "弟弟", "dìdi", "adik laki-laki", "Kosakata HSK 1", "弟弟正在上小学。", "Dìdi zhèngzài shàng xiǎoxué", "Adik laki-laki sedang bersekolah di SD.", hskLevel = 1),
                        Word("w6_6", "妹妹", "mèimei", "adik perempuan", "Kosakata HSK 1", "弟弟正在上小学。", "Dìdi zhèngzài shàng xiǎoxué", "Adik laki-laki sedang bersekolah di SD.", hskLevel = 1)
                    ),
                    exercises = bab6Stage3Part1Exercises,
                    exercisesPart1 = bab6Stage3Part1Exercises,
                    exercisesPart2 = bab6Stage3Part2Exercises
                ),
                Lesson(
                    id = "u6_l4",
                    title = "Putra & Putri",
                    subtitle = "Kosakata 儿子, 女儿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 儿子, 女儿.",
                    newWords = listOf(
                        Word("w6_7", "儿子", "érzi", "anak laki-laki / putra", "Kosakata HSK 1", "她儿子很聪明。", "Tā érzi hěn cōngming", "Putranya sangat pintar.", hskLevel = 1),
                        Word("w6_8", "女儿", "nǚ'ér", "anak perempuan / putri", "Kosakata HSK 1", "她儿子很聪明。", "Tā érzi hěn cōngming", "Putranya sangat pintar.", hskLevel = 1)
                    ),
                    exercises = bab6Stage4Part1Exercises,
                    exercisesPart1 = bab6Stage4Part1Exercises,
                    exercisesPart2 = bab6Stage4Part2Exercises
                ),
                Lesson(
                    id = "u6_l5",
                    title = "Anak-anak & Anggota Keluarga",
                    subtitle = "Kosakata 孩子, 小朋友, 口",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 孩子, 小朋友, 口.",
                    newWords = listOf(
                        Word("w6_9", "孩子", "háizi", "anak", "Kosakata HSK 1", "你家有几口人。", "Nǐ jiā yǒu jǐ kǒurén", "Keluargamu ada berapa orang?", hskLevel = 1),
                        Word("w6_10", "小朋友", "xiǎopéngyǒu", "anak kecil / adik kecil", "Kosakata HSK 1", "你家有几口人。", "Nǐ jiā yǒu jǐ kǒurén", "Keluargamu ada berapa orang?", hskLevel = 1),
                        Word("w6_11", "口", "kǒu", "orang (anggota keluarga)", "Kosakata HSK 1", "你家有几口人。", "Nǐ jiā yǒu jǐ kǒurén", "Keluargamu ada berapa orang?", hskLevel = 1)
                    ),
                    exercises = bab6Stage5Part1Exercises,
                    exercisesPart1 = bab6Stage5Part1Exercises,
                    exercisesPart2 = bab6Stage5Part2Exercises
                ),
                Lesson(
                    id = "u6_l6",
                    title = "Rumah, Keluarga & Tinggal",
                    subtitle = "Kosakata 家, 家人, 住",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 家, 家人, 住.",
                    newWords = listOf(
                        Word("w6_12", "家", "jiā", "rumah / keluarga", "Kosakata HSK 1", "下班后我马上回家。", "Xiàbān hòu wǒ mǎshàng huíjiā", "Sepulang kerja saya langsung pulang ke rumah.", hskLevel = 1),
                        Word("w6_13", "家人", "jiārén", "anggota keluarga", "Kosakata HSK 1", "下班后我马上回家。", "Xiàbān hòu wǒ mǎshàng huíjiā", "Sepulang kerja saya langsung pulang ke rumah.", hskLevel = 1),
                        Word("w6_14", "住", "zhù", "tinggal", "Kosakata HSK 1", "下班后我马上回家。", "Xiàbān hòu wǒ mǎshàng huíjiā", "Sepulang kerja saya langsung pulang ke rumah.", hskLevel = 1)
                    ),
                    exercises = bab6Stage6Part1Exercises,
                    exercisesPart1 = bab6Stage6Part1Exercises,
                    exercisesPart2 = bab6Stage6Part2Exercises
                ),
                Lesson(
                    id = "u6_l7",
                    title = "Kamar & Meja",
                    subtitle = "Kosakata 房间, 桌子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 房间, 桌子.",
                    newWords = listOf(
                        Word("w6_15", "房间", "fángjiān", "kamar", "Kosakata HSK 1", "我房间很干净。", "Wǒ fángjiān hěn gānjìng", "Kamar saya sangat bersih.", hskLevel = 1),
                        Word("w6_16", "桌子", "zhuōzi", "meja", "Kosakata HSK 1", "我房间很干净。", "Wǒ fángjiān hěn gānjìng", "Kamar saya sangat bersih.", hskLevel = 1)
                    ),
                    exercises = bab6Stage7Part1Exercises,
                    exercisesPart1 = bab6Stage7Part1Exercises,
                    exercisesPart2 = bab6Stage7Part2Exercises
                ),
                Lesson(
                    id = "u6_l8",
                    title = "Kursi & Usia",
                    subtitle = "Kosakata 椅子, 岁",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 椅子, 岁.",
                    newWords = listOf(
                        Word("w6_17", "椅子", "yǐzi", "kursi", "Kosakata HSK 1", "请坐这把椅子。", "Qǐng zuò zhè bǎ yǐzi", "Silakan duduk di kursi ini.", hskLevel = 1),
                        Word("w6_18", "岁", "suì", "tahun (usia)", "Kosakata HSK 1", "请坐这把椅子。", "Qǐng zuò zhè bǎ yǐzi", "Silakan duduk di kursi ini.", hskLevel = 1)
                    ),
                    exercises = bab6Stage8Part1Exercises,
                    exercisesPart1 = bab6Stage8Part1Exercises,
                    exercisesPart2 = bab6Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_7",
            unitNumber = 7,
            title = "Makanan, Minuman & Kuliner",
            subtitle = "Makan, Minum & Air, Teh, Susu & Gelas, Nasi, Mi & Roti, Memasak, Bakpao & Pangsit",
            bannerTitle = "Makanan, Minuman & Kuliner",
            emoji = "",
            level = "Level 7 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u7_n1", "Makan, Minum & Air", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u7_l1"),
                PathNode("u7_n2", "Teh, Susu & Gelas", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u7_l2"),
                PathNode("u7_n3", "Nasi, Mi & Roti", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u7_l3"),
                PathNode("u7_n4", "Memasak, Bakpao & Pangsit", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u7_l4"),
                PathNode("u7_n5", "Telur & Masakan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u7_l5"),
                PathNode("u7_n6", "Buah & Apel", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u7_l6"),
                PathNode("u7_n7", "Enak, Restoran & Makan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u7_l7"),
                PathNode("u7_n8", "Kuis Cerita Bab 7", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u7_l1"),
                PathNode("u7_n9", "Review & Checkpoint Bab 7", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u7_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u7_l1",
                    title = "Makan, Minum & Air",
                    subtitle = "Kosakata 吃, 喝, 水",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 吃, 喝, 水.",
                    newWords = listOf(
                        Word("w7_1", "吃", "chī", "makan", "Kosakata HSK 1", "你想吃什么。", "Nǐ xiǎng chī shénme", "Kamu mau makan apa?", hskLevel = 1),
                        Word("w7_2", "喝", "hē", "minum", "Kosakata HSK 1", "你想吃什么。", "Nǐ xiǎng chī shénme", "Kamu mau makan apa?", hskLevel = 1),
                        Word("w7_3", "水", "shuǐ", "air", "Kosakata HSK 1", "你想吃什么。", "Nǐ xiǎng chī shénme", "Kamu mau makan apa?", hskLevel = 1)
                    ),
                    exercises = bab7Stage1Part1Exercises,
                    exercisesPart1 = bab7Stage1Part1Exercises,
                    exercisesPart2 = bab7Stage1Part2Exercises
                ),
                Lesson(
                    id = "u7_l2",
                    title = "Teh, Susu & Gelas",
                    subtitle = "Kosakata 茶, 牛奶, 杯子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 茶, 牛奶, 杯子.",
                    newWords = listOf(
                        Word("w7_4", "茶", "chá", "teh", "Kosakata HSK 1", "请喝一杯茶。", "Qǐng hē yì bēi chá", "Silakan minum secangkir teh.", hskLevel = 1),
                        Word("w7_5", "牛奶", "niúnǎi", "susu", "Kosakata HSK 1", "请喝一杯茶。", "Qǐng hē yì bēi chá", "Silakan minum secangkir teh.", hskLevel = 1),
                        Word("w7_6", "杯子", "bēizi", "gelas / cangkir", "Kosakata HSK 1", "请喝一杯茶。", "Qǐng hē yì bēi chá", "Silakan minum secangkir teh.", hskLevel = 1)
                    ),
                    exercises = bab7Stage2Part1Exercises,
                    exercisesPart1 = bab7Stage2Part1Exercises,
                    exercisesPart2 = bab7Stage2Part2Exercises
                ),
                Lesson(
                    id = "u7_l3",
                    title = "Nasi, Mi & Roti",
                    subtitle = "Kosakata 米饭, 面条儿, 面包",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 米饭, 面条儿, 面包.",
                    newWords = listOf(
                        Word("w7_7", "米饭", "mǐfàn", "nasi", "Kosakata HSK 1", "我爱吃米饭。", "Wǒ ài chī mǐfàn", "Saya suka makan nasi.", hskLevel = 1),
                        Word("w7_8", "面条儿", "miàntiáor", "mi", "Kosakata HSK 1", "我爱吃米饭。", "Wǒ ài chī mǐfàn", "Saya suka makan nasi.", hskLevel = 1),
                        Word("w7_9", "面包", "miànbāo", "roti", "Kosakata HSK 1", "我爱吃米饭。", "Wǒ ài chī mǐfàn", "Saya suka makan nasi.", hskLevel = 1)
                    ),
                    exercises = bab7Stage3Part1Exercises,
                    exercisesPart1 = bab7Stage3Part1Exercises,
                    exercisesPart2 = bab7Stage3Part2Exercises
                ),
                Lesson(
                    id = "u7_l4",
                    title = "Memasak, Bakpao & Pangsit",
                    subtitle = "Kosakata 做饭, 包子, 饺子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 做饭, 包子, 饺子.",
                    newWords = listOf(
                        Word("w7_10", "做饭", "zuò fàn", "memasak", "Kosakata HSK 1", "爸爸很会做饭。", "Bàba hěn huì zuòfàn", "Ayah sangat pandai memasak.", hskLevel = 1),
                        Word("w7_11", "包子", "bāozi", "bakpao", "Kosakata HSK 1", "爸爸很会做饭。", "Bàba hěn huì zuòfàn", "Ayah sangat pandai memasak.", hskLevel = 1),
                        Word("w7_12", "饺子", "jiǎozi", "pangsit / jiaozi", "Kosakata HSK 1", "爸爸很会做饭。", "Bàba hěn huì zuòfàn", "Ayah sangat pandai memasak.", hskLevel = 1)
                    ),
                    exercises = bab7Stage4Part1Exercises,
                    exercisesPart1 = bab7Stage4Part1Exercises,
                    exercisesPart2 = bab7Stage4Part2Exercises
                ),
                Lesson(
                    id = "u7_l5",
                    title = "Telur & Masakan",
                    subtitle = "Kosakata 鸡蛋, 菜",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 鸡蛋, 菜.",
                    newWords = listOf(
                        Word("w7_13", "鸡蛋", "jīdàn", "telur ayam", "Kosakata HSK 1", "我每天吃个鸡蛋。", "Wǒ měitiān chī gè jīdàn", "Saya setiap hari makan sebutir telur.", hskLevel = 1),
                        Word("w7_14", "菜", "cài", "masakan / sayur", "Kosakata HSK 1", "我每天吃个鸡蛋。", "Wǒ měitiān chī gè jīdàn", "Saya setiap hari makan sebutir telur.", hskLevel = 1)
                    ),
                    exercises = bab7Stage5Part1Exercises,
                    exercisesPart1 = bab7Stage5Part1Exercises,
                    exercisesPart2 = bab7Stage5Part2Exercises
                ),
                Lesson(
                    id = "u7_l6",
                    title = "Buah & Apel",
                    subtitle = "Kosakata 水果, 苹果",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 水果, 苹果.",
                    newWords = listOf(
                        Word("w7_15", "水果", "shuǐguǒ", "buah-buahan", "Kosakata HSK 1", "多吃新鲜水果。", "Duō chī xīnxiān shuǐguǒ", "Banyak makan buah segar.", hskLevel = 1),
                        Word("w7_16", "苹果", "píngguǒ", "apel", "Kosakata HSK 1", "多吃新鲜水果。", "Duō chī xīnxiān shuǐguǒ", "Banyak makan buah segar.", hskLevel = 1)
                    ),
                    exercises = bab7Stage6Part1Exercises,
                    exercisesPart1 = bab7Stage6Part1Exercises,
                    exercisesPart2 = bab7Stage6Part2Exercises
                ),
                Lesson(
                    id = "u7_l7",
                    title = "Enak, Restoran & Makan",
                    subtitle = "Kosakata 好吃, 饭店, 饭",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 好吃, 饭店, 饭.",
                    newWords = listOf(
                        Word("w7_17", "好吃", "hǎochī", "enak / lezat", "Kosakata HSK 1", "这道菜真好吃。", "Zhè dào cài zhēn hǎochī", "Hidangan ini benar-benar enak.", hskLevel = 1),
                        Word("w7_18", "饭店", "fàndiàn", "restoran", "Kosakata HSK 1", "这道菜真好吃。", "Zhè dào cài zhēn hǎochī", "Hidangan ini benar-benar enak.", hskLevel = 1),
                        Word("w7_19", "饭", "fàn", "makanan / nasi", "Kosakata HSK 1", "这道菜真好吃。", "Zhè dào cài zhēn hǎochī", "Hidangan ini benar-benar enak.", hskLevel = 1)
                    ),
                    exercises = bab7Stage7Part1Exercises,
                    exercisesPart1 = bab7Stage7Part1Exercises,
                    exercisesPart2 = bab7Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_8",
            unitNumber = 8,
            title = "Belanja, Harga & Pakaian",
            subtitle = "Membeli, Menjual & Barang, Toko & Supermarket, Uang & Satuan Harga, Total, Mahal & Murah",
            bannerTitle = "Belanja, Harga & Pakaian",
            emoji = "",
            level = "Level 8 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u8_n1", "Membeli, Menjual & Barang", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u8_l1"),
                PathNode("u8_n2", "Toko & Supermarket", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u8_l2"),
                PathNode("u8_n3", "Uang & Satuan Harga", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u8_l3"),
                PathNode("u8_n4", "Total, Mahal & Murah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u8_l4"),
                PathNode("u8_n5", "Terlalu, Pakaian & Memakai", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u8_l5"),
                PathNode("u8_n6", "Potong (Baju) & Baru", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u8_l6"),
                PathNode("u8_n7", "Sedikit & Agak", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u8_l7"),
                PathNode("u8_n8", "Beberapa & Setengah", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u8_l8"),
                PathNode("u8_n9", "Kuis Cerita Bab 8", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u8_l1"),
                PathNode("u8_n10", "Review & Checkpoint Bab 8", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u8_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u8_l1",
                    title = "Membeli, Menjual & Barang",
                    subtitle = "Kosakata 买, 卖, 东西",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 买, 卖, 东西.",
                    newWords = listOf(
                        Word("w8_1", "买", "mǎi", "membeli", "Kosakata HSK 1", "我想买些水果。", "Wǒ xiǎng mǎi xiē shuǐguǒ", "Saya ingin membeli sedikit buah.", hskLevel = 1),
                        Word("w8_2", "卖", "mài", "menjual", "Kosakata HSK 1", "我想买些水果。", "Wǒ xiǎng mǎi xiē shuǐguǒ", "Saya ingin membeli sedikit buah.", hskLevel = 1),
                        Word("w8_3", "东西", "dōngxi", "barang / sesuatu", "Kosakata HSK 1", "我想买些水果。", "Wǒ xiǎng mǎi xiē shuǐguǒ", "Saya ingin membeli sedikit buah.", hskLevel = 1)
                    ),
                    exercises = bab8Stage1Part1Exercises,
                    exercisesPart1 = bab8Stage1Part1Exercises,
                    exercisesPart2 = bab8Stage1Part2Exercises
                ),
                Lesson(
                    id = "u8_l2",
                    title = "Toko & Supermarket",
                    subtitle = "Kosakata 商店, 超市",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 商店, 超市.",
                    newWords = listOf(
                        Word("w8_4", "商店", "shāngdiàn", "toko", "Kosakata HSK 1", "前面有家商店。", "Qiánmiàn yǒu jiā shāngdiàn", "Di depan ada sebuah toko.", hskLevel = 1),
                        Word("w8_5", "超市", "chāoshì", "supermarket", "Kosakata HSK 1", "前面有家商店。", "Qiánmiàn yǒu jiā shāngdiàn", "Di depan ada sebuah toko.", hskLevel = 1)
                    ),
                    exercises = bab8Stage2Part1Exercises,
                    exercisesPart1 = bab8Stage2Part1Exercises,
                    exercisesPart2 = bab8Stage2Part2Exercises
                ),
                Lesson(
                    id = "u8_l3",
                    title = "Uang & Satuan Harga",
                    subtitle = "Kosakata 钱, 块, 元",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 钱, 块, 元.",
                    newWords = listOf(
                        Word("w8_6", "钱", "qián", "uang", "Kosakata HSK 1", "这个多少钱。", "Zhè gè duōshao qián", "Ini harganya berapa?", hskLevel = 1),
                        Word("w8_7", "块", "kuài", "yuan (lisan)", "Kosakata HSK 1", "这个多少钱。", "Zhè gè duōshao qián", "Ini harganya berapa?", hskLevel = 1),
                        Word("w8_8", "元", "yuán", "yuan (resmi)", "Kosakata HSK 1", "这个多少钱。", "Zhè gè duōshao qián", "Ini harganya berapa?", hskLevel = 1)
                    ),
                    exercises = bab8Stage3Part1Exercises,
                    exercisesPart1 = bab8Stage3Part1Exercises,
                    exercisesPart2 = bab8Stage3Part2Exercises
                ),
                Lesson(
                    id = "u8_l4",
                    title = "Total, Mahal & Murah",
                    subtitle = "Kosakata 一共, 贵, 便宜",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 一共, 贵, 便宜.",
                    newWords = listOf(
                        Word("w8_9", "一共", "yígòng", "total / semuanya", "Kosakata HSK 1", "一共多少钱呀。", "Yígòng duōshao qián ya", "Semuanya total berapa ya?", hskLevel = 1),
                        Word("w8_10", "贵", "guì", "mahal", "Kosakata HSK 1", "一共多少钱呀。", "Yígòng duōshao qián ya", "Semuanya total berapa ya?", hskLevel = 1),
                        Word("w8_11", "便宜", "piányi", "murah", "Kosakata HSK 1", "一共多少钱呀。", "Yígòng duōshao qián ya", "Semuanya total berapa ya?", hskLevel = 1)
                    ),
                    exercises = bab8Stage4Part1Exercises,
                    exercisesPart1 = bab8Stage4Part1Exercises,
                    exercisesPart2 = bab8Stage4Part2Exercises
                ),
                Lesson(
                    id = "u8_l5",
                    title = "Terlalu, Pakaian & Memakai",
                    subtitle = "Kosakata 太, 衣服, 穿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 太, 衣服, 穿.",
                    newWords = listOf(
                        Word("w8_12", "太", "tài", "terlalu / sangat", "Kosakata HSK 1", "这个太贵了。", "Zhè gè tài guì le", "Ini terlalu mahal.", hskLevel = 1),
                        Word("w8_13", "衣服", "yīfu", "pakaian / baju", "Kosakata HSK 1", "这个太贵了。", "Zhè gè tài guì le", "Ini terlalu mahal.", hskLevel = 1),
                        Word("w8_14", "穿", "chuān", "memakai (baju)", "Kosakata HSK 1", "这个太贵了。", "Zhè gè tài guì le", "Ini terlalu mahal.", hskLevel = 1)
                    ),
                    exercises = bab8Stage5Part1Exercises,
                    exercisesPart1 = bab8Stage5Part1Exercises,
                    exercisesPart2 = bab8Stage5Part2Exercises
                ),
                Lesson(
                    id = "u8_l6",
                    title = "Potong (Baju) & Baru",
                    subtitle = "Kosakata 件, 新",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 件, 新.",
                    newWords = listOf(
                        Word("w8_15", "件", "jiàn", "helai / potong (baju)", "Kosakata HSK 1", "我买两件衣服。", "Wǒ mǎi liǎng jiàn yīfu", "Saya beli dua potong baju.", hskLevel = 1),
                        Word("w8_16", "新", "xīn", "baru", "Kosakata HSK 1", "我买两件衣服。", "Wǒ mǎi liǎng jiàn yīfu", "Saya beli dua potong baju.", hskLevel = 1)
                    ),
                    exercises = bab8Stage6Part1Exercises,
                    exercisesPart1 = bab8Stage6Part1Exercises,
                    exercisesPart2 = bab8Stage6Part2Exercises
                ),
                Lesson(
                    id = "u8_l7",
                    title = "Sedikit & Agak",
                    subtitle = "Kosakata 一点儿, 有点儿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 一点儿, 有点儿.",
                    newWords = listOf(
                        Word("w8_17", "一点儿", "yìdiǎnr", "sedikit", "Kosakata HSK 1", "请便宜一点儿吧。", "Qǐng piányi yìdiǎnr ba", "Tolong murahkan sedikit ya.", hskLevel = 1),
                        Word("w8_18", "有点儿", "yǒudiǎnr", "agak", "Kosakata HSK 1", "请便宜一点儿吧。", "Qǐng piányi yìdiǎnr ba", "Tolong murahkan sedikit ya.", hskLevel = 1)
                    ),
                    exercises = bab8Stage7Part1Exercises,
                    exercisesPart1 = bab8Stage7Part1Exercises,
                    exercisesPart2 = bab8Stage7Part2Exercises
                ),
                Lesson(
                    id = "u8_l8",
                    title = "Beberapa & Setengah",
                    subtitle = "Kosakata 一些, 一半",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 一些, 一半.",
                    newWords = listOf(
                        Word("w8_19", "一些", "yìxiē", "beberapa / sejumlah", "Kosakata HSK 1", "我买了一些菜。", "Wǒ mǎi le yìxiē cài", "Saya membeli beberapa sayuran.", hskLevel = 1),
                        Word("w8_20", "一半", "yíbàn", "setengah / separuh", "Kosakata HSK 1", "我买了一些菜。", "Wǒ mǎi le yìxiē cài", "Saya membeli beberapa sayuran.", hskLevel = 1)
                    ),
                    exercises = bab8Stage8Part1Exercises,
                    exercisesPart1 = bab8Stage8Part1Exercises,
                    exercisesPart2 = bab8Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_9",
            unitNumber = 9,
            title = "Posisi, Arah & Lokasi",
            subtitle = "Atas & Bawah, Dalam & Luar, Depan & Di Depan, Belakang & Di Belakang",
            bannerTitle = "Posisi, Arah & Lokasi",
            emoji = "",
            level = "Level 9 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u9_n1", "Atas & Bawah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u9_l1"),
                PathNode("u9_n2", "Dalam & Luar", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u9_l2"),
                PathNode("u9_n3", "Depan & Di Depan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u9_l3"),
                PathNode("u9_n4", "Belakang & Di Belakang", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u9_l4"),
                PathNode("u9_n5", "Di Sini", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u9_l5"),
                PathNode("u9_n6", "Di Sana & Di Mana", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u9_l6"),
                PathNode("u9_n7", "Ini & Itu (Spesifik)", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u9_l7"),
                PathNode("u9_n8", "Yang Mana & Tiba", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u9_l8"),
                PathNode("u9_n9", "Kuis Cerita Bab 9", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u9_l1"),
                PathNode("u9_n10", "Review & Checkpoint Bab 9", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u9_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u9_l1",
                    title = "Atas & Bawah",
                    subtitle = "Kosakata 上, 下",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 上, 下.",
                    newWords = listOf(
                        Word("w9_1", "上", "shàng", "atas", "Kosakata HSK 1", "书在桌子上。", "Shū zài zhuōzi shàng", "Buku ada di atas meja.", hskLevel = 1),
                        Word("w9_2", "下", "xià", "bawah", "Kosakata HSK 1", "书在桌子上。", "Shū zài zhuōzi shàng", "Buku ada di atas meja.", hskLevel = 1)
                    ),
                    exercises = bab9Stage1Part1Exercises,
                    exercisesPart1 = bab9Stage1Part1Exercises,
                    exercisesPart2 = bab9Stage1Part2Exercises
                ),
                Lesson(
                    id = "u9_l2",
                    title = "Dalam & Luar",
                    subtitle = "Kosakata 里, 外边",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 里, 外边.",
                    newWords = listOf(
                        Word("w9_3", "里", "lǐ", "dalam", "Kosakata HSK 1", "水在杯子里。", "Shuǐ zài bēizi lǐ", "Air ada di dalam gelas.", hskLevel = 1),
                        Word("w9_4", "外边", "wàibian", "luar", "Kosakata HSK 1", "水在杯子里。", "Shuǐ zài bēizi lǐ", "Air ada di dalam gelas.", hskLevel = 1)
                    ),
                    exercises = bab9Stage2Part1Exercises,
                    exercisesPart1 = bab9Stage2Part1Exercises,
                    exercisesPart2 = bab9Stage2Part2Exercises
                ),
                Lesson(
                    id = "u9_l3",
                    title = "Depan & Di Depan",
                    subtitle = "Kosakata 前, 前面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 前, 前面.",
                    newWords = listOf(
                        Word("w9_5", "前", "qián", "depan / sebelum", "Kosakata HSK 1", "前边是公园。", "Qián biān shì gōngyuán", "Di depan adalah taman.", hskLevel = 1),
                        Word("w9_6", "前面", "qiánmiàn", "di depan", "Kosakata HSK 1", "前边是公园。", "Qián biān shì gōngyuán", "Di depan adalah taman.", hskLevel = 1)
                    ),
                    exercises = bab9Stage3Part1Exercises,
                    exercisesPart1 = bab9Stage3Part1Exercises,
                    exercisesPart2 = bab9Stage3Part2Exercises
                ),
                Lesson(
                    id = "u9_l4",
                    title = "Belakang & Di Belakang",
                    subtitle = "Kosakata 后, 后面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 后, 后面.",
                    newWords = listOf(
                        Word("w9_7", "后", "hòu", "belakang / sesudah", "Kosakata HSK 1", "饭后去散步。", "Fàn hòu qù sànbù", "Setelah makan pergi jalan santai.", hskLevel = 1),
                        Word("w9_8", "后面", "hòumiàn", "di belakang", "Kosakata HSK 1", "饭后去散步。", "Fàn hòu qù sànbù", "Setelah makan pergi jalan santai.", hskLevel = 1)
                    ),
                    exercises = bab9Stage4Part1Exercises,
                    exercisesPart1 = bab9Stage4Part1Exercises,
                    exercisesPart2 = bab9Stage4Part2Exercises
                ),
                Lesson(
                    id = "u9_l5",
                    title = "Di Sini",
                    subtitle = "Kosakata 这儿, 这里",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 这儿, 这里.",
                    newWords = listOf(
                        Word("w9_9", "这儿", "zhèr", "di sini (lisan)", "Kosakata HSK 1", "请坐在这儿。", "Qǐng zuò zài zhèr", "Silakan duduk di sini.", hskLevel = 1),
                        Word("w9_10", "这里", "zhèlǐ", "di sini", "Kosakata HSK 1", "请坐在这儿。", "Qǐng zuò zài zhèr", "Silakan duduk di sini.", hskLevel = 1)
                    ),
                    exercises = bab9Stage5Part1Exercises,
                    exercisesPart1 = bab9Stage5Part1Exercises,
                    exercisesPart2 = bab9Stage5Part2Exercises
                ),
                Lesson(
                    id = "u9_l6",
                    title = "Di Sana & Di Mana",
                    subtitle = "Kosakata 那儿, 哪儿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 那儿, 哪儿.",
                    newWords = listOf(
                        Word("w9_11", "那儿", "nàr", "di sana", "Kosakata HSK 1", "车站就在那儿。", "Chēzhàn jiù zài nàr", "Haltenya tepat di sana.", hskLevel = 1),
                        Word("w9_12", "哪儿", "nǎr", "di mana", "Kosakata HSK 1", "车站就在那儿。", "Chēzhàn jiù zài nàr", "Haltenya tepat di sana.", hskLevel = 1)
                    ),
                    exercises = bab9Stage6Part1Exercises,
                    exercisesPart1 = bab9Stage6Part1Exercises,
                    exercisesPart2 = bab9Stage6Part2Exercises
                ),
                Lesson(
                    id = "u9_l7",
                    title = "Ini & Itu (Spesifik)",
                    subtitle = "Kosakata 这个, 那个",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 这个, 那个.",
                    newWords = listOf(
                        Word("w9_13", "这个", "zhège", "yang ini", "Kosakata HSK 1", "我要买这个。", "Wǒ yào mǎi zhège", "Saya mau membeli yang ini.", hskLevel = 1),
                        Word("w9_14", "那个", "nàge", "yang itu", "Kosakata HSK 1", "我要买这个。", "Wǒ yào mǎi zhège", "Saya mau membeli yang ini.", hskLevel = 1)
                    ),
                    exercises = bab9Stage7Part1Exercises,
                    exercisesPart1 = bab9Stage7Part1Exercises,
                    exercisesPart2 = bab9Stage7Part2Exercises
                ),
                Lesson(
                    id = "u9_l8",
                    title = "Yang Mana & Tiba",
                    subtitle = "Kosakata 哪个, 到",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 哪个, 到.",
                    newWords = listOf(
                        Word("w9_15", "哪个", "nǎge", "yang mana", "Kosakata HSK 1", "你喜欢哪个颜色。", "Nǐ xǐhuan nǎge yánsè", "Kamu suka warna yang mana?", hskLevel = 1),
                        Word("w9_16", "到", "dào", "tiba / sampai", "Kosakata HSK 1", "你喜欢哪个颜色。", "Nǐ xǐhuan nǎge yánsè", "Kamu suka warna yang mana?", hskLevel = 1)
                    ),
                    exercises = bab9Stage8Part1Exercises,
                    exercisesPart1 = bab9Stage8Part1Exercises,
                    exercisesPart2 = bab9Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_10",
            unitNumber = 10,
            title = "Transportasi & Perjalanan",
            subtitle = "Kendaraan & Naik, Taksi & Menyetir, Menyetir Mobil & Kereta Api, Pesawat & Pergi",
            bannerTitle = "Transportasi & Perjalanan",
            emoji = "",
            level = "Level 10 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u10_n1", "Kendaraan & Naik", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u10_l1"),
                PathNode("u10_n2", "Taksi & Menyetir", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u10_l2"),
                PathNode("u10_n3", "Menyetir Mobil & Kereta Api", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u10_l3"),
                PathNode("u10_n4", "Pesawat & Pergi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u10_l4"),
                PathNode("u10_n5", "Datang & Pulang", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u10_l5"),
                PathNode("u10_n6", "Kuis Cerita Bab 10", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u10_l1"),
                PathNode("u10_n7", "Review & Checkpoint Bab 10", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u10_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u10_l1",
                    title = "Kendaraan & Naik",
                    subtitle = "Kosakata 车, 坐",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 车, 坐.",
                    newWords = listOf(
                        Word("w10_1", "车", "chē", "kendaraan / mobil", "Kosakata HSK 1", "路上车很多。", "Lùshàng chē hěn duō", "Di jalan kendaraan sangat banyak.", hskLevel = 1),
                        Word("w10_2", "坐", "zuò", "naik / duduk", "Kosakata HSK 1", "路上车很多。", "Lùshàng chē hěn duō", "Di jalan kendaraan sangat banyak.", hskLevel = 1)
                    ),
                    exercises = bab10Stage1Part1Exercises,
                    exercisesPart1 = bab10Stage1Part1Exercises,
                    exercisesPart2 = bab10Stage1Part2Exercises
                ),
                Lesson(
                    id = "u10_l2",
                    title = "Taksi & Menyetir",
                    subtitle = "Kosakata 出租车, 开",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 出租车, 开.",
                    newWords = listOf(
                        Word("w10_3", "出租车", "chūzūchē", "taksi", "Kosakata HSK 1", "我们打出租车去。", "Wǒmen dǎ chūzūchē qù", "Kita naik taksi ke sana.", hskLevel = 1),
                        Word("w10_4", "开", "kāi", "menyetir / membuka", "Kosakata HSK 1", "我们打出租车去。", "Wǒmen dǎ chūzūchē qù", "Kita naik taksi ke sana.", hskLevel = 1)
                    ),
                    exercises = bab10Stage2Part1Exercises,
                    exercisesPart1 = bab10Stage2Part1Exercises,
                    exercisesPart2 = bab10Stage2Part2Exercises
                ),
                Lesson(
                    id = "u10_l3",
                    title = "Menyetir Mobil & Kereta Api",
                    subtitle = "Kosakata 开车, 火车",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 开车, 火车.",
                    newWords = listOf(
                        Word("w10_5", "开车", "kāichē", "menyetir mobil", "Kosakata HSK 1", "开车请注意安全。", "Kāichē qǐng zhùyì ānquán", "Saat menyetir harap perhatikan keselamatan.", hskLevel = 1),
                        Word("w10_6", "火车", "huǒchē", "kereta api", "Kosakata HSK 1", "开车请注意安全。", "Kāichē qǐng zhùyì ānquán", "Saat menyetir harap perhatikan keselamatan.", hskLevel = 1)
                    ),
                    exercises = bab10Stage3Part1Exercises,
                    exercisesPart1 = bab10Stage3Part1Exercises,
                    exercisesPart2 = bab10Stage3Part2Exercises
                ),
                Lesson(
                    id = "u10_l4",
                    title = "Pesawat & Pergi",
                    subtitle = "Kosakata 飞机, 去",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 飞机, 去.",
                    newWords = listOf(
                        Word("w10_7", "飞机", "fēijī", "pesawat terbang", "Kosakata HSK 1", "我坐飞机回国。", "Wǒ zuò fēijī huíguó", "Saya pulang ke tanah air naik pesawat.", hskLevel = 1),
                        Word("w10_8", "去", "qù", "pergi", "Kosakata HSK 1", "我坐飞机回国。", "Wǒ zuò fēijī huíguó", "Saya pulang ke tanah air naik pesawat.", hskLevel = 1)
                    ),
                    exercises = bab10Stage4Part1Exercises,
                    exercisesPart1 = bab10Stage4Part1Exercises,
                    exercisesPart2 = bab10Stage4Part2Exercises
                ),
                Lesson(
                    id = "u10_l5",
                    title = "Datang & Pulang",
                    subtitle = "Kosakata 来, 回",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 来, 回.",
                    newWords = listOf(
                        Word("w10_9", "来", "lái", "datang", "Kosakata HSK 1", "欢迎你来我家。", "Huānyíng nǐ lái wǒjiā", "Selamat datang di rumah saya.", hskLevel = 1),
                        Word("w10_10", "回", "huí", "pulang / kembali", "Kosakata HSK 1", "欢迎你来我家。", "Huānyíng nǐ lái wǒjiā", "Selamat datang di rumah saya.", hskLevel = 1)
                    ),
                    exercises = bab10Stage5Part1Exercises,
                    exercisesPart1 = bab10Stage5Part1Exercises,
                    exercisesPart2 = bab10Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_11",
            unitNumber = 11,
            title = "Pendidikan, Sekolah & Belajar",
            subtitle = "Sekolah & SD, SMP/SMA & Universitas, Belajar & Pelajaran, Masuk Kelas & Pulang Kelas",
            bannerTitle = "Pendidikan, Sekolah & Belajar",
            emoji = "",
            level = "Level 11 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u11_n1", "Sekolah & SD", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u11_l1"),
                PathNode("u11_n2", "SMP/SMA & Universitas", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u11_l2"),
                PathNode("u11_n3", "Belajar & Pelajaran", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u11_l3"),
                PathNode("u11_n4", "Masuk Kelas & Pulang Kelas", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u11_l4"),
                PathNode("u11_n5", "Buku, Jilid & Toko Buku", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u11_l5"),
                PathNode("u11_n6", "Membaca & Belajar Membaca", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u11_l6"),
                PathNode("u11_n7", "Menulis & Aksara Hanzi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u11_l7"),
                PathNode("u11_n8", "Bahasa Mandarin", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u11_l8"),
                PathNode("u11_n9", "Kuis Cerita Bab 11", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u11_l1"),
                PathNode("u11_n10", "Review & Checkpoint Bab 11", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u11_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u11_l1",
                    title = "Sekolah & SD",
                    subtitle = "Kosakata 学校, 小学",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 学校, 小学.",
                    newWords = listOf(
                        Word("w11_1", "学校", "xuéxiào", "sekolah", "Kosakata HSK 1", "我们学校很漂亮。", "Wǒmen xuéxiào hěn piàoliang", "Sekolah kami sangat indah.", hskLevel = 1),
                        Word("w11_2", "小学", "xiǎoxué", "sekolah dasar (SD)", "Kosakata HSK 1", "我们学校很漂亮。", "Wǒmen xuéxiào hěn piàoliang", "Sekolah kami sangat indah.", hskLevel = 1)
                    ),
                    exercises = bab11Stage1Part1Exercises,
                    exercisesPart1 = bab11Stage1Part1Exercises,
                    exercisesPart2 = bab11Stage1Part2Exercises
                ),
                Lesson(
                    id = "u11_l2",
                    title = "SMP/SMA & Universitas",
                    subtitle = "Kosakata 中学, 大学",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 中学, 大学.",
                    newWords = listOf(
                        Word("w11_3", "中学", "zhōngxué", "sekolah menengah", "Kosakata HSK 1", "妹妹今年上中学。", "Mèimei jīnnián shàng zhōngxué", "Adik perempuan tahun ini masuk SMP.", hskLevel = 1),
                        Word("w11_4", "大学", "dàxué", "universitas", "Kosakata HSK 1", "妹妹今年上中学。", "Mèimei jīnnián shàng zhōngxué", "Adik perempuan tahun ini masuk SMP.", hskLevel = 1)
                    ),
                    exercises = bab11Stage2Part1Exercises,
                    exercisesPart1 = bab11Stage2Part1Exercises,
                    exercisesPart2 = bab11Stage2Part2Exercises
                ),
                Lesson(
                    id = "u11_l3",
                    title = "Belajar & Pelajaran",
                    subtitle = "Kosakata 学习, 课",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 学习, 课.",
                    newWords = listOf(
                        Word("w11_5", "学习", "xuéxí", "belajar", "Kosakata HSK 1", "我每天学习中文。", "Wǒ měitiān xuéxí Zhōngwén", "Saya setiap hari belajar bahasa Mandarin.", hskLevel = 1),
                        Word("w11_6", "课", "kè", "pelajaran / kelas", "Kosakata HSK 1", "我每天学习中文。", "Wǒ měitiān xuéxí Zhōngwén", "Saya setiap hari belajar bahasa Mandarin.", hskLevel = 1)
                    ),
                    exercises = bab11Stage3Part1Exercises,
                    exercisesPart1 = bab11Stage3Part1Exercises,
                    exercisesPart2 = bab11Stage3Part2Exercises
                ),
                Lesson(
                    id = "u11_l4",
                    title = "Masuk Kelas & Pulang Kelas",
                    subtitle = "Kosakata 上课, 下课",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 上课, 下课.",
                    newWords = listOf(
                        Word("w11_7", "上课", "shàngkè", "masuk kelas / mengajar", "Kosakata HSK 1", "八点准时上课。", "Bā diǎn zhǔnshí shàngkè", "Masuk kelas tepat pukul delapan.", hskLevel = 1),
                        Word("w11_8", "下课", "xiàkè", "selesai kelas", "Kosakata HSK 1", "八点准时上课。", "Bā diǎn zhǔnshí shàngkè", "Masuk kelas tepat pukul delapan.", hskLevel = 1)
                    ),
                    exercises = bab11Stage4Part1Exercises,
                    exercisesPart1 = bab11Stage4Part1Exercises,
                    exercisesPart2 = bab11Stage4Part2Exercises
                ),
                Lesson(
                    id = "u11_l5",
                    title = "Buku, Jilid & Toko Buku",
                    subtitle = "Kosakata 书, 本, 书店",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 书, 本, 书店.",
                    newWords = listOf(
                        Word("w11_9", "书", "shū", "buku", "Kosakata HSK 1", "这本书很好看。", "Zhè běn shū hěn hǎokàn", "Buku ini sangat menarik.", hskLevel = 1),
                        Word("w11_10", "本", "běn", "jilid / buah (buku)", "Kosakata HSK 1", "这本书很好看。", "Zhè běn shū hěn hǎokàn", "Buku ini sangat menarik.", hskLevel = 1),
                        Word("w11_11", "书店", "shūdiàn", "toko buku", "Kosakata HSK 1", "这本书很好看。", "Zhè běn shū hěn hǎokàn", "Buku ini sangat menarik.", hskLevel = 1)
                    ),
                    exercises = bab11Stage5Part1Exercises,
                    exercisesPart1 = bab11Stage5Part1Exercises,
                    exercisesPart2 = bab11Stage5Part2Exercises
                ),
                Lesson(
                    id = "u11_l6",
                    title = "Membaca & Belajar Membaca",
                    subtitle = "Kosakata 读, 读书",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 读, 读书.",
                    newWords = listOf(
                        Word("w11_12", "读", "dú", "membaca nyaring", "Kosakata HSK 1", "请跟我一起读。", "Qǐng gēn wǒ yìqǐ dú", "Silakan baca bersama saya.", hskLevel = 1),
                        Word("w11_13", "读书", "dúshū", "membaca buku / bersekolah", "Kosakata HSK 1", "请跟我一起读。", "Qǐng gēn wǒ yìqǐ dú", "Silakan baca bersama saya.", hskLevel = 1)
                    ),
                    exercises = bab11Stage6Part1Exercises,
                    exercisesPart1 = bab11Stage6Part1Exercises,
                    exercisesPart2 = bab11Stage6Part2Exercises
                ),
                Lesson(
                    id = "u11_l7",
                    title = "Menulis & Aksara Hanzi",
                    subtitle = "Kosakata 写, 汉字",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 写, 汉字.",
                    newWords = listOf(
                        Word("w11_14", "写", "xiě", "menulis", "Kosakata HSK 1", "请写你的名字。", "Qǐng xiě nǐ de míngzi", "Silakan tulis namamu.", hskLevel = 1),
                        Word("w11_15", "汉字", "Hànzì", "aksara Hanzi", "Kosakata HSK 1", "请写你的名字。", "Qǐng xiě nǐ de míngzi", "Silakan tulis namamu.", hskLevel = 1)
                    ),
                    exercises = bab11Stage7Part1Exercises,
                    exercisesPart1 = bab11Stage7Part1Exercises,
                    exercisesPart2 = bab11Stage7Part2Exercises
                ),
                Lesson(
                    id = "u11_l8",
                    title = "Bahasa Mandarin",
                    subtitle = "Kosakata 汉语, 中文",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 汉语, 中文.",
                    newWords = listOf(
                        Word("w11_16", "汉语", "Hànyǔ", "bahasa Mandarin (lisan)", "Kosakata HSK 1", "我正在学汉语。", "Wǒ zhèngzài xué Hànyǔ", "Saya sedang belajar bahasa Mandarin.", hskLevel = 1),
                        Word("w11_17", "中文", "Zhōngwén", "bahasa Mandarin (umum)", "Kosakata HSK 1", "我正在学汉语。", "Wǒ zhèngzài xué Hànyǔ", "Saya sedang belajar bahasa Mandarin.", hskLevel = 1)
                    ),
                    exercises = bab11Stage8Part1Exercises,
                    exercisesPart1 = bab11Stage8Part1Exercises,
                    exercisesPart2 = bab11Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_12",
            unitNumber = 12,
            title = "Kantor & Dunia Kerja",
            subtitle = "Bekerja & Perusahaan, Berangkat & Pulang Kerja, Sibuk & Urusan, Komputer & Tuan",
            bannerTitle = "Kantor & Dunia Kerja",
            emoji = "",
            level = "Level 12 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u12_n1", "Bekerja & Perusahaan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u12_l1"),
                PathNode("u12_n2", "Berangkat & Pulang Kerja", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u12_l2"),
                PathNode("u12_n3", "Sibuk & Urusan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u12_l3"),
                PathNode("u12_n4", "Komputer & Tuan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u12_l4"),
                PathNode("u12_n5", "Nyonya & Mencari", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u12_l5"),
                PathNode("u12_n6", "Mengerjakan & Memberi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u12_l6"),
                PathNode("u12_n7", "Tidak Apa-apa", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u12_l7"),
                PathNode("u12_n8", "Kuis Cerita Bab 12", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u12_l1"),
                PathNode("u12_n9", "Review & Checkpoint Bab 12", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u12_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u12_l1",
                    title = "Bekerja & Perusahaan",
                    subtitle = "Kosakata 工作, 公司",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 工作, 公司.",
                    newWords = listOf(
                        Word("w12_1", "工作", "gōngzuò", "bekerja / pekerjaan", "Kosakata HSK 1", "我很喜欢这份工作。", "Wǒ hěn xǐhuan zhèfèn gōngzuò", "Saya sangat menyukai pekerjaan ini.", hskLevel = 1),
                        Word("w12_2", "公司", "gōngsī", "perusahaan / kantor", "Kosakata HSK 1", "我很喜欢这份工作。", "Wǒ hěn xǐhuan zhèfèn gōngzuò", "Saya sangat menyukai pekerjaan ini.", hskLevel = 1)
                    ),
                    exercises = bab12Stage1Part1Exercises,
                    exercisesPart1 = bab12Stage1Part1Exercises,
                    exercisesPart2 = bab12Stage1Part2Exercises
                ),
                Lesson(
                    id = "u12_l2",
                    title = "Berangkat & Pulang Kerja",
                    subtitle = "Kosakata 上班, 下班",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 上班, 下班.",
                    newWords = listOf(
                        Word("w12_3", "上班", "shàngbān", "berangkat kerja", "Kosakata HSK 1", "我九点上班。", "Wǒ jiǔ diǎn shàngbān", "Saya masuk kerja pukul sembilan.", hskLevel = 1),
                        Word("w12_4", "下班", "xiàbān", "pulang kerja", "Kosakata HSK 1", "我九点上班。", "Wǒ jiǔ diǎn shàngbān", "Saya masuk kerja pukul sembilan.", hskLevel = 1)
                    ),
                    exercises = bab12Stage2Part1Exercises,
                    exercisesPart1 = bab12Stage2Part1Exercises,
                    exercisesPart2 = bab12Stage2Part2Exercises
                ),
                Lesson(
                    id = "u12_l3",
                    title = "Sibuk & Urusan",
                    subtitle = "Kosakata 忙, 事",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 忙, 事.",
                    newWords = listOf(
                        Word("w12_5", "忙", "máng", "sibuk", "Kosakata HSK 1", "最近工作很忙。", "Zuìjìn gōngzuò hěn máng", "Belakangan ini pekerjaan sangat sibuk.", hskLevel = 1),
                        Word("w12_6", "事", "shì", "urusan / hal", "Kosakata HSK 1", "最近工作很忙。", "Zuìjìn gōngzuò hěn máng", "Belakangan ini pekerjaan sangat sibuk.", hskLevel = 1)
                    ),
                    exercises = bab12Stage3Part1Exercises,
                    exercisesPart1 = bab12Stage3Part1Exercises,
                    exercisesPart2 = bab12Stage3Part2Exercises
                ),
                Lesson(
                    id = "u12_l4",
                    title = "Komputer & Tuan",
                    subtitle = "Kosakata 电脑, 先生",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 电脑, 先生.",
                    newWords = listOf(
                        Word("w12_7", "电脑", "diànnǎo", "komputer / laptop", "Kosakata HSK 1", "我用电脑办公。", "Wǒ yòng diànnǎo bàngōng", "Saya bekerja menggunakan komputer.", hskLevel = 1),
                        Word("w12_8", "先生", "xiānsheng", "Tuan / Bapak", "Kosakata HSK 1", "我用电脑办公。", "Wǒ yòng diànnǎo bàngōng", "Saya bekerja menggunakan komputer.", hskLevel = 1)
                    ),
                    exercises = bab12Stage4Part1Exercises,
                    exercisesPart1 = bab12Stage4Part1Exercises,
                    exercisesPart2 = bab12Stage4Part2Exercises
                ),
                Lesson(
                    id = "u12_l5",
                    title = "Nyonya & Mencari",
                    subtitle = "Kosakata 女士, 找",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 女士, 找.",
                    newWords = listOf(
                        Word("w12_9", "女士", "nǚshì", "Nyonya / Ibu", "Kosakata HSK 1", "陈女士请进。", "Chén nǚshì qǐng jìn", "Ibu Chen, silakan masuk.", hskLevel = 1),
                        Word("w12_10", "找", "zhǎo", "mencari", "Kosakata HSK 1", "陈女士请进。", "Chén nǚshì qǐng jìn", "Ibu Chen, silakan masuk.", hskLevel = 1)
                    ),
                    exercises = bab12Stage5Part1Exercises,
                    exercisesPart1 = bab12Stage5Part1Exercises,
                    exercisesPart2 = bab12Stage5Part2Exercises
                ),
                Lesson(
                    id = "u12_l6",
                    title = "Mengerjakan & Memberi",
                    subtitle = "Kosakata 做, 给",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 做, 给.",
                    newWords = listOf(
                        Word("w12_11", "做", "zuò", "melakukan / membuat", "Kosakata HSK 1", "你在做什么。", "Nǐ zài zuò shénme", "Kamu sedang mengerjakan apa?", hskLevel = 1),
                        Word("w12_12", "给", "gěi", "memberi / untuk", "Kosakata HSK 1", "你在做什么。", "Nǐ zài zuò shénme", "Kamu sedang mengerjakan apa?", hskLevel = 1)
                    ),
                    exercises = bab12Stage6Part1Exercises,
                    exercisesPart1 = bab12Stage6Part1Exercises,
                    exercisesPart2 = bab12Stage6Part2Exercises
                ),
                Lesson(
                    id = "u12_l7",
                    title = "Tidak Apa-apa",
                    subtitle = "Kosakata 没关系, 没事",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 没关系, 没事.",
                    newWords = listOf(
                        Word("w12_13", "没关系", "méi guānxi", "tidak apa-apa", "Kosakata HSK 1", "没关系下次注意就好。", "Méiguānxi xiàcì zhùyì jiù hǎo", "Tidak apa-apa, lain kali hati-hati saja.", hskLevel = 1),
                        Word("w12_14", "没事", "méishì", "tidak masalah / santai saja", "Kosakata HSK 1", "没关系下次注意就好。", "Méiguānxi xiàcì zhùyì jiù hǎo", "Tidak apa-apa, lain kali hati-hati saja.", hskLevel = 1)
                    ),
                    exercises = bab12Stage7Part1Exercises,
                    exercisesPart1 = bab12Stage7Part1Exercises,
                    exercisesPart2 = bab12Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_13",
            unitNumber = 13,
            title = "Cuaca & Musim Sehari-hari",
            subtitle = "Cuaca & Hari, Bagaimana & Panas, Dingin & Hujan, Turun Hujan & Salju",
            bannerTitle = "Cuaca & Musim Sehari-hari",
            emoji = "",
            level = "Level 13 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u13_n1", "Cuaca & Hari", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u13_l1"),
                PathNode("u13_n2", "Bagaimana & Panas", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u13_l2"),
                PathNode("u13_n3", "Dingin & Hujan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u13_l3"),
                PathNode("u13_n4", "Turun Hujan & Salju", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u13_l4"),
                PathNode("u13_n5", "Turun Salju, Sangat & Sungguh", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u13_l5"),
                PathNode("u13_n6", "Kuis Cerita Bab 13", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u13_l1"),
                PathNode("u13_n7", "Review & Checkpoint Bab 13", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u13_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u13_l1",
                    title = "Cuaca & Hari",
                    subtitle = "Kosakata 天气, 天",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 天气, 天.",
                    newWords = listOf(
                        Word("w13_1", "天气", "tiānqì", "cuaca", "Kosakata HSK 1", "今天天气很舒服。", "Jīntiān tiānqì hěn shūfu", "Cuaca hari ini sangat nyaman.", hskLevel = 1),
                        Word("w13_2", "天", "tiān", "hari / langit", "Kosakata HSK 1", "今天天气很舒服。", "Jīntiān tiānqì hěn shūfu", "Cuaca hari ini sangat nyaman.", hskLevel = 1)
                    ),
                    exercises = bab13Stage1Part1Exercises,
                    exercisesPart1 = bab13Stage1Part1Exercises,
                    exercisesPart2 = bab13Stage1Part2Exercises
                ),
                Lesson(
                    id = "u13_l2",
                    title = "Bagaimana & Panas",
                    subtitle = "Kosakata 怎么样, 热",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 怎么样, 热.",
                    newWords = listOf(
                        Word("w13_3", "怎么样", "zěnmeyàng", "bagaimana", "Kosakata HSK 1", "明天天气怎么样。", "Míngtiān tiānqì zěnmeyàng", "Besok cuacanya bagaimana?", hskLevel = 1),
                        Word("w13_4", "热", "rè", "panas", "Kosakata HSK 1", "明天天气怎么样。", "Míngtiān tiānqì zěnmeyàng", "Besok cuacanya bagaimana?", hskLevel = 1)
                    ),
                    exercises = bab13Stage2Part1Exercises,
                    exercisesPart1 = bab13Stage2Part1Exercises,
                    exercisesPart2 = bab13Stage2Part2Exercises
                ),
                Lesson(
                    id = "u13_l3",
                    title = "Dingin & Hujan",
                    subtitle = "Kosakata 冷, 雨",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 冷, 雨.",
                    newWords = listOf(
                        Word("w13_5", "冷", "lěng", "dingin", "Kosakata HSK 1", "今天早上很冷。", "Jīntiān zǎoshang hěn lěng", "Pagi hari ini sangat dingin.", hskLevel = 1),
                        Word("w13_6", "雨", "yǔ", "hujan", "Kosakata HSK 1", "今天早上很冷。", "Jīntiān zǎoshang hěn lěng", "Pagi hari ini sangat dingin.", hskLevel = 1)
                    ),
                    exercises = bab13Stage3Part1Exercises,
                    exercisesPart1 = bab13Stage3Part1Exercises,
                    exercisesPart2 = bab13Stage3Part2Exercises
                ),
                Lesson(
                    id = "u13_l4",
                    title = "Turun Hujan & Salju",
                    subtitle = "Kosakata 下雨, 雪",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 下雨, 雪.",
                    newWords = listOf(
                        Word("w13_7", "下雨", "xià yǔ", "turun hujan", "Kosakata HSK 1", "外面开始下雨了。", "Wàimiàn kāishǐ xiàyǔ le", "Di luar mulai turun hujan.", hskLevel = 1),
                        Word("w13_8", "雪", "xuě", "salju", "Kosakata HSK 1", "外面开始下雨了。", "Wàimiàn kāishǐ xiàyǔ le", "Di luar mulai turun hujan.", hskLevel = 1)
                    ),
                    exercises = bab13Stage4Part1Exercises,
                    exercisesPart1 = bab13Stage4Part1Exercises,
                    exercisesPart2 = bab13Stage4Part2Exercises
                ),
                Lesson(
                    id = "u13_l5",
                    title = "Turun Salju, Sangat & Sungguh",
                    subtitle = "Kosakata 下雪, 非常, 真",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 下雪, 非常, 真.",
                    newWords = listOf(
                        Word("w13_9", "下雪", "xià xuě", "turun salju", "Kosakata HSK 1", "北京冬天会下雪。", "Běijīng dōngtiān huì xiàxuě", "Di Beijing musim dingin turun salju.", hskLevel = 1),
                        Word("w13_10", "非常", "fēicháng", "sangat", "Kosakata HSK 1", "北京冬天会下雪。", "Běijīng dōngtiān huì xiàxuě", "Di Beijing musim dingin turun salju.", hskLevel = 1),
                        Word("w13_11", "真", "zhēn", "sungguh / benar-benar", "Kosakata HSK 1", "北京冬天会下雪。", "Běijīng dōngtiān huì xiàxuě", "Di Beijing musim dingin turun salju.", hskLevel = 1)
                    ),
                    exercises = bab13Stage5Part1Exercises,
                    exercisesPart1 = bab13Stage5Part1Exercises,
                    exercisesPart2 = bab13Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_14",
            unitNumber = 14,
            title = "Hobi, Hiburan & Hewan Peliharaan",
            subtitle = "Suka & Cinta, Bermain & Seru, Mendengar & Lagu, Menyanyi & Merdu",
            bannerTitle = "Hobi, Hiburan & Hewan Peliharaan",
            emoji = "",
            level = "Level 14 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u14_n1", "Suka & Cinta", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u14_l1"),
                PathNode("u14_n2", "Bermain & Seru", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u14_l2"),
                PathNode("u14_n3", "Mendengar & Lagu", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u14_l3"),
                PathNode("u14_n4", "Menyanyi & Merdu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u14_l4"),
                PathNode("u14_n5", "Televisi & Film", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u14_l5"),
                PathNode("u14_n6", "Bioskop & Bagus Ditonton", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u14_l6"),
                PathNode("u14_n7", "Anjing & Kucing", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u14_l7"),
                PathNode("u14_n8", "Ekor (Satuan) & Cantik", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u14_l8"),
                PathNode("u14_n9", "Kuis Cerita Bab 14", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u14_l1"),
                PathNode("u14_n10", "Review & Checkpoint Bab 14", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u14_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u14_l1",
                    title = "Suka & Cinta",
                    subtitle = "Kosakata 喜欢, 爱",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 喜欢, 爱.",
                    newWords = listOf(
                        Word("w14_1", "喜欢", "xǐhuan", "suka", "Kosakata HSK 1", "我喜欢喝咖啡。", "Wǒ xǐhuan hē kāfēi", "Saya suka minum kopi.", hskLevel = 1),
                        Word("w14_2", "爱", "ài", "cinta / gemar", "Kosakata HSK 1", "我喜欢喝咖啡。", "Wǒ xǐhuan hē kāfēi", "Saya suka minum kopi.", hskLevel = 1)
                    ),
                    exercises = bab14Stage1Part1Exercises,
                    exercisesPart1 = bab14Stage1Part1Exercises,
                    exercisesPart2 = bab14Stage1Part2Exercises
                ),
                Lesson(
                    id = "u14_l2",
                    title = "Bermain & Seru",
                    subtitle = "Kosakata 玩, 好玩儿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 玩, 好玩儿.",
                    newWords = listOf(
                        Word("w14_3", "玩", "wán", "bermain / jalan-jalan", "Kosakata HSK 1", "周末去公园玩。", "Zhōumò qù gōngyuán wán", "Akhir pekan pergi main ke taman.", hskLevel = 1),
                        Word("w14_4", "好玩儿", "hǎowánr", "seru / menyenangkan", "Kosakata HSK 1", "周末去公园玩。", "Zhōumò qù gōngyuán wán", "Akhir pekan pergi main ke taman.", hskLevel = 1)
                    ),
                    exercises = bab14Stage2Part1Exercises,
                    exercisesPart1 = bab14Stage2Part1Exercises,
                    exercisesPart2 = bab14Stage2Part2Exercises
                ),
                Lesson(
                    id = "u14_l3",
                    title = "Mendengar & Lagu",
                    subtitle = "Kosakata 听, 歌",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 听, 歌.",
                    newWords = listOf(
                        Word("w14_5", "听", "tīng", "mendengarkan", "Kosakata HSK 1", "我喜欢听中文歌。", "Wǒ xǐhuan tīng Zhōngwén gē", "Saya suka mendengarkan lagu Mandarin.", hskLevel = 1),
                        Word("w14_6", "歌", "gē", "lagu", "Kosakata HSK 1", "我喜欢听中文歌。", "Wǒ xǐhuan tīng Zhōngwén gē", "Saya suka mendengarkan lagu Mandarin.", hskLevel = 1)
                    ),
                    exercises = bab14Stage3Part1Exercises,
                    exercisesPart1 = bab14Stage3Part1Exercises,
                    exercisesPart2 = bab14Stage3Part2Exercises
                ),
                Lesson(
                    id = "u14_l4",
                    title = "Menyanyi & Merdu",
                    subtitle = "Kosakata 唱, 好听",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 唱, 好听.",
                    newWords = listOf(
                        Word("w14_7", "唱", "chàng", "menyanyi", "Kosakata HSK 1", "她唱得真好。", "Tā chàng de zhēn hǎo", "Dia menyanyi dengan sangat bagus.", hskLevel = 1),
                        Word("w14_8", "好听", "hǎotīng", "enak didengar / merdu", "Kosakata HSK 1", "她唱得真好。", "Tā chàng de zhēn hǎo", "Dia menyanyi dengan sangat bagus.", hskLevel = 1)
                    ),
                    exercises = bab14Stage4Part1Exercises,
                    exercisesPart1 = bab14Stage4Part1Exercises,
                    exercisesPart2 = bab14Stage4Part2Exercises
                ),
                Lesson(
                    id = "u14_l5",
                    title = "Televisi & Film",
                    subtitle = "Kosakata 电视, 电影",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 电视, 电影.",
                    newWords = listOf(
                        Word("w14_9", "电视", "diànshì", "televisi", "Kosakata HSK 1", "晚饭后看一会儿电视。", "Wǎnfàn hòu kàn yíhuìr diànshì", "Setelah makan malam menonton TV sebentar.", hskLevel = 1),
                        Word("w14_10", "电影", "diànyǐng", "film", "Kosakata HSK 1", "晚饭后看一会儿电视。", "Wǎnfàn hòu kàn yíhuìr diànshì", "Setelah makan malam menonton TV sebentar.", hskLevel = 1)
                    ),
                    exercises = bab14Stage5Part1Exercises,
                    exercisesPart1 = bab14Stage5Part1Exercises,
                    exercisesPart2 = bab14Stage5Part2Exercises
                ),
                Lesson(
                    id = "u14_l6",
                    title = "Bioskop & Bagus Ditonton",
                    subtitle = "Kosakata 电影院, 好看",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 电影院, 好看.",
                    newWords = listOf(
                        Word("w14_11", "电影院", "diànyǐngyuàn", "bioskop", "Kosakata HSK 1", "商场楼上有电影院。", "Shāngchǎng lóushàng yǒu diànyǐngyuàn", "Di lantai atas mal ada bioskop.", hskLevel = 1),
                        Word("w14_12", "好看", "hǎokàn", "bagus / menarik (dilihat)", "Kosakata HSK 1", "商场楼上有电影院。", "Shāngchǎng lóushàng yǒu diànyǐngyuàn", "Di lantai atas mal ada bioskop.", hskLevel = 1)
                    ),
                    exercises = bab14Stage6Part1Exercises,
                    exercisesPart1 = bab14Stage6Part1Exercises,
                    exercisesPart2 = bab14Stage6Part2Exercises
                ),
                Lesson(
                    id = "u14_l7",
                    title = "Anjing & Kucing",
                    subtitle = "Kosakata 狗, 猫",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 狗, 猫.",
                    newWords = listOf(
                        Word("w14_13", "狗", "gǒu", "anjing", "Kosakata HSK 1", "我家养了小狗。", "Wǒjiā yǎng le xiǎo gǒu", "Rumah saya memelihara anak anjing.", hskLevel = 1),
                        Word("w14_14", "猫", "māo", "kucing", "Kosakata HSK 1", "我家养了小狗。", "Wǒjiā yǎng le xiǎo gǒu", "Rumah saya memelihara anak anjing.", hskLevel = 1)
                    ),
                    exercises = bab14Stage7Part1Exercises,
                    exercisesPart1 = bab14Stage7Part1Exercises,
                    exercisesPart2 = bab14Stage7Part2Exercises
                ),
                Lesson(
                    id = "u14_l8",
                    title = "Ekor (Satuan) & Cantik",
                    subtitle = "Kosakata 只, 漂亮",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 只, 漂亮.",
                    newWords = listOf(
                        Word("w14_15", "只", "zhī", "ekor (kata satuan hewan)", "Kosakata HSK 1", "树上有两只小鸟。", "Shùshàng yǒu liǎng zhī xiǎoniǎo", "Di atas pohon ada dua ekor burung kecil.", hskLevel = 1),
                        Word("w14_16", "漂亮", "piàoliang", "cantik / indah", "Kosakata HSK 1", "树上有两只小鸟。", "Shùshàng yǒu liǎng zhī xiǎoniǎo", "Di atas pohon ada dua ekor burung kecil.", hskLevel = 1)
                    ),
                    exercises = bab14Stage8Part1Exercises,
                    exercisesPart1 = bab14Stage8Part1Exercises,
                    exercisesPart2 = bab14Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_15",
            unitNumber = 15,
            title = "Komunikasi, Sopan Santun & Perasaan",
            subtitle = "Telepon & Ponsel, Halo (Telepon) & Berbicara, Silakan & Permisi Tanya, Bertanya, Pertanyaan & Anda",
            bannerTitle = "Komunikasi, Sopan Santun & Perasaan",
            emoji = "",
            level = "Level 15 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u15_n1", "Telepon & Ponsel", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u15_l1"),
                PathNode("u15_n2", "Halo (Telepon) & Berbicara", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u15_l2"),
                PathNode("u15_n3", "Silakan & Permisi Tanya", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u15_l3"),
                PathNode("u15_n4", "Bertanya, Pertanyaan & Anda", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u15_l4"),
                PathNode("u15_n5", "Terima Kasih & Sama-sama", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u15_l5"),
                PathNode("u15_n6", "Maaf & Tidak Apa-apa", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u15_l6"),
                PathNode("u15_n7", "Mengenal & Senang", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u15_l7"),
                PathNode("u15_n8", "Tahu & Merasa", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u15_l8"),
                PathNode("u15_n9", "Kuis Cerita Bab 15", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u15_l1"),
                PathNode("u15_n10", "Review & Checkpoint Bab 15", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u15_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u15_l1",
                    title = "Telepon & Ponsel",
                    subtitle = "Kosakata 电话, 手机",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 电话, 手机.",
                    newWords = listOf(
                        Word("w15_1", "电话", "diànhuà", "telepon", "Kosakata HSK 1", "我给妈妈打电话。", "Wǒ gěi māma dǎ diànhuà", "Saya menelepon ibu.", hskLevel = 1),
                        Word("w15_2", "手机", "shǒujī", "ponsel / HP", "Kosakata HSK 1", "我给妈妈打电话。", "Wǒ gěi māma dǎ diànhuà", "Saya menelepon ibu.", hskLevel = 1)
                    ),
                    exercises = bab15Stage1Part1Exercises,
                    exercisesPart1 = bab15Stage1Part1Exercises,
                    exercisesPart2 = bab15Stage1Part2Exercises
                ),
                Lesson(
                    id = "u15_l2",
                    title = "Halo (Telepon) & Berbicara",
                    subtitle = "Kosakata 喂, 说话",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 喂, 说话.",
                    newWords = listOf(
                        Word("w15_3", "喂", "wèi", "halo (saat menelepon)", "Kosakata HSK 1", "喂请问您是哪位。", "Wèi qǐngwèn nín shì nǎwèi", "Halo, permisi ini dengan siapa?", hskLevel = 1),
                        Word("w15_4", "说话", "shuōhuà", "berbicara", "Kosakata HSK 1", "喂请问您是哪位。", "Wèi qǐngwèn nín shì nǎwèi", "Halo, permisi ini dengan siapa?", hskLevel = 1)
                    ),
                    exercises = bab15Stage2Part1Exercises,
                    exercisesPart1 = bab15Stage2Part1Exercises,
                    exercisesPart2 = bab15Stage2Part2Exercises
                ),
                Lesson(
                    id = "u15_l3",
                    title = "Silakan & Permisi Tanya",
                    subtitle = "Kosakata 请, 请问",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 请, 请问.",
                    newWords = listOf(
                        Word("w15_5", "请", "qǐng", "silakan / tolong", "Kosakata HSK 1", "请进请坐喝茶。", "Qǐng jìn qǐng zuò hēchá", "Silakan masuk, silakan duduk minum teh.", hskLevel = 1),
                        Word("w15_6", "请问", "qǐngwèn", "permisi tanya", "Kosakata HSK 1", "请进请坐喝茶。", "Qǐng jìn qǐng zuò hēchá", "Silakan masuk, silakan duduk minum teh.", hskLevel = 1)
                    ),
                    exercises = bab15Stage3Part1Exercises,
                    exercisesPart1 = bab15Stage3Part1Exercises,
                    exercisesPart2 = bab15Stage3Part2Exercises
                ),
                Lesson(
                    id = "u15_l4",
                    title = "Bertanya, Pertanyaan & Anda",
                    subtitle = "Kosakata 问, 问题, 您",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 问, 问题, 您.",
                    newWords = listOf(
                        Word("w15_7", "问", "wèn", "bertanya", "Kosakata HSK 1", "有不懂的就问。", "Yǒu bùdǒng de jiù wèn", "Kalau ada yang tidak paham langsung tanya.", hskLevel = 1),
                        Word("w15_8", "问题", "wèntí", "pertanyaan / masalah", "Kosakata HSK 1", "有不懂的就问。", "Yǒu bùdǒng de jiù wèn", "Kalau ada yang tidak paham langsung tanya.", hskLevel = 1),
                        Word("w15_9", "您", "nín", "Anda (sopan)", "Kosakata HSK 1", "有不懂的就问。", "Yǒu bùdǒng de jiù wèn", "Kalau ada yang tidak paham langsung tanya.", hskLevel = 1)
                    ),
                    exercises = bab15Stage4Part1Exercises,
                    exercisesPart1 = bab15Stage4Part1Exercises,
                    exercisesPart2 = bab15Stage4Part2Exercises
                ),
                Lesson(
                    id = "u15_l5",
                    title = "Terima Kasih & Sama-sama",
                    subtitle = "Kosakata 谢谢, 不客气",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 谢谢, 不客气.",
                    newWords = listOf(
                        Word("w15_10", "谢谢", "xièxie", "terima kasih", "Kosakata HSK 1", "谢谢你帮我忙。", "Xièxie nǐ bāng wǒ máng", "Terima kasih sudah membantu saya.", hskLevel = 1),
                        Word("w15_11", "不客气", "bú kèqi", "sama-sama", "Kosakata HSK 1", "谢谢你帮我忙。", "Xièxie nǐ bāng wǒ máng", "Terima kasih sudah membantu saya.", hskLevel = 1)
                    ),
                    exercises = bab15Stage5Part1Exercises,
                    exercisesPart1 = bab15Stage5Part1Exercises,
                    exercisesPart2 = bab15Stage5Part2Exercises
                ),
                Lesson(
                    id = "u15_l6",
                    title = "Maaf & Tidak Apa-apa",
                    subtitle = "Kosakata 对不起, 没关系",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 对不起, 没关系.",
                    newWords = listOf(
                        Word("w15_12", "对不起", "duìbuqǐ", "maaf", "Kosakata HSK 1", "对不起我来晚了。", "Duìbuqǐ wǒ lái wǎn le", "Maaf saya datang terlambat.", hskLevel = 1),
                        Word("w15_13", "没关系", "méi guānxi", "tidak apa-apa", "Kosakata HSK 1", "对不起我来晚了。", "Duìbuqǐ wǒ lái wǎn le", "Maaf saya datang terlambat.", hskLevel = 1)
                    ),
                    exercises = bab15Stage6Part1Exercises,
                    exercisesPart1 = bab15Stage6Part1Exercises,
                    exercisesPart2 = bab15Stage6Part2Exercises
                ),
                Lesson(
                    id = "u15_l7",
                    title = "Mengenal & Senang",
                    subtitle = "Kosakata 认识, 高兴",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 认识, 高兴.",
                    newWords = listOf(
                        Word("w15_14", "认识", "rènshi", "mengenal", "Kosakata HSK 1", "很高兴认识你。", "Hěn gāoxìng rènshi nǐ", "Senang sekali berkenalan denganmu.", hskLevel = 1),
                        Word("w15_15", "高兴", "gāoxìng", "senang / gembira", "Kosakata HSK 1", "很高兴认识你。", "Hěn gāoxìng rènshi nǐ", "Senang sekali berkenalan denganmu.", hskLevel = 1)
                    ),
                    exercises = bab15Stage7Part1Exercises,
                    exercisesPart1 = bab15Stage7Part1Exercises,
                    exercisesPart2 = bab15Stage7Part2Exercises
                ),
                Lesson(
                    id = "u15_l8",
                    title = "Tahu & Merasa",
                    subtitle = "Kosakata 知道, 觉得",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 知道, 觉得.",
                    newWords = listOf(
                        Word("w15_16", "知道", "zhīdào", "tahu / mengetahui", "Kosakata HSK 1", "我知道那个地方。", "Wǒ zhīdào nàge dìfang", "Saya tahu tempat itu.", hskLevel = 1),
                        Word("w15_17", "觉得", "juéde", "merasa / berpendapat", "Kosakata HSK 1", "我知道那个地方。", "Wǒ zhīdào nàge dìfang", "Saya tahu tempat itu.", hskLevel = 1)
                    ),
                    exercises = bab15Stage8Part1Exercises,
                    exercisesPart1 = bab15Stage8Part1Exercises,
                    exercisesPart2 = bab15Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_16",
            unitNumber = 16,
            title = "Kesehatan, Kemampuan & Sintesis HSK 1",
            subtitle = "Sakit & Berobat, Rumah Sakit & Penyakit, Mampu & Boleh, Bisa (Keahlian) & Ingin",
            bannerTitle = "Kesehatan, Kemampuan & Sintesis HSK 1",
            emoji = "",
            level = "Level 16 (HSK 1)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u16_n1", "Sakit & Berobat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u16_l1"),
                PathNode("u16_n2", "Rumah Sakit & Penyakit", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u16_l2"),
                PathNode("u16_n3", "Mampu & Boleh", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u16_l3"),
                PathNode("u16_n4", "Bisa (Keahlian) & Ingin", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u16_l4"),
                PathNode("u16_n5", "Jangan & Benar", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u16_l5"),
                PathNode("u16_n6", "Ini Semua & Itu Semua", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u16_l6"),
                PathNode("u16_n7", "Semua Orang, Sebagian & Semuanya", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u16_l7"),
                PathNode("u16_n8", "Juga, Bagaimana & Sampai Jumpa", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u16_l8"),
                PathNode("u16_n9", "Kuis Cerita Bab 16", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u16_l1"),
                PathNode("u16_n10", "Review & Checkpoint Bab 16", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u16_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u16_l1",
                    title = "Sakit & Berobat",
                    subtitle = "Kosakata 生病, 看病",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 生病, 看病.",
                    newWords = listOf(
                        Word("w16_1", "生病", "shēngbìng", "sakit", "Kosakata HSK 1", "他今天生病了。", "Tā jīntiān shēngbìng le", "Hari ini dia sedang sakit.", hskLevel = 1),
                        Word("w16_2", "看病", "kànbìng", "berobat / periksa dokter", "Kosakata HSK 1", "他今天生病了。", "Tā jīntiān shēngbìng le", "Hari ini dia sedang sakit.", hskLevel = 1)
                    ),
                    exercises = bab16Stage1Part1Exercises,
                    exercisesPart1 = bab16Stage1Part1Exercises,
                    exercisesPart2 = bab16Stage1Part2Exercises
                ),
                Lesson(
                    id = "u16_l2",
                    title = "Rumah Sakit & Penyakit",
                    subtitle = "Kosakata 医院, 病",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 医院, 病.",
                    newWords = listOf(
                        Word("w16_3", "医院", "yīyuàn", "rumah sakit", "Kosakata HSK 1", "这家医院很大。", "Zhè jiā yīyuàn hěn dà", "Rumah sakit ini sangat besar.", hskLevel = 1),
                        Word("w16_4", "病", "bìng", "penyakit / sakit", "Kosakata HSK 1", "这家医院很大。", "Zhè jiā yīyuàn hěn dà", "Rumah sakit ini sangat besar.", hskLevel = 1)
                    ),
                    exercises = bab16Stage2Part1Exercises,
                    exercisesPart1 = bab16Stage2Part1Exercises,
                    exercisesPart2 = bab16Stage2Part2Exercises
                ),
                Lesson(
                    id = "u16_l3",
                    title = "Mampu & Boleh",
                    subtitle = "Kosakata 能, 可以",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 能, 可以.",
                    newWords = listOf(
                        Word("w16_5", "能", "néng", "bisa / mampu", "Kosakata HSK 1", "我能帮你忙。", "Wǒ néng bāng nǐ máng", "Saya bisa membantumu.", hskLevel = 1),
                        Word("w16_6", "可以", "kěyǐ", "boleh / dapat", "Kosakata HSK 1", "我能帮你忙。", "Wǒ néng bāng nǐ máng", "Saya bisa membantumu.", hskLevel = 1)
                    ),
                    exercises = bab16Stage3Part1Exercises,
                    exercisesPart1 = bab16Stage3Part1Exercises,
                    exercisesPart2 = bab16Stage3Part2Exercises
                ),
                Lesson(
                    id = "u16_l4",
                    title = "Bisa (Keahlian) & Ingin",
                    subtitle = "Kosakata 会, 要",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 会, 要.",
                    newWords = listOf(
                        Word("w16_7", "会", "huì", "bisa (keahlian) / akan", "Kosakata HSK 1", "我会说汉语。", "Wǒ huì shuō Hànyǔ", "Saya bisa berbicara bahasa Mandarin.", hskLevel = 1),
                        Word("w16_8", "要", "yào", "ingin / harus", "Kosakata HSK 1", "我会说汉语。", "Wǒ huì shuō Hànyǔ", "Saya bisa berbicara bahasa Mandarin.", hskLevel = 1)
                    ),
                    exercises = bab16Stage4Part1Exercises,
                    exercisesPart1 = bab16Stage4Part1Exercises,
                    exercisesPart2 = bab16Stage4Part2Exercises
                ),
                Lesson(
                    id = "u16_l5",
                    title = "Jangan & Benar",
                    subtitle = "Kosakata 不要, 对",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 不要, 对.",
                    newWords = listOf(
                        Word("w16_9", "不要", "búyào", "jangan", "Kosakata HSK 1", "太晚了不要熬夜。", "Tài wǎn le búyào áoyè", "Sudah larut, jangan begadang.", hskLevel = 1),
                        Word("w16_10", "对", "duì", "benar / terhadap", "Kosakata HSK 1", "太晚了不要熬夜。", "Tài wǎn le búyào áoyè", "Sudah larut, jangan begadang.", hskLevel = 1)
                    ),
                    exercises = bab16Stage5Part1Exercises,
                    exercisesPart1 = bab16Stage5Part1Exercises,
                    exercisesPart2 = bab16Stage5Part2Exercises
                ),
                Lesson(
                    id = "u16_l6",
                    title = "Ini Semua & Itu Semua",
                    subtitle = "Kosakata 这些, 那些",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 这些, 那些.",
                    newWords = listOf(
                        Word("w16_11", "这些", "zhèxiē", "ini semua", "Kosakata HSK 1", "这些水果很新鲜。", "Zhèxiē shuǐguǒ hěn xīnxiān", "Buah-buahan ini semua sangat segar.", hskLevel = 1),
                        Word("w16_12", "那些", "nàxiē", "itu semua", "Kosakata HSK 1", "这些水果很新鲜。", "Zhèxiē shuǐguǒ hěn xīnxiān", "Buah-buahan ini semua sangat segar.", hskLevel = 1)
                    ),
                    exercises = bab16Stage6Part1Exercises,
                    exercisesPart1 = bab16Stage6Part1Exercises,
                    exercisesPart2 = bab16Stage6Part2Exercises
                ),
                Lesson(
                    id = "u16_l7",
                    title = "Semua Orang, Sebagian & Semuanya",
                    subtitle = "Kosakata 大家, 有的, 都",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 大家, 有的, 都.",
                    newWords = listOf(
                        Word("w16_13", "大家", "dàjiā", "semua orang", "Kosakata HSK 1", "大家晚上好呀。", "Dàjiā wǎnshang hǎo ya", "Selamat malam semuanya.", hskLevel = 1),
                        Word("w16_14", "有的", "yǒude", "sebagian / ada yang", "Kosakata HSK 1", "大家晚上好呀。", "Dàjiā wǎnshang hǎo ya", "Selamat malam semuanya.", hskLevel = 1),
                        Word("w16_15", "都", "dōu", "semuanya", "Kosakata HSK 1", "大家晚上好呀。", "Dàjiā wǎnshang hǎo ya", "Selamat malam semuanya.", hskLevel = 1)
                    ),
                    exercises = bab16Stage7Part1Exercises,
                    exercisesPart1 = bab16Stage7Part1Exercises,
                    exercisesPart2 = bab16Stage7Part2Exercises
                ),
                Lesson(
                    id = "u16_l8",
                    title = "Juga, Bagaimana & Sampai Jumpa",
                    subtitle = "Kosakata 也, 怎么, 再见",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 也, 怎么, 再见.",
                    newWords = listOf(
                        Word("w16_16", "也", "yě", "juga", "Kosakata HSK 1", "我也想去看。", "Wǒ yě xiǎng qù kàn", "Saya juga ingin pergi melihat.", hskLevel = 1),
                        Word("w16_17", "怎么", "zěnme", "bagaimana", "Kosakata HSK 1", "我也想去看。", "Wǒ yě xiǎng qù kàn", "Saya juga ingin pergi melihat.", hskLevel = 1),
                        Word("w16_18", "再见", "zàijiàn", "sampai jumpa", "Kosakata HSK 1", "我也想去看。", "Wǒ yě xiǎng qù kàn", "Saya juga ingin pergi melihat.", hskLevel = 1)
                    ),
                    exercises = bab16Stage8Part1Exercises,
                    exercisesPart1 = bab16Stage8Part1Exercises,
                    exercisesPart2 = bab16Stage8Part2Exercises
                )
            )
        )
        )
    }

    val units: List<UnitCourse> by lazy {
        hsk1Units + hsk2Units + hsk3Units + hsk4Units + hsk5Units + hsk6Units
    }

    /**
     * Builds a comprehensive Chapter Review & Checkpoint lesson (Rule 19) that draws
     * a balanced, diverse mix of exercises evenly across ALL stages in the given unit
     * (instead of repeating Stage 1). Automatically supports HSK 1–6 units.
     */
    fun buildChapterReviewLesson(unit: UnitCourse): Lesson {
        val stagePools: List<List<Exercise>> = unit.lessons.map { stage ->
            val combined = (stage.exercisesPart1 + stage.exercisesPart2 + stage.exercisesPart3)
                .ifEmpty { stage.exercises }
                .distinctBy { it.id }
            prioritizeDiverseExerciseTypes(combined)
        }.filter { it.isNotEmpty() }

        val stageCount = stagePools.size
        val targetPerPart = when {
            stageCount == 0 -> 0
            stageCount <= 2 -> 10
            stageCount <= 4 -> 12
            else -> 15
        }

        val part1 = mutableListOf<Exercise>()
        val usedIdsPart1 = mutableSetOf<String>()
        val stageCursors = IntArray(stageCount) { 0 }

        // Round-robin pass for Part 1 so every stage contributes evenly (2–3 exercises per stage)
        var madeProgress = true
        while (part1.size < targetPerPart && madeProgress) {
            madeProgress = false
            for (s in 0 until stageCount) {
                if (part1.size >= targetPerPart) break
                val pool = stagePools[s]
                while (stageCursors[s] < pool.size) {
                    val candidate = pool[stageCursors[s]++]
                    if (usedIdsPart1.add(candidate.id)) {
                        part1.add(candidate)
                        madeProgress = true
                        break
                    }
                }
            }
        }

        // Round-robin pass for Part 2 using remaining distinct exercises across every stage
        val part2 = mutableListOf<Exercise>()
        val usedIdsPart2 = mutableSetOf<String>()
        madeProgress = true
        while (part2.size < targetPerPart && madeProgress) {
            madeProgress = false
            for (s in 0 until stageCount) {
                if (part2.size >= targetPerPart) break
                val pool = stagePools[s]
                while (stageCursors[s] < pool.size) {
                    val candidate = pool[stageCursors[s]++]
                    if (usedIdsPart2.add(candidate.id)) {
                        part2.add(candidate)
                        madeProgress = true
                        break
                    }
                }
            }
        }

        // Wrap around if a short chapter had fewer remaining exercises for Part 2
        if (part2.size < minOf(10, stagePools.sumOf { it.size })) {
            val wrapCursors = IntArray(stageCount) { 0 }
            var wrapProgress = true
            while (part2.size < targetPerPart && wrapProgress) {
                wrapProgress = false
                for (s in 0 until stageCount) {
                    if (part2.size >= targetPerPart) break
                    val pool = stagePools[s]
                    while (wrapCursors[s] < pool.size) {
                        val candidate = pool[wrapCursors[s]++]
                        if (usedIdsPart2.add(candidate.id)) {
                            part2.add(candidate)
                            wrapProgress = true
                            break
                        }
                    }
                }
            }
        }

        val allChapterWords = unit.lessons
            .flatMap { it.newWords }
            .distinctBy { it.hanzi }

        return Lesson(
            id = "${unit.id}_review",
            title = "Review & Checkpoint Bab ${unit.unitNumber}",
            subtitle = "Evaluasi komprehensif seluruh ${unit.lessons.size} stage: ${unit.title}",
            grammarNote = "Review komprehensif seluruh kosakata & pola kalimat dari Stage 1 sampai Stage ${unit.lessons.size} pada Bab ${unit.unitNumber}.",
            newWords = allChapterWords,
            exercises = part1,
            exercisesPart1 = part1,
            exercisesPart2 = part2.ifEmpty { part1 }
        )
    }

    /**
     * Interleaves exercises by ExerciseType so each stage sample covers varied interaction modes.
     */
    private fun prioritizeDiverseExerciseTypes(exercises: List<Exercise>): List<Exercise> {
        if (exercises.size <= 1) return exercises
        val buckets = exercises.groupBy { it.type }.values.map { ArrayDeque(it) }
        val result = ArrayList<Exercise>(exercises.size)
        var added = true
        while (added) {
            added = false
            for (bucket in buckets) {
                if (bucket.isNotEmpty()) {
                    result.add(bucket.removeFirst())
                    added = true
                }
            }
        }
        return result
    }
}