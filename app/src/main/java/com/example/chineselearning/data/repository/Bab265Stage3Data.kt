package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 265 - Stage 3: Berjanji, Sepakat Transaksi & Kelas Satu
 * Kosakata: 承诺 (chéngnuò), 成交 (chéngjiāo), 一流 (yīliú)
 */

val bab265Stage3Part1Exercises = listOf(
    Exercise(
        id = "u265_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "既然对朋友做出了承诺就一定要做到",
        targetPinyin = "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào",
        targetTranslation = "Jika sudah berjanji kepada teman, harus benar-benar ditepati.",
        dialogueSpeakerText = "双方谈妥价格后痛快地握手成交了",
        dialogueSpeakerPinyin = "Shuāngfāng tántuǒ jiàgé hòu tòngkuàide wòshǒu chéngjiāo le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一定要:yídìngyào", "承诺:chéngnuò", "对:duì", "既然:Jìrán", "就:jiù", "做到:zuòdào", "朋友:péngyou", "做出了:zuòchūle"),
        correctAnswer = "既然,对,朋友,做出了,承诺,就,一定要,做到",
        audioToSpeak = "既然对朋友做出了承诺就一定要做到。"
    ),
    Exercise(
        id = "u265_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "双方谈妥价格后痛快地握手成交了",
        targetPinyin = "Shuāngfāng tántuǒ jiàgé hòu tòngkuàide wòshǒu chéngjiāo le",
        targetTranslation = "Setelah sepakat harga, kedua pihak berjabat tangan menyepakati transaksi.",
        dialogueSpeakerText = "既然对朋友做出了承诺就一定要做到",
        dialogueSpeakerPinyin = "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("双方:Shuāngfāng", "价格:jiàgé", "后:hòu", "痛快地:tòngkuàide", "成交:chéngjiāo", "谈妥:tántuǒ", "了:le", "握手:wòshǒu"),
        correctAnswer = "双方,谈妥,价格,后,痛快地,握手,成交,了",
        audioToSpeak = "双方谈妥价格后痛快地握手成交了。"
    ),
    Exercise(
        id = "u265_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "既然对朋友做出了承诺就一定要做到",
        targetPinyin = "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào",
        targetTranslation = "Jika sudah berjanji kepada teman, harus benar-benar ditepati.",
        sentenceWithBlank = "____ 对 朋友 做出了 承诺 就 一定要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("既然:Jìrán", "做到:zuòdào", "一定要:yídìngyào", "承诺:chéngnuò"),
        correctAnswer = "既然,做到",
        audioToSpeak = "既然对朋友做出了承诺就一定要做到。"
    ),
    Exercise(
        id = "u265_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "双方谈妥价格后痛快地握手成交了",
        targetPinyin = "Shuāngfāng tántuǒ jiàgé hòu tòngkuàide wòshǒu chéngjiāo le",
        targetTranslation = "Setelah sepakat harga, kedua pihak berjabat tangan menyepakati transaksi.",
        sentenceWithBlank = "____ 谈妥 价格 后 痛快地 握手 成交 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("双方:Shuāngfāng", "了:le", "价格:jiàgé", "后:hòu"),
        correctAnswer = "双方,了",
        audioToSpeak = "双方谈妥价格后痛快地握手成交了。"
    ),
    Exercise(
        id = "u265_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承诺",
        targetPinyin = "chéngnuò",
        targetTranslation = "berjanji / komitmen",
        correctAnswer = "berjanji / komitmen",
        audioToSpeak = "承诺",
        pictureOptions = listOf(
            PictureOption("u265_s3_p1_p1_1", "berjanji / komitmen", "", R.drawable.art_food_noodles, true),
            PictureOption("u265_s3_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u265_s3_p1_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u265_s3_p1_p1_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u265_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成交",
        targetPinyin = "chéngjiāo",
        targetTranslation = "sepakat transaksi / deal",
        correctAnswer = "sepakat transaksi / deal",
        audioToSpeak = "成交",
        pictureOptions = listOf(
            PictureOption("u265_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u265_s3_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u265_s3_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u265_s3_p1_p2_1", "sepakat transaksi / deal", "", R.drawable.art_pay_cashier, true)
        )
    ),
    Exercise(
        id = "u265_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s3_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u265_s3_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u265_s3_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u265_s3_p1_q3_pc1_opt3", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u265_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s3_p1_q3_pc2_opt2", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s3_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u265_s3_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u265_s3_p1_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u265_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s3_p1_q3_1", "承诺", "chéngnuò", "berjanji / komitmen"),
            MatchPairItem("u265_s3_p1_q3_2", "成交", "chéngjiāo", "sepakat transaksi / deal"),
            MatchPairItem("u265_s3_p1_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s3_p1_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjanji / komitmen",
        sentenceWithBlank = "承诺 (________)",
        targetHanzi = "承诺",
        targetPinyin = "chéngnuò",
        correctAnswer = "chengnuo",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "u", "o", "a", "i", "b", "d", "j"),
        audioToSpeak = "承诺"
    ),
    Exercise(
        id = "u265_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepakat transaksi / deal",
        sentenceWithBlank = "成交 (________)",
        targetHanzi = "成交",
        targetPinyin = "chéngjiāo",
        correctAnswer = "chengjiao",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "j", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "成交"
    ),
    Exercise(
        id = "u265_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "既然 对 朋友 做出了 承诺 就 一定要 做到",
        targetPinyin = "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào",
        targetTranslation = "Jika sudah berjanji kepada teman, harus benar-benar ditepati.",
        options = listOf(
            "Jika sudah berjanji kepada teman, harus benar-benar ditepati.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika sudah berjanji kepada teman, harus benar-benar ditepati.",
        audioToSpeak = "既然对朋友做出了承诺就一定要做到。"
    ),
    Exercise(
        id = "u265_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "双方 谈妥 价格 后 痛快地 握手 成交 了",
        targetPinyin = "Shuāngfāng tántuǒ jiàgé hòu tòngkuàide wòshǒu chéngjiāo le",
        targetTranslation = "Setelah sepakat harga, kedua pihak berjabat tangan menyepakati transaksi.",
        options = listOf(
            "Setelah sepakat harga, kedua pihak berjabat tangan menyepakati transaksi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah sepakat harga, kedua pihak berjabat tangan menyepakati transaksi.",
        audioToSpeak = "双方谈妥价格后痛快地握手成交了。"
    ),
    Exercise(
        id = "u265_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "既然 对 朋友 做出了 承诺 就 一定要 做到",
        targetPinyin = "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào",
        targetTranslation = "Jika sudah berjanji kepada teman, harus benar-benar ditepati.",
        sentenceWithBlank = "Jika sudah ________ kepada teman, harus benar-benar ditepati.",
        options = listOf("melestarikan & meneruskan", "mewarisi", "belajar dari pengalaman lain", "berjanji"),
        correctAnswer = "berjanji",
        audioToSpeak = "既然对朋友做出了承诺就一定要做到。"
    ),
    Exercise(
        id = "u265_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika sudah berjanji kepada teman, harus benar-benar ditepati.",
        targetHanzi = "既然 对 朋友 做出了 承诺 就 一定要 做到",
        targetPinyin = "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào",
        wordChips = listOf("一定要:yídìngyào", "承诺:chéngnuò", "对:duì", "既然:Jìrán", "就:jiù", "做到:zuòdào", "朋友:péngyou", "做出了:zuòchūle"),
        correctAnswer = "既然,对,朋友,做出了,承诺,就,一定要,做到",
        illustrationRes = 0,
        audioToSpeak = "既然对朋友做出了承诺就一定要做到。"
    ),
    Exercise(
        id = "u265_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah sepakat harga, kedua pihak berjabat tangan menyepakati transaksi.",
        targetHanzi = "双方 谈妥 价格 后 痛快地 握手 成交 了",
        targetPinyin = "Shuāngfāng tántuǒ jiàgé hòu tòngkuàide wòshǒu chéngjiāo le",
        wordChips = listOf("双方:Shuāngfāng", "价格:jiàgé", "后:hòu", "痛快地:tòngkuàide", "成交:chéngjiāo", "谈妥:tántuǒ", "了:le", "握手:wòshǒu"),
        correctAnswer = "双方,谈妥,价格,后,痛快地,握手,成交,了",
        audioToSpeak = "双方谈妥价格后痛快地握手成交了。"
    )
)

val bab265Stage3Part2Exercises = listOf(
    Exercise(
        id = "u265_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成交",
        targetPinyin = "chéngjiāo",
        targetTranslation = "sepakat transaksi / deal",
        correctAnswer = "sepakat transaksi / deal",
        audioToSpeak = "成交",
        pictureOptions = listOf(
            PictureOption("u265_s3_p2_p1_1", "sepakat transaksi / deal", "", R.drawable.art_pay_cashier, true),
            PictureOption("u265_s3_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u265_s3_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u265_s3_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u265_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一流",
        targetPinyin = "yīliú",
        targetTranslation = "kelas satu / terbaik",
        correctAnswer = "kelas satu / terbaik",
        audioToSpeak = "一流",
        pictureOptions = listOf(
            PictureOption("u265_s3_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u265_s3_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u265_s3_p2_p2_1", "kelas satu / terbaik", "", R.drawable.art_num_digits, true),
            PictureOption("u265_s3_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u265_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s3_p2_q3_pc1_opt3", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s3_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u265_s3_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u265_s3_p2_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u265_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s3_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u265_s3_p2_q3_pc2_opt3", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s3_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u265_s3_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u265_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s3_p2_q3_1", "成交", "chéngjiāo", "sepakat transaksi / deal"),
            MatchPairItem("u265_s3_p2_q3_2", "一流", "yīliú", "kelas satu / terbaik"),
            MatchPairItem("u265_s3_p2_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s3_p2_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepakat transaksi / deal",
        sentenceWithBlank = "成交 (________)",
        targetHanzi = "成交",
        targetPinyin = "chéngjiāo",
        correctAnswer = "chengjiao",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "j", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "成交"
    ),
    Exercise(
        id = "u265_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelas satu / terbaik",
        sentenceWithBlank = "一流 (________)",
        targetHanzi = "一流",
        targetPinyin = "yīliú",
        correctAnswer = "yiliu",
        keyboardKeys = listOf("y", "i", "l", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "一流"
    ),
    Exercise(
        id = "u265_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 医院的 医疗 设备和 服务 都是 一流 的",
        targetPinyin = "Zhèjiā yīyuànde yīliáo shèbèihé fúwù dōushì yīliú de",
        targetTranslation = "Peralatan medis dan layanan rumah sakit ini semuanya kelas satu.",
        options = listOf(
            "Peralatan medis dan layanan rumah sakit ini semuanya kelas satu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Peralatan medis dan layanan rumah sakit ini semuanya kelas satu.",
        audioToSpeak = "这家医院的医疗设备和服务都是一流的。"
    ),
    Exercise(
        id = "u265_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商家 承诺 七天 无理由 退换货 很 有 保障",
        targetPinyin = "Shāngjiā chéngnuò qītiān wúlǐyóu tuìhuànhuò hěn yǒu bǎozhàng",
        targetTranslation = "Penjual menjanjikan pengembalian tujuh hari tanpa syarat, sangat terjamin.",
        options = listOf(
            "Penjual menjanjikan pengembalian tujuh hari tanpa syarat, sangat terjamin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penjual menjanjikan pengembalian tujuh hari tanpa syarat, sangat terjamin.",
        audioToSpeak = "商家承诺七天无理由退换货很有保障。"
    ),
    Exercise(
        id = "u265_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 医院的 医疗 设备和 服务 都是 一流 的",
        targetPinyin = "Zhèjiā yīyuànde yīliáo shèbèihé fúwù dōushì yīliú de",
        targetTranslation = "Peralatan medis dan layanan rumah sakit ini semuanya kelas satu.",
        sentenceWithBlank = "Arti dari 「成交」 adalah ________.",
        options = listOf("melestarikan & meneruskan", "mewarisi", "sepakat transaksi", "belajar dari pengalaman lain"),
        correctAnswer = "sepakat transaksi",
        audioToSpeak = "这家医院的医疗设备和服务都是一流的。"
    ),
    Exercise(
        id = "u265_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peralatan medis dan layanan rumah sakit ini semuanya kelas satu.",
        targetHanzi = "这家 医院的 医疗 设备和 服务 都是 一流 的",
        targetPinyin = "Zhèjiā yīyuànde yīliáo shèbèihé fúwù dōushì yīliú de",
        wordChips = listOf("都是:dōushì", "的:de", "这家:Zhèjiā", "医院的:yīyuànde", "服务:fúwù", "一流:yīliú", "医疗:yīliáo", "设备和:shèbèihé"),
        correctAnswer = "这家,医院的,医疗,设备和,服务,都是,一流,的",
        illustrationRes = 0,
        audioToSpeak = "这家医院的医疗设备和服务都是一流的。"
    ),
    Exercise(
        id = "u265_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Penjual menjanjikan pengembalian tujuh hari tanpa syarat, sangat terjamin.",
        targetHanzi = "商家 承诺 七天 无理由 退换货 很 有 保障",
        targetPinyin = "Shāngjiā chéngnuò qītiān wúlǐyóu tuìhuànhuò hěn yǒu bǎozhàng",
        wordChips = listOf("无理由:wúlǐyóu", "很:hěn", "保障:bǎozhàng", "七天:qītiān", "商家:Shāngjiā", "退换货:tuìhuànhuò", "承诺:chéngnuò", "有:yǒu"),
        correctAnswer = "商家,承诺,七天,无理由,退换货,很,有,保障",
        audioToSpeak = "商家承诺七天无理由退换货很有保障。"
    )
)
