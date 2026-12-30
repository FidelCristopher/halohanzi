package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab67Stage7Part1Exercises = listOf(
    Exercise(
        id = "u67_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请大家排队。",
        targetPinyin = "Qǐng dàjiā páiduì.",
        targetTranslation = "Mohon semuanya mengantre.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大家:dàjiā", "请:Qǐng", "排队。:páiduì."),
        correctAnswer = "请,大家,排队。",
        audioToSpeak = "请大家排队。"
    ),
    Exercise(
        id = "u67_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我晚上有约会。",
        targetPinyin = "Wǒ wǎnshang yǒu yuēhuì.",
        targetTranslation = "Saya ada janji temu malam ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("晚上:wǎnshang", "有:yǒu", "我:Wǒ", "约会。:yuēhuì."),
        correctAnswer = "我,晚上,有,约会。",
        audioToSpeak = "我晚上有约会。"
    ),
    Exercise(
        id = "u67_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请大家排队。",
        targetPinyin = "Qǐng dàjiā páiduì.",
        targetTranslation = "Mohon semuanya mengantre.",
        sentenceWithBlank = "____ 大家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "排队。:páiduì.", "大家:dàjiā", "晚上:wǎnshang"),
        correctAnswer = "请,排队。",
        audioToSpeak = "请大家排队。"
    ),
    Exercise(
        id = "u67_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我晚上有约会。",
        targetPinyin = "Wǒ wǎnshang yǒu yuēhuì.",
        targetTranslation = "Saya ada janji temu malam ini.",
        sentenceWithBlank = "____ 晚上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "约会。:yuēhuì.", "晚上:wǎnshang", "有:yǒu"),
        correctAnswer = "我,约会。",
        audioToSpeak = "我晚上有约会。"
    ),
    Exercise(
        id = "u67_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排队",
        targetPinyin = "páiduì",
        targetTranslation = "Mengantre / berbaris",
        correctAnswer = "Mengantre / berbaris",
        audioToSpeak = "排队",
        pictureOptions = listOf(
            PictureOption("u67_s7_p1_opt1_1", "Mengantre / berbaris", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u67_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u67_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u67_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u67_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约会",
        targetPinyin = "yuēhuì",
        targetTranslation = "Janji temu / kencan",
        correctAnswer = "Janji temu / kencan",
        audioToSpeak = "约会",
        pictureOptions = listOf(
            PictureOption("u67_s7_p1_opt2_1", "Janji temu / kencan", "", R.drawable.art_social_party, true),
            PictureOption("u67_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u67_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u67_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u67_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s7_p1_m3_1", "排队", "páiduì", "Mengantre / berbaris"),
            MatchPairItem("u67_s7_p1_m3_2", "约会", "yuēhuì", "Janji temu / kencan")
        )
    ),

    Exercise(
        id = "u67_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengantre / berbaris",
        sentenceWithBlank = "排队 (________)",
        targetHanzi = "排队",
        targetPinyin = "páiduì",
        correctAnswer = "paidui",
        keyboardKeys = listOf("p", "a", "i", "d", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "排队"
    ),

    Exercise(
        id = "u67_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Janji temu / kencan",
        sentenceWithBlank = "约会 (________)",
        targetHanzi = "约会",
        targetPinyin = "yuēhuì",
        correctAnswer = "yuehui",
        keyboardKeys = listOf("y", "u", "e", "h", "i", "a", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "约会"
    ),

    Exercise(
        id = "u67_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 排队。",
        targetPinyin = "Qǐng dàjiā páiduì.",
        targetTranslation = "Mohon semuanya mengantre.",
        correctAnswer = "Mohon semuanya mengantre.",
        audioToSpeak = "请大家排队。",
        options = listOf(
            "Mohon semuanya mengantre.",
            "Dia setiap hari mengumpulkan tugas tepat waktu.",
            "Saya sangat mendukungmu.",
            "Kami memiliki tujuan bersama."
        )
    ),

    Exercise(
        id = "u67_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 晚上 有 约会。",
        targetPinyin = "Wǒ wǎnshang yǒu yuēhuì.",
        targetTranslation = "Saya ada janji temu malam ini.",
        correctAnswer = "Saya ada janji temu malam ini.",
        illustrationRes = 0,
        audioToSpeak = "我晚上有约会。",
        options = listOf(
            "Saya ada janji temu malam ini.",
            "Perusahaan mengeluarkan sebuah pengumuman baru.",
            "Mohon semuanya mengantre.",
            "Orang-orang yang membeli kopi sedang mengantre."
        )
    ),

    Exercise(
        id = "u67_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon semuanya mengantre.",
        targetHanzi = "请 大家 排队。",
        targetPinyin = "Qǐng dàjiā páiduì.",
        wordChips = listOf("大家:dàjiā", "请:Qǐng", "排队。:páiduì."),
        correctAnswer = "请,大家,排队。",
        illustrationRes = 0,
        audioToSpeak = "请大家排队。"
    ),

    Exercise(
        id = "u67_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ada janji temu malam ini.",
        targetHanzi = "我 晚上 有 约会。",
        targetPinyin = "Wǒ wǎnshang yǒu yuēhuì.",
        wordChips = listOf("晚上:wǎnshang", "有:yǒu", "我:Wǒ", "约会。:yuēhuì."),
        correctAnswer = "我,晚上,有,约会。",
        audioToSpeak = "我晚上有约会。"
    )
)

val bab67Stage7Part2Exercises = listOf(
    Exercise(
        id = "u67_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约会",
        targetPinyin = "yuēhuì",
        targetTranslation = "Janji temu / kencan",
        correctAnswer = "Janji temu / kencan",
        audioToSpeak = "约会",
        pictureOptions = listOf(
            PictureOption("u67_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u67_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u67_s7_p2_opt1_1", "Janji temu / kencan", "", R.drawable.art_social_party, true),
            PictureOption("u67_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u67_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排队",
        targetPinyin = "páiduì",
        targetTranslation = "Mengantre / berbaris",
        correctAnswer = "Mengantre / berbaris",
        audioToSpeak = "排队",
        pictureOptions = listOf(
            PictureOption("u67_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u67_s7_p2_q2_pc1_opt3", "Mengantre / berbaris", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u67_s7_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u67_s7_p2_q2_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u67_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s7_p2_m2_1", "排队", "páiduì", "Mengantre / berbaris"),
            MatchPairItem("u67_s7_p2_m2_2", "约会", "yuēhuì", "Janji temu / kencan")
        )
    ),

    Exercise(
        id = "u67_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Janji temu / kencan",
        sentenceWithBlank = "约会 (________)",
        targetHanzi = "约会",
        targetPinyin = "yuēhuì",
        correctAnswer = "yuehui",
        keyboardKeys = listOf("y", "u", "e", "h", "i", "a", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "约会"
    ),

    Exercise(
        id = "u67_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 咖啡 的 人 正在 排队。",
        targetPinyin = "Mǎi kāfēi de rén zhèngzài páiduì.",
        targetTranslation = "Orang-orang yang membeli kopi sedang mengantre.",
        correctAnswer = "Orang-orang yang membeli kopi sedang mengantre.",
        audioToSpeak = "买咖啡的人正在排队。",
        options = listOf(
            "Orang-orang yang membeli kopi sedang mengantre.",
            "Saya sangat mendukungmu.",
            "Kami memiliki tujuan bersama.",
            "Kita perlu memperkuat kerja sama tim."
        )
    ),

    Exercise(
        id = "u67_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 和 女朋友 周末 去 约会。",
        targetPinyin = "Tā hé nǚpéngyou zhōumò qù yuēhuì.",
        targetTranslation = "Dia dan pacarnya pergi berkencan akhir pekan ini.",
        correctAnswer = "Dia dan pacarnya pergi berkencan akhir pekan ini.",
        illustrationRes = 0,
        audioToSpeak = "他和女朋友周末去约会。",
        options = listOf(
            "Dia dan pacarnya pergi berkencan akhir pekan ini.",
            "Mohon semuanya mengantre.",
            "Saya ada janji temu malam ini.",
            "Orang-orang yang membeli kopi sedang mengantre."
        )
    ),

    Exercise(
        id = "u67_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang-orang yang membeli kopi sedang mengantre.",
        targetHanzi = "买 咖啡 的 人 正在 排队。",
        targetPinyin = "Mǎi kāfēi de rén zhèngzài páiduì.",
        wordChips = listOf("排队。:páiduì.", "咖啡:kāfēi", "买:Mǎi", "的:de", "正在:zhèngzài", "人:rén"),
        correctAnswer = "买,咖啡,的,人,正在,排队。",
        illustrationRes = 0,
        audioToSpeak = "买咖啡的人正在排队。"
    ),

    Exercise(
        id = "u67_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dan pacarnya pergi berkencan akhir pekan ini.",
        targetHanzi = "他 和 女朋友 周末 去 约会。",
        targetPinyin = "Tā hé nǚpéngyou zhōumò qù yuēhuì.",
        wordChips = listOf("他:Tā", "去:qù", "约会。:yuēhuì.", "和:hé", "女朋友:nǚpéngyou", "周末:zhōumò"),
        correctAnswer = "他,和,女朋友,周末,去,约会。",
        audioToSpeak = "他和女朋友周末去约会。"
    )
)
