package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab52Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (干 -> mengerjakan / bekerja)
    Exercise(
        id = "u52_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干",
        targetPinyin = "gàn",
        targetTranslation = "mengerjakan",
        correctAnswer = "mengerjakan",
        audioToSpeak = "干",
        pictureOptions = listOf(
            PictureOption("u52_s3_p1_opt1", "mengerjakan", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s3_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Semua gotong royong giat bekerja.)
    Exercise(
        id = "u52_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua bersemangat giat bekerja, selesaikan lebih awal.",
        targetHanzi = "大家 齐心协力 加油 干 ， 提前 完成 。",
        targetPinyin = "Dàjiā qíxīnxiélì jiāyóu gàn , tíqián wánchéng .",
        wordChips = listOf("大家:Dàjiā", "齐心协力:qíxīnxiélì", "加油:jiāyóu", "干:gàn", "，:,", "提前:tíqián", "完成:wánchéng", "。:."),
        correctAnswer = "大家,齐心协力,加油,干,，,提前,完成,。",
        audioToSpeak = "大家撸起袖子齐心协力加油干，争取提前完成工程。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bekerja & Memakai)
    Exercise(
        id = "u52_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p1_m1", "干", "gàn", "bekerja / bergiat"),
            MatchPairItem("u52_s3_p1_m2", "用", "yòng", "memakai / gunakan"),
            MatchPairItem("u52_s3_p1_m3", "手机", "shǒujī", "telepon genggam"),
            MatchPairItem("u52_s3_p1_m4", "工程", "gōngchéng", "proyek kerja")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mengerjakan -> gàn)
    Exercise(
        id = "u52_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengerjakan / bergiat",
        sentenceWithBlank = "干 (________)",
        targetHanzi = "干",
        targetPinyin = "gàn",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "干"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak muda terbiasa pakai ponsel atur agenda.",
        targetHanzi = "年轻人 习惯 用 手机 管理 日程 。",
        targetPinyin = "Niánqīngrén xíguàn yòng shǒujī guǎnlǐ rìchéng .",
        wordChips = listOf("年轻人:Niánqīngrén", "习惯:xíguàn", "用:yòng", "手机:shǒujī", "管理:guǎnlǐ", "日程:rìchéng", "。:."),
        correctAnswer = "年轻人,习惯,用,手机,管理,日程,。",
        illustrationRes = 0,
        audioToSpeak = "很多现代年轻人习惯于用手机智能软件管理日程。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 周末 你 打算 去 干 什么 呢 ？",
        targetPinyin = "Zhège zhōumò nǐ dǎsuàn qù gàn shénme ne ?",
        targetTranslation = "Akhir pekan ini kamu mau mengerjakan apa?",
        correctAnswer = "Zhège zhōumò nǐ dǎsuàn qù gàn shénme ne ?\n这个 周末 你 打算 去 干 什么 呢 ？",
        options = listOf(
            "Zhège zhōumò nǐ dǎsuàn qù gàn shénme ne ?\n这个 周末 你 打算 去 干 什么 呢 ？",
            "Jīnrì shǎngwǔ ěr yìyù wǎng bàn héshì ya ?\n今日 晌午 尔 意欲 往 办 何事 呀 ？",
            "Cǐfān jiàqī zhūwèi nǐdìng qù zuò shénme li ?\n此番 假期 诸位 拟定 去 作 甚么 哩 ？"
        ),
        audioToSpeak = "这个周末你打算去干什么呢？"
    ),

    // 7. Soal 7: Pilihan Gambar (用 -> memakai / gunakan)
    Exercise(
        id = "u52_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用",
        targetPinyin = "yòng",
        targetTranslation = "menggunakan",
        correctAnswer = "menggunakan",
        audioToSpeak = "用",
        pictureOptions = listOf(
            PictureOption("u52_s3_p1_opt7_1", "menggunakan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u52_s3_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u52_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menggunakan -> yòng)
    Exercise(
        id = "u52_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggunakan / memakai",
        sentenceWithBlank = "用 (________)",
        targetHanzi = "用",
        targetPinyin = "yòng",
        correctAnswer = "yong",
        keyboardKeys = listOf("y", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "用"
    ),

    // 9. Soal 9: Susun Kalimat (Pakai pola pikir aktif hadapi tantangan.)
    Exercise(
        id = "u52_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pakai pola pikir positif hadapi berbagai ujian tantangan.",
        targetHanzi = "用 积极 心态 面对 各种 困难 考验 。",
        targetPinyin = "Yòng jījí xīntài miànduì gèzhǒng kùnnan kǎoyàn .",
        wordChips = listOf("用:Yòng", "积极:jījí", "心态:xīntài", "面对:miànduì", "各种:gèzhǒng", "困难:kùnnan", "考验:kǎoyàn", "。:."),
        correctAnswer = "用,积极,心态,面对,各种,困难,考验,。",
        audioToSpeak = "用积极心态面对各种困难考验。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bekerja & Memakai)
    Exercise(
        id = "u52_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p1_m10_1", "干", "gàn", "mengerjakan"),
            MatchPairItem("u52_s3_p1_m10_2", "用", "yòng", "memakai"),
            MatchPairItem("u52_s3_p1_m3", "心态", "xīntài", "pola pikir"),
            MatchPairItem("u52_s3_p1_m4", "日程", "rìchéng", "jadwal harian")
        )
    )
)

val bab52Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (帮助 -> membantu / tolong)
    Exercise(
        id = "u52_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帮助",
        targetPinyin = "bāngzhù",
        targetTranslation = "membantu",
        correctAnswer = "membantu",
        audioToSpeak = "帮助",
        pictureOptions = listOf(
            PictureOption("u52_s3_p2_opt1", "membantu", "", R.drawable.art_rel_care, true),
            PictureOption("u52_s3_p2_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Banyak baca buku bagus amat berguna bagi menulis.)
    Exercise(
        id = "u52_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak membaca buku bagus sangat bermanfaat bagi menulis.",
        targetHanzi = "多 读 好书 对 写作 非常 有用 。",
        targetPinyin = "Duō dú hǎoshū duì xiězuò fēicháng yǒuyòng .",
        wordChips = listOf("多:Duō", "读:dú", "好书:hǎoshū", "对:duì", "写作:xiězuò", "非常:fēicháng", "有用:yǒuyòng", "。:."),
        correctAnswer = "多,读,好书,对,写作,非常,有用,。",
        audioToSpeak = "多阅读名著典籍对全面提升个人写作修养非常有用。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berguna & Membantu)
    Exercise(
        id = "u52_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p2_m1", "有用", "yǒuyòng", "berguna / faedah"),
            MatchPairItem("u52_s3_p2_m2", "帮助", "bāngzhù", "membantu"),
            MatchPairItem("u52_s3_p2_m3_1", "写作", "xiězuò", "menulis karya"),
            MatchPairItem("u52_s3_p2_m4", "主动", "zhǔdòng", "inisiatif")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berguna -> yǒuyòng)
    Exercise(
        id = "u52_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berguna / bermanfaat",
        sentenceWithBlank = "有用 (________)",
        targetHanzi = "有用",
        targetPinyin = "yǒuyòng",
        correctAnswer = "youyong",
        keyboardKeys = listOf("y", "o", "u", "n", "g", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "有用"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman jumpa kendala ketua kelas inisiatif bantu.",
        targetHanzi = "同学 遇 难题 班长 主动 帮助 。",
        targetPinyin = "Tóngxué yù nántí bānzhǎng zhǔdòng bāngzhù .",
        wordChips = listOf("同学:Tóngxué", "遇:yù", "难题:nántí", "班长:bānzhǎng", "主动:zhǔdòng", "帮助:bāngzhù", "。:."),
        correctAnswer = "同学,遇,难题,班长,主动,帮助,。",
        illustrationRes = 0,
        audioToSpeak = "每当同学遇到功课难题时，班长总会主动热心提供帮助。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 总结 的 学习 方法 确实 很 有用 。",
        targetPinyin = "Lǎoshī zǒngjié de xuéxí fāngfǎ quèshí hěn yǒuyòng .",
        targetTranslation = "Cara belajar rangkuman guru amat berfaedah.",
        correctAnswer = "Lǎoshī zǒngjié de xuéxí fāngfǎ quèshí hěn yǒuyòng .\n老师 总结 的 学习 方法 确实 很 有用 。",
        options = listOf(
            "Lǎoshī zǒngjié de xuéxí fāngfǎ quèshí hěn yǒuyòng .\n老师 总结 的 学习 方法 确实 很 有用 。",
            "Xuézhě guīnà de zhìxué lùjìng dāngzhēn jí língyàn .\n学者 归纳 的 治学 路径 当真 极 灵验 。",
            "Xiānxián tíliàn de yánxiū ménjìng quèshí shèn shìyí .\n先贤 提炼 的 研修 门径 确实 甚 适宜 。"
        ),
        audioToSpeak = "老师总结的学习方法确实很有用。"
    ),

    // 7. Soal 7: Pilihan Gambar (有用 -> berguna)
    Exercise(
        id = "u52_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有用",
        targetPinyin = "yǒuyòng",
        targetTranslation = "berguna",
        correctAnswer = "berguna",
        audioToSpeak = "有用",
        pictureOptions = listOf(
            PictureOption("u52_s3_p2_opt7_1", "berguna", "", R.drawable.ic_story_book_open, true),
            PictureOption("u52_s3_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u52_s3_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u52_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (membantu -> bāngzhù)
    Exercise(
        id = "u52_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membantu / menolong",
        sentenceWithBlank = "帮助 (________)",
        targetHanzi = "帮助",
        targetPinyin = "bāngzhù",
        correctAnswer = "bangzhu",
        keyboardKeys = listOf("b", "a", "n", "g", "z", "h", "u", "e", "i", "o", "d", "j"),
        audioToSpeak = "帮助"
    ),

    // 9. Soal 9: Susun Kalimat (Terima kasih atas bantuan tulus darimu.)
    Exercise(
        id = "u52_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Amat terima kasih atas bantuan tulus yang kau berikan.",
        targetHanzi = "非常 感谢 你 给 我 的 热情 帮助 。",
        targetPinyin = "Fēicháng gǎnxiè nǐ gěi wǒ de rèqíng bāngzhù .",
        wordChips = listOf("非常:Fēicháng", "感谢:gǎnxiè", "你:nǐ", "给:gěi", "我:wǒ", "的:de", "热情:rèqíng", "帮助:bāngzhù", "。:."),
        correctAnswer = "非常,感谢,你,给,我,的,热情,帮助,。",
        audioToSpeak = "非常感谢你给我的热情帮助。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Berguna & Bantuan)
    Exercise(
        id = "u52_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p2_m10_1", "有用", "yǒuyòng", "bermanfaat"),
            MatchPairItem("u52_s3_p2_m10_2", "帮助", "bāngzhù", "pertolongan"),
            MatchPairItem("u52_s3_p2_m3", "总结", "zǒngjié", "merangkum"),
            MatchPairItem("u52_s3_p2_m4", "感谢", "gǎnxiè", "berterima kasih")
        )
    )
)
