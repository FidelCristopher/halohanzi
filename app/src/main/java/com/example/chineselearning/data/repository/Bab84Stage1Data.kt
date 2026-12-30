package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage1Part1Exercises = listOf(
    Exercise(
        id = "u84_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我住在市区。",
        targetPinyin = "Wǒ zhù zài shìqū.",
        targetTranslation = "Saya tinggal di pusat kota.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("住:zhù", "在:zài", "我:Wǒ", "市区。:shìqū."),
        correctAnswer = "我,住,在,市区。",
        audioToSpeak = "我住在市区。"
    ),
    Exercise(
        id = "u84_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "郊区的空气很好。",
        targetPinyin = "Jiāoqū de kōngqì hěn hǎo.",
        targetTranslation = "Udara di pinggiran kota sangat segar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("空气:kōngqì", "的:de", "郊区:Jiāoqū", "好。:hǎo.", "很:hěn"),
        correctAnswer = "郊区,的,空气,很,好。",
        audioToSpeak = "郊区的空气很好。"
    ),
    Exercise(
        id = "u84_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我住在市区。",
        targetPinyin = "Wǒ zhù zài shìqū.",
        targetTranslation = "Saya tinggal di pusat kota.",
        sentenceWithBlank = "____ 住 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "市区。:shìqū.", "住:zhù", "在:zài"),
        correctAnswer = "我,市区。",
        audioToSpeak = "我住在市区。"
    ),
    Exercise(
        id = "u84_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "郊区的空气很好。",
        targetPinyin = "Jiāoqū de kōngqì hěn hǎo.",
        targetTranslation = "Udara di pinggiran kota sangat segar.",
        sentenceWithBlank = "____ 的 空气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("郊区:Jiāoqū", "好。:hǎo.", "空气:kōngqì", "的:de"),
        correctAnswer = "郊区,好。",
        audioToSpeak = "郊区的空气很好。"
    ),
    Exercise(
        id = "u84_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城",
        targetPinyin = "chéng",
        targetTranslation = "Kota",
        correctAnswer = "Kota",
        audioToSpeak = "城",
        pictureOptions = listOf(
            PictureOption("u84_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u84_s1_p1_opt1_1", "Kota", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u84_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u84_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市区",
        targetPinyin = "shìqū",
        targetTranslation = "Pusat kota",
        correctAnswer = "Pusat kota",
        audioToSpeak = "市区",
        pictureOptions = listOf(
            PictureOption("u84_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u84_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u84_s1_p1_opt2_1", "Pusat kota", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u84_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "郊区",
        targetPinyin = "jiāoqū",
        targetTranslation = "Pinggiran kota",
        correctAnswer = "Pinggiran kota",
        audioToSpeak = "郊区",
        pictureOptions = listOf(
            PictureOption("u84_s1_p1_q3_pc1_opt2", "Pinggiran kota", "", R.drawable.art_work_clipboard, true),
            PictureOption("u84_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u84_s1_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u84_s1_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u84_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s1_p1_m3_1", "城", "chéng", "Kota"),
            MatchPairItem("u84_s1_p1_m3_2", "市区", "shìqū", "Pusat kota"),
            MatchPairItem("u84_s1_p1_m3_3", "郊区", "jiāoqū", "Pinggiran kota")
        )
    ),

    Exercise(
        id = "u84_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kota",
        sentenceWithBlank = "城 (________)",
        targetHanzi = "城",
        targetPinyin = "chéng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "城"
    ),

    Exercise(
        id = "u84_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pusat kota",
        sentenceWithBlank = "市区 (________)",
        targetHanzi = "市区",
        targetPinyin = "shìqū",
        correctAnswer = "shiqu",
        keyboardKeys = listOf("s", "h", "i", "q", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "市区"
    ),

    Exercise(
        id = "u84_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 住 在 市区。",
        targetPinyin = "Wǒ zhù zài shìqū.",
        targetTranslation = "Saya tinggal di pusat kota.",
        correctAnswer = "Saya tinggal di pusat kota.",
        audioToSpeak = "我住在市区。",
        options = listOf(
            "Saya tinggal di pusat kota.",
            "Ibu sedang memasak di dapur.",
            "Di halaman rumah ada banyak bunga.",
            "Nenek tinggal di sebuah desa yang indah."
        )
    ),

    Exercise(
        id = "u84_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "郊区 的 空气 很 好。",
        targetPinyin = "Jiāoqū de kōngqì hěn hǎo.",
        targetTranslation = "Udara di pinggiran kota sangat segar.",
        correctAnswer = "Udara di pinggiran kota sangat segar.",
        illustrationRes = 0,
        audioToSpeak = "郊区的空气很好。",
        options = listOf(
            "Udara di pinggiran kota sangat segar.",
            "Nenek tinggal di sebuah desa yang indah.",
            "Anjing kecil sedang berlari gembira di halaman rumah.",
            "Tolong buka jendelanya ya."
        )
    ),

    Exercise(
        id = "u84_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tinggal di pusat kota.",
        targetHanzi = "我 住 在 市区。",
        targetPinyin = "Wǒ zhù zài shìqū.",
        wordChips = listOf("住:zhù", "在:zài", "我:Wǒ", "市区。:shìqū."),
        correctAnswer = "我,住,在,市区。",
        illustrationRes = 0,
        audioToSpeak = "我住在市区。"
    ),

    Exercise(
        id = "u84_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Udara di pinggiran kota sangat segar.",
        targetHanzi = "郊区 的 空气 很 好。",
        targetPinyin = "Jiāoqū de kōngqì hěn hǎo.",
        wordChips = listOf("空气:kōngqì", "的:de", "郊区:Jiāoqū", "好。:hǎo.", "很:hěn"),
        correctAnswer = "郊区,的,空气,很,好。",
        audioToSpeak = "郊区的空气很好。"
    )
)

val bab84Stage1Part2Exercises = listOf(
    Exercise(
        id = "u84_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市区",
        targetPinyin = "shìqū",
        targetTranslation = "Pusat kota",
        correctAnswer = "Pusat kota",
        audioToSpeak = "市区",
        pictureOptions = listOf(
            PictureOption("u84_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u84_s1_p2_opt1_1", "Pusat kota", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u84_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u84_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "郊区",
        targetPinyin = "jiāoqū",
        targetTranslation = "Pinggiran kota",
        correctAnswer = "Pinggiran kota",
        audioToSpeak = "郊区",
        pictureOptions = listOf(
            PictureOption("u84_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u84_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u84_s1_p2_opt2_1", "Pinggiran kota", "", R.drawable.art_work_clipboard, true),
            PictureOption("u84_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u84_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城",
        targetPinyin = "chéng",
        targetTranslation = "Kota",
        correctAnswer = "Kota",
        audioToSpeak = "城",
        pictureOptions = listOf(
            PictureOption("u84_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u84_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u84_s1_p2_q3_pc1_opt3", "Kota", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u84_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s1_p2_m3_1", "城", "chéng", "Kota"),
            MatchPairItem("u84_s1_p2_m3_2", "市区", "shìqū", "Pusat kota"),
            MatchPairItem("u84_s1_p2_m3_3", "郊区", "jiāoqū", "Pinggiran kota")
        )
    ),

    Exercise(
        id = "u84_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pusat kota",
        sentenceWithBlank = "市区 (________)",
        targetHanzi = "市区",
        targetPinyin = "shìqū",
        correctAnswer = "shiqu",
        keyboardKeys = listOf("s", "h", "i", "q", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "市区"
    ),

    Exercise(
        id = "u84_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pinggiran kota",
        sentenceWithBlank = "郊区 (________)",
        targetHanzi = "郊区",
        targetPinyin = "jiāoqū",
        correctAnswer = "jiaoqu",
        keyboardKeys = listOf("j", "i", "a", "o", "q", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "郊区"
    ),

    Exercise(
        id = "u84_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 古城 有 很长 的 历史。",
        targetPinyin = "Zhèzuò gǔchéng yǒu hěncháng de lìshǐ.",
        targetTranslation = "Kota tua ini memiliki sejarah yang sangat panjang.",
        correctAnswer = "Kota tua ini memiliki sejarah yang sangat panjang.",
        audioToSpeak = "这座古城有很长的历史。",
        options = listOf(
            "Kota tua ini memiliki sejarah yang sangat panjang.",
            "Di halaman rumah ada banyak bunga.",
            "Nenek tinggal di sebuah desa yang indah.",
            "Anjing kecil sedang berlari gembira di halaman rumah."
        )
    ),

    Exercise(
        id = "u84_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我们 喜欢 去 郊区 玩。",
        targetPinyin = "Zhōumò wǒmen xǐhuan qù jiāoqū wán.",
        targetTranslation = "Akhir pekan kami suka pergi bermain ke pinggiran kota.",
        correctAnswer = "Akhir pekan kami suka pergi bermain ke pinggiran kota.",
        illustrationRes = 0,
        audioToSpeak = "周末我们喜欢去郊区玩。",
        options = listOf(
            "Akhir pekan kami suka pergi bermain ke pinggiran kota.",
            "Anjing kecil sedang berlari gembira di halaman rumah.",
            "Tolong buka jendelanya ya.",
            "Pintu keluar kereta bawah tanah ada di depan."
        )
    ),

    Exercise(
        id = "u84_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota tua ini memiliki sejarah yang sangat panjang.",
        targetHanzi = "这座 古城 有 很长 的 历史。",
        targetPinyin = "Zhèzuò gǔchéng yǒu hěncháng de lìshǐ.",
        wordChips = listOf("这座:Zhèzuò", "很长:hěncháng", "历史。:lìshǐ.", "古城:gǔchéng", "的:de", "有:yǒu"),
        correctAnswer = "这座,古城,有,很长,的,历史。",
        illustrationRes = 0,
        audioToSpeak = "这座古城有很长的历史。"
    ),

    Exercise(
        id = "u84_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami suka pergi bermain ke pinggiran kota.",
        targetHanzi = "周末 我们 喜欢 去 郊区 玩。",
        targetPinyin = "Zhōumò wǒmen xǐhuan qù jiāoqū wán.",
        wordChips = listOf("我们:wǒmen", "郊区:jiāoqū", "玩。:wán.", "周末:Zhōumò", "去:qù", "喜欢:xǐhuan"),
        correctAnswer = "周末,我们,喜欢,去,郊区,玩。",
        audioToSpeak = "周末我们喜欢去郊区玩。"
    )
)
