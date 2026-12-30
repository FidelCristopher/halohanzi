package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage3Part1Exercises = listOf(
    Exercise(
        id = "u83_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "长城非常著名。",
        targetPinyin = "Chángchéng fēicháng zhùmíng.",
        targetTranslation = "Tembok Besar sangat terkenal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("长城:Chángchéng", "非常:fēicháng", "著名。:zhùmíng."),
        correctAnswer = "长城,非常,著名。",
        audioToSpeak = "长城非常著名。"
    ),
    Exercise(
        id = "u83_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有很多景点。",
        targetPinyin = "Zhèlǐ yǒu hěnduō jǐngdiǎn.",
        targetTranslation = "Di sini ada banyak objek wisata.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "这里:Zhèlǐ", "景点。:jǐngdiǎn.", "很多:hěnduō"),
        correctAnswer = "这里,有,很多,景点。",
        audioToSpeak = "这里有很多景点。"
    ),
    Exercise(
        id = "u83_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "长城非常著名。",
        targetPinyin = "Chángchéng fēicháng zhùmíng.",
        targetTranslation = "Tembok Besar sangat terkenal.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("长城:Chángchéng", "著名。:zhùmíng.", "非常:fēicháng", "有:yǒu"),
        correctAnswer = "长城,著名。",
        audioToSpeak = "长城非常著名。"
    ),
    Exercise(
        id = "u83_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有很多景点。",
        targetPinyin = "Zhèlǐ yǒu hěnduō jǐngdiǎn.",
        targetTranslation = "Di sini ada banyak objek wisata.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "景点。:jǐngdiǎn.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "这里,景点。",
        audioToSpeak = "这里有很多景点。"
    ),
    Exercise(
        id = "u83_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景点",
        targetPinyin = "jǐngdiǎn",
        targetTranslation = "Objek wisata",
        correctAnswer = "Objek wisata",
        audioToSpeak = "景点",
        pictureOptions = listOf(
            PictureOption("u83_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u83_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u83_s3_p1_opt1_1", "Objek wisata", "", R.drawable.art_time_clock, true),
            PictureOption("u83_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u83_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景区",
        targetPinyin = "jǐngqū",
        targetTranslation = "Kawasan wisata",
        correctAnswer = "Kawasan wisata",
        audioToSpeak = "景区",
        pictureOptions = listOf(
            PictureOption("u83_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u83_s3_p1_opt2_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s3_p1_opt2_1", "Kawasan wisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u83_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u83_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "著名",
        targetPinyin = "zhùmíng",
        targetTranslation = "Terkenal / tersohor",
        correctAnswer = "Terkenal / tersohor",
        audioToSpeak = "著名",
        pictureOptions = listOf(
            PictureOption("u83_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u83_s3_p1_q3_pc1_opt4", "Terkenal / tersohor", "", R.drawable.art_eval_trophy, true),
            PictureOption("u83_s3_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u83_s3_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u83_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s3_p1_m3_1", "景点", "jǐngdiǎn", "Objek wisata"),
            MatchPairItem("u83_s3_p1_m3_2", "景区", "jǐngqū", "Kawasan wisata"),
            MatchPairItem("u83_s3_p1_m3_3", "著名", "zhùmíng", "Terkenal / tersohor")
        )
    ),

    Exercise(
        id = "u83_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Objek wisata",
        sentenceWithBlank = "景点 (________)",
        targetHanzi = "景点",
        targetPinyin = "jǐngdiǎn",
        correctAnswer = "jingdian",
        keyboardKeys = listOf("j", "i", "n", "g", "d", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "景点"
    ),

    Exercise(
        id = "u83_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kawasan wisata",
        sentenceWithBlank = "景区 (________)",
        targetHanzi = "景区",
        targetPinyin = "jǐngqū",
        correctAnswer = "jingqu",
        keyboardKeys = listOf("j", "i", "n", "g", "q", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "景区"
    ),

    Exercise(
        id = "u83_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长城 非常 著名。",
        targetPinyin = "Chángchéng fēicháng zhùmíng.",
        targetTranslation = "Tembok Besar sangat terkenal.",
        correctAnswer = "Tembok Besar sangat terkenal.",
        audioToSpeak = "长城非常著名。",
        options = listOf(
            "Tembok Besar sangat terkenal.",
            "Pemandu wisata menceritakan banyak kisah kepada kami.",
            "Di sini ada banyak objek wisata.",
            "Di kawasan wisata saat hari libur orangnya sangat ramai."
        )
    ),

    Exercise(
        id = "u83_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 有 很多 景点。",
        targetPinyin = "Zhèlǐ yǒu hěnduō jǐngdiǎn.",
        targetTranslation = "Di sini ada banyak objek wisata.",
        correctAnswer = "Di sini ada banyak objek wisata.",
        illustrationRes = 0,
        audioToSpeak = "这里有很多景点。",
        options = listOf(
            "Di sini ada banyak objek wisata.",
            "Pemandangan di sini sungguh indah!",
            "Panorama musim gugur sangat cantik.",
            "Di puncak gunung bisa melihat banyak pemandangan indah."
        )
    ),

    Exercise(
        id = "u83_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tembok Besar sangat terkenal.",
        targetHanzi = "长城 非常 著名。",
        targetPinyin = "Chángchéng fēicháng zhùmíng.",
        wordChips = listOf("长城:Chángchéng", "非常:fēicháng", "著名。:zhùmíng."),
        correctAnswer = "长城,非常,著名。",
        illustrationRes = 0,
        audioToSpeak = "长城非常著名。"
    ),

    Exercise(
        id = "u83_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini ada banyak objek wisata.",
        targetHanzi = "这里 有 很多 景点。",
        targetPinyin = "Zhèlǐ yǒu hěnduō jǐngdiǎn.",
        wordChips = listOf("有:yǒu", "这里:Zhèlǐ", "景点。:jǐngdiǎn.", "很多:hěnduō"),
        correctAnswer = "这里,有,很多,景点。",
        audioToSpeak = "这里有很多景点。"
    )
)

val bab83Stage3Part2Exercises = listOf(
    Exercise(
        id = "u83_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景区",
        targetPinyin = "jǐngqū",
        targetTranslation = "Kawasan wisata",
        correctAnswer = "Kawasan wisata",
        audioToSpeak = "景区",
        pictureOptions = listOf(
            PictureOption("u83_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u83_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u83_s3_p2_opt1_1", "Kawasan wisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u83_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u83_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "著名",
        targetPinyin = "zhùmíng",
        targetTranslation = "Terkenal / tersohor",
        correctAnswer = "Terkenal / tersohor",
        audioToSpeak = "著名",
        pictureOptions = listOf(
            PictureOption("u83_s3_p2_opt2_1", "Terkenal / tersohor", "", R.drawable.art_eval_trophy, true),
            PictureOption("u83_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u83_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u83_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u83_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景点",
        targetPinyin = "jǐngdiǎn",
        targetTranslation = "Objek wisata",
        correctAnswer = "Objek wisata",
        audioToSpeak = "景点",
        pictureOptions = listOf(
            PictureOption("u83_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u83_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u83_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u83_s3_p2_q3_pc1_opt2", "Objek wisata", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u83_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s3_p2_m3_1", "景点", "jǐngdiǎn", "Objek wisata"),
            MatchPairItem("u83_s3_p2_m3_2", "景区", "jǐngqū", "Kawasan wisata"),
            MatchPairItem("u83_s3_p2_m3_3", "著名", "zhùmíng", "Terkenal / tersohor")
        )
    ),

    Exercise(
        id = "u83_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kawasan wisata",
        sentenceWithBlank = "景区 (________)",
        targetHanzi = "景区",
        targetPinyin = "jǐngqū",
        correctAnswer = "jingqu",
        keyboardKeys = listOf("j", "i", "n", "g", "q", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "景区"
    ),

    Exercise(
        id = "u83_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terkenal / tersohor",
        sentenceWithBlank = "著名 (________)",
        targetHanzi = "著名",
        targetPinyin = "zhùmíng",
        correctAnswer = "zhuming",
        keyboardKeys = listOf("z", "h", "u", "m", "i", "n", "g", "a", "e", "o", "s", "t"),
        audioToSpeak = "著名"
    ),

    Exercise(
        id = "u83_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "假日 的 景区 里 人 很多。",
        targetPinyin = "Jiàrì de jǐngqū lǐ rén hěnduō.",
        targetTranslation = "Di kawasan wisata saat hari libur orangnya sangat ramai.",
        correctAnswer = "Di kawasan wisata saat hari libur orangnya sangat ramai.",
        audioToSpeak = "假日的景区里人很多。",
        options = listOf(
            "Di kawasan wisata saat hari libur orangnya sangat ramai.",
            "Tembok Besar sangat terkenal.",
            "Di sini ada banyak objek wisata.",
            "Beijing memiliki banyak objek wisata yang terkenal."
        )
    ),

    Exercise(
        id = "u83_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "北京 有 很多 著名 旅游 景点。",
        targetPinyin = "Běijīng yǒu hěnduō zhùmíng lǚyóu jǐngdiǎn.",
        targetTranslation = "Beijing memiliki banyak objek wisata yang terkenal.",
        correctAnswer = "Beijing memiliki banyak objek wisata yang terkenal.",
        illustrationRes = 0,
        audioToSpeak = "北京有很多著名旅游景点。",
        options = listOf(
            "Beijing memiliki banyak objek wisata yang terkenal.",
            "Panorama musim gugur sangat cantik.",
            "Di puncak gunung bisa melihat banyak pemandangan indah.",
            "Saya suka naik kereta sambil melihat pemandangan luar jendela."
        )
    ),

    Exercise(
        id = "u83_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kawasan wisata saat hari libur orangnya sangat ramai.",
        targetHanzi = "假日 的 景区 里 人 很多。",
        targetPinyin = "Jiàrì de jǐngqū lǐ rén hěnduō.",
        wordChips = listOf("人:rén", "很多。:hěnduō.", "里:lǐ", "景区:jǐngqū", "的:de", "假日:Jiàrì"),
        correctAnswer = "假日,的,景区,里,人,很多。",
        illustrationRes = 0,
        audioToSpeak = "假日的景区里人很多。"
    ),

    Exercise(
        id = "u83_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beijing memiliki banyak objek wisata yang terkenal.",
        targetHanzi = "北京 有 很多 著名 旅游 景点。",
        targetPinyin = "Běijīng yǒu hěnduō zhùmíng lǚyóu jǐngdiǎn.",
        wordChips = listOf("旅游:lǚyóu", "北京:Běijīng", "很多:hěnduō", "著名:zhùmíng", "景点。:jǐngdiǎn.", "有:yǒu"),
        correctAnswer = "北京,有,很多,著名,旅游,景点。",
        audioToSpeak = "北京有很多著名旅游景点。"
    )
)
