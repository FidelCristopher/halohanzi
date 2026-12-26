package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage1Part1Exercises = listOf(
    Exercise(
        id = "u165_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参与",
        targetPinyin = "cānyù",
        targetTranslation = "berpartisipasi",
        correctAnswer = "berpartisipasi",
        audioToSpeak = "参与",
        pictureOptions = listOf(
            PictureOption("u165_s1_p1_opt1_1", "berpartisipasi", "", R.drawable.art_two_friends, true),
            PictureOption("u165_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u165_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u165_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u165_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承担",
        targetPinyin = "chéngdān",
        targetTranslation = "memikul / menanggung",
        correctAnswer = "memikul / menanggung",
        audioToSpeak = "承担",
        pictureOptions = listOf(
            PictureOption("u165_s1_p1_opt2_1", "memikul / menanggung", "", R.drawable.art_work_gentleman, true),
            PictureOption("u165_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u165_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u165_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u165_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s1_p1_m3_1", "参与", "cānyù", "berpartisipasi"),
            MatchPairItem("u165_s1_p1_m3_2", "承担", "chéngdān", "memikul / menanggung"),
            MatchPairItem("u165_s1_p1_m3_3", "承认", "chéngrèn", "mengakui"),
            MatchPairItem("u165_s1_p1_m3_4", "处于", "chǔyú", "berada dalam")
        )
    ),

    Exercise(
        id = "u165_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpartisipasi",
        sentenceWithBlank = "参与 (________)",
        targetHanzi = "参与",
        targetPinyin = "cānyù",
        correctAnswer = "canyu",
        keyboardKeys = listOf("c", "a", "n", "y", "u", "h", "e", "g", "d", "r", "i", "o"),
        audioToSpeak = "参与"
    ),

    Exercise(
        id = "u165_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memikul / menanggung",
        sentenceWithBlank = "承担 (________)",
        targetHanzi = "承担",
        targetPinyin = "chéngdān",
        correctAnswer = "chengdan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "d", "a", "y", "u", "r", "i", "o"),
        audioToSpeak = "承担"
    ),

    Exercise(
        id = "u165_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 一 位 成员 都 积极 参与 了 社区 环保 志愿 活动 。",
        targetPinyin = "Měi yí wèi chéngyuán dōu jījí cānyù le shèqū huánbǎo zhìyuàn huódòng .",
        targetTranslation = "Setiap anggota aktif berpartisipasi dalam kegiatan sukarela lingkungan komunitas.",
        correctAnswer = "Měi yí wèi chéngyuán dōu jījí cānyù le shèqū huánbǎo zhìyuàn huódòng .\n每 一 位 成员 都 积极 参与 了 社区 环保 志愿 活动 。",
        options = listOf(
            "Měi yí wèi chéngyuán dōu jījí cānyù le shèqū huánbǎo zhìyuàn huódòng .\n每 一 位 成员 都 积极 参与 了 社区 环保 志愿 活动 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "每一位成员都积极参与了社区环保志愿活动。"
    ),

    Exercise(
        id = "u165_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "作为 项目 负责人 ， 她 勇于 承担 各 项 关键 责任 。",
        targetPinyin = "Zuòwéi xiàngmù fùzérén , tā yǒngyú chéngdān gè xiàng guānjiàn zérèn .",
        targetTranslation = "Sebagai penanggung jawab proyek, ia berani memikul berbagai tanggung jawab kunci.",
        correctAnswer = "Zuòwéi xiàngmù fùzérén , tā yǒngyú chéngdān gè xiàng guānjiàn zérèn .\n作为 项目 负责人 ， 她 勇于 承担 各 项 关键 责任 。",
        options = listOf(
            "Zuòwéi xiàngmù fùzérén , tā yǒngyú chéngdān gè xiàng guānjiàn zérèn .\n作为 项目 负责人 ， 她 勇于 承担 各 项 关键 责任 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "作为项目负责人，她勇于承担各项关键责任。"
    ),

    Exercise(
        id = "u165_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih kepada semua rekan yang telah berpartisipasi dalam diskusi penting ini.",
        targetHanzi = "感谢 各位 积极 参与 这 次 重要 讨论 。",
        targetPinyin = "Gǎnxiè gèwèi jījí cānyù zhè cì zhòngyào tǎolùn .",
        wordChips = listOf("感谢:Gǎnxiè", "各位:gèwèi", "积极:jījí", "参与:cānyù", "这:zhè", "次:cì", "重要:zhòngyào", "讨论:tǎolùn", "。:."),
        correctAnswer = "感谢,各位,积极,参与,这,次,重要,讨论,。",
        illustrationRes = 0,
        audioToSpeak = "感谢各位积极参与这次重要讨论。"
    ),

    Exercise(
        id = "u165_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lebih dari seratus mahasiswa berpartisipasi dalam proyek penelitian sosial ini.",
        targetHanzi = "一百 多 名 大学生 参与 了 这 项 调研 。",
        targetPinyin = "Yìbǎi duō míng dàxuésheng cānyù le zhè xiàng diàoyán .",
        wordChips = listOf("一百:Yìbǎi", "多:duō", "名:míng", "大学生:dàxuésheng", "参与:cānyù", "了:le", "这:zhè", "项:xiàng", "调研:diàoyán", "。:."),
        correctAnswer = "一百,多,名,大学生,参与,了,这,项,调研,。",
        audioToSpeak = "一百多名大学生参与了这项调研。"
    ),

    Exercise(
        id = "u165_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan yang baik selalu aktif memikul tanggung jawab sosialnya.",
        targetHanzi = "优秀 企业 主动 承担 应尽 的 社会 责任 。",
        targetPinyin = "Yōuxiù qǐyè zhǔdòng chéngdān yīngjìn de shèhuì zérèn .",
        wordChips = listOf("优秀:Yōuxiù", "企业:qǐyè", "主动:zhǔdòng", "承担:chéngdān", "应尽:yīngjìn", "的:de", "社会:shèhuì", "责任:zérèn", "。:."),
        correctAnswer = "优秀,企业,主动,承担,应尽,的,社会,责任,。",
        audioToSpeak = "优秀企业主动承担应尽的社会责任。"
    )
)

val bab165Stage1Part2Exercises = listOf(
    Exercise(
        id = "u165_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承认",
        targetPinyin = "chéngrèn",
        targetTranslation = "mengakui",
        correctAnswer = "mengakui",
        audioToSpeak = "承认",
        pictureOptions = listOf(
            PictureOption("u165_s1_p2_opt1_1", "mengakui", "", R.drawable.art_etq_bow, true),
            PictureOption("u165_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u165_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u165_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u165_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处于",
        targetPinyin = "chǔyú",
        targetTranslation = "berada dalam",
        correctAnswer = "berada dalam",
        audioToSpeak = "处于",
        pictureOptions = listOf(
            PictureOption("u165_s1_p2_opt2_1", "berada dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u165_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u165_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u165_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u165_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s1_p2_m3_1", "承认", "chéngrèn", "mengakui"),
            MatchPairItem("u165_s1_p2_m3_2", "处于", "chǔyú", "berada dalam"),
            MatchPairItem("u165_s1_p2_m3_3", "参与", "cānyù", "berpartisipasi"),
            MatchPairItem("u165_s1_p2_m3_4", "承担", "chéngdān", "memikul / menanggung")
        )
    ),

    Exercise(
        id = "u165_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengakui",
        sentenceWithBlank = "承认 (________)",
        targetHanzi = "承认",
        targetPinyin = "chéngrèn",
        correctAnswer = "chengren",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "r", "u", "y", "a", "d", "i", "o"),
        audioToSpeak = "承认"
    ),

    Exercise(
        id = "u165_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berada dalam",
        sentenceWithBlank = "处于 (________)",
        targetHanzi = "处于",
        targetPinyin = "chǔyú",
        correctAnswer = "chuyu",
        keyboardKeys = listOf("c", "h", "u", "y", "e", "n", "g", "r", "a", "d", "i", "o"),
        audioToSpeak = "处于"
    ),

    Exercise(
        id = "u165_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "勇于 承认 错误 并 及时 改正 是 成熟 专业 的 表现 。",
        targetPinyin = "Yǒngyú chéngrèn cuòwù bìng jíshí gǎizhèng shì chéngshú zhuānyè de biǎoxiàn .",
        targetTranslation = "Berani mengakui kesalahan dan segera memperbaikinya adalah wujud kematangan profesional.",
        correctAnswer = "Yǒngyú chéngrèn cuòwù bìng jíshí gǎizhèng shì chéngshú zhuānyè de biǎoxiàn .\n勇于 承认 错误 并 及时 改正 是 成熟 专业 的 表现 。",
        options = listOf(
            "Yǒngyú chéngrèn cuòwù bìng jíshí gǎizhèng shì chéngshú zhuānyè de biǎoxiàn .\n勇于 承认 错误 并 及时 改正 是 成熟 专业 的 表现 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "勇于承认错误并及时改正是成熟专业的表现。"
    ),

    Exercise(
        id = "u165_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "目前 这 项 技术 在 国际 行业 中 处于 领先 地位 。",
        targetPinyin = "Mùqián zhè xiàng jìshù zài guójì hángyè zhōng chǔyú lǐngxiān dìwèi .",
        targetTranslation = "Saat ini teknologi tersebut berada dalam posisi terdepan di industri internasional.",
        correctAnswer = "Mùqián zhè xiàng jìshù zài guójì hángyè zhōng chǔyú lǐngxiān dìwèi .\n目前 这 项 技术 在 国际 行业 中 处于 领先 地位 。",
        options = listOf(
            "Mùqián zhè xiàng jìshù zài guójì hángyè zhōng chǔyú lǐngxiān dìwèi .\n目前 这 项 技术 在 国际 行业 中 处于 领先 地位 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "目前这项技术在国际行业中处于领先地位。"
    ),

    Exercise(
        id = "u165_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek ini saat ini sedang berada dalam tahap pengujian paling menentukan.",
        targetHanzi = "项目 目前 正 处于 最 关键 的 测试 阶段 。",
        targetPinyin = "Xiàngmù mùqián zhèng chǔyú zuì guānjiàn de cèshì jiēduàn .",
        wordChips = listOf("项目:Xiàngmù", "目前:mùqián", "正:zhèng", "处于:chǔyú", "最:zuì", "关键:guānjiàn", "的:de", "测试:cèshì", "阶段:jiēduàn", "。:."),
        correctAnswer = "项目,目前,正,处于,最,关键,的,测试,阶段,。",
        illustrationRes = 0,
        audioToSpeak = "项目目前正处于最关键的测试阶段。"
    ),

    Exercise(
        id = "u165_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia dengan jujur mengakui bahwa perhitungan datanya tadi masih kurang teliti.",
        targetHanzi = "他 坦诚 承认 自己 刚才 的 计算 失误 。",
        targetPinyin = "Tā tǎnchéng chéngrèn zìjǐ gāngcái de jìsuàn shīwù .",
        wordChips = listOf("他:Tā", "坦诚:tǎnchéng", "承认:chéngrèn", "自己:zìjǐ", "刚才:gāngcái", "的:de", "计算:jìsuàn", "失误:shīwù", "。:."),
        correctAnswer = "他,坦诚,承认,自己,刚才,的,计算,失误,。",
        audioToSpeak = "他坦诚承认自己刚才的计算失误。"
    ),

    Exercise(
        id = "u165_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika berada dalam kondisi sulit, kita justru harus tetap tenang dan bersatu.",
        targetHanzi = "处于 困境 时 我们 更 要 保持 冷静 。",
        targetPinyin = "Chǔyú kùnjìng shí wǒmen gèng yào bǎochí lěngjìng .",
        wordChips = listOf("处于:Chǔyú", "困境:kùnjìng", "时:shí", "我们:wǒmen", "更:gèng", "要:yào", "保持:bǎochí", "冷静:lěngjìng", "。:."),
        correctAnswer = "处于,困境,时,我们,更,要,保持,冷静,。",
        audioToSpeak = "处于困境时我们更要保持冷静。"
    )
)
