package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 44 - Stage 4: Segar, Lama/Bekas & Makanan Antar
 * Kosakata: 新鲜 (xīnxiān), 旧 (jiù), 外卖 (wàimài)
 */

val bab44Stage4Part1Exercises = listOf(
    Exercise(
        id = "u44_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早市的蔬菜特别新鲜",
        targetPinyin = "Zǎoshì de shūcài tèbié xīnxiān",
        targetTranslation = "Sayuran di pasar pagi sangat segar.",
        dialogueSpeakerText = "今晚太累点份外卖吧",
        dialogueSpeakerPinyin = "Jīnwǎn tàilèi diǎnfèn wàimài ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新鲜:xīnxiān", "特别:tèbié", "的:de", "早市:Zǎoshì", "蔬菜:shūcài"),
        correctAnswer = "早市,的,蔬菜,特别,新鲜",
        audioToSpeak = "早市的蔬菜特别新鲜。"
    ),
    Exercise(
        id = "u44_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚太累点份外卖吧",
        targetPinyin = "Jīnwǎn tàilèi diǎnfèn wàimài ba",
        targetTranslation = "Malam ini terlalu lelah, pesan makanan antar yuk.",
        dialogueSpeakerText = "早市的蔬菜特别新鲜",
        dialogueSpeakerPinyin = "Zǎoshì de shūcài tèbié xīnxiān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("太累:tàilèi", "吧:ba", "点份:diǎnfèn", "外卖:wàimài", "今晚:Jīnwǎn"),
        correctAnswer = "今晚,太累,点份,外卖,吧",
        audioToSpeak = "今晚太累点份外卖吧。"
    ),
    Exercise(
        id = "u44_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早市的蔬菜特别新鲜",
        targetPinyin = "Zǎoshì de shūcài tèbié xīnxiān",
        targetTranslation = "Sayuran di pasar pagi sangat segar.",
        sentenceWithBlank = "____ 的 蔬菜 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早市:Zǎoshì", "新鲜:xīnxiān", "特别:tèbié", "的:de"),
        correctAnswer = "早市,新鲜",
        audioToSpeak = "早市的蔬菜特别新鲜。"
    ),
    Exercise(
        id = "u44_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚太累点份外卖吧",
        targetPinyin = "Jīnwǎn tàilèi diǎnfèn wàimài ba",
        targetTranslation = "Malam ini terlalu lelah, pesan makanan antar yuk.",
        sentenceWithBlank = "____ 太累 点份 外卖 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "吧:ba", "太累:tàilèi", "点份:diǎnfèn"),
        correctAnswer = "今晚,吧",
        audioToSpeak = "今晚太累点份外卖吧。"
    ),
    Exercise(
        id = "u44_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新鲜",
        targetPinyin = "xīnxiān",
        targetTranslation = "segar",
        correctAnswer = "segar",
        audioToSpeak = "新鲜",
        pictureOptions = listOf(
            PictureOption("u44_s4_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u44_s4_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u44_s4_p1_p1_1", "segar", "", R.drawable.art_food_tomato, true),
            PictureOption("u44_s4_p1_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u44_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旧",
        targetPinyin = "jiù",
        targetTranslation = "lama / bekas",
        correctAnswer = "lama / bekas",
        audioToSpeak = "旧",
        pictureOptions = listOf(
            PictureOption("u44_s4_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u44_s4_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u44_s4_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u44_s4_p1_p2_1", "lama / bekas", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u44_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s4_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u44_s4_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u44_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u44_s4_p1_q3_pc1_opt2", "bank", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u44_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s4_p1_q3_pc2_opt4", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s4_p1_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u44_s4_p1_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u44_s4_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u44_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p1_q3_1", "新鲜", "xīnxiān", "segar"),
            MatchPairItem("u44_s4_p1_q3_2", "旧", "jiù", "lama / bekas"),
            MatchPairItem("u44_s4_p1_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s4_p1_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segar",
        sentenceWithBlank = "新鲜 (________)",
        targetHanzi = "新鲜",
        targetPinyin = "xīnxiān",
        correctAnswer = "xinxian",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "新鲜"
    ),
    Exercise(
        id = "u44_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lama / bekas",
        sentenceWithBlank = "旧 (________)",
        targetHanzi = "旧",
        targetPinyin = "jiù",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "旧"
    ),
    Exercise(
        id = "u44_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早市 的 蔬菜 特别 新鲜",
        targetPinyin = "Zǎoshì de shūcài tèbié xīnxiān",
        targetTranslation = "Sayuran di pasar pagi sangat segar.",
        options = listOf(
            "Sayuran di pasar pagi sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sayuran di pasar pagi sangat segar.",
        audioToSpeak = "早市的蔬菜特别新鲜。"
    ),
    Exercise(
        id = "u44_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 太累 点份 外卖 吧",
        targetPinyin = "Jīnwǎn tàilèi diǎnfèn wàimài ba",
        targetTranslation = "Malam ini terlalu lelah, pesan makanan antar yuk.",
        options = listOf(
            "Malam ini terlalu lelah, pesan makanan antar yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam ini terlalu lelah, pesan makanan antar yuk.",
        audioToSpeak = "今晚太累点份外卖吧。"
    ),
    Exercise(
        id = "u44_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早市 的 蔬菜 特别 新鲜",
        targetPinyin = "Zǎoshì de shūcài tèbié xīnxiān",
        targetTranslation = "Sayuran di pasar pagi sangat segar.",
        sentenceWithBlank = "Sayuran di pasar pagi sangat ________.",
        options = listOf("kartu kredit", "kartu bank", "bank", "segar"),
        correctAnswer = "segar",
        audioToSpeak = "早市的蔬菜特别新鲜。"
    ),
    Exercise(
        id = "u44_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sayuran di pasar pagi sangat segar.",
        targetHanzi = "早市 的 蔬菜 特别 新鲜",
        targetPinyin = "Zǎoshì de shūcài tèbié xīnxiān",
        wordChips = listOf("新鲜:xīnxiān", "特别:tèbié", "的:de", "早市:Zǎoshì", "蔬菜:shūcài"),
        correctAnswer = "早市,的,蔬菜,特别,新鲜",
        illustrationRes = 0,
        audioToSpeak = "早市的蔬菜特别新鲜。"
    ),
    Exercise(
        id = "u44_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Malam ini terlalu lelah, pesan makanan antar yuk.",
        targetHanzi = "今晚 太累 点份 外卖 吧",
        targetPinyin = "Jīnwǎn tàilèi diǎnfèn wàimài ba",
        wordChips = listOf("太累:tàilèi", "吧:ba", "点份:diǎnfèn", "外卖:wàimài", "今晚:Jīnwǎn"),
        correctAnswer = "今晚,太累,点份,外卖,吧",
        audioToSpeak = "今晚太累点份外卖吧。"
    )
)

val bab44Stage4Part2Exercises = listOf(
    Exercise(
        id = "u44_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旧",
        targetPinyin = "jiù",
        targetTranslation = "lama / bekas",
        correctAnswer = "lama / bekas",
        audioToSpeak = "旧",
        pictureOptions = listOf(
            PictureOption("u44_s4_p2_p1_1", "lama / bekas", "", R.drawable.art_time_clock, true),
            PictureOption("u44_s4_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u44_s4_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u44_s4_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u44_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外卖",
        targetPinyin = "wàimài",
        targetTranslation = "makanan antar / delivery",
        correctAnswer = "makanan antar / delivery",
        audioToSpeak = "外卖",
        pictureOptions = listOf(
            PictureOption("u44_s4_p2_p2_1", "makanan antar / delivery", "", R.drawable.art_action_eat, true),
            PictureOption("u44_s4_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u44_s4_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u44_s4_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u44_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u44_s4_p2_q3_pc1_opt4", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s4_p2_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u44_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u44_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s4_p2_q3_pc2_opt2", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s4_p2_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u44_s4_p2_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u44_s4_p2_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u44_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p2_q3_1", "旧", "jiù", "lama / bekas"),
            MatchPairItem("u44_s4_p2_q3_2", "外卖", "wàimài", "makanan antar / delivery"),
            MatchPairItem("u44_s4_p2_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s4_p2_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lama / bekas",
        sentenceWithBlank = "旧 (________)",
        targetHanzi = "旧",
        targetPinyin = "jiù",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "旧"
    ),
    Exercise(
        id = "u44_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan antar / delivery",
        sentenceWithBlank = "外卖 (________)",
        targetHanzi = "外卖",
        targetPinyin = "wàimài",
        correctAnswer = "waimai",
        keyboardKeys = listOf("w", "a", "i", "m", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "外卖"
    ),
    Exercise(
        id = "u44_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我把家里 不再看的 旧书 捐给了 社区 图书馆",
        targetPinyin = "Wǒbǎjiālǐ búzàikànde jiùshū juāngěile shèqū túshūguǎn",
        targetTranslation = "Saya menyumbangkan buku lama yang tidak dibaca lagi ke perpustakaan warga.",
        options = listOf(
            "Saya menyumbangkan buku lama yang tidak dibaca lagi ke perpustakaan warga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menyumbangkan buku lama yang tidak dibaca lagi ke perpustakaan warga.",
        audioToSpeak = "我把家里不再看的旧书捐给了社区图书馆。"
    ),
    Exercise(
        id = "u44_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然点 外卖很 省事但 自己买 新鲜食材 做饭更健康",
        targetPinyin = "Suīrándiǎn wàimàihěn shěngshìdàn zìjǐmǎi xīnxiānshícái zuòfàngèngjiànkāng",
        targetTranslation = "Meskipun pesan delivery praktis, beli bahan segar masak sendiri lebih sehat.",
        options = listOf(
            "Meskipun pesan delivery praktis, beli bahan segar masak sendiri lebih sehat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meskipun pesan delivery praktis, beli bahan segar masak sendiri lebih sehat.",
        audioToSpeak = "虽然点外卖很省事但自己买新鲜食材做饭更健康。"
    ),
    Exercise(
        id = "u44_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我把家里 不再看的 旧书 捐给了 社区 图书馆",
        targetPinyin = "Wǒbǎjiālǐ búzàikànde jiùshū juāngěile shèqū túshūguǎn",
        targetTranslation = "Saya menyumbangkan buku lama yang tidak dibaca lagi ke perpustakaan warga.",
        sentenceWithBlank = "Saya menyumbangkan buku ________ yang tidak dibaca lagi ke perpustakaan warga.",
        options = listOf("lama", "kartu kredit", "bank", "kartu bank"),
        correctAnswer = "lama",
        audioToSpeak = "我把家里不再看的旧书捐给了社区图书馆。"
    ),
    Exercise(
        id = "u44_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menyumbangkan buku lama yang tidak dibaca lagi ke perpustakaan warga.",
        targetHanzi = "我把家里 不再看的 旧书 捐给了 社区 图书馆",
        targetPinyin = "Wǒbǎjiālǐ búzàikànde jiùshū juāngěile shèqū túshūguǎn",
        wordChips = listOf("我把家里:Wǒbǎjiālǐ", "捐给了:juāngěile", "图书馆:túshūguǎn", "旧书:jiùshū", "社区:shèqū", "不再看的:búzàikànde"),
        correctAnswer = "我把家里,不再看的,旧书,捐给了,社区,图书馆",
        illustrationRes = 0,
        audioToSpeak = "我把家里不再看的旧书捐给了社区图书馆。"
    ),
    Exercise(
        id = "u44_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meskipun pesan delivery praktis, beli bahan segar masak sendiri lebih sehat.",
        targetHanzi = "虽然点 外卖很 省事但 自己买 新鲜食材 做饭更健康",
        targetPinyin = "Suīrándiǎn wàimàihěn shěngshìdàn zìjǐmǎi xīnxiānshícái zuòfàngèngjiànkāng",
        wordChips = listOf("虽然点:Suīrándiǎn", "外卖很:wàimàihěn", "做饭更健康:zuòfàngèngjiànkāng", "自己买:zìjǐmǎi", "省事但:shěngshìdàn", "新鲜食材:xīnxiānshícái"),
        correctAnswer = "虽然点,外卖很,省事但,自己买,新鲜食材,做饭更健康",
        audioToSpeak = "虽然点外卖很省事但自己买新鲜食材做饭更健康。"
    )
)
