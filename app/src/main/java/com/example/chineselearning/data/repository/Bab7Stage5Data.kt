package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 5: Telur & Masakan
 * Kosakata: 鸡蛋 (jīdàn), 菜 (cài)
 */

val bab7Stage5Part1Exercises = listOf(
    Exercise(
        id = "u7_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天吃个鸡蛋",
        targetPinyin = "Wǒ měitiān chī gè jīdàn",
        targetTranslation = "Saya setiap hari makan sebutir telur.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("每天:měitiān", "鸡蛋:jīdàn", "个:gè", "我:Wǒ", "吃:chī"),
        correctAnswer = "我,每天,吃,个,鸡蛋",
        audioToSpeak = "我每天吃个鸡蛋。"
    ),
    Exercise(
        id = "u7_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天的菜真丰富",
        targetPinyin = "Jīntiān de cài zhēn fēngfù",
        targetTranslation = "Masakan hari ini benar-benar beragam.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "菜:cài", "丰富:fēngfù", "今天:Jīntiān", "真:zhēn"),
        correctAnswer = "今天,的,菜,真,丰富",
        audioToSpeak = "今天的菜真丰富。"
    ),
    Exercise(
        id = "u7_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天吃个鸡蛋",
        targetPinyin = "Wǒ měitiān chī gè jīdàn",
        targetTranslation = "Saya setiap hari makan sebutir telur.",
        sentenceWithBlank = "____ 每天 吃 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "鸡蛋:jīdàn", "每天:měitiān", "个:gè"),
        correctAnswer = "我,鸡蛋",
        audioToSpeak = "我每天吃个鸡蛋。"
    ),
    Exercise(
        id = "u7_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天的菜真丰富",
        targetPinyin = "Jīntiān de cài zhēn fēngfù",
        targetTranslation = "Masakan hari ini benar-benar beragam.",
        sentenceWithBlank = "____ 的 菜 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "丰富:fēngfù", "的:de", "菜:cài"),
        correctAnswer = "今天,丰富",
        audioToSpeak = "今天的菜真丰富。"
    ),
    Exercise(
        id = "u7_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸡蛋",
        targetPinyin = "jīdàn",
        targetTranslation = "telur ayam",
        correctAnswer = "telur ayam",
        audioToSpeak = "鸡蛋",
        pictureOptions = listOf(
            PictureOption("u7_s5_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u7_s5_p1_p1_1", "telur ayam", "", R.drawable.art_nature_bird, true),
            PictureOption("u7_s5_p1_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u7_s5_p1_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u7_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "菜",
        targetPinyin = "cài",
        targetTranslation = "masakan / sayur",
        correctAnswer = "masakan / sayur",
        audioToSpeak = "菜",
        pictureOptions = listOf(
            PictureOption("u7_s5_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u7_s5_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u7_s5_p1_p2_1", "masakan / sayur", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u7_s5_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u7_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s5_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u7_s5_p1_q3_pc1_opt3", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s5_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u7_s5_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u7_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s5_p1_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u7_s5_p1_q3_pc2_opt1", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s5_p1_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u7_s5_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u7_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s5_p1_q3_1", "鸡蛋", "jīdàn", "telur ayam"),
            MatchPairItem("u7_s5_p1_q3_2", "菜", "cài", "masakan / sayur"),
            MatchPairItem("u7_s5_p1_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s5_p1_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "telur ayam",
        sentenceWithBlank = "鸡蛋 (________)",
        targetHanzi = "鸡蛋",
        targetPinyin = "jīdàn",
        correctAnswer = "jidan",
        keyboardKeys = listOf("j", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "l"),
        audioToSpeak = "鸡蛋"
    ),
    Exercise(
        id = "u7_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masakan / sayur",
        sentenceWithBlank = "菜 (________)",
        targetHanzi = "菜",
        targetPinyin = "cài",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "菜"
    ),
    Exercise(
        id = "u7_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 吃 个 鸡蛋",
        targetPinyin = "Wǒ měitiān chī gè jīdàn",
        targetTranslation = "Saya setiap hari makan sebutir telur.",
        options = listOf(
            "Saya setiap hari makan sebutir telur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap hari makan sebutir telur.",
        audioToSpeak = "我每天吃个鸡蛋。"
    ),
    Exercise(
        id = "u7_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 菜 真 丰富",
        targetPinyin = "Jīntiān de cài zhēn fēngfù",
        targetTranslation = "Masakan hari ini benar-benar beragam.",
        options = listOf(
            "Masakan hari ini benar-benar beragam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masakan hari ini benar-benar beragam.",
        audioToSpeak = "今天的菜真丰富。"
    ),
    Exercise(
        id = "u7_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 每天 吃 个 鸡蛋",
        targetPinyin = "Wǒ měitiān chī gè jīdàn",
        targetTranslation = "Saya setiap hari makan sebutir telur.",
        sentenceWithBlank = "Arti dari 「鸡蛋」 adalah ________.",
        options = listOf("makan", "air", "telur ayam", "minum"),
        correctAnswer = "telur ayam",
        audioToSpeak = "我每天吃个鸡蛋。"
    ),
    Exercise(
        id = "u7_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap hari makan sebutir telur.",
        targetHanzi = "我 每天 吃 个 鸡蛋",
        targetPinyin = "Wǒ měitiān chī gè jīdàn",
        wordChips = listOf("每天:měitiān", "鸡蛋:jīdàn", "个:gè", "我:Wǒ", "吃:chī"),
        correctAnswer = "我,每天,吃,个,鸡蛋",
        illustrationRes = 0,
        audioToSpeak = "我每天吃个鸡蛋。"
    ),
    Exercise(
        id = "u7_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Masakan hari ini benar-benar beragam.",
        targetHanzi = "今天 的 菜 真 丰富",
        targetPinyin = "Jīntiān de cài zhēn fēngfù",
        wordChips = listOf("的:de", "菜:cài", "丰富:fēngfù", "今天:Jīntiān", "真:zhēn"),
        correctAnswer = "今天,的,菜,真,丰富",
        audioToSpeak = "今天的菜真丰富。"
    )
)

val bab7Stage5Part2Exercises = listOf(
    Exercise(
        id = "u7_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸡蛋",
        targetPinyin = "jīdàn",
        targetTranslation = "telur ayam",
        correctAnswer = "telur ayam",
        audioToSpeak = "鸡蛋",
        pictureOptions = listOf(
            PictureOption("u7_s5_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u7_s5_p2_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u7_s5_p2_p1_1", "telur ayam", "", R.drawable.art_nature_bird, true),
            PictureOption("u7_s5_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u7_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "菜",
        targetPinyin = "cài",
        targetTranslation = "masakan / sayur",
        correctAnswer = "masakan / sayur",
        audioToSpeak = "菜",
        pictureOptions = listOf(
            PictureOption("u7_s5_p2_p2_1", "masakan / sayur", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u7_s5_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u7_s5_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u7_s5_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u7_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s5_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u7_s5_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u7_s5_p2_q3_pc1_opt3", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s5_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u7_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s5_p2_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u7_s5_p2_q3_pc2_opt3", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s5_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u7_s5_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u7_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s5_p2_q3_1", "鸡蛋", "jīdàn", "telur ayam"),
            MatchPairItem("u7_s5_p2_q3_2", "菜", "cài", "masakan / sayur"),
            MatchPairItem("u7_s5_p2_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s5_p2_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "telur ayam",
        sentenceWithBlank = "鸡蛋 (________)",
        targetHanzi = "鸡蛋",
        targetPinyin = "jīdàn",
        correctAnswer = "jidan",
        keyboardKeys = listOf("j", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "l"),
        audioToSpeak = "鸡蛋"
    ),
    Exercise(
        id = "u7_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masakan / sayur",
        sentenceWithBlank = "菜 (________)",
        targetHanzi = "菜",
        targetPinyin = "cài",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "菜"
    ),
    Exercise(
        id = "u7_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早饭 吃一 个煮 鸡蛋 很有 营养",
        targetPinyin = "Zǎofàn chīyí gèzhǔ jīdàn hěnyǒu yíngyǎng",
        targetTranslation = "Sarapan sebutir telur rebus sangat bergizi.",
        options = listOf(
            "Sarapan sebutir telur rebus sangat bergizi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sarapan sebutir telur rebus sangat bergizi.",
        audioToSpeak = "早饭吃一个煮鸡蛋很有营养。"
    ),
    Exercise(
        id = "u7_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我很 喜欢吃 妈妈 做的 印尼 菜",
        targetPinyin = "Wǒhěn xǐhuanchī māma zuòde Yìnní cài",
        targetTranslation = "Saya sangat suka makan masakan Indonesia buatan ibu.",
        options = listOf(
            "Saya sangat suka makan masakan Indonesia buatan ibu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat suka makan masakan Indonesia buatan ibu.",
        audioToSpeak = "我很喜欢吃妈妈做的印尼菜。"
    ),
    Exercise(
        id = "u7_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早饭 吃一 个煮 鸡蛋 很有 营养",
        targetPinyin = "Zǎofàn chīyí gèzhǔ jīdàn hěnyǒu yíngyǎng",
        targetTranslation = "Sarapan sebutir telur rebus sangat bergizi.",
        sentenceWithBlank = "Arti dari 「鸡蛋」 adalah ________.",
        options = listOf("telur ayam", "air", "makan", "minum"),
        correctAnswer = "telur ayam",
        audioToSpeak = "早饭吃一个煮鸡蛋很有营养。"
    ),
    Exercise(
        id = "u7_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sarapan sebutir telur rebus sangat bergizi.",
        targetHanzi = "早饭 吃一 个煮 鸡蛋 很有 营养",
        targetPinyin = "Zǎofàn chīyí gèzhǔ jīdàn hěnyǒu yíngyǎng",
        wordChips = listOf("营养:yíngyǎng", "早饭:Zǎofàn", "个煮:gèzhǔ", "很有:hěnyǒu", "鸡蛋:jīdàn", "吃一:chīyí"),
        correctAnswer = "早饭,吃一,个煮,鸡蛋,很有,营养",
        illustrationRes = 0,
        audioToSpeak = "早饭吃一个煮鸡蛋很有营养。"
    ),
    Exercise(
        id = "u7_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sangat suka makan masakan Indonesia buatan ibu.",
        targetHanzi = "我很 喜欢吃 妈妈 做的 印尼 菜",
        targetPinyin = "Wǒhěn xǐhuanchī māma zuòde Yìnní cài",
        wordChips = listOf("印尼:Yìnní", "菜:cài", "喜欢吃:xǐhuanchī", "做的:zuòde", "妈妈:māma", "我很:Wǒhěn"),
        correctAnswer = "我很,喜欢吃,妈妈,做的,印尼,菜",
        audioToSpeak = "我很喜欢吃妈妈做的印尼菜。"
    )
)
