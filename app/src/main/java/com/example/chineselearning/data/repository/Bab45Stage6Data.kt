package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 45 - Stage 6: Tenang/Lega, Memperhatikan & Dalam Hati
 * Kosakata: 放心 (fàngxīn), 注意 (zhùyì), 心里 (xīnlǐ)
 */

val bab45Stage6Part1Exercises = listOf(
    Exercise(
        id = "u45_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请放心这件事交给我",
        targetPinyin = "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ",
        targetTranslation = "Tenang saja, urusan ini serahkan pada saya.",
        dialogueSpeakerText = "换季时要注意及时添衣",
        dialogueSpeakerPinyin = "Huànjì shíyào zhùyì jíshí tiānyī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请放心:Qǐngfàngxīn", "我:wǒ", "件事:jiànshì", "这:zhè", "交给:jiāogěi"),
        correctAnswer = "请放心,这,件事,交给,我",
        audioToSpeak = "请放心这件事交给我。"
    ),
    Exercise(
        id = "u45_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "换季时要注意及时添衣",
        targetPinyin = "Huànjì shíyào zhùyì jíshí tiānyī",
        targetTranslation = "Saat pergantian musim perhatikan untuk segera tambah pakaian hangat.",
        dialogueSpeakerText = "请放心这件事交给我",
        dialogueSpeakerPinyin = "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("换季:Huànjì", "及时:jíshí", "时要:shíyào", "注意:zhùyì", "添衣:tiānyī"),
        correctAnswer = "换季,时要,注意,及时,添衣",
        audioToSpeak = "换季时要注意及时添衣。"
    ),
    Exercise(
        id = "u45_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请放心这件事交给我",
        targetPinyin = "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ",
        targetTranslation = "Tenang saja, urusan ini serahkan pada saya.",
        sentenceWithBlank = "____ 这 件事 交给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请放心:Qǐngfàngxīn", "我:wǒ", "件事:jiànshì", "这:zhè"),
        correctAnswer = "请放心,我",
        audioToSpeak = "请放心这件事交给我。"
    ),
    Exercise(
        id = "u45_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "换季时要注意及时添衣",
        targetPinyin = "Huànjì shíyào zhùyì jíshí tiānyī",
        targetTranslation = "Saat pergantian musim perhatikan untuk segera tambah pakaian hangat.",
        sentenceWithBlank = "____ 时要 注意 及时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("换季:Huànjì", "添衣:tiānyī", "及时:jíshí", "时要:shíyào"),
        correctAnswer = "换季,添衣",
        audioToSpeak = "换季时要注意及时添衣。"
    ),
    Exercise(
        id = "u45_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放心",
        targetPinyin = "fàngxīn",
        targetTranslation = "tenang / lega hati",
        correctAnswer = "tenang / lega hati",
        audioToSpeak = "放心",
        pictureOptions = listOf(
            PictureOption("u45_s6_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u45_s6_p1_p1_1", "tenang / lega hati", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u45_s6_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u45_s6_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u45_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注意",
        targetPinyin = "zhùyì",
        targetTranslation = "memperhatikan",
        correctAnswer = "memperhatikan",
        audioToSpeak = "注意",
        pictureOptions = listOf(
            PictureOption("u45_s6_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u45_s6_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u45_s6_p1_p2_1", "memperhatikan", "", R.drawable.art_edu_study, true),
            PictureOption("u45_s6_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u45_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s6_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u45_s6_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u45_s6_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u45_s6_p1_q3_pc1_opt3", "pasien / orang sakit", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u45_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s6_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u45_s6_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u45_s6_p1_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u45_s6_p1_q3_pc2_opt1", "rawat inap", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u45_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s6_p1_q3_1", "放心", "fàngxīn", "tenang / lega hati"),
            MatchPairItem("u45_s6_p1_q3_2", "注意", "zhùyì", "memperhatikan"),
            MatchPairItem("u45_s6_p1_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s6_p1_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / lega hati",
        sentenceWithBlank = "放心 (________)",
        targetHanzi = "放心",
        targetPinyin = "fàngxīn",
        correctAnswer = "fangxin",
        keyboardKeys = listOf("f", "a", "n", "g", "x", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "放心"
    ),
    Exercise(
        id = "u45_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperhatikan",
        sentenceWithBlank = "注意 (________)",
        targetHanzi = "注意",
        targetPinyin = "zhùyì",
        correctAnswer = "zhuyi",
        keyboardKeys = listOf("z", "h", "u", "y", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "注意"
    ),
    Exercise(
        id = "u45_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请放心 这 件事 交给 我",
        targetPinyin = "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ",
        targetTranslation = "Tenang saja, urusan ini serahkan pada saya.",
        options = listOf(
            "Tenang saja, urusan ini serahkan pada saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tenang saja, urusan ini serahkan pada saya.",
        audioToSpeak = "请放心这件事交给我。"
    ),
    Exercise(
        id = "u45_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "换季 时要 注意 及时 添衣",
        targetPinyin = "Huànjì shíyào zhùyì jíshí tiānyī",
        targetTranslation = "Saat pergantian musim perhatikan untuk segera tambah pakaian hangat.",
        options = listOf(
            "Saat pergantian musim perhatikan untuk segera tambah pakaian hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat pergantian musim perhatikan untuk segera tambah pakaian hangat.",
        audioToSpeak = "换季时要注意及时添衣。"
    ),
    Exercise(
        id = "u45_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请放心 这 件事 交给 我",
        targetPinyin = "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ",
        targetTranslation = "Tenang saja, urusan ini serahkan pada saya.",
        sentenceWithBlank = "________ saja, urusan ini serahkan pada saya.",
        options = listOf("keluar RS (sembuh)", "tenang", "pasien", "rawat inap"),
        correctAnswer = "tenang",
        audioToSpeak = "请放心这件事交给我。"
    ),
    Exercise(
        id = "u45_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tenang saja, urusan ini serahkan pada saya.",
        targetHanzi = "请放心 这 件事 交给 我",
        targetPinyin = "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ",
        wordChips = listOf("请放心:Qǐngfàngxīn", "我:wǒ", "件事:jiànshì", "这:zhè", "交给:jiāogěi"),
        correctAnswer = "请放心,这,件事,交给,我",
        illustrationRes = 0,
        audioToSpeak = "请放心这件事交给我。"
    ),
    Exercise(
        id = "u45_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat pergantian musim perhatikan untuk segera tambah pakaian hangat.",
        targetHanzi = "换季 时要 注意 及时 添衣",
        targetPinyin = "Huànjì shíyào zhùyì jíshí tiānyī",
        wordChips = listOf("换季:Huànjì", "及时:jíshí", "时要:shíyào", "注意:zhùyì", "添衣:tiānyī"),
        correctAnswer = "换季,时要,注意,及时,添衣",
        audioToSpeak = "换季时要注意及时添衣。"
    )
)

val bab45Stage6Part2Exercises = listOf(
    Exercise(
        id = "u45_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注意",
        targetPinyin = "zhùyì",
        targetTranslation = "memperhatikan",
        correctAnswer = "memperhatikan",
        audioToSpeak = "注意",
        pictureOptions = listOf(
            PictureOption("u45_s6_p2_p1_1", "memperhatikan", "", R.drawable.art_tour_travel, true),
            PictureOption("u45_s6_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u45_s6_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u45_s6_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u45_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心里",
        targetPinyin = "xīnlǐ",
        targetTranslation = "dalam hati",
        correctAnswer = "dalam hati",
        audioToSpeak = "心里",
        pictureOptions = listOf(
            PictureOption("u45_s6_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u45_s6_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u45_s6_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s6_p2_p2_1", "dalam hati", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u45_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s6_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u45_s6_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u45_s6_p2_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u45_s6_p2_q3_pc1_opt1", "pasien / orang sakit", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u45_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s6_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s6_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u45_s6_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u45_s6_p2_q3_pc2_opt1", "rawat inap", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u45_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s6_p2_q3_1", "注意", "zhùyì", "memperhatikan"),
            MatchPairItem("u45_s6_p2_q3_2", "心里", "xīnlǐ", "dalam hati"),
            MatchPairItem("u45_s6_p2_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s6_p2_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperhatikan",
        sentenceWithBlank = "注意 (________)",
        targetHanzi = "注意",
        targetPinyin = "zhùyì",
        correctAnswer = "zhuyi",
        keyboardKeys = listOf("z", "h", "u", "y", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "注意"
    ),
    Exercise(
        id = "u45_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam hati",
        sentenceWithBlank = "心里 (________)",
        targetHanzi = "心里",
        targetPinyin = "xīnlǐ",
        correctAnswer = "xinli",
        keyboardKeys = listOf("x", "i", "n", "l", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "心里"
    ),
    Exercise(
        id = "u45_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说检查 结果一切 正常全家人 心里终于 踏实 放心了",
        targetPinyin = "Tīngshuōjiǎnchá jiéguǒyíqiè zhèngchángquánjiārén xīnlǐzhōngyú tāshi fàngxīnle",
        targetTranslation = "Mendengar hasil pemeriksaan semuanya normal, seluruh keluarga akhirnya merasa lega.",
        options = listOf(
            "Mendengar hasil pemeriksaan semuanya normal, seluruh keluarga akhirnya merasa lega.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengar hasil pemeriksaan semuanya normal, seluruh keluarga akhirnya merasa lega.",
        audioToSpeak = "听说检查结果一切正常全家人心里终于踏实放心了。"
    ),
    Exercise(
        id = "u45_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "平时工作 再忙也要 注意保护 视力每 小时远眺 一会儿",
        targetPinyin = "Píngshígōngzuò zàimángyěyào zhùyìbǎohù shìlìměi xiǎoshíyuǎntiào yíhuìr",
        targetTranslation = "Sesibuk apa pun bekerja tetap perhatikan kesehatan mata, lihat jauh tiap jam.",
        options = listOf(
            "Sesibuk apa pun bekerja tetap perhatikan kesehatan mata, lihat jauh tiap jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sesibuk apa pun bekerja tetap perhatikan kesehatan mata, lihat jauh tiap jam.",
        audioToSpeak = "平时工作再忙也要注意保护视力每小时远眺一会儿。"
    ),
    Exercise(
        id = "u45_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听说检查 结果一切 正常全家人 心里终于 踏实 放心了",
        targetPinyin = "Tīngshuōjiǎnchá jiéguǒyíqiè zhèngchángquánjiārén xīnlǐzhōngyú tāshi fàngxīnle",
        targetTranslation = "Mendengar hasil pemeriksaan semuanya normal, seluruh keluarga akhirnya merasa lega.",
        sentenceWithBlank = "Arti dari 「注意」 adalah ________.",
        options = listOf("memperhatikan", "keluar RS (sembuh)", "pasien", "rawat inap"),
        correctAnswer = "memperhatikan",
        audioToSpeak = "听说检查结果一切正常全家人心里终于踏实放心了。"
    ),
    Exercise(
        id = "u45_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar hasil pemeriksaan semuanya normal, seluruh keluarga akhirnya merasa lega.",
        targetHanzi = "听说检查 结果一切 正常全家人 心里终于 踏实 放心了",
        targetPinyin = "Tīngshuōjiǎnchá jiéguǒyíqiè zhèngchángquánjiārén xīnlǐzhōngyú tāshi fàngxīnle",
        wordChips = listOf("正常全家人:zhèngchángquánjiārén", "心里终于:xīnlǐzhōngyú", "踏实:tāshi", "放心了:fàngxīnle", "听说检查:Tīngshuōjiǎnchá", "结果一切:jiéguǒyíqiè"),
        correctAnswer = "听说检查,结果一切,正常全家人,心里终于,踏实,放心了",
        illustrationRes = 0,
        audioToSpeak = "听说检查结果一切正常全家人心里终于踏实放心了。"
    ),
    Exercise(
        id = "u45_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sesibuk apa pun bekerja tetap perhatikan kesehatan mata, lihat jauh tiap jam.",
        targetHanzi = "平时工作 再忙也要 注意保护 视力每 小时远眺 一会儿",
        targetPinyin = "Píngshígōngzuò zàimángyěyào zhùyìbǎohù shìlìměi xiǎoshíyuǎntiào yíhuìr",
        wordChips = listOf("一会儿:yíhuìr", "注意保护:zhùyìbǎohù", "平时工作:Píngshígōngzuò", "视力每:shìlìměi", "小时远眺:xiǎoshíyuǎntiào", "再忙也要:zàimángyěyào"),
        correctAnswer = "平时工作,再忙也要,注意保护,视力每,小时远眺,一会儿",
        audioToSpeak = "平时工作再忙也要注意保护视力每小时远眺一会儿。"
    )
)
