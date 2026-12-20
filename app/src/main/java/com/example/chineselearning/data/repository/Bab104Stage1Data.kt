package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage1Part1Exercises = listOf(
    Exercise(
        id = "u104_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "并",
        targetPinyin = "bìng",
        targetTranslation = "sesungguhnya / dan juga",
        correctAnswer = "sesungguhnya / dan juga",
        audioToSpeak = "并",
        pictureOptions = listOf(
            PictureOption("u104_s1_p1_opt1_1", "sesungguhnya / dan juga", "", R.drawable.art_log_question, true),
            PictureOption("u104_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u104_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u104_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u104_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kenyataannya, menyelesaikan soal bahasa Mandarin ini tidak sesulit yang dibayangkan.",
        targetHanzi = "其实 这 道 题 并 没有 想象 中 那么 难 。",
        targetPinyin = "Qíshí zhè dào tí bìng méiyǒu xiǎngxiàng zhōng nàme nán .",
        wordChips = listOf("其实:Qíshí", "这:zhè", "道:dào", "题:tí", "并:bìng", "没有:méiyǒu", "想象:xiǎngxiàng", "中:zhōng", "那么:nàme", "难:nán", "。:."),
        correctAnswer = "其实,这,道,题,并,没有,想象,中,那么,难,。",
        audioToSpeak = "其实这道题并没有想象中那么难。"
    ),

    Exercise(
        id = "u104_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s1_p1_m3_1", "并", "bìng", "sesungguhnya / dan"),
            MatchPairItem("u104_s1_p1_m3_2", "差点儿", "chàdiǎnr", "hampir saja"),
            MatchPairItem("u104_s1_p1_m3_3", "其实", "qíshí", "sebenarnya"),
            MatchPairItem("u104_s1_p1_m3_4", "幸亏", "xìngkuī", "untung saja")
        )
    ),

    Exercise(
        id = "u104_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesungguhnya / dan juga",
        sentenceWithBlank = "并 (________)",
        targetHanzi = "并",
        targetPinyin = "bìng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "d", "h", "s", "t"),
        audioToSpeak = "并"
    ),

    Exercise(
        id = "u104_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tadi pagi saya hampir saja ketinggalan kereta cepat, untung berangkat lebih awal.",
        targetHanzi = "今早 我 差点儿 错过 高铁 ， 幸亏 提前 出门 了 。",
        targetPinyin = "Jīnzǎo wǒ chàdiǎnr cuòguò gāotiě , xìngkuī tíqián chūmén le .",
        wordChips = listOf("今早:Jīnzǎo", "我:wǒ", "差点儿:chàdiǎnr", "错过:cuòguò", "高铁:gāotiě", "，:,", "幸亏:xìngkuī", "提前:tíqián", "出门:chūmén", "了:le", "。:."),
        correctAnswer = "今早,我,差点儿,错过,高铁,，,幸亏,提前,出门,了,。",
        illustrationRes = 0,
        audioToSpeak = "今早我差点儿错过高铁，幸亏提前出门了。"
    ),

    Exercise(
        id = "u104_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 认真 听取 了 建议 ， 并 立即 修改 了 方案 。",
        targetPinyin = "Tā rènzhēn tīngqǔ le jiànyì , bìng lìjí xiūgǎi le fāngàn .",
        targetTranslation = "Dia menyimak saran dengan saksama dan segera merevisi rancangannya.",
        correctAnswer = "Tā rènzhēn tīngqǔ le jiànyì , bìng lìjí xiūgǎi le fāngàn .\n他 认真 听取 了 建议 ， 并 立即 修改 了 方案 。",
        options = listOf(
            "Tā rènzhēn tīngqǔ le jiànyì , bìng lìjí xiūgǎi le fāngàn .\n他 认真 听取 了 建议 ， 并 立即 修改 了 方案 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "他认真听取了建议，并立即修改了方案。"
    ),

    Exercise(
        id = "u104_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差点儿",
        targetPinyin = "chàdiǎnr",
        targetTranslation = "hampir saja",
        correctAnswer = "hampir saja",
        audioToSpeak = "差点儿",
        pictureOptions = listOf(
            PictureOption("u104_s1_p1_opt7_1", "hampir saja", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u104_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u104_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u104_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u104_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hampir saja",
        sentenceWithBlank = "差点儿 (________)",
        targetHanzi = "差点儿",
        targetPinyin = "chàdiǎnr",
        correctAnswer = "chadianr",
        keyboardKeys = listOf("c", "h", "a", "d", "i", "n", "r", "e", "o", "u", "g", "b"),
        audioToSpeak = "差点儿"
    ),

    Exercise(
        id = "u104_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena jalanan licin seusai hujan, dia hampir saja terpeleset saat berjalan cepat.",
        targetHanzi = "雨后 路面 很 滑 ， 他 走 得 太 快 差点儿 摔倒 。",
        targetPinyin = "Yǔhòu lùmiàn hěn huá , tā zǒu de tài kuài chàdiǎnr shuāidǎo .",
        wordChips = listOf("雨后:Yǔhòu", "路面:lùmiàn", "很:hěn", "滑:huá", "，:,", "他:tā", "走:zǒu", "得:de", "太:tài", "快:kuài", "差点儿:chàdiǎnr", "摔倒:shuāidǎo", "。:."),
        correctAnswer = "雨后,路面,很,滑,，,他,走,得,太,快,差点儿,摔倒,。",
        audioToSpeak = "雨后路面很滑，他走得太快差点儿摔倒。"
    ),

    Exercise(
        id = "u104_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s1_p1_m10_1", "并非", "bìngfēi", "bukanlah"),
            MatchPairItem("u104_s1_p1_m10_2", "差点儿", "chàdiǎnr", "nyaris / hampir"),
            MatchPairItem("u104_s1_p1_m10_3", "想象", "xiǎngxiàng", "membayangkan"),
            MatchPairItem("u104_s1_p1_m10_4", "摔倒", "shuāidǎo", "terjatuh")
        )
    )
)

val bab104Stage1Part2Exercises = listOf(
    Exercise(
        id = "u104_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "底",
        targetPinyin = "dǐ",
        targetTranslation = "dasar / akhir",
        correctAnswer = "dasar / akhir",
        audioToSpeak = "底",
        pictureOptions = listOf(
            PictureOption("u104_s1_p2_opt1_1", "dasar / akhir", "", R.drawable.art_pos_down, true),
            PictureOption("u104_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u104_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u104_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u104_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air danau pegunungan ini begitu jernih hingga bebatuan di dasar air terlihat jelas.",
        targetHanzi = "湖水 清澈 透明 ， 连 湖 底 的 石头 都 看得清 。",
        targetPinyin = "Húshuǐ qīngchè tòumíng , lián hú dǐ de shítou dōu kàndeqīng .",
        wordChips = listOf("湖水:Húshuǐ", "清澈:qīngchè", "透明:tòumíng", "，:,", "连:lián", "湖:hú", "底:dǐ", "的:de", "石头:shítou", "都:dōu", "看得清:kàndeqīng", "。:."),
        correctAnswer = "湖水,清澈,透明,，,连,湖,底,的,石头,都,看得清,。",
        audioToSpeak = "湖水清澈透明，连湖底的石头都看得清。"
    ),

    Exercise(
        id = "u104_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s1_p2_m3_1", "底", "dǐ", "dasar / akhir bulan"),
            MatchPairItem("u104_s1_p2_m3_2", "光", "guāng", "hanya / semata-mata"),
            MatchPairItem("u104_s1_p2_m3_3", "到底", "dàodǐ", "pada akhirnya / sebenarnya"),
            MatchPairItem("u104_s1_p2_m3_4", "行动", "xíngdòng", "tindakan nyata")
        )
    ),

    Exercise(
        id = "u104_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dasar / akhir",
        sentenceWithBlank = "底 (________)",
        targetHanzi = "底",
        targetPinyin = "dǐ",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "n", "g", "b", "h", "s", "t"),
        audioToSpeak = "底"
    ),

    Exercise(
        id = "u104_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya berbicara tanpa tindakan nyata tidak akan pernah membawa perubahan berarti.",
        targetHanzi = "光 说 不 做 是 永远 无法 实现 目标 的 。",
        targetPinyin = "Guāng shuō bú zuò shì yǒngyuǎn wúfǎ shíxiàn mùbiāo de .",
        wordChips = listOf("光:Guāng", "说:shuō", "不:bú", "做:zuò", "是:shì", "永远:yǒngyuǎn", "无法:wúfǎ", "实现:shíxiàn", "目标:mùbiāo", "的:de", "。:."),
        correctAnswer = "光,说,不,做,是,永远,无法,实现,目标,的,。",
        illustrationRes = 0,
        audioToSpeak = "光说不做是永远无法实现目标的。"
    ),

    Exercise(
        id = "u104_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "月底 之前 我们 必须 完成 全部 财务 核算 工作 。",
        targetPinyin = "Yuèdǐ zhīqián wǒmen bìxū wánchéng quánbù cáiwù hésuàn gōngzuò .",
        targetTranslation = "Sebelum akhir bulan kita wajib menyelesaikan seluruh pekerjaan audit keuangan.",
        correctAnswer = "Yuèdǐ zhīqián wǒmen bìxū wánchéng quánbù cáiwù hésuàn gōngzuò .\n月底 之前 我们 必须 完成 全部 财务 核算 工作 。",
        options = listOf(
            "Yuèdǐ zhīqián wǒmen bìxū wánchéng quánbù cáiwù hésuàn gōngzuò .\n月底 之前 我们 必须 完成 全部 财务 核算 工作 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "月底之前我们必须完成全部财务核算工作。"
    ),

    Exercise(
        id = "u104_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光",
        targetPinyin = "guāng",
        targetTranslation = "hanya / cahaya",
        correctAnswer = "hanya / cahaya",
        audioToSpeak = "光",
        pictureOptions = listOf(
            PictureOption("u104_s1_p2_opt7_1", "hanya / cahaya", "", R.drawable.art_sun_morning, true),
            PictureOption("u104_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u104_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u104_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u104_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya / cahaya",
        sentenceWithBlank = "光 (________)",
        targetHanzi = "光",
        targetPinyin = "guāng",
        correctAnswer = "guang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "b", "d", "h", "s", "t"),
        audioToSpeak = "光"
    ),

    Exercise(
        id = "u104_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya mengandalkan satu orang tidak cukup, keberhasilan tim membutuhkan kerja sama semua pihak.",
        targetHanzi = "光 靠 个人 力量 不够 ， 必须 依靠 团队 协作 。",
        targetPinyin = "Guāng kào gèrén lìliàng búgòu , bìxū yīkào tuánduì xiézuò .",
        wordChips = listOf("光:Guāng", "靠:kào", "个人:gèrén", "力量:lìliàng", "不够:búgòu", "，:,", "必须:bìxū", "依靠:yīkào", "团队:tuánduì", "协作:xiézuò", "。:."),
        correctAnswer = "光,靠,个人,力量,不够,，,必须,依靠,团队,协作,。",
        audioToSpeak = "光靠个人力量不够，必须依靠团队协作。"
    ),

    Exercise(
        id = "u104_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s1_p2_m10_1", "月底", "yuèdǐ", "akhir bulan"),
            MatchPairItem("u104_s1_p2_m10_2", "光", "guāng", "cuma / sinar"),
            MatchPairItem("u104_s1_p2_m10_3", "透明", "tòumíng", "jernih / transparan"),
            MatchPairItem("u104_s1_p2_m10_4", "协作", "xiézuò", "kolaborasi")
        )
    )
)
