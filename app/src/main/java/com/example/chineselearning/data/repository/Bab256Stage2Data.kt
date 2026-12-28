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
            PictureOption("u256_s2_p1_p1_1", "tingkat dasar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u256_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u256_s2_p1_p2_1", "tingkat tinggi / lanjut", "", R.drawable.art_work_clipboard, true),
            PictureOption("u256_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        options = listOf("tingkat dasar", "gelar akademik", "dosen pembimbing", "melanjutkan studi"),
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
        wordChips = listOf("这本:Zhèběn", "教材:jiàocái", "非常:fēicháng", "适合:shìhé", "初等:chūděng", "水平:shuǐpíng", "的:de", "学习者:xuéxízhě"),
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
        wordChips = listOf("大一:Dàyī", "学生:xuésheng", "每天:měitiān", "都:dōu", "要:yào", "上:shàng", "高等:gāoděng", "数学课:shùxuékè"),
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
            PictureOption("u256_s2_p2_p1_1", "tingkat tinggi / lanjut", "", R.drawable.art_edu_study, true),
            PictureOption("u256_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u256_s2_p2_p2_1", "pengantar / dasar pemula", "", R.drawable.art_tour_travel, true),
            PictureOption("u256_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        options = listOf("tingkat tinggi", "gelar akademik", "dosen pembimbing", "melanjutkan studi"),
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
        wordChips = listOf("学:Xué", "吉他:jítā", "其实:qíshí", "很:hěn", "容易:róngyì", "入门:rùmén", "难在:nánzài", "坚持:jiānchí"),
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
        wordChips = listOf("我:Wǒ", "买了:mǎile", "一本:yìběn", "摄影:shèyǐng", "入门:rùmén", "指南:zhǐnán", "打算:dǎsuàn", "自学:zìxué"),
        correctAnswer = "我,买了,一本,摄影,入门,指南,打算,自学",
        audioToSpeak = "我买了一本摄影入门指南打算自学。"
    )
)
