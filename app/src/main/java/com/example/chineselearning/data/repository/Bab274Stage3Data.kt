package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 274 - Stage 3: Mengetahui, Meninjau Kembali & Pemahaman
 * Kosakata: 得知 (dézhī), 回顾 (huígù), 认知 (rènzhī)
 */

val bab274Stage3Part1Exercises = listOf(
    Exercise(
        id = "u274_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "得知好友结婚的好消息我立刻送上祝福",
        targetPinyin = "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú",
        targetTranslation = "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.",
        dialogueSpeakerText = "年底回顾这一年我收获了很多成长",
        dialogueSpeakerPinyin = "Niándǐ huígù zhèyìnián wǒ shōuhuò le hěnduō chéngzhǎng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好消息:hǎoxiāoxi", "好友:hǎoyǒu", "得知:Dézhī", "送上:sòngshàng", "我:wǒ", "祝福:zhùfú", "结婚的:jiéhūnde", "立刻:lìkè"),
        correctAnswer = "得知,好友,结婚的,好消息,我,立刻,送上,祝福",
        audioToSpeak = "得知好友结婚的好消息我立刻送上祝福。"
    ),
    Exercise(
        id = "u274_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "年底回顾这一年我收获了很多成长",
        targetPinyin = "Niándǐ huígù zhèyìnián wǒ shōuhuò le hěnduō chéngzhǎng",
        targetTranslation = "Di akhir tahun meninjau kembali setahun ini, saya meraih banyak pertumbuhan.",
        dialogueSpeakerText = "得知好友结婚的好消息我立刻送上祝福",
        dialogueSpeakerPinyin = "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("收获:shōuhuò", "成长:chéngzhǎng", "年底:Niándǐ", "这一年:zhèyìnián", "了:le", "我:wǒ", "回顾:huígù", "很多:hěnduō"),
        correctAnswer = "年底,回顾,这一年,我,收获,了,很多,成长",
        audioToSpeak = "年底回顾这一年我收获了很多成长。"
    ),
    Exercise(
        id = "u274_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "得知好友结婚的好消息我立刻送上祝福",
        targetPinyin = "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú",
        targetTranslation = "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.",
        sentenceWithBlank = "____ 好友 结婚的 好消息 我 立刻 送上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("得知:Dézhī", "祝福:zhùfú", "好消息:hǎoxiāoxi", "好友:hǎoyǒu"),
        correctAnswer = "得知,祝福",
        audioToSpeak = "得知好友结婚的好消息我立刻送上祝福。"
    ),
    Exercise(
        id = "u274_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "年底回顾这一年我收获了很多成长",
        targetPinyin = "Niándǐ huígù zhèyìnián wǒ shōuhuò le hěnduō chéngzhǎng",
        targetTranslation = "Di akhir tahun meninjau kembali setahun ini, saya meraih banyak pertumbuhan.",
        sentenceWithBlank = "____ 回顾 这一年 我 收获 了 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("年底:Niándǐ", "成长:chéngzhǎng", "收获:shōuhuò", "这一年:zhèyìnián"),
        correctAnswer = "年底,成长",
        audioToSpeak = "年底回顾这一年我收获了很多成长。"
    ),
    Exercise(
        id = "u274_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得知",
        targetPinyin = "dézhī",
        targetTranslation = "mendengar kabar / mengetahui",
        correctAnswer = "mendengar kabar / mengetahui",
        audioToSpeak = "得知",
        pictureOptions = listOf(
            PictureOption("u274_s3_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u274_s3_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u274_s3_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u274_s3_p1_p1_1", "mendengar kabar / mengetahui", "", R.drawable.art_action_listen, true)
        )
    ),
    Exercise(
        id = "u274_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回顾",
        targetPinyin = "huígù",
        targetTranslation = "mengenang / meninjau kembali",
        correctAnswer = "mengenang / meninjau kembali",
        audioToSpeak = "回顾",
        pictureOptions = listOf(
            PictureOption("u274_s3_p1_p2_1", "mengenang / meninjau kembali", "", R.drawable.art_pos_back, true),
            PictureOption("u274_s3_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u274_s3_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u274_s3_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u274_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s3_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u274_s3_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u274_s3_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u274_s3_p1_q3_pc1_opt2", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u274_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s3_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u274_s3_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u274_s3_p1_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u274_s3_p1_q3_pc2_opt1", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u274_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s3_p1_q3_1", "得知", "dézhī", "mendengar kabar / mengetahui"),
            MatchPairItem("u274_s3_p1_q3_2", "回顾", "huígù", "mengenang / meninjau kembali"),
            MatchPairItem("u274_s3_p1_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s3_p1_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendengar kabar / mengetahui",
        sentenceWithBlank = "得知 (________)",
        targetHanzi = "得知",
        targetPinyin = "dézhī",
        correctAnswer = "dezhi",
        keyboardKeys = listOf("d", "e", "z", "h", "i", "a", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "得知"
    ),
    Exercise(
        id = "u274_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenang / meninjau kembali",
        sentenceWithBlank = "回顾 (________)",
        targetHanzi = "回顾",
        targetPinyin = "huígù",
        correctAnswer = "huigu",
        keyboardKeys = listOf("h", "u", "i", "g", "a", "e", "o", "b", "d", "j", "l", "m"),
        audioToSpeak = "回顾"
    ),
    Exercise(
        id = "u274_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "得知 好友 结婚的 好消息 我 立刻 送上 祝福",
        targetPinyin = "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú",
        targetTranslation = "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.",
        options = listOf(
            "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.",
        audioToSpeak = "得知好友结婚的好消息我立刻送上祝福。"
    ),
    Exercise(
        id = "u274_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年底 回顾 这一年 我 收获 了 很多 成长",
        targetPinyin = "Niándǐ huígù zhèyìnián wǒ shōuhuò le hěnduō chéngzhǎng",
        targetTranslation = "Di akhir tahun meninjau kembali setahun ini, saya meraih banyak pertumbuhan.",
        options = listOf(
            "Di akhir tahun meninjau kembali setahun ini, saya meraih banyak pertumbuhan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di akhir tahun meninjau kembali setahun ini, saya meraih banyak pertumbuhan.",
        audioToSpeak = "年底回顾这一年我收获了很多成长。"
    ),
    Exercise(
        id = "u274_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "得知 好友 结婚的 好消息 我 立刻 送上 祝福",
        targetPinyin = "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú",
        targetTranslation = "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.",
        sentenceWithBlank = "Arti dari 「得知」 adalah ________.",
        options = listOf("mendengar kabar", "segala aspek", "sangat krusial", "sebagaimana diketahui umum"),
        correctAnswer = "mendengar kabar",
        audioToSpeak = "得知好友结婚的好消息我立刻送上祝福。"
    ),
    Exercise(
        id = "u274_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.",
        targetHanzi = "得知 好友 结婚的 好消息 我 立刻 送上 祝福",
        targetPinyin = "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú",
        wordChips = listOf("好消息:hǎoxiāoxi", "好友:hǎoyǒu", "得知:Dézhī", "送上:sòngshàng", "我:wǒ", "祝福:zhùfú", "结婚的:jiéhūnde", "立刻:lìkè"),
        correctAnswer = "得知,好友,结婚的,好消息,我,立刻,送上,祝福",
        illustrationRes = 0,
        audioToSpeak = "得知好友结婚的好消息我立刻送上祝福。"
    ),
    Exercise(
        id = "u274_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di akhir tahun meninjau kembali setahun ini, saya meraih banyak pertumbuhan.",
        targetHanzi = "年底 回顾 这一年 我 收获 了 很多 成长",
        targetPinyin = "Niándǐ huígù zhèyìnián wǒ shōuhuò le hěnduō chéngzhǎng",
        wordChips = listOf("收获:shōuhuò", "成长:chéngzhǎng", "年底:Niándǐ", "这一年:zhèyìnián", "了:le", "我:wǒ", "回顾:huígù", "很多:hěnduō"),
        correctAnswer = "年底,回顾,这一年,我,收获,了,很多,成长",
        audioToSpeak = "年底回顾这一年我收获了很多成长。"
    )
)

val bab274Stage3Part2Exercises = listOf(
    Exercise(
        id = "u274_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回顾",
        targetPinyin = "huígù",
        targetTranslation = "mengenang / meninjau kembali",
        correctAnswer = "mengenang / meninjau kembali",
        audioToSpeak = "回顾",
        pictureOptions = listOf(
            PictureOption("u274_s3_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u274_s3_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u274_s3_p2_p1_1", "mengenang / meninjau kembali", "", R.drawable.art_pos_back, true),
            PictureOption("u274_s3_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u274_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认知",
        targetPinyin = "rènzhī",
        targetTranslation = "pemahaman / kognisi",
        correctAnswer = "pemahaman / kognisi",
        audioToSpeak = "认知",
        pictureOptions = listOf(
            PictureOption("u274_s3_p2_p2_1", "pemahaman / kognisi", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u274_s3_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u274_s3_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u274_s3_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u274_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s3_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u274_s3_p2_q3_pc1_opt1", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s3_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u274_s3_p2_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u274_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s3_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u274_s3_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u274_s3_p2_q3_pc2_opt3", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s3_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u274_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s3_p2_q3_1", "回顾", "huígù", "mengenang / meninjau kembali"),
            MatchPairItem("u274_s3_p2_q3_2", "认知", "rènzhī", "pemahaman / kognisi"),
            MatchPairItem("u274_s3_p2_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s3_p2_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenang / meninjau kembali",
        sentenceWithBlank = "回顾 (________)",
        targetHanzi = "回顾",
        targetPinyin = "huígù",
        correctAnswer = "huigu",
        keyboardKeys = listOf("h", "u", "i", "g", "a", "e", "o", "b", "d", "j", "l", "m"),
        audioToSpeak = "回顾"
    ),
    Exercise(
        id = "u274_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemahaman / kognisi",
        sentenceWithBlank = "认知 (________)",
        targetHanzi = "认知",
        targetPinyin = "rènzhī",
        correctAnswer = "renzhi",
        keyboardKeys = listOf("r", "e", "n", "z", "h", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "认知"
    ),
    Exercise(
        id = "u274_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多出去 旅游 可以 刷新 我们对 世界 的 认知",
        targetPinyin = "Duōchūqù lǚyóu kěyǐ shuāxīn wǒmenduì shìjiè de rènzhī",
        targetTranslation = "Banyak bepergian wisata dapat memperluas pemahaman kita tentang dunia.",
        options = listOf(
            "Banyak bepergian wisata dapat memperluas pemahaman kita tentang dunia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak bepergian wisata dapat memperluas pemahaman kita tentang dunia.",
        audioToSpeak = "多出去旅游可以刷新我们对世界的认知。"
    ),
    Exercise(
        id = "u274_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "翻看 老照片 一起 回顾 童年 的 快乐 时光",
        targetPinyin = "Fānkàn lǎozhàopiàn yìqǐ huígù tóngnián de kuàilè shíguāng",
        targetTranslation = "Melihat album foto lama bersama-sama mengenang masa kecil yang bahagia.",
        options = listOf(
            "Melihat album foto lama bersama-sama mengenang masa kecil yang bahagia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melihat album foto lama bersama-sama mengenang masa kecil yang bahagia.",
        audioToSpeak = "翻看老照片一起回顾童年的快乐时光。"
    ),
    Exercise(
        id = "u274_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "多出去 旅游 可以 刷新 我们对 世界 的 认知",
        targetPinyin = "Duōchūqù lǚyóu kěyǐ shuāxīn wǒmenduì shìjiè de rènzhī",
        targetTranslation = "Banyak bepergian wisata dapat memperluas pemahaman kita tentang dunia.",
        sentenceWithBlank = "Arti dari 「回顾」 adalah ________.",
        options = listOf("segala aspek", "mengenang", "sebagaimana diketahui umum", "sangat krusial"),
        correctAnswer = "mengenang",
        audioToSpeak = "多出去旅游可以刷新我们对世界的认知。"
    ),
    Exercise(
        id = "u274_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak bepergian wisata dapat memperluas pemahaman kita tentang dunia.",
        targetHanzi = "多出去 旅游 可以 刷新 我们对 世界 的 认知",
        targetPinyin = "Duōchūqù lǚyóu kěyǐ shuāxīn wǒmenduì shìjiè de rènzhī",
        wordChips = listOf("旅游:lǚyóu", "世界:shìjiè", "多出去:Duōchūqù", "可以:kěyǐ", "的:de", "认知:rènzhī", "我们对:wǒmenduì", "刷新:shuāxīn"),
        correctAnswer = "多出去,旅游,可以,刷新,我们对,世界,的,认知",
        illustrationRes = 0,
        audioToSpeak = "多出去旅游可以刷新我们对世界的认知。"
    ),
    Exercise(
        id = "u274_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Melihat album foto lama bersama-sama mengenang masa kecil yang bahagia.",
        targetHanzi = "翻看 老照片 一起 回顾 童年 的 快乐 时光",
        targetPinyin = "Fānkàn lǎozhàopiàn yìqǐ huígù tóngnián de kuàilè shíguāng",
        wordChips = listOf("童年:tóngnián", "回顾:huígù", "翻看:Fānkàn", "一起:yìqǐ", "的:de", "时光:shíguāng", "老照片:lǎozhàopiàn", "快乐:kuàilè"),
        correctAnswer = "翻看,老照片,一起,回顾,童年,的,快乐,时光",
        audioToSpeak = "翻看老照片一起回顾童年的快乐时光。"
    )
)
