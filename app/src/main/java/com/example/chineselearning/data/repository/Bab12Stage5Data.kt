package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 5: Nyonya & Mencari
 * Kosakata: 女士 (nǚshì), 找 (zhǎo)
 */

val bab12Stage5Part1Exercises = listOf(
    Exercise(
        id = "u12_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "陈女士请进",
        targetPinyin = "Chén nǚshì qǐng jìn",
        targetTranslation = "Ibu Chen, silakan masuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:qǐng", "女士:nǚshì", "陈:Chén", "进:jìn"),
        correctAnswer = "陈,女士,请,进",
        audioToSpeak = "陈女士请进。"
    ),
    Exercise(
        id = "u12_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问你找谁",
        targetPinyin = "Qǐngwèn nǐ zhǎo shéi",
        targetTranslation = "Permisi, Anda mencari siapa?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:nǐ", "找:zhǎo", "请问:Qǐngwèn", "谁:shéi"),
        correctAnswer = "请问,你,找,谁",
        audioToSpeak = "请问你找谁。"
    ),
    Exercise(
        id = "u12_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "陈女士请进",
        targetPinyin = "Chén nǚshì qǐng jìn",
        targetTranslation = "Ibu Chen, silakan masuk.",
        sentenceWithBlank = "____ 女士 请 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("陈:Chén", "进:jìn", "请:qǐng", "女士:nǚshì"),
        correctAnswer = "陈,进",
        audioToSpeak = "陈女士请进。"
    ),
    Exercise(
        id = "u12_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问你找谁",
        targetPinyin = "Qǐngwèn nǐ zhǎo shéi",
        targetTranslation = "Permisi, Anda mencari siapa?",
        sentenceWithBlank = "____ 你 找 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "谁:shéi", "你:nǐ", "找:zhǎo"),
        correctAnswer = "请问,谁",
        audioToSpeak = "请问你找谁。"
    ),
    Exercise(
        id = "u12_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女士",
        targetPinyin = "nǚshì",
        targetTranslation = "Nyonya / Ibu",
        correctAnswer = "Nyonya / Ibu",
        audioToSpeak = "女士",
        pictureOptions = listOf(
            PictureOption("u12_s5_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u12_s5_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u12_s5_p1_p1_1", "Nyonya / Ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u12_s5_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u12_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "找",
        targetPinyin = "zhǎo",
        targetTranslation = "mencari",
        correctAnswer = "mencari",
        audioToSpeak = "找",
        pictureOptions = listOf(
            PictureOption("u12_s5_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u12_s5_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u12_s5_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u12_s5_p1_p2_1", "mencari", "", R.drawable.art_action_search, true)
        )
    ),
    Exercise(
        id = "u12_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s5_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u12_s5_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u12_s5_p1_q3_pc1_opt1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s5_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u12_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s5_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u12_s5_p1_q3_pc2_opt3", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s5_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u12_s5_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u12_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s5_p1_q3_1", "女士", "nǚshì", "Nyonya / Ibu"),
            MatchPairItem("u12_s5_p1_q3_2", "找", "zhǎo", "mencari"),
            MatchPairItem("u12_s5_p1_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s5_p1_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nyonya / Ibu",
        sentenceWithBlank = "女士 (________)",
        targetHanzi = "女士",
        targetPinyin = "nǚshì",
        correctAnswer = "nvshi",
        keyboardKeys = listOf("n", "v", "s", "h", "i", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "女士"
    ),
    Exercise(
        id = "u12_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari",
        sentenceWithBlank = "找 (________)",
        targetHanzi = "找",
        targetPinyin = "zhǎo",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "找"
    ),
    Exercise(
        id = "u12_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "陈 女士 请 进",
        targetPinyin = "Chén nǚshì qǐng jìn",
        targetTranslation = "Ibu Chen, silakan masuk.",
        options = listOf(
            "Ibu Chen, silakan masuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu Chen, silakan masuk.",
        audioToSpeak = "陈女士请进。"
    ),
    Exercise(
        id = "u12_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 你 找 谁",
        targetPinyin = "Qǐngwèn nǐ zhǎo shéi",
        targetTranslation = "Permisi, Anda mencari siapa?",
        options = listOf(
            "Permisi, Anda mencari siapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, Anda mencari siapa?",
        audioToSpeak = "请问你找谁。"
    ),
    Exercise(
        id = "u12_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "陈 女士 请 进",
        targetPinyin = "Chén nǚshì qǐng jìn",
        targetTranslation = "Ibu Chen, silakan masuk.",
        sentenceWithBlank = "Arti dari 「女士」 adalah ________.",
        options = listOf("bekerja", "berangkat kerja", "perusahaan", "Nyonya"),
        correctAnswer = "Nyonya",
        audioToSpeak = "陈女士请进。"
    ),
    Exercise(
        id = "u12_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu Chen, silakan masuk.",
        targetHanzi = "陈 女士 请 进",
        targetPinyin = "Chén nǚshì qǐng jìn",
        wordChips = listOf("请:qǐng", "女士:nǚshì", "陈:Chén", "进:jìn"),
        correctAnswer = "陈,女士,请,进",
        illustrationRes = 0,
        audioToSpeak = "陈女士请进。"
    ),
    Exercise(
        id = "u12_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, Anda mencari siapa?",
        targetHanzi = "请问 你 找 谁",
        targetPinyin = "Qǐngwèn nǐ zhǎo shéi",
        wordChips = listOf("你:nǐ", "找:zhǎo", "请问:Qǐngwèn", "谁:shéi"),
        correctAnswer = "请问,你,找,谁",
        audioToSpeak = "请问你找谁。"
    )
)

val bab12Stage5Part2Exercises = listOf(
    Exercise(
        id = "u12_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女士",
        targetPinyin = "nǚshì",
        targetTranslation = "Nyonya / Ibu",
        correctAnswer = "Nyonya / Ibu",
        audioToSpeak = "女士",
        pictureOptions = listOf(
            PictureOption("u12_s5_p2_p1_1", "Nyonya / Ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u12_s5_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u12_s5_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u12_s5_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u12_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "找",
        targetPinyin = "zhǎo",
        targetTranslation = "mencari",
        correctAnswer = "mencari",
        audioToSpeak = "找",
        pictureOptions = listOf(
            PictureOption("u12_s5_p2_p2_1", "mencari", "", R.drawable.art_action_search, true),
            PictureOption("u12_s5_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u12_s5_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u12_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u12_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s5_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u12_s5_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u12_s5_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u12_s5_p2_q3_pc1_opt1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s5_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u12_s5_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u12_s5_p2_q3_pc2_opt1", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s5_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u12_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s5_p2_q3_1", "女士", "nǚshì", "Nyonya / Ibu"),
            MatchPairItem("u12_s5_p2_q3_2", "找", "zhǎo", "mencari"),
            MatchPairItem("u12_s5_p2_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s5_p2_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nyonya / Ibu",
        sentenceWithBlank = "女士 (________)",
        targetHanzi = "女士",
        targetPinyin = "nǚshì",
        correctAnswer = "nvshi",
        keyboardKeys = listOf("n", "v", "s", "h", "i", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "女士"
    ),
    Exercise(
        id = "u12_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari",
        sentenceWithBlank = "找 (________)",
        targetHanzi = "找",
        targetPinyin = "zhǎo",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "找"
    ),
    Exercise(
        id = "u12_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "张女士 是 我们 部门 的 经理",
        targetPinyin = "Zhāngnǚshì shì wǒmen bùmén de jīnglǐ",
        targetTranslation = "Ibu Zhang adalah manajer departemen kami.",
        options = listOf(
            "Ibu Zhang adalah manajer departemen kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu Zhang adalah manajer departemen kami.",
        audioToSpeak = "张女士是我们部门的经理。"
    ),
    Exercise(
        id = "u12_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我正在 找 刚才 放在 桌上 的笔",
        targetPinyin = "Wǒzhèngzài zhǎo gāngcái fàngzài zhuōshàng debǐ",
        targetTranslation = "Saya sedang mencari pena yang barusan ditaruh di meja.",
        options = listOf(
            "Saya sedang mencari pena yang barusan ditaruh di meja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sedang mencari pena yang barusan ditaruh di meja.",
        audioToSpeak = "我正在找刚才放在桌上的笔。"
    ),
    Exercise(
        id = "u12_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "张女士 是 我们 部门 的 经理",
        targetPinyin = "Zhāngnǚshì shì wǒmen bùmén de jīnglǐ",
        targetTranslation = "Ibu Zhang adalah manajer departemen kami.",
        sentenceWithBlank = "Arti dari 「女士」 adalah ________.",
        options = listOf("bekerja", "perusahaan", "berangkat kerja", "Nyonya"),
        correctAnswer = "Nyonya",
        audioToSpeak = "张女士是我们部门的经理。"
    ),
    Exercise(
        id = "u12_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu Zhang adalah manajer departemen kami.",
        targetHanzi = "张女士 是 我们 部门 的 经理",
        targetPinyin = "Zhāngnǚshì shì wǒmen bùmén de jīnglǐ",
        wordChips = listOf("是:shì", "张女士:Zhāngnǚshì", "我们:wǒmen", "部门:bùmén", "经理:jīnglǐ", "的:de"),
        correctAnswer = "张女士,是,我们,部门,的,经理",
        illustrationRes = 0,
        audioToSpeak = "张女士是我们部门的经理。"
    ),
    Exercise(
        id = "u12_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sedang mencari pena yang barusan ditaruh di meja.",
        targetHanzi = "我正在 找 刚才 放在 桌上 的笔",
        targetPinyin = "Wǒzhèngzài zhǎo gāngcái fàngzài zhuōshàng debǐ",
        wordChips = listOf("桌上:zhuōshàng", "找:zhǎo", "我正在:Wǒzhèngzài", "的笔:debǐ", "刚才:gāngcái", "放在:fàngzài"),
        correctAnswer = "我正在,找,刚才,放在,桌上,的笔",
        audioToSpeak = "我正在找刚才放在桌上的笔。"
    )
)
