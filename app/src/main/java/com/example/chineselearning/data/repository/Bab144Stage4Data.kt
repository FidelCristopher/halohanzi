package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab144Stage4Part1Exercises = listOf(
    Exercise(
        id = "u144_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "红色气球飞起来了。",
        targetPinyin = "Hóngsè qìqiú fēi qǐlái le.",
        targetTranslation = "Balon merah terbang naik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "起来:qǐlái", "气球:qìqiú", "飞:fēi", "红色:Hóngsè"),
        correctAnswer = "红色,气球,飞,起来,了。",
        audioToSpeak = "红色气球飞起来了。"
    ),
    Exercise(
        id = "u144_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "世界充满新事物。",
        targetPinyin = "Shìjiè chōngmǎn xīn shìwù.",
        targetTranslation = "Dunia penuh dengan hal-hal baru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新:xīn", "充满:chōngmǎn", "世界:Shìjiè", "事物。:shìwù."),
        correctAnswer = "世界,充满,新,事物。",
        audioToSpeak = "世界充满新事物。"
    ),
    Exercise(
        id = "u144_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "红色气球飞起来了。",
        targetPinyin = "Hóngsè qìqiú fēi qǐlái le.",
        targetTranslation = "Balon merah terbang naik.",
        sentenceWithBlank = "____ 气球 飞 起来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("红色:Hóngsè", "了。:le.", "起来:qǐlái", "气球:qìqiú"),
        correctAnswer = "红色,了。",
        audioToSpeak = "红色气球飞起来了。"
    ),
    Exercise(
        id = "u144_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "世界充满新事物。",
        targetPinyin = "Shìjiè chōngmǎn xīn shìwù.",
        targetTranslation = "Dunia penuh dengan hal-hal baru.",
        sentenceWithBlank = "____ 充满 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("世界:Shìjiè", "事物。:shìwù.", "新:xīn", "充满:chōngmǎn"),
        correctAnswer = "世界,事物。",
        audioToSpeak = "世界充满新事物。"
    ),
    Exercise(
        id = "u144_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物质",
        targetPinyin = "wùzhì",
        targetTranslation = "materi, zat",
        correctAnswer = "materi, zat",
        audioToSpeak = "物质",
        pictureOptions = listOf(
            PictureOption("u144_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u144_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u144_s4_p1_opt1_1", "materi, zat", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u144_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事物",
        targetPinyin = "shìwù",
        targetTranslation = "benda, hal",
        correctAnswer = "benda, hal",
        audioToSpeak = "事物",
        pictureOptions = listOf(
            PictureOption("u144_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u144_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u144_s4_p1_opt2_1", "benda, hal", "", R.drawable.art_med_healthy, true),
            PictureOption("u144_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u144_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气球",
        targetPinyin = "qìqiú",
        targetTranslation = "balon",
        correctAnswer = "balon",
        audioToSpeak = "气球",
        pictureOptions = listOf(
            PictureOption("u144_s4_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u144_s4_p1_q3_pc1_opt3", "balon", "", R.drawable.art_weather_sunny, true),
            PictureOption("u144_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u144_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s4_p1_m3_1", "物质", "wùzhì", "materi, zat"),
            MatchPairItem("u144_s4_p1_m3_2", "事物", "shìwù", "benda, hal"),
            MatchPairItem("u144_s4_p1_m3_3", "气球", "qìqiú", "balon")
        )
    ),

    Exercise(
        id = "u144_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "materi, zat",
        sentenceWithBlank = "物质 (________)",
        targetHanzi = "物质",
        targetPinyin = "wùzhì",
        correctAnswer = "wuzhi",
        keyboardKeys = listOf("w", "u", "z", "h", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "物质"
    ),

    Exercise(
        id = "u144_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benda, hal",
        sentenceWithBlank = "事物 (________)",
        targetHanzi = "事物",
        targetPinyin = "shìwù",
        correctAnswer = "shiwu",
        keyboardKeys = listOf("s", "h", "i", "w", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "事物"
    ),

    Exercise(
        id = "u144_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "红色 气球 飞 起来 了。",
        targetPinyin = "Hóngsè qìqiú fēi qǐlái le.",
        targetTranslation = "Balon merah terbang naik.",
        correctAnswer = "Balon merah terbang naik.",
        audioToSpeak = "红色气球飞起来了。",
        options = listOf(
            "Balon merah terbang naik.",
            "Ciri khas gajah sangat jelas.",
            "Dalam bertindak harus bisa membedakan mana yang penting.",
            "Berat sekantong buah ini adalah tiga kilogram."
        )
    ),

    Exercise(
        id = "u144_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "世界 充满 新 事物。",
        targetPinyin = "Shìjiè chōngmǎn xīn shìwù.",
        targetTranslation = "Dunia penuh dengan hal-hal baru.",
        correctAnswer = "Dunia penuh dengan hal-hal baru.",
        illustrationRes = 0,
        audioToSpeak = "世界充满新事物。",
        options = listOf(
            "Dunia penuh dengan hal-hal baru.",
            "Kita membutuhkan materi dan juga kebahagiaan.",
            "Di langit ada sebutir bintang.",
            "Platform belajar ini sangat bagus."
        )
    ),

    Exercise(
        id = "u144_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Balon merah terbang naik.",
        targetHanzi = "红色 气球 飞 起来 了。",
        targetPinyin = "Hóngsè qìqiú fēi qǐlái le.",
        wordChips = listOf("了。:le.", "起来:qǐlái", "气球:qìqiú", "飞:fēi", "红色:Hóngsè"),
        correctAnswer = "红色,气球,飞,起来,了。",
        illustrationRes = 0,
        audioToSpeak = "红色气球飞起来了。"
    ),

    Exercise(
        id = "u144_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dunia penuh dengan hal-hal baru.",
        targetHanzi = "世界 充满 新 事物。",
        targetPinyin = "Shìjiè chōngmǎn xīn shìwù.",
        wordChips = listOf("新:xīn", "充满:chōngmǎn", "世界:Shìjiè", "事物。:shìwù."),
        correctAnswer = "世界,充满,新,事物。",
        audioToSpeak = "世界充满新事物。"
    )
)

val bab144Stage4Part2Exercises = listOf(
    Exercise(
        id = "u144_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事物",
        targetPinyin = "shìwù",
        targetTranslation = "benda, hal",
        correctAnswer = "benda, hal",
        audioToSpeak = "事物",
        pictureOptions = listOf(
            PictureOption("u144_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u144_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u144_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u144_s4_p2_opt1_1", "benda, hal", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u144_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气球",
        targetPinyin = "qìqiú",
        targetTranslation = "balon",
        correctAnswer = "balon",
        audioToSpeak = "气球",
        pictureOptions = listOf(
            PictureOption("u144_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u144_s4_p2_opt2_1", "balon", "", R.drawable.art_weather_sunny, true),
            PictureOption("u144_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u144_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物质",
        targetPinyin = "wùzhì",
        targetTranslation = "materi, zat",
        correctAnswer = "materi, zat",
        audioToSpeak = "物质",
        pictureOptions = listOf(
            PictureOption("u144_s4_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u144_s4_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s4_p2_q3_pc1_opt3", "materi, zat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u144_s4_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u144_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s4_p2_m3_1", "物质", "wùzhì", "materi, zat"),
            MatchPairItem("u144_s4_p2_m3_2", "事物", "shìwù", "benda, hal"),
            MatchPairItem("u144_s4_p2_m3_3", "气球", "qìqiú", "balon")
        )
    ),

    Exercise(
        id = "u144_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benda, hal",
        sentenceWithBlank = "事物 (________)",
        targetHanzi = "事物",
        targetPinyin = "shìwù",
        correctAnswer = "shiwu",
        keyboardKeys = listOf("s", "h", "i", "w", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "事物"
    ),

    Exercise(
        id = "u144_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "balon",
        sentenceWithBlank = "气球 (________)",
        targetHanzi = "气球",
        targetPinyin = "qìqiú",
        correctAnswer = "qiqiu",
        keyboardKeys = listOf("q", "i", "u", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "气球"
    ),

    Exercise(
        id = "u144_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 们 喜欢 玩 彩色 气球。",
        targetPinyin = "Háizi men xǐhuan wán cǎisè qìqiú.",
        targetTranslation = "Anak-anak suka bermain balon warna-warni.",
        correctAnswer = "Anak-anak suka bermain balon warna-warni.",
        audioToSpeak = "孩子们喜欢玩彩色气球。",
        options = listOf(
            "Anak-anak suka bermain balon warna-warni.",
            "Dalam bertindak harus bisa membedakan mana yang penting.",
            "Berat sekantong buah ini adalah tiga kilogram.",
            "Balon merah terbang naik."
        )
    ),

    Exercise(
        id = "u144_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 需要 物质 也 需要 快乐。",
        targetPinyin = "Wǒmen xūyào wùzhì yě xūyào kuàilè.",
        targetTranslation = "Kita membutuhkan materi dan juga kebahagiaan.",
        correctAnswer = "Kita membutuhkan materi dan juga kebahagiaan.",
        illustrationRes = 0,
        audioToSpeak = "我们需要物质也需要快乐。",
        options = listOf(
            "Kita membutuhkan materi dan juga kebahagiaan.",
            "Di langit ada sebutir bintang.",
            "Platform belajar ini sangat bagus.",
            "Adik laki-laki memberi saya sebutir permen manis."
        )
    ),

    Exercise(
        id = "u144_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak suka bermain balon warna-warni.",
        targetHanzi = "孩子 们 喜欢 玩 彩色 气球。",
        targetPinyin = "Háizi men xǐhuan wán cǎisè qìqiú.",
        wordChips = listOf("玩:wán", "孩子:Háizi", "们:men", "气球。:qìqiú.", "彩色:cǎisè", "喜欢:xǐhuan"),
        correctAnswer = "孩子,们,喜欢,玩,彩色,气球。",
        illustrationRes = 0,
        audioToSpeak = "孩子们喜欢玩彩色气球。"
    ),

    Exercise(
        id = "u144_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita membutuhkan materi dan juga kebahagiaan.",
        targetHanzi = "我们 需要 物质 也 需要 快乐。",
        targetPinyin = "Wǒmen xūyào wùzhì yě xūyào kuàilè.",
        wordChips = listOf("也:yě", "需要:xūyào", "我们:Wǒmen", "需要:xūyào", "物质:wùzhì", "快乐。:kuàilè."),
        correctAnswer = "我们,需要,物质,也,需要,快乐。",
        audioToSpeak = "我们需要物质也需要快乐。"
    )
)
