package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage6Part1Exercises = listOf(
    Exercise(
        id = "u162_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请描述你的家乡。",
        targetPinyin = "Qǐng miáoshù nǐ de jiāxiāng.",
        targetTranslation = "Tolong gambarkan kampung halamanmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "你:nǐ", "家乡。:jiāxiāng.", "描述:miáoshù", "请:Qǐng"),
        correctAnswer = "请,描述,你,的,家乡。",
        audioToSpeak = "请描述你的家乡。"
    ),
    Exercise(
        id = "u162_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有禁止吸烟标志。",
        targetPinyin = "Zhèlǐ yǒu jìnzhǐ xīyān biāozhì.",
        targetTranslation = "Di sini ada tanda dilarang merokok.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "标志。:biāozhì.", "吸烟:xīyān", "这里:Zhèlǐ", "禁止:jìnzhǐ"),
        correctAnswer = "这里,有,禁止,吸烟,标志。",
        audioToSpeak = "这里有禁止吸烟标志。"
    ),
    Exercise(
        id = "u162_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请描述你的家乡。",
        targetPinyin = "Qǐng miáoshù nǐ de jiāxiāng.",
        targetTranslation = "Tolong gambarkan kampung halamanmu.",
        sentenceWithBlank = "____ 描述 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "家乡。:jiāxiāng.", "的:de", "你:nǐ"),
        correctAnswer = "请,家乡。",
        audioToSpeak = "请描述你的家乡。"
    ),
    Exercise(
        id = "u162_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有禁止吸烟标志。",
        targetPinyin = "Zhèlǐ yǒu jìnzhǐ xīyān biāozhì.",
        targetTranslation = "Di sini ada tanda dilarang merokok.",
        sentenceWithBlank = "____ 有 禁止 吸烟 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "标志。:biāozhì.", "有:yǒu", "吸烟:xīyān"),
        correctAnswer = "这里,标志。",
        audioToSpeak = "这里有禁止吸烟标志。"
    ),
    Exercise(
        id = "u162_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标志",
        targetPinyin = "biāozhì",
        targetTranslation = "Simbol / tanda",
        correctAnswer = "Simbol / tanda",
        audioToSpeak = "标志",
        pictureOptions = listOf(
            PictureOption("u162_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u162_s6_p1_opt1_1", "Simbol / tanda", "", R.drawable.art_gram_future, true),
            PictureOption("u162_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u162_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u162_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "描述",
        targetPinyin = "miáoshù",
        targetTranslation = "Menggambarkan",
        correctAnswer = "Menggambarkan",
        audioToSpeak = "描述",
        pictureOptions = listOf(
            PictureOption("u162_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u162_s6_p1_opt2_1", "Menggambarkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u162_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u162_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u162_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便",
        targetPinyin = "biàn",
        targetTranslation = "Maka / lalu",
        correctAnswer = "Maka / lalu",
        audioToSpeak = "便",
        pictureOptions = listOf(
            PictureOption("u162_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u162_s6_p1_q3_pc1_opt3", "Maka / lalu", "", R.drawable.art_edu_notebook, true),
            PictureOption("u162_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u162_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u162_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s6_p1_m3_1", "标志", "biāozhì", "Simbol / tanda"),
            MatchPairItem("u162_s6_p1_m3_2", "描述", "miáoshù", "Menggambarkan"),
            MatchPairItem("u162_s6_p1_m3_3", "便", "biàn", "Maka / lalu")
        )
    ),

    Exercise(
        id = "u162_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Simbol / tanda",
        sentenceWithBlank = "标志 (________)",
        targetHanzi = "标志",
        targetPinyin = "biāozhì",
        correctAnswer = "biaozhi",
        keyboardKeys = listOf("b", "i", "a", "o", "z", "h", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "标志"
    ),

    Exercise(
        id = "u162_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggambarkan",
        sentenceWithBlank = "描述 (________)",
        targetHanzi = "描述",
        targetPinyin = "miáoshù",
        correctAnswer = "miaoshu",
        keyboardKeys = listOf("m", "i", "a", "o", "s", "h", "u", "e", "n", "g", "t", "l"),
        audioToSpeak = "描述"
    ),

    Exercise(
        id = "u162_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 描述 你 的 家乡。",
        targetPinyin = "Qǐng miáoshù nǐ de jiāxiāng.",
        targetTranslation = "Tolong gambarkan kampung halamanmu.",
        correctAnswer = "Tolong gambarkan kampung halamanmu.",
        audioToSpeak = "请描述你的家乡。",
        options = listOf(
            "Tolong gambarkan kampung halamanmu.",
            "Biaya produk ini sangat rendah.",
            "Transaksi ini sangat berhasil.",
            "Perusahaan ingin menurunkan biaya produksi."
        )
    ),

    Exercise(
        id = "u162_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 有 禁止 吸烟 标志。",
        targetPinyin = "Zhèlǐ yǒu jìnzhǐ xīyān biāozhì.",
        targetTranslation = "Di sini ada tanda dilarang merokok.",
        correctAnswer = "Di sini ada tanda dilarang merokok.",
        illustrationRes = 0,
        audioToSpeak = "这里有禁止吸烟标志。",
        options = listOf(
            "Di sini ada tanda dilarang merokok.",
            "Tolong gambarkan kampung halamanmu.",
            "Setelah selesai makan dia lalu pergi bekerja.",
            "Tembok Besar adalah simbol penting Tiongkok."
        )
    ),

    Exercise(
        id = "u162_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong gambarkan kampung halamanmu.",
        targetHanzi = "请 描述 你 的 家乡。",
        targetPinyin = "Qǐng miáoshù nǐ de jiāxiāng.",
        wordChips = listOf("的:de", "你:nǐ", "家乡。:jiāxiāng.", "描述:miáoshù", "请:Qǐng"),
        correctAnswer = "请,描述,你,的,家乡。",
        illustrationRes = 0,
        audioToSpeak = "请描述你的家乡。"
    ),

    Exercise(
        id = "u162_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini ada tanda dilarang merokok.",
        targetHanzi = "这里 有 禁止 吸烟 标志。",
        targetPinyin = "Zhèlǐ yǒu jìnzhǐ xīyān biāozhì.",
        wordChips = listOf("有:yǒu", "标志。:biāozhì.", "吸烟:xīyān", "这里:Zhèlǐ", "禁止:jìnzhǐ"),
        correctAnswer = "这里,有,禁止,吸烟,标志。",
        audioToSpeak = "这里有禁止吸烟标志。"
    )
)

val bab162Stage6Part2Exercises = listOf(
    Exercise(
        id = "u162_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "描述",
        targetPinyin = "miáoshù",
        targetTranslation = "Menggambarkan",
        correctAnswer = "Menggambarkan",
        audioToSpeak = "描述",
        pictureOptions = listOf(
            PictureOption("u162_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u162_s6_p2_opt1_1", "Menggambarkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u162_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u162_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u162_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便",
        targetPinyin = "biàn",
        targetTranslation = "Maka / lalu",
        correctAnswer = "Maka / lalu",
        audioToSpeak = "便",
        pictureOptions = listOf(
            PictureOption("u162_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u162_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u162_s6_p2_opt2_1", "Maka / lalu", "", R.drawable.art_edu_notebook, true),
            PictureOption("u162_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u162_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标志",
        targetPinyin = "biāozhì",
        targetTranslation = "Simbol / tanda",
        correctAnswer = "Simbol / tanda",
        audioToSpeak = "标志",
        pictureOptions = listOf(
            PictureOption("u162_s6_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u162_s6_p2_q3_pc1_opt3", "Simbol / tanda", "", R.drawable.art_gram_future, true),
            PictureOption("u162_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u162_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u162_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s6_p2_m3_1", "标志", "biāozhì", "Simbol / tanda"),
            MatchPairItem("u162_s6_p2_m3_2", "描述", "miáoshù", "Menggambarkan"),
            MatchPairItem("u162_s6_p2_m3_3", "便", "biàn", "Maka / lalu")
        )
    ),

    Exercise(
        id = "u162_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggambarkan",
        sentenceWithBlank = "描述 (________)",
        targetHanzi = "描述",
        targetPinyin = "miáoshù",
        correctAnswer = "miaoshu",
        keyboardKeys = listOf("m", "i", "a", "o", "s", "h", "u", "e", "n", "g", "t", "l"),
        audioToSpeak = "描述"
    ),

    Exercise(
        id = "u162_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Maka / lalu",
        sentenceWithBlank = "便 (________)",
        targetHanzi = "便",
        targetPinyin = "biàn",
        correctAnswer = "bian",
        keyboardKeys = listOf("b", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "便"
    ),

    Exercise(
        id = "u162_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他吃 完 饭 便 去 上班了。",
        targetPinyin = "Tāchī wán fàn biàn qù shàngbānle.",
        targetTranslation = "Setelah selesai makan dia lalu pergi bekerja.",
        correctAnswer = "Setelah selesai makan dia lalu pergi bekerja.",
        audioToSpeak = "他吃完饭便去上班了。",
        options = listOf(
            "Setelah selesai makan dia lalu pergi bekerja.",
            "Transaksi ini sangat berhasil.",
            "Perusahaan ingin menurunkan biaya produksi.",
            "Ini adalah rencana jangka pendek."
        )
    ),

    Exercise(
        id = "u162_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "长城 是 中国 的 重要 标志。",
        targetPinyin = "Chángchéng shì Zhōngguó de zhòngyào biāozhì.",
        targetTranslation = "Tembok Besar adalah simbol penting Tiongkok.",
        correctAnswer = "Tembok Besar adalah simbol penting Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "长城是中国的重要标志。",
        options = listOf(
            "Tembok Besar adalah simbol penting Tiongkok.",
            "Di sini ada tanda dilarang merokok.",
            "Setelah selesai makan dia lalu pergi bekerja.",
            "Beijing memiliki banyak gang tradisional."
        )
    ),

    Exercise(
        id = "u162_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah selesai makan dia lalu pergi bekerja.",
        targetHanzi = "他吃 完 饭 便 去 上班了。",
        targetPinyin = "Tāchī wán fàn biàn qù shàngbānle.",
        wordChips = listOf("便:biàn", "他吃:Tāchī", "完:wán", "去:qù", "上班了。:shàngbānle.", "饭:fàn"),
        correctAnswer = "他吃,完,饭,便,去,上班了。",
        illustrationRes = 0,
        audioToSpeak = "他吃完饭便去上班了。"
    ),

    Exercise(
        id = "u162_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tembok Besar adalah simbol penting Tiongkok.",
        targetHanzi = "长城 是 中国 的 重要 标志。",
        targetPinyin = "Chángchéng shì Zhōngguó de zhòngyào biāozhì.",
        wordChips = listOf("标志。:biāozhì.", "重要:zhòngyào", "是:shì", "长城:Chángchéng", "的:de", "中国:Zhōngguó"),
        correctAnswer = "长城,是,中国,的,重要,标志。",
        audioToSpeak = "长城是中国的重要标志。"
    )
)
