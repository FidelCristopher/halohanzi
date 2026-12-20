package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage3Part1Exercises = listOf(
    Exercise(
        id = "u105_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全部",
        targetPinyin = "quánbù",
        targetTranslation = "seluruhnya / semuanya",
        correctAnswer = "seluruhnya / semuanya",
        audioToSpeak = "全部",
        pictureOptions = listOf(
            PictureOption("u105_s3_p1_opt1_1", "seluruhnya / semuanya", "", R.drawable.art_edu_school, true),
            PictureOption("u105_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u105_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u105_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u105_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat! Kamu telah berhasil menyelesaikan seluruh seribu kosakata resmi HSK 4.",
        targetHanzi = "祝贺 你 圆满 学完 了 新四级 的 全部 一千 词 ！",
        targetPinyin = "Zhùhè nǐ yuánmǎn xuéwán le Xīnsìjí de quánbù yìqiān cí !",
        wordChips = listOf("祝贺:Zhùhè", "你:nǐ", "圆满:yuánmǎn", "学完:xuéwán", "了:le", "新四级:Xīnsìjí", "的:de", "全部:quánbù", "一千:yìqiān", "词:cí", "！:!"),
        correctAnswer = "祝贺,你,圆满,学完,了,新四级,的,全部,一千,词,！",
        audioToSpeak = "祝贺你圆满学完了新四级的全部一千词！"
    ),

    Exercise(
        id = "u105_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s3_p1_m3_1", "全部", "quánbù", "seluruhnya"),
            MatchPairItem("u105_s3_p1_m3_2", "全都", "quándōu", "semuanya tanpa kecuali"),
            MatchPairItem("u105_s3_p1_m3_3", "祝贺", "zhùhè", "mengucapkan selamat"),
            MatchPairItem("u105_s3_p1_m3_4", "迈向", "màixiàng", "melangkah menuju")
        )
    ),

    Exercise(
        id = "u105_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seluruhnya / semuanya",
        sentenceWithBlank = "全部 (________)",
        targetHanzi = "全部",
        targetPinyin = "quánbù",
        correctAnswer = "quanbu",
        keyboardKeys = listOf("q", "u", "a", "n", "b", "e", "i", "o", "g", "d", "h", "s"),
        audioToSpeak = "全部"
    ),

    Exercise(
        id = "u105_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh latihan menyimak, membaca, dan menyusun kalimat semuanya telah kamu selesaikan dengan gemilang.",
        targetHanzi = "听力 、 阅读 和 组句 练习 你 全都 高分 通过 了 。",
        targetPinyin = "Tīnglì , yuèdú hé zǔjù liànxí nǐ quándōu gāofēn tōngguò le .",
        wordChips = listOf("听力:Tīnglì", "、:,", "阅读:yuèdú", "和:hé", "组句:zǔjù", "练习:liànxí", "你:nǐ", "全都:quándōu", "高分:gāofēn", "通过:tōngguò", "了:le", "。:."),
        correctAnswer = "听力,、,阅读,和,组句,练习,你,全都,高分,通过,了,。",
        illustrationRes = 0,
        audioToSpeak = "听力、阅读和组句练习你全都高分通过了。"
    ),

    Exercise(
        id = "u105_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只有 把 全部 知识点 融会贯通 ， 才能 游刃有余 。",
        targetPinyin = "Zhǐyǒu bǎ quánbù zhīshidiǎn rónghuìguàntōng , cáinéng yóurènyǒuyú .",
        targetTranslation = "Hanya dengan memadukan seluruh poin pengetahuan secara utuh, kita dapat menguasainya dengan leluasa.",
        correctAnswer = "Zhǐyǒu bǎ quánbù zhīshidiǎn rónghuìguàntōng , cáinéng yóurènyǒuyú .\n只有 把 全部 知识点 融会贯通 ， 才能 游刃有余 。",
        options = listOf(
            "Zhǐyǒu bǎ quánbù zhīshidiǎn rónghuìguàntōng , cáinéng yóurènyǒuyú .\n只有 把 全部 知识点 融会贯通 ， 才能 游刃有余 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "只有把全部知识点融会贯通，才能游刃有余。"
    ),

    Exercise(
        id = "u105_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全都",
        targetPinyin = "quándōu",
        targetTranslation = "semuanya seluruhnya",
        correctAnswer = "semuanya seluruhnya",
        audioToSpeak = "全都",
        pictureOptions = listOf(
            PictureOption("u105_s3_p1_opt7_1", "semuanya seluruhnya", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u105_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u105_s3_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u105_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u105_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semuanya seluruhnya",
        sentenceWithBlank = "全都 (________)",
        targetHanzi = "全都",
        targetPinyin = "quándōu",
        correctAnswer = "quandou",
        keyboardKeys = listOf("q", "u", "a", "n", "d", "o", "e", "i", "g", "b", "h", "s"),
        audioToSpeak = "全都"
    ),

    Exercise(
        id = "u105_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua materi yang semula terasa sulit, kini semuanya sudah kamu pahami secara mendalam.",
        targetHanzi = "曾经 觉得 难懂 的 语法 ， 如今 全都 迎刃而解 了 。",
        targetPinyin = "Céngjīng juéde nándǒng de yǔfǎ , rújīn quándōu yíngrènérjiě le .",
        wordChips = listOf("曾经:Céngjīng", "觉得:juéde", "难懂:nándǒng", "的:de", "语法:yǔfǎ", "，:,", "如今:rújīn", "全都:quándōu", "迎刃而解:yíngrènérjiě", "了:le", "。:."),
        correctAnswer = "曾经,觉得,难懂,的,语法,，,如今,全都,迎刃而解,了,。",
        audioToSpeak = "曾经觉得难懂的语法，如今全都迎刃而解了。"
    ),

    Exercise(
        id = "u105_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s3_p1_m10_1", "全部", "quánbù", "keseluruhan"),
            MatchPairItem("u105_s3_p1_m10_2", "全都", "quándōu", "seluruhnya tanpa sisa"),
            MatchPairItem("u105_s3_p1_m10_3", "听力", "tīnglì", "kemampuan menyimak"),
            MatchPairItem("u105_s3_p1_m10_4", "语法", "yǔfǎ", "tata bahasa")
        )
    )
)

val bab105Stage3Part2Exercises = listOf(
    Exercise(
        id = "u105_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甚至",
        targetPinyin = "shènzhì",
        targetTranslation = "bahkan",
        correctAnswer = "bahkan",
        audioToSpeak = "甚至",
        pictureOptions = listOf(
            PictureOption("u105_s3_p2_opt1_1", "bahkan", "", R.drawable.art_pos_up, true),
            PictureOption("u105_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u105_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u105_s3_p2_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u105_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa Mandarinnya semakin fasih, bahkan mampu memahami wacana berita akademik tanpa kamus.",
        targetHanzi = "他 的 汉语 越来越 流利 ， 甚至 能 读懂 学术 文章 。",
        targetPinyin = "Tā de Hànyǔ yuèláiyuè liúlì , shènzhì néng dúdǒng xuéshù wénzhāng .",
        wordChips = listOf("他:Tā", "的:de", "汉语:Hànyǔ", "越来越:yuèláiyuè", "流利:liúlì", "，:,", "甚至:shènzhì", "能:néng", "读懂:dúdǒng", "学术:xuéshù", "文章:wénzhāng", "。:."),
        correctAnswer = "他,的,汉语,越来越,流利,，,甚至,能,读懂,学术,文章,。",
        audioToSpeak = "他的汉语越来越流利，甚至能读懂学术文章。"
    ),

    Exercise(
        id = "u105_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s3_p2_m3_1", "甚至", "shènzhì", "bahkan"),
            MatchPairItem("u105_s3_p2_m3_2", "使", "shǐ", "membuat / menyebabkan"),
            MatchPairItem("u105_s3_p2_m3_3", "篇章", "piānzhāng", "wacana / teks utuh"),
            MatchPairItem("u105_s3_p2_m3_4", "信心", "xìnxīn", "rasa percaya diri")
        )
    ),

    Exercise(
        id = "u105_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahkan",
        sentenceWithBlank = "甚至 (________)",
        targetHanzi = "甚至",
        targetPinyin = "shènzhì",
        correctAnswer = "shenzhi",
        keyboardKeys = listOf("s", "h", "e", "n", "z", "i", "a", "o", "u", "g", "b", "d"),
        audioToSpeak = "甚至"
    ),

    Exercise(
        id = "u105_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Latihan terstruktur dari Bab 1 hingga Bab 105 membuat kemampuan bahasamu meningkat luar biasa.",
        targetHanzi = "系统 的 练习 使 你 的 语言 能力 得到 全面 飞跃 。",
        targetPinyin = "Xìtǒng de liànxí shǐ nǐ de yǔyán nénglì dédào quánmiàn fēiyuè .",
        wordChips = listOf("系统:Xìtǒng", "的:de", "练习:liànxí", "使:shǐ", "你:nǐ", "的:de", "语言:yǔyán", "能力:nénglì", "得到:dédào", "全面:quánmiàn", "飞跃:fēiyuè", "。:."),
        correctAnswer = "系统,的,练习,使,你,的,语言,能力,得到,全面,飞跃,。",
        illustrationRes = 0,
        audioToSpeak = "系统的练习使你的语言能力得到全面飞跃。"
    ),

    Exercise(
        id = "u105_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "深入 理解 文化 背景 甚至 能 帮 你 读懂 古典 诗词 。",
        targetPinyin = "Shēnrù lǐjiě wénhuà bèijǐng shènzhì néng bāng nǐ dúdǒng gǔdiǎn shīcí .",
        targetTranslation = "Memahami latar budaya secara mendalam bahkan dapat membantumu memahami puisi klasik.",
        correctAnswer = "Shēnrù lǐjiě wénhuà bèijǐng shènzhì néng bāng nǐ dúdǒng gǔdiǎn shīcí .\n深入 理解 文化 背景 甚至 能 帮 你 读懂 古典 诗词 。",
        options = listOf(
            "Shēnrù lǐjiě wénhuà bèijǐng shènzhì néng bāng nǐ dúdǒng gǔdiǎn shīcí .\n深入 理解 文化 背景 甚至 能 帮 你 读懂 古典 诗词 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "深入理解文化背景甚至能帮你读懂古典诗词。"
    ),

    Exercise(
        id = "u105_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使",
        targetPinyin = "shǐ",
        targetTranslation = "membuat / menyebabkan",
        correctAnswer = "membuat / menyebabkan",
        audioToSpeak = "使",
        pictureOptions = listOf(
            PictureOption("u105_s3_p2_opt7_1", "membuat / menyebabkan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u105_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u105_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u105_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u105_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat / menyebabkan",
        sentenceWithBlank = "使 (________)",
        targetHanzi = "使",
        targetPinyin = "shǐ",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "b", "d", "t"),
        audioToSpeak = "使"
    ),

    Exercise(
        id = "u105_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keberhasilan menyelesaikan tantangan HSK 4 membuat kita semakin percaya diri menuju HSK 5.",
        targetHanzi = "通关 四级 挑战 使 我们 更有 信心 迈向 五级 。",
        targetPinyin = "Tōngguān sìjí tiǎozhàn shǐ wǒmen gèngyǒu xìnxīn màixiàng wǔjí .",
        wordChips = listOf("通关:Tōngguān", "四级:sìjí", "挑战:tiǎozhàn", "使:shǐ", "我们:wǒmen", "更有:gèngyǒu", "信心:xìnxīn", "迈向:màixiàng", "五级:wǔjí", "。:."),
        correctAnswer = "通关,四级,挑战,使,我们,更有,信心,迈向,五级,。",
        audioToSpeak = "通关四级挑战使我们更有信心迈向五级。"
    ),

    Exercise(
        id = "u105_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s3_p2_m10_1", "甚至", "shènzhì", "sampai-sampai"),
            MatchPairItem("u105_s3_p2_m10_2", "使", "shǐ", "menjadikan"),
            MatchPairItem("u105_s3_p2_m10_3", "飞跃", "fēiyuè", "lompatan besar"),
            MatchPairItem("u105_s3_p2_m10_4", "通关", "tōngguān", "menuntaskan level")
        )
    )
)
