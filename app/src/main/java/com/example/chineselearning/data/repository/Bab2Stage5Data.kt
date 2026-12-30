package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 5: Itu & Siapa
 * Kosakata: 那 (nà), 谁 (shéi)
 */

val bab2Stage5Part1Exercises = listOf(
    Exercise(
        id = "u2_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那是我老师",
        targetPinyin = "Nà shì wǒ lǎoshī",
        targetTranslation = "Itu adalah guru saya.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "那:Nà", "是:shì", "老师:lǎoshī"),
        correctAnswer = "那,是,我,老师",
        audioToSpeak = "那是我老师。"
    ),
    Exercise(
        id = "u2_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那位是谁",
        targetPinyin = "Nà wèi shì shéi",
        targetTranslation = "Siapakah orang itu?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("谁:shéi", "位:wèi", "是:shì", "那:Nà"),
        correctAnswer = "那,位,是,谁",
        audioToSpeak = "那位是谁。"
    ),
    Exercise(
        id = "u2_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那是我老师",
        targetPinyin = "Nà shì wǒ lǎoshī",
        targetTranslation = "Itu adalah guru saya.",
        sentenceWithBlank = "____ 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "老师:lǎoshī", "我:wǒ", "是:shì"),
        correctAnswer = "那,老师",
        audioToSpeak = "那是我老师。"
    ),
    Exercise(
        id = "u2_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那位是谁",
        targetPinyin = "Nà wèi shì shéi",
        targetTranslation = "Siapakah orang itu?",
        sentenceWithBlank = "____ 位 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "谁:shéi", "位:wèi", "是:shì"),
        correctAnswer = "那,谁",
        audioToSpeak = "那位是谁。"
    ),
    Exercise(
        id = "u2_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那",
        targetPinyin = "nà",
        targetTranslation = "itu",
        correctAnswer = "itu",
        audioToSpeak = "那",
        pictureOptions = listOf(
            PictureOption("u2_s5_p1_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u2_s5_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u2_s5_p1_p1_1", "itu", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u2_s5_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u2_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谁",
        targetPinyin = "shéi",
        targetTranslation = "siapa",
        correctAnswer = "siapa",
        audioToSpeak = "谁",
        pictureOptions = listOf(
            PictureOption("u2_s5_p1_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u2_s5_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u2_s5_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u2_s5_p1_p2_1", "siapa", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u2_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s5_p1_q3_pc1_opt4", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s5_p1_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u2_s5_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u2_s5_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u2_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s5_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u2_s5_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u2_s5_p1_q3_pc2_opt2", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s5_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u2_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s5_p1_q3_1", "那", "nà", "itu"),
            MatchPairItem("u2_s5_p1_q3_2", "谁", "shéi", "siapa"),
            MatchPairItem("u2_s5_p1_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s5_p1_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "itu",
        sentenceWithBlank = "那 (________)",
        targetHanzi = "那",
        targetPinyin = "nà",
        correctAnswer = "na",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "那"
    ),
    Exercise(
        id = "u2_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siapa",
        sentenceWithBlank = "谁 (________)",
        targetHanzi = "谁",
        targetPinyin = "shéi",
        correctAnswer = "shei",
        keyboardKeys = listOf("s", "h", "e", "i", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "谁"
    ),
    Exercise(
        id = "u2_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 是 我 老师",
        targetPinyin = "Nà shì wǒ lǎoshī",
        targetTranslation = "Itu adalah guru saya.",
        options = listOf(
            "Itu adalah guru saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Itu adalah guru saya.",
        audioToSpeak = "那是我老师。"
    ),
    Exercise(
        id = "u2_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 是 谁",
        targetPinyin = "Nà wèi shì shéi",
        targetTranslation = "Siapakah orang itu?",
        options = listOf(
            "Siapakah orang itu?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siapakah orang itu?",
        audioToSpeak = "那位是谁。"
    ),
    Exercise(
        id = "u2_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "那 是 我 老师",
        targetPinyin = "Nà shì wǒ lǎoshī",
        targetTranslation = "Itu adalah guru saya.",
        sentenceWithBlank = "________ adalah guru saya.",
        options = listOf("teman", "teman sekelas", "akhiran jamak", "itu"),
        correctAnswer = "itu",
        audioToSpeak = "那是我老师。"
    ),
    Exercise(
        id = "u2_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Itu adalah guru saya.",
        targetHanzi = "那 是 我 老师",
        targetPinyin = "Nà shì wǒ lǎoshī",
        wordChips = listOf("我:wǒ", "那:Nà", "是:shì", "老师:lǎoshī"),
        correctAnswer = "那,是,我,老师",
        illustrationRes = 0,
        audioToSpeak = "那是我老师。"
    ),
    Exercise(
        id = "u2_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Siapakah orang itu?",
        targetHanzi = "那 位 是 谁",
        targetPinyin = "Nà wèi shì shéi",
        wordChips = listOf("谁:shéi", "位:wèi", "是:shì", "那:Nà"),
        correctAnswer = "那,位,是,谁",
        audioToSpeak = "那位是谁。"
    )
)

val bab2Stage5Part2Exercises = listOf(
    Exercise(
        id = "u2_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那",
        targetPinyin = "nà",
        targetTranslation = "itu",
        correctAnswer = "itu",
        audioToSpeak = "那",
        pictureOptions = listOf(
            PictureOption("u2_s5_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u2_s5_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u2_s5_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u2_s5_p2_p1_1", "itu", "", R.drawable.art_gram_pointer_far, true)
        )
    ),
    Exercise(
        id = "u2_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谁",
        targetPinyin = "shéi",
        targetTranslation = "siapa",
        correctAnswer = "siapa",
        audioToSpeak = "谁",
        pictureOptions = listOf(
            PictureOption("u2_s5_p2_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u2_s5_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u2_s5_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u2_s5_p2_p2_1", "siapa", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u2_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s5_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u2_s5_p2_q3_pc1_opt4", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s5_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u2_s5_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u2_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s5_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u2_s5_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u2_s5_p2_q3_pc2_opt4", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s5_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u2_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s5_p2_q3_1", "那", "nà", "itu"),
            MatchPairItem("u2_s5_p2_q3_2", "谁", "shéi", "siapa"),
            MatchPairItem("u2_s5_p2_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s5_p2_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "itu",
        sentenceWithBlank = "那 (________)",
        targetHanzi = "那",
        targetPinyin = "nà",
        correctAnswer = "na",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "那"
    ),
    Exercise(
        id = "u2_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siapa",
        sentenceWithBlank = "谁 (________)",
        targetHanzi = "谁",
        targetPinyin = "shéi",
        correctAnswer = "shei",
        keyboardKeys = listOf("s", "h", "e", "i", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "谁"
    ),
    Exercise(
        id = "u2_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "门口 站着 的那 个人 是 谁",
        targetPinyin = "Ménkǒu zhànzhe denà gèrén shì shéi",
        targetTranslation = "Siapa orang yang berdiri di depan pintu itu?",
        options = listOf(
            "Siapa orang yang berdiri di depan pintu itu?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siapa orang yang berdiri di depan pintu itu?",
        audioToSpeak = "门口站着的那个人是谁。"
    ),
    Exercise(
        id = "u2_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那本 汉语 书 是 谁 的",
        targetPinyin = "Nàběn Hànyǔ shū shì shéi de",
        targetTranslation = "Buku bahasa Mandarin itu milik siapa?",
        options = listOf(
            "Buku bahasa Mandarin itu milik siapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku bahasa Mandarin itu milik siapa?",
        audioToSpeak = "那本汉语书是谁的。"
    ),
    Exercise(
        id = "u2_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "门口 站着 的那 个人 是 谁",
        targetPinyin = "Ménkǒu zhànzhe denà gèrén shì shéi",
        targetTranslation = "Siapa orang yang berdiri di depan pintu itu?",
        sentenceWithBlank = "Siapa orang yang berdiri di depan pintu ________?",
        options = listOf("teman", "teman sekelas", "akhiran jamak", "itu"),
        correctAnswer = "itu",
        audioToSpeak = "门口站着的那个人是谁。"
    ),
    Exercise(
        id = "u2_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siapa orang yang berdiri di depan pintu itu?",
        targetHanzi = "门口 站着 的那 个人 是 谁",
        targetPinyin = "Ménkǒu zhànzhe denà gèrén shì shéi",
        wordChips = listOf("的那:denà", "个人:gèrén", "谁:shéi", "是:shì", "门口:Ménkǒu", "站着:zhànzhe"),
        correctAnswer = "门口,站着,的那,个人,是,谁",
        illustrationRes = 0,
        audioToSpeak = "门口站着的那个人是谁。"
    ),
    Exercise(
        id = "u2_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buku bahasa Mandarin itu milik siapa?",
        targetHanzi = "那本 汉语 书 是 谁 的",
        targetPinyin = "Nàběn Hànyǔ shū shì shéi de",
        wordChips = listOf("是:shì", "的:de", "那本:Nàběn", "书:shū", "汉语:Hànyǔ", "谁:shéi"),
        correctAnswer = "那本,汉语,书,是,谁,的",
        audioToSpeak = "那本汉语书是谁的。"
    )
)
