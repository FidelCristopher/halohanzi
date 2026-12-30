package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab109Stage8Part1Exercises = listOf(
    Exercise(
        id = "u109_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷喜欢品茶。",
        targetPinyin = "Yéye xǐhuan pǐn chá.",
        targetTranslation = "Kakek suka menikmati teh.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("茶。:chá.", "喜欢:xǐhuan", "品:pǐn", "爷爷:Yéye"),
        correctAnswer = "爷爷,喜欢,品,茶。",
        audioToSpeak = "爷爷喜欢品茶。"
    ),
    Exercise(
        id = "u109_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是一次性杯子。",
        targetPinyin = "Zhè shì yícìxìng bēizi.",
        targetTranslation = "Ini adalah gelas sekali pakai.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "是:shì", "一次性:yícìxìng", "杯子。:bēizi."),
        correctAnswer = "这,是,一次性,杯子。",
        audioToSpeak = "这是一次性杯子。"
    ),
    Exercise(
        id = "u109_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷喜欢品茶。",
        targetPinyin = "Yéye xǐhuan pǐn chá.",
        targetTranslation = "Kakek suka menikmati teh.",
        sentenceWithBlank = "____ 喜欢 品 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "茶。:chá.", "喜欢:xǐhuan", "品:pǐn"),
        correctAnswer = "爷爷,茶。",
        audioToSpeak = "爷爷喜欢品茶。"
    ),
    Exercise(
        id = "u109_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是一次性杯子。",
        targetPinyin = "Zhè shì yícìxìng bēizi.",
        targetTranslation = "Ini adalah gelas sekali pakai.",
        sentenceWithBlank = "____ 是 一次性 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "杯子。:bēizi.", "是:shì", "一次性:yícìxìng"),
        correctAnswer = "这,杯子。",
        audioToSpeak = "这是一次性杯子。"
    ),
    Exercise(
        id = "u109_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品",
        targetPinyin = "pǐn",
        targetTranslation = "Kualitas",
        correctAnswer = "Kualitas",
        audioToSpeak = "品",
        pictureOptions = listOf(
            PictureOption("u109_s8_p1_opt1_1", "Kualitas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u109_s8_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u109_s8_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u109_s8_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u109_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一次性",
        targetPinyin = "yícìxìng",
        targetTranslation = "Sekali pakai / sekaligus",
        correctAnswer = "Sekali pakai / sekaligus",
        audioToSpeak = "一次性",
        pictureOptions = listOf(
            PictureOption("u109_s8_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u109_s8_p1_opt2_1", "Sekali pakai / sekaligus", "", R.drawable.art_digi_internet, true),
            PictureOption("u109_s8_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u109_s8_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u109_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s8_p1_m3_1", "品", "pǐn", "Kualitas"),
            MatchPairItem("u109_s8_p1_m3_2", "一次性", "yícìxìng", "Sekali pakai / sekaligus")
        )
    ),

    Exercise(
        id = "u109_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kualitas",
        sentenceWithBlank = "品 (________)",
        targetHanzi = "品",
        targetPinyin = "pǐn",
        correctAnswer = "pin",
        keyboardKeys = listOf("p", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "品"
    ),

    Exercise(
        id = "u109_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sekali pakai / sekaligus",
        sentenceWithBlank = "一次性 (________)",
        targetHanzi = "一次性",
        targetPinyin = "yícìxìng",
        correctAnswer = "yicixing",
        keyboardKeys = listOf("y", "i", "c", "x", "n", "g", "a", "e", "o", "u", "h", "s"),
        audioToSpeak = "一次性"
    ),

    Exercise(
        id = "u109_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 喜欢 品 茶。",
        targetPinyin = "Yéye xǐhuan pǐn chá.",
        targetTranslation = "Kakek suka menikmati teh.",
        correctAnswer = "Kakek suka menikmati teh.",
        audioToSpeak = "爷爷喜欢品茶。",
        options = listOf(
            "Kakek suka menikmati teh.",
            "Dia pandai melukis.",
            "Di antara kami terjalin persahabatan yang erat.",
            "Kakak sangat pandai berkomunikasi dengan orang lain."
        )
    ),

    Exercise(
        id = "u109_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 一次性 杯子。",
        targetPinyin = "Zhè shì yícìxìng bēizi.",
        targetTranslation = "Ini adalah gelas sekali pakai.",
        correctAnswer = "Ini adalah gelas sekali pakai.",
        illustrationRes = 0,
        audioToSpeak = "这是一次性杯子。",
        options = listOf(
            "Ini adalah gelas sekali pakai.",
            "Hari ini sangat dingin, jangan pakai baju terlalu tipis.",
            "Tas sekolahnya berat, biar kubantu membawanya.",
            "Kakek suka menikmati teh."
        )
    ),

    Exercise(
        id = "u109_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek suka menikmati teh.",
        targetHanzi = "爷爷 喜欢 品 茶。",
        targetPinyin = "Yéye xǐhuan pǐn chá.",
        wordChips = listOf("茶。:chá.", "喜欢:xǐhuan", "品:pǐn", "爷爷:Yéye"),
        correctAnswer = "爷爷,喜欢,品,茶。",
        illustrationRes = 0,
        audioToSpeak = "爷爷喜欢品茶。"
    ),

    Exercise(
        id = "u109_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah gelas sekali pakai.",
        targetHanzi = "这 是 一次性 杯子。",
        targetPinyin = "Zhè shì yícìxìng bēizi.",
        wordChips = listOf("这:Zhè", "是:shì", "一次性:yícìxìng", "杯子。:bēizi."),
        correctAnswer = "这,是,一次性,杯子。",
        audioToSpeak = "这是一次性杯子。"
    )
)

val bab109Stage8Part2Exercises = listOf(
    Exercise(
        id = "u109_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一次性",
        targetPinyin = "yícìxìng",
        targetTranslation = "Sekali pakai / sekaligus",
        correctAnswer = "Sekali pakai / sekaligus",
        audioToSpeak = "一次性",
        pictureOptions = listOf(
            PictureOption("u109_s8_p2_opt1_1", "Sekali pakai / sekaligus", "", R.drawable.art_digi_internet, true),
            PictureOption("u109_s8_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u109_s8_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u109_s8_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u109_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品",
        targetPinyin = "pǐn",
        targetTranslation = "Kualitas",
        correctAnswer = "Kualitas",
        audioToSpeak = "品",
        pictureOptions = listOf(
            PictureOption("u109_s8_p2_q2_pc1_opt3", "Kualitas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u109_s8_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u109_s8_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u109_s8_p2_q2_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u109_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s8_p2_m2_1", "品", "pǐn", "Kualitas"),
            MatchPairItem("u109_s8_p2_m2_2", "一次性", "yícìxìng", "Sekali pakai / sekaligus")
        )
    ),

    Exercise(
        id = "u109_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sekali pakai / sekaligus",
        sentenceWithBlank = "一次性 (________)",
        targetHanzi = "一次性",
        targetPinyin = "yícìxìng",
        correctAnswer = "yicixing",
        keyboardKeys = listOf("y", "i", "c", "x", "n", "g", "a", "e", "o", "u", "h", "s"),
        audioToSpeak = "一次性"
    ),

    Exercise(
        id = "u109_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 少 用 一次性 筷子。",
        targetPinyin = "Wǒmen yào shǎo yòng yícìxìng kuàizi.",
        targetTranslation = "Kita harus mengurangi penggunaan sumpit sekali pakai.",
        correctAnswer = "Kita harus mengurangi penggunaan sumpit sekali pakai.",
        audioToSpeak = "我们要少用一次性筷子。",
        options = listOf(
            "Kita harus mengurangi penggunaan sumpit sekali pakai.",
            "Di antara kami terjalin persahabatan yang erat.",
            "Kakak sangat pandai berkomunikasi dengan orang lain.",
            "Sinar matahari di sini sangat cukup."
        )
    ),

    Exercise(
        id = "u109_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 一起 坐下 慢慢 品 茶。",
        targetPinyin = "Dàjiā yīqǐ zuòxià mànmàn pǐn chá.",
        targetTranslation = "Semua orang duduk bersama menikmati teh perlahan.",
        correctAnswer = "Semua orang duduk bersama menikmati teh perlahan.",
        illustrationRes = 0,
        audioToSpeak = "大家一起坐下慢慢品茶。",
        options = listOf(
            "Semua orang duduk bersama menikmati teh perlahan.",
            "Tas sekolahnya berat, biar kubantu membawanya.",
            "Kakek suka menikmati teh.",
            "Ini adalah gelas sekali pakai."
        )
    ),

    Exercise(
        id = "u109_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mengurangi penggunaan sumpit sekali pakai.",
        targetHanzi = "我们 要 少 用 一次性 筷子。",
        targetPinyin = "Wǒmen yào shǎo yòng yícìxìng kuàizi.",
        wordChips = listOf("要:yào", "筷子。:kuàizi.", "一次性:yícìxìng", "我们:Wǒmen", "少:shǎo", "用:yòng"),
        correctAnswer = "我们,要,少,用,一次性,筷子。",
        illustrationRes = 0,
        audioToSpeak = "我们要少用一次性筷子。"
    ),

    Exercise(
        id = "u109_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang duduk bersama menikmati teh perlahan.",
        targetHanzi = "大家 一起 坐下 慢慢 品 茶。",
        targetPinyin = "Dàjiā yīqǐ zuòxià mànmàn pǐn chá.",
        wordChips = listOf("品:pǐn", "慢慢:mànmàn", "坐下:zuòxià", "大家:Dàjiā", "一起:yīqǐ", "茶。:chá."),
        correctAnswer = "大家,一起,坐下,慢慢,品,茶。",
        audioToSpeak = "大家一起坐下慢慢品茶。"
    )
)
