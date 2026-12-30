package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab199Stage4Part1Exercises = listOf(
    Exercise(
        id = "u199_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们应该理性地看待失败",
        targetPinyin = "Wǒmen yīnggāi lǐxìng de kàndài shībài",
        targetTranslation = "Kita harus menyikapi kegagalan secara rasional.",
        dialogueSpeakerText = "真正的强者不断超越自己",
        dialogueSpeakerPinyin = "Zhēnzhèng de qiángzhě búduàn chāoyuè zìjǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("地:de", "失败:shībài", "理性:lǐxìng", "看待:kàndài", "应该:yīnggāi", "我们:Wǒmen"),
        correctAnswer = "我们,应该,理性,地,看待,失败",
        audioToSpeak = "我们应该理性地看待失败"
    ),
    Exercise(
        id = "u199_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "真正的强者不断超越自己",
        targetPinyin = "Zhēnzhèng de qiángzhě búduàn chāoyuè zìjǐ",
        targetTranslation = "Orang kuat sejati terus melampaui dirinya sendiri.",
        dialogueSpeakerText = "我们应该理性地看待失败",
        dialogueSpeakerPinyin = "Wǒmen yīnggāi lǐxìng de kàndài shībài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("超越:chāoyuè", "的:de", "强者:qiángzhě", "真正:Zhēnzhèng", "自己:zìjǐ", "不断:búduàn"),
        correctAnswer = "真正,的,强者,不断,超越,自己",
        audioToSpeak = "真正的强者不断超越自己"
    ),
    Exercise(
        id = "u199_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们应该理性地看待失败",
        targetPinyin = "Wǒmen yīnggāi lǐxìng de kàndài shībài",
        targetTranslation = "Kita harus menyikapi kegagalan secara rasional.",
        sentenceWithBlank = "____ 应该 理性 地 看待 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "失败:shībài", "地:de", "理性:lǐxìng"),
        correctAnswer = "我们,失败",
        audioToSpeak = "我们应该理性地看待失败"
    ),
    Exercise(
        id = "u199_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "真正的强者不断超越自己",
        targetPinyin = "Zhēnzhèng de qiángzhě búduàn chāoyuè zìjǐ",
        targetTranslation = "Orang kuat sejati terus melampaui dirinya sendiri.",
        sentenceWithBlank = "____ 的 强者 不断 超越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("真正:Zhēnzhèng", "自己:zìjǐ", "超越:chāoyuè", "的:de"),
        correctAnswer = "真正,自己",
        audioToSpeak = "真正的强者不断超越自己"
    ),
    Exercise(
        id = "u199_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看待",
        targetPinyin = "kàndài",
        targetTranslation = "memandang / menyikapi",
        correctAnswer = "memandang / menyikapi",
        audioToSpeak = "看待",
        pictureOptions = listOf(
            PictureOption("u199_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u199_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u199_s4_p1_opt1_1", "memandang / menyikapi", "", R.drawable.art_tour_hotel, true),
            PictureOption("u199_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u199_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超越",
        targetPinyin = "chāoyuè",
        targetTranslation = "melampaui / mengungguli",
        correctAnswer = "melampaui / mengungguli",
        audioToSpeak = "超越",
        pictureOptions = listOf(
            PictureOption("u199_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u199_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u199_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u199_s4_p1_opt2_1", "melampaui / mengungguli", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u199_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顾问",
        targetPinyin = "gùwèn",
        targetTranslation = "konsultan / penasihat",
        correctAnswer = "konsultan / penasihat",
        audioToSpeak = "顾问",
        pictureOptions = listOf(
            PictureOption("u199_s4_p1_q3_pc1_opt4", "konsultan / penasihat", "", R.drawable.art_person_guru, true),
            PictureOption("u199_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u199_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u199_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u199_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s4_p1_m3_1", "看待", "kàndài", "memandang / menyikapi"),
            MatchPairItem("u199_s4_p1_m3_2", "超越", "chāoyuè", "melampaui / mengungguli"),
            MatchPairItem("u199_s4_p1_m3_3", "顾问", "gùwèn", "konsultan / penasihat")
        )
    ),

    Exercise(
        id = "u199_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memandang / menyikapi",
        sentenceWithBlank = "看待 (________)",
        targetHanzi = "看待",
        targetPinyin = "kàndài",
        correctAnswer = "kandai",
        keyboardKeys = listOf("k", "a", "n", "d", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "看待"
    ),

    Exercise(
        id = "u199_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melampaui / mengungguli",
        sentenceWithBlank = "超越 (________)",
        targetHanzi = "超越",
        targetPinyin = "chāoyuè",
        correctAnswer = "chaoyue",
        keyboardKeys = listOf("c", "h", "a", "o", "y", "u", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "超越"
    ),

    Exercise(
        id = "u199_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该 理性 地 看待 失败",
        targetPinyin = "Wǒmen yīnggāi lǐxìng de kàndài shībài",
        targetTranslation = "Kita harus menyikapi kegagalan secara rasional.",
        correctAnswer = "Kita harus menyikapi kegagalan secara rasional.",
        audioToSpeak = "我们应该理性地看待失败",
        options = listOf(
            "Kita harus menyikapi kegagalan secara rasional.",
            "Kami membagi tugas menjadi tiga tahap.",
            "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.",
            "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan."
        )
    ),

    Exercise(
        id = "u199_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "真正 的 强者 不断 超越 自己",
        targetPinyin = "Zhēnzhèng de qiángzhě búduàn chāoyuè zìjǐ",
        targetTranslation = "Orang kuat sejati terus melampaui dirinya sendiri.",
        correctAnswer = "Orang kuat sejati terus melampaui dirinya sendiri.",
        illustrationRes = 0,
        audioToSpeak = "真正的强者不断超越自己",
        options = listOf(
            "Orang kuat sejati terus melampaui dirinya sendiri.",
            "Bagaimana pandanganmu tentang pola kerja jarak jauh?",
            "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
            "Mengurus paspor perlu menyiapkan foto ukuran dua cun."
        )
    ),

    Exercise(
        id = "u199_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menyikapi kegagalan secara rasional.",
        targetHanzi = "我们 应该 理性 地 看待 失败",
        targetPinyin = "Wǒmen yīnggāi lǐxìng de kàndài shībài",
        wordChips = listOf("地:de", "失败:shībài", "理性:lǐxìng", "看待:kàndài", "应该:yīnggāi", "我们:Wǒmen"),
        correctAnswer = "我们,应该,理性,地,看待,失败",
        illustrationRes = 0,
        audioToSpeak = "我们应该理性地看待失败"
    ),

    Exercise(
        id = "u199_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang kuat sejati terus melampaui dirinya sendiri.",
        targetHanzi = "真正 的 强者 不断 超越 自己",
        targetPinyin = "Zhēnzhèng de qiángzhě búduàn chāoyuè zìjǐ",
        wordChips = listOf("超越:chāoyuè", "的:de", "强者:qiángzhě", "真正:Zhēnzhèng", "自己:zìjǐ", "不断:búduàn"),
        correctAnswer = "真正,的,强者,不断,超越,自己",
        audioToSpeak = "真正的强者不断超越自己"
    )
)

val bab199Stage4Part2Exercises = listOf(
    Exercise(
        id = "u199_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超越",
        targetPinyin = "chāoyuè",
        targetTranslation = "melampaui / mengungguli",
        correctAnswer = "melampaui / mengungguli",
        audioToSpeak = "超越",
        pictureOptions = listOf(
            PictureOption("u199_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u199_s4_p2_opt1_1", "melampaui / mengungguli", "", R.drawable.art_gram_future, true),
            PictureOption("u199_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u199_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u199_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顾问",
        targetPinyin = "gùwèn",
        targetTranslation = "konsultan / penasihat",
        correctAnswer = "konsultan / penasihat",
        audioToSpeak = "顾问",
        pictureOptions = listOf(
            PictureOption("u199_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u199_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u199_s4_p2_opt2_1", "konsultan / penasihat", "", R.drawable.art_person_guru, true),
            PictureOption("u199_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u199_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看待",
        targetPinyin = "kàndài",
        targetTranslation = "memandang / menyikapi",
        correctAnswer = "memandang / menyikapi",
        audioToSpeak = "看待",
        pictureOptions = listOf(
            PictureOption("u199_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u199_s4_p2_q3_pc1_opt1", "memandang / menyikapi", "", R.drawable.art_tour_hotel, true),
            PictureOption("u199_s4_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u199_s4_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u199_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s4_p2_m3_1", "看待", "kàndài", "memandang / menyikapi"),
            MatchPairItem("u199_s4_p2_m3_2", "超越", "chāoyuè", "melampaui / mengungguli"),
            MatchPairItem("u199_s4_p2_m3_3", "顾问", "gùwèn", "konsultan / penasihat")
        )
    ),

    Exercise(
        id = "u199_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melampaui / mengungguli",
        sentenceWithBlank = "超越 (________)",
        targetHanzi = "超越",
        targetPinyin = "chāoyuè",
        correctAnswer = "chaoyue",
        keyboardKeys = listOf("c", "h", "a", "o", "y", "u", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "超越"
    ),

    Exercise(
        id = "u199_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsultan / penasihat",
        sentenceWithBlank = "顾问 (________)",
        targetHanzi = "顾问",
        targetPinyin = "gùwèn",
        correctAnswer = "guwen",
        keyboardKeys = listOf("g", "u", "w", "e", "n", "a", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "顾问"
    ),

    Exercise(
        id = "u199_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 聘请 了 一 位 专业 法律 顾问",
        targetPinyin = "Gōngsī pìnqǐng le yí wèi zhuānyè fǎlǜ gùwèn",
        targetTranslation = "Perusahaan merekrut seorang konsultan hukum profesional.",
        correctAnswer = "Perusahaan merekrut seorang konsultan hukum profesional.",
        audioToSpeak = "公司聘请了一位专业法律顾问",
        options = listOf(
            "Perusahaan merekrut seorang konsultan hukum profesional.",
            "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.",
            "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan.",
            "Kita harus menyikapi kegagalan secara rasional."
        )
    ),

    Exercise(
        id = "u199_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 怎么 看待 远程 办公 这 种 模式",
        targetPinyin = "Nǐ zěnme kàndài yuǎnchéng bàngōng zhè zhǒng móshì",
        targetTranslation = "Bagaimana pandanganmu tentang pola kerja jarak jauh?",
        correctAnswer = "Bagaimana pandanganmu tentang pola kerja jarak jauh?",
        illustrationRes = 0,
        audioToSpeak = "你怎么看待远程办公这种模式",
        options = listOf(
            "Bagaimana pandanganmu tentang pola kerja jarak jauh?",
            "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
            "Mengurus paspor perlu menyiapkan foto ukuran dua cun.",
            "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu."
        )
    ),

    Exercise(
        id = "u199_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan merekrut seorang konsultan hukum profesional.",
        targetHanzi = "公司 聘请 了 一 位 专业 法律 顾问",
        targetPinyin = "Gōngsī pìnqǐng le yí wèi zhuānyè fǎlǜ gùwèn",
        wordChips = listOf("顾问:gùwèn", "位:wèi", "法律:fǎlǜ", "聘请:pìnqǐng", "一:yí", "公司:Gōngsī", "了:le", "专业:zhuānyè"),
        correctAnswer = "公司,聘请,了,一,位,专业,法律,顾问",
        illustrationRes = 0,
        audioToSpeak = "公司聘请了一位专业法律顾问"
    ),

    Exercise(
        id = "u199_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimana pandanganmu tentang pola kerja jarak jauh?",
        targetHanzi = "你 怎么 看待 远程 办公 这 种 模式",
        targetPinyin = "Nǐ zěnme kàndài yuǎnchéng bàngōng zhè zhǒng móshì",
        wordChips = listOf("办公:bàngōng", "模式:móshì", "这:zhè", "种:zhǒng", "远程:yuǎnchéng", "怎么:zěnme", "看待:kàndài", "你:Nǐ"),
        correctAnswer = "你,怎么,看待,远程,办公,这,种,模式",
        audioToSpeak = "你怎么看待远程办公这种模式"
    )
)
