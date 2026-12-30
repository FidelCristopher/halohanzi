package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage2Part1Exercises = listOf(
    Exercise(
        id = "u180_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这份菜量很大。",
        targetPinyin = "Zhèfèn cài liàng hěn dà.",
        targetTranslation = "Porsi masakan ini sangat banyak.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这份:Zhèfèn", "量:liàng", "菜:cài", "很:hěn", "大。:dà."),
        correctAnswer = "这份,菜,量,很,大。",
        audioToSpeak = "这份菜量很大。"
    ),
    Exercise(
        id = "u180_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请看看这张单。",
        targetPinyin = "Qǐng kànkan zhè zhāng dān.",
        targetTranslation = "Silakan lihat daftar ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "单。:dān.", "这:zhè", "张:zhāng", "看看:kànkan"),
        correctAnswer = "请,看看,这,张,单。",
        audioToSpeak = "请看看这张单。"
    ),
    Exercise(
        id = "u180_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这份菜量很大。",
        targetPinyin = "Zhèfèn cài liàng hěn dà.",
        targetTranslation = "Porsi masakan ini sangat banyak.",
        sentenceWithBlank = "____ 菜 量 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这份:Zhèfèn", "大。:dà.", "量:liàng", "菜:cài"),
        correctAnswer = "这份,大。",
        audioToSpeak = "这份菜量很大。"
    ),
    Exercise(
        id = "u180_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请看看这张单。",
        targetPinyin = "Qǐng kànkan zhè zhāng dān.",
        targetTranslation = "Silakan lihat daftar ini.",
        sentenceWithBlank = "____ 看看 这 张 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "单。:dān.", "这:zhè", "张:zhāng"),
        correctAnswer = "请,单。",
        audioToSpeak = "请看看这张单。"
    ),
    Exercise(
        id = "u180_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "量",
        targetPinyin = "liàng",
        targetTranslation = "jumlah, kuantitas",
        correctAnswer = "jumlah, kuantitas",
        audioToSpeak = "量",
        pictureOptions = listOf(
            PictureOption("u180_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u180_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u180_s2_p1_opt1_1", "jumlah, kuantitas", "", R.drawable.art_body_height, true),
            PictureOption("u180_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u180_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总数",
        targetPinyin = "zǒngshù",
        targetTranslation = "jumlah total",
        correctAnswer = "jumlah total",
        audioToSpeak = "总数",
        pictureOptions = listOf(
            PictureOption("u180_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u180_s2_p1_opt2_1", "jumlah total", "", R.drawable.art_work_gentleman, true),
            PictureOption("u180_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u180_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u180_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单",
        targetPinyin = "dān",
        targetTranslation = "tunggal",
        correctAnswer = "tunggal",
        audioToSpeak = "单",
        pictureOptions = listOf(
            PictureOption("u180_s2_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u180_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u180_s2_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u180_s2_p1_q3_pc1_opt4", "tunggal", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u180_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s2_p1_m3_1", "量", "liàng", "jumlah, kuantitas"),
            MatchPairItem("u180_s2_p1_m3_2", "总数", "zǒngshù", "jumlah total"),
            MatchPairItem("u180_s2_p1_m3_3", "单", "dān", "tunggal")
        )
    ),

    Exercise(
        id = "u180_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah, kuantitas",
        sentenceWithBlank = "量 (________)",
        targetHanzi = "量",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "量"
    ),

    Exercise(
        id = "u180_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah total",
        sentenceWithBlank = "总数 (________)",
        targetHanzi = "总数",
        targetPinyin = "zǒngshù",
        correctAnswer = "zongshu",
        keyboardKeys = listOf("z", "o", "n", "g", "s", "h", "u", "a", "e", "i", "t", "l"),
        audioToSpeak = "总数"
    ),

    Exercise(
        id = "u180_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 菜 量 很 大。",
        targetPinyin = "Zhèfèn cài liàng hěn dà.",
        targetTranslation = "Porsi masakan ini sangat banyak.",
        correctAnswer = "Porsi masakan ini sangat banyak.",
        audioToSpeak = "这份菜量很大。",
        options = listOf(
            "Porsi masakan ini sangat banyak.",
            "Jumlah total siswa di kelas kami adalah tiga puluh.",
            "Arti kata ini sangat tunggal.",
            "Sekelompok anak sedang bermain."
        )
    ),

    Exercise(
        id = "u180_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 看看 这 张 单。",
        targetPinyin = "Qǐng kànkan zhè zhāng dān.",
        targetTranslation = "Silakan lihat daftar ini.",
        correctAnswer = "Silakan lihat daftar ini.",
        illustrationRes = 0,
        audioToSpeak = "请看看这张单。",
        options = listOf(
            "Silakan lihat daftar ini.",
            "Kelompok buah ini sangat segar.",
            "Rombongan anak muda itu sedang bermain basket.",
            "Sekolah baru membeli sekumpulan komputer."
        )
    ),

    Exercise(
        id = "u180_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Porsi masakan ini sangat banyak.",
        targetHanzi = "这份 菜 量 很 大。",
        targetPinyin = "Zhèfèn cài liàng hěn dà.",
        wordChips = listOf("这份:Zhèfèn", "量:liàng", "菜:cài", "很:hěn", "大。:dà."),
        correctAnswer = "这份,菜,量,很,大。",
        illustrationRes = 0,
        audioToSpeak = "这份菜量很大。"
    ),

    Exercise(
        id = "u180_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan lihat daftar ini.",
        targetHanzi = "请 看看 这 张 单。",
        targetPinyin = "Qǐng kànkan zhè zhāng dān.",
        wordChips = listOf("请:Qǐng", "单。:dān.", "这:zhè", "张:zhāng", "看看:kànkan"),
        correctAnswer = "请,看看,这,张,单。",
        audioToSpeak = "请看看这张单。"
    )
)

val bab180Stage2Part2Exercises = listOf(
    Exercise(
        id = "u180_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总数",
        targetPinyin = "zǒngshù",
        targetTranslation = "jumlah total",
        correctAnswer = "jumlah total",
        audioToSpeak = "总数",
        pictureOptions = listOf(
            PictureOption("u180_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u180_s2_p2_opt1_1", "jumlah total", "", R.drawable.art_work_gentleman, true),
            PictureOption("u180_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u180_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u180_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单",
        targetPinyin = "dān",
        targetTranslation = "tunggal",
        correctAnswer = "tunggal",
        audioToSpeak = "单",
        pictureOptions = listOf(
            PictureOption("u180_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u180_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u180_s2_p2_opt2_1", "tunggal", "", R.drawable.art_edu_notebook, true),
            PictureOption("u180_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u180_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "量",
        targetPinyin = "liàng",
        targetTranslation = "jumlah, kuantitas",
        correctAnswer = "jumlah, kuantitas",
        audioToSpeak = "量",
        pictureOptions = listOf(
            PictureOption("u180_s2_p2_q3_pc1_opt1", "jumlah, kuantitas", "", R.drawable.art_body_height, true),
            PictureOption("u180_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u180_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u180_s2_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u180_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s2_p2_m3_1", "量", "liàng", "jumlah, kuantitas"),
            MatchPairItem("u180_s2_p2_m3_2", "总数", "zǒngshù", "jumlah total"),
            MatchPairItem("u180_s2_p2_m3_3", "单", "dān", "tunggal")
        )
    ),

    Exercise(
        id = "u180_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah total",
        sentenceWithBlank = "总数 (________)",
        targetHanzi = "总数",
        targetPinyin = "zǒngshù",
        correctAnswer = "zongshu",
        keyboardKeys = listOf("z", "o", "n", "g", "s", "h", "u", "a", "e", "i", "t", "l"),
        audioToSpeak = "总数"
    ),

    Exercise(
        id = "u180_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tunggal",
        sentenceWithBlank = "单 (________)",
        targetHanzi = "单",
        targetPinyin = "dān",
        correctAnswer = "dan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "单"
    ),

    Exercise(
        id = "u180_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班的 学生 总数 是 三十。",
        targetPinyin = "Wǒmen bānde xuésheng zǒngshù shì sānshí.",
        targetTranslation = "Jumlah total siswa di kelas kami adalah tiga puluh.",
        correctAnswer = "Jumlah total siswa di kelas kami adalah tiga puluh.",
        audioToSpeak = "我们班的学生总数是三十。",
        options = listOf(
            "Jumlah total siswa di kelas kami adalah tiga puluh.",
            "Arti kata ini sangat tunggal.",
            "Sekelompok anak sedang bermain.",
            "Kelompok buah ini sangat segar."
        )
    ),

    Exercise(
        id = "u180_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 词 的 意思 很 单。",
        targetPinyin = "Zhègè cí de yìsi hěn dān.",
        targetTranslation = "Arti kata ini sangat tunggal.",
        correctAnswer = "Arti kata ini sangat tunggal.",
        illustrationRes = 0,
        audioToSpeak = "这个词的意思很单。",
        options = listOf(
            "Arti kata ini sangat tunggal.",
            "Rombongan anak muda itu sedang bermain basket.",
            "Sekolah baru membeli sekumpulan komputer.",
            "Saya membeli satu stel pakaian."
        )
    ),

    Exercise(
        id = "u180_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumlah total siswa di kelas kami adalah tiga puluh.",
        targetHanzi = "我们 班的 学生 总数 是 三十。",
        targetPinyin = "Wǒmen bānde xuésheng zǒngshù shì sānshí.",
        wordChips = listOf("学生:xuésheng", "我们:Wǒmen", "班的:bānde", "是:shì", "三十。:sānshí.", "总数:zǒngshù"),
        correctAnswer = "我们,班的,学生,总数,是,三十。",
        illustrationRes = 0,
        audioToSpeak = "我们班的学生总数是三十。"
    ),

    Exercise(
        id = "u180_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Arti kata ini sangat tunggal.",
        targetHanzi = "这个 词 的 意思 很 单。",
        targetPinyin = "Zhègè cí de yìsi hěn dān.",
        wordChips = listOf("很:hěn", "的:de", "单。:dān.", "意思:yìsi", "这个:Zhègè", "词:cí"),
        correctAnswer = "这个,词,的,意思,很,单。",
        audioToSpeak = "这个词的意思很单。"
    )
)
