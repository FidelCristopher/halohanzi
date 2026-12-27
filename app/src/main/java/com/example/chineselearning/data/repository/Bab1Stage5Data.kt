package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 5: Dia (Perempuan) & Tidak
 * Kosakata: 她 (tā), 不 (bù)
 */

val bab1Stage5Part1Exercises = listOf(
    Exercise(
        id = "u1_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "她",
        targetPinyin = "tā",
        targetTranslation = "dia (perempuan)",
        correctAnswer = "dia (perempuan)",
        audioToSpeak = "她",
        pictureOptions = listOf(
            PictureOption("u1_s5_p1_p1_1", "dia (perempuan)", "", R.drawable.art_work_clipboard, true),
            PictureOption("u1_s5_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u1_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u1_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u1_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不",
        targetPinyin = "bù",
        targetTranslation = "tidak / bukan",
        correctAnswer = "tidak / bukan",
        audioToSpeak = "不",
        pictureOptions = listOf(
            PictureOption("u1_s5_p1_p2_1", "tidak / bukan", "", R.drawable.art_edu_study, true),
            PictureOption("u1_s5_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u1_s5_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u1_s5_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u1_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s5_p1_q3_1", "她", "tā", "dia (perempuan)"),
            MatchPairItem("u1_s5_p1_q3_2", "不", "bù", "tidak / bukan"),
            MatchPairItem("u1_s5_p1_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s5_p1_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dia (perempuan)",
        sentenceWithBlank = "她 (________)",
        targetHanzi = "她",
        targetPinyin = "tā",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "她"
    ),
    Exercise(
        id = "u1_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak / bukan",
        sentenceWithBlank = "不 (________)",
        targetHanzi = "不",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "不"
    ),
    Exercise(
        id = "u1_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 我 姐姐",
        targetPinyin = "Tā shì wǒ jiějie",
        targetTranslation = "Dia adalah kakak perempuan saya.",
        options = listOf(
            "Dia adalah kakak perempuan saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah kakak perempuan saya.",
        audioToSpeak = "她是我姐姐。"
    ),
    Exercise(
        id = "u1_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 不 是 老师",
        targetPinyin = "Wǒ bú shì lǎoshī",
        targetTranslation = "Saya bukan guru.",
        options = listOf(
            "Saya bukan guru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya bukan guru.",
        audioToSpeak = "我不是老师。"
    ),
    Exercise(
        id = "u1_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 是 我 姐姐",
        targetPinyin = "Tā shì wǒ jiějie",
        targetTranslation = "Dia adalah kakak perempuan saya.",
        sentenceWithBlank = "Dia adalah kakak perempuan saya. (arti 她 = ________)",
        options = listOf("dia (perempuan)", "halo", "Indonesia", "pelajar"),
        correctAnswer = "dia (perempuan)",
        audioToSpeak = "她是我姐姐。"
    ),
    Exercise(
        id = "u1_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah kakak perempuan saya.",
        targetHanzi = "她 是 我 姐姐",
        targetPinyin = "Tā shì wǒ jiějie",
        wordChips = listOf("她:Tā", "是:shì", "我:wǒ", "姐姐:jiějie"),
        correctAnswer = "她,是,我,姐姐",
        illustrationRes = 0,
        audioToSpeak = "她是我姐姐。"
    ),
    Exercise(
        id = "u1_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya bukan guru.",
        targetHanzi = "我 不 是 老师",
        targetPinyin = "Wǒ bú shì lǎoshī",
        wordChips = listOf("我:Wǒ", "不:bú", "是:shì", "老师:lǎoshī"),
        correctAnswer = "我,不,是,老师",
        audioToSpeak = "我不是老师。"
    )
)

val bab1Stage5Part2Exercises = listOf(
    Exercise(
        id = "u1_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "她",
        targetPinyin = "tā",
        targetTranslation = "dia (perempuan)",
        correctAnswer = "dia (perempuan)",
        audioToSpeak = "她",
        pictureOptions = listOf(
            PictureOption("u1_s5_p2_p1_1", "dia (perempuan)", "", R.drawable.art_tour_travel, true),
            PictureOption("u1_s5_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u1_s5_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u1_s5_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u1_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不",
        targetPinyin = "bù",
        targetTranslation = "tidak / bukan",
        correctAnswer = "tidak / bukan",
        audioToSpeak = "不",
        pictureOptions = listOf(
            PictureOption("u1_s5_p2_p2_1", "tidak / bukan", "", R.drawable.art_two_friends, true),
            PictureOption("u1_s5_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u1_s5_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u1_s5_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u1_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s5_p2_q3_1", "她", "tā", "dia (perempuan)"),
            MatchPairItem("u1_s5_p2_q3_2", "不", "bù", "tidak / bukan"),
            MatchPairItem("u1_s5_p2_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s5_p2_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dia (perempuan)",
        sentenceWithBlank = "她 (________)",
        targetHanzi = "她",
        targetPinyin = "tā",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "她"
    ),
    Exercise(
        id = "u1_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak / bukan",
        sentenceWithBlank = "不 (________)",
        targetHanzi = "不",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "不"
    ),
    Exercise(
        id = "u1_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她不 是 学生 她 是 老师",
        targetPinyin = "Tābú shì xuéshēng tā shì lǎoshī",
        targetTranslation = "Dia bukan siswa, dia adalah guru.",
        options = listOf(
            "Dia bukan siswa, dia adalah guru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia bukan siswa, dia adalah guru.",
        audioToSpeak = "她不是学生她是老师。"
    ),
    Exercise(
        id = "u1_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她不 是 中国 人 是 印尼人",
        targetPinyin = "Tābú shì Zhōngguó rén shì Yìnnírén",
        targetTranslation = "Dia bukan orang Tiongkok, melainkan orang Indonesia.",
        options = listOf(
            "Dia bukan orang Tiongkok, melainkan orang Indonesia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia bukan orang Tiongkok, melainkan orang Indonesia.",
        audioToSpeak = "她不是中国人是印尼人。"
    ),
    Exercise(
        id = "u1_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她不 是 学生 她 是 老师",
        targetPinyin = "Tābú shì xuéshēng tā shì lǎoshī",
        targetTranslation = "Dia bukan siswa, dia adalah guru.",
        sentenceWithBlank = "Dia bukan siswa, dia adalah guru. (arti 她 = ________)",
        options = listOf("dia (perempuan)", "halo", "Indonesia", "pelajar"),
        correctAnswer = "dia (perempuan)",
        audioToSpeak = "她不是学生她是老师。"
    ),
    Exercise(
        id = "u1_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bukan siswa, dia adalah guru.",
        targetHanzi = "她不 是 学生 她 是 老师",
        targetPinyin = "Tābú shì xuéshēng tā shì lǎoshī",
        wordChips = listOf("她不:Tābú", "是:shì", "学生:xuéshēng", "她:tā", "是:shì", "老师:lǎoshī"),
        correctAnswer = "她不,是,学生,她,是,老师",
        illustrationRes = 0,
        audioToSpeak = "她不是学生她是老师。"
    ),
    Exercise(
        id = "u1_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia bukan orang Tiongkok, melainkan orang Indonesia.",
        targetHanzi = "她不 是 中国 人 是 印尼人",
        targetPinyin = "Tābú shì Zhōngguó rén shì Yìnnírén",
        wordChips = listOf("她不:Tābú", "是:shì", "中国:Zhōngguó", "人:rén", "是:shì", "印尼人:Yìnnírén"),
        correctAnswer = "她不,是,中国,人,是,印尼人",
        audioToSpeak = "她不是中国人是印尼人。"
    )
)
