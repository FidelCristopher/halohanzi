package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage1Part1Exercises = listOf(
    Exercise(
        id = "u59_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笨",
        targetPinyin = "bèn",
        targetTranslation = "kurang cerdas",
        correctAnswer = "kurang cerdas",
        audioToSpeak = "笨",
        pictureOptions = listOf(
            PictureOption("u59_s1_p1_opt1_1", "kurang cerdas", "", R.drawable.art_child_boy, true),
            PictureOption("u59_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u59_s1_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u59_s1_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u59_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sebenarnya tidak bodoh, hanya saja kurang banyak berlatih.",
        targetHanzi = "他 其实 不 笨 只是 练习 得 少",
        targetPinyin = "Tā qíshí bù bèn zhǐshì liànxí de shǎo",
        wordChips = listOf("他:Tā", "其实:qíshí", "不:bù", "笨:bèn", "只是:zhǐshì", "练习:liànxí", "得:de", "少:shǎo"),
        correctAnswer = "他,其实,不,笨,只是,练习,得,少",
        audioToSpeak = "他其实不笨，只是练习得少。"
    ),

    Exercise(
        id = "u59_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s1_p1_m3_1", "笨", "bèn", "bodoh / lamban"),
            MatchPairItem("u59_s1_p1_m3_2", "诚实", "chéngshí", "jujur"),
            MatchPairItem("u59_s1_p1_m3_3", "品质", "pǐnzhì", "kualitas budi"),
            MatchPairItem("u59_s1_p1_m3_4", "尊重", "zūnzhòng", "menghormati")
        )
    ),

    Exercise(
        id = "u59_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bodoh / kurang cekatan",
        sentenceWithBlank = "笨 (________)",
        targetHanzi = "笨",
        targetPinyin = "bèn",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n", "a", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "笨"
    ),

    Exercise(
        id = "u59_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kejujuran adalah sifat terpuji yang paling dihargai semua orang.",
        targetHanzi = "诚实 是 最 受 大家 尊重 的 品质",
        targetPinyin = "Chéngshí shì zuì shòu dàjiā zūnzhòng de pǐnzhì",
        wordChips = listOf("诚实:Chéngshí", "是:shì", "最:zuì", "受:shòu", "大家:dàjiā", "尊重:zūnzhòng", "的:de", "品质:pǐnzhì"),
        correctAnswer = "诚实,是,最,受,大家,尊重,的,品质",
        illustrationRes = 0,
        audioToSpeak = "诚实是最受大家尊重的品质。"
    ),

    Exercise(
        id = "u59_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 一个 非常 诚实 可靠 的 孩子",
        targetPinyin = "Tā shì yígè fēicháng chéngshí kěkào de háizi",
        targetTranslation = "Dia adalah seorang anak yang sangat jujur dan dapat dipercaya.",
        correctAnswer = "Tā shì yígè fēicháng chéngshí kěkào de háizi\n他 是 一个 非常 诚实 可靠 的 孩子",
        options = listOf(
            "Tā shì yígè fēicháng chéngshí kěkào de háizi\n他 是 一个 非常 诚实 可靠 的 孩子",
            "Zhè shì yìběn fēicháng yǒuqù shíyòng de cídiǎn\n这 是 一本 非常 有趣 实用 的 词典",
            "Nà shì yízuò fēicháng měilì kuānchang de gōngyuán\n那 是 一座 非常 美丽 宽敞 的 公园"
        ),
        audioToSpeak = "他是一个非常诚实可靠的孩子。"
    ),

    Exercise(
        id = "u59_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诚实",
        targetPinyin = "chéngshí",
        targetTranslation = "jujur",
        correctAnswer = "jujur",
        audioToSpeak = "诚实",
        pictureOptions = listOf(
            PictureOption("u59_s1_p1_opt7_1", "jujur", "", R.drawable.art_rel_care, true),
            PictureOption("u59_s1_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u59_s1_p1_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u59_s1_p1_opt7_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u59_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jujur",
        sentenceWithBlank = "诚实 (________)",
        targetHanzi = "诚实",
        targetPinyin = "chéngshí",
        correctAnswer = "chengshi",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "s", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "诚实"
    ),

    Exercise(
        id = "u59_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjadi orang jujur akan membuat hidup terasa tenang.",
        targetHanzi = "做 一个 诚实 的 人 心里 很 踏实",
        targetPinyin = "Zuò yígè chéngshí de rén xīnlǐ hěn tāshi",
        wordChips = listOf("做:Zuò", "一个:yígè", "诚实:chéngshí", "的:de", "人:rén", "心里:xīnlǐ", "很:hěn", "踏实:tāshi"),
        correctAnswer = "做,一个,诚实,的,人,心里,很,踏实",
        audioToSpeak = "做一个诚实的人心里很踏实。"
    ),

    Exercise(
        id = "u59_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s1_p1_m10_1", "笨", "bèn", "lamban"),
            MatchPairItem("u59_s1_p1_m10_2", "诚实", "chéngshí", "jujur"),
            MatchPairItem("u59_s1_p1_m10_3", "可靠", "kěkào", "dapat diandalkan"),
            MatchPairItem("u59_s1_p1_m10_4", "踏实", "tāshi", "tenang mantap")
        )
    )
)

val bab59Stage1Part2Exercises = listOf(
    Exercise(
        id = "u59_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粗",
        targetPinyin = "cū",
        targetTranslation = "tebal besar",
        correctAnswer = "tebal besar",
        audioToSpeak = "粗",
        pictureOptions = listOf(
            PictureOption("u59_s1_p2_opt1_1", "tebal besar", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u59_s1_p2_opt1_2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u59_s1_p2_opt1_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u59_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u59_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pohon tua di depan sekolah batangnya sangat tebal dan kokoh.",
        targetHanzi = "学校 门口 那棵 老 树 非常 粗",
        targetPinyin = "Xuéxiào ménkǒu nàkē lǎo shù fēicháng cū",
        wordChips = listOf("学校:Xuéxiào", "门口:ménkǒu", "那棵:nàkē", "老:lǎo", "树:shù", "非常:fēicháng", "粗:cū"),
        correctAnswer = "学校,门口,那棵,老,树,非常,粗",
        audioToSpeak = "学校门口那棵老树非常粗。"
    ),

    Exercise(
        id = "u59_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s1_p2_m3_1", "粗", "cū", "tebal / kasar"),
            MatchPairItem("u59_s1_p2_m3_2", "粗心", "cūxīn", "ceroboh"),
            MatchPairItem("u59_s1_p2_m3_3", "检查", "jiǎnchá", "memeriksa"),
            MatchPairItem("u59_s1_p2_m3_4", "错误", "cuòwù", "kesalahan")
        )
    ),

    Exercise(
        id = "u59_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kasar / tebal",
        sentenceWithBlank = "粗 (________)",
        targetHanzi = "粗",
        targetPinyin = "cū",
        correctAnswer = "cu",
        keyboardKeys = listOf("c", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "粗"
    ),

    Exercise(
        id = "u59_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mengerjakan soal ujian jangan ceroboh, periksalah kembali.",
        targetHanzi = "做 考试 题 时 千万 别 粗心",
        targetPinyin = "Zuò kǎoshì tí shí qiānwàn bié cūxīn",
        wordChips = listOf("做:Zuò", "考试:kǎoshì", "题:tí", "时:shí", "千万:qiānwàn", "别:bié", "粗心:cūxīn"),
        correctAnswer = "做,考试,题,时,千万,别,粗心",
        illustrationRes = 0,
        audioToSpeak = "做考试题时千万别粗心。"
    ),

    Exercise(
        id = "u59_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 太 粗心 他 写错 了 一个 数字",
        targetPinyin = "Yīnwèi tài cūxīn tā xiěcuò le yígè shùzì",
        targetTranslation = "Karena terlalu ceroboh dia salah menulis satu angka penting.",
        correctAnswer = "Yīnwèi tài cūxīn tā xiěcuò le yígè shùzì\n因为 太 粗心 他 写错 了 一个 数字",
        options = listOf(
            "Yīnwèi tài cūxīn tā xiěcuò le yígè shùzì\n因为 太 粗心 他 写错 了 一个 数字",
            "Yīnwèi hěn nǔlì tā huòdé le yīděng jiǎngxuéjīn\n因为 很 努力 她 获得 了 一等 奖学金",
            "Yīnwèi xià dàyǔ wǒmen tuīchí le hùwài bǐsài\n因为 下 大雨 我们 推迟 了 户外 比赛"
        ),
        audioToSpeak = "因为太粗心，他写错了一个数字。"
    ),

    Exercise(
        id = "u59_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粗心",
        targetPinyin = "cūxīn",
        targetTranslation = "ceroboh",
        correctAnswer = "ceroboh",
        audioToSpeak = "粗心",
        pictureOptions = listOf(
            PictureOption("u59_s1_p2_opt7_1", "ceroboh", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u59_s1_p2_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u59_s1_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u59_s1_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u59_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ceroboh",
        sentenceWithBlank = "粗心 (________)",
        targetHanzi = "粗心",
        targetPinyin = "cūxīn",
        correctAnswer = "cuxin",
        keyboardKeys = listOf("c", "u", "x", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "粗心"
    ),

    Exercise(
        id = "u59_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tali ini sangat tebal sehingga sangat kuat dan aman.",
        targetHanzi = "这根 绳子 很 粗 用起来 非常 结实",
        targetPinyin = "Zhègēn shéngzi hěn cū yòngqǐlái fēicháng jiēshi",
        wordChips = listOf("这根:Zhègēn", "绳子:shéngzi", "很:hěn", "粗:cū", "用起来:yòngqǐlái", "非常:fēicháng", "结实:jiēshi"),
        correctAnswer = "这根,绳子,很,粗,用起来,非常,结实",
        audioToSpeak = "这根绳子很粗，用起来非常结实。"
    ),

    Exercise(
        id = "u59_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s1_p2_m10_1", "笨", "bèn", "bodoh"),
            MatchPairItem("u59_s1_p2_m10_2", "诚实", "chéngshí", "jujur"),
            MatchPairItem("u59_s1_p2_m10_3", "粗", "cū", "tebal kasar"),
            MatchPairItem("u59_s1_p2_m10_4", "粗心", "cūxīn", "ceroboh")
        )
    )
)
