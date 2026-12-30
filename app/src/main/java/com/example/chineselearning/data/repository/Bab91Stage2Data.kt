package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage2Part1Exercises = listOf(
    Exercise(
        id = "u91_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她演得很好。",
        targetPinyin = "Tā yǎn de hěn hǎo.",
        targetTranslation = "Dia berakting dengan sangat baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("她:Tā", "很:hěn", "好。:hǎo.", "演:yǎn", "得:de"),
        correctAnswer = "她,演,得,很,好。",
        audioToSpeak = "她演得很好。"
    ),
    Exercise(
        id = "u91_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚上有演出。",
        targetPinyin = "Wǎnshang yǒu yǎnchū.",
        targetTranslation = "Malam ini ada pertunjukan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("演出。:yǎnchū.", "有:yǒu", "晚上:Wǎnshang"),
        correctAnswer = "晚上,有,演出。",
        audioToSpeak = "晚上有演出。"
    ),
    Exercise(
        id = "u91_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她演得很好。",
        targetPinyin = "Tā yǎn de hěn hǎo.",
        targetTranslation = "Dia berakting dengan sangat baik.",
        sentenceWithBlank = "____ 演 得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "好。:hǎo.", "很:hěn", "演:yǎn"),
        correctAnswer = "她,好。",
        audioToSpeak = "她演得很好。"
    ),
    Exercise(
        id = "u91_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚上有演出。",
        targetPinyin = "Wǎnshang yǒu yǎnchū.",
        targetTranslation = "Malam ini ada pertunjukan.",
        sentenceWithBlank = "____ 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚上:Wǎnshang", "演出。:yǎnchū.", "有:yǒu", "她:Tā"),
        correctAnswer = "晚上,演出。",
        audioToSpeak = "晚上有演出。"
    ),
    Exercise(
        id = "u91_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演",
        targetPinyin = "yǎn",
        targetTranslation = "Berakting / memerankan",
        correctAnswer = "Berakting / memerankan",
        audioToSpeak = "演",
        pictureOptions = listOf(
            PictureOption("u91_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u91_s2_p1_opt1_1", "Berakting / memerankan", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u91_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u91_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演出",
        targetPinyin = "yǎnchū",
        targetTranslation = "Pertunjukan / pementasan",
        correctAnswer = "Pertunjukan / pementasan",
        audioToSpeak = "演出",
        pictureOptions = listOf(
            PictureOption("u91_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u91_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u91_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u91_s2_p1_opt2_1", "Pertunjukan / pementasan", "", R.drawable.art_art_actor, true)
        )
    ),

    Exercise(
        id = "u91_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演唱",
        targetPinyin = "yǎnchàng",
        targetTranslation = "Tampil menyanyi",
        correctAnswer = "Tampil menyanyi",
        audioToSpeak = "演唱",
        pictureOptions = listOf(
            PictureOption("u91_s2_p1_q3_pc1_opt4", "Tampil menyanyi", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u91_s2_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u91_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u91_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s2_p1_m3_1", "演", "yǎn", "Berakting / memerankan"),
            MatchPairItem("u91_s2_p1_m3_2", "演出", "yǎnchū", "Pertunjukan / pementasan"),
            MatchPairItem("u91_s2_p1_m3_3", "演唱", "yǎnchàng", "Tampil menyanyi")
        )
    ),

    Exercise(
        id = "u91_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berakting / memerankan",
        sentenceWithBlank = "演 (________)",
        targetHanzi = "演",
        targetPinyin = "yǎn",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "演"
    ),

    Exercise(
        id = "u91_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pertunjukan / pementasan",
        sentenceWithBlank = "演出 (________)",
        targetHanzi = "演出",
        targetPinyin = "yǎnchū",
        correctAnswer = "yanchu",
        keyboardKeys = listOf("y", "a", "n", "c", "h", "u", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "演出"
    ),

    Exercise(
        id = "u91_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 演 得 很 好。",
        targetPinyin = "Tā yǎn de hěn hǎo.",
        targetTranslation = "Dia berakting dengan sangat baik.",
        correctAnswer = "Dia berakting dengan sangat baik.",
        audioToSpeak = "她演得很好。",
        options = listOf(
            "Dia berakting dengan sangat baik.",
            "Kakak laki-laki tampil menyanyi lagu baru di sana.",
            "Pertunjukan hari ini sungguh luar biasa!",
            "Adik perempuan sedang belajar piano."
        )
    ),

    Exercise(
        id = "u91_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 有 演出。",
        targetPinyin = "Wǎnshang yǒu yǎnchū.",
        targetTranslation = "Malam ini ada pertunjukan.",
        correctAnswer = "Malam ini ada pertunjukan.",
        illustrationRes = 0,
        audioToSpeak = "晚上有演出。",
        options = listOf(
            "Malam ini ada pertunjukan.",
            "Suara nyanyiannya sangat merdu.",
            "Di dalam kamar ada sebuah alat musik petik.",
            "Semua orang menyukai suara nyanyiannya."
        )
    ),

    Exercise(
        id = "u91_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berakting dengan sangat baik.",
        targetHanzi = "她 演 得 很 好。",
        targetPinyin = "Tā yǎn de hěn hǎo.",
        wordChips = listOf("她:Tā", "很:hěn", "好。:hǎo.", "演:yǎn", "得:de"),
        correctAnswer = "她,演,得,很,好。",
        illustrationRes = 0,
        audioToSpeak = "她演得很好。"
    ),

    Exercise(
        id = "u91_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini ada pertunjukan.",
        targetHanzi = "晚上 有 演出。",
        targetPinyin = "Wǎnshang yǒu yǎnchū.",
        wordChips = listOf("演出。:yǎnchū.", "有:yǒu", "晚上:Wǎnshang"),
        correctAnswer = "晚上,有,演出。",
        audioToSpeak = "晚上有演出。"
    )
)

val bab91Stage2Part2Exercises = listOf(
    Exercise(
        id = "u91_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演出",
        targetPinyin = "yǎnchū",
        targetTranslation = "Pertunjukan / pementasan",
        correctAnswer = "Pertunjukan / pementasan",
        audioToSpeak = "演出",
        pictureOptions = listOf(
            PictureOption("u91_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u91_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u91_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u91_s2_p2_opt1_1", "Pertunjukan / pementasan", "", R.drawable.art_art_actor, true)
        )
    ),

    Exercise(
        id = "u91_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演唱",
        targetPinyin = "yǎnchàng",
        targetTranslation = "Tampil menyanyi",
        correctAnswer = "Tampil menyanyi",
        audioToSpeak = "演唱",
        pictureOptions = listOf(
            PictureOption("u91_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u91_s2_p2_opt2_1", "Tampil menyanyi", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u91_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u91_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演",
        targetPinyin = "yǎn",
        targetTranslation = "Berakting / memerankan",
        correctAnswer = "Berakting / memerankan",
        audioToSpeak = "演",
        pictureOptions = listOf(
            PictureOption("u91_s2_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u91_s2_p2_q3_pc1_opt1", "Berakting / memerankan", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u91_s2_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u91_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s2_p2_m3_1", "演", "yǎn", "Berakting / memerankan"),
            MatchPairItem("u91_s2_p2_m3_2", "演出", "yǎnchū", "Pertunjukan / pementasan"),
            MatchPairItem("u91_s2_p2_m3_3", "演唱", "yǎnchàng", "Tampil menyanyi")
        )
    ),

    Exercise(
        id = "u91_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pertunjukan / pementasan",
        sentenceWithBlank = "演出 (________)",
        targetHanzi = "演出",
        targetPinyin = "yǎnchū",
        correctAnswer = "yanchu",
        keyboardKeys = listOf("y", "a", "n", "c", "h", "u", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "演出"
    ),

    Exercise(
        id = "u91_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tampil menyanyi",
        sentenceWithBlank = "演唱 (________)",
        targetHanzi = "演唱",
        targetPinyin = "yǎnchàng",
        correctAnswer = "yanchang",
        keyboardKeys = listOf("y", "a", "n", "c", "h", "g", "e", "i", "o", "u", "s", "t"),
        audioToSpeak = "演唱"
    ),

    Exercise(
        id = "u91_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 在 那里 演唱 新 歌。",
        targetPinyin = "Gēge zài nàli yǎnchàng xīn gē.",
        targetTranslation = "Kakak laki-laki tampil menyanyi lagu baru di sana.",
        correctAnswer = "Kakak laki-laki tampil menyanyi lagu baru di sana.",
        audioToSpeak = "哥哥在那里演唱新歌。",
        options = listOf(
            "Kakak laki-laki tampil menyanyi lagu baru di sana.",
            "Pertunjukan hari ini sungguh luar biasa!",
            "Adik perempuan sedang belajar piano.",
            "Suara nyanyiannya sangat merdu."
        )
    ),

    Exercise(
        id = "u91_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 的 演出 真 精彩！",
        targetPinyin = "Jīntiān de yǎnchū zhēn jīngcǎi!",
        targetTranslation = "Pertunjukan hari ini sungguh luar biasa!",
        correctAnswer = "Pertunjukan hari ini sungguh luar biasa!",
        illustrationRes = 0,
        audioToSpeak = "今天的演出真精彩！",
        options = listOf(
            "Pertunjukan hari ini sungguh luar biasa!",
            "Di dalam kamar ada sebuah alat musik petik.",
            "Semua orang menyukai suara nyanyiannya.",
            "Gedung teater ini sangat besar."
        )
    ),

    Exercise(
        id = "u91_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki tampil menyanyi lagu baru di sana.",
        targetHanzi = "哥哥 在 那里 演唱 新 歌。",
        targetPinyin = "Gēge zài nàli yǎnchàng xīn gē.",
        wordChips = listOf("歌。:gē.", "新:xīn", "演唱:yǎnchàng", "在:zài", "哥哥:Gēge", "那里:nàli"),
        correctAnswer = "哥哥,在,那里,演唱,新,歌。",
        illustrationRes = 0,
        audioToSpeak = "哥哥在那里演唱新歌。"
    ),

    Exercise(
        id = "u91_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertunjukan hari ini sungguh luar biasa!",
        targetHanzi = "今天 的 演出 真 精彩！",
        targetPinyin = "Jīntiān de yǎnchū zhēn jīngcǎi!",
        wordChips = listOf("精彩！:jīngcǎi!", "真:zhēn", "演出:yǎnchū", "今天:Jīntiān", "的:de"),
        correctAnswer = "今天,的,演出,真,精彩！",
        audioToSpeak = "今天的演出真精彩！"
    )
)
