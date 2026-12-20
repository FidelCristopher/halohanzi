package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab34Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (甜 -> manis)
    Exercise(
        id = "u34_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甜",
        targetPinyin = "tián",
        targetTranslation = "manis",
        correctAnswer = "manis",
        audioToSpeak = "甜",
        pictureOptions = listOf(
            PictureOption("u34_s2_p1_opt1", "manis", "", R.drawable.ic_food_fruits, true),
            PictureOption("u34_s2_p1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u34_s2_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u34_s2_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Semangka ini airnya banyak rasanya manis.)
    Exercise(
        id = "u34_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semangka ini kandungan airnya banyak, rasanya sangat manis.",
        targetHanzi = "这个 西瓜 水分 很 多 ， 味道 非常 甜 。",
        targetPinyin = "Zhège xīguā shuǐfèn hěn duō , wèidào fēicháng tián .",
        wordChips = listOf("这个:zhège", "西瓜:xīguā", "水分:shuǐfèn", "很:hěn", "多:duō", "，:,", "味道:wèidào", "非常:fēicháng", "甜:tián", "。:."),
        correctAnswer = "这个,西瓜,水分,很,多,，,味道,非常,甜,。",
        audioToSpeak = "这个西瓜水分很多，味道非常甜。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Manis & Gula)
    Exercise(
        id = "u34_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p1_m1", "甜", "tián", "manis"),
            MatchPairItem("u34_s2_p1_m2", "糖", "táng", "gula / permen"),
            MatchPairItem("u34_s2_p1_m3", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u34_s2_p1_m4", "睡觉", "shuìjiào", "tidur")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (manis -> tián)
    Exercise(
        id = "u34_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manis",
        sentenceWithBlank = "甜 (________)",
        targetHanzi = "甜",
        targetPinyin = "tián",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "甜"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak sebelum tidur jangan makan terlalu banyak permen.",
        targetHanzi = "小 孩子 睡觉 前 别 吃 太 多 糖 。",
        targetPinyin = "Xiǎo háizi shuìjiào qián bié chī tài duō táng .",
        wordChips = listOf("小:xiǎo", "孩子:háizi", "睡觉:shuìjiào", "前:qián", "别:bié", "吃:chī", "太:tài", "多:duō", "糖:táng", "。:."),
        correctAnswer = "小,孩子,睡觉,前,别,吃,太,多,糖,。",
        illustrationRes = 0,
        audioToSpeak = "小孩子睡觉前别吃太多糖。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 杯 咖啡 没 放 糖 ， 有点儿 苦 。",
        targetPinyin = "Zhè bēi kāfēi méi fàng táng , yǒudiǎnr kǔ .",
        targetTranslation = "Secangkir kopi ini tidak diberi gula, terasa agak pahit.",
        correctAnswer = "Zhè bēi kāfēi méi fàng táng , yǒudiǎnr kǔ .\n这 杯 咖啡 没 放 糖 ， 有点儿 苦 。",
        options = listOf(
            "Zhè bēi kāfēi méi fàng táng , yǒudiǎnr kǔ .\n这 杯 咖啡 没 放 糖 ， 有点儿 苦 。",
            "Zhè wǎn lǜchá méi fàng táng , yǒudiǎnr sè .\n这 碗 绿茶 没 放 糖 ， 有点儿 涩 。",
            "Zhè pán kǔguā méi fàng táng , yǒudiǎnr nánchī .\n这 盘 苦瓜 没 放 糖 ， 有点儿 难吃 。"
        ),
        audioToSpeak = "这杯咖啡没放糖，有点儿苦。"
    ),

    // 7. Soal 7: Pilihan Gambar (糖 -> gula / permen)
    Exercise(
        id = "u34_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糖",
        targetPinyin = "táng",
        targetTranslation = "gula / permen",
        correctAnswer = "gula / permen",
        audioToSpeak = "糖",
        pictureOptions = listOf(
            PictureOption("u34_s2_p1_opt7_1", "gula / permen", "", R.drawable.ic_food_apple, true),
            PictureOption("u34_s2_p1_opt7_2", "kopi", "", R.drawable.ic_drink_coffee, false),
            PictureOption("u34_s2_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u34_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (gula -> táng)
    Exercise(
        id = "u34_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gula / permen",
        sentenceWithBlank = "糖 (________)",
        targetHanzi = "糖",
        targetPinyin = "táng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "糖"
    ),

    // 9. Soal 9: Susun Kalimat (Kue ini sangat manis, anak-anak suka.)
    Exercise(
        id = "u34_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kue ini sangat manis, anak-anak suka makan.",
        targetHanzi = "这个 蛋糕 很 甜 ， 小孩 很 喜欢 吃 。",
        targetPinyin = "Zhège dàngāo hěn tián , xiǎohái hěn xǐhuan chī .",
        wordChips = listOf("这个:zhège", "蛋糕:dàngāo", "很:hěn", "甜:tián", "，:,", "小孩:xiǎohái", "很:hěn", "喜欢:xǐhuan", "吃:chī", "。:."),
        correctAnswer = "这个,蛋糕,很,甜,，,小孩,很,喜欢,吃,。",
        audioToSpeak = "这个蛋糕很甜，小孩很喜欢吃。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Manis & Gula)
    Exercise(
        id = "u34_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p1_m10_1", "甜", "tián", "manis"),
            MatchPairItem("u34_s2_p1_m2", "糖", "táng", "gula / permen"),
            MatchPairItem("u34_s2_p1_m3", "咖啡", "kāfēi", "kopi"),
            MatchPairItem("u34_s2_p1_m4", "蛋糕", "dàngāo", "kue bolu / tart")
        )
    )
)

val bab34Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (尝 -> mencicipi)
    Exercise(
        id = "u34_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尝",
        targetPinyin = "cháng",
        targetTranslation = "mencicipi",
        correctAnswer = "mencicipi",
        audioToSpeak = "尝",
        pictureOptions = listOf(
            PictureOption("u34_s2_p2_opt1", "mencicipi", "", R.drawable.ic_food_delicious, true),
            PictureOption("u34_s2_p2_opt2", "menu", "", R.drawable.art_food_restaurant, false),
            PictureOption("u34_s2_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u34_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Ini masakan baru saya, cepat cicipi.)
    Exercise(
        id = "u34_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah masakan yang baru saya buat, cepatlah datang cicipi.",
        targetHanzi = "这是 我 刚 做 的 菜 ， 快 来 尝尝 。",
        targetPinyin = "Zhèshì wǒ gāng zuò de cài , kuài lái chángchang .",
        wordChips = listOf("这是:zhèshì", "我:wǒ", "刚:gāng", "做:zuò", "的:de", "菜:cài", "，:,", "快:kuài", "来:lái", "尝尝:chángchang", "。:."),
        correctAnswer = "这是,我,刚,做,的,菜,，,快,来,尝尝,。",
        audioToSpeak = "这是我刚做的菜，快来尝尝。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mencicipi & Menu)
    Exercise(
        id = "u34_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p2_m1", "尝", "cháng", "mencicipi"),
            MatchPairItem("u34_s2_p2_m2", "菜单", "càidān", "daftar menu"),
            MatchPairItem("u34_s2_p2_m3", "服务员", "fúwùyuán", "pelayan restoran"),
            MatchPairItem("u34_s2_p2_m4", "点菜", "diǎncài", "memesan makanan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mencicipi -> cháng)
    Exercise(
        id = "u34_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencicipi",
        sentenceWithBlank = "尝 (________)",
        targetHanzi = "尝",
        targetPinyin = "cháng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "尝"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelayan, tolong ambilkan kami satu buku menu.",
        targetHanzi = "服务员 ， 请 给 我们 拿 一 份 菜单 。",
        targetPinyin = "Fúwùyuán , qǐng gěi wǒmen ná yí fèn càidān .",
        wordChips = listOf("服务员:fúwùyuán", "，:,", "请:qǐng", "给:gěi", "我们:wǒmen", "拿:ná", "一:yí", "份:fèn", "菜单:càidān", "。:."),
        correctAnswer = "服务员,，,请,给,我们,拿,一,份,菜单,。",
        illustrationRes = 0,
        audioToSpeak = "服务员，请给我们拿一份菜单。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "菜单 上 有 很多 中国 特色 菜 。",
        targetPinyin = "Càidān shang yǒu hěnduō Zhōngguó tèsè cài .",
        targetTranslation = "Di buku menu ada banyak masakan khas Tiongkok.",
        correctAnswer = "Càidān shang yǒu hěnduō Zhōngguó tèsè cài .\n菜单 上 有 很多 中国 特色 菜 。",
        options = listOf(
            "Càidān shang yǒu hěnduō Zhōngguó tèsè cài .\n菜单 上 有 很多 中国 特色 菜 。",
            "Shūjià shang yǒu hěnduō gǔdài lìshǐ shū .\n书架 上 有 很多 古代 历史 书 。",
            "Zhuōzi shang yǒu hěnduō xīnxiān rè fàncài .\n桌子 上 有 很多 新鲜 热 饭菜 。"
        ),
        audioToSpeak = "菜单上有很多中国特色菜。"
    ),

    // 7. Soal 7: Pilihan Gambar (菜单 -> daftar menu)
    Exercise(
        id = "u34_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "菜单",
        targetPinyin = "càidān",
        targetTranslation = "daftar menu",
        correctAnswer = "daftar menu",
        audioToSpeak = "菜单",
        pictureOptions = listOf(
            PictureOption("u34_s2_p2_opt7_1", "daftar menu", "", R.drawable.art_food_restaurant, true),
            PictureOption("u34_s2_p2_opt7_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u34_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (daftar menu -> càidān)
    Exercise(
        id = "u34_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daftar menu",
        sentenceWithBlank = "菜单 (________)",
        targetHanzi = "菜单",
        targetPinyin = "càidān",
        correctAnswer = "caidan",
        keyboardKeys = listOf("c", "a", "i", "d", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "菜单"
    ),

    // 9. Soal 9: Susun Kalimat (Kamu pernah cicipi bebek panggang Beijing?)
    Exercise(
        id = "u34_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu pernah mencicipi rasa bebek panggang Beijing tidak?",
        targetHanzi = "你 尝 过 北京 烤鸭 的 味道 没有 ？",
        targetPinyin = "Nǐ cháng guo Běijīng kǎoyā de wèidào méiyǒu ?",
        wordChips = listOf("你:nǐ", "尝:cháng", "过:guo", "北京:Běijīng", "烤鸭:kǎoyā", "的:de", "味道:wèidào", "没有:méiyǒu", "？:?"),
        correctAnswer = "你,尝,过,北京,烤鸭,的,味道,没有,？",
        audioToSpeak = "你尝过北京烤鸭的味道没有？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cicipi & Menu)
    Exercise(
        id = "u34_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p2_m10_1", "尝", "cháng", "mencicipi"),
            MatchPairItem("u34_s2_p2_m10_2", "菜单", "càidān", "daftar menu"),
            MatchPairItem("u34_s2_p2_m3", "烤鸭", "kǎoyā", "bebek panggang"),
            MatchPairItem("u34_s2_p2_m4", "特色", "tèsè", "khas / unik")
        )
    )
)
