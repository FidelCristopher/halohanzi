package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage1Part1Exercises = listOf(
    Exercise(
        id = "u156_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采访",
        targetPinyin = "cǎifǎng",
        targetTranslation = "mewawancarai",
        correctAnswer = "mewawancarai",
        audioToSpeak = "采访",
        pictureOptions = listOf(
            PictureOption("u156_s1_p1_opt1_1", "mewawancarai", "", R.drawable.art_two_friends, true),
            PictureOption("u156_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u156_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u156_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尝试",
        targetPinyin = "chángshì",
        targetTranslation = "mencoba",
        correctAnswer = "mencoba",
        audioToSpeak = "尝试",
        pictureOptions = listOf(
            PictureOption("u156_s1_p1_opt2_1", "mencoba", "", R.drawable.art_edu_study, true),
            PictureOption("u156_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u156_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u156_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u156_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s1_p1_m3_1", "采访", "cǎifǎng", "mewawancarai"),
            MatchPairItem("u156_s1_p1_m3_2", "尝试", "chángshì", "mencoba"),
            MatchPairItem("u156_s1_p1_m3_3", "辞职", "cízhí", "mengundurkan diri"),
            MatchPairItem("u156_s1_p1_m3_4", "行业", "hángyè", "industri / sektor")
        )
    ),

    Exercise(
        id = "u156_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewawancarai",
        sentenceWithBlank = "采访 (________)",
        targetHanzi = "采访",
        targetPinyin = "cǎifǎng",
        correctAnswer = "caifang",
        keyboardKeys = listOf("c", "a", "i", "f", "n", "g", "h", "s", "z", "y", "e", "o"),
        audioToSpeak = "采访"
    ),

    Exercise(
        id = "u156_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencoba",
        sentenceWithBlank = "尝试 (________)",
        targetHanzi = "尝试",
        targetPinyin = "chángshì",
        correctAnswer = "changshi",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "i", "f", "z", "y", "e", "o"),
        audioToSpeak = "尝试"
    ),

    Exercise(
        id = "u156_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 记者 正在 采访 一 位 著名 的 企业家 。",
        targetPinyin = "Zhè wèi jìzhě zhèngzài cǎifǎng yí wèi zhùmíng de qǐyèjiā .",
        targetTranslation = "Wartawan ini sedang mewawancarai seorang pengusaha terkenal.",
        correctAnswer = "Zhè wèi jìzhě zhèngzài cǎifǎng yí wèi zhùmíng de qǐyèjiā .\n这 位 记者 正在 采访 一 位 著名 的 企业家 。",
        options = listOf(
            "Zhè wèi jìzhě zhèngzài cǎifǎng yí wèi zhùmíng de qǐyèjiā .\n这 位 记者 正在 采访 一 位 著名 的 企业家 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这位记者正在采访一位著名的企业家。"
    ),

    Exercise(
        id = "u156_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "毕业 后 ， 她 决定 勇敢 尝试 全新 的 职业 方向 。",
        targetPinyin = "Bìyè hòu , tā juédìng yǒnggǎn chángshì quánxīn de zhíyè fāngxiàng .",
        targetTranslation = "Setelah lulus, ia memutuskan berani mencoba arah karier yang sama sekali baru.",
        correctAnswer = "Bìyè hòu , tā juédìng yǒnggǎn chángshì quánxīn de zhíyè fāngxiàng .\n毕业 后 ， 她 决定 勇敢 尝试 全新 的 职业 方向 。",
        options = listOf(
            "Bìyè hòu , tā juédìng yǒnggǎn chángshì quánxīn de zhíyè fāngxiàng .\n毕业 后 ， 她 决定 勇敢 尝试 全新 的 职业 方向 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "毕业后，她决定勇敢尝试全新的职业方向。"
    ),

    Exercise(
        id = "u156_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan takut gagal, setiap upaya mencoba akan membawa pengalaman berharga.",
        targetHanzi = "别 怕 失败 ， 每次 尝试 都 有 收获 。",
        targetPinyin = "Bié pà shībài , měicì chángshì dōu yǒu shōuhuò .",
        wordChips = listOf("别:Bié", "怕:pà", "失败:shībài", "，:,", "每次:měicì", "尝试:chángshì", "都:dōu", "有:yǒu", "收获:shōuhuò", "。:."),
        correctAnswer = "别,怕,失败,，,每次,尝试,都,有,收获,。",
        illustrationRes = 0,
        audioToSpeak = "别怕失败，每次尝试都有收获。"
    ),

    Exercise(
        id = "u156_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Stasiun televisi kemarin mewawancarai tim peneliti muda universitas kami.",
        targetHanzi = "电视台 昨天 采访 了 我们 大学 科研 团队 。",
        targetPinyin = "Diànshìtái zuótiān cǎifǎng le wǒmen dàxué kēyán tuánduì .",
        wordChips = listOf("电视台:Diànshìtái", "昨天:zuótiān", "采访:cǎifǎng", "了:le", "我们:wǒmen", "大学:dàxué", "科研:kēyán", "团队:tuánduì", "。:."),
        correctAnswer = "电视台,昨天,采访,了,我们,大学,科研,团队,。",
        audioToSpeak = "电视台昨天采访了我们大学科研团队。"
    ),

    Exercise(
        id = "u156_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin mencoba metode kerja yang lebih efisien untuk proyek ini.",
        targetHanzi = "我 想 尝试 更 高效 的 工作 方法 。",
        targetPinyin = "Wǒ xiǎng chángshì gèng gāoxiào de gōngzuò fāngfǎ .",
        wordChips = listOf("我:Wǒ", "想:xiǎng", "尝试:chángshì", "更:gèng", "高效:gāoxiào", "的:de", "工作:gōngzuò", "方法:fāngfǎ", "。:."),
        correctAnswer = "我,想,尝试,更,高效,的,工作,方法,。",
        audioToSpeak = "我想尝试更高效的工作方法。"
    )
)

val bab156Stage1Part2Exercises = listOf(
    Exercise(
        id = "u156_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辞职",
        targetPinyin = "cízhí",
        targetTranslation = "mengundurkan diri",
        correctAnswer = "mengundurkan diri",
        audioToSpeak = "辞职",
        pictureOptions = listOf(
            PictureOption("u156_s1_p2_opt1_1", "mengundurkan diri", "", R.drawable.art_pos_out, true),
            PictureOption("u156_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u156_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u156_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u156_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行业",
        targetPinyin = "hángyè",
        targetTranslation = "industri / sektor",
        correctAnswer = "industri / sektor",
        audioToSpeak = "行业",
        pictureOptions = listOf(
            PictureOption("u156_s1_p2_opt2_1", "industri / sektor", "", R.drawable.art_work_office, true),
            PictureOption("u156_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u156_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u156_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u156_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s1_p2_m3_1", "辞职", "cízhí", "mengundurkan diri"),
            MatchPairItem("u156_s1_p2_m3_2", "行业", "hángyè", "industri / sektor"),
            MatchPairItem("u156_s1_p2_m3_3", "采访", "cǎifǎng", "mewawancarai"),
            MatchPairItem("u156_s1_p2_m3_4", "尝试", "chángshì", "mencoba")
        )
    ),

    Exercise(
        id = "u156_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengundurkan diri",
        sentenceWithBlank = "辞职 (________)",
        targetHanzi = "辞职",
        targetPinyin = "cízhí",
        correctAnswer = "cizhi",
        keyboardKeys = listOf("c", "i", "z", "h", "a", "n", "g", "y", "e", "f", "s", "o"),
        audioToSpeak = "辞职"
    ),

    Exercise(
        id = "u156_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "industri / sektor",
        sentenceWithBlank = "行业 (________)",
        targetHanzi = "行业",
        targetPinyin = "hángyè",
        correctAnswer = "hangye",
        keyboardKeys = listOf("h", "a", "n", "g", "y", "e", "c", "i", "z", "f", "s", "o"),
        audioToSpeak = "行业"
    ),

    Exercise(
        id = "u156_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 回家 创业 ， 他 上 个 月 递交 了 辞职 申请 。",
        targetPinyin = "Wèile huíjiā chuàngyè , tā shàng ge yuè dìjiāo le cízhí shēnqǐng .",
        targetTranslation = "Demi pulang kampung merintis usaha, ia bulan lalu mengajukan permohonan pengunduran diri.",
        correctAnswer = "Wèile huíjiā chuàngyè , tā shàng ge yuè dìjiāo le cízhí shēnqǐng .\n为了 回家 创业 ， 他 上 个 月 递交 了 辞职 申请 。",
        options = listOf(
            "Wèile huíjiā chuàngyè , tā shàng ge yuè dìjiāo le cízhí shēnqǐng .\n为了 回家 创业 ， 他 上 个 月 递交 了 辞职 申请 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "为了回家创业，他上个月递交了辞职申请。"
    ),

    Exercise(
        id = "u156_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "近 几 年 新能源 行业 发展 非常 迅速 。",
        targetPinyin = "Jìn jǐ nián xīnnéngyuán hángyè fāzhǎn fēicháng xùnsù .",
        targetTranslation = "Beberapa tahun terakhir industri energi baru berkembang sangat pesat.",
        correctAnswer = "Jìn jǐ nián xīnnéngyuán hángyè fāzhǎn fēicháng xùnsù .\n近 几 年 新能源 行业 发展 非常 迅速 。",
        options = listOf(
            "Jìn jǐ nián xīnnéngyuán hángyè fāzhǎn fēicháng xùnsù .\n近 几 年 新能源 行业 发展 非常 迅速 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "近几年新能源行业发展非常迅速。"
    ),

    Exercise(
        id = "u156_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia sudah bekerja di industri teknologi informasi selama lebih dari sepuluh tahun.",
        targetHanzi = "她 在 信息 技术 行业 工作 了 十 年 。",
        targetPinyin = "Tā zài xìnxī jìshù hángyè gōngzuò le shí nián .",
        wordChips = listOf("她:Tā", "在:zài", "信息:xìnxī", "技术:jìshù", "行业:hángyè", "工作:gōngzuò", "了:le", "十:shí", "年:nián", "。:."),
        correctAnswer = "她,在,信息,技术,行业,工作,了,十,年,。",
        illustrationRes = 0,
        audioToSpeak = "她在信息技术行业工作了十年。"
    ),

    Exercise(
        id = "u156_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum memutuskan mengundurkan diri, sebaiknya pertimbangkan rencana karier secara matang.",
        targetHanzi = "决定 辞职 前 要 做好 职业 规划 。",
        targetPinyin = "Juédìng cízhí qián yào zuòhǎo zhíyè guīhuà .",
        wordChips = listOf("决定:Juédìng", "辞职:cízhí", "前:qián", "要:yào", "做好:zuòhǎo", "职业:zhíyè", "规划:guīhuà", "。:."),
        correctAnswer = "决定,辞职,前,要,做好,职业,规划,。",
        audioToSpeak = "决定辞职前要做好职业规划。"
    ),

    Exercise(
        id = "u156_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap sektor industri membutuhkan tenaga profesional yang tekun dan inovatif.",
        targetHanzi = "每 个 行业 都 需要 专业 创新 人才 。",
        targetPinyin = "Měi ge hángyè dōu xūyào zhuānyè chuàngxīn réncái .",
        wordChips = listOf("每:Měi", "个:ge", "行业:hángyè", "都:dōu", "需要:xūyào", "专业:zhuānyè", "创新:chuàngxīn", "人才:réncái", "。:."),
        correctAnswer = "每,个,行业,都,需要,专业,创新,人才,。",
        audioToSpeak = "每个行业都需要专业创新人才。"
    )
)
