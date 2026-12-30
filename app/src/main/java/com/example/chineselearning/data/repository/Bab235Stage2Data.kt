package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 235 - Stage 2: Perkembangan, Prospek & Revolusi
 * Kosakata: 进展 (jìnzhǎn), 前景 (qiánjǐng), 革命 (gémìng)
 */

val bab235Stage2Part1Exercises = listOf(
    Exercise(
        id = "u235_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "最近你的研究有什么新进展吗",
        targetPinyin = "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma",
        targetTranslation = "Belakangan ini apakah penelitianmu ada perkembangan baru?",
        dialogueSpeakerText = "清洁能源行业的发展前景很好",
        dialogueSpeakerPinyin = "Qīngjié néngyuán hángyè de fāzhǎn qiánjǐng hěn hǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "吗:ma", "你的:nǐde", "什么:shénme", "新:xīn", "进展:jìnzhǎn", "研究:yánjiū", "最近:Zuìjìn"),
        correctAnswer = "最近,你的,研究,有,什么,新,进展,吗",
        audioToSpeak = "最近你的研究有什么新进展吗。"
    ),
    Exercise(
        id = "u235_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清洁能源行业的发展前景很好",
        targetPinyin = "Qīngjié néngyuán hángyè de fāzhǎn qiánjǐng hěn hǎo",
        targetTranslation = "Prospek perkembangan industri energi bersih sangat bagus.",
        dialogueSpeakerText = "最近你的研究有什么新进展吗",
        dialogueSpeakerPinyin = "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好:hǎo", "能源:néngyuán", "前景:qiánjǐng", "很:hěn", "发展:fāzhǎn", "的:de", "行业:hángyè", "清洁:Qīngjié"),
        correctAnswer = "清洁,能源,行业,的,发展,前景,很,好",
        audioToSpeak = "清洁能源行业的发展前景很好。"
    ),
    Exercise(
        id = "u235_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "最近你的研究有什么新进展吗",
        targetPinyin = "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma",
        targetTranslation = "Belakangan ini apakah penelitianmu ada perkembangan baru?",
        sentenceWithBlank = "____ 你的 研究 有 什么 新 进展 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("最近:Zuìjìn", "吗:ma", "有:yǒu", "你的:nǐde"),
        correctAnswer = "最近,吗",
        audioToSpeak = "最近你的研究有什么新进展吗。"
    ),
    Exercise(
        id = "u235_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清洁能源行业的发展前景很好",
        targetPinyin = "Qīngjié néngyuán hángyè de fāzhǎn qiánjǐng hěn hǎo",
        targetTranslation = "Prospek perkembangan industri energi bersih sangat bagus.",
        sentenceWithBlank = "____ 能源 行业 的 发展 前景 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清洁:Qīngjié", "好:hǎo", "能源:néngyuán", "前景:qiánjǐng"),
        correctAnswer = "清洁,好",
        audioToSpeak = "清洁能源行业的发展前景很好。"
    ),
    Exercise(
        id = "u235_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进展",
        targetPinyin = "jìnzhǎn",
        targetTranslation = "perkembangan",
        correctAnswer = "perkembangan",
        audioToSpeak = "进展",
        pictureOptions = listOf(
            PictureOption("u235_s2_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u235_s2_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u235_s2_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u235_s2_p1_p1_1", "perkembangan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u235_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前景",
        targetPinyin = "qiánjǐng",
        targetTranslation = "prospek masa depan",
        correctAnswer = "prospek masa depan",
        audioToSpeak = "前景",
        pictureOptions = listOf(
            PictureOption("u235_s2_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u235_s2_p1_p2_1", "prospek masa depan", "", R.drawable.art_gram_future, true),
            PictureOption("u235_s2_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u235_s2_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u235_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u235_s2_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u235_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u235_s2_p1_q3_pc1_opt2", "langkah / tahapan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s2_p1_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u235_s2_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u235_s2_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u235_s2_p1_q3_pc2_opt4", "awal / pendahuluan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s2_p1_q3_1", "进展", "jìnzhǎn", "perkembangan"),
            MatchPairItem("u235_s2_p1_q3_2", "前景", "qiánjǐng", "prospek masa depan"),
            MatchPairItem("u235_s2_p1_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s2_p1_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perkembangan",
        sentenceWithBlank = "进展 (________)",
        targetHanzi = "进展",
        targetPinyin = "jìnzhǎn",
        correctAnswer = "jinzhan",
        keyboardKeys = listOf("j", "i", "n", "z", "h", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "进展"
    ),
    Exercise(
        id = "u235_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prospek masa depan",
        sentenceWithBlank = "前景 (________)",
        targetHanzi = "前景",
        targetPinyin = "qiánjǐng",
        correctAnswer = "qianjing",
        keyboardKeys = listOf("q", "i", "a", "n", "j", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "前景"
    ),
    Exercise(
        id = "u235_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 你的 研究 有 什么 新 进展 吗",
        targetPinyin = "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma",
        targetTranslation = "Belakangan ini apakah penelitianmu ada perkembangan baru?",
        options = listOf(
            "Belakangan ini apakah penelitianmu ada perkembangan baru?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belakangan ini apakah penelitianmu ada perkembangan baru?",
        audioToSpeak = "最近你的研究有什么新进展吗。"
    ),
    Exercise(
        id = "u235_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清洁 能源 行业 的 发展 前景 很 好",
        targetPinyin = "Qīngjié néngyuán hángyè de fāzhǎn qiánjǐng hěn hǎo",
        targetTranslation = "Prospek perkembangan industri energi bersih sangat bagus.",
        options = listOf(
            "Prospek perkembangan industri energi bersih sangat bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Prospek perkembangan industri energi bersih sangat bagus.",
        audioToSpeak = "清洁能源行业的发展前景很好。"
    ),
    Exercise(
        id = "u235_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "最近 你的 研究 有 什么 新 进展 吗",
        targetPinyin = "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma",
        targetTranslation = "Belakangan ini apakah penelitianmu ada perkembangan baru?",
        sentenceWithBlank = "Belakangan ini apakah penelitianmu ada ________ baru?",
        options = listOf("awal", "langkah", "perkembangan", "progres"),
        correctAnswer = "perkembangan",
        audioToSpeak = "最近你的研究有什么新进展吗。"
    ),
    Exercise(
        id = "u235_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belakangan ini apakah penelitianmu ada perkembangan baru?",
        targetHanzi = "最近 你的 研究 有 什么 新 进展 吗",
        targetPinyin = "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma",
        wordChips = listOf("有:yǒu", "吗:ma", "你的:nǐde", "什么:shénme", "新:xīn", "进展:jìnzhǎn", "研究:yánjiū", "最近:Zuìjìn"),
        correctAnswer = "最近,你的,研究,有,什么,新,进展,吗",
        illustrationRes = 0,
        audioToSpeak = "最近你的研究有什么新进展吗。"
    ),
    Exercise(
        id = "u235_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Prospek perkembangan industri energi bersih sangat bagus.",
        targetHanzi = "清洁 能源 行业 的 发展 前景 很 好",
        targetPinyin = "Qīngjié néngyuán hángyè de fāzhǎn qiánjǐng hěn hǎo",
        wordChips = listOf("好:hǎo", "能源:néngyuán", "前景:qiánjǐng", "很:hěn", "发展:fāzhǎn", "的:de", "行业:hángyè", "清洁:Qīngjié"),
        correctAnswer = "清洁,能源,行业,的,发展,前景,很,好",
        audioToSpeak = "清洁能源行业的发展前景很好。"
    )
)

val bab235Stage2Part2Exercises = listOf(
    Exercise(
        id = "u235_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前景",
        targetPinyin = "qiánjǐng",
        targetTranslation = "prospek masa depan",
        correctAnswer = "prospek masa depan",
        audioToSpeak = "前景",
        pictureOptions = listOf(
            PictureOption("u235_s2_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u235_s2_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u235_s2_p2_p1_1", "prospek masa depan", "", R.drawable.art_gram_future, true),
            PictureOption("u235_s2_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u235_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "革命",
        targetPinyin = "gémìng",
        targetTranslation = "revolusi",
        correctAnswer = "revolusi",
        audioToSpeak = "革命",
        pictureOptions = listOf(
            PictureOption("u235_s2_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u235_s2_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u235_s2_p2_p2_1", "revolusi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u235_s2_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u235_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s2_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u235_s2_p2_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u235_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u235_s2_p2_q3_pc1_opt1", "langkah / tahapan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s2_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u235_s2_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u235_s2_p2_q3_pc2_opt2", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s2_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u235_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s2_p2_q3_1", "前景", "qiánjǐng", "prospek masa depan"),
            MatchPairItem("u235_s2_p2_q3_2", "革命", "gémìng", "revolusi"),
            MatchPairItem("u235_s2_p2_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s2_p2_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prospek masa depan",
        sentenceWithBlank = "前景 (________)",
        targetHanzi = "前景",
        targetPinyin = "qiánjǐng",
        correctAnswer = "qianjing",
        keyboardKeys = listOf("q", "i", "a", "n", "j", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "前景"
    ),
    Exercise(
        id = "u235_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "revolusi",
        sentenceWithBlank = "革命 (________)",
        targetHanzi = "革命",
        targetPinyin = "gémìng",
        correctAnswer = "geming",
        keyboardKeys = listOf("g", "e", "m", "i", "n", "a", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "革命"
    ),
    Exercise(
        id = "u235_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "信息 技术 带来 了 一 场 科技 革命",
        targetPinyin = "Xìnxī jìshù dàilái le yì chǎng kējì gémìng",
        targetTranslation = "Teknologi informasi membawa sebuah revolusi teknologi.",
        options = listOf(
            "Teknologi informasi membawa sebuah revolusi teknologi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teknologi informasi membawa sebuah revolusi teknologi.",
        audioToSpeak = "信息技术带来了一场科技革命。"
    ),
    Exercise(
        id = "u235_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谈判 取得 了 积极 的 进展",
        targetPinyin = "Tánpàn qǔdé le jījí de jìnzhǎn",
        targetTranslation = "Negosiasi mencapai perkembangan yang positif.",
        options = listOf(
            "Negosiasi mencapai perkembangan yang positif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Negosiasi mencapai perkembangan yang positif.",
        audioToSpeak = "谈判取得了积极的进展。"
    ),
    Exercise(
        id = "u235_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "信息 技术 带来 了 一 场 科技 革命",
        targetPinyin = "Xìnxī jìshù dàilái le yì chǎng kējì gémìng",
        targetTranslation = "Teknologi informasi membawa sebuah revolusi teknologi.",
        sentenceWithBlank = "Arti dari 「前景」 adalah ________.",
        options = listOf("progres", "awal", "prospek masa depan", "langkah"),
        correctAnswer = "prospek masa depan",
        audioToSpeak = "信息技术带来了一场科技革命。"
    ),
    Exercise(
        id = "u235_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknologi informasi membawa sebuah revolusi teknologi.",
        targetHanzi = "信息 技术 带来 了 一 场 科技 革命",
        targetPinyin = "Xìnxī jìshù dàilái le yì chǎng kējì gémìng",
        wordChips = listOf("一:yì", "技术:jìshù", "场:chǎng", "信息:Xìnxī", "科技:kējì", "革命:gémìng", "了:le", "带来:dàilái"),
        correctAnswer = "信息,技术,带来,了,一,场,科技,革命",
        illustrationRes = 0,
        audioToSpeak = "信息技术带来了一场科技革命。"
    ),
    Exercise(
        id = "u235_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Negosiasi mencapai perkembangan yang positif.",
        targetHanzi = "谈判 取得 了 积极 的 进展",
        targetPinyin = "Tánpàn qǔdé le jījí de jìnzhǎn",
        wordChips = listOf("的:de", "积极:jījí", "谈判:Tánpàn", "进展:jìnzhǎn", "取得:qǔdé", "了:le"),
        correctAnswer = "谈判,取得,了,积极,的,进展",
        audioToSpeak = "谈判取得了积极的进展。"
    )
)
