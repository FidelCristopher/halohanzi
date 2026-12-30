package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab75Stage3Part1Exercises = listOf(
    Exercise(
        id = "u75_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人数增加了。",
        targetPinyin = "Rénshù zēngjiā le.",
        targetTranslation = "Jumlah orangnya bertambah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "增加:zēngjiā", "人数:Rénshù"),
        correctAnswer = "人数,增加,了。",
        audioToSpeak = "人数增加了。"
    ),
    Exercise(
        id = "u75_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "压力减轻了很多。",
        targetPinyin = "Yālì jiǎnqīng le hěnduō.",
        targetTranslation = "Tekanannya jauh berkurang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "压力:Yālì", "减轻:jiǎnqīng", "很多。:hěnduō."),
        correctAnswer = "压力,减轻,了,很多。",
        audioToSpeak = "压力减轻了很多。"
    ),
    Exercise(
        id = "u75_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人数增加了。",
        targetPinyin = "Rénshù zēngjiā le.",
        targetTranslation = "Jumlah orangnya bertambah.",
        sentenceWithBlank = "____ 增加 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人数:Rénshù", "了。:le.", "增加:zēngjiā", "了:le"),
        correctAnswer = "人数,了。",
        audioToSpeak = "人数增加了。"
    ),
    Exercise(
        id = "u75_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "压力减轻了很多。",
        targetPinyin = "Yālì jiǎnqīng le hěnduō.",
        targetTranslation = "Tekanannya jauh berkurang.",
        sentenceWithBlank = "____ 减轻 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("压力:Yālì", "很多。:hěnduō.", "了:le", "减轻:jiǎnqīng"),
        correctAnswer = "压力,很多。",
        audioToSpeak = "压力减轻了很多。"
    ),
    Exercise(
        id = "u75_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增加",
        targetPinyin = "zēngjiā",
        targetTranslation = "Menambah / meningkat",
        correctAnswer = "Menambah / meningkat",
        audioToSpeak = "增加",
        pictureOptions = listOf(
            PictureOption("u75_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u75_s3_p1_opt1_1", "Menambah / meningkat", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u75_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u75_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u75_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减少",
        targetPinyin = "jiǎnshǎo",
        targetTranslation = "Mengurangi / berkurang",
        correctAnswer = "Mengurangi / berkurang",
        audioToSpeak = "减少",
        pictureOptions = listOf(
            PictureOption("u75_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u75_s3_p1_opt2_1", "Mengurangi / berkurang", "", R.drawable.art_person_murid, true),
            PictureOption("u75_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u75_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u75_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减轻",
        targetPinyin = "jiǎnqīng",
        targetTranslation = "Meringankan beban",
        correctAnswer = "Meringankan beban",
        audioToSpeak = "减轻",
        pictureOptions = listOf(
            PictureOption("u75_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u75_s3_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u75_s3_p1_q3_pc1_opt4", "Meringankan beban", "", R.drawable.art_emotion_worry, true),
            PictureOption("u75_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u75_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s3_p1_m3_1", "增加", "zēngjiā", "Menambah / meningkat"),
            MatchPairItem("u75_s3_p1_m3_2", "减少", "jiǎnshǎo", "Mengurangi / berkurang"),
            MatchPairItem("u75_s3_p1_m3_3", "减轻", "jiǎnqīng", "Meringankan beban")
        )
    ),

    Exercise(
        id = "u75_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menambah / meningkat",
        sentenceWithBlank = "增加 (________)",
        targetHanzi = "增加",
        targetPinyin = "zēngjiā",
        correctAnswer = "zengjia",
        keyboardKeys = listOf("z", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "增加"
    ),

    Exercise(
        id = "u75_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengurangi / berkurang",
        sentenceWithBlank = "减少 (________)",
        targetHanzi = "减少",
        targetPinyin = "jiǎnshǎo",
        correctAnswer = "jianshao",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "o", "e", "u", "g", "t", "l"),
        audioToSpeak = "减少"
    ),

    Exercise(
        id = "u75_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人数 增加 了。",
        targetPinyin = "Rénshù zēngjiā le.",
        targetTranslation = "Jumlah orangnya bertambah.",
        correctAnswer = "Jumlah orangnya bertambah.",
        audioToSpeak = "人数增加了。",
        options = listOf(
            "Jumlah orangnya bertambah.",
            "Dia bergabung dengan perusahaan internasional tahun lalu.",
            "Tekanannya jauh berkurang.",
            "Kita harus mengurangi penggunaan plastik."
        )
    ),

    Exercise(
        id = "u75_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "压力 减轻 了 很多。",
        targetPinyin = "Yālì jiǎnqīng le hěnduō.",
        targetTranslation = "Tekanannya jauh berkurang.",
        correctAnswer = "Tekanannya jauh berkurang.",
        illustrationRes = 0,
        audioToSpeak = "压力减轻了很多。",
        options = listOf(
            "Tekanannya jauh berkurang.",
            "Suhu udaranya turun.",
            "Harganya turun cukup banyak.",
            "Perusahaan sedang mencari cara untuk menurunkan biaya."
        )
    ),

    Exercise(
        id = "u75_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumlah orangnya bertambah.",
        targetHanzi = "人数 增加 了。",
        targetPinyin = "Rénshù zēngjiā le.",
        wordChips = listOf("了。:le.", "增加:zēngjiā", "人数:Rénshù"),
        correctAnswer = "人数,增加,了。",
        illustrationRes = 0,
        audioToSpeak = "人数增加了。"
    ),

    Exercise(
        id = "u75_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tekanannya jauh berkurang.",
        targetHanzi = "压力 减轻 了 很多。",
        targetPinyin = "Yālì jiǎnqīng le hěnduō.",
        wordChips = listOf("了:le", "压力:Yālì", "减轻:jiǎnqīng", "很多。:hěnduō."),
        correctAnswer = "压力,减轻,了,很多。",
        audioToSpeak = "压力减轻了很多。"
    )
)

val bab75Stage3Part2Exercises = listOf(
    Exercise(
        id = "u75_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减少",
        targetPinyin = "jiǎnshǎo",
        targetTranslation = "Mengurangi / berkurang",
        correctAnswer = "Mengurangi / berkurang",
        audioToSpeak = "减少",
        pictureOptions = listOf(
            PictureOption("u75_s3_p2_opt1_1", "Mengurangi / berkurang", "", R.drawable.art_person_murid, true),
            PictureOption("u75_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u75_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u75_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u75_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减轻",
        targetPinyin = "jiǎnqīng",
        targetTranslation = "Meringankan beban",
        correctAnswer = "Meringankan beban",
        audioToSpeak = "减轻",
        pictureOptions = listOf(
            PictureOption("u75_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u75_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u75_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u75_s3_p2_opt2_1", "Meringankan beban", "", R.drawable.art_emotion_worry, true)
        )
    ),

    Exercise(
        id = "u75_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增加",
        targetPinyin = "zēngjiā",
        targetTranslation = "Menambah / meningkat",
        correctAnswer = "Menambah / meningkat",
        audioToSpeak = "增加",
        pictureOptions = listOf(
            PictureOption("u75_s3_p2_q3_pc1_opt1", "Menambah / meningkat", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u75_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u75_s3_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u75_s3_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u75_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s3_p2_m3_1", "增加", "zēngjiā", "Menambah / meningkat"),
            MatchPairItem("u75_s3_p2_m3_2", "减少", "jiǎnshǎo", "Mengurangi / berkurang"),
            MatchPairItem("u75_s3_p2_m3_3", "减轻", "jiǎnqīng", "Meringankan beban")
        )
    ),

    Exercise(
        id = "u75_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengurangi / berkurang",
        sentenceWithBlank = "减少 (________)",
        targetHanzi = "减少",
        targetPinyin = "jiǎnshǎo",
        correctAnswer = "jianshao",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "o", "e", "u", "g", "t", "l"),
        audioToSpeak = "减少"
    ),

    Exercise(
        id = "u75_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meringankan beban",
        sentenceWithBlank = "减轻 (________)",
        targetHanzi = "减轻",
        targetPinyin = "jiǎnqīng",
        correctAnswer = "jianqing",
        keyboardKeys = listOf("j", "i", "a", "n", "q", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "减轻"
    ),

    Exercise(
        id = "u75_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 减少 塑料 的 使用。",
        targetPinyin = "Wǒmen yào jiǎnshǎo sùliào de shǐyòng.",
        targetTranslation = "Kita harus mengurangi penggunaan plastik.",
        correctAnswer = "Kita harus mengurangi penggunaan plastik.",
        audioToSpeak = "我们要减少塑料的使用。",
        options = listOf(
            "Kita harus mengurangi penggunaan plastik.",
            "Jumlah orangnya bertambah.",
            "Tekanannya jauh berkurang.",
            "Banyak berolahraga dapat meringankan stres kerja."
        )
    ),

    Exercise(
        id = "u75_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 锻炼 可以 减轻 工作 压力。",
        targetPinyin = "Duō duànliàn kěyǐ jiǎnqīng gōngzuò yālì.",
        targetTranslation = "Banyak berolahraga dapat meringankan stres kerja.",
        correctAnswer = "Banyak berolahraga dapat meringankan stres kerja.",
        illustrationRes = 0,
        audioToSpeak = "多锻炼可以减轻工作压力。",
        options = listOf(
            "Banyak berolahraga dapat meringankan stres kerja.",
            "Harganya turun cukup banyak.",
            "Perusahaan sedang mencari cara untuk menurunkan biaya.",
            "Beberapa hari terakhir suhu turun dengan jelas."
        )
    ),

    Exercise(
        id = "u75_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mengurangi penggunaan plastik.",
        targetHanzi = "我们 要 减少 塑料 的 使用。",
        targetPinyin = "Wǒmen yào jiǎnshǎo sùliào de shǐyòng.",
        wordChips = listOf("塑料:sùliào", "使用。:shǐyòng.", "减少:jiǎnshǎo", "的:de", "我们:Wǒmen", "要:yào"),
        correctAnswer = "我们,要,减少,塑料,的,使用。",
        illustrationRes = 0,
        audioToSpeak = "我们要减少塑料的使用。"
    ),

    Exercise(
        id = "u75_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak berolahraga dapat meringankan stres kerja.",
        targetHanzi = "多 锻炼 可以 减轻 工作 压力。",
        targetPinyin = "Duō duànliàn kěyǐ jiǎnqīng gōngzuò yālì.",
        wordChips = listOf("多:Duō", "可以:kěyǐ", "工作:gōngzuò", "压力。:yālì.", "减轻:jiǎnqīng", "锻炼:duànliàn"),
        correctAnswer = "多,锻炼,可以,减轻,工作,压力。",
        audioToSpeak = "多锻炼可以减轻工作压力。"
    )
)
