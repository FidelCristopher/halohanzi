package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 244 - Stage 2: Rugi, Tutup Usaha & Bangkrut
 * Kosakata: 亏损 (kuīsǔn), 倒闭 (dǎobì), 破产 (pòchǎn)
 */

val bab244Stage2Part1Exercises = listOf(
    Exercise(
        id = "u244_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经过调整这家店终于扭转了亏损",
        targetPinyin = "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn",
        targetTranslation = "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.",
        dialogueSpeakerText = "因为经营不善街角那家书店倒闭了",
        dialogueSpeakerPinyin = "Yīnwèi jīngyíng búshàn jiējiǎo nàjiā shūdiàn dǎobì le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("店:diàn", "调整:tiáozhěng", "终于:zhōngyú", "这家:zhèjiā", "扭转:niǔzhuǎn", "经过:Jīngguò", "了:le", "亏损:kuīsǔn"),
        correctAnswer = "经过,调整,这家,店,终于,扭转,了,亏损",
        audioToSpeak = "经过调整这家店终于扭转了亏损。"
    ),
    Exercise(
        id = "u244_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "因为经营不善街角那家书店倒闭了",
        targetPinyin = "Yīnwèi jīngyíng búshàn jiējiǎo nàjiā shūdiàn dǎobì le",
        targetTranslation = "Karena pengelolaan kurang baik, toko buku di sudut jalan tutup.",
        dialogueSpeakerText = "经过调整这家店终于扭转了亏损",
        dialogueSpeakerPinyin = "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("因为:Yīnwèi", "倒闭:dǎobì", "那家:nàjiā", "书店:shūdiàn", "了:le", "不善:búshàn", "街角:jiējiǎo", "经营:jīngyíng"),
        correctAnswer = "因为,经营,不善,街角,那家,书店,倒闭,了",
        audioToSpeak = "因为经营不善街角那家书店倒闭了。"
    ),
    Exercise(
        id = "u244_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经过调整这家店终于扭转了亏损",
        targetPinyin = "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn",
        targetTranslation = "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.",
        sentenceWithBlank = "____ 调整 这家 店 终于 扭转 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经过:Jīngguò", "亏损:kuīsǔn", "店:diàn", "调整:tiáozhěng"),
        correctAnswer = "经过,亏损",
        audioToSpeak = "经过调整这家店终于扭转了亏损。"
    ),
    Exercise(
        id = "u244_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "因为经营不善街角那家书店倒闭了",
        targetPinyin = "Yīnwèi jīngyíng búshàn jiējiǎo nàjiā shūdiàn dǎobì le",
        targetTranslation = "Karena pengelolaan kurang baik, toko buku di sudut jalan tutup.",
        sentenceWithBlank = "____ 经营 不善 街角 那家 书店 倒闭 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("因为:Yīnwèi", "了:le", "倒闭:dǎobì", "那家:nàjiā"),
        correctAnswer = "因为,了",
        audioToSpeak = "因为经营不善街角那家书店倒闭了。"
    ),
    Exercise(
        id = "u244_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亏损",
        targetPinyin = "kuīsǔn",
        targetTranslation = "mengalami kerugian",
        correctAnswer = "mengalami kerugian",
        audioToSpeak = "亏损",
        pictureOptions = listOf(
            PictureOption("u244_s2_p1_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u244_s2_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u244_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u244_s2_p1_p1_1", "mengalami kerugian", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u244_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒闭",
        targetPinyin = "dǎobì",
        targetTranslation = "tutup usaha / gulung tikar",
        correctAnswer = "tutup usaha / gulung tikar",
        audioToSpeak = "倒闭",
        pictureOptions = listOf(
            PictureOption("u244_s2_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u244_s2_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u244_s2_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u244_s2_p1_p2_1", "tutup usaha / gulung tikar", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u244_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s2_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u244_s2_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u244_s2_p1_q3_pc1_opt2", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s2_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u244_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s2_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u244_s2_p1_q3_pc2_opt3", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s2_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u244_s2_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u244_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s2_p1_q3_1", "亏损", "kuīsǔn", "mengalami kerugian"),
            MatchPairItem("u244_s2_p1_q3_2", "倒闭", "dǎobì", "tutup usaha / gulung tikar"),
            MatchPairItem("u244_s2_p1_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s2_p1_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalami kerugian",
        sentenceWithBlank = "亏损 (________)",
        targetHanzi = "亏损",
        targetPinyin = "kuīsǔn",
        correctAnswer = "kuisun",
        keyboardKeys = listOf("k", "u", "i", "s", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "亏损"
    ),
    Exercise(
        id = "u244_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tutup usaha / gulung tikar",
        sentenceWithBlank = "倒闭 (________)",
        targetHanzi = "倒闭",
        targetPinyin = "dǎobì",
        correctAnswer = "daobi",
        keyboardKeys = listOf("d", "a", "o", "b", "i", "e", "u", "g", "h", "j", "l", "m"),
        audioToSpeak = "倒闭"
    ),
    Exercise(
        id = "u244_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 调整 这家 店 终于 扭转 了 亏损",
        targetPinyin = "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn",
        targetTranslation = "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.",
        options = listOf(
            "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.",
        audioToSpeak = "经过调整这家店终于扭转了亏损。"
    ),
    Exercise(
        id = "u244_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 经营 不善 街角 那家 书店 倒闭 了",
        targetPinyin = "Yīnwèi jīngyíng búshàn jiējiǎo nàjiā shūdiàn dǎobì le",
        targetTranslation = "Karena pengelolaan kurang baik, toko buku di sudut jalan tutup.",
        options = listOf(
            "Karena pengelolaan kurang baik, toko buku di sudut jalan tutup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena pengelolaan kurang baik, toko buku di sudut jalan tutup.",
        audioToSpeak = "因为经营不善街角那家书店倒闭了。"
    ),
    Exercise(
        id = "u244_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 调整 这家 店 终于 扭转 了 亏损",
        targetPinyin = "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn",
        targetTranslation = "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.",
        sentenceWithBlank = "Arti dari 「亏损」 adalah ________.",
        options = listOf("mendirikan usaha", "mengalami kerugian", "memperluas", "pabrikan"),
        correctAnswer = "mengalami kerugian",
        audioToSpeak = "经过调整这家店终于扭转了亏损。"
    ),
    Exercise(
        id = "u244_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.",
        targetHanzi = "经过 调整 这家 店 终于 扭转 了 亏损",
        targetPinyin = "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn",
        wordChips = listOf("店:diàn", "调整:tiáozhěng", "终于:zhōngyú", "这家:zhèjiā", "扭转:niǔzhuǎn", "经过:Jīngguò", "了:le", "亏损:kuīsǔn"),
        correctAnswer = "经过,调整,这家,店,终于,扭转,了,亏损",
        illustrationRes = 0,
        audioToSpeak = "经过调整这家店终于扭转了亏损。"
    ),
    Exercise(
        id = "u244_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Karena pengelolaan kurang baik, toko buku di sudut jalan tutup.",
        targetHanzi = "因为 经营 不善 街角 那家 书店 倒闭 了",
        targetPinyin = "Yīnwèi jīngyíng búshàn jiējiǎo nàjiā shūdiàn dǎobì le",
        wordChips = listOf("因为:Yīnwèi", "倒闭:dǎobì", "那家:nàjiā", "书店:shūdiàn", "了:le", "不善:búshàn", "街角:jiējiǎo", "经营:jīngyíng"),
        correctAnswer = "因为,经营,不善,街角,那家,书店,倒闭,了",
        audioToSpeak = "因为经营不善街角那家书店倒闭了。"
    )
)

val bab244Stage2Part2Exercises = listOf(
    Exercise(
        id = "u244_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒闭",
        targetPinyin = "dǎobì",
        targetTranslation = "tutup usaha / gulung tikar",
        correctAnswer = "tutup usaha / gulung tikar",
        audioToSpeak = "倒闭",
        pictureOptions = listOf(
            PictureOption("u244_s2_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u244_s2_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u244_s2_p2_p1_1", "tutup usaha / gulung tikar", "", R.drawable.art_tour_travel, true),
            PictureOption("u244_s2_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u244_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "破产",
        targetPinyin = "pòchǎn",
        targetTranslation = "bangkrut / pailit",
        correctAnswer = "bangkrut / pailit",
        audioToSpeak = "破产",
        pictureOptions = listOf(
            PictureOption("u244_s2_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u244_s2_p2_p2_1", "bangkrut / pailit", "", R.drawable.art_mod_wrong, true),
            PictureOption("u244_s2_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u244_s2_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u244_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s2_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u244_s2_p2_q3_pc1_opt2", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s2_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u244_s2_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u244_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s2_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u244_s2_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u244_s2_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u244_s2_p2_q3_pc2_opt1", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u244_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s2_p2_q3_1", "倒闭", "dǎobì", "tutup usaha / gulung tikar"),
            MatchPairItem("u244_s2_p2_q3_2", "破产", "pòchǎn", "bangkrut / pailit"),
            MatchPairItem("u244_s2_p2_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s2_p2_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tutup usaha / gulung tikar",
        sentenceWithBlank = "倒闭 (________)",
        targetHanzi = "倒闭",
        targetPinyin = "dǎobì",
        correctAnswer = "daobi",
        keyboardKeys = listOf("d", "a", "o", "b", "i", "e", "u", "g", "h", "j", "l", "m"),
        audioToSpeak = "倒闭"
    ),
    Exercise(
        id = "u244_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangkrut / pailit",
        sentenceWithBlank = "破产 (________)",
        targetHanzi = "破产",
        targetPinyin = "pòchǎn",
        correctAnswer = "pochan",
        keyboardKeys = listOf("p", "o", "c", "h", "a", "n", "e", "i", "u", "b", "d", "g"),
        audioToSpeak = "破产"
    ),
    Exercise(
        id = "u244_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 盲目 扩张 企业 很 容易 面临 破产",
        targetPinyin = "Rúguǒ mángmù kuòzhāng qǐyè hěn róngyì miànlín pòchǎn",
        targetTranslation = "Jika ekspansi tanpa perhitungan, perusahaan mudah terancam bangkrut.",
        options = listOf(
            "Jika ekspansi tanpa perhitungan, perusahaan mudah terancam bangkrut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika ekspansi tanpa perhitungan, perusahaan mudah terancam bangkrut.",
        audioToSpeak = "如果盲目扩张企业很容易面临破产。"
    ),
    Exercise(
        id = "u244_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "合理 控制 成本 能 有效 避免 经营 亏损",
        targetPinyin = "Hélǐ kòngzhì chéngběn néng yǒuxiào bìmiǎn jīngyíng kuīsǔn",
        targetTranslation = "Mengontrol biaya dengan bijak dapat menghindari kerugian usaha.",
        options = listOf(
            "Mengontrol biaya dengan bijak dapat menghindari kerugian usaha.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengontrol biaya dengan bijak dapat menghindari kerugian usaha.",
        audioToSpeak = "合理控制成本能有效避免经营亏损。"
    ),
    Exercise(
        id = "u244_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "如果 盲目 扩张 企业 很 容易 面临 破产",
        targetPinyin = "Rúguǒ mángmù kuòzhāng qǐyè hěn róngyì miànlín pòchǎn",
        targetTranslation = "Jika ekspansi tanpa perhitungan, perusahaan mudah terancam bangkrut.",
        sentenceWithBlank = "Arti dari 「倒闭」 adalah ________.",
        options = listOf("tutup usaha", "memperluas", "mendirikan usaha", "pabrikan"),
        correctAnswer = "tutup usaha",
        audioToSpeak = "如果盲目扩张企业很容易面临破产。"
    ),
    Exercise(
        id = "u244_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika ekspansi tanpa perhitungan, perusahaan mudah terancam bangkrut.",
        targetHanzi = "如果 盲目 扩张 企业 很 容易 面临 破产",
        targetPinyin = "Rúguǒ mángmù kuòzhāng qǐyè hěn róngyì miànlín pòchǎn",
        wordChips = listOf("盲目:mángmù", "破产:pòchǎn", "容易:róngyì", "如果:Rúguǒ", "面临:miànlín", "扩张:kuòzhāng", "很:hěn", "企业:qǐyè"),
        correctAnswer = "如果,盲目,扩张,企业,很,容易,面临,破产",
        illustrationRes = 0,
        audioToSpeak = "如果盲目扩张企业很容易面临破产。"
    ),
    Exercise(
        id = "u244_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mengontrol biaya dengan bijak dapat menghindari kerugian usaha.",
        targetHanzi = "合理 控制 成本 能 有效 避免 经营 亏损",
        targetPinyin = "Hélǐ kòngzhì chéngběn néng yǒuxiào bìmiǎn jīngyíng kuīsǔn",
        wordChips = listOf("合理:Hélǐ", "避免:bìmiǎn", "能:néng", "有效:yǒuxiào", "亏损:kuīsǔn", "经营:jīngyíng", "控制:kòngzhì", "成本:chéngběn"),
        correctAnswer = "合理,控制,成本,能,有效,避免,经营,亏损",
        audioToSpeak = "合理控制成本能有效避免经营亏损。"
    )
)
