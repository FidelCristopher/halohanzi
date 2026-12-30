package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 7: Mengenal & Senang
 * Kosakata: 认识 (rènshi), 高兴 (gāoxìng)
 */

val bab15Stage7Part1Exercises = listOf(
    Exercise(
        id = "u15_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "很高兴认识你",
        targetPinyin = "Hěn gāoxìng rènshi nǐ",
        targetTranslation = "Senang sekali berkenalan denganmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "很:Hěn", "高兴:gāoxìng", "认识:rènshi"),
        correctAnswer = "很,高兴,认识,你",
        audioToSpeak = "很高兴认识你。"
    ),
    Exercise(
        id = "u15_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天我非常高兴",
        targetPinyin = "Jīntiān wǒ fēicháng gāoxìng",
        targetTranslation = "Hari ini saya sangat senang.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "非常:fēicháng", "高兴:gāoxìng", "今天:Jīntiān"),
        correctAnswer = "今天,我,非常,高兴",
        audioToSpeak = "今天我非常高兴。"
    ),
    Exercise(
        id = "u15_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "很高兴认识你",
        targetPinyin = "Hěn gāoxìng rènshi nǐ",
        targetTranslation = "Senang sekali berkenalan denganmu.",
        sentenceWithBlank = "____ 高兴 认识 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("很:Hěn", "你:nǐ", "高兴:gāoxìng", "认识:rènshi"),
        correctAnswer = "很,你",
        audioToSpeak = "很高兴认识你。"
    ),
    Exercise(
        id = "u15_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天我非常高兴",
        targetPinyin = "Jīntiān wǒ fēicháng gāoxìng",
        targetTranslation = "Hari ini saya sangat senang.",
        sentenceWithBlank = "____ 我 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "高兴:gāoxìng", "我:wǒ", "非常:fēicháng"),
        correctAnswer = "今天,高兴",
        audioToSpeak = "今天我非常高兴。"
    ),
    Exercise(
        id = "u15_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认识",
        targetPinyin = "rènshi",
        targetTranslation = "mengenal",
        correctAnswer = "mengenal",
        audioToSpeak = "认识",
        pictureOptions = listOf(
            PictureOption("u15_s7_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u15_s7_p1_p1_1", "mengenal", "", R.drawable.art_two_friends, true),
            PictureOption("u15_s7_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u15_s7_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u15_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高兴",
        targetPinyin = "gāoxìng",
        targetTranslation = "senang / gembira",
        correctAnswer = "senang / gembira",
        audioToSpeak = "高兴",
        pictureOptions = listOf(
            PictureOption("u15_s7_p1_p2_1", "senang / gembira", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u15_s7_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u15_s7_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u15_s7_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u15_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s7_p1_q3_pc1_opt1", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s7_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u15_s7_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u15_s7_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u15_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s7_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u15_s7_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u15_s7_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u15_s7_p1_q3_pc2_opt2", "ponsel / HP", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u15_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s7_p1_q3_1", "认识", "rènshi", "mengenal"),
            MatchPairItem("u15_s7_p1_q3_2", "高兴", "gāoxìng", "senang / gembira"),
            MatchPairItem("u15_s7_p1_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s7_p1_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenal",
        sentenceWithBlank = "认识 (________)",
        targetHanzi = "认识",
        targetPinyin = "rènshi",
        correctAnswer = "renshi",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "认识"
    ),
    Exercise(
        id = "u15_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senang / gembira",
        sentenceWithBlank = "高兴 (________)",
        targetHanzi = "高兴",
        targetPinyin = "gāoxìng",
        correctAnswer = "gaoxing",
        keyboardKeys = listOf("g", "a", "o", "x", "i", "n", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "高兴"
    ),
    Exercise(
        id = "u15_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很 高兴 认识 你",
        targetPinyin = "Hěn gāoxìng rènshi nǐ",
        targetTranslation = "Senang sekali berkenalan denganmu.",
        options = listOf(
            "Senang sekali berkenalan denganmu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Senang sekali berkenalan denganmu.",
        audioToSpeak = "很高兴认识你。"
    ),
    Exercise(
        id = "u15_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 我 非常 高兴",
        targetPinyin = "Jīntiān wǒ fēicháng gāoxìng",
        targetTranslation = "Hari ini saya sangat senang.",
        options = listOf(
            "Hari ini saya sangat senang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini saya sangat senang.",
        audioToSpeak = "今天我非常高兴。"
    ),
    Exercise(
        id = "u15_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "很 高兴 认识 你",
        targetPinyin = "Hěn gāoxìng rènshi nǐ",
        targetTranslation = "Senang sekali berkenalan denganmu.",
        sentenceWithBlank = "Arti dari 「认识」 adalah ________.",
        options = listOf("telepon", "mengenal", "ponsel", "halo (saat menelepon)"),
        correctAnswer = "mengenal",
        audioToSpeak = "很高兴认识你。"
    ),
    Exercise(
        id = "u15_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Senang sekali berkenalan denganmu.",
        targetHanzi = "很 高兴 认识 你",
        targetPinyin = "Hěn gāoxìng rènshi nǐ",
        wordChips = listOf("你:nǐ", "很:Hěn", "高兴:gāoxìng", "认识:rènshi"),
        correctAnswer = "很,高兴,认识,你",
        illustrationRes = 0,
        audioToSpeak = "很高兴认识你。"
    ),
    Exercise(
        id = "u15_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini saya sangat senang.",
        targetHanzi = "今天 我 非常 高兴",
        targetPinyin = "Jīntiān wǒ fēicháng gāoxìng",
        wordChips = listOf("我:wǒ", "非常:fēicháng", "高兴:gāoxìng", "今天:Jīntiān"),
        correctAnswer = "今天,我,非常,高兴",
        audioToSpeak = "今天我非常高兴。"
    )
)

val bab15Stage7Part2Exercises = listOf(
    Exercise(
        id = "u15_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认识",
        targetPinyin = "rènshi",
        targetTranslation = "mengenal",
        correctAnswer = "mengenal",
        audioToSpeak = "认识",
        pictureOptions = listOf(
            PictureOption("u15_s7_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u15_s7_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u15_s7_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u15_s7_p2_p1_1", "mengenal", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u15_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高兴",
        targetPinyin = "gāoxìng",
        targetTranslation = "senang / gembira",
        correctAnswer = "senang / gembira",
        audioToSpeak = "高兴",
        pictureOptions = listOf(
            PictureOption("u15_s7_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u15_s7_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u15_s7_p2_p2_1", "senang / gembira", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u15_s7_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u15_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s7_p2_q3_pc1_opt1", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s7_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u15_s7_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u15_s7_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u15_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s7_p2_q3_pc2_opt4", "ponsel / HP", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s7_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u15_s7_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u15_s7_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u15_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s7_p2_q3_1", "认识", "rènshi", "mengenal"),
            MatchPairItem("u15_s7_p2_q3_2", "高兴", "gāoxìng", "senang / gembira"),
            MatchPairItem("u15_s7_p2_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s7_p2_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenal",
        sentenceWithBlank = "认识 (________)",
        targetHanzi = "认识",
        targetPinyin = "rènshi",
        correctAnswer = "renshi",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "认识"
    ),
    Exercise(
        id = "u15_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senang / gembira",
        sentenceWithBlank = "高兴 (________)",
        targetHanzi = "高兴",
        targetPinyin = "gāoxìng",
        correctAnswer = "gaoxing",
        keyboardKeys = listOf("g", "a", "o", "x", "i", "n", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "高兴"
    ),
    Exercise(
        id = "u15_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我认识 这位 友善 的 中国 朋友",
        targetPinyin = "Wǒrènshi zhèwèi yǒushàn de Zhōngguó péngyou",
        targetTranslation = "Saya mengenal teman Tiongkok yang ramah ini.",
        options = listOf(
            "Saya mengenal teman Tiongkok yang ramah ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya mengenal teman Tiongkok yang ramah ini.",
        audioToSpeak = "我认识这位友善的中国朋友。"
    ),
    Exercise(
        id = "u15_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "收到 朋友 的 礼物 她 高兴极了",
        targetPinyin = "Shōudào péngyou de lǐwù tā gāoxìngjíle",
        targetTranslation = "Menerima hadiah dari teman, ia senang sekali.",
        options = listOf(
            "Menerima hadiah dari teman, ia senang sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menerima hadiah dari teman, ia senang sekali.",
        audioToSpeak = "收到朋友的礼物她高兴极了。"
    ),
    Exercise(
        id = "u15_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我认识 这位 友善 的 中国 朋友",
        targetPinyin = "Wǒrènshi zhèwèi yǒushàn de Zhōngguó péngyou",
        targetTranslation = "Saya mengenal teman Tiongkok yang ramah ini.",
        sentenceWithBlank = "Saya ________ teman Tiongkok yang ramah ini.",
        options = listOf("telepon", "halo (saat menelepon)", "ponsel", "mengenal"),
        correctAnswer = "mengenal",
        audioToSpeak = "我认识这位友善的中国朋友。"
    ),
    Exercise(
        id = "u15_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mengenal teman Tiongkok yang ramah ini.",
        targetHanzi = "我认识 这位 友善 的 中国 朋友",
        targetPinyin = "Wǒrènshi zhèwèi yǒushàn de Zhōngguó péngyou",
        wordChips = listOf("这位:zhèwèi", "我认识:Wǒrènshi", "的:de", "中国:Zhōngguó", "朋友:péngyou", "友善:yǒushàn"),
        correctAnswer = "我认识,这位,友善,的,中国,朋友",
        illustrationRes = 0,
        audioToSpeak = "我认识这位友善的中国朋友。"
    ),
    Exercise(
        id = "u15_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menerima hadiah dari teman, ia senang sekali.",
        targetHanzi = "收到 朋友 的 礼物 她 高兴极了",
        targetPinyin = "Shōudào péngyou de lǐwù tā gāoxìngjíle",
        wordChips = listOf("礼物:lǐwù", "她:tā", "收到:Shōudào", "高兴极了:gāoxìngjíle", "的:de", "朋友:péngyou"),
        correctAnswer = "收到,朋友,的,礼物,她,高兴极了",
        audioToSpeak = "收到朋友的礼物她高兴极了。"
    )
)
