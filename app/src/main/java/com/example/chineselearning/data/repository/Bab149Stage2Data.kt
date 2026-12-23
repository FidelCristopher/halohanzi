package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage2Part1Exercises = listOf(
    Exercise(
        id = "u149_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分离",
        targetPinyin = "fēnlí",
        targetTranslation = "memisahkan / terpisah",
        correctAnswer = "memisahkan / terpisah",
        audioToSpeak = "分离",
        pictureOptions = listOf(
            PictureOption("u149_s2_p1_opt1_1", "memisahkan / terpisah", "", R.drawable.art_pos_out, true),
            PictureOption("u149_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s2_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u149_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemilahan sampah memisahkan sampah organik dari bahan yang dapat didaur ulang.",
        targetHanzi = "垃圾 分类 把 可回收 物 有效 分离 。",
        targetPinyin = "Lājī fēnlèi bǎ kěhuíshōu wù yǒuxiào fēnlí .",
        wordChips = listOf("垃圾:Lājī", "分类:fēnlèi", "把:bǎ", "可回收:kěhuíshōu", "物:wù", "有效:yǒuxiào", "分离:fēnlí", "。:."),
        correctAnswer = "垃圾,分类,把,可回收,物,有效,分离,。",
        audioToSpeak = "垃圾分类把可回收物有效分离。"
    ),

    Exercise(
        id = "u149_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s2_p1_m3_1", "分离", "fēnlí", "memisahkan / terpisah"),
            MatchPairItem("u149_s2_p1_m3_2", "分析", "fēnxī", "menganalisis"),
            MatchPairItem("u149_s2_p1_m3_3", "概括", "gàikuò", "meringkas / merangkum"),
            MatchPairItem("u149_s2_p1_m3_4", "概念", "gàiniàn", "konsep / pengertian")
        )
    ),

    Exercise(
        id = "u149_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memisahkan / terpisah",
        sentenceWithBlank = "分离 (________)",
        targetHanzi = "分离",
        targetPinyin = "fēnlí",
        correctAnswer = "fenli",
        keyboardKeys = listOf("f", "e", "n", "l", "i", "x", "g", "a", "k", "u", "o", "t"),
        audioToSpeak = "分离"
    ),

    Exercise(
        id = "u149_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita perlu menganalisis penyebab masalah secara objektif sebelum mengambil tindakan.",
        targetHanzi = "我们 应当 客观 分析 问题 产生 的 原因 。",
        targetPinyin = "Wǒmen yīngdāng kèguān fēnxī wèntí chǎnshēng de yuányīn .",
        wordChips = listOf("我们:Wǒmen", "应当:yīngdāng", "客观:kèguān", "分析:fēnxī", "问题:wèntí", "产生:chǎnshēng", "的:de", "原因:yuányīn", "。:."),
        correctAnswer = "我们,应当,客观,分析,问题,产生,的,原因,。",
        illustrationRes = 0,
        audioToSpeak = "我们应当客观分析问题产生的原因。"
    ),

    Exercise(
        id = "u149_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "理论 与 实践 彼此 关联 ， 不 能 轻易 分离 。",
        targetPinyin = "Lǐlùn yǔ shíjiàn bǐcǐ guānlián , bù néng qīngyì fēnlí .",
        targetTranslation = "Teori dan praktik saling berkaitan erat dan tidak dapat dipisahkan begitu saja.",
        correctAnswer = "Lǐlùn yǔ shíjiàn bǐcǐ guānlián , bù néng qīngyì fēnlí .\n理论 与 实践 彼此 关联 ， 不 能 轻易 分离 。",
        options = listOf(
            "Lǐlùn yǔ shíjiàn bǐcǐ guānlián , bù néng qīngyì fēnlí .\n理论 与 实践 彼此 关联 ， 不 能 轻易 分离 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "理论与实践彼此关联，不能轻易分离。"
    ),

    Exercise(
        id = "u149_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分析",
        targetPinyin = "fēnxī",
        targetTranslation = "menganalisis",
        correctAnswer = "menganalisis",
        audioToSpeak = "分析",
        pictureOptions = listOf(
            PictureOption("u149_s2_p1_opt7_1", "menganalisis", "", R.drawable.art_work_clipboard, true),
            PictureOption("u149_s2_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u149_s2_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s2_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u149_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menganalisis",
        sentenceWithBlank = "分析 (________)",
        targetHanzi = "分析",
        targetPinyin = "fēnxī",
        correctAnswer = "fenxi",
        keyboardKeys = listOf("f", "e", "n", "x", "i", "l", "g", "a", "k", "u", "o", "t"),
        audioToSpeak = "分析"
    ),

    Exercise(
        id = "u149_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan analisis data ini membantu perusahaan menyusun strategi baru.",
        targetHanzi = "这 份 数据 分析 报告 非常 实用 。",
        targetPinyin = "Zhè fèn shùjù fēnxī bàogào fēicháng shíyòng .",
        wordChips = listOf("这:Zhè", "份:fèn", "数据:shùjù", "分析:fēnxī", "报告:bàogào", "非常:fēicháng", "实用:shíyòng", "。:."),
        correctAnswer = "这,份,数据,分析,报告,非常,实用,。",
        audioToSpeak = "这份数据分析报告非常实用。"
    ),

    Exercise(
        id = "u149_s2_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 细致 分析 ， 我们 发现 了 隐藏 在 数据 中 的 趋势 。",
        targetPinyin = "Jīngguò xìzhì fēnxī , wǒmen fāxiàn le yǐncáng zài shùjù zhōng de qūshì .",
        targetTranslation = "Setelah analisis saksama, kami menemukan tren yang tersembunyi di dalam data.",
        correctAnswer = "Jīngguò xìzhì fēnxī , wǒmen fāxiàn le yǐncáng zài shùjù zhōng de qūshì .\n经过 细致 分析 ， 我们 发现 了 隐藏 在 数据 中 的 趋势 。",
        options = listOf(
            "Jīngguò xìzhì fēnxī , wǒmen fāxiàn le yǐncáng zài shùjù zhōng de qūshì .\n经过 细致 分析 ， 我们 发现 了 隐藏 在 数据 中 的 趋势 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经过细致分析，我们发现了隐藏在数据中的趋势。"
    )
)

val bab149Stage2Part2Exercises = listOf(
    Exercise(
        id = "u149_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "概括",
        targetPinyin = "gàikuò",
        targetTranslation = "meringkas / merangkum",
        correctAnswer = "meringkas / merangkum",
        audioToSpeak = "概括",
        pictureOptions = listOf(
            PictureOption("u149_s2_p2_opt1_1", "meringkas / merangkum", "", R.drawable.art_edu_notebook, true),
            PictureOption("u149_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u149_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s2_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u149_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong rangkum gagasan pokok bacaan panjang ini dalam satu kalimat singkat.",
        targetHanzi = "请 用 一 句 话 概括 全文 主旨 。",
        targetPinyin = "Qǐng yòng yí jù huà gàikuò quánwén zhǔzhǐ .",
        wordChips = listOf("请:Qǐng", "用:yòng", "一:yí", "句:jù", "话:huà", "概括:gàikuò", "全文:quánwén", "主旨:zhǔzhǐ", "。:."),
        correctAnswer = "请,用,一,句,话,概括,全文,主旨,。",
        audioToSpeak = "请用一句话概括全文主旨。"
    ),

    Exercise(
        id = "u149_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s2_p2_m3_1", "概括", "gàikuò", "meringkas / merangkum"),
            MatchPairItem("u149_s2_p2_m3_2", "概念", "gàiniàn", "konsep / pengertian"),
            MatchPairItem("u149_s2_p2_m3_3", "分离", "fēnlí", "memisahkan"),
            MatchPairItem("u149_s2_p2_m3_4", "分析", "fēnxī", "menganalisis")
        )
    ),

    Exercise(
        id = "u149_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meringkas / merangkum",
        sentenceWithBlank = "概括 (________)",
        targetHanzi = "概括",
        targetPinyin = "gàikuò",
        correctAnswer = "gaikuo",
        keyboardKeys = listOf("g", "a", "i", "k", "u", "o", "n", "f", "e", "l", "x", "t"),
        audioToSpeak = "概括"
    ),

    Exercise(
        id = "u149_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menguasai konsep dasar fisika mempermudah kita memahami soal tingkat lanjut.",
        targetHanzi = "掌握 基本 概念 有助于 理解 复杂 问题 。",
        targetPinyin = "Zhǎngwò jīběn gàiniàn yǒuzhùyú lǐjiě fùzá wèntí .",
        wordChips = listOf("掌握:Zhǎngwò", "基本:jīběn", "概念:gàiniàn", "有助于:yǒuzhùyú", "理解:lǐjiě", "复杂:fùzá", "问题:wèntí", "。:."),
        correctAnswer = "掌握,基本,概念,有助于,理解,复杂,问题,。",
        illustrationRes = 0,
        audioToSpeak = "掌握基本概念有助于理解复杂问题。"
    ),

    Exercise(
        id = "u149_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 发言 简明 扼要 ， 准确 概括 了 会议 核心 。",
        targetPinyin = "Tā de fāyán jiǎnmíng èyào , zhǔnquè gàikuò le huìyì héxīn .",
        targetTranslation = "Paparannya ringkas dan padat, merangkum inti rapat secara tepat.",
        correctAnswer = "Tā de fāyán jiǎnmíng èyào , zhǔnquè gàikuò le huìyì héxīn .\n她 的 发言 简明 扼要 ， 准确 概括 了 会议 核心 。",
        options = listOf(
            "Tā de fāyán jiǎnmíng èyào , zhǔnquè gàikuò le huìyì héxīn .\n她 的 发言 简明 扼要 ， 准确 概括 了 会议 核心 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "她的发言简明扼要，准确概括了会议核心。"
    ),

    Exercise(
        id = "u149_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "概念",
        targetPinyin = "gàiniàn",
        targetTranslation = "konsep / pengertian",
        correctAnswer = "konsep / pengertian",
        audioToSpeak = "概念",
        pictureOptions = listOf(
            PictureOption("u149_s2_p2_opt7_1", "konsep / pengertian", "", R.drawable.art_edu_study, true),
            PictureOption("u149_s2_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u149_s2_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s2_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u149_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsep / pengertian",
        sentenceWithBlank = "概念 (________)",
        targetHanzi = "概念",
        targetPinyin = "gàiniàn",
        correctAnswer = "gainian",
        keyboardKeys = listOf("g", "a", "i", "n", "k", "u", "o", "f", "e", "l", "x", "t"),
        audioToSpeak = "概念"
    ),

    Exercise(
        id = "u149_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Profesor menjelaskan konsep abstrak itu menggunakan contoh kehidupan sehari-hari.",
        targetHanzi = "教授 用 实例 解释 这 个 抽象 概念 。",
        targetPinyin = "Jiàoshòu yòng shílì jiěshì zhè ge chōuxiàng gàiniàn .",
        wordChips = listOf("教授:Jiàoshòu", "用:yòng", "实例:shílì", "解释:jiěshì", "这:zhè", "个:ge", "抽象:chōuxiàng", "概念:gàiniàn", "。:."),
        correctAnswer = "教授,用,实例,解释,这,个,抽象,概念,。",
        audioToSpeak = "教授用实例解释这个抽象概念。"
    ),

    Exercise(
        id = "u149_s2_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只有 先 厘清 概念 ， 随后 的 逻辑 分析 才 不会 出错 。",
        targetPinyin = "Zhǐyǒu xiān líqīng gàiniàn , suíhòu de luójí fēnxī cái búhuì chūcuò .",
        targetTranslation = "Hanya jika konsep diperjelas dulu, analisis logika berikutnya tidak akan keliru.",
        correctAnswer = "Zhǐyǒu xiān líqīng gàiniàn , suíhòu de luójí fēnxī cái búhuì chūcuò .\n只有 先 厘清 概念 ， 随后 的 逻辑 分析 才 不会 出错 。",
        options = listOf(
            "Zhǐyǒu xiān líqīng gàiniàn , suíhòu de luójí fēnxī cái búhuì chūcuò .\n只有 先 厘清 概念 ， 随后 的 逻辑 分析 才 不会 出错 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "只有先厘清概念，随后的逻辑分析才不会出错。"
    )
)
