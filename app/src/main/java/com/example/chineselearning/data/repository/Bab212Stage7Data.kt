package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab212Stage7Part1Exercises = listOf(
    Exercise(
        id = "u212_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摩托车",
        targetPinyin = "mótuōchē",
        targetTranslation = "sepeda motor",
        correctAnswer = "sepeda motor",
        audioToSpeak = "摩托车",
        pictureOptions = listOf(
            PictureOption("u212_s7_p1_opt1_1", "sepeda motor", "", R.drawable.art_calendar_clock, true),
            PictureOption("u212_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u212_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u212_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u212_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暴力",
        targetPinyin = "bàolì",
        targetTranslation = "kekerasan",
        correctAnswer = "kekerasan",
        audioToSpeak = "暴力",
        pictureOptions = listOf(
            PictureOption("u212_s7_p1_opt2_1", "kekerasan", "", R.drawable.art_rel_care, true),
            PictureOption("u212_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u212_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u212_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u212_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s7_p1_m3_1", "摩托车", "mótuōchē", "sepeda motor"),
            MatchPairItem("u212_s7_p1_m3_2", "暴力", "bàolì", "kekerasan")
        )
    ),

    Exercise(
        id = "u212_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepeda motor",
        sentenceWithBlank = "摩托车 (________)",
        targetHanzi = "摩托车",
        targetPinyin = "mótuōchē",
        correctAnswer = "motuoche",
        keyboardKeys = listOf("m", "o", "t", "u", "c", "h", "e", "a", "i", "n", "g", "s"),
        audioToSpeak = "摩托车"
    ),

    Exercise(
        id = "u212_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekerasan",
        sentenceWithBlank = "暴力 (________)",
        targetHanzi = "暴力",
        targetPinyin = "bàolì",
        correctAnswer = "baoli",
        keyboardKeys = listOf("b", "a", "o", "l", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "暴力"
    ),

    Exercise(
        id = "u212_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "骑 摩托车 出行 必须 规范 佩戴 头盔",
        targetPinyin = "Qí mótuōchē chūxíng bìxū guīfàn pèidài tóukuī",
        targetTranslation = "Naik sepeda motor wajib memakai helm sesuai aturan.",
        correctAnswer = "Naik sepeda motor wajib memakai helm sesuai aturan.",
        audioToSpeak = "骑摩托车出行必须规范佩戴头盔",
        options = listOf(
            "Naik sepeda motor wajib memakai helm sesuai aturan.",
            "Nasihat guru bermanfaat bagiku seumur hidup.",
            "Kuitansi sangat penting, harap simpan dengan baik.",
            "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah."
        )
    ),

    Exercise(
        id = "u212_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 坚决 反对 任何 形式 的 校园 暴力",
        targetPinyin = "Wǒmen jiānjué fǎnduì rènhé xíngshì de xiàoyuán bàolì",
        targetTranslation = "Kami tegas menolak segala bentuk kekerasan di sekolah.",
        correctAnswer = "Kami tegas menolak segala bentuk kekerasan di sekolah.",
        illustrationRes = 0,
        audioToSpeak = "我们坚决反对任何形式的校园暴力",
        options = listOf(
            "Kami tegas menolak segala bentuk kekerasan di sekolah.",
            "Asal nadanya tepat orang lain pasti paham apa yang kamu ucapkan.",
            "Naik sepeda motor wajib memakai helm sesuai aturan.",
            "Kakak akhir pekan suka naik motor jalan-jalan ke pinggiran kota."
        )
    ),

    Exercise(
        id = "u212_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik sepeda motor wajib memakai helm sesuai aturan.",
        targetHanzi = "骑 摩托车 出行 必须 规范 佩戴 头盔",
        targetPinyin = "Qí mótuōchē chūxíng bìxū guīfàn pèidài tóukuī",
        wordChips = listOf("骑:Qí", "摩托车:mótuōchē", "出行:chūxíng", "必须:bìxū", "规范:guīfàn", "佩戴:pèidài", "头盔:tóukuī"),
        correctAnswer = "骑,摩托车,出行,必须,规范,佩戴,头盔",
        illustrationRes = 0,
        audioToSpeak = "骑摩托车出行必须规范佩戴头盔"
    ),

    Exercise(
        id = "u212_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami tegas menolak segala bentuk kekerasan di sekolah.",
        targetHanzi = "我们 坚决 反对 任何 形式 的 校园 暴力",
        targetPinyin = "Wǒmen jiānjué fǎnduì rènhé xíngshì de xiàoyuán bàolì",
        wordChips = listOf("我们:Wǒmen", "坚决:jiānjué", "反对:fǎnduì", "任何:rènhé", "形式:xíngshì", "的:de", "校园:xiàoyuán", "暴力:bàolì"),
        correctAnswer = "我们,坚决,反对,任何,形式,的,校园,暴力",
        audioToSpeak = "我们坚决反对任何形式的校园暴力"
    )
)

val bab212Stage7Part2Exercises = listOf(
    Exercise(
        id = "u212_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暴力",
        targetPinyin = "bàolì",
        targetTranslation = "kekerasan",
        correctAnswer = "kekerasan",
        audioToSpeak = "暴力",
        pictureOptions = listOf(
            PictureOption("u212_s7_p2_opt1_1", "kekerasan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u212_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u212_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u212_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u212_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s7_p2_m2_1", "摩托车", "mótuōchē", "sepeda motor"),
            MatchPairItem("u212_s7_p2_m2_2", "暴力", "bàolì", "kekerasan")
        )
    ),

    Exercise(
        id = "u212_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekerasan",
        sentenceWithBlank = "暴力 (________)",
        targetHanzi = "暴力",
        targetPinyin = "bàolì",
        correctAnswer = "baoli",
        keyboardKeys = listOf("b", "a", "o", "l", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "暴力"
    ),

    Exercise(
        id = "u212_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 周末 喜欢 骑 摩托车 去 郊外 兜风",
        targetPinyin = "Gēge zhōumò xǐhuan qí mótuōchē qù jiāowài dōufēng",
        targetTranslation = "Kakak akhir pekan suka naik motor jalan-jalan ke pinggiran kota.",
        correctAnswer = "Kakak akhir pekan suka naik motor jalan-jalan ke pinggiran kota.",
        audioToSpeak = "哥哥周末喜欢骑摩托车去郊外兜风",
        options = listOf(
            "Kakak akhir pekan suka naik motor jalan-jalan ke pinggiran kota.",
            "Kuitansi sangat penting, harap simpan dengan baik.",
            "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah.",
            "Setelah mabuk kendaraan dia merasa pusing dan agak mual."
        )
    ),

    Exercise(
        id = "u212_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "沟通 和 理解 比 暴力 更 能 解决 问题",
        targetPinyin = "Gōutōng hé lǐjiě bǐ bàolì gèng néng jiějué wèntí",
        targetTranslation = "Komunikasi dan pengertian jauh lebih menyelesaikan masalah daripada kekerasan.",
        correctAnswer = "Komunikasi dan pengertian jauh lebih menyelesaikan masalah daripada kekerasan.",
        illustrationRes = 0,
        audioToSpeak = "沟通和理解比暴力更能解决问题",
        options = listOf(
            "Komunikasi dan pengertian jauh lebih menyelesaikan masalah daripada kekerasan.",
            "Naik sepeda motor wajib memakai helm sesuai aturan.",
            "Kami tegas menolak segala bentuk kekerasan di sekolah.",
            "Kakak akhir pekan suka naik motor jalan-jalan ke pinggiran kota."
        )
    ),

    Exercise(
        id = "u212_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak akhir pekan suka naik motor jalan-jalan ke pinggiran kota.",
        targetHanzi = "哥哥 周末 喜欢 骑 摩托车 去 郊外 兜风",
        targetPinyin = "Gēge zhōumò xǐhuan qí mótuōchē qù jiāowài dōufēng",
        wordChips = listOf("哥哥:Gēge", "周末:zhōumò", "喜欢:xǐhuan", "骑:qí", "摩托车:mótuōchē", "去:qù", "郊外:jiāowài", "兜风:dōufēng"),
        correctAnswer = "哥哥,周末,喜欢,骑,摩托车,去,郊外,兜风",
        illustrationRes = 0,
        audioToSpeak = "哥哥周末喜欢骑摩托车去郊外兜风"
    ),

    Exercise(
        id = "u212_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunikasi dan pengertian jauh lebih menyelesaikan masalah daripada kekerasan.",
        targetHanzi = "沟通 和 理解 比 暴力 更 能 解决 问题",
        targetPinyin = "Gōutōng hé lǐjiě bǐ bàolì gèng néng jiějué wèntí",
        wordChips = listOf("沟通:Gōutōng", "和:hé", "理解:lǐjiě", "比:bǐ", "暴力:bàolì", "更:gèng", "能:néng", "解决:jiějué", "问题:wèntí"),
        correctAnswer = "沟通,和,理解,比,暴力,更,能,解决,问题",
        audioToSpeak = "沟通和理解比暴力更能解决问题"
    )
)
