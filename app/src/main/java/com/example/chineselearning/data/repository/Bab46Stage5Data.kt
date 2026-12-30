package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 46 - Stage 5: Mengikuti, Bertahan Gigih & Menambah
 * Kosakata: 参加 (cānjiā), 坚持 (jiānchí), 加 (jiā)
 */

val bab46Stage5Part1Exercises = listOf(
    Exercise(
        id = "u46_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我报名参加了公益长跑",
        targetPinyin = "Wǒbàomíng cānjiā le gōngyì chángpǎo",
        targetTranslation = "Saya mendaftar mengikuti lari jarak jauh amal.",
        dialogueSpeakerText = "只要坚持就一定会进步",
        dialogueSpeakerPinyin = "Zhǐyào jiānchíjiù yídìng huì jìnbù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我报名:Wǒbàomíng", "了:le", "公益:gōngyì", "参加:cānjiā", "长跑:chángpǎo"),
        correctAnswer = "我报名,参加,了,公益,长跑",
        audioToSpeak = "我报名参加了公益长跑。"
    ),
    Exercise(
        id = "u46_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只要坚持就一定会进步",
        targetPinyin = "Zhǐyào jiānchíjiù yídìng huì jìnbù",
        targetTranslation = "Asalkan konsisten pasti akan mengalami kemajuan.",
        dialogueSpeakerText = "我报名参加了公益长跑",
        dialogueSpeakerPinyin = "Wǒbàomíng cānjiā le gōngyì chángpǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("会:huì", "一定:yídìng", "进步:jìnbù", "坚持就:jiānchíjiù", "只要:Zhǐyào"),
        correctAnswer = "只要,坚持就,一定,会,进步",
        audioToSpeak = "只要坚持就一定会进步。"
    ),
    Exercise(
        id = "u46_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我报名参加了公益长跑",
        targetPinyin = "Wǒbàomíng cānjiā le gōngyì chángpǎo",
        targetTranslation = "Saya mendaftar mengikuti lari jarak jauh amal.",
        sentenceWithBlank = "____ 参加 了 公益 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我报名:Wǒbàomíng", "长跑:chángpǎo", "了:le", "公益:gōngyì"),
        correctAnswer = "我报名,长跑",
        audioToSpeak = "我报名参加了公益长跑。"
    ),
    Exercise(
        id = "u46_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只要坚持就一定会进步",
        targetPinyin = "Zhǐyào jiānchíjiù yídìng huì jìnbù",
        targetTranslation = "Asalkan konsisten pasti akan mengalami kemajuan.",
        sentenceWithBlank = "____ 坚持就 一定 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只要:Zhǐyào", "进步:jìnbù", "会:huì", "一定:yídìng"),
        correctAnswer = "只要,进步",
        audioToSpeak = "只要坚持就一定会进步。"
    ),
    Exercise(
        id = "u46_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参加",
        targetPinyin = "cānjiā",
        targetTranslation = "mengikuti / berpartisipasi",
        correctAnswer = "mengikuti / berpartisipasi",
        audioToSpeak = "参加",
        pictureOptions = listOf(
            PictureOption("u46_s5_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u46_s5_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u46_s5_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u46_s5_p1_p1_1", "mengikuti / berpartisipasi", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u46_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚持",
        targetPinyin = "jiānchí",
        targetTranslation = "bertahan gigih / konsisten",
        correctAnswer = "bertahan gigih / konsisten",
        audioToSpeak = "坚持",
        pictureOptions = listOf(
            PictureOption("u46_s5_p1_p2_1", "bertahan gigih / konsisten", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u46_s5_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u46_s5_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u46_s5_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u46_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s5_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u46_s5_p1_q3_pc1_opt1", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s5_p1_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u46_s5_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u46_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s5_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u46_s5_p1_q3_pc2_opt1", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s5_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u46_s5_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u46_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p1_q3_1", "参加", "cānjiā", "mengikuti / berpartisipasi"),
            MatchPairItem("u46_s5_p1_q3_2", "坚持", "jiānchí", "bertahan gigih / konsisten"),
            MatchPairItem("u46_s5_p1_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s5_p1_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikuti / berpartisipasi",
        sentenceWithBlank = "参加 (________)",
        targetHanzi = "参加",
        targetPinyin = "cānjiā",
        correctAnswer = "canjia",
        keyboardKeys = listOf("c", "a", "n", "j", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "参加"
    ),
    Exercise(
        id = "u46_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertahan gigih / konsisten",
        sentenceWithBlank = "坚持 (________)",
        targetHanzi = "坚持",
        targetPinyin = "jiānchí",
        correctAnswer = "jianchi",
        keyboardKeys = listOf("j", "i", "a", "n", "c", "h", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "坚持"
    ),
    Exercise(
        id = "u46_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我报名 参加 了 公益 长跑",
        targetPinyin = "Wǒbàomíng cānjiā le gōngyì chángpǎo",
        targetTranslation = "Saya mendaftar mengikuti lari jarak jauh amal.",
        options = listOf(
            "Saya mendaftar mengikuti lari jarak jauh amal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya mendaftar mengikuti lari jarak jauh amal.",
        audioToSpeak = "我报名参加了公益长跑。"
    ),
    Exercise(
        id = "u46_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 坚持就 一定 会 进步",
        targetPinyin = "Zhǐyào jiānchíjiù yídìng huì jìnbù",
        targetTranslation = "Asalkan konsisten pasti akan mengalami kemajuan.",
        options = listOf(
            "Asalkan konsisten pasti akan mengalami kemajuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asalkan konsisten pasti akan mengalami kemajuan.",
        audioToSpeak = "只要坚持就一定会进步。"
    ),
    Exercise(
        id = "u46_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我报名 参加 了 公益 长跑",
        targetPinyin = "Wǒbàomíng cānjiā le gōngyì chángpǎo",
        targetTranslation = "Saya mendaftar mengikuti lari jarak jauh amal.",
        sentenceWithBlank = "Saya mendaftar ________ lari jarak jauh amal.",
        options = listOf("pertandingan", "mengikuti", "pekan olahraga", "atlet"),
        correctAnswer = "mengikuti",
        audioToSpeak = "我报名参加了公益长跑。"
    ),
    Exercise(
        id = "u46_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mendaftar mengikuti lari jarak jauh amal.",
        targetHanzi = "我报名 参加 了 公益 长跑",
        targetPinyin = "Wǒbàomíng cānjiā le gōngyì chángpǎo",
        wordChips = listOf("我报名:Wǒbàomíng", "了:le", "公益:gōngyì", "参加:cānjiā", "长跑:chángpǎo"),
        correctAnswer = "我报名,参加,了,公益,长跑",
        illustrationRes = 0,
        audioToSpeak = "我报名参加了公益长跑。"
    ),
    Exercise(
        id = "u46_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Asalkan konsisten pasti akan mengalami kemajuan.",
        targetHanzi = "只要 坚持就 一定 会 进步",
        targetPinyin = "Zhǐyào jiānchíjiù yídìng huì jìnbù",
        wordChips = listOf("会:huì", "一定:yídìng", "进步:jìnbù", "坚持就:jiānchíjiù", "只要:Zhǐyào"),
        correctAnswer = "只要,坚持就,一定,会,进步",
        audioToSpeak = "只要坚持就一定会进步。"
    )
)

val bab46Stage5Part2Exercises = listOf(
    Exercise(
        id = "u46_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚持",
        targetPinyin = "jiānchí",
        targetTranslation = "bertahan gigih / konsisten",
        correctAnswer = "bertahan gigih / konsisten",
        audioToSpeak = "坚持",
        pictureOptions = listOf(
            PictureOption("u46_s5_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u46_s5_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u46_s5_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u46_s5_p2_p1_1", "bertahan gigih / konsisten", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u46_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加",
        targetPinyin = "jiā",
        targetTranslation = "menambah / meningkatkan",
        correctAnswer = "menambah / meningkatkan",
        audioToSpeak = "加",
        pictureOptions = listOf(
            PictureOption("u46_s5_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u46_s5_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u46_s5_p2_p2_1", "menambah / meningkatkan", "", R.drawable.art_pos_up, true),
            PictureOption("u46_s5_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u46_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u46_s5_p2_q3_pc1_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u46_s5_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u46_s5_p2_q3_pc1_opt2", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u46_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s5_p2_q3_pc2_opt2", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s5_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s5_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u46_s5_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u46_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p2_q3_1", "坚持", "jiānchí", "bertahan gigih / konsisten"),
            MatchPairItem("u46_s5_p2_q3_2", "加", "jiā", "menambah / meningkatkan"),
            MatchPairItem("u46_s5_p2_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s5_p2_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertahan gigih / konsisten",
        sentenceWithBlank = "坚持 (________)",
        targetHanzi = "坚持",
        targetPinyin = "jiānchí",
        correctAnswer = "jianchi",
        keyboardKeys = listOf("j", "i", "a", "n", "c", "h", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "坚持"
    ),
    Exercise(
        id = "u46_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambah / meningkatkan",
        sentenceWithBlank = "加 (________)",
        targetHanzi = "加",
        targetPinyin = "jiā",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "加"
    ),
    Exercise(
        id = "u46_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "想保持 良好体能 最难的 不是开始 而是每天 坚持下去",
        targetPinyin = "Xiǎngbǎochí liánghǎotǐnéng zuìnánde búshìkāishǐ érshìměitiān jiānchíxiàqù",
        targetTranslation = "Menjaga kebugaran paling sulit bukan memulai, melainkan konsisten setiap hari.",
        options = listOf(
            "Menjaga kebugaran paling sulit bukan memulai, melainkan konsisten setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga kebugaran paling sulit bukan memulai, melainkan konsisten setiap hari.",
        audioToSpeak = "想保持良好体能最难的不是开始而是每天坚持下去。"
    ),
    Exercise(
        id = "u46_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "剧烈运动 后喝温水时 可以稍微加 一点点 盐补充 电解质",
        targetPinyin = "Jùlièyùndòng hòuhēwēnshuǐshí kěyǐshāowēijiā yìdiǎndiǎn yánbǔchōng diànjiězhì",
        targetTranslation = "Setelah olahraga berat, tambahkan sedikit garam di air hangat untuk elektrolit.",
        options = listOf(
            "Setelah olahraga berat, tambahkan sedikit garam di air hangat untuk elektrolit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah olahraga berat, tambahkan sedikit garam di air hangat untuk elektrolit.",
        audioToSpeak = "剧烈运动后喝温水时可以稍微加一点点盐补充电解质。"
    ),
    Exercise(
        id = "u46_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "想保持 良好体能 最难的 不是开始 而是每天 坚持下去",
        targetPinyin = "Xiǎngbǎochí liánghǎotǐnéng zuìnánde búshìkāishǐ érshìměitiān jiānchíxiàqù",
        targetTranslation = "Menjaga kebugaran paling sulit bukan memulai, melainkan konsisten setiap hari.",
        sentenceWithBlank = "Arti dari 「坚持」 adalah ________.",
        options = listOf("pekan olahraga", "bertahan gigih", "atlet", "pertandingan"),
        correctAnswer = "bertahan gigih",
        audioToSpeak = "想保持良好体能最难的不是开始而是每天坚持下去。"
    ),
    Exercise(
        id = "u46_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga kebugaran paling sulit bukan memulai, melainkan konsisten setiap hari.",
        targetHanzi = "想保持 良好体能 最难的 不是开始 而是每天 坚持下去",
        targetPinyin = "Xiǎngbǎochí liánghǎotǐnéng zuìnánde búshìkāishǐ érshìměitiān jiānchíxiàqù",
        wordChips = listOf("坚持下去:jiānchíxiàqù", "良好体能:liánghǎotǐnéng", "最难的:zuìnánde", "不是开始:búshìkāishǐ", "而是每天:érshìměitiān", "想保持:Xiǎngbǎochí"),
        correctAnswer = "想保持,良好体能,最难的,不是开始,而是每天,坚持下去",
        illustrationRes = 0,
        audioToSpeak = "想保持良好体能最难的不是开始而是每天坚持下去。"
    ),
    Exercise(
        id = "u46_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah olahraga berat, tambahkan sedikit garam di air hangat untuk elektrolit.",
        targetHanzi = "剧烈运动 后喝温水时 可以稍微加 一点点 盐补充 电解质",
        targetPinyin = "Jùlièyùndòng hòuhēwēnshuǐshí kěyǐshāowēijiā yìdiǎndiǎn yánbǔchōng diànjiězhì",
        wordChips = listOf("剧烈运动:Jùlièyùndòng", "盐补充:yánbǔchōng", "可以稍微加:kěyǐshāowēijiā", "一点点:yìdiǎndiǎn", "后喝温水时:hòuhēwēnshuǐshí", "电解质:diànjiězhì"),
        correctAnswer = "剧烈运动,后喝温水时,可以稍微加,一点点,盐补充,电解质",
        audioToSpeak = "剧烈运动后喝温水时可以稍微加一点点盐补充电解质。"
    )
)
