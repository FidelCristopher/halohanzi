package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 4: Menyanyi & Merdu
 * Kosakata: 唱 (chàng), 好听 (hǎotīng)
 */

val bab14Stage4Part1Exercises = listOf(
    Exercise(
        id = "u14_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她唱得真好",
        targetPinyin = "Tā chàng de zhēn hǎo",
        targetTranslation = "Dia menyanyi dengan sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("得:de", "真:zhēn", "唱:chàng", "她:Tā", "好:hǎo"),
        correctAnswer = "她,唱,得,真,好",
        audioToSpeak = "她唱得真好。"
    ),
    Exercise(
        id = "u14_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首歌真好听",
        targetPinyin = "Zhè shǒu gē zhēn hǎotīng",
        targetTranslation = "Lagu ini benar-benar enak didengar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("首:shǒu", "好听:hǎotīng", "这:Zhè", "真:zhēn", "歌:gē"),
        correctAnswer = "这,首,歌,真,好听",
        audioToSpeak = "这首歌真好听。"
    ),
    Exercise(
        id = "u14_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她唱得真好",
        targetPinyin = "Tā chàng de zhēn hǎo",
        targetTranslation = "Dia menyanyi dengan sangat bagus.",
        sentenceWithBlank = "____ 唱 得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "好:hǎo", "得:de", "真:zhēn"),
        correctAnswer = "她,好",
        audioToSpeak = "她唱得真好。"
    ),
    Exercise(
        id = "u14_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首歌真好听",
        targetPinyin = "Zhè shǒu gē zhēn hǎotīng",
        targetTranslation = "Lagu ini benar-benar enak didengar.",
        sentenceWithBlank = "____ 首 歌 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好听:hǎotīng", "首:shǒu", "真:zhēn"),
        correctAnswer = "这,好听",
        audioToSpeak = "这首歌真好听。"
    ),
    Exercise(
        id = "u14_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "唱",
        targetPinyin = "chàng",
        targetTranslation = "menyanyi",
        correctAnswer = "menyanyi",
        audioToSpeak = "唱",
        pictureOptions = listOf(
            PictureOption("u14_s4_p1_p1_1", "menyanyi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u14_s4_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u14_s4_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u14_s4_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u14_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好听",
        targetPinyin = "hǎotīng",
        targetTranslation = "enak didengar / merdu",
        correctAnswer = "enak didengar / merdu",
        audioToSpeak = "好听",
        pictureOptions = listOf(
            PictureOption("u14_s4_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u14_s4_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u14_s4_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u14_s4_p1_p2_1", "enak didengar / merdu", "", R.drawable.art_food_chinese_cuisine, true)
        )
    ),
    Exercise(
        id = "u14_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s4_p1_q3_pc1_opt3", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s4_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u14_s4_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u14_s4_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u14_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s4_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u14_s4_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u14_s4_p1_q3_pc2_opt2", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s4_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u14_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s4_p1_q3_1", "唱", "chàng", "menyanyi"),
            MatchPairItem("u14_s4_p1_q3_2", "好听", "hǎotīng", "enak didengar / merdu"),
            MatchPairItem("u14_s4_p1_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s4_p1_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyanyi",
        sentenceWithBlank = "唱 (________)",
        targetHanzi = "唱",
        targetPinyin = "chàng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "唱"
    ),
    Exercise(
        id = "u14_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "enak didengar / merdu",
        sentenceWithBlank = "好听 (________)",
        targetHanzi = "好听",
        targetPinyin = "hǎotīng",
        correctAnswer = "haoting",
        keyboardKeys = listOf("h", "a", "o", "t", "i", "n", "g", "e", "u", "b", "d", "j"),
        audioToSpeak = "好听"
    ),
    Exercise(
        id = "u14_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 唱 得 真 好",
        targetPinyin = "Tā chàng de zhēn hǎo",
        targetTranslation = "Dia menyanyi dengan sangat bagus.",
        options = listOf(
            "Dia menyanyi dengan sangat bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia menyanyi dengan sangat bagus.",
        audioToSpeak = "她唱得真好。"
    ),
    Exercise(
        id = "u14_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 首 歌 真 好听",
        targetPinyin = "Zhè shǒu gē zhēn hǎotīng",
        targetTranslation = "Lagu ini benar-benar enak didengar.",
        options = listOf(
            "Lagu ini benar-benar enak didengar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lagu ini benar-benar enak didengar.",
        audioToSpeak = "这首歌真好听。"
    ),
    Exercise(
        id = "u14_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 唱 得 真 好",
        targetPinyin = "Tā chàng de zhēn hǎo",
        targetTranslation = "Dia menyanyi dengan sangat bagus.",
        sentenceWithBlank = "Dia ________ dengan sangat bagus.",
        options = listOf("menyanyi", "suka", "bermain", "cinta"),
        correctAnswer = "menyanyi",
        audioToSpeak = "她唱得真好。"
    ),
    Exercise(
        id = "u14_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyanyi dengan sangat bagus.",
        targetHanzi = "她 唱 得 真 好",
        targetPinyin = "Tā chàng de zhēn hǎo",
        wordChips = listOf("得:de", "真:zhēn", "唱:chàng", "她:Tā", "好:hǎo"),
        correctAnswer = "她,唱,得,真,好",
        illustrationRes = 0,
        audioToSpeak = "她唱得真好。"
    ),
    Exercise(
        id = "u14_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lagu ini benar-benar enak didengar.",
        targetHanzi = "这 首 歌 真 好听",
        targetPinyin = "Zhè shǒu gē zhēn hǎotīng",
        wordChips = listOf("首:shǒu", "好听:hǎotīng", "这:Zhè", "真:zhēn", "歌:gē"),
        correctAnswer = "这,首,歌,真,好听",
        audioToSpeak = "这首歌真好听。"
    )
)

val bab14Stage4Part2Exercises = listOf(
    Exercise(
        id = "u14_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "唱",
        targetPinyin = "chàng",
        targetTranslation = "menyanyi",
        correctAnswer = "menyanyi",
        audioToSpeak = "唱",
        pictureOptions = listOf(
            PictureOption("u14_s4_p2_p1_1", "menyanyi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u14_s4_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u14_s4_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u14_s4_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u14_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好听",
        targetPinyin = "hǎotīng",
        targetTranslation = "enak didengar / merdu",
        correctAnswer = "enak didengar / merdu",
        audioToSpeak = "好听",
        pictureOptions = listOf(
            PictureOption("u14_s4_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u14_s4_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u14_s4_p2_p2_1", "enak didengar / merdu", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u14_s4_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u14_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s4_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u14_s4_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u14_s4_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u14_s4_p2_q3_pc1_opt4", "suka", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u14_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s4_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u14_s4_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u14_s4_p2_q3_pc2_opt1", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s4_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u14_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s4_p2_q3_1", "唱", "chàng", "menyanyi"),
            MatchPairItem("u14_s4_p2_q3_2", "好听", "hǎotīng", "enak didengar / merdu"),
            MatchPairItem("u14_s4_p2_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s4_p2_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyanyi",
        sentenceWithBlank = "唱 (________)",
        targetHanzi = "唱",
        targetPinyin = "chàng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "唱"
    ),
    Exercise(
        id = "u14_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "enak didengar / merdu",
        sentenceWithBlank = "好听 (________)",
        targetHanzi = "好听",
        targetPinyin = "hǎotīng",
        correctAnswer = "haoting",
        keyboardKeys = listOf("h", "a", "o", "t", "i", "n", "g", "e", "u", "b", "d", "j"),
        audioToSpeak = "好听"
    ),
    Exercise(
        id = "u14_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 不仅 会弹 钢琴 还很 会唱歌",
        targetPinyin = "Jiějie bùjǐn huìtán gāngqín háihěn huìchànggē",
        targetTranslation = "Kakak tidak hanya bisa main piano, juga pandai menyanyi.",
        options = listOf(
            "Kakak tidak hanya bisa main piano, juga pandai menyanyi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak tidak hanya bisa main piano, juga pandai menyanyi.",
        audioToSpeak = "姐姐不仅会弹钢琴还很会唱歌。"
    ),
    Exercise(
        id = "u14_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "窗外 小鸟的 叫声 非常 清脆 好听",
        targetPinyin = "Chuāngwài xiǎoniǎode jiàoshēng fēicháng qīngcuì hǎotīng",
        targetTranslation = "Kicau burung di luar jendela sangat nyaring dan merdu.",
        options = listOf(
            "Kicau burung di luar jendela sangat nyaring dan merdu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kicau burung di luar jendela sangat nyaring dan merdu.",
        audioToSpeak = "窗外小鸟的叫声非常清脆好听。"
    ),
    Exercise(
        id = "u14_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐 不仅 会弹 钢琴 还很 会唱歌",
        targetPinyin = "Jiějie bùjǐn huìtán gāngqín háihěn huìchànggē",
        targetTranslation = "Kakak tidak hanya bisa main piano, juga pandai menyanyi.",
        sentenceWithBlank = "Kakak tidak hanya bisa main piano, juga pandai ________.",
        options = listOf("bermain", "menyanyi", "cinta", "suka"),
        correctAnswer = "menyanyi",
        audioToSpeak = "姐姐不仅会弹钢琴还很会唱歌。"
    ),
    Exercise(
        id = "u14_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak tidak hanya bisa main piano, juga pandai menyanyi.",
        targetHanzi = "姐姐 不仅 会弹 钢琴 还很 会唱歌",
        targetPinyin = "Jiějie bùjǐn huìtán gāngqín háihěn huìchànggē",
        wordChips = listOf("会唱歌:huìchànggē", "会弹:huìtán", "姐姐:Jiějie", "还很:háihěn", "钢琴:gāngqín", "不仅:bùjǐn"),
        correctAnswer = "姐姐,不仅,会弹,钢琴,还很,会唱歌",
        illustrationRes = 0,
        audioToSpeak = "姐姐不仅会弹钢琴还很会唱歌。"
    ),
    Exercise(
        id = "u14_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kicau burung di luar jendela sangat nyaring dan merdu.",
        targetHanzi = "窗外 小鸟的 叫声 非常 清脆 好听",
        targetPinyin = "Chuāngwài xiǎoniǎode jiàoshēng fēicháng qīngcuì hǎotīng",
        wordChips = listOf("清脆:qīngcuì", "小鸟的:xiǎoniǎode", "非常:fēicháng", "叫声:jiàoshēng", "好听:hǎotīng", "窗外:Chuāngwài"),
        correctAnswer = "窗外,小鸟的,叫声,非常,清脆,好听",
        audioToSpeak = "窗外小鸟的叫声非常清脆好听。"
    )
)
