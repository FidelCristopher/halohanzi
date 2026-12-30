package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 247 - Stage 2: Adil, Keadilan & Sisi Positif
 * Kosakata: 公正 (gōngzhèng), 正义 (zhèngyì), 正面 (zhèngmiàn)
 */

val bab247Stage2Part1Exercises = listOf(
    Exercise(
        id = "u247_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "裁判的判罚非常公正赢得大家认可",
        targetPinyin = "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě",
        targetTranslation = "Keputusan wasit sangat adil dan diakui semua orang.",
        dialogueSpeakerText = "他是一个充满正义感的好青年",
        dialogueSpeakerPinyin = "Tāshì yígè chōngmǎn zhèngyì gǎn de hǎo qīngnián",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大家:dàjiā", "赢得:yíngdé", "判罚:pànfá", "认可:rènkě", "非常:fēicháng", "公正:gōngzhèng", "的:de", "裁判:Cáipàn"),
        correctAnswer = "裁判,的,判罚,非常,公正,赢得,大家,认可",
        audioToSpeak = "裁判的判罚非常公正赢得大家认可。"
    ),
    Exercise(
        id = "u247_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是一个充满正义感的好青年",
        targetPinyin = "Tāshì yígè chōngmǎn zhèngyì gǎn de hǎo qīngnián",
        targetTranslation = "Dia adalah pemuda baik yang penuh rasa keadilan.",
        dialogueSpeakerText = "裁判的判罚非常公正赢得大家认可",
        dialogueSpeakerPinyin = "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正义:zhèngyì", "一个:yígè", "好:hǎo", "的:de", "他是:Tāshì", "充满:chōngmǎn", "青年:qīngnián", "感:gǎn"),
        correctAnswer = "他是,一个,充满,正义,感,的,好,青年",
        audioToSpeak = "他是一个充满正义感的好青年。"
    ),
    Exercise(
        id = "u247_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "裁判的判罚非常公正赢得大家认可",
        targetPinyin = "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě",
        targetTranslation = "Keputusan wasit sangat adil dan diakui semua orang.",
        sentenceWithBlank = "____ 的 判罚 非常 公正 赢得 大家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("裁判:Cáipàn", "认可:rènkě", "大家:dàjiā", "赢得:yíngdé"),
        correctAnswer = "裁判,认可",
        audioToSpeak = "裁判的判罚非常公正赢得大家认可。"
    ),
    Exercise(
        id = "u247_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是一个充满正义感的好青年",
        targetPinyin = "Tāshì yígè chōngmǎn zhèngyì gǎn de hǎo qīngnián",
        targetTranslation = "Dia adalah pemuda baik yang penuh rasa keadilan.",
        sentenceWithBlank = "____ 一个 充满 正义 感 的 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他是:Tāshì", "青年:qīngnián", "正义:zhèngyì", "一个:yígè"),
        correctAnswer = "他是,青年",
        audioToSpeak = "他是一个充满正义感的好青年。"
    ),
    Exercise(
        id = "u247_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公正",
        targetPinyin = "gōngzhèng",
        targetTranslation = "adil / objektif",
        correctAnswer = "adil / objektif",
        audioToSpeak = "公正",
        pictureOptions = listOf(
            PictureOption("u247_s2_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u247_s2_p1_p1_1", "adil / objektif", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u247_s2_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u247_s2_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u247_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正义",
        targetPinyin = "zhèngyì",
        targetTranslation = "keadilan",
        correctAnswer = "keadilan",
        audioToSpeak = "正义",
        pictureOptions = listOf(
            PictureOption("u247_s2_p1_p2_1", "keadilan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u247_s2_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u247_s2_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u247_s2_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u247_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s2_p1_q3_pc1_opt3", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s2_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u247_s2_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u247_s2_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u247_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s2_p1_q3_pc2_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u247_s2_p1_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u247_s2_p1_q3_pc2_opt3", "arsip / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u247_s2_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u247_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s2_p1_q3_1", "公正", "gōngzhèng", "adil / objektif"),
            MatchPairItem("u247_s2_p1_q3_2", "正义", "zhèngyì", "keadilan"),
            MatchPairItem("u247_s2_p1_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s2_p1_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adil / objektif",
        sentenceWithBlank = "公正 (________)",
        targetHanzi = "公正",
        targetPinyin = "gōngzhèng",
        correctAnswer = "gongzheng",
        keyboardKeys = listOf("g", "o", "n", "z", "h", "e", "a", "i", "u", "b", "d", "j"),
        audioToSpeak = "公正"
    ),
    Exercise(
        id = "u247_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keadilan",
        sentenceWithBlank = "正义 (________)",
        targetHanzi = "正义",
        targetPinyin = "zhèngyì",
        correctAnswer = "zhengyi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "y", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "正义"
    ),
    Exercise(
        id = "u247_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "裁判 的 判罚 非常 公正 赢得 大家 认可",
        targetPinyin = "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě",
        targetTranslation = "Keputusan wasit sangat adil dan diakui semua orang.",
        options = listOf(
            "Keputusan wasit sangat adil dan diakui semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keputusan wasit sangat adil dan diakui semua orang.",
        audioToSpeak = "裁判的判罚非常公正赢得大家认可。"
    ),
    Exercise(
        id = "u247_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他是 一个 充满 正义 感 的 好 青年",
        targetPinyin = "Tāshì yígè chōngmǎn zhèngyì gǎn de hǎo qīngnián",
        targetTranslation = "Dia adalah pemuda baik yang penuh rasa keadilan.",
        options = listOf(
            "Dia adalah pemuda baik yang penuh rasa keadilan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah pemuda baik yang penuh rasa keadilan.",
        audioToSpeak = "他是一个充满正义感的好青年。"
    ),
    Exercise(
        id = "u247_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "裁判 的 判罚 非常 公正 赢得 大家 认可",
        targetPinyin = "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě",
        targetTranslation = "Keputusan wasit sangat adil dan diakui semua orang.",
        sentenceWithBlank = "Keputusan wasit sangat ________ dan diakui semua orang.",
        options = listOf("mengecek", "adil", "arsip", "kasus"),
        correctAnswer = "adil",
        audioToSpeak = "裁判的判罚非常公正赢得大家认可。"
    ),
    Exercise(
        id = "u247_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keputusan wasit sangat adil dan diakui semua orang.",
        targetHanzi = "裁判 的 判罚 非常 公正 赢得 大家 认可",
        targetPinyin = "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě",
        wordChips = listOf("大家:dàjiā", "赢得:yíngdé", "判罚:pànfá", "认可:rènkě", "非常:fēicháng", "公正:gōngzhèng", "的:de", "裁判:Cáipàn"),
        correctAnswer = "裁判,的,判罚,非常,公正,赢得,大家,认可",
        illustrationRes = 0,
        audioToSpeak = "裁判的判罚非常公正赢得大家认可。"
    ),
    Exercise(
        id = "u247_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia adalah pemuda baik yang penuh rasa keadilan.",
        targetHanzi = "他是 一个 充满 正义 感 的 好 青年",
        targetPinyin = "Tāshì yígè chōngmǎn zhèngyì gǎn de hǎo qīngnián",
        wordChips = listOf("正义:zhèngyì", "一个:yígè", "好:hǎo", "的:de", "他是:Tāshì", "充满:chōngmǎn", "青年:qīngnián", "感:gǎn"),
        correctAnswer = "他是,一个,充满,正义,感,的,好,青年",
        audioToSpeak = "他是一个充满正义感的好青年。"
    )
)

val bab247Stage2Part2Exercises = listOf(
    Exercise(
        id = "u247_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正义",
        targetPinyin = "zhèngyì",
        targetTranslation = "keadilan",
        correctAnswer = "keadilan",
        audioToSpeak = "正义",
        pictureOptions = listOf(
            PictureOption("u247_s2_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u247_s2_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u247_s2_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u247_s2_p2_p1_1", "keadilan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u247_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正面",
        targetPinyin = "zhèngmiàn",
        targetTranslation = "bagian depan / positif",
        correctAnswer = "bagian depan / positif",
        audioToSpeak = "正面",
        pictureOptions = listOf(
            PictureOption("u247_s2_p2_p2_1", "bagian depan / positif", "", R.drawable.art_pos_front, true),
            PictureOption("u247_s2_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u247_s2_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u247_s2_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u247_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s2_p2_q3_pc1_opt4", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s2_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u247_s2_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u247_s2_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u247_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s2_p2_q3_pc2_opt1", "arsip / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u247_s2_p2_q3_pc2_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u247_s2_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u247_s2_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u247_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s2_p2_q3_1", "正义", "zhèngyì", "keadilan"),
            MatchPairItem("u247_s2_p2_q3_2", "正面", "zhèngmiàn", "bagian depan / positif"),
            MatchPairItem("u247_s2_p2_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s2_p2_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keadilan",
        sentenceWithBlank = "正义 (________)",
        targetHanzi = "正义",
        targetPinyin = "zhèngyì",
        correctAnswer = "zhengyi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "y", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "正义"
    ),
    Exercise(
        id = "u247_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian depan / positif",
        sentenceWithBlank = "正面 (________)",
        targetHanzi = "正面",
        targetPinyin = "zhèngmiàn",
        correctAnswer = "zhengmian",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "m", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "正面"
    ),
    Exercise(
        id = "u247_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 身份证 的 正面 和 反面 都 复印",
        targetPinyin = "Qǐngbǎ shēnfènzhèng de zhèngmiàn hé fǎnmiàn dōu fùyìn",
        targetTranslation = "Tolong fotokopi sisi depan dan belakang kartu identitas.",
        options = listOf(
            "Tolong fotokopi sisi depan dan belakang kartu identitas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong fotokopi sisi depan dan belakang kartu identitas.",
        audioToSpeak = "请把身份证的正面和反面都复印。"
    ),
    Exercise(
        id = "u247_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该用 正面 积极 的 心态 面对 生活",
        targetPinyin = "Wǒmen yīnggāiyòng zhèngmiàn jījí de xīntài miànduì shēnghuó",
        targetTranslation = "Kita harus menghadapi hidup dengan sikap positif.",
        options = listOf(
            "Kita harus menghadapi hidup dengan sikap positif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita harus menghadapi hidup dengan sikap positif.",
        audioToSpeak = "我们应该用正面积极的心态面对生活。"
    ),
    Exercise(
        id = "u247_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请把 身份证 的 正面 和 反面 都 复印",
        targetPinyin = "Qǐngbǎ shēnfènzhèng de zhèngmiàn hé fǎnmiàn dōu fùyìn",
        targetTranslation = "Tolong fotokopi sisi depan dan belakang kartu identitas.",
        sentenceWithBlank = "Arti dari 「正义」 adalah ________.",
        options = listOf("arsip", "keadilan", "kasus", "mengecek"),
        correctAnswer = "keadilan",
        audioToSpeak = "请把身份证的正面和反面都复印。"
    ),
    Exercise(
        id = "u247_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong fotokopi sisi depan dan belakang kartu identitas.",
        targetHanzi = "请把 身份证 的 正面 和 反面 都 复印",
        targetPinyin = "Qǐngbǎ shēnfènzhèng de zhèngmiàn hé fǎnmiàn dōu fùyìn",
        wordChips = listOf("正面:zhèngmiàn", "反面:fǎnmiàn", "复印:fùyìn", "的:de", "请把:Qǐngbǎ", "都:dōu", "身份证:shēnfènzhèng", "和:hé"),
        correctAnswer = "请把,身份证,的,正面,和,反面,都,复印",
        illustrationRes = 0,
        audioToSpeak = "请把身份证的正面和反面都复印。"
    ),
    Exercise(
        id = "u247_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kita harus menghadapi hidup dengan sikap positif.",
        targetHanzi = "我们 应该用 正面 积极 的 心态 面对 生活",
        targetPinyin = "Wǒmen yīnggāiyòng zhèngmiàn jījí de xīntài miànduì shēnghuó",
        wordChips = listOf("心态:xīntài", "的:de", "正面:zhèngmiàn", "应该用:yīnggāiyòng", "生活:shēnghuó", "积极:jījí", "我们:Wǒmen", "面对:miànduì"),
        correctAnswer = "我们,应该用,正面,积极,的,心态,面对,生活",
        audioToSpeak = "我们应该用正面积极的心态面对生活。"
    )
)
