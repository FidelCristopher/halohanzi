package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 29 - Stage 2: Mengapa & Meskipun
 * Kosakata: 为什么 (wèishénme), 虽然 (suīrán)
 */

val bab29Stage2Part1Exercises = listOf(
    Exercise(
        id = "u29_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你为什么喜欢中文",
        targetPinyin = "Nǐ wèishénme xǐhuan Zhōngwén",
        targetTranslation = "Mengapa kamu suka bahasa Mandarin?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "为什么:wèishénme", "中文:Zhōngwén", "喜欢:xǐhuan"),
        correctAnswer = "你,为什么,喜欢,中文",
        audioToSpeak = "你为什么喜欢中文。"
    ),
    Exercise(
        id = "u29_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "虽然很累但是开心",
        targetPinyin = "Suīrán hěn lèi dànshì kāixīn",
        targetTranslation = "Meskipun lelah tetapi senang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("虽然:Suīrán", "但是:dànshì", "累:lèi", "很:hěn", "开心:kāixīn"),
        correctAnswer = "虽然,很,累,但是,开心",
        audioToSpeak = "虽然很累但是开心。"
    ),
    Exercise(
        id = "u29_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你为什么喜欢中文",
        targetPinyin = "Nǐ wèishénme xǐhuan Zhōngwén",
        targetTranslation = "Mengapa kamu suka bahasa Mandarin?",
        sentenceWithBlank = "____ 为什么 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "中文:Zhōngwén", "为什么:wèishénme", "喜欢:xǐhuan"),
        correctAnswer = "你,中文",
        audioToSpeak = "你为什么喜欢中文。"
    ),
    Exercise(
        id = "u29_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "虽然很累但是开心",
        targetPinyin = "Suīrán hěn lèi dànshì kāixīn",
        targetTranslation = "Meskipun lelah tetapi senang.",
        sentenceWithBlank = "____ 很 累 但是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("虽然:Suīrán", "开心:kāixīn", "但是:dànshì", "累:lèi"),
        correctAnswer = "虽然,开心",
        audioToSpeak = "虽然很累但是开心。"
    ),
    Exercise(
        id = "u29_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为什么",
        targetPinyin = "wèishénme",
        targetTranslation = "mengapa / kenapa",
        correctAnswer = "mengapa / kenapa",
        audioToSpeak = "为什么",
        pictureOptions = listOf(
            PictureOption("u29_s2_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u29_s2_p1_p1_1", "mengapa / kenapa", "", R.drawable.art_log_question, true),
            PictureOption("u29_s2_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u29_s2_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u29_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虽然",
        targetPinyin = "suīrán",
        targetTranslation = "meskipun / walaupun",
        correctAnswer = "meskipun / walaupun",
        audioToSpeak = "虽然",
        pictureOptions = listOf(
            PictureOption("u29_s2_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u29_s2_p1_p2_1", "meskipun / walaupun", "", R.drawable.art_edu_study, true),
            PictureOption("u29_s2_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u29_s2_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u29_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s2_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u29_s2_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u29_s2_p1_q3_pc1_opt4", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s2_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u29_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s2_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u29_s2_p1_q3_pc2_opt3", "maka / jadi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u29_s2_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u29_s2_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u29_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s2_p1_q3_1", "为什么", "wèishénme", "mengapa / kenapa"),
            MatchPairItem("u29_s2_p1_q3_2", "虽然", "suīrán", "meskipun / walaupun"),
            MatchPairItem("u29_s2_p1_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s2_p1_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapa / kenapa",
        sentenceWithBlank = "为什么 (________)",
        targetHanzi = "为什么",
        targetPinyin = "wèishénme",
        correctAnswer = "weishenme",
        keyboardKeys = listOf("w", "e", "i", "s", "h", "n", "m", "a", "o", "u", "b", "d"),
        audioToSpeak = "为什么"
    ),
    Exercise(
        id = "u29_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meskipun / walaupun",
        sentenceWithBlank = "虽然 (________)",
        targetHanzi = "虽然",
        targetPinyin = "suīrán",
        correctAnswer = "suiran",
        keyboardKeys = listOf("s", "u", "i", "r", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "虽然"
    ),
    Exercise(
        id = "u29_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 为什么 喜欢 中文",
        targetPinyin = "Nǐ wèishénme xǐhuan Zhōngwén",
        targetTranslation = "Mengapa kamu suka bahasa Mandarin?",
        options = listOf(
            "Mengapa kamu suka bahasa Mandarin?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengapa kamu suka bahasa Mandarin?",
        audioToSpeak = "你为什么喜欢中文。"
    ),
    Exercise(
        id = "u29_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 很 累 但是 开心",
        targetPinyin = "Suīrán hěn lèi dànshì kāixīn",
        targetTranslation = "Meskipun lelah tetapi senang.",
        options = listOf(
            "Meskipun lelah tetapi senang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meskipun lelah tetapi senang.",
        audioToSpeak = "虽然很累但是开心。"
    ),
    Exercise(
        id = "u29_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 为什么 喜欢 中文",
        targetPinyin = "Nǐ wèishénme xǐhuan Zhōngwén",
        targetTranslation = "Mengapa kamu suka bahasa Mandarin?",
        sentenceWithBlank = "________ kamu suka bahasa Mandarin?",
        options = listOf("maka", "mengapa", "karena", "meskipun"),
        correctAnswer = "mengapa",
        audioToSpeak = "你为什么喜欢中文。"
    ),
    Exercise(
        id = "u29_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengapa kamu suka bahasa Mandarin?",
        targetHanzi = "你 为什么 喜欢 中文",
        targetPinyin = "Nǐ wèishénme xǐhuan Zhōngwén",
        wordChips = listOf("你:Nǐ", "为什么:wèishénme", "中文:Zhōngwén", "喜欢:xǐhuan"),
        correctAnswer = "你,为什么,喜欢,中文",
        illustrationRes = 0,
        audioToSpeak = "你为什么喜欢中文。"
    ),
    Exercise(
        id = "u29_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meskipun lelah tetapi senang.",
        targetHanzi = "虽然 很 累 但是 开心",
        targetPinyin = "Suīrán hěn lèi dànshì kāixīn",
        wordChips = listOf("虽然:Suīrán", "但是:dànshì", "累:lèi", "很:hěn", "开心:kāixīn"),
        correctAnswer = "虽然,很,累,但是,开心",
        audioToSpeak = "虽然很累但是开心。"
    )
)

val bab29Stage2Part2Exercises = listOf(
    Exercise(
        id = "u29_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为什么",
        targetPinyin = "wèishénme",
        targetTranslation = "mengapa / kenapa",
        correctAnswer = "mengapa / kenapa",
        audioToSpeak = "为什么",
        pictureOptions = listOf(
            PictureOption("u29_s2_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u29_s2_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u29_s2_p2_p1_1", "mengapa / kenapa", "", R.drawable.art_log_question, true),
            PictureOption("u29_s2_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u29_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虽然",
        targetPinyin = "suīrán",
        targetTranslation = "meskipun / walaupun",
        correctAnswer = "meskipun / walaupun",
        audioToSpeak = "虽然",
        pictureOptions = listOf(
            PictureOption("u29_s2_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u29_s2_p2_p2_1", "meskipun / walaupun", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s2_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u29_s2_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u29_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s2_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u29_s2_p2_q3_pc1_opt1", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s2_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u29_s2_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u29_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s2_p2_q3_pc2_opt1", "maka / jadi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u29_s2_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u29_s2_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u29_s2_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u29_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s2_p2_q3_1", "为什么", "wèishénme", "mengapa / kenapa"),
            MatchPairItem("u29_s2_p2_q3_2", "虽然", "suīrán", "meskipun / walaupun"),
            MatchPairItem("u29_s2_p2_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s2_p2_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapa / kenapa",
        sentenceWithBlank = "为什么 (________)",
        targetHanzi = "为什么",
        targetPinyin = "wèishénme",
        correctAnswer = "weishenme",
        keyboardKeys = listOf("w", "e", "i", "s", "h", "n", "m", "a", "o", "u", "b", "d"),
        audioToSpeak = "为什么"
    ),
    Exercise(
        id = "u29_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meskipun / walaupun",
        sentenceWithBlank = "虽然 (________)",
        targetHanzi = "虽然",
        targetPinyin = "suīrán",
        correctAnswer = "suiran",
        keyboardKeys = listOf("s", "u", "i", "r", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "虽然"
    ),
    Exercise(
        id = "u29_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 今天 路上 为什么 这么 堵车",
        targetPinyin = "Qǐngwèn jīntiān lùshàng wèishénme zhème dǔchē",
        targetTranslation = "Permisi, kenapa hari ini jalanan macet sekali?",
        options = listOf(
            "Permisi, kenapa hari ini jalanan macet sekali?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, kenapa hari ini jalanan macet sekali?",
        audioToSpeak = "请问今天路上为什么这么堵车。"
    ),
    Exercise(
        id = "u29_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 天气 有点儿 热但 公园里 很凉快",
        targetPinyin = "Suīrán tiānqì yǒudiǎnr rèdàn gōngyuánlǐ hěnliángkuai",
        targetTranslation = "Meskipun cuaca agak panas, di dalam taman cukup sejuk.",
        options = listOf(
            "Meskipun cuaca agak panas, di dalam taman cukup sejuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meskipun cuaca agak panas, di dalam taman cukup sejuk.",
        audioToSpeak = "虽然天气有点儿热但公园里很凉快。"
    ),
    Exercise(
        id = "u29_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问 今天 路上 为什么 这么 堵车",
        targetPinyin = "Qǐngwèn jīntiān lùshàng wèishénme zhème dǔchē",
        targetTranslation = "Permisi, kenapa hari ini jalanan macet sekali?",
        sentenceWithBlank = "Arti dari 「为什么」 adalah ________.",
        options = listOf("mengapa", "meskipun", "maka", "karena"),
        correctAnswer = "mengapa",
        audioToSpeak = "请问今天路上为什么这么堵车。"
    ),
    Exercise(
        id = "u29_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, kenapa hari ini jalanan macet sekali?",
        targetHanzi = "请问 今天 路上 为什么 这么 堵车",
        targetPinyin = "Qǐngwèn jīntiān lùshàng wèishénme zhème dǔchē",
        wordChips = listOf("路上:lùshàng", "这么:zhème", "堵车:dǔchē", "今天:jīntiān", "为什么:wèishénme", "请问:Qǐngwèn"),
        correctAnswer = "请问,今天,路上,为什么,这么,堵车",
        illustrationRes = 0,
        audioToSpeak = "请问今天路上为什么这么堵车。"
    ),
    Exercise(
        id = "u29_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meskipun cuaca agak panas, di dalam taman cukup sejuk.",
        targetHanzi = "虽然 天气 有点儿 热但 公园里 很凉快",
        targetPinyin = "Suīrán tiānqì yǒudiǎnr rèdàn gōngyuánlǐ hěnliángkuai",
        wordChips = listOf("虽然:Suīrán", "有点儿:yǒudiǎnr", "很凉快:hěnliángkuai", "公园里:gōngyuánlǐ", "热但:rèdàn", "天气:tiānqì"),
        correctAnswer = "虽然,天气,有点儿,热但,公园里,很凉快",
        audioToSpeak = "虽然天气有点儿热但公园里很凉快。"
    )
)
