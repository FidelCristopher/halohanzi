package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage2Part1Exercises = listOf(
    Exercise(
        id = "u97_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是优秀青年。",
        targetPinyin = "Tā shì yōuxiù qīngnián.",
        targetTranslation = "Dia adalah pemuda yang unggul.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "优秀:yōuxiù", "他:Tā", "青年。:qīngnián."),
        correctAnswer = "他,是,优秀,青年。",
        audioToSpeak = "他是优秀青年。"
    ),
    Exercise(
        id = "u97_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷进入老年了。",
        targetPinyin = "Yéye jìnrù lǎonián le.",
        targetTranslation = "Kakek sudah memasuki usia lanjut.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("进入:jìnrù", "老年:lǎonián", "爷爷:Yéye", "了。:le."),
        correctAnswer = "爷爷,进入,老年,了。",
        audioToSpeak = "爷爷进入老年了。"
    ),
    Exercise(
        id = "u97_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是优秀青年。",
        targetPinyin = "Tā shì yōuxiù qīngnián.",
        targetTranslation = "Dia adalah pemuda yang unggul.",
        sentenceWithBlank = "____ 是 优秀 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "青年。:qīngnián.", "是:shì", "优秀:yōuxiù"),
        correctAnswer = "他,青年。",
        audioToSpeak = "他是优秀青年。"
    ),
    Exercise(
        id = "u97_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷进入老年了。",
        targetPinyin = "Yéye jìnrù lǎonián le.",
        targetTranslation = "Kakek sudah memasuki usia lanjut.",
        sentenceWithBlank = "____ 进入 老年 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "了。:le.", "进入:jìnrù", "老年:lǎonián"),
        correctAnswer = "爷爷,了。",
        audioToSpeak = "爷爷进入老年了。"
    ),
    Exercise(
        id = "u97_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少年",
        targetPinyin = "shàonián",
        targetTranslation = "Remaja",
        correctAnswer = "Remaja",
        audioToSpeak = "少年",
        pictureOptions = listOf(
            PictureOption("u97_s2_p1_opt1_1", "Remaja", "", R.drawable.art_person_murid, true),
            PictureOption("u97_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u97_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u97_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u97_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "青年",
        targetPinyin = "qīngnián",
        targetTranslation = "Pemuda / kaum muda",
        correctAnswer = "Pemuda / kaum muda",
        audioToSpeak = "青年",
        pictureOptions = listOf(
            PictureOption("u97_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u97_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u97_s2_p1_opt2_1", "Pemuda / kaum muda", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u97_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u97_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老年",
        targetPinyin = "lǎonián",
        targetTranslation = "Lansia / usia lanjut",
        correctAnswer = "Lansia / usia lanjut",
        audioToSpeak = "老年",
        pictureOptions = listOf(
            PictureOption("u97_s2_p1_q3_pc1_opt3", "Lansia / usia lanjut", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u97_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u97_s2_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u97_s2_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u97_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s2_p1_m3_1", "少年", "shàonián", "Remaja"),
            MatchPairItem("u97_s2_p1_m3_2", "青年", "qīngnián", "Pemuda / kaum muda"),
            MatchPairItem("u97_s2_p1_m3_3", "老年", "lǎonián", "Lansia / usia lanjut")
        )
    ),

    Exercise(
        id = "u97_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Remaja",
        sentenceWithBlank = "少年 (________)",
        targetHanzi = "少年",
        targetPinyin = "shàonián",
        correctAnswer = "shaonian",
        keyboardKeys = listOf("s", "h", "a", "o", "n", "i", "e", "u", "g", "t", "l", "m"),
        audioToSpeak = "少年"
    ),

    Exercise(
        id = "u97_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemuda / kaum muda",
        sentenceWithBlank = "青年 (________)",
        targetHanzi = "青年",
        targetPinyin = "qīngnián",
        correctAnswer = "qingnian",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "青年"
    ),

    Exercise(
        id = "u97_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 优秀 青年。",
        targetPinyin = "Tā shì yōuxiù qīngnián.",
        targetTranslation = "Dia adalah pemuda yang unggul.",
        correctAnswer = "Dia adalah pemuda yang unggul.",
        audioToSpeak = "他是优秀青年。",
        options = listOf(
            "Dia adalah pemuda yang unggul.",
            "Masa remaja harus belajar dengan sungguh-sungguh.",
            "Kaum muda seharusnya banyak membantu lansia.",
            "Silakan tulis jenis kelaminmu."
        )
    ),

    Exercise(
        id = "u97_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 进入 老年 了。",
        targetPinyin = "Yéye jìnrù lǎonián le.",
        targetTranslation = "Kakek sudah memasuki usia lanjut.",
        correctAnswer = "Kakek sudah memasuki usia lanjut.",
        illustrationRes = 0,
        audioToSpeak = "爷爷进入老年了。",
        options = listOf(
            "Kakek sudah memasuki usia lanjut.",
            "Di sini ada banyak wanita.",
            "Di sini jumlah pria dan wanita sama banyak.",
            "Pekerjaan ini tidak memandang jenis kelamin."
        )
    ),

    Exercise(
        id = "u97_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah pemuda yang unggul.",
        targetHanzi = "他 是 优秀 青年。",
        targetPinyin = "Tā shì yōuxiù qīngnián.",
        wordChips = listOf("是:shì", "优秀:yōuxiù", "他:Tā", "青年。:qīngnián."),
        correctAnswer = "他,是,优秀,青年。",
        illustrationRes = 0,
        audioToSpeak = "他是优秀青年。"
    ),

    Exercise(
        id = "u97_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek sudah memasuki usia lanjut.",
        targetHanzi = "爷爷 进入 老年 了。",
        targetPinyin = "Yéye jìnrù lǎonián le.",
        wordChips = listOf("进入:jìnrù", "老年:lǎonián", "爷爷:Yéye", "了。:le."),
        correctAnswer = "爷爷,进入,老年,了。",
        audioToSpeak = "爷爷进入老年了。"
    )
)

val bab97Stage2Part2Exercises = listOf(
    Exercise(
        id = "u97_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "青年",
        targetPinyin = "qīngnián",
        targetTranslation = "Pemuda / kaum muda",
        correctAnswer = "Pemuda / kaum muda",
        audioToSpeak = "青年",
        pictureOptions = listOf(
            PictureOption("u97_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u97_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u97_s2_p2_opt1_1", "Pemuda / kaum muda", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u97_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u97_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老年",
        targetPinyin = "lǎonián",
        targetTranslation = "Lansia / usia lanjut",
        correctAnswer = "Lansia / usia lanjut",
        audioToSpeak = "老年",
        pictureOptions = listOf(
            PictureOption("u97_s2_p2_opt2_1", "Lansia / usia lanjut", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u97_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u97_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u97_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u97_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少年",
        targetPinyin = "shàonián",
        targetTranslation = "Remaja",
        correctAnswer = "Remaja",
        audioToSpeak = "少年",
        pictureOptions = listOf(
            PictureOption("u97_s2_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u97_s2_p2_q3_pc1_opt1", "Remaja", "", R.drawable.art_person_murid, true),
            PictureOption("u97_s2_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u97_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u97_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s2_p2_m3_1", "少年", "shàonián", "Remaja"),
            MatchPairItem("u97_s2_p2_m3_2", "青年", "qīngnián", "Pemuda / kaum muda"),
            MatchPairItem("u97_s2_p2_m3_3", "老年", "lǎonián", "Lansia / usia lanjut")
        )
    ),

    Exercise(
        id = "u97_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemuda / kaum muda",
        sentenceWithBlank = "青年 (________)",
        targetHanzi = "青年",
        targetPinyin = "qīngnián",
        correctAnswer = "qingnian",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "青年"
    ),

    Exercise(
        id = "u97_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lansia / usia lanjut",
        sentenceWithBlank = "老年 (________)",
        targetHanzi = "老年",
        targetPinyin = "lǎonián",
        correctAnswer = "laonian",
        keyboardKeys = listOf("l", "a", "o", "n", "i", "e", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "老年"
    ),

    Exercise(
        id = "u97_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "少年 时期 要 好好 学习。",
        targetPinyin = "Shàonián shíqī yào hǎohǎo xuéxí.",
        targetTranslation = "Masa remaja harus belajar dengan sungguh-sungguh.",
        correctAnswer = "Masa remaja harus belajar dengan sungguh-sungguh.",
        audioToSpeak = "少年时期要好好学习。",
        options = listOf(
            "Masa remaja harus belajar dengan sungguh-sungguh.",
            "Kaum muda seharusnya banyak membantu lansia.",
            "Silakan tulis jenis kelaminmu.",
            "Di sini ada banyak wanita."
        )
    ),

    Exercise(
        id = "u97_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "青年 应该 多 帮助 老年 人。",
        targetPinyin = "Qīngnián yīnggāi duō bāngzhù lǎonián rén.",
        targetTranslation = "Kaum muda seharusnya banyak membantu lansia.",
        correctAnswer = "Kaum muda seharusnya banyak membantu lansia.",
        illustrationRes = 0,
        audioToSpeak = "青年应该多帮助老年人。",
        options = listOf(
            "Kaum muda seharusnya banyak membantu lansia.",
            "Di sini jumlah pria dan wanita sama banyak.",
            "Pekerjaan ini tidak memandang jenis kelamin.",
            "Jumlah orang di kelas kami banyak."
        )
    ),

    Exercise(
        id = "u97_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masa remaja harus belajar dengan sungguh-sungguh.",
        targetHanzi = "少年 时期 要 好好 学习。",
        targetPinyin = "Shàonián shíqī yào hǎohǎo xuéxí.",
        wordChips = listOf("学习。:xuéxí.", "要:yào", "好好:hǎohǎo", "少年:Shàonián", "时期:shíqī"),
        correctAnswer = "少年,时期,要,好好,学习。",
        illustrationRes = 0,
        audioToSpeak = "少年时期要好好学习。"
    ),

    Exercise(
        id = "u97_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaum muda seharusnya banyak membantu lansia.",
        targetHanzi = "青年 应该 多 帮助 老年 人。",
        targetPinyin = "Qīngnián yīnggāi duō bāngzhù lǎonián rén.",
        wordChips = listOf("帮助:bāngzhù", "多:duō", "应该:yīnggāi", "老年:lǎonián", "人。:rén.", "青年:Qīngnián"),
        correctAnswer = "青年,应该,多,帮助,老年,人。",
        audioToSpeak = "青年应该多帮助老年人。"
    )
)
