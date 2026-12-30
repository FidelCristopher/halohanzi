package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab127Stage5Part1Exercises = listOf(
    Exercise(
        id = "u127_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请移一下椅子。",
        targetPinyin = "Qǐng yí yíxià yǐzi.",
        targetTranslation = "Tolong geser kursinya sebentar.",
        dialogueSpeakerText = "他们正在拍摄电影。",
        dialogueSpeakerPinyin = "Tāmen zhèngzài pāishè diànyǐng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一下:yíxià", "椅子。:yǐzi.", "请:Qǐng", "移:yí"),
        correctAnswer = "请,移,一下,椅子。",
        audioToSpeak = "请移一下椅子。"
    ),
    Exercise(
        id = "u127_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们正在拍摄电影。",
        targetPinyin = "Tāmen zhèngzài pāishè diànyǐng.",
        targetTranslation = "Mereka sedang syuting film.",
        dialogueSpeakerText = "请移一下椅子。",
        dialogueSpeakerPinyin = "Qǐng yí yíxià yǐzi.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("拍摄:pāishè", "电影。:diànyǐng.", "他们:Tāmen", "正在:zhèngzài"),
        correctAnswer = "他们,正在,拍摄,电影。",
        audioToSpeak = "他们正在拍摄电影。"
    ),
    Exercise(
        id = "u127_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请移一下椅子。",
        targetPinyin = "Qǐng yí yíxià yǐzi.",
        targetTranslation = "Tolong geser kursinya sebentar.",
        sentenceWithBlank = "____ 移 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "椅子。:yǐzi.", "一下:yíxià", "移:yí"),
        correctAnswer = "请,椅子。",
        audioToSpeak = "请移一下椅子。"
    ),
    Exercise(
        id = "u127_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们正在拍摄电影。",
        targetPinyin = "Tāmen zhèngzài pāishè diànyǐng.",
        targetTranslation = "Mereka sedang syuting film.",
        sentenceWithBlank = "____ 正在 拍摄 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "电影。:diànyǐng.", "拍摄:pāishè", "正在:zhèngzài"),
        correctAnswer = "他们,电影。",
        audioToSpeak = "他们正在拍摄电影。"
    ),
    Exercise(
        id = "u127_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "移",
        targetPinyin = "yí",
        targetTranslation = "memindahkan, bergeser",
        correctAnswer = "memindahkan, bergeser",
        audioToSpeak = "移",
        pictureOptions = listOf(
            PictureOption("u127_s5_p1_opt1_1", "memindahkan, bergeser", "", R.drawable.art_tour_passport, true),
            PictureOption("u127_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u127_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u127_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u127_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "移动",
        targetPinyin = "yídòng",
        targetTranslation = "bergerak, berpindah",
        correctAnswer = "bergerak, berpindah",
        audioToSpeak = "移动",
        pictureOptions = listOf(
            PictureOption("u127_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u127_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u127_s5_p1_opt2_1", "bergerak, berpindah", "", R.drawable.art_trans_go, true),
            PictureOption("u127_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u127_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍摄",
        targetPinyin = "pāishè",
        targetTranslation = "memotret, merekam",
        correctAnswer = "memotret, merekam",
        audioToSpeak = "拍摄",
        pictureOptions = listOf(
            PictureOption("u127_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u127_s5_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u127_s5_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u127_s5_p1_q3_pc1_opt4", "memotret, merekam", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u127_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s5_p1_m3_1", "移", "yí", "memindahkan, bergeser"),
            MatchPairItem("u127_s5_p1_m3_2", "移动", "yídòng", "bergerak, berpindah"),
            MatchPairItem("u127_s5_p1_m3_3", "拍摄", "pāishè", "memotret, merekam")
        )
    ),

    Exercise(
        id = "u127_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindahkan, bergeser",
        sentenceWithBlank = "移 (________)",
        targetHanzi = "移",
        targetPinyin = "yí",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "移"
    ),

    Exercise(
        id = "u127_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergerak, berpindah",
        sentenceWithBlank = "移动 (________)",
        targetHanzi = "移动",
        targetPinyin = "yídòng",
        correctAnswer = "yidong",
        keyboardKeys = listOf("y", "i", "d", "o", "n", "g", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "移动"
    ),

    Exercise(
        id = "u127_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 移 一下 椅子。",
        targetPinyin = "Qǐng yí yíxià yǐzi.",
        targetTranslation = "Tolong geser kursinya sebentar.",
        correctAnswer = "Tolong geser kursinya sebentar.",
        audioToSpeak = "请移一下椅子。",
        options = listOf(
            "Tolong geser kursinya sebentar.",
            "Saya menyempatkan waktu untuk menjenguk kakek.",
            "Jalan licin, jangan sampai jatuh.",
            "Dia mahir dalam lomba lompat tinggi."
        )
    ),

    Exercise(
        id = "u127_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 正在 拍摄 电影。",
        targetPinyin = "Tāmen zhèngzài pāishè diànyǐng.",
        targetTranslation = "Mereka sedang syuting film.",
        correctAnswer = "Mereka sedang syuting film.",
        illustrationRes = 0,
        audioToSpeak = "他们正在拍摄电影。",
        options = listOf(
            "Mereka sedang syuting film.",
            "Lemari ini terlalu berat, tidak bisa dipindahkan.",
            "Fotografer memotret foto pemandangan di taman.",
            "Dia sangat proaktif membantu."
        )
    ),

    Exercise(
        id = "u127_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong geser kursinya sebentar.",
        targetHanzi = "请 移 一下 椅子。",
        targetPinyin = "Qǐng yí yíxià yǐzi.",
        wordChips = listOf("一下:yíxià", "椅子。:yǐzi.", "请:Qǐng", "移:yí"),
        correctAnswer = "请,移,一下,椅子。",
        illustrationRes = 0,
        audioToSpeak = "请移一下椅子。"
    ),

    Exercise(
        id = "u127_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka sedang syuting film.",
        targetHanzi = "他们 正在 拍摄 电影。",
        targetPinyin = "Tāmen zhèngzài pāishè diànyǐng.",
        wordChips = listOf("拍摄:pāishè", "电影。:diànyǐng.", "他们:Tāmen", "正在:zhèngzài"),
        correctAnswer = "他们,正在,拍摄,电影。",
        audioToSpeak = "他们正在拍摄电影。"
    )
)

val bab127Stage5Part2Exercises = listOf(
    Exercise(
        id = "u127_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "移动",
        targetPinyin = "yídòng",
        targetTranslation = "bergerak, berpindah",
        correctAnswer = "bergerak, berpindah",
        audioToSpeak = "移动",
        pictureOptions = listOf(
            PictureOption("u127_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u127_s5_p2_opt1_1", "bergerak, berpindah", "", R.drawable.art_trans_go, true),
            PictureOption("u127_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u127_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u127_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍摄",
        targetPinyin = "pāishè",
        targetTranslation = "memotret, merekam",
        correctAnswer = "memotret, merekam",
        audioToSpeak = "拍摄",
        pictureOptions = listOf(
            PictureOption("u127_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u127_s5_p2_opt2_1", "memotret, merekam", "", R.drawable.art_digi_camera, true),
            PictureOption("u127_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u127_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u127_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "移",
        targetPinyin = "yí",
        targetTranslation = "memindahkan, bergeser",
        correctAnswer = "memindahkan, bergeser",
        audioToSpeak = "移",
        pictureOptions = listOf(
            PictureOption("u127_s5_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u127_s5_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u127_s5_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u127_s5_p2_q3_pc1_opt4", "memindahkan, bergeser", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u127_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s5_p2_m3_1", "移", "yí", "memindahkan, bergeser"),
            MatchPairItem("u127_s5_p2_m3_2", "移动", "yídòng", "bergerak, berpindah"),
            MatchPairItem("u127_s5_p2_m3_3", "拍摄", "pāishè", "memotret, merekam")
        )
    ),

    Exercise(
        id = "u127_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergerak, berpindah",
        sentenceWithBlank = "移动 (________)",
        targetHanzi = "移动",
        targetPinyin = "yídòng",
        correctAnswer = "yidong",
        keyboardKeys = listOf("y", "i", "d", "o", "n", "g", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "移动"
    ),

    Exercise(
        id = "u127_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotret, merekam",
        sentenceWithBlank = "拍摄 (________)",
        targetHanzi = "拍摄",
        targetPinyin = "pāishè",
        correctAnswer = "paishe",
        keyboardKeys = listOf("p", "a", "i", "s", "h", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "拍摄"
    ),

    Exercise(
        id = "u127_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 柜子 太 重， 无法 移动。",
        targetPinyin = "Zhègè guìzi tài zhòng, wúfǎ yídòng.",
        targetTranslation = "Lemari ini terlalu berat, tidak bisa dipindahkan.",
        correctAnswer = "Lemari ini terlalu berat, tidak bisa dipindahkan.",
        audioToSpeak = "这个柜子太重，无法移动。",
        options = listOf(
            "Lemari ini terlalu berat, tidak bisa dipindahkan.",
            "Jalan licin, jangan sampai jatuh.",
            "Dia mahir dalam lomba lompat tinggi.",
            "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak."
        )
    ),

    Exercise(
        id = "u127_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "摄影师 在 公园 拍摄 风景 照片。",
        targetPinyin = "Shèyǐngshī zài gōngyuán pāishè fēngjǐng zhàopiàn.",
        targetTranslation = "Fotografer memotret foto pemandangan di taman.",
        correctAnswer = "Fotografer memotret foto pemandangan di taman.",
        illustrationRes = 0,
        audioToSpeak = "摄影师在公园拍摄风景照片。",
        options = listOf(
            "Fotografer memotret foto pemandangan di taman.",
            "Lemari ini terlalu berat, tidak bisa dipindahkan.",
            "Dia sangat proaktif membantu.",
            "Sekolah menganjurkan perjalanan ramah lingkungan."
        )
    ),

    Exercise(
        id = "u127_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lemari ini terlalu berat, tidak bisa dipindahkan.",
        targetHanzi = "这个 柜子 太 重， 无法 移动。",
        targetPinyin = "Zhègè guìzi tài zhòng, wúfǎ yídòng.",
        wordChips = listOf("这个:Zhègè", "移动。:yídòng.", "无法:wúfǎ", "重，:zhòng,", "太:tài", "柜子:guìzi"),
        correctAnswer = "这个,柜子,太,重，,无法,移动。",
        illustrationRes = 0,
        audioToSpeak = "这个柜子太重，无法移动。"
    ),

    Exercise(
        id = "u127_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Fotografer memotret foto pemandangan di taman.",
        targetHanzi = "摄影师 在 公园 拍摄 风景 照片。",
        targetPinyin = "Shèyǐngshī zài gōngyuán pāishè fēngjǐng zhàopiàn.",
        wordChips = listOf("在:zài", "拍摄:pāishè", "公园:gōngyuán", "摄影师:Shèyǐngshī", "照片。:zhàopiàn.", "风景:fēngjǐng"),
        correctAnswer = "摄影师,在,公园,拍摄,风景,照片。",
        audioToSpeak = "摄影师在公园拍摄风景照片。"
    )
)
