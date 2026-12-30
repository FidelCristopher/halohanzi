package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage1Part1Exercises = listOf(
    Exercise(
        id = "u169_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥是一名公务员。",
        targetPinyin = "Gēge shì yìmíng gōngwùyuán.",
        targetTranslation = "Kakak adalah seorang pegawai negeri sipil.",
        dialogueSpeakerText = "他喜欢看政治新闻。",
        dialogueSpeakerPinyin = "Tā xǐhuan kàn zhèngzhìxīnwén.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公务员。:gōngwùyuán.", "哥哥:Gēge", "一名:yìmíng", "是:shì"),
        correctAnswer = "哥哥,是,一名,公务员。",
        audioToSpeak = "哥哥是一名公务员。"
    ),
    Exercise(
        id = "u169_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他喜欢看政治新闻。",
        targetPinyin = "Tā xǐhuan kàn zhèngzhìxīnwén.",
        targetTranslation = "Dia suka menonton berita politik.",
        dialogueSpeakerText = "哥哥是一名公务员。",
        dialogueSpeakerPinyin = "Gēge shì yìmíng gōngwùyuán.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("政治新闻。:zhèngzhìxīnwén.", "喜欢:xǐhuan", "看:kàn", "他:Tā"),
        correctAnswer = "他,喜欢,看,政治新闻。",
        audioToSpeak = "他喜欢看政治新闻。"
    ),
    Exercise(
        id = "u169_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥是一名公务员。",
        targetPinyin = "Gēge shì yìmíng gōngwùyuán.",
        targetTranslation = "Kakak adalah seorang pegawai negeri sipil.",
        sentenceWithBlank = "____ 是 一名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "公务员。:gōngwùyuán.", "一名:yìmíng", "是:shì"),
        correctAnswer = "哥哥,公务员。",
        audioToSpeak = "哥哥是一名公务员。"
    ),
    Exercise(
        id = "u169_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他喜欢看政治新闻。",
        targetPinyin = "Tā xǐhuan kàn zhèngzhìxīnwén.",
        targetTranslation = "Dia suka menonton berita politik.",
        sentenceWithBlank = "____ 喜欢 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "政治新闻。:zhèngzhìxīnwén.", "喜欢:xǐhuan", "看:kàn"),
        correctAnswer = "他,政治新闻。",
        audioToSpeak = "他喜欢看政治新闻。"
    ),
    Exercise(
        id = "u169_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政府",
        targetPinyin = "zhèngfǔ",
        targetTranslation = "Pemerintah",
        correctAnswer = "Pemerintah",
        audioToSpeak = "政府",
        pictureOptions = listOf(
            PictureOption("u169_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u169_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u169_s1_p1_opt1_1", "Pemerintah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u169_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u169_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政治",
        targetPinyin = "zhèngzhì",
        targetTranslation = "Politik",
        correctAnswer = "Politik",
        audioToSpeak = "政治",
        pictureOptions = listOf(
            PictureOption("u169_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u169_s1_p1_opt2_1", "Politik", "", R.drawable.art_med_healthy, true),
            PictureOption("u169_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u169_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u169_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公务员",
        targetPinyin = "gōngwùyuán",
        targetTranslation = "Pegawai negeri sipil",
        correctAnswer = "Pegawai negeri sipil",
        audioToSpeak = "公务员",
        pictureOptions = listOf(
            PictureOption("u169_s1_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s1_p1_q3_pc1_opt1", "Pegawai negeri sipil", "", R.drawable.art_rel_care, true),
            PictureOption("u169_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u169_s1_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u169_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s1_p1_m3_1", "政府", "zhèngfǔ", "Pemerintah"),
            MatchPairItem("u169_s1_p1_m3_2", "政治", "zhèngzhì", "Politik"),
            MatchPairItem("u169_s1_p1_m3_3", "公务员", "gōngwùyuán", "Pegawai negeri sipil")
        )
    ),

    Exercise(
        id = "u169_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemerintah",
        sentenceWithBlank = "政府 (________)",
        targetHanzi = "政府",
        targetPinyin = "zhèngfǔ",
        correctAnswer = "zhengfu",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "f", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "政府"
    ),

    Exercise(
        id = "u169_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Politik",
        sentenceWithBlank = "政治 (________)",
        targetHanzi = "政治",
        targetPinyin = "zhèngzhì",
        correctAnswer = "zhengzhi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "i", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "政治"
    ),

    Exercise(
        id = "u169_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 是 一名 公务员。",
        targetPinyin = "Gēge shì yìmíng gōngwùyuán.",
        targetTranslation = "Kakak adalah seorang pegawai negeri sipil.",
        correctAnswer = "Kakak adalah seorang pegawai negeri sipil.",
        audioToSpeak = "哥哥是一名公务员。",
        options = listOf(
            "Kakak adalah seorang pegawai negeri sipil.",
            "Rakyat di sini sangat ramah.",
            "Banyak warga kota datang ke taman.",
            "Lagu ini sangat disukai masyarakat umum."
        )
    ),

    Exercise(
        id = "u169_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 喜欢 看 政治新闻。",
        targetPinyin = "Tā xǐhuan kàn zhèngzhìxīnwén.",
        targetTranslation = "Dia suka menonton berita politik.",
        correctAnswer = "Dia suka menonton berita politik.",
        illustrationRes = 0,
        audioToSpeak = "他喜欢看政治新闻。",
        options = listOf(
            "Dia suka menonton berita politik.",
            "Lagu ini sangat disukai masyarakat umum.",
            "Sekarang kehidupan rakyat semakin baik.",
            "Kita harus menyempurnakan metode."
        )
    ),

    Exercise(
        id = "u169_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak adalah seorang pegawai negeri sipil.",
        targetHanzi = "哥哥 是 一名 公务员。",
        targetPinyin = "Gēge shì yìmíng gōngwùyuán.",
        wordChips = listOf("公务员。:gōngwùyuán.", "哥哥:Gēge", "一名:yìmíng", "是:shì"),
        correctAnswer = "哥哥,是,一名,公务员。",
        illustrationRes = 0,
        audioToSpeak = "哥哥是一名公务员。"
    ),

    Exercise(
        id = "u169_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia suka menonton berita politik.",
        targetHanzi = "他 喜欢 看 政治新闻。",
        targetPinyin = "Tā xǐhuan kàn zhèngzhìxīnwén.",
        wordChips = listOf("政治新闻。:zhèngzhìxīnwén.", "喜欢:xǐhuan", "看:kàn", "他:Tā"),
        correctAnswer = "他,喜欢,看,政治新闻。",
        audioToSpeak = "他喜欢看政治新闻。"
    )
)

val bab169Stage1Part2Exercises = listOf(
    Exercise(
        id = "u169_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政治",
        targetPinyin = "zhèngzhì",
        targetTranslation = "Politik",
        correctAnswer = "Politik",
        audioToSpeak = "政治",
        pictureOptions = listOf(
            PictureOption("u169_s1_p2_opt1_1", "Politik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u169_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u169_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u169_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u169_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公务员",
        targetPinyin = "gōngwùyuán",
        targetTranslation = "Pegawai negeri sipil",
        correctAnswer = "Pegawai negeri sipil",
        audioToSpeak = "公务员",
        pictureOptions = listOf(
            PictureOption("u169_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u169_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u169_s1_p2_opt2_1", "Pegawai negeri sipil", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u169_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政府",
        targetPinyin = "zhèngfǔ",
        targetTranslation = "Pemerintah",
        correctAnswer = "Pemerintah",
        audioToSpeak = "政府",
        pictureOptions = listOf(
            PictureOption("u169_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u169_s1_p2_q3_pc1_opt3", "Pemerintah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u169_s1_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u169_s1_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u169_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s1_p2_m3_1", "政府", "zhèngfǔ", "Pemerintah"),
            MatchPairItem("u169_s1_p2_m3_2", "政治", "zhèngzhì", "Politik"),
            MatchPairItem("u169_s1_p2_m3_3", "公务员", "gōngwùyuán", "Pegawai negeri sipil")
        )
    ),

    Exercise(
        id = "u169_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Politik",
        sentenceWithBlank = "政治 (________)",
        targetHanzi = "政治",
        targetPinyin = "zhèngzhì",
        correctAnswer = "zhengzhi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "i", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "政治"
    ),

    Exercise(
        id = "u169_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pegawai negeri sipil",
        sentenceWithBlank = "公务员 (________)",
        targetHanzi = "公务员",
        targetPinyin = "gōngwùyuán",
        correctAnswer = "gongwuyuan",
        keyboardKeys = listOf("g", "o", "n", "w", "u", "y", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "公务员"
    ),

    Exercise(
        id = "u169_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "政府 为 大家 建 了 新路。",
        targetPinyin = "Zhèngfǔ wèi dàjiā jiàn le xīnlù.",
        targetTranslation = "Pemerintah membangun jalan baru untuk semua orang.",
        correctAnswer = "Pemerintah membangun jalan baru untuk semua orang.",
        audioToSpeak = "政府为大家建了新路。",
        options = listOf(
            "Pemerintah membangun jalan baru untuk semua orang.",
            "Banyak warga kota datang ke taman.",
            "Lagu ini sangat disukai masyarakat umum.",
            "Sekarang kehidupan rakyat semakin baik."
        )
    ),

    Exercise(
        id = "u169_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 明年 想 考 公务员。",
        targetPinyin = "Jiějie míngnián xiǎng kǎo gōngwùyuán.",
        targetTranslation = "Kakak perempuan tahun depan ingin ikut ujian PNS.",
        correctAnswer = "Kakak perempuan tahun depan ingin ikut ujian PNS.",
        illustrationRes = 0,
        audioToSpeak = "姐姐明年想考公务员。",
        options = listOf(
            "Kakak perempuan tahun depan ingin ikut ujian PNS.",
            "Sekarang kehidupan rakyat semakin baik.",
            "Kita harus menyempurnakan metode.",
            "Lingkungan di sini sudah membaik."
        )
    ),

    Exercise(
        id = "u169_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemerintah membangun jalan baru untuk semua orang.",
        targetHanzi = "政府 为 大家 建 了 新路。",
        targetPinyin = "Zhèngfǔ wèi dàjiā jiàn le xīnlù.",
        wordChips = listOf("新路。:xīnlù.", "了:le", "大家:dàjiā", "政府:Zhèngfǔ", "为:wèi", "建:jiàn"),
        correctAnswer = "政府,为,大家,建,了,新路。",
        illustrationRes = 0,
        audioToSpeak = "政府为大家建了新路。"
    ),

    Exercise(
        id = "u169_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan tahun depan ingin ikut ujian PNS.",
        targetHanzi = "姐姐 明年 想 考 公务员。",
        targetPinyin = "Jiějie míngnián xiǎng kǎo gōngwùyuán.",
        wordChips = listOf("想:xiǎng", "姐姐:Jiějie", "公务员。:gōngwùyuán.", "考:kǎo", "明年:míngnián"),
        correctAnswer = "姐姐,明年,想,考,公务员。",
        audioToSpeak = "姐姐明年想考公务员。"
    )
)
