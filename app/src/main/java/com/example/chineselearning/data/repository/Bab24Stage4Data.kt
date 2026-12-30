package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 4: Pintu & Depan Pintu
 * Kosakata: 门 (mén), 门口 (ménkǒu)
 */

val bab24Stage4Part1Exercises = listOf(
    Exercise(
        id = "u24_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请随手关一下门",
        targetPinyin = "Qǐng suíshǒu guān yíxià mén",
        targetTranslation = "Tolong tutup pintu setelah lewat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一下:yíxià", "请:Qǐng", "关:guān", "门:mén", "随手:suíshǒu"),
        correctAnswer = "请,随手,关,一下,门",
        audioToSpeak = "请随手关一下门。"
    ),
    Exercise(
        id = "u24_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在门口等你",
        targetPinyin = "Wǒ zài ménkǒu děng nǐ",
        targetTranslation = "Saya menunggumu di depan gerbang.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:nǐ", "等:děng", "门口:ménkǒu", "我:Wǒ", "在:zài"),
        correctAnswer = "我,在,门口,等,你",
        audioToSpeak = "我在门口等你。"
    ),
    Exercise(
        id = "u24_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请随手关一下门",
        targetPinyin = "Qǐng suíshǒu guān yíxià mén",
        targetTranslation = "Tolong tutup pintu setelah lewat.",
        sentenceWithBlank = "____ 随手 关 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "门:mén", "一下:yíxià", "关:guān"),
        correctAnswer = "请,门",
        audioToSpeak = "请随手关一下门。"
    ),
    Exercise(
        id = "u24_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在门口等你",
        targetPinyin = "Wǒ zài ménkǒu děng nǐ",
        targetTranslation = "Saya menunggumu di depan gerbang.",
        sentenceWithBlank = "____ 在 门口 等 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你:nǐ", "等:děng", "门口:ménkǒu"),
        correctAnswer = "我,你",
        audioToSpeak = "我在门口等你。"
    ),
    Exercise(
        id = "u24_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门",
        targetPinyin = "mén",
        targetTranslation = "pintu",
        correctAnswer = "pintu",
        audioToSpeak = "门",
        pictureOptions = listOf(
            PictureOption("u24_s4_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u24_s4_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u24_s4_p1_p1_1", "pintu", "", R.drawable.art_fam_table, true),
            PictureOption("u24_s4_p1_p1_3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u24_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门口",
        targetPinyin = "ménkǒu",
        targetTranslation = "depan pintu / gerbang",
        correctAnswer = "depan pintu / gerbang",
        audioToSpeak = "门口",
        pictureOptions = listOf(
            PictureOption("u24_s4_p1_p2_1", "depan pintu / gerbang", "", R.drawable.art_fam_table, true),
            PictureOption("u24_s4_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u24_s4_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u24_s4_p1_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u24_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s4_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u24_s4_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u24_s4_p1_q3_pc1_opt2", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s4_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u24_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s4_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u24_s4_p1_q3_pc2_opt4", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s4_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u24_s4_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u24_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s4_p1_q3_1", "门", "mén", "pintu"),
            MatchPairItem("u24_s4_p1_q3_2", "门口", "ménkǒu", "depan pintu / gerbang"),
            MatchPairItem("u24_s4_p1_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s4_p1_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pintu",
        sentenceWithBlank = "门 (________)",
        targetHanzi = "门",
        targetPinyin = "mén",
        correctAnswer = "men",
        keyboardKeys = listOf("m", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "门"
    ),
    Exercise(
        id = "u24_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "depan pintu / gerbang",
        sentenceWithBlank = "门口 (________)",
        targetHanzi = "门口",
        targetPinyin = "ménkǒu",
        correctAnswer = "menkou",
        keyboardKeys = listOf("m", "e", "n", "k", "o", "u", "a", "i", "b", "d", "g", "h"),
        audioToSpeak = "门口"
    ),
    Exercise(
        id = "u24_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 随手 关 一下 门",
        targetPinyin = "Qǐng suíshǒu guān yíxià mén",
        targetTranslation = "Tolong tutup pintu setelah lewat.",
        options = listOf(
            "Tolong tutup pintu setelah lewat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tutup pintu setelah lewat.",
        audioToSpeak = "请随手关一下门。"
    ),
    Exercise(
        id = "u24_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 门口 等 你",
        targetPinyin = "Wǒ zài ménkǒu děng nǐ",
        targetTranslation = "Saya menunggumu di depan gerbang.",
        options = listOf(
            "Saya menunggumu di depan gerbang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menunggumu di depan gerbang.",
        audioToSpeak = "我在门口等你。"
    ),
    Exercise(
        id = "u24_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 随手 关 一下 门",
        targetPinyin = "Qǐng suíshǒu guān yíxià mén",
        targetTranslation = "Tolong tutup pintu setelah lewat.",
        sentenceWithBlank = "Tolong tutup ________ setelah lewat.",
        options = listOf("ruang kelas", "SMA", "pintu", "kelas"),
        correctAnswer = "pintu",
        audioToSpeak = "请随手关一下门。"
    ),
    Exercise(
        id = "u24_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tutup pintu setelah lewat.",
        targetHanzi = "请 随手 关 一下 门",
        targetPinyin = "Qǐng suíshǒu guān yíxià mén",
        wordChips = listOf("一下:yíxià", "请:Qǐng", "关:guān", "门:mén", "随手:suíshǒu"),
        correctAnswer = "请,随手,关,一下,门",
        illustrationRes = 0,
        audioToSpeak = "请随手关一下门。"
    ),
    Exercise(
        id = "u24_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya menunggumu di depan gerbang.",
        targetHanzi = "我 在 门口 等 你",
        targetPinyin = "Wǒ zài ménkǒu děng nǐ",
        wordChips = listOf("你:nǐ", "等:děng", "门口:ménkǒu", "我:Wǒ", "在:zài"),
        correctAnswer = "我,在,门口,等,你",
        audioToSpeak = "我在门口等你。"
    )
)

val bab24Stage4Part2Exercises = listOf(
    Exercise(
        id = "u24_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门",
        targetPinyin = "mén",
        targetTranslation = "pintu",
        correctAnswer = "pintu",
        audioToSpeak = "门",
        pictureOptions = listOf(
            PictureOption("u24_s4_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u24_s4_p2_p1_1", "pintu", "", R.drawable.art_fam_table, true),
            PictureOption("u24_s4_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u24_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u24_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门口",
        targetPinyin = "ménkǒu",
        targetTranslation = "depan pintu / gerbang",
        correctAnswer = "depan pintu / gerbang",
        audioToSpeak = "门口",
        pictureOptions = listOf(
            PictureOption("u24_s4_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u24_s4_p2_p2_1", "depan pintu / gerbang", "", R.drawable.art_fam_table, true),
            PictureOption("u24_s4_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u24_s4_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s4_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u24_s4_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u24_s4_p2_q3_pc1_opt4", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s4_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u24_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s4_p2_q3_pc2_opt2", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s4_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u24_s4_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u24_s4_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u24_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s4_p2_q3_1", "门", "mén", "pintu"),
            MatchPairItem("u24_s4_p2_q3_2", "门口", "ménkǒu", "depan pintu / gerbang"),
            MatchPairItem("u24_s4_p2_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s4_p2_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pintu",
        sentenceWithBlank = "门 (________)",
        targetHanzi = "门",
        targetPinyin = "mén",
        correctAnswer = "men",
        keyboardKeys = listOf("m", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "门"
    ),
    Exercise(
        id = "u24_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "depan pintu / gerbang",
        sentenceWithBlank = "门口 (________)",
        targetHanzi = "门口",
        targetPinyin = "ménkǒu",
        correctAnswer = "menkou",
        keyboardKeys = listOf("m", "e", "n", "k", "o", "u", "a", "i", "b", "d", "g", "h"),
        audioToSpeak = "门口"
    ),
    Exercise(
        id = "u24_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这门 中文 选修课 非常受 学生 欢迎",
        targetPinyin = "Zhèmén Zhōngwén xuǎnxiūkè fēichángshòu xuéshēng huānyíng",
        targetTranslation = "Mata kuliah pilihan bahasa Mandarin ini sangat diminati siswa.",
        options = listOf(
            "Mata kuliah pilihan bahasa Mandarin ini sangat diminati siswa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mata kuliah pilihan bahasa Mandarin ini sangat diminati siswa.",
        audioToSpeak = "这门中文选修课非常受学生欢迎。"
    ),
    Exercise(
        id = "u24_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 五点 我们在 图书馆 门口 集合",
        targetPinyin = "Xiàwǔ wǔdiǎn wǒmenzài túshūguǎn ménkǒu jíhé",
        targetTranslation = "Pukul lima sore kita berkumpul di depan pintu perpustakaan.",
        options = listOf(
            "Pukul lima sore kita berkumpul di depan pintu perpustakaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pukul lima sore kita berkumpul di depan pintu perpustakaan.",
        audioToSpeak = "下午五点我们在图书馆门口集合。"
    ),
    Exercise(
        id = "u24_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这门 中文 选修课 非常受 学生 欢迎",
        targetPinyin = "Zhèmén Zhōngwén xuǎnxiūkè fēichángshòu xuéshēng huānyíng",
        targetTranslation = "Mata kuliah pilihan bahasa Mandarin ini sangat diminati siswa.",
        sentenceWithBlank = "Arti dari 「门」 adalah ________.",
        options = listOf("ruang kelas", "SMA", "kelas", "pintu"),
        correctAnswer = "pintu",
        audioToSpeak = "这门中文选修课非常受学生欢迎。"
    ),
    Exercise(
        id = "u24_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mata kuliah pilihan bahasa Mandarin ini sangat diminati siswa.",
        targetHanzi = "这门 中文 选修课 非常受 学生 欢迎",
        targetPinyin = "Zhèmén Zhōngwén xuǎnxiūkè fēichángshòu xuéshēng huānyíng",
        wordChips = listOf("这门:Zhèmén", "欢迎:huānyíng", "选修课:xuǎnxiūkè", "学生:xuéshēng", "中文:Zhōngwén", "非常受:fēichángshòu"),
        correctAnswer = "这门,中文,选修课,非常受,学生,欢迎",
        illustrationRes = 0,
        audioToSpeak = "这门中文选修课非常受学生欢迎。"
    ),
    Exercise(
        id = "u24_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pukul lima sore kita berkumpul di depan pintu perpustakaan.",
        targetHanzi = "下午 五点 我们在 图书馆 门口 集合",
        targetPinyin = "Xiàwǔ wǔdiǎn wǒmenzài túshūguǎn ménkǒu jíhé",
        wordChips = listOf("我们在:wǒmenzài", "五点:wǔdiǎn", "集合:jíhé", "图书馆:túshūguǎn", "门口:ménkǒu", "下午:Xiàwǔ"),
        correctAnswer = "下午,五点,我们在,图书馆,门口,集合",
        audioToSpeak = "下午五点我们在图书馆门口集合。"
    )
)
