package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 74: Kualitas Produk, Merek & Produksi - STAGE 2
// =========================================================================

val bab74Stage2Part1Exercises = listOf(
    Exercise(
        id = "u74_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各种",
        targetPinyin = "gèzhǒng",
        targetTranslation = "bermacam-macam",
        correctAnswer = "bermacam-macam",
        audioToSpeak = "各种",
        pictureOptions = listOf(
            PictureOption("u74_s2_p1_opt1_1", "bermacam-macam", "", R.drawable.art_shop_mall, true),
            PictureOption("u74_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u74_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u74_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u74_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran ini memamerkan bermacam-macam produk teknologi ramah lingkungan.",
        targetHanzi = "展会上 展出 了 各种 环保 科技 新 产品",
        targetPinyin = "Zhǎnhuìshang zhǎnchū le gèzhǒng huánbǎo kējì xīn chǎnpǐn",
        wordChips = listOf("展会上:Zhǎnhuìshang", "展出:zhǎnchū", "了:le", "各种:gèzhǒng", "环保:huánbǎo", "科技:kējì", "新:xīn", "产品:chǎnpǐn"),
        correctAnswer = "展会上,展出,了,各种,环保,科技,新,产品",
        audioToSpeak = "展会上展出了各种环保科技新产品。"
    ),

    Exercise(
        id = "u74_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s2_p1_m3_1", "各种", "gèzhǒng", "bermacam-macam"),
            MatchPairItem("u74_s2_p1_m3_2", "红包", "hóngbāo", "amplop merah / angpao"),
            MatchPairItem("u74_s2_p1_m3_3", "春节", "Chūnjié", "Tahun Baru Imlek"),
            MatchPairItem("u74_s2_p1_m3_4", "祝福", "zhùfú", "doa restu / ucapan")
        )
    ),

    Exercise(
        id = "u74_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermacam-macam",
        sentenceWithBlank = "各种 (________)",
        targetHanzi = "各种",
        targetPinyin = "gèzhǒng",
        correctAnswer = "gezhong",
        keyboardKeys = listOf("g", "e", "z", "h", "o", "n", "a", "i", "u", "b", "d", "j"),
        audioToSpeak = "各种"
    ),

    Exercise(
        id = "u74_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat Tahun Baru Imlek para sesepuh memberi amplop merah kepada anak-anak.",
        targetHanzi = "春节 时 长辈 给 孩子们 发 红包 送 祝福",
        targetPinyin = "Chūnjié shí zhǎngbèi gěi háizimen fā hóngbāo sòng zhùfú",
        wordChips = listOf("春节:Chūnjié", "时:shí", "长辈:zhǎngbèi", "给:gěi", "孩子们:háizimen", "发:fā", "红包:hóngbāo", "送:sòng", "祝福:zhùfú"),
        correctAnswer = "春节,时,长辈,给,孩子们,发,红包,送,祝福",
        illustrationRes = 0,
        audioToSpeak = "春节时长辈给孩子们发红包送祝福。"
    ),

    Exercise(
        id = "u74_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新年 开工 时 公司 给 每位 员工 发 了 红包 。",
        targetPinyin = "Xīnnián kāigōng shí gōngsī gěi měiwèi yuángōng fā le hóngbāo .",
        targetTranslation = "Perusahaan membagikan amplop merah awal tahun bagi seluruh karyawan.",
        correctAnswer = "Xīnnián kāigōng shí gōngsī gěi měiwèi yuángōng fā le hóngbāo .\n新年 开工 时 公司 给 每位 员工 发 了 红包 。",
        options = listOf(
            "Xīnnián kāigōng shí gōngsī gěi měiwèi yuángōng fā le hóngbāo .\n新年 开工 时 公司 给 每位 员工 发 了 红包 。",
            "Zhōumò fàngjià shí dàjiā qù jiāowài gōngyuán yìqǐ sànbù .\n周末 放假 时 大家 去 郊外 公园 一起 散步 。",
            "Xiàyǔ tiānqì shí lùshang xíngrén dōu dǎqǐ le yǔsǎn .\n下雨 天气 时 路上 行人 都 打起 了 雨伞 。"
        ),
        audioToSpeak = "新年开工时公司给每位员工发了红包。"
    ),

    Exercise(
        id = "u74_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红包",
        targetPinyin = "hóngbāo",
        targetTranslation = "amplop merah",
        correctAnswer = "amplop merah",
        audioToSpeak = "红包",
        pictureOptions = listOf(
            PictureOption("u74_s2_p1_opt7_1", "amplop merah", "", R.drawable.art_yuan_currency, true),
            PictureOption("u74_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u74_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u74_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u74_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "amplop merah / angpao",
        sentenceWithBlank = "红包 (________)",
        targetHanzi = "红包",
        targetPinyin = "hóngbāo",
        correctAnswer = "hongbao",
        keyboardKeys = listOf("h", "o", "n", "g", "b", "a", "e", "i", "u", "d", "j", "l"),
        audioToSpeak = "红包"
    ),

    Exercise(
        id = "u74_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami siap menghadapi bermacam-macam tantangan di pasar internasional.",
        targetHanzi = "我们 有 信心 应对 市场 上 的 各种 挑战",
        targetPinyin = "Wǒmen yǒu xìnxīn yìngduì shìchǎng shang de gèzhǒng tiǎozhàn",
        wordChips = listOf("我们:Wǒmen", "有:yǒu", "信心:xìnxīn", "应对:yìngduì", "市场:shìchǎng", "上:shang", "的:de", "各种:gèzhǒng", "挑战:tiǎozhàn"),
        correctAnswer = "我们,有,信心,应对,市场,上,的,各种,挑战",
        audioToSpeak = "我们有信心应对市场上的各种挑战。"
    ),

    Exercise(
        id = "u74_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s2_p1_m10_1", "各种", "gèzhǒng", "bermacam-macam"),
            MatchPairItem("u74_s2_p1_m10_2", "红包", "hóngbāo", "amplop merah"),
            MatchPairItem("u74_s2_p1_m10_3", "挑战", "tiǎozhàn", "tantangan"),
            MatchPairItem("u74_s2_p1_m10_4", "展出", "zhǎnchū", "memamerkan")
        )
    )
)

val bab74Stage2Part2Exercises = listOf(
    Exercise(
        id = "u74_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厚",
        targetPinyin = "hòu",
        targetTranslation = "tebal",
        correctAnswer = "tebal",
        audioToSpeak = "厚",
        pictureOptions = listOf(
            PictureOption("u74_s2_p2_opt1_1", "tebal", "", R.drawable.art_cloth_coat, true),
            PictureOption("u74_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u74_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u74_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u74_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kain mantel musim dingin ini sangat tebal dan hangat dipakai.",
        targetHanzi = "这件 冬天 大衣 的 面料 非常 厚 又 保暖",
        targetPinyin = "Zhèjiàn dōngtiān dàyī de miànliào fēicháng hòu yòu bǎonuǎn",
        wordChips = listOf("这件:Zhèjiàn", "冬天:dōngtiān", "大衣:dàyī", "的:de", "面料:miànliào", "非常:fēicháng", "厚:hòu", "又:yòu", "保暖:bǎonuǎn"),
        correctAnswer = "这件,冬天,大衣,的,面料,非常,厚,又,保暖",
        audioToSpeak = "这件冬天大衣的面料非常厚又保暖。"
    ),

    Exercise(
        id = "u74_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s2_p2_m3_1", "厚", "hòu", "tebal"),
            MatchPairItem("u74_s2_p2_m3_2", "假", "jiǎ", "palsu / tiruan"),
            MatchPairItem("u74_s2_p2_m3_3", "保暖", "bǎonuǎn", "hangat / menjaga panas"),
            MatchPairItem("u74_s2_p2_m3_4", "真假", "zhēnjiǎ", "asli atau palsu")
        )
    ),

    Exercise(
        id = "u74_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tebal",
        sentenceWithBlank = "厚 (________)",
        targetHanzi = "厚",
        targetPinyin = "hòu",
        correctAnswer = "hou",
        keyboardKeys = listOf("h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "厚"
    ),

    Exercise(
        id = "u74_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat membeli barang bermerek harap berhati-hati agar tidak terbeli produk palsu.",
        targetHanzi = "买 名牌 商品 时 要 仔细 辨别 防止 买到 假 货",
        targetPinyin = "Mǎi míngpái shāngpǐn shí yào zǐxì biànbié fángzhǐ mǎidào jiǎ huò",
        wordChips = listOf("买:Mǎi", "名牌:míngpái", "商品:shāngpǐn", "时:shí", "要:yào", "仔细:zǐxì", "辨别:biànbié", "防止:fángzhǐ", "买到:mǎidào", "假:jiǎ", "货:huò"),
        correctAnswer = "买,名牌,商品,时,要,仔细,辨别,防止,买到,假,货",
        illustrationRes = 0,
        audioToSpeak = "买名牌商品时要仔细辨别，防止买到假货。"
    ),

    Exercise(
        id = "u74_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 中文 大 词典 非常 厚 ， 收录 词语 很 全 。",
        targetPinyin = "Zhèběn Zhōngwén dà cídiǎn fēicháng hòu , shōulù cíyǔ hěn quán .",
        targetTranslation = "Kamus besar berbahasa Mandarin ini sangat tebal dan kosakatanya lengkap.",
        correctAnswer = "Zhèběn Zhōngwén dà cídiǎn fēicháng hòu , shōulù cíyǔ hěn quán .\n这本 中文 大 词典 非常 厚 ， 收录 词语 很 全 。",
        options = listOf(
            "Zhèběn Zhōngwén dà cídiǎn fēicháng hòu , shōulù cíyǔ hěn quán .\n这本 中文 大 词典 非常 厚 ， 收录 词语 很 全 。",
            "Zhèbēi xīnxiān bīng guǒzhī fēicháng tián , wèidào qīngshuǎng hǎohē .\n这杯 新鲜 冰 果汁 非常 甜 ， 味道 清爽 好喝 。",
            "Zhètiáo shìqū xīn jiēdào fēicháng kuān , chēliàng tōngxíng shùnchàng .\n这条 市区 新 街道 非常 宽 ， 车辆 通行 顺畅 。"
        ),
        audioToSpeak = "这本中文大词典非常厚，收录词语很全。"
    ),

    Exercise(
        id = "u74_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假",
        targetPinyin = "jiǎ",
        targetTranslation = "palsu / tiruan",
        correctAnswer = "palsu / tiruan",
        audioToSpeak = "假",
        pictureOptions = listOf(
            PictureOption("u74_s2_p2_opt7_1", "palsu / tiruan", "", R.drawable.art_log_question, true),
            PictureOption("u74_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u74_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u74_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u74_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "palsu / tiruan",
        sentenceWithBlank = "假 (________)",
        targetHanzi = "假",
        targetPinyin = "jiǎ",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "假"
    ),

    Exercise(
        id = "u74_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami dengan tegas menolak segala bentuk berita palsu dan tiruan.",
        targetHanzi = "我们 坚决 反对 任何 形式 的 假 广告",
        targetPinyin = "Wǒmen jiānjué fǎnduì rènhé xíngshì de jiǎ guǎnggào",
        wordChips = listOf("我们:Wǒmen", "坚决:jiānjué", "反对:fǎnduì", "任何:rènhé", "形式:xíngshì", "的:de", "假:jiǎ", "广告:guǎnggào"),
        correctAnswer = "我们,坚决,反对,任何,形式,的,假,广告",
        audioToSpeak = "我们坚决反对任何形式的假广告。"
    ),

    Exercise(
        id = "u74_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s2_p2_m10_1", "各种", "gèzhǒng", "bermacam-macam"),
            MatchPairItem("u74_s2_p2_m10_2", "红包", "hóngbāo", "amplop merah"),
            MatchPairItem("u74_s2_p2_m10_3", "厚", "hòu", "tebal"),
            MatchPairItem("u74_s2_p2_m10_4", "假", "jiǎ", "palsu / tiruan")
        )
    )
)
