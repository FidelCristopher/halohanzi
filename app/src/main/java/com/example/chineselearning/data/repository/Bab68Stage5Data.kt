package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 68: Manajemen, Tanggung Jawab & Kepemimpinan - STAGE 5
// =========================================================================

val bab68Stage5Part1Exercises = listOf(
    Exercise(
        id = "u68_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "责任",
        targetPinyin = "zérèn",
        targetTranslation = "tanggung jawab",
        correctAnswer = "tanggung jawab",
        audioToSpeak = "责任",
        pictureOptions = listOf(
            PictureOption("u68_s5_p1_opt1_1", "tanggung jawab", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u68_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u68_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u68_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u68_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebagai pemimpin dia berani memikul tanggung jawab yang besar.",
        targetHanzi = "作为 领导 他 敢于 承担 重要 的 责任",
        targetPinyin = "Zuòwéi lǐngdǎo tā gǎnyú chéngdān zhòngyào de zérèn",
        wordChips = listOf("作为:Zuòwéi", "领导:lǐngdǎo", "他:tā", "敢于:gǎnyú", "承担:chéngdān", "重要:zhòngyào", "的:de", "责任:zérèn"),
        correctAnswer = "作为,领导,他,敢于,承担,重要,的,责任",
        audioToSpeak = "作为领导，他敢于承担重要的责任。"
    ),

    Exercise(
        id = "u68_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s5_p1_m3_1", "责任", "zérèn", "tanggung jawab"),
            MatchPairItem("u68_s5_p1_m3_2", "直接", "zhíjiē", "langsung / lugas"),
            MatchPairItem("u68_s5_p1_m3_3", "承担", "chéngdān", "memikul / menanggung"),
            MatchPairItem("u68_s5_p1_m3_4", "沟通", "gōutōng", "berkomunikasi")
        )
    ),

    Exercise(
        id = "u68_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanggung jawab",
        sentenceWithBlank = "责任 (________)",
        targetHanzi = "责任",
        targetPinyin = "zérèn",
        correctAnswer = "zeren",
        keyboardKeys = listOf("z", "e", "r", "n", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "责任"
    ),

    Exercise(
        id = "u68_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ada persoalan sebaiknya kita langsung berkomunikasi tatap muka saja.",
        targetHanzi = "有 问题 我们 最好 直接 面对面 沟通",
        targetPinyin = "Yǒu wèntí wǒmen zuìhǎo zhíjiē miànduìmiàn gōutōng",
        wordChips = listOf("有:Yǒu", "问题:wèntí", "我们:wǒmen", "最好:zuìhǎo", "直接:zhíjiē", "面对面:miànduìmiàn", "沟通:gōutōng"),
        correctAnswer = "有,问题,我们,最好,直接,面对面,沟通",
        illustrationRes = 0,
        audioToSpeak = "有问题我们最好直接面对面沟通。"
    ),

    Exercise(
        id = "u68_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下 飞机 后 我们 直接 去 了 公司 总部 。",
        targetPinyin = "Xià fēijī hòu wǒmen zhíjiē qù le gōngsī zǒngbù .",
        targetTranslation = "Setelah turun pesawat kami langsung menuju gedung kantor pusat.",
        correctAnswer = "Xià fēijī hòu wǒmen zhíjiē qù le gōngsī zǒngbù .\n下 飞机 后 我们 直接 去 了 公司 总部 。",
        options = listOf(
            "Xià fēijī hòu wǒmen zhíjiē qù le gōngsī zǒngbù .\n下 飞机 后 我们 直接 去 了 公司 总部 。",
            "Xià kèlíng hòu wǒmen yìqǐ qù le xuéxiào cāochǎng .\n下 课铃 后 我们 一起 去 了 学校 操场 。",
            "Chī wǎnfàn hòu wǒmen mànmàn qù le húbiān sànbù .\n吃 晚饭 后 我们 慢慢 去 了 湖边 散步 。"
        ),
        audioToSpeak = "下飞机后我们直接去了公司总部。"
    ),

    Exercise(
        id = "u68_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直接",
        targetPinyin = "zhíjiē",
        targetTranslation = "langsung / lugas",
        correctAnswer = "langsung / lugas",
        audioToSpeak = "直接",
        pictureOptions = listOf(
            PictureOption("u68_s5_p1_opt7_1", "langsung / lugas", "", R.drawable.art_pos_front, true),
            PictureOption("u68_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u68_s5_p1_opt7_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u68_s5_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u68_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langsung / lugas",
        sentenceWithBlank = "直接 (________)",
        targetHanzi = "直接",
        targetPinyin = "zhíjiē",
        correctAnswer = "zhijie",
        keyboardKeys = listOf("z", "h", "i", "j", "e", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "直接"
    ),

    Exercise(
        id = "u68_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga kualitas layanan adalah tanggung jawab setiap anggota tim.",
        targetHanzi = "保证 服务 质量 是 每位 成员 的 责任",
        targetPinyin = "Bǎozhèng fúwù zhìliàng shì měiwèi chéngyuán de zérèn",
        wordChips = listOf("保证:Bǎozhèng", "服务:fúwù", "质量:zhìliàng", "是:shì", "每位:měiwèi", "成员:chéngyuán", "的:de", "责任:zérèn"),
        correctAnswer = "保证,服务,质量,是,每位,成员,的,责任",
        audioToSpeak = "保证服务质量是每位成员的责任。"
    ),

    Exercise(
        id = "u68_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s5_p1_m10_1", "责任", "zérèn", "tanggung jawab"),
            MatchPairItem("u68_s5_p1_m10_2", "直接", "zhíjiē", "langsung / lugas"),
            MatchPairItem("u68_s5_p1_m10_3", "总部", "zǒngbù", "kantor pusat"),
            MatchPairItem("u68_s5_p1_m10_4", "保证", "bǎozhèng", "menjamin")
        )
    )
)

val bab68Stage5Part2Exercises = listOf(
    Exercise(
        id = "u68_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指",
        targetPinyin = "zhǐ",
        targetTranslation = "menunjuk / merujuk",
        correctAnswer = "menunjuk / merujuk",
        audioToSpeak = "指",
        pictureOptions = listOf(
            PictureOption("u68_s5_p2_opt1_1", "menunjuk / merujuk", "", R.drawable.art_pos_up, true),
            PictureOption("u68_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u68_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u68_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u68_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pimpinan menunjuk grafik di layar sambil menjelaskan target tahunan.",
        targetHanzi = "领导 指着 屏幕 上 的 图表 讲解 目标",
        targetPinyin = "Lǐngdǎo zhǐzhe píngmù shang de túbiǎo jiǎngjiě mùbiāo",
        wordChips = listOf("领导:Lǐngdǎo", "指着:zhǐzhe", "屏幕:píngmù", "上:shang", "的:de", "图表:túbiǎo", "讲解:jiǎngjiě", "目标:mùbiāo"),
        correctAnswer = "领导,指着,屏幕,上,的,图表,讲解,目标",
        audioToSpeak = "领导指着屏幕上的图表讲解目标。"
    ),

    Exercise(
        id = "u68_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s5_p2_m3_1", "指", "zhǐ", "menunjuk / merujuk"),
            MatchPairItem("u68_s5_p2_m3_2", "组", "zǔ", "kelompok / tim"),
            MatchPairItem("u68_s5_p2_m3_3", "图表", "túbiǎo", "grafik / bagan"),
            MatchPairItem("u68_s5_p2_m3_4", "出色", "chūsè", "unggul / cemerlang")
        )
    ),

    Exercise(
        id = "u68_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunjuk / merujuk",
        sentenceWithBlank = "指 (________)",
        targetHanzi = "指",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "指"
    ),

    Exercise(
        id = "u68_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelompok riset kami tampil sangat cemerlang dalam evaluasi kuartal ini.",
        targetHanzi = "我们 研究 组 在 本季度 考核 中 表现 出色",
        targetPinyin = "Wǒmen yánjiū zǔ zài běnjìdù kǎohé zhōng biǎoxiàn chūsè",
        wordChips = listOf("我们:Wǒmen", "研究:yánjiū", "组:zǔ", "在:zài", "本季度:běnjìdù", "考核:kǎohé", "中:zhōng", "表现:biǎoxiàn", "出色:chūsè"),
        correctAnswer = "我们,研究,组,在,本季度,考核,中,表现,出色",
        illustrationRes = 0,
        audioToSpeak = "我们研究组在本季度考核中表现出色。"
    ),

    Exercise(
        id = "u68_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 大家 分成 五 组 来 讨论 这个 方案 。",
        targetPinyin = "Qǐng bǎ dàjiā fēnchéng wǔ zǔ lái tǎolùn zhège fāng'àn .",
        targetTranslation = "Tolong bagi seluruh peserta menjadi lima kelompok diskusi kerja.",
        correctAnswer = "Qǐng bǎ dàjiā fēnchéng wǔ zǔ lái tǎolùn zhège fāng'àn .\n请 把 大家 分成 五 组 来 讨论 这个 方案 。",
        options = listOf(
            "Qǐng bǎ dàjiā fēnchéng wǔ zǔ lái tǎolùn zhège fāng'àn .\n请 把 大家 分成 五 组 来 讨论 这个 方案 。",
            "Qǐng bǎ píngguǒ xǐjìng qiēchéng wǔ kuài lái fēngěi háizi .\n请 把 苹果 洗净 切成 五 块 来 分给 孩子 。",
            "Qǐng bǎ túshū zhěnglǐ bǎizài shūjià shang fāngbiàn dàjiā .\n请 把 图书 整理 摆在 书架 上 方便 大家 。"
        ),
        audioToSpeak = "请把大家分成五组来讨论这个方案。"
    ),

    Exercise(
        id = "u68_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组",
        targetPinyin = "zǔ",
        targetTranslation = "kelompok / tim",
        correctAnswer = "kelompok / tim",
        audioToSpeak = "组",
        pictureOptions = listOf(
            PictureOption("u68_s5_p2_opt7_1", "kelompok / tim", "", R.drawable.art_two_friends, true),
            PictureOption("u68_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u68_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u68_s5_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u68_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelompok / tim",
        sentenceWithBlank = "组 (________)",
        targetHanzi = "组",
        targetPinyin = "zǔ",
        correctAnswer = "zu",
        keyboardKeys = listOf("z", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "组"
    ),

    Exercise(
        id = "u68_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kata ini merujuk pada peraturan baru perusahaan?",
        targetHanzi = "请问 这个 词语 是 指 公司 的 新 规定 吗",
        targetPinyin = "Qǐngwèn zhège cíyǔ shì zhǐ gōngsī de xīn guīdìng ma",
        wordChips = listOf("请问:Qǐngwèn", "这个:zhège", "词语:cíyǔ", "是:shì", "指:zhǐ", "公司:gōngsī", "的:de", "新:xīn", "规定:guīdìng", "吗:ma"),
        correctAnswer = "请问,这个,词语,是,指,公司,的,新,规定,吗",
        audioToSpeak = "请问这个词语是指公司的新规定吗？"
    ),

    Exercise(
        id = "u68_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s5_p2_m10_1", "责任", "zérèn", "tanggung jawab"),
            MatchPairItem("u68_s5_p2_m10_2", "直接", "zhíjiē", "langsung / lugas"),
            MatchPairItem("u68_s5_p2_m10_3", "指", "zhǐ", "menunjuk / merujuk"),
            MatchPairItem("u68_s5_p2_m10_4", "组", "zǔ", "kelompok / tim")
        )
    )
)
