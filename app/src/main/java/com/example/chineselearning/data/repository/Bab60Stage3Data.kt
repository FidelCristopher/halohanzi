package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage3Part1Exercises = listOf(
    Exercise(
        id = "u60_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请你解释一下。",
        targetPinyin = "Qǐng nǐ jiěshì yíxià.",
        targetTranslation = "Tolong jelaskan sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "一下。:yíxià.", "解释:jiěshì", "请:Qǐng"),
        correctAnswer = "请,你,解释,一下。",
        audioToSpeak = "请你解释一下。"
    ),
    Exercise(
        id = "u60_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我表示感谢。",
        targetPinyin = "Wǒ biǎoshì gǎnxiè.",
        targetTranslation = "Saya menyatakan terima kasih.",
        dialogueSpeakerText = "这是给你的，请收下。",
        dialogueSpeakerPinyin = "Zhè shì gěi nǐ de, qǐng shōuxià.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "表示:biǎoshì", "感谢。:gǎnxiè."),
        correctAnswer = "我,表示,感谢。",
        audioToSpeak = "我表示感谢。"
    ),
    Exercise(
        id = "u60_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请你解释一下。",
        targetPinyin = "Qǐng nǐ jiěshì yíxià.",
        targetTranslation = "Tolong jelaskan sebentar.",
        sentenceWithBlank = "____ 你 解释 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一下。:yíxià.", "你:nǐ", "解释:jiěshì"),
        correctAnswer = "请,一下。",
        audioToSpeak = "请你解释一下。"
    ),
    Exercise(
        id = "u60_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我表示感谢。",
        targetPinyin = "Wǒ biǎoshì gǎnxiè.",
        targetTranslation = "Saya menyatakan terima kasih.",
        sentenceWithBlank = "____ 表示 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "感谢。:gǎnxiè.", "表示:biǎoshì", "你:nǐ"),
        correctAnswer = "我,感谢。",
        audioToSpeak = "我表示感谢。"
    ),
    Exercise(
        id = "u60_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表示",
        targetPinyin = "biǎoshì",
        targetTranslation = "Menyatakan",
        correctAnswer = "Menyatakan",
        audioToSpeak = "表示",
        pictureOptions = listOf(
            PictureOption("u60_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u60_s3_p1_opt1_1", "Menyatakan", "", R.drawable.art_time_clock, true),
            PictureOption("u60_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u60_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u60_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解释",
        targetPinyin = "jiěshì",
        targetTranslation = "Menjelaskan",
        correctAnswer = "Menjelaskan",
        audioToSpeak = "解释",
        pictureOptions = listOf(
            PictureOption("u60_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u60_s3_p1_opt2_1", "Menjelaskan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u60_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u60_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u60_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说明",
        targetPinyin = "shuōmíng",
        targetTranslation = "Menjelaskan / petunjuk",
        correctAnswer = "Menjelaskan / petunjuk",
        audioToSpeak = "说明",
        pictureOptions = listOf(
            PictureOption("u60_s3_p1_q3_pc1_opt2", "Menjelaskan / petunjuk", "", R.drawable.art_search_magnifier, true),
            PictureOption("u60_s3_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u60_s3_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u60_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u60_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s3_p1_m3_1", "表示", "biǎoshì", "Menyatakan"),
            MatchPairItem("u60_s3_p1_m3_2", "解释", "jiěshì", "Menjelaskan"),
            MatchPairItem("u60_s3_p1_m3_3", "说明", "shuōmíng", "Menjelaskan / petunjuk")
        )
    ),

    Exercise(
        id = "u60_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyatakan",
        sentenceWithBlank = "表示 (________)",
        targetHanzi = "表示",
        targetPinyin = "biǎoshì",
        correctAnswer = "biaoshi",
        keyboardKeys = listOf("b", "i", "a", "o", "s", "h", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "表示"
    ),

    Exercise(
        id = "u60_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjelaskan",
        sentenceWithBlank = "解释 (________)",
        targetHanzi = "解释",
        targetPinyin = "jiěshì",
        correctAnswer = "jieshi",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "解释"
    ),

    Exercise(
        id = "u60_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 你 解释 一下。",
        targetPinyin = "Qǐng nǐ jiěshì yíxià.",
        targetTranslation = "Tolong jelaskan sebentar.",
        correctAnswer = "Tolong jelaskan sebentar.",
        audioToSpeak = "请你解释一下。",
        options = listOf(
            "Tolong jelaskan sebentar.",
            "Saat mengulang pelajaran harus melihat poin utama.",
            "Saya menyatakan terima kasih.",
            "Guru menjelaskan kata ini kepada kami."
        )
    ),

    Exercise(
        id = "u60_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 表示 感谢。",
        targetPinyin = "Wǒ biǎoshì gǎnxiè.",
        targetTranslation = "Saya menyatakan terima kasih.",
        correctAnswer = "Saya menyatakan terima kasih.",
        illustrationRes = 0,
        audioToSpeak = "我表示感谢。",
        options = listOf(
            "Saya menyatakan terima kasih.",
            "Jawabanmu benar!",
            "Tolong segera balas saya.",
            "Apa jawaban dari pertanyaan ini?"
        )
    ),

    Exercise(
        id = "u60_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jelaskan sebentar.",
        targetHanzi = "请 你 解释 一下。",
        targetPinyin = "Qǐng nǐ jiěshì yíxià.",
        wordChips = listOf("你:nǐ", "一下。:yíxià.", "解释:jiěshì", "请:Qǐng"),
        correctAnswer = "请,你,解释,一下。",
        illustrationRes = 0,
        audioToSpeak = "请你解释一下。"
    ),

    Exercise(
        id = "u60_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menyatakan terima kasih.",
        targetHanzi = "我 表示 感谢。",
        targetPinyin = "Wǒ biǎoshì gǎnxiè.",
        wordChips = listOf("我:Wǒ", "表示:biǎoshì", "感谢。:gǎnxiè."),
        correctAnswer = "我,表示,感谢。",
        audioToSpeak = "我表示感谢。"
    )
)

val bab60Stage3Part2Exercises = listOf(
    Exercise(
        id = "u60_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解释",
        targetPinyin = "jiěshì",
        targetTranslation = "Menjelaskan",
        correctAnswer = "Menjelaskan",
        audioToSpeak = "解释",
        pictureOptions = listOf(
            PictureOption("u60_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u60_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u60_s3_p2_opt1_1", "Menjelaskan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u60_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u60_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说明",
        targetPinyin = "shuōmíng",
        targetTranslation = "Menjelaskan / petunjuk",
        correctAnswer = "Menjelaskan / petunjuk",
        audioToSpeak = "说明",
        pictureOptions = listOf(
            PictureOption("u60_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u60_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u60_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u60_s3_p2_opt2_1", "Menjelaskan / petunjuk", "", R.drawable.art_search_magnifier, true)
        )
    ),

    Exercise(
        id = "u60_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表示",
        targetPinyin = "biǎoshì",
        targetTranslation = "Menyatakan",
        correctAnswer = "Menyatakan",
        audioToSpeak = "表示",
        pictureOptions = listOf(
            PictureOption("u60_s3_p2_q3_pc1_opt1", "Menyatakan", "", R.drawable.art_time_clock, true),
            PictureOption("u60_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u60_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u60_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u60_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s3_p2_m3_1", "表示", "biǎoshì", "Menyatakan"),
            MatchPairItem("u60_s3_p2_m3_2", "解释", "jiěshì", "Menjelaskan"),
            MatchPairItem("u60_s3_p2_m3_3", "说明", "shuōmíng", "Menjelaskan / petunjuk")
        )
    ),

    Exercise(
        id = "u60_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjelaskan",
        sentenceWithBlank = "解释 (________)",
        targetHanzi = "解释",
        targetPinyin = "jiěshì",
        correctAnswer = "jieshi",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "解释"
    ),

    Exercise(
        id = "u60_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjelaskan / petunjuk",
        sentenceWithBlank = "说明 (________)",
        targetHanzi = "说明",
        targetPinyin = "shuōmíng",
        correctAnswer = "shuoming",
        keyboardKeys = listOf("s", "h", "u", "o", "m", "i", "n", "g", "a", "e", "t", "l"),
        audioToSpeak = "说明"
    ),

    Exercise(
        id = "u60_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 给 我们 解释 这个 词。",
        targetPinyin = "Lǎoshī gěi wǒmen jiěshì zhège cí.",
        targetTranslation = "Guru menjelaskan kata ini kepada kami.",
        correctAnswer = "Guru menjelaskan kata ini kepada kami.",
        audioToSpeak = "老师给我们解释这个词。",
        options = listOf(
            "Guru menjelaskan kata ini kepada kami.",
            "Tolong jelaskan sebentar.",
            "Saya menyatakan terima kasih.",
            "Tolong lihat dulu petunjuk ini."
        )
    ),

    Exercise(
        id = "u60_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 先 看 这 份 说明。",
        targetPinyin = "Qǐng xiān kàn zhè fèn shuōmíng.",
        targetTranslation = "Tolong lihat dulu petunjuk ini.",
        correctAnswer = "Tolong lihat dulu petunjuk ini.",
        illustrationRes = 0,
        audioToSpeak = "请先看这份说明。",
        options = listOf(
            "Tolong lihat dulu petunjuk ini.",
            "Tolong segera balas saya.",
            "Apa jawaban dari pertanyaan ini?",
            "Saya belum menerima balasannya."
        )
    ),

    Exercise(
        id = "u60_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menjelaskan kata ini kepada kami.",
        targetHanzi = "老师 给 我们 解释 这个 词。",
        targetPinyin = "Lǎoshī gěi wǒmen jiěshì zhège cí.",
        wordChips = listOf("解释:jiěshì", "我们:wǒmen", "词。:cí.", "给:gěi", "老师:Lǎoshī", "这个:zhège"),
        correctAnswer = "老师,给,我们,解释,这个,词。",
        illustrationRes = 0,
        audioToSpeak = "老师给我们解释这个词。"
    ),

    Exercise(
        id = "u60_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong lihat dulu petunjuk ini.",
        targetHanzi = "请 先 看 这 份 说明。",
        targetPinyin = "Qǐng xiān kàn zhè fèn shuōmíng.",
        wordChips = listOf("说明。:shuōmíng.", "这:zhè", "份:fèn", "先:xiān", "请:Qǐng", "看:kàn"),
        correctAnswer = "请,先,看,这,份,说明。",
        audioToSpeak = "请先看这份说明。"
    )
)
