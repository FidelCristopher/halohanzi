package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 254 - Stage 2: Menetapkan Harga, Timer & Lokasi
 * Kosakata: 定价 (dìngjià), 定时 (dìngshí), 定位 (dìngwèi)
 */

val bab254Stage2Part1Exercises = listOf(
    Exercise(
        id = "u254_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这款新咖啡定价亲民很受学生欢迎",
        targetPinyin = "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng",
        targetTranslation = "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.",
        dialogueSpeakerText = "我习惯睡前给空调设置定时关机",
        dialogueSpeakerPinyin = "Wǒ xíguàn shuìqián gěi kōngtiáo shèzhì dìngshí guānjī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("欢迎:huānyíng", "学生:xuésheng", "这款:Zhèkuǎn", "亲民:qīnmín", "很受:hěnshòu", "咖啡:kāfēi", "新:xīn", "定价:dìngjià"),
        correctAnswer = "这款,新,咖啡,定价,亲民,很受,学生,欢迎",
        audioToSpeak = "这款新咖啡定价亲民很受学生欢迎。"
    ),
    Exercise(
        id = "u254_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我习惯睡前给空调设置定时关机",
        targetPinyin = "Wǒ xíguàn shuìqián gěi kōngtiáo shèzhì dìngshí guānjī",
        targetTranslation = "Saya terbiasa menyetel timer mati otomatis pada AC sebelum tidur.",
        dialogueSpeakerText = "这款新咖啡定价亲民很受学生欢迎",
        dialogueSpeakerPinyin = "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("睡前:shuìqián", "空调:kōngtiáo", "定时:dìngshí", "设置:shèzhì", "我:Wǒ", "给:gěi", "关机:guānjī", "习惯:xíguàn"),
        correctAnswer = "我,习惯,睡前,给,空调,设置,定时,关机",
        audioToSpeak = "我习惯睡前给空调设置定时关机。"
    ),
    Exercise(
        id = "u254_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这款新咖啡定价亲民很受学生欢迎",
        targetPinyin = "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng",
        targetTranslation = "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.",
        sentenceWithBlank = "____ 新 咖啡 定价 亲民 很受 学生 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这款:Zhèkuǎn", "欢迎:huānyíng", "学生:xuésheng", "亲民:qīnmín"),
        correctAnswer = "这款,欢迎",
        audioToSpeak = "这款新咖啡定价亲民很受学生欢迎。"
    ),
    Exercise(
        id = "u254_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我习惯睡前给空调设置定时关机",
        targetPinyin = "Wǒ xíguàn shuìqián gěi kōngtiáo shèzhì dìngshí guānjī",
        targetTranslation = "Saya terbiasa menyetel timer mati otomatis pada AC sebelum tidur.",
        sentenceWithBlank = "____ 习惯 睡前 给 空调 设置 定时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "关机:guānjī", "睡前:shuìqián", "空调:kōngtiáo"),
        correctAnswer = "我,关机",
        audioToSpeak = "我习惯睡前给空调设置定时关机。"
    ),
    Exercise(
        id = "u254_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定价",
        targetPinyin = "dìngjià",
        targetTranslation = "penetapan harga",
        correctAnswer = "penetapan harga",
        audioToSpeak = "定价",
        pictureOptions = listOf(
            PictureOption("u254_s2_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u254_s2_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u254_s2_p1_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u254_s2_p1_p1_1", "penetapan harga", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u254_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定时",
        targetPinyin = "dìngshí",
        targetTranslation = "mengatur pewaktu / rutin",
        correctAnswer = "mengatur pewaktu / rutin",
        audioToSpeak = "定时",
        pictureOptions = listOf(
            PictureOption("u254_s2_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u254_s2_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u254_s2_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u254_s2_p1_p2_1", "mengatur pewaktu / rutin", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u254_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s2_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u254_s2_p1_q3_pc1_opt3", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s2_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u254_s2_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u254_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s2_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u254_s2_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u254_s2_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u254_s2_p1_q3_pc2_opt2", "salah paham", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u254_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s2_p1_q3_1", "定价", "dìngjià", "penetapan harga"),
            MatchPairItem("u254_s2_p1_q3_2", "定时", "dìngshí", "mengatur pewaktu / rutin"),
            MatchPairItem("u254_s2_p1_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s2_p1_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penetapan harga",
        sentenceWithBlank = "定价 (________)",
        targetHanzi = "定价",
        targetPinyin = "dìngjià",
        correctAnswer = "dingjia",
        keyboardKeys = listOf("d", "i", "n", "g", "j", "a", "e", "o", "u", "b", "h", "l"),
        audioToSpeak = "定价"
    ),
    Exercise(
        id = "u254_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengatur pewaktu / rutin",
        sentenceWithBlank = "定时 (________)",
        targetHanzi = "定时",
        targetPinyin = "dìngshí",
        correctAnswer = "dingshi",
        keyboardKeys = listOf("d", "i", "n", "g", "s", "h", "a", "e", "o", "u", "b", "j"),
        audioToSpeak = "定时"
    ),
    Exercise(
        id = "u254_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 新 咖啡 定价 亲民 很受 学生 欢迎",
        targetPinyin = "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng",
        targetTranslation = "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.",
        options = listOf(
            "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.",
        audioToSpeak = "这款新咖啡定价亲民很受学生欢迎。"
    ),
    Exercise(
        id = "u254_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 习惯 睡前 给 空调 设置 定时 关机",
        targetPinyin = "Wǒ xíguàn shuìqián gěi kōngtiáo shèzhì dìngshí guānjī",
        targetTranslation = "Saya terbiasa menyetel timer mati otomatis pada AC sebelum tidur.",
        options = listOf(
            "Saya terbiasa menyetel timer mati otomatis pada AC sebelum tidur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya terbiasa menyetel timer mati otomatis pada AC sebelum tidur.",
        audioToSpeak = "我习惯睡前给空调设置定时关机。"
    ),
    Exercise(
        id = "u254_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这款 新 咖啡 定价 亲民 很受 学生 欢迎",
        targetPinyin = "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng",
        targetTranslation = "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.",
        sentenceWithBlank = "Arti dari 「定价」 adalah ________.",
        options = listOf("salah paham", "sukses sempurna", "krisis", "penetapan harga"),
        correctAnswer = "penetapan harga",
        audioToSpeak = "这款新咖啡定价亲民很受学生欢迎。"
    ),
    Exercise(
        id = "u254_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.",
        targetHanzi = "这款 新 咖啡 定价 亲民 很受 学生 欢迎",
        targetPinyin = "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng",
        wordChips = listOf("欢迎:huānyíng", "学生:xuésheng", "这款:Zhèkuǎn", "亲民:qīnmín", "很受:hěnshòu", "咖啡:kāfēi", "新:xīn", "定价:dìngjià"),
        correctAnswer = "这款,新,咖啡,定价,亲民,很受,学生,欢迎",
        illustrationRes = 0,
        audioToSpeak = "这款新咖啡定价亲民很受学生欢迎。"
    ),
    Exercise(
        id = "u254_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya terbiasa menyetel timer mati otomatis pada AC sebelum tidur.",
        targetHanzi = "我 习惯 睡前 给 空调 设置 定时 关机",
        targetPinyin = "Wǒ xíguàn shuìqián gěi kōngtiáo shèzhì dìngshí guānjī",
        wordChips = listOf("睡前:shuìqián", "空调:kōngtiáo", "定时:dìngshí", "设置:shèzhì", "我:Wǒ", "给:gěi", "关机:guānjī", "习惯:xíguàn"),
        correctAnswer = "我,习惯,睡前,给,空调,设置,定时,关机",
        audioToSpeak = "我习惯睡前给空调设置定时关机。"
    )
)

val bab254Stage2Part2Exercises = listOf(
    Exercise(
        id = "u254_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定时",
        targetPinyin = "dìngshí",
        targetTranslation = "mengatur pewaktu / rutin",
        correctAnswer = "mengatur pewaktu / rutin",
        audioToSpeak = "定时",
        pictureOptions = listOf(
            PictureOption("u254_s2_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u254_s2_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u254_s2_p2_p1_1", "mengatur pewaktu / rutin", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u254_s2_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u254_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定位",
        targetPinyin = "dìngwèi",
        targetTranslation = "menentukan lokasi / posisi",
        correctAnswer = "menentukan lokasi / posisi",
        audioToSpeak = "定位",
        pictureOptions = listOf(
            PictureOption("u254_s2_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u254_s2_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u254_s2_p2_p2_1", "menentukan lokasi / posisi", "", R.drawable.art_city_plaza, true),
            PictureOption("u254_s2_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u254_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s2_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u254_s2_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u254_s2_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u254_s2_p2_q3_pc1_opt4", "krisis", "", R.drawable.art_med_emergency, true)
        )
    ),
    Exercise(
        id = "u254_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s2_p2_q3_pc2_opt2", "salah paham", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s2_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u254_s2_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u254_s2_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u254_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s2_p2_q3_1", "定时", "dìngshí", "mengatur pewaktu / rutin"),
            MatchPairItem("u254_s2_p2_q3_2", "定位", "dìngwèi", "menentukan lokasi / posisi"),
            MatchPairItem("u254_s2_p2_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s2_p2_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengatur pewaktu / rutin",
        sentenceWithBlank = "定时 (________)",
        targetHanzi = "定时",
        targetPinyin = "dìngshí",
        correctAnswer = "dingshi",
        keyboardKeys = listOf("d", "i", "n", "g", "s", "h", "a", "e", "o", "u", "b", "j"),
        audioToSpeak = "定时"
    ),
    Exercise(
        id = "u254_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menentukan lokasi / posisi",
        sentenceWithBlank = "定位 (________)",
        targetHanzi = "定位",
        targetPinyin = "dìngwèi",
        correctAnswer = "dingwei",
        keyboardKeys = listOf("d", "i", "n", "g", "w", "e", "a", "o", "u", "b", "h", "j"),
        audioToSpeak = "定位"
    ),
    Exercise(
        id = "u254_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "打开 手机 定位 就能 看到 附近 的 餐厅",
        targetPinyin = "Dǎkāi shǒujī dìngwèi jiùnéng kàndào fùjìn de cāntīng",
        targetTranslation = "Nyalakan lokasi ponsel untuk melihat restoran di sekitar.",
        options = listOf(
            "Nyalakan lokasi ponsel untuk melihat restoran di sekitar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Nyalakan lokasi ponsel untuk melihat restoran di sekitar.",
        audioToSpeak = "打开手机定位就能看到附近的餐厅。"
    ),
    Exercise(
        id = "u254_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 导航 的 定位 现在 非常 精准",
        targetPinyin = "Shǒujī dǎoháng de dìngwèi xiànzài fēicháng jīngzhǔn",
        targetTranslation = "Penentuan lokasi navigasi ponsel sekarang sangat akurat.",
        options = listOf(
            "Penentuan lokasi navigasi ponsel sekarang sangat akurat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penentuan lokasi navigasi ponsel sekarang sangat akurat.",
        audioToSpeak = "手机导航的定位现在非常精准。"
    ),
    Exercise(
        id = "u254_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "打开 手机 定位 就能 看到 附近 的 餐厅",
        targetPinyin = "Dǎkāi shǒujī dìngwèi jiùnéng kàndào fùjìn de cāntīng",
        targetTranslation = "Nyalakan lokasi ponsel untuk melihat restoran di sekitar.",
        sentenceWithBlank = "Arti dari 「定时」 adalah ________.",
        options = listOf("salah paham", "krisis", "sukses sempurna", "mengatur pewaktu"),
        correctAnswer = "mengatur pewaktu",
        audioToSpeak = "打开手机定位就能看到附近的餐厅。"
    ),
    Exercise(
        id = "u254_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nyalakan lokasi ponsel untuk melihat restoran di sekitar.",
        targetHanzi = "打开 手机 定位 就能 看到 附近 的 餐厅",
        targetPinyin = "Dǎkāi shǒujī dìngwèi jiùnéng kàndào fùjìn de cāntīng",
        wordChips = listOf("就能:jiùnéng", "打开:Dǎkāi", "定位:dìngwèi", "看到:kàndào", "餐厅:cāntīng", "手机:shǒujī", "的:de", "附近:fùjìn"),
        correctAnswer = "打开,手机,定位,就能,看到,附近,的,餐厅",
        illustrationRes = 0,
        audioToSpeak = "打开手机定位就能看到附近的餐厅。"
    ),
    Exercise(
        id = "u254_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Penentuan lokasi navigasi ponsel sekarang sangat akurat.",
        targetHanzi = "手机 导航 的 定位 现在 非常 精准",
        targetPinyin = "Shǒujī dǎoháng de dìngwèi xiànzài fēicháng jīngzhǔn",
        wordChips = listOf("导航:dǎoháng", "非常:fēicháng", "现在:xiànzài", "手机:Shǒujī", "的:de", "精准:jīngzhǔn", "定位:dìngwèi"),
        correctAnswer = "手机,导航,的,定位,现在,非常,精准",
        audioToSpeak = "手机导航的定位现在非常精准。"
    )
)
