package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab135Stage1Part1Exercises = listOf(
    Exercise(
        id = "u135_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我昨晚失眠了。",
        targetPinyin = "Wǒ zuówǎn shīmián le.",
        targetTranslation = "Saya semalam mengalami insomnia.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("昨晚:zuówǎn", "了。:le.", "失眠:shīmián", "我:Wǒ"),
        correctAnswer = "我,昨晚,失眠,了。",
        audioToSpeak = "我昨晚失眠了。"
    ),
    Exercise(
        id = "u135_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "充足睡眠很重要。",
        targetPinyin = "Chōngzú shuìmián hěn zhòngyào.",
        targetTranslation = "Tidur yang cukup sangat penting.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("充足:Chōngzú", "很:hěn", "重要。:zhòngyào.", "睡眠:shuìmián"),
        correctAnswer = "充足,睡眠,很,重要。",
        audioToSpeak = "充足睡眠很重要。"
    ),
    Exercise(
        id = "u135_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我昨晚失眠了。",
        targetPinyin = "Wǒ zuówǎn shīmián le.",
        targetTranslation = "Saya semalam mengalami insomnia.",
        sentenceWithBlank = "____ 昨晚 失眠 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "昨晚:zuówǎn", "失眠:shīmián"),
        correctAnswer = "我,了。",
        audioToSpeak = "我昨晚失眠了。"
    ),
    Exercise(
        id = "u135_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "充足睡眠很重要。",
        targetPinyin = "Chōngzú shuìmián hěn zhòngyào.",
        targetTranslation = "Tidur yang cukup sangat penting.",
        sentenceWithBlank = "____ 睡眠 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("充足:Chōngzú", "重要。:zhòngyào.", "很:hěn", "睡眠:shuìmián"),
        correctAnswer = "充足,重要。",
        audioToSpeak = "充足睡眠很重要。"
    ),
    Exercise(
        id = "u135_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "睡眠",
        targetPinyin = "shuìmián",
        targetTranslation = "tidur",
        correctAnswer = "tidur",
        audioToSpeak = "睡眠",
        pictureOptions = listOf(
            PictureOption("u135_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s1_p1_opt1_1", "tidur", "", R.drawable.art_action_sleep, true),
            PictureOption("u135_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u135_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u135_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失眠",
        targetPinyin = "shīmián",
        targetTranslation = "insomnia, susah tidur",
        correctAnswer = "insomnia, susah tidur",
        audioToSpeak = "失眠",
        pictureOptions = listOf(
            PictureOption("u135_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u135_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u135_s1_p1_opt2_1", "insomnia, susah tidur", "", R.drawable.art_action_sleep, true),
            PictureOption("u135_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u135_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恢复",
        targetPinyin = "huīfù",
        targetTranslation = "pulih, memulihkan",
        correctAnswer = "pulih, memulihkan",
        audioToSpeak = "恢复",
        pictureOptions = listOf(
            PictureOption("u135_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u135_s1_p1_q3_pc1_opt3", "pulih, memulihkan", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u135_s1_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u135_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u135_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s1_p1_m3_1", "睡眠", "shuìmián", "tidur"),
            MatchPairItem("u135_s1_p1_m3_2", "失眠", "shīmián", "insomnia, susah tidur"),
            MatchPairItem("u135_s1_p1_m3_3", "恢复", "huīfù", "pulih, memulihkan")
        )
    ),

    Exercise(
        id = "u135_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidur",
        sentenceWithBlank = "睡眠 (________)",
        targetHanzi = "睡眠",
        targetPinyin = "shuìmián",
        correctAnswer = "shuimian",
        keyboardKeys = listOf("s", "h", "u", "i", "m", "a", "n", "e", "o", "g", "t", "l"),
        audioToSpeak = "睡眠"
    ),

    Exercise(
        id = "u135_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "insomnia, susah tidur",
        sentenceWithBlank = "失眠 (________)",
        targetHanzi = "失眠",
        targetPinyin = "shīmián",
        correctAnswer = "shimian",
        keyboardKeys = listOf("s", "h", "i", "m", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "失眠"
    ),

    Exercise(
        id = "u135_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 昨晚 失眠 了。",
        targetPinyin = "Wǒ zuówǎn shīmián le.",
        targetTranslation = "Saya semalam mengalami insomnia.",
        correctAnswer = "Saya semalam mengalami insomnia.",
        audioToSpeak = "我昨晚失眠了。",
        options = listOf(
            "Saya semalam mengalami insomnia.",
            "Energinya sangat melimpah.",
            "Mendaki gunung sangat menguras tenaga fisik.",
            "Banyak makan sayur buah membantu menambah stamina kita."
        )
    ),

    Exercise(
        id = "u135_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "充足 睡眠 很 重要。",
        targetPinyin = "Chōngzú shuìmián hěn zhòngyào.",
        targetTranslation = "Tidur yang cukup sangat penting.",
        correctAnswer = "Tidur yang cukup sangat penting.",
        illustrationRes = 0,
        audioToSpeak = "充足睡眠很重要。",
        options = listOf(
            "Tidur yang cukup sangat penting.",
            "Banyak makan sayur buah membantu menambah stamina kita.",
            "Tidur cukup baru punya energi menghadapi kerja besok.",
            "Kami menyelesaikan tugas sekuat tenaga."
        )
    ),

    Exercise(
        id = "u135_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya semalam mengalami insomnia.",
        targetHanzi = "我 昨晚 失眠 了。",
        targetPinyin = "Wǒ zuówǎn shīmián le.",
        wordChips = listOf("昨晚:zuówǎn", "了。:le.", "失眠:shīmián", "我:Wǒ"),
        correctAnswer = "我,昨晚,失眠,了。",
        illustrationRes = 0,
        audioToSpeak = "我昨晚失眠了。"
    ),

    Exercise(
        id = "u135_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidur yang cukup sangat penting.",
        targetHanzi = "充足 睡眠 很 重要。",
        targetPinyin = "Chōngzú shuìmián hěn zhòngyào.",
        wordChips = listOf("充足:Chōngzú", "很:hěn", "重要。:zhòngyào.", "睡眠:shuìmián"),
        correctAnswer = "充足,睡眠,很,重要。",
        audioToSpeak = "充足睡眠很重要。"
    )
)

val bab135Stage1Part2Exercises = listOf(
    Exercise(
        id = "u135_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失眠",
        targetPinyin = "shīmián",
        targetTranslation = "insomnia, susah tidur",
        correctAnswer = "insomnia, susah tidur",
        audioToSpeak = "失眠",
        pictureOptions = listOf(
            PictureOption("u135_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u135_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u135_s1_p2_opt1_1", "insomnia, susah tidur", "", R.drawable.art_action_sleep, true),
            PictureOption("u135_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u135_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恢复",
        targetPinyin = "huīfù",
        targetTranslation = "pulih, memulihkan",
        correctAnswer = "pulih, memulihkan",
        audioToSpeak = "恢复",
        pictureOptions = listOf(
            PictureOption("u135_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u135_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u135_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u135_s1_p2_opt2_1", "pulih, memulihkan", "", R.drawable.art_med_bed_rest, true)
        )
    ),

    Exercise(
        id = "u135_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "睡眠",
        targetPinyin = "shuìmián",
        targetTranslation = "tidur",
        correctAnswer = "tidur",
        audioToSpeak = "睡眠",
        pictureOptions = listOf(
            PictureOption("u135_s1_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u135_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u135_s1_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s1_p2_q3_pc1_opt2", "tidur", "", R.drawable.art_action_sleep, true)
        )
    ),
    Exercise(
        id = "u135_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s1_p2_m3_1", "睡眠", "shuìmián", "tidur"),
            MatchPairItem("u135_s1_p2_m3_2", "失眠", "shīmián", "insomnia, susah tidur"),
            MatchPairItem("u135_s1_p2_m3_3", "恢复", "huīfù", "pulih, memulihkan")
        )
    ),

    Exercise(
        id = "u135_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "insomnia, susah tidur",
        sentenceWithBlank = "失眠 (________)",
        targetHanzi = "失眠",
        targetPinyin = "shīmián",
        correctAnswer = "shimian",
        keyboardKeys = listOf("s", "h", "i", "m", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "失眠"
    ),

    Exercise(
        id = "u135_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulih, memulihkan",
        sentenceWithBlank = "恢复 (________)",
        targetHanzi = "恢复",
        targetPinyin = "huīfù",
        correctAnswer = "huifu",
        keyboardKeys = listOf("h", "u", "i", "f", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "恢复"
    ),

    Exercise(
        id = "u135_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "休息几天 后， 我的 身体 很快 恢复。",
        targetPinyin = "Xiūxijǐtiān hòu, wǒde shēntǐ hěnkuài huīfù.",
        targetTranslation = "Setelah istirahat beberapa hari, tubuh saya cepat pulih.",
        correctAnswer = "Setelah istirahat beberapa hari, tubuh saya cepat pulih.",
        audioToSpeak = "休息几天后，我的身体很快恢复。",
        options = listOf(
            "Setelah istirahat beberapa hari, tubuh saya cepat pulih.",
            "Mendaki gunung sangat menguras tenaga fisik.",
            "Banyak makan sayur buah membantu menambah stamina kita.",
            "Tidur cukup baru punya energi menghadapi kerja besok."
        )
    ),

    Exercise(
        id = "u135_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "睡前 喝杯 热牛奶 能 改善 睡眠。",
        targetPinyin = "Shuìqián hēbēi rèniúnǎi néng gǎishàn shuìmián.",
        targetTranslation = "Minum segelas susu hangat sebelum tidur memperbaiki tidur.",
        correctAnswer = "Minum segelas susu hangat sebelum tidur memperbaiki tidur.",
        illustrationRes = 0,
        audioToSpeak = "睡前喝杯热牛奶能改善睡眠。",
        options = listOf(
            "Minum segelas susu hangat sebelum tidur memperbaiki tidur.",
            "Tidur cukup baru punya energi menghadapi kerja besok.",
            "Kami menyelesaikan tugas sekuat tenaga.",
            "Suaranya tegas dan bertenaga."
        )
    ),

    Exercise(
        id = "u135_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah istirahat beberapa hari, tubuh saya cepat pulih.",
        targetHanzi = "休息几天 后， 我的 身体 很快 恢复。",
        targetPinyin = "Xiūxijǐtiān hòu, wǒde shēntǐ hěnkuài huīfù.",
        wordChips = listOf("我的:wǒde", "休息几天:Xiūxijǐtiān", "身体:shēntǐ", "后，:hòu,", "很快:hěnkuài", "恢复。:huīfù."),
        correctAnswer = "休息几天,后，,我的,身体,很快,恢复。",
        illustrationRes = 0,
        audioToSpeak = "休息几天后，我的身体很快恢复。"
    ),

    Exercise(
        id = "u135_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minum segelas susu hangat sebelum tidur memperbaiki tidur.",
        targetHanzi = "睡前 喝杯 热牛奶 能 改善 睡眠。",
        targetPinyin = "Shuìqián hēbēi rèniúnǎi néng gǎishàn shuìmián.",
        wordChips = listOf("睡眠。:shuìmián.", "热牛奶:rèniúnǎi", "改善:gǎishàn", "睡前:Shuìqián", "能:néng", "喝杯:hēbēi"),
        correctAnswer = "睡前,喝杯,热牛奶,能,改善,睡眠。",
        audioToSpeak = "睡前喝杯热牛奶能改善睡眠。"
    )
)
