package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab107Stage7Part1Exercises = listOf(
    Exercise(
        id = "u107_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请插上电。",
        targetPinyin = "Qǐng chā shàng diàn.",
        targetTranslation = "Tolong colokkan listriknya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "电。:diàn.", "插:chā", "上:shàng"),
        correctAnswer = "请,插,上,电。",
        audioToSpeak = "请插上电。"
    ),
    Exercise(
        id = "u107_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经登录了。",
        targetPinyin = "Wǒ yǐjīng dēnglù le.",
        targetTranslation = "Aku sudah login.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "我:Wǒ", "已经:yǐjīng", "登录:dēnglù"),
        correctAnswer = "我,已经,登录,了。",
        audioToSpeak = "我已经登录了。"
    ),
    Exercise(
        id = "u107_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请插上电。",
        targetPinyin = "Qǐng chā shàng diàn.",
        targetTranslation = "Tolong colokkan listriknya.",
        sentenceWithBlank = "____ 插 上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "电。:diàn.", "插:chā", "上:shàng"),
        correctAnswer = "请,电。",
        audioToSpeak = "请插上电。"
    ),
    Exercise(
        id = "u107_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经登录了。",
        targetPinyin = "Wǒ yǐjīng dēnglù le.",
        targetTranslation = "Aku sudah login.",
        sentenceWithBlank = "____ 已经 登录 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "已经:yǐjīng", "登录:dēnglù"),
        correctAnswer = "我,了。",
        audioToSpeak = "我已经登录了。"
    ),
    Exercise(
        id = "u107_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "插",
        targetPinyin = "chā",
        targetTranslation = "Menyelipkan / mencolokkan",
        correctAnswer = "Menyelipkan / mencolokkan",
        audioToSpeak = "插",
        pictureOptions = listOf(
            PictureOption("u107_s7_p1_opt1_1", "Menyelipkan / mencolokkan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u107_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u107_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u107_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u107_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登录",
        targetPinyin = "dēnglù",
        targetTranslation = "Masuk akun / login",
        correctAnswer = "Masuk akun / login",
        audioToSpeak = "登录",
        pictureOptions = listOf(
            PictureOption("u107_s7_p1_opt2_1", "Masuk akun / login", "", R.drawable.art_edu_notebook, true),
            PictureOption("u107_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u107_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u107_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u107_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s7_p1_m3_1", "插", "chā", "Menyelipkan / mencolokkan"),
            MatchPairItem("u107_s7_p1_m3_2", "登录", "dēnglù", "Masuk akun / login")
        )
    ),

    Exercise(
        id = "u107_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyelipkan / mencolokkan",
        sentenceWithBlank = "插 (________)",
        targetHanzi = "插",
        targetPinyin = "chā",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "插"
    ),

    Exercise(
        id = "u107_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masuk akun / login",
        sentenceWithBlank = "登录 (________)",
        targetHanzi = "登录",
        targetPinyin = "dēnglù",
        correctAnswer = "denglu",
        keyboardKeys = listOf("d", "e", "n", "g", "l", "u", "a", "i", "o", "h", "s", "t"),
        audioToSpeak = "登录"
    ),

    Exercise(
        id = "u107_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 插 上 电。",
        targetPinyin = "Qǐng chā shàng diàn.",
        targetTranslation = "Tolong colokkan listriknya.",
        correctAnswer = "Tolong colokkan listriknya.",
        audioToSpeak = "请插上电。",
        options = listOf(
            "Tolong colokkan listriknya.",
            "Anak anjing sangat peka terhadap suara.",
            "Tolong panaskan susu.",
            "Kalori kue sangat tinggi."
        )
    ),

    Exercise(
        id = "u107_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 已经 登录 了。",
        targetPinyin = "Wǒ yǐjīng dēnglù le.",
        targetTranslation = "Aku sudah login.",
        correctAnswer = "Aku sudah login.",
        illustrationRes = 0,
        audioToSpeak = "我已经登录了。",
        options = listOf(
            "Aku sudah login.",
            "Film dokumenter ini dibuat dengan sangat bagus.",
            "Tolong colokkan listriknya.",
            "Ibu menaruh bunga di dalam vas."
        )
    ),

    Exercise(
        id = "u107_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong colokkan listriknya.",
        targetHanzi = "请 插 上 电。",
        targetPinyin = "Qǐng chā shàng diàn.",
        wordChips = listOf("请:Qǐng", "电。:diàn.", "插:chā", "上:shàng"),
        correctAnswer = "请,插,上,电。",
        illustrationRes = 0,
        audioToSpeak = "请插上电。"
    ),

    Exercise(
        id = "u107_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sudah login.",
        targetHanzi = "我 已经 登录 了。",
        targetPinyin = "Wǒ yǐjīng dēnglù le.",
        wordChips = listOf("了。:le.", "我:Wǒ", "已经:yǐjīng", "登录:dēnglù"),
        correctAnswer = "我,已经,登录,了。",
        audioToSpeak = "我已经登录了。"
    )
)

val bab107Stage7Part2Exercises = listOf(
    Exercise(
        id = "u107_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登录",
        targetPinyin = "dēnglù",
        targetTranslation = "Masuk akun / login",
        correctAnswer = "Masuk akun / login",
        audioToSpeak = "登录",
        pictureOptions = listOf(
            PictureOption("u107_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u107_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u107_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u107_s7_p2_opt1_1", "Masuk akun / login", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u107_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "插",
        targetPinyin = "chā",
        targetTranslation = "Menyelipkan / mencolokkan",
        correctAnswer = "Menyelipkan / mencolokkan",
        audioToSpeak = "插",
        pictureOptions = listOf(
            PictureOption("u107_s7_p2_q2_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u107_s7_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u107_s7_p2_q2_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u107_s7_p2_q2_pc1_opt1", "Menyelipkan / mencolokkan", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u107_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s7_p2_m2_1", "插", "chā", "Menyelipkan / mencolokkan"),
            MatchPairItem("u107_s7_p2_m2_2", "登录", "dēnglù", "Masuk akun / login")
        )
    ),

    Exercise(
        id = "u107_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masuk akun / login",
        sentenceWithBlank = "登录 (________)",
        targetHanzi = "登录",
        targetPinyin = "dēnglù",
        correctAnswer = "denglu",
        keyboardKeys = listOf("d", "e", "n", "g", "l", "u", "a", "i", "o", "h", "s", "t"),
        audioToSpeak = "登录"
    ),

    Exercise(
        id = "u107_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 把 花 插 在 瓶子里。",
        targetPinyin = "Māma bǎ huā chā zài píngzilǐ.",
        targetTranslation = "Ibu menaruh bunga di dalam vas.",
        correctAnswer = "Ibu menaruh bunga di dalam vas.",
        audioToSpeak = "妈妈把花插在瓶子里。",
        options = listOf(
            "Ibu menaruh bunga di dalam vas.",
            "Tolong panaskan susu.",
            "Kalori kue sangat tinggi.",
            "Nasinya sudah dingin, tolong panaskan sebentar."
        )
    ),

    Exercise(
        id = "u107_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 用 手机 号码 登录 网站。",
        targetPinyin = "Qǐng yòng shǒujī hàomǎ dēnglù wǎngzhàn.",
        targetTranslation = "Silakan login ke situs web dengan nomor ponsel.",
        correctAnswer = "Silakan login ke situs web dengan nomor ponsel.",
        illustrationRes = 0,
        audioToSpeak = "请用手机号码登录网站。",
        options = listOf(
            "Silakan login ke situs web dengan nomor ponsel.",
            "Tolong colokkan listriknya.",
            "Aku sudah login.",
            "Ibu menaruh bunga di dalam vas."
        )
    ),

    Exercise(
        id = "u107_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu menaruh bunga di dalam vas.",
        targetHanzi = "妈妈 把 花 插 在 瓶子里。",
        targetPinyin = "Māma bǎ huā chā zài píngzilǐ.",
        wordChips = listOf("插:chā", "把:bǎ", "在:zài", "妈妈:Māma", "花:huā", "瓶子里。:píngzilǐ."),
        correctAnswer = "妈妈,把,花,插,在,瓶子里。",
        illustrationRes = 0,
        audioToSpeak = "妈妈把花插在瓶子里。"
    ),

    Exercise(
        id = "u107_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan login ke situs web dengan nomor ponsel.",
        targetHanzi = "请 用 手机 号码 登录 网站。",
        targetPinyin = "Qǐng yòng shǒujī hàomǎ dēnglù wǎngzhàn.",
        wordChips = listOf("号码:hàomǎ", "网站。:wǎngzhàn.", "登录:dēnglù", "请:Qǐng", "用:yòng", "手机:shǒujī"),
        correctAnswer = "请,用,手机,号码,登录,网站。",
        audioToSpeak = "请用手机号码登录网站。"
    )
)
