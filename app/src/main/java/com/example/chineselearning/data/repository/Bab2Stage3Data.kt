package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 3: Pacar Perempuan & Rekan Kerja
 * Kosakata: 女朋友 (nǚpéngyou), 同事 (tóngshì)
 */

val bab2Stage3Part1Exercises = listOf(
    Exercise(
        id = "u2_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是我女朋友",
        targetPinyin = "Tā shì wǒ nǚpéngyou",
        targetTranslation = "Dia adalah pacar perempuan saya.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "是:shì", "她:Tā", "女朋友:nǚpéngyou"),
        correctAnswer = "她,是,我,女朋友",
        audioToSpeak = "她是我女朋友。"
    ),
    Exercise(
        id = "u2_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们是公司同事",
        targetPinyin = "Wǒmen shì gōngsī tóngshì",
        targetTranslation = "Kami adalah rekan sekantor.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "公司:gōngsī", "是:shì", "同事:tóngshì"),
        correctAnswer = "我们,是,公司,同事",
        audioToSpeak = "我们是公司同事。"
    ),
    Exercise(
        id = "u2_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是我女朋友",
        targetPinyin = "Tā shì wǒ nǚpéngyou",
        targetTranslation = "Dia adalah pacar perempuan saya.",
        sentenceWithBlank = "____ 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "女朋友:nǚpéngyou", "我:wǒ", "是:shì"),
        correctAnswer = "她,女朋友",
        audioToSpeak = "她是我女朋友。"
    ),
    Exercise(
        id = "u2_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们是公司同事",
        targetPinyin = "Wǒmen shì gōngsī tóngshì",
        targetTranslation = "Kami adalah rekan sekantor.",
        sentenceWithBlank = "____ 是 公司 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "同事:tóngshì", "公司:gōngsī", "是:shì"),
        correctAnswer = "我们,同事",
        audioToSpeak = "我们是公司同事。"
    ),
    Exercise(
        id = "u2_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女朋友",
        targetPinyin = "nǚpéngyou",
        targetTranslation = "pacar perempuan",
        correctAnswer = "pacar perempuan",
        audioToSpeak = "女朋友",
        pictureOptions = listOf(
            PictureOption("u2_s3_p1_p1_1", "pacar perempuan", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u2_s3_p1_p1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u2_s3_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u2_s3_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u2_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u2_s3_p1_p2_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u2_s3_p1_p2_1", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u2_s3_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u2_s3_p1_p2_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u2_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u2_s3_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u2_s3_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u2_s3_p1_q3_pc1_opt1", "teman sekelas", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u2_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s3_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u2_s3_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u2_s3_p1_q3_pc2_opt2", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s3_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u2_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s3_p1_q3_1", "女朋友", "nǚpéngyou", "pacar perempuan"),
            MatchPairItem("u2_s3_p1_q3_2", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u2_s3_p1_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s3_p1_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pacar perempuan",
        sentenceWithBlank = "女朋友 (________)",
        targetHanzi = "女朋友",
        targetPinyin = "nǚpéngyou",
        correctAnswer = "nvpengyou",
        keyboardKeys = listOf("n", "v", "p", "e", "g", "y", "o", "u", "a", "i", "b", "d"),
        audioToSpeak = "女朋友"
    ),
    Exercise(
        id = "u2_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan kerja",
        sentenceWithBlank = "同事 (________)",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "同事"
    ),
    Exercise(
        id = "u2_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 我 女朋友",
        targetPinyin = "Tā shì wǒ nǚpéngyou",
        targetTranslation = "Dia adalah pacar perempuan saya.",
        options = listOf(
            "Dia adalah pacar perempuan saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah pacar perempuan saya.",
        audioToSpeak = "她是我女朋友。"
    ),
    Exercise(
        id = "u2_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 是 公司 同事",
        targetPinyin = "Wǒmen shì gōngsī tóngshì",
        targetTranslation = "Kami adalah rekan sekantor.",
        options = listOf(
            "Kami adalah rekan sekantor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami adalah rekan sekantor.",
        audioToSpeak = "我们是公司同事。"
    ),
    Exercise(
        id = "u2_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 是 我 女朋友",
        targetPinyin = "Tā shì wǒ nǚpéngyou",
        targetTranslation = "Dia adalah pacar perempuan saya.",
        sentenceWithBlank = "Dia adalah ________ saya.",
        options = listOf("teman sekelas", "pacar perempuan", "teman", "akhiran jamak"),
        correctAnswer = "pacar perempuan",
        audioToSpeak = "她是我女朋友。"
    ),
    Exercise(
        id = "u2_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah pacar perempuan saya.",
        targetHanzi = "她 是 我 女朋友",
        targetPinyin = "Tā shì wǒ nǚpéngyou",
        wordChips = listOf("我:wǒ", "是:shì", "她:Tā", "女朋友:nǚpéngyou"),
        correctAnswer = "她,是,我,女朋友",
        illustrationRes = 0,
        audioToSpeak = "她是我女朋友。"
    ),
    Exercise(
        id = "u2_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami adalah rekan sekantor.",
        targetHanzi = "我们 是 公司 同事",
        targetPinyin = "Wǒmen shì gōngsī tóngshì",
        wordChips = listOf("我们:Wǒmen", "公司:gōngsī", "是:shì", "同事:tóngshì"),
        correctAnswer = "我们,是,公司,同事",
        audioToSpeak = "我们是公司同事。"
    )
)

val bab2Stage3Part2Exercises = listOf(
    Exercise(
        id = "u2_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女朋友",
        targetPinyin = "nǚpéngyou",
        targetTranslation = "pacar perempuan",
        correctAnswer = "pacar perempuan",
        audioToSpeak = "女朋友",
        pictureOptions = listOf(
            PictureOption("u2_s3_p2_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u2_s3_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u2_s3_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u2_s3_p2_p1_1", "pacar perempuan", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u2_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u2_s3_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u2_s3_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u2_s3_p2_p2_1", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u2_s3_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u2_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s3_p2_q3_pc1_opt4", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s3_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u2_s3_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u2_s3_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u2_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s3_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u2_s3_p2_q3_pc2_opt4", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s3_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u2_s3_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u2_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s3_p2_q3_1", "女朋友", "nǚpéngyou", "pacar perempuan"),
            MatchPairItem("u2_s3_p2_q3_2", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u2_s3_p2_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s3_p2_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pacar perempuan",
        sentenceWithBlank = "女朋友 (________)",
        targetHanzi = "女朋友",
        targetPinyin = "nǚpéngyou",
        correctAnswer = "nvpengyou",
        keyboardKeys = listOf("n", "v", "p", "e", "g", "y", "o", "u", "a", "i", "b", "d"),
        audioToSpeak = "女朋友"
    ),
    Exercise(
        id = "u2_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan kerja",
        sentenceWithBlank = "同事 (________)",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "同事"
    ),
    Exercise(
        id = "u2_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 女朋友 很 喜欢 喝 奶茶",
        targetPinyin = "Wǒ nǚpéngyou hěn xǐhuan hē nǎichá",
        targetTranslation = "Pacar saya sangat suka minum teh susu.",
        options = listOf(
            "Pacar saya sangat suka minum teh susu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pacar saya sangat suka minum teh susu.",
        audioToSpeak = "我女朋友很喜欢喝奶茶。"
    ),
    Exercise(
        id = "u2_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中午 我和 同事 一起 吃 午饭",
        targetPinyin = "Zhōngwǔ wǒhé tóngshì yìqǐ chī wǔfàn",
        targetTranslation = "Siang ini saya makan siang bersama rekan kerja.",
        options = listOf(
            "Siang ini saya makan siang bersama rekan kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siang ini saya makan siang bersama rekan kerja.",
        audioToSpeak = "中午我和同事一起吃午饭。"
    ),
    Exercise(
        id = "u2_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 女朋友 很 喜欢 喝 奶茶",
        targetPinyin = "Wǒ nǚpéngyou hěn xǐhuan hē nǎichá",
        targetTranslation = "Pacar saya sangat suka minum teh susu.",
        sentenceWithBlank = "Arti dari 「女朋友」 adalah ________.",
        options = listOf("akhiran jamak", "teman", "pacar perempuan", "teman sekelas"),
        correctAnswer = "pacar perempuan",
        audioToSpeak = "我女朋友很喜欢喝奶茶。"
    ),
    Exercise(
        id = "u2_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pacar saya sangat suka minum teh susu.",
        targetHanzi = "我 女朋友 很 喜欢 喝 奶茶",
        targetPinyin = "Wǒ nǚpéngyou hěn xǐhuan hē nǎichá",
        wordChips = listOf("喝:hē", "女朋友:nǚpéngyou", "喜欢:xǐhuan", "很:hěn", "我:Wǒ", "奶茶:nǎichá"),
        correctAnswer = "我,女朋友,很,喜欢,喝,奶茶",
        illustrationRes = 0,
        audioToSpeak = "我女朋友很喜欢喝奶茶。"
    ),
    Exercise(
        id = "u2_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Siang ini saya makan siang bersama rekan kerja.",
        targetHanzi = "中午 我和 同事 一起 吃 午饭",
        targetPinyin = "Zhōngwǔ wǒhé tóngshì yìqǐ chī wǔfàn",
        wordChips = listOf("我和:wǒhé", "一起:yìqǐ", "中午:Zhōngwǔ", "同事:tóngshì", "午饭:wǔfàn", "吃:chī"),
        correctAnswer = "中午,我和,同事,一起,吃,午饭",
        audioToSpeak = "中午我和同事一起吃午饭。"
    )
)
