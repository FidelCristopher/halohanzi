package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 19 - Stage 4: Teh Susu & Kopi
 * Kosakata: 奶茶 (nǎichá), 咖啡 (kāfēi)
 */

val bab19Stage4Part1Exercises = listOf(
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
            PictureOption("u19_s4_p1_p1_1", "teh susu / boba", "", R.drawable.art_food_tea, true),
            PictureOption("u19_s4_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u19_s4_p1_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u19_s4_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false)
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
            PictureOption("u19_s4_p1_p2_1", "kopi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u19_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u19_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u19_s4_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Tolong satu gelas teh susu. (arti 奶茶 = ________)",
        options = listOf("teh susu", "rumah makan", "memesan (makanan)", "daging"),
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
        wordChips = listOf("请:Qǐng", "来:lái", "一:yì", "杯:bēi", "奶茶:nǎichá"),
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
        wordChips = listOf("早上:Zǎoshang", "喝:hē", "杯:bēi", "热:rè", "咖啡:kāfēi"),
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
            PictureOption("u19_s4_p2_p1_1", "teh susu / boba", "", R.drawable.art_food_tea, true),
            PictureOption("u19_s4_p2_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u19_s4_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u19_s4_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false)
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
            PictureOption("u19_s4_p2_p2_1", "kopi", "", R.drawable.art_tour_travel, true),
            PictureOption("u19_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u19_s4_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u19_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Teh susu ini tolong buatkan yang sedikit gula. (arti 奶茶 = ________)",
        options = listOf("teh susu", "rumah makan", "memesan (makanan)", "daging"),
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
        wordChips = listOf("这杯:Zhèbēi", "奶茶:nǎichá", "请帮:qǐngbāng", "我做:wǒzuò", "少糖:shǎotáng", "的:de"),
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
        wordChips = listOf("印尼的:Yìnníde", "手冲:shǒuchōng", "咖啡:kāfēi", "香气:xiāngqì", "非常:fēicháng", "浓郁:nóngyù"),
        correctAnswer = "印尼的,手冲,咖啡,香气,非常,浓郁",
        audioToSpeak = "印尼的手冲咖啡香气非常浓郁。"
    )
)
