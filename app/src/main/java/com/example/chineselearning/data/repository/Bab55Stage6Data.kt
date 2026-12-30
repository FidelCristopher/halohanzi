package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 55 - Stage 6: Studi Luar Negeri, Mahasiswa Asing & Tidak Lama
 * Kosakata: 留学 (liúxué), 留学生 (liúxuéshēng), 不久 (bùjiǔ)
 */

val bab55Stage6Part1Exercises = listOf(
    Exercise(
        id = "u55_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥明年去上海留学",
        targetPinyin = "Gēge míngnián qù Shànghǎi liúxué",
        targetTranslation = "Kakak tahun depan studi ke Shanghai.",
        dialogueSpeakerText = "这家书店是不久前新开的",
        dialogueSpeakerPinyin = "Zhèjiā shūdiànshì bùjiǔ qiánxīn kāide",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上海:Shànghǎi", "哥哥:Gēge", "明年:míngnián", "去:qù", "留学:liúxué"),
        correctAnswer = "哥哥,明年,去,上海,留学",
        audioToSpeak = "哥哥明年去上海留学。"
    ),
    Exercise(
        id = "u55_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家书店是不久前新开的",
        targetPinyin = "Zhèjiā shūdiànshì bùjiǔ qiánxīn kāide",
        targetTranslation = "Toko buku ini baru saja buka belum lama ini.",
        dialogueSpeakerText = "哥哥明年去上海留学",
        dialogueSpeakerPinyin = "Gēge míngnián qù Shànghǎi liúxué",
        dialogueBlankIsFirst = false,
        wordChips = listOf("前新:qiánxīn", "不久:bùjiǔ", "这家:Zhèjiā", "开的:kāide", "书店是:shūdiànshì"),
        correctAnswer = "这家,书店是,不久,前新,开的",
        audioToSpeak = "这家书店是不久前新开的。"
    ),
    Exercise(
        id = "u55_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥明年去上海留学",
        targetPinyin = "Gēge míngnián qù Shànghǎi liúxué",
        targetTranslation = "Kakak tahun depan studi ke Shanghai.",
        sentenceWithBlank = "____ 明年 去 上海 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "留学:liúxué", "上海:Shànghǎi", "明年:míngnián"),
        correctAnswer = "哥哥,留学",
        audioToSpeak = "哥哥明年去上海留学。"
    ),
    Exercise(
        id = "u55_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家书店是不久前新开的",
        targetPinyin = "Zhèjiā shūdiànshì bùjiǔ qiánxīn kāide",
        targetTranslation = "Toko buku ini baru saja buka belum lama ini.",
        sentenceWithBlank = "____ 书店是 不久 前新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "开的:kāide", "前新:qiánxīn", "不久:bùjiǔ"),
        correctAnswer = "这家,开的",
        audioToSpeak = "这家书店是不久前新开的。"
    ),
    Exercise(
        id = "u55_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留学",
        targetPinyin = "liúxué",
        targetTranslation = "studi luar negeri",
        correctAnswer = "studi luar negeri",
        audioToSpeak = "留学",
        pictureOptions = listOf(
            PictureOption("u55_s6_p1_p1_1", "studi luar negeri", "", R.drawable.art_edu_study, true),
            PictureOption("u55_s6_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u55_s6_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u55_s6_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u55_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留学生",
        targetPinyin = "liúxuéshēng",
        targetTranslation = "mahasiswa asing",
        correctAnswer = "mahasiswa asing",
        audioToSpeak = "留学生",
        pictureOptions = listOf(
            PictureOption("u55_s6_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u55_s6_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u55_s6_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s6_p1_p2_1", "mahasiswa asing", "", R.drawable.art_person_murid, true)
        )
    ),
    Exercise(
        id = "u55_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s6_p1_q3_pc1_opt2", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s6_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u55_s6_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u55_s6_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u55_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s6_p1_q3_pc2_opt3", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s6_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s6_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u55_s6_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u55_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s6_p1_q3_1", "留学", "liúxué", "studi luar negeri"),
            MatchPairItem("u55_s6_p1_q3_2", "留学生", "liúxuéshēng", "mahasiswa asing"),
            MatchPairItem("u55_s6_p1_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s6_p1_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "studi luar negeri",
        sentenceWithBlank = "留学 (________)",
        targetHanzi = "留学",
        targetPinyin = "liúxué",
        correctAnswer = "liuxue",
        keyboardKeys = listOf("l", "i", "u", "x", "e", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "留学"
    ),
    Exercise(
        id = "u55_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahasiswa asing",
        sentenceWithBlank = "留学生 (________)",
        targetHanzi = "留学生",
        targetPinyin = "liúxuéshēng",
        correctAnswer = "liuxuesheng",
        keyboardKeys = listOf("l", "i", "u", "x", "e", "s", "h", "n", "g", "a", "o", "b"),
        audioToSpeak = "留学生"
    ),
    Exercise(
        id = "u55_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 明年 去 上海 留学",
        targetPinyin = "Gēge míngnián qù Shànghǎi liúxué",
        targetTranslation = "Kakak tahun depan studi ke Shanghai.",
        options = listOf(
            "Kakak tahun depan studi ke Shanghai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak tahun depan studi ke Shanghai.",
        audioToSpeak = "哥哥明年去上海留学。"
    ),
    Exercise(
        id = "u55_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 书店是 不久 前新 开的",
        targetPinyin = "Zhèjiā shūdiànshì bùjiǔ qiánxīn kāide",
        targetTranslation = "Toko buku ini baru saja buka belum lama ini.",
        options = listOf(
            "Toko buku ini baru saja buka belum lama ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko buku ini baru saja buka belum lama ini.",
        audioToSpeak = "这家书店是不久前新开的。"
    ),
    Exercise(
        id = "u55_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "哥哥 明年 去 上海 留学",
        targetPinyin = "Gēge míngnián qù Shànghǎi liúxué",
        targetTranslation = "Kakak tahun depan studi ke Shanghai.",
        sentenceWithBlank = "Arti dari 「留学」 adalah ________.",
        options = listOf("studi luar negeri", "terus-menerus", "umumnya", "utama"),
        correctAnswer = "studi luar negeri",
        audioToSpeak = "哥哥明年去上海留学。"
    ),
    Exercise(
        id = "u55_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak tahun depan studi ke Shanghai.",
        targetHanzi = "哥哥 明年 去 上海 留学",
        targetPinyin = "Gēge míngnián qù Shànghǎi liúxué",
        wordChips = listOf("上海:Shànghǎi", "哥哥:Gēge", "明年:míngnián", "去:qù", "留学:liúxué"),
        correctAnswer = "哥哥,明年,去,上海,留学",
        illustrationRes = 0,
        audioToSpeak = "哥哥明年去上海留学。"
    ),
    Exercise(
        id = "u55_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toko buku ini baru saja buka belum lama ini.",
        targetHanzi = "这家 书店是 不久 前新 开的",
        targetPinyin = "Zhèjiā shūdiànshì bùjiǔ qiánxīn kāide",
        wordChips = listOf("前新:qiánxīn", "不久:bùjiǔ", "这家:Zhèjiā", "开的:kāide", "书店是:shūdiànshì"),
        correctAnswer = "这家,书店是,不久,前新,开的",
        audioToSpeak = "这家书店是不久前新开的。"
    )
)

val bab55Stage6Part2Exercises = listOf(
    Exercise(
        id = "u55_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留学生",
        targetPinyin = "liúxuéshēng",
        targetTranslation = "mahasiswa asing",
        correctAnswer = "mahasiswa asing",
        audioToSpeak = "留学生",
        pictureOptions = listOf(
            PictureOption("u55_s6_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u55_s6_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u55_s6_p2_p1_1", "mahasiswa asing", "", R.drawable.art_person_murid, true),
            PictureOption("u55_s6_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u55_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不久",
        targetPinyin = "bùjiǔ",
        targetTranslation = "tidak lama kemudian",
        correctAnswer = "tidak lama kemudian",
        audioToSpeak = "不久",
        pictureOptions = listOf(
            PictureOption("u55_s6_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u55_s6_p2_p2_1", "tidak lama kemudian", "", R.drawable.art_mod_wrong, true),
            PictureOption("u55_s6_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u55_s6_p2_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u55_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s6_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s6_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u55_s6_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u55_s6_p2_q3_pc1_opt3", "utama / pokok", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u55_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s6_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u55_s6_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u55_s6_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u55_s6_p2_q3_pc2_opt4", "umumnya / biasanya", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u55_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s6_p2_q3_1", "留学生", "liúxuéshēng", "mahasiswa asing"),
            MatchPairItem("u55_s6_p2_q3_2", "不久", "bùjiǔ", "tidak lama kemudian"),
            MatchPairItem("u55_s6_p2_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s6_p2_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahasiswa asing",
        sentenceWithBlank = "留学生 (________)",
        targetHanzi = "留学生",
        targetPinyin = "liúxuéshēng",
        correctAnswer = "liuxuesheng",
        keyboardKeys = listOf("l", "i", "u", "x", "e", "s", "h", "n", "g", "a", "o", "b"),
        audioToSpeak = "留学生"
    ),
    Exercise(
        id = "u55_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak lama kemudian",
        sentenceWithBlank = "不久 (________)",
        targetHanzi = "不久",
        targetPinyin = "bùjiǔ",
        correctAnswer = "bujiu",
        keyboardKeys = listOf("b", "u", "j", "i", "a", "e", "o", "d", "g", "h", "l", "m"),
        audioToSpeak = "不久"
    ),
    Exercise(
        id = "u55_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学校园里 来自世界各地 的留学生 们经常 一起交流 文化",
        targetPinyin = "Dàxuéxiàoyuánlǐ láizìshìjiègèdì deliúxuéshēng menjīngcháng yìqǐjiāoliú wénhuà",
        targetTranslation = "Di kampus para mahasiswa asing dari berbagai negara sering bertukar budaya bersama.",
        options = listOf(
            "Di kampus para mahasiswa asing dari berbagai negara sering bertukar budaya bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di kampus para mahasiswa asing dari berbagai negara sering bertukar budaya bersama.",
        audioToSpeak = "大学校园里来自世界各地的留学生们经常一起交流文化。"
    ),
    Exercise(
        id = "u55_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国留学 不久他就 交到了 许多热情 友善的 当地朋友",
        targetPinyin = "Chūguóliúxué bùjiǔtājiù jiāodàole xǔduōrèqíng yǒushànde dāngdìpéngyou",
        targetTranslation = "Tidak lama setelah studi di luar negeri ia langsung mendapat banyak teman lokal yang ramah.",
        options = listOf(
            "Tidak lama setelah studi di luar negeri ia langsung mendapat banyak teman lokal yang ramah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak lama setelah studi di luar negeri ia langsung mendapat banyak teman lokal yang ramah.",
        audioToSpeak = "出国留学不久他就交到了许多热情友善的当地朋友。"
    ),
    Exercise(
        id = "u55_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大学校园里 来自世界各地 的留学生 们经常 一起交流 文化",
        targetPinyin = "Dàxuéxiàoyuánlǐ láizìshìjiègèdì deliúxuéshēng menjīngcháng yìqǐjiāoliú wénhuà",
        targetTranslation = "Di kampus para mahasiswa asing dari berbagai negara sering bertukar budaya bersama.",
        sentenceWithBlank = "Di kampus para ________ dari berbagai negara sering bertukar budaya bersama.",
        options = listOf("mahasiswa asing", "umumnya", "utama", "terus-menerus"),
        correctAnswer = "mahasiswa asing",
        audioToSpeak = "大学校园里来自世界各地的留学生们经常一起交流文化。"
    ),
    Exercise(
        id = "u55_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kampus para mahasiswa asing dari berbagai negara sering bertukar budaya bersama.",
        targetHanzi = "大学校园里 来自世界各地 的留学生 们经常 一起交流 文化",
        targetPinyin = "Dàxuéxiàoyuánlǐ láizìshìjiègèdì deliúxuéshēng menjīngcháng yìqǐjiāoliú wénhuà",
        wordChips = listOf("们经常:menjīngcháng", "一起交流:yìqǐjiāoliú", "的留学生:deliúxuéshēng", "大学校园里:Dàxuéxiàoyuánlǐ", "文化:wénhuà", "来自世界各地:láizìshìjiègèdì"),
        correctAnswer = "大学校园里,来自世界各地,的留学生,们经常,一起交流,文化",
        illustrationRes = 0,
        audioToSpeak = "大学校园里来自世界各地的留学生们经常一起交流文化。"
    ),
    Exercise(
        id = "u55_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidak lama setelah studi di luar negeri ia langsung mendapat banyak teman lokal yang ramah.",
        targetHanzi = "出国留学 不久他就 交到了 许多热情 友善的 当地朋友",
        targetPinyin = "Chūguóliúxué bùjiǔtājiù jiāodàole xǔduōrèqíng yǒushànde dāngdìpéngyou",
        wordChips = listOf("出国留学:Chūguóliúxué", "许多热情:xǔduōrèqíng", "交到了:jiāodàole", "友善的:yǒushànde", "当地朋友:dāngdìpéngyou", "不久他就:bùjiǔtājiù"),
        correctAnswer = "出国留学,不久他就,交到了,许多热情,友善的,当地朋友",
        audioToSpeak = "出国留学不久他就交到了许多热情友善的当地朋友。"
    )
)
