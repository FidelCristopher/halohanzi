package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab70Stage7Part1Exercises = listOf(
    Exercise(
        id = "u70_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们坐大巴去。",
        targetPinyin = "Wǒmen zuò dàbā qù.",
        targetTranslation = "Kita pergi naik bus besar.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("坐:zuò", "我们:Wǒmen", "大巴:dàbā", "去。:qù."),
        correctAnswer = "我们,坐,大巴,去。",
        audioToSpeak = "我们坐大巴去。"
    ),
    Exercise(
        id = "u70_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这用来写字。",
        targetPinyin = "Zhè yònglái xiězì.",
        targetTranslation = "Ini digunakan untuk menulis.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("用来:yònglái", "这:Zhè", "写字。:xiězì."),
        correctAnswer = "这,用来,写字。",
        audioToSpeak = "这用来写字。"
    ),
    Exercise(
        id = "u70_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们坐大巴去。",
        targetPinyin = "Wǒmen zuò dàbā qù.",
        targetTranslation = "Kita pergi naik bus besar.",
        sentenceWithBlank = "____ 坐 大巴 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "去。:qù.", "坐:zuò", "大巴:dàbā"),
        correctAnswer = "我们,去。",
        audioToSpeak = "我们坐大巴去。"
    ),
    Exercise(
        id = "u70_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这用来写字。",
        targetPinyin = "Zhè yònglái xiězì.",
        targetTranslation = "Ini digunakan untuk menulis.",
        sentenceWithBlank = "____ 用来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "写字。:xiězì.", "用来:yònglái", "坐:zuò"),
        correctAnswer = "这,写字。",
        audioToSpeak = "这用来写字。"
    ),
    Exercise(
        id = "u70_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大巴",
        targetPinyin = "dàbā",
        targetTranslation = "Bus besar",
        correctAnswer = "Bus besar",
        audioToSpeak = "大巴",
        pictureOptions = listOf(
            PictureOption("u70_s7_p1_opt1_1", "Bus besar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u70_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u70_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u70_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u70_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用来",
        targetPinyin = "yònglái",
        targetTranslation = "Digunakan untuk",
        correctAnswer = "Digunakan untuk",
        audioToSpeak = "用来",
        pictureOptions = listOf(
            PictureOption("u70_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u70_s7_p1_opt2_1", "Digunakan untuk", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u70_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u70_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u70_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s7_p1_m3_1", "大巴", "dàbā", "Bus besar"),
            MatchPairItem("u70_s7_p1_m3_2", "用来", "yònglái", "Digunakan untuk")
        )
    ),

    Exercise(
        id = "u70_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bus besar",
        sentenceWithBlank = "大巴 (________)",
        targetHanzi = "大巴",
        targetPinyin = "dàbā",
        correctAnswer = "daba",
        keyboardKeys = listOf("d", "a", "b", "e", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大巴"
    ),

    Exercise(
        id = "u70_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Digunakan untuk",
        sentenceWithBlank = "用来 (________)",
        targetHanzi = "用来",
        targetPinyin = "yònglái",
        correctAnswer = "yonglai",
        keyboardKeys = listOf("y", "o", "n", "g", "l", "a", "i", "e", "u", "h", "s", "t"),
        audioToSpeak = "用来"
    ),

    Exercise(
        id = "u70_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 坐 大巴 去。",
        targetPinyin = "Wǒmen zuò dàbā qù.",
        targetTranslation = "Kita pergi naik bus besar.",
        correctAnswer = "Kita pergi naik bus besar.",
        audioToSpeak = "我们坐大巴去。",
        options = listOf(
            "Kita pergi naik bus besar.",
            "Makanan di kantin sekolah sangat enak.",
            "Di toko ada banyak pelanggan.",
            "Apakah kamu anggota member?"
        )
    ),

    Exercise(
        id = "u70_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 用来 写字。",
        targetPinyin = "Zhè yònglái xiězì.",
        targetTranslation = "Ini digunakan untuk menulis.",
        correctAnswer = "Ini digunakan untuk menulis.",
        illustrationRes = 0,
        audioToSpeak = "这用来写字。",
        options = listOf(
            "Ini digunakan untuk menulis.",
            "Tempat ini sangat layak untuk dikunjungi.",
            "Kita pergi naik bus besar.",
            "Bus wisata menunggu kita di depan pintu."
        )
    ),

    Exercise(
        id = "u70_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita pergi naik bus besar.",
        targetHanzi = "我们 坐 大巴 去。",
        targetPinyin = "Wǒmen zuò dàbā qù.",
        wordChips = listOf("坐:zuò", "我们:Wǒmen", "大巴:dàbā", "去。:qù."),
        correctAnswer = "我们,坐,大巴,去。",
        illustrationRes = 0,
        audioToSpeak = "我们坐大巴去。"
    ),

    Exercise(
        id = "u70_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini digunakan untuk menulis.",
        targetHanzi = "这 用来 写字。",
        targetPinyin = "Zhè yònglái xiězì.",
        wordChips = listOf("用来:yònglái", "这:Zhè", "写字。:xiězì."),
        correctAnswer = "这,用来,写字。",
        audioToSpeak = "这用来写字。"
    )
)

val bab70Stage7Part2Exercises = listOf(
    Exercise(
        id = "u70_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用来",
        targetPinyin = "yònglái",
        targetTranslation = "Digunakan untuk",
        correctAnswer = "Digunakan untuk",
        audioToSpeak = "用来",
        pictureOptions = listOf(
            PictureOption("u70_s7_p2_opt1_1", "Digunakan untuk", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u70_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u70_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u70_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u70_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大巴",
        targetPinyin = "dàbā",
        targetTranslation = "Bus besar",
        correctAnswer = "Bus besar",
        audioToSpeak = "大巴",
        pictureOptions = listOf(
            PictureOption("u70_s7_p2_q2_pc1_opt3", "Bus besar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u70_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u70_s7_p2_q2_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u70_s7_p2_q2_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u70_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s7_p2_m2_1", "大巴", "dàbā", "Bus besar"),
            MatchPairItem("u70_s7_p2_m2_2", "用来", "yònglái", "Digunakan untuk")
        )
    ),

    Exercise(
        id = "u70_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Digunakan untuk",
        sentenceWithBlank = "用来 (________)",
        targetHanzi = "用来",
        targetPinyin = "yònglái",
        correctAnswer = "yonglai",
        keyboardKeys = listOf("y", "o", "n", "g", "l", "a", "i", "e", "u", "h", "s", "t"),
        audioToSpeak = "用来"
    ),

    Exercise(
        id = "u70_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "旅游 大巴 在 门口 等 我们。",
        targetPinyin = "Lǚyóu dàbā zài ménkǒu děng wǒmen.",
        targetTranslation = "Bus wisata menunggu kita di depan pintu.",
        correctAnswer = "Bus wisata menunggu kita di depan pintu.",
        audioToSpeak = "旅游大巴在门口等我们。",
        options = listOf(
            "Bus wisata menunggu kita di depan pintu.",
            "Di toko ada banyak pelanggan.",
            "Apakah kamu anggota member?",
            "Pelayanan para staf sangat baik."
        )
    ),

    Exercise(
        id = "u70_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这间 房间 用来 开会 很 合适。",
        targetPinyin = "Zhèjiān fángjiān yònglái kāihuì hěn héshì.",
        targetTranslation = "Ruangan ini sangat cocok digunakan untuk rapat.",
        correctAnswer = "Ruangan ini sangat cocok digunakan untuk rapat.",
        illustrationRes = 0,
        audioToSpeak = "这间房间用来开会很合适。",
        options = listOf(
            "Ruangan ini sangat cocok digunakan untuk rapat.",
            "Kita pergi naik bus besar.",
            "Ini digunakan untuk menulis.",
            "Bus wisata menunggu kita di depan pintu."
        )
    ),

    Exercise(
        id = "u70_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bus wisata menunggu kita di depan pintu.",
        targetHanzi = "旅游 大巴 在 门口 等 我们。",
        targetPinyin = "Lǚyóu dàbā zài ménkǒu děng wǒmen.",
        wordChips = listOf("我们。:wǒmen.", "旅游:Lǚyóu", "门口:ménkǒu", "在:zài", "等:děng", "大巴:dàbā"),
        correctAnswer = "旅游,大巴,在,门口,等,我们。",
        illustrationRes = 0,
        audioToSpeak = "旅游大巴在门口等我们。"
    ),

    Exercise(
        id = "u70_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ruangan ini sangat cocok digunakan untuk rapat.",
        targetHanzi = "这间 房间 用来 开会 很 合适。",
        targetPinyin = "Zhèjiān fángjiān yònglái kāihuì hěn héshì.",
        wordChips = listOf("用来:yònglái", "很:hěn", "开会:kāihuì", "这间:Zhèjiān", "合适。:héshì.", "房间:fángjiān"),
        correctAnswer = "这间,房间,用来,开会,很,合适。",
        audioToSpeak = "这间房间用来开会很合适。"
    )
)
