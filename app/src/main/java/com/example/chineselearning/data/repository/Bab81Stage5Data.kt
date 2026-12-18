package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage5Part1Exercises = listOf(
    Exercise(
        id = "u81_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入住",
        targetPinyin = "rùzhù",
        targetTranslation = "check-in hotel",
        correctAnswer = "check-in hotel",
        audioToSpeak = "入住",
        pictureOptions = listOf(
            PictureOption("u81_s5_p1_opt1_1", "check-in hotel", "", R.drawable.art_tour_hotel, true),
            PictureOption("u81_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u81_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u81_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u81_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami tiba di hotel pukul dua siang untuk mengurus check-in.",
        targetHanzi = "我们 下午 两点 到 酒店 办理 入住 。",
        targetPinyin = "Wǒmen xiàwǔ liǎngdiǎn dào jiǔdiàn bànlǐ rùzhù .",
        wordChips = listOf("我们:Wǒmen", "下午:xiàwǔ", "两点:liǎngdiǎn", "到:dào", "酒店:jiǔdiàn", "办理:bànlǐ", "入住:rùzhù", "。:."),
        correctAnswer = "我们,下午,两点,到,酒店,办理,入住,。",
        audioToSpeak = "我们下午两点到酒店办理入住。"
    ),

    Exercise(
        id = "u81_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s5_p1_m3_1", "入住", "rùzhù", "check-in / menginap"),
            MatchPairItem("u81_s5_p1_m3_2", "推迟", "tuīchí", "menunda"),
            MatchPairItem("u81_s5_p1_m3_3", "前台", "qiántái", "resepsionis"),
            MatchPairItem("u81_s5_p1_m3_4", "退房", "tuìfáng", "check-out")
        )
    ),

    Exercise(
        id = "u81_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "check-in hotel",
        sentenceWithBlank = "入住 (________)",
        targetHanzi = "入住",
        targetPinyin = "rùzhù",
        correctAnswer = "ruzhu",
        keyboardKeys = listOf("r", "u", "z", "h", "a", "e", "i", "o", "n", "g", "d", "t"),
        audioToSpeak = "入住"
    ),

    Exercise(
        id = "u81_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena cuaca buruk, waktu keberangkatan ditunda satu jam.",
        targetHanzi = "由于 天气 不 好 ， 起飞 时间 推迟 了 一 小时 。",
        targetPinyin = "Yóuyú tiānqì bù hǎo , qǐfēi shíjiān tuīchí le yì xiǎoshí .",
        wordChips = listOf("由于:Yóuyú", "天气:tiānqì", "不:bù", "好:hǎo", "，:,", "起飞:qǐfēi", "时间:shíjiān", "推迟:tuīchí", "了:le", "一:yì", "小时:xiǎoshí", "。:."),
        correctAnswer = "由于,天气,不,好,，,起飞,时间,推迟,了,一,小时,。",
        illustrationRes = 0,
        audioToSpeak = "由于天气不好，起飞时间推迟了一小时。"
    ),

    Exercise(
        id = "u81_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办理 入住 手续 时 ， 请 出示 您 的 护照 。",
        targetPinyin = "Bànlǐ rùzhù shǒuxù shí , qǐng chūshì nín de hùzhào .",
        targetTranslation = "Saat mengurus prosedur check-in, harap tunjukkan paspor Anda.",
        correctAnswer = "Bànlǐ rùzhù shǒuxù shí , qǐng chūshì nín de hùzhào .\n办理 入住 手续 时 ， 请 出示 您 的 护照 。",
        options = listOf(
            "Bànlǐ rùzhù shǒuxù shí , qǐng chūshì nín de hùzhào .\n办理 入住 手续 时 ， 请 出示 您 的 护照 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí xiě hànzì .\n我们 每天 晚上 都 在 家 练习 写 汉字 。",
            "Zhè jiā kāfēiguǎn de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 咖啡馆 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "办理入住手续时，请出示您的护照。"
    ),

    Exercise(
        id = "u81_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推迟",
        targetPinyin = "tuīchí",
        targetTranslation = "menunda",
        correctAnswer = "menunda",
        audioToSpeak = "推迟",
        pictureOptions = listOf(
            PictureOption("u81_s5_p1_opt7_1", "menunda", "", R.drawable.art_time_clock, true),
            PictureOption("u81_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u81_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u81_s5_p1_opt7_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u81_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunda",
        sentenceWithBlank = "推迟 (________)",
        targetHanzi = "推迟",
        targetPinyin = "tuīchí",
        correctAnswer = "tuichi",
        keyboardKeys = listOf("t", "u", "i", "c", "h", "a", "e", "o", "n", "g", "d", "k"),
        audioToSpeak = "推迟"
    ),

    Exercise(
        id = "u81_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat besok ditunda sampai hari Jumat pagi.",
        targetHanzi = "明天 的 会议 推迟 到 星期五 上午 了 。",
        targetPinyin = "Míngtiān de huìyì tuīchí dào xīngqīwǔ shàngwǔ le .",
        wordChips = listOf("明天:Míngtiān", "的:de", "会议:huìyì", "推迟:tuīchí", "到:dào", "星期五:xīngqīwǔ", "上午:shàngwǔ", "了:le", "。:."),
        correctAnswer = "明天,的,会议,推迟,到,星期五,上午,了,。",
        audioToSpeak = "明天的会议推迟到星期五上午了。"
    ),

    Exercise(
        id = "u81_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s5_p1_m10_1", "入住", "rùzhù", "check-in"),
            MatchPairItem("u81_s5_p1_m10_2", "推迟", "tuīchí", "diundur / tunda"),
            MatchPairItem("u81_s5_p1_m10_3", "出示", "chūshì", "menunjukkan"),
            MatchPairItem("u81_s5_p1_m10_4", "酒店", "jiǔdiàn", "hotel")
        )
    )
)

val bab81Stage5Part2Exercises = listOf(
    Exercise(
        id = "u81_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转机",
        targetPinyin = "zhuǎnjī",
        targetTranslation = "transit pesawat",
        correctAnswer = "transit pesawat",
        audioToSpeak = "转机",
        pictureOptions = listOf(
            PictureOption("u81_s5_p2_opt1_1", "transit pesawat", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u81_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u81_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u81_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u81_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pergi ke Eropa kali ini kami harus transit di Singapura.",
        targetHanzi = "这次 去 欧洲 我们 要 在 新加坡 转机 。",
        targetPinyin = "Zhècì qù Ōuzhōu wǒmen yào zài Xīnjiāpō zhuǎnjī .",
        wordChips = listOf("这次:Zhècì", "去:qù", "欧洲:Ōuzhōu", "我们:wǒmen", "要:yào", "在:zài", "新加坡:Xīnjiāpō", "转机:zhuǎnjī", "。:."),
        correctAnswer = "这次,去,欧洲,我们,要,在,新加坡,转机,。",
        audioToSpeak = "这次去欧洲我们要在新加坡转机。"
    ),

    Exercise(
        id = "u81_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s5_p2_m3_1", "转机", "zhuǎnjī", "transit pesawat"),
            MatchPairItem("u81_s5_p2_m3_2", "座位", "zuòwèi", "kursi / tempat duduk"),
            MatchPairItem("u81_s5_p2_m3_3", "靠窗", "kàochuāng", "dekat jendela"),
            MatchPairItem("u81_s5_p2_m3_4", "直飞", "zhífēi", "terbang langsung")
        )
    ),

    Exercise(
        id = "u81_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "transit pesawat",
        sentenceWithBlank = "转机 (________)",
        targetHanzi = "转机",
        targetPinyin = "zhuǎnjī",
        correctAnswer = "zhuanji",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "j", "i", "e", "o", "b", "d", "k"),
        audioToSpeak = "转机"
    ),

    Exercise(
        id = "u81_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, apakah saya bisa memilih kursi dekat jendela?",
        targetHanzi = "请问 我 可以 选 一个 靠窗 的 座位 吗 ？",
        targetPinyin = "Qǐngwèn wǒ kěyǐ xuǎn yígè kàochuāng de zuòwèi ma ?",
        wordChips = listOf("请问:Qǐngwèn", "我:wǒ", "可以:kěyǐ", "选:xuǎn", "一个:yígè", "靠窗:kàochuāng", "的:de", "座位:zuòwèi", "吗:ma", "？:?"),
        correctAnswer = "请问,我,可以,选,一个,靠窗,的,座位,吗,？",
        illustrationRes = 0,
        audioToSpeak = "请问我可以选一个靠窗的座位吗？"
    ),

    Exercise(
        id = "u81_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "趁着 转机 的 时间 ， 我 顺便 逛 了 免税店 。",
        targetPinyin = "Chènzhe zhuǎnjī de shíjiān , wǒ shùnbiàn guàng le miǎnshuìdiàn .",
        targetTranslation = "Mumpung waktu transit, saya sekalian jalan-jalan di toko bebas bea.",
        correctAnswer = "Chènzhe zhuǎnjī de shíjiān , wǒ shùnbiàn guàng le miǎnshuìdiàn .\n趁着 转机 的 时间 ， 我 顺便 逛 了 免税店 。",
        options = listOf(
            "Chènzhe zhuǎnjī de shíjiān , wǒ shùnbiàn guàng le miǎnshuìdiàn .\n趁着 转机 的 时间 ， 我 顺便 逛 了 免税店 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài páshān .\n今天 天气 非常 暖和 ， 适合 去 郊外 爬山 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "趁着转机的时间，我顺便逛了免税店。"
    ),

    Exercise(
        id = "u81_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "座位",
        targetPinyin = "zuòwèi",
        targetTranslation = "kursi",
        correctAnswer = "kursi",
        audioToSpeak = "座位",
        pictureOptions = listOf(
            PictureOption("u81_s5_p2_opt7_1", "kursi", "", R.drawable.art_fam_chair, true),
            PictureOption("u81_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u81_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u81_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u81_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kursi / tempat duduk",
        sentenceWithBlank = "座位 (________)",
        targetHanzi = "座位",
        targetPinyin = "zuòwèi",
        correctAnswer = "zuowei",
        keyboardKeys = listOf("z", "u", "o", "w", "e", "i", "a", "n", "g", "b", "d", "h"),
        audioToSpeak = "座位"
    ),

    Exercise(
        id = "u81_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan duduk sesuai nomor kursi yang tertera pada boarding pass.",
        targetHanzi = "请 按照 登机牌 上 的 座位 号 入座 。",
        targetPinyin = "Qǐng ànzhào dēngjīpái shàng de zuòwèi hào rùzuò .",
        wordChips = listOf("请:Qǐng", "按照:ànzhào", "登机牌:dēngjīpái", "上:shàng", "的:de", "座位:zuòwèi", "号:hào", "入座:rùzuò", "。:."),
        correctAnswer = "请,按照,登机牌,上,的,座位,号,入座,。",
        audioToSpeak = "请按照登机牌上的座位号入座。"
    ),

    Exercise(
        id = "u81_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s5_p2_m10_1", "转机", "zhuǎnjī", "ganti pesawat"),
            MatchPairItem("u81_s5_p2_m10_2", "座位", "zuòwèi", "tempat duduk"),
            MatchPairItem("u81_s5_p2_m10_3", "免税店", "miǎnshuìdiàn", "toko bebas bea"),
            MatchPairItem("u81_s5_p2_m10_4", "入座", "rùzuò", "duduk di kursi")
        )
    )
)
