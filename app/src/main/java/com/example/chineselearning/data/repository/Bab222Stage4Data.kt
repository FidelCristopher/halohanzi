package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab222Stage4Part1Exercises = listOf(
    Exercise(
        id = "u222_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "石油是现代工业非常重要的基础原料",
        targetPinyin = "Shíyóu shì xiàndài gōngyè fēicháng zhòngyào de jīchǔ yuánliào",
        targetTranslation = "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
        dialogueSpeakerText = "科学家正在研发更环保的航空燃料",
        dialogueSpeakerPinyin = "Kēxuéjiā zhèngzài yánfā gèng huánbǎo de hángkōng ránliào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "石油:Shíyóu", "原料:yuánliào", "基础:jīchǔ", "是:shì", "的:de", "工业:gōngyè", "现代:xiàndài", "重要:zhòngyào"),
        correctAnswer = "石油,是,现代,工业,非常,重要,的,基础,原料",
        audioToSpeak = "石油是现代工业非常重要的基础原料"
    ),
    Exercise(
        id = "u222_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "科学家正在研发更环保的航空燃料",
        targetPinyin = "Kēxuéjiā zhèngzài yánfā gèng huánbǎo de hángkōng ránliào",
        targetTranslation = "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
        dialogueSpeakerText = "石油是现代工业非常重要的基础原料",
        dialogueSpeakerPinyin = "Shíyóu shì xiàndài gōngyè fēicháng zhòngyào de jīchǔ yuánliào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("更:gèng", "研发:yánfā", "科学家:Kēxuéjiā", "航空:hángkōng", "的:de", "正在:zhèngzài", "燃料:ránliào", "环保:huánbǎo"),
        correctAnswer = "科学家,正在,研发,更,环保,的,航空,燃料",
        audioToSpeak = "科学家正在研发更环保的航空燃料"
    ),
    Exercise(
        id = "u222_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "石油是现代工业非常重要的基础原料",
        targetPinyin = "Shíyóu shì xiàndài gōngyè fēicháng zhòngyào de jīchǔ yuánliào",
        targetTranslation = "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
        sentenceWithBlank = "____ 是 现代 工业 非常 重要 的 基础 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("石油:Shíyóu", "原料:yuánliào", "非常:fēicháng", "基础:jīchǔ"),
        correctAnswer = "石油,原料",
        audioToSpeak = "石油是现代工业非常重要的基础原料"
    ),
    Exercise(
        id = "u222_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "科学家正在研发更环保的航空燃料",
        targetPinyin = "Kēxuéjiā zhèngzài yánfā gèng huánbǎo de hángkōng ránliào",
        targetTranslation = "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
        sentenceWithBlank = "____ 正在 研发 更 环保 的 航空 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("科学家:Kēxuéjiā", "燃料:ránliào", "更:gèng", "研发:yánfā"),
        correctAnswer = "科学家,燃料",
        audioToSpeak = "科学家正在研发更环保的航空燃料"
    ),
    Exercise(
        id = "u222_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "石油",
        targetPinyin = "shíyóu",
        targetTranslation = "minyak bumi",
        correctAnswer = "minyak bumi",
        audioToSpeak = "石油",
        pictureOptions = listOf(
            PictureOption("u222_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u222_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u222_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u222_s4_p1_opt1_1", "minyak bumi", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u222_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "燃料",
        targetPinyin = "ránliào",
        targetTranslation = "bahan bakar",
        correctAnswer = "bahan bakar",
        audioToSpeak = "燃料",
        pictureOptions = listOf(
            PictureOption("u222_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u222_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u222_s4_p1_opt2_1", "bahan bakar", "", R.drawable.art_weather_hot, true),
            PictureOption("u222_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u222_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "备用",
        targetPinyin = "bèiyòng",
        targetTranslation = "cadangan / untuk jaga-jaga",
        correctAnswer = "cadangan / untuk jaga-jaga",
        audioToSpeak = "备用",
        pictureOptions = listOf(
            PictureOption("u222_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u222_s4_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u222_s4_p1_q3_pc1_opt4", "cadangan / untuk jaga-jaga", "", R.drawable.art_edu_notebook, true),
            PictureOption("u222_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u222_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s4_p1_m3_1", "石油", "shíyóu", "minyak bumi"),
            MatchPairItem("u222_s4_p1_m3_2", "燃料", "ránliào", "bahan bakar"),
            MatchPairItem("u222_s4_p1_m3_3", "备用", "bèiyòng", "cadangan / untuk jaga-jaga")
        )
    ),

    Exercise(
        id = "u222_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minyak bumi",
        sentenceWithBlank = "石油 (________)",
        targetHanzi = "石油",
        targetPinyin = "shíyóu",
        correctAnswer = "shiyou",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "u", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "石油"
    ),

    Exercise(
        id = "u222_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan bakar",
        sentenceWithBlank = "燃料 (________)",
        targetHanzi = "燃料",
        targetPinyin = "ránliào",
        correctAnswer = "ranliao",
        keyboardKeys = listOf("r", "a", "n", "l", "i", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "燃料"
    ),

    Exercise(
        id = "u222_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "石油 是 现代 工业 非常 重要 的 基础 原料",
        targetPinyin = "Shíyóu shì xiàndài gōngyè fēicháng zhòngyào de jīchǔ yuánliào",
        targetTranslation = "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
        correctAnswer = "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
        audioToSpeak = "石油是现代工业非常重要的基础原料",
        options = listOf(
            "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
            "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
            "Makan sarapan bergizi bisa mengisi energi untuk seharian.",
            "Dia selalu penuh energi positif membuat orang merasa hangat."
        )
    ),

    Exercise(
        id = "u222_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "科学家 正在 研发 更 环保 的 航空 燃料",
        targetPinyin = "Kēxuéjiā zhèngzài yánfā gèng huánbǎo de hángkōng ránliào",
        targetTranslation = "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
        correctAnswer = "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "科学家正在研发更环保的航空燃料",
        options = listOf(
            "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
            "Tolong simpan kunci cadangan di tempat yang aman.",
            "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
            "Manajer menerima saran perbaikan yang diajukan tim kami."
        )
    ),

    Exercise(
        id = "u222_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
        targetHanzi = "石油 是 现代 工业 非常 重要 的 基础 原料",
        targetPinyin = "Shíyóu shì xiàndài gōngyè fēicháng zhòngyào de jīchǔ yuánliào",
        wordChips = listOf("非常:fēicháng", "石油:Shíyóu", "原料:yuánliào", "基础:jīchǔ", "是:shì", "的:de", "工业:gōngyè", "现代:xiàndài", "重要:zhòngyào"),
        correctAnswer = "石油,是,现代,工业,非常,重要,的,基础,原料",
        illustrationRes = 0,
        audioToSpeak = "石油是现代工业非常重要的基础原料"
    ),

    Exercise(
        id = "u222_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
        targetHanzi = "科学家 正在 研发 更 环保 的 航空 燃料",
        targetPinyin = "Kēxuéjiā zhèngzài yánfā gèng huánbǎo de hángkōng ránliào",
        wordChips = listOf("更:gèng", "研发:yánfā", "科学家:Kēxuéjiā", "航空:hángkōng", "的:de", "正在:zhèngzài", "燃料:ránliào", "环保:huánbǎo"),
        correctAnswer = "科学家,正在,研发,更,环保,的,航空,燃料",
        audioToSpeak = "科学家正在研发更环保的航空燃料"
    )
)

val bab222Stage4Part2Exercises = listOf(
    Exercise(
        id = "u222_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "燃料",
        targetPinyin = "ránliào",
        targetTranslation = "bahan bakar",
        correctAnswer = "bahan bakar",
        audioToSpeak = "燃料",
        pictureOptions = listOf(
            PictureOption("u222_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u222_s4_p2_opt1_1", "bahan bakar", "", R.drawable.art_weather_hot, true),
            PictureOption("u222_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u222_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u222_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "备用",
        targetPinyin = "bèiyòng",
        targetTranslation = "cadangan / untuk jaga-jaga",
        correctAnswer = "cadangan / untuk jaga-jaga",
        audioToSpeak = "备用",
        pictureOptions = listOf(
            PictureOption("u222_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u222_s4_p2_opt2_1", "cadangan / untuk jaga-jaga", "", R.drawable.art_edu_notebook, true),
            PictureOption("u222_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u222_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u222_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "石油",
        targetPinyin = "shíyóu",
        targetTranslation = "minyak bumi",
        correctAnswer = "minyak bumi",
        audioToSpeak = "石油",
        pictureOptions = listOf(
            PictureOption("u222_s4_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u222_s4_p2_q3_pc1_opt4", "minyak bumi", "", R.drawable.art_food_noodles, true),
            PictureOption("u222_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u222_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u222_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s4_p2_m3_1", "石油", "shíyóu", "minyak bumi"),
            MatchPairItem("u222_s4_p2_m3_2", "燃料", "ránliào", "bahan bakar"),
            MatchPairItem("u222_s4_p2_m3_3", "备用", "bèiyòng", "cadangan / untuk jaga-jaga")
        )
    ),

    Exercise(
        id = "u222_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan bakar",
        sentenceWithBlank = "燃料 (________)",
        targetHanzi = "燃料",
        targetPinyin = "ránliào",
        correctAnswer = "ranliao",
        keyboardKeys = listOf("r", "a", "n", "l", "i", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "燃料"
    ),

    Exercise(
        id = "u222_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cadangan / untuk jaga-jaga",
        sentenceWithBlank = "备用 (________)",
        targetHanzi = "备用",
        targetPinyin = "bèiyòng",
        correctAnswer = "beiyong",
        keyboardKeys = listOf("b", "e", "i", "y", "o", "n", "g", "a", "u", "h", "s", "t"),
        audioToSpeak = "备用"
    ),

    Exercise(
        id = "u222_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 背包 里 放 了 一 块 备用 充电宝",
        targetPinyin = "Wǒ zài bēibāo lǐ fàng le yí kuài bèiyòng chōngdiànbǎo",
        targetTranslation = "Saya menaruh satu powerbank cadangan di dalam ransel.",
        correctAnswer = "Saya menaruh satu powerbank cadangan di dalam ransel.",
        audioToSpeak = "我在背包里放了一块备用充电宝",
        options = listOf(
            "Saya menaruh satu powerbank cadangan di dalam ransel.",
            "Makan sarapan bergizi bisa mengisi energi untuk seharian.",
            "Dia selalu penuh energi positif membuat orang merasa hangat.",
            "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern."
        )
    ),

    Exercise(
        id = "u222_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 备用 钥匙 放 在 安全 的 地方",
        targetPinyin = "Qǐng bǎ bèiyòng yàoshi fàng zài ānquán de dìfang",
        targetTranslation = "Tolong simpan kunci cadangan di tempat yang aman.",
        correctAnswer = "Tolong simpan kunci cadangan di tempat yang aman.",
        illustrationRes = 0,
        audioToSpeak = "请把备用钥匙放在安全的地方",
        options = listOf(
            "Tolong simpan kunci cadangan di tempat yang aman.",
            "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
            "Manajer menerima saran perbaikan yang diajukan tim kami.",
            "Membentuk kebiasaan menabung rutin setiap bulan sangat penting."
        )
    ),

    Exercise(
        id = "u222_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menaruh satu powerbank cadangan di dalam ransel.",
        targetHanzi = "我 在 背包 里 放 了 一 块 备用 充电宝",
        targetPinyin = "Wǒ zài bēibāo lǐ fàng le yí kuài bèiyòng chōngdiànbǎo",
        wordChips = listOf("背包:bēibāo", "里:lǐ", "块:kuài", "在:zài", "了:le", "备用:bèiyòng", "放:fàng", "我:Wǒ", "一:yí", "充电宝:chōngdiànbǎo"),
        correctAnswer = "我,在,背包,里,放,了,一,块,备用,充电宝",
        illustrationRes = 0,
        audioToSpeak = "我在背包里放了一块备用充电宝"
    ),

    Exercise(
        id = "u222_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong simpan kunci cadangan di tempat yang aman.",
        targetHanzi = "请 把 备用 钥匙 放 在 安全 的 地方",
        targetPinyin = "Qǐng bǎ bèiyòng yàoshi fàng zài ānquán de dìfang",
        wordChips = listOf("地方:dìfang", "把:bǎ", "的:de", "钥匙:yàoshi", "安全:ānquán", "请:Qǐng", "在:zài", "放:fàng", "备用:bèiyòng"),
        correctAnswer = "请,把,备用,钥匙,放,在,安全,的,地方",
        audioToSpeak = "请把备用钥匙放在安全的地方"
    )
)
