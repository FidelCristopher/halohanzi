package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 21 - Stage 3: Keluar ke Sini & ke Sana
 * Kosakata: 出来 (chūlái), 出去 (chūqù)
 */

val bab21Stage3Part1Exercises = listOf(
    Exercise(
        id = "u21_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雨停了太阳出来了",
        targetPinyin = "Yǔtíng le tàiyáng chūlái le",
        targetTranslation = "Hujan berhenti, matahari sudah keluar.",
        dialogueSpeakerText = "周末我想出去散步",
        dialogueSpeakerPinyin = "Zhōumò wǒ xiǎng chūqù sànbù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "太阳:tàiyáng", "了:le", "出来:chūlái", "雨停:Yǔtíng"),
        correctAnswer = "雨停,了,太阳,出来,了",
        audioToSpeak = "雨停了太阳出来了。"
    ),
    Exercise(
        id = "u21_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我想出去散步",
        targetPinyin = "Zhōumò wǒ xiǎng chūqù sànbù",
        targetTranslation = "Akhir pekan saya ingin keluar jalan santai.",
        dialogueSpeakerText = "雨停了太阳出来了",
        dialogueSpeakerPinyin = "Yǔtíng le tàiyáng chūlái le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("想:xiǎng", "散步:sànbù", "出去:chūqù", "我:wǒ", "周末:Zhōumò"),
        correctAnswer = "周末,我,想,出去,散步",
        audioToSpeak = "周末我想出去散步。"
    ),
    Exercise(
        id = "u21_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雨停了太阳出来了",
        targetPinyin = "Yǔtíng le tàiyáng chūlái le",
        targetTranslation = "Hujan berhenti, matahari sudah keluar.",
        sentenceWithBlank = "____ 了 太阳 出来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雨停:Yǔtíng", "了:le", "太阳:tàiyáng", "出来:chūlái"),
        correctAnswer = "雨停,了",
        audioToSpeak = "雨停了太阳出来了。"
    ),
    Exercise(
        id = "u21_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我想出去散步",
        targetPinyin = "Zhōumò wǒ xiǎng chūqù sànbù",
        targetTranslation = "Akhir pekan saya ingin keluar jalan santai.",
        sentenceWithBlank = "____ 我 想 出去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "散步:sànbù", "想:xiǎng", "出去:chūqù"),
        correctAnswer = "周末,散步",
        audioToSpeak = "周末我想出去散步。"
    ),
    Exercise(
        id = "u21_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出来",
        targetPinyin = "chūlái",
        targetTranslation = "keluar ke sini",
        correctAnswer = "keluar ke sini",
        audioToSpeak = "出来",
        pictureOptions = listOf(
            PictureOption("u21_s3_p1_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u21_s3_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u21_s3_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u21_s3_p1_p1_1", "keluar ke sini", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u21_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出去",
        targetPinyin = "chūqù",
        targetTranslation = "keluar ke sana",
        correctAnswer = "keluar ke sana",
        audioToSpeak = "出去",
        pictureOptions = listOf(
            PictureOption("u21_s3_p1_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u21_s3_p1_p2_1", "keluar ke sana", "", R.drawable.art_pos_out, true),
            PictureOption("u21_s3_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u21_s3_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u21_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s3_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u21_s3_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u21_s3_p1_q3_pc1_opt3", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s3_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u21_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s3_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u21_s3_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u21_s3_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u21_s3_p1_q3_pc2_opt4", "masuk ke sini", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u21_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s3_p1_q3_1", "出来", "chūlái", "keluar ke sini"),
            MatchPairItem("u21_s3_p1_q3_2", "出去", "chūqù", "keluar ke sana"),
            MatchPairItem("u21_s3_p1_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s3_p1_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar ke sini",
        sentenceWithBlank = "出来 (________)",
        targetHanzi = "出来",
        targetPinyin = "chūlái",
        correctAnswer = "chulai",
        keyboardKeys = listOf("c", "h", "u", "l", "a", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "出来"
    ),
    Exercise(
        id = "u21_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar ke sana",
        sentenceWithBlank = "出去 (________)",
        targetHanzi = "出去",
        targetPinyin = "chūqù",
        correctAnswer = "chuqu",
        keyboardKeys = listOf("c", "h", "u", "q", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出去"
    ),
    Exercise(
        id = "u21_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨停 了 太阳 出来 了",
        targetPinyin = "Yǔtíng le tàiyáng chūlái le",
        targetTranslation = "Hujan berhenti, matahari sudah keluar.",
        options = listOf(
            "Hujan berhenti, matahari sudah keluar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hujan berhenti, matahari sudah keluar.",
        audioToSpeak = "雨停了太阳出来了。"
    ),
    Exercise(
        id = "u21_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 想 出去 散步",
        targetPinyin = "Zhōumò wǒ xiǎng chūqù sànbù",
        targetTranslation = "Akhir pekan saya ingin keluar jalan santai.",
        options = listOf(
            "Akhir pekan saya ingin keluar jalan santai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya ingin keluar jalan santai.",
        audioToSpeak = "周末我想出去散步。"
    ),
    Exercise(
        id = "u21_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "雨停 了 太阳 出来 了",
        targetPinyin = "Yǔtíng le tàiyáng chūlái le",
        targetTranslation = "Hujan berhenti, matahari sudah keluar.",
        sentenceWithBlank = "Arti dari 「出来」 adalah ________.",
        options = listOf("masuk ke sini", "masuk", "masuk ke sana", "keluar ke sini"),
        correctAnswer = "keluar ke sini",
        audioToSpeak = "雨停了太阳出来了。"
    ),
    Exercise(
        id = "u21_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan berhenti, matahari sudah keluar.",
        targetHanzi = "雨停 了 太阳 出来 了",
        targetPinyin = "Yǔtíng le tàiyáng chūlái le",
        wordChips = listOf("了:le", "太阳:tàiyáng", "了:le", "出来:chūlái", "雨停:Yǔtíng"),
        correctAnswer = "雨停,了,太阳,出来,了",
        illustrationRes = 0,
        audioToSpeak = "雨停了太阳出来了。"
    ),
    Exercise(
        id = "u21_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya ingin keluar jalan santai.",
        targetHanzi = "周末 我 想 出去 散步",
        targetPinyin = "Zhōumò wǒ xiǎng chūqù sànbù",
        wordChips = listOf("想:xiǎng", "散步:sànbù", "出去:chūqù", "我:wǒ", "周末:Zhōumò"),
        correctAnswer = "周末,我,想,出去,散步",
        audioToSpeak = "周末我想出去散步。"
    )
)

val bab21Stage3Part2Exercises = listOf(
    Exercise(
        id = "u21_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出来",
        targetPinyin = "chūlái",
        targetTranslation = "keluar ke sini",
        correctAnswer = "keluar ke sini",
        audioToSpeak = "出来",
        pictureOptions = listOf(
            PictureOption("u21_s3_p2_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u21_s3_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u21_s3_p2_p1_1", "keluar ke sini", "", R.drawable.art_pos_out, true),
            PictureOption("u21_s3_p2_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u21_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出去",
        targetPinyin = "chūqù",
        targetTranslation = "keluar ke sana",
        correctAnswer = "keluar ke sana",
        audioToSpeak = "出去",
        pictureOptions = listOf(
            PictureOption("u21_s3_p2_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u21_s3_p2_p2_1", "keluar ke sana", "", R.drawable.art_pos_out, true),
            PictureOption("u21_s3_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u21_s3_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u21_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s3_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u21_s3_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u21_s3_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u21_s3_p2_q3_pc1_opt2", "masuk", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u21_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s3_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u21_s3_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u21_s3_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u21_s3_p2_q3_pc2_opt2", "masuk ke sini", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u21_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s3_p2_q3_1", "出来", "chūlái", "keluar ke sini"),
            MatchPairItem("u21_s3_p2_q3_2", "出去", "chūqù", "keluar ke sana"),
            MatchPairItem("u21_s3_p2_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s3_p2_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar ke sini",
        sentenceWithBlank = "出来 (________)",
        targetHanzi = "出来",
        targetPinyin = "chūlái",
        correctAnswer = "chulai",
        keyboardKeys = listOf("c", "h", "u", "l", "a", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "出来"
    ),
    Exercise(
        id = "u21_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar ke sana",
        sentenceWithBlank = "出去 (________)",
        targetHanzi = "出去",
        targetPinyin = "chūqù",
        correctAnswer = "chuqu",
        keyboardKeys = listOf("c", "h", "u", "q", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出去"
    ),
    Exercise(
        id = "u21_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在 楼下 等你 你快 出来 吧",
        targetPinyin = "Wǒzài lóuxià děngnǐ nǐkuài chūlái ba",
        targetTranslation = "Saya menunggu di bawah, kamu cepat keluar ya.",
        options = listOf(
            "Saya menunggu di bawah, kamu cepat keluar ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menunggu di bawah, kamu cepat keluar ya.",
        audioToSpeak = "我在楼下等你你快出来吧。"
    ),
    Exercise(
        id = "u21_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气这么 好别 老待在 屋里 出去 走走",
        targetPinyin = "Tiānqìzhème hǎobié lǎodāizài wūlǐ chūqù zǒuzou",
        targetTranslation = "Cuaca secerah ini jangan terus di kamar, keluarlah jalan-jalan.",
        options = listOf(
            "Cuaca secerah ini jangan terus di kamar, keluarlah jalan-jalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca secerah ini jangan terus di kamar, keluarlah jalan-jalan.",
        audioToSpeak = "天气这么好别老待在屋里出去走走。"
    ),
    Exercise(
        id = "u21_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我在 楼下 等你 你快 出来 吧",
        targetPinyin = "Wǒzài lóuxià děngnǐ nǐkuài chūlái ba",
        targetTranslation = "Saya menunggu di bawah, kamu cepat keluar ya.",
        sentenceWithBlank = "Arti dari 「出来」 adalah ________.",
        options = listOf("masuk", "keluar ke sini", "masuk ke sini", "masuk ke sana"),
        correctAnswer = "keluar ke sini",
        audioToSpeak = "我在楼下等你你快出来吧。"
    ),
    Exercise(
        id = "u21_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menunggu di bawah, kamu cepat keluar ya.",
        targetHanzi = "我在 楼下 等你 你快 出来 吧",
        targetPinyin = "Wǒzài lóuxià děngnǐ nǐkuài chūlái ba",
        wordChips = listOf("出来:chūlái", "楼下:lóuxià", "你快:nǐkuài", "我在:Wǒzài", "等你:děngnǐ", "吧:ba"),
        correctAnswer = "我在,楼下,等你,你快,出来,吧",
        illustrationRes = 0,
        audioToSpeak = "我在楼下等你你快出来吧。"
    ),
    Exercise(
        id = "u21_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cuaca secerah ini jangan terus di kamar, keluarlah jalan-jalan.",
        targetHanzi = "天气这么 好别 老待在 屋里 出去 走走",
        targetPinyin = "Tiānqìzhème hǎobié lǎodāizài wūlǐ chūqù zǒuzou",
        wordChips = listOf("出去:chūqù", "屋里:wūlǐ", "走走:zǒuzou", "天气这么:Tiānqìzhème", "老待在:lǎodāizài", "好别:hǎobié"),
        correctAnswer = "天气这么,好别,老待在,屋里,出去,走走",
        audioToSpeak = "天气这么好别老待在屋里出去走走。"
    )
)
