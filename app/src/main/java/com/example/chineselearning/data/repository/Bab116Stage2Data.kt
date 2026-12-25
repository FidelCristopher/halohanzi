package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 116 (New HSK 5) — Stage 2: 库, 内部, 墙, 书房
val bab116Stage2Part1Exercises = listOf(
    Exercise(
        id = "u116_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "库",
        targetPinyin = "kù",
        targetTranslation = "gudang / penyimpanan",
        correctAnswer = "gudang / penyimpanan",
        audioToSpeak = "库",
        pictureOptions = listOf(
            PictureOption("u116_s2_p1_q1_o_1", "gudang / penyimpanan", "", R.drawable.art_work_office, true),
            PictureOption("u116_s2_p1_q1_o_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u116_s2_p1_q1_o_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u116_s2_p1_q1_o_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),

    Exercise(
        id = "u116_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内部",
        targetPinyin = "nèibù",
        targetTranslation = "bagian dalam",
        correctAnswer = "bagian dalam",
        audioToSpeak = "内部",
        pictureOptions = listOf(
            PictureOption("u116_s2_p1_q2_o_1", "bagian dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u116_s2_p1_q2_o_2", "bagian luar", "", R.drawable.art_pos_out, false),
            PictureOption("u116_s2_p1_q2_o_3", "sebelah kiri", "", R.drawable.art_pos_left, false),
            PictureOption("u116_s2_p1_q2_o_4", "sebelah kanan", "", R.drawable.art_pos_right, false)
        )
    ),

    Exercise(
        id = "u116_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s2_p1_q3_1", "库", "kù", "gudang / penyimpanan"),
            MatchPairItem("u116_s2_p1_q3_2", "内部", "nèibù", "bagian dalam"),
            MatchPairItem("u116_s2_p1_q3_3", "数据", "shùjù", "data"),
            MatchPairItem("u116_s2_p1_q3_4", "结构", "jiégòu", "struktur")
        )
    ),

    Exercise(
        id = "u116_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gudang / penyimpanan",
        sentenceWithBlank = "库 (________)",
        targetHanzi = "库",
        targetPinyin = "kù",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "库"
    ),

    Exercise(
        id = "u116_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian dalam",
        sentenceWithBlank = "内部 (________)",
        targetHanzi = "内部",
        targetPinyin = "nèibù",
        correctAnswer = "neibu",
        keyboardKeys = listOf("n", "e", "i", "b", "u", "a", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "内部"
    ),

    Exercise(
        id = "u116_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 批 新 货物 已经 整齐 存入 仓库 库房",
        targetPinyin = "Zhè pī xīn huòwù yǐjīng zhěngqí cúnrù cāngkù kùfáng",
        targetTranslation = "Kiriman barang baru ini sudah disimpan rapi ke dalam gudang.",
        options = listOf(
            "Kiriman barang baru ini sudah disimpan rapi ke dalam gudang.",
            "Seluruh dokumen rapat pagi ini sudah dikirim lewat surat elektronik.",
            "Pesanan makanan pelanggan sudah diantar menuju lantai tiga.",
            "Buku pelajaran semester baru sudah dibagikan kepada para siswa."
        ),
        correctAnswer = "Kiriman barang baru ini sudah disimpan rapi ke dalam gudang.",
        audioToSpeak = "这批新货物已经整齐存入仓库库房。"
    ),

    Exercise(
        id = "u116_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 建筑 的 内部 结构 非常 宽敞 明亮",
        targetPinyin = "Zhè zuò jiànzhù de nèibù jiégòu fēicháng kuānchǎng míngliàng",
        targetTranslation = "Struktur bagian dalam bangunan ini sangat luas dan terang.",
        options = listOf(
            "Struktur bagian dalam bangunan ini sangat luas dan terang.",
            "Halaman depan gedung ini dipenuhi pepohonan hijau rindang.",
            "Jalan akses menuju gedung ini baru saja diaspal ulang.",
            "Papan nama di atas gerbang utama terlihat jelas dari kejauhan."
        ),
        correctAnswer = "Struktur bagian dalam bangunan ini sangat luas dan terang.",
        audioToSpeak = "这座建筑的内部结构非常宽敞明亮。"
    ),

    Exercise(
        id = "u116_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "系统 已经 自动 更新 了 内部 资料 库",
        targetPinyin = "Xìtǒng yǐjīng zìdòng gēngxīn le nèibù zīliào kù",
        targetTranslation = "Sistem sudah memperbarui basis data internal secara otomatis.",
        sentenceWithBlank = "Sistem sudah memperbarui basis data ________ secara otomatis.",
        options = listOf("internal", "harian", "cuaca", "musik"),
        correctAnswer = "internal",
        audioToSpeak = "系统已经自动更新了内部资料库。"
    ),

    Exercise(
        id = "u116_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagian dalam rumah ini tertata sangat rapi dan bersih.",
        targetHanzi = "房子 的 内部 布置 很 整洁",
        targetPinyin = "Fángzi de nèibù bùzhì hěn zhěngjié",
        wordChips = listOf("房子:Fángzi", "的:de", "内部:nèibù", "布置:bùzhì", "很:hěn", "整洁:zhěngjié"),
        correctAnswer = "房子,的,内部,布置,很,整洁",
        illustrationRes = 0,
        audioToSpeak = "房子的内部布置很整洁。"
    ),

    Exercise(
        id = "u116_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil diparkir dengan aman di garasi bawah tanah gedung.",
        targetHanzi = "汽车 停 在 地下 车 库 里",
        targetPinyin = "Qìchē tíng zài dìxià chē kù lǐ",
        wordChips = listOf("汽车:Qìchē", "停:tíng", "在:zài", "地下:dìxià", "车:chē", "库:kù", "里:lǐ"),
        correctAnswer = "汽车,停,在,地下,车,库,里",
        audioToSpeak = "汽车停在地下车库里。"
    )
)

val bab116Stage2Part2Exercises = listOf(
    Exercise(
        id = "u116_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "墙",
        targetPinyin = "qiáng",
        targetTranslation = "dinding / tembok",
        correctAnswer = "dinding / tembok",
        audioToSpeak = "墙",
        pictureOptions = listOf(
            PictureOption("u116_s2_p2_q1_o_1", "dinding / tembok", "", R.drawable.art_hobby_painting, true),
            PictureOption("u116_s2_p2_q1_o_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u116_s2_p2_q1_o_3", "tas punggung", "", R.drawable.art_cloth_bag, false),
            PictureOption("u116_s2_p2_q1_o_4", "koper wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u116_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书房",
        targetPinyin = "shūfáng",
        targetTranslation = "ruang baca / kerja",
        correctAnswer = "ruang baca / kerja",
        audioToSpeak = "书房",
        pictureOptions = listOf(
            PictureOption("u116_s2_p2_q2_o_1", "ruang baca / kerja", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u116_s2_p2_q2_o_2", "kamar mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u116_s2_p2_q2_o_3", "lapangan bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u116_s2_p2_q2_o_4", "mobil taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u116_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s2_p2_q3_1", "墙", "qiáng", "dinding / tembok"),
            MatchPairItem("u116_s2_p2_q3_2", "书房", "shūfáng", "ruang baca / kerja"),
            MatchPairItem("u116_s2_p2_q3_3", "书架", "shūjià", "rak buku"),
            MatchPairItem("u116_s2_p2_q3_4", "挂画", "guàhuà", "menggantung lukisan")
        )
    ),

    Exercise(
        id = "u116_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dinding / tembok",
        sentenceWithBlank = "墙 (________)",
        targetHanzi = "墙",
        targetPinyin = "qiáng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "墙"
    ),

    Exercise(
        id = "u116_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang baca / kerja",
        sentenceWithBlank = "书房 (________)",
        targetHanzi = "书房",
        targetPinyin = "shūfáng",
        correctAnswer = "shufang",
        keyboardKeys = listOf("s", "h", "u", "f", "a", "n", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "书房"
    ),

    Exercise(
        id = "u116_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 的 白 墙 上 挂着 一 幅 风景画",
        targetPinyin = "Kètīng de bái qiáng shang guàzhe yì fú fēngjǐnghuà",
        targetTranslation = "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
        options = listOf(
            "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
            "Di atas meja makan tersaji semangkuk sup ayam hangat.",
            "Di sudut halaman rumah tumbuh sebatang pohon bambu hijau.",
            "Di dekat pintu masuk tertata rapi beberapa pasang sepatu."
        ),
        correctAnswer = "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
        audioToSpeak = "客厅的白墙上挂着一幅风景画。"
    ),

    Exercise(
        id = "u116_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 每天 晚上 都 在 书房 里 阅读 和 写作",
        targetPinyin = "Bàba měitiān wǎnshang dōu zài shūfáng lǐ yuèdú hé xiězuò",
        targetTranslation = "Ayah setiap malam membaca dan menulis di dalam ruang kerja.",
        options = listOf(
            "Ayah setiap malam membaca dan menulis di dalam ruang kerja.",
            "Ibu setiap pagi berolahraga ringan bersama tetangga di taman.",
            "Kakak setiap akhir pekan memasak hidangan spesial di dapur.",
            "Adik setiap sore bermain musik bersama teman di ruang tamu."
        ),
        correctAnswer = "Ayah setiap malam membaca dan menulis di dalam ruang kerja.",
        audioToSpeak = "爸爸每天晚上都在书房里阅读和写作。"
    ),

    Exercise(
        id = "u116_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "新 家 的 书房 采光 特别 好 很 适合 学习",
        targetPinyin = "Xīn jiā de shūfáng cǎiguāng tèbié hǎo hěn shìhé xuéxí",
        targetTranslation = "Pencahayaan ruang baca rumah baru sangat bagus, cocok untuk belajar.",
        sentenceWithBlank = "Pencahayaan ________ rumah baru sangat bagus, cocok untuk belajar.",
        options = listOf("ruang baca", "gudang", "bandara", "apotek"),
        correctAnswer = "ruang baca",
        audioToSpeak = "新家的书房采光特别好很适合学习。"
    ),

    Exercise(
        id = "u116_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dinding ruang belajar ini baru saja dicat warna hijau lembut.",
        targetHanzi = "这 面 墙 刚 刷 了 新 漆",
        targetPinyin = "Zhè miàn qiáng gāng shuā le xīn qī",
        wordChips = listOf("这:Zhè", "面:miàn", "墙:qiáng", "刚:gāng", "刷:shuā", "了:le", "新:xīn", "漆:qī"),
        correctAnswer = "这,面,墙,刚,刷,了,新,漆",
        illustrationRes = 0,
        audioToSpeak = "这面墙刚刷了新漆。"
    ),

    Exercise(
        id = "u116_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam ruang baca terdapat rak buku kayu yang penuh.",
        targetHanzi = "书房 里 放满 了 各种 书籍",
        targetPinyin = "Shūfáng lǐ fàngmǎn le gèzhǒng shūjí",
        wordChips = listOf("书房:Shūfáng", "里:lǐ", "放满:fàngmǎn", "了:le", "各种:gèzhǒng", "书籍:shūjí"),
        correctAnswer = "书房,里,放满,了,各种,书籍",
        audioToSpeak = "书房里放满了各种书籍。"
    )
)
