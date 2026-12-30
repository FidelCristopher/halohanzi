package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab144Stage5Part1Exercises = listOf(
    Exercise(
        id = "u144_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天上有一颗星。",
        targetPinyin = "Tiānshàng yǒu yīkē xīng.",
        targetTranslation = "Di langit ada sebutir bintang.",
        dialogueSpeakerText = "这个学习平台很好。",
        dialogueSpeakerPinyin = "Zhège xuéxí píngtái hěn hǎo.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "星。:xīng.", "一颗:yīkē", "天上:Tiānshàng"),
        correctAnswer = "天上,有,一颗,星。",
        audioToSpeak = "天上有一颗星。"
    ),
    Exercise(
        id = "u144_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个学习平台很好。",
        targetPinyin = "Zhège xuéxí píngtái hěn hǎo.",
        targetTranslation = "Platform belajar ini sangat bagus.",
        dialogueSpeakerText = "天上有一颗星。",
        dialogueSpeakerPinyin = "Tiānshàng yǒu yīkē xīng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好。:hǎo.", "很:hěn", "学习:xuéxí", "这个:Zhège", "平台:píngtái"),
        correctAnswer = "这个,学习,平台,很,好。",
        audioToSpeak = "这个学习平台很好。"
    ),
    Exercise(
        id = "u144_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天上有一颗星。",
        targetPinyin = "Tiānshàng yǒu yīkē xīng.",
        targetTranslation = "Di langit ada sebutir bintang.",
        sentenceWithBlank = "____ 有 一颗 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天上:Tiānshàng", "星。:xīng.", "有:yǒu", "一颗:yīkē"),
        correctAnswer = "天上,星。",
        audioToSpeak = "天上有一颗星。"
    ),
    Exercise(
        id = "u144_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个学习平台很好。",
        targetPinyin = "Zhège xuéxí píngtái hěn hǎo.",
        targetTranslation = "Platform belajar ini sangat bagus.",
        sentenceWithBlank = "____ 学习 平台 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好。:hǎo.", "很:hěn", "学习:xuéxí"),
        correctAnswer = "这个,好。",
        audioToSpeak = "这个学习平台很好。"
    ),
    Exercise(
        id = "u144_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颗",
        targetPinyin = "kē",
        targetTranslation = "kata bantu bilangan benda k.",
        correctAnswer = "kata bantu bilangan benda k.",
        audioToSpeak = "颗",
        pictureOptions = listOf(
            PictureOption("u144_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u144_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u144_s5_p1_opt1_1", "kata bantu bilangan benda k.", "", R.drawable.art_body_mouth, true),
            PictureOption("u144_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u144_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团",
        targetPinyin = "tuán",
        targetTranslation = "gumpalan; kelompok",
        correctAnswer = "gumpalan; kelompok",
        audioToSpeak = "团",
        pictureOptions = listOf(
            PictureOption("u144_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u144_s5_p1_opt2_1", "gumpalan; kelompok", "", R.drawable.art_two_friends, true),
            PictureOption("u144_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u144_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u144_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平台",
        targetPinyin = "píngtái",
        targetTranslation = "platform, anjungan",
        correctAnswer = "platform, anjungan",
        audioToSpeak = "平台",
        pictureOptions = listOf(
            PictureOption("u144_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u144_s5_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u144_s5_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s5_p1_q3_pc1_opt4", "platform, anjungan", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u144_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s5_p1_m3_1", "颗", "kē", "kata bantu bilangan benda k."),
            MatchPairItem("u144_s5_p1_m3_2", "团", "tuán", "gumpalan; kelompok"),
            MatchPairItem("u144_s5_p1_m3_3", "平台", "píngtái", "platform, anjungan")
        )
    ),

    Exercise(
        id = "u144_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata bantu bilangan benda k.",
        sentenceWithBlank = "颗 (________)",
        targetHanzi = "颗",
        targetPinyin = "kē",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "颗"
    ),

    Exercise(
        id = "u144_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gumpalan; kelompok",
        sentenceWithBlank = "团 (________)",
        targetHanzi = "团",
        targetPinyin = "tuán",
        correctAnswer = "tuan",
        keyboardKeys = listOf("t", "u", "a", "n", "e", "i", "o", "g", "h", "s", "l", "m"),
        audioToSpeak = "团"
    ),

    Exercise(
        id = "u144_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天上 有 一颗 星。",
        targetPinyin = "Tiānshàng yǒu yīkē xīng.",
        targetTranslation = "Di langit ada sebutir bintang.",
        correctAnswer = "Di langit ada sebutir bintang.",
        audioToSpeak = "天上有一颗星。",
        options = listOf(
            "Di langit ada sebutir bintang.",
            "Berat sekantong buah ini adalah tiga kilogram.",
            "Balon merah terbang naik.",
            "Dunia penuh dengan hal-hal baru."
        )
    ),

    Exercise(
        id = "u144_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 学习 平台 很 好。",
        targetPinyin = "Zhège xuéxí píngtái hěn hǎo.",
        targetTranslation = "Platform belajar ini sangat bagus.",
        correctAnswer = "Platform belajar ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这个学习平台很好。",
        options = listOf(
            "Platform belajar ini sangat bagus.",
            "Adik laki-laki memberi saya sebutir permen manis.",
            "Kami ikut dalam sebuah rombongan wisata.",
            "Lantai sangat bersih."
        )
    ),

    Exercise(
        id = "u144_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di langit ada sebutir bintang.",
        targetHanzi = "天上 有 一颗 星。",
        targetPinyin = "Tiānshàng yǒu yīkē xīng.",
        wordChips = listOf("有:yǒu", "星。:xīng.", "一颗:yīkē", "天上:Tiānshàng"),
        correctAnswer = "天上,有,一颗,星。",
        illustrationRes = 0,
        audioToSpeak = "天上有一颗星。"
    ),

    Exercise(
        id = "u144_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Platform belajar ini sangat bagus.",
        targetHanzi = "这个 学习 平台 很 好。",
        targetPinyin = "Zhège xuéxí píngtái hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "很:hěn", "学习:xuéxí", "这个:Zhège", "平台:píngtái"),
        correctAnswer = "这个,学习,平台,很,好。",
        audioToSpeak = "这个学习平台很好。"
    )
)

val bab144Stage5Part2Exercises = listOf(
    Exercise(
        id = "u144_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团",
        targetPinyin = "tuán",
        targetTranslation = "gumpalan; kelompok",
        correctAnswer = "gumpalan; kelompok",
        audioToSpeak = "团",
        pictureOptions = listOf(
            PictureOption("u144_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u144_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u144_s5_p2_opt1_1", "gumpalan; kelompok", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u144_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平台",
        targetPinyin = "píngtái",
        targetTranslation = "platform, anjungan",
        correctAnswer = "platform, anjungan",
        audioToSpeak = "平台",
        pictureOptions = listOf(
            PictureOption("u144_s5_p2_opt2_1", "platform, anjungan", "", R.drawable.art_digi_camera, true),
            PictureOption("u144_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u144_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u144_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颗",
        targetPinyin = "kē",
        targetTranslation = "kata bantu bilangan benda k.",
        correctAnswer = "kata bantu bilangan benda k.",
        audioToSpeak = "颗",
        pictureOptions = listOf(
            PictureOption("u144_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u144_s5_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u144_s5_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u144_s5_p2_q3_pc1_opt3", "kata bantu bilangan benda k.", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u144_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s5_p2_m3_1", "颗", "kē", "kata bantu bilangan benda k."),
            MatchPairItem("u144_s5_p2_m3_2", "团", "tuán", "gumpalan; kelompok"),
            MatchPairItem("u144_s5_p2_m3_3", "平台", "píngtái", "platform, anjungan")
        )
    ),

    Exercise(
        id = "u144_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gumpalan; kelompok",
        sentenceWithBlank = "团 (________)",
        targetHanzi = "团",
        targetPinyin = "tuán",
        correctAnswer = "tuan",
        keyboardKeys = listOf("t", "u", "a", "n", "e", "i", "o", "g", "h", "s", "l", "m"),
        audioToSpeak = "团"
    ),

    Exercise(
        id = "u144_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "platform, anjungan",
        sentenceWithBlank = "平台 (________)",
        targetHanzi = "平台",
        targetPinyin = "píngtái",
        correctAnswer = "pingtai",
        keyboardKeys = listOf("p", "i", "n", "g", "t", "a", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "平台"
    ),

    Exercise(
        id = "u144_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 给 我 一颗 甜 糖果。",
        targetPinyin = "Dìdi gěi wǒ yīkē tián tángguǒ.",
        targetTranslation = "Adik laki-laki memberi saya sebutir permen manis.",
        correctAnswer = "Adik laki-laki memberi saya sebutir permen manis.",
        audioToSpeak = "弟弟给我一颗甜糖果。",
        options = listOf(
            "Adik laki-laki memberi saya sebutir permen manis.",
            "Balon merah terbang naik.",
            "Dunia penuh dengan hal-hal baru.",
            "Anak-anak suka bermain balon warna-warni."
        )
    ),

    Exercise(
        id = "u144_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 参加 了 一个 旅游 团。",
        targetPinyin = "Wǒmen cānjiā le yīgè lǚyóu tuán.",
        targetTranslation = "Kami ikut dalam sebuah rombongan wisata.",
        correctAnswer = "Kami ikut dalam sebuah rombongan wisata.",
        illustrationRes = 0,
        audioToSpeak = "我们参加了一个旅游团。",
        options = listOf(
            "Kami ikut dalam sebuah rombongan wisata.",
            "Adik laki-laki memberi saya sebutir permen manis.",
            "Lantai sangat bersih.",
            "Kereta bawah tanah berjalan di bawah tanah."
        )
    ),

    Exercise(
        id = "u144_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki memberi saya sebutir permen manis.",
        targetHanzi = "弟弟 给 我 一颗 甜 糖果。",
        targetPinyin = "Dìdi gěi wǒ yīkē tián tángguǒ.",
        wordChips = listOf("一颗:yīkē", "弟弟:Dìdi", "糖果。:tángguǒ.", "我:wǒ", "甜:tián", "给:gěi"),
        correctAnswer = "弟弟,给,我,一颗,甜,糖果。",
        illustrationRes = 0,
        audioToSpeak = "弟弟给我一颗甜糖果。"
    ),

    Exercise(
        id = "u144_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami ikut dalam sebuah rombongan wisata.",
        targetHanzi = "我们 参加 了 一个 旅游 团。",
        targetPinyin = "Wǒmen cānjiā le yīgè lǚyóu tuán.",
        wordChips = listOf("我们:Wǒmen", "旅游:lǚyóu", "团。:tuán.", "参加:cānjiā", "一个:yīgè", "了:le"),
        correctAnswer = "我们,参加,了,一个,旅游,团。",
        audioToSpeak = "我们参加了一个旅游团。"
    )
)
