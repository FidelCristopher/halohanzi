package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage6Part1Exercises = listOf(
    Exercise(
        id = "u84_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的房租不贵。",
        targetPinyin = "Zhèlǐ de fángzū bù guì.",
        targetTranslation = "Uang sewa rumah di sini tidak mahal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不:bù", "房租:fángzū", "的:de", "这里:Zhèlǐ", "贵。:guì."),
        correctAnswer = "这里,的,房租,不,贵。",
        audioToSpeak = "这里的房租不贵。"
    ),
    Exercise(
        id = "u84_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请进，随便坐！",
        targetPinyin = "Qǐng jìn, suíbiàn zuò!",
        targetTranslation = "Silakan masuk, duduklah dengan santai!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坐！:zuò!", "随便:suíbiàn", "请:Qǐng", "进，:jìn,"),
        correctAnswer = "请,进，,随便,坐！",
        audioToSpeak = "请进，随便坐！"
    ),
    Exercise(
        id = "u84_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的房租不贵。",
        targetPinyin = "Zhèlǐ de fángzū bù guì.",
        targetTranslation = "Uang sewa rumah di sini tidak mahal.",
        sentenceWithBlank = "____ 的 房租 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "贵。:guì.", "不:bù", "房租:fángzū"),
        correctAnswer = "这里,贵。",
        audioToSpeak = "这里的房租不贵。"
    ),
    Exercise(
        id = "u84_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请进，随便坐！",
        targetPinyin = "Qǐng jìn, suíbiàn zuò!",
        targetTranslation = "Silakan masuk, duduklah dengan santai!",
        sentenceWithBlank = "____ 进， 随便 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "坐！:zuò!", "随便:suíbiàn", "进，:jìn,"),
        correctAnswer = "请,坐！",
        audioToSpeak = "请进，随便坐！"
    ),
    Exercise(
        id = "u84_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房租",
        targetPinyin = "fángzū",
        targetTranslation = "Uang sewa rumah",
        correctAnswer = "Uang sewa rumah",
        audioToSpeak = "房租",
        pictureOptions = listOf(
            PictureOption("u84_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u84_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u84_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u84_s6_p1_opt1_1", "Uang sewa rumah", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u84_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便于",
        targetPinyin = "biànyú",
        targetTranslation = "Memudahkan",
        correctAnswer = "Memudahkan",
        audioToSpeak = "便于",
        pictureOptions = listOf(
            PictureOption("u84_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u84_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u84_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u84_s6_p1_opt2_1", "Memudahkan", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u84_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随便",
        targetPinyin = "suíbiàn",
        targetTranslation = "Santai / terserah",
        correctAnswer = "Santai / terserah",
        audioToSpeak = "随便",
        pictureOptions = listOf(
            PictureOption("u84_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u84_s6_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u84_s6_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u84_s6_p1_q3_pc1_opt3", "Santai / terserah", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u84_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s6_p1_m3_1", "房租", "fángzū", "Uang sewa rumah"),
            MatchPairItem("u84_s6_p1_m3_2", "便于", "biànyú", "Memudahkan"),
            MatchPairItem("u84_s6_p1_m3_3", "随便", "suíbiàn", "Santai / terserah")
        )
    ),

    Exercise(
        id = "u84_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Uang sewa rumah",
        sentenceWithBlank = "房租 (________)",
        targetHanzi = "房租",
        targetPinyin = "fángzū",
        correctAnswer = "fangzu",
        keyboardKeys = listOf("f", "a", "n", "g", "z", "u", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "房租"
    ),

    Exercise(
        id = "u84_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memudahkan",
        sentenceWithBlank = "便于 (________)",
        targetHanzi = "便于",
        targetPinyin = "biànyú",
        correctAnswer = "bianyu",
        keyboardKeys = listOf("b", "i", "a", "n", "y", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "便于"
    ),

    Exercise(
        id = "u84_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 房租 不 贵。",
        targetPinyin = "Zhèlǐ de fángzū bù guì.",
        targetTranslation = "Uang sewa rumah di sini tidak mahal.",
        correctAnswer = "Uang sewa rumah di sini tidak mahal.",
        audioToSpeak = "这里的房租不贵。",
        options = listOf(
            "Uang sewa rumah di sini tidak mahal.",
            "Silakan masuk ke dalam dari sini.",
            "Toko ini bisa datang ke rumah untuk memperbaiki komputer.",
            "Kita bertemu di bagian pintu masuk bioskop."
        )
    ),

    Exercise(
        id = "u84_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 进， 随便 坐！",
        targetPinyin = "Qǐng jìn, suíbiàn zuò!",
        targetTranslation = "Silakan masuk, duduklah dengan santai!",
        correctAnswer = "Silakan masuk, duduklah dengan santai!",
        illustrationRes = 0,
        audioToSpeak = "请进，随便坐！",
        options = listOf(
            "Silakan masuk, duduklah dengan santai!",
            "Uang sewa rumah di sini tidak mahal.",
            "Menulis seperti ini memudahkan semua orang memahami.",
            "Setiap tanggal satu tiap bulan saya selalu membayar uang sewa rumah."
        )
    ),

    Exercise(
        id = "u84_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Uang sewa rumah di sini tidak mahal.",
        targetHanzi = "这里 的 房租 不 贵。",
        targetPinyin = "Zhèlǐ de fángzū bù guì.",
        wordChips = listOf("不:bù", "房租:fángzū", "的:de", "这里:Zhèlǐ", "贵。:guì."),
        correctAnswer = "这里,的,房租,不,贵。",
        illustrationRes = 0,
        audioToSpeak = "这里的房租不贵。"
    ),

    Exercise(
        id = "u84_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan masuk, duduklah dengan santai!",
        targetHanzi = "请 进， 随便 坐！",
        targetPinyin = "Qǐng jìn, suíbiàn zuò!",
        wordChips = listOf("坐！:zuò!", "随便:suíbiàn", "请:Qǐng", "进，:jìn,"),
        correctAnswer = "请,进，,随便,坐！",
        audioToSpeak = "请进，随便坐！"
    )
)

val bab84Stage6Part2Exercises = listOf(
    Exercise(
        id = "u84_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便于",
        targetPinyin = "biànyú",
        targetTranslation = "Memudahkan",
        correctAnswer = "Memudahkan",
        audioToSpeak = "便于",
        pictureOptions = listOf(
            PictureOption("u84_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u84_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u84_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u84_s6_p2_opt1_1", "Memudahkan", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u84_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随便",
        targetPinyin = "suíbiàn",
        targetTranslation = "Santai / terserah",
        correctAnswer = "Santai / terserah",
        audioToSpeak = "随便",
        pictureOptions = listOf(
            PictureOption("u84_s6_p2_opt2_1", "Santai / terserah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u84_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u84_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u84_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u84_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房租",
        targetPinyin = "fángzū",
        targetTranslation = "Uang sewa rumah",
        correctAnswer = "Uang sewa rumah",
        audioToSpeak = "房租",
        pictureOptions = listOf(
            PictureOption("u84_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u84_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u84_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u84_s6_p2_q3_pc1_opt2", "Uang sewa rumah", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u84_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s6_p2_m3_1", "房租", "fángzū", "Uang sewa rumah"),
            MatchPairItem("u84_s6_p2_m3_2", "便于", "biànyú", "Memudahkan"),
            MatchPairItem("u84_s6_p2_m3_3", "随便", "suíbiàn", "Santai / terserah")
        )
    ),

    Exercise(
        id = "u84_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memudahkan",
        sentenceWithBlank = "便于 (________)",
        targetHanzi = "便于",
        targetPinyin = "biànyú",
        correctAnswer = "bianyu",
        keyboardKeys = listOf("b", "i", "a", "n", "y", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "便于"
    ),

    Exercise(
        id = "u84_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Santai / terserah",
        sentenceWithBlank = "随便 (________)",
        targetHanzi = "随便",
        targetPinyin = "suíbiàn",
        correctAnswer = "suibian",
        keyboardKeys = listOf("s", "u", "i", "b", "a", "n", "e", "o", "g", "h", "t", "l"),
        audioToSpeak = "随便"
    ),

    Exercise(
        id = "u84_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这样 写 便于 大家 理解。",
        targetPinyin = "Zhèyàng xiě biànyú dàjiā lǐjiě.",
        targetTranslation = "Menulis seperti ini memudahkan semua orang memahami.",
        correctAnswer = "Menulis seperti ini memudahkan semua orang memahami.",
        audioToSpeak = "这样写便于大家理解。",
        options = listOf(
            "Menulis seperti ini memudahkan semua orang memahami.",
            "Toko ini bisa datang ke rumah untuk memperbaiki komputer.",
            "Kita bertemu di bagian pintu masuk bioskop.",
            "Saya menyewa sebuah rumah."
        )
    ),

    Exercise(
        id = "u84_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个月 一号 我 都 交 房租。",
        targetPinyin = "Měigèyuè yīhào wǒ dōu jiāo fángzū.",
        targetTranslation = "Setiap tanggal satu tiap bulan saya selalu membayar uang sewa rumah.",
        correctAnswer = "Setiap tanggal satu tiap bulan saya selalu membayar uang sewa rumah.",
        illustrationRes = 0,
        audioToSpeak = "每个月一号我都交房租。",
        options = listOf(
            "Setiap tanggal satu tiap bulan saya selalu membayar uang sewa rumah.",
            "Silakan masuk, duduklah dengan santai!",
            "Menulis seperti ini memudahkan semua orang memahami.",
            "Fenomena seperti ini sangat umum."
        )
    ),

    Exercise(
        id = "u84_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menulis seperti ini memudahkan semua orang memahami.",
        targetHanzi = "这样 写 便于 大家 理解。",
        targetPinyin = "Zhèyàng xiě biànyú dàjiā lǐjiě.",
        wordChips = listOf("写:xiě", "这样:Zhèyàng", "大家:dàjiā", "理解。:lǐjiě.", "便于:biànyú"),
        correctAnswer = "这样,写,便于,大家,理解。",
        illustrationRes = 0,
        audioToSpeak = "这样写便于大家理解。"
    ),

    Exercise(
        id = "u84_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap tanggal satu tiap bulan saya selalu membayar uang sewa rumah.",
        targetHanzi = "每个月 一号 我 都 交 房租。",
        targetPinyin = "Měigèyuè yīhào wǒ dōu jiāo fángzū.",
        wordChips = listOf("交:jiāo", "每个月:Měigèyuè", "房租。:fángzū.", "我:wǒ", "都:dōu", "一号:yīhào"),
        correctAnswer = "每个月,一号,我,都,交,房租。",
        audioToSpeak = "每个月一号我都交房租。"
    )
)
