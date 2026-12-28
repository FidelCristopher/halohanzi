package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 5: Menunjuk, Memimpin & Arahan
 * Kosakata: 指定 (zhǐdìng), 指挥 (zhǐhuī), 指示 (zhǐshì)
 */

val bab236Stage5Part1Exercises = listOf(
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
            PictureOption("u236_s5_p1_p1_1", "menentukan / menunjuk", "", R.drawable.art_work_clipboard, true),
            PictureOption("u236_s5_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u236_s5_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s5_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s5_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Mohon antar paket ke lokasi yang telah ditentukan. (arti 指定 = ________)",
        options = listOf("menentukan", "jumlah sesi", "suasana", "menikmati pemandangan"),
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
        wordChips = listOf("请:Qǐng", "把:bǎ", "快递:kuàidì", "送到:sòngdào", "指定:zhǐdìng", "的:de", "地点:dìdiǎn"),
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
        wordChips = listOf("交警:Jiāojǐng", "正在:zhèngzài", "路口:lùkǒu", "忙着:mángzhe", "指挥:zhǐhuī", "交通:jiāotōng"),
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
            PictureOption("u236_s5_p2_p1_1", "mengarahkan / memimpin", "", R.drawable.art_food_noodles, true),
            PictureOption("u236_s5_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s5_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s5_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u236_s5_p2_p2_1", "petunjuk / instruksi", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s5_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s5_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s5_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Ikuti petunjuk rambu jalan agar tidak tersesat. (arti 指挥 = ________)",
        options = listOf("mengarahkan", "jumlah sesi", "suasana", "menikmati pemandangan"),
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
        wordChips = listOf("跟着:Gēnzhe", "路牌:lùpái", "指示:zhǐshì", "走:zǒu", "就:jiù", "不会:búhuì", "迷路:mílù"),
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
        wordChips = listOf("大家:Dàjiā", "在:zài", "指定:zhǐdìng", "时间:shíjiān", "准时:zhǔnshí", "到达:dàodá", "了:le"),
        correctAnswer = "大家,在,指定,时间,准时,到达,了",
        audioToSpeak = "大家在指定时间准时到达了。"
    )
)
