package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage1Part1Exercises = listOf(
    Exercise(
        id = "u94_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天气温很高。",
        targetPinyin = "Jīntiān qìwēn hěn gāo.",
        targetTranslation = "Suhu udara hari ini sangat tinggi.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "今天:Jīntiān", "气温:qìwēn", "高。:gāo."),
        correctAnswer = "今天,气温,很,高。",
        audioToSpeak = "今天气温很高。"
    ),
    Exercise(
        id = "u94_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水的温度刚刚好。",
        targetPinyin = "Shuǐ de wēndù gānggāng hǎo.",
        targetTranslation = "Suhu airnya pas sekali.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好。:hǎo.", "刚刚:gānggāng", "水:Shuǐ", "温度:wēndù", "的:de"),
        correctAnswer = "水,的,温度,刚刚,好。",
        audioToSpeak = "水的温度刚刚好。"
    ),
    Exercise(
        id = "u94_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天气温很高。",
        targetPinyin = "Jīntiān qìwēn hěn gāo.",
        targetTranslation = "Suhu udara hari ini sangat tinggi.",
        sentenceWithBlank = "____ 气温 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "高。:gāo.", "很:hěn", "气温:qìwēn"),
        correctAnswer = "今天,高。",
        audioToSpeak = "今天气温很高。"
    ),
    Exercise(
        id = "u94_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水的温度刚刚好。",
        targetPinyin = "Shuǐ de wēndù gānggāng hǎo.",
        targetTranslation = "Suhu airnya pas sekali.",
        sentenceWithBlank = "____ 的 温度 刚刚 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水:Shuǐ", "好。:hǎo.", "刚刚:gānggāng", "温度:wēndù"),
        correctAnswer = "水,好。",
        audioToSpeak = "水的温度刚刚好。"
    ),
    Exercise(
        id = "u94_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温度",
        targetPinyin = "wēndù",
        targetTranslation = "Temperatur / suhu",
        correctAnswer = "Temperatur / suhu",
        audioToSpeak = "温度",
        pictureOptions = listOf(
            PictureOption("u94_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s1_p1_opt1_1", "Temperatur / suhu", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u94_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u94_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气温",
        targetPinyin = "qìwēn",
        targetTranslation = "Suhu udara",
        correctAnswer = "Suhu udara",
        audioToSpeak = "气温",
        pictureOptions = listOf(
            PictureOption("u94_s1_p1_opt2_1", "Suhu udara", "", R.drawable.art_weather_sunny, true),
            PictureOption("u94_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u94_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u94_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u94_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摄氏度",
        targetPinyin = "shèshìdù",
        targetTranslation = "Derajat Celsius",
        correctAnswer = "Derajat Celsius",
        audioToSpeak = "摄氏度",
        pictureOptions = listOf(
            PictureOption("u94_s1_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u94_s1_p1_q3_pc1_opt2", "Derajat Celsius", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u94_s1_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u94_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u94_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s1_p1_m3_1", "温度", "wēndù", "Temperatur / suhu"),
            MatchPairItem("u94_s1_p1_m3_2", "气温", "qìwēn", "Suhu udara"),
            MatchPairItem("u94_s1_p1_m3_3", "摄氏度", "shèshìdù", "Derajat Celsius")
        )
    ),

    Exercise(
        id = "u94_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Temperatur / suhu",
        sentenceWithBlank = "温度 (________)",
        targetHanzi = "温度",
        targetPinyin = "wēndù",
        correctAnswer = "wendu",
        keyboardKeys = listOf("w", "e", "n", "d", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "温度"
    ),

    Exercise(
        id = "u94_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suhu udara",
        sentenceWithBlank = "气温 (________)",
        targetHanzi = "气温",
        targetPinyin = "qìwēn",
        correctAnswer = "qiwen",
        keyboardKeys = listOf("q", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "气温"
    ),

    Exercise(
        id = "u94_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 气温 很 高。",
        targetPinyin = "Jīntiān qìwēn hěn gāo.",
        targetTranslation = "Suhu udara hari ini sangat tinggi.",
        correctAnswer = "Suhu udara hari ini sangat tinggi.",
        audioToSpeak = "今天气温很高。",
        options = listOf(
            "Suhu udara hari ini sangat tinggi.",
            "Besok suhu akan turun.",
            "Musim panas sering bersuhu tinggi.",
            "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju."
        )
    ),

    Exercise(
        id = "u94_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "水 的 温度 刚刚 好。",
        targetPinyin = "Shuǐ de wēndù gānggāng hǎo.",
        targetTranslation = "Suhu airnya pas sekali.",
        correctAnswer = "Suhu airnya pas sekali.",
        illustrationRes = 0,
        audioToSpeak = "水的温度刚刚好。",
        options = listOf(
            "Suhu airnya pas sekali.",
            "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju.",
            "Setelah hujan turun, cuaca menjadi lebih dingin.",
            "Iklim di sini sangat bagus."
        )
    ),

    Exercise(
        id = "u94_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu udara hari ini sangat tinggi.",
        targetHanzi = "今天 气温 很 高。",
        targetPinyin = "Jīntiān qìwēn hěn gāo.",
        wordChips = listOf("很:hěn", "今天:Jīntiān", "气温:qìwēn", "高。:gāo."),
        correctAnswer = "今天,气温,很,高。",
        illustrationRes = 0,
        audioToSpeak = "今天气温很高。"
    ),

    Exercise(
        id = "u94_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu airnya pas sekali.",
        targetHanzi = "水 的 温度 刚刚 好。",
        targetPinyin = "Shuǐ de wēndù gānggāng hǎo.",
        wordChips = listOf("好。:hǎo.", "刚刚:gānggāng", "水:Shuǐ", "温度:wēndù", "的:de"),
        correctAnswer = "水,的,温度,刚刚,好。",
        audioToSpeak = "水的温度刚刚好。"
    )
)

val bab94Stage1Part2Exercises = listOf(
    Exercise(
        id = "u94_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气温",
        targetPinyin = "qìwēn",
        targetTranslation = "Suhu udara",
        correctAnswer = "Suhu udara",
        audioToSpeak = "气温",
        pictureOptions = listOf(
            PictureOption("u94_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u94_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u94_s1_p2_opt1_1", "Suhu udara", "", R.drawable.art_weather_sunny, true),
            PictureOption("u94_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u94_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摄氏度",
        targetPinyin = "shèshìdù",
        targetTranslation = "Derajat Celsius",
        correctAnswer = "Derajat Celsius",
        audioToSpeak = "摄氏度",
        pictureOptions = listOf(
            PictureOption("u94_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u94_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u94_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u94_s1_p2_opt2_1", "Derajat Celsius", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u94_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温度",
        targetPinyin = "wēndù",
        targetTranslation = "Temperatur / suhu",
        correctAnswer = "Temperatur / suhu",
        audioToSpeak = "温度",
        pictureOptions = listOf(
            PictureOption("u94_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u94_s1_p2_q3_pc1_opt1", "Temperatur / suhu", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u94_s1_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s1_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u94_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s1_p2_m3_1", "温度", "wēndù", "Temperatur / suhu"),
            MatchPairItem("u94_s1_p2_m3_2", "气温", "qìwēn", "Suhu udara"),
            MatchPairItem("u94_s1_p2_m3_3", "摄氏度", "shèshìdù", "Derajat Celsius")
        )
    ),

    Exercise(
        id = "u94_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suhu udara",
        sentenceWithBlank = "气温 (________)",
        targetHanzi = "气温",
        targetPinyin = "qìwēn",
        correctAnswer = "qiwen",
        keyboardKeys = listOf("q", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "气温"
    ),

    Exercise(
        id = "u94_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Derajat Celsius",
        sentenceWithBlank = "摄氏度 (________)",
        targetHanzi = "摄氏度",
        targetPinyin = "shèshìdù",
        correctAnswer = "sheshidu",
        keyboardKeys = listOf("s", "h", "e", "i", "d", "u", "a", "o", "n", "g", "t", "l"),
        audioToSpeak = "摄氏度"
    ),

    Exercise(
        id = "u94_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 气温 是 二十 摄氏度。",
        targetPinyin = "Jīntiān qìwēn shì èrshí shèshìdù.",
        targetTranslation = "Suhu udara hari ini adalah dua puluh derajat Celsius.",
        correctAnswer = "Suhu udara hari ini adalah dua puluh derajat Celsius.",
        audioToSpeak = "今天气温是二十摄氏度。",
        options = listOf(
            "Suhu udara hari ini adalah dua puluh derajat Celsius.",
            "Musim panas sering bersuhu tinggi.",
            "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju.",
            "Setelah hujan turun, cuaca menjadi lebih dingin."
        )
    ),

    Exercise(
        id = "u94_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "房间 里 的 温度 很 舒服。",
        targetPinyin = "Fángjiān lǐ de wēndù hěn shūfu.",
        targetTranslation = "Suhu di dalam kamar sangat nyaman.",
        correctAnswer = "Suhu di dalam kamar sangat nyaman.",
        illustrationRes = 0,
        audioToSpeak = "房间里的温度很舒服。",
        options = listOf(
            "Suhu di dalam kamar sangat nyaman.",
            "Setelah hujan turun, cuaca menjadi lebih dingin.",
            "Iklim di sini sangat bagus.",
            "Tehnya sudah dingin."
        )
    ),

    Exercise(
        id = "u94_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu udara hari ini adalah dua puluh derajat Celsius.",
        targetHanzi = "今天 气温 是 二十 摄氏度。",
        targetPinyin = "Jīntiān qìwēn shì èrshí shèshìdù.",
        wordChips = listOf("是:shì", "气温:qìwēn", "今天:Jīntiān", "摄氏度。:shèshìdù.", "二十:èrshí"),
        correctAnswer = "今天,气温,是,二十,摄氏度。",
        illustrationRes = 0,
        audioToSpeak = "今天气温是二十摄氏度。"
    ),

    Exercise(
        id = "u94_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu di dalam kamar sangat nyaman.",
        targetHanzi = "房间 里 的 温度 很 舒服。",
        targetPinyin = "Fángjiān lǐ de wēndù hěn shūfu.",
        wordChips = listOf("很:hěn", "里:lǐ", "温度:wēndù", "的:de", "房间:Fángjiān", "舒服。:shūfu."),
        correctAnswer = "房间,里,的,温度,很,舒服。",
        audioToSpeak = "房间里的温度很舒服。"
    )
)
