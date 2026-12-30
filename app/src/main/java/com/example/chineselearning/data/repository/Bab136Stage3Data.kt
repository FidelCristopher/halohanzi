package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab136Stage3Part1Exercises = listOf(
    Exercise(
        id = "u136_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里充满希望。",
        targetPinyin = "Zhèlǐ chōngmǎn xīwàng.",
        targetTranslation = "Di sini penuh dengan harapan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("充满:chōngmǎn", "这里:Zhèlǐ", "希望。:xīwàng."),
        correctAnswer = "这里,充满,希望。",
        audioToSpeak = "这里充满希望。"
    ),
    Exercise(
        id = "u136_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这片土地很好。",
        targetPinyin = "Zhèpiàn tǔdì hěn hǎo.",
        targetTranslation = "Tanah ini sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("土地:tǔdì", "这片:Zhèpiàn", "好。:hǎo.", "很:hěn"),
        correctAnswer = "这片,土地,很,好。",
        audioToSpeak = "这片土地很好。"
    ),
    Exercise(
        id = "u136_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里充满希望。",
        targetPinyin = "Zhèlǐ chōngmǎn xīwàng.",
        targetTranslation = "Di sini penuh dengan harapan.",
        sentenceWithBlank = "____ 充满 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "希望。:xīwàng.", "充满:chōngmǎn", "土地:tǔdì"),
        correctAnswer = "这里,希望。",
        audioToSpeak = "这里充满希望。"
    ),
    Exercise(
        id = "u136_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这片土地很好。",
        targetPinyin = "Zhèpiàn tǔdì hěn hǎo.",
        targetTranslation = "Tanah ini sangat bagus.",
        sentenceWithBlank = "____ 土地 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这片:Zhèpiàn", "好。:hǎo.", "土地:tǔdì", "很:hěn"),
        correctAnswer = "这片,好。",
        audioToSpeak = "这片土地很好。"
    ),
    Exercise(
        id = "u136_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陆地",
        targetPinyin = "lùdì",
        targetTranslation = "daratan",
        correctAnswer = "daratan",
        audioToSpeak = "陆地",
        pictureOptions = listOf(
            PictureOption("u136_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u136_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u136_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u136_s3_p1_opt1_1", "daratan", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u136_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土地",
        targetPinyin = "tǔdì",
        targetTranslation = "tanah, lahan",
        correctAnswer = "tanah, lahan",
        audioToSpeak = "土地",
        pictureOptions = listOf(
            PictureOption("u136_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u136_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u136_s3_p1_opt2_1", "tanah, lahan", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u136_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充满",
        targetPinyin = "chōngmǎn",
        targetTranslation = "penuh dengan, dipenuhi",
        correctAnswer = "penuh dengan, dipenuhi",
        audioToSpeak = "充满",
        pictureOptions = listOf(
            PictureOption("u136_s3_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u136_s3_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u136_s3_p1_q3_pc1_opt2", "penuh dengan, dipenuhi", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u136_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u136_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s3_p1_m3_1", "陆地", "lùdì", "daratan"),
            MatchPairItem("u136_s3_p1_m3_2", "土地", "tǔdì", "tanah, lahan"),
            MatchPairItem("u136_s3_p1_m3_3", "充满", "chōngmǎn", "penuh dengan, dipenuhi")
        )
    ),

    Exercise(
        id = "u136_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daratan",
        sentenceWithBlank = "陆地 (________)",
        targetHanzi = "陆地",
        targetPinyin = "lùdì",
        correctAnswer = "ludi",
        keyboardKeys = listOf("l", "u", "d", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "陆地"
    ),

    Exercise(
        id = "u136_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah, lahan",
        sentenceWithBlank = "土地 (________)",
        targetHanzi = "土地",
        targetPinyin = "tǔdì",
        correctAnswer = "tudi",
        keyboardKeys = listOf("t", "u", "d", "i", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "土地"
    ),

    Exercise(
        id = "u136_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 充满 希望。",
        targetPinyin = "Zhèlǐ chōngmǎn xīwàng.",
        targetTranslation = "Di sini penuh dengan harapan.",
        correctAnswer = "Di sini penuh dengan harapan.",
        audioToSpeak = "这里充满希望。",
        options = listOf(
            "Di sini penuh dengan harapan.",
            "Anjing kecil bermain di lubang pasir.",
            "Tanah ini sangat bagus.",
            "Kapal akhirnya kembali ke daratan."
        )
    ),

    Exercise(
        id = "u136_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这片 土地 很 好。",
        targetPinyin = "Zhèpiàn tǔdì hěn hǎo.",
        targetTranslation = "Tanah ini sangat bagus.",
        correctAnswer = "Tanah ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这片土地很好。",
        options = listOf(
            "Tanah ini sangat bagus.",
            "Ini adalah sebuah keajaiban.",
            "Dia sangat hebat.",
            "Kisah ini telah tersebar sangat lama."
        )
    ),

    Exercise(
        id = "u136_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini penuh dengan harapan.",
        targetHanzi = "这里 充满 希望。",
        targetPinyin = "Zhèlǐ chōngmǎn xīwàng.",
        wordChips = listOf("充满:chōngmǎn", "这里:Zhèlǐ", "希望。:xīwàng."),
        correctAnswer = "这里,充满,希望。",
        illustrationRes = 0,
        audioToSpeak = "这里充满希望。"
    ),

    Exercise(
        id = "u136_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanah ini sangat bagus.",
        targetHanzi = "这片 土地 很 好。",
        targetPinyin = "Zhèpiàn tǔdì hěn hǎo.",
        wordChips = listOf("土地:tǔdì", "这片:Zhèpiàn", "好。:hǎo.", "很:hěn"),
        correctAnswer = "这片,土地,很,好。",
        audioToSpeak = "这片土地很好。"
    )
)

val bab136Stage3Part2Exercises = listOf(
    Exercise(
        id = "u136_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土地",
        targetPinyin = "tǔdì",
        targetTranslation = "tanah, lahan",
        correctAnswer = "tanah, lahan",
        audioToSpeak = "土地",
        pictureOptions = listOf(
            PictureOption("u136_s3_p2_opt1_1", "tanah, lahan", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u136_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充满",
        targetPinyin = "chōngmǎn",
        targetTranslation = "penuh dengan, dipenuhi",
        correctAnswer = "penuh dengan, dipenuhi",
        audioToSpeak = "充满",
        pictureOptions = listOf(
            PictureOption("u136_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u136_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u136_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u136_s3_p2_opt2_1", "penuh dengan, dipenuhi", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u136_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陆地",
        targetPinyin = "lùdì",
        targetTranslation = "daratan",
        correctAnswer = "daratan",
        audioToSpeak = "陆地",
        pictureOptions = listOf(
            PictureOption("u136_s3_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u136_s3_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u136_s3_p2_q3_pc1_opt3", "daratan", "", R.drawable.art_tour_travel, true),
            PictureOption("u136_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u136_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s3_p2_m3_1", "陆地", "lùdì", "daratan"),
            MatchPairItem("u136_s3_p2_m3_2", "土地", "tǔdì", "tanah, lahan"),
            MatchPairItem("u136_s3_p2_m3_3", "充满", "chōngmǎn", "penuh dengan, dipenuhi")
        )
    ),

    Exercise(
        id = "u136_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah, lahan",
        sentenceWithBlank = "土地 (________)",
        targetHanzi = "土地",
        targetPinyin = "tǔdì",
        correctAnswer = "tudi",
        keyboardKeys = listOf("t", "u", "d", "i", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "土地"
    ),

    Exercise(
        id = "u136_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penuh dengan, dipenuhi",
        sentenceWithBlank = "充满 (________)",
        targetHanzi = "充满",
        targetPinyin = "chōngmǎn",
        correctAnswer = "chongman",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "m", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "充满"
    ),

    Exercise(
        id = "u136_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "船 终于 回到 了 陆地。",
        targetPinyin = "Chuán zhōngyú huídào le lùdì.",
        targetTranslation = "Kapal akhirnya kembali ke daratan.",
        correctAnswer = "Kapal akhirnya kembali ke daratan.",
        audioToSpeak = "船终于回到了陆地。",
        options = listOf(
            "Kapal akhirnya kembali ke daratan.",
            "Di sini penuh dengan harapan.",
            "Tanah ini sangat bagus.",
            "Tanah ini dipenuhi warna hijau."
        )
    ),

    Exercise(
        id = "u136_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这片 土地 充满 了 绿色。",
        targetPinyin = "Zhèpiàn tǔdì chōngmǎn le lǜsè.",
        targetTranslation = "Tanah ini dipenuhi warna hijau.",
        correctAnswer = "Tanah ini dipenuhi warna hijau.",
        illustrationRes = 0,
        audioToSpeak = "这片土地充满了绿色。",
        options = listOf(
            "Tanah ini dipenuhi warna hijau.",
            "Dia sangat hebat.",
            "Kisah ini telah tersebar sangat lama.",
            "Semua orang menyukai keajaiban yang agung."
        )
    ),

    Exercise(
        id = "u136_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kapal akhirnya kembali ke daratan.",
        targetHanzi = "船 终于 回到 了 陆地。",
        targetPinyin = "Chuán zhōngyú huídào le lùdì.",
        wordChips = listOf("船:Chuán", "了:le", "终于:zhōngyú", "回到:huídào", "陆地。:lùdì."),
        correctAnswer = "船,终于,回到,了,陆地。",
        illustrationRes = 0,
        audioToSpeak = "船终于回到了陆地。"
    ),

    Exercise(
        id = "u136_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanah ini dipenuhi warna hijau.",
        targetHanzi = "这片 土地 充满 了 绿色。",
        targetPinyin = "Zhèpiàn tǔdì chōngmǎn le lǜsè.",
        wordChips = listOf("这片:Zhèpiàn", "了:le", "充满:chōngmǎn", "土地:tǔdì", "绿色。:lǜsè."),
        correctAnswer = "这片,土地,充满,了,绿色。",
        audioToSpeak = "这片土地充满了绿色。"
    )
)
