package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage5Part1Exercises = listOf(
    Exercise(
        id = "u98_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误会",
        targetPinyin = "wùhuì",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误会",
        pictureOptions = listOf(
            PictureOption("u98_s5_p1_opt1_1", "salah paham", "", R.drawable.art_log_question, true),
            PictureOption("u98_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u98_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u98_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u98_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunikasi yang jujur dan terbuka adalah cara terbaik untuk menghilangkan salah paham.",
        targetHanzi = "坦诚 沟通 是 化解 误会 最 有效 的 方式 。",
        targetPinyin = "Tǎnchéng gōutōng shì huàjiě wùhuì zuì yǒuxiào de fāngshì .",
        wordChips = listOf("坦诚:Tǎnchéng", "沟通:gōutōng", "是:shì", "化解:huàjiě", "误会:wùhuì", "最:zuì", "有效:yǒuxiào", "的:de", "方式:fāngshì", "。:."),
        correctAnswer = "坦诚,沟通,是,化解,误会,最,有效,的,方式,。",
        audioToSpeak = "坦诚沟通是化解误会最有效的方式。"
    ),

    Exercise(
        id = "u98_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s5_p1_m3_1", "误会", "wùhuì", "salah paham"),
            MatchPairItem("u98_s5_p1_m3_2", "相互", "xiānghù", "saling / timbal balik"),
            MatchPairItem("u98_s5_p1_m3_3", "坦诚", "tǎnchéng", "jujur dan terbuka"),
            MatchPairItem("u98_s5_p1_m3_4", "信任", "xìnrèn", "kepercayaan")
        )
    ),

    Exercise(
        id = "u98_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "salah paham",
        sentenceWithBlank = "误会 (________)",
        targetHanzi = "误会",
        targetPinyin = "wùhuì",
        correctAnswer = "wuhui",
        keyboardKeys = listOf("w", "u", "h", "i", "a", "e", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "误会"
    ),

    Exercise(
        id = "u98_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya dengan saling percaya dan menghormati, kerja sama jangka panjang bisa berjalan lancar.",
        targetHanzi = "只有 相互 信任 和 尊重 ， 合作 才能 长久 稳定 。",
        targetPinyin = "Zhǐyǒu xiānghù xìnrèn hé zūnzhòng , hézuò cáinéng chángjiǔ wěndìng .",
        wordChips = listOf("只有:Zhǐyǒu", "相互:xiānghù", "信任:xìnrèn", "和:hé", "尊重:zūnzhòng", "，:,", "合作:hézuò", "才能:cáinéng", "长久:chángjiǔ", "稳定:wěndìng", "。:."),
        correctAnswer = "只有,相互,信任,和,尊重,，,合作,才能,长久,稳定,。",
        illustrationRes = 0,
        audioToSpeak = "只有相互信任和尊重，合作才能长久稳定。"
    ),

    Exercise(
        id = "u98_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 听 我 解释 清楚 ， 这 完全 是 一 场 误会 。",
        targetPinyin = "Qǐng tīng wǒ jiěshì qīngchu , zhè wánquán shì yì chǎng wùhuì .",
        targetTranslation = "Mohon dengarkan penjelasan saya dengan jelas, ini sepenuhnya adalah kesalahpahaman.",
        correctAnswer = "Qǐng tīng wǒ jiěshì qīngchu , zhè wánquán shì yì chǎng wùhuì .\n请 听 我 解释 清楚 ， 这 完全 是 一 场 误会 。",
        options = listOf(
            "Qǐng tīng wǒ jiěshì qīngchu , zhè wánquán shì yì chǎng wùhuì .\n请 听 我 解释 清楚 ， 这 完全 是 一 场 误会 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "请听我解释清楚，这完全是一场误会。"
    ),

    Exercise(
        id = "u98_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相互",
        targetPinyin = "xiānghù",
        targetTranslation = "saling / timbal balik",
        correctAnswer = "saling / timbal balik",
        audioToSpeak = "相互",
        pictureOptions = listOf(
            PictureOption("u98_s5_p1_opt7_1", "saling / timbal balik", "", R.drawable.art_two_friends, true),
            PictureOption("u98_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u98_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u98_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u98_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saling / timbal balik",
        sentenceWithBlank = "相互 (________)",
        targetHanzi = "相互",
        targetPinyin = "xiānghù",
        correctAnswer = "xianghu",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "h", "u", "e", "o", "b", "d", "s"),
        audioToSpeak = "相互"
    ),

    Exercise(
        id = "u98_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berbagai departemen harus saling berkoordinasi agar masalah dapat diselesaikan lebih cepat.",
        targetHanzi = "各 部门 相互 配合 ， 问题 才 能 更快 解决 。",
        targetPinyin = "Gè bùmén xiānghù pèihé , wèntí cái néng gèngkuài jiějué .",
        wordChips = listOf("各:Gè", "部门:bùmén", "相互:xiānghù", "配合:pèihé", "，:,", "问题:wèntí", "才:cái", "能:néng", "更快:gèngkuài", "解决:jiějué", "。:."),
        correctAnswer = "各,部门,相互,配合,，,问题,才,能,更快,解决,。",
        audioToSpeak = "各部门相互配合，问题才能更快解决。"
    ),

    Exercise(
        id = "u98_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s5_p1_m10_1", "误会", "wùhuì", "kesalahpahaman"),
            MatchPairItem("u98_s5_p1_m10_2", "相互", "xiānghù", "satu sama lain"),
            MatchPairItem("u98_s5_p1_m10_3", "解释", "jiěshì", "menjelaskan"),
            MatchPairItem("u98_s5_p1_m10_4", "配合", "pèihé", "berkoordinasi")
        )
    )
)

val bab98Stage5Part2Exercises = listOf(
    Exercise(
        id = "u98_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严重",
        targetPinyin = "yánzhòng",
        targetTranslation = "serius / parah",
        correctAnswer = "serius / parah",
        audioToSpeak = "严重",
        pictureOptions = listOf(
            PictureOption("u98_s5_p2_opt1_1", "serius / parah", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u98_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u98_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u98_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u98_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika kelalaian kecil dibiarkan, kelak bisa menimbulkan akibat yang sangat serius.",
        targetHanzi = "忽视 小 漏洞 可能 会 造成 十分 严重 的 后果 。",
        targetPinyin = "Hūshì xiǎo lòudòng kěnéng huì zàochéng shífēn yánzhòng de hòuguǒ .",
        wordChips = listOf("忽视:Hūshì", "小:xiǎo", "漏洞:lòudòng", "可能:kěnéng", "会:huì", "造成:zàochéng", "十分:shífēn", "严重:yánzhòng", "的:de", "后果:hòuguǒ", "。:."),
        correctAnswer = "忽视,小,漏洞,可能,会,造成,十分,严重,的,后果,。",
        audioToSpeak = "忽视小漏洞可能会造成十分严重的后果。"
    ),

    Exercise(
        id = "u98_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s5_p2_m3_1", "严重", "yánzhòng", "serius / parah"),
            MatchPairItem("u98_s5_p2_m3_2", "早晨", "zǎochen", "pagi hari"),
            MatchPairItem("u98_s5_p2_m3_3", "后果", "hòuguǒ", "akibat / konsekuensi"),
            MatchPairItem("u98_s5_p2_m3_4", "漏洞", "lòudòng", "celah kesalahan")
        )
    ),

    Exercise(
        id = "u98_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serius / parah",
        sentenceWithBlank = "严重 (________)",
        targetHanzi = "严重",
        targetPinyin = "yánzhòng",
        correctAnswer = "yanzhong",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "o", "g", "e", "i", "u", "b", "d"),
        audioToSpeak = "严重"
    ),

    Exercise(
        id = "u98_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari tadi tim teknisi segera memeriksa mesin sebelum pabrik mulai beroperasi.",
        targetHanzi = "今天 早晨 技术员 及时 排查 了 设备 隐患 。",
        targetPinyin = "Jīntiān zǎochen jìshùyuán jíshí páichá le shèbèi yǐnhuàn .",
        wordChips = listOf("今天:Jīntiān", "早晨:zǎochen", "技术员:jìshùyuán", "及时:jíshí", "排查:páichá", "了:le", "设备:shèbèi", "隐患:yǐnhuàn", "。:."),
        correctAnswer = "今天,早晨,技术员,及时,排查,了,设备,隐患,。",
        illustrationRes = 0,
        audioToSpeak = "今天早晨技术员及时排查了设备隐患。"
    ),

    Exercise(
        id = "u98_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 情况 很 严重 ， 但 大家 沉着 应对 化险为夷 。",
        targetPinyin = "Suīrán qíngkuàng hěn yánzhòng , dàn dàjiā chénzhuó yìngduì huàxiǎnwéiyí .",
        targetTranslation = "Meskipun situasinya serius, semua orang menanganinya dengan tenang hingga selamat.",
        correctAnswer = "Suīrán qíngkuàng hěn yánzhòng , dàn dàjiā chénzhuó yìngduì huàxiǎnwéiyí .\n虽然 情况 很 严重 ， 但 大家 沉着 应对 化险为夷 。",
        options = listOf(
            "Suīrán qíngkuàng hěn yánzhòng , dàn dàjiā chénzhuó yìngduì huàxiǎnwéiyí .\n虽然 情况 很 严重 ， 但 大家 沉着 应对 化险为夷 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "虽然情况很严重，但大家沉着应对化险为夷。"
    ),

    Exercise(
        id = "u98_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早晨",
        targetPinyin = "zǎochen",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早晨",
        pictureOptions = listOf(
            PictureOption("u98_s5_p2_opt7_1", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u98_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u98_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u98_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u98_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi hari",
        sentenceWithBlank = "早晨 (________)",
        targetHanzi = "早晨",
        targetPinyin = "zǎochen",
        correctAnswer = "zaochen",
        keyboardKeys = listOf("z", "a", "o", "c", "h", "e", "n", "i", "u", "g", "b", "d"),
        audioToSpeak = "早晨"
    ),

    Exercise(
        id = "u98_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi hari berkabut tebal, harap kurangi kecepatan mobil agar terhindar dari kecelakaan.",
        targetHanzi = "早晨 大雾 弥漫 ， 开车 请 减速 避免 发生 事故 。",
        targetPinyin = "Zǎochen dàwù mímàn , kāichē qǐng jiǎnsù bìmiǎn fāshēng shìgù .",
        wordChips = listOf("早晨:Zǎochen", "大雾:dàwù", "弥漫:mímàn", "，:,", "开车:kāichē", "请:qǐng", "减速:jiǎnsù", "避免:bìmiǎn", "发生:fāshēng", "事故:shìgù", "。:."),
        correctAnswer = "早晨,大雾,弥漫,，,开车,请,减速,避免,发生,事故,。",
        audioToSpeak = "早晨大雾弥漫，开车请减速避免发生事故。"
    ),

    Exercise(
        id = "u98_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s5_p2_m10_1", "严重", "yánzhòng", "berat / kritis"),
            MatchPairItem("u98_s5_p2_m10_2", "早晨", "zǎochen", "waktu pagi"),
            MatchPairItem("u98_s5_p2_m10_3", "隐患", "yǐnhuàn", "potensi bahaya"),
            MatchPairItem("u98_s5_p2_m10_4", "事故", "shìgù", "kecelakaan / insiden")
        )
    )
)
