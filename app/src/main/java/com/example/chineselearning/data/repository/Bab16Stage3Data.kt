package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 3: Mampu & Boleh
 * Kosakata: 能 (néng), 可以 (kěyǐ)
 */

val bab16Stage3Part1Exercises = listOf(
    Exercise(
        id = "u16_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我能帮你忙",
        targetPinyin = "Wǒ néng bāng nǐ máng",
        targetTranslation = "Saya bisa membantumu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("帮:bāng", "忙:máng", "你:nǐ", "我:Wǒ", "能:néng"),
        correctAnswer = "我,能,帮,你,忙",
        audioToSpeak = "我能帮你忙。"
    ),
    Exercise(
        id = "u16_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里可以拍照吗",
        targetPinyin = "Zhèlǐ kěyǐ pāizhào ma",
        targetTranslation = "Apakah di sini boleh berfoto?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("可以:kěyǐ", "这里:Zhèlǐ", "拍照:pāizhào", "吗:ma"),
        correctAnswer = "这里,可以,拍照,吗",
        audioToSpeak = "这里可以拍照吗。"
    ),
    Exercise(
        id = "u16_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我能帮你忙",
        targetPinyin = "Wǒ néng bāng nǐ máng",
        targetTranslation = "Saya bisa membantumu.",
        sentenceWithBlank = "____ 能 帮 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "忙:máng", "帮:bāng", "你:nǐ"),
        correctAnswer = "我,忙",
        audioToSpeak = "我能帮你忙。"
    ),
    Exercise(
        id = "u16_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里可以拍照吗",
        targetPinyin = "Zhèlǐ kěyǐ pāizhào ma",
        targetTranslation = "Apakah di sini boleh berfoto?",
        sentenceWithBlank = "____ 可以 拍照 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "吗:ma", "可以:kěyǐ", "拍照:pāizhào"),
        correctAnswer = "这里,吗",
        audioToSpeak = "这里可以拍照吗。"
    ),
    Exercise(
        id = "u16_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能",
        targetPinyin = "néng",
        targetTranslation = "bisa / mampu",
        correctAnswer = "bisa / mampu",
        audioToSpeak = "能",
        pictureOptions = listOf(
            PictureOption("u16_s3_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u16_s3_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u16_s3_p1_p1_1", "bisa / mampu", "", R.drawable.art_edu_study, true),
            PictureOption("u16_s3_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u16_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可以",
        targetPinyin = "kěyǐ",
        targetTranslation = "boleh / dapat",
        correctAnswer = "boleh / dapat",
        audioToSpeak = "可以",
        pictureOptions = listOf(
            PictureOption("u16_s3_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u16_s3_p1_p2_1", "boleh / dapat", "", R.drawable.art_tour_travel, true),
            PictureOption("u16_s3_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u16_s3_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u16_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s3_p1_q3_pc1_opt4", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s3_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u16_s3_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u16_s3_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u16_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s3_p1_q3_pc2_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u16_s3_p1_q3_pc2_opt1", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s3_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u16_s3_p1_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u16_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s3_p1_q3_1", "能", "néng", "bisa / mampu"),
            MatchPairItem("u16_s3_p1_q3_2", "可以", "kěyǐ", "boleh / dapat"),
            MatchPairItem("u16_s3_p1_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s3_p1_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisa / mampu",
        sentenceWithBlank = "能 (________)",
        targetHanzi = "能",
        targetPinyin = "néng",
        correctAnswer = "neng",
        keyboardKeys = listOf("n", "e", "g", "a", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "能"
    ),
    Exercise(
        id = "u16_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "boleh / dapat",
        sentenceWithBlank = "可以 (________)",
        targetHanzi = "可以",
        targetPinyin = "kěyǐ",
        correctAnswer = "keyi",
        keyboardKeys = listOf("k", "e", "y", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "可以"
    ),
    Exercise(
        id = "u16_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 能 帮 你 忙",
        targetPinyin = "Wǒ néng bāng nǐ máng",
        targetTranslation = "Saya bisa membantumu.",
        options = listOf(
            "Saya bisa membantumu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya bisa membantumu.",
        audioToSpeak = "我能帮你忙。"
    ),
    Exercise(
        id = "u16_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 可以 拍照 吗",
        targetPinyin = "Zhèlǐ kěyǐ pāizhào ma",
        targetTranslation = "Apakah di sini boleh berfoto?",
        options = listOf(
            "Apakah di sini boleh berfoto?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah di sini boleh berfoto?",
        audioToSpeak = "这里可以拍照吗。"
    ),
    Exercise(
        id = "u16_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 能 帮 你 忙",
        targetPinyin = "Wǒ néng bāng nǐ máng",
        targetTranslation = "Saya bisa membantumu.",
        sentenceWithBlank = "Saya ________ membantumu.",
        options = listOf("sakit", "berobat", "rumah sakit", "bisa"),
        correctAnswer = "bisa",
        audioToSpeak = "我能帮你忙。"
    ),
    Exercise(
        id = "u16_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bisa membantumu.",
        targetHanzi = "我 能 帮 你 忙",
        targetPinyin = "Wǒ néng bāng nǐ máng",
        wordChips = listOf("帮:bāng", "忙:máng", "你:nǐ", "我:Wǒ", "能:néng"),
        correctAnswer = "我,能,帮,你,忙",
        illustrationRes = 0,
        audioToSpeak = "我能帮你忙。"
    ),
    Exercise(
        id = "u16_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apakah di sini boleh berfoto?",
        targetHanzi = "这里 可以 拍照 吗",
        targetPinyin = "Zhèlǐ kěyǐ pāizhào ma",
        wordChips = listOf("可以:kěyǐ", "这里:Zhèlǐ", "拍照:pāizhào", "吗:ma"),
        correctAnswer = "这里,可以,拍照,吗",
        audioToSpeak = "这里可以拍照吗。"
    )
)

val bab16Stage3Part2Exercises = listOf(
    Exercise(
        id = "u16_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能",
        targetPinyin = "néng",
        targetTranslation = "bisa / mampu",
        correctAnswer = "bisa / mampu",
        audioToSpeak = "能",
        pictureOptions = listOf(
            PictureOption("u16_s3_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u16_s3_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u16_s3_p2_p1_1", "bisa / mampu", "", R.drawable.art_two_friends, true),
            PictureOption("u16_s3_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u16_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可以",
        targetPinyin = "kěyǐ",
        targetTranslation = "boleh / dapat",
        correctAnswer = "boleh / dapat",
        audioToSpeak = "可以",
        pictureOptions = listOf(
            PictureOption("u16_s3_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u16_s3_p2_p2_1", "boleh / dapat", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u16_s3_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u16_s3_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u16_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s3_p2_q3_pc1_opt3", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s3_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u16_s3_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u16_s3_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u16_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s3_p2_q3_pc2_opt2", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s3_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u16_s3_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u16_s3_p2_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u16_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s3_p2_q3_1", "能", "néng", "bisa / mampu"),
            MatchPairItem("u16_s3_p2_q3_2", "可以", "kěyǐ", "boleh / dapat"),
            MatchPairItem("u16_s3_p2_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s3_p2_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisa / mampu",
        sentenceWithBlank = "能 (________)",
        targetHanzi = "能",
        targetPinyin = "néng",
        correctAnswer = "neng",
        keyboardKeys = listOf("n", "e", "g", "a", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "能"
    ),
    Exercise(
        id = "u16_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "boleh / dapat",
        sentenceWithBlank = "可以 (________)",
        targetHanzi = "可以",
        targetPinyin = "kěyǐ",
        correctAnswer = "keyi",
        keyboardKeys = listOf("k", "e", "y", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "可以"
    ),
    Exercise(
        id = "u16_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 早上 我能 准时 到 公司",
        targetPinyin = "Míngtiān zǎoshang wǒnéng zhǔnshí dào gōngsī",
        targetTranslation = "Besok pagi saya bisa tiba di kantor tepat waktu.",
        options = listOf(
            "Besok pagi saya bisa tiba di kantor tepat waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok pagi saya bisa tiba di kantor tepat waktu.",
        audioToSpeak = "明天早上我能准时到公司。"
    ),
    Exercise(
        id = "u16_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 我 可以 坐在 这儿 吗",
        targetPinyin = "Qǐngwèn wǒ kěyǐ zuòzài zhèr ma",
        targetTranslation = "Permisi, bolehkah saya duduk di sini?",
        options = listOf(
            "Permisi, bolehkah saya duduk di sini?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, bolehkah saya duduk di sini?",
        audioToSpeak = "请问我可以坐在这儿吗。"
    ),
    Exercise(
        id = "u16_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 早上 我能 准时 到 公司",
        targetPinyin = "Míngtiān zǎoshang wǒnéng zhǔnshí dào gōngsī",
        targetTranslation = "Besok pagi saya bisa tiba di kantor tepat waktu.",
        sentenceWithBlank = "Besok pagi saya ________ tiba di kantor tepat waktu.",
        options = listOf("rumah sakit", "berobat", "bisa", "sakit"),
        correctAnswer = "bisa",
        audioToSpeak = "明天早上我能准时到公司。"
    ),
    Exercise(
        id = "u16_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi saya bisa tiba di kantor tepat waktu.",
        targetHanzi = "明天 早上 我能 准时 到 公司",
        targetPinyin = "Míngtiān zǎoshang wǒnéng zhǔnshí dào gōngsī",
        wordChips = listOf("到:dào", "我能:wǒnéng", "准时:zhǔnshí", "明天:Míngtiān", "公司:gōngsī", "早上:zǎoshang"),
        correctAnswer = "明天,早上,我能,准时,到,公司",
        illustrationRes = 0,
        audioToSpeak = "明天早上我能准时到公司。"
    ),
    Exercise(
        id = "u16_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, bolehkah saya duduk di sini?",
        targetHanzi = "请问 我 可以 坐在 这儿 吗",
        targetPinyin = "Qǐngwèn wǒ kěyǐ zuòzài zhèr ma",
        wordChips = listOf("这儿:zhèr", "可以:kěyǐ", "请问:Qǐngwèn", "我:wǒ", "吗:ma", "坐在:zuòzài"),
        correctAnswer = "请问,我,可以,坐在,这儿,吗",
        audioToSpeak = "请问我可以坐在这儿吗。"
    )
)
