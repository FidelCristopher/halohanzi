package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab125Stage1Part1Exercises = listOf(
    Exercise(
        id = "u125_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你一路平安！",
        targetPinyin = "Zhù nǐ yílù píng’ān!",
        targetTranslation = "Semoga kamu selamat di jalan!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一路:yílù", "祝:Zhù", "你:nǐ", "平安！:píng’ān!"),
        correctAnswer = "祝,你,一路,平安！",
        audioToSpeak = "祝你一路平安！"
    ),
    Exercise(
        id = "u125_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请系好安全带。",
        targetPinyin = "Qǐng jìhǎo ānquándài.",
        targetTranslation = "Silakan pasang sabuk pengaman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("系好:jìhǎo", "安全带。:ānquándài.", "请:Qǐng"),
        correctAnswer = "请,系好,安全带。",
        audioToSpeak = "请系好安全带。"
    ),
    Exercise(
        id = "u125_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你一路平安！",
        targetPinyin = "Zhù nǐ yílù píng’ān!",
        targetTranslation = "Semoga kamu selamat di jalan!",
        sentenceWithBlank = "____ 你 一路 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "平安！:píng’ān!", "一路:yílù", "你:nǐ"),
        correctAnswer = "祝,平安！",
        audioToSpeak = "祝你一路平安！"
    ),
    Exercise(
        id = "u125_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请系好安全带。",
        targetPinyin = "Qǐng jìhǎo ānquándài.",
        targetTranslation = "Silakan pasang sabuk pengaman.",
        sentenceWithBlank = "____ 系好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "安全带。:ānquándài.", "系好:jìhǎo", "一路:yílù"),
        correctAnswer = "请,安全带。",
        audioToSpeak = "请系好安全带。"
    ),
    Exercise(
        id = "u125_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平安",
        targetPinyin = "píng’ān",
        targetTranslation = "Aman / selamat",
        correctAnswer = "Aman / selamat",
        audioToSpeak = "平安",
        pictureOptions = listOf(
            PictureOption("u125_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u125_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u125_s1_p1_opt1_1", "Aman / selamat", "", R.drawable.art_calendar_clock, true),
            PictureOption("u125_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u125_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保安",
        targetPinyin = "bǎo’ān",
        targetTranslation = "Satpam / penjaga keamanan",
        correctAnswer = "Satpam / penjaga keamanan",
        audioToSpeak = "保安",
        pictureOptions = listOf(
            PictureOption("u125_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u125_s1_p1_opt2_1", "Satpam / penjaga keamanan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u125_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u125_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u125_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安全带",
        targetPinyin = "ānquándài",
        targetTranslation = "Sabuk pengaman",
        correctAnswer = "Sabuk pengaman",
        audioToSpeak = "安全带",
        pictureOptions = listOf(
            PictureOption("u125_s1_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u125_s1_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u125_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u125_s1_p1_q3_pc1_opt2", "Sabuk pengaman", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u125_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s1_p1_m3_1", "平安", "píng’ān", "Aman / selamat"),
            MatchPairItem("u125_s1_p1_m3_2", "保安", "bǎo’ān", "Satpam / penjaga keamanan"),
            MatchPairItem("u125_s1_p1_m3_3", "安全带", "ānquándài", "Sabuk pengaman")
        )
    ),

    Exercise(
        id = "u125_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Aman / selamat",
        sentenceWithBlank = "平安 (________)",
        targetHanzi = "平安",
        targetPinyin = "píng’ān",
        correctAnswer = "pingan",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "平安"
    ),

    Exercise(
        id = "u125_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satpam / penjaga keamanan",
        sentenceWithBlank = "保安 (________)",
        targetHanzi = "保安",
        targetPinyin = "bǎo’ān",
        correctAnswer = "baoan",
        keyboardKeys = listOf("b", "a", "o", "n", "e", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "保安"
    ),

    Exercise(
        id = "u125_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 一路 平安！",
        targetPinyin = "Zhù nǐ yílù píng’ān!",
        targetTranslation = "Semoga kamu selamat di jalan!",
        correctAnswer = "Semoga kamu selamat di jalan!",
        audioToSpeak = "祝你一路平安！",
        options = listOf(
            "Semoga kamu selamat di jalan!",
            "Keluar rumah jangan lupa mengunci pintu.",
            "Gelas ini bocor air.",
            "Komputer rusak, perlu dibawa untuk diperbaiki."
        )
    ),

    Exercise(
        id = "u125_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 系好 安全带。",
        targetPinyin = "Qǐng jìhǎo ānquándài.",
        targetTranslation = "Silakan pasang sabuk pengaman.",
        correctAnswer = "Silakan pasang sabuk pengaman.",
        illustrationRes = 0,
        audioToSpeak = "请系好安全带。",
        options = listOf(
            "Silakan pasang sabuk pengaman.",
            "Komputer rusak, perlu dibawa untuk diperbaiki.",
            "Tolong periksa apakah jendela sudah terkunci dengan baik?",
            "Saya memerlukan satu set perkakas."
        )
    ),

    Exercise(
        id = "u125_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga kamu selamat di jalan!",
        targetHanzi = "祝 你 一路 平安！",
        targetPinyin = "Zhù nǐ yílù píng’ān!",
        wordChips = listOf("一路:yílù", "祝:Zhù", "你:nǐ", "平安！:píng’ān!"),
        correctAnswer = "祝,你,一路,平安！",
        illustrationRes = 0,
        audioToSpeak = "祝你一路平安！"
    ),

    Exercise(
        id = "u125_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan pasang sabuk pengaman.",
        targetHanzi = "请 系好 安全带。",
        targetPinyin = "Qǐng jìhǎo ānquándài.",
        wordChips = listOf("系好:jìhǎo", "安全带。:ānquándài.", "请:Qǐng"),
        correctAnswer = "请,系好,安全带。",
        audioToSpeak = "请系好安全带。"
    )
)

val bab125Stage1Part2Exercises = listOf(
    Exercise(
        id = "u125_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保安",
        targetPinyin = "bǎo’ān",
        targetTranslation = "Satpam / penjaga keamanan",
        correctAnswer = "Satpam / penjaga keamanan",
        audioToSpeak = "保安",
        pictureOptions = listOf(
            PictureOption("u125_s1_p2_opt1_1", "Satpam / penjaga keamanan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u125_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u125_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u125_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u125_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安全带",
        targetPinyin = "ānquándài",
        targetTranslation = "Sabuk pengaman",
        correctAnswer = "Sabuk pengaman",
        audioToSpeak = "安全带",
        pictureOptions = listOf(
            PictureOption("u125_s1_p2_opt2_1", "Sabuk pengaman", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u125_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u125_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u125_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u125_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平安",
        targetPinyin = "píng’ān",
        targetTranslation = "Aman / selamat",
        correctAnswer = "Aman / selamat",
        audioToSpeak = "平安",
        pictureOptions = listOf(
            PictureOption("u125_s1_p2_q3_pc1_opt2", "Aman / selamat", "", R.drawable.art_calendar_clock, true),
            PictureOption("u125_s1_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u125_s1_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u125_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u125_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s1_p2_m3_1", "平安", "píng’ān", "Aman / selamat"),
            MatchPairItem("u125_s1_p2_m3_2", "保安", "bǎo’ān", "Satpam / penjaga keamanan"),
            MatchPairItem("u125_s1_p2_m3_3", "安全带", "ānquándài", "Sabuk pengaman")
        )
    ),

    Exercise(
        id = "u125_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satpam / penjaga keamanan",
        sentenceWithBlank = "保安 (________)",
        targetHanzi = "保安",
        targetPinyin = "bǎo’ān",
        correctAnswer = "baoan",
        keyboardKeys = listOf("b", "a", "o", "n", "e", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "保安"
    ),

    Exercise(
        id = "u125_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sabuk pengaman",
        sentenceWithBlank = "安全带 (________)",
        targetHanzi = "安全带",
        targetPinyin = "ānquándài",
        correctAnswer = "anquandai",
        keyboardKeys = listOf("a", "n", "q", "u", "d", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "安全带"
    ),

    Exercise(
        id = "u125_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "门口 的 保安 叔叔 非常 热情。",
        targetPinyin = "Ménkǒu de bǎo’ān shūshu fēicháng rèqíng.",
        targetTranslation = "Paman satpam di pintu masuk sangat ramah.",
        correctAnswer = "Paman satpam di pintu masuk sangat ramah.",
        audioToSpeak = "门口的保安叔叔非常热情。",
        options = listOf(
            "Paman satpam di pintu masuk sangat ramah.",
            "Gelas ini bocor air.",
            "Komputer rusak, perlu dibawa untuk diperbaiki.",
            "Tolong periksa apakah jendela sudah terkunci dengan baik?"
        )
    ),

    Exercise(
        id = "u125_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坐 汽车 一定 要 系好 安全带。",
        targetPinyin = "Zuò qìchē yídìng yào jìhǎo ānquándài.",
        targetTranslation = "Naik mobil harus selalu memasang sabuk pengaman.",
        correctAnswer = "Naik mobil harus selalu memasang sabuk pengaman.",
        illustrationRes = 0,
        audioToSpeak = "坐汽车一定要系好安全带。",
        options = listOf(
            "Naik mobil harus selalu memasang sabuk pengaman.",
            "Tolong periksa apakah jendela sudah terkunci dengan baik?",
            "Saya memerlukan satu set perkakas.",
            "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah."
        )
    ),

    Exercise(
        id = "u125_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paman satpam di pintu masuk sangat ramah.",
        targetHanzi = "门口 的 保安 叔叔 非常 热情。",
        targetPinyin = "Ménkǒu de bǎo’ān shūshu fēicháng rèqíng.",
        wordChips = listOf("的:de", "非常:fēicháng", "热情。:rèqíng.", "叔叔:shūshu", "门口:Ménkǒu", "保安:bǎo’ān"),
        correctAnswer = "门口,的,保安,叔叔,非常,热情。",
        illustrationRes = 0,
        audioToSpeak = "门口的保安叔叔非常热情。"
    ),

    Exercise(
        id = "u125_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik mobil harus selalu memasang sabuk pengaman.",
        targetHanzi = "坐 汽车 一定 要 系好 安全带。",
        targetPinyin = "Zuò qìchē yídìng yào jìhǎo ānquándài.",
        wordChips = listOf("汽车:qìchē", "一定:yídìng", "安全带。:ānquándài.", "坐:Zuò", "要:yào", "系好:jìhǎo"),
        correctAnswer = "坐,汽车,一定,要,系好,安全带。",
        audioToSpeak = "坐汽车一定要系好安全带。"
    )
)
