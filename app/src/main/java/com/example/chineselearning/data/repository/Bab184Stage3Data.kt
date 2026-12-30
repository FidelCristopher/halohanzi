package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage3Part1Exercises = listOf(
    Exercise(
        id = "u184_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我给你点赞。",
        targetPinyin = "Wǒ gěi nǐ diǎnzàn.",
        targetTranslation = "Saya memberi jempol untukmu.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("给:gěi", "你:nǐ", "点赞。:diǎnzàn.", "我:Wǒ"),
        correctAnswer = "我,给,你,点赞。",
        audioToSpeak = "我给你点赞。"
    ),
    Exercise(
        id = "u184_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经理批准了计划。",
        targetPinyin = "Jīnglǐ pīzhǔn le jìhuà.",
        targetTranslation = "Manajer menyetujui rencana tersebut.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("批准:pīzhǔn", "经理:Jīnglǐ", "了:le", "计划。:jìhuà."),
        correctAnswer = "经理,批准,了,计划。",
        audioToSpeak = "经理批准了计划。"
    ),
    Exercise(
        id = "u184_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我给你点赞。",
        targetPinyin = "Wǒ gěi nǐ diǎnzàn.",
        targetTranslation = "Saya memberi jempol untukmu.",
        sentenceWithBlank = "____ 给 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "点赞。:diǎnzàn.", "给:gěi", "你:nǐ"),
        correctAnswer = "我,点赞。",
        audioToSpeak = "我给你点赞。"
    ),
    Exercise(
        id = "u184_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经理批准了计划。",
        targetPinyin = "Jīnglǐ pīzhǔn le jìhuà.",
        targetTranslation = "Manajer menyetujui rencana tersebut.",
        sentenceWithBlank = "____ 批准 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经理:Jīnglǐ", "计划。:jìhuà.", "批准:pīzhǔn", "了:le"),
        correctAnswer = "经理,计划。",
        audioToSpeak = "经理批准了计划。"
    ),
    Exercise(
        id = "u184_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批",
        targetPinyin = "pī",
        targetTranslation = "menyetujui (dokumen)",
        correctAnswer = "menyetujui (dokumen)",
        audioToSpeak = "批",
        pictureOptions = listOf(
            PictureOption("u184_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s3_p1_opt1_1", "menyetujui (dokumen)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u184_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u184_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u184_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批准",
        targetPinyin = "pīzhǔn",
        targetTranslation = "menyetujui, mengesahkan",
        correctAnswer = "menyetujui, mengesahkan",
        audioToSpeak = "批准",
        pictureOptions = listOf(
            PictureOption("u184_s3_p1_opt2_1", "menyetujui, mengesahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u184_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u184_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u184_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u184_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点赞",
        targetPinyin = "diǎnzàn",
        targetTranslation = "menyukai, memberi jempol",
        correctAnswer = "menyukai, memberi jempol",
        audioToSpeak = "点赞",
        pictureOptions = listOf(
            PictureOption("u184_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u184_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s3_p1_q3_pc1_opt2", "menyukai, memberi jempol", "", R.drawable.art_time_clock, true),
            PictureOption("u184_s3_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u184_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s3_p1_m3_1", "批", "pī", "menyetujui (dokumen)"),
            MatchPairItem("u184_s3_p1_m3_2", "批准", "pīzhǔn", "menyetujui, mengesahkan"),
            MatchPairItem("u184_s3_p1_m3_3", "点赞", "diǎnzàn", "menyukai, memberi jempol")
        )
    ),

    Exercise(
        id = "u184_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetujui (dokumen)",
        sentenceWithBlank = "批 (________)",
        targetHanzi = "批",
        targetPinyin = "pī",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "批"
    ),

    Exercise(
        id = "u184_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetujui, mengesahkan",
        sentenceWithBlank = "批准 (________)",
        targetHanzi = "批准",
        targetPinyin = "pīzhǔn",
        correctAnswer = "pizhun",
        keyboardKeys = listOf("p", "i", "z", "h", "u", "n", "a", "e", "o", "g", "s", "t"),
        audioToSpeak = "批准"
    ),

    Exercise(
        id = "u184_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 给 你 点赞。",
        targetPinyin = "Wǒ gěi nǐ diǎnzàn.",
        targetTranslation = "Saya memberi jempol untukmu.",
        correctAnswer = "Saya memberi jempol untukmu.",
        audioToSpeak = "我给你点赞。",
        options = listOf(
            "Saya memberi jempol untukmu.",
            "Sudut pandang ini sangat masuk akal.",
            "Manajer menyetujui rencana tersebut.",
            "Guru sudah menyetujui izin libur saya."
        )
    ),

    Exercise(
        id = "u184_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经理 批准 了 计划。",
        targetPinyin = "Jīnglǐ pīzhǔn le jìhuà.",
        targetTranslation = "Manajer menyetujui rencana tersebut.",
        correctAnswer = "Manajer menyetujui rencana tersebut.",
        illustrationRes = 0,
        audioToSpeak = "经理批准了计划。",
        options = listOf(
            "Manajer menyetujui rencana tersebut.",
            "Pertunjukan hari ini sangat sempurna.",
            "Lingkungan di sini sangat indah.",
            "Ketinggian gunung ini adalah seribu meter."
        )
    ),

    Exercise(
        id = "u184_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya memberi jempol untukmu.",
        targetHanzi = "我 给 你 点赞。",
        targetPinyin = "Wǒ gěi nǐ diǎnzàn.",
        wordChips = listOf("给:gěi", "你:nǐ", "点赞。:diǎnzàn.", "我:Wǒ"),
        correctAnswer = "我,给,你,点赞。",
        illustrationRes = 0,
        audioToSpeak = "我给你点赞。"
    ),

    Exercise(
        id = "u184_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer menyetujui rencana tersebut.",
        targetHanzi = "经理 批准 了 计划。",
        targetPinyin = "Jīnglǐ pīzhǔn le jìhuà.",
        wordChips = listOf("批准:pīzhǔn", "经理:Jīnglǐ", "了:le", "计划。:jìhuà."),
        correctAnswer = "经理,批准,了,计划。",
        audioToSpeak = "经理批准了计划。"
    )
)

val bab184Stage3Part2Exercises = listOf(
    Exercise(
        id = "u184_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批准",
        targetPinyin = "pīzhǔn",
        targetTranslation = "menyetujui, mengesahkan",
        correctAnswer = "menyetujui, mengesahkan",
        audioToSpeak = "批准",
        pictureOptions = listOf(
            PictureOption("u184_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u184_s3_p2_opt1_1", "menyetujui, mengesahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u184_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u184_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u184_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点赞",
        targetPinyin = "diǎnzàn",
        targetTranslation = "menyukai, memberi jempol",
        correctAnswer = "menyukai, memberi jempol",
        audioToSpeak = "点赞",
        pictureOptions = listOf(
            PictureOption("u184_s3_p2_opt2_1", "menyukai, memberi jempol", "", R.drawable.art_time_clock, true),
            PictureOption("u184_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u184_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批",
        targetPinyin = "pī",
        targetTranslation = "menyetujui (dokumen)",
        correctAnswer = "menyetujui (dokumen)",
        audioToSpeak = "批",
        pictureOptions = listOf(
            PictureOption("u184_s3_p2_q3_pc1_opt2", "menyetujui (dokumen)", "", R.drawable.art_body_mouth, true),
            PictureOption("u184_s3_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s3_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u184_s3_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u184_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s3_p2_m3_1", "批", "pī", "menyetujui (dokumen)"),
            MatchPairItem("u184_s3_p2_m3_2", "批准", "pīzhǔn", "menyetujui, mengesahkan"),
            MatchPairItem("u184_s3_p2_m3_3", "点赞", "diǎnzàn", "menyukai, memberi jempol")
        )
    ),

    Exercise(
        id = "u184_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetujui, mengesahkan",
        sentenceWithBlank = "批准 (________)",
        targetHanzi = "批准",
        targetPinyin = "pīzhǔn",
        correctAnswer = "pizhun",
        keyboardKeys = listOf("p", "i", "z", "h", "u", "n", "a", "e", "o", "g", "s", "t"),
        audioToSpeak = "批准"
    ),

    Exercise(
        id = "u184_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyukai, memberi jempol",
        sentenceWithBlank = "点赞 (________)",
        targetHanzi = "点赞",
        targetPinyin = "diǎnzàn",
        correctAnswer = "dianzan",
        keyboardKeys = listOf("d", "i", "a", "n", "z", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "点赞"
    ),

    Exercise(
        id = "u184_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 已经 批 了 我的 假。",
        targetPinyin = "Lǎoshī yǐjīng pī le wǒde jià.",
        targetTranslation = "Guru sudah menyetujui izin libur saya.",
        correctAnswer = "Guru sudah menyetujui izin libur saya.",
        audioToSpeak = "老师已经批了我的假。",
        options = listOf(
            "Guru sudah menyetujui izin libur saya.",
            "Saya memberi jempol untukmu.",
            "Manajer menyetujui rencana tersebut.",
            "Banyak orang menyukai foto ini."
        )
    ),

    Exercise(
        id = "u184_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 人 为 这张 照片 点赞。",
        targetPinyin = "Hěnduō rén wèi zhèzhāng zhàopiàn diǎnzàn.",
        targetTranslation = "Banyak orang menyukai foto ini.",
        correctAnswer = "Banyak orang menyukai foto ini.",
        illustrationRes = 0,
        audioToSpeak = "很多人为这张照片点赞。",
        options = listOf(
            "Banyak orang menyukai foto ini.",
            "Lingkungan di sini sangat indah.",
            "Ketinggian gunung ini adalah seribu meter.",
            "Tarian yang ia bawakan sangat anggun."
        )
    ),

    Exercise(
        id = "u184_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru sudah menyetujui izin libur saya.",
        targetHanzi = "老师 已经 批 了 我的 假。",
        targetPinyin = "Lǎoshī yǐjīng pī le wǒde jià.",
        wordChips = listOf("假。:jià.", "老师:Lǎoshī", "我的:wǒde", "批:pī", "已经:yǐjīng", "了:le"),
        correctAnswer = "老师,已经,批,了,我的,假。",
        illustrationRes = 0,
        audioToSpeak = "老师已经批了我的假。"
    ),

    Exercise(
        id = "u184_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak orang menyukai foto ini.",
        targetHanzi = "很多 人 为 这张 照片 点赞。",
        targetPinyin = "Hěnduō rén wèi zhèzhāng zhàopiàn diǎnzàn.",
        wordChips = listOf("人:rén", "这张:zhèzhāng", "点赞。:diǎnzàn.", "很多:Hěnduō", "为:wèi", "照片:zhàopiàn"),
        correctAnswer = "很多,人,为,这张,照片,点赞。",
        audioToSpeak = "很多人为这张照片点赞。"
    )
)
