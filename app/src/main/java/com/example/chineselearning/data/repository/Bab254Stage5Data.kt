package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 254 - Stage 5: Mengenali, Membedakan & Memesan
 * Kosakata: 识 (shí), 识别 (shíbié), 下单 (xiàdān)
 */

val bab254Stage5Part1Exercises = listOf(
    Exercise(
        id = "u254_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "识",
        targetPinyin = "shí",
        targetTranslation = "mengenal / mengetahui",
        correctAnswer = "mengenal / mengetahui",
        audioToSpeak = "识",
        pictureOptions = listOf(
            PictureOption("u254_s5_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u254_s5_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u254_s5_p1_p1_1", "mengenal / mengetahui", "", R.drawable.art_two_friends, true),
            PictureOption("u254_s5_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u254_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "识别",
        targetPinyin = "shíbié",
        targetTranslation = "mengenali / memindai",
        correctAnswer = "mengenali / memindai",
        audioToSpeak = "识别",
        pictureOptions = listOf(
            PictureOption("u254_s5_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u254_s5_p1_p2_1", "mengenali / memindai", "", R.drawable.art_two_friends, true),
            PictureOption("u254_s5_p1_p2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s5_p1_p2_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u254_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s5_p1_q3_pc1_opt1", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s5_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u254_s5_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u254_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u254_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s5_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u254_s5_p1_q3_pc2_opt4", "salah paham", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s5_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u254_s5_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u254_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s5_p1_q3_1", "识", "shí", "mengenal / mengetahui"),
            MatchPairItem("u254_s5_p1_q3_2", "识别", "shíbié", "mengenali / memindai"),
            MatchPairItem("u254_s5_p1_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s5_p1_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenal / mengetahui",
        sentenceWithBlank = "识 (________)",
        targetHanzi = "识",
        targetPinyin = "shí",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "识"
    ),
    Exercise(
        id = "u254_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenali / memindai",
        sentenceWithBlank = "识别 (________)",
        targetHanzi = "识别",
        targetPinyin = "shíbié",
        correctAnswer = "shibie",
        keyboardKeys = listOf("s", "h", "i", "b", "e", "a", "o", "u", "d", "g", "j", "l"),
        audioToSpeak = "识别"
    ),
    Exercise(
        id = "u254_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 手机 刷脸 识别 支付 非常 快捷",
        targetPinyin = "Xiànzài shǒujī shuāliǎn shíbié zhīfù fēicháng kuàijié",
        targetTranslation = "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat.",
        options = listOf(
            "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat.",
        audioToSpeak = "现在手机刷脸识别支付非常快捷。"
    ),
    Exercise(
        id = "u254_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "选好 菜品 后 可以 直接 扫码 下单",
        targetPinyin = "Xuǎnhǎo càipǐn hòu kěyǐ zhíjiē sǎomǎ xiàdān",
        targetTranslation = "Setelah memilih menu, bisa langsung pindai kode untuk memesan.",
        options = listOf(
            "Setelah memilih menu, bisa langsung pindai kode untuk memesan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah memilih menu, bisa langsung pindai kode untuk memesan.",
        audioToSpeak = "选好菜品后可以直接扫码下单。"
    ),
    Exercise(
        id = "u254_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 手机 刷脸 识别 支付 非常 快捷",
        targetPinyin = "Xiànzài shǒujī shuāliǎn shíbié zhīfù fēicháng kuàijié",
        targetTranslation = "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat.",
        sentenceWithBlank = "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat. (arti 识 = ________)",
        options = listOf("mengenal", "salah paham", "sukses sempurna", "krisis"),
        correctAnswer = "mengenal",
        audioToSpeak = "现在手机刷脸识别支付非常快捷。"
    ),
    Exercise(
        id = "u254_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat.",
        targetHanzi = "现在 手机 刷脸 识别 支付 非常 快捷",
        targetPinyin = "Xiànzài shǒujī shuāliǎn shíbié zhīfù fēicháng kuàijié",
        wordChips = listOf("支付:zhīfù", "快捷:kuàijié", "手机:shǒujī", "非常:fēicháng", "识别:shíbié", "刷脸:shuāliǎn", "现在:Xiànzài"),
        correctAnswer = "现在,手机,刷脸,识别,支付,非常,快捷",
        illustrationRes = 0,
        audioToSpeak = "现在手机刷脸识别支付非常快捷。"
    ),
    Exercise(
        id = "u254_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah memilih menu, bisa langsung pindai kode untuk memesan.",
        targetHanzi = "选好 菜品 后 可以 直接 扫码 下单",
        targetPinyin = "Xuǎnhǎo càipǐn hòu kěyǐ zhíjiē sǎomǎ xiàdān",
        wordChips = listOf("扫码:sǎomǎ", "选好:Xuǎnhǎo", "直接:zhíjiē", "下单:xiàdān", "可以:kěyǐ", "菜品:càipǐn", "后:hòu"),
        correctAnswer = "选好,菜品,后,可以,直接,扫码,下单",
        audioToSpeak = "选好菜品后可以直接扫码下单。"
    )
)

val bab254Stage5Part2Exercises = listOf(
    Exercise(
        id = "u254_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "识别",
        targetPinyin = "shíbié",
        targetTranslation = "mengenali / memindai",
        correctAnswer = "mengenali / memindai",
        audioToSpeak = "识别",
        pictureOptions = listOf(
            PictureOption("u254_s5_p2_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u254_s5_p2_p1_1", "mengenali / memindai", "", R.drawable.art_two_friends, true),
            PictureOption("u254_s5_p2_p1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s5_p2_p1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u254_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下单",
        targetPinyin = "xiàdān",
        targetTranslation = "melakukan pemesanan",
        correctAnswer = "melakukan pemesanan",
        audioToSpeak = "下单",
        pictureOptions = listOf(
            PictureOption("u254_s5_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u254_s5_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u254_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u254_s5_p2_p2_1", "melakukan pemesanan", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u254_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s5_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u254_s5_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u254_s5_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u254_s5_p2_q3_pc1_opt3", "krisis", "", R.drawable.art_med_emergency, true)
        )
    ),
    Exercise(
        id = "u254_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s5_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u254_s5_p2_q3_pc2_opt4", "salah paham", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s5_p2_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u254_s5_p2_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u254_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s5_p2_q3_1", "识别", "shíbié", "mengenali / memindai"),
            MatchPairItem("u254_s5_p2_q3_2", "下单", "xiàdān", "melakukan pemesanan"),
            MatchPairItem("u254_s5_p2_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s5_p2_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenali / memindai",
        sentenceWithBlank = "识别 (________)",
        targetHanzi = "识别",
        targetPinyin = "shíbié",
        correctAnswer = "shibie",
        keyboardKeys = listOf("s", "h", "i", "b", "e", "a", "o", "u", "d", "g", "j", "l"),
        audioToSpeak = "识别"
    ),
    Exercise(
        id = "u254_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melakukan pemesanan",
        sentenceWithBlank = "下单 (________)",
        targetHanzi = "下单",
        targetPinyin = "xiàdān",
        correctAnswer = "xiadan",
        keyboardKeys = listOf("x", "i", "a", "d", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "下单"
    ),
    Exercise(
        id = "u254_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟才 五岁 就 已经 识 很多 汉字 了",
        targetPinyin = "Dìdicái wǔsuì jiù yǐjīng shí hěnduō Hànzì le",
        targetTranslation = "Adik baru lima tahun sudah mengenal banyak aksara Hanzi.",
        options = listOf(
            "Adik baru lima tahun sudah mengenal banyak aksara Hanzi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik baru lima tahun sudah mengenal banyak aksara Hanzi.",
        audioToSpeak = "弟弟才五岁就已经识很多汉字了。"
    ),
    Exercise(
        id = "u254_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚刚 在 网上 下单 买了 一箱 新鲜 苹果",
        targetPinyin = "Gānggāng zài wǎngshàng xiàdān mǎile yìxiāng xīnxiān píngguǒ",
        targetTranslation = "Barusan memesan sekotak apel segar secara daring.",
        options = listOf(
            "Barusan memesan sekotak apel segar secara daring.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barusan memesan sekotak apel segar secara daring.",
        audioToSpeak = "刚刚在网上下单买了一箱新鲜苹果。"
    ),
    Exercise(
        id = "u254_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "弟弟才 五岁 就 已经 识 很多 汉字 了",
        targetPinyin = "Dìdicái wǔsuì jiù yǐjīng shí hěnduō Hànzì le",
        targetTranslation = "Adik baru lima tahun sudah mengenal banyak aksara Hanzi.",
        sentenceWithBlank = "Adik baru lima tahun sudah mengenal banyak aksara Hanzi. (arti 识别 = ________)",
        options = listOf("krisis", "sukses sempurna", "salah paham", "mengenali"),
        correctAnswer = "mengenali",
        audioToSpeak = "弟弟才五岁就已经识很多汉字了。"
    ),
    Exercise(
        id = "u254_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik baru lima tahun sudah mengenal banyak aksara Hanzi.",
        targetHanzi = "弟弟才 五岁 就 已经 识 很多 汉字 了",
        targetPinyin = "Dìdicái wǔsuì jiù yǐjīng shí hěnduō Hànzì le",
        wordChips = listOf("已经:yǐjīng", "很多:hěnduō", "五岁:wǔsuì", "就:jiù", "汉字:Hànzì", "识:shí", "了:le", "弟弟才:Dìdicái"),
        correctAnswer = "弟弟才,五岁,就,已经,识,很多,汉字,了",
        illustrationRes = 0,
        audioToSpeak = "弟弟才五岁就已经识很多汉字了。"
    ),
    Exercise(
        id = "u254_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Barusan memesan sekotak apel segar secara daring.",
        targetHanzi = "刚刚 在 网上 下单 买了 一箱 新鲜 苹果",
        targetPinyin = "Gānggāng zài wǎngshàng xiàdān mǎile yìxiāng xīnxiān píngguǒ",
        wordChips = listOf("网上:wǎngshàng", "新鲜:xīnxiān", "下单:xiàdān", "苹果:píngguǒ", "在:zài", "一箱:yìxiāng", "刚刚:Gānggāng", "买了:mǎile"),
        correctAnswer = "刚刚,在,网上,下单,买了,一箱,新鲜,苹果",
        audioToSpeak = "刚刚在网上下单买了一箱新鲜苹果。"
    )
)
