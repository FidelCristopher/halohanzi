package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage5Part1Exercises = listOf(
    Exercise(
        id = "u162_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商务",
        targetPinyin = "shāngwù",
        targetTranslation = "urusan bisnis",
        correctAnswer = "urusan bisnis",
        audioToSpeak = "商务",
        pictureOptions = listOf(
            PictureOption("u162_s5_p1_opt1_1", "urusan bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u162_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u162_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u162_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u162_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协议",
        targetPinyin = "xiéyì",
        targetTranslation = "perjanjian / kesepakatan",
        correctAnswer = "perjanjian / kesepakatan",
        audioToSpeak = "协议",
        pictureOptions = listOf(
            PictureOption("u162_s5_p1_opt2_1", "perjanjian / kesepakatan", "", R.drawable.art_two_friends, true),
            PictureOption("u162_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u162_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u162_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u162_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s5_p1_m3_1", "商务", "shāngwù", "urusan bisnis"),
            MatchPairItem("u162_s5_p1_m3_2", "协议", "xiéyì", "perjanjian / kesepakatan"),
            MatchPairItem("u162_s5_p1_m3_3", "预约", "yùyuē", "membuat janji / reservasi"),
            MatchPairItem("u162_s5_p1_m3_4", "约定", "yuēdìng", "menyepakati / janji")
        )
    ),

    Exercise(
        id = "u162_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urusan bisnis",
        sentenceWithBlank = "商务 (________)",
        targetHanzi = "商务",
        targetPinyin = "shāngwù",
        correctAnswer = "shangwu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "u", "x", "i", "e", "y", "d"),
        audioToSpeak = "商务"
    ),

    Exercise(
        id = "u162_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perjanjian / kesepakatan",
        sentenceWithBlank = "协议 (________)",
        targetHanzi = "协议",
        targetPinyin = "xiéyì",
        correctAnswer = "xieyi",
        keyboardKeys = listOf("x", "i", "e", "y", "s", "h", "a", "n", "g", "w", "u", "d"),
        audioToSpeak = "协议"
    ),

    Exercise(
        id = "u162_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 所 学院 开设 了 实用 的 国际 商务 汉语 课程 。",
        targetPinyin = "Zhè suǒ xuéyuàn kāishè le shíyòng de guójì shāngwù Hànyǔ kèchéng .",
        targetTranslation = "Perguruan tinggi ini membuka kursus bahasa Mandarin bisnis internasional yang praktis.",
        correctAnswer = "Zhè suǒ xuéyuàn kāishè le shíyòng de guójì shāngwù Hànyǔ kèchéng .\n这 所 学院 开设 了 实用 的 国际 商务 汉语 课程 。",
        options = listOf(
            "Zhè suǒ xuéyuàn kāishè le shíyòng de guójì shāngwù Hànyǔ kèchéng .\n这 所 学院 开设 了 实用 的 国际 商务 汉语 课程 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "这所学院开设了实用的国际商务汉语课程。"
    ),

    Exercise(
        id = "u162_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 深入 磋商 ， 双方 就 环保 合作 达成 了 协议 。",
        targetPinyin = "Jīngguò shēnrù cuōshāng , shuāngfāng jiù huánbǎo hézuò dáchéng le xiéyì .",
        targetTranslation = "Setelah perundingan mendalam, kedua pihak mencapai kesepakatan mengenai kerja sama lingkungan.",
        correctAnswer = "Jīngguò shēnrù cuōshāng , shuāngfāng jiù huánbǎo hézuò dáchéng le xiéyì .\n经过 深入 磋商 ， 双方 就 环保 合作 达成 了 协议 。",
        options = listOf(
            "Jīngguò shēnrù cuōshāng , shuāngfāng jiù huánbǎo hézuò dáchéng le xiéyì .\n经过 深入 磋商 ， 双方 就 环保 合作 达成 了 协议 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经过深入磋商，双方就环保合作达成了协议。"
    ),

    Exercise(
        id = "u162_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minggu depan ia akan berangkat ke Singapura untuk menghadiri negosiasi bisnis.",
        targetHanzi = "下 周 他 将 前往 新加坡 参加 商务 谈判 。",
        targetPinyin = "Xià zhōu tā jiāng qiánwǎng Xīnjiāpō cānjiā shāngwù tánpàn .",
        wordChips = listOf("下:Xià", "周:zhōu", "他:tā", "将:jiāng", "前往:qiánwǎng", "新加坡:Xīnjiāpō", "参加:cānjiā", "商务:shāngwù", "谈判:tánpàn", "。:."),
        correctAnswer = "下,周,他,将,前往,新加坡,参加,商务,谈判,。",
        illustrationRes = 0,
        audioToSpeak = "下周他将前往新加坡参加商务谈判。"
    ),

    Exercise(
        id = "u162_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hotel ini menyediakan ruang rapat dan pusat bisnis yang tenang.",
        targetHanzi = "这 家 酒店 配备 了 安静 的 商务 中心 。",
        targetPinyin = "Zhè jiā jiǔdiàn pèibèi le ānjìng de shāngwù zhōngxīn .",
        wordChips = listOf("这:Zhè", "家:jiā", "酒店:jiǔdiàn", "配备:pèibèi", "了:le", "安静:ānjìng", "的:de", "商务:shāngwù", "中心:zhōngxīn", "。:."),
        correctAnswer = "这,家,酒店,配备,了,安静,的,商务,中心,。",
        audioToSpeak = "这家酒店配备了安静的商务中心。"
    ),

    Exercise(
        id = "u162_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua pihak berjanji mematuhi seluruh isi perjanjian kerja sama secara ketat.",
        targetHanzi = "双方 承诺 严格 履行 协议 全部 内容 。",
        targetPinyin = "Shuāngfāng chéngnuò yángé lǚxíng xiéyì quánbù nèiróng .",
        wordChips = listOf("双方:Shuāngfāng", "承诺:chéngnuò", "严格:yángé", "履行:lǚxíng", "协议:xiéyì", "全部:quánbù", "内容:nèiróng", "。:."),
        correctAnswer = "双方,承诺,严格,履行,协议,全部,内容,。",
        audioToSpeak = "双方承诺严格履行协议全部内容。"
    )
)

val bab162Stage5Part2Exercises = listOf(
    Exercise(
        id = "u162_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预约",
        targetPinyin = "yùyuē",
        targetTranslation = "membuat janji / reservasi",
        correctAnswer = "membuat janji / reservasi",
        audioToSpeak = "预约",
        pictureOptions = listOf(
            PictureOption("u162_s5_p2_opt1_1", "membuat janji / reservasi", "", R.drawable.art_calendar_clock, true),
            PictureOption("u162_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u162_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u162_s5_p2_opt1_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u162_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约定",
        targetPinyin = "yuēdìng",
        targetTranslation = "menyepakati / janji",
        correctAnswer = "menyepakati / janji",
        audioToSpeak = "约定",
        pictureOptions = listOf(
            PictureOption("u162_s5_p2_opt2_1", "menyepakati / janji", "", R.drawable.art_two_friends, true),
            PictureOption("u162_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u162_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u162_s5_p2_opt2_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u162_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s5_p2_m3_1", "预约", "yùyuē", "membuat janji / reservasi"),
            MatchPairItem("u162_s5_p2_m3_2", "约定", "yuēdìng", "menyepakati / janji"),
            MatchPairItem("u162_s5_p2_m3_3", "商务", "shāngwù", "urusan bisnis"),
            MatchPairItem("u162_s5_p2_m3_4", "协议", "xiéyì", "perjanjian / kesepakatan")
        )
    ),

    Exercise(
        id = "u162_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat janji / reservasi",
        sentenceWithBlank = "预约 (________)",
        targetHanzi = "预约",
        targetPinyin = "yùyuē",
        correctAnswer = "yuyue",
        keyboardKeys = listOf("y", "u", "e", "d", "i", "n", "g", "s", "h", "a", "w", "x"),
        audioToSpeak = "预约"
    ),

    Exercise(
        id = "u162_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyepakati / janji",
        sentenceWithBlank = "约定 (________)",
        targetHanzi = "约定",
        targetPinyin = "yuēdìng",
        correctAnswer = "yueding",
        keyboardKeys = listOf("y", "u", "e", "d", "i", "n", "g", "s", "h", "a", "w", "x"),
        audioToSpeak = "约定"
    ),

    Exercise(
        id = "u162_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "参观 博物馆 之前 请 在 官网 提前 预约 门票 。",
        targetPinyin = "Cānguān bówùguǎn zhīqián qǐng zài guānwǎng tíqián yùyuē ménpiào .",
        targetTranslation = "Sebelum berkunjung ke museum, harap reservasi tiket lebih awal di situs resmi.",
        correctAnswer = "Cānguān bówùguǎn zhīqián qǐng zài guānwǎng tíqián yùyuē ménpiào .\n参观 博物馆 之前 请 在 官网 提前 预约 门票 。",
        options = listOf(
            "Cānguān bówùguǎn zhīqián qǐng zài guānwǎng tíqián yùyuē ménpiào .\n参观 博物馆 之前 请 在 官网 提前 预约 门票 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "参观博物馆之前请在官网提前预约门票。"
    ),

    Exercise(
        id = "u162_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "按照 双方 的 约定 ， 第一 批 货物 将 于 周五 送达 。",
        targetPinyin = "Ànzhào shuāngfāng de yuēdìng , dìyī pī huòwù jiāng yú zhōuwǔ sòngdá .",
        targetTranslation = "Sesuai kesepakatan kedua pihak, kloter pertama barang akan tiba hari Jumat.",
        correctAnswer = "Ànzhào shuāngfāng de yuēdìng , dìyī pī huòwù jiāng yú zhōuwǔ sòngdá .\n按照 双方 的 约定 ， 第一 批 货物 将 于 周五 送达 。",
        options = listOf(
            "Ànzhào shuāngfāng de yuēdìng , dìyī pī huòwù jiāng yú zhōuwǔ sòngdá .\n按照 双方 的 约定 ， 第一 批 货物 将 于 周五 送达 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "按照双方的约定，第一批货物将于周五送达。"
    ),

    Exercise(
        id = "u162_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah membuat janji bertemu dokter spesialis besok pagi pukul sembilan.",
        targetHanzi = "我 已经 预约 了 明天 上午 九 点 看 专家 。",
        targetPinyin = "Wǒ yǐjīng yùyuē le míngtiān shàngwǔ jiǔ diǎn kàn zhuānjiā .",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "预约:yùyuē", "了:le", "明天:míngtiān", "上午:shàngwǔ", "九:jiǔ", "点:diǎn", "看:kàn", "专家:zhuānjiā", "。:."),
        correctAnswer = "我,已经,预约,了,明天,上午,九,点,看,专家,。",
        illustrationRes = 0,
        audioToSpeak = "我已经预约了明天上午九点看专家。"
    ),

    Exercise(
        id = "u162_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menemui klien, harap buat janji terlebih dahulu melalui telepon.",
        targetHanzi = "拜访 客户 前 请 先 电话 预约 时间 。",
        targetPinyin = "Bàifǎng kèhù qián qǐng xiān diànhuà yùyuē shíjiān .",
        wordChips = listOf("拜访:Bàifǎng", "客户:kèhù", "前:qián", "请:qǐng", "先:xiān", "电话:diànhuà", "预约:yùyuē", "时间:shíjiān", "。:."),
        correctAnswer = "拜访,客户,前,请,先,电话,预约,时间,。",
        audioToSpeak = "拜访客户前请先电话预约时间。"
    ),

    Exercise(
        id = "u162_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menyepakati untuk kembali bertemu berdiskusi pada hari Senin depan.",
        targetHanzi = "我们 约定 下 周一 再次 见面 讨论 细节 。",
        targetPinyin = "Wǒmen yuēdìng xià zhōuyī zàicì jiànmiàn tǎolùn xìjié .",
        wordChips = listOf("我们:Wǒmen", "约定:yuēdìng", "下:xià", "周一:zhōuyī", "再次:zàicì", "见面:jiànmiàn", "讨论:tǎolùn", "细节:xìjié", "。:."),
        correctAnswer = "我们,约定,下,周一,再次,见面,讨论,细节,。",
        audioToSpeak = "我们约定下周一再次见面讨论细节。"
    )
)
