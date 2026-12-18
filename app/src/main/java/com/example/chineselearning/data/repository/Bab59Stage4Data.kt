package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage4Part1Exercises = listOf(
    Exercise(
        id = "u59_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "态度",
        targetPinyin = "tàidù",
        targetTranslation = "sikap",
        correctAnswer = "sikap",
        audioToSpeak = "态度",
        pictureOptions = listOf(
            PictureOption("u59_s4_p1_opt1_1", "sikap", "", R.drawable.art_two_friends, true),
            PictureOption("u59_s4_p1_opt1_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u59_s4_p1_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u59_s4_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u59_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sikap belajarnya yang tekun patut kita teladani bersama.",
        targetHanzi = "她 认真 的 学习 态度 值得 我们 学习",
        targetPinyin = "Tā rènzhēn de xuéxí tàidù zhídé wǒmen xuéxí",
        wordChips = listOf("她:Tā", "认真:rènzhēn", "的:de", "学习:xuéxí", "态度:tàidù", "值得:zhídé", "我们:wǒmen", "学习:xuéxí"),
        correctAnswer = "她,认真,的,学习,态度,值得,我们,学习",
        audioToSpeak = "她认真的学习态度值得我们学习。"
    ),

    Exercise(
        id = "u59_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s4_p1_m3_1", "态度", "tàidù", "sikap"),
            MatchPairItem("u59_s4_p1_m3_2", "细心", "xìxīn", "teliti / cermat"),
            MatchPairItem("u59_s4_p1_m3_3", "值得", "zhídé", "layak / patut"),
            MatchPairItem("u59_s4_p1_m3_4", "服务", "fúwù", "pelayanan")
        )
    ),

    Exercise(
        id = "u59_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sikap / cara bersikap",
        sentenceWithBlank = "态度 (________)",
        targetHanzi = "态度",
        targetPinyin = "tàidù",
        correctAnswer = "taidu",
        keyboardKeys = listOf("t", "a", "i", "d", "u", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "态度"
    ),

    Exercise(
        id = "u59_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perawat itu bekerja sangat teliti dan penuh perhatian kepada pasien.",
        targetHanzi = "那位 护士 工作 非常 细心 周到",
        targetPinyin = "Nàwèi hùshi gōngzuò fēicháng xìxīn zhōudào",
        wordChips = listOf("那位:Nàwèi", "护士:hùshi", "工作:gōngzuò", "非常:fēicháng", "细心:xìxīn", "周到:zhōudào"),
        correctAnswer = "那位,护士,工作,非常,细心,周到",
        illustrationRes = 0,
        audioToSpeak = "那位护士工作非常细心周到。"
    ),

    Exercise(
        id = "u59_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 酒店 员工 的 服务 态度 非常 友好",
        targetPinyin = "Zhèjiā jiǔdiàn yuángōng de fúwù tàidù fēicháng yǒuhǎo",
        targetTranslation = "Sikap pelayanan para staf di hotel ini sangat ramah.",
        correctAnswer = "Zhèjiā jiǔdiàn yuángōng de fúwù tàidù fēicháng yǒuhǎo\n这家 酒店 员工 的 服务 态度 非常 友好",
        options = listOf(
            "Zhèjiā jiǔdiàn yuángōng de fúwù tàidù fēicháng yǒuhǎo\n这家 酒店 员工 的 服务 态度 非常 友好",
            "Nàzuò gōngyuán zhōuwéi de zìrán fēngjǐng fēicháng yōuměi\n那座 公园 周围 的 自然 风景 非常 优美",
            "Zhèmén kèchéng lǎoshī de jiàoxué fāngfǎ fēicháng shēngdòng\n这门 课程 老师 的 教学 方法 非常 生动"
        ),
        audioToSpeak = "这家酒店员工的服务态度非常友好。"
    ),

    Exercise(
        id = "u59_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细心",
        targetPinyin = "xìxīn",
        targetTranslation = "teliti cermat",
        correctAnswer = "teliti cermat",
        audioToSpeak = "细心",
        pictureOptions = listOf(
            PictureOption("u59_s4_p1_opt7_1", "teliti cermat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u59_s4_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u59_s4_p1_opt7_3", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u59_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u59_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teliti / cermat",
        sentenceWithBlank = "细心 (________)",
        targetHanzi = "细心",
        targetPinyin = "xìxīn",
        correctAnswer = "xixin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "细心"
    ),

    Exercise(
        id = "u59_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dengan teliti memeriksa setiap baris data di laporan itu.",
        targetHanzi = "她 细心 地 核对 了 报告 里 的 数据",
        targetPinyin = "Tā xìxīn de héduì le bàogào lǐ de shùjù",
        wordChips = listOf("她:Tā", "细心:xìxīn", "地:de", "核对:héduì", "了:le", "报告:bàogào", "里:lǐ", "的:de", "数据:shùjù"),
        correctAnswer = "她,细心,地,核对,了,报告,里,的,数据",
        audioToSpeak = "她细心地核对了报告里的数据。"
    ),

    Exercise(
        id = "u59_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s4_p1_m10_1", "态度", "tàidù", "sikap"),
            MatchPairItem("u59_s4_p1_m10_2", "细心", "xìxīn", "teliti cermat"),
            MatchPairItem("u59_s4_p1_m10_3", "周到", "zhōudào", "saksama penuh perhatian"),
            MatchPairItem("u59_s4_p1_m10_4", "数据", "shùjù", "data angka")
        )
    )
)

val bab59Stage4Part2Exercises = listOf(
    Exercise(
        id = "u59_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性",
        targetPinyin = "xìng",
        targetTranslation = "sifat karakter",
        correctAnswer = "sifat karakter",
        audioToSpeak = "性",
        pictureOptions = listOf(
            PictureOption("u59_s4_p2_opt1_1", "sifat karakter", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u59_s4_p2_opt1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u59_s4_p2_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u59_s4_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u59_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menyadari pentingnya menjaga keamanan data pribadi.",
        targetHanzi = "大家 意识 到 了 保护 安全 的 重要性",
        targetPinyin = "Dàjiā yìshi dào le bǎohù ānquán de zhòngyàoxìng",
        wordChips = listOf("大家:Dàjiā", "意识:yìshi", "到:dào", "了:le", "保护:bǎohù", "安全:ānquán", "的:de", "重要性:zhòngyàoxìng"),
        correctAnswer = "大家,意识,到,了,保护,安全,的,重要性",
        audioToSpeak = "大家意识到了保护安全的重要性。"
    ),

    Exercise(
        id = "u59_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s4_p2_m3_1", "性", "xìng", "sifat / karakter (-itas)"),
            MatchPairItem("u59_s4_p2_m3_2", "性格", "xìnggé", "kepribadian / karakter"),
            MatchPairItem("u59_s4_p2_m3_3", "开朗", "kāilǎng", "ceria terbuka"),
            MatchPairItem("u59_s4_p2_m3_4", "重要", "zhòngyào", "penting")
        )
    ),

    Exercise(
        id = "u59_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sifat / karakter (akhiran)",
        sentenceWithBlank = "性 (________)",
        targetHanzi = "性",
        targetPinyin = "xìng",
        correctAnswer = "xing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "性"
    ),

    Exercise(
        id = "u59_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kepribadiannya sangat ceria sehingga mudah akrab dengan semua orang.",
        targetHanzi = "她的 性格 很 开朗 容易 和 大家 相处",
        targetPinyin = "Tāde xìnggé hěn kāilǎng róngyì hé dàjiā xiāngchǔ",
        wordChips = listOf("她的:Tāde", "性格:xìnggé", "很:hěn", "开朗:kāilǎng", "容易:róngyì", "和:hé", "大家:dàjiā", "相处:xiāngchǔ"),
        correctAnswer = "她的,性格,很,开朗,容易,和,大家,相处",
        illustrationRes = 0,
        audioToSpeak = "她的性格很开朗，容易和大家相处。"
    ),

    Exercise(
        id = "u59_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "兄弟 俩 性格 不同 但 关系 很 好",
        targetPinyin = "Xiōngdì liǎ xìnggé bùtóng dàn guānxi hěn hǎo",
        targetTranslation = "Meskipun kepribadian kedua saudara itu berbeda, hubungan mereka sangat akrab.",
        correctAnswer = "Xiōngdì liǎ xìnggé bùtóng dàn guānxi hěn hǎo\n兄弟 俩 性格 不同 但 关系 很 好",
        options = listOf(
            "Xiōngdì liǎ xìnggé bùtóng dàn guānxi hěn hǎo\n兄弟 俩 性格 不同 但 关系 很 好",
            "Tiānqì suī hánlěng dàn dàjiā xīnqíng hěn nuǎn\n天气 虽 寒冷 但 大家 心情 很 暖",
            "Lùchéng suī yáoyuǎn dàn yántú fēngjǐng hěn měi\n路程 虽 遥远 但 沿途 风景 很 美"
        ),
        audioToSpeak = "兄弟俩性格不同，但关系很好。"
    ),

    Exercise(
        id = "u59_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性格",
        targetPinyin = "xìnggé",
        targetTranslation = "kepribadian",
        correctAnswer = "kepribadian",
        audioToSpeak = "性格",
        pictureOptions = listOf(
            PictureOption("u59_s4_p2_opt7_1", "kepribadian", "", R.drawable.art_child_girl, true),
            PictureOption("u59_s4_p2_opt7_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u59_s4_p2_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u59_s4_p2_opt7_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u59_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepribadian / karakter",
        sentenceWithBlank = "性格 (________)",
        targetHanzi = "性格",
        targetPinyin = "xìnggé",
        correctAnswer = "xingge",
        keyboardKeys = listOf("x", "i", "n", "g", "e", "a", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "性格"
    ),

    Exercise(
        id = "u59_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana ini memiliki tingkat kelayakan praktis yang sangat tinggi.",
        targetHanzi = "这个 方案 的 可行性 非常 高",
        targetPinyin = "Zhège fāng’àn de kěxíngxìng fēicháng gāo",
        wordChips = listOf("这个:Zhège", "方案:fāng’àn", "的:de", "可行性:kěxíngxìng", "非常:fēicháng", "高:gāo"),
        correctAnswer = "这个,方案,的,可行性,非常,高",
        audioToSpeak = "这个方案的可行性非常高。"
    ),

    Exercise(
        id = "u59_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s4_p2_m10_1", "态度", "tàidù", "sikap"),
            MatchPairItem("u59_s4_p2_m10_2", "细心", "xìxīn", "teliti"),
            MatchPairItem("u59_s4_p2_m10_3", "性", "xìng", "sifat karakter"),
            MatchPairItem("u59_s4_p2_m10_4", "性格", "xìnggé", "kepribadian")
        )
    )
)
