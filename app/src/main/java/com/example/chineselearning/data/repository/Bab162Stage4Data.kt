package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage4Part1Exercises = listOf(
    Exercise(
        id = "u162_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸去参加商务会议。",
        targetPinyin = "Bàba qù cānjiā shāngwù huìyì.",
        targetTranslation = "Ayah pergi menghadiri rapat bisnis.",
        dialogueSpeakerText = "这个产品成本很低。",
        dialogueSpeakerPinyin = "Zhège chǎnpǐn chéngběn hěn dī.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("参加:cānjiā", "去:qù", "爸爸:Bàba", "商务:shāngwù", "会议。:huìyì."),
        correctAnswer = "爸爸,去,参加,商务,会议。",
        audioToSpeak = "爸爸去参加商务会议。"
    ),
    Exercise(
        id = "u162_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个产品成本很低。",
        targetPinyin = "Zhège chǎnpǐn chéngběn hěn dī.",
        targetTranslation = "Biaya produk ini sangat rendah.",
        dialogueSpeakerText = "爸爸去参加商务会议。",
        dialogueSpeakerPinyin = "Bàba qù cānjiā shāngwù huìyì.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("成本:chéngběn", "这个:Zhège", "低。:dī.", "产品:chǎnpǐn", "很:hěn"),
        correctAnswer = "这个,产品,成本,很,低。",
        audioToSpeak = "这个产品成本很低。"
    ),
    Exercise(
        id = "u162_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸去参加商务会议。",
        targetPinyin = "Bàba qù cānjiā shāngwù huìyì.",
        targetTranslation = "Ayah pergi menghadiri rapat bisnis.",
        sentenceWithBlank = "____ 去 参加 商务 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "会议。:huìyì.", "参加:cānjiā", "去:qù"),
        correctAnswer = "爸爸,会议。",
        audioToSpeak = "爸爸去参加商务会议。"
    ),
    Exercise(
        id = "u162_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个产品成本很低。",
        targetPinyin = "Zhège chǎnpǐn chéngběn hěn dī.",
        targetTranslation = "Biaya produk ini sangat rendah.",
        sentenceWithBlank = "____ 产品 成本 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "低。:dī.", "成本:chéngběn", "产品:chǎnpǐn"),
        correctAnswer = "这个,低。",
        audioToSpeak = "这个产品成本很低。"
    ),
    Exercise(
        id = "u162_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商务",
        targetPinyin = "shāngwù",
        targetTranslation = "Urusan bisnis",
        correctAnswer = "Urusan bisnis",
        audioToSpeak = "商务",
        pictureOptions = listOf(
            PictureOption("u162_s4_p1_opt1_1", "Urusan bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u162_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u162_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u162_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u162_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交易",
        targetPinyin = "jiāoyì",
        targetTranslation = "Transaksi / berdagang",
        correctAnswer = "Transaksi / berdagang",
        audioToSpeak = "交易",
        pictureOptions = listOf(
            PictureOption("u162_s4_p1_opt2_1", "Transaksi / berdagang", "", R.drawable.art_work_office, true),
            PictureOption("u162_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u162_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u162_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u162_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成本",
        targetPinyin = "chéngběn",
        targetTranslation = "Biaya",
        correctAnswer = "Biaya",
        audioToSpeak = "成本",
        pictureOptions = listOf(
            PictureOption("u162_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u162_s4_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u162_s4_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u162_s4_p1_q3_pc1_opt4", "Biaya", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u162_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s4_p1_m3_1", "商务", "shāngwù", "Urusan bisnis"),
            MatchPairItem("u162_s4_p1_m3_2", "交易", "jiāoyì", "Transaksi / berdagang"),
            MatchPairItem("u162_s4_p1_m3_3", "成本", "chéngběn", "Biaya")
        )
    ),

    Exercise(
        id = "u162_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Urusan bisnis",
        sentenceWithBlank = "商务 (________)",
        targetHanzi = "商务",
        targetPinyin = "shāngwù",
        correctAnswer = "shangwu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "u", "e", "i", "o", "t", "l"),
        audioToSpeak = "商务"
    ),

    Exercise(
        id = "u162_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Transaksi / berdagang",
        sentenceWithBlank = "交易 (________)",
        targetHanzi = "交易",
        targetPinyin = "jiāoyì",
        correctAnswer = "jiaoyi",
        keyboardKeys = listOf("j", "i", "a", "o", "y", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "交易"
    ),

    Exercise(
        id = "u162_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 去 参加 商务 会议。",
        targetPinyin = "Bàba qù cānjiā shāngwù huìyì.",
        targetTranslation = "Ayah pergi menghadiri rapat bisnis.",
        correctAnswer = "Ayah pergi menghadiri rapat bisnis.",
        audioToSpeak = "爸爸去参加商务会议。",
        options = listOf(
            "Ayah pergi menghadiri rapat bisnis.",
            "Dia adalah rekan baik saya.",
            "Tolong beri saya tanda tangan!",
            "Pergi ke museum itu perlu reservasi terlebih dahulu."
        )
    ),

    Exercise(
        id = "u162_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 产品 成本 很 低。",
        targetPinyin = "Zhège chǎnpǐn chéngběn hěn dī.",
        targetTranslation = "Biaya produk ini sangat rendah.",
        correctAnswer = "Biaya produk ini sangat rendah.",
        illustrationRes = 0,
        audioToSpeak = "这个产品成本很低。",
        options = listOf(
            "Biaya produk ini sangat rendah.",
            "Perusahaan ingin menurunkan biaya produksi.",
            "Ini adalah rencana jangka pendek.",
            "Dia menekuni bidang pendidikan."
        )
    ),

    Exercise(
        id = "u162_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah pergi menghadiri rapat bisnis.",
        targetHanzi = "爸爸 去 参加 商务 会议。",
        targetPinyin = "Bàba qù cānjiā shāngwù huìyì.",
        wordChips = listOf("参加:cānjiā", "去:qù", "爸爸:Bàba", "商务:shāngwù", "会议。:huìyì."),
        correctAnswer = "爸爸,去,参加,商务,会议。",
        illustrationRes = 0,
        audioToSpeak = "爸爸去参加商务会议。"
    ),

    Exercise(
        id = "u162_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biaya produk ini sangat rendah.",
        targetHanzi = "这个 产品 成本 很 低。",
        targetPinyin = "Zhège chǎnpǐn chéngběn hěn dī.",
        wordChips = listOf("成本:chéngběn", "这个:Zhège", "低。:dī.", "产品:chǎnpǐn", "很:hěn"),
        correctAnswer = "这个,产品,成本,很,低。",
        audioToSpeak = "这个产品成本很低。"
    )
)

val bab162Stage4Part2Exercises = listOf(
    Exercise(
        id = "u162_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交易",
        targetPinyin = "jiāoyì",
        targetTranslation = "Transaksi / berdagang",
        correctAnswer = "Transaksi / berdagang",
        audioToSpeak = "交易",
        pictureOptions = listOf(
            PictureOption("u162_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u162_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u162_s4_p2_opt1_1", "Transaksi / berdagang", "", R.drawable.art_work_office, true),
            PictureOption("u162_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u162_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成本",
        targetPinyin = "chéngběn",
        targetTranslation = "Biaya",
        correctAnswer = "Biaya",
        audioToSpeak = "成本",
        pictureOptions = listOf(
            PictureOption("u162_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u162_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u162_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u162_s4_p2_opt2_1", "Biaya", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u162_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商务",
        targetPinyin = "shāngwù",
        targetTranslation = "Urusan bisnis",
        correctAnswer = "Urusan bisnis",
        audioToSpeak = "商务",
        pictureOptions = listOf(
            PictureOption("u162_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u162_s4_p2_q3_pc1_opt2", "Urusan bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u162_s4_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u162_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u162_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s4_p2_m3_1", "商务", "shāngwù", "Urusan bisnis"),
            MatchPairItem("u162_s4_p2_m3_2", "交易", "jiāoyì", "Transaksi / berdagang"),
            MatchPairItem("u162_s4_p2_m3_3", "成本", "chéngběn", "Biaya")
        )
    ),

    Exercise(
        id = "u162_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Transaksi / berdagang",
        sentenceWithBlank = "交易 (________)",
        targetHanzi = "交易",
        targetPinyin = "jiāoyì",
        correctAnswer = "jiaoyi",
        keyboardKeys = listOf("j", "i", "a", "o", "y", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "交易"
    ),

    Exercise(
        id = "u162_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biaya",
        sentenceWithBlank = "成本 (________)",
        targetHanzi = "成本",
        targetPinyin = "chéngběn",
        correctAnswer = "chengben",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "b", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "成本"
    ),

    Exercise(
        id = "u162_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 笔 交易 非常 成功。",
        targetPinyin = "Zhè bǐ jiāoyì fēicháng chénggōng.",
        targetTranslation = "Transaksi ini sangat berhasil.",
        correctAnswer = "Transaksi ini sangat berhasil.",
        audioToSpeak = "这笔交易非常成功。",
        options = listOf(
            "Transaksi ini sangat berhasil.",
            "Tolong beri saya tanda tangan!",
            "Pergi ke museum itu perlu reservasi terlebih dahulu.",
            "Ayah pergi menghadiri rapat bisnis."
        )
    ),

    Exercise(
        id = "u162_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 想 降低 生产 成本。",
        targetPinyin = "Gōngsī xiǎng jiàngdī shēngchǎn chéngběn.",
        targetTranslation = "Perusahaan ingin menurunkan biaya produksi.",
        correctAnswer = "Perusahaan ingin menurunkan biaya produksi.",
        illustrationRes = 0,
        audioToSpeak = "公司想降低生产成本。",
        options = listOf(
            "Perusahaan ingin menurunkan biaya produksi.",
            "Ini adalah rencana jangka pendek.",
            "Dia menekuni bidang pendidikan.",
            "Melakukan sesuatu harus punya rencana jangka panjang."
        )
    ),

    Exercise(
        id = "u162_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Transaksi ini sangat berhasil.",
        targetHanzi = "这 笔 交易 非常 成功。",
        targetPinyin = "Zhè bǐ jiāoyì fēicháng chénggōng.",
        wordChips = listOf("成功。:chénggōng.", "这:Zhè", "笔:bǐ", "非常:fēicháng", "交易:jiāoyì"),
        correctAnswer = "这,笔,交易,非常,成功。",
        illustrationRes = 0,
        audioToSpeak = "这笔交易非常成功。"
    ),

    Exercise(
        id = "u162_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan ingin menurunkan biaya produksi.",
        targetHanzi = "公司 想 降低 生产 成本。",
        targetPinyin = "Gōngsī xiǎng jiàngdī shēngchǎn chéngběn.",
        wordChips = listOf("想:xiǎng", "生产:shēngchǎn", "公司:Gōngsī", "成本。:chéngběn.", "降低:jiàngdī"),
        correctAnswer = "公司,想,降低,生产,成本。",
        audioToSpeak = "公司想降低生产成本。"
    )
)
