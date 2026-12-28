package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 256 - Stage 2: Dasar, Lanjutan & Pengantar
 * Kosakata: 初等 (chūděng), 高等 (gāoděng), 入门 (rùmén)
 */

val bab256Stage2Part1Exercises = listOf(
    Exercise(
        id = "u256_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初等",
        targetPinyin = "chūděng",
        targetTranslation = "tingkat dasar",
        correctAnswer = "tingkat dasar",
        audioToSpeak = "初等",
        pictureOptions = listOf(
            PictureOption("u256_s2_p1_p1_1", "tingkat dasar", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u256_s2_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u256_s2_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u256_s2_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u256_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高等",
        targetPinyin = "gāoděng",
        targetTranslation = "tingkat tinggi / lanjut",
        correctAnswer = "tingkat tinggi / lanjut",
        audioToSpeak = "高等",
        pictureOptions = listOf(
            PictureOption("u256_s2_p1_p2_1", "tingkat tinggi / lanjut", "", R.drawable.art_gram_future, true),
            PictureOption("u256_s2_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u256_s2_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u256_s2_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u256_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s2_p1_q3_pc1_opt1", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s2_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u256_s2_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u256_s2_p1_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u256_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s2_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u256_s2_p1_q3_pc2_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u256_s2_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u256_s2_p1_q3_pc2_opt4", "dosen pembimbing", "", R.drawable.art_person_guru, true)
        )
    ),
    Exercise(
        id = "u256_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s2_p1_q3_1", "初等", "chūděng", "tingkat dasar"),
            MatchPairItem("u256_s2_p1_q3_2", "高等", "gāoděng", "tingkat tinggi / lanjut"),
            MatchPairItem("u256_s2_p1_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s2_p1_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat dasar",
        sentenceWithBlank = "初等 (________)",
        targetHanzi = "初等",
        targetPinyin = "chūděng",
        correctAnswer = "chudeng",
        keyboardKeys = listOf("c", "h", "u", "d", "e", "n", "g", "a", "i", "o", "b", "j"),
        audioToSpeak = "初等"
    ),
    Exercise(
        id = "u256_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat tinggi / lanjut",
        sentenceWithBlank = "高等 (________)",
        targetHanzi = "高等",
        targetPinyin = "gāoděng",
        correctAnswer = "gaodeng",
        keyboardKeys = listOf("g", "a", "o", "d", "e", "n", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "高等"
    ),
    Exercise(
        id = "u256_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 教材 非常 适合 初等 水平 的 学习者",
        targetPinyin = "Zhèběn jiàocái fēicháng shìhé chūděng shuǐpíng de xuéxízhě",
        targetTranslation = "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar.",
        options = listOf(
            "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar.",
        audioToSpeak = "这本教材非常适合初等水平的学习者。"
    ),
    Exercise(
        id = "u256_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大一 学生 每天 都 要 上 高等 数学课",
        targetPinyin = "Dàyī xuésheng měitiān dōu yào shàng gāoděng shùxuékè",
        targetTranslation = "Mahasiswa tahun pertama harus mengikuti kelas matematika tingkat lanjut.",
        options = listOf(
            "Mahasiswa tahun pertama harus mengikuti kelas matematika tingkat lanjut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mahasiswa tahun pertama harus mengikuti kelas matematika tingkat lanjut.",
        audioToSpeak = "大一学生每天都要上高等数学课。"
    ),
    Exercise(
        id = "u256_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这本 教材 非常 适合 初等 水平 的 学习者",
        targetPinyin = "Zhèběn jiàocái fēicháng shìhé chūděng shuǐpíng de xuéxízhě",
        targetTranslation = "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar.",
        sentenceWithBlank = "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar. (arti 初等 = ________)",
        options = listOf("tingkat dasar", "dosen pembimbing", "melanjutkan studi", "gelar akademik"),
        correctAnswer = "tingkat dasar",
        audioToSpeak = "这本教材非常适合初等水平的学习者。"
    ),
    Exercise(
        id = "u256_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar.",
        targetHanzi = "这本 教材 非常 适合 初等 水平 的 学习者",
        targetPinyin = "Zhèběn jiàocái fēicháng shìhé chūděng shuǐpíng de xuéxízhě",
        wordChips = listOf("这本:Zhèběn", "学习者:xuéxízhě", "水平:shuǐpíng", "初等:chūděng", "教材:jiàocái", "的:de", "适合:shìhé", "非常:fēicháng"),
        correctAnswer = "这本,教材,非常,适合,初等,水平,的,学习者",
        illustrationRes = 0,
        audioToSpeak = "这本教材非常适合初等水平的学习者。"
    ),
    Exercise(
        id = "u256_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mahasiswa tahun pertama harus mengikuti kelas matematika tingkat lanjut.",
        targetHanzi = "大一 学生 每天 都 要 上 高等 数学课",
        targetPinyin = "Dàyī xuésheng měitiān dōu yào shàng gāoděng shùxuékè",
        wordChips = listOf("大一:Dàyī", "都:dōu", "要:yào", "上:shàng", "学生:xuésheng", "每天:měitiān", "高等:gāoděng", "数学课:shùxuékè"),
        correctAnswer = "大一,学生,每天,都,要,上,高等,数学课",
        audioToSpeak = "大一学生每天都要上高等数学课。"
    )
)

val bab256Stage2Part2Exercises = listOf(
    Exercise(
        id = "u256_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高等",
        targetPinyin = "gāoděng",
        targetTranslation = "tingkat tinggi / lanjut",
        correctAnswer = "tingkat tinggi / lanjut",
        audioToSpeak = "高等",
        pictureOptions = listOf(
            PictureOption("u256_s2_p2_p1_1", "tingkat tinggi / lanjut", "", R.drawable.art_gram_future, true),
            PictureOption("u256_s2_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u256_s2_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u256_s2_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u256_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入门",
        targetPinyin = "rùmén",
        targetTranslation = "pengantar / dasar pemula",
        correctAnswer = "pengantar / dasar pemula",
        audioToSpeak = "入门",
        pictureOptions = listOf(
            PictureOption("u256_s2_p2_p2_1", "pengantar / dasar pemula", "", R.drawable.art_pos_down, true),
            PictureOption("u256_s2_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u256_s2_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u256_s2_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u256_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s2_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u256_s2_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u256_s2_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u256_s2_p2_q3_pc1_opt4", "gelar akademik", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u256_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s2_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u256_s2_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u256_s2_p2_q3_pc2_opt3", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s2_p2_q3_pc2_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u256_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s2_p2_q3_1", "高等", "gāoděng", "tingkat tinggi / lanjut"),
            MatchPairItem("u256_s2_p2_q3_2", "入门", "rùmén", "pengantar / dasar pemula"),
            MatchPairItem("u256_s2_p2_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s2_p2_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat tinggi / lanjut",
        sentenceWithBlank = "高等 (________)",
        targetHanzi = "高等",
        targetPinyin = "gāoděng",
        correctAnswer = "gaodeng",
        keyboardKeys = listOf("g", "a", "o", "d", "e", "n", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "高等"
    ),
    Exercise(
        id = "u256_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengantar / dasar pemula",
        sentenceWithBlank = "入门 (________)",
        targetHanzi = "入门",
        targetPinyin = "rùmén",
        correctAnswer = "rumen",
        keyboardKeys = listOf("r", "u", "m", "e", "n", "a", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "入门"
    ),
    Exercise(
        id = "u256_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学 吉他 其实 很 容易 入门 难在 坚持",
        targetPinyin = "Xué jítā qíshí hěn róngyì rùmén nánzài jiānchí",
        targetTranslation = "Belajar gitar sebenarnya mudah di tahap pemula, sulitnya di konsistensi.",
        options = listOf(
            "Belajar gitar sebenarnya mudah di tahap pemula, sulitnya di konsistensi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belajar gitar sebenarnya mudah di tahap pemula, sulitnya di konsistensi.",
        audioToSpeak = "学吉他其实很容易入门难在坚持。"
    ),
    Exercise(
        id = "u256_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买了 一本 摄影 入门 指南 打算 自学",
        targetPinyin = "Wǒ mǎile yìběn shèyǐng rùmén zhǐnán dǎsuàn zìxué",
        targetTranslation = "Saya membeli buku pengantar fotografi untuk belajar mandiri.",
        options = listOf(
            "Saya membeli buku pengantar fotografi untuk belajar mandiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli buku pengantar fotografi untuk belajar mandiri.",
        audioToSpeak = "我买了一本摄影入门指南打算自学。"
    ),
    Exercise(
        id = "u256_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学 吉他 其实 很 容易 入门 难在 坚持",
        targetPinyin = "Xué jítā qíshí hěn róngyì rùmén nánzài jiānchí",
        targetTranslation = "Belajar gitar sebenarnya mudah di tahap pemula, sulitnya di konsistensi.",
        sentenceWithBlank = "Belajar gitar sebenarnya mudah di tahap pemula, sulitnya di konsistensi. (arti 高等 = ________)",
        options = listOf("melanjutkan studi", "gelar akademik", "tingkat tinggi", "dosen pembimbing"),
        correctAnswer = "tingkat tinggi",
        audioToSpeak = "学吉他其实很容易入门难在坚持。"
    ),
    Exercise(
        id = "u256_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar gitar sebenarnya mudah di tahap pemula, sulitnya di konsistensi.",
        targetHanzi = "学 吉他 其实 很 容易 入门 难在 坚持",
        targetPinyin = "Xué jítā qíshí hěn róngyì rùmén nánzài jiānchí",
        wordChips = listOf("入门:rùmén", "坚持:jiānchí", "其实:qíshí", "容易:róngyì", "学:Xué", "很:hěn", "难在:nánzài", "吉他:jítā"),
        correctAnswer = "学,吉他,其实,很,容易,入门,难在,坚持",
        illustrationRes = 0,
        audioToSpeak = "学吉他其实很容易入门难在坚持。"
    ),
    Exercise(
        id = "u256_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya membeli buku pengantar fotografi untuk belajar mandiri.",
        targetHanzi = "我 买了 一本 摄影 入门 指南 打算 自学",
        targetPinyin = "Wǒ mǎile yìběn shèyǐng rùmén zhǐnán dǎsuàn zìxué",
        wordChips = listOf("打算:dǎsuàn", "指南:zhǐnán", "自学:zìxué", "一本:yìběn", "摄影:shèyǐng", "我:Wǒ", "买了:mǎile", "入门:rùmén"),
        correctAnswer = "我,买了,一本,摄影,入门,指南,打算,自学",
        audioToSpeak = "我买了一本摄影入门指南打算自学。"
    )
)
