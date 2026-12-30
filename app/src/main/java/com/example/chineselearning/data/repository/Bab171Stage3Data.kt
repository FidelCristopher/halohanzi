package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage3Part1Exercises = listOf(
    Exercise(
        id = "u171_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里网络很快。",
        targetPinyin = "Zhèlǐ wǎngluò hěn kuài.",
        targetTranslation = "Jaringan internet di sini sangat cepat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "快。:kuài.", "这里:Zhèlǐ", "网络:wǎngluò"),
        correctAnswer = "这里,网络,很,快。",
        audioToSpeak = "这里网络很快。"
    ),
    Exercise(
        id = "u171_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我下载了音乐。",
        targetPinyin = "Wǒ xiàzài le yīnyuè.",
        targetTranslation = "Saya sudah mengunduh musik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "下载:xiàzài", "音乐。:yīnyuè.", "我:Wǒ"),
        correctAnswer = "我,下载,了,音乐。",
        audioToSpeak = "我下载了音乐。"
    ),
    Exercise(
        id = "u171_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里网络很快。",
        targetPinyin = "Zhèlǐ wǎngluò hěn kuài.",
        targetTranslation = "Jaringan internet di sini sangat cepat.",
        sentenceWithBlank = "____ 网络 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "快。:kuài.", "很:hěn", "网络:wǎngluò"),
        correctAnswer = "这里,快。",
        audioToSpeak = "这里网络很快。"
    ),
    Exercise(
        id = "u171_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我下载了音乐。",
        targetPinyin = "Wǒ xiàzài le yīnyuè.",
        targetTranslation = "Saya sudah mengunduh musik.",
        sentenceWithBlank = "____ 下载 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "音乐。:yīnyuè.", "了:le", "下载:xiàzài"),
        correctAnswer = "我,音乐。",
        audioToSpeak = "我下载了音乐。"
    ),
    Exercise(
        id = "u171_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网络",
        targetPinyin = "wǎngluò",
        targetTranslation = "Jaringan / internet",
        correctAnswer = "Jaringan / internet",
        audioToSpeak = "网络",
        pictureOptions = listOf(
            PictureOption("u171_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u171_s3_p1_opt1_1", "Jaringan / internet", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u171_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数据",
        targetPinyin = "shùjù",
        targetTranslation = "Data",
        correctAnswer = "Data",
        audioToSpeak = "数据",
        pictureOptions = listOf(
            PictureOption("u171_s3_p1_opt2_1", "Data", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u171_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u171_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下载",
        targetPinyin = "xiàzài",
        targetTranslation = "Mengunduh",
        correctAnswer = "Mengunduh",
        audioToSpeak = "下载",
        pictureOptions = listOf(
            PictureOption("u171_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u171_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u171_s3_p1_q3_pc1_opt2", "Mengunduh", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u171_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s3_p1_m3_1", "网络", "wǎngluò", "Jaringan / internet"),
            MatchPairItem("u171_s3_p1_m3_2", "数据", "shùjù", "Data"),
            MatchPairItem("u171_s3_p1_m3_3", "下载", "xiàzài", "Mengunduh")
        )
    ),

    Exercise(
        id = "u171_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jaringan / internet",
        sentenceWithBlank = "网络 (________)",
        targetHanzi = "网络",
        targetPinyin = "wǎngluò",
        correctAnswer = "wangluo",
        keyboardKeys = listOf("w", "a", "n", "g", "l", "u", "o", "e", "i", "h", "s", "t"),
        audioToSpeak = "网络"
    ),

    Exercise(
        id = "u171_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Data",
        sentenceWithBlank = "数据 (________)",
        targetHanzi = "数据",
        targetPinyin = "shùjù",
        correctAnswer = "shuju",
        keyboardKeys = listOf("s", "h", "u", "j", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "数据"
    ),

    Exercise(
        id = "u171_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 网络 很 快。",
        targetPinyin = "Zhèlǐ wǎngluò hěn kuài.",
        targetTranslation = "Jaringan internet di sini sangat cepat.",
        correctAnswer = "Jaringan internet di sini sangat cepat.",
        audioToSpeak = "这里网络很快。",
        options = listOf(
            "Jaringan internet di sini sangat cepat.",
            "Jangan terus-terusan melihat layar ponsel.",
            "Saya sudah mengunduh musik.",
            "Data-data ini sangat penting bagi kita."
        )
    ),

    Exercise(
        id = "u171_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 下载 了 音乐。",
        targetPinyin = "Wǒ xiàzài le yīnyuè.",
        targetTranslation = "Saya sudah mengunduh musik.",
        correctAnswer = "Saya sudah mengunduh musik.",
        illustrationRes = 0,
        audioToSpeak = "我下载了音乐。",
        options = listOf(
            "Saya sudah mengunduh musik.",
            "Saya memakai ponsel pintar.",
            "Ini adalah produk teknologi tinggi.",
            "Sekarang banyak benda yang sangat cerdas."
        )
    ),

    Exercise(
        id = "u171_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jaringan internet di sini sangat cepat.",
        targetHanzi = "这里 网络 很 快。",
        targetPinyin = "Zhèlǐ wǎngluò hěn kuài.",
        wordChips = listOf("很:hěn", "快。:kuài.", "这里:Zhèlǐ", "网络:wǎngluò"),
        correctAnswer = "这里,网络,很,快。",
        illustrationRes = 0,
        audioToSpeak = "这里网络很快。"
    ),

    Exercise(
        id = "u171_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah mengunduh musik.",
        targetHanzi = "我 下载 了 音乐。",
        targetPinyin = "Wǒ xiàzài le yīnyuè.",
        wordChips = listOf("了:le", "下载:xiàzài", "音乐。:yīnyuè.", "我:Wǒ"),
        correctAnswer = "我,下载,了,音乐。",
        audioToSpeak = "我下载了音乐。"
    )
)

val bab171Stage3Part2Exercises = listOf(
    Exercise(
        id = "u171_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数据",
        targetPinyin = "shùjù",
        targetTranslation = "Data",
        correctAnswer = "Data",
        audioToSpeak = "数据",
        pictureOptions = listOf(
            PictureOption("u171_s3_p2_opt1_1", "Data", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u171_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u171_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下载",
        targetPinyin = "xiàzài",
        targetTranslation = "Mengunduh",
        correctAnswer = "Mengunduh",
        audioToSpeak = "下载",
        pictureOptions = listOf(
            PictureOption("u171_s3_p2_opt2_1", "Mengunduh", "", R.drawable.art_pos_down, true),
            PictureOption("u171_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u171_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u171_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网络",
        targetPinyin = "wǎngluò",
        targetTranslation = "Jaringan / internet",
        correctAnswer = "Jaringan / internet",
        audioToSpeak = "网络",
        pictureOptions = listOf(
            PictureOption("u171_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u171_s3_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s3_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u171_s3_p2_q3_pc1_opt2", "Jaringan / internet", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u171_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s3_p2_m3_1", "网络", "wǎngluò", "Jaringan / internet"),
            MatchPairItem("u171_s3_p2_m3_2", "数据", "shùjù", "Data"),
            MatchPairItem("u171_s3_p2_m3_3", "下载", "xiàzài", "Mengunduh")
        )
    ),

    Exercise(
        id = "u171_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Data",
        sentenceWithBlank = "数据 (________)",
        targetHanzi = "数据",
        targetPinyin = "shùjù",
        correctAnswer = "shuju",
        keyboardKeys = listOf("s", "h", "u", "j", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "数据"
    ),

    Exercise(
        id = "u171_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengunduh",
        sentenceWithBlank = "下载 (________)",
        targetHanzi = "下载",
        targetPinyin = "xiàzài",
        correctAnswer = "xiazai",
        keyboardKeys = listOf("x", "i", "a", "z", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "下载"
    ),

    Exercise(
        id = "u171_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 数据 对 我们 很 重要。",
        targetPinyin = "Zhèxiē shùjù duì wǒmen hěn zhòngyào.",
        targetTranslation = "Data-data ini sangat penting bagi kita.",
        correctAnswer = "Data-data ini sangat penting bagi kita.",
        audioToSpeak = "这些数据对我们很重要。",
        options = listOf(
            "Data-data ini sangat penting bagi kita.",
            "Jaringan internet di sini sangat cepat.",
            "Saya sudah mengunduh musik.",
            "Kamu bisa mengunduh berkas dari internet."
        )
    ),

    Exercise(
        id = "u171_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 可以 从 网上 下载 文件。",
        targetPinyin = "Nǐ kěyǐ cóng wǎngshàng xiàzài wénjiàn.",
        targetTranslation = "Kamu bisa mengunduh berkas dari internet.",
        correctAnswer = "Kamu bisa mengunduh berkas dari internet.",
        illustrationRes = 0,
        audioToSpeak = "你可以从网上下载文件。",
        options = listOf(
            "Kamu bisa mengunduh berkas dari internet.",
            "Ini adalah produk teknologi tinggi.",
            "Sekarang banyak benda yang sangat cerdas.",
            "Teknologi tinggi membuat hidup kita lebih praktis."
        )
    ),

    Exercise(
        id = "u171_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Data-data ini sangat penting bagi kita.",
        targetHanzi = "这些 数据 对 我们 很 重要。",
        targetPinyin = "Zhèxiē shùjù duì wǒmen hěn zhòngyào.",
        wordChips = listOf("数据:shùjù", "这些:Zhèxiē", "很:hěn", "重要。:zhòngyào.", "我们:wǒmen", "对:duì"),
        correctAnswer = "这些,数据,对,我们,很,重要。",
        illustrationRes = 0,
        audioToSpeak = "这些数据对我们很重要。"
    ),

    Exercise(
        id = "u171_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa mengunduh berkas dari internet.",
        targetHanzi = "你 可以 从 网上 下载 文件。",
        targetPinyin = "Nǐ kěyǐ cóng wǎngshàng xiàzài wénjiàn.",
        wordChips = listOf("可以:kěyǐ", "网上:wǎngshàng", "从:cóng", "文件。:wénjiàn.", "你:Nǐ", "下载:xiàzài"),
        correctAnswer = "你,可以,从,网上,下载,文件。",
        audioToSpeak = "你可以从网上下载文件。"
    )
)
