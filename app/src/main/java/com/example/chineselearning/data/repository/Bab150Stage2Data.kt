package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage2Part1Exercises = listOf(
    Exercise(
        id = "u150_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发明",
        targetPinyin = "fāmíng",
        targetTranslation = "menemukan / penemuan",
        correctAnswer = "menemukan / penemuan",
        audioToSpeak = "发明",
        pictureOptions = listOf(
            PictureOption("u150_s2_p1_opt1_1", "menemukan / penemuan", "", R.drawable.art_edu_study, true),
            PictureOption("u150_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s2_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u150_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penemuan teknik pembuatan kertas mengubah cara manusia mencatat sejarah.",
        targetHanzi = "造纸 术 的 发明 改变 了 人类 历史 。",
        targetPinyin = "Zàozhǐ shù de fāmíng gǎibiàn le rénlèi lìshǐ .",
        wordChips = listOf("造纸:Zàozhǐ", "术:shù", "的:de", "发明:fāmíng", "改变:gǎibiàn", "了:le", "人类:rénlèi", "历史:lìshǐ", "。:."),
        correctAnswer = "造纸,术,的,发明,改变,了,人类,历史,。",
        audioToSpeak = "造纸术的发明改变了人类历史。"
    ),

    Exercise(
        id = "u150_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s2_p1_m3_1", "发明", "fāmíng", "menemukan / penemuan"),
            MatchPairItem("u150_s2_p1_m3_2", "方案", "fāng'àn", "rencana / skema"),
            MatchPairItem("u150_s2_p1_m3_3", "访问", "fǎngwèn", "mengunjungi / wawancara"),
            MatchPairItem("u150_s2_p1_m3_4", "决心", "juéxīn", "tekad / bertekad")
        )
    ),

    Exercise(
        id = "u150_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menemukan / penemuan",
        sentenceWithBlank = "发明 (________)",
        targetHanzi = "发明",
        targetPinyin = "fāmíng",
        correctAnswer = "faming",
        keyboardKeys = listOf("f", "a", "m", "i", "n", "g", "w", "e", "j", "u", "x", "o"),
        audioToSpeak = "发明"
    ),

    Exercise(
        id = "u150_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim merancang rencana pemecahan masalah yang sangat praktis dan hemat biaya.",
        targetHanzi = "团队 制定 了 一 套 实用 的 解决 方案 。",
        targetPinyin = "Tuánduì zhìdìng le yí tào shíyòng de jiějué fāng'àn .",
        wordChips = listOf("团队:Tuánduì", "制定:zhìdìng", "了:le", "一:yí", "套:tào", "实用:shíyòng", "的:de", "解决:jiějué", "方案:fāng'àn", "。:."),
        correctAnswer = "团队,制定,了,一,套,实用,的,解决,方案,。",
        illustrationRes = 0,
        audioToSpeak = "团队制定了一套实用的解决方案。"
    ),

    Exercise(
        id = "u150_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 环保 发明 让 废水 净化 变得 更 简便 。",
        targetPinyin = "Zhè xiàng huánbǎo fāmíng ràng fèishuǐ jìnghuà biànde gèng jiǎnbiàn .",
        targetTranslation = "Penemuan ramah lingkungan ini membuat pemurnian air limbah menjadi lebih sederhana.",
        correctAnswer = "Zhè xiàng huánbǎo fāmíng ràng fèishuǐ jìnghuà biànde gèng jiǎnbiàn .\n这 项 环保 发明 让 废水 净化 变得 更 简便 。",
        options = listOf(
            "Zhè xiàng huánbǎo fāmíng ràng fèishuǐ jìnghuà biànde gèng jiǎnbiàn .\n这 项 环保 发明 让 废水 净化 变得 更 简便 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这项环保发明让废水净化变得更简便。"
    ),

    Exercise(
        id = "u150_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方案",
        targetPinyin = "fāng'àn",
        targetTranslation = "rencana / skema",
        correctAnswer = "rencana / skema",
        audioToSpeak = "方案",
        pictureOptions = listOf(
            PictureOption("u150_s2_p1_opt7_1", "rencana / skema", "", R.drawable.art_work_clipboard, true),
            PictureOption("u150_s2_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u150_s2_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u150_s2_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u150_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rencana / skema",
        sentenceWithBlank = "方案 (________)",
        targetHanzi = "方案",
        targetPinyin = "fāng'àn",
        correctAnswer = "fangan",
        keyboardKeys = listOf("f", "a", "n", "g", "m", "i", "w", "e", "j", "u", "x", "o"),
        audioToSpeak = "方案"
    ),

    Exercise(
        id = "u150_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu menyiapkan rencana cadangan agar tidak panik jika situasi berubah.",
        targetHanzi = "我们 需要 准备 一 个 备用 方案 。",
        targetPinyin = "Wǒmen xūyào zhǔnbèi yí ge bèiyòng fāng'àn .",
        wordChips = listOf("我们:Wǒmen", "需要:xūyào", "准备:zhǔnbèi", "一:yí", "个:ge", "备用:bèiyòng", "方案:fāng'àn", "。:."),
        correctAnswer = "我们,需要,准备,一,个,备用,方案,。",
        audioToSpeak = "我们需要准备一个备用方案。"
    ),

    Exercise(
        id = "u150_s2_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 反复 比较 ， 大家 一致 通过 了 这 个 优化 方案 。",
        targetPinyin = "Jīngguò fǎnfù bǐjiào , dàjiā yízhì tōngguò le zhè ge yōuhuà fāng'àn .",
        targetTranslation = "Setelah perbandingan berulang, semua pihak sepakat menyetujui skema optimalisasi ini.",
        correctAnswer = "Jīngguò fǎnfù bǐjiào , dàjiā yízhì tōngguò le zhè ge yōuhuà fāng'àn .\n经过 反复 比较 ， 大家 一致 通过 了 这 个 优化 方案 。",
        options = listOf(
            "Jīngguò fǎnfù bǐjiào , dàjiā yízhì tōngguò le zhè ge yōuhuà fāng'àn .\n经过 反复 比较 ， 大家 一致 通过 了 这 个 优化 方案 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经过反复比较，大家一致通过了这个优化方案。"
    )
)

val bab150Stage2Part2Exercises = listOf(
    Exercise(
        id = "u150_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "访问",
        targetPinyin = "fǎngwèn",
        targetTranslation = "mengunjungi / wawancara",
        correctAnswer = "mengunjungi / wawancara",
        audioToSpeak = "访问",
        pictureOptions = listOf(
            PictureOption("u150_s2_p2_opt1_1", "mengunjungi / wawancara", "", R.drawable.art_two_friends, true),
            PictureOption("u150_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u150_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s2_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u150_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Delegasi pendidikan asing mengunjungi sekolah kami untuk bertukar pengalaman mengajar.",
        targetHanzi = "代表团 访问 我校 交流 教学 经验 。",
        targetPinyin = "Dàibiǎotuán fǎngwèn wǒxiào jiāoliú jiàoxué jīngyàn .",
        wordChips = listOf("代表团:Dàibiǎotuán", "访问:fǎngwèn", "我校:wǒxiào", "交流:jiāoliú", "教学:jiàoxué", "经验:jīngyàn", "。:."),
        correctAnswer = "代表团,访问,我校,交流,教学,经验,。",
        audioToSpeak = "代表团访问我校交流教学经验。"
    ),

    Exercise(
        id = "u150_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s2_p2_m3_1", "访问", "fǎngwèn", "mengunjungi / wawancara"),
            MatchPairItem("u150_s2_p2_m3_2", "决心", "juéxīn", "tekad / bertekad"),
            MatchPairItem("u150_s2_p2_m3_3", "发明", "fāmíng", "penemuan"),
            MatchPairItem("u150_s2_p2_m3_4", "方案", "fāng'àn", "rencana / skema")
        )
    ),

    Exercise(
        id = "u150_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengunjungi / wawancara",
        sentenceWithBlank = "访问 (________)",
        targetHanzi = "访问",
        targetPinyin = "fǎngwèn",
        correctAnswer = "fangwen",
        keyboardKeys = listOf("f", "a", "n", "g", "w", "e", "j", "u", "x", "i", "m", "o"),
        audioToSpeak = "访问"
    ),

    Exercise(
        id = "u150_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sudah membulatkan tekad untuk menyelesaikan proyek inovasi ini tepat waktu.",
        targetHanzi = "她 下定 决心 按时 完成 这 项 创新 任务 。",
        targetPinyin = "Tā xiàdìng juéxīn ànshí wánchéng zhè xiàng chuàngxīn rènwu .",
        wordChips = listOf("她:Tā", "下定:xiàdìng", "决心:juéxīn", "按时:ànshí", "完成:wánchéng", "这:zhè", "项:xiàng", "创新:chuàngxīn", "任务:rènwu", "。:."),
        correctAnswer = "她,下定,决心,按时,完成,这,项,创新,任务,。",
        illustrationRes = 0,
        audioToSpeak = "她下定决心按时完成这项创新任务。"
    ),

    Exercise(
        id = "u150_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 访问 官方 平台 获取 最新 的 学习 资料 。",
        targetPinyin = "Qǐng fǎngwèn guānfāng píngtái huòqǔ zuìxīn de xuéxí zīliào .",
        targetTranslation = "Silakan kunjungi platform resmi untuk memperoleh materi belajar terbaru.",
        correctAnswer = "Qǐng fǎngwèn guānfāng píngtái huòqǔ zuìxīn de xuéxí zīliào .\n请 访问 官方 平台 获取 最新 的 学习 资料 。",
        options = listOf(
            "Qǐng fǎngwèn guānfāng píngtái huòqǔ zuìxīn de xuéxí zīliào .\n请 访问 官方 平台 获取 最新 的 学习 资料 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "请访问官方平台获取最新的学习资料。"
    ),

    Exercise(
        id = "u150_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决心",
        targetPinyin = "juéxīn",
        targetTranslation = "tekad / bertekad",
        correctAnswer = "tekad / bertekad",
        audioToSpeak = "决心",
        pictureOptions = listOf(
            PictureOption("u150_s2_p2_opt7_1", "tekad / bertekad", "", R.drawable.art_eval_trophy, true),
            PictureOption("u150_s2_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u150_s2_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s2_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u150_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tekad / bertekad",
        sentenceWithBlank = "决心 (________)",
        targetHanzi = "决心",
        targetPinyin = "juéxīn",
        correctAnswer = "juexin",
        keyboardKeys = listOf("j", "u", "e", "x", "i", "n", "f", "a", "g", "w", "m", "o"),
        audioToSpeak = "决心"
    ),

    Exercise(
        id = "u150_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan memiliki tekad kuat, kesulitan sebesar apa pun pasti bisa diatasi.",
        targetHanzi = "只要 有 坚定 决心 ， 困难 总 能 克服 。",
        targetPinyin = "Zhǐyào yǒu jiāndìng juéxīn , kùnnan zǒng néng kèfú .",
        wordChips = listOf("只要:Zhǐyào", "有:yǒu", "坚定:jiāndìng", "决心:juéxīn", "，:,", "困难:kùnnan", "总:zǒng", "能:néng", "克服:kèfú", "。:."),
        correctAnswer = "只要,有,坚定,决心,，,困难,总,能,克服,。",
        audioToSpeak = "只要有坚定决心，困难总能克服。"
    ),

    Exercise(
        id = "u150_s2_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 决心 每天 早起 半 小时 练习 口语 与 写作 。",
        targetPinyin = "Tā juéxīn měitiān zǎoqǐ bàn xiǎoshí liànxí kǒuyǔ yǔ xiězuò .",
        targetTranslation = "Dia bertekad bangun setengah jam lebih pagi setiap hari untuk melatih lisan dan menulis.",
        correctAnswer = "Tā juéxīn měitiān zǎoqǐ bàn xiǎoshí liànxí kǒuyǔ yǔ xiězuò .\n他 决心 每天 早起 半 小时 练习 口语 与 写作 。",
        options = listOf(
            "Tā juéxīn měitiān zǎoqǐ bàn xiǎoshí liànxí kǒuyǔ yǔ xiězuò .\n他 决心 每天 早起 半 小时 练习 口语 与 写作 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "他决心每天早起半小时练习口语与写作。"
    )
)
