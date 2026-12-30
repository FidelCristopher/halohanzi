package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage7Part1Exercises = listOf(
    Exercise(
        id = "u152_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这份工作看重学历。",
        targetPinyin = "Zhèfèn gōngzuò kànzhòng xuélì.",
        targetTranslation = "Pekerjaan ini mementingkan latar pendidikan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工作:gōngzuò", "这份:Zhèfèn", "看重:kànzhòng", "学历。:xuélì."),
        correctAnswer = "这份,工作,看重,学历。",
        audioToSpeak = "这份工作看重学历。"
    ),
    Exercise(
        id = "u152_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈做了葱油饼。",
        targetPinyin = "Māma zuò le cōngyóu bǐng.",
        targetTranslation = "Ibu membuat kue pipih daun bawang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "妈妈:Māma", "饼。:bǐng.", "葱油:cōngyóu", "做:zuò"),
        correctAnswer = "妈妈,做,了,葱油,饼。",
        audioToSpeak = "妈妈做了葱油饼。"
    ),
    Exercise(
        id = "u152_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这份工作看重学历。",
        targetPinyin = "Zhèfèn gōngzuò kànzhòng xuélì.",
        targetTranslation = "Pekerjaan ini mementingkan latar pendidikan.",
        sentenceWithBlank = "____ 工作 看重 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这份:Zhèfèn", "学历。:xuélì.", "工作:gōngzuò", "看重:kànzhòng"),
        correctAnswer = "这份,学历。",
        audioToSpeak = "这份工作看重学历。"
    ),
    Exercise(
        id = "u152_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈做了葱油饼。",
        targetPinyin = "Māma zuò le cōngyóu bǐng.",
        targetTranslation = "Ibu membuat kue pipih daun bawang.",
        sentenceWithBlank = "____ 做 了 葱油 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "饼。:bǐng.", "了:le", "葱油:cōngyóu"),
        correctAnswer = "妈妈,饼。",
        audioToSpeak = "妈妈做了葱油饼。"
    ),
    Exercise(
        id = "u152_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学历",
        targetPinyin = "xuélì",
        targetTranslation = "Latar pendidikan",
        correctAnswer = "Latar pendidikan",
        audioToSpeak = "学历",
        pictureOptions = listOf(
            PictureOption("u152_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u152_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s7_p1_opt1_1", "Latar pendidikan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u152_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u152_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饼",
        targetPinyin = "bǐng",
        targetTranslation = "Kue pipih / biskuit",
        correctAnswer = "Kue pipih / biskuit",
        audioToSpeak = "饼",
        pictureOptions = listOf(
            PictureOption("u152_s7_p1_opt2_1", "Kue pipih / biskuit", "", R.drawable.art_food_bread, true),
            PictureOption("u152_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u152_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s7_p1_m3_1", "学历", "xuélì", "Latar pendidikan"),
            MatchPairItem("u152_s7_p1_m3_2", "饼", "bǐng", "Kue pipih / biskuit")
        )
    ),

    Exercise(
        id = "u152_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Latar pendidikan",
        sentenceWithBlank = "学历 (________)",
        targetHanzi = "学历",
        targetPinyin = "xuélì",
        correctAnswer = "xueli",
        keyboardKeys = listOf("x", "u", "e", "l", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "学历"
    ),

    Exercise(
        id = "u152_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kue pipih / biskuit",
        sentenceWithBlank = "饼 (________)",
        targetHanzi = "饼",
        targetPinyin = "bǐng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "饼"
    ),

    Exercise(
        id = "u152_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 工作 看重 学历。",
        targetPinyin = "Zhèfèn gōngzuò kànzhòng xuélì.",
        targetTranslation = "Pekerjaan ini mementingkan latar pendidikan.",
        correctAnswer = "Pekerjaan ini mementingkan latar pendidikan.",
        audioToSpeak = "这份工作看重学历。",
        options = listOf(
            "Pekerjaan ini mementingkan latar pendidikan.",
            "Suasana langsung di konser luar biasa.",
            "Saya mencari bahan di internet.",
            "Pembawa acara mengumumkan hasilnya."
        )
    ),

    Exercise(
        id = "u152_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 做 了 葱油 饼。",
        targetPinyin = "Māma zuò le cōngyóu bǐng.",
        targetTranslation = "Ibu membuat kue pipih daun bawang.",
        correctAnswer = "Ibu membuat kue pipih daun bawang.",
        illustrationRes = 0,
        audioToSpeak = "妈妈做了葱油饼。",
        options = listOf(
            "Ibu membuat kue pipih daun bawang.",
            "Tolong semuanya sebisa mungkin tetap berhubungan.",
            "Pekerjaan ini mementingkan latar pendidikan.",
            "Kemampuan terkadang lebih penting daripada ijazah."
        )
    ),

    Exercise(
        id = "u152_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan ini mementingkan latar pendidikan.",
        targetHanzi = "这份 工作 看重 学历。",
        targetPinyin = "Zhèfèn gōngzuò kànzhòng xuélì.",
        wordChips = listOf("工作:gōngzuò", "这份:Zhèfèn", "看重:kànzhòng", "学历。:xuélì."),
        correctAnswer = "这份,工作,看重,学历。",
        illustrationRes = 0,
        audioToSpeak = "这份工作看重学历。"
    ),

    Exercise(
        id = "u152_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membuat kue pipih daun bawang.",
        targetHanzi = "妈妈 做 了 葱油 饼。",
        targetPinyin = "Māma zuò le cōngyóu bǐng.",
        wordChips = listOf("了:le", "妈妈:Māma", "饼。:bǐng.", "葱油:cōngyóu", "做:zuò"),
        correctAnswer = "妈妈,做,了,葱油,饼。",
        audioToSpeak = "妈妈做了葱油饼。"
    )
)

val bab152Stage7Part2Exercises = listOf(
    Exercise(
        id = "u152_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饼",
        targetPinyin = "bǐng",
        targetTranslation = "Kue pipih / biskuit",
        correctAnswer = "Kue pipih / biskuit",
        audioToSpeak = "饼",
        pictureOptions = listOf(
            PictureOption("u152_s7_p2_opt1_1", "Kue pipih / biskuit", "", R.drawable.art_food_bread, true),
            PictureOption("u152_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u152_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u152_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u152_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学历",
        targetPinyin = "xuélì",
        targetTranslation = "Latar pendidikan",
        correctAnswer = "Latar pendidikan",
        audioToSpeak = "学历",
        pictureOptions = listOf(
            PictureOption("u152_s7_p2_q2_pc1_opt1", "Latar pendidikan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u152_s7_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s7_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u152_s7_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u152_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s7_p2_m2_1", "学历", "xuélì", "Latar pendidikan"),
            MatchPairItem("u152_s7_p2_m2_2", "饼", "bǐng", "Kue pipih / biskuit")
        )
    ),

    Exercise(
        id = "u152_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kue pipih / biskuit",
        sentenceWithBlank = "饼 (________)",
        targetHanzi = "饼",
        targetPinyin = "bǐng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "饼"
    ),

    Exercise(
        id = "u152_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "能力 有时候 比 学历 更 重要。",
        targetPinyin = "Nénglì yǒushíhou bǐ xuélì gèng zhòngyào.",
        targetTranslation = "Kemampuan terkadang lebih penting daripada ijazah.",
        correctAnswer = "Kemampuan terkadang lebih penting daripada ijazah.",
        audioToSpeak = "能力有时候比学历更重要。",
        options = listOf(
            "Kemampuan terkadang lebih penting daripada ijazah.",
            "Saya mencari bahan di internet.",
            "Pembawa acara mengumumkan hasilnya.",
            "Pertunjukan ini menampilkan seni tradisional."
        )
    ),

    Exercise(
        id = "u152_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早上 我 吃了 一张 热 饼。",
        targetPinyin = "Zǎoshang wǒ chīle yìzhāng rè bǐng.",
        targetTranslation = "Pagi tadi saya makan selembar roti pipih hangat.",
        correctAnswer = "Pagi tadi saya makan selembar roti pipih hangat.",
        illustrationRes = 0,
        audioToSpeak = "早上我吃了一张热饼。",
        options = listOf(
            "Pagi tadi saya makan selembar roti pipih hangat.",
            "Pekerjaan ini mementingkan latar pendidikan.",
            "Ibu membuat kue pipih daun bawang.",
            "Kemampuan terkadang lebih penting daripada ijazah."
        )
    ),

    Exercise(
        id = "u152_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemampuan terkadang lebih penting daripada ijazah.",
        targetHanzi = "能力 有时候 比 学历 更 重要。",
        targetPinyin = "Nénglì yǒushíhou bǐ xuélì gèng zhòngyào.",
        wordChips = listOf("重要。:zhòngyào.", "学历:xuélì", "比:bǐ", "有时候:yǒushíhou", "更:gèng", "能力:Nénglì"),
        correctAnswer = "能力,有时候,比,学历,更,重要。",
        illustrationRes = 0,
        audioToSpeak = "能力有时候比学历更重要。"
    ),

    Exercise(
        id = "u152_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi tadi saya makan selembar roti pipih hangat.",
        targetHanzi = "早上 我 吃了 一张 热 饼。",
        targetPinyin = "Zǎoshang wǒ chīle yìzhāng rè bǐng.",
        wordChips = listOf("早上:Zǎoshang", "吃了:chīle", "饼。:bǐng.", "一张:yìzhāng", "热:rè", "我:wǒ"),
        correctAnswer = "早上,我,吃了,一张,热,饼。",
        audioToSpeak = "早上我吃了一张热饼。"
    )
)
