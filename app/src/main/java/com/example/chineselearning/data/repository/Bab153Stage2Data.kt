package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage2Part1Exercises = listOf(
    Exercise(
        id = "u153_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "男女比例很均衡。",
        targetPinyin = "Nánnǚ bǐlì hěn jūnhéng.",
        targetTranslation = "Proporsi pria dan wanita sangat seimbang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("均衡。:jūnhéng.", "男女:Nánnǚ", "很:hěn", "比例:bǐlì"),
        correctAnswer = "男女,比例,很,均衡。",
        audioToSpeak = "男女比例很均衡。"
    ),
    Exercise(
        id = "u153_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们平均分配任务。",
        targetPinyin = "Wǒmen píngjūn fēnpèi rènwu.",
        targetTranslation = "Kami membagi tugas secara rata.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("分配:fēnpèi", "平均:píngjūn", "任务。:rènwu.", "我们:Wǒmen"),
        correctAnswer = "我们,平均,分配,任务。",
        audioToSpeak = "我们平均分配任务。"
    ),
    Exercise(
        id = "u153_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "男女比例很均衡。",
        targetPinyin = "Nánnǚ bǐlì hěn jūnhéng.",
        targetTranslation = "Proporsi pria dan wanita sangat seimbang.",
        sentenceWithBlank = "____ 比例 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("男女:Nánnǚ", "均衡。:jūnhéng.", "很:hěn", "比例:bǐlì"),
        correctAnswer = "男女,均衡。",
        audioToSpeak = "男女比例很均衡。"
    ),
    Exercise(
        id = "u153_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们平均分配任务。",
        targetPinyin = "Wǒmen píngjūn fēnpèi rènwu.",
        targetTranslation = "Kami membagi tugas secara rata.",
        sentenceWithBlank = "____ 平均 分配 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "任务。:rènwu.", "分配:fēnpèi", "平均:píngjūn"),
        correctAnswer = "我们,任务。",
        audioToSpeak = "我们平均分配任务。"
    ),
    Exercise(
        id = "u153_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比例",
        targetPinyin = "bǐlì",
        targetTranslation = "Proporsi / rasio",
        correctAnswer = "Proporsi / rasio",
        audioToSpeak = "比例",
        pictureOptions = listOf(
            PictureOption("u153_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u153_s2_p1_opt1_1", "Proporsi / rasio", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u153_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u153_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平均",
        targetPinyin = "píngjūn",
        targetTranslation = "Rata-rata",
        correctAnswer = "Rata-rata",
        audioToSpeak = "平均",
        pictureOptions = listOf(
            PictureOption("u153_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u153_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u153_s2_p1_opt2_1", "Rata-rata", "", R.drawable.art_edu_school, true),
            PictureOption("u153_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u153_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平衡",
        targetPinyin = "pínghéng",
        targetTranslation = "Seimbang / menyeimbangkan",
        correctAnswer = "Seimbang / menyeimbangkan",
        audioToSpeak = "平衡",
        pictureOptions = listOf(
            PictureOption("u153_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u153_s2_p1_q3_pc1_opt2", "Seimbang / menyeimbangkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u153_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s2_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u153_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s2_p1_m3_1", "比例", "bǐlì", "Proporsi / rasio"),
            MatchPairItem("u153_s2_p1_m3_2", "平均", "píngjūn", "Rata-rata"),
            MatchPairItem("u153_s2_p1_m3_3", "平衡", "pínghéng", "Seimbang / menyeimbangkan")
        )
    ),

    Exercise(
        id = "u153_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Proporsi / rasio",
        sentenceWithBlank = "比例 (________)",
        targetHanzi = "比例",
        targetPinyin = "bǐlì",
        correctAnswer = "bili",
        keyboardKeys = listOf("b", "i", "l", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "比例"
    ),

    Exercise(
        id = "u153_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rata-rata",
        sentenceWithBlank = "平均 (________)",
        targetHanzi = "平均",
        targetPinyin = "píngjūn",
        correctAnswer = "pingjun",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "平均"
    ),

    Exercise(
        id = "u153_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "男女 比例 很 均衡。",
        targetPinyin = "Nánnǚ bǐlì hěn jūnhéng.",
        targetTranslation = "Proporsi pria dan wanita sangat seimbang.",
        correctAnswer = "Proporsi pria dan wanita sangat seimbang.",
        audioToSpeak = "男女比例很均衡。",
        options = listOf(
            "Proporsi pria dan wanita sangat seimbang.",
            "Pekerjaan dan kehidupan harus tetap seimbang.",
            "Suhu rata-rata musim panas di sini 30 derajat.",
            "Bayi itu sudah bisa membilang angka."
        )
    ),

    Exercise(
        id = "u153_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 平均 分配 任务。",
        targetPinyin = "Wǒmen píngjūn fēnpèi rènwu.",
        targetTranslation = "Kami membagi tugas secara rata.",
        correctAnswer = "Kami membagi tugas secara rata.",
        illustrationRes = 0,
        audioToSpeak = "我们平均分配任务。",
        options = listOf(
            "Kami membagi tugas secara rata.",
            "Di langit ada tak terhitung bintang.",
            "Tiongkok memiliki lebih dari satu miliar penduduk.",
            "Saya menghitung tiga kali semuanya benar."
        )
    ),

    Exercise(
        id = "u153_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proporsi pria dan wanita sangat seimbang.",
        targetHanzi = "男女 比例 很 均衡。",
        targetPinyin = "Nánnǚ bǐlì hěn jūnhéng.",
        wordChips = listOf("均衡。:jūnhéng.", "男女:Nánnǚ", "很:hěn", "比例:bǐlì"),
        correctAnswer = "男女,比例,很,均衡。",
        illustrationRes = 0,
        audioToSpeak = "男女比例很均衡。"
    ),

    Exercise(
        id = "u153_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami membagi tugas secara rata.",
        targetHanzi = "我们 平均 分配 任务。",
        targetPinyin = "Wǒmen píngjūn fēnpèi rènwu.",
        wordChips = listOf("分配:fēnpèi", "平均:píngjūn", "任务。:rènwu.", "我们:Wǒmen"),
        correctAnswer = "我们,平均,分配,任务。",
        audioToSpeak = "我们平均分配任务。"
    )
)

val bab153Stage2Part2Exercises = listOf(
    Exercise(
        id = "u153_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平均",
        targetPinyin = "píngjūn",
        targetTranslation = "Rata-rata",
        correctAnswer = "Rata-rata",
        audioToSpeak = "平均",
        pictureOptions = listOf(
            PictureOption("u153_s2_p2_opt1_1", "Rata-rata", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u153_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u153_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u153_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u153_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平衡",
        targetPinyin = "pínghéng",
        targetTranslation = "Seimbang / menyeimbangkan",
        correctAnswer = "Seimbang / menyeimbangkan",
        audioToSpeak = "平衡",
        pictureOptions = listOf(
            PictureOption("u153_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s2_p2_opt2_1", "Seimbang / menyeimbangkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u153_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u153_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比例",
        targetPinyin = "bǐlì",
        targetTranslation = "Proporsi / rasio",
        correctAnswer = "Proporsi / rasio",
        audioToSpeak = "比例",
        pictureOptions = listOf(
            PictureOption("u153_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u153_s2_p2_q3_pc1_opt1", "Proporsi / rasio", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u153_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s2_p2_m3_1", "比例", "bǐlì", "Proporsi / rasio"),
            MatchPairItem("u153_s2_p2_m3_2", "平均", "píngjūn", "Rata-rata"),
            MatchPairItem("u153_s2_p2_m3_3", "平衡", "pínghéng", "Seimbang / menyeimbangkan")
        )
    ),

    Exercise(
        id = "u153_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rata-rata",
        sentenceWithBlank = "平均 (________)",
        targetHanzi = "平均",
        targetPinyin = "píngjūn",
        correctAnswer = "pingjun",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "平均"
    ),

    Exercise(
        id = "u153_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seimbang / menyeimbangkan",
        sentenceWithBlank = "平衡 (________)",
        targetHanzi = "平衡",
        targetPinyin = "pínghéng",
        correctAnswer = "pingheng",
        keyboardKeys = listOf("p", "i", "n", "g", "h", "e", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "平衡"
    ),

    Exercise(
        id = "u153_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 和 生活 要 保持 平衡。",
        targetPinyin = "Gōngzuò hé shēnghuó yào bǎochí pínghéng.",
        targetTranslation = "Pekerjaan dan kehidupan harus tetap seimbang.",
        correctAnswer = "Pekerjaan dan kehidupan harus tetap seimbang.",
        audioToSpeak = "工作和生活要保持平衡。",
        options = listOf(
            "Pekerjaan dan kehidupan harus tetap seimbang.",
            "Suhu rata-rata musim panas di sini 30 derajat.",
            "Bayi itu sudah bisa membilang angka.",
            "Di langit ada tak terhitung bintang."
        )
    ),

    Exercise(
        id = "u153_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 夏天 平均 气温 三十 度。",
        targetPinyin = "Zhèlǐ xiàtiān píngjūn qìwēn sānshí dù.",
        targetTranslation = "Suhu rata-rata musim panas di sini 30 derajat.",
        correctAnswer = "Suhu rata-rata musim panas di sini 30 derajat.",
        illustrationRes = 0,
        audioToSpeak = "这里夏天平均气温三十度。",
        options = listOf(
            "Suhu rata-rata musim panas di sini 30 derajat.",
            "Tiongkok memiliki lebih dari satu miliar penduduk.",
            "Saya menghitung tiga kali semuanya benar.",
            "Pinjamkan saya penggaris sebentar."
        )
    ),

    Exercise(
        id = "u153_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan dan kehidupan harus tetap seimbang.",
        targetHanzi = "工作 和 生活 要 保持 平衡。",
        targetPinyin = "Gōngzuò hé shēnghuó yào bǎochí pínghéng.",
        wordChips = listOf("平衡。:pínghéng.", "工作:Gōngzuò", "保持:bǎochí", "和:hé", "要:yào", "生活:shēnghuó"),
        correctAnswer = "工作,和,生活,要,保持,平衡。",
        illustrationRes = 0,
        audioToSpeak = "工作和生活要保持平衡。"
    ),

    Exercise(
        id = "u153_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu rata-rata musim panas di sini 30 derajat.",
        targetHanzi = "这里 夏天 平均 气温 三十 度。",
        targetPinyin = "Zhèlǐ xiàtiān píngjūn qìwēn sānshí dù.",
        wordChips = listOf("夏天:xiàtiān", "平均:píngjūn", "度。:dù.", "气温:qìwēn", "三十:sānshí", "这里:Zhèlǐ"),
        correctAnswer = "这里,夏天,平均,气温,三十,度。",
        audioToSpeak = "这里夏天平均气温三十度。"
    )
)
