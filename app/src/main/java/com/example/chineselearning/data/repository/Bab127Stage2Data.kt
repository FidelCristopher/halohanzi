package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 127 (New HSK 5) — Stage 2: 摸, 拍摄, 碰, 抢
val bab127Stage2Part1Exercises = listOf(
    Exercise(
        id = "u127_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摸",
        targetPinyin = "mō",
        targetTranslation = "menyentuh / meraba",
        correctAnswer = "menyentuh / meraba",
        audioToSpeak = "摸",
        pictureOptions = listOf(
            PictureOption("u127_s2_p1_q1_o_1", "menyentuh / meraba", "", R.drawable.art_nature_flower, true),
            PictureOption("u127_s2_p1_q1_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u127_s2_p1_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u127_s2_p1_q1_o_4", "jam dinding", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u127_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍摄",
        targetPinyin = "pāishè",
        targetTranslation = "memotret / merekam",
        correctAnswer = "memotret / merekam",
        audioToSpeak = "拍摄",
        pictureOptions = listOf(
            PictureOption("u127_s2_p1_q2_o_1", "memotret / merekam", "", R.drawable.art_digi_camera, true),
            PictureOption("u127_s2_p1_q2_o_2", "internet", "", R.drawable.art_digi_internet, false),
            PictureOption("u127_s2_p1_q2_o_3", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u127_s2_p1_q2_o_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),

    Exercise(
        id = "u127_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s2_p1_q3_1", "摸", "mō", "menyentuh / meraba"),
            MatchPairItem("u127_s2_p1_q3_2", "拍摄", "pāishè", "memotret / merekam"),
            MatchPairItem("u127_s2_p1_q3_3", "展品", "zhǎnpǐn", "benda pameran"),
            MatchPairItem("u127_s2_p1_q3_4", "纪录片", "jìlùpiàn", "film dokumenter")
        )
    ),

    Exercise(
        id = "u127_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyentuh / meraba",
        sentenceWithBlank = "摸 (________)",
        targetHanzi = "摸",
        targetPinyin = "mō",
        correctAnswer = "mo",
        keyboardKeys = listOf("m", "o", "a", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "摸"
    ),

    Exercise(
        id = "u127_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotret / merekam",
        sentenceWithBlank = "拍摄 (________)",
        targetHanzi = "拍摄",
        targetPinyin = "pāishè",
        correctAnswer = "paishe",
        keyboardKeys = listOf("p", "a", "i", "s", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "拍摄"
    ),

    Exercise(
        id = "u127_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "参观 博物馆 时 请 文明 观展 不要 用 手 摸 文物",
        targetPinyin = "Cānguān bówùguǎn shí qǐng wénmíng guānzhǎn búyào yòng shǒu mō wénwù",
        targetTranslation = "Saat mengunjungi museum, harap menikmati pameran dengan tertib dan jangan menyentuh artefak.",
        options = listOf(
            "Saat mengunjungi museum, harap menikmati pameran dengan tertib dan jangan menyentuh artefak.",
            "Saat berkunjung ke perpustakaan, harap kembalikan buku yang selesai dibaca ke rak.",
            "Saat menonton pertunjukan teater, harap atur ponsel dalam mode hening selama acara.",
            "Saat berolahraga di taman, harap gunakan jalur khusus lari agar aman."
        ),
        correctAnswer = "Saat mengunjungi museum, harap menikmati pameran dengan tertib dan jangan menyentuh artefak.",
        audioToSpeak = "参观博物馆时请文明观展不要用手摸文物。"
    ),

    Exercise(
        id = "u127_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "摄影师 抓准 瞬间 拍摄 下 了 运动员 腾空 的 英姿",
        targetPinyin = "Shèyǐngshī zhuāzhǔn shùnjiān pāishè xià le yùndòngyuán téngkōng de yīngzī",
        targetTranslation = "Fotografer menangkap momen tepat untuk memotret gaya atlet yang melompat di udara.",
        options = listOf(
            "Fotografer menangkap momen tepat untuk memotret gaya atlet yang melompat di udara.",
            "Pelatih mencatat waktu tempuh setiap pelari di buku catatan pinggir lapangan.",
            "Wasit meniup peluit panjang menandai berakhirnya babak kedua pertandingan.",
            "Dokter tim memeriksa kondisi lutut pemain setelah pertandingan selesai."
        ),
        correctAnswer = "Fotografer menangkap momen tepat untuk memotret gaya atlet yang melompat di udara.",
        audioToSpeak = "摄影师抓准瞬间拍摄下了运动员腾空的英姿。"
    ),

    Exercise(
        id = "u127_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 部 介绍 传统 武术 的 纪录片 拍摄 得 非常 精彩",
        targetPinyin = "Zhè bù jièshào chuántǒng wǔshù de jìlùpiàn pāishè de fēicháng jīngcǎi",
        targetTranslation = "Film dokumenter yang memperkenalkan bela diri tradisional ini direkam dengan sangat memukau.",
        sentenceWithBlank = "Film dokumenter yang memperkenalkan bela diri tradisional ini ________ dengan sangat memukau.",
        options = listOf("direkam", "disentuh", "direbut", "dijatuhkan"),
        correctAnswer = "direkam",
        audioToSpeak = "这部介绍传统武术的纪录片拍摄得非常精彩。"
    ),

    Exercise(
        id = "u127_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu menyentuh dahi adik untuk memastikan demamnya sudah turun.",
        targetHanzi = "妈妈 摸 了 摸 弟弟 的 额头",
        targetPinyin = "Māma mō le mō dìdi de étóu",
        wordChips = listOf("妈妈:Māma", "摸:mō", "了:le", "摸:mō", "弟弟:dìdi", "的:de", "额头:étóu"),
        correctAnswer = "妈妈,摸,了,摸,弟弟,的,额头",
        illustrationRes = 0,
        audioToSpeak = "妈妈摸了摸弟弟的额头。"
    ),

    Exercise(
        id = "u127_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka pergi ke pegunungan untuk merekam pemandangan alam musim gugur.",
        targetHanzi = "他们 去 山里 拍摄 秋天 风景",
        targetPinyin = "Tāmen qù shānlǐ pāishè qiūtiān fēngjǐng",
        wordChips = listOf("他们:Tāmen", "去:qù", "山里:shānlǐ", "拍摄:pāishè", "秋天:qiūtiān", "风景:fēngjǐng"),
        correctAnswer = "他们,去,山里,拍摄,秋天,风景",
        audioToSpeak = "他们去山里拍摄秋天风景。"
    )
)

val bab127Stage2Part2Exercises = listOf(
    Exercise(
        id = "u127_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碰",
        targetPinyin = "pèng",
        targetTranslation = "bersenggolan / bertemu",
        correctAnswer = "bersenggolan / bertemu",
        audioToSpeak = "碰",
        pictureOptions = listOf(
            PictureOption("u127_s2_p2_q1_o_1", "bersenggolan / bertemu", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u127_s2_p2_q1_o_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u127_s2_p2_q1_o_3", "kamar mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u127_s2_p2_q1_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u127_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抢",
        targetPinyin = "qiǎng",
        targetTranslation = "berebut",
        correctAnswer = "berebut",
        audioToSpeak = "抢",
        pictureOptions = listOf(
            PictureOption("u127_s2_p2_q2_o_1", "berebut", "", R.drawable.art_sport_soccer, true),
            PictureOption("u127_s2_p2_q2_o_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u127_s2_p2_q2_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u127_s2_p2_q2_o_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),

    Exercise(
        id = "u127_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s2_p2_q3_1", "碰", "pèng", "bersenggolan / bertemu"),
            MatchPairItem("u127_s2_p2_q3_2", "抢", "qiǎng", "berebut"),
            MatchPairItem("u127_s2_p2_q3_3", "小心", "xiǎoxīn", "hati-hati"),
            MatchPairItem("u127_s2_p2_q3_4", "抢球", "qiǎngqiú", "berebut bola")
        )
    ),

    Exercise(
        id = "u127_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersenggolan / bertemu",
        sentenceWithBlank = "碰 (________)",
        targetHanzi = "碰",
        targetPinyin = "pèng",
        correctAnswer = "peng",
        keyboardKeys = listOf("p", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "碰"
    ),

    Exercise(
        id = "u127_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berebut",
        sentenceWithBlank = "抢 (________)",
        targetHanzi = "抢",
        targetPinyin = "qiǎng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "抢"
    ),

    Exercise(
        id = "u127_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水壶 刚 烧开 很 烫 小心 不要 碰 到 壶身",
        targetPinyin = "Shuǐhú gāng shāokāi hěn tàng xiǎoxīn búyào pèng dào húshēn",
        targetTranslation = "Teko air baru mendidih sangat panas, hati-hati jangan menyentuh badan teko.",
        options = listOf(
            "Teko air baru mendidih sangat panas, hati-hati jangan menyentuh badan teko.",
            "Lantai koridor baru dipel masih licin, berjalanlah perlahan agar tidak terpeleset.",
            "Pintu kaca gedung sangat bening, perhatikan langkah saat memasuki lobi.",
            "Koper barang bawaan cukup berat, angkat bersama-sama agar punggung aman."
        ),
        correctAnswer = "Teko air baru mendidih sangat panas, hati-hati jangan menyentuh badan teko.",
        audioToSpeak = "水壶刚烧开很烫小心不要碰到壶身。"
    ),

    Exercise(
        id = "u127_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "篮球场 上 双方 队员 积极 拼 抢 每 一个 篮板球",
        targetPinyin = "Lánqiúchǎng shang shuāngfāng duìyuán jījí pīn qiǎng měi yígè lánbǎnqiú",
        targetTranslation = "Di lapangan basket, pemain kedua tim bersemangat berebut setiap bola pantul.",
        options = listOf(
            "Di lapangan basket, pemain kedua tim bersemangat berebut setiap bola pantul.",
            "Di kolam renang, para atlet berlatih gaya bebas dengan irama napas teratur.",
            "Di lintasan atletik, para pelari melakukan pemanasan kaki sebelum lomba.",
            "Di ruang senam, para peserta mengikuti gerakan peregangan dengan kompak."
        ),
        correctAnswer = "Di lapangan basket, pemain kedua tim bersemangat berebut setiap bola pantul.",
        audioToSpeak = "篮球场上双方队员积极拼抢每一个篮板球。"
    ),

    Exercise(
        id = "u127_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "上下 公交车 请 依次 排队 不要 互相 挤 抢",
        targetPinyin = "Shàngxià gōngjiāochē qǐng yīcì páiduì búyào hùxiāng jǐ qiǎng",
        targetTranslation = "Saat naik turun bus harap mengantre bergiliran, jangan saling berdesakan dan berebut.",
        sentenceWithBlank = "Saat naik turun bus harap mengantre bergiliran, jangan saling berdesakan dan ________.",
        options = listOf("berebut", "memotret", "melambai", "berpindah"),
        correctAnswer = "berebut",
        audioToSpeak = "上下公交车请依次排队不要互相挤抢。"
    ),

    Exercise(
        id = "u127_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi tadi di taman olahraga saya kebetulan bertemu teman lama.",
        targetHanzi = "早上 跑步 时 我 碰 到 了 老朋友",
        targetPinyin = "Zǎoshang pǎobù shí wǒ pèng dào le lǎopéngyou",
        wordChips = listOf("早上:Zǎoshang", "跑步:pǎobù", "时:shí", "我:wǒ", "碰:pèng", "到:dào", "了:le", "老朋友:lǎopéngyou"),
        correctAnswer = "早上,跑步,时,我,碰,到,了,老朋友",
        illustrationRes = 0,
        audioToSpeak = "早上跑步时我碰到了老朋友。"
    ),

    Exercise(
        id = "u127_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua tiket konser musik tahunan habis direbut penonton dalam lima menit.",
        targetHanzi = "演唱会 门票 很快 就 被 抢 光 了",
        targetPinyin = "Yǎnchànghuì ménpiào hěnkuài jiù bèi qiǎng guāng le",
        wordChips = listOf("演唱会:Yǎnchànghuì", "门票:ménpiào", "很快:hěnkuài", "就:jiù", "被:bèi", "抢:qiǎng", "光:guāng", "了:le"),
        correctAnswer = "演唱会,门票,很快,就,被,抢,光,了",
        audioToSpeak = "演唱会门票很快就被抢光了。"
    )
)
