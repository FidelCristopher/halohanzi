package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab202Stage5Part1Exercises = listOf(
    Exercise(
        id = "u202_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请到三号窗口办理退票手续",
        targetPinyin = "Qǐng dào sān hào chuāngkǒu bànlǐ tuìpiào shǒuxù",
        targetTranslation = "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
        dialogueSpeakerText = "买这台电脑可以选择分期付款",
        dialogueSpeakerPinyin = "Mǎi zhè tái diànnǎo kěyǐ xuǎnzé fēnqī fùkuǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("窗口:chuāngkǒu", "请:Qǐng", "三:sān", "号:hào", "办理:bànlǐ", "退票:tuìpiào", "到:dào", "手续:shǒuxù"),
        correctAnswer = "请,到,三,号,窗口,办理,退票,手续",
        audioToSpeak = "请到三号窗口办理退票手续"
    ),
    Exercise(
        id = "u202_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "买这台电脑可以选择分期付款",
        targetPinyin = "Mǎi zhè tái diànnǎo kěyǐ xuǎnzé fēnqī fùkuǎn",
        targetTranslation = "Membeli komputer ini bisa memilih pembayaran cicilan.",
        dialogueSpeakerText = "请到三号窗口办理退票手续",
        dialogueSpeakerPinyin = "Qǐng dào sān hào chuāngkǒu bànlǐ tuìpiào shǒuxù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("台:tái", "这:zhè", "分期:fēnqī", "电脑:diànnǎo", "选择:xuǎnzé", "买:Mǎi", "付款:fùkuǎn", "可以:kěyǐ"),
        correctAnswer = "买,这,台,电脑,可以,选择,分期,付款",
        audioToSpeak = "买这台电脑可以选择分期付款"
    ),
    Exercise(
        id = "u202_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请到三号窗口办理退票手续",
        targetPinyin = "Qǐng dào sān hào chuāngkǒu bànlǐ tuìpiào shǒuxù",
        targetTranslation = "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
        sentenceWithBlank = "____ 到 三 号 窗口 办理 退票 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "手续:shǒuxù", "窗口:chuāngkǒu", "三:sān"),
        correctAnswer = "请,手续",
        audioToSpeak = "请到三号窗口办理退票手续"
    ),
    Exercise(
        id = "u202_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "买这台电脑可以选择分期付款",
        targetPinyin = "Mǎi zhè tái diànnǎo kěyǐ xuǎnzé fēnqī fùkuǎn",
        targetTranslation = "Membeli komputer ini bisa memilih pembayaran cicilan.",
        sentenceWithBlank = "____ 这 台 电脑 可以 选择 分期 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("买:Mǎi", "付款:fùkuǎn", "台:tái", "这:zhè"),
        correctAnswer = "买,付款",
        audioToSpeak = "买这台电脑可以选择分期付款"
    ),
    Exercise(
        id = "u202_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗口",
        targetPinyin = "chuāngkǒu",
        targetTranslation = "loket / jendela",
        correctAnswer = "loket / jendela",
        audioToSpeak = "窗口",
        pictureOptions = listOf(
            PictureOption("u202_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u202_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u202_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u202_s5_p1_opt1_1", "loket / jendela", "", R.drawable.art_trans_train_station, true)
        )
    ),

    Exercise(
        id = "u202_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分期",
        targetPinyin = "fēnqī",
        targetTranslation = "cicilan / bertahap",
        correctAnswer = "cicilan / bertahap",
        audioToSpeak = "分期",
        pictureOptions = listOf(
            PictureOption("u202_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u202_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u202_s5_p1_opt2_1", "cicilan / bertahap", "", R.drawable.art_pay_cashier, true),
            PictureOption("u202_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u202_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赔偿",
        targetPinyin = "péicháng",
        targetTranslation = "mengganti rugi",
        correctAnswer = "mengganti rugi",
        audioToSpeak = "赔偿",
        pictureOptions = listOf(
            PictureOption("u202_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u202_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u202_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u202_s5_p1_q3_pc1_opt3", "mengganti rugi", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u202_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s5_p1_m3_1", "窗口", "chuāngkǒu", "loket / jendela"),
            MatchPairItem("u202_s5_p1_m3_2", "分期", "fēnqī", "cicilan / bertahap"),
            MatchPairItem("u202_s5_p1_m3_3", "赔偿", "péicháng", "mengganti rugi")
        )
    ),

    Exercise(
        id = "u202_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "loket / jendela",
        sentenceWithBlank = "窗口 (________)",
        targetHanzi = "窗口",
        targetPinyin = "chuāngkǒu",
        correctAnswer = "chuangkou",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "k", "o", "e", "i", "s", "t"),
        audioToSpeak = "窗口"
    ),

    Exercise(
        id = "u202_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cicilan / bertahap",
        sentenceWithBlank = "分期 (________)",
        targetHanzi = "分期",
        targetPinyin = "fēnqī",
        correctAnswer = "fenqi",
        keyboardKeys = listOf("f", "e", "n", "q", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分期"
    ),

    Exercise(
        id = "u202_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 到 三 号 窗口 办理 退票 手续",
        targetPinyin = "Qǐng dào sān hào chuāngkǒu bànlǐ tuìpiào shǒuxù",
        targetTranslation = "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
        correctAnswer = "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
        audioToSpeak = "请到三号窗口办理退票手续",
        options = listOf(
            "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
            "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah.",
            "Kami mendekorasi ruang kelas dengan sangat hangat.",
            "Ibu membeli sepotong kain katun yang lembut."
        )
    ),

    Exercise(
        id = "u202_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "买 这 台 电脑 可以 选择 分期 付款",
        targetPinyin = "Mǎi zhè tái diànnǎo kěyǐ xuǎnzé fēnqī fùkuǎn",
        targetTranslation = "Membeli komputer ini bisa memilih pembayaran cicilan.",
        correctAnswer = "Membeli komputer ini bisa memilih pembayaran cicilan.",
        illustrationRes = 0,
        audioToSpeak = "买这台电脑可以选择分期付款",
        options = listOf(
            "Membeli komputer ini bisa memilih pembayaran cicilan.",
            "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli.",
            "Museum adalah jendela penting untuk mengenal sebuah kota.",
            "Makan siang ini meski sederhana tetapi sangat lezat."
        )
    ),

    Exercise(
        id = "u202_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
        targetHanzi = "请 到 三 号 窗口 办理 退票 手续",
        targetPinyin = "Qǐng dào sān hào chuāngkǒu bànlǐ tuìpiào shǒuxù",
        wordChips = listOf("窗口:chuāngkǒu", "请:Qǐng", "三:sān", "号:hào", "办理:bànlǐ", "退票:tuìpiào", "到:dào", "手续:shǒuxù"),
        correctAnswer = "请,到,三,号,窗口,办理,退票,手续",
        illustrationRes = 0,
        audioToSpeak = "请到三号窗口办理退票手续"
    ),

    Exercise(
        id = "u202_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membeli komputer ini bisa memilih pembayaran cicilan.",
        targetHanzi = "买 这 台 电脑 可以 选择 分期 付款",
        targetPinyin = "Mǎi zhè tái diànnǎo kěyǐ xuǎnzé fēnqī fùkuǎn",
        wordChips = listOf("台:tái", "这:zhè", "分期:fēnqī", "电脑:diànnǎo", "选择:xuǎnzé", "买:Mǎi", "付款:fùkuǎn", "可以:kěyǐ"),
        correctAnswer = "买,这,台,电脑,可以,选择,分期,付款",
        audioToSpeak = "买这台电脑可以选择分期付款"
    )
)

val bab202Stage5Part2Exercises = listOf(
    Exercise(
        id = "u202_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分期",
        targetPinyin = "fēnqī",
        targetTranslation = "cicilan / bertahap",
        correctAnswer = "cicilan / bertahap",
        audioToSpeak = "分期",
        pictureOptions = listOf(
            PictureOption("u202_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u202_s5_p2_opt1_1", "cicilan / bertahap", "", R.drawable.art_pay_cashier, true),
            PictureOption("u202_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u202_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u202_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赔偿",
        targetPinyin = "péicháng",
        targetTranslation = "mengganti rugi",
        correctAnswer = "mengganti rugi",
        audioToSpeak = "赔偿",
        pictureOptions = listOf(
            PictureOption("u202_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u202_s5_p2_opt2_1", "mengganti rugi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u202_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u202_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u202_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗口",
        targetPinyin = "chuāngkǒu",
        targetTranslation = "loket / jendela",
        correctAnswer = "loket / jendela",
        audioToSpeak = "窗口",
        pictureOptions = listOf(
            PictureOption("u202_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u202_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u202_s5_p2_q3_pc1_opt4", "loket / jendela", "", R.drawable.art_trans_train_station, true),
            PictureOption("u202_s5_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u202_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s5_p2_m3_1", "窗口", "chuāngkǒu", "loket / jendela"),
            MatchPairItem("u202_s5_p2_m3_2", "分期", "fēnqī", "cicilan / bertahap"),
            MatchPairItem("u202_s5_p2_m3_3", "赔偿", "péicháng", "mengganti rugi")
        )
    ),

    Exercise(
        id = "u202_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cicilan / bertahap",
        sentenceWithBlank = "分期 (________)",
        targetHanzi = "分期",
        targetPinyin = "fēnqī",
        correctAnswer = "fenqi",
        keyboardKeys = listOf("f", "e", "n", "q", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分期"
    ),

    Exercise(
        id = "u202_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengganti rugi",
        sentenceWithBlank = "赔偿 (________)",
        targetHanzi = "赔偿",
        targetPinyin = "péicháng",
        correctAnswer = "peichang",
        keyboardKeys = listOf("p", "e", "i", "c", "h", "a", "n", "g", "o", "u", "s", "t"),
        audioToSpeak = "赔偿"
    ),

    Exercise(
        id = "u202_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快递 弄丢 了 包裹 同意 按 原价 赔偿",
        targetPinyin = "Kuàidì nòngdiū le bāoguǒ tóngyì àn yuánjià péicháng",
        targetTranslation = "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli.",
        correctAnswer = "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli.",
        audioToSpeak = "快递弄丢了包裹同意按原价赔偿",
        options = listOf(
            "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli.",
            "Kami mendekorasi ruang kelas dengan sangat hangat.",
            "Ibu membeli sepotong kain katun yang lembut.",
            "Jembatan batu ini meski tua tetapi masih sangat kokoh."
        )
    ),

    Exercise(
        id = "u202_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "博物馆 是 了解 一 座 城市 的 重要 窗口",
        targetPinyin = "Bówùguǎn shì liǎojiě yí zuò chéngshì de zhòngyào chuāngkǒu",
        targetTranslation = "Museum adalah jendela penting untuk mengenal sebuah kota.",
        correctAnswer = "Museum adalah jendela penting untuk mengenal sebuah kota.",
        illustrationRes = 0,
        audioToSpeak = "博物馆是了解一座城市的重要窗口",
        options = listOf(
            "Museum adalah jendela penting untuk mengenal sebuah kota.",
            "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli.",
            "Makan siang ini meski sederhana tetapi sangat lezat.",
            "Sikat gigi pagi malam bisa menjaga kesehatan rongga mulut."
        )
    ),

    Exercise(
        id = "u202_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli.",
        targetHanzi = "快递 弄丢 了 包裹 同意 按 原价 赔偿",
        targetPinyin = "Kuàidì nòngdiū le bāoguǒ tóngyì àn yuánjià péicháng",
        wordChips = listOf("同意:tóngyì", "快递:Kuàidì", "包裹:bāoguǒ", "赔偿:péicháng", "弄丢:nòngdiū", "原价:yuánjià", "了:le", "按:àn"),
        correctAnswer = "快递,弄丢,了,包裹,同意,按,原价,赔偿",
        illustrationRes = 0,
        audioToSpeak = "快递弄丢了包裹同意按原价赔偿"
    ),

    Exercise(
        id = "u202_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Museum adalah jendela penting untuk mengenal sebuah kota.",
        targetHanzi = "博物馆 是 了解 一 座 城市 的 重要 窗口",
        targetPinyin = "Bówùguǎn shì liǎojiě yí zuò chéngshì de zhòngyào chuāngkǒu",
        wordChips = listOf("了解:liǎojiě", "窗口:chuāngkǒu", "是:shì", "重要:zhòngyào", "座:zuò", "的:de", "一:yí", "博物馆:Bówùguǎn", "城市:chéngshì"),
        correctAnswer = "博物馆,是,了解,一,座,城市,的,重要,窗口",
        audioToSpeak = "博物馆是了解一座城市的重要窗口"
    )
)
