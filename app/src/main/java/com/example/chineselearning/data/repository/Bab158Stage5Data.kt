package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage5Part1Exercises = listOf(
    Exercise(
        id = "u158_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "员工",
        targetPinyin = "yuángōng",
        targetTranslation = "karyawan / staf",
        correctAnswer = "karyawan / staf",
        audioToSpeak = "员工",
        pictureOptions = listOf(
            PictureOption("u158_s5_p1_opt1_1", "karyawan / staf", "", R.drawable.art_work_gentleman, true),
            PictureOption("u158_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u158_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u158_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u158_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指导",
        targetPinyin = "zhǐdǎo",
        targetTranslation = "membimbing / mengarahkan",
        correctAnswer = "membimbing / mengarahkan",
        audioToSpeak = "指导",
        pictureOptions = listOf(
            PictureOption("u158_s5_p1_opt2_1", "membimbing / mengarahkan", "", R.drawable.art_person_guru, true),
            PictureOption("u158_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u158_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u158_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u158_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s5_p1_m3_1", "员工", "yuángōng", "karyawan / staf"),
            MatchPairItem("u158_s5_p1_m3_2", "指导", "zhǐdǎo", "membimbing / mengarahkan"),
            MatchPairItem("u158_s5_p1_m3_3", "主任", "zhǔrèn", "kepala bagian / direktur"),
            MatchPairItem("u158_s5_p1_m3_4", "组织", "zǔzhī", "mengorganisasi / organisasi")
        )
    ),

    Exercise(
        id = "u158_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karyawan / staf",
        sentenceWithBlank = "员工 (________)",
        targetHanzi = "员工",
        targetPinyin = "yuángōng",
        correctAnswer = "yuangong",
        keyboardKeys = listOf("y", "u", "a", "n", "g", "o", "z", "h", "i", "d", "r", "e"),
        audioToSpeak = "员工"
    ),

    Exercise(
        id = "u158_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membimbing / mengarahkan",
        sentenceWithBlank = "指导 (________)",
        targetHanzi = "指导",
        targetPinyin = "zhǐdǎo",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o", "y", "u", "n", "g", "r", "e"),
        audioToSpeak = "指导"
    ),

    Exercise(
        id = "u158_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 非常 重视 员工 的 身心 健康 与 职业 成长 。",
        targetPinyin = "Gōngsī fēicháng zhòngshì yuángōng de shēnxīn jiànkāng yǔ zhíyè chéngzhǎng .",
        targetTranslation = "Perusahaan sangat memperhatikan kesehatan jasmani rohani serta pertumbuhan karier karyawan.",
        correctAnswer = "Gōngsī fēicháng zhòngshì yuángōng de shēnxīn jiànkāng yǔ zhíyè chéngzhǎng .\n公司 非常 重视 员工 的 身心 健康 与 职业 成长 。",
        options = listOf(
            "Gōngsī fēicháng zhòngshì yuángōng de shēnxīn jiànkāng yǔ zhíyè chéngzhǎng .\n公司 非常 重视 员工 的 身心 健康 与 职业 成长 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "公司非常重视员工的身心健康与职业成长。"
    ),

    Exercise(
        id = "u158_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 导师 的 耐心 指导 下 ， 他 顺利 完成 了 论文 。",
        targetPinyin = "Zài dǎoshī de nàixīn zhǐdǎo xià , tā shùnlì wánchéng le lùnwén .",
        targetTranslation = "Di bawah bimbingan sabar dosen pembimbingnya, ia menyelesaikan skripsinya dengan lancar.",
        correctAnswer = "Zài dǎoshī de nàixīn zhǐdǎo xià , tā shùnlì wánchéng le lùnwén .\n在 导师 的 耐心 指导 下 ， 他 顺利 完成 了 论文 。",
        options = listOf(
            "Zài dǎoshī de nàixīn zhǐdǎo xià , tā shùnlì wánchéng le lùnwén .\n在 导师 的 耐心 指导 下 ， 他 顺利 完成 了 论文 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "在导师的耐心指导下，他顺利完成了论文。"
    ),

    Exercise(
        id = "u158_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap karyawan baru akan dibimbing langsung oleh mentor senior.",
        targetHanzi = "每 位 新 员工 都 有 资深 导师 指导 。",
        targetPinyin = "Měi wèi xīn yuángōng dōu yǒu zīshēn dǎoshī zhǐdǎo .",
        wordChips = listOf("每:Měi", "位:wèi", "新:xīn", "员工:yuángōng", "都:dōu", "有:yǒu", "资深:zīshēn", "导师:dǎoshī", "指导:zhǐdǎo", "。:."),
        correctAnswer = "每,位,新,员工,都,有,资深,导师,指导,。",
        illustrationRes = 0,
        audioToSpeak = "每位新员工都有资深导师指导。"
    ),

    Exercise(
        id = "u158_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan ini memiliki lebih dari lima ratus karyawan yang berdedikasi.",
        targetHanzi = "这 家 公司 拥有 五百 多 名 优秀 员工 。",
        targetPinyin = "Zhè jiā gōngsī yōngyǒu wǔbǎi duō míng yōuxiù yuángōng .",
        wordChips = listOf("这:Zhè", "家:jiā", "公司:gōngsī", "拥有:yōngyǒu", "五百:wǔbǎi", "多:duō", "名:míng", "优秀:yōuxiù", "员工:yuángōng", "。:."),
        correctAnswer = "这,家,公司,拥有,五百,多,名,优秀,员工,。",
        audioToSpeak = "这家公司拥有五百多名优秀员工。"
    ),

    Exercise(
        id = "u158_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih atas arahan profesional Anda pada proyek desain ini.",
        targetHanzi = "非常 感谢 您 对 这 个 项目 的 专业 指导 。",
        targetPinyin = "Fēicháng gǎnxiè nín duì zhè ge xiàngmù de zhuānyè zhǐdǎo .",
        wordChips = listOf("非常:Fēicháng", "感谢:gǎnxiè", "您:nín", "对:duì", "这:zhè", "个:ge", "项目:xiàngmù", "的:de", "专业:zhuānyè", "指导:zhǐdǎo", "。:."),
        correctAnswer = "非常,感谢,您,对,这,个,项目,的,专业,指导,。",
        audioToSpeak = "非常感谢您对这个项目的专业指导。"
    )
)

val bab158Stage5Part2Exercises = listOf(
    Exercise(
        id = "u158_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主任",
        targetPinyin = "zhǔrèn",
        targetTranslation = "kepala bagian / direktur",
        correctAnswer = "kepala bagian / direktur",
        audioToSpeak = "主任",
        pictureOptions = listOf(
            PictureOption("u158_s5_p2_opt1_1", "kepala bagian / direktur", "", R.drawable.art_work_office, true),
            PictureOption("u158_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u158_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u158_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u158_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组织",
        targetPinyin = "zǔzhī",
        targetTranslation = "mengorganisasi / organisasi",
        correctAnswer = "mengorganisasi / organisasi",
        audioToSpeak = "组织",
        pictureOptions = listOf(
            PictureOption("u158_s5_p2_opt2_1", "mengorganisasi / organisasi", "", R.drawable.art_two_friends, true),
            PictureOption("u158_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u158_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u158_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u158_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s5_p2_m3_1", "主任", "zhǔrèn", "kepala bagian / direktur"),
            MatchPairItem("u158_s5_p2_m3_2", "组织", "zǔzhī", "mengorganisasi / organisasi"),
            MatchPairItem("u158_s5_p2_m3_3", "员工", "yuángōng", "karyawan / staf"),
            MatchPairItem("u158_s5_p2_m3_4", "指导", "zhǐdǎo", "membimbing / mengarahkan")
        )
    ),

    Exercise(
        id = "u158_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala bagian / direktur",
        sentenceWithBlank = "主任 (________)",
        targetHanzi = "主任",
        targetPinyin = "zhǔrèn",
        correctAnswer = "zhuren",
        keyboardKeys = listOf("z", "h", "u", "r", "e", "n", "i", "y", "a", "g", "o", "d"),
        audioToSpeak = "主任"
    ),

    Exercise(
        id = "u158_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengorganisasi / organisasi",
        sentenceWithBlank = "组织 (________)",
        targetHanzi = "组织",
        targetPinyin = "zǔzhī",
        correctAnswer = "zuzhi",
        keyboardKeys = listOf("z", "u", "h", "i", "r", "e", "n", "y", "a", "g", "o", "d"),
        audioToSpeak = "组织"
    ),

    Exercise(
        id = "u158_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王 主任 正在 办公室 审阅 下 季度 的 工作 方案 。",
        targetPinyin = "Wáng zhǔrèn zhèngzài bàngōngshì shěnyuè xià jìdù de gōngzuò fāng'àn .",
        targetTranslation = "Kepala Bagian Wang sedang meninjau rancangan kerja triwulan depan di ruang kerjanya.",
        correctAnswer = "Wáng zhǔrèn zhèngzài bàngōngshì shěnyuè xià jìdù de gōngzuò fāng'àn .\n王 主任 正在 办公室 审阅 下 季度 的 工作 方案 。",
        options = listOf(
            "Wáng zhǔrèn zhèngzài bàngōngshì shěnyuè xià jìdù de gōngzuò fāng'àn .\n王 主任 正在 办公室 审阅 下 季度 的 工作 方案 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "王主任正在办公室审阅下季度的工作方案。"
    ),

    Exercise(
        id = "u158_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学生会 精心 组织 了 一 场 跨 文化 交流 论坛 。",
        targetPinyin = "Xuéshenghuì jīngxīn zǔzhī le yì chǎng kuà wénhuà jiāoliú lùntán .",
        targetTranslation = "Dewan mahasiswa mengorganisasi dengan cermat sebuah forum pertukaran lintas budaya.",
        correctAnswer = "Xuéshenghuì jīngxīn zǔzhī le yì chǎng kuà wénhuà jiāoliú lùntán .\n学生会 精心 组织 了 一 场 跨 文化 交流 论坛 。",
        options = listOf(
            "Xuéshenghuì jīngxīn zǔzhī le yì chǎng kuà wénhuà jiāoliú lùntán .\n学生会 精心 组织 了 一 场 跨 文化 交流 论坛 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "学生会精心组织了一场跨文化交流论坛。"
    ),

    Exercise(
        id = "u158_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemampuan mengorganisasi dan berkoordinasi sangat penting bagi seorang manajer.",
        targetHanzi = "组织 协调 能力 对 管理者 非常 重要 。",
        targetPinyin = "Zǔzhī xiétiáo nénglì duì guǎnlǐzhě fēicháng zhòngyào .",
        wordChips = listOf("组织:Zǔzhī", "协调:xiétiáo", "能力:nénglì", "对:duì", "管理者:guǎnlǐzhě", "非常:fēicháng", "重要:zhòngyào", "。:."),
        correctAnswer = "组织,协调,能力,对,管理者,非常,重要,。",
        illustrationRes = 0,
        audioToSpeak = "组织协调能力对管理者非常重要。"
    ),

    Exercise(
        id = "u158_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kepala departemen baru saja mengumumkan pembagian tugas pekan ini.",
        targetHanzi = "部门 主任 刚刚 宣布 了 本周 分工 。",
        targetPinyin = "Bùmén zhǔrèn gānggāng xuānbù le běnzhōu fēngōng .",
        wordChips = listOf("部门:Bùmén", "主任:zhǔrèn", "刚刚:gānggāng", "宣布:xuānbù", "了:le", "本周:běnzhōu", "分工:fēngōng", "。:."),
        correctAnswer = "部门,主任,刚刚,宣布,了,本周,分工,。",
        audioToSpeak = "部门主任刚刚宣布了本周分工。"
    ),

    Exercise(
        id = "u158_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Organisasi nirlaba ini aktif membantu pendidikan anak-anak di daerah terpencil.",
        targetHanzi = "这 个 公益 组织 长期 支持 乡村 教育 。",
        targetPinyin = "Zhè ge gōngyì zǔzhī chángqī zhīchí xiāngcūn jiàoyù .",
        wordChips = listOf("这:Zhè", "个:ge", "公益:gōngyì", "组织:zǔzhī", "长期:chángqī", "支持:zhīchí", "乡村:xiāngcūn", "教育:jiàoyù", "。:."),
        correctAnswer = "这,个,公益,组织,长期,支持,乡村,教育,。",
        audioToSpeak = "这个公益组织长期支持乡村教育。"
    )
)
