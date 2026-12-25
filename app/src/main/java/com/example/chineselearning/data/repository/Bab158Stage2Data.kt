package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage2Part1Exercises = listOf(
    Exercise(
        id = "u158_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导演",
        targetPinyin = "dǎoyǎn",
        targetTranslation = "sutradara / mengarahkan",
        correctAnswer = "sutradara / mengarahkan",
        audioToSpeak = "导演",
        pictureOptions = listOf(
            PictureOption("u158_s2_p1_opt1_1", "sutradara / mengarahkan", "", R.drawable.art_digi_camera, true),
            PictureOption("u158_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u158_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u158_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u158_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分类",
        targetPinyin = "fēnlèi",
        targetTranslation = "mengelompokkan",
        correctAnswer = "mengelompokkan",
        audioToSpeak = "分类",
        pictureOptions = listOf(
            PictureOption("u158_s2_p1_opt2_1", "mengelompokkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u158_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u158_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u158_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u158_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s2_p1_m3_1", "导演", "dǎoyǎn", "sutradara / mengarahkan"),
            MatchPairItem("u158_s2_p1_m3_2", "分类", "fēnlèi", "mengelompokkan"),
            MatchPairItem("u158_s2_p1_m3_3", "分手", "fēnshǒu", "berpisah / putus"),
            MatchPairItem("u158_s2_p1_m3_4", "分享", "fēnxiǎng", "berbagi")
        )
    ),

    Exercise(
        id = "u158_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sutradara / mengarahkan",
        sentenceWithBlank = "导演 (________)",
        targetHanzi = "导演",
        targetPinyin = "dǎoyǎn",
        correctAnswer = "daoyan",
        keyboardKeys = listOf("d", "a", "o", "y", "n", "f", "e", "l", "i", "s", "h", "u"),
        audioToSpeak = "导演"
    ),

    Exercise(
        id = "u158_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelompokkan",
        sentenceWithBlank = "分类 (________)",
        targetHanzi = "分类",
        targetPinyin = "fēnlèi",
        correctAnswer = "fenlei",
        keyboardKeys = listOf("f", "e", "n", "l", "i", "d", "a", "o", "y", "s", "h", "u"),
        audioToSpeak = "分类"
    ),

    Exercise(
        id = "u158_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 年轻 导演 的 纪录片 荣获 了 国际 大奖 。",
        targetPinyin = "Zhè wèi niánqīng dǎoyǎn de jìlùpiàn rónghuò le guójì dàjiǎng .",
        targetTranslation = "Film dokumenter sutradara muda ini meraih penghargaan besar internasional.",
        correctAnswer = "Zhè wèi niánqīng dǎoyǎn de jìlùpiàn rónghuò le guójì dàjiǎng .\n这 位 年轻 导演 的 纪录片 荣获 了 国际 大奖 。",
        options = listOf(
            "Zhè wèi niánqīng dǎoyǎn de jìlùpiàn rónghuò le guójì dàjiǎng .\n这 位 年轻 导演 的 纪录片 荣获 了 国际 大奖 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "这位年轻导演的纪录片荣获了国际大奖。"
    ),

    Exercise(
        id = "u158_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 办公室 的 文件 按 日期 分类 整理 好 。",
        targetPinyin = "Qǐng bǎ bàngōngshì de wénjiàn àn rìqī fēnlèi zhěnglǐ hǎo .",
        targetTranslation = "Harap kelompokkan dan rapikan berkas kantor berdasarkan tanggal.",
        correctAnswer = "Qǐng bǎ bàngōngshì de wénjiàn àn rìqī fēnlèi zhěnglǐ hǎo .\n请 把 办公室 的 文件 按 日期 分类 整理 好 。",
        options = listOf(
            "Qǐng bǎ bàngōngshì de wénjiàn àn rìqī fēnlèi zhěnglǐ hǎo .\n请 把 办公室 的 文件 按 日期 分类 整理 好 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "请把办公室的文件按日期分类整理好。"
    ),

    Exercise(
        id = "u158_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memilah sampah sesuai kategori membantu melindungi lingkungan kota.",
        targetHanzi = "做好 垃圾 分类 有利于 保护 环境 。",
        targetPinyin = "Zuòhǎo lājī fēnlèi yǒulìyú bǎohù huánjìng .",
        wordChips = listOf("做好:Zuòhǎo", "垃圾:lājī", "分类:fēnlèi", "有利于:yǒulìyú", "保护:bǎohù", "环境:huánjìng", "。:."),
        correctAnswer = "做好,垃圾,分类,有利于,保护,环境,。",
        illustrationRes = 0,
        audioToSpeak = "做好垃圾分类有利于保护环境。"
    ),

    Exercise(
        id = "u158_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sutradara sedang menjelaskan alur adegan pembuka kepada para pemain.",
        targetHanzi = "导演 正在 给 演员 讲解 开场 戏 。",
        targetPinyin = "Dǎoyǎn zhèngzài gěi yǎnyuán jiǎngjiě kāichǎng xì .",
        wordChips = listOf("导演:Dǎoyǎn", "正在:zhèngzài", "给:gěi", "演员:yǎnyuán", "讲解:jiǎngjiě", "开场:kāichǎng", "戏:xì", "。:."),
        correctAnswer = "导演,正在,给,演员,讲解,开场,戏,。",
        audioToSpeak = "导演正在给演员讲解开场戏。"
    ),

    Exercise(
        id = "u158_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perpustakaan mengelompokkan buku menurut bidang ilmu agar mudah dicari.",
        targetHanzi = "图书馆 按 学科 分类 摆放 图书 。",
        targetPinyin = "Túshūguǎn àn xuékē fēnlèi bǎifàng túshū .",
        wordChips = listOf("图书馆:Túshūguǎn", "按:àn", "学科:xuékē", "分类:fēnlèi", "摆放:bǎifàng", "图书:túshū", "。:."),
        correctAnswer = "图书馆,按,学科,分类,摆放,图书,。",
        audioToSpeak = "图书馆按学科分类摆放图书。"
    )
)

val bab158Stage2Part2Exercises = listOf(
    Exercise(
        id = "u158_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分手",
        targetPinyin = "fēnshǒu",
        targetTranslation = "berpisah / putus",
        correctAnswer = "berpisah / putus",
        audioToSpeak = "分手",
        pictureOptions = listOf(
            PictureOption("u158_s2_p2_opt1_1", "berpisah / putus", "", R.drawable.art_pos_out, true),
            PictureOption("u158_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u158_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u158_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u158_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分享",
        targetPinyin = "fēnxiǎng",
        targetTranslation = "berbagi",
        correctAnswer = "berbagi",
        audioToSpeak = "分享",
        pictureOptions = listOf(
            PictureOption("u158_s2_p2_opt2_1", "berbagi", "", R.drawable.art_two_friends, true),
            PictureOption("u158_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u158_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u158_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u158_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s2_p2_m3_1", "分手", "fēnshǒu", "berpisah / putus"),
            MatchPairItem("u158_s2_p2_m3_2", "分享", "fēnxiǎng", "berbagi"),
            MatchPairItem("u158_s2_p2_m3_3", "导演", "dǎoyǎn", "sutradara / mengarahkan"),
            MatchPairItem("u158_s2_p2_m3_4", "分类", "fēnlèi", "mengelompokkan")
        )
    ),

    Exercise(
        id = "u158_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpisah / putus",
        sentenceWithBlank = "分手 (________)",
        targetHanzi = "分手",
        targetPinyin = "fēnshǒu",
        correctAnswer = "fenshou",
        keyboardKeys = listOf("f", "e", "n", "s", "h", "o", "u", "x", "i", "a", "g", "d"),
        audioToSpeak = "分手"
    ),

    Exercise(
        id = "u158_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbagi",
        sentenceWithBlank = "分享 (________)",
        targetHanzi = "分享",
        targetPinyin = "fēnxiǎng",
        correctAnswer = "fenxiang",
        keyboardKeys = listOf("f", "e", "n", "x", "i", "a", "g", "s", "h", "o", "u", "d"),
        audioToSpeak = "分享"
    ),

    Exercise(
        id = "u158_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 结束 后 大家 在 车站 门口 挥手 分手 告别 。",
        targetPinyin = "Huìyì jiéshù hòu dàjiā zài chēzhàn ménkǒu huīshǒu fēnshǒu gàobié .",
        targetTranslation = "Setelah rapat usai, semua melambaikan tangan berpisah di depan pintu stasiun.",
        correctAnswer = "Huìyì jiéshù hòu dàjiā zài chēzhàn ménkǒu huīshǒu fēnshǒu gàobié .\n会议 结束 后 大家 在 车站 门口 挥手 分手 告别 。",
        options = listOf(
            "Huìyì jiéshù hòu dàjiā zài chēzhàn ménkǒu huīshǒu fēnshǒu gàobié .\n会议 结束 后 大家 在 车站 门口 挥手 分手 告别 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "会议结束后大家在车站门口挥手分手告别。"
    ),

    Exercise(
        id = "u158_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 乐于 与 团队 成员 分享 自己 的 项目 经验 。",
        targetPinyin = "Tā lèyú yǔ tuánduì chéngyuán fēnxiǎng zìjǐ de xiàngmù jīngyàn .",
        targetTranslation = "Ia senang berbagi pengalaman proyeknya dengan anggota tim.",
        correctAnswer = "Tā lèyú yǔ tuánduì chéngyuán fēnxiǎng zìjǐ de xiàngmù jīngyàn .\n她 乐于 与 团队 成员 分享 自己 的 项目 经验 。",
        options = listOf(
            "Tā lèyú yǔ tuánduì chéngyuán fēnxiǎng zìjǐ de xiàngmù jīngyàn .\n她 乐于 与 团队 成员 分享 自己 的 项目 经验 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "她乐于与团队成员分享自己的项目经验。"
    ),

    Exercise(
        id = "u158_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap hari Jumat sore kami mengadakan sesi berbagi pengetahuan di kantor.",
        targetHanzi = "每 周 五 下午 我们 都 举行 知识 分享 会 。",
        targetPinyin = "Měi zhōu wǔ xiàwǔ wǒmen dōu jǔxíng zhīshi fēnxiǎng huì .",
        wordChips = listOf("每:Měi", "周:zhōu", "五:wǔ", "下午:xiàwǔ", "我们:wǒmen", "都:dōu", "举行:jǔxíng", "知识:zhīshi", "分享:fēnxiǎng", "会:huì", "。:."),
        correctAnswer = "每,周,五,下午,我们,都,举行,知识,分享,会,。",
        illustrationRes = 0,
        audioToSpeak = "每周五下午我们都举行知识分享会。"
    ),

    Exercise(
        id = "u158_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski telah berpisah karena pindah kota, mereka tetap menjaga persahabatan.",
        targetHanzi = "虽然 分手 两 地 ， 他们 依然 保持 联系 。",
        targetPinyin = "Suīrán fēnshǒu liǎng dì , tāmen yīrán bǎochí liánxì .",
        wordChips = listOf("虽然:Suīrán", "分手:fēnshǒu", "两:liǎng", "地:dì", "，:,", "他们:tāmen", "依然:yīrán", "保持:bǎochí", "联系:liánxì", "。:."),
        correctAnswer = "虽然,分手,两,地,，,他们,依然,保持,联系,。",
        audioToSpeak = "虽然分手两地，他们依然保持联系。"
    ),

    Exercise(
        id = "u158_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih telah berbagi catatan bacaan yang sangat bermanfaat ini.",
        targetHanzi = "谢谢 你 分享 这 份 实用 的 读书 笔记 。",
        targetPinyin = "Xièxie nǐ fēnxiǎng zhè fèn shíyòng de dúshū bǐjì .",
        wordChips = listOf("谢谢:Xièxie", "你:nǐ", "分享:fēnxiǎng", "这:zhè", "份:fèn", "实用:shíyòng", "的:de", "读书:dúshū", "笔记:bǐjì", "。:."),
        correctAnswer = "谢谢,你,分享,这,份,实用,的,读书,笔记,。",
        audioToSpeak = "谢谢你分享这份实用的读书笔记。"
    )
)
