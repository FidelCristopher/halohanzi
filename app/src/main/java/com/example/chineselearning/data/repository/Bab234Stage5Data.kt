package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 234 - Stage 5: Menyerukan, Memelopori & Setiap
 * Kosakata: 号召 (hàozhào), 率先 (shuàixiān), 凡是 (fánshì)
 */

val bab234Stage5Part1Exercises = listOf(
    Exercise(
        id = "u234_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "社区号召居民一起做好垃圾分类",
        targetPinyin = "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi",
        targetTranslation = "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.",
        dialogueSpeakerText = "他率先提出了一个环保新方案",
        dialogueSpeakerPinyin = "Tā shuàixiān tíchū le yígè huánbǎo xīn fāng'àn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一起:yìqǐ", "居民:jūmín", "号召:hàozhào", "垃圾:lājī", "社区:Shèqū", "分类:fēnlèi", "做好:zuòhǎo"),
        correctAnswer = "社区,号召,居民,一起,做好,垃圾,分类",
        audioToSpeak = "社区号召居民一起做好垃圾分类。"
    ),
    Exercise(
        id = "u234_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他率先提出了一个环保新方案",
        targetPinyin = "Tā shuàixiān tíchū le yígè huánbǎo xīn fāng'àn",
        targetTranslation = "Dia lebih dulu mengajukan rencana baru yang ramah lingkungan.",
        dialogueSpeakerText = "社区号召居民一起做好垃圾分类",
        dialogueSpeakerPinyin = "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("提出:tíchū", "新:xīn", "率先:shuàixiān", "环保:huánbǎo", "了:le", "一个:yígè", "他:Tā", "方案:fāng'àn"),
        correctAnswer = "他,率先,提出,了,一个,环保,新,方案",
        audioToSpeak = "他率先提出了一个环保新方案。"
    ),
    Exercise(
        id = "u234_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "社区号召居民一起做好垃圾分类",
        targetPinyin = "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi",
        targetTranslation = "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.",
        sentenceWithBlank = "____ 号召 居民 一起 做好 垃圾 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("社区:Shèqū", "分类:fēnlèi", "一起:yìqǐ", "居民:jūmín"),
        correctAnswer = "社区,分类",
        audioToSpeak = "社区号召居民一起做好垃圾分类。"
    ),
    Exercise(
        id = "u234_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他率先提出了一个环保新方案",
        targetPinyin = "Tā shuàixiān tíchū le yígè huánbǎo xīn fāng'àn",
        targetTranslation = "Dia lebih dulu mengajukan rencana baru yang ramah lingkungan.",
        sentenceWithBlank = "____ 率先 提出 了 一个 环保 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "方案:fāng'àn", "提出:tíchū", "新:xīn"),
        correctAnswer = "他,方案",
        audioToSpeak = "他率先提出了一个环保新方案。"
    ),
    Exercise(
        id = "u234_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "号召",
        targetPinyin = "hàozhào",
        targetTranslation = "menyerukan / mengajak",
        correctAnswer = "menyerukan / mengajak",
        audioToSpeak = "号召",
        pictureOptions = listOf(
            PictureOption("u234_s5_p1_p1_1", "menyerukan / mengajak", "", R.drawable.art_cal_today, true),
            PictureOption("u234_s5_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u234_s5_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u234_s5_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u234_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "率先",
        targetPinyin = "shuàixiān",
        targetTranslation = "memelopori / lebih dulu",
        correctAnswer = "memelopori / lebih dulu",
        audioToSpeak = "率先",
        pictureOptions = listOf(
            PictureOption("u234_s5_p1_p2_1", "memelopori / lebih dulu", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u234_s5_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u234_s5_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u234_s5_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u234_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s5_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u234_s5_p1_q3_pc1_opt4", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s5_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u234_s5_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u234_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s5_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u234_s5_p1_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u234_s5_p1_q3_pc2_opt4", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s5_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u234_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s5_p1_q3_1", "号召", "hàozhào", "menyerukan / mengajak"),
            MatchPairItem("u234_s5_p1_q3_2", "率先", "shuàixiān", "memelopori / lebih dulu"),
            MatchPairItem("u234_s5_p1_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s5_p1_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerukan / mengajak",
        sentenceWithBlank = "号召 (________)",
        targetHanzi = "号召",
        targetPinyin = "hàozhào",
        correctAnswer = "haozhao",
        keyboardKeys = listOf("h", "a", "o", "z", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "号召"
    ),
    Exercise(
        id = "u234_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memelopori / lebih dulu",
        sentenceWithBlank = "率先 (________)",
        targetHanzi = "率先",
        targetPinyin = "shuàixiān",
        correctAnswer = "shuaixian",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "x", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "率先"
    ),
    Exercise(
        id = "u234_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社区 号召 居民 一起 做好 垃圾 分类",
        targetPinyin = "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi",
        targetTranslation = "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.",
        options = listOf(
            "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.",
        audioToSpeak = "社区号召居民一起做好垃圾分类。"
    ),
    Exercise(
        id = "u234_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 率先 提出 了 一个 环保 新 方案",
        targetPinyin = "Tā shuàixiān tíchū le yígè huánbǎo xīn fāng'àn",
        targetTranslation = "Dia lebih dulu mengajukan rencana baru yang ramah lingkungan.",
        options = listOf(
            "Dia lebih dulu mengajukan rencana baru yang ramah lingkungan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia lebih dulu mengajukan rencana baru yang ramah lingkungan.",
        audioToSpeak = "他率先提出了一个环保新方案。"
    ),
    Exercise(
        id = "u234_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "社区 号召 居民 一起 做好 垃圾 分类",
        targetPinyin = "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi",
        targetTranslation = "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.",
        sentenceWithBlank = "Komunitas ________ warga agar bersama-sama memilah sampah dengan baik.",
        options = listOf("mengirimkan", "menyerukan", "menyampaikan", "komunikasi"),
        correctAnswer = "menyerukan",
        audioToSpeak = "社区号召居民一起做好垃圾分类。"
    ),
    Exercise(
        id = "u234_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.",
        targetHanzi = "社区 号召 居民 一起 做好 垃圾 分类",
        targetPinyin = "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi",
        wordChips = listOf("一起:yìqǐ", "居民:jūmín", "号召:hàozhào", "垃圾:lājī", "社区:Shèqū", "分类:fēnlèi", "做好:zuòhǎo"),
        correctAnswer = "社区,号召,居民,一起,做好,垃圾,分类",
        illustrationRes = 0,
        audioToSpeak = "社区号召居民一起做好垃圾分类。"
    ),
    Exercise(
        id = "u234_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia lebih dulu mengajukan rencana baru yang ramah lingkungan.",
        targetHanzi = "他 率先 提出 了 一个 环保 新 方案",
        targetPinyin = "Tā shuàixiān tíchū le yígè huánbǎo xīn fāng'àn",
        wordChips = listOf("提出:tíchū", "新:xīn", "率先:shuàixiān", "环保:huánbǎo", "了:le", "一个:yígè", "他:Tā", "方案:fāng'àn"),
        correctAnswer = "他,率先,提出,了,一个,环保,新,方案",
        audioToSpeak = "他率先提出了一个环保新方案。"
    )
)

val bab234Stage5Part2Exercises = listOf(
    Exercise(
        id = "u234_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "率先",
        targetPinyin = "shuàixiān",
        targetTranslation = "memelopori / lebih dulu",
        correctAnswer = "memelopori / lebih dulu",
        audioToSpeak = "率先",
        pictureOptions = listOf(
            PictureOption("u234_s5_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u234_s5_p2_p1_1", "memelopori / lebih dulu", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u234_s5_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u234_s5_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u234_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凡是",
        targetPinyin = "fánshì",
        targetTranslation = "setiap / semua yang",
        correctAnswer = "setiap / semua yang",
        audioToSpeak = "凡是",
        pictureOptions = listOf(
            PictureOption("u234_s5_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u234_s5_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u234_s5_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u234_s5_p2_p2_1", "setiap / semua yang", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u234_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s5_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u234_s5_p2_q3_pc1_opt2", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s5_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u234_s5_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u234_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s5_p2_q3_pc2_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u234_s5_p2_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u234_s5_p2_q3_pc2_opt4", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s5_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u234_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s5_p2_q3_1", "率先", "shuàixiān", "memelopori / lebih dulu"),
            MatchPairItem("u234_s5_p2_q3_2", "凡是", "fánshì", "setiap / semua yang"),
            MatchPairItem("u234_s5_p2_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s5_p2_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memelopori / lebih dulu",
        sentenceWithBlank = "率先 (________)",
        targetHanzi = "率先",
        targetPinyin = "shuàixiān",
        correctAnswer = "shuaixian",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "x", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "率先"
    ),
    Exercise(
        id = "u234_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setiap / semua yang",
        sentenceWithBlank = "凡是 (________)",
        targetHanzi = "凡是",
        targetPinyin = "fánshì",
        correctAnswer = "fanshi",
        keyboardKeys = listOf("f", "a", "n", "s", "h", "i", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "凡是"
    ),
    Exercise(
        id = "u234_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "凡是 报名 参加 的 人 都 有 纪念品",
        targetPinyin = "Fánshì bàomíng cānjiā de rén dōu yǒu jìniànpǐn",
        targetTranslation = "Setiap orang yang mendaftar ikut serta akan mendapat suvenir.",
        options = listOf(
            "Setiap orang yang mendaftar ikut serta akan mendapat suvenir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap orang yang mendaftar ikut serta akan mendapat suvenir.",
        audioToSpeak = "凡是报名参加的人都有纪念品。"
    ),
    Exercise(
        id = "u234_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 号召 学生 每天 坚持 运动",
        targetPinyin = "Xuéxiào hàozhào xuésheng měitiān jiānchí yùndòng",
        targetTranslation = "Sekolah mengajak siswa untuk rutin berolahraga setiap hari.",
        options = listOf(
            "Sekolah mengajak siswa untuk rutin berolahraga setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekolah mengajak siswa untuk rutin berolahraga setiap hari.",
        audioToSpeak = "学校号召学生每天坚持运动。"
    ),
    Exercise(
        id = "u234_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "凡是 报名 参加 的 人 都 有 纪念品",
        targetPinyin = "Fánshì bàomíng cānjiā de rén dōu yǒu jìniànpǐn",
        targetTranslation = "Setiap orang yang mendaftar ikut serta akan mendapat suvenir.",
        sentenceWithBlank = "Arti dari 「率先」 adalah ________.",
        options = listOf("menyampaikan", "mengirimkan", "komunikasi", "memelopori"),
        correctAnswer = "memelopori",
        audioToSpeak = "凡是报名参加的人都有纪念品。"
    ),
    Exercise(
        id = "u234_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang yang mendaftar ikut serta akan mendapat suvenir.",
        targetHanzi = "凡是 报名 参加 的 人 都 有 纪念品",
        targetPinyin = "Fánshì bàomíng cānjiā de rén dōu yǒu jìniànpǐn",
        wordChips = listOf("有:yǒu", "纪念品:jìniànpǐn", "报名:bàomíng", "凡是:Fánshì", "参加:cānjiā", "的:de", "人:rén", "都:dōu"),
        correctAnswer = "凡是,报名,参加,的,人,都,有,纪念品",
        illustrationRes = 0,
        audioToSpeak = "凡是报名参加的人都有纪念品。"
    ),
    Exercise(
        id = "u234_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekolah mengajak siswa untuk rutin berolahraga setiap hari.",
        targetHanzi = "学校 号召 学生 每天 坚持 运动",
        targetPinyin = "Xuéxiào hàozhào xuésheng měitiān jiānchí yùndòng",
        wordChips = listOf("学生:xuésheng", "每天:měitiān", "坚持:jiānchí", "运动:yùndòng", "号召:hàozhào", "学校:Xuéxiào"),
        correctAnswer = "学校,号召,学生,每天,坚持,运动",
        audioToSpeak = "学校号召学生每天坚持运动。"
    )
)
