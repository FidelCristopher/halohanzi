package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage2Part1Exercises = listOf(
    Exercise(
        id = "u84_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈在厨房做饭。",
        targetPinyin = "Māma zài chúfáng zuòfàn.",
        targetTranslation = "Ibu sedang memasak di dapur.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妈妈:Māma", "在:zài", "做饭。:zuòfàn.", "厨房:chúfáng"),
        correctAnswer = "妈妈,在,厨房,做饭。",
        audioToSpeak = "妈妈在厨房做饭。"
    ),
    Exercise(
        id = "u84_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "院子里有很多花。",
        targetPinyin = "Yuànzi lǐ yǒu hěnduō huā.",
        targetTranslation = "Di halaman rumah ada banyak bunga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "很多:hěnduō", "里:lǐ", "花。:huā.", "院子:Yuànzi"),
        correctAnswer = "院子,里,有,很多,花。",
        audioToSpeak = "院子里有很多花。"
    ),
    Exercise(
        id = "u84_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈在厨房做饭。",
        targetPinyin = "Māma zài chúfáng zuòfàn.",
        targetTranslation = "Ibu sedang memasak di dapur.",
        sentenceWithBlank = "____ 在 厨房 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "做饭。:zuòfàn.", "在:zài", "厨房:chúfáng"),
        correctAnswer = "妈妈,做饭。",
        audioToSpeak = "妈妈在厨房做饭。"
    ),
    Exercise(
        id = "u84_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "院子里有很多花。",
        targetPinyin = "Yuànzi lǐ yǒu hěnduō huā.",
        targetTranslation = "Di halaman rumah ada banyak bunga.",
        sentenceWithBlank = "____ 里 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("院子:Yuànzi", "花。:huā.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "院子,花。",
        audioToSpeak = "院子里有很多花。"
    ),
    Exercise(
        id = "u84_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "村",
        targetPinyin = "cūn",
        targetTranslation = "Desa",
        correctAnswer = "Desa",
        audioToSpeak = "村",
        pictureOptions = listOf(
            PictureOption("u84_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u84_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u84_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u84_s2_p1_opt1_1", "Desa", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u84_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厨房",
        targetPinyin = "chúfáng",
        targetTranslation = "Dapur",
        correctAnswer = "Dapur",
        audioToSpeak = "厨房",
        pictureOptions = listOf(
            PictureOption("u84_s2_p1_opt2_1", "Dapur", "", R.drawable.art_food_restaurant, true),
            PictureOption("u84_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u84_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u84_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u84_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "院子",
        targetPinyin = "yuànzi",
        targetTranslation = "Halaman rumah",
        correctAnswer = "Halaman rumah",
        audioToSpeak = "院子",
        pictureOptions = listOf(
            PictureOption("u84_s2_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u84_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u84_s2_p1_q3_pc1_opt2", "Halaman rumah", "", R.drawable.art_edu_school, true),
            PictureOption("u84_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u84_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s2_p1_m3_1", "村", "cūn", "Desa"),
            MatchPairItem("u84_s2_p1_m3_2", "厨房", "chúfáng", "Dapur"),
            MatchPairItem("u84_s2_p1_m3_3", "院子", "yuànzi", "Halaman rumah")
        )
    ),

    Exercise(
        id = "u84_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Desa",
        sentenceWithBlank = "村 (________)",
        targetHanzi = "村",
        targetPinyin = "cūn",
        correctAnswer = "cun",
        keyboardKeys = listOf("c", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "村"
    ),

    Exercise(
        id = "u84_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dapur",
        sentenceWithBlank = "厨房 (________)",
        targetHanzi = "厨房",
        targetPinyin = "chúfáng",
        correctAnswer = "chufang",
        keyboardKeys = listOf("c", "h", "u", "f", "a", "n", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "厨房"
    ),

    Exercise(
        id = "u84_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 在 厨房 做饭。",
        targetPinyin = "Māma zài chúfáng zuòfàn.",
        targetTranslation = "Ibu sedang memasak di dapur.",
        correctAnswer = "Ibu sedang memasak di dapur.",
        audioToSpeak = "妈妈在厨房做饭。",
        options = listOf(
            "Ibu sedang memasak di dapur.",
            "Nenek tinggal di sebuah desa yang indah.",
            "Anjing kecil sedang berlari gembira di halaman rumah.",
            "Tolong buka jendelanya ya."
        )
    ),

    Exercise(
        id = "u84_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "院子 里 有 很多 花。",
        targetPinyin = "Yuànzi lǐ yǒu hěnduō huā.",
        targetTranslation = "Di halaman rumah ada banyak bunga.",
        correctAnswer = "Di halaman rumah ada banyak bunga.",
        illustrationRes = 0,
        audioToSpeak = "院子里有很多花。",
        options = listOf(
            "Di halaman rumah ada banyak bunga.",
            "Pintu keluar kereta bawah tanah ada di depan.",
            "Di luar hujan, cepat tutup jendela ya.",
            "Silakan berjalan keluar dari pintu keluar sebelah kiri."
        )
    ),

    Exercise(
        id = "u84_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu sedang memasak di dapur.",
        targetHanzi = "妈妈 在 厨房 做饭。",
        targetPinyin = "Māma zài chúfáng zuòfàn.",
        wordChips = listOf("妈妈:Māma", "在:zài", "做饭。:zuòfàn.", "厨房:chúfáng"),
        correctAnswer = "妈妈,在,厨房,做饭。",
        illustrationRes = 0,
        audioToSpeak = "妈妈在厨房做饭。"
    ),

    Exercise(
        id = "u84_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di halaman rumah ada banyak bunga.",
        targetHanzi = "院子 里 有 很多 花。",
        targetPinyin = "Yuànzi lǐ yǒu hěnduō huā.",
        wordChips = listOf("有:yǒu", "很多:hěnduō", "里:lǐ", "花。:huā.", "院子:Yuànzi"),
        correctAnswer = "院子,里,有,很多,花。",
        audioToSpeak = "院子里有很多花。"
    )
)

val bab84Stage2Part2Exercises = listOf(
    Exercise(
        id = "u84_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厨房",
        targetPinyin = "chúfáng",
        targetTranslation = "Dapur",
        correctAnswer = "Dapur",
        audioToSpeak = "厨房",
        pictureOptions = listOf(
            PictureOption("u84_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u84_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u84_s2_p2_opt1_1", "Dapur", "", R.drawable.art_food_restaurant, true),
            PictureOption("u84_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u84_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "院子",
        targetPinyin = "yuànzi",
        targetTranslation = "Halaman rumah",
        correctAnswer = "Halaman rumah",
        audioToSpeak = "院子",
        pictureOptions = listOf(
            PictureOption("u84_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u84_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u84_s2_p2_opt2_1", "Halaman rumah", "", R.drawable.art_edu_school, true),
            PictureOption("u84_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u84_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "村",
        targetPinyin = "cūn",
        targetTranslation = "Desa",
        correctAnswer = "Desa",
        audioToSpeak = "村",
        pictureOptions = listOf(
            PictureOption("u84_s2_p2_q3_pc1_opt4", "Desa", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s2_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u84_s2_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u84_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u84_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s2_p2_m3_1", "村", "cūn", "Desa"),
            MatchPairItem("u84_s2_p2_m3_2", "厨房", "chúfáng", "Dapur"),
            MatchPairItem("u84_s2_p2_m3_3", "院子", "yuànzi", "Halaman rumah")
        )
    ),

    Exercise(
        id = "u84_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dapur",
        sentenceWithBlank = "厨房 (________)",
        targetHanzi = "厨房",
        targetPinyin = "chúfáng",
        correctAnswer = "chufang",
        keyboardKeys = listOf("c", "h", "u", "f", "a", "n", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "厨房"
    ),

    Exercise(
        id = "u84_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Halaman rumah",
        sentenceWithBlank = "院子 (________)",
        targetHanzi = "院子",
        targetPinyin = "yuànzi",
        correctAnswer = "yuanzi",
        keyboardKeys = listOf("y", "u", "a", "n", "z", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "院子"
    ),

    Exercise(
        id = "u84_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 住在 一个 美丽 的 村里。",
        targetPinyin = "Nǎinai zhùzài yígè měilì de cūnlǐ.",
        targetTranslation = "Nenek tinggal di sebuah desa yang indah.",
        correctAnswer = "Nenek tinggal di sebuah desa yang indah.",
        audioToSpeak = "奶奶住在一个美丽的村里。",
        options = listOf(
            "Nenek tinggal di sebuah desa yang indah.",
            "Anjing kecil sedang berlari gembira di halaman rumah.",
            "Tolong buka jendelanya ya.",
            "Pintu keluar kereta bawah tanah ada di depan."
        )
    ),

    Exercise(
        id = "u84_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小狗 正在 院子 里 快乐 奔跑。",
        targetPinyin = "Xiǎogǒu zhèngzài yuànzi lǐ kuàilè bēnpǎo.",
        targetTranslation = "Anjing kecil sedang berlari gembira di halaman rumah.",
        correctAnswer = "Anjing kecil sedang berlari gembira di halaman rumah.",
        illustrationRes = 0,
        audioToSpeak = "小狗正在院子里快乐奔跑。",
        options = listOf(
            "Anjing kecil sedang berlari gembira di halaman rumah.",
            "Di luar hujan, cepat tutup jendela ya.",
            "Silakan berjalan keluar dari pintu keluar sebelah kiri.",
            "Pintu masuk taman ada di sana."
        )
    ),

    Exercise(
        id = "u84_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek tinggal di sebuah desa yang indah.",
        targetHanzi = "奶奶 住在 一个 美丽 的 村里。",
        targetPinyin = "Nǎinai zhùzài yígè měilì de cūnlǐ.",
        wordChips = listOf("一个:yígè", "美丽:měilì", "住在:zhùzài", "奶奶:Nǎinai", "村里。:cūnlǐ.", "的:de"),
        correctAnswer = "奶奶,住在,一个,美丽,的,村里。",
        illustrationRes = 0,
        audioToSpeak = "奶奶住在一个美丽的村里。"
    ),

    Exercise(
        id = "u84_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anjing kecil sedang berlari gembira di halaman rumah.",
        targetHanzi = "小狗 正在 院子 里 快乐 奔跑。",
        targetPinyin = "Xiǎogǒu zhèngzài yuànzi lǐ kuàilè bēnpǎo.",
        wordChips = listOf("院子:yuànzi", "正在:zhèngzài", "奔跑。:bēnpǎo.", "小狗:Xiǎogǒu", "里:lǐ", "快乐:kuàilè"),
        correctAnswer = "小狗,正在,院子,里,快乐,奔跑。",
        audioToSpeak = "小狗正在院子里快乐奔跑。"
    )
)
