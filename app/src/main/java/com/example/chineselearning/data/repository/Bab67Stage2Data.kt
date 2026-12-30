package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab67Stage2Part1Exercises = listOf(
    Exercise(
        id = "u67_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请填这张表格。",
        targetPinyin = "Qǐng tián zhèzhāng biǎogé.",
        targetTranslation = "Silakan isi formulir ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这张:zhèzhāng", "表格。:biǎogé.", "填:tián", "请:Qǐng"),
        correctAnswer = "请,填,这张,表格。",
        audioToSpeak = "请填这张表格。"
    ),
    Exercise(
        id = "u67_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "文件在桌上。",
        targetPinyin = "Wénjiàn zài zhuōshàng.",
        targetTranslation = "Dokumennya ada di atas meja.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "桌上。:zhuōshàng.", "文件:Wénjiàn"),
        correctAnswer = "文件,在,桌上。",
        audioToSpeak = "文件在桌上。"
    ),
    Exercise(
        id = "u67_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请填这张表格。",
        targetPinyin = "Qǐng tián zhèzhāng biǎogé.",
        targetTranslation = "Silakan isi formulir ini.",
        sentenceWithBlank = "____ 填 这张 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "表格。:biǎogé.", "这张:zhèzhāng", "填:tián"),
        correctAnswer = "请,表格。",
        audioToSpeak = "请填这张表格。"
    ),
    Exercise(
        id = "u67_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "文件在桌上。",
        targetPinyin = "Wénjiàn zài zhuōshàng.",
        targetTranslation = "Dokumennya ada di atas meja.",
        sentenceWithBlank = "____ 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("文件:Wénjiàn", "桌上。:zhuōshàng.", "在:zài", "这张:zhèzhāng"),
        correctAnswer = "文件,桌上。",
        audioToSpeak = "文件在桌上。"
    ),
    Exercise(
        id = "u67_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文件",
        targetPinyin = "wénjiàn",
        targetTranslation = "Dokumen / berkas",
        correctAnswer = "Dokumen / berkas",
        audioToSpeak = "文件",
        pictureOptions = listOf(
            PictureOption("u67_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u67_s2_p1_opt1_1", "Dokumen / berkas", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u67_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u67_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u67_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表",
        targetPinyin = "biǎo",
        targetTranslation = "Arloji / formulir",
        correctAnswer = "Arloji / formulir",
        audioToSpeak = "表",
        pictureOptions = listOf(
            PictureOption("u67_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u67_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u67_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u67_s2_p1_opt2_1", "Arloji / formulir", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u67_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表格",
        targetPinyin = "biǎogé",
        targetTranslation = "Formulir / tabel",
        correctAnswer = "Formulir / tabel",
        audioToSpeak = "表格",
        pictureOptions = listOf(
            PictureOption("u67_s2_p1_q3_pc1_opt1", "Formulir / tabel", "", R.drawable.art_edu_notebook, true),
            PictureOption("u67_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u67_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u67_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u67_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s2_p1_m3_1", "文件", "wénjiàn", "Dokumen / berkas"),
            MatchPairItem("u67_s2_p1_m3_2", "表", "biǎo", "Arloji / formulir"),
            MatchPairItem("u67_s2_p1_m3_3", "表格", "biǎogé", "Formulir / tabel")
        )
    ),

    Exercise(
        id = "u67_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dokumen / berkas",
        sentenceWithBlank = "文件 (________)",
        targetHanzi = "文件",
        targetPinyin = "wénjiàn",
        correctAnswer = "wenjian",
        keyboardKeys = listOf("w", "e", "n", "j", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "文件"
    ),

    Exercise(
        id = "u67_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Arloji / formulir",
        sentenceWithBlank = "表 (________)",
        targetHanzi = "表",
        targetPinyin = "biǎo",
        correctAnswer = "biao",
        keyboardKeys = listOf("b", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "表"
    ),

    Exercise(
        id = "u67_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 填 这张 表格。",
        targetPinyin = "Qǐng tián zhèzhāng biǎogé.",
        targetTranslation = "Silakan isi formulir ini.",
        correctAnswer = "Silakan isi formulir ini.",
        audioToSpeak = "请填这张表格。",
        options = listOf(
            "Silakan isi formulir ini.",
            "Saya membeli sebuah arloji baru.",
            "Tolong simpan dokumen penting dengan baik.",
            "Tolong bantu saya mencetak."
        )
    ),

    Exercise(
        id = "u67_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "文件 在 桌上。",
        targetPinyin = "Wénjiàn zài zhuōshàng.",
        targetTranslation = "Dokumennya ada di atas meja.",
        correctAnswer = "Dokumennya ada di atas meja.",
        illustrationRes = 0,
        audioToSpeak = "文件在桌上。",
        options = listOf(
            "Dokumennya ada di atas meja.",
            "Printernya rusak.",
            "Tolong fotokopi dokumen ini dua rangkap.",
            "Printer kantor kehabisan kertas."
        )
    ),

    Exercise(
        id = "u67_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan isi formulir ini.",
        targetHanzi = "请 填 这张 表格。",
        targetPinyin = "Qǐng tián zhèzhāng biǎogé.",
        wordChips = listOf("这张:zhèzhāng", "表格。:biǎogé.", "填:tián", "请:Qǐng"),
        correctAnswer = "请,填,这张,表格。",
        illustrationRes = 0,
        audioToSpeak = "请填这张表格。"
    ),

    Exercise(
        id = "u67_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokumennya ada di atas meja.",
        targetHanzi = "文件 在 桌上。",
        targetPinyin = "Wénjiàn zài zhuōshàng.",
        wordChips = listOf("在:zài", "桌上。:zhuōshàng.", "文件:Wénjiàn"),
        correctAnswer = "文件,在,桌上。",
        audioToSpeak = "文件在桌上。"
    )
)

val bab67Stage2Part2Exercises = listOf(
    Exercise(
        id = "u67_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表",
        targetPinyin = "biǎo",
        targetTranslation = "Arloji / formulir",
        correctAnswer = "Arloji / formulir",
        audioToSpeak = "表",
        pictureOptions = listOf(
            PictureOption("u67_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u67_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u67_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u67_s2_p2_opt1_1", "Arloji / formulir", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u67_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表格",
        targetPinyin = "biǎogé",
        targetTranslation = "Formulir / tabel",
        correctAnswer = "Formulir / tabel",
        audioToSpeak = "表格",
        pictureOptions = listOf(
            PictureOption("u67_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u67_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u67_s2_p2_opt2_1", "Formulir / tabel", "", R.drawable.art_edu_notebook, true),
            PictureOption("u67_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u67_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文件",
        targetPinyin = "wénjiàn",
        targetTranslation = "Dokumen / berkas",
        correctAnswer = "Dokumen / berkas",
        audioToSpeak = "文件",
        pictureOptions = listOf(
            PictureOption("u67_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u67_s2_p2_q3_pc1_opt3", "Dokumen / berkas", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u67_s2_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u67_s2_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u67_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s2_p2_m3_1", "文件", "wénjiàn", "Dokumen / berkas"),
            MatchPairItem("u67_s2_p2_m3_2", "表", "biǎo", "Arloji / formulir"),
            MatchPairItem("u67_s2_p2_m3_3", "表格", "biǎogé", "Formulir / tabel")
        )
    ),

    Exercise(
        id = "u67_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Arloji / formulir",
        sentenceWithBlank = "表 (________)",
        targetHanzi = "表",
        targetPinyin = "biǎo",
        correctAnswer = "biao",
        keyboardKeys = listOf("b", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "表"
    ),

    Exercise(
        id = "u67_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Formulir / tabel",
        sentenceWithBlank = "表格 (________)",
        targetHanzi = "表格",
        targetPinyin = "biǎogé",
        correctAnswer = "biaoge",
        keyboardKeys = listOf("b", "i", "a", "o", "g", "e", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "表格"
    ),

    Exercise(
        id = "u67_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买了 一块 新 表。",
        targetPinyin = "Wǒ mǎile yīkuài xīn biǎo.",
        targetTranslation = "Saya membeli sebuah arloji baru.",
        correctAnswer = "Saya membeli sebuah arloji baru.",
        audioToSpeak = "我买了一块新表。",
        options = listOf(
            "Saya membeli sebuah arloji baru.",
            "Tolong simpan dokumen penting dengan baik.",
            "Tolong bantu saya mencetak.",
            "Printernya rusak."
        )
    ),

    Exercise(
        id = "u67_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 重要 文件 保存 好。",
        targetPinyin = "Qǐng bǎ zhòngyào wénjiàn bǎocún hǎo.",
        targetTranslation = "Tolong simpan dokumen penting dengan baik.",
        correctAnswer = "Tolong simpan dokumen penting dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "请把重要文件保存好。",
        options = listOf(
            "Tolong simpan dokumen penting dengan baik.",
            "Tolong fotokopi dokumen ini dua rangkap.",
            "Printer kantor kehabisan kertas.",
            "Malam ini saya harus lembur."
        )
    ),

    Exercise(
        id = "u67_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli sebuah arloji baru.",
        targetHanzi = "我 买了 一块 新 表。",
        targetPinyin = "Wǒ mǎile yīkuài xīn biǎo.",
        wordChips = listOf("新:xīn", "一块:yīkuài", "我:Wǒ", "表。:biǎo.", "买了:mǎile"),
        correctAnswer = "我,买了,一块,新,表。",
        illustrationRes = 0,
        audioToSpeak = "我买了一块新表。"
    ),

    Exercise(
        id = "u67_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong simpan dokumen penting dengan baik.",
        targetHanzi = "请 把 重要 文件 保存 好。",
        targetPinyin = "Qǐng bǎ zhòngyào wénjiàn bǎocún hǎo.",
        wordChips = listOf("把:bǎ", "好。:hǎo.", "重要:zhòngyào", "文件:wénjiàn", "请:Qǐng", "保存:bǎocún"),
        correctAnswer = "请,把,重要,文件,保存,好。",
        audioToSpeak = "请把重要文件保存好。"
    )
)
