package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage2Part1Exercises = listOf(
    Exercise(
        id = "u147_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她喜欢写作。",
        targetPinyin = "Tā xǐhuan xiězuò.",
        targetTranslation = "Dia suka menulis.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("写作。:xiězuò.", "喜欢:xǐhuan", "她:Tā"),
        correctAnswer = "她,喜欢,写作。",
        audioToSpeak = "她喜欢写作。"
    ),
    Exercise(
        id = "u147_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请大声念出来。",
        targetPinyin = "Qǐng dàshēng niàn chūlái.",
        targetTranslation = "Tolong baca lantang.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("出来。:chūlái.", "请:Qǐng", "念:niàn", "大声:dàshēng"),
        correctAnswer = "请,大声,念,出来。",
        audioToSpeak = "请大声念出来。"
    ),
    Exercise(
        id = "u147_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她喜欢写作。",
        targetPinyin = "Tā xǐhuan xiězuò.",
        targetTranslation = "Dia suka menulis.",
        sentenceWithBlank = "____ 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "写作。:xiězuò.", "喜欢:xǐhuan", "出来。:chūlái."),
        correctAnswer = "她,写作。",
        audioToSpeak = "她喜欢写作。"
    ),
    Exercise(
        id = "u147_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请大声念出来。",
        targetPinyin = "Qǐng dàshēng niàn chūlái.",
        targetTranslation = "Tolong baca lantang.",
        sentenceWithBlank = "____ 大声 念 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "出来。:chūlái.", "念:niàn", "大声:dàshēng"),
        correctAnswer = "请,出来。",
        audioToSpeak = "请大声念出来。"
    ),
    Exercise(
        id = "u147_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "写作",
        targetPinyin = "xiězuò",
        targetTranslation = "Menulis / mengarang",
        correctAnswer = "Menulis / mengarang",
        audioToSpeak = "写作",
        pictureOptions = listOf(
            PictureOption("u147_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u147_s2_p1_opt1_1", "Menulis / mengarang", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u147_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印刷",
        targetPinyin = "yìnshuā",
        targetTranslation = "Mencetak",
        correctAnswer = "Mencetak",
        audioToSpeak = "印刷",
        pictureOptions = listOf(
            PictureOption("u147_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u147_s2_p1_opt2_1", "Mencetak", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u147_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u147_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u147_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "念",
        targetPinyin = "niàn",
        targetTranslation = "Membaca lantang",
        correctAnswer = "Membaca lantang",
        audioToSpeak = "念",
        pictureOptions = listOf(
            PictureOption("u147_s2_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u147_s2_p1_q3_pc1_opt1", "Membaca lantang", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u147_s2_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u147_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s2_p1_m3_1", "写作", "xiězuò", "Menulis / mengarang"),
            MatchPairItem("u147_s2_p1_m3_2", "印刷", "yìnshuā", "Mencetak"),
            MatchPairItem("u147_s2_p1_m3_3", "念", "niàn", "Membaca lantang")
        )
    ),

    Exercise(
        id = "u147_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menulis / mengarang",
        sentenceWithBlank = "写作 (________)",
        targetHanzi = "写作",
        targetPinyin = "xiězuò",
        correctAnswer = "xiezuo",
        keyboardKeys = listOf("x", "i", "e", "z", "u", "o", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "写作"
    ),

    Exercise(
        id = "u147_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencetak",
        sentenceWithBlank = "印刷 (________)",
        targetHanzi = "印刷",
        targetPinyin = "yìnshuā",
        correctAnswer = "yinshua",
        keyboardKeys = listOf("y", "i", "n", "s", "h", "u", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "印刷"
    ),

    Exercise(
        id = "u147_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 喜欢 写作。",
        targetPinyin = "Tā xǐhuan xiězuò.",
        targetTranslation = "Dia suka menulis.",
        correctAnswer = "Dia suka menulis.",
        audioToSpeak = "她喜欢写作。",
        options = listOf(
            "Dia suka menulis.",
            "Buku ini dicetak dengan sangat jelas.",
            "Adik perempuan berlatih menulis Mandarin setiap hari.",
            "Dia pandai mengekspresikan diri."
        )
    ),

    Exercise(
        id = "u147_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 大声 念 出来。",
        targetPinyin = "Qǐng dàshēng niàn chūlái.",
        targetTranslation = "Tolong baca lantang.",
        correctAnswer = "Tolong baca lantang.",
        illustrationRes = 0,
        audioToSpeak = "请大声念出来。",
        options = listOf(
            "Tolong baca lantang.",
            "Saya berbicara mewakili semua orang.",
            "Data menunjukkan situasinya sedang membaik.",
            "Buket bunga ini mewakili ketulusan saya."
        )
    ),

    Exercise(
        id = "u147_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia suka menulis.",
        targetHanzi = "她 喜欢 写作。",
        targetPinyin = "Tā xǐhuan xiězuò.",
        wordChips = listOf("写作。:xiězuò.", "喜欢:xǐhuan", "她:Tā"),
        correctAnswer = "她,喜欢,写作。",
        illustrationRes = 0,
        audioToSpeak = "她喜欢写作。"
    ),

    Exercise(
        id = "u147_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong baca lantang.",
        targetHanzi = "请 大声 念 出来。",
        targetPinyin = "Qǐng dàshēng niàn chūlái.",
        wordChips = listOf("出来。:chūlái.", "请:Qǐng", "念:niàn", "大声:dàshēng"),
        correctAnswer = "请,大声,念,出来。",
        audioToSpeak = "请大声念出来。"
    )
)

val bab147Stage2Part2Exercises = listOf(
    Exercise(
        id = "u147_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印刷",
        targetPinyin = "yìnshuā",
        targetTranslation = "Mencetak",
        correctAnswer = "Mencetak",
        audioToSpeak = "印刷",
        pictureOptions = listOf(
            PictureOption("u147_s2_p2_opt1_1", "Mencetak", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u147_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u147_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u147_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u147_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "念",
        targetPinyin = "niàn",
        targetTranslation = "Membaca lantang",
        correctAnswer = "Membaca lantang",
        audioToSpeak = "念",
        pictureOptions = listOf(
            PictureOption("u147_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u147_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s2_p2_opt2_1", "Membaca lantang", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u147_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u147_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "写作",
        targetPinyin = "xiězuò",
        targetTranslation = "Menulis / mengarang",
        correctAnswer = "Menulis / mengarang",
        audioToSpeak = "写作",
        pictureOptions = listOf(
            PictureOption("u147_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u147_s2_p2_q3_pc1_opt3", "Menulis / mengarang", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u147_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u147_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s2_p2_m3_1", "写作", "xiězuò", "Menulis / mengarang"),
            MatchPairItem("u147_s2_p2_m3_2", "印刷", "yìnshuā", "Mencetak"),
            MatchPairItem("u147_s2_p2_m3_3", "念", "niàn", "Membaca lantang")
        )
    ),

    Exercise(
        id = "u147_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencetak",
        sentenceWithBlank = "印刷 (________)",
        targetHanzi = "印刷",
        targetPinyin = "yìnshuā",
        correctAnswer = "yinshua",
        keyboardKeys = listOf("y", "i", "n", "s", "h", "u", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "印刷"
    ),

    Exercise(
        id = "u147_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membaca lantang",
        sentenceWithBlank = "念 (________)",
        targetHanzi = "念",
        targetPinyin = "niàn",
        correctAnswer = "nian",
        keyboardKeys = listOf("n", "i", "a", "e", "o", "u", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "念"
    ),

    Exercise(
        id = "u147_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本书 印刷 得 很 清楚。",
        targetPinyin = "Zhèběnshū yìnshuā de hěn qīngchu.",
        targetTranslation = "Buku ini dicetak dengan sangat jelas.",
        correctAnswer = "Buku ini dicetak dengan sangat jelas.",
        audioToSpeak = "这本书印刷得很清楚。",
        options = listOf(
            "Buku ini dicetak dengan sangat jelas.",
            "Adik perempuan berlatih menulis Mandarin setiap hari.",
            "Dia pandai mengekspresikan diri.",
            "Saya berbicara mewakili semua orang."
        )
    ),

    Exercise(
        id = "u147_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妹妹 每天 练习 中文 写作。",
        targetPinyin = "Mèimei měitiān liànxí Zhōngwén xiězuò.",
        targetTranslation = "Adik perempuan berlatih menulis Mandarin setiap hari.",
        correctAnswer = "Adik perempuan berlatih menulis Mandarin setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "妹妹每天练习中文写作。",
        options = listOf(
            "Adik perempuan berlatih menulis Mandarin setiap hari.",
            "Data menunjukkan situasinya sedang membaik.",
            "Buket bunga ini mewakili ketulusan saya.",
            "Struktur artikelnya sangat jelas."
        )
    ),

    Exercise(
        id = "u147_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ini dicetak dengan sangat jelas.",
        targetHanzi = "这本书 印刷 得 很 清楚。",
        targetPinyin = "Zhèběnshū yìnshuā de hěn qīngchu.",
        wordChips = listOf("这本书:Zhèběnshū", "印刷:yìnshuā", "清楚。:qīngchu.", "很:hěn", "得:de"),
        correctAnswer = "这本书,印刷,得,很,清楚。",
        illustrationRes = 0,
        audioToSpeak = "这本书印刷得很清楚。"
    ),

    Exercise(
        id = "u147_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan berlatih menulis Mandarin setiap hari.",
        targetHanzi = "妹妹 每天 练习 中文 写作。",
        targetPinyin = "Mèimei měitiān liànxí Zhōngwén xiězuò.",
        wordChips = listOf("妹妹:Mèimei", "写作。:xiězuò.", "练习:liànxí", "每天:měitiān", "中文:Zhōngwén"),
        correctAnswer = "妹妹,每天,练习,中文,写作。",
        audioToSpeak = "妹妹每天练习中文写作。"
    )
)
