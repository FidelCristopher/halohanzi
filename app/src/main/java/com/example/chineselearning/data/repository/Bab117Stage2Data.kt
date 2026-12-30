package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab117Stage2Part1Exercises = listOf(
    Exercise(
        id = "u117_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很喜欢吃火锅。",
        targetPinyin = "Wǒ hěn xǐhuan chī huǒguō.",
        targetTranslation = "Saya sangat suka makan hotpot.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "很:hěn", "我:Wǒ", "火锅。:huǒguō.", "吃:chī"),
        correctAnswer = "我,很,喜欢,吃,火锅。",
        audioToSpeak = "我很喜欢吃火锅。"
    ),
    Exercise(
        id = "u117_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这口锅很大。",
        targetPinyin = "Zhè kǒu guō hěn dà.",
        targetTranslation = "Panci ini sangat besar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "大。:dà.", "锅:guō", "很:hěn", "口:kǒu"),
        correctAnswer = "这,口,锅,很,大。",
        audioToSpeak = "这口锅很大。"
    ),
    Exercise(
        id = "u117_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很喜欢吃火锅。",
        targetPinyin = "Wǒ hěn xǐhuan chī huǒguō.",
        targetTranslation = "Saya sangat suka makan hotpot.",
        sentenceWithBlank = "____ 很 喜欢 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "火锅。:huǒguō.", "喜欢:xǐhuan", "很:hěn"),
        correctAnswer = "我,火锅。",
        audioToSpeak = "我很喜欢吃火锅。"
    ),
    Exercise(
        id = "u117_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这口锅很大。",
        targetPinyin = "Zhè kǒu guō hěn dà.",
        targetTranslation = "Panci ini sangat besar.",
        sentenceWithBlank = "____ 口 锅 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "大。:dà.", "锅:guō", "很:hěn"),
        correctAnswer = "这,大。",
        audioToSpeak = "这口锅很大。"
    ),
    Exercise(
        id = "u117_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锅",
        targetPinyin = "guō",
        targetTranslation = "Panci / wajan",
        correctAnswer = "Panci / wajan",
        audioToSpeak = "锅",
        pictureOptions = listOf(
            PictureOption("u117_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u117_s2_p1_opt1_1", "Panci / wajan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u117_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u117_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u117_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火锅",
        targetPinyin = "huǒguō",
        targetTranslation = "Hotpot",
        correctAnswer = "Hotpot",
        audioToSpeak = "火锅",
        pictureOptions = listOf(
            PictureOption("u117_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u117_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u117_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u117_s2_p1_opt2_1", "Hotpot", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u117_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盆",
        targetPinyin = "pén",
        targetTranslation = "Baskom",
        correctAnswer = "Baskom",
        audioToSpeak = "盆",
        pictureOptions = listOf(
            PictureOption("u117_s2_p1_q3_pc1_opt1", "Baskom", "", R.drawable.art_digi_camera, true),
            PictureOption("u117_s2_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u117_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u117_s2_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u117_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s2_p1_m3_1", "锅", "guō", "Panci / wajan"),
            MatchPairItem("u117_s2_p1_m3_2", "火锅", "huǒguō", "Hotpot"),
            MatchPairItem("u117_s2_p1_m3_3", "盆", "pén", "Baskom")
        )
    ),

    Exercise(
        id = "u117_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Panci / wajan",
        sentenceWithBlank = "锅 (________)",
        targetHanzi = "锅",
        targetPinyin = "guō",
        correctAnswer = "guo",
        keyboardKeys = listOf("g", "u", "o", "a", "e", "i", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "锅"
    ),

    Exercise(
        id = "u117_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hotpot",
        sentenceWithBlank = "火锅 (________)",
        targetHanzi = "火锅",
        targetPinyin = "huǒguō",
        correctAnswer = "huoguo",
        keyboardKeys = listOf("h", "u", "o", "g", "a", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "火锅"
    ),

    Exercise(
        id = "u117_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 吃 火锅。",
        targetPinyin = "Wǒ hěn xǐhuan chī huǒguō.",
        targetTranslation = "Saya sangat suka makan hotpot.",
        correctAnswer = "Saya sangat suka makan hotpot.",
        audioToSpeak = "我很喜欢吃火锅。",
        options = listOf(
            "Saya sangat suka makan hotpot.",
            "Makan hotpot bersama teman saat musim dingin sungguh menyenangkan.",
            "Dia mencuci banyak buah menggunakan baskom.",
            "Di rumah ada banyak peralatan listrik."
        )
    ),

    Exercise(
        id = "u117_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 口 锅 很 大。",
        targetPinyin = "Zhè kǒu guō hěn dà.",
        targetTranslation = "Panci ini sangat besar.",
        correctAnswer = "Panci ini sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "这口锅很大。",
        options = listOf(
            "Panci ini sangat besar.",
            "Nenek sedang menonton berita di TV.",
            "Toko ini menjual berbagai merek peralatan rumah tangga.",
            "Selamat menyaksikan acara ini nanti malam."
        )
    ),

    Exercise(
        id = "u117_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat suka makan hotpot.",
        targetHanzi = "我 很 喜欢 吃 火锅。",
        targetPinyin = "Wǒ hěn xǐhuan chī huǒguō.",
        wordChips = listOf("喜欢:xǐhuan", "很:hěn", "我:Wǒ", "火锅。:huǒguō.", "吃:chī"),
        correctAnswer = "我,很,喜欢,吃,火锅。",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢吃火锅。"
    ),

    Exercise(
        id = "u117_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panci ini sangat besar.",
        targetHanzi = "这 口 锅 很 大。",
        targetPinyin = "Zhè kǒu guō hěn dà.",
        wordChips = listOf("这:Zhè", "大。:dà.", "锅:guō", "很:hěn", "口:kǒu"),
        correctAnswer = "这,口,锅,很,大。",
        audioToSpeak = "这口锅很大。"
    )
)

val bab117Stage2Part2Exercises = listOf(
    Exercise(
        id = "u117_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火锅",
        targetPinyin = "huǒguō",
        targetTranslation = "Hotpot",
        correctAnswer = "Hotpot",
        audioToSpeak = "火锅",
        pictureOptions = listOf(
            PictureOption("u117_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u117_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u117_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u117_s2_p2_opt1_1", "Hotpot", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u117_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盆",
        targetPinyin = "pén",
        targetTranslation = "Baskom",
        correctAnswer = "Baskom",
        audioToSpeak = "盆",
        pictureOptions = listOf(
            PictureOption("u117_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u117_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u117_s2_p2_opt2_1", "Baskom", "", R.drawable.art_digi_camera, true),
            PictureOption("u117_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u117_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锅",
        targetPinyin = "guō",
        targetTranslation = "Panci / wajan",
        correctAnswer = "Panci / wajan",
        audioToSpeak = "锅",
        pictureOptions = listOf(
            PictureOption("u117_s2_p2_q3_pc1_opt2", "Panci / wajan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u117_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u117_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u117_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u117_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s2_p2_m3_1", "锅", "guō", "Panci / wajan"),
            MatchPairItem("u117_s2_p2_m3_2", "火锅", "huǒguō", "Hotpot"),
            MatchPairItem("u117_s2_p2_m3_3", "盆", "pén", "Baskom")
        )
    ),

    Exercise(
        id = "u117_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hotpot",
        sentenceWithBlank = "火锅 (________)",
        targetHanzi = "火锅",
        targetPinyin = "huǒguō",
        correctAnswer = "huoguo",
        keyboardKeys = listOf("h", "u", "o", "g", "a", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "火锅"
    ),

    Exercise(
        id = "u117_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Baskom",
        sentenceWithBlank = "盆 (________)",
        targetHanzi = "盆",
        targetPinyin = "pén",
        correctAnswer = "pen",
        keyboardKeys = listOf("p", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "盆"
    ),

    Exercise(
        id = "u117_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 和 朋友 吃 火锅 真开心。",
        targetPinyin = "Dōngtiān hé péngyou chī huǒguō zhēnkāixīn.",
        targetTranslation = "Makan hotpot bersama teman saat musim dingin sungguh menyenangkan.",
        correctAnswer = "Makan hotpot bersama teman saat musim dingin sungguh menyenangkan.",
        audioToSpeak = "冬天和朋友吃火锅真开心。",
        options = listOf(
            "Makan hotpot bersama teman saat musim dingin sungguh menyenangkan.",
            "Dia mencuci banyak buah menggunakan baskom.",
            "Di rumah ada banyak peralatan listrik.",
            "Nenek sedang menonton berita di TV."
        )
    ),

    Exercise(
        id = "u117_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 用 盆 洗了 很多 水果。",
        targetPinyin = "Tā yòng pén xǐle hěnduō shuǐguǒ.",
        targetTranslation = "Dia mencuci banyak buah menggunakan baskom.",
        correctAnswer = "Dia mencuci banyak buah menggunakan baskom.",
        illustrationRes = 0,
        audioToSpeak = "她用盆洗了很多水果。",
        options = listOf(
            "Dia mencuci banyak buah menggunakan baskom.",
            "Toko ini menjual berbagai merek peralatan rumah tangga.",
            "Selamat menyaksikan acara ini nanti malam.",
            "Baju semuanya ada di dalam lemari."
        )
    ),

    Exercise(
        id = "u117_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan hotpot bersama teman saat musim dingin sungguh menyenangkan.",
        targetHanzi = "冬天 和 朋友 吃 火锅 真开心。",
        targetPinyin = "Dōngtiān hé péngyou chī huǒguō zhēnkāixīn.",
        wordChips = listOf("和:hé", "冬天:Dōngtiān", "吃:chī", "真开心。:zhēnkāixīn.", "火锅:huǒguō", "朋友:péngyou"),
        correctAnswer = "冬天,和,朋友,吃,火锅,真开心。",
        illustrationRes = 0,
        audioToSpeak = "冬天和朋友吃火锅真开心。"
    ),

    Exercise(
        id = "u117_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mencuci banyak buah menggunakan baskom.",
        targetHanzi = "她 用 盆 洗了 很多 水果。",
        targetPinyin = "Tā yòng pén xǐle hěnduō shuǐguǒ.",
        wordChips = listOf("水果。:shuǐguǒ.", "用:yòng", "很多:hěnduō", "她:Tā", "盆:pén", "洗了:xǐle"),
        correctAnswer = "她,用,盆,洗了,很多,水果。",
        audioToSpeak = "她用盆洗了很多水果。"
    )
)
