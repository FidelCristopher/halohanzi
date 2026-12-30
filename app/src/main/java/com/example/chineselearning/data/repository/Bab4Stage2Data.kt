package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 2: Minggu & Hari Minggu
 * Kosakata: 星期 (xīngqī), 星期天 (xīngqītiān)
 */

val bab4Stage2Part1Exercises = listOf(
    Exercise(
        id = "u4_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天星期几呀",
        targetPinyin = "Jīntiān xīngqī jǐ ya",
        targetTranslation = "Hari ini hari apa ya?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("呀:ya", "星期:xīngqī", "几:jǐ", "今天:Jīntiān"),
        correctAnswer = "今天,星期,几,呀",
        audioToSpeak = "今天星期几呀。"
    ),
    Exercise(
        id = "u4_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "星期天我休息一天",
        targetPinyin = "Xīngqītiān wǒ xiūxi yìtiān",
        targetTranslation = "Hari Minggu saya istirahat seharian.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "星期天:Xīngqītiān", "休息:xiūxi", "一天:yìtiān"),
        correctAnswer = "星期天,我,休息,一天",
        audioToSpeak = "星期天我休息一天。"
    ),
    Exercise(
        id = "u4_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天星期几呀",
        targetPinyin = "Jīntiān xīngqī jǐ ya",
        targetTranslation = "Hari ini hari apa ya?",
        sentenceWithBlank = "____ 星期 几 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "呀:ya", "星期:xīngqī", "几:jǐ"),
        correctAnswer = "今天,呀",
        audioToSpeak = "今天星期几呀。"
    ),
    Exercise(
        id = "u4_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "星期天我休息一天",
        targetPinyin = "Xīngqītiān wǒ xiūxi yìtiān",
        targetTranslation = "Hari Minggu saya istirahat seharian.",
        sentenceWithBlank = "____ 我 休息 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("星期天:Xīngqītiān", "一天:yìtiān", "我:wǒ", "休息:xiūxi"),
        correctAnswer = "星期天,一天",
        audioToSpeak = "星期天我休息一天。"
    ),
    Exercise(
        id = "u4_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星期",
        targetPinyin = "xīngqī",
        targetTranslation = "pekan / hari",
        correctAnswer = "pekan / hari",
        audioToSpeak = "星期",
        pictureOptions = listOf(
            PictureOption("u4_s2_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u4_s2_p1_p1_1", "pekan / hari", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s2_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u4_s2_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u4_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星期天",
        targetPinyin = "xīngqītiān",
        targetTranslation = "hari Minggu",
        correctAnswer = "hari Minggu",
        audioToSpeak = "星期天",
        pictureOptions = listOf(
            PictureOption("u4_s2_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u4_s2_p1_p2_1", "hari Minggu", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s2_p1_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u4_s2_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u4_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s2_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u4_s2_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u4_s2_p1_q3_pc1_opt3", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s2_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u4_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s2_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u4_s2_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u4_s2_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u4_s2_p1_q3_pc2_opt3", "besok", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s2_p1_q3_1", "星期", "xīngqī", "pekan / hari"),
            MatchPairItem("u4_s2_p1_q3_2", "星期天", "xīngqītiān", "hari Minggu"),
            MatchPairItem("u4_s2_p1_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s2_p1_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekan / hari",
        sentenceWithBlank = "星期 (________)",
        targetHanzi = "星期",
        targetPinyin = "xīngqī",
        correctAnswer = "xingqi",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "星期"
    ),
    Exercise(
        id = "u4_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari Minggu",
        sentenceWithBlank = "星期天 (________)",
        targetHanzi = "星期天",
        targetPinyin = "xīngqītiān",
        correctAnswer = "xingqitian",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "t", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "星期天"
    ),
    Exercise(
        id = "u4_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 星期 几 呀",
        targetPinyin = "Jīntiān xīngqī jǐ ya",
        targetTranslation = "Hari ini hari apa ya?",
        options = listOf(
            "Hari ini hari apa ya?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini hari apa ya?",
        audioToSpeak = "今天星期几呀。"
    ),
    Exercise(
        id = "u4_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "星期天 我 休息 一天",
        targetPinyin = "Xīngqītiān wǒ xiūxi yìtiān",
        targetTranslation = "Hari Minggu saya istirahat seharian.",
        options = listOf(
            "Hari Minggu saya istirahat seharian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari Minggu saya istirahat seharian.",
        audioToSpeak = "星期天我休息一天。"
    ),
    Exercise(
        id = "u4_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 星期 几 呀",
        targetPinyin = "Jīntiān xīngqī jǐ ya",
        targetTranslation = "Hari ini hari apa ya?",
        sentenceWithBlank = "Arti dari 「星期」 adalah ________.",
        options = listOf("besok", "pekan", "kemarin", "hari ini"),
        correctAnswer = "pekan",
        audioToSpeak = "今天星期几呀。"
    ),
    Exercise(
        id = "u4_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini hari apa ya?",
        targetHanzi = "今天 星期 几 呀",
        targetPinyin = "Jīntiān xīngqī jǐ ya",
        wordChips = listOf("呀:ya", "星期:xīngqī", "几:jǐ", "今天:Jīntiān"),
        correctAnswer = "今天,星期,几,呀",
        illustrationRes = 0,
        audioToSpeak = "今天星期几呀。"
    ),
    Exercise(
        id = "u4_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari Minggu saya istirahat seharian.",
        targetHanzi = "星期天 我 休息 一天",
        targetPinyin = "Xīngqītiān wǒ xiūxi yìtiān",
        wordChips = listOf("我:wǒ", "星期天:Xīngqītiān", "休息:xiūxi", "一天:yìtiān"),
        correctAnswer = "星期天,我,休息,一天",
        audioToSpeak = "星期天我休息一天。"
    )
)

val bab4Stage2Part2Exercises = listOf(
    Exercise(
        id = "u4_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星期",
        targetPinyin = "xīngqī",
        targetTranslation = "pekan / hari",
        correctAnswer = "pekan / hari",
        audioToSpeak = "星期",
        pictureOptions = listOf(
            PictureOption("u4_s2_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u4_s2_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u4_s2_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u4_s2_p2_p1_1", "pekan / hari", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星期天",
        targetPinyin = "xīngqītiān",
        targetTranslation = "hari Minggu",
        correctAnswer = "hari Minggu",
        audioToSpeak = "星期天",
        pictureOptions = listOf(
            PictureOption("u4_s2_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u4_s2_p2_p2_1", "hari Minggu", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s2_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u4_s2_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u4_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s2_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u4_s2_p2_q3_pc1_opt2", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s2_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u4_s2_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u4_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s2_p2_q3_pc2_opt3", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s2_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u4_s2_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u4_s2_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u4_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s2_p2_q3_1", "星期", "xīngqī", "pekan / hari"),
            MatchPairItem("u4_s2_p2_q3_2", "星期天", "xīngqītiān", "hari Minggu"),
            MatchPairItem("u4_s2_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s2_p2_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekan / hari",
        sentenceWithBlank = "星期 (________)",
        targetHanzi = "星期",
        targetPinyin = "xīngqī",
        correctAnswer = "xingqi",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "星期"
    ),
    Exercise(
        id = "u4_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari Minggu",
        sentenceWithBlank = "星期天 (________)",
        targetHanzi = "星期天",
        targetPinyin = "xīngqītiān",
        correctAnswer = "xingqitian",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "t", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "星期天"
    ),
    Exercise(
        id = "u4_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下个 星期 三 我们 有 考试",
        targetPinyin = "Xiàgè xīngqī sān wǒmen yǒu kǎoshì",
        targetTranslation = "Hari Rabu pekan depan kami ada ujian.",
        options = listOf(
            "Hari Rabu pekan depan kami ada ujian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari Rabu pekan depan kami ada ujian.",
        audioToSpeak = "下个星期三我们有考试。"
    ),
    Exercise(
        id = "u4_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "星期天 我 想 去 公园 散步",
        targetPinyin = "Xīngqītiān wǒ xiǎng qù gōngyuán sànbù",
        targetTranslation = "Hari Minggu saya ingin jalan santai di taman.",
        options = listOf(
            "Hari Minggu saya ingin jalan santai di taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari Minggu saya ingin jalan santai di taman.",
        audioToSpeak = "星期天我想去公园散步。"
    ),
    Exercise(
        id = "u4_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下个 星期 三 我们 有 考试",
        targetPinyin = "Xiàgè xīngqī sān wǒmen yǒu kǎoshì",
        targetTranslation = "Hari Rabu pekan depan kami ada ujian.",
        sentenceWithBlank = "Hari Rabu ________ depan kami ada ujian.",
        options = listOf("kemarin", "besok", "hari ini", "pekan"),
        correctAnswer = "pekan",
        audioToSpeak = "下个星期三我们有考试。"
    ),
    Exercise(
        id = "u4_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari Rabu pekan depan kami ada ujian.",
        targetHanzi = "下个 星期 三 我们 有 考试",
        targetPinyin = "Xiàgè xīngqī sān wǒmen yǒu kǎoshì",
        wordChips = listOf("考试:kǎoshì", "三:sān", "下个:Xiàgè", "我们:wǒmen", "星期:xīngqī", "有:yǒu"),
        correctAnswer = "下个,星期,三,我们,有,考试",
        illustrationRes = 0,
        audioToSpeak = "下个星期三我们有考试。"
    ),
    Exercise(
        id = "u4_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari Minggu saya ingin jalan santai di taman.",
        targetHanzi = "星期天 我 想 去 公园 散步",
        targetPinyin = "Xīngqītiān wǒ xiǎng qù gōngyuán sànbù",
        wordChips = listOf("我:wǒ", "公园:gōngyuán", "散步:sànbù", "星期天:Xīngqītiān", "去:qù", "想:xiǎng"),
        correctAnswer = "星期天,我,想,去,公园,散步",
        audioToSpeak = "星期天我想去公园散步。"
    )
)
