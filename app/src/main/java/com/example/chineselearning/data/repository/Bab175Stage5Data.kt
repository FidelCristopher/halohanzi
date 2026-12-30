package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage5Part1Exercises = listOf(
    Exercise(
        id = "u175_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天汇率是多少？",
        targetPinyin = "Jīntiān huìlǜ shì duōshao?",
        targetTranslation = "Berapa kurs mata uang hari ini?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("汇率:huìlǜ", "是:shì", "多少？:duōshao?", "今天:Jīntiān"),
        correctAnswer = "今天,汇率,是,多少？",
        audioToSpeak = "今天汇率是多少？"
    ),
    Exercise(
        id = "u175_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹被大学录取了。",
        targetPinyin = "Mèimei bèi dàxué lùqǔle.",
        targetTranslation = "Adik perempuan sudah diterima di universitas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("妹妹:Mèimei", "大学:dàxué", "被:bèi", "录取了。:lùqǔle."),
        correctAnswer = "妹妹,被,大学,录取了。",
        audioToSpeak = "妹妹被大学录取了。"
    ),
    Exercise(
        id = "u175_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天汇率是多少？",
        targetPinyin = "Jīntiān huìlǜ shì duōshao?",
        targetTranslation = "Berapa kurs mata uang hari ini?",
        sentenceWithBlank = "____ 汇率 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "多少？:duōshao?", "汇率:huìlǜ", "是:shì"),
        correctAnswer = "今天,多少？",
        audioToSpeak = "今天汇率是多少？"
    ),
    Exercise(
        id = "u175_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹被大学录取了。",
        targetPinyin = "Mèimei bèi dàxué lùqǔle.",
        targetTranslation = "Adik perempuan sudah diterima di universitas.",
        sentenceWithBlank = "____ 被 大学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "录取了。:lùqǔle.", "大学:dàxué", "被:bèi"),
        correctAnswer = "妹妹,录取了。",
        audioToSpeak = "妹妹被大学录取了。"
    ),
    Exercise(
        id = "u175_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汇率",
        targetPinyin = "huìlǜ",
        targetTranslation = "Kurs mata uang",
        correctAnswer = "Kurs mata uang",
        audioToSpeak = "汇率",
        pictureOptions = listOf(
            PictureOption("u175_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u175_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u175_s5_p1_opt1_1", "Kurs mata uang", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u175_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录取",
        targetPinyin = "lùqǔ",
        targetTranslation = "Diterima",
        correctAnswer = "Diterima",
        audioToSpeak = "录取",
        pictureOptions = listOf(
            PictureOption("u175_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u175_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u175_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u175_s5_p1_opt2_1", "Diterima", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u175_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s5_p1_m3_1", "汇率", "huìlǜ", "Kurs mata uang"),
            MatchPairItem("u175_s5_p1_m3_2", "录取", "lùqǔ", "Diterima")
        )
    ),

    Exercise(
        id = "u175_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kurs mata uang",
        sentenceWithBlank = "汇率 (________)",
        targetHanzi = "汇率",
        targetPinyin = "huìlǜ",
        correctAnswer = "huilu",
        keyboardKeys = listOf("h", "u", "i", "l", "a", "e", "o", "n", "g", "s", "t", "m"),
        audioToSpeak = "汇率"
    ),

    Exercise(
        id = "u175_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Diterima",
        sentenceWithBlank = "录取 (________)",
        targetHanzi = "录取",
        targetPinyin = "lùqǔ",
        correctAnswer = "luqu",
        keyboardKeys = listOf("l", "u", "q", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "录取"
    ),

    Exercise(
        id = "u175_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 汇率 是 多少？",
        targetPinyin = "Jīntiān huìlǜ shì duōshao?",
        targetTranslation = "Berapa kurs mata uang hari ini?",
        correctAnswer = "Berapa kurs mata uang hari ini?",
        audioToSpeak = "今天汇率是多少？",
        options = listOf(
            "Berapa kurs mata uang hari ini?",
            "Setelah bertemu mereka saling bertukar kartu nama.",
            "Tampilan luar ponsel ini sangat cantik.",
            "Nama perusahaannya sangat enak didengar."
        )
    ),

    Exercise(
        id = "u175_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妹妹 被 大学 录取了。",
        targetPinyin = "Mèimei bèi dàxué lùqǔle.",
        targetTranslation = "Adik perempuan sudah diterima di universitas.",
        correctAnswer = "Adik perempuan sudah diterima di universitas.",
        illustrationRes = 0,
        audioToSpeak = "妹妹被大学录取了。",
        options = listOf(
            "Adik perempuan sudah diterima di universitas.",
            "Sebelum ke luar negeri saya mengecek kurs mata uang.",
            "Kakak rajin belajar, akhirnya diterima.",
            "Di luar sepertinya sudah hujan."
        )
    ),

    Exercise(
        id = "u175_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berapa kurs mata uang hari ini?",
        targetHanzi = "今天 汇率 是 多少？",
        targetPinyin = "Jīntiān huìlǜ shì duōshao?",
        wordChips = listOf("汇率:huìlǜ", "是:shì", "多少？:duōshao?", "今天:Jīntiān"),
        correctAnswer = "今天,汇率,是,多少？",
        illustrationRes = 0,
        audioToSpeak = "今天汇率是多少？"
    ),

    Exercise(
        id = "u175_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan sudah diterima di universitas.",
        targetHanzi = "妹妹 被 大学 录取了。",
        targetPinyin = "Mèimei bèi dàxué lùqǔle.",
        wordChips = listOf("妹妹:Mèimei", "大学:dàxué", "被:bèi", "录取了。:lùqǔle."),
        correctAnswer = "妹妹,被,大学,录取了。",
        audioToSpeak = "妹妹被大学录取了。"
    )
)

val bab175Stage5Part2Exercises = listOf(
    Exercise(
        id = "u175_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录取",
        targetPinyin = "lùqǔ",
        targetTranslation = "Diterima",
        correctAnswer = "Diterima",
        audioToSpeak = "录取",
        pictureOptions = listOf(
            PictureOption("u175_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u175_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u175_s5_p2_opt1_1", "Diterima", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u175_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汇率",
        targetPinyin = "huìlǜ",
        targetTranslation = "Kurs mata uang",
        correctAnswer = "Kurs mata uang",
        audioToSpeak = "汇率",
        pictureOptions = listOf(
            PictureOption("u175_s5_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u175_s5_p2_q2_pc1_opt2", "Kurs mata uang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u175_s5_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s5_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u175_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s5_p2_m2_1", "汇率", "huìlǜ", "Kurs mata uang"),
            MatchPairItem("u175_s5_p2_m2_2", "录取", "lùqǔ", "Diterima")
        )
    ),

    Exercise(
        id = "u175_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Diterima",
        sentenceWithBlank = "录取 (________)",
        targetHanzi = "录取",
        targetPinyin = "lùqǔ",
        correctAnswer = "luqu",
        keyboardKeys = listOf("l", "u", "q", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "录取"
    ),

    Exercise(
        id = "u175_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国 以前 我 查 了 汇率。",
        targetPinyin = "Chūguó yǐqián wǒ chá le huìlǜ.",
        targetTranslation = "Sebelum ke luar negeri saya mengecek kurs mata uang.",
        correctAnswer = "Sebelum ke luar negeri saya mengecek kurs mata uang.",
        audioToSpeak = "出国以前我查了汇率。",
        options = listOf(
            "Sebelum ke luar negeri saya mengecek kurs mata uang.",
            "Tampilan luar ponsel ini sangat cantik.",
            "Nama perusahaannya sangat enak didengar.",
            "Bagian luar rumah baru saja dicat baru."
        )
    ),

    Exercise(
        id = "u175_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 努力 学习， 终于 被 录取了。",
        targetPinyin = "Gēge nǔlì xuéxí, zhōngyú bèi lùqǔle.",
        targetTranslation = "Kakak rajin belajar, akhirnya diterima.",
        correctAnswer = "Kakak rajin belajar, akhirnya diterima.",
        illustrationRes = 0,
        audioToSpeak = "哥哥努力学习，终于被录取了。",
        options = listOf(
            "Kakak rajin belajar, akhirnya diterima.",
            "Sebelum ke luar negeri saya mengecek kurs mata uang.",
            "Di luar sepertinya sudah hujan.",
            "Jangan mengabaikan masalah kesehatan."
        )
    ),

    Exercise(
        id = "u175_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ke luar negeri saya mengecek kurs mata uang.",
        targetHanzi = "出国 以前 我 查 了 汇率。",
        targetPinyin = "Chūguó yǐqián wǒ chá le huìlǜ.",
        wordChips = listOf("我:wǒ", "以前:yǐqián", "查:chá", "汇率。:huìlǜ.", "出国:Chūguó", "了:le"),
        correctAnswer = "出国,以前,我,查,了,汇率。",
        illustrationRes = 0,
        audioToSpeak = "出国以前我查了汇率。"
    ),

    Exercise(
        id = "u175_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak rajin belajar, akhirnya diterima.",
        targetHanzi = "哥哥 努力 学习， 终于 被 录取了。",
        targetPinyin = "Gēge nǔlì xuéxí, zhōngyú bèi lùqǔle.",
        wordChips = listOf("录取了。:lùqǔle.", "哥哥:Gēge", "学习，:xuéxí,", "被:bèi", "努力:nǔlì", "终于:zhōngyú"),
        correctAnswer = "哥哥,努力,学习，,终于,被,录取了。",
        audioToSpeak = "哥哥努力学习，终于被录取了。"
    )
)
