package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab31Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (爱人 -> pasangan)
    Exercise(
        id = "u31_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan",
        correctAnswer = "pasangan",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s1_p1_opt1", "pasangan", "", R.drawable.art_person_guru, true),
            PictureOption("u31_s1_p1_opt2", "suami", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u31_s1_p1_opt3", "istri", "", R.drawable.ic_work_lady, false),
            PictureOption("u31_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia dan pasangannya memiliki hubungan sangat baik.)
    Exercise(
        id = "u31_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dan pasangannya memiliki hubungan sangat baik.",
        targetHanzi = "他 和 爱人 感情 很 好。",
        targetPinyin = "Tā hé àiren gǎnqíng hěn hǎo.",
        wordChips = listOf("他:tā", "和:hé", "爱人:àiren", "感情:gǎnqíng", "很:hěn", "好。:hǎo.", "夫妻:fūqī"),
        correctAnswer = "他,和,爱人,感情,很,好。",
        audioToSpeak = "他和爱人感情很好。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pasangan & Pasutri)
    Exercise(
        id = "u31_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p1_m1", "爱人", "àiren", "pasangan"),
            MatchPairItem("u31_s1_p1_m2", "夫妻", "fūqī", "suami istri"),
            MatchPairItem("u31_s1_p1_m3", "感情", "gǎnqíng", "hubungan perasaan"),
            MatchPairItem("u31_s1_p1_m4", "很好", "hěn hǎo", "sangat baik")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (pasangan -> àiren)
    Exercise(
        id = "u31_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasangan",
        sentenceWithBlank = "爱人 (________)",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        correctAnswer = "airen",
        keyboardKeys = listOf("a", "i", "r", "e", "n", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "爱人"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka adalah sepasang suami istri muda.",
        targetHanzi = "他们 是 一 对 年轻 的 夫妻。",
        targetPinyin = "Tāmen shì yí duì niánqīng de fūqī.",
        wordChips = listOf("他们:tāmen", "是:shì", "一:yí", "对:duì", "年轻:niánqīng", "的:de", "夫妻。:fūqī.", "爱人:àiren"),
        correctAnswer = "他们,是,一,对,年轻,的,夫妻。",
        illustrationRes = 0,
        audioToSpeak = "他们是一对年轻的夫妻。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 对 夫妻 非常 幸福。",
        targetPinyin = "Nà duì fūqī fēicháng xìngfú.",
        targetTranslation = "Pasangan suami istri itu sangat bahagia.",
        correctAnswer = "Nà duì fūqī fēicháng xìngfú.\n那 对 夫妻 非常 幸福。",
        options = listOf(
            "Nà duì fūqī fēicháng xìngfú.\n那 对 夫妻 非常 幸福。",
            "Nà duì fūqī bú tài xìngfú.\n那 对 夫妻 不 太 幸福。",
            "Nà liǎng gè rén fēicháng xìngfú.\n那 两 个 人 非常 幸福。"
        ),
        audioToSpeak = "那对夫妻非常幸福。"
    ),

    // 7. Soal 7: Pilihan Gambar (夫妻 -> suami istri)
    Exercise(
        id = "u31_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s1_p1_opt7_1", "suami istri", "", R.drawable.ic_fam_family_group, true),
            PictureOption("u31_s1_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s1_p1_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (suami istri -> fūqī)
    Exercise(
        id = "u31_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suami istri",
        sentenceWithBlank = "夫妻 (________)",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        correctAnswer = "fuqi",
        keyboardKeys = listOf("f", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "夫妻"
    ),

    // 9. Soal 9: Susun Kalimat (Pasangan saya bekerja di rumah sakit.)
    Exercise(
        id = "u31_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasangan saya bekerja di rumah sakit.",
        targetHanzi = "我 的 爱人 在 医院 工作。",
        targetPinyin = "Wǒ de àiren zài yīyuàn gōngzuò.",
        wordChips = listOf("我:wǒ", "的:de", "爱人:àiren", "在:zài", "医院:yīyuàn", "工作。:gōngzuò.", "学校:xuéxiào"),
        correctAnswer = "我,的,爱人,在,医院,工作。",
        audioToSpeak = "我的爱人在医院工作。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pasangan & Pasutri)
    Exercise(
        id = "u31_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p1_m10_1", "爱人", "àiren", "pasangan"),
            MatchPairItem("u31_s1_p1_m10_2", "夫妻", "fūqī", "suami istri"),
            MatchPairItem("u31_s1_p1_m10_3", "医院", "yīyuàn", "rumah sakit"),
            MatchPairItem("u31_s1_p1_m10_4", "工作", "gōngzuò", "bekerja")
        )
    )
)

val bab31Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (结婚 -> menikah)
    Exercise(
        id = "u31_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结婚",
        targetPinyin = "jiéhūn",
        targetTranslation = "menikah",
        correctAnswer = "menikah",
        audioToSpeak = "结婚",
        pictureOptions = listOf(
            PictureOption("u31_s1_p2_opt1", "menikah", "", R.drawable.ic_fam_family_group, true),
            PictureOption("u31_s1_p2_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s1_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kakak laki-laki saya bulan depan akan menikah.)
    Exercise(
        id = "u31_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki saya bulan depan akan menikah.",
        targetHanzi = "我 哥哥 下 个 月 要 结婚 了。",
        targetPinyin = "Wǒ gēge xià gè yuè yào jiéhūn le.",
        wordChips = listOf("我:wǒ", "哥哥:gēge", "下:xià", "个:gè", "月:yuè", "要:yào", "结婚:jiéhūn", "了。:le.", "姐妹:jiěmèi"),
        correctAnswer = "我,哥哥,下,个,月,要,结婚,了。",
        audioToSpeak = "我哥哥下个月要结婚了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menikah & Saudari)
    Exercise(
        id = "u31_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p2_m1", "结婚", "jiéhūn", "menikah"),
            MatchPairItem("u31_s1_p2_m2", "姐妹", "jiěmèi", "saudari perempuan"),
            MatchPairItem("u31_s1_p2_m3", "哥哥", "gēge", "kakak laki-laki"),
            MatchPairItem("u31_s1_p2_m4", "下个月", "xià gè yuè", "bulan depan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menikah -> jiéhūn)
    Exercise(
        id = "u31_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikah",
        sentenceWithBlank = "结婚 (________)",
        targetHanzi = "结婚",
        targetPinyin = "jiéhūn",
        correctAnswer = "jiehun",
        keyboardKeys = listOf("j", "i", "e", "h", "u", "n", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "结婚"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka berdua seperti saudara kandung perempuan.",
        targetHanzi = "她们 俩 就 像 亲 姐妹 一样。",
        targetPinyin = "Tāmen liǎ jiù xiàng qīn jiěmèi yíyàng.",
        wordChips = listOf("她们:tāmen", "俩:liǎ", "就:jiù", "像:xiàng", "亲:qīn", "姐妹:jiěmèi", "一样。:yíyàng.", "爱人:àiren"),
        correctAnswer = "她们,俩,就,像,亲,姐妹,一样。",
        illustrationRes = 0,
        audioToSpeak = "她们俩就像亲姐妹一样。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 打算 什么 时候 结婚 ？",
        targetPinyin = "Nǐ dǎsuàn shénme shíhou jiéhūn ?",
        targetTranslation = "Kapan kamu berencana untuk menikah?",
        correctAnswer = "Nǐ dǎsuàn shénme shíhou jiéhūn ?\n你 打算 什么 时候 结婚 ？",
        options = listOf(
            "Nǐ dǎsuàn shénme shíhou jiéhūn ?\n你 打算 什么 时候 结婚 ？",
            "Nǐ dǎsuàn shénmeshíhou qù jiéhūn ?\n你 打算 什么时候 去 结婚 ？",
            "Tā dǎsuàn míngnián zhǔnbèi jiéhūn .\n他 打算 明年 准备 结婚 。"
        ),
        audioToSpeak = "你打算什么时候结婚？"
    ),

    // 7. Soal 7: Pilihan Gambar (姐妹 -> saudari perempuan)
    Exercise(
        id = "u31_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐妹",
        targetPinyin = "jiěmèi",
        targetTranslation = "saudari perempuan",
        correctAnswer = "saudari perempuan",
        audioToSpeak = "姐妹",
        pictureOptions = listOf(
            PictureOption("u31_s1_p2_opt7_1", "saudari perempuan", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s1_p2_opt7_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s1_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (saudari perempuan -> jiěmèi)
    Exercise(
        id = "u31_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saudari perempuan",
        sentenceWithBlank = "姐妹 (________)",
        targetHanzi = "姐妹",
        targetPinyin = "jiěmèi",
        correctAnswer = "jiemei",
        keyboardKeys = listOf("j", "i", "e", "m", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "姐妹"
    ),

    // 9. Soal 9: Susun Kalimat (Hubungan saudari mereka sangat baik.)
    Exercise(
        id = "u31_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hubungan saudari mereka sangat baik.",
        targetHanzi = "她们 姐妹 关系 非常 好。",
        targetPinyin = "Tāmen jiěmèi guānxì fēicháng hǎo.",
        wordChips = listOf("她们:tāmen", "姐妹:jiěmèi", "关系:guānxì", "非常:fēicháng", "好。:hǎo.", "结婚:jiéhūn"),
        correctAnswer = "她们,姐妹,关系,非常,好。",
        audioToSpeak = "她们姐妹关系非常好。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menikah & Saudari)
    Exercise(
        id = "u31_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p2_m10_1", "结婚", "jiéhūn", "menikah"),
            MatchPairItem("u31_s1_p2_m10_2", "姐妹", "jiěmèi", "saudari perempuan"),
            MatchPairItem("u31_s1_p2_m10_3", "打算", "dǎsuàn", "berencana"),
            MatchPairItem("u31_s1_p2_m10_4", "亲密", "qīnmì", "akrab / dekat")
        )
    )
)
