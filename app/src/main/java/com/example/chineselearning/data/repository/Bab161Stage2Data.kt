package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage2Part1Exercises = listOf(
    Exercise(
        id = "u161_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罚款",
        targetPinyin = "fákuǎn",
        targetTranslation = "denda / mendenda",
        correctAnswer = "denda / mendenda",
        audioToSpeak = "罚款",
        pictureOptions = listOf(
            PictureOption("u161_s2_p1_opt1_1", "denda / mendenda", "", R.drawable.art_mod_wrong, true),
            PictureOption("u161_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u161_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u161_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接收",
        targetPinyin = "jiēshōu",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "接收",
        pictureOptions = listOf(
            PictureOption("u161_s2_p1_opt2_1", "menerima", "", R.drawable.art_etq_gift, true),
            PictureOption("u161_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u161_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u161_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u161_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s2_p1_m3_1", "罚款", "fákuǎn", "denda / mendenda"),
            MatchPairItem("u161_s2_p1_m3_2", "接收", "jiēshōu", "menerima"),
            MatchPairItem("u161_s2_p1_m3_3", "亏", "kuī", "rugi / merugi"),
            MatchPairItem("u161_s2_p1_m3_4", "利润", "lìrùn", "laba / keuntungan")
        )
    ),

    Exercise(
        id = "u161_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "denda / mendenda",
        sentenceWithBlank = "罚款 (________)",
        targetHanzi = "罚款",
        targetPinyin = "fákuǎn",
        correctAnswer = "fakuan",
        keyboardKeys = listOf("f", "a", "k", "u", "n", "j", "i", "e", "s", "h", "o", "l"),
        audioToSpeak = "罚款"
    ),

    Exercise(
        id = "u161_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima",
        sentenceWithBlank = "接收 (________)",
        targetHanzi = "接收",
        targetPinyin = "jiēshōu",
        correctAnswer = "jieshou",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "o", "u", "f", "a", "k", "n", "l"),
        audioToSpeak = "接收"
    ),

    Exercise(
        id = "u161_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "违反 交通 规则 不仅 危险 ， 还 会 面临 罚款 。",
        targetPinyin = "Wéifǎn jiāotōng guīzé bùjǐn wēixiǎn , hái huì miànlín fákuǎn .",
        targetTranslation = "Melanggar aturan lalu lintas bukan hanya berbahaya, tetapi juga akan dikenai denda.",
        correctAnswer = "Wéifǎn jiāotōng guīzé bùjǐn wēixiǎn , hái huì miànlín fákuǎn .\n违反 交通 规则 不仅 危险 ， 还 会 面临 罚款 。",
        options = listOf(
            "Wéifǎn jiāotōng guīzé bùjǐn wēixiǎn , hái huì miànlín fákuǎn .\n违反 交通 规则 不仅 危险 ， 还 会 面临 罚款 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "违反交通规则不仅危险，还会面临罚款。"
    ),

    Exercise(
        id = "u161_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "财务 部 已经 顺利 接收 了 客户 汇 来 的 货款 。",
        targetPinyin = "Cáiwù bù yǐjīng shùnlì jiēshōu le kèhù huì lái de huòkuǎn .",
        targetTranslation = "Bagian keuangan sudah menerima pembayaran barang yang ditransfer klien dengan lancar.",
        correctAnswer = "Cáiwù bù yǐjīng shùnlì jiēshōu le kèhù huì lái de huòkuǎn .\n财务 部 已经 顺利 接收 了 客户 汇 来 的 货款 。",
        options = listOf(
            "Cáiwù bù yǐjīng shùnlì jiēshōu le kèhù huì lái de huòkuǎn .\n财务 部 已经 顺利 接收 了 客户 汇 来 的 货款 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "财务部已经顺利接收了客户汇来的货款。"
    ),

    Exercise(
        id = "u161_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap periksa apakah kotak surat Anda sudah menerima tagihan elektronik.",
        targetHanzi = "请 确认 邮箱 是否 已 接收 电子 账单 。",
        targetPinyin = "Qǐng quèrèn yóuxiāng shìfǒu yǐ jiēshōu diànzǐ zhàngdān .",
        wordChips = listOf("请:Qǐng", "确认:quèrèn", "邮箱:yóuxiāng", "是否:shìfǒu", "已:yǐ", "接收:jiēshōu", "电子:diànzǐ", "账单:zhàngdān", "。:."),
        correctAnswer = "请,确认,邮箱,是否,已,接收,电子,账单,。",
        illustrationRes = 0,
        audioToSpeak = "请确认邮箱是否已接收电子账单。"
    ),

    Exercise(
        id = "u161_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengembalikan buku perpustakaan melewati tenggat waktu akan dikenai denda kecil.",
        targetHanzi = "逾期 归还 图书 需要 缴纳 少量 罚款 。",
        targetPinyin = "Yúqī guīhuán túshū xūyào jiǎonà shǎoliàng fákuǎn .",
        wordChips = listOf("逾期:Yúqī", "归还:guīhuán", "图书:túshū", "需要:xūyào", "缴纳:jiǎonà", "少量:shǎoliàng", "罚款:fákuǎn", "。:."),
        correctAnswer = "逾期,归还,图书,需要,缴纳,少量,罚款,。",
        audioToSpeak = "逾期归还图书需要缴纳少量罚款。"
    ),

    Exercise(
        id = "u161_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel di daerah pegunungan ini juga dapat menerima sinyal dengan lancar.",
        targetHanzi = "山区 里 手机 也 能 清晰 接收 信号 。",
        targetPinyin = "Shānqū lǐ shǒujī yě néng qīngxī jiēshōu xìnhào .",
        wordChips = listOf("山区:Shānqū", "里:lǐ", "手机:shǒujī", "也:yě", "能:néng", "清晰:qīngxī", "接收:jiēshōu", "信号:xìnhào", "。:."),
        correctAnswer = "山区,里,手机,也,能,清晰,接收,信号,。",
        audioToSpeak = "山区里手机也能清晰接收信号。"
    )
)

val bab161Stage2Part2Exercises = listOf(
    Exercise(
        id = "u161_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亏",
        targetPinyin = "kuī",
        targetTranslation = "rugi / merugi",
        correctAnswer = "rugi / merugi",
        audioToSpeak = "亏",
        pictureOptions = listOf(
            PictureOption("u161_s2_p2_opt1_1", "rugi / merugi", "", R.drawable.art_pos_down, true),
            PictureOption("u161_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u161_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u161_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u161_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利润",
        targetPinyin = "lìrùn",
        targetTranslation = "laba / keuntungan",
        correctAnswer = "laba / keuntungan",
        audioToSpeak = "利润",
        pictureOptions = listOf(
            PictureOption("u161_s2_p2_opt2_1", "laba / keuntungan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u161_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u161_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u161_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s2_p2_m3_1", "亏", "kuī", "rugi / merugi"),
            MatchPairItem("u161_s2_p2_m3_2", "利润", "lìrùn", "laba / keuntungan"),
            MatchPairItem("u161_s2_p2_m3_3", "罚款", "fákuǎn", "denda / mendenda"),
            MatchPairItem("u161_s2_p2_m3_4", "接收", "jiēshōu", "menerima")
        )
    ),

    Exercise(
        id = "u161_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rugi / merugi",
        sentenceWithBlank = "亏 (________)",
        targetHanzi = "亏",
        targetPinyin = "kuī",
        correctAnswer = "kui",
        keyboardKeys = listOf("k", "u", "i", "l", "r", "n", "f", "a", "j", "e", "s", "h"),
        audioToSpeak = "亏"
    ),

    Exercise(
        id = "u161_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laba / keuntungan",
        sentenceWithBlank = "利润 (________)",
        targetHanzi = "利润",
        targetPinyin = "lìrùn",
        correctAnswer = "lirun",
        keyboardKeys = listOf("l", "i", "r", "u", "n", "k", "f", "a", "j", "e", "s", "h"),
        audioToSpeak = "利润"
    ),

    Exercise(
        id = "u161_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由于 提前 做好 了 风险 评估 ， 这 次 投资 没有 亏 钱 。",
        targetPinyin = "Yóuyú tíqián zuòhǎo le fēngxiǎn pínggū , zhè cì tóuzī méiyǒu kuī qián .",
        targetTranslation = "Karena telah melakukan penilaian risiko sejak awal, investasi kali ini tidak merugi.",
        correctAnswer = "Yóuyú tíqián zuòhǎo le fēngxiǎn pínggū , zhè cì tóuzī méiyǒu kuī qián .\n由于 提前 做好 了 风险 评估 ， 这 次 投资 没有 亏 钱 。",
        options = listOf(
            "Yóuyú tíqián zuòhǎo le fēngxiǎn pínggū , zhè cì tóuzī méiyǒu kuī qián .\n由于 提前 做好 了 风险 评估 ， 这 次 投资 没有 亏 钱 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "由于提前做好了风险评估，这次投资没有亏钱。"
    ),

    Exercise(
        id = "u161_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "通过 优化 成本 结构 ， 公司 今年 利润 增长 了 两 成 。",
        targetPinyin = "Tōngguò yōuhuà chéngběn jiégòu , gōngsī jīnnián lìrùn zēngzhǎng le liǎng chéng .",
        targetTranslation = "Melalui optimalisasi struktur biaya, laba perusahaan tahun ini tumbuh dua puluh persen.",
        correctAnswer = "Tōngguò yōuhuà chéngběn jiégòu , gōngsī jīnnián lìrùn zēngzhǎng le liǎng chéng .\n通过 优化 成本 结构 ， 公司 今年 利润 增长 了 两 成 。",
        options = listOf(
            "Tōngguò yōuhuà chéngběn jiégòu , gōngsī jīnnián lìrùn zēngzhǎng le liǎng chéng .\n通过 优化 成本 结构 ， 公司 今年 利润 增长 了 两 成 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "通过优化成本结构，公司今年利润增长了两成。"
    ),

    Exercise(
        id = "u161_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan menginvestasikan kembali sebagian laba untuk riset produk baru.",
        targetHanzi = "公司 将 部分 利润 投入 新 产品 研发 。",
        targetPinyin = "Gōngsī jiāng bùfen lìrùn tóurù xīn chǎnpǐn yánfā .",
        wordChips = listOf("公司:Gōngsī", "将:jiāng", "部分:bùfen", "利润:lìrùn", "投入:tóurù", "新:xīn", "产品:chǎnpǐn", "研发:yánfā", "。:."),
        correctAnswer = "公司,将,部分,利润,投入,新,产品,研发,。",
        illustrationRes = 0,
        audioToSpeak = "公司将部分利润投入新产品研发。"
    ),

    Exercise(
        id = "u161_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjalankan usaha butuh perencanaan matang agar tidak mudah mengalami kerugian.",
        targetHanzi = "做 生意 要 做好 预算 才 不 容易 亏 本 。",
        targetPinyin = "Zuò shēngyi yào zuòhǎo yùsuàn cái bù róngyì kuī běn .",
        wordChips = listOf("做:Zuò", "生意:shēngyi", "要:yào", "做好:zuòhǎo", "预算:yùsuàn", "才:cái", "不:bù", "容易:róngyì", "亏:kuī", "本:běn", "。:."),
        correctAnswer = "做,生意,要,做好,预算,才,不,容易,亏,本,。",
        audioToSpeak = "做生意要做好预算才不容易亏本。"
    ),

    Exercise(
        id = "u161_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan keuangan menunjukkan bahwa laba bersih triwulan ketiga sangat stabil.",
        targetHanzi = "财报 显示 第三 季度 净 利润 非常 稳健 。",
        targetPinyin = "Cáibào xiǎnshì dìsān jìdù jìng lìrùn fēicháng wěnjiàn .",
        wordChips = listOf("财报:Cáibào", "显示:xiǎnshì", "第三:dìsān", "季度:jìdù", "净:jìng", "利润:lìrùn", "非常:fēicháng", "稳健:wěnjiàn", "。:."),
        correctAnswer = "财报,显示,第三,季度,净,利润,非常,稳健,。",
        audioToSpeak = "财报显示第三季度净利润非常稳健。"
    )
)
