package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 68: Manajemen, Tanggung Jawab & Kepemimpinan - STAGE 4
// =========================================================================

val bab68Stage4Part1Exercises = listOf(
    Exercise(
        id = "u68_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规定",
        targetPinyin = "guīdìng",
        targetTranslation = "peraturan / menetapkan",
        correctAnswer = "peraturan / menetapkan",
        audioToSpeak = "规定",
        pictureOptions = listOf(
            PictureOption("u68_s4_p1_opt1_1", "peraturan / menetapkan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u68_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u68_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u68_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u68_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap karyawan wajib mematuhi peraturan keselamatan perusahaan.",
        targetHanzi = "每位 员工 都 必须 严格 遵守 公司 规定",
        targetPinyin = "Měiwèi yuángōng dōu bìxū yángé zūnshǒu gōngsī guīdìng",
        wordChips = listOf("每位:Měiwèi", "员工:yuángōng", "都:dōu", "必须:bìxū", "严格:yángé", "遵守:zūnshǒu", "公司:gōngsī", "规定:guīdìng"),
        correctAnswer = "每位,员工,都,必须,严格,遵守,公司,规定",
        audioToSpeak = "每位员工都必须严格遵守公司规定。"
    ),

    Exercise(
        id = "u68_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s4_p1_m3_1", "规定", "guīdìng", "peraturan / menetapkan"),
            MatchPairItem("u68_s4_p1_m3_2", "任何", "rènhé", "apapun / sebarang"),
            MatchPairItem("u68_s4_p1_m3_3", "遵守", "zūnshǒu", "mematuhi"),
            MatchPairItem("u68_s4_p1_m3_4", "困难", "kùnnan", "kesulitan")
        )
    ),

    Exercise(
        id = "u68_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peraturan / menetapkan",
        sentenceWithBlank = "规定 (________)",
        targetHanzi = "规定",
        targetPinyin = "guīdìng",
        correctAnswer = "guiding",
        keyboardKeys = listOf("g", "u", "i", "d", "n", "a", "e", "o", "b", "h", "j", "l"),
        audioToSpeak = "规定"
    ),

    Exercise(
        id = "u68_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi kesulitan apapun kita tidak boleh mudah menyerah.",
        targetHanzi = "无论 遇到 任何 困难 我们 都 不能 放弃",
        targetPinyin = "Wúlùn yùdào rènhé kùnnan wǒmen dōu bùnéng fàngqì",
        wordChips = listOf("无论:Wúlùn", "遇到:yùdào", "任何:rènhé", "困难:kùnnan", "我们:wǒmen", "都:dōu", "不能:bùnéng", "放弃:fàngqì"),
        correctAnswer = "无论,遇到,任何,困难,我们,都,不能,放弃",
        illustrationRes = 0,
        audioToSpeak = "无论遇到任何困难，我们都不能放弃。"
    ),

    Exercise(
        id = "u68_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 大家 有 任何 建议 ， 欢迎 在 会上 提出 。",
        targetPinyin = "Rúguǒ dàjiā yǒu rènhé jiànyì , huānyíng zài huìshàng tíchū .",
        targetTranslation = "Jika memiliki saran apapun silakan sampaikan saat rapat.",
        correctAnswer = "Rúguǒ dàjiā yǒu rènhé jiànyì , huānyíng zài huìshàng tíchū .\n如果 大家 有 任何 建议 ， 欢迎 在 会上 提出 。",
        options = listOf(
            "Rúguǒ dàjiā yǒu rènhé jiànyì , huānyíng zài huìshàng tíchū .\n如果 大家 有 任何 建议 ， 欢迎 在 会上 提出 。",
            "Rúguǒ míngtiān tiānqì fēicháng qínglǎng , wǒmen qù gōngyuán pāizhào .\n如果 明天 天气 非常 晴朗 ， 我们 去 公园 拍照 。",
            "Rúguǒ jīnwǎn zuòyè tíqián zuòwán , dìdi xiǎng kànchǎng diànyǐng .\n如果 今晚 作业 提前 做完 ， 弟弟 想 看场 电影 。"
        ),
        audioToSpeak = "如果大家有任何建议，欢迎在会上提出。"
    ),

    Exercise(
        id = "u68_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "任何",
        targetPinyin = "rènhé",
        targetTranslation = "apapun / sebarang",
        correctAnswer = "apapun / sebarang",
        audioToSpeak = "任何",
        pictureOptions = listOf(
            PictureOption("u68_s4_p1_opt7_1", "apapun / sebarang", "", R.drawable.art_log_question, true),
            PictureOption("u68_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u68_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u68_s4_p1_opt7_4", "jam", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u68_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apapun / sebarang",
        sentenceWithBlank = "任何 (________)",
        targetHanzi = "任何",
        targetPinyin = "rènhé",
        correctAnswer = "renhe",
        keyboardKeys = listOf("r", "e", "n", "h", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "任何"
    ),

    Exercise(
        id = "u68_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sesuai ketentuan perusahaan, berkas harus diserahkan sebelum Jumat.",
        targetHanzi = "按照 公司 规定 材料 必须 在 周五 前 交",
        targetPinyin = "Ànzhào gōngsī guīdìng cáiliào bìxū zài zhōuwǔ qián jiāo",
        wordChips = listOf("按照:Ànzhào", "公司:gōngsī", "规定:guīdìng", "材料:cáiliào", "必须:bìxū", "在:zài", "周五:zhōuwǔ", "前:qián", "交:jiāo"),
        correctAnswer = "按照,公司,规定,材料,必须,在,周五,前,交",
        audioToSpeak = "按照公司规定，材料必须在周五前交。"
    ),

    Exercise(
        id = "u68_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s4_p1_m10_1", "规定", "guīdìng", "peraturan / ketentuan"),
            MatchPairItem("u68_s4_p1_m10_2", "任何", "rènhé", "apapun"),
            MatchPairItem("u68_s4_p1_m10_3", "建议", "jiànyì", "saran"),
            MatchPairItem("u68_s4_p1_m10_4", "放弃", "fàngqì", "menyerah")
        )
    )
)

val bab68Stage4Part2Exercises = listOf(
    Exercise(
        id = "u68_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收听",
        targetPinyin = "shōutīng",
        targetTranslation = "mendengarkan siaran",
        correctAnswer = "mendengarkan siaran",
        audioToSpeak = "收听",
        pictureOptions = listOf(
            PictureOption("u68_s4_p2_opt1_1", "mendengarkan siaran", "", R.drawable.art_body_ear, true),
            PictureOption("u68_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u68_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u68_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u68_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap pagi dalam perjalanan ke kantor dia mendengarkan siaran berita.",
        targetHanzi = "每天 上班 路上 他 都 收听 财经 新闻 广播",
        targetPinyin = "Měitiān shàngbān lùshang tā dōu shōutīng cáijīng xīnwén guǎngbō",
        wordChips = listOf("每天:Měitiān", "上班:shàngbān", "路上:lùshang", "他:tā", "都:dōu", "收听:shōutīng", "财经:cáijīng", "新闻:xīnwén", "广播:guǎngbō"),
        correctAnswer = "每天,上班,路上,他,都,收听,财经,新闻,广播",
        audioToSpeak = "每天上班路上他都收听财经新闻广播。"
    ),

    Exercise(
        id = "u68_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s4_p2_m3_1", "收听", "shōutīng", "mendengarkan siaran"),
            MatchPairItem("u68_s4_p2_m3_2", "说明书", "shuōmíngshū", "buku petunjuk / manual"),
            MatchPairItem("u68_s4_p2_m3_3", "广播", "guǎngbō", "siaran radio"),
            MatchPairItem("u68_s4_p2_m3_4", "步骤", "bùzhòu", "langkah-langkah")
        )
    ),

    Exercise(
        id = "u68_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendengarkan siaran",
        sentenceWithBlank = "收听 (________)",
        targetHanzi = "收听",
        targetPinyin = "shōutīng",
        correctAnswer = "shouting",
        keyboardKeys = listOf("s", "h", "o", "u", "t", "i", "n", "g", "a", "e", "b", "d"),
        audioToSpeak = "收听"
    ),

    Exercise(
        id = "u68_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap baca buku petunjuk secara teliti sebelum mengoperasikan mesin ini.",
        targetHanzi = "操作 这台 机器 前 请 仔细 阅读 说明书",
        targetPinyin = "Cāozuò zhètái jīqì qián qǐng zǐxì yuèdú shuōmíngshū",
        wordChips = listOf("操作:Cāozuò", "这台:zhètái", "机器:jīqì", "前:qián", "请:qǐng", "仔细:zǐxì", "阅读:yuèdú", "说明书:shuōmíngshū"),
        correctAnswer = "操作,这台,机器,前,请,仔细,阅读,说明书",
        illustrationRes = 0,
        audioToSpeak = "操作这台机器前请仔细阅读说明书。"
    ),

    Exercise(
        id = "u68_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "说明书 里 详细 写着 设备 的 安装 步骤 。",
        targetPinyin = "Shuōmíngshū li xiángxì xiězhe shèbèi de ānzhuāng bùzhòu .",
        targetTranslation = "Buku petunjuk menjelaskan langkah pemasangan perangkat dengan rinci.",
        correctAnswer = "Shuōmíngshū li xiángxì xiězhe shèbèi de ānzhuāng bùzhòu .\n说明书 里 详细 写着 设备 的 安装 步骤 。",
        options = listOf(
            "Shuōmíngshū li xiángxì xiězhe shèbèi de ānzhuāng bùzhòu .\n说明书 里 详细 写着 设备 的 安装 步骤 。",
            "Bǐjìběn li zhěngqí jìzhe kètáng de yǔfǎ zhòngdiǎn .\n笔记本 里 整齐 记着 课堂 的 语法 重点 。",
            "Xínglixiāng li zhuāngmǎn chūchāi xūyào de huànxǐ yīfu .\n行李箱 里 装满 出差 需要 的 换洗 衣服 。"
        ),
        audioToSpeak = "说明书里详细写着设备的安装步骤。"
    ),

    Exercise(
        id = "u68_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说明书",
        targetPinyin = "shuōmíngshū",
        targetTranslation = "buku petunjuk / manual",
        correctAnswer = "buku petunjuk / manual",
        audioToSpeak = "说明书",
        pictureOptions = listOf(
            PictureOption("u68_s4_p2_opt7_1", "buku petunjuk / manual", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u68_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u68_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u68_s4_p2_opt7_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u68_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku petunjuk / manual",
        sentenceWithBlank = "说明书 (________)",
        targetHanzi = "说明书",
        targetPinyin = "shuōmíngshū",
        correctAnswer = "shuomingshu",
        keyboardKeys = listOf("s", "h", "u", "o", "m", "i", "n", "g", "a", "e", "b", "d"),
        audioToSpeak = "说明书"
    ),

    Exercise(
        id = "u68_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih pemirsa telah mendengarkan program berita malam ini.",
        targetHanzi = "感谢 各位 听众 收听 今晚 的 新闻 节目",
        targetPinyin = "Gǎnxiè gèwèi tīngzhòng shōutīng jīnwǎn de xīnwén jiémù",
        wordChips = listOf("感谢:Gǎnxiè", "各位:gèwèi", "听众:tīngzhòng", "收听:shōutīng", "今晚:jīnwǎn", "的:de", "新闻:xīnwén", "节目:jiémù"),
        correctAnswer = "感谢,各位,听众,收听,今晚,的,新闻,节目",
        audioToSpeak = "感谢各位听众收听今晚的新闻节目。"
    ),

    Exercise(
        id = "u68_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s4_p2_m10_1", "规定", "guīdìng", "peraturan"),
            MatchPairItem("u68_s4_p2_m10_2", "任何", "rènhé", "apapun"),
            MatchPairItem("u68_s4_p2_m10_3", "收听", "shōutīng", "mendengarkan siaran"),
            MatchPairItem("u68_s4_p2_m10_4", "说明书", "shuōmíngshū", "buku petunjuk")
        )
    )
)
