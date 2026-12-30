package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage3Part1Exercises = listOf(
    Exercise(
        id = "u94_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的气候很好。",
        targetPinyin = "Zhèlǐ de qìhòu hěn hǎo.",
        targetTranslation = "Iklim di sini sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("气候:qìhòu", "这里:Zhèlǐ", "好。:hǎo.", "的:de", "很:hěn"),
        correctAnswer = "这里,的,气候,很,好。",
        audioToSpeak = "这里的气候很好。"
    ),
    Exercise(
        id = "u94_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "茶已经凉了。",
        targetPinyin = "Chá yǐjīng liáng le.",
        targetTranslation = "Tehnya sudah dingin.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("凉:liáng", "了。:le.", "茶:Chá", "已经:yǐjīng"),
        correctAnswer = "茶,已经,凉,了。",
        audioToSpeak = "茶已经凉了。"
    ),
    Exercise(
        id = "u94_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的气候很好。",
        targetPinyin = "Zhèlǐ de qìhòu hěn hǎo.",
        targetTranslation = "Iklim di sini sangat bagus.",
        sentenceWithBlank = "____ 的 气候 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "好。:hǎo.", "气候:qìhòu", "的:de"),
        correctAnswer = "这里,好。",
        audioToSpeak = "这里的气候很好。"
    ),
    Exercise(
        id = "u94_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "茶已经凉了。",
        targetPinyin = "Chá yǐjīng liáng le.",
        targetTranslation = "Tehnya sudah dingin.",
        sentenceWithBlank = "____ 已经 凉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("茶:Chá", "了。:le.", "凉:liáng", "已经:yǐjīng"),
        correctAnswer = "茶,了。",
        audioToSpeak = "茶已经凉了。"
    ),
    Exercise(
        id = "u94_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气候",
        targetPinyin = "qìhòu",
        targetTranslation = "Iklim",
        correctAnswer = "Iklim",
        audioToSpeak = "气候",
        pictureOptions = listOf(
            PictureOption("u94_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u94_s3_p1_opt1_1", "Iklim", "", R.drawable.art_weather_sunny, true),
            PictureOption("u94_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u94_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u94_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寒冷",
        targetPinyin = "hánlěng",
        targetTranslation = "Sangat dingin",
        correctAnswer = "Sangat dingin",
        audioToSpeak = "寒冷",
        pictureOptions = listOf(
            PictureOption("u94_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u94_s3_p1_opt2_1", "Sangat dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u94_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u94_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u94_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凉",
        targetPinyin = "liáng",
        targetTranslation = "Sejuk / dingin",
        correctAnswer = "Sejuk / dingin",
        audioToSpeak = "凉",
        pictureOptions = listOf(
            PictureOption("u94_s3_p1_q3_pc1_opt4", "Sejuk / dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u94_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u94_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s3_p1_m3_1", "气候", "qìhòu", "Iklim"),
            MatchPairItem("u94_s3_p1_m3_2", "寒冷", "hánlěng", "Sangat dingin"),
            MatchPairItem("u94_s3_p1_m3_3", "凉", "liáng", "Sejuk / dingin")
        )
    ),

    Exercise(
        id = "u94_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Iklim",
        sentenceWithBlank = "气候 (________)",
        targetHanzi = "气候",
        targetPinyin = "qìhòu",
        correctAnswer = "qihou",
        keyboardKeys = listOf("q", "i", "h", "o", "u", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "气候"
    ),

    Exercise(
        id = "u94_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sangat dingin",
        sentenceWithBlank = "寒冷 (________)",
        targetHanzi = "寒冷",
        targetPinyin = "hánlěng",
        correctAnswer = "hanleng",
        keyboardKeys = listOf("h", "a", "n", "l", "e", "g", "i", "o", "u", "s", "t", "m"),
        audioToSpeak = "寒冷"
    ),

    Exercise(
        id = "u94_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 气候 很 好。",
        targetPinyin = "Zhèlǐ de qìhòu hěn hǎo.",
        targetTranslation = "Iklim di sini sangat bagus.",
        correctAnswer = "Iklim di sini sangat bagus.",
        audioToSpeak = "这里的气候很好。",
        options = listOf(
            "Iklim di sini sangat bagus.",
            "Setelah hujan turun, cuaca menjadi lebih dingin.",
            "Tehnya sudah dingin.",
            "Musim dingin di wilayah utara sangat dingin."
        )
    ),

    Exercise(
        id = "u94_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "茶 已经 凉 了。",
        targetPinyin = "Chá yǐjīng liáng le.",
        targetTranslation = "Tehnya sudah dingin.",
        correctAnswer = "Tehnya sudah dingin.",
        illustrationRes = 0,
        audioToSpeak = "茶已经凉了。",
        options = listOf(
            "Tehnya sudah dingin.",
            "Di langit ada banyak awan putih.",
            "Kami mencintai alam semesta.",
            "Angin bertiup lembut melewati daun-daun."
        )
    ),

    Exercise(
        id = "u94_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Iklim di sini sangat bagus.",
        targetHanzi = "这里 的 气候 很 好。",
        targetPinyin = "Zhèlǐ de qìhòu hěn hǎo.",
        wordChips = listOf("气候:qìhòu", "这里:Zhèlǐ", "好。:hǎo.", "的:de", "很:hěn"),
        correctAnswer = "这里,的,气候,很,好。",
        illustrationRes = 0,
        audioToSpeak = "这里的气候很好。"
    ),

    Exercise(
        id = "u94_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tehnya sudah dingin.",
        targetHanzi = "茶 已经 凉 了。",
        targetPinyin = "Chá yǐjīng liáng le.",
        wordChips = listOf("凉:liáng", "了。:le.", "茶:Chá", "已经:yǐjīng"),
        correctAnswer = "茶,已经,凉,了。",
        audioToSpeak = "茶已经凉了。"
    )
)

val bab94Stage3Part2Exercises = listOf(
    Exercise(
        id = "u94_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寒冷",
        targetPinyin = "hánlěng",
        targetTranslation = "Sangat dingin",
        correctAnswer = "Sangat dingin",
        audioToSpeak = "寒冷",
        pictureOptions = listOf(
            PictureOption("u94_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u94_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u94_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u94_s3_p2_opt1_1", "Sangat dingin", "", R.drawable.art_weather_cold, true)
        )
    ),

    Exercise(
        id = "u94_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凉",
        targetPinyin = "liáng",
        targetTranslation = "Sejuk / dingin",
        correctAnswer = "Sejuk / dingin",
        audioToSpeak = "凉",
        pictureOptions = listOf(
            PictureOption("u94_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u94_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s3_p2_opt2_1", "Sejuk / dingin", "", R.drawable.art_weather_cold, true)
        )
    ),

    Exercise(
        id = "u94_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气候",
        targetPinyin = "qìhòu",
        targetTranslation = "Iklim",
        correctAnswer = "Iklim",
        audioToSpeak = "气候",
        pictureOptions = listOf(
            PictureOption("u94_s3_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u94_s3_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u94_s3_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u94_s3_p2_q3_pc1_opt1", "Iklim", "", R.drawable.art_weather_sunny, true)
        )
    ),
    Exercise(
        id = "u94_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s3_p2_m3_1", "气候", "qìhòu", "Iklim"),
            MatchPairItem("u94_s3_p2_m3_2", "寒冷", "hánlěng", "Sangat dingin"),
            MatchPairItem("u94_s3_p2_m3_3", "凉", "liáng", "Sejuk / dingin")
        )
    ),

    Exercise(
        id = "u94_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sangat dingin",
        sentenceWithBlank = "寒冷 (________)",
        targetHanzi = "寒冷",
        targetPinyin = "hánlěng",
        correctAnswer = "hanleng",
        keyboardKeys = listOf("h", "a", "n", "l", "e", "g", "i", "o", "u", "s", "t", "m"),
        audioToSpeak = "寒冷"
    ),

    Exercise(
        id = "u94_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sejuk / dingin",
        sentenceWithBlank = "凉 (________)",
        targetHanzi = "凉",
        targetPinyin = "liáng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "凉"
    ),

    Exercise(
        id = "u94_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北方 的 冬天 非常 寒冷。",
        targetPinyin = "Běifāng de dōngtiān fēicháng hánlěng.",
        targetTranslation = "Musim dingin di wilayah utara sangat dingin.",
        correctAnswer = "Musim dingin di wilayah utara sangat dingin.",
        audioToSpeak = "北方的冬天非常寒冷。",
        options = listOf(
            "Musim dingin di wilayah utara sangat dingin.",
            "Iklim di sini sangat bagus.",
            "Tehnya sudah dingin.",
            "Angin malam hari agak sejuk."
        )
    ),

    Exercise(
        id = "u94_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 的 风 有点儿 凉。",
        targetPinyin = "Wǎnshang de fēng yǒudiǎnr liáng.",
        targetTranslation = "Angin malam hari agak sejuk.",
        correctAnswer = "Angin malam hari agak sejuk.",
        illustrationRes = 0,
        audioToSpeak = "晚上的风有点儿凉。",
        options = listOf(
            "Angin malam hari agak sejuk.",
            "Kami mencintai alam semesta.",
            "Angin bertiup lembut melewati daun-daun.",
            "Pemandangan alam semesta sungguh indah!"
        )
    ),

    Exercise(
        id = "u94_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin di wilayah utara sangat dingin.",
        targetHanzi = "北方 的 冬天 非常 寒冷。",
        targetPinyin = "Běifāng de dōngtiān fēicháng hánlěng.",
        wordChips = listOf("北方:Běifāng", "的:de", "冬天:dōngtiān", "非常:fēicháng", "寒冷。:hánlěng."),
        correctAnswer = "北方,的,冬天,非常,寒冷。",
        illustrationRes = 0,
        audioToSpeak = "北方的冬天非常寒冷。"
    ),

    Exercise(
        id = "u94_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin malam hari agak sejuk.",
        targetHanzi = "晚上 的 风 有点儿 凉。",
        targetPinyin = "Wǎnshang de fēng yǒudiǎnr liáng.",
        wordChips = listOf("的:de", "风:fēng", "有点儿:yǒudiǎnr", "晚上:Wǎnshang", "凉。:liáng."),
        correctAnswer = "晚上,的,风,有点儿,凉。",
        audioToSpeak = "晚上的风有点儿凉。"
    )
)
