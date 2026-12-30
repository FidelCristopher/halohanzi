package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage4Part1Exercises = listOf(
    Exercise(
        id = "u161_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个人都要交税。",
        targetPinyin = "Měigè réndōu yào jiāo shuì.",
        targetTranslation = "Setiap orang harus membayar pajak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("交:jiāo", "税。:shuì.", "人都:réndōu", "每个:Měigè", "要:yào"),
        correctAnswer = "每个,人都,要,交,税。",
        audioToSpeak = "每个人都要交税。"
    ),
    Exercise(
        id = "u161_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这样做对你有利。",
        targetPinyin = "Zhèyàng zuò duì nǐ yǒulì.",
        targetTranslation = "Melakukan ini menguntungkan bagimu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("对:duì", "有利。:yǒulì.", "做:zuò", "你:nǐ", "这样:Zhèyàng"),
        correctAnswer = "这样,做,对,你,有利。",
        audioToSpeak = "这样做对你有利。"
    ),
    Exercise(
        id = "u161_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个人都要交税。",
        targetPinyin = "Měigè réndōu yào jiāo shuì.",
        targetTranslation = "Setiap orang harus membayar pajak.",
        sentenceWithBlank = "____ 人都 要 交 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每个:Měigè", "税。:shuì.", "交:jiāo", "人都:réndōu"),
        correctAnswer = "每个,税。",
        audioToSpeak = "每个人都要交税。"
    ),
    Exercise(
        id = "u161_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这样做对你有利。",
        targetPinyin = "Zhèyàng zuò duì nǐ yǒulì.",
        targetTranslation = "Melakukan ini menguntungkan bagimu.",
        sentenceWithBlank = "____ 做 对 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这样:Zhèyàng", "有利。:yǒulì.", "对:duì", "做:zuò"),
        correctAnswer = "这样,有利。",
        audioToSpeak = "这样做对你有利。"
    ),
    Exercise(
        id = "u161_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "税",
        targetPinyin = "shuì",
        targetTranslation = "Pajak",
        correctAnswer = "Pajak",
        audioToSpeak = "税",
        pictureOptions = listOf(
            PictureOption("u161_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u161_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u161_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u161_s4_p1_opt1_1", "Pajak", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u161_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罚款",
        targetPinyin = "fákuǎn",
        targetTranslation = "Denda / mendenda",
        correctAnswer = "Denda / mendenda",
        audioToSpeak = "罚款",
        pictureOptions = listOf(
            PictureOption("u161_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u161_s4_p1_opt2_1", "Denda / mendenda", "", R.drawable.art_hobby_painting, true),
            PictureOption("u161_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u161_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u161_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有利",
        targetPinyin = "yǒulì",
        targetTranslation = "Menguntungkan",
        correctAnswer = "Menguntungkan",
        audioToSpeak = "有利",
        pictureOptions = listOf(
            PictureOption("u161_s4_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u161_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u161_s4_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u161_s4_p1_q3_pc1_opt3", "Menguntungkan", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u161_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s4_p1_m3_1", "税", "shuì", "Pajak"),
            MatchPairItem("u161_s4_p1_m3_2", "罚款", "fákuǎn", "Denda / mendenda"),
            MatchPairItem("u161_s4_p1_m3_3", "有利", "yǒulì", "Menguntungkan")
        )
    ),

    Exercise(
        id = "u161_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pajak",
        sentenceWithBlank = "税 (________)",
        targetHanzi = "税",
        targetPinyin = "shuì",
        correctAnswer = "shui",
        keyboardKeys = listOf("s", "h", "u", "i", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "税"
    ),

    Exercise(
        id = "u161_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Denda / mendenda",
        sentenceWithBlank = "罚款 (________)",
        targetHanzi = "罚款",
        targetPinyin = "fákuǎn",
        correctAnswer = "fakuan",
        keyboardKeys = listOf("f", "a", "k", "u", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "罚款"
    ),

    Exercise(
        id = "u161_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 人都 要 交 税。",
        targetPinyin = "Měigè réndōu yào jiāo shuì.",
        targetTranslation = "Setiap orang harus membayar pajak.",
        correctAnswer = "Setiap orang harus membayar pajak.",
        audioToSpeak = "每个人都要交税。",
        options = listOf(
            "Setiap orang harus membayar pajak.",
            "Toko ini merugi.",
            "Kita harus melindungi kepentingan semua orang.",
            "Berbisnis kadang untung kadang rugi."
        )
    ),

    Exercise(
        id = "u161_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这样 做 对 你 有利。",
        targetPinyin = "Zhèyàng zuò duì nǐ yǒulì.",
        targetTranslation = "Melakukan ini menguntungkan bagimu.",
        correctAnswer = "Melakukan ini menguntungkan bagimu.",
        illustrationRes = 0,
        audioToSpeak = "这样做对你有利。",
        options = listOf(
            "Melakukan ini menguntungkan bagimu.",
            "Tidur cepat dan bangun pagi baik untuk tubuh.",
            "Transportasi di sini sangat praktis.",
            "Saya sudah memesan kamar."
        )
    ),

    Exercise(
        id = "u161_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang harus membayar pajak.",
        targetHanzi = "每个 人都 要 交 税。",
        targetPinyin = "Měigè réndōu yào jiāo shuì.",
        wordChips = listOf("交:jiāo", "税。:shuì.", "人都:réndōu", "每个:Měigè", "要:yào"),
        correctAnswer = "每个,人都,要,交,税。",
        illustrationRes = 0,
        audioToSpeak = "每个人都要交税。"
    ),

    Exercise(
        id = "u161_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melakukan ini menguntungkan bagimu.",
        targetHanzi = "这样 做 对 你 有利。",
        targetPinyin = "Zhèyàng zuò duì nǐ yǒulì.",
        wordChips = listOf("对:duì", "有利。:yǒulì.", "做:zuò", "你:nǐ", "这样:Zhèyàng"),
        correctAnswer = "这样,做,对,你,有利。",
        audioToSpeak = "这样做对你有利。"
    )
)

val bab161Stage4Part2Exercises = listOf(
    Exercise(
        id = "u161_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罚款",
        targetPinyin = "fákuǎn",
        targetTranslation = "Denda / mendenda",
        correctAnswer = "Denda / mendenda",
        audioToSpeak = "罚款",
        pictureOptions = listOf(
            PictureOption("u161_s4_p2_opt1_1", "Denda / mendenda", "", R.drawable.art_hobby_painting, true),
            PictureOption("u161_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u161_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u161_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有利",
        targetPinyin = "yǒulì",
        targetTranslation = "Menguntungkan",
        correctAnswer = "Menguntungkan",
        audioToSpeak = "有利",
        pictureOptions = listOf(
            PictureOption("u161_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u161_s4_p2_opt2_1", "Menguntungkan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u161_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u161_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "税",
        targetPinyin = "shuì",
        targetTranslation = "Pajak",
        correctAnswer = "Pajak",
        audioToSpeak = "税",
        pictureOptions = listOf(
            PictureOption("u161_s4_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u161_s4_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u161_s4_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u161_s4_p2_q3_pc1_opt2", "Pajak", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u161_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s4_p2_m3_1", "税", "shuì", "Pajak"),
            MatchPairItem("u161_s4_p2_m3_2", "罚款", "fákuǎn", "Denda / mendenda"),
            MatchPairItem("u161_s4_p2_m3_3", "有利", "yǒulì", "Menguntungkan")
        )
    ),

    Exercise(
        id = "u161_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Denda / mendenda",
        sentenceWithBlank = "罚款 (________)",
        targetHanzi = "罚款",
        targetPinyin = "fákuǎn",
        correctAnswer = "fakuan",
        keyboardKeys = listOf("f", "a", "k", "u", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "罚款"
    ),

    Exercise(
        id = "u161_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menguntungkan",
        sentenceWithBlank = "有利 (________)",
        targetHanzi = "有利",
        targetPinyin = "yǒulì",
        correctAnswer = "youli",
        keyboardKeys = listOf("y", "o", "u", "l", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "有利"
    ),

    Exercise(
        id = "u161_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 停车 会 被 罚款 的。",
        targetPinyin = "Zhèlǐ tíngchē huì bèi fákuǎn de.",
        targetTranslation = "Parkir di sini akan dikenakan denda.",
        correctAnswer = "Parkir di sini akan dikenakan denda.",
        audioToSpeak = "这里停车会被罚款的。",
        options = listOf(
            "Parkir di sini akan dikenakan denda.",
            "Kita harus melindungi kepentingan semua orang.",
            "Berbisnis kadang untung kadang rugi.",
            "Setiap orang harus membayar pajak."
        )
    ),

    Exercise(
        id = "u161_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早睡 早 起 对 身体 有利。",
        targetPinyin = "Zǎoshuì zǎo qǐ duì shēntǐ yǒulì.",
        targetTranslation = "Tidur cepat dan bangun pagi baik untuk tubuh.",
        correctAnswer = "Tidur cepat dan bangun pagi baik untuk tubuh.",
        illustrationRes = 0,
        audioToSpeak = "早睡早起对身体有利。",
        options = listOf(
            "Tidur cepat dan bangun pagi baik untuk tubuh.",
            "Transportasi di sini sangat praktis.",
            "Saya sudah memesan kamar.",
            "Ponsel bisa menerima pesan dengan sangat cepat."
        )
    ),

    Exercise(
        id = "u161_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Parkir di sini akan dikenakan denda.",
        targetHanzi = "这里 停车 会 被 罚款 的。",
        targetPinyin = "Zhèlǐ tíngchē huì bèi fákuǎn de.",
        wordChips = listOf("这里:Zhèlǐ", "被:bèi", "会:huì", "罚款:fákuǎn", "停车:tíngchē", "的。:de."),
        correctAnswer = "这里,停车,会,被,罚款,的。",
        illustrationRes = 0,
        audioToSpeak = "这里停车会被罚款的。"
    ),

    Exercise(
        id = "u161_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidur cepat dan bangun pagi baik untuk tubuh.",
        targetHanzi = "早睡 早 起 对 身体 有利。",
        targetPinyin = "Zǎoshuì zǎo qǐ duì shēntǐ yǒulì.",
        wordChips = listOf("对:duì", "早睡:Zǎoshuì", "早:zǎo", "有利。:yǒulì.", "身体:shēntǐ", "起:qǐ"),
        correctAnswer = "早睡,早,起,对,身体,有利。",
        audioToSpeak = "早睡早起对身体有利。"
    )
)
