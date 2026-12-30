package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 235 - Stage 6: Liter, Di Hadapan & Yang Pertama
 * Kosakata: 升 (shēng), 跟前 (gēnqián), 前者 (qiánzhě)
 */

val bab235Stage6Part1Exercises = listOf(
    Exercise(
        id = "u235_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我给汽车加三十升油",
        targetPinyin = "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu",
        targetTranslation = "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.",
        dialogueSpeakerText = "小狗摇着尾巴跑到我跟前",
        dialogueSpeakerPinyin = "Xiǎogǒu yáozhe wěiba pǎo dào wǒ gēnqián",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "加:jiā", "三十升:sānshíshēng", "油:yóu", "帮我:bāngwǒ", "汽车:qìchē", "给:gěi"),
        correctAnswer = "请,帮我,给,汽车,加,三十升,油",
        audioToSpeak = "请帮我给汽车加三十升油。"
    ),
    Exercise(
        id = "u235_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小狗摇着尾巴跑到我跟前",
        targetPinyin = "Xiǎogǒu yáozhe wěiba pǎo dào wǒ gēnqián",
        targetTranslation = "Anak anjing itu berlari ke hadapan saya sambil menggoyangkan ekor.",
        dialogueSpeakerText = "请帮我给汽车加三十升油",
        dialogueSpeakerPinyin = "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("到:dào", "跑:pǎo", "我:wǒ", "跟前:gēnqián", "小狗:Xiǎogǒu", "摇着:yáozhe", "尾巴:wěiba"),
        correctAnswer = "小狗,摇着,尾巴,跑,到,我,跟前",
        audioToSpeak = "小狗摇着尾巴跑到我跟前。"
    ),
    Exercise(
        id = "u235_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我给汽车加三十升油",
        targetPinyin = "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu",
        targetTranslation = "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.",
        sentenceWithBlank = "____ 帮我 给 汽车 加 三十升 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "油:yóu", "加:jiā", "三十升:sānshíshēng"),
        correctAnswer = "请,油",
        audioToSpeak = "请帮我给汽车加三十升油。"
    ),
    Exercise(
        id = "u235_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小狗摇着尾巴跑到我跟前",
        targetPinyin = "Xiǎogǒu yáozhe wěiba pǎo dào wǒ gēnqián",
        targetTranslation = "Anak anjing itu berlari ke hadapan saya sambil menggoyangkan ekor.",
        sentenceWithBlank = "____ 摇着 尾巴 跑 到 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小狗:Xiǎogǒu", "跟前:gēnqián", "到:dào", "跑:pǎo"),
        correctAnswer = "小狗,跟前",
        audioToSpeak = "小狗摇着尾巴跑到我跟前。"
    ),
    Exercise(
        id = "u235_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升",
        targetPinyin = "shēng",
        targetTranslation = "liter",
        correctAnswer = "liter",
        audioToSpeak = "升",
        pictureOptions = listOf(
            PictureOption("u235_s6_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u235_s6_p1_p1_1", "liter", "", R.drawable.art_pos_up, true),
            PictureOption("u235_s6_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u235_s6_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u235_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跟前",
        targetPinyin = "gēnqián",
        targetTranslation = "di hadapan / di dekat",
        correctAnswer = "di hadapan / di dekat",
        audioToSpeak = "跟前",
        pictureOptions = listOf(
            PictureOption("u235_s6_p1_p2_1", "di hadapan / di dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u235_s6_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u235_s6_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u235_s6_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u235_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u235_s6_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u235_s6_p1_q3_pc1_opt3", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s6_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u235_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s6_p1_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u235_s6_p1_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u235_s6_p1_q3_pc2_opt2", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s6_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u235_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s6_p1_q3_1", "升", "shēng", "liter"),
            MatchPairItem("u235_s6_p1_q3_2", "跟前", "gēnqián", "di hadapan / di dekat"),
            MatchPairItem("u235_s6_p1_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s6_p1_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "liter",
        sentenceWithBlank = "升 (________)",
        targetHanzi = "升",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "升"
    ),
    Exercise(
        id = "u235_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di hadapan / di dekat",
        sentenceWithBlank = "跟前 (________)",
        targetHanzi = "跟前",
        targetPinyin = "gēnqián",
        correctAnswer = "genqian",
        keyboardKeys = listOf("g", "e", "n", "q", "i", "a", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "跟前"
    ),
    Exercise(
        id = "u235_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮我 给 汽车 加 三十升 油",
        targetPinyin = "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu",
        targetTranslation = "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.",
        options = listOf(
            "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.",
        audioToSpeak = "请帮我给汽车加三十升油。"
    ),
    Exercise(
        id = "u235_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小狗 摇着 尾巴 跑 到 我 跟前",
        targetPinyin = "Xiǎogǒu yáozhe wěiba pǎo dào wǒ gēnqián",
        targetTranslation = "Anak anjing itu berlari ke hadapan saya sambil menggoyangkan ekor.",
        options = listOf(
            "Anak anjing itu berlari ke hadapan saya sambil menggoyangkan ekor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak anjing itu berlari ke hadapan saya sambil menggoyangkan ekor.",
        audioToSpeak = "小狗摇着尾巴跑到我跟前。"
    ),
    Exercise(
        id = "u235_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 帮我 给 汽车 加 三十升 油",
        targetPinyin = "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu",
        targetTranslation = "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.",
        sentenceWithBlank = "Tolong bantu saya mengisi tiga puluh ________ bahan bakar untuk mobil.",
        options = listOf("progres", "awal", "langkah", "liter"),
        correctAnswer = "liter",
        audioToSpeak = "请帮我给汽车加三十升油。"
    ),
    Exercise(
        id = "u235_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.",
        targetHanzi = "请 帮我 给 汽车 加 三十升 油",
        targetPinyin = "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu",
        wordChips = listOf("请:Qǐng", "加:jiā", "三十升:sānshíshēng", "油:yóu", "帮我:bāngwǒ", "汽车:qìchē", "给:gěi"),
        correctAnswer = "请,帮我,给,汽车,加,三十升,油",
        illustrationRes = 0,
        audioToSpeak = "请帮我给汽车加三十升油。"
    ),
    Exercise(
        id = "u235_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak anjing itu berlari ke hadapan saya sambil menggoyangkan ekor.",
        targetHanzi = "小狗 摇着 尾巴 跑 到 我 跟前",
        targetPinyin = "Xiǎogǒu yáozhe wěiba pǎo dào wǒ gēnqián",
        wordChips = listOf("到:dào", "跑:pǎo", "我:wǒ", "跟前:gēnqián", "小狗:Xiǎogǒu", "摇着:yáozhe", "尾巴:wěiba"),
        correctAnswer = "小狗,摇着,尾巴,跑,到,我,跟前",
        audioToSpeak = "小狗摇着尾巴跑到我跟前。"
    )
)

val bab235Stage6Part2Exercises = listOf(
    Exercise(
        id = "u235_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跟前",
        targetPinyin = "gēnqián",
        targetTranslation = "di hadapan / di dekat",
        correctAnswer = "di hadapan / di dekat",
        audioToSpeak = "跟前",
        pictureOptions = listOf(
            PictureOption("u235_s6_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u235_s6_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u235_s6_p2_p1_1", "di hadapan / di dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u235_s6_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u235_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前者",
        targetPinyin = "qiánzhě",
        targetTranslation = "yang pertama",
        correctAnswer = "yang pertama",
        audioToSpeak = "前者",
        pictureOptions = listOf(
            PictureOption("u235_s6_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u235_s6_p2_p2_1", "yang pertama", "", R.drawable.art_pos_front, true),
            PictureOption("u235_s6_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u235_s6_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u235_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s6_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u235_s6_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u235_s6_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u235_s6_p2_q3_pc1_opt1", "langkah / tahapan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s6_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u235_s6_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u235_s6_p2_q3_pc2_opt1", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s6_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u235_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s6_p2_q3_1", "跟前", "gēnqián", "di hadapan / di dekat"),
            MatchPairItem("u235_s6_p2_q3_2", "前者", "qiánzhě", "yang pertama"),
            MatchPairItem("u235_s6_p2_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s6_p2_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di hadapan / di dekat",
        sentenceWithBlank = "跟前 (________)",
        targetHanzi = "跟前",
        targetPinyin = "gēnqián",
        correctAnswer = "genqian",
        keyboardKeys = listOf("g", "e", "n", "q", "i", "a", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "跟前"
    ),
    Exercise(
        id = "u235_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang pertama",
        sentenceWithBlank = "前者 (________)",
        targetHanzi = "前者",
        targetPinyin = "qiánzhě",
        correctAnswer = "qianzhe",
        keyboardKeys = listOf("q", "i", "a", "n", "z", "h", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "前者"
    ),
    Exercise(
        id = "u235_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝茶 和 喝咖啡 我 更 喜欢 前者",
        targetPinyin = "Hēchá hé hēkāfēi wǒ gèng xǐhuan qiánzhě",
        targetTranslation = "Antara minum teh dan minum kopi, saya lebih suka yang pertama.",
        options = listOf(
            "Antara minum teh dan minum kopi, saya lebih suka yang pertama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Antara minum teh dan minum kopi, saya lebih suka yang pertama.",
        audioToSpeak = "喝茶和喝咖啡我更喜欢前者。"
    ),
    Exercise(
        id = "u235_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 热水壶 一次 能 烧 两 升 水",
        targetPinyin = "Zhège rèshuǐhú yícì néng shāo liǎng shēng shuǐ",
        targetTranslation = "Teko listrik ini sekali rebus bisa menampung dua liter air.",
        options = listOf(
            "Teko listrik ini sekali rebus bisa menampung dua liter air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teko listrik ini sekali rebus bisa menampung dua liter air.",
        audioToSpeak = "这个热水壶一次能烧两升水。"
    ),
    Exercise(
        id = "u235_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "喝茶 和 喝咖啡 我 更 喜欢 前者",
        targetPinyin = "Hēchá hé hēkāfēi wǒ gèng xǐhuan qiánzhě",
        targetTranslation = "Antara minum teh dan minum kopi, saya lebih suka yang pertama.",
        sentenceWithBlank = "Arti dari 「跟前」 adalah ________.",
        options = listOf("awal", "di hadapan", "langkah", "progres"),
        correctAnswer = "di hadapan",
        audioToSpeak = "喝茶和喝咖啡我更喜欢前者。"
    ),
    Exercise(
        id = "u235_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Antara minum teh dan minum kopi, saya lebih suka yang pertama.",
        targetHanzi = "喝茶 和 喝咖啡 我 更 喜欢 前者",
        targetPinyin = "Hēchá hé hēkāfēi wǒ gèng xǐhuan qiánzhě",
        wordChips = listOf("喜欢:xǐhuan", "前者:qiánzhě", "更:gèng", "和:hé", "喝咖啡:hēkāfēi", "我:wǒ", "喝茶:Hēchá"),
        correctAnswer = "喝茶,和,喝咖啡,我,更,喜欢,前者",
        illustrationRes = 0,
        audioToSpeak = "喝茶和喝咖啡我更喜欢前者。"
    ),
    Exercise(
        id = "u235_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teko listrik ini sekali rebus bisa menampung dua liter air.",
        targetHanzi = "这个 热水壶 一次 能 烧 两 升 水",
        targetPinyin = "Zhège rèshuǐhú yícì néng shāo liǎng shēng shuǐ",
        wordChips = listOf("水:shuǐ", "烧:shāo", "升:shēng", "热水壶:rèshuǐhú", "一次:yícì", "两:liǎng", "能:néng", "这个:Zhège"),
        correctAnswer = "这个,热水壶,一次,能,烧,两,升,水",
        audioToSpeak = "这个热水壶一次能烧两升水。"
    )
)
