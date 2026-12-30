package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab106Stage8Part1Exercises = listOf(
    Exercise(
        id = "u106_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天喂小狗。",
        targetPinyin = "Wǒ měitiān wèi xiǎogǒu.",
        targetTranslation = "Aku memberi makan anak anjing setiap hari.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喂:wèi", "每天:měitiān", "我:Wǒ", "小狗。:xiǎogǒu."),
        correctAnswer = "我,每天,喂,小狗。",
        audioToSpeak = "我每天喂小狗。"
    ),
    Exercise(
        id = "u106_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们采取新办法。",
        targetPinyin = "Wǒmen cǎiqǔ xīn bànfǎ.",
        targetTranslation = "Kami menerapkan cara baru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新:xīn", "办法。:bànfǎ.", "采取:cǎiqǔ", "我们:Wǒmen"),
        correctAnswer = "我们,采取,新,办法。",
        audioToSpeak = "我们采取新办法。"
    ),
    Exercise(
        id = "u106_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天喂小狗。",
        targetPinyin = "Wǒ měitiān wèi xiǎogǒu.",
        targetTranslation = "Aku memberi makan anak anjing setiap hari.",
        sentenceWithBlank = "____ 每天 喂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "小狗。:xiǎogǒu.", "喂:wèi", "每天:měitiān"),
        correctAnswer = "我,小狗。",
        audioToSpeak = "我每天喂小狗。"
    ),
    Exercise(
        id = "u106_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们采取新办法。",
        targetPinyin = "Wǒmen cǎiqǔ xīn bànfǎ.",
        targetTranslation = "Kami menerapkan cara baru.",
        sentenceWithBlank = "____ 采取 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "办法。:bànfǎ.", "新:xīn", "采取:cǎiqǔ"),
        correctAnswer = "我们,办法。",
        audioToSpeak = "我们采取新办法。"
    ),
    Exercise(
        id = "u106_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采取",
        targetPinyin = "cǎiqǔ",
        targetTranslation = "Mengambil langkah",
        correctAnswer = "Mengambil langkah",
        audioToSpeak = "采取",
        pictureOptions = listOf(
            PictureOption("u106_s8_p1_opt1_1", "Mengambil langkah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u106_s8_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u106_s8_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s8_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u106_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        targetTranslation = "Memberi makan",
        correctAnswer = "Memberi makan",
        audioToSpeak = "喂",
        pictureOptions = listOf(
            PictureOption("u106_s8_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u106_s8_p1_opt2_1", "Memberi makan", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u106_s8_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u106_s8_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u106_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s8_p1_m3_1", "采取", "cǎiqǔ", "Mengambil langkah"),
            MatchPairItem("u106_s8_p1_m3_2", "喂", "wèi", "Memberi makan")
        )
    ),

    Exercise(
        id = "u106_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengambil langkah",
        sentenceWithBlank = "采取 (________)",
        targetHanzi = "采取",
        targetPinyin = "cǎiqǔ",
        correctAnswer = "caiqu",
        keyboardKeys = listOf("c", "a", "i", "q", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "采取"
    ),

    Exercise(
        id = "u106_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberi makan",
        sentenceWithBlank = "喂 (________)",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "喂"
    ),

    Exercise(
        id = "u106_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 喂 小狗。",
        targetPinyin = "Wǒ měitiān wèi xiǎogǒu.",
        targetTranslation = "Aku memberi makan anak anjing setiap hari.",
        correctAnswer = "Aku memberi makan anak anjing setiap hari.",
        audioToSpeak = "我每天喂小狗。",
        options = listOf(
            "Aku memberi makan anak anjing setiap hari.",
            "Bar itu sangat besar.",
            "Besok adalah hari peringatan ayah dan ibu.",
            "Malam hari kami pergi ke bar mendengarkan musik."
        )
    ),

    Exercise(
        id = "u106_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 采取 新 办法。",
        targetPinyin = "Wǒmen cǎiqǔ xīn bànfǎ.",
        targetTranslation = "Kami menerapkan cara baru.",
        correctAnswer = "Kami menerapkan cara baru.",
        illustrationRes = 0,
        audioToSpeak = "我们采取新办法。",
        options = listOf(
            "Kami menerapkan cara baru.",
            "Semua orang berjalan pelan mengelilingi taman.",
            "Orang tua itu perlahan menaiki tangga.",
            "Aku memberi makan anak anjing setiap hari."
        )
    ),

    Exercise(
        id = "u106_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku memberi makan anak anjing setiap hari.",
        targetHanzi = "我 每天 喂 小狗。",
        targetPinyin = "Wǒ měitiān wèi xiǎogǒu.",
        wordChips = listOf("喂:wèi", "每天:měitiān", "我:Wǒ", "小狗。:xiǎogǒu."),
        correctAnswer = "我,每天,喂,小狗。",
        illustrationRes = 0,
        audioToSpeak = "我每天喂小狗。"
    ),

    Exercise(
        id = "u106_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menerapkan cara baru.",
        targetHanzi = "我们 采取 新 办法。",
        targetPinyin = "Wǒmen cǎiqǔ xīn bànfǎ.",
        wordChips = listOf("新:xīn", "办法。:bànfǎ.", "采取:cǎiqǔ", "我们:Wǒmen"),
        correctAnswer = "我们,采取,新,办法。",
        audioToSpeak = "我们采取新办法。"
    )
)

val bab106Stage8Part2Exercises = listOf(
    Exercise(
        id = "u106_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        targetTranslation = "Memberi makan",
        correctAnswer = "Memberi makan",
        audioToSpeak = "喂",
        pictureOptions = listOf(
            PictureOption("u106_s8_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s8_p2_opt1_1", "Memberi makan", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u106_s8_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s8_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u106_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采取",
        targetPinyin = "cǎiqǔ",
        targetTranslation = "Mengambil langkah",
        correctAnswer = "Mengambil langkah",
        audioToSpeak = "采取",
        pictureOptions = listOf(
            PictureOption("u106_s8_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s8_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u106_s8_p2_q2_pc1_opt1", "Mengambil langkah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u106_s8_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u106_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s8_p2_m2_1", "采取", "cǎiqǔ", "Mengambil langkah"),
            MatchPairItem("u106_s8_p2_m2_2", "喂", "wèi", "Memberi makan")
        )
    ),

    Exercise(
        id = "u106_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberi makan",
        sentenceWithBlank = "喂 (________)",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "喂"
    ),

    Exercise(
        id = "u106_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 喜欢 在 公园 喂 小鸟。",
        targetPinyin = "Mèimei xǐhuan zài gōngyuán wèi xiǎoniǎo.",
        targetTranslation = "Adik perempuan suka memberi makan burung di taman.",
        correctAnswer = "Adik perempuan suka memberi makan burung di taman.",
        audioToSpeak = "妹妹喜欢在公园喂小鸟。",
        options = listOf(
            "Adik perempuan suka memberi makan burung di taman.",
            "Besok adalah hari peringatan ayah dan ibu.",
            "Malam hari kami pergi ke bar mendengarkan musik.",
            "Aku sering kali pergi ke taman."
        )
    ),

    Exercise(
        id = "u106_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 已经 采取 了 好 办法。",
        targetPinyin = "Xuéxiào yǐjīng cǎiqǔ le hǎo bànfǎ.",
        targetTranslation = "Sekolah sudah mengambil langkah yang baik.",
        correctAnswer = "Sekolah sudah mengambil langkah yang baik.",
        illustrationRes = 0,
        audioToSpeak = "学校已经采取了好办法。",
        options = listOf(
            "Sekolah sudah mengambil langkah yang baik.",
            "Orang tua itu perlahan menaiki tangga.",
            "Aku memberi makan anak anjing setiap hari.",
            "Kami menerapkan cara baru."
        )
    ),

    Exercise(
        id = "u106_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan suka memberi makan burung di taman.",
        targetHanzi = "妹妹 喜欢 在 公园 喂 小鸟。",
        targetPinyin = "Mèimei xǐhuan zài gōngyuán wèi xiǎoniǎo.",
        wordChips = listOf("在:zài", "喂:wèi", "妹妹:Mèimei", "公园:gōngyuán", "小鸟。:xiǎoniǎo.", "喜欢:xǐhuan"),
        correctAnswer = "妹妹,喜欢,在,公园,喂,小鸟。",
        illustrationRes = 0,
        audioToSpeak = "妹妹喜欢在公园喂小鸟。"
    ),

    Exercise(
        id = "u106_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah sudah mengambil langkah yang baik.",
        targetHanzi = "学校 已经 采取 了 好 办法。",
        targetPinyin = "Xuéxiào yǐjīng cǎiqǔ le hǎo bànfǎ.",
        wordChips = listOf("采取:cǎiqǔ", "学校:Xuéxiào", "办法。:bànfǎ.", "好:hǎo", "已经:yǐjīng", "了:le"),
        correctAnswer = "学校,已经,采取,了,好,办法。",
        audioToSpeak = "学校已经采取了好办法。"
    )
)
