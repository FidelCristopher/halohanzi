package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 114 (NEW HSK 5) - STAGE 4: Empati, Kepedulian & Dukungan Moral
// =========================================================================

val bab114Stage4Part1Exercises = listOf(
    Exercise(
        id = "u114_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同情",
        targetPinyin = "tóngqíng",
        targetTranslation = "bersimpati / peduli",
        correctAnswer = "bersimpati / peduli",
        audioToSpeak = "同情",
        pictureOptions = listOf(
            PictureOption("u114_s4_p1_o1_1", "bersimpati / peduli", "", R.drawable.art_two_friends, true),
            PictureOption("u114_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u114_s4_p1_o1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s4_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u114_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar musibah yang dialaminya, semua orang merasa sangat bersimpati.",
        targetHanzi = "听闻 他 的 遭遇 大家 都 非常 同情",
        targetPinyin = "Tīngwén tā de zāoyù dàjiā dōu fēicháng tóngqíng",
        wordChips = listOf("听闻:Tīngwén", "他:tā", "的:de", "遭遇:zāoyù", "大家:dàjiā", "都:dōu", "非常:fēicháng", "同情:tóngqíng"),
        correctAnswer = "听闻,他,的,遭遇,大家,都,非常,同情",
        audioToSpeak = "听闻他的遭遇，大家都非常同情。"
    ),

    Exercise(
        id = "u114_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s4_p1_m1_1", "同情", "tóngqíng", "bersimpati"),
            MatchPairItem("u114_s4_p1_m1_2", "相关", "xiāngguān", "berkaitan / relevan"),
            MatchPairItem("u114_s4_p1_m1_3", "资料", "zīliào", "dokumen / data"),
            MatchPairItem("u114_s4_p1_m1_4", "部门", "bùmén", "departemen")
        )
    ),

    Exercise(
        id = "u114_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersimpati",
        sentenceWithBlank = "同情 (________)",
        targetHanzi = "同情",
        targetPinyin = "tóngqíng",
        correctAnswer = "tongqing",
        keyboardKeys = listOf("t", "o", "n", "g", "q", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "同情"
    ),

    Exercise(
        id = "u114_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan siapkan seluruh dokumen terkait sebelum wawancara besok.",
        targetHanzi = "明天 面试 前 请 准备 好 所有 相关 资料",
        targetPinyin = "Míngtiān miànshì qián qǐng zhǔnbèi hǎo suǒyǒu xiāngguān zīliào",
        wordChips = listOf("明天:Míngtiān", "面试:miànshì", "前:qián", "请:qǐng", "准备:zhǔnbèi", "好:hǎo", "所有:suǒyǒu", "相关:xiāngguān", "资料:zīliào"),
        correctAnswer = "明天,面试,前,请,准备,好,所有,相关,资料",
        illustrationRes = 0,
        audioToSpeak = "明天面试前，请准备好所有相关资料。"
    ),

    Exercise(
        id = "u114_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 课题 与 环境 保护 密切 相关",
        targetPinyin = "Zhège kètí yǔ huánjìng bǎohù mìqiè xiāngguān",
        targetTranslation = "Masalah ini berkaitan erat dengan pelestarian lingkungan hidup.",
        correctAnswer = "Zhège kètí yǔ huánjìng bǎohù mìqiè xiāngguān\n这个 课题 与 环境 保护 密切 相关",
        options = listOf(
            "Zhège kètí yǔ huánjìng bǎohù mìqiè xiāngguān\n这个 课题 与 环境 保护 密切 相关",
            "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān\n因为 天气 非常 晴朗 大家 决定 去 爬山",
            "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí\n每天 早上 爷爷 都 在 公园 里 练 太极"
        ),
        audioToSpeak = "这个课题与环境保护密切相关。"
    ),

    Exercise(
        id = "u114_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相关",
        targetPinyin = "xiāngguān",
        targetTranslation = "berkaitan / dokumen",
        correctAnswer = "berkaitan / dokumen",
        audioToSpeak = "相关",
        pictureOptions = listOf(
            PictureOption("u114_s4_p1_o7_1", "berkaitan / dokumen", "", R.drawable.art_edu_notebook, true),
            PictureOption("u114_s4_p1_o7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u114_s4_p1_o7_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u114_s4_p1_o7_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u114_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkaitan / relevan",
        sentenceWithBlank = "相关 (________)",
        targetHanzi = "相关",
        targetPinyin = "xiāngguān",
        correctAnswer = "xiangguan",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "u", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "相关"
    ),

    Exercise(
        id = "u114_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rasa simpati mendorong kami untuk segera mengulurkan tangan membantu.",
        targetHanzi = "深切 的 同情 让 我们 立刻 伸出 援手",
        targetPinyin = "Shēnqiè de tóngqíng ràng wǒmen lìkè shēnchū yuánshǒu",
        wordChips = listOf("深切:Shēnqiè", "的:de", "同情:tóngqíng", "让:ràng", "我们:wǒmen", "立刻:lìkè", "伸出:shēnchū", "援手:yuánshǒu"),
        correctAnswer = "深切,的,同情,让,我们,立刻,伸出,援手",
        audioToSpeak = "深切的同情让我们立刻伸出援手。"
    ),

    Exercise(
        id = "u114_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s4_p1_m2_1", "同情", "tóngqíng", "rasa iba / simpati"),
            MatchPairItem("u114_s4_p1_m2_2", "相关", "xiāngguān", "terkait erat"),
            MatchPairItem("u114_s4_p1_m2_3", "援手", "yuánshǒu", "uluran bantuan"),
            MatchPairItem("u114_s4_p1_m2_4", "课题", "kètí", "topik riset")
        )
    )
)

val bab114Stage4Part2Exercises = listOf(
    Exercise(
        id = "u114_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信任",
        targetPinyin = "xìnrèn",
        targetTranslation = "kepercayaan",
        correctAnswer = "kepercayaan",
        audioToSpeak = "信任",
        pictureOptions = listOf(
            PictureOption("u114_s4_p2_o1_1", "kepercayaan", "", R.drawable.art_rel_couple, true),
            PictureOption("u114_s4_p2_o1_2", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u114_s4_p2_o1_3", "kalender", "", R.drawable.art_calendar_clock, false),
            PictureOption("u114_s4_p2_o1_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u114_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih atas kepercayaanmu, saya pasti menuntaskan tugas ini.",
        targetHanzi = "感谢 你 的 信任 我 一定 认真 完成 任务",
        targetPinyin = "Gǎnxiè nǐ de xìnrèn wǒ yídìng rènzhēn wánchéng rènwu",
        wordChips = listOf("感谢:Gǎnxiè", "你:nǐ", "的:de", "信任:xìnrèn", "我:wǒ", "一定:yídìng", "认真:rènzhēn", "完成:wánchéng", "任务:rènwu"),
        correctAnswer = "感谢,你,的,信任,我,一定,认真,完成,任务",
        audioToSpeak = "感谢你的信任，我一定认真完成任务。"
    ),

    Exercise(
        id = "u114_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s4_p2_m1_1", "信任", "xìnrèn", "mempercayai"),
            MatchPairItem("u114_s4_p2_m1_2", "信用", "xìnyòng", "kredibilitas / kredit"),
            MatchPairItem("u114_s4_p2_m1_3", "诚信", "chéngxìn", "kejujuran"),
            MatchPairItem("u114_s4_p2_m1_4", "伙伴", "huǒbàn", "rekan kerja")
        )
    ),

    Exercise(
        id = "u114_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempercayai",
        sentenceWithBlank = "信任 (________)",
        targetHanzi = "信任",
        targetPinyin = "xìnrèn",
        correctAnswer = "xinren",
        keyboardKeys = listOf("x", "i", "n", "r", "e", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "信任"
    ),

    Exercise(
        id = "u114_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam berbisnis, menjaga kredibilitas adalah aset paling berharga.",
        targetHanzi = "做生意 讲 信用 是 最 宝贵 的 财富",
        targetPinyin = "Zuòshēngyi jiǎng xìnyòng shì zuì bǎoguì de cáifù",
        wordChips = listOf("做生意:Zuòshēngyi", "讲:jiǎng", "信用:xìnyòng", "是:shì", "最:zuì", "宝贵:bǎoguì", "的:de", "财富:cáifù"),
        correctAnswer = "做生意,讲,信用,是,最,宝贵,的,财富",
        illustrationRes = 0,
        audioToSpeak = "做生意讲信用是最宝贵的财富。"
    ),

    Exercise(
        id = "u114_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "按时 履行 承诺 能 建立 良好 的 信用",
        targetPinyin = "Ànshí lǚxíng chéngnuò néng jiànlì liánghǎo de xìnyòng",
        targetTranslation = "Menepati janji membantu kita membangun kredibilitas yang baik.",
        correctAnswer = "Ànshí lǚxíng chéngnuò néng jiànlì liánghǎo de xìnyòng\n按时 履行 承诺 能 建立 良好 的 信用",
        options = listOf(
            "Ànshí lǚxíng chéngnuò néng jiànlì liánghǎo de xìnyòng\n按时 履行 承诺 能 建立 良好 的 信用",
            "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú\n今天 下午 同学们 在 操场 打 篮球",
            "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià\n这个 周末 全家 人 打算 去 海边 度假"
        ),
        audioToSpeak = "按时履行承诺能建立良好的信用。"
    ),

    Exercise(
        id = "u114_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信用",
        targetPinyin = "xìnyòng",
        targetTranslation = "kredibilitas / janji",
        correctAnswer = "kredibilitas / janji",
        audioToSpeak = "信用",
        pictureOptions = listOf(
            PictureOption("u114_s4_p2_o7_1", "kredibilitas / janji", "", R.drawable.art_etq_bow, true),
            PictureOption("u114_s4_p2_o7_2", "ujian sekolah", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u114_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u114_s4_p2_o7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u114_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kredibilitas / kredit",
        sentenceWithBlank = "信用 (________)",
        targetHanzi = "信用",
        targetPinyin = "xìnyòng",
        correctAnswer = "xinyong",
        keyboardKeys = listOf("x", "i", "n", "y", "o", "g", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "信用"
    ),

    Exercise(
        id = "u114_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saling percaya adalah landasan utama bagi persahabatan jangka panjang.",
        targetHanzi = "互相 信任 是 长久 友谊 的 重要 基础",
        targetPinyin = "Hùxiāng xìnrèn shì chángjiǔ yǒuyì de zhòngyào jīchǔ",
        wordChips = listOf("互相:Hùxiāng", "信任:xìnrèn", "是:shì", "长久:chángjiǔ", "友谊:yǒuyì", "的:de", "重要:zhòngyào", "基础:jīchǔ"),
        correctAnswer = "互相,信任,是,长久,友谊,的,重要,基础",
        audioToSpeak = "互相信任是长久友谊的重要基础。"
    ),

    Exercise(
        id = "u114_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s4_p2_m2_1", "同情", "tóngqíng", "bersimpati"),
            MatchPairItem("u114_s4_p2_m2_2", "相关", "xiāngguān", "berkaitan"),
            MatchPairItem("u114_s4_p2_m2_3", "信任", "xìnrèn", "mempercayai"),
            MatchPairItem("u114_s4_p2_m2_4", "信用", "xìnyòng", "kredibilitas")
        )
    )
)
