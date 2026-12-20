package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 66: Rekrutmen, Wawancara & Awal Karier - STAGE 4
// =========================================================================

val bab66Stage4Part1Exercises = listOf(
    Exercise(
        id = "u66_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "条件",
        targetPinyin = "tiáojiàn",
        targetTranslation = "syarat / kondisi",
        correctAnswer = "syarat / kondisi",
        audioToSpeak = "条件",
        pictureOptions = listOf(
            PictureOption("u66_s4_p1_opt1_1", "syarat / kondisi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u66_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u66_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u66_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u66_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kualifikasi akademiknya sepenuhnya memenuhi persyaratan posisi ini.",
        targetHanzi = "她 的 学历 和 经验 完全 符合 招聘 条件",
        targetPinyin = "Tā de xuélì hé jīngyàn wánquán fúhé zhāopìn tiáojiàn",
        wordChips = listOf("她:Tā", "的:de", "学历:xuélì", "和:hé", "经验:jīngyàn", "完全:wánquán", "符合:fúhé", "招聘:zhāopìn", "条件:tiáojiàn"),
        correctAnswer = "她,的,学历,和,经验,完全,符合,招聘,条件",
        audioToSpeak = "她的学历和经验完全符合招聘条件。"
    ),

    Exercise(
        id = "u66_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s4_p1_m3_1", "条件", "tiáojiàn", "syarat / kondisi"),
            MatchPairItem("u66_s4_p1_m3_2", "应聘", "yìngpìn", "melamar pekerjaan"),
            MatchPairItem("u66_s4_p1_m3_3", "符合", "fúhé", "memenuhi / sesuai"),
            MatchPairItem("u66_s4_p1_m3_4", "职位", "zhíwèi", "jabatan / posisi")
        )
    ),

    Exercise(
        id = "u66_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "syarat / kondisi",
        sentenceWithBlank = "条件 (________)",
        targetHanzi = "条件",
        targetPinyin = "tiáojiàn",
        correctAnswer = "tiaojian",
        keyboardKeys = listOf("t", "i", "a", "o", "j", "n", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "条件"
    ),

    Exercise(
        id = "u66_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak lulusan universitas datang melamar posisi penerjemah ini.",
        targetHanzi = "许多 大学 毕业生 来 应聘 这份 翻译 职位",
        targetPinyin = "Xǔduō dàxué bìyèshēng lái yìngpìn zhèfèn fānyì zhíwèi",
        wordChips = listOf("许多:Xǔduō", "大学:dàxué", "毕业生:bìyèshēng", "来:lái", "应聘:yìngpìn", "这份:zhèfèn", "翻译:fānyì", "职位:zhíwèi"),
        correctAnswer = "许多,大学,毕业生,来,应聘,这份,翻译,职位",
        illustrationRes = 0,
        audioToSpeak = "许多大学毕业生来应聘这份翻译职位。"
    ),

    Exercise(
        id = "u66_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 顺利 应聘 到 了 那家 国际 公司 的 职位 。",
        targetPinyin = "Tā shùnlì yìngpìn dào le nàjiā guójì gōngsī de zhíwèi .",
        targetTranslation = "Dia berhasil melamar pekerjaan impiannya di perusahaan internasional.",
        correctAnswer = "Tā shùnlì yìngpìn dào le nàjiā guójì gōngsī de zhíwèi .\n她 顺利 应聘 到 了 那家 国际 公司 的 职位 。",
        options = listOf(
            "Tā shùnlì yìngpìn dào le nàjiā guójì gōngsī de zhíwèi .\n她 顺利 应聘 到 了 那家 国际 公司 的 职位 。",
            "Tā tíqián yùdìng hǎo le nàjiā hǎijǐng jiǔdiàn de fángjiān .\n她 提前 预订 好 了 那家 海景 酒店 的 房间 。",
            "Tā zǐxì zhěnglǐ wán le zìjǐ shūfáng shūjià de túshū .\n她 仔细 整理 完 了 自己 书房 书架 的 图书 。"
        ),
        audioToSpeak = "她顺利应聘到了那家国际公司的职位。"
    ),

    Exercise(
        id = "u66_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应聘",
        targetPinyin = "yìngpìn",
        targetTranslation = "melamar pekerjaan",
        correctAnswer = "melamar pekerjaan",
        audioToSpeak = "应聘",
        pictureOptions = listOf(
            PictureOption("u66_s4_p1_opt7_1", "melamar pekerjaan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u66_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u66_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u66_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u66_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melamar pekerjaan",
        sentenceWithBlank = "应聘 (________)",
        targetHanzi = "应聘",
        targetPinyin = "yìngpìn",
        correctAnswer = "yingpin",
        keyboardKeys = listOf("y", "i", "n", "g", "p", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "应聘"
    ),

    Exercise(
        id = "u66_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kondisi kerja dan fasilitas di kantor baru ini sangat baik.",
        targetHanzi = "这间 新 办公室 的 工作 条件 非常 好",
        targetPinyin = "Zhèjiān xīn bàngōngshì de gōngzuò tiáojiàn fēicháng hǎo",
        wordChips = listOf("这间:Zhèjiān", "新:xīn", "办公室:bàngōngshì", "的:de", "工作:gōngzuò", "条件:tiáojiàn", "非常:fēicháng", "好:hǎo"),
        correctAnswer = "这间,新,办公室,的,工作,条件,非常,好",
        audioToSpeak = "这间新办公室的工作条件非常好。"
    ),

    Exercise(
        id = "u66_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s4_p1_m10_1", "条件", "tiáojiàn", "syarat / kondisi"),
            MatchPairItem("u66_s4_p1_m10_2", "应聘", "yìngpìn", "melamar pekerjaan"),
            MatchPairItem("u66_s4_p1_m10_3", "学历", "xuélì", "latar pendidikan"),
            MatchPairItem("u66_s4_p1_m10_4", "办公室", "bàngōngshì", "kantor")
        )
    )
)

val bab66Stage4Part2Exercises = listOf(
    Exercise(
        id = "u66_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用于",
        targetPinyin = "yòngyú",
        targetTranslation = "digunakan untuk",
        correctAnswer = "digunakan untuk",
        audioToSpeak = "用于",
        pictureOptions = listOf(
            PictureOption("u66_s4_p2_opt1_1", "digunakan untuk", "", R.drawable.art_edu_study, true),
            PictureOption("u66_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u66_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u66_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u66_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dana beasiswa ini khusus digunakan untuk mendukung penelitian mahasiswa.",
        targetHanzi = "这笔 资金 专门 用于 支持 大学生 研究",
        targetPinyin = "Zhèbǐ zījīn zhuānmén yòngyú zhīchí dàxuéshēng yánjiū",
        wordChips = listOf("这笔:Zhèbǐ", "资金:zījīn", "专门:zhuānmén", "用于:yòngyú", "支持:zhīchí", "大学生:dàxuéshēng", "研究:yánjiū"),
        correctAnswer = "这笔,资金,专门,用于,支持,大学生,研究",
        audioToSpeak = "这笔资金专门用于支持大学生研究。"
    ),

    Exercise(
        id = "u66_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s4_p2_m3_1", "用于", "yòngyú", "digunakan untuk"),
            MatchPairItem("u66_s4_p2_m3_2", "招聘", "zhāopìn", "merekrut / lowongan"),
            MatchPairItem("u66_s4_p2_m3_3", "资金", "zījīn", "dana"),
            MatchPairItem("u66_s4_p2_m3_4", "人才", "réncái", "talenta / SDM unggul")
        )
    ),

    Exercise(
        id = "u66_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "digunakan untuk",
        sentenceWithBlank = "用于 (________)",
        targetHanzi = "用于",
        targetPinyin = "yòngyú",
        correctAnswer = "yongyu",
        keyboardKeys = listOf("y", "o", "n", "g", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "用于"
    ),

    Exercise(
        id = "u66_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Universitas mengadakan bursa lowongan kerja musim semi bagi lulusan.",
        targetHanzi = "大学 为 毕业生 举办 了 春季 招聘会",
        targetPinyin = "Dàxué wèi bìyèshēng jǔbàn le chūnjì zhāopìnhuì",
        wordChips = listOf("大学:Dàxué", "为:wèi", "毕业生:bìyèshēng", "举办:jǔbàn", "了:le", "春季:chūnjì", "招聘会:zhāopìnhuì"),
        correctAnswer = "大学,为,毕业生,举办,了,春季,招聘会",
        illustrationRes = 0,
        audioToSpeak = "大学为毕业生举办了春季招聘会。"
    ),

    Exercise(
        id = "u66_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 公司 正在 招聘 几位 软件 工程师 。",
        targetPinyin = "Wǒmen gōngsī zhèngzài zhāopìn jǐwèi ruǎnjiàn gōngchéngshī .",
        targetTranslation = "Perusahaan kami sedang merekrut beberapa insinyur perangkat lunak.",
        correctAnswer = "Wǒmen gōngsī zhèngzài zhāopìn jǐwèi ruǎnjiàn gōngchéngshī .\n我们 公司 正在 招聘 几位 软件 工程师 。",
        options = listOf(
            "Wǒmen gōngsī zhèngzài zhāopìn jǐwèi ruǎnjiàn gōngchéngshī .\n我们 公司 正在 招聘 几位 软件 工程师 。",
            "Wǒmen xuéxiào zhèngzài jǔxíng yìchǎng zúqiú yǒuyìsài .\n我们 学校 正在 举行 一场 足球 友谊赛 。",
            "Wǒmen shèqū zhèngzài jiànshè yízuò xiàndài túshūguǎn .\n我们 社区 正在 建设 一座 现代 图书馆 。"
        ),
        audioToSpeak = "我们公司正在招聘几位软件工程师。"
    ),

    Exercise(
        id = "u66_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招聘",
        targetPinyin = "zhāopìn",
        targetTranslation = "merekrut / lowongan",
        correctAnswer = "merekrut / lowongan",
        audioToSpeak = "招聘",
        pictureOptions = listOf(
            PictureOption("u66_s4_p2_opt7_1", "merekrut / lowongan", "", R.drawable.art_two_friends, true),
            PictureOption("u66_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u66_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u66_s4_p2_opt7_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u66_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekrut / lowongan",
        sentenceWithBlank = "招聘 (________)",
        targetHanzi = "招聘",
        targetPinyin = "zhāopìn",
        correctAnswer = "zhaopin",
        keyboardKeys = listOf("z", "h", "a", "o", "p", "i", "n", "e", "u", "b", "d", "g"),
        audioToSpeak = "招聘"
    ),

    Exercise(
        id = "u66_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ruangan luas ini digunakan untuk mengadakan pelatihan pegawai baru.",
        targetHanzi = "这间 大 教室 用于 举办 新 员工 培训",
        targetPinyin = "Zhèjiān dà jiàoshì yòngyú jǔbàn xīn yuángōng péixùn",
        wordChips = listOf("这间:Zhèjiān", "大:dà", "教室:jiàoshì", "用于:yòngyú", "举办:jǔbàn", "新:xīn", "员工:yuángōng", "培训:péixùn"),
        correctAnswer = "这间,大,教室,用于,举办,新,员工,培训",
        audioToSpeak = "这间大教室用于举办新员工培训。"
    ),

    Exercise(
        id = "u66_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s4_p2_m10_1", "条件", "tiáojiàn", "syarat / kondisi"),
            MatchPairItem("u66_s4_p2_m10_2", "应聘", "yìngpìn", "melamar kerja"),
            MatchPairItem("u66_s4_p2_m10_3", "用于", "yòngyú", "digunakan untuk"),
            MatchPairItem("u66_s4_p2_m10_4", "招聘", "zhāopìn", "merekrut")
        )
    )
)
