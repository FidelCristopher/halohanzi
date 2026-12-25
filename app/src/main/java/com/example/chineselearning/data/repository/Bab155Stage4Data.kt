package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage4Part1Exercises = listOf(
    Exercise(
        id = "u155_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掌声",
        targetPinyin = "zhǎngshēng",
        targetTranslation = "tepuk tangan",
        correctAnswer = "tepuk tangan",
        audioToSpeak = "掌声",
        pictureOptions = listOf(
            PictureOption("u155_s4_p1_opt1_1", "tepuk tangan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u155_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u155_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u155_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u155_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掌握",
        targetPinyin = "zhǎngwò",
        targetTranslation = "menguasai",
        correctAnswer = "menguasai",
        audioToSpeak = "掌握",
        pictureOptions = listOf(
            PictureOption("u155_s4_p1_opt2_1", "menguasai", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u155_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u155_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u155_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u155_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s4_p1_m3_1", "掌声", "zhǎngshēng", "tepuk tangan"),
            MatchPairItem("u155_s4_p1_m3_2", "掌握", "zhǎngwò", "menguasai"),
            MatchPairItem("u155_s4_p1_m3_3", "智慧", "zhìhuì", "kebijaksanaan"),
            MatchPairItem("u155_s4_p1_m3_4", "自身", "zìshēn", "diri sendiri")
        )
    ),

    Exercise(
        id = "u155_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepuk tangan",
        sentenceWithBlank = "掌声 (________)",
        targetHanzi = "掌声",
        targetPinyin = "zhǎngshēng",
        correctAnswer = "zhangsheng",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "s", "e", "w", "o", "i", "u", "t"),
        audioToSpeak = "掌声"
    ),

    Exercise(
        id = "u155_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menguasai",
        sentenceWithBlank = "掌握 (________)",
        targetHanzi = "掌握",
        targetPinyin = "zhǎngwò",
        correctAnswer = "zhangwo",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "w", "o", "s", "e", "i", "u", "t"),
        audioToSpeak = "掌握"
    ),

    Exercise(
        id = "u155_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教授 走 上 讲台 时 ， 礼堂 里 响起 了 热烈 的 掌声 。",
        targetPinyin = "Jiàoshòu zǒu shàng jiǎngtái shí , lǐtáng lǐ xiǎngqǐ le rèliè de zhǎngshēng .",
        targetTranslation = "Saat profesor naik ke podium, tepuk tangan meriah bergema di aula.",
        correctAnswer = "Jiàoshòu zǒu shàng jiǎngtái shí , lǐtáng lǐ xiǎngqǐ le rèliè de zhǎngshēng .\n教授 走 上 讲台 时 ， 礼堂 里 响起 了 热烈 的 掌声 。",
        options = listOf(
            "Jiàoshòu zǒu shàng jiǎngtái shí , lǐtáng lǐ xiǎngqǐ le rèliè de zhǎngshēng .\n教授 走 上 讲台 时 ， 礼堂 里 响起 了 热烈 的 掌声 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "教授走上讲台时，礼堂里响起了热烈的掌声。"
    ),

    Exercise(
        id = "u155_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "通过 反复 练习 ， 她 已经 熟练 掌握 了 三 门 外语 。",
        targetPinyin = "Tōngguò fǎnfù liànxí , tā yǐjīng shúliàn zhǎngwò le sān mén wàiyǔ .",
        targetTranslation = "Melalui latihan berulang, ia sudah fasih menguasai tiga bahasa asing.",
        correctAnswer = "Tōngguò fǎnfù liànxí , tā yǐjīng shúliàn zhǎngwò le sān mén wàiyǔ .\n通过 反复 练习 ， 她 已经 熟练 掌握 了 三 门 外语 。",
        options = listOf(
            "Tōngguò fǎnfù liànxí , tā yǐjīng shúliàn zhǎngwò le sān mén wàiyǔ .\n通过 反复 练习 ， 她 已经 熟练 掌握 了 三 门 外语 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "通过反复练习，她已经熟练掌握了三门外语。"
    ),

    Exercise(
        id = "u155_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menguasai metode belajar yang tepat membuat kemajuan jauh lebih cepat.",
        targetHanzi = "掌握 正确 学习 方法 能 进步 更 快 。",
        targetPinyin = "Zhǎngwò zhèngquè xuéxí fāngfǎ néng jìnbù gèng kuài .",
        wordChips = listOf("掌握:Zhǎngwò", "正确:zhèngquè", "学习:xuéxí", "方法:fāngfǎ", "能:néng", "进步:jìnbù", "更:gèng", "快:kuài", "。:."),
        correctAnswer = "掌握,正确,学习,方法,能,进步,更,快,。",
        illustrationRes = 0,
        audioToSpeak = "掌握正确学习方法能进步更快。"
    ),

    Exercise(
        id = "u155_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertunjukan musik malam ini menuai tepuk tangan meriah yang berkepanjangan.",
        targetHanzi = "精彩 的 演出 赢得 了 阵阵 掌声 。",
        targetPinyin = "Jīngcǎi de yǎnchū yíngdé le zhènzhèn zhǎngshēng .",
        wordChips = listOf("精彩:Jīngcǎi", "的:de", "演出:yǎnchū", "赢得:yíngdé", "了:le", "阵阵:zhènzhèn", "掌声:zhǎngshēng", "。:."),
        correctAnswer = "精彩,的,演出,赢得,了,阵阵,掌声,。",
        audioToSpeak = "精彩的演出赢得了阵阵掌声。"
    ),

    Exercise(
        id = "u155_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menguasai prinsip inti dari setiap rumus agar tidak mudah lupa.",
        targetHanzi = "我们 要 扎实 掌握 每一 项 核心 技能 。",
        targetPinyin = "Wǒmen yào zhāshi zhǎngwò měiyī xiàng héxīn jìnéng .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "扎实:zhāshi", "掌握:zhǎngwò", "每一:měiyī", "项:xiàng", "核心:héxīn", "技能:jìnéng", "。:."),
        correctAnswer = "我们,要,扎实,掌握,每一,项,核心,技能,。",
        audioToSpeak = "我们要扎实掌握每一项核心技能。"
    )
)

val bab155Stage4Part2Exercises = listOf(
    Exercise(
        id = "u155_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "智慧",
        targetPinyin = "zhìhuì",
        targetTranslation = "kebijaksanaan",
        correctAnswer = "kebijaksanaan",
        audioToSpeak = "智慧",
        pictureOptions = listOf(
            PictureOption("u155_s4_p2_opt1_1", "kebijaksanaan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u155_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u155_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u155_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u155_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自身",
        targetPinyin = "zìshēn",
        targetTranslation = "diri sendiri",
        correctAnswer = "diri sendiri",
        audioToSpeak = "自身",
        pictureOptions = listOf(
            PictureOption("u155_s4_p2_opt2_1", "diri sendiri", "", R.drawable.art_person_single, true),
            PictureOption("u155_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u155_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u155_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u155_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s4_p2_m3_1", "智慧", "zhìhuì", "kebijaksanaan"),
            MatchPairItem("u155_s4_p2_m3_2", "自身", "zìshēn", "diri sendiri"),
            MatchPairItem("u155_s4_p2_m3_3", "掌声", "zhǎngshēng", "tepuk tangan"),
            MatchPairItem("u155_s4_p2_m3_4", "掌握", "zhǎngwò", "menguasai")
        )
    ),

    Exercise(
        id = "u155_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebijaksanaan",
        sentenceWithBlank = "智慧 (________)",
        targetHanzi = "智慧",
        targetPinyin = "zhìhuì",
        correctAnswer = "zhihui",
        keyboardKeys = listOf("z", "h", "i", "u", "s", "e", "n", "a", "g", "w", "o", "t"),
        audioToSpeak = "智慧"
    ),

    Exercise(
        id = "u155_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diri sendiri",
        sentenceWithBlank = "自身 (________)",
        targetHanzi = "自身",
        targetPinyin = "zìshēn",
        correctAnswer = "zishen",
        keyboardKeys = listOf("z", "i", "s", "h", "e", "n", "u", "a", "g", "w", "o", "t"),
        audioToSpeak = "自身"
    ),

    Exercise(
        id = "u155_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "古老 的 建筑 凝聚 了 劳动 人民 的 无穷 智慧 。",
        targetPinyin = "Gǔlǎo de jiànzhù níngjù le láodòng rénmín de wúqióng zhìhuì .",
        targetTranslation = "Bangunan kuno ini memadukan kebijaksanaan tak terbatas dari para pekerja.",
        correctAnswer = "Gǔlǎo de jiànzhù níngjù le láodòng rénmín de wúqióng zhìhuì .\n古老 的 建筑 凝聚 了 劳动 人民 的 无穷 智慧 。",
        options = listOf(
            "Gǔlǎo de jiànzhù níngjù le láodòng rénmín de wúqióng zhìhuì .\n古老 的 建筑 凝聚 了 劳动 人民 的 无穷 智慧 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "古老的建筑凝聚了劳动人民的无穷智慧。"
    ),

    Exercise(
        id = "u155_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学会 反思 自身 的 不足 ， 才 能 不断 成长 进步 。",
        targetPinyin = "Xuéhuì fǎnsī zìshēn de bùzú , cái néng búduàn chéngzhǎng jìnbù .",
        targetTranslation = "Belajar merefleksikan kekurangan diri sendiri barulah bisa terus tumbuh dan maju.",
        correctAnswer = "Xuéhuì fǎnsī zìshēn de bùzú , cái néng búduàn chéngzhǎng jìnbù .\n学会 反思 自身 的 不足 ， 才 能 不断 成长 进步 。",
        options = listOf(
            "Xuéhuì fǎnsī zìshēn de bùzú , cái néng búduàn chéngzhǎng jìnbù .\n学会 反思 自身 的 不足 ， 才 能 不断 成长 进步 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "学会反思自身的不足，才能不断成长进步。"
    ),

    Exercise(
        id = "u155_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita perlu terus meningkatkan kualitas diri melalui belajar sepanjang hayat.",
        targetHanzi = "我们 要 不断 提升 自身 的 综合 素质 。",
        targetPinyin = "Wǒmen yào búduàn tíshēng zìshēn de zōnghé sùzhì .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "不断:búduàn", "提升:tíshēng", "自身:zìshēn", "的:de", "综合:zōnghé", "素质:sùzhì", "。:."),
        correctAnswer = "我们,要,不断,提升,自身,的,综合,素质,。",
        illustrationRes = 0,
        audioToSpeak = "我们要不断提升自身的综合素质。"
    ),

    Exercise(
        id = "u155_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerja sama tim mampu menyatukan kebijaksanaan setiap anggota.",
        targetHanzi = "团队 合作 能 发挥 集体 的 智慧 。",
        targetPinyin = "Tuánduì hézuò néng fāhuī jítǐ de zhìhuì .",
        wordChips = listOf("团队:Tuánduì", "合作:hézuò", "能:néng", "发挥:fāhuī", "集体:jítǐ", "的:de", "智慧:zhìhuì", "。:."),
        correctAnswer = "团队,合作,能,发挥,集体,的,智慧,。",
        audioToSpeak = "团队合作能发挥集体的智慧。"
    ),

    Exercise(
        id = "u155_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang hendaknya mengenali keunggulan dan potensi diri sendiri.",
        targetHanzi = "每个 人 都 应 认清 自身 的 优势 。",
        targetPinyin = "Měigè rén dōu yīng rènqīng zìshēn de yōushì .",
        wordChips = listOf("每个:Měigè", "人:rén", "都:dōu", "应:yīng", "认清:rènqīng", "自身:zìshēn", "的:de", "优势:yōushì", "。:."),
        correctAnswer = "每个,人,都,应,认清,自身,的,优势,。",
        audioToSpeak = "每个人都应认清自身的优势。"
    )
)
