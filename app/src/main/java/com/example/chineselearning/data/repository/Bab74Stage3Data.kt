package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab74Stage3Part1Exercises = listOf(
    Exercise(
        id = "u74_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "减少使用塑料袋。",
        targetPinyin = "Jiǎnshǎo shǐyòng sùliào dài.",
        targetTranslation = "Kurangi penggunaan kantong plastik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("袋。:dài.", "塑料:sùliào", "减少:Jiǎnshǎo", "使用:shǐyòng"),
        correctAnswer = "减少,使用,塑料,袋。",
        audioToSpeak = "减少使用塑料袋。"
    ),
    Exercise(
        id = "u74_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "准备好材料了。",
        targetPinyin = "Zhǔnbèi hǎo cáiliào le.",
        targetTranslation = "Bahannya sudah siap.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("准备:Zhǔnbèi", "好:hǎo", "材料:cáiliào", "了。:le."),
        correctAnswer = "准备,好,材料,了。",
        audioToSpeak = "准备好材料了。"
    ),
    Exercise(
        id = "u74_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "减少使用塑料袋。",
        targetPinyin = "Jiǎnshǎo shǐyòng sùliào dài.",
        targetTranslation = "Kurangi penggunaan kantong plastik.",
        sentenceWithBlank = "____ 使用 塑料 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("减少:Jiǎnshǎo", "袋。:dài.", "塑料:sùliào", "使用:shǐyòng"),
        correctAnswer = "减少,袋。",
        audioToSpeak = "减少使用塑料袋。"
    ),
    Exercise(
        id = "u74_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "准备好材料了。",
        targetPinyin = "Zhǔnbèi hǎo cáiliào le.",
        targetTranslation = "Bahannya sudah siap.",
        sentenceWithBlank = "____ 好 材料 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("准备:Zhǔnbèi", "了。:le.", "好:hǎo", "材料:cáiliào"),
        correctAnswer = "准备,了。",
        audioToSpeak = "准备好材料了。"
    ),
    Exercise(
        id = "u74_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材料",
        targetPinyin = "cáiliào",
        targetTranslation = "Bahan / materi",
        correctAnswer = "Bahan / materi",
        audioToSpeak = "材料",
        pictureOptions = listOf(
            PictureOption("u74_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u74_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u74_s3_p1_opt1_1", "Bahan / materi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u74_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u74_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塑料",
        targetPinyin = "sùliào",
        targetTranslation = "Plastik",
        correctAnswer = "Plastik",
        audioToSpeak = "塑料",
        pictureOptions = listOf(
            PictureOption("u74_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u74_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u74_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u74_s3_p1_opt2_1", "Plastik", "", R.drawable.art_eco_recycle, true)
        )
    ),

    Exercise(
        id = "u74_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产生",
        targetPinyin = "chǎnshēng",
        targetTranslation = "Menghasilkan / muncul",
        correctAnswer = "Menghasilkan / muncul",
        audioToSpeak = "产生",
        pictureOptions = listOf(
            PictureOption("u74_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u74_s3_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u74_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u74_s3_p1_q3_pc1_opt2", "Menghasilkan / muncul", "", R.drawable.art_target_goal, true)
        )
    ),
    Exercise(
        id = "u74_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s3_p1_m3_1", "材料", "cáiliào", "Bahan / materi"),
            MatchPairItem("u74_s3_p1_m3_2", "塑料", "sùliào", "Plastik"),
            MatchPairItem("u74_s3_p1_m3_3", "产生", "chǎnshēng", "Menghasilkan / muncul")
        )
    ),

    Exercise(
        id = "u74_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahan / materi",
        sentenceWithBlank = "材料 (________)",
        targetHanzi = "材料",
        targetPinyin = "cáiliào",
        correctAnswer = "cailiao",
        keyboardKeys = listOf("c", "a", "i", "l", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "材料"
    ),

    Exercise(
        id = "u74_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Plastik",
        sentenceWithBlank = "塑料 (________)",
        targetHanzi = "塑料",
        targetPinyin = "sùliào",
        correctAnswer = "suliao",
        keyboardKeys = listOf("s", "u", "l", "i", "a", "o", "e", "n", "g", "h", "t", "m"),
        audioToSpeak = "塑料"
    ),

    Exercise(
        id = "u74_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "减少 使用 塑料 袋。",
        targetPinyin = "Jiǎnshǎo shǐyòng sùliào dài.",
        targetTranslation = "Kurangi penggunaan kantong plastik.",
        correctAnswer = "Kurangi penggunaan kantong plastik.",
        audioToSpeak = "减少使用塑料袋。",
        options = listOf(
            "Kurangi penggunaan kantong plastik.",
            "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
            "Bahannya sudah siap.",
            "Hal ini menimbulkan pengaruh yang sangat besar."
        )
    ),

    Exercise(
        id = "u74_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "准备 好 材料 了。",
        targetPinyin = "Zhǔnbèi hǎo cáiliào le.",
        targetTranslation = "Bahannya sudah siap.",
        correctAnswer = "Bahannya sudah siap.",
        illustrationRes = 0,
        audioToSpeak = "准备好材料了。",
        options = listOf(
            "Bahannya sudah siap.",
            "Buku ini sangat tebal.",
            "Ukur suhu tubuh dulu ya.",
            "Di supermarket ada bermacam-macam buah segar."
        )
    ),

    Exercise(
        id = "u74_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kurangi penggunaan kantong plastik.",
        targetHanzi = "减少 使用 塑料 袋。",
        targetPinyin = "Jiǎnshǎo shǐyòng sùliào dài.",
        wordChips = listOf("袋。:dài.", "塑料:sùliào", "减少:Jiǎnshǎo", "使用:shǐyòng"),
        correctAnswer = "减少,使用,塑料,袋。",
        illustrationRes = 0,
        audioToSpeak = "减少使用塑料袋。"
    ),

    Exercise(
        id = "u74_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahannya sudah siap.",
        targetHanzi = "准备 好 材料 了。",
        targetPinyin = "Zhǔnbèi hǎo cáiliào le.",
        wordChips = listOf("准备:Zhǔnbèi", "好:hǎo", "材料:cáiliào", "了。:le."),
        correctAnswer = "准备,好,材料,了。",
        audioToSpeak = "准备好材料了。"
    )
)

val bab74Stage3Part2Exercises = listOf(
    Exercise(
        id = "u74_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塑料",
        targetPinyin = "sùliào",
        targetTranslation = "Plastik",
        correctAnswer = "Plastik",
        audioToSpeak = "塑料",
        pictureOptions = listOf(
            PictureOption("u74_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u74_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u74_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u74_s3_p2_opt1_1", "Plastik", "", R.drawable.art_eco_recycle, true)
        )
    ),

    Exercise(
        id = "u74_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产生",
        targetPinyin = "chǎnshēng",
        targetTranslation = "Menghasilkan / muncul",
        correctAnswer = "Menghasilkan / muncul",
        audioToSpeak = "产生",
        pictureOptions = listOf(
            PictureOption("u74_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u74_s3_p2_opt2_1", "Menghasilkan / muncul", "", R.drawable.art_target_goal, true),
            PictureOption("u74_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u74_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u74_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材料",
        targetPinyin = "cáiliào",
        targetTranslation = "Bahan / materi",
        correctAnswer = "Bahan / materi",
        audioToSpeak = "材料",
        pictureOptions = listOf(
            PictureOption("u74_s3_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u74_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u74_s3_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u74_s3_p2_q3_pc1_opt3", "Bahan / materi", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u74_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s3_p2_m3_1", "材料", "cáiliào", "Bahan / materi"),
            MatchPairItem("u74_s3_p2_m3_2", "塑料", "sùliào", "Plastik"),
            MatchPairItem("u74_s3_p2_m3_3", "产生", "chǎnshēng", "Menghasilkan / muncul")
        )
    ),

    Exercise(
        id = "u74_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Plastik",
        sentenceWithBlank = "塑料 (________)",
        targetHanzi = "塑料",
        targetPinyin = "sùliào",
        correctAnswer = "suliao",
        keyboardKeys = listOf("s", "u", "l", "i", "a", "o", "e", "n", "g", "h", "t", "m"),
        audioToSpeak = "塑料"
    ),

    Exercise(
        id = "u74_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghasilkan / muncul",
        sentenceWithBlank = "产生 (________)",
        targetHanzi = "产生",
        targetPinyin = "chǎnshēng",
        correctAnswer = "chansheng",
        keyboardKeys = listOf("c", "h", "a", "n", "s", "e", "g", "i", "o", "u", "t", "l"),
        audioToSpeak = "产生"
    ),

    Exercise(
        id = "u74_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件事 产生 了 很大 影响。",
        targetPinyin = "Zhèjiànshì chǎnshēng le hěndà yǐngxiǎng.",
        targetTranslation = "Hal ini menimbulkan pengaruh yang sangat besar.",
        correctAnswer = "Hal ini menimbulkan pengaruh yang sangat besar.",
        audioToSpeak = "这件事产生了很大影响。",
        options = listOf(
            "Hal ini menimbulkan pengaruh yang sangat besar.",
            "Kurangi penggunaan kantong plastik.",
            "Bahannya sudah siap.",
            "Meja ini dibuat menggunakan bahan ramah lingkungan."
        )
    ),

    Exercise(
        id = "u74_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这张 桌子 用 环保 材料 做的。",
        targetPinyin = "Zhèzhāng zhuōzi yòng huánbǎo cáiliào zuòde.",
        targetTranslation = "Meja ini dibuat menggunakan bahan ramah lingkungan.",
        correctAnswer = "Meja ini dibuat menggunakan bahan ramah lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "这张桌子用环保材料做的。",
        options = listOf(
            "Meja ini dibuat menggunakan bahan ramah lingkungan.",
            "Ukur suhu tubuh dulu ya.",
            "Di supermarket ada bermacam-macam buah segar.",
            "Musim dingin sudah tiba, harus memakai baju tebal."
        )
    ),

    Exercise(
        id = "u74_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hal ini menimbulkan pengaruh yang sangat besar.",
        targetHanzi = "这件事 产生 了 很大 影响。",
        targetPinyin = "Zhèjiànshì chǎnshēng le hěndà yǐngxiǎng.",
        wordChips = listOf("影响。:yǐngxiǎng.", "很大:hěndà", "产生:chǎnshēng", "这件事:Zhèjiànshì", "了:le"),
        correctAnswer = "这件事,产生,了,很大,影响。",
        illustrationRes = 0,
        audioToSpeak = "这件事产生了很大影响。"
    ),

    Exercise(
        id = "u74_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meja ini dibuat menggunakan bahan ramah lingkungan.",
        targetHanzi = "这张 桌子 用 环保 材料 做的。",
        targetPinyin = "Zhèzhāng zhuōzi yòng huánbǎo cáiliào zuòde.",
        wordChips = listOf("做的。:zuòde.", "材料:cáiliào", "桌子:zhuōzi", "用:yòng", "这张:Zhèzhāng", "环保:huánbǎo"),
        correctAnswer = "这张,桌子,用,环保,材料,做的。",
        audioToSpeak = "这张桌子用环保材料做的。"
    )
)
