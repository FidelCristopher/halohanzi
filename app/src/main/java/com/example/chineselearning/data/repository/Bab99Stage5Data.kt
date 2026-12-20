package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage5Part1Exercises = listOf(
    Exercise(
        id = "u99_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月份",
        targetPinyin = "yuèfèn",
        targetTranslation = "bulan",
        correctAnswer = "bulan",
        audioToSpeak = "月份",
        pictureOptions = listOf(
            PictureOption("u99_s5_p1_opt1_1", "bulan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u99_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u99_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u99_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u99_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan tren ekonomi menganalisis perubahan data konsumsi pada setiap bulan tahun ini.",
        targetHanzi = "趋势 报告 分析 了 今年 各个 月份 的 消费 增长 。",
        targetPinyin = "Qūshì bàogào fēnxī le jīnnián gègè yuèfèn de xiāofèi zēngzhǎng .",
        wordChips = listOf("趋势:Qūshì", "报告:bàogào", "分析:fēnxī", "了:le", "今年:jīnnián", "各个:gègè", "月份:yuèfèn", "的:de", "消费:xiāofèi", "增长:zēngzhǎng", "。:."),
        correctAnswer = "趋势,报告,分析,了,今年,各个,月份,的,消费,增长,。",
        audioToSpeak = "趋势报告分析了今年各个月份的消费增长。"
    ),

    Exercise(
        id = "u99_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s5_p1_m3_1", "月份", "yuèfèn", "bulan (kalender)"),
            MatchPairItem("u99_s5_p1_m3_2", "再次", "zàicì", "sekali lagi"),
            MatchPairItem("u99_s5_p1_m3_3", "增长", "zēngzhǎng", "pertumbuhan"),
            MatchPairItem("u99_s5_p1_m3_4", "突破", "tūpò", "terobosan")
        )
    ),

    Exercise(
        id = "u99_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan",
        sentenceWithBlank = "月份 (________)",
        targetHanzi = "月份",
        targetPinyin = "yuèfèn",
        correctAnswer = "yuefen",
        keyboardKeys = listOf("y", "u", "e", "f", "n", "a", "i", "o", "g", "b", "d", "s"),
        audioToSpeak = "月份"
    ),

    Exercise(
        id = "u99_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini tim riset berhasil mencetak terobosan teknologi energi bersih sekali lagi.",
        targetHanzi = "科研 团队 在 清洁 能源 领域 再次 实现 重大 突破 。",
        targetPinyin = "Kēyán tuánduì zài qīngjié néngyuán lǐngyù zàicì shíxiàn zhòngdà tūpò .",
        wordChips = listOf("科研:Kēyán", "团队:tuánduì", "在:zài", "清洁:qīngjié", "能源:néngyuán", "领域:lǐngyù", "再次:zàicì", "实现:shíxiàn", "重大:zhòngdà", "突破:tūpò", "。:."),
        correctAnswer = "科研,团队,在,清洁,能源,领域,再次,实现,重大,突破,。",
        illustrationRes = 0,
        audioToSpeak = "科研团队在清洁能源领域再次实现重大突破。"
    ),

    Exercise(
        id = "u99_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不同 月份 的 旅游 热门 目的地 也 在 不断 变化 。",
        targetPinyin = "Bùtóng yuèfèn de lǚyóu rèmén mùdìdì yě zài búduàn biànhuà .",
        targetTranslation = "Destinasi wisata populer di berbagai bulan juga terus mengalami perubahan.",
        correctAnswer = "Bùtóng yuèfèn de lǚyóu rèmén mùdìdì yě zài búduàn biànhuà .\n不同 月份 的 旅游 热门 目的地 也 在 不断 变化 。",
        options = listOf(
            "Bùtóng yuèfèn de lǚyóu rèmén mùdìdì yě zài búduàn biànhuà .\n不同 月份 的 旅游 热门 目的地 也 在 不断 变化 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "不同月份的旅游热门目的地也在不断变化。"
    ),

    Exercise(
        id = "u99_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再次",
        targetPinyin = "zàicì",
        targetTranslation = "sekali lagi",
        correctAnswer = "sekali lagi",
        audioToSpeak = "再次",
        pictureOptions = listOf(
            PictureOption("u99_s5_p1_opt7_1", "sekali lagi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u99_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u99_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u99_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u99_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekali lagi",
        sentenceWithBlank = "再次 (________)",
        targetHanzi = "再次",
        targetPinyin = "zàicì",
        correctAnswer = "zaici",
        keyboardKeys = listOf("z", "a", "i", "c", "e", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "再次"
    ),

    Exercise(
        id = "u99_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sistem layanan kota pintar diperbarui sekali lagi agar semakin memudahkan warga.",
        targetHanzi = "智慧 政务 平台 再次 升级 ， 让 办事 更加 便捷 。",
        targetPinyin = "Zhìhuì zhèngwù píngtái zàicì shēngjí , ràng bànshì gèngjiā biànjié .",
        wordChips = listOf("智慧:Zhìhuì", "政务:zhèngwù", "平台:píngtái", "再次:zàicì", "升级:shēngjí", "，:,", "让:ràng", "办事:bànshì", "更加:gèngjiā", "便捷:biànjié", "。:."),
        correctAnswer = "智慧,政务,平台,再次,升级,，,让,办事,更加,便捷,。",
        audioToSpeak = "智慧政务平台再次升级，让办事更加便捷。"
    ),

    Exercise(
        id = "u99_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s5_p1_m10_1", "月份", "yuèfèn", "nama bulan"),
            MatchPairItem("u99_s5_p1_m10_2", "再次", "zàicì", "kembali lagi"),
            MatchPairItem("u99_s5_p1_m10_3", "升级", "shēngjí", "pembaruan / upgrade"),
            MatchPairItem("u99_s5_p1_m10_4", "平台", "píngtái", "platform")
        )
    )
)

val bab99Stage5Part2Exercises = listOf(
    Exercise(
        id = "u99_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之后",
        targetPinyin = "zhīhòu",
        targetTranslation = "setelah itu",
        correctAnswer = "setelah itu",
        audioToSpeak = "之后",
        pictureOptions = listOf(
            PictureOption("u99_s5_p2_opt1_1", "setelah itu", "", R.drawable.art_time_clock, true),
            PictureOption("u99_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u99_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u99_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u99_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah jaringan 5G diterapkan secara luas, layanan telemedis berkembang sangat pesat.",
        targetHanzi = "新 网络 建成 之后 ， 远程 医疗 服务 迅速 发展 。",
        targetPinyin = "Xīn wǎngluò jiànchéng zhīhòu , yuǎnchéng yīliáo fúwù xùnsù fāzhǎn .",
        wordChips = listOf("新:Xīn", "网络:wǎngluò", "建成:jiànchéng", "之后:zhīhòu", "，:,", "远程:yuǎnchéng", "医疗:yīliáo", "服务:fúwù", "迅速:xùnsù", "发展:fāzhǎn", "。:."),
        correctAnswer = "新,网络,建成,之后,，,远程,医疗,服务,迅速,发展,。",
        audioToSpeak = "新网络建成之后，远程医疗服务迅速发展。"
    ),

    Exercise(
        id = "u99_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s5_p2_m3_1", "之后", "zhīhòu", "setelah itu"),
            MatchPairItem("u99_s5_p2_m3_2", "转", "zhuǎn", "beralih / bergeser"),
            MatchPairItem("u99_s5_p2_m3_3", "转变", "zhuǎnbiàn", "bertransformasi"),
            MatchPairItem("u99_s5_p2_m3_4", "远程", "yuǎnchéng", "jarak jauh")
        )
    ),

    Exercise(
        id = "u99_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah itu",
        sentenceWithBlank = "之后 (________)",
        targetHanzi = "之后",
        targetPinyin = "zhīhòu",
        correctAnswer = "zhihou",
        keyboardKeys = listOf("z", "h", "i", "o", "u", "a", "e", "n", "g", "b", "d", "s"),
        audioToSpeak = "之后"
    ),

    Exercise(
        id = "u99_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak perusahaan tradisional beralih dari produksi manual menjadi manufaktur cerdas.",
        targetHanzi = "许多 传统 工厂 正 从 手工 生产 转 向 智能 制造 。",
        targetPinyin = "Xǔduō chuántǒng gōngchǎng zhèng cóng shǒugōng shēngchǎn zhuǎn xiàng zhìnéng zhìzào .",
        wordChips = listOf("许多:Xǔduō", "传统:chuántǒng", "工厂:gōngchǎng", "正:zhèng", "从:cóng", "手工:shǒugōng", "生产:shēngchǎn", "转:zhuǎn", "向:xiàng", "智能:zhìnéng", "制造:zhìzào", "。:."),
        correctAnswer = "许多,传统,工厂,正,从,手工,生产,转,向,智能,制造,。",
        illustrationRes = 0,
        audioToSpeak = "许多传统工厂正从手工生产转向智能制造。"
    ),

    Exercise(
        id = "u99_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 十年 发展 之后 ， 小 渔村 变成 了 现代 都市 。",
        targetPinyin = "Jīngguò shínián fāzhǎn zhīhòu , xiǎo yúcūn biànchéng le xiàndài dūshì .",
        targetTranslation = "Setelah sepuluh tahun pembangunan, desa nelayan kecil itu berubah menjadi kota modern.",
        correctAnswer = "Jīngguò shínián fāzhǎn zhīhòu , xiǎo yúcūn biànchéng le xiàndài dūshì .\n经过 十年 发展 之后 ， 小 渔村 变成 了 现代 都市 。",
        options = listOf(
            "Jīngguò shínián fāzhǎn zhīhòu , xiǎo yúcūn biànchéng le xiàndài dūshì .\n经过 十年 发展 之后 ， 小 渔村 变成 了 现代 都市 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "经过十年发展之后，小渔村变成了现代都市。"
    ),

    Exercise(
        id = "u99_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转",
        targetPinyin = "zhuǎn",
        targetTranslation = "beralih / bergeser",
        correctAnswer = "beralih / bergeser",
        audioToSpeak = "转",
        pictureOptions = listOf(
            PictureOption("u99_s5_p2_opt7_1", "beralih / bergeser", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u99_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u99_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u99_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u99_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beralih / bergeser",
        sentenceWithBlank = "转 (________)",
        targetHanzi = "转",
        targetPinyin = "zhuǎn",
        correctAnswer = "zhuan",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "g", "b", "d", "s"),
        audioToSpeak = "转"
    ),

    Exercise(
        id = "u99_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ekonomi global secara bertahap beralih dari pertumbuhan cepat menjadi pembangunan berkualitas tinggi.",
        targetHanzi = "经济 发展 正 从 高速 增长 转 变为 高质量 发展 。",
        targetPinyin = "Jīngjì fāzhǎn zhèng cóng gāosù zēngzhǎng zhuǎn biànwéi gāozhìliàng fāzhǎn .",
        wordChips = listOf("经济:Jīngjì", "发展:fāzhǎn", "正:zhèng", "从:cóng", "高速:gāosù", "增长:zēngzhǎng", "转:zhuǎn", "变为:biànwéi", "高质量:gāozhìliàng", "发展:fāzhǎn", "。:."),
        correctAnswer = "经济,发展,正,从,高速,增长,转,变为,高质量,发展,。",
        audioToSpeak = "经济发展正从高速增长转变为高质量发展。"
    ),

    Exercise(
        id = "u99_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s5_p2_m10_1", "之后", "zhīhòu", "sesudahnya"),
            MatchPairItem("u99_s5_p2_m10_2", "转", "zhuǎn", "berubah arah"),
            MatchPairItem("u99_s5_p2_m10_3", "制造", "zhìzào", "manufaktur"),
            MatchPairItem("u99_s5_p2_m10_4", "都市", "dūshì", "kota metropolitan")
        )
    )
)
