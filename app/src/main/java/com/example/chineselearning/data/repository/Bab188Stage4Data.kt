package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab188Stage4Part1Exercises = listOf(
    Exercise(
        id = "u188_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "失眠问题已经困扰他很久了",
        targetPinyin = "Shīmián wèntí yǐjīng kùnrǎo tā hěn jiǔ le",
        targetTranslation = "Masalah insomnia sudah lama mengganggunya.",
        dialogueSpeakerText = "老师耐心解答了我的疑惑",
        dialogueSpeakerPinyin = "Lǎoshī nàixīn jiědá le wǒ de yíhuò",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "久:jiǔ", "了:le", "困扰:kùnrǎo", "失眠:Shīmián", "他:tā", "问题:wèntí", "已经:yǐjīng"),
        correctAnswer = "失眠,问题,已经,困扰,他,很,久,了",
        audioToSpeak = "失眠问题已经困扰他很久了"
    ),
    Exercise(
        id = "u188_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师耐心解答了我的疑惑",
        targetPinyin = "Lǎoshī nàixīn jiědá le wǒ de yíhuò",
        targetTranslation = "Guru dengan sabar menjawab keraguan saya.",
        dialogueSpeakerText = "失眠问题已经困扰他很久了",
        dialogueSpeakerPinyin = "Shīmián wèntí yǐjīng kùnrǎo tā hěn jiǔ le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("疑惑:yíhuò", "解答:jiědá", "老师:Lǎoshī", "我:wǒ", "了:le", "耐心:nàixīn", "的:de"),
        correctAnswer = "老师,耐心,解答,了,我,的,疑惑",
        audioToSpeak = "老师耐心解答了我的疑惑"
    ),
    Exercise(
        id = "u188_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "失眠问题已经困扰他很久了",
        targetPinyin = "Shīmián wèntí yǐjīng kùnrǎo tā hěn jiǔ le",
        targetTranslation = "Masalah insomnia sudah lama mengganggunya.",
        sentenceWithBlank = "____ 问题 已经 困扰 他 很 久 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("失眠:Shīmián", "了:le", "很:hěn", "久:jiǔ"),
        correctAnswer = "失眠,了",
        audioToSpeak = "失眠问题已经困扰他很久了"
    ),
    Exercise(
        id = "u188_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师耐心解答了我的疑惑",
        targetPinyin = "Lǎoshī nàixīn jiědá le wǒ de yíhuò",
        targetTranslation = "Guru dengan sabar menjawab keraguan saya.",
        sentenceWithBlank = "____ 耐心 解答 了 我 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "疑惑:yíhuò", "解答:jiědá", "我:wǒ"),
        correctAnswer = "老师,疑惑",
        audioToSpeak = "老师耐心解答了我的疑惑"
    ),
    Exercise(
        id = "u188_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "困扰",
        targetPinyin = "kùnrǎo",
        targetTranslation = "mengganggu / membebani",
        correctAnswer = "mengganggu / membebani",
        audioToSpeak = "困扰",
        pictureOptions = listOf(
            PictureOption("u188_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u188_s4_p1_opt1_1", "mengganggu / membebani", "", R.drawable.art_emotion_worry, true),
            PictureOption("u188_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u188_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u188_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疑惑",
        targetPinyin = "yíhuò",
        targetTranslation = "ragu / bingung",
        correctAnswer = "ragu / bingung",
        audioToSpeak = "疑惑",
        pictureOptions = listOf(
            PictureOption("u188_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u188_s4_p1_opt2_1", "ragu / bingung", "", R.drawable.art_log_question, true),
            PictureOption("u188_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u188_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u188_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "枯燥",
        targetPinyin = "kūzào",
        targetTranslation = "membosankan / kering",
        correctAnswer = "membosankan / kering",
        audioToSpeak = "枯燥",
        pictureOptions = listOf(
            PictureOption("u188_s4_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u188_s4_p1_q3_pc1_opt4", "membosankan / kering", "", R.drawable.art_expr_sigh, true),
            PictureOption("u188_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u188_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u188_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s4_p1_m3_1", "困扰", "kùnrǎo", "mengganggu / membebani"),
            MatchPairItem("u188_s4_p1_m3_2", "疑惑", "yíhuò", "ragu / bingung"),
            MatchPairItem("u188_s4_p1_m3_3", "枯燥", "kūzào", "membosankan / kering")
        )
    ),

    Exercise(
        id = "u188_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengganggu / membebani",
        sentenceWithBlank = "困扰 (________)",
        targetHanzi = "困扰",
        targetPinyin = "kùnrǎo",
        correctAnswer = "kunrao",
        keyboardKeys = listOf("k", "u", "n", "r", "a", "o", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "困扰"
    ),

    Exercise(
        id = "u188_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ragu / bingung",
        sentenceWithBlank = "疑惑 (________)",
        targetHanzi = "疑惑",
        targetPinyin = "yíhuò",
        correctAnswer = "yihuo",
        keyboardKeys = listOf("y", "i", "h", "u", "o", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "疑惑"
    ),

    Exercise(
        id = "u188_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "失眠 问题 已经 困扰 他 很 久 了",
        targetPinyin = "Shīmián wèntí yǐjīng kùnrǎo tā hěn jiǔ le",
        targetTranslation = "Masalah insomnia sudah lama mengganggunya.",
        correctAnswer = "Masalah insomnia sudah lama mengganggunya.",
        audioToSpeak = "失眠问题已经困扰他很久了",
        options = listOf(
            "Masalah insomnia sudah lama mengganggunya.",
            "Meskipun menghadapi kesulitan jangan pernah putus asa.",
            "Dia berusaha mengatasi ketakutannya pada gelap.",
            "Jangan berkecil hati, lain kali pasti lebih baik."
        )
    ),

    Exercise(
        id = "u188_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 耐心 解答 了 我 的 疑惑",
        targetPinyin = "Lǎoshī nàixīn jiědá le wǒ de yíhuò",
        targetTranslation = "Guru dengan sabar menjawab keraguan saya.",
        correctAnswer = "Guru dengan sabar menjawab keraguan saya.",
        illustrationRes = 0,
        audioToSpeak = "老师耐心解答了我的疑惑",
        options = listOf(
            "Guru dengan sabar menjawab keraguan saya.",
            "Dia menatapku dengan wajah penuh kebingungan.",
            "Jangan kehilangan percaya diri hanya karena rintangan.",
            "Pelestarian lingkungan menjadi fokus perhatian semua orang."
        )
    ),

    Exercise(
        id = "u188_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masalah insomnia sudah lama mengganggunya.",
        targetHanzi = "失眠 问题 已经 困扰 他 很 久 了",
        targetPinyin = "Shīmián wèntí yǐjīng kùnrǎo tā hěn jiǔ le",
        wordChips = listOf("很:hěn", "久:jiǔ", "了:le", "困扰:kùnrǎo", "失眠:Shīmián", "他:tā", "问题:wèntí", "已经:yǐjīng"),
        correctAnswer = "失眠,问题,已经,困扰,他,很,久,了",
        illustrationRes = 0,
        audioToSpeak = "失眠问题已经困扰他很久了"
    ),

    Exercise(
        id = "u188_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru dengan sabar menjawab keraguan saya.",
        targetHanzi = "老师 耐心 解答 了 我 的 疑惑",
        targetPinyin = "Lǎoshī nàixīn jiědá le wǒ de yíhuò",
        wordChips = listOf("疑惑:yíhuò", "解答:jiědá", "老师:Lǎoshī", "我:wǒ", "了:le", "耐心:nàixīn", "的:de"),
        correctAnswer = "老师,耐心,解答,了,我,的,疑惑",
        audioToSpeak = "老师耐心解答了我的疑惑"
    )
)

val bab188Stage4Part2Exercises = listOf(
    Exercise(
        id = "u188_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疑惑",
        targetPinyin = "yíhuò",
        targetTranslation = "ragu / bingung",
        correctAnswer = "ragu / bingung",
        audioToSpeak = "疑惑",
        pictureOptions = listOf(
            PictureOption("u188_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u188_s4_p2_opt1_1", "ragu / bingung", "", R.drawable.art_log_question, true),
            PictureOption("u188_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u188_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u188_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "枯燥",
        targetPinyin = "kūzào",
        targetTranslation = "membosankan / kering",
        correctAnswer = "membosankan / kering",
        audioToSpeak = "枯燥",
        pictureOptions = listOf(
            PictureOption("u188_s4_p2_opt2_1", "membosankan / kering", "", R.drawable.art_expr_sigh, true),
            PictureOption("u188_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u188_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u188_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u188_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "困扰",
        targetPinyin = "kùnrǎo",
        targetTranslation = "mengganggu / membebani",
        correctAnswer = "mengganggu / membebani",
        audioToSpeak = "困扰",
        pictureOptions = listOf(
            PictureOption("u188_s4_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u188_s4_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u188_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u188_s4_p2_q3_pc1_opt4", "mengganggu / membebani", "", R.drawable.art_emotion_worry, true)
        )
    ),
    Exercise(
        id = "u188_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s4_p2_m3_1", "困扰", "kùnrǎo", "mengganggu / membebani"),
            MatchPairItem("u188_s4_p2_m3_2", "疑惑", "yíhuò", "ragu / bingung"),
            MatchPairItem("u188_s4_p2_m3_3", "枯燥", "kūzào", "membosankan / kering")
        )
    ),

    Exercise(
        id = "u188_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ragu / bingung",
        sentenceWithBlank = "疑惑 (________)",
        targetHanzi = "疑惑",
        targetPinyin = "yíhuò",
        correctAnswer = "yihuo",
        keyboardKeys = listOf("y", "i", "h", "u", "o", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "疑惑"
    ),

    Exercise(
        id = "u188_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membosankan / kering",
        sentenceWithBlank = "枯燥 (________)",
        targetHanzi = "枯燥",
        targetPinyin = "kūzào",
        correctAnswer = "kuzao",
        keyboardKeys = listOf("k", "u", "z", "a", "o", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "枯燥"
    ),

    Exercise(
        id = "u188_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 重复 的 工作 有点 枯燥",
        targetPinyin = "Zhè fèn chóngfù de gōngzuò yǒudiǎn kūzào",
        targetTranslation = "Pekerjaan berulang ini agak membosankan.",
        correctAnswer = "Pekerjaan berulang ini agak membosankan.",
        audioToSpeak = "这份重复的工作有点枯燥",
        options = listOf(
            "Pekerjaan berulang ini agak membosankan.",
            "Dia berusaha mengatasi ketakutannya pada gelap.",
            "Jangan berkecil hati, lain kali pasti lebih baik.",
            "Masalah insomnia sudah lama mengganggunya."
        )
    ),

    Exercise(
        id = "u188_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 满脸 疑惑 地 看 着 我",
        targetPinyin = "Tā mǎnliǎn yíhuò de kàn zhe wǒ",
        targetTranslation = "Dia menatapku dengan wajah penuh kebingungan.",
        correctAnswer = "Dia menatapku dengan wajah penuh kebingungan.",
        illustrationRes = 0,
        audioToSpeak = "他满脸疑惑地看着我",
        options = listOf(
            "Dia menatapku dengan wajah penuh kebingungan.",
            "Jangan kehilangan percaya diri hanya karena rintangan.",
            "Pelestarian lingkungan menjadi fokus perhatian semua orang.",
            "Mendengarkan musik ringan adalah cara bagus mengurangi stres."
        )
    ),

    Exercise(
        id = "u188_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan berulang ini agak membosankan.",
        targetHanzi = "这 份 重复 的 工作 有点 枯燥",
        targetPinyin = "Zhè fèn chóngfù de gōngzuò yǒudiǎn kūzào",
        wordChips = listOf("重复:chóngfù", "这:Zhè", "份:fèn", "枯燥:kūzào", "有点:yǒudiǎn", "的:de", "工作:gōngzuò"),
        correctAnswer = "这,份,重复,的,工作,有点,枯燥",
        illustrationRes = 0,
        audioToSpeak = "这份重复的工作有点枯燥"
    ),

    Exercise(
        id = "u188_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menatapku dengan wajah penuh kebingungan.",
        targetHanzi = "他 满脸 疑惑 地 看 着 我",
        targetPinyin = "Tā mǎnliǎn yíhuò de kàn zhe wǒ",
        wordChips = listOf("他:Tā", "看:kàn", "我:wǒ", "疑惑:yíhuò", "满脸:mǎnliǎn", "地:de", "着:zhe"),
        correctAnswer = "他,满脸,疑惑,地,看,着,我",
        audioToSpeak = "他满脸疑惑地看着我"
    )
)
