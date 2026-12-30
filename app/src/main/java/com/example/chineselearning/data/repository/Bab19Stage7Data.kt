package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 19 - Stage 7: Mencuci & Toilet
 * Kosakata: 洗 (xǐ), 洗手间 (xǐshǒujiān)
 */

val bab19Stage7Part1Exercises = listOf(
    Exercise(
        id = "u19_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "苹果已经洗干净了",
        targetPinyin = "Píngguǒ yǐjīng xǐ gānjìng le",
        targetTranslation = "Apelnya sudah dicuci bersih.",
        dialogueSpeakerText = "请问洗手间在哪边",
        dialogueSpeakerPinyin = "Qǐngwèn xǐshǒujiān zài nǎbiān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "干净:gānjìng", "洗:xǐ", "苹果:Píngguǒ", "已经:yǐjīng"),
        correctAnswer = "苹果,已经,洗,干净,了",
        audioToSpeak = "苹果已经洗干净了。"
    ),
    Exercise(
        id = "u19_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问洗手间在哪边",
        targetPinyin = "Qǐngwèn xǐshǒujiān zài nǎbiān",
        targetTranslation = "Permisi, toilet ada di sebelah mana?",
        dialogueSpeakerText = "苹果已经洗干净了",
        dialogueSpeakerPinyin = "Píngguǒ yǐjīng xǐ gānjìng le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "洗手间:xǐshǒujiān", "请问:Qǐngwèn", "哪边:nǎbiān"),
        correctAnswer = "请问,洗手间,在,哪边",
        audioToSpeak = "请问洗手间在哪边。"
    ),
    Exercise(
        id = "u19_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "苹果已经洗干净了",
        targetPinyin = "Píngguǒ yǐjīng xǐ gānjìng le",
        targetTranslation = "Apelnya sudah dicuci bersih.",
        sentenceWithBlank = "____ 已经 洗 干净 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("苹果:Píngguǒ", "了:le", "干净:gānjìng", "洗:xǐ"),
        correctAnswer = "苹果,了",
        audioToSpeak = "苹果已经洗干净了。"
    ),
    Exercise(
        id = "u19_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问洗手间在哪边",
        targetPinyin = "Qǐngwèn xǐshǒujiān zài nǎbiān",
        targetTranslation = "Permisi, toilet ada di sebelah mana?",
        sentenceWithBlank = "____ 洗手间 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "哪边:nǎbiān", "在:zài", "洗手间:xǐshǒujiān"),
        correctAnswer = "请问,哪边",
        audioToSpeak = "请问洗手间在哪边。"
    ),
    Exercise(
        id = "u19_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗",
        targetPinyin = "xǐ",
        targetTranslation = "mencuci",
        correctAnswer = "mencuci",
        audioToSpeak = "洗",
        pictureOptions = listOf(
            PictureOption("u19_s7_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u19_s7_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u19_s7_p1_p1_1", "mencuci", "", R.drawable.art_clean_bath, true),
            PictureOption("u19_s7_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u19_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗手间",
        targetPinyin = "xǐshǒujiān",
        targetTranslation = "toilet / kamar kecil",
        correctAnswer = "toilet / kamar kecil",
        audioToSpeak = "洗手间",
        pictureOptions = listOf(
            PictureOption("u19_s7_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u19_s7_p1_p2_1", "toilet / kamar kecil", "", R.drawable.art_fam_room, true),
            PictureOption("u19_s7_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u19_s7_p1_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u19_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s7_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u19_s7_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u19_s7_p1_q3_pc1_opt1", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s7_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u19_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s7_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u19_s7_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u19_s7_p1_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u19_s7_p1_q3_pc2_opt3", "memesan (makanan)", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u19_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s7_p1_q3_1", "洗", "xǐ", "mencuci"),
            MatchPairItem("u19_s7_p1_q3_2", "洗手间", "xǐshǒujiān", "toilet / kamar kecil"),
            MatchPairItem("u19_s7_p1_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s7_p1_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencuci",
        sentenceWithBlank = "洗 (________)",
        targetHanzi = "洗",
        targetPinyin = "xǐ",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "洗"
    ),
    Exercise(
        id = "u19_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toilet / kamar kecil",
        sentenceWithBlank = "洗手间 (________)",
        targetHanzi = "洗手间",
        targetPinyin = "xǐshǒujiān",
        correctAnswer = "xishoujian",
        keyboardKeys = listOf("x", "i", "s", "h", "o", "u", "j", "a", "n", "e", "b", "d"),
        audioToSpeak = "洗手间"
    ),
    Exercise(
        id = "u19_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "苹果 已经 洗 干净 了",
        targetPinyin = "Píngguǒ yǐjīng xǐ gānjìng le",
        targetTranslation = "Apelnya sudah dicuci bersih.",
        options = listOf(
            "Apelnya sudah dicuci bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apelnya sudah dicuci bersih.",
        audioToSpeak = "苹果已经洗干净了。"
    ),
    Exercise(
        id = "u19_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 洗手间 在 哪边",
        targetPinyin = "Qǐngwèn xǐshǒujiān zài nǎbiān",
        targetTranslation = "Permisi, toilet ada di sebelah mana?",
        options = listOf(
            "Permisi, toilet ada di sebelah mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, toilet ada di sebelah mana?",
        audioToSpeak = "请问洗手间在哪边。"
    ),
    Exercise(
        id = "u19_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "苹果 已经 洗 干净 了",
        targetPinyin = "Píngguǒ yǐjīng xǐ gānjìng le",
        targetTranslation = "Apelnya sudah dicuci bersih.",
        sentenceWithBlank = "Arti dari 「洗」 adalah ________.",
        options = listOf("rumah makan", "memesan (makanan)", "mencuci", "daging"),
        correctAnswer = "mencuci",
        audioToSpeak = "苹果已经洗干净了。"
    ),
    Exercise(
        id = "u19_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apelnya sudah dicuci bersih.",
        targetHanzi = "苹果 已经 洗 干净 了",
        targetPinyin = "Píngguǒ yǐjīng xǐ gānjìng le",
        wordChips = listOf("了:le", "干净:gānjìng", "洗:xǐ", "苹果:Píngguǒ", "已经:yǐjīng"),
        correctAnswer = "苹果,已经,洗,干净,了",
        illustrationRes = 0,
        audioToSpeak = "苹果已经洗干净了。"
    ),
    Exercise(
        id = "u19_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, toilet ada di sebelah mana?",
        targetHanzi = "请问 洗手间 在 哪边",
        targetPinyin = "Qǐngwèn xǐshǒujiān zài nǎbiān",
        wordChips = listOf("在:zài", "洗手间:xǐshǒujiān", "请问:Qǐngwèn", "哪边:nǎbiān"),
        correctAnswer = "请问,洗手间,在,哪边",
        audioToSpeak = "请问洗手间在哪边。"
    )
)

val bab19Stage7Part2Exercises = listOf(
    Exercise(
        id = "u19_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗",
        targetPinyin = "xǐ",
        targetTranslation = "mencuci",
        correctAnswer = "mencuci",
        audioToSpeak = "洗",
        pictureOptions = listOf(
            PictureOption("u19_s7_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u19_s7_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u19_s7_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u19_s7_p2_p1_1", "mencuci", "", R.drawable.art_clean_bath, true)
        )
    ),
    Exercise(
        id = "u19_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗手间",
        targetPinyin = "xǐshǒujiān",
        targetTranslation = "toilet / kamar kecil",
        correctAnswer = "toilet / kamar kecil",
        audioToSpeak = "洗手间",
        pictureOptions = listOf(
            PictureOption("u19_s7_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u19_s7_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u19_s7_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u19_s7_p2_p2_1", "toilet / kamar kecil", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u19_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s7_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u19_s7_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u19_s7_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u19_s7_p2_q3_pc1_opt1", "rumah makan / restoran", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u19_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s7_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u19_s7_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u19_s7_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u19_s7_p2_q3_pc2_opt1", "memesan (makanan)", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u19_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s7_p2_q3_1", "洗", "xǐ", "mencuci"),
            MatchPairItem("u19_s7_p2_q3_2", "洗手间", "xǐshǒujiān", "toilet / kamar kecil"),
            MatchPairItem("u19_s7_p2_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s7_p2_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencuci",
        sentenceWithBlank = "洗 (________)",
        targetHanzi = "洗",
        targetPinyin = "xǐ",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "洗"
    ),
    Exercise(
        id = "u19_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toilet / kamar kecil",
        sentenceWithBlank = "洗手间 (________)",
        targetHanzi = "洗手间",
        targetPinyin = "xǐshǒujiān",
        correctAnswer = "xishoujian",
        keyboardKeys = listOf("x", "i", "s", "h", "o", "u", "j", "a", "n", "e", "b", "d"),
        audioToSpeak = "洗手间"
    ),
    Exercise(
        id = "u19_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭 后我 帮 妈妈 一起 洗碗",
        targetPinyin = "Wǎnfàn hòuwǒ bāng māma yìqǐ xǐwǎn",
        targetTranslation = "Setelah makan malam saya membantu ibu mencuci piring.",
        options = listOf(
            "Setelah makan malam saya membantu ibu mencuci piring.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah makan malam saya membantu ibu mencuci piring.",
        audioToSpeak = "晚饭后我帮妈妈一起洗碗。"
    ),
    Exercise(
        id = "u19_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭馆 的 洗手间 就在 二楼 左边",
        targetPinyin = "Fànguǎn de xǐshǒujiān jiùzài èrlóu zuǒbiān",
        targetTranslation = "Toilet rumah makan tepat ada di lantai dua sebelah kiri.",
        options = listOf(
            "Toilet rumah makan tepat ada di lantai dua sebelah kiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toilet rumah makan tepat ada di lantai dua sebelah kiri.",
        audioToSpeak = "饭馆的洗手间就在二楼左边。"
    ),
    Exercise(
        id = "u19_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚饭 后我 帮 妈妈 一起 洗碗",
        targetPinyin = "Wǎnfàn hòuwǒ bāng māma yìqǐ xǐwǎn",
        targetTranslation = "Setelah makan malam saya membantu ibu mencuci piring.",
        sentenceWithBlank = "Setelah makan malam saya membantu ibu ________ piring.",
        options = listOf("mencuci", "memesan (makanan)", "rumah makan", "daging"),
        correctAnswer = "mencuci",
        audioToSpeak = "晚饭后我帮妈妈一起洗碗。"
    ),
    Exercise(
        id = "u19_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan malam saya membantu ibu mencuci piring.",
        targetHanzi = "晚饭 后我 帮 妈妈 一起 洗碗",
        targetPinyin = "Wǎnfàn hòuwǒ bāng māma yìqǐ xǐwǎn",
        wordChips = listOf("妈妈:māma", "洗碗:xǐwǎn", "晚饭:Wǎnfàn", "后我:hòuwǒ", "一起:yìqǐ", "帮:bāng"),
        correctAnswer = "晚饭,后我,帮,妈妈,一起,洗碗",
        illustrationRes = 0,
        audioToSpeak = "晚饭后我帮妈妈一起洗碗。"
    ),
    Exercise(
        id = "u19_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toilet rumah makan tepat ada di lantai dua sebelah kiri.",
        targetHanzi = "饭馆 的 洗手间 就在 二楼 左边",
        targetPinyin = "Fànguǎn de xǐshǒujiān jiùzài èrlóu zuǒbiān",
        wordChips = listOf("洗手间:xǐshǒujiān", "二楼:èrlóu", "就在:jiùzài", "的:de", "饭馆:Fànguǎn", "左边:zuǒbiān"),
        correctAnswer = "饭馆,的,洗手间,就在,二楼,左边",
        audioToSpeak = "饭馆的洗手间就在二楼左边。"
    )
)
