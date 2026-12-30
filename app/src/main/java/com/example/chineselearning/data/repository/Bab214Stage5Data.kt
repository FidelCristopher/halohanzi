package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab214Stage5Part1Exercises = listOf(
    Exercise(
        id = "u214_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外出旅行安全是首要考虑的因素",
        targetPinyin = "Wàichū lǚxíng ānquán shì shǒuyào kǎolǜ de yīnsù",
        targetTranslation = "Bepergian wisata, keselamatan adalah faktor utama.",
        dialogueSpeakerText = "高等数学是我们专业的必修课",
        dialogueSpeakerPinyin = "Gāoděng shùxué shì wǒmen zhuānyè de bìxiū kè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("旅行:lǚxíng", "考虑:kǎolǜ", "首要:shǒuyào", "的:de", "是:shì", "安全:ānquán", "外出:Wàichū", "因素:yīnsù"),
        correctAnswer = "外出,旅行,安全,是,首要,考虑,的,因素",
        audioToSpeak = "外出旅行安全是首要考虑的因素"
    ),
    Exercise(
        id = "u214_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "高等数学是我们专业的必修课",
        targetPinyin = "Gāoděng shùxué shì wǒmen zhuānyè de bìxiū kè",
        targetTranslation = "Matematika lanjutan adalah mata kuliah wajib jurusan kami.",
        dialogueSpeakerText = "外出旅行安全是首要考虑的因素",
        dialogueSpeakerPinyin = "Wàichū lǚxíng ānquán shì shǒuyào kǎolǜ de yīnsù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("课:kè", "高等:Gāoděng", "我们:wǒmen", "的:de", "数学:shùxué", "专业:zhuānyè", "是:shì", "必修:bìxiū"),
        correctAnswer = "高等,数学,是,我们,专业,的,必修,课",
        audioToSpeak = "高等数学是我们专业的必修课"
    ),
    Exercise(
        id = "u214_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外出旅行安全是首要考虑的因素",
        targetPinyin = "Wàichū lǚxíng ānquán shì shǒuyào kǎolǜ de yīnsù",
        targetTranslation = "Bepergian wisata, keselamatan adalah faktor utama.",
        sentenceWithBlank = "____ 旅行 安全 是 首要 考虑 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外出:Wàichū", "因素:yīnsù", "旅行:lǚxíng", "考虑:kǎolǜ"),
        correctAnswer = "外出,因素",
        audioToSpeak = "外出旅行安全是首要考虑的因素"
    ),
    Exercise(
        id = "u214_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "高等数学是我们专业的必修课",
        targetPinyin = "Gāoděng shùxué shì wǒmen zhuānyè de bìxiū kè",
        targetTranslation = "Matematika lanjutan adalah mata kuliah wajib jurusan kami.",
        sentenceWithBlank = "____ 数学 是 我们 专业 的 必修 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("高等:Gāoděng", "课:kè", "我们:wǒmen", "的:de"),
        correctAnswer = "高等,课",
        audioToSpeak = "高等数学是我们专业的必修课"
    ),
    Exercise(
        id = "u214_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首要",
        targetPinyin = "shǒuyào",
        targetTranslation = "utama / paling penting",
        correctAnswer = "utama / paling penting",
        audioToSpeak = "首要",
        pictureOptions = listOf(
            PictureOption("u214_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u214_s5_p1_opt1_1", "utama / paling penting", "", R.drawable.art_pos_front, true),
            PictureOption("u214_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u214_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u214_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必修",
        targetPinyin = "bìxiū",
        targetTranslation = "wajib (mata kuliah)",
        correctAnswer = "wajib (mata kuliah)",
        audioToSpeak = "必修",
        pictureOptions = listOf(
            PictureOption("u214_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u214_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u214_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u214_s5_p1_opt2_1", "wajib (mata kuliah)", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u214_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修订",
        targetPinyin = "xiūdìng",
        targetTranslation = "merevisi / menyempurnakan",
        correctAnswer = "merevisi / menyempurnakan",
        audioToSpeak = "修订",
        pictureOptions = listOf(
            PictureOption("u214_s5_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u214_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u214_s5_p1_q3_pc1_opt2", "merevisi / menyempurnakan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u214_s5_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u214_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s5_p1_m3_1", "首要", "shǒuyào", "utama / paling penting"),
            MatchPairItem("u214_s5_p1_m3_2", "必修", "bìxiū", "wajib (mata kuliah)"),
            MatchPairItem("u214_s5_p1_m3_3", "修订", "xiūdìng", "merevisi / menyempurnakan")
        )
    ),

    Exercise(
        id = "u214_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utama / paling penting",
        sentenceWithBlank = "首要 (________)",
        targetHanzi = "首要",
        targetPinyin = "shǒuyào",
        correctAnswer = "shouyao",
        keyboardKeys = listOf("s", "h", "o", "u", "y", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "首要"
    ),

    Exercise(
        id = "u214_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wajib (mata kuliah)",
        sentenceWithBlank = "必修 (________)",
        targetHanzi = "必修",
        targetPinyin = "bìxiū",
        correctAnswer = "bixiu",
        keyboardKeys = listOf("b", "i", "x", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "必修"
    ),

    Exercise(
        id = "u214_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外出 旅行 安全 是 首要 考虑 的 因素",
        targetPinyin = "Wàichū lǚxíng ānquán shì shǒuyào kǎolǜ de yīnsù",
        targetTranslation = "Bepergian wisata, keselamatan adalah faktor utama.",
        correctAnswer = "Bepergian wisata, keselamatan adalah faktor utama.",
        audioToSpeak = "外出旅行安全是首要考虑的因素",
        options = listOf(
            "Bepergian wisata, keselamatan adalah faktor utama.",
            "Sebuah senyuman tulus bisa mendekatkan jarak antarmanusia.",
            "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
            "Dalam kerja tim harus mematuhi pengaturan bersama."
        )
    ),

    Exercise(
        id = "u214_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "高等 数学 是 我们 专业 的 必修 课",
        targetPinyin = "Gāoděng shùxué shì wǒmen zhuānyè de bìxiū kè",
        targetTranslation = "Matematika lanjutan adalah mata kuliah wajib jurusan kami.",
        correctAnswer = "Matematika lanjutan adalah mata kuliah wajib jurusan kami.",
        illustrationRes = 0,
        audioToSpeak = "高等数学是我们专业的必修课",
        options = listOf(
            "Matematika lanjutan adalah mata kuliah wajib jurusan kami.",
            "Tim editor sedang merevisi edisi baru kamus ini.",
            "Meningkatkan kualitas produk adalah tugas utama perusahaan saat ini.",
            "Menghadapi kesulitan tidak boleh lari, harus berani hadapi."
        )
    ),

    Exercise(
        id = "u214_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bepergian wisata, keselamatan adalah faktor utama.",
        targetHanzi = "外出 旅行 安全 是 首要 考虑 的 因素",
        targetPinyin = "Wàichū lǚxíng ānquán shì shǒuyào kǎolǜ de yīnsù",
        wordChips = listOf("旅行:lǚxíng", "考虑:kǎolǜ", "首要:shǒuyào", "的:de", "是:shì", "安全:ānquán", "外出:Wàichū", "因素:yīnsù"),
        correctAnswer = "外出,旅行,安全,是,首要,考虑,的,因素",
        illustrationRes = 0,
        audioToSpeak = "外出旅行安全是首要考虑的因素"
    ),

    Exercise(
        id = "u214_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matematika lanjutan adalah mata kuliah wajib jurusan kami.",
        targetHanzi = "高等 数学 是 我们 专业 的 必修 课",
        targetPinyin = "Gāoděng shùxué shì wǒmen zhuānyè de bìxiū kè",
        wordChips = listOf("课:kè", "高等:Gāoděng", "我们:wǒmen", "的:de", "数学:shùxué", "专业:zhuānyè", "是:shì", "必修:bìxiū"),
        correctAnswer = "高等,数学,是,我们,专业,的,必修,课",
        audioToSpeak = "高等数学是我们专业的必修课"
    )
)

val bab214Stage5Part2Exercises = listOf(
    Exercise(
        id = "u214_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必修",
        targetPinyin = "bìxiū",
        targetTranslation = "wajib (mata kuliah)",
        correctAnswer = "wajib (mata kuliah)",
        audioToSpeak = "必修",
        pictureOptions = listOf(
            PictureOption("u214_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u214_s5_p2_opt1_1", "wajib (mata kuliah)", "", R.drawable.art_edu_classroom, true),
            PictureOption("u214_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u214_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u214_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修订",
        targetPinyin = "xiūdìng",
        targetTranslation = "merevisi / menyempurnakan",
        correctAnswer = "merevisi / menyempurnakan",
        audioToSpeak = "修订",
        pictureOptions = listOf(
            PictureOption("u214_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u214_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u214_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u214_s5_p2_opt2_1", "merevisi / menyempurnakan", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u214_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首要",
        targetPinyin = "shǒuyào",
        targetTranslation = "utama / paling penting",
        correctAnswer = "utama / paling penting",
        audioToSpeak = "首要",
        pictureOptions = listOf(
            PictureOption("u214_s5_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u214_s5_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u214_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u214_s5_p2_q3_pc1_opt1", "utama / paling penting", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u214_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s5_p2_m3_1", "首要", "shǒuyào", "utama / paling penting"),
            MatchPairItem("u214_s5_p2_m3_2", "必修", "bìxiū", "wajib (mata kuliah)"),
            MatchPairItem("u214_s5_p2_m3_3", "修订", "xiūdìng", "merevisi / menyempurnakan")
        )
    ),

    Exercise(
        id = "u214_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wajib (mata kuliah)",
        sentenceWithBlank = "必修 (________)",
        targetHanzi = "必修",
        targetPinyin = "bìxiū",
        correctAnswer = "bixiu",
        keyboardKeys = listOf("b", "i", "x", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "必修"
    ),

    Exercise(
        id = "u214_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merevisi / menyempurnakan",
        sentenceWithBlank = "修订 (________)",
        targetHanzi = "修订",
        targetPinyin = "xiūdìng",
        correctAnswer = "xiuding",
        keyboardKeys = listOf("x", "i", "u", "d", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "修订"
    ),

    Exercise(
        id = "u214_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "编辑 团队 正在 修订 这 本 词典 的 新版",
        targetPinyin = "Biānjí tuánduì zhèngzài xiūdìng zhè běn cídiǎn de xīnbǎn",
        targetTranslation = "Tim editor sedang merevisi edisi baru kamus ini.",
        correctAnswer = "Tim editor sedang merevisi edisi baru kamus ini.",
        audioToSpeak = "编辑团队正在修订这本词典的新版",
        options = listOf(
            "Tim editor sedang merevisi edisi baru kamus ini.",
            "Keahlian caturnya luar biasa, saya sungguh salut padanya.",
            "Dalam kerja tim harus mematuhi pengaturan bersama.",
            "Obat flu ini harap diminum dengan air hangat setelah makan."
        )
    ),

    Exercise(
        id = "u214_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "提高 产品 质量 是 公司 当前 的 首要 任务",
        targetPinyin = "Tígāo chǎnpǐn zhìliàng shì gōngsī dāngqián de shǒuyào rènwu",
        targetTranslation = "Meningkatkan kualitas produk adalah tugas utama perusahaan saat ini.",
        correctAnswer = "Meningkatkan kualitas produk adalah tugas utama perusahaan saat ini.",
        illustrationRes = 0,
        audioToSpeak = "提高产品质量是公司当前的首要任务",
        options = listOf(
            "Meningkatkan kualitas produk adalah tugas utama perusahaan saat ini.",
            "Tim editor sedang merevisi edisi baru kamus ini.",
            "Menghadapi kesulitan tidak boleh lari, harus berani hadapi.",
            "Pencuri baru hendak kabur langsung dihadang satpam."
        )
    ),

    Exercise(
        id = "u214_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim editor sedang merevisi edisi baru kamus ini.",
        targetHanzi = "编辑 团队 正在 修订 这 本 词典 的 新版",
        targetPinyin = "Biānjí tuánduì zhèngzài xiūdìng zhè běn cídiǎn de xīnbǎn",
        wordChips = listOf("新版:xīnbǎn", "正在:zhèngzài", "的:de", "本:běn", "词典:cídiǎn", "这:zhè", "修订:xiūdìng", "团队:tuánduì", "编辑:Biānjí"),
        correctAnswer = "编辑,团队,正在,修订,这,本,词典,的,新版",
        illustrationRes = 0,
        audioToSpeak = "编辑团队正在修订这本词典的新版"
    ),

    Exercise(
        id = "u214_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meningkatkan kualitas produk adalah tugas utama perusahaan saat ini.",
        targetHanzi = "提高 产品 质量 是 公司 当前 的 首要 任务",
        targetPinyin = "Tígāo chǎnpǐn zhìliàng shì gōngsī dāngqián de shǒuyào rènwu",
        wordChips = listOf("产品:chǎnpǐn", "当前:dāngqián", "任务:rènwu", "是:shì", "首要:shǒuyào", "的:de", "质量:zhìliàng", "提高:Tígāo", "公司:gōngsī"),
        correctAnswer = "提高,产品,质量,是,公司,当前,的,首要,任务",
        audioToSpeak = "提高产品质量是公司当前的首要任务"
    )
)
