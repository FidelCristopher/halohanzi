package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 6: Setengah & Durasi Jam
 * Kosakata: 半 (bàn), 小时 (xiǎoshí)
 */

val bab4Stage6Part1Exercises = listOf(
    Exercise(
        id = "u4_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "七点半起床",
        targetPinyin = "Qī diǎn bàn qǐchuáng",
        targetTranslation = "Bangun tidur pukul setengah delapan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("半:bàn", "起床:qǐchuáng", "点:diǎn", "七:Qī"),
        correctAnswer = "七,点,半,起床",
        audioToSpeak = "七点半起床。"
    ),
    Exercise(
        id = "u4_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坐车要两小时",
        targetPinyin = "Zuòchē yào liǎng xiǎoshí",
        targetTranslation = "Naik mobil butuh dua jam.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("两:liǎng", "坐车:Zuòchē", "要:yào", "小时:xiǎoshí"),
        correctAnswer = "坐车,要,两,小时",
        audioToSpeak = "坐车要两小时。"
    ),
    Exercise(
        id = "u4_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "七点半起床",
        targetPinyin = "Qī diǎn bàn qǐchuáng",
        targetTranslation = "Bangun tidur pukul setengah delapan.",
        sentenceWithBlank = "____ 点 半 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("七:Qī", "起床:qǐchuáng", "半:bàn", "点:diǎn"),
        correctAnswer = "七,起床",
        audioToSpeak = "七点半起床。"
    ),
    Exercise(
        id = "u4_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坐车要两小时",
        targetPinyin = "Zuòchē yào liǎng xiǎoshí",
        targetTranslation = "Naik mobil butuh dua jam.",
        sentenceWithBlank = "____ 要 两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坐车:Zuòchē", "小时:xiǎoshí", "两:liǎng", "要:yào"),
        correctAnswer = "坐车,小时",
        audioToSpeak = "坐车要两小时。"
    ),
    Exercise(
        id = "u4_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "半",
        targetPinyin = "bàn",
        targetTranslation = "setengah",
        correctAnswer = "setengah",
        audioToSpeak = "半",
        pictureOptions = listOf(
            PictureOption("u4_s6_p1_p1_1", "setengah", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s6_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u4_s6_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u4_s6_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u4_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小时",
        targetPinyin = "xiǎoshí",
        targetTranslation = "jam (durasi)",
        correctAnswer = "jam (durasi)",
        audioToSpeak = "小时",
        pictureOptions = listOf(
            PictureOption("u4_s6_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u4_s6_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u4_s6_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u4_s6_p1_p2_1", "jam (durasi)", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u4_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s6_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u4_s6_p1_q3_pc1_opt4", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s6_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u4_s6_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u4_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s6_p1_q3_pc2_opt4", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s6_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u4_s6_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u4_s6_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u4_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s6_p1_q3_1", "半", "bàn", "setengah"),
            MatchPairItem("u4_s6_p1_q3_2", "小时", "xiǎoshí", "jam (durasi)"),
            MatchPairItem("u4_s6_p1_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s6_p1_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setengah",
        sentenceWithBlank = "半 (________)",
        targetHanzi = "半",
        targetPinyin = "bàn",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "半"
    ),
    Exercise(
        id = "u4_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam (durasi)",
        sentenceWithBlank = "小时 (________)",
        targetHanzi = "小时",
        targetPinyin = "xiǎoshí",
        correctAnswer = "xiaoshi",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "小时"
    ),
    Exercise(
        id = "u4_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "七 点 半 起床",
        targetPinyin = "Qī diǎn bàn qǐchuáng",
        targetTranslation = "Bangun tidur pukul setengah delapan.",
        options = listOf(
            "Bangun tidur pukul setengah delapan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bangun tidur pukul setengah delapan.",
        audioToSpeak = "七点半起床。"
    ),
    Exercise(
        id = "u4_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐车 要 两 小时",
        targetPinyin = "Zuòchē yào liǎng xiǎoshí",
        targetTranslation = "Naik mobil butuh dua jam.",
        options = listOf(
            "Naik mobil butuh dua jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik mobil butuh dua jam.",
        audioToSpeak = "坐车要两小时。"
    ),
    Exercise(
        id = "u4_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "七 点 半 起床",
        targetPinyin = "Qī diǎn bàn qǐchuáng",
        targetTranslation = "Bangun tidur pukul setengah delapan.",
        sentenceWithBlank = "Bangun tidur pukul ________ delapan.",
        options = listOf("besok", "kemarin", "hari ini", "setengah"),
        correctAnswer = "setengah",
        audioToSpeak = "七点半起床。"
    ),
    Exercise(
        id = "u4_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bangun tidur pukul setengah delapan.",
        targetHanzi = "七 点 半 起床",
        targetPinyin = "Qī diǎn bàn qǐchuáng",
        wordChips = listOf("半:bàn", "起床:qǐchuáng", "点:diǎn", "七:Qī"),
        correctAnswer = "七,点,半,起床",
        illustrationRes = 0,
        audioToSpeak = "七点半起床。"
    ),
    Exercise(
        id = "u4_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Naik mobil butuh dua jam.",
        targetHanzi = "坐车 要 两 小时",
        targetPinyin = "Zuòchē yào liǎng xiǎoshí",
        wordChips = listOf("两:liǎng", "坐车:Zuòchē", "要:yào", "小时:xiǎoshí"),
        correctAnswer = "坐车,要,两,小时",
        audioToSpeak = "坐车要两小时。"
    )
)

val bab4Stage6Part2Exercises = listOf(
    Exercise(
        id = "u4_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "半",
        targetPinyin = "bàn",
        targetTranslation = "setengah",
        correctAnswer = "setengah",
        audioToSpeak = "半",
        pictureOptions = listOf(
            PictureOption("u4_s6_p2_p1_1", "setengah", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s6_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u4_s6_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u4_s6_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u4_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小时",
        targetPinyin = "xiǎoshí",
        targetTranslation = "jam (durasi)",
        correctAnswer = "jam (durasi)",
        audioToSpeak = "小时",
        pictureOptions = listOf(
            PictureOption("u4_s6_p2_p2_1", "jam (durasi)", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s6_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u4_s6_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u4_s6_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u4_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s6_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u4_s6_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u4_s6_p2_q3_pc1_opt3", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s6_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u4_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s6_p2_q3_pc2_opt2", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s6_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u4_s6_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u4_s6_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u4_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s6_p2_q3_1", "半", "bàn", "setengah"),
            MatchPairItem("u4_s6_p2_q3_2", "小时", "xiǎoshí", "jam (durasi)"),
            MatchPairItem("u4_s6_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s6_p2_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setengah",
        sentenceWithBlank = "半 (________)",
        targetHanzi = "半",
        targetPinyin = "bàn",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "半"
    ),
    Exercise(
        id = "u4_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam (durasi)",
        sentenceWithBlank = "小时 (________)",
        targetHanzi = "小时",
        targetPinyin = "xiǎoshí",
        correctAnswer = "xiaoshi",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "小时"
    ),
    Exercise(
        id = "u4_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我每天 晚上 学习 一 小时 中文",
        targetPinyin = "Wǒměitiān wǎnshang xuéxí yì xiǎoshí Zhōngwén",
        targetTranslation = "Saya setiap malam belajar bahasa Mandarin satu jam.",
        options = listOf(
            "Saya setiap malam belajar bahasa Mandarin satu jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap malam belajar bahasa Mandarin satu jam.",
        audioToSpeak = "我每天晚上学习一小时中文。"
    ),
    Exercise(
        id = "u4_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电影 八 点 半 准时 开始",
        targetPinyin = "Diànyǐng bā diǎn bàn zhǔnshí kāishǐ",
        targetTranslation = "Filmnya mulai tepat pukul setengah sembilan.",
        options = listOf(
            "Filmnya mulai tepat pukul setengah sembilan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Filmnya mulai tepat pukul setengah sembilan.",
        audioToSpeak = "电影八点半准时开始。"
    ),
    Exercise(
        id = "u4_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我每天 晚上 学习 一 小时 中文",
        targetPinyin = "Wǒměitiān wǎnshang xuéxí yì xiǎoshí Zhōngwén",
        targetTranslation = "Saya setiap malam belajar bahasa Mandarin satu jam.",
        sentenceWithBlank = "Arti dari 「半」 adalah ________.",
        options = listOf("kemarin", "besok", "hari ini", "setengah"),
        correctAnswer = "setengah",
        audioToSpeak = "我每天晚上学习一小时中文。"
    ),
    Exercise(
        id = "u4_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap malam belajar bahasa Mandarin satu jam.",
        targetHanzi = "我每天 晚上 学习 一 小时 中文",
        targetPinyin = "Wǒměitiān wǎnshang xuéxí yì xiǎoshí Zhōngwén",
        wordChips = listOf("学习:xuéxí", "我每天:Wǒměitiān", "一:yì", "小时:xiǎoshí", "晚上:wǎnshang", "中文:Zhōngwén"),
        correctAnswer = "我每天,晚上,学习,一,小时,中文",
        illustrationRes = 0,
        audioToSpeak = "我每天晚上学习一小时中文。"
    ),
    Exercise(
        id = "u4_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Filmnya mulai tepat pukul setengah sembilan.",
        targetHanzi = "电影 八 点 半 准时 开始",
        targetPinyin = "Diànyǐng bā diǎn bàn zhǔnshí kāishǐ",
        wordChips = listOf("半:bàn", "点:diǎn", "电影:Diànyǐng", "准时:zhǔnshí", "开始:kāishǐ", "八:bā"),
        correctAnswer = "电影,八,点,半,准时,开始",
        audioToSpeak = "电影八点半准时开始。"
    )
)
