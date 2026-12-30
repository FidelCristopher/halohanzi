package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage1Part1Exercises = listOf(
    Exercise(
        id = "u184_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部电影好评很多。",
        targetPinyin = "Zhè bù diànyǐng hǎopíng hěnduō.",
        targetTranslation = "Film ini mendapat banyak ulasan positif.",
        dialogueSpeakerText = "大家对他评价高。",
        dialogueSpeakerPinyin = "Dàjiā duì tā píngjià gāo.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "部:bù", "好评:hǎopíng", "电影:diànyǐng", "很多。:hěnduō."),
        correctAnswer = "这,部,电影,好评,很多。",
        audioToSpeak = "这部电影好评很多。"
    ),
    Exercise(
        id = "u184_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家对他评价高。",
        targetPinyin = "Dàjiā duì tā píngjià gāo.",
        targetTranslation = "Penilaian semua orang terhadapnya tinggi.",
        dialogueSpeakerText = "这部电影好评很多。",
        dialogueSpeakerPinyin = "Zhè bù diànyǐng hǎopíng hěnduō.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:tā", "高。:gāo.", "大家:Dàjiā", "对:duì", "评价:píngjià"),
        correctAnswer = "大家,对,他,评价,高。",
        audioToSpeak = "大家对他评价高。"
    ),
    Exercise(
        id = "u184_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部电影好评很多。",
        targetPinyin = "Zhè bù diànyǐng hǎopíng hěnduō.",
        targetTranslation = "Film ini mendapat banyak ulasan positif.",
        sentenceWithBlank = "____ 部 电影 好评 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "很多。:hěnduō.", "部:bù", "好评:hǎopíng"),
        correctAnswer = "这,很多。",
        audioToSpeak = "这部电影好评很多。"
    ),
    Exercise(
        id = "u184_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家对他评价高。",
        targetPinyin = "Dàjiā duì tā píngjià gāo.",
        targetTranslation = "Penilaian semua orang terhadapnya tinggi.",
        sentenceWithBlank = "____ 对 他 评价 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "高。:gāo.", "他:tā", "对:duì"),
        correctAnswer = "大家,高。",
        audioToSpeak = "大家对他评价高。"
    ),
    Exercise(
        id = "u184_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评",
        targetPinyin = "píng",
        targetTranslation = "menilai, mengevaluasi",
        correctAnswer = "menilai, mengevaluasi",
        audioToSpeak = "评",
        pictureOptions = listOf(
            PictureOption("u184_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s1_p1_opt1_1", "menilai, mengevaluasi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u184_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u184_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评价",
        targetPinyin = "píngjià",
        targetTranslation = "menilai; penilaian, ulasan",
        correctAnswer = "menilai; penilaian, ulasan",
        audioToSpeak = "评价",
        pictureOptions = listOf(
            PictureOption("u184_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u184_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u184_s1_p1_opt2_1", "menilai; penilaian, ulasan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u184_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u184_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好评",
        targetPinyin = "hǎopíng",
        targetTranslation = "ulasan positif, pujian",
        correctAnswer = "ulasan positif, pujian",
        audioToSpeak = "好评",
        pictureOptions = listOf(
            PictureOption("u184_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u184_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s1_p1_q3_pc1_opt2", "ulasan positif, pujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u184_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u184_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s1_p1_m3_1", "评", "píng", "menilai, mengevaluasi"),
            MatchPairItem("u184_s1_p1_m3_2", "评价", "píngjià", "menilai; penilaian, ulasan"),
            MatchPairItem("u184_s1_p1_m3_3", "好评", "hǎopíng", "ulasan positif, pujian")
        )
    ),

    Exercise(
        id = "u184_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menilai, mengevaluasi",
        sentenceWithBlank = "评 (________)",
        targetHanzi = "评",
        targetPinyin = "píng",
        correctAnswer = "ping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "评"
    ),

    Exercise(
        id = "u184_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menilai; penilaian, ulasan",
        sentenceWithBlank = "评价 (________)",
        targetHanzi = "评价",
        targetPinyin = "píngjià",
        correctAnswer = "pingjia",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "评价"
    ),

    Exercise(
        id = "u184_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 电影 好评 很多。",
        targetPinyin = "Zhè bù diànyǐng hǎopíng hěnduō.",
        targetTranslation = "Film ini mendapat banyak ulasan positif.",
        correctAnswer = "Film ini mendapat banyak ulasan positif.",
        audioToSpeak = "这部电影好评很多。",
        options = listOf(
            "Film ini mendapat banyak ulasan positif.",
            "Saya setuju dengan pendapatmu.",
            "Buku ini sangat bernilai.",
            "Kita ganti sudut pandang dalam melihat masalah."
        )
    ),

    Exercise(
        id = "u184_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 对 他 评价 高。",
        targetPinyin = "Dàjiā duì tā píngjià gāo.",
        targetTranslation = "Penilaian semua orang terhadapnya tinggi.",
        correctAnswer = "Penilaian semua orang terhadapnya tinggi.",
        illustrationRes = 0,
        audioToSpeak = "大家对他评价高。",
        options = listOf(
            "Penilaian semua orang terhadapnya tinggi.",
            "Kita ganti sudut pandang dalam melihat masalah.",
            "Sudut pandang ini sangat masuk akal.",
            "Saya memberi jempol untukmu."
        )
    ),

    Exercise(
        id = "u184_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini mendapat banyak ulasan positif.",
        targetHanzi = "这 部 电影 好评 很多。",
        targetPinyin = "Zhè bù diànyǐng hǎopíng hěnduō.",
        wordChips = listOf("这:Zhè", "部:bù", "好评:hǎopíng", "电影:diànyǐng", "很多。:hěnduō."),
        correctAnswer = "这,部,电影,好评,很多。",
        illustrationRes = 0,
        audioToSpeak = "这部电影好评很多。"
    ),

    Exercise(
        id = "u184_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penilaian semua orang terhadapnya tinggi.",
        targetHanzi = "大家 对 他 评价 高。",
        targetPinyin = "Dàjiā duì tā píngjià gāo.",
        wordChips = listOf("他:tā", "高。:gāo.", "大家:Dàjiā", "对:duì", "评价:píngjià"),
        correctAnswer = "大家,对,他,评价,高。",
        audioToSpeak = "大家对他评价高。"
    )
)

val bab184Stage1Part2Exercises = listOf(
    Exercise(
        id = "u184_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评价",
        targetPinyin = "píngjià",
        targetTranslation = "menilai; penilaian, ulasan",
        correctAnswer = "menilai; penilaian, ulasan",
        audioToSpeak = "评价",
        pictureOptions = listOf(
            PictureOption("u184_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u184_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u184_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u184_s1_p2_opt1_1", "menilai; penilaian, ulasan", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u184_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好评",
        targetPinyin = "hǎopíng",
        targetTranslation = "ulasan positif, pujian",
        correctAnswer = "ulasan positif, pujian",
        audioToSpeak = "好评",
        pictureOptions = listOf(
            PictureOption("u184_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u184_s1_p2_opt2_1", "ulasan positif, pujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u184_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u184_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评",
        targetPinyin = "píng",
        targetTranslation = "menilai, mengevaluasi",
        correctAnswer = "menilai, mengevaluasi",
        audioToSpeak = "评",
        pictureOptions = listOf(
            PictureOption("u184_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s1_p2_q3_pc1_opt1", "menilai, mengevaluasi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u184_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u184_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s1_p2_m3_1", "评", "píng", "menilai, mengevaluasi"),
            MatchPairItem("u184_s1_p2_m3_2", "评价", "píngjià", "menilai; penilaian, ulasan"),
            MatchPairItem("u184_s1_p2_m3_3", "好评", "hǎopíng", "ulasan positif, pujian")
        )
    ),

    Exercise(
        id = "u184_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menilai; penilaian, ulasan",
        sentenceWithBlank = "评价 (________)",
        targetHanzi = "评价",
        targetPinyin = "píngjià",
        correctAnswer = "pingjia",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "评价"
    ),

    Exercise(
        id = "u184_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ulasan positif, pujian",
        sentenceWithBlank = "好评 (________)",
        targetHanzi = "好评",
        targetPinyin = "hǎopíng",
        correctAnswer = "haoping",
        keyboardKeys = listOf("h", "a", "o", "p", "i", "n", "g", "e", "u", "s", "t", "l"),
        audioToSpeak = "好评"
    ),

    Exercise(
        id = "u184_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 评 一下 这幅 画。",
        targetPinyin = "Qǐng dàjiā píng yíxià zhèfú huà.",
        targetTranslation = "Silakan semuanya menilai lukisan ini.",
        correctAnswer = "Silakan semuanya menilai lukisan ini.",
        audioToSpeak = "请大家评一下这幅画。",
        options = listOf(
            "Silakan semuanya menilai lukisan ini.",
            "Buku ini sangat bernilai.",
            "Kita ganti sudut pandang dalam melihat masalah.",
            "Sudut pandang ini sangat masuk akal."
        )
    ),

    Exercise(
        id = "u184_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 饭馆 收到 很多 好评。",
        targetPinyin = "Zhè jiā fànguǎn shōudào hěnduō hǎopíng.",
        targetTranslation = "Restoran ini menerima banyak ulasan positif.",
        correctAnswer = "Restoran ini menerima banyak ulasan positif.",
        illustrationRes = 0,
        audioToSpeak = "这家饭馆收到很多好评。",
        options = listOf(
            "Restoran ini menerima banyak ulasan positif.",
            "Sudut pandang ini sangat masuk akal.",
            "Saya memberi jempol untukmu.",
            "Manajer menyetujui rencana tersebut."
        )
    ),

    Exercise(
        id = "u184_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan semuanya menilai lukisan ini.",
        targetHanzi = "请 大家 评 一下 这幅 画。",
        targetPinyin = "Qǐng dàjiā píng yíxià zhèfú huà.",
        wordChips = listOf("画。:huà.", "大家:dàjiā", "评:píng", "请:Qǐng", "这幅:zhèfú", "一下:yíxià"),
        correctAnswer = "请,大家,评,一下,这幅,画。",
        illustrationRes = 0,
        audioToSpeak = "请大家评一下这幅画。"
    ),

    Exercise(
        id = "u184_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Restoran ini menerima banyak ulasan positif.",
        targetHanzi = "这 家 饭馆 收到 很多 好评。",
        targetPinyin = "Zhè jiā fànguǎn shōudào hěnduō hǎopíng.",
        wordChips = listOf("好评。:hǎopíng.", "很多:hěnduō", "家:jiā", "收到:shōudào", "饭馆:fànguǎn", "这:Zhè"),
        correctAnswer = "这,家,饭馆,收到,很多,好评。",
        audioToSpeak = "这家饭馆收到很多好评。"
    )
)
