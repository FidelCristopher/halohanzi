package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage2Part1Exercises = listOf(
    Exercise(
        id = "u174_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春节是传统节日。",
        targetPinyin = "Chūnjié shì chuántǒng jiérì.",
        targetTranslation = "Imlek adalah hari raya tradisional.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("春节:Chūnjié", "传统:chuántǒng", "节日。:jiérì.", "是:shì"),
        correctAnswer = "春节,是,传统,节日。",
        audioToSpeak = "春节是传统节日。"
    ),
    Exercise(
        id = "u174_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是一个美丽的传说。",
        targetPinyin = "Zhèshì yígè měilìde chuánshuō.",
        targetTranslation = "Ini adalah sebuah legenda yang indah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这是:Zhèshì", "传说。:chuánshuō.", "美丽的:měilìde", "一个:yígè"),
        correctAnswer = "这是,一个,美丽的,传说。",
        audioToSpeak = "这是一个美丽的传说。"
    ),
    Exercise(
        id = "u174_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春节是传统节日。",
        targetPinyin = "Chūnjié shì chuántǒng jiérì.",
        targetTranslation = "Imlek adalah hari raya tradisional.",
        sentenceWithBlank = "____ 是 传统 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春节:Chūnjié", "节日。:jiérì.", "传统:chuántǒng", "是:shì"),
        correctAnswer = "春节,节日。",
        audioToSpeak = "春节是传统节日。"
    ),
    Exercise(
        id = "u174_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是一个美丽的传说。",
        targetPinyin = "Zhèshì yígè měilìde chuánshuō.",
        targetTranslation = "Ini adalah sebuah legenda yang indah.",
        sentenceWithBlank = "____ 一个 美丽的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "传说。:chuánshuō.", "美丽的:měilìde", "一个:yígè"),
        correctAnswer = "这是,传说。",
        audioToSpeak = "这是一个美丽的传说。"
    ),
    Exercise(
        id = "u174_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传统",
        targetPinyin = "chuántǒng",
        targetTranslation = "Tradisi / tradisional",
        correctAnswer = "Tradisi / tradisional",
        audioToSpeak = "传统",
        pictureOptions = listOf(
            PictureOption("u174_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u174_s2_p1_opt1_1", "Tradisi / tradisional", "", R.drawable.art_hobby_painting, true),
            PictureOption("u174_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u174_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u174_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风俗",
        targetPinyin = "fēngsú",
        targetTranslation = "Adat istiadat",
        correctAnswer = "Adat istiadat",
        audioToSpeak = "风俗",
        pictureOptions = listOf(
            PictureOption("u174_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u174_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u174_s2_p1_opt2_1", "Adat istiadat", "", R.drawable.art_hobby_painting, true),
            PictureOption("u174_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u174_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传说",
        targetPinyin = "chuánshuō",
        targetTranslation = "Legenda / konon",
        correctAnswer = "Legenda / konon",
        audioToSpeak = "传说",
        pictureOptions = listOf(
            PictureOption("u174_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u174_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u174_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s2_p1_q3_pc1_opt1", "Legenda / konon", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u174_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s2_p1_m3_1", "传统", "chuántǒng", "Tradisi / tradisional"),
            MatchPairItem("u174_s2_p1_m3_2", "风俗", "fēngsú", "Adat istiadat"),
            MatchPairItem("u174_s2_p1_m3_3", "传说", "chuánshuō", "Legenda / konon")
        )
    ),

    Exercise(
        id = "u174_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tradisi / tradisional",
        sentenceWithBlank = "传统 (________)",
        targetHanzi = "传统",
        targetPinyin = "chuántǒng",
        correctAnswer = "chuantong",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "t", "o", "g", "e", "i", "s", "l"),
        audioToSpeak = "传统"
    ),

    Exercise(
        id = "u174_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Adat istiadat",
        sentenceWithBlank = "风俗 (________)",
        targetHanzi = "风俗",
        targetPinyin = "fēngsú",
        correctAnswer = "fengsu",
        keyboardKeys = listOf("f", "e", "n", "g", "s", "u", "a", "i", "o", "h", "t", "l"),
        audioToSpeak = "风俗"
    ),

    Exercise(
        id = "u174_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 是 传统 节日。",
        targetPinyin = "Chūnjié shì chuántǒng jiérì.",
        targetTranslation = "Imlek adalah hari raya tradisional.",
        correctAnswer = "Imlek adalah hari raya tradisional.",
        audioToSpeak = "春节是传统节日。",
        options = listOf(
            "Imlek adalah hari raya tradisional.",
            "Setiap daerah memiliki adat istiadatnya sendiri.",
            "Kita harus mempelajari budaya tradisional yang unggul.",
            "Budaya Tionghoa sangat kaya."
        )
    ),

    Exercise(
        id = "u174_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 一个 美丽的 传说。",
        targetPinyin = "Zhèshì yígè měilìde chuánshuō.",
        targetTranslation = "Ini adalah sebuah legenda yang indah.",
        correctAnswer = "Ini adalah sebuah legenda yang indah.",
        illustrationRes = 0,
        audioToSpeak = "这是一个美丽的传说。",
        options = listOf(
            "Ini adalah sebuah legenda yang indah.",
            "Saya suka pakaian suku Han.",
            "Bangsa Tionghoa memiliki sejarah yang sangat panjang.",
            "Di sini ada banyak teman dari berbagai suku."
        )
    ),

    Exercise(
        id = "u174_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Imlek adalah hari raya tradisional.",
        targetHanzi = "春节 是 传统 节日。",
        targetPinyin = "Chūnjié shì chuántǒng jiérì.",
        wordChips = listOf("春节:Chūnjié", "传统:chuántǒng", "节日。:jiérì.", "是:shì"),
        correctAnswer = "春节,是,传统,节日。",
        illustrationRes = 0,
        audioToSpeak = "春节是传统节日。"
    ),

    Exercise(
        id = "u174_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah sebuah legenda yang indah.",
        targetHanzi = "这是 一个 美丽的 传说。",
        targetPinyin = "Zhèshì yígè měilìde chuánshuō.",
        wordChips = listOf("这是:Zhèshì", "传说。:chuánshuō.", "美丽的:měilìde", "一个:yígè"),
        correctAnswer = "这是,一个,美丽的,传说。",
        audioToSpeak = "这是一个美丽的传说。"
    )
)

val bab174Stage2Part2Exercises = listOf(
    Exercise(
        id = "u174_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风俗",
        targetPinyin = "fēngsú",
        targetTranslation = "Adat istiadat",
        correctAnswer = "Adat istiadat",
        audioToSpeak = "风俗",
        pictureOptions = listOf(
            PictureOption("u174_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u174_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u174_s2_p2_opt1_1", "Adat istiadat", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u174_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传说",
        targetPinyin = "chuánshuō",
        targetTranslation = "Legenda / konon",
        correctAnswer = "Legenda / konon",
        audioToSpeak = "传说",
        pictureOptions = listOf(
            PictureOption("u174_s2_p2_opt2_1", "Legenda / konon", "", R.drawable.art_body_mouth, true),
            PictureOption("u174_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u174_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u174_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传统",
        targetPinyin = "chuántǒng",
        targetTranslation = "Tradisi / tradisional",
        correctAnswer = "Tradisi / tradisional",
        audioToSpeak = "传统",
        pictureOptions = listOf(
            PictureOption("u174_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u174_s2_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u174_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u174_s2_p2_q3_pc1_opt1", "Tradisi / tradisional", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u174_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s2_p2_m3_1", "传统", "chuántǒng", "Tradisi / tradisional"),
            MatchPairItem("u174_s2_p2_m3_2", "风俗", "fēngsú", "Adat istiadat"),
            MatchPairItem("u174_s2_p2_m3_3", "传说", "chuánshuō", "Legenda / konon")
        )
    ),

    Exercise(
        id = "u174_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Adat istiadat",
        sentenceWithBlank = "风俗 (________)",
        targetHanzi = "风俗",
        targetPinyin = "fēngsú",
        correctAnswer = "fengsu",
        keyboardKeys = listOf("f", "e", "n", "g", "s", "u", "a", "i", "o", "h", "t", "l"),
        audioToSpeak = "风俗"
    ),

    Exercise(
        id = "u174_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Legenda / konon",
        sentenceWithBlank = "传说 (________)",
        targetHanzi = "传说",
        targetPinyin = "chuánshuō",
        correctAnswer = "chuanshuo",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "s", "o", "e", "i", "g", "t", "l"),
        audioToSpeak = "传说"
    ),

    Exercise(
        id = "u174_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 地方 都 有 自己的 风俗。",
        targetPinyin = "Měigè dìfang dōu yǒu zìjǐde fēngsú.",
        targetTranslation = "Setiap daerah memiliki adat istiadatnya sendiri.",
        correctAnswer = "Setiap daerah memiliki adat istiadatnya sendiri.",
        audioToSpeak = "每个地方都有自己的风俗。",
        options = listOf(
            "Setiap daerah memiliki adat istiadatnya sendiri.",
            "Kita harus mempelajari budaya tradisional yang unggul.",
            "Budaya Tionghoa sangat kaya.",
            "Saya suka pakaian suku Han."
        )
    ),

    Exercise(
        id = "u174_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 学习 优秀的 传统 文化。",
        targetPinyin = "Wǒmen yào xuéxí yōuxiùde chuántǒng wénhuà.",
        targetTranslation = "Kita harus mempelajari budaya tradisional yang unggul.",
        correctAnswer = "Kita harus mempelajari budaya tradisional yang unggul.",
        illustrationRes = 0,
        audioToSpeak = "我们要学习优秀的传统文化。",
        options = listOf(
            "Kita harus mempelajari budaya tradisional yang unggul.",
            "Bangsa Tionghoa memiliki sejarah yang sangat panjang.",
            "Di sini ada banyak teman dari berbagai suku.",
            "Nenek sedang minum obat tradisional Tiongkok."
        )
    ),

    Exercise(
        id = "u174_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap daerah memiliki adat istiadatnya sendiri.",
        targetHanzi = "每个 地方 都 有 自己的 风俗。",
        targetPinyin = "Měigè dìfang dōu yǒu zìjǐde fēngsú.",
        wordChips = listOf("风俗。:fēngsú.", "自己的:zìjǐde", "有:yǒu", "都:dōu", "地方:dìfang", "每个:Měigè"),
        correctAnswer = "每个,地方,都,有,自己的,风俗。",
        illustrationRes = 0,
        audioToSpeak = "每个地方都有自己的风俗。"
    ),

    Exercise(
        id = "u174_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus mempelajari budaya tradisional yang unggul.",
        targetHanzi = "我们 要 学习 优秀的 传统 文化。",
        targetPinyin = "Wǒmen yào xuéxí yōuxiùde chuántǒng wénhuà.",
        wordChips = listOf("要:yào", "文化。:wénhuà.", "优秀的:yōuxiùde", "传统:chuántǒng", "学习:xuéxí", "我们:Wǒmen"),
        correctAnswer = "我们,要,学习,优秀的,传统,文化。",
        audioToSpeak = "我们要学习优秀的传统文化。"
    )
)
