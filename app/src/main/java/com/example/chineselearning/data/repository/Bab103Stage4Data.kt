package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage4Part1Exercises = listOf(
    Exercise(
        id = "u103_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快走，否则会迟到。",
        targetPinyin = "Kuài zǒu, fǒuzé huì chídào.",
        targetTranslation = "Cepat jalan, jika tidak akan terlambat.",
        dialogueSpeakerText = "要是下雨，我不去。",
        dialogueSpeakerPinyin = "Yàoshi xiàyǔ, wǒ bú qù.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("会:huì", "走，:zǒu,", "迟到。:chídào.", "否则:fǒuzé", "快:Kuài"),
        correctAnswer = "快,走，,否则,会,迟到。",
        audioToSpeak = "快走，否则会迟到。"
    ),
    Exercise(
        id = "u103_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "要是下雨，我不去。",
        targetPinyin = "Yàoshi xiàyǔ, wǒ bú qù.",
        targetTranslation = "Jika hujan, aku tidak pergi.",
        dialogueSpeakerText = "快走，否则会迟到。",
        dialogueSpeakerPinyin = "Kuài zǒu, fǒuzé huì chídào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不:bú", "去。:qù.", "下雨，:xiàyǔ,", "要是:Yàoshi", "我:wǒ"),
        correctAnswer = "要是,下雨，,我,不,去。",
        audioToSpeak = "要是下雨，我不去。"
    ),
    Exercise(
        id = "u103_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快走，否则会迟到。",
        targetPinyin = "Kuài zǒu, fǒuzé huì chídào.",
        targetTranslation = "Cepat jalan, jika tidak akan terlambat.",
        sentenceWithBlank = "____ 走， 否则 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "迟到。:chídào.", "会:huì", "走，:zǒu,"),
        correctAnswer = "快,迟到。",
        audioToSpeak = "快走，否则会迟到。"
    ),
    Exercise(
        id = "u103_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "要是下雨，我不去。",
        targetPinyin = "Yàoshi xiàyǔ, wǒ bú qù.",
        targetTranslation = "Jika hujan, aku tidak pergi.",
        sentenceWithBlank = "____ 下雨， 我 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("要是:Yàoshi", "去。:qù.", "不:bú", "下雨，:xiàyǔ,"),
        correctAnswer = "要是,去。",
        audioToSpeak = "要是下雨，我不去。"
    ),
    Exercise(
        id = "u103_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要是",
        targetPinyin = "yàoshi",
        targetTranslation = "Jika / seandainya",
        correctAnswer = "Jika / seandainya",
        audioToSpeak = "要是",
        pictureOptions = listOf(
            PictureOption("u103_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u103_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u103_s4_p1_opt1_1", "Jika / seandainya", "", R.drawable.art_digi_internet, true),
            PictureOption("u103_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u103_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否则",
        targetPinyin = "fǒuzé",
        targetTranslation = "Jika tidak",
        correctAnswer = "Jika tidak",
        audioToSpeak = "否则",
        pictureOptions = listOf(
            PictureOption("u103_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u103_s4_p1_opt2_1", "Jika tidak", "", R.drawable.art_edu_notebook, true),
            PictureOption("u103_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u103_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u103_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不管",
        targetPinyin = "bùguǎn",
        targetTranslation = "Bagaimanapun / tak peduli",
        correctAnswer = "Bagaimanapun / tak peduli",
        audioToSpeak = "不管",
        pictureOptions = listOf(
            PictureOption("u103_s4_p1_q3_pc1_opt1", "Bagaimanapun / tak peduli", "", R.drawable.art_rel_care, true),
            PictureOption("u103_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u103_s4_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u103_s4_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u103_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s4_p1_m3_1", "要是", "yàoshi", "Jika / seandainya"),
            MatchPairItem("u103_s4_p1_m3_2", "否则", "fǒuzé", "Jika tidak"),
            MatchPairItem("u103_s4_p1_m3_3", "不管", "bùguǎn", "Bagaimanapun / tak peduli")
        )
    ),

    Exercise(
        id = "u103_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jika / seandainya",
        sentenceWithBlank = "要是 (________)",
        targetHanzi = "要是",
        targetPinyin = "yàoshi",
        correctAnswer = "yaoshi",
        keyboardKeys = listOf("y", "a", "o", "s", "h", "i", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "要是"
    ),

    Exercise(
        id = "u103_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jika tidak",
        sentenceWithBlank = "否则 (________)",
        targetHanzi = "否则",
        targetPinyin = "fǒuzé",
        correctAnswer = "fouze",
        keyboardKeys = listOf("f", "o", "u", "z", "e", "a", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "否则"
    ),

    Exercise(
        id = "u103_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 走， 否则 会 迟到。",
        targetPinyin = "Kuài zǒu, fǒuzé huì chídào.",
        targetTranslation = "Cepat jalan, jika tidak akan terlambat.",
        correctAnswer = "Cepat jalan, jika tidak akan terlambat.",
        audioToSpeak = "快走，否则会迟到。",
        options = listOf(
            "Cepat jalan, jika tidak akan terlambat.",
            "Dia pintar dan juga sangat giat.",
            "Aku suka menyanyi, selain itu juga melukis.",
            "Selain itu, aku juga sedang belajar bahasa Inggris."
        )
    ),

    Exercise(
        id = "u103_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "要是 下雨， 我 不 去。",
        targetPinyin = "Yàoshi xiàyǔ, wǒ bú qù.",
        targetTranslation = "Jika hujan, aku tidak pergi.",
        correctAnswer = "Jika hujan, aku tidak pergi.",
        illustrationRes = 0,
        audioToSpeak = "要是下雨，我不去。",
        options = listOf(
            "Jika hujan, aku tidak pergi.",
            "Jika ada waktu luang, datanglah menemuiku.",
            "Kalau ada pertanyaan jangan ragu tanya aku.",
            "Dia sangat tinggi, sedangkan aku pendek."
        )
    ),

    Exercise(
        id = "u103_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cepat jalan, jika tidak akan terlambat.",
        targetHanzi = "快 走， 否则 会 迟到。",
        targetPinyin = "Kuài zǒu, fǒuzé huì chídào.",
        wordChips = listOf("会:huì", "走，:zǒu,", "迟到。:chídào.", "否则:fǒuzé", "快:Kuài"),
        correctAnswer = "快,走，,否则,会,迟到。",
        illustrationRes = 0,
        audioToSpeak = "快走，否则会迟到。"
    ),

    Exercise(
        id = "u103_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika hujan, aku tidak pergi.",
        targetHanzi = "要是 下雨， 我 不 去。",
        targetPinyin = "Yàoshi xiàyǔ, wǒ bú qù.",
        wordChips = listOf("不:bú", "去。:qù.", "下雨，:xiàyǔ,", "要是:Yàoshi", "我:wǒ"),
        correctAnswer = "要是,下雨，,我,不,去。",
        audioToSpeak = "要是下雨，我不去。"
    )
)

val bab103Stage4Part2Exercises = listOf(
    Exercise(
        id = "u103_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否则",
        targetPinyin = "fǒuzé",
        targetTranslation = "Jika tidak",
        correctAnswer = "Jika tidak",
        audioToSpeak = "否则",
        pictureOptions = listOf(
            PictureOption("u103_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u103_s4_p2_opt1_1", "Jika tidak", "", R.drawable.art_edu_school, true),
            PictureOption("u103_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u103_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u103_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不管",
        targetPinyin = "bùguǎn",
        targetTranslation = "Bagaimanapun / tak peduli",
        correctAnswer = "Bagaimanapun / tak peduli",
        audioToSpeak = "不管",
        pictureOptions = listOf(
            PictureOption("u103_s4_p2_opt2_1", "Bagaimanapun / tak peduli", "", R.drawable.art_rel_care, true),
            PictureOption("u103_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u103_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u103_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u103_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要是",
        targetPinyin = "yàoshi",
        targetTranslation = "Jika / seandainya",
        correctAnswer = "Jika / seandainya",
        audioToSpeak = "要是",
        pictureOptions = listOf(
            PictureOption("u103_s4_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u103_s4_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u103_s4_p2_q3_pc1_opt1", "Jika / seandainya", "", R.drawable.art_digi_internet, true),
            PictureOption("u103_s4_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u103_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s4_p2_m3_1", "要是", "yàoshi", "Jika / seandainya"),
            MatchPairItem("u103_s4_p2_m3_2", "否则", "fǒuzé", "Jika tidak"),
            MatchPairItem("u103_s4_p2_m3_3", "不管", "bùguǎn", "Bagaimanapun / tak peduli")
        )
    ),

    Exercise(
        id = "u103_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jika tidak",
        sentenceWithBlank = "否则 (________)",
        targetHanzi = "否则",
        targetPinyin = "fǒuzé",
        correctAnswer = "fouze",
        keyboardKeys = listOf("f", "o", "u", "z", "e", "a", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "否则"
    ),

    Exercise(
        id = "u103_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagaimanapun / tak peduli",
        sentenceWithBlank = "不管 (________)",
        targetHanzi = "不管",
        targetPinyin = "bùguǎn",
        correctAnswer = "buguan",
        keyboardKeys = listOf("b", "u", "g", "a", "n", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "不管"
    ),

    Exercise(
        id = "u103_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不管 多 忙， 都 要 吃饭。",
        targetPinyin = "Bùguǎn duō máng, dōu yào chīfàn.",
        targetTranslation = "Tak peduli sesibuk apa pun, tetap harus makan.",
        correctAnswer = "Tak peduli sesibuk apa pun, tetap harus makan.",
        audioToSpeak = "不管多忙，都要吃饭。",
        options = listOf(
            "Tak peduli sesibuk apa pun, tetap harus makan.",
            "Aku suka menyanyi, selain itu juga melukis.",
            "Selain itu, aku juga sedang belajar bahasa Inggris.",
            "Cepat jalan, jika tidak akan terlambat."
        )
    ),

    Exercise(
        id = "u103_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "要是 有空， 请 来 找 我。",
        targetPinyin = "Yàoshi yǒukòng, qǐng lái zhǎo wǒ.",
        targetTranslation = "Jika ada waktu luang, datanglah menemuiku.",
        correctAnswer = "Jika ada waktu luang, datanglah menemuiku.",
        illustrationRes = 0,
        audioToSpeak = "要是有空，请来找我。",
        options = listOf(
            "Jika ada waktu luang, datanglah menemuiku.",
            "Kalau ada pertanyaan jangan ragu tanya aku.",
            "Dia sangat tinggi, sedangkan aku pendek.",
            "Meskipun hujan, kami tetap harus bekerja."
        )
    ),

    Exercise(
        id = "u103_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tak peduli sesibuk apa pun, tetap harus makan.",
        targetHanzi = "不管 多 忙， 都 要 吃饭。",
        targetPinyin = "Bùguǎn duō máng, dōu yào chīfàn.",
        wordChips = listOf("吃饭。:chīfàn.", "都:dōu", "忙，:máng,", "不管:Bùguǎn", "要:yào", "多:duō"),
        correctAnswer = "不管,多,忙，,都,要,吃饭。",
        illustrationRes = 0,
        audioToSpeak = "不管多忙，都要吃饭。"
    ),

    Exercise(
        id = "u103_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada waktu luang, datanglah menemuiku.",
        targetHanzi = "要是 有空， 请 来 找 我。",
        targetPinyin = "Yàoshi yǒukòng, qǐng lái zhǎo wǒ.",
        wordChips = listOf("要是:Yàoshi", "请:qǐng", "有空，:yǒukòng,", "来:lái", "找:zhǎo", "我。:wǒ."),
        correctAnswer = "要是,有空，,请,来,找,我。",
        audioToSpeak = "要是有空，请来找我。"
    )
)
