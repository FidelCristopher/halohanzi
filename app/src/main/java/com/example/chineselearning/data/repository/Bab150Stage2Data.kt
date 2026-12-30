package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage2Part1Exercises = listOf(
    Exercise(
        id = "u150_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个设计很实用。",
        targetPinyin = "Zhège shèjì hěn shíyòng.",
        targetTranslation = "Desain ini sangat praktis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("实用。:shíyòng.", "设计:shèjì", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,设计,很,实用。",
        audioToSpeak = "这个设计很实用。"
    ),
    Exercise(
        id = "u150_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我下定了决心。",
        targetPinyin = "Wǒ xiàdìng le juéxīn.",
        targetTranslation = "Saya sudah membulatkan tekad.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("决心。:juéxīn.", "下定:xiàdìng", "了:le", "我:Wǒ"),
        correctAnswer = "我,下定,了,决心。",
        audioToSpeak = "我下定了决心。"
    ),
    Exercise(
        id = "u150_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个设计很实用。",
        targetPinyin = "Zhège shèjì hěn shíyòng.",
        targetTranslation = "Desain ini sangat praktis.",
        sentenceWithBlank = "____ 设计 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "实用。:shíyòng.", "设计:shèjì", "很:hěn"),
        correctAnswer = "这个,实用。",
        audioToSpeak = "这个设计很实用。"
    ),
    Exercise(
        id = "u150_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我下定了决心。",
        targetPinyin = "Wǒ xiàdìng le juéxīn.",
        targetTranslation = "Saya sudah membulatkan tekad.",
        sentenceWithBlank = "____ 下定 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "决心。:juéxīn.", "下定:xiàdìng", "了:le"),
        correctAnswer = "我,决心。",
        audioToSpeak = "我下定了决心。"
    ),
    Exercise(
        id = "u150_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设计",
        targetPinyin = "shèjì",
        targetTranslation = "Merancang / desain",
        correctAnswer = "Merancang / desain",
        audioToSpeak = "设计",
        pictureOptions = listOf(
            PictureOption("u150_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u150_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u150_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u150_s2_p1_opt1_1", "Merancang / desain", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u150_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方案",
        targetPinyin = "fāng’àn",
        targetTranslation = "Rencana / skema",
        correctAnswer = "Rencana / skema",
        audioToSpeak = "方案",
        pictureOptions = listOf(
            PictureOption("u150_s2_p1_opt2_1", "Rencana / skema", "", R.drawable.art_target_goal, true),
            PictureOption("u150_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u150_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u150_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决心",
        targetPinyin = "juéxīn",
        targetTranslation = "Tekad / bertekad",
        correctAnswer = "Tekad / bertekad",
        audioToSpeak = "决心",
        pictureOptions = listOf(
            PictureOption("u150_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u150_s2_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u150_s2_p1_q3_pc1_opt1", "Tekad / bertekad", "", R.drawable.art_med_healthy, true),
            PictureOption("u150_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u150_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s2_p1_m3_1", "设计", "shèjì", "Merancang / desain"),
            MatchPairItem("u150_s2_p1_m3_2", "方案", "fāng’àn", "Rencana / skema"),
            MatchPairItem("u150_s2_p1_m3_3", "决心", "juéxīn", "Tekad / bertekad")
        )
    ),

    Exercise(
        id = "u150_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merancang / desain",
        sentenceWithBlank = "设计 (________)",
        targetHanzi = "设计",
        targetPinyin = "shèjì",
        correctAnswer = "sheji",
        keyboardKeys = listOf("s", "h", "e", "j", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "设计"
    ),

    Exercise(
        id = "u150_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rencana / skema",
        sentenceWithBlank = "方案 (________)",
        targetHanzi = "方案",
        targetPinyin = "fāng’àn",
        correctAnswer = "fangan",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "方案"
    ),

    Exercise(
        id = "u150_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 设计 很 实用。",
        targetPinyin = "Zhège shèjì hěn shíyòng.",
        targetTranslation = "Desain ini sangat praktis.",
        correctAnswer = "Desain ini sangat praktis.",
        audioToSpeak = "这个设计很实用。",
        options = listOf(
            "Desain ini sangat praktis.",
            "Semua orang membahas skema baru.",
            "Dia bertekad lulus pascasarjana tahun depan.",
            "Tolong pikirkan dengan serius sebentar."
        )
    ),

    Exercise(
        id = "u150_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 下定 了 决心。",
        targetPinyin = "Wǒ xiàdìng le juéxīn.",
        targetTranslation = "Saya sudah membulatkan tekad.",
        correctAnswer = "Saya sudah membulatkan tekad.",
        illustrationRes = 0,
        audioToSpeak = "我下定了决心。",
        options = listOf(
            "Saya sudah membulatkan tekad.",
            "Pola pikirnya sangat cepat.",
            "Kita harus membuka pikiran dan berani berinovasi.",
            "Saat menghadapi masalah harus tenang berpikir."
        )
    ),

    Exercise(
        id = "u150_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desain ini sangat praktis.",
        targetHanzi = "这个 设计 很 实用。",
        targetPinyin = "Zhège shèjì hěn shíyòng.",
        wordChips = listOf("实用。:shíyòng.", "设计:shèjì", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,设计,很,实用。",
        illustrationRes = 0,
        audioToSpeak = "这个设计很实用。"
    ),

    Exercise(
        id = "u150_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah membulatkan tekad.",
        targetHanzi = "我 下定 了 决心。",
        targetPinyin = "Wǒ xiàdìng le juéxīn.",
        wordChips = listOf("决心。:juéxīn.", "下定:xiàdìng", "了:le", "我:Wǒ"),
        correctAnswer = "我,下定,了,决心。",
        audioToSpeak = "我下定了决心。"
    )
)

val bab150Stage2Part2Exercises = listOf(
    Exercise(
        id = "u150_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方案",
        targetPinyin = "fāng’àn",
        targetTranslation = "Rencana / skema",
        correctAnswer = "Rencana / skema",
        audioToSpeak = "方案",
        pictureOptions = listOf(
            PictureOption("u150_s2_p2_opt1_1", "Rencana / skema", "", R.drawable.art_target_goal, true),
            PictureOption("u150_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u150_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u150_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u150_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决心",
        targetPinyin = "juéxīn",
        targetTranslation = "Tekad / bertekad",
        correctAnswer = "Tekad / bertekad",
        audioToSpeak = "决心",
        pictureOptions = listOf(
            PictureOption("u150_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u150_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u150_s2_p2_opt2_1", "Tekad / bertekad", "", R.drawable.art_med_healthy, true),
            PictureOption("u150_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u150_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设计",
        targetPinyin = "shèjì",
        targetTranslation = "Merancang / desain",
        correctAnswer = "Merancang / desain",
        audioToSpeak = "设计",
        pictureOptions = listOf(
            PictureOption("u150_s2_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u150_s2_p2_q3_pc1_opt3", "Merancang / desain", "", R.drawable.art_hobby_painting, true),
            PictureOption("u150_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u150_s2_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u150_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s2_p2_m3_1", "设计", "shèjì", "Merancang / desain"),
            MatchPairItem("u150_s2_p2_m3_2", "方案", "fāng’àn", "Rencana / skema"),
            MatchPairItem("u150_s2_p2_m3_3", "决心", "juéxīn", "Tekad / bertekad")
        )
    ),

    Exercise(
        id = "u150_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rencana / skema",
        sentenceWithBlank = "方案 (________)",
        targetHanzi = "方案",
        targetPinyin = "fāng’àn",
        correctAnswer = "fangan",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "方案"
    ),

    Exercise(
        id = "u150_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tekad / bertekad",
        sentenceWithBlank = "决心 (________)",
        targetHanzi = "决心",
        targetPinyin = "juéxīn",
        correctAnswer = "juexin",
        keyboardKeys = listOf("j", "u", "e", "x", "i", "n", "a", "o", "g", "h", "s", "t"),
        audioToSpeak = "决心"
    ),

    Exercise(
        id = "u150_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 讨论 了 新 的 方案。",
        targetPinyin = "Dàjiā tǎolùn le xīn de fāng’àn.",
        targetTranslation = "Semua orang membahas skema baru.",
        correctAnswer = "Semua orang membahas skema baru.",
        audioToSpeak = "大家讨论了新的方案。",
        options = listOf(
            "Semua orang membahas skema baru.",
            "Dia bertekad lulus pascasarjana tahun depan.",
            "Tolong pikirkan dengan serius sebentar.",
            "Pola pikirnya sangat cepat."
        )
    ),

    Exercise(
        id = "u150_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 决心 明年 考上 研究生。",
        targetPinyin = "Tā juéxīn míngnián kǎoshàng yánjiūshēng.",
        targetTranslation = "Dia bertekad lulus pascasarjana tahun depan.",
        correctAnswer = "Dia bertekad lulus pascasarjana tahun depan.",
        illustrationRes = 0,
        audioToSpeak = "她决心明年考上研究生。",
        options = listOf(
            "Dia bertekad lulus pascasarjana tahun depan.",
            "Kita harus membuka pikiran dan berani berinovasi.",
            "Saat menghadapi masalah harus tenang berpikir.",
            "Saya sangat merindukan keluarga."
        )
    ),

    Exercise(
        id = "u150_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang membahas skema baru.",
        targetHanzi = "大家 讨论 了 新 的 方案。",
        targetPinyin = "Dàjiā tǎolùn le xīn de fāng’àn.",
        wordChips = listOf("讨论:tǎolùn", "了:le", "的:de", "方案。:fāng’àn.", "大家:Dàjiā", "新:xīn"),
        correctAnswer = "大家,讨论,了,新,的,方案。",
        illustrationRes = 0,
        audioToSpeak = "大家讨论了新的方案。"
    ),

    Exercise(
        id = "u150_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bertekad lulus pascasarjana tahun depan.",
        targetHanzi = "她 决心 明年 考上 研究生。",
        targetPinyin = "Tā juéxīn míngnián kǎoshàng yánjiūshēng.",
        wordChips = listOf("明年:míngnián", "决心:juéxīn", "研究生。:yánjiūshēng.", "考上:kǎoshàng", "她:Tā"),
        correctAnswer = "她,决心,明年,考上,研究生。",
        audioToSpeak = "她决心明年考上研究生。"
    )
)
