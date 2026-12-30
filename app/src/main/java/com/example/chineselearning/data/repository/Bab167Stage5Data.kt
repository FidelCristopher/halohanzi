package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage5Part1Exercises = listOf(
    Exercise(
        id = "u167_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条路线很近。",
        targetPinyin = "Zhètiáo lùxiàn hěn jìn.",
        targetTranslation = "Rute ini sangat dekat.",
        dialogueSpeakerText = "明天的行程很满。",
        dialogueSpeakerPinyin = "Míngtiān de xíngchéng hěnmǎn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "这条:Zhètiáo", "路线:lùxiàn", "近。:jìn."),
        correctAnswer = "这条,路线,很,近。",
        audioToSpeak = "这条路线很近。"
    ),
    Exercise(
        id = "u167_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天的行程很满。",
        targetPinyin = "Míngtiān de xíngchéng hěnmǎn.",
        targetTranslation = "Jadwal perjalanan besok sangat padat.",
        dialogueSpeakerText = "这条路线很近。",
        dialogueSpeakerPinyin = "Zhètiáo lùxiàn hěn jìn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("行程:xíngchéng", "很满。:hěnmǎn.", "的:de", "明天:Míngtiān"),
        correctAnswer = "明天,的,行程,很满。",
        audioToSpeak = "明天的行程很满。"
    ),
    Exercise(
        id = "u167_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条路线很近。",
        targetPinyin = "Zhètiáo lùxiàn hěn jìn.",
        targetTranslation = "Rute ini sangat dekat.",
        sentenceWithBlank = "____ 路线 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "近。:jìn.", "很:hěn", "路线:lùxiàn"),
        correctAnswer = "这条,近。",
        audioToSpeak = "这条路线很近。"
    ),
    Exercise(
        id = "u167_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天的行程很满。",
        targetPinyin = "Míngtiān de xíngchéng hěnmǎn.",
        targetTranslation = "Jadwal perjalanan besok sangat padat.",
        sentenceWithBlank = "____ 的 行程 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "很满。:hěnmǎn.", "行程:xíngchéng", "的:de"),
        correctAnswer = "明天,很满。",
        audioToSpeak = "明天的行程很满。"
    ),
    Exercise(
        id = "u167_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路线",
        targetPinyin = "lùxiàn",
        targetTranslation = "Rute / jalur",
        correctAnswer = "Rute / jalur",
        audioToSpeak = "路线",
        pictureOptions = listOf(
            PictureOption("u167_s5_p1_opt1_1", "Rute / jalur", "", R.drawable.art_tour_travel, true),
            PictureOption("u167_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u167_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u167_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u167_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线路",
        targetPinyin = "xiànlù",
        targetTranslation = "Jalur / lintasan",
        correctAnswer = "Jalur / lintasan",
        audioToSpeak = "线路",
        pictureOptions = listOf(
            PictureOption("u167_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u167_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u167_s5_p1_opt2_1", "Jalur / lintasan", "", R.drawable.art_tour_travel, true),
            PictureOption("u167_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u167_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行程",
        targetPinyin = "xíngchéng",
        targetTranslation = "Jadwal perjalanan",
        correctAnswer = "Jadwal perjalanan",
        audioToSpeak = "行程",
        pictureOptions = listOf(
            PictureOption("u167_s5_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u167_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u167_s5_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u167_s5_p1_q3_pc1_opt4", "Jadwal perjalanan", "", R.drawable.art_calendar_clock, true)
        )
    ),
    Exercise(
        id = "u167_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s5_p1_m3_1", "路线", "lùxiàn", "Rute / jalur"),
            MatchPairItem("u167_s5_p1_m3_2", "线路", "xiànlù", "Jalur / lintasan"),
            MatchPairItem("u167_s5_p1_m3_3", "行程", "xíngchéng", "Jadwal perjalanan")
        )
    ),

    Exercise(
        id = "u167_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rute / jalur",
        sentenceWithBlank = "路线 (________)",
        targetHanzi = "路线",
        targetPinyin = "lùxiàn",
        correctAnswer = "luxian",
        keyboardKeys = listOf("l", "u", "x", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "路线"
    ),

    Exercise(
        id = "u167_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jalur / lintasan",
        sentenceWithBlank = "线路 (________)",
        targetHanzi = "线路",
        targetPinyin = "xiànlù",
        correctAnswer = "xianlu",
        keyboardKeys = listOf("x", "i", "a", "n", "l", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "线路"
    ),

    Exercise(
        id = "u167_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 路线 很 近。",
        targetPinyin = "Zhètiáo lùxiàn hěn jìn.",
        targetTranslation = "Rute ini sangat dekat.",
        correctAnswer = "Rute ini sangat dekat.",
        audioToSpeak = "这条路线很近。",
        options = listOf(
            "Rute ini sangat dekat.",
            "Kereta api ini melaju sangat cepat.",
            "Kakak laki-laki adalah seorang pilot.",
            "Pesawat sudah mulai terbang."
        )
    ),

    Exercise(
        id = "u167_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 的 行程 很满。",
        targetPinyin = "Míngtiān de xíngchéng hěnmǎn.",
        targetTranslation = "Jadwal perjalanan besok sangat padat.",
        correctAnswer = "Jadwal perjalanan besok sangat padat.",
        illustrationRes = 0,
        audioToSpeak = "明天的行程很满。",
        options = listOf(
            "Jadwal perjalanan besok sangat padat.",
            "Mari kita ganti ke jalur kereta bawah tanah lain.",
            "Apakah kamu sudah mengecek rute wisata?",
            "Dia bekerja di biro perjalanan."
        )
    ),

    Exercise(
        id = "u167_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rute ini sangat dekat.",
        targetHanzi = "这条 路线 很 近。",
        targetPinyin = "Zhètiáo lùxiàn hěn jìn.",
        wordChips = listOf("很:hěn", "这条:Zhètiáo", "路线:lùxiàn", "近。:jìn."),
        correctAnswer = "这条,路线,很,近。",
        illustrationRes = 0,
        audioToSpeak = "这条路线很近。"
    ),

    Exercise(
        id = "u167_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jadwal perjalanan besok sangat padat.",
        targetHanzi = "明天 的 行程 很满。",
        targetPinyin = "Míngtiān de xíngchéng hěnmǎn.",
        wordChips = listOf("行程:xíngchéng", "很满。:hěnmǎn.", "的:de", "明天:Míngtiān"),
        correctAnswer = "明天,的,行程,很满。",
        audioToSpeak = "明天的行程很满。"
    )
)

val bab167Stage5Part2Exercises = listOf(
    Exercise(
        id = "u167_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线路",
        targetPinyin = "xiànlù",
        targetTranslation = "Jalur / lintasan",
        correctAnswer = "Jalur / lintasan",
        audioToSpeak = "线路",
        pictureOptions = listOf(
            PictureOption("u167_s5_p2_opt1_1", "Jalur / lintasan", "", R.drawable.art_tour_travel, true),
            PictureOption("u167_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u167_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u167_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u167_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行程",
        targetPinyin = "xíngchéng",
        targetTranslation = "Jadwal perjalanan",
        correctAnswer = "Jadwal perjalanan",
        audioToSpeak = "行程",
        pictureOptions = listOf(
            PictureOption("u167_s5_p2_opt2_1", "Jadwal perjalanan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u167_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u167_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u167_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u167_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路线",
        targetPinyin = "lùxiàn",
        targetTranslation = "Rute / jalur",
        correctAnswer = "Rute / jalur",
        audioToSpeak = "路线",
        pictureOptions = listOf(
            PictureOption("u167_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u167_s5_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u167_s5_p2_q3_pc1_opt1", "Rute / jalur", "", R.drawable.art_tour_travel, true),
            PictureOption("u167_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u167_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s5_p2_m3_1", "路线", "lùxiàn", "Rute / jalur"),
            MatchPairItem("u167_s5_p2_m3_2", "线路", "xiànlù", "Jalur / lintasan"),
            MatchPairItem("u167_s5_p2_m3_3", "行程", "xíngchéng", "Jadwal perjalanan")
        )
    ),

    Exercise(
        id = "u167_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jalur / lintasan",
        sentenceWithBlank = "线路 (________)",
        targetHanzi = "线路",
        targetPinyin = "xiànlù",
        correctAnswer = "xianlu",
        keyboardKeys = listOf("x", "i", "a", "n", "l", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "线路"
    ),

    Exercise(
        id = "u167_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jadwal perjalanan",
        sentenceWithBlank = "行程 (________)",
        targetHanzi = "行程",
        targetPinyin = "xíngchéng",
        correctAnswer = "xingcheng",
        keyboardKeys = listOf("x", "i", "n", "g", "c", "h", "e", "a", "o", "u", "s", "t"),
        audioToSpeak = "行程"
    ),

    Exercise(
        id = "u167_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 换 一条 地铁 线路 吧。",
        targetPinyin = "Wǒmen huàn yìtiáo dìtiě xiànlù ba.",
        targetTranslation = "Mari kita ganti ke jalur kereta bawah tanah lain.",
        correctAnswer = "Mari kita ganti ke jalur kereta bawah tanah lain.",
        audioToSpeak = "我们换一条地铁线路吧。",
        options = listOf(
            "Mari kita ganti ke jalur kereta bawah tanah lain.",
            "Kakak laki-laki adalah seorang pilot.",
            "Pesawat sudah mulai terbang.",
            "Penerbangan kali ini membutuhkan tiga jam."
        )
    ),

    Exercise(
        id = "u167_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 查 好 旅游 路线 了吗？",
        targetPinyin = "Nǐ chá hǎo lǚyóu lùxiàn lema?",
        targetTranslation = "Apakah kamu sudah mengecek rute wisata?",
        correctAnswer = "Apakah kamu sudah mengecek rute wisata?",
        illustrationRes = 0,
        audioToSpeak = "你查好旅游路线了吗？",
        options = listOf(
            "Apakah kamu sudah mengecek rute wisata?",
            "Mari kita ganti ke jalur kereta bawah tanah lain.",
            "Dia bekerja di biro perjalanan.",
            "Apakah guru sedang online sekarang?"
        )
    ),

    Exercise(
        id = "u167_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita ganti ke jalur kereta bawah tanah lain.",
        targetHanzi = "我们 换 一条 地铁 线路 吧。",
        targetPinyin = "Wǒmen huàn yìtiáo dìtiě xiànlù ba.",
        wordChips = listOf("我们:Wǒmen", "线路:xiànlù", "一条:yìtiáo", "换:huàn", "吧。:ba.", "地铁:dìtiě"),
        correctAnswer = "我们,换,一条,地铁,线路,吧。",
        illustrationRes = 0,
        audioToSpeak = "我们换一条地铁线路吧。"
    ),

    Exercise(
        id = "u167_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu sudah mengecek rute wisata?",
        targetHanzi = "你 查 好 旅游 路线 了吗？",
        targetPinyin = "Nǐ chá hǎo lǚyóu lùxiàn lema?",
        wordChips = listOf("好:hǎo", "路线:lùxiàn", "了吗？:lema?", "你:Nǐ", "旅游:lǚyóu", "查:chá"),
        correctAnswer = "你,查,好,旅游,路线,了吗？",
        audioToSpeak = "你查好旅游路线了吗？"
    )
)
