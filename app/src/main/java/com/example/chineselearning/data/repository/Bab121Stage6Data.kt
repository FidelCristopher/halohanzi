package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab121Stage6Part1Exercises = listOf(
    Exercise(
        id = "u121_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹很独立。",
        targetPinyin = "Mèimei hěn dúlì.",
        targetTranslation = "Adik perempuan sangat mandiri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妹妹:Mèimei", "独立。:dúlì.", "很:hěn"),
        correctAnswer = "妹妹,很,独立。",
        audioToSpeak = "妹妹很独立。"
    ),
    Exercise(
        id = "u121_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你真了不起！",
        targetPinyin = "Nǐ zhēn liǎobuqǐ!",
        targetTranslation = "Kamu sungguh luar biasa!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:Nǐ", "真:zhēn", "了不起！:liǎobuqǐ!"),
        correctAnswer = "你,真,了不起！",
        audioToSpeak = "你真了不起！"
    ),
    Exercise(
        id = "u121_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹很独立。",
        targetPinyin = "Mèimei hěn dúlì.",
        targetTranslation = "Adik perempuan sangat mandiri.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "独立。:dúlì.", "很:hěn", "你:Nǐ"),
        correctAnswer = "妹妹,独立。",
        audioToSpeak = "妹妹很独立。"
    ),
    Exercise(
        id = "u121_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你真了不起！",
        targetPinyin = "Nǐ zhēn liǎobuqǐ!",
        targetTranslation = "Kamu sungguh luar biasa!",
        sentenceWithBlank = "____ 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了不起！:liǎobuqǐ!", "真:zhēn", "妹妹:Mèimei"),
        correctAnswer = "你,了不起！",
        audioToSpeak = "你真了不起！"
    ),
    Exercise(
        id = "u121_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独立",
        targetPinyin = "dúlì",
        targetTranslation = "Mandiri",
        correctAnswer = "Mandiri",
        audioToSpeak = "独立",
        pictureOptions = listOf(
            PictureOption("u121_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u121_s6_p1_opt1_1", "Mandiri", "", R.drawable.art_person_single, true),
            PictureOption("u121_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u121_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u121_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "了不起",
        targetPinyin = "liǎobuqǐ",
        targetTranslation = "Hebat / luar biasa",
        correctAnswer = "Hebat / luar biasa",
        audioToSpeak = "了不起",
        pictureOptions = listOf(
            PictureOption("u121_s6_p1_opt2_1", "Hebat / luar biasa", "", R.drawable.art_expr_wow, true),
            PictureOption("u121_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u121_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u121_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u121_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s6_p1_m3_1", "独立", "dúlì", "Mandiri"),
            MatchPairItem("u121_s6_p1_m3_2", "了不起", "liǎobuqǐ", "Hebat / luar biasa")
        )
    ),

    Exercise(
        id = "u121_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mandiri",
        sentenceWithBlank = "独立 (________)",
        targetHanzi = "独立",
        targetPinyin = "dúlì",
        correctAnswer = "duli",
        keyboardKeys = listOf("d", "u", "l", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "独立"
    ),

    Exercise(
        id = "u121_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hebat / luar biasa",
        sentenceWithBlank = "了不起 (________)",
        targetHanzi = "了不起",
        targetPinyin = "liǎobuqǐ",
        correctAnswer = "liaobuqi",
        keyboardKeys = listOf("l", "i", "a", "o", "b", "u", "q", "e", "n", "g", "h", "s"),
        audioToSpeak = "了不起"
    ),

    Exercise(
        id = "u121_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 很 独立。",
        targetPinyin = "Mèimei hěn dúlì.",
        targetTranslation = "Adik perempuan sangat mandiri.",
        correctAnswer = "Adik perempuan sangat mandiri.",
        audioToSpeak = "妹妹很独立。",
        options = listOf(
            "Adik perempuan sangat mandiri.",
            "Pejalan kaki di jalan sangat banyak.",
            "Saya melihatmu di tengah kerumunan.",
            "Saat menyetir harus memperhatikan pejalan kaki di jalan."
        )
    ),

    Exercise(
        id = "u121_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 真 了不起！",
        targetPinyin = "Nǐ zhēn liǎobuqǐ!",
        targetTranslation = "Kamu sungguh luar biasa!",
        correctAnswer = "Kamu sungguh luar biasa!",
        illustrationRes = 0,
        audioToSpeak = "你真了不起！",
        options = listOf(
            "Kamu sungguh luar biasa!",
            "Adik perempuan sangat mandiri.",
            "Dia bisa menyelesaikan pekerjaan ini secara mandiri.",
            "Kakek adalah seorang dokter yang sangat luar biasa."
        )
    ),

    Exercise(
        id = "u121_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan sangat mandiri.",
        targetHanzi = "妹妹 很 独立。",
        targetPinyin = "Mèimei hěn dúlì.",
        wordChips = listOf("妹妹:Mèimei", "独立。:dúlì.", "很:hěn"),
        correctAnswer = "妹妹,很,独立。",
        illustrationRes = 0,
        audioToSpeak = "妹妹很独立。"
    ),

    Exercise(
        id = "u121_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu sungguh luar biasa!",
        targetHanzi = "你 真 了不起！",
        targetPinyin = "Nǐ zhēn liǎobuqǐ!",
        wordChips = listOf("你:Nǐ", "真:zhēn", "了不起！:liǎobuqǐ!"),
        correctAnswer = "你,真,了不起！",
        audioToSpeak = "你真了不起！"
    )
)

val bab121Stage6Part2Exercises = listOf(
    Exercise(
        id = "u121_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "了不起",
        targetPinyin = "liǎobuqǐ",
        targetTranslation = "Hebat / luar biasa",
        correctAnswer = "Hebat / luar biasa",
        audioToSpeak = "了不起",
        pictureOptions = listOf(
            PictureOption("u121_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u121_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u121_s6_p2_opt1_1", "Hebat / luar biasa", "", R.drawable.art_expr_wow, true),
            PictureOption("u121_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u121_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独立",
        targetPinyin = "dúlì",
        targetTranslation = "Mandiri",
        correctAnswer = "Mandiri",
        audioToSpeak = "独立",
        pictureOptions = listOf(
            PictureOption("u121_s6_p2_q2_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u121_s6_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u121_s6_p2_q2_pc1_opt2", "Mandiri", "", R.drawable.art_person_single, true),
            PictureOption("u121_s6_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u121_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s6_p2_m2_1", "独立", "dúlì", "Mandiri"),
            MatchPairItem("u121_s6_p2_m2_2", "了不起", "liǎobuqǐ", "Hebat / luar biasa")
        )
    ),

    Exercise(
        id = "u121_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hebat / luar biasa",
        sentenceWithBlank = "了不起 (________)",
        targetHanzi = "了不起",
        targetPinyin = "liǎobuqǐ",
        correctAnswer = "liaobuqi",
        keyboardKeys = listOf("l", "i", "a", "o", "b", "u", "q", "e", "n", "g", "h", "s"),
        audioToSpeak = "了不起"
    ),

    Exercise(
        id = "u121_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 可以 独立 完成 这项 工作。",
        targetPinyin = "Tā kěyǐ dúlì wánchéng zhèxiàng gōngzuò.",
        targetTranslation = "Dia bisa menyelesaikan pekerjaan ini secara mandiri.",
        correctAnswer = "Dia bisa menyelesaikan pekerjaan ini secara mandiri.",
        audioToSpeak = "他可以独立完成这项工作。",
        options = listOf(
            "Dia bisa menyelesaikan pekerjaan ini secara mandiri.",
            "Saya melihatmu di tengah kerumunan.",
            "Saat menyetir harus memperhatikan pejalan kaki di jalan.",
            "Perusahaan membutuhkan talenta yang unggul."
        )
    ),

    Exercise(
        id = "u121_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 是 一位 很 了不起的 医生。",
        targetPinyin = "Yéye shì yíwèi hěn liǎobuqǐde yīshēng.",
        targetTranslation = "Kakek adalah seorang dokter yang sangat luar biasa.",
        correctAnswer = "Kakek adalah seorang dokter yang sangat luar biasa.",
        illustrationRes = 0,
        audioToSpeak = "爷爷是一位很了不起的医生。",
        options = listOf(
            "Kakek adalah seorang dokter yang sangat luar biasa.",
            "Kamu sungguh luar biasa!",
            "Dia bisa menyelesaikan pekerjaan ini secara mandiri.",
            "Dia memprakarsai kegiatan ini."
        )
    ),

    Exercise(
        id = "u121_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bisa menyelesaikan pekerjaan ini secara mandiri.",
        targetHanzi = "他 可以 独立 完成 这项 工作。",
        targetPinyin = "Tā kěyǐ dúlì wánchéng zhèxiàng gōngzuò.",
        wordChips = listOf("独立:dúlì", "工作。:gōngzuò.", "他:Tā", "可以:kěyǐ", "这项:zhèxiàng", "完成:wánchéng"),
        correctAnswer = "他,可以,独立,完成,这项,工作。",
        illustrationRes = 0,
        audioToSpeak = "他可以独立完成这项工作。"
    ),

    Exercise(
        id = "u121_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek adalah seorang dokter yang sangat luar biasa.",
        targetHanzi = "爷爷 是 一位 很 了不起的 医生。",
        targetPinyin = "Yéye shì yíwèi hěn liǎobuqǐde yīshēng.",
        wordChips = listOf("爷爷:Yéye", "很:hěn", "了不起的:liǎobuqǐde", "医生。:yīshēng.", "一位:yíwèi", "是:shì"),
        correctAnswer = "爷爷,是,一位,很,了不起的,医生。",
        audioToSpeak = "爷爷是一位很了不起的医生。"
    )
)
