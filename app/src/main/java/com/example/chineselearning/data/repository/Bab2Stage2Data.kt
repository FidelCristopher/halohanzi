package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 2: Jamak & Pasangan
 * Kosakata: 们 (men), 男朋友 (nánpéngyou)
 */

val bab2Stage2Part1Exercises = listOf(
    Exercise(
        id = "u2_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "同学们早上好",
        targetPinyin = "Tóngxué men zǎoshang hǎo",
        targetTranslation = "Selamat pagi teman-teman sekelas.",
        dialogueSpeakerText = "早上好！今天过得怎么样？",
        dialogueSpeakerPinyin = "Zǎoshang hǎo! Jīntiān guò de zěnmeyàng?",
        dialogueBlankIsFirst = true,
        wordChips = listOf("们:men", "同学:Tóngxué", "早上:zǎoshang", "好:hǎo"),
        correctAnswer = "同学,们,早上,好",
        audioToSpeak = "同学们早上好。"
    ),
    Exercise(
        id = "u2_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是她男朋友",
        targetPinyin = "Tā shì tā nánpéngyou",
        targetTranslation = "Dia adalah pacar laki-lakinya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "男朋友:nánpéngyou", "是:shì", "她:tā"),
        correctAnswer = "他,是,她,男朋友",
        audioToSpeak = "他是她男朋友。"
    ),
    Exercise(
        id = "u2_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "同学们早上好",
        targetPinyin = "Tóngxué men zǎoshang hǎo",
        targetTranslation = "Selamat pagi teman-teman sekelas.",
        sentenceWithBlank = "____ 们 早上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("同学:Tóngxué", "好:hǎo", "们:men", "早上:zǎoshang"),
        correctAnswer = "同学,好",
        audioToSpeak = "同学们早上好。"
    ),
    Exercise(
        id = "u2_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是她男朋友",
        targetPinyin = "Tā shì tā nánpéngyou",
        targetTranslation = "Dia adalah pacar laki-lakinya.",
        sentenceWithBlank = "____ 是 她 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "男朋友:nánpéngyou", "是:shì", "她:tā"),
        correctAnswer = "他,男朋友",
        audioToSpeak = "他是她男朋友。"
    ),
    Exercise(
        id = "u2_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "们",
        targetPinyin = "men",
        targetTranslation = "akhiran jamak",
        correctAnswer = "akhiran jamak",
        audioToSpeak = "们",
        pictureOptions = listOf(
            PictureOption("u2_s2_p1_p1_1", "akhiran jamak", "", R.drawable.art_time_clock, true),
            PictureOption("u2_s2_p1_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u2_s2_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u2_s2_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u2_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        targetTranslation = "pacar laki-laki",
        correctAnswer = "pacar laki-laki",
        audioToSpeak = "男朋友",
        pictureOptions = listOf(
            PictureOption("u2_s2_p1_p2_1", "pacar laki-laki", "", R.drawable.art_rel_couple, true),
            PictureOption("u2_s2_p1_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u2_s2_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u2_s2_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u2_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u2_s2_p1_q3_pc1_opt1", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s2_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u2_s2_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u2_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s2_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u2_s2_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u2_s2_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u2_s2_p1_q3_pc2_opt1", "teman", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u2_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s2_p1_q3_1", "们", "men", "akhiran jamak"),
            MatchPairItem("u2_s2_p1_q3_2", "男朋友", "nánpéngyou", "pacar laki-laki"),
            MatchPairItem("u2_s2_p1_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s2_p1_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran jamak",
        sentenceWithBlank = "们 (________)",
        targetHanzi = "们",
        targetPinyin = "men",
        correctAnswer = "men",
        keyboardKeys = listOf("m", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "们"
    ),
    Exercise(
        id = "u2_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pacar laki-laki",
        sentenceWithBlank = "男朋友 (________)",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        correctAnswer = "nanpengyou",
        keyboardKeys = listOf("n", "a", "p", "e", "g", "y", "o", "u", "i", "b", "d", "h"),
        audioToSpeak = "男朋友"
    ),
    Exercise(
        id = "u2_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "同学 们 早上 好",
        targetPinyin = "Tóngxué men zǎoshang hǎo",
        targetTranslation = "Selamat pagi teman-teman sekelas.",
        options = listOf(
            "Selamat pagi teman-teman sekelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat pagi teman-teman sekelas.",
        audioToSpeak = "同学们早上好。"
    ),
    Exercise(
        id = "u2_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 她 男朋友",
        targetPinyin = "Tā shì tā nánpéngyou",
        targetTranslation = "Dia adalah pacar laki-lakinya.",
        options = listOf(
            "Dia adalah pacar laki-lakinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah pacar laki-lakinya.",
        audioToSpeak = "他是她男朋友。"
    ),
    Exercise(
        id = "u2_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "同学 们 早上 好",
        targetPinyin = "Tóngxué men zǎoshang hǎo",
        targetTranslation = "Selamat pagi teman-teman sekelas.",
        sentenceWithBlank = "Arti dari 「们」 adalah ________.",
        options = listOf("teman", "akhiran jamak", "teman sekelas", "pacar laki-laki"),
        correctAnswer = "akhiran jamak",
        audioToSpeak = "同学们早上好。"
    ),
    Exercise(
        id = "u2_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat pagi teman-teman sekelas.",
        targetHanzi = "同学 们 早上 好",
        targetPinyin = "Tóngxué men zǎoshang hǎo",
        wordChips = listOf("们:men", "同学:Tóngxué", "早上:zǎoshang", "好:hǎo"),
        correctAnswer = "同学,们,早上,好",
        illustrationRes = 0,
        audioToSpeak = "同学们早上好。"
    ),
    Exercise(
        id = "u2_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia adalah pacar laki-lakinya.",
        targetHanzi = "他 是 她 男朋友",
        targetPinyin = "Tā shì tā nánpéngyou",
        wordChips = listOf("他:Tā", "男朋友:nánpéngyou", "是:shì", "她:tā"),
        correctAnswer = "他,是,她,男朋友",
        audioToSpeak = "他是她男朋友。"
    )
)

val bab2Stage2Part2Exercises = listOf(
    Exercise(
        id = "u2_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "们",
        targetPinyin = "men",
        targetTranslation = "akhiran jamak",
        correctAnswer = "akhiran jamak",
        audioToSpeak = "们",
        pictureOptions = listOf(
            PictureOption("u2_s2_p2_p1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u2_s2_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u2_s2_p2_p1_1", "akhiran jamak", "", R.drawable.art_time_clock, true),
            PictureOption("u2_s2_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u2_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        targetTranslation = "pacar laki-laki",
        correctAnswer = "pacar laki-laki",
        audioToSpeak = "男朋友",
        pictureOptions = listOf(
            PictureOption("u2_s2_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u2_s2_p2_p2_1", "pacar laki-laki", "", R.drawable.art_rel_couple, true),
            PictureOption("u2_s2_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u2_s2_p2_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u2_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s2_p2_q3_pc1_opt1", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u2_s2_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u2_s2_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u2_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s2_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u2_s2_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u2_s2_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u2_s2_p2_q3_pc2_opt4", "teman", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u2_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s2_p2_q3_1", "们", "men", "akhiran jamak"),
            MatchPairItem("u2_s2_p2_q3_2", "男朋友", "nánpéngyou", "pacar laki-laki"),
            MatchPairItem("u2_s2_p2_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s2_p2_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran jamak",
        sentenceWithBlank = "们 (________)",
        targetHanzi = "们",
        targetPinyin = "men",
        correctAnswer = "men",
        keyboardKeys = listOf("m", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "们"
    ),
    Exercise(
        id = "u2_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pacar laki-laki",
        sentenceWithBlank = "男朋友 (________)",
        targetHanzi = "男朋友",
        targetPinyin = "nánpéngyou",
        correctAnswer = "nanpengyou",
        keyboardKeys = listOf("n", "a", "p", "e", "g", "y", "o", "u", "i", "b", "d", "h"),
        audioToSpeak = "男朋友"
    ),
    Exercise(
        id = "u2_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 们 周末 一起 吃饭 吧",
        targetPinyin = "Péngyou men zhōumò yìqǐ chīfàn ba",
        targetTranslation = "Teman-teman, yuk makan bersama akhir pekan ini.",
        options = listOf(
            "Teman-teman, yuk makan bersama akhir pekan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman-teman, yuk makan bersama akhir pekan ini.",
        audioToSpeak = "朋友们周末一起吃饭吧。"
    ),
    Exercise(
        id = "u2_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 男朋友 是 一名 大学 老师",
        targetPinyin = "Tā nánpéngyou shì yìmíng dàxué lǎoshī",
        targetTranslation = "Pacarnya adalah seorang dosen universitas.",
        options = listOf(
            "Pacarnya adalah seorang dosen universitas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pacarnya adalah seorang dosen universitas.",
        audioToSpeak = "她男朋友是一名大学老师。"
    ),
    Exercise(
        id = "u2_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "朋友 们 周末 一起 吃饭 吧",
        targetPinyin = "Péngyou men zhōumò yìqǐ chīfàn ba",
        targetTranslation = "Teman-teman, yuk makan bersama akhir pekan ini.",
        sentenceWithBlank = "Arti dari 「们」 adalah ________.",
        options = listOf("akhiran jamak", "pacar laki-laki", "teman sekelas", "teman"),
        correctAnswer = "akhiran jamak",
        audioToSpeak = "朋友们周末一起吃饭吧。"
    ),
    Exercise(
        id = "u2_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman-teman, yuk makan bersama akhir pekan ini.",
        targetHanzi = "朋友 们 周末 一起 吃饭 吧",
        targetPinyin = "Péngyou men zhōumò yìqǐ chīfàn ba",
        wordChips = listOf("朋友:Péngyou", "们:men", "吧:ba", "周末:zhōumò", "吃饭:chīfàn", "一起:yìqǐ"),
        correctAnswer = "朋友,们,周末,一起,吃饭,吧",
        illustrationRes = 0,
        audioToSpeak = "朋友们周末一起吃饭吧。"
    ),
    Exercise(
        id = "u2_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pacarnya adalah seorang dosen universitas.",
        targetHanzi = "她 男朋友 是 一名 大学 老师",
        targetPinyin = "Tā nánpéngyou shì yìmíng dàxué lǎoshī",
        wordChips = listOf("大学:dàxué", "她:Tā", "老师:lǎoshī", "男朋友:nánpéngyou", "一名:yìmíng", "是:shì"),
        correctAnswer = "她,男朋友,是,一名,大学,老师",
        audioToSpeak = "她男朋友是一名大学老师。"
    )
)
