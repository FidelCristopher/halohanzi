package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage1Part1Exercises = listOf(
    Exercise(
        id = "u105_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的目的是什么？",
        targetPinyin = "Nǐde mùdì shì shénme?",
        targetTranslation = "Apa tujuanmu?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("什么？:shénme?", "目的:mùdì", "是:shì", "你的:Nǐde"),
        correctAnswer = "你的,目的,是,什么？",
        audioToSpeak = "你的目的是什么？"
    ),
    Exercise(
        id = "u105_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在情况很好。",
        targetPinyin = "Xiànzài qíngkuàng hěn hǎo.",
        targetTranslation = "Situasi sekarang sangat baik.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "好。:hǎo.", "情况:qíngkuàng", "现在:Xiànzài"),
        correctAnswer = "现在,情况,很,好。",
        audioToSpeak = "现在情况很好。"
    ),
    Exercise(
        id = "u105_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的目的是什么？",
        targetPinyin = "Nǐde mùdì shì shénme?",
        targetTranslation = "Apa tujuanmu?",
        sentenceWithBlank = "____ 目的 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你的:Nǐde", "什么？:shénme?", "目的:mùdì", "是:shì"),
        correctAnswer = "你的,什么？",
        audioToSpeak = "你的目的是什么？"
    ),
    Exercise(
        id = "u105_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在情况很好。",
        targetPinyin = "Xiànzài qíngkuàng hěn hǎo.",
        targetTranslation = "Situasi sekarang sangat baik.",
        sentenceWithBlank = "____ 情况 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "好。:hǎo.", "很:hěn", "情况:qíngkuàng"),
        correctAnswer = "现在,好。",
        audioToSpeak = "现在情况很好。"
    ),
    Exercise(
        id = "u105_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目的",
        targetPinyin = "mùdì",
        targetTranslation = "Tujuan",
        correctAnswer = "Tujuan",
        audioToSpeak = "目的",
        pictureOptions = listOf(
            PictureOption("u105_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u105_s1_p1_opt1_1", "Tujuan", "", R.drawable.art_target_goal, true),
            PictureOption("u105_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u105_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u105_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情况",
        targetPinyin = "qíngkuàng",
        targetTranslation = "Situasi / keadaan",
        correctAnswer = "Situasi / keadaan",
        audioToSpeak = "情况",
        pictureOptions = listOf(
            PictureOption("u105_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u105_s1_p1_opt2_1", "Situasi / keadaan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u105_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u105_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作用",
        targetPinyin = "zuòyòng",
        targetTranslation = "Peran / fungsi",
        correctAnswer = "Peran / fungsi",
        audioToSpeak = "作用",
        pictureOptions = listOf(
            PictureOption("u105_s1_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u105_s1_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u105_s1_p1_q3_pc1_opt1", "Peran / fungsi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u105_s1_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u105_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s1_p1_m3_1", "目的", "mùdì", "Tujuan"),
            MatchPairItem("u105_s1_p1_m3_2", "情况", "qíngkuàng", "Situasi / keadaan"),
            MatchPairItem("u105_s1_p1_m3_3", "作用", "zuòyòng", "Peran / fungsi")
        )
    ),

    Exercise(
        id = "u105_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tujuan",
        sentenceWithBlank = "目的 (________)",
        targetHanzi = "目的",
        targetPinyin = "mùdì",
        correctAnswer = "mudi",
        keyboardKeys = listOf("m", "u", "d", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "目的"
    ),

    Exercise(
        id = "u105_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Situasi / keadaan",
        sentenceWithBlank = "情况 (________)",
        targetHanzi = "情况",
        targetPinyin = "qíngkuàng",
        correctAnswer = "qingkuang",
        keyboardKeys = listOf("q", "i", "n", "g", "k", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "情况"
    ),

    Exercise(
        id = "u105_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你的 目的 是 什么？",
        targetPinyin = "Nǐde mùdì shì shénme?",
        targetTranslation = "Apa tujuanmu?",
        correctAnswer = "Apa tujuanmu?",
        audioToSpeak = "你的目的是什么？",
        options = listOf(
            "Apa tujuanmu?",
            "PR sudah kukerjakan semuanya.",
            "Mereka semuanya sudah datang.",
            "Aku menunggu satu jam penuh."
        )
    ),

    Exercise(
        id = "u105_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 情况 很 好。",
        targetPinyin = "Xiànzài qíngkuàng hěn hǎo.",
        targetTranslation = "Situasi sekarang sangat baik.",
        correctAnswer = "Situasi sekarang sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "现在情况很好。",
        options = listOf(
            "Situasi sekarang sangat baik.",
            "Aku menunggu satu jam penuh.",
            "Buku-buku di atas meja semuanya milikku.",
            "Kamu tidak perlu sesungkan ini."
        )
    ),

    Exercise(
        id = "u105_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apa tujuanmu?",
        targetHanzi = "你的 目的 是 什么？",
        targetPinyin = "Nǐde mùdì shì shénme?",
        wordChips = listOf("什么？:shénme?", "目的:mùdì", "是:shì", "你的:Nǐde"),
        correctAnswer = "你的,目的,是,什么？",
        illustrationRes = 0,
        audioToSpeak = "你的目的是什么？"
    ),

    Exercise(
        id = "u105_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Situasi sekarang sangat baik.",
        targetHanzi = "现在 情况 很 好。",
        targetPinyin = "Xiànzài qíngkuàng hěn hǎo.",
        wordChips = listOf("很:hěn", "好。:hǎo.", "情况:qíngkuàng", "现在:Xiànzài"),
        correctAnswer = "现在,情况,很,好。",
        audioToSpeak = "现在情况很好。"
    )
)

val bab105Stage1Part2Exercises = listOf(
    Exercise(
        id = "u105_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情况",
        targetPinyin = "qíngkuàng",
        targetTranslation = "Situasi / keadaan",
        correctAnswer = "Situasi / keadaan",
        audioToSpeak = "情况",
        pictureOptions = listOf(
            PictureOption("u105_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u105_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u105_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u105_s1_p2_opt1_1", "Situasi / keadaan", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u105_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作用",
        targetPinyin = "zuòyòng",
        targetTranslation = "Peran / fungsi",
        correctAnswer = "Peran / fungsi",
        audioToSpeak = "作用",
        pictureOptions = listOf(
            PictureOption("u105_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u105_s1_p2_opt2_1", "Peran / fungsi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u105_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u105_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u105_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目的",
        targetPinyin = "mùdì",
        targetTranslation = "Tujuan",
        correctAnswer = "Tujuan",
        audioToSpeak = "目的",
        pictureOptions = listOf(
            PictureOption("u105_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u105_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u105_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u105_s1_p2_q3_pc1_opt2", "Tujuan", "", R.drawable.art_target_goal, true)
        )
    ),
    Exercise(
        id = "u105_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s1_p2_m3_1", "目的", "mùdì", "Tujuan"),
            MatchPairItem("u105_s1_p2_m3_2", "情况", "qíngkuàng", "Situasi / keadaan"),
            MatchPairItem("u105_s1_p2_m3_3", "作用", "zuòyòng", "Peran / fungsi")
        )
    ),

    Exercise(
        id = "u105_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Situasi / keadaan",
        sentenceWithBlank = "情况 (________)",
        targetHanzi = "情况",
        targetPinyin = "qíngkuàng",
        correctAnswer = "qingkuang",
        keyboardKeys = listOf("q", "i", "n", "g", "k", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "情况"
    ),

    Exercise(
        id = "u105_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peran / fungsi",
        sentenceWithBlank = "作用 (________)",
        targetHanzi = "作用",
        targetPinyin = "zuòyòng",
        correctAnswer = "zuoyong",
        keyboardKeys = listOf("z", "u", "o", "y", "n", "g", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "作用"
    ),

    Exercise(
        id = "u105_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动 对 健康 有 很大 作用。",
        targetPinyin = "Yùndòng duì jiànkāng yǒu hěndà zuòyòng.",
        targetTranslation = "Olahraga punya peran besar bagi kesehatan.",
        correctAnswer = "Olahraga punya peran besar bagi kesehatan.",
        audioToSpeak = "运动对健康有很大作用。",
        options = listOf(
            "Olahraga punya peran besar bagi kesehatan.",
            "Mereka semuanya sudah datang.",
            "Aku menunggu satu jam penuh.",
            "Buku-buku di atas meja semuanya milikku."
        )
    ),

    Exercise(
        id = "u105_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 告诉 我 这里的 具体 情况。",
        targetPinyin = "Qǐng gàosu wǒ zhèlǐde jùtǐ qíngkuàng.",
        targetTranslation = "Tolong beri tahu aku situasi konkret di sini.",
        correctAnswer = "Tolong beri tahu aku situasi konkret di sini.",
        illustrationRes = 0,
        audioToSpeak = "请告诉我这里的具体情况。",
        options = listOf(
            "Tolong beri tahu aku situasi konkret di sini.",
            "Buku-buku di atas meja semuanya milikku.",
            "Kamu tidak perlu sesungkan ini.",
            "Aku terpaksa harus pergi duluan."
        )
    ),

    Exercise(
        id = "u105_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga punya peran besar bagi kesehatan.",
        targetHanzi = "运动 对 健康 有 很大 作用。",
        targetPinyin = "Yùndòng duì jiànkāng yǒu hěndà zuòyòng.",
        wordChips = listOf("有:yǒu", "健康:jiànkāng", "运动:Yùndòng", "对:duì", "很大:hěndà", "作用。:zuòyòng."),
        correctAnswer = "运动,对,健康,有,很大,作用。",
        illustrationRes = 0,
        audioToSpeak = "运动对健康有很大作用。"
    ),

    Exercise(
        id = "u105_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong beri tahu aku situasi konkret di sini.",
        targetHanzi = "请 告诉 我 这里的 具体 情况。",
        targetPinyin = "Qǐng gàosu wǒ zhèlǐde jùtǐ qíngkuàng.",
        wordChips = listOf("情况。:qíngkuàng.", "具体:jùtǐ", "告诉:gàosu", "这里的:zhèlǐde", "请:Qǐng", "我:wǒ"),
        correctAnswer = "请,告诉,我,这里的,具体,情况。",
        audioToSpeak = "请告诉我这里的具体情况。"
    )
)
