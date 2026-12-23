package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 113 (NEW HSK 5) - STAGE 4: Konflik, Kesalahpahaman & Rekonsiliasi
// =========================================================================

val bab113Stage4Part1Exercises = listOf(
    Exercise(
        id = "u113_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扇",
        targetPinyin = "shān",
        targetTranslation = "mengipasi saat panas",
        correctAnswer = "mengipasi saat panas",
        audioToSpeak = "扇",
        pictureOptions = listOf(
            PictureOption("u113_s4_p1_o1_1", "mengipasi saat panas", "", R.drawable.art_weather_hot, true),
            PictureOption("u113_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s4_p1_o1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u113_s4_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u113_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam musim panas nenek duduk di halaman sambil mengipasi angin.",
        targetHanzi = "夏夜 奶奶 坐 在 院子 里 轻轻 扇 风",
        targetPinyin = "Xiàyè nǎinai zuò zài yuànzi lǐ qīngqīng shān fēng",
        wordChips = listOf("夏夜:Xiàyè", "奶奶:nǎinai", "坐:zuò", "在:zài", "院子:yuànzi", "里:lǐ", "轻轻:qīngqīng", "扇:shān", "风:fēng"),
        correctAnswer = "夏夜,奶奶,坐,在,院子,里,轻轻,扇,风",
        audioToSpeak = "夏夜奶奶坐在院子里轻轻扇风。"
    ),

    Exercise(
        id = "u113_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s4_p1_m1_1", "扇", "shān", "mengipasi"),
            MatchPairItem("u113_s4_p1_m1_2", "属于", "shǔyú", "termasuk / milik"),
            MatchPairItem("u113_s4_p1_m1_3", "未来", "wèilái", "masa depan"),
            MatchPairItem("u113_s4_p1_m1_4", "年轻", "niánqīng", "muda")
        )
    ),

    Exercise(
        id = "u113_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengipasi",
        sentenceWithBlank = "扇 (________)",
        targetHanzi = "扇",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "扇"
    ),

    Exercise(
        id = "u113_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemenangan hari ini adalah milik seluruh anggota tim.",
        targetHanzi = "今天 的 胜利 属于 团队 的 每 一 位 成员",
        targetPinyin = "Jīntiān de shènglì shǔyú tuánduì de měi yí wèi chéngyuán",
        wordChips = listOf("今天:Jīntiān", "的:de", "胜利:shènglì", "属于:shǔyú", "团队:tuánduì", "的:de", "每:měi", "一:yí", "位:wèi", "成员:chéngyuán"),
        correctAnswer = "今天,的,胜利,属于,团队,的,每,一,位,成员",
        illustrationRes = 0,
        audioToSpeak = "今天的胜利属于团队的每一位成员。"
    ),

    Exercise(
        id = "u113_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "未来 属于 那些 勤奋 学习 坚持 努力 的 人",
        targetPinyin = "Wèilái shǔyú nàxiē qínfèn xuéxí jiānchí nǔlì de rén",
        targetTranslation = "Masa depan adalah milik mereka yang giat belajar dan pantang menyerah.",
        correctAnswer = "Wèilái shǔyú nàxiē qínfèn xuéxí jiānchí nǔlì de rén\n未来 属于 那些 勤奋 学习 坚持 努力 的 人",
        options = listOf(
            "Wèilái shǔyú nàxiē qínfèn xuéxí jiānchí nǔlì de rén\n未来 属于 那些 勤奋 学习 坚持 努力 的 人",
            "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān\n因为 天气 非常 晴朗 大家 决定 去 爬山",
            "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí\n每天 早上 爷爷 都 在 公园 里 练 太极"
        ),
        audioToSpeak = "未来属于那些勤奋学习、坚持努力的人。"
    ),

    Exercise(
        id = "u113_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "属于",
        targetPinyin = "shǔyú",
        targetTranslation = "milik / termasuk",
        correctAnswer = "milik / termasuk",
        audioToSpeak = "属于",
        pictureOptions = listOf(
            PictureOption("u113_s4_p1_o7_1", "milik / termasuk", "", R.drawable.art_pos_in, true),
            PictureOption("u113_s4_p1_o7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u113_s4_p1_o7_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u113_s4_p1_o7_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u113_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "milik / termasuk",
        sentenceWithBlank = "属于 (________)",
        targetHanzi = "属于",
        targetPinyin = "shǔyú",
        correctAnswer = "shuyu",
        keyboardKeys = listOf("s", "h", "u", "y", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "属于"
    ),

    Exercise(
        id = "u113_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Burung itu mengepakkan sayapnya lalu terbang tinggi ke langit.",
        targetHanzi = "小鸟 扇 动 翅膀 飞 向 了 蓝天",
        targetPinyin = "Xiǎoniǎo shān dòng chìbǎng fēi xiàng le lántiān",
        wordChips = listOf("小鸟:Xiǎoniǎo", "扇:shān", "动:dòng", "翅膀:chìbǎng", "飞:fēi", "向:xiàng", "了:le", "蓝天:lántiān"),
        correctAnswer = "小鸟,扇,动,翅膀,飞,向,了,蓝天",
        audioToSpeak = "小鸟扇动翅膀，飞向了蓝天。"
    ),

    Exercise(
        id = "u113_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s4_p1_m2_1", "扇风", "shānfēng", "mengipasi angin"),
            MatchPairItem("u113_s4_p1_m2_2", "属于", "shǔyú", "menjadi milik"),
            MatchPairItem("u113_s4_p1_m2_3", "胜利", "shènglì", "kemenangan"),
            MatchPairItem("u113_s4_p1_m2_4", "翅膀", "chìbǎng", "sayap")
        )
    )
)

val bab113Stage4Part2Exercises = listOf(
    Exercise(
        id = "u113_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碎",
        targetPinyin = "suì",
        targetTranslation = "pecah berkeping",
        correctAnswer = "pecah berkeping",
        audioToSpeak = "碎",
        pictureOptions = listOf(
            PictureOption("u113_s4_p2_o1_1", "pecah berkeping", "", R.drawable.art_food_cup, true),
            PictureOption("u113_s4_p2_o1_2", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s4_p2_o1_3", "kalender", "", R.drawable.art_calendar_clock, false),
            PictureOption("u113_s4_p2_o1_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u113_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gelas kaca itu jatuh ke lantai dan langsung pecah berkeping.",
        targetHanzi = "玻璃杯 掉 在 地上 摔 碎 了",
        targetPinyin = "Bōlibēi diào zài dìshang shuāi suì le",
        wordChips = listOf("玻璃杯:Bōlibēi", "掉:diào", "在:zài", "地上:dìshang", "摔:shuāi", "碎:suì", "了:le"),
        correctAnswer = "玻璃杯,掉,在,地上,摔,碎,了",
        audioToSpeak = "玻璃杯掉在地上摔碎了。"
    ),

    Exercise(
        id = "u113_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s4_p2_m1_1", "碎", "suì", "pecah berkeping"),
            MatchPairItem("u113_s4_p2_m1_2", "通常", "tōngcháng", "biasanya / umum"),
            MatchPairItem("u113_s4_p2_m1_3", "玻璃杯", "bōlibēi", "gelas kaca"),
            MatchPairItem("u113_s4_p2_m1_4", "习惯", "xíguàn", "kebiasaan")
        )
    ),

    Exercise(
        id = "u113_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pecah berkeping",
        sentenceWithBlank = "碎 (________)",
        targetHanzi = "碎",
        targetPinyin = "suì",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "碎"
    ),

    Exercise(
        id = "u113_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada hari kerja saya biasanya bangun pukul enam pagi.",
        targetHanzi = "工作日 我 通常 早上 六点 准时 起床",
        targetPinyin = "Gōngzuòrì wǒ tōngcháng zǎoshang liùdiǎn zhǔnshí qǐchuáng",
        wordChips = listOf("工作日:Gōngzuòrì", "我:wǒ", "通常:tōngcháng", "早上:zǎoshang", "六点:liùdiǎn", "准时:zhǔnshí", "起床:qǐchuáng"),
        correctAnswer = "工作日,我,通常,早上,六点,准时,起床",
        illustrationRes = 0,
        audioToSpeak = "工作日我通常早上六点准时起床。"
    ),

    Exercise(
        id = "u113_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 家 通常 在 家里 一起 做 晚饭",
        targetPinyin = "Zhōumò wǒmen jiā tōngcháng zài jiālǐ yìqǐ zuò wǎnfàn",
        targetTranslation = "Akhir pekan keluarga kami biasanya memasak makan malam bersama di rumah.",
        correctAnswer = "Zhōumò wǒmen jiā tōngcháng zài jiālǐ yìqǐ zuò wǎnfàn\n周末 我们 家 通常 在 家里 一起 做 晚饭",
        options = listOf(
            "Zhōumò wǒmen jiā tōngcháng zài jiālǐ yìqǐ zuò wǎnfàn\n周末 我们 家 通常 在 家里 一起 做 晚饭",
            "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú\n今天 下午 同学们 在 操场 打 篮球",
            "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià\n这个 周末 全家 人 打算 去 海边 度假"
        ),
        audioToSpeak = "周末我们家通常在家里一起做晚饭。"
    ),

    Exercise(
        id = "u113_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通常",
        targetPinyin = "tōngcháng",
        targetTranslation = "biasanya / rutin",
        correctAnswer = "biasanya / rutin",
        audioToSpeak = "通常",
        pictureOptions = listOf(
            PictureOption("u113_s4_p2_o7_1", "biasanya / rutin", "", R.drawable.art_cal_today, true),
            PictureOption("u113_s4_p2_o7_2", "ujian sekolah", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u113_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u113_s4_p2_o7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u113_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biasanya",
        sentenceWithBlank = "通常 (________)",
        targetHanzi = "通常",
        targetPinyin = "tōngcháng",
        correctAnswer = "tongchang",
        keyboardKeys = listOf("t", "o", "n", "g", "c", "h", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "通常"
    ),

    Exercise(
        id = "u113_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati-hati membersihkan pecahan kaca di lantai agar tidak terluka.",
        targetHanzi = "清理 地上 的 碎 玻璃 时 一定 要 小心",
        targetPinyin = "Qīnglǐ dìshang de suì bōli shí yídìng yào xiǎoxīn",
        wordChips = listOf("清理:Qīnglǐ", "地上:dìshang", "的:de", "碎:suì", "玻璃:bōli", "时:shí", "一定:yídìng", "要:yào", "小心:xiǎoxīn"),
        correctAnswer = "清理,地上,的,碎,玻璃,时,一定,要,小心",
        audioToSpeak = "清理地上的碎玻璃时一定要小心。"
    ),

    Exercise(
        id = "u113_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s4_p2_m2_1", "扇", "shān", "mengipasi"),
            MatchPairItem("u113_s4_p2_m2_2", "属于", "shǔyú", "milik / termasuk"),
            MatchPairItem("u113_s4_p2_m2_3", "碎", "suì", "pecah"),
            MatchPairItem("u113_s4_p2_m2_4", "通常", "tōngcháng", "biasanya")
        )
    )
)
