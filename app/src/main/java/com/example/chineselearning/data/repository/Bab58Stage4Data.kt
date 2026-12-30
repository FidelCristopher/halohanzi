package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage4Part1Exercises = listOf(
    Exercise(
        id = "u58_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请你冷静一下。",
        targetPinyin = "Qǐng nǐ lěngjìng yíxià.",
        targetTranslation = "Tolong tenanglah sebentar.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一下。:yíxià.", "请:Qǐng", "你:nǐ", "冷静:lěngjìng"),
        correctAnswer = "请,你,冷静,一下。",
        audioToSpeak = "请你冷静一下。"
    ),
    Exercise(
        id = "u58_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要紧张，放松。",
        targetPinyin = "Búyào jǐnzhāng, fàngsōng.",
        targetTranslation = "Jangan gugup, rileks saja.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不要:Búyào", "放松。:fàngsōng.", "紧张，:jǐnzhāng,"),
        correctAnswer = "不要,紧张，,放松。",
        audioToSpeak = "不要紧张，放松。"
    ),
    Exercise(
        id = "u58_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请你冷静一下。",
        targetPinyin = "Qǐng nǐ lěngjìng yíxià.",
        targetTranslation = "Tolong tenanglah sebentar.",
        sentenceWithBlank = "____ 你 冷静 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一下。:yíxià.", "你:nǐ", "冷静:lěngjìng"),
        correctAnswer = "请,一下。",
        audioToSpeak = "请你冷静一下。"
    ),
    Exercise(
        id = "u58_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要紧张，放松。",
        targetPinyin = "Búyào jǐnzhāng, fàngsōng.",
        targetTranslation = "Jangan gugup, rileks saja.",
        sentenceWithBlank = "____ 紧张， ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Búyào", "放松。:fàngsōng.", "紧张，:jǐnzhāng,", "一下。:yíxià."),
        correctAnswer = "不要,放松。",
        audioToSpeak = "不要紧张，放松。"
    ),
    Exercise(
        id = "u58_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧张",
        targetPinyin = "jǐnzhāng",
        targetTranslation = "Gugup / tegang",
        correctAnswer = "Gugup / tegang",
        audioToSpeak = "紧张",
        pictureOptions = listOf(
            PictureOption("u58_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u58_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u58_s4_p1_opt1_1", "Gugup / tegang", "", R.drawable.art_emotion_worry, true),
            PictureOption("u58_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u58_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冷静",
        targetPinyin = "lěngjìng",
        targetTranslation = "Tenang / kepala dingin",
        correctAnswer = "Tenang / kepala dingin",
        audioToSpeak = "冷静",
        pictureOptions = listOf(
            PictureOption("u58_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u58_s4_p1_opt2_1", "Tenang / kepala dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u58_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u58_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u58_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放松",
        targetPinyin = "fàngsōng",
        targetTranslation = "Bersantai / rileks",
        correctAnswer = "Bersantai / rileks",
        audioToSpeak = "放松",
        pictureOptions = listOf(
            PictureOption("u58_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u58_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u58_s4_p1_q3_pc1_opt2", "Bersantai / rileks", "", R.drawable.art_digi_camera, true),
            PictureOption("u58_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u58_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s4_p1_m3_1", "紧张", "jǐnzhāng", "Gugup / tegang"),
            MatchPairItem("u58_s4_p1_m3_2", "冷静", "lěngjìng", "Tenang / kepala dingin"),
            MatchPairItem("u58_s4_p1_m3_3", "放松", "fàngsōng", "Bersantai / rileks")
        )
    ),

    Exercise(
        id = "u58_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gugup / tegang",
        sentenceWithBlank = "紧张 (________)",
        targetHanzi = "紧张",
        targetPinyin = "jǐnzhāng",
        correctAnswer = "jinzhang",
        keyboardKeys = listOf("j", "i", "n", "z", "h", "a", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "紧张"
    ),

    Exercise(
        id = "u58_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tenang / kepala dingin",
        sentenceWithBlank = "冷静 (________)",
        targetHanzi = "冷静",
        targetPinyin = "lěngjìng",
        correctAnswer = "lengjing",
        keyboardKeys = listOf("l", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "冷静"
    ),

    Exercise(
        id = "u58_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 你 冷静 一下。",
        targetPinyin = "Qǐng nǐ lěngjìng yíxià.",
        targetTranslation = "Tolong tenanglah sebentar.",
        correctAnswer = "Tolong tenanglah sebentar.",
        audioToSpeak = "请你冷静一下。",
        options = listOf(
            "Tolong tenanglah sebentar.",
            "Jangan terlalu sombong.",
            "Mulai sekarang saya akan belajar lebih giat.",
            "Ayah dan ibu merasa bangga padaku."
        )
    ),

    Exercise(
        id = "u58_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 紧张， 放松。",
        targetPinyin = "Búyào jǐnzhāng, fàngsōng.",
        targetTranslation = "Jangan gugup, rileks saja.",
        correctAnswer = "Jangan gugup, rileks saja.",
        illustrationRes = 0,
        audioToSpeak = "不要紧张，放松。",
        options = listOf(
            "Jangan gugup, rileks saja.",
            "Akhir pekan saya ingin bersantai di rumah.",
            "Hari ini saya sedikit sakit kepala.",
            "Tekanannya sangat besar."
        )
    ),

    Exercise(
        id = "u58_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tenanglah sebentar.",
        targetHanzi = "请 你 冷静 一下。",
        targetPinyin = "Qǐng nǐ lěngjìng yíxià.",
        wordChips = listOf("一下。:yíxià.", "请:Qǐng", "你:nǐ", "冷静:lěngjìng"),
        correctAnswer = "请,你,冷静,一下。",
        illustrationRes = 0,
        audioToSpeak = "请你冷静一下。"
    ),

    Exercise(
        id = "u58_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan gugup, rileks saja.",
        targetHanzi = "不要 紧张， 放松。",
        targetPinyin = "Búyào jǐnzhāng, fàngsōng.",
        wordChips = listOf("不要:Búyào", "放松。:fàngsōng.", "紧张，:jǐnzhāng,"),
        correctAnswer = "不要,紧张，,放松。",
        audioToSpeak = "不要紧张，放松。"
    )
)

val bab58Stage4Part2Exercises = listOf(
    Exercise(
        id = "u58_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冷静",
        targetPinyin = "lěngjìng",
        targetTranslation = "Tenang / kepala dingin",
        correctAnswer = "Tenang / kepala dingin",
        audioToSpeak = "冷静",
        pictureOptions = listOf(
            PictureOption("u58_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u58_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u58_s4_p2_opt1_1", "Tenang / kepala dingin", "", R.drawable.art_weather_cold, true)
        )
    ),

    Exercise(
        id = "u58_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放松",
        targetPinyin = "fàngsōng",
        targetTranslation = "Bersantai / rileks",
        correctAnswer = "Bersantai / rileks",
        audioToSpeak = "放松",
        pictureOptions = listOf(
            PictureOption("u58_s4_p2_opt2_1", "Bersantai / rileks", "", R.drawable.art_digi_camera, true),
            PictureOption("u58_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u58_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u58_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u58_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧张",
        targetPinyin = "jǐnzhāng",
        targetTranslation = "Gugup / tegang",
        correctAnswer = "Gugup / tegang",
        audioToSpeak = "紧张",
        pictureOptions = listOf(
            PictureOption("u58_s4_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u58_s4_p2_q3_pc1_opt2", "Gugup / tegang", "", R.drawable.art_emotion_worry, true),
            PictureOption("u58_s4_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u58_s4_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u58_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s4_p2_m3_1", "紧张", "jǐnzhāng", "Gugup / tegang"),
            MatchPairItem("u58_s4_p2_m3_2", "冷静", "lěngjìng", "Tenang / kepala dingin"),
            MatchPairItem("u58_s4_p2_m3_3", "放松", "fàngsōng", "Bersantai / rileks")
        )
    ),

    Exercise(
        id = "u58_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tenang / kepala dingin",
        sentenceWithBlank = "冷静 (________)",
        targetHanzi = "冷静",
        targetPinyin = "lěngjìng",
        correctAnswer = "lengjing",
        keyboardKeys = listOf("l", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "冷静"
    ),

    Exercise(
        id = "u58_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersantai / rileks",
        sentenceWithBlank = "放松 (________)",
        targetHanzi = "放松",
        targetPinyin = "fàngsōng",
        correctAnswer = "fangsong",
        keyboardKeys = listOf("f", "a", "n", "g", "s", "o", "e", "i", "u", "h", "t", "l"),
        audioToSpeak = "放松"
    ),

    Exercise(
        id = "u58_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 有 考试， 我 有点儿 紧张。",
        targetPinyin = "Míngtiān yǒu kǎoshì, wǒ yǒudiǎnr jǐnzhāng.",
        targetTranslation = "Besok ada ujian, saya sedikit gugup.",
        correctAnswer = "Besok ada ujian, saya sedikit gugup.",
        audioToSpeak = "明天有考试，我有点儿紧张。",
        options = listOf(
            "Besok ada ujian, saya sedikit gugup.",
            "Mulai sekarang saya akan belajar lebih giat.",
            "Ayah dan ibu merasa bangga padaku.",
            "Tolong tenanglah sebentar."
        )
    ),

    Exercise(
        id = "u58_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 想 在 家 放松。",
        targetPinyin = "Zhōumò wǒ xiǎng zài jiā fàngsōng.",
        targetTranslation = "Akhir pekan saya ingin bersantai di rumah.",
        correctAnswer = "Akhir pekan saya ingin bersantai di rumah.",
        illustrationRes = 0,
        audioToSpeak = "周末我想在家放松。",
        options = listOf(
            "Akhir pekan saya ingin bersantai di rumah.",
            "Hari ini saya sedikit sakit kepala.",
            "Tekanannya sangat besar.",
            "Jangan menindih ponsel dengan buku."
        )
    ),

    Exercise(
        id = "u58_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok ada ujian, saya sedikit gugup.",
        targetHanzi = "明天 有 考试， 我 有点儿 紧张。",
        targetPinyin = "Míngtiān yǒu kǎoshì, wǒ yǒudiǎnr jǐnzhāng.",
        wordChips = listOf("紧张。:jǐnzhāng.", "明天:Míngtiān", "考试，:kǎoshì,", "有点儿:yǒudiǎnr", "我:wǒ", "有:yǒu"),
        correctAnswer = "明天,有,考试，,我,有点儿,紧张。",
        illustrationRes = 0,
        audioToSpeak = "明天有考试，我有点儿紧张。"
    ),

    Exercise(
        id = "u58_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya ingin bersantai di rumah.",
        targetHanzi = "周末 我 想 在 家 放松。",
        targetPinyin = "Zhōumò wǒ xiǎng zài jiā fàngsōng.",
        wordChips = listOf("在:zài", "周末:Zhōumò", "家:jiā", "我:wǒ", "想:xiǎng", "放松。:fàngsōng."),
        correctAnswer = "周末,我,想,在,家,放松。",
        audioToSpeak = "周末我想在家放松。"
    )
)
