package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage1Part1Exercises = listOf(
    Exercise(
        id = "u60_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表示",
        targetPinyin = "biǎoshì",
        targetTranslation = "menyatakan",
        correctAnswer = "menyatakan",
        audioToSpeak = "表示",
        pictureOptions = listOf(
            PictureOption("u60_s1_p1_opt1_1", "menyatakan", "", R.drawable.art_two_friends, true),
            PictureOption("u60_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u60_s1_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u60_s1_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u60_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menyatakan rasa terima kasih yang tulus kepada semua orang.",
        targetHanzi = "她 向 大家 表示 真诚 的 感谢",
        targetPinyin = "Tā xiàng dàjiā biǎoshì zhēnchéng de gǎnxiè",
        wordChips = listOf("她:Tā", "向:xiàng", "大家:dàjiā", "表示:biǎoshì", "真诚:zhēnchéng", "的:de", "感谢:gǎnxiè"),
        correctAnswer = "她,向,大家,表示,真诚,的,感谢",
        audioToSpeak = "她向大家表示真诚的感谢。"
    ),

    Exercise(
        id = "u60_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s1_p1_m3_1", "表示", "biǎoshì", "menyatakan / ungkapkan"),
            MatchPairItem("u60_s1_p1_m3_2", "表扬", "biǎoyáng", "memuji"),
            MatchPairItem("u60_s1_p1_m3_3", "进步", "jìnbù", "kemajuan"),
            MatchPairItem("u60_s1_p1_m3_4", "真诚", "zhēnchéng", "tulus ikhlas")
        )
    ),

    Exercise(
        id = "u60_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengungkapkan / menyatakan",
        sentenceWithBlank = "表示 (________)",
        targetHanzi = "表示",
        targetPinyin = "biǎoshì",
        correctAnswer = "biaoshi",
        keyboardKeys = listOf("b", "i", "a", "o", "s", "h", "e", "u", "d", "g", "j", "l"),
        audioToSpeak = "表示"
    ),

    Exercise(
        id = "u60_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memuji kemajuan pesat yang diraihnya semester ini.",
        targetHanzi = "老师 表扬 了 他 这 学期 的 进步",
        targetPinyin = "Lǎoshī biǎoyáng le tā zhè xuéqī de jìnbù",
        wordChips = listOf("老师:Lǎoshī", "表扬:biǎoyáng", "了:le", "他:tā", "这:zhè", "学期:xuéqī", "的:de", "进步:jìnbù"),
        correctAnswer = "老师,表扬,了,他,这,学期,的,进步",
        illustrationRes = 0,
        audioToSpeak = "老师表扬了他这学期的进步。"
    ),

    Exercise(
        id = "u60_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全体 成员 都 表示 支持 这个 新 计划",
        targetPinyin = "Quántǐ chéngyuán dōu biǎoshì zhīchí zhège xīn jìhuà",
        targetTranslation = "Semua anggota tim menyatakan dukungan penuh terhadap rencana baru ini.",
        correctAnswer = "Quántǐ chéngyuán dōu biǎoshì zhīchí zhège xīn jìhuà\n全体 成员 都 表示 支持 这个 新 计划",
        options = listOf(
            "Quántǐ chéngyuán dōu biǎoshì zhīchí zhège xīn jìhuà\n全体 成员 都 表示 支持 这个 新 计划",
            "Quánbān tóngxué dōu dǎsuàn cānguān nàzuò gǔ gōngyuán\n全班 同学 都 打算 参观 那座 古 公园",
            "Jīntiān zǎoshang tiānqì shífēn nuǎnhuo shìhé chū mén\n今天 早上 天气 十分 暖和 适合 出 门"
        ),
        audioToSpeak = "全体成员都表示支持这个新计划。"
    ),

    Exercise(
        id = "u60_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表扬",
        targetPinyin = "biǎoyáng",
        targetTranslation = "memuji",
        correctAnswer = "memuji",
        audioToSpeak = "表扬",
        pictureOptions = listOf(
            PictureOption("u60_s1_p1_opt7_1", "memuji", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u60_s1_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u60_s1_p1_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u60_s1_p1_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u60_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memuji",
        sentenceWithBlank = "表扬 (________)",
        targetHanzi = "表扬",
        targetPinyin = "biǎoyáng",
        correctAnswer = "biaoyang",
        keyboardKeys = listOf("b", "i", "a", "o", "y", "n", "g", "e", "u", "d", "h", "j"),
        audioToSpeak = "表扬"
    ),

    Exercise(
        id = "u60_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendapat pujian dari pelatih membuatnya semakin percaya diri.",
        targetHanzi = "受到 教练 的 表扬 他 更加 自信 了",
        targetPinyin = "Shòudào jiàoliàn de biǎoyáng tā gèngjiā zìxìn le",
        wordChips = listOf("受到:Shòudào", "教练:jiàoliàn", "的:de", "表扬:biǎoyáng", "他:tā", "更加:gèngjiā", "自信:zìxìn", "了:le"),
        correctAnswer = "受到,教练,的,表扬,他,更加,自信,了",
        audioToSpeak = "受到教练的表扬，他更加自信了。"
    ),

    Exercise(
        id = "u60_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s1_p1_m10_1", "表示", "biǎoshì", "menyatakan"),
            MatchPairItem("u60_s1_p1_m10_2", "表扬", "biǎoyáng", "memuji"),
            MatchPairItem("u60_s1_p1_m10_3", "支持", "zhīchí", "mendukung"),
            MatchPairItem("u60_s1_p1_m10_4", "自信", "zìxìn", "percaya diri")
        )
    )
)

val bab60Stage1Part2Exercises = listOf(
    Exercise(
        id = "u60_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答应",
        targetPinyin = "dāying",
        targetTranslation = "menyetujui",
        correctAnswer = "menyetujui",
        audioToSpeak = "答应",
        pictureOptions = listOf(
            PictureOption("u60_s1_p2_opt1_1", "menyetujui", "", R.drawable.art_rel_care, true),
            PictureOption("u60_s1_p2_opt1_2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u60_s1_p2_opt1_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u60_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u60_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hal yang sudah dijanjikan kepada orang lain wajib ditepati.",
        targetHanzi = "答应 别人 的 事情 必须 做到",
        targetPinyin = "Dāying biérén de shìqing bìxū zuòdào",
        wordChips = listOf("答应:Dāying", "别人:biérén", "的:de", "事情:shìqing", "必须:bìxū", "做到:zuòdào"),
        correctAnswer = "答应,别人,的,事情,必须,做到",
        audioToSpeak = "答应别人的事情必须做到。"
    ),

    Exercise(
        id = "u60_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s1_p2_m3_1", "答应", "dāying", "menyetujui / berjanji"),
            MatchPairItem("u60_s1_p2_m3_2", "答", "dá", "menjawab"),
            MatchPairItem("u60_s1_p2_m3_3", "请求", "qǐngqiú", "permintaan"),
            MatchPairItem("u60_s1_p2_m3_4", "准确", "zhǔnquè", "tepat akurat")
        )
    ),

    Exercise(
        id = "u60_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetujui / berjanji",
        sentenceWithBlank = "答应 (________)",
        targetHanzi = "答应",
        targetPinyin = "dāying",
        correctAnswer = "daying",
        keyboardKeys = listOf("d", "a", "y", "i", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "答应"
    ),

    Exercise(
        id = "u60_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menjawab pertanyaan guru dengan cepat dan tepat.",
        targetHanzi = "她 很快 答 对 了 老师 的 问题",
        targetPinyin = "Tā hěnkuài dá duì le lǎoshī de wèntí",
        wordChips = listOf("她:Tā", "很快:hěnkuài", "答:dá", "对:duì", "了:le", "老师:lǎoshī", "的:de", "问题:wèntí"),
        correctAnswer = "她,很快,答,对,了,老师,的,问题",
        illustrationRes = 0,
        audioToSpeak = "她很快答对了老师的问题。"
    ),

    Exercise(
        id = "u60_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 愉快 地 答应 了 我们 的 请求",
        targetPinyin = "Tā yúkuài de dāying le wǒmen de qǐngqiú",
        targetTranslation = "Dia dengan senang hati menyetujui permintaan bantuan kami.",
        correctAnswer = "Tā yúkuài de dāying le wǒmen de qǐngqiú\n他 愉快 地 答应 了 我们 的 请求",
        options = listOf(
            "Tā yúkuài de dāying le wǒmen de qǐngqiú\n他 愉快 地 答应 了 我们 的 请求",
            "Tā zǐxì de zhěnglǐ le zhuōmiàn de wénjiàn\n她 仔细 地 整理 了 桌面 的 文件",
            "Wǒ tíqián shífēnzhōng dàodá le huǒchē chēzhàn\n我 提前 十分钟 到达 了 火车 车站"
        ),
        audioToSpeak = "他愉快地答应了我们的请求。"
    ),

    Exercise(
        id = "u60_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答",
        targetPinyin = "dá",
        targetTranslation = "menjawab",
        correctAnswer = "menjawab",
        audioToSpeak = "答",
        pictureOptions = listOf(
            PictureOption("u60_s1_p2_opt7_1", "menjawab", "", R.drawable.art_edu_classroom, true),
            PictureOption("u60_s1_p2_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u60_s1_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u60_s1_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u60_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjawab / membalas",
        sentenceWithBlank = "答 (________)",
        targetHanzi = "答",
        targetPinyin = "dá",
        correctAnswer = "da",
        keyboardKeys = listOf("d", "a", "e", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "答"
    ),

    Exercise(
        id = "u60_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap soal di ujian kali ini dia jawab dengan benar.",
        targetHanzi = "这次 考试 每道 题 他 都 答 对 了",
        targetPinyin = "Zhècì kǎoshì měidào tí tā dōu dá duì le",
        wordChips = listOf("这次:Zhècì", "考试:kǎoshì", "每道:měidào", "题:tí", "他:tā", "都:dōu", "答:dá", "对:duì", "了:le"),
        correctAnswer = "这次,考试,每道,题,他,都,答,对,了",
        audioToSpeak = "这次考试每道题他都答对了。"
    ),

    Exercise(
        id = "u60_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s1_p2_m10_1", "表示", "biǎoshì", "menyatakan"),
            MatchPairItem("u60_s1_p2_m10_2", "表扬", "biǎoyáng", "memuji"),
            MatchPairItem("u60_s1_p2_m10_3", "答应", "dāying", "menyetujui"),
            MatchPairItem("u60_s1_p2_m10_4", "答", "dá", "menjawab")
        )
    )
)
