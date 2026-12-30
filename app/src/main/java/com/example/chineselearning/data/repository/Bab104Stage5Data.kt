package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage5Part1Exercises = listOf(
    Exercise(
        id = "u104_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他究竟去哪儿了？",
        targetPinyin = "Tā jiūjìng qù nǎr le?",
        targetTranslation = "Dia sebenarnya pergi ke mana?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "了？:le?", "去:qù", "究竟:jiūjìng", "哪儿:nǎr"),
        correctAnswer = "他,究竟,去,哪儿,了？",
        audioToSpeak = "他究竟去哪儿了？"
    ),
    Exercise(
        id = "u104_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这题并不难。",
        targetPinyin = "Zhè tí bìng bù nán.",
        targetTranslation = "Soal ini sesungguhnya tidak sulit.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("难。:nán.", "并:bìng", "不:bù", "题:tí", "这:Zhè"),
        correctAnswer = "这,题,并,不,难。",
        audioToSpeak = "这题并不难。"
    ),
    Exercise(
        id = "u104_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他究竟去哪儿了？",
        targetPinyin = "Tā jiūjìng qù nǎr le?",
        targetTranslation = "Dia sebenarnya pergi ke mana?",
        sentenceWithBlank = "____ 究竟 去 哪儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了？:le?", "去:qù", "究竟:jiūjìng"),
        correctAnswer = "他,了？",
        audioToSpeak = "他究竟去哪儿了？"
    ),
    Exercise(
        id = "u104_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这题并不难。",
        targetPinyin = "Zhè tí bìng bù nán.",
        targetTranslation = "Soal ini sesungguhnya tidak sulit.",
        sentenceWithBlank = "____ 题 并 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "难。:nán.", "并:bìng", "不:bù"),
        correctAnswer = "这,难。",
        audioToSpeak = "这题并不难。"
    ),
    Exercise(
        id = "u104_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实际上",
        targetPinyin = "shíjìshàng",
        targetTranslation = "Sebenarnya / faktanya",
        correctAnswer = "Sebenarnya / faktanya",
        audioToSpeak = "实际上",
        pictureOptions = listOf(
            PictureOption("u104_s5_p1_opt1_1", "Sebenarnya / faktanya", "", R.drawable.art_log_question, true),
            PictureOption("u104_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u104_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u104_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u104_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "究竟",
        targetPinyin = "jiūjìng",
        targetTranslation = "Sebenarnya / tepatnya",
        correctAnswer = "Sebenarnya / tepatnya",
        audioToSpeak = "究竟",
        pictureOptions = listOf(
            PictureOption("u104_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u104_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u104_s5_p1_opt2_1", "Sebenarnya / tepatnya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u104_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u104_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "并",
        targetPinyin = "bìng",
        targetTranslation = "Sesungguhnya",
        correctAnswer = "Sesungguhnya",
        audioToSpeak = "并",
        pictureOptions = listOf(
            PictureOption("u104_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u104_s5_p1_q3_pc1_opt2", "Sesungguhnya", "", R.drawable.art_weather_snow, true),
            PictureOption("u104_s5_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u104_s5_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u104_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s5_p1_m3_1", "实际上", "shíjìshàng", "Sebenarnya / faktanya"),
            MatchPairItem("u104_s5_p1_m3_2", "究竟", "jiūjìng", "Sebenarnya / tepatnya"),
            MatchPairItem("u104_s5_p1_m3_3", "并", "bìng", "Sesungguhnya")
        )
    ),

    Exercise(
        id = "u104_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebenarnya / faktanya",
        sentenceWithBlank = "实际上 (________)",
        targetHanzi = "实际上",
        targetPinyin = "shíjìshàng",
        correctAnswer = "shijishang",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "实际上"
    ),

    Exercise(
        id = "u104_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebenarnya / tepatnya",
        sentenceWithBlank = "究竟 (________)",
        targetHanzi = "究竟",
        targetPinyin = "jiūjìng",
        correctAnswer = "jiujing",
        keyboardKeys = listOf("j", "i", "u", "n", "g", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "究竟"
    ),

    Exercise(
        id = "u104_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 究竟 去 哪儿 了？",
        targetPinyin = "Tā jiūjìng qù nǎr le?",
        targetTranslation = "Dia sebenarnya pergi ke mana?",
        correctAnswer = "Dia sebenarnya pergi ke mana?",
        audioToSpeak = "他究竟去哪儿了？",
        options = listOf(
            "Dia sebenarnya pergi ke mana?",
            "Jangan hanya bermain, harus belajar juga.",
            "Aku sangat berterima kasih padamu.",
            "Aku sepenuhnya setuju dengan pendapatmu."
        )
    ),

    Exercise(
        id = "u104_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 题 并 不 难。",
        targetPinyin = "Zhè tí bìng bù nán.",
        targetTranslation = "Soal ini sesungguhnya tidak sulit.",
        correctAnswer = "Soal ini sesungguhnya tidak sulit.",
        illustrationRes = 0,
        audioToSpeak = "这题并不难。",
        options = listOf(
            "Soal ini sesungguhnya tidak sulit.",
            "Kelihatannya sulit, sebenarnya sangat sederhana.",
            "Aku sesungguhnya tidak marah padamu.",
            "Inilah persis yang aku inginkan."
        )
    ),

    Exercise(
        id = "u104_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sebenarnya pergi ke mana?",
        targetHanzi = "他 究竟 去 哪儿 了？",
        targetPinyin = "Tā jiūjìng qù nǎr le?",
        wordChips = listOf("他:Tā", "了？:le?", "去:qù", "究竟:jiūjìng", "哪儿:nǎr"),
        correctAnswer = "他,究竟,去,哪儿,了？",
        illustrationRes = 0,
        audioToSpeak = "他究竟去哪儿了？"
    ),

    Exercise(
        id = "u104_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal ini sesungguhnya tidak sulit.",
        targetHanzi = "这 题 并 不 难。",
        targetPinyin = "Zhè tí bìng bù nán.",
        wordChips = listOf("难。:nán.", "并:bìng", "不:bù", "题:tí", "这:Zhè"),
        correctAnswer = "这,题,并,不,难。",
        audioToSpeak = "这题并不难。"
    )
)

val bab104Stage5Part2Exercises = listOf(
    Exercise(
        id = "u104_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "究竟",
        targetPinyin = "jiūjìng",
        targetTranslation = "Sebenarnya / tepatnya",
        correctAnswer = "Sebenarnya / tepatnya",
        audioToSpeak = "究竟",
        pictureOptions = listOf(
            PictureOption("u104_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u104_s5_p2_opt1_1", "Sebenarnya / tepatnya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u104_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u104_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u104_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "并",
        targetPinyin = "bìng",
        targetTranslation = "Sesungguhnya",
        correctAnswer = "Sesungguhnya",
        audioToSpeak = "并",
        pictureOptions = listOf(
            PictureOption("u104_s5_p2_opt2_1", "Sesungguhnya", "", R.drawable.art_weather_snow, true),
            PictureOption("u104_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u104_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u104_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u104_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实际上",
        targetPinyin = "shíjìshàng",
        targetTranslation = "Sebenarnya / faktanya",
        correctAnswer = "Sebenarnya / faktanya",
        audioToSpeak = "实际上",
        pictureOptions = listOf(
            PictureOption("u104_s5_p2_q3_pc1_opt1", "Sebenarnya / faktanya", "", R.drawable.art_log_question, true),
            PictureOption("u104_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u104_s5_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u104_s5_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u104_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s5_p2_m3_1", "实际上", "shíjìshàng", "Sebenarnya / faktanya"),
            MatchPairItem("u104_s5_p2_m3_2", "究竟", "jiūjìng", "Sebenarnya / tepatnya"),
            MatchPairItem("u104_s5_p2_m3_3", "并", "bìng", "Sesungguhnya")
        )
    ),

    Exercise(
        id = "u104_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebenarnya / tepatnya",
        sentenceWithBlank = "究竟 (________)",
        targetHanzi = "究竟",
        targetPinyin = "jiūjìng",
        correctAnswer = "jiujing",
        keyboardKeys = listOf("j", "i", "u", "n", "g", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "究竟"
    ),

    Exercise(
        id = "u104_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sesungguhnya",
        sentenceWithBlank = "并 (________)",
        targetHanzi = "并",
        targetPinyin = "bìng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "并"
    ),

    Exercise(
        id = "u104_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看起来 很难， 实际上 很 简单。",
        targetPinyin = "Kànqǐlái hěnnán, shíjìshàng hěn jiǎndān.",
        targetTranslation = "Kelihatannya sulit, sebenarnya sangat sederhana.",
        correctAnswer = "Kelihatannya sulit, sebenarnya sangat sederhana.",
        audioToSpeak = "看起来很难，实际上很简单。",
        options = listOf(
            "Kelihatannya sulit, sebenarnya sangat sederhana.",
            "Aku sangat berterima kasih padamu.",
            "Aku sepenuhnya setuju dengan pendapatmu.",
            "Seluruh teman sekelas menyukainya."
        )
    ),

    Exercise(
        id = "u104_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 并 没有 生 你的 气。",
        targetPinyin = "Wǒ bìng méiyǒu shēng nǐde qì.",
        targetTranslation = "Aku sesungguhnya tidak marah padamu.",
        correctAnswer = "Aku sesungguhnya tidak marah padamu.",
        illustrationRes = 0,
        audioToSpeak = "我并没有生你的气。",
        options = listOf(
            "Aku sesungguhnya tidak marah padamu.",
            "Kelihatannya sulit, sebenarnya sangat sederhana.",
            "Inilah persis yang aku inginkan.",
            "Pemandangan di sini sangat alami."
        )
    ),

    Exercise(
        id = "u104_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelihatannya sulit, sebenarnya sangat sederhana.",
        targetHanzi = "看起来 很难， 实际上 很 简单。",
        targetPinyin = "Kànqǐlái hěnnán, shíjìshàng hěn jiǎndān.",
        wordChips = listOf("看起来:Kànqǐlái", "实际上:shíjìshàng", "简单。:jiǎndān.", "很难，:hěnnán,", "很:hěn"),
        correctAnswer = "看起来,很难，,实际上,很,简单。",
        illustrationRes = 0,
        audioToSpeak = "看起来很难，实际上很简单。"
    ),

    Exercise(
        id = "u104_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sesungguhnya tidak marah padamu.",
        targetHanzi = "我 并 没有 生 你的 气。",
        targetPinyin = "Wǒ bìng méiyǒu shēng nǐde qì.",
        wordChips = listOf("并:bìng", "我:Wǒ", "生:shēng", "没有:méiyǒu", "你的:nǐde", "气。:qì."),
        correctAnswer = "我,并,没有,生,你的,气。",
        audioToSpeak = "我并没有生你的气。"
    )
)
