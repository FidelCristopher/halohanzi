package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage5Part1Exercises = listOf(
    Exercise(
        id = "u155_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总部",
        targetPinyin = "zǒngbù",
        targetTranslation = "kantor pusat / markas besar",
        correctAnswer = "kantor pusat / markas besar",
        audioToSpeak = "总部",
        pictureOptions = listOf(
            PictureOption("u155_s5_p1_opt1_1", "kantor pusat / markas besar", "", R.drawable.art_work_office, true),
            PictureOption("u155_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u155_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u155_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u155_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总共",
        targetPinyin = "zǒnggòng",
        targetTranslation = "seluruhnya / total",
        correctAnswer = "seluruhnya / total",
        audioToSpeak = "总共",
        pictureOptions = listOf(
            PictureOption("u155_s5_p1_opt2_1", "seluruhnya / total", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u155_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u155_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u155_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u155_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s5_p1_m3_1", "总部", "zǒngbù", "kantor pusat / markas besar"),
            MatchPairItem("u155_s5_p1_m3_2", "总共", "zǒnggòng", "seluruhnya / total"),
            MatchPairItem("u155_s5_p1_m3_3", "总统", "zǒngtǒng", "presiden"),
            MatchPairItem("u155_s5_p1_m3_4", "最佳", "zuìjiā", "terbaik / optimal")
        )
    ),

    Exercise(
        id = "u155_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kantor pusat / markas besar",
        sentenceWithBlank = "总部 (________)",
        targetHanzi = "总部",
        targetPinyin = "zǒngbù",
        correctAnswer = "zongbu",
        keyboardKeys = listOf("z", "o", "n", "g", "b", "u", "t", "i", "j", "a", "h", "s"),
        audioToSpeak = "总部"
    ),

    Exercise(
        id = "u155_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seluruhnya / total",
        sentenceWithBlank = "总共 (________)",
        targetHanzi = "总共",
        targetPinyin = "zǒnggòng",
        correctAnswer = "zonggong",
        keyboardKeys = listOf("z", "o", "n", "g", "b", "u", "t", "i", "j", "a", "h", "s"),
        audioToSpeak = "总共"
    ),

    Exercise(
        id = "u155_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 跨国 科技 公司 的 总部 设 在 上海 。",
        targetPinyin = "Zhè jiā kuàguó kējì gōngsī de zǒngbù shè zài Shànghǎi .",
        targetTranslation = "Kantor pusat perusahaan teknologi multinasional ini berlokasi di Shanghai.",
        correctAnswer = "Zhè jiā kuàguó kējì gōngsī de zǒngbù shè zài Shànghǎi .\n这 家 跨国 科技 公司 的 总部 设 在 上海 。",
        options = listOf(
            "Zhè jiā kuàguó kējì gōngsī de zǒngbù shè zài Shànghǎi .\n这 家 跨国 科技 公司 的 总部 设 在 上海 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "这家跨国科技公司的总部设在上海。"
    ),

    Exercise(
        id = "u155_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 套 汉语 教材 总共 包含 五 个 学习 模块 。",
        targetPinyin = "Zhè tào Hànyǔ jiàocái zǒnggòng bāohán wǔ ge xuéxí mókuài .",
        targetTranslation = "Seri buku ajar Mandarin ini seluruhnya mencakup lima modul pembelajaran.",
        correctAnswer = "Zhè tào Hànyǔ jiàocái zǒnggòng bāohán wǔ ge xuéxí mókuài .\n这 套 汉语 教材 总共 包含 五 个 学习 模块 。",
        options = listOf(
            "Zhè tào Hànyǔ jiàocái zǒnggòng bāohán wǔ ge xuéxí mókuài .\n这 套 汉语 教材 总共 包含 五 个 学习 模块 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这套汉语教材总共包含五个学习模块。"
    ),

    Exercise(
        id = "u155_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pameran pendidikan tahun ini seluruhnya diikuti oleh lebih dari seratus kampus.",
        targetHanzi = "这 次 教育 展 总共 有 一百 所 高校 参加 。",
        targetPinyin = "Zhè cì jiàoyù zhǎn zǒnggòng yǒu yìbǎi suǒ gāoxiào cānjiā .",
        wordChips = listOf("这:Zhè", "次:cì", "教育:jiàoyù", "展:zhǎn", "总共:zǒnggòng", "有:yǒu", "一百:yìbǎi", "所:suǒ", "高校:gāoxiào", "参加:cānjiā", "。:."),
        correctAnswer = "这,次,教育,展,总共,有,一百,所,高校,参加,。",
        illustrationRes = 0,
        audioToSpeak = "这次教育展总共有一百所高校参加。"
    ),

    Exercise(
        id = "u155_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bulan depan ia akan berangkat ke kantor pusat untuk menghadiri rapat tahunan.",
        targetHanzi = "下 个 月 他 将 去 总部 参加 年度 会议 。",
        targetPinyin = "Xià ge yuè tā jiāng qù zǒngbù cānjiā niándù huìyì .",
        wordChips = listOf("下:Xià", "个:ge", "月:yuè", "他:tā", "将:jiāng", "去:qù", "总部:zǒngbù", "参加:cānjiā", "年度:niándù", "会议:huìyì", "。:."),
        correctAnswer = "下,个,月,他,将,去,总部,参加,年度,会议,。",
        audioToSpeak = "下个月他将去总部参加年度会议。"
    ),

    Exercise(
        id = "u155_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari awal hingga akhir proyek ini seluruhnya memakan waktu enam bulan.",
        targetHanzi = "这 个 项目 从头到尾 总共 花 了 六 个 月 。",
        targetPinyin = "Zhè ge xiàngmù cóngtóudàowěi zǒnggòng huā le liù ge yuè .",
        wordChips = listOf("这:Zhè", "个:ge", "项目:xiàngmù", "从头到尾:cóngtóudàowěi", "总共:zǒnggòng", "花:huā", "了:le", "六:liù", "个:ge", "月:yuè", "。:."),
        correctAnswer = "这,个,项目,从头到尾,总共,花,了,六,个,月,。",
        audioToSpeak = "这个项目从头到尾总共花了六个月。"
    )
)

val bab155Stage5Part2Exercises = listOf(
    Exercise(
        id = "u155_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总统",
        targetPinyin = "zǒngtǒng",
        targetTranslation = "presiden",
        correctAnswer = "presiden",
        audioToSpeak = "总统",
        pictureOptions = listOf(
            PictureOption("u155_s5_p2_opt1_1", "presiden", "", R.drawable.art_work_gentleman, true),
            PictureOption("u155_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u155_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u155_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u155_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最佳",
        targetPinyin = "zuìjiā",
        targetTranslation = "terbaik / optimal",
        correctAnswer = "terbaik / optimal",
        audioToSpeak = "最佳",
        pictureOptions = listOf(
            PictureOption("u155_s5_p2_opt2_1", "terbaik / optimal", "", R.drawable.art_eval_trophy, true),
            PictureOption("u155_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u155_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u155_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u155_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s5_p2_m3_1", "总统", "zǒngtǒng", "presiden"),
            MatchPairItem("u155_s5_p2_m3_2", "最佳", "zuìjiā", "terbaik / optimal"),
            MatchPairItem("u155_s5_p2_m3_3", "总部", "zǒngbù", "kantor pusat / markas besar"),
            MatchPairItem("u155_s5_p2_m3_4", "总共", "zǒnggòng", "seluruhnya / total")
        )
    ),

    Exercise(
        id = "u155_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "presiden",
        sentenceWithBlank = "总统 (________)",
        targetHanzi = "总统",
        targetPinyin = "zǒngtǒng",
        correctAnswer = "zongtong",
        keyboardKeys = listOf("z", "o", "n", "g", "t", "u", "i", "j", "a", "b", "h", "s"),
        audioToSpeak = "总统"
    ),

    Exercise(
        id = "u155_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbaik / optimal",
        sentenceWithBlank = "最佳 (________)",
        targetHanzi = "最佳",
        targetPinyin = "zuìjiā",
        correctAnswer = "zuijia",
        keyboardKeys = listOf("z", "u", "i", "j", "a", "o", "n", "g", "t", "b", "h", "s"),
        audioToSpeak = "最佳"
    ),

    Exercise(
        id = "u155_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "总统 在 国际 教育 峰会 上 发表 了 重要 演讲 。",
        targetPinyin = "Zǒngtǒng zài guójì jiàoyù fēnghuì shàng fābiǎo le zhòngyào yǎnjiǎng .",
        targetTranslation = "Presiden menyampaikan pidato penting pada konferensi tingkat tinggi pendidikan internasional.",
        correctAnswer = "Zǒngtǒng zài guójì jiàoyù fēnghuì shàng fābiǎo le zhòngyào yǎnjiǎng .\n总统 在 国际 教育 峰会 上 发表 了 重要 演讲 。",
        options = listOf(
            "Zǒngtǒng zài guójì jiàoyù fēnghuì shàng fābiǎo le zhòngyào yǎnjiǎng .\n总统 在 国际 教育 峰会 上 发表 了 重要 演讲 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "总统在国际教育峰会上发表了重要演讲。"
    ),

    Exercise(
        id = "u155_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "清晨 头脑 清醒 ， 是 朗读 和 记忆 词汇 的 最佳 时机 。",
        targetPinyin = "Qīngchén tóunǎo qīngxǐng , shì lǎngdú hé jìyì cíhuì de zuìjiā shíjī .",
        targetTranslation = "Pagi hari saat pikiran jernih adalah waktu terbaik untuk membaca nyaring dan menghafal kosakata.",
        correctAnswer = "Qīngchén tóunǎo qīngxǐng , shì lǎngdú hé jìyì cíhuì de zuìjiā shíjī .\n清晨 头脑 清醒 ， 是 朗读 和 记忆 词汇 的 最佳 时机 。",
        options = listOf(
            "Qīngchén tóunǎo qīngxǐng , shì lǎngdú hé jìyì cíhuì de zuìjiā shíjī .\n清晨 头脑 清醒 ， 是 朗读 和 记忆 词汇 的 最佳 时机 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "清晨头脑清醒，是朗读和记忆词汇的最佳时机。"
    ),

    Exercise(
        id = "u155_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim inovasi universitas kami berhasil memenangkan penghargaan karya terbaik.",
        targetHanzi = "我们 团队 获得 了 年度 最佳 创意 奖 。",
        targetPinyin = "Wǒmen tuánduì huòdé le niándù zuìjiā chuàngyì jiǎng .",
        wordChips = listOf("我们:Wǒmen", "团队:tuánduì", "获得:huòdé", "了:le", "年度:niándù", "最佳:zuìjiā", "创意:chuàngyì", "奖:jiǎng", "。:."),
        correctAnswer = "我们,团队,获得,了,年度,最佳,创意,奖,。",
        illustrationRes = 0,
        audioToSpeak = "我们团队获得了年度最佳创意奖。"
    ),

    Exercise(
        id = "u155_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Presiden berkunjung ke kampus untuk berdialog bersama mahasiswa dan dosen.",
        targetHanzi = "总统 访问 大学 并 与 师生 亲切 交流 。",
        targetPinyin = "Zǒngtǒng fǎngwèn dàxué bìng yǔ shīshēng qīnqiè jiāoliú .",
        wordChips = listOf("总统:Zǒngtǒng", "访问:fǎngwèn", "大学:dàxué", "并:bìng", "与:yǔ", "师生:shīshēng", "亲切:qīnqiè", "交流:jiāoliú", "。:."),
        correctAnswer = "总统,访问,大学,并,与,师生,亲切,交流,。",
        audioToSpeak = "总统访问大学并与师生亲切交流。"
    ),

    Exercise(
        id = "u155_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah diskusi mendalam, akhirnya kita menemukan solusi yang paling optimal.",
        targetHanzi = "经过 深入 讨论 ， 我们 找到 了 最佳 方案 。",
        targetPinyin = "Jīngguò shēnrù tǎolùn , wǒmen zhǎodào le zuìjiā fāng'àn .",
        wordChips = listOf("经过:Jīngguò", "深入:shēnrù", "讨论:tǎolùn", "，:,", "我们:wǒmen", "找到:zhǎodào", "了:le", "最佳:zuìjiā", "方案:fāng'àn", "。:."),
        correctAnswer = "经过,深入,讨论,，,我们,找到,了,最佳,方案,。",
        audioToSpeak = "经过深入讨论，我们找到了最佳方案。"
    )
)
