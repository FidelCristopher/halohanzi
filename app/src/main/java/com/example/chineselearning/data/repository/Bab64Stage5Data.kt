package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab64Stage5Part1Exercises = listOf(
    Exercise(
        id = "u64_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他会中国功夫。",
        targetPinyin = "Tā huì Zhōngguó gōngfu.",
        targetTranslation = "Dia bisa kungfu Tiongkok.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("功夫。:gōngfu.", "会:huì", "中国:Zhōngguó", "他:Tā"),
        correctAnswer = "他,会,中国,功夫。",
        audioToSpeak = "他会中国功夫。"
    ),
    Exercise(
        id = "u64_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "真巧，又见你！",
        targetPinyin = "Zhēn qiǎo, yòu jiàn nǐ!",
        targetTranslation = "Kebetulan sekali, bertemu kamu lagi!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("巧，:qiǎo,", "真:Zhēn", "你！:nǐ!", "又:yòu", "见:jiàn"),
        correctAnswer = "真,巧，,又,见,你！",
        audioToSpeak = "真巧，又见你！"
    ),
    Exercise(
        id = "u64_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他会中国功夫。",
        targetPinyin = "Tā huì Zhōngguó gōngfu.",
        targetTranslation = "Dia bisa kungfu Tiongkok.",
        sentenceWithBlank = "____ 会 中国 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "功夫。:gōngfu.", "会:huì", "中国:Zhōngguó"),
        correctAnswer = "他,功夫。",
        audioToSpeak = "他会中国功夫。"
    ),
    Exercise(
        id = "u64_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "真巧，又见你！",
        targetPinyin = "Zhēn qiǎo, yòu jiàn nǐ!",
        targetTranslation = "Kebetulan sekali, bertemu kamu lagi!",
        sentenceWithBlank = "____ 巧， 又 见 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("真:Zhēn", "你！:nǐ!", "巧，:qiǎo,", "又:yòu"),
        correctAnswer = "真,你！",
        audioToSpeak = "真巧，又见你！"
    ),
    Exercise(
        id = "u64_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功夫",
        targetPinyin = "gōngfu",
        targetTranslation = "Kungfu / keterampilan",
        correctAnswer = "Kungfu / keterampilan",
        audioToSpeak = "功夫",
        pictureOptions = listOf(
            PictureOption("u64_s5_p1_opt1_1", "Kungfu / keterampilan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u64_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u64_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u64_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u64_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "师傅",
        targetPinyin = "shīfu",
        targetTranslation = "Master / guru ahli",
        correctAnswer = "Master / guru ahli",
        audioToSpeak = "师傅",
        pictureOptions = listOf(
            PictureOption("u64_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u64_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u64_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u64_s5_p1_opt2_1", "Master / guru ahli", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u64_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巧",
        targetPinyin = "qiǎo",
        targetTranslation = "Terampil / kebetulan",
        correctAnswer = "Terampil / kebetulan",
        audioToSpeak = "巧",
        pictureOptions = listOf(
            PictureOption("u64_s5_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u64_s5_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u64_s5_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u64_s5_p1_q3_pc1_opt1", "Terampil / kebetulan", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u64_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s5_p1_m3_1", "功夫", "gōngfu", "Kungfu / keterampilan"),
            MatchPairItem("u64_s5_p1_m3_2", "师傅", "shīfu", "Master / guru ahli"),
            MatchPairItem("u64_s5_p1_m3_3", "巧", "qiǎo", "Terampil / kebetulan")
        )
    ),

    Exercise(
        id = "u64_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kungfu / keterampilan",
        sentenceWithBlank = "功夫 (________)",
        targetHanzi = "功夫",
        targetPinyin = "gōngfu",
        correctAnswer = "gongfu",
        keyboardKeys = listOf("g", "o", "n", "f", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "功夫"
    ),

    Exercise(
        id = "u64_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Master / guru ahli",
        sentenceWithBlank = "师傅 (________)",
        targetHanzi = "师傅",
        targetPinyin = "shīfu",
        correctAnswer = "shifu",
        keyboardKeys = listOf("s", "h", "i", "f", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "师傅"
    ),

    Exercise(
        id = "u64_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 会 中国 功夫。",
        targetPinyin = "Tā huì Zhōngguó gōngfu.",
        targetTranslation = "Dia bisa kungfu Tiongkok.",
        correctAnswer = "Dia bisa kungfu Tiongkok.",
        audioToSpeak = "他会中国功夫。",
        options = listOf(
            "Dia bisa kungfu Tiongkok.",
            "Di luar hujan deras, kami tidak dapat keluar rumah.",
            "Kami akhirnya berhasil!",
            "Jangan takut gagal."
        )
    ),

    Exercise(
        id = "u64_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "真 巧， 又 见 你！",
        targetPinyin = "Zhēn qiǎo, yòu jiàn nǐ!",
        targetTranslation = "Kebetulan sekali, bertemu kamu lagi!",
        correctAnswer = "Kebetulan sekali, bertemu kamu lagi!",
        illustrationRes = 0,
        audioToSpeak = "真巧，又见你！",
        options = listOf(
            "Kebetulan sekali, bertemu kamu lagi!",
            "Pak, permisi bagaimana jalan ke bandara?",
            "Dia meluangkan usaha berlatih kaligrafi setiap hari.",
            "Dia sedang kuliah magister."
        )
    ),

    Exercise(
        id = "u64_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bisa kungfu Tiongkok.",
        targetHanzi = "他 会 中国 功夫。",
        targetPinyin = "Tā huì Zhōngguó gōngfu.",
        wordChips = listOf("功夫。:gōngfu.", "会:huì", "中国:Zhōngguó", "他:Tā"),
        correctAnswer = "他,会,中国,功夫。",
        illustrationRes = 0,
        audioToSpeak = "他会中国功夫。"
    ),

    Exercise(
        id = "u64_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebetulan sekali, bertemu kamu lagi!",
        targetHanzi = "真 巧， 又 见 你！",
        targetPinyin = "Zhēn qiǎo, yòu jiàn nǐ!",
        wordChips = listOf("巧，:qiǎo,", "真:Zhēn", "你！:nǐ!", "又:yòu", "见:jiàn"),
        correctAnswer = "真,巧，,又,见,你！",
        audioToSpeak = "真巧，又见你！"
    )
)

val bab64Stage5Part2Exercises = listOf(
    Exercise(
        id = "u64_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "师傅",
        targetPinyin = "shīfu",
        targetTranslation = "Master / guru ahli",
        correctAnswer = "Master / guru ahli",
        audioToSpeak = "师傅",
        pictureOptions = listOf(
            PictureOption("u64_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u64_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u64_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u64_s5_p2_opt1_1", "Master / guru ahli", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u64_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巧",
        targetPinyin = "qiǎo",
        targetTranslation = "Terampil / kebetulan",
        correctAnswer = "Terampil / kebetulan",
        audioToSpeak = "巧",
        pictureOptions = listOf(
            PictureOption("u64_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u64_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u64_s5_p2_opt2_1", "Terampil / kebetulan", "", R.drawable.art_med_healthy, true),
            PictureOption("u64_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u64_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功夫",
        targetPinyin = "gōngfu",
        targetTranslation = "Kungfu / keterampilan",
        correctAnswer = "Kungfu / keterampilan",
        audioToSpeak = "功夫",
        pictureOptions = listOf(
            PictureOption("u64_s5_p2_q3_pc1_opt4", "Kungfu / keterampilan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u64_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u64_s5_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u64_s5_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u64_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s5_p2_m3_1", "功夫", "gōngfu", "Kungfu / keterampilan"),
            MatchPairItem("u64_s5_p2_m3_2", "师傅", "shīfu", "Master / guru ahli"),
            MatchPairItem("u64_s5_p2_m3_3", "巧", "qiǎo", "Terampil / kebetulan")
        )
    ),

    Exercise(
        id = "u64_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Master / guru ahli",
        sentenceWithBlank = "师傅 (________)",
        targetHanzi = "师傅",
        targetPinyin = "shīfu",
        correctAnswer = "shifu",
        keyboardKeys = listOf("s", "h", "i", "f", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "师傅"
    ),

    Exercise(
        id = "u64_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terampil / kebetulan",
        sentenceWithBlank = "巧 (________)",
        targetHanzi = "巧",
        targetPinyin = "qiǎo",
        correctAnswer = "qiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "巧"
    ),

    Exercise(
        id = "u64_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "师傅， 请问 去 机场 怎么 走？",
        targetPinyin = "Shīfu, qǐngwèn qù jīchǎng zěnme zǒu?",
        targetTranslation = "Pak, permisi bagaimana jalan ke bandara?",
        correctAnswer = "Pak, permisi bagaimana jalan ke bandara?",
        audioToSpeak = "师傅，请问去机场怎么走？",
        options = listOf(
            "Pak, permisi bagaimana jalan ke bandara?",
            "Kami akhirnya berhasil!",
            "Jangan takut gagal.",
            "Kita harus membentuk kebiasaan bangun pagi."
        )
    ),

    Exercise(
        id = "u64_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 每天 花 功夫 练习 书法。",
        targetPinyin = "Tā měitiān huā gōngfu liànxí shūfǎ.",
        targetTranslation = "Dia meluangkan usaha berlatih kaligrafi setiap hari.",
        correctAnswer = "Dia meluangkan usaha berlatih kaligrafi setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "他每天花功夫练习书法。",
        options = listOf(
            "Dia meluangkan usaha berlatih kaligrafi setiap hari.",
            "Pak, permisi bagaimana jalan ke bandara?",
            "Dia sedang kuliah magister.",
            "Kemampuan menyimak saya meningkat."
        )
    ),

    Exercise(
        id = "u64_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pak, permisi bagaimana jalan ke bandara?",
        targetHanzi = "师傅， 请问 去 机场 怎么 走？",
        targetPinyin = "Shīfu, qǐngwèn qù jīchǎng zěnme zǒu?",
        wordChips = listOf("怎么:zěnme", "走？:zǒu?", "去:qù", "师傅，:Shīfu,", "机场:jīchǎng", "请问:qǐngwèn"),
        correctAnswer = "师傅，,请问,去,机场,怎么,走？",
        illustrationRes = 0,
        audioToSpeak = "师傅，请问去机场怎么走？"
    ),

    Exercise(
        id = "u64_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meluangkan usaha berlatih kaligrafi setiap hari.",
        targetHanzi = "他 每天 花 功夫 练习 书法。",
        targetPinyin = "Tā měitiān huā gōngfu liànxí shūfǎ.",
        wordChips = listOf("每天:měitiān", "功夫:gōngfu", "书法。:shūfǎ.", "练习:liànxí", "他:Tā", "花:huā"),
        correctAnswer = "他,每天,花,功夫,练习,书法。",
        audioToSpeak = "他每天花功夫练习书法。"
    )
)
