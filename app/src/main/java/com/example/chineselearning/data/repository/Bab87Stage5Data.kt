package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage5Part1Exercises = listOf(
    Exercise(
        id = "u87_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失望",
        targetPinyin = "shīwàng",
        targetTranslation = "kecewa",
        correctAnswer = "kecewa",
        audioToSpeak = "失望",
        pictureOptions = listOf(
            PictureOption("u87_s5_p1_opt1_1", "kecewa", "", R.drawable.art_weather_rain, true),
            PictureOption("u87_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u87_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u87_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u87_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski kali ini tidak menang, jangan kecewa, teruslah berlatih keras.",
        targetHanzi = "虽然 这次 没 夺冠 ， 但 别 失望 ， 继续 加油 。",
        targetPinyin = "Suīrán zhècì méi duóguàn , dàn bié shīwàng , jìxù jiāyóu .",
        wordChips = listOf("虽然:Suīrán", "这次:zhècì", "没:méi", "夺冠:duóguàn", "，:,", "但:dàn", "别:bié", "失望:shīwàng", "，:,", "继续:jìxù", "加油:jiāyóu", "。:."),
        correctAnswer = "虽然,这次,没,夺冠,，,但,别,失望,，,继续,加油,。",
        audioToSpeak = "虽然这次没夺冠，但别失望，继续加油。"
    ),

    Exercise(
        id = "u87_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s5_p1_m3_1", "失望", "shīwàng", "kecewa"),
            MatchPairItem("u87_s5_p1_m3_2", "输", "shū", "kalah"),
            MatchPairItem("u87_s5_p1_m3_3", "经验", "jīngyàn", "pengalaman"),
            MatchPairItem("u87_s5_p1_m3_4", "总结", "zǒngjié", "mengevaluasi")
        )
    ),

    Exercise(
        id = "u87_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecewa",
        sentenceWithBlank = "失望 (________)",
        targetHanzi = "失望",
        targetPinyin = "shīwàng",
        correctAnswer = "shiwang",
        keyboardKeys = listOf("s", "h", "i", "w", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "失望"
    ),

    Exercise(
        id = "u87_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalah dalam satu pertandingan tidak apa-apa, yang penting mengevaluasi pengalaman.",
        targetHanzi = "输 了 一 场 比赛 没关系 ， 重要 的 是 总结 经验 。",
        targetPinyin = "Shū le yì chǎng bǐsài méiguānxi , zhòngyào de shì zǒngjié jīngyàn .",
        wordChips = listOf("输:Shū", "了:le", "一:yì", "场:chǎng", "比赛:bǐsài", "没关系:méiguānxi", "，:,", "重要:zhòngyào", "的:de", "是:shì", "总结:zǒngjié", "经验:jīngyàn", "。:."),
        correctAnswer = "输,了,一,场,比赛,没关系,，,重要,的,是,总结,经验,。",
        illustrationRes = 0,
        audioToSpeak = "输了一场比赛没关系，重要的是总结经验。"
    ),

    Exercise(
        id = "u87_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一定 会 全力以赴 ， 不 让 支持 我们 的 球迷 失望 。",
        targetPinyin = "Wǒmen yídìng huì quánlìyǐfù , bú ràng zhīchí wǒmen de qiúmí shīwàng .",
        targetTranslation = "Kami pasti berjuang sekuat tenaga dan tidak akan mengecewakan penggemar yang mendukung kami.",
        correctAnswer = "Wǒmen yídìng huì quánlìyǐfù , bú ràng zhīchí wǒmen de qiúmí shīwàng .\n我们 一定 会 全力以赴 ， 不 让 支持 我们 的 球迷 失望 。",
        options = listOf(
            "Wǒmen yídìng huì quánlìyǐfù , bú ràng zhīchí wǒmen de qiúmí shīwàng .\n我们 一定 会 全力以赴 ， 不 让 支持 我们 的 球迷 失望 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 餐厅 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "我们一定会全力以赴，不让支持我们的球迷失望。"
    ),

    Exercise(
        id = "u87_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "输",
        targetPinyin = "shū",
        targetTranslation = "kalah",
        correctAnswer = "kalah",
        audioToSpeak = "输",
        pictureOptions = listOf(
            PictureOption("u87_s5_p1_opt7_1", "kalah", "", R.drawable.art_pos_down, true),
            PictureOption("u87_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u87_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u87_s5_p1_opt7_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u87_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalah",
        sentenceWithBlank = "输 (________)",
        targetHanzi = "输",
        targetPinyin = "shū",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "b", "c", "d"),
        audioToSpeak = "输"
    ),

    Exercise(
        id = "u87_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski kalah tipis dua poin, mereka tetap berjabat tangan dengan sportif.",
        targetHanzi = "虽然 只 输 了 两 分 ， 他们 依然 友好 握手 。",
        targetPinyin = "Suīrán zhǐ shū le liǎng fēn , tāmen yīrán yǒuhǎo wòshǒu .",
        wordChips = listOf("虽然:Suīrán", "只:zhǐ", "输:shū", "了:le", "两:liǎng", "分:fēn", "，:,", "他们:tāmen", "依然:yīrán", "友好:yǒuhǎo", "握手:wòshǒu", "。:."),
        correctAnswer = "虽然,只,输,了,两,分,，,他们,依然,友好,握手,。",
        audioToSpeak = "虽然只输了两分，他们依然友好握手。"
    ),

    Exercise(
        id = "u87_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s5_p1_m10_1", "失望", "shīwàng", "putus asa / kecewa"),
            MatchPairItem("u87_s5_p1_m10_2", "输", "shū", "kalah tanding"),
            MatchPairItem("u87_s5_p1_m10_3", "握手", "wòshǒu", "berjabat tangan"),
            MatchPairItem("u87_s5_p1_m10_4", "支持", "zhīchí", "mendukung")
        )
    )
)

val bab87Stage5Part2Exercises = listOf(
    Exercise(
        id = "u87_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赢",
        targetPinyin = "yíng",
        targetTranslation = "menang",
        correctAnswer = "menang",
        audioToSpeak = "赢",
        pictureOptions = listOf(
            PictureOption("u87_s5_p2_opt1_1", "menang", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u87_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u87_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u87_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u87_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim voli kami akhirnya menang dalam pertandingan yang sangat ketat.",
        targetHanzi = "我们 排球 队 终于 赢 了 这 场 激烈 的 比赛 。",
        targetPinyin = "Wǒmen páiqiú duì zhōngyú yíng le zhè chǎng jīliè de bǐsài .",
        wordChips = listOf("我们:Wǒmen", "排球:páiqiú", "队:duì", "终于:zhōngyú", "赢:yíng", "了:le", "这:zhè", "场:chǎng", "激烈:jīliè", "的:de", "比赛:bǐsài", "。:."),
        correctAnswer = "我们,排球,队,终于,赢,了,这,场,激烈,的,比赛,。",
        audioToSpeak = "我们排球队终于赢了这场激烈的比赛。"
    ),

    Exercise(
        id = "u87_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s5_p2_m3_1", "赢", "yíng", "menang"),
            MatchPairItem("u87_s5_p2_m3_2", "赢得", "yíngdé", "memenangkan / meraih"),
            MatchPairItem("u87_s5_p2_m3_3", "掌声", "zhǎngshēng", "tepuk tangan"),
            MatchPairItem("u87_s5_p2_m3_4", "尊重", "zūnzhòng", "penghormatan")
        )
    ),

    Exercise(
        id = "u87_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menang",
        sentenceWithBlank = "赢 (________)",
        targetHanzi = "赢",
        targetPinyin = "yíng",
        correctAnswer = "ying",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "赢"
    ),

    Exercise(
        id = "u87_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sikap sportifnya berhasil meraih tepuk tangan hangat dan rasa hormat seluruh penonton.",
        targetHanzi = "他 的 体育 精神 赢得 了 全场 观众 的 掌声 。",
        targetPinyin = "Tā de tǐyù jīngshén yíngdé le quánchǎng guānzhòng de zhǎngshēng .",
        wordChips = listOf("他:Tā", "的:de", "体育:tǐyù", "精神:jīngshén", "赢得:yíngdé", "了:le", "全场:quánchǎng", "观众:guānzhòng", "的:de", "掌声:zhǎngshēng", "。:."),
        correctAnswer = "他,的,体育,精神,赢得,了,全场,观众,的,掌声,。",
        illustrationRes = 0,
        audioToSpeak = "他的体育精神赢得了全场观众的掌声。"
    ),

    Exercise(
        id = "u87_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "凭借 顽强 的 毅力 ， 她 赢得 了 人生 第一 块 金牌 。",
        targetPinyin = "Píngjiè wánqiáng de yìlì , tā yíngdé le rénshēng dìyī kuài jīnpái .",
        targetTranslation = "Berkat keteguhan tekad, dia memenangkan medali emas pertama dalam hidupnya.",
        correctAnswer = "Píngjiè wánqiáng de yìlì , tā yíngdé le rénshēng dìyī kuài jīnpái .\n凭借 顽强 的 毅力 ， 她 赢得 了 人生 第一 块 金牌 。",
        options = listOf(
            "Píngjiè wánqiáng de yìlì , tā yíngdé le rénshēng dìyī kuài jīnpái .\n凭借 顽强 的 毅力 ， 她 赢得 了 人生 第一 块 金牌 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "凭借顽强的毅力，她赢得了人生第一块金牌。"
    ),

    Exercise(
        id = "u87_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赢得",
        targetPinyin = "yíngdé",
        targetTranslation = "memenangkan / meraih",
        correctAnswer = "memenangkan / meraih",
        audioToSpeak = "赢得",
        pictureOptions = listOf(
            PictureOption("u87_s5_p2_opt7_1", "memenangkan / meraih", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u87_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u87_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u87_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u87_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memenangkan / meraih",
        sentenceWithBlank = "赢得 (________)",
        targetHanzi = "赢得",
        targetPinyin = "yíngdé",
        correctAnswer = "yingde",
        keyboardKeys = listOf("y", "i", "n", "g", "d", "e", "a", "o", "u", "b", "c", "h"),
        audioToSpeak = "赢得"
    ),

    Exercise(
        id = "u87_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Baik menang maupun kalah, bertahan sampai akhir adalah kemenangan sejati.",
        targetHanzi = "无论 输 还是 赢 ， 坚持 下来 就 是 胜利 。",
        targetPinyin = "Wúlùn shū háishì yíng , jiānchí xiàlái jiù shì shènglì .",
        wordChips = listOf("无论:Wúlùn", "输:shū", "还是:háishì", "赢:yíng", "，:,", "坚持:jiānchí", "下来:xiàlái", "就:jiù", "是:shì", "胜利:shènglì", "。:."),
        correctAnswer = "无论,输,还是,赢,，,坚持,下来,就,是,胜利,。",
        audioToSpeak = "无论输还是赢，坚持下来就是胜利。"
    ),

    Exercise(
        id = "u87_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s5_p2_m10_1", "赢", "yíng", "menang"),
            MatchPairItem("u87_s5_p2_m10_2", "赢得", "yíngdé", "meraih / menang"),
            MatchPairItem("u87_s5_p2_m10_3", "金牌", "jīnpái", "medali emas"),
            MatchPairItem("u87_s5_p2_m10_4", "毅力", "yìlì", "keteguhan tekad")
        )
    )
)
