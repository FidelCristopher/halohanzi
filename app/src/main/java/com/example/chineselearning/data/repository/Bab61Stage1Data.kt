package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage1Part1Exercises = listOf(
    Exercise(
        id = "u61_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报名",
        targetPinyin = "bàomíng",
        targetTranslation = "mendaftar",
        correctAnswer = "mendaftar",
        audioToSpeak = "报名",
        pictureOptions = listOf(
            PictureOption("u61_s1_p1_opt1_1", "mendaftar", "", R.drawable.art_edu_notebook, true),
            PictureOption("u61_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u61_s1_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u61_s1_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u61_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah mendaftar mengikuti ujian bahasa Mandarin bulan depan.",
        targetHanzi = "我 已经 报名 参加 下个月 的 汉语 考试",
        targetPinyin = "Wǒ yǐjīng bàomíng cānjiā xiàgèyuè de Hànyǔ kǎoshì",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "报名:bàomíng", "参加:cānjiā", "下个月:xiàgèyuè", "的:de", "汉语:Hànyǔ", "考试:kǎoshì"),
        correctAnswer = "我,已经,报名,参加,下个月,的,汉语,考试",
        audioToSpeak = "我已经报名参加下个月的汉语考试。"
    ),

    Exercise(
        id = "u61_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s1_p1_m3_1", "报名", "bàomíng", "mendaftar"),
            MatchPairItem("u61_s1_p1_m3_2", "毕业", "bìyè", "lulus kuliah"),
            MatchPairItem("u61_s1_p1_m3_3", "大学", "dàxué", "universitas"),
            MatchPairItem("u61_s1_p1_m3_4", "计划", "jìhuà", "rencana")
        )
    ),

    Exercise(
        id = "u61_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaftar",
        sentenceWithBlank = "报名 (________)",
        targetHanzi = "报名",
        targetPinyin = "bàomíng",
        correctAnswer = "baoming",
        keyboardKeys = listOf("b", "a", "o", "m", "i", "n", "g", "e", "u", "d", "h", "j"),
        audioToSpeak = "报名"
    ),

    Exercise(
        id = "u61_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas tahun depan dia akan lulus dari Universitas Beijing.",
        targetHanzi = "明年 夏天 她 将 从 北京 大学 毕业",
        targetPinyin = "Míngnián xiàtiān tā jiāng cóng Běijīng dàxué bìyè",
        wordChips = listOf("明年:Míngnián", "夏天:xiàtiān", "她:tā", "将:jiāng", "从:cóng", "北京:Běijīng", "大学:dàxué", "毕业:bìyè"),
        correctAnswer = "明年,夏天,她,将,从,北京,大学,毕业",
        illustrationRes = 0,
        audioToSpeak = "明年夏天她将从北京大学毕业。"
    ),

    Exercise(
        id = "u61_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 毕业 以后 他 打算 去 科技 公司 工作",
        targetPinyin = "Dàxué bìyè yǐhòu tā dǎsuàn qù kējì gōngsī gōngzuò",
        targetTranslation = "Setelah lulus kuliah dia berencana bekerja di perusahaan teknologi.",
        correctAnswer = "Dàxué bìyè yǐhòu tā dǎsuàn qù kējì gōngsī gōngzuò\n大学 毕业 以后 他 打算 去 科技 公司 工作",
        options = listOf(
            "Dàxué bìyè yǐhòu tā dǎsuàn qù kējì gōngsī gōngzuò\n大学 毕业 以后 他 打算 去 科技 公司 工作",
            "Zhōumò fàngjià yǐhòu tā zhǔnbèi qù gōngyuán pāi zhàopiàn\n周末 放假 以后 她 准备 去 公园 拍 照片",
            "Jīntiān xiàwǔ wǒmen yìqǐ qù túshūguǎn jiè cídiǎn\n今天 下午 我们 一起 去 图书馆 借 词典"
        ),
        audioToSpeak = "大学毕业以后，他打算去科技公司工作。"
    ),

    Exercise(
        id = "u61_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕业",
        targetPinyin = "bìyè",
        targetTranslation = "lulus kuliah",
        correctAnswer = "lulus kuliah",
        audioToSpeak = "毕业",
        pictureOptions = listOf(
            PictureOption("u61_s1_p1_opt7_1", "lulus kuliah", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u61_s1_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u61_s1_p1_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u61_s1_p1_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u61_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lulus",
        sentenceWithBlank = "毕业 (________)",
        targetHanzi = "毕业",
        targetPinyin = "bìyè",
        correctAnswer = "biye",
        keyboardKeys = listOf("b", "i", "y", "e", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "毕业"
    ),

    Exercise(
        id = "u61_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak siswa aktif mendaftar mengikuti lomba pidato kampus.",
        targetHanzi = "很多 同学 积极 报名 参加 演讲 比赛",
        targetPinyin = "Hěnduō tóngxué jījí bàomíng cānjiā yǎnjiǎng bǐsài",
        wordChips = listOf("很多:Hěnduō", "同学:tóngxué", "积极:jījí", "报名:bàomíng", "参加:cānjiā", "演讲:yǎnjiǎng", "比赛:bǐsài"),
        correctAnswer = "很多,同学,积极,报名,参加,演讲,比赛",
        audioToSpeak = "很多同学积极报名参加演讲比赛。"
    ),

    Exercise(
        id = "u61_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s1_p1_m10_1", "报名", "bàomíng", "mendaftar"),
            MatchPairItem("u61_s1_p1_m10_2", "毕业", "bìyè", "lulus"),
            MatchPairItem("u61_s1_p1_m10_3", "演讲", "yǎnjiǎng", "pidato"),
            MatchPairItem("u61_s1_p1_m10_4", "科技", "kējì", "teknologi")
        )
    )
)

val bab61Stage1Part2Exercises = listOf(
    Exercise(
        id = "u61_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕业生",
        targetPinyin = "bìyèshēng",
        targetTranslation = "wisudawan lulusan",
        correctAnswer = "wisudawan lulusan",
        audioToSpeak = "毕业生",
        pictureOptions = listOf(
            PictureOption("u61_s1_p2_opt1_1", "wisudawan lulusan", "", R.drawable.art_person_murid, true),
            PictureOption("u61_s1_p2_opt1_2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u61_s1_p2_opt1_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u61_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u61_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kampus mengadakan bursa kerja khusus bagi para lulusan tahun ini.",
        targetHanzi = "学校 为 今年 的 毕业生 举办 招聘会",
        targetPinyin = "Xuéxiào wèi jīnnián de bìyèshēng jǔbàn zhāopìnhuì",
        wordChips = listOf("学校:Xuéxiào", "为:wèi", "今年:jīnnián", "的:de", "毕业生:bìyèshēng", "举办:jǔbàn", "招聘会:zhāopìnhuì"),
        correctAnswer = "学校,为,今年,的,毕业生,举办,招聘会",
        audioToSpeak = "学校为今年的毕业生举办招聘会。"
    ),

    Exercise(
        id = "u61_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s1_p2_m3_1", "毕业生", "bìyèshēng", "lulusan / wisudawan"),
            MatchPairItem("u61_s1_p2_m3_2", "博士", "bóshì", "doktor (S3 / PhD)"),
            MatchPairItem("u61_s1_p2_m3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u61_s1_p2_m3_4", "招聘会", "zhāopìnhuì", "bursa kerja")
        )
    ),

    Exercise(
        id = "u61_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lulusan / wisudawan",
        sentenceWithBlank = "毕业生 (________)",
        targetHanzi = "毕业生",
        targetPinyin = "bìyèshēng",
        correctAnswer = "biyesheng",
        keyboardKeys = listOf("b", "i", "y", "e", "s", "h", "n", "g", "a", "o", "u", "d"),
        audioToSpeak = "毕业生"
    ),

    Exercise(
        id = "u61_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki saya sedang menempuh gelar doktor di bidang fisika.",
        targetHanzi = "我 哥哥 正在 攻读 物理 博士 学位",
        targetPinyin = "Wǒ gēge zhèngzài gōngdú wùlǐ bóshì xuéwèi",
        wordChips = listOf("我:Wǒ", "哥哥:gēge", "正在:zhèngzài", "攻读:gōngdú", "物理:wùlǐ", "博士:bóshì", "学位:xuéwèi"),
        correctAnswer = "我,哥哥,正在,攻读,物理,博士,学位",
        illustrationRes = 0,
        audioToSpeak = "我哥哥正在攻读物理博士学位。"
    ),

    Exercise(
        id = "u61_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 许多 优秀 毕业生 找到 了 理想 工作",
        targetPinyin = "Jīnnián xǔduō yōuxiù bìyèshēng zhǎodào le lǐxiǎng gōngzuò",
        targetTranslation = "Lulusan berprestasi tahun ini telah menemukan pekerjaan impian mereka.",
        correctAnswer = "Jīnnián xǔduō yōuxiù bìyèshēng zhǎodào le lǐxiǎng gōngzuò\n今年 许多 优秀 毕业生 找到 了 理想 工作",
        options = listOf(
            "Jīnnián xǔduō yōuxiù bìyèshēng zhǎodào le lǐxiǎng gōngzuò\n今年 许多 优秀 毕业生 找到 了 理想 工作",
            "Jīntiān xǔduō wàiguó yóukè cānguān le gǔlǎo gōngdiàn\n今天 许多 外国 游客 参观 了 古老 宫殿",
            "Zuótiān xiàwǔ shèqū jūmín yìqǐ qīnglǐ le huāyuán\n昨天 下午 社区 居民 一起 清理 了 花园"
        ),
        audioToSpeak = "今年许多优秀毕业生找到了理想工作。"
    ),

    Exercise(
        id = "u61_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "博士",
        targetPinyin = "bóshì",
        targetTranslation = "doktor S3",
        correctAnswer = "doktor S3",
        audioToSpeak = "博士",
        pictureOptions = listOf(
            PictureOption("u61_s1_p2_opt7_1", "doktor S3", "", R.drawable.art_person_guru, true),
            PictureOption("u61_s1_p2_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u61_s1_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u61_s1_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u61_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "doktor (gelar S3)",
        sentenceWithBlank = "博士 (________)",
        targetHanzi = "博士",
        targetPinyin = "bóshì",
        correctAnswer = "boshi",
        keyboardKeys = listOf("b", "o", "s", "h", "i", "a", "e", "u", "d", "g", "j", "l"),
        audioToSpeak = "博士"
    ),

    Exercise(
        id = "u61_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Doktor Wang adalah pakar terkenal di bidang kecerdasan buatan.",
        targetHanzi = "王 博士 是 人工智能 领域 的 专家",
        targetPinyin = "Wáng bóshì shì réngōngzhìnéng lǐngyù de zhuānjiā",
        wordChips = listOf("王:Wáng", "博士:bóshì", "是:shì", "人工智能:réngōngzhìnéng", "领域:lǐngyù", "的:de", "专家:zhuānjiā"),
        correctAnswer = "王,博士,是,人工智能,领域,的,专家",
        audioToSpeak = "王博士是人工智能领域的专家。"
    ),

    Exercise(
        id = "u61_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s1_p2_m10_1", "报名", "bàomíng", "mendaftar"),
            MatchPairItem("u61_s1_p2_m10_2", "毕业", "bìyè", "lulus"),
            MatchPairItem("u61_s1_p2_m10_3", "毕业生", "bìyèshēng", "wisudawan"),
            MatchPairItem("u61_s1_p2_m10_4", "博士", "bóshì", "doktor S3")
        )
    )
)
