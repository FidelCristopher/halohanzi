package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab118Stage5Part1Exercises = listOf(
    Exercise(
        id = "u118_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸最近很忙碌。",
        targetPinyin = "Bàba zuìjìn hěn mánglù.",
        targetTranslation = "Ayah akhir-akhir ini sangat sibuk.",
        dialogueSpeakerText = "火车停留十分钟。",
        dialogueSpeakerPinyin = "Huǒchē tíngliú shí fēnzhōng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("忙碌。:mánglù.", "最近:zuìjìn", "很:hěn", "爸爸:Bàba"),
        correctAnswer = "爸爸,最近,很,忙碌。",
        audioToSpeak = "爸爸最近很忙碌。"
    ),
    Exercise(
        id = "u118_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "火车停留十分钟。",
        targetPinyin = "Huǒchē tíngliú shí fēnzhōng.",
        targetTranslation = "Kereta berhenti sepuluh menit.",
        dialogueSpeakerText = "爸爸最近很忙碌。",
        dialogueSpeakerPinyin = "Bàba zuìjìn hěn mánglù.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("十:shí", "火车:Huǒchē", "分钟。:fēnzhōng.", "停留:tíngliú"),
        correctAnswer = "火车,停留,十,分钟。",
        audioToSpeak = "火车停留十分钟。"
    ),
    Exercise(
        id = "u118_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸最近很忙碌。",
        targetPinyin = "Bàba zuìjìn hěn mánglù.",
        targetTranslation = "Ayah akhir-akhir ini sangat sibuk.",
        sentenceWithBlank = "____ 最近 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "忙碌。:mánglù.", "最近:zuìjìn", "很:hěn"),
        correctAnswer = "爸爸,忙碌。",
        audioToSpeak = "爸爸最近很忙碌。"
    ),
    Exercise(
        id = "u118_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "火车停留十分钟。",
        targetPinyin = "Huǒchē tíngliú shí fēnzhōng.",
        targetTranslation = "Kereta berhenti sepuluh menit.",
        sentenceWithBlank = "____ 停留 十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("火车:Huǒchē", "分钟。:fēnzhōng.", "十:shí", "停留:tíngliú"),
        correctAnswer = "火车,分钟。",
        audioToSpeak = "火车停留十分钟。"
    ),
    Exercise(
        id = "u118_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忙碌",
        targetPinyin = "mánglù",
        targetTranslation = "Sibuk",
        correctAnswer = "Sibuk",
        audioToSpeak = "忙碌",
        pictureOptions = listOf(
            PictureOption("u118_s5_p1_opt1_1", "Sibuk", "", R.drawable.art_rel_aunt, true),
            PictureOption("u118_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u118_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u118_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停留",
        targetPinyin = "tíngliú",
        targetTranslation = "Singgah / berhenti sementara",
        correctAnswer = "Singgah / berhenti sementara",
        audioToSpeak = "停留",
        pictureOptions = listOf(
            PictureOption("u118_s5_p1_opt2_1", "Singgah / berhenti sementara", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u118_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u118_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u118_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u118_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s5_p1_m3_1", "忙碌", "mánglù", "Sibuk"),
            MatchPairItem("u118_s5_p1_m3_2", "停留", "tíngliú", "Singgah / berhenti sementara")
        )
    ),

    Exercise(
        id = "u118_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sibuk",
        sentenceWithBlank = "忙碌 (________)",
        targetHanzi = "忙碌",
        targetPinyin = "mánglù",
        correctAnswer = "manglu",
        keyboardKeys = listOf("m", "a", "n", "g", "l", "u", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "忙碌"
    ),

    Exercise(
        id = "u118_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Singgah / berhenti sementara",
        sentenceWithBlank = "停留 (________)",
        targetHanzi = "停留",
        targetPinyin = "tíngliú",
        correctAnswer = "tingliu",
        keyboardKeys = listOf("t", "i", "n", "g", "l", "u", "a", "e", "o", "h", "s", "m"),
        audioToSpeak = "停留"
    ),

    Exercise(
        id = "u118_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 最近 很 忙碌。",
        targetPinyin = "Bàba zuìjìn hěn mánglù.",
        targetTranslation = "Ayah akhir-akhir ini sangat sibuk.",
        correctAnswer = "Ayah akhir-akhir ini sangat sibuk.",
        audioToSpeak = "爸爸最近很忙碌。",
        options = listOf(
            "Ayah akhir-akhir ini sangat sibuk.",
            "Sup tahu buatan ibu sangat lezat.",
            "Postur tubuhnya sangat bagus.",
            "Penggaris ini panjangnya dua puluh sentimeter."
        )
    ),

    Exercise(
        id = "u118_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "火车 停留 十 分钟。",
        targetPinyin = "Huǒchē tíngliú shí fēnzhōng.",
        targetTranslation = "Kereta berhenti sepuluh menit.",
        correctAnswer = "Kereta berhenti sepuluh menit.",
        illustrationRes = 0,
        audioToSpeak = "火车停留十分钟。",
        options = listOf(
            "Kereta berhenti sepuluh menit.",
            "Kami singgah di kota ini selama tiga hari.",
            "Meskipun pekerjaan sangat sibuk tetapi sangat menyenangkan.",
            "Guru menekankan keselamatan."
        )
    ),

    Exercise(
        id = "u118_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah akhir-akhir ini sangat sibuk.",
        targetHanzi = "爸爸 最近 很 忙碌。",
        targetPinyin = "Bàba zuìjìn hěn mánglù.",
        wordChips = listOf("忙碌。:mánglù.", "最近:zuìjìn", "很:hěn", "爸爸:Bàba"),
        correctAnswer = "爸爸,最近,很,忙碌。",
        illustrationRes = 0,
        audioToSpeak = "爸爸最近很忙碌。"
    ),

    Exercise(
        id = "u118_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta berhenti sepuluh menit.",
        targetHanzi = "火车 停留 十 分钟。",
        targetPinyin = "Huǒchē tíngliú shí fēnzhōng.",
        wordChips = listOf("十:shí", "火车:Huǒchē", "分钟。:fēnzhōng.", "停留:tíngliú"),
        correctAnswer = "火车,停留,十,分钟。",
        audioToSpeak = "火车停留十分钟。"
    )
)

val bab118Stage5Part2Exercises = listOf(
    Exercise(
        id = "u118_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停留",
        targetPinyin = "tíngliú",
        targetTranslation = "Singgah / berhenti sementara",
        correctAnswer = "Singgah / berhenti sementara",
        audioToSpeak = "停留",
        pictureOptions = listOf(
            PictureOption("u118_s5_p2_opt1_1", "Singgah / berhenti sementara", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u118_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u118_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u118_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u118_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忙碌",
        targetPinyin = "mánglù",
        targetTranslation = "Sibuk",
        correctAnswer = "Sibuk",
        audioToSpeak = "忙碌",
        pictureOptions = listOf(
            PictureOption("u118_s5_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u118_s5_p2_q2_pc1_opt2", "Sibuk", "", R.drawable.art_rel_aunt, true),
            PictureOption("u118_s5_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s5_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u118_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s5_p2_m2_1", "忙碌", "mánglù", "Sibuk"),
            MatchPairItem("u118_s5_p2_m2_2", "停留", "tíngliú", "Singgah / berhenti sementara")
        )
    ),

    Exercise(
        id = "u118_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Singgah / berhenti sementara",
        sentenceWithBlank = "停留 (________)",
        targetHanzi = "停留",
        targetPinyin = "tíngliú",
        correctAnswer = "tingliu",
        keyboardKeys = listOf("t", "i", "n", "g", "l", "u", "a", "e", "o", "h", "s", "m"),
        audioToSpeak = "停留"
    ),

    Exercise(
        id = "u118_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 在 这个 城市 停留了 三天。",
        targetPinyin = "Wǒmen zài zhège chéngshì tíngliúle sāntiān.",
        targetTranslation = "Kami singgah di kota ini selama tiga hari.",
        correctAnswer = "Kami singgah di kota ini selama tiga hari.",
        audioToSpeak = "我们在这个城市停留了三天。",
        options = listOf(
            "Kami singgah di kota ini selama tiga hari.",
            "Postur tubuhnya sangat bagus.",
            "Penggaris ini panjangnya dua puluh sentimeter.",
            "Usianya kira-kira sekitar tiga puluh tahun."
        )
    ),

    Exercise(
        id = "u118_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 工作 很忙碌 但是 很 开心。",
        targetPinyin = "Suīrán gōngzuò hěnmánglù dànshì hěn kāixīn.",
        targetTranslation = "Meskipun pekerjaan sangat sibuk tetapi sangat menyenangkan.",
        correctAnswer = "Meskipun pekerjaan sangat sibuk tetapi sangat menyenangkan.",
        illustrationRes = 0,
        audioToSpeak = "虽然工作很忙碌但是很开心。",
        options = listOf(
            "Meskipun pekerjaan sangat sibuk tetapi sangat menyenangkan.",
            "Kami singgah di kota ini selama tiga hari.",
            "Guru menekankan keselamatan.",
            "Semua orang satu per satu menyatakan setuju."
        )
    ),

    Exercise(
        id = "u118_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami singgah di kota ini selama tiga hari.",
        targetHanzi = "我们 在 这个 城市 停留了 三天。",
        targetPinyin = "Wǒmen zài zhège chéngshì tíngliúle sāntiān.",
        wordChips = listOf("在:zài", "我们:Wǒmen", "停留了:tíngliúle", "三天。:sāntiān.", "城市:chéngshì", "这个:zhège"),
        correctAnswer = "我们,在,这个,城市,停留了,三天。",
        illustrationRes = 0,
        audioToSpeak = "我们在这个城市停留了三天。"
    ),

    Exercise(
        id = "u118_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun pekerjaan sangat sibuk tetapi sangat menyenangkan.",
        targetHanzi = "虽然 工作 很忙碌 但是 很 开心。",
        targetPinyin = "Suīrán gōngzuò hěnmánglù dànshì hěn kāixīn.",
        wordChips = listOf("工作:gōngzuò", "虽然:Suīrán", "很:hěn", "但是:dànshì", "很忙碌:hěnmánglù", "开心。:kāixīn."),
        correctAnswer = "虽然,工作,很忙碌,但是,很,开心。",
        audioToSpeak = "虽然工作很忙碌但是很开心。"
    )
)
