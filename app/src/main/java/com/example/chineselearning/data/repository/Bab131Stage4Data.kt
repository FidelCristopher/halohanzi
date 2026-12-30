package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab131Stage4Part1Exercises = listOf(
    Exercise(
        id = "u131_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我最近状态很好。",
        targetPinyin = "Wǒ zuìjìn zhuàngtài hěnhǎo.",
        targetTranslation = "Performa saya belakangan sangat baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("状态:zhuàngtài", "我:Wǒ", "很好。:hěnhǎo.", "最近:zuìjìn"),
        correctAnswer = "我,最近,状态,很好。",
        audioToSpeak = "我最近状态很好。"
    ),
    Exercise(
        id = "u131_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别太在乎别人。",
        targetPinyin = "Bié tài zàihu biérén.",
        targetTranslation = "Jangan terlalu memedulikan omongan orang.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("别人。:biérén.", "别:Bié", "在乎:zàihu", "太:tài"),
        correctAnswer = "别,太,在乎,别人。",
        audioToSpeak = "别太在乎别人。"
    ),
    Exercise(
        id = "u131_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我最近状态很好。",
        targetPinyin = "Wǒ zuìjìn zhuàngtài hěnhǎo.",
        targetTranslation = "Performa saya belakangan sangat baik.",
        sentenceWithBlank = "____ 最近 状态 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "很好。:hěnhǎo.", "状态:zhuàngtài", "最近:zuìjìn"),
        correctAnswer = "我,很好。",
        audioToSpeak = "我最近状态很好。"
    ),
    Exercise(
        id = "u131_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别太在乎别人。",
        targetPinyin = "Bié tài zàihu biérén.",
        targetTranslation = "Jangan terlalu memedulikan omongan orang.",
        sentenceWithBlank = "____ 太 在乎 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "别人。:biérén.", "在乎:zàihu", "太:tài"),
        correctAnswer = "别,别人。",
        audioToSpeak = "别太在乎别人。"
    ),
    Exercise(
        id = "u131_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "状况",
        targetPinyin = "zhuàngkuàng",
        targetTranslation = "kondisi, situasi",
        correctAnswer = "kondisi, situasi",
        audioToSpeak = "状况",
        pictureOptions = listOf(
            PictureOption("u131_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u131_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u131_s4_p1_opt1_1", "kondisi, situasi", "", R.drawable.art_pos_in, true),
            PictureOption("u131_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u131_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "状态",
        targetPinyin = "zhuàngtài",
        targetTranslation = "keadaan, performa",
        correctAnswer = "keadaan, performa",
        audioToSpeak = "状态",
        pictureOptions = listOf(
            PictureOption("u131_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u131_s4_p1_opt2_1", "keadaan, performa", "", R.drawable.art_etq_bow, true),
            PictureOption("u131_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u131_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u131_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在乎",
        targetPinyin = "zàihu",
        targetTranslation = "peduli, memedulikan",
        correctAnswer = "peduli, memedulikan",
        audioToSpeak = "在乎",
        pictureOptions = listOf(
            PictureOption("u131_s4_p1_q3_pc1_opt1", "peduli, memedulikan", "", R.drawable.art_rel_care, true),
            PictureOption("u131_s4_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u131_s4_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u131_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u131_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s4_p1_m3_1", "状况", "zhuàngkuàng", "kondisi, situasi"),
            MatchPairItem("u131_s4_p1_m3_2", "状态", "zhuàngtài", "keadaan, performa"),
            MatchPairItem("u131_s4_p1_m3_3", "在乎", "zàihu", "peduli, memedulikan")
        )
    ),

    Exercise(
        id = "u131_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kondisi, situasi",
        sentenceWithBlank = "状况 (________)",
        targetHanzi = "状况",
        targetPinyin = "zhuàngkuàng",
        correctAnswer = "zhuangkuang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "k", "e", "i", "o", "s", "t"),
        audioToSpeak = "状况"
    ),

    Exercise(
        id = "u131_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keadaan, performa",
        sentenceWithBlank = "状态 (________)",
        targetHanzi = "状态",
        targetPinyin = "zhuàngtài",
        correctAnswer = "zhuangtai",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "t", "i", "e", "o", "s", "l"),
        audioToSpeak = "状态"
    ),

    Exercise(
        id = "u131_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最近 状态 很好。",
        targetPinyin = "Wǒ zuìjìn zhuàngtài hěnhǎo.",
        targetTranslation = "Performa saya belakangan sangat baik.",
        correctAnswer = "Performa saya belakangan sangat baik.",
        audioToSpeak = "我最近状态很好。",
        options = listOf(
            "Performa saya belakangan sangat baik.",
            "Persatuan adalah kekuatan.",
            "Kemampuan keseluruhan tim bola ini sangat kuat.",
            "Dukungan keluarga memberi saya kekuatan yang besar."
        )
    ),

    Exercise(
        id = "u131_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 太 在乎 别人。",
        targetPinyin = "Bié tài zàihu biérén.",
        targetTranslation = "Jangan terlalu memedulikan omongan orang.",
        correctAnswer = "Jangan terlalu memedulikan omongan orang.",
        illustrationRes = 0,
        audioToSpeak = "别太在乎别人。",
        options = listOf(
            "Jangan terlalu memedulikan omongan orang.",
            "Dia sangat peduli pada perasaan keluarganya.",
            "Sepatu ini agak sempit.",
            "Ini adalah situasi darurat."
        )
    ),

    Exercise(
        id = "u131_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Performa saya belakangan sangat baik.",
        targetHanzi = "我 最近 状态 很好。",
        targetPinyin = "Wǒ zuìjìn zhuàngtài hěnhǎo.",
        wordChips = listOf("状态:zhuàngtài", "我:Wǒ", "很好。:hěnhǎo.", "最近:zuìjìn"),
        correctAnswer = "我,最近,状态,很好。",
        illustrationRes = 0,
        audioToSpeak = "我最近状态很好。"
    ),

    Exercise(
        id = "u131_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan terlalu memedulikan omongan orang.",
        targetHanzi = "别 太 在乎 别人。",
        targetPinyin = "Bié tài zàihu biérén.",
        wordChips = listOf("别人。:biérén.", "别:Bié", "在乎:zàihu", "太:tài"),
        correctAnswer = "别,太,在乎,别人。",
        audioToSpeak = "别太在乎别人。"
    )
)

val bab131Stage4Part2Exercises = listOf(
    Exercise(
        id = "u131_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "状态",
        targetPinyin = "zhuàngtài",
        targetTranslation = "keadaan, performa",
        correctAnswer = "keadaan, performa",
        audioToSpeak = "状态",
        pictureOptions = listOf(
            PictureOption("u131_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u131_s4_p2_opt1_1", "keadaan, performa", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u131_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u131_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u131_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在乎",
        targetPinyin = "zàihu",
        targetTranslation = "peduli, memedulikan",
        correctAnswer = "peduli, memedulikan",
        audioToSpeak = "在乎",
        pictureOptions = listOf(
            PictureOption("u131_s4_p2_opt2_1", "peduli, memedulikan", "", R.drawable.art_rel_care, true),
            PictureOption("u131_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u131_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u131_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u131_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "状况",
        targetPinyin = "zhuàngkuàng",
        targetTranslation = "kondisi, situasi",
        correctAnswer = "kondisi, situasi",
        audioToSpeak = "状况",
        pictureOptions = listOf(
            PictureOption("u131_s4_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u131_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u131_s4_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u131_s4_p2_q3_pc1_opt2", "kondisi, situasi", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u131_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s4_p2_m3_1", "状况", "zhuàngkuàng", "kondisi, situasi"),
            MatchPairItem("u131_s4_p2_m3_2", "状态", "zhuàngtài", "keadaan, performa"),
            MatchPairItem("u131_s4_p2_m3_3", "在乎", "zàihu", "peduli, memedulikan")
        )
    ),

    Exercise(
        id = "u131_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keadaan, performa",
        sentenceWithBlank = "状态 (________)",
        targetHanzi = "状态",
        targetPinyin = "zhuàngtài",
        correctAnswer = "zhuangtai",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "t", "i", "e", "o", "s", "l"),
        audioToSpeak = "状态"
    ),

    Exercise(
        id = "u131_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peduli, memedulikan",
        sentenceWithBlank = "在乎 (________)",
        targetHanzi = "在乎",
        targetPinyin = "zàihu",
        correctAnswer = "zaihu",
        keyboardKeys = listOf("z", "a", "i", "h", "u", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "在乎"
    ),

    Exercise(
        id = "u131_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 最近的 身体 状况 非常 稳定。",
        targetPinyin = "Nǎinai zuìjìnde shēntǐ zhuàngkuàng fēicháng wěndìng.",
        targetTranslation = "Kondisi tubuh nenek belakangan sangat stabil.",
        correctAnswer = "Kondisi tubuh nenek belakangan sangat stabil.",
        audioToSpeak = "奶奶最近的身体状况非常稳定。",
        options = listOf(
            "Kondisi tubuh nenek belakangan sangat stabil.",
            "Kemampuan keseluruhan tim bola ini sangat kuat.",
            "Dukungan keluarga memberi saya kekuatan yang besar.",
            "Performa saya belakangan sangat baik."
        )
    ),

    Exercise(
        id = "u131_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 非常 在乎 家人 的 感受。",
        targetPinyin = "Tā fēicháng zàihu jiārén de gǎnshòu.",
        targetTranslation = "Dia sangat peduli pada perasaan keluarganya.",
        correctAnswer = "Dia sangat peduli pada perasaan keluarganya.",
        illustrationRes = 0,
        audioToSpeak = "他非常在乎家人的感受。",
        options = listOf(
            "Dia sangat peduli pada perasaan keluarganya.",
            "Sepatu ini agak sempit.",
            "Ini adalah situasi darurat.",
            "Kerja sama kedua perusahaan kami sangat erat."
        )
    ),

    Exercise(
        id = "u131_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kondisi tubuh nenek belakangan sangat stabil.",
        targetHanzi = "奶奶 最近的 身体 状况 非常 稳定。",
        targetPinyin = "Nǎinai zuìjìnde shēntǐ zhuàngkuàng fēicháng wěndìng.",
        wordChips = listOf("身体:shēntǐ", "非常:fēicháng", "状况:zhuàngkuàng", "奶奶:Nǎinai", "最近的:zuìjìnde", "稳定。:wěndìng."),
        correctAnswer = "奶奶,最近的,身体,状况,非常,稳定。",
        illustrationRes = 0,
        audioToSpeak = "奶奶最近的身体状况非常稳定。"
    ),

    Exercise(
        id = "u131_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat peduli pada perasaan keluarganya.",
        targetHanzi = "他 非常 在乎 家人 的 感受。",
        targetPinyin = "Tā fēicháng zàihu jiārén de gǎnshòu.",
        wordChips = listOf("的:de", "非常:fēicháng", "他:Tā", "感受。:gǎnshòu.", "在乎:zàihu", "家人:jiārén"),
        correctAnswer = "他,非常,在乎,家人,的,感受。",
        audioToSpeak = "他非常在乎家人的感受。"
    )
)
