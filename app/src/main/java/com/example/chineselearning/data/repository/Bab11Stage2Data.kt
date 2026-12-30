package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 2: SMP/SMA & Universitas
 * Kosakata: 中学 (zhōngxué), 大学 (dàxué)
 */

val bab11Stage2Part1Exercises = listOf(
    Exercise(
        id = "u11_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹今年上中学",
        targetPinyin = "Mèimei jīnnián shàng zhōngxué",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        dialogueSpeakerText = "我在北京上大学",
        dialogueSpeakerPinyin = "Wǒ zài Běijīng shàng dàxué",
        dialogueBlankIsFirst = true,
        wordChips = listOf("中学:zhōngxué", "上:shàng", "今年:jīnnián", "妹妹:Mèimei"),
        correctAnswer = "妹妹,今年,上,中学",
        audioToSpeak = "妹妹今年上中学。"
    ),
    Exercise(
        id = "u11_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在北京上大学",
        targetPinyin = "Wǒ zài Běijīng shàng dàxué",
        targetTranslation = "Saya kuliah di Beijing.",
        dialogueSpeakerText = "妹妹今年上中学",
        dialogueSpeakerPinyin = "Mèimei jīnnián shàng zhōngxué",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "大学:dàxué", "在:zài", "上:shàng", "北京:Běijīng"),
        correctAnswer = "我,在,北京,上,大学",
        audioToSpeak = "我在北京上大学。"
    ),
    Exercise(
        id = "u11_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹今年上中学",
        targetPinyin = "Mèimei jīnnián shàng zhōngxué",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        sentenceWithBlank = "____ 今年 上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "中学:zhōngxué", "上:shàng", "今年:jīnnián"),
        correctAnswer = "妹妹,中学",
        audioToSpeak = "妹妹今年上中学。"
    ),
    Exercise(
        id = "u11_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在北京上大学",
        targetPinyin = "Wǒ zài Běijīng shàng dàxué",
        targetTranslation = "Saya kuliah di Beijing.",
        sentenceWithBlank = "____ 在 北京 上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "大学:dàxué", "在:zài", "上:shàng"),
        correctAnswer = "我,大学",
        audioToSpeak = "我在北京上大学。"
    ),
    Exercise(
        id = "u11_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中学",
        targetPinyin = "zhōngxué",
        targetTranslation = "sekolah menengah",
        correctAnswer = "sekolah menengah",
        audioToSpeak = "中学",
        pictureOptions = listOf(
            PictureOption("u11_s2_p1_p1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u11_s2_p1_p1_1", "sekolah menengah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s2_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u11_s2_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u11_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大学",
        targetPinyin = "dàxué",
        targetTranslation = "universitas",
        correctAnswer = "universitas",
        audioToSpeak = "大学",
        pictureOptions = listOf(
            PictureOption("u11_s2_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u11_s2_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u11_s2_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u11_s2_p1_p2_1", "universitas", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u11_s2_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u11_s2_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u11_s2_p1_q3_pc1_opt3", "sekolah", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s2_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u11_s2_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u11_s2_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u11_s2_p1_q3_pc2_opt4", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s2_p1_q3_1", "中学", "zhōngxué", "sekolah menengah"),
            MatchPairItem("u11_s2_p1_q3_2", "大学", "dàxué", "universitas"),
            MatchPairItem("u11_s2_p1_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s2_p1_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekolah menengah",
        sentenceWithBlank = "中学 (________)",
        targetHanzi = "中学",
        targetPinyin = "zhōngxué",
        correctAnswer = "zhongxue",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "x", "u", "e", "a", "i", "b", "d"),
        audioToSpeak = "中学"
    ),
    Exercise(
        id = "u11_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "universitas",
        sentenceWithBlank = "大学 (________)",
        targetHanzi = "大学",
        targetPinyin = "dàxué",
        correctAnswer = "daxue",
        keyboardKeys = listOf("d", "a", "x", "u", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "大学"
    ),
    Exercise(
        id = "u11_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 今年 上 中学",
        targetPinyin = "Mèimei jīnnián shàng zhōngxué",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        options = listOf(
            "Adik perempuan tahun ini masuk SMP.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik perempuan tahun ini masuk SMP.",
        audioToSpeak = "妹妹今年上中学。"
    ),
    Exercise(
        id = "u11_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 北京 上 大学",
        targetPinyin = "Wǒ zài Běijīng shàng dàxué",
        targetTranslation = "Saya kuliah di Beijing.",
        options = listOf(
            "Saya kuliah di Beijing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya kuliah di Beijing.",
        audioToSpeak = "我在北京上大学。"
    ),
    Exercise(
        id = "u11_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹 今年 上 中学",
        targetPinyin = "Mèimei jīnnián shàng zhōngxué",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        sentenceWithBlank = "Arti dari 「中学」 adalah ________.",
        options = listOf("sekolah dasar (SD)", "universitas", "sekolah menengah", "sekolah"),
        correctAnswer = "sekolah menengah",
        audioToSpeak = "妹妹今年上中学。"
    ),
    Exercise(
        id = "u11_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan tahun ini masuk SMP.",
        targetHanzi = "妹妹 今年 上 中学",
        targetPinyin = "Mèimei jīnnián shàng zhōngxué",
        wordChips = listOf("中学:zhōngxué", "上:shàng", "今年:jīnnián", "妹妹:Mèimei"),
        correctAnswer = "妹妹,今年,上,中学",
        illustrationRes = 0,
        audioToSpeak = "妹妹今年上中学。"
    ),
    Exercise(
        id = "u11_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya kuliah di Beijing.",
        targetHanzi = "我 在 北京 上 大学",
        targetPinyin = "Wǒ zài Běijīng shàng dàxué",
        wordChips = listOf("我:Wǒ", "大学:dàxué", "在:zài", "上:shàng", "北京:Běijīng"),
        correctAnswer = "我,在,北京,上,大学",
        audioToSpeak = "我在北京上大学。"
    )
)

val bab11Stage2Part2Exercises = listOf(
    Exercise(
        id = "u11_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中学",
        targetPinyin = "zhōngxué",
        targetTranslation = "sekolah menengah",
        correctAnswer = "sekolah menengah",
        audioToSpeak = "中学",
        pictureOptions = listOf(
            PictureOption("u11_s2_p2_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u11_s2_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u11_s2_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u11_s2_p2_p1_1", "sekolah menengah", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大学",
        targetPinyin = "dàxué",
        targetTranslation = "universitas",
        correctAnswer = "universitas",
        audioToSpeak = "大学",
        pictureOptions = listOf(
            PictureOption("u11_s2_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u11_s2_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u11_s2_p2_p2_1", "universitas", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s2_p2_p2_2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u11_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s2_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u11_s2_p2_q3_pc1_opt3", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s2_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u11_s2_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u11_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s2_p2_q3_pc2_opt1", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s2_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u11_s2_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u11_s2_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u11_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s2_p2_q3_1", "中学", "zhōngxué", "sekolah menengah"),
            MatchPairItem("u11_s2_p2_q3_2", "大学", "dàxué", "universitas"),
            MatchPairItem("u11_s2_p2_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s2_p2_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekolah menengah",
        sentenceWithBlank = "中学 (________)",
        targetHanzi = "中学",
        targetPinyin = "zhōngxué",
        correctAnswer = "zhongxue",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "x", "u", "e", "a", "i", "b", "d"),
        audioToSpeak = "中学"
    ),
    Exercise(
        id = "u11_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "universitas",
        sentenceWithBlank = "大学 (________)",
        targetHanzi = "大学",
        targetPinyin = "dàxué",
        correctAnswer = "daxue",
        keyboardKeys = listOf("d", "a", "x", "u", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "大学"
    ),
    Exercise(
        id = "u11_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 中学 时候 就很 喜欢 汉语",
        targetPinyin = "Tā zhōngxué shíhou jiùhěn xǐhuan Hànyǔ",
        targetTranslation = "Sejak SMP dia sudah sangat suka bahasa Mandarin.",
        options = listOf(
            "Sejak SMP dia sudah sangat suka bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sejak SMP dia sudah sangat suka bahasa Mandarin.",
        audioToSpeak = "他中学时候就很喜欢汉语。"
    ),
    Exercise(
        id = "u11_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这所 大学 的 图书馆 非常 大",
        targetPinyin = "Zhèsuǒ dàxué de túshūguǎn fēicháng dà",
        targetTranslation = "Perpustakaan universitas ini sangat besar.",
        options = listOf(
            "Perpustakaan universitas ini sangat besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perpustakaan universitas ini sangat besar.",
        audioToSpeak = "这所大学的图书馆非常大。"
    ),
    Exercise(
        id = "u11_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 中学 时候 就很 喜欢 汉语",
        targetPinyin = "Tā zhōngxué shíhou jiùhěn xǐhuan Hànyǔ",
        targetTranslation = "Sejak SMP dia sudah sangat suka bahasa Mandarin.",
        sentenceWithBlank = "Arti dari 「中学」 adalah ________.",
        options = listOf("sekolah", "universitas", "sekolah dasar (SD)", "sekolah menengah"),
        correctAnswer = "sekolah menengah",
        audioToSpeak = "他中学时候就很喜欢汉语。"
    ),
    Exercise(
        id = "u11_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak SMP dia sudah sangat suka bahasa Mandarin.",
        targetHanzi = "他 中学 时候 就很 喜欢 汉语",
        targetPinyin = "Tā zhōngxué shíhou jiùhěn xǐhuan Hànyǔ",
        wordChips = listOf("汉语:Hànyǔ", "就很:jiùhěn", "喜欢:xǐhuan", "时候:shíhou", "他:Tā", "中学:zhōngxué"),
        correctAnswer = "他,中学,时候,就很,喜欢,汉语",
        illustrationRes = 0,
        audioToSpeak = "他中学时候就很喜欢汉语。"
    ),
    Exercise(
        id = "u11_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perpustakaan universitas ini sangat besar.",
        targetHanzi = "这所 大学 的 图书馆 非常 大",
        targetPinyin = "Zhèsuǒ dàxué de túshūguǎn fēicháng dà",
        wordChips = listOf("的:de", "图书馆:túshūguǎn", "这所:Zhèsuǒ", "非常:fēicháng", "大学:dàxué", "大:dà"),
        correctAnswer = "这所,大学,的,图书馆,非常,大",
        audioToSpeak = "这所大学的图书馆非常大。"
    )
)
