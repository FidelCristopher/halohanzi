package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 53 - Stage 2: Hanya Jika, Asalkan & Hanya Bisa
 * Kosakata: 只有 (zhǐyǒu), 只要 (zhǐyào), 只能 (zhǐnéng)
 */

val bab53Stage2Part1Exercises = listOf(
    Exercise(
        id = "u53_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只要坚持努力就会成功",
        targetPinyin = "Zhǐyào jiānchí nǔlì jiùhuì chénggōng",
        targetTranslation = "Asalkan tekun berusaha pasti akan berhasil.",
        dialogueSpeakerText = "外面下大雨我们只能改天去",
        dialogueSpeakerPinyin = "Wàimiàn xiàdàyǔ wǒmen zhǐnéng gǎitiānqù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("坚持:jiānchí", "就会:jiùhuì", "成功:chénggōng", "努力:nǔlì", "只要:Zhǐyào"),
        correctAnswer = "只要,坚持,努力,就会,成功",
        audioToSpeak = "只要坚持努力就会成功。"
    ),
    Exercise(
        id = "u53_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面下大雨我们只能改天去",
        targetPinyin = "Wàimiàn xiàdàyǔ wǒmen zhǐnéng gǎitiānqù",
        targetTranslation = "Di luar hujan deras, kami hanya bisa pergi lain hari.",
        dialogueSpeakerText = "只要坚持努力就会成功",
        dialogueSpeakerPinyin = "Zhǐyào jiānchí nǔlì jiùhuì chénggōng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下大雨:xiàdàyǔ", "改天去:gǎitiānqù", "只能:zhǐnéng", "外面:Wàimiàn", "我们:wǒmen"),
        correctAnswer = "外面,下大雨,我们,只能,改天去",
        audioToSpeak = "外面下大雨我们只能改天去。"
    ),
    Exercise(
        id = "u53_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只要坚持努力就会成功",
        targetPinyin = "Zhǐyào jiānchí nǔlì jiùhuì chénggōng",
        targetTranslation = "Asalkan tekun berusaha pasti akan berhasil.",
        sentenceWithBlank = "____ 坚持 努力 就会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只要:Zhǐyào", "成功:chénggōng", "坚持:jiānchí", "就会:jiùhuì"),
        correctAnswer = "只要,成功",
        audioToSpeak = "只要坚持努力就会成功。"
    ),
    Exercise(
        id = "u53_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面下大雨我们只能改天去",
        targetPinyin = "Wàimiàn xiàdàyǔ wǒmen zhǐnéng gǎitiānqù",
        targetTranslation = "Di luar hujan deras, kami hanya bisa pergi lain hari.",
        sentenceWithBlank = "____ 下大雨 我们 只能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "改天去:gǎitiānqù", "下大雨:xiàdàyǔ", "只能:zhǐnéng"),
        correctAnswer = "外面,改天去",
        audioToSpeak = "外面下大雨我们只能改天去。"
    ),
    Exercise(
        id = "u53_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只有",
        targetPinyin = "zhǐyǒu",
        targetTranslation = "hanya jika",
        correctAnswer = "hanya jika",
        audioToSpeak = "只有",
        pictureOptions = listOf(
            PictureOption("u53_s2_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u53_s2_p1_p1_1", "hanya jika", "", R.drawable.art_two_friends, true),
            PictureOption("u53_s2_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u53_s2_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u53_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只要",
        targetPinyin = "zhǐyào",
        targetTranslation = "asalkan",
        correctAnswer = "asalkan",
        audioToSpeak = "只要",
        pictureOptions = listOf(
            PictureOption("u53_s2_p1_p2_1", "asalkan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u53_s2_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u53_s2_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u53_s2_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u53_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s2_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u53_s2_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s2_p1_q3_pc1_opt4", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s2_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u53_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s2_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u53_s2_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u53_s2_p1_q3_pc2_opt4", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s2_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u53_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p1_q3_1", "只有", "zhǐyǒu", "hanya jika"),
            MatchPairItem("u53_s2_p1_q3_2", "只要", "zhǐyào", "asalkan"),
            MatchPairItem("u53_s2_p1_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s2_p1_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya jika",
        sentenceWithBlank = "只有 (________)",
        targetHanzi = "只有",
        targetPinyin = "zhǐyǒu",
        correctAnswer = "zhiyou",
        keyboardKeys = listOf("z", "h", "i", "y", "o", "u", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "只有"
    ),
    Exercise(
        id = "u53_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asalkan",
        sentenceWithBlank = "只要 (________)",
        targetHanzi = "只要",
        targetPinyin = "zhǐyào",
        correctAnswer = "zhiyao",
        keyboardKeys = listOf("z", "h", "i", "y", "a", "o", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "只要"
    ),
    Exercise(
        id = "u53_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 坚持 努力 就会 成功",
        targetPinyin = "Zhǐyào jiānchí nǔlì jiùhuì chénggōng",
        targetTranslation = "Asalkan tekun berusaha pasti akan berhasil.",
        options = listOf(
            "Asalkan tekun berusaha pasti akan berhasil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asalkan tekun berusaha pasti akan berhasil.",
        audioToSpeak = "只要坚持努力就会成功。"
    ),
    Exercise(
        id = "u53_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 下大雨 我们 只能 改天去",
        targetPinyin = "Wàimiàn xiàdàyǔ wǒmen zhǐnéng gǎitiānqù",
        targetTranslation = "Di luar hujan deras, kami hanya bisa pergi lain hari.",
        options = listOf(
            "Di luar hujan deras, kami hanya bisa pergi lain hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar hujan deras, kami hanya bisa pergi lain hari.",
        audioToSpeak = "外面下大雨我们只能改天去。"
    ),
    Exercise(
        id = "u53_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只要 坚持 努力 就会 成功",
        targetPinyin = "Zhǐyào jiānchí nǔlì jiùhuì chénggōng",
        targetTranslation = "Asalkan tekun berusaha pasti akan berhasil.",
        sentenceWithBlank = "Arti dari 「只有」 adalah ________.",
        options = listOf("tidak hanya", "makin bertambah", "bahkan", "hanya jika"),
        correctAnswer = "hanya jika",
        audioToSpeak = "只要坚持努力就会成功。"
    ),
    Exercise(
        id = "u53_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asalkan tekun berusaha pasti akan berhasil.",
        targetHanzi = "只要 坚持 努力 就会 成功",
        targetPinyin = "Zhǐyào jiānchí nǔlì jiùhuì chénggōng",
        wordChips = listOf("坚持:jiānchí", "就会:jiùhuì", "成功:chénggōng", "努力:nǔlì", "只要:Zhǐyào"),
        correctAnswer = "只要,坚持,努力,就会,成功",
        illustrationRes = 0,
        audioToSpeak = "只要坚持努力就会成功。"
    ),
    Exercise(
        id = "u53_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar hujan deras, kami hanya bisa pergi lain hari.",
        targetHanzi = "外面 下大雨 我们 只能 改天去",
        targetPinyin = "Wàimiàn xiàdàyǔ wǒmen zhǐnéng gǎitiānqù",
        wordChips = listOf("下大雨:xiàdàyǔ", "改天去:gǎitiānqù", "只能:zhǐnéng", "外面:Wàimiàn", "我们:wǒmen"),
        correctAnswer = "外面,下大雨,我们,只能,改天去",
        audioToSpeak = "外面下大雨我们只能改天去。"
    )
)

val bab53Stage2Part2Exercises = listOf(
    Exercise(
        id = "u53_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只要",
        targetPinyin = "zhǐyào",
        targetTranslation = "asalkan",
        correctAnswer = "asalkan",
        audioToSpeak = "只要",
        pictureOptions = listOf(
            PictureOption("u53_s2_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u53_s2_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u53_s2_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u53_s2_p2_p1_1", "asalkan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u53_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只能",
        targetPinyin = "zhǐnéng",
        targetTranslation = "hanya bisa",
        correctAnswer = "hanya bisa",
        audioToSpeak = "只能",
        pictureOptions = listOf(
            PictureOption("u53_s2_p2_p2_1", "hanya bisa", "", R.drawable.art_edu_study, true),
            PictureOption("u53_s2_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u53_s2_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u53_s2_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u53_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s2_p2_q3_pc1_opt3", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s2_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u53_s2_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u53_s2_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u53_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s2_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u53_s2_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u53_s2_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u53_s2_p2_q3_pc2_opt3", "bahkan / serta", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u53_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p2_q3_1", "只要", "zhǐyào", "asalkan"),
            MatchPairItem("u53_s2_p2_q3_2", "只能", "zhǐnéng", "hanya bisa"),
            MatchPairItem("u53_s2_p2_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s2_p2_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asalkan",
        sentenceWithBlank = "只要 (________)",
        targetHanzi = "只要",
        targetPinyin = "zhǐyào",
        correctAnswer = "zhiyao",
        keyboardKeys = listOf("z", "h", "i", "y", "a", "o", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "只要"
    ),
    Exercise(
        id = "u53_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya bisa",
        sentenceWithBlank = "只能 (________)",
        targetHanzi = "只能",
        targetPinyin = "zhǐnéng",
        correctAnswer = "zhineng",
        keyboardKeys = listOf("z", "h", "i", "n", "e", "g", "a", "o", "u", "b", "d", "j"),
        audioToSpeak = "只能"
    ),
    Exercise(
        id = "u53_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只有自己 真正动手 实践才能 彻底掌握 这项 技能",
        targetPinyin = "Zhǐyǒuzìjǐ zhēnzhèngdòngshǒu shíjiàncáinéng chèdǐzhǎngwò zhèxiàng jìnéng",
        targetTranslation = "Hanya jika benar-benar praktik langsung baru bisa menguasai keterampilan ini sepenuhnya.",
        options = listOf(
            "Hanya jika benar-benar praktik langsung baru bisa menguasai keterampilan ini sepenuhnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hanya jika benar-benar praktik langsung baru bisa menguasai keterampilan ini sepenuhnya.",
        audioToSpeak = "只有自己真正动手实践才能彻底掌握这项技能。"
    ),
    Exercise(
        id = "u53_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要天气 放晴我们 周末就带 帐篷去 郊外 露营",
        targetPinyin = "Zhǐyàotiānqì fàngqíngwǒmen zhōumòjiùdài zhàngpengqù jiāowài lùyíng",
        targetTranslation = "Asalkan cuaca cerah, akhir pekan kita bawa tenda berkemah ke pinggiran kota.",
        options = listOf(
            "Asalkan cuaca cerah, akhir pekan kita bawa tenda berkemah ke pinggiran kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asalkan cuaca cerah, akhir pekan kita bawa tenda berkemah ke pinggiran kota.",
        audioToSpeak = "只要天气放晴我们周末就带帐篷去郊外露营。"
    ),
    Exercise(
        id = "u53_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只有自己 真正动手 实践才能 彻底掌握 这项 技能",
        targetPinyin = "Zhǐyǒuzìjǐ zhēnzhèngdòngshǒu shíjiàncáinéng chèdǐzhǎngwò zhèxiàng jìnéng",
        targetTranslation = "Hanya jika benar-benar praktik langsung baru bisa menguasai keterampilan ini sepenuhnya.",
        sentenceWithBlank = "Arti dari 「只要」 adalah ________.",
        options = listOf("bahkan", "makin bertambah", "asalkan", "tidak hanya"),
        correctAnswer = "asalkan",
        audioToSpeak = "只有自己真正动手实践才能彻底掌握这项技能。"
    ),
    Exercise(
        id = "u53_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya jika benar-benar praktik langsung baru bisa menguasai keterampilan ini sepenuhnya.",
        targetHanzi = "只有自己 真正动手 实践才能 彻底掌握 这项 技能",
        targetPinyin = "Zhǐyǒuzìjǐ zhēnzhèngdòngshǒu shíjiàncáinéng chèdǐzhǎngwò zhèxiàng jìnéng",
        wordChips = listOf("技能:jìnéng", "只有自己:Zhǐyǒuzìjǐ", "彻底掌握:chèdǐzhǎngwò", "实践才能:shíjiàncáinéng", "真正动手:zhēnzhèngdòngshǒu", "这项:zhèxiàng"),
        correctAnswer = "只有自己,真正动手,实践才能,彻底掌握,这项,技能",
        illustrationRes = 0,
        audioToSpeak = "只有自己真正动手实践才能彻底掌握这项技能。"
    ),
    Exercise(
        id = "u53_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Asalkan cuaca cerah, akhir pekan kita bawa tenda berkemah ke pinggiran kota.",
        targetHanzi = "只要天气 放晴我们 周末就带 帐篷去 郊外 露营",
        targetPinyin = "Zhǐyàotiānqì fàngqíngwǒmen zhōumòjiùdài zhàngpengqù jiāowài lùyíng",
        wordChips = listOf("露营:lùyíng", "只要天气:Zhǐyàotiānqì", "放晴我们:fàngqíngwǒmen", "帐篷去:zhàngpengqù", "周末就带:zhōumòjiùdài", "郊外:jiāowài"),
        correctAnswer = "只要天气,放晴我们,周末就带,帐篷去,郊外,露营",
        audioToSpeak = "只要天气放晴我们周末就带帐篷去郊外露营。"
    )
)
