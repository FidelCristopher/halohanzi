package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 22 - Stage 1: Bus Kota & MRT
 * Kosakata: 公交车 (gōngjiāochē), 地铁 (dìtiě)
 */

val bab22Stage1Part1Exercises = listOf(
    Exercise(
        id = "u22_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我坐公交车去学校",
        targetPinyin = "Wǒ zuò gōngjiāochē qù xuéxiào",
        targetTranslation = "Saya naik bus kota pergi ke sekolah.",
        dialogueSpeakerText = "坐地铁从不堵车",
        dialogueSpeakerPinyin = "Zuò dìtiě cóngbù dǔchē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "公交车:gōngjiāochē", "去:qù", "坐:zuò", "学校:xuéxiào"),
        correctAnswer = "我,坐,公交车,去,学校",
        audioToSpeak = "我坐公交车去学校。"
    ),
    Exercise(
        id = "u22_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坐地铁从不堵车",
        targetPinyin = "Zuò dìtiě cóngbù dǔchē",
        targetTranslation = "Naik MRT tidak pernah macet.",
        dialogueSpeakerText = "我坐公交车去学校",
        dialogueSpeakerPinyin = "Wǒ zuò gōngjiāochē qù xuéxiào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("堵车:dǔchē", "从不:cóngbù", "坐:Zuò", "地铁:dìtiě"),
        correctAnswer = "坐,地铁,从不,堵车",
        audioToSpeak = "坐地铁从不堵车。"
    ),
    Exercise(
        id = "u22_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我坐公交车去学校",
        targetPinyin = "Wǒ zuò gōngjiāochē qù xuéxiào",
        targetTranslation = "Saya naik bus kota pergi ke sekolah.",
        sentenceWithBlank = "____ 坐 公交车 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "学校:xuéxiào", "公交车:gōngjiāochē", "去:qù"),
        correctAnswer = "我,学校",
        audioToSpeak = "我坐公交车去学校。"
    ),
    Exercise(
        id = "u22_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坐地铁从不堵车",
        targetPinyin = "Zuò dìtiě cóngbù dǔchē",
        targetTranslation = "Naik MRT tidak pernah macet.",
        sentenceWithBlank = "____ 地铁 从不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坐:Zuò", "堵车:dǔchē", "从不:cóngbù", "地铁:dìtiě"),
        correctAnswer = "坐,堵车",
        audioToSpeak = "坐地铁从不堵车。"
    ),
    Exercise(
        id = "u22_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s1_p1_p1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u22_s1_p1_p1_1", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s1_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u22_s1_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u22_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s1_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u22_s1_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u22_s1_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u22_s1_p1_p2_1", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u22_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车站",
        targetPinyin = "chēzhàn",
        targetTranslation = "halte / stasiun",
        correctAnswer = "halte / stasiun",
        audioToSpeak = "车站",
        pictureOptions = listOf(
            PictureOption("u22_s1_p1_q3_pc1_opt2", "halte / stasiun", "", R.drawable.art_trans_train_station, true),
            PictureOption("u22_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u22_s1_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u22_s1_p1_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u22_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        targetTranslation = "stasiun / pemberhentian / berdiri",
        correctAnswer = "stasiun / pemberhentian / berdiri",
        audioToSpeak = "站",
        pictureOptions = listOf(
            PictureOption("u22_s1_p1_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u22_s1_p1_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u22_s1_p1_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u22_s1_p1_q3_pc2_opt2", "stasiun / pemberhentian / berdiri", "", R.drawable.art_trans_train_station, true)
        )
    ),
    Exercise(
        id = "u22_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s1_p1_q3_1", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s1_p1_q3_2", "地铁", "dìtiě", "kereta bawah tanah / MRT"),
            MatchPairItem("u22_s1_p1_q3_3", "车站", "chēzhàn", "halte / stasiun"),
            MatchPairItem("u22_s1_p1_q3_4", "站", "zhàn", "stasiun / pemberhentian / berdiri")
        )
    ),
    Exercise(
        id = "u22_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bus kota",
        sentenceWithBlank = "公交车 (________)",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        correctAnswer = "gongjiaoche",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "c", "h", "e", "u", "b", "d"),
        audioToSpeak = "公交车"
    ),
    Exercise(
        id = "u22_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta bawah tanah / MRT",
        sentenceWithBlank = "地铁 (________)",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        correctAnswer = "ditie",
        keyboardKeys = listOf("d", "i", "t", "e", "a", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "地铁"
    ),
    Exercise(
        id = "u22_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 坐 公交车 去 学校",
        targetPinyin = "Wǒ zuò gōngjiāochē qù xuéxiào",
        targetTranslation = "Saya naik bus kota pergi ke sekolah.",
        options = listOf(
            "Saya naik bus kota pergi ke sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya naik bus kota pergi ke sekolah.",
        audioToSpeak = "我坐公交车去学校。"
    ),
    Exercise(
        id = "u22_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 地铁 从不 堵车",
        targetPinyin = "Zuò dìtiě cóngbù dǔchē",
        targetTranslation = "Naik MRT tidak pernah macet.",
        options = listOf(
            "Naik MRT tidak pernah macet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik MRT tidak pernah macet.",
        audioToSpeak = "坐地铁从不堵车。"
    ),
    Exercise(
        id = "u22_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 坐 公交车 去 学校",
        targetPinyin = "Wǒ zuò gōngjiāochē qù xuéxiào",
        targetTranslation = "Saya naik bus kota pergi ke sekolah.",
        sentenceWithBlank = "Saya naik ________ pergi ke sekolah.",
        options = listOf("stasiun", "halte", "bus kota", "kereta bawah tanah"),
        correctAnswer = "bus kota",
        audioToSpeak = "我坐公交车去学校。"
    ),
    Exercise(
        id = "u22_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya naik bus kota pergi ke sekolah.",
        targetHanzi = "我 坐 公交车 去 学校",
        targetPinyin = "Wǒ zuò gōngjiāochē qù xuéxiào",
        wordChips = listOf("我:Wǒ", "公交车:gōngjiāochē", "去:qù", "坐:zuò", "学校:xuéxiào"),
        correctAnswer = "我,坐,公交车,去,学校",
        illustrationRes = 0,
        audioToSpeak = "我坐公交车去学校。"
    ),
    Exercise(
        id = "u22_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Naik MRT tidak pernah macet.",
        targetHanzi = "坐 地铁 从不 堵车",
        targetPinyin = "Zuò dìtiě cóngbù dǔchē",
        wordChips = listOf("堵车:dǔchē", "从不:cóngbù", "坐:Zuò", "地铁:dìtiě"),
        correctAnswer = "坐,地铁,从不,堵车",
        audioToSpeak = "坐地铁从不堵车。"
    )
)

val bab22Stage1Part2Exercises = listOf(
    Exercise(
        id = "u22_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s1_p2_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u22_s1_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u22_s1_p2_p1_1", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s1_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u22_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s1_p2_p2_1", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s1_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u22_s1_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u22_s1_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u22_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车站",
        targetPinyin = "chēzhàn",
        targetTranslation = "halte / stasiun",
        correctAnswer = "halte / stasiun",
        audioToSpeak = "车站",
        pictureOptions = listOf(
            PictureOption("u22_s1_p2_q3_pc1_opt2", "halte / stasiun", "", R.drawable.art_trans_train_station, true),
            PictureOption("u22_s1_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u22_s1_p2_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u22_s1_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u22_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        targetTranslation = "stasiun / pemberhentian / berdiri",
        correctAnswer = "stasiun / pemberhentian / berdiri",
        audioToSpeak = "站",
        pictureOptions = listOf(
            PictureOption("u22_s1_p2_q3_pc2_opt2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u22_s1_p2_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u22_s1_p2_q3_pc2_opt3", "stasiun / pemberhentian / berdiri", "", R.drawable.art_trans_train_station, true),
            PictureOption("u22_s1_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u22_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s1_p2_q3_1", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s1_p2_q3_2", "地铁", "dìtiě", "kereta bawah tanah / MRT"),
            MatchPairItem("u22_s1_p2_q3_3", "车站", "chēzhàn", "halte / stasiun"),
            MatchPairItem("u22_s1_p2_q3_4", "站", "zhàn", "stasiun / pemberhentian / berdiri")
        )
    ),
    Exercise(
        id = "u22_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bus kota",
        sentenceWithBlank = "公交车 (________)",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        correctAnswer = "gongjiaoche",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "c", "h", "e", "u", "b", "d"),
        audioToSpeak = "公交车"
    ),
    Exercise(
        id = "u22_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta bawah tanah / MRT",
        sentenceWithBlank = "地铁 (________)",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        correctAnswer = "ditie",
        keyboardKeys = listOf("d", "i", "t", "e", "a", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "地铁"
    ),
    Exercise(
        id = "u22_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这路 公交车 每天 早上 六点 首班车",
        targetPinyin = "Zhèlù gōngjiāochē měitiān zǎoshang liùdiǎn shǒubānchē",
        targetTranslation = "Bus jalur ini berangkat pertama setiap pukul enam pagi.",
        options = listOf(
            "Bus jalur ini berangkat pertama setiap pukul enam pagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bus jalur ini berangkat pertama setiap pukul enam pagi.",
        audioToSpeak = "这路公交车每天早上六点首班车。"
    ),
    Exercise(
        id = "u22_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上班 高峰期 坐地铁 比开车 快多 了",
        targetPinyin = "Shàngbān gāofēngqī zuòdìtiě bǐkāichē kuàiduō le",
        targetTranslation = "Saat jam sibuk naik MRT jauh lebih cepat daripada menyetir.",
        options = listOf(
            "Saat jam sibuk naik MRT jauh lebih cepat daripada menyetir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat jam sibuk naik MRT jauh lebih cepat daripada menyetir.",
        audioToSpeak = "上班高峰期坐地铁比开车快多了。"
    ),
    Exercise(
        id = "u22_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这路 公交车 每天 早上 六点 首班车",
        targetPinyin = "Zhèlù gōngjiāochē měitiān zǎoshang liùdiǎn shǒubānchē",
        targetTranslation = "Bus jalur ini berangkat pertama setiap pukul enam pagi.",
        sentenceWithBlank = "Arti dari 「公交车」 adalah ________.",
        options = listOf("stasiun", "kereta bawah tanah", "bus kota", "halte"),
        correctAnswer = "bus kota",
        audioToSpeak = "这路公交车每天早上六点首班车。"
    ),
    Exercise(
        id = "u22_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bus jalur ini berangkat pertama setiap pukul enam pagi.",
        targetHanzi = "这路 公交车 每天 早上 六点 首班车",
        targetPinyin = "Zhèlù gōngjiāochē měitiān zǎoshang liùdiǎn shǒubānchē",
        wordChips = listOf("公交车:gōngjiāochē", "六点:liùdiǎn", "早上:zǎoshang", "每天:měitiān", "这路:Zhèlù", "首班车:shǒubānchē"),
        correctAnswer = "这路,公交车,每天,早上,六点,首班车",
        illustrationRes = 0,
        audioToSpeak = "这路公交车每天早上六点首班车。"
    ),
    Exercise(
        id = "u22_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat jam sibuk naik MRT jauh lebih cepat daripada menyetir.",
        targetHanzi = "上班 高峰期 坐地铁 比开车 快多 了",
        targetPinyin = "Shàngbān gāofēngqī zuòdìtiě bǐkāichē kuàiduō le",
        wordChips = listOf("了:le", "快多:kuàiduō", "比开车:bǐkāichē", "高峰期:gāofēngqī", "上班:Shàngbān", "坐地铁:zuòdìtiě"),
        correctAnswer = "上班,高峰期,坐地铁,比开车,快多,了",
        audioToSpeak = "上班高峰期坐地铁比开车快多了。"
    )
)
