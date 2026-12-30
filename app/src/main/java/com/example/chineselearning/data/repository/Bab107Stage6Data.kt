package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab107Stage6Part1Exercises = listOf(
    Exercise(
        id = "u107_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢看纪录片。",
        targetPinyin = "Wǒ xǐhuan kàn jìlùpiàn.",
        targetTranslation = "Aku suka menonton film dokumenter.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("看:kàn", "纪录片。:jìlùpiàn.", "喜欢:xǐhuan", "我:Wǒ"),
        correctAnswer = "我,喜欢,看,纪录片。",
        audioToSpeak = "我喜欢看纪录片。"
    ),
    Exercise(
        id = "u107_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座城市很繁荣。",
        targetPinyin = "Zhè zuò chéngshì hěn fánróng.",
        targetTranslation = "Kota ini sangat makmur.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("繁荣。:fánróng.", "很:hěn", "城市:chéngshì", "这:Zhè", "座:zuò"),
        correctAnswer = "这,座,城市,很,繁荣。",
        audioToSpeak = "这座城市很繁荣。"
    ),
    Exercise(
        id = "u107_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢看纪录片。",
        targetPinyin = "Wǒ xǐhuan kàn jìlùpiàn.",
        targetTranslation = "Aku suka menonton film dokumenter.",
        sentenceWithBlank = "____ 喜欢 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "纪录片。:jìlùpiàn.", "看:kàn", "喜欢:xǐhuan"),
        correctAnswer = "我,纪录片。",
        audioToSpeak = "我喜欢看纪录片。"
    ),
    Exercise(
        id = "u107_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座城市很繁荣。",
        targetPinyin = "Zhè zuò chéngshì hěn fánróng.",
        targetTranslation = "Kota ini sangat makmur.",
        sentenceWithBlank = "____ 座 城市 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "繁荣。:fánróng.", "很:hěn", "城市:chéngshì"),
        correctAnswer = "这,繁荣。",
        audioToSpeak = "这座城市很繁荣。"
    ),
    Exercise(
        id = "u107_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情景",
        targetPinyin = "qíngjǐng",
        targetTranslation = "Adegan / situasi",
        correctAnswer = "Adegan / situasi",
        audioToSpeak = "情景",
        pictureOptions = listOf(
            PictureOption("u107_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u107_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u107_s6_p1_opt1_1", "Adegan / situasi", "", R.drawable.art_digi_camera, true),
            PictureOption("u107_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u107_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪录片",
        targetPinyin = "jìlùpiàn",
        targetTranslation = "Film dokumenter",
        correctAnswer = "Film dokumenter",
        audioToSpeak = "纪录片",
        pictureOptions = listOf(
            PictureOption("u107_s6_p1_opt2_1", "Film dokumenter", "", R.drawable.art_edu_notebook, true),
            PictureOption("u107_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u107_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u107_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u107_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "繁荣",
        targetPinyin = "fánróng",
        targetTranslation = "Makmur / berkembang pesat",
        correctAnswer = "Makmur / berkembang pesat",
        audioToSpeak = "繁荣",
        pictureOptions = listOf(
            PictureOption("u107_s6_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u107_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u107_s6_p1_q3_pc1_opt1", "Makmur / berkembang pesat", "", R.drawable.art_weather_snow, true),
            PictureOption("u107_s6_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u107_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s6_p1_m3_1", "情景", "qíngjǐng", "Adegan / situasi"),
            MatchPairItem("u107_s6_p1_m3_2", "纪录片", "jìlùpiàn", "Film dokumenter"),
            MatchPairItem("u107_s6_p1_m3_3", "繁荣", "fánróng", "Makmur / berkembang pesat")
        )
    ),

    Exercise(
        id = "u107_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Adegan / situasi",
        sentenceWithBlank = "情景 (________)",
        targetHanzi = "情景",
        targetPinyin = "qíngjǐng",
        correctAnswer = "qingjing",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "情景"
    ),

    Exercise(
        id = "u107_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Film dokumenter",
        sentenceWithBlank = "纪录片 (________)",
        targetHanzi = "纪录片",
        targetPinyin = "jìlùpiàn",
        correctAnswer = "jilupian",
        keyboardKeys = listOf("j", "i", "l", "u", "p", "a", "n", "e", "o", "g", "h", "s"),
        audioToSpeak = "纪录片"
    ),

    Exercise(
        id = "u107_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 看 纪录片。",
        targetPinyin = "Wǒ xǐhuan kàn jìlùpiàn.",
        targetTranslation = "Aku suka menonton film dokumenter.",
        correctAnswer = "Aku suka menonton film dokumenter.",
        audioToSpeak = "我喜欢看纪录片。",
        options = listOf(
            "Aku suka menonton film dokumenter.",
            "Jangan menipuku!",
            "Sesama teman baik tidak seharusnya saling menipu.",
            "Anak anjing sangat peka terhadap suara."
        )
    ),

    Exercise(
        id = "u107_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 城市 很 繁荣。",
        targetPinyin = "Zhè zuò chéngshì hěn fánróng.",
        targetTranslation = "Kota ini sangat makmur.",
        correctAnswer = "Kota ini sangat makmur.",
        illustrationRes = 0,
        audioToSpeak = "这座城市很繁荣。",
        options = listOf(
            "Kota ini sangat makmur.",
            "Aku suka menonton film dokumenter.",
            "Aku masih ingat situasi hari itu.",
            "Film dokumenter ini dibuat dengan sangat bagus."
        )
    ),

    Exercise(
        id = "u107_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku suka menonton film dokumenter.",
        targetHanzi = "我 喜欢 看 纪录片。",
        targetPinyin = "Wǒ xǐhuan kàn jìlùpiàn.",
        wordChips = listOf("看:kàn", "纪录片。:jìlùpiàn.", "喜欢:xǐhuan", "我:Wǒ"),
        correctAnswer = "我,喜欢,看,纪录片。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢看纪录片。"
    ),

    Exercise(
        id = "u107_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota ini sangat makmur.",
        targetHanzi = "这 座 城市 很 繁荣。",
        targetPinyin = "Zhè zuò chéngshì hěn fánróng.",
        wordChips = listOf("繁荣。:fánróng.", "很:hěn", "城市:chéngshì", "这:Zhè", "座:zuò"),
        correctAnswer = "这,座,城市,很,繁荣。",
        audioToSpeak = "这座城市很繁荣。"
    )
)

val bab107Stage6Part2Exercises = listOf(
    Exercise(
        id = "u107_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪录片",
        targetPinyin = "jìlùpiàn",
        targetTranslation = "Film dokumenter",
        correctAnswer = "Film dokumenter",
        audioToSpeak = "纪录片",
        pictureOptions = listOf(
            PictureOption("u107_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u107_s6_p2_opt1_1", "Film dokumenter", "", R.drawable.art_edu_notebook, true),
            PictureOption("u107_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u107_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u107_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "繁荣",
        targetPinyin = "fánróng",
        targetTranslation = "Makmur / berkembang pesat",
        correctAnswer = "Makmur / berkembang pesat",
        audioToSpeak = "繁荣",
        pictureOptions = listOf(
            PictureOption("u107_s6_p2_opt2_1", "Makmur / berkembang pesat", "", R.drawable.art_weather_snow, true),
            PictureOption("u107_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u107_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u107_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u107_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情景",
        targetPinyin = "qíngjǐng",
        targetTranslation = "Adegan / situasi",
        correctAnswer = "Adegan / situasi",
        audioToSpeak = "情景",
        pictureOptions = listOf(
            PictureOption("u107_s6_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u107_s6_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u107_s6_p2_q3_pc1_opt4", "Adegan / situasi", "", R.drawable.art_digi_camera, true),
            PictureOption("u107_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u107_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s6_p2_m3_1", "情景", "qíngjǐng", "Adegan / situasi"),
            MatchPairItem("u107_s6_p2_m3_2", "纪录片", "jìlùpiàn", "Film dokumenter"),
            MatchPairItem("u107_s6_p2_m3_3", "繁荣", "fánróng", "Makmur / berkembang pesat")
        )
    ),

    Exercise(
        id = "u107_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Film dokumenter",
        sentenceWithBlank = "纪录片 (________)",
        targetHanzi = "纪录片",
        targetPinyin = "jìlùpiàn",
        correctAnswer = "jilupian",
        keyboardKeys = listOf("j", "i", "l", "u", "p", "a", "n", "e", "o", "g", "h", "s"),
        audioToSpeak = "纪录片"
    ),

    Exercise(
        id = "u107_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makmur / berkembang pesat",
        sentenceWithBlank = "繁荣 (________)",
        targetHanzi = "繁荣",
        targetPinyin = "fánróng",
        correctAnswer = "fanrong",
        keyboardKeys = listOf("f", "a", "n", "r", "o", "g", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "繁荣"
    ),

    Exercise(
        id = "u107_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 还 记得 那天 的 情景。",
        targetPinyin = "Wǒ hái jìde nàtiān de qíngjǐng.",
        targetTranslation = "Aku masih ingat situasi hari itu.",
        correctAnswer = "Aku masih ingat situasi hari itu.",
        audioToSpeak = "我还记得那天的情景。",
        options = listOf(
            "Aku masih ingat situasi hari itu.",
            "Sesama teman baik tidak seharusnya saling menipu.",
            "Anak anjing sangat peka terhadap suara.",
            "Tolong panaskan susu."
        )
    ),

    Exercise(
        id = "u107_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这部 纪录片 拍 得 非常 好。",
        targetPinyin = "Zhèbù jìlùpiàn pāi de fēicháng hǎo.",
        targetTranslation = "Film dokumenter ini dibuat dengan sangat bagus.",
        correctAnswer = "Film dokumenter ini dibuat dengan sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这部纪录片拍得非常好。",
        options = listOf(
            "Film dokumenter ini dibuat dengan sangat bagus.",
            "Kota ini sangat makmur.",
            "Aku masih ingat situasi hari itu.",
            "Tolong colokkan listriknya."
        )
    ),

    Exercise(
        id = "u107_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku masih ingat situasi hari itu.",
        targetHanzi = "我 还 记得 那天 的 情景。",
        targetPinyin = "Wǒ hái jìde nàtiān de qíngjǐng.",
        wordChips = listOf("那天:nàtiān", "的:de", "情景。:qíngjǐng.", "还:hái", "记得:jìde", "我:Wǒ"),
        correctAnswer = "我,还,记得,那天,的,情景。",
        illustrationRes = 0,
        audioToSpeak = "我还记得那天的情景。"
    ),

    Exercise(
        id = "u107_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film dokumenter ini dibuat dengan sangat bagus.",
        targetHanzi = "这部 纪录片 拍 得 非常 好。",
        targetPinyin = "Zhèbù jìlùpiàn pāi de fēicháng hǎo.",
        wordChips = listOf("得:de", "非常:fēicháng", "纪录片:jìlùpiàn", "拍:pāi", "好。:hǎo.", "这部:Zhèbù"),
        correctAnswer = "这部,纪录片,拍,得,非常,好。",
        audioToSpeak = "这部纪录片拍得非常好。"
    )
)
