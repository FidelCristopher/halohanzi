package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage1Part1Exercises = listOf(
    Exercise(
        id = "u147_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必要",
        targetPinyin = "bìyào",
        targetTranslation = "diperlukan / perlu",
        correctAnswer = "diperlukan / perlu",
        audioToSpeak = "必要",
        pictureOptions = listOf(
            PictureOption("u147_s1_p1_opt1_1", "diperlukan / perlu", "", R.drawable.art_work_clipboard, true),
            PictureOption("u147_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u147_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u147_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menulis esai, sangat diperlukan untuk menyusun kerangka paragraf terlebih dahulu.",
        targetHanzi = "写 文章 前 ， 先 列 提纲 非常 必要 。",
        targetPinyin = "Xiě wénzhāng qián , xiān liè tígāng fēicháng bìyào .",
        wordChips = listOf("写:Xiě", "文章:wénzhāng", "前:qián", "，:,", "先:xiān", "列:liè", "提纲:tígāng", "非常:fēicháng", "必要:bìyào", "。:."),
        correctAnswer = "写,文章,前,，,先,列,提纲,非常,必要,。",
        audioToSpeak = "写文章前，先列提纲非常必要。"
    ),

    Exercise(
        id = "u147_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s1_p1_m3_1", "必要", "bìyào", "diperlukan / perlu"),
            MatchPairItem("u147_s1_p1_m3_2", "标题", "biāotí", "judul"),
            MatchPairItem("u147_s1_p1_m3_3", "表达", "biǎodá", "mengekspresikan"),
            MatchPairItem("u147_s1_p1_m3_4", "表明", "biǎomíng", "menunjukkan")
        )
    ),

    Exercise(
        id = "u147_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diperlukan / perlu",
        sentenceWithBlank = "必要 (________)",
        targetHanzi = "必要",
        targetPinyin = "bìyào",
        correctAnswer = "biyao",
        keyboardKeys = listOf("b", "i", "y", "a", "o", "t", "d", "m", "n", "g", "e", "u"),
        audioToSpeak = "必要"
    ),

    Exercise(
        id = "u147_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Judul yang singkat dan menarik dapat segera memikat perhatian pembaca.",
        targetHanzi = "简洁 的 标题 能 立刻 吸引 读者 注意 。",
        targetPinyin = "Jiǎnjié de biāotí néng lìkè xīyǐn dúzhě zhùyì .",
        wordChips = listOf("简洁:Jiǎnjié", "的:de", "标题:biāotí", "能:néng", "立刻:lìkè", "吸引:xīyǐn", "读者:dúzhě", "注意:zhùyì", "。:."),
        correctAnswer = "简洁,的,标题,能,立刻,吸引,读者,注意,。",
        illustrationRes = 0,
        audioToSpeak = "简洁的标题能立刻吸引读者注意。"
    ),

    Exercise(
        id = "u147_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 深入 讨论 之前 ， 有 必要 先 明确 核心 概念 。",
        targetPinyin = "Zài shēnrù tǎolùn zhīqián , yǒu bìyào xiān míngquè héxīn gàiniàn .",
        targetTranslation = "Sebelum berdiskusi mendalam, perlu memperjelas konsep inti terlebih dahulu.",
        correctAnswer = "Zài shēnrù tǎolùn zhīqián , yǒu bìyào xiān míngquè héxīn gàiniàn .\n在 深入 讨论 之前 ， 有 必要 先 明确 核心 概念 。",
        options = listOf(
            "Zài shēnrù tǎolùn zhīqián , yǒu bìyào xiān míngquè héxīn gàiniàn .\n在 深入 讨论 之前 ， 有 必要 先 明确 核心 概念 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "在深入讨论之前，有必要先明确核心概念。"
    ),

    Exercise(
        id = "u147_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标题",
        targetPinyin = "biāotí",
        targetTranslation = "judul",
        correctAnswer = "judul",
        audioToSpeak = "标题",
        pictureOptions = listOf(
            PictureOption("u147_s1_p1_opt7_1", "judul", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u147_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u147_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u147_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "judul",
        sentenceWithBlank = "标题 (________)",
        targetHanzi = "标题",
        targetPinyin = "biāotí",
        correctAnswer = "biaoti",
        keyboardKeys = listOf("b", "i", "a", "o", "t", "y", "d", "m", "n", "g", "e", "u"),
        audioToSpeak = "标题"
    ),

    Exercise(
        id = "u147_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong beri judul yang tepat dan jelas untuk artikel singkat ini.",
        targetHanzi = "请 为 这 篇 短文 起 一 个 合适 标题 。",
        targetPinyin = "Qǐng wèi zhè piān duǎnwén qǐ yí ge héshì biāotí .",
        wordChips = listOf("请:Qǐng", "为:wèi", "这:zhè", "篇:piān", "短文:duǎnwén", "起:qǐ", "一:yí", "个:ge", "合适:héshì", "标题:biāotí", "。:."),
        correctAnswer = "请,为,这,篇,短文,起,一,个,合适,标题,。",
        audioToSpeak = "请为这篇短文起一个合适标题。"
    ),

    Exercise(
        id = "u147_s1_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看 完 新闻 标题 后 ， 我 立刻 点击 阅读 全文 。",
        targetPinyin = "Kàn wán xīnwén biāotí hòu , wǒ lìkè diǎnjī yuèdú quánwén .",
        targetTranslation = "Setelah melihat judul berita, saya langsung mengklik untuk membaca teks lengkapnya.",
        correctAnswer = "Kàn wán xīnwén biāotí hòu , wǒ lìkè diǎnjī yuèdú quánwén .\n看 完 新闻 标题 后 ， 我 立刻 点击 阅读 全文 。",
        options = listOf(
            "Kàn wán xīnwén biāotí hòu , wǒ lìkè diǎnjī yuèdú quánwén .\n看 完 新闻 标题 后 ， 我 立刻 点击 阅读 全文 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "看完新闻标题后，我立刻点击阅读全文。"
    )
)

val bab147Stage1Part2Exercises = listOf(
    Exercise(
        id = "u147_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表达",
        targetPinyin = "biǎodá",
        targetTranslation = "mengekspresikan",
        correctAnswer = "mengekspresikan",
        audioToSpeak = "表达",
        pictureOptions = listOf(
            PictureOption("u147_s1_p2_opt1_1", "mengekspresikan", "", R.drawable.art_two_friends, true),
            PictureOption("u147_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s1_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u147_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia pandai mengekspresikan pendapatnya sendiri dengan bahasa yang ringkas.",
        targetHanzi = "她 善于 用 简洁 语言 表达 自己 的 观点 。",
        targetPinyin = "Tā shànyú yòng jiǎnjié yǔyán biǎodá zìjǐ de guāndiǎn .",
        wordChips = listOf("她:Tā", "善于:shànyú", "用:yòng", "简洁:jiǎnjié", "语言:yǔyán", "表达:biǎodá", "自己:zìjǐ", "的:de", "观点:guāndiǎn", "。:."),
        correctAnswer = "她,善于,用,简洁,语言,表达,自己,的,观点,。",
        audioToSpeak = "她善于用简洁语言表达自己的观点。"
    ),

    Exercise(
        id = "u147_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s1_p2_m3_1", "表达", "biǎodá", "mengekspresikan"),
            MatchPairItem("u147_s1_p2_m3_2", "表明", "biǎomíng", "menunjukkan"),
            MatchPairItem("u147_s1_p2_m3_3", "必要", "bìyào", "diperlukan"),
            MatchPairItem("u147_s1_p2_m3_4", "标题", "biāotí", "judul")
        )
    ),

    Exercise(
        id = "u147_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengekspresikan",
        sentenceWithBlank = "表达 (________)",
        targetHanzi = "表达",
        targetPinyin = "biǎodá",
        correctAnswer = "biaoda",
        keyboardKeys = listOf("b", "i", "a", "o", "d", "m", "n", "g", "t", "y", "e", "u"),
        audioToSpeak = "表达"
    ),

    Exercise(
        id = "u147_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hasil penelitian menunjukkan bahwa kebiasaan membaca setiap hari sangat meningkatkan kemampuan menulis.",
        targetHanzi = "研究 结果 表明 每天 阅读 能 提升 写作 能力 。",
        targetPinyin = "Yánjiū jiéguǒ biǎomíng měitiān yuèdú néng tíshēng xiězuò nénglì .",
        wordChips = listOf("研究:Yánjiū", "结果:jiéguǒ", "表明:biǎomíng", "每天:měitiān", "阅读:yuèdú", "能:néng", "提升:tíshēng", "写作:xiězuò", "能力:nénglì", "。:."),
        correctAnswer = "研究,结果,表明,每天,阅读,能,提升,写作,能力,。",
        illustrationRes = 0,
        audioToSpeak = "研究结果表明每天阅读能提升写作能力。"
    ),

    Exercise(
        id = "u147_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 借 这 封 信 表达 对 老师 的 诚挚 谢意 。",
        targetPinyin = "Wǒ xiǎng jiè zhè fēng xìn biǎodá duì lǎoshī de chéngzhì xièyì .",
        targetTranslation = "Saya ingin melalui surat ini mengekspresikan rasa terima kasih tulus kepada guru.",
        correctAnswer = "Wǒ xiǎng jiè zhè fēng xìn biǎodá duì lǎoshī de chéngzhì xièyì .\n我 想 借 这 封 信 表达 对 老师 的 诚挚 谢意 。",
        options = listOf(
            "Wǒ xiǎng jiè zhè fēng xìn biǎodá duì lǎoshī de chéngzhì xièyì .\n我 想 借 这 封 信 表达 对 老师 的 诚挚 谢意 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "我想借这封信表达对老师的诚挚谢意。"
    ),

    Exercise(
        id = "u147_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表明",
        targetPinyin = "biǎomíng",
        targetTranslation = "menunjukkan",
        correctAnswer = "menunjukkan",
        audioToSpeak = "表明",
        pictureOptions = listOf(
            PictureOption("u147_s1_p2_opt7_1", "menunjukkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u147_s1_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u147_s1_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u147_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunjukkan",
        sentenceWithBlank = "表明 (________)",
        targetHanzi = "表明",
        targetPinyin = "biǎomíng",
        correctAnswer = "biaoming",
        keyboardKeys = listOf("b", "i", "a", "o", "m", "n", "g", "d", "t", "y", "e", "u"),
        audioToSpeak = "表明"
    ),

    Exercise(
        id = "u147_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Data survei menunjukkan bahwa pembaca muda menyukai buku elektronik.",
        targetHanzi = "调查 数据 表明 年轻 读者 喜欢 电子 书 。",
        targetPinyin = "Diàochá shùjù biǎomíng niánqīng dúzhě xǐhuan diànzǐ shū .",
        wordChips = listOf("调查:Diàochá", "数据:shùjù", "表明:biǎomíng", "年轻:niánqīng", "读者:dúzhě", "喜欢:xǐhuan", "电子:diànzǐ", "书:shū", "。:."),
        correctAnswer = "调查,数据,表明,年轻,读者,喜欢,电子,书,。",
        audioToSpeak = "调查数据表明年轻读者喜欢电子书。"
    ),

    Exercise(
        id = "u147_s1_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "清晰 的 书面 表达 能 准确 表明 作者 的 立场 。",
        targetPinyin = "Qīngxī de shūmiàn biǎodá néng zhǔnquè biǎomíng zuòzhě de lìchǎng .",
        targetTranslation = "Ekspresi tulisan yang jelas dapat menunjukkan sikap penulis secara akurat.",
        correctAnswer = "Qīngxī de shūmiàn biǎodá néng zhǔnquè biǎomíng zuòzhě de lìchǎng .\n清晰 的 书面 表达 能 准确 表明 作者 的 立场 。",
        options = listOf(
            "Qīngxī de shūmiàn biǎodá néng zhǔnquè biǎomíng zuòzhě de lìchǎng .\n清晰 的 书面 表达 能 准确 表明 作者 的 立场 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "清晰的书面表达能准确表明作者的立场。"
    )
)
