package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage6Part1Exercises = listOf(
    Exercise(
        id = "u158_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们正在安装空调。",
        targetPinyin = "Wǒmen zhèngzài ānzhuāng kōngtiáo.",
        targetTranslation = "Kami sedang memasang AC.",
        dialogueSpeakerText = "水果里水分很多。",
        dialogueSpeakerPinyin = "Shuǐguǒ lǐ shuǐfèn hěn duō.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("安装:ānzhuāng", "空调。:kōngtiáo.", "我们:Wǒmen", "正在:zhèngzài"),
        correctAnswer = "我们,正在,安装,空调。",
        audioToSpeak = "我们正在安装空调。"
    ),
    Exercise(
        id = "u158_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水果里水分很多。",
        targetPinyin = "Shuǐguǒ lǐ shuǐfèn hěn duō.",
        targetTranslation = "Di dalam buah banyak kadar airnya.",
        dialogueSpeakerText = "我们正在安装空调。",
        dialogueSpeakerPinyin = "Wǒmen zhèngzài ānzhuāng kōngtiáo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "多。:duō.", "水果:Shuǐguǒ", "水分:shuǐfèn", "很:hěn"),
        correctAnswer = "水果,里,水分,很,多。",
        audioToSpeak = "水果里水分很多。"
    ),
    Exercise(
        id = "u158_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们正在安装空调。",
        targetPinyin = "Wǒmen zhèngzài ānzhuāng kōngtiáo.",
        targetTranslation = "Kami sedang memasang AC.",
        sentenceWithBlank = "____ 正在 安装 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "空调。:kōngtiáo.", "安装:ānzhuāng", "正在:zhèngzài"),
        correctAnswer = "我们,空调。",
        audioToSpeak = "我们正在安装空调。"
    ),
    Exercise(
        id = "u158_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水果里水分很多。",
        targetPinyin = "Shuǐguǒ lǐ shuǐfèn hěn duō.",
        targetTranslation = "Di dalam buah banyak kadar airnya.",
        sentenceWithBlank = "____ 里 水分 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水果:Shuǐguǒ", "多。:duō.", "里:lǐ", "水分:shuǐfèn"),
        correctAnswer = "水果,多。",
        audioToSpeak = "水果里水分很多。"
    ),
    Exercise(
        id = "u158_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物业",
        targetPinyin = "wùyè",
        targetTranslation = "Manajemen properti",
        correctAnswer = "Manajemen properti",
        audioToSpeak = "物业",
        pictureOptions = listOf(
            PictureOption("u158_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u158_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u158_s6_p1_opt1_1", "Manajemen properti", "", R.drawable.art_edu_school, true),
            PictureOption("u158_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u158_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安装",
        targetPinyin = "ānzhuāng",
        targetTranslation = "Memasang / instalasi",
        correctAnswer = "Memasang / instalasi",
        audioToSpeak = "安装",
        pictureOptions = listOf(
            PictureOption("u158_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u158_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u158_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u158_s6_p1_opt2_1", "Memasang / instalasi", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u158_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水分",
        targetPinyin = "shuǐfèn",
        targetTranslation = "Kadar air / kelembapan",
        correctAnswer = "Kadar air / kelembapan",
        audioToSpeak = "水分",
        pictureOptions = listOf(
            PictureOption("u158_s6_p1_q3_pc1_opt1", "Kadar air / kelembapan", "", R.drawable.art_weather_rain, true),
            PictureOption("u158_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u158_s6_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u158_s6_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u158_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s6_p1_m3_1", "物业", "wùyè", "Manajemen properti"),
            MatchPairItem("u158_s6_p1_m3_2", "安装", "ānzhuāng", "Memasang / instalasi"),
            MatchPairItem("u158_s6_p1_m3_3", "水分", "shuǐfèn", "Kadar air / kelembapan")
        )
    ),

    Exercise(
        id = "u158_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Manajemen properti",
        sentenceWithBlank = "物业 (________)",
        targetHanzi = "物业",
        targetPinyin = "wùyè",
        correctAnswer = "wuye",
        keyboardKeys = listOf("w", "u", "y", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "物业"
    ),

    Exercise(
        id = "u158_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memasang / instalasi",
        sentenceWithBlank = "安装 (________)",
        targetHanzi = "安装",
        targetPinyin = "ānzhuāng",
        correctAnswer = "anzhuang",
        keyboardKeys = listOf("a", "n", "z", "h", "u", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "安装"
    ),

    Exercise(
        id = "u158_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 正在 安装 空调。",
        targetPinyin = "Wǒmen zhèngzài ānzhuāng kōngtiáo.",
        targetTranslation = "Kami sedang memasang AC.",
        correctAnswer = "Kami sedang memasang AC.",
        audioToSpeak = "我们正在安装空调。",
        options = listOf(
            "Kami sedang memasang AC.",
            "Persiapan kami sangat matang.",
            "Dia adalah orang yang sangat berbakat.",
            "Kamu punya waktu yang cukup untuk istirahat."
        )
    ),

    Exercise(
        id = "u158_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "水果 里 水分 很 多。",
        targetPinyin = "Shuǐguǒ lǐ shuǐfèn hěn duō.",
        targetTranslation = "Di dalam buah banyak kadar airnya.",
        correctAnswer = "Di dalam buah banyak kadar airnya.",
        illustrationRes = 0,
        audioToSpeak = "水果里水分很多。",
        options = listOf(
            "Di dalam buah banyak kadar airnya.",
            "Kami sedang memasang AC.",
            "Kalau ada masalah bisa menghubungi manajemen properti kompleks.",
            "Saya sudah memasang aplikasi di ponsel."
        )
    ),

    Exercise(
        id = "u158_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang memasang AC.",
        targetHanzi = "我们 正在 安装 空调。",
        targetPinyin = "Wǒmen zhèngzài ānzhuāng kōngtiáo.",
        wordChips = listOf("安装:ānzhuāng", "空调。:kōngtiáo.", "我们:Wǒmen", "正在:zhèngzài"),
        correctAnswer = "我们,正在,安装,空调。",
        illustrationRes = 0,
        audioToSpeak = "我们正在安装空调。"
    ),

    Exercise(
        id = "u158_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam buah banyak kadar airnya.",
        targetHanzi = "水果 里 水分 很 多。",
        targetPinyin = "Shuǐguǒ lǐ shuǐfèn hěn duō.",
        wordChips = listOf("里:lǐ", "多。:duō.", "水果:Shuǐguǒ", "水分:shuǐfèn", "很:hěn"),
        correctAnswer = "水果,里,水分,很,多。",
        audioToSpeak = "水果里水分很多。"
    )
)

val bab158Stage6Part2Exercises = listOf(
    Exercise(
        id = "u158_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安装",
        targetPinyin = "ānzhuāng",
        targetTranslation = "Memasang / instalasi",
        correctAnswer = "Memasang / instalasi",
        audioToSpeak = "安装",
        pictureOptions = listOf(
            PictureOption("u158_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u158_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u158_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u158_s6_p2_opt1_1", "Memasang / instalasi", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u158_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水分",
        targetPinyin = "shuǐfèn",
        targetTranslation = "Kadar air / kelembapan",
        correctAnswer = "Kadar air / kelembapan",
        audioToSpeak = "水分",
        pictureOptions = listOf(
            PictureOption("u158_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u158_s6_p2_opt2_1", "Kadar air / kelembapan", "", R.drawable.art_weather_rain, true),
            PictureOption("u158_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u158_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u158_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物业",
        targetPinyin = "wùyè",
        targetTranslation = "Manajemen properti",
        correctAnswer = "Manajemen properti",
        audioToSpeak = "物业",
        pictureOptions = listOf(
            PictureOption("u158_s6_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u158_s6_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u158_s6_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u158_s6_p2_q3_pc1_opt1", "Manajemen properti", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u158_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s6_p2_m3_1", "物业", "wùyè", "Manajemen properti"),
            MatchPairItem("u158_s6_p2_m3_2", "安装", "ānzhuāng", "Memasang / instalasi"),
            MatchPairItem("u158_s6_p2_m3_3", "水分", "shuǐfèn", "Kadar air / kelembapan")
        )
    ),

    Exercise(
        id = "u158_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memasang / instalasi",
        sentenceWithBlank = "安装 (________)",
        targetHanzi = "安装",
        targetPinyin = "ānzhuāng",
        correctAnswer = "anzhuang",
        keyboardKeys = listOf("a", "n", "z", "h", "u", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "安装"
    ),

    Exercise(
        id = "u158_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kadar air / kelembapan",
        sentenceWithBlank = "水分 (________)",
        targetHanzi = "水分",
        targetPinyin = "shuǐfèn",
        correctAnswer = "shuifen",
        keyboardKeys = listOf("s", "h", "u", "i", "f", "e", "n", "a", "o", "g", "t", "l"),
        audioToSpeak = "水分"
    ),

    Exercise(
        id = "u158_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 问题 可以 找 小区 物业。",
        targetPinyin = "Yǒu wèntí kěyǐ zhǎo xiǎoqū wùyè.",
        targetTranslation = "Kalau ada masalah bisa menghubungi manajemen properti kompleks.",
        correctAnswer = "Kalau ada masalah bisa menghubungi manajemen properti kompleks.",
        audioToSpeak = "有问题可以找小区物业。",
        options = listOf(
            "Kalau ada masalah bisa menghubungi manajemen properti kompleks.",
            "Dia adalah orang yang sangat berbakat.",
            "Kamu punya waktu yang cukup untuk istirahat.",
            "Saya suka berbagi kebahagiaan."
        )
    ),

    Exercise(
        id = "u158_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 手机 上 安装了 软件。",
        targetPinyin = "Wǒ zài shǒujī shàng ānzhuāngle ruǎnjiàn.",
        targetTranslation = "Saya sudah memasang aplikasi di ponsel.",
        correctAnswer = "Saya sudah memasang aplikasi di ponsel.",
        illustrationRes = 0,
        audioToSpeak = "我在手机上安装了软件。",
        options = listOf(
            "Saya sudah memasang aplikasi di ponsel.",
            "Di dalam buah banyak kadar airnya.",
            "Kalau ada masalah bisa menghubungi manajemen properti kompleks.",
            "Mereka putus kemarin."
        )
    ),

    Exercise(
        id = "u158_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau ada masalah bisa menghubungi manajemen properti kompleks.",
        targetHanzi = "有 问题 可以 找 小区 物业。",
        targetPinyin = "Yǒu wèntí kěyǐ zhǎo xiǎoqū wùyè.",
        wordChips = listOf("小区:xiǎoqū", "可以:kěyǐ", "有:Yǒu", "物业。:wùyè.", "问题:wèntí", "找:zhǎo"),
        correctAnswer = "有,问题,可以,找,小区,物业。",
        illustrationRes = 0,
        audioToSpeak = "有问题可以找小区物业。"
    ),

    Exercise(
        id = "u158_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah memasang aplikasi di ponsel.",
        targetHanzi = "我 在 手机 上 安装了 软件。",
        targetPinyin = "Wǒ zài shǒujī shàng ānzhuāngle ruǎnjiàn.",
        wordChips = listOf("手机:shǒujī", "软件。:ruǎnjiàn.", "在:zài", "上:shàng", "我:Wǒ", "安装了:ānzhuāngle"),
        correctAnswer = "我,在,手机,上,安装了,软件。",
        audioToSpeak = "我在手机上安装了软件。"
    )
)
