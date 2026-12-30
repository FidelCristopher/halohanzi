package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage5Part1Exercises = listOf(
    Exercise(
        id = "u87_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们队赢了！",
        targetPinyin = "Wǒmen duì yíng le!",
        targetTranslation = "Tim kami menang!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("队:duì", "了！:le!", "我们:Wǒmen", "赢:yíng"),
        correctAnswer = "我们,队,赢,了！",
        audioToSpeak = "我们队赢了！"
    ),
    Exercise(
        id = "u87_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他打败了对手。",
        targetPinyin = "Tā dǎbài le duìshǒu.",
        targetTranslation = "Dia mengalahkan lawan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "打败:dǎbài", "了:le", "对手。:duìshǒu."),
        correctAnswer = "他,打败,了,对手。",
        audioToSpeak = "他打败了对手。"
    ),
    Exercise(
        id = "u87_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们队赢了！",
        targetPinyin = "Wǒmen duì yíng le!",
        targetTranslation = "Tim kami menang!",
        sentenceWithBlank = "____ 队 赢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "了！:le!", "队:duì", "赢:yíng"),
        correctAnswer = "我们,了！",
        audioToSpeak = "我们队赢了！"
    ),
    Exercise(
        id = "u87_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他打败了对手。",
        targetPinyin = "Tā dǎbài le duìshǒu.",
        targetTranslation = "Dia mengalahkan lawan.",
        sentenceWithBlank = "____ 打败 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "对手。:duìshǒu.", "打败:dǎbài", "了:le"),
        correctAnswer = "他,对手。",
        audioToSpeak = "他打败了对手。"
    ),
    Exercise(
        id = "u87_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赢",
        targetPinyin = "yíng",
        targetTranslation = "Menang",
        correctAnswer = "Menang",
        audioToSpeak = "赢",
        pictureOptions = listOf(
            PictureOption("u87_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u87_s5_p1_opt1_1", "Menang", "", R.drawable.art_eval_trophy, true),
            PictureOption("u87_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u87_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u87_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赢得",
        targetPinyin = "yíngdé",
        targetTranslation = "Memenangkan / meraih",
        correctAnswer = "Memenangkan / meraih",
        audioToSpeak = "赢得",
        pictureOptions = listOf(
            PictureOption("u87_s5_p1_opt2_1", "Memenangkan / meraih", "", R.drawable.art_eval_trophy, true),
            PictureOption("u87_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u87_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u87_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u87_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打败",
        targetPinyin = "dǎbài",
        targetTranslation = "Mengalahkan",
        correctAnswer = "Mengalahkan",
        audioToSpeak = "打败",
        pictureOptions = listOf(
            PictureOption("u87_s5_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u87_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u87_s5_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u87_s5_p1_q3_pc1_opt1", "Mengalahkan", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u87_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s5_p1_m3_1", "赢", "yíng", "Menang"),
            MatchPairItem("u87_s5_p1_m3_2", "赢得", "yíngdé", "Memenangkan / meraih"),
            MatchPairItem("u87_s5_p1_m3_3", "打败", "dǎbài", "Mengalahkan")
        )
    ),

    Exercise(
        id = "u87_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menang",
        sentenceWithBlank = "赢 (________)",
        targetHanzi = "赢",
        targetPinyin = "yíng",
        correctAnswer = "ying",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "赢"
    ),

    Exercise(
        id = "u87_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memenangkan / meraih",
        sentenceWithBlank = "赢得 (________)",
        targetHanzi = "赢得",
        targetPinyin = "yíngdé",
        correctAnswer = "yingde",
        keyboardKeys = listOf("y", "i", "n", "g", "d", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "赢得"
    ),

    Exercise(
        id = "u87_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 队 赢 了！",
        targetPinyin = "Wǒmen duì yíng le!",
        targetTranslation = "Tim kami menang!",
        correctAnswer = "Tim kami menang!",
        audioToSpeak = "我们队赢了！",
        options = listOf(
            "Tim kami menang!",
            "Semua anggota tim sedang berlatih dengan serius.",
            "Ayah adalah seorang penggemar bola.",
            "Dia memutuskan ikut bertanding besok."
        )
    ),

    Exercise(
        id = "u87_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 打败 了 对手。",
        targetPinyin = "Tā dǎbài le duìshǒu.",
        targetTranslation = "Dia mengalahkan lawan.",
        correctAnswer = "Dia mengalahkan lawan.",
        illustrationRes = 0,
        audioToSpeak = "他打败了对手。",
        options = listOf(
            "Dia mengalahkan lawan.",
            "Dia memenangkan pertandingan kali ini.",
            "Semua berlatih keras, akhirnya menang.",
            "Jangan kecewa, lain kali coba lagi."
        )
    ),

    Exercise(
        id = "u87_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami menang!",
        targetHanzi = "我们 队 赢 了！",
        targetPinyin = "Wǒmen duì yíng le!",
        wordChips = listOf("队:duì", "了！:le!", "我们:Wǒmen", "赢:yíng"),
        correctAnswer = "我们,队,赢,了！",
        illustrationRes = 0,
        audioToSpeak = "我们队赢了！"
    ),

    Exercise(
        id = "u87_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengalahkan lawan.",
        targetHanzi = "他 打败 了 对手。",
        targetPinyin = "Tā dǎbài le duìshǒu.",
        wordChips = listOf("他:Tā", "打败:dǎbài", "了:le", "对手。:duìshǒu."),
        correctAnswer = "他,打败,了,对手。",
        audioToSpeak = "他打败了对手。"
    )
)

val bab87Stage5Part2Exercises = listOf(
    Exercise(
        id = "u87_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赢得",
        targetPinyin = "yíngdé",
        targetTranslation = "Memenangkan / meraih",
        correctAnswer = "Memenangkan / meraih",
        audioToSpeak = "赢得",
        pictureOptions = listOf(
            PictureOption("u87_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u87_s5_p2_opt1_1", "Memenangkan / meraih", "", R.drawable.art_eval_trophy, true),
            PictureOption("u87_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u87_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u87_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打败",
        targetPinyin = "dǎbài",
        targetTranslation = "Mengalahkan",
        correctAnswer = "Mengalahkan",
        audioToSpeak = "打败",
        pictureOptions = listOf(
            PictureOption("u87_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u87_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u87_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u87_s5_p2_opt2_1", "Mengalahkan", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u87_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赢",
        targetPinyin = "yíng",
        targetTranslation = "Menang",
        correctAnswer = "Menang",
        audioToSpeak = "赢",
        pictureOptions = listOf(
            PictureOption("u87_s5_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u87_s5_p2_q3_pc1_opt1", "Menang", "", R.drawable.art_eval_trophy, true),
            PictureOption("u87_s5_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u87_s5_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u87_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s5_p2_m3_1", "赢", "yíng", "Menang"),
            MatchPairItem("u87_s5_p2_m3_2", "赢得", "yíngdé", "Memenangkan / meraih"),
            MatchPairItem("u87_s5_p2_m3_3", "打败", "dǎbài", "Mengalahkan")
        )
    ),

    Exercise(
        id = "u87_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memenangkan / meraih",
        sentenceWithBlank = "赢得 (________)",
        targetHanzi = "赢得",
        targetPinyin = "yíngdé",
        correctAnswer = "yingde",
        keyboardKeys = listOf("y", "i", "n", "g", "d", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "赢得"
    ),

    Exercise(
        id = "u87_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengalahkan",
        sentenceWithBlank = "打败 (________)",
        targetHanzi = "打败",
        targetPinyin = "dǎbài",
        correctAnswer = "dabai",
        keyboardKeys = listOf("d", "a", "b", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打败"
    ),

    Exercise(
        id = "u87_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 赢得 了 这 次 比赛。",
        targetPinyin = "Tā yíngdé le zhè cì bǐsài.",
        targetTranslation = "Dia memenangkan pertandingan kali ini.",
        correctAnswer = "Dia memenangkan pertandingan kali ini.",
        audioToSpeak = "她赢得了这次比赛。",
        options = listOf(
            "Dia memenangkan pertandingan kali ini.",
            "Ayah adalah seorang penggemar bola.",
            "Dia memutuskan ikut bertanding besok.",
            "Kejuaraan besar internasional tahun ini sangat seru."
        )
    ),

    Exercise(
        id = "u87_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 努力 练习， 终于 赢 了。",
        targetPinyin = "Dàjiā nǔlì liànxí, zhōngyú yíng le.",
        targetTranslation = "Semua berlatih keras, akhirnya menang.",
        correctAnswer = "Semua berlatih keras, akhirnya menang.",
        illustrationRes = 0,
        audioToSpeak = "大家努力练习，终于赢了。",
        options = listOf(
            "Semua berlatih keras, akhirnya menang.",
            "Dia memenangkan pertandingan kali ini.",
            "Jangan kecewa, lain kali coba lagi.",
            "Lawannya sangat tangguh."
        )
    ),

    Exercise(
        id = "u87_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memenangkan pertandingan kali ini.",
        targetHanzi = "她 赢得 了 这 次 比赛。",
        targetPinyin = "Tā yíngdé le zhè cì bǐsài.",
        wordChips = listOf("赢得:yíngdé", "次:cì", "了:le", "比赛。:bǐsài.", "这:zhè", "她:Tā"),
        correctAnswer = "她,赢得,了,这,次,比赛。",
        illustrationRes = 0,
        audioToSpeak = "她赢得了这次比赛。"
    ),

    Exercise(
        id = "u87_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua berlatih keras, akhirnya menang.",
        targetHanzi = "大家 努力 练习， 终于 赢 了。",
        targetPinyin = "Dàjiā nǔlì liànxí, zhōngyú yíng le.",
        wordChips = listOf("赢:yíng", "了。:le.", "终于:zhōngyú", "练习，:liànxí,", "努力:nǔlì", "大家:Dàjiā"),
        correctAnswer = "大家,努力,练习，,终于,赢,了。",
        audioToSpeak = "大家努力练习，终于赢了。"
    )
)
