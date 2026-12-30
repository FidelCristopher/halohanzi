package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 5: Menunjuk, Memimpin & Arahan
 * Kosakata: 指定 (zhǐdìng), 指挥 (zhǐhuī), 指示 (zhǐshì)
 */

val bab236Stage5Part1Exercises = listOf(
    Exercise(
        id = "u236_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把快递送到指定的地点",
        targetPinyin = "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn",
        targetTranslation = "Mohon antar paket ke lokasi yang telah ditentukan.",
        dialogueSpeakerText = "交警正在路口忙着指挥交通",
        dialogueSpeakerPinyin = "Jiāojǐng zhèngzài lùkǒu mángzhe zhǐhuī jiāotōng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("把:bǎ", "指定:zhǐdìng", "快递:kuàidì", "送到:sòngdào", "地点:dìdiǎn", "请:Qǐng", "的:de"),
        correctAnswer = "请,把,快递,送到,指定,的,地点",
        audioToSpeak = "请把快递送到指定的地点。"
    ),
    Exercise(
        id = "u236_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "交警正在路口忙着指挥交通",
        targetPinyin = "Jiāojǐng zhèngzài lùkǒu mángzhe zhǐhuī jiāotōng",
        targetTranslation = "Polisi lalu lintas sedang sibuk mengatur lalu lintas di persimpangan.",
        dialogueSpeakerText = "请把快递送到指定的地点",
        dialogueSpeakerPinyin = "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("指挥:zhǐhuī", "正在:zhèngzài", "交通:jiāotōng", "忙着:mángzhe", "交警:Jiāojǐng", "路口:lùkǒu"),
        correctAnswer = "交警,正在,路口,忙着,指挥,交通",
        audioToSpeak = "交警正在路口忙着指挥交通。"
    ),
    Exercise(
        id = "u236_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把快递送到指定的地点",
        targetPinyin = "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn",
        targetTranslation = "Mohon antar paket ke lokasi yang telah ditentukan.",
        sentenceWithBlank = "____ 把 快递 送到 指定 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "地点:dìdiǎn", "把:bǎ", "指定:zhǐdìng"),
        correctAnswer = "请,地点",
        audioToSpeak = "请把快递送到指定的地点。"
    ),
    Exercise(
        id = "u236_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "交警正在路口忙着指挥交通",
        targetPinyin = "Jiāojǐng zhèngzài lùkǒu mángzhe zhǐhuī jiāotōng",
        targetTranslation = "Polisi lalu lintas sedang sibuk mengatur lalu lintas di persimpangan.",
        sentenceWithBlank = "____ 正在 路口 忙着 指挥 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("交警:Jiāojǐng", "交通:jiāotōng", "指挥:zhǐhuī", "正在:zhèngzài"),
        correctAnswer = "交警,交通",
        audioToSpeak = "交警正在路口忙着指挥交通。"
    ),
    Exercise(
        id = "u236_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指定",
        targetPinyin = "zhǐdìng",
        targetTranslation = "menentukan / menunjuk",
        correctAnswer = "menentukan / menunjuk",
        audioToSpeak = "指定",
        pictureOptions = listOf(
            PictureOption("u236_s5_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u236_s5_p1_p1_1", "menentukan / menunjuk", "", R.drawable.art_food_restaurant, true),
            PictureOption("u236_s5_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u236_s5_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u236_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指挥",
        targetPinyin = "zhǐhuī",
        targetTranslation = "mengarahkan / memimpin",
        correctAnswer = "mengarahkan / memimpin",
        audioToSpeak = "指挥",
        pictureOptions = listOf(
            PictureOption("u236_s5_p1_p2_1", "mengarahkan / memimpin", "", R.drawable.art_food_noodles, true),
            PictureOption("u236_s5_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u236_s5_p1_p2_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s5_p1_p2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u236_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s5_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u236_s5_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u236_s5_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u236_s5_p1_q3_pc1_opt2", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u236_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s5_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u236_s5_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u236_s5_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u236_s5_p1_q3_pc2_opt2", "suasana / adegan", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u236_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s5_p1_q3_1", "指定", "zhǐdìng", "menentukan / menunjuk"),
            MatchPairItem("u236_s5_p1_q3_2", "指挥", "zhǐhuī", "mengarahkan / memimpin"),
            MatchPairItem("u236_s5_p1_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s5_p1_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menentukan / menunjuk",
        sentenceWithBlank = "指定 (________)",
        targetHanzi = "指定",
        targetPinyin = "zhǐdìng",
        correctAnswer = "zhiding",
        keyboardKeys = listOf("z", "h", "i", "d", "n", "g", "a", "e", "o", "u", "b", "j"),
        audioToSpeak = "指定"
    ),
    Exercise(
        id = "u236_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengarahkan / memimpin",
        sentenceWithBlank = "指挥 (________)",
        targetHanzi = "指挥",
        targetPinyin = "zhǐhuī",
        correctAnswer = "zhihui",
        keyboardKeys = listOf("z", "h", "i", "u", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "指挥"
    ),
    Exercise(
        id = "u236_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 快递 送到 指定 的 地点",
        targetPinyin = "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn",
        targetTranslation = "Mohon antar paket ke lokasi yang telah ditentukan.",
        options = listOf(
            "Mohon antar paket ke lokasi yang telah ditentukan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon antar paket ke lokasi yang telah ditentukan.",
        audioToSpeak = "请把快递送到指定的地点。"
    ),
    Exercise(
        id = "u236_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "交警 正在 路口 忙着 指挥 交通",
        targetPinyin = "Jiāojǐng zhèngzài lùkǒu mángzhe zhǐhuī jiāotōng",
        targetTranslation = "Polisi lalu lintas sedang sibuk mengatur lalu lintas di persimpangan.",
        options = listOf(
            "Polisi lalu lintas sedang sibuk mengatur lalu lintas di persimpangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Polisi lalu lintas sedang sibuk mengatur lalu lintas di persimpangan.",
        audioToSpeak = "交警正在路口忙着指挥交通。"
    ),
    Exercise(
        id = "u236_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 把 快递 送到 指定 的 地点",
        targetPinyin = "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn",
        targetTranslation = "Mohon antar paket ke lokasi yang telah ditentukan.",
        sentenceWithBlank = "Arti dari 「指定」 adalah ________.",
        options = listOf("menikmati pemandangan", "menentukan", "suasana", "jumlah sesi"),
        correctAnswer = "menentukan",
        audioToSpeak = "请把快递送到指定的地点。"
    ),
    Exercise(
        id = "u236_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon antar paket ke lokasi yang telah ditentukan.",
        targetHanzi = "请 把 快递 送到 指定 的 地点",
        targetPinyin = "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn",
        wordChips = listOf("把:bǎ", "指定:zhǐdìng", "快递:kuàidì", "送到:sòngdào", "地点:dìdiǎn", "请:Qǐng", "的:de"),
        correctAnswer = "请,把,快递,送到,指定,的,地点",
        illustrationRes = 0,
        audioToSpeak = "请把快递送到指定的地点。"
    ),
    Exercise(
        id = "u236_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Polisi lalu lintas sedang sibuk mengatur lalu lintas di persimpangan.",
        targetHanzi = "交警 正在 路口 忙着 指挥 交通",
        targetPinyin = "Jiāojǐng zhèngzài lùkǒu mángzhe zhǐhuī jiāotōng",
        wordChips = listOf("指挥:zhǐhuī", "正在:zhèngzài", "交通:jiāotōng", "忙着:mángzhe", "交警:Jiāojǐng", "路口:lùkǒu"),
        correctAnswer = "交警,正在,路口,忙着,指挥,交通",
        audioToSpeak = "交警正在路口忙着指挥交通。"
    )
)

val bab236Stage5Part2Exercises = listOf(
    Exercise(
        id = "u236_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指挥",
        targetPinyin = "zhǐhuī",
        targetTranslation = "mengarahkan / memimpin",
        correctAnswer = "mengarahkan / memimpin",
        audioToSpeak = "指挥",
        pictureOptions = listOf(
            PictureOption("u236_s5_p2_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u236_s5_p2_p1_1", "mengarahkan / memimpin", "", R.drawable.art_food_noodles, true),
            PictureOption("u236_s5_p2_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s5_p2_p1_2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u236_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指示",
        targetPinyin = "zhǐshì",
        targetTranslation = "petunjuk / instruksi",
        correctAnswer = "petunjuk / instruksi",
        audioToSpeak = "指示",
        pictureOptions = listOf(
            PictureOption("u236_s5_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u236_s5_p2_p2_1", "petunjuk / instruksi", "", R.drawable.art_search_magnifier, true),
            PictureOption("u236_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u236_s5_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u236_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s5_p2_q3_pc1_opt3", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s5_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u236_s5_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u236_s5_p2_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u236_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s5_p2_q3_pc2_opt1", "suasana / adegan", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s5_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u236_s5_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u236_s5_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u236_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s5_p2_q3_1", "指挥", "zhǐhuī", "mengarahkan / memimpin"),
            MatchPairItem("u236_s5_p2_q3_2", "指示", "zhǐshì", "petunjuk / instruksi"),
            MatchPairItem("u236_s5_p2_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s5_p2_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengarahkan / memimpin",
        sentenceWithBlank = "指挥 (________)",
        targetHanzi = "指挥",
        targetPinyin = "zhǐhuī",
        correctAnswer = "zhihui",
        keyboardKeys = listOf("z", "h", "i", "u", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "指挥"
    ),
    Exercise(
        id = "u236_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "petunjuk / instruksi",
        sentenceWithBlank = "指示 (________)",
        targetHanzi = "指示",
        targetPinyin = "zhǐshì",
        correctAnswer = "zhishi",
        keyboardKeys = listOf("z", "h", "i", "s", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "指示"
    ),
    Exercise(
        id = "u236_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "跟着 路牌 指示 走 就 不会 迷路",
        targetPinyin = "Gēnzhe lùpái zhǐshì zǒu jiù búhuì mílù",
        targetTranslation = "Ikuti petunjuk rambu jalan agar tidak tersesat.",
        options = listOf(
            "Ikuti petunjuk rambu jalan agar tidak tersesat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ikuti petunjuk rambu jalan agar tidak tersesat.",
        audioToSpeak = "跟着路牌指示走就不会迷路。"
    ),
    Exercise(
        id = "u236_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 在 指定 时间 准时 到达 了",
        targetPinyin = "Dàjiā zài zhǐdìng shíjiān zhǔnshí dàodá le",
        targetTranslation = "Semua orang tiba tepat pada waktu yang ditentukan.",
        options = listOf(
            "Semua orang tiba tepat pada waktu yang ditentukan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang tiba tepat pada waktu yang ditentukan.",
        audioToSpeak = "大家在指定时间准时到达了。"
    ),
    Exercise(
        id = "u236_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "跟着 路牌 指示 走 就 不会 迷路",
        targetPinyin = "Gēnzhe lùpái zhǐshì zǒu jiù búhuì mílù",
        targetTranslation = "Ikuti petunjuk rambu jalan agar tidak tersesat.",
        sentenceWithBlank = "Arti dari 「指挥」 adalah ________.",
        options = listOf("jumlah sesi", "mengarahkan", "menikmati pemandangan", "suasana"),
        correctAnswer = "mengarahkan",
        audioToSpeak = "跟着路牌指示走就不会迷路。"
    ),
    Exercise(
        id = "u236_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ikuti petunjuk rambu jalan agar tidak tersesat.",
        targetHanzi = "跟着 路牌 指示 走 就 不会 迷路",
        targetPinyin = "Gēnzhe lùpái zhǐshì zǒu jiù búhuì mílù",
        wordChips = listOf("就:jiù", "迷路:mílù", "指示:zhǐshì", "跟着:Gēnzhe", "路牌:lùpái", "走:zǒu", "不会:búhuì"),
        correctAnswer = "跟着,路牌,指示,走,就,不会,迷路",
        illustrationRes = 0,
        audioToSpeak = "跟着路牌指示走就不会迷路。"
    ),
    Exercise(
        id = "u236_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua orang tiba tepat pada waktu yang ditentukan.",
        targetHanzi = "大家 在 指定 时间 准时 到达 了",
        targetPinyin = "Dàjiā zài zhǐdìng shíjiān zhǔnshí dàodá le",
        wordChips = listOf("到达:dàodá", "时间:shíjiān", "准时:zhǔnshí", "大家:Dàjiā", "在:zài", "了:le", "指定:zhǐdìng"),
        correctAnswer = "大家,在,指定,时间,准时,到达,了",
        audioToSpeak = "大家在指定时间准时到达了。"
    )
)
