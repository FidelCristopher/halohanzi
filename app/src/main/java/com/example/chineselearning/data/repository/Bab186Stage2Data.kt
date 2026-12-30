package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab186Stage2Part1Exercises = listOf(
    Exercise(
        id = "u186_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他对这份工作充满了激情",
        targetPinyin = "Tā duì zhè fèn gōngzuò chōngmǎn le jīqíng",
        targetTranslation = "Dia penuh gairah terhadap pekerjaan ini.",
        dialogueSpeakerText = "这个问题的核心很明确",
        dialogueSpeakerPinyin = "Zhège wèntí de héxīn hěn míngquè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "工作:gōngzuò", "充满:chōngmǎn", "了:le", "激情:jīqíng", "份:fèn", "这:zhè", "对:duì"),
        correctAnswer = "他,对,这,份,工作,充满,了,激情",
        audioToSpeak = "他对这份工作充满了激情"
    ),
    Exercise(
        id = "u186_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个问题的核心很明确",
        targetPinyin = "Zhège wèntí de héxīn hěn míngquè",
        targetTranslation = "Inti dari masalah ini sangat jelas.",
        dialogueSpeakerText = "他对这份工作充满了激情",
        dialogueSpeakerPinyin = "Tā duì zhè fèn gōngzuò chōngmǎn le jīqíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("问题:wèntí", "核心:héxīn", "这个:Zhège", "很:hěn", "明确:míngquè", "的:de"),
        correctAnswer = "这个,问题,的,核心,很,明确",
        audioToSpeak = "这个问题的核心很明确"
    ),
    Exercise(
        id = "u186_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他对这份工作充满了激情",
        targetPinyin = "Tā duì zhè fèn gōngzuò chōngmǎn le jīqíng",
        targetTranslation = "Dia penuh gairah terhadap pekerjaan ini.",
        sentenceWithBlank = "____ 对 这 份 工作 充满 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "激情:jīqíng", "工作:gōngzuò", "充满:chōngmǎn"),
        correctAnswer = "他,激情",
        audioToSpeak = "他对这份工作充满了激情"
    ),
    Exercise(
        id = "u186_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个问题的核心很明确",
        targetPinyin = "Zhège wèntí de héxīn hěn míngquè",
        targetTranslation = "Inti dari masalah ini sangat jelas.",
        sentenceWithBlank = "____ 问题 的 核心 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "明确:míngquè", "问题:wèntí", "核心:héxīn"),
        correctAnswer = "这个,明确",
        audioToSpeak = "这个问题的核心很明确"
    ),
    Exercise(
        id = "u186_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激情",
        targetPinyin = "jīqíng",
        targetTranslation = "gairah / semangat membara",
        correctAnswer = "gairah / semangat membara",
        audioToSpeak = "激情",
        pictureOptions = listOf(
            PictureOption("u186_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u186_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u186_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u186_s2_p1_opt1_1", "gairah / semangat membara", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u186_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "核心",
        targetPinyin = "héxīn",
        targetTranslation = "inti / pusat",
        correctAnswer = "inti / pusat",
        audioToSpeak = "核心",
        pictureOptions = listOf(
            PictureOption("u186_s2_p1_opt2_1", "inti / pusat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u186_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u186_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u186_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u186_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内涵",
        targetPinyin = "nèihán",
        targetTranslation = "makna mendalam / substansi",
        correctAnswer = "makna mendalam / substansi",
        audioToSpeak = "内涵",
        pictureOptions = listOf(
            PictureOption("u186_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u186_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u186_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u186_s2_p1_q3_pc1_opt1", "makna mendalam / substansi", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u186_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s2_p1_m3_1", "激情", "jīqíng", "gairah / semangat membara"),
            MatchPairItem("u186_s2_p1_m3_2", "核心", "héxīn", "inti / pusat"),
            MatchPairItem("u186_s2_p1_m3_3", "内涵", "nèihán", "makna mendalam / substansi")
        )
    ),

    Exercise(
        id = "u186_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gairah / semangat membara",
        sentenceWithBlank = "激情 (________)",
        targetHanzi = "激情",
        targetPinyin = "jīqíng",
        correctAnswer = "jiqing",
        keyboardKeys = listOf("j", "i", "q", "n", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "激情"
    ),

    Exercise(
        id = "u186_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "inti / pusat",
        sentenceWithBlank = "核心 (________)",
        targetHanzi = "核心",
        targetPinyin = "héxīn",
        correctAnswer = "hexin",
        keyboardKeys = listOf("h", "e", "x", "i", "n", "a", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "核心"
    ),

    Exercise(
        id = "u186_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 对 这 份 工作 充满 了 激情",
        targetPinyin = "Tā duì zhè fèn gōngzuò chōngmǎn le jīqíng",
        targetTranslation = "Dia penuh gairah terhadap pekerjaan ini.",
        correctAnswer = "Dia penuh gairah terhadap pekerjaan ini.",
        audioToSpeak = "他对这份工作充满了激情",
        options = listOf(
            "Dia penuh gairah terhadap pekerjaan ini.",
            "Makna budaya buku ini sangat kaya.",
            "Anak muda harus punya semangat dalam bekerja.",
            "Saya sungguh mengagumi kesabaran dan keberaniannya."
        )
    ),

    Exercise(
        id = "u186_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 问题 的 核心 很 明确",
        targetPinyin = "Zhège wèntí de héxīn hěn míngquè",
        targetTranslation = "Inti dari masalah ini sangat jelas.",
        correctAnswer = "Inti dari masalah ini sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "这个问题的核心很明确",
        options = listOf(
            "Inti dari masalah ini sangat jelas.",
            "Tindakannya ini membuat semua orang terharu.",
            "Situasi saat itu lebih rumit dari bayangan.",
            "Tindakannya yang tenang meraih kekaguman semua orang."
        )
    ),

    Exercise(
        id = "u186_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia penuh gairah terhadap pekerjaan ini.",
        targetHanzi = "他 对 这 份 工作 充满 了 激情",
        targetPinyin = "Tā duì zhè fèn gōngzuò chōngmǎn le jīqíng",
        wordChips = listOf("他:Tā", "工作:gōngzuò", "充满:chōngmǎn", "了:le", "激情:jīqíng", "份:fèn", "这:zhè", "对:duì"),
        correctAnswer = "他,对,这,份,工作,充满,了,激情",
        illustrationRes = 0,
        audioToSpeak = "他对这份工作充满了激情"
    ),

    Exercise(
        id = "u186_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Inti dari masalah ini sangat jelas.",
        targetHanzi = "这个 问题 的 核心 很 明确",
        targetPinyin = "Zhège wèntí de héxīn hěn míngquè",
        wordChips = listOf("问题:wèntí", "核心:héxīn", "这个:Zhège", "很:hěn", "明确:míngquè", "的:de"),
        correctAnswer = "这个,问题,的,核心,很,明确",
        audioToSpeak = "这个问题的核心很明确"
    )
)

val bab186Stage2Part2Exercises = listOf(
    Exercise(
        id = "u186_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "核心",
        targetPinyin = "héxīn",
        targetTranslation = "inti / pusat",
        correctAnswer = "inti / pusat",
        audioToSpeak = "核心",
        pictureOptions = listOf(
            PictureOption("u186_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u186_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u186_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u186_s2_p2_opt1_1", "inti / pusat", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u186_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内涵",
        targetPinyin = "nèihán",
        targetTranslation = "makna mendalam / substansi",
        correctAnswer = "makna mendalam / substansi",
        audioToSpeak = "内涵",
        pictureOptions = listOf(
            PictureOption("u186_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u186_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u186_s2_p2_opt2_1", "makna mendalam / substansi", "", R.drawable.art_pos_in, true),
            PictureOption("u186_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u186_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激情",
        targetPinyin = "jīqíng",
        targetTranslation = "gairah / semangat membara",
        correctAnswer = "gairah / semangat membara",
        audioToSpeak = "激情",
        pictureOptions = listOf(
            PictureOption("u186_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u186_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u186_s2_p2_q3_pc1_opt3", "gairah / semangat membara", "", R.drawable.art_gram_future, true),
            PictureOption("u186_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u186_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s2_p2_m3_1", "激情", "jīqíng", "gairah / semangat membara"),
            MatchPairItem("u186_s2_p2_m3_2", "核心", "héxīn", "inti / pusat"),
            MatchPairItem("u186_s2_p2_m3_3", "内涵", "nèihán", "makna mendalam / substansi")
        )
    ),

    Exercise(
        id = "u186_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "inti / pusat",
        sentenceWithBlank = "核心 (________)",
        targetHanzi = "核心",
        targetPinyin = "héxīn",
        correctAnswer = "hexin",
        keyboardKeys = listOf("h", "e", "x", "i", "n", "a", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "核心"
    ),

    Exercise(
        id = "u186_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makna mendalam / substansi",
        sentenceWithBlank = "内涵 (________)",
        targetHanzi = "内涵",
        targetPinyin = "nèihán",
        correctAnswer = "neihan",
        keyboardKeys = listOf("n", "e", "i", "h", "a", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "内涵"
    ),

    Exercise(
        id = "u186_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 书 的 文化 内涵 非常 丰富",
        targetPinyin = "Zhè běn shū de wénhuà nèihán fēicháng fēngfù",
        targetTranslation = "Makna budaya buku ini sangat kaya.",
        correctAnswer = "Makna budaya buku ini sangat kaya.",
        audioToSpeak = "这本书的文化内涵非常丰富",
        options = listOf(
            "Makna budaya buku ini sangat kaya.",
            "Anak muda harus punya semangat dalam bekerja.",
            "Saya sungguh mengagumi kesabaran dan keberaniannya.",
            "Tindakannya ini membuat semua orang terharu."
        )
    ),

    Exercise(
        id = "u186_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "年轻 人 做 事 要 有 激情",
        targetPinyin = "Niánqīng rén zuò shì yào yǒu jīqíng",
        targetTranslation = "Anak muda harus punya semangat dalam bekerja.",
        correctAnswer = "Anak muda harus punya semangat dalam bekerja.",
        illustrationRes = 0,
        audioToSpeak = "年轻人做事要有激情",
        options = listOf(
            "Anak muda harus punya semangat dalam bekerja.",
            "Situasi saat itu lebih rumit dari bayangan.",
            "Tindakannya yang tenang meraih kekaguman semua orang.",
            "Suara ibu saat berbicara selalu sangat lembut."
        )
    ),

    Exercise(
        id = "u186_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makna budaya buku ini sangat kaya.",
        targetHanzi = "这 本 书 的 文化 内涵 非常 丰富",
        targetPinyin = "Zhè běn shū de wénhuà nèihán fēicháng fēngfù",
        wordChips = listOf("这:Zhè", "内涵:nèihán", "文化:wénhuà", "本:běn", "非常:fēicháng", "的:de", "书:shū", "丰富:fēngfù"),
        correctAnswer = "这,本,书,的,文化,内涵,非常,丰富",
        illustrationRes = 0,
        audioToSpeak = "这本书的文化内涵非常丰富"
    ),

    Exercise(
        id = "u186_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak muda harus punya semangat dalam bekerja.",
        targetHanzi = "年轻 人 做 事 要 有 激情",
        targetPinyin = "Niánqīng rén zuò shì yào yǒu jīqíng",
        wordChips = listOf("做:zuò", "要:yào", "激情:jīqíng", "事:shì", "年轻:Niánqīng", "有:yǒu", "人:rén"),
        correctAnswer = "年轻,人,做,事,要,有,激情",
        audioToSpeak = "年轻人做事要有激情"
    )
)
