package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 2: Halo (Telepon) & Berbicara
 * Kosakata: 喂 (wèi), 说话 (shuōhuà)
 */

val bab15Stage2Part1Exercises = listOf(
    Exercise(
        id = "u15_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "喂请问您是哪位",
        targetPinyin = "Wèi qǐngwèn nín shì nǎwèi",
        targetTranslation = "Halo, permisi ini dengan siapa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("哪位:nǎwèi", "请问:qǐngwèn", "是:shì", "您:nín", "喂:Wèi"),
        correctAnswer = "喂,请问,您,是,哪位",
        audioToSpeak = "喂请问您是哪位。"
    ),
    Exercise(
        id = "u15_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他说话很温柔",
        targetPinyin = "Tā shuōhuà hěn wēnróu",
        targetTranslation = "Cara bicaranya sangat lembut.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "温柔:wēnróu", "很:hěn", "说话:shuōhuà"),
        correctAnswer = "他,说话,很,温柔",
        audioToSpeak = "他说话很温柔。"
    ),
    Exercise(
        id = "u15_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "喂请问您是哪位",
        targetPinyin = "Wèi qǐngwèn nín shì nǎwèi",
        targetTranslation = "Halo, permisi ini dengan siapa?",
        sentenceWithBlank = "____ 请问 您 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("喂:Wèi", "哪位:nǎwèi", "请问:qǐngwèn", "是:shì"),
        correctAnswer = "喂,哪位",
        audioToSpeak = "喂请问您是哪位。"
    ),
    Exercise(
        id = "u15_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他说话很温柔",
        targetPinyin = "Tā shuōhuà hěn wēnróu",
        targetTranslation = "Cara bicaranya sangat lembut.",
        sentenceWithBlank = "____ 说话 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "温柔:wēnróu", "很:hěn", "说话:shuōhuà"),
        correctAnswer = "他,温柔",
        audioToSpeak = "他说话很温柔。"
    ),
    Exercise(
        id = "u15_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        targetTranslation = "halo (saat menelepon)",
        correctAnswer = "halo (saat menelepon)",
        audioToSpeak = "喂",
        pictureOptions = listOf(
            PictureOption("u15_s2_p1_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u15_s2_p1_p1_1", "halo (saat menelepon)", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u15_s2_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u15_s2_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u15_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说话",
        targetPinyin = "shuōhuà",
        targetTranslation = "berbicara",
        correctAnswer = "berbicara",
        audioToSpeak = "说话",
        pictureOptions = listOf(
            PictureOption("u15_s2_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u15_s2_p1_p2_1", "berbicara", "", R.drawable.art_body_mouth, true),
            PictureOption("u15_s2_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u15_s2_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u15_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s2_p1_q3_pc1_opt1", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s2_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u15_s2_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u15_s2_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u15_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s2_p1_q3_pc2_opt3", "ponsel / HP", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s2_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u15_s2_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u15_s2_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u15_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s2_p1_q3_1", "喂", "wèi", "halo (saat menelepon)"),
            MatchPairItem("u15_s2_p1_q3_2", "说话", "shuōhuà", "berbicara"),
            MatchPairItem("u15_s2_p1_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s2_p1_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halo (saat menelepon)",
        sentenceWithBlank = "喂 (________)",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "喂"
    ),
    Exercise(
        id = "u15_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara",
        sentenceWithBlank = "说话 (________)",
        targetHanzi = "说话",
        targetPinyin = "shuōhuà",
        correctAnswer = "shuohua",
        keyboardKeys = listOf("s", "h", "u", "o", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "说话"
    ),
    Exercise(
        id = "u15_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喂 请问 您 是 哪位",
        targetPinyin = "Wèi qǐngwèn nín shì nǎwèi",
        targetTranslation = "Halo, permisi ini dengan siapa?",
        options = listOf(
            "Halo, permisi ini dengan siapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halo, permisi ini dengan siapa?",
        audioToSpeak = "喂请问您是哪位。"
    ),
    Exercise(
        id = "u15_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 说话 很 温柔",
        targetPinyin = "Tā shuōhuà hěn wēnróu",
        targetTranslation = "Cara bicaranya sangat lembut.",
        options = listOf(
            "Cara bicaranya sangat lembut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cara bicaranya sangat lembut.",
        audioToSpeak = "他说话很温柔。"
    ),
    Exercise(
        id = "u15_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "喂 请问 您 是 哪位",
        targetPinyin = "Wèi qǐngwèn nín shì nǎwèi",
        targetTranslation = "Halo, permisi ini dengan siapa?",
        sentenceWithBlank = "________, permisi ini dengan siapa?",
        options = listOf("telepon", "ponsel", "halo (saat menelepon)", "berbicara"),
        correctAnswer = "halo (saat menelepon)",
        audioToSpeak = "喂请问您是哪位。"
    ),
    Exercise(
        id = "u15_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Halo, permisi ini dengan siapa?",
        targetHanzi = "喂 请问 您 是 哪位",
        targetPinyin = "Wèi qǐngwèn nín shì nǎwèi",
        wordChips = listOf("哪位:nǎwèi", "请问:qǐngwèn", "是:shì", "您:nín", "喂:Wèi"),
        correctAnswer = "喂,请问,您,是,哪位",
        illustrationRes = 0,
        audioToSpeak = "喂请问您是哪位。"
    ),
    Exercise(
        id = "u15_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cara bicaranya sangat lembut.",
        targetHanzi = "他 说话 很 温柔",
        targetPinyin = "Tā shuōhuà hěn wēnróu",
        wordChips = listOf("他:Tā", "温柔:wēnróu", "很:hěn", "说话:shuōhuà"),
        correctAnswer = "他,说话,很,温柔",
        audioToSpeak = "他说话很温柔。"
    )
)

val bab15Stage2Part2Exercises = listOf(
    Exercise(
        id = "u15_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        targetTranslation = "halo (saat menelepon)",
        correctAnswer = "halo (saat menelepon)",
        audioToSpeak = "喂",
        pictureOptions = listOf(
            PictureOption("u15_s2_p2_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u15_s2_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u15_s2_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u15_s2_p2_p1_1", "halo (saat menelepon)", "", R.drawable.art_expr_hey_oh, true)
        )
    ),
    Exercise(
        id = "u15_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说话",
        targetPinyin = "shuōhuà",
        targetTranslation = "berbicara",
        correctAnswer = "berbicara",
        audioToSpeak = "说话",
        pictureOptions = listOf(
            PictureOption("u15_s2_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u15_s2_p2_p2_1", "berbicara", "", R.drawable.art_body_mouth, true),
            PictureOption("u15_s2_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u15_s2_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u15_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s2_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u15_s2_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u15_s2_p2_q3_pc1_opt4", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s2_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u15_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s2_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u15_s2_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u15_s2_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u15_s2_p2_q3_pc2_opt4", "ponsel / HP", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u15_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s2_p2_q3_1", "喂", "wèi", "halo (saat menelepon)"),
            MatchPairItem("u15_s2_p2_q3_2", "说话", "shuōhuà", "berbicara"),
            MatchPairItem("u15_s2_p2_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s2_p2_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halo (saat menelepon)",
        sentenceWithBlank = "喂 (________)",
        targetHanzi = "喂",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "喂"
    ),
    Exercise(
        id = "u15_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara",
        sentenceWithBlank = "说话 (________)",
        targetHanzi = "说话",
        targetPinyin = "shuōhuà",
        correctAnswer = "shuohua",
        keyboardKeys = listOf("s", "h", "u", "o", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "说话"
    ),
    Exercise(
        id = "u15_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喂你好 现在 方便 接 电话 吗",
        targetPinyin = "Wèinǐhǎo xiànzài fāngbiàn jiē diànhuà ma",
        targetTranslation = "Halo, apakah sekarang sedang sempat angkat telepon?",
        options = listOf(
            "Halo, apakah sekarang sedang sempat angkat telepon?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halo, apakah sekarang sedang sempat angkat telepon?",
        audioToSpeak = "喂你好现在方便接电话吗。"
    ),
    Exercise(
        id = "u15_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图书馆 里请 小声 说话别 吵着 别人",
        targetPinyin = "Túshūguǎn lǐqǐng xiǎoshēng shuōhuàbié chǎozhe biérén",
        targetTranslation = "Di perpustakaan harap bicara pelan agar tidak mengganggu orang lain.",
        options = listOf(
            "Di perpustakaan harap bicara pelan agar tidak mengganggu orang lain.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di perpustakaan harap bicara pelan agar tidak mengganggu orang lain.",
        audioToSpeak = "图书馆里请小声说话别吵着别人。"
    ),
    Exercise(
        id = "u15_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "喂你好 现在 方便 接 电话 吗",
        targetPinyin = "Wèinǐhǎo xiànzài fāngbiàn jiē diànhuà ma",
        targetTranslation = "Halo, apakah sekarang sedang sempat angkat telepon?",
        sentenceWithBlank = "________, apakah sekarang sedang sempat angkat telepon?",
        options = listOf("berbicara", "telepon", "halo (saat menelepon)", "ponsel"),
        correctAnswer = "halo (saat menelepon)",
        audioToSpeak = "喂你好现在方便接电话吗。"
    ),
    Exercise(
        id = "u15_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Halo, apakah sekarang sedang sempat angkat telepon?",
        targetHanzi = "喂你好 现在 方便 接 电话 吗",
        targetPinyin = "Wèinǐhǎo xiànzài fāngbiàn jiē diànhuà ma",
        wordChips = listOf("电话:diànhuà", "吗:ma", "喂你好:Wèinǐhǎo", "现在:xiànzài", "接:jiē", "方便:fāngbiàn"),
        correctAnswer = "喂你好,现在,方便,接,电话,吗",
        illustrationRes = 0,
        audioToSpeak = "喂你好现在方便接电话吗。"
    ),
    Exercise(
        id = "u15_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di perpustakaan harap bicara pelan agar tidak mengganggu orang lain.",
        targetHanzi = "图书馆 里请 小声 说话别 吵着 别人",
        targetPinyin = "Túshūguǎn lǐqǐng xiǎoshēng shuōhuàbié chǎozhe biérén",
        wordChips = listOf("吵着:chǎozhe", "说话别:shuōhuàbié", "小声:xiǎoshēng", "图书馆:Túshūguǎn", "别人:biérén", "里请:lǐqǐng"),
        correctAnswer = "图书馆,里请,小声,说话别,吵着,别人",
        audioToSpeak = "图书馆里请小声说话别吵着别人。"
    )
)
