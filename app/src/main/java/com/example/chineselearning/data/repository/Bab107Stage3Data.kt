package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab107Stage3Part1Exercises = listOf(
    Exercise(
        id = "u107_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她非常乐观。",
        targetPinyin = "Tā fēicháng lèguān.",
        targetTranslation = "Dia sangat optimis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("乐观。:lèguān.", "非常:fēicháng", "她:Tā"),
        correctAnswer = "她,非常,乐观。",
        audioToSpeak = "她非常乐观。"
    ),
    Exercise(
        id = "u107_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这看法很客观。",
        targetPinyin = "Zhè kànfǎ hěn kèguān.",
        targetTranslation = "Pandangan ini sangat objektif.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "很:hěn", "看法:kànfǎ", "客观。:kèguān."),
        correctAnswer = "这,看法,很,客观。",
        audioToSpeak = "这看法很客观。"
    ),
    Exercise(
        id = "u107_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她非常乐观。",
        targetPinyin = "Tā fēicháng lèguān.",
        targetTranslation = "Dia sangat optimis.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "乐观。:lèguān.", "非常:fēicháng", "这:Zhè"),
        correctAnswer = "她,乐观。",
        audioToSpeak = "她非常乐观。"
    ),
    Exercise(
        id = "u107_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这看法很客观。",
        targetPinyin = "Zhè kànfǎ hěn kèguān.",
        targetTranslation = "Pandangan ini sangat objektif.",
        sentenceWithBlank = "____ 看法 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "客观。:kèguān.", "很:hěn", "看法:kànfǎ"),
        correctAnswer = "这,客观。",
        audioToSpeak = "这看法很客观。"
    ),
    Exercise(
        id = "u107_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐观",
        targetPinyin = "lèguān",
        targetTranslation = "Optimis",
        correctAnswer = "Optimis",
        audioToSpeak = "乐观",
        pictureOptions = listOf(
            PictureOption("u107_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u107_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u107_s3_p1_opt1_1", "Optimis", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u107_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u107_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客观",
        targetPinyin = "kèguān",
        targetTranslation = "Objektif",
        correctAnswer = "Objektif",
        audioToSpeak = "客观",
        pictureOptions = listOf(
            PictureOption("u107_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u107_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u107_s3_p1_opt2_1", "Objektif", "", R.drawable.art_gram_future, true),
            PictureOption("u107_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u107_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主观",
        targetPinyin = "zhǔguān",
        targetTranslation = "Subjektif",
        correctAnswer = "Subjektif",
        audioToSpeak = "主观",
        pictureOptions = listOf(
            PictureOption("u107_s3_p1_q3_pc1_opt1", "Subjektif", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u107_s3_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u107_s3_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u107_s3_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u107_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s3_p1_m3_1", "乐观", "lèguān", "Optimis"),
            MatchPairItem("u107_s3_p1_m3_2", "客观", "kèguān", "Objektif"),
            MatchPairItem("u107_s3_p1_m3_3", "主观", "zhǔguān", "Subjektif")
        )
    ),

    Exercise(
        id = "u107_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Optimis",
        sentenceWithBlank = "乐观 (________)",
        targetHanzi = "乐观",
        targetPinyin = "lèguān",
        correctAnswer = "leguan",
        keyboardKeys = listOf("l", "e", "g", "u", "a", "n", "i", "o", "h", "s", "t", "m"),
        audioToSpeak = "乐观"
    ),

    Exercise(
        id = "u107_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Objektif",
        sentenceWithBlank = "客观 (________)",
        targetHanzi = "客观",
        targetPinyin = "kèguān",
        correctAnswer = "keguan",
        keyboardKeys = listOf("k", "e", "g", "u", "a", "n", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "客观"
    ),

    Exercise(
        id = "u107_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 非常 乐观。",
        targetPinyin = "Tā fēicháng lèguān.",
        targetTranslation = "Dia sangat optimis.",
        correctAnswer = "Dia sangat optimis.",
        audioToSpeak = "她非常乐观。",
        options = listOf(
            "Dia sangat optimis.",
            "Orang-orang di sini semuanya sangat ramah.",
            "Pandangan ini sangat objektif.",
            "Pemikiran ini agak terlalu subjektif."
        )
    ),

    Exercise(
        id = "u107_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 看法 很 客观。",
        targetPinyin = "Zhè kànfǎ hěn kèguān.",
        targetTranslation = "Pandangan ini sangat objektif.",
        correctAnswer = "Pandangan ini sangat objektif.",
        illustrationRes = 0,
        audioToSpeak = "这看法很客观。",
        options = listOf(
            "Pandangan ini sangat objektif.",
            "Dia sangat peka.",
            "Jangan menipuku!",
            "Sesama teman baik tidak seharusnya saling menipu."
        )
    ),

    Exercise(
        id = "u107_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat optimis.",
        targetHanzi = "她 非常 乐观。",
        targetPinyin = "Tā fēicháng lèguān.",
        wordChips = listOf("乐观。:lèguān.", "非常:fēicháng", "她:Tā"),
        correctAnswer = "她,非常,乐观。",
        illustrationRes = 0,
        audioToSpeak = "她非常乐观。"
    ),

    Exercise(
        id = "u107_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pandangan ini sangat objektif.",
        targetHanzi = "这 看法 很 客观。",
        targetPinyin = "Zhè kànfǎ hěn kèguān.",
        wordChips = listOf("这:Zhè", "很:hěn", "看法:kànfǎ", "客观。:kèguān."),
        correctAnswer = "这,看法,很,客观。",
        audioToSpeak = "这看法很客观。"
    )
)

val bab107Stage3Part2Exercises = listOf(
    Exercise(
        id = "u107_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客观",
        targetPinyin = "kèguān",
        targetTranslation = "Objektif",
        correctAnswer = "Objektif",
        audioToSpeak = "客观",
        pictureOptions = listOf(
            PictureOption("u107_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u107_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u107_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u107_s3_p2_opt1_1", "Objektif", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u107_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主观",
        targetPinyin = "zhǔguān",
        targetTranslation = "Subjektif",
        correctAnswer = "Subjektif",
        audioToSpeak = "主观",
        pictureOptions = listOf(
            PictureOption("u107_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u107_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u107_s3_p2_opt2_1", "Subjektif", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u107_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u107_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐观",
        targetPinyin = "lèguān",
        targetTranslation = "Optimis",
        correctAnswer = "Optimis",
        audioToSpeak = "乐观",
        pictureOptions = listOf(
            PictureOption("u107_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u107_s3_p2_q3_pc1_opt3", "Optimis", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u107_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u107_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u107_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s3_p2_m3_1", "乐观", "lèguān", "Optimis"),
            MatchPairItem("u107_s3_p2_m3_2", "客观", "kèguān", "Objektif"),
            MatchPairItem("u107_s3_p2_m3_3", "主观", "zhǔguān", "Subjektif")
        )
    ),

    Exercise(
        id = "u107_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Objektif",
        sentenceWithBlank = "客观 (________)",
        targetHanzi = "客观",
        targetPinyin = "kèguān",
        correctAnswer = "keguan",
        keyboardKeys = listOf("k", "e", "g", "u", "a", "n", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "客观"
    ),

    Exercise(
        id = "u107_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Subjektif",
        sentenceWithBlank = "主观 (________)",
        targetHanzi = "主观",
        targetPinyin = "zhǔguān",
        correctAnswer = "zhuguan",
        keyboardKeys = listOf("z", "h", "u", "g", "a", "n", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "主观"
    ),

    Exercise(
        id = "u107_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 想法 有点儿 太 主观 了。",
        targetPinyin = "Zhège xiǎngfǎ yǒudiǎnr tài zhǔguān le.",
        targetTranslation = "Pemikiran ini agak terlalu subjektif.",
        correctAnswer = "Pemikiran ini agak terlalu subjektif.",
        audioToSpeak = "这个想法有点儿太主观了。",
        options = listOf(
            "Pemikiran ini agak terlalu subjektif.",
            "Dia sangat optimis.",
            "Pandangan ini sangat objektif.",
            "Kita harus menghadapi hidup dengan optimis."
        )
    ),

    Exercise(
        id = "u107_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 乐观 地 面对 生活。",
        targetPinyin = "Wǒmen yào lèguān de miànduì shēnghuó.",
        targetTranslation = "Kita harus menghadapi hidup dengan optimis.",
        correctAnswer = "Kita harus menghadapi hidup dengan optimis.",
        illustrationRes = 0,
        audioToSpeak = "我们要乐观地面对生活。",
        options = listOf(
            "Kita harus menghadapi hidup dengan optimis.",
            "Jangan menipuku!",
            "Sesama teman baik tidak seharusnya saling menipu.",
            "Anak anjing sangat peka terhadap suara."
        )
    ),

    Exercise(
        id = "u107_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemikiran ini agak terlalu subjektif.",
        targetHanzi = "这个 想法 有点儿 太 主观 了。",
        targetPinyin = "Zhège xiǎngfǎ yǒudiǎnr tài zhǔguān le.",
        wordChips = listOf("这个:Zhège", "想法:xiǎngfǎ", "有点儿:yǒudiǎnr", "太:tài", "主观:zhǔguān", "了。:le."),
        correctAnswer = "这个,想法,有点儿,太,主观,了。",
        illustrationRes = 0,
        audioToSpeak = "这个想法有点儿太主观了。"
    ),

    Exercise(
        id = "u107_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menghadapi hidup dengan optimis.",
        targetHanzi = "我们 要 乐观 地 面对 生活。",
        targetPinyin = "Wǒmen yào lèguān de miànduì shēnghuó.",
        wordChips = listOf("面对:miànduì", "要:yào", "地:de", "生活。:shēnghuó.", "乐观:lèguān", "我们:Wǒmen"),
        correctAnswer = "我们,要,乐观,地,面对,生活。",
        audioToSpeak = "我们要乐观地面对生活。"
    )
)
