package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage2Part1Exercises = listOf(
    Exercise(
        id = "u166_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单独",
        targetPinyin = "dāndú",
        targetTranslation = "sendirian / terpisah",
        correctAnswer = "sendirian / terpisah",
        audioToSpeak = "单独",
        pictureOptions = listOf(
            PictureOption("u166_s2_p1_opt1_1", "sendirian / terpisah", "", R.drawable.art_person_single, true),
            PictureOption("u166_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u166_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u166_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u166_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "范围",
        targetPinyin = "fànwéi",
        targetTranslation = "cakupan / jangkauan",
        correctAnswer = "cakupan / jangkauan",
        audioToSpeak = "范围",
        pictureOptions = listOf(
            PictureOption("u166_s2_p1_opt2_1", "cakupan / jangkauan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u166_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u166_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u166_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u166_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s2_p1_m3_1", "单独", "dāndú", "sendirian / terpisah"),
            MatchPairItem("u166_s2_p1_m3_2", "范围", "fànwéi", "cakupan / jangkauan"),
            MatchPairItem("u166_s2_p1_m3_3", "故乡", "gùxiāng", "kampung halaman"),
            MatchPairItem("u166_s2_p1_m3_4", "广场", "guǎngchǎng", "alun-alun / plaza")
        )
    ),

    Exercise(
        id = "u166_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendirian / terpisah",
        sentenceWithBlank = "单独 (________)",
        targetHanzi = "单独",
        targetPinyin = "dāndú",
        correctAnswer = "dandu",
        keyboardKeys = listOf("d", "a", "n", "u", "f", "w", "e", "i", "g", "x", "c", "h"),
        audioToSpeak = "单独"
    ),

    Exercise(
        id = "u166_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cakupan / jangkauan",
        sentenceWithBlank = "范围 (________)",
        targetHanzi = "范围",
        targetPinyin = "fànwéi",
        correctAnswer = "fanwei",
        keyboardKeys = listOf("f", "a", "n", "w", "e", "i", "d", "u", "g", "x", "c", "h"),
        audioToSpeak = "范围"
    ),

    Exercise(
        id = "u166_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 自习室 为 读者 提供 了 单独 的 静音 座位 。",
        targetPinyin = "Zhè jiān zìxíshì wèi dúzhě tígōng le dāndú de jìngyīn zuòwèi .",
        targetTranslation = "Ruang belajar ini menyediakan kursi tenang terpisah bagi para pembaca.",
        correctAnswer = "Zhè jiān zìxíshì wèi dúzhě tígōng le dāndú de jìngyīn zuòwèi .\n这 间 自习室 为 读者 提供 了 单独 的 静音 座位 。",
        options = listOf(
            "Zhè jiān zìxíshì wèi dúzhě tígōng le dāndú de jìngyīn zuòwèi .\n这 间 自习室 为 读者 提供 了 单独 的 静音 座位 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "这间自习室为读者提供了单独的静音座位。"
    ),

    Exercise(
        id = "u166_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "免费 无线 网络 已经 覆盖 了 整个 公园 的 活动 范围 。",
        targetPinyin = "Miǎnfèi wúxiàn wǎngluò yǐjīng fùgài le zhěnggè gōngyuán de huódòng fànwéi .",
        targetTranslation = "Jaringan nirkabel gratis sudah menjangkau seluruh cakupan area aktivitas taman.",
        correctAnswer = "Miǎnfèi wúxiàn wǎngluò yǐjīng fùgài le zhěnggè gōngyuán de huódòng fànwéi .\n免费 无线 网络 已经 覆盖 了 整个 公园 的 活动 范围 。",
        options = listOf(
            "Miǎnfèi wúxiàn wǎngluò yǐjīng fùgài le zhěnggè gōngyuán de huódòng fànwéi .\n免费 无线 网络 已经 覆盖 了 整个 公园 的 活动 范围 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "免费无线网络已经覆盖了整个公园的活动范围。"
    ),

    Exercise(
        id = "u166_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangkauan layanan perpustakaan keliling ini meliputi sepuluh desa sekitar.",
        targetHanzi = "流动 图书馆 的 服务 范围 涵盖 十 个 村 。",
        targetPinyin = "Liúdòng túshūguǎn de fúwù fànwéi hángài shí ge cūn .",
        wordChips = listOf("流动:Liúdòng", "图书馆:túshūguǎn", "的:de", "服务:fúwù", "范围:fànwéi", "涵盖:hángài", "十:shí", "个:ge", "村:cūn", "。:."),
        correctAnswer = "流动,图书馆,的,服务,范围,涵盖,十,个,村,。",
        illustrationRes = 0,
        audioToSpeak = "流动图书馆的服务范围涵盖十个村。"
    ),

    Exercise(
        id = "u166_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang ia sudah mampu mengerjakan tugas desain secara mandiri sendirian.",
        targetHanzi = "她 现在 已经 能够 单独 完成 设计 任务 。",
        targetPinyin = "Tā xiànzài yǐjīng nénggòu dāndú wánchéng shèjì rènwu .",
        wordChips = listOf("她:Tā", "现在:xiànzài", "已经:yǐjīng", "能够:nénggòu", "单独:dāndú", "完成:wánchéng", "设计:shèjì", "任务:rènwu", "。:."),
        correctAnswer = "她,现在,已经,能够,单独,完成,设计,任务,。",
        audioToSpeak = "她现在已经能够单独完成设计任务。"
    ),

    Exercise(
        id = "u166_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertanyaan ini masih berada di dalam cakupan silabus ujian kita.",
        targetHanzi = "这 道 题 完全 在 考试 大纲 范围 内 。",
        targetPinyin = "Zhè dào tí wánquán zài kǎoshì dàgāng fànwéi nèi .",
        wordChips = listOf("这:Zhè", "道:dào", "题:tí", "完全:wánquán", "在:zài", "考试:kǎoshì", "大纲:dàgāng", "范围:fànwéi", "内:nèi", "。:."),
        correctAnswer = "这,道,题,完全,在,考试,大纲,范围,内,。",
        audioToSpeak = "这道题完全在考试大纲范围内。"
    )
)

val bab166Stage2Part2Exercises = listOf(
    Exercise(
        id = "u166_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故乡",
        targetPinyin = "gùxiāng",
        targetTranslation = "kampung halaman",
        correctAnswer = "kampung halaman",
        audioToSpeak = "故乡",
        pictureOptions = listOf(
            PictureOption("u166_s2_p2_opt1_1", "kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u166_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u166_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u166_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广场",
        targetPinyin = "guǎngchǎng",
        targetTranslation = "alun-alun / plaza",
        correctAnswer = "alun-alun / plaza",
        audioToSpeak = "广场",
        pictureOptions = listOf(
            PictureOption("u166_s2_p2_opt2_1", "alun-alun / plaza", "", R.drawable.art_sun_morning, true),
            PictureOption("u166_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u166_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u166_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u166_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s2_p2_m3_1", "故乡", "gùxiāng", "kampung halaman"),
            MatchPairItem("u166_s2_p2_m3_2", "广场", "guǎngchǎng", "alun-alun / plaza"),
            MatchPairItem("u166_s2_p2_m3_3", "单独", "dāndú", "sendirian / terpisah"),
            MatchPairItem("u166_s2_p2_m3_4", "范围", "fànwéi", "cakupan / jangkauan")
        )
    ),

    Exercise(
        id = "u166_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kampung halaman",
        sentenceWithBlank = "故乡 (________)",
        targetHanzi = "故乡",
        targetPinyin = "gùxiāng",
        correctAnswer = "guxiang",
        keyboardKeys = listOf("g", "u", "x", "i", "a", "n", "c", "h", "d", "f", "w", "e"),
        audioToSpeak = "故乡"
    ),

    Exercise(
        id = "u166_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alun-alun / plaza",
        sentenceWithBlank = "广场 (________)",
        targetHanzi = "广场",
        targetPinyin = "guǎngchǎng",
        correctAnswer = "guangchang",
        keyboardKeys = listOf("g", "u", "a", "n", "c", "h", "x", "i", "d", "f", "w", "e"),
        audioToSpeak = "广场"
    ),

    Exercise(
        id = "u166_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每逢 佳节 ， 游子 们 总是 格外 思念 远方 的 故乡 。",
        targetPinyin = "Měiféng jiājié , yóuzǐ men zǒngshì géwài sīniàn yuǎnfāng de gùxiāng .",
        targetTranslation = "Setiap tiba hari raya, para perantau selalu sangat merindukan kampung halaman di jauh sana.",
        correctAnswer = "Měiféng jiājié , yóuzǐ men zǒngshì géwài sīniàn yuǎnfāng de gùxiāng .\n每逢 佳节 ， 游子 们 总是 格外 思念 远方 的 故乡 。",
        options = listOf(
            "Měiféng jiājié , yóuzǐ men zǒngshì géwài sīniàn yuǎnfāng de gùxiāng .\n每逢 佳节 ， 游子 们 总是 格外 思念 远方 的 故乡 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "每逢佳节，游子们总是格外思念远方的故乡。"
    ),

    Exercise(
        id = "u166_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "傍晚 时分 ， 市民 们 喜欢 在 文化 广场 散步 锻炼 。",
        targetPinyin = "Bàngwǎn shífēn , shìmín men xǐhuan zài wénhuà guǎngchǎng sànbù duànliàn .",
        targetTranslation = "Menjelang petang, warga gemar berjalan santai dan berolahraga di alun-alun budaya.",
        correctAnswer = "Bàngwǎn shífēn , shìmín men xǐhuan zài wénhuà guǎngchǎng sànbù duànliàn .\n傍晚 时分 ， 市民 们 喜欢 在 文化 广场 散步 锻炼 。",
        options = listOf(
            "Bàngwǎn shífēn , shìmín men xǐhuan zài wénhuà guǎngchǎng sànbù duànliàn .\n傍晚 时分 ， 市民 们 喜欢 在 文化 广场 散步 锻炼 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "傍晚时分，市民们喜欢在文化广场散步锻炼。"
    ),

    Exercise(
        id = "u166_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kampung halamanku terletak di kota kecil berhawa sejuk di kaki gunung.",
        targetHanzi = "我 的 故乡 在 山脚 下 一 座 小城 。",
        targetPinyin = "Wǒ de gùxiāng zài shānjiǎo xià yí zuò xiǎochéng .",
        wordChips = listOf("我:Wǒ", "的:de", "故乡:gùxiāng", "在:zài", "山脚:shānjiǎo", "下:xià", "一:yí", "座:zuò", "小城:xiǎochéng", "。:."),
        correctAnswer = "我,的,故乡,在,山脚,下,一,座,小城,。",
        illustrationRes = 0,
        audioToSpeak = "我的故乡在山脚下一座小城。"
    ),

    Exercise(
        id = "u166_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa tahun terakhir kampung halaman kami mengalami perubahan pembangunan luar biasa.",
        targetHanzi = "近 几 年 故乡 发生 了 巨大 变化 。",
        targetPinyin = "Jìn jǐ nián gùxiāng fāshēng le jùdà biànhuà .",
        wordChips = listOf("近:Jìn", "几:jǐ", "年:nián", "故乡:gùxiāng", "发生:fāshēng", "了:le", "巨大:jùdà", "变化:biànhuà", "。:."),
        correctAnswer = "近,几,年,故乡,发生,了,巨大,变化,。",
        audioToSpeak = "近几年故乡发生了巨大变化。"
    ),

    Exercise(
        id = "u166_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini alun-alun pusat kota akan menggelar konser musik terbuka.",
        targetHanzi = "周末 市中心 广场 将 举办 露天 音乐会 。",
        targetPinyin = "Zhōumò shìzhōngxīn guǎngchǎng jiāng jǔbàn lùtiān yīnyuèhuì .",
        wordChips = listOf("周末:Zhōumò", "市中心:shìzhōngxīn", "广场:guǎngchǎng", "将:jiāng", "举办:jǔbàn", "露天:lùtiān", "音乐会:yīnyuèhuì", "。:."),
        correctAnswer = "周末,市中心,广场,将,举办,露天,音乐会,。",
        audioToSpeak = "周末市中心广场将举办露天音乐会。"
    )
)
