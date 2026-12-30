package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage2Part1Exercises = listOf(
    Exercise(
        id = "u83_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很喜欢旅行。",
        targetPinyin = "Wǒ hěn xǐhuan lǚxíng.",
        targetTranslation = "Saya sangat suka berwisata.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("旅行。:lǚxíng.", "喜欢:xǐhuan", "很:hěn", "我:Wǒ"),
        correctAnswer = "我,很,喜欢,旅行。",
        audioToSpeak = "我很喜欢旅行。"
    ),
    Exercise(
        id = "u83_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是一位导游。",
        targetPinyin = "Tā shì yíwèi dǎoyóu.",
        targetTranslation = "Dia adalah seorang pemandu wisata.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("她:Tā", "导游。:dǎoyóu.", "是:shì", "一位:yíwèi"),
        correctAnswer = "她,是,一位,导游。",
        audioToSpeak = "她是一位导游。"
    ),
    Exercise(
        id = "u83_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很喜欢旅行。",
        targetPinyin = "Wǒ hěn xǐhuan lǚxíng.",
        targetTranslation = "Saya sangat suka berwisata.",
        sentenceWithBlank = "____ 很 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "旅行。:lǚxíng.", "喜欢:xǐhuan", "很:hěn"),
        correctAnswer = "我,旅行。",
        audioToSpeak = "我很喜欢旅行。"
    ),
    Exercise(
        id = "u83_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是一位导游。",
        targetPinyin = "Tā shì yíwèi dǎoyóu.",
        targetTranslation = "Dia adalah seorang pemandu wisata.",
        sentenceWithBlank = "____ 是 一位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "导游。:dǎoyóu.", "是:shì", "一位:yíwèi"),
        correctAnswer = "她,导游。",
        audioToSpeak = "她是一位导游。"
    ),
    Exercise(
        id = "u83_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅行",
        targetPinyin = "lǚxíng",
        targetTranslation = "Bepergian / berwisata",
        correctAnswer = "Bepergian / berwisata",
        audioToSpeak = "旅行",
        pictureOptions = listOf(
            PictureOption("u83_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u83_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u83_s2_p1_opt1_1", "Bepergian / berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u83_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u83_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "度假",
        targetPinyin = "dùjià",
        targetTranslation = "Berlibur",
        correctAnswer = "Berlibur",
        audioToSpeak = "度假",
        pictureOptions = listOf(
            PictureOption("u83_s2_p1_opt2_1", "Berlibur", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u83_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u83_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u83_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u83_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导游",
        targetPinyin = "dǎoyóu",
        targetTranslation = "Pemandu wisata",
        correctAnswer = "Pemandu wisata",
        audioToSpeak = "导游",
        pictureOptions = listOf(
            PictureOption("u83_s2_p1_q3_pc1_opt4", "Pemandu wisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u83_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u83_s2_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u83_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u83_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s2_p1_m3_1", "旅行", "lǚxíng", "Bepergian / berwisata"),
            MatchPairItem("u83_s2_p1_m3_2", "度假", "dùjià", "Berlibur"),
            MatchPairItem("u83_s2_p1_m3_3", "导游", "dǎoyóu", "Pemandu wisata")
        )
    ),

    Exercise(
        id = "u83_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bepergian / berwisata",
        sentenceWithBlank = "旅行 (________)",
        targetHanzi = "旅行",
        targetPinyin = "lǚxíng",
        correctAnswer = "luxing",
        keyboardKeys = listOf("l", "u", "x", "i", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "旅行"
    ),

    Exercise(
        id = "u83_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berlibur",
        sentenceWithBlank = "度假 (________)",
        targetHanzi = "度假",
        targetPinyin = "dùjià",
        correctAnswer = "dujia",
        keyboardKeys = listOf("d", "u", "j", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "度假"
    ),

    Exercise(
        id = "u83_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 旅行。",
        targetPinyin = "Wǒ hěn xǐhuan lǚxíng.",
        targetTranslation = "Saya sangat suka berwisata.",
        correctAnswer = "Saya sangat suka berwisata.",
        audioToSpeak = "我很喜欢旅行。",
        options = listOf(
            "Saya sangat suka berwisata.",
            "Kami berencana pergi berlibur ke pantai.",
            "Pemandu wisata menceritakan banyak kisah kepada kami.",
            "Tembok Besar sangat terkenal."
        )
    ),

    Exercise(
        id = "u83_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 是 一位 导游。",
        targetPinyin = "Tā shì yíwèi dǎoyóu.",
        targetTranslation = "Dia adalah seorang pemandu wisata.",
        correctAnswer = "Dia adalah seorang pemandu wisata.",
        illustrationRes = 0,
        audioToSpeak = "她是一位导游。",
        options = listOf(
            "Dia adalah seorang pemandu wisata.",
            "Di sini ada banyak objek wisata.",
            "Di kawasan wisata saat hari libur orangnya sangat ramai.",
            "Beijing memiliki banyak objek wisata yang terkenal."
        )
    ),

    Exercise(
        id = "u83_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat suka berwisata.",
        targetHanzi = "我 很 喜欢 旅行。",
        targetPinyin = "Wǒ hěn xǐhuan lǚxíng.",
        wordChips = listOf("旅行。:lǚxíng.", "喜欢:xǐhuan", "很:hěn", "我:Wǒ"),
        correctAnswer = "我,很,喜欢,旅行。",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢旅行。"
    ),

    Exercise(
        id = "u83_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah seorang pemandu wisata.",
        targetHanzi = "她 是 一位 导游。",
        targetPinyin = "Tā shì yíwèi dǎoyóu.",
        wordChips = listOf("她:Tā", "导游。:dǎoyóu.", "是:shì", "一位:yíwèi"),
        correctAnswer = "她,是,一位,导游。",
        audioToSpeak = "她是一位导游。"
    )
)

val bab83Stage2Part2Exercises = listOf(
    Exercise(
        id = "u83_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "度假",
        targetPinyin = "dùjià",
        targetTranslation = "Berlibur",
        correctAnswer = "Berlibur",
        audioToSpeak = "度假",
        pictureOptions = listOf(
            PictureOption("u83_s2_p2_opt1_1", "Berlibur", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u83_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u83_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u83_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导游",
        targetPinyin = "dǎoyóu",
        targetTranslation = "Pemandu wisata",
        correctAnswer = "Pemandu wisata",
        audioToSpeak = "导游",
        pictureOptions = listOf(
            PictureOption("u83_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u83_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u83_s2_p2_opt2_1", "Pemandu wisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u83_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u83_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅行",
        targetPinyin = "lǚxíng",
        targetTranslation = "Bepergian / berwisata",
        correctAnswer = "Bepergian / berwisata",
        audioToSpeak = "旅行",
        pictureOptions = listOf(
            PictureOption("u83_s2_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u83_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u83_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u83_s2_p2_q3_pc1_opt1", "Bepergian / berwisata", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u83_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s2_p2_m3_1", "旅行", "lǚxíng", "Bepergian / berwisata"),
            MatchPairItem("u83_s2_p2_m3_2", "度假", "dùjià", "Berlibur"),
            MatchPairItem("u83_s2_p2_m3_3", "导游", "dǎoyóu", "Pemandu wisata")
        )
    ),

    Exercise(
        id = "u83_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berlibur",
        sentenceWithBlank = "度假 (________)",
        targetHanzi = "度假",
        targetPinyin = "dùjià",
        correctAnswer = "dujia",
        keyboardKeys = listOf("d", "u", "j", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "度假"
    ),

    Exercise(
        id = "u83_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemandu wisata",
        sentenceWithBlank = "导游 (________)",
        targetHanzi = "导游",
        targetPinyin = "dǎoyóu",
        correctAnswer = "daoyou",
        keyboardKeys = listOf("d", "a", "o", "y", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "导游"
    ),

    Exercise(
        id = "u83_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 打算 去 海边 度假。",
        targetPinyin = "Wǒmen dǎsuàn qù hǎibiān dùjià.",
        targetTranslation = "Kami berencana pergi berlibur ke pantai.",
        correctAnswer = "Kami berencana pergi berlibur ke pantai.",
        audioToSpeak = "我们打算去海边度假。",
        options = listOf(
            "Kami berencana pergi berlibur ke pantai.",
            "Pemandu wisata menceritakan banyak kisah kepada kami.",
            "Tembok Besar sangat terkenal.",
            "Di sini ada banyak objek wisata."
        )
    ),

    Exercise(
        id = "u83_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "导游 给 我们 介绍了 很多 故事。",
        targetPinyin = "Dǎoyóu gěi wǒmen jièshàole hěnduō gùshi.",
        targetTranslation = "Pemandu wisata menceritakan banyak kisah kepada kami.",
        correctAnswer = "Pemandu wisata menceritakan banyak kisah kepada kami.",
        illustrationRes = 0,
        audioToSpeak = "导游给我们介绍了很多故事。",
        options = listOf(
            "Pemandu wisata menceritakan banyak kisah kepada kami.",
            "Di kawasan wisata saat hari libur orangnya sangat ramai.",
            "Beijing memiliki banyak objek wisata yang terkenal.",
            "Pemandangan di sini sungguh indah!"
        )
    ),

    Exercise(
        id = "u83_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berencana pergi berlibur ke pantai.",
        targetHanzi = "我们 打算 去 海边 度假。",
        targetPinyin = "Wǒmen dǎsuàn qù hǎibiān dùjià.",
        wordChips = listOf("我们:Wǒmen", "去:qù", "度假。:dùjià.", "打算:dǎsuàn", "海边:hǎibiān"),
        correctAnswer = "我们,打算,去,海边,度假。",
        illustrationRes = 0,
        audioToSpeak = "我们打算去海边度假。"
    ),

    Exercise(
        id = "u83_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandu wisata menceritakan banyak kisah kepada kami.",
        targetHanzi = "导游 给 我们 介绍了 很多 故事。",
        targetPinyin = "Dǎoyóu gěi wǒmen jièshàole hěnduō gùshi.",
        wordChips = listOf("介绍了:jièshàole", "导游:Dǎoyóu", "很多:hěnduō", "我们:wǒmen", "给:gěi", "故事。:gùshi."),
        correctAnswer = "导游,给,我们,介绍了,很多,故事。",
        audioToSpeak = "导游给我们介绍了很多故事。"
    )
)
