package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 259 - Stage 6: Tanpa Terkecuali, Terpaksa & Merasa Kurang
 * Kosakata: 一律 (yílǜ), 只得 (zhǐdé), 嫌 (xián)
 */

val bab259Stage6Part1Exercises = listOf(
    Exercise(
        id = "u259_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一律",
        targetPinyin = "yílǜ",
        targetTranslation = "semua sama / tanpa kecuali",
        correctAnswer = "semua sama / tanpa kecuali",
        audioToSpeak = "一律",
        pictureOptions = listOf(
            PictureOption("u259_s6_p1_p1_1", "semua sama / tanpa kecuali", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u259_s6_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u259_s6_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u259_s6_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u259_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只得",
        targetPinyin = "zhǐdé",
        targetTranslation = "terpaksa / hanya bisa",
        correctAnswer = "terpaksa / hanya bisa",
        audioToSpeak = "只得",
        pictureOptions = listOf(
            PictureOption("u259_s6_p1_p2_1", "terpaksa / hanya bisa", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u259_s6_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u259_s6_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u259_s6_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u259_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s6_p1_q3_1", "一律", "yílǜ", "semua sama / tanpa kecuali"),
            MatchPairItem("u259_s6_p1_q3_2", "只得", "zhǐdé", "terpaksa / hanya bisa"),
            MatchPairItem("u259_s6_p1_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s6_p1_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semua sama / tanpa kecuali",
        sentenceWithBlank = "一律 (________)",
        targetHanzi = "一律",
        targetPinyin = "yílǜ",
        correctAnswer = "yilv",
        keyboardKeys = listOf("y", "i", "l", "v", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "一律"
    ),
    Exercise(
        id = "u259_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpaksa / hanya bisa",
        sentenceWithBlank = "只得 (________)",
        targetHanzi = "只得",
        targetPinyin = "zhǐdé",
        correctAnswer = "zhide",
        keyboardKeys = listOf("z", "h", "i", "d", "e", "a", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "只得"
    ),
    Exercise(
        id = "u259_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "店庆 期间 全场 图书 一律 八折 优惠",
        targetPinyin = "Diànqìng qījiān quánchǎng túshū yílǜ bāzhé yōuhuì",
        targetTranslation = "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen.",
        options = listOf(
            "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen.",
        audioToSpeak = "店庆期间全场图书一律八折优惠。"
    ),
    Exercise(
        id = "u259_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 突然 下 大雨 我们 只得 改乘 地铁",
        targetPinyin = "Wàimiàn tūrán xià dàyǔ wǒmen zhǐdé gǎichéng dìtiě",
        targetTranslation = "Di luar tiba-tiba hujan deras, kami terpaksa beralih naik MRT.",
        options = listOf(
            "Di luar tiba-tiba hujan deras, kami terpaksa beralih naik MRT.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar tiba-tiba hujan deras, kami terpaksa beralih naik MRT.",
        audioToSpeak = "外面突然下大雨我们只得改乘地铁。"
    ),
    Exercise(
        id = "u259_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "店庆 期间 全场 图书 一律 八折 优惠",
        targetPinyin = "Diànqìng qījiān quánchǎng túshū yílǜ bāzhé yōuhuì",
        targetTranslation = "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen.",
        sentenceWithBlank = "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen. (arti 一律 = ________)",
        options = listOf("semua sama", "memerankan tokoh", "pemeran utama", "naik ke atas panggung"),
        correctAnswer = "semua sama",
        audioToSpeak = "店庆期间全场图书一律八折优惠。"
    ),
    Exercise(
        id = "u259_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen.",
        targetHanzi = "店庆 期间 全场 图书 一律 八折 优惠",
        targetPinyin = "Diànqìng qījiān quánchǎng túshū yílǜ bāzhé yōuhuì",
        wordChips = listOf("店庆:Diànqìng", "期间:qījiān", "全场:quánchǎng", "图书:túshū", "一律:yílǜ", "八折:bāzhé", "优惠:yōuhuì"),
        correctAnswer = "店庆,期间,全场,图书,一律,八折,优惠",
        illustrationRes = 0,
        audioToSpeak = "店庆期间全场图书一律八折优惠。"
    ),
    Exercise(
        id = "u259_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar tiba-tiba hujan deras, kami terpaksa beralih naik MRT.",
        targetHanzi = "外面 突然 下 大雨 我们 只得 改乘 地铁",
        targetPinyin = "Wàimiàn tūrán xià dàyǔ wǒmen zhǐdé gǎichéng dìtiě",
        wordChips = listOf("外面:Wàimiàn", "突然:tūrán", "下:xià", "大雨:dàyǔ", "我们:wǒmen", "只得:zhǐdé", "改乘:gǎichéng", "地铁:dìtiě"),
        correctAnswer = "外面,突然,下,大雨,我们,只得,改乘,地铁",
        audioToSpeak = "外面突然下大雨我们只得改乘地铁。"
    )
)

val bab259Stage6Part2Exercises = listOf(
    Exercise(
        id = "u259_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只得",
        targetPinyin = "zhǐdé",
        targetTranslation = "terpaksa / hanya bisa",
        correctAnswer = "terpaksa / hanya bisa",
        audioToSpeak = "只得",
        pictureOptions = listOf(
            PictureOption("u259_s6_p2_p1_1", "terpaksa / hanya bisa", "", R.drawable.art_work_clipboard, true),
            PictureOption("u259_s6_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u259_s6_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u259_s6_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u259_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嫌",
        targetPinyin = "xián",
        targetTranslation = "merasa kurang / keberatan",
        correctAnswer = "merasa kurang / keberatan",
        audioToSpeak = "嫌",
        pictureOptions = listOf(
            PictureOption("u259_s6_p2_p2_1", "merasa kurang / keberatan", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u259_s6_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u259_s6_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u259_s6_p2_p2_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u259_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s6_p2_q3_1", "只得", "zhǐdé", "terpaksa / hanya bisa"),
            MatchPairItem("u259_s6_p2_q3_2", "嫌", "xián", "merasa kurang / keberatan"),
            MatchPairItem("u259_s6_p2_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s6_p2_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpaksa / hanya bisa",
        sentenceWithBlank = "只得 (________)",
        targetHanzi = "只得",
        targetPinyin = "zhǐdé",
        correctAnswer = "zhide",
        keyboardKeys = listOf("z", "h", "i", "d", "e", "a", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "只得"
    ),
    Exercise(
        id = "u259_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa kurang / keberatan",
        sentenceWithBlank = "嫌 (________)",
        targetHanzi = "嫌",
        targetPinyin = "xián",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "嫌"
    ),
    Exercise(
        id = "u259_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他嫌 这双 鞋子 颜色 太 亮 换了 黑色的",
        targetPinyin = "Tāxián zhèshuāng xiézi yánsè tài liàng huànle hēisède",
        targetTranslation = "Dia merasa warna sepatu ini terlalu mencolok lalu menukar yang hitam.",
        options = listOf(
            "Dia merasa warna sepatu ini terlalu mencolok lalu menukar yang hitam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia merasa warna sepatu ini terlalu mencolok lalu menukar yang hitam.",
        audioToSpeak = "他嫌这双鞋子颜色太亮换了黑色的。"
    ),
    Exercise(
        id = "u259_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进入 实验室 的 人员 一律 要 佩戴 防护镜",
        targetPinyin = "Jìnrù shíyànshì de rényuán yílǜ yào pèidài fánghùjìng",
        targetTranslation = "Semua orang yang masuk laboratorium wajib mengenakan kacamata pelindung.",
        options = listOf(
            "Semua orang yang masuk laboratorium wajib mengenakan kacamata pelindung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang yang masuk laboratorium wajib mengenakan kacamata pelindung.",
        audioToSpeak = "进入实验室的人员一律要佩戴防护镜。"
    ),
    Exercise(
        id = "u259_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他嫌 这双 鞋子 颜色 太 亮 换了 黑色的",
        targetPinyin = "Tāxián zhèshuāng xiézi yánsè tài liàng huànle hēisède",
        targetTranslation = "Dia merasa warna sepatu ini terlalu mencolok lalu menukar yang hitam.",
        sentenceWithBlank = "Dia merasa warna sepatu ini terlalu mencolok lalu menukar yang hitam. (arti 只得 = ________)",
        options = listOf("terpaksa", "memerankan tokoh", "pemeran utama", "naik ke atas panggung"),
        correctAnswer = "terpaksa",
        audioToSpeak = "他嫌这双鞋子颜色太亮换了黑色的。"
    ),
    Exercise(
        id = "u259_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia merasa warna sepatu ini terlalu mencolok lalu menukar yang hitam.",
        targetHanzi = "他嫌 这双 鞋子 颜色 太 亮 换了 黑色的",
        targetPinyin = "Tāxián zhèshuāng xiézi yánsè tài liàng huànle hēisède",
        wordChips = listOf("他嫌:Tāxián", "这双:zhèshuāng", "鞋子:xiézi", "颜色:yánsè", "太:tài", "亮:liàng", "换了:huànle", "黑色的:hēisède"),
        correctAnswer = "他嫌,这双,鞋子,颜色,太,亮,换了,黑色的",
        illustrationRes = 0,
        audioToSpeak = "他嫌这双鞋子颜色太亮换了黑色的。"
    ),
    Exercise(
        id = "u259_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua orang yang masuk laboratorium wajib mengenakan kacamata pelindung.",
        targetHanzi = "进入 实验室 的 人员 一律 要 佩戴 防护镜",
        targetPinyin = "Jìnrù shíyànshì de rényuán yílǜ yào pèidài fánghùjìng",
        wordChips = listOf("进入:Jìnrù", "实验室:shíyànshì", "的:de", "人员:rényuán", "一律:yílǜ", "要:yào", "佩戴:pèidài", "防护镜:fánghùjìng"),
        correctAnswer = "进入,实验室,的,人员,一律,要,佩戴,防护镜",
        audioToSpeak = "进入实验室的人员一律要佩戴防护镜。"
    )
)
