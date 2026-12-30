package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage1Part1Exercises = listOf(
    Exercise(
        id = "u167_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我步行去学校。",
        targetPinyin = "Wǒ bùxíng qù xuéxiào.",
        targetTranslation = "Saya berjalan kaki ke sekolah.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "学校。:xuéxiào.", "步行:bùxíng", "去:qù"),
        correctAnswer = "我,步行,去,学校。",
        audioToSpeak = "我步行去学校。"
    ),
    Exercise(
        id = "u167_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老人慢慢地行走。",
        targetPinyin = "Lǎorén mànmàn de xíngzǒu.",
        targetTranslation = "Orang tua itu berjalan dengan perlahan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("行走。:xíngzǒu.", "地:de", "老人:Lǎorén", "慢慢:mànmàn"),
        correctAnswer = "老人,慢慢,地,行走。",
        audioToSpeak = "老人慢慢地行走。"
    ),
    Exercise(
        id = "u167_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我步行去学校。",
        targetPinyin = "Wǒ bùxíng qù xuéxiào.",
        targetTranslation = "Saya berjalan kaki ke sekolah.",
        sentenceWithBlank = "____ 步行 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "学校。:xuéxiào.", "步行:bùxíng", "去:qù"),
        correctAnswer = "我,学校。",
        audioToSpeak = "我步行去学校。"
    ),
    Exercise(
        id = "u167_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老人慢慢地行走。",
        targetPinyin = "Lǎorén mànmàn de xíngzǒu.",
        targetTranslation = "Orang tua itu berjalan dengan perlahan.",
        sentenceWithBlank = "____ 慢慢 地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老人:Lǎorén", "行走。:xíngzǒu.", "地:de", "慢慢:mànmàn"),
        correctAnswer = "老人,行走。",
        audioToSpeak = "老人慢慢地行走。"
    ),
    Exercise(
        id = "u167_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步行",
        targetPinyin = "bùxíng",
        targetTranslation = "Berjalan kaki",
        correctAnswer = "Berjalan kaki",
        audioToSpeak = "步行",
        pictureOptions = listOf(
            PictureOption("u167_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u167_s1_p1_opt1_1", "Berjalan kaki", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u167_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u167_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u167_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行走",
        targetPinyin = "xíngzǒu",
        targetTranslation = "Berjalan",
        correctAnswer = "Berjalan",
        audioToSpeak = "行走",
        pictureOptions = listOf(
            PictureOption("u167_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u167_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u167_s1_p1_opt2_1", "Berjalan", "", R.drawable.art_trans_go, true),
            PictureOption("u167_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u167_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进一步",
        targetPinyin = "jìnyíbù",
        targetTranslation = "Lebih lanjut",
        correctAnswer = "Lebih lanjut",
        audioToSpeak = "进一步",
        pictureOptions = listOf(
            PictureOption("u167_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u167_s1_p1_q3_pc1_opt4", "Lebih lanjut", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u167_s1_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u167_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u167_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s1_p1_m3_1", "步行", "bùxíng", "Berjalan kaki"),
            MatchPairItem("u167_s1_p1_m3_2", "行走", "xíngzǒu", "Berjalan"),
            MatchPairItem("u167_s1_p1_m3_3", "进一步", "jìnyíbù", "Lebih lanjut")
        )
    ),

    Exercise(
        id = "u167_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berjalan kaki",
        sentenceWithBlank = "步行 (________)",
        targetHanzi = "步行",
        targetPinyin = "bùxíng",
        correctAnswer = "buxing",
        keyboardKeys = listOf("b", "u", "x", "i", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "步行"
    ),

    Exercise(
        id = "u167_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berjalan",
        sentenceWithBlank = "行走 (________)",
        targetHanzi = "行走",
        targetPinyin = "xíngzǒu",
        correctAnswer = "xingzou",
        keyboardKeys = listOf("x", "i", "n", "g", "z", "o", "u", "a", "e", "h", "s", "t"),
        audioToSpeak = "行走"
    ),

    Exercise(
        id = "u167_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 步行 去 学校。",
        targetPinyin = "Wǒ bùxíng qù xuéxiào.",
        targetTranslation = "Saya berjalan kaki ke sekolah.",
        correctAnswer = "Saya berjalan kaki ke sekolah.",
        audioToSpeak = "我步行去学校。",
        options = listOf(
            "Saya berjalan kaki ke sekolah.",
            "Di jalan kendaraannya sangat banyak.",
            "Dia bisa mengemudi mobil.",
            "Dimohon pemilik kendaraan ini datang kemari."
        )
    ),

    Exercise(
        id = "u167_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老人 慢慢 地 行走。",
        targetPinyin = "Lǎorén mànmàn de xíngzǒu.",
        targetTranslation = "Orang tua itu berjalan dengan perlahan.",
        correctAnswer = "Orang tua itu berjalan dengan perlahan.",
        illustrationRes = 0,
        audioToSpeak = "老人慢慢地行走。",
        options = listOf(
            "Orang tua itu berjalan dengan perlahan.",
            "Dimohon pemilik kendaraan ini datang kemari.",
            "Ayah sangat berhati-hati saat mengemudi.",
            "Kereta api akan segera berangkat."
        )
    ),

    Exercise(
        id = "u167_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya berjalan kaki ke sekolah.",
        targetHanzi = "我 步行 去 学校。",
        targetPinyin = "Wǒ bùxíng qù xuéxiào.",
        wordChips = listOf("我:Wǒ", "学校。:xuéxiào.", "步行:bùxíng", "去:qù"),
        correctAnswer = "我,步行,去,学校。",
        illustrationRes = 0,
        audioToSpeak = "我步行去学校。"
    ),

    Exercise(
        id = "u167_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua itu berjalan dengan perlahan.",
        targetHanzi = "老人 慢慢 地 行走。",
        targetPinyin = "Lǎorén mànmàn de xíngzǒu.",
        wordChips = listOf("行走。:xíngzǒu.", "地:de", "老人:Lǎorén", "慢慢:mànmàn"),
        correctAnswer = "老人,慢慢,地,行走。",
        audioToSpeak = "老人慢慢地行走。"
    )
)

val bab167Stage1Part2Exercises = listOf(
    Exercise(
        id = "u167_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行走",
        targetPinyin = "xíngzǒu",
        targetTranslation = "Berjalan",
        correctAnswer = "Berjalan",
        audioToSpeak = "行走",
        pictureOptions = listOf(
            PictureOption("u167_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u167_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u167_s1_p2_opt1_1", "Berjalan", "", R.drawable.art_trans_go, true),
            PictureOption("u167_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u167_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进一步",
        targetPinyin = "jìnyíbù",
        targetTranslation = "Lebih lanjut",
        correctAnswer = "Lebih lanjut",
        audioToSpeak = "进一步",
        pictureOptions = listOf(
            PictureOption("u167_s1_p2_opt2_1", "Lebih lanjut", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u167_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u167_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u167_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u167_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步行",
        targetPinyin = "bùxíng",
        targetTranslation = "Berjalan kaki",
        correctAnswer = "Berjalan kaki",
        audioToSpeak = "步行",
        pictureOptions = listOf(
            PictureOption("u167_s1_p2_q3_pc1_opt1", "Berjalan kaki", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u167_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u167_s1_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u167_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u167_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s1_p2_m3_1", "步行", "bùxíng", "Berjalan kaki"),
            MatchPairItem("u167_s1_p2_m3_2", "行走", "xíngzǒu", "Berjalan"),
            MatchPairItem("u167_s1_p2_m3_3", "进一步", "jìnyíbù", "Lebih lanjut")
        )
    ),

    Exercise(
        id = "u167_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berjalan",
        sentenceWithBlank = "行走 (________)",
        targetHanzi = "行走",
        targetPinyin = "xíngzǒu",
        correctAnswer = "xingzou",
        keyboardKeys = listOf("x", "i", "n", "g", "z", "o", "u", "a", "e", "h", "s", "t"),
        audioToSpeak = "行走"
    ),

    Exercise(
        id = "u167_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lebih lanjut",
        sentenceWithBlank = "进一步 (________)",
        targetHanzi = "进一步",
        targetPinyin = "jìnyíbù",
        correctAnswer = "jinyibu",
        keyboardKeys = listOf("j", "i", "n", "y", "b", "u", "a", "e", "o", "g", "h", "s"),
        audioToSpeak = "进一步"
    ),

    Exercise(
        id = "u167_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 可以 进一步 谈 一下。",
        targetPinyin = "Wǒmen kěyǐ jìnyíbù tán yíxià.",
        targetTranslation = "Kita bisa membicarakannya lebih lanjut.",
        correctAnswer = "Kita bisa membicarakannya lebih lanjut.",
        audioToSpeak = "我们可以进一步谈一下。",
        options = listOf(
            "Kita bisa membicarakannya lebih lanjut.",
            "Dia bisa mengemudi mobil.",
            "Dimohon pemilik kendaraan ini datang kemari.",
            "Ayah sangat berhati-hati saat mengemudi."
        )
    ),

    Exercise(
        id = "u167_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "从 这里 步行 十 分钟 就到。",
        targetPinyin = "Cóng zhèlǐ bùxíng shí fēnzhōng jiùdào.",
        targetTranslation = "Dari sini berjalan kaki sepuluh menit sudah sampai.",
        correctAnswer = "Dari sini berjalan kaki sepuluh menit sudah sampai.",
        illustrationRes = 0,
        audioToSpeak = "从这里步行十分钟就到。",
        options = listOf(
            "Dari sini berjalan kaki sepuluh menit sudah sampai.",
            "Ayah sangat berhati-hati saat mengemudi.",
            "Kereta api akan segera berangkat.",
            "Di sini telah dibangun rel kereta api."
        )
    ),

    Exercise(
        id = "u167_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita bisa membicarakannya lebih lanjut.",
        targetHanzi = "我们 可以 进一步 谈 一下。",
        targetPinyin = "Wǒmen kěyǐ jìnyíbù tán yíxià.",
        wordChips = listOf("可以:kěyǐ", "一下。:yíxià.", "进一步:jìnyíbù", "我们:Wǒmen", "谈:tán"),
        correctAnswer = "我们,可以,进一步,谈,一下。",
        illustrationRes = 0,
        audioToSpeak = "我们可以进一步谈一下。"
    ),

    Exercise(
        id = "u167_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari sini berjalan kaki sepuluh menit sudah sampai.",
        targetHanzi = "从 这里 步行 十 分钟 就到。",
        targetPinyin = "Cóng zhèlǐ bùxíng shí fēnzhōng jiùdào.",
        wordChips = listOf("分钟:fēnzhōng", "步行:bùxíng", "这里:zhèlǐ", "就到。:jiùdào.", "十:shí", "从:Cóng"),
        correctAnswer = "从,这里,步行,十,分钟,就到。",
        audioToSpeak = "从这里步行十分钟就到。"
    )
)
