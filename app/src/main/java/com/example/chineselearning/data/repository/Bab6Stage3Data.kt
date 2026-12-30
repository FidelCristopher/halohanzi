package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 3: Adik Laki-laki & Perempuan
 * Kosakata: 弟弟 (dìdi), 妹妹 (mèimei)
 */

val bab6Stage3Part1Exercises = listOf(
    Exercise(
        id = "u6_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟正在上小学",
        targetPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        targetTranslation = "Adik laki-laki sedang bersekolah di SD.",
        dialogueSpeakerText = "妹妹长得很可爱",
        dialogueSpeakerPinyin = "Mèimei zhǎngde hěn kěài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正在:zhèngzài", "上:shàng", "小学:xiǎoxué", "弟弟:Dìdi"),
        correctAnswer = "弟弟,正在,上,小学",
        audioToSpeak = "弟弟正在上小学。"
    ),
    Exercise(
        id = "u6_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹长得很可爱",
        targetPinyin = "Mèimei zhǎngde hěn kěài",
        targetTranslation = "Adik perempuan sangat lucu dan manis.",
        dialogueSpeakerText = "弟弟正在上小学",
        dialogueSpeakerPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "长得:zhǎngde", "可爱:kěài", "妹妹:Mèimei"),
        correctAnswer = "妹妹,长得,很,可爱",
        audioToSpeak = "妹妹长得很可爱。"
    ),
    Exercise(
        id = "u6_s3_p1_img_q1",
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
        id = "u6_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹长得很可爱",
        targetPinyin = "Mèimei zhǎngde hěn kěài",
        targetTranslation = "Adik perempuan sangat lucu dan manis.",
        sentenceWithBlank = "____ 长得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "可爱:kěài", "很:hěn", "长得:zhǎngde"),
        correctAnswer = "妹妹,可爱",
        audioToSpeak = "妹妹长得很可爱。"
    ),
    Exercise(
        id = "u6_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弟弟",
        targetPinyin = "dìdi",
        targetTranslation = "adik laki-laki",
        correctAnswer = "adik laki-laki",
        audioToSpeak = "弟弟",
        pictureOptions = listOf(
            PictureOption("u6_s3_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u6_s3_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u6_s3_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u6_s3_p1_p1_1", "adik laki-laki", "", R.drawable.art_child_boy, true)
        )
    ),
    Exercise(
        id = "u6_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妹妹",
        targetPinyin = "mèimei",
        targetTranslation = "adik perempuan",
        correctAnswer = "adik perempuan",
        audioToSpeak = "妹妹",
        pictureOptions = listOf(
            PictureOption("u6_s3_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u6_s3_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u6_s3_p1_p2_1", "adik perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u6_s3_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u6_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s3_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u6_s3_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u6_s3_p1_q3_pc1_opt2", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s3_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u6_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s3_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u6_s3_p1_q3_pc2_opt2", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s3_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u6_s3_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u6_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s3_p1_q3_1", "弟弟", "dìdi", "adik laki-laki"),
            MatchPairItem("u6_s3_p1_q3_2", "妹妹", "mèimei", "adik perempuan"),
            MatchPairItem("u6_s3_p1_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s3_p1_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adik laki-laki",
        sentenceWithBlank = "弟弟 (________)",
        targetHanzi = "弟弟",
        targetPinyin = "dìdi",
        correctAnswer = "didi",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "弟弟"
    ),
    Exercise(
        id = "u6_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adik perempuan",
        sentenceWithBlank = "妹妹 (________)",
        targetHanzi = "妹妹",
        targetPinyin = "mèimei",
        correctAnswer = "meimei",
        keyboardKeys = listOf("m", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "妹妹"
    ),
    Exercise(
        id = "u6_s3_p1_q6",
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
        id = "u6_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 长得 很 可爱",
        targetPinyin = "Mèimei zhǎngde hěn kěài",
        targetTranslation = "Adik perempuan sangat lucu dan manis.",
        options = listOf(
            "Adik perempuan sangat lucu dan manis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik perempuan sangat lucu dan manis.",
        audioToSpeak = "妹妹长得很可爱。"
    ),
    Exercise(
        id = "u6_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "弟弟 正在 上 小学",
        targetPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        targetTranslation = "Adik laki-laki sedang bersekolah di SD.",
        sentenceWithBlank = "________ sedang bersekolah di SD.",
        options = listOf("kakak laki-laki", "ibu", "adik laki-laki", "ayah"),
        correctAnswer = "adik laki-laki",
        audioToSpeak = "弟弟正在上小学。"
    ),
    Exercise(
        id = "u6_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki sedang bersekolah di SD.",
        targetHanzi = "弟弟 正在 上 小学",
        targetPinyin = "Dìdi zhèngzài shàng xiǎoxué",
        wordChips = listOf("正在:zhèngzài", "上:shàng", "小学:xiǎoxué", "弟弟:Dìdi"),
        correctAnswer = "弟弟,正在,上,小学",
        illustrationRes = 0,
        audioToSpeak = "弟弟正在上小学。"
    ),
    Exercise(
        id = "u6_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik perempuan sangat lucu dan manis.",
        targetHanzi = "妹妹 长得 很 可爱",
        targetPinyin = "Mèimei zhǎngde hěn kěài",
        wordChips = listOf("很:hěn", "长得:zhǎngde", "可爱:kěài", "妹妹:Mèimei"),
        correctAnswer = "妹妹,长得,很,可爱",
        audioToSpeak = "妹妹长得很可爱。"
    )
)

val bab6Stage3Part2Exercises = listOf(
    Exercise(
        id = "u6_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弟弟",
        targetPinyin = "dìdi",
        targetTranslation = "adik laki-laki",
        correctAnswer = "adik laki-laki",
        audioToSpeak = "弟弟",
        pictureOptions = listOf(
            PictureOption("u6_s3_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u6_s3_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u6_s3_p2_p1_1", "adik laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u6_s3_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u6_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妹妹",
        targetPinyin = "mèimei",
        targetTranslation = "adik perempuan",
        correctAnswer = "adik perempuan",
        audioToSpeak = "妹妹",
        pictureOptions = listOf(
            PictureOption("u6_s3_p2_p2_1", "adik perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u6_s3_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u6_s3_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u6_s3_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u6_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s3_p2_q3_pc1_opt1", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s3_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u6_s3_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u6_s3_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u6_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s3_p2_q3_pc2_opt4", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s3_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u6_s3_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u6_s3_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u6_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s3_p2_q3_1", "弟弟", "dìdi", "adik laki-laki"),
            MatchPairItem("u6_s3_p2_q3_2", "妹妹", "mèimei", "adik perempuan"),
            MatchPairItem("u6_s3_p2_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s3_p2_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adik laki-laki",
        sentenceWithBlank = "弟弟 (________)",
        targetHanzi = "弟弟",
        targetPinyin = "dìdi",
        correctAnswer = "didi",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "弟弟"
    ),
    Exercise(
        id = "u6_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adik perempuan",
        sentenceWithBlank = "妹妹 (________)",
        targetHanzi = "妹妹",
        targetPinyin = "mèimei",
        correctAnswer = "meimei",
        keyboardKeys = listOf("m", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "妹妹"
    ),
    Exercise(
        id = "u6_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 每天 放学 后都 去 踢球",
        targetPinyin = "Dìdi měitiān fàngxué hòudōu qù tīqiú",
        targetTranslation = "Adik laki-laki setiap pulang sekolah selalu main bola.",
        options = listOf(
            "Adik laki-laki setiap pulang sekolah selalu main bola.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik laki-laki setiap pulang sekolah selalu main bola.",
        audioToSpeak = "弟弟每天放学后都去踢球。"
    ),
    Exercise(
        id = "u6_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我帮 妹妹 一起 复习 汉语 课",
        targetPinyin = "Wǒbāng mèimei yìqǐ fùxí Hànyǔ kè",
        targetTranslation = "Saya membantu adik perempuan mengulang pelajaran Mandarin.",
        options = listOf(
            "Saya membantu adik perempuan mengulang pelajaran Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membantu adik perempuan mengulang pelajaran Mandarin.",
        audioToSpeak = "我帮妹妹一起复习汉语课。"
    ),
    Exercise(
        id = "u6_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "弟弟 每天 放学 后都 去 踢球",
        targetPinyin = "Dìdi měitiān fàngxué hòudōu qù tīqiú",
        targetTranslation = "Adik laki-laki setiap pulang sekolah selalu main bola.",
        sentenceWithBlank = "________ setiap pulang sekolah selalu main bola.",
        options = listOf("kakak laki-laki", "adik laki-laki", "ayah", "ibu"),
        correctAnswer = "adik laki-laki",
        audioToSpeak = "弟弟每天放学后都去踢球。"
    ),
    Exercise(
        id = "u6_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki setiap pulang sekolah selalu main bola.",
        targetHanzi = "弟弟 每天 放学 后都 去 踢球",
        targetPinyin = "Dìdi měitiān fàngxué hòudōu qù tīqiú",
        wordChips = listOf("踢球:tīqiú", "每天:měitiān", "弟弟:Dìdi", "放学:fàngxué", "后都:hòudōu", "去:qù"),
        correctAnswer = "弟弟,每天,放学,后都,去,踢球",
        illustrationRes = 0,
        audioToSpeak = "弟弟每天放学后都去踢球。"
    ),
    Exercise(
        id = "u6_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya membantu adik perempuan mengulang pelajaran Mandarin.",
        targetHanzi = "我帮 妹妹 一起 复习 汉语 课",
        targetPinyin = "Wǒbāng mèimei yìqǐ fùxí Hànyǔ kè",
        wordChips = listOf("妹妹:mèimei", "汉语:Hànyǔ", "复习:fùxí", "一起:yìqǐ", "课:kè", "我帮:Wǒbāng"),
        correctAnswer = "我帮,妹妹,一起,复习,汉语,课",
        audioToSpeak = "我帮妹妹一起复习汉语课。"
    )
)
