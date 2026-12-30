package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 55 - Stage 5: Barulah, Lagi & Terlebih Dahulu
 * Kosakata: 才 (cái), 又 (yòu), 先 (xiān)
 */

val bab55Stage5Part1Exercises = listOf(
    Exercise(
        id = "u55_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请先坐下喝口热茶吧",
        targetPinyin = "Qǐngxiān zuòxià hēkǒu rèchá ba",
        targetTranslation = "Silakan duduk dulu minum seteguk teh hangat.",
        dialogueSpeakerText = "雨停了太阳又出来了",
        dialogueSpeakerPinyin = "Yǔtíngle tàiyáng yòu chūlái le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请先:Qǐngxiān", "坐下:zuòxià", "热茶:rèchá", "吧:ba", "喝口:hēkǒu"),
        correctAnswer = "请先,坐下,喝口,热茶,吧",
        audioToSpeak = "请先坐下喝口热茶吧。"
    ),
    Exercise(
        id = "u55_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雨停了太阳又出来了",
        targetPinyin = "Yǔtíngle tàiyáng yòu chūlái le",
        targetTranslation = "Hujan reda, matahari muncul lagi.",
        dialogueSpeakerText = "请先坐下喝口热茶吧",
        dialogueSpeakerPinyin = "Qǐngxiān zuòxià hēkǒu rèchá ba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("雨停了:Yǔtíngle", "又:yòu", "了:le", "太阳:tàiyáng", "出来:chūlái"),
        correctAnswer = "雨停了,太阳,又,出来,了",
        audioToSpeak = "雨停了太阳又出来了。"
    ),
    Exercise(
        id = "u55_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请先坐下喝口热茶吧",
        targetPinyin = "Qǐngxiān zuòxià hēkǒu rèchá ba",
        targetTranslation = "Silakan duduk dulu minum seteguk teh hangat.",
        sentenceWithBlank = "____ 坐下 喝口 热茶 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请先:Qǐngxiān", "吧:ba", "坐下:zuòxià", "热茶:rèchá"),
        correctAnswer = "请先,吧",
        audioToSpeak = "请先坐下喝口热茶吧。"
    ),
    Exercise(
        id = "u55_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雨停了太阳又出来了",
        targetPinyin = "Yǔtíngle tàiyáng yòu chūlái le",
        targetTranslation = "Hujan reda, matahari muncul lagi.",
        sentenceWithBlank = "____ 太阳 又 出来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雨停了:Yǔtíngle", "了:le", "又:yòu", "太阳:tàiyáng"),
        correctAnswer = "雨停了,了",
        audioToSpeak = "雨停了太阳又出来了。"
    ),
    Exercise(
        id = "u55_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才",
        targetPinyin = "cái",
        targetTranslation = "baru / barulah",
        correctAnswer = "baru / barulah",
        audioToSpeak = "才",
        pictureOptions = listOf(
            PictureOption("u55_s5_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u55_s5_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u55_s5_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u55_s5_p1_p1_1", "baru / barulah", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u55_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "又",
        targetPinyin = "yòu",
        targetTranslation = "lagi (sudah terjadi)",
        correctAnswer = "lagi (sudah terjadi)",
        audioToSpeak = "又",
        pictureOptions = listOf(
            PictureOption("u55_s5_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u55_s5_p1_p2_1", "lagi (sudah terjadi)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s5_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u55_s5_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u55_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s5_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u55_s5_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u55_s5_p1_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u55_s5_p1_q3_pc1_opt1", "utama / pokok", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u55_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s5_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u55_s5_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u55_s5_p1_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u55_s5_p1_q3_pc2_opt1", "umumnya / biasanya", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u55_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s5_p1_q3_1", "才", "cái", "baru / barulah"),
            MatchPairItem("u55_s5_p1_q3_2", "又", "yòu", "lagi (sudah terjadi)"),
            MatchPairItem("u55_s5_p1_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s5_p1_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru / barulah",
        sentenceWithBlank = "才 (________)",
        targetHanzi = "才",
        targetPinyin = "cái",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "才"
    ),
    Exercise(
        id = "u55_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagi (sudah terjadi)",
        sentenceWithBlank = "又 (________)",
        targetHanzi = "又",
        targetPinyin = "yòu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "又"
    ),
    Exercise(
        id = "u55_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请先 坐下 喝口 热茶 吧",
        targetPinyin = "Qǐngxiān zuòxià hēkǒu rèchá ba",
        targetTranslation = "Silakan duduk dulu minum seteguk teh hangat.",
        options = listOf(
            "Silakan duduk dulu minum seteguk teh hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan duduk dulu minum seteguk teh hangat.",
        audioToSpeak = "请先坐下喝口热茶吧。"
    ),
    Exercise(
        id = "u55_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨停了 太阳 又 出来 了",
        targetPinyin = "Yǔtíngle tàiyáng yòu chūlái le",
        targetTranslation = "Hujan reda, matahari muncul lagi.",
        options = listOf(
            "Hujan reda, matahari muncul lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hujan reda, matahari muncul lagi.",
        audioToSpeak = "雨停了太阳又出来了。"
    ),
    Exercise(
        id = "u55_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请先 坐下 喝口 热茶 吧",
        targetPinyin = "Qǐngxiān zuòxià hēkǒu rèchá ba",
        targetTranslation = "Silakan duduk dulu minum seteguk teh hangat.",
        sentenceWithBlank = "Arti dari 「才」 adalah ________.",
        options = listOf("utama", "baru", "umumnya", "terus-menerus"),
        correctAnswer = "baru",
        audioToSpeak = "请先坐下喝口热茶吧。"
    ),
    Exercise(
        id = "u55_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan duduk dulu minum seteguk teh hangat.",
        targetHanzi = "请先 坐下 喝口 热茶 吧",
        targetPinyin = "Qǐngxiān zuòxià hēkǒu rèchá ba",
        wordChips = listOf("请先:Qǐngxiān", "坐下:zuòxià", "热茶:rèchá", "吧:ba", "喝口:hēkǒu"),
        correctAnswer = "请先,坐下,喝口,热茶,吧",
        illustrationRes = 0,
        audioToSpeak = "请先坐下喝口热茶吧。"
    ),
    Exercise(
        id = "u55_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hujan reda, matahari muncul lagi.",
        targetHanzi = "雨停了 太阳 又 出来 了",
        targetPinyin = "Yǔtíngle tàiyáng yòu chūlái le",
        wordChips = listOf("雨停了:Yǔtíngle", "又:yòu", "了:le", "太阳:tàiyáng", "出来:chūlái"),
        correctAnswer = "雨停了,太阳,又,出来,了",
        audioToSpeak = "雨停了太阳又出来了。"
    )
)

val bab55Stage5Part2Exercises = listOf(
    Exercise(
        id = "u55_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "又",
        targetPinyin = "yòu",
        targetTranslation = "lagi (sudah terjadi)",
        correctAnswer = "lagi (sudah terjadi)",
        audioToSpeak = "又",
        pictureOptions = listOf(
            PictureOption("u55_s5_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u55_s5_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u55_s5_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u55_s5_p2_p1_1", "lagi (sudah terjadi)", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u55_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先",
        targetPinyin = "xiān",
        targetTranslation = "terlebih dahulu",
        correctAnswer = "terlebih dahulu",
        audioToSpeak = "先",
        pictureOptions = listOf(
            PictureOption("u55_s5_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u55_s5_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u55_s5_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s5_p2_p2_1", "terlebih dahulu", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u55_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s5_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u55_s5_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u55_s5_p2_q3_pc1_opt4", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s5_p2_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u55_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s5_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s5_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u55_s5_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u55_s5_p2_q3_pc2_opt3", "umumnya / biasanya", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u55_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s5_p2_q3_1", "又", "yòu", "lagi (sudah terjadi)"),
            MatchPairItem("u55_s5_p2_q3_2", "先", "xiān", "terlebih dahulu"),
            MatchPairItem("u55_s5_p2_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s5_p2_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagi (sudah terjadi)",
        sentenceWithBlank = "又 (________)",
        targetHanzi = "又",
        targetPinyin = "yòu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "又"
    ),
    Exercise(
        id = "u55_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlebih dahulu",
        sentenceWithBlank = "先 (________)",
        targetHanzi = "先",
        targetPinyin = "xiān",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "先"
    ),
    Exercise(
        id = "u55_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个难题我 琢磨了 半天才 终于想到 解决的好 办法",
        targetPinyin = "Zhègènántíwǒ zuómole bàntiāncái zhōngyúxiǎngdào jiějuédehǎo bànfǎ",
        targetTranslation = "Masalah sulit ini saya pikirkan cukup lama barulah menemukan solusi yang tepat.",
        options = listOf(
            "Masalah sulit ini saya pikirkan cukup lama barulah menemukan solusi yang tepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masalah sulit ini saya pikirkan cukup lama barulah menemukan solusi yang tepat.",
        audioToSpeak = "这个难题我琢磨了半天才终于想到解决的好办法。"
    ),
    Exercise(
        id = "u55_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请先确认 行程单上的 航班 时间再 办理在线 值机手续",
        targetPinyin = "Qǐngxiānquèrèn xíngchéngdānshàngde hángbān shíjiānzài bànlǐzàixiàn zhíjīshǒuxù",
        targetTranslation = "Harap pastikan dulu jam penerbangan di tiket baru lakukan check-in daring.",
        options = listOf(
            "Harap pastikan dulu jam penerbangan di tiket baru lakukan check-in daring.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap pastikan dulu jam penerbangan di tiket baru lakukan check-in daring.",
        audioToSpeak = "请先确认行程单上的航班时间再办理在线值机手续。"
    ),
    Exercise(
        id = "u55_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个难题我 琢磨了 半天才 终于想到 解决的好 办法",
        targetPinyin = "Zhègènántíwǒ zuómole bàntiāncái zhōngyúxiǎngdào jiějuédehǎo bànfǎ",
        targetTranslation = "Masalah sulit ini saya pikirkan cukup lama barulah menemukan solusi yang tepat.",
        sentenceWithBlank = "Arti dari 「又」 adalah ________.",
        options = listOf("utama", "terus-menerus", "lagi (sudah terjadi)", "umumnya"),
        correctAnswer = "lagi (sudah terjadi)",
        audioToSpeak = "这个难题我琢磨了半天才终于想到解决的好办法。"
    ),
    Exercise(
        id = "u55_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masalah sulit ini saya pikirkan cukup lama barulah menemukan solusi yang tepat.",
        targetHanzi = "这个难题我 琢磨了 半天才 终于想到 解决的好 办法",
        targetPinyin = "Zhègènántíwǒ zuómole bàntiāncái zhōngyúxiǎngdào jiějuédehǎo bànfǎ",
        wordChips = listOf("这个难题我:Zhègènántíwǒ", "解决的好:jiějuédehǎo", "琢磨了:zuómole", "办法:bànfǎ", "终于想到:zhōngyúxiǎngdào", "半天才:bàntiāncái"),
        correctAnswer = "这个难题我,琢磨了,半天才,终于想到,解决的好,办法",
        illustrationRes = 0,
        audioToSpeak = "这个难题我琢磨了半天才终于想到解决的好办法。"
    ),
    Exercise(
        id = "u55_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Harap pastikan dulu jam penerbangan di tiket baru lakukan check-in daring.",
        targetHanzi = "请先确认 行程单上的 航班 时间再 办理在线 值机手续",
        targetPinyin = "Qǐngxiānquèrèn xíngchéngdānshàngde hángbān shíjiānzài bànlǐzàixiàn zhíjīshǒuxù",
        wordChips = listOf("航班:hángbān", "值机手续:zhíjīshǒuxù", "请先确认:Qǐngxiānquèrèn", "行程单上的:xíngchéngdānshàngde", "时间再:shíjiānzài", "办理在线:bànlǐzàixiàn"),
        correctAnswer = "请先确认,行程单上的,航班,时间再,办理在线,值机手续",
        audioToSpeak = "请先确认行程单上的航班时间再办理在线值机手续。"
    )
)
