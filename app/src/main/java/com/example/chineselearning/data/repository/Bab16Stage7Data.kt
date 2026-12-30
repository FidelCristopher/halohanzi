package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 7: Semua Orang, Sebagian & Semuanya
 * Kosakata: 大家 (dàjiā), 有的 (yǒude), 都 (dōu)
 */

val bab16Stage7Part1Exercises = listOf(
    Exercise(
        id = "u16_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家晚上好呀",
        targetPinyin = "Dàjiā wǎnshang hǎo ya",
        targetTranslation = "Selamat malam semuanya.",
        dialogueSpeakerText = "晚上好！祝你有个愉快的夜晚。",
        dialogueSpeakerPinyin = "Wǎnshang hǎo! Zhù nǐ yǒu gè yúkuài de yèwǎn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("晚上:wǎnshang", "大家:Dàjiā", "好:hǎo", "呀:ya"),
        correctAnswer = "大家,晚上,好,呀",
        audioToSpeak = "大家晚上好呀。"
    ),
    Exercise(
        id = "u16_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们都喜欢中文",
        targetPinyin = "Wǒmen dōu xǐhuan Zhōngwén",
        targetTranslation = "Kami semua suka bahasa Mandarin.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("中文:Zhōngwén", "喜欢:xǐhuan", "我们:Wǒmen", "都:dōu"),
        correctAnswer = "我们,都,喜欢,中文",
        audioToSpeak = "我们都喜欢中文。"
    ),
    Exercise(
        id = "u16_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家晚上好呀",
        targetPinyin = "Dàjiā wǎnshang hǎo ya",
        targetTranslation = "Selamat malam semuanya.",
        sentenceWithBlank = "____ 晚上 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "呀:ya", "晚上:wǎnshang", "好:hǎo"),
        correctAnswer = "大家,呀",
        audioToSpeak = "大家晚上好呀。"
    ),
    Exercise(
        id = "u16_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们都喜欢中文",
        targetPinyin = "Wǒmen dōu xǐhuan Zhōngwén",
        targetTranslation = "Kami semua suka bahasa Mandarin.",
        sentenceWithBlank = "____ 都 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "中文:Zhōngwén", "喜欢:xǐhuan", "都:dōu"),
        correctAnswer = "我们,中文",
        audioToSpeak = "我们都喜欢中文。"
    ),
    Exercise(
        id = "u16_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大家",
        targetPinyin = "dàjiā",
        targetTranslation = "semua orang",
        correctAnswer = "semua orang",
        audioToSpeak = "大家",
        pictureOptions = listOf(
            PictureOption("u16_s7_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u16_s7_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u16_s7_p1_p1_1", "semua orang", "", R.drawable.art_person_single, true),
            PictureOption("u16_s7_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u16_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有的",
        targetPinyin = "yǒude",
        targetTranslation = "sebagian / ada yang",
        correctAnswer = "sebagian / ada yang",
        audioToSpeak = "有的",
        pictureOptions = listOf(
            PictureOption("u16_s7_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u16_s7_p1_p2_1", "sebagian / ada yang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u16_s7_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u16_s7_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u16_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s7_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u16_s7_p1_q3_pc1_opt4", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s7_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u16_s7_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u16_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s7_p1_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u16_s7_p1_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u16_s7_p1_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u16_s7_p1_q3_pc2_opt1", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u16_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s7_p1_q3_1", "大家", "dàjiā", "semua orang"),
            MatchPairItem("u16_s7_p1_q3_2", "有的", "yǒude", "sebagian / ada yang"),
            MatchPairItem("u16_s7_p1_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s7_p1_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semua orang",
        sentenceWithBlank = "大家 (________)",
        targetHanzi = "大家",
        targetPinyin = "dàjiā",
        correctAnswer = "dajia",
        keyboardKeys = listOf("d", "a", "j", "i", "e", "o", "u", "b", "g", "h", "l", "m"),
        audioToSpeak = "大家"
    ),
    Exercise(
        id = "u16_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagian / ada yang",
        sentenceWithBlank = "有的 (________)",
        targetHanzi = "有的",
        targetPinyin = "yǒude",
        correctAnswer = "youde",
        keyboardKeys = listOf("y", "o", "u", "d", "e", "a", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "有的"
    ),
    Exercise(
        id = "u16_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 晚上 好 呀",
        targetPinyin = "Dàjiā wǎnshang hǎo ya",
        targetTranslation = "Selamat malam semuanya.",
        options = listOf(
            "Selamat malam semuanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat malam semuanya.",
        audioToSpeak = "大家晚上好呀。"
    ),
    Exercise(
        id = "u16_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 都 喜欢 中文",
        targetPinyin = "Wǒmen dōu xǐhuan Zhōngwén",
        targetTranslation = "Kami semua suka bahasa Mandarin.",
        options = listOf(
            "Kami semua suka bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami semua suka bahasa Mandarin.",
        audioToSpeak = "我们都喜欢中文。"
    ),
    Exercise(
        id = "u16_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 晚上 好 呀",
        targetPinyin = "Dàjiā wǎnshang hǎo ya",
        targetTranslation = "Selamat malam semuanya.",
        sentenceWithBlank = "Arti dari 「大家」 adalah ________.",
        options = listOf("semua orang", "rumah sakit", "sakit", "berobat"),
        correctAnswer = "semua orang",
        audioToSpeak = "大家晚上好呀。"
    ),
    Exercise(
        id = "u16_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat malam semuanya.",
        targetHanzi = "大家 晚上 好 呀",
        targetPinyin = "Dàjiā wǎnshang hǎo ya",
        wordChips = listOf("晚上:wǎnshang", "大家:Dàjiā", "好:hǎo", "呀:ya"),
        correctAnswer = "大家,晚上,好,呀",
        illustrationRes = 0,
        audioToSpeak = "大家晚上好呀。"
    ),
    Exercise(
        id = "u16_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami semua suka bahasa Mandarin.",
        targetHanzi = "我们 都 喜欢 中文",
        targetPinyin = "Wǒmen dōu xǐhuan Zhōngwén",
        wordChips = listOf("中文:Zhōngwén", "喜欢:xǐhuan", "我们:Wǒmen", "都:dōu"),
        correctAnswer = "我们,都,喜欢,中文",
        audioToSpeak = "我们都喜欢中文。"
    )
)

val bab16Stage7Part2Exercises = listOf(
    Exercise(
        id = "u16_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有的",
        targetPinyin = "yǒude",
        targetTranslation = "sebagian / ada yang",
        correctAnswer = "sebagian / ada yang",
        audioToSpeak = "有的",
        pictureOptions = listOf(
            PictureOption("u16_s7_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u16_s7_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u16_s7_p2_p1_1", "sebagian / ada yang", "", R.drawable.art_edu_study, true),
            PictureOption("u16_s7_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u16_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "都",
        targetPinyin = "dōu",
        targetTranslation = "semuanya",
        correctAnswer = "semuanya",
        audioToSpeak = "都",
        pictureOptions = listOf(
            PictureOption("u16_s7_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u16_s7_p2_p2_1", "semuanya", "", R.drawable.art_tour_travel, true),
            PictureOption("u16_s7_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u16_s7_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u16_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s7_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u16_s7_p2_q3_pc1_opt3", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s7_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u16_s7_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u16_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s7_p2_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u16_s7_p2_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u16_s7_p2_q3_pc2_opt3", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s7_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u16_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s7_p2_q3_1", "有的", "yǒude", "sebagian / ada yang"),
            MatchPairItem("u16_s7_p2_q3_2", "都", "dōu", "semuanya"),
            MatchPairItem("u16_s7_p2_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s7_p2_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagian / ada yang",
        sentenceWithBlank = "有的 (________)",
        targetHanzi = "有的",
        targetPinyin = "yǒude",
        correctAnswer = "youde",
        keyboardKeys = listOf("y", "o", "u", "d", "e", "a", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "有的"
    ),
    Exercise(
        id = "u16_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semuanya",
        sentenceWithBlank = "都 (________)",
        targetHanzi = "都",
        targetPinyin = "dōu",
        correctAnswer = "dou",
        keyboardKeys = listOf("d", "o", "u", "a", "e", "i", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "都"
    ),
    Exercise(
        id = "u16_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下课后 有的 同学 聊天 有的 看书",
        targetPinyin = "Xiàkèhòu yǒude tóngxué liáotiān yǒude kànshū",
        targetTranslation = "Setelah kelas, sebagian siswa mengobrol dan sebagian membaca.",
        options = listOf(
            "Setelah kelas, sebagian siswa mengobrol dan sebagian membaca.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kelas, sebagian siswa mengobrol dan sebagian membaca.",
        audioToSpeak = "下课后有的同学聊天有的看书。"
    ),
    Exercise(
        id = "u16_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家都 到齐 了 咱们 开始 吧",
        targetPinyin = "Dàjiādōu dàoqí le zánmen kāishǐ ba",
        targetTranslation = "Semua orang sudah lengkap, yuk kita mulai.",
        options = listOf(
            "Semua orang sudah lengkap, yuk kita mulai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang sudah lengkap, yuk kita mulai.",
        audioToSpeak = "大家都到齐了咱们开始吧。"
    ),
    Exercise(
        id = "u16_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下课后 有的 同学 聊天 有的 看书",
        targetPinyin = "Xiàkèhòu yǒude tóngxué liáotiān yǒude kànshū",
        targetTranslation = "Setelah kelas, sebagian siswa mengobrol dan sebagian membaca.",
        sentenceWithBlank = "Setelah kelas, ________ siswa mengobrol dan sebagian membaca.",
        options = listOf("sakit", "berobat", "sebagian", "rumah sakit"),
        correctAnswer = "sebagian",
        audioToSpeak = "下课后有的同学聊天有的看书。"
    ),
    Exercise(
        id = "u16_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah kelas, sebagian siswa mengobrol dan sebagian membaca.",
        targetHanzi = "下课后 有的 同学 聊天 有的 看书",
        targetPinyin = "Xiàkèhòu yǒude tóngxué liáotiān yǒude kànshū",
        wordChips = listOf("有的:yǒude", "看书:kànshū", "有的:yǒude", "同学:tóngxué", "聊天:liáotiān", "下课后:Xiàkèhòu"),
        correctAnswer = "下课后,有的,同学,聊天,有的,看书",
        illustrationRes = 0,
        audioToSpeak = "下课后有的同学聊天有的看书。"
    ),
    Exercise(
        id = "u16_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua orang sudah lengkap, yuk kita mulai.",
        targetHanzi = "大家都 到齐 了 咱们 开始 吧",
        targetPinyin = "Dàjiādōu dàoqí le zánmen kāishǐ ba",
        wordChips = listOf("咱们:zánmen", "了:le", "开始:kāishǐ", "吧:ba", "到齐:dàoqí", "大家都:Dàjiādōu"),
        correctAnswer = "大家都,到齐,了,咱们,开始,吧",
        audioToSpeak = "大家都到齐了咱们开始吧。"
    )
)
