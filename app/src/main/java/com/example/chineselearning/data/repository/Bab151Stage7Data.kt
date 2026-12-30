package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage7Part1Exercises = listOf(
    Exercise(
        id = "u151_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他擦了擦汗水。",
        targetPinyin = "Tā cā le cā hànshuǐ.",
        targetTranslation = "Dia menyeka keringatnya.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "擦:cā", "汗水。:hànshuǐ.", "了:le", "擦:cā"),
        correctAnswer = "他,擦,了,擦,汗水。",
        audioToSpeak = "他擦了擦汗水。"
    ),
    Exercise(
        id = "u151_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请张开嘴巴。",
        targetPinyin = "Qǐng zhāngkāi zuǐba.",
        targetTranslation = "Tolong buka mulutnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("张开:zhāngkāi", "请:Qǐng", "嘴巴。:zuǐba."),
        correctAnswer = "请,张开,嘴巴。",
        audioToSpeak = "请张开嘴巴。"
    ),
    Exercise(
        id = "u151_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他擦了擦汗水。",
        targetPinyin = "Tā cā le cā hànshuǐ.",
        targetTranslation = "Dia menyeka keringatnya.",
        sentenceWithBlank = "____ 擦 了 擦 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "汗水。:hànshuǐ.", "擦:cā", "了:le"),
        correctAnswer = "他,汗水。",
        audioToSpeak = "他擦了擦汗水。"
    ),
    Exercise(
        id = "u151_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请张开嘴巴。",
        targetPinyin = "Qǐng zhāngkāi zuǐba.",
        targetTranslation = "Tolong buka mulutnya.",
        sentenceWithBlank = "____ 张开 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "嘴巴。:zuǐba.", "张开:zhāngkāi", "他:Tā"),
        correctAnswer = "请,嘴巴。",
        audioToSpeak = "请张开嘴巴。"
    ),
    Exercise(
        id = "u151_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汗水",
        targetPinyin = "hànshuǐ",
        targetTranslation = "Keringat",
        correctAnswer = "Keringat",
        audioToSpeak = "汗水",
        pictureOptions = listOf(
            PictureOption("u151_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u151_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u151_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u151_s7_p1_opt1_1", "Keringat", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u151_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘴巴",
        targetPinyin = "zuǐba",
        targetTranslation = "Mulut",
        correctAnswer = "Mulut",
        audioToSpeak = "嘴巴",
        pictureOptions = listOf(
            PictureOption("u151_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s7_p1_opt2_1", "Mulut", "", R.drawable.art_body_mouth, true),
            PictureOption("u151_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u151_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u151_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s7_p1_m3_1", "汗水", "hànshuǐ", "Keringat"),
            MatchPairItem("u151_s7_p1_m3_2", "嘴巴", "zuǐba", "Mulut")
        )
    ),

    Exercise(
        id = "u151_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keringat",
        sentenceWithBlank = "汗水 (________)",
        targetHanzi = "汗水",
        targetPinyin = "hànshuǐ",
        correctAnswer = "hanshui",
        keyboardKeys = listOf("h", "a", "n", "s", "u", "i", "e", "o", "g", "t", "l", "m"),
        audioToSpeak = "汗水"
    ),

    Exercise(
        id = "u151_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mulut",
        sentenceWithBlank = "嘴巴 (________)",
        targetHanzi = "嘴巴",
        targetPinyin = "zuǐba",
        correctAnswer = "zuiba",
        keyboardKeys = listOf("z", "u", "i", "b", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "嘴巴"
    ),

    Exercise(
        id = "u151_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 擦 了 擦 汗水。",
        targetPinyin = "Tā cā le cā hànshuǐ.",
        targetTranslation = "Dia menyeka keringatnya.",
        correctAnswer = "Dia menyeka keringatnya.",
        audioToSpeak = "他擦了擦汗水。",
        options = listOf(
            "Dia menyeka keringatnya.",
            "Masuk gedung perlu mendaftar di resepsionis.",
            "Dia memimpin kami berkeliling.",
            "Tim kami sementara unggul."
        )
    ),

    Exercise(
        id = "u151_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 张开 嘴巴。",
        targetPinyin = "Qǐng zhāngkāi zuǐba.",
        targetTranslation = "Tolong buka mulutnya.",
        correctAnswer = "Tolong buka mulutnya.",
        illustrationRes = 0,
        audioToSpeak = "请张开嘴巴。",
        options = listOf(
            "Tolong buka mulutnya.",
            "Perusahaan merayakan hari jadi kesepuluh.",
            "Dia menyeka keringatnya.",
            "Di balik kesuksesan ada keringat kerja keras."
        )
    ),

    Exercise(
        id = "u151_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyeka keringatnya.",
        targetHanzi = "他 擦 了 擦 汗水。",
        targetPinyin = "Tā cā le cā hànshuǐ.",
        wordChips = listOf("他:Tā", "擦:cā", "汗水。:hànshuǐ.", "了:le", "擦:cā"),
        correctAnswer = "他,擦,了,擦,汗水。",
        illustrationRes = 0,
        audioToSpeak = "他擦了擦汗水。"
    ),

    Exercise(
        id = "u151_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong buka mulutnya.",
        targetHanzi = "请 张开 嘴巴。",
        targetPinyin = "Qǐng zhāngkāi zuǐba.",
        wordChips = listOf("张开:zhāngkāi", "请:Qǐng", "嘴巴。:zuǐba."),
        correctAnswer = "请,张开,嘴巴。",
        audioToSpeak = "请张开嘴巴。"
    )
)

val bab151Stage7Part2Exercises = listOf(
    Exercise(
        id = "u151_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘴巴",
        targetPinyin = "zuǐba",
        targetTranslation = "Mulut",
        correctAnswer = "Mulut",
        audioToSpeak = "嘴巴",
        pictureOptions = listOf(
            PictureOption("u151_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u151_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s7_p2_opt1_1", "Mulut", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u151_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汗水",
        targetPinyin = "hànshuǐ",
        targetTranslation = "Keringat",
        correctAnswer = "Keringat",
        audioToSpeak = "汗水",
        pictureOptions = listOf(
            PictureOption("u151_s7_p2_q2_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u151_s7_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u151_s7_p2_q2_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u151_s7_p2_q2_pc1_opt4", "Keringat", "", R.drawable.art_weather_hot, true)
        )
    ),
    Exercise(
        id = "u151_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s7_p2_m2_1", "汗水", "hànshuǐ", "Keringat"),
            MatchPairItem("u151_s7_p2_m2_2", "嘴巴", "zuǐba", "Mulut")
        )
    ),

    Exercise(
        id = "u151_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mulut",
        sentenceWithBlank = "嘴巴 (________)",
        targetHanzi = "嘴巴",
        targetPinyin = "zuǐba",
        correctAnswer = "zuiba",
        keyboardKeys = listOf("z", "u", "i", "b", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "嘴巴"
    ),

    Exercise(
        id = "u151_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成功 背后 都是 辛勤 的 汗水。",
        targetPinyin = "Chénggōng bèihòu dōushì xīnqín de hànshuǐ.",
        targetTranslation = "Di balik kesuksesan ada keringat kerja keras.",
        correctAnswer = "Di balik kesuksesan ada keringat kerja keras.",
        audioToSpeak = "成功背后都是辛勤的汗水。",
        options = listOf(
            "Di balik kesuksesan ada keringat kerja keras.",
            "Dia memimpin kami berkeliling.",
            "Tim kami sementara unggul.",
            "Silakan ambil paket Anda di lantai satu."
        )
    ),

    Exercise(
        id = "u151_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃完 饭 记得 擦 干净 嘴巴。",
        targetPinyin = "Chīwán fàn jìde cā gānjìng zuǐba.",
        targetTranslation = "Setelah makan ingat lap mulut sampai bersih.",
        correctAnswer = "Setelah makan ingat lap mulut sampai bersih.",
        illustrationRes = 0,
        audioToSpeak = "吃完饭记得擦干净嘴巴。",
        options = listOf(
            "Setelah makan ingat lap mulut sampai bersih.",
            "Dia menyeka keringatnya.",
            "Tolong buka mulutnya.",
            "Di balik kesuksesan ada keringat kerja keras."
        )
    ),

    Exercise(
        id = "u151_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di balik kesuksesan ada keringat kerja keras.",
        targetHanzi = "成功 背后 都是 辛勤 的 汗水。",
        targetPinyin = "Chénggōng bèihòu dōushì xīnqín de hànshuǐ.",
        wordChips = listOf("辛勤:xīnqín", "汗水。:hànshuǐ.", "都是:dōushì", "背后:bèihòu", "的:de", "成功:Chénggōng"),
        correctAnswer = "成功,背后,都是,辛勤,的,汗水。",
        illustrationRes = 0,
        audioToSpeak = "成功背后都是辛勤的汗水。"
    ),

    Exercise(
        id = "u151_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah makan ingat lap mulut sampai bersih.",
        targetHanzi = "吃完 饭 记得 擦 干净 嘴巴。",
        targetPinyin = "Chīwán fàn jìde cā gānjìng zuǐba.",
        wordChips = listOf("干净:gānjìng", "饭:fàn", "擦:cā", "记得:jìde", "吃完:Chīwán", "嘴巴。:zuǐba."),
        correctAnswer = "吃完,饭,记得,擦,干净,嘴巴。",
        audioToSpeak = "吃完饭记得擦干净嘴巴。"
    )
)
