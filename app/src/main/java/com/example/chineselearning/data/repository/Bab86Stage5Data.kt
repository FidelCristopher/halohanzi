package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage5Part1Exercises = listOf(
    Exercise(
        id = "u86_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痛",
        targetPinyin = "tòng",
        targetTranslation = "sakit / perih",
        correctAnswer = "sakit / perih",
        audioToSpeak = "痛",
        pictureOptions = listOf(
            PictureOption("u86_s5_p1_opt1_1", "sakit / perih", "", R.drawable.art_person_dokter, true),
            PictureOption("u86_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u86_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u86_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u86_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika gigi terasa sakit parah, segera periksakan ke dokter gigi.",
        targetHanzi = "如果 牙齿 痛 得 厉害 ， 请 赶紧 去 看 牙医 。",
        targetPinyin = "Rúguǒ yáchǐ tòng de lìhai , qǐng gǎnjǐn qù kàn yáyī .",
        wordChips = listOf("如果:Rúguǒ", "牙齿:yáchǐ", "痛:tòng", "得:de", "厉害:lìhai", "，:,", "请:qǐng", "赶紧:gǎnjǐn", "去:qù", "看:kàn", "牙医:yáyī", "。:."),
        correctAnswer = "如果,牙齿,痛,得,厉害,，,请,赶紧,去,看,牙医,。",
        audioToSpeak = "如果牙齿痛得厉害，请赶紧去看牙医。"
    ),

    Exercise(
        id = "u86_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s5_p1_m3_1", "痛", "tòng", "sakit / nyeri"),
            MatchPairItem("u86_s5_p1_m3_2", "吸", "xī", "menghirup / menyerap"),
            MatchPairItem("u86_s5_p1_m3_3", "深呼吸", "shēnhūxī", "tarik napas dalam"),
            MatchPairItem("u86_s5_p1_m3_4", "牙医", "yáyī", "dokter gigi")
        )
    ),

    Exercise(
        id = "u86_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sakit / nyeri",
        sentenceWithBlank = "痛 (________)",
        targetHanzi = "痛",
        targetPinyin = "tòng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "b", "c", "d", "h"),
        audioToSpeak = "痛"
    ),

    Exercise(
        id = "u86_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari berjalan di taman sambil menghirup udara segar terasa sangat nyaman.",
        targetHanzi = "早晨 在 公园 吸 一 口 新鲜 空气 真 舒服 。",
        targetPinyin = "Zǎochén zài gōngyuán xī yì kǒu xīnxiān kōngqì zhēn shūfu .",
        wordChips = listOf("早晨:Zǎochén", "在:zài", "公园:gōngyuán", "吸:xī", "一:yì", "口:kǒu", "新鲜:xīnxiān", "空气:kōngqì", "真:zhēn", "舒服:shūfu", "。:."),
        correctAnswer = "早晨,在,公园,吸,一,口,新鲜,空气,真,舒服,。",
        illustrationRes = 0,
        audioToSpeak = "早晨在公园吸一口新鲜空气真舒服。"
    ),

    Exercise(
        id = "u86_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感到 紧张 时 ， 深深 吸 一 口 气 能 放松 下来 。",
        targetPinyin = "Gǎndào jǐnzhāng shí , shēnshēn xī yì kǒu qì néng fàngsōng xiàlái .",
        targetTranslation = "Saat merasa gugup, menarik napas dalam-dalam dapat membuat tubuh rileks.",
        correctAnswer = "Gǎndào jǐnzhāng shí , shēnshēn xī yì kǒu qì néng fàngsōng xiàlái .\n感到 紧张 时 ， 深深 吸 一 口 气 能 放松 下来 。",
        options = listOf(
            "Gǎndào jǐnzhāng shí , shēnshēn xī yì kǒu qì néng fàngsōng xiàlái .\n感到 紧张 时 ， 深深 吸 一 口 气 能 放松 下来 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 餐厅 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "感到紧张时，深深吸一口气能放松下来。"
    ),

    Exercise(
        id = "u86_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸",
        targetPinyin = "xī",
        targetTranslation = "menghirup",
        correctAnswer = "menghirup",
        audioToSpeak = "吸",
        pictureOptions = listOf(
            PictureOption("u86_s5_p1_opt7_1", "menghirup", "", R.drawable.art_body_nose, true),
            PictureOption("u86_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u86_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u86_s5_p1_opt7_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u86_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghirup",
        sentenceWithBlank = "吸 (________)",
        targetHanzi = "吸",
        targetPinyin = "xī",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "吸"
    ),

    Exercise(
        id = "u86_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Duduk terlalu lama di depan komputer membuat pinggang dan punggung terasa nyeri.",
        targetHanzi = "久坐 电脑 前 容易 导致 腰背 酸 痛 。",
        targetPinyin = "Jiǔzuò diànnǎo qián róngyì dǎozhì yāobèi suān tòng .",
        wordChips = listOf("久坐:Jiǔzuò", "电脑:diànnǎo", "前:qián", "容易:róngyì", "导致:dǎozhì", "腰背:yāobèi", "酸:suān", "痛:tòng", "。:."),
        correctAnswer = "久坐,电脑,前,容易,导致,腰背,酸,痛,。",
        audioToSpeak = "久坐电脑前容易导致腰背酸痛。"
    ),

    Exercise(
        id = "u86_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s5_p1_m10_1", "痛", "tòng", "nyeri / perih"),
            MatchPairItem("u86_s5_p1_m10_2", "吸", "xī", "menghirup udara"),
            MatchPairItem("u86_s5_p1_m10_3", "牙齿", "yáchǐ", "gigi"),
            MatchPairItem("u86_s5_p1_m10_4", "放松", "fàngsōng", "rileks")
        )
    )
)

val bab86Stage5Part2Exercises = listOf(
    Exercise(
        id = "u86_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血",
        targetPinyin = "xiě",
        targetTranslation = "darah",
        correctAnswer = "darah",
        audioToSpeak = "血",
        pictureOptions = listOf(
            PictureOption("u86_s5_p2_opt1_1", "darah", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u86_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u86_s5_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u86_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jarinya tidak sengaja tergores dan mengeluarkan sedikit darah.",
        targetHanzi = "他 的 手指 不小心 划破 ， 流 了 一点 血 。",
        targetPinyin = "Tā de shǒuzhǐ bùxiǎoxīn huápò , liú le yìdiǎn xiě .",
        wordChips = listOf("他:Tā", "的:de", "手指:shǒuzhǐ", "不小心:bùxiǎoxīn", "划破:huápò", "，:,", "流:liú", "了:le", "一点:yìdiǎn", "血:xiě", "。:."),
        correctAnswer = "他,的,手指,不小心,划破,，,流,了,一点,血,。",
        audioToSpeak = "他的手指不小心划破，流了一点血。"
    ),

    Exercise(
        id = "u86_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s5_p2_m3_1", "血", "xiě", "darah"),
            MatchPairItem("u86_s5_p2_m3_2", "心", "xīn", "jantung / hati"),
            MatchPairItem("u86_s5_p2_m3_3", "血压", "xuèyā", "tekanan darah"),
            MatchPairItem("u86_s5_p2_m3_4", "心脏", "xīnzàng", "organ jantung")
        )
    ),

    Exercise(
        id = "u86_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "darah",
        sentenceWithBlank = "血 (________)",
        targetHanzi = "血",
        targetPinyin = "xiě",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "血"
    ),

    Exercise(
        id = "u86_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berolahraga secara teratur sangat bermanfaat bagi kesehatan jantung.",
        targetHanzi = "规律 运动 对 保护 心 和 血管 很 有 益处 。",
        targetPinyin = "Guīlǜ yùndòng duì bǎohù xīn hé xuèguǎn hěn yǒu yìchù .",
        wordChips = listOf("规律:Guīlǜ", "运动:yùndòng", "对:duì", "保护:bǎohù", "心:xīn", "和:hé", "血管:xuèguǎn", "很:hěn", "有:yǒu", "益处:yìchù", "。:."),
        correctAnswer = "规律,运动,对,保护,心,和,血管,很,有,益处,。",
        illustrationRes = 0,
        audioToSpeak = "规律运动对保护心和血管很有益处。"
    ),

    Exercise(
        id = "u86_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "体检 时 医生 帮 我 检查 了 血 常规 和 血压 。",
        targetPinyin = "Tǐjiǎn shí yīshēng bāng wǒ jiǎnchá le xiě chángguī hé xuèyā .",
        targetTranslation = "Saat pemeriksaan medis dokter membantu memeriksa tes darah rutin dan tekanan darah saya.",
        correctAnswer = "Tǐjiǎn shí yīshēng bāng wǒ jiǎnchá le xiě chángguī hé xuèyā .\n体检 时 医生 帮 我 检查 了 血 常规 和 血压 。",
        options = listOf(
            "Tǐjiǎn shí yīshēng bāng wǒ jiǎnchá le xiě chángguī hé xuèyā .\n体检 时 医生 帮 我 检查 了 血 常规 和 血压 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "体检时医生帮我检查了血常规和血压。"
    ),

    Exercise(
        id = "u86_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心",
        targetPinyin = "xīn",
        targetTranslation = "jantung / hati",
        correctAnswer = "jantung / hati",
        audioToSpeak = "心",
        pictureOptions = listOf(
            PictureOption("u86_s5_p2_opt7_1", "jantung / hati", "", R.drawable.art_rel_care, true),
            PictureOption("u86_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u86_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u86_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u86_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jantung / hati",
        sentenceWithBlank = "心 (________)",
        targetHanzi = "心",
        targetPinyin = "xīn",
        correctAnswer = "xin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "b", "c", "d", "h"),
        audioToSpeak = "心"
    ),

    Exercise(
        id = "u86_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berlari cepat membuat detak jantung berdebar semakin kencang.",
        targetHanzi = "剧烈 跑步 后 ， 我 的 心 跳 得 非常 快 。",
        targetPinyin = "Jùliè pǎobù hòu , wǒ de xīn tiào de fēicháng kuài .",
        wordChips = listOf("剧烈:Jùliè", "跑步:pǎobù", "后:hòu", "，:,", "我:wǒ", "的:de", "心:xīn", "跳:tiào", "得:de", "非常:fēicháng", "快:kuài", "。:."),
        correctAnswer = "剧烈,跑步,后,，,我,的,心,跳,得,非常,快,。",
        audioToSpeak = "剧烈跑步后，我的心跳得非常快。"
    ),

    Exercise(
        id = "u86_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s5_p2_m10_1", "血", "xiě", "darah"),
            MatchPairItem("u86_s5_p2_m10_2", "心", "xīn", "jantung"),
            MatchPairItem("u86_s5_p2_m10_3", "手指", "shǒuzhǐ", "jari tangan"),
            MatchPairItem("u86_s5_p2_m10_4", "益处", "yìchù", "manfaat")
        )
    )
)
