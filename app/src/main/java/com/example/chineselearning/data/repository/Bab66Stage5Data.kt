package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab66Stage5Part1Exercises = listOf(
    Exercise(
        id = "u66_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去寄信。",
        targetPinyin = "Wǒ qù jì xìn.",
        targetTranslation = "Saya pergi mengirim surat.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("寄:jì", "信。:xìn.", "我:Wǒ", "去:qù"),
        correctAnswer = "我,去,寄,信。",
        audioToSpeak = "我去寄信。"
    ),
    Exercise(
        id = "u66_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快赶火车吧！",
        targetPinyin = "Kuài gǎn huǒchē ba!",
        targetTranslation = "Cepat kejar keretanya!",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吧！:ba!", "快:Kuài", "赶:gǎn", "火车:huǒchē"),
        correctAnswer = "快,赶,火车,吧！",
        audioToSpeak = "快赶火车吧！"
    ),
    Exercise(
        id = "u66_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去寄信。",
        targetPinyin = "Wǒ qù jì xìn.",
        targetTranslation = "Saya pergi mengirim surat.",
        sentenceWithBlank = "____ 去 寄 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "信。:xìn.", "寄:jì", "去:qù"),
        correctAnswer = "我,信。",
        audioToSpeak = "我去寄信。"
    ),
    Exercise(
        id = "u66_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快赶火车吧！",
        targetPinyin = "Kuài gǎn huǒchē ba!",
        targetTranslation = "Cepat kejar keretanya!",
        sentenceWithBlank = "____ 赶 火车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "吧！:ba!", "赶:gǎn", "火车:huǒchē"),
        correctAnswer = "快,吧！",
        audioToSpeak = "快赶火车吧！"
    ),
    Exercise(
        id = "u66_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寄",
        targetPinyin = "jì",
        targetTranslation = "Mengirim (pos/paket)",
        correctAnswer = "Mengirim (pos/paket)",
        audioToSpeak = "寄",
        pictureOptions = listOf(
            PictureOption("u66_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u66_s5_p1_opt1_1", "Mengirim (pos/paket)", "", R.drawable.art_edu_classroom, true),
            PictureOption("u66_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u66_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u66_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "待",
        targetPinyin = "dāi",
        targetTranslation = "Tinggal / berada",
        correctAnswer = "Tinggal / berada",
        audioToSpeak = "待",
        pictureOptions = listOf(
            PictureOption("u66_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u66_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u66_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u66_s5_p1_opt2_1", "Tinggal / berada", "", R.drawable.art_tour_hotel, true)
        )
    ),

    Exercise(
        id = "u66_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶",
        targetPinyin = "gǎn",
        targetTranslation = "Bergegas / mengejar",
        correctAnswer = "Bergegas / mengejar",
        audioToSpeak = "赶",
        pictureOptions = listOf(
            PictureOption("u66_s5_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u66_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u66_s5_p1_q3_pc1_opt3", "Bergegas / mengejar", "", R.drawable.art_digi_camera, true),
            PictureOption("u66_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u66_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s5_p1_m3_1", "寄", "jì", "Mengirim (pos/paket)"),
            MatchPairItem("u66_s5_p1_m3_2", "待", "dāi", "Tinggal / berada"),
            MatchPairItem("u66_s5_p1_m3_3", "赶", "gǎn", "Bergegas / mengejar")
        )
    ),

    Exercise(
        id = "u66_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengirim (pos/paket)",
        sentenceWithBlank = "寄 (________)",
        targetHanzi = "寄",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "寄"
    ),

    Exercise(
        id = "u66_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tinggal / berada",
        sentenceWithBlank = "待 (________)",
        targetHanzi = "待",
        targetPinyin = "dāi",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "待"
    ),

    Exercise(
        id = "u66_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 寄 信。",
        targetPinyin = "Wǒ qù jì xìn.",
        targetTranslation = "Saya pergi mengirim surat.",
        correctAnswer = "Saya pergi mengirim surat.",
        audioToSpeak = "我去寄信。",
        options = listOf(
            "Saya pergi mengirim surat.",
            "Perusahaan membayar gaji tepat waktu setiap bulan.",
            "Saya bisa menggunakan komputer.",
            "Ini sangat praktis."
        )
    ),

    Exercise(
        id = "u66_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "快 赶 火车 吧！",
        targetPinyin = "Kuài gǎn huǒchē ba!",
        targetTranslation = "Cepat kejar keretanya!",
        correctAnswer = "Cepat kejar keretanya!",
        illustrationRes = 0,
        audioToSpeak = "快赶火车吧！",
        options = listOf(
            "Cepat kejar keretanya!",
            "Akhir pekan saya ingin tinggal di rumah.",
            "Saya mengirim paket untuk ibu.",
            "Selamat atas keberhasilanmu!"
        )
    ),

    Exercise(
        id = "u66_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi mengirim surat.",
        targetHanzi = "我 去 寄 信。",
        targetPinyin = "Wǒ qù jì xìn.",
        wordChips = listOf("寄:jì", "信。:xìn.", "我:Wǒ", "去:qù"),
        correctAnswer = "我,去,寄,信。",
        illustrationRes = 0,
        audioToSpeak = "我去寄信。"
    ),

    Exercise(
        id = "u66_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cepat kejar keretanya!",
        targetHanzi = "快 赶 火车 吧！",
        targetPinyin = "Kuài gǎn huǒchē ba!",
        wordChips = listOf("吧！:ba!", "快:Kuài", "赶:gǎn", "火车:huǒchē"),
        correctAnswer = "快,赶,火车,吧！",
        audioToSpeak = "快赶火车吧！"
    )
)

val bab66Stage5Part2Exercises = listOf(
    Exercise(
        id = "u66_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "待",
        targetPinyin = "dāi",
        targetTranslation = "Tinggal / berada",
        correctAnswer = "Tinggal / berada",
        audioToSpeak = "待",
        pictureOptions = listOf(
            PictureOption("u66_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u66_s5_p2_opt1_1", "Tinggal / berada", "", R.drawable.art_tour_hotel, true),
            PictureOption("u66_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u66_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u66_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶",
        targetPinyin = "gǎn",
        targetTranslation = "Bergegas / mengejar",
        correctAnswer = "Bergegas / mengejar",
        audioToSpeak = "赶",
        pictureOptions = listOf(
            PictureOption("u66_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u66_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u66_s5_p2_opt2_1", "Bergegas / mengejar", "", R.drawable.art_digi_camera, true),
            PictureOption("u66_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u66_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寄",
        targetPinyin = "jì",
        targetTranslation = "Mengirim (pos/paket)",
        correctAnswer = "Mengirim (pos/paket)",
        audioToSpeak = "寄",
        pictureOptions = listOf(
            PictureOption("u66_s5_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u66_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u66_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u66_s5_p2_q3_pc1_opt2", "Mengirim (pos/paket)", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u66_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s5_p2_m3_1", "寄", "jì", "Mengirim (pos/paket)"),
            MatchPairItem("u66_s5_p2_m3_2", "待", "dāi", "Tinggal / berada"),
            MatchPairItem("u66_s5_p2_m3_3", "赶", "gǎn", "Bergegas / mengejar")
        )
    ),

    Exercise(
        id = "u66_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tinggal / berada",
        sentenceWithBlank = "待 (________)",
        targetHanzi = "待",
        targetPinyin = "dāi",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "待"
    ),

    Exercise(
        id = "u66_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bergegas / mengejar",
        sentenceWithBlank = "赶 (________)",
        targetHanzi = "赶",
        targetPinyin = "gǎn",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "赶"
    ),

    Exercise(
        id = "u66_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 周末 想 待 在 家里。",
        targetPinyin = "Wǒ zhōumò xiǎng dāi zài jiālǐ.",
        targetTranslation = "Akhir pekan saya ingin tinggal di rumah.",
        correctAnswer = "Akhir pekan saya ingin tinggal di rumah.",
        audioToSpeak = "我周末想待在家里。",
        options = listOf(
            "Akhir pekan saya ingin tinggal di rumah.",
            "Saya bisa menggunakan komputer.",
            "Ini sangat praktis.",
            "Uang ini digunakan untuk membeli peralatan baru."
        )
    ),

    Exercise(
        id = "u66_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 给 妈妈 寄 了 包裹。",
        targetPinyin = "Wǒ gěi māma jì le bāoguǒ.",
        targetTranslation = "Saya mengirim paket untuk ibu.",
        correctAnswer = "Saya mengirim paket untuk ibu.",
        illustrationRes = 0,
        audioToSpeak = "我给妈妈寄了包裹。",
        options = listOf(
            "Saya mengirim paket untuk ibu.",
            "Akhir pekan saya ingin tinggal di rumah.",
            "Selamat atas keberhasilanmu!",
            "Harga di sini sangat rendah."
        )
    ),

    Exercise(
        id = "u66_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya ingin tinggal di rumah.",
        targetHanzi = "我 周末 想 待 在 家里。",
        targetPinyin = "Wǒ zhōumò xiǎng dāi zài jiālǐ.",
        wordChips = listOf("家里。:jiālǐ.", "在:zài", "我:Wǒ", "想:xiǎng", "待:dāi", "周末:zhōumò"),
        correctAnswer = "我,周末,想,待,在,家里。",
        illustrationRes = 0,
        audioToSpeak = "我周末想待在家里。"
    ),

    Exercise(
        id = "u66_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mengirim paket untuk ibu.",
        targetHanzi = "我 给 妈妈 寄 了 包裹。",
        targetPinyin = "Wǒ gěi māma jì le bāoguǒ.",
        wordChips = listOf("我:Wǒ", "妈妈:māma", "了:le", "包裹。:bāoguǒ.", "寄:jì", "给:gěi"),
        correctAnswer = "我,给,妈妈,寄,了,包裹。",
        audioToSpeak = "我给妈妈寄了包裹。"
    )
)
