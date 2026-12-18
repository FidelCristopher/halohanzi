package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage5Part1Exercises = listOf(
    Exercise(
        id = "u60_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相反",
        targetPinyin = "xiāngfǎn",
        targetTranslation = "sebaliknya",
        correctAnswer = "sebaliknya",
        audioToSpeak = "相反",
        pictureOptions = listOf(
            PictureOption("u60_s5_p1_opt1_1", "sebaliknya", "", R.drawable.art_pos_up, true),
            PictureOption("u60_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u60_s5_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u60_s5_p1_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u60_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pandangan kedua orang itu terhadap masalah ini sepenuhnya berlawanan.",
        targetHanzi = "他们 俩 对 这件事 的 看法 完全 相反",
        targetPinyin = "Tāmen liǎ duì zhèjiànshì de kànfǎ wánquán xiāngfǎn",
        wordChips = listOf("他们:Tāmen", "俩:liǎ", "对:duì", "这件事:zhèjiànshì", "的:de", "看法:kànfǎ", "完全:wánquán", "相反:xiāngfǎn"),
        correctAnswer = "他们,俩,对,这件事,的,看法,完全,相反",
        audioToSpeak = "他们俩对这件事的看法完全相反。"
    ),

    Exercise(
        id = "u60_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s5_p1_m3_1", "相反", "xiāngfǎn", "berlawanan / sebaliknya"),
            MatchPairItem("u60_s5_p1_m3_2", "笑话", "xiàohua", "lelucon / candaan"),
            MatchPairItem("u60_s5_p1_m3_3", "幽默", "yōumò", "humoris"),
            MatchPairItem("u60_s5_p1_m3_4", "看法", "kànfǎ", "pandangan")
        )
    ),

    Exercise(
        id = "u60_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlawanan / sebaliknya",
        sentenceWithBlank = "相反 (________)",
        targetHanzi = "相反",
        targetPinyin = "xiāngfǎn",
        correctAnswer = "xiangfan",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "f", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "相反"
    ),

    Exercise(
        id = "u60_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat humoris dan sering menceritakan lelucon yang membuat semua tertawa.",
        targetHanzi = "他 很 幽默 常 讲 笑话 逗 大家 开心",
        targetPinyin = "Tā hěn yōumò cháng jiǎng xiàohua dòu dàjiā kāixīn",
        wordChips = listOf("他:Tā", "很:hěn", "幽默:yōumò", "常:cháng", "讲:jiǎng", "笑话:xiàohua", "逗:dòu", "大家:dàjiā", "开心:kāixīn"),
        correctAnswer = "他,很,幽默,常,讲,笑话,逗,大家,开心",
        illustrationRes = 0,
        audioToSpeak = "他很幽默，常讲笑话逗大家开心。"
    ),

    Exercise(
        id = "u60_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "失败 没 让 他 放弃 相反 更 努力 了",
        targetPinyin = "Shībài méi ràng tā fàngqì xiāngfǎn gèng nǔlì le",
        targetTranslation = "Kegagalan tidak membuatnya menyerah, sebaliknya membuatnya makin giat.",
        correctAnswer = "Shībài méi ràng tā fàngqì xiāngfǎn gèng nǔlì le\n失败 没 让 他 放弃 相反 更 努力 了",
        options = listOf(
            "Shībài méi ràng tā fàngqì xiāngfǎn gèng nǔlì le\n失败 没 让 他 放弃 相反 更 努力 了",
            "Xiàyǔ méi ràng dàjiā huíjiā dàjiā duǒjìn wū lǐ\n下雨 没 让 大家 回家 大家 躲进 屋 里",
            "Bǐsài gāng jiéshù guānzhòng men rèliè gǔzhǎng huānhū\n比赛 刚 结束 观众 们 热烈 鼓掌 欢呼"
        ),
        audioToSpeak = "失败没让他放弃，相反更努力了。"
    ),

    Exercise(
        id = "u60_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笑话",
        targetPinyin = "xiàohua",
        targetTranslation = "lelucon",
        correctAnswer = "lelucon",
        audioToSpeak = "笑话",
        pictureOptions = listOf(
            PictureOption("u60_s5_p1_opt7_1", "lelucon", "", R.drawable.art_two_friends, true),
            PictureOption("u60_s5_p1_opt7_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u60_s5_p1_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u60_s5_p1_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u60_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lelucon / candaan",
        sentenceWithBlank = "笑话 (________)",
        targetHanzi = "笑话",
        targetPinyin = "xiàohua",
        correctAnswer = "xiaohua",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "u", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "笑话"
    ),

    Exercise(
        id = "u60_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berbicara bahasa asing jangan takut ditertawakan orang lain.",
        targetHanzi = "说 外语 时 不要 怕 别人 笑话",
        targetPinyin = "Shuō wàiyǔ shí búyào pà biérén xiàohua",
        wordChips = listOf("说:Shuō", "外语:wàiyǔ", "时:shí", "不要:búyào", "怕:pà", "别人:biérén", "笑话:xiàohua"),
        correctAnswer = "说,外语,时,不要,怕,别人,笑话",
        audioToSpeak = "说外语时不要怕别人笑话。"
    ),

    Exercise(
        id = "u60_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s5_p1_m10_1", "相反", "xiāngfǎn", "sebaliknya"),
            MatchPairItem("u60_s5_p1_m10_2", "笑话", "xiàohua", "lelucon"),
            MatchPairItem("u60_s5_p1_m10_3", "放弃", "fàngqì", "menyerah"),
            MatchPairItem("u60_s5_p1_m10_4", "开心", "kāixīn", "gembira")
        )
    )
)

val bab60Stage5Part2Exercises = listOf(
    Exercise(
        id = "u60_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意见",
        targetPinyin = "yìjiàn",
        targetTranslation = "pendapat",
        correctAnswer = "pendapat",
        audioToSpeak = "意见",
        pictureOptions = listOf(
            PictureOption("u60_s5_p2_opt1_1", "pendapat", "", R.drawable.art_work_gentleman, true),
            PictureOption("u60_s5_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u60_s5_p2_opt1_3", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u60_s5_p2_opt1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u60_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sangat terbuka menerima berbagai pendapat dan masukan Anda.",
        targetHanzi = "我们 欢迎 大家 提出 宝贵 意见",
        targetPinyin = "Wǒmen huānyíng dàjiā tíchū bǎoguì yìjiàn",
        wordChips = listOf("我们:Wǒmen", "欢迎:huānyíng", "大家:dàjiā", "提出:tíchū", "宝贵:bǎoguì", "意见:yìjiàn"),
        correctAnswer = "我们,欢迎,大家,提出,宝贵,意见",
        audioToSpeak = "我们欢迎大家提出宝贵意见。"
    ),

    Exercise(
        id = "u60_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s5_p2_m3_1", "意见", "yìjiàn", "pendapat / masukan"),
            MatchPairItem("u60_s5_p2_m3_2", "重点", "zhòngdiǎn", "poin kunci / fokus"),
            MatchPairItem("u60_s5_p2_m3_3", "复习", "fùxí", "mengulas kembali"),
            MatchPairItem("u60_s5_p2_m3_4", "掌握", "zhǎngwò", "menguasai")
        )
    ),

    Exercise(
        id = "u60_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendapat / masukan",
        sentenceWithBlank = "意见 (________)",
        targetHanzi = "意见",
        targetPinyin = "yìjiàn",
        correctAnswer = "yijian",
        keyboardKeys = listOf("y", "i", "j", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "意见"
    ),

    Exercise(
        id = "u60_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mengulas pelajaran menjelang ujian, kuasai dulu poin-poin kuncinya.",
        targetHanzi = "考前 复习 要 先 掌握 重点 内容",
        targetPinyin = "Kǎoqián fùxí yào xiān zhǎngwò zhòngdiǎn nèiróng",
        wordChips = listOf("考前:Kǎoqián", "复习:fùxí", "要:yào", "先:xiān", "掌握:zhǎngwò", "重点:zhòngdiǎn", "内容:nèiróng"),
        correctAnswer = "考前,复习,要,先,掌握,重点,内容",
        illustrationRes = 0,
        audioToSpeak = "考前复习要先掌握重点内容。"
    ),

    Exercise(
        id = "u60_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 会议 重点 讨论 提高 服务 质量",
        targetPinyin = "Jīntiān huìyì zhòngdiǎn tǎolùn tígāo fúwù zhìliàng",
        targetTranslation = "Rapat hari ini berfokus membahas poin kunci peningkatan mutu layanan.",
        correctAnswer = "Jīntiān huìyì zhòngdiǎn tǎolùn tígāo fúwù zhìliàng\n今天 会议 重点 讨论 提高 服务 质量",
        options = listOf(
            "Jīntiān huìyì zhòngdiǎn tǎolùn tígāo fúwù zhìliàng\n今天 会议 重点 讨论 提高 服务 质量",
            "Míngtiān huódòng jìhuà zǔzhī cānguān kējì zhǎnguǎn\n明天 活动 计划 组织 参观 科技 展馆",
            "Zuótiān xiàwǔ dàjiā yìqǐ qīnglǐ shèqū huāyuán\n昨天 下午 大家 一起 清理 社区 花园"
        ),
        audioToSpeak = "今天会议重点讨论提高服务质量。"
    ),

    Exercise(
        id = "u60_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重点",
        targetPinyin = "zhòngdiǎn",
        targetTranslation = "poin kunci",
        correctAnswer = "poin kunci",
        audioToSpeak = "重点",
        pictureOptions = listOf(
            PictureOption("u60_s5_p2_opt7_1", "poin kunci", "", R.drawable.art_edu_study, true),
            PictureOption("u60_s5_p2_opt7_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u60_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u60_s5_p2_opt7_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u60_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "poin kunci / penekanan",
        sentenceWithBlank = "重点 (________)",
        targetHanzi = "重点",
        targetPinyin = "zhòngdiǎn",
        correctAnswer = "zhongdian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "i", "a", "e", "u", "b", "j"),
        audioToSpeak = "重点"
    ),

    Exercise(
        id = "u60_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam hal ini pendapat saya dan pendapatmu sepenuhnya sejalan.",
        targetHanzi = "关于 这件事 我 和 你的 意见 一致",
        targetPinyin = "Guānyú zhèjiànshì wǒ hé nǐde yìjiàn yízhì",
        wordChips = listOf("关于:Guānyú", "这件事:zhèjiànshì", "我:wǒ", "和:hé", "你的:nǐde", "意见:yìjiàn", "一致:yízhì"),
        correctAnswer = "关于,这件事,我,和,你的,意见,一致",
        audioToSpeak = "关于这件事，我和你的意见一致。"
    ),

    Exercise(
        id = "u60_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s5_p2_m10_1", "建议", "jiànyì", "menyarankan"),
            MatchPairItem("u60_s5_p2_m10_2", "讨论", "tǎolùn", "berdiskusi"),
            MatchPairItem("u60_s5_p2_m10_3", "意见", "yìjiàn", "pendapat"),
            MatchPairItem("u60_s5_p2_m10_4", "重点", "zhòngdiǎn", "poin kunci")
        )
    )
)
