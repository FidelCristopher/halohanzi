package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage1Part1Exercises = listOf(
    Exercise(
        id = "u150_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创造",
        targetPinyin = "chuàngzào",
        targetTranslation = "menciptakan",
        correctAnswer = "menciptakan",
        audioToSpeak = "创造",
        pictureOptions = listOf(
            PictureOption("u150_s1_p1_opt1_1", "menciptakan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u150_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u150_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim muda ini berhasil menciptakan cara belajar baru yang sangat menyenangkan.",
        targetHanzi = "年轻 团队 创造 了 全新 的 学习 方式 。",
        targetPinyin = "Niánqīng tuánduì chuàngzào le quánxīn de xuéxí fāngshì .",
        wordChips = listOf("年轻:Niánqīng", "团队:tuánduì", "创造:chuàngzào", "了:le", "全新:quánxīn", "的:de", "学习:xuéxí", "方式:fāngshì", "。:."),
        correctAnswer = "年轻,团队,创造,了,全新,的,学习,方式,。",
        audioToSpeak = "年轻团队创造了全新的学习方式。"
    ),

    Exercise(
        id = "u150_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s1_p1_m3_1", "创造", "chuàngzào", "menciptakan"),
            MatchPairItem("u150_s1_p1_m3_2", "创作", "chuàngzuò", "berkarya / mencipta karya"),
            MatchPairItem("u150_s1_p1_m3_3", "发表", "fābiǎo", "menerbitkan / mengemukakan"),
            MatchPairItem("u150_s1_p1_m3_4", "发布", "fābù", "merilis / mengumumkan")
        )
    ),

    Exercise(
        id = "u150_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menciptakan",
        sentenceWithBlank = "创造 (________)",
        targetHanzi = "创造",
        targetPinyin = "chuàngzào",
        correctAnswer = "chuangzao",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "z", "o", "f", "b", "i", "e"),
        audioToSpeak = "创造"
    ),

    Exercise(
        id = "u150_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penulis muda itu sedang berkarya menyelesaikan novel fiksi ilmiah pertamanya.",
        targetHanzi = "那 位 作家 正在 创作 一 部 科幻 小说 。",
        targetPinyin = "Nà wèi zuòjiā zhèngzài chuàngzuò yí bù kēhuàn xiǎoshuō .",
        wordChips = listOf("那:Nà", "位:wèi", "作家:zuòjiā", "正在:zhèngzài", "创作:chuàngzuò", "一:yí", "部:bù", "科幻:kēhuàn", "小说:xiǎoshuō", "。:."),
        correctAnswer = "那,位,作家,正在,创作,一,部,科幻,小说,。",
        illustrationRes = 0,
        audioToSpeak = "那位作家正在创作一部科幻小说。"
    ),

    Exercise(
        id = "u150_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "勤劳 的 双手 能 为 社会 创造 巨大 价值 。",
        targetPinyin = "Qínláo de shuāngshǒu néng wèi shèhuì chuàngzào jùdà jiàzhí .",
        targetTranslation = "Tangan yang rajin dapat menciptakan nilai besar bagi masyarakat.",
        correctAnswer = "Qínláo de shuāngshǒu néng wèi shèhuì chuàngzào jùdà jiàzhí .\n勤劳 的 双手 能 为 社会 创造 巨大 价值 。",
        options = listOf(
            "Qínláo de shuāngshǒu néng wèi shèhuì chuàngzào jùdà jiàzhí .\n勤劳 的 双手 能 为 社会 创造 巨大 价值 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "勤劳的双手能为社会创造巨大价值。"
    ),

    Exercise(
        id = "u150_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创作",
        targetPinyin = "chuàngzuò",
        targetTranslation = "berkarya / mencipta karya",
        correctAnswer = "berkarya / mencipta karya",
        audioToSpeak = "创作",
        pictureOptions = listOf(
            PictureOption("u150_s1_p1_opt7_1", "berkarya / mencipta karya", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u150_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u150_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u150_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u150_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkarya / mencipta karya",
        sentenceWithBlank = "创作 (________)",
        targetHanzi = "创作",
        targetPinyin = "chuàngzuò",
        correctAnswer = "chuangzuo",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "z", "o", "f", "b", "i", "e"),
        audioToSpeak = "创作"
    ),

    Exercise(
        id = "u150_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Inspirasi berkarya musik sering kali datang dari pengalaman hidup sehari-hari.",
        targetHanzi = "音乐 创作 灵感 往往 来自 日常 生活 。",
        targetPinyin = "Yīnyuè chuàngzuò línggǎn wǎngwǎng láizì rìcháng shēnghuó .",
        wordChips = listOf("音乐:Yīnyuè", "创作:chuàngzuò", "灵感:línggǎn", "往往:wǎngwǎng", "来自:láizì", "日常:rìcháng", "生活:shēnghuó", "。:."),
        correctAnswer = "音乐,创作,灵感,往往,来自,日常,生活,。",
        audioToSpeak = "音乐创作灵感往往来自日常生活。"
    ),

    Exercise(
        id = "u150_s1_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 首 曲子 是 她 在 旅途 中 独立 创作 完成 的 。",
        targetPinyin = "Zhè shǒu qǔzi shì tā zài lǚtú zhōng dúlì chuàngzuò wánchéng de .",
        targetTranslation = "Lagu ini diciptakan dan diselesaikan sendiri olehnya selama dalam perjalanan.",
        correctAnswer = "Zhè shǒu qǔzi shì tā zài lǚtú zhōng dúlì chuàngzuò wánchéng de .\n这 首 曲子 是 她 在 旅途 中 独立 创作 完成 的 。",
        options = listOf(
            "Zhè shǒu qǔzi shì tā zài lǚtú zhōng dúlì chuàngzuò wánchéng de .\n这 首 曲子 是 她 在 旅途 中 独立 创作 完成 的 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这首曲子是她在旅途中独立创作完成的。"
    )
)

val bab150Stage1Part2Exercises = listOf(
    Exercise(
        id = "u150_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发表",
        targetPinyin = "fābiǎo",
        targetTranslation = "menerbitkan / mengemukakan",
        correctAnswer = "menerbitkan / mengemukakan",
        audioToSpeak = "发表",
        pictureOptions = listOf(
            PictureOption("u150_s1_p2_opt1_1", "menerbitkan / mengemukakan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u150_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u150_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s1_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u150_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam rapat diskusi, setiap anggota bebas mengemukakan gagasan kreatifnya.",
        targetHanzi = "讨论 会 上 每 位 成员 都 可以 发表 看法 。",
        targetPinyin = "Tǎolùn huì shàng měi wèi chéngyuán dōu kěyǐ fābiǎo kànfǎ .",
        wordChips = listOf("讨论:Tǎolùn", "会:huì", "上:shàng", "每:měi", "位:wèi", "成员:chéngyuán", "都:dōu", "可以:kěyǐ", "发表:fābiǎo", "看法:kànfǎ", "。:."),
        correctAnswer = "讨论,会,上,每,位,成员,都,可以,发表,看法,。",
        audioToSpeak = "讨论会上每位成员都可以发表看法。"
    ),

    Exercise(
        id = "u150_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s1_p2_m3_1", "发表", "fābiǎo", "menerbitkan / berpendapat"),
            MatchPairItem("u150_s1_p2_m3_2", "发布", "fābù", "merilis / mengumumkan"),
            MatchPairItem("u150_s1_p2_m3_3", "创造", "chuàngzào", "menciptakan"),
            MatchPairItem("u150_s1_p2_m3_4", "创作", "chuàngzuò", "berkarya")
        )
    ),

    Exercise(
        id = "u150_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerbitkan / mengemukakan",
        sentenceWithBlank = "发表 (________)",
        targetHanzi = "发表",
        targetPinyin = "fābiǎo",
        correctAnswer = "fabiao",
        keyboardKeys = listOf("f", "a", "b", "i", "o", "u", "c", "h", "n", "g", "z", "e"),
        audioToSpeak = "发表"
    ),

    Exercise(
        id = "u150_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan teknologi itu resmi merilis aplikasi edukasi versi terbaru hari ini.",
        targetHanzi = "科技 公司 今天 正式 发布 了 最新 版本 。",
        targetPinyin = "Kējì gōngsī jīntiān zhèngshì fābù le zuìxīn bǎnběn .",
        wordChips = listOf("科技:Kējì", "公司:gōngsī", "今天:jīntiān", "正式:zhèngshì", "发布:fābù", "了:le", "最新:zuìxīn", "版本:bǎnběn", "。:."),
        correctAnswer = "科技,公司,今天,正式,发布,了,最新,版本,。",
        illustrationRes = 0,
        audioToSpeak = "科技公司今天正式发布了最新版本。"
    ),

    Exercise(
        id = "u150_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 创新 研究 成果 在 核心 期刊 上 发表 了 。",
        targetPinyin = "Tā de chuàngxīn yánjiū chéngguǒ zài héxīn qīkān shàng fābiǎo le .",
        targetTranslation = "Hasil riset inovatifnya telah diterbitkan di jurnal ilmiah utama.",
        correctAnswer = "Tā de chuàngxīn yánjiū chéngguǒ zài héxīn qīkān shàng fābiǎo le .\n她 的 创新 研究 成果 在 核心 期刊 上 发表 了 。",
        options = listOf(
            "Tā de chuàngxīn yánjiū chéngguǒ zài héxīn qīkān shàng fābiǎo le .\n她 的 创新 研究 成果 在 核心 期刊 上 发表 了 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "她的创新研究成果在核心期刊上发表了。"
    ),

    Exercise(
        id = "u150_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发布",
        targetPinyin = "fābù",
        targetTranslation = "merilis / mengumumkan",
        correctAnswer = "merilis / mengumumkan",
        audioToSpeak = "发布",
        pictureOptions = listOf(
            PictureOption("u150_s1_p2_opt7_1", "merilis / mengumumkan", "", R.drawable.art_digi_internet, true),
            PictureOption("u150_s1_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u150_s1_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u150_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merilis / mengumumkan",
        sentenceWithBlank = "发布 (________)",
        targetHanzi = "发布",
        targetPinyin = "fābù",
        correctAnswer = "fabu",
        keyboardKeys = listOf("f", "a", "b", "u", "i", "o", "c", "h", "n", "g", "z", "e"),
        audioToSpeak = "发布"
    ),

    Exercise(
        id = "u150_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Badan meteorologi baru saja mengumumkan peringatan hujan lebat sore ini.",
        targetHanzi = "气象 部门 刚刚 发布 了 大雨 预警 。",
        targetPinyin = "Qìxiàng bùmén gānggāng fābù le dàyǔ yùjǐng .",
        wordChips = listOf("气象:Qìxiàng", "部门:bùmén", "刚刚:gānggāng", "发布:fābù", "了:le", "大雨:dàyǔ", "预警:yùjǐng", "。:."),
        correctAnswer = "气象,部门,刚刚,发布,了,大雨,预警,。",
        audioToSpeak = "气象部门刚刚发布了大雨预警。"
    ),

    Exercise(
        id = "u150_s1_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "官方 网站 已经 发布 了 今年 创意 大赛 的 报名 通知 。",
        targetPinyin = "Guānfāng wǎngzhàn yǐjīng fābù le jīnnián chuàngyì dàsài de bàomíng tōngzhī .",
        targetTranslation = "Situs web resmi telah mengumumkan pengumuman pendaftaran lomba kreativitas tahun ini.",
        correctAnswer = "Guānfāng wǎngzhàn yǐjīng fābù le jīnnián chuàngyì dàsài de bàomíng tōngzhī .\n官方 网站 已经 发布 了 今年 创意 大赛 的 报名 通知 。",
        options = listOf(
            "Guānfāng wǎngzhàn yǐjīng fābù le jīnnián chuàngyì dàsài de bàomíng tōngzhī .\n官方 网站 已经 发布 了 今年 创意 大赛 的 报名 通知 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "官方网站已经发布了今年创意大赛的报名通知。"
    )
)
