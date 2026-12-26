package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage3Part1Exercises = listOf(
    Exercise(
        id = "u164_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实施",
        targetPinyin = "shíshī",
        targetTranslation = "melaksanakan / menerapkan",
        correctAnswer = "melaksanakan / menerapkan",
        audioToSpeak = "实施",
        pictureOptions = listOf(
            PictureOption("u164_s3_p1_opt1_1", "melaksanakan / menerapkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u164_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u164_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u164_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u164_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实现",
        targetPinyin = "shíxiàn",
        targetTranslation = "mewujudkan",
        correctAnswer = "mewujudkan",
        audioToSpeak = "实现",
        pictureOptions = listOf(
            PictureOption("u164_s3_p1_opt2_1", "mewujudkan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u164_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u164_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u164_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u164_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s3_p1_m3_1", "实施", "shíshī", "melaksanakan / menerapkan"),
            MatchPairItem("u164_s3_p1_m3_2", "实现", "shíxiàn", "mewujudkan"),
            MatchPairItem("u164_s3_p1_m3_3", "实行", "shíxíng", "memberlakukan"),
            MatchPairItem("u164_s3_p1_m3_4", "现实", "xiànshí", "kenyataan / realistis")
        )
    ),

    Exercise(
        id = "u164_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melaksanakan / menerapkan",
        sentenceWithBlank = "实施 (________)",
        targetHanzi = "实施",
        targetPinyin = "shíshī",
        correctAnswer = "shishi",
        keyboardKeys = listOf("s", "h", "i", "x", "a", "n", "g", "e", "o", "u", "d", "t"),
        audioToSpeak = "实施"
    ),

    Exercise(
        id = "u164_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewujudkan",
        sentenceWithBlank = "实现 (________)",
        targetHanzi = "实现",
        targetPinyin = "shíxiàn",
        correctAnswer = "shixian",
        keyboardKeys = listOf("s", "h", "i", "x", "a", "n", "g", "e", "o", "u", "d", "t"),
        audioToSpeak = "实现"
    ),

    Exercise(
        id = "u164_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 绿色 节能 方案 将 从 下 个 月 起 正式 实施 。",
        targetPinyin = "Zhè xiàng lǜsè jiénéng fāng'àn jiāng cóng xià ge yuè qǐ zhèngshì shíshī .",
        targetTranslation = "Program hemat energi hijau ini akan resmi dilaksanakan mulai bulan depan.",
        correctAnswer = "Zhè xiàng lǜsè jiénéng fāng'àn jiāng cóng xià ge yuè qǐ zhèngshì shíshī .\n这 项 绿色 节能 方案 将 从 下 个 月 起 正式 实施 。",
        options = listOf(
            "Zhè xiàng lǜsè jiénéng fāng'àn jiāng cóng xià ge yuè qǐ zhèngshì shíshī .\n这 项 绿色 节能 方案 将 从 下 个 月 起 正式 实施 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "这项绿色节能方案将从下个月起正式实施。"
    ),

    Exercise(
        id = "u164_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 脚踏实地 努力 奋斗 ， 梦想 终将 得以 实现 。",
        targetPinyin = "Zhǐyào jiǎotàshídì nǔlì fèndòu , mèngxiǎng zhōngjiāng déyǐ shíxiàn .",
        targetTranslation = "Asalkan berjuang gigih dan membumi, impian pada akhirnya akan terwujud.",
        correctAnswer = "Zhǐyào jiǎotàshídì nǔlì fèndòu , mèngxiǎng zhōngjiāng déyǐ shíxiàn .\n只要 脚踏实地 努力 奋斗 ， 梦想 终将 得以 实现 。",
        options = listOf(
            "Zhǐyào jiǎotàshídì nǔlì fèndòu , mèngxiǎng zhōngjiāng déyǐ shíxiàn .\n只要 脚踏实地 努力 奋斗 ， 梦想 终将 得以 实现 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "只要脚踏实地努力奋斗，梦想终将得以实现。"
    ),

    Exercise(
        id = "u164_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rencana pengembangan pendidikan ini telah mulai dilaksanakan secara bertahap.",
        targetHanzi = "教育 改革 计划 已经 开始 分步 实施 。",
        targetPinyin = "Jiàoyù gǎigé jìhuà yǐjīng kāishǐ fēnbù shíshī .",
        wordChips = listOf("教育:Jiàoyù", "改革:gǎigé", "计划:jìhuà", "已经:yǐjīng", "开始:kāishǐ", "分步:fēnbù", "实施:shíshī", "。:."),
        correctAnswer = "教育,改革,计划,已经,开始,分步,实施,。",
        illustrationRes = 0,
        audioToSpeak = "教育改革计划已经开始分步实施。"
    ),

    Exercise(
        id = "u164_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah persiapan matang, tim mulai menerapkan langkah kerja tahap pertama.",
        targetHanzi = "团队 顺利 实施 了 第一 阶段 计划 。",
        targetPinyin = "Tuánduì shùnlì shíshī le dìyī jiēduàn jìhuà .",
        wordChips = listOf("团队:Tuánduì", "顺利:shùnlì", "实施:shíshī", "了:le", "第一:dìyī", "阶段:jiēduàn", "计划:jìhuà", "。:."),
        correctAnswer = "团队,顺利,实施,了,第一,阶段,计划,。",
        audioToSpeak = "团队顺利实施了第一阶段计划。"
    ),

    Exercise(
        id = "u164_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pabrik cerdas ini telah mewujudkan otomatisasi penuh pada jalur produksinya.",
        targetHanzi = "这 座 工厂 已 实现 生产 全面 自动化 。",
        targetPinyin = "Zhè zuò gōngchǎng yǐ shíxiàn shēngchǎn quánmiàn zìdònghuà .",
        wordChips = listOf("这:Zhè", "座:zuò", "工厂:gōngchǎng", "已:yǐ", "实现:shíxiàn", "生产:shēngchǎn", "全面:quánmiàn", "自动化:zìdònghuà", "。:."),
        correctAnswer = "这,座,工厂,已,实现,生产,全面,自动化,。",
        audioToSpeak = "这座工厂已实现生产全面自动化。"
    )
)

val bab164Stage3Part2Exercises = listOf(
    Exercise(
        id = "u164_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实行",
        targetPinyin = "shíxíng",
        targetTranslation = "memberlakukan",
        correctAnswer = "memberlakukan",
        audioToSpeak = "实行",
        pictureOptions = listOf(
            PictureOption("u164_s3_p2_opt1_1", "memberlakukan", "", R.drawable.art_work_office, true),
            PictureOption("u164_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u164_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u164_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u164_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现实",
        targetPinyin = "xiànshí",
        targetTranslation = "kenyataan / realistis",
        correctAnswer = "kenyataan / realistis",
        audioToSpeak = "现实",
        pictureOptions = listOf(
            PictureOption("u164_s3_p2_opt2_1", "kenyataan / realistis", "", R.drawable.art_log_question, true),
            PictureOption("u164_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u164_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u164_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u164_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s3_p2_m3_1", "实行", "shíxíng", "memberlakukan"),
            MatchPairItem("u164_s3_p2_m3_2", "现实", "xiànshí", "kenyataan / realistis"),
            MatchPairItem("u164_s3_p2_m3_3", "实施", "shíshī", "melaksanakan / menerapkan"),
            MatchPairItem("u164_s3_p2_m3_4", "实现", "shíxiàn", "mewujudkan")
        )
    ),

    Exercise(
        id = "u164_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberlakukan",
        sentenceWithBlank = "实行 (________)",
        targetHanzi = "实行",
        targetPinyin = "shíxíng",
        correctAnswer = "shixing",
        keyboardKeys = listOf("s", "h", "i", "x", "n", "g", "a", "e", "o", "u", "d", "t"),
        audioToSpeak = "实行"
    ),

    Exercise(
        id = "u164_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kenyataan / realistis",
        sentenceWithBlank = "现实 (________)",
        targetHanzi = "现实",
        targetPinyin = "xiànshí",
        correctAnswer = "xianshi",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "g", "e", "o", "u", "d", "t"),
        audioToSpeak = "现实"
    ),

    Exercise(
        id = "u164_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 从 今年 起 实行 弹性 上下班 工作 制度 。",
        targetPinyin = "Gōngsī cóng jīnnián qǐ shíxíng tánxìng shàngxiàbān gōngzuò zhìdù .",
        targetTranslation = "Mulai tahun ini perusahaan memberlakukan sistem jam kerja fleksibel.",
        correctAnswer = "Gōngsī cóng jīnnián qǐ shíxíng tánxìng shàngxiàbān gōngzuò zhìdù .\n公司 从 今年 起 实行 弹性 上下班 工作 制度 。",
        options = listOf(
            "Gōngsī cóng jīnnián qǐ shíxíng tánxìng shàngxiàbān gōngzuò zhìdù .\n公司 从 今年 起 实行 弹性 上下班 工作 制度 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "公司从今年起实行弹性上下班工作制度。"
    ),

    Exercise(
        id = "u164_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "制定 目标 时 既 要 有 理想 ， 也 要 立足 现实 。",
        targetPinyin = "Zhìdìng mùbiāo shí jì yào yǒu lǐxiǎng , yě yào lìzú xiànshí .",
        targetTranslation = "Saat menetapkan target selain harus punya cita-cita, juga harus berpijak pada kenyataan.",
        correctAnswer = "Zhìdìng mùbiāo shí jì yào yǒu lǐxiǎng , yě yào lìzú xiànshí .\n制定 目标 时 既 要 有 理想 ， 也 要 立足 现实 。",
        options = listOf(
            "Zhìdìng mùbiāo shí jì yào yǒu lǐxiǎng , yě yào lìzú xiànshí .\n制定 目标 时 既 要 有 理想 ， 也 要 立足 现实 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "制定目标时既要有理想，也要立足现实。"
    ),

    Exercise(
        id = "u164_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taman kota ini memberlakukan kebijakan masuk gratis bagi semua warga.",
        targetHanzi = "公园 对 全体 市民 实行 免费 开放 。",
        targetPinyin = "Gōngyuán duì quántǐ shìmín shíxíng miǎnfèi kāifàng .",
        wordChips = listOf("公园:Gōngyuán", "对:duì", "全体:quántǐ", "市民:shìmín", "实行:shíxíng", "免费:miǎnfèi", "开放:kāifàng", "。:."),
        correctAnswer = "公园,对,全体,市民,实行,免费,开放,。",
        illustrationRes = 0,
        audioToSpeak = "公园对全体市民实行免费开放。"
    ),

    Exercise(
        id = "u164_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perpustakaan kini memberlakukan layanan peminjaman buku daring yang praktis.",
        targetHanzi = "图书馆 实行 了 便捷 的 在线 借阅 制度 。",
        targetPinyin = "Túshūguǎn shíxíng le biànjié de zàixiàn jièyuè zhìdù .",
        wordChips = listOf("图书馆:Túshūguǎn", "实行:shíxíng", "了:le", "便捷:biànjié", "的:de", "在线:zàixiàn", "借阅:jièyuè", "制度:zhìdù", "。:."),
        correctAnswer = "图书馆,实行,了,便捷,的,在线,借阅,制度,。",
        audioToSpeak = "图书馆实行了便捷的在线借阅制度。"
    ),

    Exercise(
        id = "u164_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menghadapi persoalan nyata dengan sikap tenang dan objektif.",
        targetHanzi = "我们 要 冷静 面对 现实 中 的 问题 。",
        targetPinyin = "Wǒmen yào lěngjìng miànduì xiànshí zhōng de wèntí .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "冷静:lěngjìng", "面对:miànduì", "现实:xiànshí", "中:zhōng", "的:de", "问题:wèntí", "。:."),
        correctAnswer = "我们,要,冷静,面对,现实,中,的,问题,。",
        audioToSpeak = "我们要冷静面对现实中的问题。"
    )
)
