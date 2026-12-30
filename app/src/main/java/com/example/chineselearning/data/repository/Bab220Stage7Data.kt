package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab220Stage7Part1Exercises = listOf(
    Exercise(
        id = "u220_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "刚摘下来的新鲜黄瓜咬起来又甜又脆",
        targetPinyin = "Gāng zhāi xiàlái de xīnxiān huángguā yǎo qǐlái yòu tián yòu cuì",
        targetTranslation = "Timun segar yang baru dipetik rasanya manis dan renyah.",
        dialogueSpeakerText = "你想出的这个解决办法真是太妙了",
        dialogueSpeakerPinyin = "Nǐ xiǎng chū de zhège jiějué bànfǎ zhēnshì tài miào le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("又:yòu", "脆:cuì", "又:yòu", "起来:qǐlái", "的:de", "下来:xiàlái", "新鲜:xīnxiān", "咬:yǎo", "黄瓜:huángguā", "摘:zhāi", "甜:tián", "刚:Gāng"),
        correctAnswer = "刚,摘,下来,的,新鲜,黄瓜,咬,起来,又,甜,又,脆",
        audioToSpeak = "刚摘下来的新鲜黄瓜咬起来又甜又脆"
    ),
    Exercise(
        id = "u220_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你想出的这个解决办法真是太妙了",
        targetPinyin = "Nǐ xiǎng chū de zhège jiějué bànfǎ zhēnshì tài miào le",
        targetTranslation = "Solusi yang kamu pikirkan ini sungguh luar biasa cerdik.",
        dialogueSpeakerText = "刚摘下来的新鲜黄瓜咬起来又甜又脆",
        dialogueSpeakerPinyin = "Gāng zhāi xiàlái de xīnxiān huángguā yǎo qǐlái yòu tián yòu cuì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("办法:bànfǎ", "真是:zhēnshì", "这个:zhège", "了:le", "你:Nǐ", "想:xiǎng", "太:tài", "妙:miào", "的:de", "解决:jiějué", "出:chū"),
        correctAnswer = "你,想,出,的,这个,解决,办法,真是,太,妙,了",
        audioToSpeak = "你想出的这个解决办法真是太妙了"
    ),
    Exercise(
        id = "u220_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "刚摘下来的新鲜黄瓜咬起来又甜又脆",
        targetPinyin = "Gāng zhāi xiàlái de xīnxiān huángguā yǎo qǐlái yòu tián yòu cuì",
        targetTranslation = "Timun segar yang baru dipetik rasanya manis dan renyah.",
        sentenceWithBlank = "____ 摘 下来 的 新鲜 黄瓜 咬 起来 又 甜 又 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("刚:Gāng", "脆:cuì", "又:yòu", "起来:qǐlái"),
        correctAnswer = "刚,脆",
        audioToSpeak = "刚摘下来的新鲜黄瓜咬起来又甜又脆"
    ),
    Exercise(
        id = "u220_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你想出的这个解决办法真是太妙了",
        targetPinyin = "Nǐ xiǎng chū de zhège jiějué bànfǎ zhēnshì tài miào le",
        targetTranslation = "Solusi yang kamu pikirkan ini sungguh luar biasa cerdik.",
        sentenceWithBlank = "____ 想 出 的 这个 解决 办法 真是 太 妙 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了:le", "办法:bànfǎ", "真是:zhēnshì"),
        correctAnswer = "你,了",
        audioToSpeak = "你想出的这个解决办法真是太妙了"
    ),
    Exercise(
        id = "u220_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脆",
        targetPinyin = "cuì",
        targetTranslation = "renyah / garing / nyaring",
        correctAnswer = "renyah / garing / nyaring",
        audioToSpeak = "脆",
        pictureOptions = listOf(
            PictureOption("u220_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u220_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u220_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u220_s7_p1_opt1_1", "renyah / garing / nyaring", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u220_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妙",
        targetPinyin = "miào",
        targetTranslation = "cerdik / luar biasa bagus",
        correctAnswer = "cerdik / luar biasa bagus",
        audioToSpeak = "妙",
        pictureOptions = listOf(
            PictureOption("u220_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u220_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u220_s7_p1_opt2_1", "cerdik / luar biasa bagus", "", R.drawable.art_expr_wow, true),
            PictureOption("u220_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u220_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s7_p1_m3_1", "脆", "cuì", "renyah / garing / nyaring"),
            MatchPairItem("u220_s7_p1_m3_2", "妙", "miào", "cerdik / luar biasa bagus")
        )
    ),

    Exercise(
        id = "u220_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "renyah / garing / nyaring",
        sentenceWithBlank = "脆 (________)",
        targetHanzi = "脆",
        targetPinyin = "cuì",
        correctAnswer = "cui",
        keyboardKeys = listOf("c", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "脆"
    ),

    Exercise(
        id = "u220_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerdik / luar biasa bagus",
        sentenceWithBlank = "妙 (________)",
        targetHanzi = "妙",
        targetPinyin = "miào",
        correctAnswer = "miao",
        keyboardKeys = listOf("m", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "妙"
    ),

    Exercise(
        id = "u220_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 摘 下来 的 新鲜 黄瓜 咬 起来 又 甜 又 脆",
        targetPinyin = "Gāng zhāi xiàlái de xīnxiān huángguā yǎo qǐlái yòu tián yòu cuì",
        targetTranslation = "Timun segar yang baru dipetik rasanya manis dan renyah.",
        correctAnswer = "Timun segar yang baru dipetik rasanya manis dan renyah.",
        audioToSpeak = "刚摘下来的新鲜黄瓜咬起来又甜又脆",
        options = listOf(
            "Timun segar yang baru dipetik rasanya manis dan renyah.",
            "Petunjuk ini sangat membantu memecahkan teka-teki.",
            "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
            "Asal ada waktu luang saya suka membaca beberapa halaman buku."
        )
    ),

    Exercise(
        id = "u220_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 想 出 的 这个 解决 办法 真是 太 妙 了",
        targetPinyin = "Nǐ xiǎng chū de zhège jiějué bànfǎ zhēnshì tài miào le",
        targetTranslation = "Solusi yang kamu pikirkan ini sungguh luar biasa cerdik.",
        correctAnswer = "Solusi yang kamu pikirkan ini sungguh luar biasa cerdik.",
        illustrationRes = 0,
        audioToSpeak = "你想出的这个解决办法真是太妙了",
        options = listOf(
            "Solusi yang kamu pikirkan ini sungguh luar biasa cerdik.",
            "Toko-toko kecil perorangan di jalanan menambah semarak kota.",
            "Timun segar yang baru dipetik rasanya manis dan renyah.",
            "Kentang goreng ini warnanya keemasan dan teksturnya sangat renyah."
        )
    ),

    Exercise(
        id = "u220_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Timun segar yang baru dipetik rasanya manis dan renyah.",
        targetHanzi = "刚 摘 下来 的 新鲜 黄瓜 咬 起来 又 甜 又 脆",
        targetPinyin = "Gāng zhāi xiàlái de xīnxiān huángguā yǎo qǐlái yòu tián yòu cuì",
        wordChips = listOf("又:yòu", "脆:cuì", "又:yòu", "起来:qǐlái", "的:de", "下来:xiàlái", "新鲜:xīnxiān", "咬:yǎo", "黄瓜:huángguā", "摘:zhāi", "甜:tián", "刚:Gāng"),
        correctAnswer = "刚,摘,下来,的,新鲜,黄瓜,咬,起来,又,甜,又,脆",
        illustrationRes = 0,
        audioToSpeak = "刚摘下来的新鲜黄瓜咬起来又甜又脆"
    ),

    Exercise(
        id = "u220_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Solusi yang kamu pikirkan ini sungguh luar biasa cerdik.",
        targetHanzi = "你 想 出 的 这个 解决 办法 真是 太 妙 了",
        targetPinyin = "Nǐ xiǎng chū de zhège jiějué bànfǎ zhēnshì tài miào le",
        wordChips = listOf("办法:bànfǎ", "真是:zhēnshì", "这个:zhège", "了:le", "你:Nǐ", "想:xiǎng", "太:tài", "妙:miào", "的:de", "解决:jiějué", "出:chū"),
        correctAnswer = "你,想,出,的,这个,解决,办法,真是,太,妙,了",
        audioToSpeak = "你想出的这个解决办法真是太妙了"
    )
)

val bab220Stage7Part2Exercises = listOf(
    Exercise(
        id = "u220_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妙",
        targetPinyin = "miào",
        targetTranslation = "cerdik / luar biasa bagus",
        correctAnswer = "cerdik / luar biasa bagus",
        audioToSpeak = "妙",
        pictureOptions = listOf(
            PictureOption("u220_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u220_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u220_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u220_s7_p2_opt1_1", "cerdik / luar biasa bagus", "", R.drawable.art_expr_wow, true)
        )
    ),

    Exercise(
        id = "u220_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脆",
        targetPinyin = "cuì",
        targetTranslation = "renyah / garing / nyaring",
        correctAnswer = "renyah / garing / nyaring",
        audioToSpeak = "脆",
        pictureOptions = listOf(
            PictureOption("u220_s7_p2_q2_pc1_opt3", "renyah / garing / nyaring", "", R.drawable.art_mod_wrong, true),
            PictureOption("u220_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u220_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u220_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u220_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s7_p2_m2_1", "脆", "cuì", "renyah / garing / nyaring"),
            MatchPairItem("u220_s7_p2_m2_2", "妙", "miào", "cerdik / luar biasa bagus")
        )
    ),

    Exercise(
        id = "u220_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerdik / luar biasa bagus",
        sentenceWithBlank = "妙 (________)",
        targetHanzi = "妙",
        targetPinyin = "miào",
        correctAnswer = "miao",
        keyboardKeys = listOf("m", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "妙"
    ),

    Exercise(
        id = "u220_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 盘 炸 薯条 外表 金黄 口感 很 脆",
        targetPinyin = "Zhè pán zhá shǔtiáo wàibiǎo jīnhuáng kǒugǎn hěn cuì",
        targetTranslation = "Kentang goreng ini warnanya keemasan dan teksturnya sangat renyah.",
        correctAnswer = "Kentang goreng ini warnanya keemasan dan teksturnya sangat renyah.",
        audioToSpeak = "这盘炸薯条外表金黄口感很脆",
        options = listOf(
            "Kentang goreng ini warnanya keemasan dan teksturnya sangat renyah.",
            "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
            "Asal ada waktu luang saya suka membaca beberapa halaman buku.",
            "Paket yang dipesan pagi hari tiba sore itu juga."
        )
    ),

    Exercise(
        id = "u220_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 首 诗 的 结尾 用词 非常 妙",
        targetPinyin = "Zhè shǒu shī de jiéwěi yòngcí fēicháng miào",
        targetTranslation = "Pilihan kata di akhir puisi ini sangat indah.",
        correctAnswer = "Pilihan kata di akhir puisi ini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这首诗的结尾用词非常妙",
        options = listOf(
            "Pilihan kata di akhir puisi ini sangat indah.",
            "Timun segar yang baru dipetik rasanya manis dan renyah.",
            "Solusi yang kamu pikirkan ini sungguh luar biasa cerdik.",
            "Kentang goreng ini warnanya keemasan dan teksturnya sangat renyah."
        )
    ),

    Exercise(
        id = "u220_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kentang goreng ini warnanya keemasan dan teksturnya sangat renyah.",
        targetHanzi = "这 盘 炸 薯条 外表 金黄 口感 很 脆",
        targetPinyin = "Zhè pán zhá shǔtiáo wàibiǎo jīnhuáng kǒugǎn hěn cuì",
        wordChips = listOf("很:hěn", "外表:wàibiǎo", "盘:pán", "口感:kǒugǎn", "金黄:jīnhuáng", "这:Zhè", "脆:cuì", "薯条:shǔtiáo", "炸:zhá"),
        correctAnswer = "这,盘,炸,薯条,外表,金黄,口感,很,脆",
        illustrationRes = 0,
        audioToSpeak = "这盘炸薯条外表金黄口感很脆"
    ),

    Exercise(
        id = "u220_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pilihan kata di akhir puisi ini sangat indah.",
        targetHanzi = "这 首 诗 的 结尾 用词 非常 妙",
        targetPinyin = "Zhè shǒu shī de jiéwěi yòngcí fēicháng miào",
        wordChips = listOf("的:de", "用词:yòngcí", "首:shǒu", "妙:miào", "诗:shī", "这:Zhè", "结尾:jiéwěi", "非常:fēicháng"),
        correctAnswer = "这,首,诗,的,结尾,用词,非常,妙",
        audioToSpeak = "这首诗的结尾用词非常妙"
    )
)
