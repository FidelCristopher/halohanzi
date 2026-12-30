package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab65Stage4Part1Exercises = listOf(
    Exercise(
        id = "u65_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条河很深。",
        targetPinyin = "Zhè tiáo hé hěn shēn.",
        targetTranslation = "Sungai ini sangat dalam.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "深。:shēn.", "河:hé", "这:Zhè", "条:tiáo"),
        correctAnswer = "这,条,河,很,深。",
        audioToSpeak = "这条河很深。"
    ),
    Exercise(
        id = "u65_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我不怀疑你。",
        targetPinyin = "Wǒ bù huáiyí nǐ.",
        targetTranslation = "Saya tidak meragukanmu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不:bù", "怀疑:huáiyí", "你。:nǐ.", "我:Wǒ"),
        correctAnswer = "我,不,怀疑,你。",
        audioToSpeak = "我不怀疑你。"
    ),
    Exercise(
        id = "u65_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条河很深。",
        targetPinyin = "Zhè tiáo hé hěn shēn.",
        targetTranslation = "Sungai ini sangat dalam.",
        sentenceWithBlank = "____ 条 河 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "深。:shēn.", "很:hěn", "河:hé"),
        correctAnswer = "这,深。",
        audioToSpeak = "这条河很深。"
    ),
    Exercise(
        id = "u65_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我不怀疑你。",
        targetPinyin = "Wǒ bù huáiyí nǐ.",
        targetTranslation = "Saya tidak meragukanmu.",
        sentenceWithBlank = "____ 不 怀疑 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "不:bù", "怀疑:huáiyí"),
        correctAnswer = "我,你。",
        audioToSpeak = "我不怀疑你。"
    ),
    Exercise(
        id = "u65_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怀疑",
        targetPinyin = "huáiyí",
        targetTranslation = "Meragukan / curiga",
        correctAnswer = "Meragukan / curiga",
        audioToSpeak = "怀疑",
        pictureOptions = listOf(
            PictureOption("u65_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u65_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u65_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u65_s4_p1_opt1_1", "Meragukan / curiga", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u65_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原因",
        targetPinyin = "yuányīn",
        targetTranslation = "Sebab / alasan",
        correctAnswer = "Sebab / alasan",
        audioToSpeak = "原因",
        pictureOptions = listOf(
            PictureOption("u65_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u65_s4_p1_opt2_1", "Sebab / alasan", "", R.drawable.art_pos_front, true),
            PictureOption("u65_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u65_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u65_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深",
        targetPinyin = "shēn",
        targetTranslation = "Dalam / mendalam",
        correctAnswer = "Dalam / mendalam",
        audioToSpeak = "深",
        pictureOptions = listOf(
            PictureOption("u65_s4_p1_q3_pc1_opt1", "Dalam / mendalam", "", R.drawable.art_pos_in, true),
            PictureOption("u65_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u65_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u65_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u65_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s4_p1_m3_1", "怀疑", "huáiyí", "Meragukan / curiga"),
            MatchPairItem("u65_s4_p1_m3_2", "原因", "yuányīn", "Sebab / alasan"),
            MatchPairItem("u65_s4_p1_m3_3", "深", "shēn", "Dalam / mendalam")
        )
    ),

    Exercise(
        id = "u65_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meragukan / curiga",
        sentenceWithBlank = "怀疑 (________)",
        targetHanzi = "怀疑",
        targetPinyin = "huáiyí",
        correctAnswer = "huaiyi",
        keyboardKeys = listOf("h", "u", "a", "i", "y", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "怀疑"
    ),

    Exercise(
        id = "u65_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebab / alasan",
        sentenceWithBlank = "原因 (________)",
        targetHanzi = "原因",
        targetPinyin = "yuányīn",
        correctAnswer = "yuanyin",
        keyboardKeys = listOf("y", "u", "a", "n", "i", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "原因"
    ),

    Exercise(
        id = "u65_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 河 很 深。",
        targetPinyin = "Zhè tiáo hé hěn shēn.",
        targetTranslation = "Sungai ini sangat dalam.",
        correctAnswer = "Sungai ini sangat dalam.",
        audioToSpeak = "这条河很深。",
        options = listOf(
            "Sungai ini sangat dalam.",
            "Saya perkirakan besok hujan.",
            "Penilaianmu sangat akurat.",
            "Saya perkirakan dia akan tiba jam sepuluh."
        )
    ),

    Exercise(
        id = "u65_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 不 怀疑 你。",
        targetPinyin = "Wǒ bù huáiyí nǐ.",
        targetTranslation = "Saya tidak meragukanmu.",
        correctAnswer = "Saya tidak meragukanmu.",
        illustrationRes = 0,
        audioToSpeak = "我不怀疑你。",
        options = listOf(
            "Saya tidak meragukanmu.",
            "Kejadian ini memberi kesan mendalam bagi saya.",
            "Hari ini sungguh tak terlupakan!",
            "Ini adalah kenangan yang indah."
        )
    ),

    Exercise(
        id = "u65_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungai ini sangat dalam.",
        targetHanzi = "这 条 河 很 深。",
        targetPinyin = "Zhè tiáo hé hěn shēn.",
        wordChips = listOf("很:hěn", "深。:shēn.", "河:hé", "这:Zhè", "条:tiáo"),
        correctAnswer = "这,条,河,很,深。",
        illustrationRes = 0,
        audioToSpeak = "这条河很深。"
    ),

    Exercise(
        id = "u65_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tidak meragukanmu.",
        targetHanzi = "我 不 怀疑 你。",
        targetPinyin = "Wǒ bù huáiyí nǐ.",
        wordChips = listOf("不:bù", "怀疑:huáiyí", "你。:nǐ.", "我:Wǒ"),
        correctAnswer = "我,不,怀疑,你。",
        audioToSpeak = "我不怀疑你。"
    )
)

val bab65Stage4Part2Exercises = listOf(
    Exercise(
        id = "u65_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原因",
        targetPinyin = "yuányīn",
        targetTranslation = "Sebab / alasan",
        correctAnswer = "Sebab / alasan",
        audioToSpeak = "原因",
        pictureOptions = listOf(
            PictureOption("u65_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u65_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u65_s4_p2_opt1_1", "Sebab / alasan", "", R.drawable.art_pos_front, true),
            PictureOption("u65_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u65_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深",
        targetPinyin = "shēn",
        targetTranslation = "Dalam / mendalam",
        correctAnswer = "Dalam / mendalam",
        audioToSpeak = "深",
        pictureOptions = listOf(
            PictureOption("u65_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u65_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u65_s4_p2_opt2_1", "Dalam / mendalam", "", R.drawable.art_pos_in, true),
            PictureOption("u65_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u65_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怀疑",
        targetPinyin = "huáiyí",
        targetTranslation = "Meragukan / curiga",
        correctAnswer = "Meragukan / curiga",
        audioToSpeak = "怀疑",
        pictureOptions = listOf(
            PictureOption("u65_s4_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u65_s4_p2_q3_pc1_opt4", "Meragukan / curiga", "", R.drawable.art_log_question, true),
            PictureOption("u65_s4_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u65_s4_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u65_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s4_p2_m3_1", "怀疑", "huáiyí", "Meragukan / curiga"),
            MatchPairItem("u65_s4_p2_m3_2", "原因", "yuányīn", "Sebab / alasan"),
            MatchPairItem("u65_s4_p2_m3_3", "深", "shēn", "Dalam / mendalam")
        )
    ),

    Exercise(
        id = "u65_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebab / alasan",
        sentenceWithBlank = "原因 (________)",
        targetHanzi = "原因",
        targetPinyin = "yuányīn",
        correctAnswer = "yuanyin",
        keyboardKeys = listOf("y", "u", "a", "n", "i", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "原因"
    ),

    Exercise(
        id = "u65_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dalam / mendalam",
        sentenceWithBlank = "深 (________)",
        targetHanzi = "深",
        targetPinyin = "shēn",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "深"
    ),

    Exercise(
        id = "u65_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 知道 他 迟到 的 原因？",
        targetPinyin = "Nǐ zhīdào tā chídào de yuányīn?",
        targetTranslation = "Kamu tahu alasan dia terlambat?",
        correctAnswer = "Kamu tahu alasan dia terlambat?",
        audioToSpeak = "你知道他迟到的原因？",
        options = listOf(
            "Kamu tahu alasan dia terlambat?",
            "Penilaianmu sangat akurat.",
            "Saya perkirakan dia akan tiba jam sepuluh.",
            "Sungai ini sangat dalam."
        )
    ),

    Exercise(
        id = "u65_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这事 给 我 印象 很 深。",
        targetPinyin = "Zhèshì gěi wǒ yìnxiàng hěn shēn.",
        targetTranslation = "Kejadian ini memberi kesan mendalam bagi saya.",
        correctAnswer = "Kejadian ini memberi kesan mendalam bagi saya.",
        illustrationRes = 0,
        audioToSpeak = "这事给我印象很深。",
        options = listOf(
            "Kejadian ini memberi kesan mendalam bagi saya.",
            "Hari ini sungguh tak terlupakan!",
            "Ini adalah kenangan yang indah.",
            "Ceritakan perasaanmu datang ke Tiongkok."
        )
    ),

    Exercise(
        id = "u65_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu tahu alasan dia terlambat?",
        targetHanzi = "你 知道 他 迟到 的 原因？",
        targetPinyin = "Nǐ zhīdào tā chídào de yuányīn?",
        wordChips = listOf("原因？:yuányīn?", "迟到:chídào", "你:Nǐ", "的:de", "他:tā", "知道:zhīdào"),
        correctAnswer = "你,知道,他,迟到,的,原因？",
        illustrationRes = 0,
        audioToSpeak = "你知道他迟到的原因？"
    ),

    Exercise(
        id = "u65_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kejadian ini memberi kesan mendalam bagi saya.",
        targetHanzi = "这事 给 我 印象 很 深。",
        targetPinyin = "Zhèshì gěi wǒ yìnxiàng hěn shēn.",
        wordChips = listOf("印象:yìnxiàng", "给:gěi", "我:wǒ", "很:hěn", "这事:Zhèshì", "深。:shēn."),
        correctAnswer = "这事,给,我,印象,很,深。",
        audioToSpeak = "这事给我印象很深。"
    )
)
