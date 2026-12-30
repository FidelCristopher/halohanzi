package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab124Stage8Part1Exercises = listOf(
    Exercise(
        id = "u124_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我给手机充值了。",
        targetPinyin = "Wǒ gěi shǒujī chōngzhí le.",
        targetTranslation = "Saya sudah mengisi ulang pulsa ponsel.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "给:gěi", "充值:chōngzhí", "手机:shǒujī", "我:Wǒ"),
        correctAnswer = "我,给,手机,充值,了。",
        audioToSpeak = "我给手机充值了。"
    ),
    Exercise(
        id = "u124_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "成都是四川省会。",
        targetPinyin = "Chéngdū shì Sìchuān shěnghuì.",
        targetTranslation = "Chengdu adalah ibu kota Provinsi Sichuan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "四川:Sìchuān", "成都:Chéngdū", "省会。:shěnghuì."),
        correctAnswer = "成都,是,四川,省会。",
        audioToSpeak = "成都是四川省会。"
    ),
    Exercise(
        id = "u124_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我给手机充值了。",
        targetPinyin = "Wǒ gěi shǒujī chōngzhí le.",
        targetTranslation = "Saya sudah mengisi ulang pulsa ponsel.",
        sentenceWithBlank = "____ 给 手机 充值 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "给:gěi", "充值:chōngzhí"),
        correctAnswer = "我,了。",
        audioToSpeak = "我给手机充值了。"
    ),
    Exercise(
        id = "u124_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "成都是四川省会。",
        targetPinyin = "Chéngdū shì Sìchuān shěnghuì.",
        targetTranslation = "Chengdu adalah ibu kota Provinsi Sichuan.",
        sentenceWithBlank = "____ 是 四川 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("成都:Chéngdū", "省会。:shěnghuì.", "是:shì", "四川:Sìchuān"),
        correctAnswer = "成都,省会。",
        audioToSpeak = "成都是四川省会。"
    ),
    Exercise(
        id = "u124_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充值",
        targetPinyin = "chōngzhí",
        targetTranslation = "Isi ulang / top up",
        correctAnswer = "Isi ulang / top up",
        audioToSpeak = "充值",
        pictureOptions = listOf(
            PictureOption("u124_s8_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u124_s8_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u124_s8_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u124_s8_p1_opt1_1", "Isi ulang / top up", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u124_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省会",
        targetPinyin = "shěnghuì",
        targetTranslation = "Ibu kota provinsi",
        correctAnswer = "Ibu kota provinsi",
        audioToSpeak = "省会",
        pictureOptions = listOf(
            PictureOption("u124_s8_p1_opt2_1", "Ibu kota provinsi", "", R.drawable.art_tour_travel, true),
            PictureOption("u124_s8_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u124_s8_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u124_s8_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u124_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s8_p1_m3_1", "充值", "chōngzhí", "Isi ulang / top up"),
            MatchPairItem("u124_s8_p1_m3_2", "省会", "shěnghuì", "Ibu kota provinsi")
        )
    ),

    Exercise(
        id = "u124_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Isi ulang / top up",
        sentenceWithBlank = "充值 (________)",
        targetHanzi = "充值",
        targetPinyin = "chōngzhí",
        correctAnswer = "chongzhi",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "z", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "充值"
    ),

    Exercise(
        id = "u124_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ibu kota provinsi",
        sentenceWithBlank = "省会 (________)",
        targetHanzi = "省会",
        targetPinyin = "shěnghuì",
        correctAnswer = "shenghui",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "u", "i", "a", "o", "t", "l", "m"),
        audioToSpeak = "省会"
    ),

    Exercise(
        id = "u124_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 给 手机 充值 了。",
        targetPinyin = "Wǒ gěi shǒujī chōngzhí le.",
        targetTranslation = "Saya sudah mengisi ulang pulsa ponsel.",
        correctAnswer = "Saya sudah mengisi ulang pulsa ponsel.",
        audioToSpeak = "我给手机充值了。",
        options = listOf(
            "Saya sudah mengisi ulang pulsa ponsel.",
            "Lima lebih besar dari tiga.",
            "Beberapa tahun ini perubahan kampung halaman sangat besar.",
            "Di alun-alun sedang berlangsung pertunjukan berskala besar."
        )
    ),

    Exercise(
        id = "u124_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "成都 是 四川 省会。",
        targetPinyin = "Chéngdū shì Sìchuān shěnghuì.",
        targetTranslation = "Chengdu adalah ibu kota Provinsi Sichuan.",
        correctAnswer = "Chengdu adalah ibu kota Provinsi Sichuan.",
        illustrationRes = 0,
        audioToSpeak = "成都是四川省会。",
        options = listOf(
            "Chengdu adalah ibu kota Provinsi Sichuan.",
            "Mendengar bel, para siswa segera masuk kelas.",
            "Angin terlalu kencang meniup pohon di pinggir jalan hingga miring.",
            "Saya sudah mengisi ulang pulsa ponsel."
        )
    ),

    Exercise(
        id = "u124_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mengisi ulang pulsa ponsel.",
        targetHanzi = "我 给 手机 充值 了。",
        targetPinyin = "Wǒ gěi shǒujī chōngzhí le.",
        wordChips = listOf("了。:le.", "给:gěi", "充值:chōngzhí", "手机:shǒujī", "我:Wǒ"),
        correctAnswer = "我,给,手机,充值,了。",
        illustrationRes = 0,
        audioToSpeak = "我给手机充值了。"
    ),

    Exercise(
        id = "u124_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Chengdu adalah ibu kota Provinsi Sichuan.",
        targetHanzi = "成都 是 四川 省会。",
        targetPinyin = "Chéngdū shì Sìchuān shěnghuì.",
        wordChips = listOf("是:shì", "四川:Sìchuān", "成都:Chéngdū", "省会。:shěnghuì."),
        correctAnswer = "成都,是,四川,省会。",
        audioToSpeak = "成都是四川省会。"
    )
)

val bab124Stage8Part2Exercises = listOf(
    Exercise(
        id = "u124_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省会",
        targetPinyin = "shěnghuì",
        targetTranslation = "Ibu kota provinsi",
        correctAnswer = "Ibu kota provinsi",
        audioToSpeak = "省会",
        pictureOptions = listOf(
            PictureOption("u124_s8_p2_opt1_1", "Ibu kota provinsi", "", R.drawable.art_tour_travel, true),
            PictureOption("u124_s8_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u124_s8_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u124_s8_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u124_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充值",
        targetPinyin = "chōngzhí",
        targetTranslation = "Isi ulang / top up",
        correctAnswer = "Isi ulang / top up",
        audioToSpeak = "充值",
        pictureOptions = listOf(
            PictureOption("u124_s8_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u124_s8_p2_q2_pc1_opt2", "Isi ulang / top up", "", R.drawable.art_pos_in, true),
            PictureOption("u124_s8_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u124_s8_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u124_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s8_p2_m2_1", "充值", "chōngzhí", "Isi ulang / top up"),
            MatchPairItem("u124_s8_p2_m2_2", "省会", "shěnghuì", "Ibu kota provinsi")
        )
    ),

    Exercise(
        id = "u124_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ibu kota provinsi",
        sentenceWithBlank = "省会 (________)",
        targetHanzi = "省会",
        targetPinyin = "shěnghuì",
        correctAnswer = "shenghui",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "u", "i", "a", "o", "t", "l", "m"),
        audioToSpeak = "省会"
    ),

    Exercise(
        id = "u124_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你可以 在 网上 给 公交卡 充值。",
        targetPinyin = "Nǐkěyǐ zài wǎngshàng gěi gōngjiāokǎ chōngzhí.",
        targetTranslation = "Kamu bisa mengisi ulang kartu bus secara online.",
        correctAnswer = "Kamu bisa mengisi ulang kartu bus secara online.",
        audioToSpeak = "你可以在网上给公交卡充值。",
        options = listOf(
            "Kamu bisa mengisi ulang kartu bus secara online.",
            "Beberapa tahun ini perubahan kampung halaman sangat besar.",
            "Di alun-alun sedang berlangsung pertunjukan berskala besar.",
            "Air sungai ini sangat dangkal."
        )
    ),

    Exercise(
        id = "u124_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 打算 暑假去 省会 城市 玩。",
        targetPinyin = "Wǒmen dǎsuàn shǔjiàqù shěnghuì chéngshì wán.",
        targetTranslation = "Kami berencana liburan musim panas jalan-jalan ke ibu kota provinsi.",
        correctAnswer = "Kami berencana liburan musim panas jalan-jalan ke ibu kota provinsi.",
        illustrationRes = 0,
        audioToSpeak = "我们打算暑假去省会城市玩。",
        options = listOf(
            "Kami berencana liburan musim panas jalan-jalan ke ibu kota provinsi.",
            "Angin terlalu kencang meniup pohon di pinggir jalan hingga miring.",
            "Saya sudah mengisi ulang pulsa ponsel.",
            "Chengdu adalah ibu kota Provinsi Sichuan."
        )
    ),

    Exercise(
        id = "u124_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu bisa mengisi ulang kartu bus secara online.",
        targetHanzi = "你可以 在 网上 给 公交卡 充值。",
        targetPinyin = "Nǐkěyǐ zài wǎngshàng gěi gōngjiāokǎ chōngzhí.",
        wordChips = listOf("在:zài", "网上:wǎngshàng", "充值。:chōngzhí.", "公交卡:gōngjiāokǎ", "你可以:Nǐkěyǐ", "给:gěi"),
        correctAnswer = "你可以,在,网上,给,公交卡,充值。",
        illustrationRes = 0,
        audioToSpeak = "你可以在网上给公交卡充值。"
    ),

    Exercise(
        id = "u124_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berencana liburan musim panas jalan-jalan ke ibu kota provinsi.",
        targetHanzi = "我们 打算 暑假去 省会 城市 玩。",
        targetPinyin = "Wǒmen dǎsuàn shǔjiàqù shěnghuì chéngshì wán.",
        wordChips = listOf("打算:dǎsuàn", "暑假去:shǔjiàqù", "省会:shěnghuì", "城市:chéngshì", "我们:Wǒmen", "玩。:wán."),
        correctAnswer = "我们,打算,暑假去,省会,城市,玩。",
        audioToSpeak = "我们打算暑假去省会城市玩。"
    )
)
