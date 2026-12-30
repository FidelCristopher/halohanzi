package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab133Stage6Part1Exercises = listOf(
    Exercise(
        id = "u133_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "勤洗手能预防感冒。",
        targetPinyin = "Qínxǐshǒu néng yùfáng gǎnmào.",
        targetTranslation = "Rajin cuci tangan bisa mencegah flu.",
        dialogueSpeakerText = "这是我首次坐飞机。",
        dialogueSpeakerPinyin = "Zhèshì wǒ shǒucì zuòfēijī.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("勤洗手:Qínxǐshǒu", "预防:yùfáng", "感冒。:gǎnmào.", "能:néng"),
        correctAnswer = "勤洗手,能,预防,感冒。",
        audioToSpeak = "勤洗手能预防感冒。"
    ),
    Exercise(
        id = "u133_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我首次坐飞机。",
        targetPinyin = "Zhèshì wǒ shǒucì zuòfēijī.",
        targetTranslation = "Ini pertama kalinya saya naik pesawat.",
        dialogueSpeakerText = "勤洗手能预防感冒。",
        dialogueSpeakerPinyin = "Qínxǐshǒu néng yùfáng gǎnmào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坐飞机。:zuòfēijī.", "首次:shǒucì", "这是:Zhèshì", "我:wǒ"),
        correctAnswer = "这是,我,首次,坐飞机。",
        audioToSpeak = "这是我首次坐飞机。"
    ),
    Exercise(
        id = "u133_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "勤洗手能预防感冒。",
        targetPinyin = "Qínxǐshǒu néng yùfáng gǎnmào.",
        targetTranslation = "Rajin cuci tangan bisa mencegah flu.",
        sentenceWithBlank = "____ 能 预防 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("勤洗手:Qínxǐshǒu", "感冒。:gǎnmào.", "预防:yùfáng", "能:néng"),
        correctAnswer = "勤洗手,感冒。",
        audioToSpeak = "勤洗手能预防感冒。"
    ),
    Exercise(
        id = "u133_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我首次坐飞机。",
        targetPinyin = "Zhèshì wǒ shǒucì zuòfēijī.",
        targetTranslation = "Ini pertama kalinya saya naik pesawat.",
        sentenceWithBlank = "____ 我 首次 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "坐飞机。:zuòfēijī.", "首次:shǒucì", "我:wǒ"),
        correctAnswer = "这是,坐飞机。",
        audioToSpeak = "这是我首次坐飞机。"
    ),
    Exercise(
        id = "u133_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预防",
        targetPinyin = "yùfáng",
        targetTranslation = "mencegah",
        correctAnswer = "mencegah",
        audioToSpeak = "预防",
        pictureOptions = listOf(
            PictureOption("u133_s6_p1_opt1_1", "mencegah", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u133_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u133_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u133_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u133_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保险",
        targetPinyin = "bǎoxiǎn",
        targetTranslation = "asuransi; aman",
        correctAnswer = "asuransi; aman",
        audioToSpeak = "保险",
        pictureOptions = listOf(
            PictureOption("u133_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u133_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u133_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u133_s6_p1_opt2_1", "asuransi; aman", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u133_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首次",
        targetPinyin = "shǒucì",
        targetTranslation = "pertama kali",
        correctAnswer = "pertama kali",
        audioToSpeak = "首次",
        pictureOptions = listOf(
            PictureOption("u133_s6_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u133_s6_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u133_s6_p1_q3_pc1_opt1", "pertama kali", "", R.drawable.art_pos_front, true),
            PictureOption("u133_s6_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u133_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s6_p1_m3_1", "预防", "yùfáng", "mencegah"),
            MatchPairItem("u133_s6_p1_m3_2", "保险", "bǎoxiǎn", "asuransi; aman"),
            MatchPairItem("u133_s6_p1_m3_3", "首次", "shǒucì", "pertama kali")
        )
    ),

    Exercise(
        id = "u133_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencegah",
        sentenceWithBlank = "预防 (________)",
        targetHanzi = "预防",
        targetPinyin = "yùfáng",
        correctAnswer = "yufang",
        keyboardKeys = listOf("y", "u", "f", "a", "n", "g", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "预防"
    ),

    Exercise(
        id = "u133_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asuransi; aman",
        sentenceWithBlank = "保险 (________)",
        targetHanzi = "保险",
        targetPinyin = "bǎoxiǎn",
        correctAnswer = "baoxian",
        keyboardKeys = listOf("b", "a", "o", "x", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "保险"
    ),

    Exercise(
        id = "u133_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "勤洗手 能 预防 感冒。",
        targetPinyin = "Qínxǐshǒu néng yùfáng gǎnmào.",
        targetTranslation = "Rajin cuci tangan bisa mencegah flu.",
        correctAnswer = "Rajin cuci tangan bisa mencegah flu.",
        audioToSpeak = "勤洗手能预防感冒。",
        options = listOf(
            "Rajin cuci tangan bisa mencegah flu.",
            "Jangan menyakiti hewan kecil.",
            "Polusi udara akan membahayakan kesehatan masyarakat.",
            "Kalimat itu tanpa sengaja melukai harga dirinya."
        )
    ),

    Exercise(
        id = "u133_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 我 首次 坐飞机。",
        targetPinyin = "Zhèshì wǒ shǒucì zuòfēijī.",
        targetTranslation = "Ini pertama kalinya saya naik pesawat.",
        correctAnswer = "Ini pertama kalinya saya naik pesawat.",
        illustrationRes = 0,
        audioToSpeak = "这是我首次坐飞机。",
        options = listOf(
            "Ini pertama kalinya saya naik pesawat.",
            "Rajin cuci tangan bisa mencegah flu.",
            "Berwisata ke luar negeri sebaiknya membeli asuransi kesehatan.",
            "Banyak minum air hangat membantu mencegah flu musim dingin."
        )
    ),

    Exercise(
        id = "u133_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rajin cuci tangan bisa mencegah flu.",
        targetHanzi = "勤洗手 能 预防 感冒。",
        targetPinyin = "Qínxǐshǒu néng yùfáng gǎnmào.",
        wordChips = listOf("勤洗手:Qínxǐshǒu", "预防:yùfáng", "感冒。:gǎnmào.", "能:néng"),
        correctAnswer = "勤洗手,能,预防,感冒。",
        illustrationRes = 0,
        audioToSpeak = "勤洗手能预防感冒。"
    ),

    Exercise(
        id = "u133_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini pertama kalinya saya naik pesawat.",
        targetHanzi = "这是 我 首次 坐飞机。",
        targetPinyin = "Zhèshì wǒ shǒucì zuòfēijī.",
        wordChips = listOf("坐飞机。:zuòfēijī.", "首次:shǒucì", "这是:Zhèshì", "我:wǒ"),
        correctAnswer = "这是,我,首次,坐飞机。",
        audioToSpeak = "这是我首次坐飞机。"
    )
)

val bab133Stage6Part2Exercises = listOf(
    Exercise(
        id = "u133_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保险",
        targetPinyin = "bǎoxiǎn",
        targetTranslation = "asuransi; aman",
        correctAnswer = "asuransi; aman",
        audioToSpeak = "保险",
        pictureOptions = listOf(
            PictureOption("u133_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u133_s6_p2_opt1_1", "asuransi; aman", "", R.drawable.art_work_clipboard, true),
            PictureOption("u133_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u133_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u133_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首次",
        targetPinyin = "shǒucì",
        targetTranslation = "pertama kali",
        correctAnswer = "pertama kali",
        audioToSpeak = "首次",
        pictureOptions = listOf(
            PictureOption("u133_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u133_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u133_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u133_s6_p2_opt2_1", "pertama kali", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u133_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预防",
        targetPinyin = "yùfáng",
        targetTranslation = "mencegah",
        correctAnswer = "mencegah",
        audioToSpeak = "预防",
        pictureOptions = listOf(
            PictureOption("u133_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u133_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u133_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u133_s6_p2_q3_pc1_opt2", "mencegah", "", R.drawable.art_tour_flight_ticket, true)
        )
    ),
    Exercise(
        id = "u133_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s6_p2_m3_1", "预防", "yùfáng", "mencegah"),
            MatchPairItem("u133_s6_p2_m3_2", "保险", "bǎoxiǎn", "asuransi; aman"),
            MatchPairItem("u133_s6_p2_m3_3", "首次", "shǒucì", "pertama kali")
        )
    ),

    Exercise(
        id = "u133_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asuransi; aman",
        sentenceWithBlank = "保险 (________)",
        targetHanzi = "保险",
        targetPinyin = "bǎoxiǎn",
        correctAnswer = "baoxian",
        keyboardKeys = listOf("b", "a", "o", "x", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "保险"
    ),

    Exercise(
        id = "u133_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertama kali",
        sentenceWithBlank = "首次 (________)",
        targetHanzi = "首次",
        targetPinyin = "shǒucì",
        correctAnswer = "shouci",
        keyboardKeys = listOf("s", "h", "o", "u", "c", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "首次"
    ),

    Exercise(
        id = "u133_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国 旅游 最好买 一份 医疗 保险。",
        targetPinyin = "Chūguó lǚyóu zuìhǎomǎi yífèn yīliáo bǎoxiǎn.",
        targetTranslation = "Berwisata ke luar negeri sebaiknya membeli asuransi kesehatan.",
        correctAnswer = "Berwisata ke luar negeri sebaiknya membeli asuransi kesehatan.",
        audioToSpeak = "出国旅游最好买一份医疗保险。",
        options = listOf(
            "Berwisata ke luar negeri sebaiknya membeli asuransi kesehatan.",
            "Polusi udara akan membahayakan kesehatan masyarakat.",
            "Kalimat itu tanpa sengaja melukai harga dirinya.",
            "Merokok berbahaya bagi tubuh."
        )
    ),

    Exercise(
        id = "u133_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多喝 温水 有助于 预防 冬季 感冒。",
        targetPinyin = "Duōhē wēnshuǐ yǒuzhùyú yùfáng dōngjì gǎnmào.",
        targetTranslation = "Banyak minum air hangat membantu mencegah flu musim dingin.",
        correctAnswer = "Banyak minum air hangat membantu mencegah flu musim dingin.",
        illustrationRes = 0,
        audioToSpeak = "多喝温水有助于预防冬季感冒。",
        options = listOf(
            "Banyak minum air hangat membantu mencegah flu musim dingin.",
            "Ini pertama kalinya saya naik pesawat.",
            "Berwisata ke luar negeri sebaiknya membeli asuransi kesehatan.",
            "Syal ini sangat hangat."
        )
    ),

    Exercise(
        id = "u133_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berwisata ke luar negeri sebaiknya membeli asuransi kesehatan.",
        targetHanzi = "出国 旅游 最好买 一份 医疗 保险。",
        targetPinyin = "Chūguó lǚyóu zuìhǎomǎi yífèn yīliáo bǎoxiǎn.",
        wordChips = listOf("保险。:bǎoxiǎn.", "出国:Chūguó", "旅游:lǚyóu", "一份:yífèn", "最好买:zuìhǎomǎi", "医疗:yīliáo"),
        correctAnswer = "出国,旅游,最好买,一份,医疗,保险。",
        illustrationRes = 0,
        audioToSpeak = "出国旅游最好买一份医疗保险。"
    ),

    Exercise(
        id = "u133_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak minum air hangat membantu mencegah flu musim dingin.",
        targetHanzi = "多喝 温水 有助于 预防 冬季 感冒。",
        targetPinyin = "Duōhē wēnshuǐ yǒuzhùyú yùfáng dōngjì gǎnmào.",
        wordChips = listOf("感冒。:gǎnmào.", "有助于:yǒuzhùyú", "冬季:dōngjì", "温水:wēnshuǐ", "预防:yùfáng", "多喝:Duōhē"),
        correctAnswer = "多喝,温水,有助于,预防,冬季,感冒。",
        audioToSpeak = "多喝温水有助于预防冬季感冒。"
    )
)
