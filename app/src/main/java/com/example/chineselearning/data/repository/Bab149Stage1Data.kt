package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage1Part1Exercises = listOf(
    Exercise(
        id = "u149_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长久",
        targetPinyin = "chángjiǔ",
        targetTranslation = "tahan lama / langgeng",
        correctAnswer = "tahan lama / langgeng",
        audioToSpeak = "长久",
        pictureOptions = listOf(
            PictureOption("u149_s1_p1_opt1_1", "tahan lama / langgeng", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u149_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerja sama yang didasari saling percaya pasti dapat bertahan lama.",
        targetHanzi = "建立 在 信任 上 的 合作 才能 长久 。",
        targetPinyin = "Jiànlì zài xìnrèn shàng de hézuò cáinéng chángjiǔ .",
        wordChips = listOf("建立:Jiànlì", "在:zài", "信任:xìnrèn", "上:shàng", "的:de", "合作:hézuò", "才能:cáinéng", "长久:chángjiǔ", "。:."),
        correctAnswer = "建立,在,信任,上,的,合作,才能,长久,。",
        audioToSpeak = "建立在信任上的合作才能长久。"
    ),

    Exercise(
        id = "u149_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s1_p1_m3_1", "长久", "chángjiǔ", "tahan lama / langgeng"),
            MatchPairItem("u149_s1_p1_m3_2", "成分", "chéngfèn", "komponen / kandungan"),
            MatchPairItem("u149_s1_p1_m3_3", "道理", "dàolǐ", "prinsip / akal sehat"),
            MatchPairItem("u149_s1_p1_m3_4", "分布", "fēnbù", "tersebar / distribusi")
        )
    ),

    Exercise(
        id = "u149_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahan lama / langgeng",
        sentenceWithBlank = "长久 (________)",
        targetHanzi = "长久",
        targetPinyin = "chángjiǔ",
        correctAnswer = "changjiu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "u", "e", "f", "d", "o"),
        audioToSpeak = "长久"
    ),

    Exercise(
        id = "u149_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum membeli makanan, saya terbiasa memeriksa tabel kandungan gizinya.",
        targetHanzi = "买 食品 前 ， 我 习惯 查看 营养 成分 表 。",
        targetPinyin = "Mǎi shípǐn qián , wǒ xíguàn chákàn yíngyǎng chéngfèn biǎo .",
        wordChips = listOf("买:Mǎi", "食品:shípǐn", "前:qián", "，:,", "我:wǒ", "习惯:xíguàn", "查看:chákàn", "营养:yíngyǎng", "成分:chéngfèn", "表:biǎo", "。:."),
        correctAnswer = "买,食品,前,，,我,习惯,查看,营养,成分,表,。",
        illustrationRes = 0,
        audioToSpeak = "买食品前，我习惯查看营养成分表。"
    ),

    Exercise(
        id = "u149_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 长久 来 看 ， 保护 生态 环境 造福 子孙 后代 。",
        targetPinyin = "Cóng chángjiǔ lái kàn , bǎohù shēngtài huánjìng zàofú zǐsūn hòudài .",
        targetTranslation = "Dilihat dalam jangka panjang, menjaga lingkungan ekologi membawa manfaat bagi generasi mendatang.",
        correctAnswer = "Cóng chángjiǔ lái kàn , bǎohù shēngtài huánjìng zàofú zǐsūn hòudài .\n从 长久 来 看 ， 保护 生态 环境 造福 子孙 后代 。",
        options = listOf(
            "Cóng chángjiǔ lái kàn , bǎohù shēngtài huánjìng zàofú zǐsūn hòudài .\n从 长久 来 看 ， 保护 生态 环境 造福 子孙 后代 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "从长久来看，保护生态环境造福子孙后代。"
    ),

    Exercise(
        id = "u149_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成分",
        targetPinyin = "chéngfèn",
        targetTranslation = "komponen / kandungan",
        correctAnswer = "komponen / kandungan",
        audioToSpeak = "成分",
        pictureOptions = listOf(
            PictureOption("u149_s1_p1_opt7_1", "komponen / kandungan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u149_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u149_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u149_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komponen / kandungan",
        sentenceWithBlank = "成分 (________)",
        targetHanzi = "成分",
        targetPinyin = "chéngfèn",
        correctAnswer = "chengfen",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "f", "a", "j", "i", "u", "d", "o"),
        audioToSpeak = "成分"
    ),

    Exercise(
        id = "u149_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Analisis laboratorium berhasil menemukan komponen utama obat herbal ini.",
        targetHanzi = "实验 查明 了 这 种 草药 的 主要 成分 。",
        targetPinyin = "Shíyàn chámíng le zhè zhǒng cǎoyào de zhǔyào chéngfèn .",
        wordChips = listOf("实验:Shíyàn", "查明:chámíng", "了:le", "这:zhè", "种:zhǒng", "草药:cǎoyào", "的:de", "主要:zhǔyào", "成分:chéngfèn", "。:."),
        correctAnswer = "实验,查明,了,这,种,草药,的,主要,成分,。",
        audioToSpeak = "实验查明了这种草药的主要成分。"
    ),

    Exercise(
        id = "u149_s1_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "句子 的 基本 成分 包括 主语 、 谓语 和 宾语 。",
        targetPinyin = "Jùzi de jīběn chéngfèn bāokuò zhǔyǔ , wèiyǔ hé bīnyǔ .",
        targetTranslation = "Komponen dasar sebuah kalimat mencakup subjek, predikat, dan objek.",
        correctAnswer = "Jùzi de jīběn chéngfèn bāokuò zhǔyǔ , wèiyǔ hé bīnyǔ .\n句子 的 基本 成分 包括 主语 、 谓语 和 宾语 。",
        options = listOf(
            "Jùzi de jīběn chéngfèn bāokuò zhǔyǔ , wèiyǔ hé bīnyǔ .\n句子 的 基本 成分 包括 主语 、 谓语 和 宾语 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "句子的基本成分包括主语、谓语和宾语。"
    )
)

val bab149Stage1Part2Exercises = listOf(
    Exercise(
        id = "u149_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道理",
        targetPinyin = "dàolǐ",
        targetTranslation = "prinsip / akal sehat",
        correctAnswer = "prinsip / akal sehat",
        audioToSpeak = "道理",
        pictureOptions = listOf(
            PictureOption("u149_s1_p2_opt1_1", "prinsip / akal sehat", "", R.drawable.art_log_question, true),
            PictureOption("u149_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u149_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s1_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u149_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cerita fabel singkat ini mengandung prinsip kehidupan yang sangat mendalam.",
        targetHanzi = "这 个 短 故事 蕴含 着 深刻 的 道理 。",
        targetPinyin = "Zhè ge duǎn gùshi yùnhán zhe shēnkè de dàolǐ .",
        wordChips = listOf("这:Zhè", "个:ge", "短:duǎn", "故事:gùshi", "蕴含:yùnhán", "着:zhe", "深刻:shēnkè", "的:de", "道理:dàolǐ", "。:."),
        correctAnswer = "这,个,短,故事,蕴含,着,深刻,的,道理,。",
        audioToSpeak = "这个短故事蕴含着深刻的道理。"
    ),

    Exercise(
        id = "u149_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s1_p2_m3_1", "道理", "dàolǐ", "prinsip / akal sehat"),
            MatchPairItem("u149_s1_p2_m3_2", "分布", "fēnbù", "tersebar / distribusi"),
            MatchPairItem("u149_s1_p2_m3_3", "长久", "chángjiǔ", "tahan lama"),
            MatchPairItem("u149_s1_p2_m3_4", "成分", "chéngfèn", "komponen")
        )
    ),

    Exercise(
        id = "u149_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prinsip / akal sehat",
        sentenceWithBlank = "道理 (________)",
        targetHanzi = "道理",
        targetPinyin = "dàolǐ",
        correctAnswer = "daoli",
        keyboardKeys = listOf("d", "a", "o", "l", "i", "f", "e", "n", "b", "u", "c", "g"),
        audioToSpeak = "道理"
    ),

    Exercise(
        id = "u149_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peta ini memperlihatkan sebaran hutan tropis di berbagai belahan dunia.",
        targetHanzi = "这 张 地图 显示 了 热带 雨林 的 分布 。",
        targetPinyin = "Zhè zhāng dìtú xiǎnshì le rèdài yǔlín de fēnbù .",
        wordChips = listOf("这:Zhè", "张:zhāng", "地图:dìtú", "显示:xiǎnshì", "了:le", "热带:rèdài", "雨林:yǔlín", "的:de", "分布:fēnbù", "。:."),
        correctAnswer = "这,张,地图,显示,了,热带,雨林,的,分布,。",
        illustrationRes = 0,
        audioToSpeak = "这张地图显示了热带雨林的分布。"
    ),

    Exercise(
        id = "u149_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 刚才 分析 得 很 有 道理 ， 大家 都 表示 赞同 。",
        targetPinyin = "Nǐ gāngcái fēnxī de hěn yǒu dàolǐ , dàjiā dōu biǎoshì zàntóng .",
        targetTranslation = "Analisismu barusan sangat masuk akal, semua orang menyatakan setuju.",
        correctAnswer = "Nǐ gāngcái fēnxī de hěn yǒu dàolǐ , dàjiā dōu biǎoshì zàntóng .\n你 刚才 分析 得 很 有 道理 ， 大家 都 表示 赞同 。",
        options = listOf(
            "Nǐ gāngcái fēnxī de hěn yǒu dàolǐ , dàjiā dōu biǎoshì zàntóng .\n你 刚才 分析 得 很 有 道理 ， 大家 都 表示 赞同 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "你刚才分析得很有道理，大家都表示赞同。"
    ),

    Exercise(
        id = "u149_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分布",
        targetPinyin = "fēnbù",
        targetTranslation = "tersebar / distribusi",
        correctAnswer = "tersebar / distribusi",
        audioToSpeak = "分布",
        pictureOptions = listOf(
            PictureOption("u149_s1_p2_opt7_1", "tersebar / distribusi", "", R.drawable.art_tour_travel, true),
            PictureOption("u149_s1_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u149_s1_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u149_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersebar / distribusi",
        sentenceWithBlank = "分布 (________)",
        targetHanzi = "分布",
        targetPinyin = "fēnbù",
        correctAnswer = "fenbu",
        keyboardKeys = listOf("f", "e", "n", "b", "u", "d", "a", "o", "l", "i", "c", "g"),
        audioToSpeak = "分布"
    ),

    Exercise(
        id = "u149_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taman kota tersebar merata di berbagai sudut lingkungan pemukiman.",
        targetHanzi = "城市 公园 均匀 分布 在 社区 周围 。",
        targetPinyin = "Chéngshì gōngyuán jūnyún fēnbù zài shèqū zhōuwéi .",
        wordChips = listOf("城市:Chéngshì", "公园:gōngyuán", "均匀:jūnyún", "分布:fēnbù", "在:zài", "社区:shèqū", "周围:zhōuwéi", "。:."),
        correctAnswer = "城市,公园,均匀,分布,在,社区,周围,。",
        audioToSpeak = "城市公园均匀分布在社区周围。"
    ),

    Exercise(
        id = "u149_s1_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "了解 人口 分布 规律 对 城市 规划 非常 有 帮助 。",
        targetPinyin = "Liǎojiě rénkǒu fēnbù guīlǜ duì chéngshì guīhuà fēicháng yǒu bāngzhù .",
        targetTranslation = "Memahami pola distribusi penduduk sangat membantu bagi perencanaan kota.",
        correctAnswer = "Liǎojiě rénkǒu fēnbù guīlǜ duì chéngshì guīhuà fēicháng yǒu bāngzhù .\n了解 人口 分布 规律 对 城市 规划 非常 有 帮助 。",
        options = listOf(
            "Liǎojiě rénkǒu fēnbù guīlǜ duì chéngshì guīhuà fēicháng yǒu bāngzhù .\n了解 人口 分布 规律 对 城市 规划 非常 有 帮助 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "了解人口分布规律对城市规划非常有帮助。"
    )
)
