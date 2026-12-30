package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab112Stage3Part1Exercises = listOf(
    Exercise(
        id = "u112_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问，您贵姓？",
        targetPinyin = "Qǐngwèn, nín guìxìng?",
        targetTranslation = "Permisi, siapa marga Anda?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("贵姓？:guìxìng?", "您:nín", "请问，:Qǐngwèn,"),
        correctAnswer = "请问，,您,贵姓？",
        audioToSpeak = "请问，您贵姓？"
    ),
    Exercise(
        id = "u112_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们非常尊敬老师。",
        targetPinyin = "Wǒmen fēicháng zūnjìng lǎoshī.",
        targetTranslation = "Kami sangat menghormati guru.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "老师。:lǎoshī.", "非常:fēicháng", "尊敬:zūnjìng"),
        correctAnswer = "我们,非常,尊敬,老师。",
        audioToSpeak = "我们非常尊敬老师。"
    ),
    Exercise(
        id = "u112_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问，您贵姓？",
        targetPinyin = "Qǐngwèn, nín guìxìng?",
        targetTranslation = "Permisi, siapa marga Anda?",
        sentenceWithBlank = "____ 您 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问，:Qǐngwèn,", "贵姓？:guìxìng?", "您:nín", "我们:Wǒmen"),
        correctAnswer = "请问，,贵姓？",
        audioToSpeak = "请问，您贵姓？"
    ),
    Exercise(
        id = "u112_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们非常尊敬老师。",
        targetPinyin = "Wǒmen fēicháng zūnjìng lǎoshī.",
        targetTranslation = "Kami sangat menghormati guru.",
        sentenceWithBlank = "____ 非常 尊敬 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "老师。:lǎoshī.", "非常:fēicháng", "尊敬:zūnjìng"),
        correctAnswer = "我们,老师。",
        audioToSpeak = "我们非常尊敬老师。"
    ),
    Exercise(
        id = "u112_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贵姓",
        targetPinyin = "guìxìng",
        targetTranslation = "Marga Anda (hormat)",
        correctAnswer = "Marga Anda (hormat)",
        audioToSpeak = "贵姓",
        pictureOptions = listOf(
            PictureOption("u112_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u112_s3_p1_opt1_1", "Marga Anda (hormat)", "", R.drawable.art_yuan_currency, true),
            PictureOption("u112_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u112_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u112_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太太",
        targetPinyin = "tàitai",
        targetTranslation = "Nyonya / istri (hormat)",
        correctAnswer = "Nyonya / istri (hormat)",
        audioToSpeak = "太太",
        pictureOptions = listOf(
            PictureOption("u112_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u112_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u112_s3_p1_opt2_1", "Nyonya / istri (hormat)", "", R.drawable.art_rel_aunt, true),
            PictureOption("u112_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u112_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尊敬",
        targetPinyin = "zūnjìng",
        targetTranslation = "Menghormati",
        correctAnswer = "Menghormati",
        audioToSpeak = "尊敬",
        pictureOptions = listOf(
            PictureOption("u112_s3_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u112_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u112_s3_p1_q3_pc1_opt2", "Menghormati", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s3_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u112_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s3_p1_m3_1", "贵姓", "guìxìng", "Marga Anda (hormat)"),
            MatchPairItem("u112_s3_p1_m3_2", "太太", "tàitai", "Nyonya / istri (hormat)"),
            MatchPairItem("u112_s3_p1_m3_3", "尊敬", "zūnjìng", "Menghormati")
        )
    ),

    Exercise(
        id = "u112_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Marga Anda (hormat)",
        sentenceWithBlank = "贵姓 (________)",
        targetHanzi = "贵姓",
        targetPinyin = "guìxìng",
        correctAnswer = "guixing",
        keyboardKeys = listOf("g", "u", "i", "x", "n", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "贵姓"
    ),

    Exercise(
        id = "u112_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nyonya / istri (hormat)",
        sentenceWithBlank = "太太 (________)",
        targetHanzi = "太太",
        targetPinyin = "tàitai",
        correctAnswer = "taitai",
        keyboardKeys = listOf("t", "a", "i", "e", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "太太"
    ),

    Exercise(
        id = "u112_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问， 您 贵姓？",
        targetPinyin = "Qǐngwèn, nín guìxìng?",
        targetTranslation = "Permisi, siapa marga Anda?",
        correctAnswer = "Permisi, siapa marga Anda?",
        audioToSpeak = "请问，您贵姓？",
        options = listOf(
            "Permisi, siapa marga Anda?",
            "Kami berjalan pelan menghadap matahari.",
            "Kami sangat menghormati guru.",
            "Ini adalah istri Tuan Wang."
        )
    ),

    Exercise(
        id = "u112_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 非常 尊敬 老师。",
        targetPinyin = "Wǒmen fēicháng zūnjìng lǎoshī.",
        targetTranslation = "Kami sangat menghormati guru.",
        correctAnswer = "Kami sangat menghormati guru.",
        illustrationRes = 0,
        audioToSpeak = "我们非常尊敬老师。",
        options = listOf(
            "Kami sangat menghormati guru.",
            "Semua orang memujinya.",
            "Hubungan antarpribadi sangat penting.",
            "Guru memuji lukisan adik perempuan."
        )
    ),

    Exercise(
        id = "u112_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, siapa marga Anda?",
        targetHanzi = "请问， 您 贵姓？",
        targetPinyin = "Qǐngwèn, nín guìxìng?",
        wordChips = listOf("贵姓？:guìxìng?", "您:nín", "请问，:Qǐngwèn,"),
        correctAnswer = "请问，,您,贵姓？",
        illustrationRes = 0,
        audioToSpeak = "请问，您贵姓？"
    ),

    Exercise(
        id = "u112_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sangat menghormati guru.",
        targetHanzi = "我们 非常 尊敬 老师。",
        targetPinyin = "Wǒmen fēicháng zūnjìng lǎoshī.",
        wordChips = listOf("我们:Wǒmen", "老师。:lǎoshī.", "非常:fēicháng", "尊敬:zūnjìng"),
        correctAnswer = "我们,非常,尊敬,老师。",
        audioToSpeak = "我们非常尊敬老师。"
    )
)

val bab112Stage3Part2Exercises = listOf(
    Exercise(
        id = "u112_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太太",
        targetPinyin = "tàitai",
        targetTranslation = "Nyonya / istri (hormat)",
        correctAnswer = "Nyonya / istri (hormat)",
        audioToSpeak = "太太",
        pictureOptions = listOf(
            PictureOption("u112_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u112_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u112_s3_p2_opt1_1", "Nyonya / istri (hormat)", "", R.drawable.art_rel_aunt, true),
            PictureOption("u112_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u112_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尊敬",
        targetPinyin = "zūnjìng",
        targetTranslation = "Menghormati",
        correctAnswer = "Menghormati",
        audioToSpeak = "尊敬",
        pictureOptions = listOf(
            PictureOption("u112_s3_p2_opt2_1", "Menghormati", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u112_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u112_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u112_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贵姓",
        targetPinyin = "guìxìng",
        targetTranslation = "Marga Anda (hormat)",
        correctAnswer = "Marga Anda (hormat)",
        audioToSpeak = "贵姓",
        pictureOptions = listOf(
            PictureOption("u112_s3_p2_q3_pc1_opt3", "Marga Anda (hormat)", "", R.drawable.art_yuan_currency, true),
            PictureOption("u112_s3_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u112_s3_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u112_s3_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u112_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s3_p2_m3_1", "贵姓", "guìxìng", "Marga Anda (hormat)"),
            MatchPairItem("u112_s3_p2_m3_2", "太太", "tàitai", "Nyonya / istri (hormat)"),
            MatchPairItem("u112_s3_p2_m3_3", "尊敬", "zūnjìng", "Menghormati")
        )
    ),

    Exercise(
        id = "u112_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nyonya / istri (hormat)",
        sentenceWithBlank = "太太 (________)",
        targetHanzi = "太太",
        targetPinyin = "tàitai",
        correctAnswer = "taitai",
        keyboardKeys = listOf("t", "a", "i", "e", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "太太"
    ),

    Exercise(
        id = "u112_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghormati",
        sentenceWithBlank = "尊敬 (________)",
        targetHanzi = "尊敬",
        targetPinyin = "zūnjìng",
        correctAnswer = "zunjing",
        keyboardKeys = listOf("z", "u", "n", "j", "i", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "尊敬"
    ),

    Exercise(
        id = "u112_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 是 王先生 的 太太。",
        targetPinyin = "Zhèwèi shì Wángxiānsheng de tàitai.",
        targetTranslation = "Ini adalah istri Tuan Wang.",
        correctAnswer = "Ini adalah istri Tuan Wang.",
        audioToSpeak = "这位是王先生的太太。",
        options = listOf(
            "Ini adalah istri Tuan Wang.",
            "Permisi, siapa marga Anda?",
            "Kami sangat menghormati guru.",
            "Sejak kecil kita harus menghormati orang tua."
        )
    ),

    Exercise(
        id = "u112_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 从小 就要 尊敬 老人。",
        targetPinyin = "Wǒmen cóngxiǎo jiùyào zūnjìng lǎorén.",
        targetTranslation = "Sejak kecil kita harus menghormati orang tua.",
        correctAnswer = "Sejak kecil kita harus menghormati orang tua.",
        illustrationRes = 0,
        audioToSpeak = "我们从小就要尊敬老人。",
        options = listOf(
            "Sejak kecil kita harus menghormati orang tua.",
            "Hubungan antarpribadi sangat penting.",
            "Guru memuji lukisan adik perempuan.",
            "Hubungan antarpribadi yang baik membuat orang senang."
        )
    ),

    Exercise(
        id = "u112_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah istri Tuan Wang.",
        targetHanzi = "这位 是 王先生 的 太太。",
        targetPinyin = "Zhèwèi shì Wángxiānsheng de tàitai.",
        wordChips = listOf("太太。:tàitai.", "王先生:Wángxiānsheng", "是:shì", "的:de", "这位:Zhèwèi"),
        correctAnswer = "这位,是,王先生,的,太太。",
        illustrationRes = 0,
        audioToSpeak = "这位是王先生的太太。"
    ),

    Exercise(
        id = "u112_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak kecil kita harus menghormati orang tua.",
        targetHanzi = "我们 从小 就要 尊敬 老人。",
        targetPinyin = "Wǒmen cóngxiǎo jiùyào zūnjìng lǎorén.",
        wordChips = listOf("尊敬:zūnjìng", "我们:Wǒmen", "老人。:lǎorén.", "从小:cóngxiǎo", "就要:jiùyào"),
        correctAnswer = "我们,从小,就要,尊敬,老人。",
        audioToSpeak = "我们从小就要尊敬老人。"
    )
)
