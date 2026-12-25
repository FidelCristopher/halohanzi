package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage1Part1Exercises = listOf(
    Exercise(
        id = "u163_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "曾",
        targetPinyin = "céng",
        targetTranslation = "pernah",
        correctAnswer = "pernah",
        audioToSpeak = "曾",
        pictureOptions = listOf(
            PictureOption("u163_s1_p1_opt1_1", "pernah", "", R.drawable.art_calendar_clock, true),
            PictureOption("u163_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u163_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u163_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u163_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创新",
        targetPinyin = "chuàngxīn",
        targetTranslation = "inovasi / berinovasi",
        correctAnswer = "inovasi / berinovasi",
        audioToSpeak = "创新",
        pictureOptions = listOf(
            PictureOption("u163_s1_p1_opt2_1", "inovasi / berinovasi", "", R.drawable.art_gram_future, true),
            PictureOption("u163_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u163_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u163_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u163_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s1_p1_m3_1", "曾", "céng", "pernah"),
            MatchPairItem("u163_s1_p1_m3_2", "创新", "chuàngxīn", "inovasi / berinovasi"),
            MatchPairItem("u163_s1_p1_m3_3", "创业", "chuàngyè", "merintis usaha"),
            MatchPairItem("u163_s1_p1_m3_4", "对手", "duìshǒu", "pesaing / lawan")
        )
    ),

    Exercise(
        id = "u163_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pernah",
        sentenceWithBlank = "曾 (________)",
        targetHanzi = "曾",
        targetPinyin = "céng",
        correctAnswer = "ceng",
        keyboardKeys = listOf("c", "e", "n", "g", "h", "u", "a", "x", "i", "y", "d", "s"),
        audioToSpeak = "曾"
    ),

    Exercise(
        id = "u163_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "inovasi / berinovasi",
        sentenceWithBlank = "创新 (________)",
        targetHanzi = "创新",
        targetPinyin = "chuàngxīn",
        correctAnswer = "chuangxin",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "x", "i", "e", "y", "d", "s"),
        audioToSpeak = "创新"
    ),

    Exercise(
        id = "u163_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 企业家 曾 在 校园 分享 过 自己 的 奋斗 故事 。",
        targetPinyin = "Zhè wèi qǐyèjiā céng zài xiàoyuán fēnxiǎng guo zìjǐ de fèndòu gùshi .",
        targetTranslation = "Pengusaha ini pernah berbagi kisah perjuangannya di kampus.",
        correctAnswer = "Zhè wèi qǐyèjiā céng zài xiàoyuán fēnxiǎng guo zìjǐ de fèndòu gùshi .\n这 位 企业家 曾 在 校园 分享 过 自己 的 奋斗 故事 。",
        options = listOf(
            "Zhè wèi qǐyèjiā céng zài xiàoyuán fēnxiǎng guo zìjǐ de fèndòu gùshi .\n这 位 企业家 曾 在 校园 分享 过 自己 的 奋斗 故事 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这位企业家曾在校园分享过自己的奋斗故事。"
    ),

    Exercise(
        id = "u163_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只有 持续 创新 ， 企业 才能 在 市场 中 脱颖而出 。",
        targetPinyin = "Zhǐyǒu chíxù chuàngxīn , qǐyè cáinéng zài shìchǎng zhōng tuōyǐngérchū .",
        targetTranslation = "Hanya dengan terus berinovasi, perusahaan bisa tampil menonjol di pasar.",
        correctAnswer = "Zhǐyǒu chíxù chuàngxīn , qǐyè cáinéng zài shìchǎng zhōng tuōyǐngérchū .\n只有 持续 创新 ， 企业 才能 在 市场 中 脱颖而出 。",
        options = listOf(
            "Zhǐyǒu chíxù chuàngxīn , qǐyè cáinéng zài shìchǎng zhōng tuōyǐngérchū .\n只有 持续 创新 ， 企业 才能 在 市场 中 脱颖而出 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "只有持续创新，企业才能在市场中脱颖而出。"
    ),

    Exercise(
        id = "u163_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semangat berinovasi adalah penggerak utama kemajuan perusahaan teknologi.",
        targetHanzi = "创新 精神 是 科技 企业 发展 的 动力 。",
        targetPinyin = "Chuàngxīn jīngshén shì kējì qǐyè fāzhǎn de dònglì .",
        wordChips = listOf("创新:Chuàngxīn", "精神:jīngshén", "是:shì", "科技:kējì", "企业:qǐyè", "发展:fāzhǎn", "的:de", "动力:dònglì", "。:."),
        correctAnswer = "创新,精神,是,科技,企业,发展,的,动力,。",
        illustrationRes = 0,
        audioToSpeak = "创新精神是科技企业发展的动力。"
    ),

    Exercise(
        id = "u163_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia pernah bekerja sebagai insinyur di pusat riset selama lima tahun.",
        targetHanzi = "他 曾 在 研究 中心 担任 工程师 五 年 。",
        targetPinyin = "Tā céng zài yánjiū zhōngxīn dānrèn gōngchéngshī wǔ nián .",
        wordChips = listOf("他:Tā", "曾:céng", "在:zài", "研究:yánjiū", "中心:zhōngxīn", "担任:dānrèn", "工程师:gōngchéngshī", "五:wǔ", "年:nián", "。:."),
        correctAnswer = "他,曾,在,研究,中心,担任,工程师,五,年,。",
        audioToSpeak = "他曾在研究中心担任工程师五年。"
    ),

    Exercise(
        id = "u163_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim desain meluncurkan produk baru yang sangat inovatif dan ramah lingkungan.",
        targetHanzi = "设计 团队 推出 了 非常 创新 的 产品 。",
        targetPinyin = "Shèjì tuánduì tuīchū le fēicháng chuàngxīn de chǎnpǐn .",
        wordChips = listOf("设计:Shèjì", "团队:tuánduì", "推出:tuīchū", "了:le", "非常:fēicháng", "创新:chuàngxīn", "的:de", "产品:chǎnpǐn", "。:."),
        correctAnswer = "设计,团队,推出,了,非常,创新,的,产品,。",
        audioToSpeak = "设计团队推出了非常创新的产品。"
    )
)

val bab163Stage1Part2Exercises = listOf(
    Exercise(
        id = "u163_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创业",
        targetPinyin = "chuàngyè",
        targetTranslation = "merintis usaha",
        correctAnswer = "merintis usaha",
        audioToSpeak = "创业",
        pictureOptions = listOf(
            PictureOption("u163_s1_p2_opt1_1", "merintis usaha", "", R.drawable.art_work_office, true),
            PictureOption("u163_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u163_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u163_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u163_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对手",
        targetPinyin = "duìshǒu",
        targetTranslation = "pesaing / lawan",
        correctAnswer = "pesaing / lawan",
        audioToSpeak = "对手",
        pictureOptions = listOf(
            PictureOption("u163_s1_p2_opt2_1", "pesaing / lawan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u163_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u163_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u163_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u163_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s1_p2_m3_1", "创业", "chuàngyè", "merintis usaha"),
            MatchPairItem("u163_s1_p2_m3_2", "对手", "duìshǒu", "pesaing / lawan"),
            MatchPairItem("u163_s1_p2_m3_3", "曾", "céng", "pernah"),
            MatchPairItem("u163_s1_p2_m3_4", "创新", "chuàngxīn", "inovasi / berinovasi")
        )
    ),

    Exercise(
        id = "u163_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merintis usaha",
        sentenceWithBlank = "创业 (________)",
        targetHanzi = "创业",
        targetPinyin = "chuàngyè",
        correctAnswer = "chuangye",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "y", "e", "d", "i", "s", "o"),
        audioToSpeak = "创业"
    ),

    Exercise(
        id = "u163_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesaing / lawan",
        sentenceWithBlank = "对手 (________)",
        targetHanzi = "对手",
        targetPinyin = "duìshǒu",
        correctAnswer = "duishou",
        keyboardKeys = listOf("d", "u", "i", "s", "h", "o", "c", "a", "n", "g", "y", "e"),
        audioToSpeak = "对手"
    ),

    Exercise(
        id = "u163_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 毕业 后 ， 三 位 好友 携手 创业 开办 了 设计 公司 。",
        targetPinyin = "Dàxué bìyè hòu , sān wèi hǎoyǒu xiéshǒu chuàngyè kāibàn le shèjì gōngsī .",
        targetTranslation = "Setelah lulus kuliah, tiga sahabat bergandengan merintis usaha mendirikan perusahaan desain.",
        correctAnswer = "Dàxué bìyè hòu , sān wèi hǎoyǒu xiéshǒu chuàngyè kāibàn le shèjì gōngsī .\n大学 毕业 后 ， 三 位 好友 携手 创业 开办 了 设计 公司 。",
        options = listOf(
            "Dàxué bìyè hòu , sān wèi hǎoyǒu xiéshǒu chuàngyè kāibàn le shèjì gōngsī .\n大学 毕业 后 ， 三 位 好友 携手 创业 开办 了 设计 公司 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "大学毕业后，三位好友携手创业开办了设计公司。"
    ),

    Exercise(
        id = "u163_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "强大 的 竞争 对手 往往 能 促使 我们 不断 进步 。",
        targetPinyin = "Qiángdà de jìngzhēng duìshǒu wǎngwǎng néng cùshǐ wǒmen búduàn jìnbù .",
        targetTranslation = "Pesaing yang tangguh kerap mendorong kita untuk terus berkembang maju.",
        correctAnswer = "Qiángdà de jìngzhēng duìshǒu wǎngwǎng néng cùshǐ wǒmen búduàn jìnbù .\n强大 的 竞争 对手 往往 能 促使 我们 不断 进步 。",
        options = listOf(
            "Qiángdà de jìngzhēng duìshǒu wǎngwǎng néng cùshǐ wǒmen búduàn jìnbù .\n强大 的 竞争 对手 往往 能 促使 我们 不断 进步 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "强大的竞争对手往往能促使我们不断进步。"
    ),

    Exercise(
        id = "u163_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merintis usaha memerlukan keberanian sekaligus perencanaan pasar yang realistis.",
        targetHanzi = "创业 既 需要 勇气 也 需要 理性 规划 。",
        targetPinyin = "Chuàngyè jì xūyào yǒngqì yě xūyào lǐxìng guīhuà .",
        wordChips = listOf("创业:Chuàngyè", "既:jì", "需要:xūyào", "勇气:yǒngqì", "也:yě", "需要:xūyào", "理性:lǐxìng", "规划:guīhuà", "。:."),
        correctAnswer = "创业,既,需要,勇气,也,需要,理性,规划,。",
        illustrationRes = 0,
        audioToSpeak = "创业既需要勇气也需要理性规划。"
    ),

    Exercise(
        id = "u163_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah kota menyediakan ruang kerja bersama bagi pemuda yang merintis usaha.",
        targetHanzi = "政府 为 青年 创业 团队 提供 办公 空间 。",
        targetPinyin = "Zhèngfǔ wèi qīngnián chuàngyè tuánduì tígōng bàngōng kōngjiān .",
        wordChips = listOf("政府:Zhèngfǔ", "为:wèi", "青年:qīngnián", "创业:chuàngyè", "团队:tuánduì", "提供:tígōng", "办公:bàngōng", "空间:kōngjiān", "。:."),
        correctAnswer = "政府,为,青年,创业,团队,提供,办公,空间,。",
        audioToSpeak = "政府为青年创业团队提供办公空间。"
    ),

    Exercise(
        id = "u163_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam pertandingan maupun bisnis, kita harus tetap menghormati setiap lawan.",
        targetHanzi = "无论 输赢 我们 都 要 尊重 对手 。",
        targetPinyin = "Wúlùn shūyíng wǒmen dōu yào zūnzhòng duìshǒu .",
        wordChips = listOf("无论:Wúlùn", "输赢:shūyíng", "我们:wǒmen", "都:dōu", "要:yào", "尊重:zūnzhòng", "对手:duìshǒu", "。:."),
        correctAnswer = "无论,输赢,我们,都,要,尊重,对手,。",
        audioToSpeak = "无论输赢我们都要尊重对手。"
    )
)
