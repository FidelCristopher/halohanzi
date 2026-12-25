package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage3Part1Exercises = listOf(
    Exercise(
        id = "u162_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胡同",
        targetPinyin = "hútòng",
        targetTranslation = "gang tradisional / hutong",
        correctAnswer = "gang tradisional / hutong",
        audioToSpeak = "胡同",
        pictureOptions = listOf(
            PictureOption("u162_s3_p1_opt1_1", "gang tradisional / hutong", "", R.drawable.art_fam_home, true),
            PictureOption("u162_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u162_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u162_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u162_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伙伴",
        targetPinyin = "huǒbàn",
        targetTranslation = "mitra / rekan",
        correctAnswer = "mitra / rekan",
        audioToSpeak = "伙伴",
        pictureOptions = listOf(
            PictureOption("u162_s3_p1_opt2_1", "mitra / rekan", "", R.drawable.art_two_friends, true),
            PictureOption("u162_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u162_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u162_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u162_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s3_p1_m3_1", "胡同", "hútòng", "gang tradisional / hutong"),
            MatchPairItem("u162_s3_p1_m3_2", "伙伴", "huǒbàn", "mitra / rekan"),
            MatchPairItem("u162_s3_p1_m3_3", "交易", "jiāoyì", "transaksi / berdagang"),
            MatchPairItem("u162_s3_p1_m3_4", "描述", "miáoshù", "menggambarkan")
        )
    ),

    Exercise(
        id = "u162_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gang tradisional / hutong",
        sentenceWithBlank = "胡同 (________)",
        targetHanzi = "胡同",
        targetPinyin = "hútòng",
        correctAnswer = "hutong",
        keyboardKeys = listOf("h", "u", "t", "o", "n", "g", "b", "a", "j", "i", "y", "m"),
        audioToSpeak = "胡同"
    ),

    Exercise(
        id = "u162_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mitra / rekan",
        sentenceWithBlank = "伙伴 (________)",
        targetHanzi = "伙伴",
        targetPinyin = "huǒbàn",
        correctAnswer = "huoban",
        keyboardKeys = listOf("h", "u", "o", "b", "a", "n", "t", "g", "j", "i", "y", "m"),
        audioToSpeak = "伙伴"
    ),

    Exercise(
        id = "u162_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北京 的 老 胡同 里 保留 着 浓厚 的 传统 文化 气息 。",
        targetPinyin = "Běijīng de lǎo hútòng lǐ bǎoliú zhe nónghòu de chuántǒng wénhuà qìxī .",
        targetTranslation = "Di dalam hutong tua Beijing masih terjaga kental nuansa budaya tradisional.",
        correctAnswer = "Běijīng de lǎo hútòng lǐ bǎoliú zhe nónghòu de chuántǒng wénhuà qìxī .\n北京 的 老 胡同 里 保留 着 浓厚 的 传统 文化 气息 。",
        options = listOf(
            "Běijīng de lǎo hútòng lǐ bǎoliú zhe nónghòu de chuántǒng wénhuà qìxī .\n北京 的 老 胡同 里 保留 着 浓厚 的 传统 文化 气息 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "北京的老胡同里保留着浓厚的传统文化气息。"
    ),

    Exercise(
        id = "u162_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "诚信 与 尊重 是 维系 商业 伙伴 关系 的 基石 。",
        targetPinyin = "Chéngxìn yǔ zūnzhòng shì wéixì shāngyè huǒbàn guānxi de jīshí .",
        targetTranslation = "Kejujuran dan rasa saling menghormati adalah fondasi menjaga hubungan mitra bisnis.",
        correctAnswer = "Chéngxìn yǔ zūnzhòng shì wéixì shāngyè huǒbàn guānxi de jīshí .\n诚信 与 尊重 是 维系 商业 伙伴 关系 的 基石 。",
        options = listOf(
            "Chéngxìn yǔ zūnzhòng shì wéixì shāngyè huǒbàn guānxi de jīshí .\n诚信 与 尊重 是 维系 商业 伙伴 关系 的 基石 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "诚信与尊重是维系商业伙伴关系的基石。"
    ),

    Exercise(
        id = "u162_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia adalah mitra bisnis paling dapat dipercaya yang kami miliki.",
        targetHanzi = "她 是 我们 最 值得 信赖 的 合作 伙伴 。",
        targetPinyin = "Tā shì wǒmen zuì zhídé xìnlài de hézuò huǒbàn .",
        wordChips = listOf("她:Tā", "是:shì", "我们:wǒmen", "最:zuì", "值得:zhídé", "信赖:xìnlài", "的:de", "合作:hézuò", "伙伴:huǒbàn", "。:."),
        correctAnswer = "她,是,我们,最,值得,信赖,的,合作,伙伴,。",
        illustrationRes = 0,
        audioToSpeak = "她是我们最值得信赖的合作伙伴。"
    ),

    Exercise(
        id = "u162_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kedai teh dalam hutong itu suasananya sangat tenang dan nyaman.",
        targetHanzi = "胡同 深处 的 茶馆 非常 安静 雅致 。",
        targetPinyin = "Hútòng shēnchù de cháguǎn fēicháng ānjìng yǎzhì .",
        wordChips = listOf("胡同:Hútòng", "深处:shēnchù", "的:de", "茶馆:cháguǎn", "非常:fēicháng", "安静:ānjìng", "雅致:yǎzhì", "。:."),
        correctAnswer = "胡同,深处,的,茶馆,非常,安静,雅致,。",
        audioToSpeak = "胡同深处的茶馆非常安静雅致。"
    ),

    Exercise(
        id = "u162_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menyambut hangat mitra bisnis baru dari berbagai negara.",
        targetHanzi = "我们 热烈 欢迎 来自 各 国 的 商业 伙伴 。",
        targetPinyin = "Wǒmen rèliè huānyíng láizì gè guó de shāngyè huǒbàn .",
        wordChips = listOf("我们:Wǒmen", "热烈:rèliè", "欢迎:huānyíng", "来自:láizì", "各:gè", "国:guó", "的:de", "商业:shāngyè", "伙伴:huǒbàn", "。:."),
        correctAnswer = "我们,热烈,欢迎,来自,各,国,的,商业,伙伴,。",
        audioToSpeak = "我们热烈欢迎来自各国的商业伙伴。"
    )
)

val bab162Stage3Part2Exercises = listOf(
    Exercise(
        id = "u162_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交易",
        targetPinyin = "jiāoyì",
        targetTranslation = "transaksi / berdagang",
        correctAnswer = "transaksi / berdagang",
        audioToSpeak = "交易",
        pictureOptions = listOf(
            PictureOption("u162_s3_p2_opt1_1", "transaksi / berdagang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u162_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u162_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u162_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u162_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "描述",
        targetPinyin = "miáoshù",
        targetTranslation = "menggambarkan",
        correctAnswer = "menggambarkan",
        audioToSpeak = "描述",
        pictureOptions = listOf(
            PictureOption("u162_s3_p2_opt2_1", "menggambarkan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u162_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u162_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u162_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u162_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s3_p2_m3_1", "交易", "jiāoyì", "transaksi / berdagang"),
            MatchPairItem("u162_s3_p2_m3_2", "描述", "miáoshù", "menggambarkan"),
            MatchPairItem("u162_s3_p2_m3_3", "胡同", "hútòng", "gang tradisional / hutong"),
            MatchPairItem("u162_s3_p2_m3_4", "伙伴", "huǒbàn", "mitra / rekan")
        )
    ),

    Exercise(
        id = "u162_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "transaksi / berdagang",
        sentenceWithBlank = "交易 (________)",
        targetHanzi = "交易",
        targetPinyin = "jiāoyì",
        correctAnswer = "jiaoyi",
        keyboardKeys = listOf("j", "i", "a", "o", "y", "m", "s", "h", "u", "n", "g", "b"),
        audioToSpeak = "交易"
    ),

    Exercise(
        id = "u162_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggambarkan",
        sentenceWithBlank = "描述 (________)",
        targetHanzi = "描述",
        targetPinyin = "miáoshù",
        correctAnswer = "miaoshu",
        keyboardKeys = listOf("m", "i", "a", "o", "s", "h", "u", "j", "y", "n", "g", "b"),
        audioToSpeak = "描述"
    ),

    Exercise(
        id = "u162_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公平 透明 是 保障 每 一 笔 商业 交易 的 前提 。",
        targetPinyin = "Gōngpíng tòumíng shì bǎozhàng měi yì bǐ shāngyè jiāoyì de qiántí .",
        targetTranslation = "Keadilan dan transparansi adalah prasyarat menjaga setiap transaksi bisnis.",
        correctAnswer = "Gōngpíng tòumíng shì bǎozhàng měi yì bǐ shāngyè jiāoyì de qiántí .\n公平 透明 是 保障 每 一 笔 商业 交易 的 前提 。",
        options = listOf(
            "Gōngpíng tòumíng shì bǎozhàng měi yì bǐ shāngyè jiāoyì de qiántí .\n公平 透明 是 保障 每 一 笔 商业 交易 的 前提 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "公平透明是保障每一笔商业交易的前提。"
    ),

    Exercise(
        id = "u162_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 用 简洁 准确 的 语言 描述 一下 方案 的 重点 。",
        targetPinyin = "Qǐng yòng jiǎnjié zhǔnquè de yǔyán miáoshù yíxià fāng'àn de zhòngdiǎn .",
        targetTranslation = "Harap gambarkan poin utama rancangan ini dengan bahasa yang ringkas dan akurat.",
        correctAnswer = "Qǐng yòng jiǎnjié zhǔnquè de yǔyán miáoshù yíxià fāng'àn de zhòngdiǎn .\n请 用 简洁 准确 的 语言 描述 一下 方案 的 重点 。",
        options = listOf(
            "Qǐng yòng jiǎnjié zhǔnquè de yǔyán miáoshù yíxià fāng'àn de zhòngdiǎn .\n请 用 简洁 准确 的 语言 描述 一下 方案 的 重点 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "请用简洁准确的语言描述一下方案的重点。"
    ),

    Exercise(
        id = "u162_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Platform pembayaran ini menjamin keamanan setiap transaksi daring.",
        targetHanzi = "支付 平台 保障 每 一 笔 线上 交易 安全 。",
        targetPinyin = "Zhīfù píngtái bǎozhàng měi yì bǐ xiànshàng jiāoyì ānquán .",
        wordChips = listOf("支付:Zhīfù", "平台:píngtái", "保障:bǎozhàng", "每:měi", "一:yì", "笔:bǐ", "线上:xiànshàng", "交易:jiāoyì", "安全:ānquán", "。:."),
        correctAnswer = "支付,平台,保障,每,一,笔,线上,交易,安全,。",
        illustrationRes = 0,
        audioToSpeak = "支付平台保障每一笔线上交易安全。"
    ),

    Exercise(
        id = "u162_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Total nilai transaksi pada pameran dagang kali ini mencetak rekor baru.",
        targetHanzi = "本 届 交易 会 成交 总额 创 下 新高 。",
        targetPinyin = "Běn jiè jiāoyì huì chéngjiāo zǒng'é chuàng xià xīngāo .",
        wordChips = listOf("本:Běn", "届:jiè", "交易:jiāoyì", "会:huì", "成交:chéngjiāo", "总额:zǒng'é", "创:chuàng", "下:xià", "新高:xīngāo", "。:."),
        correctAnswer = "本,届,交易,会,成交,总额,创,下,新高,。",
        audioToSpeak = "本届交易会成交总额创下新高。"
    ),

    Exercise(
        id = "u162_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan ini menggambarkan tren pasar tahun depan secara sangat rinci.",
        targetHanzi = "报告 详细 描述 了 明年 的 市场 趋势 。",
        targetPinyin = "Bàogào xiángxì miáoshù le míngnián de shìchǎng qūshì .",
        wordChips = listOf("报告:Bàogào", "详细:xiángxì", "描述:miáoshù", "了:le", "明年:míngnián", "的:de", "市场:shìchǎng", "趋势:qūshì", "。:."),
        correctAnswer = "报告,详细,描述,了,明年,的,市场,趋势,。",
        audioToSpeak = "报告详细描述了明年的市场趋势。"
    )
)
