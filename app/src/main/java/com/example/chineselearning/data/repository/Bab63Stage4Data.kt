package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab63Stage4Part1Exercises = listOf(
    Exercise(
        id = "u63_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是有名的作家。",
        targetPinyin = "Tā shì yǒumíng de zuòjiā.",
        targetTranslation = "Dia adalah penulis terkenal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("作家。:zuòjiā.", "是:shì", "她:Tā", "的:de", "有名:yǒumíng"),
        correctAnswer = "她,是,有名,的,作家。",
        audioToSpeak = "她是有名的作家。"
    ),
    Exercise(
        id = "u63_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我是读者。",
        targetPinyin = "Wǒ shì dú zhě.",
        targetTranslation = "Saya adalah pembaca.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("者。:zhě.", "是:shì", "我:Wǒ", "读:dú"),
        correctAnswer = "我,是,读,者。",
        audioToSpeak = "我是读者。"
    ),
    Exercise(
        id = "u63_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是有名的作家。",
        targetPinyin = "Tā shì yǒumíng de zuòjiā.",
        targetTranslation = "Dia adalah penulis terkenal.",
        sentenceWithBlank = "____ 是 有名 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "作家。:zuòjiā.", "是:shì", "的:de"),
        correctAnswer = "她,作家。",
        audioToSpeak = "她是有名的作家。"
    ),
    Exercise(
        id = "u63_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我是读者。",
        targetPinyin = "Wǒ shì dú zhě.",
        targetTranslation = "Saya adalah pembaca.",
        sentenceWithBlank = "____ 是 读 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "者。:zhě.", "是:shì", "读:dú"),
        correctAnswer = "我,者。",
        audioToSpeak = "我是读者。"
    ),
    Exercise(
        id = "u63_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作家",
        targetPinyin = "zuòjiā",
        targetTranslation = "Sastrawan / penulis",
        correctAnswer = "Sastrawan / penulis",
        audioToSpeak = "作家",
        pictureOptions = listOf(
            PictureOption("u63_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u63_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u63_s4_p1_opt1_1", "Sastrawan / penulis", "", R.drawable.art_edu_author, true),
            PictureOption("u63_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u63_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作者",
        targetPinyin = "zuòzhě",
        targetTranslation = "Pengarang / penulis",
        correctAnswer = "Pengarang / penulis",
        audioToSpeak = "作者",
        pictureOptions = listOf(
            PictureOption("u63_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u63_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u63_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u63_s4_p1_opt2_1", "Pengarang / penulis", "", R.drawable.art_edu_author, true)
        )
    ),

    Exercise(
        id = "u63_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "者",
        targetPinyin = "zhě",
        targetTranslation = "Pelaku / orang yang",
        correctAnswer = "Pelaku / orang yang",
        audioToSpeak = "者",
        pictureOptions = listOf(
            PictureOption("u63_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u63_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u63_s4_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u63_s4_p1_q3_pc1_opt3", "Pelaku / orang yang", "", R.drawable.art_etq_gift, true)
        )
    ),
    Exercise(
        id = "u63_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s4_p1_m3_1", "作家", "zuòjiā", "Sastrawan / penulis"),
            MatchPairItem("u63_s4_p1_m3_2", "作者", "zuòzhě", "Pengarang / penulis"),
            MatchPairItem("u63_s4_p1_m3_3", "者", "zhě", "Pelaku / orang yang")
        )
    ),

    Exercise(
        id = "u63_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sastrawan / penulis",
        sentenceWithBlank = "作家 (________)",
        targetHanzi = "作家",
        targetPinyin = "zuòjiā",
        correctAnswer = "zuojia",
        keyboardKeys = listOf("z", "u", "o", "j", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "作家"
    ),

    Exercise(
        id = "u63_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengarang / penulis",
        sentenceWithBlank = "作者 (________)",
        targetHanzi = "作者",
        targetPinyin = "zuòzhě",
        correctAnswer = "zuozhe",
        keyboardKeys = listOf("z", "u", "o", "h", "e", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "作者"
    ),

    Exercise(
        id = "u63_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 有名 的 作家。",
        targetPinyin = "Tā shì yǒumíng de zuòjiā.",
        targetTranslation = "Dia adalah penulis terkenal.",
        correctAnswer = "Dia adalah penulis terkenal.",
        audioToSpeak = "她是有名的作家。",
        options = listOf(
            "Dia adalah penulis terkenal.",
            "Saya sedang menulis karangan.",
            "Isi buku ini sangat menarik.",
            "Guru berkata karangan saya ditulis dengan baik."
        )
    ),

    Exercise(
        id = "u63_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 是 读 者。",
        targetPinyin = "Wǒ shì dú zhě.",
        targetTranslation = "Saya adalah pembaca.",
        correctAnswer = "Saya adalah pembaca.",
        illustrationRes = 0,
        audioToSpeak = "我是读者。",
        options = listOf(
            "Saya adalah pembaca.",
            "Sejak kecil saya ingin menjadi penulis.",
            "Saya menulis buku harian setiap hari.",
            "Tanggal berapa hari ini?"
        )
    ),

    Exercise(
        id = "u63_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah penulis terkenal.",
        targetHanzi = "她 是 有名 的 作家。",
        targetPinyin = "Tā shì yǒumíng de zuòjiā.",
        wordChips = listOf("作家。:zuòjiā.", "是:shì", "她:Tā", "的:de", "有名:yǒumíng"),
        correctAnswer = "她,是,有名,的,作家。",
        illustrationRes = 0,
        audioToSpeak = "她是有名的作家。"
    ),

    Exercise(
        id = "u63_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya adalah pembaca.",
        targetHanzi = "我 是 读 者。",
        targetPinyin = "Wǒ shì dú zhě.",
        wordChips = listOf("者。:zhě.", "是:shì", "我:Wǒ", "读:dú"),
        correctAnswer = "我,是,读,者。",
        audioToSpeak = "我是读者。"
    )
)

val bab63Stage4Part2Exercises = listOf(
    Exercise(
        id = "u63_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作者",
        targetPinyin = "zuòzhě",
        targetTranslation = "Pengarang / penulis",
        correctAnswer = "Pengarang / penulis",
        audioToSpeak = "作者",
        pictureOptions = listOf(
            PictureOption("u63_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u63_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u63_s4_p2_opt1_1", "Pengarang / penulis", "", R.drawable.art_edu_author, true),
            PictureOption("u63_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u63_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "者",
        targetPinyin = "zhě",
        targetTranslation = "Pelaku / orang yang",
        correctAnswer = "Pelaku / orang yang",
        audioToSpeak = "者",
        pictureOptions = listOf(
            PictureOption("u63_s4_p2_opt2_1", "Pelaku / orang yang", "", R.drawable.art_etq_gift, true),
            PictureOption("u63_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u63_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u63_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u63_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作家",
        targetPinyin = "zuòjiā",
        targetTranslation = "Sastrawan / penulis",
        correctAnswer = "Sastrawan / penulis",
        audioToSpeak = "作家",
        pictureOptions = listOf(
            PictureOption("u63_s4_p2_q3_pc1_opt4", "Sastrawan / penulis", "", R.drawable.art_edu_author, true),
            PictureOption("u63_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u63_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u63_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u63_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s4_p2_m3_1", "作家", "zuòjiā", "Sastrawan / penulis"),
            MatchPairItem("u63_s4_p2_m3_2", "作者", "zuòzhě", "Pengarang / penulis"),
            MatchPairItem("u63_s4_p2_m3_3", "者", "zhě", "Pelaku / orang yang")
        )
    ),

    Exercise(
        id = "u63_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengarang / penulis",
        sentenceWithBlank = "作者 (________)",
        targetHanzi = "作者",
        targetPinyin = "zuòzhě",
        correctAnswer = "zuozhe",
        keyboardKeys = listOf("z", "u", "o", "h", "e", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "作者"
    ),

    Exercise(
        id = "u63_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pelaku / orang yang",
        sentenceWithBlank = "者 (________)",
        targetHanzi = "者",
        targetPinyin = "zhě",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e", "a", "i", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "者"
    ),

    Exercise(
        id = "u63_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这篇 文章 的 作者 是 谁？",
        targetPinyin = "Zhèpiān wénzhāng de zuòzhě shì shéi?",
        targetTranslation = "Siapa pengarang artikel ini?",
        correctAnswer = "Siapa pengarang artikel ini?",
        audioToSpeak = "这篇文章的作者是谁？",
        options = listOf(
            "Siapa pengarang artikel ini?",
            "Isi buku ini sangat menarik.",
            "Guru berkata karangan saya ditulis dengan baik.",
            "Dia adalah penulis terkenal."
        )
    ),

    Exercise(
        id = "u63_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 从小 就 想 当 作家。",
        targetPinyin = "Wǒ cóngxiǎo jiù xiǎng dāng zuòjiā.",
        targetTranslation = "Sejak kecil saya ingin menjadi penulis.",
        correctAnswer = "Sejak kecil saya ingin menjadi penulis.",
        illustrationRes = 0,
        audioToSpeak = "我从小就想当作家。",
        options = listOf(
            "Sejak kecil saya ingin menjadi penulis.",
            "Saya menulis buku harian setiap hari.",
            "Tanggal berapa hari ini?",
            "Kehidupan kita semakin baik."
        )
    ),

    Exercise(
        id = "u63_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siapa pengarang artikel ini?",
        targetHanzi = "这篇 文章 的 作者 是 谁？",
        targetPinyin = "Zhèpiān wénzhāng de zuòzhě shì shéi?",
        wordChips = listOf("谁？:shéi?", "这篇:Zhèpiān", "文章:wénzhāng", "的:de", "作者:zuòzhě", "是:shì"),
        correctAnswer = "这篇,文章,的,作者,是,谁？",
        illustrationRes = 0,
        audioToSpeak = "这篇文章的作者是谁？"
    ),

    Exercise(
        id = "u63_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak kecil saya ingin menjadi penulis.",
        targetHanzi = "我 从小 就 想 当 作家。",
        targetPinyin = "Wǒ cóngxiǎo jiù xiǎng dāng zuòjiā.",
        wordChips = listOf("想:xiǎng", "从小:cóngxiǎo", "我:Wǒ", "当:dāng", "作家。:zuòjiā.", "就:jiù"),
        correctAnswer = "我,从小,就,想,当,作家。",
        audioToSpeak = "我从小就想当作家。"
    )
)
