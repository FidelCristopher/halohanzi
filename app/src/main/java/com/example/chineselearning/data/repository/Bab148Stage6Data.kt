package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage6Part1Exercises = listOf(
    Exercise(
        id = "u148_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这车装了两吨。",
        targetPinyin = "Zhèchē zhuāng le liǎng dūn.",
        targetTranslation = "Truk ini memuat dua ton.",
        dialogueSpeakerText = "吹来一阵凉风。",
        dialogueSpeakerPinyin = "Chuī lái yí zhèn liángfēng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这车:Zhèchē", "两:liǎng", "吨。:dūn.", "装:zhuāng", "了:le"),
        correctAnswer = "这车,装,了,两,吨。",
        audioToSpeak = "这车装了两吨。"
    ),
    Exercise(
        id = "u148_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吹来一阵凉风。",
        targetPinyin = "Chuī lái yí zhèn liángfēng.",
        targetTranslation = "Berembus sejenak angin sejuk.",
        dialogueSpeakerText = "这车装了两吨。",
        dialogueSpeakerPinyin = "Zhèchē zhuāng le liǎng dūn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吹:Chuī", "凉风。:liángfēng.", "阵:zhèn", "一:yí", "来:lái"),
        correctAnswer = "吹,来,一,阵,凉风。",
        audioToSpeak = "吹来一阵凉风。"
    ),
    Exercise(
        id = "u148_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这车装了两吨。",
        targetPinyin = "Zhèchē zhuāng le liǎng dūn.",
        targetTranslation = "Truk ini memuat dua ton.",
        sentenceWithBlank = "____ 装 了 两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这车:Zhèchē", "吨。:dūn.", "两:liǎng", "装:zhuāng"),
        correctAnswer = "这车,吨。",
        audioToSpeak = "这车装了两吨。"
    ),
    Exercise(
        id = "u148_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吹来一阵凉风。",
        targetPinyin = "Chuī lái yí zhèn liángfēng.",
        targetTranslation = "Berembus sejenak angin sejuk.",
        sentenceWithBlank = "____ 来 一 阵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吹:Chuī", "凉风。:liángfēng.", "阵:zhèn", "一:yí"),
        correctAnswer = "吹,凉风。",
        audioToSpeak = "吹来一阵凉风。"
    ),
    Exercise(
        id = "u148_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吨",
        targetPinyin = "dūn",
        targetTranslation = "Ton",
        correctAnswer = "Ton",
        audioToSpeak = "吨",
        pictureOptions = listOf(
            PictureOption("u148_s6_p1_opt1_1", "Ton", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u148_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u148_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u148_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阵",
        targetPinyin = "zhèn",
        targetTranslation = "Satuan embusan / periode",
        correctAnswer = "Satuan embusan / periode",
        audioToSpeak = "阵",
        pictureOptions = listOf(
            PictureOption("u148_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u148_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s6_p1_opt2_1", "Satuan embusan / periode", "", R.drawable.art_calendar_clock, true),
            PictureOption("u148_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u148_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小型",
        targetPinyin = "xiǎoxíng",
        targetTranslation = "Skala kecil / kompak",
        correctAnswer = "Skala kecil / kompak",
        audioToSpeak = "小型",
        pictureOptions = listOf(
            PictureOption("u148_s6_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u148_s6_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u148_s6_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u148_s6_p1_q3_pc1_opt1", "Skala kecil / kompak", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u148_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s6_p1_m3_1", "吨", "dūn", "Ton"),
            MatchPairItem("u148_s6_p1_m3_2", "阵", "zhèn", "Satuan embusan / periode"),
            MatchPairItem("u148_s6_p1_m3_3", "小型", "xiǎoxíng", "Skala kecil / kompak")
        )
    ),

    Exercise(
        id = "u148_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ton",
        sentenceWithBlank = "吨 (________)",
        targetHanzi = "吨",
        targetPinyin = "dūn",
        correctAnswer = "dun",
        keyboardKeys = listOf("d", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "吨"
    ),

    Exercise(
        id = "u148_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan embusan / periode",
        sentenceWithBlank = "阵 (________)",
        targetHanzi = "阵",
        targetPinyin = "zhèn",
        correctAnswer = "zhen",
        keyboardKeys = listOf("z", "h", "e", "n", "a", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "阵"
    ),

    Exercise(
        id = "u148_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这车 装 了 两 吨。",
        targetPinyin = "Zhèchē zhuāng le liǎng dūn.",
        targetTranslation = "Truk ini memuat dua ton.",
        correctAnswer = "Truk ini memuat dua ton.",
        audioToSpeak = "这车装了两吨。",
        options = listOf(
            "Truk ini memuat dua ton.",
            "Tolong balik ke halaman sepuluh.",
            "Ini adalah budaya khas daerah setempat.",
            "Dia sedang berlatih kaligrafi kuas."
        )
    ),

    Exercise(
        id = "u148_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吹 来 一 阵 凉风。",
        targetPinyin = "Chuī lái yí zhèn liángfēng.",
        targetTranslation = "Berembus sejenak angin sejuk.",
        correctAnswer = "Berembus sejenak angin sejuk.",
        illustrationRes = 0,
        audioToSpeak = "吹来一阵凉风。",
        options = listOf(
            "Berembus sejenak angin sejuk.",
            "Truk ini memuat dua ton.",
            "Perusahaan kami mengadakan rapat skala kecil.",
            "Tadi turun hujan deras sebentar."
        )
    ),

    Exercise(
        id = "u148_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Truk ini memuat dua ton.",
        targetHanzi = "这车 装 了 两 吨。",
        targetPinyin = "Zhèchē zhuāng le liǎng dūn.",
        wordChips = listOf("这车:Zhèchē", "两:liǎng", "吨。:dūn.", "装:zhuāng", "了:le"),
        correctAnswer = "这车,装,了,两,吨。",
        illustrationRes = 0,
        audioToSpeak = "这车装了两吨。"
    ),

    Exercise(
        id = "u148_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berembus sejenak angin sejuk.",
        targetHanzi = "吹 来 一 阵 凉风。",
        targetPinyin = "Chuī lái yí zhèn liángfēng.",
        wordChips = listOf("吹:Chuī", "凉风。:liángfēng.", "阵:zhèn", "一:yí", "来:lái"),
        correctAnswer = "吹,来,一,阵,凉风。",
        audioToSpeak = "吹来一阵凉风。"
    )
)

val bab148Stage6Part2Exercises = listOf(
    Exercise(
        id = "u148_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阵",
        targetPinyin = "zhèn",
        targetTranslation = "Satuan embusan / periode",
        correctAnswer = "Satuan embusan / periode",
        audioToSpeak = "阵",
        pictureOptions = listOf(
            PictureOption("u148_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u148_s6_p2_opt1_1", "Satuan embusan / periode", "", R.drawable.art_calendar_clock, true),
            PictureOption("u148_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u148_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u148_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小型",
        targetPinyin = "xiǎoxíng",
        targetTranslation = "Skala kecil / kompak",
        correctAnswer = "Skala kecil / kompak",
        audioToSpeak = "小型",
        pictureOptions = listOf(
            PictureOption("u148_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u148_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u148_s6_p2_opt2_1", "Skala kecil / kompak", "", R.drawable.art_two_friends, true),
            PictureOption("u148_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u148_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吨",
        targetPinyin = "dūn",
        targetTranslation = "Ton",
        correctAnswer = "Ton",
        audioToSpeak = "吨",
        pictureOptions = listOf(
            PictureOption("u148_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s6_p2_q3_pc1_opt2", "Ton", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u148_s6_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u148_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s6_p2_m3_1", "吨", "dūn", "Ton"),
            MatchPairItem("u148_s6_p2_m3_2", "阵", "zhèn", "Satuan embusan / periode"),
            MatchPairItem("u148_s6_p2_m3_3", "小型", "xiǎoxíng", "Skala kecil / kompak")
        )
    ),

    Exercise(
        id = "u148_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan embusan / periode",
        sentenceWithBlank = "阵 (________)",
        targetHanzi = "阵",
        targetPinyin = "zhèn",
        correctAnswer = "zhen",
        keyboardKeys = listOf("z", "h", "e", "n", "a", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "阵"
    ),

    Exercise(
        id = "u148_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Skala kecil / kompak",
        sentenceWithBlank = "小型 (________)",
        targetHanzi = "小型",
        targetPinyin = "xiǎoxíng",
        correctAnswer = "xiaoxing",
        keyboardKeys = listOf("x", "i", "a", "o", "n", "g", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "小型"
    ),

    Exercise(
        id = "u148_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 公司 举办 了 小型 会议。",
        targetPinyin = "Wǒmen gōngsī jǔbàn le xiǎoxíng huìyì.",
        targetTranslation = "Perusahaan kami mengadakan rapat skala kecil.",
        correctAnswer = "Perusahaan kami mengadakan rapat skala kecil.",
        audioToSpeak = "我们公司举办了小型会议。",
        options = listOf(
            "Perusahaan kami mengadakan rapat skala kecil.",
            "Ini adalah budaya khas daerah setempat.",
            "Dia sedang berlatih kaligrafi kuas.",
            "Saya membeli seikat bunga."
        )
    ),

    Exercise(
        id = "u148_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "刚才 下 了 一 阵 大雨。",
        targetPinyin = "Gāngcái xià le yí zhèn dàyǔ.",
        targetTranslation = "Tadi turun hujan deras sebentar.",
        correctAnswer = "Tadi turun hujan deras sebentar.",
        illustrationRes = 0,
        audioToSpeak = "刚才下了一阵大雨。",
        options = listOf(
            "Tadi turun hujan deras sebentar.",
            "Berembus sejenak angin sejuk.",
            "Perusahaan kami mengadakan rapat skala kecil.",
            "Di sini akan dibangun jembatan baru."
        )
    ),

    Exercise(
        id = "u148_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan kami mengadakan rapat skala kecil.",
        targetHanzi = "我们 公司 举办 了 小型 会议。",
        targetPinyin = "Wǒmen gōngsī jǔbàn le xiǎoxíng huìyì.",
        wordChips = listOf("举办:jǔbàn", "会议。:huìyì.", "我们:Wǒmen", "了:le", "小型:xiǎoxíng", "公司:gōngsī"),
        correctAnswer = "我们,公司,举办,了,小型,会议。",
        illustrationRes = 0,
        audioToSpeak = "我们公司举办了小型会议。"
    ),

    Exercise(
        id = "u148_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tadi turun hujan deras sebentar.",
        targetHanzi = "刚才 下 了 一 阵 大雨。",
        targetPinyin = "Gāngcái xià le yí zhèn dàyǔ.",
        wordChips = listOf("下:xià", "了:le", "刚才:Gāngcái", "一:yí", "阵:zhèn", "大雨。:dàyǔ."),
        correctAnswer = "刚才,下,了,一,阵,大雨。",
        audioToSpeak = "刚才下了一阵大雨。"
    )
)
