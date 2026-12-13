package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab55Stage4Part1Exercises = listOf(
    Exercise(
        id = "u55_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才",
        targetPinyin = "cái",
        targetTranslation = "barulah",
        correctAnswer = "barulah",
        audioToSpeak = "才",
        pictureOptions = listOf(
            PictureOption("u55_s4_p1_opt1_1", "barulah", "", R.drawable.ic_story_timer, true),
            PictureOption("u55_s4_p1_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s4_p1_opt1_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u55_s4_p1_opt1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u55_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah tiga bulan berlatih tekun, kemampuan berbicara Mandarinnya baru melesat.",
        targetHanzi = "经过 三个月 刻苦 训练 ， 他的 口语 才 有 飞跃 。",
        targetPinyin = "Jīngguò sāngèyuè kèkǔ xùnliàn , tāde kǒuyǔ cái yǒu fēiyuè .",
        wordChips = listOf("经过:Jīngguò", "三个月:sāngèyuè", "刻苦:kèkǔ", "训练:xùnliàn", "，:,", "他的:tāde", "口语:kǒuyǔ", "才:cái", "有:yǒu", "飞跃:fēiyuè", "。:."),
        correctAnswer = "经过,三个月,刻苦,训练,，,他的,口语,才,有,飞跃,。",
        audioToSpeak = "经过连续三个月的刻苦攻关训练，他的汉语口语水平才有了质的飞跃。"
    ),

    Exercise(
        id = "u55_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s4_p1_m3_1", "才", "cái", "baru saja / barulah"),
            MatchPairItem("u55_s4_p1_m3_2", "又", "yòu", "lagi (pengulangan)"),
            MatchPairItem("u55_s4_p1_m3_3", "桃树", "táoshù", "pohon persik"),
            MatchPairItem("u55_s4_p1_m3_4", "绽放", "zhànfàng", "mekar bermekaran")
        )
    ),

    Exercise(
        id = "u55_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja / barulah terlaksana",
        sentenceWithBlank = "才 (________)",
        targetHanzi = "才",
        targetPinyin = "cái",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "才"
    ),

    Exercise(
        id = "u55_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan musim semi turun, pohon persik tua di halaman mekar berbunga lagi.",
        targetHanzi = "春雨 过后 ， 院子 里 的 老 桃树 又 开花 了 。",
        targetPinyin = "Chūnyǔ guòhòu , yuànzi lǐ de lǎo táoshù yòu kāihuā le .",
        wordChips = listOf("春雨:Chūnyǔ", "过后:guòhòu", "，:,", "院子:yuànzi", "里:lǐ", "的:de", "老:lǎo", "桃树:táoshù", "又:yòu", "开花:kāihuā", "了:le", "。:."),
        correctAnswer = "春雨,过后,，,院子,里,的,老,桃树,又,开花,了,。",
        illustrationRes = 0,
        audioToSpeak = "春雨悄然润物，庭院里的那株百年老桃树上又绽放出朵朵娇艳的花骨朵。"
    ),

    Exercise(
        id = "u55_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 又 放晴 了 ， 非常 适合 郊游 。",
        targetPinyin = "Jīntiān tiānqì yòu fàngqíng le , fēicháng shìhé jiāoyóu .",
        targetTranslation = "Cuaca hari ini kembali cerah lagi, sangat cocok untuk bertamasya.",
        correctAnswer = "Jīntiān tiānqì yòu fàngqíng le , fēicháng shìhé jiāoyóu .\n今天 天气 又 放晴 了 ， 非常 适合 郊游 。",
        options = listOf(
            "Jīntiān tiānqì yòu fàngqíng le , fēicháng shìhé jiāoyóu .\n今天 天气 又 放晴 了 ， 非常 适合 郊游 。",
            "Zuótiān xiàwǔ wǒmen cānguān le xiàndài kējì zhǎnguǎn .\n昨天 下午 我们 参观 了 现代 科技 展馆 。",
            "Míngtiān shàngwǔ quántǐ lǎoshī jiāng zhàokāi jiàoxué yántǎohuì .\n明天 上午 全体 老师 将 召开 教学 研讨会 。"
        ),
        audioToSpeak = "今天天气又放晴了，非常适合郊游。"
    ),

    Exercise(
        id = "u55_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "又",
        targetPinyin = "yòu",
        targetTranslation = "lagi",
        correctAnswer = "lagi",
        audioToSpeak = "又",
        pictureOptions = listOf(
            PictureOption("u55_s4_p1_opt7_1", "lagi", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u55_s4_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u55_s4_p1_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u55_s4_p1_opt7_4", "kantor", "", R.drawable.ic_work_office_building, false)
        )
    ),

    Exercise(
        id = "u55_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagi (pengulangan peristiwa)",
        sentenceWithBlank = "又 (________)",
        targetHanzi = "又",
        targetPinyin = "yòu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "又"
    ),

    Exercise(
        id = "u55_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia baru menyelesaikan tugas akhir larut malam tadi.",
        targetHanzi = "他 昨晚 很晚 才 完成 全部 作业 。",
        targetPinyin = "Tā zuówǎn hěnwǎn cái wánchéng quánbù zuòyè .",
        wordChips = listOf("他:Tā", "昨晚:zuówǎn", "很晚:hěnwǎn", "才:cái", "完成:wánchéng", "全部:quánbù", "作业:zuòyè", "。:."),
        correctAnswer = "他,昨晚,很晚,才,完成,全部,作业,。",
        audioToSpeak = "他昨晚很晚才完成全部作业。"
    ),

    Exercise(
        id = "u55_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s4_p1_m10_1", "才", "cái", "barulah"),
            MatchPairItem("u55_s4_p1_m10_2", "又", "yòu", "kembali lagi"),
            MatchPairItem("u55_s4_p1_m10_3", "口语", "kǒuyǔ", "bahasa lisan"),
            MatchPairItem("u55_s4_p1_m10_4", "训练", "xùnliàn", "pelatihan")
        )
    )
)

val bab55Stage4Part2Exercises = listOf(
    Exercise(
        id = "u55_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先",
        targetPinyin = "xiān",
        targetTranslation = "terlebih dahulu",
        correctAnswer = "terlebih dahulu",
        audioToSpeak = "先",
        pictureOptions = listOf(
            PictureOption("u55_s4_p2_opt1_1", "terlebih dahulu", "", R.drawable.ic_edu_exam_test, true),
            PictureOption("u55_s4_p2_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u55_s4_p2_opt1_3", "hujan", "", R.drawable.ic_weather_raining, false),
            PictureOption("u55_s4_p2_opt1_4", "pasangan", "", R.drawable.art_rel_couple, false)
        )
    ),

    Exercise(
        id = "u55_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat mengerjakan soal menyimak, sebaiknya baca kata kunci terlebih dahulu.",
        targetHanzi = "做 听力 题 时 ， 最好 先 浏览 关键词 。",
        targetPinyin = "Zuò tīnglì tí shí , zuìhǎo xiān liúlǎn guānjiàncí .",
        wordChips = listOf("做:Zuò", "听力:tīnglì", "题:tí", "时:shí", "，:,", "最好:zuìhǎo", "先:xiān", "浏览:liúlǎn", "关键词:guānjiàncí", "。:."),
        correctAnswer = "做,听力,题,时,，,最好,先,浏览,关键词,。",
        audioToSpeak = "做听力测试题时，最好先快速浏览一遍题干中的核心关键词。"
    ),

    Exercise(
        id = "u55_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s4_p2_m3_1", "先", "xiān", "terlebih dahulu"),
            MatchPairItem("u55_s4_p2_m3_2", "留学", "liúxué", "studi luar negeri"),
            MatchPairItem("u55_s4_p2_m3_3", "奖学金", "jiǎngxuéjīn", "beasiswa"),
            MatchPairItem("u55_s4_p2_m3_4", "名校", "míngxiào", "kampus ternama")
        )
    ),

    Exercise(
        id = "u55_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlebih dahulu / mula-mula",
        sentenceWithBlank = "先 (________)",
        targetHanzi = "先",
        targetPinyin = "xiān",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "先"
    ),

    Exercise(
        id = "u55_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia meraih beasiswa penuh dan berangkat studi ke universitas ternama Tiongkok.",
        targetHanzi = "他 获得 奖学金 ， 如愿 前往 中国 名校 留学 。",
        targetPinyin = "Tā huòdé jiǎngxuéjīn , rúyuàn qiánwǎng Zhōngguó míngxiào liúxué .",
        wordChips = listOf("他:Tā", "获得:huòdé", "奖学金:jiǎngxuéjīn", "，:,", "如愿:rúyuàn", "前往:qiánwǎng", "中国:Zhōngguó", "名校:míngxiào", "留学:liúxué", "。:."),
        correctAnswer = "他,获得,奖学金,，,如愿,前往,中国,名校,留学,。",
        illustrationRes = 0,
        audioToSpeak = "他凭借过硬的学业成绩获得了全额奖学金，如愿前往中国名校留学。"
    ),

    Exercise(
        id = "u55_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "留学 经历 开阔 了 他的 国际 视野 。",
        targetPinyin = "Liúxué jīnglì kāikuò le tāde guójì shìyě .",
        targetTranslation = "Pengalaman belajar di luar negeri memperluas wawasan internasionalnya.",
        correctAnswer = "Liúxué jīnglì kāikuò le tāde guójì shìyě .\n留学 经历 开阔 了 他的 国际 视野 。",
        options = listOf(
            "Liúxué jīnglì kāikuò le tāde guójì shìyě .\n留学 经历 开阔 了 他的 国际 视野 。",
            "Xuéxiào shítáng jīntiān zhǔnbèi le fēngshèng wǔcān .\n学校 食堂 今天 准备 了 丰盛 午餐 。",
            "Dìdi xǐhuan zài zhōumò qí zìxíngchē yóuwán .\n弟弟 喜欢 在 周末 骑 自行车 游玩 。"
        ),
        audioToSpeak = "留学经历开阔了他的国际视野。"
    ),

    Exercise(
        id = "u55_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留学",
        targetPinyin = "liúxué",
        targetTranslation = "studi luar negeri",
        correctAnswer = "studi luar negeri",
        audioToSpeak = "留学",
        pictureOptions = listOf(
            PictureOption("u55_s4_p2_opt7_1", "studi luar negeri", "", R.drawable.ic_tour_passport_abroad, true),
            PictureOption("u55_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u55_s4_p2_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u55_s4_p2_opt7_4", "dingin", "", R.drawable.ic_weather_cold, false)
        )
    ),

    Exercise(
        id = "u55_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belajar di luar negeri",
        sentenceWithBlank = "留学 (________)",
        targetHanzi = "留学",
        targetPinyin = "liúxué",
        correctAnswer = "liuxue",
        keyboardKeys = listOf("l", "i", "u", "x", "e", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "留学"
    ),

    Exercise(
        id = "u55_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita selesaikan tugas utama dulu, kemudian membantu teman lain.",
        targetHanzi = "我们 先 完成 主要 任务 ， 然后 帮助 别人 。",
        targetPinyin = "Wǒmen xiān wánchéng zhǔyào rènwu , ránhòu bāngzhù biérén .",
        wordChips = listOf("我们:Wǒmen", "先:xiān", "完成:wánchéng", "主要:zhǔyào", "任务:rènwu", "，:,", "然后:ránhòu", "帮助:bāngzhù", "别人:biérén", "。:."),
        correctAnswer = "我们,先,完成,主要,任务,，,然后,帮助,别人,。",
        audioToSpeak = "我们先完成主要任务，然后帮助别人。"
    ),

    Exercise(
        id = "u55_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s4_p2_m10_1", "才", "cái", "barulah"),
            MatchPairItem("u55_s4_p2_m10_2", "又", "yòu", "lagi"),
            MatchPairItem("u55_s4_p2_m10_3", "先", "xiān", "lebih dulu"),
            MatchPairItem("u55_s4_p2_m10_4", "留学", "liúxué", "studi luar negeri")
        )
    )
)
