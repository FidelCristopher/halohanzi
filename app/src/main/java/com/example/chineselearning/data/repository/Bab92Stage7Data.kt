package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage7Part1Exercises = listOf(
    Exercise(
        id = "u92_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "所有人都来了。",
        targetPinyin = "Suǒyǒu rén dōu lái le.",
        targetTranslation = "Semua orang sudah datang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("来:lái", "所有:Suǒyǒu", "人:rén", "都:dōu", "了。:le."),
        correctAnswer = "所有,人,都,来,了。",
        audioToSpeak = "所有人都来了。"
    ),
    Exercise(
        id = "u92_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里卖很多食品。",
        targetPinyin = "Zhèlǐ mài hěnduō shípǐn.",
        targetTranslation = "Di sini menjual banyak makanan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("食品。:shípǐn.", "这里:Zhèlǐ", "卖:mài", "很多:hěnduō"),
        correctAnswer = "这里,卖,很多,食品。",
        audioToSpeak = "这里卖很多食品。"
    ),
    Exercise(
        id = "u92_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "所有人都来了。",
        targetPinyin = "Suǒyǒu rén dōu lái le.",
        targetTranslation = "Semua orang sudah datang.",
        sentenceWithBlank = "____ 人 都 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("所有:Suǒyǒu", "了。:le.", "来:lái", "人:rén"),
        correctAnswer = "所有,了。",
        audioToSpeak = "所有人都来了。"
    ),
    Exercise(
        id = "u92_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里卖很多食品。",
        targetPinyin = "Zhèlǐ mài hěnduō shípǐn.",
        targetTranslation = "Di sini menjual banyak makanan.",
        sentenceWithBlank = "____ 卖 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "食品。:shípǐn.", "卖:mài", "很多:hěnduō"),
        correctAnswer = "这里,食品。",
        audioToSpeak = "这里卖很多食品。"
    ),
    Exercise(
        id = "u92_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所有",
        targetPinyin = "suǒyǒu",
        targetTranslation = "Semua / seluruh",
        correctAnswer = "Semua / seluruh",
        audioToSpeak = "所有",
        pictureOptions = listOf(
            PictureOption("u92_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u92_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u92_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u92_s7_p1_opt1_1", "Semua / seluruh", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u92_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食品",
        targetPinyin = "shípǐn",
        targetTranslation = "Makanan / pangan",
        correctAnswer = "Makanan / pangan",
        audioToSpeak = "食品",
        pictureOptions = listOf(
            PictureOption("u92_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u92_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u92_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u92_s7_p1_opt2_1", "Makanan / pangan", "", R.drawable.art_action_eat, true)
        )
    ),

    Exercise(
        id = "u92_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s7_p1_m3_1", "所有", "suǒyǒu", "Semua / seluruh"),
            MatchPairItem("u92_s7_p1_m3_2", "食品", "shípǐn", "Makanan / pangan")
        )
    ),

    Exercise(
        id = "u92_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semua / seluruh",
        sentenceWithBlank = "所有 (________)",
        targetHanzi = "所有",
        targetPinyin = "suǒyǒu",
        correctAnswer = "suoyou",
        keyboardKeys = listOf("s", "u", "o", "y", "a", "e", "i", "n", "g", "h", "t", "l"),
        audioToSpeak = "所有"
    ),

    Exercise(
        id = "u92_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makanan / pangan",
        sentenceWithBlank = "食品 (________)",
        targetHanzi = "食品",
        targetPinyin = "shípǐn",
        correctAnswer = "shipin",
        keyboardKeys = listOf("s", "h", "i", "p", "n", "a", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "食品"
    ),

    Exercise(
        id = "u92_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "所有 人 都 来 了。",
        targetPinyin = "Suǒyǒu rén dōu lái le.",
        targetTranslation = "Semua orang sudah datang.",
        correctAnswer = "Semua orang sudah datang.",
        audioToSpeak = "所有人都来了。",
        options = listOf(
            "Semua orang sudah datang.",
            "Kamu hari ini bekerja sungguh melelahkan!",
            "Kami memiliki tiga kelompok kecil.",
            "Apa kewarganegaraannya?"
        )
    ),

    Exercise(
        id = "u92_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 卖 很多 食品。",
        targetPinyin = "Zhèlǐ mài hěnduō shípǐn.",
        targetTranslation = "Di sini menjual banyak makanan.",
        correctAnswer = "Di sini menjual banyak makanan.",
        illustrationRes = 0,
        audioToSpeak = "这里卖很多食品。",
        options = listOf(
            "Di sini menjual banyak makanan.",
            "Ternyata toko ini sangat terkenal.",
            "Semua orang sudah datang.",
            "Makanan di sini sangat segar."
        )
    ),

    Exercise(
        id = "u92_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang sudah datang.",
        targetHanzi = "所有 人 都 来 了。",
        targetPinyin = "Suǒyǒu rén dōu lái le.",
        wordChips = listOf("来:lái", "所有:Suǒyǒu", "人:rén", "都:dōu", "了。:le."),
        correctAnswer = "所有,人,都,来,了。",
        illustrationRes = 0,
        audioToSpeak = "所有人都来了。"
    ),

    Exercise(
        id = "u92_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini menjual banyak makanan.",
        targetHanzi = "这里 卖 很多 食品。",
        targetPinyin = "Zhèlǐ mài hěnduō shípǐn.",
        wordChips = listOf("食品。:shípǐn.", "这里:Zhèlǐ", "卖:mài", "很多:hěnduō"),
        correctAnswer = "这里,卖,很多,食品。",
        audioToSpeak = "这里卖很多食品。"
    )
)

val bab92Stage7Part2Exercises = listOf(
    Exercise(
        id = "u92_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食品",
        targetPinyin = "shípǐn",
        targetTranslation = "Makanan / pangan",
        correctAnswer = "Makanan / pangan",
        audioToSpeak = "食品",
        pictureOptions = listOf(
            PictureOption("u92_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u92_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u92_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u92_s7_p2_opt1_1", "Makanan / pangan", "", R.drawable.art_action_eat, true)
        )
    ),

    Exercise(
        id = "u92_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所有",
        targetPinyin = "suǒyǒu",
        targetTranslation = "Semua / seluruh",
        correctAnswer = "Semua / seluruh",
        audioToSpeak = "所有",
        pictureOptions = listOf(
            PictureOption("u92_s7_p2_q2_pc1_opt3", "Semua / seluruh", "", R.drawable.art_med_healthy, true),
            PictureOption("u92_s7_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u92_s7_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u92_s7_p2_q2_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u92_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s7_p2_m2_1", "所有", "suǒyǒu", "Semua / seluruh"),
            MatchPairItem("u92_s7_p2_m2_2", "食品", "shípǐn", "Makanan / pangan")
        )
    ),

    Exercise(
        id = "u92_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makanan / pangan",
        sentenceWithBlank = "食品 (________)",
        targetHanzi = "食品",
        targetPinyin = "shípǐn",
        correctAnswer = "shipin",
        keyboardKeys = listOf("s", "h", "i", "p", "n", "a", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "食品"
    ),

    Exercise(
        id = "u92_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 食品 很 新鲜。",
        targetPinyin = "Zhèlǐ de shípǐn hěn xīnxiān.",
        targetTranslation = "Makanan di sini sangat segar.",
        correctAnswer = "Makanan di sini sangat segar.",
        audioToSpeak = "这里的食品很新鲜。",
        options = listOf(
            "Makanan di sini sangat segar.",
            "Kami memiliki tiga kelompok kecil.",
            "Apa kewarganegaraannya?",
            "Kelompok kami memiliki lima teman sekelas."
        )
    ),

    Exercise(
        id = "u92_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 喜欢 所有 好吃 的 食品。",
        targetPinyin = "Wǒmen xǐhuan suǒyǒu hǎochī de shípǐn.",
        targetTranslation = "Kami menyukai semua makanan yang enak.",
        correctAnswer = "Kami menyukai semua makanan yang enak.",
        illustrationRes = 0,
        audioToSpeak = "我们喜欢所有好吃的食品。",
        options = listOf(
            "Kami menyukai semua makanan yang enak.",
            "Semua orang sudah datang.",
            "Di sini menjual banyak makanan.",
            "Makanan di sini sangat segar."
        )
    ),

    Exercise(
        id = "u92_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makanan di sini sangat segar.",
        targetHanzi = "这里 的 食品 很 新鲜。",
        targetPinyin = "Zhèlǐ de shípǐn hěn xīnxiān.",
        wordChips = listOf("的:de", "这里:Zhèlǐ", "新鲜。:xīnxiān.", "食品:shípǐn", "很:hěn"),
        correctAnswer = "这里,的,食品,很,新鲜。",
        illustrationRes = 0,
        audioToSpeak = "这里的食品很新鲜。"
    ),

    Exercise(
        id = "u92_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menyukai semua makanan yang enak.",
        targetHanzi = "我们 喜欢 所有 好吃 的 食品。",
        targetPinyin = "Wǒmen xǐhuan suǒyǒu hǎochī de shípǐn.",
        wordChips = listOf("的:de", "我们:Wǒmen", "好吃:hǎochī", "喜欢:xǐhuan", "所有:suǒyǒu", "食品。:shípǐn."),
        correctAnswer = "我们,喜欢,所有,好吃,的,食品。",
        audioToSpeak = "我们喜欢所有好吃的食品。"
    )
)
