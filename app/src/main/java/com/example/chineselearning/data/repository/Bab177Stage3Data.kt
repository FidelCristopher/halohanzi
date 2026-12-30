package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage3Part1Exercises = listOf(
    Exercise(
        id = "u177_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气开始好转了。",
        targetPinyin = "Tiānqì kāishǐ hǎozhuǎn le.",
        targetTranslation = "Cuaca mulai membaik.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "好转:hǎozhuǎn", "天气:Tiānqì", "开始:kāishǐ"),
        correctAnswer = "天气,开始,好转,了。",
        audioToSpeak = "天气开始好转了。"
    ),
    Exercise(
        id = "u177_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在形势很好。",
        targetPinyin = "Xiànzài xíngshì hěn hǎo.",
        targetTranslation = "Situasi sekarang sangat baik.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("形势:xíngshì", "很:hěn", "好。:hǎo.", "现在:Xiànzài"),
        correctAnswer = "现在,形势,很,好。",
        audioToSpeak = "现在形势很好。"
    ),
    Exercise(
        id = "u177_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气开始好转了。",
        targetPinyin = "Tiānqì kāishǐ hǎozhuǎn le.",
        targetTranslation = "Cuaca mulai membaik.",
        sentenceWithBlank = "____ 开始 好转 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "了。:le.", "好转:hǎozhuǎn", "开始:kāishǐ"),
        correctAnswer = "天气,了。",
        audioToSpeak = "天气开始好转了。"
    ),
    Exercise(
        id = "u177_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在形势很好。",
        targetPinyin = "Xiànzài xíngshì hěn hǎo.",
        targetTranslation = "Situasi sekarang sangat baik.",
        sentenceWithBlank = "____ 形势 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "好。:hǎo.", "形势:xíngshì", "很:hěn"),
        correctAnswer = "现在,好。",
        audioToSpeak = "现在形势很好。"
    ),
    Exercise(
        id = "u177_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趋势",
        targetPinyin = "qūshì",
        targetTranslation = "tren, kecenderungan",
        correctAnswer = "tren, kecenderungan",
        audioToSpeak = "趋势",
        pictureOptions = listOf(
            PictureOption("u177_s3_p1_opt1_1", "tren, kecenderungan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u177_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u177_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u177_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u177_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形势",
        targetPinyin = "xíngshì",
        targetTranslation = "situasi, keadaan",
        correctAnswer = "situasi, keadaan",
        audioToSpeak = "形势",
        pictureOptions = listOf(
            PictureOption("u177_s3_p1_opt2_1", "situasi, keadaan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u177_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u177_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u177_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u177_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好转",
        targetPinyin = "hǎozhuǎn",
        targetTranslation = "membaik, berangsur baik",
        correctAnswer = "membaik, berangsur baik",
        audioToSpeak = "好转",
        pictureOptions = listOf(
            PictureOption("u177_s3_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s3_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u177_s3_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u177_s3_p1_q3_pc1_opt3", "membaik, berangsur baik", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u177_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s3_p1_m3_1", "趋势", "qūshì", "tren, kecenderungan"),
            MatchPairItem("u177_s3_p1_m3_2", "形势", "xíngshì", "situasi, keadaan"),
            MatchPairItem("u177_s3_p1_m3_3", "好转", "hǎozhuǎn", "membaik, berangsur baik")
        )
    ),

    Exercise(
        id = "u177_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tren, kecenderungan",
        sentenceWithBlank = "趋势 (________)",
        targetHanzi = "趋势",
        targetPinyin = "qūshì",
        correctAnswer = "qushi",
        keyboardKeys = listOf("q", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "趋势"
    ),

    Exercise(
        id = "u177_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situasi, keadaan",
        sentenceWithBlank = "形势 (________)",
        targetHanzi = "形势",
        targetPinyin = "xíngshì",
        correctAnswer = "xingshi",
        keyboardKeys = listOf("x", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "形势"
    ),

    Exercise(
        id = "u177_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 开始 好转 了。",
        targetPinyin = "Tiānqì kāishǐ hǎozhuǎn le.",
        targetTranslation = "Cuaca mulai membaik.",
        correctAnswer = "Cuaca mulai membaik.",
        audioToSpeak = "天气开始好转了。",
        options = listOf(
            "Cuaca mulai membaik.",
            "Harga rumah di sini terus meningkat.",
            "Situasi sekarang sangat baik.",
            "Ini adalah tren baru di masa depan."
        )
    ),

    Exercise(
        id = "u177_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 形势 很 好。",
        targetPinyin = "Xiànzài xíngshì hěn hǎo.",
        targetTranslation = "Situasi sekarang sangat baik.",
        correctAnswer = "Situasi sekarang sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "现在形势很好。",
        options = listOf(
            "Situasi sekarang sangat baik.",
            "Perusahaan meneliti dan mengembangkan produk baru.",
            "Sekolah melaksanakan kegiatan baru.",
            "Pabrik ini khusus mengolah buah-buahan."
        )
    ),

    Exercise(
        id = "u177_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca mulai membaik.",
        targetHanzi = "天气 开始 好转 了。",
        targetPinyin = "Tiānqì kāishǐ hǎozhuǎn le.",
        wordChips = listOf("了。:le.", "好转:hǎozhuǎn", "天气:Tiānqì", "开始:kāishǐ"),
        correctAnswer = "天气,开始,好转,了。",
        illustrationRes = 0,
        audioToSpeak = "天气开始好转了。"
    ),

    Exercise(
        id = "u177_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Situasi sekarang sangat baik.",
        targetHanzi = "现在 形势 很 好。",
        targetPinyin = "Xiànzài xíngshì hěn hǎo.",
        wordChips = listOf("形势:xíngshì", "很:hěn", "好。:hǎo.", "现在:Xiànzài"),
        correctAnswer = "现在,形势,很,好。",
        audioToSpeak = "现在形势很好。"
    )
)

val bab177Stage3Part2Exercises = listOf(
    Exercise(
        id = "u177_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形势",
        targetPinyin = "xíngshì",
        targetTranslation = "situasi, keadaan",
        correctAnswer = "situasi, keadaan",
        audioToSpeak = "形势",
        pictureOptions = listOf(
            PictureOption("u177_s3_p2_opt1_1", "situasi, keadaan", "", R.drawable.art_edu_study, true),
            PictureOption("u177_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u177_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u177_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u177_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好转",
        targetPinyin = "hǎozhuǎn",
        targetTranslation = "membaik, berangsur baik",
        correctAnswer = "membaik, berangsur baik",
        audioToSpeak = "好转",
        pictureOptions = listOf(
            PictureOption("u177_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u177_s3_p2_opt2_1", "membaik, berangsur baik", "", R.drawable.art_digi_internet, true),
            PictureOption("u177_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u177_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趋势",
        targetPinyin = "qūshì",
        targetTranslation = "tren, kecenderungan",
        correctAnswer = "tren, kecenderungan",
        audioToSpeak = "趋势",
        pictureOptions = listOf(
            PictureOption("u177_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u177_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u177_s3_p2_q3_pc1_opt2", "tren, kecenderungan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u177_s3_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u177_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s3_p2_m3_1", "趋势", "qūshì", "tren, kecenderungan"),
            MatchPairItem("u177_s3_p2_m3_2", "形势", "xíngshì", "situasi, keadaan"),
            MatchPairItem("u177_s3_p2_m3_3", "好转", "hǎozhuǎn", "membaik, berangsur baik")
        )
    ),

    Exercise(
        id = "u177_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situasi, keadaan",
        sentenceWithBlank = "形势 (________)",
        targetHanzi = "形势",
        targetPinyin = "xíngshì",
        correctAnswer = "xingshi",
        keyboardKeys = listOf("x", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "形势"
    ),

    Exercise(
        id = "u177_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaik, berangsur baik",
        sentenceWithBlank = "好转 (________)",
        targetHanzi = "好转",
        targetPinyin = "hǎozhuǎn",
        correctAnswer = "haozhuan",
        keyboardKeys = listOf("h", "a", "o", "z", "u", "n", "e", "i", "g", "s", "t", "l"),
        audioToSpeak = "好转"
    ),

    Exercise(
        id = "u177_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 未来 的 新 趋势。",
        targetPinyin = "Zhè shì wèilái de xīn qūshì.",
        targetTranslation = "Ini adalah tren baru di masa depan.",
        correctAnswer = "Ini adalah tren baru di masa depan.",
        audioToSpeak = "这是未来的新趋势。",
        options = listOf(
            "Ini adalah tren baru di masa depan.",
            "Cuaca mulai membaik.",
            "Situasi sekarang sangat baik.",
            "Kesehatan kakek sudah membaik."
        )
    ),

    Exercise(
        id = "u177_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 的 身体 已经 好转 了。",
        targetPinyin = "Yéye de shēntǐ yǐjīng hǎozhuǎn le.",
        targetTranslation = "Kesehatan kakek sudah membaik.",
        correctAnswer = "Kesehatan kakek sudah membaik.",
        illustrationRes = 0,
        audioToSpeak = "爷爷的身体已经好转了。",
        options = listOf(
            "Kesehatan kakek sudah membaik.",
            "Sekolah melaksanakan kegiatan baru.",
            "Pabrik ini khusus mengolah buah-buahan.",
            "Mereka sedang mengembangkan sebuah ponsel baru."
        )
    ),

    Exercise(
        id = "u177_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah tren baru di masa depan.",
        targetHanzi = "这 是 未来 的 新 趋势。",
        targetPinyin = "Zhè shì wèilái de xīn qūshì.",
        wordChips = listOf("趋势。:qūshì.", "这:Zhè", "的:de", "是:shì", "新:xīn", "未来:wèilái"),
        correctAnswer = "这,是,未来,的,新,趋势。",
        illustrationRes = 0,
        audioToSpeak = "这是未来的新趋势。"
    ),

    Exercise(
        id = "u177_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesehatan kakek sudah membaik.",
        targetHanzi = "爷爷 的 身体 已经 好转 了。",
        targetPinyin = "Yéye de shēntǐ yǐjīng hǎozhuǎn le.",
        wordChips = listOf("身体:shēntǐ", "爷爷:Yéye", "已经:yǐjīng", "好转:hǎozhuǎn", "的:de", "了。:le."),
        correctAnswer = "爷爷,的,身体,已经,好转,了。",
        audioToSpeak = "爷爷的身体已经好转了。"
    )
)
