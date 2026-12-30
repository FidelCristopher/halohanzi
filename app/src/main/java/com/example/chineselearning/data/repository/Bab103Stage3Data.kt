package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage3Part1Exercises = listOf(
    Exercise(
        id = "u103_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了另外一件。",
        targetPinyin = "Wǒ mǎi le lìngwài yíjiàn.",
        targetTranslation = "Aku membeli satu helai yang lain.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "一件。:yíjiàn.", "另外:lìngwài", "我:Wǒ", "买:mǎi"),
        correctAnswer = "我,买,了,另外,一件。",
        audioToSpeak = "我买了另外一件。"
    ),
    Exercise(
        id = "u103_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她聪明并且很努力。",
        targetPinyin = "Tā cōngming bìngqiě hěn nǔlì.",
        targetTranslation = "Dia pintar dan juga sangat giat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "并且:bìngqiě", "她:Tā", "聪明:cōngming", "努力。:nǔlì."),
        correctAnswer = "她,聪明,并且,很,努力。",
        audioToSpeak = "她聪明并且很努力。"
    ),
    Exercise(
        id = "u103_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了另外一件。",
        targetPinyin = "Wǒ mǎi le lìngwài yíjiàn.",
        targetTranslation = "Aku membeli satu helai yang lain.",
        sentenceWithBlank = "____ 买 了 另外 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "一件。:yíjiàn.", "了:le", "另外:lìngwài"),
        correctAnswer = "我,一件。",
        audioToSpeak = "我买了另外一件。"
    ),
    Exercise(
        id = "u103_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她聪明并且很努力。",
        targetPinyin = "Tā cōngming bìngqiě hěn nǔlì.",
        targetTranslation = "Dia pintar dan juga sangat giat.",
        sentenceWithBlank = "____ 聪明 并且 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "努力。:nǔlì.", "很:hěn", "并且:bìngqiě"),
        correctAnswer = "她,努力。",
        audioToSpeak = "她聪明并且很努力。"
    ),
    Exercise(
        id = "u103_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "并且",
        targetPinyin = "bìngqiě",
        targetTranslation = "Dan juga / serta",
        correctAnswer = "Dan juga / serta",
        audioToSpeak = "并且",
        pictureOptions = listOf(
            PictureOption("u103_s3_p1_opt1_1", "Dan juga / serta", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u103_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u103_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u103_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u103_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此外",
        targetPinyin = "cǐwài",
        targetTranslation = "Selain itu",
        correctAnswer = "Selain itu",
        audioToSpeak = "此外",
        pictureOptions = listOf(
            PictureOption("u103_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u103_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u103_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u103_s3_p1_opt2_1", "Selain itu", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u103_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "另外",
        targetPinyin = "lìngwài",
        targetTranslation = "Selain itu / yang lain",
        correctAnswer = "Selain itu / yang lain",
        audioToSpeak = "另外",
        pictureOptions = listOf(
            PictureOption("u103_s3_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u103_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u103_s3_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u103_s3_p1_q3_pc1_opt4", "Selain itu / yang lain", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u103_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s3_p1_m3_1", "并且", "bìngqiě", "Dan juga / serta"),
            MatchPairItem("u103_s3_p1_m3_2", "此外", "cǐwài", "Selain itu"),
            MatchPairItem("u103_s3_p1_m3_3", "另外", "lìngwài", "Selain itu / yang lain")
        )
    ),

    Exercise(
        id = "u103_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dan juga / serta",
        sentenceWithBlank = "并且 (________)",
        targetHanzi = "并且",
        targetPinyin = "bìngqiě",
        correctAnswer = "bingqie",
        keyboardKeys = listOf("b", "i", "n", "g", "q", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "并且"
    ),

    Exercise(
        id = "u103_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selain itu",
        sentenceWithBlank = "此外 (________)",
        targetHanzi = "此外",
        targetPinyin = "cǐwài",
        correctAnswer = "ciwai",
        keyboardKeys = listOf("c", "i", "w", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "此外"
    ),

    Exercise(
        id = "u103_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买 了 另外 一件。",
        targetPinyin = "Wǒ mǎi le lìngwài yíjiàn.",
        targetTranslation = "Aku membeli satu helai yang lain.",
        correctAnswer = "Aku membeli satu helai yang lain.",
        audioToSpeak = "我买了另外一件。",
        options = listOf(
            "Aku membeli satu helai yang lain.",
            "Dia sudah belajar lama, padahal masih belum bisa.",
            "Dia pintar dan juga sangat giat.",
            "Aku suka menyanyi, selain itu juga melukis."
        )
    ),

    Exercise(
        id = "u103_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 聪明 并且 很 努力。",
        targetPinyin = "Tā cōngming bìngqiě hěn nǔlì.",
        targetTranslation = "Dia pintar dan juga sangat giat.",
        correctAnswer = "Dia pintar dan juga sangat giat.",
        illustrationRes = 0,
        audioToSpeak = "她聪明并且很努力。",
        options = listOf(
            "Dia pintar dan juga sangat giat.",
            "Cepat jalan, jika tidak akan terlambat.",
            "Jika hujan, aku tidak pergi.",
            "Tak peduli sesibuk apa pun, tetap harus makan."
        )
    ),

    Exercise(
        id = "u103_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku membeli satu helai yang lain.",
        targetHanzi = "我 买 了 另外 一件。",
        targetPinyin = "Wǒ mǎi le lìngwài yíjiàn.",
        wordChips = listOf("了:le", "一件。:yíjiàn.", "另外:lìngwài", "我:Wǒ", "买:mǎi"),
        correctAnswer = "我,买,了,另外,一件。",
        illustrationRes = 0,
        audioToSpeak = "我买了另外一件。"
    ),

    Exercise(
        id = "u103_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia pintar dan juga sangat giat.",
        targetHanzi = "她 聪明 并且 很 努力。",
        targetPinyin = "Tā cōngming bìngqiě hěn nǔlì.",
        wordChips = listOf("很:hěn", "并且:bìngqiě", "她:Tā", "聪明:cōngming", "努力。:nǔlì."),
        correctAnswer = "她,聪明,并且,很,努力。",
        audioToSpeak = "她聪明并且很努力。"
    )
)

val bab103Stage3Part2Exercises = listOf(
    Exercise(
        id = "u103_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此外",
        targetPinyin = "cǐwài",
        targetTranslation = "Selain itu",
        correctAnswer = "Selain itu",
        audioToSpeak = "此外",
        pictureOptions = listOf(
            PictureOption("u103_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u103_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u103_s3_p2_opt1_1", "Selain itu", "", R.drawable.art_pos_out, true),
            PictureOption("u103_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u103_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "另外",
        targetPinyin = "lìngwài",
        targetTranslation = "Selain itu / yang lain",
        correctAnswer = "Selain itu / yang lain",
        audioToSpeak = "另外",
        pictureOptions = listOf(
            PictureOption("u103_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u103_s3_p2_opt2_1", "Selain itu / yang lain", "", R.drawable.art_pos_out, true),
            PictureOption("u103_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u103_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u103_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "并且",
        targetPinyin = "bìngqiě",
        targetTranslation = "Dan juga / serta",
        correctAnswer = "Dan juga / serta",
        audioToSpeak = "并且",
        pictureOptions = listOf(
            PictureOption("u103_s3_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u103_s3_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u103_s3_p2_q3_pc1_opt1", "Dan juga / serta", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u103_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u103_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s3_p2_m3_1", "并且", "bìngqiě", "Dan juga / serta"),
            MatchPairItem("u103_s3_p2_m3_2", "此外", "cǐwài", "Selain itu"),
            MatchPairItem("u103_s3_p2_m3_3", "另外", "lìngwài", "Selain itu / yang lain")
        )
    ),

    Exercise(
        id = "u103_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selain itu",
        sentenceWithBlank = "此外 (________)",
        targetHanzi = "此外",
        targetPinyin = "cǐwài",
        correctAnswer = "ciwai",
        keyboardKeys = listOf("c", "i", "w", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "此外"
    ),

    Exercise(
        id = "u103_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selain itu / yang lain",
        sentenceWithBlank = "另外 (________)",
        targetHanzi = "另外",
        targetPinyin = "lìngwài",
        correctAnswer = "lingwai",
        keyboardKeys = listOf("l", "i", "n", "g", "w", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "另外"
    ),

    Exercise(
        id = "u103_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 唱歌， 此外 还 画画。",
        targetPinyin = "Wǒ xǐhuan chànggē, cǐwài hái huàhuà.",
        targetTranslation = "Aku suka menyanyi, selain itu juga melukis.",
        correctAnswer = "Aku suka menyanyi, selain itu juga melukis.",
        audioToSpeak = "我喜欢唱歌，此外还画画。",
        options = listOf(
            "Aku suka menyanyi, selain itu juga melukis.",
            "Aku membeli satu helai yang lain.",
            "Dia pintar dan juga sangat giat.",
            "Selain itu, aku juga sedang belajar bahasa Inggris."
        )
    ),

    Exercise(
        id = "u103_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "另外， 我 还 在 学 英语。",
        targetPinyin = "Lìngwài, wǒ hái zài xué Yīngyǔ.",
        targetTranslation = "Selain itu, aku juga sedang belajar bahasa Inggris.",
        correctAnswer = "Selain itu, aku juga sedang belajar bahasa Inggris.",
        illustrationRes = 0,
        audioToSpeak = "另外，我还在学英语。",
        options = listOf(
            "Selain itu, aku juga sedang belajar bahasa Inggris.",
            "Jika hujan, aku tidak pergi.",
            "Tak peduli sesibuk apa pun, tetap harus makan.",
            "Jika ada waktu luang, datanglah menemuiku."
        )
    ),

    Exercise(
        id = "u103_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku suka menyanyi, selain itu juga melukis.",
        targetHanzi = "我 喜欢 唱歌， 此外 还 画画。",
        targetPinyin = "Wǒ xǐhuan chànggē, cǐwài hái huàhuà.",
        wordChips = listOf("还:hái", "我:Wǒ", "唱歌，:chànggē,", "画画。:huàhuà.", "喜欢:xǐhuan", "此外:cǐwài"),
        correctAnswer = "我,喜欢,唱歌，,此外,还,画画。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢唱歌，此外还画画。"
    ),

    Exercise(
        id = "u103_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain itu, aku juga sedang belajar bahasa Inggris.",
        targetHanzi = "另外， 我 还 在 学 英语。",
        targetPinyin = "Lìngwài, wǒ hái zài xué Yīngyǔ.",
        wordChips = listOf("还:hái", "另外，:Lìngwài,", "英语。:Yīngyǔ.", "在:zài", "学:xué", "我:wǒ"),
        correctAnswer = "另外，,我,还,在,学,英语。",
        audioToSpeak = "另外，我还在学英语。"
    )
)
