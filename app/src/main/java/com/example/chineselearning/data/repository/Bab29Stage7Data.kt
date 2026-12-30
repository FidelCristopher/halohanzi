package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 29 - Stage 7: Jangan, Partikel & Bersama
 * Kosakata: 别 (bié), 啊 (a), 跟 (gēn)
 */

val bab29Stage7Part1Exercises = listOf(
    Exercise(
        id = "u29_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别客气像在自己家",
        targetPinyin = "Bié kèqi xiàng zài zìjǐjiā",
        targetTranslation = "Jangan sungkan, anggap seperti rumah sendiri.",
        dialogueSpeakerText = "今天天气真好啊",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zhēn hǎo a",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "自己家:zìjǐjiā", "客气:kèqi", "像:xiàng", "别:Bié"),
        correctAnswer = "别,客气,像,在,自己家",
        audioToSpeak = "别客气像在自己家。"
    ),
    Exercise(
        id = "u29_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气真好啊",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo a",
        targetTranslation = "Cuaca hari ini benar-benar cerah ya!",
        dialogueSpeakerText = "别客气像在自己家",
        dialogueSpeakerPinyin = "Bié kèqi xiàng zài zìjǐjiā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("天气:tiānqì", "啊:a", "真:zhēn", "今天:Jīntiān", "好:hǎo"),
        correctAnswer = "今天,天气,真,好,啊",
        audioToSpeak = "今天天气真好啊。"
    ),
    Exercise(
        id = "u29_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别客气像在自己家",
        targetPinyin = "Bié kèqi xiàng zài zìjǐjiā",
        targetTranslation = "Jangan sungkan, anggap seperti rumah sendiri.",
        sentenceWithBlank = "____ 客气 像 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "自己家:zìjǐjiā", "在:zài", "客气:kèqi"),
        correctAnswer = "别,自己家",
        audioToSpeak = "别客气像在自己家。"
    ),
    Exercise(
        id = "u29_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气真好啊",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo a",
        targetTranslation = "Cuaca hari ini benar-benar cerah ya!",
        sentenceWithBlank = "____ 天气 真 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "啊:a", "天气:tiānqì", "真:zhēn"),
        correctAnswer = "今天,啊",
        audioToSpeak = "今天天气真好啊。"
    ),
    Exercise(
        id = "u29_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别",
        targetPinyin = "bié",
        targetTranslation = "jangan",
        correctAnswer = "jangan",
        audioToSpeak = "别",
        pictureOptions = listOf(
            PictureOption("u29_s7_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u29_s7_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u29_s7_p1_p1_1", "jangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u29_s7_p1_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u29_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啊",
        targetPinyin = "a",
        targetTranslation = "partikel seruan / ramah",
        correctAnswer = "partikel seruan / ramah",
        audioToSpeak = "啊",
        pictureOptions = listOf(
            PictureOption("u29_s7_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u29_s7_p1_p2_1", "partikel seruan / ramah", "", R.drawable.art_rel_care, true),
            PictureOption("u29_s7_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u29_s7_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u29_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s7_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u29_s7_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u29_s7_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u29_s7_p1_q3_pc1_opt2", "karena", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u29_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s7_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u29_s7_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u29_s7_p1_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u29_s7_p1_q3_pc2_opt1", "maka / jadi", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u29_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s7_p1_q3_1", "别", "bié", "jangan"),
            MatchPairItem("u29_s7_p1_q3_2", "啊", "a", "partikel seruan / ramah"),
            MatchPairItem("u29_s7_p1_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s7_p1_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangan",
        sentenceWithBlank = "别 (________)",
        targetHanzi = "别",
        targetPinyin = "bié",
        correctAnswer = "bie",
        keyboardKeys = listOf("b", "i", "e", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "别"
    ),
    Exercise(
        id = "u29_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel seruan / ramah",
        sentenceWithBlank = "啊 (________)",
        targetHanzi = "啊",
        targetPinyin = "a",
        correctAnswer = "a",
        keyboardKeys = listOf("a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "啊"
    ),
    Exercise(
        id = "u29_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 客气 像 在 自己家",
        targetPinyin = "Bié kèqi xiàng zài zìjǐjiā",
        targetTranslation = "Jangan sungkan, anggap seperti rumah sendiri.",
        options = listOf(
            "Jangan sungkan, anggap seperti rumah sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan sungkan, anggap seperti rumah sendiri.",
        audioToSpeak = "别客气像在自己家。"
    ),
    Exercise(
        id = "u29_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 真 好 啊",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo a",
        targetTranslation = "Cuaca hari ini benar-benar cerah ya!",
        options = listOf(
            "Cuaca hari ini benar-benar cerah ya!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini benar-benar cerah ya!",
        audioToSpeak = "今天天气真好啊。"
    ),
    Exercise(
        id = "u29_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "别 客气 像 在 自己家",
        targetPinyin = "Bié kèqi xiàng zài zìjǐjiā",
        targetTranslation = "Jangan sungkan, anggap seperti rumah sendiri.",
        sentenceWithBlank = "________ sungkan, anggap seperti rumah sendiri.",
        options = listOf("mengapa", "maka", "karena", "jangan"),
        correctAnswer = "jangan",
        audioToSpeak = "别客气像在自己家。"
    ),
    Exercise(
        id = "u29_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan sungkan, anggap seperti rumah sendiri.",
        targetHanzi = "别 客气 像 在 自己家",
        targetPinyin = "Bié kèqi xiàng zài zìjǐjiā",
        wordChips = listOf("在:zài", "自己家:zìjǐjiā", "客气:kèqi", "像:xiàng", "别:Bié"),
        correctAnswer = "别,客气,像,在,自己家",
        illustrationRes = 0,
        audioToSpeak = "别客气像在自己家。"
    ),
    Exercise(
        id = "u29_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cuaca hari ini benar-benar cerah ya!",
        targetHanzi = "今天 天气 真 好 啊",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo a",
        wordChips = listOf("天气:tiānqì", "啊:a", "真:zhēn", "今天:Jīntiān", "好:hǎo"),
        correctAnswer = "今天,天气,真,好,啊",
        audioToSpeak = "今天天气真好啊。"
    )
)

val bab29Stage7Part2Exercises = listOf(
    Exercise(
        id = "u29_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啊",
        targetPinyin = "a",
        targetTranslation = "partikel seruan / ramah",
        correctAnswer = "partikel seruan / ramah",
        audioToSpeak = "啊",
        pictureOptions = listOf(
            PictureOption("u29_s7_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u29_s7_p2_p1_1", "partikel seruan / ramah", "", R.drawable.art_rel_care, true),
            PictureOption("u29_s7_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u29_s7_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u29_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跟",
        targetPinyin = "gēn",
        targetTranslation = "dengan / mengikuti",
        correctAnswer = "dengan / mengikuti",
        audioToSpeak = "跟",
        pictureOptions = listOf(
            PictureOption("u29_s7_p2_p2_1", "dengan / mengikuti", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s7_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u29_s7_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u29_s7_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u29_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s7_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u29_s7_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u29_s7_p2_q3_pc1_opt2", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s7_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u29_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s7_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u29_s7_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u29_s7_p2_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u29_s7_p2_q3_pc2_opt1", "maka / jadi", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u29_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s7_p2_q3_1", "啊", "a", "partikel seruan / ramah"),
            MatchPairItem("u29_s7_p2_q3_2", "跟", "gēn", "dengan / mengikuti"),
            MatchPairItem("u29_s7_p2_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s7_p2_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel seruan / ramah",
        sentenceWithBlank = "啊 (________)",
        targetHanzi = "啊",
        targetPinyin = "a",
        correctAnswer = "a",
        keyboardKeys = listOf("a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "啊"
    ),
    Exercise(
        id = "u29_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan / mengikuti",
        sentenceWithBlank = "跟 (________)",
        targetHanzi = "跟",
        targetPinyin = "gēn",
        correctAnswer = "gen",
        keyboardKeys = listOf("g", "e", "n", "a", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "跟"
    ),
    Exercise(
        id = "u29_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我跟 朋友 一起 去逛 书店了",
        targetPinyin = "Zhōumò wǒgēn péngyou yìqǐ qùguàng shūdiànle",
        targetTranslation = "Akhir pekan saya pergi jalan-jalan ke toko buku bersama teman.",
        options = listOf(
            "Akhir pekan saya pergi jalan-jalan ke toko buku bersama teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya pergi jalan-jalan ke toko buku bersama teman.",
        audioToSpeak = "周末我跟朋友一起去逛书店了。"
    ),
    Exercise(
        id = "u29_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天冷 了别 忘了 多穿点 衣服 啊",
        targetPinyin = "Tiānlěng lebié wàngle duōchuāndiǎn yīfu a",
        targetTranslation = "Cuaca dingin, jangan lupa pakai baju hangat ya!",
        options = listOf(
            "Cuaca dingin, jangan lupa pakai baju hangat ya!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca dingin, jangan lupa pakai baju hangat ya!",
        audioToSpeak = "天冷了别忘了多穿点衣服啊。"
    ),
    Exercise(
        id = "u29_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我跟 朋友 一起 去逛 书店了",
        targetPinyin = "Zhōumò wǒgēn péngyou yìqǐ qùguàng shūdiànle",
        targetTranslation = "Akhir pekan saya pergi jalan-jalan ke toko buku bersama teman.",
        sentenceWithBlank = "Arti dari 「啊」 adalah ________.",
        options = listOf("partikel seruan", "karena", "mengapa", "maka"),
        correctAnswer = "partikel seruan",
        audioToSpeak = "周末我跟朋友一起去逛书店了。"
    ),
    Exercise(
        id = "u29_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya pergi jalan-jalan ke toko buku bersama teman.",
        targetHanzi = "周末 我跟 朋友 一起 去逛 书店了",
        targetPinyin = "Zhōumò wǒgēn péngyou yìqǐ qùguàng shūdiànle",
        wordChips = listOf("周末:Zhōumò", "一起:yìqǐ", "去逛:qùguàng", "我跟:wǒgēn", "书店了:shūdiànle", "朋友:péngyou"),
        correctAnswer = "周末,我跟,朋友,一起,去逛,书店了",
        illustrationRes = 0,
        audioToSpeak = "周末我跟朋友一起去逛书店了。"
    ),
    Exercise(
        id = "u29_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cuaca dingin, jangan lupa pakai baju hangat ya!",
        targetHanzi = "天冷 了别 忘了 多穿点 衣服 啊",
        targetPinyin = "Tiānlěng lebié wàngle duōchuāndiǎn yīfu a",
        wordChips = listOf("衣服:yīfu", "忘了:wàngle", "天冷:Tiānlěng", "啊:a", "多穿点:duōchuāndiǎn", "了别:lebié"),
        correctAnswer = "天冷,了别,忘了,多穿点,衣服,啊",
        audioToSpeak = "天冷了别忘了多穿点衣服啊。"
    )
)
