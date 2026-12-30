package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 256 - Stage 4: Membangun, Populer & Posisi Kerja
 * Kosakata: 打造 (dǎzào), 热门 (rèmén), 职位 (zhíwèi)
 */

val bab256Stage4Part1Exercises = listOf(
    Exercise(
        id = "u256_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "团队齐心协力打造出了一款爆款应用",
        targetPinyin = "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng",
        targetTranslation = "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.",
        dialogueSpeakerText = "人工智能是近年最热门的大学专业",
        dialogueSpeakerPinyin = "Réngōngzhìnéng shì jìnnián zuì rèmén de dàxué zhuānyè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("出了:chūle", "一款:yìkuǎn", "爆款:bàokuǎn", "应用:yìngyòng", "团队:Tuánduì", "打造:dǎzào", "齐心协力:qíxīnxiélì"),
        correctAnswer = "团队,齐心协力,打造,出了,一款,爆款,应用",
        audioToSpeak = "团队齐心协力打造出了一款爆款应用。"
    ),
    Exercise(
        id = "u256_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人工智能是近年最热门的大学专业",
        targetPinyin = "Réngōngzhìnéng shì jìnnián zuì rèmén de dàxué zhuānyè",
        targetTranslation = "Kecerdasan buatan adalah jurusan kuliah paling populer belakangan ini.",
        dialogueSpeakerText = "团队齐心协力打造出了一款爆款应用",
        dialogueSpeakerPinyin = "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "热门:rèmén", "近年:jìnnián", "的:de", "大学:dàxué", "专业:zhuānyè", "最:zuì", "人工智能:Réngōngzhìnéng"),
        correctAnswer = "人工智能,是,近年,最,热门,的,大学,专业",
        audioToSpeak = "人工智能是近年最热门的大学专业。"
    ),
    Exercise(
        id = "u256_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "团队齐心协力打造出了一款爆款应用",
        targetPinyin = "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng",
        targetTranslation = "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.",
        sentenceWithBlank = "____ 齐心协力 打造 出了 一款 爆款 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("团队:Tuánduì", "应用:yìngyòng", "出了:chūle", "一款:yìkuǎn"),
        correctAnswer = "团队,应用",
        audioToSpeak = "团队齐心协力打造出了一款爆款应用。"
    ),
    Exercise(
        id = "u256_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人工智能是近年最热门的大学专业",
        targetPinyin = "Réngōngzhìnéng shì jìnnián zuì rèmén de dàxué zhuānyè",
        targetTranslation = "Kecerdasan buatan adalah jurusan kuliah paling populer belakangan ini.",
        sentenceWithBlank = "____ 是 近年 最 热门 的 大学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人工智能:Réngōngzhìnéng", "专业:zhuānyè", "是:shì", "热门:rèmén"),
        correctAnswer = "人工智能,专业",
        audioToSpeak = "人工智能是近年最热门的大学专业。"
    ),
    Exercise(
        id = "u256_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打造",
        targetPinyin = "dǎzào",
        targetTranslation = "membangun / menciptakan",
        correctAnswer = "membangun / menciptakan",
        audioToSpeak = "打造",
        pictureOptions = listOf(
            PictureOption("u256_s4_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u256_s4_p1_p1_1", "membangun / menciptakan", "", R.drawable.art_city_construction, true),
            PictureOption("u256_s4_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u256_s4_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u256_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热门",
        targetPinyin = "rèmén",
        targetTranslation = "populer / ramai diminati",
        correctAnswer = "populer / ramai diminati",
        audioToSpeak = "热门",
        pictureOptions = listOf(
            PictureOption("u256_s4_p1_p2_1", "populer / ramai diminati", "", R.drawable.art_city_plaza, true),
            PictureOption("u256_s4_p1_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u256_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s4_p1_p2_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u256_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s4_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u256_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u256_s4_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u256_s4_p1_q3_pc1_opt3", "gelar akademik", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u256_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s4_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u256_s4_p1_q3_pc2_opt4", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s4_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u256_s4_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u256_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s4_p1_q3_1", "打造", "dǎzào", "membangun / menciptakan"),
            MatchPairItem("u256_s4_p1_q3_2", "热门", "rèmén", "populer / ramai diminati"),
            MatchPairItem("u256_s4_p1_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s4_p1_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun / menciptakan",
        sentenceWithBlank = "打造 (________)",
        targetHanzi = "打造",
        targetPinyin = "dǎzào",
        correctAnswer = "dazao",
        keyboardKeys = listOf("d", "a", "z", "o", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "打造"
    ),
    Exercise(
        id = "u256_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "populer / ramai diminati",
        sentenceWithBlank = "热门 (________)",
        targetHanzi = "热门",
        targetPinyin = "rèmén",
        correctAnswer = "remen",
        keyboardKeys = listOf("r", "e", "m", "n", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "热门"
    ),
    Exercise(
        id = "u256_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "团队 齐心协力 打造 出了 一款 爆款 应用",
        targetPinyin = "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng",
        targetTranslation = "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.",
        options = listOf(
            "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.",
        audioToSpeak = "团队齐心协力打造出了一款爆款应用。"
    ),
    Exercise(
        id = "u256_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人工智能 是 近年 最 热门 的 大学 专业",
        targetPinyin = "Réngōngzhìnéng shì jìnnián zuì rèmén de dàxué zhuānyè",
        targetTranslation = "Kecerdasan buatan adalah jurusan kuliah paling populer belakangan ini.",
        options = listOf(
            "Kecerdasan buatan adalah jurusan kuliah paling populer belakangan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kecerdasan buatan adalah jurusan kuliah paling populer belakangan ini.",
        audioToSpeak = "人工智能是近年最热门的大学专业。"
    ),
    Exercise(
        id = "u256_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "团队 齐心协力 打造 出了 一款 爆款 应用",
        targetPinyin = "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng",
        targetTranslation = "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.",
        sentenceWithBlank = "Tim bekerja kompak ________ sebuah aplikasi yang sangat populer.",
        options = listOf("gelar akademik", "membangun", "melanjutkan studi", "dosen pembimbing"),
        correctAnswer = "membangun",
        audioToSpeak = "团队齐心协力打造出了一款爆款应用。"
    ),
    Exercise(
        id = "u256_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.",
        targetHanzi = "团队 齐心协力 打造 出了 一款 爆款 应用",
        targetPinyin = "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng",
        wordChips = listOf("出了:chūle", "一款:yìkuǎn", "爆款:bàokuǎn", "应用:yìngyòng", "团队:Tuánduì", "打造:dǎzào", "齐心协力:qíxīnxiélì"),
        correctAnswer = "团队,齐心协力,打造,出了,一款,爆款,应用",
        illustrationRes = 0,
        audioToSpeak = "团队齐心协力打造出了一款爆款应用。"
    ),
    Exercise(
        id = "u256_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kecerdasan buatan adalah jurusan kuliah paling populer belakangan ini.",
        targetHanzi = "人工智能 是 近年 最 热门 的 大学 专业",
        targetPinyin = "Réngōngzhìnéng shì jìnnián zuì rèmén de dàxué zhuānyè",
        wordChips = listOf("是:shì", "热门:rèmén", "近年:jìnnián", "的:de", "大学:dàxué", "专业:zhuānyè", "最:zuì", "人工智能:Réngōngzhìnéng"),
        correctAnswer = "人工智能,是,近年,最,热门,的,大学,专业",
        audioToSpeak = "人工智能是近年最热门的大学专业。"
    )
)

val bab256Stage4Part2Exercises = listOf(
    Exercise(
        id = "u256_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热门",
        targetPinyin = "rèmén",
        targetTranslation = "populer / ramai diminati",
        correctAnswer = "populer / ramai diminati",
        audioToSpeak = "热门",
        pictureOptions = listOf(
            PictureOption("u256_s4_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u256_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s4_p2_p1_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u256_s4_p2_p1_1", "populer / ramai diminati", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u256_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职位",
        targetPinyin = "zhíwèi",
        targetTranslation = "jabatan / lowongan posisi",
        correctAnswer = "jabatan / lowongan posisi",
        audioToSpeak = "职位",
        pictureOptions = listOf(
            PictureOption("u256_s4_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u256_s4_p2_p2_1", "jabatan / lowongan posisi", "", R.drawable.art_work_office, true),
            PictureOption("u256_s4_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u256_s4_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u256_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s4_p2_q3_pc1_opt3", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s4_p2_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u256_s4_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u256_s4_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u256_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s4_p2_q3_pc2_opt1", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s4_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u256_s4_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u256_s4_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u256_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s4_p2_q3_1", "热门", "rèmén", "populer / ramai diminati"),
            MatchPairItem("u256_s4_p2_q3_2", "职位", "zhíwèi", "jabatan / lowongan posisi"),
            MatchPairItem("u256_s4_p2_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s4_p2_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "populer / ramai diminati",
        sentenceWithBlank = "热门 (________)",
        targetHanzi = "热门",
        targetPinyin = "rèmén",
        correctAnswer = "remen",
        keyboardKeys = listOf("r", "e", "m", "n", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "热门"
    ),
    Exercise(
        id = "u256_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jabatan / lowongan posisi",
        sentenceWithBlank = "职位 (________)",
        targetHanzi = "职位",
        targetPinyin = "zhíwèi",
        correctAnswer = "zhiwei",
        keyboardKeys = listOf("z", "h", "i", "w", "e", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "职位"
    ),
    Exercise(
        id = "u256_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他在 招聘 网站 申请 了 产品 经理 职位",
        targetPinyin = "Tāzài zhāopìn wǎngzhàn shēnqǐng le chǎnpǐn jīnglǐ zhíwèi",
        targetTranslation = "Dia melamar posisi manajer produk di situs lowongan kerja.",
        options = listOf(
            "Dia melamar posisi manajer produk di situs lowongan kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia melamar posisi manajer produk di situs lowongan kerja.",
        audioToSpeak = "他在招聘网站申请了产品经理职位。"
    ),
    Exercise(
        id = "u256_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "节假日 热门 景区 的 门票 要 提前 预订",
        targetPinyin = "Jiéjiàrì rèmén jǐngqū de ménpiào yào tíqián yùdìng",
        targetTranslation = "Tiket tempat wisata populer saat hari libur harus dipesan lebih awal.",
        options = listOf(
            "Tiket tempat wisata populer saat hari libur harus dipesan lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tiket tempat wisata populer saat hari libur harus dipesan lebih awal.",
        audioToSpeak = "节假日热门景区的门票要提前预订。"
    ),
    Exercise(
        id = "u256_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他在 招聘 网站 申请 了 产品 经理 职位",
        targetPinyin = "Tāzài zhāopìn wǎngzhàn shēnqǐng le chǎnpǐn jīnglǐ zhíwèi",
        targetTranslation = "Dia melamar posisi manajer produk di situs lowongan kerja.",
        sentenceWithBlank = "Arti dari 「热门」 adalah ________.",
        options = listOf("gelar akademik", "populer", "dosen pembimbing", "melanjutkan studi"),
        correctAnswer = "populer",
        audioToSpeak = "他在招聘网站申请了产品经理职位。"
    ),
    Exercise(
        id = "u256_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia melamar posisi manajer produk di situs lowongan kerja.",
        targetHanzi = "他在 招聘 网站 申请 了 产品 经理 职位",
        targetPinyin = "Tāzài zhāopìn wǎngzhàn shēnqǐng le chǎnpǐn jīnglǐ zhíwèi",
        wordChips = listOf("招聘:zhāopìn", "产品:chǎnpǐn", "职位:zhíwèi", "他在:Tāzài", "经理:jīnglǐ", "网站:wǎngzhàn", "了:le", "申请:shēnqǐng"),
        correctAnswer = "他在,招聘,网站,申请,了,产品,经理,职位",
        illustrationRes = 0,
        audioToSpeak = "他在招聘网站申请了产品经理职位。"
    ),
    Exercise(
        id = "u256_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tiket tempat wisata populer saat hari libur harus dipesan lebih awal.",
        targetHanzi = "节假日 热门 景区 的 门票 要 提前 预订",
        targetPinyin = "Jiéjiàrì rèmén jǐngqū de ménpiào yào tíqián yùdìng",
        wordChips = listOf("的:de", "热门:rèmén", "提前:tíqián", "要:yào", "门票:ménpiào", "节假日:Jiéjiàrì", "预订:yùdìng", "景区:jǐngqū"),
        correctAnswer = "节假日,热门,景区,的,门票,要,提前,预订",
        audioToSpeak = "节假日热门景区的门票要提前预订。"
    )
)
