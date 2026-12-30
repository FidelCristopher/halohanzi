package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab225Stage2Part1Exercises = listOf(
    Exercise(
        id = "u225_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "傍晚海边的日落景色真是太迷人了",
        targetPinyin = "Bàngwǎn hǎibiān de rìluò jǐngsè zhēnshì tài mírén le",
        targetTranslation = "Pemandangan matahari terbenam di pantai sore hari sungguh mempesona.",
        dialogueSpeakerText = "我们坐双层观光巴士游览了市中心",
        dialogueSpeakerPinyin = "Wǒmen zuò shuāngcéng guānguāng bāshì yóulǎn le shìzhōngxīn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("日落:rìluò", "景色:jǐngsè", "海边:hǎibiān", "的:de", "了:le", "太:tài", "傍晚:Bàngwǎn", "迷人:mírén", "真是:zhēnshì"),
        correctAnswer = "傍晚,海边,的,日落,景色,真是,太,迷人,了",
        audioToSpeak = "傍晚海边的日落景色真是太迷人了"
    ),
    Exercise(
        id = "u225_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们坐双层观光巴士游览了市中心",
        targetPinyin = "Wǒmen zuò shuāngcéng guānguāng bāshì yóulǎn le shìzhōngxīn",
        targetTranslation = "Kami naik bus wisata tingkat berkeliling pusat kota.",
        dialogueSpeakerText = "傍晚海边的日落景色真是太迷人了",
        dialogueSpeakerPinyin = "Bàngwǎn hǎibiān de rìluò jǐngsè zhēnshì tài mírén le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "巴士:bāshì", "双层:shuāngcéng", "坐:zuò", "观光:guānguāng", "游览:yóulǎn", "了:le", "市中心:shìzhōngxīn"),
        correctAnswer = "我们,坐,双层,观光,巴士,游览,了,市中心",
        audioToSpeak = "我们坐双层观光巴士游览了市中心"
    ),
    Exercise(
        id = "u225_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "傍晚海边的日落景色真是太迷人了",
        targetPinyin = "Bàngwǎn hǎibiān de rìluò jǐngsè zhēnshì tài mírén le",
        targetTranslation = "Pemandangan matahari terbenam di pantai sore hari sungguh mempesona.",
        sentenceWithBlank = "____ 海边 的 日落 景色 真是 太 迷人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("傍晚:Bàngwǎn", "了:le", "日落:rìluò", "景色:jǐngsè"),
        correctAnswer = "傍晚,了",
        audioToSpeak = "傍晚海边的日落景色真是太迷人了"
    ),
    Exercise(
        id = "u225_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们坐双层观光巴士游览了市中心",
        targetPinyin = "Wǒmen zuò shuāngcéng guānguāng bāshì yóulǎn le shìzhōngxīn",
        targetTranslation = "Kami naik bus wisata tingkat berkeliling pusat kota.",
        sentenceWithBlank = "____ 坐 双层 观光 巴士 游览 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "市中心:shìzhōngxīn", "巴士:bāshì", "双层:shuāngcéng"),
        correctAnswer = "我们,市中心",
        audioToSpeak = "我们坐双层观光巴士游览了市中心"
    ),
    Exercise(
        id = "u225_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迷人",
        targetPinyin = "mírén",
        targetTranslation = "mempesona / menawan",
        correctAnswer = "mempesona / menawan",
        audioToSpeak = "迷人",
        pictureOptions = listOf(
            PictureOption("u225_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u225_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u225_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u225_s2_p1_opt1_1", "mempesona / menawan", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u225_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观光",
        targetPinyin = "guānguāng",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "观光",
        pictureOptions = listOf(
            PictureOption("u225_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u225_s2_p1_opt2_1", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u225_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u225_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u225_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名胜",
        targetPinyin = "míngshèng",
        targetTranslation = "tempat wisata terkenal",
        correctAnswer = "tempat wisata terkenal",
        audioToSpeak = "名胜",
        pictureOptions = listOf(
            PictureOption("u225_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u225_s2_p1_q3_pc1_opt4", "tempat wisata terkenal", "", R.drawable.art_tour_travel, true),
            PictureOption("u225_s2_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u225_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u225_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s2_p1_m3_1", "迷人", "mírén", "mempesona / menawan"),
            MatchPairItem("u225_s2_p1_m3_2", "观光", "guānguāng", "berwisata"),
            MatchPairItem("u225_s2_p1_m3_3", "名胜", "míngshèng", "tempat wisata terkenal")
        )
    ),

    Exercise(
        id = "u225_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempesona / menawan",
        sentenceWithBlank = "迷人 (________)",
        targetHanzi = "迷人",
        targetPinyin = "mírén",
        correctAnswer = "miren",
        keyboardKeys = listOf("m", "i", "r", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "迷人"
    ),

    Exercise(
        id = "u225_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwisata",
        sentenceWithBlank = "观光 (________)",
        targetHanzi = "观光",
        targetPinyin = "guānguāng",
        correctAnswer = "guanguang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "观光"
    ),

    Exercise(
        id = "u225_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 海边 的 日落 景色 真是 太 迷人 了",
        targetPinyin = "Bàngwǎn hǎibiān de rìluò jǐngsè zhēnshì tài mírén le",
        targetTranslation = "Pemandangan matahari terbenam di pantai sore hari sungguh mempesona.",
        correctAnswer = "Pemandangan matahari terbenam di pantai sore hari sungguh mempesona.",
        audioToSpeak = "傍晚海边的日落景色真是太迷人了",
        options = listOf(
            "Pemandangan matahari terbenam di pantai sore hari sungguh mempesona.",
            "Beijing memiliki banyak tempat wisata bersejarah.",
            "Musim semi di halaman tercium aroma osmanthus yang memikat.",
            "Taman klasik Suzhou dirancang sangat halus dan elegan."
        )
    ),

    Exercise(
        id = "u225_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 坐 双层 观光 巴士 游览 了 市中心",
        targetPinyin = "Wǒmen zuò shuāngcéng guānguāng bāshì yóulǎn le shìzhōngxīn",
        targetTranslation = "Kami naik bus wisata tingkat berkeliling pusat kota.",
        correctAnswer = "Kami naik bus wisata tingkat berkeliling pusat kota.",
        illustrationRes = 0,
        audioToSpeak = "我们坐双层观光巴士游览了市中心",
        options = listOf(
            "Kami naik bus wisata tingkat berkeliling pusat kota.",
            "Desa kecil di kaki gunung tepi air ini sangat tenang.",
            "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.",
            "Akhir pekan saya suka pulang ke desa menghirup udara segar."
        )
    ),

    Exercise(
        id = "u225_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan matahari terbenam di pantai sore hari sungguh mempesona.",
        targetHanzi = "傍晚 海边 的 日落 景色 真是 太 迷人 了",
        targetPinyin = "Bàngwǎn hǎibiān de rìluò jǐngsè zhēnshì tài mírén le",
        wordChips = listOf("日落:rìluò", "景色:jǐngsè", "海边:hǎibiān", "的:de", "了:le", "太:tài", "傍晚:Bàngwǎn", "迷人:mírén", "真是:zhēnshì"),
        correctAnswer = "傍晚,海边,的,日落,景色,真是,太,迷人,了",
        illustrationRes = 0,
        audioToSpeak = "傍晚海边的日落景色真是太迷人了"
    ),

    Exercise(
        id = "u225_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami naik bus wisata tingkat berkeliling pusat kota.",
        targetHanzi = "我们 坐 双层 观光 巴士 游览 了 市中心",
        targetPinyin = "Wǒmen zuò shuāngcéng guānguāng bāshì yóulǎn le shìzhōngxīn",
        wordChips = listOf("我们:Wǒmen", "巴士:bāshì", "双层:shuāngcéng", "坐:zuò", "观光:guānguāng", "游览:yóulǎn", "了:le", "市中心:shìzhōngxīn"),
        correctAnswer = "我们,坐,双层,观光,巴士,游览,了,市中心",
        audioToSpeak = "我们坐双层观光巴士游览了市中心"
    )
)

val bab225Stage2Part2Exercises = listOf(
    Exercise(
        id = "u225_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观光",
        targetPinyin = "guānguāng",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "观光",
        pictureOptions = listOf(
            PictureOption("u225_s2_p2_opt1_1", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u225_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u225_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u225_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u225_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名胜",
        targetPinyin = "míngshèng",
        targetTranslation = "tempat wisata terkenal",
        correctAnswer = "tempat wisata terkenal",
        audioToSpeak = "名胜",
        pictureOptions = listOf(
            PictureOption("u225_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u225_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u225_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u225_s2_p2_opt2_1", "tempat wisata terkenal", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u225_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迷人",
        targetPinyin = "mírén",
        targetTranslation = "mempesona / menawan",
        correctAnswer = "mempesona / menawan",
        audioToSpeak = "迷人",
        pictureOptions = listOf(
            PictureOption("u225_s2_p2_q3_pc1_opt4", "mempesona / menawan", "", R.drawable.art_weather_snow, true),
            PictureOption("u225_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u225_s2_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u225_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u225_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s2_p2_m3_1", "迷人", "mírén", "mempesona / menawan"),
            MatchPairItem("u225_s2_p2_m3_2", "观光", "guānguāng", "berwisata"),
            MatchPairItem("u225_s2_p2_m3_3", "名胜", "míngshèng", "tempat wisata terkenal")
        )
    ),

    Exercise(
        id = "u225_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwisata",
        sentenceWithBlank = "观光 (________)",
        targetHanzi = "观光",
        targetPinyin = "guānguāng",
        correctAnswer = "guanguang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "观光"
    ),

    Exercise(
        id = "u225_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat wisata terkenal",
        sentenceWithBlank = "名胜 (________)",
        targetHanzi = "名胜",
        targetPinyin = "míngshèng",
        correctAnswer = "mingsheng",
        keyboardKeys = listOf("m", "i", "n", "g", "s", "h", "e", "a", "o", "u", "t", "l"),
        audioToSpeak = "名胜"
    ),

    Exercise(
        id = "u225_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北京 有 许多 历史 悠久 的 名胜 古迹",
        targetPinyin = "Běijīng yǒu xǔduō lìshǐ yōujiǔ de míngshèng gǔjì",
        targetTranslation = "Beijing memiliki banyak tempat wisata bersejarah.",
        correctAnswer = "Beijing memiliki banyak tempat wisata bersejarah.",
        audioToSpeak = "北京有许多历史悠久的名胜古迹",
        options = listOf(
            "Beijing memiliki banyak tempat wisata bersejarah.",
            "Musim semi di halaman tercium aroma osmanthus yang memikat.",
            "Taman klasik Suzhou dirancang sangat halus dan elegan.",
            "Desa kecil di kaki gunung tepi air ini sangat tenang."
        )
    ),

    Exercise(
        id = "u225_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 院子 里 飘着 迷人 的 桂花 香气",
        targetPinyin = "Chūntiān yuànzi lǐ piāozhe mírén de guìhuā xiāngqì",
        targetTranslation = "Musim semi di halaman tercium aroma osmanthus yang memikat.",
        correctAnswer = "Musim semi di halaman tercium aroma osmanthus yang memikat.",
        illustrationRes = 0,
        audioToSpeak = "春天院子里飘着迷人的桂花香气",
        options = listOf(
            "Musim semi di halaman tercium aroma osmanthus yang memikat.",
            "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.",
            "Akhir pekan saya suka pulang ke desa menghirup udara segar.",
            "Cahaya bulan yang lembut menyinari permukaan danau yang tenang."
        )
    ),

    Exercise(
        id = "u225_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beijing memiliki banyak tempat wisata bersejarah.",
        targetHanzi = "北京 有 许多 历史 悠久 的 名胜 古迹",
        targetPinyin = "Běijīng yǒu xǔduō lìshǐ yōujiǔ de míngshèng gǔjì",
        wordChips = listOf("有:yǒu", "古迹:gǔjì", "名胜:míngshèng", "许多:xǔduō", "悠久:yōujiǔ", "的:de", "北京:Běijīng", "历史:lìshǐ"),
        correctAnswer = "北京,有,许多,历史,悠久,的,名胜,古迹",
        illustrationRes = 0,
        audioToSpeak = "北京有许多历史悠久的名胜古迹"
    ),

    Exercise(
        id = "u225_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi di halaman tercium aroma osmanthus yang memikat.",
        targetHanzi = "春天 院子 里 飘着 迷人 的 桂花 香气",
        targetPinyin = "Chūntiān yuànzi lǐ piāozhe mírén de guìhuā xiāngqì",
        wordChips = listOf("院子:yuànzi", "春天:Chūntiān", "迷人:mírén", "桂花:guìhuā", "香气:xiāngqì", "飘着:piāozhe", "里:lǐ", "的:de"),
        correctAnswer = "春天,院子,里,飘着,迷人,的,桂花,香气",
        audioToSpeak = "春天院子里飘着迷人的桂花香气"
    )
)
