package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage5Part1Exercises = listOf(
    Exercise(
        id = "u157_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团队",
        targetPinyin = "tuánduì",
        targetTranslation = "tim",
        correctAnswer = "tim",
        audioToSpeak = "团队",
        pictureOptions = listOf(
            PictureOption("u157_s5_p1_opt1_1", "tim", "", R.drawable.art_two_friends, true),
            PictureOption("u157_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u157_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u157_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u157_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "综合",
        targetPinyin = "zōnghé",
        targetTranslation = "menyintesis / komprehensif",
        correctAnswer = "menyintesis / komprehensif",
        audioToSpeak = "综合",
        pictureOptions = listOf(
            PictureOption("u157_s5_p1_opt2_1", "menyintesis / komprehensif", "", R.drawable.art_work_clipboard, true),
            PictureOption("u157_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u157_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u157_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u157_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s5_p1_m3_1", "团队", "tuánduì", "tim"),
            MatchPairItem("u157_s5_p1_m3_2", "综合", "zōnghé", "menyintesis / komprehensif"),
            MatchPairItem("u157_s5_p1_m3_3", "组合", "zǔhé", "kombinasi / menggabungkan"),
            MatchPairItem("u157_s5_p1_m3_4", "作出", "zuòchū", "membuat keputusan")
        )
    ),

    Exercise(
        id = "u157_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tim",
        sentenceWithBlank = "团队 (________)",
        targetHanzi = "团队",
        targetPinyin = "tuánduì",
        correctAnswer = "tuandui",
        keyboardKeys = listOf("t", "u", "a", "n", "d", "i", "z", "o", "g", "h", "e", "c"),
        audioToSpeak = "团队"
    ),

    Exercise(
        id = "u157_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyintesis / komprehensif",
        sentenceWithBlank = "综合 (________)",
        targetHanzi = "综合",
        targetPinyin = "zōnghé",
        correctAnswer = "zonghe",
        keyboardKeys = listOf("z", "o", "n", "g", "h", "e", "t", "u", "a", "d", "i", "c"),
        audioToSpeak = "综合"
    ),

    Exercise(
        id = "u157_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一个 优秀 的 团队 离不开 彼此 的 信任 与 沟通 。",
        targetPinyin = "Yígè yōuxiù de tuánduì líbukāi bǐcǐ de xìnrèn yǔ gōutōng .",
        targetTranslation = "Sebuah tim yang unggul tidak terlepas dari rasa saling percaya dan komunikasi.",
        correctAnswer = "Yígè yōuxiù de tuánduì líbukāi bǐcǐ de xìnrèn yǔ gōutōng .\n一个 优秀 的 团队 离不开 彼此 的 信任 与 沟通 。",
        options = listOf(
            "Yígè yōuxiù de tuánduì líbukāi bǐcǐ de xìnrèn yǔ gōutōng .\n一个 优秀 的 团队 离不开 彼此 的 信任 与 沟通 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "一个优秀的团队离不开彼此的信任与沟通。"
    ),

    Exercise(
        id = "u157_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "评委 综合 考虑 了 各 项 指标 才 公布 最终 结果 。",
        targetPinyin = "Píngwěi zōnghé kǎolǜ le gè xiàng zhǐbiāo cái gōngbù zuìzhōng jiéguǒ .",
        targetTranslation = "Dewan juri mempertimbangkan seluruh indikator secara komprehensif sebelum mengumumkan hasil akhir.",
        correctAnswer = "Píngwěi zōnghé kǎolǜ le gè xiàng zhǐbiāo cái gōngbù zuìzhōng jiéguǒ .\n评委 综合 考虑 了 各 项 指标 才 公布 最终 结果 。",
        options = listOf(
            "Píngwěi zōnghé kǎolǜ le gè xiàng zhǐbiāo cái gōngbù zuìzhōng jiéguǒ .\n评委 综合 考虑 了 各 项 指标 才 公布 最终 结果 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "评委综合考虑了各项指标才公布最终结果。"
    ),

    Exercise(
        id = "u157_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemampuan komprehensif tim kami meningkat sangat pesat selama setahun terakhir.",
        targetHanzi = "我们 团队 的 综合 实力 提升 得 很 快 。",
        targetPinyin = "Wǒmen tuánduì de zōnghé shílì tíshēng de hěn kuài .",
        wordChips = listOf("我们:Wǒmen", "团队:tuánduì", "的:de", "综合:zōnghé", "实力:shílì", "提升:tíshēng", "得:de", "很:hěn", "快:kuài", "。:."),
        correctAnswer = "我们,团队,的,综合,实力,提升,得,很,快,。",
        illustrationRes = 0,
        audioToSpeak = "我们团队的综合实力提升得很快。"
    ),

    Exercise(
        id = "u157_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semangat kerja sama tim membuat setiap proyek selesai dengan lancar.",
        targetHanzi = "团队 精神 让 每 个 项目 都 顺利 完成 。",
        targetPinyin = "Tuánduì jīngshén ràng měi ge xiàngmù dōu shùnlì wánchéng .",
        wordChips = listOf("团队:Tuánduì", "精神:jīngshén", "让:ràng", "每:měi", "个:ge", "项目:xiàngmù", "都:dōu", "顺利:shùnlì", "完成:wánchéng", "。:."),
        correctAnswer = "团队,精神,让,每,个,项目,都,顺利,完成,。",
        audioToSpeak = "团队精神让每个项目都顺利完成。"
    ),

    Exercise(
        id = "u157_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu menyintesis masukan dari seluruh divisi sebelum merevisi rancangan.",
        targetHanzi = "修改 方案 前 要 综合 各 部门 意见 。",
        targetPinyin = "Xiūgǎi fāng'àn qián yào zōnghé gè bùmén yìjiàn .",
        wordChips = listOf("修改:Xiūgǎi", "方案:fāng'àn", "前:qián", "要:yào", "综合:zōnghé", "各:gè", "部门:bùmén", "意见:yìjiàn", "。:."),
        correctAnswer = "修改,方案,前,要,综合,各,部门,意见,。",
        audioToSpeak = "修改方案前要综合各部门意见。"
    )
)

val bab157Stage5Part2Exercises = listOf(
    Exercise(
        id = "u157_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组合",
        targetPinyin = "zǔhé",
        targetTranslation = "kombinasi / menggabungkan",
        correctAnswer = "kombinasi / menggabungkan",
        audioToSpeak = "组合",
        pictureOptions = listOf(
            PictureOption("u157_s5_p2_opt1_1", "kombinasi / menggabungkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u157_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u157_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u157_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u157_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作出",
        targetPinyin = "zuòchū",
        targetTranslation = "membuat keputusan",
        correctAnswer = "membuat keputusan",
        audioToSpeak = "作出",
        pictureOptions = listOf(
            PictureOption("u157_s5_p2_opt2_1", "membuat keputusan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u157_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u157_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u157_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u157_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s5_p2_m3_1", "组合", "zǔhé", "kombinasi / menggabungkan"),
            MatchPairItem("u157_s5_p2_m3_2", "作出", "zuòchū", "membuat keputusan"),
            MatchPairItem("u157_s5_p2_m3_3", "团队", "tuánduì", "tim"),
            MatchPairItem("u157_s5_p2_m3_4", "综合", "zōnghé", "menyintesis / komprehensif")
        )
    ),

    Exercise(
        id = "u157_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kombinasi / menggabungkan",
        sentenceWithBlank = "组合 (________)",
        targetHanzi = "组合",
        targetPinyin = "zǔhé",
        correctAnswer = "zuhe",
        keyboardKeys = listOf("z", "u", "h", "e", "o", "c", "t", "a", "n", "d", "i", "g"),
        audioToSpeak = "组合"
    ),

    Exercise(
        id = "u157_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat keputusan",
        sentenceWithBlank = "作出 (________)",
        targetHanzi = "作出",
        targetPinyin = "zuòchū",
        correctAnswer = "zuochu",
        keyboardKeys = listOf("z", "u", "o", "c", "h", "e", "t", "a", "n", "d", "i", "g"),
        audioToSpeak = "作出"
    ),

    Exercise(
        id = "u157_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 种 色彩 与 材质 的 组合 显得 既 典雅 又 时尚 。",
        targetPinyin = "Zhè zhǒng sècǎi yǔ cáizhì de zǔhé xiǎnde jì diǎnyǎ yòu shíshàng .",
        targetTranslation = "Kombinasi warna dan bahan semacam ini tampak anggun sekaligus modern.",
        correctAnswer = "Zhè zhǒng sècǎi yǔ cáizhì de zǔhé xiǎnde jì diǎnyǎ yòu shíshàng .\n这 种 色彩 与 材质 的 组合 显得 既 典雅 又 时尚 。",
        options = listOf(
            "Zhè zhǒng sècǎi yǔ cáizhì de zǔhé xiǎnde jì diǎnyǎ yòu shíshàng .\n这 种 色彩 与 材质 的 组合 显得 既 典雅 又 时尚 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "这种色彩与材质的组合显得既典雅又时尚。"
    ),

    Exercise(
        id = "u157_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 充分 讨论 后 ， 委员会 作出 了 重要 决定 。",
        targetPinyin = "Jīngguò chōngfèn tǎolùn hòu , wěiyuánhuì zuòchū le zhòngyào juédìng .",
        targetTranslation = "Setelah diskusi yang memadai, komite mengambil keputusan penting.",
        correctAnswer = "Jīngguò chōngfèn tǎolùn hòu , wěiyuánhuì zuòchū le zhòngyào juédìng .\n经过 充分 讨论 后 ， 委员会 作出 了 重要 决定 。",
        options = listOf(
            "Jīngguò chōngfèn tǎolùn hòu , wěiyuánhuì zuòchū le zhòngyào juédìng .\n经过 充分 讨论 后 ， 委员会 作出 了 重要 决定 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经过充分讨论后，委员会作出了重要决定。"
    ),

    Exercise(
        id = "u157_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap anggota tim telah memberikan kontribusi berharga bagi keberhasilan proyek.",
        targetHanzi = "每 位 成员 都 为 项目 作出 了 贡献 。",
        targetPinyin = "Měi wèi chéngyuán dōu wèi xiàngmù zuòchū le gòngxiàn .",
        wordChips = listOf("每:Měi", "位:wèi", "成员:chéngyuán", "都:dōu", "为:wèi", "项目:xiàngmù", "作出:zuòchū", "了:le", "贡献:gòngxiàn", "。:."),
        correctAnswer = "每,位,成员,都,为,项目,作出,了,贡献,。",
        illustrationRes = 0,
        audioToSpeak = "每位成员都为项目作出了贡献。"
    ),

    Exercise(
        id = "u157_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meja kantor modular ini bisa digabungkan secara bebas sesuai luas ruangan.",
        targetHanzi = "这 套 办公桌 可以 根据 空间 自由 组合 。",
        targetPinyin = "Zhè tào bàngōngzhuō kěyǐ gēnjù kōngjiān zìyóu zǔhé .",
        wordChips = listOf("这:Zhè", "套:tào", "办公桌:bàngōngzhuō", "可以:kěyǐ", "根据:gēnjù", "空间:kōngjiān", "自由:zìyóu", "组合:zǔhé", "。:."),
        correctAnswer = "这,套,办公桌,可以,根据,空间,自由,组合,。",
        audioToSpeak = "这套办公桌可以根据空间自由组合。"
    ),

    Exercise(
        id = "u157_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum mengambil keputusan besar, kita harus mendengar saran seluruh tim.",
        targetHanzi = "作出 重大 决定 前 要 听取 团队 建议 。",
        targetPinyin = "Zuòchū zhòngdà juédìng qián yào tīngqǔ tuánduì jiànyì .",
        wordChips = listOf("作出:Zuòchū", "重大:zhòngdà", "决定:juédìng", "前:qián", "要:yào", "听取:tīngqǔ", "团队:tuánduì", "建议:jiànyì", "。:."),
        correctAnswer = "作出,重大,决定,前,要,听取,团队,建议,。",
        audioToSpeak = "作出重大决定前要听取团队建议。"
    )
)
