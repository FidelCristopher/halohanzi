package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 241 - Stage 7: Dada & Pembuluh Darah
 * Kosakata: 胸 (xiōng), 血管 (xuèguǎn)
 */

val bab241Stage7Part1Exercises = listOf(
    Exercise(
        id = "u241_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "走路时要挺起胸保持良好姿势",
        targetPinyin = "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì",
        targetTranslation = "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.",
        dialogueSpeakerText = "多吃蔬菜有助于保护血管健康",
        dialogueSpeakerPinyin = "Duō chī shūcài yǒuzhùyú bǎohù xuèguǎn jiànkāng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("挺起:tǐngqǐ", "良好:liánghǎo", "时:shí", "要:yào", "走路:Zǒulù", "胸:xiōng", "保持:bǎochí", "姿势:zīshì"),
        correctAnswer = "走路,时,要,挺起,胸,保持,良好,姿势",
        audioToSpeak = "走路时要挺起胸保持良好姿势。"
    ),
    Exercise(
        id = "u241_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多吃蔬菜有助于保护血管健康",
        targetPinyin = "Duō chī shūcài yǒuzhùyú bǎohù xuèguǎn jiànkāng",
        targetTranslation = "Banyak makan sayuran membantu menjaga kesehatan pembuluh darah.",
        dialogueSpeakerText = "走路时要挺起胸保持良好姿势",
        dialogueSpeakerPinyin = "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("蔬菜:shūcài", "有助于:yǒuzhùyú", "血管:xuèguǎn", "吃:chī", "保护:bǎohù", "健康:jiànkāng", "多:Duō"),
        correctAnswer = "多,吃,蔬菜,有助于,保护,血管,健康",
        audioToSpeak = "多吃蔬菜有助于保护血管健康。"
    ),
    Exercise(
        id = "u241_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "走路时要挺起胸保持良好姿势",
        targetPinyin = "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì",
        targetTranslation = "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.",
        sentenceWithBlank = "____ 时 要 挺起 胸 保持 良好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("走路:Zǒulù", "姿势:zīshì", "挺起:tǐngqǐ", "良好:liánghǎo"),
        correctAnswer = "走路,姿势",
        audioToSpeak = "走路时要挺起胸保持良好姿势。"
    ),
    Exercise(
        id = "u241_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多吃蔬菜有助于保护血管健康",
        targetPinyin = "Duō chī shūcài yǒuzhùyú bǎohù xuèguǎn jiànkāng",
        targetTranslation = "Banyak makan sayuran membantu menjaga kesehatan pembuluh darah.",
        sentenceWithBlank = "____ 吃 蔬菜 有助于 保护 血管 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "健康:jiànkāng", "蔬菜:shūcài", "有助于:yǒuzhùyú"),
        correctAnswer = "多,健康",
        audioToSpeak = "多吃蔬菜有助于保护血管健康。"
    ),
    Exercise(
        id = "u241_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胸",
        targetPinyin = "xiōng",
        targetTranslation = "dada",
        correctAnswer = "dada",
        audioToSpeak = "胸",
        pictureOptions = listOf(
            PictureOption("u241_s7_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u241_s7_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u241_s7_p1_p1_1", "dada", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u241_s7_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u241_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血管",
        targetPinyin = "xuèguǎn",
        targetTranslation = "pembuluh darah",
        correctAnswer = "pembuluh darah",
        audioToSpeak = "血管",
        pictureOptions = listOf(
            PictureOption("u241_s7_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u241_s7_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u241_s7_p1_p2_1", "pembuluh darah", "", R.drawable.art_med_emergency, true),
            PictureOption("u241_s7_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u241_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s7_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u241_s7_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u241_s7_p1_q3_pc1_opt2", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s7_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u241_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s7_p1_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u241_s7_p1_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u241_s7_p1_q3_pc2_opt3", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s7_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u241_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s7_p1_q3_1", "胸", "xiōng", "dada"),
            MatchPairItem("u241_s7_p1_q3_2", "血管", "xuèguǎn", "pembuluh darah"),
            MatchPairItem("u241_s7_p1_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s7_p1_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dada",
        sentenceWithBlank = "胸 (________)",
        targetHanzi = "胸",
        targetPinyin = "xiōng",
        correctAnswer = "xiong",
        keyboardKeys = listOf("x", "i", "o", "n", "g", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "胸"
    ),
    Exercise(
        id = "u241_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pembuluh darah",
        sentenceWithBlank = "血管 (________)",
        targetHanzi = "血管",
        targetPinyin = "xuèguǎn",
        correctAnswer = "xueguan",
        keyboardKeys = listOf("x", "u", "e", "g", "a", "n", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "血管"
    ),
    Exercise(
        id = "u241_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走路 时 要 挺起 胸 保持 良好 姿势",
        targetPinyin = "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì",
        targetTranslation = "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.",
        options = listOf(
            "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.",
        audioToSpeak = "走路时要挺起胸保持良好姿势。"
    ),
    Exercise(
        id = "u241_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 吃 蔬菜 有助于 保护 血管 健康",
        targetPinyin = "Duō chī shūcài yǒuzhùyú bǎohù xuèguǎn jiànkāng",
        targetTranslation = "Banyak makan sayuran membantu menjaga kesehatan pembuluh darah.",
        options = listOf(
            "Banyak makan sayuran membantu menjaga kesehatan pembuluh darah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak makan sayuran membantu menjaga kesehatan pembuluh darah.",
        audioToSpeak = "多吃蔬菜有助于保护血管健康。"
    ),
    Exercise(
        id = "u241_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "走路 时 要 挺起 胸 保持 良好 姿势",
        targetPinyin = "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì",
        targetTranslation = "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.",
        sentenceWithBlank = "Saat berjalan, busungkan ________ untuk menjaga postur tubuh yang baik.",
        options = listOf("dada", "pembagian kerja", "pengawas", "berkoordinasi"),
        correctAnswer = "dada",
        audioToSpeak = "走路时要挺起胸保持良好姿势。"
    ),
    Exercise(
        id = "u241_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.",
        targetHanzi = "走路 时 要 挺起 胸 保持 良好 姿势",
        targetPinyin = "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì",
        wordChips = listOf("挺起:tǐngqǐ", "良好:liánghǎo", "时:shí", "要:yào", "走路:Zǒulù", "胸:xiōng", "保持:bǎochí", "姿势:zīshì"),
        correctAnswer = "走路,时,要,挺起,胸,保持,良好,姿势",
        illustrationRes = 0,
        audioToSpeak = "走路时要挺起胸保持良好姿势。"
    ),
    Exercise(
        id = "u241_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Banyak makan sayuran membantu menjaga kesehatan pembuluh darah.",
        targetHanzi = "多 吃 蔬菜 有助于 保护 血管 健康",
        targetPinyin = "Duō chī shūcài yǒuzhùyú bǎohù xuèguǎn jiànkāng",
        wordChips = listOf("蔬菜:shūcài", "有助于:yǒuzhùyú", "血管:xuèguǎn", "吃:chī", "保护:bǎohù", "健康:jiànkāng", "多:Duō"),
        correctAnswer = "多,吃,蔬菜,有助于,保护,血管,健康",
        audioToSpeak = "多吃蔬菜有助于保护血管健康。"
    )
)

val bab241Stage7Part2Exercises = listOf(
    Exercise(
        id = "u241_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胸",
        targetPinyin = "xiōng",
        targetTranslation = "dada",
        correctAnswer = "dada",
        audioToSpeak = "胸",
        pictureOptions = listOf(
            PictureOption("u241_s7_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u241_s7_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u241_s7_p2_p1_1", "dada", "", R.drawable.art_edu_study, true),
            PictureOption("u241_s7_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u241_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血管",
        targetPinyin = "xuèguǎn",
        targetTranslation = "pembuluh darah",
        correctAnswer = "pembuluh darah",
        audioToSpeak = "血管",
        pictureOptions = listOf(
            PictureOption("u241_s7_p2_p2_1", "pembuluh darah", "", R.drawable.art_med_emergency, true),
            PictureOption("u241_s7_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u241_s7_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u241_s7_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u241_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s7_p2_q3_pc1_opt3", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s7_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u241_s7_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u241_s7_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u241_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s7_p2_q3_pc2_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u241_s7_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u241_s7_p2_q3_pc2_opt1", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s7_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u241_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s7_p2_q3_1", "胸", "xiōng", "dada"),
            MatchPairItem("u241_s7_p2_q3_2", "血管", "xuèguǎn", "pembuluh darah"),
            MatchPairItem("u241_s7_p2_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s7_p2_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dada",
        sentenceWithBlank = "胸 (________)",
        targetHanzi = "胸",
        targetPinyin = "xiōng",
        correctAnswer = "xiong",
        keyboardKeys = listOf("x", "i", "o", "n", "g", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "胸"
    ),
    Exercise(
        id = "u241_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pembuluh darah",
        sentenceWithBlank = "血管 (________)",
        targetHanzi = "血管",
        targetPinyin = "xuèguǎn",
        correctAnswer = "xueguan",
        keyboardKeys = listOf("x", "u", "e", "g", "a", "n", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "血管"
    ),
    Exercise(
        id = "u241_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "适度 运动 能 让 血管 更 有 弹性",
        targetPinyin = "Shìdù yùndòng néng ràng xuèguǎn gèng yǒu tánxìng",
        targetTranslation = "Olahraga teratur dapat membuat pembuluh darah lebih elastis.",
        options = listOf(
            "Olahraga teratur dapat membuat pembuluh darah lebih elastis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Olahraga teratur dapat membuat pembuluh darah lebih elastis.",
        audioToSpeak = "适度运动能让血管更有弹性。"
    ),
    Exercise(
        id = "u241_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 拍了拍 胸 自信地 表示 没问题",
        targetPinyin = "Tā pāilepāi xiōng zìxìnde biǎoshì méiwèntí",
        targetTranslation = "Dia menepuk dadanya dan berkata dengan percaya diri bahwa tidak masalah.",
        options = listOf(
            "Dia menepuk dadanya dan berkata dengan percaya diri bahwa tidak masalah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia menepuk dadanya dan berkata dengan percaya diri bahwa tidak masalah.",
        audioToSpeak = "他拍了拍胸自信地表示没问题。"
    ),
    Exercise(
        id = "u241_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "适度 运动 能 让 血管 更 有 弹性",
        targetPinyin = "Shìdù yùndòng néng ràng xuèguǎn gèng yǒu tánxìng",
        targetTranslation = "Olahraga teratur dapat membuat pembuluh darah lebih elastis.",
        sentenceWithBlank = "Arti dari 「胸」 adalah ________.",
        options = listOf("pembagian kerja", "dada", "berkoordinasi", "pengawas"),
        correctAnswer = "dada",
        audioToSpeak = "适度运动能让血管更有弹性。"
    ),
    Exercise(
        id = "u241_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga teratur dapat membuat pembuluh darah lebih elastis.",
        targetHanzi = "适度 运动 能 让 血管 更 有 弹性",
        targetPinyin = "Shìdù yùndòng néng ràng xuèguǎn gèng yǒu tánxìng",
        wordChips = listOf("血管:xuèguǎn", "更:gèng", "让:ràng", "有:yǒu", "能:néng", "运动:yùndòng", "适度:Shìdù", "弹性:tánxìng"),
        correctAnswer = "适度,运动,能,让,血管,更,有,弹性",
        illustrationRes = 0,
        audioToSpeak = "适度运动能让血管更有弹性。"
    ),
    Exercise(
        id = "u241_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia menepuk dadanya dan berkata dengan percaya diri bahwa tidak masalah.",
        targetHanzi = "他 拍了拍 胸 自信地 表示 没问题",
        targetPinyin = "Tā pāilepāi xiōng zìxìnde biǎoshì méiwèntí",
        wordChips = listOf("他:Tā", "拍了拍:pāilepāi", "胸:xiōng", "自信地:zìxìnde", "没问题:méiwèntí", "表示:biǎoshì"),
        correctAnswer = "他,拍了拍,胸,自信地,表示,没问题",
        audioToSpeak = "他拍了拍胸自信地表示没问题。"
    )
)
