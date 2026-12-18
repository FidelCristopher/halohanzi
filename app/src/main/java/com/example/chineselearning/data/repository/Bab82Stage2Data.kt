package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage2Part1Exercises = listOf(
    Exercise(
        id = "u82_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动车",
        targetPinyin = "dòngchē",
        targetTranslation = "kereta cepat",
        correctAnswer = "kereta cepat",
        audioToSpeak = "动车",
        pictureOptions = listOf(
            PictureOption("u82_s2_p1_opt1_1", "kereta cepat", "", R.drawable.art_trans_train, true),
            PictureOption("u82_s2_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u82_s2_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u82_s2_p1_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u82_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik kereta cepat lebih nyaman dan lebih cepat daripada menyetir mobil.",
        targetHanzi = "坐 动车 比 开车 更 方便 更 快捷 。",
        targetPinyin = "Zuò dòngchē bǐ kāichē gèng fāngbiàn gèng kuàijié .",
        wordChips = listOf("坐:Zuò", "动车:dòngchē", "比:bǐ", "开车:kāichē", "更:gèng", "方便:fāngbiàn", "更:gèng", "快捷:kuàijié", "。:."),
        correctAnswer = "坐,动车,比,开车,更,方便,更,快捷,。",
        audioToSpeak = "坐动车比开车更方便更快捷。"
    ),

    Exercise(
        id = "u82_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s2_p1_m3_1", "动车", "dòngchē", "kereta cepat"),
            MatchPairItem("u82_s2_p1_m3_2", "堵车", "dǔchē", "macet lalu lintas"),
            MatchPairItem("u82_s2_p1_m3_3", "快捷", "kuàijié", "cepat & praktis"),
            MatchPairItem("u82_s2_p1_m3_4", "高峰期", "gāofēngqī", "jam sibuk")
        )
    ),

    Exercise(
        id = "u82_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta cepat",
        sentenceWithBlank = "动车 (________)",
        targetHanzi = "动车",
        targetPinyin = "dòngchē",
        correctAnswer = "dongche",
        keyboardKeys = listOf("d", "o", "n", "g", "c", "h", "e", "a", "i", "u", "b", "k"),
        audioToSpeak = "动车"
    ),

    Exercise(
        id = "u82_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi ini di jalan macet parah, saya nyaris terlambat masuk kantor.",
        targetHanzi = "今天 早上 路上 堵车 ， 我 差点儿 迟到 了 。",
        targetPinyin = "Jīntiān zǎoshang lùshang dǔchē , wǒ chàdiǎnr chídào le .",
        wordChips = listOf("今天:Jīntiān", "早上:zǎoshang", "路上:lùshang", "堵车:dǔchē", "，:,", "我:wǒ", "差点儿:chàdiǎnr", "迟到:chídào", "了:le", "。:."),
        correctAnswer = "今天,早上,路上,堵车,，,我,差点儿,迟到,了,。",
        illustrationRes = 0,
        audioToSpeak = "今天早上路上堵车，我差点儿迟到了。"
    ),

    Exercise(
        id = "u82_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上下班 高峰期 容易 堵车 ， 坐 地铁 更 省时间 。",
        targetPinyin = "Shàngxiàbān gāofēngqī róngyì dǔchē , zuò dìtiě gèng shěngshíjiān .",
        targetTranslation = "Pada jam sibuk berangkat dan pulang kerja mudah macet, naik MRT lebih hemat waktu.",
        correctAnswer = "Shàngxiàbān gāofēngqī róngyì dǔchē , zuò dìtiě gèng shěngshíjiān .\n上下班 高峰期 容易 堵车 ， 坐 地铁 更 省时间 。",
        options = listOf(
            "Shàngxiàbān gāofēngqī róngyì dǔchē , zuò dìtiě gèng shěngshíjiān .\n上下班 高峰期 容易 堵车 ， 坐 地铁 更 省时间 。",
            "Zhè jiā fànguǎn de yúxiāng ròusī wèidao tèbié zhèngzōng .\n这 家 饭馆 的 鱼香 肉丝 味道 特别 正宗 。",
            "Wǒ hé péngyou yuē hǎo zhōurì qù bówùguǎn cānguān .\n我 和 朋友 约 好 周日 去 博物馆 参观 。"
        ),
        audioToSpeak = "上下班高峰期容易堵车，坐地铁更省时间。"
    ),

    Exercise(
        id = "u82_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堵车",
        targetPinyin = "dǔchē",
        targetTranslation = "kemacetan",
        correctAnswer = "kemacetan",
        audioToSpeak = "堵车",
        pictureOptions = listOf(
            PictureOption("u82_s2_p1_opt7_1", "kemacetan", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u82_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u82_s2_p1_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u82_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macet lalu lintas",
        sentenceWithBlank = "堵车 (________)",
        targetHanzi = "堵车",
        targetPinyin = "dǔchē",
        correctAnswer = "duche",
        keyboardKeys = listOf("d", "u", "c", "h", "e", "a", "i", "o", "n", "g", "b", "k"),
        audioToSpeak = "堵车"
    ),

    Exercise(
        id = "u82_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik kereta cepat dari sini ke Hangzhou hanya butuh satu jam.",
        targetHanzi = "从 这里 乘 动车 去 杭州 只要 一 小时 。",
        targetPinyin = "Cóng zhèlǐ chéng dòngchē qù Hángzhōu zhǐyào yì xiǎoshí .",
        wordChips = listOf("从:Cóng", "这里:zhèlǐ", "乘:chéng", "动车:dòngchē", "去:qù", "杭州:Hángzhōu", "只要:zhǐyào", "一:yì", "小时:xiǎoshí", "。:."),
        correctAnswer = "从,这里,乘,动车,去,杭州,只要,一,小时,。",
        audioToSpeak = "从这里乘动车去杭州只要一小时。"
    ),

    Exercise(
        id = "u82_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s2_p1_m10_1", "动车", "dòngchē", "kereta cepat"),
            MatchPairItem("u82_s2_p1_m10_2", "堵车", "dǔchē", "macet"),
            MatchPairItem("u82_s2_p1_m10_3", "差点儿", "chàdiǎnr", "nyaris / hampir"),
            MatchPairItem("u82_s2_p1_m10_4", "地铁", "dìtiě", "kereta bawah tanah")
        )
    )
)

val bab82Stage2Part2Exercises = listOf(
    Exercise(
        id = "u82_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高速",
        targetPinyin = "gāosù",
        targetTranslation = "kecepatan tinggi",
        correctAnswer = "kecepatan tinggi",
        audioToSpeak = "高速",
        pictureOptions = listOf(
            PictureOption("u82_s2_p2_opt1_1", "kecepatan tinggi", "", R.drawable.art_trans_train, true),
            PictureOption("u82_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u82_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u82_s2_p2_opt1_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u82_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan tol antarkota membuat perjalanan jarak jauh semakin cepat.",
        targetHanzi = "高速 公路 让 城市 之间 的 交通 更 方便 。",
        targetPinyin = "Gāosù gōnglù ràng chéngshì zhījiān de jiāotōng gèng fāngbiàn .",
        wordChips = listOf("高速:Gāosù", "公路:gōnglù", "让:ràng", "城市:chéngshì", "之间:zhījiān", "的:de", "交通:jiāotōng", "更:gèng", "方便:fāngbiàn", "。:."),
        correctAnswer = "高速,公路,让,城市,之间,的,交通,更,方便,。",
        audioToSpeak = "高速公路让城市之间的交通更方便。"
    ),

    Exercise(
        id = "u82_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s2_p2_m3_1", "高速", "gāosù", "kecepatan tinggi"),
            MatchPairItem("u82_s2_p2_m3_2", "公路", "gōnglù", "jalan raya"),
            MatchPairItem("u82_s2_p2_m3_3", "高速公路", "gāosùgōnglù", "jalan tol"),
            MatchPairItem("u82_s2_p2_m3_4", "收费站", "shōufèizhàn", "gerbang tol")
        )
    ),

    Exercise(
        id = "u82_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecepatan tinggi",
        sentenceWithBlank = "高速 (________)",
        targetHanzi = "高速",
        targetPinyin = "gāosù",
        correctAnswer = "gaosu",
        keyboardKeys = listOf("g", "a", "o", "s", "u", "e", "i", "n", "b", "c", "d", "h"),
        audioToSpeak = "高速"
    ),

    Exercise(
        id = "u82_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan raya di sepanjang pantai itu memiliki pemandangan yang sangat indah.",
        targetHanzi = "沿着 海边 的 那 条 公路 风景 非常 美 。",
        targetPinyin = "Yánzhe hǎibiān de nà tiáo gōnglù fēngjǐng fēicháng měi .",
        wordChips = listOf("沿着:Yánzhe", "海边:hǎibiān", "的:de", "那:nà", "条:tiáo", "公路:gōnglù", "风景:fēngjǐng", "非常:fēicháng", "美:měi", "。:."),
        correctAnswer = "沿着,海边,的,那,条,公路,风景,非常,美,。",
        illustrationRes = 0,
        audioToSpeak = "沿着海边的那条公路风景非常美。"
    ),

    Exercise(
        id = "u82_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 高速 公路 上 行驶 时 ， 必须 系 好 安全带 。",
        targetPinyin = "Zài gāosù gōnglù shàng xíngshǐ shí , bìxū jì hǎo ānquándài .",
        targetTranslation = "Saat melaju di jalan tol, wajib mengencangkan sabuk pengaman.",
        correctAnswer = "Zài gāosù gōnglù shàng xíngshǐ shí , bìxū jì hǎo ānquándài .\n在 高速 公路 上 行驶 时 ， 必须 系 好 安全带 。",
        options = listOf(
            "Zài gāosù gōnglù shàng xíngshǐ shí , bìxū jì hǎo ānquándài .\n在 高速 公路 上 行驶 时 ， 必须 系 好 安全带 。",
            "Jīntiān tiānqì qínglǎng , hěn shìhé qù gōngyuán sànbù .\n今天 天气 晴朗 ， 很 适合 去 公园 散步 。",
            "Tā zuótiān mǎi le yì tái xīn diànnǎo yònglái xuéxí .\n他 昨天 买 了 一 台 新 电脑 用来 学习 。"
        ),
        audioToSpeak = "在高速公路上行驶时，必须系好安全带。"
    ),

    Exercise(
        id = "u82_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公路",
        targetPinyin = "gōnglù",
        targetTranslation = "jalan raya",
        correctAnswer = "jalan raya",
        audioToSpeak = "公路",
        pictureOptions = listOf(
            PictureOption("u82_s2_p2_opt7_1", "jalan raya", "", R.drawable.art_pos_front, true),
            PictureOption("u82_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u82_s2_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u82_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u82_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan raya",
        sentenceWithBlank = "公路 (________)",
        targetHanzi = "公路",
        targetPinyin = "gōnglù",
        correctAnswer = "gonglu",
        keyboardKeys = listOf("g", "o", "n", "l", "u", "a", "e", "i", "b", "c", "d", "h"),
        audioToSpeak = "公路"
    ),

    Exercise(
        id = "u82_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan raya baru ini menghubungkan dua kota besar.",
        targetHanzi = "这 条 新 公路 连接 着 两 座 大 城市 。",
        targetPinyin = "Zhè tiáo xīn gōnglù liánjiē zhe liǎng zuò dà chéngshì .",
        wordChips = listOf("这:Zhè", "条:tiáo", "新:xīn", "公路:gōnglù", "连接:liánjiē", "着:zhe", "两:liǎng", "座:zuò", "大:dà", "城市:chéngshì", "。:."),
        correctAnswer = "这,条,新,公路,连接,着,两,座,大,城市,。",
        audioToSpeak = "这条新公路连接着两座大城市。"
    ),

    Exercise(
        id = "u82_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s2_p2_m10_1", "高速", "gāosù", "berkecepatan tinggi"),
            MatchPairItem("u82_s2_p2_m10_2", "公路", "gōnglù", "jalan raya"),
            MatchPairItem("u82_s2_p2_m10_3", "行驶", "xíngshǐ", "melaju / berkendara"),
            MatchPairItem("u82_s2_p2_m10_4", "连接", "liánjiē", "menghubungkan")
        )
    )
)
