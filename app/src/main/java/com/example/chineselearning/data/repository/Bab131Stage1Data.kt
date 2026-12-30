package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab131Stage1Part1Exercises = listOf(
    Exercise(
        id = "u131_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天她的情绪不错。",
        targetPinyin = "Jīntiān tāde qíngxù búcuò.",
        targetTranslation = "Suasana hatinya hari ini cukup baik.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不错。:búcuò.", "情绪:qíngxù", "今天:Jīntiān", "她的:tāde"),
        correctAnswer = "今天,她的,情绪,不错。",
        audioToSpeak = "今天她的情绪不错。"
    ),
    Exercise(
        id = "u131_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "心理健康很重要。",
        targetPinyin = "Xīnlǐ jiànkāng hěn zhòngyào.",
        targetTranslation = "Kesehatan mental sangat penting.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "重要。:zhòngyào.", "心理:Xīnlǐ", "健康:jiànkāng"),
        correctAnswer = "心理,健康,很,重要。",
        audioToSpeak = "心理健康很重要。"
    ),
    Exercise(
        id = "u131_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天她的情绪不错。",
        targetPinyin = "Jīntiān tāde qíngxù búcuò.",
        targetTranslation = "Suasana hatinya hari ini cukup baik.",
        sentenceWithBlank = "____ 她的 情绪 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "不错。:búcuò.", "情绪:qíngxù", "她的:tāde"),
        correctAnswer = "今天,不错。",
        audioToSpeak = "今天她的情绪不错。"
    ),
    Exercise(
        id = "u131_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "心理健康很重要。",
        targetPinyin = "Xīnlǐ jiànkāng hěn zhòngyào.",
        targetTranslation = "Kesehatan mental sangat penting.",
        sentenceWithBlank = "____ 健康 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("心理:Xīnlǐ", "重要。:zhòngyào.", "很:hěn", "健康:jiànkāng"),
        correctAnswer = "心理,重要。",
        audioToSpeak = "心理健康很重要。"
    ),
    Exercise(
        id = "u131_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心理",
        targetPinyin = "xīnlǐ",
        targetTranslation = "psikologi, mental",
        correctAnswer = "psikologi, mental",
        audioToSpeak = "心理",
        pictureOptions = listOf(
            PictureOption("u131_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u131_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u131_s1_p1_opt1_1", "psikologi, mental", "", R.drawable.art_med_healthy, true),
            PictureOption("u131_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u131_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情绪",
        targetPinyin = "qíngxù",
        targetTranslation = "suasana hati, emosi",
        correctAnswer = "suasana hati, emosi",
        audioToSpeak = "情绪",
        pictureOptions = listOf(
            PictureOption("u131_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u131_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u131_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u131_s1_p1_opt2_1", "suasana hati, emosi", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u131_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情感",
        targetPinyin = "qínggǎn",
        targetTranslation = "perasaan, emosi",
        correctAnswer = "perasaan, emosi",
        audioToSpeak = "情感",
        pictureOptions = listOf(
            PictureOption("u131_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u131_s1_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u131_s1_p1_q3_pc1_opt2", "perasaan, emosi", "", R.drawable.art_rel_care, true),
            PictureOption("u131_s1_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u131_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s1_p1_m3_1", "心理", "xīnlǐ", "psikologi, mental"),
            MatchPairItem("u131_s1_p1_m3_2", "情绪", "qíngxù", "suasana hati, emosi"),
            MatchPairItem("u131_s1_p1_m3_3", "情感", "qínggǎn", "perasaan, emosi")
        )
    ),

    Exercise(
        id = "u131_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "psikologi, mental",
        sentenceWithBlank = "心理 (________)",
        targetHanzi = "心理",
        targetPinyin = "xīnlǐ",
        correctAnswer = "xinli",
        keyboardKeys = listOf("x", "i", "n", "l", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "心理"
    ),

    Exercise(
        id = "u131_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana hati, emosi",
        sentenceWithBlank = "情绪 (________)",
        targetHanzi = "情绪",
        targetPinyin = "qíngxù",
        correctAnswer = "qingxu",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "情绪"
    ),

    Exercise(
        id = "u131_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 她的 情绪 不错。",
        targetPinyin = "Jīntiān tāde qíngxù búcuò.",
        targetTranslation = "Suasana hatinya hari ini cukup baik.",
        correctAnswer = "Suasana hatinya hari ini cukup baik.",
        audioToSpeak = "今天她的情绪不错。",
        options = listOf(
            "Suasana hatinya hari ini cukup baik.",
            "Malam hari sangat sunyi.",
            "Kamar ini sangat nyaman.",
            "Setelah mendengar musik, hati saya jauh lebih tenang."
        )
    ),

    Exercise(
        id = "u131_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "心理 健康 很 重要。",
        targetPinyin = "Xīnlǐ jiànkāng hěn zhòngyào.",
        targetTranslation = "Kesehatan mental sangat penting.",
        correctAnswer = "Kesehatan mental sangat penting.",
        illustrationRes = 0,
        audioToSpeak = "心理健康很重要。",
        options = listOf(
            "Kesehatan mental sangat penting.",
            "Setelah mendengar musik, hati saya jauh lebih tenang.",
            "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
            "Hari ini kamu tampak sangat bersemangat."
        )
    ),

    Exercise(
        id = "u131_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suasana hatinya hari ini cukup baik.",
        targetHanzi = "今天 她的 情绪 不错。",
        targetPinyin = "Jīntiān tāde qíngxù búcuò.",
        wordChips = listOf("不错。:búcuò.", "情绪:qíngxù", "今天:Jīntiān", "她的:tāde"),
        correctAnswer = "今天,她的,情绪,不错。",
        illustrationRes = 0,
        audioToSpeak = "今天她的情绪不错。"
    ),

    Exercise(
        id = "u131_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesehatan mental sangat penting.",
        targetHanzi = "心理 健康 很 重要。",
        targetPinyin = "Xīnlǐ jiànkāng hěn zhòngyào.",
        wordChips = listOf("很:hěn", "重要。:zhòngyào.", "心理:Xīnlǐ", "健康:jiànkāng"),
        correctAnswer = "心理,健康,很,重要。",
        audioToSpeak = "心理健康很重要。"
    )
)

val bab131Stage1Part2Exercises = listOf(
    Exercise(
        id = "u131_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情绪",
        targetPinyin = "qíngxù",
        targetTranslation = "suasana hati, emosi",
        correctAnswer = "suasana hati, emosi",
        audioToSpeak = "情绪",
        pictureOptions = listOf(
            PictureOption("u131_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u131_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u131_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u131_s1_p2_opt1_1", "suasana hati, emosi", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u131_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情感",
        targetPinyin = "qínggǎn",
        targetTranslation = "perasaan, emosi",
        correctAnswer = "perasaan, emosi",
        audioToSpeak = "情感",
        pictureOptions = listOf(
            PictureOption("u131_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u131_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u131_s1_p2_opt2_1", "perasaan, emosi", "", R.drawable.art_rel_care, true),
            PictureOption("u131_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u131_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心理",
        targetPinyin = "xīnlǐ",
        targetTranslation = "psikologi, mental",
        correctAnswer = "psikologi, mental",
        audioToSpeak = "心理",
        pictureOptions = listOf(
            PictureOption("u131_s1_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u131_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u131_s1_p2_q3_pc1_opt1", "psikologi, mental", "", R.drawable.art_med_healthy, true),
            PictureOption("u131_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u131_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s1_p2_m3_1", "心理", "xīnlǐ", "psikologi, mental"),
            MatchPairItem("u131_s1_p2_m3_2", "情绪", "qíngxù", "suasana hati, emosi"),
            MatchPairItem("u131_s1_p2_m3_3", "情感", "qínggǎn", "perasaan, emosi")
        )
    ),

    Exercise(
        id = "u131_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana hati, emosi",
        sentenceWithBlank = "情绪 (________)",
        targetHanzi = "情绪",
        targetPinyin = "qíngxù",
        correctAnswer = "qingxu",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "情绪"
    ),

    Exercise(
        id = "u131_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perasaan, emosi",
        sentenceWithBlank = "情感 (________)",
        targetHanzi = "情感",
        targetPinyin = "qínggǎn",
        correctAnswer = "qinggan",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "情感"
    ),

    Exercise(
        id = "u131_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听音乐 可以 帮助 调节 坏 情绪。",
        targetPinyin = "Tīngyīnyuè kěyǐ bāngzhù tiáojié huài qíngxù.",
        targetTranslation = "Mendengarkan musik bisa membantu mengatur emosi buruk.",
        correctAnswer = "Mendengarkan musik bisa membantu mengatur emosi buruk.",
        audioToSpeak = "听音乐可以帮助调节坏情绪。",
        options = listOf(
            "Mendengarkan musik bisa membantu mengatur emosi buruk.",
            "Kamar ini sangat nyaman.",
            "Setelah mendengar musik, hati saya jauh lebih tenang.",
            "Memakai sepatu nyaman baru tidak lelah saat berjalan."
        )
    ),

    Exercise(
        id = "u131_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这部 电影 表达 了很 深的 情感。",
        targetPinyin = "Zhèbù diànyǐng biǎodá lehěn shēnde qínggǎn.",
        targetTranslation = "Film ini menyampaikan perasaan yang sangat dalam.",
        correctAnswer = "Film ini menyampaikan perasaan yang sangat dalam.",
        illustrationRes = 0,
        audioToSpeak = "这部电影表达了很深的情感。",
        options = listOf(
            "Film ini menyampaikan perasaan yang sangat dalam.",
            "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
            "Hari ini kamu tampak sangat bersemangat.",
            "Persatuan adalah kekuatan."
        )
    ),

    Exercise(
        id = "u131_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengarkan musik bisa membantu mengatur emosi buruk.",
        targetHanzi = "听音乐 可以 帮助 调节 坏 情绪。",
        targetPinyin = "Tīngyīnyuè kěyǐ bāngzhù tiáojié huài qíngxù.",
        wordChips = listOf("情绪。:qíngxù.", "帮助:bāngzhù", "坏:huài", "调节:tiáojié", "听音乐:Tīngyīnyuè", "可以:kěyǐ"),
        correctAnswer = "听音乐,可以,帮助,调节,坏,情绪。",
        illustrationRes = 0,
        audioToSpeak = "听音乐可以帮助调节坏情绪。"
    ),

    Exercise(
        id = "u131_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film ini menyampaikan perasaan yang sangat dalam.",
        targetHanzi = "这部 电影 表达 了很 深的 情感。",
        targetPinyin = "Zhèbù diànyǐng biǎodá lehěn shēnde qínggǎn.",
        wordChips = listOf("电影:diànyǐng", "表达:biǎodá", "了很:lehěn", "这部:Zhèbù", "深的:shēnde", "情感。:qínggǎn."),
        correctAnswer = "这部,电影,表达,了很,深的,情感。",
        audioToSpeak = "这部电影表达了很深的情感。"
    )
)
