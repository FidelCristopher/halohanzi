package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 1: Kendaraan & Naik
 * Kosakata: 车 (chē), 坐 (zuò)
 */

val bab10Stage1Part1Exercises = listOf(
    Exercise(
        id = "u10_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "路上车很多",
        targetPinyin = "Lùshàng chē hěn duō",
        targetTranslation = "Di jalan kendaraan sangat banyak.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("车:chē", "多:duō", "很:hěn", "路上:Lùshàng"),
        correctAnswer = "路上,车,很,多",
        audioToSpeak = "路上车很多。"
    ),
    Exercise(
        id = "u10_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我坐公交车上班",
        targetPinyin = "Wǒ zuò gōngjiāochē shàngbān",
        targetTranslation = "Saya naik bus pergi kerja.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("上班:shàngbān", "我:Wǒ", "坐:zuò", "公交车:gōngjiāochē"),
        correctAnswer = "我,坐,公交车,上班",
        audioToSpeak = "我坐公交车上班。"
    ),
    Exercise(
        id = "u10_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "路上车很多",
        targetPinyin = "Lùshàng chē hěn duō",
        targetTranslation = "Di jalan kendaraan sangat banyak.",
        sentenceWithBlank = "____ 车 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("路上:Lùshàng", "多:duō", "车:chē", "很:hěn"),
        correctAnswer = "路上,多",
        audioToSpeak = "路上车很多。"
    ),
    Exercise(
        id = "u10_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我坐公交车上班",
        targetPinyin = "Wǒ zuò gōngjiāochē shàngbān",
        targetTranslation = "Saya naik bus pergi kerja.",
        sentenceWithBlank = "____ 坐 公交车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "上班:shàngbān", "坐:zuò", "公交车:gōngjiāochē"),
        correctAnswer = "我,上班",
        audioToSpeak = "我坐公交车上班。"
    ),
    Exercise(
        id = "u10_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s1_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u10_s1_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u10_s1_p1_p1_1", "kendaraan / mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u10_s1_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u10_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s1_p1_p2_1", "naik / duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u10_s1_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u10_s1_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u10_s1_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u10_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出租车",
        targetPinyin = "chūzūchē",
        targetTranslation = "taksi",
        correctAnswer = "taksi",
        audioToSpeak = "出租车",
        pictureOptions = listOf(
            PictureOption("u10_s1_p1_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u10_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u10_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u10_s1_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, true)
        )
    ),
    Exercise(
        id = "u10_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开",
        targetPinyin = "kāi",
        targetTranslation = "menyetir / membuka",
        correctAnswer = "menyetir / membuka",
        audioToSpeak = "开",
        pictureOptions = listOf(
            PictureOption("u10_s1_p1_q3_pc2_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u10_s1_p1_q3_pc2_opt3", "menyetir / membuka", "", R.drawable.art_gram_future, true),
            PictureOption("u10_s1_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u10_s1_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u10_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s1_p1_q3_1", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s1_p1_q3_2", "坐", "zuò", "naik / duduk"),
            MatchPairItem("u10_s1_p1_q3_3", "出租车", "chūzūchē", "taksi"),
            MatchPairItem("u10_s1_p1_q3_4", "开", "kāi", "menyetir / membuka")
        )
    ),
    Exercise(
        id = "u10_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kendaraan / mobil",
        sentenceWithBlank = "车 (________)",
        targetHanzi = "车",
        targetPinyin = "chē",
        correctAnswer = "che",
        keyboardKeys = listOf("c", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "车"
    ),
    Exercise(
        id = "u10_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik / duduk",
        sentenceWithBlank = "坐 (________)",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "坐"
    ),
    Exercise(
        id = "u10_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路上 车 很 多",
        targetPinyin = "Lùshàng chē hěn duō",
        targetTranslation = "Di jalan kendaraan sangat banyak.",
        options = listOf(
            "Di jalan kendaraan sangat banyak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di jalan kendaraan sangat banyak.",
        audioToSpeak = "路上车很多。"
    ),
    Exercise(
        id = "u10_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 坐 公交车 上班",
        targetPinyin = "Wǒ zuò gōngjiāochē shàngbān",
        targetTranslation = "Saya naik bus pergi kerja.",
        options = listOf(
            "Saya naik bus pergi kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya naik bus pergi kerja.",
        audioToSpeak = "我坐公交车上班。"
    ),
    Exercise(
        id = "u10_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "路上 车 很 多",
        targetPinyin = "Lùshàng chē hěn duō",
        targetTranslation = "Di jalan kendaraan sangat banyak.",
        sentenceWithBlank = "Di jalan ________ sangat banyak.",
        options = listOf("menyetir", "naik", "kendaraan", "taksi"),
        correctAnswer = "kendaraan",
        audioToSpeak = "路上车很多。"
    ),
    Exercise(
        id = "u10_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di jalan kendaraan sangat banyak.",
        targetHanzi = "路上 车 很 多",
        targetPinyin = "Lùshàng chē hěn duō",
        wordChips = listOf("车:chē", "多:duō", "很:hěn", "路上:Lùshàng"),
        correctAnswer = "路上,车,很,多",
        illustrationRes = 0,
        audioToSpeak = "路上车很多。"
    ),
    Exercise(
        id = "u10_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya naik bus pergi kerja.",
        targetHanzi = "我 坐 公交车 上班",
        targetPinyin = "Wǒ zuò gōngjiāochē shàngbān",
        wordChips = listOf("上班:shàngbān", "我:Wǒ", "坐:zuò", "公交车:gōngjiāochē"),
        correctAnswer = "我,坐,公交车,上班",
        audioToSpeak = "我坐公交车上班。"
    )
)

val bab10Stage1Part2Exercises = listOf(
    Exercise(
        id = "u10_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s1_p2_p1_1", "kendaraan / mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u10_s1_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u10_s1_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u10_s1_p2_p1_2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u10_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s1_p2_p2_1", "naik / duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u10_s1_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u10_s1_p2_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u10_s1_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u10_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出租车",
        targetPinyin = "chūzūchē",
        targetTranslation = "taksi",
        correctAnswer = "taksi",
        audioToSpeak = "出租车",
        pictureOptions = listOf(
            PictureOption("u10_s1_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u10_s1_p2_q3_pc1_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u10_s1_p2_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, true),
            PictureOption("u10_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u10_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开",
        targetPinyin = "kāi",
        targetTranslation = "menyetir / membuka",
        correctAnswer = "menyetir / membuka",
        audioToSpeak = "开",
        pictureOptions = listOf(
            PictureOption("u10_s1_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u10_s1_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u10_s1_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u10_s1_p2_q3_pc2_opt3", "menyetir / membuka", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u10_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s1_p2_q3_1", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s1_p2_q3_2", "坐", "zuò", "naik / duduk"),
            MatchPairItem("u10_s1_p2_q3_3", "出租车", "chūzūchē", "taksi"),
            MatchPairItem("u10_s1_p2_q3_4", "开", "kāi", "menyetir / membuka")
        )
    ),
    Exercise(
        id = "u10_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kendaraan / mobil",
        sentenceWithBlank = "车 (________)",
        targetHanzi = "车",
        targetPinyin = "chē",
        correctAnswer = "che",
        keyboardKeys = listOf("c", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "车"
    ),
    Exercise(
        id = "u10_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik / duduk",
        sentenceWithBlank = "坐 (________)",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "坐"
    ),
    Exercise(
        id = "u10_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早高峰 路上 的 车 有点儿 堵",
        targetPinyin = "Zǎogāofēng lùshàng de chē yǒudiǎnr dǔ",
        targetTranslation = "Jam sibuk pagi kendaraan di jalan agak macet.",
        options = listOf(
            "Jam sibuk pagi kendaraan di jalan agak macet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jam sibuk pagi kendaraan di jalan agak macet.",
        audioToSpeak = "早高峰路上的车有点儿堵。"
    ),
    Exercise(
        id = "u10_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 坐 地铁 去 市中心 吧",
        targetPinyin = "Wǒmen zuò dìtiě qù shìzhōngxīn ba",
        targetTranslation = "Kita naik MRT pergi ke pusat kota yuk.",
        options = listOf(
            "Kita naik MRT pergi ke pusat kota yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita naik MRT pergi ke pusat kota yuk.",
        audioToSpeak = "我们坐地铁去市中心吧。"
    ),
    Exercise(
        id = "u10_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早高峰 路上 的 车 有点儿 堵",
        targetPinyin = "Zǎogāofēng lùshàng de chē yǒudiǎnr dǔ",
        targetTranslation = "Jam sibuk pagi kendaraan di jalan agak macet.",
        sentenceWithBlank = "Jam sibuk pagi ________ di jalan agak macet.",
        options = listOf("kendaraan", "naik", "menyetir", "taksi"),
        correctAnswer = "kendaraan",
        audioToSpeak = "早高峰路上的车有点儿堵。"
    ),
    Exercise(
        id = "u10_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jam sibuk pagi kendaraan di jalan agak macet.",
        targetHanzi = "早高峰 路上 的 车 有点儿 堵",
        targetPinyin = "Zǎogāofēng lùshàng de chē yǒudiǎnr dǔ",
        wordChips = listOf("车:chē", "的:de", "早高峰:Zǎogāofēng", "堵:dǔ", "路上:lùshàng", "有点儿:yǒudiǎnr"),
        correctAnswer = "早高峰,路上,的,车,有点儿,堵",
        illustrationRes = 0,
        audioToSpeak = "早高峰路上的车有点儿堵。"
    ),
    Exercise(
        id = "u10_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kita naik MRT pergi ke pusat kota yuk.",
        targetHanzi = "我们 坐 地铁 去 市中心 吧",
        targetPinyin = "Wǒmen zuò dìtiě qù shìzhōngxīn ba",
        wordChips = listOf("市中心:shìzhōngxīn", "吧:ba", "地铁:dìtiě", "我们:Wǒmen", "去:qù", "坐:zuò"),
        correctAnswer = "我们,坐,地铁,去,市中心,吧",
        audioToSpeak = "我们坐地铁去市中心吧。"
    )
)
