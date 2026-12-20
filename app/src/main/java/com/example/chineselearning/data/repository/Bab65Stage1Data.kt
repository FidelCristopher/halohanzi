package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 65: Pengetahuan, Pengalaman & Kebijaksanaan - STAGE 1
// =========================================================================

val bab65Stage1Part1Exercises = listOf(
    Exercise(
        id = "u65_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猜",
        targetPinyin = "cāi",
        targetTranslation = "menebak",
        correctAnswer = "menebak",
        audioToSpeak = "猜",
        pictureOptions = listOf(
            PictureOption("u65_s1_p1_opt1_1", "menebak", "", R.drawable.art_log_question, true),
            PictureOption("u65_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u65_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u65_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u65_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Coba tebak hadiah apa yang kubelikan untukmu.",
        targetHanzi = "你 猜 一猜 我 给 你 买 了 什么 礼物",
        targetPinyin = "Nǐ cāi yicāi wǒ gěi nǐ mǎi le shénme lǐwù",
        wordChips = listOf("你:Nǐ", "猜:cāi", "一猜:yicāi", "我:wǒ", "给:gěi", "你:nǐ", "买:mǎi", "了:le", "什么:shénme", "礼物:lǐwù"),
        correctAnswer = "你,猜,一猜,我,给,你,买,了,什么,礼物",
        audioToSpeak = "你猜一猜我给你买了什么礼物。"
    ),

    Exercise(
        id = "u65_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s1_p1_m3_1", "猜", "cāi", "menebak"),
            MatchPairItem("u65_s1_p1_m3_2", "感受", "gǎnshòu", "merasakan / perasaan"),
            MatchPairItem("u65_s1_p1_m3_3", "礼物", "lǐwù", "hadiah"),
            MatchPairItem("u65_s1_p1_m3_4", "温暖", "wēnnuǎn", "hangat")
        )
    ),

    Exercise(
        id = "u65_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menebak",
        sentenceWithBlank = "猜 (________)",
        targetHanzi = "猜",
        targetPinyin = "cāi",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "猜"
    ),

    Exercise(
        id = "u65_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kota ini saya merasakan kehangatan masyarakat setempat.",
        targetHanzi = "在 这座 城市 我 感受 到 了 大家 的 温暖",
        targetPinyin = "Zài zhèzuò chéngshì wǒ gǎnshòu dào le dàjiā de wēnnuǎn",
        wordChips = listOf("在:Zài", "这座:zhèzuò", "城市:chéngshì", "我:wǒ", "感受:gǎnshòu", "到:dào", "了:le", "大家:dàjiā", "的:de", "温暖:wēnnuǎn"),
        correctAnswer = "在,这座,城市,我,感受,到,了,大家,的,温暖",
        illustrationRes = 0,
        audioToSpeak = "在这座城市我感受到了大家的温暖。"
    ),

    Exercise(
        id = "u65_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 谈谈 你 读完 这本 书 后 的 感受 。",
        targetPinyin = "Qǐng tántan nǐ dúwán zhèběn shū hòu de gǎnshòu .",
        targetTranslation = "Tolong ceritakan perasaanmu setelah membaca buku ini.",
        correctAnswer = "Qǐng tántan nǐ dúwán zhèběn shū hòu de gǎnshòu .\n请 谈谈 你 读完 这本 书 后 的 感受 。",
        options = listOf(
            "Qǐng tántan nǐ dúwán zhèběn shū hòu de gǎnshòu .\n请 谈谈 你 读完 这本 书 后 的 感受 。",
            "Qǐng kànkan nǐ mǎihuí zhèjiàn yīfu shang de yánsè .\n请 看看 你 买回 这件 衣服 上 的 颜色 。",
            "Qǐng chángchang wǒ zuòhǎo zhèwǎn tāngmiàn li de wèidào .\n请 尝尝 我 做好 这碗 汤面 里 的 味道 。"
        ),
        audioToSpeak = "请谈谈你读完这本书后的感受。"
    ),

    Exercise(
        id = "u65_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感受",
        targetPinyin = "gǎnshòu",
        targetTranslation = "merasakan / perasaan",
        correctAnswer = "merasakan / perasaan",
        audioToSpeak = "感受",
        pictureOptions = listOf(
            PictureOption("u65_s1_p1_opt7_1", "merasakan / perasaan", "", R.drawable.art_rel_care, true),
            PictureOption("u65_s1_p1_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u65_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u65_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u65_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasakan / perasaan",
        sentenceWithBlank = "感受 (________)",
        targetHanzi = "感受",
        targetPinyin = "gǎnshòu",
        correctAnswer = "ganshou",
        keyboardKeys = listOf("g", "a", "n", "s", "h", "o", "u", "e", "i", "b", "d", "j"),
        audioToSpeak = "感受"
    ),

    Exercise(
        id = "u65_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia langsung menebak jawaban teka-teki ini dengan tepat.",
        targetHanzi = "他 一下子 就 猜对 了 这个 谜语 的 答案",
        targetPinyin = "Tā yíxiàzi jiù cāiduì le zhège míyǔ de dá'àn",
        wordChips = listOf("他:Tā", "一下子:yíxiàzi", "就:jiù", "猜对:cāiduì", "了:le", "这个:zhège", "谜语:míyǔ", "的:de", "答案:dá'àn"),
        correctAnswer = "他,一下子,就,猜对,了,这个,谜语,的,答案",
        audioToSpeak = "他一下子就猜对了这个谜语的答案。"
    ),

    Exercise(
        id = "u65_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s1_p1_m10_1", "猜", "cāi", "menebak"),
            MatchPairItem("u65_s1_p1_m10_2", "感受", "gǎnshòu", "perasaan / merasakan"),
            MatchPairItem("u65_s1_p1_m10_3", "答案", "dá'àn", "jawaban"),
            MatchPairItem("u65_s1_p1_m10_4", "城市", "chéngshì", "kota")
        )
    )
)

val bab65Stage1Part2Exercises = listOf(
    Exercise(
        id = "u65_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "估计",
        targetPinyin = "gūjì",
        targetTranslation = "memperkirakan",
        correctAnswer = "memperkirakan",
        audioToSpeak = "估计",
        pictureOptions = listOf(
            PictureOption("u65_s1_p2_opt1_1", "memperkirakan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u65_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u65_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u65_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u65_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya perkirakan kereta akan tiba dalam sepuluh menit lagi.",
        targetHanzi = "我 估计 火车 再 过 十分钟 就 到站 了",
        targetPinyin = "Wǒ gūjì huǒchē zài guò shífēnzhōng jiù dàozhàn le",
        wordChips = listOf("我:Wǒ", "估计:gūjì", "火车:huǒchē", "再:zài", "过:guò", "十分钟:shífēnzhōng", "就:jiù", "到站:dàozhàn", "了:le"),
        correctAnswer = "我,估计,火车,再,过,十分钟,就,到站,了",
        audioToSpeak = "我估计火车再过十分钟就到站了。"
    ),

    Exercise(
        id = "u65_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s1_p2_m3_1", "估计", "gūjì", "memperkirakan"),
            MatchPairItem("u65_s1_p2_m3_2", "好笑", "hǎoxiào", "lucu / menggelikan"),
            MatchPairItem("u65_s1_p2_m3_3", "故事", "gùshi", "cerita"),
            MatchPairItem("u65_s1_p2_m3_4", "到站", "dàozhàn", "tiba di stasiun")
        )
    ),

    Exercise(
        id = "u65_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan",
        sentenceWithBlank = "估计 (________)",
        targetHanzi = "估计",
        targetPinyin = "gūjì",
        correctAnswer = "guji",
        keyboardKeys = listOf("g", "u", "j", "i", "a", "e", "o", "b", "d", "h", "l", "m"),
        audioToSpeak = "估计"
    ),

    Exercise(
        id = "u65_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cerita lucu yang dia kisahkan membuat semua tertawa terbahak.",
        targetHanzi = "他 讲 的 故事 太 好笑 逗得 大家 大笑",
        targetPinyin = "Tā jiǎng de gùshi tài hǎoxiào dòude dàjiā dàxiào",
        wordChips = listOf("他:Tā", "讲:jiǎng", "的:de", "故事:gùshi", "太:tài", "好笑:hǎoxiào", "逗得:dòude", "大家:dàjiā", "大笑:dàxiào"),
        correctAnswer = "他,讲,的,故事,太,好笑,逗得,大家,大笑",
        illustrationRes = 0,
        audioToSpeak = "他讲的故事太好笑，逗得大家大笑。"
    ),

    Exercise(
        id = "u65_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看 天气 这么 阴 ， 估计 下午 要 下雨 了 。",
        targetPinyin = "Kàn tiānqì zhème yīn , gūjì xiàwǔ yào xiàyǔ le .",
        targetTranslation = "Melihat cuaca mendung, diperkirakan sore ini akan turun hujan.",
        correctAnswer = "Kàn tiānqì zhème yīn , gūjì xiàwǔ yào xiàyǔ le .\n看 天气 这么 阴 ， 估计 下午 要 下雨 了 。",
        options = listOf(
            "Kàn tiānqì zhème yīn , gūjì xiàwǔ yào xiàyǔ le .\n看 天气 这么 阴 ， 估计 下午 要 下雨 了 。",
            "Kàn gōngyuán zhème jìng , shìhé zǎoshang qù sànbù le .\n看 公园 这么 静 ， 适合 早上 去 散步 了 。",
            "Kàn jiàoshì zhème liàng , fāngbiàn dàjiā lái zìxí le .\n看 教室 这么 亮 ， 方便 大家 来 自习 了 。"
        ),
        audioToSpeak = "看天气这么阴，估计下午要下雨了。"
    ),

    Exercise(
        id = "u65_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好笑",
        targetPinyin = "hǎoxiào",
        targetTranslation = "lucu / menggelikan",
        correctAnswer = "lucu / menggelikan",
        audioToSpeak = "好笑",
        pictureOptions = listOf(
            PictureOption("u65_s1_p2_opt7_1", "lucu / menggelikan", "", R.drawable.art_body_face, true),
            PictureOption("u65_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u65_s1_p2_opt7_3", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u65_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u65_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lucu / menggelikan",
        sentenceWithBlank = "好笑 (________)",
        targetHanzi = "好笑",
        targetPinyin = "hǎoxiào",
        correctAnswer = "haoxiao",
        keyboardKeys = listOf("h", "a", "o", "x", "i", "e", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "好笑"
    ),

    Exercise(
        id = "u65_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adegan dalam film komedi ini sungguh sangat lucu.",
        targetHanzi = "这部 喜剧 电影 里 的 画面 真 好笑",
        targetPinyin = "Zhèbù xǐjù diànyǐng li de huàmiàn zhēn hǎoxiào",
        wordChips = listOf("这部:Zhèbù", "喜剧:xǐjù", "电影:diànyǐng", "里:li", "的:de", "画面:huàmiàn", "真:zhēn", "好笑:hǎoxiào"),
        correctAnswer = "这部,喜剧,电影,里,的,画面,真,好笑",
        audioToSpeak = "这部喜剧电影里的画面真好笑。"
    ),

    Exercise(
        id = "u65_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s1_p2_m10_1", "猜", "cāi", "menebak"),
            MatchPairItem("u65_s1_p2_m10_2", "感受", "gǎnshòu", "merasakan"),
            MatchPairItem("u65_s1_p2_m10_3", "估计", "gūjì", "memperkirakan"),
            MatchPairItem("u65_s1_p2_m10_4", "好笑", "hǎoxiào", "lucu / menggelikan")
        )
    )
)
