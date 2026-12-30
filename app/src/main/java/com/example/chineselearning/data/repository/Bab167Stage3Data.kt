package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage3Part1Exercises = listOf(
    Exercise(
        id = "u167_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "列车马上就开。",
        targetPinyin = "Lièchē mǎshàng jiù kāi.",
        targetTranslation = "Kereta api akan segera berangkat.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("马上:mǎshàng", "就:jiù", "列车:Lièchē", "开。:kāi."),
        correctAnswer = "列车,马上,就,开。",
        audioToSpeak = "列车马上就开。"
    ),
    Exercise(
        id = "u167_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里修了铁路。",
        targetPinyin = "Zhèlǐ xiū le tiělù.",
        targetTranslation = "Di sini telah dibangun rel kereta api.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("铁路。:tiělù.", "了:le", "这里:Zhèlǐ", "修:xiū"),
        correctAnswer = "这里,修,了,铁路。",
        audioToSpeak = "这里修了铁路。"
    ),
    Exercise(
        id = "u167_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "列车马上就开。",
        targetPinyin = "Lièchē mǎshàng jiù kāi.",
        targetTranslation = "Kereta api akan segera berangkat.",
        sentenceWithBlank = "____ 马上 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("列车:Lièchē", "开。:kāi.", "马上:mǎshàng", "就:jiù"),
        correctAnswer = "列车,开。",
        audioToSpeak = "列车马上就开。"
    ),
    Exercise(
        id = "u167_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里修了铁路。",
        targetPinyin = "Zhèlǐ xiū le tiělù.",
        targetTranslation = "Di sini telah dibangun rel kereta api.",
        sentenceWithBlank = "____ 修 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "铁路。:tiělù.", "了:le", "修:xiū"),
        correctAnswer = "这里,铁路。",
        audioToSpeak = "这里修了铁路。"
    ),
    Exercise(
        id = "u167_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "列车",
        targetPinyin = "lièchē",
        targetTranslation = "Kereta api",
        correctAnswer = "Kereta api",
        audioToSpeak = "列车",
        pictureOptions = listOf(
            PictureOption("u167_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u167_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u167_s3_p1_opt1_1", "Kereta api", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u167_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铁路",
        targetPinyin = "tiělù",
        targetTranslation = "Rel kereta api",
        correctAnswer = "Rel kereta api",
        audioToSpeak = "铁路",
        pictureOptions = listOf(
            PictureOption("u167_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u167_s3_p1_opt2_1", "Rel kereta api", "", R.drawable.art_trans_train, true),
            PictureOption("u167_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u167_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u167_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行驶",
        targetPinyin = "xíngshǐ",
        targetTranslation = "Melaju / berkendara",
        correctAnswer = "Melaju / berkendara",
        audioToSpeak = "行驶",
        pictureOptions = listOf(
            PictureOption("u167_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u167_s3_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u167_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u167_s3_p1_q3_pc1_opt1", "Melaju / berkendara", "", R.drawable.art_trans_go, true)
        )
    ),
    Exercise(
        id = "u167_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s3_p1_m3_1", "列车", "lièchē", "Kereta api"),
            MatchPairItem("u167_s3_p1_m3_2", "铁路", "tiělù", "Rel kereta api"),
            MatchPairItem("u167_s3_p1_m3_3", "行驶", "xíngshǐ", "Melaju / berkendara")
        )
    ),

    Exercise(
        id = "u167_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kereta api",
        sentenceWithBlank = "列车 (________)",
        targetHanzi = "列车",
        targetPinyin = "lièchē",
        correctAnswer = "lieche",
        keyboardKeys = listOf("l", "i", "e", "c", "h", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "列车"
    ),

    Exercise(
        id = "u167_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rel kereta api",
        sentenceWithBlank = "铁路 (________)",
        targetHanzi = "铁路",
        targetPinyin = "tiělù",
        correctAnswer = "tielu",
        keyboardKeys = listOf("t", "i", "e", "l", "u", "a", "o", "n", "g", "h", "s", "m"),
        audioToSpeak = "铁路"
    ),

    Exercise(
        id = "u167_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "列车 马上 就 开。",
        targetPinyin = "Lièchē mǎshàng jiù kāi.",
        targetTranslation = "Kereta api akan segera berangkat.",
        correctAnswer = "Kereta api akan segera berangkat.",
        audioToSpeak = "列车马上就开。",
        options = listOf(
            "Kereta api akan segera berangkat.",
            "Ayah sangat berhati-hati saat mengemudi.",
            "Di sini telah dibangun rel kereta api.",
            "Mobil melaju perlahan di jalan raya."
        )
    ),

    Exercise(
        id = "u167_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 修 了 铁路。",
        targetPinyin = "Zhèlǐ xiū le tiělù.",
        targetTranslation = "Di sini telah dibangun rel kereta api.",
        correctAnswer = "Di sini telah dibangun rel kereta api.",
        illustrationRes = 0,
        audioToSpeak = "这里修了铁路。",
        options = listOf(
            "Di sini telah dibangun rel kereta api.",
            "Kakak laki-laki adalah seorang pilot.",
            "Pesawat sudah mulai terbang.",
            "Penerbangan kali ini membutuhkan tiga jam."
        )
    ),

    Exercise(
        id = "u167_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta api akan segera berangkat.",
        targetHanzi = "列车 马上 就 开。",
        targetPinyin = "Lièchē mǎshàng jiù kāi.",
        wordChips = listOf("马上:mǎshàng", "就:jiù", "列车:Lièchē", "开。:kāi."),
        correctAnswer = "列车,马上,就,开。",
        illustrationRes = 0,
        audioToSpeak = "列车马上就开。"
    ),

    Exercise(
        id = "u167_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini telah dibangun rel kereta api.",
        targetHanzi = "这里 修 了 铁路。",
        targetPinyin = "Zhèlǐ xiū le tiělù.",
        wordChips = listOf("铁路。:tiělù.", "了:le", "这里:Zhèlǐ", "修:xiū"),
        correctAnswer = "这里,修,了,铁路。",
        audioToSpeak = "这里修了铁路。"
    )
)

val bab167Stage3Part2Exercises = listOf(
    Exercise(
        id = "u167_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铁路",
        targetPinyin = "tiělù",
        targetTranslation = "Rel kereta api",
        correctAnswer = "Rel kereta api",
        audioToSpeak = "铁路",
        pictureOptions = listOf(
            PictureOption("u167_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u167_s3_p2_opt1_1", "Rel kereta api", "", R.drawable.art_trans_train, true),
            PictureOption("u167_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u167_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u167_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行驶",
        targetPinyin = "xíngshǐ",
        targetTranslation = "Melaju / berkendara",
        correctAnswer = "Melaju / berkendara",
        audioToSpeak = "行驶",
        pictureOptions = listOf(
            PictureOption("u167_s3_p2_opt2_1", "Melaju / berkendara", "", R.drawable.art_trans_go, true),
            PictureOption("u167_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u167_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u167_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u167_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "列车",
        targetPinyin = "lièchē",
        targetTranslation = "Kereta api",
        correctAnswer = "Kereta api",
        audioToSpeak = "列车",
        pictureOptions = listOf(
            PictureOption("u167_s3_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u167_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u167_s3_p2_q3_pc1_opt3", "Kereta api", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s3_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u167_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s3_p2_m3_1", "列车", "lièchē", "Kereta api"),
            MatchPairItem("u167_s3_p2_m3_2", "铁路", "tiělù", "Rel kereta api"),
            MatchPairItem("u167_s3_p2_m3_3", "行驶", "xíngshǐ", "Melaju / berkendara")
        )
    ),

    Exercise(
        id = "u167_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rel kereta api",
        sentenceWithBlank = "铁路 (________)",
        targetHanzi = "铁路",
        targetPinyin = "tiělù",
        correctAnswer = "tielu",
        keyboardKeys = listOf("t", "i", "e", "l", "u", "a", "o", "n", "g", "h", "s", "m"),
        audioToSpeak = "铁路"
    ),

    Exercise(
        id = "u167_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melaju / berkendara",
        sentenceWithBlank = "行驶 (________)",
        targetHanzi = "行驶",
        targetPinyin = "xíngshǐ",
        correctAnswer = "xingshi",
        keyboardKeys = listOf("x", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "行驶"
    ),

    Exercise(
        id = "u167_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汽车 在 大路 上 慢慢 行驶。",
        targetPinyin = "Qìchē zài dàlù shàng mànmàn xíngshǐ.",
        targetTranslation = "Mobil melaju perlahan di jalan raya.",
        correctAnswer = "Mobil melaju perlahan di jalan raya.",
        audioToSpeak = "汽车在大路上慢慢行驶。",
        options = listOf(
            "Mobil melaju perlahan di jalan raya.",
            "Kereta api akan segera berangkat.",
            "Di sini telah dibangun rel kereta api.",
            "Kereta api ini melaju sangat cepat."
        )
    ),

    Exercise(
        id = "u167_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这趟 列车 开 得 非常 快。",
        targetPinyin = "Zhètàng lièchē kāi de fēicháng kuài.",
        targetTranslation = "Kereta api ini melaju sangat cepat.",
        correctAnswer = "Kereta api ini melaju sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "这趟列车开得非常快。",
        options = listOf(
            "Kereta api ini melaju sangat cepat.",
            "Pesawat sudah mulai terbang.",
            "Penerbangan kali ini membutuhkan tiga jam.",
            "Dia sejak kecil sudah ingin menjadi pilot."
        )
    ),

    Exercise(
        id = "u167_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mobil melaju perlahan di jalan raya.",
        targetHanzi = "汽车 在 大路 上 慢慢 行驶。",
        targetPinyin = "Qìchē zài dàlù shàng mànmàn xíngshǐ.",
        wordChips = listOf("行驶。:xíngshǐ.", "大路:dàlù", "慢慢:mànmàn", "汽车:Qìchē", "上:shàng", "在:zài"),
        correctAnswer = "汽车,在,大路,上,慢慢,行驶。",
        illustrationRes = 0,
        audioToSpeak = "汽车在大路上慢慢行驶。"
    ),

    Exercise(
        id = "u167_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta api ini melaju sangat cepat.",
        targetHanzi = "这趟 列车 开 得 非常 快。",
        targetPinyin = "Zhètàng lièchē kāi de fēicháng kuài.",
        wordChips = listOf("列车:lièchē", "这趟:Zhètàng", "快。:kuài.", "得:de", "开:kāi", "非常:fēicháng"),
        correctAnswer = "这趟,列车,开,得,非常,快。",
        audioToSpeak = "这趟列车开得非常快。"
    )
)
