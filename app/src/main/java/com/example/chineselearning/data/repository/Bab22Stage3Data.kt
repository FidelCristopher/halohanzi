package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 22 - Stage 3: Naik Taksi & Berjalan
 * Kosakata: 打车 (dǎchē), 走 (zǒu)
 */

val bab22Stage3Part1Exercises = listOf(
    Exercise(
        id = "u22_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打车",
        targetPinyin = "dǎchē",
        targetTranslation = "naik taksi / pesan ojek mobil",
        correctAnswer = "naik taksi / pesan ojek mobil",
        audioToSpeak = "打车",
        pictureOptions = listOf(
            PictureOption("u22_s3_p1_p1_1", "naik taksi / pesan ojek mobil", "", R.drawable.art_digi_internet, true),
            PictureOption("u22_s3_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u22_s3_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u22_s3_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u22_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "走",
        targetPinyin = "zǒu",
        targetTranslation = "berjalan / pergi",
        correctAnswer = "berjalan / pergi",
        audioToSpeak = "走",
        pictureOptions = listOf(
            PictureOption("u22_s3_p1_p2_1", "berjalan / pergi", "", R.drawable.art_sport_running, true),
            PictureOption("u22_s3_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u22_s3_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u22_s3_p1_p2_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u22_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s3_p1_q3_pc1_opt1", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s3_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u22_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u22_s3_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u22_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s3_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u22_s3_p1_q3_pc2_opt2", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s3_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u22_s3_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u22_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s3_p1_q3_1", "打车", "dǎchē", "naik taksi / pesan ojek mobil"),
            MatchPairItem("u22_s3_p1_q3_2", "走", "zǒu", "berjalan / pergi"),
            MatchPairItem("u22_s3_p1_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s3_p1_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik taksi / pesan ojek mobil",
        sentenceWithBlank = "打车 (________)",
        targetHanzi = "打车",
        targetPinyin = "dǎchē",
        correctAnswer = "dache",
        keyboardKeys = listOf("d", "a", "c", "h", "e", "i", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "打车"
    ),
    Exercise(
        id = "u22_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjalan / pergi",
        sentenceWithBlank = "走 (________)",
        targetHanzi = "走",
        targetPinyin = "zǒu",
        correctAnswer = "zou",
        keyboardKeys = listOf("z", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "走"
    ),
    Exercise(
        id = "u22_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "行李 多 咱们 打车 吧",
        targetPinyin = "Xíngli duō zánmen dǎchē ba",
        targetTranslation = "Barang bawaan banyak, kita naik taksi saja ya.",
        options = listOf(
            "Barang bawaan banyak, kita naik taksi saja ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barang bawaan banyak, kita naik taksi saja ya.",
        audioToSpeak = "行李多咱们打车吧。"
    ),
    Exercise(
        id = "u22_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沿着 这 条 路 走",
        targetPinyin = "Yánzhe zhè tiáo lù zǒu",
        targetTranslation = "Jalan terus menyusuri jalan ini.",
        options = listOf(
            "Jalan terus menyusuri jalan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan terus menyusuri jalan ini.",
        audioToSpeak = "沿着这条路走。"
    ),
    Exercise(
        id = "u22_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "行李 多 咱们 打车 吧",
        targetPinyin = "Xíngli duō zánmen dǎchē ba",
        targetTranslation = "Barang bawaan banyak, kita naik taksi saja ya.",
        sentenceWithBlank = "Barang bawaan banyak, kita naik taksi saja ya. (arti 打车 = ________)",
        options = listOf("bus kota", "kereta bawah tanah", "halte", "naik taksi"),
        correctAnswer = "naik taksi",
        audioToSpeak = "行李多咱们打车吧。"
    ),
    Exercise(
        id = "u22_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barang bawaan banyak, kita naik taksi saja ya.",
        targetHanzi = "行李 多 咱们 打车 吧",
        targetPinyin = "Xíngli duō zánmen dǎchē ba",
        wordChips = listOf("吧:ba", "行李:Xíngli", "多:duō", "打车:dǎchē", "咱们:zánmen"),
        correctAnswer = "行李,多,咱们,打车,吧",
        illustrationRes = 0,
        audioToSpeak = "行李多咱们打车吧。"
    ),
    Exercise(
        id = "u22_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jalan terus menyusuri jalan ini.",
        targetHanzi = "沿着 这 条 路 走",
        targetPinyin = "Yánzhe zhè tiáo lù zǒu",
        wordChips = listOf("走:zǒu", "这:zhè", "沿着:Yánzhe", "条:tiáo", "路:lù"),
        correctAnswer = "沿着,这,条,路,走",
        audioToSpeak = "沿着这条路走。"
    )
)

val bab22Stage3Part2Exercises = listOf(
    Exercise(
        id = "u22_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打车",
        targetPinyin = "dǎchē",
        targetTranslation = "naik taksi / pesan ojek mobil",
        correctAnswer = "naik taksi / pesan ojek mobil",
        audioToSpeak = "打车",
        pictureOptions = listOf(
            PictureOption("u22_s3_p2_p1_1", "naik taksi / pesan ojek mobil", "", R.drawable.art_digi_internet, true),
            PictureOption("u22_s3_p2_p1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u22_s3_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u22_s3_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u22_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "走",
        targetPinyin = "zǒu",
        targetTranslation = "berjalan / pergi",
        correctAnswer = "berjalan / pergi",
        audioToSpeak = "走",
        pictureOptions = listOf(
            PictureOption("u22_s3_p2_p2_1", "berjalan / pergi", "", R.drawable.art_sport_running, true),
            PictureOption("u22_s3_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u22_s3_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u22_s3_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u22_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u22_s3_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u22_s3_p2_q3_pc1_opt3", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s3_p2_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u22_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s3_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u22_s3_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u22_s3_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u22_s3_p2_q3_pc2_opt4", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u22_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s3_p2_q3_1", "打车", "dǎchē", "naik taksi / pesan ojek mobil"),
            MatchPairItem("u22_s3_p2_q3_2", "走", "zǒu", "berjalan / pergi"),
            MatchPairItem("u22_s3_p2_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s3_p2_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik taksi / pesan ojek mobil",
        sentenceWithBlank = "打车 (________)",
        targetHanzi = "打车",
        targetPinyin = "dǎchē",
        correctAnswer = "dache",
        keyboardKeys = listOf("d", "a", "c", "h", "e", "i", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "打车"
    ),
    Exercise(
        id = "u22_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjalan / pergi",
        sentenceWithBlank = "走 (________)",
        targetHanzi = "走",
        targetPinyin = "zǒu",
        correctAnswer = "zou",
        keyboardKeys = listOf("z", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "走"
    ),
    Exercise(
        id = "u22_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用手机 软件 打车去 机场 很 方便",
        targetPinyin = "Yòngshǒujī ruǎnjiàn dǎchēqù jīchǎng hěn fāngbiàn",
        targetTranslation = "Pesan taksi lewat aplikasi ponsel ke bandara sangat praktis.",
        options = listOf(
            "Pesan taksi lewat aplikasi ponsel ke bandara sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesan taksi lewat aplikasi ponsel ke bandara sangat praktis.",
        audioToSpeak = "用手机软件打车去机场很方便。"
    ),
    Exercise(
        id = "u22_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭后 出去 走一 走对 消化 很好",
        targetPinyin = "Fànhòu chūqù zǒuyì zǒuduì xiāohuà hěnhǎo",
        targetTranslation = "Setelah makan keluar jalan-jalan baik untuk pencernaan.",
        options = listOf(
            "Setelah makan keluar jalan-jalan baik untuk pencernaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah makan keluar jalan-jalan baik untuk pencernaan.",
        audioToSpeak = "饭后出去走一走对消化很好。"
    ),
    Exercise(
        id = "u22_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "用手机 软件 打车去 机场 很 方便",
        targetPinyin = "Yòngshǒujī ruǎnjiàn dǎchēqù jīchǎng hěn fāngbiàn",
        targetTranslation = "Pesan taksi lewat aplikasi ponsel ke bandara sangat praktis.",
        sentenceWithBlank = "Pesan taksi lewat aplikasi ponsel ke bandara sangat praktis. (arti 打车 = ________)",
        options = listOf("kereta bawah tanah", "halte", "naik taksi", "bus kota"),
        correctAnswer = "naik taksi",
        audioToSpeak = "用手机软件打车去机场很方便。"
    ),
    Exercise(
        id = "u22_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesan taksi lewat aplikasi ponsel ke bandara sangat praktis.",
        targetHanzi = "用手机 软件 打车去 机场 很 方便",
        targetPinyin = "Yòngshǒujī ruǎnjiàn dǎchēqù jīchǎng hěn fāngbiàn",
        wordChips = listOf("很:hěn", "用手机:Yòngshǒujī", "软件:ruǎnjiàn", "机场:jīchǎng", "方便:fāngbiàn", "打车去:dǎchēqù"),
        correctAnswer = "用手机,软件,打车去,机场,很,方便",
        illustrationRes = 0,
        audioToSpeak = "用手机软件打车去机场很方便。"
    ),
    Exercise(
        id = "u22_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah makan keluar jalan-jalan baik untuk pencernaan.",
        targetHanzi = "饭后 出去 走一 走对 消化 很好",
        targetPinyin = "Fànhòu chūqù zǒuyì zǒuduì xiāohuà hěnhǎo",
        wordChips = listOf("消化:xiāohuà", "走对:zǒuduì", "出去:chūqù", "走一:zǒuyì", "很好:hěnhǎo", "饭后:Fànhòu"),
        correctAnswer = "饭后,出去,走一,走对,消化,很好",
        audioToSpeak = "饭后出去走一走对消化很好。"
    )
)
