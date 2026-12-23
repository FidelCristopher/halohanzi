package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage4Part1Exercises = listOf(
    Exercise(
        id = "u148_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小型",
        targetPinyin = "xiǎoxíng",
        targetTranslation = "skala kecil / kompak",
        correctAnswer = "skala kecil / kompak",
        audioToSpeak = "小型",
        pictureOptions = listOf(
            PictureOption("u148_s4_p1_opt1_1", "skala kecil / kompak", "", R.drawable.art_edu_classroom, true),
            PictureOption("u148_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u148_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunitas kami mengadakan lokakarya terjemahan skala kecil setiap Jumat sore.",
        targetHanzi = "我们 每 周五 举办 小型 翻译 研讨 会 。",
        targetPinyin = "Wǒmen měi zhōuwǔ jǔbàn xiǎoxíng fānyì yántǎo huì .",
        wordChips = listOf("我们:Wǒmen", "每:měi", "周五:zhōuwǔ", "举办:jǔbàn", "小型:xiǎoxíng", "翻译:fānyì", "研讨:yántǎo", "会:huì", "。:."),
        correctAnswer = "我们,每,周五,举办,小型,翻译,研讨,会,。",
        audioToSpeak = "我们每周五举办小型翻译研讨会。"
    ),

    Exercise(
        id = "u148_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s4_p1_m3_1", "小型", "xiǎoxíng", "skala kecil / kompak"),
            MatchPairItem("u148_s4_p1_m3_2", "修建", "xiūjiàn", "membangun"),
            MatchPairItem("u148_s4_p1_m3_3", "意义", "yìyì", "makna / arti penting"),
            MatchPairItem("u148_s4_p1_m3_4", "用法", "yòngfǎ", "cara pemakaian")
        )
    ),

    Exercise(
        id = "u148_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "skala kecil / kompak",
        sentenceWithBlank = "小型 (________)",
        targetHanzi = "小型",
        targetPinyin = "xiǎoxíng",
        correctAnswer = "xiaoxing",
        keyboardKeys = listOf("x", "i", "a", "o", "n", "g", "u", "j", "y", "f", "e", "h"),
        audioToSpeak = "小型"
    ),

    Exercise(
        id = "u148_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kampus baru saja membangun sebuah perpustakaan bahasa asing yang sangat modern.",
        targetHanzi = "学校 新 修建 了 一 座 外语 图书馆 。",
        targetPinyin = "Xuéxiào xīn xiūjiàn le yí zuò wàiyǔ túshūguǎn .",
        wordChips = listOf("学校:Xuéxiào", "新:xīn", "修建:xiūjiàn", "了:le", "一:yí", "座:zuò", "外语:wàiyǔ", "图书馆:túshūguǎn", "。:."),
        correctAnswer = "学校,新,修建,了,一,座,外语,图书馆,。",
        illustrationRes = 0,
        audioToSpeak = "学校新修建了一座外语图书馆。"
    ),

    Exercise(
        id = "u148_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 小型 随身 词典 轻便 实用 ， 非常 适合 旅行 。",
        targetPinyin = "Zhè běn xiǎoxíng suíshēn cídiǎn qīngbiàn shíyòng , fēicháng shìhé lǚxíng .",
        targetTranslation = "Kamus saku skala kecil ini ringan dan praktis, sangat cocok untuk bepergian.",
        correctAnswer = "Zhè běn xiǎoxíng suíshēn cídiǎn qīngbiàn shíyòng , fēicháng shìhé lǚxíng .\n这 本 小型 随身 词典 轻便 实用 ， 非常 适合 旅行 。",
        options = listOf(
            "Zhè běn xiǎoxíng suíshēn cídiǎn qīngbiàn shíyòng , fēicháng shìhé lǚxíng .\n这 本 小型 随身 词典 轻便 实用 ， 非常 适合 旅行 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这本小型随身词典轻便实用，非常适合旅行。"
    ),

    Exercise(
        id = "u148_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修建",
        targetPinyin = "xiūjiàn",
        targetTranslation = "membangun",
        correctAnswer = "membangun",
        audioToSpeak = "修建",
        pictureOptions = listOf(
            PictureOption("u148_s4_p1_opt7_1", "membangun", "", R.drawable.art_edu_school, true),
            PictureOption("u148_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u148_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u148_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun",
        sentenceWithBlank = "修建 (________)",
        targetHanzi = "修建",
        targetPinyin = "xiūjiàn",
        correctAnswer = "xiujian",
        keyboardKeys = listOf("x", "i", "u", "j", "a", "n", "o", "g", "y", "f", "e", "h"),
        audioToSpeak = "修建"
    ),

    Exercise(
        id = "u148_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah kota membangun beberapa jembatan penyeberangan baru demi kenyamanan warga.",
        targetHanzi = "城市 新 修建 了 几 座 人行 天桥 。",
        targetPinyin = "Chéngshì xīn xiūjiàn le jǐ zuò rénxíng tiānqiáo .",
        wordChips = listOf("城市:Chéngshì", "新:xīn", "修建:xiūjiàn", "了:le", "几:jǐ", "座:zuò", "人行:rénxíng", "天桥:tiānqiáo", "。:."),
        correctAnswer = "城市,新,修建,了,几,座,人行,天桥,。",
        audioToSpeak = "城市新修建了几座人行天桥。"
    ),

    Exercise(
        id = "u148_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "社区 附近 修建 了 一 座 小型 文化 中心 供 居民 阅读 。",
        targetPinyin = "Shèqū fùjìn xiūjiàn le yí zuò xiǎoxíng wénhuà zhōngxīn gōng jūmín yuèdú .",
        targetTranslation = "Di dekat pemukiman dibangun sebuah pusat budaya skala kecil bagi warga untuk membaca.",
        correctAnswer = "Shèqū fùjìn xiūjiàn le yí zuò xiǎoxíng wénhuà zhōngxīn gōng jūmín yuèdú .\n社区 附近 修建 了 一 座 小型 文化 中心 供 居民 阅读 。",
        options = listOf(
            "Shèqū fùjìn xiūjiàn le yí zuò xiǎoxíng wénhuà zhōngxīn gōng jūmín yuèdú .\n社区 附近 修建 了 一 座 小型 文化 中心 供 居民 阅读 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "社区附近修建了一座小型文化中心供居民阅读。"
    )
)

val bab148Stage4Part2Exercises = listOf(
    Exercise(
        id = "u148_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意义",
        targetPinyin = "yìyì",
        targetTranslation = "makna / arti penting",
        correctAnswer = "makna / arti penting",
        audioToSpeak = "意义",
        pictureOptions = listOf(
            PictureOption("u148_s4_p2_opt1_1", "makna / arti penting", "", R.drawable.art_log_question, true),
            PictureOption("u148_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s4_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u148_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memahami makna mendalam sebuah peribahasa membutuhkan pembacaan konteks sejarahnya.",
        targetHanzi = "理解 成语 的 深层 意义 需要 了解 历史 。",
        targetPinyin = "Lǐjiě chéngyǔ de shēncéng yìyì xūyào liǎojiě lìshǐ .",
        wordChips = listOf("理解:Lǐjiě", "成语:chéngyǔ", "的:de", "深层:shēncéng", "意义:yìyì", "需要:xūyào", "了解:liǎojiě", "历史:lìshǐ", "。:."),
        correctAnswer = "理解,成语,的,深层,意义,需要,了解,历史,。",
        audioToSpeak = "理解成语的深层意义需要了解历史。"
    ),

    Exercise(
        id = "u148_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s4_p2_m3_1", "意义", "yìyì", "makna / arti penting"),
            MatchPairItem("u148_s4_p2_m3_2", "用法", "yòngfǎ", "cara pemakaian"),
            MatchPairItem("u148_s4_p2_m3_3", "小型", "xiǎoxíng", "skala kecil"),
            MatchPairItem("u148_s4_p2_m3_4", "修建", "xiūjiàn", "membangun")
        )
    ),

    Exercise(
        id = "u148_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makna / arti penting",
        sentenceWithBlank = "意义 (________)",
        targetHanzi = "意义",
        targetPinyin = "yìyì",
        correctAnswer = "yiyi",
        keyboardKeys = listOf("y", "i", "o", "n", "g", "f", "a", "x", "u", "j", "e", "h"),
        audioToSpeak = "意义"
    ),

    Exercise(
        id = "u148_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dua sinonim ini tampak mirip, tetapi cara pemakaiannya dalam kalimat berbeda.",
        targetHanzi = "这 两 个 近义词 的 具体 用法 有 区别 。",
        targetPinyin = "Zhè liǎng ge jìnyìcí de jùtǐ yòngfǎ yǒu qūbié .",
        wordChips = listOf("这:Zhè", "两:liǎng", "个:ge", "近义词:jìnyìcí", "的:de", "具体:jùtǐ", "用法:yòngfǎ", "有:yǒu", "区别:qūbié", "。:."),
        correctAnswer = "这,两,个,近义词,的,具体,用法,有,区别,。",
        illustrationRes = 0,
        audioToSpeak = "这两个近义词的具体用法有区别。"
    ),

    Exercise(
        id = "u148_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 跨 文化 语言 交流 活动 具有 重大 意义 。",
        targetPinyin = "Zhècì kuà wénhuà yǔyán jiāoliú huódòng jùyǒu zhòngdà yìyì .",
        targetTranslation = "Kegiatan pertukaran bahasa lintas budaya kali ini memiliki arti penting yang besar.",
        correctAnswer = "Zhècì kuà wénhuà yǔyán jiāoliú huódòng jùyǒu zhòngdà yìyì .\n这次 跨 文化 语言 交流 活动 具有 重大 意义 。",
        options = listOf(
            "Zhècì kuà wénhuà yǔyán jiāoliú huódòng jùyǒu zhòngdà yìyì .\n这次 跨 文化 语言 交流 活动 具有 重大 意义 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这次跨文化语言交流活动具有重大意义。"
    ),

    Exercise(
        id = "u148_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用法",
        targetPinyin = "yòngfǎ",
        targetTranslation = "cara pemakaian",
        correctAnswer = "cara pemakaian",
        audioToSpeak = "用法",
        pictureOptions = listOf(
            PictureOption("u148_s4_p2_opt7_1", "cara pemakaian", "", R.drawable.art_edu_notebook, true),
            PictureOption("u148_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u148_s4_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s4_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u148_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara pemakaian",
        sentenceWithBlank = "用法 (________)",
        targetHanzi = "用法",
        targetPinyin = "yòngfǎ",
        correctAnswer = "yongfa",
        keyboardKeys = listOf("y", "o", "n", "g", "f", "a", "i", "x", "u", "j", "e", "h"),
        audioToSpeak = "用法"
    ),

    Exercise(
        id = "u148_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamus pembelajar ini mencantumkan contoh kalimat lengkap untuk menjelaskan cara pemakaian.",
        targetHanzi = "这 本 词典 用 例句 说明 词汇 用法 。",
        targetPinyin = "Zhè běn cídiǎn yòng lìjù shuōmíng cíhuì yòngfǎ .",
        wordChips = listOf("这:Zhè", "本:běn", "词典:cídiǎn", "用:yòng", "例句:lìjù", "说明:shuōmíng", "词汇:cíhuì", "用法:yòngfǎ", "。:."),
        correctAnswer = "这,本,词典,用,例句,说明,词汇,用法,。",
        audioToSpeak = "这本词典用例句说明词汇用法。"
    ),

    Exercise(
        id = "u148_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学 生词 时 既 要 理解 意义 ， 又 要 掌握 用法 。",
        targetPinyin = "Xué shēngcí shí jì yào lǐjiě yìyì , yòu yào zhǎngwò yòngfǎ .",
        targetTranslation = "Saat belajar kosakata baru, selain harus memahami maknanya, juga harus menguasai cara pemakaiannya.",
        correctAnswer = "Xué shēngcí shí jì yào lǐjiě yìyì , yòu yào zhǎngwò yòngfǎ .\n学 生词 时 既 要 理解 意义 ， 又 要 掌握 用法 。",
        options = listOf(
            "Xué shēngcí shí jì yào lǐjiě yìyì , yòu yào zhǎngwò yòngfǎ .\n学 生词 时 既 要 理解 意义 ， 又 要 掌握 用法 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "学生词时既要理解意义，又要掌握用法。"
    )
)
