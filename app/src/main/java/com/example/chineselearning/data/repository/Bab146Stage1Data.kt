package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage1Part1Exercises = listOf(
    Exercise(
        id = "u146_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "博物馆",
        targetPinyin = "bówùguǎn",
        targetTranslation = "museum",
        correctAnswer = "museum",
        audioToSpeak = "博物馆",
        pictureOptions = listOf(
            PictureOption("u146_s1_p1_opt1_1", "museum", "", R.drawable.art_edu_school, true),
            PictureOption("u146_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u146_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini kami mengunjungi museum sejarah kampus untuk mengumpulkan bahan riset.",
        targetHanzi = "周末 我们 参观 校园 历史 博物馆 收集 资料 。",
        targetPinyin = "Zhōumò wǒmen cānguān xiàoyuán lìshǐ bówùguǎn shōují zīliào .",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "参观:cānguān", "校园:xiàoyuán", "历史:lìshǐ", "博物馆:bówùguǎn", "收集:shōují", "资料:zīliào", "。:."),
        correctAnswer = "周末,我们,参观,校园,历史,博物馆,收集,资料,。",
        audioToSpeak = "周末我们参观校园历史博物馆收集资料。"
    ),

    Exercise(
        id = "u146_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s1_p1_m3_1", "博物馆", "bówùguǎn", "museum"),
            MatchPairItem("u146_s1_p1_m3_2", "挡", "dǎng", "menghalangi"),
            MatchPairItem("u146_s1_p1_m3_3", "调研", "diàoyán", "riset lapangan"),
            MatchPairItem("u146_s1_p1_m3_4", "工程师", "gōngchéngshī", "insinyur")
        )
    ),

    Exercise(
        id = "u146_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "museum",
        sentenceWithBlank = "博物馆 (________)",
        targetHanzi = "博物馆",
        targetPinyin = "bówùguǎn",
        correctAnswer = "bowuguan",
        keyboardKeys = listOf("b", "o", "w", "u", "g", "a", "n", "d", "i", "e", "s", "h"),
        audioToSpeak = "博物馆"
    ),

    Exercise(
        id = "u146_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tumpukan buku di depan menghalangi pandanganku ke papan tulis.",
        targetHanzi = "前面 的 书 挡 住 了 我 看 黑板 的 视线 。",
        targetPinyin = "Qiánmiàn de shū dǎng zhù le wǒ kàn hēibǎn de shìxiàn .",
        wordChips = listOf("前面:Qiánmiàn", "的:de", "书:shū", "挡:dǎng", "住:zhù", "了:le", "我:wǒ", "看:kàn", "黑板:hēibǎn", "的:de", "视线:shìxiàn", "。:."),
        correctAnswer = "前面,的,书,挡,住,了,我,看,黑板,的,视线,。",
        illustrationRes = 0,
        audioToSpeak = "前面的书挡住了我看黑板的视线。"
    ),

    Exercise(
        id = "u146_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 博物馆 珍藏 着 许多 珍贵 的 古代 文献 。",
        targetPinyin = "Zhè zuò bówùguǎn zhēncáng zhe xǔduō zhēnguì de gǔdài wénxiàn .",
        targetTranslation = "Museum ini menyimpan banyak naskah kuno yang sangat berharga.",
        correctAnswer = "Zhè zuò bówùguǎn zhēncáng zhe xǔduō zhēnguì de gǔdài wénxiàn .\n这 座 博物馆 珍藏 着 许多 珍贵 的 古代 文献 。",
        options = listOf(
            "Zhè zuò bówùguǎn zhēncáng zhe xǔduō zhēnguì de gǔdài wénxiàn .\n这 座 博物馆 珍藏 着 许多 珍贵 的 古代 文献 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这座博物馆珍藏着许多珍贵的古代文献。"
    ),

    Exercise(
        id = "u146_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挡",
        targetPinyin = "dǎng",
        targetTranslation = "menghalangi / memblokir",
        correctAnswer = "menghalangi / memblokir",
        audioToSpeak = "挡",
        pictureOptions = listOf(
            PictureOption("u146_s1_p1_opt7_1", "menghalangi / memblokir", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u146_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u146_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u146_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghalangi / memblokir",
        sentenceWithBlank = "挡 (________)",
        targetHanzi = "挡",
        targetPinyin = "dǎng",
        correctAnswer = "dang",
        keyboardKeys = listOf("d", "a", "n", "g", "b", "o", "w", "u", "i", "e", "s", "h"),
        audioToSpeak = "挡"
    ),

    Exercise(
        id = "u146_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pohon tinggi di depan gedung dapat menghalangi terik matahari musim panas.",
        targetHanzi = "楼 前 的 大树 可以 挡 阳光 。",
        targetPinyin = "Lóu qián de dàshù kěyǐ dǎng yángguāng .",
        wordChips = listOf("楼:Lóu", "前:qián", "的:de", "大树:dàshù", "可以:kěyǐ", "挡:dǎng", "阳光:yángguāng", "。:."),
        correctAnswer = "楼,前,的,大树,可以,挡,阳光,。",
        audioToSpeak = "楼前的大树可以挡阳光。"
    ),

    Exercise(
        id = "u146_s1_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "任何 困难 都 挡 不 住 我们 追求 知识 的 脚步 。",
        targetPinyin = "Rènhé kùnnan dōu dǎng bú zhù wǒmen zhuīqiú zhīshi de jiǎobù .",
        targetTranslation = "Kesulitan apa pun tidak dapat menghalangi langkah kita mengejar ilmu.",
        correctAnswer = "Rènhé kùnnan dōu dǎng bú zhù wǒmen zhuīqiú zhīshi de jiǎobù .\n任何 困难 都 挡 不 住 我们 追求 知识 的 脚步 。",
        options = listOf(
            "Rènhé kùnnan dōu dǎng bú zhù wǒmen zhuīqiú zhīshi de jiǎobù .\n任何 困难 都 挡 不 住 我们 追求 知识 的 脚步 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "任何困难都挡不住我们追求知识的脚步。"
    )
)

val bab146Stage1Part2Exercises = listOf(
    Exercise(
        id = "u146_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调研",
        targetPinyin = "diàoyán",
        targetTranslation = "menyelidiki / riset lapangan",
        correctAnswer = "menyelidiki / riset lapangan",
        audioToSpeak = "调研",
        pictureOptions = listOf(
            PictureOption("u146_s1_p2_opt1_1", "menyelidiki / riset lapangan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u146_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s1_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u146_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Profesor memimpin mahasiswa melakukan riset lapangan ke desa untuk menulis laporan.",
        targetHanzi = "教授 带 学生 下乡 调研 并 撰写 报告 。",
        targetPinyin = "Jiàoshòu dài xuésheng xiàxiāng diàoyán bìng zhuànxiě bàogào .",
        wordChips = listOf("教授:Jiàoshòu", "带:dài", "学生:xuésheng", "下乡:xiàxiāng", "调研:diàoyán", "并:bìng", "撰写:zhuànxiě", "报告:bàogào", "。:."),
        correctAnswer = "教授,带,学生,下乡,调研,并,撰写,报告,。",
        audioToSpeak = "教授带学生下乡调研并撰写报告。"
    ),

    Exercise(
        id = "u146_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s1_p2_m3_1", "调研", "diàoyán", "riset lapangan"),
            MatchPairItem("u146_s1_p2_m3_2", "工程师", "gōngchéngshī", "insinyur"),
            MatchPairItem("u146_s1_p2_m3_3", "博物馆", "bówùguǎn", "museum"),
            MatchPairItem("u146_s1_p2_m3_4", "挡", "dǎng", "menghalangi")
        )
    ),

    Exercise(
        id = "u146_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelidiki / riset lapangan",
        sentenceWithBlank = "调研 (________)",
        targetHanzi = "调研",
        targetPinyin = "diàoyán",
        correctAnswer = "diaoyan",
        keyboardKeys = listOf("d", "i", "a", "o", "y", "n", "g", "c", "h", "e", "s", "u"),
        audioToSpeak = "调研"
    ),

    Exercise(
        id = "u146_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Insinyur muda itu kembali ke kampus untuk berbagi pengalaman desain sistem.",
        targetHanzi = "那 位 工程师 回 校园 分享 设计 经验 。",
        targetPinyin = "Nà wèi gōngchéngshī huí xiàoyuán fēnxiǎng shèjì jīngyàn .",
        wordChips = listOf("那:Nà", "位:wèi", "工程师:gōngchéngshī", "回:huí", "校园:xiàoyuán", "分享:fēnxiǎng", "设计:shèjì", "经验:jīngyàn", "。:."),
        correctAnswer = "那,位,工程师,回,校园,分享,设计,经验,。",
        illustrationRes = 0,
        audioToSpeak = "那位工程师回校园分享设计经验。"
    ),

    Exercise(
        id = "u146_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 深入 调研 ， 团队 找到 了 解决 问题 的 关键 。",
        targetPinyin = "Jīngguò shēnrù diàoyán , tuánduì zhǎodào le jiějué wèntí de guānjiàn .",
        targetTranslation = "Setelah riset lapangan mendalam, tim menemukan kunci penyelesaian masalah.",
        correctAnswer = "Jīngguò shēnrù diàoyán , tuánduì zhǎodào le jiějué wèntí de guānjiàn .\n经过 深入 调研 ， 团队 找到 了 解决 问题 的 关键 。",
        options = listOf(
            "Jīngguò shēnrù diàoyán , tuánduì zhǎodào le jiějué wèntí de guānjiàn .\n经过 深入 调研 ， 团队 找到 了 解决 问题 的 关键 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "经过深入调研，团队找到了解决问题的关键。"
    ),

    Exercise(
        id = "u146_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工程师",
        targetPinyin = "gōngchéngshī",
        targetTranslation = "insinyur",
        correctAnswer = "insinyur",
        audioToSpeak = "工程师",
        pictureOptions = listOf(
            PictureOption("u146_s1_p2_opt7_1", "insinyur", "", R.drawable.art_work_gentleman, true),
            PictureOption("u146_s1_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u146_s1_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u146_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "insinyur",
        sentenceWithBlank = "工程师 (________)",
        targetHanzi = "工程师",
        targetPinyin = "gōngchéngshī",
        correctAnswer = "gongchengshi",
        keyboardKeys = listOf("g", "o", "n", "c", "h", "e", "s", "i", "a", "d", "y", "u"),
        audioToSpeak = "工程师"
    ),

    Exercise(
        id = "u146_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah lulus kuliah, dia bercita-cita menjadi seorang insinyur perangkat lunak.",
        targetHanzi = "毕业 后 ， 他 想 成为 一 名 软件 工程师 。",
        targetPinyin = "Bìyè hòu , tā xiǎng chéngwéi yì míng ruǎnjiàn gōngchéngshī .",
        wordChips = listOf("毕业:Bìyè", "后:hòu", "，:,", "他:tā", "想:xiǎng", "成为:chéngwéi", "一:yì", "名:míng", "软件:ruǎnjiàn", "工程师:gōngchéngshī", "。:."),
        correctAnswer = "毕业,后,，,他,想,成为,一,名,软件,工程师,。",
        audioToSpeak = "毕业后，他想成为一名软件工程师。"
    ),

    Exercise(
        id = "u146_s1_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 环保 工程 需要 工程师 反复 调研 与 测试 。",
        targetPinyin = "Zhè xiàng huánbǎo gōngchéng xūyào gōngchéngshī fǎnfù diàoyán yǔ cèshì .",
        targetTranslation = "Proyek ramah lingkungan ini memerlukan riset lapangan dan pengujian berulang oleh insinyur.",
        correctAnswer = "Zhè xiàng huánbǎo gōngchéng xūyào gōngchéngshī fǎnfù diàoyán yǔ cèshì .\n这 项 环保 工程 需要 工程师 反复 调研 与 测试 。",
        options = listOf(
            "Zhè xiàng huánbǎo gōngchéng xūyào gōngchéngshī fǎnfù diàoyán yǔ cèshì .\n这 项 环保 工程 需要 工程师 反复 调研 与 测试 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这项环保工程需要工程师反复调研与测试。"
    )
)
