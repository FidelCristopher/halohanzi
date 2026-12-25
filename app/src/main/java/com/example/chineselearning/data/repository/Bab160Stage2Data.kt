package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage2Part1Exercises = listOf(
    Exercise(
        id = "u160_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进口",
        targetPinyin = "jìnkǒu",
        targetTranslation = "mengimpor / impor",
        correctAnswer = "mengimpor / impor",
        audioToSpeak = "进口",
        pictureOptions = listOf(
            PictureOption("u160_s2_p1_opt1_1", "mengimpor / impor", "", R.drawable.art_pos_in, true),
            PictureOption("u160_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u160_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u160_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u160_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客服",
        targetPinyin = "kèfú",
        targetTranslation = "layanan pelanggan",
        correctAnswer = "layanan pelanggan",
        audioToSpeak = "客服",
        pictureOptions = listOf(
            PictureOption("u160_s2_p1_opt2_1", "layanan pelanggan", "", R.drawable.art_two_friends, true),
            PictureOption("u160_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u160_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u160_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u160_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s2_p1_m3_1", "进口", "jìnkǒu", "mengimpor / impor"),
            MatchPairItem("u160_s2_p1_m3_2", "客服", "kèfú", "layanan pelanggan"),
            MatchPairItem("u160_s2_p1_m3_3", "客户", "kèhù", "klien / pelanggan"),
            MatchPairItem("u160_s2_p1_m3_4", "名牌", "míngpái", "merek terkenal")
        )
    ),

    Exercise(
        id = "u160_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengimpor / impor",
        sentenceWithBlank = "进口 (________)",
        targetHanzi = "进口",
        targetPinyin = "jìnkǒu",
        correctAnswer = "jinkou",
        keyboardKeys = listOf("j", "i", "n", "k", "o", "u", "e", "f", "h", "m", "g", "p"),
        audioToSpeak = "进口"
    ),

    Exercise(
        id = "u160_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "layanan pelanggan",
        sentenceWithBlank = "客服 (________)",
        targetHanzi = "客服",
        targetPinyin = "kèfú",
        correctAnswer = "kefu",
        keyboardKeys = listOf("k", "e", "f", "u", "j", "i", "n", "o", "h", "m", "g", "p"),
        audioToSpeak = "客服"
    ),

    Exercise(
        id = "u160_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 的 进口 食品 专区 摆满 了 各 国 特色 零食 。",
        targetPinyin = "Chāoshì de jìnkǒu shípǐn zhuānqū bǎimǎn le gè guó tèsè língshí .",
        targetTranslation = "Area khusus makanan impor di supermarket penuh dengan camilan khas berbagai negara.",
        correctAnswer = "Chāoshì de jìnkǒu shípǐn zhuānqū bǎimǎn le gè guó tèsè língshí .\n超市 的 进口 食品 专区 摆满 了 各 国 特色 零食 。",
        options = listOf(
            "Chāoshì de jìnkǒu shípǐn zhuānqū bǎimǎn le gè guó tèsè língshí .\n超市 的 进口 食品 专区 摆满 了 各 国 特色 零食 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "超市的进口食品专区摆满了各国特色零食。"
    ),

    Exercise(
        id = "u160_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "如果 订单 遇到 问题 ， 可以 随时 联系 在线 客服 。",
        targetPinyin = "Rúguǒ dìngdān yùdào wèntí , kěyǐ suíshí liánxì zàixiàn kèfú .",
        targetTranslation = "Jika pesanan mengalami kendala, Anda dapat menghubungi layanan pelanggan daring kapan saja.",
        correctAnswer = "Rúguǒ dìngdān yùdào wèntí , kěyǐ suíshí liánxì zàixiàn kèfú .\n如果 订单 遇到 问题 ， 可以 随时 联系 在线 客服 。",
        options = listOf(
            "Rúguǒ dìngdān yùdào wèntí , kěyǐ suíshí liánxì zàixiàn kèfú .\n如果 订单 遇到 问题 ， 可以 随时 联系 在线 客服 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "如果订单遇到问题，可以随时联系在线客服。"
    ),

    Exercise(
        id = "u160_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Petugas layanan pelanggan menjawab setiap pertanyaan pembeli dengan sangat sabar.",
        targetHanzi = "客服 人员 非常 耐心 地 解答 顾客 疑问 。",
        targetPinyin = "Kèfú rényuán fēicháng nàixīn de jiědá gùkè yíwèn .",
        wordChips = listOf("客服:Kèfú", "人员:rényuán", "非常:fēicháng", "耐心:nàixīn", "地:de", "解答:jiědá", "顾客:gùkè", "疑问:yíwèn", "。:."),
        correctAnswer = "客服,人员,非常,耐心,地,解答,顾客,疑问,。",
        illustrationRes = 0,
        audioToSpeak = "客服人员非常耐心地解答顾客疑问。"
    ),

    Exercise(
        id = "u160_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan ini mengimpor bahan baku organik berkualitas dari luar negeri.",
        targetHanzi = "这 家 公司 从 国外 进口 有机 原料 。",
        targetPinyin = "Zhè jiā gōngsī cóng guówài jìnkǒu yǒujī yuánliào .",
        wordChips = listOf("这:Zhè", "家:jiā", "公司:gōngsī", "从:cóng", "国外:guówài", "进口:jìnkǒu", "有机:yǒujī", "原料:yuánliào", "。:."),
        correctAnswer = "这,家,公司,从,国外,进口,有机,原料,。",
        audioToSpeak = "这家公司从国外进口有机原料。"
    ),

    Exercise(
        id = "u160_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Layanan pelanggan 24 jam membuat pelanggan merasa lebih tenang berbelanja.",
        targetHanzi = "全天候 客服 让 消费者 购物 更 安心 。",
        targetPinyin = "Quántiānhòu kèfú ràng xiāofèizhě gòuwù gèng ānxīn .",
        wordChips = listOf("全天候:Quántiānhòu", "客服:kèfú", "让:ràng", "消费者:xiāofèizhě", "购物:gòuwù", "更:gèng", "安心:ānxīn", "。:."),
        correctAnswer = "全天候,客服,让,消费者,购物,更,安心,。",
        audioToSpeak = "全天候客服让消费者购物更安心。"
    )
)

val bab160Stage2Part2Exercises = listOf(
    Exercise(
        id = "u160_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客户",
        targetPinyin = "kèhù",
        targetTranslation = "klien / pelanggan",
        correctAnswer = "klien / pelanggan",
        audioToSpeak = "客户",
        pictureOptions = listOf(
            PictureOption("u160_s2_p2_opt1_1", "klien / pelanggan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u160_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u160_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u160_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u160_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名牌",
        targetPinyin = "míngpái",
        targetTranslation = "merek terkenal",
        correctAnswer = "merek terkenal",
        audioToSpeak = "名牌",
        pictureOptions = listOf(
            PictureOption("u160_s2_p2_opt2_1", "merek terkenal", "", R.drawable.art_eval_trophy, true),
            PictureOption("u160_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u160_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u160_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u160_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s2_p2_m3_1", "客户", "kèhù", "klien / pelanggan"),
            MatchPairItem("u160_s2_p2_m3_2", "名牌", "míngpái", "merek terkenal"),
            MatchPairItem("u160_s2_p2_m3_3", "进口", "jìnkǒu", "mengimpor / impor"),
            MatchPairItem("u160_s2_p2_m3_4", "客服", "kèfú", "layanan pelanggan")
        )
    ),

    Exercise(
        id = "u160_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "klien / pelanggan",
        sentenceWithBlank = "客户 (________)",
        targetHanzi = "客户",
        targetPinyin = "kèhù",
        correctAnswer = "kehu",
        keyboardKeys = listOf("k", "e", "h", "u", "m", "i", "n", "g", "p", "a", "j", "o"),
        audioToSpeak = "客户"
    ),

    Exercise(
        id = "u160_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merek terkenal",
        sentenceWithBlank = "名牌 (________)",
        targetHanzi = "名牌",
        targetPinyin = "míngpái",
        correctAnswer = "mingpai",
        keyboardKeys = listOf("m", "i", "n", "g", "p", "a", "k", "e", "h", "u", "j", "o"),
        audioToSpeak = "名牌"
    ),

    Exercise(
        id = "u160_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "倾听 客户 需求 是 提升 服务 质量 的 第一 步 。",
        targetPinyin = "Qīngtīng kèhù xūqiú shì tíshēng fúwù zhìliàng de dìyī bù .",
        targetTranslation = "Mendengarkan kebutuhan klien adalah langkah pertama meningkatkan kualitas layanan.",
        correctAnswer = "Qīngtīng kèhù xūqiú shì tíshēng fúwù zhìliàng de dìyī bù .\n倾听 客户 需求 是 提升 服务 质量 的 第一 步 。",
        options = listOf(
            "Qīngtīng kèhù xūqiú shì tíshēng fúwù zhìliàng de dìyī bù .\n倾听 客户 需求 是 提升 服务 质量 的 第一 步 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "倾听客户需求是提升服务质量的第一步。"
    ),

    Exercise(
        id = "u160_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "购物 时 应当 注重 实用 性 ， 不必 盲目 追求 名牌 。",
        targetPinyin = "Gòuwù shí yīngdāng zhùzhòng shíyòng xìng , búbì mángmù zhuīqiú míngpái .",
        targetTranslation = "Saat berbelanja hendaknya mengutamakan kegunaan, tidak perlu mengejar merek terkenal secara membabi buta.",
        correctAnswer = "Gòuwù shí yīngdāng zhùzhòng shíyòng xìng , búbì mángmù zhuīqiú míngpái .\n购物 时 应当 注重 实用 性 ， 不必 盲目 追求 名牌 。",
        options = listOf(
            "Gòuwù shí yīngdāng zhùzhòng shíyòng xìng , búbì mángmù zhuīqiú míngpái .\n购物 时 应当 注重 实用 性 ， 不必 盲目 追求 名牌 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "购物时应当注重实用性，不必盲目追求名牌。"
    ),

    Exercise(
        id = "u160_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore ini manajer penjualan akan bertemu dengan klien penting dari luar negeri.",
        targetHanzi = "下午 经理 将 会见 一 位 重要 客户 。",
        targetPinyin = "Xiàwǔ jīnglǐ jiāng huìjiàn yí wèi zhòngyào kèhù .",
        wordChips = listOf("下午:Xiàwǔ", "经理:jīnglǐ", "将:jiāng", "会见:huìjiàn", "一:yí", "位:wèi", "重要:zhòngyào", "客户:kèhù", "。:."),
        correctAnswer = "下午,经理,将,会见,一,位,重要,客户,。",
        illustrationRes = 0,
        audioToSpeak = "下午经理将会见一位重要客户。"
    ),

    Exercise(
        id = "u160_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menjaga hubungan kerja sama jangka panjang yang saling percaya dengan klien.",
        targetHanzi = "我们 与 客户 建立 了 长期 信任 关系 。",
        targetPinyin = "Wǒmen yǔ kèhù jiànlì le chángqī xìnrèn guānxi .",
        wordChips = listOf("我们:Wǒmen", "与:yǔ", "客户:kèhù", "建立:jiànlì", "了:le", "长期:chángqī", "信任:xìnrèn", "关系:guānxi", "。:."),
        correctAnswer = "我们,与,客户,建立,了,长期,信任,关系,。",
        audioToSpeak = "我们与客户建立了长期信任关系。"
    ),

    Exercise(
        id = "u160_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan perbelanjaan ini menghimpun banyak butik merek terkenal dunia.",
        targetHanzi = "这 条 商业街 汇聚 了 许多 国际 名牌 。",
        targetPinyin = "Zhè tiáo shāngyèjiē huìjù le xǔduō guójì míngpái .",
        wordChips = listOf("这:Zhè", "条:tiáo", "商业街:shāngyèjiē", "汇聚:huìjù", "了:le", "许多:xǔduō", "国际:guójì", "名牌:míngpái", "。:."),
        correctAnswer = "这,条,商业街,汇聚,了,许多,国际,名牌,。",
        audioToSpeak = "这条商业街汇聚了许多国际名牌。"
    )
)
