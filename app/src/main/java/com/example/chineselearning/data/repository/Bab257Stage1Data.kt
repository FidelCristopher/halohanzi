package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 257 - Stage 1: Puisi Klasik, Sajak & Prosa
 * Kosakata: 诗词 (shīcí), 诗歌 (shīgē), 散文 (sǎnwén)
 */

val bab257Stage1Part1Exercises = listOf(
    Exercise(
        id = "u257_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈从小就教我背诵古代诗词",
        targetPinyin = "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí",
        targetTranslation = "Ibu sejak kecil mengajari saya menghafal puisi klasik.",
        dialogueSpeakerText = "我喜欢在咖啡馆里读现代诗歌",
        dialogueSpeakerPinyin = "Wǒ xǐhuan zài kāfēiguǎn lǐ dú xiàndài shīgē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("就:jiù", "从小:cóngxiǎo", "我:wǒ", "诗词:shīcí", "古代:gǔdài", "妈妈:Māma", "教:jiāo", "背诵:bèisòng"),
        correctAnswer = "妈妈,从小,就,教,我,背诵,古代,诗词",
        audioToSpeak = "妈妈从小就教我背诵古代诗词。"
    ),
    Exercise(
        id = "u257_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢在咖啡馆里读现代诗歌",
        targetPinyin = "Wǒ xǐhuan zài kāfēiguǎn lǐ dú xiàndài shīgē",
        targetTranslation = "Saya suka membaca puisi modern di dalam kafe.",
        dialogueSpeakerText = "妈妈从小就教我背诵古代诗词",
        dialogueSpeakerPinyin = "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "我:Wǒ", "现代:xiàndài", "读:dú", "在:zài", "喜欢:xǐhuan", "诗歌:shīgē", "咖啡馆:kāfēiguǎn"),
        correctAnswer = "我,喜欢,在,咖啡馆,里,读,现代,诗歌",
        audioToSpeak = "我喜欢在咖啡馆里读现代诗歌。"
    ),
    Exercise(
        id = "u257_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈从小就教我背诵古代诗词",
        targetPinyin = "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí",
        targetTranslation = "Ibu sejak kecil mengajari saya menghafal puisi klasik.",
        sentenceWithBlank = "____ 从小 就 教 我 背诵 古代 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "诗词:shīcí", "就:jiù", "从小:cóngxiǎo"),
        correctAnswer = "妈妈,诗词",
        audioToSpeak = "妈妈从小就教我背诵古代诗词。"
    ),
    Exercise(
        id = "u257_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢在咖啡馆里读现代诗歌",
        targetPinyin = "Wǒ xǐhuan zài kāfēiguǎn lǐ dú xiàndài shīgē",
        targetTranslation = "Saya suka membaca puisi modern di dalam kafe.",
        sentenceWithBlank = "____ 喜欢 在 咖啡馆 里 读 现代 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "诗歌:shīgē", "里:lǐ", "现代:xiàndài"),
        correctAnswer = "我,诗歌",
        audioToSpeak = "我喜欢在咖啡馆里读现代诗歌。"
    ),
    Exercise(
        id = "u257_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s1_p1_p1_1", "puisi klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s1_p1_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u257_s1_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u257_s1_p1_p1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u257_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s1_p1_p2_1", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s1_p1_p2_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u257_s1_p1_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u257_s1_p1_p2_3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u257_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散文",
        targetPinyin = "sǎnwén",
        targetTranslation = "prosa / esai sastra",
        correctAnswer = "prosa / esai sastra",
        audioToSpeak = "散文",
        pictureOptions = listOf(
            PictureOption("u257_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u257_s1_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u257_s1_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u257_s1_p1_q3_pc1_opt4", "prosa / esai sastra", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稿件",
        targetPinyin = "gǎojiàn",
        targetTranslation = "naskah artikel",
        correctAnswer = "naskah artikel",
        audioToSpeak = "稿件",
        pictureOptions = listOf(
            PictureOption("u257_s1_p1_q3_pc2_opt4", "naskah artikel", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s1_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u257_s1_p1_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u257_s1_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u257_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s1_p1_q3_1", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s1_p1_q3_2", "诗歌", "shīgē", "puisi / sajak"),
            MatchPairItem("u257_s1_p1_q3_3", "散文", "sǎnwén", "prosa / esai sastra"),
            MatchPairItem("u257_s1_p1_q3_4", "稿件", "gǎojiàn", "naskah artikel")
        )
    ),
    Exercise(
        id = "u257_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puisi klasik",
        sentenceWithBlank = "诗词 (________)",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        correctAnswer = "shici",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "诗词"
    ),
    Exercise(
        id = "u257_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puisi / sajak",
        sentenceWithBlank = "诗歌 (________)",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        correctAnswer = "shige",
        keyboardKeys = listOf("s", "h", "i", "g", "e", "a", "o", "u", "b", "d", "j", "l"),
        audioToSpeak = "诗歌"
    ),
    Exercise(
        id = "u257_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 从小 就 教 我 背诵 古代 诗词",
        targetPinyin = "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí",
        targetTranslation = "Ibu sejak kecil mengajari saya menghafal puisi klasik.",
        options = listOf(
            "Ibu sejak kecil mengajari saya menghafal puisi klasik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu sejak kecil mengajari saya menghafal puisi klasik.",
        audioToSpeak = "妈妈从小就教我背诵古代诗词。"
    ),
    Exercise(
        id = "u257_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 在 咖啡馆 里 读 现代 诗歌",
        targetPinyin = "Wǒ xǐhuan zài kāfēiguǎn lǐ dú xiàndài shīgē",
        targetTranslation = "Saya suka membaca puisi modern di dalam kafe.",
        options = listOf(
            "Saya suka membaca puisi modern di dalam kafe.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya suka membaca puisi modern di dalam kafe.",
        audioToSpeak = "我喜欢在咖啡馆里读现代诗歌。"
    ),
    Exercise(
        id = "u257_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 从小 就 教 我 背诵 古代 诗词",
        targetPinyin = "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí",
        targetTranslation = "Ibu sejak kecil mengajari saya menghafal puisi klasik.",
        sentenceWithBlank = "Ibu sejak kecil mengajari saya menghafal ________.",
        options = listOf("puisi", "prosa", "puisi klasik", "naskah artikel"),
        correctAnswer = "puisi klasik",
        audioToSpeak = "妈妈从小就教我背诵古代诗词。"
    ),
    Exercise(
        id = "u257_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu sejak kecil mengajari saya menghafal puisi klasik.",
        targetHanzi = "妈妈 从小 就 教 我 背诵 古代 诗词",
        targetPinyin = "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí",
        wordChips = listOf("就:jiù", "从小:cóngxiǎo", "我:wǒ", "诗词:shīcí", "古代:gǔdài", "妈妈:Māma", "教:jiāo", "背诵:bèisòng"),
        correctAnswer = "妈妈,从小,就,教,我,背诵,古代,诗词",
        illustrationRes = 0,
        audioToSpeak = "妈妈从小就教我背诵古代诗词。"
    ),
    Exercise(
        id = "u257_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya suka membaca puisi modern di dalam kafe.",
        targetHanzi = "我 喜欢 在 咖啡馆 里 读 现代 诗歌",
        targetPinyin = "Wǒ xǐhuan zài kāfēiguǎn lǐ dú xiàndài shīgē",
        wordChips = listOf("里:lǐ", "我:Wǒ", "现代:xiàndài", "读:dú", "在:zài", "喜欢:xǐhuan", "诗歌:shīgē", "咖啡馆:kāfēiguǎn"),
        correctAnswer = "我,喜欢,在,咖啡馆,里,读,现代,诗歌",
        audioToSpeak = "我喜欢在咖啡馆里读现代诗歌。"
    )
)

val bab257Stage1Part2Exercises = listOf(
    Exercise(
        id = "u257_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s1_p2_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u257_s1_p2_p1_1", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s1_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u257_s1_p2_p1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u257_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散文",
        targetPinyin = "sǎnwén",
        targetTranslation = "prosa / esai sastra",
        correctAnswer = "prosa / esai sastra",
        audioToSpeak = "散文",
        pictureOptions = listOf(
            PictureOption("u257_s1_p2_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u257_s1_p2_p2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u257_s1_p2_p2_1", "prosa / esai sastra", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s1_p2_p2_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u257_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s1_p2_q3_pc1_opt1", "puisi klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s1_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u257_s1_p2_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u257_s1_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u257_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稿件",
        targetPinyin = "gǎojiàn",
        targetTranslation = "naskah artikel",
        correctAnswer = "naskah artikel",
        audioToSpeak = "稿件",
        pictureOptions = listOf(
            PictureOption("u257_s1_p2_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u257_s1_p2_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u257_s1_p2_q3_pc2_opt2", "naskah artikel", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s1_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u257_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s1_p2_q3_1", "诗歌", "shīgē", "puisi / sajak"),
            MatchPairItem("u257_s1_p2_q3_2", "散文", "sǎnwén", "prosa / esai sastra"),
            MatchPairItem("u257_s1_p2_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s1_p2_q3_4", "稿件", "gǎojiàn", "naskah artikel")
        )
    ),
    Exercise(
        id = "u257_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puisi / sajak",
        sentenceWithBlank = "诗歌 (________)",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        correctAnswer = "shige",
        keyboardKeys = listOf("s", "h", "i", "g", "e", "a", "o", "u", "b", "d", "j", "l"),
        audioToSpeak = "诗歌"
    ),
    Exercise(
        id = "u257_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prosa / esai sastra",
        sentenceWithBlank = "散文 (________)",
        targetHanzi = "散文",
        targetPinyin = "sǎnwén",
        correctAnswer = "sanwen",
        keyboardKeys = listOf("s", "a", "n", "w", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "散文"
    ),
    Exercise(
        id = "u257_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 作家的 散文 语言 优美 读着 很 温暖",
        targetPinyin = "Zhèwèi zuòjiāde sǎnwén yǔyán yōuměi dúzhe hěn wēnnuǎn",
        targetTranslation = "Prosa penulis ini bahasanya indah dan terasa hangat saat dibaca.",
        options = listOf(
            "Prosa penulis ini bahasanya indah dan terasa hangat saat dibaca.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Prosa penulis ini bahasanya indah dan terasa hangat saat dibaca.",
        audioToSpeak = "这位作家的散文语言优美读着很温暖。"
    ),
    Exercise(
        id = "u257_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 书店 举办 了 一场 诗歌 朗诵会",
        targetPinyin = "Zhōumò shūdiàn jǔbàn le yìchǎng shīgē lǎngsònghuì",
        targetTranslation = "Akhir pekan toko buku mengadakan acara pembacaan puisi.",
        options = listOf(
            "Akhir pekan toko buku mengadakan acara pembacaan puisi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan toko buku mengadakan acara pembacaan puisi.",
        audioToSpeak = "周末书店举办了一场诗歌朗诵会。"
    ),
    Exercise(
        id = "u257_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位 作家的 散文 语言 优美 读着 很 温暖",
        targetPinyin = "Zhèwèi zuòjiāde sǎnwén yǔyán yōuměi dúzhe hěn wēnnuǎn",
        targetTranslation = "Prosa penulis ini bahasanya indah dan terasa hangat saat dibaca.",
        sentenceWithBlank = "Arti dari 「诗歌」 adalah ________.",
        options = listOf("prosa", "naskah artikel", "puisi klasik", "puisi"),
        correctAnswer = "puisi",
        audioToSpeak = "这位作家的散文语言优美读着很温暖。"
    ),
    Exercise(
        id = "u257_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Prosa penulis ini bahasanya indah dan terasa hangat saat dibaca.",
        targetHanzi = "这位 作家的 散文 语言 优美 读着 很 温暖",
        targetPinyin = "Zhèwèi zuòjiāde sǎnwén yǔyán yōuměi dúzhe hěn wēnnuǎn",
        wordChips = listOf("优美:yōuměi", "作家的:zuòjiāde", "这位:Zhèwèi", "语言:yǔyán", "散文:sǎnwén", "温暖:wēnnuǎn", "很:hěn", "读着:dúzhe"),
        correctAnswer = "这位,作家的,散文,语言,优美,读着,很,温暖",
        illustrationRes = 0,
        audioToSpeak = "这位作家的散文语言优美读着很温暖。"
    ),
    Exercise(
        id = "u257_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan toko buku mengadakan acara pembacaan puisi.",
        targetHanzi = "周末 书店 举办 了 一场 诗歌 朗诵会",
        targetPinyin = "Zhōumò shūdiàn jǔbàn le yìchǎng shīgē lǎngsònghuì",
        wordChips = listOf("朗诵会:lǎngsònghuì", "书店:shūdiàn", "一场:yìchǎng", "诗歌:shīgē", "举办:jǔbàn", "周末:Zhōumò", "了:le"),
        correctAnswer = "周末,书店,举办,了,一场,诗歌,朗诵会",
        audioToSpeak = "周末书店举办了一场诗歌朗诵会。"
    )
)
