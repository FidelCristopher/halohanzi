package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab140Stage7Part1Exercises = listOf(
    Exercise(
        id = "u140_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥努力挣钱。",
        targetPinyin = "Gēge nǔlì zhèng qián.",
        targetTranslation = "Kakak laki-laki berusaha keras mencari uang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("哥哥:Gēge", "挣:zhèng", "钱。:qián.", "努力:nǔlì"),
        correctAnswer = "哥哥,努力,挣,钱。",
        audioToSpeak = "哥哥努力挣钱。"
    ),
    Exercise(
        id = "u140_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们改天再聊。",
        targetPinyin = "Wǒmen gǎitiān zài liáo.",
        targetTranslation = "Kita mengobrol lagi lain kali.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("聊。:liáo.", "改天:gǎitiān", "再:zài", "我们:Wǒmen"),
        correctAnswer = "我们,改天,再,聊。",
        audioToSpeak = "我们改天再聊。"
    ),
    Exercise(
        id = "u140_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥努力挣钱。",
        targetPinyin = "Gēge nǔlì zhèng qián.",
        targetTranslation = "Kakak laki-laki berusaha keras mencari uang.",
        sentenceWithBlank = "____ 努力 挣 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "钱。:qián.", "挣:zhèng", "努力:nǔlì"),
        correctAnswer = "哥哥,钱。",
        audioToSpeak = "哥哥努力挣钱。"
    ),
    Exercise(
        id = "u140_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们改天再聊。",
        targetPinyin = "Wǒmen gǎitiān zài liáo.",
        targetTranslation = "Kita mengobrol lagi lain kali.",
        sentenceWithBlank = "____ 改天 再 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "聊。:liáo.", "改天:gǎitiān", "再:zài"),
        correctAnswer = "我们,聊。",
        audioToSpeak = "我们改天再聊。"
    ),
    Exercise(
        id = "u140_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挣",
        targetPinyin = "zhèng",
        targetTranslation = "mencari uang, memperoleh",
        correctAnswer = "mencari uang, memperoleh",
        audioToSpeak = "挣",
        pictureOptions = listOf(
            PictureOption("u140_s7_p1_opt1_1", "mencari uang, memperoleh", "", R.drawable.art_yuan_currency, true),
            PictureOption("u140_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u140_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u140_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改天",
        targetPinyin = "gǎitiān",
        targetTranslation = "lain kali, suatu hari nanti",
        correctAnswer = "lain kali, suatu hari nanti",
        audioToSpeak = "改天",
        pictureOptions = listOf(
            PictureOption("u140_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u140_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s7_p1_opt2_1", "lain kali, suatu hari nanti", "", R.drawable.art_weather_sunny, true),
            PictureOption("u140_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u140_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s7_p1_m3_1", "挣", "zhèng", "mencari uang, memperoleh"),
            MatchPairItem("u140_s7_p1_m3_2", "改天", "gǎitiān", "lain kali, suatu hari nanti")
        )
    ),

    Exercise(
        id = "u140_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari uang, memperoleh",
        sentenceWithBlank = "挣 (________)",
        targetHanzi = "挣",
        targetPinyin = "zhèng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "挣"
    ),

    Exercise(
        id = "u140_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lain kali, suatu hari nanti",
        sentenceWithBlank = "改天 (________)",
        targetHanzi = "改天",
        targetPinyin = "gǎitiān",
        correctAnswer = "gaitian",
        keyboardKeys = listOf("g", "a", "i", "t", "n", "e", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "改天"
    ),

    Exercise(
        id = "u140_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 努力 挣 钱。",
        targetPinyin = "Gēge nǔlì zhèng qián.",
        targetTranslation = "Kakak laki-laki berusaha keras mencari uang.",
        correctAnswer = "Kakak laki-laki berusaha keras mencari uang.",
        audioToSpeak = "哥哥努力挣钱。",
        options = listOf(
            "Kakak laki-laki berusaha keras mencari uang.",
            "Saya secara kebetulan bertemu dengannya di jalan.",
            "Dia masih tetap bekerja.",
            "Jangan punya pikiran negatif."
        )
    ),

    Exercise(
        id = "u140_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 改天 再 聊。",
        targetPinyin = "Wǒmen gǎitiān zài liáo.",
        targetTranslation = "Kita mengobrol lagi lain kali.",
        correctAnswer = "Kita mengobrol lagi lain kali.",
        illustrationRes = 0,
        audioToSpeak = "我们改天再聊。",
        options = listOf(
            "Kita mengobrol lagi lain kali.",
            "Dia sering berjalan-jalan sendirian di taman.",
            "Kakak laki-laki berusaha keras mencari uang.",
            "Hari ini terlalu sibuk, lain kali saya traktir kamu."
        )
    ),

    Exercise(
        id = "u140_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki berusaha keras mencari uang.",
        targetHanzi = "哥哥 努力 挣 钱。",
        targetPinyin = "Gēge nǔlì zhèng qián.",
        wordChips = listOf("哥哥:Gēge", "挣:zhèng", "钱。:qián.", "努力:nǔlì"),
        correctAnswer = "哥哥,努力,挣,钱。",
        illustrationRes = 0,
        audioToSpeak = "哥哥努力挣钱。"
    ),

    Exercise(
        id = "u140_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita mengobrol lagi lain kali.",
        targetHanzi = "我们 改天 再 聊。",
        targetPinyin = "Wǒmen gǎitiān zài liáo.",
        wordChips = listOf("聊。:liáo.", "改天:gǎitiān", "再:zài", "我们:Wǒmen"),
        correctAnswer = "我们,改天,再,聊。",
        audioToSpeak = "我们改天再聊。"
    )
)

val bab140Stage7Part2Exercises = listOf(
    Exercise(
        id = "u140_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改天",
        targetPinyin = "gǎitiān",
        targetTranslation = "lain kali, suatu hari nanti",
        correctAnswer = "lain kali, suatu hari nanti",
        audioToSpeak = "改天",
        pictureOptions = listOf(
            PictureOption("u140_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u140_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u140_s7_p2_opt1_1", "lain kali, suatu hari nanti", "", R.drawable.art_weather_sunny, true),
            PictureOption("u140_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u140_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挣",
        targetPinyin = "zhèng",
        targetTranslation = "mencari uang, memperoleh",
        correctAnswer = "mencari uang, memperoleh",
        audioToSpeak = "挣",
        pictureOptions = listOf(
            PictureOption("u140_s7_p2_q2_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u140_s7_p2_q2_pc1_opt3", "mencari uang, memperoleh", "", R.drawable.art_yuan_currency, true),
            PictureOption("u140_s7_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s7_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u140_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s7_p2_m2_1", "挣", "zhèng", "mencari uang, memperoleh"),
            MatchPairItem("u140_s7_p2_m2_2", "改天", "gǎitiān", "lain kali, suatu hari nanti")
        )
    ),

    Exercise(
        id = "u140_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lain kali, suatu hari nanti",
        sentenceWithBlank = "改天 (________)",
        targetHanzi = "改天",
        targetPinyin = "gǎitiān",
        correctAnswer = "gaitian",
        keyboardKeys = listOf("g", "a", "i", "t", "n", "e", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "改天"
    ),

    Exercise(
        id = "u140_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 太 忙 改天 请 你。",
        targetPinyin = "Jīntiān tài máng gǎitiān qǐng nǐ.",
        targetTranslation = "Hari ini terlalu sibuk, lain kali saya traktir kamu.",
        correctAnswer = "Hari ini terlalu sibuk, lain kali saya traktir kamu.",
        audioToSpeak = "今天太忙改天请你。",
        options = listOf(
            "Hari ini terlalu sibuk, lain kali saya traktir kamu.",
            "Dia masih tetap bekerja.",
            "Jangan punya pikiran negatif.",
            "Jelas dia sudah mengetahui hal ini."
        )
    ),

    Exercise(
        id = "u140_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 努力 工作 挣 不少 钱。",
        targetPinyin = "Tā nǔlì gōngzuò zhèng bùshǎo qián.",
        targetTranslation = "Dia bekerja keras menghasilkan cukup banyak uang.",
        correctAnswer = "Dia bekerja keras menghasilkan cukup banyak uang.",
        illustrationRes = 0,
        audioToSpeak = "他努力工作挣不少钱。",
        options = listOf(
            "Dia bekerja keras menghasilkan cukup banyak uang.",
            "Kakak laki-laki berusaha keras mencari uang.",
            "Kita mengobrol lagi lain kali.",
            "Hari ini terlalu sibuk, lain kali saya traktir kamu."
        )
    ),

    Exercise(
        id = "u140_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini terlalu sibuk, lain kali saya traktir kamu.",
        targetHanzi = "今天 太 忙 改天 请 你。",
        targetPinyin = "Jīntiān tài máng gǎitiān qǐng nǐ.",
        wordChips = listOf("请:qǐng", "你。:nǐ.", "今天:Jīntiān", "太:tài", "改天:gǎitiān", "忙:máng"),
        correctAnswer = "今天,太,忙,改天,请,你。",
        illustrationRes = 0,
        audioToSpeak = "今天太忙改天请你。"
    ),

    Exercise(
        id = "u140_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bekerja keras menghasilkan cukup banyak uang.",
        targetHanzi = "他 努力 工作 挣 不少 钱。",
        targetPinyin = "Tā nǔlì gōngzuò zhèng bùshǎo qián.",
        wordChips = listOf("挣:zhèng", "工作:gōngzuò", "努力:nǔlì", "他:Tā", "钱。:qián.", "不少:bùshǎo"),
        correctAnswer = "他,努力,工作,挣,不少,钱。",
        audioToSpeak = "他努力工作挣不少钱。"
    )
)
