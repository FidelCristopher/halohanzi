package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab189Stage6Part1Exercises = listOf(
    Exercise(
        id = "u189_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "少看手机可以保护视力",
        targetPinyin = "Shǎo kàn shǒujī kěyǐ bǎohù shìlì",
        targetTranslation = "Kurangi melihat ponsel bisa melindungi penglihatan.",
        dialogueSpeakerText = "他从中学开始就近视了",
        dialogueSpeakerPinyin = "Tā cóng zhōngxué kāishǐ jiù jìnshì le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("手机:shǒujī", "少:Shǎo", "可以:kěyǐ", "视力:shìlì", "保护:bǎohù", "看:kàn"),
        correctAnswer = "少,看,手机,可以,保护,视力",
        audioToSpeak = "少看手机可以保护视力"
    ),
    Exercise(
        id = "u189_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他从中学开始就近视了",
        targetPinyin = "Tā cóng zhōngxué kāishǐ jiù jìnshì le",
        targetTranslation = "Dia sudah rabun jauh sejak SMP.",
        dialogueSpeakerText = "少看手机可以保护视力",
        dialogueSpeakerPinyin = "Shǎo kàn shǒujī kěyǐ bǎohù shìlì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "近视:jìnshì", "中学:zhōngxué", "从:cóng", "就:jiù", "他:Tā", "开始:kāishǐ"),
        correctAnswer = "他,从,中学,开始,就,近视,了",
        audioToSpeak = "他从中学开始就近视了"
    ),
    Exercise(
        id = "u189_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "少看手机可以保护视力",
        targetPinyin = "Shǎo kàn shǒujī kěyǐ bǎohù shìlì",
        targetTranslation = "Kurangi melihat ponsel bisa melindungi penglihatan.",
        sentenceWithBlank = "____ 看 手机 可以 保护 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("少:Shǎo", "视力:shìlì", "手机:shǒujī", "可以:kěyǐ"),
        correctAnswer = "少,视力",
        audioToSpeak = "少看手机可以保护视力"
    ),
    Exercise(
        id = "u189_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他从中学开始就近视了",
        targetPinyin = "Tā cóng zhōngxué kāishǐ jiù jìnshì le",
        targetTranslation = "Dia sudah rabun jauh sejak SMP.",
        sentenceWithBlank = "____ 从 中学 开始 就 近视 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了:le", "近视:jìnshì", "中学:zhōngxué"),
        correctAnswer = "他,了",
        audioToSpeak = "他从中学开始就近视了"
    ),
    Exercise(
        id = "u189_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视力",
        targetPinyin = "shìlì",
        targetTranslation = "daya penglihatan",
        correctAnswer = "daya penglihatan",
        audioToSpeak = "视力",
        pictureOptions = listOf(
            PictureOption("u189_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u189_s6_p1_opt1_1", "daya penglihatan", "", R.drawable.art_sport_running, true),
            PictureOption("u189_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u189_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u189_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近视",
        targetPinyin = "jìnshì",
        targetTranslation = "rabun jauh / minus",
        correctAnswer = "rabun jauh / minus",
        audioToSpeak = "近视",
        pictureOptions = listOf(
            PictureOption("u189_s6_p1_opt2_1", "rabun jauh / minus", "", R.drawable.art_med_headache, true),
            PictureOption("u189_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u189_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u189_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u189_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肝",
        targetPinyin = "gān",
        targetTranslation = "hati (organ tubuh)",
        correctAnswer = "hati (organ tubuh)",
        audioToSpeak = "肝",
        pictureOptions = listOf(
            PictureOption("u189_s6_p1_q3_pc1_opt2", "hati (organ tubuh)", "", R.drawable.art_med_healthy, true),
            PictureOption("u189_s6_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u189_s6_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u189_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u189_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s6_p1_m3_1", "视力", "shìlì", "daya penglihatan"),
            MatchPairItem("u189_s6_p1_m3_2", "近视", "jìnshì", "rabun jauh / minus"),
            MatchPairItem("u189_s6_p1_m3_3", "肝", "gān", "hati (organ tubuh)")
        )
    ),

    Exercise(
        id = "u189_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daya penglihatan",
        sentenceWithBlank = "视力 (________)",
        targetHanzi = "视力",
        targetPinyin = "shìlì",
        correctAnswer = "shili",
        keyboardKeys = listOf("s", "h", "i", "l", "a", "e", "o", "u", "n", "g", "t", "m"),
        audioToSpeak = "视力"
    ),

    Exercise(
        id = "u189_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rabun jauh / minus",
        sentenceWithBlank = "近视 (________)",
        targetHanzi = "近视",
        targetPinyin = "jìnshì",
        correctAnswer = "jinshi",
        keyboardKeys = listOf("j", "i", "n", "s", "h", "a", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "近视"
    ),

    Exercise(
        id = "u189_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "少 看 手机 可以 保护 视力",
        targetPinyin = "Shǎo kàn shǒujī kěyǐ bǎohù shìlì",
        targetTranslation = "Kurangi melihat ponsel bisa melindungi penglihatan.",
        correctAnswer = "Kurangi melihat ponsel bisa melindungi penglihatan.",
        audioToSpeak = "少看手机可以保护视力",
        options = listOf(
            "Kurangi melihat ponsel bisa melindungi penglihatan.",
            "Kepala sekolah besok akan menemui tamu yang berkunjung.",
            "Perusahaan ini menguasai pangsa pasar yang sangat besar.",
            "Tumbuhan ini sangat langka di alam liar."
        )
    ),

    Exercise(
        id = "u189_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 从 中学 开始 就 近视 了",
        targetPinyin = "Tā cóng zhōngxué kāishǐ jiù jìnshì le",
        targetTranslation = "Dia sudah rabun jauh sejak SMP.",
        correctAnswer = "Dia sudah rabun jauh sejak SMP.",
        illustrationRes = 0,
        audioToSpeak = "他从中学开始就近视了",
        options = listOf(
            "Dia sudah rabun jauh sejak SMP.",
            "Kurangi melihat ponsel bisa melindungi penglihatan.",
            "Sering begadang sangat tidak baik untuk organ hati.",
            "Memeriksa daya penglihatan secara rutin sangat penting."
        )
    ),

    Exercise(
        id = "u189_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kurangi melihat ponsel bisa melindungi penglihatan.",
        targetHanzi = "少 看 手机 可以 保护 视力",
        targetPinyin = "Shǎo kàn shǒujī kěyǐ bǎohù shìlì",
        wordChips = listOf("手机:shǒujī", "少:Shǎo", "可以:kěyǐ", "视力:shìlì", "保护:bǎohù", "看:kàn"),
        correctAnswer = "少,看,手机,可以,保护,视力",
        illustrationRes = 0,
        audioToSpeak = "少看手机可以保护视力"
    ),

    Exercise(
        id = "u189_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sudah rabun jauh sejak SMP.",
        targetHanzi = "他 从 中学 开始 就 近视 了",
        targetPinyin = "Tā cóng zhōngxué kāishǐ jiù jìnshì le",
        wordChips = listOf("了:le", "近视:jìnshì", "中学:zhōngxué", "从:cóng", "就:jiù", "他:Tā", "开始:kāishǐ"),
        correctAnswer = "他,从,中学,开始,就,近视,了",
        audioToSpeak = "他从中学开始就近视了"
    )
)

val bab189Stage6Part2Exercises = listOf(
    Exercise(
        id = "u189_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近视",
        targetPinyin = "jìnshì",
        targetTranslation = "rabun jauh / minus",
        correctAnswer = "rabun jauh / minus",
        audioToSpeak = "近视",
        pictureOptions = listOf(
            PictureOption("u189_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u189_s6_p2_opt1_1", "rabun jauh / minus", "", R.drawable.art_med_headache, true),
            PictureOption("u189_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u189_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u189_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肝",
        targetPinyin = "gān",
        targetTranslation = "hati (organ tubuh)",
        correctAnswer = "hati (organ tubuh)",
        audioToSpeak = "肝",
        pictureOptions = listOf(
            PictureOption("u189_s6_p2_opt2_1", "hati (organ tubuh)", "", R.drawable.art_med_healthy, true),
            PictureOption("u189_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u189_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u189_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u189_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视力",
        targetPinyin = "shìlì",
        targetTranslation = "daya penglihatan",
        correctAnswer = "daya penglihatan",
        audioToSpeak = "视力",
        pictureOptions = listOf(
            PictureOption("u189_s6_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u189_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u189_s6_p2_q3_pc1_opt3", "daya penglihatan", "", R.drawable.art_sport_running, true),
            PictureOption("u189_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u189_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s6_p2_m3_1", "视力", "shìlì", "daya penglihatan"),
            MatchPairItem("u189_s6_p2_m3_2", "近视", "jìnshì", "rabun jauh / minus"),
            MatchPairItem("u189_s6_p2_m3_3", "肝", "gān", "hati (organ tubuh)")
        )
    ),

    Exercise(
        id = "u189_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rabun jauh / minus",
        sentenceWithBlank = "近视 (________)",
        targetHanzi = "近视",
        targetPinyin = "jìnshì",
        correctAnswer = "jinshi",
        keyboardKeys = listOf("j", "i", "n", "s", "h", "a", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "近视"
    ),

    Exercise(
        id = "u189_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hati (organ tubuh)",
        sentenceWithBlank = "肝 (________)",
        targetHanzi = "肝",
        targetPinyin = "gān",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "肝"
    ),

    Exercise(
        id = "u189_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经常 熬夜 对 肝 非常 不 好",
        targetPinyin = "Jīngcháng áoyè duì gān fēicháng bù hǎo",
        targetTranslation = "Sering begadang sangat tidak baik untuk organ hati.",
        correctAnswer = "Sering begadang sangat tidak baik untuk organ hati.",
        audioToSpeak = "经常熬夜对肝非常不好",
        options = listOf(
            "Sering begadang sangat tidak baik untuk organ hati.",
            "Perusahaan ini menguasai pangsa pasar yang sangat besar.",
            "Tumbuhan ini sangat langka di alam liar.",
            "Jangan menekan dirimu sendiri terlalu keras."
        )
    ),

    Exercise(
        id = "u189_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "定期 检查 视力 很 重要",
        targetPinyin = "Dìngqī jiǎnchá shìlì hěn zhòngyào",
        targetTranslation = "Memeriksa daya penglihatan secara rutin sangat penting.",
        correctAnswer = "Memeriksa daya penglihatan secara rutin sangat penting.",
        illustrationRes = 0,
        audioToSpeak = "定期检查视力很重要",
        options = listOf(
            "Memeriksa daya penglihatan secara rutin sangat penting.",
            "Dia sudah rabun jauh sejak SMP.",
            "Sering begadang sangat tidak baik untuk organ hati.",
            "Masakan ini diberi terlalu banyak cabai."
        )
    ),

    Exercise(
        id = "u189_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sering begadang sangat tidak baik untuk organ hati.",
        targetHanzi = "经常 熬夜 对 肝 非常 不 好",
        targetPinyin = "Jīngcháng áoyè duì gān fēicháng bù hǎo",
        wordChips = listOf("不:bù", "非常:fēicháng", "经常:Jīngcháng", "好:hǎo", "肝:gān", "熬夜:áoyè", "对:duì"),
        correctAnswer = "经常,熬夜,对,肝,非常,不,好",
        illustrationRes = 0,
        audioToSpeak = "经常熬夜对肝非常不好"
    ),

    Exercise(
        id = "u189_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memeriksa daya penglihatan secara rutin sangat penting.",
        targetHanzi = "定期 检查 视力 很 重要",
        targetPinyin = "Dìngqī jiǎnchá shìlì hěn zhòngyào",
        wordChips = listOf("很:hěn", "定期:Dìngqī", "视力:shìlì", "重要:zhòngyào", "检查:jiǎnchá"),
        correctAnswer = "定期,检查,视力,很,重要",
        audioToSpeak = "定期检查视力很重要"
    )
)
