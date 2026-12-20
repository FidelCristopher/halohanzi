package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 71: Belanja, Harga & Transaksi Konsumen - STAGE 2
// =========================================================================

val bab71Stage2Part1Exercises = listOf(
    Exercise(
        id = "u71_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "付",
        targetPinyin = "fù",
        targetTranslation = "membayar",
        correctAnswer = "membayar",
        audioToSpeak = "付",
        pictureOptions = listOf(
            PictureOption("u71_s2_p1_opt1_1", "membayar", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u71_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u71_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u71_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah membayar tagihan makan malam melalui ponsel.",
        targetHanzi = "我 已经 用 手机 付 过 晚饭 的 钱 了",
        targetPinyin = "Wǒ yǐjīng yòng shǒujī fù guo wǎnfàn de qián le",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "用:yòng", "手机:shǒujī", "付:fù", "过:guo", "晚饭:wǎnfàn", "的:de", "钱:qián", "了:le"),
        correctAnswer = "我,已经,用,手机,付,过,晚饭,的,钱,了",
        audioToSpeak = "我已经用手机付过晚饭的钱了。"
    ),

    Exercise(
        id = "u71_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s2_p1_m3_1", "付", "fù", "membayar"),
            MatchPairItem("u71_s2_p1_m3_2", "赶快", "gǎnkuài", "cepat-cepat / segera"),
            MatchPairItem("u71_s2_p1_m3_3", "手机", "shǒujī", "ponsel"),
            MatchPairItem("u71_s2_p1_m3_4", "排队", "páiduì", "mengantre")
        )
    ),

    Exercise(
        id = "u71_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membayar",
        sentenceWithBlank = "付 (________)",
        targetHanzi = "付",
        targetPinyin = "fù",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "付"
    ),

    Exercise(
        id = "u71_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko segera tutup, mari kita cepat-cepat pergi ke kasir membayar.",
        targetHanzi = "商场 快 关门 了 我们 赶快 去 付 钱 吧",
        targetPinyin = "Shāngchǎng kuài guānmén le wǒmen gǎnkuài qù fù qián ba",
        wordChips = listOf("商场:Shāngchǎng", "快:kuài", "关门:guānmén", "了:le", "我们:wǒmen", "赶快:gǎnkuài", "去:qù", "付:fù", "钱:qián", "吧:ba"),
        correctAnswer = "商场,快,关门,了,我们,赶快,去,付,钱,吧",
        illustrationRes = 0,
        audioToSpeak = "商场快关门了，我们赶快去付钱吧。"
    ),

    Exercise(
        id = "u71_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "限时 优惠 只有 今天 ， 喜欢 就 赶快 下单 吧 ！",
        targetPinyin = "Xiànshí yōuhuì zhǐyǒu jīntiān , xǐhuan jiù gǎnkuài xiàdān ba !",
        targetTranslation = "Diskon terbatas hanya hari ini, ayo cepat-cepat memesan!",
        correctAnswer = "Xiànshí yōuhuì zhǐyǒu jīntiān , xǐhuan jiù gǎnkuài xiàdān ba !\n限时 优惠 只有 今天 ， 喜欢 就 赶快 下单 吧 ！",
        options = listOf(
            "Xiànshí yōuhuì zhǐyǒu jīntiān , xǐhuan jiù gǎnkuài xiàdān ba !\n限时 优惠 只有 今天 ， 喜欢 就 赶快 下单 吧 ！",
            "Zhōumò tiānqì fēicháng qínglǎng , dàjiā qù jiāowài lùyíng ba !\n周末 天气 非常 晴朗 ， 大家 去 郊外 露营 吧 ！",
            "Jīntiān shítáng càipǐn fēngshèng , wǒmen xiān chángchang jiǎozi ba !\n今天 食堂 菜品 丰盛 ， 我们 先 尝尝 饺子 吧 ！"
        ),
        audioToSpeak = "限时优惠只有今天，喜欢就赶快下单吧！"
    ),

    Exercise(
        id = "u71_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶快",
        targetPinyin = "gǎnkuài",
        targetTranslation = "cepat-cepat / segera",
        correctAnswer = "cepat-cepat / segera",
        audioToSpeak = "赶快",
        pictureOptions = listOf(
            PictureOption("u71_s2_p1_opt7_1", "cepat-cepat / segera", "", R.drawable.art_sport_running, true),
            PictureOption("u71_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u71_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u71_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u71_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cepat-cepat / segera",
        sentenceWithBlank = "赶快 (________)",
        targetHanzi = "赶快",
        targetPinyin = "gǎnkuài",
        correctAnswer = "gankuai",
        keyboardKeys = listOf("g", "a", "n", "k", "u", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "赶快"
    ),

    Exercise(
        id = "u71_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah di sini bisa membayar dengan kartu kredit atau uang tunai?",
        targetHanzi = "请问 这里 可以 刷卡 还是 只能 付 现金",
        targetPinyin = "Qǐngwèn zhèlǐ kěyǐ shuākǎ háishì zhǐnéng fù xiànjīn",
        wordChips = listOf("请问:Qǐngwèn", "这里:zhèlǐ", "可以:kěyǐ", "刷卡:shuākǎ", "还是:háishì", "只能:zhǐnéng", "付:fù", "现金:xiànjīn"),
        correctAnswer = "请问,这里,可以,刷卡,还是,只能,付,现金",
        audioToSpeak = "请问这里可以刷卡，还是只能付现金？"
    ),

    Exercise(
        id = "u71_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s2_p1_m10_1", "付", "fù", "membayar"),
            MatchPairItem("u71_s2_p1_m10_2", "赶快", "gǎnkuài", "segera / cepat-cepat"),
            MatchPairItem("u71_s2_p1_m10_3", "关门", "guānmén", "tutup toko"),
            MatchPairItem("u71_s2_p1_m10_4", "下单", "xiàdān", "membuat pesanan")
        )
    )
)

val bab71Stage2Part2Exercises = listOf(
    Exercise(
        id = "u71_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高价",
        targetPinyin = "gāojià",
        targetTranslation = "harga tinggi",
        correctAnswer = "harga tinggi",
        audioToSpeak = "高价",
        pictureOptions = listOf(
            PictureOption("u71_s2_p2_opt1_1", "harga tinggi", "", R.drawable.art_pos_up, true),
            PictureOption("u71_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u71_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u71_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u71_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kolektor itu membeli lukisan kuno langka dengan harga tinggi.",
        targetHanzi = "收藏家 以 高价 买下 了 那幅 珍贵 古画",
        targetPinyin = "Shōucángjiā yǐ gāojià mǎixià le nàfú zhēnguì gǔhuà",
        wordChips = listOf("收藏家:Shōucángjiā", "以:yǐ", "高价:gāojià", "买下:mǎixià", "了:le", "那幅:nàfú", "珍贵:zhēnguì", "古画:gǔhuà"),
        correctAnswer = "收藏家,以,高价,买下,了,那幅,珍贵,古画",
        audioToSpeak = "收藏家以高价买下了那幅珍贵古画。"
    ),

    Exercise(
        id = "u71_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s2_p2_m3_1", "高价", "gāojià", "harga tinggi"),
            MatchPairItem("u71_s2_p2_m3_2", "购买", "gòumǎi", "membeli"),
            MatchPairItem("u71_s2_p2_m3_3", "珍贵", "zhēnguì", "berharga / langka"),
            MatchPairItem("u71_s2_p2_m3_4", "网上", "wǎngshang", "daring / online")
        )
    ),

    Exercise(
        id = "u71_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga tinggi",
        sentenceWithBlank = "高价 (________)",
        targetHanzi = "高价",
        targetPinyin = "gāojià",
        correctAnswer = "gaojia",
        keyboardKeys = listOf("g", "a", "o", "j", "i", "e", "u", "b", "d", "h", "l", "m"),
        audioToSpeak = "高价"
    ),

    Exercise(
        id = "u71_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang semakin banyak orang terbiasa membeli kebutuhan harian secara daring.",
        targetHanzi = "现在 越来越 多 的 人 习惯 在 网上 购买 物品",
        targetPinyin = "Xiànzài yuèláiyuè duō de rén xíguàn zài wǎngshang gòumǎi wùpǐn",
        wordChips = listOf("现在:Xiànzài", "越来越:yuèláiyuè", "多:duō", "的:de", "人:rén", "习惯:xíguàn", "在:zài", "网上:wǎngshang", "购买:gòumǎi", "物品:wùpǐn"),
        correctAnswer = "现在,越来越,多,的,人,习惯,在,网上,购买,物品",
        illustrationRes = 0,
        audioToSpeak = "现在越来越多的人习惯在网上购买物品。"
    ),

    Exercise(
        id = "u71_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "购买 电子 产品 前 最好 先 比较 价格 和 性能 。",
        targetPinyin = "Gòumǎi diànzǐ chǎnpǐn qián zuìhǎo xiān bǐjiào jiàgé hé xìngnéng .",
        targetTranslation = "Sebelum membeli perangkat elektronik sebaiknya bandingkan fitur dan harga.",
        correctAnswer = "Gòumǎi diànzǐ chǎnpǐn qián zuìhǎo xiān bǐjiào jiàgé hé xìngnéng .\n购买 电子 产品 前 最好 先 比较 价格 和 性能 。",
        options = listOf(
            "Gòumǎi diànzǐ chǎnpǐn qián zuìhǎo xiān bǐjiào jiàgé hé xìngnéng .\n购买 电子 产品 前 最好 先 比较 价格 和 性能 。",
            "Cānjiā tǐyù bǐsài qián zuìhǎo xiān zuòhǎo rèshēn hé zhǔnbèi .\n参加 体育 比赛 前 最好 先 做好 热身 和 准备 。",
            "Qiánwǎng jīchǎng dēngjī qián zuìhǎo xiān jiǎnchá hùzhào hé jīpiào .\n前往 机场 登机 前 最好 先 检查 护照 和 机票 。"
        ),
        audioToSpeak = "购买电子产品前最好先比较价格和性能。"
    ),

    Exercise(
        id = "u71_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "购买",
        targetPinyin = "gòumǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "购买",
        pictureOptions = listOf(
            PictureOption("u71_s2_p2_opt7_1", "membeli", "", R.drawable.art_cloth_bag, true),
            PictureOption("u71_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u71_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u71_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u71_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membeli",
        sentenceWithBlank = "购买 (________)",
        targetHanzi = "购买",
        targetPinyin = "gòumǎi",
        correctAnswer = "goumai",
        keyboardKeys = listOf("g", "o", "u", "m", "a", "i", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "购买"
    ),

    Exercise(
        id = "u71_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak perlu membeli barang tiruan itu dengan harga tinggi.",
        targetHanzi = "完全 没有 必要 花 高价 购买 这种 普通 商品",
        targetPinyin = "Wánquán méiyǒu bìyào huā gāojià gòumǎi zhèzhǒng pǔtōng shāngpǐn",
        wordChips = listOf("完全:Wánquán", "没有:méiyǒu", "必要:bìyào", "花:huā", "高价:gāojià", "购买:gòumǎi", "这种:zhèzhǒng", "普通:pǔtōng", "商品:shāngpǐn"),
        correctAnswer = "完全,没有,必要,花,高价,购买,这种,普通,商品",
        audioToSpeak = "完全没有必要花高价购买这种普通商品。"
    ),

    Exercise(
        id = "u71_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s2_p2_m10_1", "付", "fù", "membayar"),
            MatchPairItem("u71_s2_p2_m10_2", "赶快", "gǎnkuài", "segera"),
            MatchPairItem("u71_s2_p2_m10_3", "高价", "gāojià", "harga tinggi"),
            MatchPairItem("u71_s2_p2_m10_4", "购买", "gòumǎi", "membeli")
        )
    )
)
