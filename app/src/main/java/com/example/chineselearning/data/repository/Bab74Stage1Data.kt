package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab74Stage1Part1Exercises = listOf(
    Exercise(
        id = "u74_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个质量很好。",
        targetPinyin = "Zhège zhìliàng hěn hǎo.",
        targetTranslation = "Kualitas ini sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("质量:zhìliàng", "好。:hǎo.", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,质量,很,好。",
        audioToSpeak = "这个质量很好。"
    ),
    Exercise(
        id = "u74_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我保证按时完成。",
        targetPinyin = "Wǒ bǎozhèng ànshí wánchéng.",
        targetTranslation = "Saya menjamin selesai tepat waktu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("保证:bǎozhèng", "我:Wǒ", "完成。:wánchéng.", "按时:ànshí"),
        correctAnswer = "我,保证,按时,完成。",
        audioToSpeak = "我保证按时完成。"
    ),
    Exercise(
        id = "u74_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个质量很好。",
        targetPinyin = "Zhège zhìliàng hěn hǎo.",
        targetTranslation = "Kualitas ini sangat bagus.",
        sentenceWithBlank = "____ 质量 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好。:hǎo.", "质量:zhìliàng", "很:hěn"),
        correctAnswer = "这个,好。",
        audioToSpeak = "这个质量很好。"
    ),
    Exercise(
        id = "u74_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我保证按时完成。",
        targetPinyin = "Wǒ bǎozhèng ànshí wánchéng.",
        targetTranslation = "Saya menjamin selesai tepat waktu.",
        sentenceWithBlank = "____ 保证 按时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "完成。:wánchéng.", "保证:bǎozhèng", "按时:ànshí"),
        correctAnswer = "我,完成。",
        audioToSpeak = "我保证按时完成。"
    ),
    Exercise(
        id = "u74_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "质量",
        targetPinyin = "zhìliàng",
        targetTranslation = "Kualitas / mutu",
        correctAnswer = "Kualitas / mutu",
        audioToSpeak = "质量",
        pictureOptions = listOf(
            PictureOption("u74_s1_p1_opt1_1", "Kualitas / mutu", "", R.drawable.art_body_height, true),
            PictureOption("u74_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u74_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u74_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u74_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保证",
        targetPinyin = "bǎozhèng",
        targetTranslation = "Menjamin / jaminan",
        correctAnswer = "Menjamin / jaminan",
        audioToSpeak = "保证",
        pictureOptions = listOf(
            PictureOption("u74_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u74_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u74_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u74_s1_p1_opt2_1", "Menjamin / jaminan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u74_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺点",
        targetPinyin = "quēdiǎn",
        targetTranslation = "Kekurangan / cacat",
        correctAnswer = "Kekurangan / cacat",
        audioToSpeak = "缺点",
        pictureOptions = listOf(
            PictureOption("u74_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u74_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u74_s1_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u74_s1_p1_q3_pc1_opt3", "Kekurangan / cacat", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u74_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s1_p1_m3_1", "质量", "zhìliàng", "Kualitas / mutu"),
            MatchPairItem("u74_s1_p1_m3_2", "保证", "bǎozhèng", "Menjamin / jaminan"),
            MatchPairItem("u74_s1_p1_m3_3", "缺点", "quēdiǎn", "Kekurangan / cacat")
        )
    ),

    Exercise(
        id = "u74_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kualitas / mutu",
        sentenceWithBlank = "质量 (________)",
        targetHanzi = "质量",
        targetPinyin = "zhìliàng",
        correctAnswer = "zhiliang",
        keyboardKeys = listOf("z", "h", "i", "l", "a", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "质量"
    ),

    Exercise(
        id = "u74_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjamin / jaminan",
        sentenceWithBlank = "保证 (________)",
        targetHanzi = "保证",
        targetPinyin = "bǎozhèng",
        correctAnswer = "baozheng",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "e", "n", "g", "i", "u", "s", "t"),
        audioToSpeak = "保证"
    ),

    Exercise(
        id = "u74_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 质量 很 好。",
        targetPinyin = "Zhège zhìliàng hěn hǎo.",
        targetTranslation = "Kualitas ini sangat bagus.",
        correctAnswer = "Kualitas ini sangat bagus.",
        audioToSpeak = "这个质量很好。",
        options = listOf(
            "Kualitas ini sangat bagus.",
            "Ini merek apa?",
            "Berita ini palsu.",
            "Dia meraih sebuah medali emas dalam pertandingan."
        )
    ),

    Exercise(
        id = "u74_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 保证 按时 完成。",
        targetPinyin = "Wǒ bǎozhèng ànshí wánchéng.",
        targetTranslation = "Saya menjamin selesai tepat waktu.",
        correctAnswer = "Saya menjamin selesai tepat waktu.",
        illustrationRes = 0,
        audioToSpeak = "我保证按时完成。",
        options = listOf(
            "Saya menjamin selesai tepat waktu.",
            "Dia meraih sebuah medali emas dalam pertandingan.",
            "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
            "Kurangi penggunaan kantong plastik."
        )
    ),

    Exercise(
        id = "u74_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kualitas ini sangat bagus.",
        targetHanzi = "这个 质量 很 好。",
        targetPinyin = "Zhège zhìliàng hěn hǎo.",
        wordChips = listOf("质量:zhìliàng", "好。:hǎo.", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,质量,很,好。",
        illustrationRes = 0,
        audioToSpeak = "这个质量很好。"
    ),

    Exercise(
        id = "u74_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menjamin selesai tepat waktu.",
        targetHanzi = "我 保证 按时 完成。",
        targetPinyin = "Wǒ bǎozhèng ànshí wánchéng.",
        wordChips = listOf("保证:bǎozhèng", "我:Wǒ", "完成。:wánchéng.", "按时:ànshí"),
        correctAnswer = "我,保证,按时,完成。",
        audioToSpeak = "我保证按时完成。"
    )
)

val bab74Stage1Part2Exercises = listOf(
    Exercise(
        id = "u74_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保证",
        targetPinyin = "bǎozhèng",
        targetTranslation = "Menjamin / jaminan",
        correctAnswer = "Menjamin / jaminan",
        audioToSpeak = "保证",
        pictureOptions = listOf(
            PictureOption("u74_s1_p2_opt1_1", "Menjamin / jaminan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u74_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u74_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u74_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u74_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺点",
        targetPinyin = "quēdiǎn",
        targetTranslation = "Kekurangan / cacat",
        correctAnswer = "Kekurangan / cacat",
        audioToSpeak = "缺点",
        pictureOptions = listOf(
            PictureOption("u74_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u74_s1_p2_opt2_1", "Kekurangan / cacat", "", R.drawable.art_time_clock, true),
            PictureOption("u74_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u74_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u74_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "质量",
        targetPinyin = "zhìliàng",
        targetTranslation = "Kualitas / mutu",
        correctAnswer = "Kualitas / mutu",
        audioToSpeak = "质量",
        pictureOptions = listOf(
            PictureOption("u74_s1_p2_q3_pc1_opt2", "Kualitas / mutu", "", R.drawable.art_body_height, true),
            PictureOption("u74_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u74_s1_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u74_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u74_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s1_p2_m3_1", "质量", "zhìliàng", "Kualitas / mutu"),
            MatchPairItem("u74_s1_p2_m3_2", "保证", "bǎozhèng", "Menjamin / jaminan"),
            MatchPairItem("u74_s1_p2_m3_3", "缺点", "quēdiǎn", "Kekurangan / cacat")
        )
    ),

    Exercise(
        id = "u74_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjamin / jaminan",
        sentenceWithBlank = "保证 (________)",
        targetHanzi = "保证",
        targetPinyin = "bǎozhèng",
        correctAnswer = "baozheng",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "e", "n", "g", "i", "u", "s", "t"),
        audioToSpeak = "保证"
    ),

    Exercise(
        id = "u74_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kekurangan / cacat",
        sentenceWithBlank = "缺点 (________)",
        targetHanzi = "缺点",
        targetPinyin = "quēdiǎn",
        correctAnswer = "quedian",
        keyboardKeys = listOf("q", "u", "e", "d", "i", "a", "n", "o", "g", "h", "s", "t"),
        audioToSpeak = "缺点"
    ),

    Exercise(
        id = "u74_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个人 都 有 优点 和 缺点。",
        targetPinyin = "Měigèrén dōu yǒu yōudiǎn hé quēdiǎn.",
        targetTranslation = "Setiap orang memiliki kelebihan dan kekurangan.",
        correctAnswer = "Setiap orang memiliki kelebihan dan kekurangan.",
        audioToSpeak = "每个人都有优点和缺点。",
        options = listOf(
            "Setiap orang memiliki kelebihan dan kekurangan.",
            "Berita ini palsu.",
            "Dia meraih sebuah medali emas dalam pertandingan.",
            "Membeli barang harus hati-hati, jangan terbeli barang palsu."
        )
    ),

    Exercise(
        id = "u74_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 保证 产品 质量 没 问题。",
        targetPinyin = "Wǒmen bǎozhèng chǎnpǐn zhìliàng méi wèntí.",
        targetTranslation = "Kami menjamin kualitas produk tidak bermasalah.",
        correctAnswer = "Kami menjamin kualitas produk tidak bermasalah.",
        illustrationRes = 0,
        audioToSpeak = "我们保证产品质量没问题。",
        options = listOf(
            "Kami menjamin kualitas produk tidak bermasalah.",
            "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
            "Kurangi penggunaan kantong plastik.",
            "Bahannya sudah siap."
        )
    ),

    Exercise(
        id = "u74_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang memiliki kelebihan dan kekurangan.",
        targetHanzi = "每个人 都 有 优点 和 缺点。",
        targetPinyin = "Měigèrén dōu yǒu yōudiǎn hé quēdiǎn.",
        wordChips = listOf("优点:yōudiǎn", "有:yǒu", "和:hé", "缺点。:quēdiǎn.", "每个人:Měigèrén", "都:dōu"),
        correctAnswer = "每个人,都,有,优点,和,缺点。",
        illustrationRes = 0,
        audioToSpeak = "每个人都有优点和缺点。"
    ),

    Exercise(
        id = "u74_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menjamin kualitas produk tidak bermasalah.",
        targetHanzi = "我们 保证 产品 质量 没 问题。",
        targetPinyin = "Wǒmen bǎozhèng chǎnpǐn zhìliàng méi wèntí.",
        wordChips = listOf("质量:zhìliàng", "我们:Wǒmen", "问题。:wèntí.", "没:méi", "产品:chǎnpǐn", "保证:bǎozhèng"),
        correctAnswer = "我们,保证,产品,质量,没,问题。",
        audioToSpeak = "我们保证产品质量没问题。"
    )
)
