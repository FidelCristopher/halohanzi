package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab76Stage4Part1Exercises = listOf(
    Exercise(
        id = "u76_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里没有信号。",
        targetPinyin = "Zhèlǐ méiyǒu xìnhào.",
        targetTranslation = "Di sini tidak ada sinyal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:Zhèlǐ", "没有:méiyǒu", "信号。:xìnhào."),
        correctAnswer = "这里,没有,信号。",
        audioToSpeak = "这里没有信号。"
    ),
    Exercise(
        id = "u76_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在看视频。",
        targetPinyin = "Wǒ zài kàn shìpín.",
        targetTranslation = "Saya sedang menonton video.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "视频。:shìpín.", "我:Wǒ", "看:kàn"),
        correctAnswer = "我,在,看,视频。",
        audioToSpeak = "我在看视频。"
    ),
    Exercise(
        id = "u76_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里没有信号。",
        targetPinyin = "Zhèlǐ méiyǒu xìnhào.",
        targetTranslation = "Di sini tidak ada sinyal.",
        sentenceWithBlank = "____ 没有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "信号。:xìnhào.", "没有:méiyǒu", "在:zài"),
        correctAnswer = "这里,信号。",
        audioToSpeak = "这里没有信号。"
    ),
    Exercise(
        id = "u76_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在看视频。",
        targetPinyin = "Wǒ zài kàn shìpín.",
        targetTranslation = "Saya sedang menonton video.",
        sentenceWithBlank = "____ 在 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "视频。:shìpín.", "在:zài", "看:kàn"),
        correctAnswer = "我,视频。",
        audioToSpeak = "我在看视频。"
    ),
    Exercise(
        id = "u76_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视频",
        targetPinyin = "shìpín",
        targetTranslation = "Video / klip video",
        correctAnswer = "Video / klip video",
        audioToSpeak = "视频",
        pictureOptions = listOf(
            PictureOption("u76_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u76_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u76_s4_p1_opt1_1", "Video / klip video", "", R.drawable.art_digi_camera, true),
            PictureOption("u76_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u76_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资料",
        targetPinyin = "zīliào",
        targetTranslation = "Data / bahan materi",
        correctAnswer = "Data / bahan materi",
        audioToSpeak = "资料",
        pictureOptions = listOf(
            PictureOption("u76_s4_p1_opt2_1", "Data / bahan materi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u76_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u76_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u76_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u76_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信号",
        targetPinyin = "xìnhào",
        targetTranslation = "Sinyal",
        correctAnswer = "Sinyal",
        audioToSpeak = "信号",
        pictureOptions = listOf(
            PictureOption("u76_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u76_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u76_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u76_s4_p1_q3_pc1_opt2", "Sinyal", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u76_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s4_p1_m3_1", "视频", "shìpín", "Video / klip video"),
            MatchPairItem("u76_s4_p1_m3_2", "资料", "zīliào", "Data / bahan materi"),
            MatchPairItem("u76_s4_p1_m3_3", "信号", "xìnhào", "Sinyal")
        )
    ),

    Exercise(
        id = "u76_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Video / klip video",
        sentenceWithBlank = "视频 (________)",
        targetHanzi = "视频",
        targetPinyin = "shìpín",
        correctAnswer = "shipin",
        keyboardKeys = listOf("s", "h", "i", "p", "n", "a", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "视频"
    ),

    Exercise(
        id = "u76_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Data / bahan materi",
        sentenceWithBlank = "资料 (________)",
        targetHanzi = "资料",
        targetPinyin = "zīliào",
        correctAnswer = "ziliao",
        keyboardKeys = listOf("z", "i", "l", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "资料"
    ),

    Exercise(
        id = "u76_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 没有 信号。",
        targetPinyin = "Zhèlǐ méiyǒu xìnhào.",
        targetTranslation = "Di sini tidak ada sinyal.",
        correctAnswer = "Di sini tidak ada sinyal.",
        audioToSpeak = "这里没有信号。",
        options = listOf(
            "Di sini tidak ada sinyal.",
            "Ini berita bagus!",
            "Silakan tulis informasi pribadimu.",
            "Dia mengirim pesan singkat kepada saya."
        )
    ),

    Exercise(
        id = "u76_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 看 视频。",
        targetPinyin = "Wǒ zài kàn shìpín.",
        targetTranslation = "Saya sedang menonton video.",
        correctAnswer = "Saya sedang menonton video.",
        illustrationRes = 0,
        audioToSpeak = "我在看视频。",
        options = listOf(
            "Saya sedang menonton video.",
            "Sinyal ponsel di tempat ini kurang bagus.",
            "Saya lupa kata sandi.",
            "Angka ini sangat besar."
        )
    ),

    Exercise(
        id = "u76_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini tidak ada sinyal.",
        targetHanzi = "这里 没有 信号。",
        targetPinyin = "Zhèlǐ méiyǒu xìnhào.",
        wordChips = listOf("这里:Zhèlǐ", "没有:méiyǒu", "信号。:xìnhào."),
        correctAnswer = "这里,没有,信号。",
        illustrationRes = 0,
        audioToSpeak = "这里没有信号。"
    ),

    Exercise(
        id = "u76_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sedang menonton video.",
        targetHanzi = "我 在 看 视频。",
        targetPinyin = "Wǒ zài kàn shìpín.",
        wordChips = listOf("在:zài", "视频。:shìpín.", "我:Wǒ", "看:kàn"),
        correctAnswer = "我,在,看,视频。",
        audioToSpeak = "我在看视频。"
    )
)

val bab76Stage4Part2Exercises = listOf(
    Exercise(
        id = "u76_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资料",
        targetPinyin = "zīliào",
        targetTranslation = "Data / bahan materi",
        correctAnswer = "Data / bahan materi",
        audioToSpeak = "资料",
        pictureOptions = listOf(
            PictureOption("u76_s4_p2_opt1_1", "Data / bahan materi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u76_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u76_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u76_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u76_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信号",
        targetPinyin = "xìnhào",
        targetTranslation = "Sinyal",
        correctAnswer = "Sinyal",
        audioToSpeak = "信号",
        pictureOptions = listOf(
            PictureOption("u76_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u76_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u76_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u76_s4_p2_opt2_1", "Sinyal", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u76_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视频",
        targetPinyin = "shìpín",
        targetTranslation = "Video / klip video",
        correctAnswer = "Video / klip video",
        audioToSpeak = "视频",
        pictureOptions = listOf(
            PictureOption("u76_s4_p2_q3_pc1_opt4", "Video / klip video", "", R.drawable.art_digi_camera, true),
            PictureOption("u76_s4_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u76_s4_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u76_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u76_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s4_p2_m3_1", "视频", "shìpín", "Video / klip video"),
            MatchPairItem("u76_s4_p2_m3_2", "资料", "zīliào", "Data / bahan materi"),
            MatchPairItem("u76_s4_p2_m3_3", "信号", "xìnhào", "Sinyal")
        )
    ),

    Exercise(
        id = "u76_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Data / bahan materi",
        sentenceWithBlank = "资料 (________)",
        targetHanzi = "资料",
        targetPinyin = "zīliào",
        correctAnswer = "ziliao",
        keyboardKeys = listOf("z", "i", "l", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "资料"
    ),

    Exercise(
        id = "u76_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sinyal",
        sentenceWithBlank = "信号 (________)",
        targetHanzi = "信号",
        targetPinyin = "xìnhào",
        correctAnswer = "xinhao",
        keyboardKeys = listOf("x", "i", "n", "h", "a", "o", "e", "u", "g", "s", "t", "l"),
        audioToSpeak = "信号"
    ),

    Exercise(
        id = "u76_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 给 我们 很多 学习 资料。",
        targetPinyin = "Lǎoshī gěi wǒmen hěnduō xuéxí zīliào.",
        targetTranslation = "Guru memberi kami banyak bahan belajar.",
        correctAnswer = "Guru memberi kami banyak bahan belajar.",
        audioToSpeak = "老师给我们很多学习资料。",
        options = listOf(
            "Guru memberi kami banyak bahan belajar.",
            "Silakan tulis informasi pribadimu.",
            "Dia mengirim pesan singkat kepada saya.",
            "Di sini tidak ada sinyal."
        )
    ),

    Exercise(
        id = "u76_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 地方 的 手机 信号 不好。",
        targetPinyin = "Zhège dìfang de shǒujī xìnhào bùhǎo.",
        targetTranslation = "Sinyal ponsel di tempat ini kurang bagus.",
        correctAnswer = "Sinyal ponsel di tempat ini kurang bagus.",
        illustrationRes = 0,
        audioToSpeak = "这个地方的手机信号不好。",
        options = listOf(
            "Sinyal ponsel di tempat ini kurang bagus.",
            "Saya lupa kata sandi.",
            "Angka ini sangat besar.",
            "Kata sandi memerlukan enam angka."
        )
    ),

    Exercise(
        id = "u76_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memberi kami banyak bahan belajar.",
        targetHanzi = "老师 给 我们 很多 学习 资料。",
        targetPinyin = "Lǎoshī gěi wǒmen hěnduō xuéxí zīliào.",
        wordChips = listOf("我们:wǒmen", "资料。:zīliào.", "给:gěi", "老师:Lǎoshī", "学习:xuéxí", "很多:hěnduō"),
        correctAnswer = "老师,给,我们,很多,学习,资料。",
        illustrationRes = 0,
        audioToSpeak = "老师给我们很多学习资料。"
    ),

    Exercise(
        id = "u76_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sinyal ponsel di tempat ini kurang bagus.",
        targetHanzi = "这个 地方 的 手机 信号 不好。",
        targetPinyin = "Zhège dìfang de shǒujī xìnhào bùhǎo.",
        wordChips = listOf("的:de", "地方:dìfang", "这个:Zhège", "手机:shǒujī", "信号:xìnhào", "不好。:bùhǎo."),
        correctAnswer = "这个,地方,的,手机,信号,不好。",
        audioToSpeak = "这个地方的手机信号不好。"
    )
)
