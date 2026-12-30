package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 247 - Stage 4: Awalnya, Titik Awal & Asal Usul
 * Kosakata: 起初 (qǐchū), 起点 (qǐdiǎn), 起源 (qǐyuán)
 */

val bab247Stage4Part1Exercises = listOf(
    Exercise(
        id = "u247_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "起初我觉得中文很难现在越来越喜欢",
        targetPinyin = "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan",
        targetTranslation = "Awalnya saya merasa Mandarin sulit, sekarang makin suka.",
        dialogueSpeakerText = "运动员们站在起点准备鸣枪起跑",
        dialogueSpeakerPinyin = "Yùndòngyuánmen zhànzài qǐdiǎn zhǔnbèi míngqiāng qǐpǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很难:hěnnán", "现在:xiànzài", "我:wǒ", "中文:Zhōngwén", "起初:Qǐchū", "越来越:yuèláiyuè", "觉得:juéde", "喜欢:xǐhuan"),
        correctAnswer = "起初,我,觉得,中文,很难,现在,越来越,喜欢",
        audioToSpeak = "起初我觉得中文很难现在越来越喜欢。"
    ),
    Exercise(
        id = "u247_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "运动员们站在起点准备鸣枪起跑",
        targetPinyin = "Yùndòngyuánmen zhànzài qǐdiǎn zhǔnbèi míngqiāng qǐpǎo",
        targetTranslation = "Para atlet berdiri di garis start bersiap berlari.",
        dialogueSpeakerText = "起初我觉得中文很难现在越来越喜欢",
        dialogueSpeakerPinyin = "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan",
        dialogueBlankIsFirst = false,
        wordChips = listOf("鸣枪:míngqiāng", "站在:zhànzài", "准备:zhǔnbèi", "起跑:qǐpǎo", "运动员们:Yùndòngyuánmen", "起点:qǐdiǎn"),
        correctAnswer = "运动员们,站在,起点,准备,鸣枪,起跑",
        audioToSpeak = "运动员们站在起点准备鸣枪起跑。"
    ),
    Exercise(
        id = "u247_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "起初我觉得中文很难现在越来越喜欢",
        targetPinyin = "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan",
        targetTranslation = "Awalnya saya merasa Mandarin sulit, sekarang makin suka.",
        sentenceWithBlank = "____ 我 觉得 中文 很难 现在 越来越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("起初:Qǐchū", "喜欢:xǐhuan", "很难:hěnnán", "现在:xiànzài"),
        correctAnswer = "起初,喜欢",
        audioToSpeak = "起初我觉得中文很难现在越来越喜欢。"
    ),
    Exercise(
        id = "u247_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "运动员们站在起点准备鸣枪起跑",
        targetPinyin = "Yùndòngyuánmen zhànzài qǐdiǎn zhǔnbèi míngqiāng qǐpǎo",
        targetTranslation = "Para atlet berdiri di garis start bersiap berlari.",
        sentenceWithBlank = "____ 站在 起点 准备 鸣枪 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("运动员们:Yùndòngyuánmen", "起跑:qǐpǎo", "鸣枪:míngqiāng", "站在:zhànzài"),
        correctAnswer = "运动员们,起跑",
        audioToSpeak = "运动员们站在起点准备鸣枪起跑。"
    ),
    Exercise(
        id = "u247_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起初",
        targetPinyin = "qǐchū",
        targetTranslation = "pada awalnya",
        correctAnswer = "pada awalnya",
        audioToSpeak = "起初",
        pictureOptions = listOf(
            PictureOption("u247_s4_p1_p1_1", "pada awalnya", "", R.drawable.art_work_clipboard, true),
            PictureOption("u247_s4_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u247_s4_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u247_s4_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u247_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起点",
        targetPinyin = "qǐdiǎn",
        targetTranslation = "titik awal / garis start",
        correctAnswer = "titik awal / garis start",
        audioToSpeak = "起点",
        pictureOptions = listOf(
            PictureOption("u247_s4_p1_p2_1", "titik awal / garis start", "", R.drawable.art_time_clock, true),
            PictureOption("u247_s4_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u247_s4_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u247_s4_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u247_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s4_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u247_s4_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u247_s4_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u247_s4_p1_q3_pc1_opt4", "kasus / studi kasus", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u247_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s4_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u247_s4_p1_q3_pc2_opt4", "arsip / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u247_s4_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u247_s4_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u247_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s4_p1_q3_1", "起初", "qǐchū", "pada awalnya"),
            MatchPairItem("u247_s4_p1_q3_2", "起点", "qǐdiǎn", "titik awal / garis start"),
            MatchPairItem("u247_s4_p1_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s4_p1_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada awalnya",
        sentenceWithBlank = "起初 (________)",
        targetHanzi = "起初",
        targetPinyin = "qǐchū",
        correctAnswer = "qichu",
        keyboardKeys = listOf("q", "i", "c", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "起初"
    ),
    Exercise(
        id = "u247_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "titik awal / garis start",
        sentenceWithBlank = "起点 (________)",
        targetHanzi = "起点",
        targetPinyin = "qǐdiǎn",
        correctAnswer = "qidian",
        keyboardKeys = listOf("q", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "起点"
    ),
    Exercise(
        id = "u247_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "起初 我 觉得 中文 很难 现在 越来越 喜欢",
        targetPinyin = "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan",
        targetTranslation = "Awalnya saya merasa Mandarin sulit, sekarang makin suka.",
        options = listOf(
            "Awalnya saya merasa Mandarin sulit, sekarang makin suka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Awalnya saya merasa Mandarin sulit, sekarang makin suka.",
        audioToSpeak = "起初我觉得中文很难现在越来越喜欢。"
    ),
    Exercise(
        id = "u247_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动员们 站在 起点 准备 鸣枪 起跑",
        targetPinyin = "Yùndòngyuánmen zhànzài qǐdiǎn zhǔnbèi míngqiāng qǐpǎo",
        targetTranslation = "Para atlet berdiri di garis start bersiap berlari.",
        options = listOf(
            "Para atlet berdiri di garis start bersiap berlari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Para atlet berdiri di garis start bersiap berlari.",
        audioToSpeak = "运动员们站在起点准备鸣枪起跑。"
    ),
    Exercise(
        id = "u247_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "起初 我 觉得 中文 很难 现在 越来越 喜欢",
        targetPinyin = "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan",
        targetTranslation = "Awalnya saya merasa Mandarin sulit, sekarang makin suka.",
        sentenceWithBlank = "Arti dari 「起初」 adalah ________.",
        options = listOf("pada awalnya", "kasus", "mengecek", "arsip"),
        correctAnswer = "pada awalnya",
        audioToSpeak = "起初我觉得中文很难现在越来越喜欢。"
    ),
    Exercise(
        id = "u247_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Awalnya saya merasa Mandarin sulit, sekarang makin suka.",
        targetHanzi = "起初 我 觉得 中文 很难 现在 越来越 喜欢",
        targetPinyin = "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan",
        wordChips = listOf("很难:hěnnán", "现在:xiànzài", "我:wǒ", "中文:Zhōngwén", "起初:Qǐchū", "越来越:yuèláiyuè", "觉得:juéde", "喜欢:xǐhuan"),
        correctAnswer = "起初,我,觉得,中文,很难,现在,越来越,喜欢",
        illustrationRes = 0,
        audioToSpeak = "起初我觉得中文很难现在越来越喜欢。"
    ),
    Exercise(
        id = "u247_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Para atlet berdiri di garis start bersiap berlari.",
        targetHanzi = "运动员们 站在 起点 准备 鸣枪 起跑",
        targetPinyin = "Yùndòngyuánmen zhànzài qǐdiǎn zhǔnbèi míngqiāng qǐpǎo",
        wordChips = listOf("鸣枪:míngqiāng", "站在:zhànzài", "准备:zhǔnbèi", "起跑:qǐpǎo", "运动员们:Yùndòngyuánmen", "起点:qǐdiǎn"),
        correctAnswer = "运动员们,站在,起点,准备,鸣枪,起跑",
        audioToSpeak = "运动员们站在起点准备鸣枪起跑。"
    )
)

val bab247Stage4Part2Exercises = listOf(
    Exercise(
        id = "u247_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起点",
        targetPinyin = "qǐdiǎn",
        targetTranslation = "titik awal / garis start",
        correctAnswer = "titik awal / garis start",
        audioToSpeak = "起点",
        pictureOptions = listOf(
            PictureOption("u247_s4_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u247_s4_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u247_s4_p2_p1_1", "titik awal / garis start", "", R.drawable.art_time_clock, true),
            PictureOption("u247_s4_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u247_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起源",
        targetPinyin = "qǐyuán",
        targetTranslation = "berasal dari / asal usul",
        correctAnswer = "berasal dari / asal usul",
        audioToSpeak = "起源",
        pictureOptions = listOf(
            PictureOption("u247_s4_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u247_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u247_s4_p2_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u247_s4_p2_p2_1", "berasal dari / asal usul", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u247_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s4_p2_q3_pc1_opt4", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s4_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u247_s4_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u247_s4_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u247_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s4_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u247_s4_p2_q3_pc2_opt2", "arsip / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u247_s4_p2_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u247_s4_p2_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u247_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s4_p2_q3_1", "起点", "qǐdiǎn", "titik awal / garis start"),
            MatchPairItem("u247_s4_p2_q3_2", "起源", "qǐyuán", "berasal dari / asal usul"),
            MatchPairItem("u247_s4_p2_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s4_p2_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "titik awal / garis start",
        sentenceWithBlank = "起点 (________)",
        targetHanzi = "起点",
        targetPinyin = "qǐdiǎn",
        correctAnswer = "qidian",
        keyboardKeys = listOf("q", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "起点"
    ),
    Exercise(
        id = "u247_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berasal dari / asal usul",
        sentenceWithBlank = "起源 (________)",
        targetHanzi = "起源",
        targetPinyin = "qǐyuán",
        correctAnswer = "qiyuan",
        keyboardKeys = listOf("q", "i", "y", "u", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "起源"
    ),
    Exercise(
        id = "u247_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "茶 文化 起源 于 中国 已有 几千年 历史",
        targetPinyin = "Chá wénhuà qǐyuán yú Zhōngguó yǐyǒu jǐqiānnián lìshǐ",
        targetTranslation = "Budaya teh berasal dari Tiongkok dengan sejarah ribuan tahun.",
        options = listOf(
            "Budaya teh berasal dari Tiongkok dengan sejarah ribuan tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Budaya teh berasal dari Tiongkok dengan sejarah ribuan tahun.",
        audioToSpeak = "茶文化起源于中国已有几千年历史。"
    ),
    Exercise(
        id = "u247_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "毕业 不是 终点 而是 人生 新 的 起点",
        targetPinyin = "Bìyè búshì zhōngdiǎn érshì rénshēng xīn de qǐdiǎn",
        targetTranslation = "Kelulusan bukan akhir, melainkan titik awal baru kehidupan.",
        options = listOf(
            "Kelulusan bukan akhir, melainkan titik awal baru kehidupan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kelulusan bukan akhir, melainkan titik awal baru kehidupan.",
        audioToSpeak = "毕业不是终点而是人生新的起点。"
    ),
    Exercise(
        id = "u247_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "茶 文化 起源 于 中国 已有 几千年 历史",
        targetPinyin = "Chá wénhuà qǐyuán yú Zhōngguó yǐyǒu jǐqiānnián lìshǐ",
        targetTranslation = "Budaya teh berasal dari Tiongkok dengan sejarah ribuan tahun.",
        sentenceWithBlank = "Arti dari 「起点」 adalah ________.",
        options = listOf("arsip", "titik awal", "mengecek", "kasus"),
        correctAnswer = "titik awal",
        audioToSpeak = "茶文化起源于中国已有几千年历史。"
    ),
    Exercise(
        id = "u247_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Budaya teh berasal dari Tiongkok dengan sejarah ribuan tahun.",
        targetHanzi = "茶 文化 起源 于 中国 已有 几千年 历史",
        targetPinyin = "Chá wénhuà qǐyuán yú Zhōngguó yǐyǒu jǐqiānnián lìshǐ",
        wordChips = listOf("茶:Chá", "文化:wénhuà", "几千年:jǐqiānnián", "已有:yǐyǒu", "起源:qǐyuán", "中国:Zhōngguó", "于:yú", "历史:lìshǐ"),
        correctAnswer = "茶,文化,起源,于,中国,已有,几千年,历史",
        illustrationRes = 0,
        audioToSpeak = "茶文化起源于中国已有几千年历史。"
    ),
    Exercise(
        id = "u247_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kelulusan bukan akhir, melainkan titik awal baru kehidupan.",
        targetHanzi = "毕业 不是 终点 而是 人生 新 的 起点",
        targetPinyin = "Bìyè búshì zhōngdiǎn érshì rénshēng xīn de qǐdiǎn",
        wordChips = listOf("起点:qǐdiǎn", "不是:búshì", "人生:rénshēng", "毕业:Bìyè", "终点:zhōngdiǎn", "的:de", "新:xīn", "而是:érshì"),
        correctAnswer = "毕业,不是,终点,而是,人生,新,的,起点",
        audioToSpeak = "毕业不是终点而是人生新的起点。"
    )
)
