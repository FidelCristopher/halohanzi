package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage2Part1Exercises = listOf(
    Exercise(
        id = "u100_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棵",
        targetPinyin = "kē",
        targetTranslation = "satuan pohon / tanaman",
        correctAnswer = "satuan pohon / tanaman",
        audioToSpeak = "棵",
        pictureOptions = listOf(
            PictureOption("u100_s2_p1_opt1_1", "satuan pohon / tanaman", "", R.drawable.art_nature_flower, true),
            PictureOption("u100_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u100_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u100_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u100_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dibandingkan pohon muda di sana, pohon tua ini jauh lebih tinggi dan rimbun.",
        targetHanzi = "与 那 棵 小树 相比 ， 这 棵 古树 更加 茂盛 。",
        targetPinyin = "Yǔ nà kē xiǎoshù xiāngbǐ , zhè kē gǔshù gèngjiā màoshèng .",
        wordChips = listOf("与:Yǔ", "那:nà", "棵:kē", "小树:xiǎoshù", "相比:xiāngbǐ", "，:,", "这:zhè", "棵:kē", "古树:gǔshù", "更加:gèngjiā", "茂盛:màoshèng", "。:."),
        correctAnswer = "与,那,棵,小树,相比,，,这,棵,古树,更加,茂盛,。",
        audioToSpeak = "与那棵小树相比，这棵古树更加茂盛。"
    ),

    Exercise(
        id = "u100_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s2_p1_m3_1", "棵", "kē", "satuan pohon"),
            MatchPairItem("u100_s2_p1_m3_2", "另", "lìng", "yang lain / terpisah"),
            MatchPairItem("u100_s2_p1_m3_3", "突出", "tūchū", "menonjol"),
            MatchPairItem("u100_s2_p1_m3_4", "明显", "míngxiǎn", "nyata / jelas")
        )
    ),

    Exercise(
        id = "u100_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan pohon / tanaman",
        sentenceWithBlank = "棵 (________)",
        targetHanzi = "棵",
        targetPinyin = "kē",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "棵"
    ),

    Exercise(
        id = "u100_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari sudut pandang lain, desain sederhana ini justru memiliki keunggulan biaya yang nyata.",
        targetHanzi = "从 另 一 个 角度 看 ， 这个 设计 优势 很 明显 。",
        targetPinyin = "Cóng lìng yí ge jiǎodù kàn , zhège shèjì yōushì hěn míngxiǎn .",
        wordChips = listOf("从:Cóng", "另:lìng", "一:yí", "个:ge", "角度:jiǎodù", "看:kàn", "，:,", "这个:zhège", "设计:shèjì", "优势:yōushì", "很:hěn", "明显:míngxiǎn", "。:."),
        correctAnswer = "从,另,一,个,角度,看,，,这个,设计,优势,很,明显,。",
        illustrationRes = 0,
        audioToSpeak = "从另一个角度看，这个设计优势很明显。"
    ),

    Exercise(
        id = "u100_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 棵 同 品种 的 果树 结出 的 果实 甜度 差不多 。",
        targetPinyin = "Liǎng kē tóng pǐnzhǒng de guǒshù jiēchū de guǒshí tiándù chàbuduō .",
        targetTranslation = "Buah dari dua pohon buah varietas yang sama memiliki tingkat kemanisan hampir sama.",
        correctAnswer = "Liǎng kē tóng pǐnzhǒng de guǒshù jiēchū de guǒshí tiándù chàbuduō .\n两 棵 同 品种 的 果树 结出 的 果实 甜度 差不多 。",
        options = listOf(
            "Liǎng kē tóng pǐnzhǒng de guǒshù jiēchū de guǒshí tiándù chàbuduō .\n两 棵 同 品种 的 果树 结出 的 果实 甜度 差不多 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "两棵同品种的果树结出的果实甜度差不多。"
    ),

    Exercise(
        id = "u100_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "另",
        targetPinyin = "lìng",
        targetTranslation = "yang lain / terpisah",
        correctAnswer = "yang lain / terpisah",
        audioToSpeak = "另",
        pictureOptions = listOf(
            PictureOption("u100_s2_p1_opt7_1", "yang lain / terpisah", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u100_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u100_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u100_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang lain / terpisah",
        sentenceWithBlank = "另 (________)",
        targetHanzi = "另",
        targetPinyin = "lìng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "另"
    ),

    Exercise(
        id = "u100_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana pertama lebih hemat biaya, sedangkan rencana lain unggul dalam kecepatan.",
        targetHanzi = "第一 方案 成本 低 ， 另 一 方案 则 速度 更 快 。",
        targetPinyin = "Dìyī fāngàn chéngběn dī , lìng yī fāngàn zé sùdù gèng kuài .",
        wordChips = listOf("第一:Dìyī", "方案:fāngàn", "成本:chéngběn", "低:dī", "，:,", "另:lìng", "一:yī", "方案:fāngàn", "则:zé", "速度:sùdù", "更:gèng", "快:kuài", "。:."),
        correctAnswer = "第一,方案,成本,低,，,另,一,方案,则,速度,更,快,。",
        audioToSpeak = "第一方案成本低，另一方案则速度更快。"
    ),

    Exercise(
        id = "u100_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s2_p1_m10_1", "棵", "kē", "batang (pohon)"),
            MatchPairItem("u100_s2_p1_m10_2", "另", "lìng", "lainnya"),
            MatchPairItem("u100_s2_p1_m10_3", "角度", "jiǎodù", "sudut pandang"),
            MatchPairItem("u100_s2_p1_m10_4", "优势", "yōushì", "keunggulan")
        )
    )
)

val bab100Stage2Part2Exercises = listOf(
    Exercise(
        id = "u100_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普通",
        targetPinyin = "pǔtōng",
        targetTranslation = "biasa / umum",
        correctAnswer = "biasa / umum",
        audioToSpeak = "普通",
        pictureOptions = listOf(
            PictureOption("u100_s2_p2_opt1_1", "biasa / umum", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u100_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u100_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u100_s2_p2_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u100_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dibandingkan bahan biasa, bahan baru ini jauh lebih ringan sekaligus tahan lama.",
        targetHanzi = "比起 普通 材料 来 ， 这种 新 材料 更 轻 更 耐用 。",
        targetPinyin = "Bǐqǐ pǔtōng cáiliào lái , zhèzhǒng xīn cáiliào gèng qīng gèng nàiyòng .",
        wordChips = listOf("比起:Bǐqǐ", "普通:pǔtōng", "材料:cáiliào", "来:lái", "，:,", "这种:zhèzhǒng", "新:xīn", "材料:cáiliào", "更:gèng", "轻:qīng", "更:gèng", "耐用:nàiyòng", "。:."),
        correctAnswer = "比起,普通,材料,来,，,这种,新,材料,更,轻,更,耐用,。",
        audioToSpeak = "比起普通材料来，这种新材料更轻更耐用。"
    ),

    Exercise(
        id = "u100_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s2_p2_m3_1", "普通", "pǔtōng", "biasa / umum"),
            MatchPairItem("u100_s2_p2_m3_2", "其次", "qícì", "kedua / berikutnya"),
            MatchPairItem("u100_s2_p2_m3_3", "耐用", "nàiyòng", "awet / tahan lama"),
            MatchPairItem("u100_s2_p2_m3_4", "关键", "guānjiàn", "krusial / kunci")
        )
    ),

    Exercise(
        id = "u100_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biasa / umum",
        sentenceWithBlank = "普通 (________)",
        targetHanzi = "普通",
        targetPinyin = "pǔtōng",
        correctAnswer = "putong",
        keyboardKeys = listOf("p", "u", "t", "o", "n", "g", "a", "e", "i", "b", "d", "s"),
        audioToSpeak = "普通"
    ),

    Exercise(
        id = "u100_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memilih produk pertama-tama lihat keamanannya, kedua barulah mempertimbangkan harga dan tampilan.",
        targetHanzi = "选 产品 首先 看 安全 ， 其次 才 考虑 价格 外观 。",
        targetPinyin = "Xuǎn chǎnpǐn shǒuxiān kàn ānquán , qícì cái kǎolǜ jiàgé wàiguān .",
        wordChips = listOf("选:Xuǎn", "产品:chǎnpǐn", "首先:shǒuxiān", "看:kàn", "安全:ānquán", "，:,", "其次:qícì", "才:cái", "考虑:kǎolǜ", "价格:jiàgé", "外观:wàiguān", "。:."),
        correctAnswer = "选,产品,首先,看,安全,，,其次,才,考虑,价格,外观,。",
        illustrationRes = 0,
        audioToSpeak = "选产品首先看安全，其次才考虑价格外观。"
    ),

    Exercise(
        id = "u100_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 相机 对 普通 消费者 来说 性价比 非常 高 。",
        targetPinyin = "Zhèkuǎn xiàngjī duì pǔtōng xiāofèizhě láishuō xìngjiàbǐ fēicháng gāo .",
        targetTranslation = "Kamera ini bagi konsumen umum memiliki rasio harga terhadap kualitas sangat tinggi.",
        correctAnswer = "Zhèkuǎn xiàngjī duì pǔtōng xiāofèizhě láishuō xìngjiàbǐ fēicháng gāo .\n这款 相机 对 普通 消费者 来说 性价比 非常 高 。",
        options = listOf(
            "Zhèkuǎn xiàngjī duì pǔtōng xiāofèizhě láishuō xìngjiàbǐ fēicháng gāo .\n这款 相机 对 普通 消费者 来说 性价比 非常 高 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "这款相机对普通消费者来说性价比非常高。"
    ),

    Exercise(
        id = "u100_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其次",
        targetPinyin = "qícì",
        targetTranslation = "kedua / berikutnya",
        correctAnswer = "kedua / berikutnya",
        audioToSpeak = "其次",
        pictureOptions = listOf(
            PictureOption("u100_s2_p2_opt7_1", "kedua / berikutnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u100_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u100_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u100_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u100_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedua / berikutnya",
        sentenceWithBlank = "其次 (________)",
        targetHanzi = "其次",
        targetPinyin = "qícì",
        correctAnswer = "qici",
        keyboardKeys = listOf("q", "i", "c", "a", "e", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "其次"
    ),

    Exercise(
        id = "u100_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menilai kursus pertama lihat kualitas pengajar, kedua lihat kelengkapan materi latihan.",
        targetHanzi = "衡量 课程 首先 看 师资 ， 其次 看 练习 体系 。",
        targetPinyin = "Héngliáng kèchéng shǒuxiān kàn shīzī , qícì kàn liànxí tǐxì .",
        wordChips = listOf("衡量:Héngliáng", "课程:kèchéng", "首先:shǒuxiān", "看:kàn", "师资:shīzī", "，:,", "其次:qícì", "看:kàn", "练习:liànxí", "体系:tǐxì", "。:."),
        correctAnswer = "衡量,课程,首先,看,师资,，,其次,看,练习,体系,。",
        audioToSpeak = "衡量课程首先看师资，其次看练习体系。"
    ),

    Exercise(
        id = "u100_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s2_p2_m10_1", "普通", "pǔtōng", "standar / biasa"),
            MatchPairItem("u100_s2_p2_m10_2", "其次", "qícì", "selanjutnya"),
            MatchPairItem("u100_s2_p2_m10_3", "性价比", "xìngjiàbǐ", "nilai ekonomis"),
            MatchPairItem("u100_s2_p2_m10_4", "衡量", "héngliáng", "mengukur / menimbang")
        )
    )
)
