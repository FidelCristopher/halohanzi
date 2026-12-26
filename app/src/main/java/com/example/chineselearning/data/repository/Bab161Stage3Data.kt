package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage3Part1Exercises = listOf(
    Exercise(
        id = "u161_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利益",
        targetPinyin = "lìyì",
        targetTranslation = "kepentingan / manfaat",
        correctAnswer = "kepentingan / manfaat",
        audioToSpeak = "利益",
        pictureOptions = listOf(
            PictureOption("u161_s3_p1_opt1_1", "kepentingan / manfaat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u161_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u161_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u161_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u161_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "税",
        targetPinyin = "shuì",
        targetTranslation = "pajak",
        correctAnswer = "pajak",
        audioToSpeak = "税",
        pictureOptions = listOf(
            PictureOption("u161_s3_p1_opt2_1", "pajak", "", R.drawable.art_work_clipboard, true),
            PictureOption("u161_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u161_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u161_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u161_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s3_p1_m3_1", "利益", "lìyì", "kepentingan / manfaat"),
            MatchPairItem("u161_s3_p1_m3_2", "税", "shuì", "pajak"),
            MatchPairItem("u161_s3_p1_m3_3", "投", "tóu", "melempar / menyetor"),
            MatchPairItem("u161_s3_p1_m3_4", "投入", "tóurù", "berinvestasi / mencurahkan")
        )
    ),

    Exercise(
        id = "u161_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepentingan / manfaat",
        sentenceWithBlank = "利益 (________)",
        targetHanzi = "利益",
        targetPinyin = "lìyì",
        correctAnswer = "liyi",
        keyboardKeys = listOf("l", "i", "y", "s", "h", "u", "t", "o", "r", "a", "n", "e"),
        audioToSpeak = "利益"
    ),

    Exercise(
        id = "u161_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pajak",
        sentenceWithBlank = "税 (________)",
        targetHanzi = "税",
        targetPinyin = "shuì",
        correctAnswer = "shui",
        keyboardKeys = listOf("s", "h", "u", "i", "l", "y", "t", "o", "r", "a", "n", "e"),
        audioToSpeak = "税"
    ),

    Exercise(
        id = "u161_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 合作 协议 充分 保障 了 双方 的 共同 利益 。",
        targetPinyin = "Zhè xiàng hézuò xiéyì chōngfèn bǎozhàng le shuāngfāng de gòngtóng lìyì .",
        targetTranslation = "Perjanjian kerja sama ini menjamin penuh kepentingan bersama kedua belah pihak.",
        correctAnswer = "Zhè xiàng hézuò xiéyì chōngfèn bǎozhàng le shuāngfāng de gòngtóng lìyì .\n这 项 合作 协议 充分 保障 了 双方 的 共同 利益 。",
        options = listOf(
            "Zhè xiàng hézuò xiéyì chōngfèn bǎozhàng le shuāngfāng de gòngtóng lìyì .\n这 项 合作 协议 充分 保障 了 双方 的 共同 利益 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "这项合作协议充分保障了双方的共同利益。"
    ),

    Exercise(
        id = "u161_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "按时 依法 纳 税 是 每 家 企业 的 基本 义务 。",
        targetPinyin = "Ànshí yīfǎ nà shuì shì měi jiā qǐyè de jīběn yìwù .",
        targetTranslation = "Membayar pajak tepat waktu sesuai hukum adalah kewajiban dasar setiap perusahaan.",
        correctAnswer = "Ànshí yīfǎ nà shuì shì měi jiā qǐyè de jīběn yìwù .\n按时 依法 纳 税 是 每 家 企业 的 基本 义务 。",
        options = listOf(
            "Ànshí yīfǎ nà shuì shì měi jiā qǐyè de jīběn yìwù .\n按时 依法 纳 税 是 每 家 企业 的 基本 义务 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "按时依法纳税是每家企业的基本义务。"
    ),

    Exercise(
        id = "u161_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus selalu mengutamakan kepentingan pelanggan dalam setiap layanan.",
        targetHanzi = "我们 始终 把 顾客 利益 放 在 第一 位 。",
        targetPinyin = "Wǒmen shǐzhōng bǎ gùkè lìyì fàng zài dìyī wèi .",
        wordChips = listOf("我们:Wǒmen", "始终:shǐzhōng", "把:bǎ", "顾客:gùkè", "利益:lìyì", "放:fàng", "在:zài", "第一:dìyī", "位:wèi", "。:."),
        correctAnswer = "我们,始终,把,顾客,利益,放,在,第一,位,。",
        illustrationRes = 0,
        audioToSpeak = "我们始终把顾客利益放在第一位。"
    ),

    Exercise(
        id = "u161_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebijakan baru ini melindungi kepentingan sah para konsumen dengan baik.",
        targetHanzi = "新 法规 有效 维护 了 消费者 的 合法 利益 。",
        targetPinyin = "Xīn fǎguī yǒuxiào wéihù le xiāofèizhě de héfǎ lìyì .",
        wordChips = listOf("新:Xīn", "法规:fǎguī", "有效:yǒuxiào", "维护:wéihù", "了:le", "消费者:xiāofèizhě", "的:de", "合法:héfǎ", "利益:lìyì", "。:."),
        correctAnswer = "新,法规,有效,维护,了,消费者,的,合法,利益,。",
        audioToSpeak = "新法规有效维护了消费者的合法利益。"
    ),

    Exercise(
        id = "u161_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga di daftar belanja ini sudah termasuk seluruh pajak terkait.",
        targetHanzi = "这 张 报价 单 上 的 价格 已经 含 税 。",
        targetPinyin = "Zhè zhāng bàojià dān shàng de jiàgé yǐjīng hán shuì .",
        wordChips = listOf("这:Zhè", "张:zhāng", "报价:bàojià", "单:dān", "上:shàng", "的:de", "价格:jiàgé", "已经:yǐjīng", "含:hán", "税:shuì", "。:."),
        correctAnswer = "这,张,报价,单,上,的,价格,已经,含,税,。",
        audioToSpeak = "这张报价单上的价格已经含税。"
    )
)

val bab161Stage3Part2Exercises = listOf(
    Exercise(
        id = "u161_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投",
        targetPinyin = "tóu",
        targetTranslation = "melempar / menyetor",
        correctAnswer = "melempar / menyetor",
        audioToSpeak = "投",
        pictureOptions = listOf(
            PictureOption("u161_s3_p2_opt1_1", "melempar / menyetor", "", R.drawable.art_sport_soccer, true),
            PictureOption("u161_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u161_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u161_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u161_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投入",
        targetPinyin = "tóurù",
        targetTranslation = "berinvestasi / mencurahkan",
        correctAnswer = "berinvestasi / mencurahkan",
        audioToSpeak = "投入",
        pictureOptions = listOf(
            PictureOption("u161_s3_p2_opt2_1", "berinvestasi / mencurahkan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u161_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u161_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u161_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s3_p2_m3_1", "投", "tóu", "melempar / menyetor"),
            MatchPairItem("u161_s3_p2_m3_2", "投入", "tóurù", "berinvestasi / mencurahkan"),
            MatchPairItem("u161_s3_p2_m3_3", "利益", "lìyì", "kepentingan / manfaat"),
            MatchPairItem("u161_s3_p2_m3_4", "税", "shuì", "pajak")
        )
    ),

    Exercise(
        id = "u161_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melempar / menyetor",
        sentenceWithBlank = "投 (________)",
        targetHanzi = "投",
        targetPinyin = "tóu",
        correctAnswer = "tou",
        keyboardKeys = listOf("t", "o", "u", "r", "l", "i", "y", "s", "h", "a", "n", "e"),
        audioToSpeak = "投"
    ),

    Exercise(
        id = "u161_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berinvestasi / mencurahkan",
        sentenceWithBlank = "投入 (________)",
        targetHanzi = "投入",
        targetPinyin = "tóurù",
        correctAnswer = "touru",
        keyboardKeys = listOf("t", "o", "u", "r", "l", "i", "y", "s", "h", "a", "n", "e"),
        audioToSpeak = "投入"
    ),

    Exercise(
        id = "u161_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 填 好 的 意见 表 投 进 门口 的 建议箱 。",
        targetPinyin = "Qǐng bǎ tián hǎo de yìjiàn biǎo tóu jìn ménkǒu de jiànyìxiāng .",
        targetTranslation = "Harap masukkan formulir saran yang sudah diisi ke kotak saran di pintu masuk.",
        correctAnswer = "Qǐng bǎ tián hǎo de yìjiàn biǎo tóu jìn ménkǒu de jiànyìxiāng .\n请 把 填 好 的 意见 表 投 进 门口 的 建议箱 。",
        options = listOf(
            "Qǐng bǎ tián hǎo de yìjiàn biǎo tóu jìn ménkǒu de jiànyìxiāng .\n请 把 填 好 的 意见 表 投 进 门口 的 建议箱 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "请把填好的意见表投进门口的建议箱。"
    ),

    Exercise(
        id = "u161_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "政府 每年 投入 大量 资金 支持 基础 科学 研究 。",
        targetPinyin = "Zhèngfǔ měinián tóurù dàliàng zījīn zhīchí jīchǔ kēxué yánjiū .",
        targetTranslation = "Pemerintah setiap tahun menginvestasikan banyak dana untuk mendukung riset sains dasar.",
        correctAnswer = "Zhèngfǔ měinián tóurù dàliàng zījīn zhīchí jīchǔ kēxué yánjiū .\n政府 每年 投入 大量 资金 支持 基础 科学 研究 。",
        options = listOf(
            "Zhèngfǔ měinián tóurù dàliàng zījīn zhīchí jīchǔ kēxué yánjiū .\n政府 每年 投入 大量 资金 支持 基础 科学 研究 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "政府每年投入大量资金支持基础科学研究。"
    ),

    Exercise(
        id = "u161_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia mencurahkan segenap tenaga dan perhatian untuk proyek energi bersih ini.",
        targetHanzi = "她 全身心 投入 这 项 环保 研发 工作 。",
        targetPinyin = "Tā quánshēnxīn tóurù zhè xiàng huánbǎo yánfā gōngzuò .",
        wordChips = listOf("她:Tā", "全身心:quánshēnxīn", "投入:tóurù", "这:zhè", "项:xiàng", "环保:huánbǎo", "研发:yánfā", "工作:gōngzuò", "。:."),
        correctAnswer = "她,全身心,投入,这,项,环保,研发,工作,。",
        illustrationRes = 0,
        audioToSpeak = "她全身心投入这项环保研发工作。"
    ),

    Exercise(
        id = "u161_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan memutuskan menyetor dana tambahan guna mempercepat proyek.",
        targetHanzi = "公司 决定 向 这 个 项目 投 一 笔 资金 。",
        targetPinyin = "Gōngsī juédìng xiàng zhè ge xiàngmù tóu yì bǐ zījīn .",
        wordChips = listOf("公司:Gōngsī", "决定:juédìng", "向:xiàng", "这:zhè", "个:ge", "项目:xiàngmù", "投:tóu", "一:yì", "笔:bǐ", "资金:zījīn", "。:."),
        correctAnswer = "公司,决定,向,这,个,项目,投,一,笔,资金,。",
        audioToSpeak = "公司决定向这个项目投一笔资金。"
    ),

    Exercise(
        id = "u161_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalur kereta cepat baru itu akan resmi dioperasikan bulan depan.",
        targetHanzi = "新 修建 的 高铁 下 个 月 投入 使用 。",
        targetPinyin = "Xīn xiūjiàn de gāotiě xià ge yuè tóurù shǐyòng .",
        wordChips = listOf("新:Xīn", "修建:xiūjiàn", "的:de", "高铁:gāotiě", "下:xià", "个:ge", "月:yuè", "投入:tóurù", "使用:shǐyòng", "。:."),
        correctAnswer = "新,修建,的,高铁,下,个,月,投入,使用,。",
        audioToSpeak = "新修建的高铁下个月投入使用。"
    )
)
