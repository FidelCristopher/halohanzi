package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 5: Di Sini
 * Kosakata: 这儿 (zhèr), 这里 (zhèlǐ)
 */

val bab9Stage5Part1Exercises = listOf(
    Exercise(
        id = "u9_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请坐在这儿",
        targetPinyin = "Qǐng zuò zài zhèr",
        targetTranslation = "Silakan duduk di sini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "坐:zuò", "这儿:zhèr", "请:Qǐng"),
        correctAnswer = "请,坐,在,这儿",
        audioToSpeak = "请坐在这儿。"
    ),
    Exercise(
        id = "u9_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里环境真安静",
        targetPinyin = "Zhèlǐ huánjìng zhēn ānjìng",
        targetTranslation = "Lingkungan di sini benar-benar tenang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这里:Zhèlǐ", "安静:ānjìng", "环境:huánjìng", "真:zhēn"),
        correctAnswer = "这里,环境,真,安静",
        audioToSpeak = "这里环境真安静。"
    ),
    Exercise(
        id = "u9_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请坐在这儿",
        targetPinyin = "Qǐng zuò zài zhèr",
        targetTranslation = "Silakan duduk di sini.",
        sentenceWithBlank = "____ 坐 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "这儿:zhèr", "在:zài", "坐:zuò"),
        correctAnswer = "请,这儿",
        audioToSpeak = "请坐在这儿。"
    ),
    Exercise(
        id = "u9_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里环境真安静",
        targetPinyin = "Zhèlǐ huánjìng zhēn ānjìng",
        targetTranslation = "Lingkungan di sini benar-benar tenang.",
        sentenceWithBlank = "____ 环境 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "安静:ānjìng", "环境:huánjìng", "真:zhēn"),
        correctAnswer = "这里,安静",
        audioToSpeak = "这里环境真安静。"
    ),
    Exercise(
        id = "u9_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这儿",
        targetPinyin = "zhèr",
        targetTranslation = "di sini (lisan)",
        correctAnswer = "di sini (lisan)",
        audioToSpeak = "这儿",
        pictureOptions = listOf(
            PictureOption("u9_s5_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u9_s5_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u9_s5_p1_p1_1", "di sini (lisan)", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u9_s5_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u9_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这里",
        targetPinyin = "zhèlǐ",
        targetTranslation = "di sini",
        correctAnswer = "di sini",
        audioToSpeak = "这里",
        pictureOptions = listOf(
            PictureOption("u9_s5_p1_p2_1", "di sini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u9_s5_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u9_s5_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u9_s5_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u9_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u9_s5_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u9_s5_p1_q3_pc1_opt3", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s5_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u9_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s5_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u9_s5_p1_q3_pc2_opt3", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s5_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u9_s5_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u9_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s5_p1_q3_1", "这儿", "zhèr", "di sini (lisan)"),
            MatchPairItem("u9_s5_p1_q3_2", "这里", "zhèlǐ", "di sini"),
            MatchPairItem("u9_s5_p1_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s5_p1_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sini (lisan)",
        sentenceWithBlank = "这儿 (________)",
        targetHanzi = "这儿",
        targetPinyin = "zhèr",
        correctAnswer = "zher",
        keyboardKeys = listOf("z", "h", "e", "r", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "这儿"
    ),
    Exercise(
        id = "u9_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sini",
        sentenceWithBlank = "这里 (________)",
        targetHanzi = "这里",
        targetPinyin = "zhèlǐ",
        correctAnswer = "zheli",
        keyboardKeys = listOf("z", "h", "e", "l", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "这里"
    ),
    Exercise(
        id = "u9_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 坐 在 这儿",
        targetPinyin = "Qǐng zuò zài zhèr",
        targetTranslation = "Silakan duduk di sini.",
        options = listOf(
            "Silakan duduk di sini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan duduk di sini.",
        audioToSpeak = "请坐在这儿。"
    ),
    Exercise(
        id = "u9_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 环境 真 安静",
        targetPinyin = "Zhèlǐ huánjìng zhēn ānjìng",
        targetTranslation = "Lingkungan di sini benar-benar tenang.",
        options = listOf(
            "Lingkungan di sini benar-benar tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lingkungan di sini benar-benar tenang.",
        audioToSpeak = "这里环境真安静。"
    ),
    Exercise(
        id = "u9_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 坐 在 这儿",
        targetPinyin = "Qǐng zuò zài zhèr",
        targetTranslation = "Silakan duduk di sini.",
        sentenceWithBlank = "Silakan duduk ________.",
        options = listOf("atas", "dalam", "bawah", "di sini (lisan)"),
        correctAnswer = "di sini (lisan)",
        audioToSpeak = "请坐在这儿。"
    ),
    Exercise(
        id = "u9_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan duduk di sini.",
        targetHanzi = "请 坐 在 这儿",
        targetPinyin = "Qǐng zuò zài zhèr",
        wordChips = listOf("在:zài", "坐:zuò", "这儿:zhèr", "请:Qǐng"),
        correctAnswer = "请,坐,在,这儿",
        illustrationRes = 0,
        audioToSpeak = "请坐在这儿。"
    ),
    Exercise(
        id = "u9_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lingkungan di sini benar-benar tenang.",
        targetHanzi = "这里 环境 真 安静",
        targetPinyin = "Zhèlǐ huánjìng zhēn ānjìng",
        wordChips = listOf("这里:Zhèlǐ", "安静:ānjìng", "环境:huánjìng", "真:zhēn"),
        correctAnswer = "这里,环境,真,安静",
        audioToSpeak = "这里环境真安静。"
    )
)

val bab9Stage5Part2Exercises = listOf(
    Exercise(
        id = "u9_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这儿",
        targetPinyin = "zhèr",
        targetTranslation = "di sini (lisan)",
        correctAnswer = "di sini (lisan)",
        audioToSpeak = "这儿",
        pictureOptions = listOf(
            PictureOption("u9_s5_p2_p1_1", "di sini (lisan)", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u9_s5_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u9_s5_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u9_s5_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u9_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这里",
        targetPinyin = "zhèlǐ",
        targetTranslation = "di sini",
        correctAnswer = "di sini",
        audioToSpeak = "这里",
        pictureOptions = listOf(
            PictureOption("u9_s5_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u9_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u9_s5_p2_p2_1", "di sini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u9_s5_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u9_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u9_s5_p2_q3_pc1_opt4", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s5_p2_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u9_s5_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u9_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s5_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u9_s5_p2_q3_pc2_opt4", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s5_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u9_s5_p2_q3_pc2_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u9_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s5_p2_q3_1", "这儿", "zhèr", "di sini (lisan)"),
            MatchPairItem("u9_s5_p2_q3_2", "这里", "zhèlǐ", "di sini"),
            MatchPairItem("u9_s5_p2_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s5_p2_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sini (lisan)",
        sentenceWithBlank = "这儿 (________)",
        targetHanzi = "这儿",
        targetPinyin = "zhèr",
        correctAnswer = "zher",
        keyboardKeys = listOf("z", "h", "e", "r", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "这儿"
    ),
    Exercise(
        id = "u9_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sini",
        sentenceWithBlank = "这里 (________)",
        targetHanzi = "这里",
        targetPinyin = "zhèlǐ",
        correctAnswer = "zheli",
        keyboardKeys = listOf("z", "h", "e", "l", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "这里"
    ),
    Exercise(
        id = "u9_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你先 在 这儿 稍微 等 我",
        targetPinyin = "Nǐxiān zài zhèr shāowēi děng wǒ",
        targetTranslation = "Kamu tunggu saya sebentar di sini dulu.",
        options = listOf(
            "Kamu tunggu saya sebentar di sini dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu tunggu saya sebentar di sini dulu.",
        audioToSpeak = "你先在这儿稍微等我。"
    ),
    Exercise(
        id = "u9_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 离 地铁站 非常 近很 方便",
        targetPinyin = "Zhèlǐ lí dìtiězhàn fēicháng jìnhěn fāngbiàn",
        targetTranslation = "Di sini sangat dekat dengan stasiun MRT, praktis sekali.",
        options = listOf(
            "Di sini sangat dekat dengan stasiun MRT, praktis sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sini sangat dekat dengan stasiun MRT, praktis sekali.",
        audioToSpeak = "这里离地铁站非常近很方便。"
    ),
    Exercise(
        id = "u9_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你先 在 这儿 稍微 等 我",
        targetPinyin = "Nǐxiān zài zhèr shāowēi děng wǒ",
        targetTranslation = "Kamu tunggu saya sebentar di sini dulu.",
        sentenceWithBlank = "Kamu tunggu saya sebentar ________ dulu.",
        options = listOf("dalam", "atas", "di sini (lisan)", "bawah"),
        correctAnswer = "di sini (lisan)",
        audioToSpeak = "你先在这儿稍微等我。"
    ),
    Exercise(
        id = "u9_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu tunggu saya sebentar di sini dulu.",
        targetHanzi = "你先 在 这儿 稍微 等 我",
        targetPinyin = "Nǐxiān zài zhèr shāowēi děng wǒ",
        wordChips = listOf("等:děng", "在:zài", "稍微:shāowēi", "这儿:zhèr", "我:wǒ", "你先:Nǐxiān"),
        correctAnswer = "你先,在,这儿,稍微,等,我",
        illustrationRes = 0,
        audioToSpeak = "你先在这儿稍微等我。"
    ),
    Exercise(
        id = "u9_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di sini sangat dekat dengan stasiun MRT, praktis sekali.",
        targetHanzi = "这里 离 地铁站 非常 近很 方便",
        targetPinyin = "Zhèlǐ lí dìtiězhàn fēicháng jìnhěn fāngbiàn",
        wordChips = listOf("近很:jìnhěn", "离:lí", "方便:fāngbiàn", "非常:fēicháng", "地铁站:dìtiězhàn", "这里:Zhèlǐ"),
        correctAnswer = "这里,离,地铁站,非常,近很,方便",
        audioToSpeak = "这里离地铁站非常近很方便。"
    )
)
