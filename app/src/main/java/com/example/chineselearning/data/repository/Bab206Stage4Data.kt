package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab206Stage4Part1Exercises = listOf(
    Exercise(
        id = "u206_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "离开房间前请随手关掉电灯开关",
        targetPinyin = "Líkāi fángjiān qián qǐng suíshǒu guāndiào diàndēng kāiguān",
        targetTranslation = "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
        dialogueSpeakerText = "冬天洗澡前记得提前打开热水器",
        dialogueSpeakerPinyin = "Dōngtiān xǐzǎo qián jìde tíqián dǎkāi rèshuǐqì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("随手:suíshǒu", "前:qián", "离开:Líkāi", "电灯:diàndēng", "开关:kāiguān", "房间:fángjiān", "请:qǐng", "关掉:guāndiào"),
        correctAnswer = "离开,房间,前,请,随手,关掉,电灯,开关",
        audioToSpeak = "离开房间前请随手关掉电灯开关"
    ),
    Exercise(
        id = "u206_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冬天洗澡前记得提前打开热水器",
        targetPinyin = "Dōngtiān xǐzǎo qián jìde tíqián dǎkāi rèshuǐqì",
        targetTranslation = "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
        dialogueSpeakerText = "离开房间前请随手关掉电灯开关",
        dialogueSpeakerPinyin = "Líkāi fángjiān qián qǐng suíshǒu guāndiào diàndēng kāiguān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("前:qián", "洗澡:xǐzǎo", "冬天:Dōngtiān", "打开:dǎkāi", "热水器:rèshuǐqì", "记得:jìde", "提前:tíqián"),
        correctAnswer = "冬天,洗澡,前,记得,提前,打开,热水器",
        audioToSpeak = "冬天洗澡前记得提前打开热水器"
    ),
    Exercise(
        id = "u206_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "离开房间前请随手关掉电灯开关",
        targetPinyin = "Líkāi fángjiān qián qǐng suíshǒu guāndiào diàndēng kāiguān",
        targetTranslation = "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
        sentenceWithBlank = "____ 房间 前 请 随手 关掉 电灯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("离开:Líkāi", "开关:kāiguān", "随手:suíshǒu", "前:qián"),
        correctAnswer = "离开,开关",
        audioToSpeak = "离开房间前请随手关掉电灯开关"
    ),
    Exercise(
        id = "u206_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冬天洗澡前记得提前打开热水器",
        targetPinyin = "Dōngtiān xǐzǎo qián jìde tíqián dǎkāi rèshuǐqì",
        targetTranslation = "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
        sentenceWithBlank = "____ 洗澡 前 记得 提前 打开 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冬天:Dōngtiān", "热水器:rèshuǐqì", "前:qián", "洗澡:xǐzǎo"),
        correctAnswer = "冬天,热水器",
        audioToSpeak = "冬天洗澡前记得提前打开热水器"
    ),
    Exercise(
        id = "u206_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开关",
        targetPinyin = "kāiguān",
        targetTranslation = "sakelar / tombol on-off",
        correctAnswer = "sakelar / tombol on-off",
        audioToSpeak = "开关",
        pictureOptions = listOf(
            PictureOption("u206_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u206_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u206_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u206_s4_p1_opt1_1", "sakelar / tombol on-off", "", R.drawable.art_fam_room, true)
        )
    ),

    Exercise(
        id = "u206_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热水器",
        targetPinyin = "rèshuǐqì",
        targetTranslation = "pemanas air (water heater)",
        correctAnswer = "pemanas air (water heater)",
        audioToSpeak = "热水器",
        pictureOptions = listOf(
            PictureOption("u206_s4_p1_opt2_3", "air", "", R.drawable.art_food_cake, false),
            PictureOption("u206_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u206_s4_p1_opt2_1", "pemanas air (water heater)", "", R.drawable.art_food_water, true),
            PictureOption("u206_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u206_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瓷器",
        targetPinyin = "cíqì",
        targetTranslation = "porselen / keramik",
        correctAnswer = "porselen / keramik",
        audioToSpeak = "瓷器",
        pictureOptions = listOf(
            PictureOption("u206_s4_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u206_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u206_s4_p1_q3_pc1_opt1", "porselen / keramik", "", R.drawable.art_food_cup, true),
            PictureOption("u206_s4_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u206_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s4_p1_m3_1", "开关", "kāiguān", "sakelar / tombol on-off"),
            MatchPairItem("u206_s4_p1_m3_2", "热水器", "rèshuǐqì", "pemanas air (water heater)"),
            MatchPairItem("u206_s4_p1_m3_3", "瓷器", "cíqì", "porselen / keramik")
        )
    ),

    Exercise(
        id = "u206_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sakelar / tombol on-off",
        sentenceWithBlank = "开关 (________)",
        targetHanzi = "开关",
        targetPinyin = "kāiguān",
        correctAnswer = "kaiguan",
        keyboardKeys = listOf("k", "a", "i", "g", "u", "n", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "开关"
    ),

    Exercise(
        id = "u206_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemanas air (water heater)",
        sentenceWithBlank = "热水器 (________)",
        targetHanzi = "热水器",
        targetPinyin = "rèshuǐqì",
        correctAnswer = "reshuiqi",
        keyboardKeys = listOf("r", "e", "s", "h", "u", "i", "q", "a", "o", "n", "g", "t"),
        audioToSpeak = "热水器"
    ),

    Exercise(
        id = "u206_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离开 房间 前 请 随手 关掉 电灯 开关",
        targetPinyin = "Líkāi fángjiān qián qǐng suíshǒu guāndiào diàndēng kāiguān",
        targetTranslation = "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
        correctAnswer = "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
        audioToSpeak = "离开房间前请随手关掉电灯开关",
        options = listOf(
            "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
            "Sepiring kacang tanah goreng ini harum dan renyah.",
            "Kemeja katun murni ini sangat lembut dipakai.",
            "Kalau alergi kacang tanah saat beli camilan harus cek komposisi."
        )
    ),

    Exercise(
        id = "u206_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "冬天 洗澡 前 记得 提前 打开 热水器",
        targetPinyin = "Dōngtiān xǐzǎo qián jìde tíqián dǎkāi rèshuǐqì",
        targetTranslation = "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
        correctAnswer = "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
        illustrationRes = 0,
        audioToSpeak = "冬天洗澡前记得提前打开热水器",
        options = listOf(
            "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
            "Di dinding pintu dapur terpasang dua buah sakelar.",
            "Hakim mengadili kasus ini dengan adil.",
            "Komandan memberi perintah untuk segera berangkat."
        )
    ),

    Exercise(
        id = "u206_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
        targetHanzi = "离开 房间 前 请 随手 关掉 电灯 开关",
        targetPinyin = "Líkāi fángjiān qián qǐng suíshǒu guāndiào diàndēng kāiguān",
        wordChips = listOf("随手:suíshǒu", "前:qián", "离开:Líkāi", "电灯:diàndēng", "开关:kāiguān", "房间:fángjiān", "请:qǐng", "关掉:guāndiào"),
        correctAnswer = "离开,房间,前,请,随手,关掉,电灯,开关",
        illustrationRes = 0,
        audioToSpeak = "离开房间前请随手关掉电灯开关"
    ),

    Exercise(
        id = "u206_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
        targetHanzi = "冬天 洗澡 前 记得 提前 打开 热水器",
        targetPinyin = "Dōngtiān xǐzǎo qián jìde tíqián dǎkāi rèshuǐqì",
        wordChips = listOf("前:qián", "洗澡:xǐzǎo", "冬天:Dōngtiān", "打开:dǎkāi", "热水器:rèshuǐqì", "记得:jìde", "提前:tíqián"),
        correctAnswer = "冬天,洗澡,前,记得,提前,打开,热水器",
        audioToSpeak = "冬天洗澡前记得提前打开热水器"
    )
)

val bab206Stage4Part2Exercises = listOf(
    Exercise(
        id = "u206_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热水器",
        targetPinyin = "rèshuǐqì",
        targetTranslation = "pemanas air (water heater)",
        correctAnswer = "pemanas air (water heater)",
        audioToSpeak = "热水器",
        pictureOptions = listOf(
            PictureOption("u206_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u206_s4_p2_opt1_1", "pemanas air (water heater)", "", R.drawable.art_food_water, true),
            PictureOption("u206_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u206_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u206_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瓷器",
        targetPinyin = "cíqì",
        targetTranslation = "porselen / keramik",
        correctAnswer = "porselen / keramik",
        audioToSpeak = "瓷器",
        pictureOptions = listOf(
            PictureOption("u206_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u206_s4_p2_opt2_1", "porselen / keramik", "", R.drawable.art_food_cup, true),
            PictureOption("u206_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u206_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u206_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开关",
        targetPinyin = "kāiguān",
        targetTranslation = "sakelar / tombol on-off",
        correctAnswer = "sakelar / tombol on-off",
        audioToSpeak = "开关",
        pictureOptions = listOf(
            PictureOption("u206_s4_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u206_s4_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u206_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u206_s4_p2_q3_pc1_opt2", "sakelar / tombol on-off", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u206_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s4_p2_m3_1", "开关", "kāiguān", "sakelar / tombol on-off"),
            MatchPairItem("u206_s4_p2_m3_2", "热水器", "rèshuǐqì", "pemanas air (water heater)"),
            MatchPairItem("u206_s4_p2_m3_3", "瓷器", "cíqì", "porselen / keramik")
        )
    ),

    Exercise(
        id = "u206_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemanas air (water heater)",
        sentenceWithBlank = "热水器 (________)",
        targetHanzi = "热水器",
        targetPinyin = "rèshuǐqì",
        correctAnswer = "reshuiqi",
        keyboardKeys = listOf("r", "e", "s", "h", "u", "i", "q", "a", "o", "n", "g", "t"),
        audioToSpeak = "热水器"
    ),

    Exercise(
        id = "u206_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "porselen / keramik",
        sentenceWithBlank = "瓷器 (________)",
        targetHanzi = "瓷器",
        targetPinyin = "cíqì",
        correctAnswer = "ciqi",
        keyboardKeys = listOf("c", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "瓷器"
    ),

    Exercise(
        id = "u206_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "景德镇 的 青花 瓷器 享誉 世界",
        targetPinyin = "Jǐngdézhèn de qīnghuā cíqì xiǎngyù shìjiè",
        targetTranslation = "Porselen biru putih Jingdezhen terkenal di seluruh dunia.",
        correctAnswer = "Porselen biru putih Jingdezhen terkenal di seluruh dunia.",
        audioToSpeak = "景德镇的青花瓷器享誉世界",
        options = listOf(
            "Porselen biru putih Jingdezhen terkenal di seluruh dunia.",
            "Kemeja katun murni ini sangat lembut dipakai.",
            "Kalau alergi kacang tanah saat beli camilan harus cek komposisi.",
            "Sebelum meninggalkan kamar tolong matikan sakelar lampu."
        )
    ),

    Exercise(
        id = "u206_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "厨房 门口 的 墙 上 装 了 两 个 开关",
        targetPinyin = "Chúfáng ménkǒu de qiáng shàng zhuāng le liǎng gè kāiguān",
        targetTranslation = "Di dinding pintu dapur terpasang dua buah sakelar.",
        correctAnswer = "Di dinding pintu dapur terpasang dua buah sakelar.",
        illustrationRes = 0,
        audioToSpeak = "厨房门口的墙上装了两个开关",
        options = listOf(
            "Di dinding pintu dapur terpasang dua buah sakelar.",
            "Hakim mengadili kasus ini dengan adil.",
            "Komandan memberi perintah untuk segera berangkat.",
            "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan."
        )
    ),

    Exercise(
        id = "u206_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Porselen biru putih Jingdezhen terkenal di seluruh dunia.",
        targetHanzi = "景德镇 的 青花 瓷器 享誉 世界",
        targetPinyin = "Jǐngdézhèn de qīnghuā cíqì xiǎngyù shìjiè",
        wordChips = listOf("的:de", "世界:shìjiè", "享誉:xiǎngyù", "瓷器:cíqì", "青花:qīnghuā", "景德镇:Jǐngdézhèn"),
        correctAnswer = "景德镇,的,青花,瓷器,享誉,世界",
        illustrationRes = 0,
        audioToSpeak = "景德镇的青花瓷器享誉世界"
    ),

    Exercise(
        id = "u206_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dinding pintu dapur terpasang dua buah sakelar.",
        targetHanzi = "厨房 门口 的 墙 上 装 了 两 个 开关",
        targetPinyin = "Chúfáng ménkǒu de qiáng shàng zhuāng le liǎng gè kāiguān",
        wordChips = listOf("厨房:Chúfáng", "上:shàng", "的:de", "开关:kāiguān", "了:le", "墙:qiáng", "门口:ménkǒu", "装:zhuāng", "两:liǎng", "个:gè"),
        correctAnswer = "厨房,门口,的,墙,上,装,了,两,个,开关",
        audioToSpeak = "厨房门口的墙上装了两个开关"
    )
)
