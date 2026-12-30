package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage1Part1Exercises = listOf(
    Exercise(
        id = "u86_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的肚子很饿。",
        targetPinyin = "Wǒ de dùzi hěn è.",
        targetTranslation = "Perut saya sangat lapar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "的:de", "我:Wǒ", "饿。:è.", "肚子:dùzi"),
        correctAnswer = "我,的,肚子,很,饿。",
        audioToSpeak = "我的肚子很饿。"
    ),
    Exercise(
        id = "u86_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的鼻子不舒服。",
        targetPinyin = "Tā de bízi bù shūfu.",
        targetTranslation = "Hidungnya tidak nyaman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "鼻子:bízi", "不:bù", "舒服。:shūfu.", "的:de"),
        correctAnswer = "他,的,鼻子,不,舒服。",
        audioToSpeak = "他的鼻子不舒服。"
    ),
    Exercise(
        id = "u86_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的肚子很饿。",
        targetPinyin = "Wǒ de dùzi hěn è.",
        targetTranslation = "Perut saya sangat lapar.",
        sentenceWithBlank = "____ 的 肚子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "饿。:è.", "很:hěn", "的:de"),
        correctAnswer = "我,饿。",
        audioToSpeak = "我的肚子很饿。"
    ),
    Exercise(
        id = "u86_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的鼻子不舒服。",
        targetPinyin = "Tā de bízi bù shūfu.",
        targetTranslation = "Hidungnya tidak nyaman.",
        sentenceWithBlank = "____ 的 鼻子 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "舒服。:shūfu.", "鼻子:bízi", "不:bù"),
        correctAnswer = "他,舒服。",
        audioToSpeak = "他的鼻子不舒服。"
    ),
    Exercise(
        id = "u86_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼻子",
        targetPinyin = "bízi",
        targetTranslation = "Hidung",
        correctAnswer = "Hidung",
        audioToSpeak = "鼻子",
        pictureOptions = listOf(
            PictureOption("u86_s1_p1_opt1_1", "Hidung", "", R.drawable.art_body_nose, true),
            PictureOption("u86_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u86_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u86_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u86_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肚子",
        targetPinyin = "dùzi",
        targetTranslation = "Perut",
        correctAnswer = "Perut",
        audioToSpeak = "肚子",
        pictureOptions = listOf(
            PictureOption("u86_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u86_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u86_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u86_s1_p1_opt2_1", "Perut", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u86_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胳膊",
        targetPinyin = "gēbo",
        targetTranslation = "Lengan",
        correctAnswer = "Lengan",
        audioToSpeak = "胳膊",
        pictureOptions = listOf(
            PictureOption("u86_s1_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u86_s1_p1_q3_pc1_opt2", "Lengan", "", R.drawable.art_edu_study, true),
            PictureOption("u86_s1_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u86_s1_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u86_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s1_p1_m3_1", "鼻子", "bízi", "Hidung"),
            MatchPairItem("u86_s1_p1_m3_2", "肚子", "dùzi", "Perut"),
            MatchPairItem("u86_s1_p1_m3_3", "胳膊", "gēbo", "Lengan")
        )
    ),

    Exercise(
        id = "u86_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hidung",
        sentenceWithBlank = "鼻子 (________)",
        targetHanzi = "鼻子",
        targetPinyin = "bízi",
        correctAnswer = "bizi",
        keyboardKeys = listOf("b", "i", "z", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "鼻子"
    ),

    Exercise(
        id = "u86_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perut",
        sentenceWithBlank = "肚子 (________)",
        targetHanzi = "肚子",
        targetPinyin = "dùzi",
        correctAnswer = "duzi",
        keyboardKeys = listOf("d", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "肚子"
    ),

    Exercise(
        id = "u86_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 肚子 很 饿。",
        targetPinyin = "Wǒ de dùzi hěn è.",
        targetTranslation = "Perut saya sangat lapar.",
        correctAnswer = "Perut saya sangat lapar.",
        audioToSpeak = "我的肚子很饿。",
        options = listOf(
            "Perut saya sangat lapar.",
            "Kulitnya sangat bagus.",
            "Seluruh tubuh saya sangat lelah.",
            "Dia memakai satu setelan baju baru."
        )
    ),

    Exercise(
        id = "u86_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 鼻子 不 舒服。",
        targetPinyin = "Tā de bízi bù shūfu.",
        targetTranslation = "Hidungnya tidak nyaman.",
        correctAnswer = "Hidungnya tidak nyaman.",
        illustrationRes = 0,
        audioToSpeak = "他的鼻子不舒服。",
        options = listOf(
            "Hidungnya tidak nyaman.",
            "Dia memakai satu setelan baju baru.",
            "Banyak minum air baik untuk kulit.",
            "Dia terus-menerus batuk."
        )
    ),

    Exercise(
        id = "u86_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perut saya sangat lapar.",
        targetHanzi = "我 的 肚子 很 饿。",
        targetPinyin = "Wǒ de dùzi hěn è.",
        wordChips = listOf("很:hěn", "的:de", "我:Wǒ", "饿。:è.", "肚子:dùzi"),
        correctAnswer = "我,的,肚子,很,饿。",
        illustrationRes = 0,
        audioToSpeak = "我的肚子很饿。"
    ),

    Exercise(
        id = "u86_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hidungnya tidak nyaman.",
        targetHanzi = "他 的 鼻子 不 舒服。",
        targetPinyin = "Tā de bízi bù shūfu.",
        wordChips = listOf("他:Tā", "鼻子:bízi", "不:bù", "舒服。:shūfu.", "的:de"),
        correctAnswer = "他,的,鼻子,不,舒服。",
        audioToSpeak = "他的鼻子不舒服。"
    )
)

val bab86Stage1Part2Exercises = listOf(
    Exercise(
        id = "u86_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肚子",
        targetPinyin = "dùzi",
        targetTranslation = "Perut",
        correctAnswer = "Perut",
        audioToSpeak = "肚子",
        pictureOptions = listOf(
            PictureOption("u86_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u86_s1_p2_opt1_1", "Perut", "", R.drawable.art_child_boy, true),
            PictureOption("u86_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u86_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u86_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胳膊",
        targetPinyin = "gēbo",
        targetTranslation = "Lengan",
        correctAnswer = "Lengan",
        audioToSpeak = "胳膊",
        pictureOptions = listOf(
            PictureOption("u86_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u86_s1_p2_opt2_1", "Lengan", "", R.drawable.art_edu_study, true),
            PictureOption("u86_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u86_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u86_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼻子",
        targetPinyin = "bízi",
        targetTranslation = "Hidung",
        correctAnswer = "Hidung",
        audioToSpeak = "鼻子",
        pictureOptions = listOf(
            PictureOption("u86_s1_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u86_s1_p2_q3_pc1_opt3", "Hidung", "", R.drawable.art_body_nose, true),
            PictureOption("u86_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u86_s1_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u86_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s1_p2_m3_1", "鼻子", "bízi", "Hidung"),
            MatchPairItem("u86_s1_p2_m3_2", "肚子", "dùzi", "Perut"),
            MatchPairItem("u86_s1_p2_m3_3", "胳膊", "gēbo", "Lengan")
        )
    ),

    Exercise(
        id = "u86_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perut",
        sentenceWithBlank = "肚子 (________)",
        targetHanzi = "肚子",
        targetPinyin = "dùzi",
        correctAnswer = "duzi",
        keyboardKeys = listOf("d", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "肚子"
    ),

    Exercise(
        id = "u86_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lengan",
        sentenceWithBlank = "胳膊 (________)",
        targetHanzi = "胳膊",
        targetPinyin = "gēbo",
        correctAnswer = "gebo",
        keyboardKeys = listOf("g", "e", "b", "o", "a", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "胳膊"
    ),

    Exercise(
        id = "u86_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 昨天 运动， 胳膊 很 酸。",
        targetPinyin = "Wǒ zuótiān yùndòng, gēbo hěn suān.",
        targetTranslation = "Saya berolahraga kemarin, lengan saya sangat pegal.",
        correctAnswer = "Saya berolahraga kemarin, lengan saya sangat pegal.",
        audioToSpeak = "我昨天运动，胳膊很酸。",
        options = listOf(
            "Saya berolahraga kemarin, lengan saya sangat pegal.",
            "Seluruh tubuh saya sangat lelah.",
            "Dia memakai satu setelan baju baru.",
            "Banyak minum air baik untuk kulit."
        )
    ),

    Exercise(
        id = "u86_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 吃 太多， 肚子 会 疼。",
        targetPinyin = "Bié chī tàiduō, dùzi huì téng.",
        targetTranslation = "Jangan makan terlalu banyak, perut bisa sakit.",
        correctAnswer = "Jangan makan terlalu banyak, perut bisa sakit.",
        illustrationRes = 0,
        audioToSpeak = "别吃太多，肚子会疼。",
        options = listOf(
            "Jangan makan terlalu banyak, perut bisa sakit.",
            "Banyak minum air baik untuk kulit.",
            "Dia terus-menerus batuk.",
            "Tarik napas dalam-dalam."
        )
    ),

    Exercise(
        id = "u86_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya berolahraga kemarin, lengan saya sangat pegal.",
        targetHanzi = "我 昨天 运动， 胳膊 很 酸。",
        targetPinyin = "Wǒ zuótiān yùndòng, gēbo hěn suān.",
        wordChips = listOf("很:hěn", "酸。:suān.", "我:Wǒ", "运动，:yùndòng,", "胳膊:gēbo", "昨天:zuótiān"),
        correctAnswer = "我,昨天,运动，,胳膊,很,酸。",
        illustrationRes = 0,
        audioToSpeak = "我昨天运动，胳膊很酸。"
    ),

    Exercise(
        id = "u86_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan makan terlalu banyak, perut bisa sakit.",
        targetHanzi = "别 吃 太多， 肚子 会 疼。",
        targetPinyin = "Bié chī tàiduō, dùzi huì téng.",
        wordChips = listOf("吃:chī", "肚子:dùzi", "会:huì", "疼。:téng.", "太多，:tàiduō,", "别:Bié"),
        correctAnswer = "别,吃,太多，,肚子,会,疼。",
        audioToSpeak = "别吃太多，肚子会疼。"
    )
)
