package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage2Part1Exercises = listOf(
    Exercise(
        id = "u57_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各位",
        targetPinyin = "gèwèi",
        targetTranslation = "hadirin sekalian",
        correctAnswer = "hadirin sekalian",
        audioToSpeak = "各位",
        pictureOptions = listOf(
            PictureOption("u57_s2_p1_opt1_1", "hadirin sekalian", "", R.drawable.art_work_gentleman, true),
            PictureOption("u57_s2_p1_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u57_s2_p1_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u57_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u57_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat datang hadirin sekalian di acara malam ini.",
        targetHanzi = "欢迎 各位 参加 今晚 的 晚会",
        targetPinyin = "Huānyíng gèwèi cānjiā jīnwǎn de wǎnhuì",
        wordChips = listOf("欢迎:Huānyíng", "各位:gèwèi", "参加:cānjiā", "今晚:jīnwǎn", "的:de", "晚会:wǎnhuì"),
        correctAnswer = "欢迎,各位,参加,今晚,的,晚会",
        audioToSpeak = "欢迎各位参加今晚的晚会。"
    ),

    Exercise(
        id = "u57_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s2_p1_m3_1", "各位", "gèwèi", "hadirin sekalian"),
            MatchPairItem("u57_s2_p1_m3_2", "害羞", "hàixiū", "malu / pemalu"),
            MatchPairItem("u57_s2_p1_m3_3", "欢迎", "huānyíng", "selamat datang"),
            MatchPairItem("u57_s2_p1_m3_4", "紧张", "jǐnzhāng", "gugup tegang")
        )
    ),

    Exercise(
        id = "u57_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semuanya (sapaan hormat)",
        sentenceWithBlank = "各位 (________)",
        targetHanzi = "各位",
        targetPinyin = "gèwèi",
        correctAnswer = "gewei",
        keyboardKeys = listOf("g", "e", "w", "i", "a", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "各位"
    ),

    Exercise(
        id = "u57_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan agak pemalu saat pertama kali naik panggung.",
        targetHanzi = "妹妹 第一次 上台 有点 害羞",
        targetPinyin = "Mèimei dìyīcì shàngtái yǒudiǎn hàixiū",
        wordChips = listOf("妹妹:Mèimei", "第一次:dìyīcì", "上台:shàngtái", "有点:yǒudiǎn", "害羞:hàixiū"),
        correctAnswer = "妹妹,第一次,上台,有点,害羞",
        illustrationRes = 0,
        audioToSpeak = "妹妹第一次上台有点害羞。"
    ),

    Exercise(
        id = "u57_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感谢 各位 朋友 抽出 时间 到来",
        targetPinyin = "Gǎnxiè gèwèi péngyou chōuchū shíjiān dàolái",
        targetTranslation = "Terima kasih kepada hadirin sekalian yang telah meluangkan waktu datang.",
        correctAnswer = "Gǎnxiè gèwèi péngyou chōuchū shíjiān dàolái\n感谢 各位 朋友 抽出 时间 到来",
        options = listOf(
            "Gǎnxiè gèwèi péngyou chōuchū shíjiān dàolái\n感谢 各位 朋友 抽出 时间 到来",
            "Xīwàng míngtiān tiānqì bǎochí qínglǎng nuǎnhuo\n希望 明天 天气 保持 晴朗 暖和",
            "Zhǔnbèi zhèchǎng bǐsài huāle hěnduō jīnglì\n准备 这场 比赛 花了 很多 精力"
        ),
        audioToSpeak = "感谢各位朋友抽出时间到来。"
    ),

    Exercise(
        id = "u57_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害羞",
        targetPinyin = "hàixiū",
        targetTranslation = "pemalu",
        correctAnswer = "pemalu",
        audioToSpeak = "害羞",
        pictureOptions = listOf(
            PictureOption("u57_s2_p1_opt7_1", "pemalu", "", R.drawable.art_child_girl, true),
            PictureOption("u57_s2_p1_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u57_s2_p1_opt7_3", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u57_s2_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u57_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malu / pemalu",
        sentenceWithBlank = "害羞 (________)",
        targetHanzi = "害羞",
        targetPinyin = "hàixiū",
        correctAnswer = "haixiu",
        keyboardKeys = listOf("h", "a", "i", "x", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "害羞"
    ),

    Exercise(
        id = "u57_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan malu, silakan berbicara dengan percaya diri.",
        targetHanzi = "别 害羞 请 大方 地 表达 想法",
        targetPinyin = "Bié hàixiū qǐng dàfang de biǎodá xiǎngfǎ",
        wordChips = listOf("别:Bié", "害羞:hàixiū", "请:qǐng", "大方:dàfang", "地:de", "表达:biǎodá", "想法:xiǎngfǎ"),
        correctAnswer = "别,害羞,请,大方,地,表达,想法",
        audioToSpeak = "别害羞，请大方地表达想法。"
    ),

    Exercise(
        id = "u57_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s2_p1_m10_1", "各位", "gèwèi", "hadirin sekalian"),
            MatchPairItem("u57_s2_p1_m10_2", "害羞", "hàixiū", "pemalu"),
            MatchPairItem("u57_s2_p1_m10_3", "大方", "dàfang", "luwes percaya diri"),
            MatchPairItem("u57_s2_p1_m10_4", "上台", "shàngtái", "naik panggung")
        )
    )
)

val bab57Stage2Part2Exercises = listOf(
    Exercise(
        id = "u57_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚",
        targetPinyin = "jù",
        targetTranslation = "berkumpul",
        correctAnswer = "berkumpul",
        audioToSpeak = "聚",
        pictureOptions = listOf(
            PictureOption("u57_s2_p2_opt1_1", "berkumpul", "", R.drawable.art_two_friends, true),
            PictureOption("u57_s2_p2_opt1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u57_s2_p2_opt1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u57_s2_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u57_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari libur seluruh keluarga berkumpul bersama terasa sangat hangat.",
        targetHanzi = "节假日 全家 聚 在 一起 很 温暖",
        targetPinyin = "Jiéjiàrì quánjiā jù zài yìqǐ hěn wēnnuǎn",
        wordChips = listOf("节假日:Jiéjiàrì", "全家:quánjiā", "聚:jù", "在:zài", "一起:yìqǐ", "很:hěn", "温暖:wēnnuǎn"),
        correctAnswer = "节假日,全家,聚,在,一起,很,温暖",
        audioToSpeak = "节假日全家聚在一起很温暖。"
    ),

    Exercise(
        id = "u57_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s2_p2_m3_1", "聚", "jù", "berkumpul"),
            MatchPairItem("u57_s2_p2_m3_2", "聚餐", "jùcān", "makan bersama"),
            MatchPairItem("u57_s2_p2_m3_3", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u57_s2_p2_m3_4", "热闹", "rènao", "ramai meriah")
        )
    ),

    Exercise(
        id = "u57_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkumpul",
        sentenceWithBlank = "聚 (________)",
        targetHanzi = "聚",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "聚"
    ),

    Exercise(
        id = "u57_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumat malam rekan satu tim akan mengadakan makan malam bersama.",
        targetHanzi = "星期五 晚上 团队 一起 去 聚餐",
        targetPinyin = "Xīngqīwǔ wǎnshang tuánduì yìqǐ qù jùcān",
        wordChips = listOf("星期五:Xīngqīwǔ", "晚上:wǎnshang", "团队:tuánduì", "一起:yìqǐ", "去:qù", "聚餐:jùcān"),
        correctAnswer = "星期五,晚上,团队,一起,去,聚餐",
        illustrationRes = 0,
        audioToSpeak = "星期五晚上团队一起去聚餐。"
    ),

    Exercise(
        id = "u57_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 聚餐 非常 热闹 大家 很 开心",
        targetPinyin = "Jīntiān de jùcān fēicháng rènao dàjiā hěn kāixīn",
        targetTranslation = "Makan bersama hari ini sangat meriah dan semua orang bergembira.",
        correctAnswer = "Jīntiān de jùcān fēicháng rènao dàjiā hěn kāixīn\n今天 的 聚餐 非常 热闹 大家 很 开心",
        options = listOf(
            "Jīntiān de jùcān fēicháng rènao dàjiā hěn kāixīn\n今天 的 聚餐 非常 热闹 大家 很 开心",
            "Zuótiān de kǎoshì tímù jiǎndān dàjiā dōu jígé\n昨天 的 考试 题目 简单 大家 都 及格",
            "Míngtiān de hángbān zhǔnshí qǐfēi chéngkè qǐng dēngjī\n明天 的 航班 准时 起飞 乘客 请 登机"
        ),
        audioToSpeak = "今天的聚餐非常热闹，大家很开心。"
    ),

    Exercise(
        id = "u57_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚餐",
        targetPinyin = "jùcān",
        targetTranslation = "makan bersama",
        correctAnswer = "makan bersama",
        audioToSpeak = "聚餐",
        pictureOptions = listOf(
            PictureOption("u57_s2_p2_opt7_1", "makan bersama", "", R.drawable.art_action_eat, true),
            PictureOption("u57_s2_p2_opt7_2", "belajar", "", R.drawable.art_edu_study, false),
            PictureOption("u57_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u57_s2_p2_opt7_4", "tiket", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u57_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makan malam bersama",
        sentenceWithBlank = "聚餐 (________)",
        targetHanzi = "聚餐",
        targetPinyin = "jùcān",
        correctAnswer = "jucan",
        keyboardKeys = listOf("j", "u", "c", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "聚餐"
    ),

    Exercise(
        id = "u57_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman-teman lama lama tidak bertemu, mari berkumpul akhir pekan ini.",
        targetHanzi = "老 朋友 好久 不见 周末 聚 一聚",
        targetPinyin = "Lǎo péngyou hǎojiǔ bújiàn zhōumò jù yíjù",
        wordChips = listOf("老:Lǎo", "朋友:péngyou", "好久:hǎojiǔ", "不见:bújiàn", "周末:zhōumò", "聚:jù", "一聚:yíjù"),
        correctAnswer = "老,朋友,好久,不见,周末,聚,一聚",
        audioToSpeak = "老朋友好久不见，周末聚一聚吧。"
    ),

    Exercise(
        id = "u57_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s2_p2_m10_1", "各位", "gèwèi", "hadirin sekalian"),
            MatchPairItem("u57_s2_p2_m10_2", "害羞", "hàixiū", "pemalu"),
            MatchPairItem("u57_s2_p2_m10_3", "聚", "jù", "berkumpul"),
            MatchPairItem("u57_s2_p2_m10_4", "聚餐", "jùcān", "makan bersama")
        )
    )
)
