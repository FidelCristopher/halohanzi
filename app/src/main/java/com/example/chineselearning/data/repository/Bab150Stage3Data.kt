package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage3Part1Exercises = listOf(
    Exercise(
        id = "u150_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻易",
        targetPinyin = "qīngyì",
        targetTranslation = "dengan mudah",
        correctAnswer = "dengan mudah",
        audioToSpeak = "轻易",
        pictureOptions = listOf(
            PictureOption("u150_s3_p1_opt1_1", "dengan mudah", "", R.drawable.art_sport_running, true),
            PictureOption("u150_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s3_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u150_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghadapi kegagalan dalam eksperimen, kita tidak boleh menyerah dengan mudah.",
        targetHanzi = "面对 实验 失败 ， 我们 绝不 轻易 放弃 。",
        targetPinyin = "Miànduì shíyàn shībài , wǒmen juébù qīngyì fàngqì .",
        wordChips = listOf("面对:Miànduì", "实验:shíyàn", "失败:shībài", "，:,", "我们:wǒmen", "绝不:juébù", "轻易:qīngyì", "放弃:fàngqì", "。:."),
        correctAnswer = "面对,实验,失败,，,我们,绝不,轻易,放弃,。",
        audioToSpeak = "面对实验失败，我们绝不轻易放弃。"
    ),

    Exercise(
        id = "u150_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s3_p1_m3_1", "轻易", "qīngyì", "dengan mudah"),
            MatchPairItem("u150_s3_p1_m3_2", "设计", "shèjì", "merancang / desain"),
            MatchPairItem("u150_s3_p1_m3_3", "思考", "sīkǎo", "berpikir mendalam"),
            MatchPairItem("u150_s3_p1_m3_4", "思维", "sīwéi", "pola pikir / pemikiran")
        )
    ),

    Exercise(
        id = "u150_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan mudah",
        sentenceWithBlank = "轻易 (________)",
        targetHanzi = "轻易",
        targetPinyin = "qīngyì",
        correctAnswer = "qingyi",
        keyboardKeys = listOf("q", "i", "n", "g", "y", "s", "h", "e", "j", "k", "a", "o"),
        audioToSpeak = "轻易"
    ),

    Exercise(
        id = "u150_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desain antarmuka aplikasi ini sederhana, segar, dan sangat ramah bagi pengguna baru.",
        targetHanzi = "这 款 软件 的 界面 设计 非常 清新 。",
        targetPinyin = "Zhè kuǎn ruǎnjiàn de jièmiàn shèjì fēicháng qīngxīn .",
        wordChips = listOf("这:Zhè", "款:kuǎn", "软件:ruǎnjiàn", "的:de", "界面:jièmiàn", "设计:shèjì", "非常:fēicháng", "清新:qīngxīn", "。:."),
        correctAnswer = "这,款,软件,的,界面,设计,非常,清新,。",
        illustrationRes = 0,
        audioToSpeak = "这款软件的界面设计非常清新。"
    ),

    Exercise(
        id = "u150_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成功 来之不易 ， 没有 谁 能 轻易 获得 卓越 成就 。",
        targetPinyin = "Chénggōng láizhībúyì , méiyǒu shéi néng qīngyì huòdé zhuóyuè chéngjiù .",
        targetTranslation = "Kesuksesan tidak datang begitu saja, tiada seorang pun dapat dengan mudah meraih prestasi gemilang.",
        correctAnswer = "Chénggōng láizhībúyì , méiyǒu shéi néng qīngyì huòdé zhuóyuè chéngjiù .\n成功 来之不易 ， 没有 谁 能 轻易 获得 卓越 成就 。",
        options = listOf(
            "Chénggōng láizhībúyì , méiyǒu shéi néng qīngyì huòdé zhuóyuè chéngjiù .\n成功 来之不易 ， 没有 谁 能 轻易 获得 卓越 成就 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "成功来之不易，没有谁能轻易获得卓越成就。"
    ),

    Exercise(
        id = "u150_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设计",
        targetPinyin = "shèjì",
        targetTranslation = "merancang / desain",
        correctAnswer = "merancang / desain",
        audioToSpeak = "设计",
        pictureOptions = listOf(
            PictureOption("u150_s3_p1_opt7_1", "merancang / desain", "", R.drawable.art_hobby_painting, true),
            PictureOption("u150_s3_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u150_s3_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u150_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u150_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merancang / desain",
        sentenceWithBlank = "设计 (________)",
        targetHanzi = "设计",
        targetPinyin = "shèjì",
        correctAnswer = "sheji",
        keyboardKeys = listOf("s", "h", "e", "j", "i", "q", "n", "g", "y", "k", "a", "o"),
        audioToSpeak = "设计"
    ),

    Exercise(
        id = "u150_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Arsitek merancang perpustakaan ramah lingkungan dengan pencahayaan alami.",
        targetHanzi = "建筑师 设计 了 一 座 绿色 图书馆 。",
        targetPinyin = "Jiànzhùshī shèjì le yí zuò lǜsè túshūguǎn .",
        wordChips = listOf("建筑师:Jiànzhùshī", "设计:shèjì", "了:le", "一:yí", "座:zuò", "绿色:lǜsè", "图书馆:túshūguǎn", "。:."),
        correctAnswer = "建筑师,设计,了,一,座,绿色,图书馆,。",
        audioToSpeak = "建筑师设计了一座绿色图书馆。"
    ),

    Exercise(
        id = "u150_s3_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "优秀 的 产品 设计 总是 从 用户 真实 需求 出发 。",
        targetPinyin = "Yōuxiù de chǎnpǐn shèjì zǒngshì cóng yònghù zhēnshí xūqiú chūfā .",
        targetTranslation = "Desain produk yang unggul selalu berangkat dari kebutuhan nyata pengguna.",
        correctAnswer = "Yōuxiù de chǎnpǐn shèjì zǒngshì cóng yònghù zhēnshí xūqiú chūfā .\n优秀 的 产品 设计 总是 从 用户 真实 需求 出发 。",
        options = listOf(
            "Yōuxiù de chǎnpǐn shèjì zǒngshì cóng yònghù zhēnshí xūqiú chūfā .\n优秀 的 产品 设计 总是 从 用户 真实 需求 出发 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "优秀的产品设计总是从用户真实需求出发。"
    )
)

val bab150Stage3Part2Exercises = listOf(
    Exercise(
        id = "u150_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思考",
        targetPinyin = "sīkǎo",
        targetTranslation = "berpikir mendalam",
        correctAnswer = "berpikir mendalam",
        audioToSpeak = "思考",
        pictureOptions = listOf(
            PictureOption("u150_s3_p2_opt1_1", "berpikir mendalam", "", R.drawable.art_log_question, true),
            PictureOption("u150_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u150_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s3_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u150_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menghadapi masalah sulit, berhentilah sejenak untuk berpikir dari sudut lain.",
        targetHanzi = "遇到 难题 时 ， 换 个 角度 仔细 思考 。",
        targetPinyin = "Yùdào nántí shí , huàn ge jiǎodù zǐxì sīkǎo .",
        wordChips = listOf("遇到:Yùdào", "难题:nántí", "时:shí", "，:,", "换:huàn", "个:ge", "角度:jiǎodù", "仔细:zǐxì", "思考:sīkǎo", "。:."),
        correctAnswer = "遇到,难题,时,，,换,个,角度,仔细,思考,。",
        audioToSpeak = "遇到难题时，换个角度仔细思考。"
    ),

    Exercise(
        id = "u150_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s3_p2_m3_1", "思考", "sīkǎo", "berpikir mendalam"),
            MatchPairItem("u150_s3_p2_m3_2", "思维", "sīwéi", "pola pikir / pemikiran"),
            MatchPairItem("u150_s3_p2_m3_3", "轻易", "qīngyì", "dengan mudah"),
            MatchPairItem("u150_s3_p2_m3_4", "设计", "shèjì", "merancang / desain")
        )
    ),

    Exercise(
        id = "u150_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpikir mendalam",
        sentenceWithBlank = "思考 (________)",
        targetHanzi = "思考",
        targetPinyin = "sīkǎo",
        correctAnswer = "sikao",
        keyboardKeys = listOf("s", "i", "k", "a", "o", "w", "e", "q", "n", "g", "h", "j"),
        audioToSpeak = "思考"
    ),

    Exercise(
        id = "u150_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pola pikir kreatif membantu kita menemukan solusi yang tidak terpikirkan sebelumnya.",
        targetHanzi = "创新 思维 帮助 我们 找到 全新 解决 办法 。",
        targetPinyin = "Chuàngxīn sīwéi bāngzhù wǒmen zhǎodào quánxīn jiějué bànfǎ .",
        wordChips = listOf("创新:Chuàngxīn", "思维:sīwéi", "帮助:bāngzhù", "我们:wǒmen", "找到:zhǎodào", "全新:quánxīn", "解决:jiějué", "办法:bànfǎ", "。:."),
        correctAnswer = "创新,思维,帮助,我们,找到,全新,解决,办法,。",
        illustrationRes = 0,
        audioToSpeak = "创新思维帮助我们找到全新解决办法。"
    ),

    Exercise(
        id = "u150_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "独立 思考 是 大学 教育 最 重要 的 培养 目标 之一 。",
        targetPinyin = "Dúlì sīkǎo shì dàxué jiàoyù zuì zhòngyào de péiyǎng mùbiāo zhīyī .",
        targetTranslation = "Berpikir mandiri adalah salah satu tujuan pembinaan terpenting pendidikan universitas.",
        correctAnswer = "Dúlì sīkǎo shì dàxué jiàoyù zuì zhòngyào de péiyǎng mùbiāo zhīyī .\n独立 思考 是 大学 教育 最 重要 的 培养 目标 之一 。",
        options = listOf(
            "Dúlì sīkǎo shì dàxué jiàoyù zuì zhòngyào de péiyǎng mùbiāo zhīyī .\n独立 思考 是 大学 教育 最 重要 的 培养 目标 之一 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "独立思考是大学教育最重要的培养目标之一。"
    ),

    Exercise(
        id = "u150_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思维",
        targetPinyin = "sīwéi",
        targetTranslation = "pola pikir / pemikiran",
        correctAnswer = "pola pikir / pemikiran",
        audioToSpeak = "思维",
        pictureOptions = listOf(
            PictureOption("u150_s3_p2_opt7_1", "pola pikir / pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u150_s3_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u150_s3_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s3_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u150_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pola pikir / pemikiran",
        sentenceWithBlank = "思维 (________)",
        targetHanzi = "思维",
        targetPinyin = "sīwéi",
        correctAnswer = "siwei",
        keyboardKeys = listOf("s", "i", "w", "e", "k", "a", "o", "q", "n", "g", "h", "j"),
        audioToSpeak = "思维"
    ),

    Exercise(
        id = "u150_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menggambar peta pikiran membuat gagasan yang rumit menjadi sangat jelas.",
        targetHanzi = "画 思维 导图 让 复杂 思路 变 清晰 。",
        targetPinyin = "Huà sīwéi dǎotú ràng fùzá sīlù biàn qīngxī .",
        wordChips = listOf("画:Huà", "思维:sīwéi", "导图:dǎotú", "让:ràng", "复杂:fùzá", "思路:sīlù", "变:biàn", "清晰:qīngxī", "。:."),
        correctAnswer = "画,思维,导图,让,复杂,思路,变,清晰,。",
        audioToSpeak = "画思维导图让复杂思路变清晰。"
    ),

    Exercise(
        id = "u150_s3_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 与 不同 背景 的 人 交流 能 拓宽 思维 方式 。",
        targetPinyin = "Duō yǔ bùtóng bèijǐng de rén jiāoliú néng tuòkuān sīwéi fāngshì .",
        targetTranslation = "Sering berinteraksi dengan orang berlatar belakang berbeda dapat memperluas pola pikir.",
        correctAnswer = "Duō yǔ bùtóng bèijǐng de rén jiāoliú néng tuòkuān sīwéi fāngshì .\n多 与 不同 背景 的 人 交流 能 拓宽 思维 方式 。",
        options = listOf(
            "Duō yǔ bùtóng bèijǐng de rén jiāoliú néng tuòkuān sīwéi fāngshì .\n多 与 不同 背景 的 人 交流 能 拓宽 思维 方式 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "多与不同背景的人交流能拓宽思维方式。"
    )
)
