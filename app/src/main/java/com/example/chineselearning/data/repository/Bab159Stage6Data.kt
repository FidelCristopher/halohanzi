package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage6Part1Exercises = listOf(
    Exercise(
        id = "u159_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里没有年龄限制。",
        targetPinyin = "Zhèlǐ méiyǒu niánlíng xiànzhì.",
        targetTranslation = "Di sini tidak ada batasan usia.",
        dialogueSpeakerText = "未来会更好。",
        dialogueSpeakerPinyin = "Wèilái huì gèng hǎo.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("限制。:xiànzhì.", "年龄:niánlíng", "这里:Zhèlǐ", "没有:méiyǒu"),
        correctAnswer = "这里,没有,年龄,限制。",
        audioToSpeak = "这里没有年龄限制。"
    ),
    Exercise(
        id = "u159_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "未来会更好。",
        targetPinyin = "Wèilái huì gèng hǎo.",
        targetTranslation = "Masa depan akan lebih baik.",
        dialogueSpeakerText = "这里没有年龄限制。",
        dialogueSpeakerPinyin = "Zhèlǐ méiyǒu niánlíng xiànzhì.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("更:gèng", "会:huì", "未来:Wèilái", "好。:hǎo."),
        correctAnswer = "未来,会,更,好。",
        audioToSpeak = "未来会更好。"
    ),
    Exercise(
        id = "u159_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里没有年龄限制。",
        targetPinyin = "Zhèlǐ méiyǒu niánlíng xiànzhì.",
        targetTranslation = "Di sini tidak ada batasan usia.",
        sentenceWithBlank = "____ 没有 年龄 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "限制。:xiànzhì.", "年龄:niánlíng", "没有:méiyǒu"),
        correctAnswer = "这里,限制。",
        audioToSpeak = "这里没有年龄限制。"
    ),
    Exercise(
        id = "u159_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "未来会更好。",
        targetPinyin = "Wèilái huì gèng hǎo.",
        targetTranslation = "Masa depan akan lebih baik.",
        sentenceWithBlank = "____ 会 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("未来:Wèilái", "好。:hǎo.", "更:gèng", "会:huì"),
        correctAnswer = "未来,好。",
        audioToSpeak = "未来会更好。"
    ),
    Exercise(
        id = "u159_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "限制",
        targetPinyin = "xiànzhì",
        targetTranslation = "Membatasi / batasan",
        correctAnswer = "Membatasi / batasan",
        audioToSpeak = "限制",
        pictureOptions = listOf(
            PictureOption("u159_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u159_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u159_s6_p1_opt1_1", "Membatasi / batasan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u159_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u159_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设备",
        targetPinyin = "shèbèi",
        targetTranslation = "Peralatan / perangkat",
        correctAnswer = "Peralatan / perangkat",
        audioToSpeak = "设备",
        pictureOptions = listOf(
            PictureOption("u159_s6_p1_opt2_1", "Peralatan / perangkat", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u159_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u159_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u159_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u159_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未来",
        targetPinyin = "wèilái",
        targetTranslation = "Masa depan",
        correctAnswer = "Masa depan",
        audioToSpeak = "未来",
        pictureOptions = listOf(
            PictureOption("u159_s6_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u159_s6_p1_q3_pc1_opt2", "Masa depan", "", R.drawable.art_gram_future, true),
            PictureOption("u159_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u159_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u159_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s6_p1_m3_1", "限制", "xiànzhì", "Membatasi / batasan"),
            MatchPairItem("u159_s6_p1_m3_2", "设备", "shèbèi", "Peralatan / perangkat"),
            MatchPairItem("u159_s6_p1_m3_3", "未来", "wèilái", "Masa depan")
        )
    ),

    Exercise(
        id = "u159_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membatasi / batasan",
        sentenceWithBlank = "限制 (________)",
        targetHanzi = "限制",
        targetPinyin = "xiànzhì",
        correctAnswer = "xianzhi",
        keyboardKeys = listOf("x", "i", "a", "n", "z", "h", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "限制"
    ),

    Exercise(
        id = "u159_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peralatan / perangkat",
        sentenceWithBlank = "设备 (________)",
        targetHanzi = "设备",
        targetPinyin = "shèbèi",
        correctAnswer = "shebei",
        keyboardKeys = listOf("s", "h", "e", "b", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "设备"
    ),

    Exercise(
        id = "u159_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 没有 年龄 限制。",
        targetPinyin = "Zhèlǐ méiyǒu niánlíng xiànzhì.",
        targetTranslation = "Di sini tidak ada batasan usia.",
        correctAnswer = "Di sini tidak ada batasan usia.",
        audioToSpeak = "这里没有年龄限制。",
        options = listOf(
            "Di sini tidak ada batasan usia.",
            "Kami menyediakan layanan bermutu tinggi.",
            "Kualitas produk toko ini sangat bagus.",
            "Semua orang suka membeli produk bermutu tinggi."
        )
    ),

    Exercise(
        id = "u159_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "未来 会 更 好。",
        targetPinyin = "Wèilái huì gèng hǎo.",
        targetTranslation = "Masa depan akan lebih baik.",
        correctAnswer = "Masa depan akan lebih baik.",
        illustrationRes = 0,
        audioToSpeak = "未来会更好。",
        options = listOf(
            "Masa depan akan lebih baik.",
            "Di sini tidak ada batasan usia.",
            "Sekolah membeli banyak peralatan baru.",
            "Kami penuh harapan terhadap masa depan."
        )
    ),

    Exercise(
        id = "u159_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini tidak ada batasan usia.",
        targetHanzi = "这里 没有 年龄 限制。",
        targetPinyin = "Zhèlǐ méiyǒu niánlíng xiànzhì.",
        wordChips = listOf("限制。:xiànzhì.", "年龄:niánlíng", "这里:Zhèlǐ", "没有:méiyǒu"),
        correctAnswer = "这里,没有,年龄,限制。",
        illustrationRes = 0,
        audioToSpeak = "这里没有年龄限制。"
    ),

    Exercise(
        id = "u159_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masa depan akan lebih baik.",
        targetHanzi = "未来 会 更 好。",
        targetPinyin = "Wèilái huì gèng hǎo.",
        wordChips = listOf("更:gèng", "会:huì", "未来:Wèilái", "好。:hǎo."),
        correctAnswer = "未来,会,更,好。",
        audioToSpeak = "未来会更好。"
    )
)

val bab159Stage6Part2Exercises = listOf(
    Exercise(
        id = "u159_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设备",
        targetPinyin = "shèbèi",
        targetTranslation = "Peralatan / perangkat",
        correctAnswer = "Peralatan / perangkat",
        audioToSpeak = "设备",
        pictureOptions = listOf(
            PictureOption("u159_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u159_s6_p2_opt1_1", "Peralatan / perangkat", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u159_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u159_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u159_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未来",
        targetPinyin = "wèilái",
        targetTranslation = "Masa depan",
        correctAnswer = "Masa depan",
        audioToSpeak = "未来",
        pictureOptions = listOf(
            PictureOption("u159_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u159_s6_p2_opt2_1", "Masa depan", "", R.drawable.art_gram_future, true),
            PictureOption("u159_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u159_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u159_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "限制",
        targetPinyin = "xiànzhì",
        targetTranslation = "Membatasi / batasan",
        correctAnswer = "Membatasi / batasan",
        audioToSpeak = "限制",
        pictureOptions = listOf(
            PictureOption("u159_s6_p2_q3_pc1_opt3", "Membatasi / batasan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u159_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u159_s6_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u159_s6_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u159_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s6_p2_m3_1", "限制", "xiànzhì", "Membatasi / batasan"),
            MatchPairItem("u159_s6_p2_m3_2", "设备", "shèbèi", "Peralatan / perangkat"),
            MatchPairItem("u159_s6_p2_m3_3", "未来", "wèilái", "Masa depan")
        )
    ),

    Exercise(
        id = "u159_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peralatan / perangkat",
        sentenceWithBlank = "设备 (________)",
        targetHanzi = "设备",
        targetPinyin = "shèbèi",
        correctAnswer = "shebei",
        keyboardKeys = listOf("s", "h", "e", "b", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "设备"
    ),

    Exercise(
        id = "u159_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masa depan",
        sentenceWithBlank = "未来 (________)",
        targetHanzi = "未来",
        targetPinyin = "wèilái",
        correctAnswer = "weilai",
        keyboardKeys = listOf("w", "e", "i", "l", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "未来"
    ),

    Exercise(
        id = "u159_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 买了 很 多 新 设备。",
        targetPinyin = "Xuéxiào mǎile hěn duō xīn shèbèi.",
        targetTranslation = "Sekolah membeli banyak peralatan baru.",
        correctAnswer = "Sekolah membeli banyak peralatan baru.",
        audioToSpeak = "学校买了很多新设备。",
        options = listOf(
            "Sekolah membeli banyak peralatan baru.",
            "Kualitas produk toko ini sangat bagus.",
            "Semua orang suka membeli produk bermutu tinggi.",
            "Kami sudah menyusun rencana."
        )
    ),

    Exercise(
        id = "u159_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 对 未来 充满 希望。",
        targetPinyin = "Wǒmen duì wèilái chōngmǎn xīwàng.",
        targetTranslation = "Kami penuh harapan terhadap masa depan.",
        correctAnswer = "Kami penuh harapan terhadap masa depan.",
        illustrationRes = 0,
        audioToSpeak = "我们对未来充满希望。",
        options = listOf(
            "Kami penuh harapan terhadap masa depan.",
            "Masa depan akan lebih baik.",
            "Sekolah membeli banyak peralatan baru.",
            "Di sana ada sebuah kolam air."
        )
    ),

    Exercise(
        id = "u159_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah membeli banyak peralatan baru.",
        targetHanzi = "学校 买了 很 多 新 设备。",
        targetPinyin = "Xuéxiào mǎile hěn duō xīn shèbèi.",
        wordChips = listOf("新:xīn", "很:hěn", "买了:mǎile", "学校:Xuéxiào", "多:duō", "设备。:shèbèi."),
        correctAnswer = "学校,买了,很,多,新,设备。",
        illustrationRes = 0,
        audioToSpeak = "学校买了很多新设备。"
    ),

    Exercise(
        id = "u159_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami penuh harapan terhadap masa depan.",
        targetHanzi = "我们 对 未来 充满 希望。",
        targetPinyin = "Wǒmen duì wèilái chōngmǎn xīwàng.",
        wordChips = listOf("希望。:xīwàng.", "我们:Wǒmen", "充满:chōngmǎn", "未来:wèilái", "对:duì"),
        correctAnswer = "我们,对,未来,充满,希望。",
        audioToSpeak = "我们对未来充满希望。"
    )
)
