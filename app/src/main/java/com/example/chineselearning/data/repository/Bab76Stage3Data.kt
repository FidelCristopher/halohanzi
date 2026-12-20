package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 76: Internet, Aplikasi & Komunikasi Digital - STAGE 3
// =========================================================================

val bab76Stage3Part1Exercises = listOf(
    Exercise(
        id = "u76_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随着",
        targetPinyin = "suízhe",
        targetTranslation = "seiring dengan",
        correctAnswer = "seiring dengan",
        audioToSpeak = "随着",
        pictureOptions = listOf(
            PictureOption("u76_s3_p1_opt1_1", "seiring dengan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u76_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u76_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u76_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u76_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seiring kemajuan teknologi komunikasi, belanja daring makin populer.",
        targetHanzi = "随着 互联网 普及 网购 变得 越来越 流行",
        targetPinyin = "Suízhe hùliánwǎng pǔjí wǎnggòu biànde yuèláiyuè liúxíng",
        wordChips = listOf("随着:Suízhe", "互联网:hùliánwǎng", "普及:pǔjí", "网购:wǎnggòu", "变得:biànde", "越来越:yuèláiyuè", "流行:liúxíng"),
        correctAnswer = "随着,互联网,普及,网购,变得,越来越,流行",
        audioToSpeak = "随着互联网普及，网购变得越来越流行。"
    ),

    Exercise(
        id = "u76_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s3_p1_m3_1", "随着", "suízhe", "seiring dengan"),
            MatchPairItem("u76_s3_p1_m3_2", "网购", "wǎnggòu", "belanja daring"),
            MatchPairItem("u76_s3_p1_m3_3", "流行", "liúxíng", "populer"),
            MatchPairItem("u76_s3_p1_m3_4", "省时", "shěngshí", "hemat waktu")
        )
    ),

    Exercise(
        id = "u76_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seiring dengan",
        sentenceWithBlank = "随着 (________)",
        targetHanzi = "随着",
        targetPinyin = "suízhe",
        correctAnswer = "suizhe",
        keyboardKeys = listOf("s", "u", "i", "z", "h", "e", "a", "o", "b", "d", "g", "j"),
        audioToSpeak = "随着"
    ),

    Exercise(
        id = "u76_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belanja daring bukan hanya hemat waktu melainkan juga banyak pilihan.",
        targetHanzi = "网购 不仅 省时 省力 而且 商品 选择 丰富",
        targetPinyin = "Wǎnggòu bùjǐn shěngshí shěnglì érqiě shāngpǐn xuǎnzé fēngfù",
        wordChips = listOf("网购:Wǎnggòu", "不仅:bùjǐn", "省时:shěngshí", "省力:shěnglì", "而且:érqiě", "商品:shāngpǐn", "选择:xuǎnzé", "丰富:fēngfù"),
        correctAnswer = "网购,不仅,省时,省力,而且,商品,选择,丰富",
        illustrationRes = 0,
        audioToSpeak = "网购不仅省时省力，而且商品选择丰富。"
    ),

    Exercise(
        id = "u76_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着 经验 不断 积累 ， 他 越来越 自信 了 。",
        targetPinyin = "Suízhe jīngyàn búduàn jīlěi , tā yuèláiyuè zìxìn le .",
        targetTranslation = "Seiring bertambahnya pengalaman, kepercayaan dirinya pun semakin kuat.",
        correctAnswer = "Suízhe jīngyàn búduàn jīlěi , tā yuèláiyuè zìxìn le .\n随着 经验 不断 积累 ， 他 越来越 自信 了 。",
        options = listOf(
            "Suízhe jīngyàn búduàn jīlěi , tā yuèláiyuè zìxìn le .\n随着 经验 不断 积累 ， 他 越来越 自信 了 。",
            "Chènzhe zhōumò tiānqì qínglǎng , tā qù jiāowài páshān le .\n趁着 周末 天气 晴朗 ， 他 去 郊外 爬山 了 。",
            "Chīguò měiwèi zǎocān zhīhòu , tā qíchē qù shàngbān le .\n吃过 美味 早餐 之后 ， 他 骑车 去 上班 了 。"
        ),
        audioToSpeak = "随着经验不断积累，他越来越自信了。"
    ),

    Exercise(
        id = "u76_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网购",
        targetPinyin = "wǎnggòu",
        targetTranslation = "belanja daring",
        correctAnswer = "belanja daring",
        audioToSpeak = "网购",
        pictureOptions = listOf(
            PictureOption("u76_s3_p1_opt7_1", "belanja daring", "", R.drawable.art_shop_mall, true),
            PictureOption("u76_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u76_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u76_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u76_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belanja daring",
        sentenceWithBlank = "网购 (________)",
        targetHanzi = "网购",
        targetPinyin = "wǎnggòu",
        correctAnswer = "wanggou",
        keyboardKeys = listOf("w", "a", "n", "g", "o", "u", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "网购"
    ),

    Exercise(
        id = "u76_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat belanja daring sebaiknya pilih toko resmi yang bereputasi baik.",
        targetHanzi = "网购 时 最好 选择 信誉 好 的 官方 店铺",
        targetPinyin = "Wǎnggòu shí zuìhǎo xuǎnzé xìnyù hǎo de guānfāng diànpù",
        wordChips = listOf("网购:Wǎnggòu", "时:shí", "最好:zuìhǎo", "选择:xuǎnzé", "信誉:xìnyù", "好:hǎo", "的:de", "官方:guānfāng", "店铺:diànpù"),
        correctAnswer = "网购,时,最好,选择,信誉,好,的,官方,店铺",
        audioToSpeak = "网购时最好选择信誉好的官方店铺。"
    ),

    Exercise(
        id = "u76_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s3_p1_m10_1", "随着", "suízhe", "seiring dengan"),
            MatchPairItem("u76_s3_p1_m10_2", "网购", "wǎnggòu", "belanja daring"),
            MatchPairItem("u76_s3_p1_m10_3", "官方", "guānfāng", "resmi"),
            MatchPairItem("u76_s3_p1_m10_4", "店铺", "diànpù", "toko / gerai")
        )
    )
)

val bab76Stage3Part2Exercises = listOf(
    Exercise(
        id = "u76_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        targetTranslation = "warganet / netizen",
        correctAnswer = "warganet / netizen",
        audioToSpeak = "网友",
        pictureOptions = listOf(
            PictureOption("u76_s3_p2_opt1_1", "warganet / netizen", "", R.drawable.art_two_friends, true),
            PictureOption("u76_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u76_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u76_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u76_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak warganet berbagi tips belajar bahasa Mandarin di forum daring.",
        targetHanzi = "许多 网友 在 论坛 上 分享 学习 汉语 心得",
        targetPinyin = "Xǔduō wǎngyǒu zài lùntán shang fēnxiǎng xuéxí Hànyǔ xīndé",
        wordChips = listOf("许多:Xǔduō", "网友:wǎngyǒu", "在:zài", "论坛:lùntán", "上:shang", "分享:fēnxiǎng", "学习:xuéxí", "汉语:Hànyǔ", "心得:xīndé"),
        correctAnswer = "许多,网友,在,论坛,上,分享,学习,汉语,心得",
        audioToSpeak = "许多网友在论坛上分享学习汉语心得。"
    ),

    Exercise(
        id = "u76_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s3_p2_m3_1", "网友", "wǎngyǒu", "warganet / netizen"),
            MatchPairItem("u76_s3_p2_m3_2", "网址", "wǎngzhǐ", "alamat situs web / URL"),
            MatchPairItem("u76_s3_p2_m3_3", "分享", "fēnxiǎng", "berbagi"),
            MatchPairItem("u76_s3_p2_m3_4", "收藏", "shōucáng", "menyimpan / bookmark")
        )
    ),

    Exercise(
        id = "u76_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warganet / netizen",
        sentenceWithBlank = "网友 (________)",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        correctAnswer = "wangyou",
        keyboardKeys = listOf("w", "a", "n", "g", "y", "o", "u", "e", "i", "b", "d", "h"),
        audioToSpeak = "网友"
    ),

    Exercise(
        id = "u76_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kirimkan alamat situs web pendaftaran kursus ini kepada saya.",
        targetHanzi = "请 把 这个 课程 报名 网址 发 给 我 吧",
        targetPinyin = "Qǐng bǎ zhège kèchéng bàomíng wǎngzhǐ fā gěi wǒ ba",
        wordChips = listOf("请:Qǐng", "把:bǎ", "这个:zhège", "课程:kèchéng", "报名:bàomíng", "网址:wǎngzhǐ", "发:fā", "给:gěi", "我:wǒ", "吧:ba"),
        correctAnswer = "请,把,这个,课程,报名,网址,发,给,我,吧",
        illustrationRes = 0,
        audioToSpeak = "请把这个课程报名网址发给我吧。"
    ),

    Exercise(
        id = "u76_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "千万 不要 随便 点击 陌生 的 网址 链接 。",
        targetPinyin = "Qiānwàn búyào suíbiàn diǎnjī mòshēng de wǎngzhǐ liànjiē .",
        targetTranslation = "Jangan mengklik tautan atau alamat situs web yang tidak dikenal.",
        correctAnswer = "Qiānwàn búyào suíbiàn diǎnjī mòshēng de wǎngzhǐ liànjiē .\n千万 不要 随便 点击 陌生 的 网址 链接 。",
        options = listOf(
            "Qiānwàn búyào suíbiàn diǎnjī mòshēng de wǎngzhǐ liànjiē .\n千万 不要 随便 点击 陌生 的 网址 链接 。",
            "Chūmén zhīqián jìde guānhǎo jiālǐ de yángtái chuānghu .\n出门 之前 记得 关好 家里 的 阳台 窗户 。",
            "Chīwán wǔfàn zhīhòu xíguàn hēbēi wēnrè de lǜchá .\n吃完 午饭 之后 习惯 喝杯 温热 的 绿茶 。"
        ),
        audioToSpeak = "千万不要随便点击陌生的网址链接。"
    ),

    Exercise(
        id = "u76_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网址",
        targetPinyin = "wǎngzhǐ",
        targetTranslation = "alamat web / URL",
        correctAnswer = "alamat web / URL",
        audioToSpeak = "网址",
        pictureOptions = listOf(
            PictureOption("u76_s3_p2_opt7_1", "alamat web / URL", "", R.drawable.art_work_office, true),
            PictureOption("u76_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u76_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u76_s3_p2_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u76_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alamat situs web / URL",
        sentenceWithBlank = "网址 (________)",
        targetHanzi = "网址",
        targetPinyin = "wǎngzhǐ",
        correctAnswer = "wangzhi",
        keyboardKeys = listOf("w", "a", "n", "g", "z", "h", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "网址"
    ),

    Exercise(
        id = "u76_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berita menggembirakan itu segera menuai pujian luas dari para warganet.",
        targetHanzi = "这则 好 消息 很快 引起 了 网友 热烈 讨论",
        targetPinyin = "Zhèzé hǎo xiāoxi hěnkuài yǐnqǐ le wǎngyǒu rèliè tǎolùn",
        wordChips = listOf("这则:Zhèzé", "好:hǎo", "消息:xiāoxi", "很快:hěnkuài", "引起:yǐnqǐ", "了:le", "网友:wǎngyǒu", "热烈:rèliè", "讨论:tǎolùn"),
        correctAnswer = "这则,好,消息,很快,引起,了,网友,热烈,讨论",
        audioToSpeak = "这则好消息很快引起了网友热烈讨论。"
    ),

    Exercise(
        id = "u76_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s3_p2_m10_1", "随着", "suízhe", "seiring dengan"),
            MatchPairItem("u76_s3_p2_m10_2", "网购", "wǎnggòu", "belanja daring"),
            MatchPairItem("u76_s3_p2_m10_3", "网友", "wǎngyǒu", "warganet"),
            MatchPairItem("u76_s3_p2_m10_4", "网址", "wǎngzhǐ", "alamat web")
        )
    )
)
