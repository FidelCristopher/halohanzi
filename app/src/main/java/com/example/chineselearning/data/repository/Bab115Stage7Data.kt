package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab115Stage7Part1Exercises = listOf(
    Exercise(
        id = "u115_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小白兔子很可爱。",
        targetPinyin = "Xiǎobái tùzi hěn kě'ài.",
        targetTranslation = "Kelinci putih kecil sangat lucu.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "小白:Xiǎobái", "可爱。:kě'ài.", "兔子:tùzi"),
        correctAnswer = "小白,兔子,很,可爱。",
        audioToSpeak = "小白兔子很可爱。"
    ),
    Exercise(
        id = "u115_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "鸭子会游泳。",
        targetPinyin = "Yāzi huì yóuyǒng.",
        targetTranslation = "Bebek bisa berenang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("会:huì", "鸭子:Yāzi", "游泳。:yóuyǒng."),
        correctAnswer = "鸭子,会,游泳。",
        audioToSpeak = "鸭子会游泳。"
    ),
    Exercise(
        id = "u115_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小白兔子很可爱。",
        targetPinyin = "Xiǎobái tùzi hěn kě'ài.",
        targetTranslation = "Kelinci putih kecil sangat lucu.",
        sentenceWithBlank = "____ 兔子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小白:Xiǎobái", "可爱。:kě'ài.", "很:hěn", "兔子:tùzi"),
        correctAnswer = "小白,可爱。",
        audioToSpeak = "小白兔子很可爱。"
    ),
    Exercise(
        id = "u115_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "鸭子会游泳。",
        targetPinyin = "Yāzi huì yóuyǒng.",
        targetTranslation = "Bebek bisa berenang.",
        sentenceWithBlank = "____ 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("鸭子:Yāzi", "游泳。:yóuyǒng.", "会:huì", "很:hěn"),
        correctAnswer = "鸭子,游泳。",
        audioToSpeak = "鸭子会游泳。"
    ),
    Exercise(
        id = "u115_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兔子",
        targetPinyin = "tùzi",
        targetTranslation = "Kelinci",
        correctAnswer = "Kelinci",
        audioToSpeak = "兔子",
        pictureOptions = listOf(
            PictureOption("u115_s7_p1_opt1_1", "Kelinci", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u115_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u115_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u115_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸭子",
        targetPinyin = "yāzi",
        targetTranslation = "Bebek",
        correctAnswer = "Bebek",
        audioToSpeak = "鸭子",
        pictureOptions = listOf(
            PictureOption("u115_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u115_s7_p1_opt2_1", "Bebek", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u115_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u115_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s7_p1_m3_1", "兔子", "tùzi", "Kelinci"),
            MatchPairItem("u115_s7_p1_m3_2", "鸭子", "yāzi", "Bebek")
        )
    ),

    Exercise(
        id = "u115_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kelinci",
        sentenceWithBlank = "兔子 (________)",
        targetHanzi = "兔子",
        targetPinyin = "tùzi",
        correctAnswer = "tuzi",
        keyboardKeys = listOf("t", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "兔子"
    ),

    Exercise(
        id = "u115_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bebek",
        sentenceWithBlank = "鸭子 (________)",
        targetHanzi = "鸭子",
        targetPinyin = "yāzi",
        correctAnswer = "yazi",
        keyboardKeys = listOf("y", "a", "z", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "鸭子"
    ),

    Exercise(
        id = "u115_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小白 兔子 很 可爱。",
        targetPinyin = "Xiǎobái tùzi hěn kě'ài.",
        targetTranslation = "Kelinci putih kecil sangat lucu.",
        correctAnswer = "Kelinci putih kecil sangat lucu.",
        audioToSpeak = "小白兔子很可爱。",
        options = listOf(
            "Kelinci putih kecil sangat lucu.",
            "Setelah minum obat, rasa sakitnya pun berhenti.",
            "Harap serahkan tugas besok.",
            "Aku membelinya menggantikanmu."
        )
    ),

    Exercise(
        id = "u115_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "鸭子 会 游泳。",
        targetPinyin = "Yāzi huì yóuyǒng.",
        targetTranslation = "Bebek bisa berenang.",
        correctAnswer = "Bebek bisa berenang.",
        illustrationRes = 0,
        audioToSpeak = "鸭子会游泳。",
        options = listOf(
            "Bebek bisa berenang.",
            "Di gunung tumbuh banyak bambu hijau.",
            "Kelinci putih kecil sangat lucu.",
            "Beberapa ekor bebek berenang riang di sungai."
        )
    ),

    Exercise(
        id = "u115_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelinci putih kecil sangat lucu.",
        targetHanzi = "小白 兔子 很 可爱。",
        targetPinyin = "Xiǎobái tùzi hěn kě'ài.",
        wordChips = listOf("很:hěn", "小白:Xiǎobái", "可爱。:kě'ài.", "兔子:tùzi"),
        correctAnswer = "小白,兔子,很,可爱。",
        illustrationRes = 0,
        audioToSpeak = "小白兔子很可爱。"
    ),

    Exercise(
        id = "u115_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bebek bisa berenang.",
        targetHanzi = "鸭子 会 游泳。",
        targetPinyin = "Yāzi huì yóuyǒng.",
        wordChips = listOf("会:huì", "鸭子:Yāzi", "游泳。:yóuyǒng."),
        correctAnswer = "鸭子,会,游泳。",
        audioToSpeak = "鸭子会游泳。"
    )
)

val bab115Stage7Part2Exercises = listOf(
    Exercise(
        id = "u115_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸭子",
        targetPinyin = "yāzi",
        targetTranslation = "Bebek",
        correctAnswer = "Bebek",
        audioToSpeak = "鸭子",
        pictureOptions = listOf(
            PictureOption("u115_s7_p2_opt1_1", "Bebek", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u115_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u115_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u115_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兔子",
        targetPinyin = "tùzi",
        targetTranslation = "Kelinci",
        correctAnswer = "Kelinci",
        audioToSpeak = "兔子",
        pictureOptions = listOf(
            PictureOption("u115_s7_p2_q2_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u115_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u115_s7_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u115_s7_p2_q2_pc1_opt4", "Kelinci", "", R.drawable.art_child_boy, true)
        )
    ),
    Exercise(
        id = "u115_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s7_p2_m2_1", "兔子", "tùzi", "Kelinci"),
            MatchPairItem("u115_s7_p2_m2_2", "鸭子", "yāzi", "Bebek")
        )
    ),

    Exercise(
        id = "u115_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bebek",
        sentenceWithBlank = "鸭子 (________)",
        targetHanzi = "鸭子",
        targetPinyin = "yāzi",
        correctAnswer = "yazi",
        keyboardKeys = listOf("y", "a", "z", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "鸭子"
    ),

    Exercise(
        id = "u115_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "几只 鸭子 在 河里 快乐 游泳。",
        targetPinyin = "Jǐzhī yāzi zài hélǐ kuàilè yóuyǒng.",
        targetTranslation = "Beberapa ekor bebek berenang riang di sungai.",
        correctAnswer = "Beberapa ekor bebek berenang riang di sungai.",
        audioToSpeak = "几只鸭子在河里快乐游泳。",
        options = listOf(
            "Beberapa ekor bebek berenang riang di sungai.",
            "Harap serahkan tugas besok.",
            "Aku membelinya menggantikanmu.",
            "Tolong sampaikan salamku kepada orang tua."
        )
    ),

    Exercise(
        id = "u115_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小兔子 正在 草地 上 吃 萝卜。",
        targetPinyin = "Xiǎotùzi zhèngzài cǎodì shàng chī luóbo.",
        targetTranslation = "Kelinci kecil sedang makan wortel di padang rumput.",
        correctAnswer = "Kelinci kecil sedang makan wortel di padang rumput.",
        illustrationRes = 0,
        audioToSpeak = "小兔子正在草地上吃萝卜。",
        options = listOf(
            "Kelinci kecil sedang makan wortel di padang rumput.",
            "Kelinci putih kecil sangat lucu.",
            "Bebek bisa berenang.",
            "Beberapa ekor bebek berenang riang di sungai."
        )
    ),

    Exercise(
        id = "u115_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa ekor bebek berenang riang di sungai.",
        targetHanzi = "几只 鸭子 在 河里 快乐 游泳。",
        targetPinyin = "Jǐzhī yāzi zài hélǐ kuàilè yóuyǒng.",
        wordChips = listOf("几只:Jǐzhī", "在:zài", "鸭子:yāzi", "游泳。:yóuyǒng.", "快乐:kuàilè", "河里:hélǐ"),
        correctAnswer = "几只,鸭子,在,河里,快乐,游泳。",
        illustrationRes = 0,
        audioToSpeak = "几只鸭子在河里快乐游泳。"
    ),

    Exercise(
        id = "u115_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelinci kecil sedang makan wortel di padang rumput.",
        targetHanzi = "小兔子 正在 草地 上 吃 萝卜。",
        targetPinyin = "Xiǎotùzi zhèngzài cǎodì shàng chī luóbo.",
        wordChips = listOf("上:shàng", "草地:cǎodì", "正在:zhèngzài", "吃:chī", "小兔子:Xiǎotùzi", "萝卜。:luóbo."),
        correctAnswer = "小兔子,正在,草地,上,吃,萝卜。",
        audioToSpeak = "小兔子正在草地上吃萝卜。"
    )
)
