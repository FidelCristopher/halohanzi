package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 28 - Stage 7: Sebentar Lagi & Sedang
 * Kosakata: 快要 (kuàiyào), 正 (zhèng)
 */

val bab28Stage7Part1Exercises = listOf(
    Exercise(
        id = "u28_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天快要到来了",
        targetPinyin = "Chūntiān kuàiyào dào lái le",
        targetTranslation = "Musim semi sebentar lagi tiba.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("快要:kuàiyào", "了:le", "春天:Chūntiān", "到:dào", "来:lái"),
        correctAnswer = "春天,快要,到,来,了",
        audioToSpeak = "春天快要到来了。"
    ),
    Exercise(
        id = "u28_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他正看报纸呢",
        targetPinyin = "Tā zhèng kàn bàozhǐ ne",
        targetTranslation = "Dia sedang membaca koran.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正:zhèng", "呢:ne", "看:kàn", "他:Tā", "报纸:bàozhǐ"),
        correctAnswer = "他,正,看,报纸,呢",
        audioToSpeak = "他正看报纸呢。"
    ),
    Exercise(
        id = "u28_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天快要到来了",
        targetPinyin = "Chūntiān kuàiyào dào lái le",
        targetTranslation = "Musim semi sebentar lagi tiba.",
        sentenceWithBlank = "____ 快要 到 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "了:le", "快要:kuàiyào", "到:dào"),
        correctAnswer = "春天,了",
        audioToSpeak = "春天快要到来了。"
    ),
    Exercise(
        id = "u28_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他正看报纸呢",
        targetPinyin = "Tā zhèng kàn bàozhǐ ne",
        targetTranslation = "Dia sedang membaca koran.",
        sentenceWithBlank = "____ 正 看 报纸 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "呢:ne", "正:zhèng", "看:kàn"),
        correctAnswer = "他,呢",
        audioToSpeak = "他正看报纸呢。"
    ),
    Exercise(
        id = "u28_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快要",
        targetPinyin = "kuàiyào",
        targetTranslation = "sebentar lagi / hampir",
        correctAnswer = "sebentar lagi / hampir",
        audioToSpeak = "快要",
        pictureOptions = listOf(
            PictureOption("u28_s7_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u28_s7_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u28_s7_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u28_s7_p1_p1_1", "sebentar lagi / hampir", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u28_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正",
        targetPinyin = "zhèng",
        targetTranslation = "sedang / tepat",
        correctAnswer = "sedang / tepat",
        audioToSpeak = "正",
        pictureOptions = listOf(
            PictureOption("u28_s7_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u28_s7_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u28_s7_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u28_s7_p1_p2_1", "sedang / tepat", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u28_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s7_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u28_s7_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u28_s7_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u28_s7_p1_q3_pc1_opt3", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u28_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s7_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u28_s7_p1_q3_pc2_opt4", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s7_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u28_s7_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u28_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s7_p1_q3_1", "快要", "kuàiyào", "sebentar lagi / hampir"),
            MatchPairItem("u28_s7_p1_q3_2", "正", "zhèng", "sedang / tepat"),
            MatchPairItem("u28_s7_p1_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s7_p1_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebentar lagi / hampir",
        sentenceWithBlank = "快要 (________)",
        targetHanzi = "快要",
        targetPinyin = "kuàiyào",
        correctAnswer = "kuaiyao",
        keyboardKeys = listOf("k", "u", "a", "i", "y", "o", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "快要"
    ),
    Exercise(
        id = "u28_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang / tepat",
        sentenceWithBlank = "正 (________)",
        targetHanzi = "正",
        targetPinyin = "zhèng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "正"
    ),
    Exercise(
        id = "u28_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 快要 到 来 了",
        targetPinyin = "Chūntiān kuàiyào dào lái le",
        targetTranslation = "Musim semi sebentar lagi tiba.",
        options = listOf(
            "Musim semi sebentar lagi tiba.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi sebentar lagi tiba.",
        audioToSpeak = "春天快要到来了。"
    ),
    Exercise(
        id = "u28_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 正 看 报纸 呢",
        targetPinyin = "Tā zhèng kàn bàozhǐ ne",
        targetTranslation = "Dia sedang membaca koran.",
        options = listOf(
            "Dia sedang membaca koran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia sedang membaca koran.",
        audioToSpeak = "他正看报纸呢。"
    ),
    Exercise(
        id = "u28_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 快要 到 来 了",
        targetPinyin = "Chūntiān kuàiyào dào lái le",
        targetTranslation = "Musim semi sebentar lagi tiba.",
        sentenceWithBlank = "Musim semi ________ tiba.",
        options = listOf("partikel derajat", "paling", "sebentar lagi", "dibandingkan dengan"),
        correctAnswer = "sebentar lagi",
        audioToSpeak = "春天快要到来了。"
    ),
    Exercise(
        id = "u28_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi sebentar lagi tiba.",
        targetHanzi = "春天 快要 到 来 了",
        targetPinyin = "Chūntiān kuàiyào dào lái le",
        wordChips = listOf("快要:kuàiyào", "了:le", "春天:Chūntiān", "到:dào", "来:lái"),
        correctAnswer = "春天,快要,到,来,了",
        illustrationRes = 0,
        audioToSpeak = "春天快要到来了。"
    ),
    Exercise(
        id = "u28_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia sedang membaca koran.",
        targetHanzi = "他 正 看 报纸 呢",
        targetPinyin = "Tā zhèng kàn bàozhǐ ne",
        wordChips = listOf("正:zhèng", "呢:ne", "看:kàn", "他:Tā", "报纸:bàozhǐ"),
        correctAnswer = "他,正,看,报纸,呢",
        audioToSpeak = "他正看报纸呢。"
    )
)

val bab28Stage7Part2Exercises = listOf(
    Exercise(
        id = "u28_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快要",
        targetPinyin = "kuàiyào",
        targetTranslation = "sebentar lagi / hampir",
        correctAnswer = "sebentar lagi / hampir",
        audioToSpeak = "快要",
        pictureOptions = listOf(
            PictureOption("u28_s7_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u28_s7_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u28_s7_p2_p1_1", "sebentar lagi / hampir", "", R.drawable.art_time_clock, true),
            PictureOption("u28_s7_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u28_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正",
        targetPinyin = "zhèng",
        targetTranslation = "sedang / tepat",
        correctAnswer = "sedang / tepat",
        audioToSpeak = "正",
        pictureOptions = listOf(
            PictureOption("u28_s7_p2_p2_1", "sedang / tepat", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u28_s7_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s7_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u28_s7_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u28_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s7_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u28_s7_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u28_s7_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u28_s7_p2_q3_pc1_opt2", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u28_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s7_p2_q3_pc2_opt2", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s7_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u28_s7_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u28_s7_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u28_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s7_p2_q3_1", "快要", "kuàiyào", "sebentar lagi / hampir"),
            MatchPairItem("u28_s7_p2_q3_2", "正", "zhèng", "sedang / tepat"),
            MatchPairItem("u28_s7_p2_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s7_p2_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebentar lagi / hampir",
        sentenceWithBlank = "快要 (________)",
        targetHanzi = "快要",
        targetPinyin = "kuàiyào",
        correctAnswer = "kuaiyao",
        keyboardKeys = listOf("k", "u", "a", "i", "y", "o", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "快要"
    ),
    Exercise(
        id = "u28_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang / tepat",
        sentenceWithBlank = "正 (________)",
        targetHanzi = "正",
        targetPinyin = "zhèng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "正"
    ),
    Exercise(
        id = "u28_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "火车快要 进站 了请 大家 准备 下车",
        targetPinyin = "Huǒchēkuàiyào jìnzhàn leqǐng dàjiā zhǔnbèi xiàchē",
        targetTranslation = "Kereta hampir masuk stasiun, harap bersiap turun.",
        options = listOf(
            "Kereta hampir masuk stasiun, harap bersiap turun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kereta hampir masuk stasiun, harap bersiap turun.",
        audioToSpeak = "火车快要进站了请大家准备下车。"
    ),
    Exercise(
        id = "u28_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我正 想给你 打电话 你就发 消息 了",
        targetPinyin = "Wǒzhèng xiǎnggěinǐ dǎdiànhuà nǐjiùfā xiāoxi le",
        targetTranslation = "Saya baru mau meneleponmu, eh kamu langsung kirim pesan.",
        options = listOf(
            "Saya baru mau meneleponmu, eh kamu langsung kirim pesan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya baru mau meneleponmu, eh kamu langsung kirim pesan.",
        audioToSpeak = "我正想给你打电话你就发消息了。"
    ),
    Exercise(
        id = "u28_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "火车快要 进站 了请 大家 准备 下车",
        targetPinyin = "Huǒchēkuàiyào jìnzhàn leqǐng dàjiā zhǔnbèi xiàchē",
        targetTranslation = "Kereta hampir masuk stasiun, harap bersiap turun.",
        sentenceWithBlank = "Arti dari 「快要」 adalah ________.",
        options = listOf("sebentar lagi", "paling", "dibandingkan dengan", "partikel derajat"),
        correctAnswer = "sebentar lagi",
        audioToSpeak = "火车快要进站了请大家准备下车。"
    ),
    Exercise(
        id = "u28_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta hampir masuk stasiun, harap bersiap turun.",
        targetHanzi = "火车快要 进站 了请 大家 准备 下车",
        targetPinyin = "Huǒchēkuàiyào jìnzhàn leqǐng dàjiā zhǔnbèi xiàchē",
        wordChips = listOf("大家:dàjiā", "火车快要:Huǒchēkuàiyào", "下车:xiàchē", "进站:jìnzhàn", "了请:leqǐng", "准备:zhǔnbèi"),
        correctAnswer = "火车快要,进站,了请,大家,准备,下车",
        illustrationRes = 0,
        audioToSpeak = "火车快要进站了请大家准备下车。"
    ),
    Exercise(
        id = "u28_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya baru mau meneleponmu, eh kamu langsung kirim pesan.",
        targetHanzi = "我正 想给你 打电话 你就发 消息 了",
        targetPinyin = "Wǒzhèng xiǎnggěinǐ dǎdiànhuà nǐjiùfā xiāoxi le",
        wordChips = listOf("消息:xiāoxi", "我正:Wǒzhèng", "了:le", "打电话:dǎdiànhuà", "你就发:nǐjiùfā", "想给你:xiǎnggěinǐ"),
        correctAnswer = "我正,想给你,打电话,你就发,消息,了",
        audioToSpeak = "我正想给你打电话你就发消息了。"
    )
)
