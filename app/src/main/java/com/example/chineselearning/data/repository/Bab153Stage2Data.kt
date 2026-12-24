package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage2Part1Exercises = listOf(
    Exercise(
        id = "u153_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计算机",
        targetPinyin = "jìsuànjī",
        targetTranslation = "komputer",
        correctAnswer = "komputer",
        audioToSpeak = "计算机",
        pictureOptions = listOf(
            PictureOption("u153_s2_p1_opt1_1", "komputer", "", R.drawable.art_digi_internet, true),
            PictureOption("u153_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s2_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u153_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komputer modern dapat memproses ratusan juta data statistik dalam satu detik.",
        targetHanzi = "现代 计算机 一 秒 能 处理 大量 数据 。",
        targetPinyin = "Xiàndài jìsuànjī yì miǎo néng chǔlǐ dàliàng shùjù .",
        wordChips = listOf("现代:Xiàndài", "计算机:jìsuànjī", "一:yì", "秒:miǎo", "能:néng", "处理:chǔlǐ", "大量:dàliàng", "数据:shùjù", "。:."),
        correctAnswer = "现代,计算机,一,秒,能,处理,大量,数据,。",
        audioToSpeak = "现代计算机一秒能处理大量数据。"
    ),

    Exercise(
        id = "u153_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s2_p1_m3_1", "计算机", "jìsuànjī", "komputer"),
            MatchPairItem("u153_s2_p1_m3_2", "加深", "jiāshēn", "memperdalam"),
            MatchPairItem("u153_s2_p1_m3_3", "加速", "jiāsù", "mempercepat"),
            MatchPairItem("u153_s2_p1_m3_4", "减肥", "jiǎnféi", "menurunkan berat badan")
        )
    ),

    Exercise(
        id = "u153_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komputer",
        sentenceWithBlank = "计算机 (________)",
        targetHanzi = "计算机",
        targetPinyin = "jìsuànjī",
        correctAnswer = "jisuanji",
        keyboardKeys = listOf("j", "i", "s", "u", "a", "n", "h", "e", "f", "g", "o", "c"),
        audioToSpeak = "计算机"
    ),

    Exercise(
        id = "u153_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertukaran budaya ini semakin memperdalam persahabatan antara kedua sekolah.",
        targetHanzi = "这次 交流 活动 加深 了 两 校 之间 的 友谊 。",
        targetPinyin = "Zhècì jiāoliú huódòng jiāshēn le liǎng xiào zhījiān de yǒuyì .",
        wordChips = listOf("这次:Zhècì", "交流:jiāoliú", "活动:huódòng", "加深:jiāshēn", "了:le", "两:liǎng", "校:xiào", "之间:zhījiān", "的:de", "友谊:yǒuyì", "。:."),
        correctAnswer = "这次,交流,活动,加深,了,两,校,之间,的,友谊,。",
        illustrationRes = 0,
        audioToSpeak = "这次交流活动加深了两校之间的友谊。"
    ),

    Exercise(
        id = "u153_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 大学 专攻 计算机 科学 ， 擅长 算法 与 数据 分析 。",
        targetPinyin = "Tā dàxué zhuāngōng jìsuànjī kēxué , shàncháng suànfǎ yǔ shùjù fēnxī .",
        targetTranslation = "Di universitas dia mengambil spesialisasi ilmu komputer, mahir algoritma dan analisis data.",
        correctAnswer = "Tā dàxué zhuāngōng jìsuànjī kēxué , shàncháng suànfǎ yǔ shùjù fēnxī .\n他 大学 专攻 计算机 科学 ， 擅长 算法 与 数据 分析 。",
        options = listOf(
            "Tā dàxué zhuāngōng jìsuànjī kēxué , shàncháng suànfǎ yǔ shùjù fēnxī .\n他 大学 专攻 计算机 科学 ， 擅长 算法 与 数据 分析 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "他大学专攻计算机科学，擅长算法与数据分析。"
    ),

    Exercise(
        id = "u153_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加深",
        targetPinyin = "jiāshēn",
        targetTranslation = "memperdalam",
        correctAnswer = "memperdalam",
        audioToSpeak = "加深",
        pictureOptions = listOf(
            PictureOption("u153_s2_p1_opt7_1", "memperdalam", "", R.drawable.art_edu_study, true),
            PictureOption("u153_s2_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u153_s2_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s2_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u153_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperdalam",
        sentenceWithBlank = "加深 (________)",
        targetHanzi = "加深",
        targetPinyin = "jiāshēn",
        correctAnswer = "jiashen",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "e", "n", "u", "f", "g", "o", "c"),
        audioToSpeak = "加深"
    ),

    Exercise(
        id = "u153_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mempraktikkan langsung membantu kita memperdalam pemahaman terhadap rumus statistik.",
        targetHanzi = "动手 练习 能 加深 对 公式 的 理解 。",
        targetPinyin = "Dòngshǒu liànxí néng jiāshēn duì gōngshì de lǐjiě .",
        wordChips = listOf("动手:Dòngshǒu", "练习:liànxí", "能:néng", "加深:jiāshēn", "对:duì", "公式:gōngshì", "的:de", "理解:lǐjiě", "。:."),
        correctAnswer = "动手,练习,能,加深,对,公式,的,理解,。",
        audioToSpeak = "动手练习能加深对公式的理解。"
    ),

    Exercise(
        id = "u153_s2_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 堂 精彩 的 课程 加深 了 我 对 统计 学 的 兴趣 。",
        targetPinyin = "Zhè táng jīngcǎi de kèchéng jiāshēn le wǒ duì tǒngjì xué de xìngqù .",
        targetTranslation = "Kelas yang menarik ini memperdalam minatku terhadap ilmu statistika.",
        correctAnswer = "Zhè táng jīngcǎi de kèchéng jiāshēn le wǒ duì tǒngjì xué de xìngqù .\n这 堂 精彩 的 课程 加深 了 我 对 统计 学 的 兴趣 。",
        options = listOf(
            "Zhè táng jīngcǎi de kèchéng jiāshēn le wǒ duì tǒngjì xué de xìngqù .\n这 堂 精彩 的 课程 加深 了 我 对 统计 学 的 兴趣 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这堂精彩的课程加深了我对统计学的兴趣。"
    )
)

val bab153Stage2Part2Exercises = listOf(
    Exercise(
        id = "u153_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加速",
        targetPinyin = "jiāsù",
        targetTranslation = "mempercepat",
        correctAnswer = "mempercepat",
        audioToSpeak = "加速",
        pictureOptions = listOf(
            PictureOption("u153_s2_p2_opt1_1", "mempercepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u153_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s2_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u153_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta cepat mulai mempercepat lajunya setelah meninggalkan peron stasiun.",
        targetHanzi = "高铁 离开 站台 后 开始 明显 加速 。",
        targetPinyin = "Gāotiě líkāi zhàntái hòu kāishǐ míngxiǎn jiāsù .",
        wordChips = listOf("高铁:Gāotiě", "离开:líkāi", "站台:zhàntái", "后:hòu", "开始:kāishǐ", "明显:míngxiǎn", "加速:jiāsù", "。:."),
        correctAnswer = "高铁,离开,站台,后,开始,明显,加速,。",
        audioToSpeak = "高铁离开站台后开始明显加速。"
    ),

    Exercise(
        id = "u153_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s2_p2_m3_1", "加速", "jiāsù", "mempercepat"),
            MatchPairItem("u153_s2_p2_m3_2", "减肥", "jiǎnféi", "menurunkan berat badan"),
            MatchPairItem("u153_s2_p2_m3_3", "计算机", "jìsuànjī", "komputer"),
            MatchPairItem("u153_s2_p2_m3_4", "加深", "jiāshēn", "memperdalam")
        )
    ),

    Exercise(
        id = "u153_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempercepat",
        sentenceWithBlank = "加速 (________)",
        targetHanzi = "加速",
        targetPinyin = "jiāsù",
        correctAnswer = "jiasu",
        keyboardKeys = listOf("j", "i", "a", "s", "u", "n", "f", "e", "h", "g", "o", "c"),
        audioToSpeak = "加速"
    ),

    Exercise(
        id = "u153_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menurunkan berat badan secara sehat membutuhkan kombinasi olahraga rutin dan pola makan seimbang.",
        targetHanzi = "科学 减肥 需要 运动 与 均衡 饮食 结合 。",
        targetPinyin = "Kēxué jiǎnféi xūyào yùndòng yǔ jūnhéng yǐnshí jiéhé .",
        wordChips = listOf("科学:Kēxué", "减肥:jiǎnféi", "需要:xūyào", "运动:yùndòng", "与:yǔ", "均衡:jūnhéng", "饮食:yǐnshí", "结合:jiéhé", "。:."),
        correctAnswer = "科学,减肥,需要,运动,与,均衡,饮食,结合,。",
        illustrationRes = 0,
        audioToSpeak = "科学减肥需要运动与均衡饮食结合。"
    ),

    Exercise(
        id = "u153_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 技术 的 应用 极大 加速 了 数据 统计 的 进程 。",
        targetPinyin = "Xīn jìshù de yìngyòng jídà jiāsù le shùjù tǒngjì de jìnchéng .",
        targetTranslation = "Penerapan teknologi baru sangat mempercepat proses statistik data.",
        correctAnswer = "Xīn jìshù de yìngyòng jídà jiāsù le shùjù tǒngjì de jìnchéng .\n新 技术 的 应用 极大 加速 了 数据 统计 的 进程 。",
        options = listOf(
            "Xīn jìshù de yìngyòng jídà jiāsù le shùjù tǒngjì de jìnchéng .\n新 技术 的 应用 极大 加速 了 数据 统计 的 进程 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "新技术的应用极大加速了数据统计的进程。"
    ),

    Exercise(
        id = "u153_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减肥",
        targetPinyin = "jiǎnféi",
        targetTranslation = "menurunkan berat badan",
        correctAnswer = "menurunkan berat badan",
        audioToSpeak = "减肥",
        pictureOptions = listOf(
            PictureOption("u153_s2_p2_opt7_1", "menurunkan berat badan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u153_s2_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u153_s2_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s2_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u153_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menurunkan berat badan",
        sentenceWithBlank = "减肥 (________)",
        targetHanzi = "减肥",
        targetPinyin = "jiǎnféi",
        correctAnswer = "jianfei",
        keyboardKeys = listOf("j", "i", "a", "n", "f", "e", "s", "u", "h", "g", "o", "c"),
        audioToSpeak = "减肥"
    ),

    Exercise(
        id = "u153_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi menurunkan berat badan, dia mulai berlari setengah jam setiap pagi.",
        targetHanzi = "为了 减肥 ， 他 每天 坚持 晨跑 半 小时 。",
        targetPinyin = "Wèile jiǎnféi , tā měitiān jiānchí chénpǎo bàn xiǎoshí .",
        wordChips = listOf("为了:Wèile", "减肥:jiǎnféi", "，:,", "他:tā", "每天:měitiān", "坚持:jiānchí", "晨跑:chénpǎo", "半:bàn", "小时:xiǎoshí", "。:."),
        correctAnswer = "为了,减肥,，,他,每天,坚持,晨跑,半,小时,。",
        audioToSpeak = "为了减肥，他每天坚持晨跑半小时。"
    ),

    Exercise(
        id = "u153_s2_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "健康 减肥 切忌 盲目 节食 ， 要 保持 营养 平衡 。",
        targetPinyin = "Jiànkāng jiǎnféi qièjì mángmù jiéshí , yào bǎochí yíngyǎng pínghéng .",
        targetTranslation = "Menurunkan berat badan secara sehat pantang diet ekstrem, harus menjaga keseimbangan gizi.",
        correctAnswer = "Jiànkāng jiǎnféi qièjì mángmù jiéshí , yào bǎochí yíngyǎng pínghéng .\n健康 减肥 切忌 盲目 节食 ， 要 保持 营养 平衡 。",
        options = listOf(
            "Jiànkāng jiǎnféi qièjì mángmù jiéshí , yào bǎochí yíngyǎng pínghéng .\n健康 减肥 切忌 盲目 节食 ， 要 保持 营养 平衡 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "健康减肥切忌盲目节食，要保持营养平衡。"
    )
)
