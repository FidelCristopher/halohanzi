package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab138Stage5Part1Exercises = listOf(
    Exercise(
        id = "u138_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里如此美丽。",
        targetPinyin = "Zhèlǐ rúcǐ měilì.",
        targetTranslation = "Di sini begitu indah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("美丽。:měilì.", "如此:rúcǐ", "这里:Zhèlǐ"),
        correctAnswer = "这里,如此,美丽。",
        audioToSpeak = "这里如此美丽。"
    ),
    Exercise(
        id = "u138_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我随后就来。",
        targetPinyin = "Wǒ suíhòu jiù lái.",
        targetTranslation = "Saya segera datang setelah ini.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("来。:lái.", "就:jiù", "随后:suíhòu", "我:Wǒ"),
        correctAnswer = "我,随后,就,来。",
        audioToSpeak = "我随后就来。"
    ),
    Exercise(
        id = "u138_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里如此美丽。",
        targetPinyin = "Zhèlǐ rúcǐ měilì.",
        targetTranslation = "Di sini begitu indah.",
        sentenceWithBlank = "____ 如此 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "美丽。:měilì.", "如此:rúcǐ", "来。:lái."),
        correctAnswer = "这里,美丽。",
        audioToSpeak = "这里如此美丽。"
    ),
    Exercise(
        id = "u138_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我随后就来。",
        targetPinyin = "Wǒ suíhòu jiù lái.",
        targetTranslation = "Saya segera datang setelah ini.",
        sentenceWithBlank = "____ 随后 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "来。:lái.", "就:jiù", "随后:suíhòu"),
        correctAnswer = "我,来。",
        audioToSpeak = "我随后就来。"
    ),
    Exercise(
        id = "u138_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如此",
        targetPinyin = "rúcǐ",
        targetTranslation = "begitu, demikian",
        correctAnswer = "begitu, demikian",
        audioToSpeak = "如此",
        pictureOptions = listOf(
            PictureOption("u138_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u138_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u138_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u138_s5_p1_opt1_1", "begitu, demikian", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u138_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随后",
        targetPinyin = "suíhòu",
        targetTranslation = "kemudian, tak lama kemudian",
        correctAnswer = "kemudian, tak lama kemudian",
        audioToSpeak = "随后",
        pictureOptions = listOf(
            PictureOption("u138_s5_p1_opt2_1", "kemudian, tak lama kemudian", "", R.drawable.art_edu_notebook, true),
            PictureOption("u138_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u138_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u138_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u138_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陌生",
        targetPinyin = "mòshēng",
        targetTranslation = "asing, tidak dikenal",
        correctAnswer = "asing, tidak dikenal",
        audioToSpeak = "陌生",
        pictureOptions = listOf(
            PictureOption("u138_s5_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u138_s5_p1_q3_pc1_opt1", "asing, tidak dikenal", "", R.drawable.art_person_murid, true),
            PictureOption("u138_s5_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u138_s5_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u138_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s5_p1_m3_1", "如此", "rúcǐ", "begitu, demikian"),
            MatchPairItem("u138_s5_p1_m3_2", "随后", "suíhòu", "kemudian, tak lama kemudian"),
            MatchPairItem("u138_s5_p1_m3_3", "陌生", "mòshēng", "asing, tidak dikenal")
        )
    ),

    Exercise(
        id = "u138_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "begitu, demikian",
        sentenceWithBlank = "如此 (________)",
        targetHanzi = "如此",
        targetPinyin = "rúcǐ",
        correctAnswer = "ruci",
        keyboardKeys = listOf("r", "u", "c", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "如此"
    ),

    Exercise(
        id = "u138_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian, tak lama kemudian",
        sentenceWithBlank = "随后 (________)",
        targetHanzi = "随后",
        targetPinyin = "suíhòu",
        correctAnswer = "suihou",
        keyboardKeys = listOf("s", "u", "i", "h", "o", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "随后"
    ),

    Exercise(
        id = "u138_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 如此 美丽。",
        targetPinyin = "Zhèlǐ rúcǐ měilì.",
        targetTranslation = "Di sini begitu indah.",
        correctAnswer = "Di sini begitu indah.",
        audioToSpeak = "这里如此美丽。",
        options = listOf(
            "Di sini begitu indah.",
            "Dia membuat sebuah kursi dari kayu.",
            "Jenis buah sangat banyak.",
            "Saya sama sekali tidak tahu."
        )
    ),

    Exercise(
        id = "u138_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 随后 就 来。",
        targetPinyin = "Wǒ suíhòu jiù lái.",
        targetTranslation = "Saya segera datang setelah ini.",
        correctAnswer = "Saya segera datang setelah ini.",
        illustrationRes = 0,
        audioToSpeak = "我随后就来。",
        options = listOf(
            "Saya segera datang setelah ini.",
            "Kota ini sangat asing bagi saya.",
            "Guru berbicara dulu, lalu semua orang menjawab.",
            "Dia sangat puas."
        )
    ),

    Exercise(
        id = "u138_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini begitu indah.",
        targetHanzi = "这里 如此 美丽。",
        targetPinyin = "Zhèlǐ rúcǐ měilì.",
        wordChips = listOf("美丽。:měilì.", "如此:rúcǐ", "这里:Zhèlǐ"),
        correctAnswer = "这里,如此,美丽。",
        illustrationRes = 0,
        audioToSpeak = "这里如此美丽。"
    ),

    Exercise(
        id = "u138_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya segera datang setelah ini.",
        targetHanzi = "我 随后 就 来。",
        targetPinyin = "Wǒ suíhòu jiù lái.",
        wordChips = listOf("来。:lái.", "就:jiù", "随后:suíhòu", "我:Wǒ"),
        correctAnswer = "我,随后,就,来。",
        audioToSpeak = "我随后就来。"
    )
)

val bab138Stage5Part2Exercises = listOf(
    Exercise(
        id = "u138_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随后",
        targetPinyin = "suíhòu",
        targetTranslation = "kemudian, tak lama kemudian",
        correctAnswer = "kemudian, tak lama kemudian",
        audioToSpeak = "随后",
        pictureOptions = listOf(
            PictureOption("u138_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u138_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u138_s5_p2_opt1_1", "kemudian, tak lama kemudian", "", R.drawable.art_edu_school, true),
            PictureOption("u138_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u138_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陌生",
        targetPinyin = "mòshēng",
        targetTranslation = "asing, tidak dikenal",
        correctAnswer = "asing, tidak dikenal",
        audioToSpeak = "陌生",
        pictureOptions = listOf(
            PictureOption("u138_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u138_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u138_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u138_s5_p2_opt2_1", "asing, tidak dikenal", "", R.drawable.art_person_murid, true)
        )
    ),

    Exercise(
        id = "u138_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如此",
        targetPinyin = "rúcǐ",
        targetTranslation = "begitu, demikian",
        correctAnswer = "begitu, demikian",
        audioToSpeak = "如此",
        pictureOptions = listOf(
            PictureOption("u138_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u138_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u138_s5_p2_q3_pc1_opt2", "begitu, demikian", "", R.drawable.art_food_noodles, true),
            PictureOption("u138_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u138_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s5_p2_m3_1", "如此", "rúcǐ", "begitu, demikian"),
            MatchPairItem("u138_s5_p2_m3_2", "随后", "suíhòu", "kemudian, tak lama kemudian"),
            MatchPairItem("u138_s5_p2_m3_3", "陌生", "mòshēng", "asing, tidak dikenal")
        )
    ),

    Exercise(
        id = "u138_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian, tak lama kemudian",
        sentenceWithBlank = "随后 (________)",
        targetHanzi = "随后",
        targetPinyin = "suíhòu",
        correctAnswer = "suihou",
        keyboardKeys = listOf("s", "u", "i", "h", "o", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "随后"
    ),

    Exercise(
        id = "u138_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asing, tidak dikenal",
        sentenceWithBlank = "陌生 (________)",
        targetHanzi = "陌生",
        targetPinyin = "mòshēng",
        correctAnswer = "mosheng",
        keyboardKeys = listOf("m", "o", "s", "h", "e", "n", "g", "a", "i", "u", "t", "l"),
        audioToSpeak = "陌生"
    ),

    Exercise(
        id = "u138_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 城市 对 我 很 陌生。",
        targetPinyin = "Zhège chéngshì duì wǒ hěn mòshēng.",
        targetTranslation = "Kota ini sangat asing bagi saya.",
        correctAnswer = "Kota ini sangat asing bagi saya.",
        audioToSpeak = "这个城市对我很陌生。",
        options = listOf(
            "Kota ini sangat asing bagi saya.",
            "Jenis buah sangat banyak.",
            "Saya sama sekali tidak tahu.",
            "Apel varietas ini sangat manis."
        )
    ),

    Exercise(
        id = "u138_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 先 说话 大家 随后 回答。",
        targetPinyin = "Lǎoshī xiān shuōhuà dàjiā suíhòu huídá.",
        targetTranslation = "Guru berbicara dulu, lalu semua orang menjawab.",
        correctAnswer = "Guru berbicara dulu, lalu semua orang menjawab.",
        illustrationRes = 0,
        audioToSpeak = "老师先说话大家随后回答。",
        options = listOf(
            "Guru berbicara dulu, lalu semua orang menjawab.",
            "Kota ini sangat asing bagi saya.",
            "Dia sangat puas.",
            "Kami menyumbangkan buku."
        )
    ),

    Exercise(
        id = "u138_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini sangat asing bagi saya.",
        targetHanzi = "这个 城市 对 我 很 陌生。",
        targetPinyin = "Zhège chéngshì duì wǒ hěn mòshēng.",
        wordChips = listOf("我:wǒ", "很:hěn", "城市:chéngshì", "这个:Zhège", "陌生。:mòshēng.", "对:duì"),
        correctAnswer = "这个,城市,对,我,很,陌生。",
        illustrationRes = 0,
        audioToSpeak = "这个城市对我很陌生。"
    ),

    Exercise(
        id = "u138_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru berbicara dulu, lalu semua orang menjawab.",
        targetHanzi = "老师 先 说话 大家 随后 回答。",
        targetPinyin = "Lǎoshī xiān shuōhuà dàjiā suíhòu huídá.",
        wordChips = listOf("回答。:huídá.", "说话:shuōhuà", "老师:Lǎoshī", "大家:dàjiā", "先:xiān", "随后:suíhòu"),
        correctAnswer = "老师,先,说话,大家,随后,回答。",
        audioToSpeak = "老师先说话大家随后回答。"
    )
)
