package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage3Part1Exercises = listOf(
    Exercise(
        id = "u95_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋天叶子变黄了。",
        targetPinyin = "Qiūtiān yèzi biàn huáng le.",
        targetTranslation = "Di musim gugur daun berubah menjadi kuning.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("秋天:Qiūtiān", "黄:huáng", "变:biàn", "了。:le.", "叶子:yèzi"),
        correctAnswer = "秋天,叶子,变,黄,了。",
        audioToSpeak = "秋天叶子变黄了。"
    ),
    Exercise(
        id = "u95_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸买了新茶叶。",
        targetPinyin = "Bàba mǎi le xīn cháyè.",
        targetTranslation = "Ayah membeli daun teh baru.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("买:mǎi", "茶叶。:cháyè.", "了:le", "爸爸:Bàba", "新:xīn"),
        correctAnswer = "爸爸,买,了,新,茶叶。",
        audioToSpeak = "爸爸买了新茶叶。"
    ),
    Exercise(
        id = "u95_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋天叶子变黄了。",
        targetPinyin = "Qiūtiān yèzi biàn huáng le.",
        targetTranslation = "Di musim gugur daun berubah menjadi kuning.",
        sentenceWithBlank = "____ 叶子 变 黄 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋天:Qiūtiān", "了。:le.", "黄:huáng", "变:biàn"),
        correctAnswer = "秋天,了。",
        audioToSpeak = "秋天叶子变黄了。"
    ),
    Exercise(
        id = "u95_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸买了新茶叶。",
        targetPinyin = "Bàba mǎi le xīn cháyè.",
        targetTranslation = "Ayah membeli daun teh baru.",
        sentenceWithBlank = "____ 买 了 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "茶叶。:cháyè.", "买:mǎi", "了:le"),
        correctAnswer = "爸爸,茶叶。",
        audioToSpeak = "爸爸买了新茶叶。"
    ),
    Exercise(
        id = "u95_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树林",
        targetPinyin = "shùlín",
        targetTranslation = "Hutan / rimba",
        correctAnswer = "Hutan / rimba",
        audioToSpeak = "树林",
        pictureOptions = listOf(
            PictureOption("u95_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u95_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u95_s3_p1_opt1_1", "Hutan / rimba", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u95_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叶子",
        targetPinyin = "yèzi",
        targetTranslation = "Daun",
        correctAnswer = "Daun",
        audioToSpeak = "叶子",
        pictureOptions = listOf(
            PictureOption("u95_s3_p1_opt2_1", "Daun", "", R.drawable.art_child_boy, true),
            PictureOption("u95_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u95_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u95_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u95_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "茶叶",
        targetPinyin = "cháyè",
        targetTranslation = "Daun teh",
        correctAnswer = "Daun teh",
        audioToSpeak = "茶叶",
        pictureOptions = listOf(
            PictureOption("u95_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u95_s3_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u95_s3_p1_q3_pc1_opt1", "Daun teh", "", R.drawable.art_food_tea, true),
            PictureOption("u95_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u95_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s3_p1_m3_1", "树林", "shùlín", "Hutan / rimba"),
            MatchPairItem("u95_s3_p1_m3_2", "叶子", "yèzi", "Daun"),
            MatchPairItem("u95_s3_p1_m3_3", "茶叶", "cháyè", "Daun teh")
        )
    ),

    Exercise(
        id = "u95_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hutan / rimba",
        sentenceWithBlank = "树林 (________)",
        targetHanzi = "树林",
        targetPinyin = "shùlín",
        correctAnswer = "shulin",
        keyboardKeys = listOf("s", "h", "u", "l", "i", "n", "a", "e", "o", "g", "t", "m"),
        audioToSpeak = "树林"
    ),

    Exercise(
        id = "u95_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Daun",
        sentenceWithBlank = "叶子 (________)",
        targetHanzi = "叶子",
        targetPinyin = "yèzi",
        correctAnswer = "yezi",
        keyboardKeys = listOf("y", "e", "z", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "叶子"
    ),

    Exercise(
        id = "u95_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 叶子 变 黄 了。",
        targetPinyin = "Qiūtiān yèzi biàn huáng le.",
        targetTranslation = "Di musim gugur daun berubah menjadi kuning.",
        correctAnswer = "Di musim gugur daun berubah menjadi kuning.",
        audioToSpeak = "秋天叶子变黄了。",
        options = listOf(
            "Di musim gugur daun berubah menjadi kuning.",
            "Saya memberi ibu seikat bunga segar.",
            "Ayah membeli daun teh baru.",
            "Di dalam hutan kecil udaranya sangat segar."
        )
    ),

    Exercise(
        id = "u95_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 买 了 新 茶叶。",
        targetPinyin = "Bàba mǎi le xīn cháyè.",
        targetTranslation = "Ayah membeli daun teh baru.",
        correctAnswer = "Ayah membeli daun teh baru.",
        illustrationRes = 0,
        audioToSpeak = "爸爸买了新茶叶。",
        options = listOf(
            "Ayah membeli daun teh baru.",
            "Di kebun binatang ada harimau.",
            "Beruang ini sangat lucu.",
            "Semua hewan membutuhkan makanan yang cukup."
        )
    ),

    Exercise(
        id = "u95_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di musim gugur daun berubah menjadi kuning.",
        targetHanzi = "秋天 叶子 变 黄 了。",
        targetPinyin = "Qiūtiān yèzi biàn huáng le.",
        wordChips = listOf("秋天:Qiūtiān", "黄:huáng", "变:biàn", "了。:le.", "叶子:yèzi"),
        correctAnswer = "秋天,叶子,变,黄,了。",
        illustrationRes = 0,
        audioToSpeak = "秋天叶子变黄了。"
    ),

    Exercise(
        id = "u95_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah membeli daun teh baru.",
        targetHanzi = "爸爸 买 了 新 茶叶。",
        targetPinyin = "Bàba mǎi le xīn cháyè.",
        wordChips = listOf("买:mǎi", "茶叶。:cháyè.", "了:le", "爸爸:Bàba", "新:xīn"),
        correctAnswer = "爸爸,买,了,新,茶叶。",
        audioToSpeak = "爸爸买了新茶叶。"
    )
)

val bab95Stage3Part2Exercises = listOf(
    Exercise(
        id = "u95_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叶子",
        targetPinyin = "yèzi",
        targetTranslation = "Daun",
        correctAnswer = "Daun",
        audioToSpeak = "叶子",
        pictureOptions = listOf(
            PictureOption("u95_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u95_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u95_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u95_s3_p2_opt1_1", "Daun", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u95_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "茶叶",
        targetPinyin = "cháyè",
        targetTranslation = "Daun teh",
        correctAnswer = "Daun teh",
        audioToSpeak = "茶叶",
        pictureOptions = listOf(
            PictureOption("u95_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u95_s3_p2_opt2_1", "Daun teh", "", R.drawable.art_food_tea, true),
            PictureOption("u95_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u95_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u95_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树林",
        targetPinyin = "shùlín",
        targetTranslation = "Hutan / rimba",
        correctAnswer = "Hutan / rimba",
        audioToSpeak = "树林",
        pictureOptions = listOf(
            PictureOption("u95_s3_p2_q3_pc1_opt2", "Hutan / rimba", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s3_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u95_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u95_s3_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u95_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s3_p2_m3_1", "树林", "shùlín", "Hutan / rimba"),
            MatchPairItem("u95_s3_p2_m3_2", "叶子", "yèzi", "Daun"),
            MatchPairItem("u95_s3_p2_m3_3", "茶叶", "cháyè", "Daun teh")
        )
    ),

    Exercise(
        id = "u95_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Daun",
        sentenceWithBlank = "叶子 (________)",
        targetHanzi = "叶子",
        targetPinyin = "yèzi",
        correctAnswer = "yezi",
        keyboardKeys = listOf("y", "e", "z", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "叶子"
    ),

    Exercise(
        id = "u95_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Daun teh",
        sentenceWithBlank = "茶叶 (________)",
        targetHanzi = "茶叶",
        targetPinyin = "cháyè",
        correctAnswer = "chaye",
        keyboardKeys = listOf("c", "h", "a", "y", "e", "i", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "茶叶"
    ),

    Exercise(
        id = "u95_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 树林 里 空气 很 新鲜。",
        targetPinyin = "Xiǎo shùlín lǐ kōngqì hěn xīnxiān.",
        targetTranslation = "Di dalam hutan kecil udaranya sangat segar.",
        correctAnswer = "Di dalam hutan kecil udaranya sangat segar.",
        audioToSpeak = "小树林里空气很新鲜。",
        options = listOf(
            "Di dalam hutan kecil udaranya sangat segar.",
            "Di musim gugur daun berubah menjadi kuning.",
            "Ayah membeli daun teh baru.",
            "Daun teh jenis ini sangat harum."
        )
    ),

    Exercise(
        id = "u95_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 种 茶叶 非常 香。",
        targetPinyin = "Zhè zhǒng cháyè fēicháng xiāng.",
        targetTranslation = "Daun teh jenis ini sangat harum.",
        correctAnswer = "Daun teh jenis ini sangat harum.",
        illustrationRes = 0,
        audioToSpeak = "这种茶叶非常香。",
        options = listOf(
            "Daun teh jenis ini sangat harum.",
            "Beruang ini sangat lucu.",
            "Semua hewan membutuhkan makanan yang cukup.",
            "Harimau mencari makanan di dalam hutan."
        )
    ),

    Exercise(
        id = "u95_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam hutan kecil udaranya sangat segar.",
        targetHanzi = "小 树林 里 空气 很 新鲜。",
        targetPinyin = "Xiǎo shùlín lǐ kōngqì hěn xīnxiān.",
        wordChips = listOf("空气:kōngqì", "新鲜。:xīnxiān.", "小:Xiǎo", "里:lǐ", "很:hěn", "树林:shùlín"),
        correctAnswer = "小,树林,里,空气,很,新鲜。",
        illustrationRes = 0,
        audioToSpeak = "小树林里空气很新鲜。"
    ),

    Exercise(
        id = "u95_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daun teh jenis ini sangat harum.",
        targetHanzi = "这 种 茶叶 非常 香。",
        targetPinyin = "Zhè zhǒng cháyè fēicháng xiāng.",
        wordChips = listOf("香。:xiāng.", "这:Zhè", "茶叶:cháyè", "非常:fēicháng", "种:zhǒng"),
        correctAnswer = "这,种,茶叶,非常,香。",
        audioToSpeak = "这种茶叶非常香。"
    )
)
