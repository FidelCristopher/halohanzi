package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage5Part1Exercises = listOf(
    Exercise(
        id = "u99_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间不够了。",
        targetPinyin = "Shíjiān búgòu le.",
        targetTranslation = "Waktunya sudah tidak cukup.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "时间:Shíjiān", "不够:búgòu"),
        correctAnswer = "时间,不够,了。",
        audioToSpeak = "时间不够了。"
    ),
    Exercise(
        id = "u99_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快走，要来不及了！",
        targetPinyin = "Kuài zǒu, yào láibují le!",
        targetTranslation = "Cepat jalan, nanti tidak sempat!",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了！:le!", "来不及:láibují", "快:Kuài", "要:yào", "走，:zǒu,"),
        correctAnswer = "快,走，,要,来不及,了！",
        audioToSpeak = "快走，要来不及了！"
    ),
    Exercise(
        id = "u99_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间不够了。",
        targetPinyin = "Shíjiān búgòu le.",
        targetTranslation = "Waktunya sudah tidak cukup.",
        sentenceWithBlank = "____ 不够 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "了。:le.", "不够:búgòu", "了！:le!"),
        correctAnswer = "时间,了。",
        audioToSpeak = "时间不够了。"
    ),
    Exercise(
        id = "u99_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快走，要来不及了！",
        targetPinyin = "Kuài zǒu, yào láibují le!",
        targetTranslation = "Cepat jalan, nanti tidak sempat!",
        sentenceWithBlank = "____ 走， 要 来不及 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "了！:le!", "来不及:láibují", "要:yào"),
        correctAnswer = "快,了！",
        audioToSpeak = "快走，要来不及了！"
    ),
    Exercise(
        id = "u99_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不够",
        targetPinyin = "búgòu",
        targetTranslation = "Tidak cukup",
        correctAnswer = "Tidak cukup",
        audioToSpeak = "不够",
        pictureOptions = listOf(
            PictureOption("u99_s5_p1_opt1_1", "Tidak cukup", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u99_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u99_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u99_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u99_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来不及",
        targetPinyin = "láibují",
        targetTranslation = "Tidak sempat / terlambat",
        correctAnswer = "Tidak sempat / terlambat",
        audioToSpeak = "来不及",
        pictureOptions = listOf(
            PictureOption("u99_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u99_s5_p1_opt2_1", "Tidak sempat / terlambat", "", R.drawable.art_time_clock, true),
            PictureOption("u99_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u99_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u99_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存",
        targetPinyin = "cún",
        targetTranslation = "Menyimpan / menabung",
        correctAnswer = "Menyimpan / menabung",
        audioToSpeak = "存",
        pictureOptions = listOf(
            PictureOption("u99_s5_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u99_s5_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u99_s5_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u99_s5_p1_q3_pc1_opt3", "Menyimpan / menabung", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u99_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s5_p1_m3_1", "不够", "búgòu", "Tidak cukup"),
            MatchPairItem("u99_s5_p1_m3_2", "来不及", "láibují", "Tidak sempat / terlambat"),
            MatchPairItem("u99_s5_p1_m3_3", "存", "cún", "Menyimpan / menabung")
        )
    ),

    Exercise(
        id = "u99_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak cukup",
        sentenceWithBlank = "不够 (________)",
        targetHanzi = "不够",
        targetPinyin = "búgòu",
        correctAnswer = "bugou",
        keyboardKeys = listOf("b", "u", "g", "o", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "不够"
    ),

    Exercise(
        id = "u99_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak sempat / terlambat",
        sentenceWithBlank = "来不及 (________)",
        targetHanzi = "来不及",
        targetPinyin = "láibují",
        correctAnswer = "laibuji",
        keyboardKeys = listOf("l", "a", "i", "b", "u", "j", "e", "o", "n", "g", "h", "s"),
        audioToSpeak = "来不及"
    ),

    Exercise(
        id = "u99_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 不够 了。",
        targetPinyin = "Shíjiān búgòu le.",
        targetTranslation = "Waktunya sudah tidak cukup.",
        correctAnswer = "Waktunya sudah tidak cukup.",
        audioToSpeak = "时间不够了。",
        options = listOf(
            "Waktunya sudah tidak cukup.",
            "Saat itu cuaca sangat dingin, kami semua pulang.",
            "Dia sejak dulu tidak pernah terlambat.",
            "Sekitar Imlek sangat ramai."
        )
    ),

    Exercise(
        id = "u99_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "快 走， 要 来不及 了！",
        targetPinyin = "Kuài zǒu, yào láibují le!",
        targetTranslation = "Cepat jalan, nanti tidak sempat!",
        correctAnswer = "Cepat jalan, nanti tidak sempat!",
        illustrationRes = 0,
        audioToSpeak = "快走，要来不及了！",
        options = listOf(
            "Cepat jalan, nanti tidak sempat!",
            "Setiap bulan aku menabung sedikit uang.",
            "Kalau ke bandara sekarang mungkin sudah tidak sempat.",
            "Betapa cerahnya cuaca hari ini!"
        )
    ),

    Exercise(
        id = "u99_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktunya sudah tidak cukup.",
        targetHanzi = "时间 不够 了。",
        targetPinyin = "Shíjiān búgòu le.",
        wordChips = listOf("了。:le.", "时间:Shíjiān", "不够:búgòu"),
        correctAnswer = "时间,不够,了。",
        illustrationRes = 0,
        audioToSpeak = "时间不够了。"
    ),

    Exercise(
        id = "u99_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cepat jalan, nanti tidak sempat!",
        targetHanzi = "快 走， 要 来不及 了！",
        targetPinyin = "Kuài zǒu, yào láibují le!",
        wordChips = listOf("了！:le!", "来不及:láibují", "快:Kuài", "要:yào", "走，:zǒu,"),
        correctAnswer = "快,走，,要,来不及,了！",
        audioToSpeak = "快走，要来不及了！"
    )
)

val bab99Stage5Part2Exercises = listOf(
    Exercise(
        id = "u99_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来不及",
        targetPinyin = "láibují",
        targetTranslation = "Tidak sempat / terlambat",
        correctAnswer = "Tidak sempat / terlambat",
        audioToSpeak = "来不及",
        pictureOptions = listOf(
            PictureOption("u99_s5_p2_opt1_1", "Tidak sempat / terlambat", "", R.drawable.art_time_clock, true),
            PictureOption("u99_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u99_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u99_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u99_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存",
        targetPinyin = "cún",
        targetTranslation = "Menyimpan / menabung",
        correctAnswer = "Menyimpan / menabung",
        audioToSpeak = "存",
        pictureOptions = listOf(
            PictureOption("u99_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u99_s5_p2_opt2_1", "Menyimpan / menabung", "", R.drawable.art_log_question, true),
            PictureOption("u99_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u99_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u99_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不够",
        targetPinyin = "búgòu",
        targetTranslation = "Tidak cukup",
        correctAnswer = "Tidak cukup",
        audioToSpeak = "不够",
        pictureOptions = listOf(
            PictureOption("u99_s5_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u99_s5_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u99_s5_p2_q3_pc1_opt3", "Tidak cukup", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u99_s5_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u99_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s5_p2_m3_1", "不够", "búgòu", "Tidak cukup"),
            MatchPairItem("u99_s5_p2_m3_2", "来不及", "láibují", "Tidak sempat / terlambat"),
            MatchPairItem("u99_s5_p2_m3_3", "存", "cún", "Menyimpan / menabung")
        )
    ),

    Exercise(
        id = "u99_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak sempat / terlambat",
        sentenceWithBlank = "来不及 (________)",
        targetHanzi = "来不及",
        targetPinyin = "láibují",
        correctAnswer = "laibuji",
        keyboardKeys = listOf("l", "a", "i", "b", "u", "j", "e", "o", "n", "g", "h", "s"),
        audioToSpeak = "来不及"
    ),

    Exercise(
        id = "u99_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyimpan / menabung",
        sentenceWithBlank = "存 (________)",
        targetHanzi = "存",
        targetPinyin = "cún",
        correctAnswer = "cun",
        keyboardKeys = listOf("c", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "存"
    ),

    Exercise(
        id = "u99_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每个月 都 存 一点 钱。",
        targetPinyin = "Wǒ měigèyuè dōu cún yìdiǎn qián.",
        targetTranslation = "Setiap bulan aku menabung sedikit uang.",
        correctAnswer = "Setiap bulan aku menabung sedikit uang.",
        audioToSpeak = "我每个月都存一点钱。",
        options = listOf(
            "Setiap bulan aku menabung sedikit uang.",
            "Dia sejak dulu tidak pernah terlambat.",
            "Sekitar Imlek sangat ramai.",
            "Bulan apa yang paling kamu suka?"
        )
    ),

    Exercise(
        id = "u99_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 去 机场 可能 来不及 了。",
        targetPinyin = "Xiànzài qù jīchǎng kěnéng láibují le.",
        targetTranslation = "Kalau ke bandara sekarang mungkin sudah tidak sempat.",
        correctAnswer = "Kalau ke bandara sekarang mungkin sudah tidak sempat.",
        illustrationRes = 0,
        audioToSpeak = "现在去机场可能来不及了。",
        options = listOf(
            "Kalau ke bandara sekarang mungkin sudah tidak sempat.",
            "Setiap bulan aku menabung sedikit uang.",
            "Betapa cerahnya cuaca hari ini!",
            "Dia menjadi semakin giat."
        )
    ),

    Exercise(
        id = "u99_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap bulan aku menabung sedikit uang.",
        targetHanzi = "我 每个月 都 存 一点 钱。",
        targetPinyin = "Wǒ měigèyuè dōu cún yìdiǎn qián.",
        wordChips = listOf("一点:yìdiǎn", "都:dōu", "存:cún", "每个月:měigèyuè", "钱。:qián.", "我:Wǒ"),
        correctAnswer = "我,每个月,都,存,一点,钱。",
        illustrationRes = 0,
        audioToSpeak = "我每个月都存一点钱。"
    ),

    Exercise(
        id = "u99_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau ke bandara sekarang mungkin sudah tidak sempat.",
        targetHanzi = "现在 去 机场 可能 来不及 了。",
        targetPinyin = "Xiànzài qù jīchǎng kěnéng láibují le.",
        wordChips = listOf("来不及:láibují", "了。:le.", "去:qù", "机场:jīchǎng", "现在:Xiànzài", "可能:kěnéng"),
        correctAnswer = "现在,去,机场,可能,来不及,了。",
        audioToSpeak = "现在去机场可能来不及了。"
    )
)
