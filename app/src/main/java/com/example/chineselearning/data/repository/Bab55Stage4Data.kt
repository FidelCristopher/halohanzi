package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 55 - Stage 4: Hari Biasa, Sering Kali & Sering
 * Kosakata: 平时 (píngshí), 常常 (chángcháng), 常 (cháng)
 */

val bab55Stage4Part1Exercises = listOf(
    Exercise(
        id = "u55_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "平时我喜欢自己做晚饭",
        targetPinyin = "Píngshíwǒ xǐhuan zìjǐ zuò wǎnfàn",
        targetTranslation = "Hari-hari biasa saya suka memasak makan malam sendiri.",
        dialogueSpeakerText = "周末我常常去图书馆看书",
        dialogueSpeakerPinyin = "Zhōumòwǒ chángcháng qù túshūguǎn kànshū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "晚饭:wǎnfàn", "平时我:Píngshíwǒ", "自己:zìjǐ", "做:zuò"),
        correctAnswer = "平时我,喜欢,自己,做,晚饭",
        audioToSpeak = "平时我喜欢自己做晚饭。"
    ),
    Exercise(
        id = "u55_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我常常去图书馆看书",
        targetPinyin = "Zhōumòwǒ chángcháng qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan saya sering kali pergi ke perpustakaan membaca.",
        dialogueSpeakerText = "平时我喜欢自己做晚饭",
        dialogueSpeakerPinyin = "Píngshíwǒ xǐhuan zìjǐ zuò wǎnfàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("常常:chángcháng", "看书:kànshū", "图书馆:túshūguǎn", "去:qù", "周末我:Zhōumòwǒ"),
        correctAnswer = "周末我,常常,去,图书馆,看书",
        audioToSpeak = "周末我常常去图书馆看书。"
    ),
    Exercise(
        id = "u55_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "平时我喜欢自己做晚饭",
        targetPinyin = "Píngshíwǒ xǐhuan zìjǐ zuò wǎnfàn",
        targetTranslation = "Hari-hari biasa saya suka memasak makan malam sendiri.",
        sentenceWithBlank = "____ 喜欢 自己 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("平时我:Píngshíwǒ", "晚饭:wǎnfàn", "喜欢:xǐhuan", "自己:zìjǐ"),
        correctAnswer = "平时我,晚饭",
        audioToSpeak = "平时我喜欢自己做晚饭。"
    ),
    Exercise(
        id = "u55_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我常常去图书馆看书",
        targetPinyin = "Zhōumòwǒ chángcháng qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan saya sering kali pergi ke perpustakaan membaca.",
        sentenceWithBlank = "____ 常常 去 图书馆 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末我:Zhōumòwǒ", "看书:kànshū", "常常:chángcháng", "图书馆:túshūguǎn"),
        correctAnswer = "周末我,看书",
        audioToSpeak = "周末我常常去图书馆看书。"
    ),
    Exercise(
        id = "u55_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平时",
        targetPinyin = "píngshí",
        targetTranslation = "hari-hari biasa",
        correctAnswer = "hari-hari biasa",
        audioToSpeak = "平时",
        pictureOptions = listOf(
            PictureOption("u55_s4_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u55_s4_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u55_s4_p1_p1_1", "hari-hari biasa", "", R.drawable.art_cal_today, true),
            PictureOption("u55_s4_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u55_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常常",
        targetPinyin = "chángcháng",
        targetTranslation = "sering kali",
        correctAnswer = "sering kali",
        audioToSpeak = "常常",
        pictureOptions = listOf(
            PictureOption("u55_s4_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u55_s4_p1_p2_1", "sering kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s4_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u55_s4_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u55_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s4_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u55_s4_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u55_s4_p1_q3_pc1_opt2", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s4_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u55_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s4_p1_q3_pc2_opt2", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s4_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u55_s4_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u55_s4_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u55_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s4_p1_q3_1", "平时", "píngshí", "hari-hari biasa"),
            MatchPairItem("u55_s4_p1_q3_2", "常常", "chángcháng", "sering kali"),
            MatchPairItem("u55_s4_p1_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s4_p1_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari-hari biasa",
        sentenceWithBlank = "平时 (________)",
        targetHanzi = "平时",
        targetPinyin = "píngshí",
        correctAnswer = "pingshi",
        keyboardKeys = listOf("p", "i", "n", "g", "s", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "平时"
    ),
    Exercise(
        id = "u55_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering kali",
        sentenceWithBlank = "常常 (________)",
        targetHanzi = "常常",
        targetPinyin = "chángcháng",
        correctAnswer = "changchang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "常常"
    ),
    Exercise(
        id = "u55_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "平时我 喜欢 自己 做 晚饭",
        targetPinyin = "Píngshíwǒ xǐhuan zìjǐ zuò wǎnfàn",
        targetTranslation = "Hari-hari biasa saya suka memasak makan malam sendiri.",
        options = listOf(
            "Hari-hari biasa saya suka memasak makan malam sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari-hari biasa saya suka memasak makan malam sendiri.",
        audioToSpeak = "平时我喜欢自己做晚饭。"
    ),
    Exercise(
        id = "u55_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末我 常常 去 图书馆 看书",
        targetPinyin = "Zhōumòwǒ chángcháng qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan saya sering kali pergi ke perpustakaan membaca.",
        options = listOf(
            "Akhir pekan saya sering kali pergi ke perpustakaan membaca.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya sering kali pergi ke perpustakaan membaca.",
        audioToSpeak = "周末我常常去图书馆看书。"
    ),
    Exercise(
        id = "u55_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "平时我 喜欢 自己 做 晚饭",
        targetPinyin = "Píngshíwǒ xǐhuan zìjǐ zuò wǎnfàn",
        targetTranslation = "Hari-hari biasa saya suka memasak makan malam sendiri.",
        sentenceWithBlank = "________ saya suka memasak makan malam sendiri.",
        options = listOf("hari-hari biasa", "umumnya", "terus-menerus", "utama"),
        correctAnswer = "hari-hari biasa",
        audioToSpeak = "平时我喜欢自己做晚饭。"
    ),
    Exercise(
        id = "u55_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari-hari biasa saya suka memasak makan malam sendiri.",
        targetHanzi = "平时我 喜欢 自己 做 晚饭",
        targetPinyin = "Píngshíwǒ xǐhuan zìjǐ zuò wǎnfàn",
        wordChips = listOf("喜欢:xǐhuan", "晚饭:wǎnfàn", "平时我:Píngshíwǒ", "自己:zìjǐ", "做:zuò"),
        correctAnswer = "平时我,喜欢,自己,做,晚饭",
        illustrationRes = 0,
        audioToSpeak = "平时我喜欢自己做晚饭。"
    ),
    Exercise(
        id = "u55_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya sering kali pergi ke perpustakaan membaca.",
        targetHanzi = "周末我 常常 去 图书馆 看书",
        targetPinyin = "Zhōumòwǒ chángcháng qù túshūguǎn kànshū",
        wordChips = listOf("常常:chángcháng", "看书:kànshū", "图书馆:túshūguǎn", "去:qù", "周末我:Zhōumòwǒ"),
        correctAnswer = "周末我,常常,去,图书馆,看书",
        audioToSpeak = "周末我常常去图书馆看书。"
    )
)

val bab55Stage4Part2Exercises = listOf(
    Exercise(
        id = "u55_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常常",
        targetPinyin = "chángcháng",
        targetTranslation = "sering kali",
        correctAnswer = "sering kali",
        audioToSpeak = "常常",
        pictureOptions = listOf(
            PictureOption("u55_s4_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u55_s4_p2_p1_1", "sering kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s4_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u55_s4_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u55_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常",
        targetPinyin = "cháng",
        targetTranslation = "sering / lazim",
        correctAnswer = "sering / lazim",
        audioToSpeak = "常",
        pictureOptions = listOf(
            PictureOption("u55_s4_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u55_s4_p2_p2_1", "sering / lazim", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s4_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u55_s4_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u55_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s4_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u55_s4_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u55_s4_p2_q3_pc1_opt2", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s4_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u55_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s4_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u55_s4_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u55_s4_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u55_s4_p2_q3_pc2_opt1", "umumnya / biasanya", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u55_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s4_p2_q3_1", "常常", "chángcháng", "sering kali"),
            MatchPairItem("u55_s4_p2_q3_2", "常", "cháng", "sering / lazim"),
            MatchPairItem("u55_s4_p2_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s4_p2_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering kali",
        sentenceWithBlank = "常常 (________)",
        targetHanzi = "常常",
        targetPinyin = "chángcháng",
        correctAnswer = "changchang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "常常"
    ),
    Exercise(
        id = "u55_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering / lazim",
        sentenceWithBlank = "常 (________)",
        targetHanzi = "常",
        targetPinyin = "cháng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "常"
    ),
    Exercise(
        id = "u55_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "平时多 积累日常 表达真正 与人交流 时就会 自然流利",
        targetPinyin = "Píngshíduō jīlěirìcháng biǎodázhēnzhèng yǔrénjiāoliú shíjiùhuì zìránliúlì",
        targetTranslation = "Sehari-hari banyak kumpulkan ungkapan alami, saat benar-benar berbincang langsung lancar.",
        options = listOf(
            "Sehari-hari banyak kumpulkan ungkapan alami, saat benar-benar berbincang langsung lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sehari-hari banyak kumpulkan ungkapan alami, saat benar-benar berbincang langsung lancar.",
        audioToSpeak = "平时多积累日常表达真正与人交流时就会自然流利。"
    ),
    Exercise(
        id = "u55_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们两家 住得很近 节假日 常聚在 一起做 美食",
        targetPinyin = "Tāmenliǎngjiā zhùdehěnjìn jiéjiàrì chángjùzài yìqǐzuò měishí",
        targetTranslation = "Kedua keluarga itu tinggal berdekatan, saat hari libur sering berkumpul memasak bersama.",
        options = listOf(
            "Kedua keluarga itu tinggal berdekatan, saat hari libur sering berkumpul memasak bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedua keluarga itu tinggal berdekatan, saat hari libur sering berkumpul memasak bersama.",
        audioToSpeak = "他们两家住得很近节假日常聚在一起做美食。"
    ),
    Exercise(
        id = "u55_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "平时多 积累日常 表达真正 与人交流 时就会 自然流利",
        targetPinyin = "Píngshíduō jīlěirìcháng biǎodázhēnzhèng yǔrénjiāoliú shíjiùhuì zìránliúlì",
        targetTranslation = "Sehari-hari banyak kumpulkan ungkapan alami, saat benar-benar berbincang langsung lancar.",
        sentenceWithBlank = "Arti dari 「常常」 adalah ________.",
        options = listOf("sering kali", "utama", "terus-menerus", "umumnya"),
        correctAnswer = "sering kali",
        audioToSpeak = "平时多积累日常表达真正与人交流时就会自然流利。"
    ),
    Exercise(
        id = "u55_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sehari-hari banyak kumpulkan ungkapan alami, saat benar-benar berbincang langsung lancar.",
        targetHanzi = "平时多 积累日常 表达真正 与人交流 时就会 自然流利",
        targetPinyin = "Píngshíduō jīlěirìcháng biǎodázhēnzhèng yǔrénjiāoliú shíjiùhuì zìránliúlì",
        wordChips = listOf("时就会:shíjiùhuì", "表达真正:biǎodázhēnzhèng", "积累日常:jīlěirìcháng", "与人交流:yǔrénjiāoliú", "平时多:Píngshíduō", "自然流利:zìránliúlì"),
        correctAnswer = "平时多,积累日常,表达真正,与人交流,时就会,自然流利",
        illustrationRes = 0,
        audioToSpeak = "平时多积累日常表达真正与人交流时就会自然流利。"
    ),
    Exercise(
        id = "u55_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kedua keluarga itu tinggal berdekatan, saat hari libur sering berkumpul memasak bersama.",
        targetHanzi = "他们两家 住得很近 节假日 常聚在 一起做 美食",
        targetPinyin = "Tāmenliǎngjiā zhùdehěnjìn jiéjiàrì chángjùzài yìqǐzuò měishí",
        wordChips = listOf("他们两家:Tāmenliǎngjiā", "住得很近:zhùdehěnjìn", "一起做:yìqǐzuò", "节假日:jiéjiàrì", "常聚在:chángjùzài", "美食:měishí"),
        correctAnswer = "他们两家,住得很近,节假日,常聚在,一起做,美食",
        audioToSpeak = "他们两家住得很近节假日常聚在一起做美食。"
    )
)
