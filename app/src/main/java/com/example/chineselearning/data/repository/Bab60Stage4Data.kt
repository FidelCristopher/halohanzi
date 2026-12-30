package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage4Part1Exercises = listOf(
    Exercise(
        id = "u60_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你答对了！",
        targetPinyin = "Nǐ dá duì le!",
        targetTranslation = "Jawabanmu benar!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("对:duì", "了！:le!", "答:dá", "你:Nǐ"),
        correctAnswer = "你,答,对,了！",
        audioToSpeak = "你答对了！"
    ),
    Exercise(
        id = "u60_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请快回复我。",
        targetPinyin = "Qǐng kuài huífù wǒ.",
        targetTranslation = "Tolong segera balas saya.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我。:wǒ.", "快:kuài", "回复:huífù", "请:Qǐng"),
        correctAnswer = "请,快,回复,我。",
        audioToSpeak = "请快回复我。"
    ),
    Exercise(
        id = "u60_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你答对了！",
        targetPinyin = "Nǐ dá duì le!",
        targetTranslation = "Jawabanmu benar!",
        sentenceWithBlank = "____ 答 对 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了！:le!", "对:duì", "答:dá"),
        correctAnswer = "你,了！",
        audioToSpeak = "你答对了！"
    ),
    Exercise(
        id = "u60_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请快回复我。",
        targetPinyin = "Qǐng kuài huífù wǒ.",
        targetTranslation = "Tolong segera balas saya.",
        sentenceWithBlank = "____ 快 回复 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "我。:wǒ.", "快:kuài", "回复:huífù"),
        correctAnswer = "请,我。",
        audioToSpeak = "请快回复我。"
    ),
    Exercise(
        id = "u60_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答",
        targetPinyin = "dá",
        targetTranslation = "Menjawab",
        correctAnswer = "Menjawab",
        audioToSpeak = "答",
        pictureOptions = listOf(
            PictureOption("u60_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u60_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u60_s4_p1_opt1_1", "Menjawab", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u60_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u60_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答案",
        targetPinyin = "dá'àn",
        targetTranslation = "Jawaban / solusi",
        correctAnswer = "Jawaban / solusi",
        audioToSpeak = "答案",
        pictureOptions = listOf(
            PictureOption("u60_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u60_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u60_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u60_s4_p1_opt2_1", "Jawaban / solusi", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u60_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回复",
        targetPinyin = "huífù",
        targetTranslation = "Membalas",
        correctAnswer = "Membalas",
        audioToSpeak = "回复",
        pictureOptions = listOf(
            PictureOption("u60_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u60_s4_p1_q3_pc1_opt2", "Membalas", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u60_s4_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u60_s4_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u60_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s4_p1_m3_1", "答", "dá", "Menjawab"),
            MatchPairItem("u60_s4_p1_m3_2", "答案", "dá'àn", "Jawaban / solusi"),
            MatchPairItem("u60_s4_p1_m3_3", "回复", "huífù", "Membalas")
        )
    ),

    Exercise(
        id = "u60_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjawab",
        sentenceWithBlank = "答 (________)",
        targetHanzi = "答",
        targetPinyin = "dá",
        correctAnswer = "da",
        keyboardKeys = listOf("d", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "答"
    ),

    Exercise(
        id = "u60_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jawaban / solusi",
        sentenceWithBlank = "答案 (________)",
        targetHanzi = "答案",
        targetPinyin = "dá'àn",
        correctAnswer = "daan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "答案"
    ),

    Exercise(
        id = "u60_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 答 对 了！",
        targetPinyin = "Nǐ dá duì le!",
        targetTranslation = "Jawabanmu benar!",
        correctAnswer = "Jawabanmu benar!",
        audioToSpeak = "你答对了！",
        options = listOf(
            "Jawabanmu benar!",
            "Saya menyatakan terima kasih.",
            "Guru menjelaskan kata ini kepada kami.",
            "Tolong lihat dulu petunjuk ini."
        )
    ),

    Exercise(
        id = "u60_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 快 回复 我。",
        targetPinyin = "Qǐng kuài huífù wǒ.",
        targetTranslation = "Tolong segera balas saya.",
        correctAnswer = "Tolong segera balas saya.",
        illustrationRes = 0,
        audioToSpeak = "请快回复我。",
        options = listOf(
            "Tolong segera balas saya.",
            "Saya belum menerima balasannya.",
            "Saya menerima saranmu.",
            "Dia menolak saya."
        )
    ),

    Exercise(
        id = "u60_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jawabanmu benar!",
        targetHanzi = "你 答 对 了！",
        targetPinyin = "Nǐ dá duì le!",
        wordChips = listOf("对:duì", "了！:le!", "答:dá", "你:Nǐ"),
        correctAnswer = "你,答,对,了！",
        illustrationRes = 0,
        audioToSpeak = "你答对了！"
    ),

    Exercise(
        id = "u60_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong segera balas saya.",
        targetHanzi = "请 快 回复 我。",
        targetPinyin = "Qǐng kuài huífù wǒ.",
        wordChips = listOf("我。:wǒ.", "快:kuài", "回复:huífù", "请:Qǐng"),
        correctAnswer = "请,快,回复,我。",
        audioToSpeak = "请快回复我。"
    )
)

val bab60Stage4Part2Exercises = listOf(
    Exercise(
        id = "u60_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答案",
        targetPinyin = "dá'àn",
        targetTranslation = "Jawaban / solusi",
        correctAnswer = "Jawaban / solusi",
        audioToSpeak = "答案",
        pictureOptions = listOf(
            PictureOption("u60_s4_p2_opt1_1", "Jawaban / solusi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u60_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u60_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u60_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u60_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回复",
        targetPinyin = "huífù",
        targetTranslation = "Membalas",
        correctAnswer = "Membalas",
        audioToSpeak = "回复",
        pictureOptions = listOf(
            PictureOption("u60_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u60_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u60_s4_p2_opt2_1", "Membalas", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u60_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u60_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答",
        targetPinyin = "dá",
        targetTranslation = "Menjawab",
        correctAnswer = "Menjawab",
        audioToSpeak = "答",
        pictureOptions = listOf(
            PictureOption("u60_s4_p2_q3_pc1_opt2", "Menjawab", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u60_s4_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u60_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u60_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u60_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s4_p2_m3_1", "答", "dá", "Menjawab"),
            MatchPairItem("u60_s4_p2_m3_2", "答案", "dá'àn", "Jawaban / solusi"),
            MatchPairItem("u60_s4_p2_m3_3", "回复", "huífù", "Membalas")
        )
    ),

    Exercise(
        id = "u60_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jawaban / solusi",
        sentenceWithBlank = "答案 (________)",
        targetHanzi = "答案",
        targetPinyin = "dá'àn",
        correctAnswer = "daan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "答案"
    ),

    Exercise(
        id = "u60_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membalas",
        sentenceWithBlank = "回复 (________)",
        targetHanzi = "回复",
        targetPinyin = "huífù",
        correctAnswer = "huifu",
        keyboardKeys = listOf("h", "u", "i", "f", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "回复"
    ),

    Exercise(
        id = "u60_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 问题 的 答案 是 什么？",
        targetPinyin = "Zhège wèntí de dá'àn shì shénme?",
        targetTranslation = "Apa jawaban dari pertanyaan ini?",
        correctAnswer = "Apa jawaban dari pertanyaan ini?",
        audioToSpeak = "这个问题的答案是什么？",
        options = listOf(
            "Apa jawaban dari pertanyaan ini?",
            "Guru menjelaskan kata ini kepada kami.",
            "Tolong lihat dulu petunjuk ini.",
            "Jawabanmu benar!"
        )
    ),

    Exercise(
        id = "u60_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 还没 收到 他 的 回复。",
        targetPinyin = "Wǒ háiméi shōudào tā de huífù.",
        targetTranslation = "Saya belum menerima balasannya.",
        correctAnswer = "Saya belum menerima balasannya.",
        illustrationRes = 0,
        audioToSpeak = "我还没收到他的回复。",
        options = listOf(
            "Saya belum menerima balasannya.",
            "Saya menerima saranmu.",
            "Dia menolak saya.",
            "Saya menyarankan kita berangkat lebih awal besok."
        )
    ),

    Exercise(
        id = "u60_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apa jawaban dari pertanyaan ini?",
        targetHanzi = "这个 问题 的 答案 是 什么？",
        targetPinyin = "Zhège wèntí de dá'àn shì shénme?",
        wordChips = listOf("是:shì", "答案:dá'àn", "这个:Zhège", "问题:wèntí", "的:de", "什么？:shénme?"),
        correctAnswer = "这个,问题,的,答案,是,什么？",
        illustrationRes = 0,
        audioToSpeak = "这个问题的答案是什么？"
    ),

    Exercise(
        id = "u60_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya belum menerima balasannya.",
        targetHanzi = "我 还没 收到 他 的 回复。",
        targetPinyin = "Wǒ háiméi shōudào tā de huífù.",
        wordChips = listOf("他:tā", "还没:háiméi", "回复。:huífù.", "的:de", "收到:shōudào", "我:Wǒ"),
        correctAnswer = "我,还没,收到,他,的,回复。",
        audioToSpeak = "我还没收到他的回复。"
    )
)
