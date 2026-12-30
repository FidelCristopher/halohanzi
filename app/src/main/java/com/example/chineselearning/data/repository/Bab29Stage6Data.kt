package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 29 - Stage 6: Arti & Permisi / Maaf
 * Kosakata: 意思 (yìsi), 不好意思 (bùhǎoyìsi)
 */

val bab29Stage6Part1Exercises = listOf(
    Exercise(
        id = "u29_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个词是什么意思",
        targetPinyin = "Zhège cí shì shénme yìsi",
        targetTranslation = "Kata ini artinya apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "什么:shénme", "是:shì", "意思:yìsi", "词:cí"),
        correctAnswer = "这个,词,是,什么,意思",
        audioToSpeak = "这个词是什么意思。"
    ),
    Exercise(
        id = "u29_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不好意思让您久等了",
        targetPinyin = "Bùhǎoyìsi ràng nín jiǔděng le",
        targetTranslation = "Maaf membuat Anda menunggu lama.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("久等:jiǔděng", "了:le", "让:ràng", "不好意思:Bùhǎoyìsi", "您:nín"),
        correctAnswer = "不好意思,让,您,久等,了",
        audioToSpeak = "不好意思让您久等了。"
    ),
    Exercise(
        id = "u29_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个词是什么意思",
        targetPinyin = "Zhège cí shì shénme yìsi",
        targetTranslation = "Kata ini artinya apa?",
        sentenceWithBlank = "____ 词 是 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "意思:yìsi", "什么:shénme", "是:shì"),
        correctAnswer = "这个,意思",
        audioToSpeak = "这个词是什么意思。"
    ),
    Exercise(
        id = "u29_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不好意思让您久等了",
        targetPinyin = "Bùhǎoyìsi ràng nín jiǔděng le",
        targetTranslation = "Maaf membuat Anda menunggu lama.",
        sentenceWithBlank = "____ 让 您 久等 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不好意思:Bùhǎoyìsi", "了:le", "久等:jiǔděng", "让:ràng"),
        correctAnswer = "不好意思,了",
        audioToSpeak = "不好意思让您久等了。"
    ),
    Exercise(
        id = "u29_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意思",
        targetPinyin = "yìsi",
        targetTranslation = "arti / makna",
        correctAnswer = "arti / makna",
        audioToSpeak = "意思",
        pictureOptions = listOf(
            PictureOption("u29_s6_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u29_s6_p1_p1_1", "arti / makna", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s6_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u29_s6_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u29_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不好意思",
        targetPinyin = "bùhǎoyìsi",
        targetTranslation = "maaf / permisi / sungkan",
        correctAnswer = "maaf / permisi / sungkan",
        audioToSpeak = "不好意思",
        pictureOptions = listOf(
            PictureOption("u29_s6_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u29_s6_p1_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u29_s6_p1_p2_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u29_s6_p1_p2_1", "maaf / permisi / sungkan", "", R.drawable.art_expr_oops_sorry, true)
        )
    ),
    Exercise(
        id = "u29_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s6_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u29_s6_p1_q3_pc1_opt4", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s6_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u29_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u29_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s6_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u29_s6_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u29_s6_p1_q3_pc2_opt3", "maka / jadi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u29_s6_p1_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u29_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s6_p1_q3_1", "意思", "yìsi", "arti / makna"),
            MatchPairItem("u29_s6_p1_q3_2", "不好意思", "bùhǎoyìsi", "maaf / permisi / sungkan"),
            MatchPairItem("u29_s6_p1_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s6_p1_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arti / makna",
        sentenceWithBlank = "意思 (________)",
        targetHanzi = "意思",
        targetPinyin = "yìsi",
        correctAnswer = "yisi",
        keyboardKeys = listOf("y", "i", "s", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "意思"
    ),
    Exercise(
        id = "u29_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maaf / permisi / sungkan",
        sentenceWithBlank = "不好意思 (________)",
        targetHanzi = "不好意思",
        targetPinyin = "bùhǎoyìsi",
        correctAnswer = "buhaoyisi",
        keyboardKeys = listOf("b", "u", "h", "a", "o", "y", "i", "s", "e", "d", "g", "j"),
        audioToSpeak = "不好意思"
    ),
    Exercise(
        id = "u29_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 词 是 什么 意思",
        targetPinyin = "Zhège cí shì shénme yìsi",
        targetTranslation = "Kata ini artinya apa?",
        options = listOf(
            "Kata ini artinya apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kata ini artinya apa?",
        audioToSpeak = "这个词是什么意思。"
    ),
    Exercise(
        id = "u29_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不好意思 让 您 久等 了",
        targetPinyin = "Bùhǎoyìsi ràng nín jiǔděng le",
        targetTranslation = "Maaf membuat Anda menunggu lama.",
        options = listOf(
            "Maaf membuat Anda menunggu lama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Maaf membuat Anda menunggu lama.",
        audioToSpeak = "不好意思让您久等了。"
    ),
    Exercise(
        id = "u29_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 词 是 什么 意思",
        targetPinyin = "Zhège cí shì shénme yìsi",
        targetTranslation = "Kata ini artinya apa?",
        sentenceWithBlank = "Kata ini ________nya apa?",
        options = listOf("karena", "arti", "mengapa", "maka"),
        correctAnswer = "arti",
        audioToSpeak = "这个词是什么意思。"
    ),
    Exercise(
        id = "u29_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kata ini artinya apa?",
        targetHanzi = "这个 词 是 什么 意思",
        targetPinyin = "Zhège cí shì shénme yìsi",
        wordChips = listOf("这个:Zhège", "什么:shénme", "是:shì", "意思:yìsi", "词:cí"),
        correctAnswer = "这个,词,是,什么,意思",
        illustrationRes = 0,
        audioToSpeak = "这个词是什么意思。"
    ),
    Exercise(
        id = "u29_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Maaf membuat Anda menunggu lama.",
        targetHanzi = "不好意思 让 您 久等 了",
        targetPinyin = "Bùhǎoyìsi ràng nín jiǔděng le",
        wordChips = listOf("久等:jiǔděng", "了:le", "让:ràng", "不好意思:Bùhǎoyìsi", "您:nín"),
        correctAnswer = "不好意思,让,您,久等,了",
        audioToSpeak = "不好意思让您久等了。"
    )
)

val bab29Stage6Part2Exercises = listOf(
    Exercise(
        id = "u29_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意思",
        targetPinyin = "yìsi",
        targetTranslation = "arti / makna",
        correctAnswer = "arti / makna",
        audioToSpeak = "意思",
        pictureOptions = listOf(
            PictureOption("u29_s6_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u29_s6_p2_p1_1", "arti / makna", "", R.drawable.art_work_clipboard, true),
            PictureOption("u29_s6_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u29_s6_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u29_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不好意思",
        targetPinyin = "bùhǎoyìsi",
        targetTranslation = "maaf / permisi / sungkan",
        correctAnswer = "maaf / permisi / sungkan",
        audioToSpeak = "不好意思",
        pictureOptions = listOf(
            PictureOption("u29_s6_p2_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u29_s6_p2_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u29_s6_p2_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u29_s6_p2_p2_1", "maaf / permisi / sungkan", "", R.drawable.art_expr_oops_sorry, true)
        )
    ),
    Exercise(
        id = "u29_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s6_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u29_s6_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u29_s6_p2_q3_pc1_opt4", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s6_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u29_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s6_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u29_s6_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u29_s6_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u29_s6_p2_q3_pc2_opt4", "maka / jadi", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u29_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s6_p2_q3_1", "意思", "yìsi", "arti / makna"),
            MatchPairItem("u29_s6_p2_q3_2", "不好意思", "bùhǎoyìsi", "maaf / permisi / sungkan"),
            MatchPairItem("u29_s6_p2_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s6_p2_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arti / makna",
        sentenceWithBlank = "意思 (________)",
        targetHanzi = "意思",
        targetPinyin = "yìsi",
        correctAnswer = "yisi",
        keyboardKeys = listOf("y", "i", "s", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "意思"
    ),
    Exercise(
        id = "u29_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maaf / permisi / sungkan",
        sentenceWithBlank = "不好意思 (________)",
        targetHanzi = "不好意思",
        targetPinyin = "bùhǎoyìsi",
        correctAnswer = "buhaoyisi",
        keyboardKeys = listOf("b", "u", "h", "a", "o", "y", "i", "s", "e", "d", "g", "j"),
        audioToSpeak = "不好意思"
    ),
    Exercise(
        id = "u29_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 这句 中文 谚语是 什么 意思",
        targetPinyin = "Qǐngwèn zhèjù Zhōngwén yànyǔshì shénme yìsi",
        targetTranslation = "Permisi, pepatah Mandarin ini apa artinya?",
        options = listOf(
            "Permisi, pepatah Mandarin ini apa artinya?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, pepatah Mandarin ini apa artinya?",
        audioToSpeak = "请问这句中文谚语是什么意思。"
    ),
    Exercise(
        id = "u29_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不好意思 借过 一下 我要 下车 了",
        targetPinyin = "Bùhǎoyìsi jièguò yíxià wǒyào xiàchē le",
        targetTranslation = "Permisi numpang lewat sebentar, saya mau turun.",
        options = listOf(
            "Permisi numpang lewat sebentar, saya mau turun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi numpang lewat sebentar, saya mau turun.",
        audioToSpeak = "不好意思借过一下我要下车了。"
    ),
    Exercise(
        id = "u29_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问 这句 中文 谚语是 什么 意思",
        targetPinyin = "Qǐngwèn zhèjù Zhōngwén yànyǔshì shénme yìsi",
        targetTranslation = "Permisi, pepatah Mandarin ini apa artinya?",
        sentenceWithBlank = "Permisi, pepatah Mandarin ini apa ________nya?",
        options = listOf("karena", "maka", "mengapa", "arti"),
        correctAnswer = "arti",
        audioToSpeak = "请问这句中文谚语是什么意思。"
    ),
    Exercise(
        id = "u29_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, pepatah Mandarin ini apa artinya?",
        targetHanzi = "请问 这句 中文 谚语是 什么 意思",
        targetPinyin = "Qǐngwèn zhèjù Zhōngwén yànyǔshì shénme yìsi",
        wordChips = listOf("中文:Zhōngwén", "什么:shénme", "这句:zhèjù", "谚语是:yànyǔshì", "请问:Qǐngwèn", "意思:yìsi"),
        correctAnswer = "请问,这句,中文,谚语是,什么,意思",
        illustrationRes = 0,
        audioToSpeak = "请问这句中文谚语是什么意思。"
    ),
    Exercise(
        id = "u29_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi numpang lewat sebentar, saya mau turun.",
        targetHanzi = "不好意思 借过 一下 我要 下车 了",
        targetPinyin = "Bùhǎoyìsi jièguò yíxià wǒyào xiàchē le",
        wordChips = listOf("我要:wǒyào", "一下:yíxià", "不好意思:Bùhǎoyìsi", "借过:jièguò", "了:le", "下车:xiàchē"),
        correctAnswer = "不好意思,借过,一下,我要,下车,了",
        audioToSpeak = "不好意思借过一下我要下车了。"
    )
)
