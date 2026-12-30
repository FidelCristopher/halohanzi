package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab222Stage6Part1Exercises = listOf(
    Exercise(
        id = "u222_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "许多优秀的艺术灵感都源于日常生活",
        targetPinyin = "Xǔduō yōuxiù de yìshù línggǎn dōu yuányú rìcháng shēnghuó",
        targetTranslation = "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari.",
        dialogueSpeakerText = "今年政府加大了对科技创新的支持力度",
        dialogueSpeakerPinyin = "Jīnnián zhèngfǔ jiādà le duì kējì chuàngxīn de zhīchí lìdù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("日常:rìcháng", "源于:yuányú", "的:de", "艺术:yìshù", "优秀:yōuxiù", "生活:shēnghuó", "许多:Xǔduō", "灵感:línggǎn", "都:dōu"),
        correctAnswer = "许多,优秀,的,艺术,灵感,都,源于,日常,生活",
        audioToSpeak = "许多优秀的艺术灵感都源于日常生活"
    ),
    Exercise(
        id = "u222_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年政府加大了对科技创新的支持力度",
        targetPinyin = "Jīnnián zhèngfǔ jiādà le duì kējì chuàngxīn de zhīchí lìdù",
        targetTranslation = "Tahun ini pemerintah memperbesar intensitas dukungan inovasi teknologi.",
        dialogueSpeakerText = "许多优秀的艺术灵感都源于日常生活",
        dialogueSpeakerPinyin = "Xǔduō yōuxiù de yìshù línggǎn dōu yuányú rìcháng shēnghuó",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今年:Jīnnián", "政府:zhèngfǔ", "了:le", "加大:jiādà", "力度:lìdù", "对:duì", "科技:kējì", "支持:zhīchí", "的:de", "创新:chuàngxīn"),
        correctAnswer = "今年,政府,加大,了,对,科技,创新,的,支持,力度",
        audioToSpeak = "今年政府加大了对科技创新的支持力度"
    ),
    Exercise(
        id = "u222_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "许多优秀的艺术灵感都源于日常生活",
        targetPinyin = "Xǔduō yōuxiù de yìshù línggǎn dōu yuányú rìcháng shēnghuó",
        targetTranslation = "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari.",
        sentenceWithBlank = "____ 优秀 的 艺术 灵感 都 源于 日常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("许多:Xǔduō", "生活:shēnghuó", "日常:rìcháng", "源于:yuányú"),
        correctAnswer = "许多,生活",
        audioToSpeak = "许多优秀的艺术灵感都源于日常生活"
    ),
    Exercise(
        id = "u222_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年政府加大了对科技创新的支持力度",
        targetPinyin = "Jīnnián zhèngfǔ jiādà le duì kējì chuàngxīn de zhīchí lìdù",
        targetTranslation = "Tahun ini pemerintah memperbesar intensitas dukungan inovasi teknologi.",
        sentenceWithBlank = "____ 政府 加大 了 对 科技 创新 的 支持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "力度:lìdù", "政府:zhèngfǔ", "了:le"),
        correctAnswer = "今年,力度",
        audioToSpeak = "今年政府加大了对科技创新的支持力度"
    ),
    Exercise(
        id = "u222_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "源于",
        targetPinyin = "yuányú",
        targetTranslation = "berasal dari",
        correctAnswer = "berasal dari",
        audioToSpeak = "源于",
        pictureOptions = listOf(
            PictureOption("u222_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u222_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_cake, false),
            PictureOption("u222_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u222_s6_p1_opt1_1", "berasal dari", "", R.drawable.art_food_rice, true)
        )
    ),

    Exercise(
        id = "u222_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力度",
        targetPinyin = "lìdù",
        targetTranslation = "kekuatan / intensitas",
        correctAnswer = "kekuatan / intensitas",
        audioToSpeak = "力度",
        pictureOptions = listOf(
            PictureOption("u222_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u222_s6_p1_opt2_1", "kekuatan / intensitas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u222_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u222_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u222_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "势力",
        targetPinyin = "shìlì",
        targetTranslation = "kekuatan pengaruh / kubu",
        correctAnswer = "kekuatan pengaruh / kubu",
        audioToSpeak = "势力",
        pictureOptions = listOf(
            PictureOption("u222_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u222_s6_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u222_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u222_s6_p1_q3_pc1_opt2", "kekuatan pengaruh / kubu", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u222_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s6_p1_m3_1", "源于", "yuányú", "berasal dari"),
            MatchPairItem("u222_s6_p1_m3_2", "力度", "lìdù", "kekuatan / intensitas"),
            MatchPairItem("u222_s6_p1_m3_3", "势力", "shìlì", "kekuatan pengaruh / kubu")
        )
    ),

    Exercise(
        id = "u222_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berasal dari",
        sentenceWithBlank = "源于 (________)",
        targetHanzi = "源于",
        targetPinyin = "yuányú",
        correctAnswer = "yuanyu",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "源于"
    ),

    Exercise(
        id = "u222_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekuatan / intensitas",
        sentenceWithBlank = "力度 (________)",
        targetHanzi = "力度",
        targetPinyin = "lìdù",
        correctAnswer = "lidu",
        keyboardKeys = listOf("l", "i", "d", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "力度"
    ),

    Exercise(
        id = "u222_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "许多 优秀 的 艺术 灵感 都 源于 日常 生活",
        targetPinyin = "Xǔduō yōuxiù de yìshù línggǎn dōu yuányú rìcháng shēnghuó",
        targetTranslation = "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari.",
        correctAnswer = "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari.",
        audioToSpeak = "许多优秀的艺术灵感都源于日常生活",
        options = listOf(
            "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari.",
            "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
            "Saya menaruh satu powerbank cadangan di dalam ransel.",
            "Tolong simpan kunci cadangan di tempat yang aman."
        )
    ),

    Exercise(
        id = "u222_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 政府 加大 了 对 科技 创新 的 支持 力度",
        targetPinyin = "Jīnnián zhèngfǔ jiādà le duì kējì chuàngxīn de zhīchí lìdù",
        targetTranslation = "Tahun ini pemerintah memperbesar intensitas dukungan inovasi teknologi.",
        correctAnswer = "Tahun ini pemerintah memperbesar intensitas dukungan inovasi teknologi.",
        illustrationRes = 0,
        audioToSpeak = "今年政府加大了对科技创新的支持力度",
        options = listOf(
            "Tahun ini pemerintah memperbesar intensitas dukungan inovasi teknologi.",
            "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari.",
            "Buku sejarah menjelaskan perkembangan berbagai kekuatan zaman kuno.",
            "Kesuksesan bersumber dari akumulasi sedikit demi sedikit tiap hari."
        )
    ),

    Exercise(
        id = "u222_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari.",
        targetHanzi = "许多 优秀 的 艺术 灵感 都 源于 日常 生活",
        targetPinyin = "Xǔduō yōuxiù de yìshù línggǎn dōu yuányú rìcháng shēnghuó",
        wordChips = listOf("日常:rìcháng", "源于:yuányú", "的:de", "艺术:yìshù", "优秀:yōuxiù", "生活:shēnghuó", "许多:Xǔduō", "灵感:línggǎn", "都:dōu"),
        correctAnswer = "许多,优秀,的,艺术,灵感,都,源于,日常,生活",
        illustrationRes = 0,
        audioToSpeak = "许多优秀的艺术灵感都源于日常生活"
    ),

    Exercise(
        id = "u222_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini pemerintah memperbesar intensitas dukungan inovasi teknologi.",
        targetHanzi = "今年 政府 加大 了 对 科技 创新 的 支持 力度",
        targetPinyin = "Jīnnián zhèngfǔ jiādà le duì kējì chuàngxīn de zhīchí lìdù",
        wordChips = listOf("今年:Jīnnián", "政府:zhèngfǔ", "了:le", "加大:jiādà", "力度:lìdù", "对:duì", "科技:kējì", "支持:zhīchí", "的:de", "创新:chuàngxīn"),
        correctAnswer = "今年,政府,加大,了,对,科技,创新,的,支持,力度",
        audioToSpeak = "今年政府加大了对科技创新的支持力度"
    )
)

val bab222Stage6Part2Exercises = listOf(
    Exercise(
        id = "u222_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力度",
        targetPinyin = "lìdù",
        targetTranslation = "kekuatan / intensitas",
        correctAnswer = "kekuatan / intensitas",
        audioToSpeak = "力度",
        pictureOptions = listOf(
            PictureOption("u222_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u222_s6_p2_opt1_1", "kekuatan / intensitas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u222_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u222_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u222_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "势力",
        targetPinyin = "shìlì",
        targetTranslation = "kekuatan pengaruh / kubu",
        correctAnswer = "kekuatan pengaruh / kubu",
        audioToSpeak = "势力",
        pictureOptions = listOf(
            PictureOption("u222_s6_p2_opt2_1", "kekuatan pengaruh / kubu", "", R.drawable.art_sport_running, true),
            PictureOption("u222_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u222_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u222_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u222_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "源于",
        targetPinyin = "yuányú",
        targetTranslation = "berasal dari",
        correctAnswer = "berasal dari",
        audioToSpeak = "源于",
        pictureOptions = listOf(
            PictureOption("u222_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u222_s6_p2_q3_pc1_opt4", "berasal dari", "", R.drawable.art_food_rice, true),
            PictureOption("u222_s6_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_cake, false),
            PictureOption("u222_s6_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u222_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s6_p2_m3_1", "源于", "yuányú", "berasal dari"),
            MatchPairItem("u222_s6_p2_m3_2", "力度", "lìdù", "kekuatan / intensitas"),
            MatchPairItem("u222_s6_p2_m3_3", "势力", "shìlì", "kekuatan pengaruh / kubu")
        )
    ),

    Exercise(
        id = "u222_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekuatan / intensitas",
        sentenceWithBlank = "力度 (________)",
        targetHanzi = "力度",
        targetPinyin = "lìdù",
        correctAnswer = "lidu",
        keyboardKeys = listOf("l", "i", "d", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "力度"
    ),

    Exercise(
        id = "u222_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekuatan pengaruh / kubu",
        sentenceWithBlank = "势力 (________)",
        targetHanzi = "势力",
        targetPinyin = "shìlì",
        correctAnswer = "shili",
        keyboardKeys = listOf("s", "h", "i", "l", "a", "e", "o", "u", "n", "g", "t", "m"),
        audioToSpeak = "势力"
    ),

    Exercise(
        id = "u222_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "历史 书 里 介绍 了 古代 各 方 势力 的 演变",
        targetPinyin = "Lìshǐ shū lǐ jièshào le gǔdài gè fāng shìlì de yǎnbiàn",
        targetTranslation = "Buku sejarah menjelaskan perkembangan berbagai kekuatan zaman kuno.",
        correctAnswer = "Buku sejarah menjelaskan perkembangan berbagai kekuatan zaman kuno.",
        audioToSpeak = "历史书里介绍了古代各方势力的演变",
        options = listOf(
            "Buku sejarah menjelaskan perkembangan berbagai kekuatan zaman kuno.",
            "Saya menaruh satu powerbank cadangan di dalam ransel.",
            "Tolong simpan kunci cadangan di tempat yang aman.",
            "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran."
        )
    ),

    Exercise(
        id = "u222_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "成功 源于 每天 一点一滴 的 积累",
        targetPinyin = "Chénggōng yuányú měitiān yìdiǎnyìdī de jīlěi",
        targetTranslation = "Kesuksesan bersumber dari akumulasi sedikit demi sedikit tiap hari.",
        correctAnswer = "Kesuksesan bersumber dari akumulasi sedikit demi sedikit tiap hari.",
        illustrationRes = 0,
        audioToSpeak = "成功源于每天一点一滴的积累",
        options = listOf(
            "Kesuksesan bersumber dari akumulasi sedikit demi sedikit tiap hari.",
            "Tahun ini pemerintah memperbesar intensitas dukungan inovasi teknologi.",
            "Buku sejarah menjelaskan perkembangan berbagai kekuatan zaman kuno.",
            "Ke museum naik MRT sangat praktis tidak perlu transit."
        )
    ),

    Exercise(
        id = "u222_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku sejarah menjelaskan perkembangan berbagai kekuatan zaman kuno.",
        targetHanzi = "历史 书 里 介绍 了 古代 各 方 势力 的 演变",
        targetPinyin = "Lìshǐ shū lǐ jièshào le gǔdài gè fāng shìlì de yǎnbiàn",
        wordChips = listOf("介绍:jièshào", "各:gè", "的:de", "里:lǐ", "势力:shìlì", "书:shū", "演变:yǎnbiàn", "方:fāng", "了:le", "历史:Lìshǐ", "古代:gǔdài"),
        correctAnswer = "历史,书,里,介绍,了,古代,各,方,势力,的,演变",
        illustrationRes = 0,
        audioToSpeak = "历史书里介绍了古代各方势力的演变"
    ),

    Exercise(
        id = "u222_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesuksesan bersumber dari akumulasi sedikit demi sedikit tiap hari.",
        targetHanzi = "成功 源于 每天 一点一滴 的 积累",
        targetPinyin = "Chénggōng yuányú měitiān yìdiǎnyìdī de jīlěi",
        wordChips = listOf("每天:měitiān", "积累:jīlěi", "一点一滴:yìdiǎnyìdī", "源于:yuányú", "的:de", "成功:Chénggōng"),
        correctAnswer = "成功,源于,每天,一点一滴,的,积累",
        audioToSpeak = "成功源于每天一点一滴的积累"
    )
)
