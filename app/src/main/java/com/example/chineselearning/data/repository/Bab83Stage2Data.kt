package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage2Part1Exercises = listOf(
    Exercise(
        id = "u83_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "度假",
        targetPinyin = "dùjià",
        targetTranslation = "berlibur",
        correctAnswer = "berlibur",
        audioToSpeak = "度假",
        pictureOptions = listOf(
            PictureOption("u83_s2_p1_opt1_1", "berlibur", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u83_s2_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u83_s2_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u83_s2_p1_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u83_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas tahun ini kami sekeluarga ingin berlibur ke tepi pantai.",
        targetHanzi = "今年 夏天 我们 全家 想 去 海边 度假 。",
        targetPinyin = "Jīnnián xiàtiān wǒmen quánjiā xiǎng qù hǎibiān dùjià .",
        wordChips = listOf("今年:Jīnnián", "夏天:xiàtiān", "我们:wǒmen", "全家:quánjiā", "想:xiǎng", "去:qù", "海边:hǎibiān", "度假:dùjià", "。:."),
        correctAnswer = "今年,夏天,我们,全家,想,去,海边,度假,。",
        audioToSpeak = "今年夏天我们全家想去海边度假。"
    ),

    Exercise(
        id = "u83_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s2_p1_m3_1", "度假", "dùjià", "pergi berlibur"),
            MatchPairItem("u83_s2_p1_m3_2", "风景", "fēngjǐng", "pemandangan"),
            MatchPairItem("u83_s2_p1_m3_3", "迷人", "mírén", "mempesona"),
            MatchPairItem("u83_s2_p1_m3_4", "清澈", "qīngchè", "jernih")
        )
    ),

    Exercise(
        id = "u83_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlibur",
        sentenceWithBlank = "度假 (________)",
        targetHanzi = "度假",
        targetPinyin = "dùjià",
        correctAnswer = "dujia",
        keyboardKeys = listOf("d", "u", "j", "i", "a", "e", "o", "n", "g", "b", "c", "h"),
        audioToSpeak = "度假"
    ),

    Exercise(
        id = "u83_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan alam di Pulau Bali sangat mempesona dan menenangkan.",
        targetHanzi = "巴厘岛 的 自然 风景 非常 迷人 。",
        targetPinyin = "Bālídǎo de zìrán fēngjǐng fēicháng mírén .",
        wordChips = listOf("巴厘岛:Bālídǎo", "的:de", "自然:zìrán", "风景:fēngjǐng", "非常:fēicháng", "迷人:mírén", "。:."),
        correctAnswer = "巴厘岛,的,自然,风景,非常,迷人,。",
        illustrationRes = 0,
        audioToSpeak = "巴厘岛的自然风景非常迷人。"
    ),

    Exercise(
        id = "u83_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 湖水 清澈 ， 风景 美 得 让人 流连忘返 。",
        targetPinyin = "Zhèlǐ húshuǐ qīngchè , fēngjǐng měi de ràngrén liúliánwàngfǎn .",
        targetTranslation = "Air danau di sini jernih, pemandangannya indah hingga membuat orang betah.",
        correctAnswer = "Zhèlǐ húshuǐ qīngchè , fēngjǐng měi de ràngrén liúliánwàngfǎn .\n这里 湖水 清澈 ， 风景 美 得 让人 流连忘返 。",
        options = listOf(
            "Zhèlǐ húshuǐ qīngchè , fēngjǐng měi de ràngrén liúliánwàngfǎn .\n这里 湖水 清澈 ， 风景 美 得 让人 流连忘返 。",
            "Zhè jiā miànbāodiàn de dàn’gāo měitiān dōu mài de hěn kuài .\n这 家 面包店 的 蛋糕 每天 都 卖 得 很 快 。",
            "Wǒ zài túshūguǎn zhǎodào le yì běn hěn yǒuyìsi de shū .\n我 在 图书馆 找到 了 一 本 很 有意思 的 书 。"
        ),
        audioToSpeak = "这里湖水清澈，风景美得让人流连忘返。"
    ),

    Exercise(
        id = "u83_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风景",
        targetPinyin = "fēngjǐng",
        targetTranslation = "pemandangan",
        correctAnswer = "pemandangan",
        audioToSpeak = "风景",
        pictureOptions = listOf(
            PictureOption("u83_s2_p1_opt7_1", "pemandangan", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u83_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u83_s2_p1_opt7_4", "makan", "", R.drawable.art_action_eat, false)
        )
    ),

    Exercise(
        id = "u83_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemandangan",
        sentenceWithBlank = "风景 (________)",
        targetHanzi = "风景",
        targetPinyin = "fēngjǐng",
        correctAnswer = "fengjing",
        keyboardKeys = listOf("f", "e", "n", "g", "j", "i", "a", "o", "u", "b", "c", "h"),
        audioToSpeak = "风景"
    ),

    Exercise(
        id = "u83_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak wisatawan memilih pergi ke desa pegunungan yang sejuk untuk berlibur.",
        targetHanzi = "很多 游客 喜欢 去 凉快 的 山村 度假 。",
        targetPinyin = "Hěnduō yóukè xǐhuan qù liángkuai de shāncūn dùjià .",
        wordChips = listOf("很多:Hěnduō", "游客:yóukè", "喜欢:xǐhuan", "去:qù", "凉快:liángkuai", "的:de", "山村:shāncūn", "度假:dùjià", "。:."),
        correctAnswer = "很多,游客,喜欢,去,凉快,的,山村,度假,。",
        audioToSpeak = "很多游客喜欢去凉快的山村度假。"
    ),

    Exercise(
        id = "u83_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s2_p1_m10_1", "度假", "dùjià", "berlibur"),
            MatchPairItem("u83_s2_p1_m10_2", "风景", "fēngjǐng", "lanskap alam"),
            MatchPairItem("u83_s2_p1_m10_3", "游客", "yóukè", "wisatawan"),
            MatchPairItem("u83_s2_p1_m10_4", "自然", "zìrán", "alam")
        )
    )
)

val bab83Stage2Part2Exercises = listOf(
    Exercise(
        id = "u83_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观看",
        targetPinyin = "guānkàn",
        targetTranslation = "menonton / menyaksikan",
        correctAnswer = "menonton / menyaksikan",
        audioToSpeak = "观看",
        pictureOptions = listOf(
            PictureOption("u83_s2_p2_opt1_1", "menonton / menyaksikan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u83_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u83_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u83_s2_p2_opt1_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u83_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari kami pergi ke teater menonton pertunjukan seni tradisional.",
        targetHanzi = "晚上 我们 去 剧院 观看 了 传统 演出 。",
        targetPinyin = "Wǎnshang wǒmen qù jùyuàn guānkàn le chuántǒng yǎnchū .",
        wordChips = listOf("晚上:Wǎnshang", "我们:wǒmen", "去:qù", "剧院:jùyuàn", "观看:guānkàn", "了:le", "传统:chuántǒng", "演出:yǎnchū", "。:."),
        correctAnswer = "晚上,我们,去,剧院,观看,了,传统,演出,。",
        audioToSpeak = "晚上我们去剧院观看了传统演出。"
    ),

    Exercise(
        id = "u83_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s2_p2_m3_1", "观看", "guānkàn", "menonton / melihat"),
            MatchPairItem("u83_s2_p2_m3_2", "寒假", "hánjià", "libur musim dingin"),
            MatchPairItem("u83_s2_p2_m3_3", "日出", "rìchū", "matahari terbit"),
            MatchPairItem("u83_s2_p2_m3_4", "滑雪", "huáxuě", "bermain ski")
        )
    ),

    Exercise(
        id = "u83_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menonton / menyaksikan",
        sentenceWithBlank = "观看 (________)",
        targetHanzi = "观看",
        targetPinyin = "guānkàn",
        correctAnswer = "guankan",
        keyboardKeys = listOf("g", "u", "a", "n", "k", "e", "i", "o", "b", "c", "d", "h"),
        audioToSpeak = "观看"
    ),

    Exercise(
        id = "u83_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan musim dingin ini saya berencana pergi ke Harbin bermain ski.",
        targetHanzi = "这个 寒假 我 打算 去 哈尔滨 滑雪 。",
        targetPinyin = "Zhège hánjià wǒ dǎsuàn qù Hā’ěrbīn huáxuě .",
        wordChips = listOf("这个:Zhège", "寒假:hánjià", "我:wǒ", "打算:dǎsuàn", "去:qù", "哈尔滨:Hā’ěrbīn", "滑雪:huáxuě", "。:."),
        correctAnswer = "这个,寒假,我,打算,去,哈尔滨,滑雪,。",
        illustrationRes = 0,
        audioToSpeak = "这个寒假我打算去哈尔滨滑雪。"
    ),

    Exercise(
        id = "u83_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 我们 爬上 山顶 ， 观看 了 壮观 的 日出 。",
        targetPinyin = "Qīngchén wǒmen páshàng shāndǐng , guānkàn le zhuàngguān de rìchū .",
        targetTranslation = "Subuh hari kami mendaki puncak gunung menyaksikan matahari terbit yang megah.",
        correctAnswer = "Qīngchén wǒmen páshàng shāndǐng , guānkàn le zhuàngguān de rìchū .\n清晨 我们 爬上 山顶 ， 观看 了 壮观 的 日出 。",
        options = listOf(
            "Qīngchén wǒmen páshàng shāndǐng , guānkàn le zhuàngguān de rìchū .\n清晨 我们 爬上 山顶 ， 观看 了 壮观 的 日出 。",
            "Zhè běn cídiǎn duì xuéxí hànyǔ fēicháng yǒu bāngzhù .\n这 本 词典 对 学习 汉语 非常 有 帮助 。",
            "Míngtiān xiàwǔ wǒmen qù tǐyùguǎn dǎ yǔmáoqiú ba .\n明天 下午 我们 去 体育馆 打 羽毛球 吧 。"
        ),
        audioToSpeak = "清晨我们爬上山顶，观看了壮观的日出。"
    ),

    Exercise(
        id = "u83_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寒假",
        targetPinyin = "hánjià",
        targetTranslation = "liburan musim dingin",
        correctAnswer = "liburan musim dingin",
        audioToSpeak = "寒假",
        pictureOptions = listOf(
            PictureOption("u83_s2_p2_opt7_1", "liburan musim dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u83_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u83_s2_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u83_s2_p2_opt7_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u83_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "liburan musim dingin",
        sentenceWithBlank = "寒假 (________)",
        targetHanzi = "寒假",
        targetPinyin = "hánjià",
        correctAnswer = "hanjia",
        keyboardKeys = listOf("h", "a", "n", "j", "i", "e", "o", "u", "b", "c", "d", "g"),
        audioToSpeak = "寒假"
    ),

    Exercise(
        id = "u83_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap liburan musim dingin, banyak pelajar pulang ke kampung halaman berkumpul.",
        targetHanzi = "每年 寒假 ， 很多 学生 都 回 老家 团聚 。",
        targetPinyin = "Měinián hánjià , hěnduō xuésheng dōu huí lǎojiā tuánjù .",
        wordChips = listOf("每年:Měinián", "寒假:hánjià", "，:,", "很多:hěnduō", "学生:xuésheng", "都:dōu", "回:huí", "老家:lǎojiā", "团聚:tuánjù", "。:."),
        correctAnswer = "每年,寒假,，,很多,学生,都,回,老家,团聚,。",
        audioToSpeak = "每年寒假，很多学生都回老家团聚。"
    ),

    Exercise(
        id = "u83_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s2_p2_m10_1", "观看", "guānkàn", "menyaksikan"),
            MatchPairItem("u83_s2_p2_m10_2", "寒假", "hánjià", "libur dingin"),
            MatchPairItem("u83_s2_p2_m10_3", "壮观", "zhuàngguān", "megah / spektakuler"),
            MatchPairItem("u83_s2_p2_m10_4", "演出", "yǎnchū", "pertunjukan")
        )
    )
)
