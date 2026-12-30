package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab226Stage1Part1Exercises = listOf(
    Exercise(
        id = "u226_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人工智能正在深刻改变我们的工作方式",
        targetPinyin = "Réngōngzhìnéng zhèngzài shēnkè gǎibiàn wǒmen de gōngzuò fāngshì",
        targetTranslation = "Kecerdasan buatan sedang mengubah cara kerja kita secara mendalam.",
        dialogueSpeakerText = "现在许多博物馆都实现了数字化展示",
        dialogueSpeakerPinyin = "Xiànzài xǔduō bówùguǎn dōu shíxiàn le shùzìhuà zhǎnshì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工作:gōngzuò", "改变:gǎibiàn", "方式:fāngshì", "我们:wǒmen", "的:de", "人工智能:Réngōngzhìnéng", "深刻:shēnkè", "正在:zhèngzài"),
        correctAnswer = "人工智能,正在,深刻,改变,我们,的,工作,方式",
        audioToSpeak = "人工智能正在深刻改变我们的工作方式"
    ),
    Exercise(
        id = "u226_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在许多博物馆都实现了数字化展示",
        targetPinyin = "Xiànzài xǔduō bówùguǎn dōu shíxiàn le shùzìhuà zhǎnshì",
        targetTranslation = "Sekarang banyak museum sudah menerapkan pameran digital.",
        dialogueSpeakerText = "人工智能正在深刻改变我们的工作方式",
        dialogueSpeakerPinyin = "Réngōngzhìnéng zhèngzài shēnkè gǎibiàn wǒmen de gōngzuò fāngshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("数字化:shùzìhuà", "展示:zhǎnshì", "博物馆:bówùguǎn", "许多:xǔduō", "实现:shíxiàn", "现在:Xiànzài", "了:le", "都:dōu"),
        correctAnswer = "现在,许多,博物馆,都,实现,了,数字化,展示",
        audioToSpeak = "现在许多博物馆都实现了数字化展示"
    ),
    Exercise(
        id = "u226_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人工智能正在深刻改变我们的工作方式",
        targetPinyin = "Réngōngzhìnéng zhèngzài shēnkè gǎibiàn wǒmen de gōngzuò fāngshì",
        targetTranslation = "Kecerdasan buatan sedang mengubah cara kerja kita secara mendalam.",
        sentenceWithBlank = "____ 正在 深刻 改变 我们 的 工作 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人工智能:Réngōngzhìnéng", "方式:fāngshì", "工作:gōngzuò", "改变:gǎibiàn"),
        correctAnswer = "人工智能,方式",
        audioToSpeak = "人工智能正在深刻改变我们的工作方式"
    ),
    Exercise(
        id = "u226_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在许多博物馆都实现了数字化展示",
        targetPinyin = "Xiànzài xǔduō bówùguǎn dōu shíxiàn le shùzìhuà zhǎnshì",
        targetTranslation = "Sekarang banyak museum sudah menerapkan pameran digital.",
        sentenceWithBlank = "____ 许多 博物馆 都 实现 了 数字化 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "展示:zhǎnshì", "数字化:shùzìhuà", "博物馆:bówùguǎn"),
        correctAnswer = "现在,展示",
        audioToSpeak = "现在许多博物馆都实现了数字化展示"
    ),
    Exercise(
        id = "u226_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人工智能",
        targetPinyin = "réngōngzhìnéng",
        targetTranslation = "kecerdasan buatan (AI)",
        correctAnswer = "kecerdasan buatan (AI)",
        audioToSpeak = "人工智能",
        pictureOptions = listOf(
            PictureOption("u226_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u226_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u226_s1_p1_opt1_1", "kecerdasan buatan (AI)", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u226_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u226_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数字化",
        targetPinyin = "shùzìhuà",
        targetTranslation = "digitalisasi",
        correctAnswer = "digitalisasi",
        audioToSpeak = "数字化",
        pictureOptions = listOf(
            PictureOption("u226_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u226_s1_p1_opt2_1", "digitalisasi", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u226_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u226_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u226_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模拟",
        targetPinyin = "mónǐ",
        targetTranslation = "simulasi / meniru",
        correctAnswer = "simulasi / meniru",
        audioToSpeak = "模拟",
        pictureOptions = listOf(
            PictureOption("u226_s1_p1_q3_pc1_opt2", "simulasi / meniru", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u226_s1_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u226_s1_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u226_s1_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u226_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s1_p1_m3_1", "人工智能", "réngōngzhìnéng", "kecerdasan buatan (AI)"),
            MatchPairItem("u226_s1_p1_m3_2", "数字化", "shùzìhuà", "digitalisasi"),
            MatchPairItem("u226_s1_p1_m3_3", "模拟", "mónǐ", "simulasi / meniru")
        )
    ),

    Exercise(
        id = "u226_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecerdasan buatan (AI)",
        sentenceWithBlank = "人工智能 (________)",
        targetHanzi = "人工智能",
        targetPinyin = "réngōngzhìnéng",
        correctAnswer = "rengongzhineng",
        keyboardKeys = listOf("r", "e", "n", "g", "o", "z", "h", "i", "a", "u", "s", "t"),
        audioToSpeak = "人工智能"
    ),

    Exercise(
        id = "u226_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "digitalisasi",
        sentenceWithBlank = "数字化 (________)",
        targetHanzi = "数字化",
        targetPinyin = "shùzìhuà",
        correctAnswer = "shuzihua",
        keyboardKeys = listOf("s", "h", "u", "z", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "数字化"
    ),

    Exercise(
        id = "u226_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人工智能 正在 深刻 改变 我们 的 工作 方式",
        targetPinyin = "Réngōngzhìnéng zhèngzài shēnkè gǎibiàn wǒmen de gōngzuò fāngshì",
        targetTranslation = "Kecerdasan buatan sedang mengubah cara kerja kita secara mendalam.",
        correctAnswer = "Kecerdasan buatan sedang mengubah cara kerja kita secara mendalam.",
        audioToSpeak = "人工智能正在深刻改变我们的工作方式",
        options = listOf(
            "Kecerdasan buatan sedang mengubah cara kerja kita secara mendalam.",
            "Bermain Go adalah kegiatan yang sangat melatih kecerdasan.",
            "Harap periksa teliti jumlah nominal di tagihan.",
            "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas."
        )
    ),

    Exercise(
        id = "u226_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 许多 博物馆 都 实现 了 数字化 展示",
        targetPinyin = "Xiànzài xǔduō bówùguǎn dōu shíxiàn le shùzìhuà zhǎnshì",
        targetTranslation = "Sekarang banyak museum sudah menerapkan pameran digital.",
        correctAnswer = "Sekarang banyak museum sudah menerapkan pameran digital.",
        illustrationRes = 0,
        audioToSpeak = "现在许多博物馆都实现了数字化展示",
        options = listOf(
            "Sekarang banyak museum sudah menerapkan pameran digital.",
            "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas.",
            "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
            "Seiring tibanya musim semi bunga-bunga mekar di taman."
        )
    ),

    Exercise(
        id = "u226_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kecerdasan buatan sedang mengubah cara kerja kita secara mendalam.",
        targetHanzi = "人工智能 正在 深刻 改变 我们 的 工作 方式",
        targetPinyin = "Réngōngzhìnéng zhèngzài shēnkè gǎibiàn wǒmen de gōngzuò fāngshì",
        wordChips = listOf("工作:gōngzuò", "改变:gǎibiàn", "方式:fāngshì", "我们:wǒmen", "的:de", "人工智能:Réngōngzhìnéng", "深刻:shēnkè", "正在:zhèngzài"),
        correctAnswer = "人工智能,正在,深刻,改变,我们,的,工作,方式",
        illustrationRes = 0,
        audioToSpeak = "人工智能正在深刻改变我们的工作方式"
    ),

    Exercise(
        id = "u226_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang banyak museum sudah menerapkan pameran digital.",
        targetHanzi = "现在 许多 博物馆 都 实现 了 数字化 展示",
        targetPinyin = "Xiànzài xǔduō bówùguǎn dōu shíxiàn le shùzìhuà zhǎnshì",
        wordChips = listOf("数字化:shùzìhuà", "展示:zhǎnshì", "博物馆:bówùguǎn", "许多:xǔduō", "实现:shíxiàn", "现在:Xiànzài", "了:le", "都:dōu"),
        correctAnswer = "现在,许多,博物馆,都,实现,了,数字化,展示",
        audioToSpeak = "现在许多博物馆都实现了数字化展示"
    )
)

val bab226Stage1Part2Exercises = listOf(
    Exercise(
        id = "u226_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数字化",
        targetPinyin = "shùzìhuà",
        targetTranslation = "digitalisasi",
        correctAnswer = "digitalisasi",
        audioToSpeak = "数字化",
        pictureOptions = listOf(
            PictureOption("u226_s1_p2_opt1_1", "digitalisasi", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u226_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u226_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u226_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u226_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模拟",
        targetPinyin = "mónǐ",
        targetTranslation = "simulasi / meniru",
        correctAnswer = "simulasi / meniru",
        audioToSpeak = "模拟",
        pictureOptions = listOf(
            PictureOption("u226_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u226_s1_p2_opt2_1", "simulasi / meniru", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u226_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u226_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u226_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人工智能",
        targetPinyin = "réngōngzhìnéng",
        targetTranslation = "kecerdasan buatan (AI)",
        correctAnswer = "kecerdasan buatan (AI)",
        audioToSpeak = "人工智能",
        pictureOptions = listOf(
            PictureOption("u226_s1_p2_q3_pc1_opt3", "kecerdasan buatan (AI)", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u226_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u226_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u226_s1_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u226_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s1_p2_m3_1", "人工智能", "réngōngzhìnéng", "kecerdasan buatan (AI)"),
            MatchPairItem("u226_s1_p2_m3_2", "数字化", "shùzìhuà", "digitalisasi"),
            MatchPairItem("u226_s1_p2_m3_3", "模拟", "mónǐ", "simulasi / meniru")
        )
    ),

    Exercise(
        id = "u226_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "digitalisasi",
        sentenceWithBlank = "数字化 (________)",
        targetHanzi = "数字化",
        targetPinyin = "shùzìhuà",
        correctAnswer = "shuzihua",
        keyboardKeys = listOf("s", "h", "u", "z", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "数字化"
    ),

    Exercise(
        id = "u226_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "simulasi / meniru",
        sentenceWithBlank = "模拟 (________)",
        targetHanzi = "模拟",
        targetPinyin = "mónǐ",
        correctAnswer = "moni",
        keyboardKeys = listOf("m", "o", "n", "i", "a", "e", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "模拟"
    ),

    Exercise(
        id = "u226_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "正式 考试 前 我们 先 做 两 套 模拟 题",
        targetPinyin = "Zhèngshì kǎoshì qián wǒmen xiān zuò liǎng tào mónǐ tí",
        targetTranslation = "Sebelum ujian resmi kita kerjakan dulu dua set soal simulasi.",
        correctAnswer = "Sebelum ujian resmi kita kerjakan dulu dua set soal simulasi.",
        audioToSpeak = "正式考试前我们先做两套模拟题",
        options = listOf(
            "Sebelum ujian resmi kita kerjakan dulu dua set soal simulasi.",
            "Harap periksa teliti jumlah nominal di tagihan.",
            "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas.",
            "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak."
        )
    ),

    Exercise(
        id = "u226_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "人工智能 助手 能 帮 我 快速 整理 会议 笔记",
        targetPinyin = "Réngōngzhìnéng zhùshǒu néng bāng wǒ kuàisù zhěnglǐ huìyì bǐjì",
        targetTranslation = "Asisten AI bisa membantuku merapikan catatan rapat dengan cepat.",
        correctAnswer = "Asisten AI bisa membantuku merapikan catatan rapat dengan cepat.",
        illustrationRes = 0,
        audioToSpeak = "人工智能助手能帮我快速整理会议笔记",
        options = listOf(
            "Asisten AI bisa membantuku merapikan catatan rapat dengan cepat.",
            "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
            "Seiring tibanya musim semi bunga-bunga mekar di taman.",
            "Belakangan kerja cukup sibuk, saya lama tidak ke gym."
        )
    ),

    Exercise(
        id = "u226_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ujian resmi kita kerjakan dulu dua set soal simulasi.",
        targetHanzi = "正式 考试 前 我们 先 做 两 套 模拟 题",
        targetPinyin = "Zhèngshì kǎoshì qián wǒmen xiān zuò liǎng tào mónǐ tí",
        wordChips = listOf("模拟:mónǐ", "做:zuò", "我们:wǒmen", "正式:Zhèngshì", "前:qián", "两:liǎng", "考试:kǎoshì", "套:tào", "先:xiān", "题:tí"),
        correctAnswer = "正式,考试,前,我们,先,做,两,套,模拟,题",
        illustrationRes = 0,
        audioToSpeak = "正式考试前我们先做两套模拟题"
    ),

    Exercise(
        id = "u226_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asisten AI bisa membantuku merapikan catatan rapat dengan cepat.",
        targetHanzi = "人工智能 助手 能 帮 我 快速 整理 会议 笔记",
        targetPinyin = "Réngōngzhìnéng zhùshǒu néng bāng wǒ kuàisù zhěnglǐ huìyì bǐjì",
        wordChips = listOf("能:néng", "快速:kuàisù", "整理:zhěnglǐ", "笔记:bǐjì", "助手:zhùshǒu", "我:wǒ", "会议:huìyì", "帮:bāng", "人工智能:Réngōngzhìnéng"),
        correctAnswer = "人工智能,助手,能,帮,我,快速,整理,会议,笔记",
        audioToSpeak = "人工智能助手能帮我快速整理会议笔记"
    )
)
