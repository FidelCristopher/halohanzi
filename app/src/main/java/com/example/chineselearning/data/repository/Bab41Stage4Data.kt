package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 41 - Stage 4: Kabarnya, Jelas & Memahami
 * Kosakata: 听说 (tīngshuō), 清楚 (qīngchu), 懂得 (dǒngde)
 */

val bab41Stage4Part1Exercises = listOf(
    Exercise(
        id = "u41_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听说你会说中文",
        targetPinyin = "Tīngshuō nǐ huì shuō Zhōngwén",
        targetTranslation = "Kabarnya kamu bisa berbicara bahasa Mandarin.",
        dialogueSpeakerText = "她发音非常标准清楚",
        dialogueSpeakerPinyin = "Tā fāyīn fēicháng biāozhǔn qīngchu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "中文:Zhōngwén", "听说:Tīngshuō", "说:shuō", "会:huì"),
        correctAnswer = "听说,你,会,说,中文",
        audioToSpeak = "听说你会说中文。"
    ),
    Exercise(
        id = "u41_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她发音非常标准清楚",
        targetPinyin = "Tā fāyīn fēicháng biāozhǔn qīngchu",
        targetTranslation = "Pelafalannya sangat standar dan jelas.",
        dialogueSpeakerText = "听说你会说中文",
        dialogueSpeakerPinyin = "Tīngshuō nǐ huì shuō Zhōngwén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "标准:biāozhǔn", "她:Tā", "发音:fāyīn", "清楚:qīngchu"),
        correctAnswer = "她,发音,非常,标准,清楚",
        audioToSpeak = "她发音非常标准清楚。"
    ),
    Exercise(
        id = "u41_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听说你会说中文",
        targetPinyin = "Tīngshuō nǐ huì shuō Zhōngwén",
        targetTranslation = "Kabarnya kamu bisa berbicara bahasa Mandarin.",
        sentenceWithBlank = "____ 你 会 说 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听说:Tīngshuō", "中文:Zhōngwén", "你:nǐ", "说:shuō"),
        correctAnswer = "听说,中文",
        audioToSpeak = "听说你会说中文。"
    ),
    Exercise(
        id = "u41_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她发音非常标准清楚",
        targetPinyin = "Tā fāyīn fēicháng biāozhǔn qīngchu",
        targetTranslation = "Pelafalannya sangat standar dan jelas.",
        sentenceWithBlank = "____ 发音 非常 标准 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "清楚:qīngchu", "非常:fēicháng", "标准:biāozhǔn"),
        correctAnswer = "她,清楚",
        audioToSpeak = "她发音非常标准清楚。"
    ),
    Exercise(
        id = "u41_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听说",
        targetPinyin = "tīngshuō",
        targetTranslation = "kabarnya / mendengar",
        correctAnswer = "kabarnya / mendengar",
        audioToSpeak = "听说",
        pictureOptions = listOf(
            PictureOption("u41_s4_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u41_s4_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u41_s4_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u41_s4_p1_p1_1", "kabarnya / mendengar", "", R.drawable.art_action_listen, true)
        )
    ),
    Exercise(
        id = "u41_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清楚",
        targetPinyin = "qīngchu",
        targetTranslation = "jelas / terang",
        correctAnswer = "jelas / terang",
        audioToSpeak = "清楚",
        pictureOptions = listOf(
            PictureOption("u41_s4_p1_p2_1", "jelas / terang", "", R.drawable.art_sun_morning, true),
            PictureOption("u41_s4_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u41_s4_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u41_s4_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u41_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u41_s4_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u41_s4_p1_q3_pc1_opt3", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s4_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u41_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s4_p1_q3_pc2_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u41_s4_p1_q3_pc2_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u41_s4_p1_q3_pc2_opt4", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s4_p1_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u41_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p1_q3_1", "听说", "tīngshuō", "kabarnya / mendengar"),
            MatchPairItem("u41_s4_p1_q3_2", "清楚", "qīngchu", "jelas / terang"),
            MatchPairItem("u41_s4_p1_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s4_p1_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabarnya / mendengar",
        sentenceWithBlank = "听说 (________)",
        targetHanzi = "听说",
        targetPinyin = "tīngshuō",
        correctAnswer = "tingshuo",
        keyboardKeys = listOf("t", "i", "n", "g", "s", "h", "u", "o", "a", "e", "b", "d"),
        audioToSpeak = "听说"
    ),
    Exercise(
        id = "u41_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas / terang",
        sentenceWithBlank = "清楚 (________)",
        targetHanzi = "清楚",
        targetPinyin = "qīngchu",
        correctAnswer = "qingchu",
        keyboardKeys = listOf("q", "i", "n", "g", "c", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "清楚"
    ),
    Exercise(
        id = "u41_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说 你 会 说 中文",
        targetPinyin = "Tīngshuō nǐ huì shuō Zhōngwén",
        targetTranslation = "Kabarnya kamu bisa berbicara bahasa Mandarin.",
        options = listOf(
            "Kabarnya kamu bisa berbicara bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kabarnya kamu bisa berbicara bahasa Mandarin.",
        audioToSpeak = "听说你会说中文。"
    ),
    Exercise(
        id = "u41_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 发音 非常 标准 清楚",
        targetPinyin = "Tā fāyīn fēicháng biāozhǔn qīngchu",
        targetTranslation = "Pelafalannya sangat standar dan jelas.",
        options = listOf(
            "Pelafalannya sangat standar dan jelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pelafalannya sangat standar dan jelas.",
        audioToSpeak = "她发音非常标准清楚。"
    ),
    Exercise(
        id = "u41_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听说 你 会 说 中文",
        targetPinyin = "Tīngshuō nǐ huì shuō Zhōngwén",
        targetTranslation = "Kabarnya kamu bisa berbicara bahasa Mandarin.",
        sentenceWithBlank = "________ kamu bisa berbicara bahasa Mandarin.",
        options = listOf("kalimat (satuan)", "kamus bahasa", "bahasa", "kabarnya"),
        correctAnswer = "kabarnya",
        audioToSpeak = "听说你会说中文。"
    ),
    Exercise(
        id = "u41_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kabarnya kamu bisa berbicara bahasa Mandarin.",
        targetHanzi = "听说 你 会 说 中文",
        targetPinyin = "Tīngshuō nǐ huì shuō Zhōngwén",
        wordChips = listOf("你:nǐ", "中文:Zhōngwén", "听说:Tīngshuō", "说:shuō", "会:huì"),
        correctAnswer = "听说,你,会,说,中文",
        illustrationRes = 0,
        audioToSpeak = "听说你会说中文。"
    ),
    Exercise(
        id = "u41_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pelafalannya sangat standar dan jelas.",
        targetHanzi = "她 发音 非常 标准 清楚",
        targetPinyin = "Tā fāyīn fēicháng biāozhǔn qīngchu",
        wordChips = listOf("非常:fēicháng", "标准:biāozhǔn", "她:Tā", "发音:fāyīn", "清楚:qīngchu"),
        correctAnswer = "她,发音,非常,标准,清楚",
        audioToSpeak = "她发音非常标准清楚。"
    )
)

val bab41Stage4Part2Exercises = listOf(
    Exercise(
        id = "u41_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清楚",
        targetPinyin = "qīngchu",
        targetTranslation = "jelas / terang",
        correctAnswer = "jelas / terang",
        audioToSpeak = "清楚",
        pictureOptions = listOf(
            PictureOption("u41_s4_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u41_s4_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u41_s4_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u41_s4_p2_p1_1", "jelas / terang", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u41_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "懂得",
        targetPinyin = "dǒngde",
        targetTranslation = "memahami makna",
        correctAnswer = "memahami makna",
        audioToSpeak = "懂得",
        pictureOptions = listOf(
            PictureOption("u41_s4_p2_p2_1", "memahami makna", "", R.drawable.art_edu_study, true),
            PictureOption("u41_s4_p2_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s4_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u41_s4_p2_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u41_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s4_p2_q3_pc1_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u41_s4_p2_q3_pc1_opt4", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s4_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u41_s4_p2_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u41_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s4_p2_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u41_s4_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u41_s4_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u41_s4_p2_q3_pc2_opt1", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p2_q3_1", "清楚", "qīngchu", "jelas / terang"),
            MatchPairItem("u41_s4_p2_q3_2", "懂得", "dǒngde", "memahami makna"),
            MatchPairItem("u41_s4_p2_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s4_p2_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas / terang",
        sentenceWithBlank = "清楚 (________)",
        targetHanzi = "清楚",
        targetPinyin = "qīngchu",
        correctAnswer = "qingchu",
        keyboardKeys = listOf("q", "i", "n", "g", "c", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "清楚"
    ),
    Exercise(
        id = "u41_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memahami makna",
        sentenceWithBlank = "懂得 (________)",
        targetHanzi = "懂得",
        targetPinyin = "dǒngde",
        correctAnswer = "dongde",
        keyboardKeys = listOf("d", "o", "n", "g", "e", "a", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "懂得"
    ),
    Exercise(
        id = "u41_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长大 后我才 真正懂得 父母 当年的 一片苦心",
        targetPinyin = "Zhǎngdà hòuwǒcái zhēnzhèngdǒngde fùmǔ dāngniánde yípiànkǔxīn",
        targetTranslation = "Setelah dewasa barulah saya benar-benar memahami ketulusan orang tua dulu.",
        options = listOf(
            "Setelah dewasa barulah saya benar-benar memahami ketulusan orang tua dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah dewasa barulah saya benar-benar memahami ketulusan orang tua dulu.",
        audioToSpeak = "长大后我才真正懂得父母当年的一片苦心。"
    ),
    Exercise(
        id = "u41_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果没听 清楚 没关系 可以请 对方再说 一遍",
        targetPinyin = "Rúguǒméitīng qīngchu méiguānxi kěyǐqǐng duìfāngzàishuō yíbiàn",
        targetTranslation = "Kalau kurang jelas mendengarnya tidak apa-apa, minta lawan bicara ulangi.",
        options = listOf(
            "Kalau kurang jelas mendengarnya tidak apa-apa, minta lawan bicara ulangi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau kurang jelas mendengarnya tidak apa-apa, minta lawan bicara ulangi.",
        audioToSpeak = "如果没听清楚没关系可以请对方再说一遍。"
    ),
    Exercise(
        id = "u41_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "长大 后我才 真正懂得 父母 当年的 一片苦心",
        targetPinyin = "Zhǎngdà hòuwǒcái zhēnzhèngdǒngde fùmǔ dāngniánde yípiànkǔxīn",
        targetTranslation = "Setelah dewasa barulah saya benar-benar memahami ketulusan orang tua dulu.",
        sentenceWithBlank = "Arti dari 「清楚」 adalah ________.",
        options = listOf("bahasa", "kamus bahasa", "kalimat (satuan)", "jelas"),
        correctAnswer = "jelas",
        audioToSpeak = "长大后我才真正懂得父母当年的一片苦心。"
    ),
    Exercise(
        id = "u41_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah dewasa barulah saya benar-benar memahami ketulusan orang tua dulu.",
        targetHanzi = "长大 后我才 真正懂得 父母 当年的 一片苦心",
        targetPinyin = "Zhǎngdà hòuwǒcái zhēnzhèngdǒngde fùmǔ dāngniánde yípiànkǔxīn",
        wordChips = listOf("长大:Zhǎngdà", "后我才:hòuwǒcái", "当年的:dāngniánde", "一片苦心:yípiànkǔxīn", "父母:fùmǔ", "真正懂得:zhēnzhèngdǒngde"),
        correctAnswer = "长大,后我才,真正懂得,父母,当年的,一片苦心",
        illustrationRes = 0,
        audioToSpeak = "长大后我才真正懂得父母当年的一片苦心。"
    ),
    Exercise(
        id = "u41_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalau kurang jelas mendengarnya tidak apa-apa, minta lawan bicara ulangi.",
        targetHanzi = "如果没听 清楚 没关系 可以请 对方再说 一遍",
        targetPinyin = "Rúguǒméitīng qīngchu méiguānxi kěyǐqǐng duìfāngzàishuō yíbiàn",
        wordChips = listOf("如果没听:Rúguǒméitīng", "对方再说:duìfāngzàishuō", "一遍:yíbiàn", "清楚:qīngchu", "可以请:kěyǐqǐng", "没关系:méiguānxi"),
        correctAnswer = "如果没听,清楚,没关系,可以请,对方再说,一遍",
        audioToSpeak = "如果没听清楚没关系可以请对方再说一遍。"
    )
)
