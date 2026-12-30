package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 6: Dokter & Perpisahan
 * Kosakata: 医生 (yīshēng), 再见 (zàijiàn)
 */

val bab1Stage6Part1Exercises = listOf(
    Exercise(
        id = "u1_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是一名医生",
        targetPinyin = "Tā shì yìmíng yīshēng",
        targetTranslation = "Dia adalah seorang dokter.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "一名:yìmíng", "医生:yīshēng", "是:shì"),
        correctAnswer = "他,是,一名,医生",
        audioToSpeak = "他是一名医生。"
    ),
    Exercise(
        id = "u1_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师明天再见吧",
        targetPinyin = "Lǎoshī míngtiān zàijiàn ba",
        targetTranslation = "Guru, sampai jumpa besok ya.",
        dialogueSpeakerText = "时间不早了，我先走了。",
        dialogueSpeakerPinyin = "Shíjiān bù zǎo le, wǒ xiān zǒu le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师:Lǎoshī", "明天:míngtiān", "再见:zàijiàn", "吧:ba"),
        correctAnswer = "老师,明天,再见,吧",
        audioToSpeak = "老师明天再见吧。"
    ),
    Exercise(
        id = "u1_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是一名医生",
        targetPinyin = "Tā shì yìmíng yīshēng",
        targetTranslation = "Dia adalah seorang dokter.",
        sentenceWithBlank = "____ 是 一名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "医生:yīshēng", "一名:yìmíng", "是:shì"),
        correctAnswer = "他,医生",
        audioToSpeak = "他是一名医生。"
    ),
    Exercise(
        id = "u1_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师明天再见吧",
        targetPinyin = "Lǎoshī míngtiān zàijiàn ba",
        targetTranslation = "Guru, sampai jumpa besok ya.",
        sentenceWithBlank = "____ 明天 再见 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "吧:ba", "明天:míngtiān", "再见:zàijiàn"),
        correctAnswer = "老师,吧",
        audioToSpeak = "老师明天再见吧。"
    ),
    Exercise(
        id = "u1_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医生",
        targetPinyin = "yīshēng",
        targetTranslation = "dokter",
        correctAnswer = "dokter",
        audioToSpeak = "医生",
        pictureOptions = listOf(
            PictureOption("u1_s6_p1_p1_1", "dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u1_s6_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u1_s6_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u1_s6_p1_p1_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u1_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        targetTranslation = "sampai jumpa",
        correctAnswer = "sampai jumpa",
        audioToSpeak = "再见",
        pictureOptions = listOf(
            PictureOption("u1_s6_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u1_s6_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u1_s6_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u1_s6_p1_p2_1", "sampai jumpa", "", R.drawable.art_etq_bow, true)
        )
    ),
    Exercise(
        id = "u1_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s6_p1_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u1_s6_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u1_s6_p1_q3_pc1_opt1", "halo", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u1_s6_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u1_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s6_p1_q3_pc2_opt1", "Indonesia", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s6_p1_q3_pc2_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u1_s6_p1_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u1_s6_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u1_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s6_p1_q3_1", "医生", "yīshēng", "dokter"),
            MatchPairItem("u1_s6_p1_q3_2", "再见", "zàijiàn", "sampai jumpa"),
            MatchPairItem("u1_s6_p1_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s6_p1_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dokter",
        sentenceWithBlank = "医生 (________)",
        targetHanzi = "医生",
        targetPinyin = "yīshēng",
        correctAnswer = "yisheng",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "g", "a", "o", "u", "b", "d"),
        audioToSpeak = "医生"
    ),
    Exercise(
        id = "u1_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai jumpa",
        sentenceWithBlank = "再见 (________)",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "再见"
    ),
    Exercise(
        id = "u1_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 一名 医生",
        targetPinyin = "Tā shì yìmíng yīshēng",
        targetTranslation = "Dia adalah seorang dokter.",
        options = listOf(
            "Dia adalah seorang dokter.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah seorang dokter.",
        audioToSpeak = "他是一名医生。"
    ),
    Exercise(
        id = "u1_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 明天 再见 吧",
        targetPinyin = "Lǎoshī míngtiān zàijiàn ba",
        targetTranslation = "Guru, sampai jumpa besok ya.",
        options = listOf(
            "Guru, sampai jumpa besok ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru, sampai jumpa besok ya.",
        audioToSpeak = "老师明天再见吧。"
    ),
    Exercise(
        id = "u1_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 是 一名 医生",
        targetPinyin = "Tā shì yìmíng yīshēng",
        targetTranslation = "Dia adalah seorang dokter.",
        sentenceWithBlank = "Dia adalah seorang ________.",
        options = listOf("pelajar", "halo", "Indonesia", "dokter"),
        correctAnswer = "dokter",
        audioToSpeak = "他是一名医生。"
    ),
    Exercise(
        id = "u1_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah seorang dokter.",
        targetHanzi = "他 是 一名 医生",
        targetPinyin = "Tā shì yìmíng yīshēng",
        wordChips = listOf("他:Tā", "一名:yìmíng", "医生:yīshēng", "是:shì"),
        correctAnswer = "他,是,一名,医生",
        illustrationRes = 0,
        audioToSpeak = "他是一名医生。"
    ),
    Exercise(
        id = "u1_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru, sampai jumpa besok ya.",
        targetHanzi = "老师 明天 再见 吧",
        targetPinyin = "Lǎoshī míngtiān zàijiàn ba",
        wordChips = listOf("老师:Lǎoshī", "明天:míngtiān", "再见:zàijiàn", "吧:ba"),
        correctAnswer = "老师,明天,再见,吧",
        audioToSpeak = "老师明天再见吧。"
    )
)

val bab1Stage6Part2Exercises = listOf(
    Exercise(
        id = "u1_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医生",
        targetPinyin = "yīshēng",
        targetTranslation = "dokter",
        correctAnswer = "dokter",
        audioToSpeak = "医生",
        pictureOptions = listOf(
            PictureOption("u1_s6_p2_p1_1", "dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u1_s6_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u1_s6_p2_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u1_s6_p2_p1_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u1_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        targetTranslation = "sampai jumpa",
        correctAnswer = "sampai jumpa",
        audioToSpeak = "再见",
        pictureOptions = listOf(
            PictureOption("u1_s6_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u1_s6_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u1_s6_p2_p2_1", "sampai jumpa", "", R.drawable.art_etq_bow, true),
            PictureOption("u1_s6_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u1_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s6_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u1_s6_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u1_s6_p2_q3_pc1_opt4", "halo", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u1_s6_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u1_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s6_p2_q3_pc2_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u1_s6_p2_q3_pc2_opt2", "Indonesia", "", R.drawable.art_tour_passport, true),
            PictureOption("u1_s6_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u1_s6_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u1_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s6_p2_q3_1", "医生", "yīshēng", "dokter"),
            MatchPairItem("u1_s6_p2_q3_2", "再见", "zàijiàn", "sampai jumpa"),
            MatchPairItem("u1_s6_p2_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s6_p2_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dokter",
        sentenceWithBlank = "医生 (________)",
        targetHanzi = "医生",
        targetPinyin = "yīshēng",
        correctAnswer = "yisheng",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "g", "a", "o", "u", "b", "d"),
        audioToSpeak = "医生"
    ),
    Exercise(
        id = "u1_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai jumpa",
        sentenceWithBlank = "再见 (________)",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "再见"
    ),
    Exercise(
        id = "u1_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 妈妈 不是 老师 是 医生",
        targetPinyin = "Wǒ māma búshì lǎoshī shì yīshēng",
        targetTranslation = "Ibu saya bukan guru, melainkan dokter.",
        options = listOf(
            "Ibu saya bukan guru, melainkan dokter.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu saya bukan guru, melainkan dokter.",
        audioToSpeak = "我妈妈不是老师是医生。"
    ),
    Exercise(
        id = "u1_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 医生 今天 辛苦 了 再见",
        targetPinyin = "Xièxie yīshēng jīntiān xīnkǔ le zàijiàn",
        targetTranslation = "Terima kasih Dokter atas kerja keras hari ini, sampai jumpa.",
        options = listOf(
            "Terima kasih Dokter atas kerja keras hari ini, sampai jumpa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih Dokter atas kerja keras hari ini, sampai jumpa.",
        audioToSpeak = "谢谢医生今天辛苦了再见。"
    ),
    Exercise(
        id = "u1_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 妈妈 不是 老师 是 医生",
        targetPinyin = "Wǒ māma búshì lǎoshī shì yīshēng",
        targetTranslation = "Ibu saya bukan guru, melainkan dokter.",
        sentenceWithBlank = "Ibu saya bukan guru, melainkan ________.",
        options = listOf("dokter", "Indonesia", "pelajar", "halo"),
        correctAnswer = "dokter",
        audioToSpeak = "我妈妈不是老师是医生。"
    ),
    Exercise(
        id = "u1_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu saya bukan guru, melainkan dokter.",
        targetHanzi = "我 妈妈 不是 老师 是 医生",
        targetPinyin = "Wǒ māma búshì lǎoshī shì yīshēng",
        wordChips = listOf("妈妈:māma", "不是:búshì", "医生:yīshēng", "我:Wǒ", "老师:lǎoshī", "是:shì"),
        correctAnswer = "我,妈妈,不是,老师,是,医生",
        illustrationRes = 0,
        audioToSpeak = "我妈妈不是老师是医生。"
    ),
    Exercise(
        id = "u1_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terima kasih Dokter atas kerja keras hari ini, sampai jumpa.",
        targetHanzi = "谢谢 医生 今天 辛苦 了 再见",
        targetPinyin = "Xièxie yīshēng jīntiān xīnkǔ le zàijiàn",
        wordChips = listOf("谢谢:Xièxie", "再见:zàijiàn", "了:le", "今天:jīntiān", "医生:yīshēng", "辛苦:xīnkǔ"),
        correctAnswer = "谢谢,医生,今天,辛苦,了,再见",
        audioToSpeak = "谢谢医生今天辛苦了再见。"
    )
)
