package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage2Part1Exercises = listOf(
    Exercise(
        id = "u62_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "达到",
        targetPinyin = "dádào",
        targetTranslation = "mencapai",
        correctAnswer = "mencapai",
        audioToSpeak = "达到",
        pictureOptions = listOf(
            PictureOption("u62_s2_p1_opt1_1", "mencapai", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u62_s2_p1_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u62_s2_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u62_s2_p1_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u62_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hasil latihan kali ini akhirnya mencapai target yang diharapkan.",
        targetHanzi = "这次 训练 的 效果 达到 了 预期 目标",
        targetPinyin = "Zhècì xùnliàn de xiàoguǒ dádào le yùqī mùbiāo",
        wordChips = listOf("这次:Zhècì", "训练:xùnliàn", "的:de", "效果:xiàoguǒ", "达到:dádào", "了:le", "预期:yùqī", "目标:mùbiāo"),
        correctAnswer = "这次,训练,的,效果,达到,了,预期,目标",
        audioToSpeak = "这次训练的效果达到了预期目标。"
    ),

    Exercise(
        id = "u62_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s2_p1_m3_1", "达到", "dádào", "mencapai"),
            MatchPairItem("u62_s2_p1_m3_2", "调查", "diàochá", "menyelidiki / survei"),
            MatchPairItem("u62_s2_p1_m3_3", "目标", "mùbiāo", "target tujuan"),
            MatchPairItem("u62_s2_p1_m3_4", "报告", "bàogào", "laporan")
        )
    ),

    Exercise(
        id = "u62_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencapai",
        sentenceWithBlank = "达到 (________)",
        targetHanzi = "达到",
        targetPinyin = "dádào",
        correctAnswer = "dadao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "达到"
    ),

    Exercise(
        id = "u62_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim peneliti sedang melakukan survei terhadap kebiasaan belajar mahasiswa.",
        targetHanzi = "研究 小组 正在 调查 学生 的 学习 习惯",
        targetPinyin = "Yánjiū xiǎozǔ zhèngzài diàochá xuésheng de xuéxí xíguàn",
        wordChips = listOf("研究:Yánjiū", "小组:xiǎozǔ", "正在:zhèngzài", "调查:diàochá", "学生:xuésheng", "的:de", "学习:xuéxí", "习惯:xíguàn"),
        correctAnswer = "研究,小组,正在,调查,学生,的,学习,习惯",
        illustrationRes = 0,
        audioToSpeak = "研究小组正在调查学生的学习习惯。"
    ),

    Exercise(
        id = "u62_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "根据 调查 结果 多数 学生 喜欢 互动 课堂",
        targetPinyin = "Gēnjù diàochá jiéguǒ duōshù xuésheng xǐhuan hùdòng kètáng",
        targetTranslation = "Berdasarkan hasil survei, sebagian besar siswa menyukai kelas interaktif.",
        correctAnswer = "Gēnjù diàochá jiéguǒ duōshù xuésheng xǐhuan hùdòng kètáng\n根据 调查 结果 多数 学生 喜欢 互动 课堂",
        options = listOf(
            "Gēnjù diàochá jiéguǒ duōshù xuésheng xǐhuan hùdòng kètáng\n根据 调查 结果 多数 学生 喜欢 互动 课堂",
            "Gēnjù tiānqì yùbào míngtiān xiàwǔ kěnéng chūxiàn bàoyǔ\n根据 天气 预报 明天 下午 可能 出现 暴雨",
            "Gēnjù jiāotōng guīzé xíngrén guòjiē bìxū zǒu bānmǎxiàn\n根据 交通 规则 行人 过街 必须 走 斑马线"
        ),
        audioToSpeak = "根据调查结果，多数学生喜欢互动课堂。"
    ),

    Exercise(
        id = "u62_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调查",
        targetPinyin = "diàochá",
        targetTranslation = "survei riset",
        correctAnswer = "survei riset",
        audioToSpeak = "调查",
        pictureOptions = listOf(
            PictureOption("u62_s2_p1_opt7_1", "survei riset", "", R.drawable.art_edu_notebook, true),
            PictureOption("u62_s2_p1_opt7_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u62_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u62_s2_p1_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u62_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelidiki / survei",
        sentenceWithBlank = "调查 (________)",
        targetHanzi = "调查",
        targetPinyin = "diàochá",
        correctAnswer = "diaocha",
        keyboardKeys = listOf("d", "i", "a", "o", "c", "h", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "调查"
    ),

    Exercise(
        id = "u62_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nilai ujiannya telah mencapai standar kelulusan tingkat empat.",
        targetHanzi = "他的 考试 成绩 达到 了 四级 标准",
        targetPinyin = "Tāde kǎoshì chéngjì dádào le sìjí biāozhǔn",
        wordChips = listOf("他的:Tāde", "考试:kǎoshì", "成绩:chéngjì", "达到:dádào", "了:le", "四级:sìjí", "标准:biāozhǔn"),
        correctAnswer = "他的,考试,成绩,达到,了,四级,标准",
        audioToSpeak = "他的考试成绩达到了四级标准。"
    ),

    Exercise(
        id = "u62_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s2_p1_m10_1", "达到", "dádào", "mencapai"),
            MatchPairItem("u62_s2_p1_m10_2", "调查", "diàochá", "survei riset"),
            MatchPairItem("u62_s2_p1_m10_3", "标准", "biāozhǔn", "standar baku"),
            MatchPairItem("u62_s2_p1_m10_4", "结果", "jiéguǒ", "hasil")
        )
    )
)

val bab62Stage2Part2Exercises = listOf(
    Exercise(
        id = "u62_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方式",
        targetPinyin = "fāngshì",
        targetTranslation = "cara metode",
        correctAnswer = "cara metode",
        audioToSpeak = "方式",
        pictureOptions = listOf(
            PictureOption("u62_s2_p2_opt1_1", "cara metode", "", R.drawable.art_edu_study, true),
            PictureOption("u62_s2_p2_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u62_s2_p2_opt1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u62_s2_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u62_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang memiliki cara belajar yang paling cocok bagi dirinya.",
        targetHanzi = "每个人 都 有 适合 自己 的 学习 方式",
        targetPinyin = "Měigèrén dōu yǒu shìhé zìjǐ de xuéxí fāngshì",
        wordChips = listOf("每个人:Měigèrén", "都:dōu", "有:yǒu", "适合:shìhé", "自己:zìjǐ", "的:de", "学习:xuéxí", "方式:fāngshì"),
        correctAnswer = "每个人,都,有,适合,自己,的,学习,方式",
        audioToSpeak = "每个人都有适合自己的学习方式。"
    ),

    Exercise(
        id = "u62_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s2_p2_m3_1", "方式", "fāngshì", "cara / metode"),
            MatchPairItem("u62_s2_p2_m3_2", "分数", "fēnshù", "skor / nilai"),
            MatchPairItem("u62_s2_p2_m3_3", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u62_s2_p2_m3_4", "生活", "shēnghuó", "kehidupan")
        )
    ),

    Exercise(
        id = "u62_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara / metode",
        sentenceWithBlank = "方式 (________)",
        targetHanzi = "方式",
        targetPinyin = "fāngshì",
        correctAnswer = "fangshi",
        keyboardKeys = listOf("f", "a", "n", "g", "s", "h", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "方式"
    ),

    Exercise(
        id = "u62_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nilai ujian akhir semester kali ini meningkat tajam dibanding sebelumnya.",
        targetHanzi = "这次 期末 考试 的 分数 提高 了 很多",
        targetPinyin = "Zhècì qīmò kǎoshì de fēnshù tígāo le hěnduō",
        wordChips = listOf("这次:Zhècì", "期末:qīmò", "考试:kǎoshì", "的:de", "分数:fēnshù", "提高:tígāo", "了:le", "很多:hěnduō"),
        correctAnswer = "这次,期末,考试,的,分数,提高,了,很多",
        illustrationRes = 0,
        audioToSpeak = "这次期末考试的分数提高了很多。"
    ),

    Exercise(
        id = "u62_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 只 看 分数 学习 过程 更 重要",
        targetPinyin = "Búyào zhǐ kàn fēnshù xuéxí guòchéng gèng zhòngyào",
        targetTranslation = "Jangan hanya melihat nilai angka, proses belajar jauh lebih penting.",
        correctAnswer = "Búyào zhǐ kàn fēnshù xuéxí guòchéng gèng zhòngyào\n不要 只 看 分数 学习 过程 更 重要",
        options = listOf(
            "Búyào zhǐ kàn fēnshù xuéxí guòchéng gèng zhòngyào\n不要 只 看 分数 学习 过程 更 重要",
            "Búyào luàn rēng lājī bǎohù huánjìng hěn guānjiàn\n不要 乱 扔 垃圾 保护 环境 很 关键",
            "Búyào tài wǎn shuìjiào guīlǜ zuòxī zuì jiànkāng\n不要 太 晚 睡觉 规律 作息 最 健康"
        ),
        audioToSpeak = "不要只看分数，学习过程更重要。"
    ),

    Exercise(
        id = "u62_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分数",
        targetPinyin = "fēnshù",
        targetTranslation = "skor nilai",
        correctAnswer = "skor nilai",
        audioToSpeak = "分数",
        pictureOptions = listOf(
            PictureOption("u62_s2_p2_opt7_1", "skor nilai", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s2_p2_opt7_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u62_s2_p2_opt7_3", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u62_s2_p2_opt7_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u62_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "skor / nilai",
        sentenceWithBlank = "分数 (________)",
        targetHanzi = "分数",
        targetPinyin = "fēnshù",
        correctAnswer = "fenshu",
        keyboardKeys = listOf("f", "e", "n", "s", "h", "u", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "分数"
    ),

    Exercise(
        id = "u62_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gaya hidup sehat membuat tubuh kita selalu penuh energi.",
        targetHanzi = "健康 的 生活 方式 让 我们 充满 活力",
        targetPinyin = "Jiànkāng de shēnghuó fāngshì ràng wǒmen chōngmǎn huólì",
        wordChips = listOf("健康:Jiànkāng", "的:de", "生活:shēnghuó", "方式:fāngshì", "让:ràng", "我们:wǒmen", "充满:chōngmǎn", "活力:huólì"),
        correctAnswer = "健康,的,生活,方式,让,我们,充满,活力",
        audioToSpeak = "健康的生活方式让我们充满活力。"
    ),

    Exercise(
        id = "u62_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s2_p2_m10_1", "达到", "dádào", "mencapai"),
            MatchPairItem("u62_s2_p2_m10_2", "调查", "diàochá", "survei"),
            MatchPairItem("u62_s2_p2_m10_3", "方式", "fāngshì", "cara metode"),
            MatchPairItem("u62_s2_p2_m10_4", "分数", "fēnshù", "skor nilai")
        )
    )
)
