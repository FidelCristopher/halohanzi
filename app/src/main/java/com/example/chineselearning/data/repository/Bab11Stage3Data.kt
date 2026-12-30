package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 3: Belajar & Pelajaran
 * Kosakata: 学习 (xuéxí), 课 (kè)
 */

val bab11Stage3Part1Exercises = listOf(
    Exercise(
        id = "u11_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天学习中文",
        targetPinyin = "Wǒ měitiān xuéxí Zhōngwén",
        targetTranslation = "Saya setiap hari belajar bahasa Mandarin.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "每天:měitiān", "学习:xuéxí", "中文:Zhōngwén"),
        correctAnswer = "我,每天,学习,中文",
        audioToSpeak = "我每天学习中文。"
    ),
    Exercise(
        id = "u11_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "上午有两节课",
        targetPinyin = "Shàngwǔ yǒu liǎng jié kè",
        targetTranslation = "Pagi ini ada dua jam pelajaran.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "上午:Shàngwǔ", "两:liǎng", "课:kè", "节:jié"),
        correctAnswer = "上午,有,两,节,课",
        audioToSpeak = "上午有两节课。"
    ),
    Exercise(
        id = "u11_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天学习中文",
        targetPinyin = "Wǒ měitiān xuéxí Zhōngwén",
        targetTranslation = "Saya setiap hari belajar bahasa Mandarin.",
        sentenceWithBlank = "____ 每天 学习 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "中文:Zhōngwén", "每天:měitiān", "学习:xuéxí"),
        correctAnswer = "我,中文",
        audioToSpeak = "我每天学习中文。"
    ),
    Exercise(
        id = "u11_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "上午有两节课",
        targetPinyin = "Shàngwǔ yǒu liǎng jié kè",
        targetTranslation = "Pagi ini ada dua jam pelajaran.",
        sentenceWithBlank = "____ 有 两 节 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("上午:Shàngwǔ", "课:kè", "有:yǒu", "两:liǎng"),
        correctAnswer = "上午,课",
        audioToSpeak = "上午有两节课。"
    ),
    Exercise(
        id = "u11_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学习",
        targetPinyin = "xuéxí",
        targetTranslation = "belajar",
        correctAnswer = "belajar",
        audioToSpeak = "学习",
        pictureOptions = listOf(
            PictureOption("u11_s3_p1_p1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u11_s3_p1_p1_1", "belajar", "", R.drawable.art_edu_study, true),
            PictureOption("u11_s3_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u11_s3_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u11_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课",
        targetPinyin = "kè",
        targetTranslation = "pelajaran / kelas",
        correctAnswer = "pelajaran / kelas",
        audioToSpeak = "课",
        pictureOptions = listOf(
            PictureOption("u11_s3_p1_p2_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u11_s3_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u11_s3_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u11_s3_p1_p2_1", "pelajaran / kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u11_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u11_s3_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u11_s3_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u11_s3_p1_q3_pc1_opt2", "sekolah", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s3_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u11_s3_p1_q3_pc2_opt3", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s3_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u11_s3_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u11_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s3_p1_q3_1", "学习", "xuéxí", "belajar"),
            MatchPairItem("u11_s3_p1_q3_2", "课", "kè", "pelajaran / kelas"),
            MatchPairItem("u11_s3_p1_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s3_p1_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belajar",
        sentenceWithBlank = "学习 (________)",
        targetHanzi = "学习",
        targetPinyin = "xuéxí",
        correctAnswer = "xuexi",
        keyboardKeys = listOf("x", "u", "e", "i", "a", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "学习"
    ),
    Exercise(
        id = "u11_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelajaran / kelas",
        sentenceWithBlank = "课 (________)",
        targetHanzi = "课",
        targetPinyin = "kè",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "课"
    ),
    Exercise(
        id = "u11_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 学习 中文",
        targetPinyin = "Wǒ měitiān xuéxí Zhōngwén",
        targetTranslation = "Saya setiap hari belajar bahasa Mandarin.",
        options = listOf(
            "Saya setiap hari belajar bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap hari belajar bahasa Mandarin.",
        audioToSpeak = "我每天学习中文。"
    ),
    Exercise(
        id = "u11_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上午 有 两 节 课",
        targetPinyin = "Shàngwǔ yǒu liǎng jié kè",
        targetTranslation = "Pagi ini ada dua jam pelajaran.",
        options = listOf(
            "Pagi ini ada dua jam pelajaran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi ini ada dua jam pelajaran.",
        audioToSpeak = "上午有两节课。"
    ),
    Exercise(
        id = "u11_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 每天 学习 中文",
        targetPinyin = "Wǒ měitiān xuéxí Zhōngwén",
        targetTranslation = "Saya setiap hari belajar bahasa Mandarin.",
        sentenceWithBlank = "Saya setiap hari ________ bahasa Mandarin.",
        options = listOf("sekolah menengah", "sekolah dasar (SD)", "belajar", "sekolah"),
        correctAnswer = "belajar",
        audioToSpeak = "我每天学习中文。"
    ),
    Exercise(
        id = "u11_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap hari belajar bahasa Mandarin.",
        targetHanzi = "我 每天 学习 中文",
        targetPinyin = "Wǒ měitiān xuéxí Zhōngwén",
        wordChips = listOf("我:Wǒ", "每天:měitiān", "学习:xuéxí", "中文:Zhōngwén"),
        correctAnswer = "我,每天,学习,中文",
        illustrationRes = 0,
        audioToSpeak = "我每天学习中文。"
    ),
    Exercise(
        id = "u11_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi ini ada dua jam pelajaran.",
        targetHanzi = "上午 有 两 节 课",
        targetPinyin = "Shàngwǔ yǒu liǎng jié kè",
        wordChips = listOf("有:yǒu", "上午:Shàngwǔ", "两:liǎng", "课:kè", "节:jié"),
        correctAnswer = "上午,有,两,节,课",
        audioToSpeak = "上午有两节课。"
    )
)

val bab11Stage3Part2Exercises = listOf(
    Exercise(
        id = "u11_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学习",
        targetPinyin = "xuéxí",
        targetTranslation = "belajar",
        correctAnswer = "belajar",
        audioToSpeak = "学习",
        pictureOptions = listOf(
            PictureOption("u11_s3_p2_p1_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u11_s3_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u11_s3_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u11_s3_p2_p1_1", "belajar", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u11_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课",
        targetPinyin = "kè",
        targetTranslation = "pelajaran / kelas",
        correctAnswer = "pelajaran / kelas",
        audioToSpeak = "课",
        pictureOptions = listOf(
            PictureOption("u11_s3_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u11_s3_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u11_s3_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u11_s3_p2_p2_1", "pelajaran / kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u11_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s3_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u11_s3_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u11_s3_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u11_s3_p2_q3_pc1_opt4", "sekolah", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s3_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u11_s3_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u11_s3_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u11_s3_p2_q3_pc2_opt1", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s3_p2_q3_1", "学习", "xuéxí", "belajar"),
            MatchPairItem("u11_s3_p2_q3_2", "课", "kè", "pelajaran / kelas"),
            MatchPairItem("u11_s3_p2_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s3_p2_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belajar",
        sentenceWithBlank = "学习 (________)",
        targetHanzi = "学习",
        targetPinyin = "xuéxí",
        correctAnswer = "xuexi",
        keyboardKeys = listOf("x", "u", "e", "i", "a", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "学习"
    ),
    Exercise(
        id = "u11_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelajaran / kelas",
        sentenceWithBlank = "课 (________)",
        targetHanzi = "课",
        targetPinyin = "kè",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "课"
    ),
    Exercise(
        id = "u11_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 一起 学习 进步 会更 快",
        targetPinyin = "Dàjiā yìqǐ xuéxí jìnbù huìgèng kuài",
        targetTranslation = "Belajar bersama-sama kemajuannya akan lebih cepat.",
        options = listOf(
            "Belajar bersama-sama kemajuannya akan lebih cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belajar bersama-sama kemajuannya akan lebih cepat.",
        audioToSpeak = "大家一起学习进步会更快。"
    ),
    Exercise(
        id = "u11_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 节 汉语 课 非常 有意思",
        targetPinyin = "Zhè jié Hànyǔ kè fēicháng yǒuyìsi",
        targetTranslation = "Kelas bahasa Mandarin ini sangat menarik.",
        options = listOf(
            "Kelas bahasa Mandarin ini sangat menarik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kelas bahasa Mandarin ini sangat menarik.",
        audioToSpeak = "这节汉语课非常有意思。"
    ),
    Exercise(
        id = "u11_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 一起 学习 进步 会更 快",
        targetPinyin = "Dàjiā yìqǐ xuéxí jìnbù huìgèng kuài",
        targetTranslation = "Belajar bersama-sama kemajuannya akan lebih cepat.",
        sentenceWithBlank = "________ bersama-sama kemajuannya akan lebih cepat.",
        options = listOf("sekolah dasar (SD)", "sekolah", "sekolah menengah", "belajar"),
        correctAnswer = "belajar",
        audioToSpeak = "大家一起学习进步会更快。"
    ),
    Exercise(
        id = "u11_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar bersama-sama kemajuannya akan lebih cepat.",
        targetHanzi = "大家 一起 学习 进步 会更 快",
        targetPinyin = "Dàjiā yìqǐ xuéxí jìnbù huìgèng kuài",
        wordChips = listOf("一起:yìqǐ", "大家:Dàjiā", "学习:xuéxí", "会更:huìgèng", "快:kuài", "进步:jìnbù"),
        correctAnswer = "大家,一起,学习,进步,会更,快",
        illustrationRes = 0,
        audioToSpeak = "大家一起学习进步会更快。"
    ),
    Exercise(
        id = "u11_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kelas bahasa Mandarin ini sangat menarik.",
        targetHanzi = "这 节 汉语 课 非常 有意思",
        targetPinyin = "Zhè jié Hànyǔ kè fēicháng yǒuyìsi",
        wordChips = listOf("课:kè", "有意思:yǒuyìsi", "节:jié", "非常:fēicháng", "这:Zhè", "汉语:Hànyǔ"),
        correctAnswer = "这,节,汉语,课,非常,有意思",
        audioToSpeak = "这节汉语课非常有意思。"
    )
)
