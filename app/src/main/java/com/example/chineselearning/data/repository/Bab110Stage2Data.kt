package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 110 (NEW HSK 5) - STAGE 2: Persahabatan, Kekerabatan & Solidaritas
// =========================================================================

val bab110Stage2Part1Exercises = listOf(
    Exercise(
        id = "u110_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好",
        targetPinyin = "hào",
        targetTranslation = "gemar belajar",
        correctAnswer = "gemar belajar",
        audioToSpeak = "好",
        pictureOptions = listOf(
            PictureOption("u110_s2_p1_o1_1", "gemar belajar", "", R.drawable.art_edu_study, true),
            PictureOption("u110_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u110_s2_p1_o1_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u110_s2_p1_o1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u110_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik sangat gemar belajar dan rajin bertanya kepada guru.",
        targetHanzi = "弟弟 从小 非常 好 学 喜欢 问 问题",
        targetPinyin = "Dìdi cóngxiǎo fēicháng hào xué xǐhuan wèn wèntí",
        wordChips = listOf("弟弟:Dìdi", "从小:cóngxiǎo", "非常:fēicháng", "好:hào", "学:xué", "喜欢:xǐhuan", "问:wèn", "问题:wèntí"),
        correctAnswer = "弟弟,从小,非常,好,学,喜欢,问,问题",
        audioToSpeak = "弟弟从小非常好学，喜欢问问题。"
    ),

    Exercise(
        id = "u110_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s2_p1_m1_1", "好", "hào", "gemar / suka"),
            MatchPairItem("u110_s2_p1_m1_2", "尽快", "jǐnkuài", "secepat mungkin"),
            MatchPairItem("u110_s2_p1_m1_3", "好客", "hàokè", "ramah menjamu tamu"),
            MatchPairItem("u110_s2_p1_m1_4", "回复", "huífù", "membalas pesan")
        )
    ),

    Exercise(
        id = "u110_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gemar / suka",
        sentenceWithBlank = "好 (________)",
        targetHanzi = "好",
        targetPinyin = "hào",
        correctAnswer = "hao",
        keyboardKeys = listOf("h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "好"
    ),

    Exercise(
        id = "u110_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah menerima pesan ini, tolong balas secepat mungkin.",
        targetHanzi = "收到 这 条 消息 后 请 尽快 回复 我",
        targetPinyin = "Shōudào zhè tiáo xiāoxi hòu qǐng jǐnkuài huífù wǒ",
        wordChips = listOf("收到:Shōudào", "这:zhè", "条:tiáo", "消息:xiāoxi", "后:hòu", "请:qǐng", "尽快:jǐnkuài", "回复:huífù", "我:wǒ"),
        correctAnswer = "收到,这,条,消息,后,请,尽快,回复,我",
        illustrationRes = 0,
        audioToSpeak = "收到这条消息后，请尽快回复我。"
    ),

    Exercise(
        id = "u110_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "叔叔 一家 非常 热情 好 客",
        targetPinyin = "Shūshu yìjiā fēicháng rèqíng hào kè",
        targetTranslation = "Keluarga paman sangat ramah dan senang menjamu tamu.",
        correctAnswer = "Shūshu yìjiā fēicháng rèqíng hào kè\n叔叔 一家 非常 热情 好 客",
        options = listOf(
            "Shūshu yìjiā fēicháng rèqíng hào kè\n叔叔 一家 非常 热情 好 客",
            "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng\n每 到 周末 她 都 去 游泳馆 练习 游泳",
            "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù\n今天 早上 天气 凉爽 适合 户外 跑步"
        ),
        audioToSpeak = "叔叔一家非常热情好客。"
    ),

    Exercise(
        id = "u110_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽快",
        targetPinyin = "jǐnkuài",
        targetTranslation = "secepat mungkin",
        correctAnswer = "secepat mungkin",
        audioToSpeak = "尽快",
        pictureOptions = listOf(
            PictureOption("u110_s2_p1_o7_1", "secepat mungkin", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u110_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u110_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u110_s2_p1_o7_4", "meja makan", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u110_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secepat mungkin",
        sentenceWithBlank = "尽快 (________)",
        targetHanzi = "尽快",
        targetPinyin = "jǐnkuài",
        correctAnswer = "jinkuai",
        keyboardKeys = listOf("j", "i", "n", "k", "u", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "尽快"
    ),

    Exercise(
        id = "u110_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami akan secepat mungkin menyelesaikan perbaikan jalan ini.",
        targetHanzi = "我们 会 尽快 完成 这 条 道路 的 维修",
        targetPinyin = "Wǒmen huì jǐnkuài wánchéng zhè tiáo dàolù de wéixiū",
        wordChips = listOf("我们:Wǒmen", "会:huì", "尽快:jǐnkuài", "完成:wánchéng", "这:zhè", "条:tiáo", "道路:dàolù", "的:de", "维修:wéixiū"),
        correctAnswer = "我们,会,尽快,完成,这,条,道路,的,维修",
        audioToSpeak = "我们会尽快完成这条道路的维修。"
    ),

    Exercise(
        id = "u110_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s2_p1_m2_1", "好学", "hàoxué", "gemar belajar"),
            MatchPairItem("u110_s2_p1_m2_2", "尽快", "jǐnkuài", "sesegera mungkin"),
            MatchPairItem("u110_s2_p1_m2_3", "热情", "rèqíng", "hangat ramah"),
            MatchPairItem("u110_s2_p1_m2_4", "维修", "wéixiū", "perbaikan")
        )
    )
)

val bab110Stage2Part2Exercises = listOf(
    Exercise(
        id = "u110_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "靠",
        targetPinyin = "kào",
        targetTranslation = "bersandar / mengandalkan",
        correctAnswer = "bersandar / mengandalkan",
        audioToSpeak = "靠",
        pictureOptions = listOf(
            PictureOption("u110_s2_p2_o1_1", "bersandar / mengandalkan", "", R.drawable.art_two_friends, true),
            PictureOption("u110_s2_p2_o1_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u110_s2_p2_o1_3", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u110_s2_p2_o1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u110_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keberhasilan tim ini mengandalkan kerja sama semua anggota.",
        targetHanzi = "团队 的 成功 靠 的 是 大家 的 合作",
        targetPinyin = "Tuánduì de chénggōng kào de shì dàjiā de hézuò",
        wordChips = listOf("团队:Tuánduì", "的:de", "成功:chénggōng", "靠:kào", "的:de", "是:shì", "大家:dàjiā", "的:de", "合作:hézuò"),
        correctAnswer = "团队,的,成功,靠,的,是,大家,的,合作",
        audioToSpeak = "团队的成功靠的是大家的合作。"
    ),

    Exercise(
        id = "u110_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s2_p2_m1_1", "靠", "kào", "mengandalkan / sandar"),
            MatchPairItem("u110_s2_p2_m1_2", "靠近", "kàojìn", "mendekati / dekat"),
            MatchPairItem("u110_s2_p2_m1_3", "窗户", "chuānghu", "jendela"),
            MatchPairItem("u110_s2_p2_m1_4", "海边", "hǎibiān", "tepi pantai")
        )
    ),

    Exercise(
        id = "u110_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengandalkan / sandar",
        sentenceWithBlank = "靠 (________)",
        targetHanzi = "靠",
        targetPinyin = "kào",
        correctAnswer = "kao",
        keyboardKeys = listOf("k", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "靠"
    ),

    Exercise(
        id = "u110_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah baru kami terletak sangat dekat dengan taman kota.",
        targetHanzi = "我们 的 新家 非常 靠近 城市 公园",
        targetPinyin = "Wǒmen de xīnjiā fēicháng kàojìn chéngshì gōngyuán",
        wordChips = listOf("我们:Wǒmen", "的:de", "新家:xīnjiā", "非常:fēicháng", "靠近:kàojìn", "城市:chéngshì", "公园:gōngyuán"),
        correctAnswer = "我们,的,新家,非常,靠近,城市,公园",
        illustrationRes = 0,
        audioToSpeak = "我们的新家非常靠近城市公园。"
    ),

    Exercise(
        id = "u110_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 飞机 时 我 最 喜欢 靠 窗 的 座位",
        targetPinyin = "Zuò fēijī shí wǒ zuì xǐhuan kào chuāng de zuòwèi",
        targetTranslation = "Saat naik pesawat saya paling suka duduk dekat jendela.",
        correctAnswer = "Zuò fēijī shí wǒ zuì xǐhuan kào chuāng de zuòwèi\n坐 飞机 时 我 最 喜欢 靠 窗 的 座位",
        options = listOf(
            "Zuò fēijī shí wǒ zuì xǐhuan kào chuāng de zuòwèi\n坐 飞机 时 我 最 喜欢 靠 窗 的 座位",
            "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui\n春天 的 花园 里 开 满 了 红色 玫瑰",
            "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi\n明天 下午 我们 打算 去 超市 买 牛奶"
        ),
        audioToSpeak = "坐飞机时我最喜欢靠窗的座位。"
    ),

    Exercise(
        id = "u110_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "靠近",
        targetPinyin = "kàojìn",
        targetTranslation = "mendekati / di dekat",
        correctAnswer = "mendekati / di dekat",
        audioToSpeak = "靠近",
        pictureOptions = listOf(
            PictureOption("u110_s2_p2_o7_1", "mendekati / di dekat", "", R.drawable.art_pos_front, true),
            PictureOption("u110_s2_p2_o7_2", "burung berkicau", "", R.drawable.art_nature_bird, false),
            PictureOption("u110_s2_p2_o7_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u110_s2_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u110_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendekati",
        sentenceWithBlank = "靠近 (________)",
        targetHanzi = "靠近",
        targetPinyin = "kàojìn",
        correctAnswer = "kaojin",
        keyboardKeys = listOf("k", "a", "o", "j", "i", "n", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "靠近"
    ),

    Exercise(
        id = "u110_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kapal layar perlahan mendekati dermaga pelabuhan.",
        targetHanzi = "帆船 正在 慢慢 靠近 港口 码头",
        targetPinyin = "Fānchuán zhèngzài mànmàn kàojìn gǎngkǒu mǎtóu",
        wordChips = listOf("帆船:Fānchuán", "正在:zhèngzài", "慢慢:mànmàn", "靠近:kàojìn", "港口:gǎngkǒu", "码头:mǎtóu"),
        correctAnswer = "帆船,正在,慢慢,靠近,港口,码头",
        audioToSpeak = "帆船正在慢慢靠近港口码头。"
    ),

    Exercise(
        id = "u110_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s2_p2_m2_1", "好", "hào", "gemar / suka"),
            MatchPairItem("u110_s2_p2_m2_2", "尽快", "jǐnkuài", "secepat mungkin"),
            MatchPairItem("u110_s2_p2_m2_3", "靠", "kào", "mengandalkan"),
            MatchPairItem("u110_s2_p2_m2_4", "靠近", "kàojìn", "mendekati")
        )
    )
)
