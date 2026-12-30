package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage2Part1Exercises = listOf(
    Exercise(
        id = "u160_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里出售火车票。",
        targetPinyin = "Zhèlǐ chūshòu huǒchēpiào.",
        targetTranslation = "Di sini menjual tiket kereta api.",
        dialogueSpeakerText = "今年销量很高。",
        dialogueSpeakerPinyin = "Jīnnián xiāoliàng hěn gāo.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("火车票。:huǒchēpiào.", "出售:chūshòu", "这里:Zhèlǐ"),
        correctAnswer = "这里,出售,火车票。",
        audioToSpeak = "这里出售火车票。"
    ),
    Exercise(
        id = "u160_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年销量很高。",
        targetPinyin = "Jīnnián xiāoliàng hěn gāo.",
        targetTranslation = "Volume penjualan tahun ini sangat tinggi.",
        dialogueSpeakerText = "这里出售火车票。",
        dialogueSpeakerPinyin = "Zhèlǐ chūshòu huǒchēpiào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("高。:gāo.", "今年:Jīnnián", "很:hěn", "销量:xiāoliàng"),
        correctAnswer = "今年,销量,很,高。",
        audioToSpeak = "今年销量很高。"
    ),
    Exercise(
        id = "u160_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里出售火车票。",
        targetPinyin = "Zhèlǐ chūshòu huǒchēpiào.",
        targetTranslation = "Di sini menjual tiket kereta api.",
        sentenceWithBlank = "____ 出售 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "火车票。:huǒchēpiào.", "出售:chūshòu", "高。:gāo."),
        correctAnswer = "这里,火车票。",
        audioToSpeak = "这里出售火车票。"
    ),
    Exercise(
        id = "u160_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年销量很高。",
        targetPinyin = "Jīnnián xiāoliàng hěn gāo.",
        targetTranslation = "Volume penjualan tahun ini sangat tinggi.",
        sentenceWithBlank = "____ 销量 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "高。:gāo.", "很:hěn", "销量:xiāoliàng"),
        correctAnswer = "今年,高。",
        audioToSpeak = "今年销量很高。"
    ),
    Exercise(
        id = "u160_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出售",
        targetPinyin = "chūshòu",
        targetTranslation = "Menjual",
        correctAnswer = "Menjual",
        audioToSpeak = "出售",
        pictureOptions = listOf(
            PictureOption("u160_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u160_s2_p1_opt1_1", "Menjual", "", R.drawable.art_pos_out, true),
            PictureOption("u160_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u160_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u160_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "销售",
        targetPinyin = "xiāoshòu",
        targetTranslation = "Pemasaran / menjual",
        correctAnswer = "Pemasaran / menjual",
        audioToSpeak = "销售",
        pictureOptions = listOf(
            PictureOption("u160_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u160_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u160_s2_p1_opt2_1", "Pemasaran / menjual", "", R.drawable.art_eval_trophy, true),
            PictureOption("u160_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u160_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "销量",
        targetPinyin = "xiāoliàng",
        targetTranslation = "Volume penjualan",
        correctAnswer = "Volume penjualan",
        audioToSpeak = "销量",
        pictureOptions = listOf(
            PictureOption("u160_s2_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u160_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u160_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u160_s2_p1_q3_pc1_opt1", "Volume penjualan", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u160_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s2_p1_m3_1", "出售", "chūshòu", "Menjual"),
            MatchPairItem("u160_s2_p1_m3_2", "销售", "xiāoshòu", "Pemasaran / menjual"),
            MatchPairItem("u160_s2_p1_m3_3", "销量", "xiāoliàng", "Volume penjualan")
        )
    ),

    Exercise(
        id = "u160_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjual",
        sentenceWithBlank = "出售 (________)",
        targetHanzi = "出售",
        targetPinyin = "chūshòu",
        correctAnswer = "chushou",
        keyboardKeys = listOf("c", "h", "u", "s", "o", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "出售"
    ),

    Exercise(
        id = "u160_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemasaran / menjual",
        sentenceWithBlank = "销售 (________)",
        targetHanzi = "销售",
        targetPinyin = "xiāoshòu",
        correctAnswer = "xiaoshou",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "u", "e", "n", "g", "t", "l"),
        audioToSpeak = "销售"
    ),

    Exercise(
        id = "u160_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 出售 火车票。",
        targetPinyin = "Zhèlǐ chūshòu huǒchēpiào.",
        targetTranslation = "Di sini menjual tiket kereta api.",
        correctAnswer = "Di sini menjual tiket kereta api.",
        audioToSpeak = "这里出售火车票。",
        options = listOf(
            "Di sini menjual tiket kereta api.",
            "Kakak laki-laki bekerja di bagian penjualan di perusahaan.",
            "Volume penjualan buku ini sangat bagus.",
            "Supermarket hari ini sedang promo."
        )
    ),

    Exercise(
        id = "u160_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 销量 很 高。",
        targetPinyin = "Jīnnián xiāoliàng hěn gāo.",
        targetTranslation = "Volume penjualan tahun ini sangat tinggi.",
        correctAnswer = "Volume penjualan tahun ini sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "今年销量很高。",
        options = listOf(
            "Volume penjualan tahun ini sangat tinggi.",
            "Saya merekomendasikan buku ini.",
            "Tolong rekomendasikan tempat yang bagus untuk saya.",
            "Perusahaan sedang gencar mempromosikan produk baru."
        )
    ),

    Exercise(
        id = "u160_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini menjual tiket kereta api.",
        targetHanzi = "这里 出售 火车票。",
        targetPinyin = "Zhèlǐ chūshòu huǒchēpiào.",
        wordChips = listOf("火车票。:huǒchēpiào.", "出售:chūshòu", "这里:Zhèlǐ"),
        correctAnswer = "这里,出售,火车票。",
        illustrationRes = 0,
        audioToSpeak = "这里出售火车票。"
    ),

    Exercise(
        id = "u160_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Volume penjualan tahun ini sangat tinggi.",
        targetHanzi = "今年 销量 很 高。",
        targetPinyin = "Jīnnián xiāoliàng hěn gāo.",
        wordChips = listOf("高。:gāo.", "今年:Jīnnián", "很:hěn", "销量:xiāoliàng"),
        correctAnswer = "今年,销量,很,高。",
        audioToSpeak = "今年销量很高。"
    )
)

val bab160Stage2Part2Exercises = listOf(
    Exercise(
        id = "u160_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "销售",
        targetPinyin = "xiāoshòu",
        targetTranslation = "Pemasaran / menjual",
        correctAnswer = "Pemasaran / menjual",
        audioToSpeak = "销售",
        pictureOptions = listOf(
            PictureOption("u160_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u160_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u160_s2_p2_opt1_1", "Pemasaran / menjual", "", R.drawable.art_eval_trophy, true),
            PictureOption("u160_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u160_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "销量",
        targetPinyin = "xiāoliàng",
        targetTranslation = "Volume penjualan",
        correctAnswer = "Volume penjualan",
        audioToSpeak = "销量",
        pictureOptions = listOf(
            PictureOption("u160_s2_p2_opt2_1", "Volume penjualan", "", R.drawable.art_body_height, true),
            PictureOption("u160_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u160_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u160_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u160_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出售",
        targetPinyin = "chūshòu",
        targetTranslation = "Menjual",
        correctAnswer = "Menjual",
        audioToSpeak = "出售",
        pictureOptions = listOf(
            PictureOption("u160_s2_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u160_s2_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u160_s2_p2_q3_pc1_opt2", "Menjual", "", R.drawable.art_pos_out, true),
            PictureOption("u160_s2_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u160_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s2_p2_m3_1", "出售", "chūshòu", "Menjual"),
            MatchPairItem("u160_s2_p2_m3_2", "销售", "xiāoshòu", "Pemasaran / menjual"),
            MatchPairItem("u160_s2_p2_m3_3", "销量", "xiāoliàng", "Volume penjualan")
        )
    ),

    Exercise(
        id = "u160_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemasaran / menjual",
        sentenceWithBlank = "销售 (________)",
        targetHanzi = "销售",
        targetPinyin = "xiāoshòu",
        correctAnswer = "xiaoshou",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "u", "e", "n", "g", "t", "l"),
        audioToSpeak = "销售"
    ),

    Exercise(
        id = "u160_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Volume penjualan",
        sentenceWithBlank = "销量 (________)",
        targetHanzi = "销量",
        targetPinyin = "xiāoliàng",
        correctAnswer = "xiaoliang",
        keyboardKeys = listOf("x", "i", "a", "o", "l", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "销量"
    ),

    Exercise(
        id = "u160_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 在 公司 做 销售 工作。",
        targetPinyin = "Gēge zài gōngsī zuò xiāoshòu gōngzuò.",
        targetTranslation = "Kakak laki-laki bekerja di bagian penjualan di perusahaan.",
        correctAnswer = "Kakak laki-laki bekerja di bagian penjualan di perusahaan.",
        audioToSpeak = "哥哥在公司做销售工作。",
        options = listOf(
            "Kakak laki-laki bekerja di bagian penjualan di perusahaan.",
            "Volume penjualan buku ini sangat bagus.",
            "Supermarket hari ini sedang promo.",
            "Saya merekomendasikan buku ini."
        )
    ),

    Exercise(
        id = "u160_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本 书 的 销量 非常 好。",
        targetPinyin = "Zhèběn shū de xiāoliàng fēicháng hǎo.",
        targetTranslation = "Volume penjualan buku ini sangat bagus.",
        correctAnswer = "Volume penjualan buku ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这本书的销量非常好。",
        options = listOf(
            "Volume penjualan buku ini sangat bagus.",
            "Tolong rekomendasikan tempat yang bagus untuk saya.",
            "Perusahaan sedang gencar mempromosikan produk baru.",
            "Saya suka merek ini."
        )
    ),

    Exercise(
        id = "u160_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki bekerja di bagian penjualan di perusahaan.",
        targetHanzi = "哥哥 在 公司 做 销售 工作。",
        targetPinyin = "Gēge zài gōngsī zuò xiāoshòu gōngzuò.",
        wordChips = listOf("哥哥:Gēge", "在:zài", "公司:gōngsī", "工作。:gōngzuò.", "做:zuò", "销售:xiāoshòu"),
        correctAnswer = "哥哥,在,公司,做,销售,工作。",
        illustrationRes = 0,
        audioToSpeak = "哥哥在公司做销售工作。"
    ),

    Exercise(
        id = "u160_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Volume penjualan buku ini sangat bagus.",
        targetHanzi = "这本 书 的 销量 非常 好。",
        targetPinyin = "Zhèběn shū de xiāoliàng fēicháng hǎo.",
        wordChips = listOf("的:de", "销量:xiāoliàng", "非常:fēicháng", "这本:Zhèběn", "书:shū", "好。:hǎo."),
        correctAnswer = "这本,书,的,销量,非常,好。",
        audioToSpeak = "这本书的销量非常好。"
    )
)
