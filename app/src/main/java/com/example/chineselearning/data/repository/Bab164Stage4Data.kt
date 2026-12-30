package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage4Part1Exercises = listOf(
    Exercise(
        id = "u164_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的进步很大。",
        targetPinyin = "Nǐ de jìnbù hěn dà.",
        targetTranslation = "Kemajuanmu sangat besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "大。:dà.", "的:de", "你:Nǐ", "进步:jìnbù"),
        correctAnswer = "你,的,进步,很,大。",
        audioToSpeak = "你的进步很大。"
    ),
    Exercise(
        id = "u164_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他工作效率很高。",
        targetPinyin = "Tā gōngzuò xiàolǜ hěn gāo.",
        targetTranslation = "Efisiensi kerjanya sangat tinggi.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "高。:gāo.", "效率:xiàolǜ", "工作:gōngzuò", "很:hěn"),
        correctAnswer = "他,工作,效率,很,高。",
        audioToSpeak = "他工作效率很高。"
    ),
    Exercise(
        id = "u164_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的进步很大。",
        targetPinyin = "Nǐ de jìnbù hěn dà.",
        targetTranslation = "Kemajuanmu sangat besar.",
        sentenceWithBlank = "____ 的 进步 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "大。:dà.", "很:hěn", "的:de"),
        correctAnswer = "你,大。",
        audioToSpeak = "你的进步很大。"
    ),
    Exercise(
        id = "u164_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他工作效率很高。",
        targetPinyin = "Tā gōngzuò xiàolǜ hěn gāo.",
        targetTranslation = "Efisiensi kerjanya sangat tinggi.",
        sentenceWithBlank = "____ 工作 效率 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "高。:gāo.", "效率:xiàolǜ", "工作:gōngzuò"),
        correctAnswer = "他,高。",
        audioToSpeak = "他工作效率很高。"
    ),
    Exercise(
        id = "u164_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "效率",
        targetPinyin = "xiàolǜ",
        targetTranslation = "Efisiensi",
        correctAnswer = "Efisiensi",
        audioToSpeak = "效率",
        pictureOptions = listOf(
            PictureOption("u164_s4_p1_opt1_1", "Efisiensi", "", R.drawable.art_pos_in, true),
            PictureOption("u164_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u164_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u164_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u164_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高效",
        targetPinyin = "gāoxiào",
        targetTranslation = "Efisien / efisiensi tinggi",
        correctAnswer = "Efisien / efisiensi tinggi",
        audioToSpeak = "高效",
        pictureOptions = listOf(
            PictureOption("u164_s4_p1_opt2_1", "Efisien / efisiensi tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u164_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u164_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u164_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u164_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进步",
        targetPinyin = "jìnbù",
        targetTranslation = "Kemajuan / maju",
        correctAnswer = "Kemajuan / maju",
        audioToSpeak = "进步",
        pictureOptions = listOf(
            PictureOption("u164_s4_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u164_s4_p1_q3_pc1_opt4", "Kemajuan / maju", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u164_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u164_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u164_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s4_p1_m3_1", "效率", "xiàolǜ", "Efisiensi"),
            MatchPairItem("u164_s4_p1_m3_2", "高效", "gāoxiào", "Efisien / efisiensi tinggi"),
            MatchPairItem("u164_s4_p1_m3_3", "进步", "jìnbù", "Kemajuan / maju")
        )
    ),

    Exercise(
        id = "u164_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Efisiensi",
        sentenceWithBlank = "效率 (________)",
        targetHanzi = "效率",
        targetPinyin = "xiàolǜ",
        correctAnswer = "xiaolu",
        keyboardKeys = listOf("x", "i", "a", "o", "l", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "效率"
    ),

    Exercise(
        id = "u164_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Efisien / efisiensi tinggi",
        sentenceWithBlank = "高效 (________)",
        targetHanzi = "高效",
        targetPinyin = "gāoxiào",
        correctAnswer = "gaoxiao",
        keyboardKeys = listOf("g", "a", "o", "x", "i", "e", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高效"
    ),

    Exercise(
        id = "u164_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 进步 很 大。",
        targetPinyin = "Nǐ de jìnbù hěn dà.",
        targetTranslation = "Kemajuanmu sangat besar.",
        correctAnswer = "Kemajuanmu sangat besar.",
        audioToSpeak = "你的进步很大。",
        options = listOf(
            "Kemajuanmu sangat besar.",
            "Kami telah mencapai kesepakatan.",
            "Pemikiran ini sangat realistis.",
            "Asal berusaha pasti bisa mewujudkan target."
        )
    ),

    Exercise(
        id = "u164_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 工作 效率 很 高。",
        targetPinyin = "Tā gōngzuò xiàolǜ hěn gāo.",
        targetTranslation = "Efisiensi kerjanya sangat tinggi.",
        correctAnswer = "Efisiensi kerjanya sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "他工作效率很高。",
        options = listOf(
            "Efisiensi kerjanya sangat tinggi.",
            "Kita harus meningkatkan efisiensi belajar setiap hari.",
            "Ini adalah hasil kerja semua orang.",
            "Di pohon berbuah apel."
        )
    ),

    Exercise(
        id = "u164_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemajuanmu sangat besar.",
        targetHanzi = "你 的 进步 很 大。",
        targetPinyin = "Nǐ de jìnbù hěn dà.",
        wordChips = listOf("很:hěn", "大。:dà.", "的:de", "你:Nǐ", "进步:jìnbù"),
        correctAnswer = "你,的,进步,很,大。",
        illustrationRes = 0,
        audioToSpeak = "你的进步很大。"
    ),

    Exercise(
        id = "u164_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Efisiensi kerjanya sangat tinggi.",
        targetHanzi = "他 工作 效率 很 高。",
        targetPinyin = "Tā gōngzuò xiàolǜ hěn gāo.",
        wordChips = listOf("他:Tā", "高。:gāo.", "效率:xiàolǜ", "工作:gōngzuò", "很:hěn"),
        correctAnswer = "他,工作,效率,很,高。",
        audioToSpeak = "他工作效率很高。"
    )
)

val bab164Stage4Part2Exercises = listOf(
    Exercise(
        id = "u164_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高效",
        targetPinyin = "gāoxiào",
        targetTranslation = "Efisien / efisiensi tinggi",
        correctAnswer = "Efisien / efisiensi tinggi",
        audioToSpeak = "高效",
        pictureOptions = listOf(
            PictureOption("u164_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u164_s4_p2_opt1_1", "Efisien / efisiensi tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u164_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u164_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u164_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进步",
        targetPinyin = "jìnbù",
        targetTranslation = "Kemajuan / maju",
        correctAnswer = "Kemajuan / maju",
        audioToSpeak = "进步",
        pictureOptions = listOf(
            PictureOption("u164_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u164_s4_p2_opt2_1", "Kemajuan / maju", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u164_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u164_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u164_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "效率",
        targetPinyin = "xiàolǜ",
        targetTranslation = "Efisiensi",
        correctAnswer = "Efisiensi",
        audioToSpeak = "效率",
        pictureOptions = listOf(
            PictureOption("u164_s4_p2_q3_pc1_opt4", "Efisiensi", "", R.drawable.art_pos_in, true),
            PictureOption("u164_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u164_s4_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u164_s4_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u164_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s4_p2_m3_1", "效率", "xiàolǜ", "Efisiensi"),
            MatchPairItem("u164_s4_p2_m3_2", "高效", "gāoxiào", "Efisien / efisiensi tinggi"),
            MatchPairItem("u164_s4_p2_m3_3", "进步", "jìnbù", "Kemajuan / maju")
        )
    ),

    Exercise(
        id = "u164_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Efisien / efisiensi tinggi",
        sentenceWithBlank = "高效 (________)",
        targetHanzi = "高效",
        targetPinyin = "gāoxiào",
        correctAnswer = "gaoxiao",
        keyboardKeys = listOf("g", "a", "o", "x", "i", "e", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高效"
    ),

    Exercise(
        id = "u164_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kemajuan / maju",
        sentenceWithBlank = "进步 (________)",
        targetHanzi = "进步",
        targetPinyin = "jìnbù",
        correctAnswer = "jinbu",
        keyboardKeys = listOf("j", "i", "n", "b", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "进步"
    ),

    Exercise(
        id = "u164_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 方法 既 简单 又 高效。",
        targetPinyin = "Zhège fāngfǎ jì jiǎndān yòu gāoxiào.",
        targetTranslation = "Metode ini selain sederhana juga sangat efisien.",
        correctAnswer = "Metode ini selain sederhana juga sangat efisien.",
        audioToSpeak = "这个方法既简单又高效。",
        options = listOf(
            "Metode ini selain sederhana juga sangat efisien.",
            "Pemikiran ini sangat realistis.",
            "Asal berusaha pasti bisa mewujudkan target.",
            "Kemajuanmu sangat besar."
        )
    ),

    Exercise(
        id = "u164_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 提高 每天的 学习 效率。",
        targetPinyin = "Wǒmen yào tígāo měitiānde xuéxí xiàolǜ.",
        targetTranslation = "Kita harus meningkatkan efisiensi belajar setiap hari.",
        correctAnswer = "Kita harus meningkatkan efisiensi belajar setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "我们要提高每天的学习效率。",
        options = listOf(
            "Kita harus meningkatkan efisiensi belajar setiap hari.",
            "Ini adalah hasil kerja semua orang.",
            "Di pohon berbuah apel.",
            "Dia memiliki prestasi besar di bidang sains."
        )
    ),

    Exercise(
        id = "u164_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Metode ini selain sederhana juga sangat efisien.",
        targetHanzi = "这个 方法 既 简单 又 高效。",
        targetPinyin = "Zhège fāngfǎ jì jiǎndān yòu gāoxiào.",
        wordChips = listOf("这个:Zhège", "高效。:gāoxiào.", "又:yòu", "方法:fāngfǎ", "简单:jiǎndān", "既:jì"),
        correctAnswer = "这个,方法,既,简单,又,高效。",
        illustrationRes = 0,
        audioToSpeak = "这个方法既简单又高效。"
    ),

    Exercise(
        id = "u164_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus meningkatkan efisiensi belajar setiap hari.",
        targetHanzi = "我们 要 提高 每天的 学习 效率。",
        targetPinyin = "Wǒmen yào tígāo měitiānde xuéxí xiàolǜ.",
        wordChips = listOf("每天的:měitiānde", "学习:xuéxí", "效率。:xiàolǜ.", "提高:tígāo", "我们:Wǒmen", "要:yào"),
        correctAnswer = "我们,要,提高,每天的,学习,效率。",
        audioToSpeak = "我们要提高每天的学习效率。"
    )
)
