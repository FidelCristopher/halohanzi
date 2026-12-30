package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab211Stage2Part1Exercises = listOf(
    Exercise(
        id = "u211_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "炒青菜时加一点酱油味道更香",
        targetPinyin = "Chǎoqīngcài shí jiā yìdiǎn jiàngyóu wèidào gèng xiāng",
        targetTranslation = "Saat menumis sayur tambah sedikit kecap asin rasanya lebih harum.",
        dialogueSpeakerText = "这种草药有一股独特的清香气味",
        dialogueSpeakerPinyin = "Zhèzhǒng cǎoyào yǒu yì gǔ dútè de qīngxiāng qìwèi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("酱油:jiàngyóu", "味道:wèidào", "一点:yìdiǎn", "炒青菜:Chǎoqīngcài", "时:shí", "香:xiāng", "加:jiā", "更:gèng"),
        correctAnswer = "炒青菜,时,加,一点,酱油,味道,更,香",
        audioToSpeak = "炒青菜时加一点酱油味道更香"
    ),
    Exercise(
        id = "u211_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种草药有一股独特的清香气味",
        targetPinyin = "Zhèzhǒng cǎoyào yǒu yì gǔ dútè de qīngxiāng qìwèi",
        targetTranslation = "Herbal ini memiliki aroma segar yang khas.",
        dialogueSpeakerText = "炒青菜时加一点酱油味道更香",
        dialogueSpeakerPinyin = "Chǎoqīngcài shí jiā yìdiǎn jiàngyóu wèidào gèng xiāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("独特:dútè", "有:yǒu", "这种:Zhèzhǒng", "气味:qìwèi", "草药:cǎoyào", "清香:qīngxiāng", "股:gǔ", "一:yì", "的:de"),
        correctAnswer = "这种,草药,有,一,股,独特,的,清香,气味",
        audioToSpeak = "这种草药有一股独特的清香气味"
    ),
    Exercise(
        id = "u211_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "炒青菜时加一点酱油味道更香",
        targetPinyin = "Chǎoqīngcài shí jiā yìdiǎn jiàngyóu wèidào gèng xiāng",
        targetTranslation = "Saat menumis sayur tambah sedikit kecap asin rasanya lebih harum.",
        sentenceWithBlank = "____ 时 加 一点 酱油 味道 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("炒青菜:Chǎoqīngcài", "香:xiāng", "酱油:jiàngyóu", "味道:wèidào"),
        correctAnswer = "炒青菜,香",
        audioToSpeak = "炒青菜时加一点酱油味道更香"
    ),
    Exercise(
        id = "u211_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种草药有一股独特的清香气味",
        targetPinyin = "Zhèzhǒng cǎoyào yǒu yì gǔ dútè de qīngxiāng qìwèi",
        targetTranslation = "Herbal ini memiliki aroma segar yang khas.",
        sentenceWithBlank = "____ 草药 有 一 股 独特 的 清香 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这种:Zhèzhǒng", "气味:qìwèi", "独特:dútè", "有:yǒu"),
        correctAnswer = "这种,气味",
        audioToSpeak = "这种草药有一股独特的清香气味"
    ),
    Exercise(
        id = "u211_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酱油",
        targetPinyin = "jiàngyóu",
        targetTranslation = "kecap asin",
        correctAnswer = "kecap asin",
        audioToSpeak = "酱油",
        pictureOptions = listOf(
            PictureOption("u211_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u211_s2_p1_opt1_1", "kecap asin", "", R.drawable.art_food_restaurant, true),
            PictureOption("u211_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u211_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u211_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气味",
        targetPinyin = "qìwèi",
        targetTranslation = "aroma / bau",
        correctAnswer = "aroma / bau",
        audioToSpeak = "气味",
        pictureOptions = listOf(
            PictureOption("u211_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u211_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u211_s2_p1_opt2_1", "aroma / bau", "", R.drawable.art_body_nose, true),
            PictureOption("u211_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u211_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通风",
        targetPinyin = "tōngfēng",
        targetTranslation = "ventilasi / sirkulasi udara",
        correctAnswer = "ventilasi / sirkulasi udara",
        audioToSpeak = "通风",
        pictureOptions = listOf(
            PictureOption("u211_s2_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u211_s2_p1_q3_pc1_opt4", "ventilasi / sirkulasi udara", "", R.drawable.art_fam_room, true),
            PictureOption("u211_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u211_s2_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u211_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s2_p1_m3_1", "酱油", "jiàngyóu", "kecap asin"),
            MatchPairItem("u211_s2_p1_m3_2", "气味", "qìwèi", "aroma / bau"),
            MatchPairItem("u211_s2_p1_m3_3", "通风", "tōngfēng", "ventilasi / sirkulasi udara")
        )
    ),

    Exercise(
        id = "u211_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecap asin",
        sentenceWithBlank = "酱油 (________)",
        targetHanzi = "酱油",
        targetPinyin = "jiàngyóu",
        correctAnswer = "jiangyou",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "y", "o", "u", "e", "h", "s", "t"),
        audioToSpeak = "酱油"
    ),

    Exercise(
        id = "u211_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aroma / bau",
        sentenceWithBlank = "气味 (________)",
        targetHanzi = "气味",
        targetPinyin = "qìwèi",
        correctAnswer = "qiwei",
        keyboardKeys = listOf("q", "i", "w", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "气味"
    ),

    Exercise(
        id = "u211_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "炒青菜 时 加 一点 酱油 味道 更 香",
        targetPinyin = "Chǎoqīngcài shí jiā yìdiǎn jiàngyóu wèidào gèng xiāng",
        targetTranslation = "Saat menumis sayur tambah sedikit kecap asin rasanya lebih harum.",
        correctAnswer = "Saat menumis sayur tambah sedikit kecap asin rasanya lebih harum.",
        audioToSpeak = "炒青菜时加一点酱油味道更香",
        options = listOf(
            "Saat menumis sayur tambah sedikit kecap asin rasanya lebih harum.",
            "Setiap pagi buka jendela untuk sirkulasi udara kamar.",
            "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
            "Adik memiliki minat sangat kuat terhadap astronomi."
        )
    ),

    Exercise(
        id = "u211_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这种 草药 有 一 股 独特 的 清香 气味",
        targetPinyin = "Zhèzhǒng cǎoyào yǒu yì gǔ dútè de qīngxiāng qìwèi",
        targetTranslation = "Herbal ini memiliki aroma segar yang khas.",
        correctAnswer = "Herbal ini memiliki aroma segar yang khas.",
        illustrationRes = 0,
        audioToSpeak = "这种草药有一股独特的清香气味",
        options = listOf(
            "Herbal ini memiliki aroma segar yang khas.",
            "Di kebun bermekaran tulip berwarna cerah.",
            "Kedua foto ini membentuk kontras yang sangat jelas.",
            "Suasana hari raya di jalan tua sangat kental."
        )
    ),

    Exercise(
        id = "u211_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menumis sayur tambah sedikit kecap asin rasanya lebih harum.",
        targetHanzi = "炒青菜 时 加 一点 酱油 味道 更 香",
        targetPinyin = "Chǎoqīngcài shí jiā yìdiǎn jiàngyóu wèidào gèng xiāng",
        wordChips = listOf("酱油:jiàngyóu", "味道:wèidào", "一点:yìdiǎn", "炒青菜:Chǎoqīngcài", "时:shí", "香:xiāng", "加:jiā", "更:gèng"),
        correctAnswer = "炒青菜,时,加,一点,酱油,味道,更,香",
        illustrationRes = 0,
        audioToSpeak = "炒青菜时加一点酱油味道更香"
    ),

    Exercise(
        id = "u211_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Herbal ini memiliki aroma segar yang khas.",
        targetHanzi = "这种 草药 有 一 股 独特 的 清香 气味",
        targetPinyin = "Zhèzhǒng cǎoyào yǒu yì gǔ dútè de qīngxiāng qìwèi",
        wordChips = listOf("独特:dútè", "有:yǒu", "这种:Zhèzhǒng", "气味:qìwèi", "草药:cǎoyào", "清香:qīngxiāng", "股:gǔ", "一:yì", "的:de"),
        correctAnswer = "这种,草药,有,一,股,独特,的,清香,气味",
        audioToSpeak = "这种草药有一股独特的清香气味"
    )
)

val bab211Stage2Part2Exercises = listOf(
    Exercise(
        id = "u211_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气味",
        targetPinyin = "qìwèi",
        targetTranslation = "aroma / bau",
        correctAnswer = "aroma / bau",
        audioToSpeak = "气味",
        pictureOptions = listOf(
            PictureOption("u211_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u211_s2_p2_opt1_1", "aroma / bau", "", R.drawable.art_body_nose, true),
            PictureOption("u211_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u211_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u211_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通风",
        targetPinyin = "tōngfēng",
        targetTranslation = "ventilasi / sirkulasi udara",
        correctAnswer = "ventilasi / sirkulasi udara",
        audioToSpeak = "通风",
        pictureOptions = listOf(
            PictureOption("u211_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u211_s2_p2_opt2_1", "ventilasi / sirkulasi udara", "", R.drawable.art_fam_room, true),
            PictureOption("u211_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u211_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u211_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酱油",
        targetPinyin = "jiàngyóu",
        targetTranslation = "kecap asin",
        correctAnswer = "kecap asin",
        audioToSpeak = "酱油",
        pictureOptions = listOf(
            PictureOption("u211_s2_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u211_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u211_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u211_s2_p2_q3_pc1_opt2", "kecap asin", "", R.drawable.art_food_restaurant, true)
        )
    ),
    Exercise(
        id = "u211_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s2_p2_m3_1", "酱油", "jiàngyóu", "kecap asin"),
            MatchPairItem("u211_s2_p2_m3_2", "气味", "qìwèi", "aroma / bau"),
            MatchPairItem("u211_s2_p2_m3_3", "通风", "tōngfēng", "ventilasi / sirkulasi udara")
        )
    ),

    Exercise(
        id = "u211_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aroma / bau",
        sentenceWithBlank = "气味 (________)",
        targetHanzi = "气味",
        targetPinyin = "qìwèi",
        correctAnswer = "qiwei",
        keyboardKeys = listOf("q", "i", "w", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "气味"
    ),

    Exercise(
        id = "u211_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ventilasi / sirkulasi udara",
        sentenceWithBlank = "通风 (________)",
        targetHanzi = "通风",
        targetPinyin = "tōngfēng",
        correctAnswer = "tongfeng",
        keyboardKeys = listOf("t", "o", "n", "g", "f", "e", "a", "i", "u", "h", "s", "l"),
        audioToSpeak = "通风"
    ),

    Exercise(
        id = "u211_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 早上 打开 窗户 给 房间 通风 换气",
        targetPinyin = "Měitiān zǎoshang dǎkāi chuānghu gěi fángjiān tōngfēng huànqì",
        targetTranslation = "Setiap pagi buka jendela untuk sirkulasi udara kamar.",
        correctAnswer = "Setiap pagi buka jendela untuk sirkulasi udara kamar.",
        audioToSpeak = "每天早上打开窗户给房间通风换气",
        options = listOf(
            "Setiap pagi buka jendela untuk sirkulasi udara kamar.",
            "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
            "Adik memiliki minat sangat kuat terhadap astronomi.",
            "Di kebun bermekaran tulip berwarna cerah."
        )
    ),

    Exercise(
        id = "u211_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "冰箱 里 放 点 柠檬 可以 去除 异味 气味",
        targetPinyin = "Bīngxiāng lǐ fàng diǎn níngméng kěyǐ qùchú yìwèi qìwèi",
        targetTranslation = "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
        correctAnswer = "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
        illustrationRes = 0,
        audioToSpeak = "冰箱里放点柠檬可以去除异味气味",
        options = listOf(
            "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
            "Kedua foto ini membentuk kontras yang sangat jelas.",
            "Suasana hari raya di jalan tua sangat kental.",
            "Pekan olahraga seru ini membuat semua tertawa terus."
        )
    ),

    Exercise(
        id = "u211_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi buka jendela untuk sirkulasi udara kamar.",
        targetHanzi = "每天 早上 打开 窗户 给 房间 通风 换气",
        targetPinyin = "Měitiān zǎoshang dǎkāi chuānghu gěi fángjiān tōngfēng huànqì",
        wordChips = listOf("打开:dǎkāi", "通风:tōngfēng", "给:gěi", "每天:Měitiān", "换气:huànqì", "早上:zǎoshang", "房间:fángjiān", "窗户:chuānghu"),
        correctAnswer = "每天,早上,打开,窗户,给,房间,通风,换气",
        illustrationRes = 0,
        audioToSpeak = "每天早上打开窗户给房间通风换气"
    ),

    Exercise(
        id = "u211_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
        targetHanzi = "冰箱 里 放 点 柠檬 可以 去除 异味 气味",
        targetPinyin = "Bīngxiāng lǐ fàng diǎn níngméng kěyǐ qùchú yìwèi qìwèi",
        wordChips = listOf("冰箱:Bīngxiāng", "气味:qìwèi", "可以:kěyǐ", "去除:qùchú", "柠檬:níngméng", "里:lǐ", "点:diǎn", "放:fàng", "异味:yìwèi"),
        correctAnswer = "冰箱,里,放,点,柠檬,可以,去除,异味,气味",
        audioToSpeak = "冰箱里放点柠檬可以去除异味气味"
    )
)
