package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage1Part1Exercises = listOf(
    Exercise(
        id = "u153_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在计算费用。",
        targetPinyin = "Wǒ zài jìsuàn fèiyòng.",
        targetTranslation = "Saya sedang menghitung biaya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("费用。:fèiyòng.", "在:zài", "计算:jìsuàn", "我:Wǒ"),
        correctAnswer = "我,在,计算,费用。",
        audioToSpeak = "我在计算费用。"
    ),
    Exercise(
        id = "u153_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他买了新计算机。",
        targetPinyin = "Tā mǎi le xīn jìsuànjī.",
        targetTranslation = "Dia membeli komputer baru.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新:xīn", "了:le", "他:Tā", "计算机。:jìsuànjī.", "买:mǎi"),
        correctAnswer = "他,买,了,新,计算机。",
        audioToSpeak = "他买了新计算机。"
    ),
    Exercise(
        id = "u153_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在计算费用。",
        targetPinyin = "Wǒ zài jìsuàn fèiyòng.",
        targetTranslation = "Saya sedang menghitung biaya.",
        sentenceWithBlank = "____ 在 计算 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "费用。:fèiyòng.", "在:zài", "计算:jìsuàn"),
        correctAnswer = "我,费用。",
        audioToSpeak = "我在计算费用。"
    ),
    Exercise(
        id = "u153_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他买了新计算机。",
        targetPinyin = "Tā mǎi le xīn jìsuànjī.",
        targetTranslation = "Dia membeli komputer baru.",
        sentenceWithBlank = "____ 买 了 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "计算机。:jìsuànjī.", "新:xīn", "了:le"),
        correctAnswer = "他,计算机。",
        audioToSpeak = "他买了新计算机。"
    ),
    Exercise(
        id = "u153_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计算",
        targetPinyin = "jìsuàn",
        targetTranslation = "Menghitung",
        correctAnswer = "Menghitung",
        audioToSpeak = "计算",
        pictureOptions = listOf(
            PictureOption("u153_s1_p1_opt1_1", "Menghitung", "", R.drawable.art_rel_care, true),
            PictureOption("u153_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u153_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u153_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计算机",
        targetPinyin = "jìsuànjī",
        targetTranslation = "Komputer",
        correctAnswer = "Komputer",
        audioToSpeak = "计算机",
        pictureOptions = listOf(
            PictureOption("u153_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s1_p1_opt2_1", "Komputer", "", R.drawable.art_digi_internet, true),
            PictureOption("u153_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u153_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "统计",
        targetPinyin = "tǒngjì",
        targetTranslation = "Statistik / menghitung total",
        correctAnswer = "Statistik / menghitung total",
        audioToSpeak = "统计",
        pictureOptions = listOf(
            PictureOption("u153_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u153_s1_p1_q3_pc1_opt2", "Statistik / menghitung total", "", R.drawable.art_fam_home, true),
            PictureOption("u153_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u153_s1_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u153_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s1_p1_m3_1", "计算", "jìsuàn", "Menghitung"),
            MatchPairItem("u153_s1_p1_m3_2", "计算机", "jìsuànjī", "Komputer"),
            MatchPairItem("u153_s1_p1_m3_3", "统计", "tǒngjì", "Statistik / menghitung total")
        )
    ),

    Exercise(
        id = "u153_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghitung",
        sentenceWithBlank = "计算 (________)",
        targetHanzi = "计算",
        targetPinyin = "jìsuàn",
        correctAnswer = "jisuan",
        keyboardKeys = listOf("j", "i", "s", "u", "a", "n", "e", "o", "g", "h", "t", "l"),
        audioToSpeak = "计算"
    ),

    Exercise(
        id = "u153_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Komputer",
        sentenceWithBlank = "计算机 (________)",
        targetHanzi = "计算机",
        targetPinyin = "jìsuànjī",
        correctAnswer = "jisuanji",
        keyboardKeys = listOf("j", "i", "s", "u", "a", "n", "e", "o", "g", "h", "t", "l"),
        audioToSpeak = "计算机"
    ),

    Exercise(
        id = "u153_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 计算 费用。",
        targetPinyin = "Wǒ zài jìsuàn fèiyòng.",
        targetTranslation = "Saya sedang menghitung biaya.",
        correctAnswer = "Saya sedang menghitung biaya.",
        audioToSpeak = "我在计算费用。",
        options = listOf(
            "Saya sedang menghitung biaya.",
            "Proporsi pria dan wanita sangat seimbang.",
            "Kami membagi tugas secara rata.",
            "Pekerjaan dan kehidupan harus tetap seimbang."
        )
    ),

    Exercise(
        id = "u153_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 买 了 新 计算机。",
        targetPinyin = "Tā mǎi le xīn jìsuànjī.",
        targetTranslation = "Dia membeli komputer baru.",
        correctAnswer = "Dia membeli komputer baru.",
        illustrationRes = 0,
        audioToSpeak = "他买了新计算机。",
        options = listOf(
            "Dia membeli komputer baru.",
            "Pekerjaan dan kehidupan harus tetap seimbang.",
            "Suhu rata-rata musim panas di sini 30 derajat.",
            "Bayi itu sudah bisa membilang angka."
        )
    ),

    Exercise(
        id = "u153_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang menghitung biaya.",
        targetHanzi = "我 在 计算 费用。",
        targetPinyin = "Wǒ zài jìsuàn fèiyòng.",
        wordChips = listOf("费用。:fèiyòng.", "在:zài", "计算:jìsuàn", "我:Wǒ"),
        correctAnswer = "我,在,计算,费用。",
        illustrationRes = 0,
        audioToSpeak = "我在计算费用。"
    ),

    Exercise(
        id = "u153_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia membeli komputer baru.",
        targetHanzi = "他 买 了 新 计算机。",
        targetPinyin = "Tā mǎi le xīn jìsuànjī.",
        wordChips = listOf("新:xīn", "了:le", "他:Tā", "计算机。:jìsuànjī.", "买:mǎi"),
        correctAnswer = "他,买,了,新,计算机。",
        audioToSpeak = "他买了新计算机。"
    )
)

val bab153Stage1Part2Exercises = listOf(
    Exercise(
        id = "u153_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计算机",
        targetPinyin = "jìsuànjī",
        targetTranslation = "Komputer",
        correctAnswer = "Komputer",
        audioToSpeak = "计算机",
        pictureOptions = listOf(
            PictureOption("u153_s1_p2_opt1_1", "Komputer", "", R.drawable.art_digi_internet, true),
            PictureOption("u153_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u153_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u153_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u153_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "统计",
        targetPinyin = "tǒngjì",
        targetTranslation = "Statistik / menghitung total",
        correctAnswer = "Statistik / menghitung total",
        audioToSpeak = "统计",
        pictureOptions = listOf(
            PictureOption("u153_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u153_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u153_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u153_s1_p2_opt2_1", "Statistik / menghitung total", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u153_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计算",
        targetPinyin = "jìsuàn",
        targetTranslation = "Menghitung",
        correctAnswer = "Menghitung",
        audioToSpeak = "计算",
        pictureOptions = listOf(
            PictureOption("u153_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u153_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s1_p2_q3_pc1_opt4", "Menghitung", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u153_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s1_p2_m3_1", "计算", "jìsuàn", "Menghitung"),
            MatchPairItem("u153_s1_p2_m3_2", "计算机", "jìsuànjī", "Komputer"),
            MatchPairItem("u153_s1_p2_m3_3", "统计", "tǒngjì", "Statistik / menghitung total")
        )
    ),

    Exercise(
        id = "u153_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Komputer",
        sentenceWithBlank = "计算机 (________)",
        targetHanzi = "计算机",
        targetPinyin = "jìsuànjī",
        correctAnswer = "jisuanji",
        keyboardKeys = listOf("j", "i", "s", "u", "a", "n", "e", "o", "g", "h", "t", "l"),
        audioToSpeak = "计算机"
    ),

    Exercise(
        id = "u153_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Statistik / menghitung total",
        sentenceWithBlank = "统计 (________)",
        targetHanzi = "统计",
        targetPinyin = "tǒngjì",
        correctAnswer = "tongji",
        keyboardKeys = listOf("t", "o", "n", "g", "j", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "统计"
    ),

    Exercise(
        id = "u153_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 统计 一下 参加 的 人数。",
        targetPinyin = "Qǐng tǒngjì yíxià cānjiā de rénshù.",
        targetTranslation = "Tolong hitung total jumlah peserta.",
        correctAnswer = "Tolong hitung total jumlah peserta.",
        audioToSpeak = "请统计一下参加的人数。",
        options = listOf(
            "Tolong hitung total jumlah peserta.",
            "Kami membagi tugas secara rata.",
            "Pekerjaan dan kehidupan harus tetap seimbang.",
            "Suhu rata-rata musim panas di sini 30 derajat."
        )
    ),

    Exercise(
        id = "u153_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "用 计算机 处理 数据 很 方便。",
        targetPinyin = "Yòng jìsuànjī chǔlǐ shùjù hěn fāngbiàn.",
        targetTranslation = "Mengolah data dengan komputer sangat praktis.",
        correctAnswer = "Mengolah data dengan komputer sangat praktis.",
        illustrationRes = 0,
        audioToSpeak = "用计算机处理数据很方便。",
        options = listOf(
            "Mengolah data dengan komputer sangat praktis.",
            "Suhu rata-rata musim panas di sini 30 derajat.",
            "Bayi itu sudah bisa membilang angka.",
            "Di langit ada tak terhitung bintang."
        )
    ),

    Exercise(
        id = "u153_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong hitung total jumlah peserta.",
        targetHanzi = "请 统计 一下 参加 的 人数。",
        targetPinyin = "Qǐng tǒngjì yíxià cānjiā de rénshù.",
        wordChips = listOf("的:de", "一下:yíxià", "人数。:rénshù.", "统计:tǒngjì", "请:Qǐng", "参加:cānjiā"),
        correctAnswer = "请,统计,一下,参加,的,人数。",
        illustrationRes = 0,
        audioToSpeak = "请统计一下参加的人数。"
    ),

    Exercise(
        id = "u153_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengolah data dengan komputer sangat praktis.",
        targetHanzi = "用 计算机 处理 数据 很 方便。",
        targetPinyin = "Yòng jìsuànjī chǔlǐ shùjù hěn fāngbiàn.",
        wordChips = listOf("数据:shùjù", "方便。:fāngbiàn.", "处理:chǔlǐ", "很:hěn", "计算机:jìsuànjī", "用:Yòng"),
        correctAnswer = "用,计算机,处理,数据,很,方便。",
        audioToSpeak = "用计算机处理数据很方便。"
    )
)
