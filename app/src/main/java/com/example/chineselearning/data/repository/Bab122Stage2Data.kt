package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 122 (New HSK 5) — Stage 2: 货物, 买卖, 闹钟, 省
val bab122Stage2Part1Exercises = listOf(
    Exercise(
        id = "u122_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货物",
        targetPinyin = "huòwù",
        targetTranslation = "barang dagangan",
        correctAnswer = "barang dagangan",
        audioToSpeak = "货物",
        pictureOptions = listOf(
            PictureOption("u122_s2_p1_q1_o_1", "barang dagangan", "", R.drawable.art_etq_gift, true),
            PictureOption("u122_s2_p1_q1_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u122_s2_p1_q1_o_3", "makanan", "", R.drawable.art_food_rice, false),
            PictureOption("u122_s2_p1_q1_o_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u122_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买卖",
        targetPinyin = "mǎimai",
        targetTranslation = "jual beli / usaha",
        correctAnswer = "jual beli / usaha",
        audioToSpeak = "买卖",
        pictureOptions = listOf(
            PictureOption("u122_s2_p1_q2_o_1", "jual beli / usaha", "", R.drawable.art_two_friends, true),
            PictureOption("u122_s2_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u122_s2_p1_q2_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u122_s2_p1_q2_o_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),

    Exercise(
        id = "u122_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s2_p1_q3_1", "货物", "huòwù", "barang dagangan"),
            MatchPairItem("u122_s2_p1_q3_2", "买卖", "mǎimai", "jual beli / usaha"),
            MatchPairItem("u122_s2_p1_q3_3", "物流", "wùliú", "logistik"),
            MatchPairItem("u122_s2_p1_q3_4", "公平", "gōngpíng", "adil")
        )
    ),

    Exercise(
        id = "u122_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barang dagangan",
        sentenceWithBlank = "货物 (________)",
        targetHanzi = "货物",
        targetPinyin = "huòwù",
        correctAnswer = "huowu",
        keyboardKeys = listOf("h", "u", "o", "w", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "货物"
    ),

    Exercise(
        id = "u122_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jual beli / usaha",
        sentenceWithBlank = "买卖 (________)",
        targetHanzi = "买卖",
        targetPinyin = "mǎimai",
        correctAnswer = "maimai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "买卖"
    ),

    Exercise(
        id = "u122_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 批 刚 运到 的 货物 质量 经过 了 严格 检验",
        targetPinyin = "Zhè pī gāng yùndào de huòwù zhìliàng jīngguò le yángé jiǎnyàn",
        targetTranslation = "Kualitas kiriman barang dagangan yang baru tiba ini telah melewati pemeriksaan ketat.",
        options = listOf(
            "Kualitas kiriman barang dagangan yang baru tiba ini telah melewati pemeriksaan ketat.",
            "Jadwal keberangkatan kereta malam ini telah diumumkan di papan informasi.",
            "Menu hidangan spesial pekan ini telah disiapkan oleh kepala koki restoran.",
            "Koleksi buku terbaru bulan ini telah disusun rapi di lantai dua perpustakaan."
        ),
        correctAnswer = "Kualitas kiriman barang dagangan yang baru tiba ini telah melewati pemeriksaan ketat.",
        audioToSpeak = "这批刚运到的货物质量经过了严格检验。"
    ),

    Exercise(
        id = "u122_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 家 世代 做 茶叶 买卖 生意 一直 很 兴隆",
        targetPinyin = "Tāmen jiā shìdài zuò cháyè mǎimai shēngyi yìzhí hěn xīnglóng",
        targetTranslation = "Keluarga mereka turun-temurun menjalankan usaha jual beli teh dan selalu ramai.",
        options = listOf(
            "Keluarga mereka turun-temurun menjalankan usaha jual beli teh dan selalu ramai.",
            "Keluarga mereka setiap musim gugur pergi mendaki gunung di luar kota.",
            "Keluarga mereka sangat gemar mengoleksi keramik antik dari berbagai daerah.",
            "Keluarga mereka rutin mengadakan makan malam bersama setiap hari Minggu."
        ),
        correctAnswer = "Keluarga mereka turun-temurun menjalankan usaha jual beli teh dan selalu ramai.",
        audioToSpeak = "他们家世代做茶叶买卖生意一直很兴隆。"
    ),

    Exercise(
        id = "u122_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "诚信 经营 是 做 好 买卖 最 基本 的 原则",
        targetPinyin = "Chéngxìn jīngyíng shì zuò hǎo mǎimai zuì jīběn de yuánzé",
        targetTranslation = "Berusaha dengan jujur adalah prinsip paling dasar dalam berdagang.",
        sentenceWithBlank = "Berusaha dengan jujur adalah prinsip paling dasar dalam ________.",
        options = listOf("berdagang", "berjemur", "menulis", "bernyanyi"),
        correctAnswer = "berdagang",
        audioToSpeak = "诚信经营是做好买卖最基本的原则。"
    ),

    Exercise(
        id = "u122_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh barang dagangan sudah dikirim ke gudang cabang kemarin.",
        targetHanzi = "所有 货物 已经 顺利 送到 仓库",
        targetPinyin = "Suǒyǒu huòwù yǐjīng shùnlì sòngdào cāngkù",
        wordChips = listOf("所有:Suǒyǒu", "货物:huòwù", "已经:yǐjīng", "顺利:shùnlì", "送到:sòngdào", "仓库:cāngkù"),
        correctAnswer = "所有,货物,已经,顺利,送到,仓库",
        illustrationRes = 0,
        audioToSpeak = "所有货物已经顺利送到仓库。"
    ),

    Exercise(
        id = "u122_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Transaksi jual beli ini menguntungkan kedua belah pihak secara adil.",
        targetHanzi = "这 笔 买卖 非常 公平 合理",
        targetPinyin = "Zhè bǐ mǎimai fēicháng gōngpíng hélǐ",
        wordChips = listOf("这:Zhè", "笔:bǐ", "买卖:mǎimai", "非常:fēicháng", "公平:gōngpíng", "合理:hélǐ"),
        correctAnswer = "这,笔,买卖,非常,公平,合理",
        audioToSpeak = "这笔买卖非常公平合理。"
    )
)

val bab122Stage2Part2Exercises = listOf(
    Exercise(
        id = "u122_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闹钟",
        targetPinyin = "nàozhōng",
        targetTranslation = "jam beker",
        correctAnswer = "jam beker",
        audioToSpeak = "闹钟",
        pictureOptions = listOf(
            PictureOption("u122_s2_p2_q1_o_1", "jam beker", "", R.drawable.art_time_clock, true),
            PictureOption("u122_s2_p2_q1_o_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u122_s2_p2_q1_o_3", "kalender", "", R.drawable.art_cal_week_cycle, false),
            PictureOption("u122_s2_p2_q1_o_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u122_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省",
        targetPinyin = "shěng",
        targetTranslation = "menghemat / provinsi",
        correctAnswer = "menghemat / provinsi",
        audioToSpeak = "省",
        pictureOptions = listOf(
            PictureOption("u122_s2_p2_q2_o_1", "menghemat / provinsi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u122_s2_p2_q2_o_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u122_s2_p2_q2_o_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u122_s2_p2_q2_o_4", "kereta api", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u122_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s2_p2_q3_1", "闹钟", "nàozhōng", "jam beker"),
            MatchPairItem("u122_s2_p2_q3_2", "省", "shěng", "menghemat"),
            MatchPairItem("u122_s2_p2_q3_3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u122_s2_p2_q3_4", "省钱", "shěngqián", "hemat uang")
        )
    ),

    Exercise(
        id = "u122_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam beker",
        sentenceWithBlank = "闹钟 (________)",
        targetHanzi = "闹钟",
        targetPinyin = "nàozhōng",
        correctAnswer = "naozhong",
        keyboardKeys = listOf("n", "a", "o", "z", "h", "g", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "闹钟"
    ),

    Exercise(
        id = "u122_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghemat / provinsi",
        sentenceWithBlank = "省 (________)",
        targetHanzi = "省",
        targetPinyin = "shěng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "省"
    ),

    Exercise(
        id = "u122_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 不 错过 早班 飞机 我 定 了 六点 的 闹钟",
        targetPinyin = "Wèile bù cuòguò zǎobān fēijī wǒ dìng le liùdiǎn de nàozhōng",
        targetTranslation = "Agar tidak ketinggalan pesawat pagi, saya menyetel jam beker pukul enam.",
        options = listOf(
            "Agar tidak ketinggalan pesawat pagi, saya menyetel jam beker pukul enam.",
            "Agar tidak kedinginan di gunung, saya membawa mantel tebal dan syal wol.",
            "Agar tidak lupa jadwal rapat, saya mencatat semua agenda di kalender meja.",
            "Agar tidak kehausan saat lari, saya menyiapkan botol air minum di tas."
        ),
        correctAnswer = "Agar tidak ketinggalan pesawat pagi, saya menyetel jam beker pukul enam.",
        audioToSpeak = "为了不错过早班飞机我定了六点的闹钟。"
    ),

    Exercise(
        id = "u122_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 地铁 上班 比 开车 既 省 时间 又 省 钱",
        targetPinyin = "Zuò dìtiě shàngbān bǐ kāichē jì shěng shíjiān yòu shěng qián",
        targetTranslation = "Naik kereta bawah tanah ke kantor lebih hemat waktu sekaligus hemat uang dibanding menyetir.",
        options = listOf(
            "Naik kereta bawah tanah ke kantor lebih hemat waktu sekaligus hemat uang dibanding menyetir.",
            "Memasak sendiri di rumah terasa lebih sehat sekaligus hangat dibanding jajan di luar.",
            "Belajar berkelompok terasa lebih seru sekaligus cepat paham dibanding sendiri.",
            "Berjalan kaki pagi hari terasa lebih segar sekaligus menyehatkan bagi tubuh."
        ),
        correctAnswer = "Naik kereta bawah tanah ke kantor lebih hemat waktu sekaligus hemat uang dibanding menyetir.",
        audioToSpeak = "坐地铁上班比开车既省时间又省钱。"
    ),

    Exercise(
        id = "u122_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 早上 闹钟 一 响 我 就 立刻 起床 锻炼",
        targetPinyin = "Měitiān zǎoshang nàozhōng yì xiǎng wǒ jiù lìkè qǐchuáng duànliàn",
        targetTranslation = "Setiap pagi begitu jam beker berbunyi, saya langsung bangun berolahraga.",
        sentenceWithBlank = "Setiap pagi begitu ________ berbunyi, saya langsung bangun berolahraga.",
        options = listOf("jam beker", "minimarket", "ongkos kirim", "diskon"),
        correctAnswer = "jam beker",
        audioToSpeak = "每天早上闹钟一响我就立刻起床锻炼。"
    ),

    Exercise(
        id = "u122_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memakai lampu hemat energi membantu kita menghemat banyak listrik.",
        targetHanzi = "用 节能灯 可以 省 不少 电",
        targetPinyin = "Yòng jiénéngdēng kěyǐ shěng bùshǎo diàn",
        wordChips = listOf("用:Yòng", "节能灯:jiénéngdēng", "可以:kěyǐ", "省:shěng", "不少:bùshǎo", "电:diàn"),
        correctAnswer = "用,节能灯,可以,省,不少,电",
        illustrationRes = 0,
        audioToSpeak = "用节能灯可以省不少电。"
    ),

    Exercise(
        id = "u122_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan lupa menyetel jam beker sebelum tidur malam ini.",
        targetHanzi = "睡前 别 忘了 定 好 闹钟",
        targetPinyin = "Shuìqián bié wàngle dìng hǎo nàozhōng",
        wordChips = listOf("睡前:Shuìqián", "别:bié", "忘了:wàngle", "定:dìng", "好:hǎo", "闹钟:nàozhōng"),
        correctAnswer = "睡前,别,忘了,定,好,闹钟",
        audioToSpeak = "睡前别忘了定好闹钟。"
    )
)
