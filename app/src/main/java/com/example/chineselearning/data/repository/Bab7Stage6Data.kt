package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 6: Buah & Apel
 * Kosakata: 水果 (shuǐguǒ), 苹果 (píngguǒ)
 */

val bab7Stage6Part1Exercises = listOf(
    Exercise(
        id = "u7_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多吃新鲜水果",
        targetPinyin = "Duō chī xīnxiān shuǐguǒ",
        targetTranslation = "Banyak makan buah segar.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新鲜:xīnxiān", "水果:shuǐguǒ", "多:Duō", "吃:chī"),
        correctAnswer = "多,吃,新鲜,水果",
        audioToSpeak = "多吃新鲜水果。"
    ),
    Exercise(
        id = "u7_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个苹果很甜",
        targetPinyin = "Zhè gè píngguǒ hěn tián",
        targetTranslation = "Apel ini sangat manis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "苹果:píngguǒ", "个:gè", "这:Zhè", "甜:tián"),
        correctAnswer = "这,个,苹果,很,甜",
        audioToSpeak = "这个苹果很甜。"
    ),
    Exercise(
        id = "u7_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多吃新鲜水果",
        targetPinyin = "Duō chī xīnxiān shuǐguǒ",
        targetTranslation = "Banyak makan buah segar.",
        sentenceWithBlank = "____ 吃 新鲜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "水果:shuǐguǒ", "新鲜:xīnxiān", "吃:chī"),
        correctAnswer = "多,水果",
        audioToSpeak = "多吃新鲜水果。"
    ),
    Exercise(
        id = "u7_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个苹果很甜",
        targetPinyin = "Zhè gè píngguǒ hěn tián",
        targetTranslation = "Apel ini sangat manis.",
        sentenceWithBlank = "____ 个 苹果 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "甜:tián", "很:hěn", "苹果:píngguǒ"),
        correctAnswer = "这,甜",
        audioToSpeak = "这个苹果很甜。"
    ),
    Exercise(
        id = "u7_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水果",
        targetPinyin = "shuǐguǒ",
        targetTranslation = "buah-buahan",
        correctAnswer = "buah-buahan",
        audioToSpeak = "水果",
        pictureOptions = listOf(
            PictureOption("u7_s6_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u7_s6_p1_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u7_s6_p1_p1_1", "buah-buahan", "", R.drawable.art_food_tomato, true),
            PictureOption("u7_s6_p1_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u7_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "苹果",
        targetPinyin = "píngguǒ",
        targetTranslation = "apel",
        correctAnswer = "apel",
        audioToSpeak = "苹果",
        pictureOptions = listOf(
            PictureOption("u7_s6_p1_p2_1", "apel", "", R.drawable.art_food_tomato, true),
            PictureOption("u7_s6_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u7_s6_p1_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u7_s6_p1_p2_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u7_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s6_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u7_s6_p1_q3_pc1_opt4", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s6_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u7_s6_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u7_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s6_p1_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u7_s6_p1_q3_pc2_opt1", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s6_p1_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u7_s6_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u7_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s6_p1_q3_1", "水果", "shuǐguǒ", "buah-buahan"),
            MatchPairItem("u7_s6_p1_q3_2", "苹果", "píngguǒ", "apel"),
            MatchPairItem("u7_s6_p1_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s6_p1_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah-buahan",
        sentenceWithBlank = "水果 (________)",
        targetHanzi = "水果",
        targetPinyin = "shuǐguǒ",
        correctAnswer = "shuiguo",
        keyboardKeys = listOf("s", "h", "u", "i", "g", "o", "a", "e", "b", "d", "j", "l"),
        audioToSpeak = "水果"
    ),
    Exercise(
        id = "u7_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apel",
        sentenceWithBlank = "苹果 (________)",
        targetHanzi = "苹果",
        targetPinyin = "píngguǒ",
        correctAnswer = "pingguo",
        keyboardKeys = listOf("p", "i", "n", "g", "u", "o", "a", "e", "b", "d", "h", "j"),
        audioToSpeak = "苹果"
    ),
    Exercise(
        id = "u7_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 吃 新鲜 水果",
        targetPinyin = "Duō chī xīnxiān shuǐguǒ",
        targetTranslation = "Banyak makan buah segar.",
        options = listOf(
            "Banyak makan buah segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak makan buah segar.",
        audioToSpeak = "多吃新鲜水果。"
    ),
    Exercise(
        id = "u7_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 苹果 很 甜",
        targetPinyin = "Zhè gè píngguǒ hěn tián",
        targetTranslation = "Apel ini sangat manis.",
        options = listOf(
            "Apel ini sangat manis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apel ini sangat manis.",
        audioToSpeak = "这个苹果很甜。"
    ),
    Exercise(
        id = "u7_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "多 吃 新鲜 水果",
        targetPinyin = "Duō chī xīnxiān shuǐguǒ",
        targetTranslation = "Banyak makan buah segar.",
        sentenceWithBlank = "Arti dari 「水果」 adalah ________.",
        options = listOf("air", "minum", "buah-buahan", "makan"),
        correctAnswer = "buah-buahan",
        audioToSpeak = "多吃新鲜水果。"
    ),
    Exercise(
        id = "u7_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak makan buah segar.",
        targetHanzi = "多 吃 新鲜 水果",
        targetPinyin = "Duō chī xīnxiān shuǐguǒ",
        wordChips = listOf("新鲜:xīnxiān", "水果:shuǐguǒ", "多:Duō", "吃:chī"),
        correctAnswer = "多,吃,新鲜,水果",
        illustrationRes = 0,
        audioToSpeak = "多吃新鲜水果。"
    ),
    Exercise(
        id = "u7_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apel ini sangat manis.",
        targetHanzi = "这 个 苹果 很 甜",
        targetPinyin = "Zhè gè píngguǒ hěn tián",
        wordChips = listOf("很:hěn", "苹果:píngguǒ", "个:gè", "这:Zhè", "甜:tián"),
        correctAnswer = "这,个,苹果,很,甜",
        audioToSpeak = "这个苹果很甜。"
    )
)

val bab7Stage6Part2Exercises = listOf(
    Exercise(
        id = "u7_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水果",
        targetPinyin = "shuǐguǒ",
        targetTranslation = "buah-buahan",
        correctAnswer = "buah-buahan",
        audioToSpeak = "水果",
        pictureOptions = listOf(
            PictureOption("u7_s6_p2_p1_1", "buah-buahan", "", R.drawable.art_food_tomato, true),
            PictureOption("u7_s6_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u7_s6_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u7_s6_p2_p1_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u7_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "苹果",
        targetPinyin = "píngguǒ",
        targetTranslation = "apel",
        correctAnswer = "apel",
        audioToSpeak = "苹果",
        pictureOptions = listOf(
            PictureOption("u7_s6_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u7_s6_p2_p2_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u7_s6_p2_p2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u7_s6_p2_p2_1", "apel", "", R.drawable.art_food_tomato, true)
        )
    ),
    Exercise(
        id = "u7_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s6_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u7_s6_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u7_s6_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u7_s6_p2_q3_pc1_opt2", "makan", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u7_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s6_p2_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u7_s6_p2_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u7_s6_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u7_s6_p2_q3_pc2_opt1", "minum", "", R.drawable.art_action_drink, true)
        )
    ),
    Exercise(
        id = "u7_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s6_p2_q3_1", "水果", "shuǐguǒ", "buah-buahan"),
            MatchPairItem("u7_s6_p2_q3_2", "苹果", "píngguǒ", "apel"),
            MatchPairItem("u7_s6_p2_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s6_p2_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah-buahan",
        sentenceWithBlank = "水果 (________)",
        targetHanzi = "水果",
        targetPinyin = "shuǐguǒ",
        correctAnswer = "shuiguo",
        keyboardKeys = listOf("s", "h", "u", "i", "g", "o", "a", "e", "b", "d", "j", "l"),
        audioToSpeak = "水果"
    ),
    Exercise(
        id = "u7_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apel",
        sentenceWithBlank = "苹果 (________)",
        targetHanzi = "苹果",
        targetPinyin = "píngguǒ",
        correctAnswer = "pingguo",
        keyboardKeys = listOf("p", "i", "n", "g", "u", "o", "a", "e", "b", "d", "h", "j"),
        audioToSpeak = "苹果"
    ),
    Exercise(
        id = "u7_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我去 超市 买了 一些 新鲜 水果",
        targetPinyin = "Wǒqù chāoshì mǎile yìxiē xīnxiān shuǐguǒ",
        targetTranslation = "Saya pergi ke supermarket membeli beberapa buah segar.",
        options = listOf(
            "Saya pergi ke supermarket membeli beberapa buah segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya pergi ke supermarket membeli beberapa buah segar.",
        audioToSpeak = "我去超市买了一些新鲜水果。"
    ),
    Exercise(
        id = "u7_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭后 吃一个 苹果 对 身体 很好",
        targetPinyin = "Fànhòu chīyígè píngguǒ duì shēntǐ hěnhǎo",
        targetTranslation = "Makan sebutir apel setelah makan sangat baik untuk tubuh.",
        options = listOf(
            "Makan sebutir apel setelah makan sangat baik untuk tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Makan sebutir apel setelah makan sangat baik untuk tubuh.",
        audioToSpeak = "饭后吃一个苹果对身体很好。"
    ),
    Exercise(
        id = "u7_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我去 超市 买了 一些 新鲜 水果",
        targetPinyin = "Wǒqù chāoshì mǎile yìxiē xīnxiān shuǐguǒ",
        targetTranslation = "Saya pergi ke supermarket membeli beberapa buah segar.",
        sentenceWithBlank = "Arti dari 「水果」 adalah ________.",
        options = listOf("makan", "air", "minum", "buah-buahan"),
        correctAnswer = "buah-buahan",
        audioToSpeak = "我去超市买了一些新鲜水果。"
    ),
    Exercise(
        id = "u7_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi ke supermarket membeli beberapa buah segar.",
        targetHanzi = "我去 超市 买了 一些 新鲜 水果",
        targetPinyin = "Wǒqù chāoshì mǎile yìxiē xīnxiān shuǐguǒ",
        wordChips = listOf("买了:mǎile", "水果:shuǐguǒ", "新鲜:xīnxiān", "一些:yìxiē", "超市:chāoshì", "我去:Wǒqù"),
        correctAnswer = "我去,超市,买了,一些,新鲜,水果",
        illustrationRes = 0,
        audioToSpeak = "我去超市买了一些新鲜水果。"
    ),
    Exercise(
        id = "u7_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Makan sebutir apel setelah makan sangat baik untuk tubuh.",
        targetHanzi = "饭后 吃一个 苹果 对 身体 很好",
        targetPinyin = "Fànhòu chīyígè píngguǒ duì shēntǐ hěnhǎo",
        wordChips = listOf("身体:shēntǐ", "饭后:Fànhòu", "对:duì", "吃一个:chīyígè", "苹果:píngguǒ", "很好:hěnhǎo"),
        correctAnswer = "饭后,吃一个,苹果,对,身体,很好",
        audioToSpeak = "饭后吃一个苹果对身体很好。"
    )
)
