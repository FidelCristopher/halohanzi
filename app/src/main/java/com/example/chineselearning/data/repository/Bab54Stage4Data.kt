package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab54Stage4Part1Exercises = listOf(
    Exercise(
        id = "u54_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎么办",
        targetPinyin = "zěnmebàn",
        targetTranslation = "bagaimana caranya",
        correctAnswer = "bagaimana caranya",
        audioToSpeak = "怎么办",
        pictureOptions = listOf(
            PictureOption("u54_s4_p1_opt1_1", "bagaimana caranya", "", R.drawable.ic_etq_question, true),
            PictureOption("u54_s4_p1_opt1_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u54_s4_p1_opt1_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u54_s4_p1_opt1_4", "nenek", "", R.drawable.art_fam_grandmother, false)
        )
    ),

    Exercise(
        id = "u54_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kartu ujian tiba-tiba tidak ketemu, sekarang harus berbuat apa?",
        targetHanzi = "准考证 突然 找不到了 ， 现在 该 怎么办 ？",
        targetPinyin = "Zhǔnkǎozhèng tūrán zhǎobudàole , xiànzài gāi zěnmebàn ?",
        wordChips = listOf("准考证:Zhǔnkǎozhèng", "突然:tūrán", "找不到了:zhǎobudàole", "，:,", "现在:xiànzài", "该:gāi", "怎么办:zěnmebàn", "？:?"),
        correctAnswer = "准考证,突然,找不到了,，,现在,该,怎么办,？",
        audioToSpeak = "考试准考证突然找不到了，大家快帮小李想想现在该怎么办才好。"
    ),

    Exercise(
        id = "u54_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s4_p1_m3_1", "怎么办", "zěnmebàn", "harus berbuat apa"),
            MatchPairItem("u54_s4_p1_m3_2", "怎样", "zěnyàng", "bagaimana"),
            MatchPairItem("u54_s4_p1_m3_3", "项目", "xiàngmù", "proyek"),
            MatchPairItem("u54_s4_p1_m3_4", "高效", "gāoxiào", "efisien tinggi")
        )
    ),

    Exercise(
        id = "u54_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana caranya / harus berbuat apa",
        sentenceWithBlank = "怎么办 (________)",
        targetHanzi = "怎么办",
        targetPinyin = "zěnme bàn",
        correctAnswer = "zenmeban",
        keyboardKeys = listOf("z", "e", "n", "m", "b", "a", "i", "o", "u", "d", "g", "h"),
        audioToSpeak = "怎么办"
    ),

    Exercise(
        id = "u54_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan laporkan bagaimana agar proyek bisa maju lebih efisien.",
        targetHanzi = "请 汇报 一下 怎样 才能 高效 推进 项目 。",
        targetPinyin = "Qǐng huìbào yíxià zěnyàng cáinéng gāoxiào tuījìn xiàngmù .",
        wordChips = listOf("请:Qǐng", "汇报:huìbào", "一下:yíxià", "怎样:zěnyàng", "才能:cáinéng", "高效:gāoxiào", "推进:tuījìn", "项目:xiàngmù", "。:."),
        correctAnswer = "请,汇报,一下,怎样,才能,高效,推进,项目,。",
        illustrationRes = 0,
        audioToSpeak = "请各位组长结合实际工作，汇报一下怎样才能更高效地推进项目。"
    ),

    Exercise(
        id = "u54_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "怎样 才能 提高 汉语 听力 水平 ？",
        targetPinyin = "Zěnyàng cáinéng tígāo Hànyǔ tīnglì shuǐpíng ?",
        targetTranslation = "Bagaimana cara meningkatkan kemampuan menyimak bahasa Mandarin?",
        correctAnswer = "Zěnyàng cáinéng tígāo Hànyǔ tīnglì shuǐpíng ?\n怎样 才能 提高 汉语 听力 水平 ？",
        options = listOf(
            "Zěnyàng cáinéng tígāo Hànyǔ tīnglì shuǐpíng ?\n怎样 才能 提高 汉语 听力 水平 ？",
            "Nǎwèi lǎoshī fùzé jiāoshòu shūfǎ kèchéng ?\n哪位 老师 负责 教授 书法 课程 ？",
            "Shénmeshíhou wǒmen chūfā cānguān lìshǐ guǎn ?\n什么时候 我们 出发 参观 历史 馆 ？"
        ),
        audioToSpeak = "怎样才能提高汉语听力水平？"
    ),

    Exercise(
        id = "u54_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎样",
        targetPinyin = "zěnyàng",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎样",
        pictureOptions = listOf(
            PictureOption("u54_s4_p1_opt7_1", "bagaimana", "", R.drawable.ic_log_question_why, true),
            PictureOption("u54_s4_p1_opt7_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u54_s4_p1_opt7_3", "hujan", "", R.drawable.ic_weather_rain, false),
            PictureOption("u54_s4_p1_opt7_4", "piala", "", R.drawable.ic_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u54_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana / seperti apa",
        sentenceWithBlank = "怎样 (________)",
        targetHanzi = "怎样",
        targetPinyin = "zěnyàng",
        correctAnswer = "zenyang",
        keyboardKeys = listOf("z", "e", "n", "y", "a", "g", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "怎样"
    ),

    Exercise(
        id = "u54_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika besok pagi turun hujan deras, kita harus bagaimana?",
        targetHanzi = "如果 明天 下 大雨 ， 我们 怎么办 ？",
        targetPinyin = "Rúguǒ míngtiān xià dàyǔ , wǒmen zěnmebàn ?",
        wordChips = listOf("如果:Rúguǒ", "明天:míngtiān", "下:xià", "大雨:dàyǔ", "，:,", "我们:wǒmen", "怎么办:zěnmebàn", "？:?"),
        correctAnswer = "如果,明天,下,大雨,，,我们,怎么办,？",
        audioToSpeak = "如果明天下大雨，我们怎么办？"
    ),

    Exercise(
        id = "u54_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s4_p1_m10_1", "怎么办", "zěnmebàn", "bagaimana caranya"),
            MatchPairItem("u54_s4_p1_m10_2", "怎样", "zěnyàng", "seperti apa"),
            MatchPairItem("u54_s4_p1_m10_3", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u54_s4_p1_m10_4", "听力", "tīnglì", "kemampuan simak")
        )
    )
)

val bab54Stage4Part2Exercises = listOf(
    Exercise(
        id = "u54_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为",
        targetPinyin = "wèi",
        targetTranslation = "demi untuk",
        correctAnswer = "demi untuk",
        audioToSpeak = "为",
        pictureOptions = listOf(
            PictureOption("u54_s4_p2_opt1_1", "demi untuk", "", R.drawable.ic_log_cause_effect, true),
            PictureOption("u54_s4_p2_opt1_2", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u54_s4_p2_opt1_3", "dingin", "", R.drawable.ic_weather_cold, false),
            PictureOption("u54_s4_p2_opt1_4", "jam", "", R.drawable.ic_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u54_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Generasi muda patut menyumbangkan kebijaksanaan demi perdamaian dunia.",
        targetHanzi = "年轻人 应该 为 世界 和平 贡献 智慧 。",
        targetPinyin = "Niánqīngrén yīnggāi wèi shìjiè hépíng gòngxiàn zhìhuì .",
        wordChips = listOf("年轻人:Niánqīngrén", "应该:yīnggāi", "为:wèi", "世界:shìjiè", "和平:hépíng", "贡献:gòngxiàn", "智慧:zhìhuì", "。:."),
        correctAnswer = "年轻人,应该,为,世界,和平,贡献,智慧,。",
        audioToSpeak = "年轻一代应当立志为国家繁荣富强和世界和平贡献青春智慧。"
    ),

    Exercise(
        id = "u54_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s4_p2_m3_1", "为", "wèi", "demi / untuk"),
            MatchPairItem("u54_s4_p2_m3_2", "为了", "wèile", "guna mencapai tujuan"),
            MatchPairItem("u54_s4_p2_m3_3", "科研", "kēyán", "riset ilmiah"),
            MatchPairItem("u54_s4_p2_m3_4", "和平", "hépíng", "perdamaian")
        )
    ),

    Exercise(
        id = "u54_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demi / untuk / karena",
        sentenceWithBlank = "为 (________)",
        targetHanzi = "为",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "为"
    ),

    Exercise(
        id = "u54_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi menuntaskan kendala riset tepat waktu, tim terus bekerja di laboratorium.",
        targetHanzi = "为了 按时 完成 科研 任务 ， 团队 在 实验室 奋战 。",
        targetPinyin = "Wèile ànshí wánchéng kēyán rènwu , tuánduì zài shíyànshì fènzhàn .",
        wordChips = listOf("为了:Wèile", "按时:ànshí", "完成:wánchéng", "科研:kēyán", "任务:rènwu", "，:,", "团队:tuánduì", "在:zài", "实验室:shíyànshì", "奋战:fènzhàn", "。:."),
        correctAnswer = "为了,按时,完成,科研,任务,，,团队,在,实验室,奋战,。",
        illustrationRes = 0,
        audioToSpeak = "为了按时攻下科研难关，项目攻坚组连续在实验室奋战了几个通宵。"
    ),

    Exercise(
        id = "u54_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 保持 身体 健康 ， 他 每天 早上 锻炼 。",
        targetPinyin = "Wèile bǎochí shēntǐ jiànkāng , tā měitiān zǎoshang duànliàn .",
        targetTranslation = "Demi menjaga kesehatan tubuh, dia berolahraga setiap pagi.",
        correctAnswer = "Wèile bǎochí shēntǐ jiànkāng , tā měitiān zǎoshang duànliàn .\n为了 保持 身体 健康 ， 他 每天 早上 锻炼 。",
        options = listOf(
            "Wèile bǎochí shēntǐ jiànkāng , tā měitiān zǎoshang duànliàn .\n为了 保持 身体 健康 ， 他 每天 早上 锻炼 。",
            "Yīnwèi jīntiān dàolù yōngdǔ , gōnggòng qìchē wǎndiǎn dàodá .\n因为 今天 道路 拥堵 ， 公共 汽车 晚点 到达 。",
            "Chúle zhōumò shàngkè yǐwài , tā hái cānjiā huìhuà shètuán .\n除了 周末 上课 以外 ， 她 还 参加 绘画 社团 。"
        ),
        audioToSpeak = "为了保持身体健康，他每天早上锻炼。"
    ),

    Exercise(
        id = "u54_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为了",
        targetPinyin = "wèile",
        targetTranslation = "guna tujuan",
        correctAnswer = "guna tujuan",
        audioToSpeak = "为了",
        pictureOptions = listOf(
            PictureOption("u54_s4_p2_opt7_1", "guna tujuan", "", R.drawable.ic_edu_study, true),
            PictureOption("u54_s4_p2_opt7_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u54_s4_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u54_s4_p2_opt7_4", "hujan", "", R.drawable.ic_weather_raining, false)
        )
    ),

    Exercise(
        id = "u54_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demi / guna mencapai tujuan",
        sentenceWithBlank = "为了 (________)",
        targetHanzi = "为了",
        targetPinyin = "wèile",
        correctAnswer = "weile",
        keyboardKeys = listOf("w", "e", "i", "l", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "为了"
    ),

    Exercise(
        id = "u54_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami semua merasa sangat bangga atas keberhasilanmu.",
        targetHanzi = "我们 都 为 你 的 成功 感到 骄傲 。",
        targetPinyin = "Wǒmen dōu wèi nǐ de chénggōng gǎndào jiāoào .",
        wordChips = listOf("我们:Wǒmen", "都:dōu", "为:wèi", "你:nǐ", "的:de", "成功:chénggōng", "感到:gǎndào", "骄傲:jiāoào", "。:."),
        correctAnswer = "我们,都,为,你,的,成功,感到,骄傲,。",
        audioToSpeak = "我们都为你的成功感到骄傲。"
    ),

    Exercise(
        id = "u54_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s4_p2_m10_1", "怎么办", "zěnmebàn", "bagaimana caranya"),
            MatchPairItem("u54_s4_p2_m10_2", "怎样", "zěnyàng", "bagaimana"),
            MatchPairItem("u54_s4_p2_m10_3", "为", "wèi", "demi untuk"),
            MatchPairItem("u54_s4_p2_m10_4", "为了", "wèile", "guna tujuan")
        )
    )
)
