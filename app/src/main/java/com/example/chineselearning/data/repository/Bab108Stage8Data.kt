package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab108Stage8Part1Exercises = listOf(
    Exercise(
        id = "u108_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要深入了解。",
        targetPinyin = "Wǒmen yào shēnrù liǎojiě.",
        targetTranslation = "Kita harus memahami secara mendalam.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了解。:liǎojiě.", "深入:shēnrù", "要:yào", "我们:Wǒmen"),
        correctAnswer = "我们,要,深入,了解。",
        audioToSpeak = "我们要深入了解。"
    ),
    Exercise(
        id = "u108_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机已经很普及。",
        targetPinyin = "Shǒujī yǐjīng hěn pǔjí.",
        targetTranslation = "Ponsel sudah sangat meluas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "普及。:pǔjí.", "手机:Shǒujī", "已经:yǐjīng"),
        correctAnswer = "手机,已经,很,普及。",
        audioToSpeak = "手机已经很普及。"
    ),
    Exercise(
        id = "u108_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要深入了解。",
        targetPinyin = "Wǒmen yào shēnrù liǎojiě.",
        targetTranslation = "Kita harus memahami secara mendalam.",
        sentenceWithBlank = "____ 要 深入 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "了解。:liǎojiě.", "深入:shēnrù", "要:yào"),
        correctAnswer = "我们,了解。",
        audioToSpeak = "我们要深入了解。"
    ),
    Exercise(
        id = "u108_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机已经很普及。",
        targetPinyin = "Shǒujī yǐjīng hěn pǔjí.",
        targetTranslation = "Ponsel sudah sangat meluas.",
        sentenceWithBlank = "____ 已经 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "普及。:pǔjí.", "很:hěn", "已经:yǐjīng"),
        correctAnswer = "手机,普及。",
        audioToSpeak = "手机已经很普及。"
    ),
    Exercise(
        id = "u108_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深入",
        targetPinyin = "shēnrù",
        targetTranslation = "Mendalam / menyeluruh",
        correctAnswer = "Mendalam / menyeluruh",
        audioToSpeak = "深入",
        pictureOptions = listOf(
            PictureOption("u108_s8_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u108_s8_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u108_s8_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u108_s8_p1_opt1_1", "Mendalam / menyeluruh", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u108_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普及",
        targetPinyin = "pǔjí",
        targetTranslation = "Menyebarluaskan / meluas",
        correctAnswer = "Menyebarluaskan / meluas",
        audioToSpeak = "普及",
        pictureOptions = listOf(
            PictureOption("u108_s8_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u108_s8_p1_opt2_1", "Menyebarluaskan / meluas", "", R.drawable.art_work_clipboard, true),
            PictureOption("u108_s8_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u108_s8_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u108_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s8_p1_m3_1", "深入", "shēnrù", "Mendalam / menyeluruh"),
            MatchPairItem("u108_s8_p1_m3_2", "普及", "pǔjí", "Menyebarluaskan / meluas")
        )
    ),

    Exercise(
        id = "u108_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendalam / menyeluruh",
        sentenceWithBlank = "深入 (________)",
        targetHanzi = "深入",
        targetPinyin = "shēnrù",
        correctAnswer = "shenru",
        keyboardKeys = listOf("s", "h", "e", "n", "r", "u", "a", "i", "o", "g", "t", "l"),
        audioToSpeak = "深入"
    ),

    Exercise(
        id = "u108_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebarluaskan / meluas",
        sentenceWithBlank = "普及 (________)",
        targetHanzi = "普及",
        targetPinyin = "pǔjí",
        correctAnswer = "puji",
        keyboardKeys = listOf("p", "u", "j", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "普及"
    ),

    Exercise(
        id = "u108_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 深入 了解。",
        targetPinyin = "Wǒmen yào shēnrù liǎojiě.",
        targetTranslation = "Kita harus memahami secara mendalam.",
        correctAnswer = "Kita harus memahami secara mendalam.",
        audioToSpeak = "我们要深入了解。",
        options = listOf(
            "Kita harus memahami secara mendalam.",
            "Kami pergi menjenguk nenek.",
            "Akhir pekan aku berencana mengunjungi guru.",
            "Semoga harapan ulang tahunmu segera terwujud."
        )
    ),

    Exercise(
        id = "u108_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "手机 已经 很 普及。",
        targetPinyin = "Shǒujī yǐjīng hěn pǔjí.",
        targetTranslation = "Ponsel sudah sangat meluas.",
        correctAnswer = "Ponsel sudah sangat meluas.",
        illustrationRes = 0,
        audioToSpeak = "手机已经很普及。",
        options = listOf(
            "Ponsel sudah sangat meluas.",
            "Di musim dingin air sungai membeku menjadi es.",
            "Dia belajar melebihi tiga jam setiap hari.",
            "Kita harus memahami secara mendalam."
        )
    ),

    Exercise(
        id = "u108_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus memahami secara mendalam.",
        targetHanzi = "我们 要 深入 了解。",
        targetPinyin = "Wǒmen yào shēnrù liǎojiě.",
        wordChips = listOf("了解。:liǎojiě.", "深入:shēnrù", "要:yào", "我们:Wǒmen"),
        correctAnswer = "我们,要,深入,了解。",
        illustrationRes = 0,
        audioToSpeak = "我们要深入了解。"
    ),

    Exercise(
        id = "u108_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel sudah sangat meluas.",
        targetHanzi = "手机 已经 很 普及。",
        targetPinyin = "Shǒujī yǐjīng hěn pǔjí.",
        wordChips = listOf("很:hěn", "普及。:pǔjí.", "手机:Shǒujī", "已经:yǐjīng"),
        correctAnswer = "手机,已经,很,普及。",
        audioToSpeak = "手机已经很普及。"
    )
)

val bab108Stage8Part2Exercises = listOf(
    Exercise(
        id = "u108_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普及",
        targetPinyin = "pǔjí",
        targetTranslation = "Menyebarluaskan / meluas",
        correctAnswer = "Menyebarluaskan / meluas",
        audioToSpeak = "普及",
        pictureOptions = listOf(
            PictureOption("u108_s8_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u108_s8_p2_opt1_1", "Menyebarluaskan / meluas", "", R.drawable.art_work_clipboard, true),
            PictureOption("u108_s8_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u108_s8_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u108_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深入",
        targetPinyin = "shēnrù",
        targetTranslation = "Mendalam / menyeluruh",
        correctAnswer = "Mendalam / menyeluruh",
        audioToSpeak = "深入",
        pictureOptions = listOf(
            PictureOption("u108_s8_p2_q2_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u108_s8_p2_q2_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u108_s8_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u108_s8_p2_q2_pc1_opt4", "Mendalam / menyeluruh", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u108_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s8_p2_m2_1", "深入", "shēnrù", "Mendalam / menyeluruh"),
            MatchPairItem("u108_s8_p2_m2_2", "普及", "pǔjí", "Menyebarluaskan / meluas")
        )
    ),

    Exercise(
        id = "u108_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebarluaskan / meluas",
        sentenceWithBlank = "普及 (________)",
        targetHanzi = "普及",
        targetPinyin = "pǔjí",
        correctAnswer = "puji",
        keyboardKeys = listOf("p", "u", "j", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "普及"
    ),

    Exercise(
        id = "u108_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 深入 地 讲 这篇 课文。",
        targetPinyin = "Lǎoshī shēnrù de jiǎng zhèpiān kèwén.",
        targetTranslation = "Guru menjelaskan teks pelajaran ini secara mendalam.",
        correctAnswer = "Guru menjelaskan teks pelajaran ini secara mendalam.",
        audioToSpeak = "老师深入地讲这篇课文。",
        options = listOf(
            "Guru menjelaskan teks pelajaran ini secara mendalam.",
            "Akhir pekan aku berencana mengunjungi guru.",
            "Semoga harapan ulang tahunmu segera terwujud.",
            "Tolong ambilkan aku gunting."
        )
    ),

    Exercise(
        id = "u108_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 电脑 在 农村 普及 了。",
        targetPinyin = "Xiànzài diànnǎo zài nóngcūn pǔjí le.",
        targetTranslation = "Sekarang komputer di pedesaan sudah meluas.",
        correctAnswer = "Sekarang komputer di pedesaan sudah meluas.",
        illustrationRes = 0,
        audioToSpeak = "现在电脑在农村普及了。",
        options = listOf(
            "Sekarang komputer di pedesaan sudah meluas.",
            "Dia belajar melebihi tiga jam setiap hari.",
            "Kita harus memahami secara mendalam.",
            "Ponsel sudah sangat meluas."
        )
    ),

    Exercise(
        id = "u108_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menjelaskan teks pelajaran ini secara mendalam.",
        targetHanzi = "老师 深入 地 讲 这篇 课文。",
        targetPinyin = "Lǎoshī shēnrù de jiǎng zhèpiān kèwén.",
        wordChips = listOf("地:de", "深入:shēnrù", "老师:Lǎoshī", "这篇:zhèpiān", "课文。:kèwén.", "讲:jiǎng"),
        correctAnswer = "老师,深入,地,讲,这篇,课文。",
        illustrationRes = 0,
        audioToSpeak = "老师深入地讲这篇课文。"
    ),

    Exercise(
        id = "u108_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang komputer di pedesaan sudah meluas.",
        targetHanzi = "现在 电脑 在 农村 普及 了。",
        targetPinyin = "Xiànzài diànnǎo zài nóngcūn pǔjí le.",
        wordChips = listOf("现在:Xiànzài", "农村:nóngcūn", "了。:le.", "普及:pǔjí", "电脑:diànnǎo", "在:zài"),
        correctAnswer = "现在,电脑,在,农村,普及,了。",
        audioToSpeak = "现在电脑在农村普及了。"
    )
)
