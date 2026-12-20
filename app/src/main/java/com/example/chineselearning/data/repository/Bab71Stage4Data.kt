package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 71: Belanja, Harga & Transaksi Konsumen - STAGE 4
// =========================================================================

val bab71Stage4Part1Exercises = listOf(
    Exercise(
        id = "u71_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快递",
        targetPinyin = "kuàidì",
        targetTranslation = "pengiriman ekspres",
        correctAnswer = "pengiriman ekspres",
        audioToSpeak = "快递",
        pictureOptions = listOf(
            PictureOption("u71_s4_p1_opt1_1", "pengiriman ekspres", "", R.drawable.art_trans_car, true),
            PictureOption("u71_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u71_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u71_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u71_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paket buku yang kupesan kemarin sudah tiba lewat kurir pagi ini.",
        targetHanzi = "昨天 买 的 书 今天 早上 就 收到 快递 了",
        targetPinyin = "Zuótiān mǎi de shū jīntiān zǎoshang jiù shōudào kuàidì le",
        wordChips = listOf("昨天:Zuótiān", "买:mǎi", "的:de", "书:shū", "今天:jīntiān", "早上:zǎoshang", "就:jiù", "收到:shōudào", "快递:kuàidì", "了:le"),
        correctAnswer = "昨天,买,的,书,今天,早上,就,收到,快递,了",
        audioToSpeak = "昨天买的书今天早上就收到快递了。"
    ),

    Exercise(
        id = "u71_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s4_p1_m3_1", "快递", "kuàidì", "pengiriman ekspres"),
            MatchPairItem("u71_s4_p1_m3_2", "零钱", "língqián", "uang receh / kembalian"),
            MatchPairItem("u71_s4_p1_m3_3", "包裹", "bāoguǒ", "paket kiriman"),
            MatchPairItem("u71_s4_p1_m3_4", "方便", "fāngbiàn", "praktis / nyaman")
        )
    ),

    Exercise(
        id = "u71_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengiriman ekspres",
        sentenceWithBlank = "快递 (________)",
        targetHanzi = "快递",
        targetPinyin = "kuàidì",
        correctAnswer = "kuaidi",
        keyboardKeys = listOf("k", "u", "a", "i", "d", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "快递"
    ),

    Exercise(
        id = "u71_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf, apakah kamu punya uang receh untuk membayar ongkos bus?",
        targetHanzi = "不好意思 请问 你 身上 带 了 零钱 吗",
        targetPinyin = "Bùhǎoyìsi qǐngwèn nǐ shēnshang dài le língqián ma",
        wordChips = listOf("不好意思:Bùhǎoyìsi", "请问:qǐngwèn", "你:nǐ", "身上:shēnshang", "带:dài", "了:le", "零钱:língqián", "吗:ma"),
        correctAnswer = "不好意思,请问,你,身上,带,了,零钱,吗",
        illustrationRes = 0,
        audioToSpeak = "不好意思，请问你身上带了零钱吗？"
    ),

    Exercise(
        id = "u71_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 的 快递 服务 速度 很快 又 方便 。",
        targetPinyin = "Xiànzài de kuàidì fúwù sùdù hěnkuài yòu fāngbiàn .",
        targetTranslation = "Layanan pengiriman ekspres sekarang sangat cepat dan praktis.",
        correctAnswer = "Xiànzài de kuàidì fúwù sùdù hěnkuài yòu fāngbiàn .\n现在 的 快递 服务 速度 很快 又 方便 。",
        options = listOf(
            "Xiànzài de kuàidì fúwù sùdù hěnkuài yòu fāngbiàn .\n现在 的 快递 服务 速度 很快 又 方便 。",
            "Zhèjiā de cāntīng càipǐn kǒuwèi qīngdàn yòu yíngyǎng .\n这家 的 餐厅 菜品 口味 清淡 又 营养 。",
            "Qiūtiān de gōngyuán fēngjǐng liángshuǎng yòu mírén .\n秋天 的 公园 风景 凉爽 又 迷人 。"
        ),
        audioToSpeak = "现在的快递服务速度很快又方便。"
    ),

    Exercise(
        id = "u71_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零钱",
        targetPinyin = "língqián",
        targetTranslation = "uang receh / kembalian",
        correctAnswer = "uang receh / kembalian",
        audioToSpeak = "零钱",
        pictureOptions = listOf(
            PictureOption("u71_s4_p1_opt7_1", "uang receh / kembalian", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u71_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u71_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u71_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang receh / kembalian",
        sentenceWithBlank = "零钱 (________)",
        targetHanzi = "零钱",
        targetPinyin = "língqián",
        correctAnswer = "lingqian",
        keyboardKeys = listOf("l", "i", "n", "g", "q", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "零钱"
    ),

    Exercise(
        id = "u71_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kasir mengembalikan uang kembalian sepuluh yuan kepada pelanggan.",
        targetHanzi = "收银员 找 给 顾客 十 元 零钱",
        targetPinyin = "Shōuyínyuán zhǎo gěi gùkè shí yuán língqián",
        wordChips = listOf("收银员:Shōuyínyuán", "找:zhǎo", "给:gěi", "顾客:gùkè", "十:shí", "元:yuán", "零钱:língqián"),
        correctAnswer = "收银员,找,给,顾客,十,元,零钱",
        audioToSpeak = "收银员找给顾客十元零钱。"
    ),

    Exercise(
        id = "u71_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s4_p1_m10_1", "快递", "kuàidì", "pengiriman ekspres"),
            MatchPairItem("u71_s4_p1_m10_2", "零钱", "língqián", "uang receh / kembalian"),
            MatchPairItem("u71_s4_p1_m10_3", "收银员", "shōuyínyuán", "kasir"),
            MatchPairItem("u71_s4_p1_m10_4", "服务", "fúwù", "layanan")
        )
    )
)

val bab71Stage4Part2Exercises = listOf(
    Exercise(
        id = "u71_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "免费",
        targetPinyin = "miǎnfèi",
        targetTranslation = "gratis",
        correctAnswer = "gratis",
        audioToSpeak = "免费",
        pictureOptions = listOf(
            PictureOption("u71_s4_p2_opt1_1", "gratis", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u71_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u71_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u71_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u71_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Museum kota ini dibuka gratis untuk umum setiap akhir pekan.",
        targetHanzi = "城市 博物馆 周末 对 公众 免费 开放",
        targetPinyin = "Chéngshì bówùguǎn zhōumò duì gōngzhòng miǎnfèi kāifàng",
        wordChips = listOf("城市:Chéngshì", "博物馆:bówùguǎn", "周末:zhōumò", "对:duì", "公众:gōngzhòng", "免费:miǎnfèi", "开放:kāifàng"),
        correctAnswer = "城市,博物馆,周末,对,公众,免费,开放",
        audioToSpeak = "城市博物馆周末对公众免费开放。"
    ),

    Exercise(
        id = "u71_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s4_p2_m3_1", "免费", "miǎnfèi", "gratis"),
            MatchPairItem("u71_s4_p2_m3_2", "商品", "shāngpǐn", "produk / komoditas"),
            MatchPairItem("u71_s4_p2_m3_3", "开放", "kāifàng", "dibuka untuk umum"),
            MatchPairItem("u71_s4_p2_m3_4", "挑选", "tiāoxuǎn", "memilih-milih")
        )
    ),

    Exercise(
        id = "u71_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gratis",
        sentenceWithBlank = "免费 (________)",
        targetHanzi = "免费",
        targetPinyin = "miǎnfèi",
        correctAnswer = "mianfei",
        keyboardKeys = listOf("m", "i", "a", "n", "f", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "免费"
    ),

    Exercise(
        id = "u71_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk di supermarket ini lengkap dan tertata sangat rapi.",
        targetHanzi = "这家 超市 的 商品 种类 齐全 摆放 整齐",
        targetPinyin = "Zhèjiā chāoshì de shāngpǐn zhǒnglèi qíquán bǎifàng zhěngqí",
        wordChips = listOf("这家:Zhèjiā", "超市:chāoshì", "的:de", "商品:shāngpǐn", "种类:zhǒnglèi", "齐全:qíquán", "摆放:bǎifàng", "整齐:zhěngqí"),
        correctAnswer = "这家,超市,的,商品,种类,齐全,摆放,整齐",
        illustrationRes = 0,
        audioToSpeak = "这家超市的商品种类齐全，摆放整齐。"
    ),

    Exercise(
        id = "u71_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "消费 满 一百元 就 可以 享受 免费 送货 。",
        targetPinyin = "Xiāofèi mǎn yìbǎiyuán jiù kěyǐ xiǎngshòu miǎnfèi sònghuò .",
        targetTranslation = "Belanja di atas seratus yuan menikmati layanan kirim gratis.",
        correctAnswer = "Xiāofèi mǎn yìbǎiyuán jiù kěyǐ xiǎngshòu miǎnfèi sònghuò .\n消费 满 一百元 就 可以 享受 免费 送货 。",
        options = listOf(
            "Xiāofèi mǎn yìbǎiyuán jiù kěyǐ xiǎngshòu miǎnfèi sònghuò .\n消费 满 一百元 就 可以 享受 免费 送货 。",
            "Xuéxí mǎn sāngèyuè jiù kěyǐ cānjiā jiéyè kǎoshì .\n学习 满 三个月 就 可以 参加 结业 考试 。",
            "Gōngzuò mǎn yìzhōunián jiù kěyǐ shēnqǐng dàixīn xiūjià .\n工作 满 一周年 就 可以 申请 带薪 休假 。"
        ),
        audioToSpeak = "消费满一百元就可以享受免费送货。"
    ),

    Exercise(
        id = "u71_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商品",
        targetPinyin = "shāngpǐn",
        targetTranslation = "produk / barang dagangan",
        correctAnswer = "produk / barang dagangan",
        audioToSpeak = "商品",
        pictureOptions = listOf(
            PictureOption("u71_s4_p2_opt7_1", "produk / barang dagangan", "", R.drawable.art_shop_mall, true),
            PictureOption("u71_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u71_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u71_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u71_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "produk / komoditas",
        sentenceWithBlank = "商品 (________)",
        targetHanzi = "商品",
        targetPinyin = "shāngpǐn",
        correctAnswer = "shangpin",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "p", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "商品"
    ),

    Exercise(
        id = "u71_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap produk mencantumkan label harga dan tanggal produksi dengan jelas.",
        targetHanzi = "每件 商品 都 清楚 标明 价格 和 生产 日期",
        targetPinyin = "Měijiàn shāngpǐn dōu qīngchu biāomíng jiàgé hé shēngchǎn rìqī",
        wordChips = listOf("每件:Měijiàn", "商品:shāngpǐn", "都:dōu", "清楚:qīngchu", "标明:biāomíng", "价格:jiàgé", "和:hé", "生产:shēngchǎn", "日期:rìqī"),
        correctAnswer = "每件,商品,都,清楚,标明,价格,和,生产,日期",
        audioToSpeak = "每件商品都清楚标明价格和生产日期。"
    ),

    Exercise(
        id = "u71_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s4_p2_m10_1", "快递", "kuàidì", "pengiriman ekspres"),
            MatchPairItem("u71_s4_p2_m10_2", "零钱", "língqián", "uang receh"),
            MatchPairItem("u71_s4_p2_m10_3", "免费", "miǎnfèi", "gratis"),
            MatchPairItem("u71_s4_p2_m10_4", "商品", "shāngpǐn", "produk / komoditas")
        )
    )
)
