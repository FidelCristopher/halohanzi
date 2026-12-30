package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage2Part1Exercises = listOf(
    Exercise(
        id = "u82_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里交通很方便。",
        targetPinyin = "Zhèlǐ jiāotōng hěn fāngbiàn.",
        targetTranslation = "Lalu lintas di sini sangat praktis.",
        dialogueSpeakerText = "早上路上经常堵车。",
        dialogueSpeakerPinyin = "Zǎoshang lùshang jīngcháng dǔchē.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:Zhèlǐ", "交通:jiāotōng", "很:hěn", "方便。:fāngbiàn."),
        correctAnswer = "这里,交通,很,方便。",
        audioToSpeak = "这里交通很方便。"
    ),
    Exercise(
        id = "u82_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上路上经常堵车。",
        targetPinyin = "Zǎoshang lùshang jīngcháng dǔchē.",
        targetTranslation = "Pagi hari di jalan sering macet.",
        dialogueSpeakerText = "这里交通很方便。",
        dialogueSpeakerPinyin = "Zhèlǐ jiāotōng hěn fāngbiàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早上:Zǎoshang", "经常:jīngcháng", "堵车。:dǔchē.", "路上:lùshang"),
        correctAnswer = "早上,路上,经常,堵车。",
        audioToSpeak = "早上路上经常堵车。"
    ),
    Exercise(
        id = "u82_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里交通很方便。",
        targetPinyin = "Zhèlǐ jiāotōng hěn fāngbiàn.",
        targetTranslation = "Lalu lintas di sini sangat praktis.",
        sentenceWithBlank = "____ 交通 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "方便。:fāngbiàn.", "交通:jiāotōng", "很:hěn"),
        correctAnswer = "这里,方便。",
        audioToSpeak = "这里交通很方便。"
    ),
    Exercise(
        id = "u82_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上路上经常堵车。",
        targetPinyin = "Zǎoshang lùshang jīngcháng dǔchē.",
        targetTranslation = "Pagi hari di jalan sering macet.",
        sentenceWithBlank = "____ 路上 经常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "堵车。:dǔchē.", "经常:jīngcháng", "路上:lùshang"),
        correctAnswer = "早上,堵车。",
        audioToSpeak = "早上路上经常堵车。"
    ),
    Exercise(
        id = "u82_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交通",
        targetPinyin = "jiāotōng",
        targetTranslation = "Lalu lintas",
        correctAnswer = "Lalu lintas",
        audioToSpeak = "交通",
        pictureOptions = listOf(
            PictureOption("u82_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u82_s2_p1_opt1_1", "Lalu lintas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u82_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u82_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u82_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街道",
        targetPinyin = "jiēdào",
        targetTranslation = "Jalan kota",
        correctAnswer = "Jalan kota",
        audioToSpeak = "街道",
        pictureOptions = listOf(
            PictureOption("u82_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u82_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u82_s2_p1_opt2_1", "Jalan kota", "", R.drawable.art_trans_train_station, true),
            PictureOption("u82_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u82_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堵车",
        targetPinyin = "dǔchē",
        targetTranslation = "Macet lalu lintas",
        correctAnswer = "Macet lalu lintas",
        audioToSpeak = "堵车",
        pictureOptions = listOf(
            PictureOption("u82_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u82_s2_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u82_s2_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u82_s2_p1_q3_pc1_opt3", "Macet lalu lintas", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u82_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s2_p1_m3_1", "交通", "jiāotōng", "Lalu lintas"),
            MatchPairItem("u82_s2_p1_m3_2", "街道", "jiēdào", "Jalan kota"),
            MatchPairItem("u82_s2_p1_m3_3", "堵车", "dǔchē", "Macet lalu lintas")
        )
    ),

    Exercise(
        id = "u82_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lalu lintas",
        sentenceWithBlank = "交通 (________)",
        targetHanzi = "交通",
        targetPinyin = "jiāotōng",
        correctAnswer = "jiaotong",
        keyboardKeys = listOf("j", "i", "a", "o", "t", "n", "g", "e", "u", "h", "s", "l"),
        audioToSpeak = "交通"
    ),

    Exercise(
        id = "u82_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jalan kota",
        sentenceWithBlank = "街道 (________)",
        targetHanzi = "街道",
        targetPinyin = "jiēdào",
        correctAnswer = "jiedao",
        keyboardKeys = listOf("j", "i", "e", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "街道"
    ),

    Exercise(
        id = "u82_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 交通 很 方便。",
        targetPinyin = "Zhèlǐ jiāotōng hěn fāngbiàn.",
        targetTranslation = "Lalu lintas di sini sangat praktis.",
        correctAnswer = "Lalu lintas di sini sangat praktis.",
        audioToSpeak = "这里交通很方便。",
        options = listOf(
            "Lalu lintas di sini sangat praktis.",
            "Jalan kota ini sangat bersih dan indah.",
            "Karena macet, hari ini saya terlambat.",
            "Kakak naik motor listrik ke kantor."
        )
    ),

    Exercise(
        id = "u82_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早上 路上 经常 堵车。",
        targetPinyin = "Zǎoshang lùshang jīngcháng dǔchē.",
        targetTranslation = "Pagi hari di jalan sering macet.",
        correctAnswer = "Pagi hari di jalan sering macet.",
        illustrationRes = 0,
        audioToSpeak = "早上路上经常堵车。",
        options = listOf(
            "Pagi hari di jalan sering macet.",
            "Saya naik kereta cepat ke Nanjing.",
            "Jalan ini langsung tembus ke stasiun kereta.",
            "Sekarang makin banyak orang membeli kendaraan listrik."
        )
    ),

    Exercise(
        id = "u82_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lalu lintas di sini sangat praktis.",
        targetHanzi = "这里 交通 很 方便。",
        targetPinyin = "Zhèlǐ jiāotōng hěn fāngbiàn.",
        wordChips = listOf("这里:Zhèlǐ", "交通:jiāotōng", "很:hěn", "方便。:fāngbiàn."),
        correctAnswer = "这里,交通,很,方便。",
        illustrationRes = 0,
        audioToSpeak = "这里交通很方便。"
    ),

    Exercise(
        id = "u82_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi hari di jalan sering macet.",
        targetHanzi = "早上 路上 经常 堵车。",
        targetPinyin = "Zǎoshang lùshang jīngcháng dǔchē.",
        wordChips = listOf("早上:Zǎoshang", "经常:jīngcháng", "堵车。:dǔchē.", "路上:lùshang"),
        correctAnswer = "早上,路上,经常,堵车。",
        audioToSpeak = "早上路上经常堵车。"
    )
)

val bab82Stage2Part2Exercises = listOf(
    Exercise(
        id = "u82_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街道",
        targetPinyin = "jiēdào",
        targetTranslation = "Jalan kota",
        correctAnswer = "Jalan kota",
        audioToSpeak = "街道",
        pictureOptions = listOf(
            PictureOption("u82_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u82_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u82_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u82_s2_p2_opt1_1", "Jalan kota", "", R.drawable.art_trans_train_station, true)
        )
    ),

    Exercise(
        id = "u82_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堵车",
        targetPinyin = "dǔchē",
        targetTranslation = "Macet lalu lintas",
        correctAnswer = "Macet lalu lintas",
        audioToSpeak = "堵车",
        pictureOptions = listOf(
            PictureOption("u82_s2_p2_opt2_1", "Macet lalu lintas", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u82_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u82_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u82_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交通",
        targetPinyin = "jiāotōng",
        targetTranslation = "Lalu lintas",
        correctAnswer = "Lalu lintas",
        audioToSpeak = "交通",
        pictureOptions = listOf(
            PictureOption("u82_s2_p2_q3_pc1_opt2", "Lalu lintas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u82_s2_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u82_s2_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u82_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u82_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s2_p2_m3_1", "交通", "jiāotōng", "Lalu lintas"),
            MatchPairItem("u82_s2_p2_m3_2", "街道", "jiēdào", "Jalan kota"),
            MatchPairItem("u82_s2_p2_m3_3", "堵车", "dǔchē", "Macet lalu lintas")
        )
    ),

    Exercise(
        id = "u82_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jalan kota",
        sentenceWithBlank = "街道 (________)",
        targetHanzi = "街道",
        targetPinyin = "jiēdào",
        correctAnswer = "jiedao",
        keyboardKeys = listOf("j", "i", "e", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "街道"
    ),

    Exercise(
        id = "u82_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Macet lalu lintas",
        sentenceWithBlank = "堵车 (________)",
        targetHanzi = "堵车",
        targetPinyin = "dǔchē",
        correctAnswer = "duche",
        keyboardKeys = listOf("d", "u", "c", "h", "e", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "堵车"
    ),

    Exercise(
        id = "u82_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 街道 非常 干净 漂亮。",
        targetPinyin = "Zhètiáo jiēdào fēicháng gānjìng piàoliang.",
        targetTranslation = "Jalan kota ini sangat bersih dan indah.",
        correctAnswer = "Jalan kota ini sangat bersih dan indah.",
        audioToSpeak = "这条街道非常干净漂亮。",
        options = listOf(
            "Jalan kota ini sangat bersih dan indah.",
            "Karena macet, hari ini saya terlambat.",
            "Kakak naik motor listrik ke kantor.",
            "Saya naik kereta cepat ke Nanjing."
        )
    ),

    Exercise(
        id = "u82_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "因为 堵车， 我 今天 迟到 了。",
        targetPinyin = "Yīnwèi dǔchē, wǒ jīntiān chídào le.",
        targetTranslation = "Karena macet, hari ini saya terlambat.",
        correctAnswer = "Karena macet, hari ini saya terlambat.",
        illustrationRes = 0,
        audioToSpeak = "因为堵车，我今天迟到了。",
        options = listOf(
            "Karena macet, hari ini saya terlambat.",
            "Jalan ini langsung tembus ke stasiun kereta.",
            "Sekarang makin banyak orang membeli kendaraan listrik.",
            "Kecepatan kereta sangat tinggi."
        )
    ),

    Exercise(
        id = "u82_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan kota ini sangat bersih dan indah.",
        targetHanzi = "这条 街道 非常 干净 漂亮。",
        targetPinyin = "Zhètiáo jiēdào fēicháng gānjìng piàoliang.",
        wordChips = listOf("非常:fēicháng", "这条:Zhètiáo", "干净:gānjìng", "漂亮。:piàoliang.", "街道:jiēdào"),
        correctAnswer = "这条,街道,非常,干净,漂亮。",
        illustrationRes = 0,
        audioToSpeak = "这条街道非常干净漂亮。"
    ),

    Exercise(
        id = "u82_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena macet, hari ini saya terlambat.",
        targetHanzi = "因为 堵车， 我 今天 迟到 了。",
        targetPinyin = "Yīnwèi dǔchē, wǒ jīntiān chídào le.",
        wordChips = listOf("堵车，:dǔchē,", "了。:le.", "迟到:chídào", "因为:Yīnwèi", "我:wǒ", "今天:jīntiān"),
        correctAnswer = "因为,堵车，,我,今天,迟到,了。",
        audioToSpeak = "因为堵车，我今天迟到了。"
    )
)
