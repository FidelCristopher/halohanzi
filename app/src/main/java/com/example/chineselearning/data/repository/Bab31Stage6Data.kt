package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 6: Di Sisi, Bertemu & Merawat
 * Kosakata: 身边 (shēnbiān), 见面 (jiànmiàn), 照顾 (zhàogù)
 */

val bab31Stage6Part1Exercises = listOf(
    Exercise(
        id = "u31_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "好久没见面了",
        targetPinyin = "Hǎojiǔ méi jiànmiàn le",
        targetTranslation = "Sudah lama sekali tidak bertemu.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "好久:Hǎojiǔ", "见面:jiànmiàn", "没:méi"),
        correctAnswer = "好久,没,见面,了",
        audioToSpeak = "好久没见面了。"
    ),
    Exercise(
        id = "u31_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请照顾好自己",
        targetPinyin = "Qǐng zhàogù hǎo zìjǐ",
        targetTranslation = "Tolong jaga dirimu baik-baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("照顾:zhàogù", "好:hǎo", "请:Qǐng", "自己:zìjǐ"),
        correctAnswer = "请,照顾,好,自己",
        audioToSpeak = "请照顾好自己。"
    ),
    Exercise(
        id = "u31_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "好久没见面了",
        targetPinyin = "Hǎojiǔ méi jiànmiàn le",
        targetTranslation = "Sudah lama sekali tidak bertemu.",
        sentenceWithBlank = "____ 没 见面 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("好久:Hǎojiǔ", "了:le", "见面:jiànmiàn", "没:méi"),
        correctAnswer = "好久,了",
        audioToSpeak = "好久没见面了。"
    ),
    Exercise(
        id = "u31_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请照顾好自己",
        targetPinyin = "Qǐng zhàogù hǎo zìjǐ",
        targetTranslation = "Tolong jaga dirimu baik-baik.",
        sentenceWithBlank = "____ 照顾 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "自己:zìjǐ", "照顾:zhàogù", "好:hǎo"),
        correctAnswer = "请,自己",
        audioToSpeak = "请照顾好自己。"
    ),
    Exercise(
        id = "u31_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身边",
        targetPinyin = "shēnbiān",
        targetTranslation = "di sisi / di sekitar",
        correctAnswer = "di sisi / di sekitar",
        audioToSpeak = "身边",
        pictureOptions = listOf(
            PictureOption("u31_s6_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u31_s6_p1_p1_1", "di sisi / di sekitar", "", R.drawable.art_person_single, true),
            PictureOption("u31_s6_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u31_s6_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u31_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "见面",
        targetPinyin = "jiànmiàn",
        targetTranslation = "bertemu",
        correctAnswer = "bertemu",
        audioToSpeak = "见面",
        pictureOptions = listOf(
            PictureOption("u31_s6_p1_p2_1", "bertemu", "", R.drawable.art_two_friends, true),
            PictureOption("u31_s6_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u31_s6_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u31_s6_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u31_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s6_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u31_s6_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s6_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u31_s6_p1_q3_pc1_opt3", "pasangan hidup", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u31_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s6_p1_q3_pc2_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u31_s6_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u31_s6_p1_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u31_s6_p1_q3_pc2_opt1", "suami istri", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u31_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s6_p1_q3_1", "身边", "shēnbiān", "di sisi / di sekitar"),
            MatchPairItem("u31_s6_p1_q3_2", "见面", "jiànmiàn", "bertemu"),
            MatchPairItem("u31_s6_p1_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s6_p1_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sisi / di sekitar",
        sentenceWithBlank = "身边 (________)",
        targetHanzi = "身边",
        targetPinyin = "shēnbiān",
        correctAnswer = "shenbian",
        keyboardKeys = listOf("s", "h", "e", "n", "b", "i", "a", "o", "u", "d", "g", "j"),
        audioToSpeak = "身边"
    ),
    Exercise(
        id = "u31_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu",
        sentenceWithBlank = "见面 (________)",
        targetHanzi = "见面",
        targetPinyin = "jiànmiàn",
        correctAnswer = "jianmian",
        keyboardKeys = listOf("j", "i", "a", "n", "m", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "见面"
    ),
    Exercise(
        id = "u31_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好久 没 见面 了",
        targetPinyin = "Hǎojiǔ méi jiànmiàn le",
        targetTranslation = "Sudah lama sekali tidak bertemu.",
        options = listOf(
            "Sudah lama sekali tidak bertemu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah lama sekali tidak bertemu.",
        audioToSpeak = "好久没见面了。"
    ),
    Exercise(
        id = "u31_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 照顾 好 自己",
        targetPinyin = "Qǐng zhàogù hǎo zìjǐ",
        targetTranslation = "Tolong jaga dirimu baik-baik.",
        options = listOf(
            "Tolong jaga dirimu baik-baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong jaga dirimu baik-baik.",
        audioToSpeak = "请照顾好自己。"
    ),
    Exercise(
        id = "u31_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "好久 没 见面 了",
        targetPinyin = "Hǎojiǔ méi jiànmiàn le",
        targetTranslation = "Sudah lama sekali tidak bertemu.",
        sentenceWithBlank = "Arti dari 「身边」 adalah ________.",
        options = listOf("pasangan hidup", "di sisi", "suami istri", "menikah"),
        correctAnswer = "di sisi",
        audioToSpeak = "好久没见面了。"
    ),
    Exercise(
        id = "u31_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah lama sekali tidak bertemu.",
        targetHanzi = "好久 没 见面 了",
        targetPinyin = "Hǎojiǔ méi jiànmiàn le",
        wordChips = listOf("了:le", "好久:Hǎojiǔ", "见面:jiànmiàn", "没:méi"),
        correctAnswer = "好久,没,见面,了",
        illustrationRes = 0,
        audioToSpeak = "好久没见面了。"
    ),
    Exercise(
        id = "u31_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong jaga dirimu baik-baik.",
        targetHanzi = "请 照顾 好 自己",
        targetPinyin = "Qǐng zhàogù hǎo zìjǐ",
        wordChips = listOf("照顾:zhàogù", "好:hǎo", "请:Qǐng", "自己:zìjǐ"),
        correctAnswer = "请,照顾,好,自己",
        audioToSpeak = "请照顾好自己。"
    )
)

val bab31Stage6Part2Exercises = listOf(
    Exercise(
        id = "u31_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "见面",
        targetPinyin = "jiànmiàn",
        targetTranslation = "bertemu",
        correctAnswer = "bertemu",
        audioToSpeak = "见面",
        pictureOptions = listOf(
            PictureOption("u31_s6_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u31_s6_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u31_s6_p2_p1_1", "bertemu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u31_s6_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u31_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照顾",
        targetPinyin = "zhàogù",
        targetTranslation = "merawat / menjaga",
        correctAnswer = "merawat / menjaga",
        audioToSpeak = "照顾",
        pictureOptions = listOf(
            PictureOption("u31_s6_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u31_s6_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u31_s6_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u31_s6_p2_p2_1", "merawat / menjaga", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u31_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s6_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u31_s6_p2_q3_pc1_opt2", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s6_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u31_s6_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u31_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s6_p2_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u31_s6_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u31_s6_p2_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u31_s6_p2_q3_pc2_opt2", "suami istri", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u31_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s6_p2_q3_1", "见面", "jiànmiàn", "bertemu"),
            MatchPairItem("u31_s6_p2_q3_2", "照顾", "zhàogù", "merawat / menjaga"),
            MatchPairItem("u31_s6_p2_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s6_p2_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu",
        sentenceWithBlank = "见面 (________)",
        targetHanzi = "见面",
        targetPinyin = "jiànmiàn",
        correctAnswer = "jianmian",
        keyboardKeys = listOf("j", "i", "a", "n", "m", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "见面"
    ),
    Exercise(
        id = "u31_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merawat / menjaga",
        sentenceWithBlank = "照顾 (________)",
        targetHanzi = "照顾",
        targetPinyin = "zhàogù",
        correctAnswer = "zhaogu",
        keyboardKeys = listOf("z", "h", "a", "o", "g", "u", "e", "i", "b", "d", "j", "l"),
        audioToSpeak = "照顾"
    ),
    Exercise(
        id = "u31_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "珍惜身边 的每 一位 家人 和好 朋友",
        targetPinyin = "Zhēnxīshēnbiān deměi yíwèi jiārén héhǎo péngyou",
        targetTranslation = "Hargailah setiap anggota keluarga dan sahabat di sekitarmu.",
        options = listOf(
            "Hargailah setiap anggota keluarga dan sahabat di sekitarmu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hargailah setiap anggota keluarga dan sahabat di sekitarmu.",
        audioToSpeak = "珍惜身边的每一位家人和好朋友。"
    ),
    Exercise(
        id = "u31_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末有空 咱们约个 时间 见面 聊聊天 吧",
        targetPinyin = "Zhōumòyǒukòng zánmenyuēgè shíjiān jiànmiàn liáoliaotiān ba",
        targetTranslation = "Akhir pekan kalau senggang yuk janjian bertemu dan mengobrol.",
        options = listOf(
            "Akhir pekan kalau senggang yuk janjian bertemu dan mengobrol.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kalau senggang yuk janjian bertemu dan mengobrol.",
        audioToSpeak = "周末有空咱们约个时间见面聊聊天吧。"
    ),
    Exercise(
        id = "u31_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "珍惜身边 的每 一位 家人 和好 朋友",
        targetPinyin = "Zhēnxīshēnbiān deměi yíwèi jiārén héhǎo péngyou",
        targetTranslation = "Hargailah setiap anggota keluarga dan sahabat di sekitarmu.",
        sentenceWithBlank = "Arti dari 「见面」 adalah ________.",
        options = listOf("pasangan hidup", "bertemu", "menikah", "suami istri"),
        correctAnswer = "bertemu",
        audioToSpeak = "珍惜身边的每一位家人和好朋友。"
    ),
    Exercise(
        id = "u31_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hargailah setiap anggota keluarga dan sahabat di sekitarmu.",
        targetHanzi = "珍惜身边 的每 一位 家人 和好 朋友",
        targetPinyin = "Zhēnxīshēnbiān deměi yíwèi jiārén héhǎo péngyou",
        wordChips = listOf("朋友:péngyou", "家人:jiārén", "的每:deměi", "珍惜身边:Zhēnxīshēnbiān", "一位:yíwèi", "和好:héhǎo"),
        correctAnswer = "珍惜身边,的每,一位,家人,和好,朋友",
        illustrationRes = 0,
        audioToSpeak = "珍惜身边的每一位家人和好朋友。"
    ),
    Exercise(
        id = "u31_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan kalau senggang yuk janjian bertemu dan mengobrol.",
        targetHanzi = "周末有空 咱们约个 时间 见面 聊聊天 吧",
        targetPinyin = "Zhōumòyǒukòng zánmenyuēgè shíjiān jiànmiàn liáoliaotiān ba",
        wordChips = listOf("吧:ba", "咱们约个:zánmenyuēgè", "时间:shíjiān", "聊聊天:liáoliaotiān", "见面:jiànmiàn", "周末有空:Zhōumòyǒukòng"),
        correctAnswer = "周末有空,咱们约个,时间,见面,聊聊天,吧",
        audioToSpeak = "周末有空咱们约个时间见面聊聊天吧。"
    )
)
