package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 79: Sains, Eksperimen & Inovasi Teknologi - STAGE 3
// =========================================================================

val bab79Stage3Part1Exercises = listOf(
    Exercise(
        id = "u79_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考生",
        targetPinyin = "kǎoshēng",
        targetTranslation = "peserta ujian",
        correctAnswer = "peserta ujian",
        audioToSpeak = "考生",
        pictureOptions = listOf(
            PictureOption("u79_s3_p1_opt1_1", "peserta ujian", "", R.drawable.art_person_murid, true),
            PictureOption("u79_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u79_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u79_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u79_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua peserta ujian masuk ruang kelas dengan tertib dan tenang.",
        targetHanzi = "所有 考生 按 顺序 安静 地 进入 考场",
        targetPinyin = "Suǒyǒu kǎoshēng àn shùnxù ānjìng de jìnrù kǎochǎng",
        wordChips = listOf("所有:Suǒyǒu", "考生:kǎoshēng", "按:àn", "顺序:shùnxù", "安静:ānjìng", "地:de", "进入:jìnrù", "考场:kǎochǎng"),
        correctAnswer = "所有,考生,按,顺序,安静,地,进入,考场",
        audioToSpeak = "所有考生按顺序安静地进入考场。"
    ),

    Exercise(
        id = "u79_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s3_p1_m3_1", "考生", "kǎoshēng", "peserta ujian"),
            MatchPairItem("u79_s3_p1_m3_2", "科技", "kējì", "sains & teknologi"),
            MatchPairItem("u79_s3_p1_m3_3", "馆", "guǎn", "gedung / museum"),
            MatchPairItem("u79_s3_p1_m3_4", "进步", "jìnbù", "kemajuan")
        )
    ),

    Exercise(
        id = "u79_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peserta ujian",
        sentenceWithBlank = "考生 (________)",
        targetHanzi = "考生",
        targetPinyin = "kǎoshēng",
        correctAnswer = "kaosheng",
        keyboardKeys = listOf("k", "a", "o", "s", "h", "e", "n", "g", "i", "u", "b", "d"),
        audioToSpeak = "考生"
    ),

    Exercise(
        id = "u79_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemajuan sains dan teknologi modern mendorong perkembangan masyarakat pesat.",
        targetHanzi = "现代 科技 创新 推动 了 社会 快速 进步",
        targetPinyin = "Xiàndài kējì chuàngxīn tuīdòng le shèhuì kuàisù jìnbù",
        wordChips = listOf("现代:Xiàndài", "科技:kējì", "创新:chuàngxīn", "推动:tuīdòng", "了:le", "社会:shèhuì", "快速:kuàisù", "进步:jìnbù"),
        correctAnswer = "现代,科技,创新,推动,了,社会,快速,进步",
        illustrationRes = 0,
        audioToSpeak = "现代科技创新推动了社会快速进步。"
    ),

    Exercise(
        id = "u79_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 许多 父母 带 孩子 参观 科技 馆 。",
        targetPinyin = "Zhōumò xǔduō fùmǔ dài háizi cānguān kējì guǎn .",
        targetTranslation = "Akhir pekan ini banyak orang tua mengajak anak mengunjungi museum iptek.",
        correctAnswer = "Zhōumò xǔduō fùmǔ dài háizi cānguān kējì guǎn .\n周末 许多 父母 带 孩子 参观 科技 馆 。",
        options = listOf(
            "Zhōumò xǔduō fùmǔ dài háizi cānguān kējì guǎn .\n周末 许多 父母 带 孩子 参观 科技 馆 。",
            "Dōngtiān xǔduō péngyou xǐhuan yìqǐ chī rè yángròutāng .\n冬天 许多 朋友 喜欢 一起 吃 热 羊肉汤 。",
            "Zǎoshang xǔduō jūmín xíguàn zài gōngyuán liànxí tàijí .\n早上 许多 居民 习惯 在 公园 练习 太极 。"
        ),
        audioToSpeak = "周末许多父母带孩子参观科技馆。"
    ),

    Exercise(
        id = "u79_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科技",
        targetPinyin = "kējì",
        targetTranslation = "sains & teknologi",
        correctAnswer = "sains & teknologi",
        audioToSpeak = "科技",
        pictureOptions = listOf(
            PictureOption("u79_s3_p1_opt7_1", "sains & teknologi", "", R.drawable.art_edu_school, true),
            PictureOption("u79_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u79_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u79_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u79_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sains dan teknologi",
        sentenceWithBlank = "科技 (________)",
        targetHanzi = "科技",
        targetPinyin = "kējì",
        correctAnswer = "keji",
        keyboardKeys = listOf("k", "e", "j", "i", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "科技"
    ),

    Exercise(
        id = "u79_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap seluruh peserta ujian memeriksa kartu identitas sebelum masuk ruangan.",
        targetHanzi = "请 各位 考生 进场 前 检查 好 证件",
        targetPinyin = "Qǐng gèwèi kǎoshēng jìnchǎng qián jiǎnchá hǎo zhèngjiàn",
        wordChips = listOf("请:Qǐng", "各位:gèwèi", "考生:kǎoshēng", "进场:jìnchǎng", "前:qián", "检查:jiǎnchá", "好:hǎo", "证件:zhèngjiàn"),
        correctAnswer = "请,各位,考生,进场,前,检查,好,证件",
        audioToSpeak = "请各位考生进场前检查好证件。"
    ),

    Exercise(
        id = "u79_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s3_p1_m10_1", "考生", "kǎoshēng", "peserta ujian"),
            MatchPairItem("u79_s3_p1_m10_2", "科技", "kējì", "sains & teknologi"),
            MatchPairItem("u79_s3_p1_m10_3", "推动", "tuīdòng", "mendorong maju"),
            MatchPairItem("u79_s3_p1_m10_4", "考场", "kǎochǎng", "ruang ujian")
        )
    )
)

val bab79Stage3Part2Exercises = listOf(
    Exercise(
        id = "u79_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科学",
        targetPinyin = "kēxué",
        targetTranslation = "sains / ilmiah",
        correctAnswer = "sains / ilmiah",
        audioToSpeak = "科学",
        pictureOptions = listOf(
            PictureOption("u79_s3_p2_opt1_1", "sains / ilmiah", "", R.drawable.art_edu_study, true),
            PictureOption("u79_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u79_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u79_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u79_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Metode belajar yang ilmiah membantu kita menguasai bahasa lebih efisien.",
        targetHanzi = "科学 的 学习 方法 能 提高 记忆 效率",
        targetPinyin = "Kēxué de xuéxí fāngfǎ néng tígāo jìyì xiàolǜ",
        wordChips = listOf("科学:Kēxué", "的:de", "学习:xuéxí", "方法:fāngfǎ", "能:néng", "提高:tígāo", "记忆:jìyì", "效率:xiàolǜ"),
        correctAnswer = "科学,的,学习,方法,能,提高,记忆,效率",
        audioToSpeak = "科学的学习方法能提高记忆效率。"
    ),

    Exercise(
        id = "u79_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s3_p2_m3_1", "科学", "kēxué", "sains / ilmiah"),
            MatchPairItem("u79_s3_p2_m3_2", "厉害", "lìhai", "hebat / luar biasa"),
            MatchPairItem("u79_s3_p2_m3_3", "精神", "jīngshén", "semangat"),
            MatchPairItem("u79_s3_p2_m3_4", "探索", "tànsuǒ", "menjelajah / eksplorasi")
        )
    ),

    Exercise(
        id = "u79_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sains / ilmiah",
        sentenceWithBlank = "科学 (________)",
        targetHanzi = "科学",
        targetPinyin = "kēxué",
        correctAnswer = "kexue",
        keyboardKeys = listOf("k", "e", "x", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "科学"
    ),

    Exercise(
        id = "u79_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Insinyur muda ini sungguh hebat, dia merancang program pintar dalam sehari.",
        targetHanzi = "这位 年轻 工程师 真 厉害 一天 就 写出 程序",
        targetPinyin = "Zhèwèi niánqīng gōngchéngshī zhēn lìhai yìtiān jiù xiěchū chéngxù",
        wordChips = listOf("这位:Zhèwèi", "年轻:niánqīng", "工程师:gōngchéngshī", "真:zhēn", "厉害:lìhai", "一天:yìtiān", "就:jiù", "写出:xiěchū", "程序:chéngxù"),
        correctAnswer = "这位,年轻,工程师,真,厉害,一天,就,写出,程序",
        illustrationRes = 0,
        audioToSpeak = "这位年轻工程师真厉害，一天就写出程序。"
    ),

    Exercise(
        id = "u79_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科学 实验 要求 我们 保持 严谨 认真 的 态度 。",
        targetPinyin = "Kēxué shíyàn yāoqiú wǒmen bǎochí yánjǐn rènzhēn de tàidu .",
        targetTranslation = "Eksperimen ilmiah menuntut sikap teliti, sabar, dan menghormati fakta.",
        correctAnswer = "Kēxué shíyàn yāoqiú wǒmen bǎochí yánjǐn rènzhēn de tàidu .\n科学 实验 要求 我们 保持 严谨 认真 的 态度 。",
        options = listOf(
            "Kēxué shíyàn yāoqiú wǒmen bǎochí yánjǐn rènzhēn de tàidu .\n科学 实验 要求 我们 保持 严谨 认真 的 态度 。",
            "Zhōumò lǚyóu ānpái wǒmen yìqǐ cānguān zhùmíng bówùguǎn .\n周末 旅游 安排 我们 一起 参观 著名 博物馆 。",
            "Jīntiān shítáng chuāngkǒu tígōng xǔduō qīngdàn měiwèi de shūcài .\n今天 食堂 窗口 提供 许多 清淡 美味 的 蔬菜 。"
        ),
        audioToSpeak = "科学实验要求我们保持严谨认真的态度。"
    ),

    Exercise(
        id = "u79_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厉害",
        targetPinyin = "lìhai",
        targetTranslation = "hebat / luar biasa",
        correctAnswer = "hebat / luar biasa",
        audioToSpeak = "厉害",
        pictureOptions = listOf(
            PictureOption("u79_s3_p2_opt7_1", "hebat / luar biasa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u79_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u79_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u79_s3_p2_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u79_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hebat / luar biasa",
        sentenceWithBlank = "厉害 (________)",
        targetHanzi = "厉害",
        targetPinyin = "lìhai",
        correctAnswer = "lihai",
        keyboardKeys = listOf("l", "i", "h", "a", "e", "o", "u", "b", "d", "g", "j", "m"),
        audioToSpeak = "厉害"
    ),

    Exercise(
        id = "u79_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar angin bertiup sangat kencang, harap tutup semua jendela.",
        targetHanzi = "外面 的 风 刮得 很 厉害 请 关好 窗户",
        targetPinyin = "Wàimiàn de fēng guāde hěn lìhai qǐng guānhǎo chuānghu",
        wordChips = listOf("外面:Wàimiàn", "的:de", "风:fēng", "刮得:guāde", "很:hěn", "厉害:lìhai", "请:qǐng", "关好:guānhǎo", "窗户:chuānghu"),
        correctAnswer = "外面,的,风,刮得,很,厉害,请,关好,窗户",
        audioToSpeak = "外面的风刮得很厉害，请关好窗户。"
    ),

    Exercise(
        id = "u79_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s3_p2_m10_1", "考生", "kǎoshēng", "peserta ujian"),
            MatchPairItem("u79_s3_p2_m10_2", "科技", "kējì", "sains & teknologi"),
            MatchPairItem("u79_s3_p2_m10_3", "科学", "kēxué", "sains / ilmiah"),
            MatchPairItem("u79_s3_p2_m10_4", "厉害", "lìhai", "hebat / dahsyat")
        )
    )
)
