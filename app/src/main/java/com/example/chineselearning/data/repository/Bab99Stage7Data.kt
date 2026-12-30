package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage7Part1Exercises = listOf(
    Exercise(
        id = "u99_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这葡萄很甜。",
        targetPinyin = "Zhè pútao hěn tián.",
        targetTranslation = "Anggur ini sangat manis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("葡萄:pútao", "这:Zhè", "甜。:tián.", "很:hěn"),
        correctAnswer = "这,葡萄,很,甜。",
        audioToSpeak = "这葡萄很甜。"
    ),
    Exercise(
        id = "u99_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "此路不通。",
        targetPinyin = "Cǐ lù bù tōng.",
        targetTranslation = "Jalan ini buntu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("通。:tōng.", "路:lù", "此:Cǐ", "不:bù"),
        correctAnswer = "此,路,不,通。",
        audioToSpeak = "此路不通。"
    ),
    Exercise(
        id = "u99_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这葡萄很甜。",
        targetPinyin = "Zhè pútao hěn tián.",
        targetTranslation = "Anggur ini sangat manis.",
        sentenceWithBlank = "____ 葡萄 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "甜。:tián.", "葡萄:pútao", "很:hěn"),
        correctAnswer = "这,甜。",
        audioToSpeak = "这葡萄很甜。"
    ),
    Exercise(
        id = "u99_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "此路不通。",
        targetPinyin = "Cǐ lù bù tōng.",
        targetTranslation = "Jalan ini buntu.",
        sentenceWithBlank = "____ 路 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("此:Cǐ", "通。:tōng.", "路:lù", "不:bù"),
        correctAnswer = "此,通。",
        audioToSpeak = "此路不通。"
    ),
    Exercise(
        id = "u99_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此",
        targetPinyin = "cǐ",
        targetTranslation = "Ini",
        correctAnswer = "Ini",
        audioToSpeak = "此",
        pictureOptions = listOf(
            PictureOption("u99_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u99_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s7_p1_opt1_1", "Ini", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u99_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "葡萄",
        targetPinyin = "pútao",
        targetTranslation = "Anggur",
        correctAnswer = "Anggur",
        audioToSpeak = "葡萄",
        pictureOptions = listOf(
            PictureOption("u99_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u99_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u99_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u99_s7_p1_opt2_1", "Anggur", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u99_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s7_p1_m3_1", "此", "cǐ", "Ini"),
            MatchPairItem("u99_s7_p1_m3_2", "葡萄", "pútao", "Anggur")
        )
    ),

    Exercise(
        id = "u99_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ini",
        sentenceWithBlank = "此 (________)",
        targetHanzi = "此",
        targetPinyin = "cǐ",
        correctAnswer = "ci",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "此"
    ),

    Exercise(
        id = "u99_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Anggur",
        sentenceWithBlank = "葡萄 (________)",
        targetHanzi = "葡萄",
        targetPinyin = "pútao",
        correctAnswer = "putao",
        keyboardKeys = listOf("p", "u", "t", "a", "o", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "葡萄"
    ),

    Exercise(
        id = "u99_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 葡萄 很 甜。",
        targetPinyin = "Zhè pútao hěn tián.",
        targetTranslation = "Anggur ini sangat manis.",
        correctAnswer = "Anggur ini sangat manis.",
        audioToSpeak = "这葡萄很甜。",
        options = listOf(
            "Anggur ini sangat manis.",
            "Aku belum pernah makan masakan ini sebelumnya.",
            "Waktunya sudah tidak cukup.",
            "Cepat jalan, nanti tidak sempat!"
        )
    ),

    Exercise(
        id = "u99_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "此 路 不 通。",
        targetPinyin = "Cǐ lù bù tōng.",
        targetTranslation = "Jalan ini buntu.",
        correctAnswer = "Jalan ini buntu.",
        illustrationRes = 0,
        audioToSpeak = "此路不通。",
        options = listOf(
            "Jalan ini buntu.",
            "Dengan bantuanmu, pekerjaan jadi semakin lancar.",
            "Anggur ini sangat manis.",
            "Ibu membeli banyak anggur manis."
        )
    ),

    Exercise(
        id = "u99_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anggur ini sangat manis.",
        targetHanzi = "这 葡萄 很 甜。",
        targetPinyin = "Zhè pútao hěn tián.",
        wordChips = listOf("葡萄:pútao", "这:Zhè", "甜。:tián.", "很:hěn"),
        correctAnswer = "这,葡萄,很,甜。",
        illustrationRes = 0,
        audioToSpeak = "这葡萄很甜。"
    ),

    Exercise(
        id = "u99_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan ini buntu.",
        targetHanzi = "此 路 不 通。",
        targetPinyin = "Cǐ lù bù tōng.",
        wordChips = listOf("通。:tōng.", "路:lù", "此:Cǐ", "不:bù"),
        correctAnswer = "此,路,不,通。",
        audioToSpeak = "此路不通。"
    )
)

val bab99Stage7Part2Exercises = listOf(
    Exercise(
        id = "u99_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "葡萄",
        targetPinyin = "pútao",
        targetTranslation = "Anggur",
        correctAnswer = "Anggur",
        audioToSpeak = "葡萄",
        pictureOptions = listOf(
            PictureOption("u99_s7_p2_opt1_1", "Anggur", "", R.drawable.art_edu_classroom, true),
            PictureOption("u99_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u99_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u99_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u99_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此",
        targetPinyin = "cǐ",
        targetTranslation = "Ini",
        correctAnswer = "Ini",
        audioToSpeak = "此",
        pictureOptions = listOf(
            PictureOption("u99_s7_p2_q2_pc1_opt3", "Ini", "", R.drawable.art_edu_notebook, true),
            PictureOption("u99_s7_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s7_p2_q2_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u99_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s7_p2_m2_1", "此", "cǐ", "Ini"),
            MatchPairItem("u99_s7_p2_m2_2", "葡萄", "pútao", "Anggur")
        )
    ),

    Exercise(
        id = "u99_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Anggur",
        sentenceWithBlank = "葡萄 (________)",
        targetHanzi = "葡萄",
        targetPinyin = "pútao",
        correctAnswer = "putao",
        keyboardKeys = listOf("p", "u", "t", "a", "o", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "葡萄"
    ),

    Exercise(
        id = "u99_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 买 了 很多 甜 葡萄。",
        targetPinyin = "Māma mǎi le hěnduō tián pútao.",
        targetTranslation = "Ibu membeli banyak anggur manis.",
        correctAnswer = "Ibu membeli banyak anggur manis.",
        audioToSpeak = "妈妈买了很多甜葡萄。",
        options = listOf(
            "Ibu membeli banyak anggur manis.",
            "Waktunya sudah tidak cukup.",
            "Cepat jalan, nanti tidak sempat!",
            "Setiap bulan aku menabung sedikit uang."
        )
    ),

    Exercise(
        id = "u99_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 对 此 事 非常 满意。",
        targetPinyin = "Wǒ duì cǐ shì fēicháng mǎnyì.",
        targetTranslation = "Aku sangat puas terhadap hal ini.",
        correctAnswer = "Aku sangat puas terhadap hal ini.",
        illustrationRes = 0,
        audioToSpeak = "我对此事非常满意。",
        options = listOf(
            "Aku sangat puas terhadap hal ini.",
            "Anggur ini sangat manis.",
            "Jalan ini buntu.",
            "Ibu membeli banyak anggur manis."
        )
    ),

    Exercise(
        id = "u99_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membeli banyak anggur manis.",
        targetHanzi = "妈妈 买 了 很多 甜 葡萄。",
        targetPinyin = "Māma mǎi le hěnduō tián pútao.",
        wordChips = listOf("买:mǎi", "了:le", "葡萄。:pútao.", "妈妈:Māma", "甜:tián", "很多:hěnduō"),
        correctAnswer = "妈妈,买,了,很多,甜,葡萄。",
        illustrationRes = 0,
        audioToSpeak = "妈妈买了很多甜葡萄。"
    ),

    Exercise(
        id = "u99_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sangat puas terhadap hal ini.",
        targetHanzi = "我 对 此 事 非常 满意。",
        targetPinyin = "Wǒ duì cǐ shì fēicháng mǎnyì.",
        wordChips = listOf("我:Wǒ", "事:shì", "此:cǐ", "非常:fēicháng", "对:duì", "满意。:mǎnyì."),
        correctAnswer = "我,对,此,事,非常,满意。",
        audioToSpeak = "我对此事非常满意。"
    )
)
