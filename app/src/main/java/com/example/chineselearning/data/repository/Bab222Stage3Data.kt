package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab222Stage3Part1Exercises = listOf(
    Exercise(
        id = "u222_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "买家电时我优先选择一级节能产品",
        targetPinyin = "Mǎi jiādiàn shí wǒ yōuxiān xuǎnzé yījí jiénéng chǎnpǐn",
        targetTranslation = "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
        dialogueSpeakerText = "今天海边风力很大不适合放风筝",
        dialogueSpeakerPinyin = "Jīntiān hǎibiān fēnglì hěn dà bú shìhé fàng fēngzheng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("优先:yōuxiān", "买:Mǎi", "时:shí", "产品:chǎnpǐn", "家电:jiādiàn", "一级:yījí", "我:wǒ", "节能:jiénéng", "选择:xuǎnzé"),
        correctAnswer = "买,家电,时,我,优先,选择,一级,节能,产品",
        audioToSpeak = "买家电时我优先选择一级节能产品"
    ),
    Exercise(
        id = "u222_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天海边风力很大不适合放风筝",
        targetPinyin = "Jīntiān hǎibiān fēnglì hěn dà bú shìhé fàng fēngzheng",
        targetTranslation = "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
        dialogueSpeakerText = "买家电时我优先选择一级节能产品",
        dialogueSpeakerPinyin = "Mǎi jiādiàn shí wǒ yōuxiān xuǎnzé yījí jiénéng chǎnpǐn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("海边:hǎibiān", "适合:shìhé", "风筝:fēngzheng", "今天:Jīntiān", "风力:fēnglì", "很:hěn", "放:fàng", "大:dà", "不:bú"),
        correctAnswer = "今天,海边,风力,很,大,不,适合,放,风筝",
        audioToSpeak = "今天海边风力很大不适合放风筝"
    ),
    Exercise(
        id = "u222_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "买家电时我优先选择一级节能产品",
        targetPinyin = "Mǎi jiādiàn shí wǒ yōuxiān xuǎnzé yījí jiénéng chǎnpǐn",
        targetTranslation = "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
        sentenceWithBlank = "____ 家电 时 我 优先 选择 一级 节能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("买:Mǎi", "产品:chǎnpǐn", "优先:yōuxiān", "时:shí"),
        correctAnswer = "买,产品",
        audioToSpeak = "买家电时我优先选择一级节能产品"
    ),
    Exercise(
        id = "u222_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天海边风力很大不适合放风筝",
        targetPinyin = "Jīntiān hǎibiān fēnglì hěn dà bú shìhé fàng fēngzheng",
        targetTranslation = "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
        sentenceWithBlank = "____ 海边 风力 很 大 不 适合 放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "风筝:fēngzheng", "海边:hǎibiān", "适合:shìhé"),
        correctAnswer = "今天,风筝",
        audioToSpeak = "今天海边风力很大不适合放风筝"
    ),
    Exercise(
        id = "u222_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节能",
        targetPinyin = "jiénéng",
        targetTranslation = "hemat energi",
        correctAnswer = "hemat energi",
        audioToSpeak = "节能",
        pictureOptions = listOf(
            PictureOption("u222_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u222_s3_p1_opt1_1", "hemat energi", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u222_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u222_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风力",
        targetPinyin = "fēnglì",
        targetTranslation = "tenaga angin",
        correctAnswer = "tenaga angin",
        audioToSpeak = "风力",
        pictureOptions = listOf(
            PictureOption("u222_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u222_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u222_s3_p1_opt2_1", "tenaga angin", "", R.drawable.art_weather_sunny, true),
            PictureOption("u222_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u222_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能量",
        targetPinyin = "néngliàng",
        targetTranslation = "energi / tenaga",
        correctAnswer = "energi / tenaga",
        audioToSpeak = "能量",
        pictureOptions = listOf(
            PictureOption("u222_s3_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u222_s3_p1_q3_pc1_opt2", "energi / tenaga", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u222_s3_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u222_s3_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u222_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s3_p1_m3_1", "节能", "jiénéng", "hemat energi"),
            MatchPairItem("u222_s3_p1_m3_2", "风力", "fēnglì", "tenaga angin"),
            MatchPairItem("u222_s3_p1_m3_3", "能量", "néngliàng", "energi / tenaga")
        )
    ),

    Exercise(
        id = "u222_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hemat energi",
        sentenceWithBlank = "节能 (________)",
        targetHanzi = "节能",
        targetPinyin = "jiénéng",
        correctAnswer = "jieneng",
        keyboardKeys = listOf("j", "i", "e", "n", "g", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "节能"
    ),

    Exercise(
        id = "u222_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga angin",
        sentenceWithBlank = "风力 (________)",
        targetHanzi = "风力",
        targetPinyin = "fēnglì",
        correctAnswer = "fengli",
        keyboardKeys = listOf("f", "e", "n", "g", "l", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "风力"
    ),

    Exercise(
        id = "u222_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 家电 时 我 优先 选择 一级 节能 产品",
        targetPinyin = "Mǎi jiādiàn shí wǒ yōuxiān xuǎnzé yījí jiénéng chǎnpǐn",
        targetTranslation = "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
        correctAnswer = "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
        audioToSpeak = "买家电时我优先选择一级节能产品",
        options = listOf(
            "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
            "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
            "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
            "Makan sarapan bergizi bisa mengisi energi untuk seharian."
        )
    ),

    Exercise(
        id = "u222_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 海边 风力 很 大 不 适合 放 风筝",
        targetPinyin = "Jīntiān hǎibiān fēnglì hěn dà bú shìhé fàng fēngzheng",
        targetTranslation = "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
        correctAnswer = "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
        illustrationRes = 0,
        audioToSpeak = "今天海边风力很大不适合放风筝",
        options = listOf(
            "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
            "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
            "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
            "Saya menaruh satu powerbank cadangan di dalam ransel."
        )
    ),

    Exercise(
        id = "u222_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
        targetHanzi = "买 家电 时 我 优先 选择 一级 节能 产品",
        targetPinyin = "Mǎi jiādiàn shí wǒ yōuxiān xuǎnzé yījí jiénéng chǎnpǐn",
        wordChips = listOf("优先:yōuxiān", "买:Mǎi", "时:shí", "产品:chǎnpǐn", "家电:jiādiàn", "一级:yījí", "我:wǒ", "节能:jiénéng", "选择:xuǎnzé"),
        correctAnswer = "买,家电,时,我,优先,选择,一级,节能,产品",
        illustrationRes = 0,
        audioToSpeak = "买家电时我优先选择一级节能产品"
    ),

    Exercise(
        id = "u222_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
        targetHanzi = "今天 海边 风力 很 大 不 适合 放 风筝",
        targetPinyin = "Jīntiān hǎibiān fēnglì hěn dà bú shìhé fàng fēngzheng",
        wordChips = listOf("海边:hǎibiān", "适合:shìhé", "风筝:fēngzheng", "今天:Jīntiān", "风力:fēnglì", "很:hěn", "放:fàng", "大:dà", "不:bú"),
        correctAnswer = "今天,海边,风力,很,大,不,适合,放,风筝",
        audioToSpeak = "今天海边风力很大不适合放风筝"
    )
)

val bab222Stage3Part2Exercises = listOf(
    Exercise(
        id = "u222_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风力",
        targetPinyin = "fēnglì",
        targetTranslation = "tenaga angin",
        correctAnswer = "tenaga angin",
        audioToSpeak = "风力",
        pictureOptions = listOf(
            PictureOption("u222_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u222_s3_p2_opt1_1", "tenaga angin", "", R.drawable.art_weather_sunny, true),
            PictureOption("u222_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u222_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u222_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能量",
        targetPinyin = "néngliàng",
        targetTranslation = "energi / tenaga",
        correctAnswer = "energi / tenaga",
        audioToSpeak = "能量",
        pictureOptions = listOf(
            PictureOption("u222_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u222_s3_p2_opt2_1", "energi / tenaga", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u222_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u222_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u222_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节能",
        targetPinyin = "jiénéng",
        targetTranslation = "hemat energi",
        correctAnswer = "hemat energi",
        audioToSpeak = "节能",
        pictureOptions = listOf(
            PictureOption("u222_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u222_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u222_s3_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u222_s3_p2_q3_pc1_opt4", "hemat energi", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u222_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s3_p2_m3_1", "节能", "jiénéng", "hemat energi"),
            MatchPairItem("u222_s3_p2_m3_2", "风力", "fēnglì", "tenaga angin"),
            MatchPairItem("u222_s3_p2_m3_3", "能量", "néngliàng", "energi / tenaga")
        )
    ),

    Exercise(
        id = "u222_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga angin",
        sentenceWithBlank = "风力 (________)",
        targetHanzi = "风力",
        targetPinyin = "fēnglì",
        correctAnswer = "fengli",
        keyboardKeys = listOf("f", "e", "n", "g", "l", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "风力"
    ),

    Exercise(
        id = "u222_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "energi / tenaga",
        sentenceWithBlank = "能量 (________)",
        targetHanzi = "能量",
        targetPinyin = "néngliàng",
        correctAnswer = "nengliang",
        keyboardKeys = listOf("n", "e", "g", "l", "i", "a", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "能量"
    ),

    Exercise(
        id = "u222_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 一 顿 营养 早餐 能 为 一 天 补充 能量",
        targetPinyin = "Chī yí dùn yíngyǎng zǎocān néng wèi yì tiān bǔchōng néngliàng",
        targetTranslation = "Makan sarapan bergizi bisa mengisi energi untuk seharian.",
        correctAnswer = "Makan sarapan bergizi bisa mengisi energi untuk seharian.",
        audioToSpeak = "吃一顿营养早餐能为一天补充能量",
        options = listOf(
            "Makan sarapan bergizi bisa mengisi energi untuk seharian.",
            "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
            "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
            "Dia selalu penuh energi positif membuat orang merasa hangat."
        )
    ),

    Exercise(
        id = "u222_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 总是 充满 正 能量 让人 觉得 很 温暖",
        targetPinyin = "Tā zǒngshì chōngmǎn zhèng néngliàng ràngrén juéde hěn wēnnuǎn",
        targetTranslation = "Dia selalu penuh energi positif membuat orang merasa hangat.",
        correctAnswer = "Dia selalu penuh energi positif membuat orang merasa hangat.",
        illustrationRes = 0,
        audioToSpeak = "她总是充满正能量让人觉得很温暖",
        options = listOf(
            "Dia selalu penuh energi positif membuat orang merasa hangat.",
            "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
            "Saya menaruh satu powerbank cadangan di dalam ransel.",
            "Tolong simpan kunci cadangan di tempat yang aman."
        )
    ),

    Exercise(
        id = "u222_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan sarapan bergizi bisa mengisi energi untuk seharian.",
        targetHanzi = "吃 一 顿 营养 早餐 能 为 一 天 补充 能量",
        targetPinyin = "Chī yí dùn yíngyǎng zǎocān néng wèi yì tiān bǔchōng néngliàng",
        wordChips = listOf("一:yì", "营养:yíngyǎng", "为:wèi", "能:néng", "早餐:zǎocān", "吃:Chī", "补充:bǔchōng", "天:tiān", "一:yí", "顿:dùn", "能量:néngliàng"),
        correctAnswer = "吃,一,顿,营养,早餐,能,为,一,天,补充,能量",
        illustrationRes = 0,
        audioToSpeak = "吃一顿营养早餐能为一天补充能量"
    ),

    Exercise(
        id = "u222_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia selalu penuh energi positif membuat orang merasa hangat.",
        targetHanzi = "她 总是 充满 正 能量 让人 觉得 很 温暖",
        targetPinyin = "Tā zǒngshì chōngmǎn zhèng néngliàng ràngrén juéde hěn wēnnuǎn",
        wordChips = listOf("让人:ràngrén", "总是:zǒngshì", "充满:chōngmǎn", "她:Tā", "能量:néngliàng", "觉得:juéde", "很:hěn", "正:zhèng", "温暖:wēnnuǎn"),
        correctAnswer = "她,总是,充满,正,能量,让人,觉得,很,温暖",
        audioToSpeak = "她总是充满正能量让人觉得很温暖"
    )
)
