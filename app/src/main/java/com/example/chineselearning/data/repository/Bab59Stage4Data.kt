package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage4Part1Exercises = listOf(
    Exercise(
        id = "u59_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请你仔细看。",
        targetPinyin = "Qǐng nǐ zǐxì kàn.",
        targetTranslation = "Tolong lihat dengan saksama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("看。:kàn.", "请:Qǐng", "仔细:zǐxì", "你:nǐ"),
        correctAnswer = "请,你,仔细,看。",
        audioToSpeak = "请你仔细看。"
    ),
    Exercise(
        id = "u59_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师非常耐心。",
        targetPinyin = "Lǎoshī fēicháng nàixīn.",
        targetTranslation = "Guru sangat sabar.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("耐心。:nàixīn.", "老师:Lǎoshī", "非常:fēicháng"),
        correctAnswer = "老师,非常,耐心。",
        audioToSpeak = "老师非常耐心。"
    ),
    Exercise(
        id = "u59_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请你仔细看。",
        targetPinyin = "Qǐng nǐ zǐxì kàn.",
        targetTranslation = "Tolong lihat dengan saksama.",
        sentenceWithBlank = "____ 你 仔细 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "看。:kàn.", "仔细:zǐxì", "你:nǐ"),
        correctAnswer = "请,看。",
        audioToSpeak = "请你仔细看。"
    ),
    Exercise(
        id = "u59_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师非常耐心。",
        targetPinyin = "Lǎoshī fēicháng nàixīn.",
        targetTranslation = "Guru sangat sabar.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "耐心。:nàixīn.", "非常:fēicháng", "看。:kàn."),
        correctAnswer = "老师,耐心。",
        audioToSpeak = "老师非常耐心。"
    ),
    Exercise(
        id = "u59_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耐心",
        targetPinyin = "nàixīn",
        targetTranslation = "Sabar",
        correctAnswer = "Sabar",
        audioToSpeak = "耐心",
        pictureOptions = listOf(
            PictureOption("u59_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u59_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u59_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u59_s4_p1_opt1_1", "Sabar", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u59_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细心",
        targetPinyin = "xìxīn",
        targetTranslation = "Teliti / cermat",
        correctAnswer = "Teliti / cermat",
        audioToSpeak = "细心",
        pictureOptions = listOf(
            PictureOption("u59_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u59_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u59_s4_p1_opt2_1", "Teliti / cermat", "", R.drawable.art_med_healthy, true),
            PictureOption("u59_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u59_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仔细",
        targetPinyin = "zǐxì",
        targetTranslation = "Saksama / teliti",
        correctAnswer = "Saksama / teliti",
        audioToSpeak = "仔细",
        pictureOptions = listOf(
            PictureOption("u59_s4_p1_q3_pc1_opt1", "Saksama / teliti", "", R.drawable.art_cal_today, true),
            PictureOption("u59_s4_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u59_s4_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u59_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u59_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s4_p1_m3_1", "耐心", "nàixīn", "Sabar"),
            MatchPairItem("u59_s4_p1_m3_2", "细心", "xìxīn", "Teliti / cermat"),
            MatchPairItem("u59_s4_p1_m3_3", "仔细", "zǐxì", "Saksama / teliti")
        )
    ),

    Exercise(
        id = "u59_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sabar",
        sentenceWithBlank = "耐心 (________)",
        targetHanzi = "耐心",
        targetPinyin = "nàixīn",
        correctAnswer = "naixin",
        keyboardKeys = listOf("n", "a", "i", "x", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "耐心"
    ),

    Exercise(
        id = "u59_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Teliti / cermat",
        sentenceWithBlank = "细心 (________)",
        targetHanzi = "细心",
        targetPinyin = "xìxīn",
        correctAnswer = "xixin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "细心"
    ),

    Exercise(
        id = "u59_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 你 仔细 看。",
        targetPinyin = "Qǐng nǐ zǐxì kàn.",
        targetTranslation = "Tolong lihat dengan saksama.",
        correctAnswer = "Tolong lihat dengan saksama.",
        audioToSpeak = "请你仔细看。",
        options = listOf(
            "Tolong lihat dengan saksama.",
            "Saya berani pergi sendirian.",
            "Dia sangat percaya diri saat berbicara.",
            "Orang yang berani tidak takut kesulitan."
        )
    ),

    Exercise(
        id = "u59_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 非常 耐心。",
        targetPinyin = "Lǎoshī fēicháng nàixīn.",
        targetTranslation = "Guru sangat sabar.",
        correctAnswer = "Guru sangat sabar.",
        illustrationRes = 0,
        audioToSpeak = "老师非常耐心。",
        options = listOf(
            "Guru sangat sabar.",
            "Ayah dengan sabar mengajari saya menulis Hanzi.",
            "Saya terlalu ceroboh.",
            "Pohon ini sangat besar batangnya."
        )
    ),

    Exercise(
        id = "u59_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong lihat dengan saksama.",
        targetHanzi = "请 你 仔细 看。",
        targetPinyin = "Qǐng nǐ zǐxì kàn.",
        wordChips = listOf("看。:kàn.", "请:Qǐng", "仔细:zǐxì", "你:nǐ"),
        correctAnswer = "请,你,仔细,看。",
        illustrationRes = 0,
        audioToSpeak = "请你仔细看。"
    ),

    Exercise(
        id = "u59_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru sangat sabar.",
        targetHanzi = "老师 非常 耐心。",
        targetPinyin = "Lǎoshī fēicháng nàixīn.",
        wordChips = listOf("耐心。:nàixīn.", "老师:Lǎoshī", "非常:fēicháng"),
        correctAnswer = "老师,非常,耐心。",
        audioToSpeak = "老师非常耐心。"
    )
)

val bab59Stage4Part2Exercises = listOf(
    Exercise(
        id = "u59_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细心",
        targetPinyin = "xìxīn",
        targetTranslation = "Teliti / cermat",
        correctAnswer = "Teliti / cermat",
        audioToSpeak = "细心",
        pictureOptions = listOf(
            PictureOption("u59_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u59_s4_p2_opt1_1", "Teliti / cermat", "", R.drawable.art_med_healthy, true),
            PictureOption("u59_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u59_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u59_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仔细",
        targetPinyin = "zǐxì",
        targetTranslation = "Saksama / teliti",
        correctAnswer = "Saksama / teliti",
        audioToSpeak = "仔细",
        pictureOptions = listOf(
            PictureOption("u59_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u59_s4_p2_opt2_1", "Saksama / teliti", "", R.drawable.art_cal_today, true),
            PictureOption("u59_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u59_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u59_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耐心",
        targetPinyin = "nàixīn",
        targetTranslation = "Sabar",
        correctAnswer = "Sabar",
        audioToSpeak = "耐心",
        pictureOptions = listOf(
            PictureOption("u59_s4_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u59_s4_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u59_s4_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u59_s4_p2_q3_pc1_opt1", "Sabar", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u59_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s4_p2_m3_1", "耐心", "nàixīn", "Sabar"),
            MatchPairItem("u59_s4_p2_m3_2", "细心", "xìxīn", "Teliti / cermat"),
            MatchPairItem("u59_s4_p2_m3_3", "仔细", "zǐxì", "Saksama / teliti")
        )
    ),

    Exercise(
        id = "u59_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Teliti / cermat",
        sentenceWithBlank = "细心 (________)",
        targetHanzi = "细心",
        targetPinyin = "xìxīn",
        correctAnswer = "xixin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "细心"
    ),

    Exercise(
        id = "u59_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saksama / teliti",
        sentenceWithBlank = "仔细 (________)",
        targetHanzi = "仔细",
        targetPinyin = "zǐxì",
        correctAnswer = "zixi",
        keyboardKeys = listOf("z", "i", "x", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "仔细"
    ),

    Exercise(
        id = "u59_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 做事 一直 非常 细心。",
        targetPinyin = "Tā zuòshì yìzhí fēicháng xìxīn.",
        targetTranslation = "Dia selalu sangat teliti dalam bekerja.",
        correctAnswer = "Dia selalu sangat teliti dalam bekerja.",
        audioToSpeak = "她做事一直非常细心。",
        options = listOf(
            "Dia selalu sangat teliti dalam bekerja.",
            "Dia sangat percaya diri saat berbicara.",
            "Orang yang berani tidak takut kesulitan.",
            "Tolong lihat dengan saksama."
        )
    ),

    Exercise(
        id = "u59_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 耐心 教 我 写 汉字。",
        targetPinyin = "Bàba nàixīn jiāo wǒ xiě Hànzì.",
        targetTranslation = "Ayah dengan sabar mengajari saya menulis Hanzi.",
        correctAnswer = "Ayah dengan sabar mengajari saya menulis Hanzi.",
        illustrationRes = 0,
        audioToSpeak = "爸爸耐心教我写汉字。",
        options = listOf(
            "Ayah dengan sabar mengajari saya menulis Hanzi.",
            "Saya terlalu ceroboh.",
            "Pohon ini sangat besar batangnya.",
            "Kucing kecil itu sangat malas, suka tidur."
        )
    ),

    Exercise(
        id = "u59_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia selalu sangat teliti dalam bekerja.",
        targetHanzi = "她 做事 一直 非常 细心。",
        targetPinyin = "Tā zuòshì yìzhí fēicháng xìxīn.",
        wordChips = listOf("一直:yìzhí", "非常:fēicháng", "细心。:xìxīn.", "她:Tā", "做事:zuòshì"),
        correctAnswer = "她,做事,一直,非常,细心。",
        illustrationRes = 0,
        audioToSpeak = "她做事一直非常细心。"
    ),

    Exercise(
        id = "u59_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah dengan sabar mengajari saya menulis Hanzi.",
        targetHanzi = "爸爸 耐心 教 我 写 汉字。",
        targetPinyin = "Bàba nàixīn jiāo wǒ xiě Hànzì.",
        wordChips = listOf("爸爸:Bàba", "写:xiě", "耐心:nàixīn", "汉字。:Hànzì.", "我:wǒ", "教:jiāo"),
        correctAnswer = "爸爸,耐心,教,我,写,汉字。",
        audioToSpeak = "爸爸耐心教我写汉字。"
    )
)
