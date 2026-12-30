package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 1: Sekolah & SD
 * Kosakata: 学校 (xuéxiào), 小学 (xiǎoxué)
 */

val bab11Stage1Part1Exercises = listOf(
    Exercise(
        id = "u11_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们学校很漂亮",
        targetPinyin = "Wǒmen xuéxiào hěn piàoliang",
        targetTranslation = "Sekolah kami sangat indah.",
        dialogueSpeakerText = "弟弟正在上小学",
        dialogueSpeakerPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "学校:xuéxiào", "漂亮:piàoliang", "我们:Wǒmen"),
        correctAnswer = "我们,学校,很,漂亮",
        audioToSpeak = "我们学校很漂亮。"
    ),
    Exercise(
        id = "u11_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟正在上小学",
        targetPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        targetTranslation = "Adik laki-laki sedang bersekolah di SD.",
        dialogueSpeakerText = "我们学校很漂亮",
        dialogueSpeakerPinyin = "Wǒmen xuéxiào hěn piàoliang",
        dialogueBlankIsFirst = false,
        wordChips = listOf("弟弟:Dìdi", "正在:zhèngzài", "小学:xiǎoxué", "上:shàng"),
        correctAnswer = "弟弟,正在,上,小学",
        audioToSpeak = "弟弟正在上小学。"
    ),
    Exercise(
        id = "u11_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们学校很漂亮",
        targetPinyin = "Wǒmen xuéxiào hěn piàoliang",
        targetTranslation = "Sekolah kami sangat indah.",
        sentenceWithBlank = "____ 学校 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "漂亮:piàoliang", "很:hěn", "学校:xuéxiào"),
        correctAnswer = "我们,漂亮",
        audioToSpeak = "我们学校很漂亮。"
    ),
    Exercise(
        id = "u11_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟正在上小学",
        targetPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        targetTranslation = "Adik laki-laki sedang bersekolah di SD.",
        sentenceWithBlank = "____ 正在 上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "小学:xiǎoxué", "正在:zhèngzài", "上:shàng"),
        correctAnswer = "弟弟,小学",
        audioToSpeak = "弟弟正在上小学。"
    ),
    Exercise(
        id = "u11_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s1_p1_p1_1", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s1_p1_p1_4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u11_s1_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u11_s1_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u11_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s1_p1_p2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u11_s1_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u11_s1_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u11_s1_p1_p2_1", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中学",
        targetPinyin = "zhōngxué",
        targetTranslation = "sekolah menengah",
        correctAnswer = "sekolah menengah",
        audioToSpeak = "中学",
        pictureOptions = listOf(
            PictureOption("u11_s1_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u11_s1_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u11_s1_p1_q3_pc1_opt3", "sekolah menengah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s1_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u11_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大学",
        targetPinyin = "dàxué",
        targetTranslation = "universitas",
        correctAnswer = "universitas",
        audioToSpeak = "大学",
        pictureOptions = listOf(
            PictureOption("u11_s1_p1_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u11_s1_p1_q3_pc2_opt4", "universitas", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s1_p1_q3_pc2_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u11_s1_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u11_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s1_p1_q3_1", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s1_p1_q3_2", "小学", "xiǎoxué", "sekolah dasar (SD)"),
            MatchPairItem("u11_s1_p1_q3_3", "中学", "zhōngxué", "sekolah menengah"),
            MatchPairItem("u11_s1_p1_q3_4", "大学", "dàxué", "universitas")
        )
    ),
    Exercise(
        id = "u11_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekolah",
        sentenceWithBlank = "学校 (________)",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        correctAnswer = "xuexiao",
        keyboardKeys = listOf("x", "u", "e", "i", "a", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "学校"
    ),
    Exercise(
        id = "u11_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekolah dasar (SD)",
        sentenceWithBlank = "小学 (________)",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        correctAnswer = "xiaoxue",
        keyboardKeys = listOf("x", "i", "a", "o", "u", "e", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "小学"
    ),
    Exercise(
        id = "u11_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 学校 很 漂亮",
        targetPinyin = "Wǒmen xuéxiào hěn piàoliang",
        targetTranslation = "Sekolah kami sangat indah.",
        options = listOf(
            "Sekolah kami sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekolah kami sangat indah.",
        audioToSpeak = "我们学校很漂亮。"
    ),
    Exercise(
        id = "u11_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 正在 上 小学",
        targetPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        targetTranslation = "Adik laki-laki sedang bersekolah di SD.",
        options = listOf(
            "Adik laki-laki sedang bersekolah di SD.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik laki-laki sedang bersekolah di SD.",
        audioToSpeak = "弟弟正在上小学。"
    ),
    Exercise(
        id = "u11_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 学校 很 漂亮",
        targetPinyin = "Wǒmen xuéxiào hěn piàoliang",
        targetTranslation = "Sekolah kami sangat indah.",
        sentenceWithBlank = "________ kami sangat indah.",
        options = listOf("sekolah dasar (SD)", "sekolah menengah", "universitas", "sekolah"),
        correctAnswer = "sekolah",
        audioToSpeak = "我们学校很漂亮。"
    ),
    Exercise(
        id = "u11_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah kami sangat indah.",
        targetHanzi = "我们 学校 很 漂亮",
        targetPinyin = "Wǒmen xuéxiào hěn piàoliang",
        wordChips = listOf("很:hěn", "学校:xuéxiào", "漂亮:piàoliang", "我们:Wǒmen"),
        correctAnswer = "我们,学校,很,漂亮",
        illustrationRes = 0,
        audioToSpeak = "我们学校很漂亮。"
    ),
    Exercise(
        id = "u11_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik laki-laki sedang bersekolah di SD.",
        targetHanzi = "弟弟 正在 上 小学",
        targetPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        wordChips = listOf("弟弟:Dìdi", "正在:zhèngzài", "小学:xiǎoxué", "上:shàng"),
        correctAnswer = "弟弟,正在,上,小学",
        audioToSpeak = "弟弟正在上小学。"
    )
)

val bab11Stage1Part2Exercises = listOf(
    Exercise(
        id = "u11_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s1_p2_p1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u11_s1_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u11_s1_p2_p1_1", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s1_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u11_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s1_p2_p2_1", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s1_p2_p2_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u11_s1_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u11_s1_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u11_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中学",
        targetPinyin = "zhōngxué",
        targetTranslation = "sekolah menengah",
        correctAnswer = "sekolah menengah",
        audioToSpeak = "中学",
        pictureOptions = listOf(
            PictureOption("u11_s1_p2_q3_pc1_opt2", "sekolah menengah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u11_s1_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u11_s1_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u11_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大学",
        targetPinyin = "dàxué",
        targetTranslation = "universitas",
        correctAnswer = "universitas",
        audioToSpeak = "大学",
        pictureOptions = listOf(
            PictureOption("u11_s1_p2_q3_pc2_opt2", "universitas", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s1_p2_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u11_s1_p2_q3_pc2_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u11_s1_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u11_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s1_p2_q3_1", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s1_p2_q3_2", "小学", "xiǎoxué", "sekolah dasar (SD)"),
            MatchPairItem("u11_s1_p2_q3_3", "中学", "zhōngxué", "sekolah menengah"),
            MatchPairItem("u11_s1_p2_q3_4", "大学", "dàxué", "universitas")
        )
    ),
    Exercise(
        id = "u11_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekolah",
        sentenceWithBlank = "学校 (________)",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        correctAnswer = "xuexiao",
        keyboardKeys = listOf("x", "u", "e", "i", "a", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "学校"
    ),
    Exercise(
        id = "u11_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekolah dasar (SD)",
        sentenceWithBlank = "小学 (________)",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        correctAnswer = "xiaoxue",
        keyboardKeys = listOf("x", "i", "a", "o", "u", "e", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "小学"
    ),
    Exercise(
        id = "u11_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 操场 上有 很多 学生 跑步",
        targetPinyin = "Xuéxiào cāochǎng shàngyǒu hěnduō xuéshēng pǎobù",
        targetTranslation = "Di lapangan sekolah ada banyak siswa berlari.",
        options = listOf(
            "Di lapangan sekolah ada banyak siswa berlari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di lapangan sekolah ada banyak siswa berlari.",
        audioToSpeak = "学校操场上有很多学生跑步。"
    ),
    Exercise(
        id = "u11_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这所 小学 离 我家 很 近",
        targetPinyin = "Zhèsuǒ xiǎoxué lí wǒjiā hěn jìn",
        targetTranslation = "SD ini sangat dekat dari rumah saya.",
        options = listOf(
            "SD ini sangat dekat dari rumah saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "SD ini sangat dekat dari rumah saya.",
        audioToSpeak = "这所小学离我家很近。"
    ),
    Exercise(
        id = "u11_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学校 操场 上有 很多 学生 跑步",
        targetPinyin = "Xuéxiào cāochǎng shàngyǒu hěnduō xuéshēng pǎobù",
        targetTranslation = "Di lapangan sekolah ada banyak siswa berlari.",
        sentenceWithBlank = "Di lapangan ________ ada banyak siswa berlari.",
        options = listOf("sekolah dasar (SD)", "universitas", "sekolah menengah", "sekolah"),
        correctAnswer = "sekolah",
        audioToSpeak = "学校操场上有很多学生跑步。"
    ),
    Exercise(
        id = "u11_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di lapangan sekolah ada banyak siswa berlari.",
        targetHanzi = "学校 操场 上有 很多 学生 跑步",
        targetPinyin = "Xuéxiào cāochǎng shàngyǒu hěnduō xuéshēng pǎobù",
        wordChips = listOf("上有:shàngyǒu", "操场:cāochǎng", "学校:Xuéxiào", "跑步:pǎobù", "很多:hěnduō", "学生:xuéshēng"),
        correctAnswer = "学校,操场,上有,很多,学生,跑步",
        illustrationRes = 0,
        audioToSpeak = "学校操场上有很多学生跑步。"
    ),
    Exercise(
        id = "u11_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "SD ini sangat dekat dari rumah saya.",
        targetHanzi = "这所 小学 离 我家 很 近",
        targetPinyin = "Zhèsuǒ xiǎoxué lí wǒjiā hěn jìn",
        wordChips = listOf("很:hěn", "小学:xiǎoxué", "这所:Zhèsuǒ", "近:jìn", "离:lí", "我家:wǒjiā"),
        correctAnswer = "这所,小学,离,我家,很,近",
        audioToSpeak = "这所小学离我家很近。"
    )
)
