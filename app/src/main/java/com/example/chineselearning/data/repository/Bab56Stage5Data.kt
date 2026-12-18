package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage5Part1Exercises = listOf(
    Exercise(
        id = "u56_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幸福",
        targetPinyin = "xìngfú",
        targetTranslation = "bahagia",
        correctAnswer = "bahagia",
        audioToSpeak = "幸福",
        pictureOptions = listOf(
            PictureOption("u56_s5_p1_opt1_1", "bahagia", "", R.drawable.art_rel_wedding, true),
            PictureOption("u56_s5_p1_opt1_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u56_s5_p1_opt1_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u56_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u56_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga kalian sekeluarga hidup sehat dan bahagia selamanya.",
        targetHanzi = "祝愿 你们 全家 永远 健康 幸福",
        targetPinyin = "Zhùyuàn nǐmen quánjiā yǒngyuǎn jiànkāng xìngfú",
        wordChips = listOf("祝愿:Zhùyuàn", "你们:nǐmen", "全家:quánjiā", "永远:yǒngyuǎn", "健康:jiànkāng", "幸福:xìngfú"),
        correctAnswer = "祝愿,你们,全家,永远,健康,幸福",
        audioToSpeak = "祝愿你们全家永远健康幸福。"
    ),

    Exercise(
        id = "u56_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s5_p1_m3_1", "幸福", "xìngfú", "bahagia / kebahagiaan"),
            MatchPairItem("u56_s5_p1_m3_2", "友情", "yǒuqíng", "persahabatan"),
            MatchPairItem("u56_s5_p1_m3_3", "珍贵", "zhēnguì", "sangat berharga"),
            MatchPairItem("u56_s5_p1_m3_4", "祝愿", "zhùyuàn", "mendoakan")
        )
    ),

    Exercise(
        id = "u56_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebahagiaan / bahagia",
        sentenceWithBlank = "幸福 (________)",
        targetHanzi = "幸福",
        targetPinyin = "xìngfú",
        correctAnswer = "xingfu",
        keyboardKeys = listOf("x", "i", "n", "g", "f", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "幸福"
    ),

    Exercise(
        id = "u56_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persahabatan sejati adalah harta yang paling berharga dalam hidup.",
        targetHanzi = "真诚 的 友情 是 人生 珍贵 的 财富",
        targetPinyin = "Zhēnchéng de yǒuqíng shì rénshēng zhēnguì de cáifù",
        wordChips = listOf("真诚:Zhēnchéng", "的:de", "友情:yǒuqíng", "是:shì", "人生:rénshēng", "珍贵:zhēnguì", "的:de", "财富:cáifù"),
        correctAnswer = "真诚,的,友情,是,人生,珍贵,的,财富",
        illustrationRes = 0,
        audioToSpeak = "真诚的友情是人生珍贵的财富。"
    ),

    Exercise(
        id = "u56_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "和 家人 在 一起 我 感到 非常 幸福",
        targetPinyin = "Hé jiārén zài yìqǐ wǒ gǎndào fēicháng xìngfú",
        targetTranslation = "Hidup bersama keluarga membuat hatiku terasa sangat bahagia.",
        correctAnswer = "Hé jiārén zài yìqǐ wǒ gǎndào fēicháng xìngfú\n和 家人 在 一起 我 感到 非常 幸福",
        options = listOf(
            "Hé jiārén zài yìqǐ wǒ gǎndào fēicháng xìngfú\n和 家人 在 一起 我 感到 非常 幸福",
            "Zài shūdiàn kàn zázhì tā juéde shífēn yǒuqù\n在 书店 看 杂志 他 觉得 十分 有趣",
            "Qù jīchǎng jiē péngyou wǒmen tíqián bàngè xiǎoshí\n去 机场 接 朋友 我们 提前 半个 小时"
        ),
        audioToSpeak = "和家人在一起，我感到非常幸福。"
    ),

    Exercise(
        id = "u56_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "友情",
        targetPinyin = "yǒuqíng",
        targetTranslation = "persahabatan",
        correctAnswer = "persahabatan",
        audioToSpeak = "友情",
        pictureOptions = listOf(
            PictureOption("u56_s5_p1_opt7_1", "persahabatan", "", R.drawable.art_two_friends, true),
            PictureOption("u56_s5_p1_opt7_2", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u56_s5_p1_opt7_3", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u56_s5_p1_opt7_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u56_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persahabatan",
        sentenceWithBlank = "友情 (________)",
        targetHanzi = "友情",
        targetPinyin = "yǒuqíng",
        correctAnswer = "youqing",
        keyboardKeys = listOf("y", "o", "u", "q", "i", "n", "g", "a", "e", "b", "d", "h"),
        audioToSpeak = "友情"
    ),

    Exercise(
        id = "u56_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun jauh terpisah, persahabatan kami tidak pernah berubah.",
        targetHanzi = "虽然 相隔 很远 但 友情 从未 改变",
        targetPinyin = "Suīrán xiānggé hěnyuǎn dàn yǒuqíng cóngwèi gǎibiàn",
        wordChips = listOf("虽然:Suīrán", "相隔:xiānggé", "很远:hěnyuǎn", "但:dàn", "友情:yǒuqíng", "从未:cóngwèi", "改变:gǎibiàn"),
        correctAnswer = "虽然,相隔,很远,但,友情,从未,改变",
        audioToSpeak = "虽然相隔很远，但友情从未改变。"
    ),

    Exercise(
        id = "u56_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s5_p1_m10_1", "幸福", "xìngfú", "bahagia"),
            MatchPairItem("u56_s5_p1_m10_2", "友情", "yǒuqíng", "persahabatan"),
            MatchPairItem("u56_s5_p1_m10_3", "财富", "cáifù", "harta kekayaan"),
            MatchPairItem("u56_s5_p1_m10_4", "改变", "gǎibiàn", "berubah")
        )
    )
)

val bab56Stage5Part2Exercises = listOf(
    Exercise(
        id = "u56_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "友谊",
        targetPinyin = "yǒuyì",
        targetTranslation = "persahabatan erat",
        correctAnswer = "persahabatan erat",
        audioToSpeak = "友谊",
        pictureOptions = listOf(
            PictureOption("u56_s5_p2_opt1_1", "persahabatan erat", "", R.drawable.art_two_friends, true),
            PictureOption("u56_s5_p2_opt1_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u56_s5_p2_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u56_s5_p2_opt1_4", "mandi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u56_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertandingan olahraga ini mempererat persahabatan kedua sekolah.",
        targetHanzi = "这次 比赛 增进 了 两校 的 友谊",
        targetPinyin = "Zhècì bǐsài zēngjìn le liǎngxiào de yǒuyì",
        wordChips = listOf("这次:Zhècì", "比赛:bǐsài", "增进:zēngjìn", "了:le", "两校:liǎngxiào", "的:de", "友谊:yǒuyì"),
        correctAnswer = "这次,比赛,增进,了,两校,的,友谊",
        audioToSpeak = "这次比赛增进了两校的友谊。"
    ),

    Exercise(
        id = "u56_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s5_p2_m3_1", "友谊", "yǒuyì", "persahabatan"),
            MatchPairItem("u56_s5_p2_m3_2", "原谅", "yuánliàng", "memaafkan"),
            MatchPairItem("u56_s5_p2_m3_3", "增进", "zēngjìn", "mempererat"),
            MatchPairItem("u56_s5_p2_m3_4", "错误", "cuòwù", "kesalahan")
        )
    ),

    Exercise(
        id = "u56_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persahabatan",
        sentenceWithBlank = "友谊 (________)",
        targetHanzi = "友谊",
        targetPinyin = "yǒuyì",
        correctAnswer = "youyi",
        keyboardKeys = listOf("y", "o", "u", "i", "a", "e", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "友谊"
    ),

    Exercise(
        id = "u56_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong maafkan kesalahan kecil yang saya perbuat kemarin.",
        targetHanzi = "请 原谅 我 昨天 犯下 的 小 错误",
        targetPinyin = "Qǐng yuánliàng wǒ zuótiān fànxià de xiǎo cuòwù",
        wordChips = listOf("请:Qǐng", "原谅:yuánliàng", "我:wǒ", "昨天:zuótiān", "犯下:fànxià", "的:de", "小:xiǎo", "错误:cuòwù"),
        correctAnswer = "请,原谅,我,昨天,犯下,的,小,错误",
        illustrationRes = 0,
        audioToSpeak = "请原谅我昨天犯下的小错误。"
    ),

    Exercise(
        id = "u56_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学会 互相 原谅 能 让 友谊 更 长久",
        targetPinyin = "Xuéhuì hùxiāng yuánliàng néng ràng yǒuyì gèng chángjiǔ",
        targetTranslation = "Belajar saling memaafkan membuat persahabatan bertahan lebih lama.",
        correctAnswer = "Xuéhuì hùxiāng yuánliàng néng ràng yǒuyì gèng chángjiǔ\n学会 互相 原谅 能 让 友谊 更 长久",
        options = listOf(
            "Xuéhuì hùxiāng yuánliàng néng ràng yǒuyì gèng chángjiǔ\n学会 互相 原谅 能 让 友谊 更 长久",
            "Jiānchí měitiān duànliàn néng ràng shēntǐ gèng qiángzhuàng\n坚持 每天 锻炼 能 让 身体 更 强壮",
            "Rènzhēn fùxí gōngkè néng ràng chéngjì gèng yōuxiù\n认真 复习 功课 能 让 成绩 更 优秀"
        ),
        audioToSpeak = "学会互相原谅能让友谊更长久。"
    ),

    Exercise(
        id = "u56_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原谅",
        targetPinyin = "yuánliàng",
        targetTranslation = "memaafkan",
        correctAnswer = "memaafkan",
        audioToSpeak = "原谅",
        pictureOptions = listOf(
            PictureOption("u56_s5_p2_opt7_1", "memaafkan", "", R.drawable.art_rel_care, true),
            PictureOption("u56_s5_p2_opt7_2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u56_s5_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u56_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u56_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memaafkan / mengampuni",
        sentenceWithBlank = "原谅 (________)",
        targetHanzi = "原谅",
        targetPinyin = "yuánliàng",
        correctAnswer = "yuanliang",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "g", "e", "o", "b", "d", "h"),
        audioToSpeak = "原谅"
    ),

    Exercise(
        id = "u56_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dengan lapang dada memaafkan teman lamanya.",
        targetHanzi = "他 大方 地 原谅 了 自己的 老 朋友",
        targetPinyin = "Tā dàfang de yuánliàng le zìjǐde lǎo péngyou",
        wordChips = listOf("他:Tā", "大方:dàfang", "地:de", "原谅:yuánliàng", "了:le", "自己的:zìjǐde", "老:lǎo", "朋友:péngyou"),
        correctAnswer = "他,大方,地,原谅,了,自己的,老,朋友",
        audioToSpeak = "他大方地原谅了自己的老朋友。"
    ),

    Exercise(
        id = "u56_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s5_p2_m10_1", "爱情", "àiqíng", "cinta"),
            MatchPairItem("u56_s5_p2_m10_2", "幸福", "xìngfú", "bahagia"),
            MatchPairItem("u56_s5_p2_m10_3", "友谊", "yǒuyì", "persahabatan"),
            MatchPairItem("u56_s5_p2_m10_4", "原谅", "yuánliàng", "memaafkan")
        )
    )
)
