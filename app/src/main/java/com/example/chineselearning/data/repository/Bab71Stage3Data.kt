package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 71: Belanja, Harga & Transaksi Konsumen - STAGE 3
// =========================================================================

val bab71Stage3Part1Exercises = listOf(
    Exercise(
        id = "u71_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "购物",
        targetPinyin = "gòuwù",
        targetTranslation = "berbelanja",
        correctAnswer = "berbelanja",
        audioToSpeak = "购物",
        pictureOptions = listOf(
            PictureOption("u71_s3_p1_opt1_1", "berbelanja", "", R.drawable.art_shop_mall, true),
            PictureOption("u71_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u71_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u71_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u71_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pusat perbelanjaan baru itu suasana berbelanja sangat nyaman.",
        targetHanzi = "那座 新 开业 的 购物 中心 环境 非常 舒适",
        targetPinyin = "Nàzuò xīn kāiyè de gòuwù zhōngxīn huánjìng fēicháng shūshì",
        wordChips = listOf("那座:Nàzuò", "新:xīn", "开业:kāiyè", "的:de", "购物:gòuwù", "中心:zhōngxīn", "环境:huánjìng", "非常:fēicháng", "舒适:shūshì"),
        correctAnswer = "那座,新,开业,的,购物,中心,环境,非常,舒适",
        audioToSpeak = "那座新开业的购物中心环境非常舒适。"
    ),

    Exercise(
        id = "u71_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s3_p1_m3_1", "购物", "gòuwù", "berbelanja"),
            MatchPairItem("u71_s3_p1_m3_2", "货", "huò", "barang / komoditas"),
            MatchPairItem("u71_s3_p1_m3_3", "中心", "zhōngxīn", "pusat"),
            MatchPairItem("u71_s3_p1_m3_4", "退换", "tuìhuàn", "tukar / retur")
        )
    ),

    Exercise(
        id = "u71_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbelanja",
        sentenceWithBlank = "购物 (________)",
        targetHanzi = "购物",
        targetPinyin = "gòuwù",
        correctAnswer = "gouwu",
        keyboardKeys = listOf("g", "o", "u", "w", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "购物"
    ),

    Exercise(
        id = "u71_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barang yang kamu pesan secara daring sudah dikirim siang ini.",
        targetHanzi = "你 在 网上 订购 的 货 今天 中午 已经 发出",
        targetPinyin = "Nǐ zài wǎngshang dìnggòu de huò jīntiān zhōngwǔ yǐjīng fāchū",
        wordChips = listOf("你:Nǐ", "在:zài", "网上:wǎngshang", "订购:dìnggòu", "的:de", "货:huò", "今天:jīntiān", "中午:zhōngwǔ", "已经:yǐjīng", "发出:fāchū"),
        correctAnswer = "你,在,网上,订购,的,货,今天,中午,已经,发出",
        illustrationRes = 0,
        audioToSpeak = "你在网上订购的货今天中午已经发出。"
    ),

    Exercise(
        id = "u71_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 超市 购物 时 最好 自带 环保 购物袋 。",
        targetPinyin = "Qù chāoshì gòuwù shí zuìhǎo zìdài huánbǎo gòuwùdài .",
        targetTranslation = "Saat berbelanja di supermarket sebaiknya membawa tas kain ramah lingkungan.",
        correctAnswer = "Qù chāoshì gòuwù shí zuìhǎo zìdài huánbǎo gòuwùdài .\n去 超市 购物 时 最好 自带 环保 购物袋 。",
        options = listOf(
            "Qù chāoshì gòuwù shí zuìhǎo zìdài huánbǎo gòuwùdài .\n去 超市 购物 时 最好 自带 环保 购物袋 。",
            "Qù jiàoshì shàngkè shí zuìhǎo tíqián yùxí xīn kèwén .\n去 教室 上课 时 最好 提前 预习 新 课文 。",
            "Qù hǎibiān lǚyóu shí zuìhǎo dàishàng fángshài tàiyángjìng .\n去 海边 旅游 时 最好 带上 防晒 太阳镜 。"
        ),
        audioToSpeak = "去超市购物时最好自带环保购物袋。"
    ),

    Exercise(
        id = "u71_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货",
        targetPinyin = "huò",
        targetTranslation = "barang / komoditas",
        correctAnswer = "barang / komoditas",
        audioToSpeak = "货",
        pictureOptions = listOf(
            PictureOption("u71_s3_p1_opt7_1", "barang / komoditas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u71_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u71_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u71_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u71_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barang / komoditas",
        sentenceWithBlank = "货 (________)",
        targetHanzi = "货",
        targetPinyin = "huò",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "货"
    ),

    Exercise(
        id = "u71_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap periksa apakah barang dalam paket lengkap saat menerima kiriman.",
        targetHanzi = "收 货 时 请 仔细 检查 包装 是否 完好",
        targetPinyin = "Shōu huò shí qǐng zǐxì jiǎnchá bāozhuāng shìfǒu wánhǎo",
        wordChips = listOf("收:Shōu", "货:huò", "时:shí", "请:qǐng", "仔细:zǐxì", "检查:jiǎnchá", "包装:bāozhuāng", "是否:shìfǒu", "完好:wánhǎo"),
        correctAnswer = "收,货,时,请,仔细,检查,包装,是否,完好",
        audioToSpeak = "收货时请仔细检查包装是否完好。"
    ),

    Exercise(
        id = "u71_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s3_p1_m10_1", "购物", "gòuwù", "berbelanja"),
            MatchPairItem("u71_s3_p1_m10_2", "货", "huò", "barang / komoditas"),
            MatchPairItem("u71_s3_p1_m10_3", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u71_s3_p1_m10_4", "完好", "wánhǎo", "utuh / baik")
        )
    )
)

val bab71Stage3Part2Exercises = listOf(
    Exercise(
        id = "u71_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价格",
        targetPinyin = "jiàgé",
        targetTranslation = "harga",
        correctAnswer = "harga",
        audioToSpeak = "价格",
        pictureOptions = listOf(
            PictureOption("u71_s3_p2_opt1_1", "harga", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u71_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u71_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u71_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u71_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga barang di toko ini terjangkau dan kualitasnya terjamin.",
        targetHanzi = "这家 店 的 商品 价格 合理 质量 有 保证",
        targetPinyin = "Zhèjiā diàn de shāngpǐn jiàgé hélǐ zhìliàng yǒu bǎozhèng",
        wordChips = listOf("这家:Zhèjiā", "店:diàn", "的:de", "商品:shāngpǐn", "价格:jiàgé", "合理:hélǐ", "质量:zhìliàng", "有:yǒu", "保证:bǎozhèng"),
        correctAnswer = "这家,店,的,商品,价格,合理,质量,有,保证",
        audioToSpeak = "这家店的商品价格合理，质量有保证。"
    ),

    Exercise(
        id = "u71_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s3_p2_m3_1", "价格", "jiàgé", "harga"),
            MatchPairItem("u71_s3_p2_m3_2", "结账", "jiézhàng", "membayar tagihan / kasir"),
            MatchPairItem("u71_s3_p2_m3_3", "发票", "fāpiào", "faktur / struk"),
            MatchPairItem("u71_s3_p2_m3_4", "服务员", "fúwùyuán", "pramusaji / pelayan")
        )
    ),

    Exercise(
        id = "u71_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga",
        sentenceWithBlank = "价格 (________)",
        targetHanzi = "价格",
        targetPinyin = "jiàgé",
        correctAnswer = "jiage",
        keyboardKeys = listOf("j", "i", "a", "g", "e", "o", "u", "b", "d", "h", "l", "m"),
        audioToSpeak = "价格"
    ),

    Exercise(
        id = "u71_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi pelayan, kami sudah selesai makan dan ingin membayar tagihan.",
        targetHanzi = "服务员 您好 我们 吃 完 了 请 帮忙 结账",
        targetPinyin = "Fúwùyuán nínhǎo wǒmen chī wán le qǐng bāngmáng jiézhàng",
        wordChips = listOf("服务员:Fúwùyuán", "您好:nínhǎo", "我们:wǒmen", "吃:chī", "完:wán", "了:le", "请:qǐng", "帮忙:bāngmáng", "结账:jiézhàng"),
        correctAnswer = "服务员,您好,我们,吃,完,了,请,帮忙,结账",
        illustrationRes = 0,
        audioToSpeak = "服务员您好，我们吃完了，请帮忙结账。"
    ),

    Exercise(
        id = "u71_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 收银台 结账 后 请 保存 好 购物 小票 。",
        targetPinyin = "Zài shōuyíntái jiézhàng hòu qǐng bǎocún hǎo gòuwù xiǎopiào .",
        targetTranslation = "Saat membayar di kasir harap simpan struk belanja dengan baik.",
        correctAnswer = "Zài shōuyíntái jiézhàng hòu qǐng bǎocún hǎo gòuwù xiǎopiào .\n在 收银台 结账 后 请 保存 好 购物 小票 。",
        options = listOf(
            "Zài shōuyíntái jiézhàng hòu qǐng bǎocún hǎo gòuwù xiǎopiào .\n在 收银台 结账 后 请 保存 好 购物 小票 。",
            "Zài túshūguǎn kànshū shí qǐng bǎochí hǎo huánjìng ānjìng .\n在 图书馆 看书 时 请 保持 好 环境 安静 。",
            "Zài huǒchēzhàn hòuchē shí qǐng zhàokàn hǎo suíshēn xíngli .\n在 火车站 候车 时 请 照看 好 随身 行李 。"
        ),
        audioToSpeak = "在收银台结账后请保存好购物小票。"
    ),

    Exercise(
        id = "u71_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结账",
        targetPinyin = "jiézhàng",
        targetTranslation = "membayar tagihan",
        correctAnswer = "membayar tagihan",
        audioToSpeak = "结账",
        pictureOptions = listOf(
            PictureOption("u71_s3_p2_opt7_1", "membayar tagihan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u71_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u71_s3_p2_opt7_4", "istirahat sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u71_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membayar tagihan / kasir",
        sentenceWithBlank = "结账 (________)",
        targetHanzi = "结账",
        targetPinyin = "jiézhàng",
        correctAnswer = "jiezhang",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "n", "g", "o", "u", "b", "d"),
        audioToSpeak = "结账"
    ),

    Exercise(
        id = "u71_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Baru-baru ini harga sayur musiman turun cukup banyak.",
        targetHanzi = "最近 应季 蔬菜 的 价格 下降 了 不少",
        targetPinyin = "Zuìjìn yìngjì shūcài de jiàgé xiàjiàng le bùshǎo",
        wordChips = listOf("最近:Zuìjìn", "应季:yìngjì", "蔬菜:shūcài", "的:de", "价格:jiàgé", "下降:xiàjiàng", "了:le", "不少:bùshǎo"),
        correctAnswer = "最近,应季,蔬菜,的,价格,下降,了,不少",
        audioToSpeak = "最近应季蔬菜的价格下降了不少。"
    ),

    Exercise(
        id = "u71_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s3_p2_m10_1", "购物", "gòuwù", "berbelanja"),
            MatchPairItem("u71_s3_p2_m10_2", "货", "huò", "barang"),
            MatchPairItem("u71_s3_p2_m10_3", "价格", "jiàgé", "harga"),
            MatchPairItem("u71_s3_p2_m10_4", "结账", "jiézhàng", "membayar tagihan")
        )
    )
)
