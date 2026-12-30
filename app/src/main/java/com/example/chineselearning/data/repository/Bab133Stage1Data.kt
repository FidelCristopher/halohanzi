package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab133Stage1Part1Exercises = listOf(
    Exercise(
        id = "u133_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面发生了车祸。",
        targetPinyin = "Qiánmiàn fāshēngle chēhuò.",
        targetTranslation = "Di depan terjadi kecelakaan mobil.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("前面:Qiánmiàn", "车祸。:chēhuò.", "发生了:fāshēngle"),
        correctAnswer = "前面,发生了,车祸。",
        audioToSpeak = "前面发生了车祸。"
    ),
    Exercise(
        id = "u133_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事真让人意外。",
        targetPinyin = "Zhèjiànshì zhēn ràngrén yìwài.",
        targetTranslation = "Hal ini sungguh tidak terduga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("意外。:yìwài.", "让人:ràngrén", "这件事:Zhèjiànshì", "真:zhēn"),
        correctAnswer = "这件事,真,让人,意外。",
        audioToSpeak = "这件事真让人意外。"
    ),
    Exercise(
        id = "u133_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面发生了车祸。",
        targetPinyin = "Qiánmiàn fāshēngle chēhuò.",
        targetTranslation = "Di depan terjadi kecelakaan mobil.",
        sentenceWithBlank = "____ 发生了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "车祸。:chēhuò.", "发生了:fāshēngle", "意外。:yìwài."),
        correctAnswer = "前面,车祸。",
        audioToSpeak = "前面发生了车祸。"
    ),
    Exercise(
        id = "u133_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事真让人意外。",
        targetPinyin = "Zhèjiànshì zhēn ràngrén yìwài.",
        targetTranslation = "Hal ini sungguh tidak terduga.",
        sentenceWithBlank = "____ 真 让人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件事:Zhèjiànshì", "意外。:yìwài.", "让人:ràngrén", "真:zhēn"),
        correctAnswer = "这件事,意外。",
        audioToSpeak = "这件事真让人意外。"
    ),
    Exercise(
        id = "u133_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事故",
        targetPinyin = "shìgù",
        targetTranslation = "kecelakaan, insiden",
        correctAnswer = "kecelakaan, insiden",
        audioToSpeak = "事故",
        pictureOptions = listOf(
            PictureOption("u133_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u133_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u133_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u133_s1_p1_opt1_1", "kecelakaan, insiden", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u133_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车祸",
        targetPinyin = "chēhuò",
        targetTranslation = "kecelakaan mobil",
        correctAnswer = "kecelakaan mobil",
        audioToSpeak = "车祸",
        pictureOptions = listOf(
            PictureOption("u133_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s1_p1_opt2_1", "kecelakaan mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u133_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u133_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u133_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意外",
        targetPinyin = "yìwài",
        targetTranslation = "tak terduga, kecelakaan",
        correctAnswer = "tak terduga, kecelakaan",
        audioToSpeak = "意外",
        pictureOptions = listOf(
            PictureOption("u133_s1_p1_q3_pc1_opt1", "tak terduga, kecelakaan", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u133_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u133_s1_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u133_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u133_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s1_p1_m3_1", "事故", "shìgù", "kecelakaan, insiden"),
            MatchPairItem("u133_s1_p1_m3_2", "车祸", "chēhuò", "kecelakaan mobil"),
            MatchPairItem("u133_s1_p1_m3_3", "意外", "yìwài", "tak terduga, kecelakaan")
        )
    ),

    Exercise(
        id = "u133_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecelakaan, insiden",
        sentenceWithBlank = "事故 (________)",
        targetHanzi = "事故",
        targetPinyin = "shìgù",
        correctAnswer = "shigu",
        keyboardKeys = listOf("s", "h", "i", "g", "u", "a", "e", "o", "n", "t", "l", "m"),
        audioToSpeak = "事故"
    ),

    Exercise(
        id = "u133_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecelakaan mobil",
        sentenceWithBlank = "车祸 (________)",
        targetHanzi = "车祸",
        targetPinyin = "chēhuò",
        correctAnswer = "chehuo",
        keyboardKeys = listOf("c", "h", "e", "u", "o", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "车祸"
    ),

    Exercise(
        id = "u133_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 发生了 车祸。",
        targetPinyin = "Qiánmiàn fāshēngle chēhuò.",
        targetTranslation = "Di depan terjadi kecelakaan mobil.",
        correctAnswer = "Di depan terjadi kecelakaan mobil.",
        audioToSpeak = "前面发生了车祸。",
        options = listOf(
            "Di depan terjadi kecelakaan mobil.",
            "Ambulans segera tiba.",
            "Pasien dibawa masuk ke UGD.",
            "Dokter sedang berupaya penuh menyelamatkan pasien terluka ini."
        )
    ),

    Exercise(
        id = "u133_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这件事 真 让人 意外。",
        targetPinyin = "Zhèjiànshì zhēn ràngrén yìwài.",
        targetTranslation = "Hal ini sungguh tidak terduga.",
        correctAnswer = "Hal ini sungguh tidak terduga.",
        illustrationRes = 0,
        audioToSpeak = "这件事真让人意外。",
        options = listOf(
            "Hal ini sungguh tidak terduga.",
            "Dokter sedang berupaya penuh menyelamatkan pasien terluka ini.",
            "Mendengar suara ambulans, kendaraan segera memberi jalan.",
            "Dia menyelamatkan seekor anak kucing."
        )
    ),

    Exercise(
        id = "u133_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan terjadi kecelakaan mobil.",
        targetHanzi = "前面 发生了 车祸。",
        targetPinyin = "Qiánmiàn fāshēngle chēhuò.",
        wordChips = listOf("前面:Qiánmiàn", "车祸。:chēhuò.", "发生了:fāshēngle"),
        correctAnswer = "前面,发生了,车祸。",
        illustrationRes = 0,
        audioToSpeak = "前面发生了车祸。"
    ),

    Exercise(
        id = "u133_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hal ini sungguh tidak terduga.",
        targetHanzi = "这件事 真 让人 意外。",
        targetPinyin = "Zhèjiànshì zhēn ràngrén yìwài.",
        wordChips = listOf("意外。:yìwài.", "让人:ràngrén", "这件事:Zhèjiànshì", "真:zhēn"),
        correctAnswer = "这件事,真,让人,意外。",
        audioToSpeak = "这件事真让人意外。"
    )
)

val bab133Stage1Part2Exercises = listOf(
    Exercise(
        id = "u133_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车祸",
        targetPinyin = "chēhuò",
        targetTranslation = "kecelakaan mobil",
        correctAnswer = "kecelakaan mobil",
        audioToSpeak = "车祸",
        pictureOptions = listOf(
            PictureOption("u133_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u133_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u133_s1_p2_opt1_1", "kecelakaan mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u133_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u133_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意外",
        targetPinyin = "yìwài",
        targetTranslation = "tak terduga, kecelakaan",
        correctAnswer = "tak terduga, kecelakaan",
        audioToSpeak = "意外",
        pictureOptions = listOf(
            PictureOption("u133_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u133_s1_p2_opt2_1", "tak terduga, kecelakaan", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u133_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u133_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u133_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事故",
        targetPinyin = "shìgù",
        targetTranslation = "kecelakaan, insiden",
        correctAnswer = "kecelakaan, insiden",
        audioToSpeak = "事故",
        pictureOptions = listOf(
            PictureOption("u133_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u133_s1_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u133_s1_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u133_s1_p2_q3_pc1_opt4", "kecelakaan, insiden", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u133_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s1_p2_m3_1", "事故", "shìgù", "kecelakaan, insiden"),
            MatchPairItem("u133_s1_p2_m3_2", "车祸", "chēhuò", "kecelakaan mobil"),
            MatchPairItem("u133_s1_p2_m3_3", "意外", "yìwài", "tak terduga, kecelakaan")
        )
    ),

    Exercise(
        id = "u133_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecelakaan mobil",
        sentenceWithBlank = "车祸 (________)",
        targetHanzi = "车祸",
        targetPinyin = "chēhuò",
        correctAnswer = "chehuo",
        keyboardKeys = listOf("c", "h", "e", "u", "o", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "车祸"
    ),

    Exercise(
        id = "u133_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak terduga, kecelakaan",
        sentenceWithBlank = "意外 (________)",
        targetHanzi = "意外",
        targetPinyin = "yìwài",
        correctAnswer = "yiwai",
        keyboardKeys = listOf("y", "i", "w", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "意外"
    ),

    Exercise(
        id = "u133_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开车 小心 才能 避免 交通 事故。",
        targetPinyin = "Kāichē xiǎoxīn cáinéng bìmiǎn jiāotōng shìgù.",
        targetTranslation = "Mengemudi hati-hati baru bisa menghindari kecelakaan lalu lintas.",
        correctAnswer = "Mengemudi hati-hati baru bisa menghindari kecelakaan lalu lintas.",
        audioToSpeak = "开车小心才能避免交通事故。",
        options = listOf(
            "Mengemudi hati-hati baru bisa menghindari kecelakaan lalu lintas.",
            "Pasien dibawa masuk ke UGD.",
            "Dokter sedang berupaya penuh menyelamatkan pasien terluka ini.",
            "Mendengar suara ambulans, kendaraan segera memberi jalan."
        )
    ),

    Exercise(
        id = "u133_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "出门 在外要 注意 安全， 防止 意外。",
        targetPinyin = "Chūmén zàiwàiyào zhùyì ānquán, fángzhǐ yìwài.",
        targetTranslation = "Saat bepergian harus menjaga keselamatan, mencegah kecelakaan.",
        correctAnswer = "Saat bepergian harus menjaga keselamatan, mencegah kecelakaan.",
        illustrationRes = 0,
        audioToSpeak = "出门在外要注意安全，防止意外。",
        options = listOf(
            "Saat bepergian harus menjaga keselamatan, mencegah kecelakaan.",
            "Mendengar suara ambulans, kendaraan segera memberi jalan.",
            "Dia menyelamatkan seekor anak kucing.",
            "Dia tergesa-gesa berlari keluar pintu."
        )
    ),

    Exercise(
        id = "u133_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengemudi hati-hati baru bisa menghindari kecelakaan lalu lintas.",
        targetHanzi = "开车 小心 才能 避免 交通 事故。",
        targetPinyin = "Kāichē xiǎoxīn cáinéng bìmiǎn jiāotōng shìgù.",
        wordChips = listOf("小心:xiǎoxīn", "避免:bìmiǎn", "交通:jiāotōng", "开车:Kāichē", "事故。:shìgù.", "才能:cáinéng"),
        correctAnswer = "开车,小心,才能,避免,交通,事故。",
        illustrationRes = 0,
        audioToSpeak = "开车小心才能避免交通事故。"
    ),

    Exercise(
        id = "u133_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat bepergian harus menjaga keselamatan, mencegah kecelakaan.",
        targetHanzi = "出门 在外要 注意 安全， 防止 意外。",
        targetPinyin = "Chūmén zàiwàiyào zhùyì ānquán, fángzhǐ yìwài.",
        wordChips = listOf("注意:zhùyì", "防止:fángzhǐ", "安全，:ānquán,", "意外。:yìwài.", "在外要:zàiwàiyào", "出门:Chūmén"),
        correctAnswer = "出门,在外要,注意,安全，,防止,意外。",
        audioToSpeak = "出门在外要注意安全，防止意外。"
    )
)
