package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 1: Sakit & Berobat
 * Kosakata: 生病 (shēngbìng), 看病 (kànbìng)
 */

val bab16Stage1Part1Exercises = listOf(
    Exercise(
        id = "u16_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他今天生病了",
        targetPinyin = "Tā jīntiān shēngbìng le",
        targetTranslation = "Hari ini dia sedang sakit.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:jīntiān", "生病:shēngbìng", "他:Tā", "了:le"),
        correctAnswer = "他,今天,生病,了",
        audioToSpeak = "他今天生病了。"
    ),
    Exercise(
        id = "u16_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈带我看病",
        targetPinyin = "Māma dài wǒ kànbìng",
        targetTranslation = "Ibu membawa saya periksa ke dokter.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看病:kànbìng", "妈妈:Māma", "我:wǒ", "带:dài"),
        correctAnswer = "妈妈,带,我,看病",
        audioToSpeak = "妈妈带我看病。"
    ),
    Exercise(
        id = "u16_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他今天生病了",
        targetPinyin = "Tā jīntiān shēngbìng le",
        targetTranslation = "Hari ini dia sedang sakit.",
        sentenceWithBlank = "____ 今天 生病 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了:le", "今天:jīntiān", "生病:shēngbìng"),
        correctAnswer = "他,了",
        audioToSpeak = "他今天生病了。"
    ),
    Exercise(
        id = "u16_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈带我看病",
        targetPinyin = "Māma dài wǒ kànbìng",
        targetTranslation = "Ibu membawa saya periksa ke dokter.",
        sentenceWithBlank = "____ 带 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "看病:kànbìng", "我:wǒ", "带:dài"),
        correctAnswer = "妈妈,看病",
        audioToSpeak = "妈妈带我看病。"
    ),
    Exercise(
        id = "u16_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s1_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u16_s1_p1_p1_1", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s1_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u16_s1_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u16_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s1_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u16_s1_p1_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u16_s1_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u16_s1_p1_p2_1", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u16_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医院",
        targetPinyin = "yīyuàn",
        targetTranslation = "rumah sakit",
        correctAnswer = "rumah sakit",
        audioToSpeak = "医院",
        pictureOptions = listOf(
            PictureOption("u16_s1_p1_q3_pc1_opt3", "rumah sakit", "", R.drawable.art_fam_home, true),
            PictureOption("u16_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u16_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u16_s1_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u16_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病",
        targetPinyin = "bìng",
        targetTranslation = "penyakit / sakit",
        correctAnswer = "penyakit / sakit",
        audioToSpeak = "病",
        pictureOptions = listOf(
            PictureOption("u16_s1_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u16_s1_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u16_s1_p1_q3_pc2_opt3", "penyakit / sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s1_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u16_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s1_p1_q3_1", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s1_p1_q3_2", "看病", "kànbìng", "berobat / periksa dokter"),
            MatchPairItem("u16_s1_p1_q3_3", "医院", "yīyuàn", "rumah sakit"),
            MatchPairItem("u16_s1_p1_q3_4", "病", "bìng", "penyakit / sakit")
        )
    ),
    Exercise(
        id = "u16_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sakit",
        sentenceWithBlank = "生病 (________)",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        correctAnswer = "shengbing",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "b", "i", "a", "o", "u", "d", "j"),
        audioToSpeak = "生病"
    ),
    Exercise(
        id = "u16_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berobat / periksa dokter",
        sentenceWithBlank = "看病 (________)",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        correctAnswer = "kanbing",
        keyboardKeys = listOf("k", "a", "n", "b", "i", "g", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "看病"
    ),
    Exercise(
        id = "u16_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 今天 生病 了",
        targetPinyin = "Tā jīntiān shēngbìng le",
        targetTranslation = "Hari ini dia sedang sakit.",
        options = listOf(
            "Hari ini dia sedang sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini dia sedang sakit.",
        audioToSpeak = "他今天生病了。"
    ),
    Exercise(
        id = "u16_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 带 我 看病",
        targetPinyin = "Māma dài wǒ kànbìng",
        targetTranslation = "Ibu membawa saya periksa ke dokter.",
        options = listOf(
            "Ibu membawa saya periksa ke dokter.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu membawa saya periksa ke dokter.",
        audioToSpeak = "妈妈带我看病。"
    ),
    Exercise(
        id = "u16_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 今天 生病 了",
        targetPinyin = "Tā jīntiān shēngbìng le",
        targetTranslation = "Hari ini dia sedang sakit.",
        sentenceWithBlank = "Hari ini dia sedang ________.",
        options = listOf("rumah sakit", "sakit", "berobat", "penyakit"),
        correctAnswer = "sakit",
        audioToSpeak = "他今天生病了。"
    ),
    Exercise(
        id = "u16_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini dia sedang sakit.",
        targetHanzi = "他 今天 生病 了",
        targetPinyin = "Tā jīntiān shēngbìng le",
        wordChips = listOf("今天:jīntiān", "生病:shēngbìng", "他:Tā", "了:le"),
        correctAnswer = "他,今天,生病,了",
        illustrationRes = 0,
        audioToSpeak = "他今天生病了。"
    ),
    Exercise(
        id = "u16_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ibu membawa saya periksa ke dokter.",
        targetHanzi = "妈妈 带 我 看病",
        targetPinyin = "Māma dài wǒ kànbìng",
        wordChips = listOf("看病:kànbìng", "妈妈:Māma", "我:wǒ", "带:dài"),
        correctAnswer = "妈妈,带,我,看病",
        audioToSpeak = "妈妈带我看病。"
    )
)

val bab16Stage1Part2Exercises = listOf(
    Exercise(
        id = "u16_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s1_p2_p1_1", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s1_p2_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u16_s1_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u16_s1_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u16_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s1_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u16_s1_p2_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u16_s1_p2_p2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u16_s1_p2_p2_1", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u16_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医院",
        targetPinyin = "yīyuàn",
        targetTranslation = "rumah sakit",
        correctAnswer = "rumah sakit",
        audioToSpeak = "医院",
        pictureOptions = listOf(
            PictureOption("u16_s1_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u16_s1_p2_q3_pc1_opt1", "rumah sakit", "", R.drawable.art_fam_home, true),
            PictureOption("u16_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u16_s1_p2_q3_pc1_opt4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u16_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病",
        targetPinyin = "bìng",
        targetTranslation = "penyakit / sakit",
        correctAnswer = "penyakit / sakit",
        audioToSpeak = "病",
        pictureOptions = listOf(
            PictureOption("u16_s1_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u16_s1_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u16_s1_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u16_s1_p2_q3_pc2_opt4", "penyakit / sakit", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u16_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s1_p2_q3_1", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s1_p2_q3_2", "看病", "kànbìng", "berobat / periksa dokter"),
            MatchPairItem("u16_s1_p2_q3_3", "医院", "yīyuàn", "rumah sakit"),
            MatchPairItem("u16_s1_p2_q3_4", "病", "bìng", "penyakit / sakit")
        )
    ),
    Exercise(
        id = "u16_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sakit",
        sentenceWithBlank = "生病 (________)",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        correctAnswer = "shengbing",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "b", "i", "a", "o", "u", "d", "j"),
        audioToSpeak = "生病"
    ),
    Exercise(
        id = "u16_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berobat / periksa dokter",
        sentenceWithBlank = "看病 (________)",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        correctAnswer = "kanbing",
        keyboardKeys = listOf("k", "a", "n", "b", "i", "g", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "看病"
    ),
    Exercise(
        id = "u16_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 变化大 注意 保暖 别 生病",
        targetPinyin = "Tiānqì biànhuàdà zhùyì bǎonuǎn bié shēngbìng",
        targetTranslation = "Cuaca berubah drastis, jaga kehangatan agar tidak sakit.",
        options = listOf(
            "Cuaca berubah drastis, jaga kehangatan agar tidak sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca berubah drastis, jaga kehangatan agar tidak sakit.",
        audioToSpeak = "天气变化大注意保暖别生病。"
    ),
    Exercise(
        id = "u16_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发烧 了就 赶紧去 医院 看病 吧",
        targetPinyin = "Fāshāo lejiù gǎnjǐnqù yīyuàn kànbìng ba",
        targetTranslation = "Kalau demam segeralah pergi berobat ke rumah sakit.",
        options = listOf(
            "Kalau demam segeralah pergi berobat ke rumah sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau demam segeralah pergi berobat ke rumah sakit.",
        audioToSpeak = "发烧了就赶紧去医院看病吧。"
    ),
    Exercise(
        id = "u16_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天气 变化大 注意 保暖 别 生病",
        targetPinyin = "Tiānqì biànhuàdà zhùyì bǎonuǎn bié shēngbìng",
        targetTranslation = "Cuaca berubah drastis, jaga kehangatan agar tidak sakit.",
        sentenceWithBlank = "Cuaca berubah drastis, jaga kehangatan agar tidak ________.",
        options = listOf("penyakit", "sakit", "rumah sakit", "berobat"),
        correctAnswer = "sakit",
        audioToSpeak = "天气变化大注意保暖别生病。"
    ),
    Exercise(
        id = "u16_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca berubah drastis, jaga kehangatan agar tidak sakit.",
        targetHanzi = "天气 变化大 注意 保暖 别 生病",
        targetPinyin = "Tiānqì biànhuàdà zhùyì bǎonuǎn bié shēngbìng",
        wordChips = listOf("别:bié", "变化大:biànhuàdà", "天气:Tiānqì", "注意:zhùyì", "保暖:bǎonuǎn", "生病:shēngbìng"),
        correctAnswer = "天气,变化大,注意,保暖,别,生病",
        illustrationRes = 0,
        audioToSpeak = "天气变化大注意保暖别生病。"
    ),
    Exercise(
        id = "u16_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalau demam segeralah pergi berobat ke rumah sakit.",
        targetHanzi = "发烧 了就 赶紧去 医院 看病 吧",
        targetPinyin = "Fāshāo lejiù gǎnjǐnqù yīyuàn kànbìng ba",
        wordChips = listOf("看病:kànbìng", "医院:yīyuàn", "赶紧去:gǎnjǐnqù", "吧:ba", "发烧:Fāshāo", "了就:lejiù"),
        correctAnswer = "发烧,了就,赶紧去,医院,看病,吧",
        audioToSpeak = "发烧了就赶紧去医院看病吧。"
    )
)
