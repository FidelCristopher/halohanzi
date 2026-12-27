package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage3Part1Exercises = listOf(
    Exercise(
        id = "u167_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路线",
        targetPinyin = "lùxiàn",
        targetTranslation = "rute / jalur",
        correctAnswer = "rute / jalur",
        audioToSpeak = "路线",
        pictureOptions = listOf(
            PictureOption("u167_s3_p1_opt1_1", "rute / jalur", "", R.drawable.art_trans_go, true),
            PictureOption("u167_s3_p1_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u167_s3_p1_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u167_s3_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u167_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅行社",
        targetPinyin = "lǚxíngshè",
        targetTranslation = "biro perjalanan",
        correctAnswer = "biro perjalanan",
        audioToSpeak = "旅行社",
        pictureOptions = listOf(
            PictureOption("u167_s3_p1_opt2_1", "biro perjalanan", "", R.drawable.art_tour_travel, true),
            PictureOption("u167_s3_p1_opt2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u167_s3_p1_opt2_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u167_s3_p1_opt2_4", "mal", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u167_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s3_p1_m3_1", "路线", "lùxiàn", "rute / jalur"),
            MatchPairItem("u167_s3_p1_m3_2", "旅行社", "lǚxíngshè", "biro perjalanan"),
            MatchPairItem("u167_s3_p1_m3_3", "输入", "shūrù", "memasukkan / input"),
            MatchPairItem("u167_s3_p1_m3_4", "铁路", "tiělù", "rel kereta api")
        )
    ),

    Exercise(
        id = "u167_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rute / jalur",
        sentenceWithBlank = "路线 (________)",
        targetHanzi = "路线",
        targetPinyin = "lùxiàn",
        correctAnswer = "luxian",
        keyboardKeys = listOf("l", "u", "x", "i", "a", "n", "s", "h", "e", "t", "r", "g"),
        audioToSpeak = "路线"
    ),

    Exercise(
        id = "u167_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biro perjalanan",
        sentenceWithBlank = "旅行社 (________)",
        targetHanzi = "旅行社",
        targetPinyin = "lǚxíngshè",
        correctAnswer = "luxingshe",
        keyboardKeys = listOf("l", "u", "x", "i", "n", "g", "s", "h", "e", "a", "t", "r"),
        audioToSpeak = "旅行社"
    ),

    Exercise(
        id = "u167_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 前 我们 在 地图 上 规划 了 最佳 路线 。",
        targetPinyin = "Chūfā qián wǒmen zài dìtú shàng guīhuà le zuìjiā lùxiàn .",
        targetTranslation = "Sebelum berangkat, kami merencanakan rute terbaik di peta.",
        correctAnswer = "Sebelum berangkat, kami merencanakan rute terbaik di peta.",
        audioToSpeak = "出发前我们在地图上规划了最佳路线。",
        options = listOf(
            "Sebelum berangkat, kami merencanakan rute terbaik di peta.",
            "Biro perjalanan itu menyediakan paket wisata keluarga yang lengkap.",
            "Silakan masukkan kata sandi akun Anda sebelum memesan tiket.",
            "Jalur rel kereta api baru itu melewati daerah pegunungan."
        )
    ),

    Exercise(
        id = "u167_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 旅行社 的 服务 热情 周到 ， 口碑 很 好 。",
        targetPinyin = "Zhè jiā lǚxíngshè de fúwù rèqíng zhōudào , kǒubēi hěn hǎo .",
        targetTranslation = "Pelayanan biro perjalanan ini ramah dan teliti, reputasinya sangat baik.",
        correctAnswer = "Pelayanan biro perjalanan ini ramah dan teliti, reputasinya sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "这家旅行社的服务热情周到，口碑很好。",
        options = listOf(
            "Pelayanan biro perjalanan ini ramah dan teliti, reputasinya sangat baik.",
            "Rute bus wisata ini berhenti di setiap tempat bersejarah.",
            "Mesin tiket otomatis ini mendukung pembayaran dengan kartu.",
            "Kereta api barang melintas di jalur rel utama malam ini."
        )
    ),

    Exercise(
        id = "u167_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena jalan di depan sedang diperbaiki, kita harus mengganti rute.",
        targetHanzi = "前面 修路 ， 我们 必须 改变 行车 路线 。",
        targetPinyin = "Qiánmiàn xiūlù , wǒmen bìxū gǎibiàn xíngchē lùxiàn .",
        wordChips = listOf("前面:Qiánmiàn", "修路:xiūlù", "，:,", "我们:wǒmen", "必须:bìxū", "改变:gǎibiàn", "行车:xíngchē", "路线:lùxiàn", "。:."),
        correctAnswer = "前面,修路,，,我们,必须,改变,行车,路线,。",
        illustrationRes = 0,
        audioToSpeak = "前面修路，我们必须改变行车路线。"
    ),

    Exercise(
        id = "u167_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua saya mendaftar rombongan wisata melalui biro perjalanan terkenal.",
        targetHanzi = "父母 通过 知名 旅行社 报名 了 旅游团 。",
        targetPinyin = "Fùmǔ tōngguò zhīmíng lǚxíngshè bàomíng le lǚyóutuán .",
        wordChips = listOf("父母:Fùmǔ", "通过:tōngguò", "知名:zhīmíng", "旅行社:lǚxíngshè", "报名:bàomíng", "了:le", "旅游团:lǚyóutuán", "。:."),
        correctAnswer = "父母,通过,知名,旅行社,报名,了,旅游团,。",
        audioToSpeak = "父母通过知名旅行社报名了旅游团。"
    ),

    Exercise(
        id = "u167_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biro perjalanan ini menyusun beberapa rute wisata alam yang menarik.",
        targetHanzi = "旅行社 设计 了 几 条 精彩 的 旅游 路线 。",
        targetPinyin = "Lǚxíngshè shèjì le jǐ tiáo jīngcǎi de lǚyóu lùxiàn .",
        wordChips = listOf("旅行社:Lǚxíngshè", "设计:shèjì", "了:le", "几:jǐ", "条:tiáo", "精彩:jīngcǎi", "的:de", "旅游:lǚyóu", "路线:lùxiàn", "。:."),
        correctAnswer = "旅行社,设计,了,几,条,精彩,的,旅游,路线,。",
        audioToSpeak = "旅行社设计了几条精彩的旅游路线。"
    )
)

val bab167Stage3Part2Exercises = listOf(
    Exercise(
        id = "u167_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "输入",
        targetPinyin = "shūrù",
        targetTranslation = "memasukkan / input",
        correctAnswer = "memasukkan / input",
        audioToSpeak = "输入",
        pictureOptions = listOf(
            PictureOption("u167_s3_p2_opt1_1", "memasukkan / input", "", R.drawable.art_digi_internet, true),
            PictureOption("u167_s3_p2_opt1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u167_s3_p2_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u167_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u167_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铁路",
        targetPinyin = "tiělù",
        targetTranslation = "rel kereta api",
        correctAnswer = "rel kereta api",
        audioToSpeak = "铁路",
        pictureOptions = listOf(
            PictureOption("u167_s3_p2_opt2_1", "rel kereta api", "", R.drawable.art_trans_train_station, true),
            PictureOption("u167_s3_p2_opt2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u167_s3_p2_opt2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u167_s3_p2_opt2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u167_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s3_p2_m3_1", "输入", "shūrù", "memasukkan / input"),
            MatchPairItem("u167_s3_p2_m3_2", "铁路", "tiělù", "rel kereta api"),
            MatchPairItem("u167_s3_p2_m3_3", "路线", "lùxiàn", "rute / jalur"),
            MatchPairItem("u167_s3_p2_m3_4", "旅行社", "lǚxíngshè", "biro perjalanan")
        )
    ),

    Exercise(
        id = "u167_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasukkan / input",
        sentenceWithBlank = "输入 (________)",
        targetHanzi = "输入",
        targetPinyin = "shūrù",
        correctAnswer = "shuru",
        keyboardKeys = listOf("s", "h", "u", "r", "t", "i", "e", "l", "x", "a", "n", "g"),
        audioToSpeak = "输入"
    ),

    Exercise(
        id = "u167_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rel kereta api",
        sentenceWithBlank = "铁路 (________)",
        targetHanzi = "铁路",
        targetPinyin = "tiělù",
        correctAnswer = "tielu",
        keyboardKeys = listOf("t", "i", "e", "l", "u", "s", "h", "r", "x", "a", "n", "g"),
        audioToSpeak = "铁路"
    ),

    Exercise(
        id = "u167_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 导航 软件 中 输入 目的地 的 地址 。",
        targetPinyin = "Qǐng zài dǎoháng ruǎnjiàn zhōng shūrù mùdìdì de dìzhǐ .",
        targetTranslation = "Silakan masukkan alamat tujuan di aplikasi navigasi.",
        correctAnswer = "Silakan masukkan alamat tujuan di aplikasi navigasi.",
        audioToSpeak = "请在导航软件中输入目的地的地址。",
        options = listOf(
            "Silakan masukkan alamat tujuan di aplikasi navigasi.",
            "Aplikasi peta ini dapat dipakai meski tanpa koneksi internet.",
            "Pembangunan rel kereta api cepat membantu ekonomi daerah.",
            "Rombongan wisata berkumpul di depan lobi hotel pagi ini."
        )
    ),

    Exercise(
        id = "u167_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 条 新 建 的 高速 铁路 缩短 了 两 地 的 距离 。",
        targetPinyin = "Zhè tiáo xīn jiàn de gāosù tiělù suōduǎn le liǎng dì de jùlí .",
        targetTranslation = "Jalur rel kereta cepat yang baru dibangun ini memperpendek jarak kedua daerah.",
        correctAnswer = "Jalur rel kereta cepat yang baru dibangun ini memperpendek jarak kedua daerah.",
        illustrationRes = 0,
        audioToSpeak = "这条新建的高速铁路缩短了两地的距离。",
        options = listOf(
            "Jalur rel kereta cepat yang baru dibangun ini memperpendek jarak kedua daerah.",
            "Harap periksa kembali nomor kartu identitas yang Anda masukkan.",
            "Biro perjalanan menawarkan diskon khusus bagi pemesan awal.",
            "Kami memilih rute yang lebih sepi agar terhindar dari macet."
        )
    ),

    Exercise(
        id = "u167_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah memasukkan nomor pemesanan, Anda dapat mencetak tiket kereta.",
        targetHanzi = "输入 订单 号 后 ， 你 就 可以 打印 车票 。",
        targetPinyin = "Shūrù dìngdān hào hòu , nǐ jiù kěyǐ dǎyìn chēpiào .",
        wordChips = listOf("输入:Shūrù", "订单:dìngdān", "号:hào", "后:hòu", "，:,", "你:nǐ", "就:jiù", "可以:kěyǐ", "打印:dǎyìn", "车票:chēpiào", "。:."),
        correctAnswer = "输入,订单,号,后,，,你,就,可以,打印,车票,。",
        illustrationRes = 0,
        audioToSpeak = "输入订单号后，你就可以打印车票。"
    ),

    Exercise(
        id = "u167_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jaringan rel kereta api nasional telah menghubungkan sebagian besar kota besar.",
        targetHanzi = "全国 铁路 网络 已经 连接 了 大多数 城市 。",
        targetPinyin = "Quánguó tiělù wǎngluò yǐjīng liánjiē le dàduōshù chéngshì .",
        wordChips = listOf("全国:Quánguó", "铁路:tiělù", "网络:wǎngluò", "已经:yǐjīng", "连接:liánjiē", "了:le", "大多数:dàduōshù", "城市:chéngshì", "。:."),
        correctAnswer = "全国,铁路,网络,已经,连接,了,大多数,城市,。",
        audioToSpeak = "全国铁路网络已经连接了大多数城市。"
    ),

    Exercise(
        id = "u167_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mohon berhati-hati agar tidak salah memasukkan nomor penerbangan saat memesan.",
        targetHanzi = "预订 时 请 注意 不要 输入 错误 的 航班号 。",
        targetPinyin = "Yùdìng shí qǐng zhùyì búyào shūrù cuòwù de hángbānhào .",
        wordChips = listOf("预订:Yùdìng", "时:shí", "请:qǐng", "注意:zhùyì", "不要:búyào", "输入:shūrù", "错误:cuòwù", "的:de", "航班号:hángbānhào", "。:."),
        correctAnswer = "预订,时,请,注意,不要,输入,错误,的,航班号,。",
        audioToSpeak = "预订时请注意不要输入错误的航班号。"
    )
)
