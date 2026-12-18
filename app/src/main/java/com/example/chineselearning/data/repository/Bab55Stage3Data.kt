package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab55Stage3Part1Exercises = listOf(
    Exercise(
        id = "u55_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总是",
        targetPinyin = "zǒngshì",
        targetTranslation = "selalu",
        correctAnswer = "selalu",
        audioToSpeak = "总是",
        pictureOptions = listOf(
            PictureOption("u55_s3_p1_opt1_1", "selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s3_p1_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u55_s3_p1_opt1_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u55_s3_p1_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u55_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia selalu begitu ramah dan sopan kepada setiap guru dan teman.",
        targetHanzi = "他 对 师长 和 同学 总是 彬彬有礼 。",
        targetPinyin = "Tā duì shīzhǎng hé tóngxué zǒngshì bīnbīnyǒulǐ .",
        wordChips = listOf("他:Tā", "对:duì", "师长:shīzhǎng", "和:hé", "同学:tóngxué", "总是:zǒngshì", "彬彬有礼:bīnbīnyǒulǐ", "。:."),
        correctAnswer = "他,对,师长,和,同学,总是,彬彬有礼,。",
        audioToSpeak = "他对待身边的每一位师长和同学总是那么和蔼可亲、彬彬有礼。"
    ),

    Exercise(
        id = "u55_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s3_p1_m3_1", "总是", "zǒngshì", "selalu tiada henti"),
            MatchPairItem("u55_s3_p1_m3_2", "平时", "píngshí", "hari-hari biasa"),
            MatchPairItem("u55_s3_p1_m3_3", "专注", "zhuānzhù", "fokus tekun"),
            MatchPairItem("u55_s3_p1_m3_4", "期末", "qīmò", "akhir semester")
        )
    ),

    Exercise(
        id = "u55_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selalu tiada henti",
        sentenceWithBlank = "总是 (________)",
        targetHanzi = "总是",
        targetPinyin = "zǒngshì",
        correctAnswer = "zongshi",
        keyboardKeys = listOf("z", "o", "n", "g", "s", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "总是"
    ),

    Exercise(
        id = "u55_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Agar berprestasi di ujian akhir, hari-hari biasa di kelas harus fokus.",
        targetHanzi = "为了 期末 取得 好 成绩 ， 平时 上课 必须 专注 。",
        targetPinyin = "Wèile qīmò qǔdé hǎo chéngjì , píngshí shàngkè bìxū zhuānzhù .",
        wordChips = listOf("为了:Wèile", "期末:qīmò", "取得:qǔdé", "好:hǎo", "成绩:chéngjì", "，:,", "平时:píngshí", "上课:shàngkè", "必须:bìxū", "专注:zhuānzhù", "。:."),
        correctAnswer = "为了,期末,取得,好,成绩,，,平时,上课,必须,专注,。",
        illustrationRes = 0,
        audioToSpeak = "为了在期末考试中保持优异表现，平时上课就必须做到全神贯注。"
    ),

    Exercise(
        id = "u55_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 平时 喜欢 在 书房 练习 书法 。",
        targetPinyin = "Tā píngshí xǐhuan zài shūfáng liànxí shūfǎ .",
        targetTranslation = "Pada hari-hari biasa dia suka berlatih kaligrafi di ruang belajar.",
        correctAnswer = "Tā píngshí xǐhuan zài shūfáng liànxí shūfǎ .\n他 平时 喜欢 在 书房 练习 书法 。",
        options = listOf(
            "Tā píngshí xǐhuan zài shūfáng liànxí shūfǎ .\n他 平时 喜欢 在 书房 练习 书法 。",
            "Wǒ zuótiān zài chāoshì mǎi le xīnxiān shūcài .\n我 昨天 在 超市 买 了 新鲜 蔬菜 。",
            "Tā míngnián jìhuà cānjiā quánguó gēchàng bǐsài .\n她 明年 计划 参加 全国 歌唱 比赛 。"
        ),
        audioToSpeak = "他平时喜欢在书房练习书法。"
    ),

    Exercise(
        id = "u55_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平时",
        targetPinyin = "píngshí",
        targetTranslation = "hari biasa",
        correctAnswer = "hari biasa",
        audioToSpeak = "平时",
        pictureOptions = listOf(
            PictureOption("u55_s3_p1_opt7_1", "hari biasa", "", R.drawable.ic_cal_today, true),
            PictureOption("u55_s3_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u55_s3_p1_opt7_3", "cerah", "", R.drawable.ic_weather_sunny_clear, false),
            PictureOption("u55_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u55_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari-hari biasa / waktu lazim",
        sentenceWithBlank = "平时 (________)",
        targetHanzi = "平时",
        targetPinyin = "píngshí",
        correctAnswer = "pingshi",
        keyboardKeys = listOf("p", "i", "n", "g", "s", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "平时"
    ),

    Exercise(
        id = "u55_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru Wang selalu dengan sabar menjawab setiap pertanyaan kami.",
        targetHanzi = "王 老师 总是 耐心 地 回答 我们 的 问题 。",
        targetPinyin = "Wáng lǎoshī zǒngshì nàixīn de huídá wǒmen de wèntí .",
        wordChips = listOf("王:Wáng", "老师:lǎoshī", "总是:zǒngshì", "耐心:nàixīn", "地:de", "回答:huídá", "我们:wǒmen", "的:de", "问题:wèntí", "。:."),
        correctAnswer = "王,老师,总是,耐心,地,回答,我们,的,问题,。",
        audioToSpeak = "王老师总是耐心地回答我们的问题。"
    ),

    Exercise(
        id = "u55_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s3_p1_m10_1", "总是", "zǒngshì", "selalu"),
            MatchPairItem("u55_s3_p1_m10_2", "平时", "píngshí", "keseharian"),
            MatchPairItem("u55_s3_p1_m10_3", "耐心", "nàixīn", "sabar tekun"),
            MatchPairItem("u55_s3_p1_m10_4", "回答", "huídá", "menjawab")
        )
    )
)

val bab55Stage3Part2Exercises = listOf(
    Exercise(
        id = "u55_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常常",
        targetPinyin = "chángcháng",
        targetTranslation = "sering kali",
        correctAnswer = "sering kali",
        audioToSpeak = "常常",
        pictureOptions = listOf(
            PictureOption("u55_s3_p2_opt1_1", "sering kali", "", R.drawable.ic_comm_speak, true),
            PictureOption("u55_s3_p2_opt1_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u55_s3_p2_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u55_s3_p2_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u55_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sudut Mandarin sering terdengar tawa ceria para pelajar asing.",
        targetHanzi = "汉语角 里 常常 听到 留学生 的 欢声笑语 。",
        targetPinyin = "Hànyǔjiǎo lǐ chángcháng tīngdào liúxuéshēng de huānshēngxiàoyǔ .",
        wordChips = listOf("汉语角:Hànyǔjiǎo", "里:lǐ", "常常:chángcháng", "听到:tīngdào", "留学生:liúxuéshēng", "的:de", "欢声笑语:huānshēngxiàoyǔ", "。:."),
        correctAnswer = "汉语角,里,常常,听到,留学生,的,欢声笑语,。",
        audioToSpeak = "课余休息时间，汉语角里常常能听到各国留学生畅快交流的欢声笑语。"
    ),

    Exercise(
        id = "u55_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s3_p2_m3_1", "常常", "chángcháng", "kerap kali / sering"),
            MatchPairItem("u55_s3_p2_m3_2", "常", "cháng", "sering / lazim"),
            MatchPairItem("u55_s3_p2_m3_3", "锻炼", "duànliàn", "berolahraga"),
            MatchPairItem("u55_s3_p2_m3_4", "精力", "jīnglì", "energi semangat")
        )
    ),

    Exercise(
        id = "u55_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerap kali / sering sekali",
        sentenceWithBlank = "常常 (________)",
        targetHanzi = "常常",
        targetPinyin = "chángcháng",
        correctAnswer = "changchang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "常常"
    ),

    Exercise(
        id = "u55_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang yang rajin berolahraga energinya senantiasa tetap bugar penuh.",
        targetHanzi = "积极 锻炼 的 人 ， 精力 自然 常 保 充沛 。",
        targetPinyin = "Jījí duànliàn de rén , jīnglì zìrán cháng bǎo chōngpèi .",
        wordChips = listOf("积极:Jījí", "锻炼:duànliàn", "的:de", "人:rén", "，:,", "精力:jīnglì", "自然:zìrán", "常:cháng", "保:bǎo", "充沛:chōngpèi", "。:."),
        correctAnswer = "积极,锻炼,的,人,，,精力,自然,常,保,充沛,。",
        illustrationRes = 0,
        audioToSpeak = "经常积极参加体育锻炼的人，身体抵抗力和精力自然常保充沛。"
    ),

    Exercise(
        id = "u55_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 常 去 图书馆 阅读 中国 历史 书籍 。",
        targetPinyin = "Tā cháng qù túshūguǎn yuèdú Zhōngguó lìshǐ shūjí .",
        targetTranslation = "Dia sering pergi ke perpustakaan membaca buku sejarah Tiongkok.",
        correctAnswer = "Tā cháng qù túshūguǎn yuèdú Zhōngguó lìshǐ shūjí .\n他 常 去 图书馆 阅读 中国 历史 书籍 。",
        options = listOf(
            "Tā cháng qù túshūguǎn yuèdú Zhōngguó lìshǐ shūjí .\n他 常 去 图书馆 阅读 中国 历史 书籍 。",
            "Wǒ gānggāng shōudào péngyou jìlái de míngxìnpiàn .\n我 刚刚 收到 朋友 寄来 的 明信片 。",
            "Dàjiā zhèngzài cāochǎng guānkàn jīngcǎi lánqiú juésài .\n大家 正在 操场 观看 精彩 篮球 决赛 。"
        ),
        audioToSpeak = "他常去图书馆阅读中国历史书籍。"
    ),

    Exercise(
        id = "u55_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常",
        targetPinyin = "cháng",
        targetTranslation = "sering",
        correctAnswer = "sering",
        audioToSpeak = "常",
        pictureOptions = listOf(
            PictureOption("u55_s3_p2_opt7_1", "sering", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u55_s3_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u55_s3_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u55_s3_p2_opt7_4", "salju", "", R.drawable.ic_weather_snow, false)
        )
    ),

    Exercise(
        id = "u55_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering / lazim",
        sentenceWithBlank = "常 (________)",
        targetHanzi = "常",
        targetPinyin = "cháng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "常"
    ),

    Exercise(
        id = "u55_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sering saling berbagi catatan belajar agar maju bersama.",
        targetHanzi = "我们 常常 互相 分享 学习 笔记 。",
        targetPinyin = "Wǒmen chángcháng hùxiāng fēnxiǎng xuéxí bǐjì .",
        wordChips = listOf("我们:Wǒmen", "常常:chángcháng", "互相:hùxiāng", "分享:fēnxiǎng", "学习:xuéxí", "笔记:bǐjì", "。:."),
        correctAnswer = "我们,常常,互相,分享,学习,笔记,。",
        audioToSpeak = "我们常常互相分享学习笔记。"
    ),

    Exercise(
        id = "u55_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s3_p2_m10_1", "总是", "zǒngshì", "selalu"),
            MatchPairItem("u55_s3_p2_m10_2", "平时", "píngshí", "hari biasa"),
            MatchPairItem("u55_s3_p2_m10_3", "常常", "chángcháng", "sering kali"),
            MatchPairItem("u55_s3_p2_m10_4", "常", "cháng", "sering lazim")
        )
    )
)
