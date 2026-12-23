package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 106 (NEW HSK 5) - STAGE 2: Seruan, Interjeksi & Nuansa Percakapan
// =========================================================================

val bab106Stage2Part1Exercises = listOf(
    Exercise(
        id = "u106_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登",
        targetPinyin = "dēng",
        targetTranslation = "mendaki / naik",
        correctAnswer = "mendaki / naik",
        audioToSpeak = "登",
        pictureOptions = listOf(
            PictureOption("u106_s2_p1_o1_1", "mendaki / naik", "", R.drawable.art_pos_up, true),
            PictureOption("u106_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u106_s2_p1_o1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u106_s2_p1_o1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u106_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami berencana mendaki puncak gunung itu.",
        targetHanzi = "周末 我们 打算 登 上 那 座 山顶",
        targetPinyin = "Zhōumò wǒmen dǎsuàn dēng shàng nà zuò shāndǐng",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "打算:dǎsuàn", "登:dēng", "上:shàng", "那:nà", "座:zuò", "山顶:shāndǐng"),
        correctAnswer = "周末,我们,打算,登,上,那,座,山顶",
        audioToSpeak = "周末我们打算登上那座山顶。"
    ),

    Exercise(
        id = "u106_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s2_p1_m1_1", "登", "dēng", "mendaki / menaiki"),
            MatchPairItem("u106_s2_p1_m1_2", "哈", "hā", "ha (tawa)"),
            MatchPairItem("u106_s2_p1_m1_3", "山顶", "shāndǐng", "puncak gunung"),
            MatchPairItem("u106_s2_p1_m1_4", "开心", "kāixīn", "bahagia")
        )
    ),

    Exercise(
        id = "u106_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaki / naik",
        sentenceWithBlank = "登 (________)",
        targetHanzi = "登",
        targetPinyin = "dēng",
        correctAnswer = "deng",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "登"
    ),

    Exercise(
        id = "u106_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ha, cerita lucu ini membuat semua orang tertawa.",
        targetHanzi = "哈 这个 笑话 让 大家 都 笑 了",
        targetPinyin = "Hā zhège xiàohua ràng dàjiā dōu xiào le",
        wordChips = listOf("哈:Hā", "这个:zhège", "笑话:xiàohua", "让:ràng", "大家:dàjiā", "都:dōu", "笑:xiào", "了:le"),
        correctAnswer = "哈,这个,笑话,让,大家,都,笑,了",
        illustrationRes = 0,
        audioToSpeak = "哈，这个笑话让大家都笑了！"
    ),

    Exercise(
        id = "u106_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 乘客 拿好 机票 准备 登 机",
        targetPinyin = "Qǐng chéngkè náhǎo jīpiào zhǔnbèi dēng jī",
        targetTranslation = "Penumpang harap segera naik ke pesawat sesuai tiket.",
        correctAnswer = "Qǐng chéngkè náhǎo jīpiào zhǔnbèi dēng jī\n请 乘客 拿好 机票 准备 登 机",
        options = listOf(
            "Qǐng chéngkè náhǎo jīpiào zhǔnbèi dēng jī\n请 乘客 拿好 机票 准备 登 机",
            "Qǐng chéngkè xiān qù shāngdiàn mǎi xīn yīfu\n请 乘客 先 去 商店 买 新 衣服",
            "Qǐng xuésheng xiàkè yǐhòu rènzhēn xiě zuòyè\n请 学生 下课 以后 认真 写 作业"
        ),
        audioToSpeak = "请乘客拿好机票准备登机。"
    ),

    Exercise(
        id = "u106_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哈",
        targetPinyin = "hā",
        targetTranslation = "ha / tawa riang",
        correctAnswer = "ha / tawa riang",
        audioToSpeak = "哈",
        pictureOptions = listOf(
            PictureOption("u106_s2_p1_o7_1", "ha / tawa riang", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u106_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u106_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u106_s2_p1_o7_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u106_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ha (tawa)",
        sentenceWithBlank = "哈 (________)",
        targetHanzi = "哈",
        targetPinyin = "hā",
        correctAnswer = "ha",
        keyboardKeys = listOf("h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "哈"
    ),

    Exercise(
        id = "u106_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ha, ternyata hadiah ini disiapkan khusus untukku!",
        targetHanzi = "哈 原来 这 份 礼物 是 送 给 我 的",
        targetPinyin = "Hā yuánlái zhè fèn lǐwù shì sòng gěi wǒ de",
        wordChips = listOf("哈:Hā", "原来:yuánlái", "这:zhè", "份:fèn", "礼物:lǐwù", "是:shì", "送:sòng", "给:gěi", "我:wǒ", "的:de"),
        correctAnswer = "哈,原来,这,份,礼物,是,送,给,我,的",
        audioToSpeak = "哈，原来这份礼物是送给我的！"
    ),

    Exercise(
        id = "u106_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s2_p1_m2_1", "登机", "dēngjī", "naik pesawat"),
            MatchPairItem("u106_s2_p1_m2_2", "哈", "hā", "suara tawa"),
            MatchPairItem("u106_s2_p1_m2_3", "笑话", "xiàohua", "lelucon"),
            MatchPairItem("u106_s2_p1_m2_4", "礼物", "lǐwù", "hadiah")
        )
    )
)

val bab106Stage2Part2Exercises = listOf(
    Exercise(
        id = "u106_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缓慢",
        targetPinyin = "huǎnmàn",
        targetTranslation = "lambat / perlahan",
        correctAnswer = "lambat / perlahan",
        audioToSpeak = "缓慢",
        pictureOptions = listOf(
            PictureOption("u106_s2_p2_o1_1", "lambat / perlahan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u106_s2_p2_o1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u106_s2_p2_o1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u106_s2_p2_o1_4", "nasi hangat", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u106_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat hujan lebat, mobil di jalan bergerak lambat.",
        targetHanzi = "下 大雨 时 路上 的 汽车 行驶 缓慢",
        targetPinyin = "Xià dàyǔ shí lùshang de qìchē xíngshǐ huǎnmàn",
        wordChips = listOf("下:Xià", "大雨:dàyǔ", "时:shí", "路上:lùshang", "的:de", "汽车:qìchē", "行驶:xíngshǐ", "缓慢:huǎnmàn"),
        correctAnswer = "下,大雨,时,路上,的,汽车,行驶,缓慢",
        audioToSpeak = "下大雨时，路上的汽车行驶缓慢。"
    ),

    Exercise(
        id = "u106_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s2_p2_m1_1", "缓慢", "huǎnmàn", "lambat / perlahan"),
            MatchPairItem("u106_s2_p2_m1_2", "纪念日", "jìniànrì", "hari peringatan"),
            MatchPairItem("u106_s2_p2_m1_3", "行驶", "xíngshǐ", "melaju / berjalan"),
            MatchPairItem("u106_s2_p2_m1_4", "结婚", "jiéhūn", "menikah")
        )
    ),

    Exercise(
        id = "u106_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lambat / perlahan",
        sentenceWithBlank = "缓慢 (________)",
        targetHanzi = "缓慢",
        targetPinyin = "huǎnmàn",
        correctAnswer = "huanman",
        keyboardKeys = listOf("h", "u", "a", "n", "m", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "缓慢"
    ),

    Exercise(
        id = "u106_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok adalah hari peringatan pernikahan ayah dan ibu.",
        targetHanzi = "明天 是 爸爸 妈妈 的 结婚 纪念日",
        targetPinyin = "Míngtiān shì bàba māma de jiéhūn jìniànrì",
        wordChips = listOf("明天:Míngtiān", "是:shì", "爸爸:bàba", "妈妈:māma", "的:de", "结婚:jiéhūn", "纪念日:jìniànrì"),
        correctAnswer = "明天,是,爸爸,妈妈,的,结婚,纪念日",
        illustrationRes = 0,
        audioToSpeak = "明天是爸爸妈妈的结婚纪念日。"
    ),

    Exercise(
        id = "u106_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 进展 比较 缓慢 但 我们 坚持 努力",
        targetPinyin = "Suīrán jìnzhǎn bǐjiào huǎnmàn dàn wǒmen jiānchí nǔlì",
        targetTranslation = "Meskipun kemajuannya lambat, kami tetap tidak menyerah.",
        correctAnswer = "Suīrán jìnzhǎn bǐjiào huǎnmàn dàn wǒmen jiānchí nǔlì\n虽然 进展 比较 缓慢 但 我们 坚持 努力",
        options = listOf(
            "Suīrán jìnzhǎn bǐjiào huǎnmàn dàn wǒmen jiānchí nǔlì\n虽然 进展 比较 缓慢 但 我们 坚持 努力",
            "Suīrán tiānqì fēicháng wēnnuǎn dàn wǒmen bù xiǎng chūmén\n虽然 天气 非常 温暖 但 我们 不 想 出门",
            "Yīnwèi sùdù tèbié kuài suǒyǐ dàjiā tíqián dàole\n因为 速度 特别 快 所以 大家 提前 到了"
        ),
        audioToSpeak = "虽然进展比较缓慢，但我们坚持努力。"
    ),

    Exercise(
        id = "u106_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪念日",
        targetPinyin = "jìniànrì",
        targetTranslation = "hari peringatan",
        correctAnswer = "hari peringatan",
        audioToSpeak = "纪念日",
        pictureOptions = listOf(
            PictureOption("u106_s2_p2_o7_1", "hari peringatan", "", R.drawable.art_rel_wedding, true),
            PictureOption("u106_s2_p2_o7_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u106_s2_p2_o7_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u106_s2_p2_o7_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u106_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari peringatan",
        sentenceWithBlank = "纪念日 (________)",
        targetHanzi = "纪念日",
        targetPinyin = "jìniànrì",
        correctAnswer = "jinianri",
        keyboardKeys = listOf("j", "i", "n", "a", "r", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "纪念日"
    ),

    Exercise(
        id = "u106_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka menyiapkan makan malam spesial untuk hari peringatan.",
        targetHanzi = "他们 为 纪念日 准备 了 特别 的 晚餐",
        targetPinyin = "Tāmen wèi jìniànrì zhǔnbèi le tèbié de wǎncān",
        wordChips = listOf("他们:Tāmen", "为:wèi", "纪念日:jìniànrì", "准备:zhǔnbèi", "了:le", "特别:tèbié", "的:de", "晚餐:wǎncān"),
        correctAnswer = "他们,为,纪念日,准备,了,特别,的,晚餐",
        audioToSpeak = "他们为纪念日准备了特别的晚餐。"
    ),

    Exercise(
        id = "u106_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s2_p2_m2_1", "登", "dēng", "mendaki / naik"),
            MatchPairItem("u106_s2_p2_m2_2", "哈", "hā", "ha (tawa)"),
            MatchPairItem("u106_s2_p2_m2_3", "缓慢", "huǎnmàn", "lambat"),
            MatchPairItem("u106_s2_p2_m2_4", "纪念日", "jìniànrì", "hari peringatan")
        )
    )
)
