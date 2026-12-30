package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 246 - Stage 4: Batas Akhir, Hingga & Tak Terhenti
 * Kosakata: 截止 (jiézhǐ), 为止 (wéizhǐ), 不止 (bùzhǐ)
 */

val bab246Stage4Part1Exercises = listOf(
    Exercise(
        id = "u246_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次比赛的报名时间周五截止",
        targetPinyin = "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ",
        targetTranslation = "Waktu pendaftaran lomba kali ini ditutup hari Jumat.",
        dialogueSpeakerText = "到目前为止一切准备工作都很顺利",
        dialogueSpeakerPinyin = "Dào mùqián wéizhǐ yíqiè zhǔnbèi gōngzuò dōuhěn shùnlì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("报名:bàomíng", "周五:zhōuwǔ", "这次:Zhècì", "时间:shíjiān", "的:de", "截止:jiézhǐ", "比赛:bǐsài"),
        correctAnswer = "这次,比赛,的,报名,时间,周五,截止",
        audioToSpeak = "这次比赛的报名时间周五截止。"
    ),
    Exercise(
        id = "u246_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "到目前为止一切准备工作都很顺利",
        targetPinyin = "Dào mùqián wéizhǐ yíqiè zhǔnbèi gōngzuò dōuhěn shùnlì",
        targetTranslation = "Hingga saat ini semua persiapan berjalan sangat lancar.",
        dialogueSpeakerText = "这次比赛的报名时间周五截止",
        dialogueSpeakerPinyin = "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("为止:wéizhǐ", "一切:yíqiè", "都很:dōuhěn", "到:Dào", "顺利:shùnlì", "工作:gōngzuò", "准备:zhǔnbèi", "目前:mùqián"),
        correctAnswer = "到,目前,为止,一切,准备,工作,都很,顺利",
        audioToSpeak = "到目前为止一切准备工作都很顺利。"
    ),
    Exercise(
        id = "u246_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次比赛的报名时间周五截止",
        targetPinyin = "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ",
        targetTranslation = "Waktu pendaftaran lomba kali ini ditutup hari Jumat.",
        sentenceWithBlank = "____ 比赛 的 报名 时间 周五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "截止:jiézhǐ", "报名:bàomíng", "周五:zhōuwǔ"),
        correctAnswer = "这次,截止",
        audioToSpeak = "这次比赛的报名时间周五截止。"
    ),
    Exercise(
        id = "u246_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "到目前为止一切准备工作都很顺利",
        targetPinyin = "Dào mùqián wéizhǐ yíqiè zhǔnbèi gōngzuò dōuhěn shùnlì",
        targetTranslation = "Hingga saat ini semua persiapan berjalan sangat lancar.",
        sentenceWithBlank = "____ 目前 为止 一切 准备 工作 都很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("到:Dào", "顺利:shùnlì", "为止:wéizhǐ", "一切:yíqiè"),
        correctAnswer = "到,顺利",
        audioToSpeak = "到目前为止一切准备工作都很顺利。"
    ),
    Exercise(
        id = "u246_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "截止",
        targetPinyin = "jiézhǐ",
        targetTranslation = "batas akhir / ditutup",
        correctAnswer = "batas akhir / ditutup",
        audioToSpeak = "截止",
        pictureOptions = listOf(
            PictureOption("u246_s4_p1_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u246_s4_p1_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u246_s4_p1_p1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u246_s4_p1_p1_1", "batas akhir / ditutup", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u246_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为止",
        targetPinyin = "wéizhǐ",
        targetTranslation = "sampai / hingga",
        correctAnswer = "sampai / hingga",
        audioToSpeak = "为止",
        pictureOptions = listOf(
            PictureOption("u246_s4_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u246_s4_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u246_s4_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u246_s4_p1_p2_1", "sampai / hingga", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u246_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u246_s4_p1_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u246_s4_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u246_s4_p1_q3_pc1_opt1", "resmi menurut hukum", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s4_p1_q3_pc2_opt2", "peraturan perundang-undangan", "", R.drawable.art_law_court, true),
            PictureOption("u246_s4_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u246_s4_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u246_s4_p1_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u246_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s4_p1_q3_1", "截止", "jiézhǐ", "batas akhir / ditutup"),
            MatchPairItem("u246_s4_p1_q3_2", "为止", "wéizhǐ", "sampai / hingga"),
            MatchPairItem("u246_s4_p1_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s4_p1_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batas akhir / ditutup",
        sentenceWithBlank = "截止 (________)",
        targetHanzi = "截止",
        targetPinyin = "jiézhǐ",
        correctAnswer = "jiezhi",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "截止"
    ),
    Exercise(
        id = "u246_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai / hingga",
        sentenceWithBlank = "为止 (________)",
        targetHanzi = "为止",
        targetPinyin = "wéizhǐ",
        correctAnswer = "weizhi",
        keyboardKeys = listOf("w", "e", "i", "z", "h", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "为止"
    ),
    Exercise(
        id = "u246_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 比赛 的 报名 时间 周五 截止",
        targetPinyin = "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ",
        targetTranslation = "Waktu pendaftaran lomba kali ini ditutup hari Jumat.",
        options = listOf(
            "Waktu pendaftaran lomba kali ini ditutup hari Jumat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu pendaftaran lomba kali ini ditutup hari Jumat.",
        audioToSpeak = "这次比赛的报名时间周五截止。"
    ),
    Exercise(
        id = "u246_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "到 目前 为止 一切 准备 工作 都很 顺利",
        targetPinyin = "Dào mùqián wéizhǐ yíqiè zhǔnbèi gōngzuò dōuhěn shùnlì",
        targetTranslation = "Hingga saat ini semua persiapan berjalan sangat lancar.",
        options = listOf(
            "Hingga saat ini semua persiapan berjalan sangat lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hingga saat ini semua persiapan berjalan sangat lancar.",
        audioToSpeak = "到目前为止一切准备工作都很顺利。"
    ),
    Exercise(
        id = "u246_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这次 比赛 的 报名 时间 周五 截止",
        targetPinyin = "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ",
        targetTranslation = "Waktu pendaftaran lomba kali ini ditutup hari Jumat.",
        sentenceWithBlank = "Arti dari 「截止」 adalah ________.",
        options = listOf("peraturan perundang-undangan", "batas akhir", "standar", "resmi menurut hukum"),
        correctAnswer = "batas akhir",
        audioToSpeak = "这次比赛的报名时间周五截止。"
    ),
    Exercise(
        id = "u246_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktu pendaftaran lomba kali ini ditutup hari Jumat.",
        targetHanzi = "这次 比赛 的 报名 时间 周五 截止",
        targetPinyin = "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ",
        wordChips = listOf("报名:bàomíng", "周五:zhōuwǔ", "这次:Zhècì", "时间:shíjiān", "的:de", "截止:jiézhǐ", "比赛:bǐsài"),
        correctAnswer = "这次,比赛,的,报名,时间,周五,截止",
        illustrationRes = 0,
        audioToSpeak = "这次比赛的报名时间周五截止。"
    ),
    Exercise(
        id = "u246_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hingga saat ini semua persiapan berjalan sangat lancar.",
        targetHanzi = "到 目前 为止 一切 准备 工作 都很 顺利",
        targetPinyin = "Dào mùqián wéizhǐ yíqiè zhǔnbèi gōngzuò dōuhěn shùnlì",
        wordChips = listOf("为止:wéizhǐ", "一切:yíqiè", "都很:dōuhěn", "到:Dào", "顺利:shùnlì", "工作:gōngzuò", "准备:zhǔnbèi", "目前:mùqián"),
        correctAnswer = "到,目前,为止,一切,准备,工作,都很,顺利",
        audioToSpeak = "到目前为止一切准备工作都很顺利。"
    )
)

val bab246Stage4Part2Exercises = listOf(
    Exercise(
        id = "u246_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为止",
        targetPinyin = "wéizhǐ",
        targetTranslation = "sampai / hingga",
        correctAnswer = "sampai / hingga",
        audioToSpeak = "为止",
        pictureOptions = listOf(
            PictureOption("u246_s4_p2_p1_1", "sampai / hingga", "", R.drawable.art_time_clock, true),
            PictureOption("u246_s4_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u246_s4_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u246_s4_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u246_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不止",
        targetPinyin = "bùzhǐ",
        targetTranslation = "lebih dari / tak berhenti",
        correctAnswer = "lebih dari / tak berhenti",
        audioToSpeak = "不止",
        pictureOptions = listOf(
            PictureOption("u246_s4_p2_p2_1", "lebih dari / tak berhenti", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u246_s4_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u246_s4_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u246_s4_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u246_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s4_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u246_s4_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u246_s4_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u246_s4_p2_q3_pc1_opt2", "resmi menurut hukum", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s4_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u246_s4_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u246_s4_p2_q3_pc2_opt2", "peraturan perundang-undangan", "", R.drawable.art_law_court, true),
            PictureOption("u246_s4_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u246_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s4_p2_q3_1", "为止", "wéizhǐ", "sampai / hingga"),
            MatchPairItem("u246_s4_p2_q3_2", "不止", "bùzhǐ", "lebih dari / tak berhenti"),
            MatchPairItem("u246_s4_p2_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s4_p2_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai / hingga",
        sentenceWithBlank = "为止 (________)",
        targetHanzi = "为止",
        targetPinyin = "wéizhǐ",
        correctAnswer = "weizhi",
        keyboardKeys = listOf("w", "e", "i", "z", "h", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "为止"
    ),
    Exercise(
        id = "u246_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebih dari / tak berhenti",
        sentenceWithBlank = "不止 (________)",
        targetHanzi = "不止",
        targetPinyin = "bùzhǐ",
        correctAnswer = "buzhi",
        keyboardKeys = listOf("b", "u", "z", "h", "i", "a", "e", "o", "d", "g", "j", "l"),
        audioToSpeak = "不止"
    ),
    Exercise(
        id = "u246_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 精彩的 小说 我 已经 读了 不止 两遍",
        targetPinyin = "Zhèběn jīngcǎide xiǎoshuō wǒ yǐjīng dúle bùzhǐ liǎngbiàn",
        targetTranslation = "Novel menarik ini sudah saya baca lebih dari dua kali.",
        options = listOf(
            "Novel menarik ini sudah saya baca lebih dari dua kali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Novel menarik ini sudah saya baca lebih dari dua kali.",
        audioToSpeak = "这本精彩的小说我已经读了不止两遍。"
    ),
    Exercise(
        id = "u246_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "活动 优惠 将 持续 到 本月底 为止",
        targetPinyin = "Huódòng yōuhuì jiāng chíxù dào běnyuèdǐ wéizhǐ",
        targetTranslation = "Promo acara ini akan berlangsung hingga akhir bulan ini.",
        options = listOf(
            "Promo acara ini akan berlangsung hingga akhir bulan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Promo acara ini akan berlangsung hingga akhir bulan ini.",
        audioToSpeak = "活动优惠将持续到本月底为止。"
    ),
    Exercise(
        id = "u246_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这本 精彩的 小说 我 已经 读了 不止 两遍",
        targetPinyin = "Zhèběn jīngcǎide xiǎoshuō wǒ yǐjīng dúle bùzhǐ liǎngbiàn",
        targetTranslation = "Novel menarik ini sudah saya baca lebih dari dua kali.",
        sentenceWithBlank = "Arti dari 「为止」 adalah ________.",
        options = listOf("sampai", "peraturan perundang-undangan", "standar", "resmi menurut hukum"),
        correctAnswer = "sampai",
        audioToSpeak = "这本精彩的小说我已经读了不止两遍。"
    ),
    Exercise(
        id = "u246_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Novel menarik ini sudah saya baca lebih dari dua kali.",
        targetHanzi = "这本 精彩的 小说 我 已经 读了 不止 两遍",
        targetPinyin = "Zhèběn jīngcǎide xiǎoshuō wǒ yǐjīng dúle bùzhǐ liǎngbiàn",
        wordChips = listOf("小说:xiǎoshuō", "我:wǒ", "读了:dúle", "精彩的:jīngcǎide", "两遍:liǎngbiàn", "这本:Zhèběn", "已经:yǐjīng", "不止:bùzhǐ"),
        correctAnswer = "这本,精彩的,小说,我,已经,读了,不止,两遍",
        illustrationRes = 0,
        audioToSpeak = "这本精彩的小说我已经读了不止两遍。"
    ),
    Exercise(
        id = "u246_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Promo acara ini akan berlangsung hingga akhir bulan ini.",
        targetHanzi = "活动 优惠 将 持续 到 本月底 为止",
        targetPinyin = "Huódòng yōuhuì jiāng chíxù dào běnyuèdǐ wéizhǐ",
        wordChips = listOf("活动:Huódòng", "为止:wéizhǐ", "持续:chíxù", "将:jiāng", "到:dào", "本月底:běnyuèdǐ", "优惠:yōuhuì"),
        correctAnswer = "活动,优惠,将,持续,到,本月底,为止",
        audioToSpeak = "活动优惠将持续到本月底为止。"
    )
)
