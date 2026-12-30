package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage5Part1Exercises = listOf(
    Exercise(
        id = "u103_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有问题尽管问我。",
        targetPinyin = "Yǒu wèntí jǐnguǎn wèn wǒ.",
        targetTranslation = "Kalau ada pertanyaan jangan ragu tanya aku.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("问题:wèntí", "问:wèn", "尽管:jǐnguǎn", "有:Yǒu", "我。:wǒ."),
        correctAnswer = "有,问题,尽管,问,我。",
        audioToSpeak = "有问题尽管问我。"
    ),
    Exercise(
        id = "u103_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很高，而我很矮。",
        targetPinyin = "Tā hěngāo, ér wǒ hěn'ǎi.",
        targetTranslation = "Dia sangat tinggi, sedangkan aku pendek.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很矮。:hěn'ǎi.", "很高，:hěngāo,", "而:ér", "我:wǒ", "他:Tā"),
        correctAnswer = "他,很高，,而,我,很矮。",
        audioToSpeak = "他很高，而我很矮。"
    ),
    Exercise(
        id = "u103_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有问题尽管问我。",
        targetPinyin = "Yǒu wèntí jǐnguǎn wèn wǒ.",
        targetTranslation = "Kalau ada pertanyaan jangan ragu tanya aku.",
        sentenceWithBlank = "____ 问题 尽管 问 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有:Yǒu", "我。:wǒ.", "问题:wèntí", "问:wèn"),
        correctAnswer = "有,我。",
        audioToSpeak = "有问题尽管问我。"
    ),
    Exercise(
        id = "u103_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很高，而我很矮。",
        targetPinyin = "Tā hěngāo, ér wǒ hěn'ǎi.",
        targetTranslation = "Dia sangat tinggi, sedangkan aku pendek.",
        sentenceWithBlank = "____ 很高， 而 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "很矮。:hěn'ǎi.", "很高，:hěngāo,", "而:ér"),
        correctAnswer = "他,很矮。",
        audioToSpeak = "他很高，而我很矮。"
    ),
    Exercise(
        id = "u103_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即使",
        targetPinyin = "jíshǐ",
        targetTranslation = "Meskipun / sekalipun",
        correctAnswer = "Meskipun / sekalipun",
        audioToSpeak = "即使",
        pictureOptions = listOf(
            PictureOption("u103_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u103_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u103_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u103_s5_p1_opt1_1", "Meskipun / sekalipun", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u103_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽管",
        targetPinyin = "jǐnguǎn",
        targetTranslation = "Meskipun / jangan ragu",
        correctAnswer = "Meskipun / jangan ragu",
        audioToSpeak = "尽管",
        pictureOptions = listOf(
            PictureOption("u103_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u103_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u103_s5_p1_opt2_1", "Meskipun / jangan ragu", "", R.drawable.art_weather_snow, true),
            PictureOption("u103_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u103_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而",
        targetPinyin = "ér",
        targetTranslation = "Sedangkan / namun",
        correctAnswer = "Sedangkan / namun",
        audioToSpeak = "而",
        pictureOptions = listOf(
            PictureOption("u103_s5_p1_q3_pc1_opt4", "Sedangkan / namun", "", R.drawable.art_etq_bow, true),
            PictureOption("u103_s5_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u103_s5_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u103_s5_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u103_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s5_p1_m3_1", "即使", "jíshǐ", "Meskipun / sekalipun"),
            MatchPairItem("u103_s5_p1_m3_2", "尽管", "jǐnguǎn", "Meskipun / jangan ragu"),
            MatchPairItem("u103_s5_p1_m3_3", "而", "ér", "Sedangkan / namun")
        )
    ),

    Exercise(
        id = "u103_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meskipun / sekalipun",
        sentenceWithBlank = "即使 (________)",
        targetHanzi = "即使",
        targetPinyin = "jíshǐ",
        correctAnswer = "jishi",
        keyboardKeys = listOf("j", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "即使"
    ),

    Exercise(
        id = "u103_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meskipun / jangan ragu",
        sentenceWithBlank = "尽管 (________)",
        targetHanzi = "尽管",
        targetPinyin = "jǐnguǎn",
        correctAnswer = "jinguan",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "尽管"
    ),

    Exercise(
        id = "u103_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 问题 尽管 问 我。",
        targetPinyin = "Yǒu wèntí jǐnguǎn wèn wǒ.",
        targetTranslation = "Kalau ada pertanyaan jangan ragu tanya aku.",
        correctAnswer = "Kalau ada pertanyaan jangan ragu tanya aku.",
        audioToSpeak = "有问题尽管问我。",
        options = listOf(
            "Kalau ada pertanyaan jangan ragu tanya aku.",
            "Selain itu, aku juga sedang belajar bahasa Inggris.",
            "Cepat jalan, jika tidak akan terlambat.",
            "Jika hujan, aku tidak pergi."
        )
    ),

    Exercise(
        id = "u103_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 很高， 而 我 很矮。",
        targetPinyin = "Tā hěngāo, ér wǒ hěn'ǎi.",
        targetTranslation = "Dia sangat tinggi, sedangkan aku pendek.",
        correctAnswer = "Dia sangat tinggi, sedangkan aku pendek.",
        illustrationRes = 0,
        audioToSpeak = "他很高，而我很矮。",
        options = listOf(
            "Dia sangat tinggi, sedangkan aku pendek.",
            "Meskipun hujan, kami tetap harus bekerja.",
            "Meskipun sangat lelah, dia tetap berlari.",
            "Dia tidak hanya bicara, juga menulis."
        )
    ),

    Exercise(
        id = "u103_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau ada pertanyaan jangan ragu tanya aku.",
        targetHanzi = "有 问题 尽管 问 我。",
        targetPinyin = "Yǒu wèntí jǐnguǎn wèn wǒ.",
        wordChips = listOf("问题:wèntí", "问:wèn", "尽管:jǐnguǎn", "有:Yǒu", "我。:wǒ."),
        correctAnswer = "有,问题,尽管,问,我。",
        illustrationRes = 0,
        audioToSpeak = "有问题尽管问我。"
    ),

    Exercise(
        id = "u103_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat tinggi, sedangkan aku pendek.",
        targetHanzi = "他 很高， 而 我 很矮。",
        targetPinyin = "Tā hěngāo, ér wǒ hěn'ǎi.",
        wordChips = listOf("很矮。:hěn'ǎi.", "很高，:hěngāo,", "而:ér", "我:wǒ", "他:Tā"),
        correctAnswer = "他,很高，,而,我,很矮。",
        audioToSpeak = "他很高，而我很矮。"
    )
)

val bab103Stage5Part2Exercises = listOf(
    Exercise(
        id = "u103_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽管",
        targetPinyin = "jǐnguǎn",
        targetTranslation = "Meskipun / jangan ragu",
        correctAnswer = "Meskipun / jangan ragu",
        audioToSpeak = "尽管",
        pictureOptions = listOf(
            PictureOption("u103_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u103_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u103_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u103_s5_p2_opt1_1", "Meskipun / jangan ragu", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u103_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而",
        targetPinyin = "ér",
        targetTranslation = "Sedangkan / namun",
        correctAnswer = "Sedangkan / namun",
        audioToSpeak = "而",
        pictureOptions = listOf(
            PictureOption("u103_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u103_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u103_s5_p2_opt2_1", "Sedangkan / namun", "", R.drawable.art_etq_bow, true),
            PictureOption("u103_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u103_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即使",
        targetPinyin = "jíshǐ",
        targetTranslation = "Meskipun / sekalipun",
        correctAnswer = "Meskipun / sekalipun",
        audioToSpeak = "即使",
        pictureOptions = listOf(
            PictureOption("u103_s5_p2_q3_pc1_opt1", "Meskipun / sekalipun", "", R.drawable.art_weather_snow, true),
            PictureOption("u103_s5_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u103_s5_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u103_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u103_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s5_p2_m3_1", "即使", "jíshǐ", "Meskipun / sekalipun"),
            MatchPairItem("u103_s5_p2_m3_2", "尽管", "jǐnguǎn", "Meskipun / jangan ragu"),
            MatchPairItem("u103_s5_p2_m3_3", "而", "ér", "Sedangkan / namun")
        )
    ),

    Exercise(
        id = "u103_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meskipun / jangan ragu",
        sentenceWithBlank = "尽管 (________)",
        targetHanzi = "尽管",
        targetPinyin = "jǐnguǎn",
        correctAnswer = "jinguan",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "尽管"
    ),

    Exercise(
        id = "u103_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sedangkan / namun",
        sentenceWithBlank = "而 (________)",
        targetHanzi = "而",
        targetPinyin = "ér",
        correctAnswer = "er",
        keyboardKeys = listOf("e", "r", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "而"
    ),

    Exercise(
        id = "u103_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "即使 下雨， 我们 也 要 上班。",
        targetPinyin = "Jíshǐ xiàyǔ, wǒmen yě yào shàngbān.",
        targetTranslation = "Meskipun hujan, kami tetap harus bekerja.",
        correctAnswer = "Meskipun hujan, kami tetap harus bekerja.",
        audioToSpeak = "即使下雨，我们也要上班。",
        options = listOf(
            "Meskipun hujan, kami tetap harus bekerja.",
            "Cepat jalan, jika tidak akan terlambat.",
            "Jika hujan, aku tidak pergi.",
            "Tak peduli sesibuk apa pun, tetap harus makan."
        )
    ),

    Exercise(
        id = "u103_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "尽管 很 累， 他 还是 跑步。",
        targetPinyin = "Jǐnguǎn hěn lèi, tā háishi pǎobù.",
        targetTranslation = "Meskipun sangat lelah, dia tetap berlari.",
        correctAnswer = "Meskipun sangat lelah, dia tetap berlari.",
        illustrationRes = 0,
        audioToSpeak = "尽管很累，他还是跑步。",
        options = listOf(
            "Meskipun sangat lelah, dia tetap berlari.",
            "Meskipun hujan, kami tetap harus bekerja.",
            "Dia tidak hanya bicara, juga menulis.",
            "Buahnya murah sekaligus enak."
        )
    ),

    Exercise(
        id = "u103_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun hujan, kami tetap harus bekerja.",
        targetHanzi = "即使 下雨， 我们 也 要 上班。",
        targetPinyin = "Jíshǐ xiàyǔ, wǒmen yě yào shàngbān.",
        wordChips = listOf("也:yě", "即使:Jíshǐ", "上班。:shàngbān.", "下雨，:xiàyǔ,", "我们:wǒmen", "要:yào"),
        correctAnswer = "即使,下雨，,我们,也,要,上班。",
        illustrationRes = 0,
        audioToSpeak = "即使下雨，我们也要上班。"
    ),

    Exercise(
        id = "u103_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun sangat lelah, dia tetap berlari.",
        targetHanzi = "尽管 很 累， 他 还是 跑步。",
        targetPinyin = "Jǐnguǎn hěn lèi, tā háishi pǎobù.",
        wordChips = listOf("跑步。:pǎobù.", "还是:háishi", "他:tā", "很:hěn", "尽管:Jǐnguǎn", "累，:lèi,"),
        correctAnswer = "尽管,很,累，,他,还是,跑步。",
        audioToSpeak = "尽管很累，他还是跑步。"
    )
)
