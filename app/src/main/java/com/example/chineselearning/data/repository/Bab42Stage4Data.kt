package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 42 - Stage 4: Menyelesaikan, Syarat & Berusaha Keras
 * Kosakata: 完成 (wánchéng), 要求 (yāoqiú), 努力 (nǔlì)
 */

val bab42Stage4Part1Exercises = listOf(
    Exercise(
        id = "u42_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "任务已经提前完成了",
        targetPinyin = "Rènwu yǐjīng tíqián wánchéng le",
        targetTranslation = "Tugas sudah diselesaikan lebih awal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "完成:wánchéng", "已经:yǐjīng", "提前:tíqián", "任务:Rènwu"),
        correctAnswer = "任务,已经,提前,完成,了",
        audioToSpeak = "任务已经提前完成了。"
    ),
    Exercise(
        id = "u42_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起努力加油吧",
        targetPinyin = "Wǒmen yìqǐ nǔlì jiāyóu ba",
        targetTranslation = "Mari kita sama-sama berusaha keras semangat!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("努力:nǔlì", "一起:yìqǐ", "加油:jiāyóu", "吧:ba", "我们:Wǒmen"),
        correctAnswer = "我们,一起,努力,加油,吧",
        audioToSpeak = "我们一起努力加油吧。"
    ),
    Exercise(
        id = "u42_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "任务已经提前完成了",
        targetPinyin = "Rènwu yǐjīng tíqián wánchéng le",
        targetTranslation = "Tugas sudah diselesaikan lebih awal.",
        sentenceWithBlank = "____ 已经 提前 完成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("任务:Rènwu", "了:le", "完成:wánchéng", "已经:yǐjīng"),
        correctAnswer = "任务,了",
        audioToSpeak = "任务已经提前完成了。"
    ),
    Exercise(
        id = "u42_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起努力加油吧",
        targetPinyin = "Wǒmen yìqǐ nǔlì jiāyóu ba",
        targetTranslation = "Mari kita sama-sama berusaha keras semangat!",
        sentenceWithBlank = "____ 一起 努力 加油 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吧:ba", "努力:nǔlì", "一起:yìqǐ"),
        correctAnswer = "我们,吧",
        audioToSpeak = "我们一起努力加油吧。"
    ),
    Exercise(
        id = "u42_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完成",
        targetPinyin = "wánchéng",
        targetTranslation = "menyelesaikan",
        correctAnswer = "menyelesaikan",
        audioToSpeak = "完成",
        pictureOptions = listOf(
            PictureOption("u42_s4_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u42_s4_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u42_s4_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u42_s4_p1_p1_1", "menyelesaikan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u42_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要求",
        targetPinyin = "yāoqiú",
        targetTranslation = "syarat / tuntutan",
        correctAnswer = "syarat / tuntutan",
        audioToSpeak = "要求",
        pictureOptions = listOf(
            PictureOption("u42_s4_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u42_s4_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u42_s4_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u42_s4_p1_p2_1", "syarat / tuntutan", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u42_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s4_p1_q3_pc1_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u42_s4_p1_q3_pc1_opt2", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u42_s4_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u42_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s4_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u42_s4_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s4_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u42_s4_p1_q3_pc2_opt3", "rekan kerja", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u42_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p1_q3_1", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u42_s4_p1_q3_2", "要求", "yāoqiú", "syarat / tuntutan"),
            MatchPairItem("u42_s4_p1_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s4_p1_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelesaikan",
        sentenceWithBlank = "完成 (________)",
        targetHanzi = "完成",
        targetPinyin = "wánchéng",
        correctAnswer = "wancheng",
        keyboardKeys = listOf("w", "a", "n", "c", "h", "e", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "完成"
    ),
    Exercise(
        id = "u42_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "syarat / tuntutan",
        sentenceWithBlank = "要求 (________)",
        targetHanzi = "要求",
        targetPinyin = "yāoqiú",
        correctAnswer = "yaoqiu",
        keyboardKeys = listOf("y", "a", "o", "q", "i", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "要求"
    ),
    Exercise(
        id = "u42_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任务 已经 提前 完成 了",
        targetPinyin = "Rènwu yǐjīng tíqián wánchéng le",
        targetTranslation = "Tugas sudah diselesaikan lebih awal.",
        options = listOf(
            "Tugas sudah diselesaikan lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tugas sudah diselesaikan lebih awal.",
        audioToSpeak = "任务已经提前完成了。"
    ),
    Exercise(
        id = "u42_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 努力 加油 吧",
        targetPinyin = "Wǒmen yìqǐ nǔlì jiāyóu ba",
        targetTranslation = "Mari kita sama-sama berusaha keras semangat!",
        options = listOf(
            "Mari kita sama-sama berusaha keras semangat!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mari kita sama-sama berusaha keras semangat!",
        audioToSpeak = "我们一起努力加油吧。"
    ),
    Exercise(
        id = "u42_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "任务 已经 提前 完成 了",
        targetPinyin = "Rènwu yǐjīng tíqián wánchéng le",
        targetTranslation = "Tugas sudah diselesaikan lebih awal.",
        sentenceWithBlank = "Arti dari 「完成」 adalah ________.",
        options = listOf("rekan kerja", "menyelesaikan", "ruang kantor", "manajer"),
        correctAnswer = "menyelesaikan",
        audioToSpeak = "任务已经提前完成了。"
    ),
    Exercise(
        id = "u42_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tugas sudah diselesaikan lebih awal.",
        targetHanzi = "任务 已经 提前 完成 了",
        targetPinyin = "Rènwu yǐjīng tíqián wánchéng le",
        wordChips = listOf("了:le", "完成:wánchéng", "已经:yǐjīng", "提前:tíqián", "任务:Rènwu"),
        correctAnswer = "任务,已经,提前,完成,了",
        illustrationRes = 0,
        audioToSpeak = "任务已经提前完成了。"
    ),
    Exercise(
        id = "u42_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mari kita sama-sama berusaha keras semangat!",
        targetHanzi = "我们 一起 努力 加油 吧",
        targetPinyin = "Wǒmen yìqǐ nǔlì jiāyóu ba",
        wordChips = listOf("努力:nǔlì", "一起:yìqǐ", "加油:jiāyóu", "吧:ba", "我们:Wǒmen"),
        correctAnswer = "我们,一起,努力,加油,吧",
        audioToSpeak = "我们一起努力加油吧。"
    )
)

val bab42Stage4Part2Exercises = listOf(
    Exercise(
        id = "u42_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要求",
        targetPinyin = "yāoqiú",
        targetTranslation = "syarat / tuntutan",
        correctAnswer = "syarat / tuntutan",
        audioToSpeak = "要求",
        pictureOptions = listOf(
            PictureOption("u42_s4_p2_p1_1", "syarat / tuntutan", "", R.drawable.art_tour_travel, true),
            PictureOption("u42_s4_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u42_s4_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u42_s4_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u42_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "努力",
        targetPinyin = "nǔlì",
        targetTranslation = "berusaha keras",
        correctAnswer = "berusaha keras",
        audioToSpeak = "努力",
        pictureOptions = listOf(
            PictureOption("u42_s4_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u42_s4_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u42_s4_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u42_s4_p2_p2_1", "berusaha keras", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u42_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u42_s4_p2_q3_pc1_opt3", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s4_p2_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u42_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u42_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s4_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u42_s4_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u42_s4_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u42_s4_p2_q3_pc2_opt4", "rekan kerja", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u42_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p2_q3_1", "要求", "yāoqiú", "syarat / tuntutan"),
            MatchPairItem("u42_s4_p2_q3_2", "努力", "nǔlì", "berusaha keras"),
            MatchPairItem("u42_s4_p2_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s4_p2_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "syarat / tuntutan",
        sentenceWithBlank = "要求 (________)",
        targetHanzi = "要求",
        targetPinyin = "yāoqiú",
        correctAnswer = "yaoqiu",
        keyboardKeys = listOf("y", "a", "o", "q", "i", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "要求"
    ),
    Exercise(
        id = "u42_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berusaha keras",
        sentenceWithBlank = "努力 (________)",
        targetHanzi = "努力",
        targetPinyin = "nǔlì",
        correctAnswer = "nuli",
        keyboardKeys = listOf("n", "u", "l", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "努力"
    ),
    Exercise(
        id = "u42_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客户 对这次 设计的 细节要求 非常 严格",
        targetPinyin = "Kèhù duìzhècì shèjìde xìjiéyāoqiú fēicháng yángé",
        targetTranslation = "Klien memiliki tuntutan yang sangat ketat terhadap detail desain kali ini.",
        options = listOf(
            "Klien memiliki tuntutan yang sangat ketat terhadap detail desain kali ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Klien memiliki tuntutan yang sangat ketat terhadap detail desain kali ini.",
        audioToSpeak = "客户对这次设计的细节要求非常严格。"
    ),
    Exercise(
        id = "u42_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在大家共同 努力下 季度报告 按时 高质量 完成了",
        targetPinyin = "Zàidàjiāgòngtóng nǔlìxià jìdùbàogào ànshí gāozhìliàng wánchéngle",
        targetTranslation = "Berkat usaha bersama, laporan kuartal selesai tepat waktu dengan kualitas tinggi.",
        options = listOf(
            "Berkat usaha bersama, laporan kuartal selesai tepat waktu dengan kualitas tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berkat usaha bersama, laporan kuartal selesai tepat waktu dengan kualitas tinggi.",
        audioToSpeak = "在大家共同努力下季度报告按时高质量完成了。"
    ),
    Exercise(
        id = "u42_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "客户 对这次 设计的 细节要求 非常 严格",
        targetPinyin = "Kèhù duìzhècì shèjìde xìjiéyāoqiú fēicháng yángé",
        targetTranslation = "Klien memiliki tuntutan yang sangat ketat terhadap detail desain kali ini.",
        sentenceWithBlank = "Arti dari 「要求」 adalah ________.",
        options = listOf("ruang kantor", "syarat", "rekan kerja", "manajer"),
        correctAnswer = "syarat",
        audioToSpeak = "客户对这次设计的细节要求非常严格。"
    ),
    Exercise(
        id = "u42_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Klien memiliki tuntutan yang sangat ketat terhadap detail desain kali ini.",
        targetHanzi = "客户 对这次 设计的 细节要求 非常 严格",
        targetPinyin = "Kèhù duìzhècì shèjìde xìjiéyāoqiú fēicháng yángé",
        wordChips = listOf("对这次:duìzhècì", "客户:Kèhù", "设计的:shèjìde", "严格:yángé", "细节要求:xìjiéyāoqiú", "非常:fēicháng"),
        correctAnswer = "客户,对这次,设计的,细节要求,非常,严格",
        illustrationRes = 0,
        audioToSpeak = "客户对这次设计的细节要求非常严格。"
    ),
    Exercise(
        id = "u42_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berkat usaha bersama, laporan kuartal selesai tepat waktu dengan kualitas tinggi.",
        targetHanzi = "在大家共同 努力下 季度报告 按时 高质量 完成了",
        targetPinyin = "Zàidàjiāgòngtóng nǔlìxià jìdùbàogào ànshí gāozhìliàng wánchéngle",
        wordChips = listOf("在大家共同:Zàidàjiāgòngtóng", "按时:ànshí", "努力下:nǔlìxià", "季度报告:jìdùbàogào", "完成了:wánchéngle", "高质量:gāozhìliàng"),
        correctAnswer = "在大家共同,努力下,季度报告,按时,高质量,完成了",
        audioToSpeak = "在大家共同努力下季度报告按时高质量完成了。"
    )
)
