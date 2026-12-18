package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage5Part1Exercises = listOf(
    Exercise(
        id = "u58_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心情",
        targetPinyin = "xīnqíng",
        targetTranslation = "suasana hati",
        correctAnswer = "suasana hati",
        audioToSpeak = "心情",
        pictureOptions = listOf(
            PictureOption("u58_s5_p1_opt1_1", "suasana hati", "", R.drawable.art_weather_sunny, true),
            PictureOption("u58_s5_p1_opt1_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u58_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u58_s5_p1_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u58_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca cerah hari ini membuat suasana hati saya sangat gembira.",
        targetHanzi = "今天 阳光 灿烂 我 心情 非常 愉快",
        targetPinyin = "Jīntiān yángguāng cànlàn wǒ xīnqíng fēicháng yúkuài",
        wordChips = listOf("今天:Jīntiān", "阳光:yángguāng", "灿烂:cànlàn", "我:wǒ", "心情:xīnqíng", "非常:fēicháng", "愉快:yúkuài"),
        correctAnswer = "今天,阳光,灿烂,我,心情,非常,愉快",
        audioToSpeak = "今天阳光灿烂，我心情非常愉快。"
    ),

    Exercise(
        id = "u58_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s5_p1_m3_1", "心情", "xīnqíng", "suasana hati"),
            MatchPairItem("u58_s5_p1_m3_2", "兴奋", "xīngfèn", "bersemangat gembira"),
            MatchPairItem("u58_s5_p1_m3_3", "愉快", "yúkuài", "riang gembira"),
            MatchPairItem("u58_s5_p1_m3_4", "旅行", "lǚxíng", "berwisata")
        )
    ),

    Exercise(
        id = "u58_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana hati",
        sentenceWithBlank = "心情 (________)",
        targetHanzi = "心情",
        targetPinyin = "xīnqíng",
        correctAnswer = "xinqing",
        keyboardKeys = listOf("x", "i", "n", "q", "g", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "心情"
    ),

    Exercise(
        id = "u58_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok akan pergi bertamasya, anak-anak sangat bersemangat hingga sulit tidur.",
        targetHanzi = "明天 要 去 郊游 孩子们 非常 兴奋",
        targetPinyin = "Míngtiān yào qù jiāoyóu háizimen fēicháng xīngfèn",
        wordChips = listOf("明天:Míngtiān", "要:yào", "去:qù", "郊游:jiāoyóu", "孩子们:háizimen", "非常:fēicháng", "兴奋:xīngfèn"),
        correctAnswer = "明天,要,去,郊游,孩子们,非常,兴奋",
        illustrationRes = 0,
        audioToSpeak = "明天要去郊游，孩子们非常兴奋。"
    ),

    Exercise(
        id = "u58_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "心情 不好 时 出去 散步 能 放松",
        targetPinyin = "Xīnqíng bùhǎo shí chūqù sànbù néng fàngsōng",
        targetTranslation = "Saat suasana hati sedang kurang baik, berjalan kaki bisa menenangkan pikiran.",
        correctAnswer = "Xīnqíng bùhǎo shí chūqù sànbù néng fàngsōng\n心情 不好 时 出去 散步 能 放松",
        options = listOf(
            "Xīnqíng bùhǎo shí chūqù sànbù néng fàngsōng\n心情 不好 时 出去 散步 能 放松",
            "Zhōumò fàngjià shí qù túshūguǎn kàn lìshǐ\n周末 放假 时 去 图书馆 看 历史",
            "Zǎoshang qǐchuáng hòu hē bēi wēnshuǐ hěn jiànkāng\n早上 起床 后 喝 杯 温水 很 健康"
        ),
        audioToSpeak = "心情不好时，出去散步能放松。"
    ),

    Exercise(
        id = "u58_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兴奋",
        targetPinyin = "xīngfèn",
        targetTranslation = "gembira semangat",
        correctAnswer = "gembira semangat",
        audioToSpeak = "兴奋",
        pictureOptions = listOf(
            PictureOption("u58_s5_p1_opt7_1", "gembira semangat", "", R.drawable.art_sport_running, true),
            PictureOption("u58_s5_p1_opt7_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u58_s5_p1_opt7_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u58_s5_p1_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u58_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersemangat / gembira",
        sentenceWithBlank = "兴奋 (________)",
        targetHanzi = "兴奋",
        targetPinyin = "xīngfèn",
        correctAnswer = "xingfen",
        keyboardKeys = listOf("x", "i", "n", "g", "f", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "兴奋"
    ),

    Exercise(
        id = "u58_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar kabar baik itu, semua orang bersorak penuh semangat.",
        targetHanzi = "听到 好 消息 大家 兴奋 得 鼓掌",
        targetPinyin = "Tīngdào hǎo xiāoxi dàjiā xīngfèn de gǔzhǎng",
        wordChips = listOf("听到:Tīngdào", "好:hǎo", "消息:xiāoxi", "大家:dàjiā", "兴奋:xīngfèn", "得:de", "鼓掌:gǔzhǎng"),
        correctAnswer = "听到,好,消息,大家,兴奋,得,鼓掌",
        audioToSpeak = "听到好消息，大家兴奋得鼓掌。"
    ),

    Exercise(
        id = "u58_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s5_p1_m10_1", "心情", "xīnqíng", "suasana hati"),
            MatchPairItem("u58_s5_p1_m10_2", "兴奋", "xīngfèn", "bersemangat"),
            MatchPairItem("u58_s5_p1_m10_3", "郊游", "jiāoyóu", "bertamasya"),
            MatchPairItem("u58_s5_p1_m10_4", "鼓掌", "gǔzhǎng", "bertepuk tangan")
        )
    )
)

val bab58Stage5Part2Exercises = listOf(
    Exercise(
        id = "u58_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压",
        targetPinyin = "yā",
        targetTranslation = "menekan",
        correctAnswer = "menekan",
        audioToSpeak = "压",
        pictureOptions = listOf(
            PictureOption("u58_s5_p2_opt1_1", "menekan", "", R.drawable.art_pos_down, true),
            PictureOption("u58_s5_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u58_s5_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u58_s5_p2_opt1_4", "tiket", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u58_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong letakkan buku untuk menindih kertas agar tidak tertiup angin.",
        targetHanzi = "用 书 把 纸 压 住 别 吹跑",
        targetPinyin = "Yòng shū bǎ zhǐ yā zhù bié chuīpǎo",
        wordChips = listOf("用:Yòng", "书:shū", "把:bǎ", "纸:zhǐ", "压:yā", "住:zhù", "别:bié", "吹跑:chuīpǎo"),
        correctAnswer = "用,书,把,纸,压,住,别,吹跑",
        audioToSpeak = "用书把纸压住，别吹跑了。"
    ),

    Exercise(
        id = "u58_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s5_p2_m3_1", "压", "yā", "menekan / menindih"),
            MatchPairItem("u58_s5_p2_m3_2", "压力", "yālì", "tekanan / stres"),
            MatchPairItem("u58_s5_p2_m3_3", "减轻", "jiǎnqīng", "meringankan"),
            MatchPairItem("u58_s5_p2_m3_4", "动力", "dònglì", "dorongan motivasi")
        )
    ),

    Exercise(
        id = "u58_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menekan / membebani",
        sentenceWithBlank = "压 (________)",
        targetHanzi = "压",
        targetPinyin = "yā",
        correctAnswer = "ya",
        keyboardKeys = listOf("y", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "压"
    ),

    Exercise(
        id = "u58_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berolahraga secara teratur dapat meringankan tekanan kerja.",
        targetHanzi = "坚持 锻炼 能 有效 减轻 工作 压力",
        targetPinyin = "Jiānchí duànliàn néng yǒuxiào jiǎnqīng gōngzuò yālì",
        wordChips = listOf("坚持:Jiānchí", "锻炼:duànliàn", "能:néng", "有效:yǒuxiào", "减轻:jiǎnqīng", "工作:gōngzuò", "压力:yālì"),
        correctAnswer = "坚持,锻炼,能,有效,减轻,工作,压力",
        illustrationRes = 0,
        audioToSpeak = "坚持锻炼能有效减轻工作压力。"
    ),

    Exercise(
        id = "u58_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 学会 把 压力 变成 动力",
        targetPinyin = "Wǒmen yào xuéhuì bǎ yālì biànchéng dònglì",
        targetTranslation = "Kita harus belajar mengubah tekanan menjadi dorongan semangat.",
        correctAnswer = "Wǒmen yào xuéhuì bǎ yālì biànchéng dònglì\n我们 要 学会 把 压力 变成 动力",
        options = listOf(
            "Wǒmen yào xuéhuì bǎ yālì biànchéng dònglì\n我们 要 学会 把 压力 变成 动力",
            "Dàjiā yào jìzhù bǎ chuānghu quánbù guānhǎo\n大家 要 记住 把 窗户 全部 关好",
            "Tóngxué yào jìde bǎ bǐjì zhěnglǐ qīngchu\n同学 要 记得 把 笔记 整理 清楚"
        ),
        audioToSpeak = "我们要学会把压力变成动力。"
    ),

    Exercise(
        id = "u58_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压力",
        targetPinyin = "yālì",
        targetTranslation = "tekanan stres",
        correctAnswer = "tekanan stres",
        audioToSpeak = "压力",
        pictureOptions = listOf(
            PictureOption("u58_s5_p2_opt7_1", "tekanan stres", "", R.drawable.art_work_office, true),
            PictureOption("u58_s5_p2_opt7_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u58_s5_p2_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u58_s5_p2_opt7_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u58_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tekanan / stres",
        sentenceWithBlank = "压力 (________)",
        targetHanzi = "压力",
        targetPinyin = "yālì",
        correctAnswer = "yali",
        keyboardKeys = listOf("y", "a", "l", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "压力"
    ),

    Exercise(
        id = "u58_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan memberi diri sendiri tekanan yang terlalu besar.",
        targetHanzi = "不要 给 自己 太 大 的 压力",
        targetPinyin = "Búyào gěi zìjǐ tài dà de yālì",
        wordChips = listOf("不要:Búyào", "给:gěi", "自己:zìjǐ", "太:tài", "大:dà", "的:de", "压力:yālì"),
        correctAnswer = "不要,给,自己,太,大,的,压力",
        audioToSpeak = "不要给自己太大的压力。"
    ),

    Exercise(
        id = "u58_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s5_p2_m10_1", "放松", "fàngsōng", "bersantai"),
            MatchPairItem("u58_s5_p2_m10_2", "冷静", "lěngjìng", "tenang"),
            MatchPairItem("u58_s5_p2_m10_3", "心情", "xīnqíng", "suasana hati"),
            MatchPairItem("u58_s5_p2_m10_4", "压力", "yālì", "tekanan stres")
        )
    )
)
