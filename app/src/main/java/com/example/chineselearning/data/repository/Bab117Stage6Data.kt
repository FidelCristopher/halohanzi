package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab117Stage6Part1Exercises = listOf(
    Exercise(
        id = "u117_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她具备很多经验。",
        targetPinyin = "Tā jùbèi hěnduō jīngyàn.",
        targetTranslation = "Dia memiliki banyak pengalaman.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("经验。:jīngyàn.", "具备:jùbèi", "她:Tā", "很多:hěnduō"),
        correctAnswer = "她,具备,很多,经验。",
        audioToSpeak = "她具备很多经验。"
    ),
    Exercise(
        id = "u117_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们采用这个办法。",
        targetPinyin = "Wǒmen cǎiyòng zhège bànfǎ.",
        targetTranslation = "Kami menggunakan cara ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("办法。:bànfǎ.", "我们:Wǒmen", "采用:cǎiyòng", "这个:zhège"),
        correctAnswer = "我们,采用,这个,办法。",
        audioToSpeak = "我们采用这个办法。"
    ),
    Exercise(
        id = "u117_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她具备很多经验。",
        targetPinyin = "Tā jùbèi hěnduō jīngyàn.",
        targetTranslation = "Dia memiliki banyak pengalaman.",
        sentenceWithBlank = "____ 具备 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "经验。:jīngyàn.", "具备:jùbèi", "很多:hěnduō"),
        correctAnswer = "她,经验。",
        audioToSpeak = "她具备很多经验。"
    ),
    Exercise(
        id = "u117_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们采用这个办法。",
        targetPinyin = "Wǒmen cǎiyòng zhège bànfǎ.",
        targetTranslation = "Kami menggunakan cara ini.",
        sentenceWithBlank = "____ 采用 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "办法。:bànfǎ.", "采用:cǎiyòng", "这个:zhège"),
        correctAnswer = "我们,办法。",
        audioToSpeak = "我们采用这个办法。"
    ),
    Exercise(
        id = "u117_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具备",
        targetPinyin = "jùbèi",
        targetTranslation = "Memiliki / dilengkapi",
        correctAnswer = "Memiliki / dilengkapi",
        audioToSpeak = "具备",
        pictureOptions = listOf(
            PictureOption("u117_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u117_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u117_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u117_s6_p1_opt1_1", "Memiliki / dilengkapi", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u117_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具有",
        targetPinyin = "jùyǒu",
        targetTranslation = "Memiliki / mempunyai",
        correctAnswer = "Memiliki / mempunyai",
        audioToSpeak = "具有",
        pictureOptions = listOf(
            PictureOption("u117_s6_p1_opt2_1", "Memiliki / mempunyai", "", R.drawable.art_food_noodles, true),
            PictureOption("u117_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u117_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u117_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u117_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采用",
        targetPinyin = "cǎiyòng",
        targetTranslation = "Mengadopsi / menggunakan",
        correctAnswer = "Mengadopsi / menggunakan",
        audioToSpeak = "采用",
        pictureOptions = listOf(
            PictureOption("u117_s6_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u117_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u117_s6_p1_q3_pc1_opt2", "Mengadopsi / menggunakan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u117_s6_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u117_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s6_p1_m3_1", "具备", "jùbèi", "Memiliki / dilengkapi"),
            MatchPairItem("u117_s6_p1_m3_2", "具有", "jùyǒu", "Memiliki / mempunyai"),
            MatchPairItem("u117_s6_p1_m3_3", "采用", "cǎiyòng", "Mengadopsi / menggunakan")
        )
    ),

    Exercise(
        id = "u117_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memiliki / dilengkapi",
        sentenceWithBlank = "具备 (________)",
        targetHanzi = "具备",
        targetPinyin = "jùbèi",
        correctAnswer = "jubei",
        keyboardKeys = listOf("j", "u", "b", "e", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "具备"
    ),

    Exercise(
        id = "u117_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memiliki / mempunyai",
        sentenceWithBlank = "具有 (________)",
        targetHanzi = "具有",
        targetPinyin = "jùyǒu",
        correctAnswer = "juyou",
        keyboardKeys = listOf("j", "u", "y", "o", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "具有"
    ),

    Exercise(
        id = "u117_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 具备 很多 经验。",
        targetPinyin = "Tā jùbèi hěnduō jīngyàn.",
        targetTranslation = "Dia memiliki banyak pengalaman.",
        correctAnswer = "Dia memiliki banyak pengalaman.",
        audioToSpeak = "她具备很多经验。",
        options = listOf(
            "Dia memiliki banyak pengalaman.",
            "Ponsel ada di dalam saku saya.",
            "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari.",
            "Tolong masukkan buku-buku ini ke dalam lemari."
        )
    ),

    Exercise(
        id = "u117_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 采用 这个 办法。",
        targetPinyin = "Wǒmen cǎiyòng zhège bànfǎ.",
        targetTranslation = "Kami menggunakan cara ini.",
        correctAnswer = "Kami menggunakan cara ini.",
        illustrationRes = 0,
        audioToSpeak = "我们采用这个办法。",
        options = listOf(
            "Kami menggunakan cara ini.",
            "Dia memiliki banyak pengalaman.",
            "Tempat ini memiliki sejarah yang sangat panjang.",
            "Sekolah ini menggunakan metode baru."
        )
    ),

    Exercise(
        id = "u117_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memiliki banyak pengalaman.",
        targetHanzi = "她 具备 很多 经验。",
        targetPinyin = "Tā jùbèi hěnduō jīngyàn.",
        wordChips = listOf("经验。:jīngyàn.", "具备:jùbèi", "她:Tā", "很多:hěnduō"),
        correctAnswer = "她,具备,很多,经验。",
        illustrationRes = 0,
        audioToSpeak = "她具备很多经验。"
    ),

    Exercise(
        id = "u117_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menggunakan cara ini.",
        targetHanzi = "我们 采用 这个 办法。",
        targetPinyin = "Wǒmen cǎiyòng zhège bànfǎ.",
        wordChips = listOf("办法。:bànfǎ.", "我们:Wǒmen", "采用:cǎiyòng", "这个:zhège"),
        correctAnswer = "我们,采用,这个,办法。",
        audioToSpeak = "我们采用这个办法。"
    )
)

val bab117Stage6Part2Exercises = listOf(
    Exercise(
        id = "u117_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具有",
        targetPinyin = "jùyǒu",
        targetTranslation = "Memiliki / mempunyai",
        correctAnswer = "Memiliki / mempunyai",
        audioToSpeak = "具有",
        pictureOptions = listOf(
            PictureOption("u117_s6_p2_opt1_1", "Memiliki / mempunyai", "", R.drawable.art_food_noodles, true),
            PictureOption("u117_s6_p2_opt1_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u117_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u117_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u117_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采用",
        targetPinyin = "cǎiyòng",
        targetTranslation = "Mengadopsi / menggunakan",
        correctAnswer = "Mengadopsi / menggunakan",
        audioToSpeak = "采用",
        pictureOptions = listOf(
            PictureOption("u117_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u117_s6_p2_opt2_1", "Mengadopsi / menggunakan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u117_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u117_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u117_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具备",
        targetPinyin = "jùbèi",
        targetTranslation = "Memiliki / dilengkapi",
        correctAnswer = "Memiliki / dilengkapi",
        audioToSpeak = "具备",
        pictureOptions = listOf(
            PictureOption("u117_s6_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u117_s6_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u117_s6_p2_q3_pc1_opt4", "Memiliki / dilengkapi", "", R.drawable.art_weather_hot, true),
            PictureOption("u117_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u117_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s6_p2_m3_1", "具备", "jùbèi", "Memiliki / dilengkapi"),
            MatchPairItem("u117_s6_p2_m3_2", "具有", "jùyǒu", "Memiliki / mempunyai"),
            MatchPairItem("u117_s6_p2_m3_3", "采用", "cǎiyòng", "Mengadopsi / menggunakan")
        )
    ),

    Exercise(
        id = "u117_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memiliki / mempunyai",
        sentenceWithBlank = "具有 (________)",
        targetHanzi = "具有",
        targetPinyin = "jùyǒu",
        correctAnswer = "juyou",
        keyboardKeys = listOf("j", "u", "y", "o", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "具有"
    ),

    Exercise(
        id = "u117_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengadopsi / menggunakan",
        sentenceWithBlank = "采用 (________)",
        targetHanzi = "采用",
        targetPinyin = "cǎiyòng",
        correctAnswer = "caiyong",
        keyboardKeys = listOf("c", "a", "i", "y", "o", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "采用"
    ),

    Exercise(
        id = "u117_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 地方 具有 很 长的 历史。",
        targetPinyin = "Zhège dìfang jùyǒu hěn chángde lìshǐ.",
        targetTranslation = "Tempat ini memiliki sejarah yang sangat panjang.",
        correctAnswer = "Tempat ini memiliki sejarah yang sangat panjang.",
        audioToSpeak = "这个地方具有很长的历史。",
        options = listOf(
            "Tempat ini memiliki sejarah yang sangat panjang.",
            "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari.",
            "Tolong masukkan buku-buku ini ke dalam lemari.",
            "Kamarnya sangat rapi."
        )
    ),

    Exercise(
        id = "u117_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这所 学校 采用 了 新 方法。",
        targetPinyin = "Zhèsuǒ xuéxiào cǎiyòng le xīn fāngfǎ.",
        targetTranslation = "Sekolah ini menggunakan metode baru.",
        correctAnswer = "Sekolah ini menggunakan metode baru.",
        illustrationRes = 0,
        audioToSpeak = "这所学校采用了新方法。",
        options = listOf(
            "Sekolah ini menggunakan metode baru.",
            "Kami menggunakan cara ini.",
            "Tempat ini memiliki sejarah yang sangat panjang.",
            "Cara ini sangat cocok."
        )
    ),

    Exercise(
        id = "u117_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tempat ini memiliki sejarah yang sangat panjang.",
        targetHanzi = "这个 地方 具有 很 长的 历史。",
        targetPinyin = "Zhège dìfang jùyǒu hěn chángde lìshǐ.",
        wordChips = listOf("这个:Zhège", "长的:chángde", "具有:jùyǒu", "历史。:lìshǐ.", "很:hěn", "地方:dìfang"),
        correctAnswer = "这个,地方,具有,很,长的,历史。",
        illustrationRes = 0,
        audioToSpeak = "这个地方具有很长的历史。"
    ),

    Exercise(
        id = "u117_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah ini menggunakan metode baru.",
        targetHanzi = "这所 学校 采用 了 新 方法。",
        targetPinyin = "Zhèsuǒ xuéxiào cǎiyòng le xīn fāngfǎ.",
        wordChips = listOf("新:xīn", "学校:xuéxiào", "采用:cǎiyòng", "方法。:fāngfǎ.", "了:le", "这所:Zhèsuǒ"),
        correctAnswer = "这所,学校,采用,了,新,方法。",
        audioToSpeak = "这所学校采用了新方法。"
    )
)
