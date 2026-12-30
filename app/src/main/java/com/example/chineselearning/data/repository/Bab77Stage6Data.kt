package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab77Stage6Part1Exercises = listOf(
    Exercise(
        id = "u77_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "对不起，打扰你了。",
        targetPinyin = "Duìbuqǐ, dǎrǎo nǐ le.",
        targetTranslation = "Maaf, saya sudah mengganggumu.",
        dialogueSpeakerText = "没关系！",
        dialogueSpeakerPinyin = "Méi guānxi!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "了。:le.", "打扰:dǎrǎo", "对不起，:Duìbuqǐ,"),
        correctAnswer = "对不起，,打扰,你,了。",
        audioToSpeak = "对不起，打扰你了。"
    ),
    Exercise(
        id = "u77_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我只是开玩笑。",
        targetPinyin = "Wǒ zhǐshì kāiwánxiào.",
        targetTranslation = "Saya hanya bercanda.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("只是:zhǐshì", "开玩笑。:kāiwánxiào.", "我:Wǒ"),
        correctAnswer = "我,只是,开玩笑。",
        audioToSpeak = "我只是开玩笑。"
    ),
    Exercise(
        id = "u77_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "对不起，打扰你了。",
        targetPinyin = "Duìbuqǐ, dǎrǎo nǐ le.",
        targetTranslation = "Maaf, saya sudah mengganggumu.",
        sentenceWithBlank = "____ 打扰 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("对不起，:Duìbuqǐ,", "了。:le.", "你:nǐ", "打扰:dǎrǎo"),
        correctAnswer = "对不起，,了。",
        audioToSpeak = "对不起，打扰你了。"
    ),
    Exercise(
        id = "u77_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我只是开玩笑。",
        targetPinyin = "Wǒ zhǐshì kāiwánxiào.",
        targetTranslation = "Saya hanya bercanda.",
        sentenceWithBlank = "____ 只是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "开玩笑。:kāiwánxiào.", "只是:zhǐshì", "你:nǐ"),
        correctAnswer = "我,开玩笑。",
        audioToSpeak = "我只是开玩笑。"
    ),
    Exercise(
        id = "u77_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开玩笑",
        targetPinyin = "kāi wánxiào",
        targetTranslation = "Bercanda / bergurau",
        correctAnswer = "Bercanda / bergurau",
        audioToSpeak = "开玩笑",
        pictureOptions = listOf(
            PictureOption("u77_s6_p1_opt1_1", "Bercanda / bergurau", "", R.drawable.art_body_face, true),
            PictureOption("u77_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u77_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u77_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u77_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扰",
        targetPinyin = "dǎrǎo",
        targetTranslation = "Mengganggu",
        correctAnswer = "Mengganggu",
        audioToSpeak = "打扰",
        pictureOptions = listOf(
            PictureOption("u77_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u77_s6_p1_opt2_1", "Mengganggu", "", R.drawable.art_mod_wrong, true),
            PictureOption("u77_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u77_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讨厌",
        targetPinyin = "tǎoyàn",
        targetTranslation = "Tidak suka / menyebalkan",
        correctAnswer = "Tidak suka / menyebalkan",
        audioToSpeak = "讨厌",
        pictureOptions = listOf(
            PictureOption("u77_s6_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u77_s6_p1_q3_pc1_opt4", "Tidak suka / menyebalkan", "", R.drawable.art_cal_today, true),
            PictureOption("u77_s6_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s6_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u77_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s6_p1_m3_1", "开玩笑", "kāi wánxiào", "Bercanda / bergurau"),
            MatchPairItem("u77_s6_p1_m3_2", "打扰", "dǎrǎo", "Mengganggu"),
            MatchPairItem("u77_s6_p1_m3_3", "讨厌", "tǎoyàn", "Tidak suka / menyebalkan")
        )
    ),

    Exercise(
        id = "u77_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bercanda / bergurau",
        sentenceWithBlank = "开玩笑 (________)",
        targetHanzi = "开玩笑",
        targetPinyin = "kāi wánxiào",
        correctAnswer = "kaiwanxiao",
        keyboardKeys = listOf("k", "a", "i", "w", "n", "x", "o", "e", "u", "g", "h", "s"),
        audioToSpeak = "开玩笑"
    ),

    Exercise(
        id = "u77_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengganggu",
        sentenceWithBlank = "打扰 (________)",
        targetHanzi = "打扰",
        targetPinyin = "dǎrǎo",
        correctAnswer = "darao",
        keyboardKeys = listOf("d", "a", "r", "o", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打扰"
    ),

    Exercise(
        id = "u77_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对不起， 打扰 你 了。",
        targetPinyin = "Duìbuqǐ, dǎrǎo nǐ le.",
        targetTranslation = "Maaf, saya sudah mengganggumu.",
        correctAnswer = "Maaf, saya sudah mengganggumu.",
        audioToSpeak = "对不起，打扰你了。",
        options = listOf(
            "Maaf, saya sudah mengganggumu.",
            "Contoh ini sangat jelas.",
            "Saya suka buah, misalnya apel.",
            "Guru menceritakan sebuah contoh kepada kami."
        )
    ),

    Exercise(
        id = "u77_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 只是 开玩笑。",
        targetPinyin = "Wǒ zhǐshì kāiwánxiào.",
        targetTranslation = "Saya hanya bercanda.",
        correctAnswer = "Saya hanya bercanda.",
        illustrationRes = 0,
        audioToSpeak = "我只是开玩笑。",
        options = listOf(
            "Saya hanya bercanda.",
            "Maaf, saya sudah mengganggumu.",
            "Saya paling tidak suka cuaca hujan.",
            "Dia sedang tidur, jangan ganggu dia."
        )
    ),

    Exercise(
        id = "u77_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf, saya sudah mengganggumu.",
        targetHanzi = "对不起， 打扰 你 了。",
        targetPinyin = "Duìbuqǐ, dǎrǎo nǐ le.",
        wordChips = listOf("你:nǐ", "了。:le.", "打扰:dǎrǎo", "对不起，:Duìbuqǐ,"),
        correctAnswer = "对不起，,打扰,你,了。",
        illustrationRes = 0,
        audioToSpeak = "对不起，打扰你了。"
    ),

    Exercise(
        id = "u77_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya hanya bercanda.",
        targetHanzi = "我 只是 开玩笑。",
        targetPinyin = "Wǒ zhǐshì kāiwánxiào.",
        wordChips = listOf("只是:zhǐshì", "开玩笑。:kāiwánxiào.", "我:Wǒ"),
        correctAnswer = "我,只是,开玩笑。",
        audioToSpeak = "我只是开玩笑。"
    )
)

val bab77Stage6Part2Exercises = listOf(
    Exercise(
        id = "u77_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扰",
        targetPinyin = "dǎrǎo",
        targetTranslation = "Mengganggu",
        correctAnswer = "Mengganggu",
        audioToSpeak = "打扰",
        pictureOptions = listOf(
            PictureOption("u77_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u77_s6_p2_opt1_1", "Mengganggu", "", R.drawable.art_mod_wrong, true),
            PictureOption("u77_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u77_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u77_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讨厌",
        targetPinyin = "tǎoyàn",
        targetTranslation = "Tidak suka / menyebalkan",
        correctAnswer = "Tidak suka / menyebalkan",
        audioToSpeak = "讨厌",
        pictureOptions = listOf(
            PictureOption("u77_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u77_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s6_p2_opt2_1", "Tidak suka / menyebalkan", "", R.drawable.art_cal_today, true),
            PictureOption("u77_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u77_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开玩笑",
        targetPinyin = "kāi wánxiào",
        targetTranslation = "Bercanda / bergurau",
        correctAnswer = "Bercanda / bergurau",
        audioToSpeak = "开玩笑",
        pictureOptions = listOf(
            PictureOption("u77_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u77_s6_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u77_s6_p2_q3_pc1_opt3", "Bercanda / bergurau", "", R.drawable.art_body_face, true),
            PictureOption("u77_s6_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u77_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s6_p2_m3_1", "开玩笑", "kāi wánxiào", "Bercanda / bergurau"),
            MatchPairItem("u77_s6_p2_m3_2", "打扰", "dǎrǎo", "Mengganggu"),
            MatchPairItem("u77_s6_p2_m3_3", "讨厌", "tǎoyàn", "Tidak suka / menyebalkan")
        )
    ),

    Exercise(
        id = "u77_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengganggu",
        sentenceWithBlank = "打扰 (________)",
        targetHanzi = "打扰",
        targetPinyin = "dǎrǎo",
        correctAnswer = "darao",
        keyboardKeys = listOf("d", "a", "r", "o", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打扰"
    ),

    Exercise(
        id = "u77_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak suka / menyebalkan",
        sentenceWithBlank = "讨厌 (________)",
        targetHanzi = "讨厌",
        targetPinyin = "tǎoyàn",
        correctAnswer = "taoyan",
        keyboardKeys = listOf("t", "a", "o", "y", "n", "e", "i", "u", "g", "h", "s", "l"),
        audioToSpeak = "讨厌"
    ),

    Exercise(
        id = "u77_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最 讨厌 下雨 的 天气。",
        targetPinyin = "Wǒ zuì tǎoyàn xiàyǔ de tiānqì.",
        targetTranslation = "Saya paling tidak suka cuaca hujan.",
        correctAnswer = "Saya paling tidak suka cuaca hujan.",
        audioToSpeak = "我最讨厌下雨的天气。",
        options = listOf(
            "Saya paling tidak suka cuaca hujan.",
            "Saya suka buah, misalnya apel.",
            "Guru menceritakan sebuah contoh kepada kami.",
            "Adik perempuan sangat ceria."
        )
    ),

    Exercise(
        id = "u77_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他在 睡觉， 别 去 打扰 他。",
        targetPinyin = "Tāzài shuìjiào, bié qù dǎrǎo tā.",
        targetTranslation = "Dia sedang tidur, jangan ganggu dia.",
        correctAnswer = "Dia sedang tidur, jangan ganggu dia.",
        illustrationRes = 0,
        audioToSpeak = "他在睡觉，别去打扰他。",
        options = listOf(
            "Dia sedang tidur, jangan ganggu dia.",
            "Saya hanya bercanda.",
            "Saya paling tidak suka cuaca hujan.",
            "Saya suka makan roti kukus."
        )
    ),

    Exercise(
        id = "u77_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya paling tidak suka cuaca hujan.",
        targetHanzi = "我 最 讨厌 下雨 的 天气。",
        targetPinyin = "Wǒ zuì tǎoyàn xiàyǔ de tiānqì.",
        wordChips = listOf("我:Wǒ", "天气。:tiānqì.", "最:zuì", "下雨:xiàyǔ", "的:de", "讨厌:tǎoyàn"),
        correctAnswer = "我,最,讨厌,下雨,的,天气。",
        illustrationRes = 0,
        audioToSpeak = "我最讨厌下雨的天气。"
    ),

    Exercise(
        id = "u77_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang tidur, jangan ganggu dia.",
        targetHanzi = "他在 睡觉， 别 去 打扰 他。",
        targetPinyin = "Tāzài shuìjiào, bié qù dǎrǎo tā.",
        wordChips = listOf("睡觉，:shuìjiào,", "他在:Tāzài", "别:bié", "他。:tā.", "打扰:dǎrǎo", "去:qù"),
        correctAnswer = "他在,睡觉，,别,去,打扰,他。",
        audioToSpeak = "他在睡觉，别去打扰他。"
    )
)
