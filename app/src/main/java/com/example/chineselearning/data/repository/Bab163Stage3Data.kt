package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage3Part1Exercises = listOf(
    Exercise(
        id = "u163_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是很强的对手。",
        targetPinyin = "Tā shì hěn qiángde duìshǒu.",
        targetTranslation = "Dia adalah lawan yang sangat kuat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("强的:qiángde", "是:shì", "对手。:duìshǒu.", "他:Tā", "很:hěn"),
        correctAnswer = "他,是,很,强的,对手。",
        audioToSpeak = "他是很强的对手。"
    ),
    Exercise(
        id = "u163_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们有很多优势。",
        targetPinyin = "Wǒmen yǒu hěn duō yōushì.",
        targetTranslation = "Kami memiliki banyak keunggulan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "优势。:yōushì.", "多:duō", "我们:Wǒmen", "很:hěn"),
        correctAnswer = "我们,有,很,多,优势。",
        audioToSpeak = "我们有很多优势。"
    ),
    Exercise(
        id = "u163_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是很强的对手。",
        targetPinyin = "Tā shì hěn qiángde duìshǒu.",
        targetTranslation = "Dia adalah lawan yang sangat kuat.",
        sentenceWithBlank = "____ 是 很 强的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "对手。:duìshǒu.", "强的:qiángde", "是:shì"),
        correctAnswer = "他,对手。",
        audioToSpeak = "他是很强的对手。"
    ),
    Exercise(
        id = "u163_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们有很多优势。",
        targetPinyin = "Wǒmen yǒu hěn duō yōushì.",
        targetTranslation = "Kami memiliki banyak keunggulan.",
        sentenceWithBlank = "____ 有 很 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "优势。:yōushì.", "有:yǒu", "多:duō"),
        correctAnswer = "我们,优势。",
        audioToSpeak = "我们有很多优势。"
    ),
    Exercise(
        id = "u163_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对手",
        targetPinyin = "duìshǒu",
        targetTranslation = "Pesaing / lawan",
        correctAnswer = "Pesaing / lawan",
        audioToSpeak = "对手",
        pictureOptions = listOf(
            PictureOption("u163_s3_p1_opt1_1", "Pesaing / lawan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u163_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u163_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u163_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u163_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优势",
        targetPinyin = "yōushì",
        targetTranslation = "Keunggulan",
        correctAnswer = "Keunggulan",
        audioToSpeak = "优势",
        pictureOptions = listOf(
            PictureOption("u163_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u163_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u163_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u163_s3_p1_opt2_1", "Keunggulan", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u163_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争",
        targetPinyin = "zhēng",
        targetTranslation = "Bersaing / berjuang",
        correctAnswer = "Bersaing / berjuang",
        audioToSpeak = "争",
        pictureOptions = listOf(
            PictureOption("u163_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u163_s3_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u163_s3_p1_q3_pc1_opt2", "Bersaing / berjuang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u163_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u163_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s3_p1_m3_1", "对手", "duìshǒu", "Pesaing / lawan"),
            MatchPairItem("u163_s3_p1_m3_2", "优势", "yōushì", "Keunggulan"),
            MatchPairItem("u163_s3_p1_m3_3", "争", "zhēng", "Bersaing / berjuang")
        )
    ),

    Exercise(
        id = "u163_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pesaing / lawan",
        sentenceWithBlank = "对手 (________)",
        targetHanzi = "对手",
        targetPinyin = "duìshǒu",
        correctAnswer = "duishou",
        keyboardKeys = listOf("d", "u", "i", "s", "h", "o", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "对手"
    ),

    Exercise(
        id = "u163_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keunggulan",
        sentenceWithBlank = "优势 (________)",
        targetHanzi = "优势",
        targetPinyin = "yōushì",
        correctAnswer = "youshi",
        keyboardKeys = listOf("y", "o", "u", "s", "h", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "优势"
    ),

    Exercise(
        id = "u163_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 很 强的 对手。",
        targetPinyin = "Tā shì hěn qiángde duìshǒu.",
        targetTranslation = "Dia adalah lawan yang sangat kuat.",
        correctAnswer = "Dia adalah lawan yang sangat kuat.",
        audioToSpeak = "他是很强的对手。",
        options = listOf(
            "Dia adalah lawan yang sangat kuat.",
            "Situs web ini selalu diperbarui setiap hari.",
            "Kami memiliki banyak keunggulan.",
            "Dua anak itu jangan berebut mainan."
        )
    ),

    Exercise(
        id = "u163_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 有 很 多 优势。",
        targetPinyin = "Wǒmen yǒu hěn duō yōushì.",
        targetTranslation = "Kami memiliki banyak keunggulan.",
        correctAnswer = "Kami memiliki banyak keunggulan.",
        illustrationRes = 0,
        audioToSpeak = "我们有很多优势。",
        options = listOf(
            "Kami memiliki banyak keunggulan.",
            "Saya suka tantangan baru.",
            "Rencana ini memiliki risiko.",
            "Saya pernah pergi ke kota itu."
        )
    ),

    Exercise(
        id = "u163_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah lawan yang sangat kuat.",
        targetHanzi = "他 是 很 强的 对手。",
        targetPinyin = "Tā shì hěn qiángde duìshǒu.",
        wordChips = listOf("强的:qiángde", "是:shì", "对手。:duìshǒu.", "他:Tā", "很:hěn"),
        correctAnswer = "他,是,很,强的,对手。",
        illustrationRes = 0,
        audioToSpeak = "他是很强的对手。"
    ),

    Exercise(
        id = "u163_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami memiliki banyak keunggulan.",
        targetHanzi = "我们 有 很 多 优势。",
        targetPinyin = "Wǒmen yǒu hěn duō yōushì.",
        wordChips = listOf("有:yǒu", "优势。:yōushì.", "多:duō", "我们:Wǒmen", "很:hěn"),
        correctAnswer = "我们,有,很,多,优势。",
        audioToSpeak = "我们有很多优势。"
    )
)

val bab163Stage3Part2Exercises = listOf(
    Exercise(
        id = "u163_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优势",
        targetPinyin = "yōushì",
        targetTranslation = "Keunggulan",
        correctAnswer = "Keunggulan",
        audioToSpeak = "优势",
        pictureOptions = listOf(
            PictureOption("u163_s3_p2_opt1_1", "Keunggulan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u163_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u163_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u163_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u163_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争",
        targetPinyin = "zhēng",
        targetTranslation = "Bersaing / berjuang",
        correctAnswer = "Bersaing / berjuang",
        audioToSpeak = "争",
        pictureOptions = listOf(
            PictureOption("u163_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u163_s3_p2_opt2_1", "Bersaing / berjuang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u163_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u163_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u163_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对手",
        targetPinyin = "duìshǒu",
        targetTranslation = "Pesaing / lawan",
        correctAnswer = "Pesaing / lawan",
        audioToSpeak = "对手",
        pictureOptions = listOf(
            PictureOption("u163_s3_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u163_s3_p2_q3_pc1_opt4", "Pesaing / lawan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u163_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u163_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u163_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s3_p2_m3_1", "对手", "duìshǒu", "Pesaing / lawan"),
            MatchPairItem("u163_s3_p2_m3_2", "优势", "yōushì", "Keunggulan"),
            MatchPairItem("u163_s3_p2_m3_3", "争", "zhēng", "Bersaing / berjuang")
        )
    ),

    Exercise(
        id = "u163_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keunggulan",
        sentenceWithBlank = "优势 (________)",
        targetHanzi = "优势",
        targetPinyin = "yōushì",
        correctAnswer = "youshi",
        keyboardKeys = listOf("y", "o", "u", "s", "h", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "优势"
    ),

    Exercise(
        id = "u163_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersaing / berjuang",
        sentenceWithBlank = "争 (________)",
        targetHanzi = "争",
        targetPinyin = "zhēng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "争"
    ),

    Exercise(
        id = "u163_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 个 孩子 不要 争 玩具。",
        targetPinyin = "Liǎng gè háizi búyào zhēng wánjù.",
        targetTranslation = "Dua anak itu jangan berebut mainan.",
        correctAnswer = "Dua anak itu jangan berebut mainan.",
        audioToSpeak = "两个孩子不要争玩具。",
        options = listOf(
            "Dua anak itu jangan berebut mainan.",
            "Dia adalah lawan yang sangat kuat.",
            "Kami memiliki banyak keunggulan.",
            "Bisa berbahasa Mandarin adalah keunggulan saya."
        )
    ),

    Exercise(
        id = "u163_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "会 说 中文 是 我的 优势。",
        targetPinyin = "Huì shuō Zhōngwén shì wǒde yōushì.",
        targetTranslation = "Bisa berbahasa Mandarin adalah keunggulan saya.",
        correctAnswer = "Bisa berbahasa Mandarin adalah keunggulan saya.",
        illustrationRes = 0,
        audioToSpeak = "会说中文是我的优势。",
        options = listOf(
            "Bisa berbahasa Mandarin adalah keunggulan saya.",
            "Rencana ini memiliki risiko.",
            "Saya pernah pergi ke kota itu.",
            "Pekerjaan baru membawa banyak tantangan bagi saya."
        )
    ),

    Exercise(
        id = "u163_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dua anak itu jangan berebut mainan.",
        targetHanzi = "两 个 孩子 不要 争 玩具。",
        targetPinyin = "Liǎng gè háizi búyào zhēng wánjù.",
        wordChips = listOf("不要:búyào", "争:zhēng", "玩具。:wánjù.", "孩子:háizi", "两:Liǎng", "个:gè"),
        correctAnswer = "两,个,孩子,不要,争,玩具。",
        illustrationRes = 0,
        audioToSpeak = "两个孩子不要争玩具。"
    ),

    Exercise(
        id = "u163_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bisa berbahasa Mandarin adalah keunggulan saya.",
        targetHanzi = "会 说 中文 是 我的 优势。",
        targetPinyin = "Huì shuō Zhōngwén shì wǒde yōushì.",
        wordChips = listOf("我的:wǒde", "是:shì", "会:Huì", "中文:Zhōngwén", "说:shuō", "优势。:yōushì."),
        correctAnswer = "会,说,中文,是,我的,优势。",
        audioToSpeak = "会说中文是我的优势。"
    )
)
