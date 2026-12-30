package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage2Part1Exercises = listOf(
    Exercise(
        id = "u57_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你太客气了！",
        targetPinyin = "Nǐ tài kèqi le!",
        targetTranslation = "Kamu terlalu sungkan!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("太:tài", "你:Nǐ", "了！:le!", "客气:kèqi"),
        correctAnswer = "你,太,客气,了！",
        audioToSpeak = "你太客气了！"
    ),
    Exercise(
        id = "u57_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很有礼貌。",
        targetPinyin = "Tā hěn yǒu lǐmào.",
        targetTranslation = "Dia sangat sopan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "有:yǒu", "礼貌。:lǐmào.", "他:Tā"),
        correctAnswer = "他,很,有,礼貌。",
        audioToSpeak = "他很有礼貌。"
    ),
    Exercise(
        id = "u57_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你太客气了！",
        targetPinyin = "Nǐ tài kèqi le!",
        targetTranslation = "Kamu terlalu sungkan!",
        sentenceWithBlank = "____ 太 客气 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了！:le!", "太:tài", "客气:kèqi"),
        correctAnswer = "你,了！",
        audioToSpeak = "你太客气了！"
    ),
    Exercise(
        id = "u57_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很有礼貌。",
        targetPinyin = "Tā hěn yǒu lǐmào.",
        targetTranslation = "Dia sangat sopan.",
        sentenceWithBlank = "____ 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "礼貌。:lǐmào.", "很:hěn", "有:yǒu"),
        correctAnswer = "他,礼貌。",
        audioToSpeak = "他很有礼貌。"
    ),
    Exercise(
        id = "u57_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "礼貌",
        targetPinyin = "lǐmào",
        targetTranslation = "Kesopanan / sopan",
        correctAnswer = "Kesopanan / sopan",
        audioToSpeak = "礼貌",
        pictureOptions = listOf(
            PictureOption("u57_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u57_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u57_s2_p1_opt1_1", "Kesopanan / sopan", "", R.drawable.art_etq_bow, true),
            PictureOption("u57_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u57_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客气",
        targetPinyin = "kèqi",
        targetTranslation = "Sungkan / sopan",
        correctAnswer = "Sungkan / sopan",
        audioToSpeak = "客气",
        pictureOptions = listOf(
            PictureOption("u57_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u57_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u57_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u57_s2_p1_opt2_1", "Sungkan / sopan", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u57_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尊重",
        targetPinyin = "zūnzhòng",
        targetTranslation = "Menghormati",
        correctAnswer = "Menghormati",
        audioToSpeak = "尊重",
        pictureOptions = listOf(
            PictureOption("u57_s2_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u57_s2_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u57_s2_p1_q3_pc1_opt2", "Menghormati", "", R.drawable.art_body_height, true),
            PictureOption("u57_s2_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u57_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s2_p1_m3_1", "礼貌", "lǐmào", "Kesopanan / sopan"),
            MatchPairItem("u57_s2_p1_m3_2", "客气", "kèqi", "Sungkan / sopan"),
            MatchPairItem("u57_s2_p1_m3_3", "尊重", "zūnzhòng", "Menghormati")
        )
    ),

    Exercise(
        id = "u57_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesopanan / sopan",
        sentenceWithBlank = "礼貌 (________)",
        targetHanzi = "礼貌",
        targetPinyin = "lǐmào",
        correctAnswer = "limao",
        keyboardKeys = listOf("l", "i", "m", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "礼貌"
    ),

    Exercise(
        id = "u57_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sungkan / sopan",
        sentenceWithBlank = "客气 (________)",
        targetHanzi = "客气",
        targetPinyin = "kèqi",
        correctAnswer = "keqi",
        keyboardKeys = listOf("k", "e", "q", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "客气"
    ),

    Exercise(
        id = "u57_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 太 客气 了！",
        targetPinyin = "Nǐ tài kèqi le!",
        targetTranslation = "Kamu terlalu sungkan!",
        correctAnswer = "Kamu terlalu sungkan!",
        audioToSpeak = "你太客气了！",
        options = listOf(
            "Kamu terlalu sungkan!",
            "Kita harus menghormati setiap guru.",
            "Semua adalah teman, jangan terlalu sungkan.",
            "Besok kita pergi makan bersama."
        )
    ),

    Exercise(
        id = "u57_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 很 有 礼貌。",
        targetPinyin = "Tā hěn yǒu lǐmào.",
        targetTranslation = "Dia sangat sopan.",
        correctAnswer = "Dia sangat sopan.",
        illustrationRes = 0,
        audioToSpeak = "他很有礼貌。",
        options = listOf(
            "Dia sangat sopan.",
            "Semua orang berkumpul bersama.",
            "Akhir pekan ini kami ada acara reuni teman sekolah.",
            "Teman lama sering makan bersama."
        )
    ),

    Exercise(
        id = "u57_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu terlalu sungkan!",
        targetHanzi = "你 太 客气 了！",
        targetPinyin = "Nǐ tài kèqi le!",
        wordChips = listOf("太:tài", "你:Nǐ", "了！:le!", "客气:kèqi"),
        correctAnswer = "你,太,客气,了！",
        illustrationRes = 0,
        audioToSpeak = "你太客气了！"
    ),

    Exercise(
        id = "u57_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat sopan.",
        targetHanzi = "他 很 有 礼貌。",
        targetPinyin = "Tā hěn yǒu lǐmào.",
        wordChips = listOf("很:hěn", "有:yǒu", "礼貌。:lǐmào.", "他:Tā"),
        correctAnswer = "他,很,有,礼貌。",
        audioToSpeak = "他很有礼貌。"
    )
)

val bab57Stage2Part2Exercises = listOf(
    Exercise(
        id = "u57_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客气",
        targetPinyin = "kèqi",
        targetTranslation = "Sungkan / sopan",
        correctAnswer = "Sungkan / sopan",
        audioToSpeak = "客气",
        pictureOptions = listOf(
            PictureOption("u57_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u57_s2_p2_opt1_1", "Sungkan / sopan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u57_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u57_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u57_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尊重",
        targetPinyin = "zūnzhòng",
        targetTranslation = "Menghormati",
        correctAnswer = "Menghormati",
        audioToSpeak = "尊重",
        pictureOptions = listOf(
            PictureOption("u57_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u57_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u57_s2_p2_opt2_1", "Menghormati", "", R.drawable.art_body_height, true),
            PictureOption("u57_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u57_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "礼貌",
        targetPinyin = "lǐmào",
        targetTranslation = "Kesopanan / sopan",
        correctAnswer = "Kesopanan / sopan",
        audioToSpeak = "礼貌",
        pictureOptions = listOf(
            PictureOption("u57_s2_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u57_s2_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u57_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u57_s2_p2_q3_pc1_opt3", "Kesopanan / sopan", "", R.drawable.art_etq_bow, true)
        )
    ),
    Exercise(
        id = "u57_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s2_p2_m3_1", "礼貌", "lǐmào", "Kesopanan / sopan"),
            MatchPairItem("u57_s2_p2_m3_2", "客气", "kèqi", "Sungkan / sopan"),
            MatchPairItem("u57_s2_p2_m3_3", "尊重", "zūnzhòng", "Menghormati")
        )
    ),

    Exercise(
        id = "u57_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sungkan / sopan",
        sentenceWithBlank = "客气 (________)",
        targetHanzi = "客气",
        targetPinyin = "kèqi",
        correctAnswer = "keqi",
        keyboardKeys = listOf("k", "e", "q", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "客气"
    ),

    Exercise(
        id = "u57_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghormati",
        sentenceWithBlank = "尊重 (________)",
        targetHanzi = "尊重",
        targetPinyin = "zūnzhòng",
        correctAnswer = "zunzhong",
        keyboardKeys = listOf("z", "u", "n", "h", "o", "g", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "尊重"
    ),

    Exercise(
        id = "u57_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该 尊重 每 一位 老师。",
        targetPinyin = "Wǒmen yīnggāi zūnzhòng měi yíwèi lǎoshī.",
        targetTranslation = "Kita harus menghormati setiap guru.",
        correctAnswer = "Kita harus menghormati setiap guru.",
        audioToSpeak = "我们应该尊重每一位老师。",
        options = listOf(
            "Kita harus menghormati setiap guru.",
            "Semua adalah teman, jangan terlalu sungkan.",
            "Besok kita pergi makan bersama.",
            "Semua orang berkumpul bersama."
        )
    ),

    Exercise(
        id = "u57_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都是 朋友， 不要 太 客气。",
        targetPinyin = "Dàjiā dōushì péngyou, búyào tài kèqi.",
        targetTranslation = "Semua adalah teman, jangan terlalu sungkan.",
        correctAnswer = "Semua adalah teman, jangan terlalu sungkan.",
        illustrationRes = 0,
        audioToSpeak = "大家都是朋友，不要太客气。",
        options = listOf(
            "Semua adalah teman, jangan terlalu sungkan.",
            "Akhir pekan ini kami ada acara reuni teman sekolah.",
            "Teman lama sering makan bersama.",
            "Mari kita bersulang bersama!"
        )
    ),

    Exercise(
        id = "u57_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menghormati setiap guru.",
        targetHanzi = "我们 应该 尊重 每 一位 老师。",
        targetPinyin = "Wǒmen yīnggāi zūnzhòng měi yíwèi lǎoshī.",
        wordChips = listOf("每:měi", "一位:yíwèi", "我们:Wǒmen", "应该:yīnggāi", "老师。:lǎoshī.", "尊重:zūnzhòng"),
        correctAnswer = "我们,应该,尊重,每,一位,老师。",
        illustrationRes = 0,
        audioToSpeak = "我们应该尊重每一位老师。"
    ),

    Exercise(
        id = "u57_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua adalah teman, jangan terlalu sungkan.",
        targetHanzi = "大家 都是 朋友， 不要 太 客气。",
        targetPinyin = "Dàjiā dōushì péngyou, búyào tài kèqi.",
        wordChips = listOf("客气。:kèqi.", "太:tài", "不要:búyào", "大家:Dàjiā", "朋友，:péngyou,", "都是:dōushì"),
        correctAnswer = "大家,都是,朋友，,不要,太,客气。",
        audioToSpeak = "大家都是朋友，不要太客气。"
    )
)
