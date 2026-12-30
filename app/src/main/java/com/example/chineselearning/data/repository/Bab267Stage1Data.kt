package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 267 - Stage 1: Meskipun, Kalaupun & Walau
 * Kosakata: 即便 (jíbiàn), 就算 (jiùsuàn), 虽 (suī)
 */

val bab267Stage1Part1Exercises = listOf(
    Exercise(
        id = "u267_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "即便工作再忙他也每天坚持读书",
        targetPinyin = "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū",
        targetTranslation = "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.",
        dialogueSpeakerText = "就算明天下雨我们的计划也不变",
        dialogueSpeakerPinyin = "Jiùsuàn míngtiān xiàyǔ wǒmende jìhuà yě búbiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("读书:dúshū", "再忙:zàimáng", "工作:gōngzuò", "每天:měitiān", "也:yě", "坚持:jiānchí", "即便:Jíbiàn", "他:tā"),
        correctAnswer = "即便,工作,再忙,他,也,每天,坚持,读书",
        audioToSpeak = "即便工作再忙他也每天坚持读书。"
    ),
    Exercise(
        id = "u267_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "就算明天下雨我们的计划也不变",
        targetPinyin = "Jiùsuàn míngtiān xiàyǔ wǒmende jìhuà yě búbiàn",
        targetTranslation = "Kalaupun besok hujan, rencana kita tetap tidak berubah.",
        dialogueSpeakerText = "即便工作再忙他也每天坚持读书",
        dialogueSpeakerPinyin = "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū",
        dialogueBlankIsFirst = false,
        wordChips = listOf("也:yě", "计划:jìhuà", "明天:míngtiān", "下雨:xiàyǔ", "我们的:wǒmende", "就算:Jiùsuàn", "不变:búbiàn"),
        correctAnswer = "就算,明天,下雨,我们的,计划,也,不变",
        audioToSpeak = "就算明天下雨我们的计划也不变。"
    ),
    Exercise(
        id = "u267_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "即便工作再忙他也每天坚持读书",
        targetPinyin = "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū",
        targetTranslation = "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.",
        sentenceWithBlank = "____ 工作 再忙 他 也 每天 坚持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("即便:Jíbiàn", "读书:dúshū", "再忙:zàimáng", "工作:gōngzuò"),
        correctAnswer = "即便,读书",
        audioToSpeak = "即便工作再忙他也每天坚持读书。"
    ),
    Exercise(
        id = "u267_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "就算明天下雨我们的计划也不变",
        targetPinyin = "Jiùsuàn míngtiān xiàyǔ wǒmende jìhuà yě búbiàn",
        targetTranslation = "Kalaupun besok hujan, rencana kita tetap tidak berubah.",
        sentenceWithBlank = "____ 明天 下雨 我们的 计划 也 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("就算:Jiùsuàn", "不变:búbiàn", "也:yě", "计划:jìhuà"),
        correctAnswer = "就算,不变",
        audioToSpeak = "就算明天下雨我们的计划也不变。"
    ),
    Exercise(
        id = "u267_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s1_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u267_s1_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u267_s1_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u267_s1_p1_p1_1", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u267_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s1_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u267_s1_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u267_s1_p1_p2_1", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s1_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u267_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虽",
        targetPinyin = "suī",
        targetTranslation = "walaupun / meski",
        correctAnswer = "walaupun / meski",
        audioToSpeak = "虽",
        pictureOptions = listOf(
            PictureOption("u267_s1_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u267_s1_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u267_s1_p1_q3_pc1_opt2", "walaupun / meski", "", R.drawable.art_tour_travel, true),
            PictureOption("u267_s1_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u267_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除非",
        targetPinyin = "chúfēi",
        targetTranslation = "kecuali jika",
        correctAnswer = "kecuali jika",
        audioToSpeak = "除非",
        pictureOptions = listOf(
            PictureOption("u267_s1_p1_q3_pc2_opt3", "kecuali jika", "", R.drawable.art_edu_study, true),
            PictureOption("u267_s1_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u267_s1_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u267_s1_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u267_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s1_p1_q3_1", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s1_p1_q3_2", "就算", "jiùsuàn", "kalaupun / meskipun"),
            MatchPairItem("u267_s1_p1_q3_3", "虽", "suī", "walaupun / meski"),
            MatchPairItem("u267_s1_p1_q3_4", "除非", "chúfēi", "kecuali jika")
        )
    ),
    Exercise(
        id = "u267_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meskipun / sekalipun",
        sentenceWithBlank = "即便 (________)",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        correctAnswer = "jibian",
        keyboardKeys = listOf("j", "i", "b", "a", "n", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "即便"
    ),
    Exercise(
        id = "u267_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalaupun / meskipun",
        sentenceWithBlank = "就算 (________)",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        correctAnswer = "jiusuan",
        keyboardKeys = listOf("j", "i", "u", "s", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "就算"
    ),
    Exercise(
        id = "u267_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "即便 工作 再忙 他 也 每天 坚持 读书",
        targetPinyin = "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū",
        targetTranslation = "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.",
        options = listOf(
            "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.",
        audioToSpeak = "即便工作再忙他也每天坚持读书。"
    ),
    Exercise(
        id = "u267_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "就算 明天 下雨 我们的 计划 也 不变",
        targetPinyin = "Jiùsuàn míngtiān xiàyǔ wǒmende jìhuà yě búbiàn",
        targetTranslation = "Kalaupun besok hujan, rencana kita tetap tidak berubah.",
        options = listOf(
            "Kalaupun besok hujan, rencana kita tetap tidak berubah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalaupun besok hujan, rencana kita tetap tidak berubah.",
        audioToSpeak = "就算明天下雨我们的计划也不变。"
    ),
    Exercise(
        id = "u267_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "即便 工作 再忙 他 也 每天 坚持 读书",
        targetPinyin = "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū",
        targetTranslation = "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.",
        sentenceWithBlank = "________ pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.",
        options = listOf("walaupun", "kalaupun", "meskipun", "kecuali jika"),
        correctAnswer = "meskipun",
        audioToSpeak = "即便工作再忙他也每天坚持读书。"
    ),
    Exercise(
        id = "u267_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.",
        targetHanzi = "即便 工作 再忙 他 也 每天 坚持 读书",
        targetPinyin = "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū",
        wordChips = listOf("读书:dúshū", "再忙:zàimáng", "工作:gōngzuò", "每天:měitiān", "也:yě", "坚持:jiānchí", "即便:Jíbiàn", "他:tā"),
        correctAnswer = "即便,工作,再忙,他,也,每天,坚持,读书",
        illustrationRes = 0,
        audioToSpeak = "即便工作再忙他也每天坚持读书。"
    ),
    Exercise(
        id = "u267_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalaupun besok hujan, rencana kita tetap tidak berubah.",
        targetHanzi = "就算 明天 下雨 我们的 计划 也 不变",
        targetPinyin = "Jiùsuàn míngtiān xiàyǔ wǒmende jìhuà yě búbiàn",
        wordChips = listOf("也:yě", "计划:jìhuà", "明天:míngtiān", "下雨:xiàyǔ", "我们的:wǒmende", "就算:Jiùsuàn", "不变:búbiàn"),
        correctAnswer = "就算,明天,下雨,我们的,计划,也,不变",
        audioToSpeak = "就算明天下雨我们的计划也不变。"
    )
)

val bab267Stage1Part2Exercises = listOf(
    Exercise(
        id = "u267_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s1_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u267_s1_p2_p1_1", "kalaupun / meskipun", "", R.drawable.art_edu_study, true),
            PictureOption("u267_s1_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u267_s1_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u267_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虽",
        targetPinyin = "suī",
        targetTranslation = "walaupun / meski",
        correctAnswer = "walaupun / meski",
        audioToSpeak = "虽",
        pictureOptions = listOf(
            PictureOption("u267_s1_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u267_s1_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u267_s1_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u267_s1_p2_p2_1", "walaupun / meski", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u267_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s1_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u267_s1_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u267_s1_p2_q3_pc1_opt4", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s1_p2_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u267_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除非",
        targetPinyin = "chúfēi",
        targetTranslation = "kecuali jika",
        correctAnswer = "kecuali jika",
        audioToSpeak = "除非",
        pictureOptions = listOf(
            PictureOption("u267_s1_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u267_s1_p2_q3_pc2_opt3", "kecuali jika", "", R.drawable.art_edu_study, true),
            PictureOption("u267_s1_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u267_s1_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u267_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s1_p2_q3_1", "就算", "jiùsuàn", "kalaupun / meskipun"),
            MatchPairItem("u267_s1_p2_q3_2", "虽", "suī", "walaupun / meski"),
            MatchPairItem("u267_s1_p2_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s1_p2_q3_4", "除非", "chúfēi", "kecuali jika")
        )
    ),
    Exercise(
        id = "u267_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalaupun / meskipun",
        sentenceWithBlank = "就算 (________)",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        correctAnswer = "jiusuan",
        keyboardKeys = listOf("j", "i", "u", "s", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "就算"
    ),
    Exercise(
        id = "u267_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "walaupun / meski",
        sentenceWithBlank = "虽 (________)",
        targetHanzi = "虽",
        targetPinyin = "suī",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "虽"
    ),
    Exercise(
        id = "u267_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 小店 地方 虽小 但 菜品 非常 地道",
        targetPinyin = "Zhèjiā xiǎodiàn dìfang suīxiǎo dàn càipǐn fēicháng dìdào",
        targetTranslation = "Kedai kecil ini meski tempatnya mungil tapi masakannya sangat autentik.",
        options = listOf(
            "Kedai kecil ini meski tempatnya mungil tapi masakannya sangat autentik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedai kecil ini meski tempatnya mungil tapi masakannya sangat autentik.",
        audioToSpeak = "这家小店地方虽小但菜品非常地道。"
    ),
    Exercise(
        id = "u267_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "即便 遇到 挫折 我们 也 不能 轻易 放弃",
        targetPinyin = "Jíbiàn yùdào cuòzhé wǒmen yě bùnéng qīngyì fàngqì",
        targetTranslation = "Sekalipun menghadapi hambatan, kita tidak boleh mudah menyerah.",
        options = listOf(
            "Sekalipun menghadapi hambatan, kita tidak boleh mudah menyerah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekalipun menghadapi hambatan, kita tidak boleh mudah menyerah.",
        audioToSpeak = "即便遇到挫折我们也不能轻易放弃。"
    ),
    Exercise(
        id = "u267_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 小店 地方 虽小 但 菜品 非常 地道",
        targetPinyin = "Zhèjiā xiǎodiàn dìfang suīxiǎo dàn càipǐn fēicháng dìdào",
        targetTranslation = "Kedai kecil ini meski tempatnya mungil tapi masakannya sangat autentik.",
        sentenceWithBlank = "Arti dari 「就算」 adalah ________.",
        options = listOf("kecuali jika", "meskipun", "walaupun", "kalaupun"),
        correctAnswer = "kalaupun",
        audioToSpeak = "这家小店地方虽小但菜品非常地道。"
    ),
    Exercise(
        id = "u267_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedai kecil ini meski tempatnya mungil tapi masakannya sangat autentik.",
        targetHanzi = "这家 小店 地方 虽小 但 菜品 非常 地道",
        targetPinyin = "Zhèjiā xiǎodiàn dìfang suīxiǎo dàn càipǐn fēicháng dìdào",
        wordChips = listOf("但:dàn", "虽小:suīxiǎo", "这家:Zhèjiā", "地道:dìdào", "非常:fēicháng", "小店:xiǎodiàn", "菜品:càipǐn", "地方:dìfang"),
        correctAnswer = "这家,小店,地方,虽小,但,菜品,非常,地道",
        illustrationRes = 0,
        audioToSpeak = "这家小店地方虽小但菜品非常地道。"
    ),
    Exercise(
        id = "u267_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekalipun menghadapi hambatan, kita tidak boleh mudah menyerah.",
        targetHanzi = "即便 遇到 挫折 我们 也 不能 轻易 放弃",
        targetPinyin = "Jíbiàn yùdào cuòzhé wǒmen yě bùnéng qīngyì fàngqì",
        wordChips = listOf("不能:bùnéng", "我们:wǒmen", "即便:Jíbiàn", "遇到:yùdào", "挫折:cuòzhé", "轻易:qīngyì", "放弃:fàngqì", "也:yě"),
        correctAnswer = "即便,遇到,挫折,我们,也,不能,轻易,放弃",
        audioToSpeak = "即便遇到挫折我们也不能轻易放弃。"
    )
)
