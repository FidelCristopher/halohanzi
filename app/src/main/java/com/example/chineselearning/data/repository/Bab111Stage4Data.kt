package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 111 (NEW HSK 5) - STAGE 4: Percintaan, Pernikahan & Dinamika Keluarga
// =========================================================================

val bab111Stage4Part1Exercises = listOf(
    Exercise(
        id = "u111_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配送",
        targetPinyin = "pèisòng",
        targetTranslation = "pengiriman barang",
        correctAnswer = "pengiriman barang",
        audioToSpeak = "配送",
        pictureOptions = listOf(
            PictureOption("u111_s4_p1_o1_1", "pengiriman barang", "", R.drawable.art_trans_car, true),
            PictureOption("u111_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u111_s4_p1_o1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u111_s4_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u111_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Supermarket ini menyediakan layanan pengiriman cepat sampai ke rumah.",
        targetHanzi = "这家 超市 提供 快速 上门 配送 服务",
        targetPinyin = "Zhèjiā chāoshì tígōng kuàisù shàngmén pèisòng fúwù",
        wordChips = listOf("这家:Zhèjiā", "超市:chāoshì", "提供:tígōng", "快速:kuàisù", "上门:shàngmén", "配送:pèisòng", "服务:fúwù"),
        correctAnswer = "这家,超市,提供,快速,上门,配送,服务",
        audioToSpeak = "这家超市提供快速上门配送服务。"
    ),

    Exercise(
        id = "u111_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s4_p1_m1_1", "配送", "pèisòng", "pengiriman / antar"),
            MatchPairItem("u111_s4_p1_m1_2", "亲爱", "qīn'ài", "tersayang / terkasih"),
            MatchPairItem("u111_s4_p1_m1_3", "服务", "fúwù", "layanan"),
            MatchPairItem("u111_s4_p1_m1_4", "书信", "shūxìn", "surat")
        )
    ),

    Exercise(
        id = "u111_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengiriman",
        sentenceWithBlank = "配送 (________)",
        targetHanzi = "配送",
        targetPinyin = "pèisòng",
        correctAnswer = "peisong",
        keyboardKeys = listOf("p", "e", "i", "s", "o", "n", "g", "a", "u", "b", "d", "h"),
        audioToSpeak = "配送"
    ),

    Exercise(
        id = "u111_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah dan ibu tersayang, terima kasih selalu mendukung impianku.",
        targetHanzi = "亲爱 的 爸爸 妈妈 谢谢 你们 支持 我",
        targetPinyin = "Qīn'ài de bàba māma xièxie nǐmen zhīchí wǒ",
        wordChips = listOf("亲爱:Qīn'ài", "的:de", "爸爸:bàba", "妈妈:māma", "谢谢:xièxie", "你们:nǐmen", "支持:zhīchí", "我:wǒ"),
        correctAnswer = "亲爱,的,爸爸,妈妈,谢谢,你们,支持,我",
        illustrationRes = 0,
        audioToSpeak = "亲爱的爸爸妈妈，谢谢你们支持我。"
    ),

    Exercise(
        id = "u111_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "订单 上 的 热饭 已经 按时 配送 到家",
        targetPinyin = "Dìngdān shang de rèfàn yǐjīng ànshí pèisòng dàojiā",
        targetTranslation = "Makanan hangat yang dipesan telah selesai diantar kurir tepat waktu.",
        correctAnswer = "Dìngdān shang de rèfàn yǐjīng ànshí pèisòng dàojiā\n订单 上 的 热饭 已经 按时 配送 到家",
        options = listOf(
            "Dìngdān shang de rèfàn yǐjīng ànshí pèisòng dàojiā\n订单 上 的 热饭 已经 按时 配送 到家",
            "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān\n因为 天气 非常 晴朗 大家 决定 去 爬山",
            "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí\n每天 早上 爷爷 都 在 公园 里 练 太极"
        ),
        audioToSpeak = "订单上的热饭已经按时配送到家。"
    ),

    Exercise(
        id = "u111_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲爱",
        targetPinyin = "qīn'ài",
        targetTranslation = "tersayang / terkasih",
        correctAnswer = "tersayang / terkasih",
        audioToSpeak = "亲爱",
        pictureOptions = listOf(
            PictureOption("u111_s4_p1_o7_1", "tersayang / terkasih", "", R.drawable.art_rel_care, true),
            PictureOption("u111_s4_p1_o7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u111_s4_p1_o7_3", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u111_s4_p1_o7_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),

    Exercise(
        id = "u111_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersayang / terkasih",
        sentenceWithBlank = "亲爱 (________)",
        targetHanzi = "亲爱",
        targetPinyin = "qīn'ài",
        correctAnswer = "qinai",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "亲爱"
    ),

    Exercise(
        id = "u111_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman-teman terkasih, selamat datang di acara perayaan malam ini.",
        targetHanzi = "亲爱 的 朋友们 欢迎 来到 今晚 晚会",
        targetPinyin = "Qīn'ài de péngyoumen huānyíng láidào jīnwǎn wǎnhuì",
        wordChips = listOf("亲爱:Qīn'ài", "的:de", "朋友们:péngyoumen", "欢迎:huānyíng", "来到:láidào", "今晚:jīnwǎn", "晚会:wǎnhuì"),
        correctAnswer = "亲爱,的,朋友们,欢迎,来到,今晚,晚会",
        audioToSpeak = "亲爱的朋友们，欢迎来到今晚的晚会。"
    ),

    Exercise(
        id = "u111_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s4_p1_m2_1", "配送", "pèisòng", "antar / distribusi"),
            MatchPairItem("u111_s4_p1_m2_2", "亲爱", "qīn'ài", "terkasih"),
            MatchPairItem("u111_s4_p1_m2_3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u111_s4_p1_m2_4", "晚会", "wǎnhuì", "acara malam")
        )
    )
)

val bab111Stage4Part2Exercises = listOf(
    Exercise(
        id = "u111_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲情",
        targetPinyin = "qīnqíng",
        targetTranslation = "kasih sayang keluarga",
        correctAnswer = "kasih sayang keluarga",
        audioToSpeak = "亲情",
        pictureOptions = listOf(
            PictureOption("u111_s4_p2_o1_1", "kasih sayang keluarga", "", R.drawable.art_fam_father, true),
            PictureOption("u111_s4_p2_o1_2", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u111_s4_p2_o1_3", "kalender", "", R.drawable.art_calendar_clock, false),
            PictureOption("u111_s4_p2_o1_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u111_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kasih sayang keluarga adalah pelabuhan terhangat sepanjang hidup kita.",
        targetHanzi = "亲情 是 我们 人生 中 最 温暖 的 港湾",
        targetPinyin = "Qīnqíng shì wǒmen rénshēng zhōng zuì wēnnuǎn de gǎngwān",
        wordChips = listOf("亲情:Qīnqíng", "是:shì", "我们:wǒmen", "人生:rénshēng", "中:zhōng", "最:zuì", "温暖:wēnnuǎn", "的:de", "港湾:gǎngwān"),
        correctAnswer = "亲情,是,我们,人生,中,最,温暖,的,港湾",
        audioToSpeak = "亲情是我们人生中最温暖的港湾。"
    ),

    Exercise(
        id = "u111_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s4_p2_m1_1", "亲情", "qīnqíng", "kasih keluarga"),
            MatchPairItem("u111_s4_p2_m1_2", "热爱", "rè'ài", "mencintai mendalam"),
            MatchPairItem("u111_s4_p2_m1_3", "生活", "shēnghuó", "kehidupan"),
            MatchPairItem("u111_s4_p2_m1_4", "珍贵", "zhēnguì", "berharga")
        )
    ),

    Exercise(
        id = "u111_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kasih sayang keluarga",
        sentenceWithBlank = "亲情 (________)",
        targetHanzi = "亲情",
        targetPinyin = "qīnqíng",
        correctAnswer = "qinqing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "亲情"
    ),

    Exercise(
        id = "u111_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia sangat mencintai musik dan berlatih piano setiap hari.",
        targetHanzi = "她 非常 热爱 音乐 每天 坚持 练 钢琴",
        targetPinyin = "Tā fēicháng rè'ài yīnyuè měitiān jiānchí liàn gāngqín",
        wordChips = listOf("她:Tā", "非常:fēicháng", "热爱:rè'ài", "音乐:yīnyuè", "每天:měitiān", "坚持:jiānchí", "练:liàn", "钢琴:gāngqín"),
        correctAnswer = "她,非常,热爱,音乐,每天,坚持,练,钢琴",
        illustrationRes = 0,
        audioToSpeak = "她非常热爱音乐，每天坚持练钢琴。"
    ),

    Exercise(
        id = "u111_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只有 热爱 生活 的 人 才能 发现 美好",
        targetPinyin = "Zhǐyǒu rè'ài shēnghuó de rén cáinéng fāxiàn měihǎo",
        targetTranslation = "Hanya orang yang mencintai kehidupan yang dapat menemukan keindahan sehari-hari.",
        correctAnswer = "Zhǐyǒu rè'ài shēnghuó de rén cáinéng fāxiàn měihǎo\n只有 热爱 生活 的 人 才能 发现 美好",
        options = listOf(
            "Zhǐyǒu rè'ài shēnghuó de rén cáinéng fāxiàn měihǎo\n只有 热爱 生活 的 人 才能 发现 美好",
            "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú\n今天 下午 同学们 在 操场 打 篮球",
            "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià\n这个 周末 全家 人 打算 去 海边 度假"
        ),
        audioToSpeak = "只有热爱生活的人，才能发现美好。"
    ),

    Exercise(
        id = "u111_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热爱",
        targetPinyin = "rè'ài",
        targetTranslation = "mencintai sepenuh hati",
        correctAnswer = "mencintai sepenuh hati",
        audioToSpeak = "热爱",
        pictureOptions = listOf(
            PictureOption("u111_s4_p2_o7_1", "mencintai sepenuh hati", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u111_s4_p2_o7_2", "ujian sekolah", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u111_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u111_s4_p2_o7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u111_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencintai mendalam",
        sentenceWithBlank = "热爱 (________)",
        targetHanzi = "热爱",
        targetPinyin = "rè'ài",
        correctAnswer = "reai",
        keyboardKeys = listOf("r", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "热爱"
    ),

    Exercise(
        id = "u111_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film hangat ini menceritakan kisah kasih sayang keluarga yang mengharukan.",
        targetHanzi = "这部 电影 讲述 了 一 段 感人 的 亲情",
        targetPinyin = "Zhèbù diànyǐng jiǎngshù le yí duàn gǎnrén de qīnqíng",
        wordChips = listOf("这部:Zhèbù", "电影:diànyǐng", "讲述:jiǎngshù", "了:le", "一:yí", "段:duàn", "感人:gǎnrén", "的:de", "亲情:qīnqíng"),
        correctAnswer = "这部,电影,讲述,了,一,段,感人,的,亲情",
        audioToSpeak = "这部电影讲述了一段感人的亲情。"
    ),

    Exercise(
        id = "u111_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s4_p2_m2_1", "配送", "pèisòng", "pengiriman"),
            MatchPairItem("u111_s4_p2_m2_2", "亲爱", "qīn'ài", "tersayang"),
            MatchPairItem("u111_s4_p2_m2_3", "亲情", "qīnqíng", "kasih keluarga"),
            MatchPairItem("u111_s4_p2_m2_4", "热爱", "rè'ài", "cinta mendalam")
        )
    )
)
