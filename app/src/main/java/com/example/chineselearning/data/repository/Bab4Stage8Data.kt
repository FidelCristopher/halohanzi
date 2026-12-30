package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 8: Bertemu & Sampai Jumpa
 * Kosakata: 见 (jiàn), 再见 (zàijiàn)
 */

val bab4Stage8Part1Exercises = listOf(
    Exercise(
        id = "u4_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下午三点见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("见:jiàn", "点:diǎn", "下午:Xiàwǔ", "三:sān"),
        correctAnswer = "下午,三,点,见",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u4_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "朋友们明天再见",
        targetPinyin = "Péngyou men míngtiān zàijiàn",
        targetTranslation = "Teman-teman, sampai jumpa besok.",
        dialogueSpeakerText = "时间不早了，我先走了。",
        dialogueSpeakerPinyin = "Shíjiān bù zǎo le, wǒ xiān zǒu le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("再见:zàijiàn", "们:men", "明天:míngtiān", "朋友:Péngyou"),
        correctAnswer = "朋友,们,明天,再见",
        audioToSpeak = "朋友们明天再见。"
    ),
    Exercise(
        id = "u4_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下午三点见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        sentenceWithBlank = "____ 三 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下午:Xiàwǔ", "见:jiàn", "点:diǎn", "三:sān"),
        correctAnswer = "下午,见",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u4_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "朋友们明天再见",
        targetPinyin = "Péngyou men míngtiān zàijiàn",
        targetTranslation = "Teman-teman, sampai jumpa besok.",
        sentenceWithBlank = "____ 们 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("朋友:Péngyou", "再见:zàijiàn", "们:men", "明天:míngtiān"),
        correctAnswer = "朋友,再见",
        audioToSpeak = "朋友们明天再见。"
    ),
    Exercise(
        id = "u4_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "见",
        targetPinyin = "jiàn",
        targetTranslation = "bertemu",
        correctAnswer = "bertemu",
        audioToSpeak = "见",
        pictureOptions = listOf(
            PictureOption("u4_s8_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u4_s8_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u4_s8_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u4_s8_p1_p1_1", "bertemu", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u4_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        targetTranslation = "sampai jumpa",
        correctAnswer = "sampai jumpa",
        audioToSpeak = "再见",
        pictureOptions = listOf(
            PictureOption("u4_s8_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u4_s8_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u4_s8_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u4_s8_p1_p2_1", "sampai jumpa", "", R.drawable.art_etq_bow, true)
        )
    ),
    Exercise(
        id = "u4_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s8_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u4_s8_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u4_s8_p1_q3_pc1_opt1", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s8_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u4_s8_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s8_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u4_s8_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u4_s8_p1_q3_pc2_opt3", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s8_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u4_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s8_p1_q3_1", "见", "jiàn", "bertemu"),
            MatchPairItem("u4_s8_p1_q3_2", "再见", "zàijiàn", "sampai jumpa"),
            MatchPairItem("u4_s8_p1_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s8_p1_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu",
        sentenceWithBlank = "见 (________)",
        targetHanzi = "见",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "见"
    ),
    Exercise(
        id = "u4_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai jumpa",
        sentenceWithBlank = "再见 (________)",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "再见"
    ),
    Exercise(
        id = "u4_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        options = listOf(
            "Sampai jumpa pukul tiga sore.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sampai jumpa pukul tiga sore.",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u4_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 们 明天 再见",
        targetPinyin = "Péngyou men míngtiān zàijiàn",
        targetTranslation = "Teman-teman, sampai jumpa besok.",
        options = listOf(
            "Teman-teman, sampai jumpa besok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman-teman, sampai jumpa besok.",
        audioToSpeak = "朋友们明天再见。"
    ),
    Exercise(
        id = "u4_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        sentenceWithBlank = "Arti dari 「见」 adalah ________.",
        options = listOf("besok", "hari ini", "kemarin", "bertemu"),
        correctAnswer = "bertemu",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u4_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        wordChips = listOf("见:jiàn", "点:diǎn", "下午:Xiàwǔ", "三:sān"),
        correctAnswer = "下午,三,点,见",
        illustrationRes = 0,
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u4_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teman-teman, sampai jumpa besok.",
        targetHanzi = "朋友 们 明天 再见",
        targetPinyin = "Péngyou men míngtiān zàijiàn",
        wordChips = listOf("再见:zàijiàn", "们:men", "明天:míngtiān", "朋友:Péngyou"),
        correctAnswer = "朋友,们,明天,再见",
        audioToSpeak = "朋友们明天再见。"
    )
)

val bab4Stage8Part2Exercises = listOf(
    Exercise(
        id = "u4_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "见",
        targetPinyin = "jiàn",
        targetTranslation = "bertemu",
        correctAnswer = "bertemu",
        audioToSpeak = "见",
        pictureOptions = listOf(
            PictureOption("u4_s8_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u4_s8_p2_p1_1", "bertemu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u4_s8_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u4_s8_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u4_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        targetTranslation = "sampai jumpa",
        correctAnswer = "sampai jumpa",
        audioToSpeak = "再见",
        pictureOptions = listOf(
            PictureOption("u4_s8_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u4_s8_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u4_s8_p2_p2_1", "sampai jumpa", "", R.drawable.art_etq_bow, true),
            PictureOption("u4_s8_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u4_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s8_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u4_s8_p2_q3_pc1_opt1", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s8_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u4_s8_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u4_s8_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s8_p2_q3_pc2_opt2", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s8_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u4_s8_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u4_s8_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u4_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s8_p2_q3_1", "见", "jiàn", "bertemu"),
            MatchPairItem("u4_s8_p2_q3_2", "再见", "zàijiàn", "sampai jumpa"),
            MatchPairItem("u4_s8_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s8_p2_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu",
        sentenceWithBlank = "见 (________)",
        targetHanzi = "见",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "见"
    ),
    Exercise(
        id = "u4_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai jumpa",
        sentenceWithBlank = "再见 (________)",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "再见"
    ),
    Exercise(
        id = "u4_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 明天 早上 在 校门口 见",
        targetPinyin = "Wǒmen míngtiān zǎoshang zài xiàoménkǒu jiàn",
        targetTranslation = "Besok pagi kita bertemu di depan gerbang sekolah.",
        options = listOf(
            "Besok pagi kita bertemu di depan gerbang sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok pagi kita bertemu di depan gerbang sekolah.",
        audioToSpeak = "我们明天早上在校门口见。"
    ),
    Exercise(
        id = "u4_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 不早 了 咱们 明天 再见",
        targetPinyin = "Shíjiān bùzǎo le zánmen míngtiān zàijiàn",
        targetTranslation = "Hari sudah larut, sampai jumpa besok ya.",
        options = listOf(
            "Hari sudah larut, sampai jumpa besok ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari sudah larut, sampai jumpa besok ya.",
        audioToSpeak = "时间不早了咱们明天再见。"
    ),
    Exercise(
        id = "u4_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 明天 早上 在 校门口 见",
        targetPinyin = "Wǒmen míngtiān zǎoshang zài xiàoménkǒu jiàn",
        targetTranslation = "Besok pagi kita bertemu di depan gerbang sekolah.",
        sentenceWithBlank = "Besok pagi kita ________ di depan gerbang sekolah.",
        options = listOf("besok", "bertemu", "kemarin", "hari ini"),
        correctAnswer = "bertemu",
        audioToSpeak = "我们明天早上在校门口见。"
    ),
    Exercise(
        id = "u4_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi kita bertemu di depan gerbang sekolah.",
        targetHanzi = "我们 明天 早上 在 校门口 见",
        targetPinyin = "Wǒmen míngtiān zǎoshang zài xiàoménkǒu jiàn",
        wordChips = listOf("早上:zǎoshang", "明天:míngtiān", "校门口:xiàoménkǒu", "我们:Wǒmen", "见:jiàn", "在:zài"),
        correctAnswer = "我们,明天,早上,在,校门口,见",
        illustrationRes = 0,
        audioToSpeak = "我们明天早上在校门口见。"
    ),
    Exercise(
        id = "u4_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari sudah larut, sampai jumpa besok ya.",
        targetHanzi = "时间 不早 了 咱们 明天 再见",
        targetPinyin = "Shíjiān bùzǎo le zánmen míngtiān zàijiàn",
        wordChips = listOf("咱们:zánmen", "了:le", "明天:míngtiān", "时间:Shíjiān", "再见:zàijiàn", "不早:bùzǎo"),
        correctAnswer = "时间,不早,了,咱们,明天,再见",
        audioToSpeak = "时间不早了咱们明天再见。"
    )
)
