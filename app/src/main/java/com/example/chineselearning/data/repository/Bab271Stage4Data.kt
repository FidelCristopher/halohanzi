package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 271 - Stage 4: Prioritas, Keterkaitan & Hingga Tanggal
 * Kosakata: 优先 (yōuxiān), 关联 (guānlián), 截至 (jiézhì)
 */

val bab271Stage4Part1Exercises = listOf(
    Exercise(
        id = "u271_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公交车上请优先给老人和孕妇让座",
        targetPinyin = "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò",
        targetTranslation = "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.",
        dialogueSpeakerText = "截至今天中午已有两千人报名参加活动",
        dialogueSpeakerPinyin = "Jiézhì jīntiān zhōngwǔ yǐyǒu liǎngqiānrén bàomíng cānjiā huódòng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上请:shàngqǐng", "孕妇:yùnfù", "和:hé", "公交车:Gōngjiāochē", "老人:lǎorén", "让座:ràngzuò", "优先:yōuxiān", "给:gěi"),
        correctAnswer = "公交车,上请,优先,给,老人,和,孕妇,让座",
        audioToSpeak = "公交车上请优先给老人和孕妇让座。"
    ),
    Exercise(
        id = "u271_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "截至今天中午已有两千人报名参加活动",
        targetPinyin = "Jiézhì jīntiān zhōngwǔ yǐyǒu liǎngqiānrén bàomíng cānjiā huódòng",
        targetTranslation = "Hingga siang ini sudah ada dua ribu orang mendaftar acara.",
        dialogueSpeakerText = "公交车上请优先给老人和孕妇让座",
        dialogueSpeakerPinyin = "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("截至:Jiézhì", "参加:cānjiā", "两千人:liǎngqiānrén", "报名:bàomíng", "活动:huódòng", "今天:jīntiān", "已有:yǐyǒu", "中午:zhōngwǔ"),
        correctAnswer = "截至,今天,中午,已有,两千人,报名,参加,活动",
        audioToSpeak = "截至今天中午已有两千人报名参加活动。"
    ),
    Exercise(
        id = "u271_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公交车上请优先给老人和孕妇让座",
        targetPinyin = "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò",
        targetTranslation = "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.",
        sentenceWithBlank = "____ 上请 优先 给 老人 和 孕妇 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公交车:Gōngjiāochē", "让座:ràngzuò", "上请:shàngqǐng", "孕妇:yùnfù"),
        correctAnswer = "公交车,让座",
        audioToSpeak = "公交车上请优先给老人和孕妇让座。"
    ),
    Exercise(
        id = "u271_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "截至今天中午已有两千人报名参加活动",
        targetPinyin = "Jiézhì jīntiān zhōngwǔ yǐyǒu liǎngqiānrén bàomíng cānjiā huódòng",
        targetTranslation = "Hingga siang ini sudah ada dua ribu orang mendaftar acara.",
        sentenceWithBlank = "____ 今天 中午 已有 两千人 报名 参加 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("截至:Jiézhì", "活动:huódòng", "参加:cānjiā", "两千人:liǎngqiānrén"),
        correctAnswer = "截至,活动",
        audioToSpeak = "截至今天中午已有两千人报名参加活动。"
    ),
    Exercise(
        id = "u271_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优先",
        targetPinyin = "yōuxiān",
        targetTranslation = "prioritas / diutamakan",
        correctAnswer = "prioritas / diutamakan",
        audioToSpeak = "优先",
        pictureOptions = listOf(
            PictureOption("u271_s4_p1_p1_1", "prioritas / diutamakan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s4_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u271_s4_p1_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u271_s4_p1_p1_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u271_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关联",
        targetPinyin = "guānlián",
        targetTranslation = "berkaitan / terhubung",
        correctAnswer = "berkaitan / terhubung",
        audioToSpeak = "关联",
        pictureOptions = listOf(
            PictureOption("u271_s4_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u271_s4_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u271_s4_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u271_s4_p1_p2_1", "berkaitan / terhubung", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u271_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s4_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u271_s4_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u271_s4_p1_q3_pc1_opt2", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s4_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u271_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s4_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u271_s4_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u271_s4_p1_q3_pc2_opt4", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s4_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u271_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s4_p1_q3_1", "优先", "yōuxiān", "prioritas / diutamakan"),
            MatchPairItem("u271_s4_p1_q3_2", "关联", "guānlián", "berkaitan / terhubung"),
            MatchPairItem("u271_s4_p1_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s4_p1_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prioritas / diutamakan",
        sentenceWithBlank = "优先 (________)",
        targetHanzi = "优先",
        targetPinyin = "yōuxiān",
        correctAnswer = "youxian",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "优先"
    ),
    Exercise(
        id = "u271_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkaitan / terhubung",
        sentenceWithBlank = "关联 (________)",
        targetHanzi = "关联",
        targetPinyin = "guānlián",
        correctAnswer = "guanlian",
        keyboardKeys = listOf("g", "u", "a", "n", "l", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "关联"
    ),
    Exercise(
        id = "u271_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公交车 上请 优先 给 老人 和 孕妇 让座",
        targetPinyin = "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò",
        targetTranslation = "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.",
        options = listOf(
            "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.",
        audioToSpeak = "公交车上请优先给老人和孕妇让座。"
    ),
    Exercise(
        id = "u271_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "截至 今天 中午 已有 两千人 报名 参加 活动",
        targetPinyin = "Jiézhì jīntiān zhōngwǔ yǐyǒu liǎngqiānrén bàomíng cānjiā huódòng",
        targetTranslation = "Hingga siang ini sudah ada dua ribu orang mendaftar acara.",
        options = listOf(
            "Hingga siang ini sudah ada dua ribu orang mendaftar acara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hingga siang ini sudah ada dua ribu orang mendaftar acara.",
        audioToSpeak = "截至今天中午已有两千人报名参加活动。"
    ),
    Exercise(
        id = "u271_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公交车 上请 优先 给 老人 和 孕妇 让座",
        targetPinyin = "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò",
        targetTranslation = "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.",
        sentenceWithBlank = "Arti dari 「优先」 adalah ________.",
        options = listOf("poin utama", "unsur penting", "menimbang", "prioritas"),
        correctAnswer = "prioritas",
        audioToSpeak = "公交车上请优先给老人和孕妇让座。"
    ),
    Exercise(
        id = "u271_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.",
        targetHanzi = "公交车 上请 优先 给 老人 和 孕妇 让座",
        targetPinyin = "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò",
        wordChips = listOf("上请:shàngqǐng", "孕妇:yùnfù", "和:hé", "公交车:Gōngjiāochē", "老人:lǎorén", "让座:ràngzuò", "优先:yōuxiān", "给:gěi"),
        correctAnswer = "公交车,上请,优先,给,老人,和,孕妇,让座",
        illustrationRes = 0,
        audioToSpeak = "公交车上请优先给老人和孕妇让座。"
    ),
    Exercise(
        id = "u271_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hingga siang ini sudah ada dua ribu orang mendaftar acara.",
        targetHanzi = "截至 今天 中午 已有 两千人 报名 参加 活动",
        targetPinyin = "Jiézhì jīntiān zhōngwǔ yǐyǒu liǎngqiānrén bàomíng cānjiā huódòng",
        wordChips = listOf("截至:Jiézhì", "参加:cānjiā", "两千人:liǎngqiānrén", "报名:bàomíng", "活动:huódòng", "今天:jīntiān", "已有:yǐyǒu", "中午:zhōngwǔ"),
        correctAnswer = "截至,今天,中午,已有,两千人,报名,参加,活动",
        audioToSpeak = "截至今天中午已有两千人报名参加活动。"
    )
)

val bab271Stage4Part2Exercises = listOf(
    Exercise(
        id = "u271_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关联",
        targetPinyin = "guānlián",
        targetTranslation = "berkaitan / terhubung",
        correctAnswer = "berkaitan / terhubung",
        audioToSpeak = "关联",
        pictureOptions = listOf(
            PictureOption("u271_s4_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u271_s4_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u271_s4_p2_p1_1", "berkaitan / terhubung", "", R.drawable.art_work_clipboard, true),
            PictureOption("u271_s4_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u271_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "截至",
        targetPinyin = "jiézhì",
        targetTranslation = "hingga (waktu tertentu)",
        correctAnswer = "hingga (waktu tertentu)",
        audioToSpeak = "截至",
        pictureOptions = listOf(
            PictureOption("u271_s4_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u271_s4_p2_p2_1", "hingga (waktu tertentu)", "", R.drawable.art_time_clock, true),
            PictureOption("u271_s4_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u271_s4_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u271_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s4_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u271_s4_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u271_s4_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u271_s4_p2_q3_pc1_opt1", "poin utama", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u271_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s4_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u271_s4_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u271_s4_p2_q3_pc2_opt4", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s4_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u271_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s4_p2_q3_1", "关联", "guānlián", "berkaitan / terhubung"),
            MatchPairItem("u271_s4_p2_q3_2", "截至", "jiézhì", "hingga (waktu tertentu)"),
            MatchPairItem("u271_s4_p2_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s4_p2_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkaitan / terhubung",
        sentenceWithBlank = "关联 (________)",
        targetHanzi = "关联",
        targetPinyin = "guānlián",
        correctAnswer = "guanlian",
        keyboardKeys = listOf("g", "u", "a", "n", "l", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "关联"
    ),
    Exercise(
        id = "u271_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga (waktu tertentu)",
        sentenceWithBlank = "截至 (________)",
        targetHanzi = "截至",
        targetPinyin = "jiézhì",
        correctAnswer = "jiezhi",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "截至"
    ),
    Exercise(
        id = "u271_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "良好 睡眠 和 第二天 的 效率 密切 关联",
        targetPinyin = "Liánghǎo shuìmián hé dì'èrtiān de xiàolǜ mìqiè guānlián",
        targetTranslation = "Tidur yang baik berkaitan erat dengan efisiensi keesokan harinya.",
        options = listOf(
            "Tidur yang baik berkaitan erat dengan efisiensi keesokan harinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidur yang baik berkaitan erat dengan efisiensi keesokan harinya.",
        audioToSpeak = "良好睡眠和第二天的效率密切关联。"
    ),
    Exercise(
        id = "u271_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办理 登机 时 会员 可以 享受 优先 登机",
        targetPinyin = "Bànlǐ dēngjī shí huìyuán kěyǐ xiǎngshòu yōuxiān dēngjī",
        targetTranslation = "Saat naik pesawat, anggota dapat menikmati prioritas naik lebih dulu.",
        options = listOf(
            "Saat naik pesawat, anggota dapat menikmati prioritas naik lebih dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat naik pesawat, anggota dapat menikmati prioritas naik lebih dulu.",
        audioToSpeak = "办理登机时会员可以享受优先登机。"
    ),
    Exercise(
        id = "u271_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "良好 睡眠 和 第二天 的 效率 密切 关联",
        targetPinyin = "Liánghǎo shuìmián hé dì'èrtiān de xiàolǜ mìqiè guānlián",
        targetTranslation = "Tidur yang baik berkaitan erat dengan efisiensi keesokan harinya.",
        sentenceWithBlank = "Tidur yang baik ________ erat dengan efisiensi keesokan harinya.",
        options = listOf("berkaitan", "menimbang", "poin utama", "unsur penting"),
        correctAnswer = "berkaitan",
        audioToSpeak = "良好睡眠和第二天的效率密切关联。"
    ),
    Exercise(
        id = "u271_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidur yang baik berkaitan erat dengan efisiensi keesokan harinya.",
        targetHanzi = "良好 睡眠 和 第二天 的 效率 密切 关联",
        targetPinyin = "Liánghǎo shuìmián hé dì'èrtiān de xiàolǜ mìqiè guānlián",
        wordChips = listOf("良好:Liánghǎo", "的:de", "效率:xiàolǜ", "第二天:dì'èrtiān", "密切:mìqiè", "睡眠:shuìmián", "和:hé", "关联:guānlián"),
        correctAnswer = "良好,睡眠,和,第二天,的,效率,密切,关联",
        illustrationRes = 0,
        audioToSpeak = "良好睡眠和第二天的效率密切关联。"
    ),
    Exercise(
        id = "u271_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat naik pesawat, anggota dapat menikmati prioritas naik lebih dulu.",
        targetHanzi = "办理 登机 时 会员 可以 享受 优先 登机",
        targetPinyin = "Bànlǐ dēngjī shí huìyuán kěyǐ xiǎngshòu yōuxiān dēngjī",
        wordChips = listOf("可以:kěyǐ", "登机:dēngjī", "办理:Bànlǐ", "会员:huìyuán", "登机:dēngjī", "优先:yōuxiān", "享受:xiǎngshòu", "时:shí"),
        correctAnswer = "办理,登机,时,会员,可以,享受,优先,登机",
        audioToSpeak = "办理登机时会员可以享受优先登机。"
    )
)
