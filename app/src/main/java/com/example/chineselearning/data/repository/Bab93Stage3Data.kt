package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage3Part1Exercises = listOf(
    Exercise(
        id = "u93_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留",
        targetPinyin = "liú",
        targetTranslation = "menyimpan / tinggal",
        correctAnswer = "menyimpan / tinggal",
        audioToSpeak = "留",
        pictureOptions = listOf(
            PictureOption("u93_s3_p1_opt1_1", "menyimpan / tinggal", "", R.drawable.art_fam_home, true),
            PictureOption("u93_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u93_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u93_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u93_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus melestarikan arsitektur kuno ini agar generasi mendatang dapat melihatnya.",
        targetHanzi = "我们 要 把 这些 古 建筑 完整 地 留 给 后人 。",
        targetPinyin = "Wǒmen yào bǎ zhèxiē gǔ jiànzhù wánzhěng de liú gěi hòurén .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "把:bǎ", "这些:zhèxiē", "古:gǔ", "建筑:jiànzhù", "完整:wánzhěng", "地:de", "留:liú", "给:gěi", "后人:hòurén", "。:."),
        correctAnswer = "我们,要,把,这些,古,建筑,完整,地,留,给,后人,。",
        audioToSpeak = "我们要把这些古建筑完整地留给后人。"
    ),

    Exercise(
        id = "u93_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s3_p1_m3_1", "留", "liú", "menyimpan / tinggal"),
            MatchPairItem("u93_s3_p1_m3_2", "流", "liú", "mengalir / beredar"),
            MatchPairItem("u93_s3_p1_m3_3", "古建筑", "gǔjiànzhù", "bangunan kuno"),
            MatchPairItem("u93_s3_p1_m3_4", "流传", "liúchuán", "diwariskan turun-temurun")
        )
    ),

    Exercise(
        id = "u93_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan / tinggal",
        sentenceWithBlank = "留 (________)",
        targetHanzi = "留",
        targetPinyin = "liú",
        correctAnswer = "liu",
        keyboardKeys = listOf("l", "i", "u", "a", "e", "o", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "留"
    ),

    Exercise(
        id = "u93_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungai panjang ini mengalir melewati desa adat selama ribuan tahun.",
        targetHanzi = "这 条 长河 静静 流 过 古村 已经 上千年 。",
        targetPinyin = "Zhè tiáo chánghé jìngjìng liú guò gǔcūn yǐjīng shàngqiānnián .",
        wordChips = listOf("这:Zhè", "条:tiáo", "长河:chánghé", "静静:jìngjìng", "流:liú", "过:guò", "古村:gǔcūn", "已经:yǐjīng", "上千年:shàngqiānnián", "。:."),
        correctAnswer = "这,条,长河,静静,流,过,古村,已经,上千年,。",
        illustrationRes = 0,
        audioToSpeak = "这条长河静静流过古村已经上千年。"
    ),

    Exercise(
        id = "u93_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 民间 传说 在 当地 流传 了 几百 年 。",
        targetPinyin = "Zhè ge mínjiān chuánshuō zài dāngdì liúchuán le jǐbǎi nián .",
        targetTranslation = "Legenda rakyat ini telah beredar turun-temurun di daerah setempat selama ratusan tahun.",
        correctAnswer = "Zhè ge mínjiān chuánshuō zài dāngdì liúchuán le jǐbǎi nián .\n这 个 民间 传说 在 当地 流传 了 几百 年 。",
        options = listOf(
            "Zhè ge mínjiān chuánshuō zài dāngdì liúchuán le jǐbǎi nián .\n这 个 民间 传说 在 当地 流传 了 几百 年 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "这个民间传说在当地流传了几百年。"
    ),

    Exercise(
        id = "u93_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流",
        targetPinyin = "liú",
        targetTranslation = "mengalir / beredar",
        correctAnswer = "mengalir / beredar",
        audioToSpeak = "流",
        pictureOptions = listOf(
            PictureOption("u93_s3_p1_opt7_1", "mengalir / beredar", "", R.drawable.art_food_water, true),
            PictureOption("u93_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u93_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u93_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u93_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalir / beredar",
        sentenceWithBlank = "流 (________)",
        targetHanzi = "流",
        targetPinyin = "liú",
        correctAnswer = "liu",
        keyboardKeys = listOf("l", "i", "u", "a", "e", "o", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "流"
    ),

    Exercise(
        id = "u93_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para tamu tinggal di desa budaya untuk menyaksikan upacara minum teh tradisional.",
        targetHanzi = "客人们 留 在 文化村 观看 传统 茶艺 表演 。",
        targetPinyin = "Kèrénmen liú zài wénhuàcūn guānkàn chuántǒng cháyì biǎoyǎn .",
        wordChips = listOf("客人们:Kèrénmen", "留:liú", "在:zài", "文化村:wénhuàcūn", "观看:guānkàn", "传统:chuántǒng", "茶艺:cháyì", "表演:biǎoyǎn", "。:."),
        correctAnswer = "客人们,留,在,文化村,观看,传统,茶艺,表演,。",
        audioToSpeak = "客人们留在文化村观看传统茶艺表演。"
    ),

    Exercise(
        id = "u93_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s3_p1_m10_1", "留", "liú", "meninggalkan / tetap"),
            MatchPairItem("u93_s3_p1_m10_2", "流", "liú", "mengalir"),
            MatchPairItem("u93_s3_p1_m10_3", "传说", "chuánshuō", "legenda rakyat"),
            MatchPairItem("u93_s3_p1_m10_4", "茶艺", "cháyì", "seni minum teh")
        )
    )
)

val bab93Stage3Part2Exercises = listOf(
    Exercise(
        id = "u93_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留下",
        targetPinyin = "liúxia",
        targetTranslation = "meninggalkan / mewariskan",
        correctAnswer = "meninggalkan / mewariskan",
        audioToSpeak = "留下",
        pictureOptions = listOf(
            PictureOption("u93_s3_p2_opt1_1", "meninggalkan / mewariskan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u93_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u93_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u93_s3_p2_opt1_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u93_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Leluhur mewariskan kebijaksanaan budaya yang sangat berharga bagi generasi kita.",
        targetHanzi = "祖先 为 我们 留下 了 极其 宝贵 的 文化 财富 。",
        targetPinyin = "Zǔxiān wèi wǒmen liúxia le jíqí bǎoguì de wénhuà cáifù .",
        wordChips = listOf("祖先:Zǔxiān", "为:wèi", "我们:wǒmen", "留下:liúxia", "了:le", "极其:jíqí", "宝贵:bǎoguì", "的:de", "文化:wénhuà", "财富:cáifù", "。:."),
        correctAnswer = "祖先,为,我们,留下,了,极其,宝贵,的,文化,财富,。",
        audioToSpeak = "祖先为我们留下了极其宝贵的文化财富。"
    ),

    Exercise(
        id = "u93_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s3_p2_m3_1", "留下", "liúxia", "meninggalkan / mewariskan"),
            MatchPairItem("u93_s3_p2_m3_2", "民族", "mínzú", "suku bangsa / etnis"),
            MatchPairItem("u93_s3_p2_m3_3", "祖先", "zǔxiān", "leluhur"),
            MatchPairItem("u93_s3_p2_m3_4", "服饰", "fúshì", "pakaian adat")
        )
    ),

    Exercise(
        id = "u93_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggalkan / mewariskan",
        sentenceWithBlank = "留下 (________)",
        targetHanzi = "留下",
        targetPinyin = "liúxia",
        correctAnswer = "liuxia",
        keyboardKeys = listOf("l", "i", "u", "x", "a", "e", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "留下"
    ),

    Exercise(
        id = "u93_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap suku bangsa memiliki pakaian adat dan tarian tradisional yang unik.",
        targetHanzi = "每 个 民族 都 具有 独特 的 服饰 和 舞蹈 。",
        targetPinyin = "Měi ge mínzú dōu jùyǒu dútè de fúshì hé wǔdǎo .",
        wordChips = listOf("每:Měi", "个:ge", "民族:mínzú", "都:dōu", "具有:jùyǒu", "独特:dútè", "的:de", "服饰:fúshì", "和:hé", "舞蹈:wǔdǎo", "。:."),
        correctAnswer = "每,个,民族,都,具有,独特,的,服饰,和,舞蹈,。",
        illustrationRes = 0,
        audioToSpeak = "每个民族都具有独特的服饰和舞蹈。"
    ),

    Exercise(
        id = "u93_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 场 民俗 表演 给 外国 游客 留下 了 深刻 印象 。",
        targetPinyin = "Zhè chǎng mínsú biǎoyǎn gěi wàiguó yóukè liúxia le shēnkè yìnxiàng .",
        targetTranslation = "Pertunjukan tradisi rakyat ini meninggalkan kesan mendalam bagi wisatawan asing.",
        correctAnswer = "Zhè chǎng mínsú biǎoyǎn gěi wàiguó yóukè liúxia le shēnkè yìnxiàng .\n这 场 民俗 表演 给 外国 游客 留下 了 深刻 印象 。",
        options = listOf(
            "Zhè chǎng mínsú biǎoyǎn gěi wàiguó yóukè liúxia le shēnkè yìnxiàng .\n这 场 民俗 表演 给 外国 游客 留下 了 深刻 印象 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "这场民俗表演给外国游客留下了深刻印象。"
    ),

    Exercise(
        id = "u93_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民族",
        targetPinyin = "mínzú",
        targetTranslation = "suku bangsa / etnis",
        correctAnswer = "suku bangsa / etnis",
        audioToSpeak = "民族",
        pictureOptions = listOf(
            PictureOption("u93_s3_p2_opt7_1", "suku bangsa / etnis", "", R.drawable.art_rel_couple, true),
            PictureOption("u93_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u93_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u93_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u93_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suku bangsa / etnis",
        sentenceWithBlank = "民族 (________)",
        targetHanzi = "民族",
        targetPinyin = "mínzú",
        correctAnswer = "minzu",
        keyboardKeys = listOf("m", "i", "n", "z", "u", "a", "e", "o", "g", "b", "d", "s"),
        audioToSpeak = "民族"
    ),

    Exercise(
        id = "u93_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musik tradisional etnis ini mencerminkan semangat persatuan dan kegigihan rakyatnya.",
        targetHanzi = "民族 传统 音乐 体现 了 团结 进取 的 精神 。",
        targetPinyin = "Mínzú chuántǒng yīnyuè tǐxiàn le tuánjié jìnqǔ de jīngshén .",
        wordChips = listOf("民族:Mínzú", "传统:chuántǒng", "音乐:yīnyuè", "体现:tǐxiàn", "了:le", "团结:tuánjié", "进取:jìnqǔ", "的:de", "精神:jīngshén", "。:."),
        correctAnswer = "民族,传统,音乐,体现,了,团结,进取,的,精神,。",
        audioToSpeak = "民族传统音乐体现了团结进取的精神。"
    ),

    Exercise(
        id = "u93_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s3_p2_m10_1", "留下", "liúxia", "mewariskan"),
            MatchPairItem("u93_s3_p2_m10_2", "民族", "mínzú", "bangsa / etnis"),
            MatchPairItem("u93_s3_p2_m10_3", "民俗", "mínsú", "tradisi rakyat"),
            MatchPairItem("u93_s3_p2_m10_4", "精神", "jīngshén", "semangat / jiwa")
        )
    )
)
