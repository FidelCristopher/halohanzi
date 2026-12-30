package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab112Stage4Part1Exercises = listOf(
    Exercise(
        id = "u112_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家都称赞他。",
        targetPinyin = "Dàjiā dōu chēngzàn tā.",
        targetTranslation = "Semua orang memujinya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("都:dōu", "大家:Dàjiā", "称赞:chēngzàn", "他。:tā."),
        correctAnswer = "大家,都,称赞,他。",
        audioToSpeak = "大家都称赞他。"
    ),
    Exercise(
        id = "u112_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人际关系很重要。",
        targetPinyin = "Rénjì guānxi hěn zhòngyào.",
        targetTranslation = "Hubungan antarpribadi sangat penting.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("人际:Rénjì", "关系:guānxi", "很:hěn", "重要。:zhòngyào."),
        correctAnswer = "人际,关系,很,重要。",
        audioToSpeak = "人际关系很重要。"
    ),
    Exercise(
        id = "u112_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家都称赞他。",
        targetPinyin = "Dàjiā dōu chēngzàn tā.",
        targetTranslation = "Semua orang memujinya.",
        sentenceWithBlank = "____ 都 称赞 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "他。:tā.", "都:dōu", "称赞:chēngzàn"),
        correctAnswer = "大家,他。",
        audioToSpeak = "大家都称赞他。"
    ),
    Exercise(
        id = "u112_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人际关系很重要。",
        targetPinyin = "Rénjì guānxi hěn zhòngyào.",
        targetTranslation = "Hubungan antarpribadi sangat penting.",
        sentenceWithBlank = "____ 关系 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人际:Rénjì", "重要。:zhòngyào.", "关系:guānxi", "很:hěn"),
        correctAnswer = "人际,重要。",
        audioToSpeak = "人际关系很重要。"
    ),
    Exercise(
        id = "u112_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称赞",
        targetPinyin = "chēngzàn",
        targetTranslation = "Memuji",
        correctAnswer = "Memuji",
        audioToSpeak = "称赞",
        pictureOptions = listOf(
            PictureOption("u112_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u112_s4_p1_opt1_1", "Memuji", "", R.drawable.art_eval_trophy, true),
            PictureOption("u112_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u112_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u112_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人际",
        targetPinyin = "rénjì",
        targetTranslation = "Antarpribadi",
        correctAnswer = "Antarpribadi",
        audioToSpeak = "人际",
        pictureOptions = listOf(
            PictureOption("u112_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u112_s4_p1_opt2_1", "Antarpribadi", "", R.drawable.art_rel_care, true),
            PictureOption("u112_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u112_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u112_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s4_p1_m3_1", "称赞", "chēngzàn", "Memuji"),
            MatchPairItem("u112_s4_p1_m3_2", "人际", "rénjì", "Antarpribadi")
        )
    ),

    Exercise(
        id = "u112_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memuji",
        sentenceWithBlank = "称赞 (________)",
        targetHanzi = "称赞",
        targetPinyin = "chēngzàn",
        correctAnswer = "chengzan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "称赞"
    ),

    Exercise(
        id = "u112_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Antarpribadi",
        sentenceWithBlank = "人际 (________)",
        targetHanzi = "人际",
        targetPinyin = "rénjì",
        correctAnswer = "renji",
        keyboardKeys = listOf("r", "e", "n", "j", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人际"
    ),

    Exercise(
        id = "u112_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 都 称赞 他。",
        targetPinyin = "Dàjiā dōu chēngzàn tā.",
        targetTranslation = "Semua orang memujinya.",
        correctAnswer = "Semua orang memujinya.",
        audioToSpeak = "大家都称赞他。",
        options = listOf(
            "Semua orang memujinya.",
            "Kami sangat menghormati guru.",
            "Ini adalah istri Tuan Wang.",
            "Sejak kecil kita harus menghormati orang tua."
        )
    ),

    Exercise(
        id = "u112_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "人际 关系 很 重要。",
        targetPinyin = "Rénjì guānxi hěn zhòngyào.",
        targetTranslation = "Hubungan antarpribadi sangat penting.",
        correctAnswer = "Hubungan antarpribadi sangat penting.",
        illustrationRes = 0,
        audioToSpeak = "人际关系很重要。",
        options = listOf(
            "Hubungan antarpribadi sangat penting.",
            "Hubungan antarpribadi yang baik membuat orang senang.",
            "Harap menunggu dengan sabar.",
            "Aku sangat menantikan liburan."
        )
    ),

    Exercise(
        id = "u112_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang memujinya.",
        targetHanzi = "大家 都 称赞 他。",
        targetPinyin = "Dàjiā dōu chēngzàn tā.",
        wordChips = listOf("都:dōu", "大家:Dàjiā", "称赞:chēngzàn", "他。:tā."),
        correctAnswer = "大家,都,称赞,他。",
        illustrationRes = 0,
        audioToSpeak = "大家都称赞他。"
    ),

    Exercise(
        id = "u112_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hubungan antarpribadi sangat penting.",
        targetHanzi = "人际 关系 很 重要。",
        targetPinyin = "Rénjì guānxi hěn zhòngyào.",
        wordChips = listOf("人际:Rénjì", "关系:guānxi", "很:hěn", "重要。:zhòngyào."),
        correctAnswer = "人际,关系,很,重要。",
        audioToSpeak = "人际关系很重要。"
    )
)

val bab112Stage4Part2Exercises = listOf(
    Exercise(
        id = "u112_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人际",
        targetPinyin = "rénjì",
        targetTranslation = "Antarpribadi",
        correctAnswer = "Antarpribadi",
        audioToSpeak = "人际",
        pictureOptions = listOf(
            PictureOption("u112_s4_p2_opt1_1", "Antarpribadi", "", R.drawable.art_rel_care, true),
            PictureOption("u112_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u112_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u112_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u112_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称赞",
        targetPinyin = "chēngzàn",
        targetTranslation = "Memuji",
        correctAnswer = "Memuji",
        audioToSpeak = "称赞",
        pictureOptions = listOf(
            PictureOption("u112_s4_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u112_s4_p2_q2_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u112_s4_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u112_s4_p2_q2_pc1_opt4", "Memuji", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u112_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s4_p2_m2_1", "称赞", "chēngzàn", "Memuji"),
            MatchPairItem("u112_s4_p2_m2_2", "人际", "rénjì", "Antarpribadi")
        )
    ),

    Exercise(
        id = "u112_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Antarpribadi",
        sentenceWithBlank = "人际 (________)",
        targetHanzi = "人际",
        targetPinyin = "rénjì",
        correctAnswer = "renji",
        keyboardKeys = listOf("r", "e", "n", "j", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人际"
    ),

    Exercise(
        id = "u112_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 称赞 了 妹妹 的 画。",
        targetPinyin = "Lǎoshī chēngzàn le mèimei de huà.",
        targetTranslation = "Guru memuji lukisan adik perempuan.",
        correctAnswer = "Guru memuji lukisan adik perempuan.",
        audioToSpeak = "老师称赞了妹妹的画。",
        options = listOf(
            "Guru memuji lukisan adik perempuan.",
            "Ini adalah istri Tuan Wang.",
            "Sejak kecil kita harus menghormati orang tua.",
            "Semua orang memujinya."
        )
    ),

    Exercise(
        id = "u112_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "良好 人际 关系 让 人 开心。",
        targetPinyin = "Liánghǎo rénjì guānxi ràng rén kāixīn.",
        targetTranslation = "Hubungan antarpribadi yang baik membuat orang senang.",
        correctAnswer = "Hubungan antarpribadi yang baik membuat orang senang.",
        illustrationRes = 0,
        audioToSpeak = "良好人际关系让人开心。",
        options = listOf(
            "Hubungan antarpribadi yang baik membuat orang senang.",
            "Harap menunggu dengan sabar.",
            "Aku sangat menantikan liburan.",
            "Semua orang menunggu kereta masuk di pintu."
        )
    ),

    Exercise(
        id = "u112_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memuji lukisan adik perempuan.",
        targetHanzi = "老师 称赞 了 妹妹 的 画。",
        targetPinyin = "Lǎoshī chēngzàn le mèimei de huà.",
        wordChips = listOf("老师:Lǎoshī", "妹妹:mèimei", "了:le", "画。:huà.", "的:de", "称赞:chēngzàn"),
        correctAnswer = "老师,称赞,了,妹妹,的,画。",
        illustrationRes = 0,
        audioToSpeak = "老师称赞了妹妹的画。"
    ),

    Exercise(
        id = "u112_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hubungan antarpribadi yang baik membuat orang senang.",
        targetHanzi = "良好 人际 关系 让 人 开心。",
        targetPinyin = "Liánghǎo rénjì guānxi ràng rén kāixīn.",
        wordChips = listOf("关系:guānxi", "良好:Liánghǎo", "开心。:kāixīn.", "人际:rénjì", "人:rén", "让:ràng"),
        correctAnswer = "良好,人际,关系,让,人,开心。",
        audioToSpeak = "良好人际关系让人开心。"
    )
)
