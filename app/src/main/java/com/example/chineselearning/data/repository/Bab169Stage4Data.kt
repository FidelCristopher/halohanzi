package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage4Part1Exercises = listOf(
    Exercise(
        id = "u169_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请改正这个错误。",
        targetPinyin = "Qǐng gǎizhèng zhège cuòwù.",
        targetTranslation = "Silakan betulkan kesalahan ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:zhège", "改正:gǎizhèng", "错误。:cuòwù.", "请:Qǐng"),
        correctAnswer = "请,改正,这个,错误。",
        audioToSpeak = "请改正这个错误。"
    ),
    Exercise(
        id = "u169_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我要修改作业。",
        targetPinyin = "Wǒ yào xiūgǎi zuòyè.",
        targetTranslation = "Saya mau merevisi pekerjaan rumah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("修改:xiūgǎi", "我:Wǒ", "作业。:zuòyè.", "要:yào"),
        correctAnswer = "我,要,修改,作业。",
        audioToSpeak = "我要修改作业。"
    ),
    Exercise(
        id = "u169_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请改正这个错误。",
        targetPinyin = "Qǐng gǎizhèng zhège cuòwù.",
        targetTranslation = "Silakan betulkan kesalahan ini.",
        sentenceWithBlank = "____ 改正 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "错误。:cuòwù.", "这个:zhège", "改正:gǎizhèng"),
        correctAnswer = "请,错误。",
        audioToSpeak = "请改正这个错误。"
    ),
    Exercise(
        id = "u169_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我要修改作业。",
        targetPinyin = "Wǒ yào xiūgǎi zuòyè.",
        targetTranslation = "Saya mau merevisi pekerjaan rumah.",
        sentenceWithBlank = "____ 要 修改 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "作业。:zuòyè.", "修改:xiūgǎi", "要:yào"),
        correctAnswer = "我,作业。",
        audioToSpeak = "我要修改作业。"
    ),
    Exercise(
        id = "u169_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改正",
        targetPinyin = "gǎizhèng",
        targetTranslation = "Mengoreksi / membetulkan",
        correctAnswer = "Mengoreksi / membetulkan",
        audioToSpeak = "改正",
        pictureOptions = listOf(
            PictureOption("u169_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u169_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u169_s4_p1_opt1_1", "Mengoreksi / membetulkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u169_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u169_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修改",
        targetPinyin = "xiūgǎi",
        targetTranslation = "Mengubah / merevisi",
        correctAnswer = "Mengubah / merevisi",
        audioToSpeak = "修改",
        pictureOptions = listOf(
            PictureOption("u169_s4_p1_opt2_1", "Mengubah / merevisi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u169_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u169_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u169_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s4_p1_m3_1", "改正", "gǎizhèng", "Mengoreksi / membetulkan"),
            MatchPairItem("u169_s4_p1_m3_2", "修改", "xiūgǎi", "Mengubah / merevisi")
        )
    ),

    Exercise(
        id = "u169_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengoreksi / membetulkan",
        sentenceWithBlank = "改正 (________)",
        targetHanzi = "改正",
        targetPinyin = "gǎizhèng",
        correctAnswer = "gaizheng",
        keyboardKeys = listOf("g", "a", "i", "z", "h", "e", "n", "o", "u", "s", "t", "l"),
        audioToSpeak = "改正"
    ),

    Exercise(
        id = "u169_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengubah / merevisi",
        sentenceWithBlank = "修改 (________)",
        targetHanzi = "修改",
        targetPinyin = "xiūgǎi",
        correctAnswer = "xiugai",
        keyboardKeys = listOf("x", "i", "u", "g", "a", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "修改"
    ),

    Exercise(
        id = "u169_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 改正 这个 错误。",
        targetPinyin = "Qǐng gǎizhèng zhège cuòwù.",
        targetTranslation = "Silakan betulkan kesalahan ini.",
        correctAnswer = "Silakan betulkan kesalahan ini.",
        audioToSpeak = "请改正这个错误。",
        options = listOf(
            "Silakan betulkan kesalahan ini.",
            "Lingkungan di sini sudah membaik.",
            "Sekolah memulai reformasi pendidikan yang baru.",
            "Banyak berolahraga bisa memperbaiki kondisi tubuh."
        )
    ),

    Exercise(
        id = "u169_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 要 修改 作业。",
        targetPinyin = "Wǒ yào xiūgǎi zuòyè.",
        targetTranslation = "Saya mau merevisi pekerjaan rumah.",
        correctAnswer = "Saya mau merevisi pekerjaan rumah.",
        illustrationRes = 0,
        audioToSpeak = "我要修改作业。",
        options = listOf(
            "Saya mau merevisi pekerjaan rumah.",
            "Artikel ini masih perlu direvisi lagi.",
            "Nilai akan diumumkan besok.",
            "Tahun baru akan segera tiba."
        )
    ),

    Exercise(
        id = "u169_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan betulkan kesalahan ini.",
        targetHanzi = "请 改正 这个 错误。",
        targetPinyin = "Qǐng gǎizhèng zhège cuòwù.",
        wordChips = listOf("这个:zhège", "改正:gǎizhèng", "错误。:cuòwù.", "请:Qǐng"),
        correctAnswer = "请,改正,这个,错误。",
        illustrationRes = 0,
        audioToSpeak = "请改正这个错误。"
    ),

    Exercise(
        id = "u169_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mau merevisi pekerjaan rumah.",
        targetHanzi = "我 要 修改 作业。",
        targetPinyin = "Wǒ yào xiūgǎi zuòyè.",
        wordChips = listOf("修改:xiūgǎi", "我:Wǒ", "作业。:zuòyè.", "要:yào"),
        correctAnswer = "我,要,修改,作业。",
        audioToSpeak = "我要修改作业。"
    )
)

val bab169Stage4Part2Exercises = listOf(
    Exercise(
        id = "u169_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修改",
        targetPinyin = "xiūgǎi",
        targetTranslation = "Mengubah / merevisi",
        correctAnswer = "Mengubah / merevisi",
        audioToSpeak = "修改",
        pictureOptions = listOf(
            PictureOption("u169_s4_p2_opt1_1", "Mengubah / merevisi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u169_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u169_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u169_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u169_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改正",
        targetPinyin = "gǎizhèng",
        targetTranslation = "Mengoreksi / membetulkan",
        correctAnswer = "Mengoreksi / membetulkan",
        audioToSpeak = "改正",
        pictureOptions = listOf(
            PictureOption("u169_s4_p2_q2_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u169_s4_p2_q2_pc1_opt1", "Mengoreksi / membetulkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u169_s4_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u169_s4_p2_q2_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u169_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s4_p2_m2_1", "改正", "gǎizhèng", "Mengoreksi / membetulkan"),
            MatchPairItem("u169_s4_p2_m2_2", "修改", "xiūgǎi", "Mengubah / merevisi")
        )
    ),

    Exercise(
        id = "u169_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengubah / merevisi",
        sentenceWithBlank = "修改 (________)",
        targetHanzi = "修改",
        targetPinyin = "xiūgǎi",
        correctAnswer = "xiugai",
        keyboardKeys = listOf("x", "i", "u", "g", "a", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "修改"
    ),

    Exercise(
        id = "u169_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "知道 错了 就 要 马上 改正。",
        targetPinyin = "Zhīdào cuòle jiù yào mǎshàng gǎizhèng.",
        targetTranslation = "Jika tahu salah harus segera dibetulkan.",
        correctAnswer = "Jika tahu salah harus segera dibetulkan.",
        audioToSpeak = "知道错了就要马上改正。",
        options = listOf(
            "Jika tahu salah harus segera dibetulkan.",
            "Sekolah memulai reformasi pendidikan yang baru.",
            "Banyak berolahraga bisa memperbaiki kondisi tubuh.",
            "Silakan betulkan kesalahan ini."
        )
    ),

    Exercise(
        id = "u169_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这篇 文章 还 需要 再 修改。",
        targetPinyin = "Zhèpiān wénzhāng hái xūyào zài xiūgǎi.",
        targetTranslation = "Artikel ini masih perlu direvisi lagi.",
        correctAnswer = "Artikel ini masih perlu direvisi lagi.",
        illustrationRes = 0,
        audioToSpeak = "这篇文章还需要再修改。",
        options = listOf(
            "Artikel ini masih perlu direvisi lagi.",
            "Nilai akan diumumkan besok.",
            "Tahun baru akan segera tiba.",
            "Kita bisa berbagi bersama materi belajar ini."
        )
    ),

    Exercise(
        id = "u169_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika tahu salah harus segera dibetulkan.",
        targetHanzi = "知道 错了 就 要 马上 改正。",
        targetPinyin = "Zhīdào cuòle jiù yào mǎshàng gǎizhèng.",
        wordChips = listOf("改正。:gǎizhèng.", "知道:Zhīdào", "错了:cuòle", "马上:mǎshàng", "要:yào", "就:jiù"),
        correctAnswer = "知道,错了,就,要,马上,改正。",
        illustrationRes = 0,
        audioToSpeak = "知道错了就要马上改正。"
    ),

    Exercise(
        id = "u169_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Artikel ini masih perlu direvisi lagi.",
        targetHanzi = "这篇 文章 还 需要 再 修改。",
        targetPinyin = "Zhèpiān wénzhāng hái xūyào zài xiūgǎi.",
        wordChips = listOf("需要:xūyào", "修改。:xiūgǎi.", "再:zài", "还:hái", "文章:wénzhāng", "这篇:Zhèpiān"),
        correctAnswer = "这篇,文章,还,需要,再,修改。",
        audioToSpeak = "这篇文章还需要再修改。"
    )
)
