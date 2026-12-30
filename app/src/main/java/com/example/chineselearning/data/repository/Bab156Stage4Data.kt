package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage4Part1Exercises = listOf(
    Exercise(
        id = "u156_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "气温正在上升。",
        targetPinyin = "Qìwēn zhèngzài shàngshēng.",
        targetTranslation = "Suhu udara sedang naik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正在:zhèngzài", "上升。:shàngshēng.", "气温:Qìwēn"),
        correctAnswer = "气温,正在,上升。",
        audioToSpeak = "气温正在上升。"
    ),
    Exercise(
        id = "u156_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个行业很好。",
        targetPinyin = "Zhège hángyè hěn hǎo.",
        targetTranslation = "Industri ini sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "行业:hángyè", "这个:Zhège", "好。:hǎo."),
        correctAnswer = "这个,行业,很,好。",
        audioToSpeak = "这个行业很好。"
    ),
    Exercise(
        id = "u156_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "气温正在上升。",
        targetPinyin = "Qìwēn zhèngzài shàngshēng.",
        targetTranslation = "Suhu udara sedang naik.",
        sentenceWithBlank = "____ 正在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("气温:Qìwēn", "上升。:shàngshēng.", "正在:zhèngzài", "很:hěn"),
        correctAnswer = "气温,上升。",
        audioToSpeak = "气温正在上升。"
    ),
    Exercise(
        id = "u156_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个行业很好。",
        targetPinyin = "Zhège hángyè hěn hǎo.",
        targetTranslation = "Industri ini sangat bagus.",
        sentenceWithBlank = "____ 行业 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好。:hǎo.", "很:hěn", "行业:hángyè"),
        correctAnswer = "这个,好。",
        audioToSpeak = "这个行业很好。"
    ),
    Exercise(
        id = "u156_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上升",
        targetPinyin = "shàngshēng",
        targetTranslation = "Naik / meningkat",
        correctAnswer = "Naik / meningkat",
        audioToSpeak = "上升",
        pictureOptions = listOf(
            PictureOption("u156_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u156_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u156_s4_p1_opt1_1", "Naik / meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u156_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u156_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提升",
        targetPinyin = "tíshēng",
        targetTranslation = "Meningkatkan / promosi",
        correctAnswer = "Meningkatkan / promosi",
        audioToSpeak = "提升",
        pictureOptions = listOf(
            PictureOption("u156_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u156_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u156_s4_p1_opt2_1", "Meningkatkan / promosi", "", R.drawable.art_pos_up, true),
            PictureOption("u156_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u156_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行业",
        targetPinyin = "hángyè",
        targetTranslation = "Industri / sektor",
        correctAnswer = "Industri / sektor",
        audioToSpeak = "行业",
        pictureOptions = listOf(
            PictureOption("u156_s4_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u156_s4_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u156_s4_p1_q3_pc1_opt1", "Industri / sektor", "", R.drawable.art_trans_go, true),
            PictureOption("u156_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u156_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s4_p1_m3_1", "上升", "shàngshēng", "Naik / meningkat"),
            MatchPairItem("u156_s4_p1_m3_2", "提升", "tíshēng", "Meningkatkan / promosi"),
            MatchPairItem("u156_s4_p1_m3_3", "行业", "hángyè", "Industri / sektor")
        )
    ),

    Exercise(
        id = "u156_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naik / meningkat",
        sentenceWithBlank = "上升 (________)",
        targetHanzi = "上升",
        targetPinyin = "shàngshēng",
        correctAnswer = "shangsheng",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "上升"
    ),

    Exercise(
        id = "u156_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meningkatkan / promosi",
        sentenceWithBlank = "提升 (________)",
        targetHanzi = "提升",
        targetPinyin = "tíshēng",
        correctAnswer = "tisheng",
        keyboardKeys = listOf("t", "i", "s", "h", "e", "n", "g", "a", "o", "u", "l", "m"),
        audioToSpeak = "提升"
    ),

    Exercise(
        id = "u156_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "气温 正在 上升。",
        targetPinyin = "Qìwēn zhèngzài shàngshēng.",
        targetTranslation = "Suhu udara sedang naik.",
        correctAnswer = "Suhu udara sedang naik.",
        audioToSpeak = "气温正在上升。",
        options = listOf(
            "Suhu udara sedang naik.",
            "Waktunya sudah cukup.",
            "Kita menghadapi banyak masalah baru.",
            "Apakah kamu punya cukup uang?"
        )
    ),

    Exercise(
        id = "u156_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 行业 很 好。",
        targetPinyin = "Zhège hángyè hěn hǎo.",
        targetTranslation = "Industri ini sangat bagus.",
        correctAnswer = "Industri ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这个行业很好。",
        options = listOf(
            "Industri ini sangat bagus.",
            "Gaji di industri ini sedang meningkat.",
            "Wartawan mewawancarainya.",
            "Saya memohon bantuanmu."
        )
    ),

    Exercise(
        id = "u156_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu udara sedang naik.",
        targetHanzi = "气温 正在 上升。",
        targetPinyin = "Qìwēn zhèngzài shàngshēng.",
        wordChips = listOf("正在:zhèngzài", "上升。:shàngshēng.", "气温:Qìwēn"),
        correctAnswer = "气温,正在,上升。",
        illustrationRes = 0,
        audioToSpeak = "气温正在上升。"
    ),

    Exercise(
        id = "u156_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Industri ini sangat bagus.",
        targetHanzi = "这个 行业 很 好。",
        targetPinyin = "Zhège hángyè hěn hǎo.",
        wordChips = listOf("很:hěn", "行业:hángyè", "这个:Zhège", "好。:hǎo."),
        correctAnswer = "这个,行业,很,好。",
        audioToSpeak = "这个行业很好。"
    )
)

val bab156Stage4Part2Exercises = listOf(
    Exercise(
        id = "u156_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提升",
        targetPinyin = "tíshēng",
        targetTranslation = "Meningkatkan / promosi",
        correctAnswer = "Meningkatkan / promosi",
        audioToSpeak = "提升",
        pictureOptions = listOf(
            PictureOption("u156_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u156_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s4_p2_opt1_1", "Meningkatkan / promosi", "", R.drawable.art_pos_up, true),
            PictureOption("u156_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u156_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行业",
        targetPinyin = "hángyè",
        targetTranslation = "Industri / sektor",
        correctAnswer = "Industri / sektor",
        audioToSpeak = "行业",
        pictureOptions = listOf(
            PictureOption("u156_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u156_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u156_s4_p2_opt2_1", "Industri / sektor", "", R.drawable.art_trans_go, true),
            PictureOption("u156_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u156_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上升",
        targetPinyin = "shàngshēng",
        targetTranslation = "Naik / meningkat",
        correctAnswer = "Naik / meningkat",
        audioToSpeak = "上升",
        pictureOptions = listOf(
            PictureOption("u156_s4_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u156_s4_p2_q3_pc1_opt4", "Naik / meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u156_s4_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u156_s4_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u156_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s4_p2_m3_1", "上升", "shàngshēng", "Naik / meningkat"),
            MatchPairItem("u156_s4_p2_m3_2", "提升", "tíshēng", "Meningkatkan / promosi"),
            MatchPairItem("u156_s4_p2_m3_3", "行业", "hángyè", "Industri / sektor")
        )
    ),

    Exercise(
        id = "u156_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meningkatkan / promosi",
        sentenceWithBlank = "提升 (________)",
        targetHanzi = "提升",
        targetPinyin = "tíshēng",
        correctAnswer = "tisheng",
        keyboardKeys = listOf("t", "i", "s", "h", "e", "n", "g", "a", "o", "u", "l", "m"),
        audioToSpeak = "提升"
    ),

    Exercise(
        id = "u156_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Industri / sektor",
        sentenceWithBlank = "行业 (________)",
        targetHanzi = "行业",
        targetPinyin = "hángyè",
        correctAnswer = "hangye",
        keyboardKeys = listOf("h", "a", "n", "g", "y", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "行业"
    ),

    Exercise(
        id = "u156_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 提升 自己 的 水平。",
        targetPinyin = "Wǒ xiǎng tíshēng zìjǐ de shuǐpíng.",
        targetTranslation = "Saya ingin meningkatkan kemampuan diri sendiri.",
        correctAnswer = "Saya ingin meningkatkan kemampuan diri sendiri.",
        audioToSpeak = "我想提升自己的水平。",
        options = listOf(
            "Saya ingin meningkatkan kemampuan diri sendiri.",
            "Kita menghadapi banyak masalah baru.",
            "Apakah kamu punya cukup uang?",
            "Suhu udara sedang naik."
        )
    ),

    Exercise(
        id = "u156_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 行业 的 工资 正在 上升。",
        targetPinyin = "Zhège hángyè de gōngzī zhèngzài shàngshēng.",
        targetTranslation = "Gaji di industri ini sedang meningkat.",
        correctAnswer = "Gaji di industri ini sedang meningkat.",
        illustrationRes = 0,
        audioToSpeak = "这个行业的工资正在上升。",
        options = listOf(
            "Gaji di industri ini sedang meningkat.",
            "Wartawan mewawancarainya.",
            "Saya memohon bantuanmu.",
            "Perusahaan sedang mempromosikan acara baru."
        )
    ),

    Exercise(
        id = "u156_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin meningkatkan kemampuan diri sendiri.",
        targetHanzi = "我 想 提升 自己 的 水平。",
        targetPinyin = "Wǒ xiǎng tíshēng zìjǐ de shuǐpíng.",
        wordChips = listOf("的:de", "提升:tíshēng", "自己:zìjǐ", "我:Wǒ", "想:xiǎng", "水平。:shuǐpíng."),
        correctAnswer = "我,想,提升,自己,的,水平。",
        illustrationRes = 0,
        audioToSpeak = "我想提升自己的水平。"
    ),

    Exercise(
        id = "u156_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gaji di industri ini sedang meningkat.",
        targetHanzi = "这个 行业 的 工资 正在 上升。",
        targetPinyin = "Zhège hángyè de gōngzī zhèngzài shàngshēng.",
        wordChips = listOf("的:de", "工资:gōngzī", "行业:hángyè", "上升。:shàngshēng.", "这个:Zhège", "正在:zhèngzài"),
        correctAnswer = "这个,行业,的,工资,正在,上升。",
        audioToSpeak = "这个行业的工资正在上升。"
    )
)
