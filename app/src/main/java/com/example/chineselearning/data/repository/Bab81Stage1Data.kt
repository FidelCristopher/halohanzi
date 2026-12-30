package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage1Part1Exercises = listOf(
    Exercise(
        id = "u81_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我订了机票。",
        targetPinyin = "Wǒ dìng le jīpiào.",
        targetTranslation = "Saya sudah memesan tiket pesawat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "订:dìng", "机票。:jīpiào.", "我:Wǒ"),
        correctAnswer = "我,订,了,机票。",
        audioToSpeak = "我订了机票。"
    ),
    Exercise(
        id = "u81_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "机票今天降价了。",
        targetPinyin = "Jīpiào jīntiān jiàngjià le.",
        targetTranslation = "Tiket pesawat hari ini turun harga.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "机票:Jīpiào", "降价:jiàngjià", "今天:jīntiān"),
        correctAnswer = "机票,今天,降价,了。",
        audioToSpeak = "机票今天降价了。"
    ),
    Exercise(
        id = "u81_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我订了机票。",
        targetPinyin = "Wǒ dìng le jīpiào.",
        targetTranslation = "Saya sudah memesan tiket pesawat.",
        sentenceWithBlank = "____ 订 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "机票。:jīpiào.", "了:le", "订:dìng"),
        correctAnswer = "我,机票。",
        audioToSpeak = "我订了机票。"
    ),
    Exercise(
        id = "u81_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "机票今天降价了。",
        targetPinyin = "Jīpiào jīntiān jiàngjià le.",
        targetTranslation = "Tiket pesawat hari ini turun harga.",
        sentenceWithBlank = "____ 今天 降价 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("机票:Jīpiào", "了。:le.", "降价:jiàngjià", "今天:jīntiān"),
        correctAnswer = "机票,了。",
        audioToSpeak = "机票今天降价了。"
    ),
    Exercise(
        id = "u81_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "订",
        targetPinyin = "dìng",
        targetTranslation = "Memesan",
        correctAnswer = "Memesan",
        audioToSpeak = "订",
        pictureOptions = listOf(
            PictureOption("u81_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u81_s1_p1_opt1_1", "Memesan", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u81_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u81_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u81_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签证",
        targetPinyin = "qiānzhèng",
        targetTranslation = "Visa",
        correctAnswer = "Visa",
        audioToSpeak = "签证",
        pictureOptions = listOf(
            PictureOption("u81_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u81_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u81_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u81_s1_p1_opt2_1", "Visa", "", R.drawable.art_tour_passport, true)
        )
    ),

    Exercise(
        id = "u81_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降价",
        targetPinyin = "jiàngjià",
        targetTranslation = "Turun harga / diskon",
        correctAnswer = "Turun harga / diskon",
        audioToSpeak = "降价",
        pictureOptions = listOf(
            PictureOption("u81_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u81_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u81_s1_p1_q3_pc1_opt4", "Turun harga / diskon", "", R.drawable.art_yuan_currency, true),
            PictureOption("u81_s1_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u81_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s1_p1_m3_1", "订", "dìng", "Memesan"),
            MatchPairItem("u81_s1_p1_m3_2", "签证", "qiānzhèng", "Visa"),
            MatchPairItem("u81_s1_p1_m3_3", "降价", "jiàngjià", "Turun harga / diskon")
        )
    ),

    Exercise(
        id = "u81_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memesan",
        sentenceWithBlank = "订 (________)",
        targetHanzi = "订",
        targetPinyin = "dìng",
        correctAnswer = "ding",
        keyboardKeys = listOf("d", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "订"
    ),

    Exercise(
        id = "u81_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Visa",
        sentenceWithBlank = "签证 (________)",
        targetHanzi = "签证",
        targetPinyin = "qiānzhèng",
        correctAnswer = "qianzheng",
        keyboardKeys = listOf("q", "i", "a", "n", "z", "h", "e", "g", "o", "u", "s", "t"),
        audioToSpeak = "签证"
    ),

    Exercise(
        id = "u81_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 订 了 机票。",
        targetPinyin = "Wǒ dìng le jīpiào.",
        targetTranslation = "Saya sudah memesan tiket pesawat.",
        correctAnswer = "Saya sudah memesan tiket pesawat.",
        audioToSpeak = "我订了机票。",
        options = listOf(
            "Saya sudah memesan tiket pesawat.",
            "Saya naik pesawat pergi ke Shanghai.",
            "Di dalam bandara ada banyak pelancong.",
            "Dimohon para penumpang memasang sabuk pengaman."
        )
    ),

    Exercise(
        id = "u81_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "机票 今天 降价 了。",
        targetPinyin = "Jīpiào jīntiān jiàngjià le.",
        targetTranslation = "Tiket pesawat hari ini turun harga.",
        correctAnswer = "Tiket pesawat hari ini turun harga.",
        illustrationRes = 0,
        audioToSpeak = "机票今天降价了。",
        options = listOf(
            "Tiket pesawat hari ini turun harga.",
            "Dimohon para penumpang memasang sabuk pengaman.",
            "Pelancong yang naik kereta hari ini sangat banyak.",
            "Kami sedang melewati pemeriksaan keamanan."
        )
    ),

    Exercise(
        id = "u81_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah memesan tiket pesawat.",
        targetHanzi = "我 订 了 机票。",
        targetPinyin = "Wǒ dìng le jīpiào.",
        wordChips = listOf("了:le", "订:dìng", "机票。:jīpiào.", "我:Wǒ"),
        correctAnswer = "我,订,了,机票。",
        illustrationRes = 0,
        audioToSpeak = "我订了机票。"
    ),

    Exercise(
        id = "u81_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiket pesawat hari ini turun harga.",
        targetHanzi = "机票 今天 降价 了。",
        targetPinyin = "Jīpiào jīntiān jiàngjià le.",
        wordChips = listOf("了。:le.", "机票:Jīpiào", "降价:jiàngjià", "今天:jīntiān"),
        correctAnswer = "机票,今天,降价,了。",
        audioToSpeak = "机票今天降价了。"
    )
)

val bab81Stage1Part2Exercises = listOf(
    Exercise(
        id = "u81_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签证",
        targetPinyin = "qiānzhèng",
        targetTranslation = "Visa",
        correctAnswer = "Visa",
        audioToSpeak = "签证",
        pictureOptions = listOf(
            PictureOption("u81_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u81_s1_p2_opt1_1", "Visa", "", R.drawable.art_tour_passport, true),
            PictureOption("u81_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u81_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u81_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降价",
        targetPinyin = "jiàngjià",
        targetTranslation = "Turun harga / diskon",
        correctAnswer = "Turun harga / diskon",
        audioToSpeak = "降价",
        pictureOptions = listOf(
            PictureOption("u81_s1_p2_opt2_1", "Turun harga / diskon", "", R.drawable.art_yuan_currency, true),
            PictureOption("u81_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u81_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u81_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u81_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "订",
        targetPinyin = "dìng",
        targetTranslation = "Memesan",
        correctAnswer = "Memesan",
        audioToSpeak = "订",
        pictureOptions = listOf(
            PictureOption("u81_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u81_s1_p2_q3_pc1_opt3", "Memesan", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u81_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u81_s1_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u81_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s1_p2_m3_1", "订", "dìng", "Memesan"),
            MatchPairItem("u81_s1_p2_m3_2", "签证", "qiānzhèng", "Visa"),
            MatchPairItem("u81_s1_p2_m3_3", "降价", "jiàngjià", "Turun harga / diskon")
        )
    ),

    Exercise(
        id = "u81_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Visa",
        sentenceWithBlank = "签证 (________)",
        targetHanzi = "签证",
        targetPinyin = "qiānzhèng",
        correctAnswer = "qianzheng",
        keyboardKeys = listOf("q", "i", "a", "n", "z", "h", "e", "g", "o", "u", "s", "t"),
        audioToSpeak = "签证"
    ),

    Exercise(
        id = "u81_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Turun harga / diskon",
        sentenceWithBlank = "降价 (________)",
        targetHanzi = "降价",
        targetPinyin = "jiàngjià",
        correctAnswer = "jiangjia",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "降价"
    ),

    Exercise(
        id = "u81_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 国外 旅行 需要 办 签证。",
        targetPinyin = "Qù guówài lǚxíng xūyào bàn qiānzhèng.",
        targetTranslation = "Pergi berwisata ke luar negeri perlu mengurus visa.",
        correctAnswer = "Pergi berwisata ke luar negeri perlu mengurus visa.",
        audioToSpeak = "去国外旅行需要办签证。",
        options = listOf(
            "Pergi berwisata ke luar negeri perlu mengurus visa.",
            "Di dalam bandara ada banyak pelancong.",
            "Dimohon para penumpang memasang sabuk pengaman.",
            "Pelancong yang naik kereta hari ini sangat banyak."
        )
    ),

    Exercise(
        id = "u81_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 提前 订 了 一家 酒店。",
        targetPinyin = "Wǒmen tíqián dìng le yìjiā jiǔdiàn.",
        targetTranslation = "Kami memesan sebuah hotel lebih awal.",
        correctAnswer = "Kami memesan sebuah hotel lebih awal.",
        illustrationRes = 0,
        audioToSpeak = "我们提前订了一家酒店。",
        options = listOf(
            "Kami memesan sebuah hotel lebih awal.",
            "Pelancong yang naik kereta hari ini sangat banyak.",
            "Kami sedang melewati pemeriksaan keamanan.",
            "Sekarang mulai naik pesawat."
        )
    ),

    Exercise(
        id = "u81_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pergi berwisata ke luar negeri perlu mengurus visa.",
        targetHanzi = "去 国外 旅行 需要 办 签证。",
        targetPinyin = "Qù guówài lǚxíng xūyào bàn qiānzhèng.",
        wordChips = listOf("国外:guówài", "办:bàn", "旅行:lǚxíng", "去:Qù", "需要:xūyào", "签证。:qiānzhèng."),
        correctAnswer = "去,国外,旅行,需要,办,签证。",
        illustrationRes = 0,
        audioToSpeak = "去国外旅行需要办签证。"
    ),

    Exercise(
        id = "u81_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami memesan sebuah hotel lebih awal.",
        targetHanzi = "我们 提前 订 了 一家 酒店。",
        targetPinyin = "Wǒmen tíqián dìng le yìjiā jiǔdiàn.",
        wordChips = listOf("订:dìng", "一家:yìjiā", "了:le", "酒店。:jiǔdiàn.", "提前:tíqián", "我们:Wǒmen"),
        correctAnswer = "我们,提前,订,了,一家,酒店。",
        audioToSpeak = "我们提前订了一家酒店。"
    )
)
