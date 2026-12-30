package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 44 - Stage 5: Berencana, Beras & Semangka
 * Kosakata: 打算 (dǎsuàn), 米 (mǐ), 西瓜 (xīguā)
 */

val bab44Stage5Part1Exercises = listOf(
    Exercise(
        id = "u44_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末你打算去哪儿玩",
        targetPinyin = "Zhōumònǐ dǎsuàn qù nǎr wán",
        targetTranslation = "Akhir pekan kamu berencana jalan-jalan ke mana?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "玩:wán", "哪儿:nǎr", "打算:dǎsuàn", "周末你:Zhōumònǐ"),
        correctAnswer = "周末你,打算,去,哪儿,玩",
        audioToSpeak = "周末你打算去哪儿玩。"
    ),
    Exercise(
        id = "u44_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天吃冰西瓜真解渴",
        targetPinyin = "Xiàtiān chībīng xīguā zhēn jiěkě",
        targetTranslation = "Musim panas makan semangka dingin sungguh melepas dahaga.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃冰:chībīng", "夏天:Xiàtiān", "西瓜:xīguā", "解渴:jiěkě", "真:zhēn"),
        correctAnswer = "夏天,吃冰,西瓜,真,解渴",
        audioToSpeak = "夏天吃冰西瓜真解渴。"
    ),
    Exercise(
        id = "u44_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末你打算去哪儿玩",
        targetPinyin = "Zhōumònǐ dǎsuàn qù nǎr wán",
        targetTranslation = "Akhir pekan kamu berencana jalan-jalan ke mana?",
        sentenceWithBlank = "____ 打算 去 哪儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末你:Zhōumònǐ", "玩:wán", "去:qù", "哪儿:nǎr"),
        correctAnswer = "周末你,玩",
        audioToSpeak = "周末你打算去哪儿玩。"
    ),
    Exercise(
        id = "u44_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天吃冰西瓜真解渴",
        targetPinyin = "Xiàtiān chībīng xīguā zhēn jiěkě",
        targetTranslation = "Musim panas makan semangka dingin sungguh melepas dahaga.",
        sentenceWithBlank = "____ 吃冰 西瓜 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "解渴:jiěkě", "吃冰:chībīng", "西瓜:xīguā"),
        correctAnswer = "夏天,解渴",
        audioToSpeak = "夏天吃冰西瓜真解渴。"
    ),
    Exercise(
        id = "u44_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打算",
        targetPinyin = "dǎsuàn",
        targetTranslation = "berencana / niat",
        correctAnswer = "berencana / niat",
        audioToSpeak = "打算",
        pictureOptions = listOf(
            PictureOption("u44_s5_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u44_s5_p1_p1_1", "berencana / niat", "", R.drawable.art_edu_study, true),
            PictureOption("u44_s5_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u44_s5_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u44_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "米",
        targetPinyin = "mǐ",
        targetTranslation = "beras / nasi",
        correctAnswer = "beras / nasi",
        audioToSpeak = "米",
        pictureOptions = listOf(
            PictureOption("u44_s5_p1_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u44_s5_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u44_s5_p1_p2_1", "beras / nasi", "", R.drawable.art_food_rice, true),
            PictureOption("u44_s5_p1_p2_3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u44_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s5_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u44_s5_p1_q3_pc1_opt1", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s5_p1_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u44_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u44_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s5_p1_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u44_s5_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u44_s5_p1_q3_pc2_opt2", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s5_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u44_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p1_q3_1", "打算", "dǎsuàn", "berencana / niat"),
            MatchPairItem("u44_s5_p1_q3_2", "米", "mǐ", "beras / nasi"),
            MatchPairItem("u44_s5_p1_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s5_p1_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berencana / niat",
        sentenceWithBlank = "打算 (________)",
        targetHanzi = "打算",
        targetPinyin = "dǎsuàn",
        correctAnswer = "dasuan",
        keyboardKeys = listOf("d", "a", "s", "u", "n", "e", "i", "o", "b", "g", "h", "j"),
        audioToSpeak = "打算"
    ),
    Exercise(
        id = "u44_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beras / nasi",
        sentenceWithBlank = "米 (________)",
        targetHanzi = "米",
        targetPinyin = "mǐ",
        correctAnswer = "mi",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "米"
    ),
    Exercise(
        id = "u44_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末你 打算 去 哪儿 玩",
        targetPinyin = "Zhōumònǐ dǎsuàn qù nǎr wán",
        targetTranslation = "Akhir pekan kamu berencana jalan-jalan ke mana?",
        options = listOf(
            "Akhir pekan kamu berencana jalan-jalan ke mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kamu berencana jalan-jalan ke mana?",
        audioToSpeak = "周末你打算去哪儿玩。"
    ),
    Exercise(
        id = "u44_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 吃冰 西瓜 真 解渴",
        targetPinyin = "Xiàtiān chībīng xīguā zhēn jiěkě",
        targetTranslation = "Musim panas makan semangka dingin sungguh melepas dahaga.",
        options = listOf(
            "Musim panas makan semangka dingin sungguh melepas dahaga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim panas makan semangka dingin sungguh melepas dahaga.",
        audioToSpeak = "夏天吃冰西瓜真解渴。"
    ),
    Exercise(
        id = "u44_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末你 打算 去 哪儿 玩",
        targetPinyin = "Zhōumònǐ dǎsuàn qù nǎr wán",
        targetTranslation = "Akhir pekan kamu berencana jalan-jalan ke mana?",
        sentenceWithBlank = "Akhir pekan kamu ________ jalan-jalan ke mana?",
        options = listOf("bank", "berencana", "kartu kredit", "kartu bank"),
        correctAnswer = "berencana",
        audioToSpeak = "周末你打算去哪儿玩。"
    ),
    Exercise(
        id = "u44_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kamu berencana jalan-jalan ke mana?",
        targetHanzi = "周末你 打算 去 哪儿 玩",
        targetPinyin = "Zhōumònǐ dǎsuàn qù nǎr wán",
        wordChips = listOf("去:qù", "玩:wán", "哪儿:nǎr", "打算:dǎsuàn", "周末你:Zhōumònǐ"),
        correctAnswer = "周末你,打算,去,哪儿,玩",
        illustrationRes = 0,
        audioToSpeak = "周末你打算去哪儿玩。"
    ),
    Exercise(
        id = "u44_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim panas makan semangka dingin sungguh melepas dahaga.",
        targetHanzi = "夏天 吃冰 西瓜 真 解渴",
        targetPinyin = "Xiàtiān chībīng xīguā zhēn jiěkě",
        wordChips = listOf("吃冰:chībīng", "夏天:Xiàtiān", "西瓜:xīguā", "解渴:jiěkě", "真:zhēn"),
        correctAnswer = "夏天,吃冰,西瓜,真,解渴",
        audioToSpeak = "夏天吃冰西瓜真解渴。"
    )
)

val bab44Stage5Part2Exercises = listOf(
    Exercise(
        id = "u44_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "米",
        targetPinyin = "mǐ",
        targetTranslation = "beras / nasi",
        correctAnswer = "beras / nasi",
        audioToSpeak = "米",
        pictureOptions = listOf(
            PictureOption("u44_s5_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u44_s5_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u44_s5_p2_p1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u44_s5_p2_p1_1", "beras / nasi", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u44_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西瓜",
        targetPinyin = "xīguā",
        targetTranslation = "semangka",
        correctAnswer = "semangka",
        audioToSpeak = "西瓜",
        pictureOptions = listOf(
            PictureOption("u44_s5_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u44_s5_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u44_s5_p2_p2_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u44_s5_p2_p2_1", "semangka", "", R.drawable.art_food_tomato, true)
        )
    ),
    Exercise(
        id = "u44_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s5_p2_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u44_s5_p2_q3_pc1_opt4", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s5_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u44_s5_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u44_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s5_p2_q3_pc2_opt2", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s5_p2_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u44_s5_p2_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u44_s5_p2_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u44_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p2_q3_1", "米", "mǐ", "beras / nasi"),
            MatchPairItem("u44_s5_p2_q3_2", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u44_s5_p2_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s5_p2_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beras / nasi",
        sentenceWithBlank = "米 (________)",
        targetHanzi = "米",
        targetPinyin = "mǐ",
        correctAnswer = "mi",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "米"
    ),
    Exercise(
        id = "u44_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semangka",
        sentenceWithBlank = "西瓜 (________)",
        targetHanzi = "西瓜",
        targetPinyin = "xīguā",
        correctAnswer = "xigua",
        keyboardKeys = listOf("x", "i", "g", "u", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "西瓜"
    ),
    Exercise(
        id = "u44_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我打算 下班后 顺路去 市场买袋 新米和半个 西瓜",
        targetPinyin = "Wǒdǎsuàn xiàbānhòu shùnlùqù shìchǎngmǎidài xīnmǐhébàngè xīguā",
        targetTranslation = "Saya berencana sepulang kerja mampir pasar beli sekarung beras baru dan setengah semangka.",
        options = listOf(
            "Saya berencana sepulang kerja mampir pasar beli sekarung beras baru dan setengah semangka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya berencana sepulang kerja mampir pasar beli sekarung beras baru dan setengah semangka.",
        audioToSpeak = "我打算下班后顺路去市场买袋新米和半个西瓜。"
    ),
    Exercise(
        id = "u44_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这批刚 上市的 东北 大米煮 出来的饭 格外香甜",
        targetPinyin = "Zhèpīgāng shàngshìde dōngběi dàmǐzhǔ chūláidefàn géwàixiāngtián",
        targetTranslation = "Beras timur laut yang baru panen ini nasinya sangat pulen dan wangi.",
        options = listOf(
            "Beras timur laut yang baru panen ini nasinya sangat pulen dan wangi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beras timur laut yang baru panen ini nasinya sangat pulen dan wangi.",
        audioToSpeak = "这批刚上市的东北大米煮出来的饭格外香甜。"
    ),
    Exercise(
        id = "u44_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我打算 下班后 顺路去 市场买袋 新米和半个 西瓜",
        targetPinyin = "Wǒdǎsuàn xiàbānhòu shùnlùqù shìchǎngmǎidài xīnmǐhébàngè xīguā",
        targetTranslation = "Saya berencana sepulang kerja mampir pasar beli sekarung beras baru dan setengah semangka.",
        sentenceWithBlank = "Saya berencana sepulang kerja mampir pasar beli sekarung ________ baru dan setengah semangka.",
        options = listOf("kartu kredit", "kartu bank", "bank", "beras"),
        correctAnswer = "beras",
        audioToSpeak = "我打算下班后顺路去市场买袋新米和半个西瓜。"
    ),
    Exercise(
        id = "u44_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya berencana sepulang kerja mampir pasar beli sekarung beras baru dan setengah semangka.",
        targetHanzi = "我打算 下班后 顺路去 市场买袋 新米和半个 西瓜",
        targetPinyin = "Wǒdǎsuàn xiàbānhòu shùnlùqù shìchǎngmǎidài xīnmǐhébàngè xīguā",
        wordChips = listOf("西瓜:xīguā", "我打算:Wǒdǎsuàn", "顺路去:shùnlùqù", "市场买袋:shìchǎngmǎidài", "新米和半个:xīnmǐhébàngè", "下班后:xiàbānhòu"),
        correctAnswer = "我打算,下班后,顺路去,市场买袋,新米和半个,西瓜",
        illustrationRes = 0,
        audioToSpeak = "我打算下班后顺路去市场买袋新米和半个西瓜。"
    ),
    Exercise(
        id = "u44_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Beras timur laut yang baru panen ini nasinya sangat pulen dan wangi.",
        targetHanzi = "这批刚 上市的 东北 大米煮 出来的饭 格外香甜",
        targetPinyin = "Zhèpīgāng shàngshìde dōngběi dàmǐzhǔ chūláidefàn géwàixiāngtián",
        wordChips = listOf("这批刚:Zhèpīgāng", "上市的:shàngshìde", "格外香甜:géwàixiāngtián", "东北:dōngběi", "大米煮:dàmǐzhǔ", "出来的饭:chūláidefàn"),
        correctAnswer = "这批刚,上市的,东北,大米煮,出来的饭,格外香甜",
        audioToSpeak = "这批刚上市的东北大米煮出来的饭格外香甜。"
    )
)
