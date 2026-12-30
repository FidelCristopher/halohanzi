package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage4Part1Exercises = listOf(
    Exercise(
        id = "u155_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家热烈鼓掌。",
        targetPinyin = "Dàjiā rèliè gǔzhǎng.",
        targetTranslation = "Semua orang bertepuk tangan meriah.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大家:Dàjiā", "鼓掌。:gǔzhǎng.", "热烈:rèliè"),
        correctAnswer = "大家,热烈,鼓掌。",
        audioToSpeak = "大家热烈鼓掌。"
    ),
    Exercise(
        id = "u155_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天是最佳时机。",
        targetPinyin = "Jīntiān shì zuìjiā shíjī.",
        targetTranslation = "Hari ini adalah waktu terbaik.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:Jīntiān", "时机。:shíjī.", "是:shì", "最佳:zuìjiā"),
        correctAnswer = "今天,是,最佳,时机。",
        audioToSpeak = "今天是最佳时机。"
    ),
    Exercise(
        id = "u155_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家热烈鼓掌。",
        targetPinyin = "Dàjiā rèliè gǔzhǎng.",
        targetTranslation = "Semua orang bertepuk tangan meriah.",
        sentenceWithBlank = "____ 热烈 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "鼓掌。:gǔzhǎng.", "热烈:rèliè", "今天:Jīntiān"),
        correctAnswer = "大家,鼓掌。",
        audioToSpeak = "大家热烈鼓掌。"
    ),
    Exercise(
        id = "u155_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天是最佳时机。",
        targetPinyin = "Jīntiān shì zuìjiā shíjī.",
        targetTranslation = "Hari ini adalah waktu terbaik.",
        sentenceWithBlank = "____ 是 最佳 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "时机。:shíjī.", "是:shì", "最佳:zuìjiā"),
        correctAnswer = "今天,时机。",
        audioToSpeak = "今天是最佳时机。"
    ),
    Exercise(
        id = "u155_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓掌",
        targetPinyin = "gǔzhǎng",
        targetTranslation = "Bertepuk tangan",
        correctAnswer = "Bertepuk tangan",
        audioToSpeak = "鼓掌",
        pictureOptions = listOf(
            PictureOption("u155_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u155_s4_p1_opt1_1", "Bertepuk tangan", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u155_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u155_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掌声",
        targetPinyin = "zhǎngshēng",
        targetTranslation = "Tepuk tangan",
        correctAnswer = "Tepuk tangan",
        audioToSpeak = "掌声",
        pictureOptions = listOf(
            PictureOption("u155_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u155_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u155_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u155_s4_p1_opt2_1", "Tepuk tangan", "", R.drawable.art_body_ear, true)
        )
    ),

    Exercise(
        id = "u155_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最佳",
        targetPinyin = "zuìjiā",
        targetTranslation = "Terbaik / optimal",
        correctAnswer = "Terbaik / optimal",
        audioToSpeak = "最佳",
        pictureOptions = listOf(
            PictureOption("u155_s4_p1_q3_pc1_opt2", "Terbaik / optimal", "", R.drawable.art_sport_soccer, true),
            PictureOption("u155_s4_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u155_s4_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u155_s4_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u155_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s4_p1_m3_1", "鼓掌", "gǔzhǎng", "Bertepuk tangan"),
            MatchPairItem("u155_s4_p1_m3_2", "掌声", "zhǎngshēng", "Tepuk tangan"),
            MatchPairItem("u155_s4_p1_m3_3", "最佳", "zuìjiā", "Terbaik / optimal")
        )
    ),

    Exercise(
        id = "u155_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertepuk tangan",
        sentenceWithBlank = "鼓掌 (________)",
        targetHanzi = "鼓掌",
        targetPinyin = "gǔzhǎng",
        correctAnswer = "guzhang",
        keyboardKeys = listOf("g", "u", "z", "h", "a", "n", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "鼓掌"
    ),

    Exercise(
        id = "u155_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tepuk tangan",
        sentenceWithBlank = "掌声 (________)",
        targetHanzi = "掌声",
        targetPinyin = "zhǎngshēng",
        correctAnswer = "zhangsheng",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "s", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "掌声"
    ),

    Exercise(
        id = "u155_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 热烈 鼓掌。",
        targetPinyin = "Dàjiā rèliè gǔzhǎng.",
        targetTranslation = "Semua orang bertepuk tangan meriah.",
        correctAnswer = "Semua orang bertepuk tangan meriah.",
        audioToSpeak = "大家热烈鼓掌。",
        options = listOf(
            "Semua orang bertepuk tangan meriah.",
            "Dia selalu konsisten berolahraga.",
            "Saya ingin merasakan kehidupan lokal sebentar.",
            "Sesulit apa pun, dia tidak pernah menyerah."
        )
    ),

    Exercise(
        id = "u155_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 是 最佳 时机。",
        targetPinyin = "Jīntiān shì zuìjiā shíjī.",
        targetTranslation = "Hari ini adalah waktu terbaik.",
        correctAnswer = "Hari ini adalah waktu terbaik.",
        illustrationRes = 0,
        audioToSpeak = "今天是最佳时机。",
        options = listOf(
            "Hari ini adalah waktu terbaik.",
            "Dia meraih penghargaan aktor terbaik.",
            "Harus meningkatkan kemampuan diri sendiri.",
            "Dia menggenggam saya dengan erat."
        )
    ),

    Exercise(
        id = "u155_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang bertepuk tangan meriah.",
        targetHanzi = "大家 热烈 鼓掌。",
        targetPinyin = "Dàjiā rèliè gǔzhǎng.",
        wordChips = listOf("大家:Dàjiā", "鼓掌。:gǔzhǎng.", "热烈:rèliè"),
        correctAnswer = "大家,热烈,鼓掌。",
        illustrationRes = 0,
        audioToSpeak = "大家热烈鼓掌。"
    ),

    Exercise(
        id = "u155_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini adalah waktu terbaik.",
        targetHanzi = "今天 是 最佳 时机。",
        targetPinyin = "Jīntiān shì zuìjiā shíjī.",
        wordChips = listOf("今天:Jīntiān", "时机。:shíjī.", "是:shì", "最佳:zuìjiā"),
        correctAnswer = "今天,是,最佳,时机。",
        audioToSpeak = "今天是最佳时机。"
    )
)

val bab155Stage4Part2Exercises = listOf(
    Exercise(
        id = "u155_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掌声",
        targetPinyin = "zhǎngshēng",
        targetTranslation = "Tepuk tangan",
        correctAnswer = "Tepuk tangan",
        audioToSpeak = "掌声",
        pictureOptions = listOf(
            PictureOption("u155_s4_p2_opt1_1", "Tepuk tangan", "", R.drawable.art_body_ear, true),
            PictureOption("u155_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u155_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u155_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u155_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最佳",
        targetPinyin = "zuìjiā",
        targetTranslation = "Terbaik / optimal",
        correctAnswer = "Terbaik / optimal",
        audioToSpeak = "最佳",
        pictureOptions = listOf(
            PictureOption("u155_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u155_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u155_s4_p2_opt2_1", "Terbaik / optimal", "", R.drawable.art_sport_soccer, true),
            PictureOption("u155_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u155_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓掌",
        targetPinyin = "gǔzhǎng",
        targetTranslation = "Bertepuk tangan",
        correctAnswer = "Bertepuk tangan",
        audioToSpeak = "鼓掌",
        pictureOptions = listOf(
            PictureOption("u155_s4_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u155_s4_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u155_s4_p2_q3_pc1_opt1", "Bertepuk tangan", "", R.drawable.art_expr_cheer_yay, true)
        )
    ),
    Exercise(
        id = "u155_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s4_p2_m3_1", "鼓掌", "gǔzhǎng", "Bertepuk tangan"),
            MatchPairItem("u155_s4_p2_m3_2", "掌声", "zhǎngshēng", "Tepuk tangan"),
            MatchPairItem("u155_s4_p2_m3_3", "最佳", "zuìjiā", "Terbaik / optimal")
        )
    ),

    Exercise(
        id = "u155_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tepuk tangan",
        sentenceWithBlank = "掌声 (________)",
        targetHanzi = "掌声",
        targetPinyin = "zhǎngshēng",
        correctAnswer = "zhangsheng",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "s", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "掌声"
    ),

    Exercise(
        id = "u155_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terbaik / optimal",
        sentenceWithBlank = "最佳 (________)",
        targetHanzi = "最佳",
        targetPinyin = "zuìjiā",
        correctAnswer = "zuijia",
        keyboardKeys = listOf("z", "u", "i", "j", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "最佳"
    ),

    Exercise(
        id = "u155_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "演出 结束 时 响起 了 掌声。",
        targetPinyin = "Yǎnchū jiéshù shí xiǎngqǐ le zhǎngshēng.",
        targetTranslation = "Saat pertunjukan selesai terdengar tepuk tangan.",
        correctAnswer = "Saat pertunjukan selesai terdengar tepuk tangan.",
        audioToSpeak = "演出结束时响起了掌声。",
        options = listOf(
            "Saat pertunjukan selesai terdengar tepuk tangan.",
            "Saya ingin merasakan kehidupan lokal sebentar.",
            "Sesulit apa pun, dia tidak pernah menyerah.",
            "Semua orang bertepuk tangan meriah."
        )
    ),

    Exercise(
        id = "u155_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 获得 了 最佳 男主角 奖。",
        targetPinyin = "Tā huòdé le zuìjiā nánzhǔjué jiǎng.",
        targetTranslation = "Dia meraih penghargaan aktor terbaik.",
        correctAnswer = "Dia meraih penghargaan aktor terbaik.",
        illustrationRes = 0,
        audioToSpeak = "他获得了最佳男主角奖。",
        options = listOf(
            "Dia meraih penghargaan aktor terbaik.",
            "Harus meningkatkan kemampuan diri sendiri.",
            "Dia menggenggam saya dengan erat.",
            "Karya ini mencerminkan realitas sosial."
        )
    ),

    Exercise(
        id = "u155_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat pertunjukan selesai terdengar tepuk tangan.",
        targetHanzi = "演出 结束 时 响起 了 掌声。",
        targetPinyin = "Yǎnchū jiéshù shí xiǎngqǐ le zhǎngshēng.",
        wordChips = listOf("掌声。:zhǎngshēng.", "时:shí", "演出:Yǎnchū", "了:le", "结束:jiéshù", "响起:xiǎngqǐ"),
        correctAnswer = "演出,结束,时,响起,了,掌声。",
        illustrationRes = 0,
        audioToSpeak = "演出结束时响起了掌声。"
    ),

    Exercise(
        id = "u155_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meraih penghargaan aktor terbaik.",
        targetHanzi = "他 获得 了 最佳 男主角 奖。",
        targetPinyin = "Tā huòdé le zuìjiā nánzhǔjué jiǎng.",
        wordChips = listOf("获得:huòdé", "男主角:nánzhǔjué", "奖。:jiǎng.", "他:Tā", "最佳:zuìjiā", "了:le"),
        correctAnswer = "他,获得,了,最佳,男主角,奖。",
        audioToSpeak = "他获得了最佳男主角奖。"
    )
)
