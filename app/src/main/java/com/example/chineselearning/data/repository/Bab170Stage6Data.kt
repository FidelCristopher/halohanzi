package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage6Part1Exercises = listOf(
    Exercise(
        id = "u170_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他决定退出比赛。",
        targetPinyin = "Tā juédìng tuìchū bǐsài.",
        targetTranslation = "Dia memutuskan mundur dari lomba.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("退出:tuìchū", "决定:juédìng", "比赛。:bǐsài.", "他:Tā"),
        correctAnswer = "他,决定,退出,比赛。",
        audioToSpeak = "他决定退出比赛。"
    ),
    Exercise(
        id = "u170_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈付出了很多。",
        targetPinyin = "Māma fùchū le hěnduō.",
        targetTranslation = "Ibu telah mencurahkan banyak hal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("付出:fùchū", "了:le", "妈妈:Māma", "很多。:hěnduō."),
        correctAnswer = "妈妈,付出,了,很多。",
        audioToSpeak = "妈妈付出了很多。"
    ),
    Exercise(
        id = "u170_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他决定退出比赛。",
        targetPinyin = "Tā juédìng tuìchū bǐsài.",
        targetTranslation = "Dia memutuskan mundur dari lomba.",
        sentenceWithBlank = "____ 决定 退出 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "比赛。:bǐsài.", "退出:tuìchū", "决定:juédìng"),
        correctAnswer = "他,比赛。",
        audioToSpeak = "他决定退出比赛。"
    ),
    Exercise(
        id = "u170_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈付出了很多。",
        targetPinyin = "Māma fùchū le hěnduō.",
        targetTranslation = "Ibu telah mencurahkan banyak hal.",
        sentenceWithBlank = "____ 付出 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "很多。:hěnduō.", "付出:fùchū", "了:le"),
        correctAnswer = "妈妈,很多。",
        audioToSpeak = "妈妈付出了很多。"
    ),
    Exercise(
        id = "u170_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超出",
        targetPinyin = "chāochū",
        targetTranslation = "Melampaui / melebihi",
        correctAnswer = "Melampaui / melebihi",
        audioToSpeak = "超出",
        pictureOptions = listOf(
            PictureOption("u170_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u170_s6_p1_opt1_1", "Melampaui / melebihi", "", R.drawable.art_gram_future, true),
            PictureOption("u170_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u170_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u170_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退出",
        targetPinyin = "tuìchū",
        targetTranslation = "Keluar / mengundurkan diri",
        correctAnswer = "Keluar / mengundurkan diri",
        audioToSpeak = "退出",
        pictureOptions = listOf(
            PictureOption("u170_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u170_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s6_p1_opt2_1", "Keluar / mengundurkan diri", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u170_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "付出",
        targetPinyin = "fùchū",
        targetTranslation = "Mencurahkan / mengorbankan",
        correctAnswer = "Mencurahkan / mengorbankan",
        audioToSpeak = "付出",
        pictureOptions = listOf(
            PictureOption("u170_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u170_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u170_s6_p1_q3_pc1_opt1", "Mencurahkan / mengorbankan", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s6_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u170_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s6_p1_m3_1", "超出", "chāochū", "Melampaui / melebihi"),
            MatchPairItem("u170_s6_p1_m3_2", "退出", "tuìchū", "Keluar / mengundurkan diri"),
            MatchPairItem("u170_s6_p1_m3_3", "付出", "fùchū", "Mencurahkan / mengorbankan")
        )
    ),

    Exercise(
        id = "u170_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melampaui / melebihi",
        sentenceWithBlank = "超出 (________)",
        targetHanzi = "超出",
        targetPinyin = "chāochū",
        correctAnswer = "chaochu",
        keyboardKeys = listOf("c", "h", "a", "o", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "超出"
    ),

    Exercise(
        id = "u170_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keluar / mengundurkan diri",
        sentenceWithBlank = "退出 (________)",
        targetHanzi = "退出",
        targetPinyin = "tuìchū",
        correctAnswer = "tuichu",
        keyboardKeys = listOf("t", "u", "i", "c", "h", "a", "e", "o", "n", "g", "s", "l"),
        audioToSpeak = "退出"
    ),

    Exercise(
        id = "u170_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 决定 退出 比赛。",
        targetPinyin = "Tā juédìng tuìchū bǐsài.",
        targetTranslation = "Dia memutuskan mundur dari lomba.",
        correctAnswer = "Dia memutuskan mundur dari lomba.",
        audioToSpeak = "他决定退出比赛。",
        options = listOf(
            "Dia memutuskan mundur dari lomba.",
            "Orang yang dia kenal sangat luas.",
            "Acara ini disukai oleh penonton yang luas.",
            "Penampilannya di kelas sangat menonjol."
        )
    ),

    Exercise(
        id = "u170_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 付出 了 很多。",
        targetPinyin = "Māma fùchū le hěnduō.",
        targetTranslation = "Ibu telah mencurahkan banyak hal.",
        correctAnswer = "Ibu telah mencurahkan banyak hal.",
        illustrationRes = 0,
        audioToSpeak = "妈妈付出了很多。",
        options = listOf(
            "Ibu telah mencurahkan banyak hal.",
            "Dia memutuskan mundur dari lomba.",
            "Orang yang datang hari ini melebihi rencana.",
            "Demi sukses, dia telah mencurahkan usaha."
        )
    ),

    Exercise(
        id = "u170_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memutuskan mundur dari lomba.",
        targetHanzi = "他 决定 退出 比赛。",
        targetPinyin = "Tā juédìng tuìchū bǐsài.",
        wordChips = listOf("退出:tuìchū", "决定:juédìng", "比赛。:bǐsài.", "他:Tā"),
        correctAnswer = "他,决定,退出,比赛。",
        illustrationRes = 0,
        audioToSpeak = "他决定退出比赛。"
    ),

    Exercise(
        id = "u170_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu telah mencurahkan banyak hal.",
        targetHanzi = "妈妈 付出 了 很多。",
        targetPinyin = "Māma fùchū le hěnduō.",
        wordChips = listOf("付出:fùchū", "了:le", "妈妈:Māma", "很多。:hěnduō."),
        correctAnswer = "妈妈,付出,了,很多。",
        audioToSpeak = "妈妈付出了很多。"
    )
)

val bab170Stage6Part2Exercises = listOf(
    Exercise(
        id = "u170_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退出",
        targetPinyin = "tuìchū",
        targetTranslation = "Keluar / mengundurkan diri",
        correctAnswer = "Keluar / mengundurkan diri",
        audioToSpeak = "退出",
        pictureOptions = listOf(
            PictureOption("u170_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s6_p2_opt1_1", "Keluar / mengundurkan diri", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u170_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u170_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "付出",
        targetPinyin = "fùchū",
        targetTranslation = "Mencurahkan / mengorbankan",
        correctAnswer = "Mencurahkan / mengorbankan",
        audioToSpeak = "付出",
        pictureOptions = listOf(
            PictureOption("u170_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u170_s6_p2_opt2_1", "Mencurahkan / mengorbankan", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u170_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u170_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超出",
        targetPinyin = "chāochū",
        targetTranslation = "Melampaui / melebihi",
        correctAnswer = "Melampaui / melebihi",
        audioToSpeak = "超出",
        pictureOptions = listOf(
            PictureOption("u170_s6_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u170_s6_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u170_s6_p2_q3_pc1_opt2", "Melampaui / melebihi", "", R.drawable.art_gram_future, true),
            PictureOption("u170_s6_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u170_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s6_p2_m3_1", "超出", "chāochū", "Melampaui / melebihi"),
            MatchPairItem("u170_s6_p2_m3_2", "退出", "tuìchū", "Keluar / mengundurkan diri"),
            MatchPairItem("u170_s6_p2_m3_3", "付出", "fùchū", "Mencurahkan / mengorbankan")
        )
    ),

    Exercise(
        id = "u170_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keluar / mengundurkan diri",
        sentenceWithBlank = "退出 (________)",
        targetHanzi = "退出",
        targetPinyin = "tuìchū",
        correctAnswer = "tuichu",
        keyboardKeys = listOf("t", "u", "i", "c", "h", "a", "e", "o", "n", "g", "s", "l"),
        audioToSpeak = "退出"
    ),

    Exercise(
        id = "u170_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencurahkan / mengorbankan",
        sentenceWithBlank = "付出 (________)",
        targetHanzi = "付出",
        targetPinyin = "fùchū",
        correctAnswer = "fuchu",
        keyboardKeys = listOf("f", "u", "c", "h", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "付出"
    ),

    Exercise(
        id = "u170_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 来 的人 超出 了 计划。",
        targetPinyin = "Jīntiān lái derén chāochū le jìhuà.",
        targetTranslation = "Orang yang datang hari ini melebihi rencana.",
        correctAnswer = "Orang yang datang hari ini melebihi rencana.",
        audioToSpeak = "今天来的人超出了计划。",
        options = listOf(
            "Orang yang datang hari ini melebihi rencana.",
            "Acara ini disukai oleh penonton yang luas.",
            "Penampilannya di kelas sangat menonjol.",
            "Dia adalah seorang sukarelawan."
        )
    ),

    Exercise(
        id = "u170_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 成功， 他 付出 了 努力。",
        targetPinyin = "Wèile chénggōng, tā fùchū le nǔlì.",
        targetTranslation = "Demi sukses, dia telah mencurahkan usaha.",
        correctAnswer = "Demi sukses, dia telah mencurahkan usaha.",
        illustrationRes = 0,
        audioToSpeak = "为了成功，他付出了努力。",
        options = listOf(
            "Demi sukses, dia telah mencurahkan usaha.",
            "Ibu telah mencurahkan banyak hal.",
            "Orang yang datang hari ini melebihi rencana.",
            "Tolong kamu segera kemari."
        )
    ),

    Exercise(
        id = "u170_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang yang datang hari ini melebihi rencana.",
        targetHanzi = "今天 来 的人 超出 了 计划。",
        targetPinyin = "Jīntiān lái derén chāochū le jìhuà.",
        wordChips = listOf("的人:derén", "了:le", "来:lái", "超出:chāochū", "计划。:jìhuà.", "今天:Jīntiān"),
        correctAnswer = "今天,来,的人,超出,了,计划。",
        illustrationRes = 0,
        audioToSpeak = "今天来的人超出了计划。"
    ),

    Exercise(
        id = "u170_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi sukses, dia telah mencurahkan usaha.",
        targetHanzi = "为了 成功， 他 付出 了 努力。",
        targetPinyin = "Wèile chénggōng, tā fùchū le nǔlì.",
        wordChips = listOf("了:le", "付出:fùchū", "他:tā", "为了:Wèile", "努力。:nǔlì.", "成功，:chénggōng,"),
        correctAnswer = "为了,成功，,他,付出,了,努力。",
        audioToSpeak = "为了成功，他付出了努力。"
    )
)
