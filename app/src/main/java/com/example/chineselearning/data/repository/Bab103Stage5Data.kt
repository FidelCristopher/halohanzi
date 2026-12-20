package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage5Part1Exercises = listOf(
    Exercise(
        id = "u103_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要是",
        targetPinyin = "yàoshi",
        targetTranslation = "jika / seandainya",
        correctAnswer = "jika / seandainya",
        audioToSpeak = "要是",
        pictureOptions = listOf(
            PictureOption("u103_s5_p1_opt1_1", "jika / seandainya", "", R.drawable.art_log_question, true),
            PictureOption("u103_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u103_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u103_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u103_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika besok cuaca cerah, kami akan mengadakan diskusi kelompok di taman kampus.",
        targetHanzi = "要是 明天 天气 晴朗 ， 我们 就 在 校园 草坪 讨论 。",
        targetPinyin = "Yàoshi míngtiān tiānqì qínglǎng , wǒmen jiù zài xiàoyuán cǎopíng tǎolùn .",
        wordChips = listOf("要是:Yàoshi", "明天:míngtiān", "天气:tiānqì", "晴朗:qínglǎng", "，:,", "我们:wǒmen", "就:jiù", "在:zài", "校园:xiàoyuán", "草坪:cǎopíng", "讨论:tǎolùn", "。:."),
        correctAnswer = "要是,明天,天气,晴朗,，,我们,就,在,校园,草坪,讨论,。",
        audioToSpeak = "要是明天天气晴朗，我们就在校园草坪讨论。"
    ),

    Exercise(
        id = "u103_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s5_p1_m3_1", "要是", "yàoshi", "jika / kalau"),
            MatchPairItem("u103_s5_p1_m3_2", "由", "yóu", "oleh / terdiri dari"),
            MatchPairItem("u103_s5_p1_m3_3", "组成", "zǔchéng", "terdiri dari"),
            MatchPairItem("u103_s5_p1_m3_4", "主持", "zhǔchí", "memimpin / memandu")
        )
    ),

    Exercise(
        id = "u103_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jika / seandainya",
        sentenceWithBlank = "要是 (________)",
        targetHanzi = "要是",
        targetPinyin = "yàoshi",
        correctAnswer = "yaoshi",
        keyboardKeys = listOf("y", "a", "o", "s", "h", "i", "e", "u", "n", "g", "b", "d"),
        audioToSpeak = "要是"
    ),

    Exercise(
        id = "u103_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rapat koordinasi proyek pagi ini dipimpin langsung oleh direktur teknis.",
        targetHanzi = "今天 上午 的 项目 协调会 由 技术 总监 主持 。",
        targetPinyin = "Jīntiān shàngwǔ de xiàngmù xiétiáohuì yóu jìshù zǒngjiān zhǔchí .",
        wordChips = listOf("今天:Jīntiān", "上午:shàngwǔ", "的:de", "项目:xiàngmù", "协调会:xiétiáohuì", "由:yóu", "技术:jìshù", "总监:zǒngjiān", "主持:zhǔchí", "。:."),
        correctAnswer = "今天,上午,的,项目,协调会,由,技术,总监,主持,。",
        illustrationRes = 0,
        audioToSpeak = "今天上午的项目协调会由技术总监主持。"
    ),

    Exercise(
        id = "u103_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "要是 早 一步 发现 隐患 ， 就 不会 出现 延误 了 。",
        targetPinyin = "Yàoshi zǎo yíbù fāxiàn yǐnhuàn , jiù búhuì chūxiàn yánwù le .",
        targetTranslation = "Seandainya potensi masalah ditemukan selangkah lebih awal, tidak akan terjadi penundaan.",
        correctAnswer = "Yàoshi zǎo yíbù fāxiàn yǐnhuàn , jiù búhuì chūxiàn yánwù le .\n要是 早 一步 发现 隐患 ， 就 不会 出现 延误 了 。",
        options = listOf(
            "Yàoshi zǎo yíbù fāxiàn yǐnhuàn , jiù búhuì chūxiàn yánwù le .\n要是 早 一步 发现 隐患 ， 就 不会 出现 延误 了 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "要是早一步发现隐患，就不会出现延误了。"
    ),

    Exercise(
        id = "u103_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由",
        targetPinyin = "yóu",
        targetTranslation = "oleh / dari",
        correctAnswer = "oleh / dari",
        audioToSpeak = "由",
        pictureOptions = listOf(
            PictureOption("u103_s5_p1_opt7_1", "oleh / dari", "", R.drawable.art_work_gentleman, true),
            PictureOption("u103_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u103_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u103_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u103_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh / dari",
        sentenceWithBlank = "由 (________)",
        targetHanzi = "由",
        targetPinyin = "yóu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "由"
    ),

    Exercise(
        id = "u103_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim juri tahun ini terdiri dari lima pakar dari berbagai bidang keilmuan.",
        targetHanzi = "评审团 由 五 位 来自 不同 领域 的 专家 组成 。",
        targetPinyin = "Píngshěntuán yóu wǔ wèi láizì bùtóng lǐngyù de zhuānjiā zǔchéng .",
        wordChips = listOf("评审团:Píngshěntuán", "由:yóu", "五:wǔ", "位:wèi", "来自:láizì", "不同:bùtóng", "领域:lǐngyù", "的:de", "专家:zhuānjiā", "组成:zǔchéng", "。:."),
        correctAnswer = "评审团,由,五,位,来自,不同,领域,的,专家,组成,。",
        audioToSpeak = "评审团由五位来自不同领域的专家组成。"
    ),

    Exercise(
        id = "u103_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s5_p1_m10_1", "要是", "yàoshi", "seandainya"),
            MatchPairItem("u103_s5_p1_m10_2", "由", "yóu", "ditangani oleh"),
            MatchPairItem("u103_s5_p1_m10_3", "延误", "yánwù", "keterlambatan"),
            MatchPairItem("u103_s5_p1_m10_4", "总监", "zǒngjiān", "direktur")
        )
    )
)

val bab103Stage5Part2Exercises = listOf(
    Exercise(
        id = "u103_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由于",
        targetPinyin = "yóuyú",
        targetTranslation = "karena / disebabkan oleh",
        correctAnswer = "karena / disebabkan oleh",
        audioToSpeak = "由于",
        pictureOptions = listOf(
            PictureOption("u103_s5_p2_opt1_1", "karena / disebabkan oleh", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u103_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u103_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u103_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u103_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena persiapan sebelumnya amat matang, oleh karena itu acara berlangsung sangat sukses.",
        targetHanzi = "由于 前期 准备 充分 ， 因此 活动 举办 得 非常 成功 。",
        targetPinyin = "Yóuyú qiánqī zhǔnbèi chōngfèn , yīncǐ huódòng jǔbàn de fēicháng chénggōng .",
        wordChips = listOf("由于:Yóuyú", "前期:qiánqī", "准备:zhǔnbèi", "充分:chōngfèn", "，:,", "因此:yīncǐ", "活动:huódòng", "举办:jǔbàn", "得:de", "非常:fēicháng", "成功:chénggōng", "。:."),
        correctAnswer = "由于,前期,准备,充分,，,因此,活动,举办,得,非常,成功,。",
        audioToSpeak = "由于前期准备充分，因此活动举办得非常成功。"
    ),

    Exercise(
        id = "u103_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s5_p2_m3_1", "由于", "yóuyú", "karena / akibat"),
            MatchPairItem("u103_s5_p2_m3_2", "于是", "yúshì", "maka / lalu"),
            MatchPairItem("u103_s5_p2_m3_3", "充分", "chōngfèn", "matang / memadai"),
            MatchPairItem("u103_s5_p2_m3_4", "因果", "yīnguǒ", "sebab dan akibat")
        )
    ),

    Exercise(
        id = "u103_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karena / disebabkan oleh",
        sentenceWithBlank = "由于 (________)",
        targetHanzi = "由于",
        targetPinyin = "yóuyú",
        correctAnswer = "youyu",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "由于"
    ),

    Exercise(
        id = "u103_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyadari metode lama kurang efisien, maka ia segera merancang alur kerja baru.",
        targetHanzi = "他 发现 旧 流程 效率 低 ， 于是 立刻 设计 了 新 方案 。",
        targetPinyin = "Tā fāxiàn jiù liúchéng xiàolǜ dī , yúshì lìkè shèjì le xīn fāngàn .",
        wordChips = listOf("他:Tā", "发现:fāxiàn", "旧:jiù", "流程:liúchéng", "效率:xiàolǜ", "低:dī", "，:,", "于是:yúshì", "立刻:lìkè", "设计:shèjì", "了:le", "新:xīn", "方案:fāngàn", "。:."),
        correctAnswer = "他,发现,旧,流程,效率,低,，,于是,立刻,设计,了,新,方案,。",
        illustrationRes = 0,
        audioToSpeak = "他发现旧流程效率低，于是立刻设计了新方案。"
    ),

    Exercise(
        id = "u103_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由于 沟通 及时 ， 双方 迅速 达成 了 合作 共识 。",
        targetPinyin = "Yóuyú gōutōng jíshí , shuāngfāng xùnsù dáchéng le hézuò gòngshí .",
        targetTranslation = "Karena komunikasi tepat waktu, kedua pihak cepat mencapai kesepakatan kerja sama.",
        correctAnswer = "Yóuyú gōutōng jíshí , shuāngfāng xùnsù dáchéng le hézuò gòngshí .\n由于 沟通 及时 ， 双方 迅速 达成 了 合作 共识 。",
        options = listOf(
            "Yóuyú gōutōng jíshí , shuāngfāng xùnsù dáchéng le hézuò gòngshí .\n由于 沟通 及时 ， 双方 迅速 达成 了 合作 共识 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "由于沟通及时，双方迅速达成了合作共识。"
    ),

    Exercise(
        id = "u103_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "于是",
        targetPinyin = "yúshì",
        targetTranslation = "maka / oleh karena itu",
        correctAnswer = "maka / oleh karena itu",
        audioToSpeak = "于是",
        pictureOptions = listOf(
            PictureOption("u103_s5_p2_opt7_1", "maka / oleh karena itu", "", R.drawable.art_pos_front, true),
            PictureOption("u103_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u103_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u103_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u103_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maka / oleh karena itu",
        sentenceWithBlank = "于是 (________)",
        targetHanzi = "于是",
        targetPinyin = "yúshì",
        correctAnswer = "yushi",
        keyboardKeys = listOf("y", "u", "s", "h", "i", "a", "e", "o", "n", "g", "b", "d"),
        audioToSpeak = "于是"
    ),

    Exercise(
        id = "u103_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah mendengar saran para ahli, maka tim memutuskan meninjau ulang desain produk.",
        targetHanzi = "听取 专家 意见 后 ， 于是 团队 决定 优化 设计 。",
        targetPinyin = "Tīngqǔ zhuānjiā yìjiàn hòu , yúshì tuánduì juédìng yōuhuà shèjì .",
        wordChips = listOf("听取:Tīngqǔ", "专家:zhuānjiā", "意见:yìjiàn", "后:hòu", "，:,", "于是:yúshì", "团队:tuánduì", "决定:juédìng", "优化:yōuhuà", "设计:shèjì", "。:."),
        correctAnswer = "听取,专家,意见,后,，,于是,团队,决定,优化,设计,。",
        audioToSpeak = "听取专家意见后，于是团队决定优化设计。"
    ),

    Exercise(
        id = "u103_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s5_p2_m10_1", "由于", "yóuyú", "disebabkan oleh"),
            MatchPairItem("u103_s5_p2_m10_2", "于是", "yúshì", "sehingga / lalu"),
            MatchPairItem("u103_s5_p2_m10_3", "共识", "gòngshí", "kesepakatan bersama"),
            MatchPairItem("u103_s5_p2_m10_4", "优化", "yōuhuà", "mengoptimalkan")
        )
    )
)
