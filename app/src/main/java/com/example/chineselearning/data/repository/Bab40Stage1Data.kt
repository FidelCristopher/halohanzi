package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 40 - Stage 1: Kelas, Tingkat Kelas & SMP
 * Kosakata: 班级 (bānjí), 年级 (niánjí), 初中 (chūzhōng)
 */

val bab40Stage1Part1Exercises = listOf(
    Exercise(
        id = "u40_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们班级气氛很好",
        targetPinyin = "Wǒmen bānjí qìfēn hěn hǎo",
        targetTranslation = "Suasana kelas kami sangat baik.",
        dialogueSpeakerText = "妹妹今年上初中了",
        dialogueSpeakerPinyin = "Mèimei jīnnián shàng chūzhōng le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("气氛:qìfēn", "班级:bānjí", "很:hěn", "我们:Wǒmen", "好:hǎo"),
        correctAnswer = "我们,班级,气氛,很,好",
        audioToSpeak = "我们班级气氛很好。"
    ),
    Exercise(
        id = "u40_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹今年上初中了",
        targetPinyin = "Mèimei jīnnián shàng chūzhōng le",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        dialogueSpeakerText = "我们班级气氛很好",
        dialogueSpeakerPinyin = "Wǒmen bānjí qìfēn hěn hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "妹妹:Mèimei", "上:shàng", "初中:chūzhōng", "今年:jīnnián"),
        correctAnswer = "妹妹,今年,上,初中,了",
        audioToSpeak = "妹妹今年上初中了。"
    ),
    Exercise(
        id = "u40_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们班级气氛很好",
        targetPinyin = "Wǒmen bānjí qìfēn hěn hǎo",
        targetTranslation = "Suasana kelas kami sangat baik.",
        sentenceWithBlank = "____ 班级 气氛 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "好:hǎo", "气氛:qìfēn", "班级:bānjí"),
        correctAnswer = "我们,好",
        audioToSpeak = "我们班级气氛很好。"
    ),
    Exercise(
        id = "u40_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹今年上初中了",
        targetPinyin = "Mèimei jīnnián shàng chūzhōng le",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        sentenceWithBlank = "____ 今年 上 初中 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "了:le", "上:shàng", "初中:chūzhōng"),
        correctAnswer = "妹妹,了",
        audioToSpeak = "妹妹今年上初中了。"
    ),
    Exercise(
        id = "u40_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s1_p1_p1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u40_s1_p1_p1_1", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s1_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u40_s1_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u40_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s1_p1_p2_1", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s1_p1_p2_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u40_s1_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u40_s1_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u40_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初中",
        targetPinyin = "chūzhōng",
        targetTranslation = "SMP",
        correctAnswer = "SMP",
        audioToSpeak = "初中",
        pictureOptions = listOf(
            PictureOption("u40_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u40_s1_p1_q3_pc1_opt2", "SMP", "", R.drawable.art_pos_in, true),
            PictureOption("u40_s1_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u40_s1_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u40_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "校园",
        targetPinyin = "xiàoyuán",
        targetTranslation = "lingkungan sekolah",
        correctAnswer = "lingkungan sekolah",
        audioToSpeak = "校园",
        pictureOptions = listOf(
            PictureOption("u40_s1_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u40_s1_p1_q3_pc2_opt4", "lingkungan sekolah", "", R.drawable.art_city_village, true),
            PictureOption("u40_s1_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u40_s1_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u40_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s1_p1_q3_1", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s1_p1_q3_2", "年级", "niánjí", "tingkat kelas"),
            MatchPairItem("u40_s1_p1_q3_3", "初中", "chūzhōng", "SMP"),
            MatchPairItem("u40_s1_p1_q3_4", "校园", "xiàoyuán", "lingkungan sekolah")
        )
    ),
    Exercise(
        id = "u40_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rombongan belajar / kelas",
        sentenceWithBlank = "班级 (________)",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        correctAnswer = "banji",
        keyboardKeys = listOf("b", "a", "n", "j", "i", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "班级"
    ),
    Exercise(
        id = "u40_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kelas",
        sentenceWithBlank = "年级 (________)",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        correctAnswer = "nianji",
        keyboardKeys = listOf("n", "i", "a", "j", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "年级"
    ),
    Exercise(
        id = "u40_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班级 气氛 很 好",
        targetPinyin = "Wǒmen bānjí qìfēn hěn hǎo",
        targetTranslation = "Suasana kelas kami sangat baik.",
        options = listOf(
            "Suasana kelas kami sangat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suasana kelas kami sangat baik.",
        audioToSpeak = "我们班级气氛很好。"
    ),
    Exercise(
        id = "u40_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 今年 上 初中 了",
        targetPinyin = "Mèimei jīnnián shàng chūzhōng le",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        options = listOf(
            "Adik perempuan tahun ini masuk SMP.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik perempuan tahun ini masuk SMP.",
        audioToSpeak = "妹妹今年上初中了。"
    ),
    Exercise(
        id = "u40_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 班级 气氛 很 好",
        targetPinyin = "Wǒmen bānjí qìfēn hěn hǎo",
        targetTranslation = "Suasana kelas kami sangat baik.",
        sentenceWithBlank = "Arti dari 「班级」 adalah ________.",
        options = listOf("tingkat kelas", "lingkungan sekolah", "rombongan belajar", "SMP"),
        correctAnswer = "rombongan belajar",
        audioToSpeak = "我们班级气氛很好。"
    ),
    Exercise(
        id = "u40_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suasana kelas kami sangat baik.",
        targetHanzi = "我们 班级 气氛 很 好",
        targetPinyin = "Wǒmen bānjí qìfēn hěn hǎo",
        wordChips = listOf("气氛:qìfēn", "班级:bānjí", "很:hěn", "我们:Wǒmen", "好:hǎo"),
        correctAnswer = "我们,班级,气氛,很,好",
        illustrationRes = 0,
        audioToSpeak = "我们班级气氛很好。"
    ),
    Exercise(
        id = "u40_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        targetHanzi = "妹妹 今年 上 初中 了",
        targetPinyin = "Mèimei jīnnián shàng chūzhōng le",
        wordChips = listOf("了:le", "妹妹:Mèimei", "上:shàng", "初中:chūzhōng", "今年:jīnnián"),
        correctAnswer = "妹妹,今年,上,初中,了",
        audioToSpeak = "妹妹今年上初中了。"
    )
)

val bab40Stage1Part2Exercises = listOf(
    Exercise(
        id = "u40_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s1_p2_p1_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u40_s1_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u40_s1_p2_p1_1", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s1_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u40_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初中",
        targetPinyin = "chūzhōng",
        targetTranslation = "SMP",
        correctAnswer = "SMP",
        audioToSpeak = "初中",
        pictureOptions = listOf(
            PictureOption("u40_s1_p2_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u40_s1_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u40_s1_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u40_s1_p2_p2_1", "SMP", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u40_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u40_s1_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u40_s1_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u40_s1_p2_q3_pc1_opt4", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u40_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "校园",
        targetPinyin = "xiàoyuán",
        targetTranslation = "lingkungan sekolah",
        correctAnswer = "lingkungan sekolah",
        audioToSpeak = "校园",
        pictureOptions = listOf(
            PictureOption("u40_s1_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u40_s1_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u40_s1_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u40_s1_p2_q3_pc2_opt1", "lingkungan sekolah", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u40_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s1_p2_q3_1", "年级", "niánjí", "tingkat kelas"),
            MatchPairItem("u40_s1_p2_q3_2", "初中", "chūzhōng", "SMP"),
            MatchPairItem("u40_s1_p2_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s1_p2_q3_4", "校园", "xiàoyuán", "lingkungan sekolah")
        )
    ),
    Exercise(
        id = "u40_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kelas",
        sentenceWithBlank = "年级 (________)",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        correctAnswer = "nianji",
        keyboardKeys = listOf("n", "i", "a", "j", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "年级"
    ),
    Exercise(
        id = "u40_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SMP",
        sentenceWithBlank = "初中 (________)",
        targetHanzi = "初中",
        targetPinyin = "chūzhōng",
        correctAnswer = "chuzhong",
        keyboardKeys = listOf("c", "h", "u", "z", "o", "n", "g", "a", "e", "i", "b", "d"),
        audioToSpeak = "初中"
    ),
    Exercise(
        id = "u40_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他在八 年级三班 学习 成绩 一直很 优秀",
        targetPinyin = "Tāzàibā niánjísānbān xuéxí chéngjì yìzhíhěn yōuxiù",
        targetTranslation = "Ia di kelas delapan tiga, prestasi belajarnya selalu sangat baik.",
        options = listOf(
            "Ia di kelas delapan tiga, prestasi belajarnya selalu sangat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia di kelas delapan tiga, prestasi belajarnya selalu sangat baik.",
        audioToSpeak = "他在八年级三班学习成绩一直很优秀。"
    ),
    Exercise(
        id = "u40_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "升入初中 以后 功课比 小学 多了 不少",
        targetPinyin = "Shēngrùchūzhōng yǐhòu gōngkèbǐ xiǎoxué duōle bùshǎo",
        targetTranslation = "Setelah naik ke SMP, pelajaran jauh lebih banyak dibanding SD.",
        options = listOf(
            "Setelah naik ke SMP, pelajaran jauh lebih banyak dibanding SD.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah naik ke SMP, pelajaran jauh lebih banyak dibanding SD.",
        audioToSpeak = "升入初中以后功课比小学多了不少。"
    ),
    Exercise(
        id = "u40_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他在八 年级三班 学习 成绩 一直很 优秀",
        targetPinyin = "Tāzàibā niánjísānbān xuéxí chéngjì yìzhíhěn yōuxiù",
        targetTranslation = "Ia di kelas delapan tiga, prestasi belajarnya selalu sangat baik.",
        sentenceWithBlank = "Arti dari 「年级」 adalah ________.",
        options = listOf("SMP", "lingkungan sekolah", "tingkat kelas", "rombongan belajar"),
        correctAnswer = "tingkat kelas",
        audioToSpeak = "他在八年级三班学习成绩一直很优秀。"
    ),
    Exercise(
        id = "u40_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia di kelas delapan tiga, prestasi belajarnya selalu sangat baik.",
        targetHanzi = "他在八 年级三班 学习 成绩 一直很 优秀",
        targetPinyin = "Tāzàibā niánjísānbān xuéxí chéngjì yìzhíhěn yōuxiù",
        wordChips = listOf("学习:xuéxí", "成绩:chéngjì", "年级三班:niánjísānbān", "优秀:yōuxiù", "他在八:Tāzàibā", "一直很:yìzhíhěn"),
        correctAnswer = "他在八,年级三班,学习,成绩,一直很,优秀",
        illustrationRes = 0,
        audioToSpeak = "他在八年级三班学习成绩一直很优秀。"
    ),
    Exercise(
        id = "u40_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah naik ke SMP, pelajaran jauh lebih banyak dibanding SD.",
        targetHanzi = "升入初中 以后 功课比 小学 多了 不少",
        targetPinyin = "Shēngrùchūzhōng yǐhòu gōngkèbǐ xiǎoxué duōle bùshǎo",
        wordChips = listOf("功课比:gōngkèbǐ", "以后:yǐhòu", "升入初中:Shēngrùchūzhōng", "多了:duōle", "不少:bùshǎo", "小学:xiǎoxué"),
        correctAnswer = "升入初中,以后,功课比,小学,多了,不少",
        audioToSpeak = "升入初中以后功课比小学多了不少。"
    )
)
