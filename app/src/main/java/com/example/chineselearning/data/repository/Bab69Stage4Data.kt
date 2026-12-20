package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 69: Kinerja, Promosi & Profesionalisme - STAGE 4
// =========================================================================

val bab69Stage4Part1Exercises = listOf(
    Exercise(
        id = "u69_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举",
        targetPinyin = "jǔ",
        targetTranslation = "mengangkat / memberi contoh",
        correctAnswer = "mengangkat / memberi contoh",
        audioToSpeak = "举",
        pictureOptions = listOf(
            PictureOption("u69_s4_p1_opt1_1", "mengangkat / memberi contoh", "", R.drawable.art_pos_up, true),
            PictureOption("u69_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u69_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u69_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u69_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bisakah Anda memberikan sebuah contoh konkret agar lebih jelas?",
        targetHanzi = "您 能 举 一个 具体 的 例子 说明 一下 吗",
        targetPinyin = "Nín néng jǔ yíge jùtǐ de lìzi shuōmíng yíxià ma",
        wordChips = listOf("您:Nín", "能:néng", "举:jǔ", "一个:yíge", "具体:jùtǐ", "的:de", "例子:lìzi", "说明:shuōmíng", "一下:yíxià", "吗:ma"),
        correctAnswer = "您,能,举,一个,具体,的,例子,说明,一下,吗",
        audioToSpeak = "您能举一个具体的例子说明一下吗？"
    ),

    Exercise(
        id = "u69_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s4_p1_m3_1", "举", "jǔ", "mengangkat / beri contoh"),
            MatchPairItem("u69_s4_p1_m3_2", "流利", "liúlì", "fasih / lancar"),
            MatchPairItem("u69_s4_p1_m3_3", "例子", "lìzi", "contoh"),
            MatchPairItem("u69_s4_p1_m3_4", "表达", "biǎodá", "mengungkapkan")
        )
    ),

    Exercise(
        id = "u69_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengangkat / memberi contoh",
        sentenceWithBlank = "举 (________)",
        targetHanzi = "举",
        targetPinyin = "jǔ",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "举"
    ),

    Exercise(
        id = "u69_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mampu berbicara bahasa Mandarin dan Inggris dengan sangat fasih.",
        targetHanzi = "她 能 说 一口 非常 流利 的 汉语 和 英语",
        targetPinyin = "Tā néng shuō yìkǒu fēicháng liúlì de Hànyǔ hé Yīngyǔ",
        wordChips = listOf("她:Tā", "能:néng", "说:shuō", "一口:yìkǒu", "非常:fēicháng", "流利:liúlì", "的:de", "汉语:Hànyǔ", "和:hé", "英语:Yīngyǔ"),
        correctAnswer = "她,能,说,一口,非常,流利,的,汉语,和,英语",
        illustrationRes = 0,
        audioToSpeak = "她能说一口非常流利的汉语和英语。"
    ),

    Exercise(
        id = "u69_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "赞成 这项 新 方案 的 同事 请 举 手 示意 。",
        targetPinyin = "Zànchéng zhèxiàng xīn fāng'àn de tóngshì qǐng jǔ shǒu shìyì .",
        targetTranslation = "Bagi yang setuju dengan usulan ini silakan angkat tangan.",
        correctAnswer = "Zànchéng zhèxiàng xīn fāng'àn de tóngshì qǐng jǔ shǒu shìyì .\n赞成 这项 新 方案 的 同事 请 举 手 示意 。",
        options = listOf(
            "Zànchéng zhèxiàng xīn fāng'àn de tóngshì qǐng jǔ shǒu shìyì .\n赞成 这项 新 方案 的 同事 请 举 手 示意 。",
            "Bàomíng cānjiā yùndònghuì de xuésheng qǐng qù cāochǎng jíhé .\n报名 参加 运动会 的 学生 请 去 操场 集合 。",
            "Xǐhuan yuèdú xiǎoshuō de dúzhě qǐng zài shūjià tiāoxuǎn .\n喜欢 阅读 小说 的 读者 请 在 书架 挑选 。"
        ),
        audioToSpeak = "赞成这项新方案的同事请举手示意。"
    ),

    Exercise(
        id = "u69_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流利",
        targetPinyin = "liúlì",
        targetTranslation = "fasih / lancar",
        correctAnswer = "fasih / lancar",
        audioToSpeak = "流利",
        pictureOptions = listOf(
            PictureOption("u69_s4_p1_opt7_1", "fasih / lancar", "", R.drawable.art_body_mouth, true),
            PictureOption("u69_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u69_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u69_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u69_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fasih / lancar",
        sentenceWithBlank = "流利 (________)",
        targetHanzi = "流利",
        targetPinyin = "liúlì",
        correctAnswer = "liuli",
        keyboardKeys = listOf("l", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "流利"
    ),

    Exercise(
        id = "u69_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Presentasi bisnisnya hari ini mengalir lancar dan penuh percaya diri.",
        targetHanzi = "今天 他 的 演讲 表达 流利 充满 自信",
        targetPinyin = "Jīntiān tā de yǎnjiǎng biǎodá liúlì chōngmǎn zìxìn",
        wordChips = listOf("今天:Jīntiān", "他:tā", "的:de", "演讲:yǎnjiǎng", "表达:biǎodá", "流利:liúlì", "充满:chōngmǎn", "自信:zìxìn"),
        correctAnswer = "今天,他,的,演讲,表达,流利,充满,自信",
        audioToSpeak = "今天他的演讲表达流利，充满自信。"
    ),

    Exercise(
        id = "u69_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s4_p1_m10_1", "举", "jǔ", "mengangkat / beri contoh"),
            MatchPairItem("u69_s4_p1_m10_2", "流利", "liúlì", "fasih / lancar"),
            MatchPairItem("u69_s4_p1_m10_3", "演讲", "yǎnjiǎng", "presentasi / pidato"),
            MatchPairItem("u69_s4_p1_m10_4", "自信", "zìxìn", "percaya diri")
        )
    )
)

val bab69Stage4Part2Exercises = listOf(
    Exercise(
        id = "u69_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普通话",
        targetPinyin = "pǔtōnghuà",
        targetTranslation = "bahasa Mandarin standar",
        correctAnswer = "bahasa Mandarin standar",
        audioToSpeak = "普通话",
        pictureOptions = listOf(
            PictureOption("u69_s4_p2_opt1_1", "bahasa Mandarin standar", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u69_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u69_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u69_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u69_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelafalan bahasa Mandarin standarnya sangat baku dan merdu.",
        targetHanzi = "这位 主持人 的 普通话 发音 非常 标准",
        targetPinyin = "Zhèwèi zhǔchírén de pǔtōnghuà fāyīn fēicháng biāozhǔn",
        wordChips = listOf("这位:Zhèwèi", "主持人:zhǔchírén", "的:de", "普通话:pǔtōnghuà", "发音:fāyīn", "非常:fēicháng", "标准:biāozhǔn"),
        correctAnswer = "这位,主持人,的,普通话,发音,非常,标准",
        audioToSpeak = "这位主持人的普通话发音非常标准。"
    ),

    Exercise(
        id = "u69_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s4_p2_m3_1", "普通话", "pǔtōnghuà", "Mandarin standar"),
            MatchPairItem("u69_s4_p2_m3_2", "顺利", "shùnlì", "lancar / sukses"),
            MatchPairItem("u69_s4_p2_m3_3", "发音", "fāyīn", "pelafalan"),
            MatchPairItem("u69_s4_p2_m3_4", "进展", "jìnzhǎn", "perkembangan / progres")
        )
    ),

    Exercise(
        id = "u69_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa Mandarin standar",
        sentenceWithBlank = "普通话 (________)",
        targetHanzi = "普通话",
        targetPinyin = "pǔtōnghuà",
        correctAnswer = "putonghua",
        keyboardKeys = listOf("p", "u", "t", "o", "n", "g", "h", "a", "e", "i", "b", "d"),
        audioToSpeak = "普通话"
    ),

    Exercise(
        id = "u69_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga pekerjaan dan perkembangan kariermu selalu berjalan lancar.",
        targetHanzi = "祝 你 今后 工作 顺利 事业 步步高升",
        targetPinyin = "Zhù nǐ jīnhòu gōngzuò shùnlì shìyè bùbùgāoshēng",
        wordChips = listOf("祝:Zhù", "你:nǐ", "今后:jīnhòu", "工作:gōngzuò", "顺利:shùnlì", "事业:shìyè", "步步高升:bùbùgāoshēng"),
        correctAnswer = "祝,你,今后,工作,顺利,事业,步步高升",
        illustrationRes = 0,
        audioToSpeak = "祝你今后工作顺利，事业步步高升。"
    ),

    Exercise(
        id = "u69_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 大家 共同 努力 下 ， 项目 进展 十分 顺利 。",
        targetPinyin = "Zài dàjiā gòngtóng nǔlì xià , xiàngmù jìnzhǎn shífēn shùnlì .",
        targetTranslation = "Berkat kerja sama semua pihak, proyek berjalan sangat lancar.",
        correctAnswer = "Zài dàjiā gòngtóng nǔlì xià , xiàngmù jìnzhǎn shífēn shùnlì .\n在 大家 共同 努力 下 ， 项目 进展 十分 顺利 。",
        options = listOf(
            "Zài dàjiā gòngtóng nǔlì xià , xiàngmù jìnzhǎn shífēn shùnlì .\n在 大家 共同 努力 下 ， 项目 进展 十分 顺利 。",
            "Zài gōngyuán yángguāng zhàoyào xià , cǎopíng xiǎnde shífēn cuìlǜ .\n在 公园 阳光 照耀 下 ， 草坪 显得 十分 翠绿 。",
            "Zài chúfáng jīngxīn pēngtiáo xià , tāngcài wénzhe shífēn xiāngnóng .\n在 厨房 精心 烹调 下 ， 汤菜 闻着 十分 香浓 。"
        ),
        audioToSpeak = "在大家共同努力下，项目进展十分顺利。"
    ),

    Exercise(
        id = "u69_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺利",
        targetPinyin = "shùnlì",
        targetTranslation = "lancar / sukses",
        correctAnswer = "lancar / sukses",
        audioToSpeak = "顺利",
        pictureOptions = listOf(
            PictureOption("u69_s4_p2_opt7_1", "lancar / sukses", "", R.drawable.art_tour_travel, true),
            PictureOption("u69_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u69_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u69_s4_p2_opt7_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u69_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lancar / sukses",
        sentenceWithBlank = "顺利 (________)",
        targetHanzi = "顺利",
        targetPinyin = "shùnlì",
        correctAnswer = "shunli",
        keyboardKeys = listOf("s", "h", "u", "n", "l", "i", "a", "e", "o", "b", "d", "g"),
        audioToSpeak = "顺利"
    ),

    Exercise(
        id = "u69_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berbicara Mandarin standar memudahkan komunikasi antarwilayah di Tiongkok.",
        targetHanzi = "讲好 普通话 方便 大家 在 各地 交流 沟通",
        targetPinyin = "Jiǎnghǎo pǔtōnghuà fāngbiàn dàjiā zài gèdì jiāoliú gōutōng",
        wordChips = listOf("讲好:Jiǎnghǎo", "普通话:pǔtōnghuà", "方便:fāngbiàn", "大家:dàjiā", "在:zài", "各地:gèdì", "交流:jiāoliú", "沟通:gōutōng"),
        correctAnswer = "讲好,普通话,方便,大家,在,各地,交流,沟通",
        audioToSpeak = "讲好普通话方便大家在各地交流沟通。"
    ),

    Exercise(
        id = "u69_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s4_p2_m10_1", "举", "jǔ", "mengangkat / beri contoh"),
            MatchPairItem("u69_s4_p2_m10_2", "流利", "liúlì", "fasih / lancar"),
            MatchPairItem("u69_s4_p2_m10_3", "普通话", "pǔtōnghuà", "Mandarin standar"),
            MatchPairItem("u69_s4_p2_m10_4", "顺利", "shùnlì", "lancar / sukses")
        )
    )
)
