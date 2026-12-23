package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage5Part1Exercises = listOf(
    Exercise(
        id = "u149_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原有",
        targetPinyin = "yuányǒu",
        targetTranslation = "sudah ada semula",
        correctAnswer = "sudah ada semula",
        audioToSpeak = "原有",
        pictureOptions = listOf(
            PictureOption("u149_s5_p1_opt1_1", "sudah ada semula", "", R.drawable.art_edu_school, true),
            PictureOption("u149_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u149_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menambah fitur baru di atas dasar sistem yang sudah ada semula.",
        targetHanzi = "我们 在 原有 系统 基础 上 新增 功能 。",
        targetPinyin = "Wǒmen zài yuányǒu xìtǒng jīchǔ shàng xīnzēng gōngnéng .",
        wordChips = listOf("我们:Wǒmen", "在:zài", "原有:yuányǒu", "系统:xìtǒng", "基础:jīchǔ", "上:shàng", "新增:xīnzēng", "功能:gōngnéng", "。:."),
        correctAnswer = "我们,在,原有,系统,基础,上,新增,功能,。",
        audioToSpeak = "我们在原有系统基础上新增功能。"
    ),

    Exercise(
        id = "u149_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s5_p1_m3_1", "原有", "yuányǒu", "sudah ada semula"),
            MatchPairItem("u149_s5_p1_m3_2", "原则", "yuánzé", "prinsip / asas"),
            MatchPairItem("u149_s5_p1_m3_3", "糟糕", "zāogāo", "buruk / kacau"),
            MatchPairItem("u149_s5_p1_m3_4", "证据", "zhèngjù", "bukti")
        )
    ),

    Exercise(
        id = "u149_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah ada semula",
        sentenceWithBlank = "原有 (________)",
        targetHanzi = "原有",
        targetPinyin = "yuányǒu",
        correctAnswer = "yuanyou",
        keyboardKeys = listOf("y", "u", "a", "n", "o", "z", "e", "g", "h", "j", "i", "s"),
        audioToSpeak = "原有"
    ),

    Exercise(
        id = "u149_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kejujuran dan keadilan adalah prinsip dasar yang harus selalu kita pegang.",
        targetHanzi = "诚实 守信 是 我们 做人 的 基本 原则 。",
        targetPinyin = "Chéngshí shǒuxìn shì wǒmen zuòrén de jīběn yuánzé .",
        wordChips = listOf("诚实:Chéngshí", "守信:shǒuxìn", "是:shì", "我们:wǒmen", "做人:zuòrén", "的:de", "基本:jīběn", "原则:yuánzé", "。:."),
        correctAnswer = "诚实,守信,是,我们,做人,的,基本,原则,。",
        illustrationRes = 0,
        audioToSpeak = "诚实守信是我们做人的基本原则。"
    ),

    Exercise(
        id = "u149_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 方案 保留 了 原有 设计 的 全部 优点 。",
        targetPinyin = "Xīn fāng'àn bǎoliú le yuányǒu shèjì de quánbù yōudiǎn .",
        targetTranslation = "Rencana baru mempertahankan seluruh keunggulan dari desain yang sudah ada semula.",
        correctAnswer = "Xīn fāng'àn bǎoliú le yuányǒu shèjì de quánbù yōudiǎn .\n新 方案 保留 了 原有 设计 的 全部 优点 。",
        options = listOf(
            "Xīn fāng'àn bǎoliú le yuányǒu shèjì de quánbù yōudiǎn .\n新 方案 保留 了 原有 设计 的 全部 优点 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "新方案保留了原有设计的全部优点。"
    ),

    Exercise(
        id = "u149_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原则",
        targetPinyin = "yuánzé",
        targetTranslation = "prinsip / asas",
        correctAnswer = "prinsip / asas",
        audioToSpeak = "原则",
        pictureOptions = listOf(
            PictureOption("u149_s5_p1_opt7_1", "prinsip / asas", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u149_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u149_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s5_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u149_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prinsip / asas",
        sentenceWithBlank = "原则 (________)",
        targetHanzi = "原则",
        targetPinyin = "yuánzé",
        correctAnswer = "yuanze",
        keyboardKeys = listOf("y", "u", "a", "n", "z", "e", "o", "g", "h", "j", "i", "s"),
        audioToSpeak = "原则"
    ),

    Exercise(
        id = "u149_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam perkara prinsip, kita harus bersikap tegas dan tidak mudah berkompromi.",
        targetHanzi = "在 原则 问题 上 必须 坚持 立场 。",
        targetPinyin = "Zài yuánzé wèntí shàng bìxū jiānchí lìchǎng .",
        wordChips = listOf("在:Zài", "原则:yuánzé", "问题:wèntí", "上:shàng", "必须:bìxū", "坚持:jiānchí", "立场:lìchǎng", "。:."),
        correctAnswer = "在,原则,问题,上,必须,坚持,立场,。",
        audioToSpeak = "在原则问题上必须坚持立场。"
    ),

    Exercise(
        id = "u149_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "遵循 公平 公正 的 原则 是 科学 评审 的 前提 。",
        targetPinyin = "Zūnxún gōngpíng gōngzhèng de yuánzé shì kēxué píngshěn de qiántí .",
        targetTranslation = "Mematuhi prinsip adil dan objektif adalah prasyarat penilaian ilmiah.",
        correctAnswer = "Zūnxún gōngpíng gōngzhèng de yuánzé shì kēxué píngshěn de qiántí .\n遵循 公平 公正 的 原则 是 科学 评审 的 前提 。",
        options = listOf(
            "Zūnxún gōngpíng gōngzhèng de yuánzé shì kēxué píngshěn de qiántí .\n遵循 公平 公正 的 原则 是 科学 评审 的 前提 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "遵循公平公正的原则是科学评审的前提。"
    )
)

val bab149Stage5Part2Exercises = listOf(
    Exercise(
        id = "u149_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糟糕",
        targetPinyin = "zāogāo",
        targetTranslation = "buruk / kacau",
        correctAnswer = "buruk / kacau",
        audioToSpeak = "糟糕",
        pictureOptions = listOf(
            PictureOption("u149_s5_p2_opt1_1", "buruk / kacau", "", R.drawable.art_mod_wrong, true),
            PictureOption("u149_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u149_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u149_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waduh, saya lupa membawa kartu identitas saat tiba di ruang ujian!",
        targetHanzi = "糟糕 ， 我 到 考场 才 发现 忘 带 证件 ！",
        targetPinyin = "Zāogāo , wǒ dào kǎochǎng cái fāxiàn wàng dài zhèngjiàn !",
        wordChips = listOf("糟糕:Zāogāo", "，:,", "我:wǒ", "到:dào", "考场:kǎochǎng", "才:cái", "发现:fāxiàn", "忘:wàng", "带:dài", "证件:zhèngjiàn", "！:!"),
        correctAnswer = "糟糕,，,我,到,考场,才,发现,忘,带,证件,！",
        audioToSpeak = "糟糕，我到考场才发现忘带证件！"
    ),

    Exercise(
        id = "u149_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s5_p2_m3_1", "糟糕", "zāogāo", "buruk / kacau"),
            MatchPairItem("u149_s5_p2_m3_2", "证据", "zhèngjù", "bukti"),
            MatchPairItem("u149_s5_p2_m3_3", "原有", "yuányǒu", "sudah ada semula"),
            MatchPairItem("u149_s5_p2_m3_4", "原则", "yuánzé", "prinsip / asas")
        )
    ),

    Exercise(
        id = "u149_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buruk / kacau",
        sentenceWithBlank = "糟糕 (________)",
        targetHanzi = "糟糕",
        targetPinyin = "zāogāo",
        correctAnswer = "zaogao",
        keyboardKeys = listOf("z", "a", "o", "g", "h", "e", "n", "j", "u", "y", "i", "s"),
        audioToSpeak = "糟糕"
    ),

    Exercise(
        id = "u149_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap argumen ilmiah wajib didukung oleh bukti objektif yang dapat diverifikasi.",
        targetHanzi = "科学 论点 必须 有 充分 的 事实 证据 。",
        targetPinyin = "Kēxué lùndiǎn bìxū yǒu chōngfèn de shìshí zhèngjù .",
        wordChips = listOf("科学:Kēxué", "论点:lùndiǎn", "必须:bìxū", "有:yǒu", "充分:chōngfèn", "的:de", "事实:shìshí", "证据:zhèngjù", "。:."),
        correctAnswer = "科学,论点,必须,有,充分,的,事实,证据,。",
        illustrationRes = 0,
        audioToSpeak = "科学论点必须有充分的事实证据。"
    ),

    Exercise(
        id = "u149_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哪怕 遇到 最 糟糕 的 情况 ， 也 要 保持 冷静 思考 。",
        targetPinyin = "Nǎpà yùdào zuì zāogāo de qíngkuàng , yě yào bǎochí lěngjìng sīkǎo .",
        targetTranslation = "Sekalipun menghadapi situasi terburuk, tetaplah menjaga ketenangan berpikir.",
        correctAnswer = "Nǎpà yùdào zuì zāogāo de qíngkuàng , yě yào bǎochí lěngjìng sīkǎo .\n哪怕 遇到 最 糟糕 的 情况 ， 也 要 保持 冷静 思考 。",
        options = listOf(
            "Nǎpà yùdào zuì zāogāo de qíngkuàng , yě yào bǎochí lěngjìng sīkǎo .\n哪怕 遇到 最 糟糕 的 情况 ， 也 要 保持 冷静 思考 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "哪怕遇到最糟糕的情况，也要保持冷静思考。"
    ),

    Exercise(
        id = "u149_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证据",
        targetPinyin = "zhèngjù",
        targetTranslation = "bukti",
        correctAnswer = "bukti",
        audioToSpeak = "证据",
        pictureOptions = listOf(
            PictureOption("u149_s5_p2_opt7_1", "bukti", "", R.drawable.art_work_clipboard, true),
            PictureOption("u149_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u149_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u149_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bukti",
        sentenceWithBlank = "证据 (________)",
        targetHanzi = "证据",
        targetPinyin = "zhèngjù",
        correctAnswer = "zhengju",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "j", "u", "a", "o", "y", "i", "s"),
        audioToSpeak = "证据"
    ),

    Exercise(
        id = "u149_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim peneliti menemukan bukti arkeologis penting yang mendukung hipotesis tersebut.",
        targetHanzi = "研究 团队 找到 了 支持 假设 的 关键 证据 。",
        targetPinyin = "Yánjiū tuánduì zhǎodào le zhīchí jiǎshè de guānjiàn zhèngjù .",
        wordChips = listOf("研究:Yánjiū", "团队:tuánduì", "找到:zhǎodào", "了:le", "支持:zhīchí", "假设:jiǎshè", "的:de", "关键:guānjiàn", "证据:zhèngjù", "。:."),
        correctAnswer = "研究,团队,找到,了,支持,假设,的,关键,证据,。",
        audioToSpeak = "研究团队找到了支持假设的关键证据。"
    ),

    Exercise(
        id = "u149_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "凭 扎实 的 证据 与 严密 的 逻辑 才能 得出 可靠 结论 。",
        targetPinyin = "Píng zhāshi de zhèngjù yǔ yánmì de luójí cáinéng déchū kěkào jiélùn .",
        targetTranslation = "Berbekal bukti kokoh dan logika ketat barulah dapat ditarik kesimpulan yang andal.",
        correctAnswer = "Píng zhāshi de zhèngjù yǔ yánmì de luójí cáinéng déchū kěkào jiélùn .\n凭 扎实 的 证据 与 严密 的 逻辑 才能 得出 可靠 结论 。",
        options = listOf(
            "Píng zhāshi de zhèngjù yǔ yánmì de luójí cáinéng déchū kěkào jiélùn .\n凭 扎实 的 证据 与 严密 的 逻辑 才能 得出 可靠 结论 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "凭扎实的证据与严密的逻辑才能得出可靠结论。"
    )
)
