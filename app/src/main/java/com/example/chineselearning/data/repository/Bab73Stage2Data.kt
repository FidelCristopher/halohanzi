package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 73: Perusahaan, Pasar & Pemasaran - STAGE 2
// =========================================================================

val bab73Stage2Part1Exercises = listOf(
    Exercise(
        id = "u73_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多样",
        targetPinyin = "duōyàng",
        targetTranslation = "beragam / bervariasi",
        correctAnswer = "beragam / bervariasi",
        audioToSpeak = "多样",
        pictureOptions = listOf(
            PictureOption("u73_s2_p1_opt1_1", "beragam / bervariasi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u73_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u73_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u73_s2_p1_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u73_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gaya desain produk kami beragam untuk memenuhi berbagai kebutuhan pasar.",
        targetHanzi = "我们 产品 款式 多样 能 满足 不同 市场 需求",
        targetPinyin = "Wǒmen chǎnpǐn kuǎnshì duōyàng néng mǎnzú bùtóng shìchǎng xūqiú",
        wordChips = listOf("我们:Wǒmen", "产品:chǎnpǐn", "款式:kuǎnshì", "多样:duōyàng", "能:néng", "满足:mǎnzú", "不同:bùtóng", "市场:shìchǎng", "需求:xūqiú"),
        correctAnswer = "我们,产品,款式,多样,能,满足,不同,市场,需求",
        audioToSpeak = "我们产品款式多样，能满足不同市场需求。"
    ),

    Exercise(
        id = "u73_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s2_p1_m3_1", "多样", "duōyàng", "beragam / bervariasi"),
            MatchPairItem("u73_s2_p1_m3_2", "放弃", "fàngqì", "menyerah"),
            MatchPairItem("u73_s2_p1_m3_3", "款式", "kuǎnshì", "model / gaya"),
            MatchPairItem("u73_s2_p1_m3_4", "坚持", "jiānchí", "bertahan / tekun")
        )
    ),

    Exercise(
        id = "u73_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beragam / bervariasi",
        sentenceWithBlank = "多样 (________)",
        targetHanzi = "多样",
        targetPinyin = "duōyàng",
        correctAnswer = "duoyang",
        keyboardKeys = listOf("d", "u", "o", "y", "a", "n", "g", "e", "i", "b", "h", "j"),
        audioToSpeak = "多样"
    ),

    Exercise(
        id = "u73_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun persaingan pasar ketat kami tidak pernah menyerah berinovasi.",
        targetHanzi = "虽然 市场 竞争 激烈 但 我们 从未 放弃 创新",
        targetPinyin = "Suīrán shìchǎng jìngzhēng jīliè dàn wǒmen cóngwèi fàngqì chuàngxīn",
        wordChips = listOf("虽然:Suīrán", "市场:shìchǎng", "竞争:jìngzhēng", "激烈:jīliè", "但:dàn", "我们:wǒmen", "从未:cóngwèi", "放弃:fàngqì", "创新:chuàngxīn"),
        correctAnswer = "虽然,市场,竞争,激烈,但,我们,从未,放弃,创新",
        illustrationRes = 0,
        audioToSpeak = "虽然市场竞争激烈，但我们从未放弃创新。"
    ),

    Exercise(
        id = "u73_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "创业 遇到 困难 时 千万 不要 轻易 放弃 。",
        targetPinyin = "Chuàngyè yùdào kùnnan shí qiānwàn búyào qīngyì fàngqì .",
        targetTranslation = "Jangan mudah menyerah saat menghadapi kesulitan dalam merintis usaha.",
        correctAnswer = "Chuàngyè yùdào kùnnan shí qiānwàn búyào qīngyì fàngqì .\n创业 遇到 困难 时 千万 不要 轻易 放弃 。",
        options = listOf(
            "Chuàngyè yùdào kùnnan shí qiānwàn búyào qīngyì fàngqì .\n创业 遇到 困难 时 千万 不要 轻易 放弃 。",
            "Zhōumò guàngjiē gòuwù shí jìde dàishàng huánbǎo dàizi .\n周末 逛街 购物 时 记得 带上 环保 袋子 。",
            "Wǎnshang huíjiā xiūxi shí shùnbiàn mǎixiē xīnxiān shuǐguǒ .\n晚上 回家 休息 时 顺便 买些 新鲜 水果 。"
        ),
        audioToSpeak = "创业遇到困难时千万不要轻易放弃。"
    ),

    Exercise(
        id = "u73_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放弃",
        targetPinyin = "fàngqì",
        targetTranslation = "menyerah",
        correctAnswer = "menyerah",
        audioToSpeak = "放弃",
        pictureOptions = listOf(
            PictureOption("u73_s2_p1_opt7_1", "menyerah", "", R.drawable.art_weather_rain, true),
            PictureOption("u73_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u73_s2_p1_opt7_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u73_s2_p1_opt7_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u73_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerah",
        sentenceWithBlank = "放弃 (________)",
        targetHanzi = "放弃",
        targetPinyin = "fàngqì",
        correctAnswer = "fangqi",
        keyboardKeys = listOf("f", "a", "n", "g", "q", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "放弃"
    ),

    Exercise(
        id = "u73_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cara promosi daring zaman sekarang semakin beragam dan kreatif.",
        targetHanzi = "如今 网络 营销 的 形式 越来越 丰富 多样",
        targetPinyin = "Rújīn wǎngluò yíngxiāo de xíngshì yuèláiyuè fēngfù duōyàng",
        wordChips = listOf("如今:Rújīn", "网络:wǎngluò", "营销:yíngxiāo", "的:de", "形式:xíngshì", "越来越:yuèláiyuè", "丰富:fēngfù", "多样:duōyàng"),
        correctAnswer = "如今,网络,营销,的,形式,越来越,丰富,多样",
        audioToSpeak = "如今网络营销的形式越来越丰富多样。"
    ),

    Exercise(
        id = "u73_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s2_p1_m10_1", "多样", "duōyàng", "beragam"),
            MatchPairItem("u73_s2_p1_m10_2", "放弃", "fàngqì", "menyerah"),
            MatchPairItem("u73_s2_p1_m10_3", "创业", "chuàngyè", "merintis usaha"),
            MatchPairItem("u73_s2_p1_m10_4", "营销", "yíngxiāo", "pemasaran")
        )
    )
)

val bab73Stage2Part2Exercises = listOf(
    Exercise(
        id = "u73_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广告",
        targetPinyin = "guǎnggào",
        targetTranslation = "iklan",
        correctAnswer = "iklan",
        audioToSpeak = "广告",
        pictureOptions = listOf(
            PictureOption("u73_s2_p2_opt1_1", "iklan", "", R.drawable.art_digi_camera, true),
            PictureOption("u73_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u73_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u73_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u73_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Iklan kreatif ini membantu merek cepat dikenal oleh konsumen muda.",
        targetHanzi = "这则 创意 广告 让 品牌 迅速 受到 年轻人 关注",
        targetPinyin = "Zhèzé chuàngyì guǎnggào ràng pǐnpái xùnsù shòudào niánqīngrén guānzhù",
        wordChips = listOf("这则:Zhèzé", "创意:chuàngyì", "广告:guǎnggào", "让:ràng", "品牌:pǐnpái", "迅速:xùnsù", "受到:shòudào", "年轻人:niánqīngrén", "关注:guānzhù"),
        correctAnswer = "这则,创意,广告,让,品牌,迅速,受到,年轻人,关注",
        audioToSpeak = "这则创意广告让品牌迅速受到年轻人关注。"
    ),

    Exercise(
        id = "u73_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s2_p2_m3_1", "广告", "guǎnggào", "iklan"),
            MatchPairItem("u73_s2_p2_m3_2", "获得", "huòdé", "memperoleh / meraih"),
            MatchPairItem("u73_s2_p2_m3_3", "好评", "hǎopíng", "ulasan positif"),
            MatchPairItem("u73_s2_p2_m3_4", "消费者", "xiāofèizhě", "konsumen")
        )
    ),

    Exercise(
        id = "u73_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "iklan",
        sentenceWithBlank = "广告 (________)",
        targetHanzi = "广告",
        targetPinyin = "guǎnggào",
        correctAnswer = "guanggao",
        keyboardKeys = listOf("g", "u", "a", "n", "o", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "广告"
    ),

    Exercise(
        id = "u73_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk baru ini meraih ulasan sangat positif dari para konsumen.",
        targetHanzi = "这款 新 产品 获得 了 广大 消费者 的 一致 好评",
        targetPinyin = "Zhèkuǎn xīn chǎnpǐn huòdé le guǎngdà xiāofèizhě de yízhì hǎopíng",
        wordChips = listOf("这款:Zhèkuǎn", "新:xīn", "产品:chǎnpǐn", "获得:huòdé", "了:le", "广大:guǎngdà", "消费者:xiāofèizhě", "的:de", "一致:yízhì", "好评:hǎopíng"),
        correctAnswer = "这款,新,产品,获得,了,广大,消费者,的,一致,好评",
        illustrationRes = 0,
        audioToSpeak = "这款新产品获得了广大消费者的一致好评。"
    ),

    Exercise(
        id = "u73_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 公司 获得 了 今年 的 行业 创新 大奖 。",
        targetPinyin = "Wǒmen gōngsī huòdé le jīnnián de hángyè chuàngxīn dàjiǎng .",
        targetTranslation = "Perusahaan kami memenangkan penghargaan inovasi industri tahun ini.",
        correctAnswer = "Wǒmen gōngsī huòdé le jīnnián de hángyè chuàngxīn dàjiǎng .\n我们 公司 获得 了 今年 的 行业 创新 大奖 。",
        options = listOf(
            "Wǒmen gōngsī huòdé le jīnnián de hángyè chuàngxīn dàjiǎng .\n我们 公司 获得 了 今年 的 行业 创新 大奖 。",
            "Wǒmen xuéxiào xiūjiàn le yízuò zhǎnxīn de shìnèi yǒngchí .\n我们 学校 修建 了 一座 崭新 的 室内 泳池 。",
            "Wǒmen jiātíng jìhuà zài shǔjià qiánwǎng Hǎinán dùjià .\n我们 家庭 计划 在 暑假 前往 海南 度假 。"
        ),
        audioToSpeak = "我们公司获得了今年的行业创新大奖。"
    ),

    Exercise(
        id = "u73_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获得",
        targetPinyin = "huòdé",
        targetTranslation = "memperoleh / meraih",
        correctAnswer = "memperoleh / meraih",
        audioToSpeak = "获得",
        pictureOptions = listOf(
            PictureOption("u73_s2_p2_opt7_1", "memperoleh / meraih", "", R.drawable.art_eval_trophy, true),
            PictureOption("u73_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u73_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u73_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u73_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperoleh / meraih",
        sentenceWithBlank = "获得 (________)",
        targetHanzi = "获得",
        targetPinyin = "huòdé",
        correctAnswer = "huode",
        keyboardKeys = listOf("h", "u", "o", "d", "e", "a", "i", "b", "g", "j", "l", "m"),
        audioToSpeak = "获得"
    ),

    Exercise(
        id = "u73_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Iklan yang jujur dan informatif lebih dipercaya oleh pelanggan.",
        targetHanzi = "真实 客观 的 广告 更 能 赢得 顾客 信任",
        targetPinyin = "Zhēnshí kèguān de guǎnggào gèng néng yíngdé gùkè xìnrèn",
        wordChips = listOf("真实:Zhēnshí", "客观:kèguān", "的:de", "广告:guǎnggào", "更:gèng", "能:néng", "赢得:yíngdé", "顾客:gùkè", "信任:xìnrèn"),
        correctAnswer = "真实,客观,的,广告,更,能,赢得,顾客,信任",
        audioToSpeak = "真实客观的广告更能赢得顾客信任。"
    ),

    Exercise(
        id = "u73_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s2_p2_m10_1", "多样", "duōyàng", "beragam"),
            MatchPairItem("u73_s2_p2_m10_2", "放弃", "fàngqì", "menyerah"),
            MatchPairItem("u73_s2_p2_m10_3", "广告", "guǎnggào", "iklan"),
            MatchPairItem("u73_s2_p2_m10_4", "获得", "huòdé", "memperoleh")
        )
    )
)
