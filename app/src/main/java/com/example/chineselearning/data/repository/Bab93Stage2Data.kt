package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage2Part1Exercises = listOf(
    Exercise(
        id = "u93_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交流",
        targetPinyin = "jiāoliú",
        targetTranslation = "pertukaran / komunikasi",
        correctAnswer = "pertukaran / komunikasi",
        audioToSpeak = "交流",
        pictureOptions = listOf(
            PictureOption("u93_s2_p1_opt1_1", "pertukaran / komunikasi", "", R.drawable.art_two_friends, true),
            PictureOption("u93_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u93_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u93_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u93_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kegiatan pertukaran budaya mempererat persahabatan antarmahasiswa dari berbagai negara.",
        targetHanzi = "文化 交流 活动 增进 了 各国 青年 的 友谊 。",
        targetPinyin = "Wénhuà jiāoliú huódòng zēngjìn le gèguó qīngnián de yǒuyì .",
        wordChips = listOf("文化:Wénhuà", "交流:jiāoliú", "活动:huódòng", "增进:zēngjìn", "了:le", "各国:gèguó", "青年:qīngnián", "的:de", "友谊:yǒuyì", "。:."),
        correctAnswer = "文化,交流,活动,增进,了,各国,青年,的,友谊,。",
        audioToSpeak = "文化交流活动增进了各国青年的友谊。"
    ),

    Exercise(
        id = "u93_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s2_p1_m3_1", "交流", "jiāoliú", "pertukaran / komunikasi"),
            MatchPairItem("u93_s2_p1_m3_2", "节假日", "jiéjiàrì", "hari libur & perayaan"),
            MatchPairItem("u93_s2_p1_m3_3", "友谊", "yǒuyì", "persahabatan"),
            MatchPairItem("u93_s2_p1_m3_4", "团聚", "tuánjù", "berkumpul keluarga")
        )
    ),

    Exercise(
        id = "u93_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertukaran / komunikasi",
        sentenceWithBlank = "交流 (________)",
        targetHanzi = "交流",
        targetPinyin = "jiāoliú",
        correctAnswer = "jiaoliu",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "u", "e", "n", "g", "b", "d", "s"),
        audioToSpeak = "交流"
    ),

    Exercise(
        id = "u93_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap hari libur dan perayaan, jalanan dihiasi lentera merah yang meriah.",
        targetHanzi = "每逢 节假日 ， 大街 小巷 都 挂起 红 灯笼 。",
        targetPinyin = "Měiféng jiéjiàrì , dàjiē xiǎoxiàng dōu guàqǐ hóng dēnglong .",
        wordChips = listOf("每逢:Měiféng", "节假日:jiéjiàrì", "，:,", "大街:dàjiē", "小巷:xiǎoxiàng", "都:dōu", "挂起:guàqǐ", "红:hóng", "灯笼:dēnglong", "。:."),
        correctAnswer = "每逢,节假日,，,大街,小巷,都,挂起,红,灯笼,。",
        illustrationRes = 0,
        audioToSpeak = "每逢节假日，大街小巷都挂起红灯笼。"
    ),

    Exercise(
        id = "u93_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 跨文化 交流 ， 我们 学会 了 尊重 不同 习俗 。",
        targetPinyin = "Tōngguò kuàwénhuà jiāoliú , wǒmen xuéhuì le zūnzhòng bùtóng xísú .",
        targetTranslation = "Melalui pertukaran lintas budaya, kita belajar menghormati adat istiadat yang berbeda.",
        correctAnswer = "Tōngguò kuàwénhuà jiāoliú , wǒmen xuéhuì le zūnzhòng bùtóng xísú .\n通过 跨文化 交流 ， 我们 学会 了 尊重 不同 习俗 。",
        options = listOf(
            "Tōngguò kuàwénhuà jiāoliú , wǒmen xuéhuì le zūnzhòng bùtóng xísú .\n通过 跨文化 交流 ， 我们 学会 了 尊重 不同 习俗 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "通过跨文化交流，我们学会了尊重不同习俗。"
    ),

    Exercise(
        id = "u93_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节假日",
        targetPinyin = "jiéjiàrì",
        targetTranslation = "hari libur & perayaan",
        correctAnswer = "hari libur & perayaan",
        audioToSpeak = "节假日",
        pictureOptions = listOf(
            PictureOption("u93_s2_p1_opt7_1", "hari libur & perayaan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u93_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u93_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u93_s2_p1_opt7_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u93_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari libur & perayaan",
        sentenceWithBlank = "节假日 (________)",
        targetHanzi = "节假日",
        targetPinyin = "jiéjiàrì",
        correctAnswer = "jiejiari",
        keyboardKeys = listOf("j", "i", "e", "a", "r", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "节假日"
    ),

    Exercise(
        id = "u93_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat hari libur besar, museum sejarah ini selalu dipadati pengunjung dari seluruh negeri.",
        targetHanzi = "节假日 里 ， 这 座 历史 博物馆 总是 游人 如织 。",
        targetPinyin = "Jiéjiàrì lǐ , zhè zuò lìshǐ bówùguǎn zǒngshì yóurén rúzhī .",
        wordChips = listOf("节假日:Jiéjiàrì", "里:lǐ", "，:,", "这:zhè", "座:zuò", "历史:lìshǐ", "博物馆:bówùguǎn", "总是:zǒngshì", "游人:yóurén", "如织:rúzhī", "。:."),
        correctAnswer = "节假日,里,，,这,座,历史,博物馆,总是,游人,如织,。",
        audioToSpeak = "节假日里，这座历史博物馆总是游人如织。"
    ),

    Exercise(
        id = "u93_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s2_p1_m10_1", "交流", "jiāoliú", "berkomunikasi"),
            MatchPairItem("u93_s2_p1_m10_2", "节假日", "jiéjiàrì", "musim liburan"),
            MatchPairItem("u93_s2_p1_m10_3", "习俗", "xísú", "kebiasaan adat"),
            MatchPairItem("u93_s2_p1_m10_4", "灯笼", "dēnglong", "lentera / lampion")
        )
    )
)

val bab93Stage2Part2Exercises = listOf(
    Exercise(
        id = "u93_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经历",
        targetPinyin = "jīnglì",
        targetTranslation = "mengalami / pengalaman",
        correctAnswer = "mengalami / pengalaman",
        audioToSpeak = "经历",
        pictureOptions = listOf(
            PictureOption("u93_s2_p2_opt1_1", "mengalami / pengalaman", "", R.drawable.art_tour_travel, true),
            PictureOption("u93_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u93_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u93_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u93_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota bersejarah ini telah mengalami perubahan ratusan tahun namun tetap lestari.",
        targetHanzi = "这 座 古城 经历 了 百年 沧桑 却 依然 保存 完好 。",
        targetPinyin = "Zhè zuò gǔchéng jīnglì le bǎinián cāngsāng què yīrán bǎocún wánhǎo .",
        wordChips = listOf("这:Zhè", "座:zuò", "古城:gǔchéng", "经历:jīnglì", "了:le", "百年:bǎinián", "沧桑:cāngsāng", "却:què", "依然:yīrán", "保存:bǎocún", "完好:wánhǎo", "。:."),
        correctAnswer = "这,座,古城,经历,了,百年,沧桑,却,依然,保存,完好,。",
        audioToSpeak = "这座古城经历了百年沧桑却依然保存完好。"
    ),

    Exercise(
        id = "u93_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s2_p2_m3_1", "经历", "jīnglì", "mengalami / sejarah"),
            MatchPairItem("u93_s2_p2_m3_2", "举行", "jǔxíng", "menyelenggarakan"),
            MatchPairItem("u93_s2_p2_m3_3", "古城", "gǔchéng", "kota kuno"),
            MatchPairItem("u93_s2_p2_m3_4", "仪式", "yíshì", "upacara adat")
        )
    ),

    Exercise(
        id = "u93_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalami / pengalaman",
        sentenceWithBlank = "经历 (________)",
        targetHanzi = "经历",
        targetPinyin = "jīnglì",
        correctAnswer = "jingli",
        keyboardKeys = listOf("j", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "s"),
        audioToSpeak = "经历"
    ),

    Exercise(
        id = "u93_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap Festival Perahu Naga, lomba dayung meriah diselenggarakan di sungai ini.",
        targetHanzi = "每年 端午节 河 上 都 会 举行 热闹 的 龙舟赛 。",
        targetPinyin = "Měinián Duānwǔjié hé shàng dōu huì jǔxíng rènào de lóngzhōusài .",
        wordChips = listOf("每年:Měinián", "端午节:Duānwǔjié", "河:hé", "上:shàng", "都:dōu", "会:huì", "举行:jǔxíng", "热闹:rènào", "的:de", "龙舟赛:lóngzhōusài", "。:."),
        correctAnswer = "每年,端午节,河,上,都,会,举行,热闹,的,龙舟赛,。",
        illustrationRes = 0,
        audioToSpeak = "每年端午节河上都会举行热闹的龙舟赛。"
    ),

    Exercise(
        id = "u93_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "参加 这次 非遗 体验 营 是 一 段 难忘 的 经历 。",
        targetPinyin = "Cānjiā zhècì fēiyí tǐyàn yíng shì yí duàn nánwàng de jīnglì .",
        targetTranslation = "Mengikuti perkemahan budaya takbenda kali ini adalah pengalaman tak terlupakan.",
        correctAnswer = "Cānjiā zhècì fēiyí tǐyàn yíng shì yí duàn nánwàng de jīnglì .\n参加 这次 非遗 体验 营 是 一 段 难忘 的 经历 。",
        options = listOf(
            "Cānjiā zhècì fēiyí tǐyàn yíng shì yí duàn nánwàng de jīnglì .\n参加 这次 非遗 体验 营 是 一 段 难忘 的 经历 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "参加这次非遗体验营是一段难忘的经历。"
    ),

    Exercise(
        id = "u93_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举行",
        targetPinyin = "jǔxíng",
        targetTranslation = "menyelenggarakan",
        correctAnswer = "menyelenggarakan",
        audioToSpeak = "举行",
        pictureOptions = listOf(
            PictureOption("u93_s2_p2_opt7_1", "menyelenggarakan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u93_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u93_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u93_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u93_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelenggarakan",
        sentenceWithBlank = "举行 (________)",
        targetHanzi = "举行",
        targetPinyin = "jǔxíng",
        correctAnswer = "juxing",
        keyboardKeys = listOf("j", "u", "x", "i", "n", "g", "a", "e", "o", "b", "d", "s"),
        audioToSpeak = "举行"
    ),

    Exercise(
        id = "u93_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desa adat itu menyelenggarakan upacara panen tradisional pada musim gugur.",
        targetHanzi = "村里 每年 秋天 都 举行 隆重 的 丰收 仪式 。",
        targetPinyin = "Cūnlǐ měinián qiūtiān dōu jǔxíng lóngzhòng de fēngshōu yíshì .",
        wordChips = listOf("村里:Cūnlǐ", "每年:měinián", "秋天:qiūtiān", "都:dōu", "举行:jǔxíng", "隆重:lóngzhòng", "的:de", "丰收:fēngshōu", "仪式:yíshì", "。:."),
        correctAnswer = "村里,每年,秋天,都,举行,隆重,的,丰收,仪式,。",
        audioToSpeak = "村里每年秋天都举行隆重的丰收仪式。"
    ),

    Exercise(
        id = "u93_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s2_p2_m10_1", "经历", "jīnglì", "pengalaman hidup"),
            MatchPairItem("u93_s2_p2_m10_2", "举行", "jǔxíng", "mengadakan acara"),
            MatchPairItem("u93_s2_p2_m10_3", "端午节", "Duānwǔjié", "Festival Perahu Naga"),
            MatchPairItem("u93_s2_p2_m10_4", "龙舟", "lóngzhōu", "perahu naga")
        )
    )
)
