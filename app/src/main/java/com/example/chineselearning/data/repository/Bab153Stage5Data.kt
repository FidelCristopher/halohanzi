package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage5Part1Exercises = listOf(
    Exercise(
        id = "u153_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "汽车突然加速了。",
        targetPinyin = "Qìchē tūrán jiāsù le.",
        targetTranslation = "Mobil tiba-tiba mempercepat laju.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "突然:tūrán", "加速:jiāsù", "汽车:Qìchē"),
        correctAnswer = "汽车,突然,加速,了。",
        audioToSpeak = "汽车突然加速了。"
    ),
    Exercise(
        id = "u153_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "电脑系统需要更新。",
        targetPinyin = "Diànnǎo xìtǒng xūyào gēngxīn.",
        targetTranslation = "Sistem komputer perlu diperbarui.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("需要:xūyào", "更新。:gēngxīn.", "系统:xìtǒng", "电脑:Diànnǎo"),
        correctAnswer = "电脑,系统,需要,更新。",
        audioToSpeak = "电脑系统需要更新。"
    ),
    Exercise(
        id = "u153_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "汽车突然加速了。",
        targetPinyin = "Qìchē tūrán jiāsù le.",
        targetTranslation = "Mobil tiba-tiba mempercepat laju.",
        sentenceWithBlank = "____ 突然 加速 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("汽车:Qìchē", "了。:le.", "突然:tūrán", "加速:jiāsù"),
        correctAnswer = "汽车,了。",
        audioToSpeak = "汽车突然加速了。"
    ),
    Exercise(
        id = "u153_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "电脑系统需要更新。",
        targetPinyin = "Diànnǎo xìtǒng xūyào gēngxīn.",
        targetTranslation = "Sistem komputer perlu diperbarui.",
        sentenceWithBlank = "____ 系统 需要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("电脑:Diànnǎo", "更新。:gēngxīn.", "需要:xūyào", "系统:xìtǒng"),
        correctAnswer = "电脑,更新。",
        audioToSpeak = "电脑系统需要更新。"
    ),
    Exercise(
        id = "u153_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加深",
        targetPinyin = "jiāshēn",
        targetTranslation = "Memperdalam",
        correctAnswer = "Memperdalam",
        audioToSpeak = "加深",
        pictureOptions = listOf(
            PictureOption("u153_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u153_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u153_s5_p1_opt1_1", "Memperdalam", "", R.drawable.art_pos_in, true),
            PictureOption("u153_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u153_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加速",
        targetPinyin = "jiāsù",
        targetTranslation = "Mempercepat",
        correctAnswer = "Mempercepat",
        audioToSpeak = "加速",
        pictureOptions = listOf(
            PictureOption("u153_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s5_p1_opt2_1", "Mempercepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u153_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u153_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u153_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系统",
        targetPinyin = "xìtǒng",
        targetTranslation = "Sistem / sistematis",
        correctAnswer = "Sistem / sistematis",
        audioToSpeak = "系统",
        pictureOptions = listOf(
            PictureOption("u153_s5_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u153_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u153_s5_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u153_s5_p1_q3_pc1_opt2", "Sistem / sistematis", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u153_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s5_p1_m3_1", "加深", "jiāshēn", "Memperdalam"),
            MatchPairItem("u153_s5_p1_m3_2", "加速", "jiāsù", "Mempercepat"),
            MatchPairItem("u153_s5_p1_m3_3", "系统", "xìtǒng", "Sistem / sistematis")
        )
    ),

    Exercise(
        id = "u153_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperdalam",
        sentenceWithBlank = "加深 (________)",
        targetHanzi = "加深",
        targetPinyin = "jiāshēn",
        correctAnswer = "jiashen",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "e", "n", "o", "u", "g", "t", "l"),
        audioToSpeak = "加深"
    ),

    Exercise(
        id = "u153_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempercepat",
        sentenceWithBlank = "加速 (________)",
        targetHanzi = "加速",
        targetPinyin = "jiāsù",
        correctAnswer = "jiasu",
        keyboardKeys = listOf("j", "i", "a", "s", "u", "e", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "加速"
    ),

    Exercise(
        id = "u153_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汽车 突然 加速 了。",
        targetPinyin = "Qìchē tūrán jiāsù le.",
        targetTranslation = "Mobil tiba-tiba mempercepat laju.",
        correctAnswer = "Mobil tiba-tiba mempercepat laju.",
        audioToSpeak = "汽车突然加速了。",
        options = listOf(
            "Mobil tiba-tiba mempercepat laju.",
            "Saya menghitung tiga kali semuanya benar.",
            "Pinjamkan saya penggaris sebentar.",
            "Jalan ini sangat rata."
        )
    ),

    Exercise(
        id = "u153_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "电脑 系统 需要 更新。",
        targetPinyin = "Diànnǎo xìtǒng xūyào gēngxīn.",
        targetTranslation = "Sistem komputer perlu diperbarui.",
        correctAnswer = "Sistem komputer perlu diperbarui.",
        illustrationRes = 0,
        audioToSpeak = "电脑系统需要更新。",
        options = listOf(
            "Sistem komputer perlu diperbarui.",
            "Komunikasi bisa memperdalam pemahaman satu sama lain.",
            "Kami sedang mempelajari sistem yang baru.",
            "Saya sudah menghapus foto lama."
        )
    ),

    Exercise(
        id = "u153_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mobil tiba-tiba mempercepat laju.",
        targetHanzi = "汽车 突然 加速 了。",
        targetPinyin = "Qìchē tūrán jiāsù le.",
        wordChips = listOf("了。:le.", "突然:tūrán", "加速:jiāsù", "汽车:Qìchē"),
        correctAnswer = "汽车,突然,加速,了。",
        illustrationRes = 0,
        audioToSpeak = "汽车突然加速了。"
    ),

    Exercise(
        id = "u153_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sistem komputer perlu diperbarui.",
        targetHanzi = "电脑 系统 需要 更新。",
        targetPinyin = "Diànnǎo xìtǒng xūyào gēngxīn.",
        wordChips = listOf("需要:xūyào", "更新。:gēngxīn.", "系统:xìtǒng", "电脑:Diànnǎo"),
        correctAnswer = "电脑,系统,需要,更新。",
        audioToSpeak = "电脑系统需要更新。"
    )
)

val bab153Stage5Part2Exercises = listOf(
    Exercise(
        id = "u153_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加速",
        targetPinyin = "jiāsù",
        targetTranslation = "Mempercepat",
        correctAnswer = "Mempercepat",
        audioToSpeak = "加速",
        pictureOptions = listOf(
            PictureOption("u153_s5_p2_opt1_1", "Mempercepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u153_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u153_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u153_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系统",
        targetPinyin = "xìtǒng",
        targetTranslation = "Sistem / sistematis",
        correctAnswer = "Sistem / sistematis",
        audioToSpeak = "系统",
        pictureOptions = listOf(
            PictureOption("u153_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u153_s5_p2_opt2_1", "Sistem / sistematis", "", R.drawable.art_edu_school, true),
            PictureOption("u153_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u153_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u153_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加深",
        targetPinyin = "jiāshēn",
        targetTranslation = "Memperdalam",
        correctAnswer = "Memperdalam",
        audioToSpeak = "加深",
        pictureOptions = listOf(
            PictureOption("u153_s5_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u153_s5_p2_q3_pc1_opt3", "Memperdalam", "", R.drawable.art_pos_in, true),
            PictureOption("u153_s5_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u153_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u153_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s5_p2_m3_1", "加深", "jiāshēn", "Memperdalam"),
            MatchPairItem("u153_s5_p2_m3_2", "加速", "jiāsù", "Mempercepat"),
            MatchPairItem("u153_s5_p2_m3_3", "系统", "xìtǒng", "Sistem / sistematis")
        )
    ),

    Exercise(
        id = "u153_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempercepat",
        sentenceWithBlank = "加速 (________)",
        targetHanzi = "加速",
        targetPinyin = "jiāsù",
        correctAnswer = "jiasu",
        keyboardKeys = listOf("j", "i", "a", "s", "u", "e", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "加速"
    ),

    Exercise(
        id = "u153_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sistem / sistematis",
        sentenceWithBlank = "系统 (________)",
        targetHanzi = "系统",
        targetPinyin = "xìtǒng",
        correctAnswer = "xitong",
        keyboardKeys = listOf("x", "i", "t", "o", "n", "g", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "系统"
    ),

    Exercise(
        id = "u153_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "交流 可以 加深 彼此 的 了解。",
        targetPinyin = "Jiāoliú kěyǐ jiāshēn bǐcǐ de liǎojiě.",
        targetTranslation = "Komunikasi bisa memperdalam pemahaman satu sama lain.",
        correctAnswer = "Komunikasi bisa memperdalam pemahaman satu sama lain.",
        audioToSpeak = "交流可以加深彼此的了解。",
        options = listOf(
            "Komunikasi bisa memperdalam pemahaman satu sama lain.",
            "Pinjamkan saya penggaris sebentar.",
            "Jalan ini sangat rata.",
            "Kedalaman kolam renang ini dua meter."
        )
    ),

    Exercise(
        id = "u153_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 正在 学习 新 的 系统。",
        targetPinyin = "Wǒmen zhèngzài xuéxí xīn de xìtǒng.",
        targetTranslation = "Kami sedang mempelajari sistem yang baru.",
        correctAnswer = "Kami sedang mempelajari sistem yang baru.",
        illustrationRes = 0,
        audioToSpeak = "我们正在学习新的系统。",
        options = listOf(
            "Kami sedang mempelajari sistem yang baru.",
            "Komunikasi bisa memperdalam pemahaman satu sama lain.",
            "Saya sudah menghapus foto lama.",
            "Hari ini langka sekali bisa libur."
        )
    ),

    Exercise(
        id = "u153_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunikasi bisa memperdalam pemahaman satu sama lain.",
        targetHanzi = "交流 可以 加深 彼此 的 了解。",
        targetPinyin = "Jiāoliú kěyǐ jiāshēn bǐcǐ de liǎojiě.",
        wordChips = listOf("交流:Jiāoliú", "的:de", "加深:jiāshēn", "了解。:liǎojiě.", "彼此:bǐcǐ", "可以:kěyǐ"),
        correctAnswer = "交流,可以,加深,彼此,的,了解。",
        illustrationRes = 0,
        audioToSpeak = "交流可以加深彼此的了解。"
    ),

    Exercise(
        id = "u153_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sedang mempelajari sistem yang baru.",
        targetHanzi = "我们 正在 学习 新 的 系统。",
        targetPinyin = "Wǒmen zhèngzài xuéxí xīn de xìtǒng.",
        wordChips = listOf("正在:zhèngzài", "的:de", "学习:xuéxí", "新:xīn", "我们:Wǒmen", "系统。:xìtǒng."),
        correctAnswer = "我们,正在,学习,新,的,系统。",
        audioToSpeak = "我们正在学习新的系统。"
    )
)
