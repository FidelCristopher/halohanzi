package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage4Part1Exercises = listOf(
    Exercise(
        id = "u163_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑",
        targetPinyin = "tiāo",
        targetTranslation = "memilih",
        correctAnswer = "memilih",
        audioToSpeak = "挑",
        pictureOptions = listOf(
            PictureOption("u163_s4_p1_opt1_1", "memilih", "", R.drawable.art_shop_mall, true),
            PictureOption("u163_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u163_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u163_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u163_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑战",
        targetPinyin = "tiǎozhàn",
        targetTranslation = "tantangan / menantang",
        correctAnswer = "tantangan / menantang",
        audioToSpeak = "挑战",
        pictureOptions = listOf(
            PictureOption("u163_s4_p1_opt2_1", "tantangan / menantang", "", R.drawable.art_sport_running, true),
            PictureOption("u163_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u163_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u163_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u163_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s4_p1_m3_1", "挑", "tiāo", "memilih"),
            MatchPairItem("u163_s4_p1_m3_2", "挑战", "tiǎozhàn", "tantangan / menantang"),
            MatchPairItem("u163_s4_p1_m3_3", "新郎", "xīnláng", "pengantin pria"),
            MatchPairItem("u163_s4_p1_m3_4", "新娘", "xīnniáng", "pengantin wanita")
        )
    ),

    Exercise(
        id = "u163_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih",
        sentenceWithBlank = "挑 (________)",
        targetHanzi = "挑",
        targetPinyin = "tiāo",
        correctAnswer = "tiao",
        keyboardKeys = listOf("t", "i", "a", "o", "z", "h", "n", "x", "l", "g", "e", "u"),
        audioToSpeak = "挑"
    ),

    Exercise(
        id = "u163_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tantangan / menantang",
        sentenceWithBlank = "挑战 (________)",
        targetHanzi = "挑战",
        targetPinyin = "tiǎozhàn",
        correctAnswer = "tiaozhan",
        keyboardKeys = listOf("t", "i", "a", "o", "z", "h", "n", "x", "l", "g", "e", "u"),
        audioToSpeak = "挑战"
    ),

    Exercise(
        id = "u163_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 从 这些 样品 中 挑 出 最 符合 要求 的 款式 。",
        targetPinyin = "Qǐng cóng zhèxiē yàngpǐn zhōng tiāo chū zuì fúhé yāoqiú de kuǎnshì .",
        targetTranslation = "Silakan pilih model yang paling sesuai persyaratan dari sampel-sampel ini.",
        correctAnswer = "Qǐng cóng zhèxiē yàngpǐn zhōng tiāo chū zuì fúhé yāoqiú de kuǎnshì .\n请 从 这些 样品 中 挑 出 最 符合 要求 的 款式 。",
        options = listOf(
            "Qǐng cóng zhèxiē yàngpǐn zhōng tiāo chū zuì fúhé yāoqiú de kuǎnshì .\n请 从 这些 样品 中 挑 出 最 符合 要求 的 款式 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "请从这些样品中挑出最符合要求的款式。"
    ),

    Exercise(
        id = "u163_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每 一 次 挑战 都 隐藏 着 突破 自我 的 难得 机遇 。",
        targetPinyin = "Měi yí cì tiǎozhàn dōu yǐncáng zhe tūpò zìwǒ de nándé jīyù .",
        targetTranslation = "Di balik setiap tantangan tersembunyi peluang langka untuk melampaui diri sendiri.",
        correctAnswer = "Měi yí cì tiǎozhàn dōu yǐncáng zhe tūpò zìwǒ de nándé jīyù .\n每 一 次 挑战 都 隐藏 着 突破 自我 的 难得 机遇 。",
        options = listOf(
            "Měi yí cì tiǎozhàn dōu yǐncáng zhe tūpò zìwǒ de nándé jīyù .\n每 一 次 挑战 都 隐藏 着 突破 自我 的 难得 机遇 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "每一次挑战都隐藏着突破自我的难得机遇。"
    ),

    Exercise(
        id = "u163_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim muda ini berani menerima tantangan teknis yang paling sulit.",
        targetHanzi = "年轻 团队 勇敢 迎接 这 项 技术 挑战 。",
        targetPinyin = "Niánqīng tuánduì yǒnggǎn yíngjiē zhè xiàng jìshù tiǎozhàn .",
        wordChips = listOf("年轻:Niánqīng", "团队:tuánduì", "勇敢:yǒnggǎn", "迎接:yíngjiē", "这:zhè", "项:xiàng", "技术:jìshù", "挑战:tiǎozhàn", "。:."),
        correctAnswer = "年轻,团队,勇敢,迎接,这,项,技术,挑战,。",
        illustrationRes = 0,
        audioToSpeak = "年轻团队勇敢迎接这项技术挑战。"
    ),

    Exercise(
        id = "u163_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia memilih sebuah hadiah ulang tahun yang sangat bermakna untuk ibunya.",
        targetHanzi = "她 为 妈妈 挑 了 一 件 精美 礼物 。",
        targetPinyin = "Tā wèi māma tiāo le yí jiàn jīngměi lǐwù .",
        wordChips = listOf("她:Tā", "为:wèi", "妈妈:māma", "挑:tiāo", "了:le", "一:yí", "件:jiàn", "精美:jīngměi", "礼物:lǐwù", "。:."),
        correctAnswer = "她,为,妈妈,挑,了,一,件,精美,礼物,。",
        audioToSpeak = "她为妈妈挑了一件精美礼物。"
    ),

    Exercise(
        id = "u163_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persaingan pasar global membawa tantangan baru sekaligus peluang besar.",
        targetHanzi = "国际 竞争 带来 了 机遇 与 挑战 。",
        targetPinyin = "Guójì jìngzhēng dàilái le jīyù yǔ tiǎozhàn .",
        wordChips = listOf("国际:Guójì", "竞争:jìngzhēng", "带来:dàilái", "了:le", "机遇:jīyù", "与:yǔ", "挑战:tiǎozhàn", "。:."),
        correctAnswer = "国际,竞争,带来,了,机遇,与,挑战,。",
        audioToSpeak = "国际竞争带来了机遇与挑战。"
    )
)

val bab163Stage4Part2Exercises = listOf(
    Exercise(
        id = "u163_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新郎",
        targetPinyin = "xīnláng",
        targetTranslation = "pengantin pria",
        correctAnswer = "pengantin pria",
        audioToSpeak = "新郎",
        pictureOptions = listOf(
            PictureOption("u163_s4_p2_opt1_1", "pengantin pria", "", R.drawable.art_rel_wedding, true),
            PictureOption("u163_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u163_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u163_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u163_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新娘",
        targetPinyin = "xīnniáng",
        targetTranslation = "pengantin wanita",
        correctAnswer = "pengantin wanita",
        audioToSpeak = "新娘",
        pictureOptions = listOf(
            PictureOption("u163_s4_p2_opt2_1", "pengantin wanita", "", R.drawable.art_rel_couple, true),
            PictureOption("u163_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u163_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u163_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u163_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s4_p2_m3_1", "新郎", "xīnláng", "pengantin pria"),
            MatchPairItem("u163_s4_p2_m3_2", "新娘", "xīnniáng", "pengantin wanita"),
            MatchPairItem("u163_s4_p2_m3_3", "挑", "tiāo", "memilih"),
            MatchPairItem("u163_s4_p2_m3_4", "挑战", "tiǎozhàn", "tantangan / menantang")
        )
    ),

    Exercise(
        id = "u163_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengantin pria",
        sentenceWithBlank = "新郎 (________)",
        targetHanzi = "新郎",
        targetPinyin = "xīnláng",
        correctAnswer = "xinlang",
        keyboardKeys = listOf("x", "i", "n", "l", "a", "g", "t", "o", "z", "h", "e", "u"),
        audioToSpeak = "新郎"
    ),

    Exercise(
        id = "u163_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengantin wanita",
        sentenceWithBlank = "新娘 (________)",
        targetHanzi = "新娘",
        targetPinyin = "xīnniáng",
        correctAnswer = "xinniang",
        keyboardKeys = listOf("x", "i", "n", "a", "g", "l", "t", "o", "z", "h", "e", "u"),
        audioToSpeak = "新娘"
    ),

    Exercise(
        id = "u163_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "婚礼 现场 充满 欢笑 ， 新郎 在 致辞 中 感谢 所有 宾客 。",
        targetPinyin = "Hūnlǐ xiànchǎng chōngmǎn huānxiào , xīnláng zài zhìcí zhōng gǎnxiè suǒyǒu bīnkè .",
        targetTranslation = "Suasana pernikahan penuh tawa ceria, pengantin pria berterima kasih kepada seluruh tamu dalam sambutannya.",
        correctAnswer = "Hūnlǐ xiànchǎng chōngmǎn huānxiào , xīnláng zài zhìcí zhōng gǎnxiè suǒyǒu bīnkè .\n婚礼 现场 充满 欢笑 ， 新郎 在 致辞 中 感谢 所有 宾客 。",
        options = listOf(
            "Hūnlǐ xiànchǎng chōngmǎn huānxiào , xīnláng zài zhìcí zhōng gǎnxiè suǒyǒu bīnkè .\n婚礼 现场 充满 欢笑 ， 新郎 在 致辞 中 感谢 所有 宾客 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "婚礼现场充满欢笑，新郎在致辞中感谢所有宾客。"
    ),

    Exercise(
        id = "u163_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新娘 身穿 洁白 礼服 ， 脸上 洋溢 着 幸福 的 笑容 。",
        targetPinyin = "Xīnniáng shēnchuān jiébái lǐfú , liǎnshàng yángyì zhe xìngfú de xiàoróng .",
        targetTranslation = "Pengantin wanita mengenakan gaun putih bersih dengan senyum bahagia terpancar di wajahnya.",
        correctAnswer = "Xīnniáng shēnchuān jiébái lǐfú , liǎnshàng yángyì zhe xìngfú de xiàoróng .\n新娘 身穿 洁白 礼服 ， 脸上 洋溢 着 幸福 的 笑容 。",
        options = listOf(
            "Xīnniáng shēnchuān jiébái lǐfú , liǎnshàng yángyì zhe xìngfú de xiàoróng .\n新娘 身穿 洁白 礼服 ， 脸上 洋溢 着 幸福 的 笑容 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "新娘身穿洁白礼服，脸上洋溢着幸福的笑容。"
    ),

    Exercise(
        id = "u163_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh kerabat dan sahabat memberi ucapan selamat kepada pengantin pria dan wanita.",
        targetHanzi = "亲友 们 纷纷 祝福 新郎 和 新娘 。",
        targetPinyin = "Qīnyǒu men fēnfēn zhùfú xīnláng hé xīnniáng .",
        wordChips = listOf("亲友:Qīnyǒu", "们:men", "纷纷:fēnfēn", "祝福:zhùfú", "新郎:xīnláng", "和:hé", "新娘:xīnniáng", "。:."),
        correctAnswer = "亲友,们,纷纷,祝福,新郎,和,新娘,。",
        illustrationRes = 0,
        audioToSpeak = "亲友们纷纷祝福新郎和新娘。"
    ),

    Exercise(
        id = "u163_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengantin pria menyambut para tamu di pintu masuk gedung dengan ramah.",
        targetHanzi = "新郎 在 大厅 门口 热情 迎接 宾客 。",
        targetPinyin = "Xīnláng zài dàtīng ménkǒu rèqíng yíngjiē bīnkè .",
        wordChips = listOf("新郎:Xīnláng", "在:zài", "大厅:dàtīng", "门口:ménkǒu", "热情:rèqíng", "迎接:yíngjiē", "宾客:bīnkè", "。:."),
        correctAnswer = "新郎,在,大厅,门口,热情,迎接,宾客,。",
        audioToSpeak = "新郎在大厅门口热情迎接宾客。"
    ),

    Exercise(
        id = "u163_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengantin wanita memegang buket bunga segar berjalan menuju panggung.",
        targetHanzi = "新娘 手 捧 鲜花 微笑 着 走 上 舞台 。",
        targetPinyin = "Xīnniáng shǒu pěng xiānhuā wēixiào zhe zǒu shàng wǔtái .",
        wordChips = listOf("新娘:Xīnniáng", "手:shǒu", "捧:pěng", "鲜花:xiānhuā", "微笑:wēixiào", "着:zhe", "走:zǒu", "上:shàng", "舞台:wǔtái", "。:."),
        correctAnswer = "新娘,手,捧,鲜花,微笑,着,走,上,舞台,。",
        audioToSpeak = "新娘手捧鲜花微笑着走上舞台。"
    )
)
