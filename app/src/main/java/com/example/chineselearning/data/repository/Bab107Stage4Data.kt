package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 107 (NEW HSK 5) - STAGE 4: Sukacita, Optimisme & Kehangatan Hati
// =========================================================================

val bab107Stage4Part1Exercises = listOf(
    Exercise(
        id = "u107_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情景",
        targetPinyin = "qíngjǐng",
        targetTranslation = "adegan / situasi",
        correctAnswer = "adegan / situasi",
        audioToSpeak = "情景",
        pictureOptions = listOf(
            PictureOption("u107_s4_p1_o1_1", "adegan / situasi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u107_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u107_s4_p1_o1_3", "air putih", "", R.drawable.art_food_water, false),
            PictureOption("u107_s4_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u107_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya masih ingat jelas adegan pertemuan pertama kami.",
        targetHanzi = "我 至今 记得 我们 初次 见面 的 情景",
        targetPinyin = "Wǒ zhìjīn jìde wǒmen chūcì jiànmiàn de qíngjǐng",
        wordChips = listOf("我:Wǒ", "至今:zhìjīn", "记得:jìde", "我们:wǒmen", "初次:chūcì", "见面:jiànmiàn", "的:de", "情景:qíngjǐng"),
        correctAnswer = "我,至今,记得,我们,初次,见面,的,情景",
        audioToSpeak = "我至今记得我们初次见面的情景。"
    ),

    Exercise(
        id = "u107_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s4_p1_m1_1", "情景", "qíngjǐng", "adegan / situasi"),
            MatchPairItem("u107_s4_p1_m1_2", "热量", "rèliàng", "panas / kalori"),
            MatchPairItem("u107_s4_p1_m1_3", "初次", "chūcì", "pertama kali"),
            MatchPairItem("u107_s4_p1_m1_4", "消耗", "xiāohào", "membakar / konsumsi")
        )
    ),

    Exercise(
        id = "u107_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adegan / situasi",
        sentenceWithBlank = "情景 (________)",
        targetHanzi = "情景",
        targetPinyin = "qíngjǐng",
        correctAnswer = "qingjing",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "情景"
    ),

    Exercise(
        id = "u107_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berlari setiap hari membantu tubuh membakar kalori berlebih.",
        targetHanzi = "每天 跑步 能 帮助 身体 消耗 多余 热量",
        targetPinyin = "Měitiān pǎobù néng bāngzhù shēntǐ xiāohào duōyú rèliàng",
        wordChips = listOf("每天:Měitiān", "跑步:pǎobù", "能:néng", "帮助:bāngzhù", "身体:shēntǐ", "消耗:xiāohào", "多余:duōyú", "热量:rèliàng"),
        correctAnswer = "每天,跑步,能,帮助,身体,消耗,多余,热量",
        illustrationRes = 0,
        audioToSpeak = "每天跑步能帮助身体消耗多余的热量。"
    ),

    Exercise(
        id = "u107_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新鲜 蔬菜 水果 热量 很 低 很 健康",
        targetPinyin = "Xīnxiān shūcài shuǐguǒ rèliàng hěn dī hěn jiànkāng",
        targetTranslation = "Buah dan sayur segar memiliki kalori rendah dan menyehatkan.",
        correctAnswer = "Xīnxiān shūcài shuǐguǒ rèliàng hěn dī hěn jiànkāng\n新鲜 蔬菜 水果 热量 很 低 很 健康",
        options = listOf(
            "Xīnxiān shūcài shuǐguǒ rèliàng hěn dī hěn jiànkāng\n新鲜 蔬菜 水果 热量 很 低 很 健康",
            "Míngtiān zǎoshang huǒchē zhǔnshí cóng Běijīng chūfā\n明天 早上 火车 准时 从 北京 出发",
            "Jiàoshì lǐmiàn de chuānghu yǐjīng quánbù dǎkāi\n教室 里面 的 窗户 已经 全部 打开"
        ),
        audioToSpeak = "新鲜蔬菜水果热量很低，很健康。"
    ),

    Exercise(
        id = "u107_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热量",
        targetPinyin = "rèliàng",
        targetTranslation = "energi panas / kalori",
        correctAnswer = "energi panas / kalori",
        audioToSpeak = "热量",
        pictureOptions = listOf(
            PictureOption("u107_s4_p1_o7_1", "energi panas / kalori", "", R.drawable.art_weather_hot, true),
            PictureOption("u107_s4_p1_o7_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u107_s4_p1_o7_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u107_s4_p1_o7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u107_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panas / kalori",
        sentenceWithBlank = "热量 (________)",
        targetHanzi = "热量",
        targetPinyin = "rèliàng",
        correctAnswer = "reliang",
        keyboardKeys = listOf("r", "e", "l", "i", "a", "n", "g", "o", "u", "b", "d", "h"),
        audioToSpeak = "热量"
    ),

    Exercise(
        id = "u107_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adegan perayaan kelulusan itu membuat semua orang terharu.",
        targetHanzi = "毕业 典礼 上 热闹 的 情景 令人 感动",
        targetPinyin = "Bìyè diǎnlǐ shang rènao de qíngjǐng lìngrén gǎndòng",
        wordChips = listOf("毕业:Bìyè", "典礼:diǎnlǐ", "上:shang", "热闹:rènao", "的:de", "情景:qíngjǐng", "令人:lìngrén", "感动:gǎndòng"),
        correctAnswer = "毕业,典礼,上,热闹,的,情景,令人,感动",
        audioToSpeak = "毕业典礼上热闹的情景令人感动。"
    ),

    Exercise(
        id = "u107_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s4_p1_m2_1", "情景", "qíngjǐng", "suasana adegan"),
            MatchPairItem("u107_s4_p1_m2_2", "热量", "rèliàng", "kalori / panas"),
            MatchPairItem("u107_s4_p1_m2_3", "感动", "gǎndòng", "terharu"),
            MatchPairItem("u107_s4_p1_m2_4", "健康", "jiànkāng", "sehat")
        )
    )
)

val bab107Stage4Part2Exercises = listOf(
    Exercise(
        id = "u107_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热烈",
        targetPinyin = "rèliè",
        targetTranslation = "meriah / antusias",
        correctAnswer = "meriah / antusias",
        audioToSpeak = "热烈",
        pictureOptions = listOf(
            PictureOption("u107_s4_p2_o1_1", "meriah / antusias", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u107_s4_p2_o1_2", "cuaca dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u107_s4_p2_o1_3", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u107_s4_p2_o1_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u107_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penonton memberikan tepuk tangan meriah setelah pertunjukan selesai.",
        targetHanzi = "演出 结束 后 观众 报以 热烈 掌声",
        targetPinyin = "Yǎnchū jiéshù hòu guānzhòng bàoyǐ rèliè zhǎngshēng",
        wordChips = listOf("演出:Yǎnchū", "结束:jiéshù", "后:hòu", "观众:guānzhòng", "报以:bàoyǐ", "热烈:rèliè", "掌声:zhǎngshēng"),
        correctAnswer = "演出,结束,后,观众,报以,热烈,掌声",
        audioToSpeak = "演出结束后，观众报以热烈的掌声。"
    ),

    Exercise(
        id = "u107_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s4_p2_m1_1", "热烈", "rèliè", "meriah / antusias"),
            MatchPairItem("u107_s4_p2_m1_2", "热心", "rèxīn", "ramah / suka menolong"),
            MatchPairItem("u107_s4_p2_m1_3", "掌声", "zhǎngshēng", "tepuk tangan"),
            MatchPairItem("u107_s4_p2_m1_4", "邻居", "línjū", "tetangga")
        )
    ),

    Exercise(
        id = "u107_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meriah / antusias",
        sentenceWithBlank = "热烈 (________)",
        targetHanzi = "热烈",
        targetPinyin = "rèliè",
        correctAnswer = "relie",
        keyboardKeys = listOf("r", "e", "l", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "热烈"
    ),

    Exercise(
        id = "u107_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tetangga baru kami sangat ramah dan senang membantu.",
        targetHanzi = "我们 的 新 邻居 非常 热心 助人",
        targetPinyin = "Wǒmen de xīn línjū fēicháng rèxīn zhùrén",
        wordChips = listOf("我们:Wǒmen", "的:de", "新:xīn", "邻居:línjū", "非常:fēicháng", "热心:rèxīn", "助人:zhùrén"),
        correctAnswer = "我们,的,新,邻居,非常,热心,助人",
        illustrationRes = 0,
        audioToSpeak = "我们的新邻居非常热心助人。"
    ),

    Exercise(
        id = "u107_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "非常 感谢 大家 一直 以来 的 热心 帮助",
        targetPinyin = "Fēicháng gǎnxiè dàjiā yìzhí yǐlái de rèxīn bāngzhù",
        targetTranslation = "Terima kasih atas bantuan tulus dan keramahan kalian semua.",
        correctAnswer = "Fēicháng gǎnxiè dàjiā yìzhí yǐlái de rèxīn bāngzhù\n非常 感谢 大家 一直 以来 的 热心 帮助",
        options = listOf(
            "Fēicháng gǎnxiè dàjiā yìzhí yǐlái de rèxīn bāngzhù\n非常 感谢 大家 一直 以来 的 热心 帮助",
            "Jīntiān xiàwǔ túshūguǎn jiāng tíqián liǎng xiǎoshí guānmén\n今天 下午 图书馆 将 提前 两 小时 关门",
            "Zhège zhōumò wǒmen yìqǐ qù hǎibiān sànbù ba\n这个 周末 我们 一起 去 海边 散步 吧"
        ),
        audioToSpeak = "非常感谢大家一直以来的热心帮助。"
    ),

    Exercise(
        id = "u107_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热心",
        targetPinyin = "rèxīn",
        targetTranslation = "ramah / peduli",
        correctAnswer = "ramah / peduli",
        audioToSpeak = "热心",
        pictureOptions = listOf(
            PictureOption("u107_s4_p2_o7_1", "ramah / peduli", "", R.drawable.art_rel_care, true),
            PictureOption("u107_s4_p2_o7_2", "ujian sekolah", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u107_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u107_s4_p2_o7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u107_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah / suka menolong",
        sentenceWithBlank = "热心 (________)",
        targetHanzi = "热心",
        targetPinyin = "rèxīn",
        correctAnswer = "rexin",
        keyboardKeys = listOf("r", "e", "x", "i", "n", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "热心"
    ),

    Exercise(
        id = "u107_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua peserta berdiskusi dengan sangat antusias di kelas.",
        targetHanzi = "同学们 在 课堂 上 展开 了 热烈 讨论",
        targetPinyin = "Tóngxuémen zài kètáng shang zhǎnkāi le rèliè tǎolùn",
        wordChips = listOf("同学们:Tóngxuémen", "在:zài", "课堂:kètáng", "上:shang", "展开:zhǎnkāi", "了:le", "热烈:rèliè", "讨论:tǎolùn"),
        correctAnswer = "同学们,在,课堂,上,展开,了,热烈,讨论",
        audioToSpeak = "同学们在课堂上展开了热烈讨论。"
    ),

    Exercise(
        id = "u107_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s4_p2_m2_1", "情景", "qíngjǐng", "adegan"),
            MatchPairItem("u107_s4_p2_m2_2", "热量", "rèliàng", "kalori / panas"),
            MatchPairItem("u107_s4_p2_m2_3", "热烈", "rèliè", "meriah antusias"),
            MatchPairItem("u107_s4_p2_m2_4", "热心", "rèxīn", "suka menolong")
        )
    )
)
