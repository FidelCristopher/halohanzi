package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 118 (New HSK 5) — Stage 3: 忙碌, 汽油, 强调, 上下
val bab118Stage3Part1Exercises = listOf(
    Exercise(
        id = "u118_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忙碌",
        targetPinyin = "mánglù",
        targetTranslation = "sibuk",
        correctAnswer = "sibuk",
        audioToSpeak = "忙碌",
        pictureOptions = listOf(
            PictureOption("u118_s3_p1_q1_o_1", "sibuk", "", R.drawable.art_work_office, true),
            PictureOption("u118_s3_p1_q1_o_2", "berlibur", "", R.drawable.art_tour_travel, false),
            PictureOption("u118_s3_p1_q1_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u118_s3_p1_q1_o_4", "bernyanyi", "", R.drawable.art_digi_music_sing, false)
        )
    ),

    Exercise(
        id = "u118_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽油",
        targetPinyin = "qìyóu",
        targetTranslation = "bensin",
        correctAnswer = "bensin",
        audioToSpeak = "汽油",
        pictureOptions = listOf(
            PictureOption("u118_s3_p1_q2_o_1", "bensin", "", R.drawable.art_trans_car, true),
            PictureOption("u118_s3_p1_q2_o_2", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u118_s3_p1_q2_o_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u118_s3_p1_q2_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u118_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s3_p1_q3_1", "忙碌", "mánglù", "sibuk"),
            MatchPairItem("u118_s3_p1_q3_2", "汽油", "qìyóu", "bensin"),
            MatchPairItem("u118_s3_p1_q3_3", "加油站", "jiāyóuzhàn", "pom bensin"),
            MatchPairItem("u118_s3_p1_q3_4", "充实", "chōngshí", "penuh makna")
        )
    ),

    Exercise(
        id = "u118_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sibuk",
        sentenceWithBlank = "忙碌 (________)",
        targetHanzi = "忙碌",
        targetPinyin = "mánglù",
        correctAnswer = "manglu",
        keyboardKeys = listOf("m", "a", "n", "g", "l", "u", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "忙碌"
    ),

    Exercise(
        id = "u118_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bensin",
        sentenceWithBlank = "汽油 (________)",
        targetHanzi = "汽油",
        targetPinyin = "qìyóu",
        correctAnswer = "qiyou",
        keyboardKeys = listOf("q", "i", "y", "o", "u", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "汽油"
    ),

    Exercise(
        id = "u118_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 再 忙碌 也 要 记得 按时 吃饭 休息",
        targetPinyin = "Gōngzuò zài mánglù yě yào jìde ànshí chīfàn xiūxi",
        targetTranslation = "Sesibuk apa pun pekerjaan, tetap harus ingat makan dan istirahat tepat waktu.",
        options = listOf(
            "Sesibuk apa pun pekerjaan, tetap harus ingat makan dan istirahat tepat waktu.",
            "Sejauh apa pun perjalanan, tetap harus menjaga barang bawaan dengan aman.",
            "Sesulit apa pun ujian, tetap harus percaya diri dan membaca soal dengan teliti.",
            "Sedingin apa pun cuaca, tetap harus rutin berolahraga ringan setiap pagi."
        ),
        correctAnswer = "Sesibuk apa pun pekerjaan, tetap harus ingat makan dan istirahat tepat waktu.",
        audioToSpeak = "工作再忙碌也要记得按时吃饭休息。"
    ),

    Exercise(
        id = "u118_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 自驾游 前 我们 先 给 汽车 加满 了 汽油",
        targetPinyin = "Chūfā zìjiàyóu qián wǒmen xiān gěi qìchē jiāmǎn le qìyóu",
        targetTranslation = "Sebelum berangkat wisata berkendara, kami isi penuh bensin mobil terlebih dahulu.",
        options = listOf(
            "Sebelum berangkat wisata berkendara, kami isi penuh bensin mobil terlebih dahulu.",
            "Sebelum berangkat ke bandara, kami memeriksa paspor dan tiket pesawat.",
            "Sebelum memulai rapat pagi, kami menyiapkan berkas presentasi di meja.",
            "Sebelum masuk ruang kelas, kami menyapa guru dengan ramah dan sopan."
        ),
        correctAnswer = "Sebelum berangkat wisata berkendara, kami isi penuh bensin mobil terlebih dahulu.",
        audioToSpeak = "出发自驾游前我们先给汽车加满了汽油。"
    ),

    Exercise(
        id = "u118_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 一 天 忙碌 的 工作 喝 碗 热汤 真 舒服",
        targetPinyin = "Jīngguò yì tiān mánglù de gōngzuò hē wǎn rètāng zhēn shūfu",
        targetTranslation = "Setelah seharian bekerja sibuk, minum semangkuk sup hangat sungguh nyaman.",
        sentenceWithBlank = "Setelah seharian bekerja ________, minum semangkuk sup hangat sungguh nyaman.",
        options = listOf("sibuk", "manis", "pendek", "dingin"),
        correctAnswer = "sibuk",
        audioToSpeak = "经过一天忙碌的工作喝碗热汤真舒服。"
    ),

    Exercise(
        id = "u118_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bensin mobil hampir habis, mari cari pom bensin terdekat.",
        targetHanzi = "车 里 的 汽油 快 用完 了",
        targetPinyin = "Chē lǐ de qìyóu kuài yòngwán le",
        wordChips = listOf("车:Chē", "里:lǐ", "的:de", "汽油:qìyóu", "快:kuài", "用完:yòngwán", "了:le"),
        correctAnswer = "车,里,的,汽油,快,用完,了",
        illustrationRes = 0,
        audioToSpeak = "车里的汽油快用完了。"
    ),

    Exercise(
        id = "u118_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kehidupan minggu ini sangat sibuk tetapi penuh pencapaian.",
        targetHanzi = "这 周 虽然 忙碌 但 很 充实",
        targetPinyin = "Zhè zhōu suīrán mánglù dàn hěn chōngshí",
        wordChips = listOf("这:Zhè", "周:zhōu", "虽然:suīrán", "忙碌:mánglù", "但:dàn", "很:hěn", "充实:chōngshí"),
        correctAnswer = "这,周,虽然,忙碌,但,很,充实",
        audioToSpeak = "这周虽然忙碌但很充实。"
    )
)

val bab118Stage3Part2Exercises = listOf(
    Exercise(
        id = "u118_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强调",
        targetPinyin = "qiángdiào",
        targetTranslation = "menekankan",
        correctAnswer = "menekankan",
        audioToSpeak = "强调",
        pictureOptions = listOf(
            PictureOption("u118_s3_p2_q1_o_1", "menekankan", "", R.drawable.art_person_guru, true),
            PictureOption("u118_s3_p2_q1_o_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u118_s3_p2_q1_o_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u118_s3_p2_q1_o_4", "tetangga", "", R.drawable.art_rel_neighbor, false)
        )
    ),

    Exercise(
        id = "u118_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上下",
        targetPinyin = "shàngxià",
        targetTranslation = "atas bawah / sekitar",
        correctAnswer = "atas bawah / sekitar",
        audioToSpeak = "上下",
        pictureOptions = listOf(
            PictureOption("u118_s3_p2_q2_o_1", "atas bawah / sekitar", "", R.drawable.art_pos_up, true),
            PictureOption("u118_s3_p2_q2_o_2", "sebelah kiri", "", R.drawable.art_pos_left, false),
            PictureOption("u118_s3_p2_q2_o_3", "sebelah kanan", "", R.drawable.art_pos_right, false),
            PictureOption("u118_s3_p2_q2_o_4", "di depan", "", R.drawable.art_pos_front, false)
        )
    ),

    Exercise(
        id = "u118_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s3_p2_q3_1", "强调", "qiángdiào", "menekankan"),
            MatchPairItem("u118_s3_p2_q3_2", "上下", "shàngxià", "atas bawah / sekitar"),
            MatchPairItem("u118_s3_p2_q3_3", "安全", "ānquán", "keselamatan"),
            MatchPairItem("u118_s3_p2_q3_4", "反复", "fǎnfù", "berulang kali")
        )
    ),

    Exercise(
        id = "u118_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menekankan",
        sentenceWithBlank = "强调 (________)",
        targetHanzi = "强调",
        targetPinyin = "qiángdiào",
        correctAnswer = "qiangdiao",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "d", "o", "e", "u", "b", "h", "j"),
        audioToSpeak = "强调"
    ),

    Exercise(
        id = "u118_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atas bawah / sekitar",
        sentenceWithBlank = "上下 (________)",
        targetHanzi = "上下",
        targetPinyin = "shàngxià",
        correctAnswer = "shangxia",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "x", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上下"
    ),

    Exercise(
        id = "u118_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "营养师 反复 强调 每天 要 多 吃 新鲜 蔬菜",
        targetPinyin = "Yíngyǎngshī fǎnfù qiángdiào měitiān yào duō chī xīnxiān shūcài",
        targetTranslation = "Ahli gizi berulang kali menekankan agar setiap hari banyak makan sayuran segar.",
        options = listOf(
            "Ahli gizi berulang kali menekankan agar setiap hari banyak makan sayuran segar.",
            "Pelatih renang berulang kali mencontohkan teknik pernapasan di tepi kolam.",
            "Manajer proyek berulang kali memeriksa jadwal pengiriman barang di gudang.",
            "Pemandu wisata berulang kali mengingatkan waktu berkumpul di pintu gerbang."
        ),
        correctAnswer = "Ahli gizi berulang kali menekankan agar setiap hari banyak makan sayuran segar.",
        audioToSpeak = "营养师反复强调每天要多吃新鲜蔬菜。"
    ),

    Exercise(
        id = "u118_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 经验 丰富 的 大厨 年龄 在 五十 岁 上下",
        targetPinyin = "Zhè wèi jīngyàn fēngfù de dàchú niánlíng zài wǔshí suì shàngxià",
        targetTranslation = "Usia koki berpengalaman ini sekitar lima puluh tahun.",
        options = listOf(
            "Usia koki berpengalaman ini sekitar lima puluh tahun.",
            "Jarak restoran baru ini dari stasiun sekitar dua kilometer.",
            "Harga paket makan siang ini sekitar tiga puluh yuan.",
            "Waktu perjalanan kereta cepat ini sekitar dua jam."
        ),
        correctAnswer = "Usia koki berpengalaman ini sekitar lima puluh tahun.",
        audioToSpeak = "这位经验丰富的大厨年龄在五十岁上下。"
    ),

    Exercise(
        id = "u118_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老师 在 课上 特别 强调 了 食品 安全 问题",
        targetPinyin = "Lǎoshī zài kèshàng tèbié qiángdiào le shípǐn ānquán wèntí",
        targetTranslation = "Guru di kelas secara khusus menekankan masalah keamanan pangan.",
        sentenceWithBlank = "Guru di kelas secara khusus ________ masalah keamanan pangan.",
        options = listOf("menekankan", "menjemur", "membeli", "memotong"),
        correctAnswer = "menekankan",
        audioToSpeak = "老师在课上特别强调了食品安全问题。"
    ),

    Exercise(
        id = "u118_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat naik turun tangga harap selalu berpegangan pada pegangan tangan.",
        targetHanzi = "上下 楼梯 时 请 注意 安全",
        targetPinyin = "Shàngxià lóutī shí qǐng zhùyì ānquán",
        wordChips = listOf("上下:Shàngxià", "楼梯:lóutī", "时:shí", "请:qǐng", "注意:zhùyì", "安全:ānquán"),
        correctAnswer = "上下,楼梯,时,请,注意,安全",
        illustrationRes = 0,
        audioToSpeak = "上下楼梯时请注意安全。"
    ),

    Exercise(
        id = "u118_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter menekankan pentingnya pola makan seimbang setiap hari.",
        targetHanzi = "医生 强调 保持 饮食 均衡",
        targetPinyin = "Yīshēng qiángdiào bǎochí yǐnshí jūnhéng",
        wordChips = listOf("医生:Yīshēng", "强调:qiángdiào", "保持:bǎochí", "饮食:yǐnshí", "均衡:jūnhéng"),
        correctAnswer = "医生,强调,保持,饮食,均衡",
        audioToSpeak = "医生强调保持饮食均衡。"
    )
)
