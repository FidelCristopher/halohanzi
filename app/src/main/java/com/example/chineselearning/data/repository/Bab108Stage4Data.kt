package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 108 (NEW HSK 5) - STAGE 4: Kecemasan, Penyesalan & Duka Mendalam
// =========================================================================

val bab108Stage4Part1Exercises = listOf(
    Exercise(
        id = "u108_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深入",
        targetPinyin = "shēnrù",
        targetTranslation = "mendalam / teliti",
        correctAnswer = "mendalam / teliti",
        audioToSpeak = "深入",
        pictureOptions = listOf(
            PictureOption("u108_s4_p1_o1_1", "mendalam / teliti", "", R.drawable.art_edu_study, true),
            PictureOption("u108_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u108_s4_p1_o1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u108_s4_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u108_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim peneliti melakukan riset mendalam terhadap masalah ini.",
        targetHanzi = "团队 对 这个 问题 进行 了 深入 研究",
        targetPinyin = "Tuánduì duì zhège wèntí jìnxíng le shēnrù yánjiū",
        wordChips = listOf("团队:Tuánduì", "对:duì", "这个:zhège", "问题:wèntí", "进行:jìnxíng", "了:le", "深入:shēnrù", "研究:yánjiū"),
        correctAnswer = "团队,对,这个,问题,进行,了,深入,研究",
        audioToSpeak = "团队对这个问题进行了深入研究。"
    ),

    Exercise(
        id = "u108_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s4_p1_m1_1", "深入", "shēnrù", "mendalam"),
            MatchPairItem("u108_s4_p1_m1_2", "失误", "shīwù", "kesalahan / kelalaian"),
            MatchPairItem("u108_s4_p1_m1_3", "研究", "yánjiū", "penelitian"),
            MatchPairItem("u108_s4_p1_m1_4", "检查", "jiǎnchá", "memeriksa")
        )
    ),

    Exercise(
        id = "u108_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendalam",
        sentenceWithBlank = "深入 (________)",
        targetHanzi = "深入",
        targetPinyin = "shēnrù",
        correctAnswer = "shenru",
        keyboardKeys = listOf("s", "h", "e", "n", "r", "u", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "深入"
    ),

    Exercise(
        id = "u108_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Periksa data dengan teliti agar terhindar dari kesalahan kerja.",
        targetHanzi = "认真 核对 数据 避免 工作 出现 失误",
        targetPinyin = "Rènzhēn héduì shùjù bìmiǎn gōngzuò chūxiàn shīwù",
        wordChips = listOf("认真:Rènzhēn", "核对:héduì", "数据:shùjù", "避免:bìmiǎn", "工作:gōngzuò", "出现:chūxiàn", "失误:shīwù"),
        correctAnswer = "认真,核对,数据,避免,工作,出现,失误",
        illustrationRes = 0,
        audioToSpeak = "认真核对数据，避免工作出现失误。"
    ),

    Exercise(
        id = "u108_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 一 次 小 失误 球队 差点 丢 分",
        targetPinyin = "Yīnwèi yí cì xiǎo shīwù qiúduì chàdiǎn diū fēn",
        targetTranslation = "Karena satu kesalahan kecil, tim hampir kehilangan poin penting.",
        correctAnswer = "Yīnwèi yí cì xiǎo shīwù qiúduì chàdiǎn diū fēn\n因为 一 次 小 失误 球队 差点 丢 分",
        options = listOf(
            "Yīnwèi yí cì xiǎo shīwù qiúduì chàdiǎn diū fēn\n因为 一 次 小 失误 球队 差点 丢 分",
            "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān\n因为 天气 非常 晴朗 大家 决定 去 爬山",
            "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí\n每天 早上 爷爷 都 在 公园 里 练 太极"
        ),
        audioToSpeak = "因为一次小失误，球队差点丢分。"
    ),

    Exercise(
        id = "u108_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失误",
        targetPinyin = "shīwù",
        targetTranslation = "kesalahan / keliru",
        correctAnswer = "kesalahan / keliru",
        audioToSpeak = "失误",
        pictureOptions = listOf(
            PictureOption("u108_s4_p1_o7_1", "kesalahan / keliru", "", R.drawable.art_log_question, true),
            PictureOption("u108_s4_p1_o7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u108_s4_p1_o7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u108_s4_p1_o7_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u108_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesalahan",
        sentenceWithBlank = "失误 (________)",
        targetHanzi = "失误",
        targetPinyin = "shīwù",
        correctAnswer = "shiwu",
        keyboardKeys = listOf("s", "h", "i", "w", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "失误"
    ),

    Exercise(
        id = "u108_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melalui diskusi ini pemahaman kami menjadi lebih mendalam.",
        targetHanzi = "通过 讨论 我们 对 文化 了解 更 深入",
        targetPinyin = "Tōngguò tǎolùn wǒmen duì wénhuà liǎojiě gèng shēnrù",
        wordChips = listOf("通过:Tōngguò", "讨论:tǎolùn", "我们:wǒmen", "对:duì", "文化:wénhuà", "了解:liǎojiě", "更:gèng", "深入:shēnrù"),
        correctAnswer = "通过,讨论,我们,对,文化,了解,更,深入",
        audioToSpeak = "通过讨论，我们对文化的了解更深入了。"
    ),

    Exercise(
        id = "u108_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s4_p1_m2_1", "深入", "shēnrù", "menyeluruh"),
            MatchPairItem("u108_s4_p1_m2_2", "失误", "shīwù", "kekeliruan"),
            MatchPairItem("u108_s4_p1_m2_3", "避免", "bìmiǎn", "menghindari"),
            MatchPairItem("u108_s4_p1_m2_4", "了解", "liǎojiě", "memahami")
        )
    )
)

val bab108Stage4Part2Exercises = listOf(
    Exercise(
        id = "u108_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损失",
        targetPinyin = "sǔnshī",
        targetTranslation = "kerugian",
        correctAnswer = "kerugian",
        audioToSpeak = "损失",
        pictureOptions = listOf(
            PictureOption("u108_s4_p2_o1_1", "kerugian", "", R.drawable.art_yuan_currency, true),
            PictureOption("u108_s4_p2_o1_2", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s4_p2_o1_3", "kalender", "", R.drawable.art_calendar_clock, false),
            PictureOption("u108_s4_p2_o1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u108_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banjir bandang kemarin menimbulkan kerugian ekonomi yang besar.",
        targetHanzi = "这场 洪水 给 当地 造成 了 严重 损失",
        targetPinyin = "Zhèchǎng hóngshuǐ gěi dāngdì zàochéng le yánzhòng sǔnshī",
        wordChips = listOf("这场:Zhèchǎng", "洪水:hóngshuǐ", "给:gěi", "当地:dāngdì", "造成:zàochéng", "了:le", "严重:yánzhòng", "损失:sǔnshī"),
        correctAnswer = "这场,洪水,给,当地,造成,了,严重,损失",
        audioToSpeak = "这场洪水给当地造成了严重损失。"
    ),

    Exercise(
        id = "u108_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s4_p2_m1_1", "损失", "sǔnshī", "kerugian"),
            MatchPairItem("u108_s4_p2_m1_2", "痛苦", "tòngkǔ", "menderita / sakit"),
            MatchPairItem("u108_s4_p2_m1_3", "减少", "jiǎnshǎo", "mengurangi"),
            MatchPairItem("u108_s4_p2_m1_4", "安慰", "ānwèi", "menghibur")
        )
    ),

    Exercise(
        id = "u108_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerugian",
        sentenceWithBlank = "损失 (________)",
        targetHanzi = "损失",
        targetPinyin = "sǔnshī",
        correctAnswer = "sunshi",
        keyboardKeys = listOf("s", "u", "n", "h", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "损失"
    ),

    Exercise(
        id = "u108_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mengalami masa sulit dan penderitaan, sahabat selalu menemani.",
        targetHanzi = "在 最 痛苦 的 时候 朋友 一直 陪伴 我",
        targetPinyin = "Zài zuì tòngkǔ de shíhou péngyou yìzhí péibàn wǒ",
        wordChips = listOf("在:Zài", "最:zuì", "痛苦:tòngkǔ", "的:de", "时候:shíhou", "朋友:péngyou", "一直:yìzhí", "陪伴:péibàn", "我:wǒ"),
        correctAnswer = "在,最,痛苦,的,时候,朋友,一直,陪伴,我",
        illustrationRes = 0,
        audioToSpeak = "在最痛苦的时候，朋友一直陪伴着我。"
    ),

    Exercise(
        id = "u108_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "提前 做好 准备 可以 尽量 减少 损失",
        targetPinyin = "Tíqián zuòhǎo zhǔnbèi kěyǐ jǐnliàng jiǎnshǎo sǔnshī",
        targetTranslation = "Langkah pencegahan dini dapat mengurangi kerugian seminimal mungkin.",
        correctAnswer = "Tíqián zuòhǎo zhǔnbèi kěyǐ jǐnliàng jiǎnshǎo sǔnshī\n提前 做好 准备 可以 尽量 减少 损失",
        options = listOf(
            "Tíqián zuòhǎo zhǔnbèi kěyǐ jǐnliàng jiǎnshǎo sǔnshī\n提前 做好 准备 可以 尽量 减少 损失",
            "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú\n今天 下午 同学们 在 操场 打 篮球",
            "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià\n这个 周末 全家 人 打算 去 海边 度假"
        ),
        audioToSpeak = "提前做好准备可以尽量减少损失。"
    ),

    Exercise(
        id = "u108_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痛苦",
        targetPinyin = "tòngkǔ",
        targetTranslation = "sakit / menderita",
        correctAnswer = "sakit / menderita",
        audioToSpeak = "痛苦",
        pictureOptions = listOf(
            PictureOption("u108_s4_p2_o7_1", "sakit / menderita", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u108_s4_p2_o7_2", "ujian sekolah", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u108_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u108_s4_p2_o7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u108_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menderita / sakit",
        sentenceWithBlank = "痛苦 (________)",
        targetHanzi = "痛苦",
        targetPinyin = "tòngkǔ",
        correctAnswer = "tongku",
        keyboardKeys = listOf("t", "o", "n", "g", "k", "u", "a", "e", "i", "b", "d", "h"),
        audioToSpeak = "痛苦"
    ),

    Exercise(
        id = "u108_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter berusaha meringankan rasa sakit pasien dengan telaten.",
        targetHanzi = "医生 尽力 减轻 病人 身体 的 痛苦",
        targetPinyin = "Yīshēng jìnlì jiǎnqīng bìngrén shēntǐ de tòngkǔ",
        wordChips = listOf("医生:Yīshēng", "尽力:jìnlì", "减轻:jiǎnqīng", "病人:bìngrén", "身体:shēntǐ", "的:de", "痛苦:tòngkǔ"),
        correctAnswer = "医生,尽力,减轻,病人,身体,的,痛苦",
        audioToSpeak = "医生尽力减轻病人身体的痛苦。"
    ),

    Exercise(
        id = "u108_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s4_p2_m2_1", "深入", "shēnrù", "mendalam"),
            MatchPairItem("u108_s4_p2_m2_2", "失误", "shīwù", "kesalahan"),
            MatchPairItem("u108_s4_p2_m2_3", "损失", "sǔnshī", "kerugian"),
            MatchPairItem("u108_s4_p2_m2_4", "痛苦", "tòngkǔ", "penderitaan")
        )
    )
)
