package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 238 - Stage 2: Urusan Keuangan, Mengelola Uang & Modal
 * Kosakata: 财务 (cáiwù), 理财 (lǐcái), 资本 (zīběn)
 */

val bab238Stage2Part1Exercises = listOf(
    Exercise(
        id = "u238_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "月底财务部门通常非常忙碌",
        targetPinyin = "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù",
        targetTranslation = "Di akhir bulan, departemen keuangan biasanya sangat sibuk.",
        dialogueSpeakerText = "年轻人早点学习理财很有必要",
        dialogueSpeakerPinyin = "Niánqīngrén zǎodiǎn xuéxí lǐcái hěnyǒu bìyào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "部门:bùmén", "通常:tōngcháng", "忙碌:mánglù", "财务:cáiwù", "月底:Yuèdǐ"),
        correctAnswer = "月底,财务,部门,通常,非常,忙碌",
        audioToSpeak = "月底财务部门通常非常忙碌。"
    ),
    Exercise(
        id = "u238_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "年轻人早点学习理财很有必要",
        targetPinyin = "Niánqīngrén zǎodiǎn xuéxí lǐcái hěnyǒu bìyào",
        targetTranslation = "Anak muda sangat perlu belajar mengelola keuangan sejak dini.",
        dialogueSpeakerText = "月底财务部门通常非常忙碌",
        dialogueSpeakerPinyin = "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("理财:lǐcái", "必要:bìyào", "学习:xuéxí", "年轻人:Niánqīngrén", "早点:zǎodiǎn", "很有:hěnyǒu"),
        correctAnswer = "年轻人,早点,学习,理财,很有,必要",
        audioToSpeak = "年轻人早点学习理财很有必要。"
    ),
    Exercise(
        id = "u238_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "月底财务部门通常非常忙碌",
        targetPinyin = "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù",
        targetTranslation = "Di akhir bulan, departemen keuangan biasanya sangat sibuk.",
        sentenceWithBlank = "____ 财务 部门 通常 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("月底:Yuèdǐ", "忙碌:mánglù", "非常:fēicháng", "部门:bùmén"),
        correctAnswer = "月底,忙碌",
        audioToSpeak = "月底财务部门通常非常忙碌。"
    ),
    Exercise(
        id = "u238_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "年轻人早点学习理财很有必要",
        targetPinyin = "Niánqīngrén zǎodiǎn xuéxí lǐcái hěnyǒu bìyào",
        targetTranslation = "Anak muda sangat perlu belajar mengelola keuangan sejak dini.",
        sentenceWithBlank = "____ 早点 学习 理财 很有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("年轻人:Niánqīngrén", "必要:bìyào", "理财:lǐcái", "学习:xuéxí"),
        correctAnswer = "年轻人,必要",
        audioToSpeak = "年轻人早点学习理财很有必要。"
    ),
    Exercise(
        id = "u238_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财务",
        targetPinyin = "cáiwù",
        targetTranslation = "urusan keuangan",
        correctAnswer = "urusan keuangan",
        audioToSpeak = "财务",
        pictureOptions = listOf(
            PictureOption("u238_s2_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u238_s2_p1_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u238_s2_p1_p1_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u238_s2_p1_p1_1", "urusan keuangan", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理财",
        targetPinyin = "lǐcái",
        targetTranslation = "mengelola keuangan",
        correctAnswer = "mengelola keuangan",
        audioToSpeak = "理财",
        pictureOptions = listOf(
            PictureOption("u238_s2_p1_p2_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u238_s2_p1_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u238_s2_p1_p2_1", "mengelola keuangan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s2_p1_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u238_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s2_p1_q3_pc1_opt2", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s2_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u238_s2_p1_q3_pc1_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u238_s2_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u238_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s2_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u238_s2_p1_q3_pc2_opt4", "harta / properti", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s2_p1_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u238_s2_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u238_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s2_p1_q3_1", "财务", "cáiwù", "urusan keuangan"),
            MatchPairItem("u238_s2_p1_q3_2", "理财", "lǐcái", "mengelola keuangan"),
            MatchPairItem("u238_s2_p1_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s2_p1_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urusan keuangan",
        sentenceWithBlank = "财务 (________)",
        targetHanzi = "财务",
        targetPinyin = "cáiwù",
        correctAnswer = "caiwu",
        keyboardKeys = listOf("c", "a", "i", "w", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "财务"
    ),
    Exercise(
        id = "u238_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelola keuangan",
        sentenceWithBlank = "理财 (________)",
        targetHanzi = "理财",
        targetPinyin = "lǐcái",
        correctAnswer = "licai",
        keyboardKeys = listOf("l", "i", "c", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "理财"
    ),
    Exercise(
        id = "u238_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "月底 财务 部门 通常 非常 忙碌",
        targetPinyin = "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù",
        targetTranslation = "Di akhir bulan, departemen keuangan biasanya sangat sibuk.",
        options = listOf(
            "Di akhir bulan, departemen keuangan biasanya sangat sibuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di akhir bulan, departemen keuangan biasanya sangat sibuk.",
        audioToSpeak = "月底财务部门通常非常忙碌。"
    ),
    Exercise(
        id = "u238_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻人 早点 学习 理财 很有 必要",
        targetPinyin = "Niánqīngrén zǎodiǎn xuéxí lǐcái hěnyǒu bìyào",
        targetTranslation = "Anak muda sangat perlu belajar mengelola keuangan sejak dini.",
        options = listOf(
            "Anak muda sangat perlu belajar mengelola keuangan sejak dini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak muda sangat perlu belajar mengelola keuangan sejak dini.",
        audioToSpeak = "年轻人早点学习理财很有必要。"
    ),
    Exercise(
        id = "u238_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "月底 财务 部门 通常 非常 忙碌",
        targetPinyin = "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù",
        targetTranslation = "Di akhir bulan, departemen keuangan biasanya sangat sibuk.",
        sentenceWithBlank = "Arti dari 「财务」 adalah ________.",
        options = listOf("urusan keuangan", "kekayaan", "harta", "keuangan"),
        correctAnswer = "urusan keuangan",
        audioToSpeak = "月底财务部门通常非常忙碌。"
    ),
    Exercise(
        id = "u238_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di akhir bulan, departemen keuangan biasanya sangat sibuk.",
        targetHanzi = "月底 财务 部门 通常 非常 忙碌",
        targetPinyin = "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù",
        wordChips = listOf("非常:fēicháng", "部门:bùmén", "通常:tōngcháng", "忙碌:mánglù", "财务:cáiwù", "月底:Yuèdǐ"),
        correctAnswer = "月底,财务,部门,通常,非常,忙碌",
        illustrationRes = 0,
        audioToSpeak = "月底财务部门通常非常忙碌。"
    ),
    Exercise(
        id = "u238_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak muda sangat perlu belajar mengelola keuangan sejak dini.",
        targetHanzi = "年轻人 早点 学习 理财 很有 必要",
        targetPinyin = "Niánqīngrén zǎodiǎn xuéxí lǐcái hěnyǒu bìyào",
        wordChips = listOf("理财:lǐcái", "必要:bìyào", "学习:xuéxí", "年轻人:Niánqīngrén", "早点:zǎodiǎn", "很有:hěnyǒu"),
        correctAnswer = "年轻人,早点,学习,理财,很有,必要",
        audioToSpeak = "年轻人早点学习理财很有必要。"
    )
)

val bab238Stage2Part2Exercises = listOf(
    Exercise(
        id = "u238_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理财",
        targetPinyin = "lǐcái",
        targetTranslation = "mengelola keuangan",
        correctAnswer = "mengelola keuangan",
        audioToSpeak = "理财",
        pictureOptions = listOf(
            PictureOption("u238_s2_p2_p1_1", "mengelola keuangan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s2_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u238_s2_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u238_s2_p2_p1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u238_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资本",
        targetPinyin = "zīběn",
        targetTranslation = "modal",
        correctAnswer = "modal",
        audioToSpeak = "资本",
        pictureOptions = listOf(
            PictureOption("u238_s2_p2_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u238_s2_p2_p2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u238_s2_p2_p2_2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u238_s2_p2_p2_1", "modal", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u238_s2_p2_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u238_s2_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u238_s2_p2_q3_pc1_opt4", "keuangan / finansial", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s2_p2_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u238_s2_p2_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u238_s2_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u238_s2_p2_q3_pc2_opt2", "harta / properti", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s2_p2_q3_1", "理财", "lǐcái", "mengelola keuangan"),
            MatchPairItem("u238_s2_p2_q3_2", "资本", "zīběn", "modal"),
            MatchPairItem("u238_s2_p2_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s2_p2_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelola keuangan",
        sentenceWithBlank = "理财 (________)",
        targetHanzi = "理财",
        targetPinyin = "lǐcái",
        correctAnswer = "licai",
        keyboardKeys = listOf("l", "i", "c", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "理财"
    ),
    Exercise(
        id = "u238_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "modal",
        sentenceWithBlank = "资本 (________)",
        targetHanzi = "资本",
        targetPinyin = "zīběn",
        correctAnswer = "ziben",
        keyboardKeys = listOf("z", "i", "b", "e", "n", "a", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "资本"
    ),
    Exercise(
        id = "u238_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "创业 初期 需要 准备 充足 的 资本",
        targetPinyin = "Chuàngyè chūqī xūyào zhǔnbèi chōngzú de zīběn",
        targetTranslation = "Pada tahap awal merintis usaha, perlu menyiapkan modal yang cukup.",
        options = listOf(
            "Pada tahap awal merintis usaha, perlu menyiapkan modal yang cukup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pada tahap awal merintis usaha, perlu menyiapkan modal yang cukup.",
        audioToSpeak = "创业初期需要准备充足的资本。"
    ),
    Exercise(
        id = "u238_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "合理的 理财 可以 让 生活 更 安心",
        targetPinyin = "Hélǐde lǐcái kěyǐ ràng shēnghuó gèng ānxīn",
        targetTranslation = "Pengelolaan keuangan yang bijak membuat hidup lebih tenang.",
        options = listOf(
            "Pengelolaan keuangan yang bijak membuat hidup lebih tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pengelolaan keuangan yang bijak membuat hidup lebih tenang.",
        audioToSpeak = "合理的理财可以让生活更安心。"
    ),
    Exercise(
        id = "u238_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "创业 初期 需要 准备 充足 的 资本",
        targetPinyin = "Chuàngyè chūqī xūyào zhǔnbèi chōngzú de zīběn",
        targetTranslation = "Pada tahap awal merintis usaha, perlu menyiapkan modal yang cukup.",
        sentenceWithBlank = "Arti dari 「理财」 adalah ________.",
        options = listOf("kekayaan", "keuangan", "harta", "mengelola keuangan"),
        correctAnswer = "mengelola keuangan",
        audioToSpeak = "创业初期需要准备充足的资本。"
    ),
    Exercise(
        id = "u238_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada tahap awal merintis usaha, perlu menyiapkan modal yang cukup.",
        targetHanzi = "创业 初期 需要 准备 充足 的 资本",
        targetPinyin = "Chuàngyè chūqī xūyào zhǔnbèi chōngzú de zīběn",
        wordChips = listOf("创业:Chuàngyè", "初期:chūqī", "的:de", "资本:zīběn", "充足:chōngzú", "准备:zhǔnbèi", "需要:xūyào"),
        correctAnswer = "创业,初期,需要,准备,充足,的,资本",
        illustrationRes = 0,
        audioToSpeak = "创业初期需要准备充足的资本。"
    ),
    Exercise(
        id = "u238_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pengelolaan keuangan yang bijak membuat hidup lebih tenang.",
        targetHanzi = "合理的 理财 可以 让 生活 更 安心",
        targetPinyin = "Hélǐde lǐcái kěyǐ ràng shēnghuó gèng ānxīn",
        wordChips = listOf("让:ràng", "理财:lǐcái", "安心:ānxīn", "可以:kěyǐ", "生活:shēnghuó", "合理的:Hélǐde", "更:gèng"),
        correctAnswer = "合理的,理财,可以,让,生活,更,安心",
        audioToSpeak = "合理的理财可以让生活更安心。"
    )
)
