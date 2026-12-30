package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab129Stage6Part1Exercises = listOf(
    Exercise(
        id = "u129_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的头发湿了。",
        targetPinyin = "Wǒde tóufa shī le.",
        targetTranslation = "Rambut saya basah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "湿:shī", "头发:tóufa", "我的:Wǒde"),
        correctAnswer = "我的,头发,湿,了。",
        audioToSpeak = "我的头发湿了。"
    ),
    Exercise(
        id = "u129_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "绳子突然断了。",
        targetPinyin = "Shéngzi tūrán duàn le.",
        targetTranslation = "Talinya tiba-tiba putus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("突然:tūrán", "断:duàn", "绳子:Shéngzi", "了。:le."),
        correctAnswer = "绳子,突然,断,了。",
        audioToSpeak = "绳子突然断了。"
    ),
    Exercise(
        id = "u129_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的头发湿了。",
        targetPinyin = "Wǒde tóufa shī le.",
        targetTranslation = "Rambut saya basah.",
        sentenceWithBlank = "____ 头发 湿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我的:Wǒde", "了。:le.", "湿:shī", "头发:tóufa"),
        correctAnswer = "我的,了。",
        audioToSpeak = "我的头发湿了。"
    ),
    Exercise(
        id = "u129_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "绳子突然断了。",
        targetPinyin = "Shéngzi tūrán duàn le.",
        targetTranslation = "Talinya tiba-tiba putus.",
        sentenceWithBlank = "____ 突然 断 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("绳子:Shéngzi", "了。:le.", "突然:tūrán", "断:duàn"),
        correctAnswer = "绳子,了。",
        audioToSpeak = "绳子突然断了。"
    ),
    Exercise(
        id = "u129_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "断",
        targetPinyin = "duàn",
        targetTranslation = "patah, putus",
        correctAnswer = "patah, putus",
        audioToSpeak = "断",
        pictureOptions = listOf(
            PictureOption("u129_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u129_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u129_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u129_s6_p1_opt1_1", "patah, putus", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u129_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "湿",
        targetPinyin = "shī",
        targetTranslation = "basah, lembap",
        correctAnswer = "basah, lembap",
        audioToSpeak = "湿",
        pictureOptions = listOf(
            PictureOption("u129_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u129_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u129_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u129_s6_p1_opt2_1", "basah, lembap", "", R.drawable.art_weather_rain, true)
        )
    ),

    Exercise(
        id = "u129_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "威胁",
        targetPinyin = "wēixié",
        targetTranslation = "mengancam",
        correctAnswer = "mengancam",
        audioToSpeak = "威胁",
        pictureOptions = listOf(
            PictureOption("u129_s6_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u129_s6_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u129_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u129_s6_p1_q3_pc1_opt3", "mengancam", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u129_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s6_p1_m3_1", "断", "duàn", "patah, putus"),
            MatchPairItem("u129_s6_p1_m3_2", "湿", "shī", "basah, lembap"),
            MatchPairItem("u129_s6_p1_m3_3", "威胁", "wēixié", "mengancam")
        )
    ),

    Exercise(
        id = "u129_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "patah, putus",
        sentenceWithBlank = "断 (________)",
        targetHanzi = "断",
        targetPinyin = "duàn",
        correctAnswer = "duan",
        keyboardKeys = listOf("d", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "断"
    ),

    Exercise(
        id = "u129_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "basah, lembap",
        sentenceWithBlank = "湿 (________)",
        targetHanzi = "湿",
        targetPinyin = "shī",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "湿"
    ),

    Exercise(
        id = "u129_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 头发 湿 了。",
        targetPinyin = "Wǒde tóufa shī le.",
        targetTranslation = "Rambut saya basah.",
        correctAnswer = "Rambut saya basah.",
        audioToSpeak = "我的头发湿了。",
        options = listOf(
            "Rambut saya basah.",
            "Dokter memakai sarung tangan.",
            "Kami sedang mengurus prosedur keluar rumah sakit.",
            "Sebelum operasi perlu persiapan yang matang."
        )
    ),

    Exercise(
        id = "u129_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "绳子 突然 断 了。",
        targetPinyin = "Shéngzi tūrán duàn le.",
        targetTranslation = "Talinya tiba-tiba putus.",
        correctAnswer = "Talinya tiba-tiba putus.",
        illustrationRes = 0,
        audioToSpeak = "绳子突然断了。",
        options = listOf(
            "Talinya tiba-tiba putus.",
            "Rambut saya basah.",
            "Merokok akan sangat mengancam kesehatan kita.",
            "Setelah hujan bajunya basah semua."
        )
    ),

    Exercise(
        id = "u129_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rambut saya basah.",
        targetHanzi = "我的 头发 湿 了。",
        targetPinyin = "Wǒde tóufa shī le.",
        wordChips = listOf("了。:le.", "湿:shī", "头发:tóufa", "我的:Wǒde"),
        correctAnswer = "我的,头发,湿,了。",
        illustrationRes = 0,
        audioToSpeak = "我的头发湿了。"
    ),

    Exercise(
        id = "u129_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Talinya tiba-tiba putus.",
        targetHanzi = "绳子 突然 断 了。",
        targetPinyin = "Shéngzi tūrán duàn le.",
        wordChips = listOf("突然:tūrán", "断:duàn", "绳子:Shéngzi", "了。:le."),
        correctAnswer = "绳子,突然,断,了。",
        audioToSpeak = "绳子突然断了。"
    )
)

val bab129Stage6Part2Exercises = listOf(
    Exercise(
        id = "u129_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "湿",
        targetPinyin = "shī",
        targetTranslation = "basah, lembap",
        correctAnswer = "basah, lembap",
        audioToSpeak = "湿",
        pictureOptions = listOf(
            PictureOption("u129_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u129_s6_p2_opt1_1", "basah, lembap", "", R.drawable.art_weather_rain, true),
            PictureOption("u129_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u129_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u129_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "威胁",
        targetPinyin = "wēixié",
        targetTranslation = "mengancam",
        correctAnswer = "mengancam",
        audioToSpeak = "威胁",
        pictureOptions = listOf(
            PictureOption("u129_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u129_s6_p2_opt2_1", "mengancam", "", R.drawable.art_cal_today, true),
            PictureOption("u129_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u129_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u129_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "断",
        targetPinyin = "duàn",
        targetTranslation = "patah, putus",
        correctAnswer = "patah, putus",
        audioToSpeak = "断",
        pictureOptions = listOf(
            PictureOption("u129_s6_p2_q3_pc1_opt4", "patah, putus", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u129_s6_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u129_s6_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u129_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u129_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s6_p2_m3_1", "断", "duàn", "patah, putus"),
            MatchPairItem("u129_s6_p2_m3_2", "湿", "shī", "basah, lembap"),
            MatchPairItem("u129_s6_p2_m3_3", "威胁", "wēixié", "mengancam")
        )
    ),

    Exercise(
        id = "u129_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "basah, lembap",
        sentenceWithBlank = "湿 (________)",
        targetHanzi = "湿",
        targetPinyin = "shī",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "湿"
    ),

    Exercise(
        id = "u129_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengancam",
        sentenceWithBlank = "威胁 (________)",
        targetHanzi = "威胁",
        targetPinyin = "wēixié",
        correctAnswer = "weixie",
        keyboardKeys = listOf("w", "e", "i", "x", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "威胁"
    ),

    Exercise(
        id = "u129_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吸烟 会 严重 威胁 我们的 健康。",
        targetPinyin = "Xīyān huì yánzhòng wēixié wǒmende jiànkāng.",
        targetTranslation = "Merokok akan sangat mengancam kesehatan kita.",
        correctAnswer = "Merokok akan sangat mengancam kesehatan kita.",
        audioToSpeak = "吸烟会严重威胁我们的健康。",
        options = listOf(
            "Merokok akan sangat mengancam kesehatan kita.",
            "Kami sedang mengurus prosedur keluar rumah sakit.",
            "Sebelum operasi perlu persiapan yang matang.",
            "Keduanya berjabat tangan sambil tersenyum."
        )
    ),

    Exercise(
        id = "u129_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下雨 后 衣服 全 湿 了。",
        targetPinyin = "Xiàyǔ hòu yīfu quán shī le.",
        targetTranslation = "Setelah hujan bajunya basah semua.",
        correctAnswer = "Setelah hujan bajunya basah semua.",
        illustrationRes = 0,
        audioToSpeak = "下雨后衣服全湿了。",
        options = listOf(
            "Setelah hujan bajunya basah semua.",
            "Talinya tiba-tiba putus.",
            "Merokok akan sangat mengancam kesehatan kita.",
            "Setiap peserta sangat hebat."
        )
    ),

    Exercise(
        id = "u129_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merokok akan sangat mengancam kesehatan kita.",
        targetHanzi = "吸烟 会 严重 威胁 我们的 健康。",
        targetPinyin = "Xīyān huì yánzhòng wēixié wǒmende jiànkāng.",
        wordChips = listOf("健康。:jiànkāng.", "我们的:wǒmende", "会:huì", "威胁:wēixié", "吸烟:Xīyān", "严重:yánzhòng"),
        correctAnswer = "吸烟,会,严重,威胁,我们的,健康。",
        illustrationRes = 0,
        audioToSpeak = "吸烟会严重威胁我们的健康。"
    ),

    Exercise(
        id = "u129_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah hujan bajunya basah semua.",
        targetHanzi = "下雨 后 衣服 全 湿 了。",
        targetPinyin = "Xiàyǔ hòu yīfu quán shī le.",
        wordChips = listOf("后:hòu", "下雨:Xiàyǔ", "衣服:yīfu", "了。:le.", "全:quán", "湿:shī"),
        correctAnswer = "下雨,后,衣服,全,湿,了。",
        audioToSpeak = "下雨后衣服全湿了。"
    )
)
