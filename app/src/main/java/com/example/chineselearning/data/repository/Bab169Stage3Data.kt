package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage3Part1Exercises = listOf(
    Exercise(
        id = "u169_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要改进方法。",
        targetPinyin = "Wǒmen yào gǎijìn fāngfǎ.",
        targetTranslation = "Kita harus menyempurnakan metode.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("改进:gǎijìn", "我们:Wǒmen", "方法。:fāngfǎ.", "要:yào"),
        correctAnswer = "我们,要,改进,方法。",
        audioToSpeak = "我们要改进方法。"
    ),
    Exercise(
        id = "u169_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里环境改善了。",
        targetPinyin = "Zhèlǐ huánjìng gǎishàn le.",
        targetTranslation = "Lingkungan di sini sudah membaik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "这里:Zhèlǐ", "环境:huánjìng", "改善:gǎishàn"),
        correctAnswer = "这里,环境,改善,了。",
        audioToSpeak = "这里环境改善了。"
    ),
    Exercise(
        id = "u169_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要改进方法。",
        targetPinyin = "Wǒmen yào gǎijìn fāngfǎ.",
        targetTranslation = "Kita harus menyempurnakan metode.",
        sentenceWithBlank = "____ 要 改进 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "方法。:fāngfǎ.", "改进:gǎijìn", "要:yào"),
        correctAnswer = "我们,方法。",
        audioToSpeak = "我们要改进方法。"
    ),
    Exercise(
        id = "u169_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里环境改善了。",
        targetPinyin = "Zhèlǐ huánjìng gǎishàn le.",
        targetTranslation = "Lingkungan di sini sudah membaik.",
        sentenceWithBlank = "____ 环境 改善 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "了。:le.", "环境:huánjìng", "改善:gǎishàn"),
        correctAnswer = "这里,了。",
        audioToSpeak = "这里环境改善了。"
    ),
    Exercise(
        id = "u169_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改革",
        targetPinyin = "gǎigé",
        targetTranslation = "Reformasi / pembaruan",
        correctAnswer = "Reformasi / pembaruan",
        audioToSpeak = "改革",
        pictureOptions = listOf(
            PictureOption("u169_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u169_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u169_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u169_s3_p1_opt1_1", "Reformasi / pembaruan", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u169_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改进",
        targetPinyin = "gǎijìn",
        targetTranslation = "Menyempurnakan",
        correctAnswer = "Menyempurnakan",
        audioToSpeak = "改进",
        pictureOptions = listOf(
            PictureOption("u169_s3_p1_opt2_1", "Menyempurnakan", "", R.drawable.art_pos_in, true),
            PictureOption("u169_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u169_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u169_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u169_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改善",
        targetPinyin = "gǎishàn",
        targetTranslation = "Memperbaiki kondisi",
        correctAnswer = "Memperbaiki kondisi",
        audioToSpeak = "改善",
        pictureOptions = listOf(
            PictureOption("u169_s3_p1_q3_pc1_opt1", "Memperbaiki kondisi", "", R.drawable.art_digi_internet, true),
            PictureOption("u169_s3_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u169_s3_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u169_s3_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u169_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s3_p1_m3_1", "改革", "gǎigé", "Reformasi / pembaruan"),
            MatchPairItem("u169_s3_p1_m3_2", "改进", "gǎijìn", "Menyempurnakan"),
            MatchPairItem("u169_s3_p1_m3_3", "改善", "gǎishàn", "Memperbaiki kondisi")
        )
    ),

    Exercise(
        id = "u169_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Reformasi / pembaruan",
        sentenceWithBlank = "改革 (________)",
        targetHanzi = "改革",
        targetPinyin = "gǎigé",
        correctAnswer = "gaige",
        keyboardKeys = listOf("g", "a", "i", "e", "o", "u", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "改革"
    ),

    Exercise(
        id = "u169_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyempurnakan",
        sentenceWithBlank = "改进 (________)",
        targetHanzi = "改进",
        targetPinyin = "gǎijìn",
        correctAnswer = "gaijin",
        keyboardKeys = listOf("g", "a", "i", "j", "n", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "改进"
    ),

    Exercise(
        id = "u169_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 改进 方法。",
        targetPinyin = "Wǒmen yào gǎijìn fāngfǎ.",
        targetTranslation = "Kita harus menyempurnakan metode.",
        correctAnswer = "Kita harus menyempurnakan metode.",
        audioToSpeak = "我们要改进方法。",
        options = listOf(
            "Kita harus menyempurnakan metode.",
            "Sekarang kehidupan rakyat semakin baik.",
            "Lingkungan di sini sudah membaik.",
            "Sekolah memulai reformasi pendidikan yang baru."
        )
    ),

    Exercise(
        id = "u169_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 环境 改善 了。",
        targetPinyin = "Zhèlǐ huánjìng gǎishàn le.",
        targetTranslation = "Lingkungan di sini sudah membaik.",
        correctAnswer = "Lingkungan di sini sudah membaik.",
        illustrationRes = 0,
        audioToSpeak = "这里环境改善了。",
        options = listOf(
            "Lingkungan di sini sudah membaik.",
            "Silakan betulkan kesalahan ini.",
            "Saya mau merevisi pekerjaan rumah.",
            "Jika tahu salah harus segera dibetulkan."
        )
    ),

    Exercise(
        id = "u169_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menyempurnakan metode.",
        targetHanzi = "我们 要 改进 方法。",
        targetPinyin = "Wǒmen yào gǎijìn fāngfǎ.",
        wordChips = listOf("改进:gǎijìn", "我们:Wǒmen", "方法。:fāngfǎ.", "要:yào"),
        correctAnswer = "我们,要,改进,方法。",
        illustrationRes = 0,
        audioToSpeak = "我们要改进方法。"
    ),

    Exercise(
        id = "u169_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lingkungan di sini sudah membaik.",
        targetHanzi = "这里 环境 改善 了。",
        targetPinyin = "Zhèlǐ huánjìng gǎishàn le.",
        wordChips = listOf("了。:le.", "这里:Zhèlǐ", "环境:huánjìng", "改善:gǎishàn"),
        correctAnswer = "这里,环境,改善,了。",
        audioToSpeak = "这里环境改善了。"
    )
)

val bab169Stage3Part2Exercises = listOf(
    Exercise(
        id = "u169_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改进",
        targetPinyin = "gǎijìn",
        targetTranslation = "Menyempurnakan",
        correctAnswer = "Menyempurnakan",
        audioToSpeak = "改进",
        pictureOptions = listOf(
            PictureOption("u169_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u169_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u169_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u169_s3_p2_opt1_1", "Menyempurnakan", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u169_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改善",
        targetPinyin = "gǎishàn",
        targetTranslation = "Memperbaiki kondisi",
        correctAnswer = "Memperbaiki kondisi",
        audioToSpeak = "改善",
        pictureOptions = listOf(
            PictureOption("u169_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u169_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u169_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u169_s3_p2_opt2_1", "Memperbaiki kondisi", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u169_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改革",
        targetPinyin = "gǎigé",
        targetTranslation = "Reformasi / pembaruan",
        correctAnswer = "Reformasi / pembaruan",
        audioToSpeak = "改革",
        pictureOptions = listOf(
            PictureOption("u169_s3_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u169_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u169_s3_p2_q3_pc1_opt2", "Reformasi / pembaruan", "", R.drawable.art_etq_bow, true),
            PictureOption("u169_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u169_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s3_p2_m3_1", "改革", "gǎigé", "Reformasi / pembaruan"),
            MatchPairItem("u169_s3_p2_m3_2", "改进", "gǎijìn", "Menyempurnakan"),
            MatchPairItem("u169_s3_p2_m3_3", "改善", "gǎishàn", "Memperbaiki kondisi")
        )
    ),

    Exercise(
        id = "u169_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyempurnakan",
        sentenceWithBlank = "改进 (________)",
        targetHanzi = "改进",
        targetPinyin = "gǎijìn",
        correctAnswer = "gaijin",
        keyboardKeys = listOf("g", "a", "i", "j", "n", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "改进"
    ),

    Exercise(
        id = "u169_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperbaiki kondisi",
        sentenceWithBlank = "改善 (________)",
        targetHanzi = "改善",
        targetPinyin = "gǎishàn",
        correctAnswer = "gaishan",
        keyboardKeys = listOf("g", "a", "i", "s", "h", "n", "e", "o", "u", "t", "l", "m"),
        audioToSpeak = "改善"
    ),

    Exercise(
        id = "u169_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 开始 了 新的 教育 改革。",
        targetPinyin = "Xuéxiào kāishǐ le xīnde jiàoyù gǎigé.",
        targetTranslation = "Sekolah memulai reformasi pendidikan yang baru.",
        correctAnswer = "Sekolah memulai reformasi pendidikan yang baru.",
        audioToSpeak = "学校开始了新的教育改革。",
        options = listOf(
            "Sekolah memulai reformasi pendidikan yang baru.",
            "Kita harus menyempurnakan metode.",
            "Lingkungan di sini sudah membaik.",
            "Banyak berolahraga bisa memperbaiki kondisi tubuh."
        )
    ),

    Exercise(
        id = "u169_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 运动 可以 改善 身体 条件。",
        targetPinyin = "Duō yùndòng kěyǐ gǎishàn shēntǐ tiáojiàn.",
        targetTranslation = "Banyak berolahraga bisa memperbaiki kondisi tubuh.",
        correctAnswer = "Banyak berolahraga bisa memperbaiki kondisi tubuh.",
        illustrationRes = 0,
        audioToSpeak = "多运动可以改善身体条件。",
        options = listOf(
            "Banyak berolahraga bisa memperbaiki kondisi tubuh.",
            "Saya mau merevisi pekerjaan rumah.",
            "Jika tahu salah harus segera dibetulkan.",
            "Artikel ini masih perlu direvisi lagi."
        )
    ),

    Exercise(
        id = "u169_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah memulai reformasi pendidikan yang baru.",
        targetHanzi = "学校 开始 了 新的 教育 改革。",
        targetPinyin = "Xuéxiào kāishǐ le xīnde jiàoyù gǎigé.",
        wordChips = listOf("学校:Xuéxiào", "教育:jiàoyù", "新的:xīnde", "了:le", "开始:kāishǐ", "改革。:gǎigé."),
        correctAnswer = "学校,开始,了,新的,教育,改革。",
        illustrationRes = 0,
        audioToSpeak = "学校开始了新的教育改革。"
    ),

    Exercise(
        id = "u169_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak berolahraga bisa memperbaiki kondisi tubuh.",
        targetHanzi = "多 运动 可以 改善 身体 条件。",
        targetPinyin = "Duō yùndòng kěyǐ gǎishàn shēntǐ tiáojiàn.",
        wordChips = listOf("条件。:tiáojiàn.", "运动:yùndòng", "多:Duō", "改善:gǎishàn", "身体:shēntǐ", "可以:kěyǐ"),
        correctAnswer = "多,运动,可以,改善,身体,条件。",
        audioToSpeak = "多运动可以改善身体条件。"
    )
)
