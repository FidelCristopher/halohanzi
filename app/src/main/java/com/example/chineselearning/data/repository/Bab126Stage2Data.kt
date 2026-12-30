package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab126Stage2Part1Exercises = listOf(
    Exercise(
        id = "u126_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我今天腰疼。",
        targetPinyin = "Wǒ jīntiān yāo téng.",
        targetTranslation = "Pinggang saya sakit hari ini.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:jīntiān", "疼。:téng.", "我:Wǒ", "腰:yāo"),
        correctAnswer = "我,今天,腰,疼。",
        audioToSpeak = "我今天腰疼。"
    ),
    Exercise(
        id = "u126_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸背着孩子。",
        targetPinyin = "Bàba bèi zhe háizi.",
        targetTranslation = "Ayah sedang menggendong anak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("着:zhe", "孩子。:háizi.", "爸爸:Bàba", "背:bèi"),
        correctAnswer = "爸爸,背,着,孩子。",
        audioToSpeak = "爸爸背着孩子。"
    ),
    Exercise(
        id = "u126_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我今天腰疼。",
        targetPinyin = "Wǒ jīntiān yāo téng.",
        targetTranslation = "Pinggang saya sakit hari ini.",
        sentenceWithBlank = "____ 今天 腰 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "疼。:téng.", "今天:jīntiān", "腰:yāo"),
        correctAnswer = "我,疼。",
        audioToSpeak = "我今天腰疼。"
    ),
    Exercise(
        id = "u126_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸背着孩子。",
        targetPinyin = "Bàba bèi zhe háizi.",
        targetTranslation = "Ayah sedang menggendong anak.",
        sentenceWithBlank = "____ 背 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "孩子。:háizi.", "着:zhe", "背:bèi"),
        correctAnswer = "爸爸,孩子。",
        audioToSpeak = "爸爸背着孩子。"
    ),
    Exercise(
        id = "u126_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背",
        targetPinyin = "bèi",
        targetTranslation = "punggung; menggendong",
        correctAnswer = "punggung; menggendong",
        audioToSpeak = "背",
        pictureOptions = listOf(
            PictureOption("u126_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u126_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u126_s2_p1_opt1_1", "punggung; menggendong", "", R.drawable.art_med_healthy, true),
            PictureOption("u126_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u126_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "腰",
        targetPinyin = "yāo",
        targetTranslation = "pinggang",
        correctAnswer = "pinggang",
        audioToSpeak = "腰",
        pictureOptions = listOf(
            PictureOption("u126_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u126_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u126_s2_p1_opt2_1", "pinggang", "", R.drawable.art_med_healthy, true),
            PictureOption("u126_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u126_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胃",
        targetPinyin = "wèi",
        targetTranslation = "lambung, perut",
        correctAnswer = "lambung, perut",
        audioToSpeak = "胃",
        pictureOptions = listOf(
            PictureOption("u126_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u126_s2_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u126_s2_p1_q3_pc1_opt3", "lambung, perut", "", R.drawable.art_edu_notebook, true),
            PictureOption("u126_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u126_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s2_p1_m3_1", "背", "bèi", "punggung; menggendong"),
            MatchPairItem("u126_s2_p1_m3_2", "腰", "yāo", "pinggang"),
            MatchPairItem("u126_s2_p1_m3_3", "胃", "wèi", "lambung, perut")
        )
    ),

    Exercise(
        id = "u126_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "punggung; menggendong",
        sentenceWithBlank = "背 (________)",
        targetHanzi = "背",
        targetPinyin = "bèi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "背"
    ),

    Exercise(
        id = "u126_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinggang",
        sentenceWithBlank = "腰 (________)",
        targetHanzi = "腰",
        targetPinyin = "yāo",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "腰"
    ),

    Exercise(
        id = "u126_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 今天 腰 疼。",
        targetPinyin = "Wǒ jīntiān yāo téng.",
        targetTranslation = "Pinggang saya sakit hari ini.",
        correctAnswer = "Pinggang saya sakit hari ini.",
        audioToSpeak = "我今天腰疼。",
        options = listOf(
            "Pinggang saya sakit hari ini.",
            "Makan terlalu pedas tidak baik untuk lambung.",
            "Duduk terlalu lama membuat punggung pegal.",
            "Giginya sangat putih."
        )
    ),

    Exercise(
        id = "u126_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 背 着 孩子。",
        targetPinyin = "Bàba bèi zhe háizi.",
        targetTranslation = "Ayah sedang menggendong anak.",
        correctAnswer = "Ayah sedang menggendong anak.",
        illustrationRes = 0,
        audioToSpeak = "爸爸背着孩子。",
        options = listOf(
            "Ayah sedang menggendong anak.",
            "Jangan terus menunduk melihat ponsel.",
            "Saya melukai jari saat memotong sayur.",
            "Menyikat gigi setiap hari bisa menjaga gigi."
        )
    ),

    Exercise(
        id = "u126_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pinggang saya sakit hari ini.",
        targetHanzi = "我 今天 腰 疼。",
        targetPinyin = "Wǒ jīntiān yāo téng.",
        wordChips = listOf("今天:jīntiān", "疼。:téng.", "我:Wǒ", "腰:yāo"),
        correctAnswer = "我,今天,腰,疼。",
        illustrationRes = 0,
        audioToSpeak = "我今天腰疼。"
    ),

    Exercise(
        id = "u126_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah sedang menggendong anak.",
        targetHanzi = "爸爸 背 着 孩子。",
        targetPinyin = "Bàba bèi zhe háizi.",
        wordChips = listOf("着:zhe", "孩子。:háizi.", "爸爸:Bàba", "背:bèi"),
        correctAnswer = "爸爸,背,着,孩子。",
        audioToSpeak = "爸爸背着孩子。"
    )
)

val bab126Stage2Part2Exercises = listOf(
    Exercise(
        id = "u126_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "腰",
        targetPinyin = "yāo",
        targetTranslation = "pinggang",
        correctAnswer = "pinggang",
        audioToSpeak = "腰",
        pictureOptions = listOf(
            PictureOption("u126_s2_p2_opt1_1", "pinggang", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u126_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u126_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u126_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u126_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胃",
        targetPinyin = "wèi",
        targetTranslation = "lambung, perut",
        correctAnswer = "lambung, perut",
        audioToSpeak = "胃",
        pictureOptions = listOf(
            PictureOption("u126_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u126_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u126_s2_p2_opt2_1", "lambung, perut", "", R.drawable.art_edu_notebook, true),
            PictureOption("u126_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u126_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背",
        targetPinyin = "bèi",
        targetTranslation = "punggung; menggendong",
        correctAnswer = "punggung; menggendong",
        audioToSpeak = "背",
        pictureOptions = listOf(
            PictureOption("u126_s2_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u126_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u126_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u126_s2_p2_q3_pc1_opt2", "punggung; menggendong", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u126_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s2_p2_m3_1", "背", "bèi", "punggung; menggendong"),
            MatchPairItem("u126_s2_p2_m3_2", "腰", "yāo", "pinggang"),
            MatchPairItem("u126_s2_p2_m3_3", "胃", "wèi", "lambung, perut")
        )
    ),

    Exercise(
        id = "u126_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinggang",
        sentenceWithBlank = "腰 (________)",
        targetHanzi = "腰",
        targetPinyin = "yāo",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "腰"
    ),

    Exercise(
        id = "u126_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lambung, perut",
        sentenceWithBlank = "胃 (________)",
        targetHanzi = "胃",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "胃"
    ),

    Exercise(
        id = "u126_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 太 辣 对 胃 不好。",
        targetPinyin = "Chī tài là duì wèi bùhǎo.",
        targetTranslation = "Makan terlalu pedas tidak baik untuk lambung.",
        correctAnswer = "Makan terlalu pedas tidak baik untuk lambung.",
        audioToSpeak = "吃太辣对胃不好。",
        options = listOf(
            "Makan terlalu pedas tidak baik untuk lambung.",
            "Duduk terlalu lama membuat punggung pegal.",
            "Giginya sangat putih.",
            "Jangan terus menunduk melihat ponsel."
        )
    ),

    Exercise(
        id = "u126_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坐 久 了 背 会 酸。",
        targetPinyin = "Zuò jiǔ le bèi huì suān.",
        targetTranslation = "Duduk terlalu lama membuat punggung pegal.",
        correctAnswer = "Duduk terlalu lama membuat punggung pegal.",
        illustrationRes = 0,
        audioToSpeak = "坐久了背会酸。",
        options = listOf(
            "Duduk terlalu lama membuat punggung pegal.",
            "Saya melukai jari saat memotong sayur.",
            "Menyikat gigi setiap hari bisa menjaga gigi.",
            "Di dalam kotak ada buku."
        )
    ),

    Exercise(
        id = "u126_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan terlalu pedas tidak baik untuk lambung.",
        targetHanzi = "吃 太 辣 对 胃 不好。",
        targetPinyin = "Chī tài là duì wèi bùhǎo.",
        wordChips = listOf("对:duì", "太:tài", "胃:wèi", "辣:là", "吃:Chī", "不好。:bùhǎo."),
        correctAnswer = "吃,太,辣,对,胃,不好。",
        illustrationRes = 0,
        audioToSpeak = "吃太辣对胃不好。"
    ),

    Exercise(
        id = "u126_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Duduk terlalu lama membuat punggung pegal.",
        targetHanzi = "坐 久 了 背 会 酸。",
        targetPinyin = "Zuò jiǔ le bèi huì suān.",
        wordChips = listOf("酸。:suān.", "坐:Zuò", "了:le", "会:huì", "背:bèi", "久:jiǔ"),
        correctAnswer = "坐,久,了,背,会,酸。",
        audioToSpeak = "坐久了背会酸。"
    )
)
