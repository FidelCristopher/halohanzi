package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage1Part1Exercises = listOf(
    Exercise(
        id = "u87_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参赛",
        targetPinyin = "cānsài",
        targetTranslation = "ikut bertanding",
        correctAnswer = "ikut bertanding",
        audioToSpeak = "参赛",
        pictureOptions = listOf(
            PictureOption("u87_s1_p1_opt1_1", "ikut bertanding", "", R.drawable.art_sport_running, true),
            PictureOption("u87_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u87_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u87_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u87_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini ratusan atlet muda mendaftar untuk ikut bertanding.",
        targetHanzi = "今年 有 数百 名 年轻 选手 报名 参赛 。",
        targetPinyin = "Jīnnián yǒu shùbǎi míng niánqīng xuǎnshǒu bàomíng cānsài .",
        wordChips = listOf("今年:Jīnnián", "有:yǒu", "数百:shùbǎi", "名:míng", "年轻:niánqīng", "选手:xuǎnshǒu", "报名:bàomíng", "参赛:cānsài", "。:."),
        correctAnswer = "今年,有,数百,名,年轻,选手,报名,参赛,。",
        audioToSpeak = "今年有数百名年轻选手报名参赛。"
    ),

    Exercise(
        id = "u87_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s1_p1_m3_1", "参赛", "cānsài", "ikut bertanding"),
            MatchPairItem("u87_s1_p1_m3_2", "打败", "dǎbài", "mengalahkan"),
            MatchPairItem("u87_s1_p1_m3_3", "冠军", "guànjūn", "juara pertama"),
            MatchPairItem("u87_s1_p1_m3_4", "选手", "xuǎnshǒu", "atlet / peserta")
        )
    ),

    Exercise(
        id = "u87_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ikut bertanding",
        sentenceWithBlank = "参赛 (________)",
        targetHanzi = "参赛",
        targetPinyin = "cānsài",
        correctAnswer = "cansai",
        keyboardKeys = listOf("c", "a", "n", "s", "i", "e", "o", "u", "g", "b", "d", "h"),
        audioToSpeak = "参赛"
    ),

    Exercise(
        id = "u87_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami berhasil mengalahkan lawan tangguh dan meraih gelar juara.",
        targetHanzi = "我们 队 成功 打败 对手 ， 获得 了 冠军 。",
        targetPinyin = "Wǒmen duì chénggōng dǎbài duìshǒu , huòdé le guànjūn .",
        wordChips = listOf("我们:Wǒmen", "队:duì", "成功:chénggōng", "打败:dǎbài", "对手:duìshǒu", "，:,", "获得:huòdé", "了:le", "冠军:guànjūn", "。:."),
        correctAnswer = "我们,队,成功,打败,对手,，,获得,了,冠军,。",
        illustrationRes = 0,
        audioToSpeak = "我们队成功打败对手，获得了冠军。"
    ),

    Exercise(
        id = "u87_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "体育 精神 重在 参与 ， 能 勇敢 参赛 就 很 棒 。",
        targetPinyin = "Tǐyù jīngshén zhòngzài cānyù , néng yǒnggǎn cānsài jiù hěn bàng .",
        targetTranslation = "Semangat olahraga mengutamakan partisipasi, berani ikut bertanding saja sudah hebat.",
        correctAnswer = "Tǐyù jīngshén zhòngzài cānyù , néng yǒnggǎn cānsài jiù hěn bàng .\n体育 精神 重在 参与 ， 能 勇敢 参赛 就 很 棒 。",
        options = listOf(
            "Tǐyù jīngshén zhòngzài cānyù , néng yǒnggǎn cānsài jiù hěn bàng .\n体育 精神 重在 参与 ， 能 勇敢 参赛 就 很 棒 。",
            "Jīntiān wǎnshang wǒmen quánjiā zài jiā chī jiǎozi .\n今天 晚上 我们 全家 在 家 吃 饺子 。",
            "Tā měitiān zǎoshang dōu qù túshūguǎn kàn bào .\n他 每天 早上 都 去 图书馆 看 报 。"
        ),
        audioToSpeak = "体育精神重在参与，能勇敢参赛就很棒。"
    ),

    Exercise(
        id = "u87_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打败",
        targetPinyin = "dǎbài",
        targetTranslation = "mengalahkan",
        correctAnswer = "mengalahkan",
        audioToSpeak = "打败",
        pictureOptions = listOf(
            PictureOption("u87_s1_p1_opt7_1", "mengalahkan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u87_s1_p1_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u87_s1_p1_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u87_s1_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u87_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalahkan",
        sentenceWithBlank = "打败 (________)",
        targetHanzi = "打败",
        targetPinyin = "dǎbài",
        correctAnswer = "dabai",
        keyboardKeys = listOf("d", "a", "b", "i", "e", "o", "u", "n", "g", "c", "h", "k"),
        audioToSpeak = "打败"
    ),

    Exercise(
        id = "u87_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Untuk mengalahkan diri sendiri yang kemarin, dia berlatih keras setiap hari.",
        targetHanzi = "为了 打败 昨天 的 自己 ， 他 每天 刻苦 训练 。",
        targetPinyin = "Wèile dǎbài zuótiān de zìjǐ , tā měitiān kèkǔ xùnliàn .",
        wordChips = listOf("为了:Wèile", "打败:dǎbài", "昨天:zuótiān", "的:de", "自己:zìjǐ", "，:,", "他:tā", "每天:měitiān", "刻苦:kèkǔ", "训练:xùnliàn", "。:."),
        correctAnswer = "为了,打败,昨天,的,自己,，,他,每天,刻苦,训练,。",
        audioToSpeak = "为了打败昨天的自己，他每天刻苦训练。"
    ),

    Exercise(
        id = "u87_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s1_p1_m10_1", "参赛", "cānsài", "berlomba"),
            MatchPairItem("u87_s1_p1_m10_2", "打败", "dǎbài", "menaklukkan"),
            MatchPairItem("u87_s1_p1_m10_3", "对手", "duìshǒu", "lawan tanding"),
            MatchPairItem("u87_s1_p1_m10_4", "训练", "xùnliàn", "berlatih")
        )
    )
)

val bab87Stage1Part2Exercises = listOf(
    Exercise(
        id = "u87_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大赛",
        targetPinyin = "dàsài",
        targetTranslation = "kejuaraan besar",
        correctAnswer = "kejuaraan besar",
        audioToSpeak = "大赛",
        pictureOptions = listOf(
            PictureOption("u87_s1_p2_opt1_1", "kejuaraan besar", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u87_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u87_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u87_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u87_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kejuaraan olahraga internasional ini akan digelar di stadion kota bulan depan.",
        targetHanzi = "这场 国际 体育 大赛 将于 下月 在 体育场 举行 。",
        targetPinyin = "Zhèchǎng guójì tǐyù dàsài jiāngyú xiàyuè zài tǐyùchǎng jǔxíng .",
        wordChips = listOf("这场:Zhèchǎng", "国际:guójì", "体育:tǐyù", "大赛:dàsài", "将于:jiāngyú", "下月:xiàyuè", "在:zài", "体育场:tǐyùchǎng", "举行:jǔxíng", "。:."),
        correctAnswer = "这场,国际,体育,大赛,将于,下月,在,体育场,举行,。",
        audioToSpeak = "这场国际体育大赛将于下月在体育场举行。"
    ),

    Exercise(
        id = "u87_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s1_p2_m3_1", "大赛", "dàsài", "kompetisi besar"),
            MatchPairItem("u87_s1_p2_m3_2", "队", "duì", "tim / regu"),
            MatchPairItem("u87_s1_p2_m3_3", "加油", "jiāyóu", "semangat!"),
            MatchPairItem("u87_s1_p2_m3_4", "放弃", "fàngqì", "menyerah")
        )
    ),

    Exercise(
        id = "u87_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kejuaraan besar",
        sentenceWithBlank = "大赛 (________)",
        targetHanzi = "大赛",
        targetPinyin = "dàsài",
        correctAnswer = "dasai",
        keyboardKeys = listOf("d", "a", "s", "i", "e", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "大赛"
    ),

    Exercise(
        id = "u87_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim nasional kami tidak pernah menyerah hingga detik terakhir pertandingan.",
        targetHanzi = "我们 国家 队 直到 最后 一 秒 也 不 放弃 。",
        targetPinyin = "Wǒmen guójiā duì zhídào zuìhòu yì miǎo yě bú fàngqì .",
        wordChips = listOf("我们:Wǒmen", "国家:guójiā", "队:duì", "直到:zhídào", "最后:zuìhòu", "一:yì", "秒:miǎo", "也:yě", "不:bú", "放弃:fàngqì", "。:."),
        correctAnswer = "我们,国家,队,直到,最后,一,秒,也,不,放弃,。",
        illustrationRes = 0,
        audioToSpeak = "我们国家队直到最后一秒也不放弃。"
    ),

    Exercise(
        id = "u87_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 大赛 中 ， 团队 合作 比 个人 表现 更 重要 。",
        targetPinyin = "Zài dàsài zhōng , tuánduì hézuò bǐ gèrén biǎoxiàn gèng zhòngyào .",
        targetTranslation = "Dalam kejuaraan besar, kerja sama tim lebih penting daripada penampilan individu.",
        correctAnswer = "Zài dàsài zhōng , tuánduì hézuò bǐ gèrén biǎoxiàn gèng zhòngyào .\n在 大赛 中 ， 团队 合作 比 个人 表现 更 重要 。",
        options = listOf(
            "Zài dàsài zhōng , tuánduì hézuò bǐ gèrén biǎoxiàn gèng zhòngyào .\n在 大赛 中 ， 团队 合作 比 个人 表现 更 重要 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 。",
            "Wǒmen bān míngtiān xiàwǔ yào qù cānguān kējìguǎn .\n我们 班 明天 下午 要 去 参观 科技馆 。"
        ),
        audioToSpeak = "在大赛中，团队合作比个人表现更重要。"
    ),

    Exercise(
        id = "u87_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队",
        targetPinyin = "duì",
        targetTranslation = "tim / regu",
        correctAnswer = "tim / regu",
        audioToSpeak = "队",
        pictureOptions = listOf(
            PictureOption("u87_s1_p2_opt7_1", "tim / regu", "", R.drawable.art_two_friends, true),
            PictureOption("u87_s1_p2_opt7_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u87_s1_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u87_s1_p2_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u87_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tim / regu",
        sentenceWithBlank = "队 (________)",
        targetHanzi = "队",
        targetPinyin = "duì",
        correctAnswer = "dui",
        keyboardKeys = listOf("d", "u", "i", "a", "e", "o", "n", "g", "b", "c", "h", "k"),
        audioToSpeak = "队"
    ),

    Exercise(
        id = "u87_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua penonton di stadion berteriak memberi semangat untuk tim sekolah.",
        targetHanzi = "全场 观众 都 在 为 校 队 大声 加油 。",
        targetPinyin = "Quánchǎng guānzhòng dōu zài wèi xiào duì dàshēng jiāyóu .",
        wordChips = listOf("全场:Quánchǎng", "观众:guānzhòng", "都:dōu", "在:zài", "为:wèi", "校:xiào", "队:duì", "大声:dàshēng", "加油:jiāyóu", "。:."),
        correctAnswer = "全场,观众,都,在,为,校,队,大声,加油,。",
        audioToSpeak = "全场观众都在为校队大声加油。"
    ),

    Exercise(
        id = "u87_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s1_p2_m10_1", "大赛", "dàsài", "turnamen akbar"),
            MatchPairItem("u87_s1_p2_m10_2", "队", "duì", "regu / barisan"),
            MatchPairItem("u87_s1_p2_m10_3", "团队", "tuánduì", "tim kerja"),
            MatchPairItem("u87_s1_p2_m10_4", "体育场", "tǐyùchǎng", "stadion")
        )
    )
)
