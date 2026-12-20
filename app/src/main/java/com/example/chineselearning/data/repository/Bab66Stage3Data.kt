package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 66: Rekrutmen, Wawancara & Awal Karier - STAGE 3
// =========================================================================

val bab66Stage3Part1Exercises = listOf(
    Exercise(
        id = "u66_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寄",
        targetPinyin = "jì",
        targetTranslation = "mengirim (pos/paket)",
        correctAnswer = "mengirim (pos/paket)",
        audioToSpeak = "寄",
        pictureOptions = listOf(
            PictureOption("u66_s3_p1_opt1_1", "mengirim (pos/paket)", "", R.drawable.art_cloth_bag, true),
            PictureOption("u66_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u66_s3_p1_opt1_3", "gelas", "", R.drawable.art_food_cup, false),
            PictureOption("u66_s3_p1_opt1_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u66_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya pergi ke kantor pos mengirim berkas lamaran ke perusahaan.",
        targetHanzi = "我 去 邮局 给 公司 寄 了 一份 简历",
        targetPinyin = "Wǒ qù yóujú gěi gōngsī jì le yífèn jiǎnlì",
        wordChips = listOf("我:Wǒ", "去:qù", "邮局:yóujú", "给:gěi", "公司:gōngsī", "寄:jì", "了:le", "一份:yífèn", "简历:jiǎnlì"),
        correctAnswer = "我,去,邮局,给,公司,寄,了,一份,简历",
        audioToSpeak = "我去邮局给公司寄了一份简历。"
    ),

    Exercise(
        id = "u66_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s3_p1_m3_1", "寄", "jì", "mengirim pos / paket"),
            MatchPairItem("u66_s3_p1_m3_2", "面试", "miànshì", "wawancara"),
            MatchPairItem("u66_s3_p1_m3_3", "简历", "jiǎnlì", "daftar riwayat hidup"),
            MatchPairItem("u66_s3_p1_m3_4", "通知", "tōngzhī", "pemberitahuan")
        )
    ),

    Exercise(
        id = "u66_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim (pos/paket)",
        sentenceWithBlank = "寄 (________)",
        targetHanzi = "寄",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "寄"
    ),

    Exercise(
        id = "u66_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi saya akan mengikuti wawancara di perusahaan teknologi.",
        targetHanzi = "明天 上午 我 要 去 科技 公司 参加 面试",
        targetPinyin = "Míngtiān shàngwǔ wǒ yào qù kējì gōngsī cānjiā miànshì",
        wordChips = listOf("明天:Míngtiān", "上午:shàngwǔ", "我:wǒ", "要:yào", "去:qù", "科技:kējì", "公司:gōngsī", "参加:cānjiā", "面试:miànshì"),
        correctAnswer = "明天,上午,我,要,去,科技,公司,参加,面试",
        illustrationRes = 0,
        audioToSpeak = "明天上午我要去科技公司参加面试。"
    ),

    Exercise(
        id = "u66_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 面试 非常 顺利 ， 面试官 很 满意 。",
        targetPinyin = "Jīntiān de miànshì fēicháng shùnlì , miànshìguān hěn mǎnyì .",
        targetTranslation = "Wawancara hari ini berjalan lancar dan pewawancara sangat puas.",
        correctAnswer = "Jīntiān de miànshì fēicháng shùnlì , miànshìguān hěn mǎnyì .\n今天 的 面试 非常 顺利 ， 面试官 很 满意 。",
        options = listOf(
            "Jīntiān de miànshì fēicháng shùnlì , miànshìguān hěn mǎnyì .\n今天 的 面试 非常 顺利 ， 面试官 很 满意 。",
            "Jīntiān de tiānqì fēicháng qínglǎng , gōngyuánli hěn rènao .\n今天 的 天气 非常 晴朗 ， 公园里 很 热闹 。",
            "Jīntiān de wǔcān fēicháng fēngshèng , tóngxuémen hěn kāixīn .\n今天 的 午餐 非常 丰盛 ， 同学们 很 开心 。"
        ),
        audioToSpeak = "今天的面试非常顺利，面试官很满意。"
    ),

    Exercise(
        id = "u66_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面试",
        targetPinyin = "miànshì",
        targetTranslation = "wawancara",
        correctAnswer = "wawancara",
        audioToSpeak = "面试",
        pictureOptions = listOf(
            PictureOption("u66_s3_p1_opt7_1", "wawancara", "", R.drawable.art_work_office, true),
            PictureOption("u66_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u66_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u66_s3_p1_opt7_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u66_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wawancara",
        sentenceWithBlank = "面试 (________)",
        targetHanzi = "面试",
        targetPinyin = "miànshì",
        correctAnswer = "mianshi",
        keyboardKeys = listOf("m", "i", "a", "n", "s", "h", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "面试"
    ),

    Exercise(
        id = "u66_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu mengirim sebuah paket oleh-oleh dari kampung halaman.",
        targetHanzi = "妈妈 从 家乡 给 我 寄 来 一箱 特产",
        targetPinyin = "Māma cóng jiāxiāng gěi wǒ jì lái yìxiāng tèchǎn",
        wordChips = listOf("妈妈:Māma", "从:cóng", "家乡:jiāxiāng", "给:gěi", "我:wǒ", "寄:jì", "来:lái", "一箱:yìxiāng", "特产:tèchǎn"),
        correctAnswer = "妈妈,从,家乡,给,我,寄,来,一箱,特产",
        audioToSpeak = "妈妈从家乡给我寄来一箱特产。"
    ),

    Exercise(
        id = "u66_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s3_p1_m10_1", "寄", "jì", "mengirim pos / paket"),
            MatchPairItem("u66_s3_p1_m10_2", "面试", "miànshì", "wawancara"),
            MatchPairItem("u66_s3_p1_m10_3", "顺利", "shùnlì", "lancar"),
            MatchPairItem("u66_s3_p1_m10_4", "邮局", "yóujú", "kantor pos")
        )
    )
)

val bab66Stage3Part2Exercises = listOf(
    Exercise(
        id = "u66_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实际",
        targetPinyin = "shíjì",
        targetTranslation = "nyata / praktis",
        correctAnswer = "nyata / praktis",
        audioToSpeak = "实际",
        pictureOptions = listOf(
            PictureOption("u66_s3_p2_opt1_1", "nyata / praktis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u66_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u66_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u66_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u66_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana kerja harus disesuaikan dengan kondisi nyata perusahaan.",
        targetHanzi = "工作 计划 必须 结合 公司 的 实际 情况",
        targetPinyin = "Gōngzuò jìhuà bìxū jiéhé gōngsī de shíjì qíngkuàng",
        wordChips = listOf("工作:Gōngzuò", "计划:jìhuà", "必须:bìxū", "结合:jiéhé", "公司:gōngsī", "的:de", "实际:shíjì", "情况:qíngkuàng"),
        correctAnswer = "工作,计划,必须,结合,公司,的,实际,情况",
        audioToSpeak = "工作计划必须结合公司的实际情况。"
    ),

    Exercise(
        id = "u66_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s3_p2_m3_1", "实际", "shíjì", "nyata / praktis"),
            MatchPairItem("u66_s3_p2_m3_2", "使用", "shǐyòng", "menggunakan"),
            MatchPairItem("u66_s3_p2_m3_3", "情况", "qíngkuàng", "kondisi / situasi"),
            MatchPairItem("u66_s3_p2_m3_4", "软件", "ruǎnjiàn", "perangkat lunak")
        )
    ),

    Exercise(
        id = "u66_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyata / praktis",
        sentenceWithBlank = "实际 (________)",
        targetHanzi = "实际",
        targetPinyin = "shíjì",
        correctAnswer = "shiji",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "e", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "实际"
    ),

    Exercise(
        id = "u66_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat mahir menggunakan berbagai perangkat lunak perkantoran.",
        targetHanzi = "她 非常 熟练 地 使用 各种 办公 软件",
        targetPinyin = "Tā fēicháng shúliàn de shǐyòng gèzhǒng bàngōng ruǎnjiàn",
        wordChips = listOf("她:Tā", "非常:fēicháng", "熟练:shúliàn", "地:de", "使用:shǐyòng", "各种:gèzhǒng", "办公:bàngōng", "软件:ruǎnjiàn"),
        correctAnswer = "她,非常,熟练,地,使用,各种,办公,软件",
        illustrationRes = 0,
        audioToSpeak = "她非常熟练地使用各种办公软件。"
    ),

    Exercise(
        id = "u66_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "使用 新 设备 之前 请 仔细 阅读 说明书 。",
        targetPinyin = "Shǐyòng xīn shèbèi zhīqián qǐng zǐxì yuèdú shuōmíngshū .",
        targetTranslation = "Sebelum menggunakan alat baru harap baca buku petunjuk dengan teliti.",
        correctAnswer = "Shǐyòng xīn shèbèi zhīqián qǐng zǐxì yuèdú shuōmíngshū .\n使用 新 设备 之前 请 仔细 阅读 说明书 。",
        options = listOf(
            "Shǐyòng xīn shèbèi zhīqián qǐng zǐxì yuèdú shuōmíngshū .\n使用 新 设备 之前 请 仔细 阅读 说明书 。",
            "Líkāi túshūguǎn zhīqián qǐng jìde guīhuán jièyuèzhèng .\n离开 图书馆 之前 请 记得 归还 借阅证 。",
            "Jìnrù huìyìshì zhīqián qǐng zhǔdòng guānbì shǒujīshēng .\n进入 会议室 之前 请 主动 关闭 手机声 。"
        ),
        audioToSpeak = "使用新设备之前请仔细阅读说明书。"
    ),

    Exercise(
        id = "u66_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使用",
        targetPinyin = "shǐyòng",
        targetTranslation = "menggunakan",
        correctAnswer = "menggunakan",
        audioToSpeak = "使用",
        pictureOptions = listOf(
            PictureOption("u66_s3_p2_opt7_1", "menggunakan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u66_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u66_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u66_s3_p2_opt7_4", "tidur sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u66_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggunakan",
        sentenceWithBlank = "使用 (________)",
        targetHanzi = "使用",
        targetPinyin = "shǐyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "使用"
    ),

    Exercise(
        id = "u66_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu memecahkan masalah nyata di lapangan secara tepat.",
        targetHanzi = "我们 要 学会 解决 工作 中 的 实际 问题",
        targetPinyin = "Wǒmen yào xuéhuì jiějué gōngzuò zhōng de shíjì wèntí",
        wordChips = listOf("我们:Wǒmen", "要:yào", "学会:xuéhuì", "解决:jiějué", "工作:gōngzuò", "中:zhōng", "的:de", "实际:shíjì", "问题:wèntí"),
        correctAnswer = "我们,要,学会,解决,工作,中,的,实际,问题",
        audioToSpeak = "我们要学会解决工作中的实际问题。"
    ),

    Exercise(
        id = "u66_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s3_p2_m10_1", "寄", "jì", "mengirim pos"),
            MatchPairItem("u66_s3_p2_m10_2", "面试", "miànshì", "wawancara"),
            MatchPairItem("u66_s3_p2_m10_3", "实际", "shíjì", "nyata / praktis"),
            MatchPairItem("u66_s3_p2_m10_4", "使用", "shǐyòng", "menggunakan")
        )
    )
)
