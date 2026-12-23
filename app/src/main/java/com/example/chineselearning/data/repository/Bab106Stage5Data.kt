package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 106 (NEW HSK 5) - STAGE 5: Seruan, Interjeksi & Nuansa Percakapan
// =========================================================================

val bab106Stage5Part1Exercises = listOf(
    Exercise(
        id = "u106_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈话",
        targetPinyin = "tánhuà",
        targetTranslation = "berbincang / obrolan",
        correctAnswer = "berbincang / obrolan",
        audioToSpeak = "谈话",
        pictureOptions = listOf(
            PictureOption("u106_s5_p1_o1_1", "berbincang / obrolan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u106_s5_p1_o1_2", "cuaca dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u106_s5_p1_o1_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u106_s5_p1_o1_4", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u106_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Percakapan sore ini membuat kami saling memahami lebih dalam.",
        targetHanzi = "今天 下午 的 谈话 让 我们 更 了解 彼此",
        targetPinyin = "Jīntiān xiàwǔ de tánhuà ràng wǒmen gèng liǎojiě bǐcǐ",
        wordChips = listOf("今天:Jīntiān", "下午:xiàwǔ", "的:de", "谈话:tánhuà", "让:ràng", "我们:wǒmen", "更:gèng", "了解:liǎojiě", "彼此:bǐcǐ"),
        correctAnswer = "今天,下午,的,谈话,让,我们,更,了解,彼此",
        audioToSpeak = "今天下午的谈话让我们更了解彼此。"
    ),

    Exercise(
        id = "u106_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s5_p1_m1_1", "谈话", "tánhuà", "berbincang"),
            MatchPairItem("u106_s5_p1_m1_2", "喂", "wèi", "halo (telepon)"),
            MatchPairItem("u106_s5_p1_m1_3", "彼此", "bǐcǐ", "satu sama lain"),
            MatchPairItem("u106_s5_p1_m1_4", "电话", "diànhuà", "telepon")
        )
    ),

    Exercise(
        id = "u106_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbincang",
        sentenceWithBlank = "谈话 (________)",
        targetHanzi = "谈话",
        targetPinyin = "tánhuà",
        correctAnswer = "tanhua",
        keyboardKeys = listOf("t", "a", "n", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "谈话"
    ),

    Exercise(
        id = "u106_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Halo, apakah ini kantor guru Wang?",
        targetHanzi = "喂 请问 这里 是 王 老师 办公室 吗",
        targetPinyin = "Wèi qǐngwèn zhèlǐ shì Wáng lǎoshī bàngōngshì ma",
        wordChips = listOf("喂:Wèi", "请问:qǐngwèn", "这里:zhèlǐ", "是:shì", "王:Wáng", "老师:lǎoshī", "办公室:bàngōngshì", "吗:ma"),
        correctAnswer = "喂,请问,这里,是,王,老师,办公室,吗",
        illustrationRes = 0,
        audioToSpeak = "喂，请问这里是王老师办公室吗？"
    ),

    Exercise(
        id = "u106_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喂 信号 不太 清楚 请 再 说 一 遍",
        targetPinyin = "Wèi xìnhào bútài qīngchu qǐng zài shuō yí biàn",
        targetTranslation = "Halo, suara sinyal kurang jelas, tolong ulangi sekali lagi.",
        correctAnswer = "Wèi xìnhào bútài qīngchu qǐng zài shuō yí biàn\n喂 信号 不太 清楚 请 再 说 一 遍",
        options = listOf(
            "Wèi xìnhào bútài qīngchu qǐng zài shuō yí biàn\n喂 信号 不太 清楚 请 再 说 一 遍",
            "Wèi wǒ yǐjīng dàodá huǒchēzhàn chūkǒu le\n喂 我 已经 到达 火车站 出口 了",
            "Wèi jīntiān wǎnshang wǒmen yìqǐ qù chīfàn ba\n喂 今天 晚上 我们 一起 去 吃饭 吧"
        ),
        audioToSpeak = "喂，信号不太清楚，请再说一遍。"
    ),

    Exercise(
        id = "u106_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        targetTranslation = "halo (telepon)",
        correctAnswer = "halo (telepon)",
        audioToSpeak = "喂",
        pictureOptions = listOf(
            PictureOption("u106_s5_p1_o7_1", "halo (telepon)", "", R.drawable.art_body_ear, true),
            PictureOption("u106_s5_p1_o7_2", "makan bersama", "", R.drawable.art_action_eat, false),
            PictureOption("u106_s5_p1_o7_3", "pusat belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u106_s5_p1_o7_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u106_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halo (telepon)",
        sentenceWithBlank = "喂 (________)",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "喂"
    ),

    Exercise(
        id = "u106_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru dan murid berbincang ramah di ruang kelas.",
        targetHanzi = "老师 和 学生 在 教室 里 亲切 谈话",
        targetPinyin = "Lǎoshī hé xuésheng zài jiàoshì lǐ qīnqiè tánhuà",
        wordChips = listOf("老师:Lǎoshī", "和:hé", "学生:xuésheng", "在:zài", "教室:jiàoshì", "里:lǐ", "亲切:qīnqiè", "谈话:tánhuà"),
        correctAnswer = "老师,和,学生,在,教室,里,亲切,谈话",
        audioToSpeak = "老师和学生在教室里亲切谈话。"
    ),

    Exercise(
        id = "u106_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s5_p1_m2_1", "谈话", "tánhuà", "percakapan"),
            MatchPairItem("u106_s5_p1_m2_2", "喂", "wèi", "sapaan telepon"),
            MatchPairItem("u106_s5_p1_m2_3", "信号", "xìnhào", "sinyal"),
            MatchPairItem("u106_s5_p1_m2_4", "亲切", "qīnqiè", "ramah hangat")
        )
    )
)

val bab106Stage5Part2Exercises = listOf(
    Exercise(
        id = "u106_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呀",
        targetPinyin = "yā",
        targetTranslation = "wah / ah",
        correctAnswer = "wah / ah",
        audioToSpeak = "呀",
        pictureOptions = listOf(
            PictureOption("u106_s5_p2_o1_1", "wah / ah", "", R.drawable.art_weather_sunny, true),
            PictureOption("u106_s5_p2_o1_2", "istirahat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u106_s5_p2_o1_3", "internet", "", R.drawable.art_digi_internet, false),
            PictureOption("u106_s5_p2_o1_4", "ruang kelas", "", R.drawable.art_edu_classroom, false)
        )
    ),

    Exercise(
        id = "u106_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wah, pemandangan matahari terbit pagi ini indah sekali!",
        targetHanzi = "呀 今天 早上 的 日出 风景 真 美",
        targetPinyin = "Yā jīntiān zǎoshang de rìchū fēngjǐng zhēn měi",
        wordChips = listOf("呀:Yā", "今天:jīntiān", "早上:zǎoshang", "的:de", "日出:rìchū", "风景:fēngjǐng", "真:zhēn", "美:měi"),
        correctAnswer = "呀,今天,早上,的,日出,风景,真,美",
        audioToSpeak = "呀，今天早上的日出风景真美！"
    ),

    Exercise(
        id = "u106_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s5_p2_m1_1", "呀", "yā", "wah / ah"),
            MatchPairItem("u106_s5_p2_m1_2", "语气", "yǔqì", "nada bicara"),
            MatchPairItem("u106_s5_p2_m1_3", "温和", "wēnhé", "lembut ramah"),
            MatchPairItem("u106_s5_p2_m1_4", "日出", "rìchū", "matahari terbit")
        )
    ),

    Exercise(
        id = "u106_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wah / ah",
        sentenceWithBlank = "呀 (________)",
        targetHanzi = "呀",
        targetPinyin = "yā",
        correctAnswer = "ya",
        keyboardKeys = listOf("y", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "呀"
    ),

    Exercise(
        id = "u106_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nada bicaranya sangat lembut dan sopan.",
        targetHanzi = "她 说话 的 语气 非常 温和 礼貌",
        targetPinyin = "Tā shuōhuà de yǔqì fēicháng wēnhé lǐmào",
        wordChips = listOf("她:Tā", "说话:shuōhuà", "的:de", "语气:yǔqì", "非常:fēicháng", "温和:wēnhé", "礼貌:lǐmào"),
        correctAnswer = "她,说话,的,语气,非常,温和,礼貌",
        illustrationRes = 0,
        audioToSpeak = "她说话的语气非常温和礼貌。"
    ),

    Exercise(
        id = "u106_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "讨论 问题 时 我们 要 注意 说话 语气",
        targetPinyin = "Tǎolùn wèntí shí wǒmen yào zhùyì shuōhuà yǔqì",
        targetTranslation = "Saat berdiskusi, kita harus memperhatikan nada bicara.",
        correctAnswer = "Tǎolùn wèntí shí wǒmen yào zhùyì shuōhuà yǔqì\n讨论 问题 时 我们 要 注意 说话 语气",
        options = listOf(
            "Tǎolùn wèntí shí wǒmen yào zhùyì shuōhuà yǔqì\n讨论 问题 时 我们 要 注意 说话 语气",
            "Tǎolùn wèntí shí wǒmen bìxū mǎshàng líkāi jiàoshì\n讨论 问题 时 我们 必须 马上 离开 教室",
            "Lǚxíng jiéshù hòu wǒmen zhǔnbèi huíjiā xiūxi\n旅行 结束 后 我们 准备 回家 休息"
        ),
        audioToSpeak = "讨论问题时，我们要注意说话的语气。"
    ),

    Exercise(
        id = "u106_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语气",
        targetPinyin = "yǔqì",
        targetTranslation = "nada bicara",
        correctAnswer = "nada bicara",
        audioToSpeak = "语气",
        pictureOptions = listOf(
            PictureOption("u106_s5_p2_o7_1", "nada bicara", "", R.drawable.art_body_mouth, true),
            PictureOption("u106_s5_p2_o7_2", "perjalanan", "", R.drawable.art_tour_travel, false),
            PictureOption("u106_s5_p2_o7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u106_s5_p2_o7_4", "kado", "", R.drawable.art_etq_gift, false)
        )
    ),

    Exercise(
        id = "u106_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nada bicara",
        sentenceWithBlank = "语气 (________)",
        targetHanzi = "语气",
        targetPinyin = "yǔqì",
        correctAnswer = "yuqi",
        keyboardKeys = listOf("y", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "语气"
    ),

    Exercise(
        id = "u106_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wah, kamu akhirnya menyelesaikan seluruh tugas dengan baik!",
        targetHanzi = "呀 你 终于 顺利 完成 了 全部 任务",
        targetPinyin = "Yā nǐ zhōngyú shùnlì wánchéng le quánbù rènwu",
        wordChips = listOf("呀:Yā", "你:nǐ", "终于:zhōngyú", "顺利:shùnlì", "完成:wánchéng", "了:le", "全部:quánbù", "任务:rènwu"),
        correctAnswer = "呀,你,终于,顺利,完成,了,全部,任务",
        audioToSpeak = "呀，你终于顺利完成了全部任务！"
    ),

    Exercise(
        id = "u106_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s5_p2_m2_1", "谈话", "tánhuà", "berbincang"),
            MatchPairItem("u106_s5_p2_m2_2", "喂", "wèi", "halo (telepon)"),
            MatchPairItem("u106_s5_p2_m2_3", "呀", "yā", "wah / ah"),
            MatchPairItem("u106_s5_p2_m2_4", "语气", "yǔqì", "nada bicara")
        )
    )
)
