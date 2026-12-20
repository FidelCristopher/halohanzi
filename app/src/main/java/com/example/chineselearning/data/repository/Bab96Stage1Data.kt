package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage1Part1Exercises = listOf(
    Exercise(
        id = "u96_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公",
        targetPinyin = "bàngōng",
        targetTranslation = "mengurus urusan resmi / bekerja",
        correctAnswer = "mengurus urusan resmi / bekerja",
        audioToSpeak = "办公",
        pictureOptions = listOf(
            PictureOption("u96_s1_p1_opt1_1", "mengurus urusan resmi / bekerja", "", R.drawable.art_work_office, true),
            PictureOption("u96_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u96_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u96_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u96_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Petugas layanan publik bekerja secara transparan dan sesuai prosedur resmi.",
        targetHanzi = "政务 中心 工作人员 严格 依法 规范 办公 。",
        targetPinyin = "Zhèngwù zhōngxīn gōngzuòrényuán yángé yīfǎ guīfàn bàngōng .",
        wordChips = listOf("政务:Zhèngwù", "中心:zhōngxīn", "工作人员:gōngzuòrényuán", "严格:yángé", "依法:yīfǎ", "规范:guīfàn", "办公:bàngōng", "。:."),
        correctAnswer = "政务,中心,工作人员,严格,依法,规范,办公,。",
        audioToSpeak = "政务中心工作人员严格依法规范办公。"
    ),

    Exercise(
        id = "u96_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s1_p1_m3_1", "办公", "bàngōng", "bekerja / urusan resmi"),
            MatchPairItem("u96_s1_p1_m3_2", "刀", "dāo", "pisau / benda tajam"),
            MatchPairItem("u96_s1_p1_m3_3", "安检", "ānjiǎn", "pemeriksaan keamanan"),
            MatchPairItem("u96_s1_p1_m3_4", "规范", "guīfàn", "standar / aturan")
        )
    ),

    Exercise(
        id = "u96_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus urusan resmi / bekerja",
        sentenceWithBlank = "办公 (________)",
        targetHanzi = "办公",
        targetPinyin = "bàngōng",
        correctAnswer = "bangong",
        keyboardKeys = listOf("b", "a", "n", "g", "o", "e", "i", "u", "d", "h", "s", "t"),
        audioToSpeak = "办公"
    ),

    Exercise(
        id = "u96_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi ketertiban dan keselamatan, penumpang dilarang keras membawa pisau ke dalam kereta.",
        targetHanzi = "安检 规定 严禁 乘客 携带 水果 刀 上车 。",
        targetPinyin = "Ānjiǎn guīdìng yánjìn chéngkè xiédài shuǐguǒ dāo shàngchē .",
        wordChips = listOf("安检:Ānjiǎn", "规定:guīdìng", "严禁:yánjìn", "乘客:chéngkè", "携带:xiédài", "水果:shuǐguǒ", "刀:dāo", "上车:shàngchē", "。:."),
        correctAnswer = "安检,规定,严禁,乘客,携带,水果,刀,上车,。",
        illustrationRes = 0,
        audioToSpeak = "安检规定严禁乘客携带水果刀上车。"
    ),

    Exercise(
        id = "u96_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进入 办公 大楼 请 主动 出示 有效 证件 。",
        targetPinyin = "Jìnrù bàngōng dàlóu qǐng zhǔdòng chūshì yǒuxiào zhèngjiàn .",
        targetTranslation = "Saat memasuki gedung perkantoran resmi, harap tunjukkan kartu identitas yang berlaku.",
        correctAnswer = "Jìnrù bàngōng dàlóu qǐng zhǔdòng chūshì yǒuxiào zhèngjiàn .\n进入 办公 大楼 请 主动 出示 有效 证件 。",
        options = listOf(
            "Jìnrù bàngōng dàlóu qǐng zhǔdòng chūshì yǒuxiào zhèngjiàn .\n进入 办公 大楼 请 主动 出示 有效 证件 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "进入办公大楼请主动出示有效证件。"
    ),

    Exercise(
        id = "u96_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刀",
        targetPinyin = "dāo",
        targetTranslation = "pisau / benda tajam",
        correctAnswer = "pisau / benda tajam",
        audioToSpeak = "刀",
        pictureOptions = listOf(
            PictureOption("u96_s1_p1_opt7_1", "pisau / benda tajam", "", R.drawable.art_log_question, true),
            PictureOption("u96_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u96_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u96_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u96_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pisau / benda tajam",
        sentenceWithBlank = "刀 (________)",
        targetHanzi = "刀",
        targetPinyin = "dāo",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "b", "h", "s", "t"),
        audioToSpeak = "刀"
    ),

    Exercise(
        id = "u96_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Benda berbahaya seperti pisau tidak boleh dibawa masuk ke ruang tunggu bandara.",
        targetHanzi = "任何 人 都 不得 将 刀 等 物品 带入 候机厅 。",
        targetPinyin = "Rènhé rén dōu bùdé jiāng dāo děng wùpǐn dàirù hòujītīng .",
        wordChips = listOf("任何:Rènhé", "人:rén", "都:dōu", "不得:bùdé", "将:jiāng", "刀:dāo", "等:děng", "物品:wùpǐn", "带入:dàirù", "候机厅:hòujītīng", "。:."),
        correctAnswer = "任何,人,都,不得,将,刀,等,物品,带入,候机厅,。",
        audioToSpeak = "任何人都不得将刀等物品带入候机厅。"
    ),

    Exercise(
        id = "u96_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s1_p1_m10_1", "办公", "bàngōng", "tugas kantor resmi"),
            MatchPairItem("u96_s1_p1_m10_2", "刀", "dāo", "pisau"),
            MatchPairItem("u96_s1_p1_m10_3", "证件", "zhèngjiàn", "kartu identitas"),
            MatchPairItem("u96_s1_p1_m10_4", "严禁", "yánjìn", "dilarang keras")
        )
    )
)

val bab96Stage1Part2Exercises = listOf(
    Exercise(
        id = "u96_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿童",
        targetPinyin = "értóng",
        targetTranslation = "anak-anak",
        correctAnswer = "anak-anak",
        audioToSpeak = "儿童",
        pictureOptions = listOf(
            PictureOption("u96_s1_p2_opt1_1", "anak-anak", "", R.drawable.art_child_boy, true),
            PictureOption("u96_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u96_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u96_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u96_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hak dan kepentingan sah anak-anak dilindungi secara penuh oleh undang-undang.",
        targetHanzi = "儿童 的 合法 权益 受到 国家 法律 保护 。",
        targetPinyin = "Értóng de héfǎ quányì shòudào guójiā fǎlǜ bǎohù .",
        wordChips = listOf("儿童:Értóng", "的:de", "合法:héfǎ", "权益:quányì", "受到:shòudào", "国家:guójiā", "法律:fǎlǜ", "保护:bǎohù", "。:."),
        correctAnswer = "儿童,的,合法,权益,受到,国家,法律,保护,。",
        audioToSpeak = "儿童的合法权益受到国家法律保护。"
    ),

    Exercise(
        id = "u96_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s1_p2_m3_1", "儿童", "értóng", "anak-anak"),
            MatchPairItem("u96_s1_p2_m3_2", "法", "fǎ", "hukum / undang-undang"),
            MatchPairItem("u96_s1_p2_m3_3", "权益", "quányì", "hak dan kepentingan"),
            MatchPairItem("u96_s1_p2_m3_4", "合同", "hétong", "kontrak / perjanjian")
        )
    ),

    Exercise(
        id = "u96_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak-anak",
        sentenceWithBlank = "儿童 (________)",
        targetHanzi = "儿童",
        targetPinyin = "értóng",
        correctAnswer = "ertong",
        keyboardKeys = listOf("e", "r", "t", "o", "n", "g", "a", "i", "u", "b", "d", "s"),
        audioToSpeak = "儿童"
    ),

    Exercise(
        id = "u96_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap warga negara wajib mematuhi hukum dan memikul tanggung jawab sosialnya.",
        targetHanzi = "每个 公民 都 必须 遵守 国家 宪法 和 劳动法 。",
        targetPinyin = "Měigè gōngmín dōu bìxū zūnshǒu guójiā xiànfǎ hé láodòngfǎ .",
        wordChips = listOf("每个:Měigè", "公民:gōngmín", "都:dōu", "必须:bìxū", "遵守:zūnshǒu", "国家:guójiā", "宪法:xiànfǎ", "和:hé", "劳动法:láodòngfǎ", "。:."),
        correctAnswer = "每个,公民,都,必须,遵守,国家,宪法,和,劳动法,。",
        illustrationRes = 0,
        audioToSpeak = "每个公民都必须遵守国家宪法和劳动法。"
    ),

    Exercise(
        id = "u96_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "乘车 时 儿童 应当 使用 专用 安全 座椅 。",
        targetPinyin = "Chéngchē shí értóng yīngdāng shǐyòng zhuānyòng ānquán zuòyǐ .",
        targetTranslation = "Saat naik mobil, anak-anak sepatutnya menggunakan kursi pengaman khusus.",
        correctAnswer = "Chéngchē shí értóng yīngdāng shǐyòng zhuānyòng ānquán zuòyǐ .\n乘车 时 儿童 应当 使用 专用 安全 座椅 。",
        options = listOf(
            "Chéngchē shí értóng yīngdāng shǐyòng zhuānyòng ānquán zuòyǐ .\n乘车 时 儿童 应当 使用 专用 安全 座椅 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "乘车时儿童应当使用专用安全座椅。"
    ),

    Exercise(
        id = "u96_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法",
        targetPinyin = "fǎ",
        targetTranslation = "hukum / undang-undang",
        correctAnswer = "hukum / undang-undang",
        audioToSpeak = "法",
        pictureOptions = listOf(
            PictureOption("u96_s1_p2_opt7_1", "hukum / undang-undang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u96_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u96_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u96_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u96_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hukum / undang-undang",
        sentenceWithBlank = "法 (________)",
        targetHanzi = "法",
        targetPinyin = "fǎ",
        correctAnswer = "fa",
        keyboardKeys = listOf("f", "a", "e", "i", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "法"
    ),

    Exercise(
        id = "u96_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tindakan melanggar aturan harus dimintai pertanggungjawaban sesuai hukum yang berlaku.",
        targetHanzi = "违 法 行为 将 被 依法 追究 相应 责任 。",
        targetPinyin = "Wéi fǎ xíngwéi jiāng bèi yīfǎ zhuījiū xiāngyìng zérèn .",
        wordChips = listOf("违:Wéi", "法:fǎ", "行为:xíngwéi", "将:jiāng", "被:bèi", "依法:yīfǎ", "追究:zhuījiū", "相应:xiāngyìng", "责任:zérèn", "。:."),
        correctAnswer = "违,法,行为,将,被,依法,追究,相应,责任,。",
        audioToSpeak = "违法行为将被依法追究相应责任。"
    ),

    Exercise(
        id = "u96_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s1_p2_m10_1", "儿童", "értóng", "kaum anak-anak"),
            MatchPairItem("u96_s1_p2_m10_2", "依法", "yīfǎ", "berdasarkan hukum"),
            MatchPairItem("u96_s1_p2_m10_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u96_s1_p2_m10_4", "责任", "zérèn", "tanggung jawab")
        )
    )
)
