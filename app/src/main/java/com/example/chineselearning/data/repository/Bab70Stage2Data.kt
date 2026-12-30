package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab70Stage2Part1Exercises = listOf(
    Exercise(
        id = "u70_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有困难找警察。",
        targetPinyin = "Yǒu kùnnan zhǎo jǐngchá.",
        targetTranslation = "Kalau ada kesulitan cari polisi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:Yǒu", "困难:kùnnan", "找:zhǎo", "警察。:jǐngchá."),
        correctAnswer = "有,困难,找,警察。",
        audioToSpeak = "有困难找警察。"
    ),
    Exercise(
        id = "u70_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他哥哥是律师。",
        targetPinyin = "Tā gēge shì lǜshī.",
        targetTranslation = "Kakak laki-lakinya seorang pengacara.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "是:shì", "律师。:lǜshī.", "哥哥:gēge"),
        correctAnswer = "他,哥哥,是,律师。",
        audioToSpeak = "他哥哥是律师。"
    ),
    Exercise(
        id = "u70_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有困难找警察。",
        targetPinyin = "Yǒu kùnnan zhǎo jǐngchá.",
        targetTranslation = "Kalau ada kesulitan cari polisi.",
        sentenceWithBlank = "____ 困难 找 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有:Yǒu", "警察。:jǐngchá.", "困难:kùnnan", "找:zhǎo"),
        correctAnswer = "有,警察。",
        audioToSpeak = "有困难找警察。"
    ),
    Exercise(
        id = "u70_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他哥哥是律师。",
        targetPinyin = "Tā gēge shì lǜshī.",
        targetTranslation = "Kakak laki-lakinya seorang pengacara.",
        sentenceWithBlank = "____ 哥哥 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "律师。:lǜshī.", "是:shì", "哥哥:gēge"),
        correctAnswer = "他,律师。",
        audioToSpeak = "他哥哥是律师。"
    ),
    Exercise(
        id = "u70_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "警察",
        targetPinyin = "jǐngchá",
        targetTranslation = "Polisi",
        correctAnswer = "Polisi",
        audioToSpeak = "警察",
        pictureOptions = listOf(
            PictureOption("u70_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u70_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u70_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u70_s2_p1_opt1_1", "Polisi", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u70_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "律师",
        targetPinyin = "lǜshī",
        targetTranslation = "Pengacara",
        correctAnswer = "Pengacara",
        audioToSpeak = "律师",
        pictureOptions = listOf(
            PictureOption("u70_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u70_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u70_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u70_s2_p1_opt2_1", "Pengacara", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u70_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使馆",
        targetPinyin = "shǐguǎn",
        targetTranslation = "Kedutaan besar",
        correctAnswer = "Kedutaan besar",
        audioToSpeak = "使馆",
        pictureOptions = listOf(
            PictureOption("u70_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u70_s2_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u70_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u70_s2_p1_q3_pc1_opt4", "Kedutaan besar", "", R.drawable.art_weather_snow, true)
        )
    ),
    Exercise(
        id = "u70_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s2_p1_m3_1", "警察", "jǐngchá", "Polisi"),
            MatchPairItem("u70_s2_p1_m3_2", "律师", "lǜshī", "Pengacara"),
            MatchPairItem("u70_s2_p1_m3_3", "使馆", "shǐguǎn", "Kedutaan besar")
        )
    ),

    Exercise(
        id = "u70_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Polisi",
        sentenceWithBlank = "警察 (________)",
        targetHanzi = "警察",
        targetPinyin = "jǐngchá",
        correctAnswer = "jingcha",
        keyboardKeys = listOf("j", "i", "n", "g", "c", "h", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "警察"
    ),

    Exercise(
        id = "u70_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengacara",
        sentenceWithBlank = "律师 (________)",
        targetHanzi = "律师",
        targetPinyin = "lǜshī",
        correctAnswer = "lushi",
        keyboardKeys = listOf("l", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "m"),
        audioToSpeak = "律师"
    ),

    Exercise(
        id = "u70_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 困难 找 警察。",
        targetPinyin = "Yǒu kùnnan zhǎo jǐngchá.",
        targetTranslation = "Kalau ada kesulitan cari polisi.",
        correctAnswer = "Kalau ada kesulitan cari polisi.",
        audioToSpeak = "有困难找警察。",
        options = listOf(
            "Kalau ada kesulitan cari polisi.",
            "Besok saya pergi ke kedutaan mengurus visa.",
            "Pengacara itu telah membantu banyak orang.",
            "Dia adalah penyanyi terkenal."
        )
    ),

    Exercise(
        id = "u70_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 哥哥 是 律师。",
        targetPinyin = "Tā gēge shì lǜshī.",
        targetTranslation = "Kakak laki-lakinya seorang pengacara.",
        correctAnswer = "Kakak laki-lakinya seorang pengacara.",
        illustrationRes = 0,
        audioToSpeak = "他哥哥是律师。",
        options = listOf(
            "Kakak laki-lakinya seorang pengacara.",
            "Wartawan sedang mewawancarainya.",
            "Akting aktor ini sangat memukau.",
            "Banyak wartawan datang meliput acara ini."
        )
    ),

    Exercise(
        id = "u70_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau ada kesulitan cari polisi.",
        targetHanzi = "有 困难 找 警察。",
        targetPinyin = "Yǒu kùnnan zhǎo jǐngchá.",
        wordChips = listOf("有:Yǒu", "困难:kùnnan", "找:zhǎo", "警察。:jǐngchá."),
        correctAnswer = "有,困难,找,警察。",
        illustrationRes = 0,
        audioToSpeak = "有困难找警察。"
    ),

    Exercise(
        id = "u70_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-lakinya seorang pengacara.",
        targetHanzi = "他 哥哥 是 律师。",
        targetPinyin = "Tā gēge shì lǜshī.",
        wordChips = listOf("他:Tā", "是:shì", "律师。:lǜshī.", "哥哥:gēge"),
        correctAnswer = "他,哥哥,是,律师。",
        audioToSpeak = "他哥哥是律师。"
    )
)

val bab70Stage2Part2Exercises = listOf(
    Exercise(
        id = "u70_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "律师",
        targetPinyin = "lǜshī",
        targetTranslation = "Pengacara",
        correctAnswer = "Pengacara",
        audioToSpeak = "律师",
        pictureOptions = listOf(
            PictureOption("u70_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u70_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u70_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u70_s2_p2_opt1_1", "Pengacara", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u70_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使馆",
        targetPinyin = "shǐguǎn",
        targetTranslation = "Kedutaan besar",
        correctAnswer = "Kedutaan besar",
        audioToSpeak = "使馆",
        pictureOptions = listOf(
            PictureOption("u70_s2_p2_opt2_1", "Kedutaan besar", "", R.drawable.art_weather_snow, true),
            PictureOption("u70_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u70_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u70_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u70_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "警察",
        targetPinyin = "jǐngchá",
        targetTranslation = "Polisi",
        correctAnswer = "Polisi",
        audioToSpeak = "警察",
        pictureOptions = listOf(
            PictureOption("u70_s2_p2_q3_pc1_opt2", "Polisi", "", R.drawable.art_mod_wrong, true),
            PictureOption("u70_s2_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u70_s2_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u70_s2_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u70_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s2_p2_m3_1", "警察", "jǐngchá", "Polisi"),
            MatchPairItem("u70_s2_p2_m3_2", "律师", "lǜshī", "Pengacara"),
            MatchPairItem("u70_s2_p2_m3_3", "使馆", "shǐguǎn", "Kedutaan besar")
        )
    ),

    Exercise(
        id = "u70_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengacara",
        sentenceWithBlank = "律师 (________)",
        targetHanzi = "律师",
        targetPinyin = "lǜshī",
        correctAnswer = "lushi",
        keyboardKeys = listOf("l", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "m"),
        audioToSpeak = "律师"
    ),

    Exercise(
        id = "u70_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kedutaan besar",
        sentenceWithBlank = "使馆 (________)",
        targetHanzi = "使馆",
        targetPinyin = "shǐguǎn",
        correctAnswer = "shiguan",
        keyboardKeys = listOf("s", "h", "i", "g", "u", "a", "n", "e", "o", "t", "l", "m"),
        audioToSpeak = "使馆"
    ),

    Exercise(
        id = "u70_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我 去 使馆 办 签证。",
        targetPinyin = "Míngtiān wǒ qù shǐguǎn bàn qiānzhèng.",
        targetTranslation = "Besok saya pergi ke kedutaan mengurus visa.",
        correctAnswer = "Besok saya pergi ke kedutaan mengurus visa.",
        audioToSpeak = "明天我去使馆办签证。",
        options = listOf(
            "Besok saya pergi ke kedutaan mengurus visa.",
            "Pengacara itu telah membantu banyak orang.",
            "Dia adalah penyanyi terkenal.",
            "Wartawan sedang mewawancarainya."
        )
    ),

    Exercise(
        id = "u70_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那位 律师 帮助 了 很多 人。",
        targetPinyin = "Nàwèi lǜshī bāngzhù le hěnduō rén.",
        targetTranslation = "Pengacara itu telah membantu banyak orang.",
        correctAnswer = "Pengacara itu telah membantu banyak orang.",
        illustrationRes = 0,
        audioToSpeak = "那位律师帮助了很多人。",
        options = listOf(
            "Pengacara itu telah membantu banyak orang.",
            "Akting aktor ini sangat memukau.",
            "Banyak wartawan datang meliput acara ini.",
            "Ayah saya seorang koki."
        )
    ),

    Exercise(
        id = "u70_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok saya pergi ke kedutaan mengurus visa.",
        targetHanzi = "明天 我 去 使馆 办 签证。",
        targetPinyin = "Míngtiān wǒ qù shǐguǎn bàn qiānzhèng.",
        wordChips = listOf("明天:Míngtiān", "去:qù", "使馆:shǐguǎn", "签证。:qiānzhèng.", "办:bàn", "我:wǒ"),
        correctAnswer = "明天,我,去,使馆,办,签证。",
        illustrationRes = 0,
        audioToSpeak = "明天我去使馆办签证。"
    ),

    Exercise(
        id = "u70_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengacara itu telah membantu banyak orang.",
        targetHanzi = "那位 律师 帮助 了 很多 人。",
        targetPinyin = "Nàwèi lǜshī bāngzhù le hěnduō rén.",
        wordChips = listOf("律师:lǜshī", "帮助:bāngzhù", "那位:Nàwèi", "人。:rén.", "了:le", "很多:hěnduō"),
        correctAnswer = "那位,律师,帮助,了,很多,人。",
        audioToSpeak = "那位律师帮助了很多人。"
    )
)
