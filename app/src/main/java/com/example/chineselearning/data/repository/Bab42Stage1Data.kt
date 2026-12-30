package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 42 - Stage 1: Kantor, Rekan Kerja & Manajer
 * Kosakata: 办公室 (bàngōngshì), 同事 (tóngshì), 经理 (jīnglǐ)
 */

val bab42Stage1Part1Exercises = listOf(
    Exercise(
        id = "u42_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "同事们相处很融洽",
        targetPinyin = "Tóngshì men xiāngchǔ hěn róngqià",
        targetTranslation = "Para rekan kerja bergaul sangat akrab.",
        dialogueSpeakerText = "李经理正在办公室里",
        dialogueSpeakerPinyin = "Lǐ jīnglǐ zhèngzài bàngōngshì lǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "们:men", "融洽:róngqià", "相处:xiāngchǔ", "同事:Tóngshì"),
        correctAnswer = "同事,们,相处,很,融洽",
        audioToSpeak = "同事们相处很融洽。"
    ),
    Exercise(
        id = "u42_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "李经理正在办公室里",
        targetPinyin = "Lǐ jīnglǐ zhèngzài bàngōngshì lǐ",
        targetTranslation = "Manajer Li sedang berada di dalam kantor.",
        dialogueSpeakerText = "同事们相处很融洽",
        dialogueSpeakerPinyin = "Tóngshì men xiāngchǔ hěn róngqià",
        dialogueBlankIsFirst = false,
        wordChips = listOf("李:Lǐ", "里:lǐ", "正在:zhèngzài", "办公室:bàngōngshì", "经理:jīnglǐ"),
        correctAnswer = "李,经理,正在,办公室,里",
        audioToSpeak = "李经理正在办公室里。"
    ),
    Exercise(
        id = "u42_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "同事们相处很融洽",
        targetPinyin = "Tóngshì men xiāngchǔ hěn róngqià",
        targetTranslation = "Para rekan kerja bergaul sangat akrab.",
        sentenceWithBlank = "____ 们 相处 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("同事:Tóngshì", "融洽:róngqià", "很:hěn", "们:men"),
        correctAnswer = "同事,融洽",
        audioToSpeak = "同事们相处很融洽。"
    ),
    Exercise(
        id = "u42_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "李经理正在办公室里",
        targetPinyin = "Lǐ jīnglǐ zhèngzài bàngōngshì lǐ",
        targetTranslation = "Manajer Li sedang berada di dalam kantor.",
        sentenceWithBlank = "____ 经理 正在 办公室 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("李:Lǐ", "里:lǐ", "正在:zhèngzài", "办公室:bàngōngshì"),
        correctAnswer = "李,里",
        audioToSpeak = "李经理正在办公室里。"
    ),
    Exercise(
        id = "u42_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s1_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u42_s1_p1_p1_1", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s1_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u42_s1_p1_p1_2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u42_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s1_p1_p2_1", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u42_s1_p1_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u42_s1_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u42_s1_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u42_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经理",
        targetPinyin = "jīnglǐ",
        targetTranslation = "manajer",
        correctAnswer = "manajer",
        audioToSpeak = "经理",
        pictureOptions = listOf(
            PictureOption("u42_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u42_s1_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u42_s1_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u42_s1_p1_q3_pc1_opt1", "manajer", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u42_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作日",
        targetPinyin = "gōngzuòrì",
        targetTranslation = "hari kerja",
        correctAnswer = "hari kerja",
        audioToSpeak = "工作日",
        pictureOptions = listOf(
            PictureOption("u42_s1_p1_q3_pc2_opt1", "hari kerja", "", R.drawable.art_cal_today, true),
            PictureOption("u42_s1_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u42_s1_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u42_s1_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u42_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p1_q3_1", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s1_p1_q3_2", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u42_s1_p1_q3_3", "经理", "jīnglǐ", "manajer"),
            MatchPairItem("u42_s1_p1_q3_4", "工作日", "gōngzuòrì", "hari kerja")
        )
    ),
    Exercise(
        id = "u42_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang kantor",
        sentenceWithBlank = "办公室 (________)",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        correctAnswer = "bangongshi",
        keyboardKeys = listOf("b", "a", "n", "g", "o", "s", "h", "i", "e", "u", "d", "j"),
        audioToSpeak = "办公室"
    ),
    Exercise(
        id = "u42_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan kerja",
        sentenceWithBlank = "同事 (________)",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "同事"
    ),
    Exercise(
        id = "u42_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "同事 们 相处 很 融洽",
        targetPinyin = "Tóngshì men xiāngchǔ hěn róngqià",
        targetTranslation = "Para rekan kerja bergaul sangat akrab.",
        options = listOf(
            "Para rekan kerja bergaul sangat akrab.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Para rekan kerja bergaul sangat akrab.",
        audioToSpeak = "同事们相处很融洽。"
    ),
    Exercise(
        id = "u42_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "李 经理 正在 办公室 里",
        targetPinyin = "Lǐ jīnglǐ zhèngzài bàngōngshì lǐ",
        targetTranslation = "Manajer Li sedang berada di dalam kantor.",
        options = listOf(
            "Manajer Li sedang berada di dalam kantor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Manajer Li sedang berada di dalam kantor.",
        audioToSpeak = "李经理正在办公室里。"
    ),
    Exercise(
        id = "u42_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "同事 们 相处 很 融洽",
        targetPinyin = "Tóngshì men xiāngchǔ hěn róngqià",
        targetTranslation = "Para rekan kerja bergaul sangat akrab.",
        sentenceWithBlank = "Arti dari 「办公室」 adalah ________.",
        options = listOf("manajer", "ruang kantor", "rekan kerja", "hari kerja"),
        correctAnswer = "ruang kantor",
        audioToSpeak = "同事们相处很融洽。"
    ),
    Exercise(
        id = "u42_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para rekan kerja bergaul sangat akrab.",
        targetHanzi = "同事 们 相处 很 融洽",
        targetPinyin = "Tóngshì men xiāngchǔ hěn róngqià",
        wordChips = listOf("很:hěn", "们:men", "融洽:róngqià", "相处:xiāngchǔ", "同事:Tóngshì"),
        correctAnswer = "同事,们,相处,很,融洽",
        illustrationRes = 0,
        audioToSpeak = "同事们相处很融洽。"
    ),
    Exercise(
        id = "u42_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Manajer Li sedang berada di dalam kantor.",
        targetHanzi = "李 经理 正在 办公室 里",
        targetPinyin = "Lǐ jīnglǐ zhèngzài bàngōngshì lǐ",
        wordChips = listOf("李:Lǐ", "里:lǐ", "正在:zhèngzài", "办公室:bàngōngshì", "经理:jīnglǐ"),
        correctAnswer = "李,经理,正在,办公室,里",
        audioToSpeak = "李经理正在办公室里。"
    )
)

val bab42Stage1Part2Exercises = listOf(
    Exercise(
        id = "u42_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s1_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u42_s1_p2_p1_1", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u42_s1_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u42_s1_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u42_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经理",
        targetPinyin = "jīnglǐ",
        targetTranslation = "manajer",
        correctAnswer = "manajer",
        audioToSpeak = "经理",
        pictureOptions = listOf(
            PictureOption("u42_s1_p2_p2_1", "manajer", "", R.drawable.art_work_gentleman, true),
            PictureOption("u42_s1_p2_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u42_s1_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u42_s1_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u42_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s1_p2_q3_pc1_opt1", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u42_s1_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u42_s1_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u42_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作日",
        targetPinyin = "gōngzuòrì",
        targetTranslation = "hari kerja",
        correctAnswer = "hari kerja",
        audioToSpeak = "工作日",
        pictureOptions = listOf(
            PictureOption("u42_s1_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u42_s1_p2_q3_pc2_opt1", "hari kerja", "", R.drawable.art_cal_today, true),
            PictureOption("u42_s1_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u42_s1_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u42_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p2_q3_1", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u42_s1_p2_q3_2", "经理", "jīnglǐ", "manajer"),
            MatchPairItem("u42_s1_p2_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s1_p2_q3_4", "工作日", "gōngzuòrì", "hari kerja")
        )
    ),
    Exercise(
        id = "u42_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan kerja",
        sentenceWithBlank = "同事 (________)",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "同事"
    ),
    Exercise(
        id = "u42_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manajer",
        sentenceWithBlank = "经理 (________)",
        targetHanzi = "经理",
        targetPinyin = "jīnglǐ",
        correctAnswer = "jingli",
        keyboardKeys = listOf("j", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "经理"
    ),
    Exercise(
        id = "u42_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "午休时我 常和同事 一起去 楼下 喝杯 咖啡",
        targetPinyin = "Wǔxiūshíwǒ chánghétóngshì yìqǐqù lóuxià hēbēi kāfēi",
        targetTranslation = "Saat istirahat siang saya sering turun minum kopi bersama rekan kerja.",
        options = listOf(
            "Saat istirahat siang saya sering turun minum kopi bersama rekan kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat istirahat siang saya sering turun minum kopi bersama rekan kerja.",
        audioToSpeak = "午休时我常和同事一起去楼下喝杯咖啡。"
    ),
    Exercise(
        id = "u42_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们部门 办公室 采光很好 摆满了 绿色 植物",
        targetPinyin = "Wǒmenbùmén bàngōngshì cǎiguānghěnhǎo bǎimǎnle lǜsè zhíwù",
        targetTranslation = "Kantor divisi kami pencahayaannya bagus dan penuh tanaman hijau.",
        options = listOf(
            "Kantor divisi kami pencahayaannya bagus dan penuh tanaman hijau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kantor divisi kami pencahayaannya bagus dan penuh tanaman hijau.",
        audioToSpeak = "我们部门办公室采光很好摆满了绿色植物。"
    ),
    Exercise(
        id = "u42_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "午休时我 常和同事 一起去 楼下 喝杯 咖啡",
        targetPinyin = "Wǔxiūshíwǒ chánghétóngshì yìqǐqù lóuxià hēbēi kāfēi",
        targetTranslation = "Saat istirahat siang saya sering turun minum kopi bersama rekan kerja.",
        sentenceWithBlank = "Saat istirahat siang saya sering turun minum kopi bersama ________.",
        options = listOf("ruang kantor", "manajer", "hari kerja", "rekan kerja"),
        correctAnswer = "rekan kerja",
        audioToSpeak = "午休时我常和同事一起去楼下喝杯咖啡。"
    ),
    Exercise(
        id = "u42_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat istirahat siang saya sering turun minum kopi bersama rekan kerja.",
        targetHanzi = "午休时我 常和同事 一起去 楼下 喝杯 咖啡",
        targetPinyin = "Wǔxiūshíwǒ chánghétóngshì yìqǐqù lóuxià hēbēi kāfēi",
        wordChips = listOf("一起去:yìqǐqù", "午休时我:Wǔxiūshíwǒ", "楼下:lóuxià", "喝杯:hēbēi", "咖啡:kāfēi", "常和同事:chánghétóngshì"),
        correctAnswer = "午休时我,常和同事,一起去,楼下,喝杯,咖啡",
        illustrationRes = 0,
        audioToSpeak = "午休时我常和同事一起去楼下喝杯咖啡。"
    ),
    Exercise(
        id = "u42_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kantor divisi kami pencahayaannya bagus dan penuh tanaman hijau.",
        targetHanzi = "我们部门 办公室 采光很好 摆满了 绿色 植物",
        targetPinyin = "Wǒmenbùmén bàngōngshì cǎiguānghěnhǎo bǎimǎnle lǜsè zhíwù",
        wordChips = listOf("办公室:bàngōngshì", "我们部门:Wǒmenbùmén", "植物:zhíwù", "绿色:lǜsè", "摆满了:bǎimǎnle", "采光很好:cǎiguānghěnhǎo"),
        correctAnswer = "我们部门,办公室,采光很好,摆满了,绿色,植物",
        audioToSpeak = "我们部门办公室采光很好摆满了绿色植物。"
    )
)
