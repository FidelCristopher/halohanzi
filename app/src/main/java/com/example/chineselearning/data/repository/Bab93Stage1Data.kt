package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage1Part1Exercises = listOf(
    Exercise(
        id = "u93_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不便",
        targetPinyin = "búbiàn",
        targetTranslation = "tidak praktis / merepotkan",
        correctAnswer = "tidak praktis / merepotkan",
        audioToSpeak = "不便",
        pictureOptions = listOf(
            PictureOption("u93_s1_p1_opt1_1", "tidak praktis / merepotkan", "", R.drawable.art_log_question, true),
            PictureOption("u93_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u93_s1_p1_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u93_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u93_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan batu di kota kuno sempit sehingga agak tidak praktis untuk dilalui mobil.",
        targetHanzi = "古镇 的 石板路 较 窄 ， 开车 进出 有些 不便 。",
        targetPinyin = "Gǔzhèn de shíbǎnlù jiào zhǎi , kāichē jìnchū yǒuxiē búbiàn .",
        wordChips = listOf("古镇:Gǔzhèn", "的:de", "石板路:shíbǎnlù", "较:jiào", "窄:zhǎi", "，:,", "开车:kāichē", "进出:jìnchū", "有些:yǒuxiē", "不便:búbiàn", "。:."),
        correctAnswer = "古镇,的,石板路,较,窄,，,开车,进出,有些,不便,。",
        audioToSpeak = "古镇的石板路较窄，开车进出有些不便。"
    ),

    Exercise(
        id = "u93_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s1_p1_m3_1", "不便", "búbiàn", "tidak praktis"),
            MatchPairItem("u93_s1_p1_m3_2", "不如", "bùrú", "lebih baik / tak sebaik"),
            MatchPairItem("u93_s1_p1_m3_3", "古镇", "gǔzhèn", "kota kuno"),
            MatchPairItem("u93_s1_p1_m3_4", "风俗", "fēngsú", "adat istiadat")
        )
    ),

    Exercise(
        id = "u93_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak praktis / merepotkan",
        sentenceWithBlank = "不便 (________)",
        targetHanzi = "不便",
        targetPinyin = "búbiàn",
        correctAnswer = "bubian",
        keyboardKeys = listOf("b", "u", "i", "a", "n", "e", "o", "g", "d", "h", "s", "t"),
        audioToSpeak = "不便"
    ),

    Exercise(
        id = "u93_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daripada hanya membaca buku tentang adat, lebih baik langsung datang mengalami sendiri.",
        targetHanzi = "与其 只 看 书 ， 不如 亲自 去 体验 传统 风俗 。",
        targetPinyin = "Yǔqí zhǐ kàn shū , bùrú qīnzì qù tǐyàn chuántǒng fēngsú .",
        wordChips = listOf("与其:Yǔqí", "只:zhǐ", "看:kàn", "书:shū", "，:,", "不如:bùrú", "亲自:qīnzì", "去:qù", "体验:tǐyàn", "传统:chuántǒng", "风俗:fēngsú", "。:."),
        correctAnswer = "与其,只,看,书,，,不如,亲自,去,体验,传统,风俗,。",
        illustrationRes = 0,
        audioToSpeak = "与其只看书，不如亲自去体验传统风俗。"
    ),

    Exercise(
        id = "u93_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "传统 礼服 虽然 庄重 ， 但 平时 穿着 略显 不便 。",
        targetPinyin = "Chuántǒng lǐfú suīrán zhuāngzhòng , dàn píngshí chuānzhuó lüèxiǎn búbiàn .",
        targetTranslation = "Busana adat meskipun khidmat, namun agak kurang praktis jika dipakai sehari-hari.",
        correctAnswer = "Chuántǒng lǐfú suīrán zhuāngzhòng , dàn píngshí chuānzhuó lüèxiǎn búbiàn .\n传统 礼服 虽然 庄重 ， 但 平时 穿着 略显 不便 。",
        options = listOf(
            "Chuántǒng lǐfú suīrán zhuāngzhòng , dàn píngshí chuānzhuó lüèxiǎn búbiàn .\n传统 礼服 虽然 庄重 ， 但 平时 穿着 略显 不便 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "传统礼服虽然庄重，但平时穿着略显不便。"
    ),

    Exercise(
        id = "u93_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不如",
        targetPinyin = "bùrú",
        targetTranslation = "tidak sebaik / lebih baik",
        correctAnswer = "tidak sebaik / lebih baik",
        audioToSpeak = "不如",
        pictureOptions = listOf(
            PictureOption("u93_s1_p1_opt7_1", "tidak sebaik / lebih baik", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u93_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u93_s1_p1_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u93_s1_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u93_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak sebaik / lebih baik",
        sentenceWithBlank = "不如 (________)",
        targetHanzi = "不如",
        targetPinyin = "bùrú",
        correctAnswer = "buru",
        keyboardKeys = listOf("b", "u", "r", "a", "e", "i", "o", "n", "g", "d", "h", "s"),
        audioToSpeak = "不如"
    ),

    Exercise(
        id = "u93_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Foto saja tidak sebagus berkunjung langsung ke situs warisan budaya dunia itu.",
        targetHanzi = "照片 远 不如 亲眼 参观 世界 文化 遗产 震撼 。",
        targetPinyin = "Zhàopiàn yuǎn bùrú qīnyǎn cānguān shìjiè wénhuà yíchǎn zhènhàn .",
        wordChips = listOf("照片:Zhàopiàn", "远:yuǎn", "不如:bùrú", "亲眼:qīnyǎn", "参观:cānguān", "世界:shìjiè", "文化:wénhuà", "遗产:yíchǎn", "震撼:zhènhàn", "。:."),
        correctAnswer = "照片,远,不如,亲眼,参观,世界,文化,遗产,震撼,。",
        audioToSpeak = "照片远不如亲眼参观世界文化遗产震撼。"
    ),

    Exercise(
        id = "u93_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s1_p1_m10_1", "不便", "búbiàn", "kurang nyaman"),
            MatchPairItem("u93_s1_p1_m10_2", "不如", "bùrú", "tidak sebagus"),
            MatchPairItem("u93_s1_p1_m10_3", "遗产", "yíchǎn", "warisan budaya"),
            MatchPairItem("u93_s1_p1_m10_4", "礼服", "lǐfú", "busana adat / resmi")
        )
    )
)

val bab93Stage1Part2Exercises = listOf(
    Exercise(
        id = "u93_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大夫",
        targetPinyin = "dàifu",
        targetTranslation = "dokter / tabib",
        correctAnswer = "dokter / tabib",
        audioToSpeak = "大夫",
        pictureOptions = listOf(
            PictureOption("u93_s1_p2_opt1_1", "dokter / tabib", "", R.drawable.art_person_dokter, true),
            PictureOption("u93_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u93_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u93_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u93_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tabib pengobatan tradisional Tiongkok itu mewarisi ilmu pengobatan turun-temurun.",
        targetHanzi = "那位 老 中医 大夫 掌握 着 世代 相传 的 医术 。",
        targetPinyin = "Nàwèi lǎo zhōngyī dàifu zhǎngwò zhe shìdài xiāngchuán de yīshù .",
        wordChips = listOf("那位:Nàwèi", "老:lǎo", "中医:zhōngyī", "大夫:dàifu", "掌握:zhǎngwò", "着:zhe", "世代:shìdài", "相传:xiāngchuán", "的:de", "医术:yīshù", "。:."),
        correctAnswer = "那位,老,中医,大夫,掌握,着,世代,相传,的,医术,。",
        audioToSpeak = "那位老中医大夫掌握着世代相传的医术。"
    ),

    Exercise(
        id = "u93_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s1_p2_m3_1", "大夫", "dàifu", "dokter / tabib"),
            MatchPairItem("u93_s1_p2_m3_2", "逛", "guàng", "berjalan-jalan / keliling"),
            MatchPairItem("u93_s1_p2_m3_3", "中医", "zhōngyī", "pengobatan tradisional"),
            MatchPairItem("u93_s1_p2_m3_4", "庙会", "miàohuì", "pasar malam klenteng")
        )
    ),

    Exercise(
        id = "u93_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dokter / tabib",
        sentenceWithBlank = "大夫 (________)",
        targetHanzi = "大夫",
        targetPinyin = "dàifu",
        correctAnswer = "daifu",
        keyboardKeys = listOf("d", "a", "i", "f", "u", "e", "o", "n", "g", "b", "h", "s"),
        audioToSpeak = "大夫"
    ),

    Exercise(
        id = "u93_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat Tahun Baru Imlek, seluruh keluarga suka berkeliling pasar festival tradisional.",
        targetHanzi = "春节 期间 ， 全家 人 都 喜欢 去 逛 庙会 。",
        targetPinyin = "Chūnjié qījiān , quánjiā rén dōu xǐhuan qù guàng miàohuì .",
        wordChips = listOf("春节:Chūnjié", "期间:qījiān", "，:,", "全家:quánjiā", "人:rén", "都:dōu", "喜欢:xǐhuan", "去:qù", "逛:guàng", "庙会:miàohuì", "。:."),
        correctAnswer = "春节,期间,，,全家,人,都,喜欢,去,逛,庙会,。",
        illustrationRes = 0,
        audioToSpeak = "春节期间，全家人都喜欢去逛庙会。"
    ),

    Exercise(
        id = "u93_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大夫 建议 我们 顺应 节气 变化 调整 饮食 习惯 。",
        targetPinyin = "Dàifu jiànyì wǒmen shùnyìng jiéqì biànhuà tiáozhěng yǐnshí xíguàn .",
        targetTranslation = "Dokter menyarankan kita menyesuaikan pola makan mengikuti pergantian musim tradisional.",
        correctAnswer = "Dàifu jiànyì wǒmen shùnyìng jiéqì biànhuà tiáozhěng yǐnshí xíguàn .\n大夫 建议 我们 顺应 节气 变化 调整 饮食 习惯 。",
        options = listOf(
            "Dàifu jiànyì wǒmen shùnyìng jiéqì biànhuà tiáozhěng yǐnshí xíguàn .\n大夫 建议 我们 顺应 节气 变化 调整 饮食 习惯 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "大夫建议我们顺应节气变化调整饮食习惯。"
    ),

    Exercise(
        id = "u93_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逛",
        targetPinyin = "guàng",
        targetTranslation = "berjalan-jalan / keliling",
        correctAnswer = "berjalan-jalan / keliling",
        audioToSpeak = "逛",
        pictureOptions = listOf(
            PictureOption("u93_s1_p2_opt7_1", "berjalan-jalan / keliling", "", R.drawable.art_shop_mall, true),
            PictureOption("u93_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u93_s1_p2_opt7_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u93_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u93_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjalan-jalan / keliling",
        sentenceWithBlank = "逛 (________)",
        targetHanzi = "逛",
        targetPinyin = "guàng",
        correctAnswer = "guang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "b", "d", "h", "s", "t"),
        audioToSpeak = "逛"
    ),

    Exercise(
        id = "u93_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami pergi berkeliling jalan tua untuk mencicipi jajanan khas daerah.",
        targetHanzi = "周末 我们 去 逛 老街 ， 品尝 地方 特色 小吃 。",
        targetPinyin = "Zhōumò wǒmen qù guàng lǎojiē , pǐncháng dìfāng tèsè xiǎochī .",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "去:qù", "逛:guàng", "老街:lǎojiē", "，:,", "品尝:pǐncháng", "地方:dìfāng", "特色:tèsè", "小吃:xiǎochī", "。:."),
        correctAnswer = "周末,我们,去,逛,老街,，,品尝,地方,特色,小吃,。",
        audioToSpeak = "周末我们去逛老街，品尝地方特色小吃。"
    ),

    Exercise(
        id = "u93_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s1_p2_m10_1", "大夫", "dàifu", "tabib / dokter"),
            MatchPairItem("u93_s1_p2_m10_2", "逛", "guàng", "jalan-jalan santai"),
            MatchPairItem("u93_s1_p2_m10_3", "老街", "lǎojiē", "jalan kota tua"),
            MatchPairItem("u93_s1_p2_m10_4", "节气", "jiéqì", "musim tradisional")
        )
    )
)
