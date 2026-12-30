package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab226Stage4Part1Exercises = listOf(
    Exercise(
        id = "u226_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "两家公司的业务往来一直非常顺利",
        targetPinyin = "Liǎng jiā gōngsī de yèwù wǎnglái yìzhí fēicháng shùnlì",
        targetTranslation = "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
        dialogueSpeakerText = "由于天气原因航班暂未公布起飞时间",
        dialogueSpeakerPinyin = "Yóuyú tiānqì yuányīn hángbān zàn wèi gōngbù qǐfēi shíjiān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "的:de", "两:Liǎng", "往来:wǎnglái", "公司:gōngsī", "业务:yèwù", "一直:yìzhí", "家:jiā", "顺利:shùnlì"),
        correctAnswer = "两,家,公司,的,业务,往来,一直,非常,顺利",
        audioToSpeak = "两家公司的业务往来一直非常顺利"
    ),
    Exercise(
        id = "u226_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "由于天气原因航班暂未公布起飞时间",
        targetPinyin = "Yóuyú tiānqì yuányīn hángbān zàn wèi gōngbù qǐfēi shíjiān",
        targetTranslation = "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
        dialogueSpeakerText = "两家公司的业务往来一直非常顺利",
        dialogueSpeakerPinyin = "Liǎng jiā gōngsī de yèwù wǎnglái yìzhí fēicháng shùnlì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("由于:Yóuyú", "公布:gōngbù", "航班:hángbān", "原因:yuányīn", "天气:tiānqì", "起飞:qǐfēi", "时间:shíjiān", "暂:zàn", "未:wèi"),
        correctAnswer = "由于,天气,原因,航班,暂,未,公布,起飞,时间",
        audioToSpeak = "由于天气原因航班暂未公布起飞时间"
    ),
    Exercise(
        id = "u226_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "两家公司的业务往来一直非常顺利",
        targetPinyin = "Liǎng jiā gōngsī de yèwù wǎnglái yìzhí fēicháng shùnlì",
        targetTranslation = "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
        sentenceWithBlank = "____ 家 公司 的 业务 往来 一直 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("两:Liǎng", "顺利:shùnlì", "非常:fēicháng", "的:de"),
        correctAnswer = "两,顺利",
        audioToSpeak = "两家公司的业务往来一直非常顺利"
    ),
    Exercise(
        id = "u226_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "由于天气原因航班暂未公布起飞时间",
        targetPinyin = "Yóuyú tiānqì yuányīn hángbān zàn wèi gōngbù qǐfēi shíjiān",
        targetTranslation = "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
        sentenceWithBlank = "____ 天气 原因 航班 暂 未 公布 起飞 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("由于:Yóuyú", "时间:shíjiān", "公布:gōngbù", "航班:hángbān"),
        correctAnswer = "由于,时间",
        audioToSpeak = "由于天气原因航班暂未公布起飞时间"
    ),
    Exercise(
        id = "u226_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往来",
        targetPinyin = "wǎnglái",
        targetTranslation = "hubungan timbal balik",
        correctAnswer = "hubungan timbal balik",
        audioToSpeak = "往来",
        pictureOptions = listOf(
            PictureOption("u226_s4_p1_opt1_1", "hubungan timbal balik", "", R.drawable.art_nature_flower, true),
            PictureOption("u226_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u226_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u226_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u226_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未",
        targetPinyin = "wèi",
        targetTranslation = "belum / tidak (formal)",
        correctAnswer = "belum / tidak (formal)",
        audioToSpeak = "未",
        pictureOptions = listOf(
            PictureOption("u226_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u226_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u226_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u226_s4_p1_opt2_1", "belum / tidak (formal)", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u226_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从未",
        targetPinyin = "cóngwèi",
        targetTranslation = "belum pernah sama sekali",
        correctAnswer = "belum pernah sama sekali",
        audioToSpeak = "从未",
        pictureOptions = listOf(
            PictureOption("u226_s4_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u226_s4_p1_q3_pc1_opt2", "belum pernah sama sekali", "", R.drawable.art_gram_future, true),
            PictureOption("u226_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u226_s4_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u226_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s4_p1_m3_1", "往来", "wǎnglái", "hubungan timbal balik"),
            MatchPairItem("u226_s4_p1_m3_2", "未", "wèi", "belum / tidak (formal)"),
            MatchPairItem("u226_s4_p1_m3_3", "从未", "cóngwèi", "belum pernah sama sekali")
        )
    ),

    Exercise(
        id = "u226_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hubungan timbal balik",
        sentenceWithBlank = "往来 (________)",
        targetHanzi = "往来",
        targetPinyin = "wǎnglái",
        correctAnswer = "wanglai",
        keyboardKeys = listOf("w", "a", "n", "g", "l", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "往来"
    ),

    Exercise(
        id = "u226_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belum / tidak (formal)",
        sentenceWithBlank = "未 (________)",
        targetHanzi = "未",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "未"
    ),

    Exercise(
        id = "u226_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 家 公司 的 业务 往来 一直 非常 顺利",
        targetPinyin = "Liǎng jiā gōngsī de yèwù wǎnglái yìzhí fēicháng shùnlì",
        targetTranslation = "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
        correctAnswer = "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
        audioToSpeak = "两家公司的业务往来一直非常顺利",
        options = listOf(
            "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
            "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
            "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.",
            "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik."
        )
    ),

    Exercise(
        id = "u226_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "由于 天气 原因 航班 暂 未 公布 起飞 时间",
        targetPinyin = "Yóuyú tiānqì yuányīn hángbān zàn wèi gōngbù qǐfēi shíjiān",
        targetTranslation = "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
        correctAnswer = "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
        illustrationRes = 0,
        audioToSpeak = "由于天气原因航班暂未公布起飞时间",
        options = listOf(
            "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
            "Dia tidak pernah menyerah pada mimpinya menjadi penulis.",
            "Produk termahal belum tentu paling cocok untukmu.",
            "Karena di luar hujan deras ya sudahlah, pergi lain hari saja."
        )
    ),

    Exercise(
        id = "u226_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
        targetHanzi = "两 家 公司 的 业务 往来 一直 非常 顺利",
        targetPinyin = "Liǎng jiā gōngsī de yèwù wǎnglái yìzhí fēicháng shùnlì",
        wordChips = listOf("非常:fēicháng", "的:de", "两:Liǎng", "往来:wǎnglái", "公司:gōngsī", "业务:yèwù", "一直:yìzhí", "家:jiā", "顺利:shùnlì"),
        correctAnswer = "两,家,公司,的,业务,往来,一直,非常,顺利",
        illustrationRes = 0,
        audioToSpeak = "两家公司的业务往来一直非常顺利"
    ),

    Exercise(
        id = "u226_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
        targetHanzi = "由于 天气 原因 航班 暂 未 公布 起飞 时间",
        targetPinyin = "Yóuyú tiānqì yuányīn hángbān zàn wèi gōngbù qǐfēi shíjiān",
        wordChips = listOf("由于:Yóuyú", "公布:gōngbù", "航班:hángbān", "原因:yuányīn", "天气:tiānqì", "起飞:qǐfēi", "时间:shíjiān", "暂:zàn", "未:wèi"),
        correctAnswer = "由于,天气,原因,航班,暂,未,公布,起飞,时间",
        audioToSpeak = "由于天气原因航班暂未公布起飞时间"
    )
)

val bab226Stage4Part2Exercises = listOf(
    Exercise(
        id = "u226_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未",
        targetPinyin = "wèi",
        targetTranslation = "belum / tidak (formal)",
        correctAnswer = "belum / tidak (formal)",
        audioToSpeak = "未",
        pictureOptions = listOf(
            PictureOption("u226_s4_p2_opt1_1", "belum / tidak (formal)", "", R.drawable.art_gram_future, true),
            PictureOption("u226_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u226_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u226_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u226_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从未",
        targetPinyin = "cóngwèi",
        targetTranslation = "belum pernah sama sekali",
        correctAnswer = "belum pernah sama sekali",
        audioToSpeak = "从未",
        pictureOptions = listOf(
            PictureOption("u226_s4_p2_opt2_1", "belum pernah sama sekali", "", R.drawable.art_gram_future, true),
            PictureOption("u226_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u226_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u226_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u226_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往来",
        targetPinyin = "wǎnglái",
        targetTranslation = "hubungan timbal balik",
        correctAnswer = "hubungan timbal balik",
        audioToSpeak = "往来",
        pictureOptions = listOf(
            PictureOption("u226_s4_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u226_s4_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u226_s4_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u226_s4_p2_q3_pc1_opt1", "hubungan timbal balik", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u226_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s4_p2_m3_1", "往来", "wǎnglái", "hubungan timbal balik"),
            MatchPairItem("u226_s4_p2_m3_2", "未", "wèi", "belum / tidak (formal)"),
            MatchPairItem("u226_s4_p2_m3_3", "从未", "cóngwèi", "belum pernah sama sekali")
        )
    ),

    Exercise(
        id = "u226_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belum / tidak (formal)",
        sentenceWithBlank = "未 (________)",
        targetHanzi = "未",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "未"
    ),

    Exercise(
        id = "u226_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belum pernah sama sekali",
        sentenceWithBlank = "从未 (________)",
        targetHanzi = "从未",
        targetPinyin = "cóngwèi",
        correctAnswer = "congwei",
        keyboardKeys = listOf("c", "o", "n", "g", "w", "e", "i", "a", "u", "h", "s", "t"),
        audioToSpeak = "从未"
    ),

    Exercise(
        id = "u226_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 从未 见过 如此 壮观 的 日出 景色",
        targetPinyin = "Wǒ cóngwèi jiànguo rúcǐ zhuàngguān de rìchū jǐngsè",
        targetTranslation = "Saya belum pernah melihat pemandangan matahari terbit semegah ini.",
        correctAnswer = "Saya belum pernah melihat pemandangan matahari terbit semegah ini.",
        audioToSpeak = "我从未见过如此壮观的日出景色",
        options = listOf(
            "Saya belum pernah melihat pemandangan matahari terbit semegah ini.",
            "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.",
            "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik.",
            "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar."
        )
    ),

    Exercise(
        id = "u226_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 从未 放弃 过 成为 作家 的 梦想",
        targetPinyin = "Tā cóngwèi fàngqì guo chéngwéi zuòjiā de mèngxiǎng",
        targetTranslation = "Dia tidak pernah menyerah pada mimpinya menjadi penulis.",
        correctAnswer = "Dia tidak pernah menyerah pada mimpinya menjadi penulis.",
        illustrationRes = 0,
        audioToSpeak = "他从未放弃过成为作家的梦想",
        options = listOf(
            "Dia tidak pernah menyerah pada mimpinya menjadi penulis.",
            "Produk termahal belum tentu paling cocok untukmu.",
            "Karena di luar hujan deras ya sudahlah, pergi lain hari saja.",
            "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap."
        )
    ),

    Exercise(
        id = "u226_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya belum pernah melihat pemandangan matahari terbit semegah ini.",
        targetHanzi = "我 从未 见过 如此 壮观 的 日出 景色",
        targetPinyin = "Wǒ cóngwèi jiànguo rúcǐ zhuàngguān de rìchū jǐngsè",
        wordChips = listOf("的:de", "我:Wǒ", "如此:rúcǐ", "从未:cóngwèi", "景色:jǐngsè", "壮观:zhuàngguān", "日出:rìchū", "见过:jiànguo"),
        correctAnswer = "我,从未,见过,如此,壮观,的,日出,景色",
        illustrationRes = 0,
        audioToSpeak = "我从未见过如此壮观的日出景色"
    ),

    Exercise(
        id = "u226_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak pernah menyerah pada mimpinya menjadi penulis.",
        targetHanzi = "他 从未 放弃 过 成为 作家 的 梦想",
        targetPinyin = "Tā cóngwèi fàngqì guo chéngwéi zuòjiā de mèngxiǎng",
        wordChips = listOf("成为:chéngwéi", "放弃:fàngqì", "过:guo", "从未:cóngwèi", "作家:zuòjiā", "他:Tā", "梦想:mèngxiǎng", "的:de"),
        correctAnswer = "他,从未,放弃,过,成为,作家,的,梦想",
        audioToSpeak = "他从未放弃过成为作家的梦想"
    )
)
