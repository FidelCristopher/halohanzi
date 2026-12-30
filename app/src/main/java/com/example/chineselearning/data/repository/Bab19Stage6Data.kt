package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 19 - Stage 6: Membosankan & Rusak
 * Kosakata: 没意思 (méiyìsi), 坏 (huài)
 */

val bab19Stage6Part1Exercises = listOf(
    Exercise(
        id = "u19_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部电影没意思",
        targetPinyin = "Zhè bù diànyǐng méiyìsi",
        targetTranslation = "Film ini membosankan.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("没意思:méiyìsi", "电影:diànyǐng", "部:bù", "这:Zhè"),
        correctAnswer = "这,部,电影,没意思",
        audioToSpeak = "这部电影没意思。"
    ),
    Exercise(
        id = "u19_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我手机屏幕坏了",
        targetPinyin = "Wǒ shǒujī píngmù huài le",
        targetTranslation = "Layar ponsel saya rusak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("屏幕:píngmù", "坏:huài", "了:le", "手机:shǒujī", "我:Wǒ"),
        correctAnswer = "我,手机,屏幕,坏,了",
        audioToSpeak = "我手机屏幕坏了。"
    ),
    Exercise(
        id = "u19_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部电影没意思",
        targetPinyin = "Zhè bù diànyǐng méiyìsi",
        targetTranslation = "Film ini membosankan.",
        sentenceWithBlank = "____ 部 电影 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "没意思:méiyìsi", "电影:diànyǐng", "部:bù"),
        correctAnswer = "这,没意思",
        audioToSpeak = "这部电影没意思。"
    ),
    Exercise(
        id = "u19_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我手机屏幕坏了",
        targetPinyin = "Wǒ shǒujī píngmù huài le",
        targetTranslation = "Layar ponsel saya rusak.",
        sentenceWithBlank = "____ 手机 屏幕 坏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "屏幕:píngmù", "坏:huài"),
        correctAnswer = "我,了",
        audioToSpeak = "我手机屏幕坏了。"
    ),
    Exercise(
        id = "u19_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没意思",
        targetPinyin = "méiyìsi",
        targetTranslation = "membosankan",
        correctAnswer = "membosankan",
        audioToSpeak = "没意思",
        pictureOptions = listOf(
            PictureOption("u19_s6_p1_p1_1", "membosankan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u19_s6_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u19_s6_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u19_s6_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u19_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坏",
        targetPinyin = "huài",
        targetTranslation = "rusak / basi / buruk",
        correctAnswer = "rusak / basi / buruk",
        audioToSpeak = "坏",
        pictureOptions = listOf(
            PictureOption("u19_s6_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u19_s6_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u19_s6_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u19_s6_p1_p2_1", "rusak / basi / buruk", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u19_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u19_s6_p1_q3_pc1_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u19_s6_p1_q3_pc1_opt1", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s6_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u19_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s6_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u19_s6_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u19_s6_p1_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u19_s6_p1_q3_pc2_opt1", "memesan (makanan)", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u19_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s6_p1_q3_1", "没意思", "méiyìsi", "membosankan"),
            MatchPairItem("u19_s6_p1_q3_2", "坏", "huài", "rusak / basi / buruk"),
            MatchPairItem("u19_s6_p1_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s6_p1_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membosankan",
        sentenceWithBlank = "没意思 (________)",
        targetHanzi = "没意思",
        targetPinyin = "méiyìsi",
        correctAnswer = "meiyisi",
        keyboardKeys = listOf("m", "e", "i", "y", "s", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "没意思"
    ),
    Exercise(
        id = "u19_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rusak / basi / buruk",
        sentenceWithBlank = "坏 (________)",
        targetHanzi = "坏",
        targetPinyin = "huài",
        correctAnswer = "huai",
        keyboardKeys = listOf("h", "u", "a", "i", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "坏"
    ),
    Exercise(
        id = "u19_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 电影 没意思",
        targetPinyin = "Zhè bù diànyǐng méiyìsi",
        targetTranslation = "Film ini membosankan.",
        options = listOf(
            "Film ini membosankan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film ini membosankan.",
        audioToSpeak = "这部电影没意思。"
    ),
    Exercise(
        id = "u19_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 手机 屏幕 坏 了",
        targetPinyin = "Wǒ shǒujī píngmù huài le",
        targetTranslation = "Layar ponsel saya rusak.",
        options = listOf(
            "Layar ponsel saya rusak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Layar ponsel saya rusak.",
        audioToSpeak = "我手机屏幕坏了。"
    ),
    Exercise(
        id = "u19_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 部 电影 没意思",
        targetPinyin = "Zhè bù diànyǐng méiyìsi",
        targetTranslation = "Film ini membosankan.",
        sentenceWithBlank = "Film ini ________.",
        options = listOf("daging", "membosankan", "rumah makan", "memesan (makanan)"),
        correctAnswer = "membosankan",
        audioToSpeak = "这部电影没意思。"
    ),
    Exercise(
        id = "u19_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini membosankan.",
        targetHanzi = "这 部 电影 没意思",
        targetPinyin = "Zhè bù diànyǐng méiyìsi",
        wordChips = listOf("没意思:méiyìsi", "电影:diànyǐng", "部:bù", "这:Zhè"),
        correctAnswer = "这,部,电影,没意思",
        illustrationRes = 0,
        audioToSpeak = "这部电影没意思。"
    ),
    Exercise(
        id = "u19_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Layar ponsel saya rusak.",
        targetHanzi = "我 手机 屏幕 坏 了",
        targetPinyin = "Wǒ shǒujī píngmù huài le",
        wordChips = listOf("屏幕:píngmù", "坏:huài", "了:le", "手机:shǒujī", "我:Wǒ"),
        correctAnswer = "我,手机,屏幕,坏,了",
        audioToSpeak = "我手机屏幕坏了。"
    )
)

val bab19Stage6Part2Exercises = listOf(
    Exercise(
        id = "u19_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没意思",
        targetPinyin = "méiyìsi",
        targetTranslation = "membosankan",
        correctAnswer = "membosankan",
        audioToSpeak = "没意思",
        pictureOptions = listOf(
            PictureOption("u19_s6_p2_p1_1", "membosankan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u19_s6_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u19_s6_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u19_s6_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u19_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坏",
        targetPinyin = "huài",
        targetTranslation = "rusak / basi / buruk",
        correctAnswer = "rusak / basi / buruk",
        audioToSpeak = "坏",
        pictureOptions = listOf(
            PictureOption("u19_s6_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u19_s6_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u19_s6_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u19_s6_p2_p2_1", "rusak / basi / buruk", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u19_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s6_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u19_s6_p2_q3_pc1_opt2", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s6_p2_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u19_s6_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u19_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s6_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u19_s6_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u19_s6_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u19_s6_p2_q3_pc2_opt4", "memesan (makanan)", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u19_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s6_p2_q3_1", "没意思", "méiyìsi", "membosankan"),
            MatchPairItem("u19_s6_p2_q3_2", "坏", "huài", "rusak / basi / buruk"),
            MatchPairItem("u19_s6_p2_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s6_p2_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membosankan",
        sentenceWithBlank = "没意思 (________)",
        targetHanzi = "没意思",
        targetPinyin = "méiyìsi",
        correctAnswer = "meiyisi",
        keyboardKeys = listOf("m", "e", "i", "y", "s", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "没意思"
    ),
    Exercise(
        id = "u19_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rusak / basi / buruk",
        sentenceWithBlank = "坏 (________)",
        targetHanzi = "坏",
        targetPinyin = "huài",
        correctAnswer = "huai",
        keyboardKeys = listOf("h", "u", "a", "i", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "坏"
    ),
    Exercise(
        id = "u19_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一个 人在 家刷 手机 真 没意思",
        targetPinyin = "Yígè rénzài jiāshuā shǒujī zhēn méiyìsi",
        targetTranslation = "Sendirian di rumah main ponsel sungguh membosankan.",
        options = listOf(
            "Sendirian di rumah main ponsel sungguh membosankan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sendirian di rumah main ponsel sungguh membosankan.",
        audioToSpeak = "一个人在家刷手机真没意思。"
    ),
    Exercise(
        id = "u19_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 天热 牛奶放 外面 容易 坏",
        targetPinyin = "Xiàtiān tiānrè niúnǎifàng wàimiàn róngyì huài",
        targetTranslation = "Musim panas udara panas, susu ditaruh di luar cepat basi.",
        options = listOf(
            "Musim panas udara panas, susu ditaruh di luar cepat basi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim panas udara panas, susu ditaruh di luar cepat basi.",
        audioToSpeak = "夏天天热牛奶放外面容易坏。"
    ),
    Exercise(
        id = "u19_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "一个 人在 家刷 手机 真 没意思",
        targetPinyin = "Yígè rénzài jiāshuā shǒujī zhēn méiyìsi",
        targetTranslation = "Sendirian di rumah main ponsel sungguh membosankan.",
        sentenceWithBlank = "Sendirian di rumah main ponsel sungguh ________.",
        options = listOf("daging", "membosankan", "memesan (makanan)", "rumah makan"),
        correctAnswer = "membosankan",
        audioToSpeak = "一个人在家刷手机真没意思。"
    ),
    Exercise(
        id = "u19_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sendirian di rumah main ponsel sungguh membosankan.",
        targetHanzi = "一个 人在 家刷 手机 真 没意思",
        targetPinyin = "Yígè rénzài jiāshuā shǒujī zhēn méiyìsi",
        wordChips = listOf("真:zhēn", "一个:Yígè", "人在:rénzài", "手机:shǒujī", "家刷:jiāshuā", "没意思:méiyìsi"),
        correctAnswer = "一个,人在,家刷,手机,真,没意思",
        illustrationRes = 0,
        audioToSpeak = "一个人在家刷手机真没意思。"
    ),
    Exercise(
        id = "u19_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim panas udara panas, susu ditaruh di luar cepat basi.",
        targetHanzi = "夏天 天热 牛奶放 外面 容易 坏",
        targetPinyin = "Xiàtiān tiānrè niúnǎifàng wàimiàn róngyì huài",
        wordChips = listOf("外面:wàimiàn", "容易:róngyì", "坏:huài", "牛奶放:niúnǎifàng", "夏天:Xiàtiān", "天热:tiānrè"),
        correctAnswer = "夏天,天热,牛奶放,外面,容易,坏",
        audioToSpeak = "夏天天热牛奶放外面容易坏。"
    )
)
