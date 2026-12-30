package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab137Stage2Part1Exercises = listOf(
    Exercise(
        id = "u137_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面下暴雨了。",
        targetPinyin = "Wàimiàn xià bàoyǔ le.",
        targetTranslation = "Di luar turun hujan badai.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("暴雨:bàoyǔ", "了。:le.", "外面:Wàimiàn", "下:xià"),
        correctAnswer = "外面,下,暴雨,了。",
        audioToSpeak = "外面下暴雨了。"
    ),
    Exercise(
        id = "u137_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天有大雾。",
        targetPinyin = "Jīntiān yǒu dà wù.",
        targetTranslation = "Hari ini ada kabut tebal.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大:dà", "有:yǒu", "雾。:wù.", "今天:Jīntiān"),
        correctAnswer = "今天,有,大,雾。",
        audioToSpeak = "今天有大雾。"
    ),
    Exercise(
        id = "u137_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面下暴雨了。",
        targetPinyin = "Wàimiàn xià bàoyǔ le.",
        targetTranslation = "Di luar turun hujan badai.",
        sentenceWithBlank = "____ 下 暴雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "了。:le.", "暴雨:bàoyǔ", "下:xià"),
        correctAnswer = "外面,了。",
        audioToSpeak = "外面下暴雨了。"
    ),
    Exercise(
        id = "u137_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天有大雾。",
        targetPinyin = "Jīntiān yǒu dà wù.",
        targetTranslation = "Hari ini ada kabut tebal.",
        sentenceWithBlank = "____ 有 大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "雾。:wù.", "大:dà", "有:yǒu"),
        correctAnswer = "今天,雾。",
        audioToSpeak = "今天有大雾。"
    ),
    Exercise(
        id = "u137_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暴雨",
        targetPinyin = "bàoyǔ",
        targetTranslation = "hujan badai, hujan deras",
        correctAnswer = "hujan badai, hujan deras",
        audioToSpeak = "暴雨",
        pictureOptions = listOf(
            PictureOption("u137_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u137_s2_p1_opt1_1", "hujan badai, hujan deras", "", R.drawable.art_weather_rain, true),
            PictureOption("u137_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u137_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u137_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雨水",
        targetPinyin = "yǔshuǐ",
        targetTranslation = "air hujan",
        correctAnswer = "air hujan",
        audioToSpeak = "雨水",
        pictureOptions = listOf(
            PictureOption("u137_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u137_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u137_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u137_s2_p1_opt2_1", "air hujan", "", R.drawable.art_weather_rain, true)
        )
    ),

    Exercise(
        id = "u137_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雾",
        targetPinyin = "wù",
        targetTranslation = "kabut",
        correctAnswer = "kabut",
        audioToSpeak = "雾",
        pictureOptions = listOf(
            PictureOption("u137_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u137_s2_p1_q3_pc1_opt2", "kabut", "", R.drawable.art_edu_classroom, true),
            PictureOption("u137_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u137_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u137_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s2_p1_m3_1", "暴雨", "bàoyǔ", "hujan badai, hujan deras"),
            MatchPairItem("u137_s2_p1_m3_2", "雨水", "yǔshuǐ", "air hujan"),
            MatchPairItem("u137_s2_p1_m3_3", "雾", "wù", "kabut")
        )
    ),

    Exercise(
        id = "u137_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hujan badai, hujan deras",
        sentenceWithBlank = "暴雨 (________)",
        targetHanzi = "暴雨",
        targetPinyin = "bàoyǔ",
        correctAnswer = "baoyu",
        keyboardKeys = listOf("b", "a", "o", "y", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "暴雨"
    ),

    Exercise(
        id = "u137_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air hujan",
        sentenceWithBlank = "雨水 (________)",
        targetHanzi = "雨水",
        targetPinyin = "yǔshuǐ",
        correctAnswer = "yushui",
        keyboardKeys = listOf("y", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "雨水"
    ),

    Exercise(
        id = "u137_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 下 暴雨 了。",
        targetPinyin = "Wàimiàn xià bàoyǔ le.",
        targetTranslation = "Di luar turun hujan badai.",
        correctAnswer = "Di luar turun hujan badai.",
        audioToSpeak = "外面下暴雨了。",
        options = listOf(
            "Di luar turun hujan badai.",
            "Air hujan jatuh di atas pohon hijau.",
            "Berkendara saat berkabut tebal harus hati-hati.",
            "Cuaca hari ini menghangat."
        )
    ),

    Exercise(
        id = "u137_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 有 大 雾。",
        targetPinyin = "Jīntiān yǒu dà wù.",
        targetTranslation = "Hari ini ada kabut tebal.",
        correctAnswer = "Hari ini ada kabut tebal.",
        illustrationRes = 0,
        audioToSpeak = "今天有大雾。",
        options = listOf(
            "Hari ini ada kabut tebal.",
            "Saya suka makan es krim.",
            "Cuaca sudah dingin, jangan sampai masuk angin.",
            "Setelah suhu naik di musim panas, enak makan es krim."
        )
    ),

    Exercise(
        id = "u137_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar turun hujan badai.",
        targetHanzi = "外面 下 暴雨 了。",
        targetPinyin = "Wàimiàn xià bàoyǔ le.",
        wordChips = listOf("暴雨:bàoyǔ", "了。:le.", "外面:Wàimiàn", "下:xià"),
        correctAnswer = "外面,下,暴雨,了。",
        illustrationRes = 0,
        audioToSpeak = "外面下暴雨了。"
    ),

    Exercise(
        id = "u137_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini ada kabut tebal.",
        targetHanzi = "今天 有 大 雾。",
        targetPinyin = "Jīntiān yǒu dà wù.",
        wordChips = listOf("大:dà", "有:yǒu", "雾。:wù.", "今天:Jīntiān"),
        correctAnswer = "今天,有,大,雾。",
        audioToSpeak = "今天有大雾。"
    )
)

val bab137Stage2Part2Exercises = listOf(
    Exercise(
        id = "u137_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雨水",
        targetPinyin = "yǔshuǐ",
        targetTranslation = "air hujan",
        correctAnswer = "air hujan",
        audioToSpeak = "雨水",
        pictureOptions = listOf(
            PictureOption("u137_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u137_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u137_s2_p2_opt1_1", "air hujan", "", R.drawable.art_weather_rain, true),
            PictureOption("u137_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u137_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雾",
        targetPinyin = "wù",
        targetTranslation = "kabut",
        correctAnswer = "kabut",
        audioToSpeak = "雾",
        pictureOptions = listOf(
            PictureOption("u137_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u137_s2_p2_opt2_1", "kabut", "", R.drawable.art_edu_classroom, true),
            PictureOption("u137_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u137_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u137_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暴雨",
        targetPinyin = "bàoyǔ",
        targetTranslation = "hujan badai, hujan deras",
        correctAnswer = "hujan badai, hujan deras",
        audioToSpeak = "暴雨",
        pictureOptions = listOf(
            PictureOption("u137_s2_p2_q3_pc1_opt3", "hujan badai, hujan deras", "", R.drawable.art_weather_rain, true),
            PictureOption("u137_s2_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u137_s2_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u137_s2_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u137_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s2_p2_m3_1", "暴雨", "bàoyǔ", "hujan badai, hujan deras"),
            MatchPairItem("u137_s2_p2_m3_2", "雨水", "yǔshuǐ", "air hujan"),
            MatchPairItem("u137_s2_p2_m3_3", "雾", "wù", "kabut")
        )
    ),

    Exercise(
        id = "u137_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air hujan",
        sentenceWithBlank = "雨水 (________)",
        targetHanzi = "雨水",
        targetPinyin = "yǔshuǐ",
        correctAnswer = "yushui",
        keyboardKeys = listOf("y", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "雨水"
    ),

    Exercise(
        id = "u137_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabut",
        sentenceWithBlank = "雾 (________)",
        targetHanzi = "雾",
        targetPinyin = "wù",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "雾"
    ),

    Exercise(
        id = "u137_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨水 落 在 绿 树 上。",
        targetPinyin = "Yǔshuǐ luò zài lǜ shù shàng.",
        targetTranslation = "Air hujan jatuh di atas pohon hijau.",
        correctAnswer = "Air hujan jatuh di atas pohon hijau.",
        audioToSpeak = "雨水落在绿树上。",
        options = listOf(
            "Air hujan jatuh di atas pohon hijau.",
            "Berkendara saat berkabut tebal harus hati-hati.",
            "Cuaca hari ini menghangat.",
            "Saya suka makan es krim."
        )
    ),

    Exercise(
        id = "u137_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大 雾 天 开车 要 小心。",
        targetPinyin = "Dà wù tiān kāichē yào xiǎoxīn.",
        targetTranslation = "Berkendara saat berkabut tebal harus hati-hati.",
        correctAnswer = "Berkendara saat berkabut tebal harus hati-hati.",
        illustrationRes = 0,
        audioToSpeak = "大雾天开车要小心。",
        options = listOf(
            "Berkendara saat berkabut tebal harus hati-hati.",
            "Cuaca sudah dingin, jangan sampai masuk angin.",
            "Setelah suhu naik di musim panas, enak makan es krim.",
            "Sekeliling sangat tenang."
        )
    ),

    Exercise(
        id = "u137_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air hujan jatuh di atas pohon hijau.",
        targetHanzi = "雨水 落 在 绿 树 上。",
        targetPinyin = "Yǔshuǐ luò zài lǜ shù shàng.",
        wordChips = listOf("树:shù", "上。:shàng.", "绿:lǜ", "雨水:Yǔshuǐ", "落:luò", "在:zài"),
        correctAnswer = "雨水,落,在,绿,树,上。",
        illustrationRes = 0,
        audioToSpeak = "雨水落在绿树上。"
    ),

    Exercise(
        id = "u137_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berkendara saat berkabut tebal harus hati-hati.",
        targetHanzi = "大 雾 天 开车 要 小心。",
        targetPinyin = "Dà wù tiān kāichē yào xiǎoxīn.",
        wordChips = listOf("要:yào", "天:tiān", "开车:kāichē", "小心。:xiǎoxīn.", "大:Dà", "雾:wù"),
        correctAnswer = "大,雾,天,开车,要,小心。",
        audioToSpeak = "大雾天开车要小心。"
    )
)
