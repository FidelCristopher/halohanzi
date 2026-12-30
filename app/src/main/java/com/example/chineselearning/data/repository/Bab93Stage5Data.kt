package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage5Part1Exercises = listOf(
    Exercise(
        id = "u93_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我对自己有信心。",
        targetPinyin = "Wǒ duì zìjǐ yǒu xìnxīn.",
        targetTranslation = "Saya percaya diri pada diri sendiri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "对:duì", "我:Wǒ", "信心。:xìnxīn.", "自己:zìjǐ"),
        correctAnswer = "我,对,自己,有,信心。",
        audioToSpeak = "我对自己有信心。"
    ),
    Exercise(
        id = "u93_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "首先我们要准备好。",
        targetPinyin = "Shǒuxiān wǒmen yào zhǔnbèi hǎo.",
        targetTranslation = "Pertama-tama kita harus bersiap dengan baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好。:hǎo.", "要:yào", "准备:zhǔnbèi", "我们:wǒmen", "首先:Shǒuxiān"),
        correctAnswer = "首先,我们,要,准备,好。",
        audioToSpeak = "首先我们要准备好。"
    ),
    Exercise(
        id = "u93_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我对自己有信心。",
        targetPinyin = "Wǒ duì zìjǐ yǒu xìnxīn.",
        targetTranslation = "Saya percaya diri pada diri sendiri.",
        sentenceWithBlank = "____ 对 自己 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "信心。:xìnxīn.", "有:yǒu", "对:duì"),
        correctAnswer = "我,信心。",
        audioToSpeak = "我对自己有信心。"
    ),
    Exercise(
        id = "u93_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "首先我们要准备好。",
        targetPinyin = "Shǒuxiān wǒmen yào zhǔnbèi hǎo.",
        targetTranslation = "Pertama-tama kita harus bersiap dengan baik.",
        sentenceWithBlank = "____ 我们 要 准备 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("首先:Shǒuxiān", "好。:hǎo.", "要:yào", "准备:zhǔnbèi"),
        correctAnswer = "首先,好。",
        audioToSpeak = "首先我们要准备好。"
    ),
    Exercise(
        id = "u93_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经历",
        targetPinyin = "jīnglì",
        targetTranslation = "Mengalami / pengalaman",
        correctAnswer = "Mengalami / pengalaman",
        audioToSpeak = "经历",
        pictureOptions = listOf(
            PictureOption("u93_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u93_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u93_s5_p1_opt1_1", "Mengalami / pengalaman", "", R.drawable.art_calendar_clock, true),
            PictureOption("u93_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u93_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信心",
        targetPinyin = "xìnxīn",
        targetTranslation = "Keyakinan / percaya diri",
        correctAnswer = "Keyakinan / percaya diri",
        audioToSpeak = "信心",
        pictureOptions = listOf(
            PictureOption("u93_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u93_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u93_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u93_s5_p1_opt2_1", "Keyakinan / percaya diri", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u93_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首先",
        targetPinyin = "shǒuxiān",
        targetTranslation = "Pertama-tama",
        correctAnswer = "Pertama-tama",
        audioToSpeak = "首先",
        pictureOptions = listOf(
            PictureOption("u93_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u93_s5_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u93_s5_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u93_s5_p1_q3_pc1_opt2", "Pertama-tama", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u93_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s5_p1_m3_1", "经历", "jīnglì", "Mengalami / pengalaman"),
            MatchPairItem("u93_s5_p1_m3_2", "信心", "xìnxīn", "Keyakinan / percaya diri"),
            MatchPairItem("u93_s5_p1_m3_3", "首先", "shǒuxiān", "Pertama-tama")
        )
    ),

    Exercise(
        id = "u93_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengalami / pengalaman",
        sentenceWithBlank = "经历 (________)",
        targetHanzi = "经历",
        targetPinyin = "jīnglì",
        correctAnswer = "jingli",
        keyboardKeys = listOf("j", "i", "n", "g", "l", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "经历"
    ),

    Exercise(
        id = "u93_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keyakinan / percaya diri",
        sentenceWithBlank = "信心 (________)",
        targetHanzi = "信心",
        targetPinyin = "xìnxīn",
        correctAnswer = "xinxin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "信心"
    ),

    Exercise(
        id = "u93_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 对 自己 有 信心。",
        targetPinyin = "Wǒ duì zìjǐ yǒu xìnxīn.",
        targetTranslation = "Saya percaya diri pada diri sendiri.",
        correctAnswer = "Saya percaya diri pada diri sendiri.",
        audioToSpeak = "我对自己有信心。",
        options = listOf(
            "Saya percaya diri pada diri sendiri.",
            "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi.",
            "Air sungai terus mengalir ke depan.",
            "Silakan tinggalkan nomor teleponmu."
        )
    ),

    Exercise(
        id = "u93_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "首先 我们 要 准备 好。",
        targetPinyin = "Shǒuxiān wǒmen yào zhǔnbèi hǎo.",
        targetTranslation = "Pertama-tama kita harus bersiap dengan baik.",
        correctAnswer = "Pertama-tama kita harus bersiap dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "首先我们要准备好。",
        options = listOf(
            "Pertama-tama kita harus bersiap dengan baik.",
            "Ini adalah pengalaman yang tak terlupakan.",
            "Kalau punya keyakinan maka tidak takut kesulitan.",
            "Dokter bilang saya tidak ada masalah."
        )
    ),

    Exercise(
        id = "u93_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya percaya diri pada diri sendiri.",
        targetHanzi = "我 对 自己 有 信心。",
        targetPinyin = "Wǒ duì zìjǐ yǒu xìnxīn.",
        wordChips = listOf("有:yǒu", "对:duì", "我:Wǒ", "信心。:xìnxīn.", "自己:zìjǐ"),
        correctAnswer = "我,对,自己,有,信心。",
        illustrationRes = 0,
        audioToSpeak = "我对自己有信心。"
    ),

    Exercise(
        id = "u93_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertama-tama kita harus bersiap dengan baik.",
        targetHanzi = "首先 我们 要 准备 好。",
        targetPinyin = "Shǒuxiān wǒmen yào zhǔnbèi hǎo.",
        wordChips = listOf("好。:hǎo.", "要:yào", "准备:zhǔnbèi", "我们:wǒmen", "首先:Shǒuxiān"),
        correctAnswer = "首先,我们,要,准备,好。",
        audioToSpeak = "首先我们要准备好。"
    )
)

val bab93Stage5Part2Exercises = listOf(
    Exercise(
        id = "u93_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信心",
        targetPinyin = "xìnxīn",
        targetTranslation = "Keyakinan / percaya diri",
        correctAnswer = "Keyakinan / percaya diri",
        audioToSpeak = "信心",
        pictureOptions = listOf(
            PictureOption("u93_s5_p2_opt1_1", "Keyakinan / percaya diri", "", R.drawable.art_med_healthy, true),
            PictureOption("u93_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u93_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u93_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u93_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首先",
        targetPinyin = "shǒuxiān",
        targetTranslation = "Pertama-tama",
        correctAnswer = "Pertama-tama",
        audioToSpeak = "首先",
        pictureOptions = listOf(
            PictureOption("u93_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u93_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u93_s5_p2_opt2_1", "Pertama-tama", "", R.drawable.art_pos_front, true),
            PictureOption("u93_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u93_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经历",
        targetPinyin = "jīnglì",
        targetTranslation = "Mengalami / pengalaman",
        correctAnswer = "Mengalami / pengalaman",
        audioToSpeak = "经历",
        pictureOptions = listOf(
            PictureOption("u93_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u93_s5_p2_q3_pc1_opt3", "Mengalami / pengalaman", "", R.drawable.art_calendar_clock, true),
            PictureOption("u93_s5_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u93_s5_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u93_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s5_p2_m3_1", "经历", "jīnglì", "Mengalami / pengalaman"),
            MatchPairItem("u93_s5_p2_m3_2", "信心", "xìnxīn", "Keyakinan / percaya diri"),
            MatchPairItem("u93_s5_p2_m3_3", "首先", "shǒuxiān", "Pertama-tama")
        )
    ),

    Exercise(
        id = "u93_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keyakinan / percaya diri",
        sentenceWithBlank = "信心 (________)",
        targetHanzi = "信心",
        targetPinyin = "xìnxīn",
        correctAnswer = "xinxin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "信心"
    ),

    Exercise(
        id = "u93_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pertama-tama",
        sentenceWithBlank = "首先 (________)",
        targetHanzi = "首先",
        targetPinyin = "shǒuxiān",
        correctAnswer = "shouxian",
        keyboardKeys = listOf("s", "h", "o", "u", "x", "i", "a", "n", "e", "g", "t", "l"),
        audioToSpeak = "首先"
    ),

    Exercise(
        id = "u93_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 难忘 的 经历。",
        targetPinyin = "Zhè shì nánwàng de jīnglì.",
        targetTranslation = "Ini adalah pengalaman yang tak terlupakan.",
        correctAnswer = "Ini adalah pengalaman yang tak terlupakan.",
        audioToSpeak = "这是难忘的经历。",
        options = listOf(
            "Ini adalah pengalaman yang tak terlupakan.",
            "Air sungai terus mengalir ke depan.",
            "Silakan tinggalkan nomor teleponmu.",
            "Tolong sisakan secangkir teh untuk saya."
        )
    ),

    Exercise(
        id = "u93_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 信心 就 不 怕 难。",
        targetPinyin = "Yǒu xìnxīn jiù bú pà nán.",
        targetTranslation = "Kalau punya keyakinan maka tidak takut kesulitan.",
        correctAnswer = "Kalau punya keyakinan maka tidak takut kesulitan.",
        illustrationRes = 0,
        audioToSpeak = "有信心就不怕难。",
        options = listOf(
            "Kalau punya keyakinan maka tidak takut kesulitan.",
            "Ini adalah pengalaman yang tak terlupakan.",
            "Dokter bilang saya tidak ada masalah.",
            "Saat hujan keluar rumah sangat merepotkan."
        )
    ),

    Exercise(
        id = "u93_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah pengalaman yang tak terlupakan.",
        targetHanzi = "这 是 难忘 的 经历。",
        targetPinyin = "Zhè shì nánwàng de jīnglì.",
        wordChips = listOf("这:Zhè", "是:shì", "经历。:jīnglì.", "难忘:nánwàng", "的:de"),
        correctAnswer = "这,是,难忘,的,经历。",
        illustrationRes = 0,
        audioToSpeak = "这是难忘的经历。"
    ),

    Exercise(
        id = "u93_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau punya keyakinan maka tidak takut kesulitan.",
        targetHanzi = "有 信心 就 不 怕 难。",
        targetPinyin = "Yǒu xìnxīn jiù bú pà nán.",
        wordChips = listOf("难。:nán.", "有:Yǒu", "就:jiù", "不:bú", "信心:xìnxīn", "怕:pà"),
        correctAnswer = "有,信心,就,不,怕,难。",
        audioToSpeak = "有信心就不怕难。"
    )
)
