package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage7Part1Exercises = listOf(
    Exercise(
        id = "u97_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气很暖和。",
        targetPinyin = "Jīntiān tiānqì hěn nuǎnhuo.",
        targetTranslation = "Cuaca hari ini sangat hangat.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("暖和。:nuǎnhuo.", "很:hěn", "天气:tiānqì", "今天:Jīntiān"),
        correctAnswer = "今天,天气,很,暖和。",
        audioToSpeak = "今天天气很暖和。"
    ),
    Exercise(
        id = "u97_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请脱鞋进来。",
        targetPinyin = "Qǐng tuō xié jìnlái.",
        targetTranslation = "Silakan lepas sepatu lalu masuk.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("进来。:jìnlái.", "请:Qǐng", "鞋:xié", "脱:tuō"),
        correctAnswer = "请,脱,鞋,进来。",
        audioToSpeak = "请脱鞋进来。"
    ),
    Exercise(
        id = "u97_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气很暖和。",
        targetPinyin = "Jīntiān tiānqì hěn nuǎnhuo.",
        targetTranslation = "Cuaca hari ini sangat hangat.",
        sentenceWithBlank = "____ 天气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "暖和。:nuǎnhuo.", "很:hěn", "天气:tiānqì"),
        correctAnswer = "今天,暖和。",
        audioToSpeak = "今天天气很暖和。"
    ),
    Exercise(
        id = "u97_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请脱鞋进来。",
        targetPinyin = "Qǐng tuō xié jìnlái.",
        targetTranslation = "Silakan lepas sepatu lalu masuk.",
        sentenceWithBlank = "____ 脱 鞋 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "进来。:jìnlái.", "鞋:xié", "脱:tuō"),
        correctAnswer = "请,进来。",
        audioToSpeak = "请脱鞋进来。"
    ),
    Exercise(
        id = "u97_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暖和",
        targetPinyin = "nuǎnhuo",
        targetTranslation = "Hangat",
        correctAnswer = "Hangat",
        audioToSpeak = "暖和",
        pictureOptions = listOf(
            PictureOption("u97_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u97_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u97_s7_p1_opt1_4", "jaket", "", R.drawable.art_food_cake, false),
            PictureOption("u97_s7_p1_opt1_1", "Hangat", "", R.drawable.art_cloth_coat, true)
        )
    ),

    Exercise(
        id = "u97_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脱",
        targetPinyin = "tuō",
        targetTranslation = "Melepas pakaian / sepatu",
        correctAnswer = "Melepas pakaian / sepatu",
        audioToSpeak = "脱",
        pictureOptions = listOf(
            PictureOption("u97_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u97_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u97_s7_p1_opt2_1", "Melepas pakaian / sepatu", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u97_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u97_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s7_p1_m3_1", "暖和", "nuǎnhuo", "Hangat"),
            MatchPairItem("u97_s7_p1_m3_2", "脱", "tuō", "Melepas pakaian / sepatu")
        )
    ),

    Exercise(
        id = "u97_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hangat",
        sentenceWithBlank = "暖和 (________)",
        targetHanzi = "暖和",
        targetPinyin = "nuǎnhuo",
        correctAnswer = "nuanhuo",
        keyboardKeys = listOf("n", "u", "a", "h", "o", "e", "i", "g", "s", "t", "l", "m"),
        audioToSpeak = "暖和"
    ),

    Exercise(
        id = "u97_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melepas pakaian / sepatu",
        sentenceWithBlank = "脱 (________)",
        targetHanzi = "脱",
        targetPinyin = "tuō",
        correctAnswer = "tuo",
        keyboardKeys = listOf("t", "u", "o", "a", "e", "i", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "脱"
    ),

    Exercise(
        id = "u97_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 很 暖和。",
        targetPinyin = "Jīntiān tiānqì hěn nuǎnhuo.",
        targetTranslation = "Cuaca hari ini sangat hangat.",
        correctAnswer = "Cuaca hari ini sangat hangat.",
        audioToSpeak = "今天天气很暖和。",
        options = listOf(
            "Cuaca hari ini sangat hangat.",
            "Kami dua bersaudara tinggal bersama.",
            "Aku biasanya sangat sibuk.",
            "Dia selalu datang terlambat."
        )
    ),

    Exercise(
        id = "u97_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 脱 鞋 进来。",
        targetPinyin = "Qǐng tuō xié jìnlái.",
        targetTranslation = "Silakan lepas sepatu lalu masuk.",
        correctAnswer = "Silakan lepas sepatu lalu masuk.",
        illustrationRes = 0,
        audioToSpeak = "请脱鞋进来。",
        options = listOf(
            "Silakan lepas sepatu lalu masuk.",
            "Semua orang suka orang yang humoris.",
            "Cuaca hari ini sangat hangat.",
            "Di dalam kamar sangat hangat, lepas jaketmu saja."
        )
    ),

    Exercise(
        id = "u97_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini sangat hangat.",
        targetHanzi = "今天 天气 很 暖和。",
        targetPinyin = "Jīntiān tiānqì hěn nuǎnhuo.",
        wordChips = listOf("暖和。:nuǎnhuo.", "很:hěn", "天气:tiānqì", "今天:Jīntiān"),
        correctAnswer = "今天,天气,很,暖和。",
        illustrationRes = 0,
        audioToSpeak = "今天天气很暖和。"
    ),

    Exercise(
        id = "u97_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan lepas sepatu lalu masuk.",
        targetHanzi = "请 脱 鞋 进来。",
        targetPinyin = "Qǐng tuō xié jìnlái.",
        wordChips = listOf("进来。:jìnlái.", "请:Qǐng", "鞋:xié", "脱:tuō"),
        correctAnswer = "请,脱,鞋,进来。",
        audioToSpeak = "请脱鞋进来。"
    )
)

val bab97Stage7Part2Exercises = listOf(
    Exercise(
        id = "u97_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脱",
        targetPinyin = "tuō",
        targetTranslation = "Melepas pakaian / sepatu",
        correctAnswer = "Melepas pakaian / sepatu",
        audioToSpeak = "脱",
        pictureOptions = listOf(
            PictureOption("u97_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u97_s7_p2_opt1_3", "kemeja", "", R.drawable.art_food_cake, false),
            PictureOption("u97_s7_p2_opt1_1", "Melepas pakaian / sepatu", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u97_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u97_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暖和",
        targetPinyin = "nuǎnhuo",
        targetTranslation = "Hangat",
        correctAnswer = "Hangat",
        audioToSpeak = "暖和",
        pictureOptions = listOf(
            PictureOption("u97_s7_p2_q2_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u97_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_food_cake, false),
            PictureOption("u97_s7_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u97_s7_p2_q2_pc1_opt4", "Hangat", "", R.drawable.art_cloth_coat, true)
        )
    ),
    Exercise(
        id = "u97_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s7_p2_m2_1", "暖和", "nuǎnhuo", "Hangat"),
            MatchPairItem("u97_s7_p2_m2_2", "脱", "tuō", "Melepas pakaian / sepatu")
        )
    ),

    Exercise(
        id = "u97_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melepas pakaian / sepatu",
        sentenceWithBlank = "脱 (________)",
        targetHanzi = "脱",
        targetPinyin = "tuō",
        correctAnswer = "tuo",
        keyboardKeys = listOf("t", "u", "o", "a", "e", "i", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "脱"
    ),

    Exercise(
        id = "u97_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房间 里 很 暖和， 脱 外套吧。",
        targetPinyin = "Fángjiān lǐ hěn nuǎnhuo, tuō wàitàoba.",
        targetTranslation = "Di dalam kamar sangat hangat, lepas jaketmu saja.",
        correctAnswer = "Di dalam kamar sangat hangat, lepas jaketmu saja.",
        audioToSpeak = "房间里很暖和，脱外套吧。",
        options = listOf(
            "Di dalam kamar sangat hangat, lepas jaketmu saja.",
            "Aku biasanya sangat sibuk.",
            "Dia selalu datang terlambat.",
            "Akhir tahun perusahaan kami akan sangat sibuk."
        )
    ),

    Exercise(
        id = "u97_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 来 了， 天气 越来越 暖和。",
        targetPinyin = "Chūntiān lái le, tiānqì yuèláiyuè nuǎnhuo.",
        targetTranslation = "Musim semi sudah datang, cuaca semakin hangat.",
        correctAnswer = "Musim semi sudah datang, cuaca semakin hangat.",
        illustrationRes = 0,
        audioToSpeak = "春天来了，天气越来越暖和。",
        options = listOf(
            "Musim semi sudah datang, cuaca semakin hangat.",
            "Cuaca hari ini sangat hangat.",
            "Silakan lepas sepatu lalu masuk.",
            "Di dalam kamar sangat hangat, lepas jaketmu saja."
        )
    ),

    Exercise(
        id = "u97_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kamar sangat hangat, lepas jaketmu saja.",
        targetHanzi = "房间 里 很 暖和， 脱 外套吧。",
        targetPinyin = "Fángjiān lǐ hěn nuǎnhuo, tuō wàitàoba.",
        wordChips = listOf("里:lǐ", "脱:tuō", "很:hěn", "房间:Fángjiān", "暖和，:nuǎnhuo,", "外套吧。:wàitàoba."),
        correctAnswer = "房间,里,很,暖和，,脱,外套吧。",
        illustrationRes = 0,
        audioToSpeak = "房间里很暖和，脱外套吧。"
    ),

    Exercise(
        id = "u97_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi sudah datang, cuaca semakin hangat.",
        targetHanzi = "春天 来 了， 天气 越来越 暖和。",
        targetPinyin = "Chūntiān lái le, tiānqì yuèláiyuè nuǎnhuo.",
        wordChips = listOf("来:lái", "越来越:yuèláiyuè", "春天:Chūntiān", "天气:tiānqì", "了，:le,", "暖和。:nuǎnhuo."),
        correctAnswer = "春天,来,了，,天气,越来越,暖和。",
        audioToSpeak = "春天来了，天气越来越暖和。"
    )
)
