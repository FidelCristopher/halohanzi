package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 7: Enak, Restoran & Makan
 * Kosakata: 好吃 (hǎochī), 饭店 (fàndiàn), 饭 (fàn)
 */

val bab7Stage7Part1Exercises = listOf(
    Exercise(
        id = "u7_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道菜真好吃",
        targetPinyin = "Zhè dào cài zhēn hǎochī",
        targetTranslation = "Hidangan ini benar-benar enak.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好吃:hǎochī", "这:Zhè", "真:zhēn", "菜:cài", "道:dào"),
        correctAnswer = "这,道,菜,真,好吃",
        audioToSpeak = "这道菜真好吃。"
    ),
    Exercise(
        id = "u7_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去饭店吃饭",
        targetPinyin = "Wǒmen qù fàndiàn chīfàn",
        targetTranslation = "Kita pergi makan di restoran.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃饭:chīfàn", "我们:Wǒmen", "饭店:fàndiàn", "去:qù"),
        correctAnswer = "我们,去,饭店,吃饭",
        audioToSpeak = "我们去饭店吃饭。"
    ),
    Exercise(
        id = "u7_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道菜真好吃",
        targetPinyin = "Zhè dào cài zhēn hǎochī",
        targetTranslation = "Hidangan ini benar-benar enak.",
        sentenceWithBlank = "____ 道 菜 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好吃:hǎochī", "真:zhēn", "菜:cài"),
        correctAnswer = "这,好吃",
        audioToSpeak = "这道菜真好吃。"
    ),
    Exercise(
        id = "u7_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去饭店吃饭",
        targetPinyin = "Wǒmen qù fàndiàn chīfàn",
        targetTranslation = "Kita pergi makan di restoran.",
        sentenceWithBlank = "____ 去 饭店 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吃饭:chīfàn", "饭店:fàndiàn", "去:qù"),
        correctAnswer = "我们,吃饭",
        audioToSpeak = "我们去饭店吃饭。"
    ),
    Exercise(
        id = "u7_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好吃",
        targetPinyin = "hǎochī",
        targetTranslation = "enak / lezat",
        correctAnswer = "enak / lezat",
        audioToSpeak = "好吃",
        pictureOptions = listOf(
            PictureOption("u7_s7_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u7_s7_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u7_s7_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u7_s7_p1_p1_1", "enak / lezat", "", R.drawable.art_food_chinese_cuisine, true)
        )
    ),
    Exercise(
        id = "u7_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭店",
        targetPinyin = "fàndiàn",
        targetTranslation = "restoran",
        correctAnswer = "restoran",
        audioToSpeak = "饭店",
        pictureOptions = listOf(
            PictureOption("u7_s7_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u7_s7_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u7_s7_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u7_s7_p1_p2_1", "restoran", "", R.drawable.art_food_restaurant, true)
        )
    ),
    Exercise(
        id = "u7_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s7_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u7_s7_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u7_s7_p1_q3_pc1_opt4", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s7_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u7_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s7_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u7_s7_p1_q3_pc2_opt2", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s7_p1_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u7_s7_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u7_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s7_p1_q3_1", "好吃", "hǎochī", "enak / lezat"),
            MatchPairItem("u7_s7_p1_q3_2", "饭店", "fàndiàn", "restoran"),
            MatchPairItem("u7_s7_p1_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s7_p1_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "enak / lezat",
        sentenceWithBlank = "好吃 (________)",
        targetHanzi = "好吃",
        targetPinyin = "hǎochī",
        correctAnswer = "haochi",
        keyboardKeys = listOf("h", "a", "o", "c", "i", "e", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "好吃"
    ),
    Exercise(
        id = "u7_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "restoran",
        sentenceWithBlank = "饭店 (________)",
        targetHanzi = "饭店",
        targetPinyin = "fàndiàn",
        correctAnswer = "fandian",
        keyboardKeys = listOf("f", "a", "n", "d", "i", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "饭店"
    ),
    Exercise(
        id = "u7_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 道 菜 真 好吃",
        targetPinyin = "Zhè dào cài zhēn hǎochī",
        targetTranslation = "Hidangan ini benar-benar enak.",
        options = listOf(
            "Hidangan ini benar-benar enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hidangan ini benar-benar enak.",
        audioToSpeak = "这道菜真好吃。"
    ),
    Exercise(
        id = "u7_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 去 饭店 吃饭",
        targetPinyin = "Wǒmen qù fàndiàn chīfàn",
        targetTranslation = "Kita pergi makan di restoran.",
        options = listOf(
            "Kita pergi makan di restoran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita pergi makan di restoran.",
        audioToSpeak = "我们去饭店吃饭。"
    ),
    Exercise(
        id = "u7_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 道 菜 真 好吃",
        targetPinyin = "Zhè dào cài zhēn hǎochī",
        targetTranslation = "Hidangan ini benar-benar enak.",
        sentenceWithBlank = "Hidangan ini benar-benar ________.",
        options = listOf("enak", "minum", "air", "makan"),
        correctAnswer = "enak",
        audioToSpeak = "这道菜真好吃。"
    ),
    Exercise(
        id = "u7_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hidangan ini benar-benar enak.",
        targetHanzi = "这 道 菜 真 好吃",
        targetPinyin = "Zhè dào cài zhēn hǎochī",
        wordChips = listOf("好吃:hǎochī", "这:Zhè", "真:zhēn", "菜:cài", "道:dào"),
        correctAnswer = "这,道,菜,真,好吃",
        illustrationRes = 0,
        audioToSpeak = "这道菜真好吃。"
    ),
    Exercise(
        id = "u7_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kita pergi makan di restoran.",
        targetHanzi = "我们 去 饭店 吃饭",
        targetPinyin = "Wǒmen qù fàndiàn chīfàn",
        wordChips = listOf("吃饭:chīfàn", "我们:Wǒmen", "饭店:fàndiàn", "去:qù"),
        correctAnswer = "我们,去,饭店,吃饭",
        audioToSpeak = "我们去饭店吃饭。"
    )
)

val bab7Stage7Part2Exercises = listOf(
    Exercise(
        id = "u7_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭店",
        targetPinyin = "fàndiàn",
        targetTranslation = "restoran",
        correctAnswer = "restoran",
        audioToSpeak = "饭店",
        pictureOptions = listOf(
            PictureOption("u7_s7_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u7_s7_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u7_s7_p2_p1_1", "restoran", "", R.drawable.art_food_restaurant, true),
            PictureOption("u7_s7_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u7_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭",
        targetPinyin = "fàn",
        targetTranslation = "makanan / nasi",
        correctAnswer = "makanan / nasi",
        audioToSpeak = "饭",
        pictureOptions = listOf(
            PictureOption("u7_s7_p2_p2_1", "makanan / nasi", "", R.drawable.art_food_rice, true),
            PictureOption("u7_s7_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u7_s7_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u7_s7_p2_p2_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u7_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s7_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u7_s7_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u7_s7_p2_q3_pc1_opt3", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s7_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u7_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s7_p2_q3_pc2_opt2", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s7_p2_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u7_s7_p2_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u7_s7_p2_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u7_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s7_p2_q3_1", "饭店", "fàndiàn", "restoran"),
            MatchPairItem("u7_s7_p2_q3_2", "饭", "fàn", "makanan / nasi"),
            MatchPairItem("u7_s7_p2_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s7_p2_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "restoran",
        sentenceWithBlank = "饭店 (________)",
        targetHanzi = "饭店",
        targetPinyin = "fàndiàn",
        correctAnswer = "fandian",
        keyboardKeys = listOf("f", "a", "n", "d", "i", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "饭店"
    ),
    Exercise(
        id = "u7_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan / nasi",
        sentenceWithBlank = "饭 (________)",
        targetHanzi = "饭",
        targetPinyin = "fàn",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "饭"
    ),
    Exercise(
        id = "u7_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 旁边 那家 饭店 的菜很 好吃",
        targetPinyin = "Xuéxiào pángbiān nàjiā fàndiàn decàihěn hǎochī",
        targetTranslation = "Masakan di restoran sebelah sekolah itu sangat enak.",
        options = listOf(
            "Masakan di restoran sebelah sekolah itu sangat enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masakan di restoran sebelah sekolah itu sangat enak.",
        audioToSpeak = "学校旁边那家饭店的菜很好吃。"
    ),
    Exercise(
        id = "u7_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭已经 做好 了 大家 快来 吃吧",
        targetPinyin = "Fànyǐjīng zuòhǎo le dàjiā kuàilái chība",
        targetTranslation = "Makanan sudah matang, ayo semuanya cepat makan.",
        options = listOf(
            "Makanan sudah matang, ayo semuanya cepat makan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Makanan sudah matang, ayo semuanya cepat makan.",
        audioToSpeak = "饭已经做好了大家快来吃吧。"
    ),
    Exercise(
        id = "u7_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学校 旁边 那家 饭店 的菜很 好吃",
        targetPinyin = "Xuéxiào pángbiān nàjiā fàndiàn decàihěn hǎochī",
        targetTranslation = "Masakan di restoran sebelah sekolah itu sangat enak.",
        sentenceWithBlank = "Masakan di ________ sebelah sekolah itu sangat enak.",
        options = listOf("restoran", "minum", "makan", "air"),
        correctAnswer = "restoran",
        audioToSpeak = "学校旁边那家饭店的菜很好吃。"
    ),
    Exercise(
        id = "u7_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan di restoran sebelah sekolah itu sangat enak.",
        targetHanzi = "学校 旁边 那家 饭店 的菜很 好吃",
        targetPinyin = "Xuéxiào pángbiān nàjiā fàndiàn decàihěn hǎochī",
        wordChips = listOf("的菜很:decàihěn", "学校:Xuéxiào", "好吃:hǎochī", "旁边:pángbiān", "那家:nàjiā", "饭店:fàndiàn"),
        correctAnswer = "学校,旁边,那家,饭店,的菜很,好吃",
        illustrationRes = 0,
        audioToSpeak = "学校旁边那家饭店的菜很好吃。"
    ),
    Exercise(
        id = "u7_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Makanan sudah matang, ayo semuanya cepat makan.",
        targetHanzi = "饭已经 做好 了 大家 快来 吃吧",
        targetPinyin = "Fànyǐjīng zuòhǎo le dàjiā kuàilái chība",
        wordChips = listOf("快来:kuàilái", "吃吧:chība", "了:le", "大家:dàjiā", "做好:zuòhǎo", "饭已经:Fànyǐjīng"),
        correctAnswer = "饭已经,做好,了,大家,快来,吃吧",
        audioToSpeak = "饭已经做好了大家快来吃吧。"
    )
)
