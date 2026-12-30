package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage2Part1Exercises = listOf(
    Exercise(
        id = "u165_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我会承担责任。",
        targetPinyin = "Wǒ huì chéngdān zérèn.",
        targetTranslation = "Saya akan memikul tanggung jawab.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("会:huì", "承担:chéngdān", "责任。:zérèn.", "我:Wǒ"),
        correctAnswer = "我,会,承担,责任。",
        audioToSpeak = "我会承担责任。"
    ),
    Exercise(
        id = "u165_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我的义务。",
        targetPinyin = "Zhè shì wǒ de yìwù.",
        targetTranslation = "Ini adalah kewajiban saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "这:Zhè", "义务。:yìwù.", "我:wǒ", "的:de"),
        correctAnswer = "这,是,我,的,义务。",
        audioToSpeak = "这是我的义务。"
    ),
    Exercise(
        id = "u165_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我会承担责任。",
        targetPinyin = "Wǒ huì chéngdān zérèn.",
        targetTranslation = "Saya akan memikul tanggung jawab.",
        sentenceWithBlank = "____ 会 承担 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "责任。:zérèn.", "会:huì", "承担:chéngdān"),
        correctAnswer = "我,责任。",
        audioToSpeak = "我会承担责任。"
    ),
    Exercise(
        id = "u165_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我的义务。",
        targetPinyin = "Zhè shì wǒ de yìwù.",
        targetTranslation = "Ini adalah kewajiban saya.",
        sentenceWithBlank = "____ 是 我 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "义务。:yìwù.", "是:shì", "我:wǒ"),
        correctAnswer = "这,义务。",
        audioToSpeak = "这是我的义务。"
    ),
    Exercise(
        id = "u165_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承担",
        targetPinyin = "chéngdān",
        targetTranslation = "Memikul / menanggung",
        correctAnswer = "Memikul / menanggung",
        audioToSpeak = "承担",
        pictureOptions = listOf(
            PictureOption("u165_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u165_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u165_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u165_s2_p1_opt1_1", "Memikul / menanggung", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u165_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负担",
        targetPinyin = "fùdān",
        targetTranslation = "Beban / menanggung",
        correctAnswer = "Beban / menanggung",
        audioToSpeak = "负担",
        pictureOptions = listOf(
            PictureOption("u165_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u165_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u165_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u165_s2_p1_opt2_1", "Beban / menanggung", "", R.drawable.art_emotion_worry, true)
        )
    ),

    Exercise(
        id = "u165_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "义务",
        targetPinyin = "yìwù",
        targetTranslation = "Kewajiban / sukarela",
        correctAnswer = "Kewajiban / sukarela",
        audioToSpeak = "义务",
        pictureOptions = listOf(
            PictureOption("u165_s2_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u165_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u165_s2_p1_q3_pc1_opt4", "Kewajiban / sukarela", "", R.drawable.art_rel_care, true),
            PictureOption("u165_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u165_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s2_p1_m3_1", "承担", "chéngdān", "Memikul / menanggung"),
            MatchPairItem("u165_s2_p1_m3_2", "负担", "fùdān", "Beban / menanggung"),
            MatchPairItem("u165_s2_p1_m3_3", "义务", "yìwù", "Kewajiban / sukarela")
        )
    ),

    Exercise(
        id = "u165_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memikul / menanggung",
        sentenceWithBlank = "承担 (________)",
        targetHanzi = "承担",
        targetPinyin = "chéngdān",
        correctAnswer = "chengdan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "d", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "承担"
    ),

    Exercise(
        id = "u165_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beban / menanggung",
        sentenceWithBlank = "负担 (________)",
        targetHanzi = "负担",
        targetPinyin = "fùdān",
        correctAnswer = "fudan",
        keyboardKeys = listOf("f", "u", "d", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "负担"
    ),

    Exercise(
        id = "u165_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 会 承担 责任。",
        targetPinyin = "Wǒ huì chéngdān zérèn.",
        targetTranslation = "Saya akan memikul tanggung jawab.",
        correctAnswer = "Saya akan memikul tanggung jawab.",
        audioToSpeak = "我会承担责任。",
        options = listOf(
            "Saya akan memikul tanggung jawab.",
            "Sekarang beban belajar siswa sangat berat.",
            "Melindungi lingkungan adalah kewajiban setiap orang.",
            "Dia belajar dengan sangat tekun."
        )
    ),

    Exercise(
        id = "u165_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 我 的 义务。",
        targetPinyin = "Zhè shì wǒ de yìwù.",
        targetTranslation = "Ini adalah kewajiban saya.",
        correctAnswer = "Ini adalah kewajiban saya.",
        illustrationRes = 0,
        audioToSpeak = "这是我的义务。",
        options = listOf(
            "Ini adalah kewajiban saya.",
            "Saya sudah berusaha sebaik mungkin.",
            "Anak muda harus berjuang gigih demi impian.",
            "Tenang saja, saya pasti berusaha sebaik mungkin membantumu."
        )
    ),

    Exercise(
        id = "u165_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya akan memikul tanggung jawab.",
        targetHanzi = "我 会 承担 责任。",
        targetPinyin = "Wǒ huì chéngdān zérèn.",
        wordChips = listOf("会:huì", "承担:chéngdān", "责任。:zérèn.", "我:Wǒ"),
        correctAnswer = "我,会,承担,责任。",
        illustrationRes = 0,
        audioToSpeak = "我会承担责任。"
    ),

    Exercise(
        id = "u165_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah kewajiban saya.",
        targetHanzi = "这 是 我 的 义务。",
        targetPinyin = "Zhè shì wǒ de yìwù.",
        wordChips = listOf("是:shì", "这:Zhè", "义务。:yìwù.", "我:wǒ", "的:de"),
        correctAnswer = "这,是,我,的,义务。",
        audioToSpeak = "这是我的义务。"
    )
)

val bab165Stage2Part2Exercises = listOf(
    Exercise(
        id = "u165_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负担",
        targetPinyin = "fùdān",
        targetTranslation = "Beban / menanggung",
        correctAnswer = "Beban / menanggung",
        audioToSpeak = "负担",
        pictureOptions = listOf(
            PictureOption("u165_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u165_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u165_s2_p2_opt1_1", "Beban / menanggung", "", R.drawable.art_emotion_worry, true),
            PictureOption("u165_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u165_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "义务",
        targetPinyin = "yìwù",
        targetTranslation = "Kewajiban / sukarela",
        correctAnswer = "Kewajiban / sukarela",
        audioToSpeak = "义务",
        pictureOptions = listOf(
            PictureOption("u165_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u165_s2_p2_opt2_1", "Kewajiban / sukarela", "", R.drawable.art_rel_care, true),
            PictureOption("u165_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u165_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u165_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承担",
        targetPinyin = "chéngdān",
        targetTranslation = "Memikul / menanggung",
        correctAnswer = "Memikul / menanggung",
        audioToSpeak = "承担",
        pictureOptions = listOf(
            PictureOption("u165_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u165_s2_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u165_s2_p2_q3_pc1_opt1", "Memikul / menanggung", "", R.drawable.art_eval_trophy, true),
            PictureOption("u165_s2_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u165_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s2_p2_m3_1", "承担", "chéngdān", "Memikul / menanggung"),
            MatchPairItem("u165_s2_p2_m3_2", "负担", "fùdān", "Beban / menanggung"),
            MatchPairItem("u165_s2_p2_m3_3", "义务", "yìwù", "Kewajiban / sukarela")
        )
    ),

    Exercise(
        id = "u165_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beban / menanggung",
        sentenceWithBlank = "负担 (________)",
        targetHanzi = "负担",
        targetPinyin = "fùdān",
        correctAnswer = "fudan",
        keyboardKeys = listOf("f", "u", "d", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "负担"
    ),

    Exercise(
        id = "u165_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kewajiban / sukarela",
        sentenceWithBlank = "义务 (________)",
        targetHanzi = "义务",
        targetPinyin = "yìwù",
        correctAnswer = "yiwu",
        keyboardKeys = listOf("y", "i", "w", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "义务"
    ),

    Exercise(
        id = "u165_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 学生的 学习 负担 很 重。",
        targetPinyin = "Xiànzài xuéshēngde xuéxí fùdān hěn zhòng.",
        targetTranslation = "Sekarang beban belajar siswa sangat berat.",
        correctAnswer = "Sekarang beban belajar siswa sangat berat.",
        audioToSpeak = "现在学生的学习负担很重。",
        options = listOf(
            "Sekarang beban belajar siswa sangat berat.",
            "Melindungi lingkungan adalah kewajiban setiap orang.",
            "Dia belajar dengan sangat tekun.",
            "Saya sudah berusaha sebaik mungkin."
        )
    ),

    Exercise(
        id = "u165_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "保护 环境 是 每个 人的 义务。",
        targetPinyin = "Bǎohù huánjìng shì měigè rénde yìwù.",
        targetTranslation = "Melindungi lingkungan adalah kewajiban setiap orang.",
        correctAnswer = "Melindungi lingkungan adalah kewajiban setiap orang.",
        illustrationRes = 0,
        audioToSpeak = "保护环境是每个人的义务。",
        options = listOf(
            "Melindungi lingkungan adalah kewajiban setiap orang.",
            "Anak muda harus berjuang gigih demi impian.",
            "Tenang saja, saya pasti berusaha sebaik mungkin membantumu.",
            "Tolong dorong pintu ini dengan kuat."
        )
    ),

    Exercise(
        id = "u165_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang beban belajar siswa sangat berat.",
        targetHanzi = "现在 学生的 学习 负担 很 重。",
        targetPinyin = "Xiànzài xuéshēngde xuéxí fùdān hěn zhòng.",
        wordChips = listOf("重。:zhòng.", "负担:fùdān", "现在:Xiànzài", "学习:xuéxí", "很:hěn", "学生的:xuéshēngde"),
        correctAnswer = "现在,学生的,学习,负担,很,重。",
        illustrationRes = 0,
        audioToSpeak = "现在学生的学习负担很重。"
    ),

    Exercise(
        id = "u165_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi lingkungan adalah kewajiban setiap orang.",
        targetHanzi = "保护 环境 是 每个 人的 义务。",
        targetPinyin = "Bǎohù huánjìng shì měigè rénde yìwù.",
        wordChips = listOf("保护:Bǎohù", "义务。:yìwù.", "人的:rénde", "是:shì", "环境:huánjìng", "每个:měigè"),
        correctAnswer = "保护,环境,是,每个,人的,义务。",
        audioToSpeak = "保护环境是每个人的义务。"
    )
)
