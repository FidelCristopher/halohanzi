package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 73: Perusahaan, Pasar & Pemasaran - STAGE 4
// =========================================================================

val bab73Stage4Part1Exercises = listOf(
    Exercise(
        id = "u73_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提供",
        targetPinyin = "tígōng",
        targetTranslation = "menyediakan / menawarkan",
        correctAnswer = "menyediakan / menawarkan",
        audioToSpeak = "提供",
        pictureOptions = listOf(
            PictureOption("u73_s4_p1_opt1_1", "menyediakan / menawarkan", "", R.drawable.art_rel_care, true),
            PictureOption("u73_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u73_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u73_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u73_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan kami menyediakan layanan purnajual berkualitas tinggi bagi pelanggan.",
        targetHanzi = "我们 公司 为 客户 提供 优质 的 售后 服务",
        targetPinyin = "Wǒmen gōngsī wèi kèhù tígōng yōuzhì de shòuhòu fúwù",
        wordChips = listOf("我们:Wǒmen", "公司:gōngsī", "为:wèi", "客户:kèhù", "提供:tígōng", "优质:yōuzhì", "的:de", "售后:shòuhòu", "服务:fúwù"),
        correctAnswer = "我们,公司,为,客户,提供,优质,的,售后,服务",
        audioToSpeak = "我们公司为客户提供优质的售后服务。"
    ),

    Exercise(
        id = "u73_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s4_p1_m3_1", "提供", "tígōng", "menyediakan"),
            MatchPairItem("u73_s4_p1_m3_2", "推", "tuī", "mendorong"),
            MatchPairItem("u73_s4_p1_m3_3", "优质", "yōuzhì", "bermutu tinggi"),
            MatchPairItem("u73_s4_p1_m3_4", "购物车", "gòuwùchē", "troli belanja")
        )
    ),

    Exercise(
        id = "u73_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyediakan / menawarkan",
        sentenceWithBlank = "提供 (________)",
        targetHanzi = "提供",
        targetPinyin = "tígōng",
        correctAnswer = "tigong",
        keyboardKeys = listOf("t", "i", "g", "o", "n", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "提供"
    ),

    Exercise(
        id = "u73_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu mendorong troli belanja sambil memilih sayuran segar di supermarket.",
        targetHanzi = "妈妈 推着 购物车 在 超市 里 挑选 新鲜 蔬菜",
        targetPinyin = "Māma tuīzhe gòuwùchē zài chāoshì li tiāoxuǎn xīnxiān shūcài",
        wordChips = listOf("妈妈:Māma", "推着:tuīzhe", "购物车:gòuwùchē", "在:zài", "超市:chāoshì", "里:li", "挑选:tiāoxuǎn", "新鲜:xīnxiān", "蔬菜:shūcài"),
        correctAnswer = "妈妈,推着,购物车,在,超市,里,挑选,新鲜,蔬菜",
        illustrationRes = 0,
        audioToSpeak = "妈妈推着购物车在超市里挑选新鲜蔬菜。"
    ),

    Exercise(
        id = "u73_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 酒店 为 住客 提供 免费 早餐 和 网络 。",
        targetPinyin = "Zhèjiā jiǔdiàn wèi zhùkè tígōng miǎnfèi zǎocān hé wǎngluò .",
        targetTranslation = "Hotel ini menyediakan sarapan gratis dan jaringan internet cepat.",
        correctAnswer = "Zhèjiā jiǔdiàn wèi zhùkè tígōng miǎnfèi zǎocān hé wǎngluò .\n这家 酒店 为 住客 提供 免费 早餐 和 网络 。",
        options = listOf(
            "Zhèjiā jiǔdiàn wèi zhùkè tígōng miǎnfèi zǎocān hé wǎngluò .\n这家 酒店 为 住客 提供 免费 早餐 和 网络 。",
            "Zhèzuò jīchǎng měitiān dōuyǒu guójì hángbān qǐfēi jiàngluò .\n这座 机场 每天 都有 国际 航班 起飞 降落 。",
            "Zhèwèi jiàoshòu zhèngzài jiàoshì jiǎngjiě gǔdài lìshǐ gùshi .\n这位 教授 正在 教室 讲解 古代 历史 故事 。"
        ),
        audioToSpeak = "这家酒店为住客提供免费早餐和网络。"
    ),

    Exercise(
        id = "u73_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推",
        targetPinyin = "tuī",
        targetTranslation = "mendorong",
        correctAnswer = "mendorong",
        audioToSpeak = "推",
        pictureOptions = listOf(
            PictureOption("u73_s4_p1_opt7_1", "mendorong", "", R.drawable.art_pos_front, true),
            PictureOption("u73_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u73_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u73_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u73_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong",
        sentenceWithBlank = "推 (________)",
        targetHanzi = "推",
        targetPinyin = "tuī",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "推"
    ),

    Exercise(
        id = "u73_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong dorong pintu kaca ini pelan-pelan untuk masuk ke ruangan.",
        targetHanzi = "请 轻轻 推 开 这扇 玻璃门 进入 展厅",
        targetPinyin = "Qǐng qīngqīng tuī kāi zhèshàn bōlimén jìnrù zhǎntīng",
        wordChips = listOf("请:Qǐng", "轻轻:qīngqīng", "推:tuī", "开:kāi", "这扇:zhèshàn", "玻璃门:bōlimén", "进入:jìnrù", "展厅:zhǎntīng"),
        correctAnswer = "请,轻轻,推,开,这扇,玻璃门,进入,展厅",
        audioToSpeak = "请轻轻推开这扇玻璃门进入展厅。"
    ),

    Exercise(
        id = "u73_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s4_p1_m10_1", "提供", "tígōng", "menyediakan"),
            MatchPairItem("u73_s4_p1_m10_2", "推", "tuī", "mendorong"),
            MatchPairItem("u73_s4_p1_m10_3", "展厅", "zhǎntīng", "ruang pameran"),
            MatchPairItem("u73_s4_p1_m10_4", "售后", "shòuhòu", "purnajual")
        )
    )
)

val bab73Stage4Part2Exercises = listOf(
    Exercise(
        id = "u73_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸引",
        targetPinyin = "xīyǐn",
        targetTranslation = "menarik minat",
        correctAnswer = "menarik minat",
        audioToSpeak = "吸引",
        pictureOptions = listOf(
            PictureOption("u73_s4_p2_opt1_1", "menarik minat", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u73_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u73_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u73_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u73_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desain unik gerai ini menarik banyak pengunjung untuk mampir.",
        targetHanzi = "这家 店 独特 的 设计 吸引 了 众多 顾客",
        targetPinyin = "Zhèjiā diàn dútè de shèjì xīyǐn le zhòngduō gùkè",
        wordChips = listOf("这家:Zhèjiā", "店:diàn", "独特:dútè", "的:de", "设计:shèjì", "吸引:xīyǐn", "了:le", "众多:zhòngduō", "顾客:gùkè"),
        correctAnswer = "这家,店,独特,的,设计,吸引,了,众多,顾客",
        audioToSpeak = "这家店独特的设计吸引了众多顾客。"
    ),

    Exercise(
        id = "u73_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s4_p2_m3_1", "吸引", "xīyǐn", "menarik minat"),
            MatchPairItem("u73_s4_p2_m3_2", "小伙子", "xiǎohuǒzi", "pemuda / anak muda"),
            MatchPairItem("u73_s4_p2_m3_3", "独特", "dútè", "unik"),
            MatchPairItem("u73_s4_p2_m3_4", "能干", "nénggàn", "cakap / terampil")
        )
    ),

    Exercise(
        id = "u73_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik minat",
        sentenceWithBlank = "吸引 (________)",
        targetHanzi = "吸引",
        targetPinyin = "xīyǐn",
        correctAnswer = "xiyin",
        keyboardKeys = listOf("x", "i", "y", "n", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "吸引"
    ),

    Exercise(
        id = "u73_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemuda yang baru masuk tim pemasaran ini sungguh rajin dan cakap.",
        targetHanzi = "市场部 新来 的 这位 小伙子 既 勤快 又 能干",
        targetPinyin = "Shìchǎngbù xīnlái de zhèwèi xiǎohuǒzi jì qínkuài yòu nénggàn",
        wordChips = listOf("市场部:Shìchǎngbù", "新来:xīnlái", "的:de", "这位:zhèwèi", "小伙子:xiǎohuǒzi", "既:jì", "勤快:qínkuài", "又:yòu", "能干:nénggàn"),
        correctAnswer = "市场部,新来,的,这位,小伙子,既,勤快,又,能干",
        illustrationRes = 0,
        audioToSpeak = "市场部新来的这位小伙子既勤快又能干。"
    ),

    Exercise(
        id = "u73_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 有 干劲 的 小伙子 充满 信心 地 创业 。",
        targetPinyin = "Zhège yǒu gànjìn de xiǎohuǒzi chōngmǎn xìnxīn de chuàngyè .",
        targetTranslation = "Pemuda bersemangat itu merintis bisnis ekspor dengan penuh keyakinan.",
        correctAnswer = "Zhège yǒu gànjìn de xiǎohuǒzi chōngmǎn xìnxīn de chuàngyè .\n这个 有 干劲 的 小伙子 充满 信心 地 创业 。",
        options = listOf(
            "Zhège yǒu gànjìn de xiǎohuǒzi chōngmǎn xìnxīn de chuàngyè .\n这个 有 干劲 的 小伙子 充满 信心 地 创业 。",
            "Zhèwèi ài dúshū de yéye dàizhe yǎnjìng kàn bàozhǐ .\n这位 爱 读书 的 爷爷 戴着 眼镜 看 报纸 。",
            "Nàzhī bái yánsè de xiǎomāo pāzài chuāngtái shài tàiyáng .\n那只 白 颜色 的 小猫 趴在 窗台 晒 太阳 。"
        ),
        audioToSpeak = "这个有干劲的小伙子充满信心地创业。"
    ),

    Exercise(
        id = "u73_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小伙子",
        targetPinyin = "xiǎohuǒzi",
        targetTranslation = "pemuda / anak muda",
        correctAnswer = "pemuda / anak muda",
        audioToSpeak = "小伙子",
        pictureOptions = listOf(
            PictureOption("u73_s4_p2_opt7_1", "pemuda / anak muda", "", R.drawable.art_person_single, true),
            PictureOption("u73_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u73_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u73_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u73_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemuda / anak muda",
        sentenceWithBlank = "小伙子 (________)",
        targetHanzi = "小伙子",
        targetPinyin = "xiǎohuǒzi",
        correctAnswer = "xiaohuozi",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "u", "z", "e", "b", "d", "g", "j"),
        audioToSpeak = "小伙子"
    ),

    Exercise(
        id = "u73_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Promosi akhir tahun ini berhasil menarik ribuan pembeli baru.",
        targetHanzi = "这次 年底 促销 活动 吸引 了 许多 新 买家",
        targetPinyin = "Zhècì niándǐ cùxiāo huódòng xīyǐn le xǔduō xīn mǎijiā",
        wordChips = listOf("这次:Zhècì", "年底:niándǐ", "促销:cùxiāo", "活动:huódòng", "吸引:xīyǐn", "了:le", "许多:xǔduō", "新:xīn", "买家:mǎijiā"),
        correctAnswer = "这次,年底,促销,活动,吸引,了,许多,新,买家",
        audioToSpeak = "这次年底促销活动吸引了许多新买家。"
    ),

    Exercise(
        id = "u73_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s4_p2_m10_1", "提供", "tígōng", "menyediakan"),
            MatchPairItem("u73_s4_p2_m10_2", "推", "tuī", "mendorong"),
            MatchPairItem("u73_s4_p2_m10_3", "吸引", "xīyǐn", "menarik minat"),
            MatchPairItem("u73_s4_p2_m10_4", "小伙子", "xiǎohuǒzi", "pemuda")
        )
    )
)
