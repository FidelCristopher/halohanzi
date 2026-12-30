package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 3: Kamu & Tiongkok
 * Kosakata: 你 (nǐ), 中国 (Zhōngguó)
 */

val bab1Stage3Part1Exercises = listOf(
    Exercise(
        id = "u1_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你是哪国人",
        targetPinyin = "Nǐ shì nǎguó rén",
        targetTranslation = "Kamu orang negara mana?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "人:rén", "是:shì", "哪国:nǎguó"),
        correctAnswer = "你,是,哪国,人",
        audioToSpeak = "你是哪国人。"
    ),
    Exercise(
        id = "u1_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很喜欢中国",
        targetPinyin = "Wǒ hěn xǐhuan Zhōngguó",
        targetTranslation = "Saya sangat suka Tiongkok.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("中国:Zhōngguó", "很:hěn", "我:Wǒ", "喜欢:xǐhuan"),
        correctAnswer = "我,很,喜欢,中国",
        audioToSpeak = "我很喜欢中国。"
    ),
    Exercise(
        id = "u1_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你是哪国人",
        targetPinyin = "Nǐ shì nǎguó rén",
        targetTranslation = "Kamu orang negara mana?",
        sentenceWithBlank = "____ 是 哪国 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "人:rén", "是:shì", "哪国:nǎguó"),
        correctAnswer = "你,人",
        audioToSpeak = "你是哪国人。"
    ),
    Exercise(
        id = "u1_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很喜欢中国",
        targetPinyin = "Wǒ hěn xǐhuan Zhōngguó",
        targetTranslation = "Saya sangat suka Tiongkok.",
        sentenceWithBlank = "____ 很 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "中国:Zhōngguó", "很:hěn", "喜欢:xǐhuan"),
        correctAnswer = "我,中国",
        audioToSpeak = "我很喜欢中国。"
    ),
    Exercise(
        id = "u1_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你",
        targetPinyin = "nǐ",
        targetTranslation = "kamu",
        correctAnswer = "kamu",
        audioToSpeak = "你",
        pictureOptions = listOf(
            PictureOption("u1_s3_p1_p1_1", "kamu", "", R.drawable.art_edu_study, true),
            PictureOption("u1_s3_p1_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u1_s3_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u1_s3_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u1_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中国",
        targetPinyin = "Zhōngguó",
        targetTranslation = "Tiongkok",
        correctAnswer = "Tiongkok",
        audioToSpeak = "中国",
        pictureOptions = listOf(
            PictureOption("u1_s3_p1_p2_1", "Tiongkok", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s3_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u1_s3_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u1_s3_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u1_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s3_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u1_s3_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u1_s3_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u1_s3_p1_q3_pc1_opt3", "halo", "", R.drawable.art_expr_hey_oh, true)
        )
    ),
    Exercise(
        id = "u1_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s3_p1_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u1_s3_p1_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u1_s3_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u1_s3_p1_q3_pc2_opt4", "Indonesia", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u1_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s3_p1_q3_1", "你", "nǐ", "kamu"),
            MatchPairItem("u1_s3_p1_q3_2", "中国", "Zhōngguó", "Tiongkok"),
            MatchPairItem("u1_s3_p1_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s3_p1_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamu",
        sentenceWithBlank = "你 (________)",
        targetHanzi = "你",
        targetPinyin = "nǐ",
        correctAnswer = "ni",
        keyboardKeys = listOf("n", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "你"
    ),
    Exercise(
        id = "u1_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tiongkok",
        sentenceWithBlank = "中国 (________)",
        targetHanzi = "中国",
        targetPinyin = "Zhōngguó",
        correctAnswer = "zhongguo",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "u", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "中国"
    ),
    Exercise(
        id = "u1_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 是 哪国 人",
        targetPinyin = "Nǐ shì nǎguó rén",
        targetTranslation = "Kamu orang negara mana?",
        options = listOf(
            "Kamu orang negara mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu orang negara mana?",
        audioToSpeak = "你是哪国人。"
    ),
    Exercise(
        id = "u1_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 中国",
        targetPinyin = "Wǒ hěn xǐhuan Zhōngguó",
        targetTranslation = "Saya sangat suka Tiongkok.",
        options = listOf(
            "Saya sangat suka Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat suka Tiongkok.",
        audioToSpeak = "我很喜欢中国。"
    ),
    Exercise(
        id = "u1_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 是 哪国 人",
        targetPinyin = "Nǐ shì nǎguó rén",
        targetTranslation = "Kamu orang negara mana?",
        sentenceWithBlank = "________ orang negara mana?",
        options = listOf("halo", "Indonesia", "kamu", "pelajar"),
        correctAnswer = "kamu",
        audioToSpeak = "你是哪国人。"
    ),
    Exercise(
        id = "u1_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu orang negara mana?",
        targetHanzi = "你 是 哪国 人",
        targetPinyin = "Nǐ shì nǎguó rén",
        wordChips = listOf("你:Nǐ", "人:rén", "是:shì", "哪国:nǎguó"),
        correctAnswer = "你,是,哪国,人",
        illustrationRes = 0,
        audioToSpeak = "你是哪国人。"
    ),
    Exercise(
        id = "u1_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sangat suka Tiongkok.",
        targetHanzi = "我 很 喜欢 中国",
        targetPinyin = "Wǒ hěn xǐhuan Zhōngguó",
        wordChips = listOf("中国:Zhōngguó", "很:hěn", "我:Wǒ", "喜欢:xǐhuan"),
        correctAnswer = "我,很,喜欢,中国",
        audioToSpeak = "我很喜欢中国。"
    )
)

val bab1Stage3Part2Exercises = listOf(
    Exercise(
        id = "u1_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你",
        targetPinyin = "nǐ",
        targetTranslation = "kamu",
        correctAnswer = "kamu",
        audioToSpeak = "你",
        pictureOptions = listOf(
            PictureOption("u1_s3_p2_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u1_s3_p2_p1_1", "kamu", "", R.drawable.art_two_friends, true),
            PictureOption("u1_s3_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u1_s3_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u1_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中国",
        targetPinyin = "Zhōngguó",
        targetTranslation = "Tiongkok",
        correctAnswer = "Tiongkok",
        audioToSpeak = "中国",
        pictureOptions = listOf(
            PictureOption("u1_s3_p2_p2_1", "Tiongkok", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s3_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u1_s3_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u1_s3_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u1_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s3_p2_q3_pc1_opt4", "halo", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u1_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u1_s3_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u1_s3_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u1_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s3_p2_q3_pc2_opt4", "Indonesia", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s3_p2_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u1_s3_p2_q3_pc2_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u1_s3_p2_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u1_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s3_p2_q3_1", "你", "nǐ", "kamu"),
            MatchPairItem("u1_s3_p2_q3_2", "中国", "Zhōngguó", "Tiongkok"),
            MatchPairItem("u1_s3_p2_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s3_p2_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamu",
        sentenceWithBlank = "你 (________)",
        targetHanzi = "你",
        targetPinyin = "nǐ",
        correctAnswer = "ni",
        keyboardKeys = listOf("n", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "你"
    ),
    Exercise(
        id = "u1_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tiongkok",
        sentenceWithBlank = "中国 (________)",
        targetHanzi = "中国",
        targetPinyin = "Zhōngguó",
        correctAnswer = "zhongguo",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "u", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "中国"
    ),
    Exercise(
        id = "u1_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 是 中国 大学 学生 吗",
        targetPinyin = "Nǐ shì Zhōngguó dàxué xuéshēng ma",
        targetTranslation = "Apakah kamu mahasiswa di Tiongkok?",
        options = listOf(
            "Apakah kamu mahasiswa di Tiongkok?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu mahasiswa di Tiongkok?",
        audioToSpeak = "你是中国大学学生吗。"
    ),
    Exercise(
        id = "u1_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 去 中国 学 中文",
        targetPinyin = "Wǒ xiǎng qù Zhōngguó xué Zhōngwén",
        targetTranslation = "Saya ingin pergi ke Tiongkok belajar bahasa Mandarin.",
        options = listOf(
            "Saya ingin pergi ke Tiongkok belajar bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya ingin pergi ke Tiongkok belajar bahasa Mandarin.",
        audioToSpeak = "我想去中国学中文。"
    ),
    Exercise(
        id = "u1_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 是 中国 大学 学生 吗",
        targetPinyin = "Nǐ shì Zhōngguó dàxué xuéshēng ma",
        targetTranslation = "Apakah kamu mahasiswa di Tiongkok?",
        sentenceWithBlank = "Apakah ________ mahasiswa di Tiongkok?",
        options = listOf("pelajar", "Indonesia", "halo", "kamu"),
        correctAnswer = "kamu",
        audioToSpeak = "你是中国大学学生吗。"
    ),
    Exercise(
        id = "u1_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu mahasiswa di Tiongkok?",
        targetHanzi = "你 是 中国 大学 学生 吗",
        targetPinyin = "Nǐ shì Zhōngguó dàxué xuéshēng ma",
        wordChips = listOf("吗:ma", "中国:Zhōngguó", "是:shì", "你:Nǐ", "学生:xuéshēng", "大学:dàxué"),
        correctAnswer = "你,是,中国,大学,学生,吗",
        illustrationRes = 0,
        audioToSpeak = "你是中国大学学生吗。"
    ),
    Exercise(
        id = "u1_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya ingin pergi ke Tiongkok belajar bahasa Mandarin.",
        targetHanzi = "我 想 去 中国 学 中文",
        targetPinyin = "Wǒ xiǎng qù Zhōngguó xué Zhōngwén",
        wordChips = listOf("学:xué", "中国:Zhōngguó", "想:xiǎng", "我:Wǒ", "去:qù", "中文:Zhōngwén"),
        correctAnswer = "我,想,去,中国,学,中文",
        audioToSpeak = "我想去中国学中文。"
    )
)
