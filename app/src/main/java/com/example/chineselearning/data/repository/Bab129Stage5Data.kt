package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab129Stage5Part1Exercises = listOf(
    Exercise(
        id = "u129_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "两人微笑着握手。",
        targetPinyin = "Liǎngrén wēixiào zhe wòshǒu.",
        targetTranslation = "Keduanya berjabat tangan sambil tersenyum.",
        dialogueSpeakerText = "我买了二手自行车。",
        dialogueSpeakerPinyin = "Wǒ mǎile èrshǒu zìxíngchē.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("两人:Liǎngrén", "着:zhe", "微笑:wēixiào", "握手。:wòshǒu."),
        correctAnswer = "两人,微笑,着,握手。",
        audioToSpeak = "两人微笑着握手。"
    ),
    Exercise(
        id = "u129_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了二手自行车。",
        targetPinyin = "Wǒ mǎile èrshǒu zìxíngchē.",
        targetTranslation = "Saya membeli sepeda bekas.",
        dialogueSpeakerText = "两人微笑着握手。",
        dialogueSpeakerPinyin = "Liǎngrén wēixiào zhe wòshǒu.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("买了:mǎile", "二手:èrshǒu", "我:Wǒ", "自行车。:zìxíngchē."),
        correctAnswer = "我,买了,二手,自行车。",
        audioToSpeak = "我买了二手自行车。"
    ),
    Exercise(
        id = "u129_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "两人微笑着握手。",
        targetPinyin = "Liǎngrén wēixiào zhe wòshǒu.",
        targetTranslation = "Keduanya berjabat tangan sambil tersenyum.",
        sentenceWithBlank = "____ 微笑 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("两人:Liǎngrén", "握手。:wòshǒu.", "着:zhe", "微笑:wēixiào"),
        correctAnswer = "两人,握手。",
        audioToSpeak = "两人微笑着握手。"
    ),
    Exercise(
        id = "u129_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了二手自行车。",
        targetPinyin = "Wǒ mǎile èrshǒu zìxíngchē.",
        targetTranslation = "Saya membeli sepeda bekas.",
        sentenceWithBlank = "____ 买了 二手 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "自行车。:zìxíngchē.", "买了:mǎile", "二手:èrshǒu"),
        correctAnswer = "我,自行车。",
        audioToSpeak = "我买了二手自行车。"
    ),
    Exercise(
        id = "u129_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "握手",
        targetPinyin = "wòshǒu",
        targetTranslation = "berjabat tangan",
        correctAnswer = "berjabat tangan",
        audioToSpeak = "握手",
        pictureOptions = listOf(
            PictureOption("u129_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u129_s5_p1_opt1_1", "berjabat tangan", "", R.drawable.art_digi_internet, true),
            PictureOption("u129_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u129_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u129_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手段",
        targetPinyin = "shǒuduàn",
        targetTranslation = "cara, metode",
        correctAnswer = "cara, metode",
        audioToSpeak = "手段",
        pictureOptions = listOf(
            PictureOption("u129_s5_p1_opt2_1", "cara, metode", "", R.drawable.art_digi_camera, true),
            PictureOption("u129_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u129_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u129_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u129_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二手",
        targetPinyin = "èrshǒu",
        targetTranslation = "bekas, tangan kedua",
        correctAnswer = "bekas, tangan kedua",
        audioToSpeak = "二手",
        pictureOptions = listOf(
            PictureOption("u129_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u129_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u129_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u129_s5_p1_q3_pc1_opt3", "bekas, tangan kedua", "", R.drawable.art_etq_bow, true)
        )
    ),
    Exercise(
        id = "u129_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s5_p1_m3_1", "握手", "wòshǒu", "berjabat tangan"),
            MatchPairItem("u129_s5_p1_m3_2", "手段", "shǒuduàn", "cara, metode"),
            MatchPairItem("u129_s5_p1_m3_3", "二手", "èrshǒu", "bekas, tangan kedua")
        )
    ),

    Exercise(
        id = "u129_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjabat tangan",
        sentenceWithBlank = "握手 (________)",
        targetHanzi = "握手",
        targetPinyin = "wòshǒu",
        correctAnswer = "woshou",
        keyboardKeys = listOf("w", "o", "s", "h", "u", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "握手"
    ),

    Exercise(
        id = "u129_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara, metode",
        sentenceWithBlank = "手段 (________)",
        targetHanzi = "手段",
        targetPinyin = "shǒuduàn",
        correctAnswer = "shouduan",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "n", "e", "i", "g", "t", "l"),
        audioToSpeak = "手段"
    ),

    Exercise(
        id = "u129_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两人 微笑 着 握手。",
        targetPinyin = "Liǎngrén wēixiào zhe wòshǒu.",
        targetTranslation = "Keduanya berjabat tangan sambil tersenyum.",
        correctAnswer = "Keduanya berjabat tangan sambil tersenyum.",
        audioToSpeak = "两人微笑着握手。",
        options = listOf(
            "Keduanya berjabat tangan sambil tersenyum.",
            "Saat membeli obat harus melihat tanggal produksi dengan jelas.",
            "Operasinya sangat berhasil.",
            "Dokter memakai sarung tangan."
        )
    ),

    Exercise(
        id = "u129_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 买了 二手 自行车。",
        targetPinyin = "Wǒ mǎile èrshǒu zìxíngchē.",
        targetTranslation = "Saya membeli sepeda bekas.",
        correctAnswer = "Saya membeli sepeda bekas.",
        illustrationRes = 0,
        audioToSpeak = "我买了二手自行车。",
        options = listOf(
            "Saya membeli sepeda bekas.",
            "Menyelesaikan masalah harus memakai cara yang wajar.",
            "Membeli buku bekas di internet sangat hemat.",
            "Rambut saya basah."
        )
    ),

    Exercise(
        id = "u129_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keduanya berjabat tangan sambil tersenyum.",
        targetHanzi = "两人 微笑 着 握手。",
        targetPinyin = "Liǎngrén wēixiào zhe wòshǒu.",
        wordChips = listOf("两人:Liǎngrén", "着:zhe", "微笑:wēixiào", "握手。:wòshǒu."),
        correctAnswer = "两人,微笑,着,握手。",
        illustrationRes = 0,
        audioToSpeak = "两人微笑着握手。"
    ),

    Exercise(
        id = "u129_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membeli sepeda bekas.",
        targetHanzi = "我 买了 二手 自行车。",
        targetPinyin = "Wǒ mǎile èrshǒu zìxíngchē.",
        wordChips = listOf("买了:mǎile", "二手:èrshǒu", "我:Wǒ", "自行车。:zìxíngchē."),
        correctAnswer = "我,买了,二手,自行车。",
        audioToSpeak = "我买了二手自行车。"
    )
)

val bab129Stage5Part2Exercises = listOf(
    Exercise(
        id = "u129_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手段",
        targetPinyin = "shǒuduàn",
        targetTranslation = "cara, metode",
        correctAnswer = "cara, metode",
        audioToSpeak = "手段",
        pictureOptions = listOf(
            PictureOption("u129_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u129_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u129_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u129_s5_p2_opt1_1", "cara, metode", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u129_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二手",
        targetPinyin = "èrshǒu",
        targetTranslation = "bekas, tangan kedua",
        correctAnswer = "bekas, tangan kedua",
        audioToSpeak = "二手",
        pictureOptions = listOf(
            PictureOption("u129_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u129_s5_p2_opt2_1", "bekas, tangan kedua", "", R.drawable.art_etq_bow, true),
            PictureOption("u129_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u129_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u129_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "握手",
        targetPinyin = "wòshǒu",
        targetTranslation = "berjabat tangan",
        correctAnswer = "berjabat tangan",
        audioToSpeak = "握手",
        pictureOptions = listOf(
            PictureOption("u129_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u129_s5_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u129_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u129_s5_p2_q3_pc1_opt2", "berjabat tangan", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u129_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s5_p2_m3_1", "握手", "wòshǒu", "berjabat tangan"),
            MatchPairItem("u129_s5_p2_m3_2", "手段", "shǒuduàn", "cara, metode"),
            MatchPairItem("u129_s5_p2_m3_3", "二手", "èrshǒu", "bekas, tangan kedua")
        )
    ),

    Exercise(
        id = "u129_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara, metode",
        sentenceWithBlank = "手段 (________)",
        targetHanzi = "手段",
        targetPinyin = "shǒuduàn",
        correctAnswer = "shouduan",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "n", "e", "i", "g", "t", "l"),
        audioToSpeak = "手段"
    ),

    Exercise(
        id = "u129_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekas, tangan kedua",
        sentenceWithBlank = "二手 (________)",
        targetHanzi = "二手",
        targetPinyin = "èrshǒu",
        correctAnswer = "ershou",
        keyboardKeys = listOf("e", "r", "s", "h", "o", "u", "a", "i", "n", "g", "t", "l"),
        audioToSpeak = "二手"
    ),

    Exercise(
        id = "u129_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "解决 问题 要用 合理 的 手段。",
        targetPinyin = "Jiějué wèntí yàoyòng hélǐ de shǒuduàn.",
        targetTranslation = "Menyelesaikan masalah harus memakai cara yang wajar.",
        correctAnswer = "Menyelesaikan masalah harus memakai cara yang wajar.",
        audioToSpeak = "解决问题要用合理的手段。",
        options = listOf(
            "Menyelesaikan masalah harus memakai cara yang wajar.",
            "Operasinya sangat berhasil.",
            "Dokter memakai sarung tangan.",
            "Kami sedang mengurus prosedur keluar rumah sakit."
        )
    ),

    Exercise(
        id = "u129_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 网上 买 二手 书很 划算。",
        targetPinyin = "Zài wǎngshàng mǎi èrshǒu shūhěn huásuàn.",
        targetTranslation = "Membeli buku bekas di internet sangat hemat.",
        correctAnswer = "Membeli buku bekas di internet sangat hemat.",
        illustrationRes = 0,
        audioToSpeak = "在网上买二手书很划算。",
        options = listOf(
            "Membeli buku bekas di internet sangat hemat.",
            "Menyelesaikan masalah harus memakai cara yang wajar.",
            "Rambut saya basah.",
            "Talinya tiba-tiba putus."
        )
    ),

    Exercise(
        id = "u129_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyelesaikan masalah harus memakai cara yang wajar.",
        targetHanzi = "解决 问题 要用 合理 的 手段。",
        targetPinyin = "Jiějué wèntí yàoyòng hélǐ de shǒuduàn.",
        wordChips = listOf("问题:wèntí", "的:de", "合理:hélǐ", "解决:Jiějué", "要用:yàoyòng", "手段。:shǒuduàn."),
        correctAnswer = "解决,问题,要用,合理,的,手段。",
        illustrationRes = 0,
        audioToSpeak = "解决问题要用合理的手段。"
    ),

    Exercise(
        id = "u129_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membeli buku bekas di internet sangat hemat.",
        targetHanzi = "在 网上 买 二手 书很 划算。",
        targetPinyin = "Zài wǎngshàng mǎi èrshǒu shūhěn huásuàn.",
        wordChips = listOf("书很:shūhěn", "在:Zài", "网上:wǎngshàng", "买:mǎi", "划算。:huásuàn.", "二手:èrshǒu"),
        correctAnswer = "在,网上,买,二手,书很,划算。",
        audioToSpeak = "在网上买二手书很划算。"
    )
)
