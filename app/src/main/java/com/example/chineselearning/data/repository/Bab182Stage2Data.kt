package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage2Part1Exercises = listOf(
    Exercise(
        id = "u182_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们是同班同学。",
        targetPinyin = "Wǒmen shì tóng bān tóngxué.",
        targetTranslation = "Kami adalah teman sekelas.",
        dialogueSpeakerText = "下雨因而路很滑。",
        dialogueSpeakerPinyin = "Xiàyǔ yīn’ér lù hěn huá.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "同:tóng", "我们:Wǒmen", "班:bān", "同学。:tóngxué."),
        correctAnswer = "我们,是,同,班,同学。",
        audioToSpeak = "我们是同班同学。"
    ),
    Exercise(
        id = "u182_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下雨因而路很滑。",
        targetPinyin = "Xiàyǔ yīn’ér lù hěn huá.",
        targetTranslation = "Turun hujan sehingga jalan sangat licin.",
        dialogueSpeakerText = "我们是同班同学。",
        dialogueSpeakerPinyin = "Wǒmen shì tóng bān tóngxué.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下雨:Xiàyǔ", "因而:yīn’ér", "很:hěn", "路:lù", "滑。:huá."),
        correctAnswer = "下雨,因而,路,很,滑。",
        audioToSpeak = "下雨因而路很滑。"
    ),
    Exercise(
        id = "u182_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们是同班同学。",
        targetPinyin = "Wǒmen shì tóng bān tóngxué.",
        targetTranslation = "Kami adalah teman sekelas.",
        sentenceWithBlank = "____ 是 同 班 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "同学。:tóngxué.", "是:shì", "同:tóng"),
        correctAnswer = "我们,同学。",
        audioToSpeak = "我们是同班同学。"
    ),
    Exercise(
        id = "u182_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下雨因而路很滑。",
        targetPinyin = "Xiàyǔ yīn’ér lù hěn huá.",
        targetTranslation = "Turun hujan sehingga jalan sangat licin.",
        sentenceWithBlank = "____ 因而 路 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下雨:Xiàyǔ", "滑。:huá.", "因而:yīn’ér", "很:hěn"),
        correctAnswer = "下雨,滑。",
        audioToSpeak = "下雨因而路很滑。"
    ),
    Exercise(
        id = "u182_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从而",
        targetPinyin = "cóng’ér",
        targetTranslation = "sehingga, dengan demikian",
        correctAnswer = "sehingga, dengan demikian",
        audioToSpeak = "从而",
        pictureOptions = listOf(
            PictureOption("u182_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u182_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s2_p1_opt1_1", "sehingga, dengan demikian", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u182_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因而",
        targetPinyin = "yīn’ér",
        targetTranslation = "oleh karena itu, sehingga",
        correctAnswer = "oleh karena itu, sehingga",
        audioToSpeak = "因而",
        pictureOptions = listOf(
            PictureOption("u182_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u182_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u182_s2_p1_opt2_1", "oleh karena itu, sehingga", "", R.drawable.art_cal_today, true),
            PictureOption("u182_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u182_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同",
        targetPinyin = "tóng",
        targetTranslation = "sama; bersama, dengan",
        correctAnswer = "sama; bersama, dengan",
        audioToSpeak = "同",
        pictureOptions = listOf(
            PictureOption("u182_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u182_s2_p1_q3_pc1_opt4", "sama; bersama, dengan", "", R.drawable.art_two_friends, true),
            PictureOption("u182_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u182_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u182_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s2_p1_m3_1", "从而", "cóng’ér", "sehingga, dengan demikian"),
            MatchPairItem("u182_s2_p1_m3_2", "因而", "yīn’ér", "oleh karena itu, sehingga"),
            MatchPairItem("u182_s2_p1_m3_3", "同", "tóng", "sama; bersama, dengan")
        )
    ),

    Exercise(
        id = "u182_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sehingga, dengan demikian",
        sentenceWithBlank = "从而 (________)",
        targetHanzi = "从而",
        targetPinyin = "cóng’ér",
        correctAnswer = "conger",
        keyboardKeys = listOf("c", "o", "n", "g", "e", "r", "a", "i", "u", "h", "s", "t"),
        audioToSpeak = "从而"
    ),

    Exercise(
        id = "u182_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh karena itu, sehingga",
        sentenceWithBlank = "因而 (________)",
        targetHanzi = "因而",
        targetPinyin = "yīn’ér",
        correctAnswer = "yiner",
        keyboardKeys = listOf("y", "i", "n", "e", "r", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "因而"
    ),

    Exercise(
        id = "u182_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 是 同 班 同学。",
        targetPinyin = "Wǒmen shì tóng bān tóngxué.",
        targetTranslation = "Kami adalah teman sekelas.",
        correctAnswer = "Kami adalah teman sekelas.",
        audioToSpeak = "我们是同班同学。",
        options = listOf(
            "Kami adalah teman sekelas.",
            "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin.",
            "Ia sangat sibuk sehingga tidak pergi.",
            "Cepat jalan, kalau tidak nanti terlambat."
        )
    ),

    Exercise(
        id = "u182_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下雨 因而 路 很 滑。",
        targetPinyin = "Xiàyǔ yīn’ér lù hěn huá.",
        targetTranslation = "Turun hujan sehingga jalan sangat licin.",
        correctAnswer = "Turun hujan sehingga jalan sangat licin.",
        illustrationRes = 0,
        audioToSpeak = "下雨因而路很滑。",
        options = listOf(
            "Turun hujan sehingga jalan sangat licin.",
            "Bagaimana kalau kita pergi besok?",
            "Kalau bukan karena kamu, saya pasti sudah lupa.",
            "Pakai baju lebih tebal, kalau tidak bisa masuk angin."
        )
    ),

    Exercise(
        id = "u182_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami adalah teman sekelas.",
        targetHanzi = "我们 是 同 班 同学。",
        targetPinyin = "Wǒmen shì tóng bān tóngxué.",
        wordChips = listOf("是:shì", "同:tóng", "我们:Wǒmen", "班:bān", "同学。:tóngxué."),
        correctAnswer = "我们,是,同,班,同学。",
        illustrationRes = 0,
        audioToSpeak = "我们是同班同学。"
    ),

    Exercise(
        id = "u182_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Turun hujan sehingga jalan sangat licin.",
        targetHanzi = "下雨 因而 路 很 滑。",
        targetPinyin = "Xiàyǔ yīn’ér lù hěn huá.",
        wordChips = listOf("下雨:Xiàyǔ", "因而:yīn’ér", "很:hěn", "路:lù", "滑。:huá."),
        correctAnswer = "下雨,因而,路,很,滑。",
        audioToSpeak = "下雨因而路很滑。"
    )
)

val bab182Stage2Part2Exercises = listOf(
    Exercise(
        id = "u182_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因而",
        targetPinyin = "yīn’ér",
        targetTranslation = "oleh karena itu, sehingga",
        correctAnswer = "oleh karena itu, sehingga",
        audioToSpeak = "因而",
        pictureOptions = listOf(
            PictureOption("u182_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u182_s2_p2_opt1_1", "oleh karena itu, sehingga", "", R.drawable.art_calendar_clock, true),
            PictureOption("u182_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u182_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u182_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同",
        targetPinyin = "tóng",
        targetTranslation = "sama; bersama, dengan",
        correctAnswer = "sama; bersama, dengan",
        audioToSpeak = "同",
        pictureOptions = listOf(
            PictureOption("u182_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u182_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u182_s2_p2_opt2_1", "sama; bersama, dengan", "", R.drawable.art_two_friends, true),
            PictureOption("u182_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u182_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从而",
        targetPinyin = "cóng’ér",
        targetTranslation = "sehingga, dengan demikian",
        correctAnswer = "sehingga, dengan demikian",
        audioToSpeak = "从而",
        pictureOptions = listOf(
            PictureOption("u182_s2_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s2_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s2_p2_q3_pc1_opt2", "sehingga, dengan demikian", "", R.drawable.art_food_noodles, true),
            PictureOption("u182_s2_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u182_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s2_p2_m3_1", "从而", "cóng’ér", "sehingga, dengan demikian"),
            MatchPairItem("u182_s2_p2_m3_2", "因而", "yīn’ér", "oleh karena itu, sehingga"),
            MatchPairItem("u182_s2_p2_m3_3", "同", "tóng", "sama; bersama, dengan")
        )
    ),

    Exercise(
        id = "u182_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh karena itu, sehingga",
        sentenceWithBlank = "因而 (________)",
        targetHanzi = "因而",
        targetPinyin = "yīn’ér",
        correctAnswer = "yiner",
        keyboardKeys = listOf("y", "i", "n", "e", "r", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "因而"
    ),

    Exercise(
        id = "u182_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama; bersama, dengan",
        sentenceWithBlank = "同 (________)",
        targetHanzi = "同",
        targetPinyin = "tóng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "h", "s", "l", "m"),
        audioToSpeak = "同"
    ),

    Exercise(
        id = "u182_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 练习 从而 提高 汉语 水平。",
        targetPinyin = "Duō liànxí cóng’ér tígāo Hànyǔ shuǐpíng.",
        targetTranslation = "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin.",
        correctAnswer = "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin.",
        audioToSpeak = "多练习从而提高汉语水平。",
        options = listOf(
            "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin.",
            "Ia sangat sibuk sehingga tidak pergi.",
            "Cepat jalan, kalau tidak nanti terlambat.",
            "Bagaimana kalau kita pergi besok?"
        )
    ),

    Exercise(
        id = "u182_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 很 忙 因而 没有 去。",
        targetPinyin = "Tā hěn máng yīn’ér méiyǒu qù.",
        targetTranslation = "Ia sangat sibuk sehingga tidak pergi.",
        correctAnswer = "Ia sangat sibuk sehingga tidak pergi.",
        illustrationRes = 0,
        audioToSpeak = "他很忙因而没有去。",
        options = listOf(
            "Ia sangat sibuk sehingga tidak pergi.",
            "Kalau bukan karena kamu, saya pasti sudah lupa.",
            "Pakai baju lebih tebal, kalau tidak bisa masuk angin.",
            "Ponsel sudah terhubung ke jaringan."
        )
    ),

    Exercise(
        id = "u182_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin.",
        targetHanzi = "多 练习 从而 提高 汉语 水平。",
        targetPinyin = "Duō liànxí cóng’ér tígāo Hànyǔ shuǐpíng.",
        wordChips = listOf("汉语:Hànyǔ", "练习:liànxí", "多:Duō", "水平。:shuǐpíng.", "提高:tígāo", "从而:cóng’ér"),
        correctAnswer = "多,练习,从而,提高,汉语,水平。",
        illustrationRes = 0,
        audioToSpeak = "多练习从而提高汉语水平。"
    ),

    Exercise(
        id = "u182_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia sangat sibuk sehingga tidak pergi.",
        targetHanzi = "他 很 忙 因而 没有 去。",
        targetPinyin = "Tā hěn máng yīn’ér méiyǒu qù.",
        wordChips = listOf("他:Tā", "忙:máng", "去。:qù.", "没有:méiyǒu", "因而:yīn’ér", "很:hěn"),
        correctAnswer = "他,很,忙,因而,没有,去。",
        audioToSpeak = "他很忙因而没有去。"
    )
)
