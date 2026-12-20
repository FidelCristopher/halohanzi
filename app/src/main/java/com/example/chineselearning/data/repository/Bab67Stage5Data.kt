package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 67: Tugas Kantor, Rapat & Kolaborasi Tim - STAGE 5
// =========================================================================

val bab67Stage5Part1Exercises = listOf(
    Exercise(
        id = "u67_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文件",
        targetPinyin = "wénjiàn",
        targetTranslation = "dokumen / berkas",
        correctAnswer = "dokumen / berkas",
        audioToSpeak = "文件",
        pictureOptions = listOf(
            PictureOption("u67_s5_p1_opt1_1", "dokumen / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u67_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u67_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u67_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u67_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokumen penting perusahaan ini harus disimpan dengan sangat aman.",
        targetHanzi = "这份 重要 的 公司 文件 必须 妥善 保存",
        targetPinyin = "Zhèfèn zhòngyào de gōngsī wénjiàn bìxū tuǒshàn bǎocún",
        wordChips = listOf("这份:Zhèfèn", "重要:zhòngyào", "的:de", "公司:gōngsī", "文件:wénjiàn", "必须:bìxū", "妥善:tuǒshàn", "保存:bǎocún"),
        correctAnswer = "这份,重要,的,公司,文件,必须,妥善,保存",
        audioToSpeak = "这份重要的公司文件必须妥善保存。"
    ),

    Exercise(
        id = "u67_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s5_p1_m3_1", "文件", "wénjiàn", "dokumen / berkas"),
            MatchPairItem("u67_s5_p1_m3_2", "项", "xiàng", "satuan proyek / item"),
            MatchPairItem("u67_s5_p1_m3_3", "保存", "bǎocún", "menyimpan"),
            MatchPairItem("u67_s5_p1_m3_4", "技术", "jìshù", "teknologi")
        )
    ),

    Exercise(
        id = "u67_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dokumen / berkas",
        sentenceWithBlank = "文件 (________)",
        targetHanzi = "文件",
        targetPinyin = "wénjiàn",
        correctAnswer = "wenjian",
        keyboardKeys = listOf("w", "e", "n", "j", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "文件"
    ),

    Exercise(
        id = "u67_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami berhasil mengembangkan sebuah teknologi baru yang bermanfaat.",
        targetHanzi = "我们 团队 成功 研发 了 一项 新 技术",
        targetPinyin = "Wǒmen tuánduì chénggōng yánfā le yíxiàng xīn jìshù",
        wordChips = listOf("我们:Wǒmen", "团队:tuánduì", "成功:chénggōng", "研发:yánfā", "了:le", "一项:yíxiàng", "新:xīn", "技术:jìshù"),
        correctAnswer = "我们,团队,成功,研发,了,一项,新,技术",
        illustrationRes = 0,
        audioToSpeak = "我们团队成功研发了一项新技术。"
    ),

    Exercise(
        id = "u67_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 会议 主要 讨论 三项 重要 工作 。",
        targetPinyin = "Jīntiān de huìyì zhǔyào tǎolùn sānxiàng zhòngyào gōngzuò .",
        targetTranslation = "Rapat hari ini membahas tiga agenda pekerjaan yang penting.",
        correctAnswer = "Jīntiān de huìyì zhǔyào tǎolùn sānxiàng zhòngyào gōngzuò .\n今天 的 会议 主要 讨论 三项 重要 工作 。",
        options = listOf(
            "Jīntiān de huìyì zhǔyào tǎolùn sānxiàng zhòngyào gōngzuò .\n今天 的 会议 主要 讨论 三项 重要 工作 。",
            "Jīntiān de cāntīng zhǔyào tuījiàn sāndào tèsè càipǐn .\n今天 的 餐厅 主要 推荐 三道 特色 菜品 。",
            "Jīntiān de zhǎnlǎn zhǔyào zhǎnchū sānfú zhùmíng yóuhuà .\n今天 的 展览 主要 展出 三幅 著名 油画 。"
        ),
        audioToSpeak = "今天的会议主要讨论三项重要工作。"
    ),

    Exercise(
        id = "u67_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "项",
        targetPinyin = "xiàng",
        targetTranslation = "satuan proyek / item",
        correctAnswer = "satuan proyek / item",
        audioToSpeak = "项",
        pictureOptions = listOf(
            PictureOption("u67_s5_p1_opt7_1", "satuan proyek / item", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u67_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u67_s5_p1_opt7_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u67_s5_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u67_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan proyek / item",
        sentenceWithBlank = "项 (________)",
        targetHanzi = "项",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "项"
    ),

    Exercise(
        id = "u67_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah mengirim berkas presentasi rapat ke kotak suratmu.",
        targetHanzi = "我 已经 把 会议 文件 发 到 你 邮箱 了",
        targetPinyin = "Wǒ yǐjīng bǎ huìyì wénjiàn fā dào nǐ yóuxiāng le",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "把:bǎ", "会议:huìyì", "文件:wénjiàn", "发:fā", "到:dào", "你:nǐ", "邮箱:yóuxiāng", "了:le"),
        correctAnswer = "我,已经,把,会议,文件,发,到,你,邮箱,了",
        audioToSpeak = "我已经把会议文件发到你邮箱了。"
    ),

    Exercise(
        id = "u67_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s5_p1_m10_1", "文件", "wénjiàn", "dokumen / berkas"),
            MatchPairItem("u67_s5_p1_m10_2", "项", "xiàng", "satuan proyek / item"),
            MatchPairItem("u67_s5_p1_m10_3", "讨论", "tǎolùn", "mendiskusikan"),
            MatchPairItem("u67_s5_p1_m10_4", "邮箱", "yóuxiāng", "kotak surat email")
        )
    )
)

val bab67Stage5Part2Exercises = listOf(
    Exercise(
        id = "u67_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约会",
        targetPinyin = "yuēhuì",
        targetTranslation = "janji temu / berkencan",
        correctAnswer = "janji temu / berkencan",
        audioToSpeak = "约会",
        pictureOptions = listOf(
            PictureOption("u67_s5_p2_opt1_1", "janji temu / berkencan", "", R.drawable.art_rel_couple, true),
            PictureOption("u67_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u67_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u67_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u67_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini setelah pulang kerja saya ada janji temu penting.",
        targetHanzi = "今天 晚上 下班 后 我 有 一个 重要 约会",
        targetPinyin = "Jīntiān wǎnshang xiàbān hòu wǒ yǒu yíge zhòngyào yuēhuì",
        wordChips = listOf("今天:Jīntiān", "晚上:wǎnshang", "下班:xiàbān", "后:hòu", "我:wǒ", "有:yǒu", "一个:yíge", "重要:zhòngyào", "约会:yuēhuì"),
        correctAnswer = "今天,晚上,下班,后,我,有,一个,重要,约会",
        audioToSpeak = "今天晚上下班后我有一个重要约会。"
    ),

    Exercise(
        id = "u67_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s5_p2_m3_1", "约会", "yuēhuì", "janji temu / kencan"),
            MatchPairItem("u67_s5_p2_m3_2", "支持", "zhīchí", "mendukung"),
            MatchPairItem("u67_s5_p2_m3_3", "下班", "xiàbān", "pulang kerja"),
            MatchPairItem("u67_s5_p2_m3_4", "感谢", "gǎnxiè", "berterima kasih")
        )
    ),

    Exercise(
        id = "u67_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "janji temu / berkencan",
        sentenceWithBlank = "约会 (________)",
        targetHanzi = "约会",
        targetPinyin = "yuēhuì",
        correctAnswer = "yuehui",
        keyboardKeys = listOf("y", "u", "e", "h", "i", "a", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "约会"
    ),

    Exercise(
        id = "u67_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih atas dukungan dan bantuan semua rekan selama ini.",
        targetHanzi = "非常 感谢 各位 同事 一直 以来 的 大力 支持",
        targetPinyin = "Fēicháng gǎnxiè gèwèi tóngshì yìzhí yǐlái de dàlì zhīchí",
        wordChips = listOf("非常:Fēicháng", "感谢:gǎnxiè", "各位:gèwèi", "同事:tóngshì", "一直:yìzhí", "以来:yǐlái", "的:de", "大力:dàlì", "支持:zhīchí"),
        correctAnswer = "非常,感谢,各位,同事,一直,以来,的,大力,支持",
        illustrationRes = 0,
        audioToSpeak = "非常感谢各位同事一直以来的大力支持。"
    ),

    Exercise(
        id = "u67_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "团队 成员 都 十分 支持 她 提出 的 新 方案 。",
        targetPinyin = "Tuánduì chéngyuán dōu shífēn zhīchí tā tíchū de xīn fāng'àn .",
        targetTranslation = "Seluruh tim mendukung penuh usulan inovasi yang dia ajukan.",
        correctAnswer = "Tuánduì chéngyuán dōu shífēn zhīchí tā tíchū de xīn fāng'àn .\n团队 成员 都 十分 支持 她 提出 的 新 方案 。",
        options = listOf(
            "Tuánduì chéngyuán dōu shífēn zhīchí tā tíchū de xīn fāng'àn .\n团队 成员 都 十分 支持 她 提出 的 新 方案 。",
            "Xuéxiào shīshēng dōu shífēn xǐhuan xīn jiànhǎo de tǐyùguǎn .\n学校 师生 都 十分 喜欢 新 建好 的 体育馆 。",
            "Fùjìn jūmín dōu shífēn mǎnyì xīn kāitōng de dìtiěxiàn .\n附近 居民 都 十分 满意 新 开通 的 地铁线 。"
        ),
        audioToSpeak = "团队成员都十分支持她提出的新方案。"
    ),

    Exercise(
        id = "u67_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支持",
        targetPinyin = "zhīchí",
        targetTranslation = "mendukung",
        correctAnswer = "mendukung",
        audioToSpeak = "支持",
        pictureOptions = listOf(
            PictureOption("u67_s5_p2_opt7_1", "mendukung", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u67_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u67_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u67_s5_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u67_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendukung",
        sentenceWithBlank = "支持 (________)",
        targetHanzi = "支持",
        targetPinyin = "zhīchí",
        correctAnswer = "zhichi",
        keyboardKeys = listOf("z", "h", "i", "c", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "支持"
    ),

    Exercise(
        id = "u67_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami saling mendukung dan bahu-membahu menyelesaikan proyek ini.",
        targetHanzi = "我们 互相 支持 共同 完成 了 这项 任务",
        targetPinyin = "Wǒmen hùxiāng zhīchí gòngtóng wánchéng le zhèxiàng rènwu",
        wordChips = listOf("我们:Wǒmen", "互相:hùxiāng", "支持:zhīchí", "共同:gòngtóng", "完成:wánchéng", "了:le", "这项:zhèxiàng", "任务:rènwu"),
        correctAnswer = "我们,互相,支持,共同,完成,了,这项,任务",
        audioToSpeak = "我们互相支持，共同完成了这项任务。"
    ),

    Exercise(
        id = "u67_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s5_p2_m10_1", "文件", "wénjiàn", "dokumen / berkas"),
            MatchPairItem("u67_s5_p2_m10_2", "项", "xiàng", "satuan proyek"),
            MatchPairItem("u67_s5_p2_m10_3", "约会", "yuēhuì", "janji temu"),
            MatchPairItem("u67_s5_p2_m10_4", "支持", "zhīchí", "mendukung")
        )
    )
)
