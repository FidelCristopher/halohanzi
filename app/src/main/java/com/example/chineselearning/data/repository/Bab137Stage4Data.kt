package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab137Stage4Part1Exercises = listOf(
    Exercise(
        id = "u137_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "四周很安静。",
        targetPinyin = "Sìzhōu hěn ānjìng.",
        targetTranslation = "Sekeliling sangat tenang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("安静。:ānjìng.", "很:hěn", "四周:Sìzhōu"),
        correctAnswer = "四周,很,安静。",
        audioToSpeak = "四周很安静。"
    ),
    Exercise(
        id = "u137_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大海无限大。",
        targetPinyin = "Dàhǎi wúxiàn dà.",
        targetTranslation = "Lautan luas tak terbatas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大海:Dàhǎi", "无限:wúxiàn", "大。:dà."),
        correctAnswer = "大海,无限,大。",
        audioToSpeak = "大海无限大。"
    ),
    Exercise(
        id = "u137_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "四周很安静。",
        targetPinyin = "Sìzhōu hěn ānjìng.",
        targetTranslation = "Sekeliling sangat tenang.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("四周:Sìzhōu", "安静。:ānjìng.", "很:hěn", "大海:Dàhǎi"),
        correctAnswer = "四周,安静。",
        audioToSpeak = "四周很安静。"
    ),
    Exercise(
        id = "u137_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大海无限大。",
        targetPinyin = "Dàhǎi wúxiàn dà.",
        targetTranslation = "Lautan luas tak terbatas.",
        sentenceWithBlank = "____ 无限 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大海:Dàhǎi", "大。:dà.", "无限:wúxiàn", "安静。:ānjìng."),
        correctAnswer = "大海,大。",
        audioToSpeak = "大海无限大。"
    ),
    Exercise(
        id = "u137_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四周",
        targetPinyin = "sìzhōu",
        targetTranslation = "sekeliling, sekitar",
        correctAnswer = "sekeliling, sekitar",
        audioToSpeak = "四周",
        pictureOptions = listOf(
            PictureOption("u137_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s4_p1_opt1_1", "sekeliling, sekitar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u137_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u137_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四处",
        targetPinyin = "sìchù",
        targetTranslation = "di mana-mana",
        correctAnswer = "di mana-mana",
        audioToSpeak = "四处",
        pictureOptions = listOf(
            PictureOption("u137_s4_p1_opt2_1", "di mana-mana", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u137_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u137_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u137_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u137_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无限",
        targetPinyin = "wúxiàn",
        targetTranslation = "tak terbatas",
        correctAnswer = "tak terbatas",
        audioToSpeak = "无限",
        pictureOptions = listOf(
            PictureOption("u137_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u137_s4_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u137_s4_p1_q3_pc1_opt1", "tak terbatas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u137_s4_p1_q3_pc1_opt2", "tas", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u137_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s4_p1_m3_1", "四周", "sìzhōu", "sekeliling, sekitar"),
            MatchPairItem("u137_s4_p1_m3_2", "四处", "sìchù", "di mana-mana"),
            MatchPairItem("u137_s4_p1_m3_3", "无限", "wúxiàn", "tak terbatas")
        )
    ),

    Exercise(
        id = "u137_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekeliling, sekitar",
        sentenceWithBlank = "四周 (________)",
        targetHanzi = "四周",
        targetPinyin = "sìzhōu",
        correctAnswer = "sizhou",
        keyboardKeys = listOf("s", "i", "z", "h", "o", "u", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "四周"
    ),

    Exercise(
        id = "u137_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana",
        sentenceWithBlank = "四处 (________)",
        targetHanzi = "四处",
        targetPinyin = "sìchù",
        correctAnswer = "sichu",
        keyboardKeys = listOf("s", "i", "c", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "四处"
    ),

    Exercise(
        id = "u137_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "四周 很 安静。",
        targetPinyin = "Sìzhōu hěn ānjìng.",
        targetTranslation = "Sekeliling sangat tenang.",
        correctAnswer = "Sekeliling sangat tenang.",
        audioToSpeak = "四周很安静。",
        options = listOf(
            "Sekeliling sangat tenang.",
            "Saya suka makan es krim.",
            "Cuaca sudah dingin, jangan sampai masuk angin.",
            "Setelah suhu naik di musim panas, enak makan es krim."
        )
    ),

    Exercise(
        id = "u137_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大海 无限 大。",
        targetPinyin = "Dàhǎi wúxiàn dà.",
        targetTranslation = "Lautan luas tak terbatas.",
        correctAnswer = "Lautan luas tak terbatas.",
        illustrationRes = 0,
        audioToSpeak = "大海无限大。",
        options = listOf(
            "Lautan luas tak terbatas.",
            "Di sekeliling sekolah ditanam banyak pohon.",
            "Silakan menunggu di sini.",
            "Bagaimana cuaca besok?"
        )
    ),

    Exercise(
        id = "u137_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekeliling sangat tenang.",
        targetHanzi = "四周 很 安静。",
        targetPinyin = "Sìzhōu hěn ānjìng.",
        wordChips = listOf("安静。:ānjìng.", "很:hěn", "四周:Sìzhōu"),
        correctAnswer = "四周,很,安静。",
        illustrationRes = 0,
        audioToSpeak = "四周很安静。"
    ),

    Exercise(
        id = "u137_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lautan luas tak terbatas.",
        targetHanzi = "大海 无限 大。",
        targetPinyin = "Dàhǎi wúxiàn dà.",
        wordChips = listOf("大海:Dàhǎi", "无限:wúxiàn", "大。:dà."),
        correctAnswer = "大海,无限,大。",
        audioToSpeak = "大海无限大。"
    )
)

val bab137Stage4Part2Exercises = listOf(
    Exercise(
        id = "u137_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四处",
        targetPinyin = "sìchù",
        targetTranslation = "di mana-mana",
        correctAnswer = "di mana-mana",
        audioToSpeak = "四处",
        pictureOptions = listOf(
            PictureOption("u137_s4_p2_opt1_1", "di mana-mana", "", R.drawable.art_log_question, true),
            PictureOption("u137_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u137_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u137_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无限",
        targetPinyin = "wúxiàn",
        targetTranslation = "tak terbatas",
        correctAnswer = "tak terbatas",
        audioToSpeak = "无限",
        pictureOptions = listOf(
            PictureOption("u137_s4_p2_opt2_2", "tas", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u137_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u137_s4_p2_opt2_1", "tak terbatas", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u137_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四周",
        targetPinyin = "sìzhōu",
        targetTranslation = "sekeliling, sekitar",
        correctAnswer = "sekeliling, sekitar",
        audioToSpeak = "四周",
        pictureOptions = listOf(
            PictureOption("u137_s4_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s4_p2_q3_pc1_opt2", "sekeliling, sekitar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u137_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u137_s4_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u137_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s4_p2_m3_1", "四周", "sìzhōu", "sekeliling, sekitar"),
            MatchPairItem("u137_s4_p2_m3_2", "四处", "sìchù", "di mana-mana"),
            MatchPairItem("u137_s4_p2_m3_3", "无限", "wúxiàn", "tak terbatas")
        )
    ),

    Exercise(
        id = "u137_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana",
        sentenceWithBlank = "四处 (________)",
        targetHanzi = "四处",
        targetPinyin = "sìchù",
        correctAnswer = "sichu",
        keyboardKeys = listOf("s", "i", "c", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "四处"
    ),

    Exercise(
        id = "u137_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak terbatas",
        sentenceWithBlank = "无限 (________)",
        targetHanzi = "无限",
        targetPinyin = "wúxiàn",
        correctAnswer = "wuxian",
        keyboardKeys = listOf("w", "u", "x", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "无限"
    ),

    Exercise(
        id = "u137_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小猫 在 家里 四处 乱 跑。",
        targetPinyin = "Xiǎomāo zài jiālǐ sìchù luàn pǎo.",
        targetTranslation = "Kucing kecil berlari ke mana-mana di rumah.",
        correctAnswer = "Kucing kecil berlari ke mana-mana di rumah.",
        audioToSpeak = "小猫在家里四处乱跑。",
        options = listOf(
            "Kucing kecil berlari ke mana-mana di rumah.",
            "Cuaca sudah dingin, jangan sampai masuk angin.",
            "Setelah suhu naik di musim panas, enak makan es krim.",
            "Sekeliling sangat tenang."
        )
    ),

    Exercise(
        id = "u137_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 四周 种 了 很多 树。",
        targetPinyin = "Xuéxiào sìzhōu zhòng le hěnduō shù.",
        targetTranslation = "Di sekeliling sekolah ditanam banyak pohon.",
        correctAnswer = "Di sekeliling sekolah ditanam banyak pohon.",
        illustrationRes = 0,
        audioToSpeak = "学校四周种了很多树。",
        options = listOf(
            "Di sekeliling sekolah ditanam banyak pohon.",
            "Silakan menunggu di sini.",
            "Bagaimana cuaca besok?",
            "Pekerjaan kuartal ini sangat sibuk."
        )
    ),

    Exercise(
        id = "u137_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kucing kecil berlari ke mana-mana di rumah.",
        targetHanzi = "小猫 在 家里 四处 乱 跑。",
        targetPinyin = "Xiǎomāo zài jiālǐ sìchù luàn pǎo.",
        wordChips = listOf("小猫:Xiǎomāo", "在:zài", "家里:jiālǐ", "四处:sìchù", "跑。:pǎo.", "乱:luàn"),
        correctAnswer = "小猫,在,家里,四处,乱,跑。",
        illustrationRes = 0,
        audioToSpeak = "小猫在家里四处乱跑。"
    ),

    Exercise(
        id = "u137_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sekeliling sekolah ditanam banyak pohon.",
        targetHanzi = "学校 四周 种 了 很多 树。",
        targetPinyin = "Xuéxiào sìzhōu zhòng le hěnduō shù.",
        wordChips = listOf("四周:sìzhōu", "很多:hěnduō", "学校:Xuéxiào", "了:le", "树。:shù.", "种:zhòng"),
        correctAnswer = "学校,四周,种,了,很多,树。",
        audioToSpeak = "学校四周种了很多树。"
    )
)
