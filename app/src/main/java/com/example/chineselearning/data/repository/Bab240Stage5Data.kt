package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 240 - Stage 5: Berdebat, Memperebutkan & Di Tempat
 * Kosakata: 争吵 (zhēngchǎo), 争夺 (zhēngduó), 当场 (dāngchǎng)
 */

val bab240Stage5Part1Exercises = listOf(
    Exercise(
        id = "u240_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "遇到分歧要冷静沟通不要争吵",
        targetPinyin = "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo",
        targetTranslation = "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.",
        dialogueSpeakerText = "两支强队正在决赛中争夺冠军",
        dialogueSpeakerPinyin = "Liǎngzhī qiángduì zhèngzài juésài zhōng zhēngduó guànjūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:yào", "分歧:fēnqí", "沟通:gōutōng", "遇到:Yùdào", "冷静:lěngjìng", "争吵:zhēngchǎo", "不要:búyào"),
        correctAnswer = "遇到,分歧,要,冷静,沟通,不要,争吵",
        audioToSpeak = "遇到分歧要冷静沟通不要争吵。"
    ),
    Exercise(
        id = "u240_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "两支强队正在决赛中争夺冠军",
        targetPinyin = "Liǎngzhī qiángduì zhèngzài juésài zhōng zhēngduó guànjūn",
        targetTranslation = "Dua tim kuat sedang memperebutkan gelar juara di babak final.",
        dialogueSpeakerText = "遇到分歧要冷静沟通不要争吵",
        dialogueSpeakerPinyin = "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正在:zhèngzài", "强队:qiángduì", "两支:Liǎngzhī", "争夺:zhēngduó", "决赛:juésài", "中:zhōng", "冠军:guànjūn"),
        correctAnswer = "两支,强队,正在,决赛,中,争夺,冠军",
        audioToSpeak = "两支强队正在决赛中争夺冠军。"
    ),
    Exercise(
        id = "u240_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "遇到分歧要冷静沟通不要争吵",
        targetPinyin = "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo",
        targetTranslation = "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.",
        sentenceWithBlank = "____ 分歧 要 冷静 沟通 不要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("遇到:Yùdào", "争吵:zhēngchǎo", "要:yào", "分歧:fēnqí"),
        correctAnswer = "遇到,争吵",
        audioToSpeak = "遇到分歧要冷静沟通不要争吵。"
    ),
    Exercise(
        id = "u240_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "两支强队正在决赛中争夺冠军",
        targetPinyin = "Liǎngzhī qiángduì zhèngzài juésài zhōng zhēngduó guànjūn",
        targetTranslation = "Dua tim kuat sedang memperebutkan gelar juara di babak final.",
        sentenceWithBlank = "____ 强队 正在 决赛 中 争夺 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("两支:Liǎngzhī", "冠军:guànjūn", "正在:zhèngzài", "强队:qiángduì"),
        correctAnswer = "两支,冠军",
        audioToSpeak = "两支强队正在决赛中争夺冠军。"
    ),
    Exercise(
        id = "u240_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争吵",
        targetPinyin = "zhēngchǎo",
        targetTranslation = "berdebat / bertengkar",
        correctAnswer = "berdebat / bertengkar",
        audioToSpeak = "争吵",
        pictureOptions = listOf(
            PictureOption("u240_s5_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u240_s5_p1_p1_1", "berdebat / bertengkar", "", R.drawable.art_social_discussion, true),
            PictureOption("u240_s5_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u240_s5_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u240_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争夺",
        targetPinyin = "zhēngduó",
        targetTranslation = "memperebutkan",
        correctAnswer = "memperebutkan",
        audioToSpeak = "争夺",
        pictureOptions = listOf(
            PictureOption("u240_s5_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u240_s5_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u240_s5_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u240_s5_p1_p2_1", "memperebutkan", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u240_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s5_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u240_s5_p1_q3_pc1_opt4", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s5_p1_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u240_s5_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u240_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s5_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u240_s5_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u240_s5_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u240_s5_p1_q3_pc2_opt1", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u240_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s5_p1_q3_1", "争吵", "zhēngchǎo", "berdebat / bertengkar"),
            MatchPairItem("u240_s5_p1_q3_2", "争夺", "zhēngduó", "memperebutkan"),
            MatchPairItem("u240_s5_p1_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s5_p1_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdebat / bertengkar",
        sentenceWithBlank = "争吵 (________)",
        targetHanzi = "争吵",
        targetPinyin = "zhēngchǎo",
        correctAnswer = "zhengchao",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "c", "a", "o", "i", "u", "b", "d"),
        audioToSpeak = "争吵"
    ),
    Exercise(
        id = "u240_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperebutkan",
        sentenceWithBlank = "争夺 (________)",
        targetHanzi = "争夺",
        targetPinyin = "zhēngduó",
        correctAnswer = "zhengduo",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "d", "u", "o", "a", "i", "b", "j"),
        audioToSpeak = "争夺"
    ),
    Exercise(
        id = "u240_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 分歧 要 冷静 沟通 不要 争吵",
        targetPinyin = "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo",
        targetTranslation = "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.",
        options = listOf(
            "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.",
        audioToSpeak = "遇到分歧要冷静沟通不要争吵。"
    ),
    Exercise(
        id = "u240_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两支 强队 正在 决赛 中 争夺 冠军",
        targetPinyin = "Liǎngzhī qiángduì zhèngzài juésài zhōng zhēngduó guànjūn",
        targetTranslation = "Dua tim kuat sedang memperebutkan gelar juara di babak final.",
        options = listOf(
            "Dua tim kuat sedang memperebutkan gelar juara di babak final.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dua tim kuat sedang memperebutkan gelar juara di babak final.",
        audioToSpeak = "两支强队正在决赛中争夺冠军。"
    ),
    Exercise(
        id = "u240_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到 分歧 要 冷静 沟通 不要 争吵",
        targetPinyin = "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo",
        targetTranslation = "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.",
        sentenceWithBlank = "Arti dari 「争吵」 adalah ________.",
        options = listOf("produk olahan", "mempromosikan", "berdebat", "laris manis"),
        correctAnswer = "berdebat",
        audioToSpeak = "遇到分歧要冷静沟通不要争吵。"
    ),
    Exercise(
        id = "u240_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.",
        targetHanzi = "遇到 分歧 要 冷静 沟通 不要 争吵",
        targetPinyin = "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo",
        wordChips = listOf("要:yào", "分歧:fēnqí", "沟通:gōutōng", "遇到:Yùdào", "冷静:lěngjìng", "争吵:zhēngchǎo", "不要:búyào"),
        correctAnswer = "遇到,分歧,要,冷静,沟通,不要,争吵",
        illustrationRes = 0,
        audioToSpeak = "遇到分歧要冷静沟通不要争吵。"
    ),
    Exercise(
        id = "u240_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dua tim kuat sedang memperebutkan gelar juara di babak final.",
        targetHanzi = "两支 强队 正在 决赛 中 争夺 冠军",
        targetPinyin = "Liǎngzhī qiángduì zhèngzài juésài zhōng zhēngduó guànjūn",
        wordChips = listOf("正在:zhèngzài", "强队:qiángduì", "两支:Liǎngzhī", "争夺:zhēngduó", "决赛:juésài", "中:zhōng", "冠军:guànjūn"),
        correctAnswer = "两支,强队,正在,决赛,中,争夺,冠军",
        audioToSpeak = "两支强队正在决赛中争夺冠军。"
    )
)

val bab240Stage5Part2Exercises = listOf(
    Exercise(
        id = "u240_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争夺",
        targetPinyin = "zhēngduó",
        targetTranslation = "memperebutkan",
        correctAnswer = "memperebutkan",
        audioToSpeak = "争夺",
        pictureOptions = listOf(
            PictureOption("u240_s5_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u240_s5_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u240_s5_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u240_s5_p2_p1_1", "memperebutkan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u240_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当场",
        targetPinyin = "dāngchǎng",
        targetTranslation = "di tempat / seketika",
        correctAnswer = "di tempat / seketika",
        audioToSpeak = "当场",
        pictureOptions = listOf(
            PictureOption("u240_s5_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u240_s5_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u240_s5_p2_p2_1", "di tempat / seketika", "", R.drawable.art_city_plaza, true),
            PictureOption("u240_s5_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u240_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s5_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u240_s5_p2_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u240_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u240_s5_p2_q3_pc1_opt3", "laris manis", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u240_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s5_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u240_s5_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u240_s5_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u240_s5_p2_q3_pc2_opt4", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u240_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s5_p2_q3_1", "争夺", "zhēngduó", "memperebutkan"),
            MatchPairItem("u240_s5_p2_q3_2", "当场", "dāngchǎng", "di tempat / seketika"),
            MatchPairItem("u240_s5_p2_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s5_p2_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperebutkan",
        sentenceWithBlank = "争夺 (________)",
        targetHanzi = "争夺",
        targetPinyin = "zhēngduó",
        correctAnswer = "zhengduo",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "d", "u", "o", "a", "i", "b", "j"),
        audioToSpeak = "争夺"
    ),
    Exercise(
        id = "u240_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tempat / seketika",
        sentenceWithBlank = "当场 (________)",
        targetHanzi = "当场",
        targetPinyin = "dāngchǎng",
        correctAnswer = "dangchang",
        keyboardKeys = listOf("d", "a", "n", "g", "c", "h", "e", "i", "o", "u", "b", "j"),
        audioToSpeak = "当场"
    ),
    Exercise(
        id = "u240_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "魔术师 的 表演 赢得 了 观众 当场 喝彩",
        targetPinyin = "Móshùshī de biǎoyǎn yíngdé le guānzhòng dāngchǎng hècǎi",
        targetTranslation = "Pertunjukan pesulap itu langsung mendapat sorakan penonton di tempat.",
        options = listOf(
            "Pertunjukan pesulap itu langsung mendapat sorakan penonton di tempat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertunjukan pesulap itu langsung mendapat sorakan penonton di tempat.",
        audioToSpeak = "魔术师的表演赢得了观众当场喝彩。"
    ),
    Exercise(
        id = "u240_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "比赛 结束 后 裁判 当场 宣布 了 成绩",
        targetPinyin = "Bǐsài jiéshù hòu cáipàn dāngchǎng xuānbù le chéngjì",
        targetTranslation = "Setelah pertandingan usai, wasit langsung mengumumkan hasil di tempat.",
        options = listOf(
            "Setelah pertandingan usai, wasit langsung mengumumkan hasil di tempat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah pertandingan usai, wasit langsung mengumumkan hasil di tempat.",
        audioToSpeak = "比赛结束后裁判当场宣布了成绩。"
    ),
    Exercise(
        id = "u240_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "魔术师 的 表演 赢得 了 观众 当场 喝彩",
        targetPinyin = "Móshùshī de biǎoyǎn yíngdé le guānzhòng dāngchǎng hècǎi",
        targetTranslation = "Pertunjukan pesulap itu langsung mendapat sorakan penonton di tempat.",
        sentenceWithBlank = "Arti dari 「争夺」 adalah ________.",
        options = listOf("mempromosikan", "produk olahan", "laris manis", "memperebutkan"),
        correctAnswer = "memperebutkan",
        audioToSpeak = "魔术师的表演赢得了观众当场喝彩。"
    ),
    Exercise(
        id = "u240_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertunjukan pesulap itu langsung mendapat sorakan penonton di tempat.",
        targetHanzi = "魔术师 的 表演 赢得 了 观众 当场 喝彩",
        targetPinyin = "Móshùshī de biǎoyǎn yíngdé le guānzhòng dāngchǎng hècǎi",
        wordChips = listOf("了:le", "的:de", "观众:guānzhòng", "喝彩:hècǎi", "当场:dāngchǎng", "魔术师:Móshùshī", "表演:biǎoyǎn", "赢得:yíngdé"),
        correctAnswer = "魔术师,的,表演,赢得,了,观众,当场,喝彩",
        illustrationRes = 0,
        audioToSpeak = "魔术师的表演赢得了观众当场喝彩。"
    ),
    Exercise(
        id = "u240_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah pertandingan usai, wasit langsung mengumumkan hasil di tempat.",
        targetHanzi = "比赛 结束 后 裁判 当场 宣布 了 成绩",
        targetPinyin = "Bǐsài jiéshù hòu cáipàn dāngchǎng xuānbù le chéngjì",
        wordChips = listOf("后:hòu", "成绩:chéngjì", "比赛:Bǐsài", "当场:dāngchǎng", "了:le", "裁判:cáipàn", "宣布:xuānbù", "结束:jiéshù"),
        correctAnswer = "比赛,结束,后,裁判,当场,宣布,了,成绩",
        audioToSpeak = "比赛结束后裁判当场宣布了成绩。"
    )
)
