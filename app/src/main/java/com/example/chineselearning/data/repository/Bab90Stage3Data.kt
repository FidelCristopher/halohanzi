package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage3Part1Exercises = listOf(
    Exercise(
        id = "u90_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美好",
        targetPinyin = "měihǎo",
        targetTranslation = "indah / luar biasa",
        correctAnswer = "indah / luar biasa",
        audioToSpeak = "美好",
        pictureOptions = listOf(
            PictureOption("u90_s3_p1_opt1_1", "indah / luar biasa", "", R.drawable.art_nature_flower, true),
            PictureOption("u90_s3_p1_opt1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u90_s3_p1_opt1_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u90_s3_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u90_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebiasaan tidur dan bangun lebih awal membuat setiap hari terasa indah.",
        targetHanzi = "早睡早起 的 习惯 让 每天 的 生活 都 很 美好 。",
        targetPinyin = "Zǎoshuìzǎoqǐ de xíguàn ràng měitiān de shēnghuó dōu hěn měihǎo .",
        wordChips = listOf("早睡早起:Zǎoshuìzǎoqǐ", "的:de", "习惯:xíguàn", "让:ràng", "每天:měitiān", "的:de", "生活:shēnghuó", "都:dōu", "很:hěn", "美好:měihǎo", "。:."),
        correctAnswer = "早睡早起,的,习惯,让,每天,的,生活,都,很,美好,。",
        audioToSpeak = "早睡早起的习惯让每天的生活都很美好。"
    ),

    Exercise(
        id = "u90_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s3_p1_m3_1", "美好", "měihǎo", "indah / menawan"),
            MatchPairItem("u90_s3_p1_m3_2", "美丽", "měilì", "cantik / jelita"),
            MatchPairItem("u90_s3_p1_m3_3", "作息", "zuòxī", "jadwal tidur & kerja"),
            MatchPairItem("u90_s3_p1_m3_4", "早睡早起", "zǎoshuìzǎoqǐ", "tidur & bangun pagi")
        )
    ),

    Exercise(
        id = "u90_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indah / luar biasa",
        sentenceWithBlank = "美好 (________)",
        targetHanzi = "美好",
        targetPinyin = "měihǎo",
        correctAnswer = "meihao",
        keyboardKeys = listOf("m", "e", "i", "h", "a", "o", "u", "n", "g", "b", "c", "d"),
        audioToSpeak = "美好"
    ),

    Exercise(
        id = "u90_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Senyum tulus yang penuh percaya diri membuat seseorang tampak paling cantik.",
        targetHanzi = "自信 真诚 的 微笑 让 人 显得 格外 美丽 。",
        targetPinyin = "Zìxìn zhēnchéng de wēixiào ràng rén xiǎnde géwài měilì .",
        wordChips = listOf("自信:Zìxìn", "真诚:zhēnchéng", "的:de", "微笑:wēixiào", "让:ràng", "人:rén", "显得:xiǎnde", "格外:géwài", "美丽:měilì", "。:."),
        correctAnswer = "自信,真诚,的,微笑,让,人,显得,格外,美丽,。",
        illustrationRes = 0,
        audioToSpeak = "自信真诚的微笑让人显得格外美丽。"
    ),

    Exercise(
        id = "u90_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 用 镜头 记录 下 这些 美好 的 瞬间 。",
        targetPinyin = "Wǒmen yìqǐ yòng jìngtóu jìlù xià zhèxiē měihǎo de shùnjiān .",
        targetTranslation = "Mari kita bersama merekam momen-momen indah ini dengan lensa kamera.",
        correctAnswer = "Wǒmen yìqǐ yòng jìngtóu jìlù xià zhèxiē měihǎo de shùnjiān .\n我们 一起 用 镜头 记录 下 这些 美好 的 瞬间 。",
        options = listOf(
            "Wǒmen yìqǐ yòng jìngtóu jìlù xià zhèxiē měihǎo de shùnjiān .\n我们 一起 用 镜头 记录 下 这些 美好 的 瞬间 。",
            "Gēge měi gè xīngqītiān dōu qù túshūguǎn kàn shū .\n哥哥 每 个 星期天 都 去 图书馆 看 书 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu tòuqì .\n这 件 衬衫 的 面料 非常 舒服 透气 。"
        ),
        audioToSpeak = "我们一起用镜头记录下这些美好的瞬间。"
    ),

    Exercise(
        id = "u90_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美丽",
        targetPinyin = "měilì",
        targetTranslation = "cantik / jelita",
        correctAnswer = "cantik / jelita",
        audioToSpeak = "美丽",
        pictureOptions = listOf(
            PictureOption("u90_s3_p1_opt7_1", "cantik / jelita", "", R.drawable.art_child_girl, true),
            PictureOption("u90_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u90_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u90_s3_p1_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u90_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cantik / indah",
        sentenceWithBlank = "美丽 (________)",
        targetHanzi = "美丽",
        targetPinyin = "měilì",
        correctAnswer = "meili",
        keyboardKeys = listOf("m", "e", "i", "l", "a", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "美丽"
    ),

    Exercise(
        id = "u90_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bunga-bunga di taman mekar dengan sangat cantik pada musim semi.",
        targetHanzi = "春天 花园 里 的 鲜花 开 得 非常 美丽 。",
        targetPinyin = "Chūntiān huāyuán lǐ de xiānhuā kāi de fēicháng měilì .",
        wordChips = listOf("春天:Chūntiān", "花园:huāyuán", "里:lǐ", "的:de", "鲜花:xiānhuā", "开:kāi", "得:de", "非常:fēicháng", "美丽:měilì", "。:."),
        correctAnswer = "春天,花园,里,的,鲜花,开,得,非常,美丽,。",
        audioToSpeak = "春天花园里的鲜花开得非常美丽。"
    ),

    Exercise(
        id = "u90_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s3_p1_m10_1", "美好", "měihǎo", "indah bermakna"),
            MatchPairItem("u90_s3_p1_m10_2", "美丽", "měilì", "cantik jelita"),
            MatchPairItem("u90_s3_p1_m10_3", "自信", "zìxìn", "percaya diri"),
            MatchPairItem("u90_s3_p1_m10_4", "瞬间", "shùnjiān", "momen / sekejap")
        )
    )
)

val bab90Stage3Part2Exercises = listOf(
    Exercise(
        id = "u90_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺少",
        targetPinyin = "quēshǎo",
        targetTranslation = "kekurangan",
        correctAnswer = "kekurangan",
        audioToSpeak = "缺少",
        pictureOptions = listOf(
            PictureOption("u90_s3_p2_opt1_1", "kekurangan", "", R.drawable.art_log_question, true),
            PictureOption("u90_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u90_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u90_s3_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u90_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kurang tidur dalam jangka panjang akan memengaruhi kesehatan dan penampilan.",
        targetHanzi = "长期 缺少 睡眠 会 影响 健康 和 气色 。",
        targetPinyin = "Chángqī quēshǎo shuìmián huì yǐngxiǎng jiànkāng hé qìsè .",
        wordChips = listOf("长期:Chángqī", "缺少:quēshǎo", "睡眠:shuìmián", "会:huì", "影响:yǐngxiǎng", "健康:jiànkāng", "和:hé", "气色:qìsè", "。:."),
        correctAnswer = "长期,缺少,睡眠,会,影响,健康,和,气色,。",
        audioToSpeak = "长期缺少睡眠会影响健康和气色。"
    ),

    Exercise(
        id = "u90_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s3_p2_m3_1", "缺少", "quēshǎo", "kekurangan"),
            MatchPairItem("u90_s3_p2_m3_2", "日常", "rìcháng", "sehari-hari"),
            MatchPairItem("u90_s3_p2_m3_3", "劳逸结合", "láoyìjiéhé", "seimbang kerja & rehat"),
            MatchPairItem("u90_s3_p2_m3_4", "规律", "guīlǜ", "teratur")
        )
    ),

    Exercise(
        id = "u90_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan",
        sentenceWithBlank = "缺少 (________)",
        targetHanzi = "缺少",
        targetPinyin = "quēshǎo",
        correctAnswer = "queshao",
        keyboardKeys = listOf("q", "u", "e", "s", "h", "a", "o", "i", "n", "g", "b", "d"),
        audioToSpeak = "缺少"
    ),

    Exercise(
        id = "u90_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam kehidupan sehari-hari kita harus menjaga rutinitas teratur dan seimbang.",
        targetHanzi = "日常 生活 中 要 保持 规律 作息 和 劳逸结合 。",
        targetPinyin = "Rìcháng shēnghuó zhōng yào bǎochí guīlǜ zuòxī hé láoyìjiéhé .",
        wordChips = listOf("日常:Rìcháng", "生活:shēnghuó", "中:zhōng", "要:yào", "保持:bǎochí", "规律:guīlǜ", "作息:zuòxī", "和:hé", "劳逸结合:láoyìjiéhé", "。:."),
        correctAnswer = "日常,生活,中,要,保持,规律,作息,和,劳逸结合,。",
        illustrationRes = 0,
        audioToSpeak = "日常生活中要保持规律作息和劳逸结合。"
    ),

    Exercise(
        id = "u90_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 日常 穿搭 既 简单 大方 又 非常 舒适 。",
        targetPinyin = "Tā de rìcháng chuāndā jì jiǎndān dàfang yòu fēicháng shūshì .",
        targetTranslation = "Padu padan busana hariannya sederhana elegan sekaligus sangat nyaman.",
        correctAnswer = "Tā de rìcháng chuāndā jì jiǎndān dàfang yòu fēicháng shūshì .\n她 的 日常 穿搭 既 简单 大方 又 非常 舒适 。",
        options = listOf(
            "Tā de rìcháng chuāndā jì jiǎndān dàfang yòu fēicháng shūshì .\n她 的 日常 穿搭 既 简单 大方 又 非常 舒适 。",
            "Māma zài yángtái shàng zhòng le hěnduō piàoliang huā .\n妈妈 在 阳台 上 种 了 很多 漂亮 花 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi xīn cídiǎn .\n昨天 下午 我 和 朋友 去 书店 买 新 词典 。"
        ),
        audioToSpeak = "她的日常穿搭既简单大方又非常舒适。"
    ),

    Exercise(
        id = "u90_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日常",
        targetPinyin = "rìcháng",
        targetTranslation = "sehari-hari",
        correctAnswer = "sehari-hari",
        audioToSpeak = "日常",
        pictureOptions = listOf(
            PictureOption("u90_s3_p2_opt7_1", "sehari-hari", "", R.drawable.art_calendar_clock, true),
            PictureOption("u90_s3_p2_opt7_2", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u90_s3_p2_opt7_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u90_s3_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u90_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sehari-hari",
        sentenceWithBlank = "日常 (________)",
        targetHanzi = "日常",
        targetPinyin = "rìcháng",
        correctAnswer = "richang",
        keyboardKeys = listOf("r", "i", "c", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "日常"
    ),

    Exercise(
        id = "u90_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak pekerja kantoran kurang berolahraga karena terlalu sibuk setiap hari.",
        targetHanzi = "很多 上班族 因为 工作 忙 而 缺少 锻炼 。",
        targetPinyin = "Hěnduō shàngbānzú yīnwèi gōngzuò máng ér quēshǎo duànliàn .",
        wordChips = listOf("很多:Hěnduō", "上班族:shàngbānzú", "因为:yīnwèi", "工作:gōngzuò", "忙:máng", "而:ér", "缺少:quēshǎo", "锻炼:duànliàn", "。:."),
        correctAnswer = "很多,上班族,因为,工作,忙,而,缺少,锻炼,。",
        audioToSpeak = "很多上班族因为工作忙而缺少锻炼。"
    ),

    Exercise(
        id = "u90_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s3_p2_m10_1", "缺少", "quēshǎo", "kurang / minim"),
            MatchPairItem("u90_s3_p2_m10_2", "日常", "rìcháng", "rutinitas harian"),
            MatchPairItem("u90_s3_p2_m10_3", "穿搭", "chuāndā", "padu padan busana"),
            MatchPairItem("u90_s3_p2_m10_4", "气色", "qìsè", "rona wajah")
        )
    )
)
