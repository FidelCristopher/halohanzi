package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 3: Orang Dewasa, Lansia & Pria
 * Kosakata: 大人 (dàren), 老人 (lǎorén), 男人 (nánrén)
 */

val bab31Stage3Part1Exercises = listOf(
    Exercise(
        id = "u31_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大人",
        targetPinyin = "dàren",
        targetTranslation = "orang dewasa",
        correctAnswer = "orang dewasa",
        audioToSpeak = "大人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p1_p1_1", "orang dewasa", "", R.drawable.art_person_single, true),
            PictureOption("u31_s3_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u31_s3_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u31_s3_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u31_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老人",
        targetPinyin = "lǎorén",
        targetTranslation = "orang lanjut usia",
        correctAnswer = "orang lanjut usia",
        audioToSpeak = "老人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p1_p2_1", "orang lanjut usia", "", R.drawable.art_person_single, true),
            PictureOption("u31_s3_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u31_s3_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u31_s3_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u31_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p1_q3_pc1_opt1", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s3_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u31_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u31_s3_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u31_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s3_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u31_s3_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u31_s3_p1_q3_pc2_opt3", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s3_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u31_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p1_q3_1", "大人", "dàren", "orang dewasa"),
            MatchPairItem("u31_s3_p1_q3_2", "老人", "lǎorén", "orang lanjut usia"),
            MatchPairItem("u31_s3_p1_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s3_p1_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang dewasa",
        sentenceWithBlank = "大人 (________)",
        targetHanzi = "大人",
        targetPinyin = "dàren",
        correctAnswer = "daren",
        keyboardKeys = listOf("d", "a", "r", "e", "n", "i", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "大人"
    ),
    Exercise(
        id = "u31_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang lanjut usia",
        sentenceWithBlank = "老人 (________)",
        targetHanzi = "老人",
        targetPinyin = "lǎorén",
        correctAnswer = "laoren",
        keyboardKeys = listOf("l", "a", "o", "r", "e", "n", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "老人"
    ),
    Exercise(
        id = "u31_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐车 要 照顾 老人",
        targetPinyin = "Zuòchē yào zhàogù lǎorén",
        targetTranslation = "Saat naik kendaraan harus mendahulukan lansia.",
        options = listOf(
            "Saat naik kendaraan harus mendahulukan lansia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat naik kendaraan harus mendahulukan lansia.",
        audioToSpeak = "坐车要照顾老人。"
    ),
    Exercise(
        id = "u31_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大人 孩子 都 喜欢",
        targetPinyin = "Dàren háizi dōu xǐhuan",
        targetTranslation = "Orang dewasa maupun anak-anak semua suka.",
        options = listOf(
            "Orang dewasa maupun anak-anak semua suka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Orang dewasa maupun anak-anak semua suka.",
        audioToSpeak = "大人孩子都喜欢。"
    ),
    Exercise(
        id = "u31_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坐车 要 照顾 老人",
        targetPinyin = "Zuòchē yào zhàogù lǎorén",
        targetTranslation = "Saat naik kendaraan harus mendahulukan lansia.",
        sentenceWithBlank = "Saat naik kendaraan harus mendahulukan lansia. (arti 大人 = ________)",
        options = listOf("menikah", "suami istri", "pasangan hidup", "orang dewasa"),
        correctAnswer = "orang dewasa",
        audioToSpeak = "坐车要照顾老人。"
    ),
    Exercise(
        id = "u31_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat naik kendaraan harus mendahulukan lansia.",
        targetHanzi = "坐车 要 照顾 老人",
        targetPinyin = "Zuòchē yào zhàogù lǎorén",
        wordChips = listOf("老人:lǎorén", "要:yào", "坐车:Zuòchē", "照顾:zhàogù"),
        correctAnswer = "坐车,要,照顾,老人",
        illustrationRes = 0,
        audioToSpeak = "坐车要照顾老人。"
    ),
    Exercise(
        id = "u31_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Orang dewasa maupun anak-anak semua suka.",
        targetHanzi = "大人 孩子 都 喜欢",
        targetPinyin = "Dàren háizi dōu xǐhuan",
        wordChips = listOf("孩子:háizi", "喜欢:xǐhuan", "都:dōu", "大人:Dàren"),
        correctAnswer = "大人,孩子,都,喜欢",
        audioToSpeak = "大人孩子都喜欢。"
    )
)

val bab31Stage3Part2Exercises = listOf(
    Exercise(
        id = "u31_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老人",
        targetPinyin = "lǎorén",
        targetTranslation = "orang lanjut usia",
        correctAnswer = "orang lanjut usia",
        audioToSpeak = "老人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p2_p1_1", "orang lanjut usia", "", R.drawable.art_person_single, true),
            PictureOption("u31_s3_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u31_s3_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u31_s3_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u31_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男人",
        targetPinyin = "nánrén",
        targetTranslation = "pria",
        correctAnswer = "pria",
        audioToSpeak = "男人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p2_p2_1", "pria", "", R.drawable.art_work_gentleman, true),
            PictureOption("u31_s3_p2_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u31_s3_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u31_s3_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u31_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u31_s3_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u31_s3_p2_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u31_s3_p2_q3_pc1_opt4", "pasangan hidup", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u31_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s3_p2_q3_pc2_opt1", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s3_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u31_s3_p2_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u31_s3_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u31_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p2_q3_1", "老人", "lǎorén", "orang lanjut usia"),
            MatchPairItem("u31_s3_p2_q3_2", "男人", "nánrén", "pria"),
            MatchPairItem("u31_s3_p2_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s3_p2_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang lanjut usia",
        sentenceWithBlank = "老人 (________)",
        targetHanzi = "老人",
        targetPinyin = "lǎorén",
        correctAnswer = "laoren",
        keyboardKeys = listOf("l", "a", "o", "r", "e", "n", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "老人"
    ),
    Exercise(
        id = "u31_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pria",
        sentenceWithBlank = "男人 (________)",
        targetHanzi = "男人",
        targetPinyin = "nánrén",
        correctAnswer = "nanren",
        keyboardKeys = listOf("n", "a", "r", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "男人"
    ),
    Exercise(
        id = "u31_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公交车 上看到 老人 请 主动 让座",
        targetPinyin = "Gōngjiāochē shàngkàndào lǎorén qǐng zhǔdòng ràngzuò",
        targetTranslation = "Di dalam bus jika melihat lansia harap sukarela memberi kursi.",
        options = listOf(
            "Di dalam bus jika melihat lansia harap sukarela memberi kursi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam bus jika melihat lansia harap sukarela memberi kursi.",
        audioToSpeak = "公交车上看到老人请主动让座。"
    ),
    Exercise(
        id = "u31_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那位 热心的 男人帮 邻居 修好了 自行车",
        targetPinyin = "Nàwèi rèxīnde nánrénbāng línjū xiūhǎole zìxíngchē",
        targetTranslation = "Pria ramah itu membantu tetangga memperbaiki sepedanya.",
        options = listOf(
            "Pria ramah itu membantu tetangga memperbaiki sepedanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pria ramah itu membantu tetangga memperbaiki sepedanya.",
        audioToSpeak = "那位热心的男人帮邻居修好了自行车。"
    ),
    Exercise(
        id = "u31_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公交车 上看到 老人 请 主动 让座",
        targetPinyin = "Gōngjiāochē shàngkàndào lǎorén qǐng zhǔdòng ràngzuò",
        targetTranslation = "Di dalam bus jika melihat lansia harap sukarela memberi kursi.",
        sentenceWithBlank = "Di dalam bus jika melihat lansia harap sukarela memberi kursi. (arti 老人 = ________)",
        options = listOf("orang lanjut usia", "menikah", "pasangan hidup", "suami istri"),
        correctAnswer = "orang lanjut usia",
        audioToSpeak = "公交车上看到老人请主动让座。"
    ),
    Exercise(
        id = "u31_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam bus jika melihat lansia harap sukarela memberi kursi.",
        targetHanzi = "公交车 上看到 老人 请 主动 让座",
        targetPinyin = "Gōngjiāochē shàngkàndào lǎorén qǐng zhǔdòng ràngzuò",
        wordChips = listOf("上看到:shàngkàndào", "让座:ràngzuò", "请:qǐng", "公交车:Gōngjiāochē", "老人:lǎorén", "主动:zhǔdòng"),
        correctAnswer = "公交车,上看到,老人,请,主动,让座",
        illustrationRes = 0,
        audioToSpeak = "公交车上看到老人请主动让座。"
    ),
    Exercise(
        id = "u31_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pria ramah itu membantu tetangga memperbaiki sepedanya.",
        targetHanzi = "那位 热心的 男人帮 邻居 修好了 自行车",
        targetPinyin = "Nàwèi rèxīnde nánrénbāng línjū xiūhǎole zìxíngchē",
        wordChips = listOf("那位:Nàwèi", "修好了:xiūhǎole", "自行车:zìxíngchē", "男人帮:nánrénbāng", "热心的:rèxīnde", "邻居:línjū"),
        correctAnswer = "那位,热心的,男人帮,邻居,修好了,自行车",
        audioToSpeak = "那位热心的男人帮邻居修好了自行车。"
    )
)
