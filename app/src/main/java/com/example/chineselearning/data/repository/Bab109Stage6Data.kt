package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab109Stage6Part1Exercises = listOf(
    Exercise(
        id = "u109_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里阳光很充足。",
        targetPinyin = "Zhèlǐ yángguāng hěn chōngzú.",
        targetTranslation = "Sinar matahari di sini sangat cukup.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("充足。:chōngzú.", "很:hěn", "这里:Zhèlǐ", "阳光:yángguāng"),
        correctAnswer = "这里,阳光,很,充足。",
        audioToSpeak = "这里阳光很充足。"
    ),
    Exercise(
        id = "u109_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本词典很实用。",
        targetPinyin = "Zhè běn cídiǎn hěn shíyòng.",
        targetTranslation = "Kamus ini sangat praktis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "实用。:shíyòng.", "本:běn", "很:hěn", "词典:cídiǎn"),
        correctAnswer = "这,本,词典,很,实用。",
        audioToSpeak = "这本词典很实用。"
    ),
    Exercise(
        id = "u109_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里阳光很充足。",
        targetPinyin = "Zhèlǐ yángguāng hěn chōngzú.",
        targetTranslation = "Sinar matahari di sini sangat cukup.",
        sentenceWithBlank = "____ 阳光 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "充足。:chōngzú.", "很:hěn", "阳光:yángguāng"),
        correctAnswer = "这里,充足。",
        audioToSpeak = "这里阳光很充足。"
    ),
    Exercise(
        id = "u109_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本词典很实用。",
        targetPinyin = "Zhè běn cídiǎn hěn shíyòng.",
        targetTranslation = "Kamus ini sangat praktis.",
        sentenceWithBlank = "____ 本 词典 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "实用。:shíyòng.", "本:běn", "很:hěn"),
        correctAnswer = "这,实用。",
        audioToSpeak = "这本词典很实用。"
    ),
    Exercise(
        id = "u109_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完善",
        targetPinyin = "wánshàn",
        targetTranslation = "Menyempurnakan / lengkap",
        correctAnswer = "Menyempurnakan / lengkap",
        audioToSpeak = "完善",
        pictureOptions = listOf(
            PictureOption("u109_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u109_s6_p1_opt1_1", "Menyempurnakan / lengkap", "", R.drawable.art_cal_today, true),
            PictureOption("u109_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u109_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u109_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充足",
        targetPinyin = "chōngzú",
        targetTranslation = "Cukup / memadai",
        correctAnswer = "Cukup / memadai",
        audioToSpeak = "充足",
        pictureOptions = listOf(
            PictureOption("u109_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u109_s6_p1_opt2_1", "Cukup / memadai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u109_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u109_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u109_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实用",
        targetPinyin = "shíyòng",
        targetTranslation = "Praktis / berguna",
        correctAnswer = "Praktis / berguna",
        audioToSpeak = "实用",
        pictureOptions = listOf(
            PictureOption("u109_s6_p1_q3_pc1_opt4", "Praktis / berguna", "", R.drawable.art_rel_couple, true),
            PictureOption("u109_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u109_s6_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u109_s6_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u109_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s6_p1_m3_1", "完善", "wánshàn", "Menyempurnakan / lengkap"),
            MatchPairItem("u109_s6_p1_m3_2", "充足", "chōngzú", "Cukup / memadai"),
            MatchPairItem("u109_s6_p1_m3_3", "实用", "shíyòng", "Praktis / berguna")
        )
    ),

    Exercise(
        id = "u109_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyempurnakan / lengkap",
        sentenceWithBlank = "完善 (________)",
        targetHanzi = "完善",
        targetPinyin = "wánshàn",
        correctAnswer = "wanshan",
        keyboardKeys = listOf("w", "a", "n", "s", "h", "e", "i", "o", "u", "g", "t", "l"),
        audioToSpeak = "完善"
    ),

    Exercise(
        id = "u109_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cukup / memadai",
        sentenceWithBlank = "充足 (________)",
        targetHanzi = "充足",
        targetPinyin = "chōngzú",
        correctAnswer = "chongzu",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "z", "u", "a", "e", "i", "s", "t"),
        audioToSpeak = "充足"
    ),

    Exercise(
        id = "u109_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 阳光 很 充足。",
        targetPinyin = "Zhèlǐ yángguāng hěn chōngzú.",
        targetTranslation = "Sinar matahari di sini sangat cukup.",
        correctAnswer = "Sinar matahari di sini sangat cukup.",
        audioToSpeak = "这里阳光很充足。",
        options = listOf(
            "Sinar matahari di sini sangat cukup.",
            "Dia adalah tokoh sejarah.",
            "Setiap orang memiliki kepribadiannya masing-masing.",
            "Tokoh-tokoh dalam buku ini sangat menarik."
        )
    ),

    Exercise(
        id = "u109_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 本 词典 很 实用。",
        targetPinyin = "Zhè běn cídiǎn hěn shíyòng.",
        targetTranslation = "Kamus ini sangat praktis.",
        correctAnswer = "Kamus ini sangat praktis.",
        illustrationRes = 0,
        audioToSpeak = "这本词典很实用。",
        options = listOf(
            "Kamus ini sangat praktis.",
            "Sinar matahari di sini sangat cukup.",
            "Kita perlu terus menyempurnakan rencana ini.",
            "Waktunya sangat cukup, tidak perlu terburu-buru."
        )
    ),

    Exercise(
        id = "u109_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sinar matahari di sini sangat cukup.",
        targetHanzi = "这里 阳光 很 充足。",
        targetPinyin = "Zhèlǐ yángguāng hěn chōngzú.",
        wordChips = listOf("充足。:chōngzú.", "很:hěn", "这里:Zhèlǐ", "阳光:yángguāng"),
        correctAnswer = "这里,阳光,很,充足。",
        illustrationRes = 0,
        audioToSpeak = "这里阳光很充足。"
    ),

    Exercise(
        id = "u109_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamus ini sangat praktis.",
        targetHanzi = "这 本 词典 很 实用。",
        targetPinyin = "Zhè běn cídiǎn hěn shíyòng.",
        wordChips = listOf("这:Zhè", "实用。:shíyòng.", "本:běn", "很:hěn", "词典:cídiǎn"),
        correctAnswer = "这,本,词典,很,实用。",
        audioToSpeak = "这本词典很实用。"
    )
)

val bab109Stage6Part2Exercises = listOf(
    Exercise(
        id = "u109_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充足",
        targetPinyin = "chōngzú",
        targetTranslation = "Cukup / memadai",
        correctAnswer = "Cukup / memadai",
        audioToSpeak = "充足",
        pictureOptions = listOf(
            PictureOption("u109_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u109_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u109_s6_p2_opt1_1", "Cukup / memadai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u109_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u109_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实用",
        targetPinyin = "shíyòng",
        targetTranslation = "Praktis / berguna",
        correctAnswer = "Praktis / berguna",
        audioToSpeak = "实用",
        pictureOptions = listOf(
            PictureOption("u109_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u109_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u109_s6_p2_opt2_1", "Praktis / berguna", "", R.drawable.art_rel_couple, true),
            PictureOption("u109_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u109_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完善",
        targetPinyin = "wánshàn",
        targetTranslation = "Menyempurnakan / lengkap",
        correctAnswer = "Menyempurnakan / lengkap",
        audioToSpeak = "完善",
        pictureOptions = listOf(
            PictureOption("u109_s6_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u109_s6_p2_q3_pc1_opt3", "Menyempurnakan / lengkap", "", R.drawable.art_cal_today, true),
            PictureOption("u109_s6_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u109_s6_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u109_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s6_p2_m3_1", "完善", "wánshàn", "Menyempurnakan / lengkap"),
            MatchPairItem("u109_s6_p2_m3_2", "充足", "chōngzú", "Cukup / memadai"),
            MatchPairItem("u109_s6_p2_m3_3", "实用", "shíyòng", "Praktis / berguna")
        )
    ),

    Exercise(
        id = "u109_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cukup / memadai",
        sentenceWithBlank = "充足 (________)",
        targetHanzi = "充足",
        targetPinyin = "chōngzú",
        correctAnswer = "chongzu",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "z", "u", "a", "e", "i", "s", "t"),
        audioToSpeak = "充足"
    ),

    Exercise(
        id = "u109_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Praktis / berguna",
        sentenceWithBlank = "实用 (________)",
        targetHanzi = "实用",
        targetPinyin = "shíyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "t", "l"),
        audioToSpeak = "实用"
    ),

    Exercise(
        id = "u109_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 需要 不断 完善 这个 计划。",
        targetPinyin = "Wǒmen xūyào bùduàn wánshàn zhège jìhuà.",
        targetTranslation = "Kita perlu terus menyempurnakan rencana ini.",
        correctAnswer = "Kita perlu terus menyempurnakan rencana ini.",
        audioToSpeak = "我们需要不断完善这个计划。",
        options = listOf(
            "Kita perlu terus menyempurnakan rencana ini.",
            "Setiap orang memiliki kepribadiannya masing-masing.",
            "Tokoh-tokoh dalam buku ini sangat menarik.",
            "Ini adalah kisah nyata."
        )
    ),

    Exercise(
        id = "u109_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 很 充足， 不用 着急。",
        targetPinyin = "Shíjiān hěn chōngzú, bùyòng zháojí.",
        targetTranslation = "Waktunya sangat cukup, tidak perlu terburu-buru.",
        correctAnswer = "Waktunya sangat cukup, tidak perlu terburu-buru.",
        illustrationRes = 0,
        audioToSpeak = "时间很充足，不用着急。",
        options = listOf(
            "Waktunya sangat cukup, tidak perlu terburu-buru.",
            "Kamus ini sangat praktis.",
            "Kita perlu terus menyempurnakan rencana ini.",
            "Baju ini sangat tipis."
        )
    ),

    Exercise(
        id = "u109_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita perlu terus menyempurnakan rencana ini.",
        targetHanzi = "我们 需要 不断 完善 这个 计划。",
        targetPinyin = "Wǒmen xūyào bùduàn wánshàn zhège jìhuà.",
        wordChips = listOf("我们:Wǒmen", "需要:xūyào", "完善:wánshàn", "这个:zhège", "计划。:jìhuà.", "不断:bùduàn"),
        correctAnswer = "我们,需要,不断,完善,这个,计划。",
        illustrationRes = 0,
        audioToSpeak = "我们需要不断完善这个计划。"
    ),

    Exercise(
        id = "u109_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktunya sangat cukup, tidak perlu terburu-buru.",
        targetHanzi = "时间 很 充足， 不用 着急。",
        targetPinyin = "Shíjiān hěn chōngzú, bùyòng zháojí.",
        wordChips = listOf("不用:bùyòng", "时间:Shíjiān", "充足，:chōngzú,", "着急。:zháojí.", "很:hěn"),
        correctAnswer = "时间,很,充足，,不用,着急。",
        audioToSpeak = "时间很充足，不用着急。"
    )
)
