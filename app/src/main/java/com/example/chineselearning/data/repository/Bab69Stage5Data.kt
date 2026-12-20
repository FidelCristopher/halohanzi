package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 69: Kinerja, Promosi & Profesionalisme - STAGE 5
// =========================================================================

val bab69Stage5Part1Exercises = listOf(
    Exercise(
        id = "u69_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抬头",
        targetPinyin = "táitóu",
        targetTranslation = "mengangkat kepala",
        correctAnswer = "mengangkat kepala",
        audioToSpeak = "抬头",
        pictureOptions = listOf(
            PictureOption("u69_s5_p1_opt1_1", "mengangkat kepala", "", R.drawable.art_body_face, true),
            PictureOption("u69_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u69_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u69_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar ada yang mengetuk pintu dia mengangkat kepala melihatnya.",
        targetHanzi = "听见 敲门声 他 抬头 往 门口 看 了 一眼",
        targetPinyin = "Tīngjiàn qiāoménshēng tā táitóu wǎng ménkǒu kàn le yìyǎn",
        wordChips = listOf("听见:Tīngjiàn", "敲门声:qiāoménshēng", "他:tā", "抬头:táitóu", "往:wǎng", "门口:ménkǒu", "看:kàn", "了:le", "一眼:yìyǎn"),
        correctAnswer = "听见,敲门声,他,抬头,往,门口,看,了,一眼",
        audioToSpeak = "听见敲门声，他抬头往门口看了一眼。"
    ),

    Exercise(
        id = "u69_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s5_p1_m3_1", "抬头", "táitóu", "mengangkat kepala"),
            MatchPairItem("u69_s5_p1_m3_2", "提出", "tíchū", "mengajukan / mengusulkan"),
            MatchPairItem("u69_s5_p1_m3_3", "建议", "jiànyì", "saran / usulan"),
            MatchPairItem("u69_s5_p1_m3_4", "门口", "ménkǒu", "pintu masuk")
        )
    ),

    Exercise(
        id = "u69_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengangkat kepala",
        sentenceWithBlank = "抬头 (________)",
        targetHanzi = "抬头",
        targetPinyin = "táitóu",
        correctAnswer = "taitou",
        keyboardKeys = listOf("t", "a", "i", "o", "u", "e", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "抬头"
    ),

    Exercise(
        id = "u69_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam rapat hari ini dia mengajukan banyak saran yang bernas.",
        targetHanzi = "今天 会上 她 提出 了 许多 宝贵 的 建议",
        targetPinyin = "Jīntiān huìshàng tā tíchū le xǔduō bǎoguì de jiànyì",
        wordChips = listOf("今天:Jīntiān", "会上:huìshàng", "她:tā", "提出:tíchū", "了:le", "许多:xǔduō", "宝贵:bǎoguì", "的:de", "建议:jiànyì"),
        correctAnswer = "今天,会上,她,提出,了,许多,宝贵,的,建议",
        illustrationRes = 0,
        audioToSpeak = "今天会上她提出了许多宝贵的建议。"
    ),

    Exercise(
        id = "u69_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 久 了 要 抬头 远望 保护 眼睛 。",
        targetPinyin = "Gōngzuò jiǔ le yào táitóu yuǎnwàng bǎohù yǎnjing .",
        targetTranslation = "Setelah bekerja lama sebaiknya menengadah memandang jauh mengistirahatkan mata.",
        correctAnswer = "Gōngzuò jiǔ le yào táitóu yuǎnwàng bǎohù yǎnjing .\n工作 久 了 要 抬头 远望 保护 眼睛 。",
        options = listOf(
            "Gōngzuò jiǔ le yào táitóu yuǎnwàng bǎohù yǎnjing .\n工作 久 了 要 抬头 远望 保护 眼睛 。",
            "Yùndòng wán le yào jíshí hēshuǐ bǔchōng shuǐfèn .\n运动 完 了 要 及时 喝水 补充 水分 。",
            "Fàngjià dào le yào huíjiā péibàn fùmǔ liáotiān .\n放假 到 了 要 回家 陪伴 父母 聊天 。"
        ),
        audioToSpeak = "工作久了要抬头远望保护眼睛。"
    ),

    Exercise(
        id = "u69_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提出",
        targetPinyin = "tíchū",
        targetTranslation = "mengajukan / mengusulkan",
        correctAnswer = "mengajukan / mengusulkan",
        audioToSpeak = "提出",
        pictureOptions = listOf(
            PictureOption("u69_s5_p1_opt7_1", "mengajukan / mengusulkan", "", R.drawable.art_person_guru, true),
            PictureOption("u69_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u69_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u69_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u69_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengajukan / mengusulkan",
        sentenceWithBlank = "提出 (________)",
        targetHanzi = "提出",
        targetPinyin = "tíchū",
        correctAnswer = "tichu",
        keyboardKeys = listOf("t", "i", "c", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "提出"
    ),

    Exercise(
        id = "u69_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelanggan mengajukan persyaratan baru terhadap jadwal pengiriman barang.",
        targetHanzi = "客户 对 交货 时间 提出 了 新 的 要求",
        targetPinyin = "Kèhù duì jiāohuò shíjiān tíchū le xīn de yāoqiú",
        wordChips = listOf("客户:Kèhù", "对:duì", "交货:jiāohuò", "时间:shíjiān", "提出:tíchū", "了:le", "新:xīn", "的:de", "要求:yāoqiú"),
        correctAnswer = "客户,对,交货,时间,提出,了,新,的,要求",
        audioToSpeak = "客户对交货时间提出了新的要求。"
    ),

    Exercise(
        id = "u69_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s5_p1_m10_1", "抬头", "táitóu", "mengangkat kepala"),
            MatchPairItem("u69_s5_p1_m10_2", "提出", "tíchū", "mengajukan / mengusulkan"),
            MatchPairItem("u69_s5_p1_m10_3", "要求", "yāoqiú", "persyaratan / tuntutan"),
            MatchPairItem("u69_s5_p1_m10_4", "客户", "kèhù", "pelanggan / klien")
        )
    )
)

val bab69Stage5Part2Exercises = listOf(
    Exercise(
        id = "u69_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "效果",
        targetPinyin = "xiàoguǒ",
        targetTranslation = "efek / hasil",
        correctAnswer = "efek / hasil",
        audioToSpeak = "效果",
        pictureOptions = listOf(
            PictureOption("u69_s5_p2_opt1_1", "efek / hasil", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u69_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u69_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u69_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u69_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Metode pelatihan praktis ini memberikan hasil peningkatan yang sangat nyata.",
        targetHanzi = "这种 实践 培训 方法 的 效果 非常 明显",
        targetPinyin = "Zhèzhǒng shíjiàn péixùn fāngfǎ de xiàoguǒ fēicháng míngxiǎn",
        wordChips = listOf("这种:Zhèzhǒng", "实践:shíjiàn", "培训:péixùn", "方法:fāngfǎ", "的:de", "效果:xiàoguǒ", "非常:fēicháng", "明显:míngxiǎn"),
        correctAnswer = "这种,实践,培训,方法,的,效果,非常,明显",
        audioToSpeak = "这种实践培训方法的效果非常明显。"
    ),

    Exercise(
        id = "u69_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s5_p2_m3_1", "效果", "xiàoguǒ", "efek / hasil"),
            MatchPairItem("u69_s5_p2_m3_2", "有效", "yǒuxiào", "efektif / berlaku"),
            MatchPairItem("u69_s5_p2_m3_3", "明显", "míngxiǎn", "nyata / jelas"),
            MatchPairItem("u69_s5_p2_m3_4", "措施", "cuòshī", "langkah / tindakan")
        )
    ),

    Exercise(
        id = "u69_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "efek / hasil",
        sentenceWithBlank = "效果 (________)",
        targetHanzi = "效果",
        targetPinyin = "xiàoguǒ",
        correctAnswer = "xiaoguo",
        keyboardKeys = listOf("x", "i", "a", "o", "g", "u", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "效果"
    ),

    Exercise(
        id = "u69_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita perlu mengambil langkah efektif untuk menekan biaya operasional.",
        targetHanzi = "我们 必须 采取 有效 措施 降低 运营 成本",
        targetPinyin = "Wǒmen bìxū cǎiqǔ yǒuxiào cuòshī jiàngdī yùnyíng chéngběn",
        wordChips = listOf("我们:Wǒmen", "必须:bìxū", "采取:cǎiqǔ", "有效:yǒuxiào", "措施:cuòshī", "降低:jiàngdī", "运营:yùnyíng", "成本:chéngběn"),
        correctAnswer = "我们,必须,采取,有效,措施,降低,运营,成本",
        illustrationRes = 0,
        audioToSpeak = "我们必须采取有效措施降低运营成本。"
    ),

    Exercise(
        id = "u69_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这张 会员卡 在 一年 之内 都是 有效 的 。",
        targetPinyin = "Zhèzhāng huìyuánkǎ zài yìnián zhīnèi dōushì yǒuxiào de .",
        targetTranslation = "Kartu anggota ini berlaku selama satu tahun sejak tanggal diterbitkan.",
        correctAnswer = "Zhèzhāng huìyuánkǎ zài yìnián zhīnèi dōushì yǒuxiào de .\n这张 会员卡 在 一年 之内 都是 有效 的 。",
        options = listOf(
            "Zhèzhāng huìyuánkǎ zài yìnián zhīnèi dōushì yǒuxiào de .\n这张 会员卡 在 一年 之内 都是 有效 的 。",
            "Zhèzuò túshūguǎn zài zhōumò quántiān dōushì kāifàng de .\n这座 图书馆 在 周末 全天 都是 开放 的 。",
            "Zhètiáo bùxíngjiē zài wǎnshang jiǔdiǎn dōushì rènao de .\n这条 步行街 在 晚上 九点 都是 热闹 的 。"
        ),
        audioToSpeak = "这张会员卡在一年之内都是有效的。"
    ),

    Exercise(
        id = "u69_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有效",
        targetPinyin = "yǒuxiào",
        targetTranslation = "efektif / berlaku",
        correctAnswer = "efektif / berlaku",
        audioToSpeak = "有效",
        pictureOptions = listOf(
            PictureOption("u69_s5_p2_opt7_1", "efektif / berlaku", "", R.drawable.art_med_healthy, true),
            PictureOption("u69_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u69_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u69_s5_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u69_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "efektif / berlaku",
        sentenceWithBlank = "有效 (________)",
        targetHanzi = "有效",
        targetPinyin = "yǒuxiào",
        correctAnswer = "youxiao",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "有效"
    ),

    Exercise(
        id = "u69_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunikasi yang efektif dapat membantu tim menyelesaikan pekerjaan lebih cepat.",
        targetHanzi = "有效 沟通 能 帮助 团队 更快 完成 任务",
        targetPinyin = "Yǒuxiào gōutōng néng bāngzhù tuánduì gèngkuài wánchéng rènwu",
        wordChips = listOf("有效:Yǒuxiào", "沟通:gōutōng", "能:néng", "帮助:bāngzhù", "团队:tuánduì", "更快:gèngkuài", "完成:wánchéng", "任务:rènwu"),
        correctAnswer = "有效,沟通,能,帮助,团队,更快,完成,任务",
        audioToSpeak = "有效沟通能帮助团队更快完成任务。"
    ),

    Exercise(
        id = "u69_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s5_p2_m10_1", "抬头", "táitóu", "mengangkat kepala"),
            MatchPairItem("u69_s5_p2_m10_2", "提出", "tíchū", "mengajukan"),
            MatchPairItem("u69_s5_p2_m10_3", "效果", "xiàoguǒ", "efek / hasil"),
            MatchPairItem("u69_s5_p2_m10_4", "有效", "yǒuxiào", "efektif / berlaku")
        )
    )
)
