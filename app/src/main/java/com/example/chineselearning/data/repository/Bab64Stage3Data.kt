package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 64: Keterampilan, Bakat & Pertumbuhan Diri - STAGE 3
// =========================================================================

val bab64Stage3Part1Exercises = listOf(
    Exercise(
        id = "u64_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目标",
        targetPinyin = "mùbiāo",
        targetTranslation = "target / sasaran",
        correctAnswer = "target / sasaran",
        audioToSpeak = "目标",
        pictureOptions = listOf(
            PictureOption("u64_s3_p1_opt1_1", "target / sasaran", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u64_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u64_s3_p1_opt1_3", "gelas", "", R.drawable.art_food_cup, false),
            PictureOption("u64_s3_p1_opt1_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u64_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menetapkan target belajar yang jelas membuat langkah lebih terarah.",
        targetHanzi = "定好 明确 的 学习 目标 让 行动 更 有 方向",
        targetPinyin = "Dìnghǎo míngquè de xuéxí mùbiāo ràng xíngdòng gèng yǒu fāngxiàng",
        wordChips = listOf("定好:Dìnghǎo", "明确:míngquè", "的:de", "学习:xuéxí", "目标:mùbiāo", "让:ràng", "行动:xíngdòng", "更:gèng", "有:yǒu", "方向:fāngxiàng"),
        correctAnswer = "定好,明确,的,学习,目标,让,行动,更,有,方向",
        audioToSpeak = "定好明确的学习目标让行动更有方向。"
    ),

    Exercise(
        id = "u64_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s3_p1_m3_1", "目标", "mùbiāo", "target / sasaran"),
            MatchPairItem("u64_s3_p1_m3_2", "能够", "nénggòu", "mampu / dapat"),
            MatchPairItem("u64_s3_p1_m3_3", "明确", "míngquè", "jelas / tegas"),
            MatchPairItem("u64_s3_p1_m3_4", "独立", "dúlì", "mandiri")
        )
    ),

    Exercise(
        id = "u64_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "target / sasaran",
        sentenceWithBlank = "目标 (________)",
        targetHanzi = "目标",
        targetPinyin = "mùbiāo",
        correctAnswer = "mubiao",
        keyboardKeys = listOf("m", "u", "b", "i", "a", "o", "e", "d", "g", "h", "j", "l"),
        audioToSpeak = "目标"
    ),

    Exercise(
        id = "u64_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya percaya kamu mampu menyelesaikan tugas sulit ini.",
        targetHanzi = "我 相信 你 能够 独立 完成 这项 困难 任务",
        targetPinyin = "Wǒ xiāngxìn nǐ nénggòu dúlì wánchéng zhèxiàng kùnnan rènwu",
        wordChips = listOf("我:Wǒ", "相信:xiāngxìn", "你:nǐ", "能够:nénggòu", "独立:dúlì", "完成:wánchéng", "这项:zhèxiàng", "困难:kùnnan", "任务:rènwu"),
        correctAnswer = "我,相信,你,能够,独立,完成,这项,困难,任务",
        illustrationRes = 0,
        audioToSpeak = "我相信你能够独立完成这项困难任务。"
    ),

    Exercise(
        id = "u64_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 今年 的 目标 是 顺利 通过 四级 考试 。",
        targetPinyin = "Wǒmen jīnnián de mùbiāo shì shùnlì tōngguò sìjí kǎoshì .",
        targetTranslation = "Target kami tahun ini adalah lulus ujian HSK 4.",
        correctAnswer = "Wǒmen jīnnián de mùbiāo shì shùnlì tōngguò sìjí kǎoshì .\n我们 今年 的 目标 是 顺利 通过 四级 考试 。",
        options = listOf(
            "Wǒmen jīnnián de mùbiāo shì shùnlì tōngguò sìjí kǎoshì .\n我们 今年 的 目标 是 顺利 通过 四级 考试 。",
            "Wǒmen zhōumò de jìhuà shì yìqǐ cānguān lìshǐ gōngyuán .\n我们 周末 的 计划 是 一起 参观 历史 公园 。",
            "Wǒmen jīnwǎn de wǎncān shì měiwèi jiǎozi hé rèchá .\n我们 今晚 的 晚餐 是 美味 饺子 和 热茶 。"
        ),
        audioToSpeak = "我们今年的目标是顺利通过四级考试。"
    ),

    Exercise(
        id = "u64_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能够",
        targetPinyin = "nénggòu",
        targetTranslation = "mampu / dapat",
        correctAnswer = "mampu / dapat",
        audioToSpeak = "能够",
        pictureOptions = listOf(
            PictureOption("u64_s3_p1_opt7_1", "mampu / dapat", "", R.drawable.art_med_healthy, true),
            PictureOption("u64_s3_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u64_s3_p1_opt7_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u64_s3_p1_opt7_4", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u64_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mampu / dapat",
        sentenceWithBlank = "能够 (________)",
        targetHanzi = "能够",
        targetPinyin = "nénggòu",
        correctAnswer = "nenggou",
        keyboardKeys = listOf("n", "e", "g", "o", "u", "a", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "能够"
    ),

    Exercise(
        id = "u64_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga kamu mampu segera beradaptasi dengan lingkungan baru.",
        targetHanzi = "希望 你 能够 尽快 适应 新 的 校园 环境",
        targetPinyin = "Xīwàng nǐ nénggòu jǐnkuài shìyìng xīn de xiàoyuán huánjìng",
        wordChips = listOf("希望:Xīwàng", "你:nǐ", "能够:nénggòu", "尽快:jǐnkuài", "适应:shìyìng", "新:xīn", "的:de", "校园:xiàoyuán", "环境:huánjìng"),
        correctAnswer = "希望,你,能够,尽快,适应,新,的,校园,环境",
        audioToSpeak = "希望你能够尽快适应新的校园环境。"
    ),

    Exercise(
        id = "u64_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s3_p1_m10_1", "目标", "mùbiāo", "target / sasaran"),
            MatchPairItem("u64_s3_p1_m10_2", "能够", "nénggòu", "mampu / dapat"),
            MatchPairItem("u64_s3_p1_m10_3", "适应", "shìyìng", "beradaptasi"),
            MatchPairItem("u64_s3_p1_m10_4", "任务", "rènwu", "tugas")
        )
    )
)

val bab64Stage3Part2Exercises = listOf(
    Exercise(
        id = "u64_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能力",
        targetPinyin = "nénglì",
        targetTranslation = "kemampuan / kapabilitas",
        correctAnswer = "kemampuan / kapabilitas",
        audioToSpeak = "能力",
        pictureOptions = listOf(
            PictureOption("u64_s3_p2_opt1_1", "kemampuan / kapabilitas", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u64_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u64_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u64_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u64_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memiliki kemampuan pemecahan masalah yang sangat kuat.",
        targetHanzi = "她 具备 很强 的 解决 问题 的 能力",
        targetPinyin = "Tā jùbèi hěnqiáng de jiějué wèntí de nénglì",
        wordChips = listOf("她:Tā", "具备:jùbèi", "很强:hěnqiáng", "的:de", "解决:jiějué", "问题:wèntí", "的:de", "能力:nénglì"),
        correctAnswer = "她,具备,很强,的,解决,问题,的,能力",
        audioToSpeak = "她具备很强的解决问题的能力。"
    ),

    Exercise(
        id = "u64_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s3_p2_m3_1", "能力", "nénglì", "kemampuan"),
            MatchPairItem("u64_s3_p2_m3_2", "巧", "qiǎo", "terampil / kebetulan"),
            MatchPairItem("u64_s3_p2_m3_3", "解决", "jiějué", "memecahkan"),
            MatchPairItem("u64_s3_p2_m3_4", "手巧", "shǒuqiǎo", "tangan terampil")
        )
    ),

    Exercise(
        id = "u64_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemampuan / kapabilitas",
        sentenceWithBlank = "能力 (________)",
        targetHanzi = "能力",
        targetPinyin = "nénglì",
        correctAnswer = "nengli",
        keyboardKeys = listOf("n", "e", "g", "l", "i", "a", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "能力"
    ),

    Exercise(
        id = "u64_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungguh kebetulan kita berdua bertemu di stasiun kereta.",
        targetHanzi = "真 巧 我们 俩 竟然 在 火车站 遇见 了",
        targetPinyin = "Zhēn qiǎo wǒmen liǎ jìngrán zài huǒchēzhàn yùjiàn le",
        wordChips = listOf("真:Zhēn", "巧:qiǎo", "我们:wǒmen", "俩:liǎ", "竟然:jìngrán", "在:zài", "火车站:huǒchēzhàn", "遇见:yùjiàn", "了:le"),
        correctAnswer = "真,巧,我们,俩,竟然,在,火车站,遇见,了",
        illustrationRes = 0,
        audioToSpeak = "真巧，我们俩竟然在火车站遇见了。"
    ),

    Exercise(
        id = "u64_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 的 手 真 巧 能 剪出 漂亮 的 窗花 。",
        targetPinyin = "Nǎinai de shǒu zhēn qiǎo néng jiǎnchū piàoliang de chuānghuā .",
        targetTranslation = "Tangan nenek sangat terampil membuat kerajinan kertas tradisional.",
        correctAnswer = "Nǎinai de shǒu zhēn qiǎo néng jiǎnchū piàoliang de chuānghuā .\n奶奶 的 手 真 巧 能 剪出 漂亮 的 窗花 。",
        options = listOf(
            "Nǎinai de shǒu zhēn qiǎo néng jiǎnchū piàoliang de chuānghuā .\n奶奶 的 手 真 巧 能 剪出 漂亮 的 窗花 。",
            "Yéye de shū zhēn duō dōu bǎizài kètīng de shūjià .\n爷爷 的 书 真 多 都 摆在 客厅 的 书架 。",
            "Dìdi de qiú zhēn xīn jiù fàngzài yángtái de jiǎoluò .\n弟弟 的 球 真 新 就 放在 阳台 的 角落 。"
        ),
        audioToSpeak = "奶奶的手真巧，能剪出漂亮的窗花。"
    ),

    Exercise(
        id = "u64_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巧",
        targetPinyin = "qiǎo",
        targetTranslation = "terampil / kebetulan",
        correctAnswer = "terampil / kebetulan",
        audioToSpeak = "巧",
        pictureOptions = listOf(
            PictureOption("u64_s3_p2_opt7_1", "terampil / kebetulan", "", R.drawable.art_two_friends, true),
            PictureOption("u64_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u64_s3_p2_opt7_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u64_s3_p2_opt7_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u64_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terampil / kebetulan",
        sentenceWithBlank = "巧 (________)",
        targetHanzi = "巧",
        targetPinyin = "qiǎo",
        correctAnswer = "qiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "巧"
    ),

    Exercise(
        id = "u64_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berpartisipasi dalam kegiatan sosial dapat melatih kemampuan komunikasi.",
        targetHanzi = "参加 社会 活动 能 锻炼 沟通 能力",
        targetPinyin = "Cānjiā shèhuì huódòng néng duànliàn gōutōng nénglì",
        wordChips = listOf("参加:Cānjiā", "社会:shèhuì", "活动:huódòng", "能:néng", "锻炼:duànliàn", "沟通:gōutōng", "能力:nénglì"),
        correctAnswer = "参加,社会,活动,能,锻炼,沟通,能力",
        audioToSpeak = "参加社会活动能锻炼沟通能力。"
    ),

    Exercise(
        id = "u64_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s3_p2_m10_1", "目标", "mùbiāo", "target / sasaran"),
            MatchPairItem("u64_s3_p2_m10_2", "能够", "nénggòu", "mampu / dapat"),
            MatchPairItem("u64_s3_p2_m10_3", "能力", "nénglì", "kemampuan"),
            MatchPairItem("u64_s3_p2_m10_4", "巧", "qiǎo", "terampil / kebetulan")
        )
    )
)
