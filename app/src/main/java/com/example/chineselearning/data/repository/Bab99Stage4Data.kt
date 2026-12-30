package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage4Part1Exercises = listOf(
    Exercise(
        id = "u99_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他从来不迟到。",
        targetPinyin = "Tā cónglái bù chídào.",
        targetTranslation = "Dia sejak dulu tidak pernah terlambat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不:bù", "从来:cónglái", "他:Tā", "迟到。:chídào."),
        correctAnswer = "他,从来,不,迟到。",
        audioToSpeak = "他从来不迟到。"
    ),
    Exercise(
        id = "u99_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春节前后很热闹。",
        targetPinyin = "Chūnjié qiánhòu hěn rènao.",
        targetTranslation = "Sekitar Imlek sangat ramai.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("热闹。:rènao.", "很:hěn", "前后:qiánhòu", "春节:Chūnjié"),
        correctAnswer = "春节,前后,很,热闹。",
        audioToSpeak = "春节前后很热闹。"
    ),
    Exercise(
        id = "u99_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他从来不迟到。",
        targetPinyin = "Tā cónglái bù chídào.",
        targetTranslation = "Dia sejak dulu tidak pernah terlambat.",
        sentenceWithBlank = "____ 从来 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "迟到。:chídào.", "不:bù", "从来:cónglái"),
        correctAnswer = "他,迟到。",
        audioToSpeak = "他从来不迟到。"
    ),
    Exercise(
        id = "u99_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春节前后很热闹。",
        targetPinyin = "Chūnjié qiánhòu hěn rènao.",
        targetTranslation = "Sekitar Imlek sangat ramai.",
        sentenceWithBlank = "____ 前后 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春节:Chūnjié", "热闹。:rènao.", "很:hěn", "前后:qiánhòu"),
        correctAnswer = "春节,热闹。",
        audioToSpeak = "春节前后很热闹。"
    ),
    Exercise(
        id = "u99_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月份",
        targetPinyin = "yuèfèn",
        targetTranslation = "Bulan",
        correctAnswer = "Bulan",
        audioToSpeak = "月份",
        pictureOptions = listOf(
            PictureOption("u99_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u99_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u99_s4_p1_opt1_1", "Bulan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u99_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u99_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前后",
        targetPinyin = "qiánhòu",
        targetTranslation = "Sebelum & sesudah / sekitar",
        correctAnswer = "Sebelum & sesudah / sekitar",
        audioToSpeak = "前后",
        pictureOptions = listOf(
            PictureOption("u99_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u99_s4_p1_opt2_1", "Sebelum & sesudah / sekitar", "", R.drawable.art_pos_front, true),
            PictureOption("u99_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u99_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u99_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从来",
        targetPinyin = "cónglái",
        targetTranslation = "Sejak dulu / selalu",
        correctAnswer = "Sejak dulu / selalu",
        audioToSpeak = "从来",
        pictureOptions = listOf(
            PictureOption("u99_s4_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u99_s4_p1_q3_pc1_opt2", "Sejak dulu / selalu", "", R.drawable.art_med_healthy, true),
            PictureOption("u99_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u99_s4_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u99_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s4_p1_m3_1", "月份", "yuèfèn", "Bulan"),
            MatchPairItem("u99_s4_p1_m3_2", "前后", "qiánhòu", "Sebelum & sesudah / sekitar"),
            MatchPairItem("u99_s4_p1_m3_3", "从来", "cónglái", "Sejak dulu / selalu")
        )
    ),

    Exercise(
        id = "u99_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bulan",
        sentenceWithBlank = "月份 (________)",
        targetHanzi = "月份",
        targetPinyin = "yuèfèn",
        correctAnswer = "yuefen",
        keyboardKeys = listOf("y", "u", "e", "f", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "月份"
    ),

    Exercise(
        id = "u99_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebelum & sesudah / sekitar",
        sentenceWithBlank = "前后 (________)",
        targetHanzi = "前后",
        targetPinyin = "qiánhòu",
        correctAnswer = "qianhou",
        keyboardKeys = listOf("q", "i", "a", "n", "h", "o", "u", "e", "g", "s", "t", "l"),
        audioToSpeak = "前后"
    ),

    Exercise(
        id = "u99_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 从来 不 迟到。",
        targetPinyin = "Tā cónglái bù chídào.",
        targetTranslation = "Dia sejak dulu tidak pernah terlambat.",
        correctAnswer = "Dia sejak dulu tidak pernah terlambat.",
        audioToSpeak = "他从来不迟到。",
        options = listOf(
            "Dia sejak dulu tidak pernah terlambat.",
            "Pada saat itu aku tidak di rumah.",
            "Setelah pulang kelas aku pergi membeli buah.",
            "Saat itu cuaca sangat dingin, kami semua pulang."
        )
    ),

    Exercise(
        id = "u99_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春节 前后 很 热闹。",
        targetPinyin = "Chūnjié qiánhòu hěn rènao.",
        targetTranslation = "Sekitar Imlek sangat ramai.",
        correctAnswer = "Sekitar Imlek sangat ramai.",
        illustrationRes = 0,
        audioToSpeak = "春节前后很热闹。",
        options = listOf(
            "Sekitar Imlek sangat ramai.",
            "Aku belum pernah makan masakan ini sebelumnya.",
            "Waktunya sudah tidak cukup.",
            "Cepat jalan, nanti tidak sempat!"
        )
    ),

    Exercise(
        id = "u99_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sejak dulu tidak pernah terlambat.",
        targetHanzi = "他 从来 不 迟到。",
        targetPinyin = "Tā cónglái bù chídào.",
        wordChips = listOf("不:bù", "从来:cónglái", "他:Tā", "迟到。:chídào."),
        correctAnswer = "他,从来,不,迟到。",
        illustrationRes = 0,
        audioToSpeak = "他从来不迟到。"
    ),

    Exercise(
        id = "u99_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekitar Imlek sangat ramai.",
        targetHanzi = "春节 前后 很 热闹。",
        targetPinyin = "Chūnjié qiánhòu hěn rènao.",
        wordChips = listOf("热闹。:rènao.", "很:hěn", "前后:qiánhòu", "春节:Chūnjié"),
        correctAnswer = "春节,前后,很,热闹。",
        audioToSpeak = "春节前后很热闹。"
    )
)

val bab99Stage4Part2Exercises = listOf(
    Exercise(
        id = "u99_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前后",
        targetPinyin = "qiánhòu",
        targetTranslation = "Sebelum & sesudah / sekitar",
        correctAnswer = "Sebelum & sesudah / sekitar",
        audioToSpeak = "前后",
        pictureOptions = listOf(
            PictureOption("u99_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u99_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s4_p2_opt1_1", "Sebelum & sesudah / sekitar", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u99_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从来",
        targetPinyin = "cónglái",
        targetTranslation = "Sejak dulu / selalu",
        correctAnswer = "Sejak dulu / selalu",
        audioToSpeak = "从来",
        pictureOptions = listOf(
            PictureOption("u99_s4_p2_opt2_1", "Sejak dulu / selalu", "", R.drawable.art_med_healthy, true),
            PictureOption("u99_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u99_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u99_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u99_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月份",
        targetPinyin = "yuèfèn",
        targetTranslation = "Bulan",
        correctAnswer = "Bulan",
        audioToSpeak = "月份",
        pictureOptions = listOf(
            PictureOption("u99_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u99_s4_p2_q3_pc1_opt3", "Bulan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u99_s4_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u99_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u99_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s4_p2_m3_1", "月份", "yuèfèn", "Bulan"),
            MatchPairItem("u99_s4_p2_m3_2", "前后", "qiánhòu", "Sebelum & sesudah / sekitar"),
            MatchPairItem("u99_s4_p2_m3_3", "从来", "cónglái", "Sejak dulu / selalu")
        )
    ),

    Exercise(
        id = "u99_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebelum & sesudah / sekitar",
        sentenceWithBlank = "前后 (________)",
        targetHanzi = "前后",
        targetPinyin = "qiánhòu",
        correctAnswer = "qianhou",
        keyboardKeys = listOf("q", "i", "a", "n", "h", "o", "u", "e", "g", "s", "t", "l"),
        audioToSpeak = "前后"
    ),

    Exercise(
        id = "u99_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sejak dulu / selalu",
        sentenceWithBlank = "从来 (________)",
        targetHanzi = "从来",
        targetPinyin = "cónglái",
        correctAnswer = "conglai",
        keyboardKeys = listOf("c", "o", "n", "g", "l", "a", "i", "e", "u", "h", "s", "t"),
        audioToSpeak = "从来"
    ),

    Exercise(
        id = "u99_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 最 喜欢 哪个 月份？",
        targetPinyin = "Nǐ zuì xǐhuan nǎge yuèfèn?",
        targetTranslation = "Bulan apa yang paling kamu suka?",
        correctAnswer = "Bulan apa yang paling kamu suka?",
        audioToSpeak = "你最喜欢哪个月份？",
        options = listOf(
            "Bulan apa yang paling kamu suka?",
            "Setelah pulang kelas aku pergi membeli buah.",
            "Saat itu cuaca sangat dingin, kami semua pulang.",
            "Dia sejak dulu tidak pernah terlambat."
        )
    ),

    Exercise(
        id = "u99_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 从来 没 吃过 这个 菜。",
        targetPinyin = "Wǒ cónglái méi chīguo zhège cài.",
        targetTranslation = "Aku belum pernah makan masakan ini sebelumnya.",
        correctAnswer = "Aku belum pernah makan masakan ini sebelumnya.",
        illustrationRes = 0,
        audioToSpeak = "我从来没吃过这个菜。",
        options = listOf(
            "Aku belum pernah makan masakan ini sebelumnya.",
            "Waktunya sudah tidak cukup.",
            "Cepat jalan, nanti tidak sempat!",
            "Setiap bulan aku menabung sedikit uang."
        )
    ),

    Exercise(
        id = "u99_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bulan apa yang paling kamu suka?",
        targetHanzi = "你 最 喜欢 哪个 月份？",
        targetPinyin = "Nǐ zuì xǐhuan nǎge yuèfèn?",
        wordChips = listOf("你:Nǐ", "喜欢:xǐhuan", "哪个:nǎge", "月份？:yuèfèn?", "最:zuì"),
        correctAnswer = "你,最,喜欢,哪个,月份？",
        illustrationRes = 0,
        audioToSpeak = "你最喜欢哪个月份？"
    ),

    Exercise(
        id = "u99_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku belum pernah makan masakan ini sebelumnya.",
        targetHanzi = "我 从来 没 吃过 这个 菜。",
        targetPinyin = "Wǒ cónglái méi chīguo zhège cài.",
        wordChips = listOf("我:Wǒ", "没:méi", "这个:zhège", "菜。:cài.", "吃过:chīguo", "从来:cónglái"),
        correctAnswer = "我,从来,没,吃过,这个,菜。",
        audioToSpeak = "我从来没吃过这个菜。"
    )
)
