package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 128 (New HSK 5) — Stage 1: 病情, 不幸, 不得了, 不符
val bab128Stage1Part1Exercises = listOf(
    Exercise(
        id = "u128_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病情",
        targetPinyin = "bìngqíng",
        targetTranslation = "kondisi penyakit",
        correctAnswer = "kondisi penyakit",
        audioToSpeak = "病情",
        pictureOptions = listOf(
            PictureOption("u128_s1_p1_q1_o_1", "kondisi penyakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u128_s1_p1_q1_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u128_s1_p1_q1_o_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u128_s1_p1_q1_o_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u128_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不幸",
        targetPinyin = "búxìng",
        targetTranslation = "malang / musibah",
        correctAnswer = "malang / musibah",
        audioToSpeak = "不幸",
        pictureOptions = listOf(
            PictureOption("u128_s1_p1_q2_o_1", "malang / musibah", "", R.drawable.art_weather_rain, true),
            PictureOption("u128_s1_p1_q2_o_2", "matahari pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u128_s1_p1_q2_o_3", "perayaan", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u128_s1_p1_q2_o_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),

    Exercise(
        id = "u128_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s1_p1_q3_1", "病情", "bìngqíng", "kondisi penyakit"),
            MatchPairItem("u128_s1_p1_q3_2", "不幸", "búxìng", "malang / musibah"),
            MatchPairItem("u128_s1_p1_q3_3", "好转", "hǎozhuǎn", "membaik"),
            MatchPairItem("u128_s1_p1_q3_4", "意外", "yìwài", "kejadian tak terduga")
        )
    ),

    Exercise(
        id = "u128_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kondisi penyakit",
        sentenceWithBlank = "病情 (________)",
        targetHanzi = "病情",
        targetPinyin = "bìngqíng",
        correctAnswer = "bingqing",
        keyboardKeys = listOf("b", "i", "n", "g", "q", "a", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "病情"
    ),

    Exercise(
        id = "u128_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malang / musibah",
        sentenceWithBlank = "不幸 (________)",
        targetHanzi = "不幸",
        targetPinyin = "búxìng",
        correctAnswer = "buxing",
        keyboardKeys = listOf("b", "u", "x", "i", "n", "g", "a", "e", "o", "d", "h", "j"),
        audioToSpeak = "不幸"
    ),

    Exercise(
        id = "u128_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 医生 细心 调理 爷爷 的 病情 已经 明显 好转",
        targetPinyin = "Jīngguò yīshēng xìxīn tiáolǐ yéye de bìngqíng yǐjīng míngxiǎn hǎozhuǎn",
        targetTranslation = "Setelah perawatan teliti dari dokter, kondisi penyakit kakek sudah jelas membaik.",
        options = listOf(
            "Setelah perawatan teliti dari dokter, kondisi penyakit kakek sudah jelas membaik.",
            "Setelah direnovasi selama sebulan, ruang tamu rumah kami tampak makin luas.",
            "Setelah berlatih selama setahun, kemampuan berbicara Mandarinnya makin lancar.",
            "Setelah hujan turun sejak pagi, suhu udara di kota terasa jauh lebih sejuk."
        ),
        correctAnswer = "Setelah perawatan teliti dari dokter, kondisi penyakit kakek sudah jelas membaik.",
        audioToSpeak = "经过医生细心调理爷爷的病情已经明显好转。"
    ),

    Exercise(
        id = "u128_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 昨天 下雨 路滑 不幸 扭伤 了 脚踝",
        targetPinyin = "Tā zuótiān xiàyǔ lùhuá búxìng niǔshāng le jiǎohuái",
        targetTranslation = "Kemarin saat hujan dan jalan licin, malangnya ia terkilir di pergelangan kaki.",
        options = listOf(
            "Kemarin saat hujan dan jalan licin, malangnya ia terkilir di pergelangan kaki.",
            "Pagi ini cuaca sangat cerah, kami bersepeda santai mengelilingi danau kota.",
            "Malam tadi seluruh keluarga berkumpul di ruang makan merayakan ulang tahun ibu.",
            "Siang ini tim dokter mengadakan seminar pola makan sehat di balai warga."
        ),
        correctAnswer = "Kemarin saat hujan dan jalan licin, malangnya ia terkilir di pergelangan kaki.",
        audioToSpeak = "他昨天下雨路滑不幸扭伤了脚踝。"
    ),

    Exercise(
        id = "u128_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "医生 每天 查房 都 会 详细 记录 病人 的 病情 变化",
        targetPinyin = "Yīshēng měitiān cháfáng dōu huì xiángxì jìlù bìngrén de bìngqíng biànhuà",
        targetTranslation = "Saat visite setiap hari, dokter mencatat secara rinci perubahan kondisi penyakit pasien.",
        sentenceWithBlank = "Saat visite setiap hari, dokter mencatat secara rinci perubahan ________ pasien.",
        options = listOf("kondisi penyakit", "kebiasaan kolektif", "rasa hambar", "nyala api"),
        correctAnswer = "kondisi penyakit",
        audioToSpeak = "医生每天查房都会详细记录病人的病情变化。"
    ),

    Exercise(
        id = "u128_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Syukurlah meskipun sempat demam tinggi, kondisinya kini sudah stabil.",
        targetHanzi = "患者 的 病情 目前 已经 稳定",
        targetPinyin = "Huànzhě de bìngqíng mùqián yǐjīng wěndìng",
        wordChips = listOf("患者:Huànzhě", "的:de", "病情:bìngqíng", "目前:mùqián", "已经:yǐjīng", "稳定:wěndìng"),
        correctAnswer = "患者,的,病情,目前,已经,稳定",
        illustrationRes = 0,
        audioToSpeak = "患者的病情目前已经稳定。"
    ),

    Exercise(
        id = "u128_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sayangnya cuaca buruk membuat pertandingan luar ruang ditunda.",
        targetHanzi = "不幸 的 是 比赛 临时 推迟 了",
        targetPinyin = "Búxìng de shì bǐsài línshí tuīchí le",
        wordChips = listOf("不幸:Búxìng", "的:de", "是:shì", "比赛:bǐsài", "临时:línshí", "推迟:tuīchí", "了:le"),
        correctAnswer = "不幸,的,是,比赛,临时,推迟,了",
        audioToSpeak = "不幸的是比赛临时推迟了。"
    )
)

val bab128Stage1Part2Exercises = listOf(
    Exercise(
        id = "u128_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不得了",
        targetPinyin = "bùdéliǎo",
        targetTranslation = "parah / luar biasa",
        correctAnswer = "parah / luar biasa",
        audioToSpeak = "不得了",
        pictureOptions = listOf(
            PictureOption("u128_s1_p2_q1_o_1", "parah / luar biasa", "", R.drawable.art_med_headache, true),
            PictureOption("u128_s1_p2_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u128_s1_p2_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u128_s1_p2_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u128_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不符",
        targetPinyin = "bùfú",
        targetTranslation = "tidak sesuai",
        correctAnswer = "tidak sesuai",
        audioToSpeak = "不符",
        pictureOptions = listOf(
            PictureOption("u128_s1_p2_q2_o_1", "tidak sesuai", "", R.drawable.art_mod_wrong, true),
            PictureOption("u128_s1_p2_q2_o_2", "timbangan", "", R.drawable.art_gram_compare_scale, false),
            PictureOption("u128_s1_p2_q2_o_3", "papan tugas", "", R.drawable.art_work_clipboard, false),
            PictureOption("u128_s1_p2_q2_o_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u128_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s1_p2_q3_1", "不得了", "bùdéliǎo", "parah / luar biasa"),
            MatchPairItem("u128_s1_p2_q3_2", "不符", "bùfú", "tidak sesuai"),
            MatchPairItem("u128_s1_p2_q3_3", "发烧", "fāshāo", "demam"),
            MatchPairItem("u128_s1_p2_q3_4", "事实", "shìshí", "fakta")
        )
    ),

    Exercise(
        id = "u128_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "parah / luar biasa",
        sentenceWithBlank = "不得了 (________)",
        targetHanzi = "不得了",
        targetPinyin = "bùdéliǎo",
        correctAnswer = "budeliao",
        keyboardKeys = listOf("b", "u", "d", "e", "l", "i", "a", "o", "g", "h", "j", "m"),
        audioToSpeak = "不得了"
    ),

    Exercise(
        id = "u128_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak sesuai",
        sentenceWithBlank = "不符 (________)",
        targetHanzi = "不符",
        targetPinyin = "bùfú",
        correctAnswer = "bufu",
        keyboardKeys = listOf("b", "u", "f", "a", "e", "i", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "不符"
    ),

    Exercise(
        id = "u128_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 体检 指标 全部 正常 她 高兴 得 不得了",
        targetPinyin = "Tīngdào tǐjiǎn zhǐbiāo quánbù zhèngcháng tā gāoxìng de bùdéliǎo",
        targetTranslation = "Mendengar seluruh hasil pemeriksaan kesehatannya normal, ia senang luar biasa.",
        options = listOf(
            "Mendengar seluruh hasil pemeriksaan kesehatannya normal, ia senang luar biasa.",
            "Menunggu antrean dokter selama dua jam, ia membaca buku di ruang tunggu.",
            "Memilih buah segar di pasar pagi, ia selalu mengecek aroma dan warnanya.",
            "Menyiapkan makan malam sehat, ia mengukus sayuran hijau tanpa banyak minyak."
        ),
        correctAnswer = "Mendengar seluruh hasil pemeriksaan kesehatannya normal, ia senang luar biasa.",
        audioToSpeak = "听到体检指标全部正常她高兴得不得了。"
    ),

    Exercise(
        id = "u128_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 药品 说明书 的 内容 与 实际 包装 不符",
        targetPinyin = "Zhè fèn yàopǐn shuōmíngshū de nèiróng yǔ shíjì bāozhuāng bùfú",
        targetTranslation = "Isi petunjuk obat ini tidak sesuai dengan kemasan aslinya.",
        options = listOf(
            "Isi petunjuk obat ini tidak sesuai dengan kemasan aslinya.",
            "Jadwal buka klinik ini dimulai pukul delapan pagi setiap hari kerja.",
            "Resep dokter ini menjelaskan dosis minum obat setelah sarapan dan makan malam.",
            "Laporan hasil tes ini dapat diunduh langsung melalui aplikasi rumah sakit."
        ),
        correctAnswer = "Isi petunjuk obat ini tidak sesuai dengan kemasan aslinya.",
        audioToSpeak = "这份药品说明书的内容与实际包装不符。"
    ),

    Exercise(
        id = "u128_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "传言 与 真实 情况 严重 不符 请 大家 不要 轻信",
        targetPinyin = "Chuányán yǔ zhēnshí qíngkuàng yánzhòng bùfú qǐng dàjiā búyào qīngxìn",
        targetTranslation = "Rumor itu sangat tidak sesuai dengan kenyataan, harap semua jangan mudah percaya.",
        sentenceWithBlank = "Rumor itu sangat ________ dengan kenyataan, harap semua jangan mudah percaya.",
        options = listOf("tidak sesuai", "sangat lemah", "sangat hambar", "secukupnya"),
        correctAnswer = "tidak sesuai",
        audioToSpeak = "传言与真实情况严重不符请大家不要轻信。"
    ),

    Exercise(
        id = "u128_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore ini cuaca luar biasa panas, ingat banyak minum air putih.",
        targetHanzi = "今天 外面 热 得 不得了",
        targetPinyin = "Jīntiān wàimiàn rè de bùdéliǎo",
        wordChips = listOf("今天:Jīntiān", "外面:wàimiàn", "热:rè", "得:de", "不得了:bùdéliǎo"),
        correctAnswer = "今天,外面,热,得,不得了",
        illustrationRes = 0,
        audioToSpeak = "今天外面热得不得了。"
    ),

    Exercise(
        id = "u128_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Data pada formulir ini tidak sesuai dengan kartu identitas asli.",
        targetHanzi = "表格 信息 与 证件 完全 不符",
        targetPinyin = "Biǎogé xìnxī yǔ zhèngjiàn wánquán bùfú",
        wordChips = listOf("表格:Biǎogé", "信息:xìnxī", "与:yǔ", "证件:zhèngjiàn", "完全:wánquán", "不符:bùfú"),
        correctAnswer = "表格,信息,与,证件,完全,不符",
        audioToSpeak = "表格信息与证件完全不符。"
    )
)
