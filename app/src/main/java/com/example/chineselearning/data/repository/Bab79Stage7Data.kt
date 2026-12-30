package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab79Stage7Part1Exercises = listOf(
    Exercise(
        id = "u79_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个电影很无聊。",
        targetPinyin = "Zhège diànyǐng hěn wúliáo.",
        targetTranslation = "Film ini sangat membosankan.",
        dialogueSpeakerText = "教室里有很多考生。",
        dialogueSpeakerPinyin = "Jiàoshì lǐ yǒu hěnduō kǎoshēng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电影:diànyǐng", "这个:Zhège", "无聊。:wúliáo.", "很:hěn"),
        correctAnswer = "这个,电影,很,无聊。",
        audioToSpeak = "这个电影很无聊。"
    ),
    Exercise(
        id = "u79_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教室里有很多考生。",
        targetPinyin = "Jiàoshì lǐ yǒu hěnduō kǎoshēng.",
        targetTranslation = "Di dalam ruang kelas ada banyak peserta ujian.",
        dialogueSpeakerText = "这个电影很无聊。",
        dialogueSpeakerPinyin = "Zhège diànyǐng hěn wúliáo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("考生。:kǎoshēng.", "有:yǒu", "教室:Jiàoshì", "很多:hěnduō", "里:lǐ"),
        correctAnswer = "教室,里,有,很多,考生。",
        audioToSpeak = "教室里有很多考生。"
    ),
    Exercise(
        id = "u79_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个电影很无聊。",
        targetPinyin = "Zhège diànyǐng hěn wúliáo.",
        targetTranslation = "Film ini sangat membosankan.",
        sentenceWithBlank = "____ 电影 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "无聊。:wúliáo.", "电影:diànyǐng", "很:hěn"),
        correctAnswer = "这个,无聊。",
        audioToSpeak = "这个电影很无聊。"
    ),
    Exercise(
        id = "u79_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教室里有很多考生。",
        targetPinyin = "Jiàoshì lǐ yǒu hěnduō kǎoshēng.",
        targetTranslation = "Di dalam ruang kelas ada banyak peserta ujian.",
        sentenceWithBlank = "____ 里 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教室:Jiàoshì", "考生。:kǎoshēng.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "教室,考生。",
        audioToSpeak = "教室里有很多考生。"
    ),
    Exercise(
        id = "u79_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考生",
        targetPinyin = "kǎoshēng",
        targetTranslation = "Peserta ujian",
        correctAnswer = "Peserta ujian",
        audioToSpeak = "考生",
        pictureOptions = listOf(
            PictureOption("u79_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u79_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u79_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u79_s7_p1_opt1_1", "Peserta ujian", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u79_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无聊",
        targetPinyin = "wúliáo",
        targetTranslation = "Membosankan",
        correctAnswer = "Membosankan",
        audioToSpeak = "无聊",
        pictureOptions = listOf(
            PictureOption("u79_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u79_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u79_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u79_s7_p1_opt2_1", "Membosankan", "", R.drawable.art_expr_sigh, true)
        )
    ),

    Exercise(
        id = "u79_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s7_p1_m3_1", "考生", "kǎoshēng", "Peserta ujian"),
            MatchPairItem("u79_s7_p1_m3_2", "无聊", "wúliáo", "Membosankan")
        )
    ),

    Exercise(
        id = "u79_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peserta ujian",
        sentenceWithBlank = "考生 (________)",
        targetHanzi = "考生",
        targetPinyin = "kǎoshēng",
        correctAnswer = "kaosheng",
        keyboardKeys = listOf("k", "a", "o", "s", "h", "e", "n", "g", "i", "u", "t", "l"),
        audioToSpeak = "考生"
    ),

    Exercise(
        id = "u79_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membosankan",
        sentenceWithBlank = "无聊 (________)",
        targetHanzi = "无聊",
        targetPinyin = "wúliáo",
        correctAnswer = "wuliao",
        keyboardKeys = listOf("w", "u", "l", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "无聊"
    ),

    Exercise(
        id = "u79_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 电影 很 无聊。",
        targetPinyin = "Zhège diànyǐng hěn wúliáo.",
        targetTranslation = "Film ini sangat membosankan.",
        correctAnswer = "Film ini sangat membosankan.",
        audioToSpeak = "这个电影很无聊。",
        options = listOf(
            "Film ini sangat membosankan.",
            "Tolong kamu jelaskan lagi secara rinci.",
            "Kamu melakukannya dengan sangat hebat!",
            "Bahasa Mandarinnya sangat hebat."
        )
    ),

    Exercise(
        id = "u79_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "教室 里 有 很多 考生。",
        targetPinyin = "Jiàoshì lǐ yǒu hěnduō kǎoshēng.",
        targetTranslation = "Di dalam ruang kelas ada banyak peserta ujian.",
        correctAnswer = "Di dalam ruang kelas ada banyak peserta ujian.",
        illustrationRes = 0,
        audioToSpeak = "教室里有很多考生。",
        options = listOf(
            "Di dalam ruang kelas ada banyak peserta ujian.",
            "Tolong gantung baju di luar untuk dijemur di bawah sinar matahari.",
            "Film ini sangat membosankan.",
            "Semua peserta ujian sudah siap."
        )
    ),

    Exercise(
        id = "u79_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini sangat membosankan.",
        targetHanzi = "这个 电影 很 无聊。",
        targetPinyin = "Zhège diànyǐng hěn wúliáo.",
        wordChips = listOf("电影:diànyǐng", "这个:Zhège", "无聊。:wúliáo.", "很:hěn"),
        correctAnswer = "这个,电影,很,无聊。",
        illustrationRes = 0,
        audioToSpeak = "这个电影很无聊。"
    ),

    Exercise(
        id = "u79_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam ruang kelas ada banyak peserta ujian.",
        targetHanzi = "教室 里 有 很多 考生。",
        targetPinyin = "Jiàoshì lǐ yǒu hěnduō kǎoshēng.",
        wordChips = listOf("考生。:kǎoshēng.", "有:yǒu", "教室:Jiàoshì", "很多:hěnduō", "里:lǐ"),
        correctAnswer = "教室,里,有,很多,考生。",
        audioToSpeak = "教室里有很多考生。"
    )
)

val bab79Stage7Part2Exercises = listOf(
    Exercise(
        id = "u79_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无聊",
        targetPinyin = "wúliáo",
        targetTranslation = "Membosankan",
        correctAnswer = "Membosankan",
        audioToSpeak = "无聊",
        pictureOptions = listOf(
            PictureOption("u79_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s7_p2_opt1_1", "Membosankan", "", R.drawable.art_expr_sigh, true),
            PictureOption("u79_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u79_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u79_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考生",
        targetPinyin = "kǎoshēng",
        targetTranslation = "Peserta ujian",
        correctAnswer = "Peserta ujian",
        audioToSpeak = "考生",
        pictureOptions = listOf(
            PictureOption("u79_s7_p2_q2_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u79_s7_p2_q2_pc1_opt4", "Peserta ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u79_s7_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u79_s7_p2_q2_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u79_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s7_p2_m2_1", "考生", "kǎoshēng", "Peserta ujian"),
            MatchPairItem("u79_s7_p2_m2_2", "无聊", "wúliáo", "Membosankan")
        )
    ),

    Exercise(
        id = "u79_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membosankan",
        sentenceWithBlank = "无聊 (________)",
        targetHanzi = "无聊",
        targetPinyin = "wúliáo",
        correctAnswer = "wuliao",
        keyboardKeys = listOf("w", "u", "l", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "无聊"
    ),

    Exercise(
        id = "u79_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "所有 考生 都 已经 准备 好了。",
        targetPinyin = "Suǒyǒu kǎoshēng dōu yǐjīng zhǔnbèi hǎole.",
        targetTranslation = "Semua peserta ujian sudah siap.",
        correctAnswer = "Semua peserta ujian sudah siap.",
        audioToSpeak = "所有考生都已经准备好了。",
        options = listOf(
            "Semua peserta ujian sudah siap.",
            "Kamu melakukannya dengan sangat hebat!",
            "Bahasa Mandarinnya sangat hebat.",
            "Mendengar berita ini, saya sangat terkejut."
        )
    ),

    Exercise(
        id = "u79_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "一个人 在 家 觉得 很 无聊。",
        targetPinyin = "Yígèrén zài jiā juéde hěn wúliáo.",
        targetTranslation = "Sendirian di rumah terasa sangat membosankan.",
        correctAnswer = "Sendirian di rumah terasa sangat membosankan.",
        illustrationRes = 0,
        audioToSpeak = "一个人在家觉得很无聊。",
        options = listOf(
            "Sendirian di rumah terasa sangat membosankan.",
            "Film ini sangat membosankan.",
            "Di dalam ruang kelas ada banyak peserta ujian.",
            "Semua peserta ujian sudah siap."
        )
    ),

    Exercise(
        id = "u79_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua peserta ujian sudah siap.",
        targetHanzi = "所有 考生 都 已经 准备 好了。",
        targetPinyin = "Suǒyǒu kǎoshēng dōu yǐjīng zhǔnbèi hǎole.",
        wordChips = listOf("所有:Suǒyǒu", "好了。:hǎole.", "已经:yǐjīng", "都:dōu", "考生:kǎoshēng", "准备:zhǔnbèi"),
        correctAnswer = "所有,考生,都,已经,准备,好了。",
        illustrationRes = 0,
        audioToSpeak = "所有考生都已经准备好了。"
    ),

    Exercise(
        id = "u79_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sendirian di rumah terasa sangat membosankan.",
        targetHanzi = "一个人 在 家 觉得 很 无聊。",
        targetPinyin = "Yígèrén zài jiā juéde hěn wúliáo.",
        wordChips = listOf("很:hěn", "无聊。:wúliáo.", "在:zài", "一个人:Yígèrén", "家:jiā", "觉得:juéde"),
        correctAnswer = "一个人,在,家,觉得,很,无聊。",
        audioToSpeak = "一个人在家觉得很无聊。"
    )
)
