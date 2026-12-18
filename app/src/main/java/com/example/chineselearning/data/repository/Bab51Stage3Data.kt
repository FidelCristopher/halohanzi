package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab51Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (满意 -> puas / senang hati)
    Exercise(
        id = "u51_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满意",
        targetPinyin = "mǎnyì",
        targetTranslation = "puas",
        correctAnswer = "puas",
        audioToSpeak = "满意",
        pictureOptions = listOf(
            PictureOption("u51_s3_p1_opt1", "puas", "", R.drawable.ic_comm_happy, true),
            PictureOption("u51_s3_p1_opt2", "sedih", "", R.drawable.art_body_face, false),
            PictureOption("u51_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pelanggan amat puas dengan layanan resto.)
    Exercise(
        id = "u51_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelanggan merasa sangat puas dengan pelayanan ramah restoran.",
        targetHanzi = "客人 对 餐厅 热情 服务 感到 很 满意 。",
        targetPinyin = "Kèrén duì cāntīng rèqíng fúwù gǎndào hěn mǎnyì .",
        wordChips = listOf("客人:Kèrén", "对:duì", "餐厅:cāntīng", "热情:rèqíng", "服务:fúwù", "感到:gǎndào", "很:hěn", "满意:mǎnyì", "。:."),
        correctAnswer = "客人,对,餐厅,热情,服务,感到,很,满意,。",
        audioToSpeak = "顾客对这家餐厅周到体贴的服务态度感到十分满意。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Puas & Percaya)
    Exercise(
        id = "u51_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p1_m1", "满意", "mǎnyì", "puas / senang hati"),
            MatchPairItem("u51_s3_p1_m2", "相信", "xiāngxìn", "percaya / meyakini"),
            MatchPairItem("u51_s3_p1_m3", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u51_s3_p1_m4", "成功", "chénggōng", "berhasil sukses")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (puas -> mǎnyì)
    Exercise(
        id = "u51_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puas / senang hati",
        sentenceWithBlank = "满意 (________)",
        targetHanzi = "满意",
        targetPinyin = "mǎnyì",
        correctAnswer = "manyi",
        keyboardKeys = listOf("m", "a", "n", "y", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "满意"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asalkan gigih, saya percaya kamu pasti berhasil.",
        targetHanzi = "坚持 努力 ， 我 相信 你 一定 成功 。",
        targetPinyin = "Jiānchí nǔlì , wǒ xiāngxìn nǐ yídìng chénggōng .",
        wordChips = listOf("坚持:Jiānchí", "努力:nǔlì", "，:,", "我:wǒ", "相信:xiāngxìn", "你:nǐ", "一定:yídìng", "成功:chénggōng", "。:."),
        correctAnswer = "坚持,努力,，,我,相信,你,一定,成功,。",
        illustrationRes = 0,
        audioToSpeak = "只要坚持不懈地付出汗水，我相信你一定能够实现目标。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 对 他 的 作业 成绩 十分 满意 。",
        targetPinyin = "Lǎoshī duì tā de zuòyè chéngjì shífēn mǎnyì .",
        targetTranslation = "Guru sangat puas dengan hasil tugasnya.",
        correctAnswer = "Lǎoshī duì tā de zuòyè chéngjì shífēn mǎnyì .\n老师 对 他 的 作业 成绩 十分 满意 。",
        options = listOf(
            "Lǎoshī duì tā de zuòyè chéngjì shífēn mǎnyì .\n老师 对 他 的 作业 成绩 十分 满意 。",
            "Kǎoguān duì tā de xiànchǎng dábiàn géwài zànxǔ .\n考官 对 她 的 现场 答辩 格外 赞许 。",
            "Jīnglǐ duì zǔ de yánfā bàogào jíqí rènkě .\n经理 对 组 的 研发 报告 极其 认可 。"
        ),
        audioToSpeak = "老师对他的作业成绩十分满意。"
    ),

    // 7. Soal 7: Pilihan Gambar (相信 -> percaya / yakin)
    Exercise(
        id = "u51_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相信",
        targetPinyin = "xiāngxìn",
        targetTranslation = "percaya",
        correctAnswer = "percaya",
        audioToSpeak = "相信",
        pictureOptions = listOf(
            PictureOption("u51_s3_p1_opt7_1", "percaya", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u51_s3_p1_opt7_2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u51_s3_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u51_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (percaya -> xiāngxìn)
    Exercise(
        id = "u51_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "percaya / meyakini",
        sentenceWithBlank = "相信 (________)",
        targetHanzi = "相信",
        targetPinyin = "xiāngxìn",
        correctAnswer = "xiangxin",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "相信"
    ),

    // 9. Soal 9: Susun Kalimat (Kami yakin dan percaya esok lebih baik.)
    Exercise(
        id = "u51_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami yakin dan percaya bahwa hari esok akan semakin baik.",
        targetHanzi = "我们 坚信 并 相信 明天 会 更 好 。",
        targetPinyin = "Wǒmen jiānxìn bìng xiāngxìn míngtiān huì gèng hǎo .",
        wordChips = listOf("我们:Wǒmen", "坚信:jiānxìn", "并:bìng", "相信:xiāngxìn", "明天:míngtiān", "会:huì", "更:gèng", "好:hǎo", "。:."),
        correctAnswer = "我们,坚信,并,相信,明天,会,更,好,。",
        audioToSpeak = "我们坚信并相信明天会更好。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Puas & Yakin)
    Exercise(
        id = "u51_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p1_m10_1", "满意", "mǎnyì", "puas hati"),
            MatchPairItem("u51_s3_p1_m10_2", "相信", "xiāngxìn", "meyakini"),
            MatchPairItem("u51_s3_p1_m3", "作业", "zuòyè", "pekerjaan rumah"),
            MatchPairItem("u51_s3_p1_m4", "明天", "míngtiān", "hari esok")
        )
    )
)

val bab51Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (奇怪 -> aneh janggal)
    Exercise(
        id = "u51_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奇怪",
        targetPinyin = "qíguài",
        targetTranslation = "aneh",
        correctAnswer = "aneh",
        audioToSpeak = "奇怪",
        pictureOptions = listOf(
            PictureOption("u51_s3_p2_opt1", "aneh", "", R.drawable.art_body_face, true),
            PictureOption("u51_s3_p2_opt2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di luar pintu terdengar ketukan aneh.)
    Exercise(
        id = "u51_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar pintu mendadak berbunyi suara ketukan aneh.",
        targetHanzi = "门 外 突然 响起 了 奇怪 的 敲门声 。",
        targetPinyin = "Mén wài tūrán xiǎngqǐ le qíguài de qiāoménshēng .",
        wordChips = listOf("门:Mén", "外:wài", "突然:tūrán", "响起:xiǎngqǐ", "了:le", "奇怪:qíguài", "的:de", "敲门声:qiāoménshēng", "。:."),
        correctAnswer = "门,外,突然,响起,了,奇怪,的,敲门声,。",
        audioToSpeak = "屋子里明明没有人，门外却响起了奇怪的敲门声。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Aneh & Berpendapat)
    Exercise(
        id = "u51_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p2_m1", "奇怪", "qíguài", "aneh / janggal"),
            MatchPairItem("u51_s3_p2_m2", "认为", "rènwéi", "berpendapat"),
            MatchPairItem("u51_s3_p2_m3_1", "专家", "zhuānjiā", "pakar ahli"),
            MatchPairItem("u51_s3_p2_m4", "敲门声", "qiāoménshēng", "ketukan pintu")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (aneh -> qíguài)
    Exercise(
        id = "u51_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aneh / janggal",
        sentenceWithBlank = "奇怪 (________)",
        targetHanzi = "奇怪",
        targetPinyin = "qíguài",
        correctAnswer = "qiguai",
        keyboardKeys = listOf("q", "i", "g", "u", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "奇怪"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pakar sepakat berpendapat usulan ini amat efektif.",
        targetHanzi = "专家 一致 认为 这个 方案 非常 有效 。",
        targetPinyin = "Zhuānjiā yízhì rènwéi zhège fāng’àn fēicháng yǒuxiào .",
        wordChips = listOf("专家:Zhuānjiā", "一致:yízhì", "认为:rènwéi", "这个:zhège", "方案:fāng’àn", "非常:fēicháng", "有效:yǒuxiào", "。:."),
        correctAnswer = "专家,一致,认为,这个,方案,非常,有效,。",
        illustrationRes = 0,
        audioToSpeak = "大多数专家学者一致认为这项环保举措非常有必要。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 事情 听 起来 显得 有点 奇怪 。",
        targetPinyin = "Zhè jiàn shìqing tīng qǐlai xiǎnde yǒudiǎn qíguài .",
        targetTranslation = "Urusan ini terdengar agak janggal.",
        correctAnswer = "Zhè jiàn shìqing tīng qǐlai xiǎnde yǒudiǎn qíguài .\n这 件 事情 听 起来 显得 有点 奇怪 。",
        options = listOf(
            "Zhè jiàn shìqing tīng qǐlai xiǎnde yǒudiǎn qíguài .\n这 件 事情 听 起来 显得 有点 奇怪 。",
            "Nà duàn chuánwén jiǎng qǐlai gǎnjué lüèdài líqí .\n那 段 传闻 讲 起来 感觉 略带 离奇 。",
            "Nà gè yí’àn chá qǐlai xiǎnde xiāngdāng qīqiāo .\n那 个 疑案 查 起来 显得 相当 蹊跷 。"
        ),
        audioToSpeak = "这件事情听起来显得有点奇怪。"
    ),

    // 7. Soal 7: Pilihan Gambar (认为 -> berpendapat)
    Exercise(
        id = "u51_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认为",
        targetPinyin = "rènwéi",
        targetTranslation = "berpendapat",
        correctAnswer = "berpendapat",
        audioToSpeak = "认为",
        pictureOptions = listOf(
            PictureOption("u51_s3_p2_opt7_1", "berpendapat", "", R.drawable.art_edu_study, true),
            PictureOption("u51_s3_p2_opt7_2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u51_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (berpendapat -> rènwéi)
    Exercise(
        id = "u51_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpendapat / menganggap",
        sentenceWithBlank = "认为 (________)",
        targetHanzi = "认为",
        targetPinyin = "rènwéi",
        correctAnswer = "renwei",
        keyboardKeys = listOf("r", "e", "n", "w", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "认为"
    ),

    // 9. Soal 9: Susun Kalimat (Saya selalu berpendapat kesehatan paling berharga.)
    Exercise(
        id = "u51_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya senantiasa berpendapat kesehatan adalah yang paling berharga.",
        targetHanzi = "我 始终 认为 健康 是 最 宝贵 的 。",
        targetPinyin = "Wǒ shǐzhōng rènwéi jiànkāng shì zuì bǎoguì de .",
        wordChips = listOf("我:Wǒ", "始终:shǐzhōng", "认为:rènwéi", "健康:jiànkāng", "是:shì", "最:zuì", "宝贵:bǎoguì", "的:de", "。:."),
        correctAnswer = "我,始终,认为,健康,是,最,宝贵,的,。",
        audioToSpeak = "我始终认为健康是最宝贵的。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Aneh & Berpendapat)
    Exercise(
        id = "u51_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p2_m10_1", "奇怪", "qíguài", "aneh"),
            MatchPairItem("u51_s3_p2_m10_2", "认为", "rènwéi", "berpendapat"),
            MatchPairItem("u51_s3_p2_m3", "方案", "fāng’àn", "rencana usulan"),
            MatchPairItem("u51_s3_p2_m4", "宝贵", "bǎoguì", "sangat berharga")
        )
    )
)
