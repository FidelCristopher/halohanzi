package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab222Stage1Part1Exercises = listOf(
    Exercise(
        id = "u222_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "开发清洁能源是全球共同的趋势",
        targetPinyin = "Kāifā qīngjié néngyuán shì quánqiú gòngtóng de qūshì",
        targetTranslation = "Mengembangkan energi bersih adalah tren bersama dunia.",
        dialogueSpeakerText = "现在路上的新能源汽车越来越多了",
        dialogueSpeakerPinyin = "Xiànzài lù shàng de xīnnéngyuán qìchē yuèláiyuè duō le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("全球:quánqiú", "开发:Kāifā", "共同:gòngtóng", "能源:néngyuán", "是:shì", "的:de", "趋势:qūshì", "清洁:qīngjié"),
        correctAnswer = "开发,清洁,能源,是,全球,共同,的,趋势",
        audioToSpeak = "开发清洁能源是全球共同的趋势"
    ),
    Exercise(
        id = "u222_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在路上的新能源汽车越来越多了",
        targetPinyin = "Xiànzài lù shàng de xīnnéngyuán qìchē yuèláiyuè duō le",
        targetTranslation = "Sekarang mobil energi baru di jalan semakin banyak.",
        dialogueSpeakerText = "开发清洁能源是全球共同的趋势",
        dialogueSpeakerPinyin = "Kāifā qīngjié néngyuán shì quánqiú gòngtóng de qūshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("路:lù", "的:de", "多:duō", "汽车:qìchē", "上:shàng", "了:le", "现在:Xiànzài", "新能源:xīnnéngyuán", "越来越:yuèláiyuè"),
        correctAnswer = "现在,路,上,的,新能源,汽车,越来越,多,了",
        audioToSpeak = "现在路上的新能源汽车越来越多了"
    ),
    Exercise(
        id = "u222_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "开发清洁能源是全球共同的趋势",
        targetPinyin = "Kāifā qīngjié néngyuán shì quánqiú gòngtóng de qūshì",
        targetTranslation = "Mengembangkan energi bersih adalah tren bersama dunia.",
        sentenceWithBlank = "____ 清洁 能源 是 全球 共同 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("开发:Kāifā", "趋势:qūshì", "全球:quánqiú", "共同:gòngtóng"),
        correctAnswer = "开发,趋势",
        audioToSpeak = "开发清洁能源是全球共同的趋势"
    ),
    Exercise(
        id = "u222_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在路上的新能源汽车越来越多了",
        targetPinyin = "Xiànzài lù shàng de xīnnéngyuán qìchē yuèláiyuè duō le",
        targetTranslation = "Sekarang mobil energi baru di jalan semakin banyak.",
        sentenceWithBlank = "____ 路 上 的 新能源 汽车 越来越 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "了:le", "路:lù", "的:de"),
        correctAnswer = "现在,了",
        audioToSpeak = "现在路上的新能源汽车越来越多了"
    ),
    Exercise(
        id = "u222_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能源",
        targetPinyin = "néngyuán",
        targetTranslation = "sumber energi",
        correctAnswer = "sumber energi",
        audioToSpeak = "能源",
        pictureOptions = listOf(
            PictureOption("u222_s1_p1_opt1_1", "sumber energi", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u222_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u222_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u222_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新能源",
        targetPinyin = "xīnnéngyuán",
        targetTranslation = "energi baru / terbarukan",
        correctAnswer = "energi baru / terbarukan",
        audioToSpeak = "新能源",
        pictureOptions = listOf(
            PictureOption("u222_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u222_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u222_s1_p1_opt2_1", "energi baru / terbarukan", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u222_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太阳能",
        targetPinyin = "tàiyángnéng",
        targetTranslation = "tenaga surya",
        correctAnswer = "tenaga surya",
        audioToSpeak = "太阳能",
        pictureOptions = listOf(
            PictureOption("u222_s1_p1_q3_pc1_opt4", "tenaga surya", "", R.drawable.art_sun_morning, true),
            PictureOption("u222_s1_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u222_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u222_s1_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u222_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s1_p1_m3_1", "能源", "néngyuán", "sumber energi"),
            MatchPairItem("u222_s1_p1_m3_2", "新能源", "xīnnéngyuán", "energi baru / terbarukan"),
            MatchPairItem("u222_s1_p1_m3_3", "太阳能", "tàiyángnéng", "tenaga surya")
        )
    ),

    Exercise(
        id = "u222_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber energi",
        sentenceWithBlank = "能源 (________)",
        targetHanzi = "能源",
        targetPinyin = "néngyuán",
        correctAnswer = "nengyuan",
        keyboardKeys = listOf("n", "e", "g", "y", "u", "a", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "能源"
    ),

    Exercise(
        id = "u222_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "energi baru / terbarukan",
        sentenceWithBlank = "新能源 (________)",
        targetHanzi = "新能源",
        targetPinyin = "xīnnéngyuán",
        correctAnswer = "xinnengyuan",
        keyboardKeys = listOf("x", "i", "n", "e", "g", "y", "u", "a", "o", "h", "s", "t"),
        audioToSpeak = "新能源"
    ),

    Exercise(
        id = "u222_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开发 清洁 能源 是 全球 共同 的 趋势",
        targetPinyin = "Kāifā qīngjié néngyuán shì quánqiú gòngtóng de qūshì",
        targetTranslation = "Mengembangkan energi bersih adalah tren bersama dunia.",
        correctAnswer = "Mengembangkan energi bersih adalah tren bersama dunia.",
        audioToSpeak = "开发清洁能源是全球共同的趋势",
        options = listOf(
            "Mengembangkan energi bersih adalah tren bersama dunia.",
            "Puncak pemakaian listrik musim panas harus jamin pasokan listrik kota.",
            "Saat komputer hang bisa tekan lama tombol power untuk restart.",
            "Kincir angin besar di lereng bukit sedang membangkitkan listrik."
        )
    ),

    Exercise(
        id = "u222_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 路 上 的 新能源 汽车 越来越 多 了",
        targetPinyin = "Xiànzài lù shàng de xīnnéngyuán qìchē yuèláiyuè duō le",
        targetTranslation = "Sekarang mobil energi baru di jalan semakin banyak.",
        correctAnswer = "Sekarang mobil energi baru di jalan semakin banyak.",
        illustrationRes = 0,
        audioToSpeak = "现在路上的新能源汽车越来越多了",
        options = listOf(
            "Sekarang mobil energi baru di jalan semakin banyak.",
            "Kincir angin besar di lereng bukit sedang membangkitkan listrik.",
            "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
            "Saat beli elektronik saya utamakan produk hemat energi kelas satu."
        )
    ),

    Exercise(
        id = "u222_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengembangkan energi bersih adalah tren bersama dunia.",
        targetHanzi = "开发 清洁 能源 是 全球 共同 的 趋势",
        targetPinyin = "Kāifā qīngjié néngyuán shì quánqiú gòngtóng de qūshì",
        wordChips = listOf("全球:quánqiú", "开发:Kāifā", "共同:gòngtóng", "能源:néngyuán", "是:shì", "的:de", "趋势:qūshì", "清洁:qīngjié"),
        correctAnswer = "开发,清洁,能源,是,全球,共同,的,趋势",
        illustrationRes = 0,
        audioToSpeak = "开发清洁能源是全球共同的趋势"
    ),

    Exercise(
        id = "u222_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang mobil energi baru di jalan semakin banyak.",
        targetHanzi = "现在 路 上 的 新能源 汽车 越来越 多 了",
        targetPinyin = "Xiànzài lù shàng de xīnnéngyuán qìchē yuèláiyuè duō le",
        wordChips = listOf("路:lù", "的:de", "多:duō", "汽车:qìchē", "上:shàng", "了:le", "现在:Xiànzài", "新能源:xīnnéngyuán", "越来越:yuèláiyuè"),
        correctAnswer = "现在,路,上,的,新能源,汽车,越来越,多,了",
        audioToSpeak = "现在路上的新能源汽车越来越多了"
    )
)

val bab222Stage1Part2Exercises = listOf(
    Exercise(
        id = "u222_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新能源",
        targetPinyin = "xīnnéngyuán",
        targetTranslation = "energi baru / terbarukan",
        correctAnswer = "energi baru / terbarukan",
        audioToSpeak = "新能源",
        pictureOptions = listOf(
            PictureOption("u222_s1_p2_opt1_1", "energi baru / terbarukan", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u222_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u222_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u222_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太阳能",
        targetPinyin = "tàiyángnéng",
        targetTranslation = "tenaga surya",
        correctAnswer = "tenaga surya",
        audioToSpeak = "太阳能",
        pictureOptions = listOf(
            PictureOption("u222_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u222_s1_p2_opt2_1", "tenaga surya", "", R.drawable.art_sun_morning, true),
            PictureOption("u222_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u222_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u222_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能源",
        targetPinyin = "néngyuán",
        targetTranslation = "sumber energi",
        correctAnswer = "sumber energi",
        audioToSpeak = "能源",
        pictureOptions = listOf(
            PictureOption("u222_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u222_s1_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u222_s1_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u222_s1_p2_q3_pc1_opt2", "sumber energi", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u222_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s1_p2_m3_1", "能源", "néngyuán", "sumber energi"),
            MatchPairItem("u222_s1_p2_m3_2", "新能源", "xīnnéngyuán", "energi baru / terbarukan"),
            MatchPairItem("u222_s1_p2_m3_3", "太阳能", "tàiyángnéng", "tenaga surya")
        )
    ),

    Exercise(
        id = "u222_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "energi baru / terbarukan",
        sentenceWithBlank = "新能源 (________)",
        targetHanzi = "新能源",
        targetPinyin = "xīnnéngyuán",
        correctAnswer = "xinnengyuan",
        keyboardKeys = listOf("x", "i", "n", "e", "g", "y", "u", "a", "o", "h", "s", "t"),
        audioToSpeak = "新能源"
    ),

    Exercise(
        id = "u222_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga surya",
        sentenceWithBlank = "太阳能 (________)",
        targetHanzi = "太阳能",
        targetPinyin = "tàiyángnéng",
        correctAnswer = "taiyangneng",
        keyboardKeys = listOf("t", "a", "i", "y", "n", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "太阳能"
    ),

    Exercise(
        id = "u222_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "屋顶 安装 了 太阳能 发电板 非常 省电",
        targetPinyin = "Wūdǐng ānzhuāng le tàiyángnéng fādiànbǎn fēicháng shěngdiàn",
        targetTranslation = "Atap rumah dipasang panel surya sehingga sangat hemat listrik.",
        correctAnswer = "Atap rumah dipasang panel surya sehingga sangat hemat listrik.",
        audioToSpeak = "屋顶安装了太阳能发电板非常省电",
        options = listOf(
            "Atap rumah dipasang panel surya sehingga sangat hemat listrik.",
            "Saat komputer hang bisa tekan lama tombol power untuk restart.",
            "Kincir angin besar di lereng bukit sedang membangkitkan listrik.",
            "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu."
        )
    ),

    Exercise(
        id = "u222_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 公园 的 路灯 全部 使用 太阳能 供电",
        targetPinyin = "Zhè zuò gōngyuán de lùdēng quánbù shǐyòng tàiyángnéng gōngdiàn",
        targetTranslation = "Lampu jalan taman ini seluruhnya memakai tenaga surya.",
        correctAnswer = "Lampu jalan taman ini seluruhnya memakai tenaga surya.",
        illustrationRes = 0,
        audioToSpeak = "这座公园的路灯全部使用太阳能供电",
        options = listOf(
            "Lampu jalan taman ini seluruhnya memakai tenaga surya.",
            "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
            "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
            "Hari ini angin di pantai sangat kencang tidak cocok main layangan."
        )
    ),

    Exercise(
        id = "u222_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Atap rumah dipasang panel surya sehingga sangat hemat listrik.",
        targetHanzi = "屋顶 安装 了 太阳能 发电板 非常 省电",
        targetPinyin = "Wūdǐng ānzhuāng le tàiyángnéng fādiànbǎn fēicháng shěngdiàn",
        wordChips = listOf("太阳能:tàiyángnéng", "非常:fēicháng", "发电板:fādiànbǎn", "屋顶:Wūdǐng", "安装:ānzhuāng", "省电:shěngdiàn", "了:le"),
        correctAnswer = "屋顶,安装,了,太阳能,发电板,非常,省电",
        illustrationRes = 0,
        audioToSpeak = "屋顶安装了太阳能发电板非常省电"
    ),

    Exercise(
        id = "u222_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lampu jalan taman ini seluruhnya memakai tenaga surya.",
        targetHanzi = "这 座 公园 的 路灯 全部 使用 太阳能 供电",
        targetPinyin = "Zhè zuò gōngyuán de lùdēng quánbù shǐyòng tàiyángnéng gōngdiàn",
        wordChips = listOf("全部:quánbù", "太阳能:tàiyángnéng", "的:de", "使用:shǐyòng", "座:zuò", "这:Zhè", "路灯:lùdēng", "公园:gōngyuán", "供电:gōngdiàn"),
        correctAnswer = "这,座,公园,的,路灯,全部,使用,太阳能,供电",
        audioToSpeak = "这座公园的路灯全部使用太阳能供电"
    )
)
