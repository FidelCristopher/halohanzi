package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab63Stage2Part1Exercises = listOf(
    Exercise(
        id = "u63_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的口语很好。",
        targetPinyin = "Tā de kǒuyǔ hěn hǎo.",
        targetTranslation = "Bahasa lisannya sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好。:hǎo.", "的:de", "很:hěn", "她:Tā", "口语:kǒuyǔ"),
        correctAnswer = "她,的,口语,很,好。",
        audioToSpeak = "她的口语很好。"
    ),
    Exercise(
        id = "u63_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢阅读报纸。",
        targetPinyin = "Wǒ xǐhuan yuèdú bàozhǐ.",
        targetTranslation = "Saya suka membaca koran.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "报纸。:bàozhǐ.", "阅读:yuèdú", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,阅读,报纸。",
        audioToSpeak = "我喜欢阅读报纸。"
    ),
    Exercise(
        id = "u63_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的口语很好。",
        targetPinyin = "Tā de kǒuyǔ hěn hǎo.",
        targetTranslation = "Bahasa lisannya sangat bagus.",
        sentenceWithBlank = "____ 的 口语 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "好。:hǎo.", "的:de", "很:hěn"),
        correctAnswer = "她,好。",
        audioToSpeak = "她的口语很好。"
    ),
    Exercise(
        id = "u63_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢阅读报纸。",
        targetPinyin = "Wǒ xǐhuan yuèdú bàozhǐ.",
        targetTranslation = "Saya suka membaca koran.",
        sentenceWithBlank = "____ 喜欢 阅读 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "报纸。:bàozhǐ.", "阅读:yuèdú", "喜欢:xǐhuan"),
        correctAnswer = "我,报纸。",
        audioToSpeak = "我喜欢阅读报纸。"
    ),
    Exercise(
        id = "u63_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口语",
        targetPinyin = "kǒuyǔ",
        targetTranslation = "Bahasa lisan",
        correctAnswer = "Bahasa lisan",
        audioToSpeak = "口语",
        pictureOptions = listOf(
            PictureOption("u63_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u63_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u63_s2_p1_opt1_1", "Bahasa lisan", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u63_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翻译",
        targetPinyin = "fānyì",
        targetTranslation = "Menerjemahkan / terjemahan",
        correctAnswer = "Menerjemahkan / terjemahan",
        audioToSpeak = "翻译",
        pictureOptions = listOf(
            PictureOption("u63_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u63_s2_p1_opt2_1", "Menerjemahkan / terjemahan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u63_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u63_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阅读",
        targetPinyin = "yuèdú",
        targetTranslation = "Membaca",
        correctAnswer = "Membaca",
        audioToSpeak = "阅读",
        pictureOptions = listOf(
            PictureOption("u63_s2_p1_q3_pc1_opt3", "Membaca", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u63_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u63_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u63_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s2_p1_m3_1", "口语", "kǒuyǔ", "Bahasa lisan"),
            MatchPairItem("u63_s2_p1_m3_2", "翻译", "fānyì", "Menerjemahkan / terjemahan"),
            MatchPairItem("u63_s2_p1_m3_3", "阅读", "yuèdú", "Membaca")
        )
    ),

    Exercise(
        id = "u63_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahasa lisan",
        sentenceWithBlank = "口语 (________)",
        targetHanzi = "口语",
        targetPinyin = "kǒuyǔ",
        correctAnswer = "kouyu",
        keyboardKeys = listOf("k", "o", "u", "y", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "口语"
    ),

    Exercise(
        id = "u63_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerjemahkan / terjemahan",
        sentenceWithBlank = "翻译 (________)",
        targetHanzi = "翻译",
        targetPinyin = "fānyì",
        correctAnswer = "fanyi",
        keyboardKeys = listOf("f", "a", "n", "y", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "翻译"
    ),

    Exercise(
        id = "u63_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 口语 很 好。",
        targetPinyin = "Tā de kǒuyǔ hěn hǎo.",
        targetTranslation = "Bahasa lisannya sangat bagus.",
        correctAnswer = "Bahasa lisannya sangat bagus.",
        audioToSpeak = "她的口语很好。",
        options = listOf(
            "Bahasa lisannya sangat bagus.",
            "Tolong terjemahkan kalimat ini ke bahasa Mandarin.",
            "Berlatih bahasa lisan setiap hari maju pesat.",
            "Artikel ini sangat pendek."
        )
    ),

    Exercise(
        id = "u63_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 喜欢 阅读 报纸。",
        targetPinyin = "Wǒ xǐhuan yuèdú bàozhǐ.",
        targetTranslation = "Saya suka membaca koran.",
        correctAnswer = "Saya suka membaca koran.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢阅读报纸。",
        options = listOf(
            "Saya suka membaca koran.",
            "Saya sedang menulis karangan.",
            "Isi buku ini sangat menarik.",
            "Guru berkata karangan saya ditulis dengan baik."
        )
    ),

    Exercise(
        id = "u63_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahasa lisannya sangat bagus.",
        targetHanzi = "她 的 口语 很 好。",
        targetPinyin = "Tā de kǒuyǔ hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "的:de", "很:hěn", "她:Tā", "口语:kǒuyǔ"),
        correctAnswer = "她,的,口语,很,好。",
        illustrationRes = 0,
        audioToSpeak = "她的口语很好。"
    ),

    Exercise(
        id = "u63_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka membaca koran.",
        targetHanzi = "我 喜欢 阅读 报纸。",
        targetPinyin = "Wǒ xǐhuan yuèdú bàozhǐ.",
        wordChips = listOf("我:Wǒ", "报纸。:bàozhǐ.", "阅读:yuèdú", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,阅读,报纸。",
        audioToSpeak = "我喜欢阅读报纸。"
    )
)

val bab63Stage2Part2Exercises = listOf(
    Exercise(
        id = "u63_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翻译",
        targetPinyin = "fānyì",
        targetTranslation = "Menerjemahkan / terjemahan",
        correctAnswer = "Menerjemahkan / terjemahan",
        audioToSpeak = "翻译",
        pictureOptions = listOf(
            PictureOption("u63_s2_p2_opt1_1", "Menerjemahkan / terjemahan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u63_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u63_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u63_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阅读",
        targetPinyin = "yuèdú",
        targetTranslation = "Membaca",
        correctAnswer = "Membaca",
        audioToSpeak = "阅读",
        pictureOptions = listOf(
            PictureOption("u63_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u63_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u63_s2_p2_opt2_1", "Membaca", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u63_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口语",
        targetPinyin = "kǒuyǔ",
        targetTranslation = "Bahasa lisan",
        correctAnswer = "Bahasa lisan",
        audioToSpeak = "口语",
        pictureOptions = listOf(
            PictureOption("u63_s2_p2_q3_pc1_opt4", "Bahasa lisan", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s2_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u63_s2_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u63_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u63_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s2_p2_m3_1", "口语", "kǒuyǔ", "Bahasa lisan"),
            MatchPairItem("u63_s2_p2_m3_2", "翻译", "fānyì", "Menerjemahkan / terjemahan"),
            MatchPairItem("u63_s2_p2_m3_3", "阅读", "yuèdú", "Membaca")
        )
    ),

    Exercise(
        id = "u63_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerjemahkan / terjemahan",
        sentenceWithBlank = "翻译 (________)",
        targetHanzi = "翻译",
        targetPinyin = "fānyì",
        correctAnswer = "fanyi",
        keyboardKeys = listOf("f", "a", "n", "y", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "翻译"
    ),

    Exercise(
        id = "u63_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membaca",
        sentenceWithBlank = "阅读 (________)",
        targetHanzi = "阅读",
        targetPinyin = "yuèdú",
        correctAnswer = "yuedu",
        keyboardKeys = listOf("y", "u", "e", "d", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "阅读"
    ),

    Exercise(
        id = "u63_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这句话 翻译 成 汉语。",
        targetPinyin = "Qǐng bǎ zhèjùhuà fānyì chéng Hànyǔ.",
        targetTranslation = "Tolong terjemahkan kalimat ini ke bahasa Mandarin.",
        correctAnswer = "Tolong terjemahkan kalimat ini ke bahasa Mandarin.",
        audioToSpeak = "请把这句话翻译成汉语。",
        options = listOf(
            "Tolong terjemahkan kalimat ini ke bahasa Mandarin.",
            "Berlatih bahasa lisan setiap hari maju pesat.",
            "Artikel ini sangat pendek.",
            "Saya sedang menulis karangan."
        )
    ),

    Exercise(
        id = "u63_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每天 练习 口语 进步 很 快。",
        targetPinyin = "Měitiān liànxí kǒuyǔ jìnbù hěn kuài.",
        targetTranslation = "Berlatih bahasa lisan setiap hari maju pesat.",
        correctAnswer = "Berlatih bahasa lisan setiap hari maju pesat.",
        illustrationRes = 0,
        audioToSpeak = "每天练习口语进步很快。",
        options = listOf(
            "Berlatih bahasa lisan setiap hari maju pesat.",
            "Isi buku ini sangat menarik.",
            "Guru berkata karangan saya ditulis dengan baik.",
            "Dia adalah penulis terkenal."
        )
    ),

    Exercise(
        id = "u63_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong terjemahkan kalimat ini ke bahasa Mandarin.",
        targetHanzi = "请 把 这句话 翻译 成 汉语。",
        targetPinyin = "Qǐng bǎ zhèjùhuà fānyì chéng Hànyǔ.",
        wordChips = listOf("翻译:fānyì", "请:Qǐng", "这句话:zhèjùhuà", "汉语。:Hànyǔ.", "成:chéng", "把:bǎ"),
        correctAnswer = "请,把,这句话,翻译,成,汉语。",
        illustrationRes = 0,
        audioToSpeak = "请把这句话翻译成汉语。"
    ),

    Exercise(
        id = "u63_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berlatih bahasa lisan setiap hari maju pesat.",
        targetHanzi = "每天 练习 口语 进步 很 快。",
        targetPinyin = "Měitiān liànxí kǒuyǔ jìnbù hěn kuài.",
        wordChips = listOf("快。:kuài.", "口语:kǒuyǔ", "练习:liànxí", "很:hěn", "每天:Měitiān", "进步:jìnbù"),
        correctAnswer = "每天,练习,口语,进步,很,快。",
        audioToSpeak = "每天练习口语进步很快。"
    )
)
