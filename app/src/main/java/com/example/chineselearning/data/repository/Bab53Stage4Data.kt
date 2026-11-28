package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab53Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (或 -> atau opsi resmi)
    Exercise(
        id = "u53_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或",
        targetPinyin = "huò",
        targetTranslation = "atau",
        correctAnswer = "atau",
        audioToSpeak = "或",
        pictureOptions = listOf(
            PictureOption("u53_s4_p1_opt1", "atau", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u53_s4_p1_opt2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u53_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Daftar sertakan pasfoto satu atau dua inci.)
    Exercise(
        id = "u53_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daftar harap lampirkan pasfoto dokumen satu atau dua inci.",
        targetHanzi = "报名 请 附上一寸 或 两寸 近期 证件 照片 。",
        targetPinyin = "Bàomíng qǐng fùshàngyícùn huò liǎngcùn jìnqī zhèngjiàn zhàopiàn .",
        wordChips = listOf("报名:Bàomíng", "请:qǐng", "附上一寸:fùshàngyícùn", "或:huò", "两寸:liǎngcùn", "近期:jìnqī", "证件:zhèngjiàn", "照片:zhàopiàn", "。:."),
        correctAnswer = "报名,请,附上一寸,或,两寸,近期,证件,照片,。",
        audioToSpeak = "申请者提交报名表时请附带附上一寸或两寸近期免冠证件照。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Opsi Atau & Alternatif)
    Exercise(
        id = "u53_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p1_m1", "或", "huò", "atau (formal)"),
            MatchPairItem("u53_s4_p1_m2", "或者", "huòzhě", "atau (alternatif)"),
            MatchPairItem("u53_s4_p1_m3", "照片", "zhàopiàn", "foto gambar"),
            MatchPairItem("u53_s4_p1_m4", "徒步", "túbù", "trekking bukit")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (atau -> huò)
    Exercise(
        id = "u53_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau",
        sentenceWithBlank = "或 (________)",
        targetHanzi = "或",
        targetPinyin = "huò",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "或"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan bisa baca buku atau trekking di hutan.",
        targetHanzi = "周末 可以 看书 或者 去 森林 徒步 。",
        targetPinyin = "Zhōumò kěyǐ kànshū huòzhě qù sēnlín túbù .",
        wordChips = listOf("周末:Zhōumò", "可以:kěyǐ", "看书:kànshū", "或者:huòzhě", "去:qù", "森林:sēnlín", "徒步:túbù", "。:."),
        correctAnswer = "周末,可以,看书,或者,去,森林,徒步,。",
        illustrationRes = 0,
        audioToSpeak = "周末你可以选择在家静心看书，或者去郊外森林步道徒步健行。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 晚饭 在家 做 或者 出去 吃 都可以 。",
        targetPinyin = "Jīntiān wǎnfàn zàijiā zuò huòzhě chūqù chī dōukěyǐ .",
        targetTranslation = "Makan malam masak di rumah atau makan luar boleh.",
        correctAnswer = "Jīntiān wǎnfàn zàijiā zuò huòzhě chūqù chī dōukěyǐ .\n今天 晚饭 在家 做 或者 出去 吃 都可以 。",
        options = listOf(
            "Jīntiān wǎnfàn zàijiā zuò huòzhě chūqù chī dōukěyǐ .\n今天 晚饭 在家 做 或者 出去 吃 都可以 。",
            "Jīnwǎn yèxiāo fángnèi zhǔ háishi yánjiē cháng dōuxiāngdāng .\n今晚 夜宵 房内 煮 还是 沿街 尝 都相当 。",
            "Cǐkè yǐnpǐn húzhōng pào huòqiě tángqián zhuó jiēshìyí .\n此刻 饮品 壶中 泡 或且 堂前 酌 皆适宜 。"
        ),
        audioToSpeak = "今天晚饭在家做或者出去吃都可以。"
    ),

    // 7. Soal 7: Pilihan Gambar (或者 -> atau alternatif)
    Exercise(
        id = "u53_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或者",
        targetPinyin = "huòzhě",
        targetTranslation = "atau",
        correctAnswer = "atau",
        audioToSpeak = "或者",
        pictureOptions = listOf(
            PictureOption("u53_s4_p1_opt7_1", "atau", "", R.drawable.ic_story_book_open, true),
            PictureOption("u53_s4_p1_opt7_2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u53_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u53_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (atau -> huòzhě)
    Exercise(
        id = "u53_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau (alternatif)",
        sentenceWithBlank = "或者 (________)",
        targetHanzi = "或者",
        targetPinyin = "huòzhě",
        correctAnswer = "huozhe",
        keyboardKeys = listOf("h", "u", "o", "z", "e", "a", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "或者"
    ),

    // 9. Soal 9: Susun Kalimat (Kamu bisa kirim email atau telepon kontak saya.)
    Exercise(
        id = "u53_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa mengirim email atau menelepon hubungi saya.",
        targetHanzi = "你可以 发 邮件 或者 打 电话 联络 我 。",
        targetPinyin = "Nǐkěyǐ fā yóujiàn huòzhě dǎ diànhuà liánluò wǒ .",
        wordChips = listOf("你可以:Nǐkěyǐ", "发:fā", "邮件:yóujiàn", "或者:huòzhě", "打:dǎ", "电话:diànhuà", "联络:liánluò", "我:wǒ", "。:."),
        correctAnswer = "你可以,发,邮件,或者,打,电话,联络,我,。",
        audioToSpeak = "你可以发邮件或者打电话联络我。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Opsi & Alternatif)
    Exercise(
        id = "u53_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p1_m10_1", "或", "huò", "atau"),
            MatchPairItem("u53_s4_p1_m10_2", "或者", "huòzhě", "ataupun"),
            MatchPairItem("u53_s4_p1_m3", "邮件", "yóujiàn", "email surel"),
            MatchPairItem("u53_s4_p1_m4", "联络", "liánluò", "menghubungi")
        )
    )
)

val bab53Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (然后 -> kemudian setelah itu)
    Exercise(
        id = "u53_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "然后",
        targetPinyin = "ránhòu",
        targetTranslation = "kemudian",
        correctAnswer = "kemudian",
        audioToSpeak = "然后",
        pictureOptions = listOf(
            PictureOption("u53_s4_p2_opt1", "kemudian", "", R.drawable.ic_edu_study, true),
            PictureOption("u53_s4_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Daftar data dulu baru masuk ruang ujian.)
    Exercise(
        id = "u53_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong daftar info terlebih dahulu, kemudian baru masuk ruangan ujian.",
        targetHanzi = "请 先 登记 信息 ， 然后 再 进 考场 。",
        targetPinyin = "Qǐng xiān dēngjì xìnxī , ránhòu zài jìn kǎochǎng .",
        wordChips = listOf("请:Qǐng", "先:xiān", "登记:dēngjì", "信息:xìnxī", "，:,", "然后:ránhòu", "再:zài", "进:jìn", "考场:kǎochǎng", "。:."),
        correctAnswer = "请,先,登记,信息,，,然后,再,进,考场,。",
        audioToSpeak = "请大家先在总服务台登记好身份信息，然后再前往三楼考场。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemudian & Hingga)
    Exercise(
        id = "u53_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p2_m1", "然后", "ránhòu", "kemudian"),
            MatchPairItem("u53_s4_p2_m2", "直到", "zhídào", "hingga saat"),
            MatchPairItem("u53_s4_p2_m3_1", "登记", "dēngjì", "mendaftar"),
            MatchPairItem("u53_s4_p2_m4", "深夜", "shēnyè", "larut malam")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kemudian -> ránhòu)
    Exercise(
        id = "u53_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian / setelah itu",
        sentenceWithBlank = "然后 (________)",
        targetHanzi = "然后",
        targetPinyin = "ránhòu",
        correctAnswer = "ranhou",
        keyboardKeys = listOf("r", "a", "n", "h", "o", "u", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "然后"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Diskusi akademik terus berjalan sampai larut malam.",
        targetHanzi = "学术 研讨 一直 持续 到 直到 深夜 。",
        targetPinyin = "Xuéshù yántǎo yìzhí chíxù dào zhídào shēnyè .",
        wordChips = listOf("学术:Xuéshù", "研讨:yántǎo", "一直:yìzhí", "持续:chíxù", "到:dào", "直到:zhídào", "深夜:shēnyè", "。:."),
        correctAnswer = "学术,研讨,一直,持续,到,直到,深夜,。",
        illustrationRes = 0,
        audioToSpeak = "大家热烈的学术交流讨论一直持续到深夜，直到熄灯才依依不舍散去。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 完 早饭 ， 然后 我们 出发 去 车站 。",
        targetPinyin = "Chī wán zǎofàn , ránhòu wǒmen chūfā qù chēzhàn .",
        targetTranslation = "Selesai sarapan, baru kemudian kita berangkat ke stasiun.",
        correctAnswer = "Chī wán zǎofàn , ránhòu wǒmen chūfā qù chēzhàn .\n吃 完 早饭 ， 然后 我们 出发 去 车站 。",
        options = listOf(
            "Chī wán zǎofàn , ránhòu wǒmen chūfā qù chēzhàn .\n吃 完 早饭 ， 然后 我们 出发 去 车站 。",
            "Yǐn bì chénmíng , suíhòu shīshēng dòngshēn fù yìzhàn .\n饮 毕 晨茗 ， 随后 师生 动身 赴 驿站 。",
            "Yòng bà zǎodiǎn , jǐnjiē zhòngyǒu qǐchéng wǎng mǎtóu .\n用 罢 早点 ， 紧接 众友 启程 往 码头 。"
        ),
        audioToSpeak = "吃完早饭，然后我们出发去车站。"
    ),

    // 7. Soal 7: Pilihan Gambar (直到 -> hingga sampai larut)
    Exercise(
        id = "u53_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直到",
        targetPinyin = "zhídào",
        targetTranslation = "hingga",
        correctAnswer = "hingga",
        audioToSpeak = "直到",
        pictureOptions = listOf(
            PictureOption("u53_s4_p2_opt7_1", "hingga", "", R.drawable.ic_moon_night, true),
            PictureOption("u53_s4_p2_opt7_2", "matahari", "", R.drawable.ic_sun_noon, false),
            PictureOption("u53_s4_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u53_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (hingga -> zhídào)
    Exercise(
        id = "u53_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga / sampai dengan",
        sentenceWithBlank = "直到 (________)",
        targetHanzi = "直到",
        targetPinyin = "zhídào",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "直到"
    ),

    // 9. Soal 9: Susun Kalimat (Membaca di perpustakaan sampai tutup pintu.)
    Exercise(
        id = "u53_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia membaca buku di perpustakaan hingga waktu tutup pintu.",
        targetHanzi = "他 在 图书馆 看书 直到 闭馆 关门 。",
        targetPinyin = "Tā zài túshūguǎn kànshū zhídào bìguǎn guānmén .",
        wordChips = listOf("他:Tā", "在:zài", "图书馆:túshūguǎn", "看书:kànshū", "直到:zhídào", "闭馆:bìguǎn", "关门:guānmén", "。:."),
        correctAnswer = "他,在,图书馆,看书,直到,闭馆,关门,。",
        audioToSpeak = "他在图书馆看书直到闭馆关门。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Langkah & Batas Waktu)
    Exercise(
        id = "u53_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p2_m10_1", "然后", "ránhòu", "setelah itu"),
            MatchPairItem("u53_s4_p2_m10_2", "直到", "zhídào", "hingga batas"),
            MatchPairItem("u53_s4_p2_m3", "早饭", "zǎofàn", "sarapan"),
            MatchPairItem("u53_s4_p2_m4", "关门", "guānmén", "tutup pintu")
        )
    )
)
