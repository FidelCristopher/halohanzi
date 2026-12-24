package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 113 (NEW HSK 5) - STAGE 3: Konflik, Kesalahpahaman & Rekonsiliasi
// =========================================================================

val bab113Stage3Part1Exercises = listOf(
    Exercise(
        id = "u113_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缓解",
        targetPinyin = "huǎnjiě",
        targetTranslation = "meredakan stres",
        correctAnswer = "meredakan stres",
        audioToSpeak = "缓解",
        pictureOptions = listOf(
            PictureOption("u113_s3_p1_o1_1", "meredakan stres", "", R.drawable.art_med_healthy, true),
            PictureOption("u113_s3_p1_o1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u113_s3_p1_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u113_s3_p1_o1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u113_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengarkan musik lembut dapat meredakan tekanan setelah bekerja.",
        targetHanzi = "听 轻音乐 能够 有效 缓解 工作 压力",
        targetPinyin = "Tīng qīngyīnyuè nénggòu yǒuxiào huǎnjiě gōngzuò yālì",
        wordChips = listOf("听:Tīng", "轻音乐:qīngyīnyuè", "能够:nénggòu", "有效:yǒuxiào", "缓解:huǎnjiě", "工作:gōngzuò", "压力:yālì"),
        correctAnswer = "听,轻音乐,能够,有效,缓解,工作,压力",
        audioToSpeak = "听轻音乐能够有效缓解工作压力。"
    ),

    Exercise(
        id = "u113_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s3_p1_m1_1", "缓解", "huǎnjiě", "meredakan"),
            MatchPairItem("u113_s3_p1_m1_2", "类型", "lèixíng", "jenis / tipe"),
            MatchPairItem("u113_s3_p1_m1_3", "压力", "yālì", "tekanan / stres"),
            MatchPairItem("u113_s3_p1_m1_4", "电影", "diànyǐng", "film")
        )
    ),

    Exercise(
        id = "u113_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meredakan",
        sentenceWithBlank = "缓解 (________)",
        targetHanzi = "缓解",
        targetPinyin = "huǎnjiě",
        correctAnswer = "huanjie",
        keyboardKeys = listOf("h", "u", "a", "n", "j", "i", "e", "o", "b", "d", "g", "l"),
        audioToSpeak = "缓解"
    ),

    Exercise(
        id = "u113_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film jenis apa yang paling sering kamu tonton saat akhir pekan?",
        targetHanzi = "周末 你 最 喜欢 看 什么 类型 的 电影",
        targetPinyin = "Zhōumò nǐ zuì xǐhuan kàn shénme lèixíng de diànyǐng",
        wordChips = listOf("周末:Zhōumò", "你:nǐ", "最:zuì", "喜欢:xǐhuan", "看:kàn", "什么:shénme", "类型:lèixíng", "的:de", "电影:diànyǐng"),
        correctAnswer = "周末,你,最,喜欢,看,什么,类型,的,电影",
        illustrationRes = 0,
        audioToSpeak = "周末你最喜欢看什么类型的电影？"
    ),

    Exercise(
        id = "u113_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 地铁 线路 大大 缓解 了 交通 拥堵",
        targetPinyin = "Xīn dìtiě xiànlù dàdà huǎnjiě le jiāotōng yōngdǔ",
        targetTranslation = "Jalur kereta bawah tanah baru sangat meringankan kemacetan lalu lintas.",
        correctAnswer = "Xīn dìtiě xiànlù dàdà huǎnjiě le jiāotōng yōngdǔ\n新 地铁 线路 大大 缓解 了 交通 拥堵",
        options = listOf(
            "Xīn dìtiě xiànlù dàdà huǎnjiě le jiāotōng yōngdǔ\n新 地铁 线路 大大 缓解 了 交通 拥堵",
            "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng\n昨天 下午 我们 一起 去 电影院 看 电影",
            "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù\n今天 晚上 天气 晴朗 适合 在 户外 散步"
        ),
        audioToSpeak = "新地铁线路大大缓解了交通拥堵。"
    ),

    Exercise(
        id = "u113_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类型",
        targetPinyin = "lèixíng",
        targetTranslation = "beragam jenis",
        correctAnswer = "beragam jenis",
        audioToSpeak = "类型",
        pictureOptions = listOf(
            PictureOption("u113_s3_p1_o7_1", "beragam jenis", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u113_s3_p1_o7_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u113_s3_p1_o7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u113_s3_p1_o7_4", "mi kuah", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u113_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenis / tipe",
        sentenceWithBlank = "类型 (________)",
        targetHanzi = "类型",
        targetPinyin = "lèixíng",
        correctAnswer = "leixing",
        keyboardKeys = listOf("l", "e", "i", "x", "n", "g", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "类型"
    ),

    Exercise(
        id = "u113_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perpustakaan ini menyimpan buku dari berbagai jenis bidang ilmu.",
        targetHanzi = "图书馆 收藏 了 各种 不同 类型 的 书籍",
        targetPinyin = "Túshūguǎn shōucáng le gèzhǒng bùtóng lèixíng de shūjí",
        wordChips = listOf("图书馆:Túshūguǎn", "收藏:shōucáng", "了:le", "各种:gèzhǒng", "不同:bùtóng", "类型:lèixíng", "的:de", "书籍:shūjí"),
        correctAnswer = "图书馆,收藏,了,各种,不同,类型,的,书籍",
        audioToSpeak = "图书馆收藏了各种不同类型的书籍。"
    ),

    Exercise(
        id = "u113_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s3_p1_m2_1", "缓解", "huǎnjiě", "meringankan"),
            MatchPairItem("u113_s3_p1_m2_2", "类型", "lèixíng", "kategori / jenis"),
            MatchPairItem("u113_s3_p1_m2_3", "拥堵", "yōngdǔ", "kemacetan"),
            MatchPairItem("u113_s3_p1_m2_4", "书籍", "shūjí", "buku-buku")
        )
    )
)

val bab113Stage3Part2Exercises = listOf(
    Exercise(
        id = "u113_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骂",
        targetPinyin = "mà",
        targetTranslation = "memarahi / tegur",
        correctAnswer = "memarahi / tegur",
        audioToSpeak = "骂",
        pictureOptions = listOf(
            PictureOption("u113_s3_p2_o1_1", "memarahi / tegur", "", R.drawable.art_mod_wrong, true),
            PictureOption("u113_s3_p2_o1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u113_s3_p2_o1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u113_s3_p2_o1_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u113_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika anak berbuat salah, jangan langsung memarahi, bimbinglah dengan sabar.",
        targetHanzi = "孩子 犯错 时 不要 急着 骂 要 耐心 引导",
        targetPinyin = "Háizi fàncuò shí búyào jízhe mà yào nàixīn yǐndǎo",
        wordChips = listOf("孩子:Háizi", "犯错:fàncuò", "时:shí", "不要:búyào", "急着:jízhe", "骂:mà", "要:yào", "耐心:nàixīn", "引导:yǐndǎo"),
        correctAnswer = "孩子,犯错,时,不要,急着,骂,要,耐心,引导",
        audioToSpeak = "孩子犯错时不要急着骂，要耐心引导。"
    ),

    Exercise(
        id = "u113_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s3_p2_m1_1", "骂", "mà", "memarahi"),
            MatchPairItem("u113_s3_p2_m1_2", "矛盾", "máodùn", "konflik / kontradiksi"),
            MatchPairItem("u113_s3_p2_m1_3", "化解", "huàjiě", "menyelesaikan damai"),
            MatchPairItem("u113_s3_p2_m1_4", "冷静", "lěngjìng", "tenang")
        )
    ),

    Exercise(
        id = "u113_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memarahi",
        sentenceWithBlank = "骂 (________)",
        targetHanzi = "骂",
        targetPinyin = "mà",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "骂"
    ),

    Exercise(
        id = "u113_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunikasi yang jujur adalah cara terbaik menyelesaikan konflik.",
        targetHanzi = "坦诚 沟通 是 化解 矛盾 最 好 的 办法",
        targetPinyin = "Tǎnchéng gōutōng shì huàjiě máodùn zuì hǎo de bànfǎ",
        wordChips = listOf("坦诚:Tǎnchéng", "沟通:gōutōng", "是:shì", "化解:huàjiě", "矛盾:máodùn", "最:zuì", "好:hǎo", "的:de", "办法:bànfǎ"),
        correctAnswer = "坦诚,沟通,是,化解,矛盾,最,好,的,办法",
        illustrationRes = 0,
        audioToSpeak = "坦诚沟通是化解矛盾最好的办法。"
    ),

    Exercise(
        id = "u113_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 前后 说 的 两 句 话 有些 矛盾",
        targetPinyin = "Tā qiánhòu shuō de liǎng jù huà yǒuxiē máodùn",
        targetTranslation = "Kedua pernyataannya tampak saling bertentangan satu sama lain.",
        correctAnswer = "Tā qiánhòu shuō de liǎng jù huà yǒuxiē máodùn\n他 前后 说 的 两 句 话 有些 矛盾",
        options = listOf(
            "Tā qiánhòu shuō de liǎng jù huà yǒuxiē máodùn\n他 前后 说 的 两 句 话 有些 矛盾",
            "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū\n昨天 晚上 我们 在 书店 买了 三 本 书",
            "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn\n明天 上午 火车 准时 到达 北京 南站"
        ),
        audioToSpeak = "他前后说的两句话有些矛盾。"
    ),

    Exercise(
        id = "u113_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矛盾",
        targetPinyin = "máodùn",
        targetTranslation = "kontradiksi / konflik",
        correctAnswer = "kontradiksi / konflik",
        audioToSpeak = "矛盾",
        pictureOptions = listOf(
            PictureOption("u113_s3_p2_o7_1", "kontradiksi / konflik", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u113_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u113_s3_p2_o7_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u113_s3_p2_o7_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u113_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konflik / kontradiksi",
        sentenceWithBlank = "矛盾 (________)",
        targetHanzi = "矛盾",
        targetPinyin = "máodùn",
        correctAnswer = "maodun",
        keyboardKeys = listOf("m", "a", "o", "d", "u", "n", "e", "i", "b", "g", "h", "j"),
        audioToSpeak = "矛盾"
    ),

    Exercise(
        id = "u113_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan umum kita harus menjaga tutur kata dan tidak memaki.",
        targetHanzi = "公共 场合 要 注意 礼貌 绝不 随便 骂 人",
        targetPinyin = "Gōnggòng chǎnghé yào zhùyì lǐmào juébù suíbiàn mà rén",
        wordChips = listOf("公共:Gōnggòng", "场合:chǎnghé", "要:yào", "注意:zhùyì", "礼貌:lǐmào", "绝不:juébù", "随便:suíbiàn", "骂:mà", "人:rén"),
        correctAnswer = "公共,场合,要,注意,礼貌,绝不,随便,骂,人",
        audioToSpeak = "公共场合要注意礼貌，绝不随便骂人。"
    ),

    Exercise(
        id = "u113_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s3_p2_m2_1", "缓解", "huǎnjiě", "meredakan"),
            MatchPairItem("u113_s3_p2_m2_2", "类型", "lèixíng", "jenis / tipe"),
            MatchPairItem("u113_s3_p2_m2_3", "骂", "mà", "memarahi"),
            MatchPairItem("u113_s3_p2_m2_4", "矛盾", "máodùn", "konflik")
        )
    )
)
