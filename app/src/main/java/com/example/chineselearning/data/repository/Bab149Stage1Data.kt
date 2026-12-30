package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage1Part1Exercises = listOf(
    Exercise(
        id = "u149_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们来分析问题。",
        targetPinyin = "Wǒmen lái fēnxī wèntí.",
        targetTranslation = "Mari kita analisis masalahnya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("问题。:wèntí.", "我们:Wǒmen", "来:lái", "分析:fēnxī"),
        correctAnswer = "我们,来,分析,问题。",
        audioToSpeak = "我们来分析问题。"
    ),
    Exercise(
        id = "u149_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的逻辑很清楚。",
        targetPinyin = "Nǐ de luójí hěn qīngchu.",
        targetTranslation = "Logikamu sangat jelas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:Nǐ", "逻辑:luójí", "很:hěn", "的:de", "清楚。:qīngchu."),
        correctAnswer = "你,的,逻辑,很,清楚。",
        audioToSpeak = "你的逻辑很清楚。"
    ),
    Exercise(
        id = "u149_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们来分析问题。",
        targetPinyin = "Wǒmen lái fēnxī wèntí.",
        targetTranslation = "Mari kita analisis masalahnya.",
        sentenceWithBlank = "____ 来 分析 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "问题。:wèntí.", "来:lái", "分析:fēnxī"),
        correctAnswer = "我们,问题。",
        audioToSpeak = "我们来分析问题。"
    ),
    Exercise(
        id = "u149_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的逻辑很清楚。",
        targetPinyin = "Nǐ de luójí hěn qīngchu.",
        targetTranslation = "Logikamu sangat jelas.",
        sentenceWithBlank = "____ 的 逻辑 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "清楚。:qīngchu.", "逻辑:luójí", "很:hěn"),
        correctAnswer = "你,清楚。",
        audioToSpeak = "你的逻辑很清楚。"
    ),
    Exercise(
        id = "u149_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分析",
        targetPinyin = "fēnxī",
        targetTranslation = "Menganalisis",
        correctAnswer = "Menganalisis",
        audioToSpeak = "分析",
        pictureOptions = listOf(
            PictureOption("u149_s1_p1_opt1_1", "Menganalisis", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u149_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u149_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u149_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逻辑",
        targetPinyin = "luójí",
        targetTranslation = "Logika",
        correctAnswer = "Logika",
        audioToSpeak = "逻辑",
        pictureOptions = listOf(
            PictureOption("u149_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u149_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u149_s1_p1_opt2_1", "Logika", "", R.drawable.art_edu_study, true),
            PictureOption("u149_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u149_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证据",
        targetPinyin = "zhèngjù",
        targetTranslation = "Bukti",
        correctAnswer = "Bukti",
        audioToSpeak = "证据",
        pictureOptions = listOf(
            PictureOption("u149_s1_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s1_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u149_s1_p1_q3_pc1_opt1", "Bukti", "", R.drawable.art_tour_passport, true),
            PictureOption("u149_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u149_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s1_p1_m3_1", "分析", "fēnxī", "Menganalisis"),
            MatchPairItem("u149_s1_p1_m3_2", "逻辑", "luójí", "Logika"),
            MatchPairItem("u149_s1_p1_m3_3", "证据", "zhèngjù", "Bukti")
        )
    ),

    Exercise(
        id = "u149_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menganalisis",
        sentenceWithBlank = "分析 (________)",
        targetHanzi = "分析",
        targetPinyin = "fēnxī",
        correctAnswer = "fenxi",
        keyboardKeys = listOf("f", "e", "n", "x", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分析"
    ),

    Exercise(
        id = "u149_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Logika",
        sentenceWithBlank = "逻辑 (________)",
        targetHanzi = "逻辑",
        targetPinyin = "luójí",
        correctAnswer = "luoji",
        keyboardKeys = listOf("l", "u", "o", "j", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "逻辑"
    ),

    Exercise(
        id = "u149_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 来 分析 问题。",
        targetPinyin = "Wǒmen lái fēnxī wèntí.",
        targetTranslation = "Mari kita analisis masalahnya.",
        correctAnswer = "Mari kita analisis masalahnya.",
        audioToSpeak = "我们来分析问题。",
        options = listOf(
            "Mari kita analisis masalahnya.",
            "Saya setuju dengan kesimpulan ini.",
            "Menjadi orang harus punya prinsip.",
            "Teori harus digabungkan dengan praktik."
        )
    ),

    Exercise(
        id = "u149_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 的 逻辑 很 清楚。",
        targetPinyin = "Nǐ de luójí hěn qīngchu.",
        targetTranslation = "Logikamu sangat jelas.",
        correctAnswer = "Logikamu sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "你的逻辑很清楚。",
        options = listOf(
            "Logikamu sangat jelas.",
            "Teori harus digabungkan dengan praktik.",
            "Setelah berdiskusi kami menarik kesimpulan.",
            "Ucapanmu masuk akal."
        )
    ),

    Exercise(
        id = "u149_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita analisis masalahnya.",
        targetHanzi = "我们 来 分析 问题。",
        targetPinyin = "Wǒmen lái fēnxī wèntí.",
        wordChips = listOf("问题。:wèntí.", "我们:Wǒmen", "来:lái", "分析:fēnxī"),
        correctAnswer = "我们,来,分析,问题。",
        illustrationRes = 0,
        audioToSpeak = "我们来分析问题。"
    ),

    Exercise(
        id = "u149_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Logikamu sangat jelas.",
        targetHanzi = "你 的 逻辑 很 清楚。",
        targetPinyin = "Nǐ de luójí hěn qīngchu.",
        wordChips = listOf("你:Nǐ", "逻辑:luójí", "很:hěn", "的:de", "清楚。:qīngchu."),
        correctAnswer = "你,的,逻辑,很,清楚。",
        audioToSpeak = "你的逻辑很清楚。"
    )
)

val bab149Stage1Part2Exercises = listOf(
    Exercise(
        id = "u149_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逻辑",
        targetPinyin = "luójí",
        targetTranslation = "Logika",
        correctAnswer = "Logika",
        audioToSpeak = "逻辑",
        pictureOptions = listOf(
            PictureOption("u149_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s1_p2_opt1_1", "Logika", "", R.drawable.art_edu_classroom, true),
            PictureOption("u149_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u149_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证据",
        targetPinyin = "zhèngjù",
        targetTranslation = "Bukti",
        correctAnswer = "Bukti",
        audioToSpeak = "证据",
        pictureOptions = listOf(
            PictureOption("u149_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u149_s1_p2_opt2_1", "Bukti", "", R.drawable.art_tour_passport, true),
            PictureOption("u149_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u149_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分析",
        targetPinyin = "fēnxī",
        targetTranslation = "Menganalisis",
        correctAnswer = "Menganalisis",
        audioToSpeak = "分析",
        pictureOptions = listOf(
            PictureOption("u149_s1_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u149_s1_p2_q3_pc1_opt1", "Menganalisis", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s1_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u149_s1_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u149_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s1_p2_m3_1", "分析", "fēnxī", "Menganalisis"),
            MatchPairItem("u149_s1_p2_m3_2", "逻辑", "luójí", "Logika"),
            MatchPairItem("u149_s1_p2_m3_3", "证据", "zhèngjù", "Bukti")
        )
    ),

    Exercise(
        id = "u149_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Logika",
        sentenceWithBlank = "逻辑 (________)",
        targetHanzi = "逻辑",
        targetPinyin = "luójí",
        correctAnswer = "luoji",
        keyboardKeys = listOf("l", "u", "o", "j", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "逻辑"
    ),

    Exercise(
        id = "u149_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bukti",
        sentenceWithBlank = "证据 (________)",
        targetHanzi = "证据",
        targetPinyin = "zhèngjù",
        correctAnswer = "zhengju",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "j", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "证据"
    ),

    Exercise(
        id = "u149_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "警察 已经 找到 了 证据。",
        targetPinyin = "Jǐngchá yǐjīng zhǎodào le zhèngjù.",
        targetTranslation = "Polisi sudah menemukan buktinya.",
        correctAnswer = "Polisi sudah menemukan buktinya.",
        audioToSpeak = "警察已经找到了证据。",
        options = listOf(
            "Polisi sudah menemukan buktinya.",
            "Menjadi orang harus punya prinsip.",
            "Teori harus digabungkan dengan praktik.",
            "Setelah berdiskusi kami menarik kesimpulan."
        )
    ),

    Exercise(
        id = "u149_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 仔细 分析 了 市场 情况。",
        targetPinyin = "Tā zǐxì fēnxī le shìchǎng qíngkuàng.",
        targetTranslation = "Dia menganalisis kondisi pasar dengan teliti.",
        correctAnswer = "Dia menganalisis kondisi pasar dengan teliti.",
        illustrationRes = 0,
        audioToSpeak = "他仔细分析了市场情况。",
        options = listOf(
            "Dia menganalisis kondisi pasar dengan teliti.",
            "Setelah berdiskusi kami menarik kesimpulan.",
            "Ucapanmu masuk akal.",
            "Konsep ini sangat sederhana."
        )
    ),

    Exercise(
        id = "u149_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Polisi sudah menemukan buktinya.",
        targetHanzi = "警察 已经 找到 了 证据。",
        targetPinyin = "Jǐngchá yǐjīng zhǎodào le zhèngjù.",
        wordChips = listOf("了:le", "找到:zhǎodào", "警察:Jǐngchá", "已经:yǐjīng", "证据。:zhèngjù."),
        correctAnswer = "警察,已经,找到,了,证据。",
        illustrationRes = 0,
        audioToSpeak = "警察已经找到了证据。"
    ),

    Exercise(
        id = "u149_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menganalisis kondisi pasar dengan teliti.",
        targetHanzi = "他 仔细 分析 了 市场 情况。",
        targetPinyin = "Tā zǐxì fēnxī le shìchǎng qíngkuàng.",
        wordChips = listOf("了:le", "情况。:qíngkuàng.", "他:Tā", "分析:fēnxī", "市场:shìchǎng", "仔细:zǐxì"),
        correctAnswer = "他,仔细,分析,了,市场,情况。",
        audioToSpeak = "他仔细分析了市场情况。"
    )
)
