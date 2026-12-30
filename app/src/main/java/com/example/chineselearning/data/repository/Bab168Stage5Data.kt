package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage5Part1Exercises = listOf(
    Exercise(
        id = "u168_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我碰见了老朋友。",
        targetPinyin = "Wǒ pèngjiàn le lǎopéngyou.",
        targetTranslation = "Saya kebetulan bertemu teman lama.",
        dialogueSpeakerText = "乘务员很热情。",
        dialogueSpeakerPinyin = "Chéngwùyuán hěn rèqíng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "碰见:pèngjiàn", "老朋友。:lǎopéngyou.", "了:le"),
        correctAnswer = "我,碰见,了,老朋友。",
        audioToSpeak = "我碰见了老朋友。"
    ),
    Exercise(
        id = "u168_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "乘务员很热情。",
        targetPinyin = "Chéngwùyuán hěn rèqíng.",
        targetTranslation = "Kru perjalanan itu sangat ramah.",
        dialogueSpeakerText = "我碰见了老朋友。",
        dialogueSpeakerPinyin = "Wǒ pèngjiàn le lǎopéngyou.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "乘务员:Chéngwùyuán", "热情。:rèqíng."),
        correctAnswer = "乘务员,很,热情。",
        audioToSpeak = "乘务员很热情。"
    ),
    Exercise(
        id = "u168_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我碰见了老朋友。",
        targetPinyin = "Wǒ pèngjiàn le lǎopéngyou.",
        targetTranslation = "Saya kebetulan bertemu teman lama.",
        sentenceWithBlank = "____ 碰见 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "老朋友。:lǎopéngyou.", "碰见:pèngjiàn", "了:le"),
        correctAnswer = "我,老朋友。",
        audioToSpeak = "我碰见了老朋友。"
    ),
    Exercise(
        id = "u168_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "乘务员很热情。",
        targetPinyin = "Chéngwùyuán hěn rèqíng.",
        targetTranslation = "Kru perjalanan itu sangat ramah.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("乘务员:Chéngwùyuán", "热情。:rèqíng.", "很:hěn", "我:Wǒ"),
        correctAnswer = "乘务员,热情。",
        audioToSpeak = "乘务员很热情。"
    ),
    Exercise(
        id = "u168_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘务员",
        targetPinyin = "chéngwùyuán",
        targetTranslation = "Pramugara / kru",
        correctAnswer = "Pramugara / kru",
        audioToSpeak = "乘务员",
        pictureOptions = listOf(
            PictureOption("u168_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u168_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u168_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u168_s5_p1_opt1_1", "Pramugara / kru", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u168_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碰见",
        targetPinyin = "pèngjiàn",
        targetTranslation = "Bertemu kebetulan",
        correctAnswer = "Bertemu kebetulan",
        audioToSpeak = "碰见",
        pictureOptions = listOf(
            PictureOption("u168_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u168_s5_p1_opt2_1", "Bertemu kebetulan", "", R.drawable.art_rel_care, true),
            PictureOption("u168_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u168_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u168_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s5_p1_m3_1", "乘务员", "chéngwùyuán", "Pramugara / kru"),
            MatchPairItem("u168_s5_p1_m3_2", "碰见", "pèngjiàn", "Bertemu kebetulan")
        )
    ),

    Exercise(
        id = "u168_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pramugara / kru",
        sentenceWithBlank = "乘务员 (________)",
        targetHanzi = "乘务员",
        targetPinyin = "chéngwùyuán",
        correctAnswer = "chengwuyuan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "w", "u", "y", "a", "i", "o", "s"),
        audioToSpeak = "乘务员"
    ),

    Exercise(
        id = "u168_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertemu kebetulan",
        sentenceWithBlank = "碰见 (________)",
        targetHanzi = "碰见",
        targetPinyin = "pèngjiàn",
        correctAnswer = "pengjian",
        keyboardKeys = listOf("p", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "碰见"
    ),

    Exercise(
        id = "u168_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 碰见 了 老朋友。",
        targetPinyin = "Wǒ pèngjiàn le lǎopéngyou.",
        targetTranslation = "Saya kebetulan bertemu teman lama.",
        correctAnswer = "Saya kebetulan bertemu teman lama.",
        audioToSpeak = "我碰见了老朋友。",
        options = listOf(
            "Saya kebetulan bertemu teman lama.",
            "Guru sangat adil terhadap setiap siswa.",
            "Hidupnya sangat teratur.",
            "Skala perusahaan ini sangat besar."
        )
    ),

    Exercise(
        id = "u168_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "乘务员 很 热情。",
        targetPinyin = "Chéngwùyuán hěn rèqíng.",
        targetTranslation = "Kru perjalanan itu sangat ramah.",
        correctAnswer = "Kru perjalanan itu sangat ramah.",
        illustrationRes = 0,
        audioToSpeak = "乘务员很热情。",
        options = listOf(
            "Kru perjalanan itu sangat ramah.",
            "Hari ini di jalan saya kebetulan bertemu guru.",
            "Kalau ada masalah bisa minta bantuan kru.",
            "Kamu jangan mendesak saya!"
        )
    ),

    Exercise(
        id = "u168_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya kebetulan bertemu teman lama.",
        targetHanzi = "我 碰见 了 老朋友。",
        targetPinyin = "Wǒ pèngjiàn le lǎopéngyou.",
        wordChips = listOf("我:Wǒ", "碰见:pèngjiàn", "老朋友。:lǎopéngyou.", "了:le"),
        correctAnswer = "我,碰见,了,老朋友。",
        illustrationRes = 0,
        audioToSpeak = "我碰见了老朋友。"
    ),

    Exercise(
        id = "u168_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kru perjalanan itu sangat ramah.",
        targetHanzi = "乘务员 很 热情。",
        targetPinyin = "Chéngwùyuán hěn rèqíng.",
        wordChips = listOf("很:hěn", "乘务员:Chéngwùyuán", "热情。:rèqíng."),
        correctAnswer = "乘务员,很,热情。",
        audioToSpeak = "乘务员很热情。"
    )
)

val bab168Stage5Part2Exercises = listOf(
    Exercise(
        id = "u168_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碰见",
        targetPinyin = "pèngjiàn",
        targetTranslation = "Bertemu kebetulan",
        correctAnswer = "Bertemu kebetulan",
        audioToSpeak = "碰见",
        pictureOptions = listOf(
            PictureOption("u168_s5_p2_opt1_1", "Bertemu kebetulan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u168_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u168_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u168_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u168_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘务员",
        targetPinyin = "chéngwùyuán",
        targetTranslation = "Pramugara / kru",
        correctAnswer = "Pramugara / kru",
        audioToSpeak = "乘务员",
        pictureOptions = listOf(
            PictureOption("u168_s5_p2_q2_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u168_s5_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u168_s5_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u168_s5_p2_q2_pc1_opt2", "Pramugara / kru", "", R.drawable.art_calendar_clock, true)
        )
    ),
    Exercise(
        id = "u168_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s5_p2_m2_1", "乘务员", "chéngwùyuán", "Pramugara / kru"),
            MatchPairItem("u168_s5_p2_m2_2", "碰见", "pèngjiàn", "Bertemu kebetulan")
        )
    ),

    Exercise(
        id = "u168_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertemu kebetulan",
        sentenceWithBlank = "碰见 (________)",
        targetHanzi = "碰见",
        targetPinyin = "pèngjiàn",
        correctAnswer = "pengjian",
        keyboardKeys = listOf("p", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "碰见"
    ),

    Exercise(
        id = "u168_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 在 路上 碰见 了 老师。",
        targetPinyin = "Jīntiān zài lùshang pèngjiàn le lǎoshī.",
        targetTranslation = "Hari ini di jalan saya kebetulan bertemu guru.",
        correctAnswer = "Hari ini di jalan saya kebetulan bertemu guru.",
        audioToSpeak = "今天在路上碰见了老师。",
        options = listOf(
            "Hari ini di jalan saya kebetulan bertemu guru.",
            "Hidupnya sangat teratur.",
            "Skala perusahaan ini sangat besar.",
            "Bermain gim harus mengikuti aturan permainan."
        )
    ),

    Exercise(
        id = "u168_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 问题 可以 找 乘务员 帮忙。",
        targetPinyin = "Yǒu wèntí kěyǐ zhǎo chéngwùyuán bāngmáng.",
        targetTranslation = "Kalau ada masalah bisa minta bantuan kru.",
        correctAnswer = "Kalau ada masalah bisa minta bantuan kru.",
        illustrationRes = 0,
        audioToSpeak = "有问题可以找乘务员帮忙。",
        options = listOf(
            "Kalau ada masalah bisa minta bantuan kru.",
            "Hari ini di jalan saya kebetulan bertemu guru.",
            "Kamu jangan mendesak saya!",
            "Saya juga tidak punya cara membantunya."
        )
    ),

    Exercise(
        id = "u168_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini di jalan saya kebetulan bertemu guru.",
        targetHanzi = "今天 在 路上 碰见 了 老师。",
        targetPinyin = "Jīntiān zài lùshang pèngjiàn le lǎoshī.",
        wordChips = listOf("路上:lùshang", "老师。:lǎoshī.", "碰见:pèngjiàn", "今天:Jīntiān", "了:le", "在:zài"),
        correctAnswer = "今天,在,路上,碰见,了,老师。",
        illustrationRes = 0,
        audioToSpeak = "今天在路上碰见了老师。"
    ),

    Exercise(
        id = "u168_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau ada masalah bisa minta bantuan kru.",
        targetHanzi = "有 问题 可以 找 乘务员 帮忙。",
        targetPinyin = "Yǒu wèntí kěyǐ zhǎo chéngwùyuán bāngmáng.",
        wordChips = listOf("有:Yǒu", "找:zhǎo", "可以:kěyǐ", "乘务员:chéngwùyuán", "问题:wèntí", "帮忙。:bāngmáng."),
        correctAnswer = "有,问题,可以,找,乘务员,帮忙。",
        audioToSpeak = "有问题可以找乘务员帮忙。"
    )
)
