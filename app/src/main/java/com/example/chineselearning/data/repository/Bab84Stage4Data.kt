package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage4Part1Exercises = listOf(
    Exercise(
        id = "u84_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公园入口在那里。",
        targetPinyin = "Gōngyuán rùkǒu zài nàlǐ.",
        targetTranslation = "Pintu masuk taman ada di sana.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公园:Gōngyuán", "入口:rùkǒu", "在:zài", "那里。:nàlǐ."),
        correctAnswer = "公园,入口,在,那里。",
        audioToSpeak = "公园入口在那里。"
    ),
    Exercise(
        id = "u84_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请从这里入内。",
        targetPinyin = "Qǐng cóng zhèlǐ rù nèi.",
        targetTranslation = "Silakan masuk ke dalam dari sini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("入:rù", "内。:nèi.", "从:cóng", "这里:zhèlǐ", "请:Qǐng"),
        correctAnswer = "请,从,这里,入,内。",
        audioToSpeak = "请从这里入内。"
    ),
    Exercise(
        id = "u84_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公园入口在那里。",
        targetPinyin = "Gōngyuán rùkǒu zài nàlǐ.",
        targetTranslation = "Pintu masuk taman ada di sana.",
        sentenceWithBlank = "____ 入口 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公园:Gōngyuán", "那里。:nàlǐ.", "入口:rùkǒu", "在:zài"),
        correctAnswer = "公园,那里。",
        audioToSpeak = "公园入口在那里。"
    ),
    Exercise(
        id = "u84_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请从这里入内。",
        targetPinyin = "Qǐng cóng zhèlǐ rù nèi.",
        targetTranslation = "Silakan masuk ke dalam dari sini.",
        sentenceWithBlank = "____ 从 这里 入 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "内。:nèi.", "入:rù", "从:cóng"),
        correctAnswer = "请,内。",
        audioToSpeak = "请从这里入内。"
    ),
    Exercise(
        id = "u84_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入",
        targetPinyin = "rù",
        targetTranslation = "Masuk",
        correctAnswer = "Masuk",
        audioToSpeak = "入",
        pictureOptions = listOf(
            PictureOption("u84_s4_p1_opt1_1", "Masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u84_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u84_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u84_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u84_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入口",
        targetPinyin = "rùkǒu",
        targetTranslation = "Pintu masuk",
        correctAnswer = "Pintu masuk",
        audioToSpeak = "入口",
        pictureOptions = listOf(
            PictureOption("u84_s4_p1_opt2_1", "Pintu masuk", "", R.drawable.art_body_mouth, true),
            PictureOption("u84_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u84_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u84_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u84_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上门",
        targetPinyin = "shàngmén",
        targetTranslation = "Datang ke rumah",
        correctAnswer = "Datang ke rumah",
        audioToSpeak = "上门",
        pictureOptions = listOf(
            PictureOption("u84_s4_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u84_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u84_s4_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u84_s4_p1_q3_pc1_opt2", "Datang ke rumah", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u84_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s4_p1_m3_1", "入", "rù", "Masuk"),
            MatchPairItem("u84_s4_p1_m3_2", "入口", "rùkǒu", "Pintu masuk"),
            MatchPairItem("u84_s4_p1_m3_3", "上门", "shàngmén", "Datang ke rumah")
        )
    ),

    Exercise(
        id = "u84_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masuk",
        sentenceWithBlank = "入 (________)",
        targetHanzi = "入",
        targetPinyin = "rù",
        correctAnswer = "ru",
        keyboardKeys = listOf("r", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "入"
    ),

    Exercise(
        id = "u84_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pintu masuk",
        sentenceWithBlank = "入口 (________)",
        targetHanzi = "入口",
        targetPinyin = "rùkǒu",
        correctAnswer = "rukou",
        keyboardKeys = listOf("r", "u", "k", "o", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "入口"
    ),

    Exercise(
        id = "u84_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 入口 在 那里。",
        targetPinyin = "Gōngyuán rùkǒu zài nàlǐ.",
        targetTranslation = "Pintu masuk taman ada di sana.",
        correctAnswer = "Pintu masuk taman ada di sana.",
        audioToSpeak = "公园入口在那里。",
        options = listOf(
            "Pintu masuk taman ada di sana.",
            "Pintu keluar kereta bawah tanah ada di depan.",
            "Di luar hujan, cepat tutup jendela ya.",
            "Silakan berjalan keluar dari pintu keluar sebelah kiri."
        )
    ),

    Exercise(
        id = "u84_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 从 这里 入 内。",
        targetPinyin = "Qǐng cóng zhèlǐ rù nèi.",
        targetTranslation = "Silakan masuk ke dalam dari sini.",
        correctAnswer = "Silakan masuk ke dalam dari sini.",
        illustrationRes = 0,
        audioToSpeak = "请从这里入内。",
        options = listOf(
            "Silakan masuk ke dalam dari sini.",
            "Kita bertemu di bagian pintu masuk bioskop.",
            "Saya menyewa sebuah rumah.",
            "Pemilik rumah sangat baik kepada kami."
        )
    ),

    Exercise(
        id = "u84_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pintu masuk taman ada di sana.",
        targetHanzi = "公园 入口 在 那里。",
        targetPinyin = "Gōngyuán rùkǒu zài nàlǐ.",
        wordChips = listOf("公园:Gōngyuán", "入口:rùkǒu", "在:zài", "那里。:nàlǐ."),
        correctAnswer = "公园,入口,在,那里。",
        illustrationRes = 0,
        audioToSpeak = "公园入口在那里。"
    ),

    Exercise(
        id = "u84_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan masuk ke dalam dari sini.",
        targetHanzi = "请 从 这里 入 内。",
        targetPinyin = "Qǐng cóng zhèlǐ rù nèi.",
        wordChips = listOf("入:rù", "内。:nèi.", "从:cóng", "这里:zhèlǐ", "请:Qǐng"),
        correctAnswer = "请,从,这里,入,内。",
        audioToSpeak = "请从这里入内。"
    )
)

val bab84Stage4Part2Exercises = listOf(
    Exercise(
        id = "u84_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入口",
        targetPinyin = "rùkǒu",
        targetTranslation = "Pintu masuk",
        correctAnswer = "Pintu masuk",
        audioToSpeak = "入口",
        pictureOptions = listOf(
            PictureOption("u84_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u84_s4_p2_opt1_1", "Pintu masuk", "", R.drawable.art_body_mouth, true),
            PictureOption("u84_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u84_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u84_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上门",
        targetPinyin = "shàngmén",
        targetTranslation = "Datang ke rumah",
        correctAnswer = "Datang ke rumah",
        audioToSpeak = "上门",
        pictureOptions = listOf(
            PictureOption("u84_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u84_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u84_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u84_s4_p2_opt2_1", "Datang ke rumah", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u84_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入",
        targetPinyin = "rù",
        targetTranslation = "Masuk",
        correctAnswer = "Masuk",
        audioToSpeak = "入",
        pictureOptions = listOf(
            PictureOption("u84_s4_p2_q3_pc1_opt1", "Masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u84_s4_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u84_s4_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u84_s4_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u84_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s4_p2_m3_1", "入", "rù", "Masuk"),
            MatchPairItem("u84_s4_p2_m3_2", "入口", "rùkǒu", "Pintu masuk"),
            MatchPairItem("u84_s4_p2_m3_3", "上门", "shàngmén", "Datang ke rumah")
        )
    ),

    Exercise(
        id = "u84_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pintu masuk",
        sentenceWithBlank = "入口 (________)",
        targetHanzi = "入口",
        targetPinyin = "rùkǒu",
        correctAnswer = "rukou",
        keyboardKeys = listOf("r", "u", "k", "o", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "入口"
    ),

    Exercise(
        id = "u84_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Datang ke rumah",
        sentenceWithBlank = "上门 (________)",
        targetHanzi = "上门",
        targetPinyin = "shàngmén",
        correctAnswer = "shangmen",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "m", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "上门"
    ),

    Exercise(
        id = "u84_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店 可以 上门 修理 电脑。",
        targetPinyin = "Zhèjiā diàn kěyǐ shàngmén xiūlǐ diànnǎo.",
        targetTranslation = "Toko ini bisa datang ke rumah untuk memperbaiki komputer.",
        correctAnswer = "Toko ini bisa datang ke rumah untuk memperbaiki komputer.",
        audioToSpeak = "这家店可以上门修理电脑。",
        options = listOf(
            "Toko ini bisa datang ke rumah untuk memperbaiki komputer.",
            "Di luar hujan, cepat tutup jendela ya.",
            "Silakan berjalan keluar dari pintu keluar sebelah kiri.",
            "Pintu masuk taman ada di sana."
        )
    ),

    Exercise(
        id = "u84_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 在 电影院 入口 处 见面。",
        targetPinyin = "Wǒmen zài diànyǐngyuàn rùkǒu chù jiànmiàn.",
        targetTranslation = "Kita bertemu di bagian pintu masuk bioskop.",
        correctAnswer = "Kita bertemu di bagian pintu masuk bioskop.",
        illustrationRes = 0,
        audioToSpeak = "我们在电影院入口处见面。",
        options = listOf(
            "Kita bertemu di bagian pintu masuk bioskop.",
            "Saya menyewa sebuah rumah.",
            "Pemilik rumah sangat baik kepada kami.",
            "Dia punya sebuah kamar rumah yang akan disewakan."
        )
    ),

    Exercise(
        id = "u84_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini bisa datang ke rumah untuk memperbaiki komputer.",
        targetHanzi = "这家 店 可以 上门 修理 电脑。",
        targetPinyin = "Zhèjiā diàn kěyǐ shàngmén xiūlǐ diànnǎo.",
        wordChips = listOf("上门:shàngmén", "电脑。:diànnǎo.", "这家:Zhèjiā", "可以:kěyǐ", "店:diàn", "修理:xiūlǐ"),
        correctAnswer = "这家,店,可以,上门,修理,电脑。",
        illustrationRes = 0,
        audioToSpeak = "这家店可以上门修理电脑。"
    ),

    Exercise(
        id = "u84_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita bertemu di bagian pintu masuk bioskop.",
        targetHanzi = "我们 在 电影院 入口 处 见面。",
        targetPinyin = "Wǒmen zài diànyǐngyuàn rùkǒu chù jiànmiàn.",
        wordChips = listOf("在:zài", "入口:rùkǒu", "见面。:jiànmiàn.", "处:chù", "电影院:diànyǐngyuàn", "我们:Wǒmen"),
        correctAnswer = "我们,在,电影院,入口,处,见面。",
        audioToSpeak = "我们在电影院入口处见面。"
    )
)
