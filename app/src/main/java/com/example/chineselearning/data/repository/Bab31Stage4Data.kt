package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 4: Wanita, Pemuda & Pemudi
 * Kosakata: 女人 (nǚrén), 男生 (nánshēng), 女生 (nǚshēng)
 */

val bab31Stage4Part1Exercises = listOf(
    Exercise(
        id = "u31_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们班女生很多",
        targetPinyin = "Wǒmen bān nǚshēng hěn duō",
        targetTranslation = "Di kelas kami siswi perempuannya banyak.",
        dialogueSpeakerText = "男生们爱踢足球",
        dialogueSpeakerPinyin = "Nánshēng men ài tī zúqiú",
        dialogueBlankIsFirst = true,
        wordChips = listOf("班:bān", "多:duō", "女生:nǚshēng", "很:hěn", "我们:Wǒmen"),
        correctAnswer = "我们,班,女生,很,多",
        audioToSpeak = "我们班女生很多。"
    ),
    Exercise(
        id = "u31_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "男生们爱踢足球",
        targetPinyin = "Nánshēng men ài tī zúqiú",
        targetTranslation = "Para siswa laki-laki suka main sepak bola.",
        dialogueSpeakerText = "我们班女生很多",
        dialogueSpeakerPinyin = "Wǒmen bān nǚshēng hěn duō",
        dialogueBlankIsFirst = false,
        wordChips = listOf("爱:ài", "们:men", "男生:Nánshēng", "踢:tī", "足球:zúqiú"),
        correctAnswer = "男生,们,爱,踢,足球",
        audioToSpeak = "男生们爱踢足球。"
    ),
    Exercise(
        id = "u31_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们班女生很多",
        targetPinyin = "Wǒmen bān nǚshēng hěn duō",
        targetTranslation = "Di kelas kami siswi perempuannya banyak.",
        sentenceWithBlank = "____ 班 女生 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "多:duō", "班:bān", "女生:nǚshēng"),
        correctAnswer = "我们,多",
        audioToSpeak = "我们班女生很多。"
    ),
    Exercise(
        id = "u31_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "男生们爱踢足球",
        targetPinyin = "Nánshēng men ài tī zúqiú",
        targetTranslation = "Para siswa laki-laki suka main sepak bola.",
        sentenceWithBlank = "____ 们 爱 踢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("男生:Nánshēng", "足球:zúqiú", "爱:ài", "们:men"),
        correctAnswer = "男生,足球",
        audioToSpeak = "男生们爱踢足球。"
    ),
    Exercise(
        id = "u31_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女人",
        targetPinyin = "nǚrén",
        targetTranslation = "wanita",
        correctAnswer = "wanita",
        audioToSpeak = "女人",
        pictureOptions = listOf(
            PictureOption("u31_s4_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u31_s4_p1_p1_1", "wanita", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u31_s4_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u31_s4_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u31_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男生",
        targetPinyin = "nánshēng",
        targetTranslation = "siswa/pemuda laki-laki",
        correctAnswer = "siswa/pemuda laki-laki",
        audioToSpeak = "男生",
        pictureOptions = listOf(
            PictureOption("u31_s4_p1_p2_1", "siswa/pemuda laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u31_s4_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u31_s4_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u31_s4_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u31_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s4_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u31_s4_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u31_s4_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u31_s4_p1_q3_pc1_opt3", "pasangan hidup", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u31_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s4_p1_q3_pc2_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u31_s4_p1_q3_pc2_opt3", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s4_p1_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u31_s4_p1_q3_pc2_opt2", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u31_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p1_q3_1", "女人", "nǚrén", "wanita"),
            MatchPairItem("u31_s4_p1_q3_2", "男生", "nánshēng", "siswa/pemuda laki-laki"),
            MatchPairItem("u31_s4_p1_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s4_p1_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wanita",
        sentenceWithBlank = "女人 (________)",
        targetHanzi = "女人",
        targetPinyin = "nǚrén",
        correctAnswer = "nvren",
        keyboardKeys = listOf("n", "v", "r", "e", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "女人"
    ),
    Exercise(
        id = "u31_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siswa/pemuda laki-laki",
        sentenceWithBlank = "男生 (________)",
        targetHanzi = "男生",
        targetPinyin = "nánshēng",
        correctAnswer = "nansheng",
        keyboardKeys = listOf("n", "a", "s", "h", "e", "g", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "男生"
    ),
    Exercise(
        id = "u31_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班 女生 很 多",
        targetPinyin = "Wǒmen bān nǚshēng hěn duō",
        targetTranslation = "Di kelas kami siswi perempuannya banyak.",
        options = listOf(
            "Di kelas kami siswi perempuannya banyak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di kelas kami siswi perempuannya banyak.",
        audioToSpeak = "我们班女生很多。"
    ),
    Exercise(
        id = "u31_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "男生 们 爱 踢 足球",
        targetPinyin = "Nánshēng men ài tī zúqiú",
        targetTranslation = "Para siswa laki-laki suka main sepak bola.",
        options = listOf(
            "Para siswa laki-laki suka main sepak bola.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Para siswa laki-laki suka main sepak bola.",
        audioToSpeak = "男生们爱踢足球。"
    ),
    Exercise(
        id = "u31_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 班 女生 很 多",
        targetPinyin = "Wǒmen bān nǚshēng hěn duō",
        targetTranslation = "Di kelas kami siswi perempuannya banyak.",
        sentenceWithBlank = "Arti dari 「女人」 adalah ________.",
        options = listOf("pasangan hidup", "suami istri", "menikah", "wanita"),
        correctAnswer = "wanita",
        audioToSpeak = "我们班女生很多。"
    ),
    Exercise(
        id = "u31_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kelas kami siswi perempuannya banyak.",
        targetHanzi = "我们 班 女生 很 多",
        targetPinyin = "Wǒmen bān nǚshēng hěn duō",
        wordChips = listOf("班:bān", "多:duō", "女生:nǚshēng", "很:hěn", "我们:Wǒmen"),
        correctAnswer = "我们,班,女生,很,多",
        illustrationRes = 0,
        audioToSpeak = "我们班女生很多。"
    ),
    Exercise(
        id = "u31_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Para siswa laki-laki suka main sepak bola.",
        targetHanzi = "男生 们 爱 踢 足球",
        targetPinyin = "Nánshēng men ài tī zúqiú",
        wordChips = listOf("爱:ài", "们:men", "男生:Nánshēng", "踢:tī", "足球:zúqiú"),
        correctAnswer = "男生,们,爱,踢,足球",
        audioToSpeak = "男生们爱踢足球。"
    )
)

val bab31Stage4Part2Exercises = listOf(
    Exercise(
        id = "u31_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男生",
        targetPinyin = "nánshēng",
        targetTranslation = "siswa/pemuda laki-laki",
        correctAnswer = "siswa/pemuda laki-laki",
        audioToSpeak = "男生",
        pictureOptions = listOf(
            PictureOption("u31_s4_p2_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u31_s4_p2_p1_1", "siswa/pemuda laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u31_s4_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u31_s4_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u31_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女生",
        targetPinyin = "nǚshēng",
        targetTranslation = "siswi/pemudi perempuan",
        correctAnswer = "siswi/pemudi perempuan",
        audioToSpeak = "女生",
        pictureOptions = listOf(
            PictureOption("u31_s4_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u31_s4_p2_p2_1", "siswi/pemudi perempuan", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u31_s4_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u31_s4_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u31_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s4_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u31_s4_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u31_s4_p2_q3_pc1_opt4", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s4_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u31_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s4_p2_q3_pc2_opt4", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s4_p2_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u31_s4_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u31_s4_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u31_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p2_q3_1", "男生", "nánshēng", "siswa/pemuda laki-laki"),
            MatchPairItem("u31_s4_p2_q3_2", "女生", "nǚshēng", "siswi/pemudi perempuan"),
            MatchPairItem("u31_s4_p2_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s4_p2_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siswa/pemuda laki-laki",
        sentenceWithBlank = "男生 (________)",
        targetHanzi = "男生",
        targetPinyin = "nánshēng",
        correctAnswer = "nansheng",
        keyboardKeys = listOf("n", "a", "s", "h", "e", "g", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "男生"
    ),
    Exercise(
        id = "u31_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siswi/pemudi perempuan",
        sentenceWithBlank = "女生 (________)",
        targetHanzi = "女生",
        targetPinyin = "nǚshēng",
        correctAnswer = "nvsheng",
        keyboardKeys = listOf("n", "v", "s", "h", "e", "g", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "女生"
    ),
    Exercise(
        id = "u31_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 独立 自信的 女人是 我们的 榜样",
        targetPinyin = "Zhèwèi dúlì zìxìnde nǚrénshì wǒmende bǎngyàng",
        targetTranslation = "Wanita mandiri dan percaya diri ini adalah teladan kami.",
        options = listOf(
            "Wanita mandiri dan percaya diri ini adalah teladan kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Wanita mandiri dan percaya diri ini adalah teladan kami.",
        audioToSpeak = "这位独立自信的女人是我们的榜样。"
    ),
    Exercise(
        id = "u31_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动会 上男生 女生都 表现得 非常 出色",
        targetPinyin = "Yùndònghuì shàngnánshēng nǚshēngdōu biǎoxiànde fēicháng chūsè",
        targetTranslation = "Di pekan olahraga para pemuda dan pemudi tampil luar biasa.",
        options = listOf(
            "Di pekan olahraga para pemuda dan pemudi tampil luar biasa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pekan olahraga para pemuda dan pemudi tampil luar biasa.",
        audioToSpeak = "运动会上男生女生都表现得非常出色。"
    ),
    Exercise(
        id = "u31_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位 独立 自信的 女人是 我们的 榜样",
        targetPinyin = "Zhèwèi dúlì zìxìnde nǚrénshì wǒmende bǎngyàng",
        targetTranslation = "Wanita mandiri dan percaya diri ini adalah teladan kami.",
        sentenceWithBlank = "Arti dari 「男生」 adalah ________.",
        options = listOf("suami istri", "siswa", "menikah", "pasangan hidup"),
        correctAnswer = "siswa",
        audioToSpeak = "这位独立自信的女人是我们的榜样。"
    ),
    Exercise(
        id = "u31_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wanita mandiri dan percaya diri ini adalah teladan kami.",
        targetHanzi = "这位 独立 自信的 女人是 我们的 榜样",
        targetPinyin = "Zhèwèi dúlì zìxìnde nǚrénshì wǒmende bǎngyàng",
        wordChips = listOf("女人是:nǚrénshì", "榜样:bǎngyàng", "我们的:wǒmende", "自信的:zìxìnde", "这位:Zhèwèi", "独立:dúlì"),
        correctAnswer = "这位,独立,自信的,女人是,我们的,榜样",
        illustrationRes = 0,
        audioToSpeak = "这位独立自信的女人是我们的榜样。"
    ),
    Exercise(
        id = "u31_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di pekan olahraga para pemuda dan pemudi tampil luar biasa.",
        targetHanzi = "运动会 上男生 女生都 表现得 非常 出色",
        targetPinyin = "Yùndònghuì shàngnánshēng nǚshēngdōu biǎoxiànde fēicháng chūsè",
        wordChips = listOf("非常:fēicháng", "出色:chūsè", "上男生:shàngnánshēng", "表现得:biǎoxiànde", "运动会:Yùndònghuì", "女生都:nǚshēngdōu"),
        correctAnswer = "运动会,上男生,女生都,表现得,非常,出色",
        audioToSpeak = "运动会上男生女生都表现得非常出色。"
    )
)
