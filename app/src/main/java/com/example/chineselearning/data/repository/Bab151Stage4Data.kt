package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage4Part1Exercises = listOf(
    Exercise(
        id = "u151_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体会",
        targetPinyin = "tǐhuì",
        targetTranslation = "menghayati / memahami mendalam",
        correctAnswer = "menghayati / memahami mendalam",
        audioToSpeak = "体会",
        pictureOptions = listOf(
            PictureOption("u151_s4_p1_opt1_1", "menghayati / memahami mendalam", "", R.drawable.art_edu_study, true),
            PictureOption("u151_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u151_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya dengan mengalami sendiri barulah kita benar-benar menghayati kerja keras orang tua.",
        targetHanzi = "亲身 经历 后 才 能 深切 体会 父母 辛劳 。",
        targetPinyin = "Qīnshēn jīnglì hòu cái néng shēnqiè tǐhuì fùmǔ xīnláo .",
        wordChips = listOf("亲身:Qīnshēn", "经历:jīnglì", "后:hòu", "才:cái", "能:néng", "深切:shēnqiè", "体会:tǐhuì", "父母:fùmǔ", "辛劳:xīnláo", "。:."),
        correctAnswer = "亲身,经历,后,才,能,深切,体会,父母,辛劳,。",
        audioToSpeak = "亲身经历后才能深切体会父母辛劳。"
    ),

    Exercise(
        id = "u151_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s4_p1_m3_1", "体会", "tǐhuì", "menghayati / memahami"),
            MatchPairItem("u151_s4_p1_m3_2", "意识", "yìshí", "kesadaran / menyadari"),
            MatchPairItem("u151_s4_p1_m3_3", "知名", "zhīmíng", "terkenal / ternama"),
            MatchPairItem("u151_s4_p1_m3_4", "周年", "zhōunián", "peringatan tahunan")
        )
    ),

    Exercise(
        id = "u151_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghayati / memahami mendalam",
        sentenceWithBlank = "体会 (________)",
        targetHanzi = "体会",
        targetPinyin = "tǐhuì",
        correctAnswer = "tihui",
        keyboardKeys = listOf("t", "i", "h", "u", "y", "s", "z", "m", "n", "g", "o", "a"),
        audioToSpeak = "体会"
    ),

    Exercise(
        id = "u151_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semakin banyak orang menyadari pentingnya menjaga keseimbangan kesehatan mental.",
        targetHanzi = "越来越 多 的 人 意识 到 心理 健康 的 重要 。",
        targetPinyin = "Yuèláiyuè duō de rén yìshí dào xīnlǐ jiànkāng de zhòngyào .",
        wordChips = listOf("越来越:Yuèláiyuè", "多:duō", "的:de", "人:rén", "意识:yìshí", "到:dào", "心理:xīnlǐ", "健康:jiànkāng", "的:de", "重要:zhòngyào", "。:."),
        correctAnswer = "越来越,多,的,人,意识,到,心理,健康,的,重要,。",
        illustrationRes = 0,
        audioToSpeak = "越来越多的人意识到心理健康的重要。"
    ),

    Exercise(
        id = "u151_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "仔细 朗读 这 首 诗 ， 你 会 体会 到 别样 的 意境 。",
        targetPinyin = "Zǐxì lǎngdú zhè shǒu shī , nǐ huì tǐhuì dào biéyàng de yìjìng .",
        targetTranslation = "Bacalah puisi ini dengan saksama, kamu akan menghayati suasana batin yang istimewa.",
        correctAnswer = "Zǐxì lǎngdú zhè shǒu shī , nǐ huì tǐhuì dào biéyàng de yìjìng .\n仔细 朗读 这 首 诗 ， 你 会 体会 到 别样 的 意境 。",
        options = listOf(
            "Zǐxì lǎngdú zhè shǒu shī , nǐ huì tǐhuì dào biéyàng de yìjìng .\n仔细 朗读 这 首 诗 ， 你 会 体会 到 别样 的 意境 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "仔细朗读这首诗，你会体会到别样的意境。"
    ),

    Exercise(
        id = "u151_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意识",
        targetPinyin = "yìshí",
        targetTranslation = "kesadaran / menyadari",
        correctAnswer = "kesadaran / menyadari",
        audioToSpeak = "意识",
        pictureOptions = listOf(
            PictureOption("u151_s4_p1_opt7_1", "kesadaran / menyadari", "", R.drawable.art_log_question, true),
            PictureOption("u151_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u151_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u151_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesadaran / menyadari",
        sentenceWithBlank = "意识 (________)",
        targetHanzi = "意识",
        targetPinyin = "yìshí",
        correctAnswer = "yishi",
        keyboardKeys = listOf("y", "i", "s", "h", "t", "u", "z", "m", "n", "g", "o", "a"),
        audioToSpeak = "意识"
    ),

    Exercise(
        id = "u151_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meningkatkan kesadaran pelestarian lingkungan dimulai dari kebiasaan kecil sehari-hari.",
        targetHanzi = "提高 环保 意识 从 日常 小事 做起 。",
        targetPinyin = "Tígāo huánbǎo yìshí cóng rìcháng xiǎoshì zuòqǐ .",
        wordChips = listOf("提高:Tígāo", "环保:huánbǎo", "意识:yìshí", "从:cóng", "日常:rìcháng", "小事:xiǎoshì", "做起:zuòqǐ", "。:."),
        correctAnswer = "提高,环保,意识,从,日常,小事,做起,。",
        audioToSpeak = "提高环保意识从日常小事做起。"
    ),

    Exercise(
        id = "u151_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 很 快 意识 到 自己 的 疏忽 并 及时 改正 了 。",
        targetPinyin = "Tā hěn kuài yìshí dào zìjǐ de shūhu bìng jíshí gǎizhèng le .",
        targetTranslation = "Dia segera menyadari kelalaiannya sendiri dan memperbaikinya tepat waktu.",
        correctAnswer = "Tā hěn kuài yìshí dào zìjǐ de shūhu bìng jíshí gǎizhèng le .\n他 很 快 意识 到 自己 的 疏忽 并 及时 改正 了 。",
        options = listOf(
            "Tā hěn kuài yìshí dào zìjǐ de shūhu bìng jíshí gǎizhèng le .\n他 很 快 意识 到 自己 的 疏忽 并 及时 改正 了 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "他很快意识到自己的疏忽并及时改正了。"
    )
)

val bab151Stage4Part2Exercises = listOf(
    Exercise(
        id = "u151_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "知名",
        targetPinyin = "zhīmíng",
        targetTranslation = "terkenal / ternama",
        correctAnswer = "terkenal / ternama",
        audioToSpeak = "知名",
        pictureOptions = listOf(
            PictureOption("u151_s4_p2_opt1_1", "terkenal / ternama", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u151_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s4_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u151_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Profesor itu adalah ilmuwan kognitif ternama yang telah menulis banyak buku.",
        targetHanzi = "那 位 教授 是 国际 知名 的 科学家 。",
        targetPinyin = "Nà wèi jiàoshòu shì guójì zhīmíng de kēxuéjiā .",
        wordChips = listOf("那:Nà", "位:wèi", "教授:jiàoshòu", "是:shì", "国际:guójì", "知名:zhīmíng", "的:de", "科学家:kēxuéjiā", "。:."),
        correctAnswer = "那,位,教授,是,国际,知名,的,科学家,。",
        audioToSpeak = "那位教授是国际知名的科学家。"
    ),

    Exercise(
        id = "u151_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s4_p2_m3_1", "知名", "zhīmíng", "terkenal / ternama"),
            MatchPairItem("u151_s4_p2_m3_2", "周年", "zhōunián", "peringatan tahunan"),
            MatchPairItem("u151_s4_p2_m3_3", "体会", "tǐhuì", "menghayati"),
            MatchPairItem("u151_s4_p2_m3_4", "意识", "yìshí", "kesadaran")
        )
    ),

    Exercise(
        id = "u151_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkenal / ternama",
        sentenceWithBlank = "知名 (________)",
        targetHanzi = "知名",
        targetPinyin = "zhīmíng",
        correctAnswer = "zhiming",
        keyboardKeys = listOf("z", "h", "i", "m", "n", "g", "o", "u", "a", "t", "y", "s"),
        audioToSpeak = "知名"
    ),

    Exercise(
        id = "u151_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bulan depan universitas kami akan menggelar acara peringatan ulang tahun kelima puluh.",
        targetHanzi = "下 个 月 学校 举行 建校 五十 周年 庆典 。",
        targetPinyin = "Xià ge yuè xuéxiào jǔxíng jiànxiào wǔshí zhōunián qìngdiǎn .",
        wordChips = listOf("下:Xià", "个:ge", "月:yuè", "学校:xuéxiào", "举行:jǔxíng", "建校:jiànxiào", "五十:wǔshí", "周年:zhōunián", "庆典:qìngdiǎn", "。:."),
        correctAnswer = "下,个,月,学校,举行,建校,五十,周年,庆典,。",
        illustrationRes = 0,
        audioToSpeak = "下个月学校举行建校五十周年庆典。"
    ),

    Exercise(
        id = "u151_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 所 大学 培养 出 了 许多 知名 学者 与 工程师 。",
        targetPinyin = "Zhè suǒ dàxué péiyǎng chū le xǔduō zhīmíng xuézhě yǔ gōngchéngshī .",
        targetTranslation = "Universitas ini telah melahirkan banyak sarjana dan insinyur ternama.",
        correctAnswer = "Zhè suǒ dàxué péiyǎng chū le xǔduō zhīmíng xuézhě yǔ gōngchéngshī .\n这 所 大学 培养 出 了 许多 知名 学者 与 工程师 。",
        options = listOf(
            "Zhè suǒ dàxué péiyǎng chū le xǔduō zhīmíng xuézhě yǔ gōngchéngshī .\n这 所 大学 培养 出 了 许多 知名 学者 与 工程师 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这所大学培养出了许多知名学者与工程师。"
    ),

    Exercise(
        id = "u151_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周年",
        targetPinyin = "zhōunián",
        targetTranslation = "peringatan tahunan",
        correctAnswer = "peringatan tahunan",
        audioToSpeak = "周年",
        pictureOptions = listOf(
            PictureOption("u151_s4_p2_opt7_1", "peringatan tahunan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u151_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u151_s4_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u151_s4_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u151_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peringatan tahunan",
        sentenceWithBlank = "周年 (________)",
        targetHanzi = "周年",
        targetPinyin = "zhōunián",
        correctAnswer = "zhounian",
        keyboardKeys = listOf("z", "h", "o", "u", "n", "i", "a", "m", "g", "t", "y", "s"),
        audioToSpeak = "周年"
    ),

    Exercise(
        id = "u151_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Museum ini merayakan peringatan sepuluh tahun pembukaannya dengan pameran khusus.",
        targetHanzi = "博物馆 举办 展览 庆祝 开馆 十 周年 。",
        targetPinyin = "Bówùguǎn jǔbàn zhǎnlǎn qìngzhù kāiguǎn shí zhōunián .",
        wordChips = listOf("博物馆:Bówùguǎn", "举办:jǔbàn", "展览:zhǎnlǎn", "庆祝:qìngzhù", "开馆:kāiguǎn", "十:shí", "周年:zhōunián", "。:."),
        correctAnswer = "博物馆,举办,展览,庆祝,开馆,十,周年,。",
        audioToSpeak = "博物馆举办展览庆祝开馆十周年。"
    ),

    Exercise(
        id = "u151_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 建校 周年 活动 中 ， 校友 们 分享 了 珍贵 体会 。",
        targetPinyin = "Zài jiànxiào zhōunián huódòng zhōng , xiàoyǒu men fēnxiǎng le zhēnguì tǐhuì .",
        targetTranslation = "Dalam acara peringatan hari jadi kampus, para alumni berbagi penghayatan berharga.",
        correctAnswer = "Zài jiànxiào zhōunián huódòng zhōng , xiàoyǒu men fēnxiǎng le zhēnguì tǐhuì .\n在 建校 周年 活动 中 ， 校友 们 分享 了 珍贵 体会 。",
        options = listOf(
            "Zài jiànxiào zhōunián huódòng zhōng , xiàoyǒu men fēnxiǎng le zhēnguì tǐhuì .\n在 建校 周年 活动 中 ， 校友 们 分享 了 珍贵 体会 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "在建校周年活动中，校友们分享了珍贵体会。"
    )
)
