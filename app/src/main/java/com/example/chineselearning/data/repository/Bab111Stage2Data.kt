package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 111 (NEW HSK 5) - STAGE 2: Percintaan, Pernikahan & Dinamika Keluarga
// =========================================================================

val bab111Stage2Part1Exercises = listOf(
    Exercise(
        id = "u111_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妇女",
        targetPinyin = "fùnǚ",
        targetTranslation = "kaum wanita",
        correctAnswer = "kaum wanita",
        audioToSpeak = "妇女",
        pictureOptions = listOf(
            PictureOption("u111_s2_p1_o1_1", "kaum wanita", "", R.drawable.art_person_guru, true),
            PictureOption("u111_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u111_s2_p1_o1_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s2_p1_o1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u111_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanggal delapan Maret adalah Hari Perempuan Internasional.",
        targetHanzi = "三月 八号 是 国际 妇女 节",
        targetPinyin = "Sānyuè bāhào shì Guójì Fùnǚ Jié",
        wordChips = listOf("三月:Sānyuè", "八号:bāhào", "是:shì", "国际:Guójì", "妇女:Fùnǚ", "节:Jié"),
        correctAnswer = "三月,八号,是,国际,妇女,节",
        audioToSpeak = "三月八号是国际妇女节。"
    ),

    Exercise(
        id = "u111_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s2_p1_m1_1", "妇女", "fùnǚ", "kaum wanita"),
            MatchPairItem("u111_s2_p1_m1_2", "婚礼", "hūnlǐ", "upacara pernikahan"),
            MatchPairItem("u111_s2_p1_m1_3", "浪漫", "làngmàn", "romantis"),
            MatchPairItem("u111_s2_p1_m1_4", "举行", "jǔxíng", "mengadakan")
        )
    ),

    Exercise(
        id = "u111_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaum wanita",
        sentenceWithBlank = "妇女 (________)",
        targetHanzi = "妇女",
        targetPinyin = "fùnǚ",
        correctAnswer = "funu",
        keyboardKeys = listOf("f", "u", "n", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "妇女"
    ),

    Exercise(
        id = "u111_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Upacara pernikahan mereka akan diadakan di taman minggu depan.",
        targetHanzi = "他们 的 婚礼 将 于 下周 在 花园 举行",
        targetPinyin = "Tāmen de hūnlǐ jiāng yú xiàzhōu zài huāyuán jǔxíng",
        wordChips = listOf("他们:Tāmen", "的:de", "婚礼:hūnlǐ", "将:jiāng", "于:yú", "下周:xiàzhōu", "在:zài", "花园:huāyuán", "举行:jǔxíng"),
        correctAnswer = "他们,的,婚礼,将,于,下周,在,花园,举行",
        illustrationRes = 0,
        audioToSpeak = "他们的婚礼将于下周在花园举行。"
    ),

    Exercise(
        id = "u111_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 婚礼 现场 既 浪漫 又 温馨",
        targetPinyin = "Jīntiān de hūnlǐ xiànchǎng jì làngmàn yòu wēnxīn",
        targetTranslation = "Suasana upacara pernikahan hari ini sangat romantis dan mengharukan.",
        correctAnswer = "Jīntiān de hūnlǐ xiànchǎng jì làngmàn yòu wēnxīn\n今天 的 婚礼 现场 既 浪漫 又 温馨",
        options = listOf(
            "Jīntiān de hūnlǐ xiànchǎng jì làngmàn yòu wēnxīn\n今天 的 婚礼 现场 既 浪漫 又 温馨",
            "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng\n每 到 周末 她 都 去 游泳馆 练习 游泳",
            "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù\n今天 早上 天气 凉爽 适合 户外 跑步"
        ),
        audioToSpeak = "今天的婚礼现场既浪漫又温馨。"
    ),

    Exercise(
        id = "u111_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "婚礼",
        targetPinyin = "hūnlǐ",
        targetTranslation = "upacara pernikahan",
        correctAnswer = "upacara pernikahan",
        audioToSpeak = "婚礼",
        pictureOptions = listOf(
            PictureOption("u111_s2_p1_o7_1", "upacara pernikahan", "", R.drawable.art_rel_wedding, true),
            PictureOption("u111_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u111_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u111_s2_p1_o7_4", "meja makan", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u111_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "upacara pernikahan",
        sentenceWithBlank = "婚礼 (________)",
        targetHanzi = "婚礼",
        targetPinyin = "hūnlǐ",
        correctAnswer = "hunli",
        keyboardKeys = listOf("h", "u", "n", "l", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "婚礼"
    ),

    Exercise(
        id = "u111_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masyarakat modern sangat menghargai peran penting kaum wanita.",
        targetHanzi = "现代 社会 非常 尊重 广大 妇女 权益",
        targetPinyin = "Xiàndài shèhuì fēicháng zūnzhòng guǎngdà fùnǚ quányì",
        wordChips = listOf("现代:Xiàndài", "社会:shèhuì", "非常:fēicháng", "尊重:zūnzhòng", "广大:guǎngdà", "妇女:fùnǚ", "权益:quányì"),
        correctAnswer = "现代,社会,非常,尊重,广大,妇女,权益",
        audioToSpeak = "现代社会非常尊重广大妇女权益。"
    ),

    Exercise(
        id = "u111_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s2_p1_m2_1", "妇女", "fùnǚ", "perempuan / wanita"),
            MatchPairItem("u111_s2_p1_m2_2", "婚礼", "hūnlǐ", "resepsi pernikahan"),
            MatchPairItem("u111_s2_p1_m2_3", "温馨", "wēnxīn", "hangat nyaman"),
            MatchPairItem("u111_s2_p1_m2_4", "尊重", "zūnzhòng", "menghormati")
        )
    )
)

val bab111Stage2Part2Exercises = listOf(
    Exercise(
        id = "u111_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老婆",
        targetPinyin = "lǎopo",
        targetTranslation = "istri",
        correctAnswer = "istri",
        audioToSpeak = "老婆",
        pictureOptions = listOf(
            PictureOption("u111_s2_p2_o1_1", "istri", "", R.drawable.art_fam_home, true),
            PictureOption("u111_s2_p2_o1_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u111_s2_p2_o1_3", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u111_s2_p2_o1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u111_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan rumah buatan istrinya sangat lezat dan disukai keluarga.",
        targetHanzi = "他 老婆 做 的 家常菜 非常 美味",
        targetPinyin = "Tā lǎopo zuò de jiāchángcài fēicháng měiwèi",
        wordChips = listOf("他:Tā", "老婆:lǎopo", "做:zuò", "的:de", "家常菜:jiāchángcài", "非常:fēicháng", "美味:měiwèi"),
        correctAnswer = "他,老婆,做,的,家常菜,非常,美味",
        audioToSpeak = "他老婆做的家常菜非常美味。"
    ),

    Exercise(
        id = "u111_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s2_p2_m1_1", "老婆", "lǎopo", "istri"),
            MatchPairItem("u111_s2_p2_m1_2", "姥爷", "lǎoye", "kakek (pihak ibu)"),
            MatchPairItem("u111_s2_p2_m1_3", "美味", "měiwèi", "lezat"),
            MatchPairItem("u111_s2_p2_m1_4", "书法", "shūfǎ", "kaligrafi")
        )
    ),

    Exercise(
        id = "u111_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "istri",
        sentenceWithBlank = "老婆 (________)",
        targetHanzi = "老婆",
        targetPinyin = "lǎopo",
        correctAnswer = "laopo",
        keyboardKeys = listOf("l", "a", "o", "p", "e", "i", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "老婆"
    ),

    Exercise(
        id = "u111_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek dari pihak ibu sangat pandai menulis kaligrafi Tiongkok.",
        targetHanzi = "我 姥爷 写 的 毛笔 书法 特别 漂亮",
        targetPinyin = "Wǒ lǎoye xiě de máobǐ shūfǎ tèbié piàoliang",
        wordChips = listOf("我:Wǒ", "姥爷:lǎoye", "写:xiě", "的:de", "毛笔:máobǐ", "书法:shūfǎ", "特别:tèbié", "漂亮:piàoliang"),
        correctAnswer = "我,姥爷,写,的,毛笔,书法,特别,漂亮",
        illustrationRes = 0,
        audioToSpeak = "我姥爷写的毛笔书法特别漂亮。"
    ),

    Exercise(
        id = "u111_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暑假 我 要 去 乡下 姥爷 家 住 几 天",
        targetPinyin = "Shǔjià wǒ yào qù xiāngxià lǎoye jiā zhù jǐ tiān",
        targetTranslation = "Liburan musim panas saya akan menginap di rumah kakek di desa.",
        correctAnswer = "Shǔjià wǒ yào qù xiāngxià lǎoye jiā zhù jǐ tiān\n暑假 我 要 去 乡下 姥爷 家 住 几 天",
        options = listOf(
            "Shǔjià wǒ yào qù xiāngxià lǎoye jiā zhù jǐ tiān\n暑假 我 要 去 乡下 姥爷 家 住 几 天",
            "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui\n春天 的 花园 里 开 满 了 红色 玫瑰",
            "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi\n明天 下午 我们 打算 去 超市 买 牛奶"
        ),
        audioToSpeak = "暑假我要去乡下姥爷家住几天。"
    ),

    Exercise(
        id = "u111_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姥爷",
        targetPinyin = "lǎoye",
        targetTranslation = "kakek (pihak ibu)",
        correctAnswer = "kakek (pihak ibu)",
        audioToSpeak = "姥爷",
        pictureOptions = listOf(
            PictureOption("u111_s2_p2_o7_1", "kakek (pihak ibu)", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u111_s2_p2_o7_2", "burung berkicau", "", R.drawable.art_nature_bird, false),
            PictureOption("u111_s2_p2_o7_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u111_s2_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u111_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kakek (pihak ibu)",
        sentenceWithBlank = "姥爷 (________)",
        targetHanzi = "姥爷",
        targetPinyin = "lǎoye",
        correctAnswer = "laoye",
        keyboardKeys = listOf("l", "a", "o", "y", "e", "i", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "姥爷"
    ),

    Exercise(
        id = "u111_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia membelikan seikat bunga segar untuk ulang tahun istrinya.",
        targetHanzi = "他 给 老婆 买 了 一 束 鲜花 庆生",
        targetPinyin = "Tā gěi lǎopo mǎi le yí shù xiānhuā qìngshēng",
        wordChips = listOf("他:Tā", "给:gěi", "老婆:lǎopo", "买:mǎi", "了:le", "一:yí", "束:shù", "鲜花:xiānhuā", "庆生:qìngshēng"),
        correctAnswer = "他,给,老婆,买,了,一,束,鲜花,庆生",
        audioToSpeak = "他给老婆买了一束鲜花庆生。"
    ),

    Exercise(
        id = "u111_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s2_p2_m2_1", "妇女", "fùnǚ", "kaum wanita"),
            MatchPairItem("u111_s2_p2_m2_2", "婚礼", "hūnlǐ", "pernikahan"),
            MatchPairItem("u111_s2_p2_m2_3", "老婆", "lǎopo", "istri"),
            MatchPairItem("u111_s2_p2_m2_4", "姥爷", "lǎoye", "kakek")
        )
    )
)
