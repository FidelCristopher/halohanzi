package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 249 - Stage 1: Diplomasi, Dalam & Luar Negeri, Pergaulan
 * Kosakata: 外交 (wàijiāo), 海内外 (hǎinèiwài), 交际 (jiāojì)
 */

val bab249Stage1Part1Exercises = listOf(
    Exercise(
        id = "u249_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s1_p1_p1_1", "diplomasi", "", R.drawable.art_pos_out, true),
            PictureOption("u249_s1_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u249_s1_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u249_s1_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u249_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s1_p1_p2_1", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s1_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u249_s1_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u249_s1_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u249_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交际",
        targetPinyin = "jiāojì",
        targetTranslation = "interaksi sosial",
        correctAnswer = "interaksi sosial",
        audioToSpeak = "交际",
        pictureOptions = listOf(
            PictureOption("u249_s1_p1_q3_pc1_opt1", "interaksi sosial", "", R.drawable.art_two_friends, true),
            PictureOption("u249_s1_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u249_s1_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u249_s1_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u249_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国产",
        targetPinyin = "guóchǎn",
        targetTranslation = "buatan dalam negeri",
        correctAnswer = "buatan dalam negeri",
        audioToSpeak = "国产",
        pictureOptions = listOf(
            PictureOption("u249_s1_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u249_s1_p1_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u249_s1_p1_q3_pc2_opt3", "buatan dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s1_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u249_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s1_p1_q3_1", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s1_p1_q3_2", "海内外", "hǎinèiwài", "dalam dan luar negeri"),
            MatchPairItem("u249_s1_p1_q3_3", "交际", "jiāojì", "interaksi sosial"),
            MatchPairItem("u249_s1_p1_q3_4", "国产", "guóchǎn", "buatan dalam negeri")
        )
    ),
    Exercise(
        id = "u249_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diplomasi",
        sentenceWithBlank = "外交 (________)",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        correctAnswer = "waijiao",
        keyboardKeys = listOf("w", "a", "i", "j", "o", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "外交"
    ),
    Exercise(
        id = "u249_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam dan luar negeri",
        sentenceWithBlank = "海内外 (________)",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        correctAnswer = "haineiwai",
        keyboardKeys = listOf("h", "a", "i", "n", "e", "w", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "海内外"
    ),
    Exercise(
        id = "u249_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学好 外语 有助于 开展 文化 外交 交流",
        targetPinyin = "Xuéhǎo wàiyǔ yǒuzhùyú kāizhǎn wénhuà wàijiāo jiāoliú",
        targetTranslation = "Menguasai bahasa asing membantu pertukaran diplomasi budaya.",
        options = listOf(
            "Menguasai bahasa asing membantu pertukaran diplomasi budaya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menguasai bahasa asing membantu pertukaran diplomasi budaya.",
        audioToSpeak = "学好外语有助于开展文化外交交流。"
    ),
    Exercise(
        id = "u249_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这场 国际 展会 吸引了 众多 海内外 客商",
        targetPinyin = "Zhèchǎng guójì zhǎnhuì xīyǐnle zhòngduō hǎinèiwài kèshāng",
        targetTranslation = "Pameran internasional ini menarik banyak pebisnis dalam dan luar negeri.",
        options = listOf(
            "Pameran internasional ini menarik banyak pebisnis dalam dan luar negeri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pameran internasional ini menarik banyak pebisnis dalam dan luar negeri.",
        audioToSpeak = "这场国际展会吸引了众多海内外客商。"
    ),
    Exercise(
        id = "u249_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学好 外语 有助于 开展 文化 外交 交流",
        targetPinyin = "Xuéhǎo wàiyǔ yǒuzhùyú kāizhǎn wénhuà wàijiāo jiāoliú",
        targetTranslation = "Menguasai bahasa asing membantu pertukaran diplomasi budaya.",
        sentenceWithBlank = "Menguasai bahasa asing membantu pertukaran diplomasi budaya. (arti 外交 = ________)",
        options = listOf("diplomasi", "dalam dan luar negeri", "buatan dalam negeri", "interaksi sosial"),
        correctAnswer = "diplomasi",
        audioToSpeak = "学好外语有助于开展文化外交交流。"
    ),
    Exercise(
        id = "u249_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menguasai bahasa asing membantu pertukaran diplomasi budaya.",
        targetHanzi = "学好 外语 有助于 开展 文化 外交 交流",
        targetPinyin = "Xuéhǎo wàiyǔ yǒuzhùyú kāizhǎn wénhuà wàijiāo jiāoliú",
        wordChips = listOf("开展:kāizhǎn", "文化:wénhuà", "交流:jiāoliú", "外语:wàiyǔ", "有助于:yǒuzhùyú", "外交:wàijiāo", "学好:Xuéhǎo"),
        correctAnswer = "学好,外语,有助于,开展,文化,外交,交流",
        illustrationRes = 0,
        audioToSpeak = "学好外语有助于开展文化外交交流。"
    ),
    Exercise(
        id = "u249_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pameran internasional ini menarik banyak pebisnis dalam dan luar negeri.",
        targetHanzi = "这场 国际 展会 吸引了 众多 海内外 客商",
        targetPinyin = "Zhèchǎng guójì zhǎnhuì xīyǐnle zhòngduō hǎinèiwài kèshāng",
        wordChips = listOf("吸引了:xīyǐnle", "客商:kèshāng", "海内外:hǎinèiwài", "展会:zhǎnhuì", "这场:Zhèchǎng", "国际:guójì", "众多:zhòngduō"),
        correctAnswer = "这场,国际,展会,吸引了,众多,海内外,客商",
        audioToSpeak = "这场国际展会吸引了众多海内外客商。"
    )
)

val bab249Stage1Part2Exercises = listOf(
    Exercise(
        id = "u249_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s1_p2_p1_1", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s1_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u249_s1_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u249_s1_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u249_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交际",
        targetPinyin = "jiāojì",
        targetTranslation = "interaksi sosial",
        correctAnswer = "interaksi sosial",
        audioToSpeak = "交际",
        pictureOptions = listOf(
            PictureOption("u249_s1_p2_p2_1", "interaksi sosial", "", R.drawable.art_two_friends, true),
            PictureOption("u249_s1_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u249_s1_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u249_s1_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u249_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s1_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u249_s1_p2_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u249_s1_p2_q3_pc1_opt3", "diplomasi", "", R.drawable.art_pos_out, true),
            PictureOption("u249_s1_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u249_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国产",
        targetPinyin = "guóchǎn",
        targetTranslation = "buatan dalam negeri",
        correctAnswer = "buatan dalam negeri",
        audioToSpeak = "国产",
        pictureOptions = listOf(
            PictureOption("u249_s1_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u249_s1_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u249_s1_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u249_s1_p2_q3_pc2_opt4", "buatan dalam negeri", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u249_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s1_p2_q3_1", "海内外", "hǎinèiwài", "dalam dan luar negeri"),
            MatchPairItem("u249_s1_p2_q3_2", "交际", "jiāojì", "interaksi sosial"),
            MatchPairItem("u249_s1_p2_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s1_p2_q3_4", "国产", "guóchǎn", "buatan dalam negeri")
        )
    ),
    Exercise(
        id = "u249_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam dan luar negeri",
        sentenceWithBlank = "海内外 (________)",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        correctAnswer = "haineiwai",
        keyboardKeys = listOf("h", "a", "i", "n", "e", "w", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "海内外"
    ),
    Exercise(
        id = "u249_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "interaksi sosial",
        sentenceWithBlank = "交际 (________)",
        targetHanzi = "交际",
        targetPinyin = "jiāojì",
        correctAnswer = "jiaoji",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "交际"
    ),
    Exercise(
        id = "u249_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真诚 倾听 是 日常 交际 中很 重要的 技巧",
        targetPinyin = "Zhēnchéng qīngtīng shì rìcháng jiāojì zhōnghěn zhòngyàode jìqiǎo",
        targetTranslation = "Mendengarkan dengan tulus adalah keterampilan penting dalam pergaulan.",
        options = listOf(
            "Mendengarkan dengan tulus adalah keterampilan penting dalam pergaulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengarkan dengan tulus adalah keterampilan penting dalam pergaulan.",
        audioToSpeak = "真诚倾听是日常交际中很重要的技巧。"
    ),
    Exercise(
        id = "u249_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这首 经典 老歌 在 海内外 都很 受 欢迎",
        targetPinyin = "Zhèshǒu jīngdiǎn lǎogē zài hǎinèiwài dōuhěn shòu huānyíng",
        targetTranslation = "Lagu klasik ini sangat digemari di dalam maupun luar negeri.",
        options = listOf(
            "Lagu klasik ini sangat digemari di dalam maupun luar negeri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lagu klasik ini sangat digemari di dalam maupun luar negeri.",
        audioToSpeak = "这首经典老歌在海内外都很受欢迎。"
    ),
    Exercise(
        id = "u249_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "真诚 倾听 是 日常 交际 中很 重要的 技巧",
        targetPinyin = "Zhēnchéng qīngtīng shì rìcháng jiāojì zhōnghěn zhòngyàode jìqiǎo",
        targetTranslation = "Mendengarkan dengan tulus adalah keterampilan penting dalam pergaulan.",
        sentenceWithBlank = "Mendengarkan dengan tulus adalah keterampilan penting dalam pergaulan. (arti 海内外 = ________)",
        options = listOf("interaksi sosial", "dalam dan luar negeri", "diplomasi", "buatan dalam negeri"),
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "真诚倾听是日常交际中很重要的技巧。"
    ),
    Exercise(
        id = "u249_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengarkan dengan tulus adalah keterampilan penting dalam pergaulan.",
        targetHanzi = "真诚 倾听 是 日常 交际 中很 重要的 技巧",
        targetPinyin = "Zhēnchéng qīngtīng shì rìcháng jiāojì zhōnghěn zhòngyàode jìqiǎo",
        wordChips = listOf("倾听:qīngtīng", "技巧:jìqiǎo", "交际:jiāojì", "日常:rìcháng", "真诚:Zhēnchéng", "中很:zhōnghěn", "重要的:zhòngyàode", "是:shì"),
        correctAnswer = "真诚,倾听,是,日常,交际,中很,重要的,技巧",
        illustrationRes = 0,
        audioToSpeak = "真诚倾听是日常交际中很重要的技巧。"
    ),
    Exercise(
        id = "u249_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lagu klasik ini sangat digemari di dalam maupun luar negeri.",
        targetHanzi = "这首 经典 老歌 在 海内外 都很 受 欢迎",
        targetPinyin = "Zhèshǒu jīngdiǎn lǎogē zài hǎinèiwài dōuhěn shòu huānyíng",
        wordChips = listOf("都很:dōuhěn", "经典:jīngdiǎn", "欢迎:huānyíng", "这首:Zhèshǒu", "在:zài", "受:shòu", "海内外:hǎinèiwài", "老歌:lǎogē"),
        correctAnswer = "这首,经典,老歌,在,海内外,都很,受,欢迎",
        audioToSpeak = "这首经典老歌在海内外都很受欢迎。"
    )
)
