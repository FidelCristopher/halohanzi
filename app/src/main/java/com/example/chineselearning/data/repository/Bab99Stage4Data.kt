package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage4Part1Exercises = listOf(
    Exercise(
        id = "u99_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继续",
        targetPinyin = "jìxù",
        targetTranslation = "melanjutkan",
        correctAnswer = "melanjutkan",
        audioToSpeak = "继续",
        pictureOptions = listOf(
            PictureOption("u99_s4_p1_opt1_1", "melanjutkan", "", R.drawable.art_sport_running, true),
            PictureOption("u99_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u99_s4_p1_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u99_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u99_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan teknologi itu akan melanjutkan riset mendalam untuk inovasi produk masa depan.",
        targetHanzi = "科技 企业 将 继续 加大 研发 投入 推动 创新 。",
        targetPinyin = "Kējì qǐyè jiāng jìxù jiādà yánfā tóurù tuīdòng chuàngxīn .",
        wordChips = listOf("科技:Kējì", "企业:qǐyè", "将:jiāng", "继续:jìxù", "加大:jiādà", "研发:yánfā", "投入:tóurù", "推动:tuīdòng", "创新:chuàngxīn", "。:."),
        correctAnswer = "科技,企业,将,继续,加大,研发,投入,推动,创新,。",
        audioToSpeak = "科技企业将继续加大研发投入推动创新。"
    ),

    Exercise(
        id = "u99_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s4_p1_m3_1", "继续", "jìxù", "melanjutkan"),
            MatchPairItem("u99_s4_p1_m3_2", "来不及", "láibují", "tidak sempat / terlambat"),
            MatchPairItem("u99_s4_p1_m3_3", "研发", "yánfā", "riset & pengembangan"),
            MatchPairItem("u99_s4_p1_m3_4", "转型", "zhuǎnxíng", "transformasi")
        )
    ),

    Exercise(
        id = "u99_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melanjutkan",
        sentenceWithBlank = "继续 (________)",
        targetHanzi = "继续",
        targetPinyin = "jìxù",
        correctAnswer = "jixu",
        keyboardKeys = listOf("j", "i", "x", "u", "a", "e", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "继续"
    ),

    Exercise(
        id = "u99_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perubahan pasar berlangsung sangat cepat; bila ragu beradaptasi maka sudah terlambat.",
        targetHanzi = "市场 变化 迅速 ， 若 不 及时 转型 就 来不及 了 。",
        targetPinyin = "Shìchǎng biànhuà xùnsù , ruò bù jíshí zhuǎnxíng jiù láibují le .",
        wordChips = listOf("市场:Shìchǎng", "变化:biànhuà", "迅速:xùnsù", "，:,", "若:ruò", "不:bù", "及时:jíshí", "转型:zhuǎnxíng", "就:jiù", "来不及:láibují", "了:le", "。:."),
        correctAnswer = "市场,变化,迅速,，,若,不,及时,转型,就,来不及,了,。",
        illustrationRes = 0,
        audioToSpeak = "市场变化迅速，若不及时转型就来不及了。"
    ),

    Exercise(
        id = "u99_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 一代 青年 将 继续 推动 绿色 经济 向前 发展 。",
        targetPinyin = "Xīn yídài qīngnián jiāng jìxù tuīdòng lǜsè jīngjì xiàngqián fāzhǎn .",
        targetTranslation = "Generasi muda baru akan terus mendorong ekonomi hijau melangkah maju.",
        correctAnswer = "Xīn yídài qīngnián jiāng jìxù tuīdòng lǜsè jīngjì xiàngqián fāzhǎn .\n新 一代 青年 将 继续 推动 绿色 经济 向前 发展 。",
        options = listOf(
            "Xīn yídài qīngnián jiāng jìxù tuīdòng lǜsè jīngjì xiàngqián fāzhǎn .\n新 一代 青年 将 继续 推动 绿色 经济 向前 发展 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "新一代青年将继续推动绿色经济向前发展。"
    ),

    Exercise(
        id = "u99_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来不及",
        targetPinyin = "láibují",
        targetTranslation = "tidak sempat / terlambat",
        correctAnswer = "tidak sempat / terlambat",
        audioToSpeak = "来不及",
        pictureOptions = listOf(
            PictureOption("u99_s4_p1_opt7_1", "tidak sempat / terlambat", "", R.drawable.art_time_clock, true),
            PictureOption("u99_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u99_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u99_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u99_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak sempat / terlambat",
        sentenceWithBlank = "来不及 (________)",
        targetHanzi = "来不及",
        targetPinyin = "láibují",
        correctAnswer = "laibuji",
        keyboardKeys = listOf("l", "a", "i", "b", "u", "j", "e", "o", "n", "g", "d", "s"),
        audioToSpeak = "来不及"
    ),

    Exercise(
        id = "u99_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu pendaftaran seminar tren masa depan hampir habis, kalau menunda lagi pasti tidak sempat.",
        targetHanzi = "峰会 报名 马上 截止 ， 再 犹豫 就 来不及 了 。",
        targetPinyin = "Fēnghuì bàomíng mǎshàng jiézhǐ , zài yóuyù jiù láibují le .",
        wordChips = listOf("峰会:Fēnghuì", "报名:bàomíng", "马上:mǎshàng", "截止:jiézhǐ", "，:,", "再:zài", "犹豫:yóuyù", "就:jiù", "来不及:láibují", "了:le", "。:."),
        correctAnswer = "峰会,报名,马上,截止,，,再,犹豫,就,来不及,了,。",
        audioToSpeak = "峰会报名马上截止，再犹豫就来不及了。"
    ),

    Exercise(
        id = "u99_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s4_p1_m10_1", "继续", "jìxù", "terus berjalan"),
            MatchPairItem("u99_s4_p1_m10_2", "来不及", "láibují", "keburu terlambat"),
            MatchPairItem("u99_s4_p1_m10_3", "迅速", "xùnsù", "sangat cepat"),
            MatchPairItem("u99_s4_p1_m10_4", "推动", "tuīdòng", "mendorong")
        )
    )
)

val bab99Stage4Part2Exercises = listOf(
    Exercise(
        id = "u99_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "葡萄",
        targetPinyin = "pútao",
        targetTranslation = "anggur",
        correctAnswer = "anggur",
        audioToSpeak = "葡萄",
        pictureOptions = listOf(
            PictureOption("u99_s4_p2_opt1_1", "anggur", "", R.drawable.art_nature_flower, true),
            PictureOption("u99_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u99_s4_p2_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u99_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u99_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berkat logistik rantai dingin, buah anggur segar dari barat dapat tiba keesokan harinya.",
        targetHanzi = "借助 冷链 物流 ， 新鲜 葡萄 次日 就 能 送达 。",
        targetPinyin = "Jièzhù lěngliàn wùliú , xīnxiān pútao cìrì jiù néng sòngdá .",
        wordChips = listOf("借助:Jièzhù", "冷链:lěngliàn", "物流:wùliú", "，:,", "新鲜:xīnxiān", "葡萄:pútao", "次日:cìrì", "就:jiù", "能:néng", "送达:sòngdá", "。:."),
        correctAnswer = "借助,冷链,物流,，,新鲜,葡萄,次日,就,能,送达,。",
        audioToSpeak = "借助冷链物流，新鲜葡萄次日就能送达。"
    ),

    Exercise(
        id = "u99_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s4_p2_m3_1", "葡萄", "pútao", "buah anggur"),
            MatchPairItem("u99_s4_p2_m3_2", "前后", "qiánhòu", "sebelum & sesudah"),
            MatchPairItem("u99_s4_p2_m3_3", "物流", "wùliú", "logistik"),
            MatchPairItem("u99_s4_p2_m3_4", "对比", "duìbǐ", "perbandingan")
        )
    ),

    Exercise(
        id = "u99_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggur",
        sentenceWithBlank = "葡萄 (________)",
        targetHanzi = "葡萄",
        targetPinyin = "pútao",
        correctAnswer = "putao",
        keyboardKeys = listOf("p", "u", "t", "a", "o", "e", "i", "n", "g", "b", "d", "s"),
        audioToSpeak = "葡萄"
    ),

    Exercise(
        id = "u99_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membandingkan foto sebelum dan sesudah renovasi, wajah kawasan ini berubah luar biasa.",
        targetHanzi = "对比 改造 前后 的 照片 ， 街区 发生 了 巨大 变化 。",
        targetPinyin = "Duìbǐ gǎizào qiánhòu de zhàopiàn , jiēqū fāshēng le jùdà biànhuà .",
        wordChips = listOf("对比:Duìbǐ", "改造:gǎizào", "前后:qiánhòu", "的:de", "照片:zhàopiàn", "，:,", "街区:jiēqū", "发生:fāshēng", "了:le", "巨大:jùdà", "变化:biànhuà", "。:."),
        correctAnswer = "对比,改造,前后,的,照片,，,街区,发生,了,巨大,变化,。",
        illustrationRes = 0,
        audioToSpeak = "对比改造前后的照片，街区发生了巨大变化。"
    ),

    Exercise(
        id = "u99_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如今 农户 通过 直播 电商 把 优质 葡萄 卖到 全国 。",
        targetPinyin = "Rújīn nónghù tōngguò zhíbō diànshāng bǎ yōuzhì pútao màidào quánguó .",
        targetTranslation = "Kini petani menjual anggur unggulan ke seluruh negeri melalui siaran langsung e-commerce.",
        correctAnswer = "Rújīn nónghù tōngguò zhíbō diànshāng bǎ yōuzhì pútao màidào quánguó .\n如今 农户 通过 直播 电商 把 优质 葡萄 卖到 全国 。",
        options = listOf(
            "Rújīn nónghù tōngguò zhíbō diànshāng bǎ yōuzhì pútao màidào quánguó .\n如今 农户 通过 直播 电商 把 优质 葡萄 卖到 全国 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "如今农户通过直播电商把优质葡萄卖到全国。"
    ),

    Exercise(
        id = "u99_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前后",
        targetPinyin = "qiánhòu",
        targetTranslation = "sebelum & sesudah / sekitar",
        correctAnswer = "sebelum & sesudah / sekitar",
        audioToSpeak = "前后",
        pictureOptions = listOf(
            PictureOption("u99_s4_p2_opt7_1", "sebelum & sesudah / sekitar", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u99_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u99_s4_p2_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u99_s4_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u99_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelum & sesudah / sekitar",
        sentenceWithBlank = "前后 (________)",
        targetHanzi = "前后",
        targetPinyin = "qiánhòu",
        correctAnswer = "qianhou",
        keyboardKeys = listOf("q", "i", "a", "n", "h", "o", "u", "e", "g", "b", "d", "s"),
        audioToSpeak = "前后"
    ),

    Exercise(
        id = "u99_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pembangunan sistem kereta cepat lintas wilayah itu memakan waktu sekitar lima tahun.",
        targetHanzi = "这 条 新 线路 从 规划 到 通车 前后 用了 五年 。",
        targetPinyin = "Zhè tiáo xīn xiànlù cóng guīhuà dào tōngchē qiánhòu yòngle wǔnián .",
        wordChips = listOf("这:Zhè", "条:tiáo", "新:xīn", "线路:xiànlù", "从:cóng", "规划:guīhuà", "到:dào", "通车:tōngchē", "前后:qiánhòu", "用了:yòngle", "五年:wǔnián", "。:."),
        correctAnswer = "这,条,新,线路,从,规划,到,通车,前后,用了,五年,。",
        audioToSpeak = "这条新线路从规划到通车前后用了五年。"
    ),

    Exercise(
        id = "u99_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s4_p2_m10_1", "葡萄", "pútao", "anggur segar"),
            MatchPairItem("u99_s4_p2_m10_2", "前后", "qiánhòu", "kurang lebih / depan-belakang"),
            MatchPairItem("u99_s4_p2_m10_3", "电商", "diànshāng", "e-commerce"),
            MatchPairItem("u99_s4_p2_m10_4", "规划", "guīhuà", "perencanaan")
        )
    )
)
