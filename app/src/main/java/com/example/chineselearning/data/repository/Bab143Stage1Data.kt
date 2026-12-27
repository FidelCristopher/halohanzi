package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 143 (New HSK 5) — Stage 1: 表面, 差距, 长途, 超速
val bab143Stage1Part1Exercises = listOf(
    Exercise(
        id = "u143_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表面",
        targetPinyin = "biǎomiàn",
        targetTranslation = "permukaan",
        correctAnswer = "permukaan",
        audioToSpeak = "表面",
        pictureOptions = listOf(
            PictureOption("u143_s1_p1_q1_o_1", "permukaan", "", R.drawable.art_pos_up, true),
            PictureOption("u143_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u143_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s1_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u143_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差距",
        targetPinyin = "chājù",
        targetTranslation = "kesenjangan / selisih jarak",
        correctAnswer = "kesenjangan / selisih jarak",
        audioToSpeak = "差距",
        pictureOptions = listOf(
            PictureOption("u143_s1_p1_q2_o_1", "kesenjangan / selisih jarak", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u143_s1_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u143_s1_p1_q2_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u143_s1_p1_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u143_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s1_p1_q3_1", "表面", "biǎomiàn", "permukaan"),
            MatchPairItem("u143_s1_p1_q3_2", "差距", "chājù", "selisih / kesenjangan"),
            MatchPairItem("u143_s1_p1_q3_3", "地球", "dìqiú", "bumi"),
            MatchPairItem("u143_s1_p1_q3_4", "缩小", "suōxiǎo", "memperkecil")
        )
    ),

    Exercise(
        id = "u143_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan",
        sentenceWithBlank = "表面 (________)",
        targetHanzi = "表面",
        targetPinyin = "biǎomiàn",
        correctAnswer = "biaomian",
        keyboardKeys = listOf("b", "i", "a", "o", "m", "n", "e", "u", "d", "g", "h", "j"),
        audioToSpeak = "表面"
    ),

    Exercise(
        id = "u143_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesenjangan / selisih jarak",
        sentenceWithBlank = "差距 (________)",
        targetHanzi = "差距",
        targetPinyin = "chājù",
        correctAnswer = "chaju",
        keyboardKeys = listOf("c", "h", "a", "j", "u", "e", "i", "o", "b", "d", "g", "l"),
        audioToSpeak = "差距"
    ),

    Exercise(
        id = "u143_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地球 表面 大约 有 百分之七十 的 面积 被 海洋 覆盖",
        targetPinyin = "Dìqiú biǎomiàn dàyuē yǒu bǎifēnzhīqīshí de miànjī bèi hǎiyáng fùgài",
        targetTranslation = "Sekitar tujuh puluh persen permukaan bumi ditutupi oleh lautan.",
        options = listOf(
            "Sekitar tujuh puluh persen permukaan bumi ditutupi oleh lautan.",
            "Sekitar dua puluh menit lagi kereta cepat akan tiba di stasiun tujuan.",
            "Sekitar seratus pelajar mengikuti kegiatan bersih pantai pada pagi hari.",
            "Sekitar pukul enam sore lampu-lampu di taman kota mulai dinyalakan."
        ),
        correctAnswer = "Sekitar tujuh puluh persen permukaan bumi ditutupi oleh lautan.",
        audioToSpeak = "地球表面大约有百分之七十的面积被海洋覆盖。"
    ),

    Exercise(
        id = "u143_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "南北 地区 冬天 的 气温 差距 非常 大 穿衣 截然 不同",
        targetPinyin = "Nánběi dìqū dōngtiān de qìwēn chājù fēicháng dà chuānyī jiérán bùtóng",
        targetTranslation = "Selisih suhu musim dingin antara wilayah utara dan selatan sangat besar, pakaiannya pun jauh berbeda.",
        options = listOf(
            "Selisih suhu musim dingin antara wilayah utara dan selatan sangat besar, pakaiannya pun jauh berbeda.",
            "Jadwal bus antarkota pada hari libur sangat padat sehingga perlu pesan tiket lebih awal.",
            "Menu sarapan di hotel ini sangat beragam mulai dari bubur hangat hingga roti panggang.",
            "Koleksi buku geografi di perpustakaan ini ditata rapi berdasarkan benua dan negara."
        ),
        correctAnswer = "Selisih suhu musim dingin antara wilayah utara dan selatan sangat besar, pakaiannya pun jauh berbeda.",
        audioToSpeak = "南北地区冬天的气温差距非常大穿衣截然不同。"
    ),

    Exercise(
        id = "u143_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "清晨 的 湖水 表面 平静 得 像 一 面 明亮 的 镜子",
        targetPinyin = "Qīngchén de húshuǐ biǎomiàn píngjìng de xiàng yí miàn míngliàng de jìngzi",
        targetTranslation = "Permukaan air danau di pagi hari tenang bagaikan sebuah cermin yang jernih.",
        sentenceWithBlank = "________ air danau di pagi hari tenang bagaikan sebuah cermin yang jernih.",
        options = listOf("Permukaan", "Posisi", "Pusat", "Ruang"),
        correctAnswer = "Permukaan",
        audioToSpeak = "清晨的湖水表面平静得像一面明亮的镜子。"
    ),

    Exercise(
        id = "u143_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selisih jarak kedua rute ini sebenarnya tidak terlalu jauh.",
        targetHanzi = "两 条 路线 的 距离 差距 不大",
        targetPinyin = "Liǎng tiáo lùxiàn de jùlí chājù búdà",
        wordChips = listOf("两:Liǎng", "条:tiáo", "路线:lùxiàn", "的:de", "距离:jùlí", "差距:chājù", "不大:búdà"),
        correctAnswer = "两,条,路线,的,距离,差距,不大",
        illustrationRes = 0,
        audioToSpeak = "两条路线的距离差距不大。"
    ),

    Exercise(
        id = "u143_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan menilai sesuatu hanya dari permukaannya saja.",
        targetHanzi = "看 问题 不能 只 看 表面 现象",
        targetPinyin = "Kàn wèntí bùnéng zhǐ kàn biǎomiàn xiànxiàng",
        wordChips = listOf("看:Kàn", "问题:wèntí", "不能:bùnéng", "只:zhǐ", "看:kàn", "表面:biǎomiàn", "现象:xiànxiàng"),
        correctAnswer = "看,问题,不能,只,看,表面,现象",
        audioToSpeak = "看问题不能只看表面现象。"
    )
)

val bab143Stage1Part2Exercises = listOf(
    Exercise(
        id = "u143_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长途",
        targetPinyin = "chángtú",
        targetTranslation = "jarak jauh",
        correctAnswer = "jarak jauh",
        audioToSpeak = "长途",
        pictureOptions = listOf(
            PictureOption("u143_s1_p2_q1_o_1", "jarak jauh", "", R.drawable.art_trans_train, true),
            PictureOption("u143_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u143_s1_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u143_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超速",
        targetPinyin = "chāosù",
        targetTranslation = "ngebut / melampaui batas kecepatan",
        correctAnswer = "ngebut / melampaui batas kecepatan",
        audioToSpeak = "超速",
        pictureOptions = listOf(
            PictureOption("u143_s1_p2_q2_o_1", "ngebut / melampaui batas kecepatan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u143_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s1_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u143_s1_p2_q2_o_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u143_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s1_p2_q3_1", "长途", "chángtú", "jarak jauh"),
            MatchPairItem("u143_s1_p2_q3_2", "超速", "chāosù", "melampaui kecepatan"),
            MatchPairItem("u143_s1_p2_q3_3", "旅行", "lǚxíng", "perjalanan"),
            MatchPairItem("u143_s1_p2_q3_4", "驾驶", "jiàshǐ", "mengemudi")
        )
    ),

    Exercise(
        id = "u143_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarak jauh",
        sentenceWithBlank = "长途 (________)",
        targetHanzi = "长途",
        targetPinyin = "chángtú",
        correctAnswer = "changtu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "t", "u", "e", "i", "o", "b", "d"),
        audioToSpeak = "长途"
    ),

    Exercise(
        id = "u143_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ngebut / melampaui batas kecepatan",
        sentenceWithBlank = "超速 (________)",
        targetHanzi = "超速",
        targetPinyin = "chāosù",
        correctAnswer = "chaosu",
        keyboardKeys = listOf("c", "h", "a", "o", "s", "u", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "超速"
    ),

    Exercise(
        id = "u143_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "跑 长途 自驾游 之前 务必 仔细 检查 轮胎 和 刹车 系统",
        targetPinyin = "Pǎo chángtú zìjiàyóu zhīqián wùbì zǐxì jiǎnchá lúntāi hé shāchē xìtǒng",
        targetTranslation = "Sebelum melakukan perjalanan darat jarak jauh, wajib periksa ban dan sistem rem dengan teliti.",
        options = listOf(
            "Sebelum melakukan perjalanan darat jarak jauh, wajib periksa ban dan sistem rem dengan teliti.",
            "Sebelum menghadiri rapat pagi di kantor, siapkan berkas presentasi di atas meja.",
            "Sebelum memasak sup hangat di dapur, cuci semua sayuran segar hingga bersih.",
            "Sebelum tidur malam di kamar, matikan lampu utama agar istirahat lebih nyenyak."
        ),
        correctAnswer = "Sebelum melakukan perjalanan darat jarak jauh, wajib periksa ban dan sistem rem dengan teliti.",
        audioToSpeak = "跑长途自驾游之前务必仔细检查轮胎和刹车系统。"
    ),

    Exercise(
        id = "u143_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高速 公路 上 严禁 超速 行驶 安全 永远 是 第一位 的",
        targetPinyin = "Gāosù gōnglù shàng yánjìn chāosù xíngshǐ ānquán yǒngyuǎn shì dìyīwèi de",
        targetTranslation = "Di jalan tol dilarang keras melaju melebihi batas kecepatan, keselamatan selalu nomor satu.",
        options = listOf(
            "Di jalan tol dilarang keras melaju melebihi batas kecepatan, keselamatan selalu nomor satu.",
            "Di taman kota tersedia banyak bangku nyaman untuk warga beristirahat sore hari.",
            "Di perpustakaan daerah tersedia layanan peminjaman buku elektronik secara gratis.",
            "Di pasar tradisional pagi ini banyak pedagang menjual buah lokal hasil panen."
        ),
        correctAnswer = "Di jalan tol dilarang keras melaju melebihi batas kecepatan, keselamatan selalu nomor satu.",
        audioToSpeak = "高速公路上严禁超速行驶安全永远是第一位的。"
    ),

    Exercise(
        id = "u143_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 趟 长途 客车 每 隔 两 小时 会 在 服务区 停车 休息",
        targetPinyin = "Zhè tàng chángtú kèchē měi gé liǎng xiǎoshí huì zài fúwùqū tíngchē xiūxi",
        targetTranslation = "Bus jarak jauh ini berhenti beristirahat di rest area setiap dua jam sekali.",
        sentenceWithBlank = "Bus ________ ini berhenti beristirahat di rest area setiap dua jam sekali.",
        options = listOf("jarak jauh", "mendalam", "tuntas", "kuno"),
        correctAnswer = "jarak jauh",
        audioToSpeak = "这趟长途客车每隔两小时会在服务区停车休息。"
    ),

    Exercise(
        id = "u143_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengemudi yang melampaui batas kecepatan akan terekam kamera jalan.",
        targetHanzi = "超速 行驶 既 危险 又 会 被 罚款",
        targetPinyin = "Chāosù xíngshǐ jì wēixiǎn yòu huì bèi fákuǎn",
        wordChips = listOf("超速:Chāosù", "行驶:xíngshǐ", "既:jì", "危险:wēixiǎn", "又:yòu", "会:huì", "被:bèi", "罚款:fákuǎn"),
        correctAnswer = "超速,行驶,既,危险,又,会,被,罚款",
        illustrationRes = 0,
        audioToSpeak = "超速行驶既危险又会被罚款。"
    ),

    Exercise(
        id = "u143_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penerbangan jarak jauh ini memakan waktu sekitar sepuluh jam.",
        targetHanzi = "这 趟 长途 航班 需要 飞 十 小时",
        targetPinyin = "Zhè tàng chángtú hángbān xūyào fēi shí xiǎoshí",
        wordChips = listOf("这:Zhè", "趟:tàng", "长途:chángtú", "航班:hángbān", "需要:xūyào", "飞:fēi", "十:shí", "小时:xiǎoshí"),
        correctAnswer = "这,趟,长途,航班,需要,飞,十,小时",
        audioToSpeak = "这趟长途航班需要飞十小时。"
    )
)
