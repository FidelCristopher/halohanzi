package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 52 - Stage 6: Mudah, Memilih & Hilang
 * Kosakata: 容易 (róngyì), 选择 (xuǎnzé), 不见 (bújiàn)
 */

val bab52Stage6Part1Exercises = listOf(
    Exercise(
        id = "u52_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坚持每天练习其实不容易",
        targetPinyin = "Jiānchí měitiān liànxí qíshíbù róngyì",
        targetTranslation = "Konsisten berlatih setiap hari sebenarnya tidak mudah.",
        dialogueSpeakerText = "这是我自己的选择",
        dialogueSpeakerPinyin = "Zhèshì wǒ zìjǐ de xuǎnzé",
        dialogueBlankIsFirst = true,
        wordChips = listOf("其实不:qíshíbù", "每天:měitiān", "容易:róngyì", "坚持:Jiānchí", "练习:liànxí"),
        correctAnswer = "坚持,每天,练习,其实不,容易",
        audioToSpeak = "坚持每天练习其实不容易。"
    ),
    Exercise(
        id = "u52_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我自己的选择",
        targetPinyin = "Zhèshì wǒ zìjǐ de xuǎnzé",
        targetTranslation = "Ini adalah pilihan saya sendiri.",
        dialogueSpeakerText = "坚持每天练习其实不容易",
        dialogueSpeakerPinyin = "Jiānchí měitiān liànxí qíshíbù róngyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("自己:zìjǐ", "选择:xuǎnzé", "我:wǒ", "这是:Zhèshì", "的:de"),
        correctAnswer = "这是,我,自己,的,选择",
        audioToSpeak = "这是我自己的选择。"
    ),
    Exercise(
        id = "u52_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坚持每天练习其实不容易",
        targetPinyin = "Jiānchí měitiān liànxí qíshíbù róngyì",
        targetTranslation = "Konsisten berlatih setiap hari sebenarnya tidak mudah.",
        sentenceWithBlank = "____ 每天 练习 其实不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坚持:Jiānchí", "容易:róngyì", "其实不:qíshíbù", "每天:měitiān"),
        correctAnswer = "坚持,容易",
        audioToSpeak = "坚持每天练习其实不容易。"
    ),
    Exercise(
        id = "u52_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我自己的选择",
        targetPinyin = "Zhèshì wǒ zìjǐ de xuǎnzé",
        targetTranslation = "Ini adalah pilihan saya sendiri.",
        sentenceWithBlank = "____ 我 自己 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "选择:xuǎnzé", "自己:zìjǐ", "我:wǒ"),
        correctAnswer = "这是,选择",
        audioToSpeak = "这是我自己的选择。"
    ),
    Exercise(
        id = "u52_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "容易",
        targetPinyin = "róngyì",
        targetTranslation = "mudah / gampang",
        correctAnswer = "mudah / gampang",
        audioToSpeak = "容易",
        pictureOptions = listOf(
            PictureOption("u52_s6_p1_p1_1", "mudah / gampang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s6_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u52_s6_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u52_s6_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u52_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选择",
        targetPinyin = "xuǎnzé",
        targetTranslation = "memilih / opsi",
        correctAnswer = "memilih / opsi",
        audioToSpeak = "选择",
        pictureOptions = listOf(
            PictureOption("u52_s6_p1_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u52_s6_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u52_s6_p1_p2_1", "memilih / opsi", "", R.drawable.art_food_noodles, true),
            PictureOption("u52_s6_p1_p2_3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u52_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s6_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u52_s6_p1_q3_pc1_opt3", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s6_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u52_s6_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u52_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s6_p1_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u52_s6_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u52_s6_p1_q3_pc2_opt3", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s6_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u52_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s6_p1_q3_1", "容易", "róngyì", "mudah / gampang"),
            MatchPairItem("u52_s6_p1_q3_2", "选择", "xuǎnzé", "memilih / opsi"),
            MatchPairItem("u52_s6_p1_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s6_p1_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mudah / gampang",
        sentenceWithBlank = "容易 (________)",
        targetHanzi = "容易",
        targetPinyin = "róngyì",
        correctAnswer = "rongyi",
        keyboardKeys = listOf("r", "o", "n", "g", "y", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "容易"
    ),
    Exercise(
        id = "u52_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih / opsi",
        sentenceWithBlank = "选择 (________)",
        targetHanzi = "选择",
        targetPinyin = "xuǎnzé",
        correctAnswer = "xuanze",
        keyboardKeys = listOf("x", "u", "a", "n", "z", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "选择"
    ),
    Exercise(
        id = "u52_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 每天 练习 其实不 容易",
        targetPinyin = "Jiānchí měitiān liànxí qíshíbù róngyì",
        targetTranslation = "Konsisten berlatih setiap hari sebenarnya tidak mudah.",
        options = listOf(
            "Konsisten berlatih setiap hari sebenarnya tidak mudah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Konsisten berlatih setiap hari sebenarnya tidak mudah.",
        audioToSpeak = "坚持每天练习其实不容易。"
    ),
    Exercise(
        id = "u52_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是 我 自己 的 选择",
        targetPinyin = "Zhèshì wǒ zìjǐ de xuǎnzé",
        targetTranslation = "Ini adalah pilihan saya sendiri.",
        options = listOf(
            "Ini adalah pilihan saya sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini adalah pilihan saya sendiri.",
        audioToSpeak = "这是我自己的选择。"
    ),
    Exercise(
        id = "u52_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坚持 每天 练习 其实不 容易",
        targetPinyin = "Jiānchí měitiān liànxí qíshíbù róngyì",
        targetTranslation = "Konsisten berlatih setiap hari sebenarnya tidak mudah.",
        sentenceWithBlank = "Konsisten berlatih setiap hari sebenarnya tidak ________.",
        options = listOf("mudah", "partikel disposisi bǎ", "berubah menjadi", "oleh (penanda pasif)"),
        correctAnswer = "mudah",
        audioToSpeak = "坚持每天练习其实不容易。"
    ),
    Exercise(
        id = "u52_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Konsisten berlatih setiap hari sebenarnya tidak mudah.",
        targetHanzi = "坚持 每天 练习 其实不 容易",
        targetPinyin = "Jiānchí měitiān liànxí qíshíbù róngyì",
        wordChips = listOf("其实不:qíshíbù", "每天:měitiān", "容易:róngyì", "坚持:Jiānchí", "练习:liànxí"),
        correctAnswer = "坚持,每天,练习,其实不,容易",
        illustrationRes = 0,
        audioToSpeak = "坚持每天练习其实不容易。"
    ),
    Exercise(
        id = "u52_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ini adalah pilihan saya sendiri.",
        targetHanzi = "这是 我 自己 的 选择",
        targetPinyin = "Zhèshì wǒ zìjǐ de xuǎnzé",
        wordChips = listOf("自己:zìjǐ", "选择:xuǎnzé", "我:wǒ", "这是:Zhèshì", "的:de"),
        correctAnswer = "这是,我,自己,的,选择",
        audioToSpeak = "这是我自己的选择。"
    )
)

val bab52Stage6Part2Exercises = listOf(
    Exercise(
        id = "u52_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选择",
        targetPinyin = "xuǎnzé",
        targetTranslation = "memilih / opsi",
        correctAnswer = "memilih / opsi",
        audioToSpeak = "选择",
        pictureOptions = listOf(
            PictureOption("u52_s6_p2_p1_1", "memilih / opsi", "", R.drawable.art_food_noodles, true),
            PictureOption("u52_s6_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u52_s6_p2_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u52_s6_p2_p1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u52_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不见",
        targetPinyin = "bújiàn",
        targetTranslation = "hilang / raib",
        correctAnswer = "hilang / raib",
        audioToSpeak = "不见",
        pictureOptions = listOf(
            PictureOption("u52_s6_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u52_s6_p2_p2_1", "hilang / raib", "", R.drawable.art_mod_wrong, true),
            PictureOption("u52_s6_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u52_s6_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u52_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s6_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u52_s6_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u52_s6_p2_q3_pc1_opt4", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s6_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u52_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s6_p2_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u52_s6_p2_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u52_s6_p2_q3_pc2_opt2", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s6_p2_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u52_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s6_p2_q3_1", "选择", "xuǎnzé", "memilih / opsi"),
            MatchPairItem("u52_s6_p2_q3_2", "不见", "bújiàn", "hilang / raib"),
            MatchPairItem("u52_s6_p2_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s6_p2_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih / opsi",
        sentenceWithBlank = "选择 (________)",
        targetHanzi = "选择",
        targetPinyin = "xuǎnzé",
        correctAnswer = "xuanze",
        keyboardKeys = listOf("x", "u", "a", "n", "z", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "选择"
    ),
    Exercise(
        id = "u52_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilang / raib",
        sentenceWithBlank = "不见 (________)",
        targetHanzi = "不见",
        targetPinyin = "bújiàn",
        correctAnswer = "bujian",
        keyboardKeys = listOf("b", "u", "j", "i", "a", "n", "e", "o", "d", "g", "h", "l"),
        audioToSpeak = "不见"
    ),
    Exercise(
        id = "u52_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 还放在 桌上的 眼镜怎么 转眼就 不见了呢",
        targetPinyin = "Gāngcái háifàngzài zhuōshàngde yǎnjìngzěnme zhuǎnyǎnjiù bújiànlene",
        targetTranslation = "Kacamata yang tadi masih di atas meja kenapa sekejap sudah hilang ya?",
        options = listOf(
            "Kacamata yang tadi masih di atas meja kenapa sekejap sudah hilang ya?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kacamata yang tadi masih di atas meja kenapa sekejap sudah hilang ya?",
        audioToSpeak = "刚才还放在桌上的眼镜怎么转眼就不见了呢。"
    ),
    Exercise(
        id = "u52_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对人生的 重要选择 听听家人 建议再做 决定会更 稳妥",
        targetPinyin = "Miànduìrénshēngde zhòngyàoxuǎnzé tīngtingjiārén jiànyìzàizuò juédìnghuìgèng wěntuǒ",
        targetTranslation = "Menghadapi pilihan penting hidup, dengarkan saran keluarga sebelum memutuskan lebih bijak.",
        options = listOf(
            "Menghadapi pilihan penting hidup, dengarkan saran keluarga sebelum memutuskan lebih bijak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menghadapi pilihan penting hidup, dengarkan saran keluarga sebelum memutuskan lebih bijak.",
        audioToSpeak = "面对人生的重要选择听听家人建议再做决定会更稳妥。"
    ),
    Exercise(
        id = "u52_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚才 还放在 桌上的 眼镜怎么 转眼就 不见了呢",
        targetPinyin = "Gāngcái háifàngzài zhuōshàngde yǎnjìngzěnme zhuǎnyǎnjiù bújiànlene",
        targetTranslation = "Kacamata yang tadi masih di atas meja kenapa sekejap sudah hilang ya?",
        sentenceWithBlank = "Arti dari 「选择」 adalah ________.",
        options = listOf("berubah menjadi", "partikel disposisi bǎ", "oleh (penanda pasif)", "memilih"),
        correctAnswer = "memilih",
        audioToSpeak = "刚才还放在桌上的眼镜怎么转眼就不见了呢。"
    ),
    Exercise(
        id = "u52_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kacamata yang tadi masih di atas meja kenapa sekejap sudah hilang ya?",
        targetHanzi = "刚才 还放在 桌上的 眼镜怎么 转眼就 不见了呢",
        targetPinyin = "Gāngcái háifàngzài zhuōshàngde yǎnjìngzěnme zhuǎnyǎnjiù bújiànlene",
        wordChips = listOf("不见了呢:bújiànlene", "桌上的:zhuōshàngde", "转眼就:zhuǎnyǎnjiù", "眼镜怎么:yǎnjìngzěnme", "还放在:háifàngzài", "刚才:Gāngcái"),
        correctAnswer = "刚才,还放在,桌上的,眼镜怎么,转眼就,不见了呢",
        illustrationRes = 0,
        audioToSpeak = "刚才还放在桌上的眼镜怎么转眼就不见了呢。"
    ),
    Exercise(
        id = "u52_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menghadapi pilihan penting hidup, dengarkan saran keluarga sebelum memutuskan lebih bijak.",
        targetHanzi = "面对人生的 重要选择 听听家人 建议再做 决定会更 稳妥",
        targetPinyin = "Miànduìrénshēngde zhòngyàoxuǎnzé tīngtingjiārén jiànyìzàizuò juédìnghuìgèng wěntuǒ",
        wordChips = listOf("稳妥:wěntuǒ", "重要选择:zhòngyàoxuǎnzé", "听听家人:tīngtingjiārén", "面对人生的:Miànduìrénshēngde", "决定会更:juédìnghuìgèng", "建议再做:jiànyìzàizuò"),
        correctAnswer = "面对人生的,重要选择,听听家人,建议再做,决定会更,稳妥",
        audioToSpeak = "面对人生的重要选择听听家人建议再做决定会更稳妥。"
    )
)
