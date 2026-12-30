package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage3Part1Exercises = listOf(
    Exercise(
        id = "u178_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家意见很一致。",
        targetPinyin = "Dàjiā yìjiàn hěn yízhì.",
        targetTranslation = "Pendapat semua orang sangat sejalan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "一致。:yízhì.", "意见:yìjiàn", "大家:Dàjiā"),
        correctAnswer = "大家,意见,很,一致。",
        audioToSpeak = "大家意见很一致。"
    ),
    Exercise(
        id = "u178_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我至今还记得他。",
        targetPinyin = "Wǒ zhìjīn hái jìde tā.",
        targetTranslation = "Hingga kini saya masih mengingatnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他。:tā.", "至今:zhìjīn", "还:hái", "记得:jìde", "我:Wǒ"),
        correctAnswer = "我,至今,还,记得,他。",
        audioToSpeak = "我至今还记得他。"
    ),
    Exercise(
        id = "u178_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家意见很一致。",
        targetPinyin = "Dàjiā yìjiàn hěn yízhì.",
        targetTranslation = "Pendapat semua orang sangat sejalan.",
        sentenceWithBlank = "____ 意见 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "一致。:yízhì.", "很:hěn", "意见:yìjiàn"),
        correctAnswer = "大家,一致。",
        audioToSpeak = "大家意见很一致。"
    ),
    Exercise(
        id = "u178_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我至今还记得他。",
        targetPinyin = "Wǒ zhìjīn hái jìde tā.",
        targetTranslation = "Hingga kini saya masih mengingatnya.",
        sentenceWithBlank = "____ 至今 还 记得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "他。:tā.", "至今:zhìjīn", "还:hái"),
        correctAnswer = "我,他。",
        audioToSpeak = "我至今还记得他。"
    ),
    Exercise(
        id = "u178_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假如",
        targetPinyin = "jiǎrú",
        targetTranslation = "seandainya, jika",
        correctAnswer = "seandainya, jika",
        audioToSpeak = "假如",
        pictureOptions = listOf(
            PictureOption("u178_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u178_s3_p1_opt1_1", "seandainya, jika", "", R.drawable.art_digi_internet, true),
            PictureOption("u178_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u178_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u178_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至今",
        targetPinyin = "zhìjīn",
        targetTranslation = "hingga kini, sampai sekarang",
        correctAnswer = "hingga kini, sampai sekarang",
        audioToSpeak = "至今",
        pictureOptions = listOf(
            PictureOption("u178_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u178_s3_p1_opt2_1", "hingga kini, sampai sekarang", "", R.drawable.art_digi_internet, true),
            PictureOption("u178_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u178_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一致",
        targetPinyin = "yízhì",
        targetTranslation = "seragam",
        correctAnswer = "seragam",
        audioToSpeak = "一致",
        pictureOptions = listOf(
            PictureOption("u178_s3_p1_q3_pc1_opt4", "seragam", "", R.drawable.art_digi_camera, true),
            PictureOption("u178_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u178_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u178_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s3_p1_m3_1", "假如", "jiǎrú", "seandainya, jika"),
            MatchPairItem("u178_s3_p1_m3_2", "至今", "zhìjīn", "hingga kini, sampai sekarang"),
            MatchPairItem("u178_s3_p1_m3_3", "一致", "yízhì", "seragam")
        )
    ),

    Exercise(
        id = "u178_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seandainya, jika",
        sentenceWithBlank = "假如 (________)",
        targetHanzi = "假如",
        targetPinyin = "jiǎrú",
        correctAnswer = "jiaru",
        keyboardKeys = listOf("j", "i", "a", "r", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "假如"
    ),

    Exercise(
        id = "u178_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga kini, sampai sekarang",
        sentenceWithBlank = "至今 (________)",
        targetHanzi = "至今",
        targetPinyin = "zhìjīn",
        correctAnswer = "zhijin",
        keyboardKeys = listOf("z", "h", "i", "j", "n", "a", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "至今"
    ),

    Exercise(
        id = "u178_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 意见 很 一致。",
        targetPinyin = "Dàjiā yìjiàn hěn yízhì.",
        targetTranslation = "Pendapat semua orang sangat sejalan.",
        correctAnswer = "Pendapat semua orang sangat sejalan.",
        audioToSpeak = "大家意见很一致。",
        options = listOf(
            "Pendapat semua orang sangat sejalan.",
            "Alasan ini terdengar sangat masuk akal.",
            "Hingga kini saya masih mengingatnya.",
            "Seandainya besok hujan, kita di rumah saja."
        )
    ),

    Exercise(
        id = "u178_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 至今 还 记得 他。",
        targetPinyin = "Wǒ zhìjīn hái jìde tā.",
        targetTranslation = "Hingga kini saya masih mengingatnya.",
        correctAnswer = "Hingga kini saya masih mengingatnya.",
        illustrationRes = 0,
        audioToSpeak = "我至今还记得他。",
        options = listOf(
            "Hingga kini saya masih mengingatnya.",
            "Sekolah mendirikan program beasiswa.",
            "Kegunaan ponsel ini sangat banyak.",
            "Silakan atur kata sandi barumu terlebih dahulu."
        )
    ),

    Exercise(
        id = "u178_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pendapat semua orang sangat sejalan.",
        targetHanzi = "大家 意见 很 一致。",
        targetPinyin = "Dàjiā yìjiàn hěn yízhì.",
        wordChips = listOf("很:hěn", "一致。:yízhì.", "意见:yìjiàn", "大家:Dàjiā"),
        correctAnswer = "大家,意见,很,一致。",
        illustrationRes = 0,
        audioToSpeak = "大家意见很一致。"
    ),

    Exercise(
        id = "u178_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hingga kini saya masih mengingatnya.",
        targetHanzi = "我 至今 还 记得 他。",
        targetPinyin = "Wǒ zhìjīn hái jìde tā.",
        wordChips = listOf("他。:tā.", "至今:zhìjīn", "还:hái", "记得:jìde", "我:Wǒ"),
        correctAnswer = "我,至今,还,记得,他。",
        audioToSpeak = "我至今还记得他。"
    )
)

val bab178Stage3Part2Exercises = listOf(
    Exercise(
        id = "u178_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至今",
        targetPinyin = "zhìjīn",
        targetTranslation = "hingga kini, sampai sekarang",
        correctAnswer = "hingga kini, sampai sekarang",
        audioToSpeak = "至今",
        pictureOptions = listOf(
            PictureOption("u178_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u178_s3_p2_opt1_1", "hingga kini, sampai sekarang", "", R.drawable.art_digi_internet, true),
            PictureOption("u178_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u178_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u178_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一致",
        targetPinyin = "yízhì",
        targetTranslation = "seragam",
        correctAnswer = "seragam",
        audioToSpeak = "一致",
        pictureOptions = listOf(
            PictureOption("u178_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s3_p2_opt2_1", "seragam", "", R.drawable.art_digi_camera, true),
            PictureOption("u178_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u178_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假如",
        targetPinyin = "jiǎrú",
        targetTranslation = "seandainya, jika",
        correctAnswer = "seandainya, jika",
        audioToSpeak = "假如",
        pictureOptions = listOf(
            PictureOption("u178_s3_p2_q3_pc1_opt4", "seandainya, jika", "", R.drawable.art_digi_internet, true),
            PictureOption("u178_s3_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u178_s3_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u178_s3_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u178_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s3_p2_m3_1", "假如", "jiǎrú", "seandainya, jika"),
            MatchPairItem("u178_s3_p2_m3_2", "至今", "zhìjīn", "hingga kini, sampai sekarang"),
            MatchPairItem("u178_s3_p2_m3_3", "一致", "yízhì", "seragam")
        )
    ),

    Exercise(
        id = "u178_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga kini, sampai sekarang",
        sentenceWithBlank = "至今 (________)",
        targetHanzi = "至今",
        targetPinyin = "zhìjīn",
        correctAnswer = "zhijin",
        keyboardKeys = listOf("z", "h", "i", "j", "n", "a", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "至今"
    ),

    Exercise(
        id = "u178_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seragam",
        sentenceWithBlank = "一致 (________)",
        targetHanzi = "一致",
        targetPinyin = "yízhì",
        correctAnswer = "yizhi",
        keyboardKeys = listOf("y", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "一致"
    ),

    Exercise(
        id = "u178_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "假如 明天 下雨 我们 就 在家。",
        targetPinyin = "Jiǎrú míngtiān xiàyǔ wǒmen jiù zàijiā.",
        targetTranslation = "Seandainya besok hujan, kita di rumah saja.",
        correctAnswer = "Seandainya besok hujan, kita di rumah saja.",
        audioToSpeak = "假如明天下雨我们就在家。",
        options = listOf(
            "Seandainya besok hujan, kita di rumah saja.",
            "Pendapat semua orang sangat sejalan.",
            "Hingga kini saya masih mengingatnya.",
            "Pandangan kita terhadap hal ini sepenuhnya sama."
        )
    ),

    Exercise(
        id = "u178_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 对这 事 看法 完全 一致。",
        targetPinyin = "Wǒmen duìzhè shì kànfǎ wánquán yízhì.",
        targetTranslation = "Pandangan kita terhadap hal ini sepenuhnya sama.",
        correctAnswer = "Pandangan kita terhadap hal ini sepenuhnya sama.",
        illustrationRes = 0,
        audioToSpeak = "我们对这事看法完全一致。",
        options = listOf(
            "Pandangan kita terhadap hal ini sepenuhnya sama.",
            "Kegunaan ponsel ini sangat banyak.",
            "Silakan atur kata sandi barumu terlebih dahulu.",
            "Di dalam taman dipasang banyak kursi."
        )
    ),

    Exercise(
        id = "u178_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seandainya besok hujan, kita di rumah saja.",
        targetHanzi = "假如 明天 下雨 我们 就 在家。",
        targetPinyin = "Jiǎrú míngtiān xiàyǔ wǒmen jiù zàijiā.",
        wordChips = listOf("在家。:zàijiā.", "明天:míngtiān", "就:jiù", "我们:wǒmen", "假如:Jiǎrú", "下雨:xiàyǔ"),
        correctAnswer = "假如,明天,下雨,我们,就,在家。",
        illustrationRes = 0,
        audioToSpeak = "假如明天下雨我们就在家。"
    ),

    Exercise(
        id = "u178_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pandangan kita terhadap hal ini sepenuhnya sama.",
        targetHanzi = "我们 对这 事 看法 完全 一致。",
        targetPinyin = "Wǒmen duìzhè shì kànfǎ wánquán yízhì.",
        wordChips = listOf("对这:duìzhè", "我们:Wǒmen", "完全:wánquán", "事:shì", "看法:kànfǎ", "一致。:yízhì."),
        correctAnswer = "我们,对这,事,看法,完全,一致。",
        audioToSpeak = "我们对这事看法完全一致。"
    )
)
