package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage3Part1Exercises = listOf(
    Exercise(
        id = "u161_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年利润很高。",
        targetPinyin = "Jīnnián lìrùn hěn gāo.",
        targetTranslation = "Laba tahun ini sangat tinggi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "今年:Jīnnián", "高。:gāo.", "利润:lìrùn"),
        correctAnswer = "今年,利润,很,高。",
        audioToSpeak = "今年利润很高。"
    ),
    Exercise(
        id = "u161_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店亏了。",
        targetPinyin = "Zhè jiā diàn kuī le.",
        targetTranslation = "Toko ini merugi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("亏:kuī", "了。:le.", "家:jiā", "这:Zhè", "店:diàn"),
        correctAnswer = "这,家,店,亏,了。",
        audioToSpeak = "这家店亏了。"
    ),
    Exercise(
        id = "u161_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年利润很高。",
        targetPinyin = "Jīnnián lìrùn hěn gāo.",
        targetTranslation = "Laba tahun ini sangat tinggi.",
        sentenceWithBlank = "____ 利润 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "高。:gāo.", "很:hěn", "利润:lìrùn"),
        correctAnswer = "今年,高。",
        audioToSpeak = "今年利润很高。"
    ),
    Exercise(
        id = "u161_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店亏了。",
        targetPinyin = "Zhè jiā diàn kuī le.",
        targetTranslation = "Toko ini merugi.",
        sentenceWithBlank = "____ 家 店 亏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "了。:le.", "亏:kuī", "家:jiā"),
        correctAnswer = "这,了。",
        audioToSpeak = "这家店亏了。"
    ),
    Exercise(
        id = "u161_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利润",
        targetPinyin = "lìrùn",
        targetTranslation = "Laba / keuntungan",
        correctAnswer = "Laba / keuntungan",
        audioToSpeak = "利润",
        pictureOptions = listOf(
            PictureOption("u161_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u161_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u161_s3_p1_opt1_1", "Laba / keuntungan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u161_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利益",
        targetPinyin = "lìyì",
        targetTranslation = "Kepentingan / manfaat",
        correctAnswer = "Kepentingan / manfaat",
        audioToSpeak = "利益",
        pictureOptions = listOf(
            PictureOption("u161_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u161_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u161_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u161_s3_p1_opt2_1", "Kepentingan / manfaat", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u161_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亏",
        targetPinyin = "kuī",
        targetTranslation = "Rugi / merugi",
        correctAnswer = "Rugi / merugi",
        audioToSpeak = "亏",
        pictureOptions = listOf(
            PictureOption("u161_s3_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s3_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u161_s3_p1_q3_pc1_opt3", "Rugi / merugi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u161_s3_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u161_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s3_p1_m3_1", "利润", "lìrùn", "Laba / keuntungan"),
            MatchPairItem("u161_s3_p1_m3_2", "利益", "lìyì", "Kepentingan / manfaat"),
            MatchPairItem("u161_s3_p1_m3_3", "亏", "kuī", "Rugi / merugi")
        )
    ),

    Exercise(
        id = "u161_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Laba / keuntungan",
        sentenceWithBlank = "利润 (________)",
        targetHanzi = "利润",
        targetPinyin = "lìrùn",
        correctAnswer = "lirun",
        keyboardKeys = listOf("l", "i", "r", "u", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "利润"
    ),

    Exercise(
        id = "u161_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kepentingan / manfaat",
        sentenceWithBlank = "利益 (________)",
        targetHanzi = "利益",
        targetPinyin = "lìyì",
        correctAnswer = "liyi",
        keyboardKeys = listOf("l", "i", "y", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "利益"
    ),

    Exercise(
        id = "u161_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 利润 很 高。",
        targetPinyin = "Jīnnián lìrùn hěn gāo.",
        targetTranslation = "Laba tahun ini sangat tinggi.",
        correctAnswer = "Laba tahun ini sangat tinggi.",
        audioToSpeak = "今年利润很高。",
        options = listOf(
            "Laba tahun ini sangat tinggi.",
            "Kami mencurahkan banyak waktu untuk belajar.",
            "Toko ini merugi.",
            "Kita harus melindungi kepentingan semua orang."
        )
    ),

    Exercise(
        id = "u161_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 店 亏 了。",
        targetPinyin = "Zhè jiā diàn kuī le.",
        targetTranslation = "Toko ini merugi.",
        correctAnswer = "Toko ini merugi.",
        illustrationRes = 0,
        audioToSpeak = "这家店亏了。",
        options = listOf(
            "Toko ini merugi.",
            "Setiap orang harus membayar pajak.",
            "Melakukan ini menguntungkan bagimu.",
            "Parkir di sini akan dikenakan denda."
        )
    ),

    Exercise(
        id = "u161_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Laba tahun ini sangat tinggi.",
        targetHanzi = "今年 利润 很 高。",
        targetPinyin = "Jīnnián lìrùn hěn gāo.",
        wordChips = listOf("很:hěn", "今年:Jīnnián", "高。:gāo.", "利润:lìrùn"),
        correctAnswer = "今年,利润,很,高。",
        illustrationRes = 0,
        audioToSpeak = "今年利润很高。"
    ),

    Exercise(
        id = "u161_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko ini merugi.",
        targetHanzi = "这 家 店 亏 了。",
        targetPinyin = "Zhè jiā diàn kuī le.",
        wordChips = listOf("亏:kuī", "了。:le.", "家:jiā", "这:Zhè", "店:diàn"),
        correctAnswer = "这,家,店,亏,了。",
        audioToSpeak = "这家店亏了。"
    )
)

val bab161Stage3Part2Exercises = listOf(
    Exercise(
        id = "u161_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利益",
        targetPinyin = "lìyì",
        targetTranslation = "Kepentingan / manfaat",
        correctAnswer = "Kepentingan / manfaat",
        audioToSpeak = "利益",
        pictureOptions = listOf(
            PictureOption("u161_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u161_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u161_s3_p2_opt1_1", "Kepentingan / manfaat", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u161_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亏",
        targetPinyin = "kuī",
        targetTranslation = "Rugi / merugi",
        correctAnswer = "Rugi / merugi",
        audioToSpeak = "亏",
        pictureOptions = listOf(
            PictureOption("u161_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u161_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u161_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s3_p2_opt2_1", "Rugi / merugi", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u161_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利润",
        targetPinyin = "lìrùn",
        targetTranslation = "Laba / keuntungan",
        correctAnswer = "Laba / keuntungan",
        audioToSpeak = "利润",
        pictureOptions = listOf(
            PictureOption("u161_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u161_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u161_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u161_s3_p2_q3_pc1_opt2", "Laba / keuntungan", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u161_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s3_p2_m3_1", "利润", "lìrùn", "Laba / keuntungan"),
            MatchPairItem("u161_s3_p2_m3_2", "利益", "lìyì", "Kepentingan / manfaat"),
            MatchPairItem("u161_s3_p2_m3_3", "亏", "kuī", "Rugi / merugi")
        )
    ),

    Exercise(
        id = "u161_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kepentingan / manfaat",
        sentenceWithBlank = "利益 (________)",
        targetHanzi = "利益",
        targetPinyin = "lìyì",
        correctAnswer = "liyi",
        keyboardKeys = listOf("l", "i", "y", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "利益"
    ),

    Exercise(
        id = "u161_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rugi / merugi",
        sentenceWithBlank = "亏 (________)",
        targetHanzi = "亏",
        targetPinyin = "kuī",
        correctAnswer = "kui",
        keyboardKeys = listOf("k", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "亏"
    ),

    Exercise(
        id = "u161_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 保护 大家 的 利益。",
        targetPinyin = "Wǒmen yào bǎohù dàjiā de lìyì.",
        targetTranslation = "Kita harus melindungi kepentingan semua orang.",
        correctAnswer = "Kita harus melindungi kepentingan semua orang.",
        audioToSpeak = "我们要保护大家的利益。",
        options = listOf(
            "Kita harus melindungi kepentingan semua orang.",
            "Laba tahun ini sangat tinggi.",
            "Toko ini merugi.",
            "Berbisnis kadang untung kadang rugi."
        )
    ),

    Exercise(
        id = "u161_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做 生意 有时候 赚 有时候 亏。",
        targetPinyin = "Zuò shēngyi yǒushíhou zhuàn yǒushíhou kuī.",
        targetTranslation = "Berbisnis kadang untung kadang rugi.",
        correctAnswer = "Berbisnis kadang untung kadang rugi.",
        illustrationRes = 0,
        audioToSpeak = "做生意有时候赚有时候亏。",
        options = listOf(
            "Berbisnis kadang untung kadang rugi.",
            "Melakukan ini menguntungkan bagimu.",
            "Parkir di sini akan dikenakan denda.",
            "Tidur cepat dan bangun pagi baik untuk tubuh."
        )
    ),

    Exercise(
        id = "u161_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus melindungi kepentingan semua orang.",
        targetHanzi = "我们 要 保护 大家 的 利益。",
        targetPinyin = "Wǒmen yào bǎohù dàjiā de lìyì.",
        wordChips = listOf("大家:dàjiā", "的:de", "要:yào", "我们:Wǒmen", "保护:bǎohù", "利益。:lìyì."),
        correctAnswer = "我们,要,保护,大家,的,利益。",
        illustrationRes = 0,
        audioToSpeak = "我们要保护大家的利益。"
    ),

    Exercise(
        id = "u161_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berbisnis kadang untung kadang rugi.",
        targetHanzi = "做 生意 有时候 赚 有时候 亏。",
        targetPinyin = "Zuò shēngyi yǒushíhou zhuàn yǒushíhou kuī.",
        wordChips = listOf("有时候:yǒushíhou", "做:Zuò", "亏。:kuī.", "赚:zhuàn", "有时候:yǒushíhou", "生意:shēngyi"),
        correctAnswer = "做,生意,有时候,赚,有时候,亏。",
        audioToSpeak = "做生意有时候赚有时候亏。"
    )
)
