package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 251 - Stage 1: Warga Negara, Demokrasi & Setara
 * Kosakata: 公民 (gōngmín), 民主 (mínzhǔ), 平等 (píngděng)
 */

val bab251Stage1Part1Exercises = listOf(
    Exercise(
        id = "u251_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爱护公共环境是每个公民的责任",
        targetPinyin = "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn",
        targetTranslation = "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.",
        dialogueSpeakerText = "我们团队讨论问题的气氛非常民主",
        dialogueSpeakerPinyin = "Wǒmen tuánduì tǎolùn wèntí de qìfēn fēicháng mínzhǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公民:gōngmín", "环境:huánjìng", "责任:zérèn", "爱护:Àihù", "公共:gōnggòng", "是:shì", "每个:měigè", "的:de"),
        correctAnswer = "爱护,公共,环境,是,每个,公民,的,责任",
        audioToSpeak = "爱护公共环境是每个公民的责任。"
    ),
    Exercise(
        id = "u251_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们团队讨论问题的气氛非常民主",
        targetPinyin = "Wǒmen tuánduì tǎolùn wèntí de qìfēn fēicháng mínzhǔ",
        targetTranslation = "Suasana diskusi tim kami sangat demokratis.",
        dialogueSpeakerText = "爱护公共环境是每个公民的责任",
        dialogueSpeakerPinyin = "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("团队:tuánduì", "的:de", "我们:Wǒmen", "气氛:qìfēn", "民主:mínzhǔ", "讨论:tǎolùn", "问题:wèntí", "非常:fēicháng"),
        correctAnswer = "我们,团队,讨论,问题,的,气氛,非常,民主",
        audioToSpeak = "我们团队讨论问题的气氛非常民主。"
    ),
    Exercise(
        id = "u251_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爱护公共环境是每个公民的责任",
        targetPinyin = "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn",
        targetTranslation = "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.",
        sentenceWithBlank = "____ 公共 环境 是 每个 公民 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爱护:Àihù", "责任:zérèn", "公民:gōngmín", "环境:huánjìng"),
        correctAnswer = "爱护,责任",
        audioToSpeak = "爱护公共环境是每个公民的责任。"
    ),
    Exercise(
        id = "u251_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们团队讨论问题的气氛非常民主",
        targetPinyin = "Wǒmen tuánduì tǎolùn wèntí de qìfēn fēicháng mínzhǔ",
        targetTranslation = "Suasana diskusi tim kami sangat demokratis.",
        sentenceWithBlank = "____ 团队 讨论 问题 的 气氛 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "民主:mínzhǔ", "团队:tuánduì", "的:de"),
        correctAnswer = "我们,民主",
        audioToSpeak = "我们团队讨论问题的气氛非常民主。"
    ),
    Exercise(
        id = "u251_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s1_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u251_s1_p1_p1_1", "warga negara", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u251_s1_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u251_s1_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u251_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s1_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u251_s1_p1_p2_1", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s1_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u251_s1_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u251_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平等",
        targetPinyin = "píngděng",
        targetTranslation = "setara",
        correctAnswer = "setara",
        audioToSpeak = "平等",
        pictureOptions = listOf(
            PictureOption("u251_s1_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u251_s1_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u251_s1_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u251_s1_p1_q3_pc1_opt3", "setara", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u251_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当选",
        targetPinyin = "dāngxuǎn",
        targetTranslation = "terpilih",
        correctAnswer = "terpilih",
        audioToSpeak = "当选",
        pictureOptions = listOf(
            PictureOption("u251_s1_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u251_s1_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u251_s1_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u251_s1_p1_q3_pc2_opt3", "terpilih", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u251_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s1_p1_q3_1", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s1_p1_q3_2", "民主", "mínzhǔ", "demokrasi"),
            MatchPairItem("u251_s1_p1_q3_3", "平等", "píngděng", "setara"),
            MatchPairItem("u251_s1_p1_q3_4", "当选", "dāngxuǎn", "terpilih")
        )
    ),
    Exercise(
        id = "u251_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warga negara",
        sentenceWithBlank = "公民 (________)",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        correctAnswer = "gongmin",
        keyboardKeys = listOf("g", "o", "n", "m", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "公民"
    ),
    Exercise(
        id = "u251_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demokrasi",
        sentenceWithBlank = "民主 (________)",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        correctAnswer = "minzhu",
        keyboardKeys = listOf("m", "i", "n", "z", "h", "u", "a", "e", "o", "b", "d", "g"),
        audioToSpeak = "民主"
    ),
    Exercise(
        id = "u251_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爱护 公共 环境 是 每个 公民 的 责任",
        targetPinyin = "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn",
        targetTranslation = "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.",
        options = listOf(
            "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.",
        audioToSpeak = "爱护公共环境是每个公民的责任。"
    ),
    Exercise(
        id = "u251_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 团队 讨论 问题 的 气氛 非常 民主",
        targetPinyin = "Wǒmen tuánduì tǎolùn wèntí de qìfēn fēicháng mínzhǔ",
        targetTranslation = "Suasana diskusi tim kami sangat demokratis.",
        options = listOf(
            "Suasana diskusi tim kami sangat demokratis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suasana diskusi tim kami sangat demokratis.",
        audioToSpeak = "我们团队讨论问题的气氛非常民主。"
    ),
    Exercise(
        id = "u251_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爱护 公共 环境 是 每个 公民 的 责任",
        targetPinyin = "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn",
        targetTranslation = "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.",
        sentenceWithBlank = "Menjaga lingkungan umum adalah tanggung jawab setiap ________.",
        options = listOf("setara", "demokrasi", "terpilih", "warga negara"),
        correctAnswer = "warga negara",
        audioToSpeak = "爱护公共环境是每个公民的责任。"
    ),
    Exercise(
        id = "u251_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.",
        targetHanzi = "爱护 公共 环境 是 每个 公民 的 责任",
        targetPinyin = "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn",
        wordChips = listOf("公民:gōngmín", "环境:huánjìng", "责任:zérèn", "爱护:Àihù", "公共:gōnggòng", "是:shì", "每个:měigè", "的:de"),
        correctAnswer = "爱护,公共,环境,是,每个,公民,的,责任",
        illustrationRes = 0,
        audioToSpeak = "爱护公共环境是每个公民的责任。"
    ),
    Exercise(
        id = "u251_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Suasana diskusi tim kami sangat demokratis.",
        targetHanzi = "我们 团队 讨论 问题 的 气氛 非常 民主",
        targetPinyin = "Wǒmen tuánduì tǎolùn wèntí de qìfēn fēicháng mínzhǔ",
        wordChips = listOf("团队:tuánduì", "的:de", "我们:Wǒmen", "气氛:qìfēn", "民主:mínzhǔ", "讨论:tǎolùn", "问题:wèntí", "非常:fēicháng"),
        correctAnswer = "我们,团队,讨论,问题,的,气氛,非常,民主",
        audioToSpeak = "我们团队讨论问题的气氛非常民主。"
    )
)

val bab251Stage1Part2Exercises = listOf(
    Exercise(
        id = "u251_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s1_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u251_s1_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u251_s1_p2_p1_1", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s1_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u251_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平等",
        targetPinyin = "píngděng",
        targetTranslation = "setara",
        correctAnswer = "setara",
        audioToSpeak = "平等",
        pictureOptions = listOf(
            PictureOption("u251_s1_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u251_s1_p2_p2_1", "setara", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u251_s1_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u251_s1_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u251_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s1_p2_q3_pc1_opt1", "warga negara", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u251_s1_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u251_s1_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u251_s1_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u251_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当选",
        targetPinyin = "dāngxuǎn",
        targetTranslation = "terpilih",
        correctAnswer = "terpilih",
        audioToSpeak = "当选",
        pictureOptions = listOf(
            PictureOption("u251_s1_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u251_s1_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u251_s1_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u251_s1_p2_q3_pc2_opt1", "terpilih", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u251_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s1_p2_q3_1", "民主", "mínzhǔ", "demokrasi"),
            MatchPairItem("u251_s1_p2_q3_2", "平等", "píngděng", "setara"),
            MatchPairItem("u251_s1_p2_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s1_p2_q3_4", "当选", "dāngxuǎn", "terpilih")
        )
    ),
    Exercise(
        id = "u251_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demokrasi",
        sentenceWithBlank = "民主 (________)",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        correctAnswer = "minzhu",
        keyboardKeys = listOf("m", "i", "n", "z", "h", "u", "a", "e", "o", "b", "d", "g"),
        audioToSpeak = "民主"
    ),
    Exercise(
        id = "u251_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setara",
        sentenceWithBlank = "平等 (________)",
        targetHanzi = "平等",
        targetPinyin = "píngděng",
        correctAnswer = "pingdeng",
        keyboardKeys = listOf("p", "i", "n", "g", "d", "e", "a", "o", "u", "b", "h", "j"),
        audioToSpeak = "平等"
    ),
    Exercise(
        id = "u251_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 之间 应该 互相 尊重 平等 相处",
        targetPinyin = "Péngyou zhījiān yīnggāi hùxiāng zūnzhòng píngděng xiāngchǔ",
        targetTranslation = "Antarteman harus saling menghormati dan bergaul setara.",
        options = listOf(
            "Antarteman harus saling menghormati dan bergaul setara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Antarteman harus saling menghormati dan bergaul setara.",
        audioToSpeak = "朋友之间应该互相尊重平等相处。"
    ),
    Exercise(
        id = "u251_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 人 都 享有 平等 的 受教育 机会",
        targetPinyin = "Měigè rén dōu xiǎngyǒu píngděng de shòujiàoyù jīhuì",
        targetTranslation = "Setiap orang memiliki kesempatan pendidikan yang setara.",
        options = listOf(
            "Setiap orang memiliki kesempatan pendidikan yang setara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap orang memiliki kesempatan pendidikan yang setara.",
        audioToSpeak = "每个人都享有平等的受教育机会。"
    ),
    Exercise(
        id = "u251_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "朋友 之间 应该 互相 尊重 平等 相处",
        targetPinyin = "Péngyou zhījiān yīnggāi hùxiāng zūnzhòng píngděng xiāngchǔ",
        targetTranslation = "Antarteman harus saling menghormati dan bergaul setara.",
        sentenceWithBlank = "Arti dari 「民主」 adalah ________.",
        options = listOf("warga negara", "demokrasi", "terpilih", "setara"),
        correctAnswer = "demokrasi",
        audioToSpeak = "朋友之间应该互相尊重平等相处。"
    ),
    Exercise(
        id = "u251_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Antarteman harus saling menghormati dan bergaul setara.",
        targetHanzi = "朋友 之间 应该 互相 尊重 平等 相处",
        targetPinyin = "Péngyou zhījiān yīnggāi hùxiāng zūnzhòng píngděng xiāngchǔ",
        wordChips = listOf("互相:hùxiāng", "应该:yīnggāi", "相处:xiāngchǔ", "之间:zhījiān", "朋友:Péngyou", "平等:píngděng", "尊重:zūnzhòng"),
        correctAnswer = "朋友,之间,应该,互相,尊重,平等,相处",
        illustrationRes = 0,
        audioToSpeak = "朋友之间应该互相尊重平等相处。"
    ),
    Exercise(
        id = "u251_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap orang memiliki kesempatan pendidikan yang setara.",
        targetHanzi = "每个 人 都 享有 平等 的 受教育 机会",
        targetPinyin = "Měigè rén dōu xiǎngyǒu píngděng de shòujiàoyù jīhuì",
        wordChips = listOf("都:dōu", "受教育:shòujiàoyù", "平等:píngděng", "享有:xiǎngyǒu", "每个:Měigè", "人:rén", "的:de", "机会:jīhuì"),
        correctAnswer = "每个,人,都,享有,平等,的,受教育,机会",
        audioToSpeak = "每个人都享有平等的受教育机会。"
    )
)
