package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab227Stage3Part1Exercises = listOf(
    Exercise(
        id = "u227_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家品牌刚上市的新款耳机音质很棒",
        targetPinyin = "Zhèjiā pǐnpái gāng shàngshì de xīnkuǎn ěrjī yīnzhì hěn bàng",
        targetTranslation = "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
        dialogueSpeakerText = "你的广告创意非常新颖让人眼前一亮",
        dialogueSpeakerPinyin = "Nǐ de guǎnggào chuàngyì fēicháng xīnyǐng ràngrén yǎnqiányíliàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("棒:bàng", "的:de", "上市:shàngshì", "刚:gāng", "音质:yīnzhì", "新款:xīnkuǎn", "品牌:pǐnpái", "很:hěn", "耳机:ěrjī", "这家:Zhèjiā"),
        correctAnswer = "这家,品牌,刚,上市,的,新款,耳机,音质,很,棒",
        audioToSpeak = "这家品牌刚上市的新款耳机音质很棒"
    ),
    Exercise(
        id = "u227_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的广告创意非常新颖让人眼前一亮",
        targetPinyin = "Nǐ de guǎnggào chuàngyì fēicháng xīnyǐng ràngrén yǎnqiányíliàng",
        targetTranslation = "Ide iklanmu sangat segar dan langsung menarik perhatian.",
        dialogueSpeakerText = "这家品牌刚上市的新款耳机音质很棒",
        dialogueSpeakerPinyin = "Zhèjiā pǐnpái gāng shàngshì de xīnkuǎn ěrjī yīnzhì hěn bàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("创意:chuàngyì", "你:Nǐ", "的:de", "让人:ràngrén", "广告:guǎnggào", "非常:fēicháng", "眼前一亮:yǎnqiányíliàng", "新颖:xīnyǐng"),
        correctAnswer = "你,的,广告,创意,非常,新颖,让人,眼前一亮",
        audioToSpeak = "你的广告创意非常新颖让人眼前一亮"
    ),
    Exercise(
        id = "u227_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家品牌刚上市的新款耳机音质很棒",
        targetPinyin = "Zhèjiā pǐnpái gāng shàngshì de xīnkuǎn ěrjī yīnzhì hěn bàng",
        targetTranslation = "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
        sentenceWithBlank = "____ 品牌 刚 上市 的 新款 耳机 音质 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "棒:bàng", "的:de", "上市:shàngshì"),
        correctAnswer = "这家,棒",
        audioToSpeak = "这家品牌刚上市的新款耳机音质很棒"
    ),
    Exercise(
        id = "u227_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的广告创意非常新颖让人眼前一亮",
        targetPinyin = "Nǐ de guǎnggào chuàngyì fēicháng xīnyǐng ràngrén yǎnqiányíliàng",
        targetTranslation = "Ide iklanmu sangat segar dan langsung menarik perhatian.",
        sentenceWithBlank = "____ 的 广告 创意 非常 新颖 让人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "眼前一亮:yǎnqiányíliàng", "创意:chuàngyì", "的:de"),
        correctAnswer = "你,眼前一亮",
        audioToSpeak = "你的广告创意非常新颖让人眼前一亮"
    ),
    Exercise(
        id = "u227_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新款",
        targetPinyin = "xīnkuǎn",
        targetTranslation = "model terbaru",
        correctAnswer = "model terbaru",
        audioToSpeak = "新款",
        pictureOptions = listOf(
            PictureOption("u227_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u227_s3_p1_opt1_1", "model terbaru", "", R.drawable.art_hobby_painting, true),
            PictureOption("u227_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u227_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u227_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新颖",
        targetPinyin = "xīnyǐng",
        targetTranslation = "segar / orisinal / inovatif",
        correctAnswer = "segar / orisinal / inovatif",
        audioToSpeak = "新颖",
        pictureOptions = listOf(
            PictureOption("u227_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u227_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u227_s3_p1_opt2_1", "segar / orisinal / inovatif", "", R.drawable.art_pos_in, true),
            PictureOption("u227_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u227_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "崭新",
        targetPinyin = "zhǎnxīn",
        targetTranslation = "baru gres / serba baru",
        correctAnswer = "baru gres / serba baru",
        audioToSpeak = "崭新",
        pictureOptions = listOf(
            PictureOption("u227_s3_p1_q3_pc1_opt2", "baru gres / serba baru", "", R.drawable.art_weather_snow, true),
            PictureOption("u227_s3_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u227_s3_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u227_s3_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u227_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s3_p1_m3_1", "新款", "xīnkuǎn", "model terbaru"),
            MatchPairItem("u227_s3_p1_m3_2", "新颖", "xīnyǐng", "segar / orisinal / inovatif"),
            MatchPairItem("u227_s3_p1_m3_3", "崭新", "zhǎnxīn", "baru gres / serba baru")
        )
    ),

    Exercise(
        id = "u227_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "model terbaru",
        sentenceWithBlank = "新款 (________)",
        targetHanzi = "新款",
        targetPinyin = "xīnkuǎn",
        correctAnswer = "xinkuan",
        keyboardKeys = listOf("x", "i", "n", "k", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "新款"
    ),

    Exercise(
        id = "u227_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segar / orisinal / inovatif",
        sentenceWithBlank = "新颖 (________)",
        targetHanzi = "新颖",
        targetPinyin = "xīnyǐng",
        correctAnswer = "xinying",
        keyboardKeys = listOf("x", "i", "n", "y", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "新颖"
    ),

    Exercise(
        id = "u227_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 品牌 刚 上市 的 新款 耳机 音质 很 棒",
        targetPinyin = "Zhèjiā pǐnpái gāng shàngshì de xīnkuǎn ěrjī yīnzhì hěn bàng",
        targetTranslation = "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
        correctAnswer = "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
        audioToSpeak = "这家品牌刚上市的新款耳机音质很棒",
        options = listOf(
            "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
            "Dia fokus bermain piano tenggelam dalam musik.",
            "Ide iklanmu sangat segar dan langsung menarik perhatian.",
            "Semester baru dimulai, semua menyambut titik awal yang baru."
        )
    ),

    Exercise(
        id = "u227_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 的 广告 创意 非常 新颖 让人 眼前一亮",
        targetPinyin = "Nǐ de guǎnggào chuàngyì fēicháng xīnyǐng ràngrén yǎnqiányíliàng",
        targetTranslation = "Ide iklanmu sangat segar dan langsung menarik perhatian.",
        correctAnswer = "Ide iklanmu sangat segar dan langsung menarik perhatian.",
        illustrationRes = 0,
        audioToSpeak = "你的广告创意非常新颖让人眼前一亮",
        options = listOf(
            "Ide iklanmu sangat segar dan langsung menarik perhatian.",
            "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
            "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
            "Akhir pekan saya dan teman menonton film fiksi ilmiah besar."
        )
    ),

    Exercise(
        id = "u227_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
        targetHanzi = "这家 品牌 刚 上市 的 新款 耳机 音质 很 棒",
        targetPinyin = "Zhèjiā pǐnpái gāng shàngshì de xīnkuǎn ěrjī yīnzhì hěn bàng",
        wordChips = listOf("棒:bàng", "的:de", "上市:shàngshì", "刚:gāng", "音质:yīnzhì", "新款:xīnkuǎn", "品牌:pǐnpái", "很:hěn", "耳机:ěrjī", "这家:Zhèjiā"),
        correctAnswer = "这家,品牌,刚,上市,的,新款,耳机,音质,很,棒",
        illustrationRes = 0,
        audioToSpeak = "这家品牌刚上市的新款耳机音质很棒"
    ),

    Exercise(
        id = "u227_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ide iklanmu sangat segar dan langsung menarik perhatian.",
        targetHanzi = "你 的 广告 创意 非常 新颖 让人 眼前一亮",
        targetPinyin = "Nǐ de guǎnggào chuàngyì fēicháng xīnyǐng ràngrén yǎnqiányíliàng",
        wordChips = listOf("创意:chuàngyì", "你:Nǐ", "的:de", "让人:ràngrén", "广告:guǎnggào", "非常:fēicháng", "眼前一亮:yǎnqiányíliàng", "新颖:xīnyǐng"),
        correctAnswer = "你,的,广告,创意,非常,新颖,让人,眼前一亮",
        audioToSpeak = "你的广告创意非常新颖让人眼前一亮"
    )
)

val bab227Stage3Part2Exercises = listOf(
    Exercise(
        id = "u227_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新颖",
        targetPinyin = "xīnyǐng",
        targetTranslation = "segar / orisinal / inovatif",
        correctAnswer = "segar / orisinal / inovatif",
        audioToSpeak = "新颖",
        pictureOptions = listOf(
            PictureOption("u227_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u227_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u227_s3_p2_opt1_1", "segar / orisinal / inovatif", "", R.drawable.art_pos_in, true),
            PictureOption("u227_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u227_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "崭新",
        targetPinyin = "zhǎnxīn",
        targetTranslation = "baru gres / serba baru",
        correctAnswer = "baru gres / serba baru",
        audioToSpeak = "崭新",
        pictureOptions = listOf(
            PictureOption("u227_s3_p2_opt2_1", "baru gres / serba baru", "", R.drawable.art_weather_snow, true),
            PictureOption("u227_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u227_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u227_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u227_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新款",
        targetPinyin = "xīnkuǎn",
        targetTranslation = "model terbaru",
        correctAnswer = "model terbaru",
        audioToSpeak = "新款",
        pictureOptions = listOf(
            PictureOption("u227_s3_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u227_s3_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u227_s3_p2_q3_pc1_opt4", "model terbaru", "", R.drawable.art_hobby_painting, true),
            PictureOption("u227_s3_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u227_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s3_p2_m3_1", "新款", "xīnkuǎn", "model terbaru"),
            MatchPairItem("u227_s3_p2_m3_2", "新颖", "xīnyǐng", "segar / orisinal / inovatif"),
            MatchPairItem("u227_s3_p2_m3_3", "崭新", "zhǎnxīn", "baru gres / serba baru")
        )
    ),

    Exercise(
        id = "u227_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segar / orisinal / inovatif",
        sentenceWithBlank = "新颖 (________)",
        targetHanzi = "新颖",
        targetPinyin = "xīnyǐng",
        correctAnswer = "xinying",
        keyboardKeys = listOf("x", "i", "n", "y", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "新颖"
    ),

    Exercise(
        id = "u227_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru gres / serba baru",
        sentenceWithBlank = "崭新 (________)",
        targetHanzi = "崭新",
        targetPinyin = "zhǎnxīn",
        correctAnswer = "zhanxin",
        keyboardKeys = listOf("z", "h", "a", "n", "x", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "崭新"
    ),

    Exercise(
        id = "u227_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 学期 开始 了 大家 迎来 了 崭新 的 起点",
        targetPinyin = "Xīn xuéqī kāishǐ le dàjiā yínglái le zhǎnxīn de qǐdiǎn",
        targetTranslation = "Semester baru dimulai, semua menyambut titik awal yang baru.",
        correctAnswer = "Semester baru dimulai, semua menyambut titik awal yang baru.",
        audioToSpeak = "新学期开始了大家迎来了崭新的起点",
        options = listOf(
            "Semester baru dimulai, semua menyambut titik awal yang baru.",
            "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
            "Ide iklanmu sangat segar dan langsung menarik perhatian.",
            "Sepeda yang baru dibeli dilap hingga mengilap seperti baru."
        )
    ),

    Exercise(
        id = "u227_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "刚 买 的 自行车 擦 得 崭新 发亮",
        targetPinyin = "Gāng mǎi de zìxíngchē cā de zhǎnxīn fāliàng",
        targetTranslation = "Sepeda yang baru dibeli dilap hingga mengilap seperti baru.",
        correctAnswer = "Sepeda yang baru dibeli dilap hingga mengilap seperti baru.",
        illustrationRes = 0,
        audioToSpeak = "刚买的自行车擦得崭新发亮",
        options = listOf(
            "Sepeda yang baru dibeli dilap hingga mengilap seperti baru.",
            "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
            "Akhir pekan saya dan teman menonton film fiksi ilmiah besar.",
            "Dia sejak kecil suka membaca novel fiksi ilmiah klasik."
        )
    ),

    Exercise(
        id = "u227_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semester baru dimulai, semua menyambut titik awal yang baru.",
        targetHanzi = "新 学期 开始 了 大家 迎来 了 崭新 的 起点",
        targetPinyin = "Xīn xuéqī kāishǐ le dàjiā yínglái le zhǎnxīn de qǐdiǎn",
        wordChips = listOf("学期:xuéqī", "崭新:zhǎnxīn", "的:de", "迎来:yínglái", "开始:kāishǐ", "了:le", "大家:dàjiā", "了:le", "起点:qǐdiǎn", "新:Xīn"),
        correctAnswer = "新,学期,开始,了,大家,迎来,了,崭新,的,起点",
        illustrationRes = 0,
        audioToSpeak = "新学期开始了大家迎来了崭新的起点"
    ),

    Exercise(
        id = "u227_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepeda yang baru dibeli dilap hingga mengilap seperti baru.",
        targetHanzi = "刚 买 的 自行车 擦 得 崭新 发亮",
        targetPinyin = "Gāng mǎi de zìxíngchē cā de zhǎnxīn fāliàng",
        wordChips = listOf("崭新:zhǎnxīn", "的:de", "擦:cā", "得:de", "刚:Gāng", "发亮:fāliàng", "买:mǎi", "自行车:zìxíngchē"),
        correctAnswer = "刚,买,的,自行车,擦,得,崭新,发亮",
        audioToSpeak = "刚买的自行车擦得崭新发亮"
    )
)
