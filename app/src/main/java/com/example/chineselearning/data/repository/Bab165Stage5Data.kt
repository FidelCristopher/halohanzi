package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage5Part1Exercises = listOf(
    Exercise(
        id = "u165_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "业务",
        targetPinyin = "yèwù",
        targetTranslation = "urusan bisnis / tugas",
        correctAnswer = "urusan bisnis / tugas",
        audioToSpeak = "业务",
        pictureOptions = listOf(
            PictureOption("u165_s5_p1_opt1_1", "urusan bisnis / tugas", "", R.drawable.art_work_office, true),
            PictureOption("u165_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u165_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u165_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u165_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "义务",
        targetPinyin = "yìwù",
        targetTranslation = "kewajiban / sukarela",
        correctAnswer = "kewajiban / sukarela",
        audioToSpeak = "义务",
        pictureOptions = listOf(
            PictureOption("u165_s5_p1_opt2_1", "kewajiban / sukarela", "", R.drawable.art_rel_care, true),
            PictureOption("u165_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u165_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u165_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u165_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s5_p1_m3_1", "业务", "yèwù", "urusan bisnis / tugas"),
            MatchPairItem("u165_s5_p1_m3_2", "义务", "yìwù", "kewajiban / sukarela"),
            MatchPairItem("u165_s5_p1_m3_3", "应当", "yīngdāng", "seharusnya"),
            MatchPairItem("u165_s5_p1_m3_4", "用力", "yònglì", "mengerahkan tenaga")
        )
    ),

    Exercise(
        id = "u165_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urusan bisnis / tugas",
        sentenceWithBlank = "业务 (________)",
        targetHanzi = "业务",
        targetPinyin = "yèwù",
        correctAnswer = "yewu",
        keyboardKeys = listOf("y", "e", "w", "u", "i", "n", "g", "d", "a", "o", "l", "s"),
        audioToSpeak = "业务"
    ),

    Exercise(
        id = "u165_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kewajiban / sukarela",
        sentenceWithBlank = "义务 (________)",
        targetHanzi = "义务",
        targetPinyin = "yìwù",
        correctAnswer = "yiwu",
        keyboardKeys = listOf("y", "i", "w", "u", "e", "n", "g", "d", "a", "o", "l", "s"),
        audioToSpeak = "义务"
    ),

    Exercise(
        id = "u165_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着 国际 业务 迅速 拓展 ， 部门 招聘 了 更 多 翻译 。",
        targetPinyin = "Suízhe guójì yèwù xùnsù tuòzhǎn , bùmén zhāopìn le gèng duō fānyì .",
        targetTranslation = "Seiring pesatnya perluasan bisnis internasional, departemen merekrut lebih banyak penerjemah.",
        correctAnswer = "Suízhe guójì yèwù xùnsù tuòzhǎn , bùmén zhāopìn le gèng duō fānyì .\n随着 国际 业务 迅速 拓展 ， 部门 招聘 了 更 多 翻译 。",
        options = listOf(
            "Suízhe guójì yèwù xùnsù tuòzhǎn , bùmén zhāopìn le gèng duō fānyì .\n随着 国际 业务 迅速 拓展 ， 部门 招聘 了 更 多 翻译 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "随着国际业务迅速拓展，部门招聘了更多翻译。"
    ),

    Exercise(
        id = "u165_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "保护 自然 环境 是 每 一 位 公民 共同 的 义务 。",
        targetPinyin = "Bǎohù zìrán huánjìng shì měi yí wèi gōngmín gòngtóng de yìwù .",
        targetTranslation = "Melindungi lingkungan alam adalah kewajiban bersama setiap warga negara.",
        correctAnswer = "Bǎohù zìrán huánjìng shì měi yí wèi gōngmín gòngtóng de yìwù .\n保护 自然 环境 是 每 一 位 公民 共同 的 义务 。",
        options = listOf(
            "Bǎohù zìrán huánjìng shì měi yí wèi gōngmín gòngtóng de yìwù .\n保护 自然 环境 是 每 一 位 公民 共同 的 义务 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "保护自然环境是每一位公民共同的义务。"
    ),

    Exercise(
        id = "u165_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia secara sukarela membantu mengajari anak-anak di komunitas membaca setiap akhir pekan.",
        targetHanzi = "她 每 周末 义务 辅导 社区 孩子 阅读 。",
        targetPinyin = "Tā měi zhōumò yìwù fǔdǎo shèqū háizi yuèdú .",
        wordChips = listOf("她:Tā", "每:měi", "周末:zhōumò", "义务:yìwù", "辅导:fǔdǎo", "社区:shèqū", "孩子:háizi", "阅读:yuèdú", "。:."),
        correctAnswer = "她,每,周末,义务,辅导,社区,孩子,阅读,。",
        illustrationRes = 0,
        audioToSpeak = "她每周末义务辅导社区孩子阅读。"
    ),

    Exercise(
        id = "u165_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia menguasai alur tugas pekerjaannya dengan sangat cekatan dan profesional.",
        targetHanzi = "他 对 部门 的 核心 业务 非常 熟悉 。",
        targetPinyin = "Tā duì bùmén de héxīn yèwù fēicháng shúxī .",
        wordChips = listOf("他:Tā", "对:duì", "部门:bùmén", "的:de", "核心:héxīn", "业务:yèwù", "非常:fēicháng", "熟悉:shúxī", "。:."),
        correctAnswer = "他,对,部门,的,核心,业务,非常,熟悉,。",
        audioToSpeak = "他对部门的核心业务非常熟悉。"
    ),

    Exercise(
        id = "u165_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap karyawan punya hak sekaligus kewajiban menjaga nama baik perusahaan.",
        targetHanzi = "员工 有 义务 维护 公司 的 良好 声誉 。",
        targetPinyin = "Yuángōng yǒu yìwù wéihù gōngsī de liánghǎo shēngyù .",
        wordChips = listOf("员工:Yuángōng", "有:yǒu", "义务:yìwù", "维护:wéihù", "公司:gōngsī", "的:de", "良好:liánghǎo", "声誉:shēngyù", "。:."),
        correctAnswer = "员工,有,义务,维护,公司,的,良好,声誉,。",
        audioToSpeak = "员工有义务维护公司的良好声誉。"
    )
)

val bab165Stage5Part2Exercises = listOf(
    Exercise(
        id = "u165_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应当",
        targetPinyin = "yīngdāng",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应当",
        pictureOptions = listOf(
            PictureOption("u165_s5_p2_opt1_1", "seharusnya", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u165_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u165_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u165_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u165_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用力",
        targetPinyin = "yònglì",
        targetTranslation = "mengerahkan tenaga",
        correctAnswer = "mengerahkan tenaga",
        audioToSpeak = "用力",
        pictureOptions = listOf(
            PictureOption("u165_s5_p2_opt2_1", "mengerahkan tenaga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u165_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u165_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u165_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u165_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s5_p2_m3_1", "应当", "yīngdāng", "seharusnya"),
            MatchPairItem("u165_s5_p2_m3_2", "用力", "yònglì", "mengerahkan tenaga"),
            MatchPairItem("u165_s5_p2_m3_3", "业务", "yèwù", "urusan bisnis / tugas"),
            MatchPairItem("u165_s5_p2_m3_4", "义务", "yìwù", "kewajiban / sukarela")
        )
    ),

    Exercise(
        id = "u165_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seharusnya",
        sentenceWithBlank = "应当 (________)",
        targetHanzi = "应当",
        targetPinyin = "yīngdāng",
        correctAnswer = "yingdang",
        keyboardKeys = listOf("y", "i", "n", "g", "d", "a", "o", "l", "e", "w", "u", "s"),
        audioToSpeak = "应当"
    ),

    Exercise(
        id = "u165_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengerahkan tenaga",
        sentenceWithBlank = "用力 (________)",
        targetHanzi = "用力",
        targetPinyin = "yònglì",
        correctAnswer = "yongli",
        keyboardKeys = listOf("y", "o", "n", "g", "l", "i", "d", "a", "e", "w", "u", "s"),
        audioToSpeak = "用力"
    ),

    Exercise(
        id = "u165_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "职场 人 应当 遵守 职业 道德 ， 诚实 守信 地 完成 工作 。",
        targetPinyin = "Zhíchǎng rén yīngdāng zūnshǒu zhíyè dàodé , chéngshí shǒuxìn de wánchéng gōngzuò .",
        targetTranslation = "Para profesional seharusnya mematuhi etika kerja dan menyelesaikan tugas dengan jujur dan amanah.",
        correctAnswer = "Zhíchǎng rén yīngdāng zūnshǒu zhíyè dàodé , chéngshí shǒuxìn de wánchéng gōngzuò .\n职场 人 应当 遵守 职业 道德 ， 诚实 守信 地 完成 工作 。",
        options = listOf(
            "Zhíchǎng rén yīngdāng zūnshǒu zhíyè dàodé , chéngshí shǒuxìn de wánchéng gōngzuò .\n职场 人 应当 遵守 职业 道德 ， 诚实 守信 地 完成 工作 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "职场人应当遵守职业道德，诚实守信地完成工作。"
    ),

    Exercise(
        id = "u165_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 扇 木门 有点儿 紧 ， 需要 稍微 用力 推 一下 。",
        targetPinyin = "Zhè shàn mùmén yǒudiǎnr jǐn , xūyào shāowēi yònglì tuī yíxià .",
        targetTranslation = "Pintu kayu ini agak seret, perlu sedikit mengerahkan tenaga untuk mendorongnya.",
        correctAnswer = "Zhè shàn mùmén yǒudiǎnr jǐn , xūyào shāowēi yònglì tuī yíxià .\n这 扇 木门 有点儿 紧 ， 需要 稍微 用力 推 一下 。",
        options = listOf(
            "Zhè shàn mùmén yǒudiǎnr jǐn , xūyào shāowēi yònglì tuī yíxià .\n这 扇 木门 有点儿 紧 ， 需要 稍微 用力 推 一下 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这扇木门有点儿紧，需要稍微用力推一下。"
    ),

    Exercise(
        id = "u165_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berdiskusi dalam tim, kita seharusnya saling menghormati pendapat yang berbeda.",
        targetHanzi = "讨论 问题 时 我们 应当 尊重 不同 意见 。",
        targetPinyin = "Tǎolùn wèntí shí wǒmen yīngdāng zūnzhòng bùtóng yìjiàn .",
        wordChips = listOf("讨论:Tǎolùn", "问题:wèntí", "时:shí", "我们:wǒmen", "应当:yīngdāng", "尊重:zūnzhòng", "不同:bùtóng", "意见:yìjiàn", "。:."),
        correctAnswer = "讨论,问题,时,我们,应当,尊重,不同,意见,。",
        illustrationRes = 0,
        audioToSpeak = "讨论问题时我们应当尊重不同意见。"
    ),

    Exercise(
        id = "u165_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang seharusnya menghargai waktu dan menyusun jadwal secara teratur.",
        targetHanzi = "大家 都 应当 珍惜 时间 合理 规划 。",
        targetPinyin = "Dàjiā dōu yīngdāng zhēnxī shíjiān hélǐ guīhuà .",
        wordChips = listOf("大家:Dàjiā", "都:dōu", "应当:yīngdāng", "珍惜:zhēnxī", "时间:shíjiān", "合理:hélǐ", "规划:guīhuà", "。:."),
        correctAnswer = "大家,都,应当,珍惜,时间,合理,规划,。",
        audioToSpeak = "大家都应当珍惜时间合理规划。"
    ),

    Exercise(
        id = "u165_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan menekan layar terlalu keras agar tidak merusak panel kaca.",
        targetHanzi = "操作 屏幕 时 请 不要 太 用力 按压 。",
        targetPinyin = "Cāozuò píngmù shí qǐng búyào tài yònglì ànyā .",
        wordChips = listOf("操作:Cāozuò", "屏幕:píngmù", "时:shí", "请:qǐng", "不要:búyào", "太:tài", "用力:yònglì", "按压:ànyā", "。:."),
        correctAnswer = "操作,屏幕,时,请,不要,太,用力,按压,。",
        audioToSpeak = "操作屏幕时请不要太用力按压。"
    )
)
