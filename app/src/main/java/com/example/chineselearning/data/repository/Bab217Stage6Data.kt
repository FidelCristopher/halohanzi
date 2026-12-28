package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab217Stage6Part1Exercises = listOf(
    Exercise(
        id = "u217_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电饭锅",
        targetPinyin = "diànfànguō",
        targetTranslation = "penanak nasi listrik (rice.",
        correctAnswer = "penanak nasi listrik (rice.",
        audioToSpeak = "电饭锅",
        pictureOptions = listOf(
            PictureOption("u217_s6_p1_opt1_1", "penanak nasi listrik (rice.", "", R.drawable.art_etq_gift, true),
            PictureOption("u217_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u217_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u217_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u217_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "象棋",
        targetPinyin = "xiàngqí",
        targetTranslation = "catur Tiongkok (Xiangqi)",
        correctAnswer = "catur Tiongkok (Xiangqi)",
        audioToSpeak = "象棋",
        pictureOptions = listOf(
            PictureOption("u217_s6_p1_opt2_1", "catur Tiongkok (Xiangqi)", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u217_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u217_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u217_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u217_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s6_p1_m3_1", "电饭锅", "diànfànguō", "penanak nasi listrik (rice."),
            MatchPairItem("u217_s6_p1_m3_2", "象棋", "xiàngqí", "catur Tiongkok (Xiangqi)"),
            MatchPairItem("u217_s6_p1_m3_3", "姑姑", "gūgu", "bibi (saudari ayah)")
        )
    ),

    Exercise(
        id = "u217_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penanak nasi listrik (rice.",
        sentenceWithBlank = "电饭锅 (________)",
        targetHanzi = "电饭锅",
        targetPinyin = "diànfànguō",
        correctAnswer = "dianfanguo",
        keyboardKeys = listOf("d", "i", "a", "n", "f", "g", "u", "o", "e", "h", "s", "t"),
        audioToSpeak = "电饭锅"
    ),

    Exercise(
        id = "u217_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "catur Tiongkok (Xiangqi)",
        sentenceWithBlank = "象棋 (________)",
        targetHanzi = "象棋",
        targetPinyin = "xiàngqí",
        correctAnswer = "xiangqi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "q", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "象棋"
    ),

    Exercise(
        id = "u217_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "米 已经 淘好 放进 电饭锅 里 开始 煮 了",
        targetPinyin = "Mǐ yǐjīng táohǎo fàngjìn diànfànguō lǐ kāishǐ zhǔ le",
        targetTranslation = "Beras sudah dicuci dan dimasukkan ke rice cooker untuk dimasak.",
        correctAnswer = "Beras sudah dicuci dan dimasukkan ke rice cooker untuk dimasak.",
        audioToSpeak = "米已经淘好放进电饭锅里开始煮了",
        options = listOf(
            "Beras sudah dicuci dan dimasukkan ke rice cooker untuk dimasak.",
            "Begitu musik berbunyi suasana pesta langsung meriah.",
            "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak.",
            "Suasana kerja tim perusahaan selain santai juga efisien."
        )
    ),

    Exercise(
        id = "u217_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公园 树荫 下 两 位 老人 正在 下 象棋",
        targetPinyin = "Gōngyuán shùyīn xià liǎng wèi lǎorén zhèngzài xià xiàngqí",
        targetTranslation = "Di bawah pohon taman dua orang tua sedang bermain catur Tiongkok.",
        correctAnswer = "Di bawah pohon taman dua orang tua sedang bermain catur Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "公园树荫下两位老人正在下象棋",
        options = listOf(
            "Di bawah pohon taman dua orang tua sedang bermain catur Tiongkok.",
            "Beras sudah dicuci dan dimasukkan ke rice cooker untuk dimasak.",
            "Akhir pekan bibi berkunjung ke rumah kami membawa banyak buah.",
            "Rice cooker pintar ini juga bisa dijadwalkan memasak bubur."
        )
    ),

    Exercise(
        id = "u217_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beras sudah dicuci dan dimasukkan ke rice cooker untuk dimasak.",
        targetHanzi = "米 已经 淘好 放进 电饭锅 里 开始 煮 了",
        targetPinyin = "Mǐ yǐjīng táohǎo fàngjìn diànfànguō lǐ kāishǐ zhǔ le",
        wordChips = listOf("米:Mǐ", "已经:yǐjīng", "淘好:táohǎo", "放进:fàngjìn", "电饭锅:diànfànguō", "里:lǐ", "开始:kāishǐ", "煮:zhǔ", "了:le"),
        correctAnswer = "米,已经,淘好,放进,电饭锅,里,开始,煮,了",
        illustrationRes = 0,
        audioToSpeak = "米已经淘好放进电饭锅里开始煮了"
    ),

    Exercise(
        id = "u217_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di bawah pohon taman dua orang tua sedang bermain catur Tiongkok.",
        targetHanzi = "公园 树荫 下 两 位 老人 正在 下 象棋",
        targetPinyin = "Gōngyuán shùyīn xià liǎng wèi lǎorén zhèngzài xià xiàngqí",
        wordChips = listOf("公园:Gōngyuán", "树荫:shùyīn", "下:xià", "两:liǎng", "位:wèi", "老人:lǎorén", "正在:zhèngzài", "下:xià", "象棋:xiàngqí"),
        correctAnswer = "公园,树荫,下,两,位,老人,正在,下,象棋",
        audioToSpeak = "公园树荫下两位老人正在下象棋"
    )
)

val bab217Stage6Part2Exercises = listOf(
    Exercise(
        id = "u217_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "象棋",
        targetPinyin = "xiàngqí",
        targetTranslation = "catur Tiongkok (Xiangqi)",
        correctAnswer = "catur Tiongkok (Xiangqi)",
        audioToSpeak = "象棋",
        pictureOptions = listOf(
            PictureOption("u217_s6_p2_opt1_1", "catur Tiongkok (Xiangqi)", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u217_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u217_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u217_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u217_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姑姑",
        targetPinyin = "gūgu",
        targetTranslation = "bibi (saudari ayah)",
        correctAnswer = "bibi (saudari ayah)",
        audioToSpeak = "姑姑",
        pictureOptions = listOf(
            PictureOption("u217_s6_p2_opt2_1", "bibi (saudari ayah)", "", R.drawable.art_hobby_painting, true),
            PictureOption("u217_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u217_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u217_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u217_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s6_p2_m3_1", "电饭锅", "diànfànguō", "penanak nasi listrik (rice."),
            MatchPairItem("u217_s6_p2_m3_2", "象棋", "xiàngqí", "catur Tiongkok (Xiangqi)"),
            MatchPairItem("u217_s6_p2_m3_3", "姑姑", "gūgu", "bibi (saudari ayah)")
        )
    ),

    Exercise(
        id = "u217_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "catur Tiongkok (Xiangqi)",
        sentenceWithBlank = "象棋 (________)",
        targetHanzi = "象棋",
        targetPinyin = "xiàngqí",
        correctAnswer = "xiangqi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "q", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "象棋"
    ),

    Exercise(
        id = "u217_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bibi (saudari ayah)",
        sentenceWithBlank = "姑姑 (________)",
        targetHanzi = "姑姑",
        targetPinyin = "gūgu",
        correctAnswer = "gugu",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "姑姑"
    ),

    Exercise(
        id = "u217_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 姑姑 来 我们 家 做客 带 了 很多 水果",
        targetPinyin = "Zhōumò gūgu lái wǒmen jiā zuòkè dài le hěnduō shuǐguǒ",
        targetTranslation = "Akhir pekan bibi berkunjung ke rumah kami membawa banyak buah.",
        correctAnswer = "Akhir pekan bibi berkunjung ke rumah kami membawa banyak buah.",
        audioToSpeak = "周末姑姑来我们家做客带了很多水果",
        options = listOf(
            "Akhir pekan bibi berkunjung ke rumah kami membawa banyak buah.",
            "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak.",
            "Suasana kerja tim perusahaan selain santai juga efisien.",
            "Mendengar libur wajahnya menampakkan senyum gembira."
        )
    ),

    Exercise(
        id = "u217_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 台 智能 电饭锅 还 可以 提前 预约 煮粥",
        targetPinyin = "Zhè tái zhìnéng diànfànguō hái kěyǐ tíqián yùyuē zhǔzhōu",
        targetTranslation = "Rice cooker pintar ini juga bisa dijadwalkan memasak bubur.",
        correctAnswer = "Rice cooker pintar ini juga bisa dijadwalkan memasak bubur.",
        illustrationRes = 0,
        audioToSpeak = "这台智能电饭锅还可以提前预约煮粥",
        options = listOf(
            "Rice cooker pintar ini juga bisa dijadwalkan memasak bubur.",
            "Di bawah pohon taman dua orang tua sedang bermain catur Tiongkok.",
            "Akhir pekan bibi berkunjung ke rumah kami membawa banyak buah.",
            "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri."
        )
    ),

    Exercise(
        id = "u217_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan bibi berkunjung ke rumah kami membawa banyak buah.",
        targetHanzi = "周末 姑姑 来 我们 家 做客 带 了 很多 水果",
        targetPinyin = "Zhōumò gūgu lái wǒmen jiā zuòkè dài le hěnduō shuǐguǒ",
        wordChips = listOf("周末:Zhōumò", "姑姑:gūgu", "来:lái", "我们:wǒmen", "家:jiā", "做客:zuòkè", "带:dài", "了:le", "很多:hěnduō", "水果:shuǐguǒ"),
        correctAnswer = "周末,姑姑,来,我们,家,做客,带,了,很多,水果",
        illustrationRes = 0,
        audioToSpeak = "周末姑姑来我们家做客带了很多水果"
    ),

    Exercise(
        id = "u217_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rice cooker pintar ini juga bisa dijadwalkan memasak bubur.",
        targetHanzi = "这 台 智能 电饭锅 还 可以 提前 预约 煮粥",
        targetPinyin = "Zhè tái zhìnéng diànfànguō hái kěyǐ tíqián yùyuē zhǔzhōu",
        wordChips = listOf("这:Zhè", "台:tái", "智能:zhìnéng", "电饭锅:diànfànguō", "还:hái", "可以:kěyǐ", "提前:tíqián", "预约:yùyuē", "煮粥:zhǔzhōu"),
        correctAnswer = "这,台,智能,电饭锅,还,可以,提前,预约,煮粥",
        audioToSpeak = "这台智能电饭锅还可以提前预约煮粥"
    )
)
