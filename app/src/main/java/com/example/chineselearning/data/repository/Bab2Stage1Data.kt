package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 1: Teman Sekelas & Sahabat
 * Kosakata: 同学 (tóngxué), 朋友 (péngyou)
 */

val bab2Stage1Part1Exercises = listOf(
    Exercise(
        id = "u2_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是我同学",
        targetPinyin = "Tā shì wǒ tóngxué",
        targetTranslation = "Dia adalah teman sekelas saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "同学:tóngxué", "我:wǒ", "是:shì"),
        correctAnswer = "他,是,我,同学",
        audioToSpeak = "他是我同学。"
    ),
    Exercise(
        id = "u2_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们是好朋友",
        targetPinyin = "Wǒmen shì hǎo péngyou",
        targetTranslation = "Kami adalah sahabat baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好:hǎo", "是:shì", "我们:Wǒmen", "朋友:péngyou"),
        correctAnswer = "我们,是,好,朋友",
        audioToSpeak = "我们是好朋友。"
    ),
    Exercise(
        id = "u2_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是我同学",
        targetPinyin = "Tā shì wǒ tóngxué",
        targetTranslation = "Dia adalah teman sekelas saya.",
        sentenceWithBlank = "____ 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "同学:tóngxué", "我:wǒ", "是:shì"),
        correctAnswer = "他,同学",
        audioToSpeak = "他是我同学。"
    ),
    Exercise(
        id = "u2_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们是好朋友",
        targetPinyin = "Wǒmen shì hǎo péngyou",
        targetTranslation = "Kami adalah sahabat baik.",
        sentenceWithBlank = "____ 是 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "朋友:péngyou", "好:hǎo", "是:shì"),
        correctAnswer = "我们,朋友",
        audioToSpeak = "我们是好朋友。"
    ),
    Exercise(
        id = "u2_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s1_p1_p1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u2_s1_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u2_s1_p1_p1_1", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s1_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u2_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s1_p1_p2_1", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s1_p1_p2_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u2_s1_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u2_s1_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u2_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "们",
        targetPinyin = "men",
        targetTranslation = "akhiran jamak",
        correctAnswer = "akhiran jamak",
        audioToSpeak = "们",
        pictureOptions = listOf(
            PictureOption("u2_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u2_s1_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u2_s1_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u2_s1_p1_q3_pc1_opt2", "akhiran jamak", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u2_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        targetTranslation = "pacar laki-laki",
        correctAnswer = "pacar laki-laki",
        audioToSpeak = "男朋友",
        pictureOptions = listOf(
            PictureOption("u2_s1_p1_q3_pc2_opt3", "pacar laki-laki", "", R.drawable.art_rel_couple, true),
            PictureOption("u2_s1_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u2_s1_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u2_s1_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u2_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s1_p1_q3_1", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s1_p1_q3_2", "朋友", "péngyou", "teman"),
            MatchPairItem("u2_s1_p1_q3_3", "们", "men", "akhiran jamak"),
            MatchPairItem("u2_s1_p1_q3_4", "男朋友", "nánpéngyou", "pacar laki-laki")
        )
    ),
    Exercise(
        id = "u2_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teman sekelas",
        sentenceWithBlank = "同学 (________)",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        correctAnswer = "tongxue",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "u", "e", "a", "i", "b", "d", "h"),
        audioToSpeak = "同学"
    ),
    Exercise(
        id = "u2_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teman",
        sentenceWithBlank = "朋友 (________)",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        correctAnswer = "pengyou",
        keyboardKeys = listOf("p", "e", "n", "g", "y", "o", "u", "a", "i", "b", "d", "h"),
        audioToSpeak = "朋友"
    ),
    Exercise(
        id = "u2_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 我 同学",
        targetPinyin = "Tā shì wǒ tóngxué",
        targetTranslation = "Dia adalah teman sekelas saya.",
        options = listOf(
            "Dia adalah teman sekelas saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah teman sekelas saya.",
        audioToSpeak = "他是我同学。"
    ),
    Exercise(
        id = "u2_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 是 好 朋友",
        targetPinyin = "Wǒmen shì hǎo péngyou",
        targetTranslation = "Kami adalah sahabat baik.",
        options = listOf(
            "Kami adalah sahabat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami adalah sahabat baik.",
        audioToSpeak = "我们是好朋友。"
    ),
    Exercise(
        id = "u2_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 是 我 同学",
        targetPinyin = "Tā shì wǒ tóngxué",
        targetTranslation = "Dia adalah teman sekelas saya.",
        sentenceWithBlank = "Dia adalah ________ saya.",
        options = listOf("teman", "teman sekelas", "akhiran jamak", "pacar laki-laki"),
        correctAnswer = "teman sekelas",
        audioToSpeak = "他是我同学。"
    ),
    Exercise(
        id = "u2_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah teman sekelas saya.",
        targetHanzi = "他 是 我 同学",
        targetPinyin = "Tā shì wǒ tóngxué",
        wordChips = listOf("他:Tā", "同学:tóngxué", "我:wǒ", "是:shì"),
        correctAnswer = "他,是,我,同学",
        illustrationRes = 0,
        audioToSpeak = "他是我同学。"
    ),
    Exercise(
        id = "u2_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami adalah sahabat baik.",
        targetHanzi = "我们 是 好 朋友",
        targetPinyin = "Wǒmen shì hǎo péngyou",
        wordChips = listOf("好:hǎo", "是:shì", "我们:Wǒmen", "朋友:péngyou"),
        correctAnswer = "我们,是,好,朋友",
        audioToSpeak = "我们是好朋友。"
    )
)

val bab2Stage1Part2Exercises = listOf(
    Exercise(
        id = "u2_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s1_p2_p1_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u2_s1_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u2_s1_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u2_s1_p2_p1_1", "teman sekelas", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u2_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s1_p2_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u2_s1_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u2_s1_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u2_s1_p2_p2_1", "teman", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u2_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "们",
        targetPinyin = "men",
        targetTranslation = "akhiran jamak",
        correctAnswer = "akhiran jamak",
        audioToSpeak = "们",
        pictureOptions = listOf(
            PictureOption("u2_s1_p2_q3_pc1_opt2", "akhiran jamak", "", R.drawable.art_time_clock, true),
            PictureOption("u2_s1_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u2_s1_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u2_s1_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u2_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        targetTranslation = "pacar laki-laki",
        correctAnswer = "pacar laki-laki",
        audioToSpeak = "男朋友",
        pictureOptions = listOf(
            PictureOption("u2_s1_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u2_s1_p2_q3_pc2_opt2", "pacar laki-laki", "", R.drawable.art_rel_couple, true),
            PictureOption("u2_s1_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u2_s1_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u2_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s1_p2_q3_1", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s1_p2_q3_2", "朋友", "péngyou", "teman"),
            MatchPairItem("u2_s1_p2_q3_3", "们", "men", "akhiran jamak"),
            MatchPairItem("u2_s1_p2_q3_4", "男朋友", "nánpéngyou", "pacar laki-laki")
        )
    ),
    Exercise(
        id = "u2_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teman sekelas",
        sentenceWithBlank = "同学 (________)",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        correctAnswer = "tongxue",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "u", "e", "a", "i", "b", "d", "h"),
        audioToSpeak = "同学"
    ),
    Exercise(
        id = "u2_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teman",
        sentenceWithBlank = "朋友 (________)",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        correctAnswer = "pengyou",
        keyboardKeys = listOf("p", "e", "n", "g", "y", "o", "u", "a", "i", "b", "d", "h"),
        audioToSpeak = "朋友"
    ),
    Exercise(
        id = "u2_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 是 我 的 大学 同学",
        targetPinyin = "Zhèwèi shì wǒ de dàxué tóngxué",
        targetTranslation = "Ini adalah teman sekampus saya.",
        options = listOf(
            "Ini adalah teman sekampus saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini adalah teman sekampus saya.",
        audioToSpeak = "这位是我的大学同学。"
    ),
    Exercise(
        id = "u2_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他既是 我 同学 也是 好 朋友",
        targetPinyin = "Tājìshì wǒ tóngxué yěshì hǎo péngyou",
        targetTranslation = "Dia teman sekelas sekaligus sahabat baik saya.",
        options = listOf(
            "Dia teman sekelas sekaligus sahabat baik saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia teman sekelas sekaligus sahabat baik saya.",
        audioToSpeak = "他既是我同学也是好朋友。"
    ),
    Exercise(
        id = "u2_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位 是 我 的 大学 同学",
        targetPinyin = "Zhèwèi shì wǒ de dàxué tóngxué",
        targetTranslation = "Ini adalah teman sekampus saya.",
        sentenceWithBlank = "Arti dari 「同学」 adalah ________.",
        options = listOf("akhiran jamak", "teman", "pacar laki-laki", "teman sekelas"),
        correctAnswer = "teman sekelas",
        audioToSpeak = "这位是我的大学同学。"
    ),
    Exercise(
        id = "u2_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah teman sekampus saya.",
        targetHanzi = "这位 是 我 的 大学 同学",
        targetPinyin = "Zhèwèi shì wǒ de dàxué tóngxué",
        wordChips = listOf("的:de", "大学:dàxué", "这位:Zhèwèi", "同学:tóngxué", "是:shì", "我:wǒ"),
        correctAnswer = "这位,是,我,的,大学,同学",
        illustrationRes = 0,
        audioToSpeak = "这位是我的大学同学。"
    ),
    Exercise(
        id = "u2_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia teman sekelas sekaligus sahabat baik saya.",
        targetHanzi = "他既是 我 同学 也是 好 朋友",
        targetPinyin = "Tājìshì wǒ tóngxué yěshì hǎo péngyou",
        wordChips = listOf("也是:yěshì", "我:wǒ", "同学:tóngxué", "他既是:Tājìshì", "好:hǎo", "朋友:péngyou"),
        correctAnswer = "他既是,我,同学,也是,好,朋友",
        audioToSpeak = "他既是我同学也是好朋友。"
    )
)
