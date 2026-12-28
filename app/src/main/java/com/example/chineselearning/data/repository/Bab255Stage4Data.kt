package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 255 - Stage 4: Masyarakat, Massa & Umum
 * Kosakata: 民众 (mínzhòng), 群众 (qúnzhòng), 公 (gōng)
 */

val bab255Stage4Part1Exercises = listOf(
    Exercise(
        id = "u255_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民众",
        targetPinyin = "mínzhòng",
        targetTranslation = "rakyat / warga",
        correctAnswer = "rakyat / warga",
        audioToSpeak = "民众",
        pictureOptions = listOf(
            PictureOption("u255_s4_p1_p1_1", "rakyat / warga", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u255_s4_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s4_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u255_s4_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u255_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "群众",
        targetPinyin = "qúnzhòng",
        targetTranslation = "massa / masyarakat",
        correctAnswer = "massa / masyarakat",
        audioToSpeak = "群众",
        pictureOptions = listOf(
            PictureOption("u255_s4_p1_p2_1", "massa / masyarakat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u255_s4_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s4_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u255_s4_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u255_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s4_p1_q3_1", "民众", "mínzhòng", "rakyat / warga"),
            MatchPairItem("u255_s4_p1_q3_2", "群众", "qúnzhòng", "massa / masyarakat"),
            MatchPairItem("u255_s4_p1_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s4_p1_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rakyat / warga",
        sentenceWithBlank = "民众 (________)",
        targetHanzi = "民众",
        targetPinyin = "mínzhòng",
        correctAnswer = "minzhong",
        keyboardKeys = listOf("m", "i", "n", "z", "h", "o", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "民众"
    ),
    Exercise(
        id = "u255_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "massa / masyarakat",
        sentenceWithBlank = "群众 (________)",
        targetHanzi = "群众",
        targetPinyin = "qúnzhòng",
        correctAnswer = "qunzhong",
        keyboardKeys = listOf("q", "u", "n", "z", "h", "o", "g", "a", "e", "i", "b", "d"),
        audioToSpeak = "群众"
    ),
    Exercise(
        id = "u255_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 广场上 聚集 了 很多 散步 的 民众",
        targetPinyin = "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng",
        targetTranslation = "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.",
        options = listOf(
            "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.",
        audioToSpeak = "周末广场上聚集了很多散步的民众。"
    ),
    Exercise(
        id = "u255_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "热心 群众 一起 帮忙 把 摔倒 老人 扶起来",
        targetPinyin = "Rèxīn qúnzhòng yìqǐ bāngmáng bǎ shuāidǎo lǎorén fúqǐlái",
        targetTranslation = "Warga yang peduli bersama-sama membantu lansia yang terjatuh.",
        options = listOf(
            "Warga yang peduli bersama-sama membantu lansia yang terjatuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Warga yang peduli bersama-sama membantu lansia yang terjatuh.",
        audioToSpeak = "热心群众一起帮忙把摔倒老人扶起来。"
    ),
    Exercise(
        id = "u255_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 广场上 聚集 了 很多 散步 的 民众",
        targetPinyin = "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng",
        targetTranslation = "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.",
        sentenceWithBlank = "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai. (arti 民众 = ________)",
        options = listOf("rakyat", "media baru", "multimedia", "penyiar"),
        correctAnswer = "rakyat",
        audioToSpeak = "周末广场上聚集了很多散步的民众。"
    ),
    Exercise(
        id = "u255_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.",
        targetHanzi = "周末 广场上 聚集 了 很多 散步 的 民众",
        targetPinyin = "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng",
        wordChips = listOf("周末:Zhōumò", "广场上:guǎngchǎngshàng", "聚集:jùjí", "了:le", "很多:hěnduō", "散步:sànbù", "的:de", "民众:mínzhòng"),
        correctAnswer = "周末,广场上,聚集,了,很多,散步,的,民众",
        illustrationRes = 0,
        audioToSpeak = "周末广场上聚集了很多散步的民众。"
    ),
    Exercise(
        id = "u255_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Warga yang peduli bersama-sama membantu lansia yang terjatuh.",
        targetHanzi = "热心 群众 一起 帮忙 把 摔倒 老人 扶起来",
        targetPinyin = "Rèxīn qúnzhòng yìqǐ bāngmáng bǎ shuāidǎo lǎorén fúqǐlái",
        wordChips = listOf("热心:Rèxīn", "群众:qúnzhòng", "一起:yìqǐ", "帮忙:bāngmáng", "把:bǎ", "摔倒:shuāidǎo", "老人:lǎorén", "扶起来:fúqǐlái"),
        correctAnswer = "热心,群众,一起,帮忙,把,摔倒,老人,扶起来",
        audioToSpeak = "热心群众一起帮忙把摔倒老人扶起来。"
    )
)

val bab255Stage4Part2Exercises = listOf(
    Exercise(
        id = "u255_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "群众",
        targetPinyin = "qúnzhòng",
        targetTranslation = "massa / masyarakat",
        correctAnswer = "massa / masyarakat",
        audioToSpeak = "群众",
        pictureOptions = listOf(
            PictureOption("u255_s4_p2_p1_1", "massa / masyarakat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u255_s4_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s4_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u255_s4_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u255_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公",
        targetPinyin = "gōng",
        targetTranslation = "publik / adil",
        correctAnswer = "publik / adil",
        audioToSpeak = "公",
        pictureOptions = listOf(
            PictureOption("u255_s4_p2_p2_1", "publik / adil", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u255_s4_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u255_s4_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u255_s4_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u255_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s4_p2_q3_1", "群众", "qúnzhòng", "massa / masyarakat"),
            MatchPairItem("u255_s4_p2_q3_2", "公", "gōng", "publik / adil"),
            MatchPairItem("u255_s4_p2_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s4_p2_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "massa / masyarakat",
        sentenceWithBlank = "群众 (________)",
        targetHanzi = "群众",
        targetPinyin = "qúnzhòng",
        correctAnswer = "qunzhong",
        keyboardKeys = listOf("q", "u", "n", "z", "h", "o", "g", "a", "e", "i", "b", "d"),
        audioToSpeak = "群众"
    ),
    Exercise(
        id = "u255_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "publik / adil",
        sentenceWithBlank = "公 (________)",
        targetHanzi = "公",
        targetPinyin = "gōng",
        correctAnswer = "gong",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "公"
    ),
    Exercise(
        id = "u255_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "处理 团队 事务 一定要 做到 公平 公 正",
        targetPinyin = "Chǔlǐ tuánduì shìwù yídìngyào zuòdào gōngpíng gōng zhèng",
        targetTranslation = "Menangani urusan tim harus dilakukan secara adil dan objektif.",
        options = listOf(
            "Menangani urusan tim harus dilakukan secara adil dan objektif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menangani urusan tim harus dilakukan secara adil dan objektif.",
        audioToSpeak = "处理团队事务一定要做到公平公正。"
    ),
    Exercise(
        id = "u255_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 便民 服务 受到 广大 民众 一致 好评",
        targetPinyin = "Zhèxiàng biànmín fúwù shòudào guǎngdà mínzhòng yízhì hǎopíng",
        targetTranslation = "Layanan publik ini mendapat pujian luas dari masyarakat.",
        options = listOf(
            "Layanan publik ini mendapat pujian luas dari masyarakat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Layanan publik ini mendapat pujian luas dari masyarakat.",
        audioToSpeak = "这项便民服务受到广大民众一致好评。"
    ),
    Exercise(
        id = "u255_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "处理 团队 事务 一定要 做到 公平 公 正",
        targetPinyin = "Chǔlǐ tuánduì shìwù yídìngyào zuòdào gōngpíng gōng zhèng",
        targetTranslation = "Menangani urusan tim harus dilakukan secara adil dan objektif.",
        sentenceWithBlank = "Menangani urusan tim harus dilakukan secara adil dan objektif. (arti 群众 = ________)",
        options = listOf("massa", "media baru", "multimedia", "penyiar"),
        correctAnswer = "massa",
        audioToSpeak = "处理团队事务一定要做到公平公正。"
    ),
    Exercise(
        id = "u255_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menangani urusan tim harus dilakukan secara adil dan objektif.",
        targetHanzi = "处理 团队 事务 一定要 做到 公平 公 正",
        targetPinyin = "Chǔlǐ tuánduì shìwù yídìngyào zuòdào gōngpíng gōng zhèng",
        wordChips = listOf("处理:Chǔlǐ", "团队:tuánduì", "事务:shìwù", "一定要:yídìngyào", "做到:zuòdào", "公平:gōngpíng", "公:gōng", "正:zhèng"),
        correctAnswer = "处理,团队,事务,一定要,做到,公平,公,正",
        illustrationRes = 0,
        audioToSpeak = "处理团队事务一定要做到公平公正。"
    ),
    Exercise(
        id = "u255_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Layanan publik ini mendapat pujian luas dari masyarakat.",
        targetHanzi = "这项 便民 服务 受到 广大 民众 一致 好评",
        targetPinyin = "Zhèxiàng biànmín fúwù shòudào guǎngdà mínzhòng yízhì hǎopíng",
        wordChips = listOf("这项:Zhèxiàng", "便民:biànmín", "服务:fúwù", "受到:shòudào", "广大:guǎngdà", "民众:mínzhòng", "一致:yízhì", "好评:hǎopíng"),
        correctAnswer = "这项,便民,服务,受到,广大,民众,一致,好评",
        audioToSpeak = "这项便民服务受到广大民众一致好评。"
    )
)
