package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 19 - Stage 1: Rumah Makan & Memesan
 * Kosakata: 饭馆 (fànguǎn), 点 (diǎn)
 */

val bab19Stage1Part1Exercises = listOf(
    Exercise(
        id = "u19_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家饭馆很干净",
        targetPinyin = "Zhè jiā fànguǎn hěn gānjìng",
        targetTranslation = "Rumah makan ini sangat bersih.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("饭馆:fànguǎn", "这:Zhè", "家:jiā", "很:hěn", "干净:gānjìng"),
        correctAnswer = "这,家,饭馆,很,干净",
        audioToSpeak = "这家饭馆很干净。"
    ),
    Exercise(
        id = "u19_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问您想点什么",
        targetPinyin = "Qǐngwèn nín xiǎng diǎn shénme",
        targetTranslation = "Permisi, Anda ingin memesan apa?",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("什么:shénme", "点:diǎn", "请问:Qǐngwèn", "您:nín", "想:xiǎng"),
        correctAnswer = "请问,您,想,点,什么",
        audioToSpeak = "请问您想点什么。"
    ),
    Exercise(
        id = "u19_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家饭馆很干净",
        targetPinyin = "Zhè jiā fànguǎn hěn gānjìng",
        targetTranslation = "Rumah makan ini sangat bersih.",
        sentenceWithBlank = "____ 家 饭馆 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "干净:gānjìng", "饭馆:fànguǎn", "家:jiā"),
        correctAnswer = "这,干净",
        audioToSpeak = "这家饭馆很干净。"
    ),
    Exercise(
        id = "u19_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问您想点什么",
        targetPinyin = "Qǐngwèn nín xiǎng diǎn shénme",
        targetTranslation = "Permisi, Anda ingin memesan apa?",
        sentenceWithBlank = "____ 您 想 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "什么:shénme", "点:diǎn", "您:nín"),
        correctAnswer = "请问,什么",
        audioToSpeak = "请问您想点什么。"
    ),
    Exercise(
        id = "u19_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s1_p1_p1_1", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s1_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u19_s1_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u19_s1_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u19_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s1_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u19_s1_p1_p2_1", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s1_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u19_s1_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u19_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肉",
        targetPinyin = "ròu",
        targetTranslation = "daging",
        correctAnswer = "daging",
        audioToSpeak = "肉",
        pictureOptions = listOf(
            PictureOption("u19_s1_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u19_s1_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u19_s1_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u19_s1_p1_q3_pc1_opt3", "daging", "", R.drawable.art_food_chinese_cuisine, true)
        )
    ),
    Exercise(
        id = "u19_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鱼",
        targetPinyin = "yú",
        targetTranslation = "ikan",
        correctAnswer = "ikan",
        audioToSpeak = "鱼",
        pictureOptions = listOf(
            PictureOption("u19_s1_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u19_s1_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u19_s1_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u19_s1_p1_q3_pc2_opt4", "ikan", "", R.drawable.art_food_chinese_cuisine, true)
        )
    ),
    Exercise(
        id = "u19_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s1_p1_q3_1", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s1_p1_q3_2", "点", "diǎn", "memesan (makanan)"),
            MatchPairItem("u19_s1_p1_q3_3", "肉", "ròu", "daging"),
            MatchPairItem("u19_s1_p1_q3_4", "鱼", "yú", "ikan")
        )
    ),
    Exercise(
        id = "u19_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah makan / restoran",
        sentenceWithBlank = "饭馆 (________)",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        correctAnswer = "fanguan",
        keyboardKeys = listOf("f", "a", "n", "g", "u", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "饭馆"
    ),
    Exercise(
        id = "u19_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memesan (makanan)",
        sentenceWithBlank = "点 (________)",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        correctAnswer = "dian",
        keyboardKeys = listOf("d", "i", "a", "n", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "点"
    ),
    Exercise(
        id = "u19_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 饭馆 很 干净",
        targetPinyin = "Zhè jiā fànguǎn hěn gānjìng",
        targetTranslation = "Rumah makan ini sangat bersih.",
        options = listOf(
            "Rumah makan ini sangat bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah makan ini sangat bersih.",
        audioToSpeak = "这家饭馆很干净。"
    ),
    Exercise(
        id = "u19_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 您 想 点 什么",
        targetPinyin = "Qǐngwèn nín xiǎng diǎn shénme",
        targetTranslation = "Permisi, Anda ingin memesan apa?",
        options = listOf(
            "Permisi, Anda ingin memesan apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, Anda ingin memesan apa?",
        audioToSpeak = "请问您想点什么。"
    ),
    Exercise(
        id = "u19_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 饭馆 很 干净",
        targetPinyin = "Zhè jiā fànguǎn hěn gānjìng",
        targetTranslation = "Rumah makan ini sangat bersih.",
        sentenceWithBlank = "________ ini sangat bersih.",
        options = listOf("ikan", "rumah makan", "daging", "memesan (makanan)"),
        correctAnswer = "rumah makan",
        audioToSpeak = "这家饭馆很干净。"
    ),
    Exercise(
        id = "u19_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah makan ini sangat bersih.",
        targetHanzi = "这 家 饭馆 很 干净",
        targetPinyin = "Zhè jiā fànguǎn hěn gānjìng",
        wordChips = listOf("饭馆:fànguǎn", "这:Zhè", "家:jiā", "很:hěn", "干净:gānjìng"),
        correctAnswer = "这,家,饭馆,很,干净",
        illustrationRes = 0,
        audioToSpeak = "这家饭馆很干净。"
    ),
    Exercise(
        id = "u19_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, Anda ingin memesan apa?",
        targetHanzi = "请问 您 想 点 什么",
        targetPinyin = "Qǐngwèn nín xiǎng diǎn shénme",
        wordChips = listOf("什么:shénme", "点:diǎn", "请问:Qǐngwèn", "您:nín", "想:xiǎng"),
        correctAnswer = "请问,您,想,点,什么",
        audioToSpeak = "请问您想点什么。"
    )
)

val bab19Stage1Part2Exercises = listOf(
    Exercise(
        id = "u19_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s1_p2_p1_1", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s1_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u19_s1_p2_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u19_s1_p2_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u19_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s1_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u19_s1_p2_p2_1", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s1_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u19_s1_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u19_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肉",
        targetPinyin = "ròu",
        targetTranslation = "daging",
        correctAnswer = "daging",
        audioToSpeak = "肉",
        pictureOptions = listOf(
            PictureOption("u19_s1_p2_q3_pc1_opt2", "daging", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u19_s1_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u19_s1_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u19_s1_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u19_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鱼",
        targetPinyin = "yú",
        targetTranslation = "ikan",
        correctAnswer = "ikan",
        audioToSpeak = "鱼",
        pictureOptions = listOf(
            PictureOption("u19_s1_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u19_s1_p2_q3_pc2_opt4", "ikan", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u19_s1_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u19_s1_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u19_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s1_p2_q3_1", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s1_p2_q3_2", "点", "diǎn", "memesan (makanan)"),
            MatchPairItem("u19_s1_p2_q3_3", "肉", "ròu", "daging"),
            MatchPairItem("u19_s1_p2_q3_4", "鱼", "yú", "ikan")
        )
    ),
    Exercise(
        id = "u19_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah makan / restoran",
        sentenceWithBlank = "饭馆 (________)",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        correctAnswer = "fanguan",
        keyboardKeys = listOf("f", "a", "n", "g", "u", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "饭馆"
    ),
    Exercise(
        id = "u19_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memesan (makanan)",
        sentenceWithBlank = "点 (________)",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        correctAnswer = "dian",
        keyboardKeys = listOf("d", "i", "a", "n", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "点"
    ),
    Exercise(
        id = "u19_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 门口 那家小 饭馆 味道 不错",
        targetPinyin = "Xuéxiào ménkǒu nàjiāxiǎo fànguǎn wèidào búcuò",
        targetTranslation = "Rumah makan kecil depan sekolah itu rasanya lumayan enak.",
        options = listOf(
            "Rumah makan kecil depan sekolah itu rasanya lumayan enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah makan kecil depan sekolah itu rasanya lumayan enak.",
        audioToSpeak = "学校门口那家小饭馆味道不错。"
    ),
    Exercise(
        id = "u19_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 点两 个菜 一碗 汤 吧",
        targetPinyin = "Wǒmen diǎnliǎng gècài yìwǎn tāng ba",
        targetTranslation = "Kita pesan dua lauk dan semangkuk sup saja ya.",
        options = listOf(
            "Kita pesan dua lauk dan semangkuk sup saja ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita pesan dua lauk dan semangkuk sup saja ya.",
        audioToSpeak = "我们点两个菜一碗汤吧。"
    ),
    Exercise(
        id = "u19_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学校 门口 那家小 饭馆 味道 不错",
        targetPinyin = "Xuéxiào ménkǒu nàjiāxiǎo fànguǎn wèidào búcuò",
        targetTranslation = "Rumah makan kecil depan sekolah itu rasanya lumayan enak.",
        sentenceWithBlank = "________ kecil depan sekolah itu rasanya lumayan enak.",
        options = listOf("rumah makan", "ikan", "memesan (makanan)", "daging"),
        correctAnswer = "rumah makan",
        audioToSpeak = "学校门口那家小饭馆味道不错。"
    ),
    Exercise(
        id = "u19_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah makan kecil depan sekolah itu rasanya lumayan enak.",
        targetHanzi = "学校 门口 那家小 饭馆 味道 不错",
        targetPinyin = "Xuéxiào ménkǒu nàjiāxiǎo fànguǎn wèidào búcuò",
        wordChips = listOf("不错:búcuò", "门口:ménkǒu", "味道:wèidào", "饭馆:fànguǎn", "那家小:nàjiāxiǎo", "学校:Xuéxiào"),
        correctAnswer = "学校,门口,那家小,饭馆,味道,不错",
        illustrationRes = 0,
        audioToSpeak = "学校门口那家小饭馆味道不错。"
    ),
    Exercise(
        id = "u19_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kita pesan dua lauk dan semangkuk sup saja ya.",
        targetHanzi = "我们 点两 个菜 一碗 汤 吧",
        targetPinyin = "Wǒmen diǎnliǎng gècài yìwǎn tāng ba",
        wordChips = listOf("吧:ba", "一碗:yìwǎn", "点两:diǎnliǎng", "汤:tāng", "我们:Wǒmen", "个菜:gècài"),
        correctAnswer = "我们,点两,个菜,一碗,汤,吧",
        audioToSpeak = "我们点两个菜一碗汤吧。"
    )
)
