package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 240 - Stage 1: Laris, Promosi & Produk Olahan
 * Kosakata: 畅销 (chàngxiāo), 推销 (tuīxiāo), 制品 (zhìpǐn)
 */

val bab240Stage1Part1Exercises = listOf(
    Exercise(
        id = "u240_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本新出版的小说非常畅销",
        targetPinyin = "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo",
        targetTranslation = "Novel yang baru terbit ini sangat laris manis.",
        dialogueSpeakerText = "销售员热情地向顾客推销新款式",
        dialogueSpeakerPinyin = "Xiāoshòuyuán rèqíngde xiàng gùkè tuīxiāo xīn kuǎnshì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("畅销:chàngxiāo", "非常:fēicháng", "小说:xiǎoshuō", "的:de", "这本:Zhèběn", "出版:chūbǎn", "新:xīn"),
        correctAnswer = "这本,新,出版,的,小说,非常,畅销",
        audioToSpeak = "这本新出版的小说非常畅销。"
    ),
    Exercise(
        id = "u240_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "销售员热情地向顾客推销新款式",
        targetPinyin = "Xiāoshòuyuán rèqíngde xiàng gùkè tuīxiāo xīn kuǎnshì",
        targetTranslation = "Tenaga penjual dengan ramah mempromosikan model baru kepada pelanggan.",
        dialogueSpeakerText = "这本新出版的小说非常畅销",
        dialogueSpeakerPinyin = "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("销售员:Xiāoshòuyuán", "顾客:gùkè", "推销:tuīxiāo", "新:xīn", "向:xiàng", "热情地:rèqíngde", "款式:kuǎnshì"),
        correctAnswer = "销售员,热情地,向,顾客,推销,新,款式",
        audioToSpeak = "销售员热情地向顾客推销新款式。"
    ),
    Exercise(
        id = "u240_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本新出版的小说非常畅销",
        targetPinyin = "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo",
        targetTranslation = "Novel yang baru terbit ini sangat laris manis.",
        sentenceWithBlank = "____ 新 出版 的 小说 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "畅销:chàngxiāo", "非常:fēicháng", "小说:xiǎoshuō"),
        correctAnswer = "这本,畅销",
        audioToSpeak = "这本新出版的小说非常畅销。"
    ),
    Exercise(
        id = "u240_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "销售员热情地向顾客推销新款式",
        targetPinyin = "Xiāoshòuyuán rèqíngde xiàng gùkè tuīxiāo xīn kuǎnshì",
        targetTranslation = "Tenaga penjual dengan ramah mempromosikan model baru kepada pelanggan.",
        sentenceWithBlank = "____ 热情地 向 顾客 推销 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("销售员:Xiāoshòuyuán", "款式:kuǎnshì", "顾客:gùkè", "推销:tuīxiāo"),
        correctAnswer = "销售员,款式",
        audioToSpeak = "销售员热情地向顾客推销新款式。"
    ),
    Exercise(
        id = "u240_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s1_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u240_s1_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u240_s1_p1_p1_1", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s1_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u240_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s1_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u240_s1_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u240_s1_p1_p2_1", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s1_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u240_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制品",
        targetPinyin = "zhìpǐn",
        targetTranslation = "produk olahan",
        correctAnswer = "produk olahan",
        audioToSpeak = "制品",
        pictureOptions = listOf(
            PictureOption("u240_s1_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u240_s1_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u240_s1_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u240_s1_p1_q3_pc1_opt1", "produk olahan", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u240_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "股市",
        targetPinyin = "gǔshì",
        targetTranslation = "pasar saham",
        correctAnswer = "pasar saham",
        audioToSpeak = "股市",
        pictureOptions = listOf(
            PictureOption("u240_s1_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u240_s1_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u240_s1_p1_q3_pc2_opt3", "pasar saham", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s1_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u240_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s1_p1_q3_1", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s1_p1_q3_2", "推销", "tuīxiāo", "mempromosikan / menjual"),
            MatchPairItem("u240_s1_p1_q3_3", "制品", "zhìpǐn", "produk olahan"),
            MatchPairItem("u240_s1_p1_q3_4", "股市", "gǔshì", "pasar saham")
        )
    ),
    Exercise(
        id = "u240_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laris manis",
        sentenceWithBlank = "畅销 (________)",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        correctAnswer = "changxiao",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "x", "i", "o", "e", "u", "b", "d"),
        audioToSpeak = "畅销"
    ),
    Exercise(
        id = "u240_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempromosikan / menjual",
        sentenceWithBlank = "推销 (________)",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        correctAnswer = "tuixiao",
        keyboardKeys = listOf("t", "u", "i", "x", "a", "o", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "推销"
    ),
    Exercise(
        id = "u240_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 新 出版 的 小说 非常 畅销",
        targetPinyin = "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo",
        targetTranslation = "Novel yang baru terbit ini sangat laris manis.",
        options = listOf(
            "Novel yang baru terbit ini sangat laris manis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Novel yang baru terbit ini sangat laris manis.",
        audioToSpeak = "这本新出版的小说非常畅销。"
    ),
    Exercise(
        id = "u240_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "销售员 热情地 向 顾客 推销 新 款式",
        targetPinyin = "Xiāoshòuyuán rèqíngde xiàng gùkè tuīxiāo xīn kuǎnshì",
        targetTranslation = "Tenaga penjual dengan ramah mempromosikan model baru kepada pelanggan.",
        options = listOf(
            "Tenaga penjual dengan ramah mempromosikan model baru kepada pelanggan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tenaga penjual dengan ramah mempromosikan model baru kepada pelanggan.",
        audioToSpeak = "销售员热情地向顾客推销新款式。"
    ),
    Exercise(
        id = "u240_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这本 新 出版 的 小说 非常 畅销",
        targetPinyin = "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo",
        targetTranslation = "Novel yang baru terbit ini sangat laris manis.",
        sentenceWithBlank = "Novel yang baru terbit ini sangat ________.",
        options = listOf("pasar saham", "laris manis", "produk olahan", "mempromosikan"),
        correctAnswer = "laris manis",
        audioToSpeak = "这本新出版的小说非常畅销。"
    ),
    Exercise(
        id = "u240_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Novel yang baru terbit ini sangat laris manis.",
        targetHanzi = "这本 新 出版 的 小说 非常 畅销",
        targetPinyin = "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo",
        wordChips = listOf("畅销:chàngxiāo", "非常:fēicháng", "小说:xiǎoshuō", "的:de", "这本:Zhèběn", "出版:chūbǎn", "新:xīn"),
        correctAnswer = "这本,新,出版,的,小说,非常,畅销",
        illustrationRes = 0,
        audioToSpeak = "这本新出版的小说非常畅销。"
    ),
    Exercise(
        id = "u240_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tenaga penjual dengan ramah mempromosikan model baru kepada pelanggan.",
        targetHanzi = "销售员 热情地 向 顾客 推销 新 款式",
        targetPinyin = "Xiāoshòuyuán rèqíngde xiàng gùkè tuīxiāo xīn kuǎnshì",
        wordChips = listOf("销售员:Xiāoshòuyuán", "顾客:gùkè", "推销:tuīxiāo", "新:xīn", "向:xiàng", "热情地:rèqíngde", "款式:kuǎnshì"),
        correctAnswer = "销售员,热情地,向,顾客,推销,新,款式",
        audioToSpeak = "销售员热情地向顾客推销新款式。"
    )
)

val bab240Stage1Part2Exercises = listOf(
    Exercise(
        id = "u240_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s1_p2_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u240_s1_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u240_s1_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u240_s1_p2_p1_1", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u240_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制品",
        targetPinyin = "zhìpǐn",
        targetTranslation = "produk olahan",
        correctAnswer = "produk olahan",
        audioToSpeak = "制品",
        pictureOptions = listOf(
            PictureOption("u240_s1_p2_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u240_s1_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u240_s1_p2_p2_1", "produk olahan", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s1_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u240_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s1_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u240_s1_p2_q3_pc1_opt2", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s1_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u240_s1_p2_q3_pc1_opt1", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u240_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "股市",
        targetPinyin = "gǔshì",
        targetTranslation = "pasar saham",
        correctAnswer = "pasar saham",
        audioToSpeak = "股市",
        pictureOptions = listOf(
            PictureOption("u240_s1_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u240_s1_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u240_s1_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u240_s1_p2_q3_pc2_opt1", "pasar saham", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u240_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s1_p2_q3_1", "推销", "tuīxiāo", "mempromosikan / menjual"),
            MatchPairItem("u240_s1_p2_q3_2", "制品", "zhìpǐn", "produk olahan"),
            MatchPairItem("u240_s1_p2_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s1_p2_q3_4", "股市", "gǔshì", "pasar saham")
        )
    ),
    Exercise(
        id = "u240_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempromosikan / menjual",
        sentenceWithBlank = "推销 (________)",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        correctAnswer = "tuixiao",
        keyboardKeys = listOf("t", "u", "i", "x", "a", "o", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "推销"
    ),
    Exercise(
        id = "u240_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "produk olahan",
        sentenceWithBlank = "制品 (________)",
        targetHanzi = "制品",
        targetPinyin = "zhìpǐn",
        correctAnswer = "zhipin",
        keyboardKeys = listOf("z", "h", "i", "p", "n", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "制品"
    ),
    Exercise(
        id = "u240_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 平时 应该 尽量 少用 塑料 制品",
        targetPinyin = "Wǒmen píngshí yīnggāi jǐnliàng shǎoyòng sùliào zhìpǐn",
        targetTranslation = "Sehari-hari kita sebaiknya mengurangi penggunaan produk plastik.",
        options = listOf(
            "Sehari-hari kita sebaiknya mengurangi penggunaan produk plastik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sehari-hari kita sebaiknya mengurangi penggunaan produk plastik.",
        audioToSpeak = "我们平时应该尽量少用塑料制品。"
    ),
    Exercise(
        id = "u240_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 保温杯 是 店里 最 畅销 的 商品",
        targetPinyin = "Zhèkuǎn bǎowēnbēi shì diànlǐ zuì chàngxiāo de shāngpǐn",
        targetTranslation = "Tumbler ini adalah barang paling laris di toko.",
        options = listOf(
            "Tumbler ini adalah barang paling laris di toko.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tumbler ini adalah barang paling laris di toko.",
        audioToSpeak = "这款保温杯是店里最畅销的商品。"
    ),
    Exercise(
        id = "u240_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 平时 应该 尽量 少用 塑料 制品",
        targetPinyin = "Wǒmen píngshí yīnggāi jǐnliàng shǎoyòng sùliào zhìpǐn",
        targetTranslation = "Sehari-hari kita sebaiknya mengurangi penggunaan produk plastik.",
        sentenceWithBlank = "Arti dari 「推销」 adalah ________.",
        options = listOf("mempromosikan", "pasar saham", "produk olahan", "laris manis"),
        correctAnswer = "mempromosikan",
        audioToSpeak = "我们平时应该尽量少用塑料制品。"
    ),
    Exercise(
        id = "u240_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sehari-hari kita sebaiknya mengurangi penggunaan produk plastik.",
        targetHanzi = "我们 平时 应该 尽量 少用 塑料 制品",
        targetPinyin = "Wǒmen píngshí yīnggāi jǐnliàng shǎoyòng sùliào zhìpǐn",
        wordChips = listOf("平时:píngshí", "制品:zhìpǐn", "我们:Wǒmen", "尽量:jǐnliàng", "应该:yīnggāi", "塑料:sùliào", "少用:shǎoyòng"),
        correctAnswer = "我们,平时,应该,尽量,少用,塑料,制品",
        illustrationRes = 0,
        audioToSpeak = "我们平时应该尽量少用塑料制品。"
    ),
    Exercise(
        id = "u240_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tumbler ini adalah barang paling laris di toko.",
        targetHanzi = "这款 保温杯 是 店里 最 畅销 的 商品",
        targetPinyin = "Zhèkuǎn bǎowēnbēi shì diànlǐ zuì chàngxiāo de shāngpǐn",
        wordChips = listOf("保温杯:bǎowēnbēi", "最:zuì", "是:shì", "商品:shāngpǐn", "这款:Zhèkuǎn", "店里:diànlǐ", "畅销:chàngxiāo", "的:de"),
        correctAnswer = "这款,保温杯,是,店里,最,畅销,的,商品",
        audioToSpeak = "这款保温杯是店里最畅销的商品。"
    )
)
