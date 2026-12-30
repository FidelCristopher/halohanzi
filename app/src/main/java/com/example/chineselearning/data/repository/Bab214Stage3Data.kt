package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab214Stage3Part1Exercises = listOf(
    Exercise(
        id = "u214_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她脸上总是挂着温暖的笑容",
        targetPinyin = "Tā liǎnshàng zǒngshì guàzhe wēnnuǎn de xiàoróng",
        targetTranslation = "Di wajahnya selalu tersungging senyuman hangat.",
        dialogueSpeakerText = "这个例子举得非常恰当容易理解",
        dialogueSpeakerPinyin = "Zhège lìzi jǔ de fēicháng qiàdàng róngyì lǐjiě",
        dialogueBlankIsFirst = true,
        wordChips = listOf("总是:zǒngshì", "脸上:liǎnshàng", "笑容:xiàoróng", "的:de", "温暖:wēnnuǎn", "挂着:guàzhe", "她:Tā"),
        correctAnswer = "她,脸上,总是,挂着,温暖,的,笑容",
        audioToSpeak = "她脸上总是挂着温暖的笑容"
    ),
    Exercise(
        id = "u214_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个例子举得非常恰当容易理解",
        targetPinyin = "Zhège lìzi jǔ de fēicháng qiàdàng róngyì lǐjiě",
        targetTranslation = "Contoh ini sangat tepat dan mudah dipahami.",
        dialogueSpeakerText = "她脸上总是挂着温暖的笑容",
        dialogueSpeakerPinyin = "Tā liǎnshàng zǒngshì guàzhe wēnnuǎn de xiàoróng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("例子:lìzi", "这个:Zhège", "非常:fēicháng", "理解:lǐjiě", "容易:róngyì", "得:de", "举:jǔ", "恰当:qiàdàng"),
        correctAnswer = "这个,例子,举,得,非常,恰当,容易,理解",
        audioToSpeak = "这个例子举得非常恰当容易理解"
    ),
    Exercise(
        id = "u214_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她脸上总是挂着温暖的笑容",
        targetPinyin = "Tā liǎnshàng zǒngshì guàzhe wēnnuǎn de xiàoróng",
        targetTranslation = "Di wajahnya selalu tersungging senyuman hangat.",
        sentenceWithBlank = "____ 脸上 总是 挂着 温暖 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "笑容:xiàoróng", "总是:zǒngshì", "脸上:liǎnshàng"),
        correctAnswer = "她,笑容",
        audioToSpeak = "她脸上总是挂着温暖的笑容"
    ),
    Exercise(
        id = "u214_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个例子举得非常恰当容易理解",
        targetPinyin = "Zhège lìzi jǔ de fēicháng qiàdàng róngyì lǐjiě",
        targetTranslation = "Contoh ini sangat tepat dan mudah dipahami.",
        sentenceWithBlank = "____ 例子 举 得 非常 恰当 容易 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "理解:lǐjiě", "例子:lìzi", "非常:fēicháng"),
        correctAnswer = "这个,理解",
        audioToSpeak = "这个例子举得非常恰当容易理解"
    ),
    Exercise(
        id = "u214_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笑容",
        targetPinyin = "xiàoróng",
        targetTranslation = "senyuman",
        correctAnswer = "senyuman",
        audioToSpeak = "笑容",
        pictureOptions = listOf(
            PictureOption("u214_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u214_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u214_s3_p1_opt1_1", "senyuman", "", R.drawable.art_body_face, true),
            PictureOption("u214_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u214_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恰当",
        targetPinyin = "qiàdàng",
        targetTranslation = "tepat / pas / sesuai",
        correctAnswer = "tepat / pas / sesuai",
        audioToSpeak = "恰当",
        pictureOptions = listOf(
            PictureOption("u214_s3_p1_opt2_1", "tepat / pas / sesuai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u214_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u214_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u214_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u214_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倾向",
        targetPinyin = "qīngxiàng",
        targetTranslation = "cenderung / kecenderungan",
        correctAnswer = "cenderung / kecenderungan",
        audioToSpeak = "倾向",
        pictureOptions = listOf(
            PictureOption("u214_s3_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u214_s3_p1_q3_pc1_opt3", "cenderung / kecenderungan", "", R.drawable.art_gram_future, true),
            PictureOption("u214_s3_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u214_s3_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u214_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s3_p1_m3_1", "笑容", "xiàoróng", "senyuman"),
            MatchPairItem("u214_s3_p1_m3_2", "恰当", "qiàdàng", "tepat / pas / sesuai"),
            MatchPairItem("u214_s3_p1_m3_3", "倾向", "qīngxiàng", "cenderung / kecenderungan")
        )
    ),

    Exercise(
        id = "u214_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senyuman",
        sentenceWithBlank = "笑容 (________)",
        targetHanzi = "笑容",
        targetPinyin = "xiàoróng",
        correctAnswer = "xiaorong",
        keyboardKeys = listOf("x", "i", "a", "o", "r", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "笑容"
    ),

    Exercise(
        id = "u214_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepat / pas / sesuai",
        sentenceWithBlank = "恰当 (________)",
        targetHanzi = "恰当",
        targetPinyin = "qiàdàng",
        correctAnswer = "qiadang",
        keyboardKeys = listOf("q", "i", "a", "d", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "恰当"
    ),

    Exercise(
        id = "u214_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 脸上 总是 挂着 温暖 的 笑容",
        targetPinyin = "Tā liǎnshàng zǒngshì guàzhe wēnnuǎn de xiàoróng",
        targetTranslation = "Di wajahnya selalu tersungging senyuman hangat.",
        correctAnswer = "Di wajahnya selalu tersungging senyuman hangat.",
        audioToSpeak = "她脸上总是挂着温暖的笑容",
        options = listOf(
            "Di wajahnya selalu tersungging senyuman hangat.",
            "Segelas boba milk tea ini tingkat manisnya pas sekali.",
            "Contoh ini sangat tepat dan mudah dipahami.",
            "Dibanding naik pesawat saya lebih cenderung naik kereta cepat."
        )
    ),

    Exercise(
        id = "u214_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 例子 举 得 非常 恰当 容易 理解",
        targetPinyin = "Zhège lìzi jǔ de fēicháng qiàdàng róngyì lǐjiě",
        targetTranslation = "Contoh ini sangat tepat dan mudah dipahami.",
        correctAnswer = "Contoh ini sangat tepat dan mudah dipahami.",
        illustrationRes = 0,
        audioToSpeak = "这个例子举得非常恰当容易理解",
        options = listOf(
            "Contoh ini sangat tepat dan mudah dipahami.",
            "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
            "Dalam kerja tim harus mematuhi pengaturan bersama.",
            "Obat flu ini harap diminum dengan air hangat setelah makan."
        )
    ),

    Exercise(
        id = "u214_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di wajahnya selalu tersungging senyuman hangat.",
        targetHanzi = "她 脸上 总是 挂着 温暖 的 笑容",
        targetPinyin = "Tā liǎnshàng zǒngshì guàzhe wēnnuǎn de xiàoróng",
        wordChips = listOf("总是:zǒngshì", "脸上:liǎnshàng", "笑容:xiàoróng", "的:de", "温暖:wēnnuǎn", "挂着:guàzhe", "她:Tā"),
        correctAnswer = "她,脸上,总是,挂着,温暖,的,笑容",
        illustrationRes = 0,
        audioToSpeak = "她脸上总是挂着温暖的笑容"
    ),

    Exercise(
        id = "u214_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Contoh ini sangat tepat dan mudah dipahami.",
        targetHanzi = "这个 例子 举 得 非常 恰当 容易 理解",
        targetPinyin = "Zhège lìzi jǔ de fēicháng qiàdàng róngyì lǐjiě",
        wordChips = listOf("例子:lìzi", "这个:Zhège", "非常:fēicháng", "理解:lǐjiě", "容易:róngyì", "得:de", "举:jǔ", "恰当:qiàdàng"),
        correctAnswer = "这个,例子,举,得,非常,恰当,容易,理解",
        audioToSpeak = "这个例子举得非常恰当容易理解"
    )
)

val bab214Stage3Part2Exercises = listOf(
    Exercise(
        id = "u214_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恰当",
        targetPinyin = "qiàdàng",
        targetTranslation = "tepat / pas / sesuai",
        correctAnswer = "tepat / pas / sesuai",
        audioToSpeak = "恰当",
        pictureOptions = listOf(
            PictureOption("u214_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u214_s3_p2_opt1_1", "tepat / pas / sesuai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u214_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u214_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u214_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倾向",
        targetPinyin = "qīngxiàng",
        targetTranslation = "cenderung / kecenderungan",
        correctAnswer = "cenderung / kecenderungan",
        audioToSpeak = "倾向",
        pictureOptions = listOf(
            PictureOption("u214_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u214_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u214_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u214_s3_p2_opt2_1", "cenderung / kecenderungan", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u214_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笑容",
        targetPinyin = "xiàoróng",
        targetTranslation = "senyuman",
        correctAnswer = "senyuman",
        audioToSpeak = "笑容",
        pictureOptions = listOf(
            PictureOption("u214_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u214_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u214_s3_p2_q3_pc1_opt2", "senyuman", "", R.drawable.art_body_face, true),
            PictureOption("u214_s3_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u214_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s3_p2_m3_1", "笑容", "xiàoróng", "senyuman"),
            MatchPairItem("u214_s3_p2_m3_2", "恰当", "qiàdàng", "tepat / pas / sesuai"),
            MatchPairItem("u214_s3_p2_m3_3", "倾向", "qīngxiàng", "cenderung / kecenderungan")
        )
    ),

    Exercise(
        id = "u214_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepat / pas / sesuai",
        sentenceWithBlank = "恰当 (________)",
        targetHanzi = "恰当",
        targetPinyin = "qiàdàng",
        correctAnswer = "qiadang",
        keyboardKeys = listOf("q", "i", "a", "d", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "恰当"
    ),

    Exercise(
        id = "u214_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cenderung / kecenderungan",
        sentenceWithBlank = "倾向 (________)",
        targetHanzi = "倾向",
        targetPinyin = "qīngxiàng",
        correctAnswer = "qingxiang",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "倾向"
    ),

    Exercise(
        id = "u214_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "相比 坐 飞机 我 更 倾向 于 坐 高铁",
        targetPinyin = "Xiāngbǐ zuò fēijī wǒ gèng qīngxiàng yú zuò gāotiě",
        targetTranslation = "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.",
        correctAnswer = "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.",
        audioToSpeak = "相比坐飞机我更倾向于坐高铁",
        options = listOf(
            "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.",
            "Di wajahnya selalu tersungging senyuman hangat.",
            "Contoh ini sangat tepat dan mudah dipahami.",
            "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia."
        )
    ),

    Exercise(
        id = "u214_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "一个 真诚 的 笑容 能 拉近 人 与 人 的 距离",
        targetPinyin = "Yígè zhēnchéng de xiàoróng néng lājìn rén yǔ rén de jùlí",
        targetTranslation = "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia.",
        correctAnswer = "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia.",
        illustrationRes = 0,
        audioToSpeak = "一个真诚的笑容能拉近人与人的距离",
        options = listOf(
            "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia.",
            "Dalam kerja tim harus mematuhi pengaturan bersama.",
            "Obat flu ini harap diminum dengan air hangat setelah makan.",
            "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis."
        )
    ),

    Exercise(
        id = "u214_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.",
        targetHanzi = "相比 坐 飞机 我 更 倾向 于 坐 高铁",
        targetPinyin = "Xiāngbǐ zuò fēijī wǒ gèng qīngxiàng yú zuò gāotiě",
        wordChips = listOf("高铁:gāotiě", "坐:zuò", "坐:zuò", "相比:Xiāngbǐ", "更:gèng", "飞机:fēijī", "于:yú", "我:wǒ", "倾向:qīngxiàng"),
        correctAnswer = "相比,坐,飞机,我,更,倾向,于,坐,高铁",
        illustrationRes = 0,
        audioToSpeak = "相比坐飞机我更倾向于坐高铁"
    ),

    Exercise(
        id = "u214_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia.",
        targetHanzi = "一个 真诚 的 笑容 能 拉近 人 与 人 的 距离",
        targetPinyin = "Yígè zhēnchéng de xiàoróng néng lājìn rén yǔ rén de jùlí",
        wordChips = listOf("笑容:xiàoróng", "能:néng", "人:rén", "的:de", "与:yǔ", "人:rén", "距离:jùlí", "真诚:zhēnchéng", "的:de", "拉近:lājìn", "一个:Yígè"),
        correctAnswer = "一个,真诚,的,笑容,能,拉近,人,与,人,的,距离",
        audioToSpeak = "一个真诚的笑容能拉近人与人的距离"
    )
)
