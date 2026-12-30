package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 3: Menyetir Mobil & Kereta Api
 * Kosakata: 开车 (kāichē), 火车 (huǒchē)
 */

val bab10Stage3Part1Exercises = listOf(
    Exercise(
        id = "u10_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "开车请注意安全",
        targetPinyin = "Kāichē qǐng zhùyì ānquán",
        targetTranslation = "Saat menyetir harap perhatikan keselamatan.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:qǐng", "开车:Kāichē", "注意:zhùyì", "安全:ānquán"),
        correctAnswer = "开车,请,注意,安全",
        audioToSpeak = "开车请注意安全。"
    ),
    Exercise(
        id = "u10_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我坐火车去",
        targetPinyin = "Wǒ zuò huǒchē qù",
        targetTranslation = "Saya pergi naik kereta api.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "我:Wǒ", "坐:zuò", "火车:huǒchē"),
        correctAnswer = "我,坐,火车,去",
        audioToSpeak = "我坐火车去。"
    ),
    Exercise(
        id = "u10_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "开车请注意安全",
        targetPinyin = "Kāichē qǐng zhùyì ānquán",
        targetTranslation = "Saat menyetir harap perhatikan keselamatan.",
        sentenceWithBlank = "____ 请 注意 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("开车:Kāichē", "安全:ānquán", "请:qǐng", "注意:zhùyì"),
        correctAnswer = "开车,安全",
        audioToSpeak = "开车请注意安全。"
    ),
    Exercise(
        id = "u10_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我坐火车去",
        targetPinyin = "Wǒ zuò huǒchē qù",
        targetTranslation = "Saya pergi naik kereta api.",
        sentenceWithBlank = "____ 坐 火车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "去:qù", "坐:zuò", "火车:huǒchē"),
        correctAnswer = "我,去",
        audioToSpeak = "我坐火车去。"
    ),
    Exercise(
        id = "u10_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开车",
        targetPinyin = "kāichē",
        targetTranslation = "menyetir mobil",
        correctAnswer = "menyetir mobil",
        audioToSpeak = "开车",
        pictureOptions = listOf(
            PictureOption("u10_s3_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u10_s3_p1_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u10_s3_p1_p1_1", "menyetir mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u10_s3_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u10_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火车",
        targetPinyin = "huǒchē",
        targetTranslation = "kereta api",
        correctAnswer = "kereta api",
        audioToSpeak = "火车",
        pictureOptions = listOf(
            PictureOption("u10_s3_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u10_s3_p1_p2_1", "kereta api", "", R.drawable.art_trans_train, true),
            PictureOption("u10_s3_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u10_s3_p1_p2_3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u10_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u10_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u10_s3_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u10_s3_p1_q3_pc1_opt4", "kendaraan / mobil", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u10_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s3_p1_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u10_s3_p1_q3_pc2_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u10_s3_p1_q3_pc2_opt1", "naik / duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u10_s3_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u10_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s3_p1_q3_1", "开车", "kāichē", "menyetir mobil"),
            MatchPairItem("u10_s3_p1_q3_2", "火车", "huǒchē", "kereta api"),
            MatchPairItem("u10_s3_p1_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s3_p1_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetir mobil",
        sentenceWithBlank = "开车 (________)",
        targetHanzi = "开车",
        targetPinyin = "kāichē",
        correctAnswer = "kaiche",
        keyboardKeys = listOf("k", "a", "i", "c", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "开车"
    ),
    Exercise(
        id = "u10_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta api",
        sentenceWithBlank = "火车 (________)",
        targetHanzi = "火车",
        targetPinyin = "huǒchē",
        correctAnswer = "huoche",
        keyboardKeys = listOf("h", "u", "o", "c", "e", "a", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "火车"
    ),
    Exercise(
        id = "u10_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开车 请 注意 安全",
        targetPinyin = "Kāichē qǐng zhùyì ānquán",
        targetTranslation = "Saat menyetir harap perhatikan keselamatan.",
        options = listOf(
            "Saat menyetir harap perhatikan keselamatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menyetir harap perhatikan keselamatan.",
        audioToSpeak = "开车请注意安全。"
    ),
    Exercise(
        id = "u10_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 坐 火车 去",
        targetPinyin = "Wǒ zuò huǒchē qù",
        targetTranslation = "Saya pergi naik kereta api.",
        options = listOf(
            "Saya pergi naik kereta api.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya pergi naik kereta api.",
        audioToSpeak = "我坐火车去。"
    ),
    Exercise(
        id = "u10_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "开车 请 注意 安全",
        targetPinyin = "Kāichē qǐng zhùyì ānquán",
        targetTranslation = "Saat menyetir harap perhatikan keselamatan.",
        sentenceWithBlank = "Arti dari 「开车」 adalah ________.",
        options = listOf("naik", "menyetir mobil", "taksi", "kendaraan"),
        correctAnswer = "menyetir mobil",
        audioToSpeak = "开车请注意安全。"
    ),
    Exercise(
        id = "u10_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menyetir harap perhatikan keselamatan.",
        targetHanzi = "开车 请 注意 安全",
        targetPinyin = "Kāichē qǐng zhùyì ānquán",
        wordChips = listOf("请:qǐng", "开车:Kāichē", "注意:zhùyì", "安全:ānquán"),
        correctAnswer = "开车,请,注意,安全",
        illustrationRes = 0,
        audioToSpeak = "开车请注意安全。"
    ),
    Exercise(
        id = "u10_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya pergi naik kereta api.",
        targetHanzi = "我 坐 火车 去",
        targetPinyin = "Wǒ zuò huǒchē qù",
        wordChips = listOf("去:qù", "我:Wǒ", "坐:zuò", "火车:huǒchē"),
        correctAnswer = "我,坐,火车,去",
        audioToSpeak = "我坐火车去。"
    )
)

val bab10Stage3Part2Exercises = listOf(
    Exercise(
        id = "u10_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开车",
        targetPinyin = "kāichē",
        targetTranslation = "menyetir mobil",
        correctAnswer = "menyetir mobil",
        audioToSpeak = "开车",
        pictureOptions = listOf(
            PictureOption("u10_s3_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u10_s3_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u10_s3_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u10_s3_p2_p1_1", "menyetir mobil", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u10_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火车",
        targetPinyin = "huǒchē",
        targetTranslation = "kereta api",
        correctAnswer = "kereta api",
        audioToSpeak = "火车",
        pictureOptions = listOf(
            PictureOption("u10_s3_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u10_s3_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u10_s3_p2_p2_1", "kereta api", "", R.drawable.art_trans_train, true),
            PictureOption("u10_s3_p2_p2_2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u10_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u10_s3_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u10_s3_p2_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u10_s3_p2_q3_pc1_opt3", "kendaraan / mobil", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u10_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s3_p2_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u10_s3_p2_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u10_s3_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u10_s3_p2_q3_pc2_opt2", "naik / duduk", "", R.drawable.art_fam_chair, true)
        )
    ),
    Exercise(
        id = "u10_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s3_p2_q3_1", "开车", "kāichē", "menyetir mobil"),
            MatchPairItem("u10_s3_p2_q3_2", "火车", "huǒchē", "kereta api"),
            MatchPairItem("u10_s3_p2_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s3_p2_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetir mobil",
        sentenceWithBlank = "开车 (________)",
        targetHanzi = "开车",
        targetPinyin = "kāichē",
        correctAnswer = "kaiche",
        keyboardKeys = listOf("k", "a", "i", "c", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "开车"
    ),
    Exercise(
        id = "u10_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta api",
        sentenceWithBlank = "火车 (________)",
        targetHanzi = "火车",
        targetPinyin = "huǒchē",
        correctAnswer = "huoche",
        keyboardKeys = listOf("h", "u", "o", "c", "e", "a", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "火车"
    ),
    Exercise(
        id = "u10_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 每天 开车 送 弟弟 上学",
        targetPinyin = "Bàba měitiān kāichē sòng dìdi shàngxué",
        targetTranslation = "Ayah setiap hari menyetir mengantar adik ke sekolah.",
        options = listOf(
            "Ayah setiap hari menyetir mengantar adik ke sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah setiap hari menyetir mengantar adik ke sekolah.",
        audioToSpeak = "爸爸每天开车送弟弟上学。"
    ),
    Exercise(
        id = "u10_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐火车 去 上海 只要 两 小时",
        targetPinyin = "Zuòhuǒchē qù Shànghǎi zhǐyào liǎng xiǎoshí",
        targetTranslation = "Naik kereta ke Shanghai hanya butuh dua jam.",
        options = listOf(
            "Naik kereta ke Shanghai hanya butuh dua jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik kereta ke Shanghai hanya butuh dua jam.",
        audioToSpeak = "坐火车去上海只要两小时。"
    ),
    Exercise(
        id = "u10_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爸爸 每天 开车 送 弟弟 上学",
        targetPinyin = "Bàba měitiān kāichē sòng dìdi shàngxué",
        targetTranslation = "Ayah setiap hari menyetir mengantar adik ke sekolah.",
        sentenceWithBlank = "Arti dari 「开车」 adalah ________.",
        options = listOf("menyetir mobil", "naik", "taksi", "kendaraan"),
        correctAnswer = "menyetir mobil",
        audioToSpeak = "爸爸每天开车送弟弟上学。"
    ),
    Exercise(
        id = "u10_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah setiap hari menyetir mengantar adik ke sekolah.",
        targetHanzi = "爸爸 每天 开车 送 弟弟 上学",
        targetPinyin = "Bàba měitiān kāichē sòng dìdi shàngxué",
        wordChips = listOf("开车:kāichē", "弟弟:dìdi", "每天:měitiān", "爸爸:Bàba", "上学:shàngxué", "送:sòng"),
        correctAnswer = "爸爸,每天,开车,送,弟弟,上学",
        illustrationRes = 0,
        audioToSpeak = "爸爸每天开车送弟弟上学。"
    ),
    Exercise(
        id = "u10_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Naik kereta ke Shanghai hanya butuh dua jam.",
        targetHanzi = "坐火车 去 上海 只要 两 小时",
        targetPinyin = "Zuòhuǒchē qù Shànghǎi zhǐyào liǎng xiǎoshí",
        wordChips = listOf("只要:zhǐyào", "小时:xiǎoshí", "上海:Shànghǎi", "坐火车:Zuòhuǒchē", "去:qù", "两:liǎng"),
        correctAnswer = "坐火车,去,上海,只要,两,小时",
        audioToSpeak = "坐火车去上海只要两小时。"
    )
)
