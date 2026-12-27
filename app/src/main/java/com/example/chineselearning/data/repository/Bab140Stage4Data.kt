package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 140 (New HSK 5) — Stage 4: 台阶, 显然, 消极, 迅速
val bab140Stage4Part1Exercises = listOf(
    Exercise(
        id = "u140_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台阶",
        targetPinyin = "táijiē",
        targetTranslation = "anak tangga",
        correctAnswer = "anak tangga",
        audioToSpeak = "台阶",
        pictureOptions = listOf(
            PictureOption("u140_s4_p1_q1_o_1", "anak tangga", "", R.drawable.art_pos_up, true),
            PictureOption("u140_s4_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s4_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s4_p1_q1_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u140_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显然",
        targetPinyin = "xiǎnrán",
        targetTranslation = "jelas sekali / tampak jelas",
        correctAnswer = "jelas sekali / tampak jelas",
        audioToSpeak = "显然",
        pictureOptions = listOf(
            PictureOption("u140_s4_p1_q2_o_1", "jelas sekali / tampak jelas", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u140_s4_p1_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u140_s4_p1_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u140_s4_p1_q2_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u140_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s4_p1_q3_1", "台阶", "táijiē", "anak tangga"),
            MatchPairItem("u140_s4_p1_q3_2", "显然", "xiǎnrán", "jelas sekali"),
            MatchPairItem("u140_s4_p1_q3_3", "扶手", "fúshǒu", "pegangan tangga"),
            MatchPairItem("u140_s4_p1_q3_4", "准备", "zhǔnbèi", "persiapan")
        )
    ),

    Exercise(
        id = "u140_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak tangga",
        sentenceWithBlank = "台阶 (________)",
        targetHanzi = "台阶",
        targetPinyin = "táijiē",
        correctAnswer = "taijie",
        keyboardKeys = listOf("t", "a", "i", "j", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "台阶"
    ),

    Exercise(
        id = "u140_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas sekali / tampak jelas",
        sentenceWithBlank = "显然 (________)",
        targetHanzi = "显然",
        targetPinyin = "xiǎnrán",
        correctAnswer = "xianran",
        keyboardKeys = listOf("x", "i", "a", "n", "r", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "显然"
    ),

    Exercise(
        id = "u140_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨天 上下 户外 台阶 时 请 扶好 栏杆 注意 脚下 安全",
        targetPinyin = "Yǔtiān shàngxià hùwài táijiē shí qǐng fúhǎo lángān zhùyì jiǎoxià ānquán",
        targetTranslation = "Saat naik turun anak tangga luar ruangan di hari hujan, harap pegang pagar dan perhatikan langkah.",
        options = listOf(
            "Saat naik turun anak tangga luar ruangan di hari hujan, harap pegang pagar dan perhatikan langkah.",
            "Saat berkunjung ke kebun binatang, pengunjung dilarang memberi makan satwa sembarangan.",
            "Saat memesan makanan di restoran, tanyakan terlebih dahulu tingkat kepedasan hidangannya.",
            "Saat membaca di malam hari, nyalakan lampu meja agar mata tidak cepat lelah."
        ),
        correctAnswer = "Saat naik turun anak tangga luar ruangan di hari hujan, harap pegang pagar dan perhatikan langkah.",
        audioToSpeak = "雨天上下户外台阶时请扶好栏杆注意脚下安全。"
    ),

    Exercise(
        id = "u140_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天空 乌云 密布 狂风 四起 显然 马上 就 要 下 大雨 了",
        targetPinyin = "Tiānkōng wūyún mìbù kuángfēng sìqǐ xiǎnrán mǎshàng jiù yào xià dàyǔ le",
        targetTranslation = "Langit tertutup awan gelap dan angin kencang bertiup, jelas sekali sebentar lagi akan turun hujan deras.",
        options = listOf(
            "Langit tertutup awan gelap dan angin kencang bertiup, jelas sekali sebentar lagi akan turun hujan deras.",
            "Taman bunga di pusat kota penuh warna, banyak keluarga datang berfoto bersama pagi ini.",
            "Ruang kelas baru di lantai dua sangat terang, para siswa belajar dengan penuh semangat.",
            "Kereta cepat menuju pesisir melaju sangat halus, penumpang bisa beristirahat dengan nyaman."
        ),
        correctAnswer = "Langit tertutup awan gelap dan angin kencang bertiup, jelas sekali sebentar lagi akan turun hujan deras.",
        audioToSpeak = "天空乌云密布狂风四起显然马上就要下大雨了。"
    ),

    Exercise(
        id = "u140_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "面对 这 场 突发 洪水 大家 显然 已经 做好 了 充分 准备",
        targetPinyin = "Miànduì zhè chǎng tūfā hóngshuǐ dàjiā xiǎnrán yǐjīng zuòhǎo le chōngfèn zhǔnbèi",
        targetTranslation = "Menghadapi banjir mendadak ini, semua orang jelas sekali sudah melakukan persiapan matang.",
        sentenceWithBlank = "Menghadapi banjir mendadak ini, semua orang ________ sudah melakukan persiapan matang.",
        options = listOf("jelas sekali", "kebetulan", "pesimis", "licin"),
        correctAnswer = "jelas sekali",
        audioToSpeak = "面对这场突发洪水大家显然已经做好了充分准备。"
    ),

    Exercise(
        id = "u140_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia duduk beristirahat sebentar di anak tangga depan pintu.",
        targetHanzi = "他 坐 在 门口 的 台阶 上 歇 了 一会儿",
        targetPinyin = "Tā zuò zài ménkǒu de táijiē shàng xiē le yíhuìr",
        wordChips = listOf("他:Tā", "坐:zuò", "在:zài", "门口:ménkǒu", "的:de", "台阶:táijiē", "上:shàng", "歇:xiē", "了:le", "一会儿:yíhuìr"),
        correctAnswer = "他,坐,在,门口,的,台阶,上,歇,了,一会儿",
        illustrationRes = 0,
        audioToSpeak = "他坐在门口的台阶上歇了一会儿。"
    ),

    Exercise(
        id = "u140_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jelas sekali rencana pencegahan ini jauh lebih aman dan efektif.",
        targetHanzi = "这 个 防灾 方案 显然 更 有效",
        targetPinyin = "Zhè gè fángzāi fāngàn xiǎnrán gèng yǒuxiào",
        wordChips = listOf("这:Zhè", "个:gè", "防灾:fángzāi", "方案:fāngàn", "显然:xiǎnrán", "更:gèng", "有效:yǒuxiào"),
        correctAnswer = "这,个,防灾,方案,显然,更,有效",
        audioToSpeak = "这个防灾方案显然更有效。"
    )
)

val bab140Stage4Part2Exercises = listOf(
    Exercise(
        id = "u140_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消极",
        targetPinyin = "xiāojí",
        targetTranslation = "pasif / pesimis / negatif",
        correctAnswer = "pasif / pesimis / negatif",
        audioToSpeak = "消极",
        pictureOptions = listOf(
            PictureOption("u140_s4_p2_q1_o_1", "pasif / pesimis / negatif", "", R.drawable.art_med_headache, true),
            PictureOption("u140_s4_p2_q1_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u140_s4_p2_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s4_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u140_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迅速",
        targetPinyin = "xùnsù",
        targetTranslation = "cepat / tangkas / segera",
        correctAnswer = "cepat / tangkas / segera",
        audioToSpeak = "迅速",
        pictureOptions = listOf(
            PictureOption("u140_s4_p2_q2_o_1", "cepat / tangkas / segera", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u140_s4_p2_q2_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u140_s4_p2_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u140_s4_p2_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u140_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s4_p2_q3_1", "消极", "xiāojí", "pesimis / negatif"),
            MatchPairItem("u140_s4_p2_q3_2", "迅速", "xùnsù", "cepat / tangkas"),
            MatchPairItem("u140_s4_p2_q3_3", "积极", "jījí", "positif / aktif"),
            MatchPairItem("u140_s4_p2_q3_4", "行动", "xíngdòng", "tindakan")
        )
    ),

    Exercise(
        id = "u140_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasif / pesimis / negatif",
        sentenceWithBlank = "消极 (________)",
        targetHanzi = "消极",
        targetPinyin = "xiāojí",
        correctAnswer = "xiaoji",
        keyboardKeys = listOf("x", "i", "a", "o", "j", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "消极"
    ),

    Exercise(
        id = "u140_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cepat / tangkas / segera",
        sentenceWithBlank = "迅速 (________)",
        targetHanzi = "迅速",
        targetPinyin = "xùnsù",
        correctAnswer = "xunsu",
        keyboardKeys = listOf("x", "u", "n", "s", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "迅速"
    ),

    Exercise(
        id = "u140_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 困难 与 灾害 时 消极 抱怨 没有 用 积极 应对 才 是 关键",
        targetPinyin = "Yùdào kùnnan yǔ zāihài shí xiāojí bàoyuàn méiyǒu yòng jījí yìngduì cái shì guānjiàn",
        targetTranslation = "Saat menghadapi kesulitan dan bencana, mengeluh pesimis tidak berguna; bertindak positiflah kuncinya.",
        options = listOf(
            "Saat menghadapi kesulitan dan bencana, mengeluh pesimis tidak berguna; bertindak positiflah kuncinya.",
            "Saat berlibur ke daerah pegunungan, membawa jaket hangat dan sepatu nyaman sangat membantu.",
            "Saat memasak sup sayuran, menambahkan sedikit jahe membuat rasanya jauh lebih segar.",
            "Saat belajar bahasa baru, berlatih mendengarkan setiap hari membuat pelafalan makin alami."
        ),
        correctAnswer = "Saat menghadapi kesulitan dan bencana, mengeluh pesimis tidak berguna; bertindak positiflah kuncinya.",
        audioToSpeak = "遇到困难与灾害时消极抱怨没有用积极应对才是关键。"
    ),

    Exercise(
        id = "u140_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "接到 险情 报告 后 救援队 迅速 赶赴 现场 展开 搜救",
        targetPinyin = "Jiēdào xiǎnqíng bàogào hòu jiùyuánduì xùnsù gǎnfù xiànchǎng zhǎnkāi sōujiù",
        targetTranslation = "Setelah menerima laporan bahaya, tim penyelamat segera menuju lokasi untuk melakukan evakuasi.",
        options = listOf(
            "Setelah menerima laporan bahaya, tim penyelamat segera menuju lokasi untuk melakukan evakuasi.",
            "Setelah selesai berbelanja di pasar, ibu langsung pulang menyiapkan makan siang keluarga.",
            "Setelah matahari terbenam di barat, lampu-lampu taman kota menyala secara serempak.",
            "Setelah lulus dari universitas, ia memutuskan kembali ke kampung halaman membangun desa."
        ),
        correctAnswer = "Setelah menerima laporan bahaya, tim penyelamat segera menuju lokasi untuk melakukan evakuasi.",
        audioToSpeak = "接到险情报告后救援队迅速赶赴现场展开搜救。"
    ),

    Exercise(
        id = "u140_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "消防员 动作 迅速 不到 二十分钟 就 彻底 扑灭 了 火情",
        targetPinyin = "Xiāofángyuán dòngzuò xùnsù búdào èrshífēnzhōng jiù chèdǐ pūmiè le huǒqíng",
        targetTranslation = "Petugas pemadam bergerak sangat cepat, kurang dari dua puluh menit api sudah padam total.",
        sentenceWithBlank = "Petugas pemadam bergerak sangat ________, kurang dari dua puluh menit api sudah padam total.",
        options = listOf("cepat", "pesimis", "licin", "sendirian"),
        correctAnswer = "cepat",
        audioToSpeak = "消防员动作迅速不到二十分钟就彻底扑灭了火情。"
    ),

    Exercise(
        id = "u140_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita tidak boleh bersikap pesimis ketika menghadapi tantangan hidup.",
        targetHanzi = "面对 挑战 我们 不能 抱 有 消极 态度",
        targetPinyin = "Miànduì tiǎozhàn wǒmen bùnéng bào yǒu xiāojí tàidu",
        wordChips = listOf("面对:Miànduì", "挑战:tiǎozhàn", "我们:wǒmen", "不能:bùnéng", "抱:bào", "有:yǒu", "消极:xiāojí", "态度:tàidu"),
        correctAnswer = "面对,挑战,我们,不能,抱,有,消极,态度",
        illustrationRes = 0,
        audioToSpeak = "面对挑战我们不能抱有消极态度。"
    ),

    Exercise(
        id = "u140_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berita peringatan cuaca itu tersebar sangat cepat di masyarakat.",
        targetHanzi = "预警 信息 在 社区 里 传播 得 很 迅速",
        targetPinyin = "Yùjǐng xìnxī zài shèqū lǐ chuánbō de hěn xùnsù",
        wordChips = listOf("预警:Yùjǐng", "信息:xìnxī", "在:zài", "社区:shèqū", "里:lǐ", "传播:chuánbō", "得:de", "很:hěn", "迅速:xùnsù"),
        correctAnswer = "预警,信息,在,社区,里,传播,得,很,迅速",
        audioToSpeak = "预警信息在社区里传播得很迅速。"
    )
)
