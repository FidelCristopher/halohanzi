package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage5Part1Exercises = listOf(
    Exercise(
        id = "u154_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证书",
        targetPinyin = "zhèngshū",
        targetTranslation = "sertifikat",
        correctAnswer = "sertifikat",
        audioToSpeak = "证书",
        pictureOptions = listOf(
            PictureOption("u154_s5_p1_opt1_1", "sertifikat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u154_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u154_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u154_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u154_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中级",
        targetPinyin = "zhōngjí",
        targetTranslation = "tingkat menengah",
        correctAnswer = "tingkat menengah",
        audioToSpeak = "中级",
        pictureOptions = listOf(
            PictureOption("u154_s5_p1_opt2_1", "tingkat menengah", "", R.drawable.art_edu_classroom, true),
            PictureOption("u154_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u154_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u154_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u154_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s5_p1_m3_1", "证书", "zhèngshū", "sertifikat"),
            MatchPairItem("u154_s5_p1_m3_2", "中级", "zhōngjí", "tingkat menengah"),
            MatchPairItem("u154_s5_p1_m3_3", "追", "zhuī", "mengejar"),
            MatchPairItem("u154_s5_p1_m3_4", "追求", "zhuīqiú", "mengupayakan / mengejar")
        )
    ),

    Exercise(
        id = "u154_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sertifikat",
        sentenceWithBlank = "证书 (________)",
        targetHanzi = "证书",
        targetPinyin = "zhèngshū",
        correctAnswer = "zhengshu",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "s", "u", "o", "j", "i", "q", "a"),
        audioToSpeak = "证书"
    ),

    Exercise(
        id = "u154_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat menengah",
        sentenceWithBlank = "中级 (________)",
        targetHanzi = "中级",
        targetPinyin = "zhōngjí",
        correctAnswer = "zhongji",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "e", "s", "u", "q", "a"),
        audioToSpeak = "中级"
    ),

    Exercise(
        id = "u154_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 考核 的 学员 都 会 获得 官方 结业 证书 。",
        targetPinyin = "Tōngguò kǎohé de xuéyuán dōu huì huòdé guānfāng jiéyè zhèngshū .",
        targetTranslation = "Peserta yang lulus evaluasi semuanya akan memperoleh sertifikat kelulusan resmi.",
        correctAnswer = "Tōngguò kǎohé de xuéyuán dōu huì huòdé guānfāng jiéyè zhèngshū .\n通过 考核 的 学员 都 会 获得 官方 结业 证书 。",
        options = listOf(
            "Tōngguò kǎohé de xuéyuán dōu huì huòdé guānfāng jiéyè zhèngshū .\n通过 考核 的 学员 都 会 获得 官方 结业 证书 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "通过考核的学员都会获得官方结业证书。"
    ),

    Exercise(
        id = "u154_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 本 中级 阅读 教材 收录 了 很 多 实用 短文 。",
        targetPinyin = "Zhè běn zhōngjí yuèdú jiàocái shōulù le hěn duō shíyòng duǎnwén .",
        targetTranslation = "Buku bacaan tingkat menengah ini memuat banyak bacaan pendek yang praktis.",
        correctAnswer = "Zhè běn zhōngjí yuèdú jiàocái shōulù le hěn duō shíyòng duǎnwén .\n这 本 中级 阅读 教材 收录 了 很 多 实用 短文 。",
        options = listOf(
            "Zhè běn zhōngjí yuèdú jiàocái shōulù le hěn duō shíyòng duǎnwén .\n这 本 中级 阅读 教材 收录 了 很 多 实用 短文 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这本中级阅读教材收录了很多实用短文。"
    ),

    Exercise(
        id = "u154_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah memperoleh sertifikat profesi ini, ia cepat diterima di perusahaan impiannya.",
        targetHanzi = "拿到 这 张 专业 证书 后 ， 她 顺利 入职 了 。",
        targetPinyin = "Nádào zhè zhāng zhuānyè zhèngshū hòu , tā shùnlì rùzhí le .",
        wordChips = listOf("拿到:Nádào", "这:zhè", "张:zhāng", "专业:zhuānyè", "证书:zhèngshū", "后:hòu", "，:,", "她:tā", "顺利:shùnlì", "入职:rùzhí", "了:le", "。:."),
        correctAnswer = "拿到,这,张,专业,证书,后,，,她,顺利,入职,了,。",
        illustrationRes = 0,
        audioToSpeak = "拿到这张专业证书后，她顺利入职了。"
    ),

    Exercise(
        id = "u154_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap simpan sertifikat kelulusan kamu dengan baik untuk pendaftaran beasiswa.",
        targetHanzi = "请 妥善 保管 你 的 结业 证书 。",
        targetPinyin = "Qǐng tuǒshàn bǎoguǎn nǐ de jiéyè zhèngshū .",
        wordChips = listOf("请:Qǐng", "妥善:tuǒshàn", "保管:bǎoguǎn", "你:nǐ", "的:de", "结业:jiéyè", "证书:zhèngshū", "。:."),
        correctAnswer = "请,妥善,保管,你,的,结业,证书,。",
        audioToSpeak = "请妥善保管你的结业证书。"
    ),

    Exercise(
        id = "u154_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ini ia sedang mengikuti pelatihan berbicara Mandarin tingkat menengah.",
        targetHanzi = "他 目前 正在 上 中级 汉语 口语 班 。",
        targetPinyin = "Tā mùqián zhèngzài shàng zhōngjí Hànyǔ kǒuyǔ bān .",
        wordChips = listOf("他:Tā", "目前:mùqián", "正在:zhèngzài", "上:shàng", "中级:zhōngjí", "汉语:Hànyǔ", "口语:kǒuyǔ", "班:bān", "。:."),
        correctAnswer = "他,目前,正在,上,中级,汉语,口语,班,。",
        audioToSpeak = "他目前正在上中级汉语口语班。"
    )
)

val bab154Stage5Part2Exercises = listOf(
    Exercise(
        id = "u154_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "追",
        targetPinyin = "zhuī",
        targetTranslation = "mengejar",
        correctAnswer = "mengejar",
        audioToSpeak = "追",
        pictureOptions = listOf(
            PictureOption("u154_s5_p2_opt1_1", "mengejar", "", R.drawable.art_sport_running, true),
            PictureOption("u154_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u154_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u154_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u154_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "追求",
        targetPinyin = "zhuīqiú",
        targetTranslation = "mengupayakan / mengejar",
        correctAnswer = "mengupayakan / mengejar",
        audioToSpeak = "追求",
        pictureOptions = listOf(
            PictureOption("u154_s5_p2_opt2_1", "mengupayakan / mengejar", "", R.drawable.art_gram_future, true),
            PictureOption("u154_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u154_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u154_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u154_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s5_p2_m3_1", "追", "zhuī", "mengejar"),
            MatchPairItem("u154_s5_p2_m3_2", "追求", "zhuīqiú", "mengupayakan / mengejar"),
            MatchPairItem("u154_s5_p2_m3_3", "证书", "zhèngshū", "sertifikat"),
            MatchPairItem("u154_s5_p2_m3_4", "中级", "zhōngjí", "tingkat menengah")
        )
    ),

    Exercise(
        id = "u154_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengejar",
        sentenceWithBlank = "追 (________)",
        targetHanzi = "追",
        targetPinyin = "zhuī",
        correctAnswer = "zhui",
        keyboardKeys = listOf("z", "h", "u", "i", "q", "e", "n", "g", "s", "o", "j", "a"),
        audioToSpeak = "追"
    ),

    Exercise(
        id = "u154_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengupayakan / mengejar",
        sentenceWithBlank = "追求 (________)",
        targetHanzi = "追求",
        targetPinyin = "zhuīqiú",
        correctAnswer = "zhuiqiu",
        keyboardKeys = listOf("z", "h", "u", "i", "q", "e", "n", "g", "s", "o", "j", "a"),
        audioToSpeak = "追求"
    ),

    Exercise(
        id = "u154_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "即使 暂时 落后 ， 他 也 从不 放弃 追 赶 进度 。",
        targetPinyin = "Jíshǐ zànshí luòhòu , tā yě cóngbù fàngqì zhuī gǎn jìndù .",
        targetTranslation = "Meskipun sementara tertinggal, ia tidak pernah menyerah mengejar ketertinggalan.",
        correctAnswer = "Jíshǐ zànshí luòhòu , tā yě cóngbù fàngqì zhuī gǎn jìndù .\n即使 暂时 落后 ， 他 也 从不 放弃 追 赶 进度 。",
        options = listOf(
            "Jíshǐ zànshí luòhòu , tā yě cóngbù fàngqì zhuī gǎn jìndù .\n即使 暂时 落后 ， 他 也 从不 放弃 追 赶 进度 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "即使暂时落后，他也从不放弃追赶进度。"
    ),

    Exercise(
        id = "u154_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "精益求精 的 工匠 始终 追求 最高 品质 标准 。",
        targetPinyin = "Jīngyìqiújīng de gōngjiàng shǐzhōng zhuīqiú zuìgāo pǐnzhì biāozhǔn .",
        targetTranslation = "Perajin yang perfeksionis selalu mengejar standar mutu tertinggi.",
        correctAnswer = "Jīngyìqiújīng de gōngjiàng shǐzhōng zhuīqiú zuìgāo pǐnzhì biāozhǔn .\n精益求精 的 工匠 始终 追求 最高 品质 标准 。",
        options = listOf(
            "Jīngyìqiújīng de gōngjiàng shǐzhōng zhuīqiú zuìgāo pǐnzhì biāozhǔn .\n精益求精 的 工匠 始终 追求 最高 品质 标准 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "精益求精的工匠始终追求最高品质标准。"
    ),

    Exercise(
        id = "u154_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Generasi muda hendaknya berani mengejar cita-cita dan terus mengembangkan diri.",
        targetHanzi = "年轻人 应当 勇敢 追求 自己 的 学术 理想 。",
        targetPinyin = "Niánqīngrén yīngdāng yǒnggǎn zhuīqiú zìjǐ de xuéshù lǐxiǎng .",
        wordChips = listOf("年轻人:Niánqīngrén", "应当:yīngdāng", "勇敢:yǒnggǎn", "追求:zhuīqiú", "自己:zìjǐ", "的:de", "学术:xuéshù", "理想:lǐxiǎng", "。:."),
        correctAnswer = "年轻人,应当,勇敢,追求,自己,的,学术,理想,。",
        illustrationRes = 0,
        audioToSpeak = "年轻人应当勇敢追求自己的学术理想。"
    ),

    Exercise(
        id = "u154_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cepat kejar bus di depan sebelum berangkat.",
        targetHanzi = "快 追 上 前面 那 辆 公交车 。",
        targetPinyin = "Kuài zhuī shàng qiánmiàn nà liàng gōngjiāochē .",
        wordChips = listOf("快:Kuài", "追:zhuī", "上:shàng", "前面:qiánmiàn", "那:nà", "辆:liàng", "公交车:gōngjiāochē", "。:."),
        correctAnswer = "快,追,上,前面,那,辆,公交车,。",
        audioToSpeak = "快追上前面那辆公交车。"
    ),

    Exercise(
        id = "u154_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita tidak hanya mengejar nilai tinggi, tetapi juga kemampuan penerapan nyata.",
        targetHanzi = "我们 不仅 追求 高分 ， 更 重视 实际 能力 。",
        targetPinyin = "Wǒmen bùjǐn zhuīqiú gāofēn , gèng zhòngshì shíjì nénglì .",
        wordChips = listOf("我们:Wǒmen", "不仅:bùjǐn", "追求:zhuīqiú", "高分:gāofēn", "，:,", "更:gèng", "重视:zhòngshì", "实际:shíjì", "能力:nénglì", "。:."),
        correctAnswer = "我们,不仅,追求,高分,，,更,重视,实际,能力,。",
        audioToSpeak = "我们不仅追求高分，更重视实际能力。"
    )
)
