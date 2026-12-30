package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 19 - Stage 4: Teh Susu & Kopi
 * Kosakata: 奶茶 (nǎichá), 咖啡 (kāfēi)
 */

val bab19Stage4Part1Exercises = listOf(
    Exercise(
        id = "u19_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请来一杯奶茶",
        targetPinyin = "Qǐng lái yì bēi nǎichá",
        targetTranslation = "Tolong satu gelas teh susu.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("来:lái", "奶茶:nǎichá", "请:Qǐng", "一:yì", "杯:bēi"),
        correctAnswer = "请,来,一,杯,奶茶",
        audioToSpeak = "请来一杯奶茶。"
    ),
    Exercise(
        id = "u19_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上喝杯热咖啡",
        targetPinyin = "Zǎoshang hē bēi rè kāfēi",
        targetTranslation = "Pagi hari minum secangkir kopi panas.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("热:rè", "喝:hē", "咖啡:kāfēi", "杯:bēi", "早上:Zǎoshang"),
        correctAnswer = "早上,喝,杯,热,咖啡",
        audioToSpeak = "早上喝杯热咖啡。"
    ),
    Exercise(
        id = "u19_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请来一杯奶茶",
        targetPinyin = "Qǐng lái yì bēi nǎichá",
        targetTranslation = "Tolong satu gelas teh susu.",
        sentenceWithBlank = "____ 来 一 杯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "奶茶:nǎichá", "来:lái", "一:yì"),
        correctAnswer = "请,奶茶",
        audioToSpeak = "请来一杯奶茶。"
    ),
    Exercise(
        id = "u19_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上喝杯热咖啡",
        targetPinyin = "Zǎoshang hē bēi rè kāfēi",
        targetTranslation = "Pagi hari minum secangkir kopi panas.",
        sentenceWithBlank = "____ 喝 杯 热 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "咖啡:kāfēi", "热:rè", "喝:hē"),
        correctAnswer = "早上,咖啡",
        audioToSpeak = "早上喝杯热咖啡。"
    ),
    Exercise(
        id = "u19_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶茶",
        targetPinyin = "nǎichá",
        targetTranslation = "teh susu / boba",
        correctAnswer = "teh susu / boba",
        audioToSpeak = "奶茶",
        pictureOptions = listOf(
            PictureOption("u19_s4_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u19_s4_p1_p1_1", "teh susu / boba", "", R.drawable.art_food_straw, true),
            PictureOption("u19_s4_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u19_s4_p1_p1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u19_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咖啡",
        targetPinyin = "kāfēi",
        targetTranslation = "kopi",
        correctAnswer = "kopi",
        audioToSpeak = "咖啡",
        pictureOptions = listOf(
            PictureOption("u19_s4_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u19_s4_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u19_s4_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u19_s4_p1_p2_1", "kopi", "", R.drawable.art_food_straw, true)
        )
    ),
    Exercise(
        id = "u19_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s4_p1_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u19_s4_p1_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u19_s4_p1_q3_pc1_opt1", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s4_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u19_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s4_p1_q3_pc2_opt3", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s4_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u19_s4_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u19_s4_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u19_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s4_p1_q3_1", "奶茶", "nǎichá", "teh susu / boba"),
            MatchPairItem("u19_s4_p1_q3_2", "咖啡", "kāfēi", "kopi"),
            MatchPairItem("u19_s4_p1_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s4_p1_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teh susu / boba",
        sentenceWithBlank = "奶茶 (________)",
        targetHanzi = "奶茶",
        targetPinyin = "nǎichá",
        correctAnswer = "naicha",
        keyboardKeys = listOf("n", "a", "i", "c", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "奶茶"
    ),
    Exercise(
        id = "u19_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kopi",
        sentenceWithBlank = "咖啡 (________)",
        targetHanzi = "咖啡",
        targetPinyin = "kāfēi",
        correctAnswer = "kafei",
        keyboardKeys = listOf("k", "a", "f", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "咖啡"
    ),
    Exercise(
        id = "u19_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 来 一 杯 奶茶",
        targetPinyin = "Qǐng lái yì bēi nǎichá",
        targetTranslation = "Tolong satu gelas teh susu.",
        options = listOf(
            "Tolong satu gelas teh susu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong satu gelas teh susu.",
        audioToSpeak = "请来一杯奶茶。"
    ),
    Exercise(
        id = "u19_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 喝 杯 热 咖啡",
        targetPinyin = "Zǎoshang hē bēi rè kāfēi",
        targetTranslation = "Pagi hari minum secangkir kopi panas.",
        options = listOf(
            "Pagi hari minum secangkir kopi panas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari minum secangkir kopi panas.",
        audioToSpeak = "早上喝杯热咖啡。"
    ),
    Exercise(
        id = "u19_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 来 一 杯 奶茶",
        targetPinyin = "Qǐng lái yì bēi nǎichá",
        targetTranslation = "Tolong satu gelas teh susu.",
        sentenceWithBlank = "Tolong satu gelas ________.",
        options = listOf("daging", "rumah makan", "teh susu", "memesan (makanan)"),
        correctAnswer = "teh susu",
        audioToSpeak = "请来一杯奶茶。"
    ),
    Exercise(
        id = "u19_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong satu gelas teh susu.",
        targetHanzi = "请 来 一 杯 奶茶",
        targetPinyin = "Qǐng lái yì bēi nǎichá",
        wordChips = listOf("来:lái", "奶茶:nǎichá", "请:Qǐng", "一:yì", "杯:bēi"),
        correctAnswer = "请,来,一,杯,奶茶",
        illustrationRes = 0,
        audioToSpeak = "请来一杯奶茶。"
    ),
    Exercise(
        id = "u19_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi hari minum secangkir kopi panas.",
        targetHanzi = "早上 喝 杯 热 咖啡",
        targetPinyin = "Zǎoshang hē bēi rè kāfēi",
        wordChips = listOf("热:rè", "喝:hē", "咖啡:kāfēi", "杯:bēi", "早上:Zǎoshang"),
        correctAnswer = "早上,喝,杯,热,咖啡",
        audioToSpeak = "早上喝杯热咖啡。"
    )
)

val bab19Stage4Part2Exercises = listOf(
    Exercise(
        id = "u19_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶茶",
        targetPinyin = "nǎichá",
        targetTranslation = "teh susu / boba",
        correctAnswer = "teh susu / boba",
        audioToSpeak = "奶茶",
        pictureOptions = listOf(
            PictureOption("u19_s4_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u19_s4_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u19_s4_p2_p1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u19_s4_p2_p1_1", "teh susu / boba", "", R.drawable.art_food_straw, true)
        )
    ),
    Exercise(
        id = "u19_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咖啡",
        targetPinyin = "kāfēi",
        targetTranslation = "kopi",
        correctAnswer = "kopi",
        audioToSpeak = "咖啡",
        pictureOptions = listOf(
            PictureOption("u19_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u19_s4_p2_p2_1", "kopi", "", R.drawable.art_food_straw, true),
            PictureOption("u19_s4_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u19_s4_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u19_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s4_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u19_s4_p2_q3_pc1_opt2", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s4_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u19_s4_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u19_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s4_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u19_s4_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u19_s4_p2_q3_pc2_opt1", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s4_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u19_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s4_p2_q3_1", "奶茶", "nǎichá", "teh susu / boba"),
            MatchPairItem("u19_s4_p2_q3_2", "咖啡", "kāfēi", "kopi"),
            MatchPairItem("u19_s4_p2_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s4_p2_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teh susu / boba",
        sentenceWithBlank = "奶茶 (________)",
        targetHanzi = "奶茶",
        targetPinyin = "nǎichá",
        correctAnswer = "naicha",
        keyboardKeys = listOf("n", "a", "i", "c", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "奶茶"
    ),
    Exercise(
        id = "u19_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kopi",
        sentenceWithBlank = "咖啡 (________)",
        targetHanzi = "咖啡",
        targetPinyin = "kāfēi",
        correctAnswer = "kafei",
        keyboardKeys = listOf("k", "a", "f", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "咖啡"
    ),
    Exercise(
        id = "u19_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这杯 奶茶 请帮 我做 少糖 的",
        targetPinyin = "Zhèbēi nǎichá qǐngbāng wǒzuò shǎotáng de",
        targetTranslation = "Teh susu ini tolong buatkan yang sedikit gula.",
        options = listOf(
            "Teh susu ini tolong buatkan yang sedikit gula.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teh susu ini tolong buatkan yang sedikit gula.",
        audioToSpeak = "这杯奶茶请帮我做少糖的。"
    ),
    Exercise(
        id = "u19_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "印尼的 手冲 咖啡 香气 非常 浓郁",
        targetPinyin = "Yìnníde shǒuchōng kāfēi xiāngqì fēicháng nóngyù",
        targetTranslation = "Kopi seduh manual Indonesia aromanya sangat harum.",
        options = listOf(
            "Kopi seduh manual Indonesia aromanya sangat harum.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kopi seduh manual Indonesia aromanya sangat harum.",
        audioToSpeak = "印尼的手冲咖啡香气非常浓郁。"
    ),
    Exercise(
        id = "u19_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这杯 奶茶 请帮 我做 少糖 的",
        targetPinyin = "Zhèbēi nǎichá qǐngbāng wǒzuò shǎotáng de",
        targetTranslation = "Teh susu ini tolong buatkan yang sedikit gula.",
        sentenceWithBlank = "________ ini tolong buatkan yang sedikit gula.",
        options = listOf("rumah makan", "teh susu", "memesan (makanan)", "daging"),
        correctAnswer = "teh susu",
        audioToSpeak = "这杯奶茶请帮我做少糖的。"
    ),
    Exercise(
        id = "u19_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teh susu ini tolong buatkan yang sedikit gula.",
        targetHanzi = "这杯 奶茶 请帮 我做 少糖 的",
        targetPinyin = "Zhèbēi nǎichá qǐngbāng wǒzuò shǎotáng de",
        wordChips = listOf("少糖:shǎotáng", "我做:wǒzuò", "的:de", "请帮:qǐngbāng", "奶茶:nǎichá", "这杯:Zhèbēi"),
        correctAnswer = "这杯,奶茶,请帮,我做,少糖,的",
        illustrationRes = 0,
        audioToSpeak = "这杯奶茶请帮我做少糖的。"
    ),
    Exercise(
        id = "u19_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kopi seduh manual Indonesia aromanya sangat harum.",
        targetHanzi = "印尼的 手冲 咖啡 香气 非常 浓郁",
        targetPinyin = "Yìnníde shǒuchōng kāfēi xiāngqì fēicháng nóngyù",
        wordChips = listOf("印尼的:Yìnníde", "非常:fēicháng", "咖啡:kāfēi", "浓郁:nóngyù", "手冲:shǒuchōng", "香气:xiāngqì"),
        correctAnswer = "印尼的,手冲,咖啡,香气,非常,浓郁",
        audioToSpeak = "印尼的手冲咖啡香气非常浓郁。"
    )
)
