package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage1Part1Exercises = listOf(
    Exercise(
        id = "u105_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啊",
        targetPinyin = "ā",
        targetTranslation = "kata seru (ah / oh)",
        correctAnswer = "kata seru (ah / oh)",
        audioToSpeak = "啊",
        pictureOptions = listOf(
            PictureOption("u105_s1_p1_opt1_1", "kata seru (ah / oh)", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u105_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u105_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u105_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u105_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ah, setelah menuntaskan seratus lima bab, kemampuan bahasa Mandarin kita meningkat pesat!",
        targetHanzi = "啊 ， 学完 全部 课程 后 ， 汉语 水平 提升 真 快 ！",
        targetPinyin = "Ā , xuéwán quánbù kèchéng hòu , Hànyǔ shuǐpíng tíshēng zhēn kuài !",
        wordChips = listOf("啊:Ā", "，:,", "学完:xuéwán", "全部:quánbù", "课程:kèchéng", "后:hòu", "，:,", "汉语:Hànyǔ", "水平:shuǐpíng", "提升:tíshēng", "真:zhēn", "快:kuài", "！:!"),
        correctAnswer = "啊,，,学完,全部,课程,后,，,汉语,水平,提升,真,快,！",
        audioToSpeak = "啊，学完全部课程后，汉语水平提升真快！"
    ),

    Exercise(
        id = "u105_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s1_p1_m3_1", "啊", "ā", "kata seru (ah/oh)"),
            MatchPairItem("u105_s1_p1_m3_2", "不必", "búbì", "tidak perlu"),
            MatchPairItem("u105_s1_p1_m3_3", "综合", "zōnghé", "komprehensif"),
            MatchPairItem("u105_s1_p1_m3_4", "融通", "róngtōng", "integrasi menyeluruh")
        )
    ),

    Exercise(
        id = "u105_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata seru (ah / oh)",
        sentenceWithBlank = "啊 (________)",
        targetHanzi = "啊",
        targetPinyin = "ā",
        correctAnswer = "a",
        keyboardKeys = listOf("a", "e", "i", "o", "u", "n", "g", "b", "d", "h", "s", "t"),
        audioToSpeak = "啊"
    ),

    Exercise(
        id = "u105_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu tidak perlu cemas menghadapi ujian akhir karena semua materi sudah dikuasai dengan baik.",
        targetHanzi = "你 不必 为 终极 测评 焦虑 ， 知识 都 已 掌握 牢固 。",
        targetPinyin = "Nǐ búbì wèi zhōngjí cèpíng jiāolǜ , zhīshi dōu yǐ zhǎngwò láogù .",
        wordChips = listOf("你:Nǐ", "不必:búbì", "为:wèi", "终极:zhōngjí", "测评:cèpíng", "焦虑:jiāolǜ", "，:,", "知识:zhīshi", "都:dōu", "已:yǐ", "掌握:zhǎngwò", "牢固:láogù", "。:."),
        correctAnswer = "你,不必,为,终极,测评,焦虑,，,知识,都,已,掌握,牢固,。",
        illustrationRes = 0,
        audioToSpeak = "你不必为终极测评焦虑，知识都已掌握牢固。"
    ),

    Exercise(
        id = "u105_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "啊 ， 原来 这 两 个 复杂 句型 之间 有 如此 联系 ！",
        targetPinyin = "Ā , yuánlái zhè liǎng ge fùzá jùxíng zhījiān yǒu rúcǐ liánxì !",
        targetTranslation = "Oh, ternyata di antara kedua pola kalimat kompleks ini terdapat keterkaitan demikian!",
        correctAnswer = "Ā , yuánlái zhè liǎng ge fùzá jùxíng zhījiān yǒu rúcǐ liánxì !\n啊 ， 原来 这 两 个 复杂 句型 之间 有 如此 联系 ！",
        options = listOf(
            "Ā , yuánlái zhè liǎng ge fùzá jùxíng zhījiān yǒu rúcǐ liánxì !\n啊 ， 原来 这 两 个 复杂 句型 之间 有 如此 联系 ！",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "啊，原来这两个复杂句型之间有如此联系！"
    ),

    Exercise(
        id = "u105_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不必",
        targetPinyin = "búbì",
        targetTranslation = "tidak perlu",
        correctAnswer = "tidak perlu",
        audioToSpeak = "不必",
        pictureOptions = listOf(
            PictureOption("u105_s1_p1_opt7_1", "tidak perlu", "", R.drawable.art_rel_care, true),
            PictureOption("u105_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u105_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u105_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak perlu",
        sentenceWithBlank = "不必 (________)",
        targetHanzi = "不必",
        targetPinyin = "búbì",
        correctAnswer = "bubi",
        keyboardKeys = listOf("b", "u", "i", "a", "e", "o", "n", "g", "d", "h", "s", "t"),
        audioToSpeak = "不必"
    ),

    Exercise(
        id = "u105_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghadapi wacana panjang tidak perlu gugup, cukup pahami gagasan utama tiap paragraf.",
        targetHanzi = "面对 长篇 阅读 不必 紧张 ， 抓住 段落 主旨 即可 。",
        targetPinyin = "Miànduì chángpiān yuèdú búbì jǐnzhāng , zhuāzhù duànluò zhǔzhǐ jíkě .",
        wordChips = listOf("面对:Miànduì", "长篇:chángpiān", "阅读:yuèdú", "不必:búbì", "紧张:jǐnzhāng", "，:,", "抓住:zhuāzhù", "段落:duànluò", "主旨:zhǔzhǐ", "即可:jíkě", "。:."),
        correctAnswer = "面对,长篇,阅读,不必,紧张,，,抓住,段落,主旨,即可,。",
        audioToSpeak = "面对长篇阅读不必紧张，抓住段落主旨即可。"
    ),

    Exercise(
        id = "u105_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s1_p1_m10_1", "啊", "ā", "seruan kagum"),
            MatchPairItem("u105_s1_p1_m10_2", "不必", "búbì", "tak usah"),
            MatchPairItem("u105_s1_p1_m10_3", "主旨", "zhǔzhǐ", "gagasan utama"),
            MatchPairItem("u105_s1_p1_m10_4", "测评", "cèpíng", "evaluasi / asesmen")
        )
    )
)

val bab105Stage1Part2Exercises = listOf(
    Exercise(
        id = "u105_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不得不",
        targetPinyin = "bùdébù",
        targetTranslation = "mau tidak mau / harus",
        correctAnswer = "mau tidak mau / harus",
        audioToSpeak = "不得不",
        pictureOptions = listOf(
            PictureOption("u105_s1_p2_opt1_1", "mau tidak mau / harus", "", R.drawable.art_log_question, true),
            PictureOption("u105_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u105_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u105_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u105_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat kemajuan pesat yang diraihnya, kita mau tidak mau mengakui hasil kerja kerasnya.",
        targetHanzi = "看到 他 的 飞速 进步 ， 大家 不得不 佩服 他 的 毅力 。",
        targetPinyin = "Kàndào tā de fēisù jìnbù , dàjiā bùdébù pèifú tā de yìlì .",
        wordChips = listOf("看到:Kàndào", "他:tā", "的:de", "飞速:fēisù", "进步:jìnbù", "，:,", "大家:dàjiā", "不得不:bùdébù", "佩服:pèifú", "他:tā", "的:de", "毅力:yìlì", "。:."),
        correctAnswer = "看到,他,的,飞速,进步,，,大家,不得不,佩服,他,的,毅力,。",
        audioToSpeak = "看到他的飞速进步，大家不得不佩服他的毅力。"
    ),

    Exercise(
        id = "u105_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s1_p2_m3_1", "不得不", "bùdébù", "mau tidak mau"),
            MatchPairItem("u105_s1_p2_m3_2", "不仅", "bùjǐn", "tidak hanya"),
            MatchPairItem("u105_s1_p2_m3_3", "毅力", "yìlì", "kegigihan"),
            MatchPairItem("u105_s1_p2_m3_4", "视野", "shìyě", "wawasan / cakrawala")
        )
    ),

    Exercise(
        id = "u105_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mau tidak mau / harus",
        sentenceWithBlank = "不得不 (________)",
        targetHanzi = "不得不",
        targetPinyin = "bùdébù",
        correctAnswer = "budebu",
        keyboardKeys = listOf("b", "u", "d", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不得不"
    ),

    Exercise(
        id = "u105_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menguasai HSK 4 tidak hanya memperluas wawasan budaya, tetapi juga membuka peluang karier global.",
        targetHanzi = "学好 汉语 不仅 拓宽 了 文化 视野 ， 而且 增添 了 机遇 。",
        targetPinyin = "Xuéhǎo Hànyǔ bùjǐn tuòkuān le wénhuà shìyě , érqiě zēngtiān le jīyù .",
        wordChips = listOf("学好:Xuéhǎo", "汉语:Hànyǔ", "不仅:bùjǐn", "拓宽:tuòkuān", "了:le", "文化:wénhuà", "视野:shìyě", "，:,", "而且:érqiě", "增添:zēngtiān", "了:le", "机遇:jīyù", "。:."),
        correctAnswer = "学好,汉语,不仅,拓宽,了,文化,视野,，,而且,增添,了,机遇,。",
        illustrationRes = 0,
        audioToSpeak = "学好汉语不仅拓宽了文化视野，而且增添了机遇。"
    ),

    Exercise(
        id = "u105_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由于 客观 条件 限制 ， 研究 小组 不得不 调整 实验 方案 。",
        targetPinyin = "Yóuyú kèguān tiáojiàn xiànzhì , yánjiū xiǎozǔ bùdébù tiáozhěng shíyàn fāngàn .",
        targetTranslation = "Karena keterbatasan kondisi objektif, tim riset terpaksa menyesuaikan rancangan eksperimen.",
        correctAnswer = "Yóuyú kèguān tiáojiàn xiànzhì , yánjiū xiǎozǔ bùdébù tiáozhěng shíyàn fāngàn .\n由于 客观 条件 限制 ， 研究 小组 不得不 调整 实验 方案 。",
        options = listOf(
            "Yóuyú kèguān tiáojiàn xiànzhì , yánjiū xiǎozǔ bùdébù tiáozhěng shíyàn fāngàn .\n由于 客观 条件 限制 ， 研究 小组 不得不 调整 实验 方案 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "由于客观条件限制，研究小组不得不调整实验方案。"
    ),

    Exercise(
        id = "u105_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不仅",
        targetPinyin = "bùjǐn",
        targetTranslation = "tidak hanya",
        correctAnswer = "tidak hanya",
        audioToSpeak = "不仅",
        pictureOptions = listOf(
            PictureOption("u105_s1_p2_opt7_1", "tidak hanya", "", R.drawable.art_pos_up, true),
            PictureOption("u105_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u105_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u105_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u105_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak hanya",
        sentenceWithBlank = "不仅 (________)",
        targetHanzi = "不仅",
        targetPinyin = "bùjǐn",
        correctAnswer = "bujin",
        keyboardKeys = listOf("b", "u", "j", "i", "n", "a", "e", "o", "g", "d", "h", "s"),
        audioToSpeak = "不仅"
    ),

    Exercise(
        id = "u105_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Artikel akademik ini tidak hanya menyajikan data lengkap, tetapi juga analisis tajam.",
        targetHanzi = "这 篇 论文 不仅 论据 充分 ， 而且 分析 十分 透彻 。",
        targetPinyin = "Zhè piān lùnwén bùjǐn lùnjù chōngfèn , érqiě fēnxī shífēn tòuchè .",
        wordChips = listOf("这:Zhè", "篇:piān", "论文:lùnwén", "不仅:bùjǐn", "论据:lùnjù", "充分:chōngfèn", "，:,", "而且:érqiě", "分析:fēnxī", "十分:shífēn", "透彻:tòuchè", "。:."),
        correctAnswer = "这,篇,论文,不仅,论据,充分,，,而且,分析,十分,透彻,。",
        audioToSpeak = "这篇论文不仅论据充分，而且分析十分透彻。"
    ),

    Exercise(
        id = "u105_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s1_p2_m10_1", "不得不", "bùdébù", "terpaksa harus"),
            MatchPairItem("u105_s1_p2_m10_2", "不仅", "bùjǐn", "bukan hanya"),
            MatchPairItem("u105_s1_p2_m10_3", "论据", "lùnjù", "argumen / bukti"),
            MatchPairItem("u105_s1_p2_m10_4", "佩服", "pèifú", "mengagumi")
        )
    )
)
