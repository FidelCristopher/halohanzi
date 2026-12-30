package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage6Part1Exercises = listOf(
    Exercise(
        id = "u90_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家餐厅很有名。",
        targetPinyin = "Zhè jiā cāntīng hěn yǒumíng.",
        targetTranslation = "Restoran ini sangat terkenal.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "餐厅:cāntīng", "这:Zhè", "有名。:yǒumíng.", "家:jiā"),
        correctAnswer = "这,家,餐厅,很,有名。",
        audioToSpeak = "这家餐厅很有名。"
    ),
    Exercise(
        id = "u90_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "房间里灯很亮。",
        targetPinyin = "Fángjiān lǐ dēng hěn liàng.",
        targetTranslation = "Lampu di dalam kamar sangat terang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "房间:Fángjiān", "灯:dēng", "亮。:liàng.", "很:hěn"),
        correctAnswer = "房间,里,灯,很,亮。",
        audioToSpeak = "房间里灯很亮。"
    ),
    Exercise(
        id = "u90_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家餐厅很有名。",
        targetPinyin = "Zhè jiā cāntīng hěn yǒumíng.",
        targetTranslation = "Restoran ini sangat terkenal.",
        sentenceWithBlank = "____ 家 餐厅 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "有名。:yǒumíng.", "很:hěn", "餐厅:cāntīng"),
        correctAnswer = "这,有名。",
        audioToSpeak = "这家餐厅很有名。"
    ),
    Exercise(
        id = "u90_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "房间里灯很亮。",
        targetPinyin = "Fángjiān lǐ dēng hěn liàng.",
        targetTranslation = "Lampu di dalam kamar sangat terang.",
        sentenceWithBlank = "____ 里 灯 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("房间:Fángjiān", "亮。:liàng.", "里:lǐ", "灯:dēng"),
        correctAnswer = "房间,亮。",
        audioToSpeak = "房间里灯很亮。"
    ),
    Exercise(
        id = "u90_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日常",
        targetPinyin = "rìcháng",
        targetTranslation = "Sehari-hari",
        correctAnswer = "Sehari-hari",
        audioToSpeak = "日常",
        pictureOptions = listOf(
            PictureOption("u90_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u90_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u90_s6_p1_opt1_1", "Sehari-hari", "", R.drawable.art_cal_today, true),
            PictureOption("u90_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u90_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "餐厅",
        targetPinyin = "cāntīng",
        targetTranslation = "Restoran / ruang makan",
        correctAnswer = "Restoran / ruang makan",
        audioToSpeak = "餐厅",
        pictureOptions = listOf(
            PictureOption("u90_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u90_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u90_s6_p1_opt2_1", "Restoran / ruang makan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u90_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u90_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亮",
        targetPinyin = "liàng",
        targetTranslation = "Cerah / terang",
        correctAnswer = "Cerah / terang",
        audioToSpeak = "亮",
        pictureOptions = listOf(
            PictureOption("u90_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u90_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u90_s6_p1_q3_pc1_opt3", "Cerah / terang", "", R.drawable.art_sun_morning, true),
            PictureOption("u90_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u90_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s6_p1_m3_1", "日常", "rìcháng", "Sehari-hari"),
            MatchPairItem("u90_s6_p1_m3_2", "餐厅", "cāntīng", "Restoran / ruang makan"),
            MatchPairItem("u90_s6_p1_m3_3", "亮", "liàng", "Cerah / terang")
        )
    ),

    Exercise(
        id = "u90_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sehari-hari",
        sentenceWithBlank = "日常 (________)",
        targetHanzi = "日常",
        targetPinyin = "rìcháng",
        correctAnswer = "richang",
        keyboardKeys = listOf("r", "i", "c", "h", "a", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "日常"
    ),

    Exercise(
        id = "u90_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Restoran / ruang makan",
        sentenceWithBlank = "餐厅 (________)",
        targetHanzi = "餐厅",
        targetPinyin = "cāntīng",
        correctAnswer = "canting",
        keyboardKeys = listOf("c", "a", "n", "t", "i", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "餐厅"
    ),

    Exercise(
        id = "u90_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 餐厅 很 有名。",
        targetPinyin = "Zhè jiā cāntīng hěn yǒumíng.",
        targetTranslation = "Restoran ini sangat terkenal.",
        correctAnswer = "Restoran ini sangat terkenal.",
        audioToSpeak = "这家餐厅很有名。",
        options = listOf(
            "Restoran ini sangat terkenal.",
            "Saya akhir pekan pergi potong rambut.",
            "Saya suka model baju ini.",
            "Adik setelah potong rambut terlihat sangat tampan."
        )
    ),

    Exercise(
        id = "u90_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "房间 里 灯 很 亮。",
        targetPinyin = "Fángjiān lǐ dēng hěn liàng.",
        targetTranslation = "Lampu di dalam kamar sangat terang.",
        correctAnswer = "Lampu di dalam kamar sangat terang.",
        illustrationRes = 0,
        audioToSpeak = "房间里灯很亮。",
        options = listOf(
            "Lampu di dalam kamar sangat terang.",
            "Restoran ini sangat terkenal.",
            "Saya sedang berlatih percakapan Mandarin sehari-hari.",
            "Hari sudah terang, waktunya bangun tidur."
        )
    ),

    Exercise(
        id = "u90_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Restoran ini sangat terkenal.",
        targetHanzi = "这 家 餐厅 很 有名。",
        targetPinyin = "Zhè jiā cāntīng hěn yǒumíng.",
        wordChips = listOf("很:hěn", "餐厅:cāntīng", "这:Zhè", "有名。:yǒumíng.", "家:jiā"),
        correctAnswer = "这,家,餐厅,很,有名。",
        illustrationRes = 0,
        audioToSpeak = "这家餐厅很有名。"
    ),

    Exercise(
        id = "u90_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lampu di dalam kamar sangat terang.",
        targetHanzi = "房间 里 灯 很 亮。",
        targetPinyin = "Fángjiān lǐ dēng hěn liàng.",
        wordChips = listOf("里:lǐ", "房间:Fángjiān", "灯:dēng", "亮。:liàng.", "很:hěn"),
        correctAnswer = "房间,里,灯,很,亮。",
        audioToSpeak = "房间里灯很亮。"
    )
)

val bab90Stage6Part2Exercises = listOf(
    Exercise(
        id = "u90_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "餐厅",
        targetPinyin = "cāntīng",
        targetTranslation = "Restoran / ruang makan",
        correctAnswer = "Restoran / ruang makan",
        audioToSpeak = "餐厅",
        pictureOptions = listOf(
            PictureOption("u90_s6_p2_opt1_1", "Restoran / ruang makan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u90_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u90_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u90_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u90_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亮",
        targetPinyin = "liàng",
        targetTranslation = "Cerah / terang",
        correctAnswer = "Cerah / terang",
        audioToSpeak = "亮",
        pictureOptions = listOf(
            PictureOption("u90_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u90_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u90_s6_p2_opt2_1", "Cerah / terang", "", R.drawable.art_sun_morning, true),
            PictureOption("u90_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u90_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日常",
        targetPinyin = "rìcháng",
        targetTranslation = "Sehari-hari",
        correctAnswer = "Sehari-hari",
        audioToSpeak = "日常",
        pictureOptions = listOf(
            PictureOption("u90_s6_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u90_s6_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u90_s6_p2_q3_pc1_opt3", "Sehari-hari", "", R.drawable.art_cal_today, true),
            PictureOption("u90_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u90_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s6_p2_m3_1", "日常", "rìcháng", "Sehari-hari"),
            MatchPairItem("u90_s6_p2_m3_2", "餐厅", "cāntīng", "Restoran / ruang makan"),
            MatchPairItem("u90_s6_p2_m3_3", "亮", "liàng", "Cerah / terang")
        )
    ),

    Exercise(
        id = "u90_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Restoran / ruang makan",
        sentenceWithBlank = "餐厅 (________)",
        targetHanzi = "餐厅",
        targetPinyin = "cāntīng",
        correctAnswer = "canting",
        keyboardKeys = listOf("c", "a", "n", "t", "i", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "餐厅"
    ),

    Exercise(
        id = "u90_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cerah / terang",
        sentenceWithBlank = "亮 (________)",
        targetHanzi = "亮",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "亮"
    ),

    Exercise(
        id = "u90_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 正在 练习 日常 汉语 对话。",
        targetPinyin = "Wǒ zhèngzài liànxí rìcháng Hànyǔ duìhuà.",
        targetTranslation = "Saya sedang berlatih percakapan Mandarin sehari-hari.",
        correctAnswer = "Saya sedang berlatih percakapan Mandarin sehari-hari.",
        audioToSpeak = "我正在练习日常汉语对话。",
        options = listOf(
            "Saya sedang berlatih percakapan Mandarin sehari-hari.",
            "Saya suka model baju ini.",
            "Adik setelah potong rambut terlihat sangat tampan.",
            "Warna ini sangat cocok untukmu."
        )
    ),

    Exercise(
        id = "u90_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天 亮 了， 该 起床 了。",
        targetPinyin = "Tiān liàng le, gāi qǐchuáng le.",
        targetTranslation = "Hari sudah terang, waktunya bangun tidur.",
        correctAnswer = "Hari sudah terang, waktunya bangun tidur.",
        illustrationRes = 0,
        audioToSpeak = "天亮了，该起床了。",
        options = listOf(
            "Hari sudah terang, waktunya bangun tidur.",
            "Lampu di dalam kamar sangat terang.",
            "Saya sedang berlatih percakapan Mandarin sehari-hari.",
            "Pemandangan di depan mata sungguh indah."
        )
    ),

    Exercise(
        id = "u90_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang berlatih percakapan Mandarin sehari-hari.",
        targetHanzi = "我 正在 练习 日常 汉语 对话。",
        targetPinyin = "Wǒ zhèngzài liànxí rìcháng Hànyǔ duìhuà.",
        wordChips = listOf("汉语:Hànyǔ", "我:Wǒ", "练习:liànxí", "日常:rìcháng", "正在:zhèngzài", "对话。:duìhuà."),
        correctAnswer = "我,正在,练习,日常,汉语,对话。",
        illustrationRes = 0,
        audioToSpeak = "我正在练习日常汉语对话。"
    ),

    Exercise(
        id = "u90_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari sudah terang, waktunya bangun tidur.",
        targetHanzi = "天 亮 了， 该 起床 了。",
        targetPinyin = "Tiān liàng le, gāi qǐchuáng le.",
        wordChips = listOf("亮:liàng", "了。:le.", "起床:qǐchuáng", "天:Tiān", "该:gāi", "了，:le,"),
        correctAnswer = "天,亮,了，,该,起床,了。",
        audioToSpeak = "天亮了，该起床了。"
    )
)
