package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 113 (NEW HSK 5) - STAGE 1: Konflik, Kesalahpahaman & Rekonsiliasi
// =========================================================================

val bab113Stage1Part1Exercises = listOf(
    Exercise(
        id = "u113_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱怨",
        targetPinyin = "bàoyuàn",
        targetTranslation = "mengeluh",
        correctAnswer = "mengeluh",
        audioToSpeak = "抱怨",
        pictureOptions = listOf(
            PictureOption("u113_s1_p1_o1_1", "mengeluh", "", R.drawable.art_med_headache, true),
            PictureOption("u113_s1_p1_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u113_s1_p1_o1_3", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u113_s1_p1_o1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u113_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghadapi masalah lebih baik mencari solusi daripada terus mengeluh.",
        targetHanzi = "遇到 问题 应该 想 办法 而 不是 抱怨",
        targetPinyin = "Yùdào wèntí yīnggāi xiǎng bànfǎ ér búshì bàoyuàn",
        wordChips = listOf("遇到:Yùdào", "问题:wèntí", "应该:yīnggāi", "想:xiǎng", "办法:bànfǎ", "而:ér", "不是:búshì", "抱怨:bàoyuàn"),
        correctAnswer = "遇到,问题,应该,想,办法,而,不是,抱怨",
        audioToSpeak = "遇到问题应该想办法，而不是抱怨。"
    ),

    Exercise(
        id = "u113_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s1_p1_m1_1", "抱怨", "bàoyuàn", "mengeluh"),
            MatchPairItem("u113_s1_p1_m1_2", "彼此", "bǐcǐ", "satu sama lain"),
            MatchPairItem("u113_s1_p1_m1_3", "办法", "bànfǎ", "cara / solusi"),
            MatchPairItem("u113_s1_p1_m1_4", "信任", "xìnrèn", "saling percaya")
        )
    ),

    Exercise(
        id = "u113_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengeluh",
        sentenceWithBlank = "抱怨 (________)",
        targetHanzi = "抱怨",
        targetPinyin = "bàoyuàn",
        correctAnswer = "baoyuan",
        keyboardKeys = listOf("b", "a", "o", "y", "u", "n", "e", "i", "d", "g", "h", "j"),
        audioToSpeak = "抱怨"
    ),

    Exercise(
        id = "u113_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sahabat sejati hendaknya saling memahami dan mendukung satu sama lain.",
        targetHanzi = "好朋友 之间 应该 彼此 理解 互相 支持",
        targetPinyin = "Hǎopéngyou zhījiān yīnggāi bǐcǐ lǐjiě hùxiāng zhīchí",
        wordChips = listOf("好朋友:Hǎopéngyou", "之间:zhījiān", "应该:yīnggāi", "彼此:bǐcǐ", "理解:lǐjiě", "互相:hùxiāng", "支持:zhīchí"),
        correctAnswer = "好朋友,之间,应该,彼此,理解,互相,支持",
        illustrationRes = 0,
        audioToSpeak = "好朋友之间应该彼此理解、互相支持。"
    ),

    Exercise(
        id = "u113_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "合作 多 年 后 他们 对 彼此 非常 了解",
        targetPinyin = "Hézuò duō nián hòu tāmen duì bǐcǐ fēicháng liǎojiě",
        targetTranslation = "Setelah bekerja sama bertahun-tahun, mereka sudah sangat mengenal satu sama lain.",
        correctAnswer = "Hézuò duō nián hòu tāmen duì bǐcǐ fēicháng liǎojiě\n合作 多 年 后 他们 对 彼此 非常 了解",
        options = listOf(
            "Hézuò duō nián hòu tāmen duì bǐcǐ fēicháng liǎojiě\n合作 多 年 后 他们 对 彼此 非常 了解",
            "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng\n小 朋友 昨天 下午 去 公园 放 风筝",
            "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo\n今天 早上 妈妈 做 了 一 锅 热 面条"
        ),
        audioToSpeak = "合作多年后，他们对彼此非常了解。"
    ),

    Exercise(
        id = "u113_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彼此",
        targetPinyin = "bǐcǐ",
        targetTranslation = "satu sama lain",
        correctAnswer = "satu sama lain",
        audioToSpeak = "彼此",
        pictureOptions = listOf(
            PictureOption("u113_s1_p1_o7_1", "satu sama lain", "", R.drawable.art_two_friends, true),
            PictureOption("u113_s1_p1_o7_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u113_s1_p1_o7_3", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u113_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u113_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu sama lain",
        sentenceWithBlank = "彼此 (________)",
        targetHanzi = "彼此",
        targetPinyin = "bǐcǐ",
        correctAnswer = "bici",
        keyboardKeys = listOf("b", "i", "c", "a", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "彼此"
    ),

    Exercise(
        id = "u113_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia tidak pernah mengeluh meskipun tugas kantornya sangat banyak.",
        targetHanzi = "尽管 工作 很 忙 他 从来 不 抱怨",
        targetPinyin = "Jǐnguǎn gōngzuò hěn máng tā cónglái bù bàoyuàn",
        wordChips = listOf("尽管:Jǐnguǎn", "工作:gōngzuò", "很:hěn", "忙:máng", "他:tā", "从来:cónglái", "不:bù", "抱怨:bàoyuàn"),
        correctAnswer = "尽管,工作,很,忙,他,从来,不,抱怨",
        audioToSpeak = "尽管工作很忙，他从来不抱怨。"
    ),

    Exercise(
        id = "u113_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s1_p1_m2_1", "抱怨", "bàoyuàn", "mengeluh"),
            MatchPairItem("u113_s1_p1_m2_2", "彼此", "bǐcǐ", "masing-masing"),
            MatchPairItem("u113_s1_p1_m2_3", "了解", "liǎojiě", "memahami"),
            MatchPairItem("u113_s1_p1_m2_4", "尽管", "jǐnguǎn", "meskipun")
        )
    )
)

val bab113Stage1Part2Exercises = listOf(
    Exercise(
        id = "u113_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朝",
        targetPinyin = "cháo",
        targetTranslation = "menghadap ke depan",
        correctAnswer = "menghadap ke depan",
        audioToSpeak = "朝",
        pictureOptions = listOf(
            PictureOption("u113_s1_p2_o1_1", "menghadap ke depan", "", R.drawable.art_pos_front, true),
            PictureOption("u113_s1_p2_o1_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u113_s1_p2_o1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u113_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u113_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jendela kamar ini menghadap ke selatan sehingga sangat terang.",
        targetHanzi = "这 间 房间 的 窗户 朝 南 非常 明亮",
        targetPinyin = "Zhè jiān fángjiān de chuānghu cháo nán fēicháng míngliàng",
        wordChips = listOf("这:Zhè", "间:jiān", "房间:fángjiān", "的:de", "窗户:chuānghu", "朝:cháo", "南:nán", "非常:fēicháng", "明亮:míngliàng"),
        correctAnswer = "这,间,房间,的,窗户,朝,南,非常,明亮",
        audioToSpeak = "这间房间的窗户朝南，非常明亮。"
    ),

    Exercise(
        id = "u113_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s1_p2_m1_1", "朝", "cháo", "menghadap / menuju"),
            MatchPairItem("u113_s1_p2_m1_2", "吵", "chǎo", "bising / bertengkar"),
            MatchPairItem("u113_s1_p2_m1_3", "明亮", "míngliàng", "terang benderang"),
            MatchPairItem("u113_s1_p2_m1_4", "安静", "ānjìng", "tenang sunyi")
        )
    ),

    Exercise(
        id = "u113_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadap / menuju",
        sentenceWithBlank = "朝 (________)",
        targetHanzi = "朝",
        targetPinyin = "cháo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "朝"
    ),

    Exercise(
        id = "u113_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar terlalu bising, mari kita tutup jendela sebentar.",
        targetHanzi = "外面 太 吵 了 我们 先 关 上 窗户 吧",
        targetPinyin = "Wàimiàn tài chǎo le wǒmen xiān guān shang chuānghu ba",
        wordChips = listOf("外面:Wàimiàn", "太:tài", "吵:chǎo", "了:le", "我们:wǒmen", "先:xiān", "关:guān", "上:shang", "窗户:chuānghu", "吧:ba"),
        correctAnswer = "外面,太,吵,了,我们,先,关,上,窗户,吧",
        illustrationRes = 0,
        audioToSpeak = "外面太吵了，我们先关上窗户吧。"
    ),

    Exercise(
        id = "u113_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 为 小事 吵 架 有 话 好好 说",
        targetPinyin = "Bié wèi xiǎoshì chǎo jià yǒu huà hǎohǎo shuō",
        targetTranslation = "Jangan bertengkar karena masalah kecil, bicarakanlah dengan tenang.",
        correctAnswer = "Bié wèi xiǎoshì chǎo jià yǒu huà hǎohǎo shuō\n别 为 小事 吵 架 有 话 好好 说",
        options = listOf(
            "Bié wèi xiǎoshì chǎo jià yǒu huà hǎohǎo shuō\n别 为 小事 吵 架 有 话 好好 说",
            "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ\n明天 下午 大家 一起 去 超市 买 水果",
            "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě\n昨天 晚上 天气 寒冷 外面 下 了 雪"
        ),
        audioToSpeak = "别为小事吵架，有话好好说。"
    ),

    Exercise(
        id = "u113_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吵",
        targetPinyin = "chǎo",
        targetTranslation = "bising / bertengkar",
        correctAnswer = "bising / bertengkar",
        audioToSpeak = "吵",
        pictureOptions = listOf(
            PictureOption("u113_s1_p2_o7_1", "bising / bertengkar", "", R.drawable.art_body_ear, true),
            PictureOption("u113_s1_p2_o7_2", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u113_s1_p2_o7_3", "roti pagi", "", R.drawable.art_food_bread, false),
            PictureOption("u113_s1_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u113_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bising / bertengkar",
        sentenceWithBlank = "吵 (________)",
        targetHanzi = "吵",
        targetPinyin = "chǎo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "吵"
    ),

    Exercise(
        id = "u113_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia melangkah mantap menuju arah impian yang dicita-citakannya.",
        targetHanzi = "他 正 朝 着 自己 的 梦想 稳步 前进",
        targetPinyin = "Tā zhèng cháo zhe zìjǐ de mèngxiǎng wěnbù qiánjìn",
        wordChips = listOf("他:Tā", "正:zhèng", "朝:cháo", "着:zhe", "自己:zìjǐ", "的:de", "梦想:mèngxiǎng", "稳步:wěnbù", "前进:qiánjìn"),
        correctAnswer = "他,正,朝,着,自己,的,梦想,稳步,前进",
        audioToSpeak = "他正朝着自己的梦想稳步前进。"
    ),

    Exercise(
        id = "u113_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s1_p2_m2_1", "抱怨", "bàoyuàn", "mengeluh"),
            MatchPairItem("u113_s1_p2_m2_2", "彼此", "bǐcǐ", "satu sama lain"),
            MatchPairItem("u113_s1_p2_m2_3", "朝", "cháo", "menghadap"),
            MatchPairItem("u113_s1_p2_m2_4", "吵", "chǎo", "bising / bertengkar")
        )
    )
)
