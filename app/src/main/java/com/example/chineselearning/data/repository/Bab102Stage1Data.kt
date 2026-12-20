package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage1Part1Exercises = listOf(
    Exercise(
        id = "u102_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倍",
        targetPinyin = "bèi",
        targetTranslation = "kali lipat",
        correctAnswer = "kali lipat",
        audioToSpeak = "倍",
        pictureOptions = listOf(
            PictureOption("u102_s1_p1_opt1_1", "kali lipat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u102_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u102_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u102_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u102_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Efisiensi mesin baru ini tiga kali lipat lebih tinggi dibandingkan model lama.",
        targetHanzi = "这 台 新 机器 的 效率 是 旧款 的 三 倍 。",
        targetPinyin = "Zhè tái xīn jīqì de xiàolǜ shì jiùkuǎn de sān bèi .",
        wordChips = listOf("这:Zhè", "台:tái", "新:xīn", "机器:jīqì", "的:de", "效率:xiàolǜ", "是:shì", "旧款:jiùkuǎn", "的:de", "三:sān", "倍:bèi", "。:."),
        correctAnswer = "这,台,新,机器,的,效率,是,旧款,的,三,倍,。",
        audioToSpeak = "这台新机器的效率是旧款的三倍。"
    ),

    Exercise(
        id = "u102_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s1_p1_m3_1", "倍", "bèi", "kali lipat"),
            MatchPairItem("u102_s1_p1_m3_2", "部", "bù", "satuan film/karya"),
            MatchPairItem("u102_s1_p1_m3_3", "比例", "bǐlì", "proporsi / rasio"),
            MatchPairItem("u102_s1_p1_m3_4", "百分之", "bǎifēnzhī", "persen (%)")
        )
    ),

    Exercise(
        id = "u102_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali lipat",
        sentenceWithBlank = "倍 (________)",
        targetHanzi = "倍",
        targetPinyin = "bèi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "n", "g", "d", "h", "s", "t"),
        audioToSpeak = "倍"
    ),

    Exercise(
        id = "u102_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film dokumenter sains ini memenangkan penghargaan di tiga festival internasional.",
        targetHanzi = "这 部 科普 纪录片 在 国际 影展 上 荣获 大奖 。",
        targetPinyin = "Zhè bù kēpǔ jìlùpiàn zài guójì yǐngzhǎn shàng rónghuò dàjiǎng .",
        wordChips = listOf("这:Zhè", "部:bù", "科普:kēpǔ", "纪录片:jìlùpiàn", "在:zài", "国际:guójì", "影展:yǐngzhǎn", "上:shàng", "荣获:rónghuò", "大奖:dàjiǎng", "。:."),
        correctAnswer = "这,部,科普,纪录片,在,国际,影展,上,荣获,大奖,。",
        illustrationRes = 0,
        audioToSpeak = "这部科普纪录片在国际影展上荣获大奖。"
    ),

    Exercise(
        id = "u102_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 销量 增长 了 一 倍 ， 超出 了 原定 目标 。",
        targetPinyin = "Jīnnián xiāoliàng zēngzhǎng le yí bèi , chāochū le yuándìng mùbiāo .",
        targetTranslation = "Volume penjualan tahun ini meningkat dua kali lipat, melampaui target awal.",
        correctAnswer = "Jīnnián xiāoliàng zēngzhǎng le yí bèi , chāochū le yuándìng mùbiāo .\n今年 销量 增长 了 一 倍 ， 超出 了 原定 目标 。",
        options = listOf(
            "Jīnnián xiāoliàng zēngzhǎng le yí bèi , chāochū le yuándìng mùbiāo .\n今年 销量 增长 了 一 倍 ， 超出 了 原定 目标 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "今年销量增长了一倍，超出了原定目标。"
    ),

    Exercise(
        id = "u102_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部",
        targetPinyin = "bù",
        targetTranslation = "satuan film / karya",
        correctAnswer = "satuan film / karya",
        audioToSpeak = "部",
        pictureOptions = listOf(
            PictureOption("u102_s1_p1_opt7_1", "satuan film / karya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u102_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u102_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u102_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u102_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan film / karya",
        sentenceWithBlank = "部 (________)",
        targetHanzi = "部",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "n", "g", "d", "h", "s", "t"),
        audioToSpeak = "部"
    ),

    Exercise(
        id = "u102_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di perpustakaan universitas ini tersimpan lebih dari dua puluh jilid kamus ensiklopedia.",
        targetHanzi = "大学 图书馆 收藏 了 二十 多 部 专业 词典 。",
        targetPinyin = "Dàxué túshūguǎn shōucáng le èrshí duō bù zhuānyè cídiǎn .",
        wordChips = listOf("大学:Dàxué", "图书馆:túshūguǎn", "收藏:shōucáng", "了:le", "二十:èrshí", "多:duō", "部:bù", "专业:zhuānyè", "词典:cídiǎn", "。:."),
        correctAnswer = "大学,图书馆,收藏,了,二十,多,部,专业,词典,。",
        audioToSpeak = "大学图书馆收藏了二十多部专业词典。"
    ),

    Exercise(
        id = "u102_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s1_p1_m10_1", "倍", "bèi", "kelipatan"),
            MatchPairItem("u102_s1_p1_m10_2", "部", "bù", "satuan novel/film"),
            MatchPairItem("u102_s1_p1_m10_3", "销量", "xiāoliàng", "jumlah penjualan"),
            MatchPairItem("u102_s1_p1_m10_4", "词典", "cídiǎn", "kamus")
        )
    )
)

val bab102Stage1Part2Exercises = listOf(
    Exercise(
        id = "u102_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场",
        targetPinyin = "chǎng",
        targetTranslation = "satuan acara / laga",
        correctAnswer = "satuan acara / laga",
        audioToSpeak = "场",
        pictureOptions = listOf(
            PictureOption("u102_s1_p2_opt1_1", "satuan acara / laga", "", R.drawable.art_sport_soccer, true),
            PictureOption("u102_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u102_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u102_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u102_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini stadion kota akan menggelar dua pertandingan persahabatan yang seru.",
        targetHanzi = "本 周末 体育场 将 举行 两 场 精彩 的 友谊赛 。",
        targetPinyin = "Běn zhōumò tǐyùchǎng jiāng jǔxíng liǎng chǎng jīngcǎi de yǒuyìsài .",
        wordChips = listOf("本:Běn", "周末:zhōumò", "体育场:tǐyùchǎng", "将:jiāng", "举行:jǔxíng", "两:liǎng", "场:chǎng", "精彩:jīngcǎi", "的:de", "友谊赛:yǒuyìsài", "。:."),
        correctAnswer = "本,周末,体育场,将,举行,两,场,精彩,的,友谊赛,。",
        audioToSpeak = "本周末体育场将举行两场精彩的友谊赛。"
    ),

    Exercise(
        id = "u102_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s1_p2_m3_1", "场", "chǎng", "satuan acara/hujan"),
            MatchPairItem("u102_s1_p2_m3_2", "顿", "dùn", "satuan makan"),
            MatchPairItem("u102_s1_p2_m3_3", "讲座", "jiǎngzuò", "seminar / kuliah umum"),
            MatchPairItem("u102_s1_p2_m3_4", "丰盛", "fēngshèng", "melimpah / mewah")
        )
    ),

    Exercise(
        id = "u102_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan acara / laga",
        sentenceWithBlank = "场 (________)",
        targetHanzi = "场",
        targetPinyin = "chǎng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "s"),
        audioToSpeak = "场"
    ),

    Exercise(
        id = "u102_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi merayakan keberhasilan proyek, ketua tim mentraktir semua orang satu jamuan makan lezat.",
        targetHanzi = "为了 庆祝 成功 ， 队长 请 大家 吃 了 一 顿 大餐 。",
        targetPinyin = "Wèile qìngzhù chénggōng , duìzhǎng qǐng dàjiā chī le yí dùn dàcān .",
        wordChips = listOf("为了:Wèile", "庆祝:qìngzhù", "成功:chénggōng", "，:,", "队长:duìzhǎng", "请:qǐng", "大家:dàjiā", "吃:chī", "了:le", "一:yí", "顿:dùn", "大餐:dàcān", "。:."),
        correctAnswer = "为了,庆祝,成功,，,队长,请,大家,吃,了,一,顿,大餐,。",
        illustrationRes = 0,
        audioToSpeak = "为了庆祝成功，队长请大家吃了一顿大餐。"
    ),

    Exercise(
        id = "u102_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 下 了 一 场 春雨 ， 空气 变得 格外 清新 。",
        targetPinyin = "Zuówǎn xià le yì chǎng chūnyǔ , kōngqì biànde géwài qīngxīn .",
        targetTranslation = "Tadi malam turun hujan musim semi, udara menjadi sangat segar.",
        correctAnswer = "Zuówǎn xià le yì chǎng chūnyǔ , kōngqì biànde géwài qīngxīn .\n昨晚 下 了 一 场 春雨 ， 空气 变得 格外 清新 。",
        options = listOf(
            "Zuówǎn xià le yì chǎng chūnyǔ , kōngqì biànde géwài qīngxīn .\n昨晚 下 了 一 场 春雨 ， 空气 变得 格外 清新 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "昨晚下了一场春雨，空气变得格外清新。"
    ),

    Exercise(
        id = "u102_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顿",
        targetPinyin = "dùn",
        targetTranslation = "satuan makan",
        correctAnswer = "satuan makan",
        audioToSpeak = "顿",
        pictureOptions = listOf(
            PictureOption("u102_s1_p2_opt7_1", "satuan makan", "", R.drawable.art_action_eat, true),
            PictureOption("u102_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u102_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u102_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u102_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan makan",
        sentenceWithBlank = "顿 (________)",
        targetHanzi = "顿",
        targetPinyin = "dùn",
        correctAnswer = "dun",
        keyboardKeys = listOf("d", "u", "n", "a", "e", "i", "o", "g", "b", "h", "s", "t"),
        audioToSpeak = "顿"
    ),

    Exercise(
        id = "u102_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap hari makan tiga kali secara teratur sangat baik bagi kesehatan lambung.",
        targetHanzi = "每天 按时 吃 好 三 顿 饭 对 肠胃 非常 有益 。",
        targetPinyin = "Měitiān ànshí chī hǎo sān dùn fàn duì chángwèi fēicháng yǒuyì .",
        wordChips = listOf("每天:Měitiān", "按时:ànshí", "吃:chī", "好:hǎo", "三:sān", "顿:dùn", "饭:fàn", "对:duì", "肠胃:chángwèi", "非常:fēicháng", "有益:yǒuyì", "。:."),
        correctAnswer = "每天,按时,吃,好,三,顿,饭,对,肠胃,非常,有益,。",
        audioToSpeak = "每天按时吃好三顿饭对肠胃非常有益。"
    ),

    Exercise(
        id = "u102_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s1_p2_m10_1", "场", "chǎng", "satuan pertandingan"),
            MatchPairItem("u102_s1_p2_m10_2", "顿", "dùn", "kali makan"),
            MatchPairItem("u102_s1_p2_m10_3", "大餐", "dàcān", "jamuan makan besar"),
            MatchPairItem("u102_s1_p2_m10_4", "春雨", "chūnyǔ", "hujan musim semi")
        )
    )
)
