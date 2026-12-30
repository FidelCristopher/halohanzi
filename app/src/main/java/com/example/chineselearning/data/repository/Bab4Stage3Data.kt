package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 3: Tahun & Pergantian Tahun
 * Kosakata: 年 (nián), 今年 (jīnnián), 明年 (míngnián)
 */

val bab4Stage3Part1Exercises = listOf(
    Exercise(
        id = "u4_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我来中国两年",
        targetPinyin = "Wǒ lái Zhōngguó liǎng nián",
        targetTranslation = "Saya sudah di Tiongkok dua tahun.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "年:nián", "来:lái", "两:liǎng", "中国:Zhōngguó"),
        correctAnswer = "我,来,中国,两,年",
        audioToSpeak = "我来中国两年。"
    ),
    Exercise(
        id = "u4_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明年我想毕业",
        targetPinyin = "Míngnián wǒ xiǎng bìyè",
        targetTranslation = "Tahun depan saya akan lulus.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("想:xiǎng", "我:wǒ", "明年:Míngnián", "毕业:bìyè"),
        correctAnswer = "明年,我,想,毕业",
        audioToSpeak = "明年我想毕业。"
    ),
    Exercise(
        id = "u4_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我来中国两年",
        targetPinyin = "Wǒ lái Zhōngguó liǎng nián",
        targetTranslation = "Saya sudah di Tiongkok dua tahun.",
        sentenceWithBlank = "____ 来 中国 两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "年:nián", "来:lái", "两:liǎng"),
        correctAnswer = "我,年",
        audioToSpeak = "我来中国两年。"
    ),
    Exercise(
        id = "u4_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明年我想毕业",
        targetPinyin = "Míngnián wǒ xiǎng bìyè",
        targetTranslation = "Tahun depan saya akan lulus.",
        sentenceWithBlank = "____ 我 想 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明年:Míngnián", "毕业:bìyè", "想:xiǎng", "我:wǒ"),
        correctAnswer = "明年,毕业",
        audioToSpeak = "明年我想毕业。"
    ),
    Exercise(
        id = "u4_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年",
        targetPinyin = "nián",
        targetTranslation = "tahun",
        correctAnswer = "tahun",
        audioToSpeak = "年",
        pictureOptions = listOf(
            PictureOption("u4_s3_p1_p1_1", "tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u4_s3_p1_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u4_s3_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u4_s3_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u4_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今年",
        targetPinyin = "jīnnián",
        targetTranslation = "tahun ini",
        correctAnswer = "tahun ini",
        audioToSpeak = "今年",
        pictureOptions = listOf(
            PictureOption("u4_s3_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u4_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u4_s3_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u4_s3_p1_p2_1", "tahun ini", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u4_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s3_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u4_s3_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u4_s3_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u4_s3_p1_q3_pc1_opt4", "hari ini", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u4_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s3_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u4_s3_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u4_s3_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u4_s3_p1_q3_pc2_opt1", "besok", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s3_p1_q3_1", "年", "nián", "tahun"),
            MatchPairItem("u4_s3_p1_q3_2", "今年", "jīnnián", "tahun ini"),
            MatchPairItem("u4_s3_p1_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s3_p1_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun",
        sentenceWithBlank = "年 (________)",
        targetHanzi = "年",
        targetPinyin = "nián",
        correctAnswer = "nian",
        keyboardKeys = listOf("n", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "年"
    ),
    Exercise(
        id = "u4_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun ini",
        sentenceWithBlank = "今年 (________)",
        targetHanzi = "今年",
        targetPinyin = "jīnnián",
        correctAnswer = "jinnian",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "今年"
    ),
    Exercise(
        id = "u4_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 来 中国 两 年",
        targetPinyin = "Wǒ lái Zhōngguó liǎng nián",
        targetTranslation = "Saya sudah di Tiongkok dua tahun.",
        options = listOf(
            "Saya sudah di Tiongkok dua tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah di Tiongkok dua tahun.",
        audioToSpeak = "我来中国两年。"
    ),
    Exercise(
        id = "u4_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明年 我 想 毕业",
        targetPinyin = "Míngnián wǒ xiǎng bìyè",
        targetTranslation = "Tahun depan saya akan lulus.",
        options = listOf(
            "Tahun depan saya akan lulus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tahun depan saya akan lulus.",
        audioToSpeak = "明年我想毕业。"
    ),
    Exercise(
        id = "u4_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 来 中国 两 年",
        targetPinyin = "Wǒ lái Zhōngguó liǎng nián",
        targetTranslation = "Saya sudah di Tiongkok dua tahun.",
        sentenceWithBlank = "Saya sudah di Tiongkok dua ________.",
        options = listOf("besok", "tahun", "hari ini", "kemarin"),
        correctAnswer = "tahun",
        audioToSpeak = "我来中国两年。"
    ),
    Exercise(
        id = "u4_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah di Tiongkok dua tahun.",
        targetHanzi = "我 来 中国 两 年",
        targetPinyin = "Wǒ lái Zhōngguó liǎng nián",
        wordChips = listOf("我:Wǒ", "年:nián", "来:lái", "两:liǎng", "中国:Zhōngguó"),
        correctAnswer = "我,来,中国,两,年",
        illustrationRes = 0,
        audioToSpeak = "我来中国两年。"
    ),
    Exercise(
        id = "u4_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tahun depan saya akan lulus.",
        targetHanzi = "明年 我 想 毕业",
        targetPinyin = "Míngnián wǒ xiǎng bìyè",
        wordChips = listOf("想:xiǎng", "我:wǒ", "明年:Míngnián", "毕业:bìyè"),
        correctAnswer = "明年,我,想,毕业",
        audioToSpeak = "明年我想毕业。"
    )
)

val bab4Stage3Part2Exercises = listOf(
    Exercise(
        id = "u4_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今年",
        targetPinyin = "jīnnián",
        targetTranslation = "tahun ini",
        correctAnswer = "tahun ini",
        audioToSpeak = "今年",
        pictureOptions = listOf(
            PictureOption("u4_s3_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u4_s3_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u4_s3_p2_p1_1", "tahun ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s3_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u4_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明年",
        targetPinyin = "míngnián",
        targetTranslation = "tahun depan",
        correctAnswer = "tahun depan",
        audioToSpeak = "明年",
        pictureOptions = listOf(
            PictureOption("u4_s3_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u4_s3_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u4_s3_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u4_s3_p2_p2_1", "tahun depan", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u4_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s3_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u4_s3_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u4_s3_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u4_s3_p2_q3_pc1_opt1", "hari ini", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u4_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s3_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u4_s3_p2_q3_pc2_opt1", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s3_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u4_s3_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u4_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s3_p2_q3_1", "今年", "jīnnián", "tahun ini"),
            MatchPairItem("u4_s3_p2_q3_2", "明年", "míngnián", "tahun depan"),
            MatchPairItem("u4_s3_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s3_p2_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun ini",
        sentenceWithBlank = "今年 (________)",
        targetHanzi = "今年",
        targetPinyin = "jīnnián",
        correctAnswer = "jinnian",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "今年"
    ),
    Exercise(
        id = "u4_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun depan",
        sentenceWithBlank = "明年 (________)",
        targetHanzi = "明年",
        targetPinyin = "míngnián",
        correctAnswer = "mingnian",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "明年"
    ),
    Exercise(
        id = "u4_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 夏天 比 往年 热 一点",
        targetPinyin = "Jīnnián xiàtiān bǐ wǎngnián rè yìdiǎn",
        targetTranslation = "Musim panas tahun ini sedikit lebih panas dari biasanya.",
        options = listOf(
            "Musim panas tahun ini sedikit lebih panas dari biasanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim panas tahun ini sedikit lebih panas dari biasanya.",
        audioToSpeak = "今年夏天比往年热一点。"
    ),
    Exercise(
        id = "u4_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明年 春天我 打算 去 北京 旅游",
        targetPinyin = "Míngnián chūntiānwǒ dǎsuàn qù Běijīng lǚyóu",
        targetTranslation = "Musim semi tahun depan saya berencana wisata ke Beijing.",
        options = listOf(
            "Musim semi tahun depan saya berencana wisata ke Beijing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi tahun depan saya berencana wisata ke Beijing.",
        audioToSpeak = "明年春天我打算去北京旅游。"
    ),
    Exercise(
        id = "u4_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今年 夏天 比 往年 热 一点",
        targetPinyin = "Jīnnián xiàtiān bǐ wǎngnián rè yìdiǎn",
        targetTranslation = "Musim panas tahun ini sedikit lebih panas dari biasanya.",
        sentenceWithBlank = "Musim panas ________ sedikit lebih panas dari biasanya.",
        options = listOf("kemarin", "tahun ini", "hari ini", "besok"),
        correctAnswer = "tahun ini",
        audioToSpeak = "今年夏天比往年热一点。"
    ),
    Exercise(
        id = "u4_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas tahun ini sedikit lebih panas dari biasanya.",
        targetHanzi = "今年 夏天 比 往年 热 一点",
        targetPinyin = "Jīnnián xiàtiān bǐ wǎngnián rè yìdiǎn",
        wordChips = listOf("往年:wǎngnián", "热:rè", "今年:Jīnnián", "比:bǐ", "夏天:xiàtiān", "一点:yìdiǎn"),
        correctAnswer = "今年,夏天,比,往年,热,一点",
        illustrationRes = 0,
        audioToSpeak = "今年夏天比往年热一点。"
    ),
    Exercise(
        id = "u4_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim semi tahun depan saya berencana wisata ke Beijing.",
        targetHanzi = "明年 春天我 打算 去 北京 旅游",
        targetPinyin = "Míngnián chūntiānwǒ dǎsuàn qù Běijīng lǚyóu",
        wordChips = listOf("北京:Běijīng", "春天我:chūntiānwǒ", "明年:Míngnián", "打算:dǎsuàn", "旅游:lǚyóu", "去:qù"),
        correctAnswer = "明年,春天我,打算,去,北京,旅游",
        audioToSpeak = "明年春天我打算去北京旅游。"
    )
)
