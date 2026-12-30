package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab120Stage6Part1Exercises = listOf(
    Exercise(
        id = "u120_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要克服困难。",
        targetPinyin = "Wǒmen yào kèfú kùnnan.",
        targetTranslation = "Kita harus mengatasi kesulitan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "困难。:kùnnan.", "克服:kèfú", "要:yào"),
        correctAnswer = "我们,要,克服,困难。",
        audioToSpeak = "我们要克服困难。"
    ),
    Exercise(
        id = "u120_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经说服了他。",
        targetPinyin = "Wǒ yǐjīng shuōfú le tā.",
        targetTranslation = "Saya sudah berhasil meyakinkannya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("已经:yǐjīng", "我:Wǒ", "他。:tā.", "了:le", "说服:shuōfú"),
        correctAnswer = "我,已经,说服,了,他。",
        audioToSpeak = "我已经说服了他。"
    ),
    Exercise(
        id = "u120_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要克服困难。",
        targetPinyin = "Wǒmen yào kèfú kùnnan.",
        targetTranslation = "Kita harus mengatasi kesulitan.",
        sentenceWithBlank = "____ 要 克服 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "困难。:kùnnan.", "克服:kèfú", "要:yào"),
        correctAnswer = "我们,困难。",
        audioToSpeak = "我们要克服困难。"
    ),
    Exercise(
        id = "u120_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经说服了他。",
        targetPinyin = "Wǒ yǐjīng shuōfú le tā.",
        targetTranslation = "Saya sudah berhasil meyakinkannya.",
        sentenceWithBlank = "____ 已经 说服 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "他。:tā.", "已经:yǐjīng", "了:le"),
        correctAnswer = "我,他。",
        audioToSpeak = "我已经说服了他。"
    ),
    Exercise(
        id = "u120_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形容",
        targetPinyin = "xíngróng",
        targetTranslation = "Menggambarkan",
        correctAnswer = "Menggambarkan",
        audioToSpeak = "形容",
        pictureOptions = listOf(
            PictureOption("u120_s6_p1_opt1_1", "Menggambarkan", "", R.drawable.art_body_face, true),
            PictureOption("u120_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u120_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u120_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u120_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说服",
        targetPinyin = "shuōfú",
        targetTranslation = "Membujuk / meyakinkan",
        correctAnswer = "Membujuk / meyakinkan",
        audioToSpeak = "说服",
        pictureOptions = listOf(
            PictureOption("u120_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u120_s6_p1_opt2_1", "Membujuk / meyakinkan", "", R.drawable.art_action_drink, true),
            PictureOption("u120_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u120_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u120_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "克服",
        targetPinyin = "kèfú",
        targetTranslation = "Mengatasi",
        correctAnswer = "Mengatasi",
        audioToSpeak = "克服",
        pictureOptions = listOf(
            PictureOption("u120_s6_p1_q3_pc1_opt1", "Mengatasi", "", R.drawable.art_action_drink, true),
            PictureOption("u120_s6_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u120_s6_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u120_s6_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u120_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s6_p1_m3_1", "形容", "xíngróng", "Menggambarkan"),
            MatchPairItem("u120_s6_p1_m3_2", "说服", "shuōfú", "Membujuk / meyakinkan"),
            MatchPairItem("u120_s6_p1_m3_3", "克服", "kèfú", "Mengatasi")
        )
    ),

    Exercise(
        id = "u120_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggambarkan",
        sentenceWithBlank = "形容 (________)",
        targetHanzi = "形容",
        targetPinyin = "xíngróng",
        correctAnswer = "xingrong",
        keyboardKeys = listOf("x", "i", "n", "g", "r", "o", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "形容"
    ),

    Exercise(
        id = "u120_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membujuk / meyakinkan",
        sentenceWithBlank = "说服 (________)",
        targetHanzi = "说服",
        targetPinyin = "shuōfú",
        correctAnswer = "shuofu",
        keyboardKeys = listOf("s", "h", "u", "o", "f", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "说服"
    ),

    Exercise(
        id = "u120_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 克服 困难。",
        targetPinyin = "Wǒmen yào kèfú kùnnan.",
        targetTranslation = "Kita harus mengatasi kesulitan.",
        correctAnswer = "Kita harus mengatasi kesulitan.",
        audioToSpeak = "我们要克服困难。",
        options = listOf(
            "Kita harus mengatasi kesulitan.",
            "Luas kamar ini sangat besar.",
            "Layar ponsel menampilkan bahwa hari ini akan hujan.",
            "Seberapa besar luas taman ini?"
        )
    ),

    Exercise(
        id = "u120_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 已经 说服 了 他。",
        targetPinyin = "Wǒ yǐjīng shuōfú le tā.",
        targetTranslation = "Saya sudah berhasil meyakinkannya.",
        correctAnswer = "Saya sudah berhasil meyakinkannya.",
        illustrationRes = 0,
        audioToSpeak = "我已经说服了他。",
        options = listOf(
            "Saya sudah berhasil meyakinkannya.",
            "Kita harus mengatasi kesulitan.",
            "Pemandangan di sini begitu indah hingga tak terlukiskan.",
            "Asalkan berusaha pasti bisa mengatasi masalah ini."
        )
    ),

    Exercise(
        id = "u120_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mengatasi kesulitan.",
        targetHanzi = "我们 要 克服 困难。",
        targetPinyin = "Wǒmen yào kèfú kùnnan.",
        wordChips = listOf("我们:Wǒmen", "困难。:kùnnan.", "克服:kèfú", "要:yào"),
        correctAnswer = "我们,要,克服,困难。",
        illustrationRes = 0,
        audioToSpeak = "我们要克服困难。"
    ),

    Exercise(
        id = "u120_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah berhasil meyakinkannya.",
        targetHanzi = "我 已经 说服 了 他。",
        targetPinyin = "Wǒ yǐjīng shuōfú le tā.",
        wordChips = listOf("已经:yǐjīng", "我:Wǒ", "他。:tā.", "了:le", "说服:shuōfú"),
        correctAnswer = "我,已经,说服,了,他。",
        audioToSpeak = "我已经说服了他。"
    )
)

val bab120Stage6Part2Exercises = listOf(
    Exercise(
        id = "u120_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说服",
        targetPinyin = "shuōfú",
        targetTranslation = "Membujuk / meyakinkan",
        correctAnswer = "Membujuk / meyakinkan",
        audioToSpeak = "说服",
        pictureOptions = listOf(
            PictureOption("u120_s6_p2_opt1_1", "Membujuk / meyakinkan", "", R.drawable.art_action_drink, true),
            PictureOption("u120_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u120_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u120_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u120_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "克服",
        targetPinyin = "kèfú",
        targetTranslation = "Mengatasi",
        correctAnswer = "Mengatasi",
        audioToSpeak = "克服",
        pictureOptions = listOf(
            PictureOption("u120_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u120_s6_p2_opt2_1", "Mengatasi", "", R.drawable.art_action_drink, true),
            PictureOption("u120_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u120_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u120_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形容",
        targetPinyin = "xíngróng",
        targetTranslation = "Menggambarkan",
        correctAnswer = "Menggambarkan",
        audioToSpeak = "形容",
        pictureOptions = listOf(
            PictureOption("u120_s6_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u120_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u120_s6_p2_q3_pc1_opt4", "Menggambarkan", "", R.drawable.art_body_face, true),
            PictureOption("u120_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u120_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s6_p2_m3_1", "形容", "xíngróng", "Menggambarkan"),
            MatchPairItem("u120_s6_p2_m3_2", "说服", "shuōfú", "Membujuk / meyakinkan"),
            MatchPairItem("u120_s6_p2_m3_3", "克服", "kèfú", "Mengatasi")
        )
    ),

    Exercise(
        id = "u120_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membujuk / meyakinkan",
        sentenceWithBlank = "说服 (________)",
        targetHanzi = "说服",
        targetPinyin = "shuōfú",
        correctAnswer = "shuofu",
        keyboardKeys = listOf("s", "h", "u", "o", "f", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "说服"
    ),

    Exercise(
        id = "u120_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengatasi",
        sentenceWithBlank = "克服 (________)",
        targetHanzi = "克服",
        targetPinyin = "kèfú",
        correctAnswer = "kefu",
        keyboardKeys = listOf("k", "e", "f", "u", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "克服"
    ),

    Exercise(
        id = "u120_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 风景 美得 无法 形容。",
        targetPinyin = "Zhèlǐ de fēngjǐng měide wúfǎ xíngróng.",
        targetTranslation = "Pemandangan di sini begitu indah hingga tak terlukiskan.",
        correctAnswer = "Pemandangan di sini begitu indah hingga tak terlukiskan.",
        audioToSpeak = "这里的风景美得无法形容。",
        options = listOf(
            "Pemandangan di sini begitu indah hingga tak terlukiskan.",
            "Layar ponsel menampilkan bahwa hari ini akan hujan.",
            "Seberapa besar luas taman ini?",
            "Kakek bisa menulis menggunakan kuas kaligrafi."
        )
    ),

    Exercise(
        id = "u120_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 努力 就能 克服 这个 问题。",
        targetPinyin = "Zhǐyào nǔlì jiùnéng kèfú zhège wèntí.",
        targetTranslation = "Asalkan berusaha pasti bisa mengatasi masalah ini.",
        correctAnswer = "Asalkan berusaha pasti bisa mengatasi masalah ini.",
        illustrationRes = 0,
        audioToSpeak = "只要努力就能克服这个问题。",
        options = listOf(
            "Asalkan berusaha pasti bisa mengatasi masalah ini.",
            "Saya sudah berhasil meyakinkannya.",
            "Pemandangan di sini begitu indah hingga tak terlukiskan.",
            "Anak laki-laki kecil ini sangat nakal."
        )
    ),

    Exercise(
        id = "u120_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan di sini begitu indah hingga tak terlukiskan.",
        targetHanzi = "这里 的 风景 美得 无法 形容。",
        targetPinyin = "Zhèlǐ de fēngjǐng měide wúfǎ xíngróng.",
        wordChips = listOf("的:de", "美得:měide", "形容。:xíngróng.", "无法:wúfǎ", "风景:fēngjǐng", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,风景,美得,无法,形容。",
        illustrationRes = 0,
        audioToSpeak = "这里的风景美得无法形容。"
    ),

    Exercise(
        id = "u120_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan berusaha pasti bisa mengatasi masalah ini.",
        targetHanzi = "只要 努力 就能 克服 这个 问题。",
        targetPinyin = "Zhǐyào nǔlì jiùnéng kèfú zhège wèntí.",
        wordChips = listOf("克服:kèfú", "这个:zhège", "努力:nǔlì", "只要:Zhǐyào", "就能:jiùnéng", "问题。:wèntí."),
        correctAnswer = "只要,努力,就能,克服,这个,问题。",
        audioToSpeak = "只要努力就能克服这个问题。"
    )
)
