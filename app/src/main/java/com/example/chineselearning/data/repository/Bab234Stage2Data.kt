package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 234 - Stage 2: Saluran, Frekuensi & Hotline
 * Kosakata: 频道 (píndào), 频率 (pínlǜ), 热线 (rèxiàn)
 */

val bab234Stage2Part1Exercises = listOf(
    Exercise(
        id = "u234_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷每天晚上都看新闻频道",
        targetPinyin = "Yéye měitiān wǎnshang dōu kàn xīnwén píndào",
        targetTranslation = "Kakek setiap malam menonton saluran berita.",
        dialogueSpeakerText = "我最近去健身房的频率提高了",
        dialogueSpeakerPinyin = "Wǒ zuìjìn qù jiànshēnfáng de pínlǜ tígāo le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("每天:měitiān", "晚上:wǎnshang", "都:dōu", "爷爷:Yéye", "看:kàn", "频道:píndào", "新闻:xīnwén"),
        correctAnswer = "爷爷,每天,晚上,都,看,新闻,频道",
        audioToSpeak = "爷爷每天晚上都看新闻频道。"
    ),
    Exercise(
        id = "u234_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我最近去健身房的频率提高了",
        targetPinyin = "Wǒ zuìjìn qù jiànshēnfáng de pínlǜ tígāo le",
        targetTranslation = "Belakangan ini frekuensi saya pergi ke pusat kebugaran meningkat.",
        dialogueSpeakerText = "爷爷每天晚上都看新闻频道",
        dialogueSpeakerPinyin = "Yéye měitiān wǎnshang dōu kàn xīnwén píndào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "最近:zuìjìn", "的:de", "提高:tígāo", "健身房:jiànshēnfáng", "去:qù", "频率:pínlǜ", "我:Wǒ"),
        correctAnswer = "我,最近,去,健身房,的,频率,提高,了",
        audioToSpeak = "我最近去健身房的频率提高了。"
    ),
    Exercise(
        id = "u234_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷每天晚上都看新闻频道",
        targetPinyin = "Yéye měitiān wǎnshang dōu kàn xīnwén píndào",
        targetTranslation = "Kakek setiap malam menonton saluran berita.",
        sentenceWithBlank = "____ 每天 晚上 都 看 新闻 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "频道:píndào", "每天:měitiān", "晚上:wǎnshang"),
        correctAnswer = "爷爷,频道",
        audioToSpeak = "爷爷每天晚上都看新闻频道。"
    ),
    Exercise(
        id = "u234_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我最近去健身房的频率提高了",
        targetPinyin = "Wǒ zuìjìn qù jiànshēnfáng de pínlǜ tígāo le",
        targetTranslation = "Belakangan ini frekuensi saya pergi ke pusat kebugaran meningkat.",
        sentenceWithBlank = "____ 最近 去 健身房 的 频率 提高 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "最近:zuìjìn", "的:de"),
        correctAnswer = "我,了",
        audioToSpeak = "我最近去健身房的频率提高了。"
    ),
    Exercise(
        id = "u234_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "频道",
        targetPinyin = "píndào",
        targetTranslation = "saluran / kanal",
        correctAnswer = "saluran / kanal",
        audioToSpeak = "频道",
        pictureOptions = listOf(
            PictureOption("u234_s2_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u234_s2_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u234_s2_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u234_s2_p1_p1_1", "saluran / kanal", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u234_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "频率",
        targetPinyin = "pínlǜ",
        targetTranslation = "frekuensi",
        correctAnswer = "frekuensi",
        audioToSpeak = "频率",
        pictureOptions = listOf(
            PictureOption("u234_s2_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u234_s2_p1_p2_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u234_s2_p1_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u234_s2_p1_p2_1", "frekuensi", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u234_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s2_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u234_s2_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u234_s2_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u234_s2_p1_q3_pc1_opt2", "menyampaikan", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s2_p1_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u234_s2_p1_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u234_s2_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u234_s2_p1_q3_pc2_opt3", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s2_p1_q3_1", "频道", "píndào", "saluran / kanal"),
            MatchPairItem("u234_s2_p1_q3_2", "频率", "pínlǜ", "frekuensi"),
            MatchPairItem("u234_s2_p1_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s2_p1_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saluran / kanal",
        sentenceWithBlank = "频道 (________)",
        targetHanzi = "频道",
        targetPinyin = "píndào",
        correctAnswer = "pindao",
        keyboardKeys = listOf("p", "i", "n", "d", "a", "o", "e", "u", "b", "g", "h", "j"),
        audioToSpeak = "频道"
    ),
    Exercise(
        id = "u234_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "frekuensi",
        sentenceWithBlank = "频率 (________)",
        targetHanzi = "频率",
        targetPinyin = "pínlǜ",
        correctAnswer = "pinlv",
        keyboardKeys = listOf("p", "i", "n", "l", "v", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "频率"
    ),
    Exercise(
        id = "u234_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 每天 晚上 都 看 新闻 频道",
        targetPinyin = "Yéye měitiān wǎnshang dōu kàn xīnwén píndào",
        targetTranslation = "Kakek setiap malam menonton saluran berita.",
        options = listOf(
            "Kakek setiap malam menonton saluran berita.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek setiap malam menonton saluran berita.",
        audioToSpeak = "爷爷每天晚上都看新闻频道。"
    ),
    Exercise(
        id = "u234_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最近 去 健身房 的 频率 提高 了",
        targetPinyin = "Wǒ zuìjìn qù jiànshēnfáng de pínlǜ tígāo le",
        targetTranslation = "Belakangan ini frekuensi saya pergi ke pusat kebugaran meningkat.",
        options = listOf(
            "Belakangan ini frekuensi saya pergi ke pusat kebugaran meningkat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belakangan ini frekuensi saya pergi ke pusat kebugaran meningkat.",
        audioToSpeak = "我最近去健身房的频率提高了。"
    ),
    Exercise(
        id = "u234_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爷爷 每天 晚上 都 看 新闻 频道",
        targetPinyin = "Yéye měitiān wǎnshang dōu kàn xīnwén píndào",
        targetTranslation = "Kakek setiap malam menonton saluran berita.",
        sentenceWithBlank = "Kakek setiap malam menonton ________ berita.",
        options = listOf("saluran", "komunikasi", "menyampaikan", "mengirimkan"),
        correctAnswer = "saluran",
        audioToSpeak = "爷爷每天晚上都看新闻频道。"
    ),
    Exercise(
        id = "u234_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek setiap malam menonton saluran berita.",
        targetHanzi = "爷爷 每天 晚上 都 看 新闻 频道",
        targetPinyin = "Yéye měitiān wǎnshang dōu kàn xīnwén píndào",
        wordChips = listOf("每天:měitiān", "晚上:wǎnshang", "都:dōu", "爷爷:Yéye", "看:kàn", "频道:píndào", "新闻:xīnwén"),
        correctAnswer = "爷爷,每天,晚上,都,看,新闻,频道",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天晚上都看新闻频道。"
    ),
    Exercise(
        id = "u234_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Belakangan ini frekuensi saya pergi ke pusat kebugaran meningkat.",
        targetHanzi = "我 最近 去 健身房 的 频率 提高 了",
        targetPinyin = "Wǒ zuìjìn qù jiànshēnfáng de pínlǜ tígāo le",
        wordChips = listOf("了:le", "最近:zuìjìn", "的:de", "提高:tígāo", "健身房:jiànshēnfáng", "去:qù", "频率:pínlǜ", "我:Wǒ"),
        correctAnswer = "我,最近,去,健身房,的,频率,提高,了",
        audioToSpeak = "我最近去健身房的频率提高了。"
    )
)

val bab234Stage2Part2Exercises = listOf(
    Exercise(
        id = "u234_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "频率",
        targetPinyin = "pínlǜ",
        targetTranslation = "frekuensi",
        correctAnswer = "frekuensi",
        audioToSpeak = "频率",
        pictureOptions = listOf(
            PictureOption("u234_s2_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u234_s2_p2_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u234_s2_p2_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u234_s2_p2_p1_1", "frekuensi", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u234_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热线",
        targetPinyin = "rèxiàn",
        targetTranslation = "saluran layanan (hotline)",
        correctAnswer = "saluran layanan (hotline)",
        audioToSpeak = "热线",
        pictureOptions = listOf(
            PictureOption("u234_s2_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u234_s2_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u234_s2_p2_p2_1", "saluran layanan (hotline)", "", R.drawable.art_weather_hot, true),
            PictureOption("u234_s2_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u234_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s2_p2_q3_pc1_opt3", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s2_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u234_s2_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u234_s2_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u234_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s2_p2_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u234_s2_p2_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u234_s2_p2_q3_pc2_opt3", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s2_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u234_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s2_p2_q3_1", "频率", "pínlǜ", "frekuensi"),
            MatchPairItem("u234_s2_p2_q3_2", "热线", "rèxiàn", "saluran layanan (hotline)"),
            MatchPairItem("u234_s2_p2_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s2_p2_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "frekuensi",
        sentenceWithBlank = "频率 (________)",
        targetHanzi = "频率",
        targetPinyin = "pínlǜ",
        correctAnswer = "pinlv",
        keyboardKeys = listOf("p", "i", "n", "l", "v", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "频率"
    ),
    Exercise(
        id = "u234_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saluran layanan (hotline)",
        sentenceWithBlank = "热线 (________)",
        targetHanzi = "热线",
        targetPinyin = "rèxiàn",
        correctAnswer = "rexian",
        keyboardKeys = listOf("r", "e", "x", "i", "a", "n", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "热线"
    ),
    Exercise(
        id = "u234_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 问题 可以 拨打 客服 热线",
        targetPinyin = "Yǒu wèntí kěyǐ bōdǎ kèfú rèxiàn",
        targetTranslation = "Jika ada masalah, Anda dapat menghubungi saluran layanan pelanggan.",
        options = listOf(
            "Jika ada masalah, Anda dapat menghubungi saluran layanan pelanggan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika ada masalah, Anda dapat menghubungi saluran layanan pelanggan.",
        audioToSpeak = "有问题可以拨打客服热线。"
    ),
    Exercise(
        id = "u234_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 收音机 调 到 音乐 频道",
        targetPinyin = "Qǐng bǎ shōuyīnjī tiáo dào yīnyuè píndào",
        targetTranslation = "Tolong setel radio ke saluran musik.",
        options = listOf(
            "Tolong setel radio ke saluran musik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong setel radio ke saluran musik.",
        audioToSpeak = "请把收音机调到音乐频道。"
    ),
    Exercise(
        id = "u234_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "有 问题 可以 拨打 客服 热线",
        targetPinyin = "Yǒu wèntí kěyǐ bōdǎ kèfú rèxiàn",
        targetTranslation = "Jika ada masalah, Anda dapat menghubungi saluran layanan pelanggan.",
        sentenceWithBlank = "Arti dari 「频率」 adalah ________.",
        options = listOf("menyampaikan", "frekuensi", "mengirimkan", "komunikasi"),
        correctAnswer = "frekuensi",
        audioToSpeak = "有问题可以拨打客服热线。"
    ),
    Exercise(
        id = "u234_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika ada masalah, Anda dapat menghubungi saluran layanan pelanggan.",
        targetHanzi = "有 问题 可以 拨打 客服 热线",
        targetPinyin = "Yǒu wèntí kěyǐ bōdǎ kèfú rèxiàn",
        wordChips = listOf("热线:rèxiàn", "有:Yǒu", "客服:kèfú", "可以:kěyǐ", "问题:wèntí", "拨打:bōdǎ"),
        correctAnswer = "有,问题,可以,拨打,客服,热线",
        illustrationRes = 0,
        audioToSpeak = "有问题可以拨打客服热线。"
    ),
    Exercise(
        id = "u234_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong setel radio ke saluran musik.",
        targetHanzi = "请 把 收音机 调 到 音乐 频道",
        targetPinyin = "Qǐng bǎ shōuyīnjī tiáo dào yīnyuè píndào",
        wordChips = listOf("音乐:yīnyuè", "频道:píndào", "调:tiáo", "请:Qǐng", "收音机:shōuyīnjī", "到:dào", "把:bǎ"),
        correctAnswer = "请,把,收音机,调,到,音乐,频道",
        audioToSpeak = "请把收音机调到音乐频道。"
    )
)
