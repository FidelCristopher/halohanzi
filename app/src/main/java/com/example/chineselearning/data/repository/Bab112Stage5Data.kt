package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab112Stage5Part1Exercises = listOf(
    Exercise(
        id = "u112_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请耐心等待。",
        targetPinyin = "Qǐng nàixīn děngdài.",
        targetTranslation = "Harap menunggu dengan sabar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "耐心:nàixīn", "等待。:děngdài."),
        correctAnswer = "请,耐心,等待。",
        audioToSpeak = "请耐心等待。"
    ),
    Exercise(
        id = "u112_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很期待假期。",
        targetPinyin = "Wǒ hěn qīdài jiàqī.",
        targetTranslation = "Aku sangat menantikan liburan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "我:Wǒ", "假期。:jiàqī.", "期待:qīdài"),
        correctAnswer = "我,很,期待,假期。",
        audioToSpeak = "我很期待假期。"
    ),
    Exercise(
        id = "u112_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请耐心等待。",
        targetPinyin = "Qǐng nàixīn děngdài.",
        targetTranslation = "Harap menunggu dengan sabar.",
        sentenceWithBlank = "____ 耐心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "等待。:děngdài.", "耐心:nàixīn", "很:hěn"),
        correctAnswer = "请,等待。",
        audioToSpeak = "请耐心等待。"
    ),
    Exercise(
        id = "u112_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很期待假期。",
        targetPinyin = "Wǒ hěn qīdài jiàqī.",
        targetTranslation = "Aku sangat menantikan liburan.",
        sentenceWithBlank = "____ 很 期待 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "假期。:jiàqī.", "很:hěn", "期待:qīdài"),
        correctAnswer = "我,假期。",
        audioToSpeak = "我很期待假期。"
    ),
    Exercise(
        id = "u112_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等待",
        targetPinyin = "děngdài",
        targetTranslation = "Menunggu",
        correctAnswer = "Menunggu",
        audioToSpeak = "等待",
        pictureOptions = listOf(
            PictureOption("u112_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u112_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u112_s5_p1_opt1_1", "Menunggu", "", R.drawable.art_tour_hotel, true),
            PictureOption("u112_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u112_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期待",
        targetPinyin = "qīdài",
        targetTranslation = "Menantikan / berharap",
        correctAnswer = "Menantikan / berharap",
        audioToSpeak = "期待",
        pictureOptions = listOf(
            PictureOption("u112_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u112_s5_p1_opt2_1", "Menantikan / berharap", "", R.drawable.art_gram_future, true),
            PictureOption("u112_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u112_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u112_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s5_p1_m3_1", "等待", "děngdài", "Menunggu"),
            MatchPairItem("u112_s5_p1_m3_2", "期待", "qīdài", "Menantikan / berharap")
        )
    ),

    Exercise(
        id = "u112_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menunggu",
        sentenceWithBlank = "等待 (________)",
        targetHanzi = "等待",
        targetPinyin = "děngdài",
        correctAnswer = "dengdai",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "等待"
    ),

    Exercise(
        id = "u112_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menantikan / berharap",
        sentenceWithBlank = "期待 (________)",
        targetHanzi = "期待",
        targetPinyin = "qīdài",
        correctAnswer = "qidai",
        keyboardKeys = listOf("q", "i", "d", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "期待"
    ),

    Exercise(
        id = "u112_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 耐心 等待。",
        targetPinyin = "Qǐng nàixīn děngdài.",
        targetTranslation = "Harap menunggu dengan sabar.",
        correctAnswer = "Harap menunggu dengan sabar.",
        audioToSpeak = "请耐心等待。",
        options = listOf(
            "Harap menunggu dengan sabar.",
            "Sejak kecil kita harus menghormati orang tua.",
            "Semua orang memujinya.",
            "Hubungan antarpribadi sangat penting."
        )
    ),

    Exercise(
        id = "u112_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 很 期待 假期。",
        targetPinyin = "Wǒ hěn qīdài jiàqī.",
        targetTranslation = "Aku sangat menantikan liburan.",
        correctAnswer = "Aku sangat menantikan liburan.",
        illustrationRes = 0,
        audioToSpeak = "我很期待假期。",
        options = listOf(
            "Aku sangat menantikan liburan.",
            "Semua orang menunggu kereta masuk di pintu.",
            "Kami sangat menantikan pertandingan besok.",
            "Dia sangat mementingkan kesehatan."
        )
    ),

    Exercise(
        id = "u112_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap menunggu dengan sabar.",
        targetHanzi = "请 耐心 等待。",
        targetPinyin = "Qǐng nàixīn děngdài.",
        wordChips = listOf("请:Qǐng", "耐心:nàixīn", "等待。:děngdài."),
        correctAnswer = "请,耐心,等待。",
        illustrationRes = 0,
        audioToSpeak = "请耐心等待。"
    ),

    Exercise(
        id = "u112_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sangat menantikan liburan.",
        targetHanzi = "我 很 期待 假期。",
        targetPinyin = "Wǒ hěn qīdài jiàqī.",
        wordChips = listOf("很:hěn", "我:Wǒ", "假期。:jiàqī.", "期待:qīdài"),
        correctAnswer = "我,很,期待,假期。",
        audioToSpeak = "我很期待假期。"
    )
)

val bab112Stage5Part2Exercises = listOf(
    Exercise(
        id = "u112_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期待",
        targetPinyin = "qīdài",
        targetTranslation = "Menantikan / berharap",
        correctAnswer = "Menantikan / berharap",
        audioToSpeak = "期待",
        pictureOptions = listOf(
            PictureOption("u112_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u112_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u112_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u112_s5_p2_opt1_1", "Menantikan / berharap", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u112_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等待",
        targetPinyin = "děngdài",
        targetTranslation = "Menunggu",
        correctAnswer = "Menunggu",
        audioToSpeak = "等待",
        pictureOptions = listOf(
            PictureOption("u112_s5_p2_q2_pc1_opt4", "Menunggu", "", R.drawable.art_tour_hotel, true),
            PictureOption("u112_s5_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u112_s5_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u112_s5_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u112_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s5_p2_m2_1", "等待", "děngdài", "Menunggu"),
            MatchPairItem("u112_s5_p2_m2_2", "期待", "qīdài", "Menantikan / berharap")
        )
    ),

    Exercise(
        id = "u112_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menantikan / berharap",
        sentenceWithBlank = "期待 (________)",
        targetHanzi = "期待",
        targetPinyin = "qīdài",
        correctAnswer = "qidai",
        keyboardKeys = listOf("q", "i", "d", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "期待"
    ),

    Exercise(
        id = "u112_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 在 门口 等待 火车 进站。",
        targetPinyin = "Dàjiā zài ménkǒu děngdài huǒchē jìnzhàn.",
        targetTranslation = "Semua orang menunggu kereta masuk di pintu.",
        correctAnswer = "Semua orang menunggu kereta masuk di pintu.",
        audioToSpeak = "大家在门口等待火车进站。",
        options = listOf(
            "Semua orang menunggu kereta masuk di pintu.",
            "Semua orang memujinya.",
            "Hubungan antarpribadi sangat penting.",
            "Guru memuji lukisan adik perempuan."
        )
    ),

    Exercise(
        id = "u112_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 非常 期待 明天 的 比赛。",
        targetPinyin = "Wǒmen fēicháng qīdài míngtiān de bǐsài.",
        targetTranslation = "Kami sangat menantikan pertandingan besok.",
        correctAnswer = "Kami sangat menantikan pertandingan besok.",
        illustrationRes = 0,
        audioToSpeak = "我们非常期待明天的比赛。",
        options = listOf(
            "Kami sangat menantikan pertandingan besok.",
            "Semua orang menunggu kereta masuk di pintu.",
            "Dia sangat mementingkan kesehatan.",
            "Gaji di perusahaan ini bagus."
        )
    ),

    Exercise(
        id = "u112_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang menunggu kereta masuk di pintu.",
        targetHanzi = "大家 在 门口 等待 火车 进站。",
        targetPinyin = "Dàjiā zài ménkǒu děngdài huǒchē jìnzhàn.",
        wordChips = listOf("门口:ménkǒu", "火车:huǒchē", "等待:děngdài", "大家:Dàjiā", "在:zài", "进站。:jìnzhàn."),
        correctAnswer = "大家,在,门口,等待,火车,进站。",
        illustrationRes = 0,
        audioToSpeak = "大家在门口等待火车进站。"
    ),

    Exercise(
        id = "u112_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sangat menantikan pertandingan besok.",
        targetHanzi = "我们 非常 期待 明天 的 比赛。",
        targetPinyin = "Wǒmen fēicháng qīdài míngtiān de bǐsài.",
        wordChips = listOf("的:de", "比赛。:bǐsài.", "非常:fēicháng", "期待:qīdài", "明天:míngtiān", "我们:Wǒmen"),
        correctAnswer = "我们,非常,期待,明天,的,比赛。",
        audioToSpeak = "我们非常期待明天的比赛。"
    )
)
