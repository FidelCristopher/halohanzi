package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab118Stage1Part1Exercises = listOf(
    Exercise(
        id = "u118_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多吃蔬菜对身体好。",
        targetPinyin = "Duō chī shūcài duì shēntǐhǎo.",
        targetTranslation = "Banyak makan sayuran baik untuk tubuh.",
        dialogueSpeakerText = "我喜欢吃煮玉米。",
        dialogueSpeakerPinyin = "Wǒ xǐhuan chī zhǔ yùmǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("吃:chī", "多:Duō", "身体好。:shēntǐhǎo.", "蔬菜:shūcài", "对:duì"),
        correctAnswer = "多,吃,蔬菜,对,身体好。",
        audioToSpeak = "多吃蔬菜对身体好。"
    ),
    Exercise(
        id = "u118_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢吃煮玉米。",
        targetPinyin = "Wǒ xǐhuan chī zhǔ yùmǐ.",
        targetTranslation = "Saya suka makan jagung rebus.",
        dialogueSpeakerText = "多吃蔬菜对身体好。",
        dialogueSpeakerPinyin = "Duō chī shūcài duì shēntǐhǎo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "吃:chī", "玉米。:yùmǐ.", "喜欢:xǐhuan", "煮:zhǔ"),
        correctAnswer = "我,喜欢,吃,煮,玉米。",
        audioToSpeak = "我喜欢吃煮玉米。"
    ),
    Exercise(
        id = "u118_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多吃蔬菜对身体好。",
        targetPinyin = "Duō chī shūcài duì shēntǐhǎo.",
        targetTranslation = "Banyak makan sayuran baik untuk tubuh.",
        sentenceWithBlank = "____ 吃 蔬菜 对 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "身体好。:shēntǐhǎo.", "吃:chī", "蔬菜:shūcài"),
        correctAnswer = "多,身体好。",
        audioToSpeak = "多吃蔬菜对身体好。"
    ),
    Exercise(
        id = "u118_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢吃煮玉米。",
        targetPinyin = "Wǒ xǐhuan chī zhǔ yùmǐ.",
        targetTranslation = "Saya suka makan jagung rebus.",
        sentenceWithBlank = "____ 喜欢 吃 煮 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "玉米。:yùmǐ.", "吃:chī", "喜欢:xǐhuan"),
        correctAnswer = "我,玉米。",
        audioToSpeak = "我喜欢吃煮玉米。"
    ),
    Exercise(
        id = "u118_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蔬菜",
        targetPinyin = "shūcài",
        targetTranslation = "Sayuran",
        correctAnswer = "Sayuran",
        audioToSpeak = "蔬菜",
        pictureOptions = listOf(
            PictureOption("u118_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u118_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u118_s1_p1_opt1_1", "Sayuran", "", R.drawable.art_food_restaurant, true),
            PictureOption("u118_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u118_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土豆",
        targetPinyin = "tǔdòu",
        targetTranslation = "Kentang",
        correctAnswer = "Kentang",
        audioToSpeak = "土豆",
        pictureOptions = listOf(
            PictureOption("u118_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u118_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u118_s1_p1_opt2_1", "Kentang", "", R.drawable.art_nature_flower, true),
            PictureOption("u118_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u118_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玉米",
        targetPinyin = "yùmǐ",
        targetTranslation = "Jagung",
        correctAnswer = "Jagung",
        audioToSpeak = "玉米",
        pictureOptions = listOf(
            PictureOption("u118_s1_p1_q3_pc1_opt4", "Jagung", "", R.drawable.art_food_rice, true),
            PictureOption("u118_s1_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u118_s1_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s1_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u118_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s1_p1_m3_1", "蔬菜", "shūcài", "Sayuran"),
            MatchPairItem("u118_s1_p1_m3_2", "土豆", "tǔdòu", "Kentang"),
            MatchPairItem("u118_s1_p1_m3_3", "玉米", "yùmǐ", "Jagung")
        )
    ),

    Exercise(
        id = "u118_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sayuran",
        sentenceWithBlank = "蔬菜 (________)",
        targetHanzi = "蔬菜",
        targetPinyin = "shūcài",
        correctAnswer = "shucai",
        keyboardKeys = listOf("s", "h", "u", "c", "a", "i", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "蔬菜"
    ),

    Exercise(
        id = "u118_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kentang",
        sentenceWithBlank = "土豆 (________)",
        targetHanzi = "土豆",
        targetPinyin = "tǔdòu",
        correctAnswer = "tudou",
        keyboardKeys = listOf("t", "u", "d", "o", "a", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "土豆"
    ),

    Exercise(
        id = "u118_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 吃 蔬菜 对 身体好。",
        targetPinyin = "Duō chī shūcài duì shēntǐhǎo.",
        targetTranslation = "Banyak makan sayuran baik untuk tubuh.",
        correctAnswer = "Banyak makan sayuran baik untuk tubuh.",
        audioToSpeak = "多吃蔬菜对身体好。",
        options = listOf(
            "Banyak makan sayuran baik untuk tubuh.",
            "Di rumah sudah tidak ada beras.",
            "Di atas pohon penuh dengan buah.",
            "Setiap hari kami makan nasi dari beras."
        )
    ),

    Exercise(
        id = "u118_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 喜欢 吃 煮 玉米。",
        targetPinyin = "Wǒ xǐhuan chī zhǔ yùmǐ.",
        targetTranslation = "Saya suka makan jagung rebus.",
        correctAnswer = "Saya suka makan jagung rebus.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢吃煮玉米。",
        options = listOf(
            "Saya suka makan jagung rebus.",
            "Setiap hari kami makan nasi dari beras.",
            "Musim gugur adalah musim yang baik untuk memanen buah.",
            "Pagi hari saya minum susu kedelai hangat."
        )
    ),

    Exercise(
        id = "u118_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak makan sayuran baik untuk tubuh.",
        targetHanzi = "多 吃 蔬菜 对 身体好。",
        targetPinyin = "Duō chī shūcài duì shēntǐhǎo.",
        wordChips = listOf("吃:chī", "多:Duō", "身体好。:shēntǐhǎo.", "蔬菜:shūcài", "对:duì"),
        correctAnswer = "多,吃,蔬菜,对,身体好。",
        illustrationRes = 0,
        audioToSpeak = "多吃蔬菜对身体好。"
    ),

    Exercise(
        id = "u118_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka makan jagung rebus.",
        targetHanzi = "我 喜欢 吃 煮 玉米。",
        targetPinyin = "Wǒ xǐhuan chī zhǔ yùmǐ.",
        wordChips = listOf("我:Wǒ", "吃:chī", "玉米。:yùmǐ.", "喜欢:xǐhuan", "煮:zhǔ"),
        correctAnswer = "我,喜欢,吃,煮,玉米。",
        audioToSpeak = "我喜欢吃煮玉米。"
    )
)

val bab118Stage1Part2Exercises = listOf(
    Exercise(
        id = "u118_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土豆",
        targetPinyin = "tǔdòu",
        targetTranslation = "Kentang",
        correctAnswer = "Kentang",
        audioToSpeak = "土豆",
        pictureOptions = listOf(
            PictureOption("u118_s1_p2_opt1_1", "Kentang", "", R.drawable.art_nature_flower, true),
            PictureOption("u118_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u118_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u118_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u118_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玉米",
        targetPinyin = "yùmǐ",
        targetTranslation = "Jagung",
        correctAnswer = "Jagung",
        audioToSpeak = "玉米",
        pictureOptions = listOf(
            PictureOption("u118_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s1_p2_opt2_1", "Jagung", "", R.drawable.art_food_rice, true),
            PictureOption("u118_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u118_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u118_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蔬菜",
        targetPinyin = "shūcài",
        targetTranslation = "Sayuran",
        correctAnswer = "Sayuran",
        audioToSpeak = "蔬菜",
        pictureOptions = listOf(
            PictureOption("u118_s1_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u118_s1_p2_q3_pc1_opt3", "Sayuran", "", R.drawable.art_food_restaurant, true),
            PictureOption("u118_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u118_s1_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u118_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s1_p2_m3_1", "蔬菜", "shūcài", "Sayuran"),
            MatchPairItem("u118_s1_p2_m3_2", "土豆", "tǔdòu", "Kentang"),
            MatchPairItem("u118_s1_p2_m3_3", "玉米", "yùmǐ", "Jagung")
        )
    ),

    Exercise(
        id = "u118_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kentang",
        sentenceWithBlank = "土豆 (________)",
        targetHanzi = "土豆",
        targetPinyin = "tǔdòu",
        correctAnswer = "tudou",
        keyboardKeys = listOf("t", "u", "d", "o", "a", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "土豆"
    ),

    Exercise(
        id = "u118_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jagung",
        sentenceWithBlank = "玉米 (________)",
        targetHanzi = "玉米",
        targetPinyin = "yùmǐ",
        correctAnswer = "yumi",
        keyboardKeys = listOf("y", "u", "m", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "玉米"
    ),

    Exercise(
        id = "u118_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 在 市场 买了 新鲜 土豆。",
        targetPinyin = "Māma zài shìchǎng mǎile xīnxiān tǔdòu.",
        targetTranslation = "Ibu membeli kentang segar di pasar.",
        correctAnswer = "Ibu membeli kentang segar di pasar.",
        audioToSpeak = "妈妈在市场买了新鲜土豆。",
        options = listOf(
            "Ibu membeli kentang segar di pasar.",
            "Di atas pohon penuh dengan buah.",
            "Setiap hari kami makan nasi dari beras.",
            "Musim gugur adalah musim yang baik untuk memanen buah."
        )
    ),

    Exercise(
        id = "u118_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里的 蔬菜 又 便宜 又 新鲜。",
        targetPinyin = "Zhèlǐde shūcài yòu piányi yòu xīnxiān.",
        targetTranslation = "Sayuran di sini murah dan juga segar.",
        correctAnswer = "Sayuran di sini murah dan juga segar.",
        illustrationRes = 0,
        audioToSpeak = "这里的蔬菜又便宜又新鲜。",
        options = listOf(
            "Sayuran di sini murah dan juga segar.",
            "Musim gugur adalah musim yang baik untuk memanen buah.",
            "Pagi hari saya minum susu kedelai hangat.",
            "Sepiring tahu ini sangat enak."
        )
    ),

    Exercise(
        id = "u118_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membeli kentang segar di pasar.",
        targetHanzi = "妈妈 在 市场 买了 新鲜 土豆。",
        targetPinyin = "Māma zài shìchǎng mǎile xīnxiān tǔdòu.",
        wordChips = listOf("买了:mǎile", "在:zài", "土豆。:tǔdòu.", "妈妈:Māma", "市场:shìchǎng", "新鲜:xīnxiān"),
        correctAnswer = "妈妈,在,市场,买了,新鲜,土豆。",
        illustrationRes = 0,
        audioToSpeak = "妈妈在市场买了新鲜土豆。"
    ),

    Exercise(
        id = "u118_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sayuran di sini murah dan juga segar.",
        targetHanzi = "这里的 蔬菜 又 便宜 又 新鲜。",
        targetPinyin = "Zhèlǐde shūcài yòu piányi yòu xīnxiān.",
        wordChips = listOf("又:yòu", "又:yòu", "便宜:piányi", "新鲜。:xīnxiān.", "这里的:Zhèlǐde", "蔬菜:shūcài"),
        correctAnswer = "这里的,蔬菜,又,便宜,又,新鲜。",
        audioToSpeak = "这里的蔬菜又便宜又新鲜。"
    )
)
