package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 48 - Stage 2: Memelihara, Lucu & Berbunga
 * Kosakata: 养 (yǎng), 可爱 (kěài), 开花 (kāihuā)
 */

val bab48Stage2Part1Exercises = listOf(
    Exercise(
        id = "u48_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "邻居家养了只可爱小猫",
        targetPinyin = "Línjūjiā yǎngle zhī kěài xiǎomāo",
        targetTranslation = "Tetangga memelihara seekor kucing kecil yang lucu.",
        dialogueSpeakerText = "春天到了桃树开花了",
        dialogueSpeakerPinyin = "Chūntiān dàole táoshù kāihuā le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("可爱:kěài", "只:zhī", "养了:yǎngle", "小猫:xiǎomāo", "邻居家:Línjūjiā"),
        correctAnswer = "邻居家,养了,只,可爱,小猫",
        audioToSpeak = "邻居家养了只可爱小猫。"
    ),
    Exercise(
        id = "u48_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天到了桃树开花了",
        targetPinyin = "Chūntiān dàole táoshù kāihuā le",
        targetTranslation = "Musim semi tiba, pohon persik sudah berbunga.",
        dialogueSpeakerText = "邻居家养了只可爱小猫",
        dialogueSpeakerPinyin = "Línjūjiā yǎngle zhī kěài xiǎomāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开花:kāihuā", "了:le", "春天:Chūntiān", "到了:dàole", "桃树:táoshù"),
        correctAnswer = "春天,到了,桃树,开花,了",
        audioToSpeak = "春天到了桃树开花了。"
    ),
    Exercise(
        id = "u48_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "邻居家养了只可爱小猫",
        targetPinyin = "Línjūjiā yǎngle zhī kěài xiǎomāo",
        targetTranslation = "Tetangga memelihara seekor kucing kecil yang lucu.",
        sentenceWithBlank = "____ 养了 只 可爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("邻居家:Línjūjiā", "小猫:xiǎomāo", "可爱:kěài", "只:zhī"),
        correctAnswer = "邻居家,小猫",
        audioToSpeak = "邻居家养了只可爱小猫。"
    ),
    Exercise(
        id = "u48_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天到了桃树开花了",
        targetPinyin = "Chūntiān dàole táoshù kāihuā le",
        targetTranslation = "Musim semi tiba, pohon persik sudah berbunga.",
        sentenceWithBlank = "____ 到了 桃树 开花 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "了:le", "开花:kāihuā", "到了:dàole"),
        correctAnswer = "春天,了",
        audioToSpeak = "春天到了桃树开花了。"
    ),
    Exercise(
        id = "u48_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养",
        targetPinyin = "yǎng",
        targetTranslation = "memelihara",
        correctAnswer = "memelihara",
        audioToSpeak = "养",
        pictureOptions = listOf(
            PictureOption("u48_s2_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u48_s2_p1_p1_1", "memelihara", "", R.drawable.art_two_friends, true),
            PictureOption("u48_s2_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u48_s2_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u48_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可爱",
        targetPinyin = "kěài",
        targetTranslation = "lucu / menggemaskan",
        correctAnswer = "lucu / menggemaskan",
        audioToSpeak = "可爱",
        pictureOptions = listOf(
            PictureOption("u48_s2_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u48_s2_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u48_s2_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u48_s2_p1_p2_1", "lucu / menggemaskan", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u48_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s2_p1_q3_pc1_opt4", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s2_p1_q3_pc1_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u48_s2_p1_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u48_s2_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u48_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s2_p1_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u48_s2_p1_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u48_s2_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u48_s2_p1_q3_pc2_opt3", "kebun binatang", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u48_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p1_q3_1", "养", "yǎng", "memelihara"),
            MatchPairItem("u48_s2_p1_q3_2", "可爱", "kěài", "lucu / menggemaskan"),
            MatchPairItem("u48_s2_p1_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s2_p1_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memelihara",
        sentenceWithBlank = "养 (________)",
        targetHanzi = "养",
        targetPinyin = "yǎng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "养"
    ),
    Exercise(
        id = "u48_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lucu / menggemaskan",
        sentenceWithBlank = "可爱 (________)",
        targetHanzi = "可爱",
        targetPinyin = "kěài",
        correctAnswer = "keai",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "可爱"
    ),
    Exercise(
        id = "u48_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "邻居家 养了 只 可爱 小猫",
        targetPinyin = "Línjūjiā yǎngle zhī kěài xiǎomāo",
        targetTranslation = "Tetangga memelihara seekor kucing kecil yang lucu.",
        options = listOf(
            "Tetangga memelihara seekor kucing kecil yang lucu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tetangga memelihara seekor kucing kecil yang lucu.",
        audioToSpeak = "邻居家养了只可爱小猫。"
    ),
    Exercise(
        id = "u48_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 到了 桃树 开花 了",
        targetPinyin = "Chūntiān dàole táoshù kāihuā le",
        targetTranslation = "Musim semi tiba, pohon persik sudah berbunga.",
        options = listOf(
            "Musim semi tiba, pohon persik sudah berbunga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi tiba, pohon persik sudah berbunga.",
        audioToSpeak = "春天到了桃树开花了。"
    ),
    Exercise(
        id = "u48_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "邻居家 养了 只 可爱 小猫",
        targetPinyin = "Línjūjiā yǎngle zhī kěài xiǎomāo",
        targetTranslation = "Tetangga memelihara seekor kucing kecil yang lucu.",
        sentenceWithBlank = "Tetangga ________ seekor kucing kecil yang lucu.",
        options = listOf("kebun binatang", "memelihara", "panda raksasa", "hewan"),
        correctAnswer = "memelihara",
        audioToSpeak = "邻居家养了只可爱小猫。"
    ),
    Exercise(
        id = "u48_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tetangga memelihara seekor kucing kecil yang lucu.",
        targetHanzi = "邻居家 养了 只 可爱 小猫",
        targetPinyin = "Línjūjiā yǎngle zhī kěài xiǎomāo",
        wordChips = listOf("可爱:kěài", "只:zhī", "养了:yǎngle", "小猫:xiǎomāo", "邻居家:Línjūjiā"),
        correctAnswer = "邻居家,养了,只,可爱,小猫",
        illustrationRes = 0,
        audioToSpeak = "邻居家养了只可爱小猫。"
    ),
    Exercise(
        id = "u48_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim semi tiba, pohon persik sudah berbunga.",
        targetHanzi = "春天 到了 桃树 开花 了",
        targetPinyin = "Chūntiān dàole táoshù kāihuā le",
        wordChips = listOf("开花:kāihuā", "了:le", "春天:Chūntiān", "到了:dàole", "桃树:táoshù"),
        correctAnswer = "春天,到了,桃树,开花,了",
        audioToSpeak = "春天到了桃树开花了。"
    )
)

val bab48Stage2Part2Exercises = listOf(
    Exercise(
        id = "u48_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可爱",
        targetPinyin = "kěài",
        targetTranslation = "lucu / menggemaskan",
        correctAnswer = "lucu / menggemaskan",
        audioToSpeak = "可爱",
        pictureOptions = listOf(
            PictureOption("u48_s2_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u48_s2_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u48_s2_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u48_s2_p2_p1_1", "lucu / menggemaskan", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u48_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开花",
        targetPinyin = "kāihuā",
        targetTranslation = "berbunga / mekar",
        correctAnswer = "berbunga / mekar",
        audioToSpeak = "开花",
        pictureOptions = listOf(
            PictureOption("u48_s2_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u48_s2_p2_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u48_s2_p2_p2_1", "berbunga / mekar", "", R.drawable.art_nature_flower, true),
            PictureOption("u48_s2_p2_p2_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u48_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u48_s2_p2_q3_pc1_opt2", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s2_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u48_s2_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u48_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s2_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u48_s2_p2_q3_pc2_opt2", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s2_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u48_s2_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u48_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p2_q3_1", "可爱", "kěài", "lucu / menggemaskan"),
            MatchPairItem("u48_s2_p2_q3_2", "开花", "kāihuā", "berbunga / mekar"),
            MatchPairItem("u48_s2_p2_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s2_p2_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lucu / menggemaskan",
        sentenceWithBlank = "可爱 (________)",
        targetHanzi = "可爱",
        targetPinyin = "kěài",
        correctAnswer = "keai",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "可爱"
    ),
    Exercise(
        id = "u48_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbunga / mekar",
        sentenceWithBlank = "开花 (________)",
        targetHanzi = "开花",
        targetPinyin = "kāihuā",
        correctAnswer = "kaihua",
        keyboardKeys = listOf("k", "a", "i", "h", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "开花"
    ),
    Exercise(
        id = "u48_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在阳台 上养了几盆 茉莉花 夏天一 开花满屋 都香",
        targetPinyin = "Wǒzàiyángtái shàngyǎnglejǐpén mòlìhuā xiàtiānyì kāihuāmǎnwū dōuxiāng",
        targetTranslation = "Saya merawat beberapa pot melati di balkon, begitu mekar seisi rumah wangi.",
        options = listOf(
            "Saya merawat beberapa pot melati di balkon, begitu mekar seisi rumah wangi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya merawat beberapa pot melati di balkon, begitu mekar seisi rumah wangi.",
        audioToSpeak = "我在阳台上养了几盆茉莉花夏天一开花满屋都香。"
    ),
    Exercise(
        id = "u48_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "养宠物 是一份长期 责任要 每天细心 陪伴和 照顾",
        targetPinyin = "Yǎngchǒngwù shìyífènchángqī zérènyào měitiānxìxīn péibànhé zhàogù",
        targetTranslation = "Memelihara hewan peliharaan adalah tanggung jawab jangka panjang yang butuh perhatian tiap hari.",
        options = listOf(
            "Memelihara hewan peliharaan adalah tanggung jawab jangka panjang yang butuh perhatian tiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Memelihara hewan peliharaan adalah tanggung jawab jangka panjang yang butuh perhatian tiap hari.",
        audioToSpeak = "养宠物是一份长期责任要每天细心陪伴和照顾。"
    ),
    Exercise(
        id = "u48_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我在阳台 上养了几盆 茉莉花 夏天一 开花满屋 都香",
        targetPinyin = "Wǒzàiyángtái shàngyǎnglejǐpén mòlìhuā xiàtiānyì kāihuāmǎnwū dōuxiāng",
        targetTranslation = "Saya merawat beberapa pot melati di balkon, begitu mekar seisi rumah wangi.",
        sentenceWithBlank = "Arti dari 「可爱」 adalah ________.",
        options = listOf("kebun binatang", "panda raksasa", "hewan", "lucu"),
        correctAnswer = "lucu",
        audioToSpeak = "我在阳台上养了几盆茉莉花夏天一开花满屋都香。"
    ),
    Exercise(
        id = "u48_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya merawat beberapa pot melati di balkon, begitu mekar seisi rumah wangi.",
        targetHanzi = "我在阳台 上养了几盆 茉莉花 夏天一 开花满屋 都香",
        targetPinyin = "Wǒzàiyángtái shàngyǎnglejǐpén mòlìhuā xiàtiānyì kāihuāmǎnwū dōuxiāng",
        wordChips = listOf("夏天一:xiàtiānyì", "茉莉花:mòlìhuā", "开花满屋:kāihuāmǎnwū", "上养了几盆:shàngyǎnglejǐpén", "都香:dōuxiāng", "我在阳台:Wǒzàiyángtái"),
        correctAnswer = "我在阳台,上养了几盆,茉莉花,夏天一,开花满屋,都香",
        illustrationRes = 0,
        audioToSpeak = "我在阳台上养了几盆茉莉花夏天一开花满屋都香。"
    ),
    Exercise(
        id = "u48_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Memelihara hewan peliharaan adalah tanggung jawab jangka panjang yang butuh perhatian tiap hari.",
        targetHanzi = "养宠物 是一份长期 责任要 每天细心 陪伴和 照顾",
        targetPinyin = "Yǎngchǒngwù shìyífènchángqī zérènyào měitiānxìxīn péibànhé zhàogù",
        wordChips = listOf("照顾:zhàogù", "养宠物:Yǎngchǒngwù", "每天细心:měitiānxìxīn", "责任要:zérènyào", "是一份长期:shìyífènchángqī", "陪伴和:péibànhé"),
        correctAnswer = "养宠物,是一份长期,责任要,每天细心,陪伴和,照顾",
        audioToSpeak = "养宠物是一份长期责任要每天细心陪伴和照顾。"
    )
)
