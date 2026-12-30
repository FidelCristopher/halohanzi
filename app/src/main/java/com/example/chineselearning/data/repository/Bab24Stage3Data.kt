package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 3: Buku Catatan, Pena & Tas Sekolah
 * Kosakata: 本子 (běnzi), 笔 (bǐ), 书包 (shūbāo)
 */

val bab24Stage3Part1Exercises = listOf(
    Exercise(
        id = "u24_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请拿出你的本子",
        targetPinyin = "Qǐng ná chū nǐde běnzi",
        targetTranslation = "Silakan keluarkan buku catatanmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("拿:ná", "本子:běnzi", "出:chū", "你的:nǐde", "请:Qǐng"),
        correctAnswer = "请,拿,出,你的,本子",
        audioToSpeak = "请拿出你的本子。"
    ),
    Exercise(
        id = "u24_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我书包里有笔",
        targetPinyin = "Wǒ shūbāo lǐ yǒu bǐ",
        targetTranslation = "Di dalam tas sekolah saya ada pena.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "里:lǐ", "笔:bǐ", "书包:shūbāo", "有:yǒu"),
        correctAnswer = "我,书包,里,有,笔",
        audioToSpeak = "我书包里有笔。"
    ),
    Exercise(
        id = "u24_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请拿出你的本子",
        targetPinyin = "Qǐng ná chū nǐde běnzi",
        targetTranslation = "Silakan keluarkan buku catatanmu.",
        sentenceWithBlank = "____ 拿 出 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "本子:běnzi", "拿:ná", "出:chū"),
        correctAnswer = "请,本子",
        audioToSpeak = "请拿出你的本子。"
    ),
    Exercise(
        id = "u24_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我书包里有笔",
        targetPinyin = "Wǒ shūbāo lǐ yǒu bǐ",
        targetTranslation = "Di dalam tas sekolah saya ada pena.",
        sentenceWithBlank = "____ 书包 里 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "笔:bǐ", "里:lǐ", "书包:shūbāo"),
        correctAnswer = "我,笔",
        audioToSpeak = "我书包里有笔。"
    ),
    Exercise(
        id = "u24_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本子",
        targetPinyin = "běnzi",
        targetTranslation = "buku tulis / buku catatan",
        correctAnswer = "buku tulis / buku catatan",
        audioToSpeak = "本子",
        pictureOptions = listOf(
            PictureOption("u24_s3_p1_p1_1", "buku tulis / buku catatan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u24_s3_p1_p1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u24_s3_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u24_s3_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u24_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔",
        targetPinyin = "bǐ",
        targetTranslation = "pena / bolpoin",
        correctAnswer = "pena / bolpoin",
        audioToSpeak = "笔",
        pictureOptions = listOf(
            PictureOption("u24_s3_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u24_s3_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u24_s3_p1_p2_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u24_s3_p1_p2_1", "pena / bolpoin", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u24_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s3_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u24_s3_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u24_s3_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u24_s3_p1_q3_pc1_opt4", "SMA", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u24_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s3_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u24_s3_p1_q3_pc2_opt1", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s3_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u24_s3_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u24_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s3_p1_q3_1", "本子", "běnzi", "buku tulis / buku catatan"),
            MatchPairItem("u24_s3_p1_q3_2", "笔", "bǐ", "pena / bolpoin"),
            MatchPairItem("u24_s3_p1_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s3_p1_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku tulis / buku catatan",
        sentenceWithBlank = "本子 (________)",
        targetHanzi = "本子",
        targetPinyin = "běnzi",
        correctAnswer = "benzi",
        keyboardKeys = listOf("b", "e", "n", "z", "i", "a", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "本子"
    ),
    Exercise(
        id = "u24_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pena / bolpoin",
        sentenceWithBlank = "笔 (________)",
        targetHanzi = "笔",
        targetPinyin = "bǐ",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "笔"
    ),
    Exercise(
        id = "u24_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 拿 出 你的 本子",
        targetPinyin = "Qǐng ná chū nǐde běnzi",
        targetTranslation = "Silakan keluarkan buku catatanmu.",
        options = listOf(
            "Silakan keluarkan buku catatanmu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan keluarkan buku catatanmu.",
        audioToSpeak = "请拿出你的本子。"
    ),
    Exercise(
        id = "u24_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 书包 里 有 笔",
        targetPinyin = "Wǒ shūbāo lǐ yǒu bǐ",
        targetTranslation = "Di dalam tas sekolah saya ada pena.",
        options = listOf(
            "Di dalam tas sekolah saya ada pena.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam tas sekolah saya ada pena.",
        audioToSpeak = "我书包里有笔。"
    ),
    Exercise(
        id = "u24_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 拿 出 你的 本子",
        targetPinyin = "Qǐng ná chū nǐde běnzi",
        targetTranslation = "Silakan keluarkan buku catatanmu.",
        sentenceWithBlank = "Arti dari 「本子」 adalah ________.",
        options = listOf("buku tulis", "ruang kelas", "SMA", "kelas"),
        correctAnswer = "buku tulis",
        audioToSpeak = "请拿出你的本子。"
    ),
    Exercise(
        id = "u24_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan keluarkan buku catatanmu.",
        targetHanzi = "请 拿 出 你的 本子",
        targetPinyin = "Qǐng ná chū nǐde běnzi",
        wordChips = listOf("拿:ná", "本子:běnzi", "出:chū", "你的:nǐde", "请:Qǐng"),
        correctAnswer = "请,拿,出,你的,本子",
        illustrationRes = 0,
        audioToSpeak = "请拿出你的本子。"
    ),
    Exercise(
        id = "u24_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dalam tas sekolah saya ada pena.",
        targetHanzi = "我 书包 里 有 笔",
        targetPinyin = "Wǒ shūbāo lǐ yǒu bǐ",
        wordChips = listOf("我:Wǒ", "里:lǐ", "笔:bǐ", "书包:shūbāo", "有:yǒu"),
        correctAnswer = "我,书包,里,有,笔",
        audioToSpeak = "我书包里有笔。"
    )
)

val bab24Stage3Part2Exercises = listOf(
    Exercise(
        id = "u24_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔",
        targetPinyin = "bǐ",
        targetTranslation = "pena / bolpoin",
        correctAnswer = "pena / bolpoin",
        audioToSpeak = "笔",
        pictureOptions = listOf(
            PictureOption("u24_s3_p2_p1_1", "pena / bolpoin", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u24_s3_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u24_s3_p2_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u24_s3_p2_p1_3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u24_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书包",
        targetPinyin = "shūbāo",
        targetTranslation = "tas sekolah",
        correctAnswer = "tas sekolah",
        audioToSpeak = "书包",
        pictureOptions = listOf(
            PictureOption("u24_s3_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u24_s3_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u24_s3_p2_p2_1", "tas sekolah", "", R.drawable.art_cloth_bag, true),
            PictureOption("u24_s3_p2_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u24_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s3_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u24_s3_p2_q3_pc1_opt4", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s3_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u24_s3_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u24_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s3_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u24_s3_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u24_s3_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u24_s3_p2_q3_pc2_opt2", "kelas / rombongan", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u24_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s3_p2_q3_1", "笔", "bǐ", "pena / bolpoin"),
            MatchPairItem("u24_s3_p2_q3_2", "书包", "shūbāo", "tas sekolah"),
            MatchPairItem("u24_s3_p2_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s3_p2_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pena / bolpoin",
        sentenceWithBlank = "笔 (________)",
        targetHanzi = "笔",
        targetPinyin = "bǐ",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "笔"
    ),
    Exercise(
        id = "u24_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tas sekolah",
        sentenceWithBlank = "书包 (________)",
        targetHanzi = "书包",
        targetPinyin = "shūbāo",
        correctAnswer = "shubao",
        keyboardKeys = listOf("s", "h", "u", "b", "a", "o", "e", "i", "d", "g", "j", "l"),
        audioToSpeak = "书包"
    ),
    Exercise(
        id = "u24_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我把新 学的 生词 都记在 本子 上",
        targetPinyin = "Wǒbǎxīn xuéde shēngcí dōujìzài běnzi shàng",
        targetTranslation = "Semua kosakata baru saya catat di buku catatan.",
        options = listOf(
            "Semua kosakata baru saya catat di buku catatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua kosakata baru saya catat di buku catatan.",
        audioToSpeak = "我把新学的生词都记在本子上。"
    ),
    Exercise(
        id = "u24_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 上学前 检查笔和 课本放进 书包 了吗",
        targetPinyin = "Chūmén shàngxuéqián jiǎnchábǐhé kèběnfàngjìn shūbāo lema",
        targetTranslation = "Sebelum berangkat sekolah cek apakah pena dan buku sudah di tas.",
        options = listOf(
            "Sebelum berangkat sekolah cek apakah pena dan buku sudah di tas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum berangkat sekolah cek apakah pena dan buku sudah di tas.",
        audioToSpeak = "出门上学前检查笔和课本放进书包了吗。"
    ),
    Exercise(
        id = "u24_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我把新 学的 生词 都记在 本子 上",
        targetPinyin = "Wǒbǎxīn xuéde shēngcí dōujìzài běnzi shàng",
        targetTranslation = "Semua kosakata baru saya catat di buku catatan.",
        sentenceWithBlank = "Arti dari 「笔」 adalah ________.",
        options = listOf("kelas", "SMA", "ruang kelas", "pena"),
        correctAnswer = "pena",
        audioToSpeak = "我把新学的生词都记在本子上。"
    ),
    Exercise(
        id = "u24_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua kosakata baru saya catat di buku catatan.",
        targetHanzi = "我把新 学的 生词 都记在 本子 上",
        targetPinyin = "Wǒbǎxīn xuéde shēngcí dōujìzài běnzi shàng",
        wordChips = listOf("都记在:dōujìzài", "生词:shēngcí", "学的:xuéde", "上:shàng", "本子:běnzi", "我把新:Wǒbǎxīn"),
        correctAnswer = "我把新,学的,生词,都记在,本子,上",
        illustrationRes = 0,
        audioToSpeak = "我把新学的生词都记在本子上。"
    ),
    Exercise(
        id = "u24_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum berangkat sekolah cek apakah pena dan buku sudah di tas.",
        targetHanzi = "出门 上学前 检查笔和 课本放进 书包 了吗",
        targetPinyin = "Chūmén shàngxuéqián jiǎnchábǐhé kèběnfàngjìn shūbāo lema",
        wordChips = listOf("出门:Chūmén", "书包:shūbāo", "上学前:shàngxuéqián", "检查笔和:jiǎnchábǐhé", "了吗:lema", "课本放进:kèběnfàngjìn"),
        correctAnswer = "出门,上学前,检查笔和,课本放进,书包,了吗",
        audioToSpeak = "出门上学前检查笔和课本放进书包了吗。"
    )
)
