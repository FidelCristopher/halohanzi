package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab68Stage3Part1Exercises = listOf(
    Exercise(
        id = "u68_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是我们队长。",
        targetPinyin = "Tā shì wǒmen duìzhǎng.",
        targetTranslation = "Dia adalah ketua tim kami.",
        dialogueSpeakerText = "要遵守公司规定。",
        dialogueSpeakerPinyin = "Yào zūnshǒu gōngsī guīdìng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("队长。:duìzhǎng.", "他:Tā", "是:shì", "我们:wǒmen"),
        correctAnswer = "他,是,我们,队长。",
        audioToSpeak = "他是我们队长。"
    ),
    Exercise(
        id = "u68_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "要遵守公司规定。",
        targetPinyin = "Yào zūnshǒu gōngsī guīdìng.",
        targetTranslation = "Harus mematuhi peraturan perusahaan.",
        dialogueSpeakerText = "他是我们队长。",
        dialogueSpeakerPinyin = "Tā shì wǒmen duìzhǎng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("遵守:zūnshǒu", "要:Yào", "规定。:guīdìng.", "公司:gōngsī"),
        correctAnswer = "要,遵守,公司,规定。",
        audioToSpeak = "要遵守公司规定。"
    ),
    Exercise(
        id = "u68_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是我们队长。",
        targetPinyin = "Tā shì wǒmen duìzhǎng.",
        targetTranslation = "Dia adalah ketua tim kami.",
        sentenceWithBlank = "____ 是 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "队长。:duìzhǎng.", "是:shì", "我们:wǒmen"),
        correctAnswer = "他,队长。",
        audioToSpeak = "他是我们队长。"
    ),
    Exercise(
        id = "u68_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "要遵守公司规定。",
        targetPinyin = "Yào zūnshǒu gōngsī guīdìng.",
        targetTranslation = "Harus mematuhi peraturan perusahaan.",
        sentenceWithBlank = "____ 遵守 公司 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("要:Yào", "规定。:guīdìng.", "遵守:zūnshǒu", "公司:gōngsī"),
        correctAnswer = "要,规定。",
        audioToSpeak = "要遵守公司规定。"
    ),
    Exercise(
        id = "u68_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "管理",
        targetPinyin = "guǎnlǐ",
        targetTranslation = "Mengelola / manajemen",
        correctAnswer = "Mengelola / manajemen",
        audioToSpeak = "管理",
        pictureOptions = listOf(
            PictureOption("u68_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u68_s3_p1_opt1_1", "Mengelola / manajemen", "", R.drawable.art_edu_study, true),
            PictureOption("u68_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u68_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u68_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规定",
        targetPinyin = "guīdìng",
        targetTranslation = "Peraturan / menetapkan",
        correctAnswer = "Peraturan / menetapkan",
        audioToSpeak = "规定",
        pictureOptions = listOf(
            PictureOption("u68_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u68_s3_p1_opt2_1", "Peraturan / menetapkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u68_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u68_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u68_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队长",
        targetPinyin = "duìzhǎng",
        targetTranslation = "Ketua tim / kapten",
        correctAnswer = "Ketua tim / kapten",
        audioToSpeak = "队长",
        pictureOptions = listOf(
            PictureOption("u68_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u68_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s3_p1_q3_pc1_opt3", "Ketua tim / kapten", "", R.drawable.art_body_height, true),
            PictureOption("u68_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u68_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s3_p1_m3_1", "管理", "guǎnlǐ", "Mengelola / manajemen"),
            MatchPairItem("u68_s3_p1_m3_2", "规定", "guīdìng", "Peraturan / menetapkan"),
            MatchPairItem("u68_s3_p1_m3_3", "队长", "duìzhǎng", "Ketua tim / kapten")
        )
    ),

    Exercise(
        id = "u68_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelola / manajemen",
        sentenceWithBlank = "管理 (________)",
        targetHanzi = "管理",
        targetPinyin = "guǎnlǐ",
        correctAnswer = "guanli",
        keyboardKeys = listOf("g", "u", "a", "n", "l", "i", "e", "o", "h", "s", "t", "m"),
        audioToSpeak = "管理"
    ),

    Exercise(
        id = "u68_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peraturan / menetapkan",
        sentenceWithBlank = "规定 (________)",
        targetHanzi = "规定",
        targetPinyin = "guīdìng",
        correctAnswer = "guiding",
        keyboardKeys = listOf("g", "u", "i", "d", "n", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "规定"
    ),

    Exercise(
        id = "u68_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 我们 队长。",
        targetPinyin = "Tā shì wǒmen duìzhǎng.",
        targetTranslation = "Dia adalah ketua tim kami.",
        correctAnswer = "Dia adalah ketua tim kami.",
        audioToSpeak = "他是我们队长。",
        options = listOf(
            "Dia adalah ketua tim kami.",
            "Dia sangat bertanggung jawab pada kerja tim.",
            "Harus mematuhi peraturan perusahaan.",
            "Dia sangat pandai mengelola tim besar."
        )
    ),

    Exercise(
        id = "u68_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "要 遵守 公司 规定。",
        targetPinyin = "Yào zūnshǒu gōngsī guīdìng.",
        targetTranslation = "Harus mematuhi peraturan perusahaan.",
        correctAnswer = "Harus mematuhi peraturan perusahaan.",
        illustrationRes = 0,
        audioToSpeak = "要遵守公司规定。",
        options = listOf(
            "Harus mematuhi peraturan perusahaan.",
            "Silakan periksa email.",
            "Baca buku petunjuknya dulu ya.",
            "Saya sedang mencari data di komputer."
        )
    ),

    Exercise(
        id = "u68_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah ketua tim kami.",
        targetHanzi = "他 是 我们 队长。",
        targetPinyin = "Tā shì wǒmen duìzhǎng.",
        wordChips = listOf("队长。:duìzhǎng.", "他:Tā", "是:shì", "我们:wǒmen"),
        correctAnswer = "他,是,我们,队长。",
        illustrationRes = 0,
        audioToSpeak = "他是我们队长。"
    ),

    Exercise(
        id = "u68_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harus mematuhi peraturan perusahaan.",
        targetHanzi = "要 遵守 公司 规定。",
        targetPinyin = "Yào zūnshǒu gōngsī guīdìng.",
        wordChips = listOf("遵守:zūnshǒu", "要:Yào", "规定。:guīdìng.", "公司:gōngsī"),
        correctAnswer = "要,遵守,公司,规定。",
        audioToSpeak = "要遵守公司规定。"
    )
)

val bab68Stage3Part2Exercises = listOf(
    Exercise(
        id = "u68_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规定",
        targetPinyin = "guīdìng",
        targetTranslation = "Peraturan / menetapkan",
        correctAnswer = "Peraturan / menetapkan",
        audioToSpeak = "规定",
        pictureOptions = listOf(
            PictureOption("u68_s3_p2_opt1_1", "Peraturan / menetapkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u68_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u68_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u68_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u68_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队长",
        targetPinyin = "duìzhǎng",
        targetTranslation = "Ketua tim / kapten",
        correctAnswer = "Ketua tim / kapten",
        audioToSpeak = "队长",
        pictureOptions = listOf(
            PictureOption("u68_s3_p2_opt2_1", "Ketua tim / kapten", "", R.drawable.art_body_height, true),
            PictureOption("u68_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u68_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u68_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "管理",
        targetPinyin = "guǎnlǐ",
        targetTranslation = "Mengelola / manajemen",
        correctAnswer = "Mengelola / manajemen",
        audioToSpeak = "管理",
        pictureOptions = listOf(
            PictureOption("u68_s3_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u68_s3_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u68_s3_p2_q3_pc1_opt1", "Mengelola / manajemen", "", R.drawable.art_edu_study, true),
            PictureOption("u68_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u68_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s3_p2_m3_1", "管理", "guǎnlǐ", "Mengelola / manajemen"),
            MatchPairItem("u68_s3_p2_m3_2", "规定", "guīdìng", "Peraturan / menetapkan"),
            MatchPairItem("u68_s3_p2_m3_3", "队长", "duìzhǎng", "Ketua tim / kapten")
        )
    ),

    Exercise(
        id = "u68_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peraturan / menetapkan",
        sentenceWithBlank = "规定 (________)",
        targetHanzi = "规定",
        targetPinyin = "guīdìng",
        correctAnswer = "guiding",
        keyboardKeys = listOf("g", "u", "i", "d", "n", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "规定"
    ),

    Exercise(
        id = "u68_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ketua tim / kapten",
        sentenceWithBlank = "队长 (________)",
        targetHanzi = "队长",
        targetPinyin = "duìzhǎng",
        correctAnswer = "duizhang",
        keyboardKeys = listOf("d", "u", "i", "z", "h", "a", "n", "g", "e", "o", "s", "t"),
        audioToSpeak = "队长"
    ),

    Exercise(
        id = "u68_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 很 擅长 管理 大 团队。",
        targetPinyin = "Tā hěn shàncháng guǎnlǐ dà tuánduì.",
        targetTranslation = "Dia sangat pandai mengelola tim besar.",
        correctAnswer = "Dia sangat pandai mengelola tim besar.",
        audioToSpeak = "他很擅长管理大团队。",
        options = listOf(
            "Dia sangat pandai mengelola tim besar.",
            "Dia adalah ketua tim kami.",
            "Harus mematuhi peraturan perusahaan.",
            "Perusahaan menetapkan tidak boleh terlambat masuk kerja."
        )
    ),

    Exercise(
        id = "u68_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 规定 上班 不能 迟到。",
        targetPinyin = "Gōngsī guīdìng shàngbān bùnéng chídào.",
        targetTranslation = "Perusahaan menetapkan tidak boleh terlambat masuk kerja.",
        correctAnswer = "Perusahaan menetapkan tidak boleh terlambat masuk kerja.",
        illustrationRes = 0,
        audioToSpeak = "公司规定上班不能迟到。",
        options = listOf(
            "Perusahaan menetapkan tidak boleh terlambat masuk kerja.",
            "Baca buku petunjuknya dulu ya.",
            "Saya sedang mencari data di komputer.",
            "Tolong periksa isi kontrak dengan teliti."
        )
    ),

    Exercise(
        id = "u68_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat pandai mengelola tim besar.",
        targetHanzi = "他 很 擅长 管理 大 团队。",
        targetPinyin = "Tā hěn shàncháng guǎnlǐ dà tuánduì.",
        wordChips = listOf("团队。:tuánduì.", "大:dà", "很:hěn", "他:Tā", "擅长:shàncháng", "管理:guǎnlǐ"),
        correctAnswer = "他,很,擅长,管理,大,团队。",
        illustrationRes = 0,
        audioToSpeak = "他很擅长管理大团队。"
    ),

    Exercise(
        id = "u68_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan menetapkan tidak boleh terlambat masuk kerja.",
        targetHanzi = "公司 规定 上班 不能 迟到。",
        targetPinyin = "Gōngsī guīdìng shàngbān bùnéng chídào.",
        wordChips = listOf("公司:Gōngsī", "不能:bùnéng", "迟到。:chídào.", "上班:shàngbān", "规定:guīdìng"),
        correctAnswer = "公司,规定,上班,不能,迟到。",
        audioToSpeak = "公司规定上班不能迟到。"
    )
)
