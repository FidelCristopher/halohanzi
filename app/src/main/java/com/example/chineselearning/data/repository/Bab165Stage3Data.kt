package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage3Part1Exercises = listOf(
    Exercise(
        id = "u165_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当成",
        targetPinyin = "dàngchéng",
        targetTranslation = "memperlakukan sebagai",
        correctAnswer = "memperlakukan sebagai",
        audioToSpeak = "当成",
        pictureOptions = listOf(
            PictureOption("u165_s3_p1_opt1_1", "memperlakukan sebagai", "", R.drawable.art_rel_care, true),
            PictureOption("u165_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u165_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u165_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u165_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奋斗",
        targetPinyin = "fèndòu",
        targetTranslation = "berjuang gigih",
        correctAnswer = "berjuang gigih",
        audioToSpeak = "奋斗",
        pictureOptions = listOf(
            PictureOption("u165_s3_p1_opt2_1", "berjuang gigih", "", R.drawable.art_sport_running, true),
            PictureOption("u165_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u165_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u165_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u165_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s3_p1_m3_1", "当成", "dàngchéng", "memperlakukan sebagai"),
            MatchPairItem("u165_s3_p1_m3_2", "奋斗", "fèndòu", "berjuang gigih"),
            MatchPairItem("u165_s3_p1_m3_3", "否认", "fǒurèn", "menyangkal"),
            MatchPairItem("u165_s3_p1_m3_4", "负担", "fùdān", "beban / menanggung")
        )
    ),

    Exercise(
        id = "u165_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperlakukan sebagai",
        sentenceWithBlank = "当成 (________)",
        targetHanzi = "当成",
        targetPinyin = "dàngchéng",
        correctAnswer = "dangcheng",
        keyboardKeys = listOf("d", "a", "n", "g", "c", "h", "e", "f", "o", "u", "r", "i"),
        audioToSpeak = "当成"
    ),

    Exercise(
        id = "u165_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjuang gigih",
        sentenceWithBlank = "奋斗 (________)",
        targetHanzi = "奋斗",
        targetPinyin = "fèndòu",
        correctAnswer = "fendou",
        keyboardKeys = listOf("f", "e", "n", "d", "o", "u", "a", "g", "c", "h", "r", "i"),
        audioToSpeak = "奋斗"
    ),

    Exercise(
        id = "u165_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 把 每 一 位 客户 的 托付 都 当成 自己 的 事 。",
        targetPinyin = "Tā bǎ měi yí wèi kèhù de tuōfù dōu dàngchéng zìjǐ de shì .",
        targetTranslation = "Ia memperlakukan amanah setiap klien seperti urusannya sendiri.",
        correctAnswer = "Tā bǎ měi yí wèi kèhù de tuōfù dōu dàngchéng zìjǐ de shì .\n她 把 每 一 位 客户 的 托付 都 当成 自己 的 事 。",
        options = listOf(
            "Tā bǎ měi yí wèi kèhù de tuōfù dōu dàngchéng zìjǐ de shì .\n她 把 每 一 位 客户 的 托付 都 当成 自己 的 事 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "她把每一位客户的托付都当成自己的事。"
    ),

    Exercise(
        id = "u165_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "幸福 的 生活 是 靠 自己 双手 踏实 奋斗 出来 的 。",
        targetPinyin = "Xìngfú de shēnghuó shì kào zìjǐ shuāngshǒu tāshi fèndòu chūlái de .",
        targetTranslation = "Kehidupan yang bahagia diraih melalui perjuangan gigih dengan kedua tangan sendiri.",
        correctAnswer = "Xìngfú de shēnghuó shì kào zìjǐ shuāngshǒu tāshi fèndòu chūlái de .\n幸福 的 生活 是 靠 自己 双手 踏实 奋斗 出来 的 。",
        options = listOf(
            "Xìngfú de shēnghuó shì kào zìjǐ shuāngshǒu tāshi fèndòu chūlái de .\n幸福 的 生活 是 靠 自己 双手 踏实 奋斗 出来 的 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "幸福的生活是靠自己双手踏实奋斗出来的。"
    ),

    Exercise(
        id = "u165_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita bersama-sama berjuang gigih demi mewujudkan tujuan tim.",
        targetHanzi = "让 我们 为 共同 的 目标 一起 奋斗 。",
        targetPinyin = "Ràng wǒmen wèi gòngtóng de mùbiāo yìqǐ fèndòu .",
        wordChips = listOf("让:Ràng", "我们:wǒmen", "为:wèi", "共同:gòngtóng", "的:de", "目标:mùbiāo", "一起:yìqǐ", "奋斗:fèndòu", "。:."),
        correctAnswer = "让,我们,为,共同,的,目标,一起,奋斗,。",
        illustrationRes = 0,
        audioToSpeak = "让我们为共同的目标一起奋斗。"
    ),

    Exercise(
        id = "u165_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak pelajar menganggap kesalahan latihan sebagai guru terbaik mereka.",
        targetHanzi = "她 把 每 次 失误 都 当成 宝贵 教材 。",
        targetPinyin = "Tā bǎ měi cì shīwù dōu dàngchéng bǎoguì jiàocái .",
        wordChips = listOf("她:Tā", "把:bǎ", "每:měi", "次:cì", "失误:shīwù", "都:dōu", "当成:dàngchéng", "宝贵:bǎoguì", "教材:jiàocái", "。:."),
        correctAnswer = "她,把,每,次,失误,都,当成,宝贵,教材,。",
        audioToSpeak = "她把每次失误都当成宝贵教材。"
    ),

    Exercise(
        id = "u165_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masa muda adalah waktu paling tepat untuk belajar dan berjuang gigih.",
        targetHanzi = "青春 是 最 值得 拼搏 奋斗 的 时光 。",
        targetPinyin = "Qīngchūn shì zuì zhídé pīnbó fèndòu de shíguāng .",
        wordChips = listOf("青春:Qīngchūn", "是:shì", "最:zuì", "值得:zhídé", "拼搏:pīnbó", "奋斗:fèndòu", "的:de", "时光:shíguāng", "。:."),
        correctAnswer = "青春,是,最,值得,拼搏,奋斗,的,时光,。",
        audioToSpeak = "青春是最值得拼搏奋斗的时光。"
    )
)

val bab165Stage3Part2Exercises = listOf(
    Exercise(
        id = "u165_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否认",
        targetPinyin = "fǒurèn",
        targetTranslation = "menyangkal",
        correctAnswer = "menyangkal",
        audioToSpeak = "否认",
        pictureOptions = listOf(
            PictureOption("u165_s3_p2_opt1_1", "menyangkal", "", R.drawable.art_mod_wrong, true),
            PictureOption("u165_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u165_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u165_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u165_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负担",
        targetPinyin = "fùdān",
        targetTranslation = "beban / menanggung",
        correctAnswer = "beban / menanggung",
        audioToSpeak = "负担",
        pictureOptions = listOf(
            PictureOption("u165_s3_p2_opt2_1", "beban / menanggung", "", R.drawable.art_cloth_bag, true),
            PictureOption("u165_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u165_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u165_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u165_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s3_p2_m3_1", "否认", "fǒurèn", "menyangkal"),
            MatchPairItem("u165_s3_p2_m3_2", "负担", "fùdān", "beban / menanggung"),
            MatchPairItem("u165_s3_p2_m3_3", "当成", "dàngchéng", "memperlakukan sebagai"),
            MatchPairItem("u165_s3_p2_m3_4", "奋斗", "fèndòu", "berjuang gigih")
        )
    ),

    Exercise(
        id = "u165_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyangkal",
        sentenceWithBlank = "否认 (________)",
        targetHanzi = "否认",
        targetPinyin = "fǒurèn",
        correctAnswer = "fouren",
        keyboardKeys = listOf("f", "o", "u", "r", "e", "n", "d", "a", "g", "c", "h", "i"),
        audioToSpeak = "否认"
    ),

    Exercise(
        id = "u165_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beban / menanggung",
        sentenceWithBlank = "负担 (________)",
        targetHanzi = "负担",
        targetPinyin = "fùdān",
        correctAnswer = "fudan",
        keyboardKeys = listOf("f", "u", "d", "a", "n", "o", "r", "e", "g", "c", "h", "i"),
        audioToSpeak = "负担"
    ),

    Exercise(
        id = "u165_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不可 否认 ， 团队 协作 极大 提升 了 项目 的 整体 质量 。",
        targetPinyin = "Bùkě fǒurèn , tuánduì xiézuò jídà tíshēng le xiàngmù de zhěngtǐ zhìliàng .",
        targetTranslation = "Tidak dapat disangkal, kolaborasi tim sangat meningkatkan mutu keseluruhan proyek.",
        correctAnswer = "Bùkě fǒurèn , tuánduì xiézuò jídà tíshēng le xiàngmù de zhěngtǐ zhìliàng .\n不可 否认 ， 团队 协作 极大 提升 了 项目 的 整体 质量 。",
        options = listOf(
            "Bùkě fǒurèn , tuánduì xiézuò jídà tíshēng le xiàngmù de zhěngtǐ zhìliàng .\n不可 否认 ， 团队 协作 极大 提升 了 项目 的 整体 质量 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "不可否认，团队协作极大提升了项目的整体质量。"
    ),

    Exercise(
        id = "u165_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 助学金 有效 减轻 了 贫困 家庭 的 经济 负担 。",
        targetPinyin = "Zhè xiàng zhùxuéjīn yǒuxiào jiǎnqīng le pínkùn jiātíng de jīngjì fùdān .",
        targetTranslation = "Bantuan pendidikan ini secara efektif meringankan beban ekonomi keluarga kurang mampu.",
        correctAnswer = "Zhè xiàng zhùxuéjīn yǒuxiào jiǎnqīng le pínkùn jiātíng de jīngjì fùdān .\n这 项 助学金 有效 减轻 了 贫困 家庭 的 经济 负担 。",
        options = listOf(
            "Zhè xiàng zhùxuéjīn yǒuxiào jiǎnqīng le pínkùn jiātíng de jīngjì fùdān .\n这 项 助学金 有效 减轻 了 贫困 家庭 的 经济 负担 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这项助学金有效减轻了贫困家庭的经济负担。"
    ),

    Exercise(
        id = "u165_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sistem otomatisasi baru ini meringankan beban kerja harian para staf.",
        targetHanzi = "新 系统 减轻 了 员工 的 日常 工作 负担 。",
        targetPinyin = "Xīn xìtǒng jiǎnqīng le yuángōng de rìcháng gōngzuò fùdān .",
        wordChips = listOf("新:Xīn", "系统:xìtǒng", "减轻:jiǎnqīng", "了:le", "员工:yuángōng", "的:de", "日常:rìcháng", "工作:gōngzuò", "负担:fùdān", "。:."),
        correctAnswer = "新,系统,减轻,了,员工,的,日常,工作,负担,。",
        illustrationRes = 0,
        audioToSpeak = "新系统减轻了员工的日常工作负担。"
    ),

    Exercise(
        id = "u165_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di hadapan bukti yang jelas, ia tidak dapat menyangkal fakta tersebut.",
        targetHanzi = "面对 明确 证据 ， 他 无法 否认 事实 。",
        targetPinyin = "Miànduì míngquè zhèngjù , tā wúfǎ fǒurèn shìshí .",
        wordChips = listOf("面对:Miànduì", "明确:míngquè", "证据:zhèngjù", "，:,", "他:tā", "无法:wúfǎ", "否认:fǒurèn", "事实:shìshí", "。:."),
        correctAnswer = "面对,明确,证据,，,他,无法,否认,事实,。",
        audioToSpeak = "面对明确证据，他无法否认事实。"
    ),

    Exercise(
        id = "u165_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh biaya perjalanan dinas kali ini ditanggung oleh pihak perusahaan.",
        targetHanzi = "这 次 出差 费用 全部 由 公司 负担 。",
        targetPinyin = "Zhè cì chūchāi fèiyòng quánbù yóu gōngsī fùdān .",
        wordChips = listOf("这:Zhè", "次:cì", "出差:chūchāi", "费用:fèiyòng", "全部:quánbù", "由:yóu", "公司:gōngsī", "负担:fùdān", "。:."),
        correctAnswer = "这,次,出差,费用,全部,由,公司,负担,。",
        audioToSpeak = "这次出差费用全部由公司负担。"
    )
)
