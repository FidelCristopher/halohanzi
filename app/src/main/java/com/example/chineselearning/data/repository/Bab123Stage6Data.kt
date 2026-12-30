package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab123Stage6Part1Exercises = listOf(
    Exercise(
        id = "u123_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请随我进来。",
        targetPinyin = "Qǐng suí wǒ jìnlái.",
        targetTranslation = "Silakan ikuti saya masuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "随:suí", "我:wǒ", "进来。:jìnlái."),
        correctAnswer = "请,随,我,进来。",
        audioToSpeak = "请随我进来。"
    ),
    Exercise(
        id = "u123_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子们围绕着老师。",
        targetPinyin = "Háizi men wéirào zhe lǎoshī.",
        targetTranslation = "Anak-anak mengelilingi guru.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("围绕:wéirào", "们:men", "老师。:lǎoshī.", "孩子:Háizi", "着:zhe"),
        correctAnswer = "孩子,们,围绕,着,老师。",
        audioToSpeak = "孩子们围绕着老师。"
    ),
    Exercise(
        id = "u123_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请随我进来。",
        targetPinyin = "Qǐng suí wǒ jìnlái.",
        targetTranslation = "Silakan ikuti saya masuk.",
        sentenceWithBlank = "____ 随 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "进来。:jìnlái.", "随:suí", "我:wǒ"),
        correctAnswer = "请,进来。",
        audioToSpeak = "请随我进来。"
    ),
    Exercise(
        id = "u123_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子们围绕着老师。",
        targetPinyin = "Háizi men wéirào zhe lǎoshī.",
        targetTranslation = "Anak-anak mengelilingi guru.",
        sentenceWithBlank = "____ 们 围绕 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子:Háizi", "老师。:lǎoshī.", "围绕:wéirào", "们:men"),
        correctAnswer = "孩子,老师。",
        audioToSpeak = "孩子们围绕着老师。"
    ),
    Exercise(
        id = "u123_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随",
        targetPinyin = "suí",
        targetTranslation = "Mengikuti",
        correctAnswer = "Mengikuti",
        audioToSpeak = "随",
        pictureOptions = listOf(
            PictureOption("u123_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u123_s6_p1_opt1_1", "Mengikuti", "", R.drawable.art_eval_trophy, true),
            PictureOption("u123_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u123_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u123_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围绕",
        targetPinyin = "wéirào",
        targetTranslation = "Mengelilingi / berpusat pada",
        correctAnswer = "Mengelilingi / berpusat pada",
        audioToSpeak = "围绕",
        pictureOptions = listOf(
            PictureOption("u123_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u123_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u123_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u123_s6_p1_opt2_1", "Mengelilingi / berpusat pada", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u123_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s6_p1_m3_1", "随", "suí", "Mengikuti"),
            MatchPairItem("u123_s6_p1_m3_2", "围绕", "wéirào", "Mengelilingi / berpusat pada")
        )
    ),

    Exercise(
        id = "u123_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengikuti",
        sentenceWithBlank = "随 (________)",
        targetHanzi = "随",
        targetPinyin = "suí",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "随"
    ),

    Exercise(
        id = "u123_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelilingi / berpusat pada",
        sentenceWithBlank = "围绕 (________)",
        targetHanzi = "围绕",
        targetPinyin = "wéirào",
        correctAnswer = "weirao",
        keyboardKeys = listOf("w", "e", "i", "r", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "围绕"
    ),

    Exercise(
        id = "u123_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 随 我 进来。",
        targetPinyin = "Qǐng suí wǒ jìnlái.",
        targetTranslation = "Silakan ikuti saya masuk.",
        correctAnswer = "Silakan ikuti saya masuk.",
        audioToSpeak = "请随我进来。",
        options = listOf(
            "Silakan ikuti saya masuk.",
            "Dia adalah pakar kedokteran.",
            "Warga sekitar sering datang berolahraga di sini.",
            "Kami mengundang seorang pakar untuk memberi kuliah."
        )
    ),

    Exercise(
        id = "u123_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孩子 们 围绕 着 老师。",
        targetPinyin = "Háizi men wéirào zhe lǎoshī.",
        targetTranslation = "Anak-anak mengelilingi guru.",
        correctAnswer = "Anak-anak mengelilingi guru.",
        illustrationRes = 0,
        audioToSpeak = "孩子们围绕着老师。",
        options = listOf(
            "Anak-anak mengelilingi guru.",
            "Silakan ikuti saya masuk.",
            "Semua berdiskusi lama seputar masalah ini.",
            "Cuaca berubah mengikuti pergantian musim."
        )
    ),

    Exercise(
        id = "u123_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan ikuti saya masuk.",
        targetHanzi = "请 随 我 进来。",
        targetPinyin = "Qǐng suí wǒ jìnlái.",
        wordChips = listOf("请:Qǐng", "随:suí", "我:wǒ", "进来。:jìnlái."),
        correctAnswer = "请,随,我,进来。",
        illustrationRes = 0,
        audioToSpeak = "请随我进来。"
    ),

    Exercise(
        id = "u123_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak mengelilingi guru.",
        targetHanzi = "孩子 们 围绕 着 老师。",
        targetPinyin = "Háizi men wéirào zhe lǎoshī.",
        wordChips = listOf("围绕:wéirào", "们:men", "老师。:lǎoshī.", "孩子:Háizi", "着:zhe"),
        correctAnswer = "孩子,们,围绕,着,老师。",
        audioToSpeak = "孩子们围绕着老师。"
    )
)

val bab123Stage6Part2Exercises = listOf(
    Exercise(
        id = "u123_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围绕",
        targetPinyin = "wéirào",
        targetTranslation = "Mengelilingi / berpusat pada",
        correctAnswer = "Mengelilingi / berpusat pada",
        audioToSpeak = "围绕",
        pictureOptions = listOf(
            PictureOption("u123_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u123_s6_p2_opt1_1", "Mengelilingi / berpusat pada", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u123_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u123_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u123_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随",
        targetPinyin = "suí",
        targetTranslation = "Mengikuti",
        correctAnswer = "Mengikuti",
        audioToSpeak = "随",
        pictureOptions = listOf(
            PictureOption("u123_s6_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u123_s6_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u123_s6_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u123_s6_p2_q2_pc1_opt1", "Mengikuti", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u123_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s6_p2_m2_1", "随", "suí", "Mengikuti"),
            MatchPairItem("u123_s6_p2_m2_2", "围绕", "wéirào", "Mengelilingi / berpusat pada")
        )
    ),

    Exercise(
        id = "u123_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelilingi / berpusat pada",
        sentenceWithBlank = "围绕 (________)",
        targetHanzi = "围绕",
        targetPinyin = "wéirào",
        correctAnswer = "weirao",
        keyboardKeys = listOf("w", "e", "i", "r", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "围绕"
    ),

    Exercise(
        id = "u123_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 围绕 这个 问题 讨论了 很久。",
        targetPinyin = "Dàjiā wéirào zhège wèntí tǎolùnle hěnjiǔ.",
        targetTranslation = "Semua berdiskusi lama seputar masalah ini.",
        correctAnswer = "Semua berdiskusi lama seputar masalah ini.",
        audioToSpeak = "大家围绕这个问题讨论了很久。",
        options = listOf(
            "Semua berdiskusi lama seputar masalah ini.",
            "Warga sekitar sering datang berolahraga di sini.",
            "Kami mengundang seorang pakar untuk memberi kuliah.",
            "Tolong percepat langkah kakimu."
        )
    ),

    Exercise(
        id = "u123_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天气 随 季节的 变化 而 变化。",
        targetPinyin = "Tiānqì suí jìjiéde biànhuà ér biànhuà.",
        targetTranslation = "Cuaca berubah mengikuti pergantian musim.",
        correctAnswer = "Cuaca berubah mengikuti pergantian musim.",
        illustrationRes = 0,
        audioToSpeak = "天气随季节的变化而变化。",
        options = listOf(
            "Cuaca berubah mengikuti pergantian musim.",
            "Anak-anak mengelilingi guru.",
            "Semua berdiskusi lama seputar masalah ini.",
            "Dia terus-menerus diam."
        )
    ),

    Exercise(
        id = "u123_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua berdiskusi lama seputar masalah ini.",
        targetHanzi = "大家 围绕 这个 问题 讨论了 很久。",
        targetPinyin = "Dàjiā wéirào zhège wèntí tǎolùnle hěnjiǔ.",
        wordChips = listOf("大家:Dàjiā", "围绕:wéirào", "问题:wèntí", "讨论了:tǎolùnle", "很久。:hěnjiǔ.", "这个:zhège"),
        correctAnswer = "大家,围绕,这个,问题,讨论了,很久。",
        illustrationRes = 0,
        audioToSpeak = "大家围绕这个问题讨论了很久。"
    ),

    Exercise(
        id = "u123_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca berubah mengikuti pergantian musim.",
        targetHanzi = "天气 随 季节的 变化 而 变化。",
        targetPinyin = "Tiānqì suí jìjiéde biànhuà ér biànhuà.",
        wordChips = listOf("而:ér", "随:suí", "季节的:jìjiéde", "变化:biànhuà", "天气:Tiānqì", "变化。:biànhuà."),
        correctAnswer = "天气,随,季节的,变化,而,变化。",
        audioToSpeak = "天气随季节的变化而变化。"
    )
)
