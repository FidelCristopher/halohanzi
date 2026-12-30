package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab136Stage2Part1Exercises = listOf(
    Exercise(
        id = "u136_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "沙漠里全是沙子。",
        targetPinyin = "Shāmò lǐ quánshì shāzi.",
        targetTranslation = "Di dalam gurun semuanya pasir.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("沙子。:shāzi.", "里:lǐ", "沙漠:Shāmò", "全是:quánshì"),
        correctAnswer = "沙漠,里,全是,沙子。",
        audioToSpeak = "沙漠里全是沙子。"
    ),
    Exercise(
        id = "u136_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "山上有洞。",
        targetPinyin = "Shān shàng yǒu dòng.",
        targetTranslation = "Di gunung ada gua.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "山:Shān", "上:shàng", "洞。:dòng."),
        correctAnswer = "山,上,有,洞。",
        audioToSpeak = "山上有洞。"
    ),
    Exercise(
        id = "u136_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "沙漠里全是沙子。",
        targetPinyin = "Shāmò lǐ quánshì shāzi.",
        targetTranslation = "Di dalam gurun semuanya pasir.",
        sentenceWithBlank = "____ 里 全是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("沙漠:Shāmò", "沙子。:shāzi.", "里:lǐ", "全是:quánshì"),
        correctAnswer = "沙漠,沙子。",
        audioToSpeak = "沙漠里全是沙子。"
    ),
    Exercise(
        id = "u136_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "山上有洞。",
        targetPinyin = "Shān shàng yǒu dòng.",
        targetTranslation = "Di gunung ada gua.",
        sentenceWithBlank = "____ 上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("山:Shān", "洞。:dòng.", "有:yǒu", "上:shàng"),
        correctAnswer = "山,洞。",
        audioToSpeak = "山上有洞。"
    ),
    Exercise(
        id = "u136_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙漠",
        targetPinyin = "shāmò",
        targetTranslation = "gurun",
        correctAnswer = "gurun",
        audioToSpeak = "沙漠",
        pictureOptions = listOf(
            PictureOption("u136_s2_p1_opt1_1", "gurun", "", R.drawable.art_person_guru, true),
            PictureOption("u136_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u136_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u136_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙子",
        targetPinyin = "shāzi",
        targetTranslation = "pasir",
        correctAnswer = "pasir",
        audioToSpeak = "沙子",
        pictureOptions = listOf(
            PictureOption("u136_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u136_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u136_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u136_s2_p1_opt2_1", "pasir", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u136_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洞",
        targetPinyin = "dòng",
        targetTranslation = "lubang, gua",
        correctAnswer = "lubang, gua",
        audioToSpeak = "洞",
        pictureOptions = listOf(
            PictureOption("u136_s2_p1_q3_pc1_opt2", "lubang, gua", "", R.drawable.art_fam_home, true),
            PictureOption("u136_s2_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s2_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u136_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s2_p1_m3_1", "沙漠", "shāmò", "gurun"),
            MatchPairItem("u136_s2_p1_m3_2", "沙子", "shāzi", "pasir"),
            MatchPairItem("u136_s2_p1_m3_3", "洞", "dòng", "lubang, gua")
        )
    ),

    Exercise(
        id = "u136_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gurun",
        sentenceWithBlank = "沙漠 (________)",
        targetHanzi = "沙漠",
        targetPinyin = "shāmò",
        correctAnswer = "shamo",
        keyboardKeys = listOf("s", "h", "a", "m", "o", "e", "i", "u", "n", "g", "t", "l"),
        audioToSpeak = "沙漠"
    ),

    Exercise(
        id = "u136_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasir",
        sentenceWithBlank = "沙子 (________)",
        targetHanzi = "沙子",
        targetPinyin = "shāzi",
        correctAnswer = "shazi",
        keyboardKeys = listOf("s", "h", "a", "z", "i", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "沙子"
    ),

    Exercise(
        id = "u136_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沙漠 里 全是 沙子。",
        targetPinyin = "Shāmò lǐ quánshì shāzi.",
        targetTranslation = "Di dalam gurun semuanya pasir.",
        correctAnswer = "Di dalam gurun semuanya pasir.",
        audioToSpeak = "沙漠里全是沙子。",
        options = listOf(
            "Di dalam gurun semuanya pasir.",
            "Dia ingin pergi berwisata ke gurun besar.",
            "Anjing kecil bermain di lubang pasir.",
            "Di sini penuh dengan harapan."
        )
    ),

    Exercise(
        id = "u136_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "山 上 有 洞。",
        targetPinyin = "Shān shàng yǒu dòng.",
        targetTranslation = "Di gunung ada gua.",
        correctAnswer = "Di gunung ada gua.",
        illustrationRes = 0,
        audioToSpeak = "山上有洞。",
        options = listOf(
            "Di gunung ada gua.",
            "Tanah ini sangat bagus.",
            "Kapal akhirnya kembali ke daratan.",
            "Tanah ini dipenuhi warna hijau."
        )
    ),

    Exercise(
        id = "u136_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam gurun semuanya pasir.",
        targetHanzi = "沙漠 里 全是 沙子。",
        targetPinyin = "Shāmò lǐ quánshì shāzi.",
        wordChips = listOf("沙子。:shāzi.", "里:lǐ", "沙漠:Shāmò", "全是:quánshì"),
        correctAnswer = "沙漠,里,全是,沙子。",
        illustrationRes = 0,
        audioToSpeak = "沙漠里全是沙子。"
    ),

    Exercise(
        id = "u136_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di gunung ada gua.",
        targetHanzi = "山 上 有 洞。",
        targetPinyin = "Shān shàng yǒu dòng.",
        wordChips = listOf("有:yǒu", "山:Shān", "上:shàng", "洞。:dòng."),
        correctAnswer = "山,上,有,洞。",
        audioToSpeak = "山上有洞。"
    )
)

val bab136Stage2Part2Exercises = listOf(
    Exercise(
        id = "u136_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙子",
        targetPinyin = "shāzi",
        targetTranslation = "pasir",
        correctAnswer = "pasir",
        audioToSpeak = "沙子",
        pictureOptions = listOf(
            PictureOption("u136_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u136_s2_p2_opt1_1", "pasir", "", R.drawable.art_child_boy, true),
            PictureOption("u136_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u136_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u136_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洞",
        targetPinyin = "dòng",
        targetTranslation = "lubang, gua",
        correctAnswer = "lubang, gua",
        audioToSpeak = "洞",
        pictureOptions = listOf(
            PictureOption("u136_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u136_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s2_p2_opt2_1", "lubang, gua", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u136_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙漠",
        targetPinyin = "shāmò",
        targetTranslation = "gurun",
        correctAnswer = "gurun",
        audioToSpeak = "沙漠",
        pictureOptions = listOf(
            PictureOption("u136_s2_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u136_s2_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s2_p2_q3_pc1_opt3", "gurun", "", R.drawable.art_person_guru, true),
            PictureOption("u136_s2_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u136_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s2_p2_m3_1", "沙漠", "shāmò", "gurun"),
            MatchPairItem("u136_s2_p2_m3_2", "沙子", "shāzi", "pasir"),
            MatchPairItem("u136_s2_p2_m3_3", "洞", "dòng", "lubang, gua")
        )
    ),

    Exercise(
        id = "u136_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasir",
        sentenceWithBlank = "沙子 (________)",
        targetHanzi = "沙子",
        targetPinyin = "shāzi",
        correctAnswer = "shazi",
        keyboardKeys = listOf("s", "h", "a", "z", "i", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "沙子"
    ),

    Exercise(
        id = "u136_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lubang, gua",
        sentenceWithBlank = "洞 (________)",
        targetHanzi = "洞",
        targetPinyin = "dòng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "洞"
    ),

    Exercise(
        id = "u136_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 想 去 大 沙漠 旅游。",
        targetPinyin = "Tā xiǎng qù dà shāmò lǚyóu.",
        targetTranslation = "Dia ingin pergi berwisata ke gurun besar.",
        correctAnswer = "Dia ingin pergi berwisata ke gurun besar.",
        audioToSpeak = "他想去大沙漠旅游。",
        options = listOf(
            "Dia ingin pergi berwisata ke gurun besar.",
            "Anjing kecil bermain di lubang pasir.",
            "Di sini penuh dengan harapan.",
            "Tanah ini sangat bagus."
        )
    ),

    Exercise(
        id = "u136_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小狗 在 沙子 上 玩 洞。",
        targetPinyin = "Xiǎogǒu zài shāzi shàng wán dòng.",
        targetTranslation = "Anjing kecil bermain di lubang pasir.",
        correctAnswer = "Anjing kecil bermain di lubang pasir.",
        illustrationRes = 0,
        audioToSpeak = "小狗在沙子上玩洞。",
        options = listOf(
            "Anjing kecil bermain di lubang pasir.",
            "Kapal akhirnya kembali ke daratan.",
            "Tanah ini dipenuhi warna hijau.",
            "Ini adalah sebuah keajaiban."
        )
    ),

    Exercise(
        id = "u136_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia ingin pergi berwisata ke gurun besar.",
        targetHanzi = "他 想 去 大 沙漠 旅游。",
        targetPinyin = "Tā xiǎng qù dà shāmò lǚyóu.",
        wordChips = listOf("去:qù", "旅游。:lǚyóu.", "想:xiǎng", "沙漠:shāmò", "他:Tā", "大:dà"),
        correctAnswer = "他,想,去,大,沙漠,旅游。",
        illustrationRes = 0,
        audioToSpeak = "他想去大沙漠旅游。"
    ),

    Exercise(
        id = "u136_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anjing kecil bermain di lubang pasir.",
        targetHanzi = "小狗 在 沙子 上 玩 洞。",
        targetPinyin = "Xiǎogǒu zài shāzi shàng wán dòng.",
        wordChips = listOf("在:zài", "沙子:shāzi", "洞。:dòng.", "玩:wán", "小狗:Xiǎogǒu", "上:shàng"),
        correctAnswer = "小狗,在,沙子,上,玩,洞。",
        audioToSpeak = "小狗在沙子上玩洞。"
    )
)
