package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage7Part1Exercises = listOf(
    Exercise(
        id = "u165_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我把他当哥哥。",
        targetPinyin = "Wǒ bǎ tā dàng gēge.",
        targetTranslation = "Saya menganggap dia sebagai kakak laki-laki.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "哥哥。:gēge.", "他:tā", "把:bǎ", "当:dàng"),
        correctAnswer = "我,把,他,当,哥哥。",
        audioToSpeak = "我把他当哥哥。"
    ),
    Exercise(
        id = "u165_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别把玩笑当成真。",
        targetPinyin = "Bié bǎ wánxiào dàngchéng zhēn.",
        targetTranslation = "Jangan menganggap candaan sebagai hal serius.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("玩笑:wánxiào", "把:bǎ", "当成:dàngchéng", "别:Bié", "真。:zhēn."),
        correctAnswer = "别,把,玩笑,当成,真。",
        audioToSpeak = "别把玩笑当成真。"
    ),
    Exercise(
        id = "u165_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我把他当哥哥。",
        targetPinyin = "Wǒ bǎ tā dàng gēge.",
        targetTranslation = "Saya menganggap dia sebagai kakak laki-laki.",
        sentenceWithBlank = "____ 把 他 当 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "哥哥。:gēge.", "他:tā", "把:bǎ"),
        correctAnswer = "我,哥哥。",
        audioToSpeak = "我把他当哥哥。"
    ),
    Exercise(
        id = "u165_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别把玩笑当成真。",
        targetPinyin = "Bié bǎ wánxiào dàngchéng zhēn.",
        targetTranslation = "Jangan menganggap candaan sebagai hal serius.",
        sentenceWithBlank = "____ 把 玩笑 当成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "真。:zhēn.", "玩笑:wánxiào", "把:bǎ"),
        correctAnswer = "别,真。",
        audioToSpeak = "别把玩笑当成真。"
    ),
    Exercise(
        id = "u165_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当",
        targetPinyin = "dàng",
        targetTranslation = "Menganggap sebagai",
        correctAnswer = "Menganggap sebagai",
        audioToSpeak = "当",
        pictureOptions = listOf(
            PictureOption("u165_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u165_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u165_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u165_s7_p1_opt1_1", "Menganggap sebagai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u165_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当成",
        targetPinyin = "dàngchéng",
        targetTranslation = "Memperlakukan sebagai",
        correctAnswer = "Memperlakukan sebagai",
        audioToSpeak = "当成",
        pictureOptions = listOf(
            PictureOption("u165_s7_p1_opt2_1", "Memperlakukan sebagai", "", R.drawable.art_eval_trophy, true),
            PictureOption("u165_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u165_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u165_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u165_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s7_p1_m3_1", "当", "dàng", "Menganggap sebagai"),
            MatchPairItem("u165_s7_p1_m3_2", "当成", "dàngchéng", "Memperlakukan sebagai")
        )
    ),

    Exercise(
        id = "u165_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menganggap sebagai",
        sentenceWithBlank = "当 (________)",
        targetHanzi = "当",
        targetPinyin = "dàng",
        correctAnswer = "dang",
        keyboardKeys = listOf("d", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "当"
    ),

    Exercise(
        id = "u165_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperlakukan sebagai",
        sentenceWithBlank = "当成 (________)",
        targetHanzi = "当成",
        targetPinyin = "dàngchéng",
        correctAnswer = "dangcheng",
        keyboardKeys = listOf("d", "a", "n", "g", "c", "h", "e", "i", "o", "u", "s", "t"),
        audioToSpeak = "当成"
    ),

    Exercise(
        id = "u165_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 他 当 哥哥。",
        targetPinyin = "Wǒ bǎ tā dàng gēge.",
        targetTranslation = "Saya menganggap dia sebagai kakak laki-laki.",
        correctAnswer = "Saya menganggap dia sebagai kakak laki-laki.",
        audioToSpeak = "我把他当哥哥。",
        options = listOf(
            "Saya menganggap dia sebagai kakak laki-laki.",
            "Ini adalah masalah yang sangat serius.",
            "Dia mengakui dirinya salah.",
            "Tiket ini sudah tidak berlaku."
        )
    ),

    Exercise(
        id = "u165_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 把 玩笑 当成 真。",
        targetPinyin = "Bié bǎ wánxiào dàngchéng zhēn.",
        targetTranslation = "Jangan menganggap candaan sebagai hal serius.",
        correctAnswer = "Jangan menganggap candaan sebagai hal serius.",
        illustrationRes = 0,
        audioToSpeak = "别把玩笑当成真。",
        options = listOf(
            "Jangan menganggap candaan sebagai hal serius.",
            "Yang terpenting saat ini adalah belajar dengan giat.",
            "Saya menganggap dia sebagai kakak laki-laki.",
            "Guru memperlakukan semua siswa seperti anaknya sendiri."
        )
    ),

    Exercise(
        id = "u165_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menganggap dia sebagai kakak laki-laki.",
        targetHanzi = "我 把 他 当 哥哥。",
        targetPinyin = "Wǒ bǎ tā dàng gēge.",
        wordChips = listOf("我:Wǒ", "哥哥。:gēge.", "他:tā", "把:bǎ", "当:dàng"),
        correctAnswer = "我,把,他,当,哥哥。",
        illustrationRes = 0,
        audioToSpeak = "我把他当哥哥。"
    ),

    Exercise(
        id = "u165_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan menganggap candaan sebagai hal serius.",
        targetHanzi = "别 把 玩笑 当成 真。",
        targetPinyin = "Bié bǎ wánxiào dàngchéng zhēn.",
        wordChips = listOf("玩笑:wánxiào", "把:bǎ", "当成:dàngchéng", "别:Bié", "真。:zhēn."),
        correctAnswer = "别,把,玩笑,当成,真。",
        audioToSpeak = "别把玩笑当成真。"
    )
)

val bab165Stage7Part2Exercises = listOf(
    Exercise(
        id = "u165_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当成",
        targetPinyin = "dàngchéng",
        targetTranslation = "Memperlakukan sebagai",
        correctAnswer = "Memperlakukan sebagai",
        audioToSpeak = "当成",
        pictureOptions = listOf(
            PictureOption("u165_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u165_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u165_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u165_s7_p2_opt1_1", "Memperlakukan sebagai", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u165_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当",
        targetPinyin = "dàng",
        targetTranslation = "Menganggap sebagai",
        correctAnswer = "Menganggap sebagai",
        audioToSpeak = "当",
        pictureOptions = listOf(
            PictureOption("u165_s7_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u165_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u165_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u165_s7_p2_q2_pc1_opt2", "Menganggap sebagai", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u165_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s7_p2_m2_1", "当", "dàng", "Menganggap sebagai"),
            MatchPairItem("u165_s7_p2_m2_2", "当成", "dàngchéng", "Memperlakukan sebagai")
        )
    ),

    Exercise(
        id = "u165_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperlakukan sebagai",
        sentenceWithBlank = "当成 (________)",
        targetHanzi = "当成",
        targetPinyin = "dàngchéng",
        correctAnswer = "dangcheng",
        keyboardKeys = listOf("d", "a", "n", "g", "c", "h", "e", "i", "o", "u", "s", "t"),
        audioToSpeak = "当成"
    ),

    Exercise(
        id = "u165_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师把 学生 都 当成 自己 孩子。",
        targetPinyin = "Lǎoshībǎ xuéshēng dōu dàngchéng zìjǐ háizi.",
        targetTranslation = "Guru memperlakukan semua siswa seperti anaknya sendiri.",
        correctAnswer = "Guru memperlakukan semua siswa seperti anaknya sendiri.",
        audioToSpeak = "老师把学生都当成自己孩子。",
        options = listOf(
            "Guru memperlakukan semua siswa seperti anaknya sendiri.",
            "Dia mengakui dirinya salah.",
            "Tiket ini sudah tidak berlaku.",
            "Dia menyangkal kejadian ini."
        )
    ),

    Exercise(
        id = "u165_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请把 这 件事 当 一次 机会。",
        targetPinyin = "Qǐngbǎ zhè jiànshì dàng yícì jīhuì.",
        targetTranslation = "Anggaplah hal ini sebagai sebuah kesempatan.",
        correctAnswer = "Anggaplah hal ini sebagai sebuah kesempatan.",
        illustrationRes = 0,
        audioToSpeak = "请把这件事当一次机会。",
        options = listOf(
            "Anggaplah hal ini sebagai sebuah kesempatan.",
            "Saya menganggap dia sebagai kakak laki-laki.",
            "Jangan menganggap candaan sebagai hal serius.",
            "Guru memperlakukan semua siswa seperti anaknya sendiri."
        )
    ),

    Exercise(
        id = "u165_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memperlakukan semua siswa seperti anaknya sendiri.",
        targetHanzi = "老师把 学生 都 当成 自己 孩子。",
        targetPinyin = "Lǎoshībǎ xuéshēng dōu dàngchéng zìjǐ háizi.",
        wordChips = listOf("孩子。:háizi.", "学生:xuéshēng", "老师把:Lǎoshībǎ", "当成:dàngchéng", "自己:zìjǐ", "都:dōu"),
        correctAnswer = "老师把,学生,都,当成,自己,孩子。",
        illustrationRes = 0,
        audioToSpeak = "老师把学生都当成自己孩子。"
    ),

    Exercise(
        id = "u165_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anggaplah hal ini sebagai sebuah kesempatan.",
        targetHanzi = "请把 这 件事 当 一次 机会。",
        targetPinyin = "Qǐngbǎ zhè jiànshì dàng yícì jīhuì.",
        wordChips = listOf("这:zhè", "一次:yícì", "件事:jiànshì", "当:dàng", "请把:Qǐngbǎ", "机会。:jīhuì."),
        correctAnswer = "请把,这,件事,当,一次,机会。",
        audioToSpeak = "请把这件事当一次机会。"
    )
)
