package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage1Part1Exercises = listOf(
    Exercise(
        id = "u160_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出售",
        targetPinyin = "chūshòu",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "出售",
        pictureOptions = listOf(
            PictureOption("u160_s1_p1_opt1_1", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u160_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u160_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u160_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促进",
        targetPinyin = "cùjìn",
        targetTranslation = "mendorong / memajukan",
        correctAnswer = "mendorong / memajukan",
        audioToSpeak = "促进",
        pictureOptions = listOf(
            PictureOption("u160_s1_p1_opt2_1", "mendorong / memajukan", "", R.drawable.art_pos_up, true),
            PictureOption("u160_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u160_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u160_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u160_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s1_p1_m3_1", "出售", "chūshòu", "menjual"),
            MatchPairItem("u160_s1_p1_m3_2", "促进", "cùjìn", "mendorong / memajukan"),
            MatchPairItem("u160_s1_p1_m3_3", "促销", "cùxiāo", "promosi penjualan"),
            MatchPairItem("u160_s1_p1_m3_4", "电商", "diànshāng", "e-dagang / niaga daring")
        )
    ),

    Exercise(
        id = "u160_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjual",
        sentenceWithBlank = "出售 (________)",
        targetHanzi = "出售",
        targetPinyin = "chūshòu",
        correctAnswer = "chushou",
        keyboardKeys = listOf("c", "h", "u", "s", "o", "j", "i", "n", "x", "a", "d", "g"),
        audioToSpeak = "出售"
    ),

    Exercise(
        id = "u160_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong / memajukan",
        sentenceWithBlank = "促进 (________)",
        targetHanzi = "促进",
        targetPinyin = "cùjìn",
        correctAnswer = "cujin",
        keyboardKeys = listOf("c", "u", "j", "i", "n", "h", "s", "o", "x", "a", "d", "g"),
        audioToSpeak = "促进"
    ),

    Exercise(
        id = "u160_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 专卖店 主要 出售 手工 制作 的 环保 皮革 包 。",
        targetPinyin = "Zhè jiā zhuānmàidiàn zhǔyào chūshòu shǒugōng zhìzuò de huánbǎo pígé bāo .",
        targetTranslation = "Toko khusus ini terutama menjual tas kulit ramah lingkungan buatan tangan.",
        correctAnswer = "Zhè jiā zhuānmàidiàn zhǔyào chūshòu shǒugōng zhìzuò de huánbǎo pígé bāo .\n这 家 专卖店 主要 出售 手工 制作 的 环保 皮革 包 。",
        options = listOf(
            "Zhè jiā zhuānmàidiàn zhǔyào chūshòu shǒugōng zhìzuò de huánbǎo pígé bāo .\n这 家 专卖店 主要 出售 手工 制作 的 环保 皮革 包 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这家专卖店主要出售手工制作的环保皮革包。"
    ),

    Exercise(
        id = "u160_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "国际 贸易 博览会 有效 促进 了 两 国 经济 交流 。",
        targetPinyin = "Guójì màoyì bólǎnhuì yǒuxiào cùjìn le liǎng guó jīngjì jiāoliú .",
        targetTranslation = "Pameran dagang internasional secara efektif mendorong pertukaran ekonomi kedua negara.",
        correctAnswer = "Guójì màoyì bólǎnhuì yǒuxiào cùjìn le liǎng guó jīngjì jiāoliú .\n国际 贸易 博览会 有效 促进 了 两 国 经济 交流 。",
        options = listOf(
            "Guójì màoyì bólǎnhuì yǒuxiào cùjìn le liǎng guó jīngjì jiāoliú .\n国际 贸易 博览会 有效 促进 了 两 国 经济 交流 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "国际贸易博览会有效促进了两国经济交流。"
    ),

    Exercise(
        id = "u160_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunikasi yang tulus dapat mendorong kerja sama yang saling menguntungkan.",
        targetHanzi = "坦诚 沟通 能够 促进 双方 合作 共赢 。",
        targetPinyin = "Tǎnchéng gōutōng nénggòu cùjìn shuāngfāng hézuò gòngyíng .",
        wordChips = listOf("坦诚:Tǎnchéng", "沟通:gōutōng", "能够:nénggòu", "促进:cùjìn", "双方:shuāngfāng", "合作:hézuò", "共赢:gòngyíng", "。:."),
        correctAnswer = "坦诚,沟通,能够,促进,双方,合作,共赢,。",
        illustrationRes = 0,
        audioToSpeak = "坦诚沟通能够促进双方合作共赢。"
    ),

    Exercise(
        id = "u160_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko buku ini juga menjual beragam kartu pos seni buatan lokal.",
        targetHanzi = "书店 里 还 出售 精美 的 艺术 明信片 。",
        targetPinyin = "Shūdiàn lǐ hái chūshòu jīngměi de yìshù míngxìnpiàn .",
        wordChips = listOf("书店:Shūdiàn", "里:lǐ", "还:hái", "出售:chūshòu", "精美:jīngměi", "的:de", "艺术:yìshù", "明信片:míngxìnpiàn", "。:."),
        correctAnswer = "书店,里,还,出售,精美,的,艺术,明信片,。",
        audioToSpeak = "书店里还出售精美的艺术明信片。"
    ),

    Exercise(
        id = "u160_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebijakan baru ini membantu mendorong pertumbuhan pesat ekonomi hijau.",
        targetHanzi = "这 项 政策 有助于 促进 绿色 经济 增长 。",
        targetPinyin = "Zhè xiàng zhèngcè yǒuzhùyú cùjìn lǜsè jīngjì zēngzhǎng .",
        wordChips = listOf("这:Zhè", "项:xiàng", "政策:zhèngcè", "有助于:yǒuzhùyú", "促进:cùjìn", "绿色:lǜsè", "经济:jīngjì", "增长:zēngzhǎng", "。:."),
        correctAnswer = "这,项,政策,有助于,促进,绿色,经济,增长,。",
        audioToSpeak = "这项政策有助于促进绿色经济增长。"
    )
)

val bab160Stage1Part2Exercises = listOf(
    Exercise(
        id = "u160_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促销",
        targetPinyin = "cùxiāo",
        targetTranslation = "promosi penjualan",
        correctAnswer = "promosi penjualan",
        audioToSpeak = "促销",
        pictureOptions = listOf(
            PictureOption("u160_s1_p2_opt1_1", "promosi penjualan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u160_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u160_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u160_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u160_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电商",
        targetPinyin = "diànshāng",
        targetTranslation = "e-dagang / niaga daring",
        correctAnswer = "e-dagang / niaga daring",
        audioToSpeak = "电商",
        pictureOptions = listOf(
            PictureOption("u160_s1_p2_opt2_1", "e-dagang / niaga daring", "", R.drawable.art_digi_internet, true),
            PictureOption("u160_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u160_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u160_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u160_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s1_p2_m3_1", "促销", "cùxiāo", "promosi penjualan"),
            MatchPairItem("u160_s1_p2_m3_2", "电商", "diànshāng", "e-dagang / niaga daring"),
            MatchPairItem("u160_s1_p2_m3_3", "出售", "chūshòu", "menjual"),
            MatchPairItem("u160_s1_p2_m3_4", "促进", "cùjìn", "mendorong / memajukan")
        )
    ),

    Exercise(
        id = "u160_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "promosi penjualan",
        sentenceWithBlank = "促销 (________)",
        targetHanzi = "促销",
        targetPinyin = "cùxiāo",
        correctAnswer = "cuxiao",
        keyboardKeys = listOf("c", "u", "x", "i", "a", "o", "d", "n", "s", "h", "g", "j"),
        audioToSpeak = "促销"
    ),

    Exercise(
        id = "u160_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "e-dagang / niaga daring",
        sentenceWithBlank = "电商 (________)",
        targetHanzi = "电商",
        targetPinyin = "diànshāng",
        correctAnswer = "dianshang",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "g", "c", "u", "x", "o", "j"),
        audioToSpeak = "电商"
    ),

    Exercise(
        id = "u160_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商场 在 节假日 推出 了 力度 很 大 的 促销 活动 。",
        targetPinyin = "Shāngchǎng zài jiéjiàrì tuīchū le lìdù hěn dà de cùxiāo huódòng .",
        targetTranslation = "Pusat perbelanjaan meluncurkan kampanye promosi penjualan besar-besaran saat hari libur.",
        correctAnswer = "Shāngchǎng zài jiéjiàrì tuīchū le lìdù hěn dà de cùxiāo huódòng .\n商场 在 节假日 推出 了 力度 很 大 的 促销 活动 。",
        options = listOf(
            "Shāngchǎng zài jiéjiàrì tuīchū le lìdù hěn dà de cùxiāo huódòng .\n商场 在 节假日 推出 了 力度 很 大 的 促销 活动 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "商场在节假日推出了力度很大的促销活动。"
    ),

    Exercise(
        id = "u160_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "跨境 电商 平台 让 地方 特产 顺利 走向 世界 。",
        targetPinyin = "Kuàjìng diànshāng píngtái ràng dìfāng tèchǎn shùnlì zǒuxiàng shìjiè .",
        targetTranslation = "Platform e-dagang lintas negara memudahkan produk khas daerah menembus pasar dunia.",
        correctAnswer = "Kuàjìng diànshāng píngtái ràng dìfāng tèchǎn shùnlì zǒuxiàng shìjiè .\n跨境 电商 平台 让 地方 特产 顺利 走向 世界 。",
        options = listOf(
            "Kuàjìng diànshāng píngtái ràng dìfāng tèchǎn shùnlì zǒuxiàng shìjiè .\n跨境 电商 平台 让 地方 特产 顺利 走向 世界 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "跨境电商平台让地方特产顺利走向世界。"
    ),

    Exercise(
        id = "u160_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak petani kini menjual buah segar secara langsung lewat platform e-dagang.",
        targetHanzi = "许多 果农 通过 电商 平台 销售 新鲜 水果 。",
        targetPinyin = "Xǔduō guǒnóng tōngguò diànshāng píngtái xiāoshòu xīnxiān shuǐguǒ .",
        wordChips = listOf("许多:Xǔduō", "果农:guǒnóng", "通过:tōngguò", "电商:diànshāng", "平台:píngtái", "销售:xiāoshòu", "新鲜:xīnxiān", "水果:shuǐguǒ", "。:."),
        correctAnswer = "许多,果农,通过,电商,平台,销售,新鲜,水果,。",
        illustrationRes = 0,
        audioToSpeak = "许多果农通过电商平台销售新鲜水果。"
    ),

    Exercise(
        id = "u160_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini seluruh pakaian musim dingin di toko sedang promosi diskon.",
        targetHanzi = "本 周末 店 里 的 冬季 服装 正在 促销 。",
        targetPinyin = "Běn zhōumò diàn lǐ de dōngjì fúzhuāng zhèngzài cùxiāo .",
        wordChips = listOf("本:Běn", "周末:zhōumò", "店:diàn", "里:lǐ", "的:de", "冬季:dōngjì", "服装:fúzhuāng", "正在:zhèngzài", "促销:cùxiāo", "。:."),
        correctAnswer = "本,周末,店,里,的,冬季,服装,正在,促销,。",
        audioToSpeak = "本周末店里的冬季服装正在促销。"
    ),

    Exercise(
        id = "u160_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perkembangan pesat e-dagang membawa kemudahan besar bagi kehidupan sehari-hari.",
        targetHanzi = "电商 的 快速 发展 给 生活 带来 很 大 便利 。",
        targetPinyin = "Diànshāng de kuàisù fāzhǎn gěi shēnghuó dàilái hěn dà biànlì .",
        wordChips = listOf("电商:Diànshāng", "的:de", "快速:kuàisù", "发展:fāzhǎn", "给:gěi", "生活:shēnghuó", "带来:dàilái", "很:hěn", "大:dà", "便利:biànlì", "。:."),
        correctAnswer = "电商,的,快速,发展,给,生活,带来,很,大,便利,。",
        audioToSpeak = "电商的快速发展给生活带来很大便利。"
    )
)
