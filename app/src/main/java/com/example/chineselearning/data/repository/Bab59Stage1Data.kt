package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage1Part1Exercises = listOf(
    Exercise(
        id = "u59_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的性格很好。",
        targetPinyin = "Tā de xìnggé hěn hǎo.",
        targetTranslation = "Kepribadiannya sangat baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "性格:xìnggé", "好。:hǎo.", "她:Tā", "很:hěn"),
        correctAnswer = "她,的,性格,很,好。",
        audioToSpeak = "她的性格很好。"
    ),
    Exercise(
        id = "u59_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的脾气很好。",
        targetPinyin = "Tā de píqi hěn hǎo.",
        targetTranslation = "Wataknya sangat sabar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "脾气:píqi", "好。:hǎo.", "很:hěn", "他:Tā"),
        correctAnswer = "他,的,脾气,很,好。",
        audioToSpeak = "他的脾气很好。"
    ),
    Exercise(
        id = "u59_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的性格很好。",
        targetPinyin = "Tā de xìnggé hěn hǎo.",
        targetTranslation = "Kepribadiannya sangat baik.",
        sentenceWithBlank = "____ 的 性格 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "好。:hǎo.", "的:de", "性格:xìnggé"),
        correctAnswer = "她,好。",
        audioToSpeak = "她的性格很好。"
    ),
    Exercise(
        id = "u59_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的脾气很好。",
        targetPinyin = "Tā de píqi hěn hǎo.",
        targetTranslation = "Wataknya sangat sabar.",
        sentenceWithBlank = "____ 的 脾气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "好。:hǎo.", "的:de", "脾气:píqi"),
        correctAnswer = "他,好。",
        audioToSpeak = "他的脾气很好。"
    ),
    Exercise(
        id = "u59_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性格",
        targetPinyin = "xìnggé",
        targetTranslation = "Kepribadian",
        correctAnswer = "Kepribadian",
        audioToSpeak = "性格",
        pictureOptions = listOf(
            PictureOption("u59_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u59_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u59_s1_p1_opt1_1", "Kepribadian", "", R.drawable.art_rel_care, true),
            PictureOption("u59_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u59_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脾气",
        targetPinyin = "píqi",
        targetTranslation = "Temperamen / watak",
        correctAnswer = "Temperamen / watak",
        audioToSpeak = "脾气",
        pictureOptions = listOf(
            PictureOption("u59_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u59_s1_p1_opt2_1", "Temperamen / watak", "", R.drawable.art_weather_sunny, true),
            PictureOption("u59_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u59_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u59_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "态度",
        targetPinyin = "tàidù",
        targetTranslation = "Sikap",
        correctAnswer = "Sikap",
        audioToSpeak = "态度",
        pictureOptions = listOf(
            PictureOption("u59_s1_p1_q3_pc1_opt4", "Sikap", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u59_s1_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u59_s1_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u59_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u59_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s1_p1_m3_1", "性格", "xìnggé", "Kepribadian"),
            MatchPairItem("u59_s1_p1_m3_2", "脾气", "píqi", "Temperamen / watak"),
            MatchPairItem("u59_s1_p1_m3_3", "态度", "tàidù", "Sikap")
        )
    ),

    Exercise(
        id = "u59_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kepribadian",
        sentenceWithBlank = "性格 (________)",
        targetHanzi = "性格",
        targetPinyin = "xìnggé",
        correctAnswer = "xingge",
        keyboardKeys = listOf("x", "i", "n", "g", "e", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "性格"
    ),

    Exercise(
        id = "u59_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Temperamen / watak",
        sentenceWithBlank = "脾气 (________)",
        targetHanzi = "脾气",
        targetPinyin = "píqi",
        correctAnswer = "piqi",
        keyboardKeys = listOf("p", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "脾气"
    ),

    Exercise(
        id = "u59_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 性格 很 好。",
        targetPinyin = "Tā de xìnggé hěn hǎo.",
        targetTranslation = "Kepribadiannya sangat baik.",
        correctAnswer = "Kepribadiannya sangat baik.",
        audioToSpeak = "她的性格很好。",
        options = listOf(
            "Kepribadiannya sangat baik.",
            "Dia adalah orang yang jujur.",
            "Hari ini sungguh terlalu panas!",
            "Para siswa semuanya sangat aktif di kelas."
        )
    ),

    Exercise(
        id = "u59_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 脾气 很 好。",
        targetPinyin = "Tā de píqi hěn hǎo.",
        targetTranslation = "Wataknya sangat sabar.",
        correctAnswer = "Wataknya sangat sabar.",
        illustrationRes = 0,
        audioToSpeak = "他的脾气很好。",
        options = listOf(
            "Wataknya sangat sabar.",
            "Para siswa semuanya sangat aktif di kelas.",
            "Anak yang jujur disukai semua orang.",
            "Kamu sangat berani!"
        )
    ),

    Exercise(
        id = "u59_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kepribadiannya sangat baik.",
        targetHanzi = "她 的 性格 很 好。",
        targetPinyin = "Tā de xìnggé hěn hǎo.",
        wordChips = listOf("的:de", "性格:xìnggé", "好。:hǎo.", "她:Tā", "很:hěn"),
        correctAnswer = "她,的,性格,很,好。",
        illustrationRes = 0,
        audioToSpeak = "她的性格很好。"
    ),

    Exercise(
        id = "u59_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wataknya sangat sabar.",
        targetHanzi = "他 的 脾气 很 好。",
        targetPinyin = "Tā de píqi hěn hǎo.",
        wordChips = listOf("的:de", "脾气:píqi", "好。:hǎo.", "很:hěn", "他:Tā"),
        correctAnswer = "他,的,脾气,很,好。",
        audioToSpeak = "他的脾气很好。"
    )
)

val bab59Stage1Part2Exercises = listOf(
    Exercise(
        id = "u59_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脾气",
        targetPinyin = "píqi",
        targetTranslation = "Temperamen / watak",
        correctAnswer = "Temperamen / watak",
        audioToSpeak = "脾气",
        pictureOptions = listOf(
            PictureOption("u59_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u59_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u59_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u59_s1_p2_opt1_1", "Temperamen / watak", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u59_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "态度",
        targetPinyin = "tàidù",
        targetTranslation = "Sikap",
        correctAnswer = "Sikap",
        audioToSpeak = "态度",
        pictureOptions = listOf(
            PictureOption("u59_s1_p2_opt2_1", "Sikap", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u59_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u59_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u59_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u59_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性格",
        targetPinyin = "xìnggé",
        targetTranslation = "Kepribadian",
        correctAnswer = "Kepribadian",
        audioToSpeak = "性格",
        pictureOptions = listOf(
            PictureOption("u59_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u59_s1_p2_q3_pc1_opt2", "Kepribadian", "", R.drawable.art_rel_care, true),
            PictureOption("u59_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u59_s1_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u59_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s1_p2_m3_1", "性格", "xìnggé", "Kepribadian"),
            MatchPairItem("u59_s1_p2_m3_2", "脾气", "píqi", "Temperamen / watak"),
            MatchPairItem("u59_s1_p2_m3_3", "态度", "tàidù", "Sikap")
        )
    ),

    Exercise(
        id = "u59_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Temperamen / watak",
        sentenceWithBlank = "脾气 (________)",
        targetHanzi = "脾气",
        targetPinyin = "píqi",
        correctAnswer = "piqi",
        keyboardKeys = listOf("p", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "脾气"
    ),

    Exercise(
        id = "u59_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sikap",
        sentenceWithBlank = "态度 (________)",
        targetHanzi = "态度",
        targetPinyin = "tàidù",
        correctAnswer = "taidu",
        keyboardKeys = listOf("t", "a", "i", "d", "u", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "态度"
    ),

    Exercise(
        id = "u59_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 学习 态度 很 认真。",
        targetPinyin = "Tā de xuéxí tàidù hěn rènzhēn.",
        targetTranslation = "Sikap belajarnya sangat serius.",
        correctAnswer = "Sikap belajarnya sangat serius.",
        audioToSpeak = "他的学习态度很认真。",
        options = listOf(
            "Sikap belajarnya sangat serius.",
            "Hari ini sungguh terlalu panas!",
            "Para siswa semuanya sangat aktif di kelas.",
            "Anak yang jujur disukai semua orang."
        )
    ),

    Exercise(
        id = "u59_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 两 人 的 性格 一样。",
        targetPinyin = "Wǒmen liǎng rén de xìnggé yíyàng.",
        targetTranslation = "Kepribadian kami berdua sama.",
        correctAnswer = "Kepribadian kami berdua sama.",
        illustrationRes = 0,
        audioToSpeak = "我们两人的性格一样。",
        options = listOf(
            "Kepribadian kami berdua sama.",
            "Anak yang jujur disukai semua orang.",
            "Kamu sangat berani!",
            "Saya berani pergi sendirian."
        )
    ),

    Exercise(
        id = "u59_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sikap belajarnya sangat serius.",
        targetHanzi = "他 的 学习 态度 很 认真。",
        targetPinyin = "Tā de xuéxí tàidù hěn rènzhēn.",
        wordChips = listOf("学习:xuéxí", "态度:tàidù", "他:Tā", "认真。:rènzhēn.", "的:de", "很:hěn"),
        correctAnswer = "他,的,学习,态度,很,认真。",
        illustrationRes = 0,
        audioToSpeak = "他的学习态度很认真。"
    ),

    Exercise(
        id = "u59_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kepribadian kami berdua sama.",
        targetHanzi = "我们 两 人 的 性格 一样。",
        targetPinyin = "Wǒmen liǎng rén de xìnggé yíyàng.",
        wordChips = listOf("的:de", "两:liǎng", "性格:xìnggé", "我们:Wǒmen", "一样。:yíyàng.", "人:rén"),
        correctAnswer = "我们,两,人,的,性格,一样。",
        audioToSpeak = "我们两人的性格一样。"
    )
)
