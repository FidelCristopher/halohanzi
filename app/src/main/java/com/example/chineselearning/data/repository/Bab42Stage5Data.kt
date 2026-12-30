package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 42 - Stage 5: Izin Cuti, Berlibur Cuti & Pelayanan
 * Kosakata: 请假 (qǐngjià), 休假 (xiūjià), 服务 (fúwù)
 */

val bab42Stage5Part1Exercises = listOf(
    Exercise(
        id = "u42_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "身体不舒服可以请假",
        targetPinyin = "Shēntǐ bùshūfu kěyǐ qǐngjià",
        targetTranslation = "Kalau kurang enak badan boleh izin cuti.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请假:qǐngjià", "可以:kěyǐ", "身体:Shēntǐ", "不舒服:bùshūfu"),
        correctAnswer = "身体,不舒服,可以,请假",
        audioToSpeak = "身体不舒服可以请假。"
    ),
    Exercise(
        id = "u42_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家酒店服务真周到",
        targetPinyin = "Zhèjiā jiǔdiàn fúwù zhēn zhōudào",
        targetTranslation = "Pelayanan hotel ini sungguh sangat baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("服务:fúwù", "周到:zhōudào", "这家:Zhèjiā", "真:zhēn", "酒店:jiǔdiàn"),
        correctAnswer = "这家,酒店,服务,真,周到",
        audioToSpeak = "这家酒店服务真周到。"
    ),
    Exercise(
        id = "u42_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "身体不舒服可以请假",
        targetPinyin = "Shēntǐ bùshūfu kěyǐ qǐngjià",
        targetTranslation = "Kalau kurang enak badan boleh izin cuti.",
        sentenceWithBlank = "____ 不舒服 可以 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("身体:Shēntǐ", "请假:qǐngjià", "可以:kěyǐ", "不舒服:bùshūfu"),
        correctAnswer = "身体,请假",
        audioToSpeak = "身体不舒服可以请假。"
    ),
    Exercise(
        id = "u42_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家酒店服务真周到",
        targetPinyin = "Zhèjiā jiǔdiàn fúwù zhēn zhōudào",
        targetTranslation = "Pelayanan hotel ini sungguh sangat baik.",
        sentenceWithBlank = "____ 酒店 服务 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "周到:zhōudào", "服务:fúwù", "真:zhēn"),
        correctAnswer = "这家,周到",
        audioToSpeak = "这家酒店服务真周到。"
    ),
    Exercise(
        id = "u42_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请假",
        targetPinyin = "qǐngjià",
        targetTranslation = "izin cuti",
        correctAnswer = "izin cuti",
        audioToSpeak = "请假",
        pictureOptions = listOf(
            PictureOption("u42_s5_p1_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s5_p1_p1_1", "izin cuti", "", R.drawable.art_tour_passport, true),
            PictureOption("u42_s5_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u42_s5_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u42_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "休假",
        targetPinyin = "xiūjià",
        targetTranslation = "berlibur cuti",
        correctAnswer = "berlibur cuti",
        audioToSpeak = "休假",
        pictureOptions = listOf(
            PictureOption("u42_s5_p1_p2_1", "berlibur cuti", "", R.drawable.art_work_office, true),
            PictureOption("u42_s5_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u42_s5_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u42_s5_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u42_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s5_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u42_s5_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u42_s5_p1_q3_pc1_opt4", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u42_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s5_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u42_s5_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u42_s5_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u42_s5_p1_q3_pc2_opt3", "rekan kerja", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u42_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p1_q3_1", "请假", "qǐngjià", "izin cuti"),
            MatchPairItem("u42_s5_p1_q3_2", "休假", "xiūjià", "berlibur cuti"),
            MatchPairItem("u42_s5_p1_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s5_p1_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "izin cuti",
        sentenceWithBlank = "请假 (________)",
        targetHanzi = "请假",
        targetPinyin = "qǐngjià",
        correctAnswer = "qingjia",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "请假"
    ),
    Exercise(
        id = "u42_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlibur cuti",
        sentenceWithBlank = "休假 (________)",
        targetHanzi = "休假",
        targetPinyin = "xiūjià",
        correctAnswer = "xiujia",
        keyboardKeys = listOf("x", "i", "u", "j", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "休假"
    ),
    Exercise(
        id = "u42_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "身体 不舒服 可以 请假",
        targetPinyin = "Shēntǐ bùshūfu kěyǐ qǐngjià",
        targetTranslation = "Kalau kurang enak badan boleh izin cuti.",
        options = listOf(
            "Kalau kurang enak badan boleh izin cuti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau kurang enak badan boleh izin cuti.",
        audioToSpeak = "身体不舒服可以请假。"
    ),
    Exercise(
        id = "u42_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 酒店 服务 真 周到",
        targetPinyin = "Zhèjiā jiǔdiàn fúwù zhēn zhōudào",
        targetTranslation = "Pelayanan hotel ini sungguh sangat baik.",
        options = listOf(
            "Pelayanan hotel ini sungguh sangat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pelayanan hotel ini sungguh sangat baik.",
        audioToSpeak = "这家酒店服务真周到。"
    ),
    Exercise(
        id = "u42_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "身体 不舒服 可以 请假",
        targetPinyin = "Shēntǐ bùshūfu kěyǐ qǐngjià",
        targetTranslation = "Kalau kurang enak badan boleh izin cuti.",
        sentenceWithBlank = "Kalau kurang enak badan boleh ________.",
        options = listOf("izin cuti", "manajer", "rekan kerja", "ruang kantor"),
        correctAnswer = "izin cuti",
        audioToSpeak = "身体不舒服可以请假。"
    ),
    Exercise(
        id = "u42_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau kurang enak badan boleh izin cuti.",
        targetHanzi = "身体 不舒服 可以 请假",
        targetPinyin = "Shēntǐ bùshūfu kěyǐ qǐngjià",
        wordChips = listOf("请假:qǐngjià", "可以:kěyǐ", "身体:Shēntǐ", "不舒服:bùshūfu"),
        correctAnswer = "身体,不舒服,可以,请假",
        illustrationRes = 0,
        audioToSpeak = "身体不舒服可以请假。"
    ),
    Exercise(
        id = "u42_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pelayanan hotel ini sungguh sangat baik.",
        targetHanzi = "这家 酒店 服务 真 周到",
        targetPinyin = "Zhèjiā jiǔdiàn fúwù zhēn zhōudào",
        wordChips = listOf("服务:fúwù", "周到:zhōudào", "这家:Zhèjiā", "真:zhēn", "酒店:jiǔdiàn"),
        correctAnswer = "这家,酒店,服务,真,周到",
        audioToSpeak = "这家酒店服务真周到。"
    )
)

val bab42Stage5Part2Exercises = listOf(
    Exercise(
        id = "u42_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "休假",
        targetPinyin = "xiūjià",
        targetTranslation = "berlibur cuti",
        correctAnswer = "berlibur cuti",
        audioToSpeak = "休假",
        pictureOptions = listOf(
            PictureOption("u42_s5_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u42_s5_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u42_s5_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u42_s5_p2_p1_1", "berlibur cuti", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u42_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服务",
        targetPinyin = "fúwù",
        targetTranslation = "pelayanan",
        correctAnswer = "pelayanan",
        audioToSpeak = "服务",
        pictureOptions = listOf(
            PictureOption("u42_s5_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u42_s5_p2_p2_1", "pelayanan", "", R.drawable.art_person_flight_attendant, true),
            PictureOption("u42_s5_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u42_s5_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u42_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u42_s5_p2_q3_pc1_opt2", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s5_p2_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u42_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u42_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s5_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u42_s5_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u42_s5_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u42_s5_p2_q3_pc2_opt1", "rekan kerja", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u42_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p2_q3_1", "休假", "xiūjià", "berlibur cuti"),
            MatchPairItem("u42_s5_p2_q3_2", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u42_s5_p2_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s5_p2_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlibur cuti",
        sentenceWithBlank = "休假 (________)",
        targetHanzi = "休假",
        targetPinyin = "xiūjià",
        correctAnswer = "xiujia",
        keyboardKeys = listOf("x", "i", "u", "j", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "休假"
    ),
    Exercise(
        id = "u42_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelayanan",
        sentenceWithBlank = "服务 (________)",
        targetHanzi = "服务",
        targetPinyin = "fúwù",
        correctAnswer = "fuwu",
        keyboardKeys = listOf("f", "u", "w", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "服务"
    ),
    Exercise(
        id = "u42_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年底我 打算申请 三天年假 好好 休假陪 家人",
        targetPinyin = "Niándǐwǒ dǎsuànshēnqǐng sāntiānniánjià hǎohāo xiūjiàpéi jiārén",
        targetTranslation = "Akhir tahun saya berencana mengajukan tiga hari cuti tahunan menemani keluarga.",
        options = listOf(
            "Akhir tahun saya berencana mengajukan tiga hari cuti tahunan menemani keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir tahun saya berencana mengajukan tiga hari cuti tahunan menemani keluarga.",
        audioToSpeak = "年底我打算申请三天年假好好休假陪家人。"
    ),
    Exercise(
        id = "u42_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真诚 耐心的 服务能让 顾客 感到 宾至如归",
        targetPinyin = "Zhēnchéng nàixīnde fúwùnéngràng gùkè gǎndào bīnzhìrúguī",
        targetTranslation = "Pelayanan yang tulus dan sabar membuat pelanggan merasa seperti di rumah sendiri.",
        options = listOf(
            "Pelayanan yang tulus dan sabar membuat pelanggan merasa seperti di rumah sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pelayanan yang tulus dan sabar membuat pelanggan merasa seperti di rumah sendiri.",
        audioToSpeak = "真诚耐心的服务能让顾客感到宾至如归。"
    ),
    Exercise(
        id = "u42_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "年底我 打算申请 三天年假 好好 休假陪 家人",
        targetPinyin = "Niándǐwǒ dǎsuànshēnqǐng sāntiānniánjià hǎohāo xiūjiàpéi jiārén",
        targetTranslation = "Akhir tahun saya berencana mengajukan tiga hari cuti tahunan menemani keluarga.",
        sentenceWithBlank = "Arti dari 「休假」 adalah ________.",
        options = listOf("ruang kantor", "rekan kerja", "berlibur cuti", "manajer"),
        correctAnswer = "berlibur cuti",
        audioToSpeak = "年底我打算申请三天年假好好休假陪家人。"
    ),
    Exercise(
        id = "u42_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir tahun saya berencana mengajukan tiga hari cuti tahunan menemani keluarga.",
        targetHanzi = "年底我 打算申请 三天年假 好好 休假陪 家人",
        targetPinyin = "Niándǐwǒ dǎsuànshēnqǐng sāntiānniánjià hǎohāo xiūjiàpéi jiārén",
        wordChips = listOf("家人:jiārén", "打算申请:dǎsuànshēnqǐng", "年底我:Niándǐwǒ", "三天年假:sāntiānniánjià", "休假陪:xiūjiàpéi", "好好:hǎohāo"),
        correctAnswer = "年底我,打算申请,三天年假,好好,休假陪,家人",
        illustrationRes = 0,
        audioToSpeak = "年底我打算申请三天年假好好休假陪家人。"
    ),
    Exercise(
        id = "u42_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pelayanan yang tulus dan sabar membuat pelanggan merasa seperti di rumah sendiri.",
        targetHanzi = "真诚 耐心的 服务能让 顾客 感到 宾至如归",
        targetPinyin = "Zhēnchéng nàixīnde fúwùnéngràng gùkè gǎndào bīnzhìrúguī",
        wordChips = listOf("耐心的:nàixīnde", "感到:gǎndào", "顾客:gùkè", "真诚:Zhēnchéng", "宾至如归:bīnzhìrúguī", "服务能让:fúwùnéngràng"),
        correctAnswer = "真诚,耐心的,服务能让,顾客,感到,宾至如归",
        audioToSpeak = "真诚耐心的服务能让顾客感到宾至如归。"
    )
)
