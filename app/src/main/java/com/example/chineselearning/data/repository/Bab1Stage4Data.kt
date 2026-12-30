package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 4: Dia & Kata Tanya
 * Kosakata: 他 (tā), 吗 (ma)
 */

val bab1Stage4Part1Exercises = listOf(
    Exercise(
        id = "u1_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是我哥哥",
        targetPinyin = "Tā shì wǒ gēge",
        targetTranslation = "Dia adalah kakak laki-laki saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("哥哥:gēge", "是:shì", "他:Tā", "我:wǒ"),
        correctAnswer = "他,是,我,哥哥",
        audioToSpeak = "他是我哥哥。"
    ),
    Exercise(
        id = "u1_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你是老师吗",
        targetPinyin = "Nǐ shì lǎoshī ma",
        targetTranslation = "Apakah kamu seorang guru?",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师:lǎoshī", "吗:ma", "是:shì", "你:Nǐ"),
        correctAnswer = "你,是,老师,吗",
        audioToSpeak = "你是老师吗。"
    ),
    Exercise(
        id = "u1_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是我哥哥",
        targetPinyin = "Tā shì wǒ gēge",
        targetTranslation = "Dia adalah kakak laki-laki saya.",
        sentenceWithBlank = "____ 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "哥哥:gēge", "是:shì", "我:wǒ"),
        correctAnswer = "他,哥哥",
        audioToSpeak = "他是我哥哥。"
    ),
    Exercise(
        id = "u1_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你是老师吗",
        targetPinyin = "Nǐ shì lǎoshī ma",
        targetTranslation = "Apakah kamu seorang guru?",
        sentenceWithBlank = "____ 是 老师 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吗:ma", "老师:lǎoshī", "是:shì"),
        correctAnswer = "你,吗",
        audioToSpeak = "你是老师吗。"
    ),
    Exercise(
        id = "u1_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "他",
        targetPinyin = "tā",
        targetTranslation = "dia (laki-laki)",
        correctAnswer = "dia (laki-laki)",
        audioToSpeak = "他",
        pictureOptions = listOf(
            PictureOption("u1_s4_p1_p1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u1_s4_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u1_s4_p1_p1_1", "dia (laki-laki)", "", R.drawable.art_work_gentleman, true),
            PictureOption("u1_s4_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u1_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吗",
        targetPinyin = "ma",
        targetTranslation = "apakah (partikel tanya)",
        correctAnswer = "apakah (partikel tanya)",
        audioToSpeak = "吗",
        pictureOptions = listOf(
            PictureOption("u1_s4_p1_p2_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u1_s4_p1_p2_1", "apakah (partikel tanya)", "", R.drawable.art_log_question, true),
            PictureOption("u1_s4_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u1_s4_p1_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u1_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s4_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u1_s4_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u1_s4_p1_q3_pc1_opt3", "halo", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u1_s4_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u1_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s4_p1_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u1_s4_p1_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u1_s4_p1_q3_pc2_opt1", "Indonesia", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s4_p1_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u1_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s4_p1_q3_1", "他", "tā", "dia (laki-laki)"),
            MatchPairItem("u1_s4_p1_q3_2", "吗", "ma", "apakah (partikel tanya)"),
            MatchPairItem("u1_s4_p1_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s4_p1_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dia (laki-laki)",
        sentenceWithBlank = "他 (________)",
        targetHanzi = "他",
        targetPinyin = "tā",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "他"
    ),
    Exercise(
        id = "u1_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apakah (partikel tanya)",
        sentenceWithBlank = "吗 (________)",
        targetHanzi = "吗",
        targetPinyin = "ma",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "吗"
    ),
    Exercise(
        id = "u1_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 我 哥哥",
        targetPinyin = "Tā shì wǒ gēge",
        targetTranslation = "Dia adalah kakak laki-laki saya.",
        options = listOf(
            "Dia adalah kakak laki-laki saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah kakak laki-laki saya.",
        audioToSpeak = "他是我哥哥。"
    ),
    Exercise(
        id = "u1_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 是 老师 吗",
        targetPinyin = "Nǐ shì lǎoshī ma",
        targetTranslation = "Apakah kamu seorang guru?",
        options = listOf(
            "Apakah kamu seorang guru?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu seorang guru?",
        audioToSpeak = "你是老师吗。"
    ),
    Exercise(
        id = "u1_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 是 我 哥哥",
        targetPinyin = "Tā shì wǒ gēge",
        targetTranslation = "Dia adalah kakak laki-laki saya.",
        sentenceWithBlank = "________ adalah kakak laki-laki saya.",
        options = listOf("pelajar", "halo", "Indonesia", "dia (laki-laki)"),
        correctAnswer = "dia (laki-laki)",
        audioToSpeak = "他是我哥哥。"
    ),
    Exercise(
        id = "u1_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah kakak laki-laki saya.",
        targetHanzi = "他 是 我 哥哥",
        targetPinyin = "Tā shì wǒ gēge",
        wordChips = listOf("哥哥:gēge", "是:shì", "他:Tā", "我:wǒ"),
        correctAnswer = "他,是,我,哥哥",
        illustrationRes = 0,
        audioToSpeak = "他是我哥哥。"
    ),
    Exercise(
        id = "u1_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apakah kamu seorang guru?",
        targetHanzi = "你 是 老师 吗",
        targetPinyin = "Nǐ shì lǎoshī ma",
        wordChips = listOf("老师:lǎoshī", "吗:ma", "是:shì", "你:Nǐ"),
        correctAnswer = "你,是,老师,吗",
        audioToSpeak = "你是老师吗。"
    )
)

val bab1Stage4Part2Exercises = listOf(
    Exercise(
        id = "u1_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "他",
        targetPinyin = "tā",
        targetTranslation = "dia (laki-laki)",
        correctAnswer = "dia (laki-laki)",
        audioToSpeak = "他",
        pictureOptions = listOf(
            PictureOption("u1_s4_p2_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u1_s4_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u1_s4_p2_p1_1", "dia (laki-laki)", "", R.drawable.art_work_gentleman, true),
            PictureOption("u1_s4_p2_p1_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u1_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吗",
        targetPinyin = "ma",
        targetTranslation = "apakah (partikel tanya)",
        correctAnswer = "apakah (partikel tanya)",
        audioToSpeak = "吗",
        pictureOptions = listOf(
            PictureOption("u1_s4_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u1_s4_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u1_s4_p2_p2_1", "apakah (partikel tanya)", "", R.drawable.art_log_question, true),
            PictureOption("u1_s4_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u1_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s4_p2_q3_pc1_opt3", "halo", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u1_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u1_s4_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u1_s4_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u1_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s4_p2_q3_pc2_opt2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u1_s4_p2_q3_pc2_opt1", "Indonesia", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s4_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u1_s4_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u1_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s4_p2_q3_1", "他", "tā", "dia (laki-laki)"),
            MatchPairItem("u1_s4_p2_q3_2", "吗", "ma", "apakah (partikel tanya)"),
            MatchPairItem("u1_s4_p2_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s4_p2_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dia (laki-laki)",
        sentenceWithBlank = "他 (________)",
        targetHanzi = "他",
        targetPinyin = "tā",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "他"
    ),
    Exercise(
        id = "u1_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apakah (partikel tanya)",
        sentenceWithBlank = "吗 (________)",
        targetHanzi = "吗",
        targetPinyin = "ma",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "吗"
    ),
    Exercise(
        id = "u1_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他是 你 的 汉语 老师 吗",
        targetPinyin = "Tāshì nǐ de Hànyǔ lǎoshī ma",
        targetTranslation = "Apakah dia guru bahasa Mandarinmu?",
        options = listOf(
            "Apakah dia guru bahasa Mandarinmu?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah dia guru bahasa Mandarinmu?",
        audioToSpeak = "他是你的汉语老师吗。"
    ),
    Exercise(
        id = "u1_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 也 是 中国 学生 吗",
        targetPinyin = "Tā yě shì Zhōngguó xuéshēng ma",
        targetTranslation = "Apakah dia juga siswa dari Tiongkok?",
        options = listOf(
            "Apakah dia juga siswa dari Tiongkok?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah dia juga siswa dari Tiongkok?",
        audioToSpeak = "他也是中国学生吗。"
    ),
    Exercise(
        id = "u1_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他是 你 的 汉语 老师 吗",
        targetPinyin = "Tāshì nǐ de Hànyǔ lǎoshī ma",
        targetTranslation = "Apakah dia guru bahasa Mandarinmu?",
        sentenceWithBlank = "Apakah ________ guru bahasa Mandarinmu?",
        options = listOf("halo", "dia (laki-laki)", "Indonesia", "pelajar"),
        correctAnswer = "dia (laki-laki)",
        audioToSpeak = "他是你的汉语老师吗。"
    ),
    Exercise(
        id = "u1_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah dia guru bahasa Mandarinmu?",
        targetHanzi = "他是 你 的 汉语 老师 吗",
        targetPinyin = "Tāshì nǐ de Hànyǔ lǎoshī ma",
        wordChips = listOf("汉语:Hànyǔ", "的:de", "你:nǐ", "吗:ma", "老师:lǎoshī", "他是:Tāshì"),
        correctAnswer = "他是,你,的,汉语,老师,吗",
        illustrationRes = 0,
        audioToSpeak = "他是你的汉语老师吗。"
    ),
    Exercise(
        id = "u1_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apakah dia juga siswa dari Tiongkok?",
        targetHanzi = "他 也 是 中国 学生 吗",
        targetPinyin = "Tā yě shì Zhōngguó xuéshēng ma",
        wordChips = listOf("学生:xuéshēng", "也:yě", "吗:ma", "中国:Zhōngguó", "他:Tā", "是:shì"),
        correctAnswer = "他,也,是,中国,学生,吗",
        audioToSpeak = "他也是中国学生吗。"
    )
)
