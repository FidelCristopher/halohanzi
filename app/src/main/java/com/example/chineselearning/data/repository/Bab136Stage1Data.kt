package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab136Stage1Part1Exercises = listOf(
    Exercise(
        id = "u136_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条河流很长。",
        targetPinyin = "Zhètiáo héliú hěn cháng.",
        targetTranslation = "Sungai ini sangat panjang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("长。:cháng.", "这条:Zhètiáo", "河流:héliú", "很:hěn"),
        correctAnswer = "这条,河流,很,长。",
        audioToSpeak = "这条河流很长。"
    ),
    Exercise(
        id = "u136_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "山区里有湖。",
        targetPinyin = "Shānqū lǐ yǒu hú.",
        targetTranslation = "Di daerah pegunungan ada danau.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "山区:Shānqū", "有:yǒu", "湖。:hú."),
        correctAnswer = "山区,里,有,湖。",
        audioToSpeak = "山区里有湖。"
    ),
    Exercise(
        id = "u136_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条河流很长。",
        targetPinyin = "Zhètiáo héliú hěn cháng.",
        targetTranslation = "Sungai ini sangat panjang.",
        sentenceWithBlank = "____ 河流 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "长。:cháng.", "河流:héliú", "很:hěn"),
        correctAnswer = "这条,长。",
        audioToSpeak = "这条河流很长。"
    ),
    Exercise(
        id = "u136_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "山区里有湖。",
        targetPinyin = "Shānqū lǐ yǒu hú.",
        targetTranslation = "Di daerah pegunungan ada danau.",
        sentenceWithBlank = "____ 里 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("山区:Shānqū", "湖。:hú.", "里:lǐ", "有:yǒu"),
        correctAnswer = "山区,湖。",
        audioToSpeak = "山区里有湖。"
    ),
    Exercise(
        id = "u136_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "河流",
        targetPinyin = "héliú",
        targetTranslation = "sungai",
        correctAnswer = "sungai",
        audioToSpeak = "河流",
        pictureOptions = listOf(
            PictureOption("u136_s1_p1_opt1_1", "sungai", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u136_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u136_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u136_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "湖",
        targetPinyin = "hú",
        targetTranslation = "danau",
        correctAnswer = "danau",
        audioToSpeak = "湖",
        pictureOptions = listOf(
            PictureOption("u136_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u136_s1_p1_opt2_1", "danau", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u136_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山区",
        targetPinyin = "shānqū",
        targetTranslation = "daerah pegunungan",
        correctAnswer = "daerah pegunungan",
        audioToSpeak = "山区",
        pictureOptions = listOf(
            PictureOption("u136_s1_p1_q3_pc1_opt3", "daerah pegunungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s1_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u136_s1_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u136_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s1_p1_m3_1", "河流", "héliú", "sungai"),
            MatchPairItem("u136_s1_p1_m3_2", "湖", "hú", "danau"),
            MatchPairItem("u136_s1_p1_m3_3", "山区", "shānqū", "daerah pegunungan")
        )
    ),

    Exercise(
        id = "u136_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungai",
        sentenceWithBlank = "河流 (________)",
        targetHanzi = "河流",
        targetPinyin = "héliú",
        correctAnswer = "heliu",
        keyboardKeys = listOf("h", "e", "l", "i", "u", "a", "o", "n", "g", "s", "t", "m"),
        audioToSpeak = "河流"
    ),

    Exercise(
        id = "u136_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "danau",
        sentenceWithBlank = "湖 (________)",
        targetHanzi = "湖",
        targetPinyin = "hú",
        correctAnswer = "hu",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "湖"
    ),

    Exercise(
        id = "u136_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 河流 很 长。",
        targetPinyin = "Zhètiáo héliú hěn cháng.",
        targetTranslation = "Sungai ini sangat panjang.",
        correctAnswer = "Sungai ini sangat panjang.",
        audioToSpeak = "这条河流很长。",
        options = listOf(
            "Sungai ini sangat panjang.",
            "Di dalam gurun semuanya pasir.",
            "Di gunung ada gua.",
            "Dia ingin pergi berwisata ke gurun besar."
        )
    ),

    Exercise(
        id = "u136_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "山区 里 有 湖。",
        targetPinyin = "Shānqū lǐ yǒu hú.",
        targetTranslation = "Di daerah pegunungan ada danau.",
        correctAnswer = "Di daerah pegunungan ada danau.",
        illustrationRes = 0,
        audioToSpeak = "山区里有湖。",
        options = listOf(
            "Di daerah pegunungan ada danau.",
            "Dia ingin pergi berwisata ke gurun besar.",
            "Anjing kecil bermain di lubang pasir.",
            "Di sini penuh dengan harapan."
        )
    ),

    Exercise(
        id = "u136_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungai ini sangat panjang.",
        targetHanzi = "这条 河流 很 长。",
        targetPinyin = "Zhètiáo héliú hěn cháng.",
        wordChips = listOf("长。:cháng.", "这条:Zhètiáo", "河流:héliú", "很:hěn"),
        correctAnswer = "这条,河流,很,长。",
        illustrationRes = 0,
        audioToSpeak = "这条河流很长。"
    ),

    Exercise(
        id = "u136_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di daerah pegunungan ada danau.",
        targetHanzi = "山区 里 有 湖。",
        targetPinyin = "Shānqū lǐ yǒu hú.",
        wordChips = listOf("里:lǐ", "山区:Shānqū", "有:yǒu", "湖。:hú."),
        correctAnswer = "山区,里,有,湖。",
        audioToSpeak = "山区里有湖。"
    )
)

val bab136Stage1Part2Exercises = listOf(
    Exercise(
        id = "u136_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "湖",
        targetPinyin = "hú",
        targetTranslation = "danau",
        correctAnswer = "danau",
        audioToSpeak = "湖",
        pictureOptions = listOf(
            PictureOption("u136_s1_p2_opt1_1", "danau", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u136_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u136_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山区",
        targetPinyin = "shānqū",
        targetTranslation = "daerah pegunungan",
        correctAnswer = "daerah pegunungan",
        audioToSpeak = "山区",
        pictureOptions = listOf(
            PictureOption("u136_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u136_s1_p2_opt2_1", "daerah pegunungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s1_p2_opt2_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u136_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "河流",
        targetPinyin = "héliú",
        targetTranslation = "sungai",
        correctAnswer = "sungai",
        audioToSpeak = "河流",
        pictureOptions = listOf(
            PictureOption("u136_s1_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u136_s1_p2_q3_pc1_opt4", "sungai", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s1_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u136_s1_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u136_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s1_p2_m3_1", "河流", "héliú", "sungai"),
            MatchPairItem("u136_s1_p2_m3_2", "湖", "hú", "danau"),
            MatchPairItem("u136_s1_p2_m3_3", "山区", "shānqū", "daerah pegunungan")
        )
    ),

    Exercise(
        id = "u136_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "danau",
        sentenceWithBlank = "湖 (________)",
        targetHanzi = "湖",
        targetPinyin = "hú",
        correctAnswer = "hu",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "湖"
    ),

    Exercise(
        id = "u136_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah pegunungan",
        sentenceWithBlank = "山区 (________)",
        targetHanzi = "山区",
        targetPinyin = "shānqū",
        correctAnswer = "shanqu",
        keyboardKeys = listOf("s", "h", "a", "n", "q", "u", "e", "i", "o", "g", "t", "l"),
        audioToSpeak = "山区"
    ),

    Exercise(
        id = "u136_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 喜欢 去 山区 看 湖。",
        targetPinyin = "Wǒmen xǐhuan qù shānqū kàn hú.",
        targetTranslation = "Kami suka pergi ke daerah pegunungan melihat danau.",
        correctAnswer = "Kami suka pergi ke daerah pegunungan melihat danau.",
        audioToSpeak = "我们喜欢去山区看湖。",
        options = listOf(
            "Kami suka pergi ke daerah pegunungan melihat danau.",
            "Di gunung ada gua.",
            "Dia ingin pergi berwisata ke gurun besar.",
            "Anjing kecil bermain di lubang pasir."
        )
    ),

    Exercise(
        id = "u136_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那条 河流 的 水 很 干净。",
        targetPinyin = "Nàtiáo héliú de shuǐ hěn gānjìng.",
        targetTranslation = "Air sungai itu sangat bersih.",
        correctAnswer = "Air sungai itu sangat bersih.",
        illustrationRes = 0,
        audioToSpeak = "那条河流的水很干净。",
        options = listOf(
            "Air sungai itu sangat bersih.",
            "Anjing kecil bermain di lubang pasir.",
            "Di sini penuh dengan harapan.",
            "Tanah ini sangat bagus."
        )
    ),

    Exercise(
        id = "u136_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami suka pergi ke daerah pegunungan melihat danau.",
        targetHanzi = "我们 喜欢 去 山区 看 湖。",
        targetPinyin = "Wǒmen xǐhuan qù shānqū kàn hú.",
        wordChips = listOf("去:qù", "湖。:hú.", "看:kàn", "喜欢:xǐhuan", "我们:Wǒmen", "山区:shānqū"),
        correctAnswer = "我们,喜欢,去,山区,看,湖。",
        illustrationRes = 0,
        audioToSpeak = "我们喜欢去山区看湖。"
    ),

    Exercise(
        id = "u136_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air sungai itu sangat bersih.",
        targetHanzi = "那条 河流 的 水 很 干净。",
        targetPinyin = "Nàtiáo héliú de shuǐ hěn gānjìng.",
        wordChips = listOf("很:hěn", "河流:héliú", "的:de", "那条:Nàtiáo", "水:shuǐ", "干净。:gānjìng."),
        correctAnswer = "那条,河流,的,水,很,干净。",
        audioToSpeak = "那条河流的水很干净。"
    )
)
