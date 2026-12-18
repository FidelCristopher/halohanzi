package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage2Part1Exercises = listOf(
    Exercise(
        id = "u58_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感觉",
        targetPinyin = "gǎnjué",
        targetTranslation = "merasakan",
        correctAnswer = "merasakan",
        audioToSpeak = "感觉",
        pictureOptions = listOf(
            PictureOption("u58_s2_p1_opt1_1", "merasakan", "", R.drawable.art_med_healthy, true),
            PictureOption("u58_s2_p1_opt1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u58_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u58_s2_p1_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u58_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berolahraga saya merasakan seluruh tubuh sangat segar.",
        targetHanzi = "运动 以后 我 感觉 全身 很 轻松",
        targetPinyin = "Yùndòng yǐhòu wǒ gǎnjué quánshēn hěn qīngsōng",
        wordChips = listOf("运动:Yùndòng", "以后:yǐhòu", "我:wǒ", "感觉:gǎnjué", "全身:quánshēn", "很:hěn", "轻松:qīngsōng"),
        correctAnswer = "运动,以后,我,感觉,全身,很,轻松",
        audioToSpeak = "运动以后，我感觉全身很轻松。"
    ),

    Exercise(
        id = "u58_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s2_p1_m3_1", "感觉", "gǎnjué", "perasaan / merasa"),
            MatchPairItem("u58_s2_p1_m3_2", "感情", "gǎnqíng", "emosi / ikatan batin"),
            MatchPairItem("u58_s2_p1_m3_3", "轻松", "qīngsōng", "ringan santai"),
            MatchPairItem("u58_s2_p1_m3_4", "深厚", "shēnhòu", "mendalam erat")
        )
    ),

    Exercise(
        id = "u58_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perasaan / merasakan",
        sentenceWithBlank = "感觉 (________)",
        targetHanzi = "感觉",
        targetPinyin = "gǎnjué",
        correctAnswer = "ganjue",
        keyboardKeys = listOf("g", "a", "n", "j", "u", "e", "i", "o", "b", "d", "h", "l"),
        audioToSpeak = "感觉"
    ),

    Exercise(
        id = "u58_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka berteman puluhan tahun sehingga ikatan perasaannya sangat dalam.",
        targetHanzi = "他们 认识 多年 感情 非常 深厚",
        targetPinyin = "Tāmen rènshi duōnián gǎnqíng fēicháng shēnhòu",
        wordChips = listOf("他们:Tāmen", "认识:rènshi", "多年:duōnián", "感情:gǎnqíng", "非常:fēicháng", "深厚:shēnhòu"),
        correctAnswer = "他们,认识,多年,感情,非常,深厚",
        illustrationRes = 0,
        audioToSpeak = "他们认识多年，感情非常深厚。"
    ),

    Exercise(
        id = "u58_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 凉爽 让人 感觉 很 舒服",
        targetPinyin = "Jīntiān tiānqì liángshuǎng ràngrén gǎnjué hěn shūfu",
        targetTranslation = "Hari ini cuaca agak sejuk sehingga terasa sangat nyaman.",
        correctAnswer = "Jīntiān tiānqì liángshuǎng ràngrén gǎnjué hěn shūfu\n今天 天气 凉爽 让人 感觉 很 舒服",
        options = listOf(
            "Jīntiān tiānqì liángshuǎng ràngrén gǎnjué hěn shūfu\n今天 天气 凉爽 让人 感觉 很 舒服",
            "Zhèběn cídiǎn shíyòng bāngzhù dàjiā xué Hànyǔ\n这本 词典 实用 帮助 大家 学 汉语",
            "Nàzuò qiáoliáng kuānchang liánjiē dōngxī liǎng àn\n那座 桥梁 宽敞 连接 东西 两 岸"
        ),
        audioToSpeak = "今天天气凉爽，让人感觉很舒服。"
    ),

    Exercise(
        id = "u58_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感情",
        targetPinyin = "gǎnqíng",
        targetTranslation = "ikatan perasaan",
        correctAnswer = "ikatan perasaan",
        audioToSpeak = "感情",
        pictureOptions = listOf(
            PictureOption("u58_s2_p1_opt7_1", "ikatan perasaan", "", R.drawable.art_rel_couple, true),
            PictureOption("u58_s2_p1_opt7_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u58_s2_p1_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u58_s2_p1_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u58_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "emosi / perasaan batin",
        sentenceWithBlank = "感情 (________)",
        targetHanzi = "感情",
        targetPinyin = "gǎnqíng",
        correctAnswer = "ganqing",
        keyboardKeys = listOf("g", "a", "n", "q", "i", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "感情"
    ),

    Exercise(
        id = "u58_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sering berkomunikasi dapat mempererat ikatan perasaan antar keluarga.",
        targetHanzi = "多 交流 能 增进 家人 的 感情",
        targetPinyin = "Duō jiāoliú néng zēngjìn jiārén de gǎnqíng",
        wordChips = listOf("多:Duō", "交流:jiāoliú", "能:néng", "增进:zēngjìn", "家人:jiārén", "的:de", "感情:gǎnqíng"),
        correctAnswer = "多,交流,能,增进,家人,的,感情",
        audioToSpeak = "多交流能增进家人的感情。"
    ),

    Exercise(
        id = "u58_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s2_p1_m10_1", "感觉", "gǎnjué", "merasakan"),
            MatchPairItem("u58_s2_p1_m10_2", "感情", "gǎnqíng", "ikatan perasaan"),
            MatchPairItem("u58_s2_p1_m10_3", "舒服", "shūfu", "nyaman lega"),
            MatchPairItem("u58_s2_p1_m10_4", "增进", "zēngjìn", "mempererat")
        )
    )
)

val bab58Stage2Part2Exercises = listOf(
    Exercise(
        id = "u58_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后悔",
        targetPinyin = "hòuhuǐ",
        targetTranslation = "menyesal",
        correctAnswer = "menyesal",
        audioToSpeak = "后悔",
        pictureOptions = listOf(
            PictureOption("u58_s2_p2_opt1_1", "menyesal", "", R.drawable.art_child_boy, true),
            PictureOption("u58_s2_p2_opt1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u58_s2_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u58_s2_p2_opt1_4", "tiket", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u58_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat menyesal melewatkan kesempatan berharga itu.",
        targetHanzi = "错过了 那个 机会 他 非常 后悔",
        targetPinyin = "Cuòguòle nàge jīhuì tā fēicháng hòuhuǐ",
        wordChips = listOf("错过了:Cuòguòle", "那个:nàge", "机会:jīhuì", "他:tā", "非常:fēicháng", "后悔:hòuhuǐ"),
        correctAnswer = "错过了,那个,机会,他,非常,后悔",
        audioToSpeak = "错过了那个机会，他非常后悔。"
    ),

    Exercise(
        id = "u58_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s2_p2_m3_1", "后悔", "hòuhuǐ", "menyesali"),
            MatchPairItem("u58_s2_p2_m3_2", "激动", "jīdòng", "terharu / bersemangat"),
            MatchPairItem("u58_s2_p2_m3_3", "决定", "juédìng", "keputusan"),
            MatchPairItem("u58_s2_p2_m3_4", "消息", "xiāoxi", "kabar berita")
        )
    ),

    Exercise(
        id = "u58_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyesal / menyesali",
        sentenceWithBlank = "后悔 (________)",
        targetHanzi = "后悔",
        targetPinyin = "hòuhuǐ",
        correctAnswer = "houhui",
        keyboardKeys = listOf("h", "o", "u", "i", "a", "e", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "后悔"
    ),

    Exercise(
        id = "u58_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar kabar lulus ujian itu, dia sangat terharu dan gembira.",
        targetHanzi = "听到 录取 消息 她 激动 得 说不出话",
        targetPinyin = "Tīngdào lùqǔ xiāoxi tā jīdòng de shuōbuchūhuà",
        wordChips = listOf("听到:Tīngdào", "录取:lùqǔ", "消息:xiāoxi", "她:tā", "激动:jīdòng", "得:de", "说不出话:shuōbuchūhuà"),
        correctAnswer = "听到,录取,消息,她,激动,得,说不出话",
        illustrationRes = 0,
        audioToSpeak = "听到录取消息，她激动得说不出话。"
    ),

    Exercise(
        id = "u58_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 决定 前 想 清楚 以免 将来 后悔",
        targetPinyin = "Zuò juédìng qián xiǎng qīngchu yǐmiǎn jiānglái hòuhuǐ",
        targetTranslation = "Sebelum mengambil keputusan pikirkan matang agar tidak menyesal nanti.",
        correctAnswer = "Zuò juédìng qián xiǎng qīngchu yǐmiǎn jiānglái hòuhuǐ\n做 决定 前 想 清楚 以免 将来 后悔",
        options = listOf(
            "Zuò juédìng qián xiǎng qīngchu yǐmiǎn jiānglái hòuhuǐ\n做 决定 前 想 清楚 以免 将来 后悔",
            "Jìn jiàoshì qián guān shǒujī yǐmiǎn yǐngxiǎng dàjiā\n进 教室 前 关 手机 以免 影响 大家",
            "Chū mén qián dài yǔsǎn yǐmiǎn lùshang línyǔ\n出 门 前 带 雨伞 以免 路上 淋雨"
        ),
        audioToSpeak = "做决定前想清楚，以免将来后悔。"
    ),

    Exercise(
        id = "u58_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激动",
        targetPinyin = "jīdòng",
        targetTranslation = "terharu semangat",
        correctAnswer = "terharu semangat",
        audioToSpeak = "激动",
        pictureOptions = listOf(
            PictureOption("u58_s2_p2_opt7_1", "terharu semangat", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u58_s2_p2_opt7_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u58_s2_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u58_s2_p2_opt7_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u58_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersemangat / terharu",
        sentenceWithBlank = "激动 (________)",
        targetHanzi = "激动",
        targetPinyin = "jīdòng",
        correctAnswer = "jidong",
        keyboardKeys = listOf("j", "i", "d", "o", "n", "g", "a", "e", "u", "b", "h", "l"),
        audioToSpeak = "激动"
    ),

    Exercise(
        id = "u58_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh penonton di stadion sangat bergelora saat gol tercipta.",
        targetHanzi = "进球 的 那一刻 观众 非常 激动",
        targetPinyin = "Jìnqiú de nàyíkè guānzhòng fēicháng jīdòng",
        wordChips = listOf("进球:Jìnqiú", "的:de", "那一刻:nàyíkè", "观众:guānzhòng", "非常:fēicháng", "激动:jīdòng"),
        correctAnswer = "进球,的,那一刻,观众,非常,激动",
        audioToSpeak = "进球的那一刻，观众非常激动。"
    ),

    Exercise(
        id = "u58_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s2_p2_m10_1", "感觉", "gǎnjué", "merasakan"),
            MatchPairItem("u58_s2_p2_m10_2", "感情", "gǎnqíng", "ikatan perasaan"),
            MatchPairItem("u58_s2_p2_m10_3", "后悔", "hòuhuǐ", "menyesal"),
            MatchPairItem("u58_s2_p2_m10_4", "激动", "jīdòng", "terharu semangat")
        )
    )
)
