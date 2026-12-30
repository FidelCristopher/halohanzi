package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 6: Toserba, Mata Uang & Stok
 * Kosakata: 百货 (bǎihuò), 货币 (huòbì), 现货 (xiànhuò)
 */

val bab231Stage6Part1Exercises = listOf(
    Exercise(
        id = "u231_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我想去百货商场逛逛",
        targetPinyin = "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang",
        targetTranslation = "Akhir pekan saya ingin jalan-jalan ke toko serba ada.",
        dialogueSpeakerText = "出国旅游前要换点当地货币",
        dialogueSpeakerPinyin = "Chūguó lǚyóu qián yào huàn diǎn dāngdì huòbì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "周末:Zhōumò", "想:xiǎng", "我:wǒ", "百货:bǎihuò", "商场:shāngchǎng", "逛逛:guàngguang"),
        correctAnswer = "周末,我,想,去,百货,商场,逛逛",
        audioToSpeak = "周末我想去百货商场逛逛。"
    ),
    Exercise(
        id = "u231_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出国旅游前要换点当地货币",
        targetPinyin = "Chūguó lǚyóu qián yào huàn diǎn dāngdì huòbì",
        targetTranslation = "Sebelum wisata ke luar negeri, perlu menukar sedikit mata uang lokal.",
        dialogueSpeakerText = "周末我想去百货商场逛逛",
        dialogueSpeakerPinyin = "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "点:diǎn", "出国:Chūguó", "当地:dāngdì", "换:huàn", "货币:huòbì", "旅游:lǚyóu", "前:qián"),
        correctAnswer = "出国,旅游,前,要,换,点,当地,货币",
        audioToSpeak = "出国旅游前要换点当地货币。"
    ),
    Exercise(
        id = "u231_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我想去百货商场逛逛",
        targetPinyin = "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang",
        targetTranslation = "Akhir pekan saya ingin jalan-jalan ke toko serba ada.",
        sentenceWithBlank = "____ 我 想 去 百货 商场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "逛逛:guàngguang", "去:qù", "想:xiǎng"),
        correctAnswer = "周末,逛逛",
        audioToSpeak = "周末我想去百货商场逛逛。"
    ),
    Exercise(
        id = "u231_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出国旅游前要换点当地货币",
        targetPinyin = "Chūguó lǚyóu qián yào huàn diǎn dāngdì huòbì",
        targetTranslation = "Sebelum wisata ke luar negeri, perlu menukar sedikit mata uang lokal.",
        sentenceWithBlank = "____ 旅游 前 要 换 点 当地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出国:Chūguó", "货币:huòbì", "要:yào", "点:diǎn"),
        correctAnswer = "出国,货币",
        audioToSpeak = "出国旅游前要换点当地货币。"
    ),
    Exercise(
        id = "u231_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "百货",
        targetPinyin = "bǎihuò",
        targetTranslation = "toko serba ada",
        correctAnswer = "toko serba ada",
        audioToSpeak = "百货",
        pictureOptions = listOf(
            PictureOption("u231_s6_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u231_s6_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u231_s6_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u231_s6_p1_p1_1", "toko serba ada", "", R.drawable.art_shop_store, true)
        )
    ),
    Exercise(
        id = "u231_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货币",
        targetPinyin = "huòbì",
        targetTranslation = "mata uang",
        correctAnswer = "mata uang",
        audioToSpeak = "货币",
        pictureOptions = listOf(
            PictureOption("u231_s6_p1_p2_1", "mata uang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u231_s6_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u231_s6_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u231_s6_p1_p2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u231_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s6_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u231_s6_p1_q3_pc1_opt2", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s6_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u231_s6_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u231_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s6_p1_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u231_s6_p1_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u231_s6_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u231_s6_p1_q3_pc2_opt1", "penerbangan", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u231_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s6_p1_q3_1", "百货", "bǎihuò", "toko serba ada"),
            MatchPairItem("u231_s6_p1_q3_2", "货币", "huòbì", "mata uang"),
            MatchPairItem("u231_s6_p1_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s6_p1_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toko serba ada",
        sentenceWithBlank = "百货 (________)",
        targetHanzi = "百货",
        targetPinyin = "bǎihuò",
        correctAnswer = "baihuo",
        keyboardKeys = listOf("b", "a", "i", "h", "u", "o", "e", "d", "g", "j", "l", "m"),
        audioToSpeak = "百货"
    ),
    Exercise(
        id = "u231_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mata uang",
        sentenceWithBlank = "货币 (________)",
        targetHanzi = "货币",
        targetPinyin = "huòbì",
        correctAnswer = "huobi",
        keyboardKeys = listOf("h", "u", "o", "b", "i", "a", "e", "d", "g", "j", "l", "m"),
        audioToSpeak = "货币"
    ),
    Exercise(
        id = "u231_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 想 去 百货 商场 逛逛",
        targetPinyin = "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang",
        targetTranslation = "Akhir pekan saya ingin jalan-jalan ke toko serba ada.",
        options = listOf(
            "Akhir pekan saya ingin jalan-jalan ke toko serba ada.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya ingin jalan-jalan ke toko serba ada.",
        audioToSpeak = "周末我想去百货商场逛逛。"
    ),
    Exercise(
        id = "u231_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国 旅游 前 要 换 点 当地 货币",
        targetPinyin = "Chūguó lǚyóu qián yào huàn diǎn dāngdì huòbì",
        targetTranslation = "Sebelum wisata ke luar negeri, perlu menukar sedikit mata uang lokal.",
        options = listOf(
            "Sebelum wisata ke luar negeri, perlu menukar sedikit mata uang lokal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum wisata ke luar negeri, perlu menukar sedikit mata uang lokal.",
        audioToSpeak = "出国旅游前要换点当地货币。"
    ),
    Exercise(
        id = "u231_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我 想 去 百货 商场 逛逛",
        targetPinyin = "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang",
        targetTranslation = "Akhir pekan saya ingin jalan-jalan ke toko serba ada.",
        sentenceWithBlank = "Akhir pekan saya ingin jalan-jalan ke ________.",
        options = listOf("toko serba ada", "pelabuhan", "truk barang", "penerbangan"),
        correctAnswer = "toko serba ada",
        audioToSpeak = "周末我想去百货商场逛逛。"
    ),
    Exercise(
        id = "u231_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya ingin jalan-jalan ke toko serba ada.",
        targetHanzi = "周末 我 想 去 百货 商场 逛逛",
        targetPinyin = "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang",
        wordChips = listOf("去:qù", "周末:Zhōumò", "想:xiǎng", "我:wǒ", "百货:bǎihuò", "商场:shāngchǎng", "逛逛:guàngguang"),
        correctAnswer = "周末,我,想,去,百货,商场,逛逛",
        illustrationRes = 0,
        audioToSpeak = "周末我想去百货商场逛逛。"
    ),
    Exercise(
        id = "u231_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum wisata ke luar negeri, perlu menukar sedikit mata uang lokal.",
        targetHanzi = "出国 旅游 前 要 换 点 当地 货币",
        targetPinyin = "Chūguó lǚyóu qián yào huàn diǎn dāngdì huòbì",
        wordChips = listOf("要:yào", "点:diǎn", "出国:Chūguó", "当地:dāngdì", "换:huàn", "货币:huòbì", "旅游:lǚyóu", "前:qián"),
        correctAnswer = "出国,旅游,前,要,换,点,当地,货币",
        audioToSpeak = "出国旅游前要换点当地货币。"
    )
)

val bab231Stage6Part2Exercises = listOf(
    Exercise(
        id = "u231_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货币",
        targetPinyin = "huòbì",
        targetTranslation = "mata uang",
        correctAnswer = "mata uang",
        audioToSpeak = "货币",
        pictureOptions = listOf(
            PictureOption("u231_s6_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u231_s6_p2_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u231_s6_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u231_s6_p2_p1_1", "mata uang", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u231_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现货",
        targetPinyin = "xiànhuò",
        targetTranslation = "stok siap kirim",
        correctAnswer = "stok siap kirim",
        audioToSpeak = "现货",
        pictureOptions = listOf(
            PictureOption("u231_s6_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u231_s6_p2_p2_1", "stok siap kirim", "", R.drawable.art_shop_store, true),
            PictureOption("u231_s6_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u231_s6_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u231_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s6_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u231_s6_p2_q3_pc1_opt4", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s6_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u231_s6_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u231_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s6_p2_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u231_s6_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u231_s6_p2_q3_pc2_opt4", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s6_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u231_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s6_p2_q3_1", "货币", "huòbì", "mata uang"),
            MatchPairItem("u231_s6_p2_q3_2", "现货", "xiànhuò", "stok siap kirim"),
            MatchPairItem("u231_s6_p2_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s6_p2_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mata uang",
        sentenceWithBlank = "货币 (________)",
        targetHanzi = "货币",
        targetPinyin = "huòbì",
        correctAnswer = "huobi",
        keyboardKeys = listOf("h", "u", "o", "b", "i", "a", "e", "d", "g", "j", "l", "m"),
        audioToSpeak = "货币"
    ),
    Exercise(
        id = "u231_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stok siap kirim",
        sentenceWithBlank = "现货 (________)",
        targetHanzi = "现货",
        targetPinyin = "xiànhuò",
        correctAnswer = "xianhuo",
        keyboardKeys = listOf("x", "i", "a", "n", "h", "u", "o", "e", "b", "d", "g", "j"),
        audioToSpeak = "现货"
    ),
    Exercise(
        id = "u231_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 款 耳机 店里 现在 有 现货",
        targetPinyin = "Zhè kuǎn ěrjī diànlǐ xiànzài yǒu xiànhuò",
        targetTranslation = "Headset model ini sekarang tersedia stok siap kirim di toko.",
        options = listOf(
            "Headset model ini sekarang tersedia stok siap kirim di toko.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Headset model ini sekarang tersedia stok siap kirim di toko.",
        audioToSpeak = "这款耳机店里现在有现货。"
    ),
    Exercise(
        id = "u231_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不同 国家 使用 的 货币 不 一样",
        targetPinyin = "Bùtóng guójiā shǐyòng de huòbì bù yíyàng",
        targetTranslation = "Mata uang yang digunakan di setiap negara berbeda-beda.",
        options = listOf(
            "Mata uang yang digunakan di setiap negara berbeda-beda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mata uang yang digunakan di setiap negara berbeda-beda.",
        audioToSpeak = "不同国家使用的货币不一样。"
    ),
    Exercise(
        id = "u231_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 款 耳机 店里 现在 有 现货",
        targetPinyin = "Zhè kuǎn ěrjī diànlǐ xiànzài yǒu xiànhuò",
        targetTranslation = "Headset model ini sekarang tersedia stok siap kirim di toko.",
        sentenceWithBlank = "Arti dari 「货币」 adalah ________.",
        options = listOf("pelabuhan", "penerbangan", "truk barang", "mata uang"),
        correctAnswer = "mata uang",
        audioToSpeak = "这款耳机店里现在有现货。"
    ),
    Exercise(
        id = "u231_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Headset model ini sekarang tersedia stok siap kirim di toko.",
        targetHanzi = "这 款 耳机 店里 现在 有 现货",
        targetPinyin = "Zhè kuǎn ěrjī diànlǐ xiànzài yǒu xiànhuò",
        wordChips = listOf("有:yǒu", "耳机:ěrjī", "这:Zhè", "现在:xiànzài", "现货:xiànhuò", "店里:diànlǐ", "款:kuǎn"),
        correctAnswer = "这,款,耳机,店里,现在,有,现货",
        illustrationRes = 0,
        audioToSpeak = "这款耳机店里现在有现货。"
    ),
    Exercise(
        id = "u231_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mata uang yang digunakan di setiap negara berbeda-beda.",
        targetHanzi = "不同 国家 使用 的 货币 不 一样",
        targetPinyin = "Bùtóng guójiā shǐyòng de huòbì bù yíyàng",
        wordChips = listOf("使用:shǐyòng", "一样:yíyàng", "的:de", "不:bù", "货币:huòbì", "不同:Bùtóng", "国家:guójiā"),
        correctAnswer = "不同,国家,使用,的,货币,不,一样",
        audioToSpeak = "不同国家使用的货币不一样。"
    )
)
