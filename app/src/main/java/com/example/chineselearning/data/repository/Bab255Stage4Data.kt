package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 255 - Stage 4: Masyarakat, Massa & Umum
 * Kosakata: 民众 (mínzhòng), 群众 (qúnzhòng), 公 (gōng)
 */

val bab255Stage4Part1Exercises = listOf(
    Exercise(
        id = "u255_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末广场上聚集了很多散步的民众",
        targetPinyin = "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng",
        targetTranslation = "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.",
        dialogueSpeakerText = "热心群众一起帮忙把摔倒老人扶起来",
        dialogueSpeakerPinyin = "Rèxīn qúnzhòng yìqǐ bāngmáng bǎ shuāidǎo lǎorén fúqǐlái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("聚集:jùjí", "的:de", "广场上:guǎngchǎngshàng", "周末:Zhōumò", "了:le", "民众:mínzhòng", "很多:hěnduō", "散步:sànbù"),
        correctAnswer = "周末,广场上,聚集,了,很多,散步,的,民众",
        audioToSpeak = "周末广场上聚集了很多散步的民众。"
    ),
    Exercise(
        id = "u255_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "热心群众一起帮忙把摔倒老人扶起来",
        targetPinyin = "Rèxīn qúnzhòng yìqǐ bāngmáng bǎ shuāidǎo lǎorén fúqǐlái",
        targetTranslation = "Warga yang peduli bersama-sama membantu lansia yang terjatuh.",
        dialogueSpeakerText = "周末广场上聚集了很多散步的民众",
        dialogueSpeakerPinyin = "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("热心:Rèxīn", "群众:qúnzhòng", "一起:yìqǐ", "把:bǎ", "帮忙:bāngmáng", "扶起来:fúqǐlái", "摔倒:shuāidǎo", "老人:lǎorén"),
        correctAnswer = "热心,群众,一起,帮忙,把,摔倒,老人,扶起来",
        audioToSpeak = "热心群众一起帮忙把摔倒老人扶起来。"
    ),
    Exercise(
        id = "u255_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末广场上聚集了很多散步的民众",
        targetPinyin = "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng",
        targetTranslation = "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.",
        sentenceWithBlank = "____ 广场上 聚集 了 很多 散步 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "民众:mínzhòng", "聚集:jùjí", "的:de"),
        correctAnswer = "周末,民众",
        audioToSpeak = "周末广场上聚集了很多散步的民众。"
    ),
    Exercise(
        id = "u255_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "热心群众一起帮忙把摔倒老人扶起来",
        targetPinyin = "Rèxīn qúnzhòng yìqǐ bāngmáng bǎ shuāidǎo lǎorén fúqǐlái",
        targetTranslation = "Warga yang peduli bersama-sama membantu lansia yang terjatuh.",
        sentenceWithBlank = "____ 群众 一起 帮忙 把 摔倒 老人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("热心:Rèxīn", "扶起来:fúqǐlái", "群众:qúnzhòng", "一起:yìqǐ"),
        correctAnswer = "热心,扶起来",
        audioToSpeak = "热心群众一起帮忙把摔倒老人扶起来。"
    ),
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
            PictureOption("u255_s4_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s4_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u255_s4_p1_p1_1", "rakyat / warga", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u255_s4_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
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
            PictureOption("u255_s4_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s4_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u255_s4_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u255_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s4_p1_q3_pc1_opt4", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u255_s4_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u255_s4_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u255_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s4_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u255_s4_p1_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u255_s4_p1_q3_pc2_opt1", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s4_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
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
        sentenceWithBlank = "Arti dari 「民众」 adalah ________.",
        options = listOf("rakyat", "multimedia", "media baru", "penyiar"),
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
        wordChips = listOf("聚集:jùjí", "的:de", "广场上:guǎngchǎngshàng", "周末:Zhōumò", "了:le", "民众:mínzhòng", "很多:hěnduō", "散步:sànbù"),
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
        wordChips = listOf("热心:Rèxīn", "群众:qúnzhòng", "一起:yìqǐ", "把:bǎ", "帮忙:bāngmáng", "扶起来:fúqǐlái", "摔倒:shuāidǎo", "老人:lǎorén"),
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
            PictureOption("u255_s4_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s4_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u255_s4_p2_p1_1", "massa / masyarakat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u255_s4_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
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
        id = "u255_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u255_s4_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u255_s4_p2_q3_pc1_opt1", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s4_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u255_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s4_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u255_s4_p2_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u255_s4_p2_q3_pc2_opt1", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s4_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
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
        sentenceWithBlank = "Arti dari 「群众」 adalah ________.",
        options = listOf("penyiar", "massa", "media baru", "multimedia"),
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
        wordChips = listOf("公平:gōngpíng", "公:gōng", "事务:shìwù", "团队:tuánduì", "处理:Chǔlǐ", "一定要:yídìngyào", "正:zhèng", "做到:zuòdào"),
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
        wordChips = listOf("这项:Zhèxiàng", "受到:shòudào", "便民:biànmín", "好评:hǎopíng", "广大:guǎngdà", "一致:yízhì", "民众:mínzhòng", "服务:fúwù"),
        correctAnswer = "这项,便民,服务,受到,广大,民众,一致,好评",
        audioToSpeak = "这项便民服务受到广大民众一致好评。"
    )
)
