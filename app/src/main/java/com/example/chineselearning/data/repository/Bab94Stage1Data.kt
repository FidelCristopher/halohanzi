package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage1Part1Exercises = listOf(
    Exercise(
        id = "u94_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吹",
        targetPinyin = "chuī",
        targetTranslation = "bertiup / meniup",
        correctAnswer = "bertiup / meniup",
        audioToSpeak = "吹",
        pictureOptions = listOf(
            PictureOption("u94_s1_p1_opt1_1", "bertiup / meniup", "", R.drawable.art_weather_cold, true),
            PictureOption("u94_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u94_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u94_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u94_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin laut yang sejuk bertiup pelan melintasi pantai saat senja.",
        targetHanzi = "傍晚 凉爽 的 海风 轻轻 吹 过 沙滩 。",
        targetPinyin = "Bàngwǎn liángshuǎng de hǎifēng qīngqīng chuī guò shātān .",
        wordChips = listOf("傍晚:Bàngwǎn", "凉爽:liángshuǎng", "的:de", "海风:hǎifēng", "轻轻:qīngqīng", "吹:chuī", "过:guò", "沙滩:shātān", "。:."),
        correctAnswer = "傍晚,凉爽,的,海风,轻轻,吹,过,沙滩,。",
        audioToSpeak = "傍晚凉爽的海风轻轻吹过沙滩。"
    ),

    Exercise(
        id = "u94_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s1_p1_m3_1", "吹", "chuī", "bertiup / meniup"),
            MatchPairItem("u94_s1_p1_m3_2", "大自然", "dàzìrán", "alam semesta"),
            MatchPairItem("u94_s1_p1_m3_3", "海风", "hǎifēng", "angin laut"),
            MatchPairItem("u94_s1_p1_m3_4", "生态", "shēngtài", "ekosistem")
        )
    ),

    Exercise(
        id = "u94_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertiup / meniup",
        sentenceWithBlank = "吹 (________)",
        targetHanzi = "吹",
        targetPinyin = "chuī",
        correctAnswer = "chui",
        keyboardKeys = listOf("c", "h", "u", "i", "a", "e", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "吹"
    ),

    Exercise(
        id = "u94_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melindungi keseimbangan ekosistem berarti menjaga keindahan alam semesta kita.",
        targetHanzi = "保护 生态 平衡 就是 守护 美丽 的 大自然 。",
        targetPinyin = "Bǎohù shēngtài pínghéng jiùshì shǒuhù měilì de dàzìrán .",
        wordChips = listOf("保护:Bǎohù", "生态:shēngtài", "平衡:pínghéng", "就是:jiùshì", "守护:shǒuhù", "美丽:měilì", "的:de", "大自然:dàzìrán", "。:."),
        correctAnswer = "保护,生态,平衡,就是,守护,美丽,的,大自然,。",
        illustrationRes = 0,
        audioToSpeak = "保护生态平衡就是守护美丽的大自然。"
    ),

    Exercise(
        id = "u94_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋风 吹 落 了 满地 金黄色 的 树叶 。",
        targetPinyin = "Qiūfēng chuī luò le mǎndì jīnhuángsè de shùyè .",
        targetTranslation = "Angin musim gugur meniup gugur dedaunan kuning keemasan di seluruh tanah.",
        correctAnswer = "Qiūfēng chuī luò le mǎndì jīnhuángsè de shùyè .\n秋风 吹 落 了 满地 金黄色 的 树叶 。",
        options = listOf(
            "Qiūfēng chuī luò le mǎndì jīnhuángsè de shùyè .\n秋风 吹 落 了 满地 金黄色 的 树叶 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "秋风吹落了满地金黄色的树叶。"
    ),

    Exercise(
        id = "u94_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大自然",
        targetPinyin = "dàzìrán",
        targetTranslation = "alam semesta",
        correctAnswer = "alam semesta",
        audioToSpeak = "大自然",
        pictureOptions = listOf(
            PictureOption("u94_s1_p1_opt7_1", "alam semesta", "", R.drawable.art_nature_flower, true),
            PictureOption("u94_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u94_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s1_p1_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u94_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alam semesta",
        sentenceWithBlank = "大自然 (________)",
        targetHanzi = "大自然",
        targetPinyin = "dàzìrán",
        correctAnswer = "daziran",
        keyboardKeys = listOf("d", "a", "z", "i", "r", "n", "e", "o", "u", "g", "b", "s"),
        audioToSpeak = "大自然"
    ),

    Exercise(
        id = "u94_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat akhir pekan, anak-anak sangat senang berjalan ke pegunungan mendekati alam.",
        targetHanzi = "周末 孩子们 最 喜欢 走进 山林 亲近 大自然 。",
        targetPinyin = "Zhōumò háizimen zuì xǐhuan zǒujìn shānlín qīnjìn dàzìrán .",
        wordChips = listOf("周末:Zhōumò", "孩子们:háizimen", "最:zuì", "喜欢:xǐhuan", "走进:zǒujìn", "山林:shānlín", "亲近:qīnjìn", "大自然:dàzìrán", "。:."),
        correctAnswer = "周末,孩子们,最,喜欢,走进,山林,亲近,大自然,。",
        audioToSpeak = "周末孩子们最喜欢走进山林亲近大自然。"
    ),

    Exercise(
        id = "u94_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s1_p1_m10_1", "吹", "chuī", "meniup"),
            MatchPairItem("u94_s1_p1_m10_2", "大自然", "dàzìrán", "dunia alam"),
            MatchPairItem("u94_s1_p1_m10_3", "树叶", "shùyè", "dedaunan"),
            MatchPairItem("u94_s1_p1_m10_4", "山林", "shānlín", "hutan pegunungan")
        )
    )
)

val bab94Stage1Part2Exercises = listOf(
    Exercise(
        id = "u94_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒",
        targetPinyin = "dào",
        targetTranslation = "justru / sebaliknya",
        correctAnswer = "justru / sebaliknya",
        audioToSpeak = "倒",
        pictureOptions = listOf(
            PictureOption("u94_s1_p2_opt1_1", "justru / sebaliknya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u94_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u94_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u94_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u94_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun hari ini mendung berawan, udaranya justru sangat sejuk dan nyaman.",
        targetHanzi = "今天 虽然 多云 ， 天气 倒 显得 十分 凉爽 。",
        targetPinyin = "Jīntiān suīrán duōyún , tiānqì dào xiǎnde shífēn liángshuǎng .",
        wordChips = listOf("今天:Jīntiān", "虽然:suīrán", "多云:duōyún", "，:,", "天气:tiānqì", "倒:dào", "显得:xiǎnde", "十分:shífēn", "凉爽:liángshuǎng", "。:."),
        correctAnswer = "今天,虽然,多云,，,天气,倒,显得,十分,凉爽,。",
        audioToSpeak = "今天虽然多云，天气倒显得十分凉爽。"
    ),

    Exercise(
        id = "u94_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s1_p2_m3_1", "倒", "dào", "justru / sebaliknya"),
            MatchPairItem("u94_s1_p2_m3_2", "低温", "dīwēn", "suhu rendah"),
            MatchPairItem("u94_s1_p2_m3_3", "结冰", "jiébīng", "membeku"),
            MatchPairItem("u94_s1_p2_m3_4", "融化", "rónghuà", "mencair")
        )
    ),

    Exercise(
        id = "u94_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "justru / sebaliknya",
        sentenceWithBlank = "倒 (________)",
        targetHanzi = "倒",
        targetPinyin = "dào",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "b", "h", "s", "t"),
        audioToSpeak = "倒"
    ),

    Exercise(
        id = "u94_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu rendah berkepanjangan menyebabkan permukaan danau di utara membeku tebal.",
        targetHanzi = "持续 的 低温 让 北方 湖面 结 了 厚冰 。",
        targetPinyin = "Chíxù de dīwēn ràng běifāng húmiàn jié le hòubīng .",
        wordChips = listOf("持续:Chíxù", "的:de", "低温:dīwēn", "让:ràng", "北方:běifāng", "湖面:húmiàn", "结:jié", "了:le", "厚冰:hòubīng", "。:."),
        correctAnswer = "持续,的,低温,让,北方,湖面,结,了,厚冰,。",
        illustrationRes = 0,
        audioToSpeak = "持续的低温让北方湖面结了厚冰。"
    ),

    Exercise(
        id = "u94_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 山顶 的 风景 倒 比 夏天 更加 壮观 。",
        targetPinyin = "Dōngtiān shāndǐng de fēngjǐng dào bǐ xiàtiān gèngjiā zhuàngguān .",
        targetTranslation = "Pemandangan puncak gunung di musim dingin justru lebih megah dibanding musim panas.",
        correctAnswer = "Dōngtiān shāndǐng de fēngjǐng dào bǐ xiàtiān gèngjiā zhuàngguān .\n冬天 山顶 的 风景 倒 比 夏天 更加 壮观 。",
        options = listOf(
            "Dōngtiān shāndǐng de fēngjǐng dào bǐ xiàtiān gèngjiā zhuàngguān .\n冬天 山顶 的 风景 倒 比 夏天 更加 壮观 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "冬天山顶的风景倒比夏天更加壮观。"
    ),

    Exercise(
        id = "u94_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低温",
        targetPinyin = "dīwēn",
        targetTranslation = "suhu rendah",
        correctAnswer = "suhu rendah",
        audioToSpeak = "低温",
        pictureOptions = listOf(
            PictureOption("u94_s1_p2_opt7_1", "suhu rendah", "", R.drawable.art_weather_snow, true),
            PictureOption("u94_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u94_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u94_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suhu rendah",
        sentenceWithBlank = "低温 (________)",
        targetHanzi = "低温",
        targetPinyin = "dīwēn",
        correctAnswer = "diwen",
        keyboardKeys = listOf("d", "i", "w", "e", "n", "a", "o", "u", "g", "b", "h", "s"),
        audioToSpeak = "低温"
    ),

    Exercise(
        id = "u94_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan suhu rendah agar petani melindungi tanaman.",
        targetHanzi = "气象台 发布 了 低温 预警 ， 提醒 防寒 保暖 。",
        targetPinyin = "Qìxiàngtái fābù le dīwēn yùjǐng , tíxǐng fánghán bǎonuǎn .",
        wordChips = listOf("气象台:Qìxiàngtái", "发布:fābù", "了:le", "低温:dīwēn", "预警:yùjǐng", "，:,", "提醒:tíxǐng", "防寒:fánghán", "保暖:bǎonuǎn", "。:."),
        correctAnswer = "气象台,发布,了,低温,预警,，,提醒,防寒,保暖,。",
        audioToSpeak = "气象台发布了低温预警，提醒防寒保暖。"
    ),

    Exercise(
        id = "u94_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s1_p2_m10_1", "倒", "dào", "sebaliknya"),
            MatchPairItem("u94_s1_p2_m10_2", "低温", "dīwēn", "temperatur rendah"),
            MatchPairItem("u94_s1_p2_m10_3", "预警", "yùjǐng", "peringatan dini"),
            MatchPairItem("u94_s1_p2_m10_4", "多云", "duōyún", "berawan")
        )
    )
)
