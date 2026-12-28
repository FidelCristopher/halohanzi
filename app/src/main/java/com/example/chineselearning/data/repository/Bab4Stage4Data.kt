package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 4: Tahun Lalu, Bulan & Tanggal
 * Kosakata: 去年 (qùnián), 月 (yuè), 号 (hào)
 */

val bab4Stage4Part1Exercises = listOf(
    Exercise(
        id = "u4_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "去年",
        targetPinyin = "qùnián",
        targetTranslation = "tahun lalu",
        correctAnswer = "tahun lalu",
        audioToSpeak = "去年",
        pictureOptions = listOf(
            PictureOption("u4_s4_p1_p1_1", "tahun lalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u4_s4_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u4_s4_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u4_s4_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u4_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月",
        targetPinyin = "yuè",
        targetTranslation = "bulan",
        correctAnswer = "bulan",
        audioToSpeak = "月",
        pictureOptions = listOf(
            PictureOption("u4_s4_p1_p2_1", "bulan", "", R.drawable.art_sun_morning, true),
            PictureOption("u4_s4_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u4_s4_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u4_s4_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u4_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s4_p1_q3_1", "去年", "qùnián", "tahun lalu"),
            MatchPairItem("u4_s4_p1_q3_2", "月", "yuè", "bulan"),
            MatchPairItem("u4_s4_p1_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s4_p1_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun lalu",
        sentenceWithBlank = "去年 (________)",
        targetHanzi = "去年",
        targetPinyin = "qùnián",
        correctAnswer = "qunian",
        keyboardKeys = listOf("q", "u", "n", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "去年"
    ),
    Exercise(
        id = "u4_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan",
        sentenceWithBlank = "月 (________)",
        targetHanzi = "月",
        targetPinyin = "yuè",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "月"
    ),
    Exercise(
        id = "u4_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去年 我 学 汉语",
        targetPinyin = "Qùnián wǒ xué Hànyǔ",
        targetTranslation = "Tahun lalu saya belajar bahasa Mandarin.",
        options = listOf(
            "Tahun lalu saya belajar bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tahun lalu saya belajar bahasa Mandarin.",
        audioToSpeak = "去年我学汉语。"
    ),
    Exercise(
        id = "u4_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 五 月 八 号",
        targetPinyin = "Jīntiān wǔ yuè bā hào",
        targetTranslation = "Hari ini tanggal delapan Mei.",
        options = listOf(
            "Hari ini tanggal delapan Mei.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini tanggal delapan Mei.",
        audioToSpeak = "今天五月八号。"
    ),
    Exercise(
        id = "u4_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "去年 我 学 汉语",
        targetPinyin = "Qùnián wǒ xué Hànyǔ",
        targetTranslation = "Tahun lalu saya belajar bahasa Mandarin.",
        sentenceWithBlank = "Tahun lalu saya belajar bahasa Mandarin. (arti 去年 = ________)",
        options = listOf("tahun lalu", "hari ini", "besok", "kemarin"),
        correctAnswer = "tahun lalu",
        audioToSpeak = "去年我学汉语。"
    ),
    Exercise(
        id = "u4_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun lalu saya belajar bahasa Mandarin.",
        targetHanzi = "去年 我 学 汉语",
        targetPinyin = "Qùnián wǒ xué Hànyǔ",
        wordChips = listOf("去年:Qùnián", "我:wǒ", "学:xué", "汉语:Hànyǔ"),
        correctAnswer = "去年,我,学,汉语",
        illustrationRes = 0,
        audioToSpeak = "去年我学汉语。"
    ),
    Exercise(
        id = "u4_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini tanggal delapan Mei.",
        targetHanzi = "今天 五 月 八 号",
        targetPinyin = "Jīntiān wǔ yuè bā hào",
        wordChips = listOf("今天:Jīntiān", "五:wǔ", "月:yuè", "八:bā", "号:hào"),
        correctAnswer = "今天,五,月,八,号",
        audioToSpeak = "今天五月八号。"
    )
)

val bab4Stage4Part2Exercises = listOf(
    Exercise(
        id = "u4_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月",
        targetPinyin = "yuè",
        targetTranslation = "bulan",
        correctAnswer = "bulan",
        audioToSpeak = "月",
        pictureOptions = listOf(
            PictureOption("u4_s4_p2_p1_1", "bulan", "", R.drawable.art_sun_morning, true),
            PictureOption("u4_s4_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u4_s4_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u4_s4_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u4_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "号",
        targetPinyin = "hào",
        targetTranslation = "tanggal",
        correctAnswer = "tanggal",
        audioToSpeak = "号",
        pictureOptions = listOf(
            PictureOption("u4_s4_p2_p2_1", "tanggal", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s4_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u4_s4_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u4_s4_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u4_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s4_p2_q3_1", "月", "yuè", "bulan"),
            MatchPairItem("u4_s4_p2_q3_2", "号", "hào", "tanggal"),
            MatchPairItem("u4_s4_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s4_p2_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan",
        sentenceWithBlank = "月 (________)",
        targetHanzi = "月",
        targetPinyin = "yuè",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "月"
    ),
    Exercise(
        id = "u4_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanggal",
        sentenceWithBlank = "号 (________)",
        targetHanzi = "号",
        targetPinyin = "hào",
        correctAnswer = "hao",
        keyboardKeys = listOf("h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "号"
    ),
    Exercise(
        id = "u4_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 生日 是十 月 三 号",
        targetPinyin = "Wǒde shēngrì shìshí yuè sān hào",
        targetTranslation = "Ulang tahun saya tanggal tiga Oktober.",
        options = listOf(
            "Ulang tahun saya tanggal tiga Oktober.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ulang tahun saya tanggal tiga Oktober.",
        audioToSpeak = "我的生日是十月三号。"
    ),
    Exercise(
        id = "u4_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去年 八月 我 去 过 上海",
        targetPinyin = "Qùnián bāyuè wǒ qù guò Shànghǎi",
        targetTranslation = "Bulan Agustus tahun lalu saya pernah pergi ke Shanghai.",
        options = listOf(
            "Bulan Agustus tahun lalu saya pernah pergi ke Shanghai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bulan Agustus tahun lalu saya pernah pergi ke Shanghai.",
        audioToSpeak = "去年八月我去过上海。"
    ),
    Exercise(
        id = "u4_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我的 生日 是十 月 三 号",
        targetPinyin = "Wǒde shēngrì shìshí yuè sān hào",
        targetTranslation = "Ulang tahun saya tanggal tiga Oktober.",
        sentenceWithBlank = "Ulang tahun saya tanggal tiga Oktober. (arti 月 = ________)",
        options = listOf("bulan", "hari ini", "besok", "kemarin"),
        correctAnswer = "bulan",
        audioToSpeak = "我的生日是十月三号。"
    ),
    Exercise(
        id = "u4_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ulang tahun saya tanggal tiga Oktober.",
        targetHanzi = "我的 生日 是十 月 三 号",
        targetPinyin = "Wǒde shēngrì shìshí yuè sān hào",
        wordChips = listOf("我的:Wǒde", "生日:shēngrì", "是十:shìshí", "月:yuè", "三:sān", "号:hào"),
        correctAnswer = "我的,生日,是十,月,三,号",
        illustrationRes = 0,
        audioToSpeak = "我的生日是十月三号。"
    ),
    Exercise(
        id = "u4_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bulan Agustus tahun lalu saya pernah pergi ke Shanghai.",
        targetHanzi = "去年 八月 我 去 过 上海",
        targetPinyin = "Qùnián bāyuè wǒ qù guò Shànghǎi",
        wordChips = listOf("去年:Qùnián", "八月:bāyuè", "我:wǒ", "去:qù", "过:guò", "上海:Shànghǎi"),
        correctAnswer = "去年,八月,我,去,过,上海",
        audioToSpeak = "去年八月我去过上海。"
    )
)
