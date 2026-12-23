package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 107 (NEW HSK 5) - STAGE 1: Sukacita, Optimisme & Kehangatan Hati
// =========================================================================

val bab107Stage1Part1Exercises = listOf(
    Exercise(
        id = "u107_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表情",
        targetPinyin = "biǎoqíng",
        targetTranslation = "ekspresi wajah",
        correctAnswer = "ekspresi wajah",
        audioToSpeak = "表情",
        pictureOptions = listOf(
            PictureOption("u107_s1_p1_o1_1", "ekspresi wajah", "", R.drawable.art_body_face, true),
            PictureOption("u107_s1_p1_o1_2", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u107_s1_p1_o1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u107_s1_p1_o1_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u107_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari ekspresinya kita tahu dia sangat gembira hari ini.",
        targetHanzi = "从 她 的 表情 看 今天 很 开心",
        targetPinyin = "Cóng tā de biǎoqíng kàn jīntiān hěn kāixīn",
        wordChips = listOf("从:Cóng", "她:tā", "的:de", "表情:biǎoqíng", "看:kàn", "今天:jīntiān", "很:hěn", "开心:kāixīn"),
        correctAnswer = "从,她,的,表情,看,今天,很,开心",
        audioToSpeak = "从她的表情看，她今天很开心。"
    ),

    Exercise(
        id = "u107_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s1_p1_m1_1", "表情", "biǎoqíng", "ekspresi wajah"),
            MatchPairItem("u107_s1_p1_m1_2", "插", "chā", "menyelipkan / mencolok"),
            MatchPairItem("u107_s1_p1_m1_3", "花瓶", "huāpíng", "vas bunga"),
            MatchPairItem("u107_s1_p1_m1_4", "鲜花", "xiānhuā", "bunga segar")
        )
    ),

    Exercise(
        id = "u107_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekspresi wajah",
        sentenceWithBlank = "表情 (________)",
        targetHanzi = "表情",
        targetPinyin = "biǎoqíng",
        correctAnswer = "biaoqing",
        keyboardKeys = listOf("b", "i", "a", "o", "q", "n", "g", "e", "u", "d", "h", "j"),
        audioToSpeak = "表情"
    ),

    Exercise(
        id = "u107_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu menancapkan bunga segar ke dalam vas kaca.",
        targetHanzi = "妈妈 把 鲜花 插 进 了 玻璃 花瓶",
        targetPinyin = "Māma bǎ xiānhuā chā jìn le bōli huāpíng",
        wordChips = listOf("妈妈:Māma", "把:bǎ", "鲜花:xiānhuā", "插:chā", "进:jìn", "了:le", "玻璃:bōli", "花瓶:huāpíng"),
        correctAnswer = "妈妈,把,鲜花,插,进,了,玻璃,花瓶",
        illustrationRes = 0,
        audioToSpeak = "妈妈把鲜花插进了玻璃花瓶。"
    ),

    Exercise(
        id = "u107_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 开始 前 请 先 插 好 电源",
        targetPinyin = "Huìyì kāishǐ qián qǐng xiān chā hǎo diànyuán",
        targetTranslation = "Tolong colokkan kabel daya komputer sebelum rapat dimulai.",
        correctAnswer = "Huìyì kāishǐ qián qǐng xiān chā hǎo diànyuán\n会议 开始 前 请 先 插 好 电源",
        options = listOf(
            "Huìyì kāishǐ qián qǐng xiān chā hǎo diànyuán\n会议 开始 前 请 先 插 好 电源",
            "Huìyì jiéshù hòu qǐng dàjiā qù cāntīng chīfàn\n会议 结束 后 请 大家 去 餐厅 吃饭",
            "Jīntiān zǎoshang gōngyuán lǐmiàn yǒu hěnduō niǎo'ér\n今天 早上 公园 里面 有 很多 鸟儿"
        ),
        audioToSpeak = "会议开始前请先插好电源。"
    ),

    Exercise(
        id = "u107_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "插",
        targetPinyin = "chā",
        targetTranslation = "menancapkan bunga",
        correctAnswer = "menancapkan bunga",
        audioToSpeak = "插",
        pictureOptions = listOf(
            PictureOption("u107_s1_p1_o7_1", "menancapkan bunga", "", R.drawable.art_nature_flower, true),
            PictureOption("u107_s1_p1_o7_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u107_s1_p1_o7_3", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u107_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u107_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelipkan / colok",
        sentenceWithBlank = "插 (________)",
        targetHanzi = "插",
        targetPinyin = "chā",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "插"
    ),

    Exercise(
        id = "u107_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ekspresi ceria anak kecil itu menghangatkan suasana.",
        targetHanzi = "小 朋友 灿烂 的 表情 非常 动人",
        targetPinyin = "Xiǎo péngyou cànlàn de biǎoqíng fēicháng dòngrén",
        wordChips = listOf("小:Xiǎo", "朋友:péngyou", "灿烂:cànlàn", "的:de", "表情:biǎoqíng", "非常:fēicháng", "动人:dòngrén"),
        correctAnswer = "小,朋友,灿烂,的,表情,非常,动人",
        audioToSpeak = "小朋友灿烂的表情非常动人。"
    ),

    Exercise(
        id = "u107_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s1_p1_m2_1", "表情", "biǎoqíng", "mimik / ekspresi"),
            MatchPairItem("u107_s1_p1_m2_2", "插花", "chāhuā", "merangkai bunga"),
            MatchPairItem("u107_s1_p1_m2_3", "电源", "diànyuán", "sumber listrik"),
            MatchPairItem("u107_s1_p1_m2_4", "灿烂", "cànlàn", "cerah cemerlang")
        )
    )
)

val bab107Stage1Part2Exercises = listOf(
    Exercise(
        id = "u107_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登录",
        targetPinyin = "dēnglù",
        targetTranslation = "masuk akun / login",
        correctAnswer = "masuk akun / login",
        audioToSpeak = "登录",
        pictureOptions = listOf(
            PictureOption("u107_s1_p2_o1_1", "masuk akun / login", "", R.drawable.art_digi_internet, true),
            PictureOption("u107_s1_p2_o1_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u107_s1_p2_o1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u107_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u107_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan masukkan kata sandi untuk masuk ke situs kampus.",
        targetHanzi = "请 输入 密码 登录 学校 网站",
        targetPinyin = "Qǐng shūrù mìmǎ dēnglù xuéxiào wǎngzhàn",
        wordChips = listOf("请:Qǐng", "输入:shūrù", "密码:mìmǎ", "登录:dēnglù", "学校:xuéxiào", "网站:wǎngzhàn"),
        correctAnswer = "请,输入,密码,登录,学校,网站",
        audioToSpeak = "请输入密码登录学校网站。"
    ),

    Exercise(
        id = "u107_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s1_p2_m1_1", "登录", "dēnglù", "masuk akun / login"),
            MatchPairItem("u107_s1_p2_m1_2", "繁荣", "fánróng", "makmur / berkembang"),
            MatchPairItem("u107_s1_p2_m1_3", "密码", "mìmǎ", "kata sandi"),
            MatchPairItem("u107_s1_p2_m1_4", "经济", "jīngjì", "ekonomi")
        )
    ),

    Exercise(
        id = "u107_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk akun / login",
        sentenceWithBlank = "登录 (________)",
        targetHanzi = "登录",
        targetPinyin = "dēnglù",
        correctAnswer = "denglu",
        keyboardKeys = listOf("d", "e", "n", "g", "l", "u", "a", "i", "o", "b", "h", "j"),
        audioToSpeak = "登录"
    ),

    Exercise(
        id = "u107_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam beberapa tahun terakhir ekonomi kota ini semakin makmur.",
        targetHanzi = "最近 几 年 这 座 城市 越来越 繁荣",
        targetPinyin = "Zuìjìn jǐ nián zhè zuò chéngshì yuèláiyuè fánróng",
        wordChips = listOf("最近:Zuìjìn", "几:jǐ", "年:nián", "这:zhè", "座:zuò", "城市:chéngshì", "越来越:yuèláiyuè", "繁荣:fánróng"),
        correctAnswer = "最近,几,年,这,座,城市,越来越,繁荣",
        illustrationRes = 0,
        audioToSpeak = "最近几年，这座城市越来越繁荣。"
    ),

    Exercise(
        id = "u107_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "文化 交流 让 这个 地区 更加 繁荣",
        targetPinyin = "Wénhuà jiāoliú ràng zhège dìqū gèngjiā fánróng",
        targetTranslation = "Pertukaran budaya membuat kawasan ini semakin makmur.",
        correctAnswer = "Wénhuà jiāoliú ràng zhège dìqū gèngjiā fánróng\n文化 交流 让 这个 地区 更加 繁荣",
        options = listOf(
            "Wénhuà jiāoliú ràng zhège dìqū gèngjiā fánróng\n文化 交流 让 这个 地区 更加 繁荣",
            "Wénhuà huódòng yīnwèi xiàyǔ míngtiān línshí qǔxiāo\n文化 活动 因为 下雨 明天 临时 取消",
            "Jīntiān xiàwǔ wǒmen dǎsuàn qù shāngdiàn mǎi dōngxi\n今天 下午 我们 打算 去 商店 买 东西"
        ),
        audioToSpeak = "文化交流让这个地区更加繁荣。"
    ),

    Exercise(
        id = "u107_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "繁荣",
        targetPinyin = "fánróng",
        targetTranslation = "makmur / ramai maju",
        correctAnswer = "makmur / ramai maju",
        audioToSpeak = "繁荣",
        pictureOptions = listOf(
            PictureOption("u107_s1_p2_o7_1", "makmur / ramai maju", "", R.drawable.art_shop_mall, true),
            PictureOption("u107_s1_p2_o7_2", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u107_s1_p2_o7_3", "roti pagi", "", R.drawable.art_food_bread, false),
            PictureOption("u107_s1_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u107_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makmur / maju",
        sentenceWithBlank = "繁荣 (________)",
        targetHanzi = "繁荣",
        targetPinyin = "fánróng",
        correctAnswer = "fanrong",
        keyboardKeys = listOf("f", "a", "n", "r", "o", "g", "e", "i", "u", "b", "d", "h"),
        audioToSpeak = "繁荣"
    ),

    Exercise(
        id = "u107_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siswa dapat masuk ke sistem untuk melihat nilai ujian.",
        targetHanzi = "学生 可以 登录 系统 查询 考试 成绩",
        targetPinyin = "Xuésheng kěyǐ dēnglù xìtǒng cháxún kǎoshì chéngjì",
        wordChips = listOf("学生:Xuésheng", "可以:kěyǐ", "登录:dēnglù", "系统:xìtǒng", "查询:cháxún", "考试:kǎoshì", "成绩:chéngjì"),
        correctAnswer = "学生,可以,登录,系统,查询,考试,成绩",
        audioToSpeak = "学生可以登录系统查询考试成绩。"
    ),

    Exercise(
        id = "u107_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s1_p2_m2_1", "表情", "biǎoqíng", "ekspresi wajah"),
            MatchPairItem("u107_s1_p2_m2_2", "插", "chā", "menyelipkan"),
            MatchPairItem("u107_s1_p2_m2_3", "登录", "dēnglù", "login / masuk"),
            MatchPairItem("u107_s1_p2_m2_4", "繁荣", "fánróng", "makmur sejahtera")
        )
    )
)
