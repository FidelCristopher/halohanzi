package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab137Stage6Part1Exercises = listOf(
    Exercise(
        id = "u137_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷讲述故事。",
        targetPinyin = "Yéye jiǎngshù gùshi.",
        targetTranslation = "Kakek menceritakan kisah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("故事。:gùshi.", "讲述:jiǎngshù", "爷爷:Yéye"),
        correctAnswer = "爷爷,讲述,故事。",
        audioToSpeak = "爷爷讲述故事。"
    ),
    Exercise(
        id = "u137_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "红色象征快乐。",
        targetPinyin = "Hóngsè xiàngzhēng kuàilè.",
        targetTranslation = "Warna merah melambangkan kebahagiaan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("象征:xiàngzhēng", "红色:Hóngsè", "快乐。:kuàilè."),
        correctAnswer = "红色,象征,快乐。",
        audioToSpeak = "红色象征快乐。"
    ),
    Exercise(
        id = "u137_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷讲述故事。",
        targetPinyin = "Yéye jiǎngshù gùshi.",
        targetTranslation = "Kakek menceritakan kisah.",
        sentenceWithBlank = "____ 讲述 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "故事。:gùshi.", "讲述:jiǎngshù", "象征:xiàngzhēng"),
        correctAnswer = "爷爷,故事。",
        audioToSpeak = "爷爷讲述故事。"
    ),
    Exercise(
        id = "u137_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "红色象征快乐。",
        targetPinyin = "Hóngsè xiàngzhēng kuàilè.",
        targetTranslation = "Warna merah melambangkan kebahagiaan.",
        sentenceWithBlank = "____ 象征 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("红色:Hóngsè", "快乐。:kuàilè.", "象征:xiàngzhēng", "故事。:gùshi."),
        correctAnswer = "红色,快乐。",
        audioToSpeak = "红色象征快乐。"
    ),
    Exercise(
        id = "u137_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲述",
        targetPinyin = "jiǎngshù",
        targetTranslation = "menceritakan",
        correctAnswer = "menceritakan",
        audioToSpeak = "讲述",
        pictureOptions = listOf(
            PictureOption("u137_s6_p1_opt1_1", "menceritakan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u137_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u137_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u137_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u137_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "象征",
        targetPinyin = "xiàngzhēng",
        targetTranslation = "melambangkan; simbol",
        correctAnswer = "melambangkan; simbol",
        audioToSpeak = "象征",
        pictureOptions = listOf(
            PictureOption("u137_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u137_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s6_p1_opt2_1", "melambangkan; simbol", "", R.drawable.art_edu_school, true),
            PictureOption("u137_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u137_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以",
        targetPinyin = "yǐ",
        targetTranslation = "dengan, menggunakan",
        correctAnswer = "dengan, menggunakan",
        audioToSpeak = "以",
        pictureOptions = listOf(
            PictureOption("u137_s6_p1_q3_pc1_opt3", "dengan, menggunakan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u137_s6_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s6_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u137_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s6_p1_m3_1", "讲述", "jiǎngshù", "menceritakan"),
            MatchPairItem("u137_s6_p1_m3_2", "象征", "xiàngzhēng", "melambangkan; simbol"),
            MatchPairItem("u137_s6_p1_m3_3", "以", "yǐ", "dengan, menggunakan")
        )
    ),

    Exercise(
        id = "u137_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menceritakan",
        sentenceWithBlank = "讲述 (________)",
        targetHanzi = "讲述",
        targetPinyin = "jiǎngshù",
        correctAnswer = "jiangshu",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "s", "h", "u", "e", "o", "t", "l"),
        audioToSpeak = "讲述"
    ),

    Exercise(
        id = "u137_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melambangkan; simbol",
        sentenceWithBlank = "象征 (________)",
        targetHanzi = "象征",
        targetPinyin = "xiàngzhēng",
        correctAnswer = "xiangzheng",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "z", "h", "e", "o", "u", "s", "t"),
        audioToSpeak = "象征"
    ),

    Exercise(
        id = "u137_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 讲述 故事。",
        targetPinyin = "Yéye jiǎngshù gùshi.",
        targetTranslation = "Kakek menceritakan kisah.",
        correctAnswer = "Kakek menceritakan kisah.",
        audioToSpeak = "爷爷讲述故事。",
        options = listOf(
            "Kakek menceritakan kisah.",
            "Lautan luas tak terbatas.",
            "Kucing kecil berlari ke mana-mana di rumah.",
            "Di sekeliling sekolah ditanam banyak pohon."
        )
    ),

    Exercise(
        id = "u137_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "红色 象征 快乐。",
        targetPinyin = "Hóngsè xiàngzhēng kuàilè.",
        targetTranslation = "Warna merah melambangkan kebahagiaan.",
        correctAnswer = "Warna merah melambangkan kebahagiaan.",
        illustrationRes = 0,
        audioToSpeak = "红色象征快乐。",
        options = listOf(
            "Warna merah melambangkan kebahagiaan.",
            "Kakek menceritakan kisah.",
            "Guru menceritakan buku ini untuk kami.",
            "Dia menghadapi setiap hari dengan senyuman."
        )
    ),

    Exercise(
        id = "u137_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek menceritakan kisah.",
        targetHanzi = "爷爷 讲述 故事。",
        targetPinyin = "Yéye jiǎngshù gùshi.",
        wordChips = listOf("故事。:gùshi.", "讲述:jiǎngshù", "爷爷:Yéye"),
        correctAnswer = "爷爷,讲述,故事。",
        illustrationRes = 0,
        audioToSpeak = "爷爷讲述故事。"
    ),

    Exercise(
        id = "u137_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warna merah melambangkan kebahagiaan.",
        targetHanzi = "红色 象征 快乐。",
        targetPinyin = "Hóngsè xiàngzhēng kuàilè.",
        wordChips = listOf("象征:xiàngzhēng", "红色:Hóngsè", "快乐。:kuàilè."),
        correctAnswer = "红色,象征,快乐。",
        audioToSpeak = "红色象征快乐。"
    )
)

val bab137Stage6Part2Exercises = listOf(
    Exercise(
        id = "u137_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "象征",
        targetPinyin = "xiàngzhēng",
        targetTranslation = "melambangkan; simbol",
        correctAnswer = "melambangkan; simbol",
        audioToSpeak = "象征",
        pictureOptions = listOf(
            PictureOption("u137_s6_p2_opt1_1", "melambangkan; simbol", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u137_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u137_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u137_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u137_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以",
        targetPinyin = "yǐ",
        targetTranslation = "dengan, menggunakan",
        correctAnswer = "dengan, menggunakan",
        audioToSpeak = "以",
        pictureOptions = listOf(
            PictureOption("u137_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u137_s6_p2_opt2_1", "dengan, menggunakan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u137_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u137_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲述",
        targetPinyin = "jiǎngshù",
        targetTranslation = "menceritakan",
        correctAnswer = "menceritakan",
        audioToSpeak = "讲述",
        pictureOptions = listOf(
            PictureOption("u137_s6_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u137_s6_p2_q3_pc1_opt2", "menceritakan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u137_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u137_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u137_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s6_p2_m3_1", "讲述", "jiǎngshù", "menceritakan"),
            MatchPairItem("u137_s6_p2_m3_2", "象征", "xiàngzhēng", "melambangkan; simbol"),
            MatchPairItem("u137_s6_p2_m3_3", "以", "yǐ", "dengan, menggunakan")
        )
    ),

    Exercise(
        id = "u137_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melambangkan; simbol",
        sentenceWithBlank = "象征 (________)",
        targetHanzi = "象征",
        targetPinyin = "xiàngzhēng",
        correctAnswer = "xiangzheng",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "z", "h", "e", "o", "u", "s", "t"),
        audioToSpeak = "象征"
    ),

    Exercise(
        id = "u137_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan, menggunakan",
        sentenceWithBlank = "以 (________)",
        targetHanzi = "以",
        targetPinyin = "yǐ",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "以"
    ),

    Exercise(
        id = "u137_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 为 我们 讲述 这本 书。",
        targetPinyin = "Lǎoshī wéi wǒmen jiǎngshù zhèběn shū.",
        targetTranslation = "Guru menceritakan buku ini untuk kami.",
        correctAnswer = "Guru menceritakan buku ini untuk kami.",
        audioToSpeak = "老师为我们讲述这本书。",
        options = listOf(
            "Guru menceritakan buku ini untuk kami.",
            "Kucing kecil berlari ke mana-mana di rumah.",
            "Di sekeliling sekolah ditanam banyak pohon.",
            "Silakan menunggu di sini."
        )
    ),

    Exercise(
        id = "u137_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 以 微笑 面对 每天。",
        targetPinyin = "Tā yǐ wēixiào miànduì měitiān.",
        targetTranslation = "Dia menghadapi setiap hari dengan senyuman.",
        correctAnswer = "Dia menghadapi setiap hari dengan senyuman.",
        illustrationRes = 0,
        audioToSpeak = "他以微笑面对每天。",
        options = listOf(
            "Dia menghadapi setiap hari dengan senyuman.",
            "Warna merah melambangkan kebahagiaan.",
            "Guru menceritakan buku ini untuk kami.",
            "Baterai ponsel habis."
        )
    ),

    Exercise(
        id = "u137_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menceritakan buku ini untuk kami.",
        targetHanzi = "老师 为 我们 讲述 这本 书。",
        targetPinyin = "Lǎoshī wéi wǒmen jiǎngshù zhèběn shū.",
        wordChips = listOf("我们:wǒmen", "为:wéi", "这本:zhèběn", "讲述:jiǎngshù", "老师:Lǎoshī", "书。:shū."),
        correctAnswer = "老师,为,我们,讲述,这本,书。",
        illustrationRes = 0,
        audioToSpeak = "老师为我们讲述这本书。"
    ),

    Exercise(
        id = "u137_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menghadapi setiap hari dengan senyuman.",
        targetHanzi = "他 以 微笑 面对 每天。",
        targetPinyin = "Tā yǐ wēixiào miànduì měitiān.",
        wordChips = listOf("以:yǐ", "面对:miànduì", "他:Tā", "微笑:wēixiào", "每天。:měitiān."),
        correctAnswer = "他,以,微笑,面对,每天。",
        audioToSpeak = "他以微笑面对每天。"
    )
)
