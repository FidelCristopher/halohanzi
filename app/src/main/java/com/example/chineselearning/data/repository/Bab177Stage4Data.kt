package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage4Part1Exercises = listOf(
    Exercise(
        id = "u177_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司研发新产品。",
        targetPinyin = "Gōngsī yánfā xīn chǎnpǐn.",
        targetTranslation = "Perusahaan meneliti dan mengembangkan produk baru.",
        dialogueSpeakerText = "学校开展新活动。",
        dialogueSpeakerPinyin = "Xuéxiào kāizhǎn xīn huódòng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("产品。:chǎnpǐn.", "公司:Gōngsī", "研发:yánfā", "新:xīn"),
        correctAnswer = "公司,研发,新,产品。",
        audioToSpeak = "公司研发新产品。"
    ),
    Exercise(
        id = "u177_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校开展新活动。",
        targetPinyin = "Xuéxiào kāizhǎn xīn huódòng.",
        targetTranslation = "Sekolah melaksanakan kegiatan baru.",
        dialogueSpeakerText = "公司研发新产品。",
        dialogueSpeakerPinyin = "Gōngsī yánfā xīn chǎnpǐn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新:xīn", "学校:Xuéxiào", "开展:kāizhǎn", "活动。:huódòng."),
        correctAnswer = "学校,开展,新,活动。",
        audioToSpeak = "学校开展新活动。"
    ),
    Exercise(
        id = "u177_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司研发新产品。",
        targetPinyin = "Gōngsī yánfā xīn chǎnpǐn.",
        targetTranslation = "Perusahaan meneliti dan mengembangkan produk baru.",
        sentenceWithBlank = "____ 研发 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "产品。:chǎnpǐn.", "研发:yánfā", "新:xīn"),
        correctAnswer = "公司,产品。",
        audioToSpeak = "公司研发新产品。"
    ),
    Exercise(
        id = "u177_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校开展新活动。",
        targetPinyin = "Xuéxiào kāizhǎn xīn huódòng.",
        targetTranslation = "Sekolah melaksanakan kegiatan baru.",
        sentenceWithBlank = "____ 开展 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "活动。:huódòng.", "新:xīn", "开展:kāizhǎn"),
        correctAnswer = "学校,活动。",
        audioToSpeak = "学校开展新活动。"
    ),
    Exercise(
        id = "u177_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研发",
        targetPinyin = "yánfā",
        targetTranslation = "meneliti dan mengembangkan",
        correctAnswer = "meneliti dan mengembangkan",
        audioToSpeak = "研发",
        pictureOptions = listOf(
            PictureOption("u177_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u177_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u177_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u177_s4_p1_opt1_1", "meneliti dan mengembangkan", "", R.drawable.art_body_hair, true)
        )
    ),

    Exercise(
        id = "u177_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加工",
        targetPinyin = "jiāgōng",
        targetTranslation = "mengolah, memproses",
        correctAnswer = "mengolah, memproses",
        audioToSpeak = "加工",
        pictureOptions = listOf(
            PictureOption("u177_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u177_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u177_s4_p1_opt2_1", "mengolah, memproses", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u177_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u177_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开展",
        targetPinyin = "kāizhǎn",
        targetTranslation = "melaksanakan, mengembangkan",
        correctAnswer = "melaksanakan, mengembangkan",
        audioToSpeak = "开展",
        pictureOptions = listOf(
            PictureOption("u177_s4_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s4_p1_q3_pc1_opt4", "melaksanakan, mengembangkan", "", R.drawable.art_pos_out, true),
            PictureOption("u177_s4_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u177_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u177_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s4_p1_m3_1", "研发", "yánfā", "meneliti dan mengembangkan"),
            MatchPairItem("u177_s4_p1_m3_2", "加工", "jiāgōng", "mengolah, memproses"),
            MatchPairItem("u177_s4_p1_m3_3", "开展", "kāizhǎn", "melaksanakan, mengembangkan")
        )
    ),

    Exercise(
        id = "u177_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meneliti dan mengembangkan",
        sentenceWithBlank = "研发 (________)",
        targetHanzi = "研发",
        targetPinyin = "yánfā",
        correctAnswer = "yanfa",
        keyboardKeys = listOf("y", "a", "n", "f", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "研发"
    ),

    Exercise(
        id = "u177_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengolah, memproses",
        sentenceWithBlank = "加工 (________)",
        targetHanzi = "加工",
        targetPinyin = "jiāgōng",
        correctAnswer = "jiagong",
        keyboardKeys = listOf("j", "i", "a", "g", "o", "n", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "加工"
    ),

    Exercise(
        id = "u177_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 研发 新 产品。",
        targetPinyin = "Gōngsī yánfā xīn chǎnpǐn.",
        targetTranslation = "Perusahaan meneliti dan mengembangkan produk baru.",
        correctAnswer = "Perusahaan meneliti dan mengembangkan produk baru.",
        audioToSpeak = "公司研发新产品。",
        options = listOf(
            "Perusahaan meneliti dan mengembangkan produk baru.",
            "Situasi sekarang sangat baik.",
            "Ini adalah tren baru di masa depan.",
            "Kesehatan kakek sudah membaik."
        )
    ),

    Exercise(
        id = "u177_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 开展 新 活动。",
        targetPinyin = "Xuéxiào kāizhǎn xīn huódòng.",
        targetTranslation = "Sekolah melaksanakan kegiatan baru.",
        correctAnswer = "Sekolah melaksanakan kegiatan baru.",
        illustrationRes = 0,
        audioToSpeak = "学校开展新活动。",
        options = listOf(
            "Sekolah melaksanakan kegiatan baru.",
            "Mereka sedang mengembangkan sebuah ponsel baru.",
            "Transportasi di sini sangat maju.",
            "Besok saya pergi melihat pameran."
        )
    ),

    Exercise(
        id = "u177_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan meneliti dan mengembangkan produk baru.",
        targetHanzi = "公司 研发 新 产品。",
        targetPinyin = "Gōngsī yánfā xīn chǎnpǐn.",
        wordChips = listOf("产品。:chǎnpǐn.", "公司:Gōngsī", "研发:yánfā", "新:xīn"),
        correctAnswer = "公司,研发,新,产品。",
        illustrationRes = 0,
        audioToSpeak = "公司研发新产品。"
    ),

    Exercise(
        id = "u177_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah melaksanakan kegiatan baru.",
        targetHanzi = "学校 开展 新 活动。",
        targetPinyin = "Xuéxiào kāizhǎn xīn huódòng.",
        wordChips = listOf("新:xīn", "学校:Xuéxiào", "开展:kāizhǎn", "活动。:huódòng."),
        correctAnswer = "学校,开展,新,活动。",
        audioToSpeak = "学校开展新活动。"
    )
)

val bab177Stage4Part2Exercises = listOf(
    Exercise(
        id = "u177_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加工",
        targetPinyin = "jiāgōng",
        targetTranslation = "mengolah, memproses",
        correctAnswer = "mengolah, memproses",
        audioToSpeak = "加工",
        pictureOptions = listOf(
            PictureOption("u177_s4_p2_opt1_1", "mengolah, memproses", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u177_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u177_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u177_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开展",
        targetPinyin = "kāizhǎn",
        targetTranslation = "melaksanakan, mengembangkan",
        correctAnswer = "melaksanakan, mengembangkan",
        audioToSpeak = "开展",
        pictureOptions = listOf(
            PictureOption("u177_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u177_s4_p2_opt2_1", "melaksanakan, mengembangkan", "", R.drawable.art_pos_out, true),
            PictureOption("u177_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u177_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研发",
        targetPinyin = "yánfā",
        targetTranslation = "meneliti dan mengembangkan",
        correctAnswer = "meneliti dan mengembangkan",
        audioToSpeak = "研发",
        pictureOptions = listOf(
            PictureOption("u177_s4_p2_q3_pc1_opt3", "meneliti dan mengembangkan", "", R.drawable.art_body_hair, true),
            PictureOption("u177_s4_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u177_s4_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u177_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u177_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s4_p2_m3_1", "研发", "yánfā", "meneliti dan mengembangkan"),
            MatchPairItem("u177_s4_p2_m3_2", "加工", "jiāgōng", "mengolah, memproses"),
            MatchPairItem("u177_s4_p2_m3_3", "开展", "kāizhǎn", "melaksanakan, mengembangkan")
        )
    ),

    Exercise(
        id = "u177_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengolah, memproses",
        sentenceWithBlank = "加工 (________)",
        targetHanzi = "加工",
        targetPinyin = "jiāgōng",
        correctAnswer = "jiagong",
        keyboardKeys = listOf("j", "i", "a", "g", "o", "n", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "加工"
    ),

    Exercise(
        id = "u177_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melaksanakan, mengembangkan",
        sentenceWithBlank = "开展 (________)",
        targetHanzi = "开展",
        targetPinyin = "kāizhǎn",
        correctAnswer = "kaizhan",
        keyboardKeys = listOf("k", "a", "i", "z", "h", "n", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "开展"
    ),

    Exercise(
        id = "u177_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 工厂 专门 加工 水果。",
        targetPinyin = "Zhè jiā gōngchǎng zhuānmén jiāgōng shuǐguǒ.",
        targetTranslation = "Pabrik ini khusus mengolah buah-buahan.",
        correctAnswer = "Pabrik ini khusus mengolah buah-buahan.",
        audioToSpeak = "这家工厂专门加工水果。",
        options = listOf(
            "Pabrik ini khusus mengolah buah-buahan.",
            "Ini adalah tren baru di masa depan.",
            "Kesehatan kakek sudah membaik.",
            "Perusahaan meneliti dan mengembangkan produk baru."
        )
    ),

    Exercise(
        id = "u177_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 正在 研发 一 款 新手机。",
        targetPinyin = "Tāmen zhèngzài yánfā yī kuǎn xīnshǒujī.",
        targetTranslation = "Mereka sedang mengembangkan sebuah ponsel baru.",
        correctAnswer = "Mereka sedang mengembangkan sebuah ponsel baru.",
        illustrationRes = 0,
        audioToSpeak = "他们正在研发一款新手机。",
        options = listOf(
            "Mereka sedang mengembangkan sebuah ponsel baru.",
            "Transportasi di sini sangat maju.",
            "Besok saya pergi melihat pameran.",
            "Setiap orang memiliki kelebihannya sendiri."
        )
    ),

    Exercise(
        id = "u177_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pabrik ini khusus mengolah buah-buahan.",
        targetHanzi = "这 家 工厂 专门 加工 水果。",
        targetPinyin = "Zhè jiā gōngchǎng zhuānmén jiāgōng shuǐguǒ.",
        wordChips = listOf("家:jiā", "专门:zhuānmén", "加工:jiāgōng", "这:Zhè", "工厂:gōngchǎng", "水果。:shuǐguǒ."),
        correctAnswer = "这,家,工厂,专门,加工,水果。",
        illustrationRes = 0,
        audioToSpeak = "这家工厂专门加工水果。"
    ),

    Exercise(
        id = "u177_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka sedang mengembangkan sebuah ponsel baru.",
        targetHanzi = "他们 正在 研发 一 款 新手机。",
        targetPinyin = "Tāmen zhèngzài yánfā yī kuǎn xīnshǒujī.",
        wordChips = listOf("他们:Tāmen", "一:yī", "款:kuǎn", "研发:yánfā", "新手机。:xīnshǒujī.", "正在:zhèngzài"),
        correctAnswer = "他们,正在,研发,一,款,新手机。",
        audioToSpeak = "他们正在研发一款新手机。"
    )
)
