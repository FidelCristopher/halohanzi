package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 37 - Stage 4: Tenggara, Barat Laut & Barat Daya
 * Kosakata: 东南 (dōngnán), 西北 (xīběi), 西南 (xīnán)
 */

val bab37Stage4Part1Exercises = listOf(
    Exercise(
        id = "u37_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东南",
        targetPinyin = "dōngnán",
        targetTranslation = "tenggara",
        correctAnswer = "tenggara",
        audioToSpeak = "东南",
        pictureOptions = listOf(
            PictureOption("u37_s4_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u37_s4_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u37_s4_p1_p1_1", "tenggara", "", R.drawable.art_pos_down, true),
            PictureOption("u37_s4_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u37_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西北",
        targetPinyin = "xīběi",
        targetTranslation = "barat laut",
        correctAnswer = "barat laut",
        audioToSpeak = "西北",
        pictureOptions = listOf(
            PictureOption("u37_s4_p1_p2_1", "barat laut", "", R.drawable.art_food_water, true),
            PictureOption("u37_s4_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u37_s4_p1_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u37_s4_p1_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u37_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s4_p1_q3_pc1_opt4", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s4_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u37_s4_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u37_s4_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u37_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s4_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u37_s4_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u37_s4_p1_q3_pc2_opt2", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s4_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u37_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p1_q3_1", "东南", "dōngnán", "tenggara"),
            MatchPairItem("u37_s4_p1_q3_2", "西北", "xīběi", "barat laut"),
            MatchPairItem("u37_s4_p1_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s4_p1_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenggara",
        sentenceWithBlank = "东南 (________)",
        targetHanzi = "东南",
        targetPinyin = "dōngnán",
        correctAnswer = "dongnan",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "东南"
    ),
    Exercise(
        id = "u37_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat laut",
        sentenceWithBlank = "西北 (________)",
        targetHanzi = "西北",
        targetPinyin = "xīběi",
        correctAnswer = "xibei",
        keyboardKeys = listOf("x", "i", "b", "e", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "西北"
    ),
    Exercise(
        id = "u37_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "印尼 在 亚洲 东南 部",
        targetPinyin = "Yìnní zài Yàzhōu dōngnán bù",
        targetTranslation = "Indonesia berada di bagian tenggara Asia.",
        options = listOf(
            "Indonesia berada di bagian tenggara Asia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Indonesia berada di bagian tenggara Asia.",
        audioToSpeak = "印尼在亚洲东南部。"
    ),
    Exercise(
        id = "u37_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "西北 地区 风景 辽阔",
        targetPinyin = "Xīběi dìqū fēngjǐng liáokuò",
        targetTranslation = "Pemandangan wilayah barat laut sangat luas.",
        options = listOf(
            "Pemandangan wilayah barat laut sangat luas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemandangan wilayah barat laut sangat luas.",
        audioToSpeak = "西北地区风景辽阔。"
    ),
    Exercise(
        id = "u37_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "印尼 在 亚洲 东南 部",
        targetPinyin = "Yìnní zài Yàzhōu dōngnán bù",
        targetTranslation = "Indonesia berada di bagian tenggara Asia.",
        sentenceWithBlank = "Indonesia berada di bagian tenggara Asia. (arti 东南 = ________)",
        options = listOf("timur", "barat", "arah timur", "tenggara"),
        correctAnswer = "tenggara",
        audioToSpeak = "印尼在亚洲东南部。"
    ),
    Exercise(
        id = "u37_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Indonesia berada di bagian tenggara Asia.",
        targetHanzi = "印尼 在 亚洲 东南 部",
        targetPinyin = "Yìnní zài Yàzhōu dōngnán bù",
        wordChips = listOf("在:zài", "亚洲:Yàzhōu", "部:bù", "东南:dōngnán", "印尼:Yìnní"),
        correctAnswer = "印尼,在,亚洲,东南,部",
        illustrationRes = 0,
        audioToSpeak = "印尼在亚洲东南部。"
    ),
    Exercise(
        id = "u37_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pemandangan wilayah barat laut sangat luas.",
        targetHanzi = "西北 地区 风景 辽阔",
        targetPinyin = "Xīběi dìqū fēngjǐng liáokuò",
        wordChips = listOf("辽阔:liáokuò", "地区:dìqū", "风景:fēngjǐng", "西北:Xīběi"),
        correctAnswer = "西北,地区,风景,辽阔",
        audioToSpeak = "西北地区风景辽阔。"
    )
)

val bab37Stage4Part2Exercises = listOf(
    Exercise(
        id = "u37_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西北",
        targetPinyin = "xīběi",
        targetTranslation = "barat laut",
        correctAnswer = "barat laut",
        audioToSpeak = "西北",
        pictureOptions = listOf(
            PictureOption("u37_s4_p2_p1_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u37_s4_p2_p1_1", "barat laut", "", R.drawable.art_food_water, true),
            PictureOption("u37_s4_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u37_s4_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u37_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西南",
        targetPinyin = "xīnán",
        targetTranslation = "barat daya",
        correctAnswer = "barat daya",
        audioToSpeak = "西南",
        pictureOptions = listOf(
            PictureOption("u37_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u37_s4_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u37_s4_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u37_s4_p2_p2_1", "barat daya", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u37_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u37_s4_p2_q3_pc1_opt3", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s4_p2_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u37_s4_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u37_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s4_p2_q3_pc2_opt3", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s4_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u37_s4_p2_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u37_s4_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u37_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p2_q3_1", "西北", "xīběi", "barat laut"),
            MatchPairItem("u37_s4_p2_q3_2", "西南", "xīnán", "barat daya"),
            MatchPairItem("u37_s4_p2_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s4_p2_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat laut",
        sentenceWithBlank = "西北 (________)",
        targetHanzi = "西北",
        targetPinyin = "xīběi",
        correctAnswer = "xibei",
        keyboardKeys = listOf("x", "i", "b", "e", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "西北"
    ),
    Exercise(
        id = "u37_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat daya",
        sentenceWithBlank = "西南 (________)",
        targetHanzi = "西南",
        targetPinyin = "xīnán",
        correctAnswer = "xinan",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "西南"
    ),
    Exercise(
        id = "u37_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 暑假我 打算去 西南山区 体验民族 文化",
        targetPinyin = "Jīnnián shǔjiàwǒ dǎsuànqù xīnánshānqū tǐyànmínzú wénhuà",
        targetTranslation = "Liburan musim panas ini saya berencana ke pegunungan barat daya mengenal budaya lokal.",
        options = listOf(
            "Liburan musim panas ini saya berencana ke pegunungan barat daya mengenal budaya lokal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Liburan musim panas ini saya berencana ke pegunungan barat daya mengenal budaya lokal.",
        audioToSpeak = "今年暑假我打算去西南山区体验民族文化。"
    ),
    Exercise(
        id = "u37_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这阵东南 风给 闷热的 下午 带来了 凉意",
        targetPinyin = "Zhèzhèndōngnán fēnggěi mēnrède xiàwǔ dàiláile liángyì",
        targetTranslation = "Hembusan angin tenggara ini membawa kesejukan di sore yang gerah.",
        options = listOf(
            "Hembusan angin tenggara ini membawa kesejukan di sore yang gerah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hembusan angin tenggara ini membawa kesejukan di sore yang gerah.",
        audioToSpeak = "这阵东南风给闷热的下午带来了凉意。"
    ),
    Exercise(
        id = "u37_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今年 暑假我 打算去 西南山区 体验民族 文化",
        targetPinyin = "Jīnnián shǔjiàwǒ dǎsuànqù xīnánshānqū tǐyànmínzú wénhuà",
        targetTranslation = "Liburan musim panas ini saya berencana ke pegunungan barat daya mengenal budaya lokal.",
        sentenceWithBlank = "Liburan musim panas ini saya berencana ke pegunungan barat daya mengenal budaya lokal. (arti 西北 = ________)",
        options = listOf("barat", "timur", "barat laut", "arah timur"),
        correctAnswer = "barat laut",
        audioToSpeak = "今年暑假我打算去西南山区体验民族文化。"
    ),
    Exercise(
        id = "u37_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan musim panas ini saya berencana ke pegunungan barat daya mengenal budaya lokal.",
        targetHanzi = "今年 暑假我 打算去 西南山区 体验民族 文化",
        targetPinyin = "Jīnnián shǔjiàwǒ dǎsuànqù xīnánshānqū tǐyànmínzú wénhuà",
        wordChips = listOf("文化:wénhuà", "体验民族:tǐyànmínzú", "打算去:dǎsuànqù", "西南山区:xīnánshānqū", "暑假我:shǔjiàwǒ", "今年:Jīnnián"),
        correctAnswer = "今年,暑假我,打算去,西南山区,体验民族,文化",
        illustrationRes = 0,
        audioToSpeak = "今年暑假我打算去西南山区体验民族文化。"
    ),
    Exercise(
        id = "u37_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hembusan angin tenggara ini membawa kesejukan di sore yang gerah.",
        targetHanzi = "这阵东南 风给 闷热的 下午 带来了 凉意",
        targetPinyin = "Zhèzhèndōngnán fēnggěi mēnrède xiàwǔ dàiláile liángyì",
        wordChips = listOf("闷热的:mēnrède", "带来了:dàiláile", "风给:fēnggěi", "下午:xiàwǔ", "凉意:liángyì", "这阵东南:Zhèzhèndōngnán"),
        correctAnswer = "这阵东南,风给,闷热的,下午,带来了,凉意",
        audioToSpeak = "这阵东南风给闷热的下午带来了凉意。"
    )
)
