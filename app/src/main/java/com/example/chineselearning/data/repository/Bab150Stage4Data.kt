package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage4Part1Exercises = listOf(
    Exercise(
        id = "u150_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思想",
        targetPinyin = "sīxiǎng",
        targetTranslation = "pikiran / gagasan",
        correctAnswer = "pikiran / gagasan",
        audioToSpeak = "思想",
        pictureOptions = listOf(
            PictureOption("u150_s4_p1_opt1_1", "pikiran / gagasan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u150_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u150_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertukaran gagasan antar anggota tim melahirkan banyak ide segar.",
        targetHanzi = "团队 成员 交流 思想 产生 了 许多 灵感 。",
        targetPinyin = "Tuánduì chéngyuán jiāoliú sīxiǎng chǎnshēng le xǔduō línggǎn .",
        wordChips = listOf("团队:Tuánduì", "成员:chéngyuán", "交流:jiāoliú", "思想:sīxiǎng", "产生:chǎnshēng", "了:le", "许多:xǔduō", "灵感:línggǎn", "。:."),
        correctAnswer = "团队,成员,交流,思想,产生,了,许多,灵感,。",
        audioToSpeak = "团队成员交流思想产生了许多灵感。"
    ),

    Exercise(
        id = "u150_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s4_p1_m3_1", "思想", "sīxiǎng", "pikiran / gagasan"),
            MatchPairItem("u150_s4_p1_m3_2", "随意", "suíyì", "sesuka hati / santai"),
            MatchPairItem("u150_s4_p1_m3_3", "提问", "tíwèn", "mengajukan pertanyaan"),
            MatchPairItem("u150_s4_p1_m3_4", "问卷", "wènjuàn", "kuesioner / angket")
        )
    ),

    Exercise(
        id = "u150_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pikiran / gagasan",
        sentenceWithBlank = "思想 (________)",
        targetHanzi = "思想",
        targetPinyin = "sīxiǎng",
        correctAnswer = "sixiang",
        keyboardKeys = listOf("s", "i", "x", "a", "n", "g", "u", "y", "t", "w", "e", "j"),
        audioToSpeak = "思想"
    ),

    Exercise(
        id = "u150_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di perpustakaan umum, kita tidak boleh berbicara dengan keras sesuka hati.",
        targetHanzi = "在 图书馆 里 不 能 随意 大声 说话 。",
        targetPinyin = "Zài túshūguǎn lǐ bù néng suíyì dàshēng shuōhuà .",
        wordChips = listOf("在:Zài", "图书馆:túshūguǎn", "里:lǐ", "不:bù", "能:néng", "随意:suíyì", "大声:dàshēng", "说话:shuōhuà", "。:."),
        correctAnswer = "在,图书馆,里,不,能,随意,大声,说话,。",
        illustrationRes = 0,
        audioToSpeak = "在图书馆里不能随意大声说话。"
    ),

    Exercise(
        id = "u150_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 经典 著作 深刻 体现 了 古代 哲学 思想 。",
        targetPinyin = "Zhè bù jīngdiǎn zhùzuò shēnkè tǐxiàn le gǔdài zhéxué sīxiǎng .",
        targetTranslation = "Karya klasik ini mencerminkan gagasan filsafat kuno secara mendalam.",
        correctAnswer = "Zhè bù jīngdiǎn zhùzuò shēnkè tǐxiàn le gǔdài zhéxué sīxiǎng .\n这 部 经典 著作 深刻 体现 了 古代 哲学 思想 。",
        options = listOf(
            "Zhè bù jīngdiǎn zhùzuò shēnkè tǐxiàn le gǔdài zhéxué sīxiǎng .\n这 部 经典 著作 深刻 体现 了 古代 哲学 思想 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这部经典著作深刻体现了古代哲学思想。"
    ),

    Exercise(
        id = "u150_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随意",
        targetPinyin = "suíyì",
        targetTranslation = "sesuka hati / santai",
        correctAnswer = "sesuka hati / santai",
        audioToSpeak = "随意",
        pictureOptions = listOf(
            PictureOption("u150_s4_p1_opt7_1", "sesuka hati / santai", "", R.drawable.art_rel_care, true),
            PictureOption("u150_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u150_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u150_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u150_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesuka hati / santai",
        sentenceWithBlank = "随意 (________)",
        targetHanzi = "随意",
        targetPinyin = "suíyì",
        correctAnswer = "suiyi",
        keyboardKeys = listOf("s", "u", "i", "y", "x", "a", "n", "g", "t", "w", "e", "j"),
        audioToSpeak = "随意"
    ),

    Exercise(
        id = "u150_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana diskusi kreatif ini sangat santai, silakan sampaikan ide sesuka hatimu.",
        targetHanzi = "讨论 氛围 轻松 ， 请 大家 随意 发言 。",
        targetPinyin = "Tǎolùn fēnwéi qīngsōng , qǐng dàjiā suíyì fāyán .",
        wordChips = listOf("讨论:Tǎolùn", "氛围:fēnwéi", "轻松:qīngsōng", "，:,", "请:qǐng", "大家:dàjiā", "随意:suíyì", "发言:fāyán", "。:."),
        correctAnswer = "讨论,氛围,轻松,，,请,大家,随意,发言,。",
        audioToSpeak = "讨论氛围轻松，请大家随意发言。"
    ),

    Exercise(
        id = "u150_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "科学 实验 数据 必须 真实 ， 绝 不 能 随意 修改 。",
        targetPinyin = "Kēxué shíyàn shùjù bìxū zhēnshí , jué bù néng suíyì xiūgǎi .",
        targetTranslation = "Data eksperimen ilmiah harus asli dan sama sekali tidak boleh diubah sesuka hati.",
        correctAnswer = "Kēxué shíyàn shùjù bìxū zhēnshí , jué bù néng suíyì xiūgǎi .\n科学 实验 数据 必须 真实 ， 绝 不 能 随意 修改 。",
        options = listOf(
            "Kēxué shíyàn shùjù bìxū zhēnshí , jué bù néng suíyì xiūgǎi .\n科学 实验 数据 必须 真实 ， 绝 不 能 随意 修改 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "科学实验数据必须真实，绝不能随意修改。"
    )
)

val bab150Stage4Part2Exercises = listOf(
    Exercise(
        id = "u150_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提问",
        targetPinyin = "tíwèn",
        targetTranslation = "mengajukan pertanyaan",
        correctAnswer = "mengajukan pertanyaan",
        audioToSpeak = "提问",
        pictureOptions = listOf(
            PictureOption("u150_s4_p2_opt1_1", "mengajukan pertanyaan", "", R.drawable.art_log_question, true),
            PictureOption("u150_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u150_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s4_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u150_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru mendorong para siswa agar berani mengangkat tangan dan mengajukan pertanyaan di kelas.",
        targetHanzi = "老师 鼓励 学生 在 课堂 上 积极 提问 。",
        targetPinyin = "Lǎoshī gǔlì xuésheng zài kètáng shàng jījí tíwèn .",
        wordChips = listOf("老师:Lǎoshī", "鼓励:gǔlì", "学生:xuésheng", "在:zài", "课堂:kètáng", "上:shàng", "积极:jījí", "提问:tíwèn", "。:."),
        correctAnswer = "老师,鼓励,学生,在,课堂,上,积极,提问,。",
        audioToSpeak = "老师鼓励学生在课堂上积极提问。"
    ),

    Exercise(
        id = "u150_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s4_p2_m3_1", "提问", "tíwèn", "mengajukan pertanyaan"),
            MatchPairItem("u150_s4_p2_m3_2", "问卷", "wènjuàn", "kuesioner / angket"),
            MatchPairItem("u150_s4_p2_m3_3", "思想", "sīxiǎng", "pikiran / gagasan"),
            MatchPairItem("u150_s4_p2_m3_4", "随意", "suíyì", "sesuka hati")
        )
    ),

    Exercise(
        id = "u150_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengajukan pertanyaan",
        sentenceWithBlank = "提问 (________)",
        targetHanzi = "提问",
        targetPinyin = "tíwèn",
        correctAnswer = "tiwen",
        keyboardKeys = listOf("t", "i", "w", "e", "n", "j", "u", "a", "s", "x", "g", "y"),
        audioToSpeak = "提问"
    ),

    Exercise(
        id = "u150_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon luangkan tiga menit untuk mengisi kuesioner survei kepuasan pengguna ini.",
        targetHanzi = "请 花 三 分钟 填写 这 份 调查 问卷 。",
        targetPinyin = "Qǐng huā sān fēnzhōng tiánxiě zhè fèn diàochá wènjuàn .",
        wordChips = listOf("请:Qǐng", "花:huā", "三:sān", "分钟:fēnzhōng", "填写:tiánxiě", "这:zhè", "份:fèn", "调查:diàochá", "问卷:wènjuàn", "。:."),
        correctAnswer = "请,花,三,分钟,填写,这,份,调查,问卷,。",
        illustrationRes = 0,
        audioToSpeak = "请花三分钟填写这份调查问卷。"
    ),

    Exercise(
        id = "u150_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "讲座 结束 后 还 有 十五 分钟 的 现场 提问 环节 。",
        targetPinyin = "Jiǎngzuò jiéshù hòu hái yǒu shíwǔ fēnzhōng de xiànchǎng tíwèn huánjié .",
        targetTranslation = "Setelah seminar berakhir masih ada sesi tanya jawab langsung selama lima belas menit.",
        correctAnswer = "Jiǎngzuò jiéshù hòu hái yǒu shíwǔ fēnzhōng de xiànchǎng tíwèn huánjié .\n讲座 结束 后 还 有 十五 分钟 的 现场 提问 环节 。",
        options = listOf(
            "Jiǎngzuò jiéshù hòu hái yǒu shíwǔ fēnzhōng de xiànchǎng tíwèn huánjié .\n讲座 结束 后 还 有 十五 分钟 的 现场 提问 环节 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "讲座结束后还有十五分钟的现场提问环节。"
    ),

    Exercise(
        id = "u150_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "问卷",
        targetPinyin = "wènjuàn",
        targetTranslation = "kuesioner / angket",
        correctAnswer = "kuesioner / angket",
        audioToSpeak = "问卷",
        pictureOptions = listOf(
            PictureOption("u150_s4_p2_opt7_1", "kuesioner / angket", "", R.drawable.art_work_clipboard, true),
            PictureOption("u150_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u150_s4_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s4_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u150_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuesioner / angket",
        sentenceWithBlank = "问卷 (________)",
        targetHanzi = "问卷",
        targetPinyin = "wènjuàn",
        correctAnswer = "wenjuan",
        keyboardKeys = listOf("w", "e", "n", "j", "u", "a", "t", "i", "s", "x", "g", "y"),
        audioToSpeak = "问卷"
    ),

    Exercise(
        id = "u150_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mengumpulkan lima ratus kuesioner yang valid untuk menganalisis kebutuhan pelajar.",
        targetHanzi = "我们 回收 了 五百 份 有效 问卷 。",
        targetPinyin = "Wǒmen huíshōu le wǔbǎi fèn yǒuxiào wènjuàn .",
        wordChips = listOf("我们:Wǒmen", "回收:huíshōu", "了:le", "五百:wǔbǎi", "份:fèn", "有效:yǒuxiào", "问卷:wènjuàn", "。:."),
        correctAnswer = "我们,回收,了,五百,份,有效,问卷,。",
        audioToSpeak = "我们回收了五百份有效问卷。"
    ),

    Exercise(
        id = "u150_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "设计 调查 问卷 时 ， 提问 方式 应当 简洁 明了 。",
        targetPinyin = "Shèjì diàochá wènjuàn shí , tíwèn fāngshì yīngdāng jiǎnjié míngliǎo .",
        targetTranslation = "Saat merancang kuesioner survei, cara mengajukan pertanyaan hendaknya ringkas dan jelas.",
        correctAnswer = "Shèjì diàochá wènjuàn shí , tíwèn fāngshì yīngdāng jiǎnjié míngliǎo .\n设计 调查 问卷 时 ， 提问 方式 应当 简洁 明了 。",
        options = listOf(
            "Shèjì diàochá wènjuàn shí , tíwèn fāngshì yīngdāng jiǎnjié míngliǎo .\n设计 调查 问卷 时 ， 提问 方式 应当 简洁 明了 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "设计调查问卷时，提问方式应当简洁明了。"
    )
)
