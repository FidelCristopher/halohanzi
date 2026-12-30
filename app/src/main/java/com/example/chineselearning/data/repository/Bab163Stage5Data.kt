package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage5Part1Exercises = listOf(
    Exercise(
        id = "u163_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他爸爸是商人。",
        targetPinyin = "Tā bàba shì shāngrén.",
        targetTranslation = "Ayahnya adalah seorang pengusaha.",
        dialogueSpeakerText = "今天买东西有优惠。",
        dialogueSpeakerPinyin = "Jīntiān mǎi dōngxi yǒu yōuhuì.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爸爸:bàba", "是:shì", "他:Tā", "商人。:shāngrén."),
        correctAnswer = "他,爸爸,是,商人。",
        audioToSpeak = "他爸爸是商人。"
    ),
    Exercise(
        id = "u163_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天买东西有优惠。",
        targetPinyin = "Jīntiān mǎi dōngxi yǒu yōuhuì.",
        targetTranslation = "Hari ini belanja ada potongan harga.",
        dialogueSpeakerText = "他爸爸是商人。",
        dialogueSpeakerPinyin = "Tā bàba shì shāngrén.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "今天:Jīntiān", "优惠。:yōuhuì.", "东西:dōngxi", "买:mǎi"),
        correctAnswer = "今天,买,东西,有,优惠。",
        audioToSpeak = "今天买东西有优惠。"
    ),
    Exercise(
        id = "u163_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他爸爸是商人。",
        targetPinyin = "Tā bàba shì shāngrén.",
        targetTranslation = "Ayahnya adalah seorang pengusaha.",
        sentenceWithBlank = "____ 爸爸 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "商人。:shāngrén.", "爸爸:bàba", "是:shì"),
        correctAnswer = "他,商人。",
        audioToSpeak = "他爸爸是商人。"
    ),
    Exercise(
        id = "u163_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天买东西有优惠。",
        targetPinyin = "Jīntiān mǎi dōngxi yǒu yōuhuì.",
        targetTranslation = "Hari ini belanja ada potongan harga.",
        sentenceWithBlank = "____ 买 东西 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "优惠。:yōuhuì.", "有:yǒu", "东西:dōngxi"),
        correctAnswer = "今天,优惠。",
        audioToSpeak = "今天买东西有优惠。"
    ),
    Exercise(
        id = "u163_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商人",
        targetPinyin = "shāngrén",
        targetTranslation = "Pengusaha / pedagang",
        correctAnswer = "Pengusaha / pedagang",
        audioToSpeak = "商人",
        pictureOptions = listOf(
            PictureOption("u163_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u163_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u163_s5_p1_opt1_1", "Pengusaha / pedagang", "", R.drawable.art_work_office, true),
            PictureOption("u163_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u163_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机器",
        targetPinyin = "jīqì",
        targetTranslation = "Mesin",
        correctAnswer = "Mesin",
        audioToSpeak = "机器",
        pictureOptions = listOf(
            PictureOption("u163_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u163_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u163_s5_p1_opt2_1", "Mesin", "", R.drawable.art_digi_internet, true),
            PictureOption("u163_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u163_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优惠",
        targetPinyin = "yōuhuì",
        targetTranslation = "Potongan / promo",
        correctAnswer = "Potongan / promo",
        audioToSpeak = "优惠",
        pictureOptions = listOf(
            PictureOption("u163_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u163_s5_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u163_s5_p1_q3_pc1_opt2", "Potongan / promo", "", R.drawable.art_fam_home, true),
            PictureOption("u163_s5_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u163_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s5_p1_m3_1", "商人", "shāngrén", "Pengusaha / pedagang"),
            MatchPairItem("u163_s5_p1_m3_2", "机器", "jīqì", "Mesin"),
            MatchPairItem("u163_s5_p1_m3_3", "优惠", "yōuhuì", "Potongan / promo")
        )
    ),

    Exercise(
        id = "u163_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengusaha / pedagang",
        sentenceWithBlank = "商人 (________)",
        targetHanzi = "商人",
        targetPinyin = "shāngrén",
        correctAnswer = "shangren",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "r", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "商人"
    ),

    Exercise(
        id = "u163_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mesin",
        sentenceWithBlank = "机器 (________)",
        targetHanzi = "机器",
        targetPinyin = "jīqì",
        correctAnswer = "jiqi",
        keyboardKeys = listOf("j", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "机器"
    ),

    Exercise(
        id = "u163_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 爸爸 是 商人。",
        targetPinyin = "Tā bàba shì shāngrén.",
        targetTranslation = "Ayahnya adalah seorang pengusaha.",
        correctAnswer = "Ayahnya adalah seorang pengusaha.",
        audioToSpeak = "他爸爸是商人。",
        options = listOf(
            "Ayahnya adalah seorang pengusaha.",
            "Bisa berbahasa Mandarin adalah keunggulan saya.",
            "Saya suka tantangan baru.",
            "Rencana ini memiliki risiko."
        )
    ),

    Exercise(
        id = "u163_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 买 东西 有 优惠。",
        targetPinyin = "Jīntiān mǎi dōngxi yǒu yōuhuì.",
        targetTranslation = "Hari ini belanja ada potongan harga.",
        correctAnswer = "Hari ini belanja ada potongan harga.",
        illustrationRes = 0,
        audioToSpeak = "今天买东西有优惠。",
        options = listOf(
            "Hari ini belanja ada potongan harga.",
            "Mesin ini sangat praktis saat digunakan.",
            "Pelajar membeli tiket bioskop bisa mendapat potongan harga.",
            "Kamu pilih sendiri satu potong."
        )
    ),

    Exercise(
        id = "u163_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayahnya adalah seorang pengusaha.",
        targetHanzi = "他 爸爸 是 商人。",
        targetPinyin = "Tā bàba shì shāngrén.",
        wordChips = listOf("爸爸:bàba", "是:shì", "他:Tā", "商人。:shāngrén."),
        correctAnswer = "他,爸爸,是,商人。",
        illustrationRes = 0,
        audioToSpeak = "他爸爸是商人。"
    ),

    Exercise(
        id = "u163_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini belanja ada potongan harga.",
        targetHanzi = "今天 买 东西 有 优惠。",
        targetPinyin = "Jīntiān mǎi dōngxi yǒu yōuhuì.",
        wordChips = listOf("有:yǒu", "今天:Jīntiān", "优惠。:yōuhuì.", "东西:dōngxi", "买:mǎi"),
        correctAnswer = "今天,买,东西,有,优惠。",
        audioToSpeak = "今天买东西有优惠。"
    )
)

val bab163Stage5Part2Exercises = listOf(
    Exercise(
        id = "u163_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机器",
        targetPinyin = "jīqì",
        targetTranslation = "Mesin",
        correctAnswer = "Mesin",
        audioToSpeak = "机器",
        pictureOptions = listOf(
            PictureOption("u163_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u163_s5_p2_opt1_1", "Mesin", "", R.drawable.art_digi_internet, true),
            PictureOption("u163_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u163_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u163_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优惠",
        targetPinyin = "yōuhuì",
        targetTranslation = "Potongan / promo",
        correctAnswer = "Potongan / promo",
        audioToSpeak = "优惠",
        pictureOptions = listOf(
            PictureOption("u163_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u163_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u163_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u163_s5_p2_opt2_1", "Potongan / promo", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u163_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商人",
        targetPinyin = "shāngrén",
        targetTranslation = "Pengusaha / pedagang",
        correctAnswer = "Pengusaha / pedagang",
        audioToSpeak = "商人",
        pictureOptions = listOf(
            PictureOption("u163_s5_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u163_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u163_s5_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u163_s5_p2_q3_pc1_opt2", "Pengusaha / pedagang", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u163_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s5_p2_m3_1", "商人", "shāngrén", "Pengusaha / pedagang"),
            MatchPairItem("u163_s5_p2_m3_2", "机器", "jīqì", "Mesin"),
            MatchPairItem("u163_s5_p2_m3_3", "优惠", "yōuhuì", "Potongan / promo")
        )
    ),

    Exercise(
        id = "u163_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mesin",
        sentenceWithBlank = "机器 (________)",
        targetHanzi = "机器",
        targetPinyin = "jīqì",
        correctAnswer = "jiqi",
        keyboardKeys = listOf("j", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "机器"
    ),

    Exercise(
        id = "u163_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Potongan / promo",
        sentenceWithBlank = "优惠 (________)",
        targetHanzi = "优惠",
        targetPinyin = "yōuhuì",
        correctAnswer = "youhui",
        keyboardKeys = listOf("y", "o", "u", "h", "i", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "优惠"
    ),

    Exercise(
        id = "u163_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 机器 用 起来 很方便。",
        targetPinyin = "Zhè tái jīqì yòng qǐlái hěnfāngbiàn.",
        targetTranslation = "Mesin ini sangat praktis saat digunakan.",
        correctAnswer = "Mesin ini sangat praktis saat digunakan.",
        audioToSpeak = "这台机器用起来很方便。",
        options = listOf(
            "Mesin ini sangat praktis saat digunakan.",
            "Saya suka tantangan baru.",
            "Rencana ini memiliki risiko.",
            "Saya pernah pergi ke kota itu."
        )
    ),

    Exercise(
        id = "u163_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学生 买 电影票 可以 享受 优惠。",
        targetPinyin = "Xuéshēng mǎi diànyǐngpiào kěyǐ xiǎngshòu yōuhuì.",
        targetTranslation = "Pelajar membeli tiket bioskop bisa mendapat potongan harga.",
        correctAnswer = "Pelajar membeli tiket bioskop bisa mendapat potongan harga.",
        illustrationRes = 0,
        audioToSpeak = "学生买电影票可以享受优惠。",
        options = listOf(
            "Pelajar membeli tiket bioskop bisa mendapat potongan harga.",
            "Mesin ini sangat praktis saat digunakan.",
            "Kamu pilih sendiri satu potong.",
            "Tolong langsung tutup pintunya."
        )
    ),

    Exercise(
        id = "u163_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mesin ini sangat praktis saat digunakan.",
        targetHanzi = "这 台 机器 用 起来 很方便。",
        targetPinyin = "Zhè tái jīqì yòng qǐlái hěnfāngbiàn.",
        wordChips = listOf("台:tái", "机器:jīqì", "很方便。:hěnfāngbiàn.", "用:yòng", "起来:qǐlái", "这:Zhè"),
        correctAnswer = "这,台,机器,用,起来,很方便。",
        illustrationRes = 0,
        audioToSpeak = "这台机器用起来很方便。"
    ),

    Exercise(
        id = "u163_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelajar membeli tiket bioskop bisa mendapat potongan harga.",
        targetHanzi = "学生 买 电影票 可以 享受 优惠。",
        targetPinyin = "Xuéshēng mǎi diànyǐngpiào kěyǐ xiǎngshòu yōuhuì.",
        wordChips = listOf("优惠。:yōuhuì.", "享受:xiǎngshòu", "可以:kěyǐ", "买:mǎi", "电影票:diànyǐngpiào", "学生:Xuéshēng"),
        correctAnswer = "学生,买,电影票,可以,享受,优惠。",
        audioToSpeak = "学生买电影票可以享受优惠。"
    )
)
