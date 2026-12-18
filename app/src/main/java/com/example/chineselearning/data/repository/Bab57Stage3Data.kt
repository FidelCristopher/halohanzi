package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage3Part1Exercises = listOf(
    Exercise(
        id = "u57_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚会",
        targetPinyin = "jùhuì",
        targetTranslation = "acara kumpul",
        correctAnswer = "acara kumpul",
        audioToSpeak = "聚会",
        pictureOptions = listOf(
            PictureOption("u57_s3_p1_opt1_1", "acara kumpul", "", R.drawable.art_rel_wedding, true),
            PictureOption("u57_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u57_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u57_s3_p1_opt1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u57_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini kami mengadakan acara reuni teman kelas.",
        targetHanzi = "这个 周末 我们 举办 同学 聚会",
        targetPinyin = "Zhège zhōumò wǒmen jǔbàn tóngxué jùhuì",
        wordChips = listOf("这个:Zhège", "周末:zhōumò", "我们:wǒmen", "举办:jǔbàn", "同学:tóngxué", "聚会:jùhuì"),
        correctAnswer = "这个,周末,我们,举办,同学,聚会",
        audioToSpeak = "这个周末我们举办同学聚会。"
    ),

    Exercise(
        id = "u57_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s3_p1_m3_1", "聚会", "jùhuì", "pertemuan / pesta"),
            MatchPairItem("u57_s3_p1_m3_2", "客气", "kèqi", "sungkan / sopan"),
            MatchPairItem("u57_s3_p1_m3_3", "举办", "jǔbàn", "mengadakan"),
            MatchPairItem("u57_s3_p1_m3_4", "帮忙", "bāngmáng", "membantu")
        )
    ),

    Exercise(
        id = "u57_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertemuan / acara kumpul",
        sentenceWithBlank = "聚会 (________)",
        targetHanzi = "聚会",
        targetPinyin = "jùhuì",
        correctAnswer = "juhui",
        keyboardKeys = listOf("j", "u", "h", "i", "a", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "聚会"
    ),

    Exercise(
        id = "u57_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita semua teman baik, tidak usah sungkan.",
        targetHanzi = "我们 都 是 好 朋友 不用 客气",
        targetPinyin = "Wǒmen dōu shì hǎo péngyou búyòng kèqi",
        wordChips = listOf("我们:Wǒmen", "都:dōu", "是:shì", "好:hǎo", "朋友:péngyou", "不用:búyòng", "客气:kèqi"),
        correctAnswer = "我们,都,是,好,朋友,不用,客气",
        illustrationRes = 0,
        audioToSpeak = "我们都是好朋友，不用客气。"
    ),

    Exercise(
        id = "u57_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 太 客气 了 帮 这点 忙 是 应该 的",
        targetPinyin = "Nǐ tài kèqi le bāng zhèdiǎn máng shì yīnggāi de",
        targetTranslation = "Kamu terlalu sungkan, membantu sedikit hal ini sudah semestinya.",
        correctAnswer = "Nǐ tài kèqi le bāng zhèdiǎn máng shì yīnggāi de\n你 太 客气 了 帮 这点 忙 是 应该 的",
        options = listOf(
            "Nǐ tài kèqi le bāng zhèdiǎn máng shì yīnggāi de\n你 太 客气 了 帮 这点 忙 是 应该 的",
            "Tā hěn rènzhēn de kàn wánle zhèběn lìshǐ xiǎoshuō\n他 很 认真 地 看 完了 这本 历史 小说",
            "Tā zài gōngyuán lǐ pāi le hěnduō měilì zhàopiàn\n她 在 公园 里 拍 了 很多 美丽 照片"
        ),
        audioToSpeak = "你太客气了，帮这点忙是应该的。"
    ),

    Exercise(
        id = "u57_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客气",
        targetPinyin = "kèqi",
        targetTranslation = "sopan sungkan",
        correctAnswer = "sopan sungkan",
        audioToSpeak = "客气",
        pictureOptions = listOf(
            PictureOption("u57_s3_p1_opt7_1", "sopan sungkan", "", R.drawable.art_rel_care, true),
            PictureOption("u57_s3_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u57_s3_p1_opt7_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u57_s3_p1_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u57_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sopan / sungkan",
        sentenceWithBlank = "客气 (________)",
        targetHanzi = "客气",
        targetPinyin = "kèqi",
        correctAnswer = "keqi",
        keyboardKeys = listOf("k", "e", "q", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "客气"
    ),

    Exercise(
        id = "u57_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam pertemuan itu kami berkenalan dengan banyak teman baru.",
        targetHanzi = "在 聚会 上 我们 认识 了 新 朋友",
        targetPinyin = "Zài jùhuì shang wǒmen rènshi le xīn péngyou",
        wordChips = listOf("在:Zài", "聚会:jùhuì", "上:shang", "我们:wǒmen", "认识:rènshi", "了:le", "新:xīn", "朋友:péngyou"),
        correctAnswer = "在,聚会,上,我们,认识,了,新,朋友",
        audioToSpeak = "在聚会上我们认识了新朋友。"
    ),

    Exercise(
        id = "u57_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s3_p1_m10_1", "聚会", "jùhuì", "acara kumpul"),
            MatchPairItem("u57_s3_p1_m10_2", "客气", "kèqi", "sopan sungkan"),
            MatchPairItem("u57_s3_p1_m10_3", "认识", "rènshi", "berkenalan"),
            MatchPairItem("u57_s3_p1_m10_4", "同学", "tóngxué", "teman sekelas")
        )
    )
)

val bab57Stage3Part2Exercises = listOf(
    Exercise(
        id = "u57_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "礼貌",
        targetPinyin = "lǐmào",
        targetTranslation = "kesopanan",
        correctAnswer = "kesopanan",
        audioToSpeak = "礼貌",
        pictureOptions = listOf(
            PictureOption("u57_s3_p2_opt1_1", "kesopanan", "", R.drawable.art_person_guru, true),
            PictureOption("u57_s3_p2_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u57_s3_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u57_s3_p2_opt1_4", "musik", "", R.drawable.art_digi_music_sing, false)
        )
    ),

    Exercise(
        id = "u57_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak ini berbicara kepada orang yang lebih tua sangat sopan.",
        targetHanzi = "这个 孩子 对 长辈 说话 很 有 礼貌",
        targetPinyin = "Zhège háizi duì zhǎngbèi shuōhuà hěn yǒu lǐmào",
        wordChips = listOf("这个:Zhège", "孩子:háizi", "对:duì", "长辈:zhǎngbèi", "说话:shuōhuà", "很:hěn", "有:yǒu", "礼貌:lǐmào"),
        correctAnswer = "这个,孩子,对,长辈,说话,很,有,礼貌",
        audioToSpeak = "这个孩子对长辈说话很有礼貌。"
    ),

    Exercise(
        id = "u57_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s3_p2_m3_1", "礼貌", "lǐmào", "sopan / kesopanan"),
            MatchPairItem("u57_s3_p2_m3_2", "联系", "liánxì", "menghubungi"),
            MatchPairItem("u57_s3_p2_m3_3", "长辈", "zhǎngbèi", "orang lebih tua"),
            MatchPairItem("u57_s3_p2_m3_4", "保持", "bǎochí", "menjaga tetap")
        )
    ),

    Exercise(
        id = "u57_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesopanan / sopan",
        sentenceWithBlank = "礼貌 (________)",
        targetHanzi = "礼貌",
        targetPinyin = "lǐmào",
        correctAnswer = "limao",
        keyboardKeys = listOf("l", "i", "m", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "礼貌"
    ),

    Exercise(
        id = "u57_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah lulus kuliah, kita harus tetap menjaga kontak satu sama lain.",
        targetHanzi = "毕业 后 我们 要 经常 保持 联系",
        targetPinyin = "Bìyè hòu wǒmen yào jīngcháng bǎochí liánxì",
        wordChips = listOf("毕业:Bìyè", "后:hòu", "我们:wǒmen", "要:yào", "经常:jīngcháng", "保持:bǎochí", "联系:liánxì"),
        correctAnswer = "毕业,后,我们,要,经常,保持,联系",
        illustrationRes = 0,
        audioToSpeak = "毕业后我们要经常保持联系。"
    ),

    Exercise(
        id = "u57_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 问题 请 随时 打电话 联系 我",
        targetPinyin = "Yǒu wèntí qǐng suíshí dǎdiànhuà liánxì wǒ",
        targetTranslation = "Jika ada pertanyaan silakan hubungi saya lewat telepon kapan saja.",
        correctAnswer = "Yǒu wèntí qǐng suíshí dǎdiànhuà liánxì wǒ\n有 问题 请 随时 打电话 联系 我",
        options = listOf(
            "Yǒu wèntí qǐng suíshí dǎdiànhuà liánxì wǒ\n有 问题 请 随时 打电话 联系 我",
            "Xià zhōumò wǒ dǎsuàn zuògāotiě qùkàn hǎi\n下 周末 我 打算 坐高铁 去看 海",
            "Zhè cāntīng de kǎoyā wèidào shífēn měiwèi\n这 餐厅 的 烤鸭 味道 十分 美味"
        ),
        audioToSpeak = "有问题请随时打电话联系我。"
    ),

    Exercise(
        id = "u57_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联系",
        targetPinyin = "liánxì",
        targetTranslation = "menghubungi",
        correctAnswer = "menghubungi",
        audioToSpeak = "联系",
        pictureOptions = listOf(
            PictureOption("u57_s3_p2_opt7_1", "menghubungi", "", R.drawable.art_two_friends, true),
            PictureOption("u57_s3_p2_opt7_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u57_s3_p2_opt7_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u57_s3_p2_opt7_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u57_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghubungi / kontak",
        sentenceWithBlank = "联系 (________)",
        targetHanzi = "联系",
        targetPinyin = "liánxì",
        correctAnswer = "lianxi",
        keyboardKeys = listOf("l", "i", "a", "n", "x", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "联系"
    ),

    Exercise(
        id = "u57_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga kesopanan adalah kebiasaan yang sangat baik.",
        targetHanzi = "讲 礼貌 是 一种 非常 好 的 习惯",
        targetPinyin = "Jiǎng lǐmào shì yìzhǒng fēicháng hǎo de xíguàn",
        wordChips = listOf("讲:Jiǎng", "礼貌:lǐmào", "是:shì", "一种:yìzhǒng", "非常:fēicháng", "好:hǎo", "的:de", "习惯:xíguàn"),
        correctAnswer = "讲,礼貌,是,一种,非常,好,的,习惯",
        audioToSpeak = "讲礼貌是一种非常好的习惯。"
    ),

    Exercise(
        id = "u57_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s3_p2_m10_1", "聚会", "jùhuì", "acara kumpul"),
            MatchPairItem("u57_s3_p2_m10_2", "客气", "kèqi", "sungkan"),
            MatchPairItem("u57_s3_p2_m10_3", "礼貌", "lǐmào", "kesopanan"),
            MatchPairItem("u57_s3_p2_m10_4", "联系", "liánxì", "menghubungi")
        )
    )
)
