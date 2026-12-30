package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 269 - Stage 7: Mengalir Masuk & Mengalihkan
 * Kosakata: 流入 (liúrù), 转移 (zhuǎnyí)
 */

val bab269Stage7Part1Exercises = listOf(
    Exercise(
        id = "u269_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清澈的溪水顺着山谷缓缓流入大河",
        targetPinyin = "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé",
        targetTranslation = "Air sungai kecil yang jernih mengalir pelan ke sungai besar.",
        dialogueSpeakerText = "心情不好时听听音乐可以转移注意力",
        dialogueSpeakerPinyin = "Xīnqíng bùhǎo shí tīngting yīnyuè kěyǐ zhuǎnyí zhùyìlì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大河:dàhé", "清澈的:Qīngchèdé", "缓缓:huǎnhuǎn", "流入:liúrù", "顺着:shùnzhe", "溪水:xīshuǐ", "山谷:shāngǔ"),
        correctAnswer = "清澈的,溪水,顺着,山谷,缓缓,流入,大河",
        audioToSpeak = "清澈的溪水顺着山谷缓缓流入大河。"
    ),
    Exercise(
        id = "u269_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "心情不好时听听音乐可以转移注意力",
        targetPinyin = "Xīnqíng bùhǎo shí tīngting yīnyuè kěyǐ zhuǎnyí zhùyìlì",
        targetTranslation = "Saat suasana hati kurang baik, mendengar musik bisa mengalihkan perhatian.",
        dialogueSpeakerText = "清澈的溪水顺着山谷缓缓流入大河",
        dialogueSpeakerPinyin = "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé",
        dialogueBlankIsFirst = false,
        wordChips = listOf("转移:zhuǎnyí", "听听:tīngting", "音乐:yīnyuè", "心情:Xīnqíng", "可以:kěyǐ", "时:shí", "不好:bùhǎo", "注意力:zhùyìlì"),
        correctAnswer = "心情,不好,时,听听,音乐,可以,转移,注意力",
        audioToSpeak = "心情不好时听听音乐可以转移注意力。"
    ),
    Exercise(
        id = "u269_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清澈的溪水顺着山谷缓缓流入大河",
        targetPinyin = "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé",
        targetTranslation = "Air sungai kecil yang jernih mengalir pelan ke sungai besar.",
        sentenceWithBlank = "____ 溪水 顺着 山谷 缓缓 流入 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清澈的:Qīngchèdé", "大河:dàhé", "缓缓:huǎnhuǎn", "流入:liúrù"),
        correctAnswer = "清澈的,大河",
        audioToSpeak = "清澈的溪水顺着山谷缓缓流入大河。"
    ),
    Exercise(
        id = "u269_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "心情不好时听听音乐可以转移注意力",
        targetPinyin = "Xīnqíng bùhǎo shí tīngting yīnyuè kěyǐ zhuǎnyí zhùyìlì",
        targetTranslation = "Saat suasana hati kurang baik, mendengar musik bisa mengalihkan perhatian.",
        sentenceWithBlank = "____ 不好 时 听听 音乐 可以 转移 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("心情:Xīnqíng", "注意力:zhùyìlì", "转移:zhuǎnyí", "听听:tīngting"),
        correctAnswer = "心情,注意力",
        audioToSpeak = "心情不好时听听音乐可以转移注意力。"
    ),
    Exercise(
        id = "u269_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流入",
        targetPinyin = "liúrù",
        targetTranslation = "mengalir masuk",
        correctAnswer = "mengalir masuk",
        audioToSpeak = "流入",
        pictureOptions = listOf(
            PictureOption("u269_s7_p1_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u269_s7_p1_p1_1", "mengalir masuk", "", R.drawable.art_food_water, true),
            PictureOption("u269_s7_p1_p1_3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u269_s7_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u269_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转移",
        targetPinyin = "zhuǎnyí",
        targetTranslation = "mengalihkan / memindahkan",
        correctAnswer = "mengalihkan / memindahkan",
        audioToSpeak = "转移",
        pictureOptions = listOf(
            PictureOption("u269_s7_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u269_s7_p1_p2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u269_s7_p1_p2_1", "mengalihkan / memindahkan", "", R.drawable.art_food_noodles, true),
            PictureOption("u269_s7_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u269_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s7_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u269_s7_p1_q3_pc1_opt3", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true),
            PictureOption("u269_s7_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u269_s7_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u269_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s7_p1_q3_pc2_opt4", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u269_s7_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u269_s7_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u269_s7_p1_q3_pc2_opt3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u269_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s7_p1_q3_1", "流入", "liúrù", "mengalir masuk"),
            MatchPairItem("u269_s7_p1_q3_2", "转移", "zhuǎnyí", "mengalihkan / memindahkan"),
            MatchPairItem("u269_s7_p1_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s7_p1_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalir masuk",
        sentenceWithBlank = "流入 (________)",
        targetHanzi = "流入",
        targetPinyin = "liúrù",
        correctAnswer = "liuru",
        keyboardKeys = listOf("l", "i", "u", "r", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "流入"
    ),
    Exercise(
        id = "u269_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalihkan / memindahkan",
        sentenceWithBlank = "转移 (________)",
        targetHanzi = "转移",
        targetPinyin = "zhuǎnyí",
        correctAnswer = "zhuanyi",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "y", "i", "e", "o", "b", "d", "g"),
        audioToSpeak = "转移"
    ),
    Exercise(
        id = "u269_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清澈的 溪水 顺着 山谷 缓缓 流入 大河",
        targetPinyin = "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé",
        targetTranslation = "Air sungai kecil yang jernih mengalir pelan ke sungai besar.",
        options = listOf(
            "Air sungai kecil yang jernih mengalir pelan ke sungai besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Air sungai kecil yang jernih mengalir pelan ke sungai besar.",
        audioToSpeak = "清澈的溪水顺着山谷缓缓流入大河。"
    ),
    Exercise(
        id = "u269_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "心情 不好 时 听听 音乐 可以 转移 注意力",
        targetPinyin = "Xīnqíng bùhǎo shí tīngting yīnyuè kěyǐ zhuǎnyí zhùyìlì",
        targetTranslation = "Saat suasana hati kurang baik, mendengar musik bisa mengalihkan perhatian.",
        options = listOf(
            "Saat suasana hati kurang baik, mendengar musik bisa mengalihkan perhatian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat suasana hati kurang baik, mendengar musik bisa mengalihkan perhatian.",
        audioToSpeak = "心情不好时听听音乐可以转移注意力。"
    ),
    Exercise(
        id = "u269_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "清澈的 溪水 顺着 山谷 缓缓 流入 大河",
        targetPinyin = "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé",
        targetTranslation = "Air sungai kecil yang jernih mengalir pelan ke sungai besar.",
        sentenceWithBlank = "Arti dari 「流入」 adalah ________.",
        options = listOf("masa kini", "berlanjut", "sepanjang tahun", "mengalir masuk"),
        correctAnswer = "mengalir masuk",
        audioToSpeak = "清澈的溪水顺着山谷缓缓流入大河。"
    ),
    Exercise(
        id = "u269_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air sungai kecil yang jernih mengalir pelan ke sungai besar.",
        targetHanzi = "清澈的 溪水 顺着 山谷 缓缓 流入 大河",
        targetPinyin = "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé",
        wordChips = listOf("大河:dàhé", "清澈的:Qīngchèdé", "缓缓:huǎnhuǎn", "流入:liúrù", "顺着:shùnzhe", "溪水:xīshuǐ", "山谷:shāngǔ"),
        correctAnswer = "清澈的,溪水,顺着,山谷,缓缓,流入,大河",
        illustrationRes = 0,
        audioToSpeak = "清澈的溪水顺着山谷缓缓流入大河。"
    ),
    Exercise(
        id = "u269_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat suasana hati kurang baik, mendengar musik bisa mengalihkan perhatian.",
        targetHanzi = "心情 不好 时 听听 音乐 可以 转移 注意力",
        targetPinyin = "Xīnqíng bùhǎo shí tīngting yīnyuè kěyǐ zhuǎnyí zhùyìlì",
        wordChips = listOf("转移:zhuǎnyí", "听听:tīngting", "音乐:yīnyuè", "心情:Xīnqíng", "可以:kěyǐ", "时:shí", "不好:bùhǎo", "注意力:zhùyìlì"),
        correctAnswer = "心情,不好,时,听听,音乐,可以,转移,注意力",
        audioToSpeak = "心情不好时听听音乐可以转移注意力。"
    )
)

val bab269Stage7Part2Exercises = listOf(
    Exercise(
        id = "u269_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流入",
        targetPinyin = "liúrù",
        targetTranslation = "mengalir masuk",
        correctAnswer = "mengalir masuk",
        audioToSpeak = "流入",
        pictureOptions = listOf(
            PictureOption("u269_s7_p2_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u269_s7_p2_p1_1", "mengalir masuk", "", R.drawable.art_food_water, true),
            PictureOption("u269_s7_p2_p1_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u269_s7_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u269_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转移",
        targetPinyin = "zhuǎnyí",
        targetTranslation = "mengalihkan / memindahkan",
        correctAnswer = "mengalihkan / memindahkan",
        audioToSpeak = "转移",
        pictureOptions = listOf(
            PictureOption("u269_s7_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u269_s7_p2_p2_1", "mengalihkan / memindahkan", "", R.drawable.art_food_noodles, true),
            PictureOption("u269_s7_p2_p2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u269_s7_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u269_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s7_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u269_s7_p2_q3_pc1_opt3", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true),
            PictureOption("u269_s7_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u269_s7_p2_q3_pc1_opt4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u269_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s7_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u269_s7_p2_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u269_s7_p2_q3_pc2_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u269_s7_p2_q3_pc2_opt4", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u269_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s7_p2_q3_1", "流入", "liúrù", "mengalir masuk"),
            MatchPairItem("u269_s7_p2_q3_2", "转移", "zhuǎnyí", "mengalihkan / memindahkan"),
            MatchPairItem("u269_s7_p2_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s7_p2_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalir masuk",
        sentenceWithBlank = "流入 (________)",
        targetHanzi = "流入",
        targetPinyin = "liúrù",
        correctAnswer = "liuru",
        keyboardKeys = listOf("l", "i", "u", "r", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "流入"
    ),
    Exercise(
        id = "u269_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalihkan / memindahkan",
        sentenceWithBlank = "转移 (________)",
        targetHanzi = "转移",
        targetPinyin = "zhuǎnyí",
        correctAnswer = "zhuanyi",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "y", "i", "e", "o", "b", "d", "g"),
        audioToSpeak = "转移"
    ),
    Exercise(
        id = "u269_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大雨 来临 前 工作人员 及时 转移 了 物资",
        targetPinyin = "Dàyǔ láilín qián gōngzuòrényuán jíshí zhuǎnyí le wùzī",
        targetTranslation = "Sebelum hujan deras datang, petugas segera memindahkan barang persediaan.",
        options = listOf(
            "Sebelum hujan deras datang, petugas segera memindahkan barang persediaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum hujan deras datang, petugas segera memindahkan barang persediaan.",
        audioToSpeak = "大雨来临前工作人员及时转移了物资。"
    ),
    Exercise(
        id = "u269_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "融化的 雪水 汇成 小溪 流入 下游 水库",
        targetPinyin = "Rónghuàde xuěshuǐ huìchéng xiǎoxī liúrù xiàyóu shuǐkù",
        targetTranslation = "Air salju yang mencair mengalir masuk ke waduk di hilir.",
        options = listOf(
            "Air salju yang mencair mengalir masuk ke waduk di hilir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Air salju yang mencair mengalir masuk ke waduk di hilir.",
        audioToSpeak = "融化的雪水汇成小溪流入下游水库。"
    ),
    Exercise(
        id = "u269_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大雨 来临 前 工作人员 及时 转移 了 物资",
        targetPinyin = "Dàyǔ láilín qián gōngzuòrényuán jíshí zhuǎnyí le wùzī",
        targetTranslation = "Sebelum hujan deras datang, petugas segera memindahkan barang persediaan.",
        sentenceWithBlank = "Arti dari 「流入」 adalah ________.",
        options = listOf("masa kini", "berlanjut", "sepanjang tahun", "mengalir masuk"),
        correctAnswer = "mengalir masuk",
        audioToSpeak = "大雨来临前工作人员及时转移了物资。"
    ),
    Exercise(
        id = "u269_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum hujan deras datang, petugas segera memindahkan barang persediaan.",
        targetHanzi = "大雨 来临 前 工作人员 及时 转移 了 物资",
        targetPinyin = "Dàyǔ láilín qián gōngzuòrényuán jíshí zhuǎnyí le wùzī",
        wordChips = listOf("前:qián", "大雨:Dàyǔ", "物资:wùzī", "转移:zhuǎnyí", "了:le", "及时:jíshí", "来临:láilín", "工作人员:gōngzuòrényuán"),
        correctAnswer = "大雨,来临,前,工作人员,及时,转移,了,物资",
        illustrationRes = 0,
        audioToSpeak = "大雨来临前工作人员及时转移了物资。"
    ),
    Exercise(
        id = "u269_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Air salju yang mencair mengalir masuk ke waduk di hilir.",
        targetHanzi = "融化的 雪水 汇成 小溪 流入 下游 水库",
        targetPinyin = "Rónghuàde xuěshuǐ huìchéng xiǎoxī liúrù xiàyóu shuǐkù",
        wordChips = listOf("水库:shuǐkù", "雪水:xuěshuǐ", "流入:liúrù", "融化的:Rónghuàde", "汇成:huìchéng", "小溪:xiǎoxī", "下游:xiàyóu"),
        correctAnswer = "融化的,雪水,汇成,小溪,流入,下游,水库",
        audioToSpeak = "融化的雪水汇成小溪流入下游水库。"
    )
)
