package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage5Part1Exercises = listOf(
    Exercise(
        id = "u100_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了苹果等水果。",
        targetPinyin = "Wǒ mǎile píngguǒ děng shuǐguǒ.",
        targetTranslation = "Aku membeli apel dan buah-buahan lain.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("苹果:píngguǒ", "等:děng", "我:Wǒ", "买了:mǎile", "水果。:shuǐguǒ."),
        correctAnswer = "我,买了,苹果,等,水果。",
        audioToSpeak = "我买了苹果等水果。"
    ),
    Exercise(
        id = "u100_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请找另一个人。",
        targetPinyin = "Qǐng zhǎo lìng yígèrén.",
        targetTranslation = "Silakan cari orang yang lain.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("找:zhǎo", "请:Qǐng", "另:lìng", "一个人。:yígèrén."),
        correctAnswer = "请,找,另,一个人。",
        audioToSpeak = "请找另一个人。"
    ),
    Exercise(
        id = "u100_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了苹果等水果。",
        targetPinyin = "Wǒ mǎile píngguǒ děng shuǐguǒ.",
        targetTranslation = "Aku membeli apel dan buah-buahan lain.",
        sentenceWithBlank = "____ 买了 苹果 等 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "水果。:shuǐguǒ.", "苹果:píngguǒ", "等:děng"),
        correctAnswer = "我,水果。",
        audioToSpeak = "我买了苹果等水果。"
    ),
    Exercise(
        id = "u100_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请找另一个人。",
        targetPinyin = "Qǐng zhǎo lìng yígèrén.",
        targetTranslation = "Silakan cari orang yang lain.",
        sentenceWithBlank = "____ 找 另 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一个人。:yígèrén.", "找:zhǎo", "另:lìng"),
        correctAnswer = "请,一个人。",
        audioToSpeak = "请找另一个人。"
    ),
    Exercise(
        id = "u100_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其次",
        targetPinyin = "qícì",
        targetTranslation = "Kedua / berikutnya",
        correctAnswer = "Kedua / berikutnya",
        audioToSpeak = "其次",
        pictureOptions = listOf(
            PictureOption("u100_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u100_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u100_s5_p1_opt1_1", "Kedua / berikutnya", "", R.drawable.art_cal_today, true),
            PictureOption("u100_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u100_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "另",
        targetPinyin = "lìng",
        targetTranslation = "Yang lain / terpisah",
        correctAnswer = "Yang lain / terpisah",
        audioToSpeak = "另",
        pictureOptions = listOf(
            PictureOption("u100_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u100_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u100_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u100_s5_p1_opt2_1", "Yang lain / terpisah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u100_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等",
        targetPinyin = "děng",
        targetTranslation = "Dan lain-lain / menunggu",
        correctAnswer = "Dan lain-lain / menunggu",
        audioToSpeak = "等",
        pictureOptions = listOf(
            PictureOption("u100_s5_p1_q3_pc1_opt2", "Dan lain-lain / menunggu", "", R.drawable.art_digi_internet, true),
            PictureOption("u100_s5_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u100_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u100_s5_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u100_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s5_p1_m3_1", "其次", "qícì", "Kedua / berikutnya"),
            MatchPairItem("u100_s5_p1_m3_2", "另", "lìng", "Yang lain / terpisah"),
            MatchPairItem("u100_s5_p1_m3_3", "等", "děng", "Dan lain-lain / menunggu")
        )
    ),

    Exercise(
        id = "u100_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kedua / berikutnya",
        sentenceWithBlank = "其次 (________)",
        targetHanzi = "其次",
        targetPinyin = "qícì",
        correctAnswer = "qici",
        keyboardKeys = listOf("q", "i", "c", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "其次"
    ),

    Exercise(
        id = "u100_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Yang lain / terpisah",
        sentenceWithBlank = "另 (________)",
        targetHanzi = "另",
        targetPinyin = "lìng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "另"
    ),

    Exercise(
        id = "u100_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买了 苹果 等 水果。",
        targetPinyin = "Wǒ mǎile píngguǒ děng shuǐguǒ.",
        targetTranslation = "Aku membeli apel dan buah-buahan lain.",
        correctAnswer = "Aku membeli apel dan buah-buahan lain.",
        audioToSpeak = "我买了苹果等水果。",
        options = listOf(
            "Aku membeli apel dan buah-buahan lain.",
            "Buku ini sangat bagus, sepadan dengan harganya.",
            "Koper ini sangat berat.",
            "Jam tanganmu sangat akurat."
        )
    ),

    Exercise(
        id = "u100_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 找 另 一个人。",
        targetPinyin = "Qǐng zhǎo lìng yígèrén.",
        targetTranslation = "Silakan cari orang yang lain.",
        correctAnswer = "Silakan cari orang yang lain.",
        illustrationRes = 0,
        audioToSpeak = "请找另一个人。",
        options = listOf(
            "Silakan cari orang yang lain.",
            "Pertama harus aman, kedua harus cepat.",
            "Kita cari waktu lain untuk mengobrol ya.",
            "Kamu harus beristirahat dengan baik."
        )
    ),

    Exercise(
        id = "u100_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku membeli apel dan buah-buahan lain.",
        targetHanzi = "我 买了 苹果 等 水果。",
        targetPinyin = "Wǒ mǎile píngguǒ děng shuǐguǒ.",
        wordChips = listOf("苹果:píngguǒ", "等:děng", "我:Wǒ", "买了:mǎile", "水果。:shuǐguǒ."),
        correctAnswer = "我,买了,苹果,等,水果。",
        illustrationRes = 0,
        audioToSpeak = "我买了苹果等水果。"
    ),

    Exercise(
        id = "u100_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan cari orang yang lain.",
        targetHanzi = "请 找 另 一个人。",
        targetPinyin = "Qǐng zhǎo lìng yígèrén.",
        wordChips = listOf("找:zhǎo", "请:Qǐng", "另:lìng", "一个人。:yígèrén."),
        correctAnswer = "请,找,另,一个人。",
        audioToSpeak = "请找另一个人。"
    )
)

val bab100Stage5Part2Exercises = listOf(
    Exercise(
        id = "u100_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "另",
        targetPinyin = "lìng",
        targetTranslation = "Yang lain / terpisah",
        correctAnswer = "Yang lain / terpisah",
        audioToSpeak = "另",
        pictureOptions = listOf(
            PictureOption("u100_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u100_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u100_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u100_s5_p2_opt1_1", "Yang lain / terpisah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u100_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等",
        targetPinyin = "děng",
        targetTranslation = "Dan lain-lain / menunggu",
        correctAnswer = "Dan lain-lain / menunggu",
        audioToSpeak = "等",
        pictureOptions = listOf(
            PictureOption("u100_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u100_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u100_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u100_s5_p2_opt2_1", "Dan lain-lain / menunggu", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u100_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其次",
        targetPinyin = "qícì",
        targetTranslation = "Kedua / berikutnya",
        correctAnswer = "Kedua / berikutnya",
        audioToSpeak = "其次",
        pictureOptions = listOf(
            PictureOption("u100_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u100_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u100_s5_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u100_s5_p2_q3_pc1_opt4", "Kedua / berikutnya", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u100_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s5_p2_m3_1", "其次", "qícì", "Kedua / berikutnya"),
            MatchPairItem("u100_s5_p2_m3_2", "另", "lìng", "Yang lain / terpisah"),
            MatchPairItem("u100_s5_p2_m3_3", "等", "děng", "Dan lain-lain / menunggu")
        )
    ),

    Exercise(
        id = "u100_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Yang lain / terpisah",
        sentenceWithBlank = "另 (________)",
        targetHanzi = "另",
        targetPinyin = "lìng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "另"
    ),

    Exercise(
        id = "u100_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dan lain-lain / menunggu",
        sentenceWithBlank = "等 (________)",
        targetHanzi = "等",
        targetPinyin = "děng",
        correctAnswer = "deng",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "等"
    ),

    Exercise(
        id = "u100_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "第一 要 安全， 其次 要 快。",
        targetPinyin = "Dìyī yào ānquán, qícì yào kuài.",
        targetTranslation = "Pertama harus aman, kedua harus cepat.",
        correctAnswer = "Pertama harus aman, kedua harus cepat.",
        audioToSpeak = "第一要安全，其次要快。",
        options = listOf(
            "Pertama harus aman, kedua harus cepat.",
            "Koper ini sangat berat.",
            "Jam tanganmu sangat akurat.",
            "Di sini kekurangan air, semua harus berhemat."
        )
    ),

    Exercise(
        id = "u100_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 另 找 时间 聊天 吧。",
        targetPinyin = "Wǒmen lìng zhǎo shíjiān liáotiān ba.",
        targetTranslation = "Kita cari waktu lain untuk mengobrol ya.",
        correctAnswer = "Kita cari waktu lain untuk mengobrol ya.",
        illustrationRes = 0,
        audioToSpeak = "我们另找时间聊天吧。",
        options = listOf(
            "Kita cari waktu lain untuk mengobrol ya.",
            "Pertama harus aman, kedua harus cepat.",
            "Kamu harus beristirahat dengan baik.",
            "Sebelum makan harus mencuci tangan."
        )
    ),

    Exercise(
        id = "u100_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertama harus aman, kedua harus cepat.",
        targetHanzi = "第一 要 安全， 其次 要 快。",
        targetPinyin = "Dìyī yào ānquán, qícì yào kuài.",
        wordChips = listOf("其次:qícì", "安全，:ānquán,", "要:yào", "快。:kuài.", "要:yào", "第一:Dìyī"),
        correctAnswer = "第一,要,安全，,其次,要,快。",
        illustrationRes = 0,
        audioToSpeak = "第一要安全，其次要快。"
    ),

    Exercise(
        id = "u100_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita cari waktu lain untuk mengobrol ya.",
        targetHanzi = "我们 另 找 时间 聊天 吧。",
        targetPinyin = "Wǒmen lìng zhǎo shíjiān liáotiān ba.",
        wordChips = listOf("另:lìng", "吧。:ba.", "我们:Wǒmen", "聊天:liáotiān", "找:zhǎo", "时间:shíjiān"),
        correctAnswer = "我们,另,找,时间,聊天,吧。",
        audioToSpeak = "我们另找时间聊天吧。"
    )
)
