package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage3Part1Exercises = listOf(
    Exercise(
        id = "u91_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹正在学钢琴。",
        targetPinyin = "Mèimei zhèngzài xué gāngqín.",
        targetTranslation = "Adik perempuan sedang belajar piano.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学:xué", "妹妹:Mèimei", "正在:zhèngzài", "钢琴。:gāngqín."),
        correctAnswer = "妹妹,正在,学,钢琴。",
        audioToSpeak = "妹妹正在学钢琴。"
    ),
    Exercise(
        id = "u91_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的歌声很好听。",
        targetPinyin = "Tā de gēshēng hěn hǎotīng.",
        targetTranslation = "Suara nyanyiannya sangat merdu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "歌声:gēshēng", "很:hěn", "她:Tā", "好听。:hǎotīng."),
        correctAnswer = "她,的,歌声,很,好听。",
        audioToSpeak = "她的歌声很好听。"
    ),
    Exercise(
        id = "u91_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹正在学钢琴。",
        targetPinyin = "Mèimei zhèngzài xué gāngqín.",
        targetTranslation = "Adik perempuan sedang belajar piano.",
        sentenceWithBlank = "____ 正在 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "钢琴。:gāngqín.", "学:xué", "正在:zhèngzài"),
        correctAnswer = "妹妹,钢琴。",
        audioToSpeak = "妹妹正在学钢琴。"
    ),
    Exercise(
        id = "u91_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的歌声很好听。",
        targetPinyin = "Tā de gēshēng hěn hǎotīng.",
        targetTranslation = "Suara nyanyiannya sangat merdu.",
        sentenceWithBlank = "____ 的 歌声 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "好听。:hǎotīng.", "的:de", "歌声:gēshēng"),
        correctAnswer = "她,好听。",
        audioToSpeak = "她的歌声很好听。"
    ),
    Exercise(
        id = "u91_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钢琴",
        targetPinyin = "gāngqín",
        targetTranslation = "Piano",
        correctAnswer = "Piano",
        audioToSpeak = "钢琴",
        pictureOptions = listOf(
            PictureOption("u91_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u91_s3_p1_opt1_1", "Piano", "", R.drawable.art_etq_bow, true),
            PictureOption("u91_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u91_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u91_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "琴",
        targetPinyin = "qín",
        targetTranslation = "Alat musik (piano/kecapi)",
        correctAnswer = "Alat musik (piano/kecapi)",
        audioToSpeak = "琴",
        pictureOptions = listOf(
            PictureOption("u91_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u91_s3_p1_opt2_1", "Alat musik (piano/kecapi)", "", R.drawable.art_food_restaurant, true),
            PictureOption("u91_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u91_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u91_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌声",
        targetPinyin = "gēshēng",
        targetTranslation = "Suara nyanyian",
        correctAnswer = "Suara nyanyian",
        audioToSpeak = "歌声",
        pictureOptions = listOf(
            PictureOption("u91_s3_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u91_s3_p1_q3_pc1_opt2", "Suara nyanyian", "", R.drawable.art_body_ear, true),
            PictureOption("u91_s3_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u91_s3_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u91_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s3_p1_m3_1", "钢琴", "gāngqín", "Piano"),
            MatchPairItem("u91_s3_p1_m3_2", "琴", "qín", "Alat musik (piano/kecapi)"),
            MatchPairItem("u91_s3_p1_m3_3", "歌声", "gēshēng", "Suara nyanyian")
        )
    ),

    Exercise(
        id = "u91_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Piano",
        sentenceWithBlank = "钢琴 (________)",
        targetHanzi = "钢琴",
        targetPinyin = "gāngqín",
        correctAnswer = "gangqin",
        keyboardKeys = listOf("g", "a", "n", "q", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "钢琴"
    ),

    Exercise(
        id = "u91_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alat musik (piano/kecapi)",
        sentenceWithBlank = "琴 (________)",
        targetHanzi = "琴",
        targetPinyin = "qín",
        correctAnswer = "qin",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "琴"
    ),

    Exercise(
        id = "u91_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 正在 学 钢琴。",
        targetPinyin = "Mèimei zhèngzài xué gāngqín.",
        targetTranslation = "Adik perempuan sedang belajar piano.",
        correctAnswer = "Adik perempuan sedang belajar piano.",
        audioToSpeak = "妹妹正在学钢琴。",
        options = listOf(
            "Adik perempuan sedang belajar piano.",
            "Pertunjukan hari ini sungguh luar biasa!",
            "Suara nyanyiannya sangat merdu.",
            "Di dalam kamar ada sebuah alat musik petik."
        )
    ),

    Exercise(
        id = "u91_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 的 歌声 很 好听。",
        targetPinyin = "Tā de gēshēng hěn hǎotīng.",
        targetTranslation = "Suara nyanyiannya sangat merdu.",
        correctAnswer = "Suara nyanyiannya sangat merdu.",
        illustrationRes = 0,
        audioToSpeak = "她的歌声很好听。",
        options = listOf(
            "Suara nyanyiannya sangat merdu.",
            "Gedung teater ini sangat besar.",
            "Saya membeli tiket dari penjual tiket.",
            "Ayah membeli satu unit televisi."
        )
    ),

    Exercise(
        id = "u91_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan sedang belajar piano.",
        targetHanzi = "妹妹 正在 学 钢琴。",
        targetPinyin = "Mèimei zhèngzài xué gāngqín.",
        wordChips = listOf("学:xué", "妹妹:Mèimei", "正在:zhèngzài", "钢琴。:gāngqín."),
        correctAnswer = "妹妹,正在,学,钢琴。",
        illustrationRes = 0,
        audioToSpeak = "妹妹正在学钢琴。"
    ),

    Exercise(
        id = "u91_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suara nyanyiannya sangat merdu.",
        targetHanzi = "她 的 歌声 很 好听。",
        targetPinyin = "Tā de gēshēng hěn hǎotīng.",
        wordChips = listOf("的:de", "歌声:gēshēng", "很:hěn", "她:Tā", "好听。:hǎotīng."),
        correctAnswer = "她,的,歌声,很,好听。",
        audioToSpeak = "她的歌声很好听。"
    )
)

val bab91Stage3Part2Exercises = listOf(
    Exercise(
        id = "u91_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "琴",
        targetPinyin = "qín",
        targetTranslation = "Alat musik (piano/kecapi)",
        correctAnswer = "Alat musik (piano/kecapi)",
        audioToSpeak = "琴",
        pictureOptions = listOf(
            PictureOption("u91_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u91_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u91_s3_p2_opt1_1", "Alat musik (piano/kecapi)", "", R.drawable.art_food_restaurant, true),
            PictureOption("u91_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u91_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌声",
        targetPinyin = "gēshēng",
        targetTranslation = "Suara nyanyian",
        correctAnswer = "Suara nyanyian",
        audioToSpeak = "歌声",
        pictureOptions = listOf(
            PictureOption("u91_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u91_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u91_s3_p2_opt2_1", "Suara nyanyian", "", R.drawable.art_body_ear, true),
            PictureOption("u91_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u91_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钢琴",
        targetPinyin = "gāngqín",
        targetTranslation = "Piano",
        correctAnswer = "Piano",
        audioToSpeak = "钢琴",
        pictureOptions = listOf(
            PictureOption("u91_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u91_s3_p2_q3_pc1_opt3", "Piano", "", R.drawable.art_etq_bow, true),
            PictureOption("u91_s3_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u91_s3_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u91_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s3_p2_m3_1", "钢琴", "gāngqín", "Piano"),
            MatchPairItem("u91_s3_p2_m3_2", "琴", "qín", "Alat musik (piano/kecapi)"),
            MatchPairItem("u91_s3_p2_m3_3", "歌声", "gēshēng", "Suara nyanyian")
        )
    ),

    Exercise(
        id = "u91_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alat musik (piano/kecapi)",
        sentenceWithBlank = "琴 (________)",
        targetHanzi = "琴",
        targetPinyin = "qín",
        correctAnswer = "qin",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "琴"
    ),

    Exercise(
        id = "u91_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suara nyanyian",
        sentenceWithBlank = "歌声 (________)",
        targetHanzi = "歌声",
        targetPinyin = "gēshēng",
        correctAnswer = "gesheng",
        keyboardKeys = listOf("g", "e", "s", "h", "n", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "歌声"
    ),

    Exercise(
        id = "u91_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房间 里 有 一 把 琴。",
        targetPinyin = "Fángjiān lǐ yǒu yì bǎ qín.",
        targetTranslation = "Di dalam kamar ada sebuah alat musik petik.",
        correctAnswer = "Di dalam kamar ada sebuah alat musik petik.",
        audioToSpeak = "房间里有一把琴。",
        options = listOf(
            "Di dalam kamar ada sebuah alat musik petik.",
            "Adik perempuan sedang belajar piano.",
            "Suara nyanyiannya sangat merdu.",
            "Semua orang menyukai suara nyanyiannya."
        )
    ),

    Exercise(
        id = "u91_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 喜欢 她 的 歌声。",
        targetPinyin = "Dàjiā dōu xǐhuan tā de gēshēng.",
        targetTranslation = "Semua orang menyukai suara nyanyiannya.",
        correctAnswer = "Semua orang menyukai suara nyanyiannya.",
        illustrationRes = 0,
        audioToSpeak = "大家都喜欢她的歌声。",
        options = listOf(
            "Semua orang menyukai suara nyanyiannya.",
            "Saya membeli tiket dari penjual tiket.",
            "Ayah membeli satu unit televisi.",
            "Penjual tiket bekerja di pintu masuk gedung teater."
        )
    ),

    Exercise(
        id = "u91_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kamar ada sebuah alat musik petik.",
        targetHanzi = "房间 里 有 一 把 琴。",
        targetPinyin = "Fángjiān lǐ yǒu yì bǎ qín.",
        wordChips = listOf("琴。:qín.", "有:yǒu", "一:yì", "把:bǎ", "里:lǐ", "房间:Fángjiān"),
        correctAnswer = "房间,里,有,一,把,琴。",
        illustrationRes = 0,
        audioToSpeak = "房间里有一把琴。"
    ),

    Exercise(
        id = "u91_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menyukai suara nyanyiannya.",
        targetHanzi = "大家 都 喜欢 她 的 歌声。",
        targetPinyin = "Dàjiā dōu xǐhuan tā de gēshēng.",
        wordChips = listOf("喜欢:xǐhuan", "都:dōu", "大家:Dàjiā", "她:tā", "歌声。:gēshēng.", "的:de"),
        correctAnswer = "大家,都,喜欢,她,的,歌声。",
        audioToSpeak = "大家都喜欢她的歌声。"
    )
)
