package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab134Stage3Part1Exercises = listOf(
    Exercise(
        id = "u134_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "项目进入新阶段。",
        targetPinyin = "Xiàngmù jìnrù xīn jiēduàn.",
        targetTranslation = "Proyek memasuki tahap baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新:xīn", "进入:jìnrù", "阶段。:jiēduàn.", "项目:Xiàngmù"),
        correctAnswer = "项目,进入,新,阶段。",
        audioToSpeak = "项目进入新阶段。"
    ),
    Exercise(
        id = "u134_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "植物需要阳光生长。",
        targetPinyin = "Zhíwù xūyào yángguāng shēngzhǎng.",
        targetTranslation = "Tanaman membutuhkan sinar matahari untuk tumbuh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("生长。:shēngzhǎng.", "需要:xūyào", "植物:Zhíwù", "阳光:yángguāng"),
        correctAnswer = "植物,需要,阳光,生长。",
        audioToSpeak = "植物需要阳光生长。"
    ),
    Exercise(
        id = "u134_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "项目进入新阶段。",
        targetPinyin = "Xiàngmù jìnrù xīn jiēduàn.",
        targetTranslation = "Proyek memasuki tahap baru.",
        sentenceWithBlank = "____ 进入 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("项目:Xiàngmù", "阶段。:jiēduàn.", "新:xīn", "进入:jìnrù"),
        correctAnswer = "项目,阶段。",
        audioToSpeak = "项目进入新阶段。"
    ),
    Exercise(
        id = "u134_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "植物需要阳光生长。",
        targetPinyin = "Zhíwù xūyào yángguāng shēngzhǎng.",
        targetTranslation = "Tanaman membutuhkan sinar matahari untuk tumbuh.",
        sentenceWithBlank = "____ 需要 阳光 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("植物:Zhíwù", "生长。:shēngzhǎng.", "需要:xūyào", "阳光:yángguāng"),
        correctAnswer = "植物,生长。",
        audioToSpeak = "植物需要阳光生长。"
    ),
    Exercise(
        id = "u134_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阶段",
        targetPinyin = "jiēduàn",
        targetTranslation = "tahap, fase",
        correctAnswer = "tahap, fase",
        audioToSpeak = "阶段",
        pictureOptions = listOf(
            PictureOption("u134_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u134_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u134_s3_p1_opt1_1", "tahap, fase", "", R.drawable.art_calendar_clock, true),
            PictureOption("u134_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u134_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生长",
        targetPinyin = "shēngzhǎng",
        targetTranslation = "tumbuh, berkembang",
        correctAnswer = "tumbuh, berkembang",
        audioToSpeak = "生长",
        pictureOptions = listOf(
            PictureOption("u134_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u134_s3_p1_opt2_1", "tumbuh, berkembang", "", R.drawable.art_body_height, true),
            PictureOption("u134_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u134_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "延长",
        targetPinyin = "yáncháng",
        targetTranslation = "memperpanjang",
        correctAnswer = "memperpanjang",
        audioToSpeak = "延长",
        pictureOptions = listOf(
            PictureOption("u134_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u134_s3_p1_q3_pc1_opt3", "memperpanjang", "", R.drawable.art_body_height, true),
            PictureOption("u134_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u134_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s3_p1_m3_1", "阶段", "jiēduàn", "tahap, fase"),
            MatchPairItem("u134_s3_p1_m3_2", "生长", "shēngzhǎng", "tumbuh, berkembang"),
            MatchPairItem("u134_s3_p1_m3_3", "延长", "yáncháng", "memperpanjang")
        )
    ),

    Exercise(
        id = "u134_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap, fase",
        sentenceWithBlank = "阶段 (________)",
        targetHanzi = "阶段",
        targetPinyin = "jiēduàn",
        correctAnswer = "jieduan",
        keyboardKeys = listOf("j", "i", "e", "d", "u", "a", "n", "o", "g", "h", "s", "t"),
        audioToSpeak = "阶段"
    ),

    Exercise(
        id = "u134_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh, berkembang",
        sentenceWithBlank = "生长 (________)",
        targetHanzi = "生长",
        targetPinyin = "shēngzhǎng",
        correctAnswer = "shengzhang",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "z", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "生长"
    ),

    Exercise(
        id = "u134_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "项目 进入 新 阶段。",
        targetPinyin = "Xiàngmù jìnrù xīn jiēduàn.",
        targetTranslation = "Proyek memasuki tahap baru.",
        correctAnswer = "Proyek memasuki tahap baru.",
        audioToSpeak = "项目进入新阶段。",
        options = listOf(
            "Proyek memasuki tahap baru.",
            "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
            "Tanaman membutuhkan sinar matahari untuk tumbuh.",
            "Liburan diperpanjang dua hari karena faktor cuaca."
        )
    ),

    Exercise(
        id = "u134_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "植物 需要 阳光 生长。",
        targetPinyin = "Zhíwù xūyào yángguāng shēngzhǎng.",
        targetTranslation = "Tanaman membutuhkan sinar matahari untuk tumbuh.",
        correctAnswer = "Tanaman membutuhkan sinar matahari untuk tumbuh.",
        illustrationRes = 0,
        audioToSpeak = "植物需要阳光生长。",
        options = listOf(
            "Tanaman membutuhkan sinar matahari untuk tumbuh.",
            "Tolong sampaikan salam saya.",
            "Ini lagu era tahun delapan puluhan.",
            "Generasi muda sangat mahir menggunakan internet."
        )
    ),

    Exercise(
        id = "u134_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek memasuki tahap baru.",
        targetHanzi = "项目 进入 新 阶段。",
        targetPinyin = "Xiàngmù jìnrù xīn jiēduàn.",
        wordChips = listOf("新:xīn", "进入:jìnrù", "阶段。:jiēduàn.", "项目:Xiàngmù"),
        correctAnswer = "项目,进入,新,阶段。",
        illustrationRes = 0,
        audioToSpeak = "项目进入新阶段。"
    ),

    Exercise(
        id = "u134_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanaman membutuhkan sinar matahari untuk tumbuh.",
        targetHanzi = "植物 需要 阳光 生长。",
        targetPinyin = "Zhíwù xūyào yángguāng shēngzhǎng.",
        wordChips = listOf("生长。:shēngzhǎng.", "需要:xūyào", "植物:Zhíwù", "阳光:yángguāng"),
        correctAnswer = "植物,需要,阳光,生长。",
        audioToSpeak = "植物需要阳光生长。"
    )
)

val bab134Stage3Part2Exercises = listOf(
    Exercise(
        id = "u134_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生长",
        targetPinyin = "shēngzhǎng",
        targetTranslation = "tumbuh, berkembang",
        correctAnswer = "tumbuh, berkembang",
        audioToSpeak = "生长",
        pictureOptions = listOf(
            PictureOption("u134_s3_p2_opt1_1", "tumbuh, berkembang", "", R.drawable.art_body_height, true),
            PictureOption("u134_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u134_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u134_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u134_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "延长",
        targetPinyin = "yáncháng",
        targetTranslation = "memperpanjang",
        correctAnswer = "memperpanjang",
        audioToSpeak = "延长",
        pictureOptions = listOf(
            PictureOption("u134_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s3_p2_opt2_1", "memperpanjang", "", R.drawable.art_body_height, true),
            PictureOption("u134_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u134_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阶段",
        targetPinyin = "jiēduàn",
        targetTranslation = "tahap, fase",
        correctAnswer = "tahap, fase",
        audioToSpeak = "阶段",
        pictureOptions = listOf(
            PictureOption("u134_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u134_s3_p2_q3_pc1_opt2", "tahap, fase", "", R.drawable.art_calendar_clock, true),
            PictureOption("u134_s3_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u134_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u134_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s3_p2_m3_1", "阶段", "jiēduàn", "tahap, fase"),
            MatchPairItem("u134_s3_p2_m3_2", "生长", "shēngzhǎng", "tumbuh, berkembang"),
            MatchPairItem("u134_s3_p2_m3_3", "延长", "yáncháng", "memperpanjang")
        )
    ),

    Exercise(
        id = "u134_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh, berkembang",
        sentenceWithBlank = "生长 (________)",
        targetHanzi = "生长",
        targetPinyin = "shēngzhǎng",
        correctAnswer = "shengzhang",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "z", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "生长"
    ),

    Exercise(
        id = "u134_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperpanjang",
        sentenceWithBlank = "延长 (________)",
        targetHanzi = "延长",
        targetPinyin = "yáncháng",
        correctAnswer = "yanchang",
        keyboardKeys = listOf("y", "a", "n", "c", "h", "g", "e", "i", "o", "u", "s", "t"),
        audioToSpeak = "延长"
    ),

    Exercise(
        id = "u134_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "假期 因为 天气 原因 延长了 两天。",
        targetPinyin = "Jiàqī yīnwèi tiānqì yuányīn yánchángle liǎngtiān.",
        targetTranslation = "Liburan diperpanjang dua hari karena faktor cuaca.",
        correctAnswer = "Liburan diperpanjang dua hari karena faktor cuaca.",
        audioToSpeak = "假期因为天气原因延长了两天。",
        options = listOf(
            "Liburan diperpanjang dua hari karena faktor cuaca.",
            "Proyek memasuki tahap baru.",
            "Tanaman membutuhkan sinar matahari untuk tumbuh.",
            "Setiap tahap kehidupan memiliki keindahan yang berbeda."
        )
    ),

    Exercise(
        id = "u134_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "人生 每个 阶段 都有 不同的 风景。",
        targetPinyin = "Rénshēng měigè jiēduàn dōuyǒu bùtóngde fēngjǐng.",
        targetTranslation = "Setiap tahap kehidupan memiliki keindahan yang berbeda.",
        correctAnswer = "Setiap tahap kehidupan memiliki keindahan yang berbeda.",
        illustrationRes = 0,
        audioToSpeak = "人生每个阶段都有不同的风景。",
        options = listOf(
            "Setiap tahap kehidupan memiliki keindahan yang berbeda.",
            "Ini lagu era tahun delapan puluhan.",
            "Generasi muda sangat mahir menggunakan internet.",
            "Kakek sering bercerita tentang masa lalu di era itu."
        )
    ),

    Exercise(
        id = "u134_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan diperpanjang dua hari karena faktor cuaca.",
        targetHanzi = "假期 因为 天气 原因 延长了 两天。",
        targetPinyin = "Jiàqī yīnwèi tiānqì yuányīn yánchángle liǎngtiān.",
        wordChips = listOf("延长了:yánchángle", "两天。:liǎngtiān.", "假期:Jiàqī", "原因:yuányīn", "因为:yīnwèi", "天气:tiānqì"),
        correctAnswer = "假期,因为,天气,原因,延长了,两天。",
        illustrationRes = 0,
        audioToSpeak = "假期因为天气原因延长了两天。"
    ),

    Exercise(
        id = "u134_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap tahap kehidupan memiliki keindahan yang berbeda.",
        targetHanzi = "人生 每个 阶段 都有 不同的 风景。",
        targetPinyin = "Rénshēng měigè jiēduàn dōuyǒu bùtóngde fēngjǐng.",
        wordChips = listOf("阶段:jiēduàn", "每个:měigè", "风景。:fēngjǐng.", "都有:dōuyǒu", "不同的:bùtóngde", "人生:Rénshēng"),
        correctAnswer = "人生,每个,阶段,都有,不同的,风景。",
        audioToSpeak = "人生每个阶段都有不同的风景。"
    )
)
