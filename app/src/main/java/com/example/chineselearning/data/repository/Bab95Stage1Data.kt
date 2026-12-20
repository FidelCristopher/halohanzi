package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage1Part1Exercises = listOf(
    Exercise(
        id = "u95_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保护",
        targetPinyin = "bǎohù",
        targetTranslation = "melindungi",
        correctAnswer = "melindungi",
        audioToSpeak = "保护",
        pictureOptions = listOf(
            PictureOption("u95_s1_p1_opt1_1", "melindungi", "", R.drawable.art_rel_care, true),
            PictureOption("u95_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u95_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u95_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u95_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi lingkungan dan mengurangi polusi adalah tanggung jawab setiap warga.",
        targetHanzi = "保护 环境 和 减少 污染 ， 人人 有责 。",
        targetPinyin = "Bǎohù huánjìng hé jiǎnshǎo wūrǎn , rénrén yǒuzé .",
        wordChips = listOf("保护:Bǎohù", "环境:huánjìng", "和:hé", "减少:jiǎnshǎo", "污染:wūrǎn", "，:,", "人人:rénrén", "有责:yǒuzé", "。:."),
        correctAnswer = "保护,环境,和,减少,污染,，,人人,有责,。",
        audioToSpeak = "保护环境和减少污染，人人有责。"
    ),

    Exercise(
        id = "u95_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s1_p1_m3_1", "保护", "bǎohù", "melindungi"),
            MatchPairItem("u95_s1_p1_m3_2", "茶叶", "cháyè", "daun teh"),
            MatchPairItem("u95_s1_p1_m3_3", "污染", "wūrǎn", "polusi / pencemaran"),
            MatchPairItem("u95_s1_p1_m3_4", "资源", "zīyuán", "sumber daya")
        )
    ),

    Exercise(
        id = "u95_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melindungi",
        sentenceWithBlank = "保护 (________)",
        targetHanzi = "保护",
        targetPinyin = "bǎohù",
        correctAnswer = "baohu",
        keyboardKeys = listOf("b", "a", "o", "h", "u", "e", "i", "n", "g", "d", "s", "t"),
        audioToSpeak = "保护"
    ),

    Exercise(
        id = "u95_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daun teh organik yang tumbuh di pegunungan bebas polusi ini beraroma sangat segar.",
        targetHanzi = "高山 生态 茶园 产 的 有机 茶叶 清香 扑鼻 。",
        targetPinyin = "Gāoshān shēngtài cháyuán chǎn de yǒujī cháyè qīngxiāng pūbí .",
        wordChips = listOf("高山:Gāoshān", "生态:shēngtài", "茶园:cháyuán", "产:chǎn", "的:de", "有机:yǒujī", "茶叶:cháyè", "清香:qīngxiāng", "扑鼻:pūbí", "。:."),
        correctAnswer = "高山,生态,茶园,产,的,有机,茶叶,清香,扑鼻,。",
        illustrationRes = 0,
        audioToSpeak = "高山生态茶园产的有机茶叶清香扑鼻。"
    ),

    Exercise(
        id = "u95_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 必须 采取 措施 保护 濒危 野生 动物 。",
        targetPinyin = "Wǒmen bìxū cǎiqǔ cuòshī bǎohù bīnwēi yěshēng dòngwù .",
        targetTranslation = "Kita harus mengambil langkah nyata untuk melindungi satwa liar yang terancam punah.",
        correctAnswer = "Wǒmen bìxū cǎiqǔ cuòshī bǎohù bīnwēi yěshēng dòngwù .\n我们 必须 采取 措施 保护 濒危 野生 动物 。",
        options = listOf(
            "Wǒmen bìxū cǎiqǔ cuòshī bǎohù bīnwēi yěshēng dòngwù .\n我们 必须 采取 措施 保护 濒危 野生 动物 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "我们必须采取措施保护濒危野生动物。"
    ),

    Exercise(
        id = "u95_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "茶叶",
        targetPinyin = "cháyè",
        targetTranslation = "daun teh",
        correctAnswer = "daun teh",
        audioToSpeak = "茶叶",
        pictureOptions = listOf(
            PictureOption("u95_s1_p1_opt7_1", "daun teh", "", R.drawable.art_food_tea, true),
            PictureOption("u95_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u95_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u95_s1_p1_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u95_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daun teh",
        sentenceWithBlank = "茶叶 (________)",
        targetHanzi = "茶叶",
        targetPinyin = "cháyè",
        correctAnswer = "chaye",
        keyboardKeys = listOf("c", "h", "a", "y", "e", "i", "o", "u", "n", "g", "b", "d"),
        audioToSpeak = "茶叶"
    ),

    Exercise(
        id = "u95_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para petani teh memetik daun teh muda di lereng bukit hijau setiap musim semi.",
        targetHanzi = "每年 春天 茶农 都 在 山坡 上 采摘 嫩 茶叶 。",
        targetPinyin = "Měinián chūntiān chánóng dōu zài shānpō shàng cǎizhāi nèn cháyè .",
        wordChips = listOf("每年:Měinián", "春天:chūntiān", "茶农:chánóng", "都:dōu", "在:zài", "山坡:shānpō", "上:shàng", "采摘:cǎizhāi", "嫩:nèn", "茶叶:cháyè", "。:."),
        correctAnswer = "每年,春天,茶农,都,在,山坡,上,采摘,嫩,茶叶,。",
        audioToSpeak = "每年春天茶农都在山坡上采摘嫩茶叶。"
    ),

    Exercise(
        id = "u95_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s1_p1_m10_1", "保护", "bǎohù", "menjaga / konservasi"),
            MatchPairItem("u95_s1_p1_m10_2", "茶叶", "cháyè", "pucuk daun teh"),
            MatchPairItem("u95_s1_p1_m10_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u95_s1_p1_m10_4", "措施", "cuòshī", "langkah / tindakan")
        )
    )
)

val bab95Stage1Part2Exercises = listOf(
    Exercise(
        id = "u95_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大约",
        targetPinyin = "dàyuē",
        targetTranslation = "kira-kira / sekitar",
        correctAnswer = "kira-kira / sekitar",
        audioToSpeak = "大约",
        pictureOptions = listOf(
            PictureOption("u95_s1_p2_opt1_1", "kira-kira / sekitar", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u95_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u95_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u95_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u95_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cagar alam ini dihuni oleh sekitar dua ratus ekor burung langka.",
        targetHanzi = "这 片 自然 保护区 大约 栖息 着 两百 只 珍稀 鸟类 。",
        targetPinyin = "Zhè piàn zìrán bǎohùqū dàyuē qīxī zhe liǎngbǎi zhī zhēnxī niǎolèi .",
        wordChips = listOf("这:Zhè", "片:piàn", "自然:zìrán", "保护区:bǎohùqū", "大约:dàyuē", "栖息:qīxī", "着:zhe", "两百:liǎngbǎi", "只:zhī", "珍稀:zhēnxī", "鸟类:niǎolèi", "。:."),
        correctAnswer = "这,片,自然,保护区,大约,栖息,着,两百,只,珍稀,鸟类,。",
        audioToSpeak = "这片自然保护区大约栖息着两百只珍稀鸟类。"
    ),

    Exercise(
        id = "u95_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s1_p2_m3_1", "大约", "dàyuē", "kira-kira / sekitar"),
            MatchPairItem("u95_s1_p2_m3_2", "感动", "gǎndòng", "terharu / menyentuh"),
            MatchPairItem("u95_s1_p2_m3_3", "保护区", "bǎohùqū", "cagar alam"),
            MatchPairItem("u95_s1_p2_m3_4", "志愿者", "zhìyuànzhě", "sukarelawan")
        )
    ),

    Exercise(
        id = "u95_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kira-kira / sekitar",
        sentenceWithBlank = "大约 (________)",
        targetHanzi = "大约",
        targetPinyin = "dàyuē",
        correctAnswer = "dayue",
        keyboardKeys = listOf("d", "a", "y", "u", "e", "i", "o", "n", "g", "b", "h", "s"),
        audioToSpeak = "大约"
    ),

    Exercise(
        id = "u95_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kisah para sukarelawan yang menyelamatkan penyu laut sangat menyentuh hati kami.",
        targetHanzi = "志愿者 救助 海龟 的 故事 让 我们 深受 感动 。",
        targetPinyin = "Zhìyuànzhě jiùzhù hǎiguī de gùshi ràng wǒmen shēnshòu gǎndòng .",
        wordChips = listOf("志愿者:Zhìyuànzhě", "救助:jiùzhù", "海龟:hǎiguī", "的:de", "故事:gùshi", "让:ràng", "我们:wǒmen", "深受:shēnshòu", "感动:gǎndòng", "。:."),
        correctAnswer = "志愿者,救助,海龟,的,故事,让,我们,深受,感动,。",
        illustrationRes = 0,
        audioToSpeak = "志愿者救助海龟的故事让我们深受感动。"
    ),

    Exercise(
        id = "u95_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 棵 大树 大约 需要 几十年 才能 长成 参天 巨木 。",
        targetPinyin = "Yì kē dàshù dàyuē xūyào jǐshínián cáinéng zhǎngchéng cāntiān jùmù .",
        targetTranslation = "Sebatang pohon besar kira-kira butuh puluhan tahun untuk tumbuh menjulang tinggi.",
        correctAnswer = "Yì kē dàshù dàyuē xūyào jǐshínián cáinéng zhǎngchéng cāntiān jùmù .\n一 棵 大树 大约 需要 几十年 才能 长成 参天 巨木 。",
        options = listOf(
            "Yì kē dàshù dàyuē xūyào jǐshínián cáinéng zhǎngchéng cāntiān jùmù .\n一 棵 大树 大约 需要 几十年 才能 长成 参天 巨木 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "一棵大树大约需要几十年才能长成参天巨木。"
    ),

    Exercise(
        id = "u95_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感动",
        targetPinyin = "gǎndòng",
        targetTranslation = "terharu / menyentuh hati",
        correctAnswer = "terharu / menyentuh hati",
        audioToSpeak = "感动",
        pictureOptions = listOf(
            PictureOption("u95_s1_p2_opt7_1", "terharu / menyentuh hati", "", R.drawable.art_rel_care, true),
            PictureOption("u95_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u95_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u95_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u95_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terharu / menyentuh hati",
        sentenceWithBlank = "感动 (________)",
        targetHanzi = "感动",
        targetPinyin = "gǎndòng",
        correctAnswer = "gandong",
        keyboardKeys = listOf("g", "a", "n", "d", "o", "e", "i", "u", "b", "h", "s", "t"),
        audioToSpeak = "感动"
    ),

    Exercise(
        id = "u95_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengabdian penjaga hutan selama puluhan tahun benar-benar menyentuh hati semua orang.",
        targetHanzi = "护林员 默默 坚守 的 精神 感动 了 所有人 。",
        targetPinyin = "Hùlínyuán mòmò jiānshǒu de jīngshén gǎndòng le suǒyǒurén .",
        wordChips = listOf("护林员:Hùlínyuán", "默默:mòmò", "坚守:jiānshǒu", "的:de", "精神:jīngshén", "感动:gǎndòng", "了:le", "所有人:suǒyǒurén", "。:."),
        correctAnswer = "护林员,默默,坚守,的,精神,感动,了,所有人,。",
        audioToSpeak = "护林员默默坚守的精神感动了所有人。"
    ),

    Exercise(
        id = "u95_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s1_p2_m10_1", "大约", "dàyuē", "kurang lebih"),
            MatchPairItem("u95_s1_p2_m10_2", "感动", "gǎndòng", "tersentuh hatinya"),
            MatchPairItem("u95_s1_p2_m10_3", "海龟", "hǎiguī", "penyu laut"),
            MatchPairItem("u95_s1_p2_m10_4", "护林员", "hùlínyuán", "penjaga hutan")
        )
    )
)
