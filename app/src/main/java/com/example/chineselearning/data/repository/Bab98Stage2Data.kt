package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage2Part1Exercises = listOf(
    Exercise(
        id = "u98_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坏处",
        targetPinyin = "huàichù",
        targetTranslation = "kerugian / dampak buruk",
        correctAnswer = "kerugian / dampak buruk",
        audioToSpeak = "坏处",
        pictureOptions = listOf(
            PictureOption("u98_s2_p1_opt1_1", "kerugian / dampak buruk", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u98_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u98_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u98_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u98_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengabaikan risiko keamanan hanya akan membawa kerugian besar tanpa manfaat apa pun.",
        targetHanzi = "忽视 安全 风险 只有 坏处 ， 没有 任何 好处 。",
        targetPinyin = "Hūshì ānquán fēngxiǎn zhǐyǒu huàichù , méiyǒu rènhé hǎochù .",
        wordChips = listOf("忽视:Hūshì", "安全:ānquán", "风险:fēngxiǎn", "只有:zhǐyǒu", "坏处:huàichù", "，:,", "没有:méiyǒu", "任何:rènhé", "好处:hǎochù", "。:."),
        correctAnswer = "忽视,安全,风险,只有,坏处,，,没有,任何,好处,。",
        audioToSpeak = "忽视安全风险只有坏处，没有任何好处。"
    ),

    Exercise(
        id = "u98_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s2_p1_m3_1", "坏处", "huàichù", "kerugian / keburukan"),
            MatchPairItem("u98_s2_p1_m3_2", "将来", "jiānglái", "masa depan"),
            MatchPairItem("u98_s2_p1_m3_3", "风险", "fēngxiǎn", "risiko"),
            MatchPairItem("u98_s2_p1_m3_4", "教训", "jiàoxun", "pelajaran berharga")
        )
    ),

    Exercise(
        id = "u98_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerugian / dampak buruk",
        sentenceWithBlank = "坏处 (________)",
        targetHanzi = "坏处",
        targetPinyin = "huàichù",
        correctAnswer = "huaichu",
        keyboardKeys = listOf("h", "u", "a", "i", "c", "e", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "坏处"
    ),

    Exercise(
        id = "u98_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menarik pelajaran dari kegagalan agar tidak mengulanginya di masa depan.",
        targetHanzi = "要 吸取 教训 ， 防止 将来 再 犯 同样 错误 。",
        targetPinyin = "Yào xīqǔ jiàoxun , fángzhǐ jiānglái zài fàn tóngyàng cuòwù .",
        wordChips = listOf("要:Yào", "吸取:xīqǔ", "教训:jiàoxun", "，:,", "防止:fángzhǐ", "将来:jiānglái", "再:zài", "犯:fàn", "同样:tóngyàng", "错误:cuòwù", "。:."),
        correctAnswer = "要,吸取,教训,，,防止,将来,再,犯,同样,错误,。",
        illustrationRes = 0,
        audioToSpeak = "要吸取教训，防止将来再犯同样错误。"
    ),

    Exercise(
        id = "u98_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 决定 前 要 全面 权衡 方案 的 好处 和 坏处 。",
        targetPinyin = "Zuò juédìng qián yào quánmiàn quánhéng fāngàn de hǎochù hé huàichù .",
        targetTranslation = "Sebelum mengambil keputusan, harus menimbang secara menyeluruh keuntungan dan kerugian rencana.",
        correctAnswer = "Zuò juédìng qián yào quánmiàn quánhéng fāngàn de hǎochù hé huàichù .\n做 决定 前 要 全面 权衡 方案 的 好处 和 坏处 。",
        options = listOf(
            "Zuò juédìng qián yào quánmiàn quánhéng fāngàn de hǎochù hé huàichù .\n做 决定 前 要 全面 权衡 方案 的 好处 和 坏处 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "做决定前要全面权衡方案的好处和坏处。"
    ),

    Exercise(
        id = "u98_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将来",
        targetPinyin = "jiānglái",
        targetTranslation = "masa depan",
        correctAnswer = "masa depan",
        audioToSpeak = "将来",
        pictureOptions = listOf(
            PictureOption("u98_s2_p1_opt7_1", "masa depan", "", R.drawable.art_sun_morning, true),
            PictureOption("u98_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u98_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u98_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u98_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa depan",
        sentenceWithBlank = "将来 (________)",
        targetHanzi = "将来",
        targetPinyin = "jiānglái",
        correctAnswer = "jianglai",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "l", "e", "o", "u", "b", "d", "s"),
        audioToSpeak = "将来"
    ),

    Exercise(
        id = "u98_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyiapkan rencana darurat sejak dini akan mengurangi banyak risiko di masa depan.",
        targetHanzi = "提前 做好 应急 预案 能 降低 将来 的 风险 。",
        targetPinyin = "Tíqián zuòhǎo yìngjí yùàn néng jiàngdī jiānglái de fēngxiǎn .",
        wordChips = listOf("提前:Tíqián", "做好:zuòhǎo", "应急:yìngjí", "预案:yùàn", "能:néng", "降低:jiàngdī", "将来:jiānglái", "的:de", "风险:fēngxiǎn", "。:."),
        correctAnswer = "提前,做好,应急,预案,能,降低,将来,的,风险,。",
        audioToSpeak = "提前做好应急预案能降低将来的风险。"
    ),

    Exercise(
        id = "u98_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s2_p1_m10_1", "坏处", "huàichù", "dampak negatif"),
            MatchPairItem("u98_s2_p1_m10_2", "将来", "jiānglái", "kelak / masa depan"),
            MatchPairItem("u98_s2_p1_m10_3", "预案", "yùàn", "rencana darurat"),
            MatchPairItem("u98_s2_p1_m10_4", "防止", "fángzhǐ", "mencegah")
        )
    )
)

val bab98Stage2Part2Exercises = listOf(
    Exercise(
        id = "u98_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可惜",
        targetPinyin = "kěxī",
        targetTranslation = "disayangkan / sayang sekali",
        correctAnswer = "disayangkan / sayang sekali",
        audioToSpeak = "可惜",
        pictureOptions = listOf(
            PictureOption("u98_s2_p2_opt1_1", "disayangkan / sayang sekali", "", R.drawable.art_log_question, true),
            PictureOption("u98_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u98_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u98_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u98_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sangat disayangkan rencana bagus itu tertunda hanya karena kurang koordinasi.",
        targetHanzi = "真 可惜 ， 那 个 好 方案 因为 沟通 不足 暂停 了 。",
        targetPinyin = "Zhēn kěxī , nà ge hǎo fāngàn yīnwèi gōutōng bùzú zàntíng le .",
        wordChips = listOf("真:Zhēn", "可惜:kěxī", "，:,", "那:nà", "个:ge", "好:hǎo", "方案:fāngàn", "因为:yīnwèi", "沟通:gōutōng", "不足:bùzú", "暂停:zàntíng", "了:le", "。:."),
        correctAnswer = "真,可惜,，,那,个,好,方案,因为,沟通,不足,暂停,了,。",
        audioToSpeak = "真可惜，那个好方案因为沟通不足暂停了。"
    ),

    Exercise(
        id = "u98_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s2_p2_m3_1", "可惜", "kěxī", "disayangkan"),
            MatchPairItem("u98_s2_p2_m3_2", "困", "kùn", "terjebak / mengantuk"),
            MatchPairItem("u98_s2_p2_m3_3", "救援", "jiùyuán", "penyelamatan"),
            MatchPairItem("u98_s2_p2_m3_4", "方案", "fāngàn", "rencana solusi")
        )
    ),

    Exercise(
        id = "u98_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disayangkan / sayang sekali",
        sentenceWithBlank = "可惜 (________)",
        targetHanzi = "可惜",
        targetPinyin = "kěxī",
        correctAnswer = "kexi",
        keyboardKeys = listOf("k", "e", "x", "i", "a", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "可惜"
    ),

    Exercise(
        id = "u98_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim penyelamat segera mengevakuasi para pendaki yang terjebak badai salju di gunung.",
        targetHanzi = "救援队 迅速 救出 了 被 暴雪 困 在 山上 的 游客 。",
        targetPinyin = "Jiùyuánduì xùnsù jiùchū le bèi bàoxuě kùn zài shānshàng de yóukè .",
        wordChips = listOf("救援队:Jiùyuánduì", "迅速:xùnsù", "救出:jiùchū", "了:le", "被:bèi", "暴雪:bàoxuě", "困:kùn", "在:zài", "山上:shānshàng", "的:de", "游客:yóukè", "。:."),
        correctAnswer = "救援队,迅速,救出,了,被,暴雪,困,在,山上,的,游客,。",
        illustrationRes = 0,
        audioToSpeak = "救援队迅速救出了被暴雪困在山上的游客。"
    ),

    Exercise(
        id = "u98_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 因为 粗心 错过 这次 机会 ， 那 就 太 可惜 了 。",
        targetPinyin = "Rúguǒ yīnwèi cūxīn cuòguò zhècì jīhuì , nà jiù tài kěxī le .",
        targetTranslation = "Jika melewatkan kesempatan kali ini karena ceroboh, sungguh sangat disayangkan.",
        correctAnswer = "Rúguǒ yīnwèi cūxīn cuòguò zhècì jīhuì , nà jiù tài kěxī le .\n如果 因为 粗心 错过 这次 机会 ， 那 就 太 可惜 了 。",
        options = listOf(
            "Rúguǒ yīnwèi cūxīn cuòguò zhècì jīhuì , nà jiù tài kěxī le .\n如果 因为 粗心 错过 这次 机会 ， 那 就 太 可惜 了 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "如果因为粗心错过这次机会，那就太可惜了。"
    ),

    Exercise(
        id = "u98_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "困",
        targetPinyin = "kùn",
        targetTranslation = "terjebak / mengantuk",
        correctAnswer = "terjebak / mengantuk",
        audioToSpeak = "困",
        pictureOptions = listOf(
            PictureOption("u98_s2_p2_opt7_1", "terjebak / mengantuk", "", R.drawable.art_action_sleep, true),
            PictureOption("u98_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u98_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u98_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u98_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terjebak / mengantuk",
        sentenceWithBlank = "困 (________)",
        targetHanzi = "困",
        targetPinyin = "kùn",
        correctAnswer = "kun",
        keyboardKeys = listOf("k", "u", "n", "a", "e", "i", "o", "g", "b", "d", "h", "s"),
        audioToSpeak = "困"
    ),

    Exercise(
        id = "u98_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menyetir merasa mengantuk harus segera menepi beristirahat, kalau tidak sangat berbahaya.",
        targetHanzi = "开车 觉得 困 时 要 停车 休息 ， 要不然 很 危险 。",
        targetPinyin = "Kāichē juéde kùn shí yào tíngchē xiūxi , yàobùrán hěn wēixiǎn .",
        wordChips = listOf("开车:Kāichē", "觉得:juéde", "困:kùn", "时:shí", "要:yào", "停车:tíngchē", "休息:xiūxi", "，:,", "要不然:yàobùrán", "很:hěn", "危险:wēixiǎn", "。:."),
        correctAnswer = "开车,觉得,困,时,要,停车,休息,，,要不然,很,危险,。",
        audioToSpeak = "开车觉得困时要停车休息，要不然很危险。"
    ),

    Exercise(
        id = "u98_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s2_p2_m10_1", "可惜", "kěxī", "sayang sekali"),
            MatchPairItem("u98_s2_p2_m10_2", "困", "kùn", "mengantuk / terkurung"),
            MatchPairItem("u98_s2_p2_m10_3", "要不然", "yàobùrán", "kalau tidak"),
            MatchPairItem("u98_s2_p2_m10_4", "粗心", "cūxīn", "ceroboh")
        )
    )
)
