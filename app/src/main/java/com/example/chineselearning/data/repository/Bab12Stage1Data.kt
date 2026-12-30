package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 1: Bekerja & Perusahaan
 * Kosakata: 工作 (gōngzuò), 公司 (gōngsī)
 */

val bab12Stage1Part1Exercises = listOf(
    Exercise(
        id = "u12_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很喜欢这份工作",
        targetPinyin = "Wǒ hěn xǐhuan zhèfèn gōngzuò",
        targetTranslation = "Saya sangat menyukai pekerjaan ini.",
        dialogueSpeakerText = "我们公司在市中心",
        dialogueSpeakerPinyin = "Wǒmen gōngsī zài shìzhōngxīn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这份:zhèfèn", "我:Wǒ", "工作:gōngzuò", "很:hěn", "喜欢:xǐhuan"),
        correctAnswer = "我,很,喜欢,这份,工作",
        audioToSpeak = "我很喜欢这份工作。"
    ),
    Exercise(
        id = "u12_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们公司在市中心",
        targetPinyin = "Wǒmen gōngsī zài shìzhōngxīn",
        targetTranslation = "Perusahaan kami ada di pusat kota.",
        dialogueSpeakerText = "我很喜欢这份工作",
        dialogueSpeakerPinyin = "Wǒ hěn xǐhuan zhèfèn gōngzuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "市中心:shìzhōngxīn", "公司:gōngsī", "在:zài"),
        correctAnswer = "我们,公司,在,市中心",
        audioToSpeak = "我们公司在市中心。"
    ),
    Exercise(
        id = "u12_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很喜欢这份工作",
        targetPinyin = "Wǒ hěn xǐhuan zhèfèn gōngzuò",
        targetTranslation = "Saya sangat menyukai pekerjaan ini.",
        sentenceWithBlank = "____ 很 喜欢 这份 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "工作:gōngzuò", "这份:zhèfèn", "很:hěn"),
        correctAnswer = "我,工作",
        audioToSpeak = "我很喜欢这份工作。"
    ),
    Exercise(
        id = "u12_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们公司在市中心",
        targetPinyin = "Wǒmen gōngsī zài shìzhōngxīn",
        targetTranslation = "Perusahaan kami ada di pusat kota.",
        sentenceWithBlank = "____ 公司 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "市中心:shìzhōngxīn", "公司:gōngsī", "在:zài"),
        correctAnswer = "我们,市中心",
        audioToSpeak = "我们公司在市中心。"
    ),
    Exercise(
        id = "u12_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s1_p1_p1_1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s1_p1_p1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u12_s1_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u12_s1_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u12_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s1_p1_p2_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u12_s1_p1_p2_1", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s1_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u12_s1_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u12_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上班",
        targetPinyin = "shàngbān",
        targetTranslation = "berangkat kerja",
        correctAnswer = "berangkat kerja",
        audioToSpeak = "上班",
        pictureOptions = listOf(
            PictureOption("u12_s1_p1_q3_pc1_opt1", "berangkat kerja", "", R.drawable.art_pos_out, true),
            PictureOption("u12_s1_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u12_s1_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u12_s1_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u12_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下班",
        targetPinyin = "xiàbān",
        targetTranslation = "pulang kerja",
        correctAnswer = "pulang kerja",
        audioToSpeak = "下班",
        pictureOptions = listOf(
            PictureOption("u12_s1_p1_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u12_s1_p1_q3_pc2_opt2", "pulang kerja", "", R.drawable.art_fam_home, true),
            PictureOption("u12_s1_p1_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u12_s1_p1_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u12_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s1_p1_q3_1", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s1_p1_q3_2", "公司", "gōngsī", "perusahaan / kantor"),
            MatchPairItem("u12_s1_p1_q3_3", "上班", "shàngbān", "berangkat kerja"),
            MatchPairItem("u12_s1_p1_q3_4", "下班", "xiàbān", "pulang kerja")
        )
    ),
    Exercise(
        id = "u12_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja / pekerjaan",
        sentenceWithBlank = "工作 (________)",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        correctAnswer = "gongzuo",
        keyboardKeys = listOf("g", "o", "n", "z", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "工作"
    ),
    Exercise(
        id = "u12_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perusahaan / kantor",
        sentenceWithBlank = "公司 (________)",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        correctAnswer = "gongsi",
        keyboardKeys = listOf("g", "o", "n", "s", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "公司"
    ),
    Exercise(
        id = "u12_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 这份 工作",
        targetPinyin = "Wǒ hěn xǐhuan zhèfèn gōngzuò",
        targetTranslation = "Saya sangat menyukai pekerjaan ini.",
        options = listOf(
            "Saya sangat menyukai pekerjaan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat menyukai pekerjaan ini.",
        audioToSpeak = "我很喜欢这份工作。"
    ),
    Exercise(
        id = "u12_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 公司 在 市中心",
        targetPinyin = "Wǒmen gōngsī zài shìzhōngxīn",
        targetTranslation = "Perusahaan kami ada di pusat kota.",
        options = listOf(
            "Perusahaan kami ada di pusat kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perusahaan kami ada di pusat kota.",
        audioToSpeak = "我们公司在市中心。"
    ),
    Exercise(
        id = "u12_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 很 喜欢 这份 工作",
        targetPinyin = "Wǒ hěn xǐhuan zhèfèn gōngzuò",
        targetTranslation = "Saya sangat menyukai pekerjaan ini.",
        sentenceWithBlank = "Arti dari 「工作」 adalah ________.",
        options = listOf("bekerja", "berangkat kerja", "perusahaan", "pulang kerja"),
        correctAnswer = "bekerja",
        audioToSpeak = "我很喜欢这份工作。"
    ),
    Exercise(
        id = "u12_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat menyukai pekerjaan ini.",
        targetHanzi = "我 很 喜欢 这份 工作",
        targetPinyin = "Wǒ hěn xǐhuan zhèfèn gōngzuò",
        wordChips = listOf("这份:zhèfèn", "我:Wǒ", "工作:gōngzuò", "很:hěn", "喜欢:xǐhuan"),
        correctAnswer = "我,很,喜欢,这份,工作",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢这份工作。"
    ),
    Exercise(
        id = "u12_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perusahaan kami ada di pusat kota.",
        targetHanzi = "我们 公司 在 市中心",
        targetPinyin = "Wǒmen gōngsī zài shìzhōngxīn",
        wordChips = listOf("我们:Wǒmen", "市中心:shìzhōngxīn", "公司:gōngsī", "在:zài"),
        correctAnswer = "我们,公司,在,市中心",
        audioToSpeak = "我们公司在市中心。"
    )
)

val bab12Stage1Part2Exercises = listOf(
    Exercise(
        id = "u12_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s1_p2_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u12_s1_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u12_s1_p2_p1_1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s1_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u12_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s1_p2_p2_1", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s1_p2_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u12_s1_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u12_s1_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u12_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上班",
        targetPinyin = "shàngbān",
        targetTranslation = "berangkat kerja",
        correctAnswer = "berangkat kerja",
        audioToSpeak = "上班",
        pictureOptions = listOf(
            PictureOption("u12_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u12_s1_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u12_s1_p2_q3_pc1_opt2", "berangkat kerja", "", R.drawable.art_pos_out, true),
            PictureOption("u12_s1_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u12_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下班",
        targetPinyin = "xiàbān",
        targetTranslation = "pulang kerja",
        correctAnswer = "pulang kerja",
        audioToSpeak = "下班",
        pictureOptions = listOf(
            PictureOption("u12_s1_p2_q3_pc2_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u12_s1_p2_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u12_s1_p2_q3_pc2_opt1", "pulang kerja", "", R.drawable.art_fam_home, true),
            PictureOption("u12_s1_p2_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u12_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s1_p2_q3_1", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s1_p2_q3_2", "公司", "gōngsī", "perusahaan / kantor"),
            MatchPairItem("u12_s1_p2_q3_3", "上班", "shàngbān", "berangkat kerja"),
            MatchPairItem("u12_s1_p2_q3_4", "下班", "xiàbān", "pulang kerja")
        )
    ),
    Exercise(
        id = "u12_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja / pekerjaan",
        sentenceWithBlank = "工作 (________)",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        correctAnswer = "gongzuo",
        keyboardKeys = listOf("g", "o", "n", "z", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "工作"
    ),
    Exercise(
        id = "u12_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perusahaan / kantor",
        sentenceWithBlank = "公司 (________)",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        correctAnswer = "gongsi",
        keyboardKeys = listOf("g", "o", "n", "s", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "公司"
    ),
    Exercise(
        id = "u12_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 在一 家 科技 公司 工作",
        targetPinyin = "Gēge zàiyì jiā kējì gōngsī gōngzuò",
        targetTranslation = "Kakak bekerja di sebuah perusahaan teknologi.",
        options = listOf(
            "Kakak bekerja di sebuah perusahaan teknologi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak bekerja di sebuah perusahaan teknologi.",
        audioToSpeak = "哥哥在一家科技公司工作。"
    ),
    Exercise(
        id = "u12_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 附近有 很多 好吃 的 餐馆",
        targetPinyin = "Gōngsī fùjìnyǒu hěnduō hǎochī de cānguǎn",
        targetTranslation = "Di dekat kantor ada banyak rumah makan enak.",
        options = listOf(
            "Di dekat kantor ada banyak rumah makan enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dekat kantor ada banyak rumah makan enak.",
        audioToSpeak = "公司附近有很多好吃的餐馆。"
    ),
    Exercise(
        id = "u12_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "哥哥 在一 家 科技 公司 工作",
        targetPinyin = "Gēge zàiyì jiā kējì gōngsī gōngzuò",
        targetTranslation = "Kakak bekerja di sebuah perusahaan teknologi.",
        sentenceWithBlank = "Kakak ________ di sebuah perusahaan teknologi.",
        options = listOf("bekerja", "perusahaan", "pulang kerja", "berangkat kerja"),
        correctAnswer = "bekerja",
        audioToSpeak = "哥哥在一家科技公司工作。"
    ),
    Exercise(
        id = "u12_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak bekerja di sebuah perusahaan teknologi.",
        targetHanzi = "哥哥 在一 家 科技 公司 工作",
        targetPinyin = "Gēge zàiyì jiā kējì gōngsī gōngzuò",
        wordChips = listOf("工作:gōngzuò", "公司:gōngsī", "在一:zàiyì", "科技:kējì", "家:jiā", "哥哥:Gēge"),
        correctAnswer = "哥哥,在一,家,科技,公司,工作",
        illustrationRes = 0,
        audioToSpeak = "哥哥在一家科技公司工作。"
    ),
    Exercise(
        id = "u12_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dekat kantor ada banyak rumah makan enak.",
        targetHanzi = "公司 附近有 很多 好吃 的 餐馆",
        targetPinyin = "Gōngsī fùjìnyǒu hěnduō hǎochī de cānguǎn",
        wordChips = listOf("的:de", "附近有:fùjìnyǒu", "餐馆:cānguǎn", "公司:Gōngsī", "好吃:hǎochī", "很多:hěnduō"),
        correctAnswer = "公司,附近有,很多,好吃,的,餐馆",
        audioToSpeak = "公司附近有很多好吃的餐馆。"
    )
)
