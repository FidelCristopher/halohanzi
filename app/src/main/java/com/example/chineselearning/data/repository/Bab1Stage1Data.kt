package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 1: Sapaan & Asal Negara
 * Kosakata: 你好 (nǐ hǎo), 印度尼西亚 (Yìndùníxīyà)
 */

val bab1Stage1Part1Exercises = listOf(
    Exercise(
        id = "u1_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s1_p1_p1_2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u1_s1_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u1_s1_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u1_s1_p1_p1_1", "halo", "", R.drawable.art_expr_hey_oh, true)
        )
    ),
    Exercise(
        id = "u1_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s1_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u1_s1_p1_p2_1", "Indonesia", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s1_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u1_s1_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u1_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学生",
        targetPinyin = "xuéshēng",
        targetTranslation = "pelajar / siswa",
        correctAnswer = "pelajar / siswa",
        audioToSpeak = "学生",
        pictureOptions = listOf(
            PictureOption("u1_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u1_s1_p1_q3_pc1_opt2", "pelajar / siswa", "", R.drawable.art_person_murid, true),
            PictureOption("u1_s1_p1_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u1_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u1_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老师",
        targetPinyin = "lǎoshī",
        targetTranslation = "guru",
        correctAnswer = "guru",
        audioToSpeak = "老师",
        pictureOptions = listOf(
            PictureOption("u1_s1_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, true),
            PictureOption("u1_s1_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u1_s1_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u1_s1_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u1_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s1_p1_q3_1", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s1_p1_q3_2", "印度尼西亚", "Yìndùníxīyà", "Indonesia"),
            MatchPairItem("u1_s1_p1_q3_3", "学生", "xuéshēng", "pelajar / siswa"),
            MatchPairItem("u1_s1_p1_q3_4", "老师", "lǎoshī", "guru")
        )
    ),
    Exercise(
        id = "u1_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halo",
        sentenceWithBlank = "你好 (________)",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        correctAnswer = "nihao",
        keyboardKeys = listOf("n", "i", "h", "a", "o", "e", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "你好"
    ),
    Exercise(
        id = "u1_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Indonesia",
        sentenceWithBlank = "印度尼西亚 (________)",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        correctAnswer = "yindunixiya",
        keyboardKeys = listOf("y", "i", "n", "d", "u", "x", "a", "e", "o", "b", "g", "h"),
        audioToSpeak = "印度尼西亚"
    ),
    Exercise(
        id = "u1_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你好 我 是 琳达",
        targetPinyin = "Nǐhǎo wǒ shì Líndá",
        targetTranslation = "Halo, saya Linda.",
        options = listOf(
            "Halo, saya Linda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halo, saya Linda.",
        audioToSpeak = "你好我是琳达。"
    ),
    Exercise(
        id = "u1_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 来自 印度尼西亚",
        targetPinyin = "Wǒ láizì Yìndùníxīyà",
        targetTranslation = "Saya berasal dari Indonesia.",
        options = listOf(
            "Saya berasal dari Indonesia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya berasal dari Indonesia.",
        audioToSpeak = "我来自印度尼西亚。"
    ),
    Exercise(
        id = "u1_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你好 我 是 琳达",
        targetPinyin = "Nǐhǎo wǒ shì Líndá",
        targetTranslation = "Halo, saya Linda.",
        sentenceWithBlank = "Halo, saya Linda. (arti 你好 = ________)",
        options = listOf("Indonesia", "halo", "guru", "pelajar"),
        correctAnswer = "halo",
        audioToSpeak = "你好我是琳达。"
    ),
    Exercise(
        id = "u1_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Halo, saya Linda.",
        targetHanzi = "你好 我 是 琳达",
        targetPinyin = "Nǐhǎo wǒ shì Líndá",
        wordChips = listOf("你好:Nǐhǎo", "是:shì", "我:wǒ", "琳达:Líndá"),
        correctAnswer = "你好,我,是,琳达",
        illustrationRes = 0,
        audioToSpeak = "你好我是琳达。"
    ),
    Exercise(
        id = "u1_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya berasal dari Indonesia.",
        targetHanzi = "我 来自 印度尼西亚",
        targetPinyin = "Wǒ láizì Yìndùníxīyà",
        wordChips = listOf("我:Wǒ", "来自:láizì", "印度尼西亚:Yìndùníxīyà"),
        correctAnswer = "我,来自,印度尼西亚",
        audioToSpeak = "我来自印度尼西亚。"
    )
)

val bab1Stage1Part2Exercises = listOf(
    Exercise(
        id = "u1_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s1_p2_p1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u1_s1_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u1_s1_p2_p1_1", "halo", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u1_s1_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u1_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s1_p2_p2_1", "Indonesia", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s1_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u1_s1_p2_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u1_s1_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u1_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学生",
        targetPinyin = "xuéshēng",
        targetTranslation = "pelajar / siswa",
        correctAnswer = "pelajar / siswa",
        audioToSpeak = "学生",
        pictureOptions = listOf(
            PictureOption("u1_s1_p2_q3_pc1_opt1", "pelajar / siswa", "", R.drawable.art_person_murid, true),
            PictureOption("u1_s1_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u1_s1_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u1_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u1_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老师",
        targetPinyin = "lǎoshī",
        targetTranslation = "guru",
        correctAnswer = "guru",
        audioToSpeak = "老师",
        pictureOptions = listOf(
            PictureOption("u1_s1_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u1_s1_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u1_s1_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u1_s1_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, true)
        )
    ),
    Exercise(
        id = "u1_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s1_p2_q3_1", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s1_p2_q3_2", "印度尼西亚", "Yìndùníxīyà", "Indonesia"),
            MatchPairItem("u1_s1_p2_q3_3", "学生", "xuéshēng", "pelajar / siswa"),
            MatchPairItem("u1_s1_p2_q3_4", "老师", "lǎoshī", "guru")
        )
    ),
    Exercise(
        id = "u1_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halo",
        sentenceWithBlank = "你好 (________)",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        correctAnswer = "nihao",
        keyboardKeys = listOf("n", "i", "h", "a", "o", "e", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "你好"
    ),
    Exercise(
        id = "u1_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Indonesia",
        sentenceWithBlank = "印度尼西亚 (________)",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        correctAnswer = "yindunixiya",
        keyboardKeys = listOf("y", "i", "n", "d", "u", "x", "a", "e", "o", "b", "g", "h"),
        audioToSpeak = "印度尼西亚"
    ),
    Exercise(
        id = "u1_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你好 我 是 印度尼西亚 人",
        targetPinyin = "Nǐhǎo wǒ shì Yìndùníxīyà rén",
        targetTranslation = "Halo, saya orang Indonesia.",
        options = listOf(
            "Halo, saya orang Indonesia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halo, saya orang Indonesia.",
        audioToSpeak = "你好我是印度尼西亚人。"
    ),
    Exercise(
        id = "u1_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你好 欢迎 你 来 印度尼西亚",
        targetPinyin = "Nǐhǎo huānyíng nǐ lái Yìndùníxīyà",
        targetTranslation = "Halo, selamat datang di Indonesia.",
        options = listOf(
            "Halo, selamat datang di Indonesia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halo, selamat datang di Indonesia.",
        audioToSpeak = "你好欢迎你来印度尼西亚。"
    ),
    Exercise(
        id = "u1_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你好 我 是 印度尼西亚 人",
        targetPinyin = "Nǐhǎo wǒ shì Yìndùníxīyà rén",
        targetTranslation = "Halo, saya orang Indonesia.",
        sentenceWithBlank = "Halo, saya orang Indonesia. (arti 你好 = ________)",
        options = listOf("guru", "pelajar", "halo", "Indonesia"),
        correctAnswer = "halo",
        audioToSpeak = "你好我是印度尼西亚人。"
    ),
    Exercise(
        id = "u1_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Halo, saya orang Indonesia.",
        targetHanzi = "你好 我 是 印度尼西亚 人",
        targetPinyin = "Nǐhǎo wǒ shì Yìndùníxīyà rén",
        wordChips = listOf("你好:Nǐhǎo", "印度尼西亚:Yìndùníxīyà", "是:shì", "我:wǒ", "人:rén"),
        correctAnswer = "你好,我,是,印度尼西亚,人",
        illustrationRes = 0,
        audioToSpeak = "你好我是印度尼西亚人。"
    ),
    Exercise(
        id = "u1_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Halo, selamat datang di Indonesia.",
        targetHanzi = "你好 欢迎 你 来 印度尼西亚",
        targetPinyin = "Nǐhǎo huānyíng nǐ lái Yìndùníxīyà",
        wordChips = listOf("印度尼西亚:Yìndùníxīyà", "你好:Nǐhǎo", "来:lái", "你:nǐ", "欢迎:huānyíng"),
        correctAnswer = "你好,欢迎,你,来,印度尼西亚",
        audioToSpeak = "你好欢迎你来印度尼西亚。"
    )
)
