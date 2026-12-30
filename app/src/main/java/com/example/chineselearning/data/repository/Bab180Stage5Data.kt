package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage5Part1Exercises = listOf(
    Exercise(
        id = "u180_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我有一副眼镜。",
        targetPinyin = "Wǒ yǒu yī fù yǎnjìng.",
        targetTranslation = "Saya punya sepasang kacamata.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "一:yī", "副:fù", "眼镜。:yǎnjìng.", "有:yǒu"),
        correctAnswer = "我,有,一,副,眼镜。",
        audioToSpeak = "我有一副眼镜。"
    ),
    Exercise(
        id = "u180_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子上有一支笔。",
        targetPinyin = "Zhuōzishàng yǒu yī zhī bǐ.",
        targetTranslation = "Di atas meja ada sebatang pena.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("笔。:bǐ.", "一:yī", "桌子上:Zhuōzishàng", "有:yǒu", "支:zhī"),
        correctAnswer = "桌子上,有,一,支,笔。",
        audioToSpeak = "桌子上有一支笔。"
    ),
    Exercise(
        id = "u180_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我有一副眼镜。",
        targetPinyin = "Wǒ yǒu yī fù yǎnjìng.",
        targetTranslation = "Saya punya sepasang kacamata.",
        sentenceWithBlank = "____ 有 一 副 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "眼镜。:yǎnjìng.", "一:yī", "副:fù"),
        correctAnswer = "我,眼镜。",
        audioToSpeak = "我有一副眼镜。"
    ),
    Exercise(
        id = "u180_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子上有一支笔。",
        targetPinyin = "Zhuōzishàng yǒu yī zhī bǐ.",
        targetTranslation = "Di atas meja ada sebatang pena.",
        sentenceWithBlank = "____ 有 一 支 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子上:Zhuōzishàng", "笔。:bǐ.", "一:yī", "有:yǒu"),
        correctAnswer = "桌子上,笔。",
        audioToSpeak = "桌子上有一支笔。"
    ),
    Exercise(
        id = "u180_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "副",
        targetPinyin = "fù",
        targetTranslation = "kata bantu bilangan untuk p.",
        correctAnswer = "kata bantu bilangan untuk p.",
        audioToSpeak = "副",
        pictureOptions = listOf(
            PictureOption("u180_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u180_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u180_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u180_s5_p1_opt1_1", "kata bantu bilangan untuk p.", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u180_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根",
        targetPinyin = "gēn",
        targetTranslation = "akar",
        correctAnswer = "akar",
        audioToSpeak = "根",
        pictureOptions = listOf(
            PictureOption("u180_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u180_s5_p1_opt2_1", "akar", "", R.drawable.art_edu_school, true),
            PictureOption("u180_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u180_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u180_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支",
        targetPinyin = "zhī",
        targetTranslation = "kata bantu bilangan untuk b.",
        correctAnswer = "kata bantu bilangan untuk b.",
        audioToSpeak = "支",
        pictureOptions = listOf(
            PictureOption("u180_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u180_s5_p1_q3_pc1_opt2", "kata bantu bilangan untuk b.", "", R.drawable.art_body_mouth, true),
            PictureOption("u180_s5_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u180_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u180_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s5_p1_m3_1", "副", "fù", "kata bantu bilangan untuk p."),
            MatchPairItem("u180_s5_p1_m3_2", "根", "gēn", "akar"),
            MatchPairItem("u180_s5_p1_m3_3", "支", "zhī", "kata bantu bilangan untuk b.")
        )
    ),

    Exercise(
        id = "u180_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata bantu bilangan untuk p.",
        sentenceWithBlank = "副 (________)",
        targetHanzi = "副",
        targetPinyin = "fù",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "副"
    ),

    Exercise(
        id = "u180_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akar",
        sentenceWithBlank = "根 (________)",
        targetHanzi = "根",
        targetPinyin = "gēn",
        correctAnswer = "gen",
        keyboardKeys = listOf("g", "e", "n", "a", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "根"
    ),

    Exercise(
        id = "u180_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 有 一 副 眼镜。",
        targetPinyin = "Wǒ yǒu yī fù yǎnjìng.",
        targetTranslation = "Saya punya sepasang kacamata.",
        correctAnswer = "Saya punya sepasang kacamata.",
        audioToSpeak = "我有一副眼镜。",
        options = listOf(
            "Saya punya sepasang kacamata.",
            "Sekolah baru membeli sekumpulan komputer.",
            "Saya membeli satu stel pakaian.",
            "Episode acara TV ini sangat seru."
        )
    ),

    Exercise(
        id = "u180_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌子上 有 一 支 笔。",
        targetPinyin = "Zhuōzishàng yǒu yī zhī bǐ.",
        targetTranslation = "Di atas meja ada sebatang pena.",
        correctAnswer = "Di atas meja ada sebatang pena.",
        illustrationRes = 0,
        audioToSpeak = "桌子上有一支笔。",
        options = listOf(
            "Di atas meja ada sebatang pena.",
            "Ibu membelikan saya sebuah pisang.",
            "Tolong pinjami saya sebatang pena hitam.",
            "Sekuntum bunga itu sungguh cantik."
        )
    ),

    Exercise(
        id = "u180_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya punya sepasang kacamata.",
        targetHanzi = "我 有 一 副 眼镜。",
        targetPinyin = "Wǒ yǒu yī fù yǎnjìng.",
        wordChips = listOf("我:Wǒ", "一:yī", "副:fù", "眼镜。:yǎnjìng.", "有:yǒu"),
        correctAnswer = "我,有,一,副,眼镜。",
        illustrationRes = 0,
        audioToSpeak = "我有一副眼镜。"
    ),

    Exercise(
        id = "u180_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada sebatang pena.",
        targetHanzi = "桌子上 有 一 支 笔。",
        targetPinyin = "Zhuōzishàng yǒu yī zhī bǐ.",
        wordChips = listOf("笔。:bǐ.", "一:yī", "桌子上:Zhuōzishàng", "有:yǒu", "支:zhī"),
        correctAnswer = "桌子上,有,一,支,笔。",
        audioToSpeak = "桌子上有一支笔。"
    )
)

val bab180Stage5Part2Exercises = listOf(
    Exercise(
        id = "u180_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根",
        targetPinyin = "gēn",
        targetTranslation = "akar",
        correctAnswer = "akar",
        audioToSpeak = "根",
        pictureOptions = listOf(
            PictureOption("u180_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u180_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u180_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u180_s5_p2_opt1_1", "akar", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u180_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支",
        targetPinyin = "zhī",
        targetTranslation = "kata bantu bilangan untuk b.",
        correctAnswer = "kata bantu bilangan untuk b.",
        audioToSpeak = "支",
        pictureOptions = listOf(
            PictureOption("u180_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u180_s5_p2_opt2_1", "kata bantu bilangan untuk b.", "", R.drawable.art_body_mouth, true),
            PictureOption("u180_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u180_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u180_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "副",
        targetPinyin = "fù",
        targetTranslation = "kata bantu bilangan untuk p.",
        correctAnswer = "kata bantu bilangan untuk p.",
        audioToSpeak = "副",
        pictureOptions = listOf(
            PictureOption("u180_s5_p2_q3_pc1_opt1", "kata bantu bilangan untuk p.", "", R.drawable.art_body_mouth, true),
            PictureOption("u180_s5_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u180_s5_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u180_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u180_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s5_p2_m3_1", "副", "fù", "kata bantu bilangan untuk p."),
            MatchPairItem("u180_s5_p2_m3_2", "根", "gēn", "akar"),
            MatchPairItem("u180_s5_p2_m3_3", "支", "zhī", "kata bantu bilangan untuk b.")
        )
    ),

    Exercise(
        id = "u180_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akar",
        sentenceWithBlank = "根 (________)",
        targetHanzi = "根",
        targetPinyin = "gēn",
        correctAnswer = "gen",
        keyboardKeys = listOf("g", "e", "n", "a", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "根"
    ),

    Exercise(
        id = "u180_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata bantu bilangan untuk b.",
        sentenceWithBlank = "支 (________)",
        targetHanzi = "支",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "支"
    ),

    Exercise(
        id = "u180_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 给 我买了 一 根 香蕉。",
        targetPinyin = "Māma gěi wǒmǎile yī gēn xiāngjiāo.",
        targetTranslation = "Ibu membelikan saya sebuah pisang.",
        correctAnswer = "Ibu membelikan saya sebuah pisang.",
        audioToSpeak = "妈妈给我买了一根香蕉。",
        options = listOf(
            "Ibu membelikan saya sebuah pisang.",
            "Saya membeli satu stel pakaian.",
            "Episode acara TV ini sangat seru.",
            "Satu set buku Mandarin ini seluruhnya ada tiga jilid."
        )
    ),

    Exercise(
        id = "u180_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请借 给 我一 支 黑色 笔。",
        targetPinyin = "Qǐngjiè gěi wǒyī zhī hēisè bǐ.",
        targetTranslation = "Tolong pinjami saya sebatang pena hitam.",
        correctAnswer = "Tolong pinjami saya sebatang pena hitam.",
        illustrationRes = 0,
        audioToSpeak = "请借给我一支黑色笔。",
        options = listOf(
            "Tolong pinjami saya sebatang pena hitam.",
            "Ibu membelikan saya sebuah pisang.",
            "Sekuntum bunga itu sungguh cantik.",
            "Di langit ada sebuah pesawat terbang."
        )
    ),

    Exercise(
        id = "u180_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membelikan saya sebuah pisang.",
        targetHanzi = "妈妈 给 我买了 一 根 香蕉。",
        targetPinyin = "Māma gěi wǒmǎile yī gēn xiāngjiāo.",
        wordChips = listOf("妈妈:Māma", "一:yī", "香蕉。:xiāngjiāo.", "根:gēn", "给:gěi", "我买了:wǒmǎile"),
        correctAnswer = "妈妈,给,我买了,一,根,香蕉。",
        illustrationRes = 0,
        audioToSpeak = "妈妈给我买了一根香蕉。"
    ),

    Exercise(
        id = "u180_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong pinjami saya sebatang pena hitam.",
        targetHanzi = "请借 给 我一 支 黑色 笔。",
        targetPinyin = "Qǐngjiè gěi wǒyī zhī hēisè bǐ.",
        wordChips = listOf("我一:wǒyī", "笔。:bǐ.", "给:gěi", "请借:Qǐngjiè", "支:zhī", "黑色:hēisè"),
        correctAnswer = "请借,给,我一,支,黑色,笔。",
        audioToSpeak = "请借给我一支黑色笔。"
    )
)
