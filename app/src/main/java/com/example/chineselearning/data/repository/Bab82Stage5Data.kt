package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage5Part1Exercises = listOf(
    Exercise(
        id = "u82_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停车场",
        targetPinyin = "tíngchēchǎng",
        targetTranslation = "area parkir",
        correctAnswer = "area parkir",
        audioToSpeak = "停车场",
        pictureOptions = listOf(
            PictureOption("u82_s5_p1_opt1_1", "area parkir", "", R.drawable.art_pos_in, true),
            PictureOption("u82_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u82_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u82_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u82_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sebelah kanan supermarket terdapat area parkir yang sangat luas.",
        targetHanzi = "超市 右边 有 一个 很 大 的 停车场 。",
        targetPinyin = "Chāoshì yòubiān yǒu yígè hěn dà de tíngchēchǎng .",
        wordChips = listOf("超市:Chāoshì", "右边:yòubiān", "有:yǒu", "一个:yígè", "很:hěn", "大:dà", "的:de", "停车场:tíngchēchǎng", "。:."),
        correctAnswer = "超市,右边,有,一个,很,大,的,停车场,。",
        audioToSpeak = "超市右边有一个很大的停车场。"
    ),

    Exercise(
        id = "u82_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s5_p1_m3_1", "停车场", "tíngchēchǎng", "area parkir"),
            MatchPairItem("u82_s5_p1_m3_2", "停止", "tíngzhǐ", "berhenti / hentikan"),
            MatchPairItem("u82_s5_p1_m3_3", "免费", "miǎnfèi", "gratis"),
            MatchPairItem("u82_s5_p1_m3_4", "施工", "shīgōng", "konstruksi jalan")
        )
    ),

    Exercise(
        id = "u82_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "area parkir",
        sentenceWithBlank = "停车场 (________)",
        targetHanzi = "停车场",
        targetPinyin = "tíngchēchǎng",
        correctAnswer = "tingchechang",
        keyboardKeys = listOf("t", "i", "n", "g", "c", "h", "e", "a", "o", "u", "b", "d"),
        audioToSpeak = "停车场"
    ),

    Exercise(
        id = "u82_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena jalan sedang diperbaiki, jalur bus ini sementara dihentikan.",
        targetHanzi = "由于 道路 施工 ， 这 条 线路 暂时 停止 运行 。",
        targetPinyin = "Yóuyú dàolù shīgōng , zhè tiáo xiànlù zànshí tíngzhǐ yùnxíng .",
        wordChips = listOf("由于:Yóuyú", "道路:dàolù", "施工:shīgōng", "，:,", "这:zhè", "条:tiáo", "线路:xiànlù", "暂时:zànshí", "停止:tíngzhǐ", "运行:yùnxíng", "。:."),
        correctAnswer = "由于,道路,施工,，,这,条,线路,暂时,停止,运行,。",
        illustrationRes = 0,
        audioToSpeak = "由于道路施工，这条线路暂时停止运行。"
    ),

    Exercise(
        id = "u82_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 停车场 前 两 小时 免费 停车 。",
        targetPinyin = "Zhège tíngchēchǎng qián liǎng xiǎoshí miǎnfèi tíngchē .",
        targetTranslation = "Area parkir ini gratis parkir untuk dua jam pertama.",
        correctAnswer = "Zhège tíngchēchǎng qián liǎng xiǎoshí miǎnfèi tíngchē .\n这个 停车场 前 两 小时 免费 停车 。",
        options = listOf(
            "Zhège tíngchēchǎng qián liǎng xiǎoshí miǎnfèi tíngchē .\n这个 停车场 前 两 小时 免费 停车 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā tīng gǔdiǎn yīnyuè .\n我们 每天 晚上 都 在 家 听 古典 音乐 。",
            "Zhè jiā cāntīng de jiǎozi hé bāozi dōu hěn xīnxiān .\n这 家 餐厅 的 饺子 和 包子 都 很 新鲜 。"
        ),
        audioToSpeak = "这个停车场前两小时免费停车。"
    ),

    Exercise(
        id = "u82_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停止",
        targetPinyin = "tíngzhǐ",
        targetTranslation = "menghentikan",
        correctAnswer = "menghentikan",
        audioToSpeak = "停止",
        pictureOptions = listOf(
            PictureOption("u82_s5_p1_opt7_1", "menghentikan", "", R.drawable.art_pos_down, true),
            PictureOption("u82_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u82_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u82_s5_p1_opt7_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u82_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berhenti / menghentikan",
        sentenceWithBlank = "停止 (________)",
        targetHanzi = "停止",
        targetPinyin = "tíngzhǐ",
        correctAnswer = "tingzhi",
        keyboardKeys = listOf("t", "i", "n", "g", "z", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "停止"
    ),

    Exercise(
        id = "u82_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu bel berbunyi, seluruh peserta segera berhenti menulis.",
        targetHanzi = "铃声 一 响 ， 大家 立刻 停止 答题 。",
        targetPinyin = "Língshēng yì xiǎng , dàjiā lìkè tíngzhǐ dátí .",
        wordChips = listOf("铃声:Língshēng", "一:yì", "响:xiǎng", "，:,", "大家:dàjiā", "立刻:lìkè", "停止:tíngzhǐ", "答题:dátí", "。:."),
        correctAnswer = "铃声,一,响,，,大家,立刻,停止,答题,。",
        audioToSpeak = "铃声一响，大家立刻停止答题。"
    ),

    Exercise(
        id = "u82_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s5_p1_m10_1", "停车场", "tíngchēchǎng", "tempat parkir"),
            MatchPairItem("u82_s5_p1_m10_2", "停止", "tíngzhǐ", "menghentikan"),
            MatchPairItem("u82_s5_p1_m10_3", "暂时", "zànshí", "sementara"),
            MatchPairItem("u82_s5_p1_m10_4", "立刻", "lìkè", "segera")
        )
    )
)

val bab82Stage5Part2Exercises = listOf(
    Exercise(
        id = "u82_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通",
        targetPinyin = "tōng",
        targetTranslation = "terhubung / lancar",
        correctAnswer = "terhubung / lancar",
        audioToSpeak = "通",
        pictureOptions = listOf(
            PictureOption("u82_s5_p2_opt1_1", "terhubung / lancar", "", R.drawable.art_pos_out, true),
            PictureOption("u82_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u82_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u82_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u82_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan baru ini langsung tembus menuju bandara internasional.",
        targetHanzi = "这 条 新 路 直接 通 往 国际 机场 。",
        targetPinyin = "Zhè tiáo xīn lù zhíjiē tōng wǎng guójì jīchǎng .",
        wordChips = listOf("这:Zhè", "条:tiáo", "新:xīn", "路:lù", "直接:zhíjiē", "通:tōng", "往:wǎng", "国际:guójì", "机场:jīchǎng", "。:."),
        correctAnswer = "这,条,新,路,直接,通,往,国际,机场,。",
        audioToSpeak = "这条新路直接通往国际机场。"
    ),

    Exercise(
        id = "u82_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s5_p2_m3_1", "通", "tōng", "terhubung / tembus"),
            MatchPairItem("u82_s5_p2_m3_2", "晚安", "wǎn’ān", "selamat malam"),
            MatchPairItem("u82_s5_p2_m3_3", "畅通", "chàngtōng", "lancar tanpa macet"),
            MatchPairItem("u82_s5_p2_m3_4", "休息", "xiūxi", "beristirahat")
        )
    ),

    Exercise(
        id = "u82_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terhubung / lancar",
        sentenceWithBlank = "通 (________)",
        targetHanzi = "通",
        targetPinyin = "tōng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "b", "c", "d", "h"),
        audioToSpeak = "通"
    ),

    Exercise(
        id = "u82_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah sampai rumah dengan selamat, selamat malam dan istirahatlah lebih awal.",
        targetHanzi = "我 已经 安全 到 家 了 ， 晚安 ， 早点 休息 。",
        targetPinyin = "Wǒ yǐjīng ānquán dào jiā le , wǎn’ān , zǎodiǎn xiūxi .",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "安全:ānquán", "到:dào", "家:jiā", "了:le", "，:,", "晚安:wǎn’ān", "，:,", "早点:zǎodiǎn", "休息:xiūxi", "。:."),
        correctAnswer = "我,已经,安全,到,家,了,，,晚安,，,早点,休息,。",
        illustrationRes = 0,
        audioToSpeak = "我已经安全到家了，晚安，早点休息。"
    ),

    Exercise(
        id = "u82_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 堵车 的 路段 现在 终于 通 了 。",
        targetPinyin = "Gāngcái dǔchē de lùduàn xiànzài zhōngyú tōng le .",
        targetTranslation = "Ruas jalan yang tadi macet sekarang akhirnya sudah lancar kembali.",
        correctAnswer = "Gāngcái dǔchē de lùduàn xiànzài zhōngyú tōng le .\n刚才 堵车 的 路段 现在 终于 通 了 。",
        options = listOf(
            "Gāngcái dǔchē de lùduàn xiànzài zhōngyú tōng le .\n刚才 堵车 的 路段 现在 终于 通 了 。",
            "Jīntiān tiānqì fēicháng liángkuai , shìhé qù hǎibiān .\n今天 天气 非常 凉快 ， 适合 去 海边 。",
            "Dìdi měitiān wǎnshang dōu gēn bàba xià xiàngqí .\n弟弟 每天 晚上 都 跟 爸爸 下 象棋 。"
        ),
        audioToSpeak = "刚才堵车的路段现在终于通了。"
    ),

    Exercise(
        id = "u82_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚安",
        targetPinyin = "wǎn’ān",
        targetTranslation = "selamat malam",
        correctAnswer = "selamat malam",
        audioToSpeak = "晚安",
        pictureOptions = listOf(
            PictureOption("u82_s5_p2_opt7_1", "selamat malam", "", R.drawable.art_action_sleep, true),
            PictureOption("u82_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u82_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u82_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u82_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selamat malam",
        sentenceWithBlank = "晚安 (________)",
        targetHanzi = "晚安",
        targetPinyin = "wǎn’ān",
        correctAnswer = "wanan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "g", "b", "d", "h", "t"),
        audioToSpeak = "晚安"
    ),

    Exercise(
        id = "u82_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum tidur jangan lupa ucapkan selamat malam kepada orang tua.",
        targetHanzi = "睡觉 前 别 忘 了 跟 父母 说 晚安 。",
        targetPinyin = "Shuìjiào qián bié wàng le gēn fùmǔ shuō wǎn’ān .",
        wordChips = listOf("睡觉:Shuìjiào", "前:qián", "别:bié", "忘:wàng", "了:le", "跟:gēn", "父母:fùmǔ", "说:shuō", "晚安:wǎn’ān", "。:."),
        correctAnswer = "睡觉,前,别,忘,了,跟,父母,说,晚安,。",
        audioToSpeak = "睡觉前别忘了跟父母说晚安。"
    ),

    Exercise(
        id = "u82_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s5_p2_m10_1", "通", "tōng", "tembus / lancar"),
            MatchPairItem("u82_s5_p2_m10_2", "晚安", "wǎn’ān", "selamat tidur"),
            MatchPairItem("u82_s5_p2_m10_3", "路段", "lùduàn", "ruas jalan"),
            MatchPairItem("u82_s5_p2_m10_4", "直接", "zhíjiē", "langsung")
        )
    )
)
