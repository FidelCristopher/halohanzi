package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab195Stage1Part1Exercises = listOf(
    Exercise(
        id = "u195_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学会倾听是沟通的第一步",
        targetPinyin = "Xuéhuì qīngtīng shì gōutōng de dìyī bù",
        targetTranslation = "Belajar mendengarkan adalah langkah pertama komunikasi.",
        dialogueSpeakerText = "我非常认同你刚才的观点",
        dialogueSpeakerPinyin = "Wǒ fēicháng rèntóng nǐ gāngcái de guāndiǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学会:Xuéhuì", "第一:dìyī", "沟通:gōutōng", "的:de", "倾听:qīngtīng", "是:shì", "步:bù"),
        correctAnswer = "学会,倾听,是,沟通,的,第一,步",
        audioToSpeak = "学会倾听是沟通的第一步"
    ),
    Exercise(
        id = "u195_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我非常认同你刚才的观点",
        targetPinyin = "Wǒ fēicháng rèntóng nǐ gāngcái de guāndiǎn",
        targetTranslation = "Saya sangat setuju dengan pendapatmu barusan.",
        dialogueSpeakerText = "学会倾听是沟通的第一步",
        dialogueSpeakerPinyin = "Xuéhuì qīngtīng shì gōutōng de dìyī bù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "非常:fēicháng", "的:de", "刚才:gāngcái", "认同:rèntóng", "观点:guāndiǎn", "你:nǐ"),
        correctAnswer = "我,非常,认同,你,刚才,的,观点",
        audioToSpeak = "我非常认同你刚才的观点"
    ),
    Exercise(
        id = "u195_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学会倾听是沟通的第一步",
        targetPinyin = "Xuéhuì qīngtīng shì gōutōng de dìyī bù",
        targetTranslation = "Belajar mendengarkan adalah langkah pertama komunikasi.",
        sentenceWithBlank = "____ 倾听 是 沟通 的 第一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学会:Xuéhuì", "步:bù", "第一:dìyī", "沟通:gōutōng"),
        correctAnswer = "学会,步",
        audioToSpeak = "学会倾听是沟通的第一步"
    ),
    Exercise(
        id = "u195_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我非常认同你刚才的观点",
        targetPinyin = "Wǒ fēicháng rèntóng nǐ gāngcái de guāndiǎn",
        targetTranslation = "Saya sangat setuju dengan pendapatmu barusan.",
        sentenceWithBlank = "____ 非常 认同 你 刚才 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "观点:guāndiǎn", "非常:fēicháng", "的:de"),
        correctAnswer = "我,观点",
        audioToSpeak = "我非常认同你刚才的观点"
    ),
    Exercise(
        id = "u195_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倾听",
        targetPinyin = "qīngtīng",
        targetTranslation = "mendengarkan dengan saksama",
        correctAnswer = "mendengarkan dengan saksama",
        audioToSpeak = "倾听",
        pictureOptions = listOf(
            PictureOption("u195_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u195_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u195_s1_p1_opt1_1", "mendengarkan dengan saksama", "", R.drawable.art_body_ear, true),
            PictureOption("u195_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u195_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认同",
        targetPinyin = "rèntóng",
        targetTranslation = "setuju / mengakui",
        correctAnswer = "setuju / mengakui",
        audioToSpeak = "认同",
        pictureOptions = listOf(
            PictureOption("u195_s1_p1_opt2_1", "setuju / mengakui", "", R.drawable.art_pos_right, true),
            PictureOption("u195_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u195_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u195_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u195_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "释放",
        targetPinyin = "shìfàng",
        targetTranslation = "melepaskan (tekanan/energi)",
        correctAnswer = "melepaskan (tekanan/energi)",
        audioToSpeak = "释放",
        pictureOptions = listOf(
            PictureOption("u195_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u195_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u195_s1_p1_q3_pc1_opt3", "melepaskan (tekanan/energi)", "", R.drawable.art_pos_out, true),
            PictureOption("u195_s1_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u195_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s1_p1_m3_1", "倾听", "qīngtīng", "mendengarkan dengan saksama"),
            MatchPairItem("u195_s1_p1_m3_2", "认同", "rèntóng", "setuju / mengakui"),
            MatchPairItem("u195_s1_p1_m3_3", "释放", "shìfàng", "melepaskan (tekanan/energi)")
        )
    ),

    Exercise(
        id = "u195_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendengarkan dengan saksama",
        sentenceWithBlank = "倾听 (________)",
        targetHanzi = "倾听",
        targetPinyin = "qīngtīng",
        correctAnswer = "qingting",
        keyboardKeys = listOf("q", "i", "n", "g", "t", "a", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "倾听"
    ),

    Exercise(
        id = "u195_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setuju / mengakui",
        sentenceWithBlank = "认同 (________)",
        targetHanzi = "认同",
        targetPinyin = "rèntóng",
        correctAnswer = "rentong",
        keyboardKeys = listOf("r", "e", "n", "t", "o", "g", "a", "i", "u", "h", "s", "l"),
        audioToSpeak = "认同"
    ),

    Exercise(
        id = "u195_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学会 倾听 是 沟通 的 第一 步",
        targetPinyin = "Xuéhuì qīngtīng shì gōutōng de dìyī bù",
        targetTranslation = "Belajar mendengarkan adalah langkah pertama komunikasi.",
        correctAnswer = "Belajar mendengarkan adalah langkah pertama komunikasi.",
        audioToSpeak = "学会倾听是沟通的第一步",
        options = listOf(
            "Belajar mendengarkan adalah langkah pertama komunikasi.",
            "Asal bekerja sepenuh hati pasti akan ada hasil.",
            "Ibu dengan cermat menyiapkan makan malam ulang tahun.",
            "Dia khusus memutar jalan untuk membelikanku milk tea."
        )
    ),

    Exercise(
        id = "u195_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 非常 认同 你 刚才 的 观点",
        targetPinyin = "Wǒ fēicháng rèntóng nǐ gāngcái de guāndiǎn",
        targetTranslation = "Saya sangat setuju dengan pendapatmu barusan.",
        correctAnswer = "Saya sangat setuju dengan pendapatmu barusan.",
        illustrationRes = 0,
        audioToSpeak = "我非常认同你刚才的观点",
        options = listOf(
            "Saya sangat setuju dengan pendapatmu barusan.",
            "Dia khusus memutar jalan untuk membelikanku milk tea.",
            "Hadiah ini saya pilih dengan penuh perhatian.",
            "Soal matematika ini akhirnya berhasil kupecahkan."
        )
    ),

    Exercise(
        id = "u195_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar mendengarkan adalah langkah pertama komunikasi.",
        targetHanzi = "学会 倾听 是 沟通 的 第一 步",
        targetPinyin = "Xuéhuì qīngtīng shì gōutōng de dìyī bù",
        wordChips = listOf("学会:Xuéhuì", "第一:dìyī", "沟通:gōutōng", "的:de", "倾听:qīngtīng", "是:shì", "步:bù"),
        correctAnswer = "学会,倾听,是,沟通,的,第一,步",
        illustrationRes = 0,
        audioToSpeak = "学会倾听是沟通的第一步"
    ),

    Exercise(
        id = "u195_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sangat setuju dengan pendapatmu barusan.",
        targetHanzi = "我 非常 认同 你 刚才 的 观点",
        targetPinyin = "Wǒ fēicháng rèntóng nǐ gāngcái de guāndiǎn",
        wordChips = listOf("我:Wǒ", "非常:fēicháng", "的:de", "刚才:gāngcái", "认同:rèntóng", "观点:guāndiǎn", "你:nǐ"),
        correctAnswer = "我,非常,认同,你,刚才,的,观点",
        audioToSpeak = "我非常认同你刚才的观点"
    )
)

val bab195Stage1Part2Exercises = listOf(
    Exercise(
        id = "u195_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认同",
        targetPinyin = "rèntóng",
        targetTranslation = "setuju / mengakui",
        correctAnswer = "setuju / mengakui",
        audioToSpeak = "认同",
        pictureOptions = listOf(
            PictureOption("u195_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u195_s1_p2_opt1_1", "setuju / mengakui", "", R.drawable.art_pos_right, true),
            PictureOption("u195_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u195_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u195_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "释放",
        targetPinyin = "shìfàng",
        targetTranslation = "melepaskan (tekanan/energi)",
        correctAnswer = "melepaskan (tekanan/energi)",
        audioToSpeak = "释放",
        pictureOptions = listOf(
            PictureOption("u195_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u195_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u195_s1_p2_opt2_1", "melepaskan (tekanan/energi)", "", R.drawable.art_pos_out, true),
            PictureOption("u195_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u195_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倾听",
        targetPinyin = "qīngtīng",
        targetTranslation = "mendengarkan dengan saksama",
        correctAnswer = "mendengarkan dengan saksama",
        audioToSpeak = "倾听",
        pictureOptions = listOf(
            PictureOption("u195_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u195_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u195_s1_p2_q3_pc1_opt1", "mendengarkan dengan saksama", "", R.drawable.art_body_ear, true),
            PictureOption("u195_s1_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u195_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s1_p2_m3_1", "倾听", "qīngtīng", "mendengarkan dengan saksama"),
            MatchPairItem("u195_s1_p2_m3_2", "认同", "rèntóng", "setuju / mengakui"),
            MatchPairItem("u195_s1_p2_m3_3", "释放", "shìfàng", "melepaskan (tekanan/energi)")
        )
    ),

    Exercise(
        id = "u195_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setuju / mengakui",
        sentenceWithBlank = "认同 (________)",
        targetHanzi = "认同",
        targetPinyin = "rèntóng",
        correctAnswer = "rentong",
        keyboardKeys = listOf("r", "e", "n", "t", "o", "g", "a", "i", "u", "h", "s", "l"),
        audioToSpeak = "认同"
    ),

    Exercise(
        id = "u195_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melepaskan (tekanan/energi)",
        sentenceWithBlank = "释放 (________)",
        targetHanzi = "释放",
        targetPinyin = "shìfàng",
        correctAnswer = "shifang",
        keyboardKeys = listOf("s", "h", "i", "f", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "释放"
    ),

    Exercise(
        id = "u195_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "跑步 可以 帮 我 释放 工作 压力",
        targetPinyin = "Pǎobù kěyǐ bāng wǒ shìfàng gōngzuò yālì",
        targetTranslation = "Berlari bisa membantuku melepaskan tekanan kerja.",
        correctAnswer = "Berlari bisa membantuku melepaskan tekanan kerja.",
        audioToSpeak = "跑步可以帮我释放工作压力",
        options = listOf(
            "Berlari bisa membantuku melepaskan tekanan kerja.",
            "Ibu dengan cermat menyiapkan makan malam ulang tahun.",
            "Dia khusus memutar jalan untuk membelikanku milk tea.",
            "Hadiah ini saya pilih dengan penuh perhatian."
        )
    ),

    Exercise(
        id = "u195_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谢谢 你 耐心 倾听 我 的 烦恼",
        targetPinyin = "Xièxie nǐ nàixīn qīngtīng wǒ de fánnǎo",
        targetTranslation = "Terima kasih sudah sabar mendengarkan keluh kesahku.",
        correctAnswer = "Terima kasih sudah sabar mendengarkan keluh kesahku.",
        illustrationRes = 0,
        audioToSpeak = "谢谢你耐心倾听我的烦恼",
        options = listOf(
            "Terima kasih sudah sabar mendengarkan keluh kesahku.",
            "Hadiah ini saya pilih dengan penuh perhatian.",
            "Soal matematika ini akhirnya berhasil kupecahkan.",
            "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli."
        )
    ),

    Exercise(
        id = "u195_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berlari bisa membantuku melepaskan tekanan kerja.",
        targetHanzi = "跑步 可以 帮 我 释放 工作 压力",
        targetPinyin = "Pǎobù kěyǐ bāng wǒ shìfàng gōngzuò yālì",
        wordChips = listOf("工作:gōngzuò", "压力:yālì", "跑步:Pǎobù", "可以:kěyǐ", "我:wǒ", "释放:shìfàng", "帮:bāng"),
        correctAnswer = "跑步,可以,帮,我,释放,工作,压力",
        illustrationRes = 0,
        audioToSpeak = "跑步可以帮我释放工作压力"
    ),

    Exercise(
        id = "u195_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih sudah sabar mendengarkan keluh kesahku.",
        targetHanzi = "谢谢 你 耐心 倾听 我 的 烦恼",
        targetPinyin = "Xièxie nǐ nàixīn qīngtīng wǒ de fánnǎo",
        wordChips = listOf("耐心:nàixīn", "你:nǐ", "谢谢:Xièxie", "我:wǒ", "的:de", "倾听:qīngtīng", "烦恼:fánnǎo"),
        correctAnswer = "谢谢,你,耐心,倾听,我,的,烦恼",
        audioToSpeak = "谢谢你耐心倾听我的烦恼"
    )
)
