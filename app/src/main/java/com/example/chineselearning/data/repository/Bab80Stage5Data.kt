package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab80Stage5Part1Exercises = listOf(
    Exercise(
        id = "u80_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "猫在桌子底下。",
        targetPinyin = "Māo zài zhuōzi dǐxia.",
        targetTranslation = "Kucing ada di bawah meja.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("猫:Māo", "底下。:dǐxia.", "在:zài", "桌子:zhuōzi"),
        correctAnswer = "猫,在,桌子,底下。",
        audioToSpeak = "猫在桌子底下。"
    ),
    Exercise(
        id = "u80_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "朋友之间要互相帮助。",
        targetPinyin = "Péngyou zhījiān yào hùxiāng bāngzhù.",
        targetTranslation = "Antara teman harus saling membantu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("互相:hùxiāng", "朋友:Péngyou", "要:yào", "帮助。:bāngzhù.", "之间:zhījiān"),
        correctAnswer = "朋友,之间,要,互相,帮助。",
        audioToSpeak = "朋友之间要互相帮助。"
    ),
    Exercise(
        id = "u80_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "猫在桌子底下。",
        targetPinyin = "Māo zài zhuōzi dǐxia.",
        targetTranslation = "Kucing ada di bawah meja.",
        sentenceWithBlank = "____ 在 桌子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("猫:Māo", "底下。:dǐxia.", "在:zài", "桌子:zhuōzi"),
        correctAnswer = "猫,底下。",
        audioToSpeak = "猫在桌子底下。"
    ),
    Exercise(
        id = "u80_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "朋友之间要互相帮助。",
        targetPinyin = "Péngyou zhījiān yào hùxiāng bāngzhù.",
        targetTranslation = "Antara teman harus saling membantu.",
        sentenceWithBlank = "____ 之间 要 互相 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("朋友:Péngyou", "帮助。:bāngzhù.", "互相:hùxiāng", "要:yào"),
        correctAnswer = "朋友,帮助。",
        audioToSpeak = "朋友之间要互相帮助。"
    ),
    Exercise(
        id = "u80_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "底下",
        targetPinyin = "dǐxia",
        targetTranslation = "Di bawah",
        correctAnswer = "Di bawah",
        audioToSpeak = "底下",
        pictureOptions = listOf(
            PictureOption("u80_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u80_s5_p1_opt1_1", "Di bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u80_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u80_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u80_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之间",
        targetPinyin = "zhījiān",
        targetTranslation = "Di antara",
        correctAnswer = "Di antara",
        audioToSpeak = "之间",
        pictureOptions = listOf(
            PictureOption("u80_s5_p1_opt2_1", "Di antara", "", R.drawable.art_pos_in, true),
            PictureOption("u80_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u80_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u80_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u80_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高于",
        targetPinyin = "gāoyú",
        targetTranslation = "Lebih tinggi dari",
        correctAnswer = "Lebih tinggi dari",
        audioToSpeak = "高于",
        pictureOptions = listOf(
            PictureOption("u80_s5_p1_q3_pc1_opt1", "Lebih tinggi dari", "", R.drawable.art_body_height, true),
            PictureOption("u80_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u80_s5_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u80_s5_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u80_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s5_p1_m3_1", "底下", "dǐxia", "Di bawah"),
            MatchPairItem("u80_s5_p1_m3_2", "之间", "zhījiān", "Di antara"),
            MatchPairItem("u80_s5_p1_m3_3", "高于", "gāoyú", "Lebih tinggi dari")
        )
    ),

    Exercise(
        id = "u80_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di bawah",
        sentenceWithBlank = "底下 (________)",
        targetHanzi = "底下",
        targetPinyin = "dǐxia",
        correctAnswer = "dixia",
        keyboardKeys = listOf("d", "i", "x", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "底下"
    ),

    Exercise(
        id = "u80_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di antara",
        sentenceWithBlank = "之间 (________)",
        targetHanzi = "之间",
        targetPinyin = "zhījiān",
        correctAnswer = "zhijian",
        keyboardKeys = listOf("z", "h", "i", "j", "a", "n", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "之间"
    ),

    Exercise(
        id = "u80_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "猫 在 桌子 底下。",
        targetPinyin = "Māo zài zhuōzi dǐxia.",
        targetTranslation = "Kucing ada di bawah meja.",
        correctAnswer = "Kucing ada di bawah meja.",
        audioToSpeak = "猫在桌子底下。",
        options = listOf(
            "Kucing ada di bawah meja.",
            "Di depan sedang dibangun sebuah jalan baru.",
            "Udara di atas gunung sangat segar.",
            "Polusi di sini sangat parah."
        )
    ),

    Exercise(
        id = "u80_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "朋友 之间 要 互相 帮助。",
        targetPinyin = "Péngyou zhījiān yào hùxiāng bāngzhù.",
        targetTranslation = "Antara teman harus saling membantu.",
        correctAnswer = "Antara teman harus saling membantu.",
        illustrationRes = 0,
        audioToSpeak = "朋友之间要互相帮助。",
        options = listOf(
            "Antara teman harus saling membantu.",
            "Suhu tahun ini lebih tinggi daripada tahun lalu.",
            "Tas sekolah diletakkan tepat di bawah kursi.",
            "Saya mengulang pelajaran setiap hari."
        )
    ),

    Exercise(
        id = "u80_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kucing ada di bawah meja.",
        targetHanzi = "猫 在 桌子 底下。",
        targetPinyin = "Māo zài zhuōzi dǐxia.",
        wordChips = listOf("猫:Māo", "底下。:dǐxia.", "在:zài", "桌子:zhuōzi"),
        correctAnswer = "猫,在,桌子,底下。",
        illustrationRes = 0,
        audioToSpeak = "猫在桌子底下。"
    ),

    Exercise(
        id = "u80_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Antara teman harus saling membantu.",
        targetHanzi = "朋友 之间 要 互相 帮助。",
        targetPinyin = "Péngyou zhījiān yào hùxiāng bāngzhù.",
        wordChips = listOf("互相:hùxiāng", "朋友:Péngyou", "要:yào", "帮助。:bāngzhù.", "之间:zhījiān"),
        correctAnswer = "朋友,之间,要,互相,帮助。",
        audioToSpeak = "朋友之间要互相帮助。"
    )
)

val bab80Stage5Part2Exercises = listOf(
    Exercise(
        id = "u80_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之间",
        targetPinyin = "zhījiān",
        targetTranslation = "Di antara",
        correctAnswer = "Di antara",
        audioToSpeak = "之间",
        pictureOptions = listOf(
            PictureOption("u80_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u80_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u80_s5_p2_opt1_1", "Di antara", "", R.drawable.art_pos_in, true),
            PictureOption("u80_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u80_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高于",
        targetPinyin = "gāoyú",
        targetTranslation = "Lebih tinggi dari",
        correctAnswer = "Lebih tinggi dari",
        audioToSpeak = "高于",
        pictureOptions = listOf(
            PictureOption("u80_s5_p2_opt2_1", "Lebih tinggi dari", "", R.drawable.art_body_height, true),
            PictureOption("u80_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u80_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u80_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u80_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "底下",
        targetPinyin = "dǐxia",
        targetTranslation = "Di bawah",
        correctAnswer = "Di bawah",
        audioToSpeak = "底下",
        pictureOptions = listOf(
            PictureOption("u80_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u80_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u80_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u80_s5_p2_q3_pc1_opt1", "Di bawah", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u80_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s5_p2_m3_1", "底下", "dǐxia", "Di bawah"),
            MatchPairItem("u80_s5_p2_m3_2", "之间", "zhījiān", "Di antara"),
            MatchPairItem("u80_s5_p2_m3_3", "高于", "gāoyú", "Lebih tinggi dari")
        )
    ),

    Exercise(
        id = "u80_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di antara",
        sentenceWithBlank = "之间 (________)",
        targetHanzi = "之间",
        targetPinyin = "zhījiān",
        correctAnswer = "zhijian",
        keyboardKeys = listOf("z", "h", "i", "j", "a", "n", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "之间"
    ),

    Exercise(
        id = "u80_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lebih tinggi dari",
        sentenceWithBlank = "高于 (________)",
        targetHanzi = "高于",
        targetPinyin = "gāoyú",
        correctAnswer = "gaoyu",
        keyboardKeys = listOf("g", "a", "o", "y", "u", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "高于"
    ),

    Exercise(
        id = "u80_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 的 气温 高于 去年。",
        targetPinyin = "Jīnnián de qìwēn gāoyú qùnián.",
        targetTranslation = "Suhu tahun ini lebih tinggi daripada tahun lalu.",
        correctAnswer = "Suhu tahun ini lebih tinggi daripada tahun lalu.",
        audioToSpeak = "今年的气温高于去年。",
        options = listOf(
            "Suhu tahun ini lebih tinggi daripada tahun lalu.",
            "Udara di atas gunung sangat segar.",
            "Polusi di sini sangat parah.",
            "Tolong jangan marah padanya."
        )
    ),

    Exercise(
        id = "u80_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "书包 就在 椅子 底下 放 着。",
        targetPinyin = "Shūbāo jiùzài yǐzi dǐxia fàng zhe.",
        targetTranslation = "Tas sekolah diletakkan tepat di bawah kursi.",
        correctAnswer = "Tas sekolah diletakkan tepat di bawah kursi.",
        illustrationRes = 0,
        audioToSpeak = "书包就在椅子底下放着。",
        options = listOf(
            "Tas sekolah diletakkan tepat di bawah kursi.",
            "Suhu tahun ini lebih tinggi daripada tahun lalu.",
            "Saya mengulang pelajaran setiap hari.",
            "Belajar membutuhkan akumulasi secara perlahan."
        )
    ),

    Exercise(
        id = "u80_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu tahun ini lebih tinggi daripada tahun lalu.",
        targetHanzi = "今年 的 气温 高于 去年。",
        targetPinyin = "Jīnnián de qìwēn gāoyú qùnián.",
        wordChips = listOf("气温:qìwēn", "高于:gāoyú", "今年:Jīnnián", "去年。:qùnián.", "的:de"),
        correctAnswer = "今年,的,气温,高于,去年。",
        illustrationRes = 0,
        audioToSpeak = "今年的气温高于去年。"
    ),

    Exercise(
        id = "u80_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tas sekolah diletakkan tepat di bawah kursi.",
        targetHanzi = "书包 就在 椅子 底下 放 着。",
        targetPinyin = "Shūbāo jiùzài yǐzi dǐxia fàng zhe.",
        wordChips = listOf("就在:jiùzài", "椅子:yǐzi", "底下:dǐxia", "放:fàng", "书包:Shūbāo", "着。:zhe."),
        correctAnswer = "书包,就在,椅子,底下,放,着。",
        audioToSpeak = "书包就在椅子底下放着。"
    )
)
