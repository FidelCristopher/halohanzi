package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab204Stage5Part1Exercises = listOf(
    Exercise(
        id = "u204_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这双运动鞋的款式很新颖",
        targetPinyin = "Zhè shuāng yùndòngxié de kuǎnshì hěn xīnyǐng",
        targetTranslation = "Model sepatu olahraga ini sangat baru dan segar.",
        dialogueSpeakerText = "请问你的手机是什么型号的",
        dialogueSpeakerPinyin = "Qǐngwèn nǐ de shǒujī shì shénme xínghào de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "款式:kuǎnshì", "很:hěn", "的:de", "新颖:xīnyǐng", "双:shuāng", "运动鞋:yùndòngxié"),
        correctAnswer = "这,双,运动鞋,的,款式,很,新颖",
        audioToSpeak = "这双运动鞋的款式很新颖"
    ),
    Exercise(
        id = "u204_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问你的手机是什么型号的",
        targetPinyin = "Qǐngwèn nǐ de shǒujī shì shénme xínghào de",
        targetTranslation = "Permisi, ponsel Anda tipe model apa?",
        dialogueSpeakerText = "这双运动鞋的款式很新颖",
        dialogueSpeakerPinyin = "Zhè shuāng yùndòngxié de kuǎnshì hěn xīnyǐng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("什么:shénme", "型号:xínghào", "你:nǐ", "请问:Qǐngwèn", "手机:shǒujī", "的:de", "是:shì", "的:de"),
        correctAnswer = "请问,你,的,手机,是,什么,型号,的",
        audioToSpeak = "请问你的手机是什么型号的"
    ),
    Exercise(
        id = "u204_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这双运动鞋的款式很新颖",
        targetPinyin = "Zhè shuāng yùndòngxié de kuǎnshì hěn xīnyǐng",
        targetTranslation = "Model sepatu olahraga ini sangat baru dan segar.",
        sentenceWithBlank = "____ 双 运动鞋 的 款式 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "新颖:xīnyǐng", "款式:kuǎnshì", "很:hěn"),
        correctAnswer = "这,新颖",
        audioToSpeak = "这双运动鞋的款式很新颖"
    ),
    Exercise(
        id = "u204_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问你的手机是什么型号的",
        targetPinyin = "Qǐngwèn nǐ de shǒujī shì shénme xínghào de",
        targetTranslation = "Permisi, ponsel Anda tipe model apa?",
        sentenceWithBlank = "____ 你 的 手机 是 什么 型号 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "的:de", "什么:shénme", "型号:xínghào"),
        correctAnswer = "请问,的",
        audioToSpeak = "请问你的手机是什么型号的"
    ),
    Exercise(
        id = "u204_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "款式",
        targetPinyin = "kuǎnshì",
        targetTranslation = "model / desain",
        correctAnswer = "model / desain",
        audioToSpeak = "款式",
        pictureOptions = listOf(
            PictureOption("u204_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u204_s5_p1_opt1_1", "model / desain", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u204_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u204_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "型号",
        targetPinyin = "xínghào",
        targetTranslation = "tipe / nomor model",
        correctAnswer = "tipe / nomor model",
        audioToSpeak = "型号",
        pictureOptions = listOf(
            PictureOption("u204_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u204_s5_p1_opt2_1", "tipe / nomor model", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u204_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u204_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文档",
        targetPinyin = "wéndàng",
        targetTranslation = "dokumen / berkas digital",
        correctAnswer = "dokumen / berkas digital",
        audioToSpeak = "文档",
        pictureOptions = listOf(
            PictureOption("u204_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u204_s5_p1_q3_pc1_opt3", "dokumen / berkas digital", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u204_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u204_s5_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u204_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s5_p1_m3_1", "款式", "kuǎnshì", "model / desain"),
            MatchPairItem("u204_s5_p1_m3_2", "型号", "xínghào", "tipe / nomor model"),
            MatchPairItem("u204_s5_p1_m3_3", "文档", "wéndàng", "dokumen / berkas digital")
        )
    ),

    Exercise(
        id = "u204_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "model / desain",
        sentenceWithBlank = "款式 (________)",
        targetHanzi = "款式",
        targetPinyin = "kuǎnshì",
        correctAnswer = "kuanshi",
        keyboardKeys = listOf("k", "u", "a", "n", "s", "h", "i", "e", "o", "g", "t", "l"),
        audioToSpeak = "款式"
    ),

    Exercise(
        id = "u204_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tipe / nomor model",
        sentenceWithBlank = "型号 (________)",
        targetHanzi = "型号",
        targetPinyin = "xínghào",
        correctAnswer = "xinghao",
        keyboardKeys = listOf("x", "i", "n", "g", "h", "a", "o", "e", "u", "s", "t", "l"),
        audioToSpeak = "型号"
    ),

    Exercise(
        id = "u204_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 双 运动鞋 的 款式 很 新颖",
        targetPinyin = "Zhè shuāng yùndòngxié de kuǎnshì hěn xīnyǐng",
        targetTranslation = "Model sepatu olahraga ini sangat baru dan segar.",
        correctAnswer = "Model sepatu olahraga ini sangat baru dan segar.",
        audioToSpeak = "这双运动鞋的款式很新颖",
        options = listOf(
            "Model sepatu olahraga ini sangat baru dan segar.",
            "Panda sudah menjadi simbol budaya pertukaran persahabatan.",
            "Irama lagu ini sangat ceria dan ringan.",
            "Alur cerita film misteri ini sangat menegangkan."
        )
    ),

    Exercise(
        id = "u204_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请问 你 的 手机 是 什么 型号 的",
        targetPinyin = "Qǐngwèn nǐ de shǒujī shì shénme xínghào de",
        targetTranslation = "Permisi, ponsel Anda tipe model apa?",
        correctAnswer = "Permisi, ponsel Anda tipe model apa?",
        illustrationRes = 0,
        audioToSpeak = "请问你的手机是什么型号的",
        options = listOf(
            "Permisi, ponsel Anda tipe model apa?",
            "Setelah mengedit dokumen ingat klik simpan.",
            "Tolong kirim dokumen notulen rapat ke email saya.",
            "Proses awal merintis usaha penuh dengan jerih payah."
        )
    ),

    Exercise(
        id = "u204_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Model sepatu olahraga ini sangat baru dan segar.",
        targetHanzi = "这 双 运动鞋 的 款式 很 新颖",
        targetPinyin = "Zhè shuāng yùndòngxié de kuǎnshì hěn xīnyǐng",
        wordChips = listOf("这:Zhè", "款式:kuǎnshì", "很:hěn", "的:de", "新颖:xīnyǐng", "双:shuāng", "运动鞋:yùndòngxié"),
        correctAnswer = "这,双,运动鞋,的,款式,很,新颖",
        illustrationRes = 0,
        audioToSpeak = "这双运动鞋的款式很新颖"
    ),

    Exercise(
        id = "u204_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permisi, ponsel Anda tipe model apa?",
        targetHanzi = "请问 你 的 手机 是 什么 型号 的",
        targetPinyin = "Qǐngwèn nǐ de shǒujī shì shénme xínghào de",
        wordChips = listOf("什么:shénme", "型号:xínghào", "你:nǐ", "请问:Qǐngwèn", "手机:shǒujī", "的:de", "是:shì", "的:de"),
        correctAnswer = "请问,你,的,手机,是,什么,型号,的",
        audioToSpeak = "请问你的手机是什么型号的"
    )
)

val bab204Stage5Part2Exercises = listOf(
    Exercise(
        id = "u204_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "型号",
        targetPinyin = "xínghào",
        targetTranslation = "tipe / nomor model",
        correctAnswer = "tipe / nomor model",
        audioToSpeak = "型号",
        pictureOptions = listOf(
            PictureOption("u204_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u204_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u204_s5_p2_opt1_1", "tipe / nomor model", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u204_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文档",
        targetPinyin = "wéndàng",
        targetTranslation = "dokumen / berkas digital",
        correctAnswer = "dokumen / berkas digital",
        audioToSpeak = "文档",
        pictureOptions = listOf(
            PictureOption("u204_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u204_s5_p2_opt2_1", "dokumen / berkas digital", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u204_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u204_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u204_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "款式",
        targetPinyin = "kuǎnshì",
        targetTranslation = "model / desain",
        correctAnswer = "model / desain",
        audioToSpeak = "款式",
        pictureOptions = listOf(
            PictureOption("u204_s5_p2_q3_pc1_opt4", "model / desain", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u204_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u204_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u204_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s5_p2_m3_1", "款式", "kuǎnshì", "model / desain"),
            MatchPairItem("u204_s5_p2_m3_2", "型号", "xínghào", "tipe / nomor model"),
            MatchPairItem("u204_s5_p2_m3_3", "文档", "wéndàng", "dokumen / berkas digital")
        )
    ),

    Exercise(
        id = "u204_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tipe / nomor model",
        sentenceWithBlank = "型号 (________)",
        targetHanzi = "型号",
        targetPinyin = "xínghào",
        correctAnswer = "xinghao",
        keyboardKeys = listOf("x", "i", "n", "g", "h", "a", "o", "e", "u", "s", "t", "l"),
        audioToSpeak = "型号"
    ),

    Exercise(
        id = "u204_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dokumen / berkas digital",
        sentenceWithBlank = "文档 (________)",
        targetHanzi = "文档",
        targetPinyin = "wéndàng",
        correctAnswer = "wendang",
        keyboardKeys = listOf("w", "e", "n", "d", "a", "g", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "文档"
    ),

    Exercise(
        id = "u204_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "编辑 完 文档 后 记得 点击 保存",
        targetPinyin = "Biānjí wán wéndàng hòu jìde diǎnjī bǎocún",
        targetTranslation = "Setelah mengedit dokumen ingat klik simpan.",
        correctAnswer = "Setelah mengedit dokumen ingat klik simpan.",
        audioToSpeak = "编辑完文档后记得点击保存",
        options = listOf(
            "Setelah mengedit dokumen ingat klik simpan.",
            "Irama lagu ini sangat ceria dan ringan.",
            "Alur cerita film misteri ini sangat menegangkan.",
            "Dalam Mandarin setiap aksara Han biasanya satu suku kata."
        )
    ),

    Exercise(
        id = "u204_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 会议 纪要 文档 发 到 我 邮箱",
        targetPinyin = "Qǐng bǎ huìyì jìyào wéndàng fā dào wǒ yóuxiāng",
        targetTranslation = "Tolong kirim dokumen notulen rapat ke email saya.",
        correctAnswer = "Tolong kirim dokumen notulen rapat ke email saya.",
        illustrationRes = 0,
        audioToSpeak = "请把会议纪要文档发到我邮箱",
        options = listOf(
            "Tolong kirim dokumen notulen rapat ke email saya.",
            "Setelah mengedit dokumen ingat klik simpan.",
            "Proses awal merintis usaha penuh dengan jerih payah.",
            "Tim pendaki mengalami hujan deras mendadak di lereng gunung."
        )
    ),

    Exercise(
        id = "u204_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mengedit dokumen ingat klik simpan.",
        targetHanzi = "编辑 完 文档 后 记得 点击 保存",
        targetPinyin = "Biānjí wán wéndàng hòu jìde diǎnjī bǎocún",
        wordChips = listOf("保存:bǎocún", "记得:jìde", "点击:diǎnjī", "文档:wéndàng", "后:hòu", "完:wán", "编辑:Biānjí"),
        correctAnswer = "编辑,完,文档,后,记得,点击,保存",
        illustrationRes = 0,
        audioToSpeak = "编辑完文档后记得点击保存"
    ),

    Exercise(
        id = "u204_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong kirim dokumen notulen rapat ke email saya.",
        targetHanzi = "请 把 会议 纪要 文档 发 到 我 邮箱",
        targetPinyin = "Qǐng bǎ huìyì jìyào wéndàng fā dào wǒ yóuxiāng",
        wordChips = listOf("会议:huìyì", "纪要:jìyào", "我:wǒ", "文档:wéndàng", "发:fā", "请:Qǐng", "把:bǎ", "到:dào", "邮箱:yóuxiāng"),
        correctAnswer = "请,把,会议,纪要,文档,发,到,我,邮箱",
        audioToSpeak = "请把会议纪要文档发到我邮箱"
    )
)
