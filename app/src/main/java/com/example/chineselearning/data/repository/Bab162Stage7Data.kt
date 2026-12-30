package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage7Part1Exercises = listOf(
    Exercise(
        id = "u162_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "北京有很多胡同。",
        targetPinyin = "Běijīng yǒu hěn duō hútòng.",
        targetTranslation = "Beijing memiliki banyak gang tradisional.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "很:hěn", "北京:Běijīng", "多:duō", "胡同。:hútòng."),
        correctAnswer = "北京,有,很,多,胡同。",
        audioToSpeak = "北京有很多胡同。"
    ),
    Exercise(
        id = "u162_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这张画不丑。",
        targetPinyin = "Zhè zhāng huà bù chǒu.",
        targetTranslation = "Lukisan ini tidak jelek.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("丑。:chǒu.", "张:zhāng", "这:Zhè", "不:bù", "画:huà"),
        correctAnswer = "这,张,画,不,丑。",
        audioToSpeak = "这张画不丑。"
    ),
    Exercise(
        id = "u162_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "北京有很多胡同。",
        targetPinyin = "Běijīng yǒu hěn duō hútòng.",
        targetTranslation = "Beijing memiliki banyak gang tradisional.",
        sentenceWithBlank = "____ 有 很 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("北京:Běijīng", "胡同。:hútòng.", "有:yǒu", "很:hěn"),
        correctAnswer = "北京,胡同。",
        audioToSpeak = "北京有很多胡同。"
    ),
    Exercise(
        id = "u162_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这张画不丑。",
        targetPinyin = "Zhè zhāng huà bù chǒu.",
        targetTranslation = "Lukisan ini tidak jelek.",
        sentenceWithBlank = "____ 张 画 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "丑。:chǒu.", "张:zhāng", "不:bù"),
        correctAnswer = "这,丑。",
        audioToSpeak = "这张画不丑。"
    ),
    Exercise(
        id = "u162_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胡同",
        targetPinyin = "hútòng",
        targetTranslation = "Gang tradisional / hutong",
        correctAnswer = "Gang tradisional / hutong",
        audioToSpeak = "胡同",
        pictureOptions = listOf(
            PictureOption("u162_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u162_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u162_s7_p1_opt1_1", "Gang tradisional / hutong", "", R.drawable.art_body_face, true),
            PictureOption("u162_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u162_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丑",
        targetPinyin = "chǒu",
        targetTranslation = "Jelek / buruk rupa",
        correctAnswer = "Jelek / buruk rupa",
        audioToSpeak = "丑",
        pictureOptions = listOf(
            PictureOption("u162_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u162_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u162_s7_p1_opt2_1", "Jelek / buruk rupa", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u162_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u162_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s7_p1_m3_1", "胡同", "hútòng", "Gang tradisional / hutong"),
            MatchPairItem("u162_s7_p1_m3_2", "丑", "chǒu", "Jelek / buruk rupa")
        )
    ),

    Exercise(
        id = "u162_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gang tradisional / hutong",
        sentenceWithBlank = "胡同 (________)",
        targetHanzi = "胡同",
        targetPinyin = "hútòng",
        correctAnswer = "hutong",
        keyboardKeys = listOf("h", "u", "t", "o", "n", "g", "a", "e", "i", "s", "l", "m"),
        audioToSpeak = "胡同"
    ),

    Exercise(
        id = "u162_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jelek / buruk rupa",
        sentenceWithBlank = "丑 (________)",
        targetHanzi = "丑",
        targetPinyin = "chǒu",
        correctAnswer = "chou",
        keyboardKeys = listOf("c", "h", "o", "u", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "丑"
    ),

    Exercise(
        id = "u162_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北京 有 很 多 胡同。",
        targetPinyin = "Běijīng yǒu hěn duō hútòng.",
        targetTranslation = "Beijing memiliki banyak gang tradisional.",
        correctAnswer = "Beijing memiliki banyak gang tradisional.",
        audioToSpeak = "北京有很多胡同。",
        options = listOf(
            "Beijing memiliki banyak gang tradisional.",
            "Perusahaan ingin menurunkan biaya produksi.",
            "Ini adalah rencana jangka pendek.",
            "Dia menekuni bidang pendidikan."
        )
    ),

    Exercise(
        id = "u162_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 张 画 不 丑。",
        targetPinyin = "Zhè zhāng huà bù chǒu.",
        targetTranslation = "Lukisan ini tidak jelek.",
        correctAnswer = "Lukisan ini tidak jelek.",
        illustrationRes = 0,
        audioToSpeak = "这张画不丑。",
        options = listOf(
            "Lukisan ini tidak jelek.",
            "Tembok Besar adalah simbol penting Tiongkok.",
            "Beijing memiliki banyak gang tradisional.",
            "Kami suka berjalan-jalan ke hutong tua."
        )
    ),

    Exercise(
        id = "u162_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beijing memiliki banyak gang tradisional.",
        targetHanzi = "北京 有 很 多 胡同。",
        targetPinyin = "Běijīng yǒu hěn duō hútòng.",
        wordChips = listOf("有:yǒu", "很:hěn", "北京:Běijīng", "多:duō", "胡同。:hútòng."),
        correctAnswer = "北京,有,很,多,胡同。",
        illustrationRes = 0,
        audioToSpeak = "北京有很多胡同。"
    ),

    Exercise(
        id = "u162_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lukisan ini tidak jelek.",
        targetHanzi = "这 张 画 不 丑。",
        targetPinyin = "Zhè zhāng huà bù chǒu.",
        wordChips = listOf("丑。:chǒu.", "张:zhāng", "这:Zhè", "不:bù", "画:huà"),
        correctAnswer = "这,张,画,不,丑。",
        audioToSpeak = "这张画不丑。"
    )
)

val bab162Stage7Part2Exercises = listOf(
    Exercise(
        id = "u162_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丑",
        targetPinyin = "chǒu",
        targetTranslation = "Jelek / buruk rupa",
        correctAnswer = "Jelek / buruk rupa",
        audioToSpeak = "丑",
        pictureOptions = listOf(
            PictureOption("u162_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u162_s7_p2_opt1_1", "Jelek / buruk rupa", "", R.drawable.art_digi_internet, true),
            PictureOption("u162_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u162_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u162_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胡同",
        targetPinyin = "hútòng",
        targetTranslation = "Gang tradisional / hutong",
        correctAnswer = "Gang tradisional / hutong",
        audioToSpeak = "胡同",
        pictureOptions = listOf(
            PictureOption("u162_s7_p2_q2_pc1_opt4", "Gang tradisional / hutong", "", R.drawable.art_body_face, true),
            PictureOption("u162_s7_p2_q2_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u162_s7_p2_q2_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u162_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u162_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s7_p2_m2_1", "胡同", "hútòng", "Gang tradisional / hutong"),
            MatchPairItem("u162_s7_p2_m2_2", "丑", "chǒu", "Jelek / buruk rupa")
        )
    ),

    Exercise(
        id = "u162_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jelek / buruk rupa",
        sentenceWithBlank = "丑 (________)",
        targetHanzi = "丑",
        targetPinyin = "chǒu",
        correctAnswer = "chou",
        keyboardKeys = listOf("c", "h", "o", "u", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "丑"
    ),

    Exercise(
        id = "u162_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 喜欢 去 老 胡同 散步。",
        targetPinyin = "Wǒmen xǐhuan qù lǎo hútòng sànbù.",
        targetTranslation = "Kami suka berjalan-jalan ke hutong tua.",
        correctAnswer = "Kami suka berjalan-jalan ke hutong tua.",
        audioToSpeak = "我们喜欢去老胡同散步。",
        options = listOf(
            "Kami suka berjalan-jalan ke hutong tua.",
            "Ini adalah rencana jangka pendek.",
            "Dia menekuni bidang pendidikan.",
            "Melakukan sesuatu harus punya rencana jangka panjang."
        )
    ),

    Exercise(
        id = "u162_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 样子 虽然 丑 但是 很好用。",
        targetPinyin = "Zhège yàngzi suīrán chǒu dànshì hěnhǎoyòng.",
        targetTranslation = "Bentuknya meski jelek tapi sangat berguna.",
        correctAnswer = "Bentuknya meski jelek tapi sangat berguna.",
        illustrationRes = 0,
        audioToSpeak = "这个样子虽然丑但是很好用。",
        options = listOf(
            "Bentuknya meski jelek tapi sangat berguna.",
            "Beijing memiliki banyak gang tradisional.",
            "Lukisan ini tidak jelek.",
            "Kami suka berjalan-jalan ke hutong tua."
        )
    ),

    Exercise(
        id = "u162_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami suka berjalan-jalan ke hutong tua.",
        targetHanzi = "我们 喜欢 去 老 胡同 散步。",
        targetPinyin = "Wǒmen xǐhuan qù lǎo hútòng sànbù.",
        wordChips = listOf("老:lǎo", "去:qù", "喜欢:xǐhuan", "胡同:hútòng", "我们:Wǒmen", "散步。:sànbù."),
        correctAnswer = "我们,喜欢,去,老,胡同,散步。",
        illustrationRes = 0,
        audioToSpeak = "我们喜欢去老胡同散步。"
    ),

    Exercise(
        id = "u162_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bentuknya meski jelek tapi sangat berguna.",
        targetHanzi = "这个 样子 虽然 丑 但是 很好用。",
        targetPinyin = "Zhège yàngzi suīrán chǒu dànshì hěnhǎoyòng.",
        wordChips = listOf("很好用。:hěnhǎoyòng.", "丑:chǒu", "样子:yàngzi", "但是:dànshì", "这个:Zhège", "虽然:suīrán"),
        correctAnswer = "这个,样子,虽然,丑,但是,很好用。",
        audioToSpeak = "这个样子虽然丑但是很好用。"
    )
)
