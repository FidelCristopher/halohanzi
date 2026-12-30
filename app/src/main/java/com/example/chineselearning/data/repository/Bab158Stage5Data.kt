package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage5Part1Exercises = listOf(
    Exercise(
        id = "u158_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢分享快乐。",
        targetPinyin = "Wǒ xǐhuan fēnxiǎng kuàilè.",
        targetTranslation = "Saya suka berbagi kebahagiaan.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("分享:fēnxiǎng", "我:Wǒ", "喜欢:xǐhuan", "快乐。:kuàilè."),
        correctAnswer = "我,喜欢,分享,快乐。",
        audioToSpeak = "我喜欢分享快乐。"
    ),
    Exercise(
        id = "u158_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我的秘密。",
        targetPinyin = "Zhè shì wǒ de mìmì.",
        targetTranslation = "Ini adalah rahasia saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "我:wǒ", "的:de", "秘密。:mìmì.", "是:shì"),
        correctAnswer = "这,是,我,的,秘密。",
        audioToSpeak = "这是我的秘密。"
    ),
    Exercise(
        id = "u158_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢分享快乐。",
        targetPinyin = "Wǒ xǐhuan fēnxiǎng kuàilè.",
        targetTranslation = "Saya suka berbagi kebahagiaan.",
        sentenceWithBlank = "____ 喜欢 分享 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "快乐。:kuàilè.", "分享:fēnxiǎng", "喜欢:xǐhuan"),
        correctAnswer = "我,快乐。",
        audioToSpeak = "我喜欢分享快乐。"
    ),
    Exercise(
        id = "u158_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我的秘密。",
        targetPinyin = "Zhè shì wǒ de mìmì.",
        targetTranslation = "Ini adalah rahasia saya.",
        sentenceWithBlank = "____ 是 我 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "秘密。:mìmì.", "我:wǒ", "的:de"),
        correctAnswer = "这,秘密。",
        audioToSpeak = "这是我的秘密。"
    ),
    Exercise(
        id = "u158_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分享",
        targetPinyin = "fēnxiǎng",
        targetTranslation = "Berbagi",
        correctAnswer = "Berbagi",
        audioToSpeak = "分享",
        pictureOptions = listOf(
            PictureOption("u158_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u158_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u158_s5_p1_opt1_1", "Berbagi", "", R.drawable.art_time_clock, true),
            PictureOption("u158_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u158_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秘密",
        targetPinyin = "mìmì",
        targetTranslation = "Rahasia",
        correctAnswer = "Rahasia",
        audioToSpeak = "秘密",
        pictureOptions = listOf(
            PictureOption("u158_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u158_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u158_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u158_s5_p1_opt2_1", "Rahasia", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u158_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领带",
        targetPinyin = "lǐngdài",
        targetTranslation = "Dasi",
        correctAnswer = "Dasi",
        audioToSpeak = "领带",
        pictureOptions = listOf(
            PictureOption("u158_s5_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u158_s5_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u158_s5_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u158_s5_p1_q3_pc1_opt4", "Dasi", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u158_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s5_p1_m3_1", "分享", "fēnxiǎng", "Berbagi"),
            MatchPairItem("u158_s5_p1_m3_2", "秘密", "mìmì", "Rahasia"),
            MatchPairItem("u158_s5_p1_m3_3", "领带", "lǐngdài", "Dasi")
        )
    ),

    Exercise(
        id = "u158_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbagi",
        sentenceWithBlank = "分享 (________)",
        targetHanzi = "分享",
        targetPinyin = "fēnxiǎng",
        correctAnswer = "fenxiang",
        keyboardKeys = listOf("f", "e", "n", "x", "i", "a", "g", "o", "u", "h", "s", "t"),
        audioToSpeak = "分享"
    ),

    Exercise(
        id = "u158_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rahasia",
        sentenceWithBlank = "秘密 (________)",
        targetHanzi = "秘密",
        targetPinyin = "mìmì",
        correctAnswer = "mimi",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "秘密"
    ),

    Exercise(
        id = "u158_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 分享 快乐。",
        targetPinyin = "Wǒ xǐhuan fēnxiǎng kuàilè.",
        targetTranslation = "Saya suka berbagi kebahagiaan.",
        correctAnswer = "Saya suka berbagi kebahagiaan.",
        audioToSpeak = "我喜欢分享快乐。",
        options = listOf(
            "Saya suka berbagi kebahagiaan.",
            "Ayo kita adakan perjalanan wisata akhir pekan ini.",
            "Hal ini membuat saya senang.",
            "Persiapan kami sangat matang."
        )
    ),

    Exercise(
        id = "u158_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 我 的 秘密。",
        targetPinyin = "Zhè shì wǒ de mìmì.",
        targetTranslation = "Ini adalah rahasia saya.",
        correctAnswer = "Ini adalah rahasia saya.",
        illustrationRes = 0,
        audioToSpeak = "这是我的秘密。",
        options = listOf(
            "Ini adalah rahasia saya.",
            "Ayah hari ini memakai dasi baru.",
            "Kamu bisa berbagi foto dengan teman.",
            "Kami sedang memasang AC."
        )
    ),

    Exercise(
        id = "u158_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka berbagi kebahagiaan.",
        targetHanzi = "我 喜欢 分享 快乐。",
        targetPinyin = "Wǒ xǐhuan fēnxiǎng kuàilè.",
        wordChips = listOf("分享:fēnxiǎng", "我:Wǒ", "喜欢:xǐhuan", "快乐。:kuàilè."),
        correctAnswer = "我,喜欢,分享,快乐。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢分享快乐。"
    ),

    Exercise(
        id = "u158_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah rahasia saya.",
        targetHanzi = "这 是 我 的 秘密。",
        targetPinyin = "Zhè shì wǒ de mìmì.",
        wordChips = listOf("这:Zhè", "我:wǒ", "的:de", "秘密。:mìmì.", "是:shì"),
        correctAnswer = "这,是,我,的,秘密。",
        audioToSpeak = "这是我的秘密。"
    )
)

val bab158Stage5Part2Exercises = listOf(
    Exercise(
        id = "u158_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秘密",
        targetPinyin = "mìmì",
        targetTranslation = "Rahasia",
        correctAnswer = "Rahasia",
        audioToSpeak = "秘密",
        pictureOptions = listOf(
            PictureOption("u158_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u158_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u158_s5_p2_opt1_1", "Rahasia", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u158_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u158_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领带",
        targetPinyin = "lǐngdài",
        targetTranslation = "Dasi",
        correctAnswer = "Dasi",
        audioToSpeak = "领带",
        pictureOptions = listOf(
            PictureOption("u158_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u158_s5_p2_opt2_1", "Dasi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u158_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u158_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u158_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分享",
        targetPinyin = "fēnxiǎng",
        targetTranslation = "Berbagi",
        correctAnswer = "Berbagi",
        audioToSpeak = "分享",
        pictureOptions = listOf(
            PictureOption("u158_s5_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u158_s5_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u158_s5_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u158_s5_p2_q3_pc1_opt1", "Berbagi", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u158_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s5_p2_m3_1", "分享", "fēnxiǎng", "Berbagi"),
            MatchPairItem("u158_s5_p2_m3_2", "秘密", "mìmì", "Rahasia"),
            MatchPairItem("u158_s5_p2_m3_3", "领带", "lǐngdài", "Dasi")
        )
    ),

    Exercise(
        id = "u158_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rahasia",
        sentenceWithBlank = "秘密 (________)",
        targetHanzi = "秘密",
        targetPinyin = "mìmì",
        correctAnswer = "mimi",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "秘密"
    ),

    Exercise(
        id = "u158_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dasi",
        sentenceWithBlank = "领带 (________)",
        targetHanzi = "领带",
        targetPinyin = "lǐngdài",
        correctAnswer = "lingdai",
        keyboardKeys = listOf("l", "i", "n", "g", "d", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "领带"
    ),

    Exercise(
        id = "u158_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 今天 戴 了 新 领带。",
        targetPinyin = "Bàba jīntiān dài le xīn lǐngdài.",
        targetTranslation = "Ayah hari ini memakai dasi baru.",
        correctAnswer = "Ayah hari ini memakai dasi baru.",
        audioToSpeak = "爸爸今天戴了新领带。",
        options = listOf(
            "Ayah hari ini memakai dasi baru.",
            "Hal ini membuat saya senang.",
            "Persiapan kami sangat matang.",
            "Dia adalah orang yang sangat berbakat."
        )
    ),

    Exercise(
        id = "u158_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 可以 和 朋友 分享 照片。",
        targetPinyin = "Nǐ kěyǐ hé péngyou fēnxiǎng zhàopiàn.",
        targetTranslation = "Kamu bisa berbagi foto dengan teman.",
        correctAnswer = "Kamu bisa berbagi foto dengan teman.",
        illustrationRes = 0,
        audioToSpeak = "你可以和朋友分享照片。",
        options = listOf(
            "Kamu bisa berbagi foto dengan teman.",
            "Ayah hari ini memakai dasi baru.",
            "Kami sedang memasang AC.",
            "Di dalam buah banyak kadar airnya."
        )
    ),

    Exercise(
        id = "u158_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah hari ini memakai dasi baru.",
        targetHanzi = "爸爸 今天 戴 了 新 领带。",
        targetPinyin = "Bàba jīntiān dài le xīn lǐngdài.",
        wordChips = listOf("戴:dài", "今天:jīntiān", "新:xīn", "了:le", "领带。:lǐngdài.", "爸爸:Bàba"),
        correctAnswer = "爸爸,今天,戴,了,新,领带。",
        illustrationRes = 0,
        audioToSpeak = "爸爸今天戴了新领带。"
    ),

    Exercise(
        id = "u158_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa berbagi foto dengan teman.",
        targetHanzi = "你 可以 和 朋友 分享 照片。",
        targetPinyin = "Nǐ kěyǐ hé péngyou fēnxiǎng zhàopiàn.",
        wordChips = listOf("照片。:zhàopiàn.", "朋友:péngyou", "你:Nǐ", "和:hé", "分享:fēnxiǎng", "可以:kěyǐ"),
        correctAnswer = "你,可以,和,朋友,分享,照片。",
        audioToSpeak = "你可以和朋友分享照片。"
    )
)
