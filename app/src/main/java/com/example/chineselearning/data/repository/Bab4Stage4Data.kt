package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 4: Tahun Lalu, Bulan & Tanggal
 * Kosakata: 去年 (qùnián), 月 (yuè), 号 (hào)
 */

val bab4Stage4Part1Exercises = listOf(
    Exercise(
        id = "u4_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "去年我学汉语",
        targetPinyin = "Qùnián wǒ xué Hànyǔ",
        targetTranslation = "Tahun lalu saya belajar bahasa Mandarin.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "学:xué", "去年:Qùnián", "汉语:Hànyǔ"),
        correctAnswer = "去年,我,学,汉语",
        audioToSpeak = "去年我学汉语。"
    ),
    Exercise(
        id = "u4_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天五月八号",
        targetPinyin = "Jīntiān wǔ yuè bā hào",
        targetTranslation = "Hari ini tanggal delapan Mei.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("号:hào", "月:yuè", "五:wǔ", "八:bā", "今天:Jīntiān"),
        correctAnswer = "今天,五,月,八,号",
        audioToSpeak = "今天五月八号。"
    ),
    Exercise(
        id = "u4_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "去年我学汉语",
        targetPinyin = "Qùnián wǒ xué Hànyǔ",
        targetTranslation = "Tahun lalu saya belajar bahasa Mandarin.",
        sentenceWithBlank = "____ 我 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("去年:Qùnián", "汉语:Hànyǔ", "我:wǒ", "学:xué"),
        correctAnswer = "去年,汉语",
        audioToSpeak = "去年我学汉语。"
    ),
    Exercise(
        id = "u4_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天五月八号",
        targetPinyin = "Jīntiān wǔ yuè bā hào",
        targetTranslation = "Hari ini tanggal delapan Mei.",
        sentenceWithBlank = "____ 五 月 八 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "号:hào", "月:yuè", "五:wǔ"),
        correctAnswer = "今天,号",
        audioToSpeak = "今天五月八号。"
    ),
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
            PictureOption("u4_s4_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u4_s4_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u4_s4_p1_p1_1", "tahun lalu", "", R.drawable.art_cal_week_cycle, true),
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
            PictureOption("u4_s4_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u4_s4_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u4_s4_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u4_s4_p1_p2_1", "bulan", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u4_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s4_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u4_s4_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u4_s4_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u4_s4_p1_q3_pc1_opt2", "hari ini", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u4_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s4_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u4_s4_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u4_s4_p1_q3_pc2_opt2", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s4_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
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
        sentenceWithBlank = "________ saya belajar bahasa Mandarin.",
        options = listOf("hari ini", "kemarin", "tahun lalu", "besok"),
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
        wordChips = listOf("我:wǒ", "学:xué", "去年:Qùnián", "汉语:Hànyǔ"),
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
        wordChips = listOf("号:hào", "月:yuè", "五:wǔ", "八:bā", "今天:Jīntiān"),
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
            PictureOption("u4_s4_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u4_s4_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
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
            PictureOption("u4_s4_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u4_s4_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u4_s4_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u4_s4_p2_p2_1", "tanggal", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s4_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u4_s4_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u4_s4_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u4_s4_p2_q3_pc1_opt2", "hari ini", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u4_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s4_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u4_s4_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u4_s4_p2_q3_pc2_opt2", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s4_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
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
        sentenceWithBlank = "Arti dari 「月」 adalah ________.",
        options = listOf("hari ini", "kemarin", "bulan", "besok"),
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
        wordChips = listOf("三:sān", "我的:Wǒde", "月:yuè", "生日:shēngrì", "号:hào", "是十:shìshí"),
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
        wordChips = listOf("去:qù", "我:wǒ", "八月:bāyuè", "过:guò", "去年:Qùnián", "上海:Shànghǎi"),
        correctAnswer = "去年,八月,我,去,过,上海",
        audioToSpeak = "去年八月我去过上海。"
    )
)
