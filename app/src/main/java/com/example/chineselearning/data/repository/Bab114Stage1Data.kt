package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab114Stage1Part1Exercises = listOf(
    Exercise(
        id = "u114_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我心里很安。",
        targetPinyin = "Wǒ xīnlǐ hěn ān.",
        targetTranslation = "Hatiku sangat tenang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("心里:xīnlǐ", "安。:ān.", "很:hěn", "我:Wǒ"),
        correctAnswer = "我,心里,很,安。",
        audioToSpeak = "我心里很安。"
    ),
    Exercise(
        id = "u114_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家都很同情他。",
        targetPinyin = "Dàjiā dōu hěn tóngqíng tā.",
        targetTranslation = "Semua orang sangat bersimpati padanya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "大家:Dàjiā", "都:dōu", "他。:tā.", "同情:tóngqíng"),
        correctAnswer = "大家,都,很,同情,他。",
        audioToSpeak = "大家都很同情他。"
    ),
    Exercise(
        id = "u114_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我心里很安。",
        targetPinyin = "Wǒ xīnlǐ hěn ān.",
        targetTranslation = "Hatiku sangat tenang.",
        sentenceWithBlank = "____ 心里 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "安。:ān.", "心里:xīnlǐ", "很:hěn"),
        correctAnswer = "我,安。",
        audioToSpeak = "我心里很安。"
    ),
    Exercise(
        id = "u114_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家都很同情他。",
        targetPinyin = "Dàjiā dōu hěn tóngqíng tā.",
        targetTranslation = "Semua orang sangat bersimpati padanya.",
        sentenceWithBlank = "____ 都 很 同情 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "他。:tā.", "很:hěn", "都:dōu"),
        correctAnswer = "大家,他。",
        audioToSpeak = "大家都很同情他。"
    ),
    Exercise(
        id = "u114_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安",
        targetPinyin = "ān",
        targetTranslation = "Damai / tenang / menenangkan",
        correctAnswer = "Damai / tenang / menenangkan",
        audioToSpeak = "安",
        pictureOptions = listOf(
            PictureOption("u114_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u114_s1_p1_opt1_1", "Damai / tenang / menenangkan", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u114_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u114_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u114_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安慰",
        targetPinyin = "ānwèi",
        targetTranslation = "Menghibur",
        correctAnswer = "Menghibur",
        audioToSpeak = "安慰",
        pictureOptions = listOf(
            PictureOption("u114_s1_p1_opt2_1", "Menghibur", "", R.drawable.art_rel_aunt, true),
            PictureOption("u114_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u114_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u114_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同情",
        targetPinyin = "tóngqíng",
        targetTranslation = "Bersimpati",
        correctAnswer = "Bersimpati",
        audioToSpeak = "同情",
        pictureOptions = listOf(
            PictureOption("u114_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u114_s1_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u114_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u114_s1_p1_q3_pc1_opt3", "Bersimpati", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u114_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s1_p1_m3_1", "安", "ān", "Damai / tenang / menenangkan"),
            MatchPairItem("u114_s1_p1_m3_2", "安慰", "ānwèi", "Menghibur"),
            MatchPairItem("u114_s1_p1_m3_3", "同情", "tóngqíng", "Bersimpati")
        )
    ),

    Exercise(
        id = "u114_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Damai / tenang / menenangkan",
        sentenceWithBlank = "安 (________)",
        targetHanzi = "安",
        targetPinyin = "ān",
        correctAnswer = "an",
        keyboardKeys = listOf("a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "安"
    ),

    Exercise(
        id = "u114_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghibur",
        sentenceWithBlank = "安慰 (________)",
        targetHanzi = "安慰",
        targetPinyin = "ānwèi",
        correctAnswer = "anwei",
        keyboardKeys = listOf("a", "n", "w", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "安慰"
    ),

    Exercise(
        id = "u114_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 心里 很 安。",
        targetPinyin = "Wǒ xīnlǐ hěn ān.",
        targetTranslation = "Hatiku sangat tenang.",
        correctAnswer = "Hatiku sangat tenang.",
        audioToSpeak = "我心里很安。",
        options = listOf(
            "Hatiku sangat tenang.",
            "Tolong rawat tanaman di taman.",
            "Kita harus menghargai waktu.",
            "Bayi kecil adalah buah hati ayah dan ibu."
        )
    ),

    Exercise(
        id = "u114_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 很 同情 他。",
        targetPinyin = "Dàjiā dōu hěn tóngqíng tā.",
        targetTranslation = "Semua orang sangat bersimpati padanya.",
        correctAnswer = "Semua orang sangat bersimpati padanya.",
        illustrationRes = 0,
        audioToSpeak = "大家都很同情他。",
        options = listOf(
            "Semua orang sangat bersimpati padanya.",
            "Bayi kecil adalah buah hati ayah dan ibu.",
            "Semua orang harus menghargai kesempatan baik ini.",
            "Aku sangat mempercayaimu."
        )
    ),

    Exercise(
        id = "u114_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hatiku sangat tenang.",
        targetHanzi = "我 心里 很 安。",
        targetPinyin = "Wǒ xīnlǐ hěn ān.",
        wordChips = listOf("心里:xīnlǐ", "安。:ān.", "很:hěn", "我:Wǒ"),
        correctAnswer = "我,心里,很,安。",
        illustrationRes = 0,
        audioToSpeak = "我心里很安。"
    ),

    Exercise(
        id = "u114_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang sangat bersimpati padanya.",
        targetHanzi = "大家 都 很 同情 他。",
        targetPinyin = "Dàjiā dōu hěn tóngqíng tā.",
        wordChips = listOf("很:hěn", "大家:Dàjiā", "都:dōu", "他。:tā.", "同情:tóngqíng"),
        correctAnswer = "大家,都,很,同情,他。",
        audioToSpeak = "大家都很同情他。"
    )
)

val bab114Stage1Part2Exercises = listOf(
    Exercise(
        id = "u114_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安慰",
        targetPinyin = "ānwèi",
        targetTranslation = "Menghibur",
        correctAnswer = "Menghibur",
        audioToSpeak = "安慰",
        pictureOptions = listOf(
            PictureOption("u114_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u114_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u114_s1_p2_opt1_1", "Menghibur", "", R.drawable.art_rel_aunt, true),
            PictureOption("u114_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u114_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同情",
        targetPinyin = "tóngqíng",
        targetTranslation = "Bersimpati",
        correctAnswer = "Bersimpati",
        audioToSpeak = "同情",
        pictureOptions = listOf(
            PictureOption("u114_s1_p2_opt2_1", "Bersimpati", "", R.drawable.art_two_friends, true),
            PictureOption("u114_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u114_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u114_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u114_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安",
        targetPinyin = "ān",
        targetTranslation = "Damai / tenang / menenangkan",
        correctAnswer = "Damai / tenang / menenangkan",
        audioToSpeak = "安",
        pictureOptions = listOf(
            PictureOption("u114_s1_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u114_s1_p2_q3_pc1_opt2", "Damai / tenang / menenangkan", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u114_s1_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u114_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u114_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s1_p2_m3_1", "安", "ān", "Damai / tenang / menenangkan"),
            MatchPairItem("u114_s1_p2_m3_2", "安慰", "ānwèi", "Menghibur"),
            MatchPairItem("u114_s1_p2_m3_3", "同情", "tóngqíng", "Bersimpati")
        )
    ),

    Exercise(
        id = "u114_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghibur",
        sentenceWithBlank = "安慰 (________)",
        targetHanzi = "安慰",
        targetPinyin = "ānwèi",
        correctAnswer = "anwei",
        keyboardKeys = listOf("a", "n", "w", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "安慰"
    ),

    Exercise(
        id = "u114_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersimpati",
        sentenceWithBlank = "同情 (________)",
        targetHanzi = "同情",
        targetPinyin = "tóngqíng",
        correctAnswer = "tongqing",
        keyboardKeys = listOf("t", "o", "n", "g", "q", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "同情"
    ),

    Exercise(
        id = "u114_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 一直 温柔 地 安慰 我。",
        targetPinyin = "Péngyou yīzhí wēnróu de ānwèi wǒ.",
        targetTranslation = "Teman terus menghiburku dengan lembut.",
        correctAnswer = "Teman terus menghiburku dengan lembut.",
        audioToSpeak = "朋友一直温柔地安慰我。",
        options = listOf(
            "Teman terus menghiburku dengan lembut.",
            "Kita harus menghargai waktu.",
            "Bayi kecil adalah buah hati ayah dan ibu.",
            "Semua orang harus menghargai kesempatan baik ini."
        )
    ),

    Exercise(
        id = "u114_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看到 他 伤心， 我 非常 同情。",
        targetPinyin = "Kàndào tā shāngxīn, wǒ fēicháng tóngqíng.",
        targetTranslation = "Melihatnya sedih, aku sangat bersimpati.",
        correctAnswer = "Melihatnya sedih, aku sangat bersimpati.",
        illustrationRes = 0,
        audioToSpeak = "看到他伤心，我非常同情。",
        options = listOf(
            "Melihatnya sedih, aku sangat bersimpati.",
            "Semua orang harus menghargai kesempatan baik ini.",
            "Aku sangat mempercayaimu.",
            "Menjadi orang harus menjaga kepercayaan."
        )
    ),

    Exercise(
        id = "u114_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman terus menghiburku dengan lembut.",
        targetHanzi = "朋友 一直 温柔 地 安慰 我。",
        targetPinyin = "Péngyou yīzhí wēnróu de ānwèi wǒ.",
        wordChips = listOf("温柔:wēnróu", "朋友:Péngyou", "安慰:ānwèi", "地:de", "一直:yīzhí", "我。:wǒ."),
        correctAnswer = "朋友,一直,温柔,地,安慰,我。",
        illustrationRes = 0,
        audioToSpeak = "朋友一直温柔地安慰我。"
    ),

    Exercise(
        id = "u114_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihatnya sedih, aku sangat bersimpati.",
        targetHanzi = "看到 他 伤心， 我 非常 同情。",
        targetPinyin = "Kàndào tā shāngxīn, wǒ fēicháng tóngqíng.",
        wordChips = listOf("他:tā", "同情。:tóngqíng.", "伤心，:shāngxīn,", "非常:fēicháng", "看到:Kàndào", "我:wǒ"),
        correctAnswer = "看到,他,伤心，,我,非常,同情。",
        audioToSpeak = "看到他伤心，我非常同情。"
    )
)
