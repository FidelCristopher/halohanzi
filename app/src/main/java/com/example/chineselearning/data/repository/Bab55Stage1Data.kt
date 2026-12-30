package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 55 - Stage 1: Utama, Umumnya & Lurus Terus/Selalu
 * Kosakata: 主要 (zhǔyào), 一般 (yìbān), 一直 (yìzhí)
 */

val bab55Stage1Part1Exercises = listOf(
    Exercise(
        id = "u55_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我一般早上七点起床",
        targetPinyin = "Wǒ yìbān zǎoshang qīdiǎn qǐchuáng",
        targetTranslation = "Saya biasanya bangun pukul tujuh pagi.",
        dialogueSpeakerText = "谢谢你一直以来的支持",
        dialogueSpeakerPinyin = "Xièxienǐ yìzhí yǐlái de zhīchí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("早上:zǎoshang", "我:Wǒ", "七点:qīdiǎn", "一般:yìbān", "起床:qǐchuáng"),
        correctAnswer = "我,一般,早上,七点,起床",
        audioToSpeak = "我一般早上七点起床。"
    ),
    Exercise(
        id = "u55_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你一直以来的支持",
        targetPinyin = "Xièxienǐ yìzhí yǐlái de zhīchí",
        targetTranslation = "Terima kasih atas dukunganmu selama ini.",
        dialogueSpeakerText = "我一般早上七点起床",
        dialogueSpeakerPinyin = "Wǒ yìbān zǎoshang qīdiǎn qǐchuáng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("以来:yǐlái", "支持:zhīchí", "一直:yìzhí", "谢谢你:Xièxienǐ", "的:de"),
        correctAnswer = "谢谢你,一直,以来,的,支持",
        audioToSpeak = "谢谢你一直以来的支持。"
    ),
    Exercise(
        id = "u55_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我一般早上七点起床",
        targetPinyin = "Wǒ yìbān zǎoshang qīdiǎn qǐchuáng",
        targetTranslation = "Saya biasanya bangun pukul tujuh pagi.",
        sentenceWithBlank = "____ 一般 早上 七点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "起床:qǐchuáng", "早上:zǎoshang", "七点:qīdiǎn"),
        correctAnswer = "我,起床",
        audioToSpeak = "我一般早上七点起床。"
    ),
    Exercise(
        id = "u55_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你一直以来的支持",
        targetPinyin = "Xièxienǐ yìzhí yǐlái de zhīchí",
        targetTranslation = "Terima kasih atas dukunganmu selama ini.",
        sentenceWithBlank = "____ 一直 以来 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢你:Xièxienǐ", "支持:zhīchí", "以来:yǐlái", "一直:yìzhí"),
        correctAnswer = "谢谢你,支持",
        audioToSpeak = "谢谢你一直以来的支持。"
    ),
    Exercise(
        id = "u55_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s1_p1_p1_1", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s1_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u55_s1_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u55_s1_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u55_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s1_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u55_s1_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u55_s1_p1_p2_1", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s1_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u55_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一直",
        targetPinyin = "yìzhí",
        targetTranslation = "terus-menerus / selalu",
        correctAnswer = "terus-menerus / selalu",
        audioToSpeak = "一直",
        pictureOptions = listOf(
            PictureOption("u55_s1_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u55_s1_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u55_s1_p1_q3_pc1_opt3", "terus-menerus / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s1_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u55_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一边",
        targetPinyin = "yìbiān",
        targetTranslation = "sambil",
        correctAnswer = "sambil",
        audioToSpeak = "一边",
        pictureOptions = listOf(
            PictureOption("u55_s1_p1_q3_pc2_opt3", "sambil", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s1_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u55_s1_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u55_s1_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u55_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s1_p1_q3_1", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s1_p1_q3_2", "一般", "yìbān", "umumnya / biasanya"),
            MatchPairItem("u55_s1_p1_q3_3", "一直", "yìzhí", "terus-menerus / selalu"),
            MatchPairItem("u55_s1_p1_q3_4", "一边", "yìbiān", "sambil")
        )
    ),
    Exercise(
        id = "u55_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utama / pokok",
        sentenceWithBlank = "主要 (________)",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        correctAnswer = "zhuyao",
        keyboardKeys = listOf("z", "h", "u", "y", "a", "o", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "主要"
    ),
    Exercise(
        id = "u55_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "umumnya / biasanya",
        sentenceWithBlank = "一般 (________)",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        correctAnswer = "yiban",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "一般"
    ),
    Exercise(
        id = "u55_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 一般 早上 七点 起床",
        targetPinyin = "Wǒ yìbān zǎoshang qīdiǎn qǐchuáng",
        targetTranslation = "Saya biasanya bangun pukul tujuh pagi.",
        options = listOf(
            "Saya biasanya bangun pukul tujuh pagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya biasanya bangun pukul tujuh pagi.",
        audioToSpeak = "我一般早上七点起床。"
    ),
    Exercise(
        id = "u55_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢你 一直 以来 的 支持",
        targetPinyin = "Xièxienǐ yìzhí yǐlái de zhīchí",
        targetTranslation = "Terima kasih atas dukunganmu selama ini.",
        options = listOf(
            "Terima kasih atas dukunganmu selama ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih atas dukunganmu selama ini.",
        audioToSpeak = "谢谢你一直以来的支持。"
    ),
    Exercise(
        id = "u55_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 一般 早上 七点 起床",
        targetPinyin = "Wǒ yìbān zǎoshang qīdiǎn qǐchuáng",
        targetTranslation = "Saya biasanya bangun pukul tujuh pagi.",
        sentenceWithBlank = "Arti dari 「主要」 adalah ________.",
        options = listOf("terus-menerus", "umumnya", "sambil", "utama"),
        correctAnswer = "utama",
        audioToSpeak = "我一般早上七点起床。"
    ),
    Exercise(
        id = "u55_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya biasanya bangun pukul tujuh pagi.",
        targetHanzi = "我 一般 早上 七点 起床",
        targetPinyin = "Wǒ yìbān zǎoshang qīdiǎn qǐchuáng",
        wordChips = listOf("早上:zǎoshang", "我:Wǒ", "七点:qīdiǎn", "一般:yìbān", "起床:qǐchuáng"),
        correctAnswer = "我,一般,早上,七点,起床",
        illustrationRes = 0,
        audioToSpeak = "我一般早上七点起床。"
    ),
    Exercise(
        id = "u55_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terima kasih atas dukunganmu selama ini.",
        targetHanzi = "谢谢你 一直 以来 的 支持",
        targetPinyin = "Xièxienǐ yìzhí yǐlái de zhīchí",
        wordChips = listOf("以来:yǐlái", "支持:zhīchí", "一直:yìzhí", "谢谢你:Xièxienǐ", "的:de"),
        correctAnswer = "谢谢你,一直,以来,的,支持",
        audioToSpeak = "谢谢你一直以来的支持。"
    )
)

val bab55Stage1Part2Exercises = listOf(
    Exercise(
        id = "u55_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s1_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u55_s1_p2_p1_1", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s1_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u55_s1_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u55_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一直",
        targetPinyin = "yìzhí",
        targetTranslation = "terus-menerus / selalu",
        correctAnswer = "terus-menerus / selalu",
        audioToSpeak = "一直",
        pictureOptions = listOf(
            PictureOption("u55_s1_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u55_s1_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u55_s1_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u55_s1_p2_p2_1", "terus-menerus / selalu", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u55_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s1_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u55_s1_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u55_s1_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u55_s1_p2_q3_pc1_opt2", "utama / pokok", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u55_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一边",
        targetPinyin = "yìbiān",
        targetTranslation = "sambil",
        correctAnswer = "sambil",
        audioToSpeak = "一边",
        pictureOptions = listOf(
            PictureOption("u55_s1_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u55_s1_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u55_s1_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u55_s1_p2_q3_pc2_opt4", "sambil", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u55_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s1_p2_q3_1", "一般", "yìbān", "umumnya / biasanya"),
            MatchPairItem("u55_s1_p2_q3_2", "一直", "yìzhí", "terus-menerus / selalu"),
            MatchPairItem("u55_s1_p2_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s1_p2_q3_4", "一边", "yìbiān", "sambil")
        )
    ),
    Exercise(
        id = "u55_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "umumnya / biasanya",
        sentenceWithBlank = "一般 (________)",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        correctAnswer = "yiban",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "一般"
    ),
    Exercise(
        id = "u55_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terus-menerus / selalu",
        sentenceWithBlank = "一直 (________)",
        targetHanzi = "一直",
        targetPinyin = "yìzhí",
        correctAnswer = "yizhi",
        keyboardKeys = listOf("y", "i", "z", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "一直"
    ),
    Exercise(
        id = "u55_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次会议 主要讨论 下半年的 产品 研发与 推广计划",
        targetPinyin = "Zhècìhuìyì zhǔyàotǎolùn xiàbànniánde chǎnpǐn yánfāyǔ tuīguǎngjìhuà",
        targetTranslation = "Rapat kali ini utamanya membahas rencana pengembangan dan promosi produk semester depan.",
        options = listOf(
            "Rapat kali ini utamanya membahas rencana pengembangan dan promosi produk semester depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rapat kali ini utamanya membahas rencana pengembangan dan promosi produk semester depan.",
        audioToSpeak = "这次会议主要讨论下半年的产品研发与推广计划。"
    ),
    Exercise(
        id = "u55_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然搬到了 不同城市但 我们一直 保持着 密切的 联系",
        targetPinyin = "Suīránbāndàole bùtóngchéngshìdàn wǒmenyìzhí bǎochízhe mìqiède liánxì",
        targetTranslation = "Meskipun pindah ke kota berbeda, kami selalu menjaga komunikasi yang erat.",
        options = listOf(
            "Meskipun pindah ke kota berbeda, kami selalu menjaga komunikasi yang erat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meskipun pindah ke kota berbeda, kami selalu menjaga komunikasi yang erat.",
        audioToSpeak = "虽然搬到了不同城市但我们一直保持着密切的联系。"
    ),
    Exercise(
        id = "u55_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这次会议 主要讨论 下半年的 产品 研发与 推广计划",
        targetPinyin = "Zhècìhuìyì zhǔyàotǎolùn xiàbànniánde chǎnpǐn yánfāyǔ tuīguǎngjìhuà",
        targetTranslation = "Rapat kali ini utamanya membahas rencana pengembangan dan promosi produk semester depan.",
        sentenceWithBlank = "Arti dari 「一般」 adalah ________.",
        options = listOf("terus-menerus", "sambil", "umumnya", "utama"),
        correctAnswer = "umumnya",
        audioToSpeak = "这次会议主要讨论下半年的产品研发与推广计划。"
    ),
    Exercise(
        id = "u55_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rapat kali ini utamanya membahas rencana pengembangan dan promosi produk semester depan.",
        targetHanzi = "这次会议 主要讨论 下半年的 产品 研发与 推广计划",
        targetPinyin = "Zhècìhuìyì zhǔyàotǎolùn xiàbànniánde chǎnpǐn yánfāyǔ tuīguǎngjìhuà",
        wordChips = listOf("推广计划:tuīguǎngjìhuà", "研发与:yánfāyǔ", "主要讨论:zhǔyàotǎolùn", "这次会议:Zhècìhuìyì", "下半年的:xiàbànniánde", "产品:chǎnpǐn"),
        correctAnswer = "这次会议,主要讨论,下半年的,产品,研发与,推广计划",
        illustrationRes = 0,
        audioToSpeak = "这次会议主要讨论下半年的产品研发与推广计划。"
    ),
    Exercise(
        id = "u55_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meskipun pindah ke kota berbeda, kami selalu menjaga komunikasi yang erat.",
        targetHanzi = "虽然搬到了 不同城市但 我们一直 保持着 密切的 联系",
        targetPinyin = "Suīránbāndàole bùtóngchéngshìdàn wǒmenyìzhí bǎochízhe mìqiède liánxì",
        wordChips = listOf("密切的:mìqiède", "联系:liánxì", "保持着:bǎochízhe", "不同城市但:bùtóngchéngshìdàn", "虽然搬到了:Suīránbāndàole", "我们一直:wǒmenyìzhí"),
        correctAnswer = "虽然搬到了,不同城市但,我们一直,保持着,密切的,联系",
        audioToSpeak = "虽然搬到了不同城市但我们一直保持着密切的联系。"
    )
)
