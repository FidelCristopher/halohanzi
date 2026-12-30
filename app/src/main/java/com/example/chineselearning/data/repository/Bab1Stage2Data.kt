package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 1 - Stage 2: Pelajar & Guru
 * Kosakata: 学生 (xuéshēng), 老师 (lǎoshī)
 */

val bab1Stage2Part1Exercises = listOf(
    Exercise(
        id = "u1_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我是大学学生",
        targetPinyin = "Wǒ shì dàxué xuéshēng",
        targetTranslation = "Saya adalah mahasiswa.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大学:dàxué", "学生:xuéshēng", "是:shì", "我:Wǒ"),
        correctAnswer = "我,是,大学,学生",
        audioToSpeak = "我是大学学生。"
    ),
    Exercise(
        id = "u1_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "王老师早上好",
        targetPinyin = "Wáng lǎoshī zǎoshang hǎo",
        targetTranslation = "Selamat pagi, Guru Wang.",
        dialogueSpeakerText = "你好！很高兴见到你！",
        dialogueSpeakerPinyin = "Nǐ hǎo! Hěn gāoxìng jiàndào nǐ!",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师:lǎoshī", "王:Wáng", "好:hǎo", "早上:zǎoshang"),
        correctAnswer = "王,老师,早上,好",
        audioToSpeak = "王老师早上好。"
    ),
    Exercise(
        id = "u1_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我是大学学生",
        targetPinyin = "Wǒ shì dàxué xuéshēng",
        targetTranslation = "Saya adalah mahasiswa.",
        sentenceWithBlank = "____ 是 大学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "学生:xuéshēng", "大学:dàxué", "是:shì"),
        correctAnswer = "我,学生",
        audioToSpeak = "我是大学学生。"
    ),
    Exercise(
        id = "u1_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "王老师早上好",
        targetPinyin = "Wáng lǎoshī zǎoshang hǎo",
        targetTranslation = "Selamat pagi, Guru Wang.",
        sentenceWithBlank = "____ 老师 早上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("王:Wáng", "好:hǎo", "老师:lǎoshī", "早上:zǎoshang"),
        correctAnswer = "王,好",
        audioToSpeak = "王老师早上好。"
    ),
    Exercise(
        id = "u1_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学生",
        targetPinyin = "xuéshēng",
        targetTranslation = "pelajar / siswa",
        correctAnswer = "pelajar / siswa",
        audioToSpeak = "学生",
        pictureOptions = listOf(
            PictureOption("u1_s2_p1_p1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u1_s2_p1_p1_1", "pelajar / siswa", "", R.drawable.art_person_murid, true),
            PictureOption("u1_s2_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u1_s2_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u1_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老师",
        targetPinyin = "lǎoshī",
        targetTranslation = "guru",
        correctAnswer = "guru",
        audioToSpeak = "老师",
        pictureOptions = listOf(
            PictureOption("u1_s2_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u1_s2_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u1_s2_p1_p2_1", "guru", "", R.drawable.art_person_guru, true),
            PictureOption("u1_s2_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u1_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u1_s2_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u1_s2_p1_q3_pc1_opt2", "halo", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u1_s2_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u1_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s2_p1_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u1_s2_p1_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u1_s2_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u1_s2_p1_q3_pc2_opt3", "Indonesia", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u1_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s2_p1_q3_1", "学生", "xuéshēng", "pelajar / siswa"),
            MatchPairItem("u1_s2_p1_q3_2", "老师", "lǎoshī", "guru"),
            MatchPairItem("u1_s2_p1_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s2_p1_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelajar / siswa",
        sentenceWithBlank = "学生 (________)",
        targetHanzi = "学生",
        targetPinyin = "xuéshēng",
        correctAnswer = "xuesheng",
        keyboardKeys = listOf("x", "u", "e", "s", "h", "n", "g", "a", "i", "o", "b", "d"),
        audioToSpeak = "学生"
    ),
    Exercise(
        id = "u1_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "guru",
        sentenceWithBlank = "老师 (________)",
        targetHanzi = "老师",
        targetPinyin = "lǎoshī",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "老师"
    ),
    Exercise(
        id = "u1_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 是 大学 学生",
        targetPinyin = "Wǒ shì dàxué xuéshēng",
        targetTranslation = "Saya adalah mahasiswa.",
        options = listOf(
            "Saya adalah mahasiswa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya adalah mahasiswa.",
        audioToSpeak = "我是大学学生。"
    ),
    Exercise(
        id = "u1_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王 老师 早上 好",
        targetPinyin = "Wáng lǎoshī zǎoshang hǎo",
        targetTranslation = "Selamat pagi, Guru Wang.",
        options = listOf(
            "Selamat pagi, Guru Wang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat pagi, Guru Wang.",
        audioToSpeak = "王老师早上好。"
    ),
    Exercise(
        id = "u1_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 是 大学 学生",
        targetPinyin = "Wǒ shì dàxué xuéshēng",
        targetTranslation = "Saya adalah mahasiswa.",
        sentenceWithBlank = "Arti dari 「学生」 adalah ________.",
        options = listOf("guru", "pelajar", "Indonesia", "halo"),
        correctAnswer = "pelajar",
        audioToSpeak = "我是大学学生。"
    ),
    Exercise(
        id = "u1_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya adalah mahasiswa.",
        targetHanzi = "我 是 大学 学生",
        targetPinyin = "Wǒ shì dàxué xuéshēng",
        wordChips = listOf("大学:dàxué", "学生:xuéshēng", "是:shì", "我:Wǒ"),
        correctAnswer = "我,是,大学,学生",
        illustrationRes = 0,
        audioToSpeak = "我是大学学生。"
    ),
    Exercise(
        id = "u1_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selamat pagi, Guru Wang.",
        targetHanzi = "王 老师 早上 好",
        targetPinyin = "Wáng lǎoshī zǎoshang hǎo",
        wordChips = listOf("老师:lǎoshī", "王:Wáng", "好:hǎo", "早上:zǎoshang"),
        correctAnswer = "王,老师,早上,好",
        audioToSpeak = "王老师早上好。"
    )
)

val bab1Stage2Part2Exercises = listOf(
    Exercise(
        id = "u1_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学生",
        targetPinyin = "xuéshēng",
        targetTranslation = "pelajar / siswa",
        correctAnswer = "pelajar / siswa",
        audioToSpeak = "学生",
        pictureOptions = listOf(
            PictureOption("u1_s2_p2_p1_1", "pelajar / siswa", "", R.drawable.art_person_murid, true),
            PictureOption("u1_s2_p2_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u1_s2_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u1_s2_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u1_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老师",
        targetPinyin = "lǎoshī",
        targetTranslation = "guru",
        correctAnswer = "guru",
        audioToSpeak = "老师",
        pictureOptions = listOf(
            PictureOption("u1_s2_p2_p2_1", "guru", "", R.drawable.art_person_guru, true),
            PictureOption("u1_s2_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u1_s2_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u1_s2_p2_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u1_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "你好",
        targetPinyin = "nǐ hǎo",
        targetTranslation = "halo",
        correctAnswer = "halo",
        audioToSpeak = "你好",
        pictureOptions = listOf(
            PictureOption("u1_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u1_s2_p2_q3_pc1_opt4", "halo", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u1_s2_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u1_s2_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u1_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印度尼西亚",
        targetPinyin = "Yìndùníxīyà",
        targetTranslation = "Indonesia",
        correctAnswer = "Indonesia",
        audioToSpeak = "印度尼西亚",
        pictureOptions = listOf(
            PictureOption("u1_s2_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u1_s2_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u1_s2_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u1_s2_p2_q3_pc2_opt1", "Indonesia", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u1_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u1_s2_p2_q3_1", "学生", "xuéshēng", "pelajar / siswa"),
            MatchPairItem("u1_s2_p2_q3_2", "老师", "lǎoshī", "guru"),
            MatchPairItem("u1_s2_p2_q3_3", "你好", "nǐ hǎo", "halo"),
            MatchPairItem("u1_s2_p2_q3_4", "印度尼西亚", "Yìndùníxīyà", "Indonesia")
        )
    ),
    Exercise(
        id = "u1_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelajar / siswa",
        sentenceWithBlank = "学生 (________)",
        targetHanzi = "学生",
        targetPinyin = "xuéshēng",
        correctAnswer = "xuesheng",
        keyboardKeys = listOf("x", "u", "e", "s", "h", "n", "g", "a", "i", "o", "b", "d"),
        audioToSpeak = "学生"
    ),
    Exercise(
        id = "u1_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "guru",
        sentenceWithBlank = "老师 (________)",
        targetHanzi = "老师",
        targetPinyin = "lǎoshī",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "老师"
    ),
    Exercise(
        id = "u1_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 好 我 是 新 学生",
        targetPinyin = "Lǎoshī hǎo wǒ shì xīn xuéshēng",
        targetTranslation = "Halo Guru, saya siswa baru.",
        options = listOf(
            "Halo Guru, saya siswa baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halo Guru, saya siswa baru.",
        audioToSpeak = "老师好我是新学生。"
    ),
    Exercise(
        id = "u1_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王 老师 是我 的 汉语 老师",
        targetPinyin = "Wáng lǎoshī shìwǒ de Hànyǔ lǎoshī",
        targetTranslation = "Guru Wang adalah guru bahasa Mandarin saya.",
        options = listOf(
            "Guru Wang adalah guru bahasa Mandarin saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru Wang adalah guru bahasa Mandarin saya.",
        audioToSpeak = "王老师是我的汉语老师。"
    ),
    Exercise(
        id = "u1_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老师 好 我 是 新 学生",
        targetPinyin = "Lǎoshī hǎo wǒ shì xīn xuéshēng",
        targetTranslation = "Halo Guru, saya siswa baru.",
        sentenceWithBlank = "Arti dari 「学生」 adalah ________.",
        options = listOf("pelajar", "Indonesia", "halo", "guru"),
        correctAnswer = "pelajar",
        audioToSpeak = "老师好我是新学生。"
    ),
    Exercise(
        id = "u1_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Halo Guru, saya siswa baru.",
        targetHanzi = "老师 好 我 是 新 学生",
        targetPinyin = "Lǎoshī hǎo wǒ shì xīn xuéshēng",
        wordChips = listOf("我:wǒ", "学生:xuéshēng", "是:shì", "新:xīn", "好:hǎo", "老师:Lǎoshī"),
        correctAnswer = "老师,好,我,是,新,学生",
        illustrationRes = 0,
        audioToSpeak = "老师好我是新学生。"
    ),
    Exercise(
        id = "u1_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru Wang adalah guru bahasa Mandarin saya.",
        targetHanzi = "王 老师 是我 的 汉语 老师",
        targetPinyin = "Wáng lǎoshī shìwǒ de Hànyǔ lǎoshī",
        wordChips = listOf("王:Wáng", "是我:shìwǒ", "老师:lǎoshī", "老师:lǎoshī", "的:de", "汉语:Hànyǔ"),
        correctAnswer = "王,老师,是我,的,汉语,老师",
        audioToSpeak = "王老师是我的汉语老师。"
    )
)
