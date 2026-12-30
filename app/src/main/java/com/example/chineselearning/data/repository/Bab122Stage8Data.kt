package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab122Stage8Part1Exercises = listOf(
    Exercise(
        id = "u122_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中国有很多省份。",
        targetPinyin = "Zhōngguó yǒu hěnduō shěngfèn.",
        targetTranslation = "Tiongkok memiliki banyak provinsi.",
        dialogueSpeakerText = "闹钟早上六点响。",
        dialogueSpeakerPinyin = "Nàozhōng zǎoshang liùdiǎn xiǎng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很多:hěnduō", "省份。:shěngfèn.", "中国:Zhōngguó", "有:yǒu"),
        correctAnswer = "中国,有,很多,省份。",
        audioToSpeak = "中国有很多省份。"
    ),
    Exercise(
        id = "u122_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "闹钟早上六点响。",
        targetPinyin = "Nàozhōng zǎoshang liùdiǎn xiǎng.",
        targetTranslation = "Jam alarm berbunyi pukul enam pagi.",
        dialogueSpeakerText = "中国有很多省份。",
        dialogueSpeakerPinyin = "Zhōngguó yǒu hěnduō shěngfèn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早上:zǎoshang", "闹钟:Nàozhōng", "六点:liùdiǎn", "响。:xiǎng."),
        correctAnswer = "闹钟,早上,六点,响。",
        audioToSpeak = "闹钟早上六点响。"
    ),
    Exercise(
        id = "u122_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中国有很多省份。",
        targetPinyin = "Zhōngguó yǒu hěnduō shěngfèn.",
        targetTranslation = "Tiongkok memiliki banyak provinsi.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中国:Zhōngguó", "省份。:shěngfèn.", "很多:hěnduō", "有:yǒu"),
        correctAnswer = "中国,省份。",
        audioToSpeak = "中国有很多省份。"
    ),
    Exercise(
        id = "u122_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "闹钟早上六点响。",
        targetPinyin = "Nàozhōng zǎoshang liùdiǎn xiǎng.",
        targetTranslation = "Jam alarm berbunyi pukul enam pagi.",
        sentenceWithBlank = "____ 早上 六点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("闹钟:Nàozhōng", "响。:xiǎng.", "早上:zǎoshang", "六点:liùdiǎn"),
        correctAnswer = "闹钟,响。",
        audioToSpeak = "闹钟早上六点响。"
    ),
    Exercise(
        id = "u122_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省份",
        targetPinyin = "shěngfèn",
        targetTranslation = "Provinsi",
        correctAnswer = "Provinsi",
        audioToSpeak = "省份",
        pictureOptions = listOf(
            PictureOption("u122_s8_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u122_s8_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u122_s8_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u122_s8_p1_opt1_1", "Provinsi", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u122_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闹钟",
        targetPinyin = "nàozhōng",
        targetTranslation = "Jam alarm",
        correctAnswer = "Jam alarm",
        audioToSpeak = "闹钟",
        pictureOptions = listOf(
            PictureOption("u122_s8_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u122_s8_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u122_s8_p1_opt2_1", "Jam alarm", "", R.drawable.art_time_clock, true),
            PictureOption("u122_s8_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u122_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s8_p1_m3_1", "省份", "shěngfèn", "Provinsi"),
            MatchPairItem("u122_s8_p1_m3_2", "闹钟", "nàozhōng", "Jam alarm")
        )
    ),

    Exercise(
        id = "u122_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Provinsi",
        sentenceWithBlank = "省份 (________)",
        targetHanzi = "省份",
        targetPinyin = "shěngfèn",
        correctAnswer = "shengfen",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "f", "a", "i", "o", "u", "t", "l"),
        audioToSpeak = "省份"
    ),

    Exercise(
        id = "u122_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jam alarm",
        sentenceWithBlank = "闹钟 (________)",
        targetHanzi = "闹钟",
        targetPinyin = "nàozhōng",
        correctAnswer = "naozhong",
        keyboardKeys = listOf("n", "a", "o", "z", "h", "g", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "闹钟"
    ),

    Exercise(
        id = "u122_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 有 很多 省份。",
        targetPinyin = "Zhōngguó yǒu hěnduō shěngfèn.",
        targetTranslation = "Tiongkok memiliki banyak provinsi.",
        correctAnswer = "Tiongkok memiliki banyak provinsi.",
        audioToSpeak = "中国有很多省份。",
        options = listOf(
            "Tiongkok memiliki banyak provinsi.",
            "Biaya wisata kali ini tidak banyak.",
            "Membeli buku ini di internet gratis ongkos kirim.",
            "Dia menghabiskan dua jam untuk memasak makan malam."
        )
    ),

    Exercise(
        id = "u122_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "闹钟 早上 六点 响。",
        targetPinyin = "Nàozhōng zǎoshang liùdiǎn xiǎng.",
        targetTranslation = "Jam alarm berbunyi pukul enam pagi.",
        correctAnswer = "Jam alarm berbunyi pukul enam pagi.",
        illustrationRes = 0,
        audioToSpeak = "闹钟早上六点响。",
        options = listOf(
            "Jam alarm berbunyi pukul enam pagi.",
            "Terima kasih telah memberi saya saran yang begitu berharga.",
            "Foto lama ini sangat bernilai bagi kakek.",
            "Tiongkok memiliki banyak provinsi."
        )
    ),

    Exercise(
        id = "u122_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiongkok memiliki banyak provinsi.",
        targetHanzi = "中国 有 很多 省份。",
        targetPinyin = "Zhōngguó yǒu hěnduō shěngfèn.",
        wordChips = listOf("很多:hěnduō", "省份。:shěngfèn.", "中国:Zhōngguó", "有:yǒu"),
        correctAnswer = "中国,有,很多,省份。",
        illustrationRes = 0,
        audioToSpeak = "中国有很多省份。"
    ),

    Exercise(
        id = "u122_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jam alarm berbunyi pukul enam pagi.",
        targetHanzi = "闹钟 早上 六点 响。",
        targetPinyin = "Nàozhōng zǎoshang liùdiǎn xiǎng.",
        wordChips = listOf("早上:zǎoshang", "闹钟:Nàozhōng", "六点:liùdiǎn", "响。:xiǎng."),
        correctAnswer = "闹钟,早上,六点,响。",
        audioToSpeak = "闹钟早上六点响。"
    )
)

val bab122Stage8Part2Exercises = listOf(
    Exercise(
        id = "u122_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闹钟",
        targetPinyin = "nàozhōng",
        targetTranslation = "Jam alarm",
        correctAnswer = "Jam alarm",
        audioToSpeak = "闹钟",
        pictureOptions = listOf(
            PictureOption("u122_s8_p2_opt1_1", "Jam alarm", "", R.drawable.art_time_clock, true),
            PictureOption("u122_s8_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u122_s8_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u122_s8_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u122_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省份",
        targetPinyin = "shěngfèn",
        targetTranslation = "Provinsi",
        correctAnswer = "Provinsi",
        audioToSpeak = "省份",
        pictureOptions = listOf(
            PictureOption("u122_s8_p2_q2_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u122_s8_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u122_s8_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u122_s8_p2_q2_pc1_opt1", "Provinsi", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u122_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s8_p2_m2_1", "省份", "shěngfèn", "Provinsi"),
            MatchPairItem("u122_s8_p2_m2_2", "闹钟", "nàozhōng", "Jam alarm")
        )
    ),

    Exercise(
        id = "u122_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jam alarm",
        sentenceWithBlank = "闹钟 (________)",
        targetHanzi = "闹钟",
        targetPinyin = "nàozhōng",
        correctAnswer = "naozhong",
        keyboardKeys = listOf("n", "a", "o", "z", "h", "g", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "闹钟"
    ),

    Exercise(
        id = "u122_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 靠 闹钟 按时 起床。",
        targetPinyin = "Wǒ měitiān kào nàozhōng ànshí qǐchuáng.",
        targetTranslation = "Setiap hari saya mengandalkan jam alarm untuk bangun tepat waktu.",
        correctAnswer = "Setiap hari saya mengandalkan jam alarm untuk bangun tepat waktu.",
        audioToSpeak = "我每天靠闹钟按时起床。",
        options = listOf(
            "Setiap hari saya mengandalkan jam alarm untuk bangun tepat waktu.",
            "Membeli buku ini di internet gratis ongkos kirim.",
            "Dia menghabiskan dua jam untuk memasak makan malam.",
            "Berbelanja di sini sangat praktis."
        )
    ),

    Exercise(
        id = "u122_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 去过 中国 的 哪些 省份？",
        targetPinyin = "Nǐ qùguò Zhōngguó de nǎxiē shěngfèn?",
        targetTranslation = "Provinsi Tiongkok mana saja yang pernah kamu kunjungi?",
        correctAnswer = "Provinsi Tiongkok mana saja yang pernah kamu kunjungi?",
        illustrationRes = 0,
        audioToSpeak = "你去过中国的哪些省份？",
        options = listOf(
            "Provinsi Tiongkok mana saja yang pernah kamu kunjungi?",
            "Foto lama ini sangat bernilai bagi kakek.",
            "Tiongkok memiliki banyak provinsi.",
            "Jam alarm berbunyi pukul enam pagi."
        )
    ),

    Exercise(
        id = "u122_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap hari saya mengandalkan jam alarm untuk bangun tepat waktu.",
        targetHanzi = "我 每天 靠 闹钟 按时 起床。",
        targetPinyin = "Wǒ měitiān kào nàozhōng ànshí qǐchuáng.",
        wordChips = listOf("起床。:qǐchuáng.", "靠:kào", "按时:ànshí", "每天:měitiān", "我:Wǒ", "闹钟:nàozhōng"),
        correctAnswer = "我,每天,靠,闹钟,按时,起床。",
        illustrationRes = 0,
        audioToSpeak = "我每天靠闹钟按时起床。"
    ),

    Exercise(
        id = "u122_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Provinsi Tiongkok mana saja yang pernah kamu kunjungi?",
        targetHanzi = "你 去过 中国 的 哪些 省份？",
        targetPinyin = "Nǐ qùguò Zhōngguó de nǎxiē shěngfèn?",
        wordChips = listOf("去过:qùguò", "中国:Zhōngguó", "你:Nǐ", "哪些:nǎxiē", "的:de", "省份？:shěngfèn?"),
        correctAnswer = "你,去过,中国,的,哪些,省份？",
        audioToSpeak = "你去过中国的哪些省份？"
    )
)
