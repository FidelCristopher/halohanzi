package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 243 - Stage 2: Berkunjung, Melengkapi & Menopang
 * Kosakata: 拜访 (bàifǎng), 补 (bǔ), 撑 (chēng)
 */

val bab243Stage2Part1Exercises = listOf(
    Exercise(
        id = "u243_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我打算去拜访大学时的导师",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī",
        targetTranslation = "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.",
        dialogueSpeakerText = "昨晚熬夜了今天中午得补一觉",
        dialogueSpeakerPinyin = "Zuówǎn áoyè le jīntiān zhōngwǔ děi bǔ yíjiào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大学:dàxué", "时的:shíde", "去:qù", "周末:Zhōumò", "拜访:bàifǎng", "我:wǒ", "导师:dǎoshī", "打算:dǎsuàn"),
        correctAnswer = "周末,我,打算,去,拜访,大学,时的,导师",
        audioToSpeak = "周末我打算去拜访大学时的导师。"
    ),
    Exercise(
        id = "u243_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "昨晚熬夜了今天中午得补一觉",
        targetPinyin = "Zuówǎn áoyè le jīntiān zhōngwǔ děi bǔ yíjiào",
        targetTranslation = "Semalam begadang, siang ini harus menebus tidur sebentar.",
        dialogueSpeakerText = "周末我打算去拜访大学时的导师",
        dialogueSpeakerPinyin = "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("得:děi", "熬夜:áoyè", "今天:jīntiān", "昨晚:Zuówǎn", "一觉:yíjiào", "了:le", "中午:zhōngwǔ", "补:bǔ"),
        correctAnswer = "昨晚,熬夜,了,今天,中午,得,补,一觉",
        audioToSpeak = "昨晚熬夜了今天中午得补一觉。"
    ),
    Exercise(
        id = "u243_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我打算去拜访大学时的导师",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī",
        targetTranslation = "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.",
        sentenceWithBlank = "____ 我 打算 去 拜访 大学 时的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "导师:dǎoshī", "大学:dàxué", "时的:shíde"),
        correctAnswer = "周末,导师",
        audioToSpeak = "周末我打算去拜访大学时的导师。"
    ),
    Exercise(
        id = "u243_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "昨晚熬夜了今天中午得补一觉",
        targetPinyin = "Zuówǎn áoyè le jīntiān zhōngwǔ děi bǔ yíjiào",
        targetTranslation = "Semalam begadang, siang ini harus menebus tidur sebentar.",
        sentenceWithBlank = "____ 熬夜 了 今天 中午 得 补 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("昨晚:Zuówǎn", "一觉:yíjiào", "得:děi", "熬夜:áoyè"),
        correctAnswer = "昨晚,一觉",
        audioToSpeak = "昨晚熬夜了今天中午得补一觉。"
    ),
    Exercise(
        id = "u243_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拜访",
        targetPinyin = "bàifǎng",
        targetTranslation = "mengunjungi (formal)",
        correctAnswer = "mengunjungi (formal)",
        audioToSpeak = "拜访",
        pictureOptions = listOf(
            PictureOption("u243_s2_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u243_s2_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u243_s2_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u243_s2_p1_p1_1", "mengunjungi (formal)", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u243_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补",
        targetPinyin = "bǔ",
        targetTranslation = "menambal / melengkapi",
        correctAnswer = "menambal / melengkapi",
        audioToSpeak = "补",
        pictureOptions = listOf(
            PictureOption("u243_s2_p1_p2_1", "menambal / melengkapi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u243_s2_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u243_s2_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u243_s2_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u243_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s2_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u243_s2_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u243_s2_p1_q3_pc1_opt1", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s2_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u243_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s2_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u243_s2_p1_q3_pc2_opt1", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s2_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u243_s2_p1_q3_pc2_opt3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u243_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s2_p1_q3_1", "拜访", "bàifǎng", "mengunjungi (formal)"),
            MatchPairItem("u243_s2_p1_q3_2", "补", "bǔ", "menambal / melengkapi"),
            MatchPairItem("u243_s2_p1_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s2_p1_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengunjungi (formal)",
        sentenceWithBlank = "拜访 (________)",
        targetHanzi = "拜访",
        targetPinyin = "bàifǎng",
        correctAnswer = "baifang",
        keyboardKeys = listOf("b", "a", "i", "f", "n", "g", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "拜访"
    ),
    Exercise(
        id = "u243_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambal / melengkapi",
        sentenceWithBlank = "补 (________)",
        targetHanzi = "补",
        targetPinyin = "bǔ",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "补"
    ),
    Exercise(
        id = "u243_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 打算 去 拜访 大学 时的 导师",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī",
        targetTranslation = "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.",
        options = listOf(
            "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.",
        audioToSpeak = "周末我打算去拜访大学时的导师。"
    ),
    Exercise(
        id = "u243_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 熬夜 了 今天 中午 得 补 一觉",
        targetPinyin = "Zuówǎn áoyè le jīntiān zhōngwǔ děi bǔ yíjiào",
        targetTranslation = "Semalam begadang, siang ini harus menebus tidur sebentar.",
        options = listOf(
            "Semalam begadang, siang ini harus menebus tidur sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semalam begadang, siang ini harus menebus tidur sebentar.",
        audioToSpeak = "昨晚熬夜了今天中午得补一觉。"
    ),
    Exercise(
        id = "u243_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我 打算 去 拜访 大学 时的 导师",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī",
        targetTranslation = "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.",
        sentenceWithBlank = "Akhir pekan saya berencana ________ dosen pembimbing saat kuliah.",
        options = listOf("mengunjungi (formal)", "pegawai", "memimpin", "bersemangat maju"),
        correctAnswer = "mengunjungi (formal)",
        audioToSpeak = "周末我打算去拜访大学时的导师。"
    ),
    Exercise(
        id = "u243_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.",
        targetHanzi = "周末 我 打算 去 拜访 大学 时的 导师",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī",
        wordChips = listOf("大学:dàxué", "时的:shíde", "去:qù", "周末:Zhōumò", "拜访:bàifǎng", "我:wǒ", "导师:dǎoshī", "打算:dǎsuàn"),
        correctAnswer = "周末,我,打算,去,拜访,大学,时的,导师",
        illustrationRes = 0,
        audioToSpeak = "周末我打算去拜访大学时的导师。"
    ),
    Exercise(
        id = "u243_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semalam begadang, siang ini harus menebus tidur sebentar.",
        targetHanzi = "昨晚 熬夜 了 今天 中午 得 补 一觉",
        targetPinyin = "Zuówǎn áoyè le jīntiān zhōngwǔ děi bǔ yíjiào",
        wordChips = listOf("得:děi", "熬夜:áoyè", "今天:jīntiān", "昨晚:Zuówǎn", "一觉:yíjiào", "了:le", "中午:zhōngwǔ", "补:bǔ"),
        correctAnswer = "昨晚,熬夜,了,今天,中午,得,补,一觉",
        audioToSpeak = "昨晚熬夜了今天中午得补一觉。"
    )
)

val bab243Stage2Part2Exercises = listOf(
    Exercise(
        id = "u243_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补",
        targetPinyin = "bǔ",
        targetTranslation = "menambal / melengkapi",
        correctAnswer = "menambal / melengkapi",
        audioToSpeak = "补",
        pictureOptions = listOf(
            PictureOption("u243_s2_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u243_s2_p2_p1_1", "menambal / melengkapi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u243_s2_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u243_s2_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u243_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撑",
        targetPinyin = "chēng",
        targetTranslation = "menopang / membuka payung",
        correctAnswer = "menopang / membuka payung",
        audioToSpeak = "撑",
        pictureOptions = listOf(
            PictureOption("u243_s2_p2_p2_1", "menopang / membuka payung", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u243_s2_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u243_s2_p2_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u243_s2_p2_p2_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u243_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s2_p2_q3_pc1_opt2", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s2_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u243_s2_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u243_s2_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u243_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s2_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u243_s2_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u243_s2_p2_q3_pc2_opt3", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s2_p2_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u243_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s2_p2_q3_1", "补", "bǔ", "menambal / melengkapi"),
            MatchPairItem("u243_s2_p2_q3_2", "撑", "chēng", "menopang / membuka payung"),
            MatchPairItem("u243_s2_p2_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s2_p2_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambal / melengkapi",
        sentenceWithBlank = "补 (________)",
        targetHanzi = "补",
        targetPinyin = "bǔ",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "补"
    ),
    Exercise(
        id = "u243_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menopang / membuka payung",
        sentenceWithBlank = "撑 (________)",
        targetHanzi = "撑",
        targetPinyin = "chēng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "撑"
    ),
    Exercise(
        id = "u243_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 下雨 了 出门 记得 撑 伞",
        targetPinyin = "Wàimiàn xiàyǔ le chūmén jìde chēng sǎn",
        targetTranslation = "Di luar sedang hujan, ingat buka payung saat keluar.",
        options = listOf(
            "Di luar sedang hujan, ingat buka payung saat keluar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar sedang hujan, ingat buka payung saat keluar.",
        audioToSpeak = "外面下雨了出门记得撑伞。"
    ),
    Exercise(
        id = "u243_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 下午 我们 一起 去 拜访 重要 客户",
        targetPinyin = "Míngtiān xiàwǔ wǒmen yìqǐ qù bàifǎng zhòngyào kèhù",
        targetTranslation = "Besok sore kita bersama-sama mengunjungi klien penting.",
        options = listOf(
            "Besok sore kita bersama-sama mengunjungi klien penting.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok sore kita bersama-sama mengunjungi klien penting.",
        audioToSpeak = "明天下午我们一起去拜访重要客户。"
    ),
    Exercise(
        id = "u243_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外面 下雨 了 出门 记得 撑 伞",
        targetPinyin = "Wàimiàn xiàyǔ le chūmén jìde chēng sǎn",
        targetTranslation = "Di luar sedang hujan, ingat buka payung saat keluar.",
        sentenceWithBlank = "Arti dari 「补」 adalah ________.",
        options = listOf("bersemangat maju", "menambal", "pegawai", "memimpin"),
        correctAnswer = "menambal",
        audioToSpeak = "外面下雨了出门记得撑伞。"
    ),
    Exercise(
        id = "u243_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar sedang hujan, ingat buka payung saat keluar.",
        targetHanzi = "外面 下雨 了 出门 记得 撑 伞",
        targetPinyin = "Wàimiàn xiàyǔ le chūmén jìde chēng sǎn",
        wordChips = listOf("记得:jìde", "下雨:xiàyǔ", "外面:Wàimiàn", "伞:sǎn", "撑:chēng", "了:le", "出门:chūmén"),
        correctAnswer = "外面,下雨,了,出门,记得,撑,伞",
        illustrationRes = 0,
        audioToSpeak = "外面下雨了出门记得撑伞。"
    ),
    Exercise(
        id = "u243_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok sore kita bersama-sama mengunjungi klien penting.",
        targetHanzi = "明天 下午 我们 一起 去 拜访 重要 客户",
        targetPinyin = "Míngtiān xiàwǔ wǒmen yìqǐ qù bàifǎng zhòngyào kèhù",
        wordChips = listOf("重要:zhòngyào", "客户:kèhù", "下午:xiàwǔ", "一起:yìqǐ", "明天:Míngtiān", "去:qù", "拜访:bàifǎng", "我们:wǒmen"),
        correctAnswer = "明天,下午,我们,一起,去,拜访,重要,客户",
        audioToSpeak = "明天下午我们一起去拜访重要客户。"
    )
)
