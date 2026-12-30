package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 273 - Stage 1: Peribahasa, Lancar Jaya & Multitalenta
 * Kosakata: 成语 (chéngyǔ), 一帆风顺 (yīfānfēngshùn), 多才多艺 (duōcáiduōyì)
 */

val bab273Stage1Part1Exercises = listOf(
    Exercise(
        id = "u273_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "积累常用成语能让中文表达更地道",
        targetPinyin = "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào",
        targetTranslation = "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.",
        dialogueSpeakerText = "祝你在新的工作岗位上一帆风顺",
        dialogueSpeakerPinyin = "Zhùnǐ zài xīn de gōngzuò gǎngwèi shàng yīfānfēngshùn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("成语:chéngyǔ", "常用:chángyòng", "积累:Jīlěi", "能让:néngràng", "地道:dìdào", "更:gèng", "表达:biǎodá", "中文:Zhōngwén"),
        correctAnswer = "积累,常用,成语,能让,中文,表达,更,地道",
        audioToSpeak = "积累常用成语能让中文表达更地道。"
    ),
    Exercise(
        id = "u273_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你在新的工作岗位上一帆风顺",
        targetPinyin = "Zhùnǐ zài xīn de gōngzuò gǎngwèi shàng yīfānfēngshùn",
        targetTranslation = "Semoga kariermu di posisi kerja baru lancar jaya tanpa hambatan.",
        dialogueSpeakerText = "积累常用成语能让中文表达更地道",
        dialogueSpeakerPinyin = "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一帆风顺:yīfānfēngshùn", "上:shàng", "岗位:gǎngwèi", "新:xīn", "工作:gōngzuò", "的:de", "在:zài", "祝你:Zhùnǐ"),
        correctAnswer = "祝你,在,新,的,工作,岗位,上,一帆风顺",
        audioToSpeak = "祝你在新的工作岗位上一帆风顺。"
    ),
    Exercise(
        id = "u273_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "积累常用成语能让中文表达更地道",
        targetPinyin = "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào",
        targetTranslation = "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.",
        sentenceWithBlank = "____ 常用 成语 能让 中文 表达 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("积累:Jīlěi", "地道:dìdào", "成语:chéngyǔ", "常用:chángyòng"),
        correctAnswer = "积累,地道",
        audioToSpeak = "积累常用成语能让中文表达更地道。"
    ),
    Exercise(
        id = "u273_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你在新的工作岗位上一帆风顺",
        targetPinyin = "Zhùnǐ zài xīn de gōngzuò gǎngwèi shàng yīfānfēngshùn",
        targetTranslation = "Semoga kariermu di posisi kerja baru lancar jaya tanpa hambatan.",
        sentenceWithBlank = "____ 在 新 的 工作 岗位 上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝你:Zhùnǐ", "一帆风顺:yīfānfēngshùn", "上:shàng", "岗位:gǎngwèi"),
        correctAnswer = "祝你,一帆风顺",
        audioToSpeak = "祝你在新的工作岗位上一帆风顺。"
    ),
    Exercise(
        id = "u273_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s1_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u273_s1_p1_p1_1", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s1_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u273_s1_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u273_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s1_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u273_s1_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u273_s1_p1_p2_1", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s1_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u273_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多才多艺",
        targetPinyin = "duōcáiduōyì",
        targetTranslation = "serba bisa / multitalenta",
        correctAnswer = "serba bisa / multitalenta",
        audioToSpeak = "多才多艺",
        pictureOptions = listOf(
            PictureOption("u273_s1_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u273_s1_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u273_s1_p1_q3_pc1_opt1", "serba bisa / multitalenta", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u273_s1_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u273_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成千上万",
        targetPinyin = "chéngqiānshàngwàn",
        targetTranslation = "beribu-ribu / sangat banyak",
        correctAnswer = "beribu-ribu / sangat banyak",
        audioToSpeak = "成千上万",
        pictureOptions = listOf(
            PictureOption("u273_s1_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u273_s1_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u273_s1_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u273_s1_p1_q3_pc2_opt4", "beribu-ribu / sangat banyak", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u273_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s1_p1_q3_1", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s1_p1_q3_2", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan"),
            MatchPairItem("u273_s1_p1_q3_3", "多才多艺", "duōcáiduōyì", "serba bisa / multitalenta"),
            MatchPairItem("u273_s1_p1_q3_4", "成千上万", "chéngqiānshàngwàn", "beribu-ribu / sangat banyak")
        )
    ),
    Exercise(
        id = "u273_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "idiom / peribahasa empat aksara",
        sentenceWithBlank = "成语 (________)",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        correctAnswer = "chengyu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "y", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "成语"
    ),
    Exercise(
        id = "u273_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lancar jaya tanpa hambatan",
        sentenceWithBlank = "一帆风顺 (________)",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        correctAnswer = "yifanfengshun",
        keyboardKeys = listOf("y", "i", "f", "a", "n", "e", "g", "s", "h", "u", "o", "b"),
        audioToSpeak = "一帆风顺"
    ),
    Exercise(
        id = "u273_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "积累 常用 成语 能让 中文 表达 更 地道",
        targetPinyin = "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào",
        targetTranslation = "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.",
        options = listOf(
            "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.",
        audioToSpeak = "积累常用成语能让中文表达更地道。"
    ),
    Exercise(
        id = "u273_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝你 在 新 的 工作 岗位 上 一帆风顺",
        targetPinyin = "Zhùnǐ zài xīn de gōngzuò gǎngwèi shàng yīfānfēngshùn",
        targetTranslation = "Semoga kariermu di posisi kerja baru lancar jaya tanpa hambatan.",
        options = listOf(
            "Semoga kariermu di posisi kerja baru lancar jaya tanpa hambatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semoga kariermu di posisi kerja baru lancar jaya tanpa hambatan.",
        audioToSpeak = "祝你在新的工作岗位上一帆风顺。"
    ),
    Exercise(
        id = "u273_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "积累 常用 成语 能让 中文 表达 更 地道",
        targetPinyin = "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào",
        targetTranslation = "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.",
        sentenceWithBlank = "Mengumpulkan ________ umum membuat ungkapan Mandarin lebih alami.",
        options = listOf("serba bisa", "lancar jaya tanpa hambatan", "idiom", "beribu-ribu"),
        correctAnswer = "idiom",
        audioToSpeak = "积累常用成语能让中文表达更地道。"
    ),
    Exercise(
        id = "u273_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.",
        targetHanzi = "积累 常用 成语 能让 中文 表达 更 地道",
        targetPinyin = "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào",
        wordChips = listOf("成语:chéngyǔ", "常用:chángyòng", "积累:Jīlěi", "能让:néngràng", "地道:dìdào", "更:gèng", "表达:biǎodá", "中文:Zhōngwén"),
        correctAnswer = "积累,常用,成语,能让,中文,表达,更,地道",
        illustrationRes = 0,
        audioToSpeak = "积累常用成语能让中文表达更地道。"
    ),
    Exercise(
        id = "u273_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semoga kariermu di posisi kerja baru lancar jaya tanpa hambatan.",
        targetHanzi = "祝你 在 新 的 工作 岗位 上 一帆风顺",
        targetPinyin = "Zhùnǐ zài xīn de gōngzuò gǎngwèi shàng yīfānfēngshùn",
        wordChips = listOf("一帆风顺:yīfānfēngshùn", "上:shàng", "岗位:gǎngwèi", "新:xīn", "工作:gōngzuò", "的:de", "在:zài", "祝你:Zhùnǐ"),
        correctAnswer = "祝你,在,新,的,工作,岗位,上,一帆风顺",
        audioToSpeak = "祝你在新的工作岗位上一帆风顺。"
    )
)

val bab273Stage1Part2Exercises = listOf(
    Exercise(
        id = "u273_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s1_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u273_s1_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u273_s1_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u273_s1_p2_p1_1", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true)
        )
    ),
    Exercise(
        id = "u273_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多才多艺",
        targetPinyin = "duōcáiduōyì",
        targetTranslation = "serba bisa / multitalenta",
        correctAnswer = "serba bisa / multitalenta",
        audioToSpeak = "多才多艺",
        pictureOptions = listOf(
            PictureOption("u273_s1_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u273_s1_p2_p2_1", "serba bisa / multitalenta", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u273_s1_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u273_s1_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u273_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s1_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u273_s1_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u273_s1_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u273_s1_p2_q3_pc1_opt1", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u273_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成千上万",
        targetPinyin = "chéngqiānshàngwàn",
        targetTranslation = "beribu-ribu / sangat banyak",
        correctAnswer = "beribu-ribu / sangat banyak",
        audioToSpeak = "成千上万",
        pictureOptions = listOf(
            PictureOption("u273_s1_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u273_s1_p2_q3_pc2_opt2", "beribu-ribu / sangat banyak", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s1_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u273_s1_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u273_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s1_p2_q3_1", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan"),
            MatchPairItem("u273_s1_p2_q3_2", "多才多艺", "duōcáiduōyì", "serba bisa / multitalenta"),
            MatchPairItem("u273_s1_p2_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s1_p2_q3_4", "成千上万", "chéngqiānshàngwàn", "beribu-ribu / sangat banyak")
        )
    ),
    Exercise(
        id = "u273_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lancar jaya tanpa hambatan",
        sentenceWithBlank = "一帆风顺 (________)",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        correctAnswer = "yifanfengshun",
        keyboardKeys = listOf("y", "i", "f", "a", "n", "e", "g", "s", "h", "u", "o", "b"),
        audioToSpeak = "一帆风顺"
    ),
    Exercise(
        id = "u273_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serba bisa / multitalenta",
        sentenceWithBlank = "多才多艺 (________)",
        targetHanzi = "多才多艺",
        targetPinyin = "duōcáiduōyì",
        correctAnswer = "duocaiduoyi",
        keyboardKeys = listOf("d", "u", "o", "c", "a", "i", "y", "e", "b", "g", "h", "j"),
        audioToSpeak = "多才多艺"
    ),
    Exercise(
        id = "u273_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "表妹 会 画画 会 弹琴 真是 多才多艺",
        targetPinyin = "Biǎomèi huì huàhuà huì tánqín zhēnshì duōcáiduōyì",
        targetTranslation = "Sepupu bisa melukis dan main piano, sungguh multitalenta.",
        options = listOf(
            "Sepupu bisa melukis dan main piano, sungguh multitalenta.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepupu bisa melukis dan main piano, sungguh multitalenta.",
        audioToSpeak = "表妹会画画会弹琴真是多才多艺。"
    ),
    Exercise(
        id = "u273_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人生 不可能 总是 一帆风顺 关键 是 保持 乐观",
        targetPinyin = "Rénshēng bùkěnéng zǒngshì yīfānfēngshùn guānjiàn shì bǎochí lèguān",
        targetTranslation = "Hidup tak selalu mulus tanpa hambatan, kuncinya tetap optimis.",
        options = listOf(
            "Hidup tak selalu mulus tanpa hambatan, kuncinya tetap optimis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hidup tak selalu mulus tanpa hambatan, kuncinya tetap optimis.",
        audioToSpeak = "人生不可能总是一帆风顺关键是保持乐观。"
    ),
    Exercise(
        id = "u273_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "表妹 会 画画 会 弹琴 真是 多才多艺",
        targetPinyin = "Biǎomèi huì huàhuà huì tánqín zhēnshì duōcáiduōyì",
        targetTranslation = "Sepupu bisa melukis dan main piano, sungguh multitalenta.",
        sentenceWithBlank = "Arti dari 「一帆风顺」 adalah ________.",
        options = listOf("idiom", "lancar jaya tanpa hambatan", "serba bisa", "beribu-ribu"),
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "表妹会画画会弹琴真是多才多艺。"
    ),
    Exercise(
        id = "u273_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepupu bisa melukis dan main piano, sungguh multitalenta.",
        targetHanzi = "表妹 会 画画 会 弹琴 真是 多才多艺",
        targetPinyin = "Biǎomèi huì huàhuà huì tánqín zhēnshì duōcáiduōyì",
        wordChips = listOf("多才多艺:duōcáiduōyì", "弹琴:tánqín", "真是:zhēnshì", "会:huì", "画画:huàhuà", "会:huì", "表妹:Biǎomèi"),
        correctAnswer = "表妹,会,画画,会,弹琴,真是,多才多艺",
        illustrationRes = 0,
        audioToSpeak = "表妹会画画会弹琴真是多才多艺。"
    ),
    Exercise(
        id = "u273_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hidup tak selalu mulus tanpa hambatan, kuncinya tetap optimis.",
        targetHanzi = "人生 不可能 总是 一帆风顺 关键 是 保持 乐观",
        targetPinyin = "Rénshēng bùkěnéng zǒngshì yīfānfēngshùn guānjiàn shì bǎochí lèguān",
        wordChips = listOf("是:shì", "总是:zǒngshì", "乐观:lèguān", "关键:guānjiàn", "一帆风顺:yīfānfēngshùn", "不可能:bùkěnéng", "人生:Rénshēng", "保持:bǎochí"),
        correctAnswer = "人生,不可能,总是,一帆风顺,关键,是,保持,乐观",
        audioToSpeak = "人生不可能总是一帆风顺关键是保持乐观。"
    )
)
