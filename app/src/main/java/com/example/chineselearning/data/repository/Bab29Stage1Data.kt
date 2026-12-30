package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 29 - Stage 1: Karena & Maka
 * Kosakata: 因为 (yīnwèi), 所以 (suǒyǐ)
 */

val bab29Stage1Part1Exercises = listOf(
    Exercise(
        id = "u29_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "因为下雨所以没去",
        targetPinyin = "Yīnwèi xiàyǔ suǒyǐ méi qù",
        targetTranslation = "Karena hujan jadi tidak jadi pergi.",
        dialogueSpeakerText = "所以我们要早点出发",
        dialogueSpeakerPinyin = "Suǒyǐ wǒmen yào zǎodiǎn chūfā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("下雨:xiàyǔ", "因为:Yīnwèi", "没:méi", "去:qù", "所以:suǒyǐ"),
        correctAnswer = "因为,下雨,所以,没,去",
        audioToSpeak = "因为下雨所以没去。"
    ),
    Exercise(
        id = "u29_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "所以我们要早点出发",
        targetPinyin = "Suǒyǐ wǒmen yào zǎodiǎn chūfā",
        targetTranslation = "Jadi kita harus berangkat lebih awal.",
        dialogueSpeakerText = "因为下雨所以没去",
        dialogueSpeakerPinyin = "Yīnwèi xiàyǔ suǒyǐ méi qù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "出发:chūfā", "要:yào", "所以:Suǒyǐ", "早点:zǎodiǎn"),
        correctAnswer = "所以,我们,要,早点,出发",
        audioToSpeak = "所以我们要早点出发。"
    ),
    Exercise(
        id = "u29_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "因为下雨所以没去",
        targetPinyin = "Yīnwèi xiàyǔ suǒyǐ méi qù",
        targetTranslation = "Karena hujan jadi tidak jadi pergi.",
        sentenceWithBlank = "____ 下雨 所以 没 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("因为:Yīnwèi", "去:qù", "下雨:xiàyǔ", "没:méi"),
        correctAnswer = "因为,去",
        audioToSpeak = "因为下雨所以没去。"
    ),
    Exercise(
        id = "u29_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "所以我们要早点出发",
        targetPinyin = "Suǒyǐ wǒmen yào zǎodiǎn chūfā",
        targetTranslation = "Jadi kita harus berangkat lebih awal.",
        sentenceWithBlank = "____ 我们 要 早点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("所以:Suǒyǐ", "出发:chūfā", "我们:wǒmen", "要:yào"),
        correctAnswer = "所以,出发",
        audioToSpeak = "所以我们要早点出发。"
    ),
    Exercise(
        id = "u29_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s1_p1_p1_1", "karena", "", R.drawable.art_two_friends, true),
            PictureOption("u29_s1_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u29_s1_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u29_s1_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u29_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s1_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u29_s1_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u29_s1_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u29_s1_p1_p2_1", "maka / jadi", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u29_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为什么",
        targetPinyin = "wèishénme",
        targetTranslation = "mengapa / kenapa",
        correctAnswer = "mengapa / kenapa",
        audioToSpeak = "为什么",
        pictureOptions = listOf(
            PictureOption("u29_s1_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u29_s1_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u29_s1_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u29_s1_p1_q3_pc1_opt3", "mengapa / kenapa", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u29_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虽然",
        targetPinyin = "suīrán",
        targetTranslation = "meskipun / walaupun",
        correctAnswer = "meskipun / walaupun",
        audioToSpeak = "虽然",
        pictureOptions = listOf(
            PictureOption("u29_s1_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u29_s1_p1_q3_pc2_opt3", "meskipun / walaupun", "", R.drawable.art_edu_study, true),
            PictureOption("u29_s1_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u29_s1_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u29_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s1_p1_q3_1", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s1_p1_q3_2", "所以", "suǒyǐ", "maka / jadi"),
            MatchPairItem("u29_s1_p1_q3_3", "为什么", "wèishénme", "mengapa / kenapa"),
            MatchPairItem("u29_s1_p1_q3_4", "虽然", "suīrán", "meskipun / walaupun")
        )
    ),
    Exercise(
        id = "u29_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karena",
        sentenceWithBlank = "因为 (________)",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        correctAnswer = "yinwei",
        keyboardKeys = listOf("y", "i", "n", "w", "e", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "因为"
    ),
    Exercise(
        id = "u29_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maka / jadi",
        sentenceWithBlank = "所以 (________)",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        correctAnswer = "suoyi",
        keyboardKeys = listOf("s", "u", "o", "y", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "所以"
    ),
    Exercise(
        id = "u29_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 下雨 所以 没 去",
        targetPinyin = "Yīnwèi xiàyǔ suǒyǐ méi qù",
        targetTranslation = "Karena hujan jadi tidak jadi pergi.",
        options = listOf(
            "Karena hujan jadi tidak jadi pergi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena hujan jadi tidak jadi pergi.",
        audioToSpeak = "因为下雨所以没去。"
    ),
    Exercise(
        id = "u29_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "所以 我们 要 早点 出发",
        targetPinyin = "Suǒyǐ wǒmen yào zǎodiǎn chūfā",
        targetTranslation = "Jadi kita harus berangkat lebih awal.",
        options = listOf(
            "Jadi kita harus berangkat lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jadi kita harus berangkat lebih awal.",
        audioToSpeak = "所以我们要早点出发。"
    ),
    Exercise(
        id = "u29_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "因为 下雨 所以 没 去",
        targetPinyin = "Yīnwèi xiàyǔ suǒyǐ méi qù",
        targetTranslation = "Karena hujan jadi tidak jadi pergi.",
        sentenceWithBlank = "________ hujan jadi tidak jadi pergi.",
        options = listOf("karena", "mengapa", "maka", "meskipun"),
        correctAnswer = "karena",
        audioToSpeak = "因为下雨所以没去。"
    ),
    Exercise(
        id = "u29_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena hujan jadi tidak jadi pergi.",
        targetHanzi = "因为 下雨 所以 没 去",
        targetPinyin = "Yīnwèi xiàyǔ suǒyǐ méi qù",
        wordChips = listOf("下雨:xiàyǔ", "因为:Yīnwèi", "没:méi", "去:qù", "所以:suǒyǐ"),
        correctAnswer = "因为,下雨,所以,没,去",
        illustrationRes = 0,
        audioToSpeak = "因为下雨所以没去。"
    ),
    Exercise(
        id = "u29_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jadi kita harus berangkat lebih awal.",
        targetHanzi = "所以 我们 要 早点 出发",
        targetPinyin = "Suǒyǐ wǒmen yào zǎodiǎn chūfā",
        wordChips = listOf("我们:wǒmen", "出发:chūfā", "要:yào", "所以:Suǒyǐ", "早点:zǎodiǎn"),
        correctAnswer = "所以,我们,要,早点,出发",
        audioToSpeak = "所以我们要早点出发。"
    )
)

val bab29Stage1Part2Exercises = listOf(
    Exercise(
        id = "u29_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        targetTranslation = "karena",
        correctAnswer = "karena",
        audioToSpeak = "因为",
        pictureOptions = listOf(
            PictureOption("u29_s1_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u29_s1_p2_p1_1", "karena", "", R.drawable.art_work_clipboard, true),
            PictureOption("u29_s1_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u29_s1_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u29_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        targetTranslation = "maka / jadi",
        correctAnswer = "maka / jadi",
        audioToSpeak = "所以",
        pictureOptions = listOf(
            PictureOption("u29_s1_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u29_s1_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u29_s1_p2_p2_1", "maka / jadi", "", R.drawable.art_edu_study, true),
            PictureOption("u29_s1_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u29_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为什么",
        targetPinyin = "wèishénme",
        targetTranslation = "mengapa / kenapa",
        correctAnswer = "mengapa / kenapa",
        audioToSpeak = "为什么",
        pictureOptions = listOf(
            PictureOption("u29_s1_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u29_s1_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u29_s1_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u29_s1_p2_q3_pc1_opt3", "mengapa / kenapa", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u29_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虽然",
        targetPinyin = "suīrán",
        targetTranslation = "meskipun / walaupun",
        correctAnswer = "meskipun / walaupun",
        audioToSpeak = "虽然",
        pictureOptions = listOf(
            PictureOption("u29_s1_p2_q3_pc2_opt2", "meskipun / walaupun", "", R.drawable.art_edu_study, true),
            PictureOption("u29_s1_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u29_s1_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u29_s1_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u29_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s1_p2_q3_1", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s1_p2_q3_2", "所以", "suǒyǐ", "maka / jadi"),
            MatchPairItem("u29_s1_p2_q3_3", "为什么", "wèishénme", "mengapa / kenapa"),
            MatchPairItem("u29_s1_p2_q3_4", "虽然", "suīrán", "meskipun / walaupun")
        )
    ),
    Exercise(
        id = "u29_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karena",
        sentenceWithBlank = "因为 (________)",
        targetHanzi = "因为",
        targetPinyin = "yīnwèi",
        correctAnswer = "yinwei",
        keyboardKeys = listOf("y", "i", "n", "w", "e", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "因为"
    ),
    Exercise(
        id = "u29_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maka / jadi",
        sentenceWithBlank = "所以 (________)",
        targetHanzi = "所以",
        targetPinyin = "suǒyǐ",
        correctAnswer = "suoyi",
        keyboardKeys = listOf("s", "u", "o", "y", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "所以"
    ),
    Exercise(
        id = "u29_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为坚持 每天练习 所以 中文 进步 很快",
        targetPinyin = "Yīnwèijiānchí měitiānliànxí suǒyǐ Zhōngwén jìnbù hěnkuài",
        targetTranslation = "Karena rutin latihan tiap hari, bahasa Mandarinnya maju pesat.",
        options = listOf(
            "Karena rutin latihan tiap hari, bahasa Mandarinnya maju pesat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena rutin latihan tiap hari, bahasa Mandarinnya maju pesat.",
        audioToSpeak = "因为坚持每天练习所以中文进步很快。"
    ),
    Exercise(
        id = "u29_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 明天有 会议所以 今晚 早点 休息",
        targetPinyin = "Yīnwèi míngtiānyǒu huìyìsuǒyǐ jīnwǎn zǎodiǎn xiūxi",
        targetTranslation = "Karena besok ada rapat, malam ini istirahat lebih awal.",
        options = listOf(
            "Karena besok ada rapat, malam ini istirahat lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena besok ada rapat, malam ini istirahat lebih awal.",
        audioToSpeak = "因为明天有会议所以今晚早点休息。"
    ),
    Exercise(
        id = "u29_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "因为坚持 每天练习 所以 中文 进步 很快",
        targetPinyin = "Yīnwèijiānchí měitiānliànxí suǒyǐ Zhōngwén jìnbù hěnkuài",
        targetTranslation = "Karena rutin latihan tiap hari, bahasa Mandarinnya maju pesat.",
        sentenceWithBlank = "________ rutin latihan tiap hari, bahasa Mandarinnya maju pesat.",
        options = listOf("meskipun", "maka", "mengapa", "karena"),
        correctAnswer = "karena",
        audioToSpeak = "因为坚持每天练习所以中文进步很快。"
    ),
    Exercise(
        id = "u29_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena rutin latihan tiap hari, bahasa Mandarinnya maju pesat.",
        targetHanzi = "因为坚持 每天练习 所以 中文 进步 很快",
        targetPinyin = "Yīnwèijiānchí měitiānliànxí suǒyǐ Zhōngwén jìnbù hěnkuài",
        wordChips = listOf("所以:suǒyǐ", "进步:jìnbù", "很快:hěnkuài", "每天练习:měitiānliànxí", "因为坚持:Yīnwèijiānchí", "中文:Zhōngwén"),
        correctAnswer = "因为坚持,每天练习,所以,中文,进步,很快",
        illustrationRes = 0,
        audioToSpeak = "因为坚持每天练习所以中文进步很快。"
    ),
    Exercise(
        id = "u29_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Karena besok ada rapat, malam ini istirahat lebih awal.",
        targetHanzi = "因为 明天有 会议所以 今晚 早点 休息",
        targetPinyin = "Yīnwèi míngtiānyǒu huìyìsuǒyǐ jīnwǎn zǎodiǎn xiūxi",
        wordChips = listOf("明天有:míngtiānyǒu", "今晚:jīnwǎn", "休息:xiūxi", "会议所以:huìyìsuǒyǐ", "因为:Yīnwèi", "早点:zǎodiǎn"),
        correctAnswer = "因为,明天有,会议所以,今晚,早点,休息",
        audioToSpeak = "因为明天有会议所以今晚早点休息。"
    )
)
