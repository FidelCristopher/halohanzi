package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab218Stage3Part1Exercises = listOf(
    Exercise(
        id = "u218_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "电商平台帮助当地农产品销往全国",
        targetPinyin = "Diànshāng píngtái bāngzhù dāngdì nóngchǎnpǐn xiāowǎng quánguó",
        targetTranslation = "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
        dialogueSpeakerText = "这套家具是用环保优质木材打造的",
        dialogueSpeakerPinyin = "Zhè tào jiājù shì yòng huánbǎo yōuzhì mùcái dǎzào de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("帮助:bāngzhù", "全国:quánguó", "当地:dāngdì", "电商:Diànshāng", "销往:xiāowǎng", "农产品:nóngchǎnpǐn", "平台:píngtái"),
        correctAnswer = "电商,平台,帮助,当地,农产品,销往,全国",
        audioToSpeak = "电商平台帮助当地农产品销往全国"
    ),
    Exercise(
        id = "u218_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这套家具是用环保优质木材打造的",
        targetPinyin = "Zhè tào jiājù shì yòng huánbǎo yōuzhì mùcái dǎzào de",
        targetTranslation = "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
        dialogueSpeakerText = "电商平台帮助当地农产品销往全国",
        dialogueSpeakerPinyin = "Diànshāng píngtái bāngzhù dāngdì nóngchǎnpǐn xiāowǎng quánguó",
        dialogueBlankIsFirst = false,
        wordChips = listOf("打造:dǎzào", "是:shì", "这:Zhè", "的:de", "木材:mùcái", "优质:yōuzhì", "环保:huánbǎo", "套:tào", "用:yòng", "家具:jiājù"),
        correctAnswer = "这,套,家具,是,用,环保,优质,木材,打造,的",
        audioToSpeak = "这套家具是用环保优质木材打造的"
    ),
    Exercise(
        id = "u218_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "电商平台帮助当地农产品销往全国",
        targetPinyin = "Diànshāng píngtái bāngzhù dāngdì nóngchǎnpǐn xiāowǎng quánguó",
        targetTranslation = "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
        sentenceWithBlank = "____ 平台 帮助 当地 农产品 销往 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("电商:Diànshāng", "全国:quánguó", "帮助:bāngzhù", "当地:dāngdì"),
        correctAnswer = "电商,全国",
        audioToSpeak = "电商平台帮助当地农产品销往全国"
    ),
    Exercise(
        id = "u218_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这套家具是用环保优质木材打造的",
        targetPinyin = "Zhè tào jiājù shì yòng huánbǎo yōuzhì mùcái dǎzào de",
        targetTranslation = "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
        sentenceWithBlank = "____ 套 家具 是 用 环保 优质 木材 打造 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "的:de", "打造:dǎzào", "是:shì"),
        correctAnswer = "这,的",
        audioToSpeak = "这套家具是用环保优质木材打造的"
    ),
    Exercise(
        id = "u218_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农产品",
        targetPinyin = "nóngchǎnpǐn",
        targetTranslation = "produk pertanian",
        correctAnswer = "produk pertanian",
        audioToSpeak = "农产品",
        pictureOptions = listOf(
            PictureOption("u218_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u218_s3_p1_opt1_1", "produk pertanian", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u218_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u218_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "木材",
        targetPinyin = "mùcái",
        targetTranslation = "kayu (bahan bangunan)",
        correctAnswer = "kayu (bahan bangunan)",
        audioToSpeak = "木材",
        pictureOptions = listOf(
            PictureOption("u218_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u218_s3_p1_opt2_1", "kayu (bahan bangunan)", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u218_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u218_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梅花",
        targetPinyin = "méihuā",
        targetTranslation = "bunga plum (Meihua)",
        correctAnswer = "bunga plum (Meihua)",
        audioToSpeak = "梅花",
        pictureOptions = listOf(
            PictureOption("u218_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u218_s3_p1_q3_pc1_opt4", "bunga plum (Meihua)", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u218_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s3_p1_m3_1", "农产品", "nóngchǎnpǐn", "produk pertanian"),
            MatchPairItem("u218_s3_p1_m3_2", "木材", "mùcái", "kayu (bahan bangunan)"),
            MatchPairItem("u218_s3_p1_m3_3", "梅花", "méihuā", "bunga plum (Meihua)")
        )
    ),

    Exercise(
        id = "u218_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "produk pertanian",
        sentenceWithBlank = "农产品 (________)",
        targetHanzi = "农产品",
        targetPinyin = "nóngchǎnpǐn",
        correctAnswer = "nongchanpin",
        keyboardKeys = listOf("n", "o", "g", "c", "h", "a", "p", "i", "e", "u", "s", "t"),
        audioToSpeak = "农产品"
    ),

    Exercise(
        id = "u218_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kayu (bahan bangunan)",
        sentenceWithBlank = "木材 (________)",
        targetHanzi = "木材",
        targetPinyin = "mùcái",
        correctAnswer = "mucai",
        keyboardKeys = listOf("m", "u", "c", "a", "i", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "木材"
    ),

    Exercise(
        id = "u218_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电商 平台 帮助 当地 农产品 销往 全国",
        targetPinyin = "Diànshāng píngtái bāngzhù dāngdì nóngchǎnpǐn xiāowǎng quánguó",
        targetTranslation = "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
        correctAnswer = "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
        audioToSpeak = "电商平台帮助当地农产品销往全国",
        options = listOf(
            "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
            "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
            "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
            "Di musim dingin yang membeku bunga plum tetap mekar gagah."
        )
    ),

    Exercise(
        id = "u218_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 套 家具 是 用 环保 优质 木材 打造 的",
        targetPinyin = "Zhè tào jiājù shì yòng huánbǎo yōuzhì mùcái dǎzào de",
        targetTranslation = "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
        correctAnswer = "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "这套家具是用环保优质木材打造的",
        options = listOf(
            "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
            "Saya menyimpan resep praktis ini di ponsel.",
            "Koperasi setiap musim gugur datang membeli apel segar langsung.",
            "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu."
        )
    ),

    Exercise(
        id = "u218_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
        targetHanzi = "电商 平台 帮助 当地 农产品 销往 全国",
        targetPinyin = "Diànshāng píngtái bāngzhù dāngdì nóngchǎnpǐn xiāowǎng quánguó",
        wordChips = listOf("帮助:bāngzhù", "全国:quánguó", "当地:dāngdì", "电商:Diànshāng", "销往:xiāowǎng", "农产品:nóngchǎnpǐn", "平台:píngtái"),
        correctAnswer = "电商,平台,帮助,当地,农产品,销往,全国",
        illustrationRes = 0,
        audioToSpeak = "电商平台帮助当地农产品销往全国"
    ),

    Exercise(
        id = "u218_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
        targetHanzi = "这 套 家具 是 用 环保 优质 木材 打造 的",
        targetPinyin = "Zhè tào jiājù shì yòng huánbǎo yōuzhì mùcái dǎzào de",
        wordChips = listOf("打造:dǎzào", "是:shì", "这:Zhè", "的:de", "木材:mùcái", "优质:yōuzhì", "环保:huánbǎo", "套:tào", "用:yòng", "家具:jiājù"),
        correctAnswer = "这,套,家具,是,用,环保,优质,木材,打造,的",
        audioToSpeak = "这套家具是用环保优质木材打造的"
    )
)

val bab218Stage3Part2Exercises = listOf(
    Exercise(
        id = "u218_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "木材",
        targetPinyin = "mùcái",
        targetTranslation = "kayu (bahan bangunan)",
        correctAnswer = "kayu (bahan bangunan)",
        audioToSpeak = "木材",
        pictureOptions = listOf(
            PictureOption("u218_s3_p2_opt1_1", "kayu (bahan bangunan)", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u218_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u218_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u218_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梅花",
        targetPinyin = "méihuā",
        targetTranslation = "bunga plum (Meihua)",
        correctAnswer = "bunga plum (Meihua)",
        audioToSpeak = "梅花",
        pictureOptions = listOf(
            PictureOption("u218_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u218_s3_p2_opt2_1", "bunga plum (Meihua)", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s3_p2_opt2_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u218_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农产品",
        targetPinyin = "nóngchǎnpǐn",
        targetTranslation = "produk pertanian",
        correctAnswer = "produk pertanian",
        audioToSpeak = "农产品",
        pictureOptions = listOf(
            PictureOption("u218_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u218_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u218_s3_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u218_s3_p2_q3_pc1_opt2", "produk pertanian", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u218_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s3_p2_m3_1", "农产品", "nóngchǎnpǐn", "produk pertanian"),
            MatchPairItem("u218_s3_p2_m3_2", "木材", "mùcái", "kayu (bahan bangunan)"),
            MatchPairItem("u218_s3_p2_m3_3", "梅花", "méihuā", "bunga plum (Meihua)")
        )
    ),

    Exercise(
        id = "u218_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kayu (bahan bangunan)",
        sentenceWithBlank = "木材 (________)",
        targetHanzi = "木材",
        targetPinyin = "mùcái",
        correctAnswer = "mucai",
        keyboardKeys = listOf("m", "u", "c", "a", "i", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "木材"
    ),

    Exercise(
        id = "u218_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga plum (Meihua)",
        sentenceWithBlank = "梅花 (________)",
        targetHanzi = "梅花",
        targetPinyin = "méihuā",
        correctAnswer = "meihua",
        keyboardKeys = listOf("m", "e", "i", "h", "u", "a", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "梅花"
    ),

    Exercise(
        id = "u218_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "寒冷 的 冬天 里 梅花 依然 傲然 绽放",
        targetPinyin = "Hánlěng de dōngtiān lǐ méihuā yīrán àorán zhànfàng",
        targetTranslation = "Di musim dingin yang membeku bunga plum tetap mekar gagah.",
        correctAnswer = "Di musim dingin yang membeku bunga plum tetap mekar gagah.",
        audioToSpeak = "寒冷的冬天里梅花依然傲然绽放",
        options = listOf(
            "Di musim dingin yang membeku bunga plum tetap mekar gagah.",
            "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
            "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
            "Akhir pekan produk tani segar di pasar tradisional sangat diminati."
        )
    ),

    Exercise(
        id = "u218_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 农贸 市场 的 新鲜 农产品 很 受 欢迎",
        targetPinyin = "Zhōumò nóngmào shìchǎng de xīnxiān nóngchǎnpǐn hěn shòu huānyíng",
        targetTranslation = "Akhir pekan produk tani segar di pasar tradisional sangat diminati.",
        correctAnswer = "Akhir pekan produk tani segar di pasar tradisional sangat diminati.",
        illustrationRes = 0,
        audioToSpeak = "周末农贸市场的新鲜农产品很受欢迎",
        options = listOf(
            "Akhir pekan produk tani segar di pasar tradisional sangat diminati.",
            "Koperasi setiap musim gugur datang membeli apel segar langsung.",
            "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu.",
            "Kakek suka mengoleksi berbagai perangko antik."
        )
    ),

    Exercise(
        id = "u218_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di musim dingin yang membeku bunga plum tetap mekar gagah.",
        targetHanzi = "寒冷 的 冬天 里 梅花 依然 傲然 绽放",
        targetPinyin = "Hánlěng de dōngtiān lǐ méihuā yīrán àorán zhànfàng",
        wordChips = listOf("依然:yīrán", "冬天:dōngtiān", "绽放:zhànfàng", "寒冷:Hánlěng", "的:de", "傲然:àorán", "梅花:méihuā", "里:lǐ"),
        correctAnswer = "寒冷,的,冬天,里,梅花,依然,傲然,绽放",
        illustrationRes = 0,
        audioToSpeak = "寒冷的冬天里梅花依然傲然绽放"
    ),

    Exercise(
        id = "u218_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan produk tani segar di pasar tradisional sangat diminati.",
        targetHanzi = "周末 农贸 市场 的 新鲜 农产品 很 受 欢迎",
        targetPinyin = "Zhōumò nóngmào shìchǎng de xīnxiān nóngchǎnpǐn hěn shòu huānyíng",
        wordChips = listOf("欢迎:huānyíng", "市场:shìchǎng", "的:de", "农产品:nóngchǎnpǐn", "新鲜:xīnxiān", "周末:Zhōumò", "受:shòu", "很:hěn", "农贸:nóngmào"),
        correctAnswer = "周末,农贸,市场,的,新鲜,农产品,很,受,欢迎",
        audioToSpeak = "周末农贸市场的新鲜农产品很受欢迎"
    )
)
