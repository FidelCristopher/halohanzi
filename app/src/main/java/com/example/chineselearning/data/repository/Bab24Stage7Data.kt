package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 7: Menguji, Ujian, Soal & Salah
 * Kosakata: 考 (kǎo), 考试 (kǎoshì)
 */

val bab24Stage7Part1Exercises = listOf(
    Exercise(
        id = "u24_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她这次考得很好",
        targetPinyin = "Tā zhècì kǎode hěn hǎo",
        targetTranslation = "Kali ini nilai ujiannya sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好:hǎo", "考得:kǎode", "这次:zhècì", "她:Tā", "很:hěn"),
        correctAnswer = "她,这次,考得,很,好",
        audioToSpeak = "她这次考得很好。"
    ),
    Exercise(
        id = "u24_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下周有汉语考试",
        targetPinyin = "Xiàzhōu yǒu Hànyǔ kǎoshì",
        targetTranslation = "Minggu depan ada ujian bahasa Mandarin.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "下周:Xiàzhōu", "汉语:Hànyǔ", "考试:kǎoshì"),
        correctAnswer = "下周,有,汉语,考试",
        audioToSpeak = "下周有汉语考试。"
    ),
    Exercise(
        id = "u24_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她这次考得很好",
        targetPinyin = "Tā zhècì kǎode hěn hǎo",
        targetTranslation = "Kali ini nilai ujiannya sangat bagus.",
        sentenceWithBlank = "____ 这次 考得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "好:hǎo", "考得:kǎode", "这次:zhècì"),
        correctAnswer = "她,好",
        audioToSpeak = "她这次考得很好。"
    ),
    Exercise(
        id = "u24_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下周有汉语考试",
        targetPinyin = "Xiàzhōu yǒu Hànyǔ kǎoshì",
        targetTranslation = "Minggu depan ada ujian bahasa Mandarin.",
        sentenceWithBlank = "____ 有 汉语 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下周:Xiàzhōu", "考试:kǎoshì", "有:yǒu", "汉语:Hànyǔ"),
        correctAnswer = "下周,考试",
        audioToSpeak = "下周有汉语考试。"
    ),
    Exercise(
        id = "u24_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考",
        targetPinyin = "kǎo",
        targetTranslation = "mengikuti ujian",
        correctAnswer = "mengikuti ujian",
        audioToSpeak = "考",
        pictureOptions = listOf(
            PictureOption("u24_s7_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u24_s7_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u24_s7_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u24_s7_p1_p1_1", "mengikuti ujian", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u24_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考试",
        targetPinyin = "kǎoshì",
        targetTranslation = "ujian",
        correctAnswer = "ujian",
        audioToSpeak = "考试",
        pictureOptions = listOf(
            PictureOption("u24_s7_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u24_s7_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u24_s7_p1_p2_1", "ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u24_s7_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u24_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s7_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u24_s7_p1_q3_pc1_opt3", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s7_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u24_s7_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u24_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s7_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u24_s7_p1_q3_pc2_opt3", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s7_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u24_s7_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u24_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s7_p1_q3_1", "考", "kǎo", "mengikuti ujian"),
            MatchPairItem("u24_s7_p1_q3_2", "考试", "kǎoshì", "ujian"),
            MatchPairItem("u24_s7_p1_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s7_p1_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikuti ujian",
        sentenceWithBlank = "考 (________)",
        targetHanzi = "考",
        targetPinyin = "kǎo",
        correctAnswer = "kao",
        keyboardKeys = listOf("k", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "考"
    ),
    Exercise(
        id = "u24_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ujian",
        sentenceWithBlank = "考试 (________)",
        targetHanzi = "考试",
        targetPinyin = "kǎoshì",
        correctAnswer = "kaoshi",
        keyboardKeys = listOf("k", "a", "o", "s", "h", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "考试"
    ),
    Exercise(
        id = "u24_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 这次 考得 很 好",
        targetPinyin = "Tā zhècì kǎode hěn hǎo",
        targetTranslation = "Kali ini nilai ujiannya sangat bagus.",
        options = listOf(
            "Kali ini nilai ujiannya sangat bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kali ini nilai ujiannya sangat bagus.",
        audioToSpeak = "她这次考得很好。"
    ),
    Exercise(
        id = "u24_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下周 有 汉语 考试",
        targetPinyin = "Xiàzhōu yǒu Hànyǔ kǎoshì",
        targetTranslation = "Minggu depan ada ujian bahasa Mandarin.",
        options = listOf(
            "Minggu depan ada ujian bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minggu depan ada ujian bahasa Mandarin.",
        audioToSpeak = "下周有汉语考试。"
    ),
    Exercise(
        id = "u24_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 这次 考得 很 好",
        targetPinyin = "Tā zhècì kǎode hěn hǎo",
        targetTranslation = "Kali ini nilai ujiannya sangat bagus.",
        sentenceWithBlank = "Arti dari 「考」 adalah ________.",
        options = listOf("kelas", "mengikuti ujian", "ruang kelas", "SMA"),
        correctAnswer = "mengikuti ujian",
        audioToSpeak = "她这次考得很好。"
    ),
    Exercise(
        id = "u24_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kali ini nilai ujiannya sangat bagus.",
        targetHanzi = "她 这次 考得 很 好",
        targetPinyin = "Tā zhècì kǎode hěn hǎo",
        wordChips = listOf("好:hǎo", "考得:kǎode", "这次:zhècì", "她:Tā", "很:hěn"),
        correctAnswer = "她,这次,考得,很,好",
        illustrationRes = 0,
        audioToSpeak = "她这次考得很好。"
    ),
    Exercise(
        id = "u24_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Minggu depan ada ujian bahasa Mandarin.",
        targetHanzi = "下周 有 汉语 考试",
        targetPinyin = "Xiàzhōu yǒu Hànyǔ kǎoshì",
        wordChips = listOf("有:yǒu", "下周:Xiàzhōu", "汉语:Hànyǔ", "考试:kǎoshì"),
        correctAnswer = "下周,有,汉语,考试",
        audioToSpeak = "下周有汉语考试。"
    )
)

val bab24Stage7Part2Exercises = listOf(
    Exercise(
        id = "u24_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考",
        targetPinyin = "kǎo",
        targetTranslation = "mengikuti ujian",
        correctAnswer = "mengikuti ujian",
        audioToSpeak = "考",
        pictureOptions = listOf(
            PictureOption("u24_s7_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u24_s7_p2_p1_1", "mengikuti ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u24_s7_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u24_s7_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u24_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考试",
        targetPinyin = "kǎoshì",
        targetTranslation = "ujian",
        correctAnswer = "ujian",
        audioToSpeak = "考试",
        pictureOptions = listOf(
            PictureOption("u24_s7_p2_p2_1", "ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u24_s7_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u24_s7_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u24_s7_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u24_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s7_p2_q3_pc1_opt3", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s7_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u24_s7_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u24_s7_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u24_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s7_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u24_s7_p2_q3_pc2_opt1", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s7_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u24_s7_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u24_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s7_p2_q3_1", "考", "kǎo", "mengikuti ujian"),
            MatchPairItem("u24_s7_p2_q3_2", "考试", "kǎoshì", "ujian"),
            MatchPairItem("u24_s7_p2_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s7_p2_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikuti ujian",
        sentenceWithBlank = "考 (________)",
        targetHanzi = "考",
        targetPinyin = "kǎo",
        correctAnswer = "kao",
        keyboardKeys = listOf("k", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "考"
    ),
    Exercise(
        id = "u24_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ujian",
        sentenceWithBlank = "考试 (________)",
        targetHanzi = "考试",
        targetPinyin = "kǎoshì",
        correctAnswer = "kaoshi",
        keyboardKeys = listOf("k", "a", "o", "s", "h", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "考试"
    ),
    Exercise(
        id = "u24_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "认真复习 之后我对 这次 考试 很有 信心",
        targetPinyin = "Rènzhēnfùxí zhīhòuwǒduì zhècì kǎoshì hěnyǒu xìnxīn",
        targetTranslation = "Setelah giat mengulang saya sangat percaya diri menghadapi ujian ini.",
        options = listOf(
            "Setelah giat mengulang saya sangat percaya diri menghadapi ujian ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah giat mengulang saya sangat percaya diri menghadapi ujian ini.",
        audioToSpeak = "认真复习之后我对这次考试很有信心。"
    ),
    Exercise(
        id = "u24_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你打算 什么 时候 考 HSK 二级",
        targetPinyin = "Nǐdǎsuàn shénme shíhou kǎo HSK èrjí",
        targetTranslation = "Kamu berencana ikut ujian HSK 2 kapan?",
        options = listOf(
            "Kamu berencana ikut ujian HSK 2 kapan?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu berencana ikut ujian HSK 2 kapan?",
        audioToSpeak = "你打算什么时候考HSK二级。"
    ),
    Exercise(
        id = "u24_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "认真复习 之后我对 这次 考试 很有 信心",
        targetPinyin = "Rènzhēnfùxí zhīhòuwǒduì zhècì kǎoshì hěnyǒu xìnxīn",
        targetTranslation = "Setelah giat mengulang saya sangat percaya diri menghadapi ujian ini.",
        sentenceWithBlank = "Arti dari 「考」 adalah ________.",
        options = listOf("kelas", "SMA", "ruang kelas", "mengikuti ujian"),
        correctAnswer = "mengikuti ujian",
        audioToSpeak = "认真复习之后我对这次考试很有信心。"
    ),
    Exercise(
        id = "u24_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah giat mengulang saya sangat percaya diri menghadapi ujian ini.",
        targetHanzi = "认真复习 之后我对 这次 考试 很有 信心",
        targetPinyin = "Rènzhēnfùxí zhīhòuwǒduì zhècì kǎoshì hěnyǒu xìnxīn",
        wordChips = listOf("信心:xìnxīn", "很有:hěnyǒu", "之后我对:zhīhòuwǒduì", "考试:kǎoshì", "认真复习:Rènzhēnfùxí", "这次:zhècì"),
        correctAnswer = "认真复习,之后我对,这次,考试,很有,信心",
        illustrationRes = 0,
        audioToSpeak = "认真复习之后我对这次考试很有信心。"
    ),
    Exercise(
        id = "u24_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kamu berencana ikut ujian HSK 2 kapan?",
        targetHanzi = "你打算 什么 时候 考 HSK 二级",
        targetPinyin = "Nǐdǎsuàn shénme shíhou kǎo HSK èrjí",
        wordChips = listOf("你打算:Nǐdǎsuàn", "时候:shíhou", "二级:èrjí", "HSK:HSK", "什么:shénme", "考:kǎo"),
        correctAnswer = "你打算,什么,时候,考,HSK,二级",
        audioToSpeak = "你打算什么时候考HSK二级。"
    )
)
