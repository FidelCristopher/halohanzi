package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab124Stage7Part1Exercises = listOf(
    Exercise(
        id = "u124_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我立刻就回来。",
        targetPinyin = "Wǒ lìkè jiù huílái.",
        targetTranslation = "Saya akan segera kembali.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("就:jiù", "回来。:huílái.", "我:Wǒ", "立刻:lìkè"),
        correctAnswer = "我,立刻,就,回来。",
        audioToSpeak = "我立刻就回来。"
    ),
    Exercise(
        id = "u124_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "墙上的画挂斜了。",
        targetPinyin = "Qiángshàng de huà guà xiéle.",
        targetTranslation = "Lukisan di dinding tergantung miring.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("画:huà", "挂:guà", "墙上:Qiángshàng", "斜了。:xiéle.", "的:de"),
        correctAnswer = "墙上,的,画,挂,斜了。",
        audioToSpeak = "墙上的画挂斜了。"
    ),
    Exercise(
        id = "u124_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我立刻就回来。",
        targetPinyin = "Wǒ lìkè jiù huílái.",
        targetTranslation = "Saya akan segera kembali.",
        sentenceWithBlank = "____ 立刻 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "回来。:huílái.", "就:jiù", "立刻:lìkè"),
        correctAnswer = "我,回来。",
        audioToSpeak = "我立刻就回来。"
    ),
    Exercise(
        id = "u124_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "墙上的画挂斜了。",
        targetPinyin = "Qiángshàng de huà guà xiéle.",
        targetTranslation = "Lukisan di dinding tergantung miring.",
        sentenceWithBlank = "____ 的 画 挂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("墙上:Qiángshàng", "斜了。:xiéle.", "画:huà", "挂:guà"),
        correctAnswer = "墙上,斜了。",
        audioToSpeak = "墙上的画挂斜了。"
    ),
    Exercise(
        id = "u124_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立刻",
        targetPinyin = "lìkè",
        targetTranslation = "Segera / langsung",
        correctAnswer = "Segera / langsung",
        audioToSpeak = "立刻",
        pictureOptions = listOf(
            PictureOption("u124_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u124_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u124_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u124_s7_p1_opt1_1", "Segera / langsung", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u124_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "斜",
        targetPinyin = "xié",
        targetTranslation = "Miring",
        correctAnswer = "Miring",
        audioToSpeak = "斜",
        pictureOptions = listOf(
            PictureOption("u124_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u124_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u124_s7_p1_opt2_1", "Miring", "", R.drawable.art_food_noodles, true),
            PictureOption("u124_s7_p1_opt2_4", "mie", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u124_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s7_p1_m3_1", "立刻", "lìkè", "Segera / langsung"),
            MatchPairItem("u124_s7_p1_m3_2", "斜", "xié", "Miring")
        )
    ),

    Exercise(
        id = "u124_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Segera / langsung",
        sentenceWithBlank = "立刻 (________)",
        targetHanzi = "立刻",
        targetPinyin = "lìkè",
        correctAnswer = "like",
        keyboardKeys = listOf("l", "i", "k", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "立刻"
    ),

    Exercise(
        id = "u124_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Miring",
        sentenceWithBlank = "斜 (________)",
        targetHanzi = "斜",
        targetPinyin = "xié",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "斜"
    ),

    Exercise(
        id = "u124_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 立刻 就 回来。",
        targetPinyin = "Wǒ lìkè jiù huílái.",
        targetTranslation = "Saya akan segera kembali.",
        correctAnswer = "Saya akan segera kembali.",
        audioToSpeak = "我立刻就回来。",
        options = listOf(
            "Saya akan segera kembali.",
            "Ini adalah momen paling bahagia dalam hidup saya.",
            "Di sini ada supermarket berskala besar.",
            "Lima lebih besar dari tiga."
        )
    ),

    Exercise(
        id = "u124_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "墙上 的 画 挂 斜了。",
        targetPinyin = "Qiángshàng de huà guà xiéle.",
        targetTranslation = "Lukisan di dinding tergantung miring.",
        correctAnswer = "Lukisan di dinding tergantung miring.",
        illustrationRes = 0,
        audioToSpeak = "墙上的画挂斜了。",
        options = listOf(
            "Lukisan di dinding tergantung miring.",
            "Saya suka memakai baju berwarna agak cerah.",
            "Saya akan segera kembali.",
            "Mendengar bel, para siswa segera masuk kelas."
        )
    ),

    Exercise(
        id = "u124_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya akan segera kembali.",
        targetHanzi = "我 立刻 就 回来。",
        targetPinyin = "Wǒ lìkè jiù huílái.",
        wordChips = listOf("就:jiù", "回来。:huílái.", "我:Wǒ", "立刻:lìkè"),
        correctAnswer = "我,立刻,就,回来。",
        illustrationRes = 0,
        audioToSpeak = "我立刻就回来。"
    ),

    Exercise(
        id = "u124_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lukisan di dinding tergantung miring.",
        targetHanzi = "墙上 的 画 挂 斜了。",
        targetPinyin = "Qiángshàng de huà guà xiéle.",
        wordChips = listOf("画:huà", "挂:guà", "墙上:Qiángshàng", "斜了。:xiéle.", "的:de"),
        correctAnswer = "墙上,的,画,挂,斜了。",
        audioToSpeak = "墙上的画挂斜了。"
    )
)

val bab124Stage7Part2Exercises = listOf(
    Exercise(
        id = "u124_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "斜",
        targetPinyin = "xié",
        targetTranslation = "Miring",
        correctAnswer = "Miring",
        audioToSpeak = "斜",
        pictureOptions = listOf(
            PictureOption("u124_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u124_s7_p2_opt1_1", "Miring", "", R.drawable.art_food_noodles, true),
            PictureOption("u124_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u124_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u124_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立刻",
        targetPinyin = "lìkè",
        targetTranslation = "Segera / langsung",
        correctAnswer = "Segera / langsung",
        audioToSpeak = "立刻",
        pictureOptions = listOf(
            PictureOption("u124_s7_p2_q2_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u124_s7_p2_q2_pc1_opt3", "Segera / langsung", "", R.drawable.art_time_clock, true),
            PictureOption("u124_s7_p2_q2_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u124_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u124_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s7_p2_m2_1", "立刻", "lìkè", "Segera / langsung"),
            MatchPairItem("u124_s7_p2_m2_2", "斜", "xié", "Miring")
        )
    ),

    Exercise(
        id = "u124_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Miring",
        sentenceWithBlank = "斜 (________)",
        targetHanzi = "斜",
        targetPinyin = "xié",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "斜"
    ),

    Exercise(
        id = "u124_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 铃声 学生们 立刻 进 教室。",
        targetPinyin = "Tīngdào língshēng xuéshengmen lìkè jìn jiàoshì.",
        targetTranslation = "Mendengar bel, para siswa segera masuk kelas.",
        correctAnswer = "Mendengar bel, para siswa segera masuk kelas.",
        audioToSpeak = "听到铃声学生们立刻进教室。",
        options = listOf(
            "Mendengar bel, para siswa segera masuk kelas.",
            "Di sini ada supermarket berskala besar.",
            "Lima lebih besar dari tiga.",
            "Beberapa tahun ini perubahan kampung halaman sangat besar."
        )
    ),

    Exercise(
        id = "u124_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "风 太大 把 路边的 树吹 斜了。",
        targetPinyin = "Fēng tàidà bǎ lùbiānde shùchuī xiéle.",
        targetTranslation = "Angin terlalu kencang meniup pohon di pinggir jalan hingga miring.",
        correctAnswer = "Angin terlalu kencang meniup pohon di pinggir jalan hingga miring.",
        illustrationRes = 0,
        audioToSpeak = "风太大把路边的树吹斜了。",
        options = listOf(
            "Angin terlalu kencang meniup pohon di pinggir jalan hingga miring.",
            "Saya akan segera kembali.",
            "Lukisan di dinding tergantung miring.",
            "Mendengar bel, para siswa segera masuk kelas."
        )
    ),

    Exercise(
        id = "u124_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar bel, para siswa segera masuk kelas.",
        targetHanzi = "听到 铃声 学生们 立刻 进 教室。",
        targetPinyin = "Tīngdào língshēng xuéshengmen lìkè jìn jiàoshì.",
        wordChips = listOf("进:jìn", "立刻:lìkè", "教室。:jiàoshì.", "听到:Tīngdào", "学生们:xuéshengmen", "铃声:língshēng"),
        correctAnswer = "听到,铃声,学生们,立刻,进,教室。",
        illustrationRes = 0,
        audioToSpeak = "听到铃声学生们立刻进教室。"
    ),

    Exercise(
        id = "u124_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin terlalu kencang meniup pohon di pinggir jalan hingga miring.",
        targetHanzi = "风 太大 把 路边的 树吹 斜了。",
        targetPinyin = "Fēng tàidà bǎ lùbiānde shùchuī xiéle.",
        wordChips = listOf("把:bǎ", "太大:tàidà", "斜了。:xiéle.", "风:Fēng", "树吹:shùchuī", "路边的:lùbiānde"),
        correctAnswer = "风,太大,把,路边的,树吹,斜了。",
        audioToSpeak = "风太大把路边的树吹斜了。"
    )
)
