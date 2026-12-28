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
            PictureOption("u254_s5_p1_p1_1", "mengenal / mengetahui", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s5_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u254_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u254_s5_p1_p2_1", "mengenali / memindai", "", R.drawable.art_food_noodles, true),
            PictureOption("u254_s5_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s5_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u254_s5_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        options = listOf("mengenal", "krisis", "salah paham", "sukses sempurna"),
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
        wordChips = listOf("现在:Xiànzài", "手机:shǒujī", "刷脸:shuāliǎn", "识别:shíbié", "支付:zhīfù", "非常:fēicháng", "快捷:kuàijié"),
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
        wordChips = listOf("选好:Xuǎnhǎo", "菜品:càipǐn", "后:hòu", "可以:kěyǐ", "直接:zhíjiē", "扫码:sǎomǎ", "下单:xiàdān"),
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
            PictureOption("u254_s5_p2_p1_1", "mengenali / memindai", "", R.drawable.art_food_noodles, true),
            PictureOption("u254_s5_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s5_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u254_s5_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u254_s5_p2_p2_1", "melakukan pemesanan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u254_s5_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s5_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u254_s5_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        options = listOf("mengenali", "krisis", "salah paham", "sukses sempurna"),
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
        wordChips = listOf("弟弟才:Dìdicái", "五岁:wǔsuì", "就:jiù", "已经:yǐjīng", "识:shí", "很多:hěnduō", "汉字:Hànzì", "了:le"),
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
        wordChips = listOf("刚刚:Gānggāng", "在:zài", "网上:wǎngshàng", "下单:xiàdān", "买了:mǎile", "一箱:yìxiāng", "新鲜:xīnxiān", "苹果:píngguǒ"),
        correctAnswer = "刚刚,在,网上,下单,买了,一箱,新鲜,苹果",
        audioToSpeak = "刚刚在网上下单买了一箱新鲜苹果。"
    )
)
