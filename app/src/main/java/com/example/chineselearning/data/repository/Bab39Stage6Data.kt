package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 39 - Stage 6: Luar Kota, Masa Liburan & Mulai Libur
 * Kosakata: 外地 (wàidì), 假期 (jiàqī), 放假 (fàngjià)
 */

val bab39Stage6Part1Exercises = listOf(
    Exercise(
        id = "u39_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他刚从外地出差回来",
        targetPinyin = "Tāgāng cóng wàidì chūchāi huílái",
        targetTranslation = "Ia baru pulang dinas dari luar kota.",
        dialogueSpeakerText = "学校下周正式放假",
        dialogueSpeakerPinyin = "Xuéxiào xiàzhōu zhèngshì fàngjià",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他刚:Tāgāng", "从:cóng", "回来:huílái", "外地:wàidì", "出差:chūchāi"),
        correctAnswer = "他刚,从,外地,出差,回来",
        audioToSpeak = "他刚从外地出差回来。"
    ),
    Exercise(
        id = "u39_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校下周正式放假",
        targetPinyin = "Xuéxiào xiàzhōu zhèngshì fàngjià",
        targetTranslation = "Sekolah resmi libur minggu depan.",
        dialogueSpeakerText = "他刚从外地出差回来",
        dialogueSpeakerPinyin = "Tāgāng cóng wàidì chūchāi huílái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("放假:fàngjià", "下周:xiàzhōu", "学校:Xuéxiào", "正式:zhèngshì"),
        correctAnswer = "学校,下周,正式,放假",
        audioToSpeak = "学校下周正式放假。"
    ),
    Exercise(
        id = "u39_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他刚从外地出差回来",
        targetPinyin = "Tāgāng cóng wàidì chūchāi huílái",
        targetTranslation = "Ia baru pulang dinas dari luar kota.",
        sentenceWithBlank = "____ 从 外地 出差 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他刚:Tāgāng", "回来:huílái", "从:cóng", "外地:wàidì"),
        correctAnswer = "他刚,回来",
        audioToSpeak = "他刚从外地出差回来。"
    ),
    Exercise(
        id = "u39_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校下周正式放假",
        targetPinyin = "Xuéxiào xiàzhōu zhèngshì fàngjià",
        targetTranslation = "Sekolah resmi libur minggu depan.",
        sentenceWithBlank = "____ 下周 正式 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "放假:fàngjià", "下周:xiàzhōu", "正式:zhèngshì"),
        correctAnswer = "学校,放假",
        audioToSpeak = "学校下周正式放假。"
    ),
    Exercise(
        id = "u39_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外地",
        targetPinyin = "wàidì",
        targetTranslation = "luar kota",
        correctAnswer = "luar kota",
        audioToSpeak = "外地",
        pictureOptions = listOf(
            PictureOption("u39_s6_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u39_s6_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u39_s6_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s6_p1_p1_1", "luar kota", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u39_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假期",
        targetPinyin = "jiàqī",
        targetTranslation = "masa liburan",
        correctAnswer = "masa liburan",
        audioToSpeak = "假期",
        pictureOptions = listOf(
            PictureOption("u39_s6_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u39_s6_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u39_s6_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u39_s6_p1_p2_1", "masa liburan", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u39_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s6_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u39_s6_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u39_s6_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u39_s6_p1_q3_pc1_opt4", "hotel / wisma", "", R.drawable.art_tour_hotel, true)
        )
    ),
    Exercise(
        id = "u39_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s6_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s6_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u39_s6_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u39_s6_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u39_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s6_p1_q3_1", "外地", "wàidì", "luar kota"),
            MatchPairItem("u39_s6_p1_q3_2", "假期", "jiàqī", "masa liburan"),
            MatchPairItem("u39_s6_p1_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s6_p1_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar kota",
        sentenceWithBlank = "外地 (________)",
        targetHanzi = "外地",
        targetPinyin = "wàidì",
        correctAnswer = "waidi",
        keyboardKeys = listOf("w", "a", "i", "d", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "外地"
    ),
    Exercise(
        id = "u39_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa liburan",
        sentenceWithBlank = "假期 (________)",
        targetHanzi = "假期",
        targetPinyin = "jiàqī",
        correctAnswer = "jiaqi",
        keyboardKeys = listOf("j", "i", "a", "q", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "假期"
    ),
    Exercise(
        id = "u39_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他刚 从 外地 出差 回来",
        targetPinyin = "Tāgāng cóng wàidì chūchāi huílái",
        targetTranslation = "Ia baru pulang dinas dari luar kota.",
        options = listOf(
            "Ia baru pulang dinas dari luar kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia baru pulang dinas dari luar kota.",
        audioToSpeak = "他刚从外地出差回来。"
    ),
    Exercise(
        id = "u39_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 下周 正式 放假",
        targetPinyin = "Xuéxiào xiàzhōu zhèngshì fàngjià",
        targetTranslation = "Sekolah resmi libur minggu depan.",
        options = listOf(
            "Sekolah resmi libur minggu depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekolah resmi libur minggu depan.",
        audioToSpeak = "学校下周正式放假。"
    ),
    Exercise(
        id = "u39_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他刚 从 外地 出差 回来",
        targetPinyin = "Tāgāng cóng wàidì chūchāi huílái",
        targetTranslation = "Ia baru pulang dinas dari luar kota.",
        sentenceWithBlank = "Ia baru pulang dinas dari ________.",
        options = listOf("paspor", "hotel", "wisatawan", "luar kota"),
        correctAnswer = "luar kota",
        audioToSpeak = "他刚从外地出差回来。"
    ),
    Exercise(
        id = "u39_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia baru pulang dinas dari luar kota.",
        targetHanzi = "他刚 从 外地 出差 回来",
        targetPinyin = "Tāgāng cóng wàidì chūchāi huílái",
        wordChips = listOf("他刚:Tāgāng", "从:cóng", "回来:huílái", "外地:wàidì", "出差:chūchāi"),
        correctAnswer = "他刚,从,外地,出差,回来",
        illustrationRes = 0,
        audioToSpeak = "他刚从外地出差回来。"
    ),
    Exercise(
        id = "u39_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekolah resmi libur minggu depan.",
        targetHanzi = "学校 下周 正式 放假",
        targetPinyin = "Xuéxiào xiàzhōu zhèngshì fàngjià",
        wordChips = listOf("放假:fàngjià", "下周:xiàzhōu", "学校:Xuéxiào", "正式:zhèngshì"),
        correctAnswer = "学校,下周,正式,放假",
        audioToSpeak = "学校下周正式放假。"
    )
)

val bab39Stage6Part2Exercises = listOf(
    Exercise(
        id = "u39_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假期",
        targetPinyin = "jiàqī",
        targetTranslation = "masa liburan",
        correctAnswer = "masa liburan",
        audioToSpeak = "假期",
        pictureOptions = listOf(
            PictureOption("u39_s6_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u39_s6_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u39_s6_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u39_s6_p2_p1_1", "masa liburan", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u39_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放假",
        targetPinyin = "fàngjià",
        targetTranslation = "mulai libur",
        correctAnswer = "mulai libur",
        audioToSpeak = "放假",
        pictureOptions = listOf(
            PictureOption("u39_s6_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u39_s6_p2_p2_1", "mulai libur", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u39_s6_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u39_s6_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u39_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s6_p2_q3_pc1_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u39_s6_p2_q3_pc1_opt4", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u39_s6_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u39_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s6_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s6_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u39_s6_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u39_s6_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u39_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s6_p2_q3_1", "假期", "jiàqī", "masa liburan"),
            MatchPairItem("u39_s6_p2_q3_2", "放假", "fàngjià", "mulai libur"),
            MatchPairItem("u39_s6_p2_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s6_p2_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa liburan",
        sentenceWithBlank = "假期 (________)",
        targetHanzi = "假期",
        targetPinyin = "jiàqī",
        correctAnswer = "jiaqi",
        keyboardKeys = listOf("j", "i", "a", "q", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "假期"
    ),
    Exercise(
        id = "u39_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulai libur",
        sentenceWithBlank = "放假 (________)",
        targetHanzi = "放假",
        targetPinyin = "fàngjià",
        correctAnswer = "fangjia",
        keyboardKeys = listOf("f", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "放假"
    ),
    Exercise(
        id = "u39_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 假期你 打算待在 家里休息 还是去 外地玩",
        targetPinyin = "Zhège jiàqīnǐ dǎsuàndāizài jiālǐxiūxi háishìqù wàidìwán",
        targetTranslation = "Liburan ini kamu berencana istirahat di rumah atau jalan-jalan ke luar kota?",
        options = listOf(
            "Liburan ini kamu berencana istirahat di rumah atau jalan-jalan ke luar kota?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Liburan ini kamu berencana istirahat di rumah atau jalan-jalan ke luar kota?",
        audioToSpeak = "这个假期你打算待在家里休息还是去外地玩。"
    ),
    Exercise(
        id = "u39_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一到放假 火车站 就挤满了 回家和 旅游 的人",
        targetPinyin = "Yīdàofàngjià huǒchēzhàn jiùjǐmǎnle huíjiāhé lǚyóu derén",
        targetTranslation = "Begitu mulai libur stasiun kereta langsung penuh orang mudik dan berwisata.",
        options = listOf(
            "Begitu mulai libur stasiun kereta langsung penuh orang mudik dan berwisata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Begitu mulai libur stasiun kereta langsung penuh orang mudik dan berwisata.",
        audioToSpeak = "一到放假火车站就挤满了回家和旅游的人。"
    ),
    Exercise(
        id = "u39_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 假期你 打算待在 家里休息 还是去 外地玩",
        targetPinyin = "Zhège jiàqīnǐ dǎsuàndāizài jiālǐxiūxi háishìqù wàidìwán",
        targetTranslation = "Liburan ini kamu berencana istirahat di rumah atau jalan-jalan ke luar kota?",
        sentenceWithBlank = "Arti dari 「假期」 adalah ________.",
        options = listOf("hotel", "masa liburan", "wisatawan", "paspor"),
        correctAnswer = "masa liburan",
        audioToSpeak = "这个假期你打算待在家里休息还是去外地玩。"
    ),
    Exercise(
        id = "u39_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan ini kamu berencana istirahat di rumah atau jalan-jalan ke luar kota?",
        targetHanzi = "这个 假期你 打算待在 家里休息 还是去 外地玩",
        targetPinyin = "Zhège jiàqīnǐ dǎsuàndāizài jiālǐxiūxi háishìqù wàidìwán",
        wordChips = listOf("这个:Zhège", "假期你:jiàqīnǐ", "家里休息:jiālǐxiūxi", "还是去:háishìqù", "打算待在:dǎsuàndāizài", "外地玩:wàidìwán"),
        correctAnswer = "这个,假期你,打算待在,家里休息,还是去,外地玩",
        illustrationRes = 0,
        audioToSpeak = "这个假期你打算待在家里休息还是去外地玩。"
    ),
    Exercise(
        id = "u39_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Begitu mulai libur stasiun kereta langsung penuh orang mudik dan berwisata.",
        targetHanzi = "一到放假 火车站 就挤满了 回家和 旅游 的人",
        targetPinyin = "Yīdàofàngjià huǒchēzhàn jiùjǐmǎnle huíjiāhé lǚyóu derén",
        wordChips = listOf("一到放假:Yīdàofàngjià", "火车站:huǒchēzhàn", "就挤满了:jiùjǐmǎnle", "回家和:huíjiāhé", "旅游:lǚyóu", "的人:derén"),
        correctAnswer = "一到放假,火车站,就挤满了,回家和,旅游,的人",
        audioToSpeak = "一到放假火车站就挤满了回家和旅游的人。"
    )
)
