package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 110 (NEW HSK 5) - STAGE 4: Persahabatan, Kekerabatan & Solidaritas
// =========================================================================

val bab110Stage4Part1Exercises = listOf(
    Exercise(
        id = "u110_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲",
        targetPinyin = "qīn",
        targetTranslation = "akrab / kerabat",
        correctAnswer = "akrab / kerabat",
        audioToSpeak = "亲",
        pictureOptions = listOf(
            PictureOption("u110_s4_p1_o1_1", "akrab / kerabat", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u110_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u110_s4_p1_o1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u110_s4_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u110_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua bersaudara itu sangat akrab dan jarang sekali bertengkar.",
        targetHanzi = "兄弟 俩 感情 很 亲 从来 不 吵架",
        targetPinyin = "Xiōngdì liǎ gǎnqíng hěn qīn cónglái bù chǎojià",
        wordChips = listOf("兄弟:Xiōngdì", "俩:liǎ", "感情:gǎnqíng", "很:hěn", "亲:qīn", "从来:cónglái", "不:bù", "吵架:chǎojià"),
        correctAnswer = "兄弟,俩,感情,很,亲,从来,不,吵架",
        audioToSpeak = "兄弟俩感情很亲，从来不吵架。"
    ),

    Exercise(
        id = "u110_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s4_p1_m1_1", "亲", "qīn", "akrab / kerabat"),
            MatchPairItem("u110_s4_p1_m1_2", "亲朋好友", "qīnpéng hǎoyǒu", "kerabat dan sahabat"),
            MatchPairItem("u110_s4_p1_m1_3", "春节", "Chūnjié", "Tahun Baru Imlek"),
            MatchPairItem("u110_s4_p1_m1_4", "团聚", "tuánjù", "berkumpul bersama")
        )
    ),

    Exercise(
        id = "u110_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akrab / kerabat",
        sentenceWithBlank = "亲 (________)",
        targetHanzi = "亲",
        targetPinyin = "qīn",
        correctAnswer = "qin",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "亲"
    ),

    Exercise(
        id = "u110_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat hari raya, sanak saudara dan sahabat berkumpul merayakan bersama.",
        targetHanzi = "过节 时 亲朋好友 欢聚 一堂 非常 热闹",
        targetPinyin = "Guòjié shí qīnpénghǎoyǒu huānjù yìtáng fēicháng rènao",
        wordChips = listOf("过节:Guòjié", "时:shí", "亲朋好友:qīnpénghǎoyǒu", "欢聚:huānjù", "一堂:yìtáng", "非常:fēicháng", "热闹:rènao"),
        correctAnswer = "过节,时,亲朋好友,欢聚,一堂,非常,热闹",
        illustrationRes = 0,
        audioToSpeak = "过节时，亲朋好友欢聚一堂，非常热闹。"
    ),

    Exercise(
        id = "u110_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "婚礼 上 亲朋好友 纷纷 送 上 真诚 祝福",
        targetPinyin = "Hūnlǐ shang qīnpénghǎoyǒu fēnfēn sòng shang zhēnchéng zhùfú",
        targetTranslation = "Di pesta pernikahan, kerabat dan sahabat mengirim doa restu hangat.",
        correctAnswer = "Hūnlǐ shang qīnpénghǎoyǒu fēnfēn sòng shang zhēnchéng zhùfú\n婚礼 上 亲朋好友 纷纷 送 上 真诚 祝福",
        options = listOf(
            "Hūnlǐ shang qīnpénghǎoyǒu fēnfēn sòng shang zhēnchéng zhùfú\n婚礼 上 亲朋好友 纷纷 送 上 真诚 祝福",
            "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān\n因为 天气 非常 晴朗 大家 决定 去 爬山",
            "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí\n每天 早上 爷爷 都 在 公园 里 练 太极"
        ),
        audioToSpeak = "婚礼上，亲朋好友纷纷送上真诚祝福。"
    ),

    Exercise(
        id = "u110_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲朋好友",
        targetPinyin = "qīnpéng hǎoyǒu",
        targetTranslation = "kerabat & sahabat",
        correctAnswer = "kerabat & sahabat",
        audioToSpeak = "亲朋好友",
        pictureOptions = listOf(
            PictureOption("u110_s4_p1_o7_1", "kerabat & sahabat", "", R.drawable.art_rel_wedding, true),
            PictureOption("u110_s4_p1_o7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u110_s4_p1_o7_3", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u110_s4_p1_o7_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),

    Exercise(
        id = "u110_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerabat dan sahabat",
        sentenceWithBlank = "亲朋好友 (________)",
        targetHanzi = "亲朋好友",
        targetPinyin = "qīnpéng hǎoyǒu",
        correctAnswer = "qinpenghaoyou",
        keyboardKeys = listOf("q", "i", "n", "p", "e", "g", "h", "a", "o", "y", "u", "b"),
        audioToSpeak = "亲朋好友"
    ),

    Exercise(
        id = "u110_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu mencium pipi adik sebelum berangkat tidur malam.",
        targetHanzi = "睡前 妈妈 温柔 地 亲 了 一下 宝宝",
        targetPinyin = "Shuìqián māma wēnróu de qīn le yíxià bǎobao",
        wordChips = listOf("睡前:Shuìqián", "妈妈:māma", "温柔:wēnróu", "地:de", "亲:qīn", "了:le", "一下:yíxià", "宝宝:bǎobao"),
        correctAnswer = "睡前,妈妈,温柔,地,亲,了,一下,宝宝",
        audioToSpeak = "睡前妈妈温柔地亲了一下宝宝。"
    ),

    Exercise(
        id = "u110_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s4_p1_m2_1", "亲", "qīn", "akrab / mencium"),
            MatchPairItem("u110_s4_p1_m2_2", "亲朋好友", "qīnpéng hǎoyǒu", "saudara & teman"),
            MatchPairItem("u110_s4_p1_m2_3", "温柔", "wēnróu", "lembut penyayang"),
            MatchPairItem("u110_s4_p1_m2_4", "欢聚", "huānjù", "berkumpul gembira")
        )
    )
)

val bab110Stage4Part2Exercises = listOf(
    Exercise(
        id = "u110_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲人",
        targetPinyin = "qīnrén",
        targetTranslation = "sanak keluarga",
        correctAnswer = "sanak keluarga",
        audioToSpeak = "亲人",
        pictureOptions = listOf(
            PictureOption("u110_s4_p2_o1_1", "sanak keluarga", "", R.drawable.art_fam_home, true),
            PictureOption("u110_s4_p2_o1_2", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u110_s4_p2_o1_3", "kalender", "", R.drawable.art_calendar_clock, false),
            PictureOption("u110_s4_p2_o1_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u110_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun belajar di luar negeri, ia selalu merindukan keluarganya.",
        targetHanzi = "虽然 在 国外 留学 他 很 想念 家乡 亲人",
        targetPinyin = "Suīrán zài guówài liúxué tā hěn xiǎngniàn jiāxiāng qīnrén",
        wordChips = listOf("虽然:Suīrán", "在:zài", "国外:guówài", "留学:liúxué", "他:tā", "很:hěn", "想念:xiǎngniàn", "家乡:jiāxiāng", "亲人:qīnrén"),
        correctAnswer = "虽然,在,国外,留学,他,很,想念,家乡,亲人",
        audioToSpeak = "虽然在国外留学，他很想念家乡的亲人。"
    ),

    Exercise(
        id = "u110_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s4_p2_m1_1", "亲人", "qīnrén", "sanak keluarga"),
            MatchPairItem("u110_s4_p2_m1_2", "如同", "rútóng", "bagaikan / seperti"),
            MatchPairItem("u110_s4_p2_m1_3", "想念", "xiǎngniàn", "merindukan"),
            MatchPairItem("u110_s4_p2_m1_4", "家人", "jiārén", "anggota keluarga")
        )
    ),

    Exercise(
        id = "u110_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sanak keluarga",
        sentenceWithBlank = "亲人 (________)",
        targetHanzi = "亲人",
        targetPinyin = "qīnrén",
        correctAnswer = "qinren",
        keyboardKeys = listOf("q", "i", "n", "r", "e", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "亲人"
    ),

    Exercise(
        id = "u110_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kebaikan hatinya terasa hangat bagaikan sinar matahari musim semi.",
        targetHanzi = "她 的 善良 如同 春天 温暖 的 阳光",
        targetPinyin = "Tā de shànliáng rútóng chūntiān wēnnuǎn de yángguāng",
        wordChips = listOf("她:Tā", "的:de", "善良:shànliáng", "如同:rútóng", "春天:chūntiān", "温暖:wēnnuǎn", "的:de", "阳光:yángguāng"),
        correctAnswer = "她,的,善良,如同,春天,温暖,的,阳光",
        illustrationRes = 0,
        audioToSpeak = "她的善良如同春天温暖的阳光。"
    ),

    Exercise(
        id = "u110_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 互相 照顾 感情 如同 亲 兄弟",
        targetPinyin = "Tāmen hùxiāng zhàogù gǎnqíng rútóng qīn xiōngdì",
        targetTranslation = "Mereka saling menjaga dan akrab bagaikan keluarga sendiri.",
        correctAnswer = "Tāmen hùxiāng zhàogù gǎnqíng rútóng qīn xiōngdì\n他们 互相 照顾 感情 如同 亲 兄弟",
        options = listOf(
            "Tāmen hùxiāng zhàogù gǎnqíng rútóng qīn xiōngdì\n他们 互相 照顾 感情 如同 亲 兄弟",
            "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú\n今天 下午 同学们 在 操场 打 篮球",
            "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià\n这个 周末 全家 人 打算 去 海边 度假"
        ),
        audioToSpeak = "他们互相照顾，感情如同亲兄弟。"
    ),

    Exercise(
        id = "u110_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如同",
        targetPinyin = "rútóng",
        targetTranslation = "bagaikan / serupa",
        correctAnswer = "bagaikan / serupa",
        audioToSpeak = "如同",
        pictureOptions = listOf(
            PictureOption("u110_s4_p2_o7_1", "bagaikan / serupa", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u110_s4_p2_o7_2", "ujian sekolah", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u110_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u110_s4_p2_o7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u110_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaikan / seperti",
        sentenceWithBlank = "如同 (________)",
        targetHanzi = "如同",
        targetPinyin = "rútóng",
        correctAnswer = "rutong",
        keyboardKeys = listOf("r", "u", "t", "o", "n", "g", "a", "e", "i", "b", "d", "h"),
        audioToSpeak = "如同"
    ),

    Exercise(
        id = "u110_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat Tahun Baru, semua orang pulang berkumpul bersama keluarga.",
        targetHanzi = "每逢 佳节 大家 都 盼望 与 亲人 团聚",
        targetPinyin = "Měiféng jiājié dàjiā dōu pànwàng yǔ qīnrén tuánjù",
        wordChips = listOf("每逢:Měiféng", "佳节:jiājié", "大家:dàjiā", "都:dōu", "盼望:pànwàng", "与:yǔ", "亲人:qīnrén", "团聚:tuánjù"),
        correctAnswer = "每逢,佳节,大家,都,盼望,与,亲人,团聚",
        audioToSpeak = "每逢佳节，大家都盼望与亲人团聚。"
    ),

    Exercise(
        id = "u110_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s4_p2_m2_1", "亲", "qīn", "akrab"),
            MatchPairItem("u110_s4_p2_m2_2", "亲朋好友", "qīnpéng hǎoyǒu", "kerabat & sahabat"),
            MatchPairItem("u110_s4_p2_m2_3", "亲人", "qīnrén", "keluarga"),
            MatchPairItem("u110_s4_p2_m2_4", "如同", "rútóng", "bagaikan")
        )
    )
)
