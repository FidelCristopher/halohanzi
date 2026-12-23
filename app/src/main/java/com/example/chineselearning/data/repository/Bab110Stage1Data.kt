package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 110 (NEW HSK 5) - STAGE 1: Persahabatan, Kekerabatan & Solidaritas
// =========================================================================

val bab110Stage1Part1Exercises = listOf(
    Exercise(
        id = "u110_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对象",
        targetPinyin = "duìxiàng",
        targetTranslation = "pasangan / sasaran",
        correctAnswer = "pasangan / sasaran",
        audioToSpeak = "对象",
        pictureOptions = listOf(
            PictureOption("u110_s1_p1_o1_1", "pasangan / sasaran", "", R.drawable.art_rel_couple, true),
            PictureOption("u110_s1_p1_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u110_s1_p1_o1_3", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u110_s1_p1_o1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u110_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sasaran layanan proyek ini terutama adalah para lansia.",
        targetHanzi = "这个 项目 的 服务 对象 主要 是 老人",
        targetPinyin = "Zhège xiàngmù de fúwù duìxiàng zhǔyào shì lǎorén",
        wordChips = listOf("这个:Zhège", "项目:xiàngmù", "的:de", "服务:fúwù", "对象:duìxiàng", "主要:zhǔyào", "是:shì", "老人:lǎorén"),
        correctAnswer = "这个,项目,的,服务,对象,主要,是,老人",
        audioToSpeak = "这个项目的服务对象主要是老人。"
    ),

    Exercise(
        id = "u110_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s1_p1_m1_1", "对象", "duìxiàng", "pasangan / sasaran"),
            MatchPairItem("u110_s1_p1_m1_2", "扶", "fú", "memapah / menopang"),
            MatchPairItem("u110_s1_p1_m1_3", "老人", "lǎorén", "orang tua / lansia"),
            MatchPairItem("u110_s1_p1_m1_4", "马路", "mǎlù", "jalan raya")
        )
    ),

    Exercise(
        id = "u110_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasangan / sasaran",
        sentenceWithBlank = "对象 (________)",
        targetHanzi = "对象",
        targetPinyin = "duìxiàng",
        correctAnswer = "duixiang",
        keyboardKeys = listOf("d", "u", "i", "x", "a", "n", "g", "e", "o", "b", "h", "j"),
        audioToSpeak = "对象"
    ),

    Exercise(
        id = "u110_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak yang baik hati itu memapah nenek menyeberang jalan.",
        targetHanzi = "善良 的 小伙子 扶 着 奶奶 过 马路",
        targetPinyin = "Shànliáng de xiǎohuǒzi fú zhe nǎinai guò mǎlù",
        wordChips = listOf("善良:Shànliáng", "的:de", "小伙子:xiǎohuǒzi", "扶:fú", "着:zhe", "奶奶:nǎinai", "过:guò", "马路:mǎlù"),
        correctAnswer = "善良,的,小伙子,扶,着,奶奶,过,马路",
        illustrationRes = 0,
        audioToSpeak = "善良的小伙子扶着奶奶过马路。"
    ),

    Exercise(
        id = "u110_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 扶 着 爷爷 慢慢 走 上 楼梯",
        targetPinyin = "Qǐng fú zhe yéye mànmàn zǒu shàng lóutī",
        targetTranslation = "Tolong papah kakek naik tangga dengan perlahan dan hati-hati.",
        correctAnswer = "Qǐng fú zhe yéye mànmàn zǒu shàng lóutī\n请 扶 着 爷爷 慢慢 走 上 楼梯",
        options = listOf(
            "Qǐng fú zhe yéye mànmàn zǒu shàng lóutī\n请 扶 着 爷爷 慢慢 走 上 楼梯",
            "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng\n小 朋友 昨天 下午 去 公园 放 风筝",
            "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo\n今天 早上 妈妈 做 了 一 锅 热 面条"
        ),
        audioToSpeak = "请扶着爷爷慢慢走上楼梯。"
    ),

    Exercise(
        id = "u110_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扶",
        targetPinyin = "fú",
        targetTranslation = "memapah / menolong",
        correctAnswer = "memapah / menolong",
        audioToSpeak = "扶",
        pictureOptions = listOf(
            PictureOption("u110_s1_p1_o7_1", "memapah / menolong", "", R.drawable.art_rel_care, true),
            PictureOption("u110_s1_p1_o7_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u110_s1_p1_o7_3", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u110_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u110_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memapah / menopang",
        sentenceWithBlank = "扶 (________)",
        targetHanzi = "扶",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "扶"
    ),

    Exercise(
        id = "u110_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia adalah sosok yang sangat dihormati dan jadi teladan belajar.",
        targetHanzi = "他 是 大家 非常 尊敬 的 学习 对象",
        targetPinyin = "Tā shì dàjiā fēicháng zūnjìng de xuéxí duìxiàng",
        wordChips = listOf("他:Tā", "是:shì", "大家:dàjiā", "非常:fēicháng", "尊敬:zūnjìng", "的:de", "学习:xuéxí", "对象:duìxiàng"),
        correctAnswer = "他,是,大家,非常,尊敬,的,学习,对象",
        audioToSpeak = "他是大家非常尊敬的学习对象。"
    ),

    Exercise(
        id = "u110_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s1_p1_m2_1", "对象", "duìxiàng", "sasaran / pasangan"),
            MatchPairItem("u110_s1_p1_m2_2", "扶", "fú", "menopang"),
            MatchPairItem("u110_s1_p1_m2_3", "楼梯", "lóutī", "tangga"),
            MatchPairItem("u110_s1_p1_m2_4", "尊敬", "zūnjìng", "menghormati")
        )
    )
)

val bab110Stage1Part2Exercises = listOf(
    Exercise(
        id = "u110_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚好",
        targetPinyin = "gānghǎo",
        targetTranslation = "pas sekali / kebetulan",
        correctAnswer = "pas sekali / kebetulan",
        audioToSpeak = "刚好",
        pictureOptions = listOf(
            PictureOption("u110_s1_p2_o1_1", "pas sekali / kebetulan", "", R.drawable.art_time_clock, true),
            PictureOption("u110_s1_p2_o1_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u110_s1_p2_o1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u110_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u110_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ukuran sepatu baru ini pas sekali untuk saya pakai.",
        targetHanzi = "这 双 新 鞋 的 尺码 我 穿 刚好",
        targetPinyin = "Zhè shuāng xīn xié de chǐmǎ wǒ chuān gānghǎo",
        wordChips = listOf("这:Zhè", "双:shuāng", "新:xīn", "鞋:xié", "的:de", "尺码:chǐmǎ", "我:wǒ", "穿:chuān", "刚好:gānghǎo"),
        correctAnswer = "这,双,新,鞋,的,尺码,我,穿,刚好",
        audioToSpeak = "这双新鞋的尺码我穿刚好。"
    ),

    Exercise(
        id = "u110_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s1_p2_m1_1", "刚好", "gānghǎo", "pas / kebetulan"),
            MatchPairItem("u110_s1_p2_m1_2", "好运", "hǎoyùn", "keberuntungan"),
            MatchPairItem("u110_s1_p2_m1_3", "尺码", "chǐmǎ", "ukuran pakaian"),
            MatchPairItem("u110_s1_p2_m1_4", "祝福", "zhùfú", "doa restu")
        )
    ),

    Exercise(
        id = "u110_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pas / kebetulan",
        sentenceWithBlank = "刚好 (________)",
        targetHanzi = "刚好",
        targetPinyin = "gānghǎo",
        correctAnswer = "ganghao",
        keyboardKeys = listOf("g", "a", "n", "h", "o", "e", "i", "u", "b", "d", "j", "l"),
        audioToSpeak = "刚好"
    ),

    Exercise(
        id = "u110_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga ujian besok lancar dan membawa keberuntungan untukmu!",
        targetHanzi = "祝 你 明天 考试 顺利 带 来 好运",
        targetPinyin = "Zhù nǐ míngtiān kǎoshì shùnlì dài lái hǎoyùn",
        wordChips = listOf("祝:Zhù", "你:nǐ", "明天:míngtiān", "考试:kǎoshì", "顺利:shùnlì", "带:dài", "来:lái", "好运:hǎoyùn"),
        correctAnswer = "祝,你,明天,考试,顺利,带,来,好运",
        illustrationRes = 0,
        audioToSpeak = "祝你明天考试顺利，带来好运！"
    ),

    Exercise(
        id = "u110_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 刚 出门 刚好 在 路上 遇到 老朋友",
        targetPinyin = "Wǒ gāng chūmén gānghǎo zài lùshang yùdào lǎopéngyou",
        targetTranslation = "Saat saya keluar rumah, kebetulan bertemu sahabat lama di jalan.",
        correctAnswer = "Wǒ gāng chūmén gānghǎo zài lùshang yùdào lǎopéngyou\n我 刚 出门 刚好 在 路上 遇到 老朋友",
        options = listOf(
            "Wǒ gāng chūmén gānghǎo zài lùshang yùdào lǎopéngyou\n我 刚 出门 刚好 在 路上 遇到 老朋友",
            "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ\n明天 下午 大家 一起 去 超市 买 水果",
            "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě\n昨天 晚上 天气 寒冷 外面 下 了 雪"
        ),
        audioToSpeak = "我刚出门，刚好在路上遇到老朋友。"
    ),

    Exercise(
        id = "u110_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好运",
        targetPinyin = "hǎoyùn",
        targetTranslation = "keberuntungan",
        correctAnswer = "keberuntungan",
        audioToSpeak = "好运",
        pictureOptions = listOf(
            PictureOption("u110_s1_p2_o7_1", "keberuntungan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u110_s1_p2_o7_2", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u110_s1_p2_o7_3", "roti pagi", "", R.drawable.art_food_bread, false),
            PictureOption("u110_s1_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u110_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keberuntungan",
        sentenceWithBlank = "好运 (________)",
        targetHanzi = "好运",
        targetPinyin = "hǎoyùn",
        correctAnswer = "haoyun",
        keyboardKeys = listOf("h", "a", "o", "y", "u", "n", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "好运"
    ),

    Exercise(
        id = "u110_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerja keras yang konsisten sering kali mendatangkan keberuntungan.",
        targetHanzi = "长期 努力 往往 能 为 我们 带来 好运",
        targetPinyin = "Chángqī nǔlì wǎngwǎng néng wèi wǒmen dàilái hǎoyùn",
        wordChips = listOf("长期:Chángqī", "努力:nǔlì", "往往:wǎngwǎng", "能:néng", "为:wèi", "我们:wǒmen", "带来:dàilái", "好运:hǎoyùn"),
        correctAnswer = "长期,努力,往往,能,为,我们,带来,好运",
        audioToSpeak = "长期努力往往能为我们带来好运。"
    ),

    Exercise(
        id = "u110_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s1_p2_m2_1", "对象", "duìxiàng", "pasangan / sasaran"),
            MatchPairItem("u110_s1_p2_m2_2", "扶", "fú", "memapah"),
            MatchPairItem("u110_s1_p2_m2_3", "刚好", "gānghǎo", "kebetulan pas"),
            MatchPairItem("u110_s1_p2_m2_4", "好运", "hǎoyùn", "keberuntungan")
        )
    )
)
