package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 32 - Stage 4: Kaki, Tungkai & Ukuran
 * Kosakata: 脚 (jiǎo), 腿 (tuǐ), 大小 (dàxiǎo)
 */

val bab32Stage4Part1Exercises = listOf(
    Exercise(
        id = "u32_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "走累了歇歇脚",
        targetPinyin = "Zǒu lèi le xiēxie jiǎo",
        targetTranslation = "Capek berjalan, istirahatkan kaki sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("累:lèi", "脚:jiǎo", "走:Zǒu", "歇歇:xiēxie", "了:le"),
        correctAnswer = "走,累,了,歇歇,脚",
        audioToSpeak = "走累了歇歇脚。"
    ),
    Exercise(
        id = "u32_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这双鞋大小合适",
        targetPinyin = "Zhè shuāng xié dàxiǎo héshì",
        targetTranslation = "Sepatu ini ukurannya pas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "大小:dàxiǎo", "合适:héshì", "双:shuāng", "鞋:xié"),
        correctAnswer = "这,双,鞋,大小,合适",
        audioToSpeak = "这双鞋大小合适。"
    ),
    Exercise(
        id = "u32_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "走累了歇歇脚",
        targetPinyin = "Zǒu lèi le xiēxie jiǎo",
        targetTranslation = "Capek berjalan, istirahatkan kaki sebentar.",
        sentenceWithBlank = "____ 累 了 歇歇 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("走:Zǒu", "脚:jiǎo", "累:lèi", "歇歇:xiēxie"),
        correctAnswer = "走,脚",
        audioToSpeak = "走累了歇歇脚。"
    ),
    Exercise(
        id = "u32_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这双鞋大小合适",
        targetPinyin = "Zhè shuāng xié dàxiǎo héshì",
        targetTranslation = "Sepatu ini ukurannya pas.",
        sentenceWithBlank = "____ 双 鞋 大小 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "合适:héshì", "大小:dàxiǎo", "双:shuāng"),
        correctAnswer = "这,合适",
        audioToSpeak = "这双鞋大小合适。"
    ),
    Exercise(
        id = "u32_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脚",
        targetPinyin = "jiǎo",
        targetTranslation = "telapak kaki",
        correctAnswer = "telapak kaki",
        audioToSpeak = "脚",
        pictureOptions = listOf(
            PictureOption("u32_s4_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u32_s4_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u32_s4_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u32_s4_p1_p1_1", "telapak kaki", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u32_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "腿",
        targetPinyin = "tuǐ",
        targetTranslation = "kaki / tungkai",
        correctAnswer = "kaki / tungkai",
        audioToSpeak = "腿",
        pictureOptions = listOf(
            PictureOption("u32_s4_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u32_s4_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u32_s4_p1_p2_1", "kaki / tungkai", "", R.drawable.art_edu_study, true),
            PictureOption("u32_s4_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u32_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s4_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u32_s4_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u32_s4_p1_q3_pc1_opt2", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s4_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u32_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s4_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u32_s4_p1_q3_pc2_opt2", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s4_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s4_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u32_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p1_q3_1", "脚", "jiǎo", "telapak kaki"),
            MatchPairItem("u32_s4_p1_q3_2", "腿", "tuǐ", "kaki / tungkai"),
            MatchPairItem("u32_s4_p1_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s4_p1_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "telapak kaki",
        sentenceWithBlank = "脚 (________)",
        targetHanzi = "脚",
        targetPinyin = "jiǎo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "脚"
    ),
    Exercise(
        id = "u32_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaki / tungkai",
        sentenceWithBlank = "腿 (________)",
        targetHanzi = "腿",
        targetPinyin = "tuǐ",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "腿"
    ),
    Exercise(
        id = "u32_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走 累 了 歇歇 脚",
        targetPinyin = "Zǒu lèi le xiēxie jiǎo",
        targetTranslation = "Capek berjalan, istirahatkan kaki sebentar.",
        options = listOf(
            "Capek berjalan, istirahatkan kaki sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Capek berjalan, istirahatkan kaki sebentar.",
        audioToSpeak = "走累了歇歇脚。"
    ),
    Exercise(
        id = "u32_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 双 鞋 大小 合适",
        targetPinyin = "Zhè shuāng xié dàxiǎo héshì",
        targetTranslation = "Sepatu ini ukurannya pas.",
        options = listOf(
            "Sepatu ini ukurannya pas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepatu ini ukurannya pas.",
        audioToSpeak = "这双鞋大小合适。"
    ),
    Exercise(
        id = "u32_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "走 累 了 歇歇 脚",
        targetPinyin = "Zǒu lèi le xiēxie jiǎo",
        targetTranslation = "Capek berjalan, istirahatkan kaki sebentar.",
        sentenceWithBlank = "Arti dari 「脚」 adalah ________.",
        options = listOf("gemuk", "kurus", "telapak kaki", "pendek (tinggi)"),
        correctAnswer = "telapak kaki",
        audioToSpeak = "走累了歇歇脚。"
    ),
    Exercise(
        id = "u32_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Capek berjalan, istirahatkan kaki sebentar.",
        targetHanzi = "走 累 了 歇歇 脚",
        targetPinyin = "Zǒu lèi le xiēxie jiǎo",
        wordChips = listOf("累:lèi", "脚:jiǎo", "走:Zǒu", "歇歇:xiēxie", "了:le"),
        correctAnswer = "走,累,了,歇歇,脚",
        illustrationRes = 0,
        audioToSpeak = "走累了歇歇脚。"
    ),
    Exercise(
        id = "u32_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepatu ini ukurannya pas.",
        targetHanzi = "这 双 鞋 大小 合适",
        targetPinyin = "Zhè shuāng xié dàxiǎo héshì",
        wordChips = listOf("这:Zhè", "大小:dàxiǎo", "合适:héshì", "双:shuāng", "鞋:xié"),
        correctAnswer = "这,双,鞋,大小,合适",
        audioToSpeak = "这双鞋大小合适。"
    )
)

val bab32Stage4Part2Exercises = listOf(
    Exercise(
        id = "u32_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "腿",
        targetPinyin = "tuǐ",
        targetTranslation = "kaki / tungkai",
        correctAnswer = "kaki / tungkai",
        audioToSpeak = "腿",
        pictureOptions = listOf(
            PictureOption("u32_s4_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u32_s4_p2_p1_1", "kaki / tungkai", "", R.drawable.art_tour_travel, true),
            PictureOption("u32_s4_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u32_s4_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u32_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大小",
        targetPinyin = "dàxiǎo",
        targetTranslation = "ukuran",
        correctAnswer = "ukuran",
        audioToSpeak = "大小",
        pictureOptions = listOf(
            PictureOption("u32_s4_p2_p2_1", "ukuran", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u32_s4_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u32_s4_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u32_s4_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u32_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s4_p2_q3_pc1_opt3", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s4_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u32_s4_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s4_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u32_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s4_p2_q3_pc2_opt3", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s4_p2_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u32_s4_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s4_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u32_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p2_q3_1", "腿", "tuǐ", "kaki / tungkai"),
            MatchPairItem("u32_s4_p2_q3_2", "大小", "dàxiǎo", "ukuran"),
            MatchPairItem("u32_s4_p2_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s4_p2_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaki / tungkai",
        sentenceWithBlank = "腿 (________)",
        targetHanzi = "腿",
        targetPinyin = "tuǐ",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "腿"
    ),
    Exercise(
        id = "u32_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ukuran",
        sentenceWithBlank = "大小 (________)",
        targetHanzi = "大小",
        targetPinyin = "dàxiǎo",
        correctAnswer = "daxiao",
        keyboardKeys = listOf("d", "a", "x", "i", "o", "e", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大小"
    ),
    Exercise(
        id = "u32_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "跑完 步做做 拉伸 腿就 不会 酸痛了",
        targetPinyin = "Pǎowán bùzuòzuò lāshēn tuǐjiù búhuì suāntòngle",
        targetTranslation = "Selesai lari lakukan peregangan agar kaki tidak pegal.",
        options = listOf(
            "Selesai lari lakukan peregangan agar kaki tidak pegal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selesai lari lakukan peregangan agar kaki tidak pegal.",
        audioToSpeak = "跑完步做做拉伸腿就不会酸痛了。"
    ),
    Exercise(
        id = "u32_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买衣服 时要 先看 清楚 尺码和 大小",
        targetPinyin = "Mǎiyīfu shíyào xiānkàn qīngchu chǐmǎhé dàxiǎo",
        targetTranslation = "Saat membeli baju periksa dulu ukuran dan sizenya dengan teliti.",
        options = listOf(
            "Saat membeli baju periksa dulu ukuran dan sizenya dengan teliti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat membeli baju periksa dulu ukuran dan sizenya dengan teliti.",
        audioToSpeak = "买衣服时要先看清楚尺码和大小。"
    ),
    Exercise(
        id = "u32_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "跑完 步做做 拉伸 腿就 不会 酸痛了",
        targetPinyin = "Pǎowán bùzuòzuò lāshēn tuǐjiù búhuì suāntòngle",
        targetTranslation = "Selesai lari lakukan peregangan agar kaki tidak pegal.",
        sentenceWithBlank = "Selesai lari lakukan peregangan agar ________ tidak pegal.",
        options = listOf("kaki", "gemuk", "kurus", "pendek (tinggi)"),
        correctAnswer = "kaki",
        audioToSpeak = "跑完步做做拉伸腿就不会酸痛了。"
    ),
    Exercise(
        id = "u32_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesai lari lakukan peregangan agar kaki tidak pegal.",
        targetHanzi = "跑完 步做做 拉伸 腿就 不会 酸痛了",
        targetPinyin = "Pǎowán bùzuòzuò lāshēn tuǐjiù búhuì suāntòngle",
        wordChips = listOf("酸痛了:suāntòngle", "不会:búhuì", "步做做:bùzuòzuò", "拉伸:lāshēn", "腿就:tuǐjiù", "跑完:Pǎowán"),
        correctAnswer = "跑完,步做做,拉伸,腿就,不会,酸痛了",
        illustrationRes = 0,
        audioToSpeak = "跑完步做做拉伸腿就不会酸痛了。"
    ),
    Exercise(
        id = "u32_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat membeli baju periksa dulu ukuran dan sizenya dengan teliti.",
        targetHanzi = "买衣服 时要 先看 清楚 尺码和 大小",
        targetPinyin = "Mǎiyīfu shíyào xiānkàn qīngchu chǐmǎhé dàxiǎo",
        wordChips = listOf("买衣服:Mǎiyīfu", "先看:xiānkàn", "清楚:qīngchu", "大小:dàxiǎo", "尺码和:chǐmǎhé", "时要:shíyào"),
        correctAnswer = "买衣服,时要,先看,清楚,尺码和,大小",
        audioToSpeak = "买衣服时要先看清楚尺码和大小。"
    )
)
