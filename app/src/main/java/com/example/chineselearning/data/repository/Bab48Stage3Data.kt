package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 48 - Stage 3: Matahari, Bulan & Gunung
 * Kosakata: 太阳 (tàiyáng), 月亮 (yuèliang), 山 (shān)
 */

val bab48Stage3Part1Exercises = listOf(
    Exercise(
        id = "u48_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚的月亮又圆又亮",
        targetPinyin = "Jīnwǎn de yuèliang yòuyuán yòuliàng",
        targetTranslation = "Bulan malam ini bulat dan sangat terang.",
        dialogueSpeakerText = "早起去山顶看日出",
        dialogueSpeakerPinyin = "Zǎoqǐ qùshān dǐng kàn rìchū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今晚:Jīnwǎn", "的:de", "又圆:yòuyuán", "又亮:yòuliàng", "月亮:yuèliang"),
        correctAnswer = "今晚,的,月亮,又圆,又亮",
        audioToSpeak = "今晚的月亮又圆又亮。"
    ),
    Exercise(
        id = "u48_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早起去山顶看日出",
        targetPinyin = "Zǎoqǐ qùshān dǐng kàn rìchū",
        targetTranslation = "Bangun pagi naik ke puncak gunung melihat matahari terbit.",
        dialogueSpeakerText = "今晚的月亮又圆又亮",
        dialogueSpeakerPinyin = "Jīnwǎn de yuèliang yòuyuán yòuliàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("日出:rìchū", "去山:qùshān", "早起:Zǎoqǐ", "看:kàn", "顶:dǐng"),
        correctAnswer = "早起,去山,顶,看,日出",
        audioToSpeak = "早起去山顶看日出。"
    ),
    Exercise(
        id = "u48_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚的月亮又圆又亮",
        targetPinyin = "Jīnwǎn de yuèliang yòuyuán yòuliàng",
        targetTranslation = "Bulan malam ini bulat dan sangat terang.",
        sentenceWithBlank = "____ 的 月亮 又圆 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "又亮:yòuliàng", "的:de", "又圆:yòuyuán"),
        correctAnswer = "今晚,又亮",
        audioToSpeak = "今晚的月亮又圆又亮。"
    ),
    Exercise(
        id = "u48_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早起去山顶看日出",
        targetPinyin = "Zǎoqǐ qùshān dǐng kàn rìchū",
        targetTranslation = "Bangun pagi naik ke puncak gunung melihat matahari terbit.",
        sentenceWithBlank = "____ 去山 顶 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早起:Zǎoqǐ", "日出:rìchū", "去山:qùshān", "看:kàn"),
        correctAnswer = "早起,日出",
        audioToSpeak = "早起去山顶看日出。"
    ),
    Exercise(
        id = "u48_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太阳",
        targetPinyin = "tàiyáng",
        targetTranslation = "matahari",
        correctAnswer = "matahari",
        audioToSpeak = "太阳",
        pictureOptions = listOf(
            PictureOption("u48_s3_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u48_s3_p1_p1_1", "matahari", "", R.drawable.art_sun_morning, true),
            PictureOption("u48_s3_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u48_s3_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u48_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月亮",
        targetPinyin = "yuèliang",
        targetTranslation = "bulan",
        correctAnswer = "bulan",
        audioToSpeak = "月亮",
        pictureOptions = listOf(
            PictureOption("u48_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u48_s3_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u48_s3_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u48_s3_p1_p2_1", "bulan", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u48_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s3_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u48_s3_p1_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u48_s3_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u48_s3_p1_q3_pc1_opt3", "hewan / satwa", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u48_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s3_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u48_s3_p1_q3_pc2_opt1", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s3_p1_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u48_s3_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u48_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p1_q3_1", "太阳", "tàiyáng", "matahari"),
            MatchPairItem("u48_s3_p1_q3_2", "月亮", "yuèliang", "bulan"),
            MatchPairItem("u48_s3_p1_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s3_p1_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "matahari",
        sentenceWithBlank = "太阳 (________)",
        targetHanzi = "太阳",
        targetPinyin = "tàiyáng",
        correctAnswer = "taiyang",
        keyboardKeys = listOf("t", "a", "i", "y", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "太阳"
    ),
    Exercise(
        id = "u48_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan",
        sentenceWithBlank = "月亮 (________)",
        targetHanzi = "月亮",
        targetPinyin = "yuèliang",
        correctAnswer = "yueliang",
        keyboardKeys = listOf("y", "u", "e", "l", "i", "a", "n", "g", "o", "b", "d", "h"),
        audioToSpeak = "月亮"
    ),
    Exercise(
        id = "u48_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 的 月亮 又圆 又亮",
        targetPinyin = "Jīnwǎn de yuèliang yòuyuán yòuliàng",
        targetTranslation = "Bulan malam ini bulat dan sangat terang.",
        options = listOf(
            "Bulan malam ini bulat dan sangat terang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bulan malam ini bulat dan sangat terang.",
        audioToSpeak = "今晚的月亮又圆又亮。"
    ),
    Exercise(
        id = "u48_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早起 去山 顶 看 日出",
        targetPinyin = "Zǎoqǐ qùshān dǐng kàn rìchū",
        targetTranslation = "Bangun pagi naik ke puncak gunung melihat matahari terbit.",
        options = listOf(
            "Bangun pagi naik ke puncak gunung melihat matahari terbit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bangun pagi naik ke puncak gunung melihat matahari terbit.",
        audioToSpeak = "早起去山顶看日出。"
    ),
    Exercise(
        id = "u48_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今晚 的 月亮 又圆 又亮",
        targetPinyin = "Jīnwǎn de yuèliang yòuyuán yòuliàng",
        targetTranslation = "Bulan malam ini bulat dan sangat terang.",
        sentenceWithBlank = "Arti dari 「太阳」 adalah ________.",
        options = listOf("panda raksasa", "kebun binatang", "matahari", "hewan"),
        correctAnswer = "matahari",
        audioToSpeak = "今晚的月亮又圆又亮。"
    ),
    Exercise(
        id = "u48_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bulan malam ini bulat dan sangat terang.",
        targetHanzi = "今晚 的 月亮 又圆 又亮",
        targetPinyin = "Jīnwǎn de yuèliang yòuyuán yòuliàng",
        wordChips = listOf("今晚:Jīnwǎn", "的:de", "又圆:yòuyuán", "又亮:yòuliàng", "月亮:yuèliang"),
        correctAnswer = "今晚,的,月亮,又圆,又亮",
        illustrationRes = 0,
        audioToSpeak = "今晚的月亮又圆又亮。"
    ),
    Exercise(
        id = "u48_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bangun pagi naik ke puncak gunung melihat matahari terbit.",
        targetHanzi = "早起 去山 顶 看 日出",
        targetPinyin = "Zǎoqǐ qùshān dǐng kàn rìchū",
        wordChips = listOf("日出:rìchū", "去山:qùshān", "早起:Zǎoqǐ", "看:kàn", "顶:dǐng"),
        correctAnswer = "早起,去山,顶,看,日出",
        audioToSpeak = "早起去山顶看日出。"
    )
)

val bab48Stage3Part2Exercises = listOf(
    Exercise(
        id = "u48_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月亮",
        targetPinyin = "yuèliang",
        targetTranslation = "bulan",
        correctAnswer = "bulan",
        audioToSpeak = "月亮",
        pictureOptions = listOf(
            PictureOption("u48_s3_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u48_s3_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u48_s3_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u48_s3_p2_p1_1", "bulan", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u48_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山",
        targetPinyin = "shān",
        targetTranslation = "gunung / bukit",
        correctAnswer = "gunung / bukit",
        audioToSpeak = "山",
        pictureOptions = listOf(
            PictureOption("u48_s3_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u48_s3_p2_p2_1", "gunung / bukit", "", R.drawable.art_city_village, true),
            PictureOption("u48_s3_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u48_s3_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u48_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u48_s3_p2_q3_pc1_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u48_s3_p2_q3_pc1_opt2", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s3_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u48_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s3_p2_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u48_s3_p2_q3_pc2_opt2", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s3_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u48_s3_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u48_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p2_q3_1", "月亮", "yuèliang", "bulan"),
            MatchPairItem("u48_s3_p2_q3_2", "山", "shān", "gunung / bukit"),
            MatchPairItem("u48_s3_p2_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s3_p2_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan",
        sentenceWithBlank = "月亮 (________)",
        targetHanzi = "月亮",
        targetPinyin = "yuèliang",
        correctAnswer = "yueliang",
        keyboardKeys = listOf("y", "u", "e", "l", "i", "a", "n", "g", "o", "b", "d", "h"),
        audioToSpeak = "月亮"
    ),
    Exercise(
        id = "u48_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gunung / bukit",
        sentenceWithBlank = "山 (________)",
        targetHanzi = "山",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "山"
    ),
    Exercise(
        id = "u48_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨过天晴 太阳出来了 远处 的青山 显得格外 清晰",
        targetPinyin = "Yǔguòtiānqíng tàiyángchūláile yuǎnchù deqīngshān xiǎndegéwài qīngxī",
        targetTranslation = "Usai hujan matahari bersinar cerah, gunung hijau di kejauhan tampak sangat jelas.",
        options = listOf(
            "Usai hujan matahari bersinar cerah, gunung hijau di kejauhan tampak sangat jelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Usai hujan matahari bersinar cerah, gunung hijau di kejauhan tampak sangat jelas.",
        audioToSpeak = "雨过天晴太阳出来了远处的青山显得格外清晰。"
    ),
    Exercise(
        id = "u48_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中秋节 晚上全家 人坐在院子 里边吃 月饼边赏 月亮",
        targetPinyin = "Zhōngqiūjié wǎnshangquánjiā rénzuòzàiyuànzi lǐbiānchī yuèbǐngbiānshǎng yuèliang",
        targetTranslation = "Malam Festival Pertengahan Musim Gugur sekeluarga makan kue bulan sambil memandang bulan.",
        options = listOf(
            "Malam Festival Pertengahan Musim Gugur sekeluarga makan kue bulan sambil memandang bulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam Festival Pertengahan Musim Gugur sekeluarga makan kue bulan sambil memandang bulan.",
        audioToSpeak = "中秋节晚上全家人坐在院子里边吃月饼边赏月亮。"
    ),
    Exercise(
        id = "u48_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "雨过天晴 太阳出来了 远处 的青山 显得格外 清晰",
        targetPinyin = "Yǔguòtiānqíng tàiyángchūláile yuǎnchù deqīngshān xiǎndegéwài qīngxī",
        targetTranslation = "Usai hujan matahari bersinar cerah, gunung hijau di kejauhan tampak sangat jelas.",
        sentenceWithBlank = "Arti dari 「月亮」 adalah ________.",
        options = listOf("kebun binatang", "hewan", "panda raksasa", "bulan"),
        correctAnswer = "bulan",
        audioToSpeak = "雨过天晴太阳出来了远处的青山显得格外清晰。"
    ),
    Exercise(
        id = "u48_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Usai hujan matahari bersinar cerah, gunung hijau di kejauhan tampak sangat jelas.",
        targetHanzi = "雨过天晴 太阳出来了 远处 的青山 显得格外 清晰",
        targetPinyin = "Yǔguòtiānqíng tàiyángchūláile yuǎnchù deqīngshān xiǎndegéwài qīngxī",
        wordChips = listOf("远处:yuǎnchù", "太阳出来了:tàiyángchūláile", "的青山:deqīngshān", "雨过天晴:Yǔguòtiānqíng", "清晰:qīngxī", "显得格外:xiǎndegéwài"),
        correctAnswer = "雨过天晴,太阳出来了,远处,的青山,显得格外,清晰",
        illustrationRes = 0,
        audioToSpeak = "雨过天晴太阳出来了远处的青山显得格外清晰。"
    ),
    Exercise(
        id = "u48_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Malam Festival Pertengahan Musim Gugur sekeluarga makan kue bulan sambil memandang bulan.",
        targetHanzi = "中秋节 晚上全家 人坐在院子 里边吃 月饼边赏 月亮",
        targetPinyin = "Zhōngqiūjié wǎnshangquánjiā rénzuòzàiyuànzi lǐbiānchī yuèbǐngbiānshǎng yuèliang",
        wordChips = listOf("晚上全家:wǎnshangquánjiā", "人坐在院子:rénzuòzàiyuànzi", "中秋节:Zhōngqiūjié", "月饼边赏:yuèbǐngbiānshǎng", "月亮:yuèliang", "里边吃:lǐbiānchī"),
        correctAnswer = "中秋节,晚上全家,人坐在院子,里边吃,月饼边赏,月亮",
        audioToSpeak = "中秋节晚上全家人坐在院子里边吃月饼边赏月亮。"
    )
)
