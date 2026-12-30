package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab228Stage3Part1Exercises = listOf(
    Exercise(
        id = "u228_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请扫描屏幕上的二维码完成签到",
        targetPinyin = "Qǐng sǎomiáo píngmù shàng de èrwéimǎ wánchéng qiāndào",
        targetTranslation = "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
        dialogueSpeakerText = "如果网页打不开可以换一个浏览器试试",
        dialogueSpeakerPinyin = "Rúguǒ wǎngyè dǎbùkāi kěyǐ huàn yígè liúlǎnqì shìshi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上:shàng", "扫描:sǎomiáo", "完成:wánchéng", "请:Qǐng", "屏幕:píngmù", "签到:qiāndào", "的:de", "二维码:èrwéimǎ"),
        correctAnswer = "请,扫描,屏幕,上,的,二维码,完成,签到",
        audioToSpeak = "请扫描屏幕上的二维码完成签到"
    ),
    Exercise(
        id = "u228_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "如果网页打不开可以换一个浏览器试试",
        targetPinyin = "Rúguǒ wǎngyè dǎbùkāi kěyǐ huàn yígè liúlǎnqì shìshi",
        targetTranslation = "Jika halaman web tidak terbuka coba ganti peramban lain.",
        dialogueSpeakerText = "请扫描屏幕上的二维码完成签到",
        dialogueSpeakerPinyin = "Qǐng sǎomiáo píngmù shàng de èrwéimǎ wánchéng qiāndào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("如果:Rúguǒ", "换:huàn", "可以:kěyǐ", "一个:yígè", "网页:wǎngyè", "浏览器:liúlǎnqì", "打不开:dǎbùkāi", "试试:shìshi"),
        correctAnswer = "如果,网页,打不开,可以,换,一个,浏览器,试试",
        audioToSpeak = "如果网页打不开可以换一个浏览器试试"
    ),
    Exercise(
        id = "u228_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请扫描屏幕上的二维码完成签到",
        targetPinyin = "Qǐng sǎomiáo píngmù shàng de èrwéimǎ wánchéng qiāndào",
        targetTranslation = "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
        sentenceWithBlank = "____ 扫描 屏幕 上 的 二维码 完成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "签到:qiāndào", "上:shàng", "扫描:sǎomiáo"),
        correctAnswer = "请,签到",
        audioToSpeak = "请扫描屏幕上的二维码完成签到"
    ),
    Exercise(
        id = "u228_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "如果网页打不开可以换一个浏览器试试",
        targetPinyin = "Rúguǒ wǎngyè dǎbùkāi kěyǐ huàn yígè liúlǎnqì shìshi",
        targetTranslation = "Jika halaman web tidak terbuka coba ganti peramban lain.",
        sentenceWithBlank = "____ 网页 打不开 可以 换 一个 浏览器 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("如果:Rúguǒ", "试试:shìshi", "换:huàn", "可以:kěyǐ"),
        correctAnswer = "如果,试试",
        audioToSpeak = "如果网页打不开可以换一个浏览器试试"
    ),
    Exercise(
        id = "u228_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扫描",
        targetPinyin = "sǎomiáo",
        targetTranslation = "memindai (scan)",
        correctAnswer = "memindai (scan)",
        audioToSpeak = "扫描",
        pictureOptions = listOf(
            PictureOption("u228_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u228_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u228_s3_p1_opt1_1", "memindai (scan)", "", R.drawable.art_digi_internet, true),
            PictureOption("u228_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u228_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浏览器",
        targetPinyin = "liúlǎnqì",
        targetTranslation = "peramban web (browser)",
        correctAnswer = "peramban web (browser)",
        audioToSpeak = "浏览器",
        pictureOptions = listOf(
            PictureOption("u228_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u228_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u228_s3_p1_opt2_1", "peramban web (browser)", "", R.drawable.art_digi_internet, true),
            PictureOption("u228_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u228_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排除",
        targetPinyin = "páichú",
        targetTranslation = "menyingkirkan",
        correctAnswer = "menyingkirkan",
        audioToSpeak = "排除",
        pictureOptions = listOf(
            PictureOption("u228_s3_p1_q3_pc1_opt1", "menyingkirkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u228_s3_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u228_s3_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u228_s3_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u228_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s3_p1_m3_1", "扫描", "sǎomiáo", "memindai (scan)"),
            MatchPairItem("u228_s3_p1_m3_2", "浏览器", "liúlǎnqì", "peramban web (browser)"),
            MatchPairItem("u228_s3_p1_m3_3", "排除", "páichú", "menyingkirkan")
        )
    ),

    Exercise(
        id = "u228_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindai (scan)",
        sentenceWithBlank = "扫描 (________)",
        targetHanzi = "扫描",
        targetPinyin = "sǎomiáo",
        correctAnswer = "saomiao",
        keyboardKeys = listOf("s", "a", "o", "m", "i", "e", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "扫描"
    ),

    Exercise(
        id = "u228_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peramban web (browser)",
        sentenceWithBlank = "浏览器 (________)",
        targetHanzi = "浏览器",
        targetPinyin = "liúlǎnqì",
        correctAnswer = "liulanqi",
        keyboardKeys = listOf("l", "i", "u", "a", "n", "q", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "浏览器"
    ),

    Exercise(
        id = "u228_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 扫描 屏幕 上 的 二维码 完成 签到",
        targetPinyin = "Qǐng sǎomiáo píngmù shàng de èrwéimǎ wánchéng qiāndào",
        targetTranslation = "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
        correctAnswer = "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
        audioToSpeak = "请扫描屏幕上的二维码完成签到",
        options = listOf(
            "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
            "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
            "Jika halaman web tidak terbuka coba ganti peramban lain.",
            "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan."
        )
    ),

    Exercise(
        id = "u228_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "如果 网页 打不开 可以 换 一个 浏览器 试试",
        targetPinyin = "Rúguǒ wǎngyè dǎbùkāi kěyǐ huàn yígè liúlǎnqì shìshi",
        targetTranslation = "Jika halaman web tidak terbuka coba ganti peramban lain.",
        correctAnswer = "Jika halaman web tidak terbuka coba ganti peramban lain.",
        illustrationRes = 0,
        audioToSpeak = "如果网页打不开可以换一个浏览器试试",
        options = listOf(
            "Jika halaman web tidak terbuka coba ganti peramban lain.",
            "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
            "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
            "Kulit kenari sangat keras perlu dibuka dengan penjepit."
        )
    ),

    Exercise(
        id = "u228_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
        targetHanzi = "请 扫描 屏幕 上 的 二维码 完成 签到",
        targetPinyin = "Qǐng sǎomiáo píngmù shàng de èrwéimǎ wánchéng qiāndào",
        wordChips = listOf("上:shàng", "扫描:sǎomiáo", "完成:wánchéng", "请:Qǐng", "屏幕:píngmù", "签到:qiāndào", "的:de", "二维码:èrwéimǎ"),
        correctAnswer = "请,扫描,屏幕,上,的,二维码,完成,签到",
        illustrationRes = 0,
        audioToSpeak = "请扫描屏幕上的二维码完成签到"
    ),

    Exercise(
        id = "u228_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika halaman web tidak terbuka coba ganti peramban lain.",
        targetHanzi = "如果 网页 打不开 可以 换 一个 浏览器 试试",
        targetPinyin = "Rúguǒ wǎngyè dǎbùkāi kěyǐ huàn yígè liúlǎnqì shìshi",
        wordChips = listOf("如果:Rúguǒ", "换:huàn", "可以:kěyǐ", "一个:yígè", "网页:wǎngyè", "浏览器:liúlǎnqì", "打不开:dǎbùkāi", "试试:shìshi"),
        correctAnswer = "如果,网页,打不开,可以,换,一个,浏览器,试试",
        audioToSpeak = "如果网页打不开可以换一个浏览器试试"
    )
)

val bab228Stage3Part2Exercises = listOf(
    Exercise(
        id = "u228_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浏览器",
        targetPinyin = "liúlǎnqì",
        targetTranslation = "peramban web (browser)",
        correctAnswer = "peramban web (browser)",
        audioToSpeak = "浏览器",
        pictureOptions = listOf(
            PictureOption("u228_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u228_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u228_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u228_s3_p2_opt1_1", "peramban web (browser)", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u228_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排除",
        targetPinyin = "páichú",
        targetTranslation = "menyingkirkan",
        correctAnswer = "menyingkirkan",
        audioToSpeak = "排除",
        pictureOptions = listOf(
            PictureOption("u228_s3_p2_opt2_1", "menyingkirkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u228_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u228_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u228_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u228_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扫描",
        targetPinyin = "sǎomiáo",
        targetTranslation = "memindai (scan)",
        correctAnswer = "memindai (scan)",
        audioToSpeak = "扫描",
        pictureOptions = listOf(
            PictureOption("u228_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u228_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u228_s3_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u228_s3_p2_q3_pc1_opt3", "memindai (scan)", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u228_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s3_p2_m3_1", "扫描", "sǎomiáo", "memindai (scan)"),
            MatchPairItem("u228_s3_p2_m3_2", "浏览器", "liúlǎnqì", "peramban web (browser)"),
            MatchPairItem("u228_s3_p2_m3_3", "排除", "páichú", "menyingkirkan")
        )
    ),

    Exercise(
        id = "u228_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peramban web (browser)",
        sentenceWithBlank = "浏览器 (________)",
        targetHanzi = "浏览器",
        targetPinyin = "liúlǎnqì",
        correctAnswer = "liulanqi",
        keyboardKeys = listOf("l", "i", "u", "a", "n", "q", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "浏览器"
    ),

    Exercise(
        id = "u228_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyingkirkan",
        sentenceWithBlank = "排除 (________)",
        targetHanzi = "排除",
        targetPinyin = "páichú",
        correctAnswer = "paichu",
        keyboardKeys = listOf("p", "a", "i", "c", "h", "u", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "排除"
    ),

    Exercise(
        id = "u228_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工程师 很 快 就 排除 了 网络 连接 故障",
        targetPinyin = "Gōngchéngshī hěn kuài jiù páichú le wǎngluò liánjiē gùzhàng",
        targetTranslation = "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.",
        correctAnswer = "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.",
        audioToSpeak = "工程师很快就排除了网络连接故障",
        options = listOf(
            "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.",
            "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
            "Jika halaman web tidak terbuka coba ganti peramban lain.",
            "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan."
        )
    ),

    Exercise(
        id = "u228_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 下雨 的 可能性 还 不能 完全 排除",
        targetPinyin = "Míngtiān xiàyǔ de kěnéngxìng hái bùnéng wánquán páichú",
        targetTranslation = "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan.",
        correctAnswer = "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan.",
        illustrationRes = 0,
        audioToSpeak = "明天下雨的可能性还不能完全排除",
        options = listOf(
            "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan.",
            "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
            "Kulit kenari sangat keras perlu dibuka dengan penjepit.",
            "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin."
        )
    ),

    Exercise(
        id = "u228_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.",
        targetHanzi = "工程师 很 快 就 排除 了 网络 连接 故障",
        targetPinyin = "Gōngchéngshī hěn kuài jiù páichú le wǎngluò liánjiē gùzhàng",
        wordChips = listOf("很:hěn", "故障:gùzhàng", "了:le", "快:kuài", "工程师:Gōngchéngshī", "排除:páichú", "连接:liánjiē", "网络:wǎngluò", "就:jiù"),
        correctAnswer = "工程师,很,快,就,排除,了,网络,连接,故障",
        illustrationRes = 0,
        audioToSpeak = "工程师很快就排除了网络连接故障"
    ),

    Exercise(
        id = "u228_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan.",
        targetHanzi = "明天 下雨 的 可能性 还 不能 完全 排除",
        targetPinyin = "Míngtiān xiàyǔ de kěnéngxìng hái bùnéng wánquán páichú",
        wordChips = listOf("排除:páichú", "的:de", "完全:wánquán", "可能性:kěnéngxìng", "不能:bùnéng", "下雨:xiàyǔ", "明天:Míngtiān", "还:hái"),
        correctAnswer = "明天,下雨,的,可能性,还,不能,完全,排除",
        audioToSpeak = "明天下雨的可能性还不能完全排除"
    )
)
