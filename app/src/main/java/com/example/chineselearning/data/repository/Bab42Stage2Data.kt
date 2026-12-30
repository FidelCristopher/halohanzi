package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 42 - Stage 2: Hari Kerja, Rapat & Mengadakan Rapat
 * Kosakata: 工作日 (gōngzuòrì), 会议 (huìyì), 开会 (kāihuì)
 */

val bab42Stage2Part1Exercises = listOf(
    Exercise(
        id = "u42_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "上午十点准时开会",
        targetPinyin = "Shàngwǔ shídiǎn zhǔnshí kāihuì",
        targetTranslation = "Pagi pukul sepuluh tepat rapat dimulai.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("准时:zhǔnshí", "上午:Shàngwǔ", "十点:shídiǎn", "开会:kāihuì"),
        correctAnswer = "上午,十点,准时,开会",
        audioToSpeak = "上午十点准时开会。"
    ),
    Exercise(
        id = "u42_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "银行工作日正常营业",
        targetPinyin = "Yínháng gōngzuòrì zhèngcháng yíngyè",
        targetTranslation = "Bank beroperasi normal pada hari kerja.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("营业:yíngyè", "银行:Yínháng", "工作日:gōngzuòrì", "正常:zhèngcháng"),
        correctAnswer = "银行,工作日,正常,营业",
        audioToSpeak = "银行工作日正常营业。"
    ),
    Exercise(
        id = "u42_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "上午十点准时开会",
        targetPinyin = "Shàngwǔ shídiǎn zhǔnshí kāihuì",
        targetTranslation = "Pagi pukul sepuluh tepat rapat dimulai.",
        sentenceWithBlank = "____ 十点 准时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("上午:Shàngwǔ", "开会:kāihuì", "准时:zhǔnshí", "十点:shídiǎn"),
        correctAnswer = "上午,开会",
        audioToSpeak = "上午十点准时开会。"
    ),
    Exercise(
        id = "u42_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "银行工作日正常营业",
        targetPinyin = "Yínháng gōngzuòrì zhèngcháng yíngyè",
        targetTranslation = "Bank beroperasi normal pada hari kerja.",
        sentenceWithBlank = "____ 工作日 正常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("银行:Yínháng", "营业:yíngyè", "工作日:gōngzuòrì", "正常:zhèngcháng"),
        correctAnswer = "银行,营业",
        audioToSpeak = "银行工作日正常营业。"
    ),
    Exercise(
        id = "u42_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作日",
        targetPinyin = "gōngzuòrì",
        targetTranslation = "hari kerja",
        correctAnswer = "hari kerja",
        audioToSpeak = "工作日",
        pictureOptions = listOf(
            PictureOption("u42_s2_p1_p1_1", "hari kerja", "", R.drawable.art_cal_today, true),
            PictureOption("u42_s2_p1_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u42_s2_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u42_s2_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u42_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会议",
        targetPinyin = "huìyì",
        targetTranslation = "rapat dinas",
        correctAnswer = "rapat dinas",
        audioToSpeak = "会议",
        pictureOptions = listOf(
            PictureOption("u42_s2_p1_p2_1", "rapat dinas", "", R.drawable.art_social_discussion, true),
            PictureOption("u42_s2_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u42_s2_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u42_s2_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u42_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s2_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u42_s2_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u42_s2_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u42_s2_p1_q3_pc1_opt3", "ruang kantor", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u42_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s2_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u42_s2_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u42_s2_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u42_s2_p1_q3_pc2_opt4", "rekan kerja", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u42_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p1_q3_1", "工作日", "gōngzuòrì", "hari kerja"),
            MatchPairItem("u42_s2_p1_q3_2", "会议", "huìyì", "rapat dinas"),
            MatchPairItem("u42_s2_p1_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s2_p1_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari kerja",
        sentenceWithBlank = "工作日 (________)",
        targetHanzi = "工作日",
        targetPinyin = "gōngzuòrì",
        correctAnswer = "gongzuori",
        keyboardKeys = listOf("g", "o", "n", "z", "u", "r", "i", "a", "e", "b", "d", "h"),
        audioToSpeak = "工作日"
    ),
    Exercise(
        id = "u42_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rapat dinas",
        sentenceWithBlank = "会议 (________)",
        targetHanzi = "会议",
        targetPinyin = "huìyì",
        correctAnswer = "huiyi",
        keyboardKeys = listOf("h", "u", "i", "y", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "会议"
    ),
    Exercise(
        id = "u42_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上午 十点 准时 开会",
        targetPinyin = "Shàngwǔ shídiǎn zhǔnshí kāihuì",
        targetTranslation = "Pagi pukul sepuluh tepat rapat dimulai.",
        options = listOf(
            "Pagi pukul sepuluh tepat rapat dimulai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi pukul sepuluh tepat rapat dimulai.",
        audioToSpeak = "上午十点准时开会。"
    ),
    Exercise(
        id = "u42_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "银行 工作日 正常 营业",
        targetPinyin = "Yínháng gōngzuòrì zhèngcháng yíngyè",
        targetTranslation = "Bank beroperasi normal pada hari kerja.",
        options = listOf(
            "Bank beroperasi normal pada hari kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bank beroperasi normal pada hari kerja.",
        audioToSpeak = "银行工作日正常营业。"
    ),
    Exercise(
        id = "u42_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "上午 十点 准时 开会",
        targetPinyin = "Shàngwǔ shídiǎn zhǔnshí kāihuì",
        targetTranslation = "Pagi pukul sepuluh tepat rapat dimulai.",
        sentenceWithBlank = "Arti dari 「工作日」 adalah ________.",
        options = listOf("hari kerja", "manajer", "rekan kerja", "ruang kantor"),
        correctAnswer = "hari kerja",
        audioToSpeak = "上午十点准时开会。"
    ),
    Exercise(
        id = "u42_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi pukul sepuluh tepat rapat dimulai.",
        targetHanzi = "上午 十点 准时 开会",
        targetPinyin = "Shàngwǔ shídiǎn zhǔnshí kāihuì",
        wordChips = listOf("准时:zhǔnshí", "上午:Shàngwǔ", "十点:shídiǎn", "开会:kāihuì"),
        correctAnswer = "上午,十点,准时,开会",
        illustrationRes = 0,
        audioToSpeak = "上午十点准时开会。"
    ),
    Exercise(
        id = "u42_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bank beroperasi normal pada hari kerja.",
        targetHanzi = "银行 工作日 正常 营业",
        targetPinyin = "Yínháng gōngzuòrì zhèngcháng yíngyè",
        wordChips = listOf("营业:yíngyè", "银行:Yínháng", "工作日:gōngzuòrì", "正常:zhèngcháng"),
        correctAnswer = "银行,工作日,正常,营业",
        audioToSpeak = "银行工作日正常营业。"
    )
)

val bab42Stage2Part2Exercises = listOf(
    Exercise(
        id = "u42_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会议",
        targetPinyin = "huìyì",
        targetTranslation = "rapat dinas",
        correctAnswer = "rapat dinas",
        audioToSpeak = "会议",
        pictureOptions = listOf(
            PictureOption("u42_s2_p2_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u42_s2_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u42_s2_p2_p1_1", "rapat dinas", "", R.drawable.art_social_discussion, true),
            PictureOption("u42_s2_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u42_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开会",
        targetPinyin = "kāihuì",
        targetTranslation = "mengadakan rapat",
        correctAnswer = "mengadakan rapat",
        audioToSpeak = "开会",
        pictureOptions = listOf(
            PictureOption("u42_s2_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u42_s2_p2_p2_1", "mengadakan rapat", "", R.drawable.art_social_discussion, true),
            PictureOption("u42_s2_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u42_s2_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u42_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s2_p2_q3_pc1_opt1", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u42_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u42_s2_p2_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u42_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s2_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u42_s2_p2_q3_pc2_opt1", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u42_s2_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s2_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u42_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p2_q3_1", "会议", "huìyì", "rapat dinas"),
            MatchPairItem("u42_s2_p2_q3_2", "开会", "kāihuì", "mengadakan rapat"),
            MatchPairItem("u42_s2_p2_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s2_p2_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rapat dinas",
        sentenceWithBlank = "会议 (________)",
        targetHanzi = "会议",
        targetPinyin = "huìyì",
        correctAnswer = "huiyi",
        keyboardKeys = listOf("h", "u", "i", "y", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "会议"
    ),
    Exercise(
        id = "u42_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengadakan rapat",
        sentenceWithBlank = "开会 (________)",
        targetHanzi = "开会",
        targetPinyin = "kāihuì",
        correctAnswer = "kaihui",
        keyboardKeys = listOf("k", "a", "i", "h", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "开会"
    ),
    Exercise(
        id = "u42_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请大家 提前把 会议资料 发到 团队 邮箱里",
        targetPinyin = "Qǐngdàjiā tíqiánbǎ huìyìzīliào fādào tuánduì yóuxiānglǐ",
        targetTranslation = "Harap semuanya kirim materi rapat lebih awal ke email tim.",
        options = listOf(
            "Harap semuanya kirim materi rapat lebih awal ke email tim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap semuanya kirim materi rapat lebih awal ke email tim.",
        audioToSpeak = "请大家提前把会议资料发到团队邮箱里。"
    ),
    Exercise(
        id = "u42_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个政务 大厅只在 工作日上午 九点到 下午五点 开放",
        targetPinyin = "Zhègèzhèngwù dàtīngzhǐzài gōngzuòrìshàngwǔ jiǔdiǎndào xiàwǔwǔdiǎn kāifàng",
        targetTranslation = "Aula layanan publik ini hanya buka pada hari kerja jam sembilan sampai lima.",
        options = listOf(
            "Aula layanan publik ini hanya buka pada hari kerja jam sembilan sampai lima.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aula layanan publik ini hanya buka pada hari kerja jam sembilan sampai lima.",
        audioToSpeak = "这个政务大厅只在工作日上午九点到下午五点开放。"
    ),
    Exercise(
        id = "u42_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请大家 提前把 会议资料 发到 团队 邮箱里",
        targetPinyin = "Qǐngdàjiā tíqiánbǎ huìyìzīliào fādào tuánduì yóuxiānglǐ",
        targetTranslation = "Harap semuanya kirim materi rapat lebih awal ke email tim.",
        sentenceWithBlank = "Arti dari 「会议」 adalah ________.",
        options = listOf("manajer", "rapat dinas", "rekan kerja", "ruang kantor"),
        correctAnswer = "rapat dinas",
        audioToSpeak = "请大家提前把会议资料发到团队邮箱里。"
    ),
    Exercise(
        id = "u42_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap semuanya kirim materi rapat lebih awal ke email tim.",
        targetHanzi = "请大家 提前把 会议资料 发到 团队 邮箱里",
        targetPinyin = "Qǐngdàjiā tíqiánbǎ huìyìzīliào fādào tuánduì yóuxiānglǐ",
        wordChips = listOf("请大家:Qǐngdàjiā", "发到:fādào", "提前把:tíqiánbǎ", "邮箱里:yóuxiānglǐ", "团队:tuánduì", "会议资料:huìyìzīliào"),
        correctAnswer = "请大家,提前把,会议资料,发到,团队,邮箱里",
        illustrationRes = 0,
        audioToSpeak = "请大家提前把会议资料发到团队邮箱里。"
    ),
    Exercise(
        id = "u42_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Aula layanan publik ini hanya buka pada hari kerja jam sembilan sampai lima.",
        targetHanzi = "这个政务 大厅只在 工作日上午 九点到 下午五点 开放",
        targetPinyin = "Zhègèzhèngwù dàtīngzhǐzài gōngzuòrìshàngwǔ jiǔdiǎndào xiàwǔwǔdiǎn kāifàng",
        wordChips = listOf("开放:kāifàng", "大厅只在:dàtīngzhǐzài", "这个政务:Zhègèzhèngwù", "九点到:jiǔdiǎndào", "工作日上午:gōngzuòrìshàngwǔ", "下午五点:xiàwǔwǔdiǎn"),
        correctAnswer = "这个政务,大厅只在,工作日上午,九点到,下午五点,开放",
        audioToSpeak = "这个政务大厅只在工作日上午九点到下午五点开放。"
    )
)
