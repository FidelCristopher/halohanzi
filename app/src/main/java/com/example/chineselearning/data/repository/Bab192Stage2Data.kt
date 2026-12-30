package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab192Stage2Part1Exercises = listOf(
    Exercise(
        id = "u192_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "掌握沟通技巧对工作很有帮助",
        targetPinyin = "Zhǎngwò gōutōng jìqiǎo duì gōngzuò hěn yǒu bāngzhù",
        targetTranslation = "Menguasai teknik komunikasi sangat membantu pekerjaan.",
        dialogueSpeakerText = "老工匠传承了传统的雕刻技艺",
        dialogueSpeakerPinyin = "Lǎo gōngjiàng chuánchéng le chuántǒng de diāokè jìyì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("对:duì", "工作:gōngzuò", "技巧:jìqiǎo", "很:hěn", "有:yǒu", "帮助:bāngzhù", "沟通:gōutōng", "掌握:Zhǎngwò"),
        correctAnswer = "掌握,沟通,技巧,对,工作,很,有,帮助",
        audioToSpeak = "掌握沟通技巧对工作很有帮助"
    ),
    Exercise(
        id = "u192_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老工匠传承了传统的雕刻技艺",
        targetPinyin = "Lǎo gōngjiàng chuánchéng le chuántǒng de diāokè jìyì",
        targetTranslation = "Pengrajin tua itu mewariskan keahlian ukir tradisional.",
        dialogueSpeakerText = "掌握沟通技巧对工作很有帮助",
        dialogueSpeakerPinyin = "Zhǎngwò gōutōng jìqiǎo duì gōngzuò hěn yǒu bāngzhù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("传统:chuántǒng", "技艺:jìyì", "了:le", "工匠:gōngjiàng", "雕刻:diāokè", "老:Lǎo", "的:de", "传承:chuánchéng"),
        correctAnswer = "老,工匠,传承,了,传统,的,雕刻,技艺",
        audioToSpeak = "老工匠传承了传统的雕刻技艺"
    ),
    Exercise(
        id = "u192_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "掌握沟通技巧对工作很有帮助",
        targetPinyin = "Zhǎngwò gōutōng jìqiǎo duì gōngzuò hěn yǒu bāngzhù",
        targetTranslation = "Menguasai teknik komunikasi sangat membantu pekerjaan.",
        sentenceWithBlank = "____ 沟通 技巧 对 工作 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("掌握:Zhǎngwò", "帮助:bāngzhù", "对:duì", "工作:gōngzuò"),
        correctAnswer = "掌握,帮助",
        audioToSpeak = "掌握沟通技巧对工作很有帮助"
    ),
    Exercise(
        id = "u192_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老工匠传承了传统的雕刻技艺",
        targetPinyin = "Lǎo gōngjiàng chuánchéng le chuántǒng de diāokè jìyì",
        targetTranslation = "Pengrajin tua itu mewariskan keahlian ukir tradisional.",
        sentenceWithBlank = "____ 工匠 传承 了 传统 的 雕刻 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老:Lǎo", "技艺:jìyì", "传统:chuántǒng", "了:le"),
        correctAnswer = "老,技艺",
        audioToSpeak = "老工匠传承了传统的雕刻技艺"
    ),
    Exercise(
        id = "u192_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技巧",
        targetPinyin = "jìqiǎo",
        targetTranslation = "teknik / trik",
        correctAnswer = "teknik / trik",
        audioToSpeak = "技巧",
        pictureOptions = listOf(
            PictureOption("u192_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u192_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u192_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u192_s2_p1_opt1_1", "teknik / trik", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u192_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技艺",
        targetPinyin = "jìyì",
        targetTranslation = "keahlian / keterampilan seni",
        correctAnswer = "keahlian / keterampilan seni",
        audioToSpeak = "技艺",
        pictureOptions = listOf(
            PictureOption("u192_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u192_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u192_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u192_s2_p1_opt2_1", "keahlian / keterampilan seni", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u192_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巧妙",
        targetPinyin = "qiǎomiào",
        targetTranslation = "cerdik / pintar sekali",
        correctAnswer = "cerdik / pintar sekali",
        audioToSpeak = "巧妙",
        pictureOptions = listOf(
            PictureOption("u192_s2_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u192_s2_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u192_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u192_s2_p1_q3_pc1_opt4", "cerdik / pintar sekali", "", R.drawable.art_expr_wow, true)
        )
    ),
    Exercise(
        id = "u192_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s2_p1_m3_1", "技巧", "jìqiǎo", "teknik / trik"),
            MatchPairItem("u192_s2_p1_m3_2", "技艺", "jìyì", "keahlian / keterampilan seni"),
            MatchPairItem("u192_s2_p1_m3_3", "巧妙", "qiǎomiào", "cerdik / pintar sekali")
        )
    ),

    Exercise(
        id = "u192_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teknik / trik",
        sentenceWithBlank = "技巧 (________)",
        targetHanzi = "技巧",
        targetPinyin = "jìqiǎo",
        correctAnswer = "jiqiao",
        keyboardKeys = listOf("j", "i", "q", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "技巧"
    ),

    Exercise(
        id = "u192_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keahlian / keterampilan seni",
        sentenceWithBlank = "技艺 (________)",
        targetHanzi = "技艺",
        targetPinyin = "jìyì",
        correctAnswer = "jiyi",
        keyboardKeys = listOf("j", "i", "y", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "技艺"
    ),

    Exercise(
        id = "u192_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "掌握 沟通 技巧 对 工作 很 有 帮助",
        targetPinyin = "Zhǎngwò gōutōng jìqiǎo duì gōngzuò hěn yǒu bāngzhù",
        targetTranslation = "Menguasai teknik komunikasi sangat membantu pekerjaan.",
        correctAnswer = "Menguasai teknik komunikasi sangat membantu pekerjaan.",
        audioToSpeak = "掌握沟通技巧对工作很有帮助",
        options = listOf(
            "Menguasai teknik komunikasi sangat membantu pekerjaan.",
            "Konsep desain ini sangat cerdik.",
            "Banyak berlatih baru bisa meningkatkan teknik menulis.",
            "Setiap anak memiliki potensi tak terbatas."
        )
    ),

    Exercise(
        id = "u192_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老 工匠 传承 了 传统 的 雕刻 技艺",
        targetPinyin = "Lǎo gōngjiàng chuánchéng le chuántǒng de diāokè jìyì",
        targetTranslation = "Pengrajin tua itu mewariskan keahlian ukir tradisional.",
        correctAnswer = "Pengrajin tua itu mewariskan keahlian ukir tradisional.",
        illustrationRes = 0,
        audioToSpeak = "老工匠传承了传统的雕刻技艺",
        options = listOf(
            "Pengrajin tua itu mewariskan keahlian ukir tradisional.",
            "Menguasai sebuah bahasa butuh usaha tekun.",
            "Petikan gitar seniman jalanan itu sangat merdu.",
            "Pasar wisata kota ini potensinya sangat besar."
        )
    ),

    Exercise(
        id = "u192_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menguasai teknik komunikasi sangat membantu pekerjaan.",
        targetHanzi = "掌握 沟通 技巧 对 工作 很 有 帮助",
        targetPinyin = "Zhǎngwò gōutōng jìqiǎo duì gōngzuò hěn yǒu bāngzhù",
        wordChips = listOf("对:duì", "工作:gōngzuò", "技巧:jìqiǎo", "很:hěn", "有:yǒu", "帮助:bāngzhù", "沟通:gōutōng", "掌握:Zhǎngwò"),
        correctAnswer = "掌握,沟通,技巧,对,工作,很,有,帮助",
        illustrationRes = 0,
        audioToSpeak = "掌握沟通技巧对工作很有帮助"
    ),

    Exercise(
        id = "u192_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengrajin tua itu mewariskan keahlian ukir tradisional.",
        targetHanzi = "老 工匠 传承 了 传统 的 雕刻 技艺",
        targetPinyin = "Lǎo gōngjiàng chuánchéng le chuántǒng de diāokè jìyì",
        wordChips = listOf("传统:chuántǒng", "技艺:jìyì", "了:le", "工匠:gōngjiàng", "雕刻:diāokè", "老:Lǎo", "的:de", "传承:chuánchéng"),
        correctAnswer = "老,工匠,传承,了,传统,的,雕刻,技艺",
        audioToSpeak = "老工匠传承了传统的雕刻技艺"
    )
)

val bab192Stage2Part2Exercises = listOf(
    Exercise(
        id = "u192_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技艺",
        targetPinyin = "jìyì",
        targetTranslation = "keahlian / keterampilan seni",
        correctAnswer = "keahlian / keterampilan seni",
        audioToSpeak = "技艺",
        pictureOptions = listOf(
            PictureOption("u192_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u192_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u192_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u192_s2_p2_opt1_1", "keahlian / keterampilan seni", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u192_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巧妙",
        targetPinyin = "qiǎomiào",
        targetTranslation = "cerdik / pintar sekali",
        correctAnswer = "cerdik / pintar sekali",
        audioToSpeak = "巧妙",
        pictureOptions = listOf(
            PictureOption("u192_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u192_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u192_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u192_s2_p2_opt2_1", "cerdik / pintar sekali", "", R.drawable.art_expr_wow, true)
        )
    ),

    Exercise(
        id = "u192_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技巧",
        targetPinyin = "jìqiǎo",
        targetTranslation = "teknik / trik",
        correctAnswer = "teknik / trik",
        audioToSpeak = "技巧",
        pictureOptions = listOf(
            PictureOption("u192_s2_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u192_s2_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u192_s2_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u192_s2_p2_q3_pc1_opt2", "teknik / trik", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u192_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s2_p2_m3_1", "技巧", "jìqiǎo", "teknik / trik"),
            MatchPairItem("u192_s2_p2_m3_2", "技艺", "jìyì", "keahlian / keterampilan seni"),
            MatchPairItem("u192_s2_p2_m3_3", "巧妙", "qiǎomiào", "cerdik / pintar sekali")
        )
    ),

    Exercise(
        id = "u192_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keahlian / keterampilan seni",
        sentenceWithBlank = "技艺 (________)",
        targetHanzi = "技艺",
        targetPinyin = "jìyì",
        correctAnswer = "jiyi",
        keyboardKeys = listOf("j", "i", "y", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "技艺"
    ),

    Exercise(
        id = "u192_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerdik / pintar sekali",
        sentenceWithBlank = "巧妙 (________)",
        targetHanzi = "巧妙",
        targetPinyin = "qiǎomiào",
        correctAnswer = "qiaomiao",
        keyboardKeys = listOf("q", "i", "a", "o", "m", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "巧妙"
    ),

    Exercise(
        id = "u192_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 设计 构思 非常 巧妙",
        targetPinyin = "Zhège shèjì gòusī fēicháng qiǎomiào",
        targetTranslation = "Konsep desain ini sangat cerdik.",
        correctAnswer = "Konsep desain ini sangat cerdik.",
        audioToSpeak = "这个设计构思非常巧妙",
        options = listOf(
            "Konsep desain ini sangat cerdik.",
            "Banyak berlatih baru bisa meningkatkan teknik menulis.",
            "Setiap anak memiliki potensi tak terbatas.",
            "Menguasai sebuah bahasa butuh usaha tekun."
        )
    ),

    Exercise(
        id = "u192_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 练习 才 能 提高 写作 技巧",
        targetPinyin = "Duō liànxí cái néng tígāo xiězuò jìqiǎo",
        targetTranslation = "Banyak berlatih baru bisa meningkatkan teknik menulis.",
        correctAnswer = "Banyak berlatih baru bisa meningkatkan teknik menulis.",
        illustrationRes = 0,
        audioToSpeak = "多练习才能提高写作技巧",
        options = listOf(
            "Banyak berlatih baru bisa meningkatkan teknik menulis.",
            "Petikan gitar seniman jalanan itu sangat merdu.",
            "Pasar wisata kota ini potensinya sangat besar.",
            "Produk perawatan kulit ini memakai bahan alami."
        )
    ),

    Exercise(
        id = "u192_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Konsep desain ini sangat cerdik.",
        targetHanzi = "这个 设计 构思 非常 巧妙",
        targetPinyin = "Zhège shèjì gòusī fēicháng qiǎomiào",
        wordChips = listOf("这个:Zhège", "设计:shèjì", "构思:gòusī", "巧妙:qiǎomiào", "非常:fēicháng"),
        correctAnswer = "这个,设计,构思,非常,巧妙",
        illustrationRes = 0,
        audioToSpeak = "这个设计构思非常巧妙"
    ),

    Exercise(
        id = "u192_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak berlatih baru bisa meningkatkan teknik menulis.",
        targetHanzi = "多 练习 才 能 提高 写作 技巧",
        targetPinyin = "Duō liànxí cái néng tígāo xiězuò jìqiǎo",
        wordChips = listOf("技巧:jìqiǎo", "练习:liànxí", "多:Duō", "写作:xiězuò", "能:néng", "提高:tígāo", "才:cái"),
        correctAnswer = "多,练习,才,能,提高,写作,技巧",
        audioToSpeak = "多练习才能提高写作技巧"
    )
)
