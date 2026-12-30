package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 19 - Stage 2: Daging & Ikan
 * Kosakata: 肉 (ròu), 鱼 (yú)
 */

val bab19Stage2Part1Exercises = listOf(
    Exercise(
        id = "u19_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道肉很香",
        targetPinyin = "Zhè dào ròu hěn xiāng",
        targetTranslation = "Hidangan daging ini sangat harum.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("香:xiāng", "肉:ròu", "道:dào", "这:Zhè", "很:hěn"),
        correctAnswer = "这,道,肉,很,香",
        audioToSpeak = "这道肉很香。"
    ),
    Exercise(
        id = "u19_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清蒸鱼非常鲜嫩",
        targetPinyin = "Qīngzhēng yú fēicháng xiānnèn",
        targetTranslation = "Ikan kukus sangat segar dan lembut.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "鲜嫩:xiānnèn", "清蒸:Qīngzhēng", "鱼:yú"),
        correctAnswer = "清蒸,鱼,非常,鲜嫩",
        audioToSpeak = "清蒸鱼非常鲜嫩。"
    ),
    Exercise(
        id = "u19_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道肉很香",
        targetPinyin = "Zhè dào ròu hěn xiāng",
        targetTranslation = "Hidangan daging ini sangat harum.",
        sentenceWithBlank = "____ 道 肉 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "香:xiāng", "肉:ròu", "道:dào"),
        correctAnswer = "这,香",
        audioToSpeak = "这道肉很香。"
    ),
    Exercise(
        id = "u19_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清蒸鱼非常鲜嫩",
        targetPinyin = "Qīngzhēng yú fēicháng xiānnèn",
        targetTranslation = "Ikan kukus sangat segar dan lembut.",
        sentenceWithBlank = "____ 鱼 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清蒸:Qīngzhēng", "鲜嫩:xiānnèn", "非常:fēicháng", "鱼:yú"),
        correctAnswer = "清蒸,鲜嫩",
        audioToSpeak = "清蒸鱼非常鲜嫩。"
    ),
    Exercise(
        id = "u19_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肉",
        targetPinyin = "ròu",
        targetTranslation = "daging",
        correctAnswer = "daging",
        audioToSpeak = "肉",
        pictureOptions = listOf(
            PictureOption("u19_s2_p1_p1_1", "daging", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u19_s2_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u19_s2_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u19_s2_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u19_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鱼",
        targetPinyin = "yú",
        targetTranslation = "ikan",
        correctAnswer = "ikan",
        audioToSpeak = "鱼",
        pictureOptions = listOf(
            PictureOption("u19_s2_p1_p2_1", "ikan", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u19_s2_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u19_s2_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u19_s2_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u19_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u19_s2_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u19_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u19_s2_p1_q3_pc1_opt3", "rumah makan / restoran", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u19_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s2_p1_q3_pc2_opt3", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s2_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u19_s2_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u19_s2_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u19_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s2_p1_q3_1", "肉", "ròu", "daging"),
            MatchPairItem("u19_s2_p1_q3_2", "鱼", "yú", "ikan"),
            MatchPairItem("u19_s2_p1_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s2_p1_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daging",
        sentenceWithBlank = "肉 (________)",
        targetHanzi = "肉",
        targetPinyin = "ròu",
        correctAnswer = "rou",
        keyboardKeys = listOf("r", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "肉"
    ),
    Exercise(
        id = "u19_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ikan",
        sentenceWithBlank = "鱼 (________)",
        targetHanzi = "鱼",
        targetPinyin = "yú",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "鱼"
    ),
    Exercise(
        id = "u19_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 道 肉 很 香",
        targetPinyin = "Zhè dào ròu hěn xiāng",
        targetTranslation = "Hidangan daging ini sangat harum.",
        options = listOf(
            "Hidangan daging ini sangat harum.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hidangan daging ini sangat harum.",
        audioToSpeak = "这道肉很香。"
    ),
    Exercise(
        id = "u19_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清蒸 鱼 非常 鲜嫩",
        targetPinyin = "Qīngzhēng yú fēicháng xiānnèn",
        targetTranslation = "Ikan kukus sangat segar dan lembut.",
        options = listOf(
            "Ikan kukus sangat segar dan lembut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ikan kukus sangat segar dan lembut.",
        audioToSpeak = "清蒸鱼非常鲜嫩。"
    ),
    Exercise(
        id = "u19_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 道 肉 很 香",
        targetPinyin = "Zhè dào ròu hěn xiāng",
        targetTranslation = "Hidangan daging ini sangat harum.",
        sentenceWithBlank = "Hidangan ________ ini sangat harum.",
        options = listOf("ikan", "daging", "rumah makan", "memesan (makanan)"),
        correctAnswer = "daging",
        audioToSpeak = "这道肉很香。"
    ),
    Exercise(
        id = "u19_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hidangan daging ini sangat harum.",
        targetHanzi = "这 道 肉 很 香",
        targetPinyin = "Zhè dào ròu hěn xiāng",
        wordChips = listOf("香:xiāng", "肉:ròu", "道:dào", "这:Zhè", "很:hěn"),
        correctAnswer = "这,道,肉,很,香",
        illustrationRes = 0,
        audioToSpeak = "这道肉很香。"
    ),
    Exercise(
        id = "u19_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ikan kukus sangat segar dan lembut.",
        targetHanzi = "清蒸 鱼 非常 鲜嫩",
        targetPinyin = "Qīngzhēng yú fēicháng xiānnèn",
        wordChips = listOf("非常:fēicháng", "鲜嫩:xiānnèn", "清蒸:Qīngzhēng", "鱼:yú"),
        correctAnswer = "清蒸,鱼,非常,鲜嫩",
        audioToSpeak = "清蒸鱼非常鲜嫩。"
    )
)

val bab19Stage2Part2Exercises = listOf(
    Exercise(
        id = "u19_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肉",
        targetPinyin = "ròu",
        targetTranslation = "daging",
        correctAnswer = "daging",
        audioToSpeak = "肉",
        pictureOptions = listOf(
            PictureOption("u19_s2_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u19_s2_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u19_s2_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u19_s2_p2_p1_1", "daging", "", R.drawable.art_food_chinese_cuisine, true)
        )
    ),
    Exercise(
        id = "u19_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鱼",
        targetPinyin = "yú",
        targetTranslation = "ikan",
        correctAnswer = "ikan",
        audioToSpeak = "鱼",
        pictureOptions = listOf(
            PictureOption("u19_s2_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u19_s2_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u19_s2_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u19_s2_p2_p2_1", "ikan", "", R.drawable.art_food_chinese_cuisine, true)
        )
    ),
    Exercise(
        id = "u19_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s2_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u19_s2_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u19_s2_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u19_s2_p2_q3_pc1_opt4", "rumah makan / restoran", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u19_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s2_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u19_s2_p2_q3_pc2_opt4", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s2_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u19_s2_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u19_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s2_p2_q3_1", "肉", "ròu", "daging"),
            MatchPairItem("u19_s2_p2_q3_2", "鱼", "yú", "ikan"),
            MatchPairItem("u19_s2_p2_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s2_p2_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daging",
        sentenceWithBlank = "肉 (________)",
        targetHanzi = "肉",
        targetPinyin = "ròu",
        correctAnswer = "rou",
        keyboardKeys = listOf("r", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "肉"
    ),
    Exercise(
        id = "u19_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ikan",
        sentenceWithBlank = "鱼 (________)",
        targetHanzi = "鱼",
        targetPinyin = "yú",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "鱼"
    ),
    Exercise(
        id = "u19_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 做的 红烧 肉 特别 好吃",
        targetPinyin = "Māma zuòde hóngshāo ròu tèbié hǎochī",
        targetTranslation = "Daging semur buatan ibu luar biasa enak.",
        options = listOf(
            "Daging semur buatan ibu luar biasa enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Daging semur buatan ibu luar biasa enak.",
        audioToSpeak = "妈妈做的红烧肉特别好吃。"
    ),
    Exercise(
        id = "u19_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "海边 饭馆 的烤 鱼又 新鲜又 便宜",
        targetPinyin = "Hǎibiān fànguǎn dekǎo yúyòu xīnxiānyòu piányi",
        targetTranslation = "Ikan bakar di rumah makan tepi pantai segar dan murah.",
        options = listOf(
            "Ikan bakar di rumah makan tepi pantai segar dan murah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ikan bakar di rumah makan tepi pantai segar dan murah.",
        audioToSpeak = "海边饭馆的烤鱼又新鲜又便宜。"
    ),
    Exercise(
        id = "u19_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 做的 红烧 肉 特别 好吃",
        targetPinyin = "Māma zuòde hóngshāo ròu tèbié hǎochī",
        targetTranslation = "Daging semur buatan ibu luar biasa enak.",
        sentenceWithBlank = "________ semur buatan ibu luar biasa enak.",
        options = listOf("ikan", "memesan (makanan)", "rumah makan", "daging"),
        correctAnswer = "daging",
        audioToSpeak = "妈妈做的红烧肉特别好吃。"
    ),
    Exercise(
        id = "u19_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daging semur buatan ibu luar biasa enak.",
        targetHanzi = "妈妈 做的 红烧 肉 特别 好吃",
        targetPinyin = "Māma zuòde hóngshāo ròu tèbié hǎochī",
        wordChips = listOf("肉:ròu", "做的:zuòde", "红烧:hóngshāo", "好吃:hǎochī", "特别:tèbié", "妈妈:Māma"),
        correctAnswer = "妈妈,做的,红烧,肉,特别,好吃",
        illustrationRes = 0,
        audioToSpeak = "妈妈做的红烧肉特别好吃。"
    ),
    Exercise(
        id = "u19_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ikan bakar di rumah makan tepi pantai segar dan murah.",
        targetHanzi = "海边 饭馆 的烤 鱼又 新鲜又 便宜",
        targetPinyin = "Hǎibiān fànguǎn dekǎo yúyòu xīnxiānyòu piányi",
        wordChips = listOf("便宜:piányi", "饭馆:fànguǎn", "的烤:dekǎo", "海边:Hǎibiān", "新鲜又:xīnxiānyòu", "鱼又:yúyòu"),
        correctAnswer = "海边,饭馆,的烤,鱼又,新鲜又,便宜",
        audioToSpeak = "海边饭馆的烤鱼又新鲜又便宜。"
    )
)
