package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage2Part1Exercises = listOf(
    Exercise(
        id = "u178_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你有什么理由？",
        targetPinyin = "Nǐ yǒu shénme lǐyóu?",
        targetTranslation = "Kamu punya alasan apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("什么:shénme", "你:Nǐ", "有:yǒu", "理由？:lǐyóu?"),
        correctAnswer = "你,有,什么,理由？",
        audioToSpeak = "你有什么理由？"
    ),
    Exercise(
        id = "u178_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间是重要因素。",
        targetPinyin = "Shíjiān shì zhòngyào yīnsù.",
        targetTranslation = "Waktu adalah faktor penting.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("因素。:yīnsù.", "重要:zhòngyào", "时间:Shíjiān", "是:shì"),
        correctAnswer = "时间,是,重要,因素。",
        audioToSpeak = "时间是重要因素。"
    ),
    Exercise(
        id = "u178_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你有什么理由？",
        targetPinyin = "Nǐ yǒu shénme lǐyóu?",
        targetTranslation = "Kamu punya alasan apa?",
        sentenceWithBlank = "____ 有 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "理由？:lǐyóu?", "什么:shénme", "有:yǒu"),
        correctAnswer = "你,理由？",
        audioToSpeak = "你有什么理由？"
    ),
    Exercise(
        id = "u178_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间是重要因素。",
        targetPinyin = "Shíjiān shì zhòngyào yīnsù.",
        targetTranslation = "Waktu adalah faktor penting.",
        sentenceWithBlank = "____ 是 重要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "因素。:yīnsù.", "重要:zhòngyào", "是:shì"),
        correctAnswer = "时间,因素。",
        audioToSpeak = "时间是重要因素。"
    ),
    Exercise(
        id = "u178_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因素",
        targetPinyin = "yīnsù",
        targetTranslation = "faktor, unsur",
        correctAnswer = "faktor, unsur",
        audioToSpeak = "因素",
        pictureOptions = listOf(
            PictureOption("u178_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u178_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u178_s2_p1_opt1_1", "faktor, unsur", "", R.drawable.art_art_actor, true),
            PictureOption("u178_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u178_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理由",
        targetPinyin = "lǐyóu",
        targetTranslation = "alasan",
        correctAnswer = "alasan",
        audioToSpeak = "理由",
        pictureOptions = listOf(
            PictureOption("u178_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u178_s2_p1_opt2_1", "alasan", "", R.drawable.art_edu_study, true),
            PictureOption("u178_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u178_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u178_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由此",
        targetPinyin = "yóu cǐ",
        targetTranslation = "dari sini, oleh karena itu",
        correctAnswer = "dari sini, oleh karena itu",
        audioToSpeak = "由此",
        pictureOptions = listOf(
            PictureOption("u178_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u178_s2_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u178_s2_p1_q3_pc1_opt2", "dari sini, oleh karena itu", "", R.drawable.art_edu_notebook, true),
            PictureOption("u178_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u178_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s2_p1_m3_1", "因素", "yīnsù", "faktor, unsur"),
            MatchPairItem("u178_s2_p1_m3_2", "理由", "lǐyóu", "alasan"),
            MatchPairItem("u178_s2_p1_m3_3", "由此", "yóu cǐ", "dari sini, oleh karena itu")
        )
    ),

    Exercise(
        id = "u178_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "faktor, unsur",
        sentenceWithBlank = "因素 (________)",
        targetHanzi = "因素",
        targetPinyin = "yīnsù",
        correctAnswer = "yinsu",
        keyboardKeys = listOf("y", "i", "n", "s", "u", "a", "e", "o", "g", "h", "t", "l"),
        audioToSpeak = "因素"
    ),

    Exercise(
        id = "u178_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alasan",
        sentenceWithBlank = "理由 (________)",
        targetHanzi = "理由",
        targetPinyin = "lǐyóu",
        correctAnswer = "liyou",
        keyboardKeys = listOf("l", "i", "y", "o", "u", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "理由"
    ),

    Exercise(
        id = "u178_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 有 什么 理由？",
        targetPinyin = "Nǐ yǒu shénme lǐyóu?",
        targetTranslation = "Kamu punya alasan apa?",
        correctAnswer = "Kamu punya alasan apa?",
        audioToSpeak = "你有什么理由？",
        options = listOf(
            "Kamu punya alasan apa?",
            "Ia berlatih setiap hari sehingga kemajuannya sangat cepat.",
            "Alasan ini terdengar sangat masuk akal.",
            "Pendapat semua orang sangat sejalan."
        )
    ),

    Exercise(
        id = "u178_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 是 重要 因素。",
        targetPinyin = "Shíjiān shì zhòngyào yīnsù.",
        targetTranslation = "Waktu adalah faktor penting.",
        correctAnswer = "Waktu adalah faktor penting.",
        illustrationRes = 0,
        audioToSpeak = "时间是重要因素。",
        options = listOf(
            "Waktu adalah faktor penting.",
            "Hingga kini saya masih mengingatnya.",
            "Seandainya besok hujan, kita di rumah saja.",
            "Pandangan kita terhadap hal ini sepenuhnya sama."
        )
    ),

    Exercise(
        id = "u178_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu punya alasan apa?",
        targetHanzi = "你 有 什么 理由？",
        targetPinyin = "Nǐ yǒu shénme lǐyóu?",
        wordChips = listOf("什么:shénme", "你:Nǐ", "有:yǒu", "理由？:lǐyóu?"),
        correctAnswer = "你,有,什么,理由？",
        illustrationRes = 0,
        audioToSpeak = "你有什么理由？"
    ),

    Exercise(
        id = "u178_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu adalah faktor penting.",
        targetHanzi = "时间 是 重要 因素。",
        targetPinyin = "Shíjiān shì zhòngyào yīnsù.",
        wordChips = listOf("因素。:yīnsù.", "重要:zhòngyào", "时间:Shíjiān", "是:shì"),
        correctAnswer = "时间,是,重要,因素。",
        audioToSpeak = "时间是重要因素。"
    )
)

val bab178Stage2Part2Exercises = listOf(
    Exercise(
        id = "u178_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理由",
        targetPinyin = "lǐyóu",
        targetTranslation = "alasan",
        correctAnswer = "alasan",
        audioToSpeak = "理由",
        pictureOptions = listOf(
            PictureOption("u178_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u178_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u178_s2_p2_opt1_1", "alasan", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u178_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由此",
        targetPinyin = "yóu cǐ",
        targetTranslation = "dari sini, oleh karena itu",
        correctAnswer = "dari sini, oleh karena itu",
        audioToSpeak = "由此",
        pictureOptions = listOf(
            PictureOption("u178_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u178_s2_p2_opt2_1", "dari sini, oleh karena itu", "", R.drawable.art_edu_notebook, true),
            PictureOption("u178_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u178_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u178_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因素",
        targetPinyin = "yīnsù",
        targetTranslation = "faktor, unsur",
        correctAnswer = "faktor, unsur",
        audioToSpeak = "因素",
        pictureOptions = listOf(
            PictureOption("u178_s2_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s2_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u178_s2_p2_q3_pc1_opt3", "faktor, unsur", "", R.drawable.art_art_actor, true),
            PictureOption("u178_s2_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u178_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s2_p2_m3_1", "因素", "yīnsù", "faktor, unsur"),
            MatchPairItem("u178_s2_p2_m3_2", "理由", "lǐyóu", "alasan"),
            MatchPairItem("u178_s2_p2_m3_3", "由此", "yóu cǐ", "dari sini, oleh karena itu")
        )
    ),

    Exercise(
        id = "u178_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alasan",
        sentenceWithBlank = "理由 (________)",
        targetHanzi = "理由",
        targetPinyin = "lǐyóu",
        correctAnswer = "liyou",
        keyboardKeys = listOf("l", "i", "y", "o", "u", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "理由"
    ),

    Exercise(
        id = "u178_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dari sini, oleh karena itu",
        sentenceWithBlank = "由此 (________)",
        targetHanzi = "由此",
        targetPinyin = "yóu cǐ",
        correctAnswer = "youci",
        keyboardKeys = listOf("y", "o", "u", "c", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "由此"
    ),

    Exercise(
        id = "u178_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他每天 练习 由此 进步 很 快。",
        targetPinyin = "Tāměitiān liànxí yóucǐ jìnbù hěn kuài.",
        targetTranslation = "Ia berlatih setiap hari sehingga kemajuannya sangat cepat.",
        correctAnswer = "Ia berlatih setiap hari sehingga kemajuannya sangat cepat.",
        audioToSpeak = "他每天练习由此进步很快。",
        options = listOf(
            "Ia berlatih setiap hari sehingga kemajuannya sangat cepat.",
            "Alasan ini terdengar sangat masuk akal.",
            "Pendapat semua orang sangat sejalan.",
            "Hingga kini saya masih mengingatnya."
        )
    ),

    Exercise(
        id = "u178_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 理由 听 起来 很 合理。",
        targetPinyin = "Zhègè lǐyóu tīng qǐlái hěn hélǐ.",
        targetTranslation = "Alasan ini terdengar sangat masuk akal.",
        correctAnswer = "Alasan ini terdengar sangat masuk akal.",
        illustrationRes = 0,
        audioToSpeak = "这个理由听起来很合理。",
        options = listOf(
            "Alasan ini terdengar sangat masuk akal.",
            "Seandainya besok hujan, kita di rumah saja.",
            "Pandangan kita terhadap hal ini sepenuhnya sama.",
            "Sekolah mendirikan program beasiswa."
        )
    ),

    Exercise(
        id = "u178_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia berlatih setiap hari sehingga kemajuannya sangat cepat.",
        targetHanzi = "他每天 练习 由此 进步 很 快。",
        targetPinyin = "Tāměitiān liànxí yóucǐ jìnbù hěn kuài.",
        wordChips = listOf("他每天:Tāměitiān", "练习:liànxí", "进步:jìnbù", "很:hěn", "由此:yóucǐ", "快。:kuài."),
        correctAnswer = "他每天,练习,由此,进步,很,快。",
        illustrationRes = 0,
        audioToSpeak = "他每天练习由此进步很快。"
    ),

    Exercise(
        id = "u178_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Alasan ini terdengar sangat masuk akal.",
        targetHanzi = "这个 理由 听 起来 很 合理。",
        targetPinyin = "Zhègè lǐyóu tīng qǐlái hěn hélǐ.",
        wordChips = listOf("合理。:hélǐ.", "理由:lǐyóu", "这个:Zhègè", "听:tīng", "起来:qǐlái", "很:hěn"),
        correctAnswer = "这个,理由,听,起来,很,合理。",
        audioToSpeak = "这个理由听起来很合理。"
    )
)
