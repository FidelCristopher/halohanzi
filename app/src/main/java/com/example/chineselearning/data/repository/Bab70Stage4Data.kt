package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 70: Profesi, Industri & Layanan Publik - STAGE 4
// =========================================================================

val bab70Stage4Part1Exercises = listOf(
    Exercise(
        id = "u70_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "律师",
        targetPinyin = "lǜshī",
        targetTranslation = "pengacara",
        correctAnswer = "pengacara",
        audioToSpeak = "律师",
        pictureOptions = listOf(
            PictureOption("u70_s4_p1_opt1_1", "pengacara", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u70_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u70_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u70_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u70_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menandatangani kontrak bisnis sebaiknya berkonsultasi dengan pengacara.",
        targetHanzi = "签 商业 合同 前 最好 先 咨询 专业 律师",
        targetPinyin = "Qiān shāngyè hétong qián zuìhǎo xiān zīxún zhuānyè lǜshī",
        wordChips = listOf("签:Qiān", "商业:shāngyè", "合同:hétong", "前:qián", "最好:zuìhǎo", "先:xiān", "咨询:zīxún", "专业:zhuānyè", "律师:lǜshī"),
        correctAnswer = "签,商业,合同,前,最好,先,咨询,专业,律师",
        audioToSpeak = "签商业合同前最好先咨询专业律师。"
    ),

    Exercise(
        id = "u70_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s4_p1_m3_1", "律师", "lǜshī", "pengacara"),
            MatchPairItem("u70_s4_p1_m3_2", "人生", "rénshēng", "kehidupan manusia"),
            MatchPairItem("u70_s4_p1_m3_3", "合同", "hétong", "kontrak"),
            MatchPairItem("u70_s4_p1_m3_4", "经历", "jīnglì", "pengalaman hidup")
        )
    ),

    Exercise(
        id = "u70_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengacara",
        sentenceWithBlank = "律师 (________)",
        targetHanzi = "律师",
        targetPinyin = "lǜshī",
        correctAnswer = "lvshi",
        keyboardKeys = listOf("l", "v", "s", "h", "i", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "律师"
    ),

    Exercise(
        id = "u70_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap tantangan adalah pelajaran berharga dalam perjalanan kehidupan.",
        targetHanzi = "每次 挑战 都 是 人生 旅途 中 宝贵 的 财富",
        targetPinyin = "Měicì tiǎozhàn dōu shì rénshēng lǚtú zhōng bǎoguì de cáifù",
        wordChips = listOf("每次:Měicì", "挑战:tiǎozhàn", "都:dōu", "是:shì", "人生:rénshēng", "旅途:lǚtú", "中:zhōng", "宝贵:bǎoguì", "的:de", "财富:cáifù"),
        correctAnswer = "每次,挑战,都,是,人生,旅途,中,宝贵,的,财富",
        illustrationRes = 0,
        audioToSpeak = "每次挑战都是人生旅途中宝贵的财富。"
    ),

    Exercise(
        id = "u70_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 律师 专业 地 维护 着 客户 的 权益 。",
        targetPinyin = "Zhèwèi lǜshī zhuānyè de wéihù zhe kèhù de quányì .",
        targetTranslation = "Pengacara tersebut bekerja profesional menjaga hak hukum kliennya.",
        correctAnswer = "Zhèwèi lǜshī zhuānyè de wéihù zhe kèhù de quányì .\n这位 律师 专业 地 维护 着 客户 的 权益 。",
        options = listOf(
            "Zhèwèi lǜshī zhuānyè de wéihù zhe kèhù de quányì .\n这位 律师 专业 地 维护 着 客户 的 权益 。",
            "Zhèwèi huàjiā zhuānxīn de miáohuì zhe Jiāngnán de qiūjǐng .\n这位 画家 专心 地 描绘 着 江南 的 秋景 。",
            "Zhèwèi yuándīng xìxīn de zhàogù zhe huāyuán de méiguī .\n这位 园丁 细心 地 照顾 着 花园 的 玫瑰 。"
        ),
        audioToSpeak = "这位律师专业地维护着客户的权益。"
    ),

    Exercise(
        id = "u70_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人生",
        targetPinyin = "rénshēng",
        targetTranslation = "kehidupan manusia",
        correctAnswer = "kehidupan manusia",
        audioToSpeak = "人生",
        pictureOptions = listOf(
            PictureOption("u70_s4_p1_opt7_1", "kehidupan manusia", "", R.drawable.art_tour_travel, true),
            PictureOption("u70_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u70_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u70_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u70_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehidupan manusia",
        sentenceWithBlank = "人生 (________)",
        targetHanzi = "人生",
        targetPinyin = "rénshēng",
        correctAnswer = "rensheng",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "g", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "人生"
    ),

    Exercise(
        id = "u70_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membaca buku bermutu memperluas wawasan dan memperkaya kehidupan.",
        targetHanzi = "阅读 好书 能 开阔 眼界 丰富 我们 的 人生",
        targetPinyin = "Yuèdú hǎoshū néng kāikuò yǎnjiè fēngfù wǒmen de rénshēng",
        wordChips = listOf("阅读:Yuèdú", "好书:hǎoshū", "能:néng", "开阔:kāikuò", "眼界:yǎnjiè", "丰富:fēngfù", "我们:wǒmen", "的:de", "人生:rénshēng"),
        correctAnswer = "阅读,好书,能,开阔,眼界,丰富,我们,的,人生",
        audioToSpeak = "阅读好书能开阔眼界，丰富我们的人生。"
    ),

    Exercise(
        id = "u70_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s4_p1_m10_1", "律师", "lǜshī", "pengacara"),
            MatchPairItem("u70_s4_p1_m10_2", "人生", "rénshēng", "kehidupan manusia"),
            MatchPairItem("u70_s4_p1_m10_3", "咨询", "zīxún", "berkonsultasi"),
            MatchPairItem("u70_s4_p1_m10_4", "财富", "cáifù", "kekayaan / aset")
        )
    )
)

val bab70Stage4Part2Exercises = listOf(
    Exercise(
        id = "u70_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人员",
        targetPinyin = "rényuán",
        targetTranslation = "personel / staf",
        correctAnswer = "personel / staf",
        audioToSpeak = "人员",
        pictureOptions = listOf(
            PictureOption("u70_s4_p2_opt1_1", "personel / staf", "", R.drawable.art_two_friends, true),
            PictureOption("u70_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u70_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u70_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u70_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Staf layanan bandara dengan ramah membantu penumpang mengurus bagasi.",
        targetHanzi = "机场 工作 人员 热情 帮助 旅客 办理 托运",
        targetPinyin = "Jīchǎng gōngzuò rényuán rèqíng bāngzhù lǚkè bànlǐ tuōyùn",
        wordChips = listOf("机场:Jīchǎng", "工作:gōngzuò", "人员:rényuán", "热情:rèqíng", "帮助:bāngzhù", "旅客:lǚkè", "办理:bànlǐ", "托运:tuōyùn"),
        correctAnswer = "机场,工作,人员,热情,帮助,旅客,办理,托运",
        audioToSpeak = "机场工作人员热情帮助旅客办理托运。"
    ),

    Exercise(
        id = "u70_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s4_p2_m3_1", "人员", "rényuán", "personel / staf"),
            MatchPairItem("u70_s4_p2_m3_2", "食堂", "shítáng", "kantin / ruang makan"),
            MatchPairItem("u70_s4_p2_m3_3", "旅客", "lǚkè", "penumpang / wisatawan"),
            MatchPairItem("u70_s4_p2_m3_4", "卫生", "wèishēng", "kebersihan")
        )
    ),

    Exercise(
        id = "u70_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "personel / staf",
        sentenceWithBlank = "人员 (________)",
        targetHanzi = "人员",
        targetPinyin = "rényuán",
        correctAnswer = "renyuan",
        keyboardKeys = listOf("r", "e", "n", "y", "u", "a", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "人员"
    ),

    Exercise(
        id = "u70_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makanan di kantin kampus kami bersih, terjangkau, dan beragam.",
        targetHanzi = "学校 食堂 的 饭菜 既 卫生 又 便宜 丰富",
        targetPinyin = "Xuéxiào shítáng de fàncài jì wèishēng yòu piányi fēngfù",
        wordChips = listOf("学校:Xuéxiào", "食堂:shítáng", "的:de", "饭菜:fàncài", "既:jì", "卫生:wèishēng", "又:yòu", "便宜:piányi", "丰富:fēngfù"),
        correctAnswer = "学校,食堂,的,饭菜,既,卫生,又,便宜,丰富",
        illustrationRes = 0,
        audioToSpeak = "学校食堂的饭菜既卫生又便宜丰富。"
    ),

    Exercise(
        id = "u70_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 中午 我们 一起 去 公司 食堂 吃饭 吧 。",
        targetPinyin = "Jīntiān zhōngwǔ wǒmen yìqǐ qù gōngsī shítáng chīfàn ba .",
        targetTranslation = "Siang ini mari kita makan bersama di kantin perusahaan.",
        correctAnswer = "Jīntiān zhōngwǔ wǒmen yìqǐ qù gōngsī shítáng chīfàn ba .\n今天 中午 我们 一起 去 公司 食堂 吃饭 吧 。",
        options = listOf(
            "Jīntiān zhōngwǔ wǒmen yìqǐ qù gōngsī shítáng chīfàn ba .\n今天 中午 我们 一起 去 公司 食堂 吃饭 吧 。",
            "Míngtiān shàngwǔ wǒmen yìqǐ qù chéngshì gōngyuán sànbù ba .\n明天 上午 我们 一起 去 城市 公园 散步 吧 。",
            "Zhōumò xiàwǔ wǒmen yìqǐ qù tǐyù zhōngxīn dǎqiú ba .\n周末 下午 我们 一起 去 体育 中心 打球 吧 。"
        ),
        audioToSpeak = "今天中午我们一起去公司食堂吃饭吧。"
    ),

    Exercise(
        id = "u70_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食堂",
        targetPinyin = "shítáng",
        targetTranslation = "kantin / ruang makan",
        correctAnswer = "kantin / ruang makan",
        audioToSpeak = "食堂",
        pictureOptions = listOf(
            PictureOption("u70_s4_p2_opt7_1", "kantin / ruang makan", "", R.drawable.art_food_rice, true),
            PictureOption("u70_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u70_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u70_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u70_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kantin / ruang makan",
        sentenceWithBlank = "食堂 (________)",
        targetHanzi = "食堂",
        targetPinyin = "shítáng",
        correctAnswer = "shitang",
        keyboardKeys = listOf("s", "h", "i", "t", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "食堂"
    ),

    Exercise(
        id = "u70_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh personel penyelenggara acara sudah tiba di lokasi lebih awal.",
        targetHanzi = "所有 活动 工作 人员 都 已经 提前 到场",
        targetPinyin = "Suǒyǒu huódòng gōngzuò rényuán dōu yǐjīng tíqián dàochǎng",
        wordChips = listOf("所有:Suǒyǒu", "活动:huódòng", "工作:gōngzuò", "人员:rényuán", "都:dōu", "已经:yǐjīng", "提前:tíqián", "到场:dàochǎng"),
        correctAnswer = "所有,活动,工作,人员,都,已经,提前,到场",
        audioToSpeak = "所有活动工作人员都已经提前到场。"
    ),

    Exercise(
        id = "u70_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s4_p2_m10_1", "律师", "lǜshī", "pengacara"),
            MatchPairItem("u70_s4_p2_m10_2", "人生", "rénshēng", "kehidupan manusia"),
            MatchPairItem("u70_s4_p2_m10_3", "人员", "rényuán", "personel / staf"),
            MatchPairItem("u70_s4_p2_m10_4", "食堂", "shítáng", "kantin")
        )
    )
)
