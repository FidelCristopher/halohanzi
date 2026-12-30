package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage4Part1Exercises = listOf(
    Exercise(
        id = "u158_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事令我高兴。",
        targetPinyin = "Zhè jiànshì lìng wǒ gāoxìng.",
        targetTranslation = "Hal ini membuat saya senang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("高兴。:gāoxìng.", "件事:jiànshì", "令:lìng", "这:Zhè", "我:wǒ"),
        correctAnswer = "这,件事,令,我,高兴。",
        audioToSpeak = "这件事令我高兴。"
    ),
    Exercise(
        id = "u158_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们准备很充分。",
        targetPinyin = "Wǒmen zhǔnbèi hěn chōngfèn.",
        targetTranslation = "Persiapan kami sangat matang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("准备:zhǔnbèi", "我们:Wǒmen", "充分。:chōngfèn.", "很:hěn"),
        correctAnswer = "我们,准备,很,充分。",
        audioToSpeak = "我们准备很充分。"
    ),
    Exercise(
        id = "u158_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事令我高兴。",
        targetPinyin = "Zhè jiànshì lìng wǒ gāoxìng.",
        targetTranslation = "Hal ini membuat saya senang.",
        sentenceWithBlank = "____ 件事 令 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "高兴。:gāoxìng.", "件事:jiànshì", "令:lìng"),
        correctAnswer = "这,高兴。",
        audioToSpeak = "这件事令我高兴。"
    ),
    Exercise(
        id = "u158_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们准备很充分。",
        targetPinyin = "Wǒmen zhǔnbèi hěn chōngfèn.",
        targetTranslation = "Persiapan kami sangat matang.",
        sentenceWithBlank = "____ 准备 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "充分。:chōngfèn.", "准备:zhǔnbèi", "很:hěn"),
        correctAnswer = "我们,充分。",
        audioToSpeak = "我们准备很充分。"
    ),
    Exercise(
        id = "u158_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "令",
        targetPinyin = "lìng",
        targetTranslation = "Memerintah / membuat",
        correctAnswer = "Memerintah / membuat",
        audioToSpeak = "令",
        pictureOptions = listOf(
            PictureOption("u158_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u158_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u158_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u158_s4_p1_opt1_1", "Memerintah / membuat", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u158_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才",
        targetPinyin = "cái",
        targetTranslation = "Bakat / talenta",
        correctAnswer = "Bakat / talenta",
        audioToSpeak = "才",
        pictureOptions = listOf(
            PictureOption("u158_s4_p1_opt2_1", "Bakat / talenta", "", R.drawable.art_edu_study, true),
            PictureOption("u158_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u158_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u158_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u158_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充分",
        targetPinyin = "chōngfèn",
        targetTranslation = "Memadai / penuh",
        correctAnswer = "Memadai / penuh",
        audioToSpeak = "充分",
        pictureOptions = listOf(
            PictureOption("u158_s4_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u158_s4_p1_q3_pc1_opt1", "Memadai / penuh", "", R.drawable.art_time_clock, true),
            PictureOption("u158_s4_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u158_s4_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u158_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s4_p1_m3_1", "令", "lìng", "Memerintah / membuat"),
            MatchPairItem("u158_s4_p1_m3_2", "才", "cái", "Bakat / talenta"),
            MatchPairItem("u158_s4_p1_m3_3", "充分", "chōngfèn", "Memadai / penuh")
        )
    ),

    Exercise(
        id = "u158_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memerintah / membuat",
        sentenceWithBlank = "令 (________)",
        targetHanzi = "令",
        targetPinyin = "lìng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "令"
    ),

    Exercise(
        id = "u158_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bakat / talenta",
        sentenceWithBlank = "才 (________)",
        targetHanzi = "才",
        targetPinyin = "cái",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "才"
    ),

    Exercise(
        id = "u158_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件事 令 我 高兴。",
        targetPinyin = "Zhè jiànshì lìng wǒ gāoxìng.",
        targetTranslation = "Hal ini membuat saya senang.",
        correctAnswer = "Hal ini membuat saya senang.",
        audioToSpeak = "这件事令我高兴。",
        options = listOf(
            "Hal ini membuat saya senang.",
            "Tolong pilah sampahnya.",
            "Buku-buku di atas meja tersusun sangat rapi.",
            "Ayo kita adakan perjalanan wisata akhir pekan ini."
        )
    ),

    Exercise(
        id = "u158_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 准备 很 充分。",
        targetPinyin = "Wǒmen zhǔnbèi hěn chōngfèn.",
        targetTranslation = "Persiapan kami sangat matang.",
        correctAnswer = "Persiapan kami sangat matang.",
        illustrationRes = 0,
        audioToSpeak = "我们准备很充分。",
        options = listOf(
            "Persiapan kami sangat matang.",
            "Kamu punya waktu yang cukup untuk istirahat.",
            "Saya suka berbagi kebahagiaan.",
            "Ini adalah rahasia saya."
        )
    ),

    Exercise(
        id = "u158_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hal ini membuat saya senang.",
        targetHanzi = "这 件事 令 我 高兴。",
        targetPinyin = "Zhè jiànshì lìng wǒ gāoxìng.",
        wordChips = listOf("高兴。:gāoxìng.", "件事:jiànshì", "令:lìng", "这:Zhè", "我:wǒ"),
        correctAnswer = "这,件事,令,我,高兴。",
        illustrationRes = 0,
        audioToSpeak = "这件事令我高兴。"
    ),

    Exercise(
        id = "u158_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persiapan kami sangat matang.",
        targetHanzi = "我们 准备 很 充分。",
        targetPinyin = "Wǒmen zhǔnbèi hěn chōngfèn.",
        wordChips = listOf("准备:zhǔnbèi", "我们:Wǒmen", "充分。:chōngfèn.", "很:hěn"),
        correctAnswer = "我们,准备,很,充分。",
        audioToSpeak = "我们准备很充分。"
    )
)

val bab158Stage4Part2Exercises = listOf(
    Exercise(
        id = "u158_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才",
        targetPinyin = "cái",
        targetTranslation = "Bakat / talenta",
        correctAnswer = "Bakat / talenta",
        audioToSpeak = "才",
        pictureOptions = listOf(
            PictureOption("u158_s4_p2_opt1_1", "Bakat / talenta", "", R.drawable.art_edu_study, true),
            PictureOption("u158_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u158_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u158_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u158_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充分",
        targetPinyin = "chōngfèn",
        targetTranslation = "Memadai / penuh",
        correctAnswer = "Memadai / penuh",
        audioToSpeak = "充分",
        pictureOptions = listOf(
            PictureOption("u158_s4_p2_opt2_1", "Memadai / penuh", "", R.drawable.art_time_clock, true),
            PictureOption("u158_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u158_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u158_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u158_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "令",
        targetPinyin = "lìng",
        targetTranslation = "Memerintah / membuat",
        correctAnswer = "Memerintah / membuat",
        audioToSpeak = "令",
        pictureOptions = listOf(
            PictureOption("u158_s4_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u158_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u158_s4_p2_q3_pc1_opt4", "Memerintah / membuat", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u158_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u158_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s4_p2_m3_1", "令", "lìng", "Memerintah / membuat"),
            MatchPairItem("u158_s4_p2_m3_2", "才", "cái", "Bakat / talenta"),
            MatchPairItem("u158_s4_p2_m3_3", "充分", "chōngfèn", "Memadai / penuh")
        )
    ),

    Exercise(
        id = "u158_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bakat / talenta",
        sentenceWithBlank = "才 (________)",
        targetHanzi = "才",
        targetPinyin = "cái",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "才"
    ),

    Exercise(
        id = "u158_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memadai / penuh",
        sentenceWithBlank = "充分 (________)",
        targetHanzi = "充分",
        targetPinyin = "chōngfèn",
        correctAnswer = "chongfen",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "f", "e", "a", "i", "u", "s", "t"),
        audioToSpeak = "充分"
    ),

    Exercise(
        id = "u158_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他是 一个 很 有 才的 人。",
        targetPinyin = "Tāshì yígè hěn yǒu cáide rén.",
        targetTranslation = "Dia adalah orang yang sangat berbakat.",
        correctAnswer = "Dia adalah orang yang sangat berbakat.",
        audioToSpeak = "他是一个很有才的人。",
        options = listOf(
            "Dia adalah orang yang sangat berbakat.",
            "Buku-buku di atas meja tersusun sangat rapi.",
            "Ayo kita adakan perjalanan wisata akhir pekan ini.",
            "Hal ini membuat saya senang."
        )
    ),

    Exercise(
        id = "u158_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 有 充分 的 时间 休息。",
        targetPinyin = "Nǐ yǒu chōngfèn de shíjiān xiūxi.",
        targetTranslation = "Kamu punya waktu yang cukup untuk istirahat.",
        correctAnswer = "Kamu punya waktu yang cukup untuk istirahat.",
        illustrationRes = 0,
        audioToSpeak = "你有充分的时间休息。",
        options = listOf(
            "Kamu punya waktu yang cukup untuk istirahat.",
            "Saya suka berbagi kebahagiaan.",
            "Ini adalah rahasia saya.",
            "Ayah hari ini memakai dasi baru."
        )
    ),

    Exercise(
        id = "u158_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah orang yang sangat berbakat.",
        targetHanzi = "他是 一个 很 有 才的 人。",
        targetPinyin = "Tāshì yígè hěn yǒu cáide rén.",
        wordChips = listOf("一个:yígè", "人。:rén.", "很:hěn", "有:yǒu", "他是:Tāshì", "才的:cáide"),
        correctAnswer = "他是,一个,很,有,才的,人。",
        illustrationRes = 0,
        audioToSpeak = "他是一个很有才的人。"
    ),

    Exercise(
        id = "u158_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu punya waktu yang cukup untuk istirahat.",
        targetHanzi = "你 有 充分 的 时间 休息。",
        targetPinyin = "Nǐ yǒu chōngfèn de shíjiān xiūxi.",
        wordChips = listOf("的:de", "休息。:xiūxi.", "你:Nǐ", "充分:chōngfèn", "有:yǒu", "时间:shíjiān"),
        correctAnswer = "你,有,充分,的,时间,休息。",
        audioToSpeak = "你有充分的时间休息。"
    )
)
