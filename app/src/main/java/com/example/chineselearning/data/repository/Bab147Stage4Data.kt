package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage4Part1Exercises = listOf(
    Exercise(
        id = "u147_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看",
        targetPinyin = "kān",
        targetTranslation = "menjaga / mengawasi",
        correctAnswer = "menjaga / mengawasi",
        audioToSpeak = "看",
        pictureOptions = listOf(
            PictureOption("u147_s4_p1_opt1_1", "menjaga / mengawasi", "", R.drawable.art_rel_care, true),
            PictureOption("u147_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u147_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u147_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bantu jaga tas dan bukuku sebentar di ruang baca perpustakaan.",
        targetHanzi = "请 帮 我 看 一下 书包 和 笔记本 。",
        targetPinyin = "Qǐng bāng wǒ kān yíxià shūbāo hé bǐjìběn .",
        wordChips = listOf("请:Qǐng", "帮:bāng", "我:wǒ", "看:kān", "一下:yíxià", "书包:shūbāo", "和:hé", "笔记本:bǐjìběn", "。:."),
        correctAnswer = "请,帮,我,看,一下,书包,和,笔记本,。",
        audioToSpeak = "请帮我看一下书包和笔记本。"
    ),

    Exercise(
        id = "u147_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s4_p1_m3_1", "看", "kān", "menjaga / mengawasi"),
            MatchPairItem("u147_s4_p1_m3_2", "念", "niàn", "membaca lantang"),
            MatchPairItem("u147_s4_p1_m3_3", "特殊", "tèshū", "khusus / istimewa"),
            MatchPairItem("u147_s4_p1_m3_4", "写作", "xiězuò", "menulis / mengarang")
        )
    ),

    Exercise(
        id = "u147_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjaga / mengawasi",
        sentenceWithBlank = "看 (________)",
        targetHanzi = "看",
        targetPinyin = "kān",
        correctAnswer = "kan",
        keyboardKeys = listOf("k", "a", "n", "i", "t", "e", "s", "h", "u", "x", "z", "o"),
        audioToSpeak = "看"
    ),

    Exercise(
        id = "u147_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru meminta para siswa membaca lantang paragraf pertama teks bacaan.",
        targetHanzi = "老师 请 同学们 大声 念 课文 第一 段 。",
        targetPinyin = "Lǎoshī qǐng tóngxuémen dàshēng niàn kèwén dìyī duàn .",
        wordChips = listOf("老师:Lǎoshī", "请:qǐng", "同学们:tóngxuémen", "大声:dàshēng", "念:niàn", "课文:kèwén", "第一:dìyī", "段:duàn", "。:."),
        correctAnswer = "老师,请,同学们,大声,念,课文,第一,段,。",
        illustrationRes = 0,
        audioToSpeak = "老师请同学们大声念课文第一段。"
    ),

    Exercise(
        id = "u147_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "管理员 每天 认真 看管 阅览室 里 的 珍贵 古籍 。",
        targetPinyin = "Guǎnlǐyuán měitiān rènzhēn kānguǎn yuèlǎnshì lǐ de zhēnguì gǔjí .",
        targetTranslation = "Petugas setiap hari menjaga dengan teliti kitab kuno berharga di ruang baca.",
        correctAnswer = "Guǎnlǐyuán měitiān rènzhēn kānguǎn yuèlǎnshì lǐ de zhēnguì gǔjí .\n管理员 每天 认真 看管 阅览室 里 的 珍贵 古籍 。",
        options = listOf(
            "Guǎnlǐyuán měitiān rènzhēn kānguǎn yuèlǎnshì lǐ de zhēnguì gǔjí .\n管理员 每天 认真 看管 阅览室 里 的 珍贵 古籍 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "管理员每天认真看管阅览室里的珍贵古籍。"
    ),

    Exercise(
        id = "u147_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "念",
        targetPinyin = "niàn",
        targetTranslation = "membaca lantang",
        correctAnswer = "membaca lantang",
        audioToSpeak = "念",
        pictureOptions = listOf(
            PictureOption("u147_s4_p1_opt7_1", "membaca lantang", "", R.drawable.art_edu_study, true),
            PictureOption("u147_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u147_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u147_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaca lantang",
        sentenceWithBlank = "念 (________)",
        targetHanzi = "念",
        targetPinyin = "niàn",
        correctAnswer = "nian",
        keyboardKeys = listOf("n", "i", "a", "k", "t", "e", "s", "h", "u", "x", "z", "o"),
        audioToSpeak = "念"
    ),

    Exercise(
        id = "u147_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap pagi dia membaca lantang puisi Mandarin selama sepuluh menit untuk melatih lafal.",
        targetHanzi = "他 每天 早晨 念 十 分钟 中文 诗 。",
        targetPinyin = "Tā měitiān zǎochén niàn shí fēnzhōng Zhōngwén shī .",
        wordChips = listOf("他:Tā", "每天:měitiān", "早晨:zǎochén", "念:niàn", "十:shí", "分钟:fēnzhōng", "中文:Zhōngwén", "诗:shī", "。:."),
        correctAnswer = "他,每天,早晨,念,十,分钟,中文,诗,。",
        audioToSpeak = "他每天早晨念十分钟中文诗。"
    ),

    Exercise(
        id = "u147_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 这 个 生词 再 念 一 遍 给 大家 听 。",
        targetPinyin = "Qǐng bǎ zhè ge shēngcí zài niàn yí biàn gěi dàjiā tīng .",
        targetTranslation = "Tolong baca lantang kosakata baru ini sekali lagi agar semua orang mendengarnya.",
        correctAnswer = "Qǐng bǎ zhè ge shēngcí zài niàn yí biàn gěi dàjiā tīng .\n请 把 这 个 生词 再 念 一 遍 给 大家 听 。",
        options = listOf(
            "Qǐng bǎ zhè ge shēngcí zài niàn yí biàn gěi dàjiā tīng .\n请 把 这 个 生词 再 念 一 遍 给 大家 听 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "请把这个生词再念一遍给大家听。"
    )
)

val bab147Stage4Part2Exercises = listOf(
    Exercise(
        id = "u147_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特殊",
        targetPinyin = "tèshū",
        targetTranslation = "khusus / istimewa",
        correctAnswer = "khusus / istimewa",
        audioToSpeak = "特殊",
        pictureOptions = listOf(
            PictureOption("u147_s4_p2_opt1_1", "khusus / istimewa", "", R.drawable.art_etq_gift, true),
            PictureOption("u147_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s4_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u147_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penggunaan kata ini dalam konteks klasik memiliki makna yang khusus.",
        targetHanzi = "这 个 词 在 语境 中 有 特殊 含义 。",
        targetPinyin = "Zhè ge cí zài yǔjìng zhōng yǒu tèshū hányì .",
        wordChips = listOf("这:Zhè", "个:ge", "词:cí", "在:zài", "语境:yǔjìng", "中:zhōng", "有:yǒu", "特殊:tèshū", "含义:hányì", "。:."),
        correctAnswer = "这,个,词,在,语境,中,有,特殊,含义,。",
        audioToSpeak = "这个词在语境中有特殊含义。"
    ),

    Exercise(
        id = "u147_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s4_p2_m3_1", "特殊", "tèshū", "khusus / istimewa"),
            MatchPairItem("u147_s4_p2_m3_2", "写作", "xiězuò", "menulis / mengarang"),
            MatchPairItem("u147_s4_p2_m3_3", "看", "kān", "menjaga"),
            MatchPairItem("u147_s4_p2_m3_4", "念", "niàn", "membaca lantang")
        )
    ),

    Exercise(
        id = "u147_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khusus / istimewa",
        sentenceWithBlank = "特殊 (________)",
        targetHanzi = "特殊",
        targetPinyin = "tèshū",
        correctAnswer = "teshu",
        keyboardKeys = listOf("t", "e", "s", "h", "u", "x", "i", "z", "o", "k", "a", "n"),
        audioToSpeak = "特殊"
    ),

    Exercise(
        id = "u147_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak membaca buku bermutu sangat membantu meningkatkan keterampilan menulis.",
        targetHanzi = "多 读 好 书 对 提升 写作 水平 很 有 帮助 。",
        targetPinyin = "Duō dú hǎo shū duì tíshēng xiězuò shuǐpíng hěn yǒu bāngzhù .",
        wordChips = listOf("多:Duō", "读:dú", "好:hǎo", "书:shū", "对:duì", "提升:tíshēng", "写作:xiězuò", "水平:shuǐpíng", "很:hěn", "有:yǒu", "帮助:bāngzhù", "。:."),
        correctAnswer = "多,读,好,书,对,提升,写作,水平,很,有,帮助,。",
        illustrationRes = 0,
        audioToSpeak = "多读好书对提升写作水平很有帮助。"
    ),

    Exercise(
        id = "u147_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 纪念 册 对 全 班 同学 都 有 特殊 意义 。",
        targetPinyin = "Zhè běn jìniàn cè duì quán bān tóngxué dōu yǒu tèshū yìyì .",
        targetTranslation = "Buku kenangan ini memiliki makna istimewa bagi seluruh teman sekelas.",
        correctAnswer = "Zhè běn jìniàn cè duì quán bān tóngxué dōu yǒu tèshū yìyì .\n这 本 纪念 册 对 全 班 同学 都 有 特殊 意义 。",
        options = listOf(
            "Zhè běn jìniàn cè duì quán bān tóngxué dōu yǒu tèshū yìyì .\n这 本 纪念 册 对 全 班 同学 都 有 特殊 意义 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这本纪念册对全班同学都有特殊意义。"
    ),

    Exercise(
        id = "u147_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "写作",
        targetPinyin = "xiězuò",
        targetTranslation = "menulis / mengarang",
        correctAnswer = "menulis / mengarang",
        audioToSpeak = "写作",
        pictureOptions = listOf(
            PictureOption("u147_s4_p2_opt7_1", "menulis / mengarang", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u147_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u147_s4_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s4_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u147_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menulis / mengarang",
        sentenceWithBlank = "写作 (________)",
        targetHanzi = "写作",
        targetPinyin = "xiězuò",
        correctAnswer = "xiezuo",
        keyboardKeys = listOf("x", "i", "e", "z", "u", "o", "t", "s", "h", "k", "a", "n"),
        audioToSpeak = "写作"
    ),

    Exercise(
        id = "u147_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gaya menulis penulis ini sangat segar, lugas, dan menyentuh hati.",
        targetHanzi = "这 位 作家 的 写作 风格 非常 清新 。",
        targetPinyin = "Zhè wèi zuòjiā de xiězuò fēnggé fēicháng qīngxīn .",
        wordChips = listOf("这:Zhè", "位:wèi", "作家:zuòjiā", "的:de", "写作:xiězuò", "风格:fēnggé", "非常:fēicháng", "清新:qīngxīn", "。:."),
        correctAnswer = "这,位,作家,的,写作,风格,非常,清新,。",
        audioToSpeak = "这位作家的写作风格非常清新。"
    ),

    Exercise(
        id = "u147_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "遇到 特殊 题材 时 ， 写作 需要 更 细腻 的 观察 。",
        targetPinyin = "Yùdào tèshū tícái shí , xiězuò xūyào gèng xìnì de guānchá .",
        targetTranslation = "Saat menemui tema khusus, kegiatan menulis memerlukan pengamatan yang lebih halus.",
        correctAnswer = "Yùdào tèshū tícái shí , xiězuò xūyào gèng xìnì de guānchá .\n遇到 特殊 题材 时 ， 写作 需要 更 细腻 的 观察 。",
        options = listOf(
            "Yùdào tèshū tícái shí , xiězuò xūyào gèng xìnì de guānchá .\n遇到 特殊 题材 时 ， 写作 需要 更 细腻 的 观察 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "遇到特殊题材时，写作需要更细腻的观察。"
    )
)
