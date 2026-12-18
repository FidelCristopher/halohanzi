package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage1Part1Exercises = listOf(
    Exercise(
        id = "u57_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打招呼",
        targetPinyin = "dǎzhāohu",
        targetTranslation = "menyapa",
        correctAnswer = "menyapa",
        audioToSpeak = "打招呼",
        pictureOptions = listOf(
            PictureOption("u57_s1_p1_opt1_1", "menyapa", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u57_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u57_s1_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u57_s1_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u57_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bertemu tetangga di jalan sebaiknya menyapa dengan ramah.",
        targetHanzi = "路上 遇到 邻居 应该 主动 打招呼",
        targetPinyin = "Lùshang yùdào línjū yīnggāi zhǔdòng dǎzhāohu",
        wordChips = listOf("路上:Lùshang", "遇到:yùdào", "邻居:línjū", "应该:yīnggāi", "主动:zhǔdòng", "打招呼:dǎzhāohu"),
        correctAnswer = "路上,遇到,邻居,应该,主动,打招呼",
        audioToSpeak = "路上遇到邻居应该主动打招呼。"
    ),

    Exercise(
        id = "u57_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s1_p1_m3_1", "打招呼", "dǎ zhāohu", "menyapa"),
            MatchPairItem("u57_s1_p1_m3_2", "对方", "duìfāng", "pihak lawan / rekan"),
            MatchPairItem("u57_s1_p1_m3_3", "主动", "zhǔdòng", "berinisiatif"),
            MatchPairItem("u57_s1_p1_m3_4", "意见", "yìjiàn", "pendapat saran")
        )
    ),

    Exercise(
        id = "u57_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyapa / memberi salam",
        sentenceWithBlank = "打招呼 (________)",
        targetHanzi = "打招呼",
        targetPinyin = "dǎ zhāohu",
        correctAnswer = "dazhaohu",
        keyboardKeys = listOf("d", "a", "z", "h", "o", "u", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "打招呼"
    ),

    Exercise(
        id = "u57_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berbicara kita perlu mendengarkan pendapat pihak lawan dengan saksama.",
        targetHanzi = "交流 时 要 认真 听 对方 的 意见",
        targetPinyin = "Jiāoliú shí yào rènzhēn tīng duìfāng de yìjiàn",
        wordChips = listOf("交流:Jiāoliú", "时:shí", "要:yào", "认真:rènzhēn", "听:tīng", "对方:duìfāng", "的:de", "意见:yìjiàn"),
        correctAnswer = "交流,时,要,认真,听,对方,的,意见",
        illustrationRes = 0,
        audioToSpeak = "交流时要认真听对方的意见。"
    ),

    Exercise(
        id = "u57_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 微笑 着 远远 向 我 打招呼",
        targetPinyin = "Tā wēixiào zhe yuǎnyuǎn xiàng wǒ dǎzhāohu",
        targetTranslation = "Dia tersenyum melambaikan tangan menyapa saya dari jauh.",
        correctAnswer = "Tā wēixiào zhe yuǎnyuǎn xiàng wǒ dǎzhāohu\n他 微笑 着 远远 向 我 打招呼",
        options = listOf(
            "Tā wēixiào zhe yuǎnyuǎn xiàng wǒ dǎzhāohu\n他 微笑 着 远远 向 我 打招呼",
            "Tā rènzhēn de mànmàn fānyuè zhè běn shū\n她 认真 地 慢慢 翻阅 这 本 书",
            "Wǒ zǐxì de fǎnfù jiǎnchá jīn tiān zuòyè\n我 仔细 地 反复 检查 今 天 作业"
        ),
        audioToSpeak = "他微笑着远远向我打招呼。"
    ),

    Exercise(
        id = "u57_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对方",
        targetPinyin = "duìfāng",
        targetTranslation = "pihak rekan",
        correctAnswer = "pihak rekan",
        audioToSpeak = "对方",
        pictureOptions = listOf(
            PictureOption("u57_s1_p1_opt7_1", "pihak rekan", "", R.drawable.art_two_friends, true),
            PictureOption("u57_s1_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u57_s1_p1_opt7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u57_s1_p1_opt7_4", "jam", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u57_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pihak lain / rekan",
        sentenceWithBlank = "对方 (________)",
        targetHanzi = "对方",
        targetPinyin = "duìfāng",
        correctAnswer = "duifang",
        keyboardKeys = listOf("d", "u", "i", "f", "a", "n", "g", "e", "o", "b", "h", "j"),
        audioToSpeak = "对方"
    ),

    Exercise(
        id = "u57_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sudah memahami gagasan dan rencana pihak lawan.",
        targetHanzi = "我们 已经 了解 了 对方 的 计划",
        targetPinyin = "Wǒmen yǐjīng liǎojiě le duìfāng de jìhuà",
        wordChips = listOf("我们:Wǒmen", "已经:yǐjīng", "了解:liǎojiě", "了:le", "对方:duìfāng", "的:de", "计划:jìhuà"),
        correctAnswer = "我们,已经,了解,了,对方,的,计划",
        audioToSpeak = "我们已经了解了对方的计划。"
    ),

    Exercise(
        id = "u57_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s1_p1_m10_1", "打招呼", "dǎ zhāohu", "menyapa"),
            MatchPairItem("u57_s1_p1_m10_2", "对方", "duìfāng", "pihak lain"),
            MatchPairItem("u57_s1_p1_m10_3", "微笑", "wēixiào", "tersenyum"),
            MatchPairItem("u57_s1_p1_m10_4", "交流", "jiāoliú", "berkomunikasi")
        )
    )
)

val bab57Stage1Part2Exercises = listOf(
    Exercise(
        id = "u57_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干杯",
        targetPinyin = "gānbēi",
        targetTranslation = "bersulang",
        correctAnswer = "bersulang",
        audioToSpeak = "干杯",
        pictureOptions = listOf(
            PictureOption("u57_s1_p2_opt1_1", "bersulang", "", R.drawable.art_food_cup, true),
            PictureOption("u57_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u57_s1_p2_opt1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u57_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u57_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita bersama-sama bersulang demi persahabatan kita.",
        targetHanzi = "让 我们 为 我们 的 友谊 干杯",
        targetPinyin = "Ràng wǒmen wèi wǒmen de yǒuyì gānbēi",
        wordChips = listOf("让:Ràng", "我们:wǒmen", "为:wèi", "我们:wǒmen", "的:de", "友谊:yǒuyì", "干杯:gānbēi"),
        correctAnswer = "让,我们,为,我们,的,友谊,干杯",
        audioToSpeak = "让我们为我们的友谊干杯！"
    ),

    Exercise(
        id = "u57_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s1_p2_m3_1", "干杯", "gānbēi", "bersulang"),
            MatchPairItem("u57_s1_p2_m3_2", "各", "gè", "masing-masing / setiap"),
            MatchPairItem("u57_s1_p2_m3_3", "代表", "dàibiǎo", "perwakilan"),
            MatchPairItem("u57_s1_p2_m3_4", "特色", "tèsè", "ciri khas")
        )
    ),

    Exercise(
        id = "u57_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersulang / bersorak",
        sentenceWithBlank = "干杯 (________)",
        targetHanzi = "干杯",
        targetPinyin = "gānbēi",
        correctAnswer = "ganbei",
        keyboardKeys = listOf("g", "a", "n", "b", "e", "i", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "干杯"
    ),

    Exercise(
        id = "u57_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan dari berbagai daerah masing-masing memiliki ciri khasnya.",
        targetHanzi = "各地 的 美食 各 有 特色",
        targetPinyin = "Gèdì de měishí gè yǒu tèsè",
        wordChips = listOf("各地:Gèdì", "的:de", "美食:měishí", "各:gè", "有:yǒu", "特色:tèsè"),
        correctAnswer = "各地,的,美食,各,有,特色",
        illustrationRes = 0,
        audioToSpeak = "各地的美食各有特色。"
    ),

    Exercise(
        id = "u57_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "各国 都 有 自己 独特 的 文化",
        targetPinyin = "Gèguó dōu yǒu zìjǐ dútè de wénhuà",
        targetTranslation = "Setiap negara memiliki adat dan budaya yang unik.",
        correctAnswer = "Gèguó dōu yǒu zìjǐ dútè de wénhuà\n各国 都 有 自己 独特 的 文化",
        options = listOf(
            "Gèguó dōu yǒu zìjǐ dútè de wénhuà\n各国 都 有 自己 独特 的 文化",
            "Jīntiān zǎoshang tiānqì shífēn wēnnuǎn mínglǎng\n今天 早上 天气 十分 温暖 明朗",
            "Zhōumò dàjiā yìqǐ qiánwǎng gōngyuán sànbù\n周末 大家 一起 前往 公园 散步"
        ),
        audioToSpeak = "各国都有自己独特的文化。"
    ),

    Exercise(
        id = "u57_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各",
        targetPinyin = "gè",
        targetTranslation = "masing-masing",
        correctAnswer = "masing-masing",
        audioToSpeak = "各",
        pictureOptions = listOf(
            PictureOption("u57_s1_p2_opt7_1", "masing-masing", "", R.drawable.art_edu_classroom, true),
            PictureOption("u57_s1_p2_opt7_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u57_s1_p2_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u57_s1_p2_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u57_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masing-masing / setiap",
        sentenceWithBlank = "各 (________)",
        targetHanzi = "各",
        targetPinyin = "gè",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "各"
    ),

    Exercise(
        id = "u57_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang mengangkat gelas bersulang merayakan keberhasilan.",
        targetHanzi = "大家 举杯 干杯 庆祝 成功",
        targetPinyin = "Dàjiā jǔbēi gānbēi qìngzhù chénggōng",
        wordChips = listOf("大家:Dàjiā", "举杯:jǔbēi", "干杯:gānbēi", "庆祝:qìngzhù", "成功:chénggōng"),
        correctAnswer = "大家,举杯,干杯,庆祝,成功",
        audioToSpeak = "大家举杯干杯庆祝成功。"
    ),

    Exercise(
        id = "u57_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s1_p2_m10_1", "打招呼", "dǎ zhāohu", "menyapa"),
            MatchPairItem("u57_s1_p2_m10_2", "对方", "duìfāng", "pihak rekan"),
            MatchPairItem("u57_s1_p2_m10_3", "干杯", "gānbēi", "bersulang"),
            MatchPairItem("u57_s1_p2_m10_4", "各", "gè", "masing-masing")
        )
    )
)
