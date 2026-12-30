package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 5: Dia (Perempuan) & Tidak
 * Kosakata: 她 (tā), 不 (bù)
 */

val bab1Stage5Part1Exercises = listOf(
    Exercise(
        id = "u1_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是我姐姐",
        targetPinyin = "Tā shì wǒ jiějie",
        targetTranslation = "Dia adalah kakak perempuan saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "她:Tā", "姐姐:jiějie", "我:wǒ"),
        correctAnswer = "她,是,我,姐姐",
        audioToSpeak = "她是我姐姐。"
    ),
    Exercise(
        id = "u1_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我不是老师",
        targetPinyin = "Wǒ bú shì lǎoshī",
        targetTranslation = "Saya bukan guru.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "我:Wǒ", "不:bú", "老师:lǎoshī"),
        correctAnswer = "我,不,是,老师",
        audioToSpeak = "我不是老师。"
    ),
    Exercise(
        id = "u1_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是我姐姐",
        targetPinyin = "Tā shì wǒ jiějie",
        targetTranslation = "Dia adalah kakak perempuan saya.",
        sentenceWithBlank = "____ 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "姐姐:jiějie", "是:shì", "我:wǒ"),
        correctAnswer = "她,姐姐",
        audioToSpeak = "她是我姐姐。"
    ),
    Exercise(
        id = "u1_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我不是老师",
        targetPinyin = "Wǒ bú shì lǎoshī",
        targetTranslation = "Saya bukan guru.",
        sentenceWithBlank = "____ 不 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "老师:lǎoshī", "是:shì", "不:bú"),
        correctAnswer = "我,老师",
        audioToSpeak = "我不是老师。"
    ),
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
            PictureOption("u1_s5_p1_p1_1", "dia (perempuan)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u1_s5_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u1_s5_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u1_s5_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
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
            PictureOption("u1_s5_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u1_s5_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u1_s5_p1_p2_1", "tidak / bukan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u1_s5_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u1_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s5_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u1_s5_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u1_s5_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u1_s5_p1_q3_pc1_opt2", "halo", "", R.drawable.art_expr_hey_oh, true)
        )
    ),
    Exercise(
        id = "u1_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s5_p1_q3_pc2_opt2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u1_s5_p1_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u1_s5_p1_q3_pc2_opt4", "Indonesia", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s5_p1_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false)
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
        sentenceWithBlank = "________ adalah kakak perempuan saya.",
        options = listOf("pelajar", "Indonesia", "halo", "dia (perempuan)"),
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
        wordChips = listOf("是:shì", "她:Tā", "姐姐:jiějie", "我:wǒ"),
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
        wordChips = listOf("是:shì", "我:Wǒ", "不:bú", "老师:lǎoshī"),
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
            PictureOption("u1_s5_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u1_s5_p2_p1_1", "dia (perempuan)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u1_s5_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u1_s5_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false)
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
            PictureOption("u1_s5_p2_p2_1", "tidak / bukan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u1_s5_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u1_s5_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u1_s5_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u1_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s5_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u1_s5_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u1_s5_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u1_s5_p2_q3_pc1_opt2", "halo", "", R.drawable.art_expr_hey_oh, true)
        )
    ),
    Exercise(
        id = "u1_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s5_p2_q3_pc2_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u1_s5_p2_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u1_s5_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u1_s5_p2_q3_pc2_opt2", "Indonesia", "", R.drawable.art_tour_passport, true)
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
        sentenceWithBlank = "________ bukan siswa, dia adalah guru.",
        options = listOf("pelajar", "halo", "dia (perempuan)", "Indonesia"),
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
        wordChips = listOf("老师:lǎoshī", "是:shì", "她不:Tābú", "她:tā", "学生:xuéshēng", "是:shì"),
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
        wordChips = listOf("印尼人:Yìnnírén", "是:shì", "她不:Tābú", "人:rén", "是:shì", "中国:Zhōngguó"),
        correctAnswer = "她不,是,中国,人,是,印尼人",
        audioToSpeak = "她不是中国人是印尼人。"
    )
)
