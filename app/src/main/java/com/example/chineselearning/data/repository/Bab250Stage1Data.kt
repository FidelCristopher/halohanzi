package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 250 - Stage 1: Perdamaian, Harmonis & Ramah Lembut
 * Kosakata: 和平 (hépíng), 和谐 (héxié), 温和 (wēnhé)
 */

val bab250Stage1Part1Exercises = listOf(
    Exercise(
        id = "u250_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们珍惜来之不易的和平幸福生活",
        targetPinyin = "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó",
        targetTranslation = "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.",
        dialogueSpeakerText = "邻里之间互相帮助社区气氛非常和谐",
        dialogueSpeakerPinyin = "Línlǐ zhījiān hùxiāng bāngzhù shèqū qìfēn fēicháng héxié",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "来之不易:láizhībúyì", "生活:shēnghuó", "珍惜:zhēnxī", "的:de", "和平:hépíng", "幸福:xìngfú"),
        correctAnswer = "我们,珍惜,来之不易,的,和平,幸福,生活",
        audioToSpeak = "我们珍惜来之不易的和平幸福生活。"
    ),
    Exercise(
        id = "u250_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "邻里之间互相帮助社区气氛非常和谐",
        targetPinyin = "Línlǐ zhījiān hùxiāng bāngzhù shèqū qìfēn fēicháng héxié",
        targetTranslation = "Tetangga saling membantu sehingga suasana lingkungan sangat harmonis.",
        dialogueSpeakerText = "我们珍惜来之不易的和平幸福生活",
        dialogueSpeakerPinyin = "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó",
        dialogueBlankIsFirst = false,
        wordChips = listOf("之间:zhījiān", "非常:fēicháng", "社区:shèqū", "互相:hùxiāng", "气氛:qìfēn", "帮助:bāngzhù", "和谐:héxié", "邻里:Línlǐ"),
        correctAnswer = "邻里,之间,互相,帮助,社区,气氛,非常,和谐",
        audioToSpeak = "邻里之间互相帮助社区气氛非常和谐。"
    ),
    Exercise(
        id = "u250_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们珍惜来之不易的和平幸福生活",
        targetPinyin = "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó",
        targetTranslation = "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.",
        sentenceWithBlank = "____ 珍惜 来之不易 的 和平 幸福 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "生活:shēnghuó", "来之不易:láizhībúyì", "珍惜:zhēnxī"),
        correctAnswer = "我们,生活",
        audioToSpeak = "我们珍惜来之不易的和平幸福生活。"
    ),
    Exercise(
        id = "u250_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "邻里之间互相帮助社区气氛非常和谐",
        targetPinyin = "Línlǐ zhījiān hùxiāng bāngzhù shèqū qìfēn fēicháng héxié",
        targetTranslation = "Tetangga saling membantu sehingga suasana lingkungan sangat harmonis.",
        sentenceWithBlank = "____ 之间 互相 帮助 社区 气氛 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("邻里:Línlǐ", "和谐:héxié", "之间:zhījiān", "非常:fēicháng"),
        correctAnswer = "邻里,和谐",
        audioToSpeak = "邻里之间互相帮助社区气氛非常和谐。"
    ),
    Exercise(
        id = "u250_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s1_p1_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u250_s1_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u250_s1_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u250_s1_p1_p1_1", "perdamaian", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u250_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s1_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u250_s1_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u250_s1_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u250_s1_p1_p2_1", "harmonis", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u250_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温和",
        targetPinyin = "wēnhé",
        targetTranslation = "lembut / sejuk",
        correctAnswer = "lembut / sejuk",
        audioToSpeak = "温和",
        pictureOptions = listOf(
            PictureOption("u250_s1_p1_q3_pc1_opt3", "lembut / sejuk", "", R.drawable.art_weather_cold, true),
            PictureOption("u250_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u250_s1_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u250_s1_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u250_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国旗",
        targetPinyin = "guóqí",
        targetTranslation = "bendera nasional",
        correctAnswer = "bendera nasional",
        audioToSpeak = "国旗",
        pictureOptions = listOf(
            PictureOption("u250_s1_p1_q3_pc2_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u250_s1_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u250_s1_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u250_s1_p1_q3_pc2_opt4", "bendera nasional", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u250_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s1_p1_q3_1", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s1_p1_q3_2", "和谐", "héxié", "harmonis"),
            MatchPairItem("u250_s1_p1_q3_3", "温和", "wēnhé", "lembut / sejuk"),
            MatchPairItem("u250_s1_p1_q3_4", "国旗", "guóqí", "bendera nasional")
        )
    ),
    Exercise(
        id = "u250_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perdamaian",
        sentenceWithBlank = "和平 (________)",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        correctAnswer = "heping",
        keyboardKeys = listOf("h", "e", "p", "i", "n", "g", "a", "o", "u", "b", "d", "j"),
        audioToSpeak = "和平"
    ),
    Exercise(
        id = "u250_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harmonis",
        sentenceWithBlank = "和谐 (________)",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        correctAnswer = "hexie",
        keyboardKeys = listOf("h", "e", "x", "i", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "和谐"
    ),
    Exercise(
        id = "u250_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 珍惜 来之不易 的 和平 幸福 生活",
        targetPinyin = "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó",
        targetTranslation = "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.",
        options = listOf(
            "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.",
        audioToSpeak = "我们珍惜来之不易的和平幸福生活。"
    ),
    Exercise(
        id = "u250_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "邻里 之间 互相 帮助 社区 气氛 非常 和谐",
        targetPinyin = "Línlǐ zhījiān hùxiāng bāngzhù shèqū qìfēn fēicháng héxié",
        targetTranslation = "Tetangga saling membantu sehingga suasana lingkungan sangat harmonis.",
        options = listOf(
            "Tetangga saling membantu sehingga suasana lingkungan sangat harmonis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tetangga saling membantu sehingga suasana lingkungan sangat harmonis.",
        audioToSpeak = "邻里之间互相帮助社区气氛非常和谐。"
    ),
    Exercise(
        id = "u250_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 珍惜 来之不易 的 和平 幸福 生活",
        targetPinyin = "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó",
        targetTranslation = "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.",
        sentenceWithBlank = "Arti dari 「和平」 adalah ________.",
        options = listOf("lembut", "harmonis", "bendera nasional", "perdamaian"),
        correctAnswer = "perdamaian",
        audioToSpeak = "我们珍惜来之不易的和平幸福生活。"
    ),
    Exercise(
        id = "u250_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.",
        targetHanzi = "我们 珍惜 来之不易 的 和平 幸福 生活",
        targetPinyin = "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó",
        wordChips = listOf("我们:Wǒmen", "来之不易:láizhībúyì", "生活:shēnghuó", "珍惜:zhēnxī", "的:de", "和平:hépíng", "幸福:xìngfú"),
        correctAnswer = "我们,珍惜,来之不易,的,和平,幸福,生活",
        illustrationRes = 0,
        audioToSpeak = "我们珍惜来之不易的和平幸福生活。"
    ),
    Exercise(
        id = "u250_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tetangga saling membantu sehingga suasana lingkungan sangat harmonis.",
        targetHanzi = "邻里 之间 互相 帮助 社区 气氛 非常 和谐",
        targetPinyin = "Línlǐ zhījiān hùxiāng bāngzhù shèqū qìfēn fēicháng héxié",
        wordChips = listOf("之间:zhījiān", "非常:fēicháng", "社区:shèqū", "互相:hùxiāng", "气氛:qìfēn", "帮助:bāngzhù", "和谐:héxié", "邻里:Línlǐ"),
        correctAnswer = "邻里,之间,互相,帮助,社区,气氛,非常,和谐",
        audioToSpeak = "邻里之间互相帮助社区气氛非常和谐。"
    )
)

val bab250Stage1Part2Exercises = listOf(
    Exercise(
        id = "u250_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s1_p2_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u250_s1_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u250_s1_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u250_s1_p2_p1_1", "harmonis", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u250_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温和",
        targetPinyin = "wēnhé",
        targetTranslation = "lembut / sejuk",
        correctAnswer = "lembut / sejuk",
        audioToSpeak = "温和",
        pictureOptions = listOf(
            PictureOption("u250_s1_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u250_s1_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u250_s1_p2_p2_1", "lembut / sejuk", "", R.drawable.art_weather_cold, true),
            PictureOption("u250_s1_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u250_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s1_p2_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u250_s1_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u250_s1_p2_q3_pc1_opt2", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s1_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u250_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国旗",
        targetPinyin = "guóqí",
        targetTranslation = "bendera nasional",
        correctAnswer = "bendera nasional",
        audioToSpeak = "国旗",
        pictureOptions = listOf(
            PictureOption("u250_s1_p2_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u250_s1_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u250_s1_p2_q3_pc2_opt2", "bendera nasional", "", R.drawable.art_food_rice, true),
            PictureOption("u250_s1_p2_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u250_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s1_p2_q3_1", "和谐", "héxié", "harmonis"),
            MatchPairItem("u250_s1_p2_q3_2", "温和", "wēnhé", "lembut / sejuk"),
            MatchPairItem("u250_s1_p2_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s1_p2_q3_4", "国旗", "guóqí", "bendera nasional")
        )
    ),
    Exercise(
        id = "u250_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harmonis",
        sentenceWithBlank = "和谐 (________)",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        correctAnswer = "hexie",
        keyboardKeys = listOf("h", "e", "x", "i", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "和谐"
    ),
    Exercise(
        id = "u250_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembut / sejuk",
        sentenceWithBlank = "温和 (________)",
        targetHanzi = "温和",
        targetPinyin = "wēnhé",
        correctAnswer = "wenhe",
        keyboardKeys = listOf("w", "e", "n", "h", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "温和"
    ),
    Exercise(
        id = "u250_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 四季 气候 温和 非常 适合 居住",
        targetPinyin = "Zhèlǐ sìjì qìhòu wēnhé fēicháng shìhé jūzhù",
        targetTranslation = "Iklim empat musim di sini sejuk dan sangat cocok untuk ditinggali.",
        options = listOf(
            "Iklim empat musim di sini sejuk dan sangat cocok untuk ditinggali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Iklim empat musim di sini sejuk dan sangat cocok untuk ditinggali.",
        audioToSpeak = "这里四季气候温和非常适合居住。"
    ),
    Exercise(
        id = "u250_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王老师 脾气 温和 从来 不 对 学生 发火",
        targetPinyin = "Wánglǎoshī píqi wēnhé cónglái bù duì xuésheng fāhuǒ",
        targetTranslation = "Guru Wang bertutur lembut dan tidak pernah marah pada murid.",
        options = listOf(
            "Guru Wang bertutur lembut dan tidak pernah marah pada murid.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru Wang bertutur lembut dan tidak pernah marah pada murid.",
        audioToSpeak = "王老师脾气温和从来不对学生发火。"
    ),
    Exercise(
        id = "u250_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这里 四季 气候 温和 非常 适合 居住",
        targetPinyin = "Zhèlǐ sìjì qìhòu wēnhé fēicháng shìhé jūzhù",
        targetTranslation = "Iklim empat musim di sini sejuk dan sangat cocok untuk ditinggali.",
        sentenceWithBlank = "Arti dari 「和谐」 adalah ________.",
        options = listOf("bendera nasional", "harmonis", "lembut", "perdamaian"),
        correctAnswer = "harmonis",
        audioToSpeak = "这里四季气候温和非常适合居住。"
    ),
    Exercise(
        id = "u250_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Iklim empat musim di sini sejuk dan sangat cocok untuk ditinggali.",
        targetHanzi = "这里 四季 气候 温和 非常 适合 居住",
        targetPinyin = "Zhèlǐ sìjì qìhòu wēnhé fēicháng shìhé jūzhù",
        wordChips = listOf("非常:fēicháng", "这里:Zhèlǐ", "居住:jūzhù", "四季:sìjì", "温和:wēnhé", "气候:qìhòu", "适合:shìhé"),
        correctAnswer = "这里,四季,气候,温和,非常,适合,居住",
        illustrationRes = 0,
        audioToSpeak = "这里四季气候温和非常适合居住。"
    ),
    Exercise(
        id = "u250_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru Wang bertutur lembut dan tidak pernah marah pada murid.",
        targetHanzi = "王老师 脾气 温和 从来 不 对 学生 发火",
        targetPinyin = "Wánglǎoshī píqi wēnhé cónglái bù duì xuésheng fāhuǒ",
        wordChips = listOf("发火:fāhuǒ", "从来:cónglái", "对:duì", "王老师:Wánglǎoshī", "不:bù", "学生:xuésheng", "脾气:píqi", "温和:wēnhé"),
        correctAnswer = "王老师,脾气,温和,从来,不,对,学生,发火",
        audioToSpeak = "王老师脾气温和从来不对学生发火。"
    )
)
