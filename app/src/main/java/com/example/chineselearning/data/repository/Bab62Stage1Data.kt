package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage1Part1Exercises = listOf(
    Exercise(
        id = "u62_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报考",
        targetPinyin = "bàokǎo",
        targetTranslation = "mendaftar ujian",
        correctAnswer = "mendaftar ujian",
        audioToSpeak = "报考",
        pictureOptions = listOf(
            PictureOption("u62_s1_p1_opt1_1", "mendaftar ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u62_s1_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u62_s1_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u62_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini dia berencana mendaftar ujian jurusan sastra Tiongkok.",
        targetHanzi = "她 今年 打算 报考 中文 专业",
        targetPinyin = "Tā jīnnián dǎsuàn bàokǎo Zhōngwén zhuānyè",
        wordChips = listOf("她:Tā", "今年:jīnnián", "打算:dǎsuàn", "报考:bàokǎo", "中文:Zhōngwén", "专业:zhuānyè"),
        correctAnswer = "她,今年,打算,报考,中文,专业",
        audioToSpeak = "她今年打算报考中文专业。"
    ),

    Exercise(
        id = "u62_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s1_p1_m3_1", "报考", "bàokǎo", "mendaftar ujian"),
            MatchPairItem("u62_s1_p1_m3_2", "背", "bēi", "memanggul di punggung"),
            MatchPairItem("u62_s1_p1_m3_3", "书包", "shūbāo", "tas sekolah"),
            MatchPairItem("u62_s1_p1_m3_4", "中文", "Zhōngwén", "bahasa Mandarin")
        )
    ),

    Exercise(
        id = "u62_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaftar ujian",
        sentenceWithBlank = "报考 (________)",
        targetHanzi = "报考",
        targetPinyin = "bàokǎo",
        correctAnswer = "baokao",
        keyboardKeys = listOf("b", "a", "o", "k", "e", "i", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "报考"
    ),

    Exercise(
        id = "u62_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi adik laki-laki menggendong tas sekolah pergi ke sekolah.",
        targetHanzi = "每天 早上 弟弟 背 着 书包 去 上学",
        targetPinyin = "Měitiān zǎoshang dìdi bēi zhe shūbāo qù shàngxué",
        wordChips = listOf("每天:Měitiān", "早上:zǎoshang", "弟弟:dìdi", "背:bēi", "着:zhe", "书包:shūbāo", "去:qù", "上学:shàngxué"),
        correctAnswer = "每天,早上,弟弟,背,着,书包,去,上学",
        illustrationRes = 0,
        audioToSpeak = "每天早上弟弟背着书包去上学。"
    ),

    Exercise(
        id = "u62_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "许多 学生 报考 了 这所 著名 大学",
        targetPinyin = "Xǔduō xuésheng bàokǎo le zhèsuǒ zhùmíng dàxué",
        targetTranslation = "Banyak siswa mendaftar ujian pascasarjana di universitas ternama itu.",
        correctAnswer = "Xǔduō xuésheng bàokǎo le zhèsuǒ zhùmíng dàxué\n许多 学生 报考 了 这所 著名 大学",
        options = listOf(
            "Xǔduō xuésheng bàokǎo le zhèsuǒ zhùmíng dàxué\n许多 学生 报考 了 这所 著名 大学",
            "Xǔduō yóukè cānguān le zhèzuò gǔlǎo gōngyuán\n许多 游客 参观 了 这座 古老 公园",
            "Xǔduō línjū cānjiā le zhèchǎng shèqū wǎnhuì\n许多 邻居 参加 了 这场 社区 晚会"
        ),
        audioToSpeak = "许多学生报考了这所著名大学。"
    ),

    Exercise(
        id = "u62_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背",
        targetPinyin = "bēi",
        targetTranslation = "memanggul tas",
        correctAnswer = "memanggul tas",
        audioToSpeak = "背",
        pictureOptions = listOf(
            PictureOption("u62_s1_p1_opt7_1", "memanggul tas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u62_s1_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u62_s1_p1_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u62_s1_p1_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u62_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membawa di punggung",
        sentenceWithBlank = "背 (________)",
        targetHanzi = "背",
        targetPinyin = "bēi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "背"
    ),

    Exercise(
        id = "u62_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menggendong ransel besar mendaki menuju puncak gunung.",
        targetHanzi = "他 背 着 大 背包 爬 上 山顶",
        targetPinyin = "Tā bēi zhe dà bēibāo pá shàng shāndǐng",
        wordChips = listOf("他:Tā", "背:bēi", "着:zhe", "大:dà", "背包:bēibāo", "爬:pá", "上:shàng", "山顶:shāndǐng"),
        correctAnswer = "他,背,着,大,背包,爬,上,山顶",
        audioToSpeak = "他背着大背包爬上山顶。"
    ),

    Exercise(
        id = "u62_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s1_p1_m10_1", "报考", "bàokǎo", "mendaftar ujian"),
            MatchPairItem("u62_s1_p1_m10_2", "背", "bēi", "memanggul"),
            MatchPairItem("u62_s1_p1_m10_3", "背包", "bēibāo", "tas ransel"),
            MatchPairItem("u62_s1_p1_m10_4", "山顶", "shāndǐng", "puncak gunung")
        )
    )
)

val bab62Stage1Part2Exercises = listOf(
    Exercise(
        id = "u62_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔试",
        targetPinyin = "bǐshì",
        targetTranslation = "ujian tertulis",
        correctAnswer = "ujian tertulis",
        audioToSpeak = "笔试",
        pictureOptions = listOf(
            PictureOption("u62_s1_p2_opt1_1", "ujian tertulis", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u62_s1_p2_opt1_2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u62_s1_p2_opt1_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u62_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u62_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah lulus ujian tertulis barulah boleh mengikuti sesi wawancara.",
        targetHanzi = "通过 笔试 后 才能 参加 面试",
        targetPinyin = "Tōngguò bǐshì hòu cáinéng cānjiā miànshì",
        wordChips = listOf("通过:Tōngguò", "笔试:bǐshì", "后:hòu", "才能:cáinéng", "参加:cānjiā", "面试:miànshì"),
        correctAnswer = "通过,笔试,后,才能,参加,面试",
        audioToSpeak = "通过笔试后才能参加面试。"
    ),

    Exercise(
        id = "u62_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s1_p2_m3_1", "笔试", "bǐshì", "ujian tertulis"),
            MatchPairItem("u62_s1_p2_m3_2", "不论", "búlùn", "tidak peduli / bagaimanapun"),
            MatchPairItem("u62_s1_p2_m3_3", "坚持", "jiānchí", "gigih bertahan"),
            MatchPairItem("u62_s1_p2_m3_4", "面试", "miànshì", "wawancara")
        )
    ),

    Exercise(
        id = "u62_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ujian tertulis",
        sentenceWithBlank = "笔试 (________)",
        targetHanzi = "笔试",
        targetPinyin = "bǐshì",
        correctAnswer = "bishi",
        keyboardKeys = listOf("b", "i", "s", "h", "a", "e", "o", "u", "d", "g", "j", "l"),
        audioToSpeak = "笔试"
    ),

    Exercise(
        id = "u62_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagaimanapun cuacanya, dia selalu berlatih lari setiap pagi.",
        targetHanzi = "不论 天气 怎样 他 都 坚持 晨跑",
        targetPinyin = "Búlùn tiānqì zěnyàng tā dōu jiānchí chénpǎo",
        wordChips = listOf("不论:Búlùn", "天气:tiānqì", "怎样:zěnyàng", "他:tā", "都:dōu", "坚持:jiānchí", "晨跑:chénpǎo"),
        correctAnswer = "不论,天气,怎样,他,都,坚持,晨跑",
        illustrationRes = 0,
        audioToSpeak = "不论天气怎样，他都坚持晨跑。"
    ),

    Exercise(
        id = "u62_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汉语 笔试 将 于 上午 九点 准时 开始",
        targetPinyin = "Hànyǔ bǐshì jiāng yú shàngwǔ jiǔdiǎn zhǔnshí kāishǐ",
        targetTranslation = "Ujian tertulis bahasa Mandarin akan dimulai tepat pukul sembilan pagi.",
        correctAnswer = "Hànyǔ bǐshì jiāng yú shàngwǔ jiǔdiǎn zhǔnshí kāishǐ\n汉语 笔试 将 于 上午 九点 准时 开始",
        options = listOf(
            "Hànyǔ bǐshì jiāng yú shàngwǔ jiǔdiǎn zhǔnshí kāishǐ\n汉语 笔试 将 于 上午 九点 准时 开始",
            "Guójì hángbān jiāng yú xiàwǔ sāndiǎn shùnlì jiàngluò\n国际 航班 将 于 下午 三点 顺利 降落",
            "Xiàoyuán wǎnhuì jiāng yú wǎnshang qīdiǎn zhèngshì jǔxíng\n校园 晚会 将 于 晚上 七点 正式 举行"
        ),
        audioToSpeak = "汉语笔试将于上午九点准时开始。"
    ),

    Exercise(
        id = "u62_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不论",
        targetPinyin = "búlùn",
        targetTranslation = "bagaimanapun",
        correctAnswer = "bagaimanapun",
        audioToSpeak = "不论",
        pictureOptions = listOf(
            PictureOption("u62_s1_p2_opt7_1", "bagaimanapun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u62_s1_p2_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u62_s1_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s1_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u62_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak peduli / bagaimanapun",
        sentenceWithBlank = "不论 (________)",
        targetHanzi = "不论",
        targetPinyin = "búlùn",
        correctAnswer = "bulun",
        keyboardKeys = listOf("b", "u", "l", "n", "a", "e", "i", "o", "d", "g", "h", "j"),
        audioToSpeak = "不论"
    ),

    Exercise(
        id = "u62_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak peduli siapa yang datang, kami semua menyambut hangat.",
        targetHanzi = "不论 谁 来 我们 都 热情 欢迎",
        targetPinyin = "Búlùn shéi lái wǒmen dōu rèqíng huānyíng",
        wordChips = listOf("不论:Búlùn", "谁:shéi", "来:lái", "我们:wǒmen", "都:dōu", "热情:rèqíng", "欢迎:huānyíng"),
        correctAnswer = "不论,谁,来,我们,都,热情,欢迎",
        audioToSpeak = "不论谁来，我们都热情欢迎。"
    ),

    Exercise(
        id = "u62_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s1_p2_m10_1", "报考", "bàokǎo", "mendaftar ujian"),
            MatchPairItem("u62_s1_p2_m10_2", "背", "bēi", "memanggul"),
            MatchPairItem("u62_s1_p2_m10_3", "笔试", "bǐshì", "ujian tertulis"),
            MatchPairItem("u62_s1_p2_m10_4", "不论", "búlùn", "tidak peduli")
        )
    )
)
