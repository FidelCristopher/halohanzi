package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 32 - Stage 7: Tumbuh & Mirip
 * Kosakata: 长 (zhǎng), 像 (xiàng)
 */

val bab32Stage7Part1Exercises = listOf(
    Exercise(
        id = "u32_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子长得真快",
        targetPinyin = "Háizi zhǎng de zhēn kuài",
        targetTranslation = "Anak-anak tumbuhnya cepat sekali.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("真:zhēn", "得:de", "长:zhǎng", "孩子:Háizi", "快:kuài"),
        correctAnswer = "孩子,长,得,真,快",
        audioToSpeak = "孩子长得真快。"
    ),
    Exercise(
        id = "u32_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你长得很像妈妈",
        targetPinyin = "Nǐ zhǎngde hěn xiàng māma",
        targetTranslation = "Wajahmu sangat mirip dengan ibu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "妈妈:māma", "你:Nǐ", "像:xiàng", "长得:zhǎngde"),
        correctAnswer = "你,长得,很,像,妈妈",
        audioToSpeak = "你长得很像妈妈。"
    ),
    Exercise(
        id = "u32_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子长得真快",
        targetPinyin = "Háizi zhǎng de zhēn kuài",
        targetTranslation = "Anak-anak tumbuhnya cepat sekali.",
        sentenceWithBlank = "____ 长 得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子:Háizi", "快:kuài", "真:zhēn", "得:de"),
        correctAnswer = "孩子,快",
        audioToSpeak = "孩子长得真快。"
    ),
    Exercise(
        id = "u32_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你长得很像妈妈",
        targetPinyin = "Nǐ zhǎngde hěn xiàng māma",
        targetTranslation = "Wajahmu sangat mirip dengan ibu.",
        sentenceWithBlank = "____ 长得 很 像 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "妈妈:māma", "很:hěn", "像:xiàng"),
        correctAnswer = "你,妈妈",
        audioToSpeak = "你长得很像妈妈。"
    ),
    Exercise(
        id = "u32_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长",
        targetPinyin = "zhǎng",
        targetTranslation = "tumbuh",
        correctAnswer = "tumbuh",
        audioToSpeak = "长",
        pictureOptions = listOf(
            PictureOption("u32_s7_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u32_s7_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u32_s7_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u32_s7_p1_p1_1", "tumbuh", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u32_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "像",
        targetPinyin = "xiàng",
        targetTranslation = "mirip / seperti",
        correctAnswer = "mirip / seperti",
        audioToSpeak = "像",
        pictureOptions = listOf(
            PictureOption("u32_s7_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u32_s7_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u32_s7_p1_p2_1", "mirip / seperti", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u32_s7_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u32_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s7_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u32_s7_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u32_s7_p1_q3_pc1_opt3", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s7_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u32_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s7_p1_q3_pc2_opt3", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s7_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u32_s7_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u32_s7_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u32_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s7_p1_q3_1", "长", "zhǎng", "tumbuh"),
            MatchPairItem("u32_s7_p1_q3_2", "像", "xiàng", "mirip / seperti"),
            MatchPairItem("u32_s7_p1_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s7_p1_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh",
        sentenceWithBlank = "长 (________)",
        targetHanzi = "长",
        targetPinyin = "zhǎng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "长"
    ),
    Exercise(
        id = "u32_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mirip / seperti",
        sentenceWithBlank = "像 (________)",
        targetHanzi = "像",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "像"
    ),
    Exercise(
        id = "u32_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 长 得 真 快",
        targetPinyin = "Háizi zhǎng de zhēn kuài",
        targetTranslation = "Anak-anak tumbuhnya cepat sekali.",
        options = listOf(
            "Anak-anak tumbuhnya cepat sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak-anak tumbuhnya cepat sekali.",
        audioToSpeak = "孩子长得真快。"
    ),
    Exercise(
        id = "u32_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 长得 很 像 妈妈",
        targetPinyin = "Nǐ zhǎngde hěn xiàng māma",
        targetTranslation = "Wajahmu sangat mirip dengan ibu.",
        options = listOf(
            "Wajahmu sangat mirip dengan ibu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Wajahmu sangat mirip dengan ibu.",
        audioToSpeak = "你长得很像妈妈。"
    ),
    Exercise(
        id = "u32_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "孩子 长 得 真 快",
        targetPinyin = "Háizi zhǎng de zhēn kuài",
        targetTranslation = "Anak-anak tumbuhnya cepat sekali.",
        sentenceWithBlank = "Anak-anak ________nya cepat sekali.",
        options = listOf("pendek (tinggi)", "gemuk", "kurus", "tumbuh"),
        correctAnswer = "tumbuh",
        audioToSpeak = "孩子长得真快。"
    ),
    Exercise(
        id = "u32_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak tumbuhnya cepat sekali.",
        targetHanzi = "孩子 长 得 真 快",
        targetPinyin = "Háizi zhǎng de zhēn kuài",
        wordChips = listOf("真:zhēn", "得:de", "长:zhǎng", "孩子:Háizi", "快:kuài"),
        correctAnswer = "孩子,长,得,真,快",
        illustrationRes = 0,
        audioToSpeak = "孩子长得真快。"
    ),
    Exercise(
        id = "u32_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Wajahmu sangat mirip dengan ibu.",
        targetHanzi = "你 长得 很 像 妈妈",
        targetPinyin = "Nǐ zhǎngde hěn xiàng māma",
        wordChips = listOf("很:hěn", "妈妈:māma", "你:Nǐ", "像:xiàng", "长得:zhǎngde"),
        correctAnswer = "你,长得,很,像,妈妈",
        audioToSpeak = "你长得很像妈妈。"
    )
)

val bab32Stage7Part2Exercises = listOf(
    Exercise(
        id = "u32_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长",
        targetPinyin = "zhǎng",
        targetTranslation = "tumbuh",
        correctAnswer = "tumbuh",
        audioToSpeak = "长",
        pictureOptions = listOf(
            PictureOption("u32_s7_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u32_s7_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u32_s7_p2_p1_1", "tumbuh", "", R.drawable.art_two_friends, true),
            PictureOption("u32_s7_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u32_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "像",
        targetPinyin = "xiàng",
        targetTranslation = "mirip / seperti",
        correctAnswer = "mirip / seperti",
        audioToSpeak = "像",
        pictureOptions = listOf(
            PictureOption("u32_s7_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u32_s7_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u32_s7_p2_p2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u32_s7_p2_p2_1", "mirip / seperti", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u32_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s7_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u32_s7_p2_q3_pc1_opt2", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s7_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u32_s7_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u32_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s7_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u32_s7_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u32_s7_p2_q3_pc2_opt2", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s7_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u32_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s7_p2_q3_1", "长", "zhǎng", "tumbuh"),
            MatchPairItem("u32_s7_p2_q3_2", "像", "xiàng", "mirip / seperti"),
            MatchPairItem("u32_s7_p2_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s7_p2_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh",
        sentenceWithBlank = "长 (________)",
        targetHanzi = "长",
        targetPinyin = "zhǎng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "长"
    ),
    Exercise(
        id = "u32_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mirip / seperti",
        sentenceWithBlank = "像 (________)",
        targetHanzi = "像",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "像"
    ),
    Exercise(
        id = "u32_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春雨过后 院子 里的 小草 长得很 茂盛",
        targetPinyin = "Chūnyǔguòhòu yuànzi lǐde xiǎocǎo zhǎngdehěn màoshèng",
        targetTranslation = "Setelah hujan musim semi rumput di halaman tumbuh sangat subur.",
        options = listOf(
            "Setelah hujan musim semi rumput di halaman tumbuh sangat subur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah hujan musim semi rumput di halaman tumbuh sangat subur.",
        audioToSpeak = "春雨过后院子里的小草长得很茂盛。"
    ),
    Exercise(
        id = "u32_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这朵 白云的 形状 像一只 可爱的 小羊",
        targetPinyin = "Zhèduǒ báiyúnde xíngzhuàng xiàngyìzhī kěàide xiǎoyáng",
        targetTranslation = "Bentuk awan putih ini mirip seekor domba kecil yang lucu.",
        options = listOf(
            "Bentuk awan putih ini mirip seekor domba kecil yang lucu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bentuk awan putih ini mirip seekor domba kecil yang lucu.",
        audioToSpeak = "这朵白云的形状像一只可爱的小羊。"
    ),
    Exercise(
        id = "u32_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春雨过后 院子 里的 小草 长得很 茂盛",
        targetPinyin = "Chūnyǔguòhòu yuànzi lǐde xiǎocǎo zhǎngdehěn màoshèng",
        targetTranslation = "Setelah hujan musim semi rumput di halaman tumbuh sangat subur.",
        sentenceWithBlank = "Setelah hujan musim semi rumput di halaman ________ sangat subur.",
        options = listOf("pendek (tinggi)", "gemuk", "tumbuh", "kurus"),
        correctAnswer = "tumbuh",
        audioToSpeak = "春雨过后院子里的小草长得很茂盛。"
    ),
    Exercise(
        id = "u32_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah hujan musim semi rumput di halaman tumbuh sangat subur.",
        targetHanzi = "春雨过后 院子 里的 小草 长得很 茂盛",
        targetPinyin = "Chūnyǔguòhòu yuànzi lǐde xiǎocǎo zhǎngdehěn màoshèng",
        wordChips = listOf("春雨过后:Chūnyǔguòhòu", "院子:yuànzi", "小草:xiǎocǎo", "长得很:zhǎngdehěn", "里的:lǐde", "茂盛:màoshèng"),
        correctAnswer = "春雨过后,院子,里的,小草,长得很,茂盛",
        illustrationRes = 0,
        audioToSpeak = "春雨过后院子里的小草长得很茂盛。"
    ),
    Exercise(
        id = "u32_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bentuk awan putih ini mirip seekor domba kecil yang lucu.",
        targetHanzi = "这朵 白云的 形状 像一只 可爱的 小羊",
        targetPinyin = "Zhèduǒ báiyúnde xíngzhuàng xiàngyìzhī kěàide xiǎoyáng",
        wordChips = listOf("小羊:xiǎoyáng", "形状:xíngzhuàng", "像一只:xiàngyìzhī", "可爱的:kěàide", "白云的:báiyúnde", "这朵:Zhèduǒ"),
        correctAnswer = "这朵,白云的,形状,像一只,可爱的,小羊",
        audioToSpeak = "这朵白云的形状像一只可爱的小羊。"
    )
)
