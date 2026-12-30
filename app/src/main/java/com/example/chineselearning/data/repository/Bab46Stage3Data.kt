package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 46 - Stage 3: Berolahraga, Olahraga Jasmani & Gedung Olahraga
 * Kosakata: 锻炼 (duànliàn), 体育 (tǐyù), 体育馆 (tǐyùguǎn)
 */

val bab46Stage3Part1Exercises = listOf(
    Exercise(
        id = "u46_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每天坚持锻炼半小时",
        targetPinyin = "Měitiān jiānchí duànliàn bàn xiǎoshí",
        targetTranslation = "Setiap hari rutin berolahraga setengah jam.",
        dialogueSpeakerText = "新建的体育馆设施很全",
        dialogueSpeakerPinyin = "Xīnjiàn de tǐyùguǎn shèshī hěnquán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("小时:xiǎoshí", "半:bàn", "每天:Měitiān", "锻炼:duànliàn", "坚持:jiānchí"),
        correctAnswer = "每天,坚持,锻炼,半,小时",
        audioToSpeak = "每天坚持锻炼半小时。"
    ),
    Exercise(
        id = "u46_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新建的体育馆设施很全",
        targetPinyin = "Xīnjiàn de tǐyùguǎn shèshī hěnquán",
        targetTranslation = "Gedung olahraga yang baru dibangun fasilitasnya sangat lengkap.",
        dialogueSpeakerText = "每天坚持锻炼半小时",
        dialogueSpeakerPinyin = "Měitiān jiānchí duànliàn bàn xiǎoshí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新建:Xīnjiàn", "设施:shèshī", "很全:hěnquán", "体育馆:tǐyùguǎn", "的:de"),
        correctAnswer = "新建,的,体育馆,设施,很全",
        audioToSpeak = "新建的体育馆设施很全。"
    ),
    Exercise(
        id = "u46_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每天坚持锻炼半小时",
        targetPinyin = "Měitiān jiānchí duànliàn bàn xiǎoshí",
        targetTranslation = "Setiap hari rutin berolahraga setengah jam.",
        sentenceWithBlank = "____ 坚持 锻炼 半 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每天:Měitiān", "小时:xiǎoshí", "半:bàn", "锻炼:duànliàn"),
        correctAnswer = "每天,小时",
        audioToSpeak = "每天坚持锻炼半小时。"
    ),
    Exercise(
        id = "u46_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新建的体育馆设施很全",
        targetPinyin = "Xīnjiàn de tǐyùguǎn shèshī hěnquán",
        targetTranslation = "Gedung olahraga yang baru dibangun fasilitasnya sangat lengkap.",
        sentenceWithBlank = "____ 的 体育馆 设施 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新建:Xīnjiàn", "很全:hěnquán", "设施:shèshī", "体育馆:tǐyùguǎn"),
        correctAnswer = "新建,很全",
        audioToSpeak = "新建的体育馆设施很全。"
    ),
    Exercise(
        id = "u46_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锻炼",
        targetPinyin = "duànliàn",
        targetTranslation = "berolahraga / melatih fisik",
        correctAnswer = "berolahraga / melatih fisik",
        audioToSpeak = "锻炼",
        pictureOptions = listOf(
            PictureOption("u46_s3_p1_p1_1", "berolahraga / melatih fisik", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s3_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u46_s3_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u46_s3_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u46_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体育",
        targetPinyin = "tǐyù",
        targetTranslation = "olahraga jasmani",
        correctAnswer = "olahraga jasmani",
        audioToSpeak = "体育",
        pictureOptions = listOf(
            PictureOption("u46_s3_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u46_s3_p1_p2_1", "olahraga jasmani", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s3_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u46_s3_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u46_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s3_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u46_s3_p1_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u46_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u46_s3_p1_q3_pc1_opt1", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u46_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s3_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u46_s3_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u46_s3_p1_q3_pc2_opt2", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s3_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u46_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p1_q3_1", "锻炼", "duànliàn", "berolahraga / melatih fisik"),
            MatchPairItem("u46_s3_p1_q3_2", "体育", "tǐyù", "olahraga jasmani"),
            MatchPairItem("u46_s3_p1_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s3_p1_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berolahraga / melatih fisik",
        sentenceWithBlank = "锻炼 (________)",
        targetHanzi = "锻炼",
        targetPinyin = "duànliàn",
        correctAnswer = "duanlian",
        keyboardKeys = listOf("d", "u", "a", "n", "l", "i", "e", "o", "b", "g", "h", "j"),
        audioToSpeak = "锻炼"
    ),
    Exercise(
        id = "u46_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "olahraga jasmani",
        sentenceWithBlank = "体育 (________)",
        targetHanzi = "体育",
        targetPinyin = "tǐyù",
        correctAnswer = "tiyu",
        keyboardKeys = listOf("t", "i", "y", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "体育"
    ),
    Exercise(
        id = "u46_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 坚持 锻炼 半 小时",
        targetPinyin = "Měitiān jiānchí duànliàn bàn xiǎoshí",
        targetTranslation = "Setiap hari rutin berolahraga setengah jam.",
        options = listOf(
            "Setiap hari rutin berolahraga setengah jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap hari rutin berolahraga setengah jam.",
        audioToSpeak = "每天坚持锻炼半小时。"
    ),
    Exercise(
        id = "u46_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新建 的 体育馆 设施 很全",
        targetPinyin = "Xīnjiàn de tǐyùguǎn shèshī hěnquán",
        targetTranslation = "Gedung olahraga yang baru dibangun fasilitasnya sangat lengkap.",
        options = listOf(
            "Gedung olahraga yang baru dibangun fasilitasnya sangat lengkap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gedung olahraga yang baru dibangun fasilitasnya sangat lengkap.",
        audioToSpeak = "新建的体育馆设施很全。"
    ),
    Exercise(
        id = "u46_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 坚持 锻炼 半 小时",
        targetPinyin = "Měitiān jiānchí duànliàn bàn xiǎoshí",
        targetTranslation = "Setiap hari rutin berolahraga setengah jam.",
        sentenceWithBlank = "Setiap hari rutin ________ setengah jam.",
        options = listOf("berolahraga", "atlet", "pekan olahraga", "pertandingan"),
        correctAnswer = "berolahraga",
        audioToSpeak = "每天坚持锻炼半小时。"
    ),
    Exercise(
        id = "u46_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap hari rutin berolahraga setengah jam.",
        targetHanzi = "每天 坚持 锻炼 半 小时",
        targetPinyin = "Měitiān jiānchí duànliàn bàn xiǎoshí",
        wordChips = listOf("小时:xiǎoshí", "半:bàn", "每天:Měitiān", "锻炼:duànliàn", "坚持:jiānchí"),
        correctAnswer = "每天,坚持,锻炼,半,小时",
        illustrationRes = 0,
        audioToSpeak = "每天坚持锻炼半小时。"
    ),
    Exercise(
        id = "u46_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Gedung olahraga yang baru dibangun fasilitasnya sangat lengkap.",
        targetHanzi = "新建 的 体育馆 设施 很全",
        targetPinyin = "Xīnjiàn de tǐyùguǎn shèshī hěnquán",
        wordChips = listOf("新建:Xīnjiàn", "设施:shèshī", "很全:hěnquán", "体育馆:tǐyùguǎn", "的:de"),
        correctAnswer = "新建,的,体育馆,设施,很全",
        audioToSpeak = "新建的体育馆设施很全。"
    )
)

val bab46Stage3Part2Exercises = listOf(
    Exercise(
        id = "u46_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体育",
        targetPinyin = "tǐyù",
        targetTranslation = "olahraga jasmani",
        correctAnswer = "olahraga jasmani",
        audioToSpeak = "体育",
        pictureOptions = listOf(
            PictureOption("u46_s3_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u46_s3_p2_p1_1", "olahraga jasmani", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s3_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u46_s3_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u46_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体育馆",
        targetPinyin = "tǐyùguǎn",
        targetTranslation = "gedung olahraga",
        correctAnswer = "gedung olahraga",
        audioToSpeak = "体育馆",
        pictureOptions = listOf(
            PictureOption("u46_s3_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u46_s3_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u46_s3_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u46_s3_p2_p2_1", "gedung olahraga", "", R.drawable.art_city_construction, true)
        )
    ),
    Exercise(
        id = "u46_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s3_p2_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u46_s3_p2_q3_pc1_opt4", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s3_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u46_s3_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u46_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s3_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u46_s3_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u46_s3_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u46_s3_p2_q3_pc2_opt3", "pekan olahraga", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u46_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p2_q3_1", "体育", "tǐyù", "olahraga jasmani"),
            MatchPairItem("u46_s3_p2_q3_2", "体育馆", "tǐyùguǎn", "gedung olahraga"),
            MatchPairItem("u46_s3_p2_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s3_p2_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "olahraga jasmani",
        sentenceWithBlank = "体育 (________)",
        targetHanzi = "体育",
        targetPinyin = "tǐyù",
        correctAnswer = "tiyu",
        keyboardKeys = listOf("t", "i", "y", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "体育"
    ),
    Exercise(
        id = "u46_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung olahraga",
        sentenceWithBlank = "体育馆 (________)",
        targetHanzi = "体育馆",
        targetPinyin = "tǐyùguǎn",
        correctAnswer = "tiyuguan",
        keyboardKeys = listOf("t", "i", "y", "u", "g", "a", "n", "e", "o", "b", "d", "h"),
        audioToSpeak = "体育馆"
    ),
    Exercise(
        id = "u46_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雨天 不能去 户外跑步 我就去室内 体育馆 锻炼身体",
        targetPinyin = "Xiàyǔtiān bùnéngqù hùwàipǎobù wǒjiùqùshìnèi tǐyùguǎn duànliànshēntǐ",
        targetTranslation = "Hari hujan tidak bisa lari di luar, saya pun pergi ke gedung olahraga dalam ruangan.",
        options = listOf(
            "Hari hujan tidak bisa lari di luar, saya pun pergi ke gedung olahraga dalam ruangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari hujan tidak bisa lari di luar, saya pun pergi ke gedung olahraga dalam ruangan.",
        audioToSpeak = "下雨天不能去户外跑步我就去室内体育馆锻炼身体。"
    ),
    Exercise(
        id = "u46_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "适当的 体育活动 不仅能 强身健体 还能有效 缓解学习压力",
        targetPinyin = "Shìdàngde tǐyùhuódòng bùjǐnnéng qiángshēnjiàntǐ háinéngyǒuxiào huǎnjiěxuéxíyālì",
        targetTranslation = "Aktivitas olahraga secukupnya selain menyehatkan tubuh juga meredakan stres belajar.",
        options = listOf(
            "Aktivitas olahraga secukupnya selain menyehatkan tubuh juga meredakan stres belajar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aktivitas olahraga secukupnya selain menyehatkan tubuh juga meredakan stres belajar.",
        audioToSpeak = "适当的体育活动不仅能强身健体还能有效缓解学习压力。"
    ),
    Exercise(
        id = "u46_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下雨天 不能去 户外跑步 我就去室内 体育馆 锻炼身体",
        targetPinyin = "Xiàyǔtiān bùnéngqù hùwàipǎobù wǒjiùqùshìnèi tǐyùguǎn duànliànshēntǐ",
        targetTranslation = "Hari hujan tidak bisa lari di luar, saya pun pergi ke gedung olahraga dalam ruangan.",
        sentenceWithBlank = "Arti dari 「体育」 adalah ________.",
        options = listOf("pekan olahraga", "atlet", "pertandingan", "olahraga jasmani"),
        correctAnswer = "olahraga jasmani",
        audioToSpeak = "下雨天不能去户外跑步我就去室内体育馆锻炼身体。"
    ),
    Exercise(
        id = "u46_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari hujan tidak bisa lari di luar, saya pun pergi ke gedung olahraga dalam ruangan.",
        targetHanzi = "下雨天 不能去 户外跑步 我就去室内 体育馆 锻炼身体",
        targetPinyin = "Xiàyǔtiān bùnéngqù hùwàipǎobù wǒjiùqùshìnèi tǐyùguǎn duànliànshēntǐ",
        wordChips = listOf("锻炼身体:duànliànshēntǐ", "下雨天:Xiàyǔtiān", "我就去室内:wǒjiùqùshìnèi", "户外跑步:hùwàipǎobù", "体育馆:tǐyùguǎn", "不能去:bùnéngqù"),
        correctAnswer = "下雨天,不能去,户外跑步,我就去室内,体育馆,锻炼身体",
        illustrationRes = 0,
        audioToSpeak = "下雨天不能去户外跑步我就去室内体育馆锻炼身体。"
    ),
    Exercise(
        id = "u46_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Aktivitas olahraga secukupnya selain menyehatkan tubuh juga meredakan stres belajar.",
        targetHanzi = "适当的 体育活动 不仅能 强身健体 还能有效 缓解学习压力",
        targetPinyin = "Shìdàngde tǐyùhuódòng bùjǐnnéng qiángshēnjiàntǐ háinéngyǒuxiào huǎnjiěxuéxíyālì",
        wordChips = listOf("缓解学习压力:huǎnjiěxuéxíyālì", "不仅能:bùjǐnnéng", "强身健体:qiángshēnjiàntǐ", "体育活动:tǐyùhuódòng", "还能有效:háinéngyǒuxiào", "适当的:Shìdàngde"),
        correctAnswer = "适当的,体育活动,不仅能,强身健体,还能有效,缓解学习压力",
        audioToSpeak = "适当的体育活动不仅能强身健体还能有效缓解学习压力。"
    )
)
