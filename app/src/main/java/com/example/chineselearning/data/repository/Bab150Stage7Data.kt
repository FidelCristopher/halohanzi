package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage7Part1Exercises = listOf(
    Exercise(
        id = "u150_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别轻易放弃。",
        targetPinyin = "Bié qīngyì fàngqì.",
        targetTranslation = "Jangan menyerah dengan mudah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("轻易:qīngyì", "别:Bié", "放弃。:fàngqì."),
        correctAnswer = "别,轻易,放弃。",
        audioToSpeak = "别轻易放弃。"
    ),
    Exercise(
        id = "u150_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条路很窄。",
        targetPinyin = "Zhètiáo lù hěn zhǎi.",
        targetTranslation = "Jalan ini sangat sempit.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "路:lù", "窄。:zhǎi.", "这条:Zhètiáo"),
        correctAnswer = "这条,路,很,窄。",
        audioToSpeak = "这条路很窄。"
    ),
    Exercise(
        id = "u150_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别轻易放弃。",
        targetPinyin = "Bié qīngyì fàngqì.",
        targetTranslation = "Jangan menyerah dengan mudah.",
        sentenceWithBlank = "____ 轻易 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "放弃。:fàngqì.", "轻易:qīngyì", "很:hěn"),
        correctAnswer = "别,放弃。",
        audioToSpeak = "别轻易放弃。"
    ),
    Exercise(
        id = "u150_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条路很窄。",
        targetPinyin = "Zhètiáo lù hěn zhǎi.",
        targetTranslation = "Jalan ini sangat sempit.",
        sentenceWithBlank = "____ 路 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "窄。:zhǎi.", "很:hěn", "路:lù"),
        correctAnswer = "这条,窄。",
        audioToSpeak = "这条路很窄。"
    ),
    Exercise(
        id = "u150_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻易",
        targetPinyin = "qīngyì",
        targetTranslation = "Dengan mudah",
        correctAnswer = "Dengan mudah",
        audioToSpeak = "轻易",
        pictureOptions = listOf(
            PictureOption("u150_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u150_s7_p1_opt1_1", "Dengan mudah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u150_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u150_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u150_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窄",
        targetPinyin = "zhǎi",
        targetTranslation = "Sempit",
        correctAnswer = "Sempit",
        audioToSpeak = "窄",
        pictureOptions = listOf(
            PictureOption("u150_s7_p1_opt2_1", "Sempit", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u150_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u150_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u150_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u150_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s7_p1_m3_1", "轻易", "qīngyì", "Dengan mudah"),
            MatchPairItem("u150_s7_p1_m3_2", "窄", "zhǎi", "Sempit")
        )
    ),

    Exercise(
        id = "u150_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dengan mudah",
        sentenceWithBlank = "轻易 (________)",
        targetHanzi = "轻易",
        targetPinyin = "qīngyì",
        correctAnswer = "qingyi",
        keyboardKeys = listOf("q", "i", "n", "g", "y", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "轻易"
    ),

    Exercise(
        id = "u150_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sempit",
        sentenceWithBlank = "窄 (________)",
        targetHanzi = "窄",
        targetPinyin = "zhǎi",
        correctAnswer = "zhai",
        keyboardKeys = listOf("z", "h", "a", "i", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "窄"
    ),

    Exercise(
        id = "u150_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 轻易 放弃。",
        targetPinyin = "Bié qīngyì fàngqì.",
        targetTranslation = "Jangan menyerah dengan mudah.",
        correctAnswer = "Jangan menyerah dengan mudah.",
        audioToSpeak = "别轻易放弃。",
        options = listOf(
            "Jangan menyerah dengan mudah.",
            "Silakan pesan makanan favoritmu dengan santai.",
            "Dia menyampaikan pidato.",
            "Pihak resmi merilis pengumuman."
        )
    ),

    Exercise(
        id = "u150_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这条 路 很 窄。",
        targetPinyin = "Zhètiáo lù hěn zhǎi.",
        targetTranslation = "Jalan ini sangat sempit.",
        correctAnswer = "Jalan ini sangat sempit.",
        illustrationRes = 0,
        audioToSpeak = "这条路很窄。",
        options = listOf(
            "Jalan ini sangat sempit.",
            "Murid mengangkat tangan bertanya pada guru.",
            "Jangan menyerah dengan mudah.",
            "Kesuksesan tidak bisa didapat dengan mudah."
        )
    ),

    Exercise(
        id = "u150_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan menyerah dengan mudah.",
        targetHanzi = "别 轻易 放弃。",
        targetPinyin = "Bié qīngyì fàngqì.",
        wordChips = listOf("轻易:qīngyì", "别:Bié", "放弃。:fàngqì."),
        correctAnswer = "别,轻易,放弃。",
        illustrationRes = 0,
        audioToSpeak = "别轻易放弃。"
    ),

    Exercise(
        id = "u150_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan ini sangat sempit.",
        targetHanzi = "这条 路 很 窄。",
        targetPinyin = "Zhètiáo lù hěn zhǎi.",
        wordChips = listOf("很:hěn", "路:lù", "窄。:zhǎi.", "这条:Zhètiáo"),
        correctAnswer = "这条,路,很,窄。",
        audioToSpeak = "这条路很窄。"
    )
)

val bab150Stage7Part2Exercises = listOf(
    Exercise(
        id = "u150_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窄",
        targetPinyin = "zhǎi",
        targetTranslation = "Sempit",
        correctAnswer = "Sempit",
        audioToSpeak = "窄",
        pictureOptions = listOf(
            PictureOption("u150_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u150_s7_p2_opt1_1", "Sempit", "", R.drawable.art_fam_home, true),
            PictureOption("u150_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u150_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻易",
        targetPinyin = "qīngyì",
        targetTranslation = "Dengan mudah",
        correctAnswer = "Dengan mudah",
        audioToSpeak = "轻易",
        pictureOptions = listOf(
            PictureOption("u150_s7_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u150_s7_p2_q2_pc1_opt4", "Dengan mudah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u150_s7_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u150_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u150_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s7_p2_m2_1", "轻易", "qīngyì", "Dengan mudah"),
            MatchPairItem("u150_s7_p2_m2_2", "窄", "zhǎi", "Sempit")
        )
    ),

    Exercise(
        id = "u150_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sempit",
        sentenceWithBlank = "窄 (________)",
        targetHanzi = "窄",
        targetPinyin = "zhǎi",
        correctAnswer = "zhai",
        keyboardKeys = listOf("z", "h", "a", "i", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "窄"
    ),

    Exercise(
        id = "u150_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成功 不是 轻易 就能 得到 的。",
        targetPinyin = "Chénggōng búshì qīngyì jiùnéng dédào de.",
        targetTranslation = "Kesuksesan tidak bisa didapat dengan mudah.",
        correctAnswer = "Kesuksesan tidak bisa didapat dengan mudah.",
        audioToSpeak = "成功不是轻易就能得到的。",
        options = listOf(
            "Kesuksesan tidak bisa didapat dengan mudah.",
            "Dia menyampaikan pidato.",
            "Pihak resmi merilis pengumuman.",
            "Selamat datang mengunjungi situs web kami."
        )
    ),

    Exercise(
        id = "u150_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "巷子 太 窄， 车 开不 进去。",
        targetPinyin = "Xiàngzi tài zhǎi, chē kāibú jìnqù.",
        targetTranslation = "Gangnya terlalu sempit, mobil tidak bisa masuk.",
        correctAnswer = "Gangnya terlalu sempit, mobil tidak bisa masuk.",
        illustrationRes = 0,
        audioToSpeak = "巷子太窄，车开不进去。",
        options = listOf(
            "Gangnya terlalu sempit, mobil tidak bisa masuk.",
            "Jangan menyerah dengan mudah.",
            "Jalan ini sangat sempit.",
            "Kesuksesan tidak bisa didapat dengan mudah."
        )
    ),

    Exercise(
        id = "u150_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kesuksesan tidak bisa didapat dengan mudah.",
        targetHanzi = "成功 不是 轻易 就能 得到 的。",
        targetPinyin = "Chénggōng búshì qīngyì jiùnéng dédào de.",
        wordChips = listOf("的。:de.", "成功:Chénggōng", "得到:dédào", "就能:jiùnéng", "不是:búshì", "轻易:qīngyì"),
        correctAnswer = "成功,不是,轻易,就能,得到,的。",
        illustrationRes = 0,
        audioToSpeak = "成功不是轻易就能得到的。"
    ),

    Exercise(
        id = "u150_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gangnya terlalu sempit, mobil tidak bisa masuk.",
        targetHanzi = "巷子 太 窄， 车 开不 进去。",
        targetPinyin = "Xiàngzi tài zhǎi, chē kāibú jìnqù.",
        wordChips = listOf("进去。:jìnqù.", "开不:kāibú", "窄，:zhǎi,", "车:chē", "巷子:Xiàngzi", "太:tài"),
        correctAnswer = "巷子,太,窄，,车,开不,进去。",
        audioToSpeak = "巷子太窄，车开不进去。"
    )
)
