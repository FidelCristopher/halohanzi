package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab195Stage2Part1Exercises = listOf(
    Exercise(
        id = "u195_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只要用心做事就会有收获",
        targetPinyin = "Zhǐyào yòngxīn zuò shì jiù huì yǒu shōuhuò",
        targetTranslation = "Asal bekerja sepenuh hati pasti akan ada hasil.",
        dialogueSpeakerText = "妈妈精心准备了一桌生日晚餐",
        dialogueSpeakerPinyin = "Māma jīngxīn zhǔnbèi le yì zhuō shēngrì wǎncān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("会:huì", "收获:shōuhuò", "用心:yòngxīn", "只要:Zhǐyào", "有:yǒu", "就:jiù", "事:shì", "做:zuò"),
        correctAnswer = "只要,用心,做,事,就,会,有,收获",
        audioToSpeak = "只要用心做事就会有收获"
    ),
    Exercise(
        id = "u195_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈精心准备了一桌生日晚餐",
        targetPinyin = "Māma jīngxīn zhǔnbèi le yì zhuō shēngrì wǎncān",
        targetTranslation = "Ibu dengan cermat menyiapkan makan malam ulang tahun.",
        dialogueSpeakerText = "只要用心做事就会有收获",
        dialogueSpeakerPinyin = "Zhǐyào yòngxīn zuò shì jiù huì yǒu shōuhuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("妈妈:Māma", "一:yì", "准备:zhǔnbèi", "晚餐:wǎncān", "了:le", "生日:shēngrì", "精心:jīngxīn", "桌:zhuō"),
        correctAnswer = "妈妈,精心,准备,了,一,桌,生日,晚餐",
        audioToSpeak = "妈妈精心准备了一桌生日晚餐"
    ),
    Exercise(
        id = "u195_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只要用心做事就会有收获",
        targetPinyin = "Zhǐyào yòngxīn zuò shì jiù huì yǒu shōuhuò",
        targetTranslation = "Asal bekerja sepenuh hati pasti akan ada hasil.",
        sentenceWithBlank = "____ 用心 做 事 就 会 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只要:Zhǐyào", "收获:shōuhuò", "会:huì", "用心:yòngxīn"),
        correctAnswer = "只要,收获",
        audioToSpeak = "只要用心做事就会有收获"
    ),
    Exercise(
        id = "u195_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈精心准备了一桌生日晚餐",
        targetPinyin = "Māma jīngxīn zhǔnbèi le yì zhuō shēngrì wǎncān",
        targetTranslation = "Ibu dengan cermat menyiapkan makan malam ulang tahun.",
        sentenceWithBlank = "____ 精心 准备 了 一 桌 生日 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "晚餐:wǎncān", "一:yì", "准备:zhǔnbèi"),
        correctAnswer = "妈妈,晚餐",
        audioToSpeak = "妈妈精心准备了一桌生日晚餐"
    ),
    Exercise(
        id = "u195_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用心",
        targetPinyin = "yòngxīn",
        targetTranslation = "dengan sepenuh hati",
        correctAnswer = "dengan sepenuh hati",
        audioToSpeak = "用心",
        pictureOptions = listOf(
            PictureOption("u195_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u195_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u195_s2_p1_opt1_1", "dengan sepenuh hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u195_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u195_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精心",
        targetPinyin = "jīngxīn",
        targetTranslation = "dengan cermat",
        correctAnswer = "dengan cermat",
        audioToSpeak = "精心",
        pictureOptions = listOf(
            PictureOption("u195_s2_p1_opt2_1", "dengan cermat", "", R.drawable.art_med_healthy, true),
            PictureOption("u195_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u195_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u195_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u195_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特意",
        targetPinyin = "tèyì",
        targetTranslation = "khusus / sengaja",
        correctAnswer = "khusus / sengaja",
        audioToSpeak = "特意",
        pictureOptions = listOf(
            PictureOption("u195_s2_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u195_s2_p1_q3_pc1_opt3", "khusus / sengaja", "", R.drawable.art_med_healthy, true),
            PictureOption("u195_s2_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u195_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u195_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s2_p1_m3_1", "用心", "yòngxīn", "dengan sepenuh hati"),
            MatchPairItem("u195_s2_p1_m3_2", "精心", "jīngxīn", "dengan cermat"),
            MatchPairItem("u195_s2_p1_m3_3", "特意", "tèyì", "khusus / sengaja")
        )
    ),

    Exercise(
        id = "u195_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan sepenuh hati",
        sentenceWithBlank = "用心 (________)",
        targetHanzi = "用心",
        targetPinyin = "yòngxīn",
        correctAnswer = "yongxin",
        keyboardKeys = listOf("y", "o", "n", "g", "x", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "用心"
    ),

    Exercise(
        id = "u195_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan cermat",
        sentenceWithBlank = "精心 (________)",
        targetHanzi = "精心",
        targetPinyin = "jīngxīn",
        correctAnswer = "jingxin",
        keyboardKeys = listOf("j", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "精心"
    ),

    Exercise(
        id = "u195_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 用心 做 事 就 会 有 收获",
        targetPinyin = "Zhǐyào yòngxīn zuò shì jiù huì yǒu shōuhuò",
        targetTranslation = "Asal bekerja sepenuh hati pasti akan ada hasil.",
        correctAnswer = "Asal bekerja sepenuh hati pasti akan ada hasil.",
        audioToSpeak = "只要用心做事就会有收获",
        options = listOf(
            "Asal bekerja sepenuh hati pasti akan ada hasil.",
            "Dia khusus memutar jalan untuk membelikanku milk tea.",
            "Hadiah ini saya pilih dengan penuh perhatian.",
            "Soal matematika ini akhirnya berhasil kupecahkan."
        )
    ),

    Exercise(
        id = "u195_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 精心 准备 了 一 桌 生日 晚餐",
        targetPinyin = "Māma jīngxīn zhǔnbèi le yì zhuō shēngrì wǎncān",
        targetTranslation = "Ibu dengan cermat menyiapkan makan malam ulang tahun.",
        correctAnswer = "Ibu dengan cermat menyiapkan makan malam ulang tahun.",
        illustrationRes = 0,
        audioToSpeak = "妈妈精心准备了一桌生日晚餐",
        options = listOf(
            "Ibu dengan cermat menyiapkan makan malam ulang tahun.",
            "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
            "Tolong kembalikan rubik ke bentuk semula.",
            "Minum sup kacang hijau sangat meredakan panas."
        )
    ),

    Exercise(
        id = "u195_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asal bekerja sepenuh hati pasti akan ada hasil.",
        targetHanzi = "只要 用心 做 事 就 会 有 收获",
        targetPinyin = "Zhǐyào yòngxīn zuò shì jiù huì yǒu shōuhuò",
        wordChips = listOf("会:huì", "收获:shōuhuò", "用心:yòngxīn", "只要:Zhǐyào", "有:yǒu", "就:jiù", "事:shì", "做:zuò"),
        correctAnswer = "只要,用心,做,事,就,会,有,收获",
        illustrationRes = 0,
        audioToSpeak = "只要用心做事就会有收获"
    ),

    Exercise(
        id = "u195_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu dengan cermat menyiapkan makan malam ulang tahun.",
        targetHanzi = "妈妈 精心 准备 了 一 桌 生日 晚餐",
        targetPinyin = "Māma jīngxīn zhǔnbèi le yì zhuō shēngrì wǎncān",
        wordChips = listOf("妈妈:Māma", "一:yì", "准备:zhǔnbèi", "晚餐:wǎncān", "了:le", "生日:shēngrì", "精心:jīngxīn", "桌:zhuō"),
        correctAnswer = "妈妈,精心,准备,了,一,桌,生日,晚餐",
        audioToSpeak = "妈妈精心准备了一桌生日晚餐"
    )
)

val bab195Stage2Part2Exercises = listOf(
    Exercise(
        id = "u195_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精心",
        targetPinyin = "jīngxīn",
        targetTranslation = "dengan cermat",
        correctAnswer = "dengan cermat",
        audioToSpeak = "精心",
        pictureOptions = listOf(
            PictureOption("u195_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u195_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u195_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u195_s2_p2_opt1_1", "dengan cermat", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u195_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特意",
        targetPinyin = "tèyì",
        targetTranslation = "khusus / sengaja",
        correctAnswer = "khusus / sengaja",
        audioToSpeak = "特意",
        pictureOptions = listOf(
            PictureOption("u195_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u195_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u195_s2_p2_opt2_1", "khusus / sengaja", "", R.drawable.art_med_healthy, true),
            PictureOption("u195_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u195_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用心",
        targetPinyin = "yòngxīn",
        targetTranslation = "dengan sepenuh hati",
        correctAnswer = "dengan sepenuh hati",
        audioToSpeak = "用心",
        pictureOptions = listOf(
            PictureOption("u195_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u195_s2_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u195_s2_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u195_s2_p2_q3_pc1_opt1", "dengan sepenuh hati", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u195_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s2_p2_m3_1", "用心", "yòngxīn", "dengan sepenuh hati"),
            MatchPairItem("u195_s2_p2_m3_2", "精心", "jīngxīn", "dengan cermat"),
            MatchPairItem("u195_s2_p2_m3_3", "特意", "tèyì", "khusus / sengaja")
        )
    ),

    Exercise(
        id = "u195_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan cermat",
        sentenceWithBlank = "精心 (________)",
        targetHanzi = "精心",
        targetPinyin = "jīngxīn",
        correctAnswer = "jingxin",
        keyboardKeys = listOf("j", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "精心"
    ),

    Exercise(
        id = "u195_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khusus / sengaja",
        sentenceWithBlank = "特意 (________)",
        targetHanzi = "特意",
        targetPinyin = "tèyì",
        correctAnswer = "teyi",
        keyboardKeys = listOf("t", "e", "y", "i", "a", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "特意"
    ),

    Exercise(
        id = "u195_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 特意 绕路 给 我 买 了 奶茶",
        targetPinyin = "Tā tèyì ràolù gěi wǒ mǎi le nǎichá",
        targetTranslation = "Dia khusus memutar jalan untuk membelikanku milk tea.",
        correctAnswer = "Dia khusus memutar jalan untuk membelikanku milk tea.",
        audioToSpeak = "他特意绕路给我买了奶茶",
        options = listOf(
            "Dia khusus memutar jalan untuk membelikanku milk tea.",
            "Hadiah ini saya pilih dengan penuh perhatian.",
            "Soal matematika ini akhirnya berhasil kupecahkan.",
            "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli."
        )
    ),

    Exercise(
        id = "u195_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 份 礼物 是 我 精心 挑选 的",
        targetPinyin = "Zhè fèn lǐwù shì wǒ jīngxīn tiāoxuǎn de",
        targetTranslation = "Hadiah ini saya pilih dengan penuh perhatian.",
        correctAnswer = "Hadiah ini saya pilih dengan penuh perhatian.",
        illustrationRes = 0,
        audioToSpeak = "这份礼物是我精心挑选的",
        options = listOf(
            "Hadiah ini saya pilih dengan penuh perhatian.",
            "Tolong kembalikan rubik ke bentuk semula.",
            "Minum sup kacang hijau sangat meredakan panas.",
            "Besok ayo kita bersama-sama menjemputnya di bandara."
        )
    ),

    Exercise(
        id = "u195_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia khusus memutar jalan untuk membelikanku milk tea.",
        targetHanzi = "他 特意 绕路 给 我 买 了 奶茶",
        targetPinyin = "Tā tèyì ràolù gěi wǒ mǎi le nǎichá",
        wordChips = listOf("给:gěi", "了:le", "他:Tā", "绕路:ràolù", "我:wǒ", "奶茶:nǎichá", "特意:tèyì", "买:mǎi"),
        correctAnswer = "他,特意,绕路,给,我,买,了,奶茶",
        illustrationRes = 0,
        audioToSpeak = "他特意绕路给我买了奶茶"
    ),

    Exercise(
        id = "u195_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hadiah ini saya pilih dengan penuh perhatian.",
        targetHanzi = "这 份 礼物 是 我 精心 挑选 的",
        targetPinyin = "Zhè fèn lǐwù shì wǒ jīngxīn tiāoxuǎn de",
        wordChips = listOf("挑选:tiāoxuǎn", "我:wǒ", "精心:jīngxīn", "份:fèn", "礼物:lǐwù", "这:Zhè", "的:de", "是:shì"),
        correctAnswer = "这,份,礼物,是,我,精心,挑选,的",
        audioToSpeak = "这份礼物是我精心挑选的"
    )
)
