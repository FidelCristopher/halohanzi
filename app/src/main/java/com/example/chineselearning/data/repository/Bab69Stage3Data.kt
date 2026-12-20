package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 69: Kinerja, Promosi & Profesionalisme - STAGE 3
// =========================================================================

val bab69Stage3Part1Exercises = listOf(
    Exercise(
        id = "u69_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获奖",
        targetPinyin = "huòjiǎng",
        targetTranslation = "meraih penghargaan",
        correctAnswer = "meraih penghargaan",
        audioToSpeak = "获奖",
        pictureOptions = listOf(
            PictureOption("u69_s3_p1_opt1_1", "meraih penghargaan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u69_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u69_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u69_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u69_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya desain inovatif tim kami meraih penghargaan juara pertama.",
        targetHanzi = "我们 团队 的 创新 设计 作品 成功 获奖 了",
        targetPinyin = "Wǒmen tuánduì de chuàngxīn shèjì zuòpǐn chénggōng huòjiǎng le",
        wordChips = listOf("我们:Wǒmen", "团队:tuánduì", "的:de", "创新:chuàngxīn", "设计:shèjì", "作品:zuòpǐn", "成功:chénggōng", "获奖:huòjiǎng", "了:le"),
        correctAnswer = "我们,团队,的,创新,设计,作品,成功,获奖,了",
        audioToSpeak = "我们团队的创新设计作品成功获奖了。"
    ),

    Exercise(
        id = "u69_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s3_p1_m3_1", "获奖", "huòjiǎng", "meraih penghargaan"),
            MatchPairItem("u69_s3_p1_m3_2", "奖", "jiǎng", "penghargaan / hadiah"),
            MatchPairItem("u69_s3_p1_m3_3", "创新", "chuàngxīn", "inovasi"),
            MatchPairItem("u69_s3_p1_m3_4", "优秀", "yōuxiù", "unggul / terbaik")
        )
    ),

    Exercise(
        id = "u69_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih penghargaan",
        sentenceWithBlank = "获奖 (________)",
        targetHanzi = "获奖",
        targetPinyin = "huòjiǎng",
        correctAnswer = "huojiang",
        keyboardKeys = listOf("h", "u", "o", "j", "i", "a", "n", "g", "e", "b", "d", "l"),
        audioToSpeak = "获奖"
    ),

    Exercise(
        id = "u69_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada rapat tahunan dia memenangkan penghargaan karyawan terbaik.",
        targetHanzi = "在 公司 年会 上 她 获得 了 优秀 员工 奖",
        targetPinyin = "Zài gōngsī niánhuì shang tā huòdé le yōuxiù yuángōng jiǎng",
        wordChips = listOf("在:Zài", "公司:gōngsī", "年会:niánhuì", "上:shang", "她:tā", "获得:huòdé", "了:le", "优秀:yōuxiù", "员工:yuángōng", "奖:jiǎng"),
        correctAnswer = "在,公司,年会,上,她,获得,了,优秀,员工,奖",
        illustrationRes = 0,
        audioToSpeak = "在公司年会上她获得了优秀员工奖。"
    ),

    Exercise(
        id = "u69_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "热烈 祝贺 你 在 年度 评比 中 顺利 获奖 ！",
        targetPinyin = "Rèliè zhùhè nǐ zài niándù píngbǐ zhōng shùnlì huòjiǎng !",
        targetTranslation = "Selamat kepadamu atas penghargaan inovasi terbaik tahun ini!",
        correctAnswer = "Rèliè zhùhè nǐ zài niándù píngbǐ zhōng shùnlì huòjiǎng !\n热烈 祝贺 你 在 年度 评比 中 顺利 获奖 ！",
        options = listOf(
            "Rèliè zhùhè nǐ zài niándù píngbǐ zhōng shùnlì huòjiǎng !\n热烈 祝贺 你 在 年度 评比 中 顺利 获奖 ！",
            "Rèliè huānyíng nǐ dào wǒmen xuéxiào cānguān jiāoliú !\n热烈 欢迎 你 到 我们 学校 参观 交流 ！",
            "Zhōngxīn gǎnxiè nǐ zài kùnnan shíkè shēnchū yuánshǒu !\n衷心 感谢 你 在 困难 时刻 伸出 援手 ！"
        ),
        audioToSpeak = "热烈祝贺你在年度评比中顺利获奖！"
    ),

    Exercise(
        id = "u69_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖",
        targetPinyin = "jiǎng",
        targetTranslation = "penghargaan / hadiah",
        correctAnswer = "penghargaan / hadiah",
        audioToSpeak = "奖",
        pictureOptions = listOf(
            PictureOption("u69_s3_p1_opt7_1", "penghargaan / hadiah", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u69_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u69_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u69_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u69_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penghargaan / hadiah",
        sentenceWithBlank = "奖 (________)",
        targetHanzi = "奖",
        targetPinyin = "jiǎng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "奖"
    ),

    Exercise(
        id = "u69_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan memberikan penghargaan khusus bagi tim berprestasi.",
        targetHanzi = "公司 为 表现 出色 的 团队 颁发 了 大 奖",
        targetPinyin = "Gōngsī wèi biǎoxiàn chūsè de tuánduì bānfā le dà jiǎng",
        wordChips = listOf("公司:Gōngsī", "为:wèi", "表现:biǎoxiàn", "出色:chūsè", "的:de", "团队:tuánduì", "颁发:bānfā", "了:le", "大:dà", "奖:jiǎng"),
        correctAnswer = "公司,为,表现,出色,的,团队,颁发,了,大,奖",
        audioToSpeak = "公司为表现出色的团队颁发了大奖。"
    ),

    Exercise(
        id = "u69_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s3_p1_m10_1", "获奖", "huòjiǎng", "meraih penghargaan"),
            MatchPairItem("u69_s3_p1_m10_2", "奖", "jiǎng", "penghargaan / hadiah"),
            MatchPairItem("u69_s3_p1_m10_3", "颁发", "bānfā", "menganugerahkan"),
            MatchPairItem("u69_s3_p1_m10_4", "年会", "niánhuì", "rapat tahunan")
        )
    )
)

val bab69Stage3Part2Exercises = listOf(
    Exercise(
        id = "u69_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖金",
        targetPinyin = "jiǎngjīn",
        targetTranslation = "bonus / hadiah uang",
        correctAnswer = "bonus / hadiah uang",
        audioToSpeak = "奖金",
        pictureOptions = listOf(
            PictureOption("u69_s3_p2_opt1_1", "bonus / hadiah uang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u69_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u69_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u69_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u69_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena kinerja luar biasa tahun ini dia mendapat bonus besar.",
        targetHanzi = "因为 今年 业绩 出色 他 拿到 了 丰厚 奖金",
        targetPinyin = "Yīnwèi jīnnián yèjì chūsè tā nádào le fēnghòu jiǎngjīn",
        wordChips = listOf("因为:Yīnwèi", "今年:jīnnián", "业绩:yèjì", "出色:chūsè", "他:tā", "拿到:nádào", "了:le", "丰厚:fēnghòu", "奖金:jiǎngjīn"),
        correctAnswer = "因为,今年,业绩,出色,他,拿到,了,丰厚,奖金",
        audioToSpeak = "因为今年业绩出色，他拿到了丰厚奖金。"
    ),

    Exercise(
        id = "u69_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s3_p2_m3_1", "奖金", "jiǎngjīn", "bonus / hadiah uang"),
            MatchPairItem("u69_s3_p2_m3_2", "结果", "jiéguǒ", "hasil / akibatnya"),
            MatchPairItem("u69_s3_p2_m3_3", "业绩", "yèjì", "kinerja / capaian"),
            MatchPairItem("u69_s3_p2_m3_4", "满意", "mǎnyì", "puas")
        )
    ),

    Exercise(
        id = "u69_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bonus / hadiah uang",
        sentenceWithBlank = "奖金 (________)",
        targetHanzi = "奖金",
        targetPinyin = "jiǎngjīn",
        correctAnswer = "jiangjin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "奖金"
    ),

    Exercise(
        id = "u69_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hasil evaluasi kinerja kuartal ini membuat seluruh tim puas.",
        targetHanzi = "本季度 绩效 评估 的 结果 让 全队 非常 满意",
        targetPinyin = "Běnjìdù jìxiào pínggū de jiéguǒ ràng quánduì fēicháng mǎnyì",
        wordChips = listOf("本季度:Běnjìdù", "绩效:jìxiào", "评估:pínggū", "的:de", "结果:jiéguǒ", "让:ràng", "全队:quánduì", "非常:fēicháng", "满意:mǎnyì"),
        correctAnswer = "本季度,绩效,评估,的,结果,让,全队,非常,满意",
        illustrationRes = 0,
        audioToSpeak = "本季度绩效评估的结果让全队非常满意。"
    ),

    Exercise(
        id = "u69_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 刻苦 练习 ， 结果 取得 了 最高 分数 。",
        targetPinyin = "Tā měitiān kèkǔ liànxí , jiéguǒ qǔdé le zuìgāo fēnshù .",
        targetTranslation = "Dia belajar setiap hari tanpa henti, hasilnya lolos dengan nilai tertinggi.",
        correctAnswer = "Tā měitiān kèkǔ liànxí , jiéguǒ qǔdé le zuìgāo fēnshù .\n他 每天 刻苦 练习 ， 结果 取得 了 最高 分数 。",
        options = listOf(
            "Tā měitiān kèkǔ liànxí , jiéguǒ qǔdé le zuìgāo fēnshù .\n他 每天 刻苦 练习 ， 结果 取得 了 最高 分数 。",
            "Tā zhōumò xǐhuan páshān , shùnbiàn pāile xǔduō fēngjǐng zhàopiàn .\n他 周末 喜欢 爬山 ， 顺便 拍了 许多 风景 照片 。",
            "Tā wǎnshang tíqián xiūxi , míngtiān zhǔnbèi chéngzuò huǒchē chūchāi .\n他 晚上 提前 休息 ， 明天 准备 乘坐 火车 出差 。"
        ),
        audioToSpeak = "他每天刻苦练习，结果取得了最高分数。"
    ),

    Exercise(
        id = "u69_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结果",
        targetPinyin = "jiéguǒ",
        targetTranslation = "hasil / akibatnya",
        correctAnswer = "hasil / akibatnya",
        audioToSpeak = "结果",
        pictureOptions = listOf(
            PictureOption("u69_s3_p2_opt7_1", "hasil / akibatnya", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u69_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u69_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u69_s3_p2_opt7_4", "istirahat sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u69_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hasil / akibatnya",
        sentenceWithBlank = "结果 (________)",
        targetHanzi = "结果",
        targetPinyin = "jiéguǒ",
        correctAnswer = "jieguo",
        keyboardKeys = listOf("j", "i", "e", "g", "u", "o", "a", "b", "d", "h", "l", "m"),
        audioToSpeak = "结果"
    ),

    Exercise(
        id = "u69_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimanapun hasilnya nanti kita semua telah berupaya maksimal.",
        targetHanzi = "无论 最终 结果 如何 我们 都 已经 尽力 了",
        targetPinyin = "Wúlùn zuìzhōng jiéguǒ rúhé wǒmen dōu yǐjīng jìnlì le",
        wordChips = listOf("无论:Wúlùn", "最终:zuìzhōng", "结果:jiéguǒ", "如何:rúhé", "我们:wǒmen", "都:dōu", "已经:yǐjīng", "尽力:jìnlì", "了:le"),
        correctAnswer = "无论,最终,结果,如何,我们,都,已经,尽力,了",
        audioToSpeak = "无论最终结果如何，我们都已经尽力了。"
    ),

    Exercise(
        id = "u69_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s3_p2_m10_1", "获奖", "huòjiǎng", "meraih penghargaan"),
            MatchPairItem("u69_s3_p2_m10_2", "奖", "jiǎng", "penghargaan"),
            MatchPairItem("u69_s3_p2_m10_3", "奖金", "jiǎngjīn", "bonus uang"),
            MatchPairItem("u69_s3_p2_m10_4", "结果", "jiéguǒ", "hasil / akibatnya")
        )
    )
)
