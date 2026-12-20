package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab33Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (鞋 -> sepatu)
    Exercise(
        id = "u33_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鞋",
        targetPinyin = "xié",
        targetTranslation = "sepatu",
        correctAnswer = "sepatu",
        audioToSpeak = "鞋",
        pictureOptions = listOf(
            PictureOption("u33_s3_p1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u33_s3_p1_opt2", "baju", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u33_s3_p1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u33_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sepatu olahraga ini sangat ringan.)
    Exercise(
        id = "u33_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepatu olahraga ini sangat ringan dan nyaman dipakai.",
        targetHanzi = "这 双 运动 鞋 穿 起来 很 轻便 。",
        targetPinyin = "Zhè shuāng yùndòng xié chuān qǐlái hěn qīngbiàn .",
        wordChips = listOf("这:zhè", "双:shuāng", "运动:yùndòng", "鞋:xié", "穿:chuān", "起来:qǐlái", "很:hěn", "轻便:qīngbiàn", "。:."),
        correctAnswer = "这,双,运动,鞋,穿,起来,很,轻便,。",
        audioToSpeak = "这双运动鞋穿起来很轻便。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sepatu & Sepasang)
    Exercise(
        id = "u33_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p1_m1", "鞋", "xié", "sepatu"),
            MatchPairItem("u33_s3_p1_m2", "双", "shuāng", "pasang"),
            MatchPairItem("u33_s3_p1_m3", "运动鞋", "yùndòngxié", "sepatu olahraga"),
            MatchPairItem("u33_s3_p1_m4", "轻便", "qīngbiàn", "ringan praktis")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sepatu -> xié)
    Exercise(
        id = "u33_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepatu",
        sentenceWithBlank = "鞋 (________)",
        targetHanzi = "鞋",
        targetPinyin = "xié",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "鞋"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membeli sepasang sepatu baru bersiap ikut lomba.",
        targetHanzi = "他 买 了 一 双 新 鞋 准备 比赛 。",
        targetPinyin = "Tā mǎi le yì shuāng xīn xié zhǔnbèi bǐsài .",
        wordChips = listOf("他:tā", "买:mǎi", "了:le", "一:yì", "双:shuāng", "新:xīn", "鞋:xié", "准备:zhǔnbèi", "比赛:bǐsài", "。:."),
        correctAnswer = "他,买,了,一,双,新,鞋,准备,比赛,。",
        illustrationRes = 0,
        audioToSpeak = "他买了一双新鞋准备比赛。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 一 双 筷子 和 一 个 勺子 。",
        targetPinyin = "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè sháozi .",
        targetTranslation = "Tolong beri saya sepasang sumpit dan sebuah sendok.",
        correctAnswer = "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè sháozi .\n请 给 我 一 双 筷子 和 一 个 勺子 。",
        options = listOf(
            "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè sháozi .\n请 给 我 一 双 筷子 和 一 个 勺子 。",
            "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè wǎn .\n请 给 我 一 双 筷子 和 一 个 碗 。",
            "Qǐng gěi tā yì bǎ chāzi hé yí gè pánzi .\n请 给 他 一 把 叉子 和 一 个 盘子 。"
        ),
        audioToSpeak = "请给我一双筷子和一个勺子。"
    ),

    // 7. Soal 7: Pilihan Gambar (双 -> pasang)
    Exercise(
        id = "u33_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "双",
        targetPinyin = "shuāng",
        targetTranslation = "pasang",
        correctAnswer = "pasang",
        audioToSpeak = "双",
        pictureOptions = listOf(
            PictureOption("u33_s3_p1_opt7_1", "pasang", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u33_s3_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u33_s3_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pasang -> shuāng)
    Exercise(
        id = "u33_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasang",
        sentenceWithBlank = "双 (________)",
        targetHanzi = "双",
        targetPinyin = "shuāng",
        correctAnswer = "shuang",
        keyboardKeys = listOf("s", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "双"
    ),

    // 9. Soal 9: Susun Kalimat (Ibu membelikan saya sepasang sepatu kulit hitam.)
    Exercise(
        id = "u33_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membelikan saya sepasang sepatu kulit hitam.",
        targetHanzi = "妈妈 给 我 买 了 一 双 黑 皮鞋 。",
        targetPinyin = "Māma gěi wǒ mǎi le yì shuāng hēi píxié .",
        wordChips = listOf("妈妈:māma", "给:gěi", "我:wǒ", "买:mǎi", "了:le", "一:yì", "双:shuāng", "黑:hēi", "皮鞋:píxié", "。:."),
        correctAnswer = "妈妈,给,我,买,了,一,双,黑,皮鞋,。",
        audioToSpeak = "妈妈给我买了一双黑皮鞋。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sepatu & Pasang)
    Exercise(
        id = "u33_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p1_m10_1", "鞋", "xié", "sepatu"),
            MatchPairItem("u33_s3_p1_m10_2", "双", "shuāng", "pasang"),
            MatchPairItem("u33_s3_p1_m10_3", "皮鞋", "píxié", "sepatu kulit"),
            MatchPairItem("u33_s3_p1_m10_4", "准备", "zhǔnbèi", "mempersiapkan")
        )
    )
)

val bab33Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (刷 -> menyikat)
    Exercise(
        id = "u33_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刷",
        targetPinyin = "shuā",
        targetTranslation = "menyikat",
        correctAnswer = "menyikat",
        audioToSpeak = "刷",
        pictureOptions = listOf(
            PictureOption("u33_s3_p2_opt1", "menyikat", "", R.drawable.art_clean_bath, true),
            PictureOption("u33_s3_p2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s3_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u33_s3_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pagi akhir pekan saya menyikat sepatu di balkon.)
    Exercise(
        id = "u33_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi akhir pekan saya menyikat sepatu di balkon.",
        targetHanzi = "周末 早上 我 在 阳台 刷 运动 鞋 。",
        targetPinyin = "Zhōumò zǎoshang wǒ zài yángtái shuā yùndòng xié .",
        wordChips = listOf("周末:zhōumò", "早上:zǎoshang", "我:wǒ", "在:zài", "阳台:yángtái", "刷:shuā", "运动:yùndòng", "鞋:xié", "。:."),
        correctAnswer = "周末,早上,我,在,阳台,刷,运动,鞋,。",
        audioToSpeak = "周末早上我在阳台刷运动鞋。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menyikat & Mengganti)
    Exercise(
        id = "u33_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p2_m1", "刷", "shuā", "menyikat"),
            MatchPairItem("u33_s3_p2_m2", "换", "huàn", "menukar / mengganti"),
            MatchPairItem("u33_s3_p2_m3", "阳台", "yángtái", "balkon"),
            MatchPairItem("u33_s3_p2_m4", "衣服", "yīfu", "pakaian")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menyikat -> shuā)
    Exercise(
        id = "u33_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyikat",
        sentenceWithBlank = "刷 (________)",
        targetHanzi = "刷",
        targetPinyin = "shuā",
        correctAnswer = "shua",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "刷"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pulang ke rumah, dia pergi berganti baju dulu.",
        targetHanzi = "回到 家 之后 ， 他 先 去 换 衣服 。",
        targetPinyin = "Huídào jiā zhīhòu , tā xiān qù huàn yīfu .",
        wordChips = listOf("回到:huídào", "家:jiā", "之后:zhīhòu", "，:,", "他:tā", "先:xiān", "去:qù", "换:huàn", "衣服:yīfu", "。:."),
        correctAnswer = "回到,家,之后,，,他,先,去,换,衣服,。",
        illustrationRes = 0,
        audioToSpeak = "回到家之后，他先去换衣服。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "睡觉 之前 别 忘 了 去 刷牙 。",
        targetPinyin = "Shuìjiào zhīqián bié wàng le qù shuāyá .",
        targetTranslation = "Sebelum tidur jangan lupa menyikat gigi.",
        correctAnswer = "Shuìjiào zhīqián bié wàng le qù shuāyá .\n睡觉 之前 别 忘 了 去 刷牙 。",
        options = listOf(
            "Shuìjiào zhīqián bié wàng le qù shuāyá .\n睡觉 之前 别 忘 了 去 刷牙 。",
            "Chūmén zhīqián bié wàng le qù guānmén .\n出门 之前 别 忘 了 去 关门 。",
            "Chīfàn zhīqián bié wàng le qù xǐshǒu .\n吃饭 之前 别 忘 了 去 洗手 。"
        ),
        audioToSpeak = "睡觉之前别忘了去刷牙。"
    ),

    // 7. Soal 7: Pilihan Gambar (换 -> menukar / mengganti)
    Exercise(
        id = "u33_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "换",
        targetPinyin = "huàn",
        targetTranslation = "menukar / mengganti",
        correctAnswer = "menukar / mengganti",
        audioToSpeak = "换",
        pictureOptions = listOf(
            PictureOption("u33_s3_p2_opt7_1", "menukar / mengganti", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s3_p2_opt7_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u33_s3_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menukar -> huàn)
    Exercise(
        id = "u33_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menukar / mengganti",
        sentenceWithBlank = "换 (________)",
        targetHanzi = "换",
        targetPinyin = "huàn",
        correctAnswer = "huan",
        keyboardKeys = listOf("h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "换"
    ),

    // 9. Soal 9: Susun Kalimat (Uang ini sobek, tolong ganti selembar.)
    Exercise(
        id = "u33_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Uang ini sobek, tolong ganti selembar.",
        targetHanzi = "这 张 钱 破 了 ， 请 换 一 张 。",
        targetPinyin = "Zhè zhāng qián pò le , qǐng huàn yì zhāng .",
        wordChips = listOf("这:zhè", "张:zhāng", "钱:qián", "破:pò", "了:le", "，:,", "请:qǐng", "换:huàn", "一:yì", "张:zhāng", "。:."),
        correctAnswer = "这,张,钱,破,了,，,请,换,一,张,。",
        audioToSpeak = "这张钱破了，请换一张。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menyikat & Mengganti)
    Exercise(
        id = "u33_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p2_m10_1", "刷", "shuā", "menyikat"),
            MatchPairItem("u33_s3_p2_m10_2", "换", "huàn", "menukar / ganti"),
            MatchPairItem("u33_s3_p2_m10_3", "刷牙", "shuāyá", "sikat gigi"),
            MatchPairItem("u33_s3_p2_m10_4", "之后", "zhīhòu", "setelah")
        )
    )
)
