package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage3Part1Exercises = listOf(
    Exercise(
        id = "u147_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "构成",
        targetPinyin = "gòuchéng",
        targetTranslation = "membentuk / komposisi",
        correctAnswer = "membentuk / komposisi",
        audioToSpeak = "构成",
        pictureOptions = listOf(
            PictureOption("u147_s3_p1_opt1_1", "membentuk / komposisi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u147_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u147_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s3_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u147_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebuah artikel utuh dibentuk oleh pendahuluan, isi, dan kesimpulan.",
        targetHanzi = "完整 文章 由 开头 、 正文 和 结尾 构成 。",
        targetPinyin = "Wánzhěng wénzhāng yóu kāitóu , zhèngwén hé jiéwěi gòuchéng .",
        wordChips = listOf("完整:Wánzhěng", "文章:wénzhāng", "由:yóu", "开头:kāitóu", "、:,", "正文:zhèngwén", "和:hé", "结尾:jiéwěi", "构成:gòuchéng", "。:."),
        correctAnswer = "完整,文章,由,开头,、,正文,和,结尾,构成,。",
        audioToSpeak = "完整文章由开头、正文和结尾构成。"
    ),

    Exercise(
        id = "u147_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s3_p1_m3_1", "构成", "gòuchéng", "membentuk / komposisi"),
            MatchPairItem("u147_s3_p1_m3_2", "话题", "huàtí", "topik bahasan"),
            MatchPairItem("u147_s3_p1_m3_3", "记录", "jìlù", "mencatat / catatan"),
            MatchPairItem("u147_s3_p1_m3_4", "结构", "jiégòu", "struktur")
        )
    ),

    Exercise(
        id = "u147_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membentuk / komposisi",
        sentenceWithBlank = "构成 (________)",
        targetHanzi = "构成",
        targetPinyin = "gòuchéng",
        correctAnswer = "goucheng",
        keyboardKeys = listOf("g", "o", "u", "c", "h", "e", "n", "a", "t", "i", "j", "l"),
        audioToSpeak = "构成"
    ),

    Exercise(
        id = "u147_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Topik diskusi kelas membaca hari ini sangat dekat dengan kehidupan sehari-hari.",
        targetHanzi = "今天 读书 会 的 讨论 话题 非常 贴近 生活 。",
        targetPinyin = "Jīntiān dúshū huì de tǎolùn huàtí fēicháng tiējìn shēnghuó .",
        wordChips = listOf("今天:Jīntiān", "读书:dúshū", "会:huì", "的:de", "讨论:tǎolùn", "话题:huàtí", "非常:fēicháng", "贴近:tiējìn", "生活:shēnghuó", "。:."),
        correctAnswer = "今天,读书,会,的,讨论,话题,非常,贴近,生活,。",
        illustrationRes = 0,
        audioToSpeak = "今天读书会的讨论话题非常贴近生活。"
    ),

    Exercise(
        id = "u147_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "几 个 彼此 呼应 的 段落 构成 了 严密 的 论证 。",
        targetPinyin = "Jǐ ge bǐcǐ hūyìng de duànluò gòuchéng le yánmì de lùnzhèng .",
        targetTranslation = "Beberapa paragraf yang saling terkait membentuk argumen yang ketat.",
        correctAnswer = "Jǐ ge bǐcǐ hūyìng de duànluò gòuchéng le yánmì de lùnzhèng .\n几 个 彼此 呼应 的 段落 构成 了 严密 的 论证 。",
        options = listOf(
            "Jǐ ge bǐcǐ hūyìng de duànluò gòuchéng le yánmì de lùnzhèng .\n几 个 彼此 呼应 的 段落 构成 了 严密 的 论证 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "几个彼此呼应的段落构成了严密的论证。"
    ),

    Exercise(
        id = "u147_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话题",
        targetPinyin = "huàtí",
        targetTranslation = "topik bahasan",
        correctAnswer = "topik bahasan",
        audioToSpeak = "话题",
        pictureOptions = listOf(
            PictureOption("u147_s3_p1_opt7_1", "topik bahasan", "", R.drawable.art_two_friends, true),
            PictureOption("u147_s3_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u147_s3_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u147_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "topik bahasan",
        sentenceWithBlank = "话题 (________)",
        targetHanzi = "话题",
        targetPinyin = "huàtí",
        correctAnswer = "huati",
        keyboardKeys = listOf("h", "u", "a", "t", "i", "g", "o", "c", "e", "n", "j", "l"),
        audioToSpeak = "话题"
    ),

    Exercise(
        id = "u147_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita kembali ke topik utama esai dan tidak melebar ke mana-mana.",
        targetHanzi = "我们 回到 主要 话题 ， 不要 跑题 。",
        targetPinyin = "Wǒmen huídào zhǔyào huàtí , búyào pǎotí .",
        wordChips = listOf("我们:Wǒmen", "回到:huídào", "主要:zhǔyào", "话题:huàtí", "，:,", "不要:búyào", "跑题:pǎotí", "。:."),
        correctAnswer = "我们,回到,主要,话题,，,不要,跑题,。",
        audioToSpeak = "我们回到主要话题，不要跑题。"
    ),

    Exercise(
        id = "u147_s3_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "环保 与 科技 已 成为 作文 考试 的 热门 话题 。",
        targetPinyin = "Huánbǎo yǔ kējì yǐ chéngwéi zuòwén kǎoshì de rèmén huàtí .",
        targetTranslation = "Lingkungan hidup dan teknologi telah menjadi topik hangat dalam ujian mengarang.",
        correctAnswer = "Huánbǎo yǔ kējì yǐ chéngwéi zuòwén kǎoshì de rèmén huàtí .\n环保 与 科技 已 成为 作文 考试 的 热门 话题 。",
        options = listOf(
            "Huánbǎo yǔ kējì yǐ chéngwéi zuòwén kǎoshì de rèmén huàtí .\n环保 与 科技 已 成为 作文 考试 的 热门 话题 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "环保与科技已成为作文考试的热门话题。"
    )
)

val bab147Stage3Part2Exercises = listOf(
    Exercise(
        id = "u147_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记录",
        targetPinyin = "jìlù",
        targetTranslation = "mencatat / catatan",
        correctAnswer = "mencatat / catatan",
        audioToSpeak = "记录",
        pictureOptions = listOf(
            PictureOption("u147_s3_p2_opt1_1", "mencatat / catatan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u147_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s3_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u147_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya terbiasa mencatat kalimat bagus dan inspirasi menulis di buku catatan.",
        targetHanzi = "我 习惯 在 本子 上 记录 好 句子 。",
        targetPinyin = "Wǒ xíguàn zài běnzi shàng jìlù hǎo jùzi .",
        wordChips = listOf("我:Wǒ", "习惯:xíguàn", "在:zài", "本子:běnzi", "上:shàng", "记录:jìlù", "好:hǎo", "句子:jùzi", "。:."),
        correctAnswer = "我,习惯,在,本子,上,记录,好,句子,。",
        audioToSpeak = "我习惯在本子上记录好句子。"
    ),

    Exercise(
        id = "u147_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s3_p2_m3_1", "记录", "jìlù", "mencatat / catatan"),
            MatchPairItem("u147_s3_p2_m3_2", "结构", "jiégòu", "struktur"),
            MatchPairItem("u147_s3_p2_m3_3", "构成", "gòuchéng", "membentuk"),
            MatchPairItem("u147_s3_p2_m3_4", "话题", "huàtí", "topik bahasan")
        )
    ),

    Exercise(
        id = "u147_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencatat / catatan",
        sentenceWithBlank = "记录 (________)",
        targetHanzi = "记录",
        targetPinyin = "jìlù",
        correctAnswer = "jilu",
        keyboardKeys = listOf("j", "i", "l", "u", "e", "g", "o", "h", "a", "t", "c", "n"),
        audioToSpeak = "记录"
    ),

    Exercise(
        id = "u147_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Struktur esai ini sangat rapi sehingga gagasan utamanya mudah dipahami pembaca.",
        targetHanzi = "这 篇 作文 结构 清晰 ， 读者 一目了然 。",
        targetPinyin = "Zhè piān zuòwén jiégòu qīngxī , dúzhě yímùliǎorán .",
        wordChips = listOf("这:Zhè", "篇:piān", "作文:zuòwén", "结构:jiégòu", "清晰:qīngxī", "，:,", "读者:dúzhě", "一目了然:yímùliǎorán", "。:."),
        correctAnswer = "这,篇,作文,结构,清晰,，,读者,一目了然,。",
        illustrationRes = 0,
        audioToSpeak = "这篇作文结构清晰，读者一目了然。"
    ),

    Exercise(
        id = "u147_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 日记 真实 记录 了 她 在 大学 四 年 的 成长 。",
        targetPinyin = "Zhè běn rìjì zhēnshí jìlù le tā zài dàxué sì nián de chéngzhǎng .",
        targetTranslation = "Buku harian ini mencatat dengan jujur pertumbuhannya selama empat tahun kuliah.",
        correctAnswer = "Zhè běn rìjì zhēnshí jìlù le tā zài dàxué sì nián de chéngzhǎng .\n这 本 日记 真实 记录 了 她 在 大学 四 年 的 成长 。",
        options = listOf(
            "Zhè běn rìjì zhēnshí jìlù le tā zài dàxué sì nián de chéngzhǎng .\n这 本 日记 真实 记录 了 她 在 大学 四 年 的 成长 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这本日记真实记录了她在大学四年的成长。"
    ),

    Exercise(
        id = "u147_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结构",
        targetPinyin = "jiégòu",
        targetTranslation = "struktur",
        correctAnswer = "struktur",
        audioToSpeak = "结构",
        pictureOptions = listOf(
            PictureOption("u147_s3_p2_opt7_1", "struktur", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u147_s3_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u147_s3_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s3_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u147_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "struktur",
        sentenceWithBlank = "结构 (________)",
        targetHanzi = "结构",
        targetPinyin = "jiégòu",
        correctAnswer = "jiegou",
        keyboardKeys = listOf("j", "i", "e", "g", "o", "u", "l", "h", "a", "t", "c", "n"),
        audioToSpeak = "结构"
    ),

    Exercise(
        id = "u147_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menganalisis struktur kalimat panjang membantu meningkatkan kecepatan membaca.",
        targetHanzi = "分析 长 句子 结构 能 提高 阅读 速度 。",
        targetPinyin = "Fēnxī cháng jùzi jiégòu néng tígāo yuèdú sùdù .",
        wordChips = listOf("分析:Fēnxī", "长:cháng", "句子:jùzi", "结构:jiégòu", "能:néng", "提高:tígāo", "阅读:yuèdú", "速度:sùdù", "。:."),
        correctAnswer = "分析,长,句子,结构,能,提高,阅读,速度,。",
        audioToSpeak = "分析长句子结构能提高阅读速度。"
    ),

    Exercise(
        id = "u147_s3_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "先 理清 文章 的 整体 结构 ， 再 记录 关键 信息 。",
        targetPinyin = "Xiān lǐqīng wénzhāng de zhěngtǐ jiégòu , zài jìlù guānjiàn xìnxī .",
        targetTranslation = "Pahami struktur keseluruhan artikel dulu, lalu catat informasi pentingnya.",
        correctAnswer = "Xiān lǐqīng wénzhāng de zhěngtǐ jiégòu , zài jìlù guānjiàn xìnxī .\n先 理清 文章 的 整体 结构 ， 再 记录 关键 信息 。",
        options = listOf(
            "Xiān lǐqīng wénzhāng de zhěngtǐ jiégòu , zài jìlù guānjiàn xìnxī .\n先 理清 文章 的 整体 结构 ， 再 记录 关键 信息 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "先理清文章的整体结构，再记录关键信息。"
    )
)
