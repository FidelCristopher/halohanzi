package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab119Stage1Part1Exercises = listOf(
    Exercise(
        id = "u119_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炒",
        targetPinyin = "chǎo",
        targetTranslation = "Menumis",
        correctAnswer = "Menumis",
        audioToSpeak = "炒",
        pictureOptions = listOf(
            PictureOption("u119_s1_p1_opt1_1", "Menumis", "", R.drawable.art_digi_internet, true),
            PictureOption("u119_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u119_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u119_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u119_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "煮",
        targetPinyin = "zhǔ",
        targetTranslation = "Merebus",
        correctAnswer = "Merebus",
        audioToSpeak = "煮",
        pictureOptions = listOf(
            PictureOption("u119_s1_p1_opt2_1", "Merebus", "", R.drawable.art_digi_camera, true),
            PictureOption("u119_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u119_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u119_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u119_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s1_p1_m3_1", "炒", "chǎo", "Menumis"),
            MatchPairItem("u119_s1_p1_m3_2", "煮", "zhǔ", "Merebus"),
            MatchPairItem("u119_s1_p1_m3_3", "炸", "zhá", "Menggoreng")
        )
    ),

    Exercise(
        id = "u119_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menumis",
        sentenceWithBlank = "炒 (________)",
        targetHanzi = "炒",
        targetPinyin = "chǎo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "炒"
    ),

    Exercise(
        id = "u119_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merebus",
        sentenceWithBlank = "煮 (________)",
        targetHanzi = "煮",
        targetPinyin = "zhǔ",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "煮"
    ),

    Exercise(
        id = "u119_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 正在 炒 菜。",
        targetPinyin = "Bàba zhèngzài chǎo cài.",
        targetTranslation = "Ayah sedang menumis sayur.",
        correctAnswer = "Ayah sedang menumis sayur.",
        audioToSpeak = "爸爸正在炒菜。",
        options = listOf(
            "Ayah sedang menumis sayur.",
            "Ibu sedang memasak air panas.",
            "Malam ini kami pergi makan barbekyu.",
            "Makan barbekyu di malam musim panas sungguh meriah."
        )
    ),

    Exercise(
        id = "u119_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 煮了 一 碗 面。",
        targetPinyin = "Māma zhǔle yì wǎn miàn.",
        targetTranslation = "Ibu merebus semangkuk mi.",
        correctAnswer = "Ibu merebus semangkuk mi.",
        illustrationRes = 0,
        audioToSpeak = "妈妈煮了一碗面。",
        options = listOf(
            "Ibu merebus semangkuk mi.",
            "Makan barbekyu di malam musim panas sungguh meriah.",
            "Ikan masakan nenek rasanya sangat harum.",
            "Nasi adalah makanan pokok kami."
        )
    ),

    Exercise(
        id = "u119_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah sedang menumis sayur.",
        targetHanzi = "爸爸 正在 炒 菜。",
        targetPinyin = "Bàba zhèngzài chǎo cài.",
        wordChips = listOf("爸爸:Bàba", "正在:zhèngzài", "炒:chǎo", "菜。:cài."),
        correctAnswer = "爸爸,正在,炒,菜。",
        illustrationRes = 0,
        audioToSpeak = "爸爸正在炒菜。"
    ),

    Exercise(
        id = "u119_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu merebus semangkuk mi.",
        targetHanzi = "妈妈 煮了 一 碗 面。",
        targetPinyin = "Māma zhǔle yì wǎn miàn.",
        wordChips = listOf("妈妈:Māma", "煮了:zhǔle", "一:yì", "碗:wǎn", "面。:miàn."),
        correctAnswer = "妈妈,煮了,一,碗,面。",
        audioToSpeak = "妈妈煮了一碗面。"
    )
)

val bab119Stage1Part2Exercises = listOf(
    Exercise(
        id = "u119_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "煮",
        targetPinyin = "zhǔ",
        targetTranslation = "Merebus",
        correctAnswer = "Merebus",
        audioToSpeak = "煮",
        pictureOptions = listOf(
            PictureOption("u119_s1_p2_opt1_1", "Merebus", "", R.drawable.art_eval_trophy, true),
            PictureOption("u119_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u119_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u119_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u119_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炸",
        targetPinyin = "zhá",
        targetTranslation = "Menggoreng",
        correctAnswer = "Menggoreng",
        audioToSpeak = "炸",
        pictureOptions = listOf(
            PictureOption("u119_s1_p2_opt2_1", "Menggoreng", "", R.drawable.art_etq_bow, true),
            PictureOption("u119_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u119_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u119_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u119_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s1_p2_m3_1", "炒", "chǎo", "Menumis"),
            MatchPairItem("u119_s1_p2_m3_2", "煮", "zhǔ", "Merebus"),
            MatchPairItem("u119_s1_p2_m3_3", "炸", "zhá", "Menggoreng")
        )
    ),

    Exercise(
        id = "u119_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merebus",
        sentenceWithBlank = "煮 (________)",
        targetHanzi = "煮",
        targetPinyin = "zhǔ",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "煮"
    ),

    Exercise(
        id = "u119_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggoreng",
        sentenceWithBlank = "炸 (________)",
        targetHanzi = "炸",
        targetPinyin = "zhá",
        correctAnswer = "zha",
        keyboardKeys = listOf("z", "h", "a", "e", "i", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "炸"
    ),

    Exercise(
        id = "u119_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子们 都 很喜欢 吃 炸 鸡。",
        targetPinyin = "Háizimen dōu hěnxǐhuan chī zhá jī.",
        targetTranslation = "Anak-anak semuanya sangat suka makan ayam goreng.",
        correctAnswer = "Anak-anak semuanya sangat suka makan ayam goreng.",
        audioToSpeak = "孩子们都很喜欢吃炸鸡。",
        options = listOf(
            "Anak-anak semuanya sangat suka makan ayam goreng.",
            "Malam ini kami pergi makan barbekyu.",
            "Makan barbekyu di malam musim panas sungguh meriah.",
            "Ikan masakan nenek rasanya sangat harum."
        )
    ),

    Exercise(
        id = "u119_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 学会了 炒 鸡蛋 和煮 饭。",
        targetPinyin = "Wǒ xuéhuìle chǎo jīdàn hézhǔ fàn.",
        targetTranslation = "Saya sudah belajar menumis telur dan memasak nasi.",
        correctAnswer = "Saya sudah belajar menumis telur dan memasak nasi.",
        illustrationRes = 0,
        audioToSpeak = "我学会了炒鸡蛋和煮饭。",
        options = listOf(
            "Saya sudah belajar menumis telur dan memasak nasi.",
            "Ikan masakan nenek rasanya sangat harum.",
            "Nasi adalah makanan pokok kami.",
            "Kita harus menghemat bahan pangan."
        )
    ),

    Exercise(
        id = "u119_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak semuanya sangat suka makan ayam goreng.",
        targetHanzi = "孩子们 都 很喜欢 吃 炸 鸡。",
        targetPinyin = "Háizimen dōu hěnxǐhuan chī zhá jī.",
        wordChips = listOf("孩子们:Háizimen", "都:dōu", "很喜欢:hěnxǐhuan", "吃:chī", "炸:zhá", "鸡。:jī."),
        correctAnswer = "孩子们,都,很喜欢,吃,炸,鸡。",
        illustrationRes = 0,
        audioToSpeak = "孩子们都很喜欢吃炸鸡。"
    ),

    Exercise(
        id = "u119_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah belajar menumis telur dan memasak nasi.",
        targetHanzi = "我 学会了 炒 鸡蛋 和煮 饭。",
        targetPinyin = "Wǒ xuéhuìle chǎo jīdàn hézhǔ fàn.",
        wordChips = listOf("我:Wǒ", "学会了:xuéhuìle", "炒:chǎo", "鸡蛋:jīdàn", "和煮:hézhǔ", "饭。:fàn."),
        correctAnswer = "我,学会了,炒,鸡蛋,和煮,饭。",
        audioToSpeak = "我学会了炒鸡蛋和煮饭。"
    )
)
