package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 28 - Stage 1: Dibandingkan & Paling
 * Kosakata: 比 (bǐ), 最 (zuì)
 */

val bab28Stage1Part1Exercises = listOf(
    Exercise(
        id = "u28_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天比昨天凉快",
        targetPinyin = "Jīntiān bǐ zuótiān liángkuai",
        targetTranslation = "Hari ini lebih sejuk daripada kemarin.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "昨天:zuótiān", "凉快:liángkuai", "比:bǐ"),
        correctAnswer = "今天,比,昨天,凉快",
        audioToSpeak = "今天比昨天凉快。"
    ),
    Exercise(
        id = "u28_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我最喜欢吃芒果",
        targetPinyin = "Wǒ zuì xǐhuan chī mángguǒ",
        targetTranslation = "Saya paling suka makan mangga.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("芒果:mángguǒ", "吃:chī", "喜欢:xǐhuan", "最:zuì", "我:Wǒ"),
        correctAnswer = "我,最,喜欢,吃,芒果",
        audioToSpeak = "我最喜欢吃芒果。"
    ),
    Exercise(
        id = "u28_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天比昨天凉快",
        targetPinyin = "Jīntiān bǐ zuótiān liángkuai",
        targetTranslation = "Hari ini lebih sejuk daripada kemarin.",
        sentenceWithBlank = "____ 比 昨天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "凉快:liángkuai", "昨天:zuótiān", "比:bǐ"),
        correctAnswer = "今天,凉快",
        audioToSpeak = "今天比昨天凉快。"
    ),
    Exercise(
        id = "u28_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我最喜欢吃芒果",
        targetPinyin = "Wǒ zuì xǐhuan chī mángguǒ",
        targetTranslation = "Saya paling suka makan mangga.",
        sentenceWithBlank = "____ 最 喜欢 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "芒果:mángguǒ", "吃:chī", "喜欢:xǐhuan"),
        correctAnswer = "我,芒果",
        audioToSpeak = "我最喜欢吃芒果。"
    ),
    Exercise(
        id = "u28_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s1_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u28_s1_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u28_s1_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u28_s1_p1_p1_1", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u28_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s1_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u28_s1_p1_p2_1", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s1_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s1_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u28_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "de",
        targetTranslation = "partikel derajat/komplemen",
        correctAnswer = "partikel derajat/komplemen",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u28_s1_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u28_s1_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u28_s1_p1_q3_pc1_opt1", "partikel derajat/komplemen", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u28_s1_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u28_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地",
        targetPinyin = "de",
        targetTranslation = "partikel keterangan (-ly)",
        correctAnswer = "partikel keterangan (-ly)",
        audioToSpeak = "地",
        pictureOptions = listOf(
            PictureOption("u28_s1_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u28_s1_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u28_s1_p1_q3_pc2_opt3", "partikel keterangan (-ly)", "", R.drawable.art_city_village, true),
            PictureOption("u28_s1_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u28_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s1_p1_q3_1", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s1_p1_q3_2", "最", "zuì", "paling"),
            MatchPairItem("u28_s1_p1_q3_3", "得", "de", "partikel derajat/komplemen"),
            MatchPairItem("u28_s1_p1_q3_4", "地", "de", "partikel keterangan (-ly)")
        )
    ),
    Exercise(
        id = "u28_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibandingkan dengan",
        sentenceWithBlank = "比 (________)",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "比"
    ),
    Exercise(
        id = "u28_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paling",
        sentenceWithBlank = "最 (________)",
        targetHanzi = "最",
        targetPinyin = "zuì",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "最"
    ),
    Exercise(
        id = "u28_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 比 昨天 凉快",
        targetPinyin = "Jīntiān bǐ zuótiān liángkuai",
        targetTranslation = "Hari ini lebih sejuk daripada kemarin.",
        options = listOf(
            "Hari ini lebih sejuk daripada kemarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini lebih sejuk daripada kemarin.",
        audioToSpeak = "今天比昨天凉快。"
    ),
    Exercise(
        id = "u28_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最 喜欢 吃 芒果",
        targetPinyin = "Wǒ zuì xǐhuan chī mángguǒ",
        targetTranslation = "Saya paling suka makan mangga.",
        options = listOf(
            "Saya paling suka makan mangga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya paling suka makan mangga.",
        audioToSpeak = "我最喜欢吃芒果。"
    ),
    Exercise(
        id = "u28_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 比 昨天 凉快",
        targetPinyin = "Jīntiān bǐ zuótiān liángkuai",
        targetTranslation = "Hari ini lebih sejuk daripada kemarin.",
        sentenceWithBlank = "Arti dari 「比」 adalah ________.",
        options = listOf("partikel keterangan (-ly)", "paling", "partikel derajat", "dibandingkan dengan"),
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "今天比昨天凉快。"
    ),
    Exercise(
        id = "u28_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini lebih sejuk daripada kemarin.",
        targetHanzi = "今天 比 昨天 凉快",
        targetPinyin = "Jīntiān bǐ zuótiān liángkuai",
        wordChips = listOf("今天:Jīntiān", "昨天:zuótiān", "凉快:liángkuai", "比:bǐ"),
        correctAnswer = "今天,比,昨天,凉快",
        illustrationRes = 0,
        audioToSpeak = "今天比昨天凉快。"
    ),
    Exercise(
        id = "u28_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya paling suka makan mangga.",
        targetHanzi = "我 最 喜欢 吃 芒果",
        targetPinyin = "Wǒ zuì xǐhuan chī mángguǒ",
        wordChips = listOf("芒果:mángguǒ", "吃:chī", "喜欢:xǐhuan", "最:zuì", "我:Wǒ"),
        correctAnswer = "我,最,喜欢,吃,芒果",
        audioToSpeak = "我最喜欢吃芒果。"
    )
)

val bab28Stage1Part2Exercises = listOf(
    Exercise(
        id = "u28_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s1_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u28_s1_p2_p1_1", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s1_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s1_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u28_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s1_p2_p2_1", "paling", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u28_s1_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u28_s1_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u28_s1_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u28_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "de",
        targetTranslation = "partikel derajat/komplemen",
        correctAnswer = "partikel derajat/komplemen",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u28_s1_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u28_s1_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u28_s1_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u28_s1_p2_q3_pc1_opt1", "partikel derajat/komplemen", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u28_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地",
        targetPinyin = "de",
        targetTranslation = "partikel keterangan (-ly)",
        correctAnswer = "partikel keterangan (-ly)",
        audioToSpeak = "地",
        pictureOptions = listOf(
            PictureOption("u28_s1_p2_q3_pc2_opt4", "partikel keterangan (-ly)", "", R.drawable.art_city_village, true),
            PictureOption("u28_s1_p2_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u28_s1_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u28_s1_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u28_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s1_p2_q3_1", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s1_p2_q3_2", "最", "zuì", "paling"),
            MatchPairItem("u28_s1_p2_q3_3", "得", "de", "partikel derajat/komplemen"),
            MatchPairItem("u28_s1_p2_q3_4", "地", "de", "partikel keterangan (-ly)")
        )
    ),
    Exercise(
        id = "u28_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibandingkan dengan",
        sentenceWithBlank = "比 (________)",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "比"
    ),
    Exercise(
        id = "u28_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paling",
        sentenceWithBlank = "最 (________)",
        targetHanzi = "最",
        targetPinyin = "zuì",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "最"
    ),
    Exercise(
        id = "u28_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐高铁 比坐 汽车 快了 整整两 小时",
        targetPinyin = "Zuògāotiě bǐzuò qìchē kuàile zhěngzhěngliǎng xiǎoshí",
        targetTranslation = "Naik kereta cepat lebih cepat dua jam penuh daripada naik mobil.",
        options = listOf(
            "Naik kereta cepat lebih cepat dua jam penuh daripada naik mobil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik kereta cepat lebih cepat dua jam penuh daripada naik mobil.",
        audioToSpeak = "坐高铁比坐汽车快了整整两小时。"
    ),
    Exercise(
        id = "u28_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "巴厘岛 是我 去过 最美的 海岛 之一",
        targetPinyin = "Bālídǎo shìwǒ qùguò zuìměide hǎidǎo zhīyī",
        targetTranslation = "Bali adalah salah satu pulau terindah yang pernah saya kunjungi.",
        options = listOf(
            "Bali adalah salah satu pulau terindah yang pernah saya kunjungi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bali adalah salah satu pulau terindah yang pernah saya kunjungi.",
        audioToSpeak = "巴厘岛是我去过最美的海岛之一。"
    ),
    Exercise(
        id = "u28_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坐高铁 比坐 汽车 快了 整整两 小时",
        targetPinyin = "Zuògāotiě bǐzuò qìchē kuàile zhěngzhěngliǎng xiǎoshí",
        targetTranslation = "Naik kereta cepat lebih cepat dua jam penuh daripada naik mobil.",
        sentenceWithBlank = "Arti dari 「比」 adalah ________.",
        options = listOf("partikel derajat", "paling", "partikel keterangan (-ly)", "dibandingkan dengan"),
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "坐高铁比坐汽车快了整整两小时。"
    ),
    Exercise(
        id = "u28_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik kereta cepat lebih cepat dua jam penuh daripada naik mobil.",
        targetHanzi = "坐高铁 比坐 汽车 快了 整整两 小时",
        targetPinyin = "Zuògāotiě bǐzuò qìchē kuàile zhěngzhěngliǎng xiǎoshí",
        wordChips = listOf("整整两:zhěngzhěngliǎng", "坐高铁:Zuògāotiě", "汽车:qìchē", "比坐:bǐzuò", "快了:kuàile", "小时:xiǎoshí"),
        correctAnswer = "坐高铁,比坐,汽车,快了,整整两,小时",
        illustrationRes = 0,
        audioToSpeak = "坐高铁比坐汽车快了整整两小时。"
    ),
    Exercise(
        id = "u28_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bali adalah salah satu pulau terindah yang pernah saya kunjungi.",
        targetHanzi = "巴厘岛 是我 去过 最美的 海岛 之一",
        targetPinyin = "Bālídǎo shìwǒ qùguò zuìměide hǎidǎo zhīyī",
        wordChips = listOf("是我:shìwǒ", "海岛:hǎidǎo", "去过:qùguò", "巴厘岛:Bālídǎo", "最美的:zuìměide", "之一:zhīyī"),
        correctAnswer = "巴厘岛,是我,去过,最美的,海岛,之一",
        audioToSpeak = "巴厘岛是我去过最美的海岛之一。"
    )
)
