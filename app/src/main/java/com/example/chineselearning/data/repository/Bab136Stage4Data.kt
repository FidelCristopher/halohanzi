package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab136Stage4Part1Exercises = listOf(
    Exercise(
        id = "u136_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是一个奇迹。",
        targetPinyin = "Zhè shì yīgè qíjì.",
        targetTranslation = "Ini adalah sebuah keajaiban.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "是:shì", "一个:yīgè", "奇迹。:qíjì."),
        correctAnswer = "这,是,一个,奇迹。",
        audioToSpeak = "这是一个奇迹。"
    ),
    Exercise(
        id = "u136_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她很伟大。",
        targetPinyin = "Tā hěn wěidà.",
        targetTranslation = "Dia sangat hebat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("她:Tā", "很:hěn", "伟大。:wěidà."),
        correctAnswer = "她,很,伟大。",
        audioToSpeak = "她很伟大。"
    ),
    Exercise(
        id = "u136_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是一个奇迹。",
        targetPinyin = "Zhè shì yīgè qíjì.",
        targetTranslation = "Ini adalah sebuah keajaiban.",
        sentenceWithBlank = "____ 是 一个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "奇迹。:qíjì.", "是:shì", "一个:yīgè"),
        correctAnswer = "这,奇迹。",
        audioToSpeak = "这是一个奇迹。"
    ),
    Exercise(
        id = "u136_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她很伟大。",
        targetPinyin = "Tā hěn wěidà.",
        targetTranslation = "Dia sangat hebat.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "伟大。:wěidà.", "很:hěn", "这:Zhè"),
        correctAnswer = "她,伟大。",
        audioToSpeak = "她很伟大。"
    ),
    Exercise(
        id = "u136_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奇迹",
        targetPinyin = "qíjì",
        targetTranslation = "keajaiban",
        correctAnswer = "keajaiban",
        audioToSpeak = "奇迹",
        pictureOptions = listOf(
            PictureOption("u136_s4_p1_opt1_1", "keajaiban", "", R.drawable.art_rel_care, true),
            PictureOption("u136_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u136_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u136_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伟大",
        targetPinyin = "wěidà",
        targetTranslation = "agung, hebat",
        correctAnswer = "agung, hebat",
        audioToSpeak = "伟大",
        pictureOptions = listOf(
            PictureOption("u136_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u136_s4_p1_opt2_1", "agung, hebat", "", R.drawable.art_work_gentleman, true),
            PictureOption("u136_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u136_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u136_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流传",
        targetPinyin = "liúchuán",
        targetTranslation = "tersebar, diwariskan",
        correctAnswer = "tersebar, diwariskan",
        audioToSpeak = "流传",
        pictureOptions = listOf(
            PictureOption("u136_s4_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u136_s4_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s4_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u136_s4_p1_q3_pc1_opt2", "tersebar, diwariskan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u136_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s4_p1_m3_1", "奇迹", "qíjì", "keajaiban"),
            MatchPairItem("u136_s4_p1_m3_2", "伟大", "wěidà", "agung, hebat"),
            MatchPairItem("u136_s4_p1_m3_3", "流传", "liúchuán", "tersebar, diwariskan")
        )
    ),

    Exercise(
        id = "u136_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keajaiban",
        sentenceWithBlank = "奇迹 (________)",
        targetHanzi = "奇迹",
        targetPinyin = "qíjì",
        correctAnswer = "qiji",
        keyboardKeys = listOf("q", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "奇迹"
    ),

    Exercise(
        id = "u136_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agung, hebat",
        sentenceWithBlank = "伟大 (________)",
        targetHanzi = "伟大",
        targetPinyin = "wěidà",
        correctAnswer = "weida",
        keyboardKeys = listOf("w", "e", "i", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "伟大"
    ),

    Exercise(
        id = "u136_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 一个 奇迹。",
        targetPinyin = "Zhè shì yīgè qíjì.",
        targetTranslation = "Ini adalah sebuah keajaiban.",
        correctAnswer = "Ini adalah sebuah keajaiban.",
        audioToSpeak = "这是一个奇迹。",
        options = listOf(
            "Ini adalah sebuah keajaiban.",
            "Tanah ini sangat bagus.",
            "Kapal akhirnya kembali ke daratan.",
            "Tanah ini dipenuhi warna hijau."
        )
    ),

    Exercise(
        id = "u136_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 很 伟大。",
        targetPinyin = "Tā hěn wěidà.",
        targetTranslation = "Dia sangat hebat.",
        correctAnswer = "Dia sangat hebat.",
        illustrationRes = 0,
        audioToSpeak = "她很伟大。",
        options = listOf(
            "Dia sangat hebat.",
            "Semua orang menyukai keajaiban yang agung.",
            "Saya suka makan hidangan laut.",
            "Silakan pergi bertanya sebentar."
        )
    ),

    Exercise(
        id = "u136_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah sebuah keajaiban.",
        targetHanzi = "这 是 一个 奇迹。",
        targetPinyin = "Zhè shì yīgè qíjì.",
        wordChips = listOf("这:Zhè", "是:shì", "一个:yīgè", "奇迹。:qíjì."),
        correctAnswer = "这,是,一个,奇迹。",
        illustrationRes = 0,
        audioToSpeak = "这是一个奇迹。"
    ),

    Exercise(
        id = "u136_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat hebat.",
        targetHanzi = "她 很 伟大。",
        targetPinyin = "Tā hěn wěidà.",
        wordChips = listOf("她:Tā", "很:hěn", "伟大。:wěidà."),
        correctAnswer = "她,很,伟大。",
        audioToSpeak = "她很伟大。"
    )
)

val bab136Stage4Part2Exercises = listOf(
    Exercise(
        id = "u136_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伟大",
        targetPinyin = "wěidà",
        targetTranslation = "agung, hebat",
        correctAnswer = "agung, hebat",
        audioToSpeak = "伟大",
        pictureOptions = listOf(
            PictureOption("u136_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u136_s4_p2_opt1_1", "agung, hebat", "", R.drawable.art_work_gentleman, true),
            PictureOption("u136_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u136_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u136_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流传",
        targetPinyin = "liúchuán",
        targetTranslation = "tersebar, diwariskan",
        correctAnswer = "tersebar, diwariskan",
        audioToSpeak = "流传",
        pictureOptions = listOf(
            PictureOption("u136_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u136_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s4_p2_opt2_1", "tersebar, diwariskan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u136_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u136_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奇迹",
        targetPinyin = "qíjì",
        targetTranslation = "keajaiban",
        correctAnswer = "keajaiban",
        audioToSpeak = "奇迹",
        pictureOptions = listOf(
            PictureOption("u136_s4_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s4_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u136_s4_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u136_s4_p2_q3_pc1_opt2", "keajaiban", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u136_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s4_p2_m3_1", "奇迹", "qíjì", "keajaiban"),
            MatchPairItem("u136_s4_p2_m3_2", "伟大", "wěidà", "agung, hebat"),
            MatchPairItem("u136_s4_p2_m3_3", "流传", "liúchuán", "tersebar, diwariskan")
        )
    ),

    Exercise(
        id = "u136_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agung, hebat",
        sentenceWithBlank = "伟大 (________)",
        targetHanzi = "伟大",
        targetPinyin = "wěidà",
        correctAnswer = "weida",
        keyboardKeys = listOf("w", "e", "i", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "伟大"
    ),

    Exercise(
        id = "u136_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersebar, diwariskan",
        sentenceWithBlank = "流传 (________)",
        targetHanzi = "流传",
        targetPinyin = "liúchuán",
        correctAnswer = "liuchuan",
        keyboardKeys = listOf("l", "i", "u", "c", "h", "a", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "流传"
    ),

    Exercise(
        id = "u136_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 故事 流传 了 很 久。",
        targetPinyin = "Zhège gùshi liúchuán le hěn jiǔ.",
        targetTranslation = "Kisah ini telah tersebar sangat lama.",
        correctAnswer = "Kisah ini telah tersebar sangat lama.",
        audioToSpeak = "这个故事流传了很久。",
        options = listOf(
            "Kisah ini telah tersebar sangat lama.",
            "Kapal akhirnya kembali ke daratan.",
            "Tanah ini dipenuhi warna hijau.",
            "Ini adalah sebuah keajaiban."
        )
    ),

    Exercise(
        id = "u136_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "人们 都 喜欢 伟大 的 奇迹。",
        targetPinyin = "Rénmen dōu xǐhuan wěidà de qíjì.",
        targetTranslation = "Semua orang menyukai keajaiban yang agung.",
        correctAnswer = "Semua orang menyukai keajaiban yang agung.",
        illustrationRes = 0,
        audioToSpeak = "人们都喜欢伟大的奇迹。",
        options = listOf(
            "Semua orang menyukai keajaiban yang agung.",
            "Saya suka makan hidangan laut.",
            "Silakan pergi bertanya sebentar.",
            "Kami sedang melewati bea cukai di bandara."
        )
    ),

    Exercise(
        id = "u136_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kisah ini telah tersebar sangat lama.",
        targetHanzi = "这个 故事 流传 了 很 久。",
        targetPinyin = "Zhège gùshi liúchuán le hěn jiǔ.",
        wordChips = listOf("故事:gùshi", "久。:jiǔ.", "这个:Zhège", "了:le", "很:hěn", "流传:liúchuán"),
        correctAnswer = "这个,故事,流传,了,很,久。",
        illustrationRes = 0,
        audioToSpeak = "这个故事流传了很久。"
    ),

    Exercise(
        id = "u136_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menyukai keajaiban yang agung.",
        targetHanzi = "人们 都 喜欢 伟大 的 奇迹。",
        targetPinyin = "Rénmen dōu xǐhuan wěidà de qíjì.",
        wordChips = listOf("喜欢:xǐhuan", "的:de", "人们:Rénmen", "都:dōu", "伟大:wěidà", "奇迹。:qíjì."),
        correctAnswer = "人们,都,喜欢,伟大,的,奇迹。",
        audioToSpeak = "人们都喜欢伟大的奇迹。"
    )
)
