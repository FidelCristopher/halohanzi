package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 6: Maaf & Tidak Apa-apa
 * Kosakata: 对不起 (duìbuqǐ), 没关系 (méi guānxi)
 */

val bab15Stage6Part1Exercises = listOf(
    Exercise(
        id = "u15_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "对不起我来晚了",
        targetPinyin = "Duìbuqǐ wǒ lái wǎn le",
        targetTranslation = "Maaf saya datang terlambat.",
        dialogueSpeakerText = "没关系我也刚到",
        dialogueSpeakerPinyin = "Méiguānxi wǒ yě gāng dào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "对不起:Duìbuqǐ", "晚:wǎn", "我:wǒ", "来:lái"),
        correctAnswer = "对不起,我,来,晚,了",
        audioToSpeak = "对不起我来晚了。"
    ),
    Exercise(
        id = "u15_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "没关系我也刚到",
        targetPinyin = "Méiguānxi wǒ yě gāng dào",
        targetTranslation = "Tidak apa-apa, saya juga baru tiba.",
        dialogueSpeakerText = "对不起我来晚了",
        dialogueSpeakerPinyin = "Duìbuqǐ wǒ lái wǎn le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "也:yě", "没关系:Méiguānxi", "到:dào", "刚:gāng"),
        correctAnswer = "没关系,我,也,刚,到",
        audioToSpeak = "没关系我也刚到。"
    ),
    Exercise(
        id = "u15_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "对不起我来晚了",
        targetPinyin = "Duìbuqǐ wǒ lái wǎn le",
        targetTranslation = "Maaf saya datang terlambat.",
        sentenceWithBlank = "____ 我 来 晚 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("对不起:Duìbuqǐ", "了:le", "晚:wǎn", "我:wǒ"),
        correctAnswer = "对不起,了",
        audioToSpeak = "对不起我来晚了。"
    ),
    Exercise(
        id = "u15_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "没关系我也刚到",
        targetPinyin = "Méiguānxi wǒ yě gāng dào",
        targetTranslation = "Tidak apa-apa, saya juga baru tiba.",
        sentenceWithBlank = "____ 我 也 刚 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("没关系:Méiguānxi", "到:dào", "我:wǒ", "也:yě"),
        correctAnswer = "没关系,到",
        audioToSpeak = "没关系我也刚到。"
    ),
    Exercise(
        id = "u15_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对不起",
        targetPinyin = "duìbuqǐ",
        targetTranslation = "maaf",
        correctAnswer = "maaf",
        audioToSpeak = "对不起",
        pictureOptions = listOf(
            PictureOption("u15_s6_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u15_s6_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u15_s6_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u15_s6_p1_p1_1", "maaf", "", R.drawable.art_expr_oops_sorry, true)
        )
    ),
    Exercise(
        id = "u15_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没关系",
        targetPinyin = "méi guānxi",
        targetTranslation = "tidak apa-apa",
        correctAnswer = "tidak apa-apa",
        audioToSpeak = "没关系",
        pictureOptions = listOf(
            PictureOption("u15_s6_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u15_s6_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u15_s6_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u15_s6_p1_p2_1", "tidak apa-apa", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u15_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s6_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u15_s6_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u15_s6_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u15_s6_p1_q3_pc1_opt4", "telepon", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u15_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s6_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u15_s6_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u15_s6_p1_q3_pc2_opt3", "ponsel / HP", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s6_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u15_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s6_p1_q3_1", "对不起", "duìbuqǐ", "maaf"),
            MatchPairItem("u15_s6_p1_q3_2", "没关系", "méi guānxi", "tidak apa-apa"),
            MatchPairItem("u15_s6_p1_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s6_p1_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maaf",
        sentenceWithBlank = "对不起 (________)",
        targetHanzi = "对不起",
        targetPinyin = "duìbuqǐ",
        correctAnswer = "duibuqi",
        keyboardKeys = listOf("d", "u", "i", "b", "q", "a", "e", "o", "g", "h", "j", "l"),
        audioToSpeak = "对不起"
    ),
    Exercise(
        id = "u15_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak apa-apa",
        sentenceWithBlank = "没关系 (________)",
        targetHanzi = "没关系",
        targetPinyin = "méi guānxi",
        correctAnswer = "meiguanxi",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "x", "o", "b", "d", "h"),
        audioToSpeak = "没关系"
    ),
    Exercise(
        id = "u15_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对不起 我 来 晚 了",
        targetPinyin = "Duìbuqǐ wǒ lái wǎn le",
        targetTranslation = "Maaf saya datang terlambat.",
        options = listOf(
            "Maaf saya datang terlambat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Maaf saya datang terlambat.",
        audioToSpeak = "对不起我来晚了。"
    ),
    Exercise(
        id = "u15_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没关系 我 也 刚 到",
        targetPinyin = "Méiguānxi wǒ yě gāng dào",
        targetTranslation = "Tidak apa-apa, saya juga baru tiba.",
        options = listOf(
            "Tidak apa-apa, saya juga baru tiba.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak apa-apa, saya juga baru tiba.",
        audioToSpeak = "没关系我也刚到。"
    ),
    Exercise(
        id = "u15_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "对不起 我 来 晚 了",
        targetPinyin = "Duìbuqǐ wǒ lái wǎn le",
        targetTranslation = "Maaf saya datang terlambat.",
        sentenceWithBlank = "________ saya datang terlambat.",
        options = listOf("maaf", "halo (saat menelepon)", "ponsel", "telepon"),
        correctAnswer = "maaf",
        audioToSpeak = "对不起我来晚了。"
    ),
    Exercise(
        id = "u15_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf saya datang terlambat.",
        targetHanzi = "对不起 我 来 晚 了",
        targetPinyin = "Duìbuqǐ wǒ lái wǎn le",
        wordChips = listOf("了:le", "对不起:Duìbuqǐ", "晚:wǎn", "我:wǒ", "来:lái"),
        correctAnswer = "对不起,我,来,晚,了",
        illustrationRes = 0,
        audioToSpeak = "对不起我来晚了。"
    ),
    Exercise(
        id = "u15_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidak apa-apa, saya juga baru tiba.",
        targetHanzi = "没关系 我 也 刚 到",
        targetPinyin = "Méiguānxi wǒ yě gāng dào",
        wordChips = listOf("我:wǒ", "也:yě", "没关系:Méiguānxi", "到:dào", "刚:gāng"),
        correctAnswer = "没关系,我,也,刚,到",
        audioToSpeak = "没关系我也刚到。"
    )
)

val bab15Stage6Part2Exercises = listOf(
    Exercise(
        id = "u15_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对不起",
        targetPinyin = "duìbuqǐ",
        targetTranslation = "maaf",
        correctAnswer = "maaf",
        audioToSpeak = "对不起",
        pictureOptions = listOf(
            PictureOption("u15_s6_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u15_s6_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u15_s6_p2_p1_1", "maaf", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u15_s6_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u15_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没关系",
        targetPinyin = "méi guānxi",
        targetTranslation = "tidak apa-apa",
        correctAnswer = "tidak apa-apa",
        audioToSpeak = "没关系",
        pictureOptions = listOf(
            PictureOption("u15_s6_p2_p2_1", "tidak apa-apa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u15_s6_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u15_s6_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u15_s6_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u15_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s6_p2_q3_pc1_opt1", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s6_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u15_s6_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u15_s6_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u15_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s6_p2_q3_pc2_opt3", "ponsel / HP", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s6_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u15_s6_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u15_s6_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u15_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s6_p2_q3_1", "对不起", "duìbuqǐ", "maaf"),
            MatchPairItem("u15_s6_p2_q3_2", "没关系", "méi guānxi", "tidak apa-apa"),
            MatchPairItem("u15_s6_p2_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s6_p2_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maaf",
        sentenceWithBlank = "对不起 (________)",
        targetHanzi = "对不起",
        targetPinyin = "duìbuqǐ",
        correctAnswer = "duibuqi",
        keyboardKeys = listOf("d", "u", "i", "b", "q", "a", "e", "o", "g", "h", "j", "l"),
        audioToSpeak = "对不起"
    ),
    Exercise(
        id = "u15_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak apa-apa",
        sentenceWithBlank = "没关系 (________)",
        targetHanzi = "没关系",
        targetPinyin = "méi guānxi",
        correctAnswer = "meiguanxi",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "x", "o", "b", "d", "h"),
        audioToSpeak = "没关系"
    ),
    Exercise(
        id = "u15_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对不起 刚才没 听清 请再 说 一遍",
        targetPinyin = "Duìbuqǐ gāngcáiméi tīngqīng qǐngzài shuō yíbiàn",
        targetTranslation = "Maaf barusan kurang jelas, tolong ulangi sekali lagi.",
        options = listOf(
            "Maaf barusan kurang jelas, tolong ulangi sekali lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Maaf barusan kurang jelas, tolong ulangi sekali lagi.",
        audioToSpeak = "对不起刚才没听清请再说一遍。"
    ),
    Exercise(
        id = "u15_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没关系 小事 一件 别放 在 心上",
        targetPinyin = "Méiguānxi xiǎoshì yíjiàn biéfàng zài xīnshàng",
        targetTranslation = "Tidak apa-apa, hal kecil saja, jangan dipikirkan.",
        options = listOf(
            "Tidak apa-apa, hal kecil saja, jangan dipikirkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak apa-apa, hal kecil saja, jangan dipikirkan.",
        audioToSpeak = "没关系小事一件别放在心上。"
    ),
    Exercise(
        id = "u15_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "对不起 刚才没 听清 请再 说 一遍",
        targetPinyin = "Duìbuqǐ gāngcáiméi tīngqīng qǐngzài shuō yíbiàn",
        targetTranslation = "Maaf barusan kurang jelas, tolong ulangi sekali lagi.",
        sentenceWithBlank = "________ barusan kurang jelas, tolong ulangi sekali lagi.",
        options = listOf("ponsel", "maaf", "halo (saat menelepon)", "telepon"),
        correctAnswer = "maaf",
        audioToSpeak = "对不起刚才没听清请再说一遍。"
    ),
    Exercise(
        id = "u15_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf barusan kurang jelas, tolong ulangi sekali lagi.",
        targetHanzi = "对不起 刚才没 听清 请再 说 一遍",
        targetPinyin = "Duìbuqǐ gāngcáiméi tīngqīng qǐngzài shuō yíbiàn",
        wordChips = listOf("听清:tīngqīng", "一遍:yíbiàn", "对不起:Duìbuqǐ", "请再:qǐngzài", "刚才没:gāngcáiméi", "说:shuō"),
        correctAnswer = "对不起,刚才没,听清,请再,说,一遍",
        illustrationRes = 0,
        audioToSpeak = "对不起刚才没听清请再说一遍。"
    ),
    Exercise(
        id = "u15_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidak apa-apa, hal kecil saja, jangan dipikirkan.",
        targetHanzi = "没关系 小事 一件 别放 在 心上",
        targetPinyin = "Méiguānxi xiǎoshì yíjiàn biéfàng zài xīnshàng",
        wordChips = listOf("没关系:Méiguānxi", "别放:biéfàng", "在:zài", "一件:yíjiàn", "小事:xiǎoshì", "心上:xīnshàng"),
        correctAnswer = "没关系,小事,一件,别放,在,心上",
        audioToSpeak = "没关系小事一件别放在心上。"
    )
)
