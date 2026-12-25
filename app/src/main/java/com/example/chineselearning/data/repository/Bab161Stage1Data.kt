package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage1Part1Exercises = listOf(
    Exercise(
        id = "u161_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕竟",
        targetPinyin = "bìjìng",
        targetTranslation = "bagaimanapun juga",
        correctAnswer = "bagaimanapun juga",
        audioToSpeak = "毕竟",
        pictureOptions = listOf(
            PictureOption("u161_s1_p1_opt1_1", "bagaimanapun juga", "", R.drawable.art_log_question, true),
            PictureOption("u161_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u161_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u161_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u161_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便利",
        targetPinyin = "biànlì",
        targetTranslation = "nyaman / memudahkan",
        correctAnswer = "nyaman / memudahkan",
        audioToSpeak = "便利",
        pictureOptions = listOf(
            PictureOption("u161_s1_p1_opt2_1", "nyaman / memudahkan", "", R.drawable.art_digi_internet, true),
            PictureOption("u161_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u161_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u161_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u161_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s1_p1_m3_1", "毕竟", "bìjìng", "bagaimanapun juga"),
            MatchPairItem("u161_s1_p1_m3_2", "便利", "biànlì", "nyaman / memudahkan"),
            MatchPairItem("u161_s1_p1_m3_3", "翅膀", "chìbǎng", "sayap"),
            MatchPairItem("u161_s1_p1_m3_4", "存款", "cúnkuǎn", "deposito / tabungan")
        )
    ),

    Exercise(
        id = "u161_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimanapun juga",
        sentenceWithBlank = "毕竟 (________)",
        targetHanzi = "毕竟",
        targetPinyin = "bìjìng",
        correctAnswer = "bijing",
        keyboardKeys = listOf("b", "i", "j", "n", "g", "a", "l", "c", "h", "u", "k", "e"),
        audioToSpeak = "毕竟"
    ),

    Exercise(
        id = "u161_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyaman / memudahkan",
        sentenceWithBlank = "便利 (________)",
        targetHanzi = "便利",
        targetPinyin = "biànlì",
        correctAnswer = "bianli",
        keyboardKeys = listOf("b", "i", "a", "n", "l", "j", "g", "c", "h", "u", "k", "e"),
        audioToSpeak = "便利"
    ),

    Exercise(
        id = "u161_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 毕竟 是 刚 入职 的 新人 ， 需要 时间 适应 流程 。",
        targetPinyin = "Tā bìjìng shì gāng rùzhí de xīnrén , xūyào shíjiān shìyìng liúchéng .",
        targetTranslation = "Bagaimanapun juga ia karyawan baru yang baru masuk, butuh waktu beradaptasi dengan alur kerja.",
        correctAnswer = "Tā bìjìng shì gāng rùzhí de xīnrén , xūyào shíjiān shìyìng liúchéng .\n他 毕竟 是 刚 入职 的 新人 ， 需要 时间 适应 流程 。",
        options = listOf(
            "Tā bìjìng shì gāng rùzhí de xīnrén , xūyào shíjiān shìyìng liúchéng .\n他 毕竟 是 刚 入职 的 新人 ， 需要 时间 适应 流程 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "他毕竟是刚入职的新人，需要时间适应流程。"
    ),

    Exercise(
        id = "u161_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "移动 支付 为 日常 消费 带来 了 极大 的 便利 。",
        targetPinyin = "Yídòng zhīfù wèi rìcháng xiāofèi dàilái le jídà de biànlì .",
        targetTranslation = "Pembayaran seluler membawa kemudahan sangat besar bagi transaksi harian.",
        correctAnswer = "Yídòng zhīfù wèi rìcháng xiāofèi dàilái le jídà de biànlì .\n移动 支付 为 日常 消费 带来 了 极大 的 便利 。",
        options = listOf(
            "Yídòng zhīfù wèi rìcháng xiāofèi dàilái le jídà de biànlì .\n移动 支付 为 日常 消费 带来 了 极大 的 便利 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "移动支付为日常消费带来了极大的便利。"
    ),

    Exercise(
        id = "u161_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekitar kantor ini sangat mudah diakses karena dekat stasiun kereta bawah tanah.",
        targetHanzi = "公司 附近 地铁 交通 非常 便利 。",
        targetPinyin = "Gōngsī fùjìn dìtiě jiāotōng fēicháng biànlì .",
        wordChips = listOf("公司:Gōngsī", "附近:fùjìn", "地铁:dìtiě", "交通:jiāotōng", "非常:fēicháng", "便利:biànlì", "。:."),
        correctAnswer = "公司,附近,地铁,交通,非常,便利,。",
        illustrationRes = 0,
        audioToSpeak = "公司附近地铁交通非常便利。"
    ),

    Exercise(
        id = "u161_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimanapun juga investasi besar ini membutuhkan perhitungan anggaran yang cermat.",
        targetHanzi = "这 毕竟 是 一 笔 重要 预算 ， 必须 谨慎 。",
        targetPinyin = "Zhè bìjìng shì yì bǐ zhòngyào yùsuàn , bìxū jǐnshèn .",
        wordChips = listOf("这:Zhè", "毕竟:bìjìng", "是:shì", "一:yì", "笔:bǐ", "重要:zhòngyào", "预算:yùsuàn", "，:,", "必须:bìxū", "谨慎:jǐnshèn", "。:."),
        correctAnswer = "这,毕竟,是,一,笔,重要,预算,，,必须,谨慎,。",
        audioToSpeak = "这毕竟是一笔重要预算，必须谨慎。"
    ),

    Exercise(
        id = "u161_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Layanan perbankan daring sangat memudahkan nasabah mengelola dana setiap saat.",
        targetHanzi = "网上 银行 极大 便利 了 客户 理财 。",
        targetPinyin = "Wǎngshàng yínháng jídà biànlì le kèhù lǐcái .",
        wordChips = listOf("网上:Wǎngshàng", "银行:yínháng", "极大:jídà", "便利:biànlì", "了:le", "客户:kèhù", "理财:lǐcái", "。:."),
        correctAnswer = "网上,银行,极大,便利,了,客户,理财,。",
        audioToSpeak = "网上银行极大便利了客户理财。"
    )
)

val bab161Stage1Part2Exercises = listOf(
    Exercise(
        id = "u161_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翅膀",
        targetPinyin = "chìbǎng",
        targetTranslation = "sayap",
        correctAnswer = "sayap",
        audioToSpeak = "翅膀",
        pictureOptions = listOf(
            PictureOption("u161_s1_p2_opt1_1", "sayap", "", R.drawable.art_nature_bird, true),
            PictureOption("u161_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u161_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u161_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u161_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存款",
        targetPinyin = "cúnkuǎn",
        targetTranslation = "deposito / tabungan",
        correctAnswer = "deposito / tabungan",
        audioToSpeak = "存款",
        pictureOptions = listOf(
            PictureOption("u161_s1_p2_opt2_1", "deposito / tabungan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u161_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u161_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u161_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s1_p2_m3_1", "翅膀", "chìbǎng", "sayap"),
            MatchPairItem("u161_s1_p2_m3_2", "存款", "cúnkuǎn", "deposito / tabungan"),
            MatchPairItem("u161_s1_p2_m3_3", "毕竟", "bìjìng", "bagaimanapun juga"),
            MatchPairItem("u161_s1_p2_m3_4", "便利", "biànlì", "nyaman / memudahkan")
        )
    ),

    Exercise(
        id = "u161_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sayap",
        sentenceWithBlank = "翅膀 (________)",
        targetHanzi = "翅膀",
        targetPinyin = "chìbǎng",
        correctAnswer = "chibang",
        keyboardKeys = listOf("c", "h", "i", "b", "a", "n", "g", "u", "k", "j", "l", "e"),
        audioToSpeak = "翅膀"
    ),

    Exercise(
        id = "u161_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "deposito / tabungan",
        sentenceWithBlank = "存款 (________)",
        targetHanzi = "存款",
        targetPinyin = "cúnkuǎn",
        correctAnswer = "cunkuan",
        keyboardKeys = listOf("c", "u", "n", "k", "a", "h", "i", "b", "g", "j", "l", "e"),
        audioToSpeak = "存款"
    ),

    Exercise(
        id = "u161_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科技 创新 为 现代 经济 发展 插 上 了 腾飞 的 翅膀 。",
        targetPinyin = "Kējì chuàngxīn wèi xiàndài jīngjì fāzhǎn chā shàng le téngfēi de chìbǎng .",
        targetTranslation = "Inovasi teknologi memberi sayap bagi pertumbuhan ekonomi modern untuk melesat tinggi.",
        correctAnswer = "Kējì chuàngxīn wèi xiàndài jīngjì fāzhǎn chā shàng le téngfēi de chìbǎng .\n科技 创新 为 现代 经济 发展 插 上 了 腾飞 的 翅膀 。",
        options = listOf(
            "Kējì chuàngxīn wèi xiàndài jīngjì fāzhǎn chā shàng le téngfēi de chìbǎng .\n科技 创新 为 现代 经济 发展 插 上 了 腾飞 的 翅膀 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "科技创新为现代经济发展插上了腾飞的翅膀。"
    ),

    Exercise(
        id = "u161_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "养成 每 月 定期 存款 的 习惯 能 让 财务 更 稳健 。",
        targetPinyin = "Yǎngchéng měi yuè dìngqī cúnkuǎn de xíguàn néng ràng cáiwù gèng wěnjiàn .",
        targetTranslation = "Membiasakan menabung rutin tiap bulan membuat keuangan lebih stabil.",
        correctAnswer = "Yǎngchéng měi yuè dìngqī cúnkuǎn de xíguàn néng ràng cáiwù gèng wěnjiàn .\n养成 每 月 定期 存款 的 习惯 能 让 财务 更 稳健 。",
        options = listOf(
            "Yǎngchéng měi yuè dìngqī cúnkuǎn de xíguàn néng ràng cáiwù gèng wěnjiàn .\n养成 每 月 定期 存款 的 习惯 能 让 财务 更 稳健 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "养成每月定期存款的习惯能让财务更稳健。"
    ),

    Exercise(
        id = "u161_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia pergi ke bank untuk mengurus deposito berjangka satu tahun.",
        targetHanzi = "她 去 银行 办理 一 年 期 定期 存款 。",
        targetPinyin = "Tā qù yínháng bànlǐ yì nián qī dìngqī cúnkuǎn .",
        wordChips = listOf("她:Tā", "去:qù", "银行:yínháng", "办理:bànlǐ", "一:yì", "年:nián", "期:qī", "定期:dìngqī", "存款:cúnkuǎn", "。:."),
        correctAnswer = "她,去,银行,办理,一,年,期,定期,存款,。",
        illustrationRes = 0,
        audioToSpeak = "她去银行办理一年期定期存款。"
    ),

    Exercise(
        id = "u161_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seekor burung putih mengepakkan sayapnya terbang melintasi danau yang tenang.",
        targetHanzi = "白 鸟 展开 翅膀 飞 过 平静 的 湖面 。",
        targetPinyin = "Bái niǎo zhǎnkāi chìbǎng fēi guò píngjìng de húmiàn .",
        wordChips = listOf("白:Bái", "鸟:niǎo", "展开:zhǎnkāi", "翅膀:chìbǎng", "飞:fēi", "过:guò", "平静:píngjìng", "的:de", "湖面:húmiàn", "。:."),
        correctAnswer = "白,鸟,展开,翅膀,飞,过,平静,的,湖面,。",
        audioToSpeak = "白鸟展开翅膀飞过平静的湖面。"
    ),

    Exercise(
        id = "u161_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tabungan dana darurat sangat berguna saat menghadapi pengeluaran tak terduga.",
        targetHanzi = "留 有 应急 存款 可以 应对 突发 支出 。",
        targetPinyin = "Liú yǒu yìngjí cúnkuǎn kěyǐ yìngduì tūfā zhīchū .",
        wordChips = listOf("留:Liú", "有:yǒu", "应急:yìngjí", "存款:cúnkuǎn", "可以:kěyǐ", "应对:yìngduì", "突发:tūfā", "支出:zhīchū", "。:."),
        correctAnswer = "留,有,应急,存款,可以,应对,突发,支出,。",
        audioToSpeak = "留有应急存款可以应对突发支出。"
    )
)
