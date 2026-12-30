package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab144Stage2Part1Exercises = listOf(
    Exercise(
        id = "u144_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚月亮很圆。",
        targetPinyin = "Jīnwǎn yuèliang hěn yuán.",
        targetTranslation = "Malam ini bulan sangat bulat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今晚:Jīnwǎn", "很:hěn", "月亮:yuèliang", "圆。:yuán."),
        correctAnswer = "今晚,月亮,很,圆。",
        audioToSpeak = "今晚月亮很圆。"
    ),
    Exercise(
        id = "u144_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这块石头很硬。",
        targetPinyin = "Zhèkuài shítou hěn yìng.",
        targetTranslation = "Batu ini sangat keras.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这块:Zhèkuài", "很:hěn", "硬。:yìng.", "石头:shítou"),
        correctAnswer = "这块,石头,很,硬。",
        audioToSpeak = "这块石头很硬。"
    ),
    Exercise(
        id = "u144_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚月亮很圆。",
        targetPinyin = "Jīnwǎn yuèliang hěn yuán.",
        targetTranslation = "Malam ini bulan sangat bulat.",
        sentenceWithBlank = "____ 月亮 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "圆。:yuán.", "很:hěn", "月亮:yuèliang"),
        correctAnswer = "今晚,圆。",
        audioToSpeak = "今晚月亮很圆。"
    ),
    Exercise(
        id = "u144_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这块石头很硬。",
        targetPinyin = "Zhèkuài shítou hěn yìng.",
        targetTranslation = "Batu ini sangat keras.",
        sentenceWithBlank = "____ 石头 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这块:Zhèkuài", "硬。:yìng.", "很:hěn", "石头:shítou"),
        correctAnswer = "这块,硬。",
        audioToSpeak = "这块石头很硬。"
    ),
    Exercise(
        id = "u144_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "圆",
        targetPinyin = "yuán",
        targetTranslation = "bulat, bundar",
        correctAnswer = "bulat, bundar",
        audioToSpeak = "圆",
        pictureOptions = listOf(
            PictureOption("u144_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u144_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s2_p1_opt1_1", "bulat, bundar", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u144_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u144_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硬",
        targetPinyin = "yìng",
        targetTranslation = "keras",
        correctAnswer = "keras",
        audioToSpeak = "硬",
        pictureOptions = listOf(
            PictureOption("u144_s2_p1_opt2_1", "keras", "", R.drawable.art_eval_trophy, true),
            PictureOption("u144_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u144_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u144_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厚度",
        targetPinyin = "hòudù",
        targetTranslation = "ketebalan",
        correctAnswer = "ketebalan",
        audioToSpeak = "厚度",
        pictureOptions = listOf(
            PictureOption("u144_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u144_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u144_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u144_s2_p1_q3_pc1_opt2", "ketebalan", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u144_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s2_p1_m3_1", "圆", "yuán", "bulat, bundar"),
            MatchPairItem("u144_s2_p1_m3_2", "硬", "yìng", "keras"),
            MatchPairItem("u144_s2_p1_m3_3", "厚度", "hòudù", "ketebalan")
        )
    ),

    Exercise(
        id = "u144_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulat, bundar",
        sentenceWithBlank = "圆 (________)",
        targetHanzi = "圆",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "圆"
    ),

    Exercise(
        id = "u144_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keras",
        sentenceWithBlank = "硬 (________)",
        targetHanzi = "硬",
        targetPinyin = "yìng",
        correctAnswer = "ying",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "硬"
    ),

    Exercise(
        id = "u144_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 月亮 很 圆。",
        targetPinyin = "Jīnwǎn yuèliang hěn yuán.",
        targetTranslation = "Malam ini bulan sangat bulat.",
        correctAnswer = "Malam ini bulan sangat bulat.",
        audioToSpeak = "今晚月亮很圆。",
        options = listOf(
            "Malam ini bulan sangat bulat.",
            "Ketebalan kamus ini melebihi lima sentimeter.",
            "Roti jika disimpan lama akan menjadi keras.",
            "Berat koper ini tidak ringan."
        )
    ),

    Exercise(
        id = "u144_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这块 石头 很 硬。",
        targetPinyin = "Zhèkuài shítou hěn yìng.",
        targetTranslation = "Batu ini sangat keras.",
        correctAnswer = "Batu ini sangat keras.",
        illustrationRes = 0,
        audioToSpeak = "这块石头很硬。",
        options = listOf(
            "Batu ini sangat keras.",
            "Ciri khas gajah sangat jelas.",
            "Dalam bertindak harus bisa membedakan mana yang penting.",
            "Berat sekantong buah ini adalah tiga kilogram."
        )
    ),

    Exercise(
        id = "u144_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam ini bulan sangat bulat.",
        targetHanzi = "今晚 月亮 很 圆。",
        targetPinyin = "Jīnwǎn yuèliang hěn yuán.",
        wordChips = listOf("今晚:Jīnwǎn", "很:hěn", "月亮:yuèliang", "圆。:yuán."),
        correctAnswer = "今晚,月亮,很,圆。",
        illustrationRes = 0,
        audioToSpeak = "今晚月亮很圆。"
    ),

    Exercise(
        id = "u144_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Batu ini sangat keras.",
        targetHanzi = "这块 石头 很 硬。",
        targetPinyin = "Zhèkuài shítou hěn yìng.",
        wordChips = listOf("这块:Zhèkuài", "很:hěn", "硬。:yìng.", "石头:shítou"),
        correctAnswer = "这块,石头,很,硬。",
        audioToSpeak = "这块石头很硬。"
    )
)

val bab144Stage2Part2Exercises = listOf(
    Exercise(
        id = "u144_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硬",
        targetPinyin = "yìng",
        targetTranslation = "keras",
        correctAnswer = "keras",
        audioToSpeak = "硬",
        pictureOptions = listOf(
            PictureOption("u144_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u144_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u144_s2_p2_opt1_1", "keras", "", R.drawable.art_etq_gift, true),
            PictureOption("u144_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u144_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厚度",
        targetPinyin = "hòudù",
        targetTranslation = "ketebalan",
        correctAnswer = "ketebalan",
        audioToSpeak = "厚度",
        pictureOptions = listOf(
            PictureOption("u144_s2_p2_opt2_1", "ketebalan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u144_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u144_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u144_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u144_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "圆",
        targetPinyin = "yuán",
        targetTranslation = "bulat, bundar",
        correctAnswer = "bulat, bundar",
        audioToSpeak = "圆",
        pictureOptions = listOf(
            PictureOption("u144_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u144_s2_p2_q3_pc1_opt3", "bulat, bundar", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u144_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u144_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u144_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s2_p2_m3_1", "圆", "yuán", "bulat, bundar"),
            MatchPairItem("u144_s2_p2_m3_2", "硬", "yìng", "keras"),
            MatchPairItem("u144_s2_p2_m3_3", "厚度", "hòudù", "ketebalan")
        )
    ),

    Exercise(
        id = "u144_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keras",
        sentenceWithBlank = "硬 (________)",
        targetHanzi = "硬",
        targetPinyin = "yìng",
        correctAnswer = "ying",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "硬"
    ),

    Exercise(
        id = "u144_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketebalan",
        sentenceWithBlank = "厚度 (________)",
        targetHanzi = "厚度",
        targetPinyin = "hòudù",
        correctAnswer = "houdu",
        keyboardKeys = listOf("h", "o", "u", "d", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "厚度"
    ),

    Exercise(
        id = "u144_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 词典 厚度 超过 五 厘米。",
        targetPinyin = "Zhèběn cídiǎn hòudù chāoguò wǔ límǐ.",
        targetTranslation = "Ketebalan kamus ini melebihi lima sentimeter.",
        correctAnswer = "Ketebalan kamus ini melebihi lima sentimeter.",
        audioToSpeak = "这本词典厚度超过五厘米。",
        options = listOf(
            "Ketebalan kamus ini melebihi lima sentimeter.",
            "Roti jika disimpan lama akan menjadi keras.",
            "Berat koper ini tidak ringan.",
            "Ciri khas gajah sangat jelas."
        )
    ),

    Exercise(
        id = "u144_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "面包 放 久 了 会 硬。",
        targetPinyin = "Miànbāo fàng jiǔ le huì yìng.",
        targetTranslation = "Roti jika disimpan lama akan menjadi keras.",
        correctAnswer = "Roti jika disimpan lama akan menjadi keras.",
        illustrationRes = 0,
        audioToSpeak = "面包放久了会硬。",
        options = listOf(
            "Roti jika disimpan lama akan menjadi keras.",
            "Dalam bertindak harus bisa membedakan mana yang penting.",
            "Berat sekantong buah ini adalah tiga kilogram.",
            "Balon merah terbang naik."
        )
    ),

    Exercise(
        id = "u144_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketebalan kamus ini melebihi lima sentimeter.",
        targetHanzi = "这本 词典 厚度 超过 五 厘米。",
        targetPinyin = "Zhèběn cídiǎn hòudù chāoguò wǔ límǐ.",
        wordChips = listOf("五:wǔ", "厘米。:límǐ.", "这本:Zhèběn", "超过:chāoguò", "厚度:hòudù", "词典:cídiǎn"),
        correctAnswer = "这本,词典,厚度,超过,五,厘米。",
        illustrationRes = 0,
        audioToSpeak = "这本词典厚度超过五厘米。"
    ),

    Exercise(
        id = "u144_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Roti jika disimpan lama akan menjadi keras.",
        targetHanzi = "面包 放 久 了 会 硬。",
        targetPinyin = "Miànbāo fàng jiǔ le huì yìng.",
        wordChips = listOf("面包:Miànbāo", "会:huì", "放:fàng", "久:jiǔ", "硬。:yìng.", "了:le"),
        correctAnswer = "面包,放,久,了,会,硬。",
        audioToSpeak = "面包放久了会硬。"
    )
)
