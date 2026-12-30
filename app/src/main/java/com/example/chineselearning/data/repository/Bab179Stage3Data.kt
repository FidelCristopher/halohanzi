package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage3Part1Exercises = listOf(
    Exercise(
        id = "u179_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天气温二十度。",
        targetPinyin = "Jīntiān qìwēn èrshí dù.",
        targetTranslation = "Suhu udara hari ini dua puluh derajat.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("气温:qìwēn", "二十:èrshí", "今天:Jīntiān", "度。:dù."),
        correctAnswer = "今天,气温,二十,度。",
        audioToSpeak = "今天气温二十度。"
    ),
    Exercise(
        id = "u179_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次考试难度大。",
        targetPinyin = "Zhè cì kǎoshì nándù dà.",
        targetTranslation = "Tingkat kesulitan ujian kali ini tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大。:dà.", "考试:kǎoshì", "次:cì", "难度:nándù", "这:Zhè"),
        correctAnswer = "这,次,考试,难度,大。",
        audioToSpeak = "这次考试难度大。"
    ),
    Exercise(
        id = "u179_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天气温二十度。",
        targetPinyin = "Jīntiān qìwēn èrshí dù.",
        targetTranslation = "Suhu udara hari ini dua puluh derajat.",
        sentenceWithBlank = "____ 气温 二十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "度。:dù.", "气温:qìwēn", "二十:èrshí"),
        correctAnswer = "今天,度。",
        audioToSpeak = "今天气温二十度。"
    ),
    Exercise(
        id = "u179_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次考试难度大。",
        targetPinyin = "Zhè cì kǎoshì nándù dà.",
        targetTranslation = "Tingkat kesulitan ujian kali ini tinggi.",
        sentenceWithBlank = "____ 次 考试 难度 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "大。:dà.", "考试:kǎoshì", "次:cì"),
        correctAnswer = "这,大。",
        audioToSpeak = "这次考试难度大。"
    ),
    Exercise(
        id = "u179_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "程度",
        targetPinyin = "chéngdù",
        targetTranslation = "tingkat, taraf, derajat",
        correctAnswer = "tingkat, taraf, derajat",
        audioToSpeak = "程度",
        pictureOptions = listOf(
            PictureOption("u179_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u179_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u179_s3_p1_opt1_1", "tingkat, taraf, derajat", "", R.drawable.art_calendar_clock, true),
            PictureOption("u179_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u179_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "度",
        targetPinyin = "dù",
        targetTranslation = "derajat",
        correctAnswer = "derajat",
        audioToSpeak = "度",
        pictureOptions = listOf(
            PictureOption("u179_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u179_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u179_s3_p1_opt2_1", "derajat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u179_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u179_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难度",
        targetPinyin = "nándù",
        targetTranslation = "tingkat kesulitan",
        correctAnswer = "tingkat kesulitan",
        audioToSpeak = "难度",
        pictureOptions = listOf(
            PictureOption("u179_s3_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s3_p1_q3_pc1_opt4", "tingkat kesulitan", "", R.drawable.art_log_question, true),
            PictureOption("u179_s3_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u179_s3_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u179_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s3_p1_m3_1", "程度", "chéngdù", "tingkat, taraf, derajat"),
            MatchPairItem("u179_s3_p1_m3_2", "度", "dù", "derajat"),
            MatchPairItem("u179_s3_p1_m3_3", "难度", "nándù", "tingkat kesulitan")
        )
    ),

    Exercise(
        id = "u179_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat, taraf, derajat",
        sentenceWithBlank = "程度 (________)",
        targetHanzi = "程度",
        targetPinyin = "chéngdù",
        correctAnswer = "chengdu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "d", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "程度"
    ),

    Exercise(
        id = "u179_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "derajat",
        sentenceWithBlank = "度 (________)",
        targetHanzi = "度",
        targetPinyin = "dù",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "度"
    ),

    Exercise(
        id = "u179_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 气温 二十 度。",
        targetPinyin = "Jīntiān qìwēn èrshí dù.",
        targetTranslation = "Suhu udara hari ini dua puluh derajat.",
        correctAnswer = "Suhu udara hari ini dua puluh derajat.",
        audioToSpeak = "今天气温二十度。",
        options = listOf(
            "Suhu udara hari ini dua puluh derajat.",
            "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
            "Tingkat kesulitan ujian kali ini tinggi.",
            "Tingkat bahasa Mandarinnya sangat tinggi."
        )
    ),

    Exercise(
        id = "u179_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 次 考试 难度 大。",
        targetPinyin = "Zhè cì kǎoshì nándù dà.",
        targetTranslation = "Tingkat kesulitan ujian kali ini tinggi.",
        correctAnswer = "Tingkat kesulitan ujian kali ini tinggi.",
        illustrationRes = 0,
        audioToSpeak = "这次考试难度大。",
        options = listOf(
            "Tingkat kesulitan ujian kali ini tinggi.",
            "Sinar matahari di luar sangat terik.",
            "Olahraga dapat memperkuat daya tahan tubuh.",
            "Intensitas olahraga hari ini sangat besar."
        )
    ),

    Exercise(
        id = "u179_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu udara hari ini dua puluh derajat.",
        targetHanzi = "今天 气温 二十 度。",
        targetPinyin = "Jīntiān qìwēn èrshí dù.",
        wordChips = listOf("气温:qìwēn", "二十:èrshí", "今天:Jīntiān", "度。:dù."),
        correctAnswer = "今天,气温,二十,度。",
        illustrationRes = 0,
        audioToSpeak = "今天气温二十度。"
    ),

    Exercise(
        id = "u179_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tingkat kesulitan ujian kali ini tinggi.",
        targetHanzi = "这 次 考试 难度 大。",
        targetPinyin = "Zhè cì kǎoshì nándù dà.",
        wordChips = listOf("大。:dà.", "考试:kǎoshì", "次:cì", "难度:nándù", "这:Zhè"),
        correctAnswer = "这,次,考试,难度,大。",
        audioToSpeak = "这次考试难度大。"
    )
)

val bab179Stage3Part2Exercises = listOf(
    Exercise(
        id = "u179_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "度",
        targetPinyin = "dù",
        targetTranslation = "derajat",
        correctAnswer = "derajat",
        audioToSpeak = "度",
        pictureOptions = listOf(
            PictureOption("u179_s3_p2_opt1_1", "derajat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u179_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u179_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u179_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u179_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难度",
        targetPinyin = "nándù",
        targetTranslation = "tingkat kesulitan",
        correctAnswer = "tingkat kesulitan",
        audioToSpeak = "难度",
        pictureOptions = listOf(
            PictureOption("u179_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u179_s3_p2_opt2_1", "tingkat kesulitan", "", R.drawable.art_log_question, true),
            PictureOption("u179_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u179_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u179_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "程度",
        targetPinyin = "chéngdù",
        targetTranslation = "tingkat, taraf, derajat",
        correctAnswer = "tingkat, taraf, derajat",
        audioToSpeak = "程度",
        pictureOptions = listOf(
            PictureOption("u179_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u179_s3_p2_q3_pc1_opt4", "tingkat, taraf, derajat", "", R.drawable.art_calendar_clock, true),
            PictureOption("u179_s3_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u179_s3_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u179_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s3_p2_m3_1", "程度", "chéngdù", "tingkat, taraf, derajat"),
            MatchPairItem("u179_s3_p2_m3_2", "度", "dù", "derajat"),
            MatchPairItem("u179_s3_p2_m3_3", "难度", "nándù", "tingkat kesulitan")
        )
    ),

    Exercise(
        id = "u179_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "derajat",
        sentenceWithBlank = "度 (________)",
        targetHanzi = "度",
        targetPinyin = "dù",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "度"
    ),

    Exercise(
        id = "u179_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kesulitan",
        sentenceWithBlank = "难度 (________)",
        targetHanzi = "难度",
        targetPinyin = "nándù",
        correctAnswer = "nandu",
        keyboardKeys = listOf("n", "a", "d", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "难度"
    ),

    Exercise(
        id = "u179_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 汉语 程度 很 高。",
        targetPinyin = "Tā de Hànyǔ chéngdù hěn gāo.",
        targetTranslation = "Tingkat bahasa Mandarinnya sangat tinggi.",
        correctAnswer = "Tingkat bahasa Mandarinnya sangat tinggi.",
        audioToSpeak = "他的汉语程度很高。",
        options = listOf(
            "Tingkat bahasa Mandarinnya sangat tinggi.",
            "Suhu udara hari ini dua puluh derajat.",
            "Tingkat kesulitan ujian kali ini tinggi.",
            "Tingkat kesulitan membaca buku ini tidak tinggi."
        )
    ),

    Exercise(
        id = "u179_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本 书的 阅读 难度 不 高。",
        targetPinyin = "Zhèběn shūde yuèdú nándù bù gāo.",
        targetTranslation = "Tingkat kesulitan membaca buku ini tidak tinggi.",
        correctAnswer = "Tingkat kesulitan membaca buku ini tidak tinggi.",
        illustrationRes = 0,
        audioToSpeak = "这本书的阅读难度不高。",
        options = listOf(
            "Tingkat kesulitan membaca buku ini tidak tinggi.",
            "Olahraga dapat memperkuat daya tahan tubuh.",
            "Intensitas olahraga hari ini sangat besar.",
            "Banyak berlatih dapat memperkuat rasa percaya diri kita."
        )
    ),

    Exercise(
        id = "u179_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tingkat bahasa Mandarinnya sangat tinggi.",
        targetHanzi = "他 的 汉语 程度 很 高。",
        targetPinyin = "Tā de Hànyǔ chéngdù hěn gāo.",
        wordChips = listOf("他:Tā", "汉语:Hànyǔ", "很:hěn", "高。:gāo.", "的:de", "程度:chéngdù"),
        correctAnswer = "他,的,汉语,程度,很,高。",
        illustrationRes = 0,
        audioToSpeak = "他的汉语程度很高。"
    ),

    Exercise(
        id = "u179_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tingkat kesulitan membaca buku ini tidak tinggi.",
        targetHanzi = "这本 书的 阅读 难度 不 高。",
        targetPinyin = "Zhèběn shūde yuèdú nándù bù gāo.",
        wordChips = listOf("书的:shūde", "阅读:yuèdú", "这本:Zhèběn", "难度:nándù", "高。:gāo.", "不:bù"),
        correctAnswer = "这本,书的,阅读,难度,不,高。",
        audioToSpeak = "这本书的阅读难度不高。"
    )
)
