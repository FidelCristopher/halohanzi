package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 5: Datang & Pulang
 * Kosakata: 来 (lái), 回 (huí)
 */

val bab10Stage5Part1Exercises = listOf(
    Exercise(
        id = "u10_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "欢迎你来我家",
        targetPinyin = "Huānyíng nǐ lái wǒjiā",
        targetTranslation = "Selamat datang di rumah saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "我家:wǒjiā", "来:lái", "欢迎:Huānyíng"),
        correctAnswer = "欢迎,你,来,我家",
        audioToSpeak = "欢迎你来我家。"
    ),
    Exercise(
        id = "u10_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我六点回家",
        targetPinyin = "Wǒ liù diǎn huí jiā",
        targetTranslation = "Saya pulang ke rumah pukul enam.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "六:liù", "家:jiā", "点:diǎn", "回:huí"),
        correctAnswer = "我,六,点,回,家",
        audioToSpeak = "我六点回家。"
    ),
    Exercise(
        id = "u10_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "欢迎你来我家",
        targetPinyin = "Huānyíng nǐ lái wǒjiā",
        targetTranslation = "Selamat datang di rumah saya.",
        sentenceWithBlank = "____ 你 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("欢迎:Huānyíng", "我家:wǒjiā", "你:nǐ", "来:lái"),
        correctAnswer = "欢迎,我家",
        audioToSpeak = "欢迎你来我家。"
    ),
    Exercise(
        id = "u10_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我六点回家",
        targetPinyin = "Wǒ liù diǎn huí jiā",
        targetTranslation = "Saya pulang ke rumah pukul enam.",
        sentenceWithBlank = "____ 六 点 回 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "家:jiā", "六:liù", "点:diǎn"),
        correctAnswer = "我,家",
        audioToSpeak = "我六点回家。"
    ),
    Exercise(
        id = "u10_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来",
        targetPinyin = "lái",
        targetTranslation = "datang",
        correctAnswer = "datang",
        audioToSpeak = "来",
        pictureOptions = listOf(
            PictureOption("u10_s5_p1_p1_1", "datang", "", R.drawable.art_trans_go, true),
            PictureOption("u10_s5_p1_p1_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u10_s5_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u10_s5_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u10_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回",
        targetPinyin = "huí",
        targetTranslation = "pulang / kembali",
        correctAnswer = "pulang / kembali",
        audioToSpeak = "回",
        pictureOptions = listOf(
            PictureOption("u10_s5_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u10_s5_p1_p2_1", "pulang / kembali", "", R.drawable.art_pos_back, true),
            PictureOption("u10_s5_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u10_s5_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u10_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s5_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u10_s5_p1_q3_pc1_opt3", "kendaraan / mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u10_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u10_s5_p1_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u10_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s5_p1_q3_pc2_opt3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u10_s5_p1_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u10_s5_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u10_s5_p1_q3_pc2_opt4", "naik / duduk", "", R.drawable.art_fam_chair, true)
        )
    ),
    Exercise(
        id = "u10_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s5_p1_q3_1", "来", "lái", "datang"),
            MatchPairItem("u10_s5_p1_q3_2", "回", "huí", "pulang / kembali"),
            MatchPairItem("u10_s5_p1_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s5_p1_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "datang",
        sentenceWithBlank = "来 (________)",
        targetHanzi = "来",
        targetPinyin = "lái",
        correctAnswer = "lai",
        keyboardKeys = listOf("l", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "来"
    ),
    Exercise(
        id = "u10_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang / kembali",
        sentenceWithBlank = "回 (________)",
        targetHanzi = "回",
        targetPinyin = "huí",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "回"
    ),
    Exercise(
        id = "u10_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 你 来 我家",
        targetPinyin = "Huānyíng nǐ lái wǒjiā",
        targetTranslation = "Selamat datang di rumah saya.",
        options = listOf(
            "Selamat datang di rumah saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat datang di rumah saya.",
        audioToSpeak = "欢迎你来我家。"
    ),
    Exercise(
        id = "u10_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 六 点 回 家",
        targetPinyin = "Wǒ liù diǎn huí jiā",
        targetTranslation = "Saya pulang ke rumah pukul enam.",
        options = listOf(
            "Saya pulang ke rumah pukul enam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya pulang ke rumah pukul enam.",
        audioToSpeak = "我六点回家。"
    ),
    Exercise(
        id = "u10_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "欢迎 你 来 我家",
        targetPinyin = "Huānyíng nǐ lái wǒjiā",
        targetTranslation = "Selamat datang di rumah saya.",
        sentenceWithBlank = "Selamat ________ di rumah saya.",
        options = listOf("taksi", "kendaraan", "datang", "naik"),
        correctAnswer = "datang",
        audioToSpeak = "欢迎你来我家。"
    ),
    Exercise(
        id = "u10_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat datang di rumah saya.",
        targetHanzi = "欢迎 你 来 我家",
        targetPinyin = "Huānyíng nǐ lái wǒjiā",
        wordChips = listOf("你:nǐ", "我家:wǒjiā", "来:lái", "欢迎:Huānyíng"),
        correctAnswer = "欢迎,你,来,我家",
        illustrationRes = 0,
        audioToSpeak = "欢迎你来我家。"
    ),
    Exercise(
        id = "u10_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya pulang ke rumah pukul enam.",
        targetHanzi = "我 六 点 回 家",
        targetPinyin = "Wǒ liù diǎn huí jiā",
        wordChips = listOf("我:Wǒ", "六:liù", "家:jiā", "点:diǎn", "回:huí"),
        correctAnswer = "我,六,点,回,家",
        audioToSpeak = "我六点回家。"
    )
)

val bab10Stage5Part2Exercises = listOf(
    Exercise(
        id = "u10_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来",
        targetPinyin = "lái",
        targetTranslation = "datang",
        correctAnswer = "datang",
        audioToSpeak = "来",
        pictureOptions = listOf(
            PictureOption("u10_s5_p2_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u10_s5_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u10_s5_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u10_s5_p2_p1_1", "datang", "", R.drawable.art_trans_go, true)
        )
    ),
    Exercise(
        id = "u10_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回",
        targetPinyin = "huí",
        targetTranslation = "pulang / kembali",
        correctAnswer = "pulang / kembali",
        audioToSpeak = "回",
        pictureOptions = listOf(
            PictureOption("u10_s5_p2_p2_1", "pulang / kembali", "", R.drawable.art_pos_back, true),
            PictureOption("u10_s5_p2_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u10_s5_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u10_s5_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u10_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s5_p2_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u10_s5_p2_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u10_s5_p2_q3_pc1_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u10_s5_p2_q3_pc1_opt2", "kendaraan / mobil", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u10_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s5_p2_q3_pc2_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u10_s5_p2_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u10_s5_p2_q3_pc2_opt1", "naik / duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u10_s5_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u10_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s5_p2_q3_1", "来", "lái", "datang"),
            MatchPairItem("u10_s5_p2_q3_2", "回", "huí", "pulang / kembali"),
            MatchPairItem("u10_s5_p2_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s5_p2_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "datang",
        sentenceWithBlank = "来 (________)",
        targetHanzi = "来",
        targetPinyin = "lái",
        correctAnswer = "lai",
        keyboardKeys = listOf("l", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "来"
    ),
    Exercise(
        id = "u10_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang / kembali",
        sentenceWithBlank = "回 (________)",
        targetHanzi = "回",
        targetPinyin = "huí",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "回"
    ),
    Exercise(
        id = "u10_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 什么 时候 来 印度尼西亚 玩",
        targetPinyin = "Nǐ shénme shíhou lái Yìndùníxīyà wán",
        targetTranslation = "Kapan kamu datang berwisata ke Indonesia?",
        options = listOf(
            "Kapan kamu datang berwisata ke Indonesia?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kapan kamu datang berwisata ke Indonesia?",
        audioToSpeak = "你什么时候来印度尼西亚玩。"
    ),
    Exercise(
        id = "u10_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 不早了 我们 回 宿舍 吧",
        targetPinyin = "Shíjiān bùzǎole wǒmen huí sùshè ba",
        targetTranslation = "Hari sudah larut, yuk kita kembali ke asrama.",
        options = listOf(
            "Hari sudah larut, yuk kita kembali ke asrama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari sudah larut, yuk kita kembali ke asrama.",
        audioToSpeak = "时间不早了我们回宿舍吧。"
    ),
    Exercise(
        id = "u10_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 什么 时候 来 印度尼西亚 玩",
        targetPinyin = "Nǐ shénme shíhou lái Yìndùníxīyà wán",
        targetTranslation = "Kapan kamu datang berwisata ke Indonesia?",
        sentenceWithBlank = "Kapan kamu ________ berwisata ke Indonesia?",
        options = listOf("datang", "naik", "kendaraan", "taksi"),
        correctAnswer = "datang",
        audioToSpeak = "你什么时候来印度尼西亚玩。"
    ),
    Exercise(
        id = "u10_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kapan kamu datang berwisata ke Indonesia?",
        targetHanzi = "你 什么 时候 来 印度尼西亚 玩",
        targetPinyin = "Nǐ shénme shíhou lái Yìndùníxīyà wán",
        wordChips = listOf("什么:shénme", "你:Nǐ", "玩:wán", "时候:shíhou", "来:lái", "印度尼西亚:Yìndùníxīyà"),
        correctAnswer = "你,什么,时候,来,印度尼西亚,玩",
        illustrationRes = 0,
        audioToSpeak = "你什么时候来印度尼西亚玩。"
    ),
    Exercise(
        id = "u10_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari sudah larut, yuk kita kembali ke asrama.",
        targetHanzi = "时间 不早了 我们 回 宿舍 吧",
        targetPinyin = "Shíjiān bùzǎole wǒmen huí sùshè ba",
        wordChips = listOf("不早了:bùzǎole", "吧:ba", "时间:Shíjiān", "我们:wǒmen", "回:huí", "宿舍:sùshè"),
        correctAnswer = "时间,不早了,我们,回,宿舍,吧",
        audioToSpeak = "时间不早了我们回宿舍吧。"
    )
)
