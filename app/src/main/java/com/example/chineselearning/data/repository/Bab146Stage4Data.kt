package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage4Part1Exercises = listOf(
    Exercise(
        id = "u146_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学年",
        targetPinyin = "xuénián",
        targetTranslation = "tahun akademik",
        correctAnswer = "tahun akademik",
        audioToSpeak = "学年",
        pictureOptions = listOf(
            PictureOption("u146_s4_p1_opt1_1", "tahun akademik", "", R.drawable.art_calendar_clock, true),
            PictureOption("u146_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u146_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun akademik baru dimulai pada bulan September dengan semangat segar.",
        targetHanzi = "新 学年 在 九 月 正式 开学 了 。",
        targetPinyin = "Xīn xuénián zài jiǔ yuè zhèngshì kāixué le .",
        wordChips = listOf("新:Xīn", "学年:xuénián", "在:zài", "九:jiǔ", "月:yuè", "正式:zhèngshì", "开学:kāixué", "了:le", "。:."),
        correctAnswer = "新,学年,在,九,月,正式,开学,了,。",
        audioToSpeak = "新学年在九月正式开学了。"
    ),

    Exercise(
        id = "u146_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s4_p1_m3_1", "学年", "xuénián", "tahun akademik"),
            MatchPairItem("u146_s4_p1_m3_2", "学术", "xuéshù", "akademik / keilmuan"),
            MatchPairItem("u146_s4_p1_m3_3", "学者", "xuézhě", "cendekiawan / sarjana"),
            MatchPairItem("u146_s4_p1_m3_4", "研制", "yánzhì", "meneliti & mengembangkan")
        )
    ),

    Exercise(
        id = "u146_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun akademik",
        sentenceWithBlank = "学年 (________)",
        targetHanzi = "学年",
        targetPinyin = "xuénián",
        correctAnswer = "xuenian",
        keyboardKeys = listOf("x", "u", "e", "n", "i", "a", "s", "h", "z", "y", "r", "g"),
        audioToSpeak = "学年"
    ),

    Exercise(
        id = "u146_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Konferensi pertukaran akademik internasional tahun ini diadakan di kampus kami.",
        targetHanzi = "今年 的 国际 学术 交流 会 在 我校 举行 。",
        targetPinyin = "Jīnnián de guójì xuéshù jiāoliú huì zài wǒxiào jǔxíng .",
        wordChips = listOf("今年:Jīnnián", "的:de", "国际:guójì", "学术:xuéshù", "交流:jiāoliú", "会:huì", "在:zài", "我校:wǒxiào", "举行:jǔxíng", "。:."),
        correctAnswer = "今年,的,国际,学术,交流,会,在,我校,举行,。",
        illustrationRes = 0,
        audioToSpeak = "今年的国际学术交流会在我校举行。"
    ),

    Exercise(
        id = "u146_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上 学年 他 凭借 优异 成绩 获得 了 国家 奖学金 。",
        targetPinyin = "Shàng xuénián tā píngjiè yōuyì chéngjì huòdé le guójiā jiǎngxuéjīn .",
        targetTranslation = "Tahun akademik lalu dia meraih beasiswa nasional berkat nilai unggulnya.",
        correctAnswer = "Shàng xuénián tā píngjiè yōuyì chéngjì huòdé le guójiā jiǎngxuéjīn .\n上 学年 他 凭借 优异 成绩 获得 了 国家 奖学金 。",
        options = listOf(
            "Shàng xuénián tā píngjiè yōuyì chéngjì huòdé le guójiā jiǎngxuéjīn .\n上 学年 他 凭借 优异 成绩 获得 了 国家 奖学金 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "上学年他凭借优异成绩获得了国家奖学金。"
    ),

    Exercise(
        id = "u146_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学术",
        targetPinyin = "xuéshù",
        targetTranslation = "akademik / keilmuan",
        correctAnswer = "akademik / keilmuan",
        audioToSpeak = "学术",
        pictureOptions = listOf(
            PictureOption("u146_s4_p1_opt7_1", "akademik / keilmuan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u146_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u146_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u146_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akademik / keilmuan",
        sentenceWithBlank = "学术 (________)",
        targetHanzi = "学术",
        targetPinyin = "xuéshù",
        correctAnswer = "xueshu",
        keyboardKeys = listOf("x", "u", "e", "s", "h", "n", "i", "a", "z", "y", "r", "g"),
        audioToSpeak = "学术"
    ),

    Exercise(
        id = "u146_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana akademik di universitas ini sangat terbuka dan saling mendukung.",
        targetHanzi = "这 所 大学 的 学术 氛围 很 浓厚 。",
        targetPinyin = "Zhè suǒ dàxué de xuéshù fēnwéi hěn nónghòu .",
        wordChips = listOf("这:Zhè", "所:suǒ", "大学:dàxué", "的:de", "学术:xuéshù", "氛围:fēnwéi", "很:hěn", "浓厚:nónghòu", "。:."),
        correctAnswer = "这,所,大学,的,学术,氛围,很,浓厚,。",
        audioToSpeak = "这所大学的学术氛围很浓厚。"
    ),

    Exercise(
        id = "u146_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学术 研究 应当 尊重 事实 并 勇于 探索 未知 。",
        targetPinyin = "Xuéshù yánjiū yīngdāng zūnzhòng shìshí bìng yǒngyú tànsuǒ wèizhī .",
        targetTranslation = "Penelitian akademik hendaknya menghormati fakta dan berani menjelajahi hal baru.",
        correctAnswer = "Xuéshù yánjiū yīngdāng zūnzhòng shìshí bìng yǒngyú tànsuǒ wèizhī .\n学术 研究 应当 尊重 事实 并 勇于 探索 未知 。",
        options = listOf(
            "Xuéshù yánjiū yīngdāng zūnzhòng shìshí bìng yǒngyú tànsuǒ wèizhī .\n学术 研究 应当 尊重 事实 并 勇于 探索 未知 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "学术研究应当尊重事实并勇于探索未知。"
    )
)

val bab146Stage4Part2Exercises = listOf(
    Exercise(
        id = "u146_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学者",
        targetPinyin = "xuézhě",
        targetTranslation = "cendekiawan / sarjana",
        correctAnswer = "cendekiawan / sarjana",
        audioToSpeak = "学者",
        pictureOptions = listOf(
            PictureOption("u146_s4_p2_opt1_1", "cendekiawan / sarjana", "", R.drawable.art_person_guru, true),
            PictureOption("u146_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s4_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u146_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak sarjana dari berbagai negara berkumpul membahas perubahan iklim global.",
        targetHanzi = "各 国 学者 共同 探讨 全球 气候 变化 。",
        targetPinyin = "Gè guó xuézhě gòngtóng tàntǎo quánqiú qìhòu biànhuà .",
        wordChips = listOf("各:Gè", "国:guó", "学者:xuézhě", "共同:gòngtóng", "探讨:tàntǎo", "全球:quánqiú", "气候:qìhòu", "变化:biànhuà", "。:."),
        correctAnswer = "各,国,学者,共同,探讨,全球,气候,变化,。",
        audioToSpeak = "各国学者共同探讨全球气候变化。"
    ),

    Exercise(
        id = "u146_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s4_p2_m3_1", "学者", "xuézhě", "cendekiawan / sarjana"),
            MatchPairItem("u146_s4_p2_m3_2", "研制", "yánzhì", "meneliti & mengembangkan"),
            MatchPairItem("u146_s4_p2_m3_3", "学年", "xuénián", "tahun akademik"),
            MatchPairItem("u146_s4_p2_m3_4", "学术", "xuéshù", "keilmuan / akademik")
        )
    ),

    Exercise(
        id = "u146_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cendekiawan / sarjana",
        sentenceWithBlank = "学者 (________)",
        targetHanzi = "学者",
        targetPinyin = "xuézhě",
        correctAnswer = "xuezhe",
        keyboardKeys = listOf("x", "u", "e", "z", "h", "y", "a", "n", "i", "s", "r", "g"),
        audioToSpeak = "学者"
    ),

    Exercise(
        id = "u146_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Laboratorium ini berhasil meneliti dan mengembangkan baterai energi bersih jenis baru.",
        targetHanzi = "实验室 成功 研制 出 新型 环保 电池 。",
        targetPinyin = "Shíyànshì chénggōng yánzhì chū xīnxíng huánbǎo diànchí .",
        wordChips = listOf("实验室:Shíyànshì", "成功:chénggōng", "研制:yánzhì", "出:chū", "新型:xīnxíng", "环保:huánbǎo", "电池:diànchí", "。:."),
        correctAnswer = "实验室,成功,研制,出,新型,环保,电池,。",
        illustrationRes = 0,
        audioToSpeak = "实验室成功研制出新型环保电池。"
    ),

    Exercise(
        id = "u146_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 著名 学者 毕生 致力于 古代 历史 研究 。",
        targetPinyin = "Nà wèi zhùmíng xuézhě bìshēng zhìlìyú gǔdài lìshǐ yánjiū .",
        targetTranslation = "Cendekiawan ternama itu mengabdikan seluruh hidupnya pada riset sejarah kuno.",
        correctAnswer = "Nà wèi zhùmíng xuézhě bìshēng zhìlìyú gǔdài lìshǐ yánjiū .\n那 位 著名 学者 毕生 致力于 古代 历史 研究 。",
        options = listOf(
            "Nà wèi zhùmíng xuézhě bìshēng zhìlìyú gǔdài lìshǐ yánjiū .\n那 位 著名 学者 毕生 致力于 古代 历史 研究 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "那位著名学者毕生致力于古代历史研究。"
    ),

    Exercise(
        id = "u146_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研制",
        targetPinyin = "yánzhì",
        targetTranslation = "meneliti & mengembangkan",
        correctAnswer = "meneliti & mengembangkan",
        audioToSpeak = "研制",
        pictureOptions = listOf(
            PictureOption("u146_s4_p2_opt7_1", "meneliti & mengembangkan", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u146_s4_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s4_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u146_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meneliti & mengembangkan",
        sentenceWithBlank = "研制 (________)",
        targetHanzi = "研制",
        targetPinyin = "yánzhì",
        correctAnswer = "yanzhi",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "i", "x", "u", "e", "s", "r", "g"),
        audioToSpeak = "研制"
    ),

    Exercise(
        id = "u146_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim dokter dan ilmuwan bekerja sama mengembangkan vaksin yang lebih aman.",
        targetHanzi = "科学家 合作 研制 更 安全 的 疫苗 。",
        targetPinyin = "Kēxuéjiā hézuò yánzhì gèng ānquán de yìmiáo .",
        wordChips = listOf("科学家:Kēxuéjiā", "合作:hézuò", "研制:yánzhì", "更:gèng", "安全:ānquán", "的:de", "疫苗:yìmiáo", "。:."),
        correctAnswer = "科学家,合作,研制,更,安全,的,疫苗,。",
        audioToSpeak = "科学家合作研制更安全的疫苗。"
    ),

    Exercise(
        id = "u146_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 新 技术 是 青年 学者 历时 三 年 研制 的 。",
        targetPinyin = "Zhè xiàng xīn jìshù shì qīngnián xuézhě lìshí sān nián yánzhì de .",
        targetTranslation = "Teknologi baru ini diteliti dan dikembangkan oleh sarjana muda selama tiga tahun.",
        correctAnswer = "Zhè xiàng xīn jìshù shì qīngnián xuézhě lìshí sān nián yánzhì de .\n这 项 新 技术 是 青年 学者 历时 三 年 研制 的 。",
        options = listOf(
            "Zhè xiàng xīn jìshù shì qīngnián xuézhě lìshí sān nián yánzhì de .\n这 项 新 技术 是 青年 学者 历时 三 年 研制 的 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这项新技术是青年学者历时三年研制的。"
    )
)
