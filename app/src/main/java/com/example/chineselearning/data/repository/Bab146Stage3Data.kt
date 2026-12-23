package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage3Part1Exercises = listOf(
    Exercise(
        id = "u146_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "论文",
        targetPinyin = "lùnwén",
        targetTranslation = "tesis / makalah ilmiah",
        correctAnswer = "tesis / makalah ilmiah",
        audioToSpeak = "论文",
        pictureOptions = listOf(
            PictureOption("u146_s3_p1_opt1_1", "tesis / makalah ilmiah", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u146_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s3_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u146_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya akhirnya selesai merevisi tesis kelulusan sesuai masukan dosen pembimbing.",
        targetHanzi = "我 终于 按照 导师 意见 修改 完 毕业 论文 。",
        targetPinyin = "Wǒ zhōngyú ànzhào dǎoshī yìjiàn xiūgǎi wán bìyè lùnwén .",
        wordChips = listOf("我:Wǒ", "终于:zhōngyú", "按照:ànzhào", "导师:dǎoshī", "意见:yìjiàn", "修改:xiūgǎi", "完:wán", "毕业:bìyè", "论文:lùnwén", "。:."),
        correctAnswer = "我,终于,按照,导师,意见,修改,完,毕业,论文,。",
        audioToSpeak = "我终于按照导师意见修改完毕业论文。"
    ),

    Exercise(
        id = "u146_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s3_p1_m3_1", "论文", "lùnwén", "tesis / makalah"),
            MatchPairItem("u146_s3_p1_m3_2", "前途", "qiántú", "masa depan / prospek"),
            MatchPairItem("u146_s3_p1_m3_3", "系", "xì", "jurusan / departemen"),
            MatchPairItem("u146_s3_p1_m3_4", "学分", "xuéfēn", "kredit akademik (SKS)")
        )
    ),

    Exercise(
        id = "u146_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tesis / makalah ilmiah",
        sentenceWithBlank = "论文 (________)",
        targetHanzi = "论文",
        targetPinyin = "lùnwén",
        correctAnswer = "lunwen",
        keyboardKeys = listOf("l", "u", "n", "w", "e", "q", "i", "a", "t", "x", "f", "g"),
        audioToSpeak = "论文"
    ),

    Exercise(
        id = "u146_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bidang kecerdasan buatan memiliki prospek perkembangan yang sangat luas.",
        targetHanzi = "人工智能 领域 的 发展 前途 非常 广阔 。",
        targetPinyin = "Réngōngzhìnéng lǐngyù de fāzhǎn qiántú fēicháng guǎngkuò .",
        wordChips = listOf("人工智能:Réngōngzhìnéng", "领域:lǐngyù", "的:de", "发展:fāzhǎn", "前途:qiántú", "非常:fēicháng", "广阔:guǎngkuò", "。:."),
        correctAnswer = "人工智能,领域,的,发展,前途,非常,广阔,。",
        illustrationRes = 0,
        audioToSpeak = "人工智能领域的发展前途非常广阔。"
    ),

    Exercise(
        id = "u146_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 论文 被 国际 知名 期刊 正式 录用 了 。",
        targetPinyin = "Tā de lùnwén bèi guójì zhīmíng qīkān zhèngshì lùyòng le .",
        targetTranslation = "Makalah ilmiahnya resmi diterima oleh jurnal internasional ternama.",
        correctAnswer = "Tā de lùnwén bèi guójì zhīmíng qīkān zhèngshì lùyòng le .\n他 的 论文 被 国际 知名 期刊 正式 录用 了 。",
        options = listOf(
            "Tā de lùnwén bèi guójì zhīmíng qīkān zhèngshì lùyòng le .\n他 的 论文 被 国际 知名 期刊 正式 录用 了 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "他的论文被国际知名期刊正式录用了。"
    ),

    Exercise(
        id = "u146_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前途",
        targetPinyin = "qiántú",
        targetTranslation = "masa depan / prospek",
        correctAnswer = "masa depan / prospek",
        audioToSpeak = "前途",
        pictureOptions = listOf(
            PictureOption("u146_s3_p1_opt7_1", "masa depan / prospek", "", R.drawable.art_gram_future, true),
            PictureOption("u146_s3_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u146_s3_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u146_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa depan / prospek",
        sentenceWithBlank = "前途 (________)",
        targetHanzi = "前途",
        targetPinyin = "qiántú",
        correctAnswer = "qiantu",
        keyboardKeys = listOf("q", "i", "a", "n", "t", "u", "l", "w", "e", "x", "f", "g"),
        audioToSpeak = "前途"
    ),

    Exercise(
        id = "u146_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelajar yang tekun dan kreatif pasti memiliki masa depan yang cerah.",
        targetHanzi = "勤奋 努力 的 年轻人 一定 前途 光明 。",
        targetPinyin = "Qínfèn nǔlì de niánqīngrén yídìng qiántú guāngmíng .",
        wordChips = listOf("勤奋:Qínfèn", "努力:nǔlì", "的:de", "年轻人:niánqīngrén", "一定:yídìng", "前途:qiántú", "光明:guāngmíng", "。:."),
        correctAnswer = "勤奋,努力,的,年轻人,一定,前途,光明,。",
        audioToSpeak = "勤奋努力的年轻人一定前途光明。"
    ),

    Exercise(
        id = "u146_s3_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "选择 专业 时 要 结合 个人 兴趣 与 职业 前途 。",
        targetPinyin = "Xuǎnzé zhuānyè shí yào jiéhé gèrén xìngqù yǔ zhíyè qiántú .",
        targetTranslation = "Saat memilih jurusan, perlu memadukan minat pribadi dan prospek karier.",
        correctAnswer = "Xuǎnzé zhuānyè shí yào jiéhé gèrén xìngqù yǔ zhíyè qiántú .\n选择 专业 时 要 结合 个人 兴趣 与 职业 前途 。",
        options = listOf(
            "Xuǎnzé zhuānyè shí yào jiéhé gèrén xìngqù yǔ zhíyè qiántú .\n选择 专业 时 要 结合 个人 兴趣 与 职业 前途 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "选择专业时要结合个人兴趣与职业前途。"
    )
)

val bab146Stage3Part2Exercises = listOf(
    Exercise(
        id = "u146_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系",
        targetPinyin = "xì",
        targetTranslation = "jurusan / departemen",
        correctAnswer = "jurusan / departemen",
        audioToSpeak = "系",
        pictureOptions = listOf(
            PictureOption("u146_s3_p2_opt1_1", "jurusan / departemen", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u146_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s3_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u146_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuanku adalah mahasiswa berprestasi di jurusan sastra Mandarin.",
        targetHanzi = "我 姐姐 是 中文 系 的 优秀 学生 。",
        targetPinyin = "Wǒ jiějie shì Zhōngwén xì de yōuxiù xuésheng .",
        wordChips = listOf("我:Wǒ", "姐姐:jiějie", "是:shì", "中文:Zhōngwén", "系:xì", "的:de", "优秀:yōuxiù", "学生:xuésheng", "。:."),
        correctAnswer = "我,姐姐,是,中文,系,的,优秀,学生,。",
        audioToSpeak = "我姐姐是中文系的优秀学生。"
    ),

    Exercise(
        id = "u146_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s3_p2_m3_1", "系", "xì", "jurusan / departemen"),
            MatchPairItem("u146_s3_p2_m3_2", "学分", "xuéfēn", "kredit akademik"),
            MatchPairItem("u146_s3_p2_m3_3", "论文", "lùnwén", "tesis / makalah"),
            MatchPairItem("u146_s3_p2_m3_4", "前途", "qiántú", "prospek masa depan")
        )
    ),

    Exercise(
        id = "u146_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jurusan / departemen",
        sentenceWithBlank = "系 (________)",
        targetHanzi = "系",
        targetPinyin = "xì",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "u", "e", "f", "n", "l", "w", "q", "a", "t", "g"),
        audioToSpeak = "系"
    ),

    Exercise(
        id = "u146_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untuk lulus tepat waktu, mahasiswa harus menuntaskan seluruh kredit akademik wajib.",
        targetHanzi = "学生 必须 修 满 规定 学分 才能 顺利 毕业 。",
        targetPinyin = "Xuésheng bìxū xiū mǎn guīdìng xuéfēn cáinéng shùnlì bìyè .",
        wordChips = listOf("学生:Xuésheng", "必须:bìxū", "修:xiū", "满:mǎn", "规定:guīdìng", "学分:xuéfēn", "才能:cáinéng", "顺利:shùnlì", "毕业:bìyè", "。:."),
        correctAnswer = "学生,必须,修,满,规定,学分,才能,顺利,毕业,。",
        illustrationRes = 0,
        audioToSpeak = "学生必须修满规定学分才能顺利毕业。"
    ),

    Exercise(
        id = "u146_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "计算机 系 下周 将 举办 编程 创新 大赛 。",
        targetPinyin = "Jìsuànjī xì xiàzhōu jiāng jǔbàn biānchéng chuàngxīn dàsài .",
        targetTranslation = "Departemen ilmu komputer minggu depan akan mengadakan lomba inovasi pemrograman.",
        correctAnswer = "Jìsuànjī xì xiàzhōu jiāng jǔbàn biānchéng chuàngxīn dàsài .\n计算机 系 下周 将 举办 编程 创新 大赛 。",
        options = listOf(
            "Jìsuànjī xì xiàzhōu jiāng jǔbàn biānchéng chuàngxīn dàsài .\n计算机 系 下周 将 举办 编程 创新 大赛 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "计算机系下周将举办编程创新大赛。"
    ),

    Exercise(
        id = "u146_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学分",
        targetPinyin = "xuéfēn",
        targetTranslation = "kredit akademik (SKS)",
        correctAnswer = "kredit akademik (SKS)",
        audioToSpeak = "学分",
        pictureOptions = listOf(
            PictureOption("u146_s3_p2_opt7_1", "kredit akademik (SKS)", "", R.drawable.art_eval_trophy, true),
            PictureOption("u146_s3_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u146_s3_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s3_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u146_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kredit akademik (SKS)",
        sentenceWithBlank = "学分 (________)",
        targetHanzi = "学分",
        targetPinyin = "xuéfēn",
        correctAnswer = "xuefen",
        keyboardKeys = listOf("x", "u", "e", "f", "n", "i", "l", "w", "q", "a", "t", "g"),
        audioToSpeak = "学分"
    ),

    Exercise(
        id = "u146_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mata kuliah pilihan ini bernilai tiga kredit akademik dan sangat disukai mahasiswa.",
        targetHanzi = "这 门 选修 课 有 三 个 学分 。",
        targetPinyin = "Zhè mén xuǎnxiū kè yǒu sān ge xuéfēn .",
        wordChips = listOf("这:Zhè", "门:mén", "选修:xuǎnxiū", "课:kè", "有:yǒu", "三:sān", "个:ge", "学分:xuéfēn", "。:."),
        correctAnswer = "这,门,选修,课,有,三,个,学分,。",
        audioToSpeak = "这门选修课有三个学分。"
    ),

    Exercise(
        id = "u146_s3_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "本 学期 我 选修 了 物理 系 的 两 门 高阶 课程 。",
        targetPinyin = "Běn xuéqī wǒ xuǎnxiū le wùlǐ xì de liǎng mén gāojiē kèchéng .",
        targetTranslation = "Semester ini saya mengambil dua mata kuliah tingkat lanjut di departemen fisika.",
        correctAnswer = "Běn xuéqī wǒ xuǎnxiū le wùlǐ xì de liǎng mén gāojiē kèchéng .\n本 学期 我 选修 了 物理 系 的 两 门 高阶 课程 。",
        options = listOf(
            "Běn xuéqī wǒ xuǎnxiū le wùlǐ xì de liǎng mén gāojiē kèchéng .\n本 学期 我 选修 了 物理 系 的 两 门 高阶 课程 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "本学期我选修了物理系的两门高阶课程。"
    )
)
