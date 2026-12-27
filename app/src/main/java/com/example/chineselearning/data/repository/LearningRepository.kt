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
            title = "Posisi & Lokasi",
            subtitle = "Petunjuk arah, lokasi barang, depan belakang, dan di mana",
            bannerTitle = "Posisi, Arah & Menemukan Tempat",
            emoji = "📍",
            level = "Level 9",
            story = stories[8],
            nodes = listOf(
                PathNode("u9_n1", "Atas, Bawah, Dalam", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u9_l1"),
                PathNode("u9_n2", "Depan & Belakang", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u9_l2"),
                PathNode("u9_n3", "Di Sini & Di Sana", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u9_l3"),
                PathNode("u9_n4", "Pilihan & Sampai", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u9_l4"),
                PathNode("u9_n5", "Evaluasi Posisi", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u9_l5"),
                PathNode("u9_n6", "Kuis Cerita", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u9_l1"),
                PathNode("u9_n7", "Checkpoint Bab", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u9_l1"),
                PathNode("u9_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u9_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u9_l1",
                    title = "Atas, Bawah, Dalam & Luar",
                    subtitle = "Kata posisi 上, 下, 里, dan 外边",
                    grammarNote = "Struktur letak keberadaan: 'Benda A + 在 + Benda B + Posisi'. Contoh: 书在桌子上 (Buku di atas meja), 猫在椅子下 (Kucing di bawah kursi), 他在外边 (Dia di luar).",
                    newWords = listOf(
                        Word("w9_1", "上", "shàng", "Atas", "Arah", "书在桌子上。", "Shū zài zhuōzi shang.", "Buku ada di atas meja."),
                        Word("w9_2", "下", "xià", "Bawah", "Arah", "猫在椅子下。", "Māo zài yǐzi xia.", "Kucing ada di bawah kursi."),
                        Word("w9_3", "里", "lǐ", "Dalam", "Arah", "他在房间里。", "Tā zài fángjiān lǐ.", "Dia ada di dalam kamar."),
                        Word("w9_4", "外边", "wàibian", "Luar", "Arah", "孩子在外边。", "Háizi zài wàibian.", "Anak ada di luar.")
                    ),
                    exercises = bab9Stage1Part1Exercises,
                    exercisesPart1 = bab9Stage1Part1Exercises,
                    exercisesPart2 = bab9Stage1Part2Exercises
                ),
                Lesson(
                    id = "u9_l2",
                    title = "Depan & Belakang",
                    subtitle = "Arah 前面 dan 后面",
                    grammarNote = "Posisi relatif: 前面 (depan) dan 后面 (belakang). Rumus: 'Subjek + 在 + Objek + 前面/后面'. Contoh: 他在我前面 (Dia di depan saya), 学校在商店后面 (Sekolah di belakang toko).",
                    newWords = listOf(
                        Word("w9_5", "前", "qián", "Depan", "Arah", "向前看。", "Xiàng qián kàn.", "Melihat ke depan."),
                        Word("w9_6", "前面", "qiánmiàn", "Di depan", "Arah", "火车站就在前面。", "Huǒchēzhàn jiù zài qiánmiàn.", "Stasiun kereta tepat di depan."),
                        Word("w9_7", "后", "hòu", "Belakang", "Arah", "向后走。", "Xiàng hòu zǒu.", "Berjalan ke belakang."),
                        Word("w9_8", "后面", "hòumiàn", "Di belakang", "Arah", "车在后面。", "Chē zài hòumiàn.", "Mobil ada di belakang.")
                    ),
                    exercises = bab9Stage2Part1Exercises,
                    exercisesPart1 = bab9Stage2Part1Exercises,
                    exercisesPart2 = bab9Stage2Part2Exercises
                ),
                Lesson(
                    id = "u9_l3",
                    title = "Di Sini, Di Sana & Di Mana",
                    subtitle = "Triad penunjuk tempat 这儿, 那儿, dan 哪儿",
                    grammarNote = "Triad demonstratif tempat: 这儿 / 这里 (di sini - dekat pembicara), 那儿 / 那里 (di sana - jauh dari pembicara), 哪儿 / 哪里 (di mana? - kata tanya lokasi).",
                    newWords = listOf(
                        Word("w9_9", "这儿", "zhèr", "Di sini", "Lokasi", "我在这儿。", "Wǒ zài zhèr.", "Saya ada di sini."),
                        Word("w9_10", "这里", "zhèlǐ", "Di sini", "Lokasi", "请坐在这里。", "Qǐng zuò zài zhèlǐ.", "Silakan duduk di sini."),
                        Word("w9_11", "那儿", "nàr", "Di sana", "Lokasi", "他在那儿。", "Tā zài nàr.", "Dia ada di sana."),
                        Word("w9_12", "哪儿", "nǎr", "Di mana", "Kata tanya", "你在哪儿？", "Nǐ zài nǎr?", "Kamu ada di mana?")
                    ),
                    exercises = bab9Stage3Part1Exercises,
                    exercisesPart1 = bab9Stage3Part1Exercises,
                    exercisesPart2 = bab9Stage3Part2Exercises
                ),
                Lesson(
                    id = "u9_l4",
                    title = "Pilihan Benda & Sampai",
                    subtitle = "Kosakata 这个, 那个, 哪个, dan 到 (tiba)",
                    grammarNote = "Menentukan pilihan: 这个 (yang ini), 那个 (yang itu), 哪个 (yang mana?). Kata kerja pergerakan: 到 + Lokasi + 了 (到了 = sudah sampai, 到家 = sampai rumah).",
                    newWords = listOf(
                        Word("w9_13", "这个", "zhège", "Yang ini", "Pilihan", "我要这个。", "Wǒ yào zhège.", "Saya ingin yang ini."),
                        Word("w9_14", "那个", "nàge", "Yang itu", "Pilihan", "那个杯子是我的。", "Nàge bēizi shì wǒ de.", "Gelas yang itu milik saya."),
                        Word("w9_15", "哪个", "nǎge", "Yang mana", "Kata tanya", "你要哪个？", "Nǐ yào nǎge?", "Kamu ingin yang mana?"),
                        Word("w9_16", "到", "dào", "Tiba / sampai", "Kata kerja", "我到家了。", "Wǒ dào jiā le.", "Saya sudah sampai rumah.")
                    ),
                    exercises = bab9Stage4Part1Exercises,
                    exercisesPart1 = bab9Stage4Part1Exercises,
                    exercisesPart2 = bab9Stage4Part2Exercises
                ),
                Lesson(
                    id = "u9_l5",
                    title = "Evaluasi Komprehensif Posisi",
                    subtitle = "Review 21 kosakata posisi, arah & lokasi",
                    grammarNote = "Evaluasi terpadu Bab 9: mendeskripsikan posisi benda (atas/bawah/dalam/luar/depan/belakang), menanyakan dan menunjuk lokasi (di sini/di sana/di mana), dan menentukan pilihan benda.",
                    newWords = listOf(
                        Word("w9_1", "上", "shàng", "Atas", "Arah", "在桌子上。", "Zài zhuōzi shang.", "Di atas meja."),
                        Word("w9_6", "前面", "qiánmiàn", "Depan", "Arah", "在前面。", "Zài qiánmiàn.", "Di depan."),
                        Word("w9_12", "哪儿", "nǎr", "Di mana", "Kata tanya", "你在哪儿？", "Nǐ zài nǎr?", "Kamu di mana?"),
                        Word("w9_16", "到", "dào", "Tiba", "Kata kerja", "我们到了。", "Wǒmen dào le.", "Kita sudah sampai.")
                    ),
                    exercises = bab9Stage5Part1Exercises,
                    exercisesPart1 = bab9Stage5Part1Exercises,
                    exercisesPart2 = bab9Stage5Part2Exercises
                )
            )
        ),

        // BAB 10: Transportasi & Perjalanan Kota (交通工具与城市出行)
        UnitCourse(
            id = "unit_10",
            unitNumber = 10,
            title = "Transportasi & Jalan",
            subtitle = "Naik taksi, kereta api, pesawat, menyetir, dan bepergian",
            bannerTitle = "Transportasi & Perjalanan Kota",
            emoji = "🚕",
            level = "Level 10",
            story = stories[9],
            nodes = listOf(
                PathNode("u10_n1", "Mobil & Taksi", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u10_l1"),
                PathNode("u10_n2", "Menyetir Mobil", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u10_l2"),
                PathNode("u10_n3", "Kereta & Pesawat", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u10_l3"),
                PathNode("u10_n4", "Pergi & Pulang", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u10_l4"),
                PathNode("u10_n5", "Evaluasi Transportasi", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u10_l5"),
                PathNode("u10_n6", "Kuis Cerita", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u10_l1"),
                PathNode("u10_n7", "Checkpoint Bab", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u10_l1"),
                PathNode("u10_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u10_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u10_l1",
                    title = "Mobil & Taksi",
                    subtitle = "Kosakata 车, 坐, dan 出租车",
                    grammarNote = "Konstruksi instrumental kendaraan umum: '坐 (zuò) + Moda Transportasi'. Contoh: 坐车 (naik mobil), 坐出租车 (naik taksi).",
                    newWords = listOf(
                        Word("w10_1", "车", "chē", "Mobil / kendaraan", "Transportasi", "我们坐车去。", "Wǒmen zuò chē qù.", "Kami naik mobil pergi."),
                        Word("w10_2", "坐", "zuò", "Naik (kendaraan) / duduk", "Kata kerja", "坐出租车回家。", "Zuò chūzūchē huíjiā.", "Naik taksi pulang."),
                        Word("w10_3", "出租车", "chūzūchē", "Taksi", "Transportasi", "坐出租车去学校。", "Zuò chūzūchē qù xuéxiào.", "Naik taksi ke sekolah.")
                    ),
                    exercises = bab10Stage1Part1Exercises,
                    exercisesPart1 = bab10Stage1Part1Exercises,
                    exercisesPart2 = bab10Stage1Part2Exercises
                ),
                Lesson(
                    id = "u10_l2",
                    title = "Menyetir Mobil",
                    subtitle = "Kata kerja kemudi 开 dan 开车",
                    grammarNote = "Verba kemudi aktif: 开车 (kāichē = menyetir mobil). Pola kemampuan: '会 (huì) + 开车' (bisa menyetir).",
                    newWords = listOf(
                        Word("w10_4", "开", "kāi", "Menyetir / membuka", "Kata kerja", "他会开车。", "Tā huì kāichē.", "Dia bisa menyetir mobil."),
                        Word("w10_5", "开车", "kāichē", "Menyetir mobil", "Kata kerja", "爸爸在开车。", "Bàba zài kāichē.", "Ayah sedang menyetir mobil.")
                    ),
                    exercises = bab10Stage2Part1Exercises,
                    exercisesPart1 = bab10Stage2Part1Exercises,
                    exercisesPart2 = bab10Stage2Part2Exercises
                ),
                Lesson(
                    id = "u10_l3",
                    title = "Kereta & Pesawat",
                    subtitle = "Transportasi jarak jauh 火车 dan 飞机",
                    grammarNote = "Perjalanan jarak jauh: 坐火车 (naik kereta api) dan 坐飞机 (naik pesawat terbang). Destinasi: 火车站 (stasiun kereta).",
                    newWords = listOf(
                        Word("w10_6", "火车", "huǒchē", "Kereta api", "Transportasi", "我坐火车去北京。", "Wǒ zuò huǒchē qù Běijīng.", "Saya naik kereta api ke Beijing."),
                        Word("w10_7", "飞机", "fēijī", "Pesawat terbang", "Transportasi", "坐飞机去中国。", "Zuò fēijī qù Zhōngguó.", "Naik pesawat ke Tiongkok.")
                    ),
                    exercises = bab10Stage3Part1Exercises,
                    exercisesPart1 = bab10Stage3Part1Exercises,
                    exercisesPart2 = bab10Stage3Part2Exercises
                ),
                Lesson(
                    id = "u10_l4",
                    title = "Pergi, Datang & Pulang",
                    subtitle = "Verba pergerakan 去, 来, 回, dan 回家",
                    grammarNote = "Triad verba arah gerak: 去 (pergi menjauh), 来 (datang mendekat), 回 (kembali pulang). Serial verb: 'Moda + 去/回 + Tempat' (坐车回家).",
                    newWords = listOf(
                        Word("w10_8", "去", "qù", "Pergi", "Kata kerja", "你去哪儿？", "Nǐ qù nǎr?", "Kamu pergi ke mana?"),
                        Word("w10_9", "来", "lái", "Datang", "Kata kerja", "欢迎来中国！", "Huānyíng lái Zhōngguó!", "Selamat datang di Tiongkok!"),
                        Word("w10_10", "回", "huí", "Kembali / pulang", "Kata kerja", "我五点回家。", "Wǒ wǔ diǎn huíjiā.", "Saya pulang jam 5.")
                    ),
                    exercises = bab10Stage4Part1Exercises,
                    exercisesPart1 = bab10Stage4Part1Exercises,
                    exercisesPart2 = bab10Stage4Part2Exercises
                ),
                Lesson(
                    id = "u10_l5",
                    title = "Evaluasi Komprehensif Perjalanan",
                    subtitle = "Review seluruh 10 kosakata transportasi dan perjalanan",
                    grammarNote = "Evaluasi menyeluruh Bab 10: menyusun kalimat bepergian di kota dan antarkota, memilih moda transportasi yang tepat, serta menyatakan waktu dan arah gerak.",
                    newWords = listOf(
                        Word("w10_3", "出租车", "chūzūchē", "Taksi", "Transportasi", "坐出租车去火车站。", "Zuò chūzūchē qù huǒchēzhàn.", "Naik taksi ke stasiun."),
                        Word("w10_5", "开车", "kāichē", "Menyetir", "Kata kerja", "他会开车。", "Tā huì kāichē.", "Dia bisa menyetir."),
                        Word("w10_6", "火车", "huǒchē", "Kereta", "Transportasi", "坐火车。", "Zuò huǒchē.", "Naik kereta."),
                        Word("w10_7", "飞机", "fēijī", "Pesawat", "Transportasi", "坐飞机去中国。", "Zuò fēijī qù Zhōngguó.", "Naik pesawat ke Tiongkok.")
                    ),
                    exercises = bab10Stage5Part1Exercises,
                    exercisesPart1 = bab10Stage5Part1Exercises,
                    exercisesPart2 = bab10Stage5Part2Exercises
                )
            )
        ),

        // BAB 11: Sekolah, Kampus & Belajar Bahasa (学校教育与汉语言研习)
        UnitCourse(
            id = "unit_11",
            unitNumber = 11,
            title = "Pendidikan & Kampus",
            subtitle = "Sekolah, universitas, membaca buku, menulis karakter Hanzi, dan kelas",
            bannerTitle = "Sekolah, Kampus & Belajar Bahasa",
            emoji = "🎓",
            level = "Level 11",
            story = stories[10],
            nodes = listOf(
                PathNode("u11_n1", "Jenjang Pendidikan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u11_l1"),
                PathNode("u11_n2", "Belajar & Masuk Kelas", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u11_l2"),
                PathNode("u11_n3", "Buku & Toko Buku", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u11_l3"),
                PathNode("u11_n4", "Literasi Membaca", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u11_l4"),
                PathNode("u11_n5", "Menulis Aksara Hanzi", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u11_l5"),
                PathNode("u11_n6", "Evaluasi Pendidikan", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u11_l6"),
                PathNode("u11_n7", "Kuis Cerita", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u11_l1"),
                PathNode("u11_n8", "Checkpoint Bab", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u11_l1"),
                PathNode("u11_n9", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u11_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u11_l1",
                    title = "Jenjang Pendidikan & Siswa",
                    subtitle = "Kosakata 学校, 小学, 中学, dan 大学",
                    grammarNote = "Tingkatan institusi pendidikan: 小学 (SD), 中学 (SMP/SMA), 大学 (Universitas). Siswanya: 小学生 (murid SD), 中学生 (siswa SMP/SMA), 大学生 (mahasiswa).",
                    newWords = listOf(
                        Word("w11_1", "学校", "xuéxiào", "Sekolah", "Tempat", "我去学校。", "Wǒ qù xuéxiào.", "Saya pergi ke sekolah."),
                        Word("w11_2", "小学", "xiǎoxué", "Sekolah dasar", "Tempat", "他是小学生。", "Tā shì xiǎoxuéshēng.", "Dia adalah murid SD."),
                        Word("w11_3", "中学", "zhōngxué", "Sekolah menengah", "Tempat", "我姐姐是中学生。", "Wǒ jiějie shì zhōngxuéshēng.", "Kakak saya siswi SMP."),
                        Word("w11_4", "大学", "dàxué", "Universitas", "Tempat", "他在大学学习。", "Tā zài dàxué xuéxí.", "Dia belajar di universitas.")
                    ),
                    exercises = bab11Stage1Part1Exercises,
                    exercisesPart1 = bab11Stage1Part1Exercises,
                    exercisesPart2 = bab11Stage1Part2Exercises
                ),
                Lesson(
                    id = "u11_l2",
                    title = "Aktivitas Belajar & Kelas",
                    subtitle = "Kosakata 学习, 学, 课, 上课, dan 下课",
                    grammarNote = "Siklus perkuliahan: 上课 (memulai kelas) vs 下课 (selesai kelas). Pola: 'Jam + 上课/下课' (八点上课 = jam 8 mulai kelas).",
                    newWords = listOf(
                        Word("w11_5", "学习", "xuéxí", "Belajar", "Kata kerja", "我在学习汉语。", "Wǒ zài xuéxí Hànyǔ.", "Saya sedang belajar bahasa Mandarin."),
                        Word("w11_6", "课", "kè", "Kelas / pelajaran", "Benda", "今天没有课。", "Jīntiān méiyǒu kè.", "Hari ini tidak ada kelas."),
                        Word("w11_7", "上课", "shàngkè", "Masuk kelas", "Kata kerja", "我们八点上课。", "Wǒmen bā diǎn shàngkè.", "Kami jam 8 masuk kelas."),
                        Word("w11_8", "下课", "xiàkè", "Selesai kelas", "Kata kerja", "十二点下课。", "Shí'èr diǎn xiàkè.", "Jam 12 selesai kelas.")
                    ),
                    exercises = bab11Stage2Part1Exercises,
                    exercisesPart1 = bab11Stage2Part1Exercises,
                    exercisesPart2 = bab11Stage2Part2Exercises
                ),
                Lesson(
                    id = "u11_l3",
                    title = "Buku & Toko Buku",
                    subtitle = "Kosakata 书, 书店, dan satuan 本",
                    grammarNote = "Kata penggolong jilid/buku: 本 (běn). Rumus: 'Angka + 本 + 书' (一本书 = sebuah buku, 两本中文书 = dua buku Mandarin). Tempat: 书店 (toko buku).",
                    newWords = listOf(
                        Word("w11_9", "书", "shū", "Buku", "Benda", "这是我的书。", "Zhè shì wǒ de shū.", "Ini adalah buku saya."),
                        Word("w11_10", "本", "běn", "Jilid (buku)", "Satuan", "一本书。", "Yì běn shū.", "Sebuah buku."),
                        Word("w11_11", "书店", "shūdiàn", "Toko buku", "Tempat", "去书店买书。", "Qù shūdiàn mǎi shū.", "Pergi ke toko buku membeli buku.")
                    ),
                    exercises = bab11Stage3Part1Exercises,
                    exercisesPart1 = bab11Stage3Part1Exercises,
                    exercisesPart2 = bab11Stage3Part2Exercises
                ),
                Lesson(
                    id = "u11_l4",
                    title = "Literasi Membaca",
                    subtitle = "Kata kerja 读 dan 读书",
                    grammarNote = "Verba membaca: 读 (membaca lantang: 跟老师读 = membaca mengikuti guru). 读书 bermakna ganda: membaca buku atau menempuh studi / kuliah (在北京读书 = kuliah di Beijing).",
                    newWords = listOf(
                        Word("w11_12", "读", "dú", "Membaca", "Kata kerja", "跟老师读。", "Gēn lǎoshī dú.", "Ikuti guru membaca."),
                        Word("w11_13", "读书", "dúshū", "Membaca buku / kuliah", "Kata kerja", "他在北京读书。", "Tā zài Běijīng dúshū.", "Dia kuliah di Beijing.")
                    ),
                    exercises = bab11Stage4Part1Exercises,
                    exercisesPart1 = bab11Stage4Part1Exercises,
                    exercisesPart2 = bab11Stage4Part2Exercises
                ),
                Lesson(
                    id = "u11_l5",
                    title = "Menulis Karakter Hanzi",
                    subtitle = "Kosakata 写, 汉字, 字, 汉语, dan 中文",
                    grammarNote = "Literasi tulisan: 写 (menulis). Objek karakter: 汉字 (karakter Hanzi suku Han). Bahasa Mandarin: 汉语 (lisan/komunikasi), 中文 (bahasa tulisan Tionghoa).",
                    newWords = listOf(
                        Word("w11_14", "写", "xiě", "Menulis", "Kata kerja", "我会写汉字。", "Wǒ huì xiě Hànzì.", "Saya bisa menulis aksara Hanzi."),
                        Word("w11_15", "汉字", "Hànzì", "Karakter Hanzi", "Benda", "写汉字。", "Xiě Hànzì.", "Menulis aksara Hanzi."),
                        Word("w11_16", "汉语", "Hànyǔ", "Bahasa Mandarin", "Bahasa", "说汉语。", "Shuō Hànyǔ.", "Berbicara bahasa Mandarin."),
                        Word("w11_17", "中文", "Zhōngwén", "Bahasa Mandarin", "Bahasa", "看中文书。", "Kàn Zhōngwén shū.", "Membaca buku bahasa Mandarin.")
                    ),
                    exercises = bab11Stage5Part1Exercises,
                    exercisesPart1 = bab11Stage5Part1Exercises,
                    exercisesPart2 = bab11Stage5Part2Exercises
                ),
                Lesson(
                    id = "u11_l6",
                    title = "Evaluasi Komprehensif Pendidikan",
                    subtitle = "Review seluruh 23 kosakata sekolah, kampus & bahasa Mandarin",
                    grammarNote = "Evaluasi menyeluruh Bab 11: menguasai kosakata jenjang sekolah, aktivitas belajar dan siklus perkuliahan, toko buku, literasi membaca serta menulis karakter Hanzi.",
                    newWords = listOf(
                        Word("w11_4", "大学", "dàxué", "Universitas", "Tempat", "在大学学习。", "Zài dàxué xuéxí.", "Belajar di universitas."),
                        Word("w11_7", "上课", "shàngkè", "Masuk kelas", "Kata kerja", "早上八点上课。", "Zǎoshang bā diǎn shàngkè.", "Jam 8 pagi masuk kelas."),
                        Word("w11_15", "汉字", "Hànzì", "Hanzi", "Benda", "写汉字。", "Xiě Hànzì.", "Menulis Hanzi."),
                        Word("w11_16", "汉语", "Hànyǔ", "Mandarin", "Bahasa", "学习汉语。", "Xuéxí Hànyǔ.", "Belajar bahasa Mandarin.")
                    ),
                    exercises = bab11Stage6Part1Exercises,
                    exercisesPart1 = bab11Stage6Part1Exercises,
                    exercisesPart2 = bab11Stage6Part2Exercises
                )
            )
        ),

        // BAB 12: Kantor, Dunia Kerja & Etiket Bisnis (公司职场与商务礼节)
        UnitCourse(
            id = "unit_12",
            unitNumber = 12,
            title = "Kantor & Dunia Kerja",
            subtitle = "Perusahaan, jam kerja, etiket bisnis, mencari orang, dan kesopanan",
            bannerTitle = "Kantor, Dunia Kerja & Etiket Bisnis",
            emoji = "💼",
            level = "Level 12",
            story = stories[11],
            nodes = listOf(
                PathNode("u12_n1", "Perusahaan & Jam Kerja", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u12_l1"),
                PathNode("u12_n2", "Kesibukan & Komputer", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u12_l2"),
                PathNode("u12_n3", "Panggilan Hormat & Mencari", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u12_l3"),
                PathNode("u12_n4", "Etiket Santun & Bantuan", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u12_l4"),
                PathNode("u12_n5", "Evaluasi Dunia Kerja", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u12_l5"),
                PathNode("u12_n6", "Kuis Cerita", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u12_l1"),
                PathNode("u12_n7", "Checkpoint Bab", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u12_l1"),
                PathNode("u12_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u12_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u12_l1",
                    title = "Perusahaan & Jam Kerja",
                    subtitle = "Kosakata 工作, 公司, 上班, dan 下班",
                    grammarNote = "Siklus jam kantor: 上班 (mulai jam kerja) vs 下班 (usai kerja). Tempat bekerja: 在 + 公司 + 工作 (bekerja di perusahaan).",
                    newWords = listOf(
                        Word("w12_1", "工作", "gōngzuò", "Bekerja / pekerjaan", "Profesi", "我在公司工作。", "Wǒ zài gōngsī gōngzuò.", "Saya bekerja di perusahaan."),
                        Word("w12_2", "公司", "gōngsī", "Perusahaan", "Tempat", "公司很大。", "Gōngsī hěn dà.", "Perusahaan sangat besar."),
                        Word("w12_3", "上班", "shàngbān", "Masuk kerja", "Kata kerja", "我九点上班。", "Wǒ jiǔ diǎn shàngbān.", "Saya masuk kerja jam 9."),
                        Word("w12_4", "下班", "xiàbān", "Pulang kerja", "Kata kerja", "下午五点下班。", "Xiàwǔ wǔ diǎn xiàbān.", "Jam 5 sore pulang kerja.")
                    ),
                    exercises = bab12Stage1Part1Exercises,
                    exercisesPart1 = bab12Stage1Part1Exercises,
                    exercisesPart2 = bab12Stage1Part2Exercises
                ),
                Lesson(
                    id = "u12_l2",
                    title = "Kesibukan & Urusan Kantor",
                    subtitle = "Kosakata 忙, 事, dan 电脑",
                    grammarNote = "Kondisi kerja: 忙 (máng = sibuk). Urusan: 事 (shì = urusan / masalah / hal). Perangkat kantor: 电脑 (diànnǎo = komputer).",
                    newWords = listOf(
                        Word("w12_5", "忙", "máng", "Sibuk", "Kata sifat", "今天工作很忙。", "Jīntiān gōngzuò hěn máng.", "Hari ini pekerjaan sangat sibuk."),
                        Word("w12_6", "事", "shì", "Urusan / masalah", "Benda", "你有什么事？", "Nǐ yǒu shénme shì?", "Kamu ada urusan apa?"),
                        Word("w12_7", "电脑", "diànnǎo", "Komputer", "Benda", "电脑在桌子上。", "Diànnǎo zài zhuōzi shang.", "Komputer di atas meja.")
                    ),
                    exercises = bab12Stage2Part1Exercises,
                    exercisesPart1 = bab12Stage2Part1Exercises,
                    exercisesPart2 = bab12Stage2Part2Exercises
                ),
                Lesson(
                    id = "u12_l3",
                    title = "Panggilan Hormat & Mencari Orang",
                    subtitle = "Kosakata 先生, 女士, 找, dan 做",
                    grammarNote = "Gelar kehormatan profesional: Marga + 先生 (Bapak/Tuan) atau 女士 (Ibu/Nyonya). Menanyakan tujuan: 你找谁？ (Kamu mencari siapa?).",
                    newWords = listOf(
                        Word("w12_8", "先生", "xiānsheng", "Tuan / bapak", "Sapaan", "王先生你好！", "Wáng xiānsheng nǐhǎo!", "Halo Tuan Wang!"),
                        Word("w12_9", "女士", "nǚshì", "Nyonya / nona", "Sapaan", "李女士在公司。", "Lǐ nǚshì zài gōngsī.", "Nyonya Li ada di kantor."),
                        Word("w12_10", "找", "zhǎo", "Mencari", "Kata kerja", "你找谁？", "Nǐ zhǎo shéi?", "Kamu mencari siapa?"),
                        Word("w12_11", "做", "zuò", "Membuat / melakukan", "Kata kerja", "做什么工作？", "Zuò shénme gōngzuò?", "Melakukan pekerjaan apa?")
                    ),
                    exercises = bab12Stage3Part1Exercises,
                    exercisesPart1 = bab12Stage3Part1Exercises,
                    exercisesPart2 = bab12Stage3Part2Exercises
                ),
                Lesson(
                    id = "u12_l4",
                    title = "Etiket Santun & Memberikan Bantuan",
                    subtitle = "Kosakata 给, 没关系, dan 没事",
                    grammarNote = "Preposisi penerima manfaat: '给 (gěi) + Orang + Kata Kerja' (给我打电话 = menelepon saya). Respons santun terhadap permintaan maaf: 没关系 (tidak apa-apa) atau 没事 (tidak masalah).",
                    newWords = listOf(
                        Word("w12_12", "给", "gěi", "Memberi / kepada", "Kata kerja", "请给我一杯水。", "Qǐng gěi wǒ yì bēi shuǐ.", "Beri saya segelas air."),
                        Word("w12_13", "没关系", "méi guānxi", "Tidak apa-apa", "Ungkapan", "对不起！没关系。", "Duìbuqǐ! Méi guānxi.", "Maaf! Tidak apa-apa."),
                        Word("w12_14", "没事", "méishì", "Tidak ada masalah", "Ungkapan", "没事，谢谢。", "Méishì, xièxie.", "Tidak ada masalah, terima kasih.")
                    ),
                    exercises = bab12Stage4Part1Exercises,
                    exercisesPart1 = bab12Stage4Part1Exercises,
                    exercisesPart2 = bab12Stage4Part2Exercises
                ),
                Lesson(
                    id = "u12_l5",
                    title = "Evaluasi Komprehensif Dunia Kerja",
                    subtitle = "Review seluruh 14 kosakata kantor, etiket & jam kerja",
                    grammarNote = "Evaluasi menyeluruh Bab 12: situasi komunikasi kantor, jam kerja masuk dan pulang, menggunakan komputer, menyapa kolega dengan hormat, dan respons kesantunan.",
                    newWords = listOf(
                        Word("w12_1", "工作", "gōngzuò", "Bekerja", "Profesi", "在公司工作。", "Zài gōngsī gōngzuò.", "Bekerja di kantor."),
                        Word("w12_3", "上班", "shàngbān", "Masuk kerja", "Kata kerja", "九点上班。", "Jiǔ diǎn shàngbān.", "Jam 9 masuk kerja."),
                        Word("w12_8", "先生", "xiānsheng", "Tuan", "Sapaan", "王先生。", "Wáng xiānsheng.", "Tuan Wang."),
                        Word("w12_13", "没关系", "méi guānxi", "Tidak apa-apa", "Ungkapan", "没关系。", "Méi guānxi.", "Tidak apa-apa.")
                    ),
                    exercises = bab12Stage5Part1Exercises,
                    exercisesPart1 = bab12Stage5Part1Exercises,
                    exercisesPart2 = bab12Stage5Part2Exercises
                )
            )
        ),

        // BAB 13: Cuaca, Iklim & Alam Sekitar (天气变化与自然四季)
        UnitCourse(
            id = "unit_13",
            unitNumber = 13,
            title = "Cuaca & Iklim",
            subtitle = "Kondisi cuaca hari ini, suhu panas dingin, dan fenomena hujan salju",
            bannerTitle = "Cuaca, Iklim & Alam Sekitar",
            emoji = "⛅",
            level = "Level 13",
            story = stories[12],
            nodes = listOf(
                PathNode("u13_n1", "Tanya Cuaca", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u13_l1"),
                PathNode("u13_n2", "Panas & Dingin", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u13_l2"),
                PathNode("u13_n3", "Hujan & Salju", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u13_l3"),
                PathNode("u13_n4", "Derajat Intensitas", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u13_l4"),
                PathNode("u13_n5", "Evaluasi Cuaca", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u13_l5"),
                PathNode("u13_n6", "Kuis Cerita", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u13_l1"),
                PathNode("u13_n7", "Checkpoint Bab", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u13_l1"),
                PathNode("u13_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u13_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u13_l1",
                    title = "Menanyakan Cuaca",
                    subtitle = "Kosakata 天气, 天, dan 怎么样",
                    grammarNote = "Menanyakan kondisi cuaca: 'Waktu/Tempat + 天气怎么样？' (今天天气怎么样？ = Bagaimana cuaca hari ini?). Jawaban: 天气很好 (cuaca sangat bagus).",
                    newWords = listOf(
                        Word("w13_1", "天气", "tiānqì", "Cuaca", "Alam", "今天天气很好。", "Jīntiān tiānqì hěn hǎo.", "Hari ini cuaca sangat bagus."),
                        Word("w13_2", "天", "tiān", "Hari / langit", "Alam", "住三天。", "Zhù sān tiān.", "Tinggal tiga hari."),
                        Word("w13_3", "怎么样", "zěnmeyàng", "Bagaimana", "Kata tanya", "明天天气怎么样？", "Míngtiān tiānqì zěnmeyàng?", "Bagaimana cuaca besok?")
                    ),
                    exercises = bab13Stage1Part1Exercises,
                    exercisesPart1 = bab13Stage1Part1Exercises,
                    exercisesPart2 = bab13Stage1Part2Exercises
                ),
                Lesson(
                    id = "u13_l2",
                    title = "Panas vs Dingin",
                    subtitle = "Suhu lingkungan 热 dan 冷",
                    grammarNote = "Pasangan suhu: 热 (rè = panas) vs 冷 (lěng = dingin). Pertanyaan alternatif: 冷不冷？ (dingin tidak?). Eksklamasio: 太冷了！ (terlalu dingin!).",
                    newWords = listOf(
                        Word("w13_4", "热", "rè", "Panas", "Kata sifat", "今天很热。", "Jīntiān hěn rè.", "Hari ini sangat panas."),
                        Word("w13_5", "冷", "lěng", "Dingin", "Kata sifat", "外边很冷。", "Wàibian hěn lěng.", "Di luar sangat dingin.")
                    ),
                    exercises = bab13Stage2Part1Exercises,
                    exercisesPart1 = bab13Stage2Part1Exercises,
                    exercisesPart2 = bab13Stage2Part2Exercises
                ),
                Lesson(
                    id = "u13_l3",
                    title = "Hujan & Salju",
                    subtitle = "Fenomena alam 雨, 下雨, 雪, dan 下雪",
                    grammarNote = "Verba-Objek meteorologi: 下雨 (turun hujan) dan 下雪 (turun salju). Penambahan 了 menyatakan perubahan keadaan: 下雨了 (sudah turun hujan).",
                    newWords = listOf(
                        Word("w13_6", "雨", "yǔ", "Hujan", "Alam", "下大雨。", "Xià dà yǔ.", "Turun hujan lebat."),
                        Word("w13_7", "下雨", "xià yǔ", "Turun hujan", "Alam", "今天下雨了。", "Jīntiān xiàyǔ le.", "Hari ini turun hujan."),
                        Word("w13_8", "雪", "xuě", "Salju", "Alam", "白雪。", "Bái xuě.", "Salju putih."),
                        Word("w13_9", "下雪", "xià xuě", "Turun salju", "Alam", "北京下雪了。", "Běijīng xiàxuě le.", "Beijing turun salju.")
                    ),
                    exercises = bab13Stage3Part1Exercises,
                    exercisesPart1 = bab13Stage3Part1Exercises,
                    exercisesPart2 = bab13Stage3Part2Exercises
                ),
                Lesson(
                    id = "u13_l4",
                    title = "Gradasi Intensitas & Kesan",
                    subtitle = "Kata keterangan 非常, 很, dan 真",
                    grammarNote = "Tingkatan intensitas: 很 (sangat) -> 非常 (amat sangat) -> 真 (sungguh-sungguh: 真好！, 真冷啊！).",
                    newWords = listOf(
                        Word("w13_10", "非常", "fēicháng", "Amat sangat", "Keterangan", "天气非常好。", "Tiānqì fēicháng hǎo.", "Cuaca amat sangat baik."),
                        Word("w13_11", "真", "zhēn", "Sungguh / benar", "Keterangan", "今天天气真好！", "Jīntiān tiānqì zhēn hǎo!", "Hari ini cuaca sungguh bagus!")
                    ),
                    exercises = bab13Stage4Part1Exercises,
                    exercisesPart1 = bab13Stage4Part1Exercises,
                    exercisesPart2 = bab13Stage4Part2Exercises
                ),
                Lesson(
                    id = "u13_l5",
                    title = "Evaluasi Komprehensif Cuaca",
                    subtitle = "Review seluruh 11 kosakata cuaca, iklim & alam",
                    grammarNote = "Evaluasi menyeluruh Bab 13: menanyakan dan menjawab kondisi cuaca, mendeskripsikan suhu panas dan dingin, fenomena hujan salju, dan ungkapan kesan intensitas.",
                    newWords = listOf(
                        Word("w13_1", "天气", "tiānqì", "Cuaca", "Alam", "今天天气很好。", "Jīntiān tiānqì hěn hǎo.", "Hari ini cuaca sangat bagus."),
                        Word("w13_4", "热", "rè", "Panas", "Kata sifat", "不冷不热。", "Bù lěng bú rè.", "Tidak dingin tidak panas."),
                        Word("w13_7", "下雨", "xià yǔ", "Hujan", "Alam", "下雨了。", "Xiàyǔ le.", "Turun hujan."),
                        Word("w13_11", "真", "zhēn", "Sungguh", "Keterangan", "真好！", "Zhēn hǎo!", "Sungguh bagus!")
                    ),
                    exercises = bab13Stage5Part1Exercises,
                    exercisesPart1 = bab13Stage5Part1Exercises,
                    exercisesPart2 = bab13Stage5Part2Exercises
                )
            )
        ),

        // BAB 14: Hobi, Hiburan, Seni & Musik (休闲娱乐、艺术与宠物)
        UnitCourse(
            id = "unit_14",
            unitNumber = 14,
            title = "Hobi & Hiburan",
            subtitle = "Menonton film, mendengar lagu, bernyanyi, dan hewan peliharaan kucing anjing",
            bannerTitle = "Hobi, Hiburan, Seni & Musik",
            emoji = "🎵",
            level = "Level 14",
            story = stories[13],
            nodes = listOf(
                PathNode("u14_n1", "Minat & Bermain", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u14_l1"),
                PathNode("u14_n2", "Lagu & Bernyanyi", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u14_l2"),
                PathNode("u14_n3", "Televisi & Film", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u14_l3"),
                PathNode("u14_n4", "Kucing & Anjing", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u14_l4"),
                PathNode("u14_n5", "Waktu Luang Bersama", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u14_l5"),
                PathNode("u14_n6", "Evaluasi Seni & Hewan", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u14_l6"),
                PathNode("u14_n7", "Kuis Cerita", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u14_l1"),
                PathNode("u14_n8", "Checkpoint Bab", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u14_l1"),
                PathNode("u14_n9", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u14_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u14_l1",
                    title = "Minat & Bermain",
                    subtitle = "Kosakata 喜欢, 爱, 想, 玩, dan 好玩儿",
                    grammarNote = "Verba afektif minat: 喜欢 (suka) dan 爱 (cinta/gemar sekali). Sifat perseptual: 好玩儿 (asyik / menyenangkan).",
                    newWords = listOf(
                        Word("w14_1", "喜欢", "xǐhuan", "Suka / gemar", "Kata kerja", "我喜欢学习汉语。", "Wǒ xǐhuan xuéxí Hànyǔ.", "Saya suka belajar bahasa Mandarin."),
                        Word("w14_2", "爱", "ài", "Cinta / menyayangi", "Kata kerja", "他很爱猫。", "Tā hěn ài māo.", "Dia sangat menyayangi kucing."),
                        Word("w14_3", "玩", "wán", "Bermain", "Kata kerja", "我们去玩。", "Wǒmen qù wán.", "Kami pergi bermain."),
                        Word("w14_4", "好玩儿", "hǎowánr", "Menyenangkan / asyik", "Kata sifat", "北京很好玩儿。", "Běijīng hěn hǎowánr.", "Beijing sangat asyik.")
                    ),
                    exercises = bab14Stage1Part1Exercises,
                    exercisesPart1 = bab14Stage1Part1Exercises,
                    exercisesPart2 = bab14Stage1Part2Exercises
                ),
                Lesson(
                    id = "u14_l2",
                    title = "Lagu & Bernyanyi",
                    subtitle = "Kosakata 听, 听见, 歌, 唱, dan 好听",
                    grammarNote = "Aktivitas musik: 听歌 (mendengarkan lagu) dan 唱歌 (bernyanyi). Sifat suara: 好听 (hǎotīng = enak didengar / merdu). Komplemen hasil: 听见 (mendengar dan terdengar).",
                    newWords = listOf(
                        Word("w14_5", "听", "tīng", "Mendengar", "Kata kerja", "我喜欢听歌。", "Wǒ xǐhuan tīng gē.", "Saya suka mendengarkan lagu."),
                        Word("w14_6", "歌", "gē", "Lagu", "Benda", "这首歌很好听。", "Zhè shǒu gē hěn hǎotīng.", "Lagu ini sangat merdu."),
                        Word("w14_7", "唱", "chàng", "Menyanyi", "Kata kerja", "她会唱歌。", "Tā huì chànggē.", "Dia bisa bernyanyi."),
                        Word("w14_8", "好听", "hǎotīng", "Merdu", "Kata sifat", "中国歌很好听。", "Zhōngguó gē hěn hǎotīng.", "Lagu Tiongkok sangat merdu.")
                    ),
                    exercises = bab14Stage2Part1Exercises,
                    exercisesPart1 = bab14Stage2Part1Exercises,
                    exercisesPart2 = bab14Stage2Part2Exercises
                ),
                Lesson(
                    id = "u14_l3",
                    title = "Televisi & Bioskop",
                    subtitle = "Kosakata 看, 看见, 电视, 电影, dan 电影院",
                    grammarNote = "Media visual: 看电视 (nonton TV) dan 看电影 (nonton film di bioskop 电影院). Sifat visual: 好看 (hǎokàn = bagus ditonton). Komplemen hasil: 看见 (melihat & tampak).",
                    newWords = listOf(
                        Word("w14_9", "电视", "diànshì", "Televisi", "Benda", "我在家看电视。", "Wǒ zàijiā kàn diànshì.", "Saya nonton TV di rumah."),
                        Word("w14_10", "电影", "diànyǐng", "Film", "Benda", "这个电影很好看。", "Zhège diànyǐng hěn hǎokàn.", "Film ini sangat bagus."),
                        Word("w14_11", "电影院", "diànyǐngyuàn", "Bioskop", "Tempat", "去电影院看电影。", "Qù diànyǐngyuàn kàn diànyǐng.", "Pergi ke bioskop nonton film."),
                        Word("w14_12", "好看", "hǎokàn", "Bagus ditonton", "Kata sifat", "电影真好看。", "Diànyǐng zhēn hǎokàn.", "Film sungguh bagus.")
                    ),
                    exercises = bab14Stage3Part1Exercises,
                    exercisesPart1 = bab14Stage3Part1Exercises,
                    exercisesPart2 = bab14Stage3Part2Exercises
                ),
                Lesson(
                    id = "u14_l4",
                    title = "Kucing & Anjing Peliharaan",
                    subtitle = "Kosakata 狗, 猫, satuan 只, dan 漂亮",
                    grammarNote = "Kata penggolong fauna: 只 (zhī). Rumus: 'Angka + 只 + 猫/狗' (一只小狗, 两只猫). Sifat keindahan: 漂亮 (piàoliang = cantik / indah).",
                    newWords = listOf(
                        Word("w14_13", "狗", "gǒu", "Anjing", "Hewan", "我有一只小狗。", "Wǒ yǒu yì zhī xiǎogǒu.", "Saya punya seekor anjing kecil."),
                        Word("w14_14", "猫", "māo", "Kucing", "Hewan", "我家有两只猫。", "Wǒjiā yǒu liǎng zhī māo.", "Keluarga saya ada dua kucing."),
                        Word("w14_15", "只", "zhī", "Ekor", "Satuan", "一只猫。", "Yì zhī māo.", "Seekor kucing."),
                        Word("w14_16", "漂亮", "piàoliang", "Cantik", "Kata sifat", "这只猫很漂亮。", "Zhè zhī māo hěn piàoliang.", "Kucing ini sangat cantik.")
                    ),
                    exercises = bab14Stage4Part1Exercises,
                    exercisesPart1 = bab14Stage4Part1Exercises,
                    exercisesPart2 = bab14Stage4Part2Exercises
                ),
                Lesson(
                    id = "u14_l5",
                    title = "Waktu Luang Bersama",
                    subtitle = "Mengajak teman: 一起 (bersama-sama)",
                    grammarNote = "Pola ajakan aktivitas: '一起 + Kata Kerja + 吧' (我们一起去看电影吧 = Mari kita nonton film bersama).",
                    newWords = listOf(
                        Word("w14_10", "电影", "diànyǐng", "Film", "Benda", "去电影院。", "Qù diànyǐngyuàn.", "Pergi ke bioskop."),
                        Word("w14_7", "唱", "chàng", "Menyanyi", "Kata kerja", "我们一起唱歌。", "Wǒmen yìqǐ chànggē.", "Kami bernyanyi bersama.")
                    ),
                    exercises = bab14Stage5Part1Exercises,
                    exercisesPart1 = bab14Stage5Part1Exercises,
                    exercisesPart2 = bab14Stage5Part2Exercises
                ),
                Lesson(
                    id = "u14_l6",
                    title = "Evaluasi Komprehensif Hiburan",
                    subtitle = "Review seluruh 20 kosakata musik, film, rekreasi & hewan",
                    grammarNote = "Evaluasi menyeluruh Bab 14: mengungkapkan kesukaan dan afeksi, mengajak teman nonton film atau bernyanyi, serta mengenali hewan peliharaan kucing dan anjing.",
                    newWords = listOf(
                        Word("w14_1", "喜欢", "xǐhuan", "Suka", "Kata kerja", "喜欢听音乐。", "Xǐhuan tīng yīnyuè.", "Suka mendengarkan musik."),
                        Word("w14_10", "电影", "diànyǐng", "Film", "Benda", "电影很好看。", "Diànyǐng hěn hǎokàn.", "Filmnya sangat bagus."),
                        Word("w14_14", "猫", "māo", "Kucing", "Hewan", "一只漂亮的小猫。", "Yì zhī piàoliang de xiǎomāo.", "Seekor kucing kecil yang cantik."),
                        Word("w14_8", "好听", "hǎotīng", "Merdu", "Kata sifat", "歌很好听。", "Gē hěn hǎotīng.", "Lagunya sangat merdu.")
                    ),
                    exercises = bab14Stage6Part1Exercises,
                    exercisesPart1 = bab14Stage6Part1Exercises,
                    exercisesPart2 = bab14Stage6Part2Exercises
                )
            )
        ),

        // BAB 15: Komunikasi, Telepon & Bertanya Santun (远程通讯与礼貌交际)
        UnitCourse(
            id = "unit_15",
            unitNumber = 15,
            title = "Komunikasi & Etiket",
            subtitle = "Panggilan telepon, bertanya santun, perkenalan, dan etiket kesopanan",
            bannerTitle = "Komunikasi, Telepon & Bertanya Santun",
            emoji = "📞",
            level = "Level 15",
            story = stories[14],
            nodes = listOf(
                PathNode("u15_n1", "Telepon & Halo", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u15_l1"),
                PathNode("u15_n2", "Bertanya Santun", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u15_l2"),
                PathNode("u15_n3", "Terima Kasih & Maaf", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u15_l3"),
                PathNode("u15_n4", "Kenal & Berpendapat", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u15_l4"),
                PathNode("u15_n5", "Evaluasi Komunikasi", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u15_l5"),
                PathNode("u15_n6", "Kuis Cerita", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u15_l1"),
                PathNode("u15_n7", "Checkpoint Bab", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u15_l1"),
                PathNode("u15_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u15_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u15_l1",
                    title = "Telepon & Percakapan Jarak Jauh",
                    subtitle = "Kosakata 电话, 打电话, 手机, 喂, dan 说话",
                    grammarNote = "Interjeksi telepon standar: 喂 (wèi = halo di telepon). Pola: 给 + Orang + 打电话 (menelepon seseorang). Bicara: 说话 (shuōhuà).",
                    newWords = listOf(
                        Word("w15_1", "电话", "diànhuà", "Telepon", "Komunikasi", "他在打电话。", "Tā zài dǎ diànhuà.", "Dia sedang menelepon."),
                        Word("w15_2", "手机", "shǒujī", "Ponsel", "Komunikasi", "我的新手机。", "Wǒ de xīn shǒujī.", "Ponsel baru saya."),
                        Word("w15_3", "喂", "wèi", "Halo (telepon)", "Interjeksi", "喂，你好！", "Wèi, nǐhǎo!", "Halo!"),
                        Word("w15_4", "说话", "shuōhuà", "Berbicara", "Kata kerja", "请不要说话。", "Qǐng búyào shuōhuà.", "Tolong jangan berbicara.")
                    ),
                    exercises = bab15Stage1Part1Exercises,
                    exercisesPart1 = bab15Stage1Part1Exercises,
                    exercisesPart2 = bab15Stage1Part2Exercises
                ),
                Lesson(
                    id = "u15_l2",
                    title = "Bertanya Santun & Sopan",
                    subtitle = "Kosakata 请, 请问, 问, 问题, dan Anda (您)",
                    grammarNote = "Permohonan santun: 请 (silakan / tolong) dan 请问 (permisi bertanya). Panggilan kehormatan: 您 (nín = Anda). Masalah/pertanyaan: 问题 (wèntí).",
                    newWords = listOf(
                        Word("w15_5", "请", "qǐng", "Silakan / tolong", "Kata kerja", "请进，请坐。", "Qǐng jìn, qǐng zuò.", "Silakan masuk, silakan duduk."),
                        Word("w15_6", "请问", "qǐngwèn", "Permisi bertanya", "Kata kerja", "请问您是谁？", "Qǐngwèn nín shì shéi?", "Permisi Anda siapa?"),
                        Word("w15_7", "问", "wèn", "Bertanya", "Kata kerja", "问老师。", "Wèn lǎoshī.", "Bertanya kepada guru."),
                        Word("w15_8", "问题", "wèntí", "Pertanyaan / masalah", "Benda", "我有一个问题。", "Wǒ yǒu yí gè wèntí.", "Saya ada satu pertanyaan."),
                        Word("w15_9", "您", "nín", "Anda (sopan)", "Pronomina", "您好！", "Nín hǎo!", "Halo Anda!")
                    ),
                    exercises = bab15Stage2Part1Exercises,
                    exercisesPart1 = bab15Stage2Part1Exercises,
                    exercisesPart2 = bab15Stage2Part2Exercises
                ),
                Lesson(
                    id = "u15_l3",
                    title = "Terima Kasih & Maaf",
                    subtitle = "Pasangan etiket 谢谢/不客气 dan 对不起/没关系",
                    grammarNote = "Pasangan apresiasi: 谢谢 (terima kasih) -> 不客气 (sama-sama). Pasangan permintaan maaf: 对不起 (maaf) -> 没关系 (tidak apa-apa) / 没事 (tidak masalah).",
                    newWords = listOf(
                        Word("w15_10", "谢谢", "xièxie", "Terima kasih", "Ungkapan", "谢谢老师！", "Xièxie lǎoshī!", "Terima kasih guru!"),
                        Word("w15_11", "不客气", "bú kèqi", "Sama-sama", "Ungkapan", "不客气。", "Bú kèqi.", "Sama-sama."),
                        Word("w15_12", "对不起", "duìbuqǐ", "Maaf", "Ungkapan", "对不起，我来晚了。", "Duìbuqǐ, wǒ lái wǎn le.", "Maaf, saya datang terlambat."),
                        Word("w15_13", "没关系", "méi guānxi", "Tidak apa-apa", "Ungkapan", "没关系。", "Méi guānxi.", "Tidak apa-apa.")
                    ),
                    exercises = bab15Stage3Part1Exercises,
                    exercisesPart1 = bab15Stage3Part1Exercises,
                    exercisesPart2 = bab15Stage3Part2Exercises
                ),
                Lesson(
                    id = "u15_l4",
                    title = "Kenal & Berpendapat",
                    subtitle = "Kosakata 认识, 高兴, 知道, dan 觉得",
                    grammarNote = "Perkenalan ramah: 认识你很高兴 (senang berkenalan denganmu). Mengetahui fakta: 知道 (tahu). Menyatakan opini: 觉得 (berpendapat / merasa: 我觉得很好).",
                    newWords = listOf(
                        Word("w15_14", "认识", "rènshi", "Mengenal / kenal", "Kata kerja", "认识您很高兴。", "Rènshi nín hěn gāoxìng.", "Senang berkenalan dengan Anda."),
                        Word("w15_15", "高兴", "gāoxìng", "Senang / bahagia", "Kata sifat", "我觉得很高兴。", "Wǒ juéde hěn gāoxìng.", "Saya merasa sangat senang."),
                        Word("w15_16", "知道", "zhīdào", "Tahu / mengetahui", "Kata kerja", "我知道这件事。", "Wǒ zhīdào zhè jiàn shì.", "Saya tahu hal ini."),
                        Word("w15_17", "觉得", "juéde", "Merasa / berpendapat", "Kata kerja", "你觉得怎么样？", "Nǐ juéde zěnmeyàng?", "Bagaimana menurutmu?")
                    ),
                    exercises = bab15Stage4Part1Exercises,
                    exercisesPart1 = bab15Stage4Part1Exercises,
                    exercisesPart2 = bab15Stage4Part2Exercises
                ),
                Lesson(
                    id = "u15_l5",
                    title = "Evaluasi Komprehensif Komunikasi",
                    subtitle = "Review seluruh 19 kosakata komunikasi, telepon & etiket santun",
                    grammarNote = "Evaluasi menyeluruh Bab 15: komunikasi telepon, bertanya informasi dengan 请问 dan 您, etiket terima kasih dan maaf, serta perkenalan hangat.",
                    newWords = listOf(
                        Word("w15_1", "电话", "diànhuà", "Telepon", "Komunikasi", "打电话。", "Dǎ diànhuà.", "Menelepon."),
                        Word("w15_6", "请问", "qǐngwèn", "Permisi tanya", "Kata kerja", "请问洗手间在哪儿？", "Qǐngwèn xǐshǒujiān zài nǎr?", "Permisi toilet di mana?"),
                        Word("w15_10", "谢谢", "xièxie", "Terima kasih", "Ungkapan", "谢谢！", "Xièxie!", "Terima kasih!"),
                        Word("w15_14", "认识", "rènshi", "Kenal", "Kata kerja", "认识你很高兴。", "Rènshi nǐ hěn gāoxìng.", "Senang kenal denganmu.")
                    ),
                    exercises = bab15Stage5Part1Exercises,
                    exercisesPart1 = bab15Stage5Part1Exercises,
                    exercisesPart2 = bab15Stage5Part2Exercises
                )
            )
        ),

        // BAB 16: Kesehatan, Kebugaran & Sintesis Kehidupan (健康状况与综合应用)
        UnitCourse(
            id = "unit_16",
            unitNumber = 16,
            title = "Kesehatan & Sintesis",
            subtitle = "Kondisi tubuh, berobat ke dokter, modalitas, dan sintesis akhir New HSK 1",
            bannerTitle = "Kesehatan & Sintesis Akhir",
            emoji = "🩺",
            level = "Level 16",
            story = stories[15],
            nodes = listOf(
                PathNode("u16_n1", "Sakit & Rumah Sakit", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u16_l1"),
                PathNode("u16_n2", "Kemampuan & Izin", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u16_l2"),
                PathNode("u16_n3", "Keharusan & Larangan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u16_l3"),
                PathNode("u16_n4", "Kuantitas Jamak", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u16_l4"),
                PathNode("u16_n5", "Sintesis Wacana", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u16_l5"),
                PathNode("u16_n6", "Grand Evaluasi Final", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u16_l6"),
                PathNode("u16_n7", "Kuis Cerita Final", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u16_l1"),
                PathNode("u16_n8", "Checkpoint Tamat", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u16_l1"),
                PathNode("u16_n9", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u16_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u16_l1",
                    title = "Sakit & Rumah Sakit",
                    subtitle = "Kosakata 生病, 看病, dan 医院",
                    grammarNote = "Kondisi tubuh: 生病 (jatuh sakit). Berobat ke dokter: 看病 (kànbìng). Fasilitas medis: 医院 (rumah sakit). Pola: 去 + 医院 + 看病.",
                    newWords = listOf(
                        Word("w16_1", "生病", "shēngbìng", "Jatuh sakit", "Kesehatan", "他生病了。", "Tā shēngbìng le.", "Dia jatuh sakit."),
                        Word("w16_2", "看病", "kànbìng", "Berobat", "Kesehatan", "我去医院看病。", "Wǒ qù yīyuàn kànbìng.", "Saya pergi ke rumah sakit berobat."),
                        Word("w16_3", "医院", "yīyuàn", "Rumah sakit", "Tempat", "医院在前面。", "Yīyuàn zài qiánmiàn.", "Rumah sakit ada di depan."),
                        Word("w16_4", "病", "bìng", "Penyakit / sakit", "Kesehatan", "病好了。", "Bìng hǎo le.", "Penyakitnya sudah sembuh.")
                    ),
                    exercises = bab16Stage1Part1Exercises,
                    exercisesPart1 = bab16Stage1Part1Exercises,
                    exercisesPart2 = bab16Stage1Part2Exercises
                ),
                Lesson(
                    id = "u16_l2",
                    title = "Modalitas: Kemampuan & Izin",
                    subtitle = "Perbedaan 会, 能, dan 可以",
                    grammarNote = "Tri-modalitas Mandarin: 会 (kemampuan hasil belajar: 会说汉语), 能 (kapasitas fisik/situasional: 今天我能来), 可以 (izin kebolehan: 我可以坐在这里吗？).",
                    newWords = listOf(
                        Word("w16_5", "能", "néng", "Bisa / sanggup", "Kata kerja", "今天我能来。", "Jīntiān wǒ néng lái.", "Hari ini saya bisa datang."),
                        Word("w16_6", "可以", "kěyǐ", "Boleh / bisa", "Kata kerja", "我可以坐在这儿吗？", "Wǒ kěyǐ zuò zài zhèr ma?", "Bolehkah saya duduk di sini?"),
                        Word("w16_7", "会", "huì", "Bisa (keterampilan)", "Kata kerja", "他会开车。", "Tā huì kāichē.", "Dia bisa menyetir mobil.")
                    ),
                    exercises = bab16Stage2Part1Exercises,
                    exercisesPart1 = bab16Stage2Part1Exercises,
                    exercisesPart2 = bab16Stage2Part2Exercises
                ),
                Lesson(
                    id = "u16_l3",
                    title = "Keharusan & Larangan",
                    subtitle = "Kosakata 要, 不要, dan penilaian 对",
                    grammarNote = "Keharusan/kebutuhan: 要 (yào). Prohibisi larangan: 不要 (búyào = jangan: 不要说话 = jangan bicara). Evaluasi kebenaran: 对 (duì = benar) vs 不对 (bú duì = salah).",
                    newWords = listOf(
                        Word("w16_8", "要", "yào", "Harus / mau", "Kata kerja", "我要去上班了。", "Wǒ yào qù shàngbān le.", "Saya harus pergi kerja."),
                        Word("w16_9", "不要", "búyào", "Jangan / tidak mau", "Keterangan", "不要在房间里说话。", "Búyào zài fángjiān lǐ shuōhuà.", "Jangan bicara di dalam kamar."),
                        Word("w16_10", "对", "duì", "Benar / tepat", "Kata sifat", "你说得对。", "Nǐ shuō de duì.", "Anda mengatakannya dengan benar.")
                    ),
                    exercises = bab16Stage3Part1Exercises,
                    exercisesPart1 = bab16Stage3Part1Exercises,
                    exercisesPart2 = bab16Stage3Part2Exercises
                ),
                Lesson(
                    id = "u16_l4",
                    title = "Kuantitas Jamak & Kolektif",
                    subtitle = "Kosakata 这些, 那些, 哪些, 有的, dan 大家",
                    grammarNote = "Demonstratif jamak: 这些 (ini semua), 那些 (itu semua), 哪些 (yang mana saja). Kolektif hadirin: 大家 (semua orang: 大家好！). Partisi: 有的 (beberapa di antaranya).",
                    newWords = listOf(
                        Word("w16_11", "这些", "zhèxiē", "Ini semua", "Kuantitas", "这些东西很便宜。", "Zhèxiē dōngxi hěn piányi.", "Barang-barang ini sangat murah."),
                        Word("w16_12", "那些", "nàxiē", "Itu semua", "Kuantitas", "那些人都是我朋友。", "Nàxiē rén dōu shì wǒ péngyou.", "Orang-orang itu semua teman saya."),
                        Word("w16_13", "大家", "dàjiā", "Semua orang", "Pronomina", "大家好！", "Dàjiā hǎo!", "Halo semuanya!"),
                        Word("w16_14", "有的", "yǒude", "Beberapa", "Pronomina", "有的人喜欢喝茶。", "Yǒude rén xǐhuan hē chá.", "Beberapa orang suka minum teh.")
                    ),
                    exercises = bab16Stage4Part1Exercises,
                    exercisesPart1 = bab16Stage4Part1Exercises,
                    exercisesPart2 = bab16Stage4Part2Exercises
                ),
                Lesson(
                    id = "u16_l5",
                    title = "Sintesis Wacana & Partikel",
                    subtitle = "Kosakata 都, 也, 还, 吧, 呢, 怎么, dan 再见",
                    grammarNote = "Konjungsi sintesis wacana: 都 (semua), 也 (juga), 还 (masih/juga). Partikel kalimat: 吧 (ajakan/saran santun), 呢 (tanya balik), 怎么 (kenapa/bagaimana).",
                    newWords = listOf(
                        Word("w16_15", "都", "dōu", "Semua", "Keterangan", "我们都是大学生。", "Wǒmen dōu shì dàxuéshēng.", "Kami semua adalah mahasiswa."),
                        Word("w16_16", "也", "yě", "Juga", "Keterangan", "他也喜欢汉语。", "Tā yě xǐhuan Hànyǔ.", "Dia juga suka bahasa Mandarin."),
                        Word("w16_17", "怎么", "zěnme", "Bagaimana / kenapa", "Kata tanya", "你怎么了？", "Nǐ zěnme le?", "Kamu kenapa?"),
                        Word("w16_18", "再见", "zàijiàn", "Sampai jumpa", "Ungkapan", "大家再见！", "Dàjiā zàijiàn!", "Sampai jumpa semuanya!")
                    ),
                    exercises = bab16Stage5Part1Exercises,
                    exercisesPart1 = bab16Stage5Part1Exercises,
                    exercisesPart2 = bab16Stage5Part2Exercises
                ),
                Lesson(
                    id = "u16_l6",
                    title = "Grand Evaluasi Final New HSK 1",
                    subtitle = "Sintesis menyeluruh 300 kosakata New HSK 1 dari Bab 1 hingga Bab 16",
                    grammarNote = "Ujian evaluasi puncak New HSK 1: memadukan seluruh struktur gramatika perkenalan diri, waktu, angka, makanan, transportasi, keluarga, belanja, sekolah, kantor, cuaca, hobi, dan kesehatan.",
                    newWords = listOf(
                        Word("w16_1", "生病", "shēngbìng", "Sakit", "Kesehatan", "生病去医院。", "Shēngbìng qù yīyuàn.", "Sakit pergi ke rumah sakit."),
                        Word("w16_6", "可以", "kěyǐ", "Boleh", "Kata kerja", "可以坐在这儿吗？", "Kěyǐ zuò zài zhèr ma?", "Bolehkah duduk di sini?"),
                        Word("w16_13", "大家", "dàjiā", "Semua", "Pronomina", "大家学习汉语很高兴。", "Dàjiā xuéxí Hànyǔ hěn gāoxìng.", "Semua belajar Mandarin dengan gembira."),
                        Word("w16_18", "再见", "zàijiàn", "Sampai jumpa", "Ungkapan", "大家再见！", "Dàjiā zàijiàn!", "Sampai jumpa semuanya!")
                    ),
                    exercises = bab16Stage6Part1Exercises,
                    exercisesPart1 = bab16Stage6Part1Exercises,
                    exercisesPart2 = bab16Stage6Part2Exercises
                )
            )
        )
        )
    }

    val units: List<UnitCourse> by lazy {
        hsk1Units + hsk2Units + hsk3Units + hsk4Units + hsk5Units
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