package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage6Part1Exercises = listOf(
    Exercise(
        id = "u93_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大夫说我没问题。",
        targetPinyin = "Dàifu shuō wǒ méi wèntí.",
        targetTranslation = "Dokter bilang saya tidak ada masalah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("没:méi", "我:wǒ", "说:shuō", "问题。:wèntí.", "大夫:Dàifu"),
        correctAnswer = "大夫,说,我,没,问题。",
        audioToSpeak = "大夫说我没问题。"
    ),
    Exercise(
        id = "u93_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雨天出门很不便。",
        targetPinyin = "Yǔtiān chūmén hěn búbiàn.",
        targetTranslation = "Saat hujan keluar rumah sangat merepotkan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不便。:búbiàn.", "很:hěn", "雨天:Yǔtiān", "出门:chūmén"),
        correctAnswer = "雨天,出门,很,不便。",
        audioToSpeak = "雨天出门很不便。"
    ),
    Exercise(
        id = "u93_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大夫说我没问题。",
        targetPinyin = "Dàifu shuō wǒ méi wèntí.",
        targetTranslation = "Dokter bilang saya tidak ada masalah.",
        sentenceWithBlank = "____ 说 我 没 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大夫:Dàifu", "问题。:wèntí.", "没:méi", "我:wǒ"),
        correctAnswer = "大夫,问题。",
        audioToSpeak = "大夫说我没问题。"
    ),
    Exercise(
        id = "u93_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雨天出门很不便。",
        targetPinyin = "Yǔtiān chūmén hěn búbiàn.",
        targetTranslation = "Saat hujan keluar rumah sangat merepotkan.",
        sentenceWithBlank = "____ 出门 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雨天:Yǔtiān", "不便。:búbiàn.", "很:hěn", "出门:chūmén"),
        correctAnswer = "雨天,不便。",
        audioToSpeak = "雨天出门很不便。"
    ),
    Exercise(
        id = "u93_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大夫",
        targetPinyin = "dàifu",
        targetTranslation = "Dokter / tabib",
        correctAnswer = "Dokter / tabib",
        audioToSpeak = "大夫",
        pictureOptions = listOf(
            PictureOption("u93_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u93_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u93_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u93_s6_p1_opt1_1", "Dokter / tabib", "", R.drawable.art_person_dokter, true)
        )
    ),

    Exercise(
        id = "u93_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不便",
        targetPinyin = "búbiàn",
        targetTranslation = "Tidak praktis / merepotkan",
        correctAnswer = "Tidak praktis / merepotkan",
        audioToSpeak = "不便",
        pictureOptions = listOf(
            PictureOption("u93_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u93_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u93_s6_p1_opt2_1", "Tidak praktis / merepotkan", "", R.drawable.art_log_question, true),
            PictureOption("u93_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u93_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "远离",
        targetPinyin = "yuǎnlí",
        targetTranslation = "Menjauhi / jauh dari",
        correctAnswer = "Menjauhi / jauh dari",
        audioToSpeak = "远离",
        pictureOptions = listOf(
            PictureOption("u93_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u93_s6_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u93_s6_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u93_s6_p1_q3_pc1_opt2", "Menjauhi / jauh dari", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u93_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s6_p1_m3_1", "大夫", "dàifu", "Dokter / tabib"),
            MatchPairItem("u93_s6_p1_m3_2", "不便", "búbiàn", "Tidak praktis / merepotkan"),
            MatchPairItem("u93_s6_p1_m3_3", "远离", "yuǎnlí", "Menjauhi / jauh dari")
        )
    ),

    Exercise(
        id = "u93_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dokter / tabib",
        sentenceWithBlank = "大夫 (________)",
        targetHanzi = "大夫",
        targetPinyin = "dàifu",
        correctAnswer = "daifu",
        keyboardKeys = listOf("d", "a", "i", "f", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "大夫"
    ),

    Exercise(
        id = "u93_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak praktis / merepotkan",
        sentenceWithBlank = "不便 (________)",
        targetHanzi = "不便",
        targetPinyin = "búbiàn",
        correctAnswer = "bubian",
        keyboardKeys = listOf("b", "u", "i", "a", "n", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "不便"
    ),

    Exercise(
        id = "u93_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大夫 说 我 没 问题。",
        targetPinyin = "Dàifu shuō wǒ méi wèntí.",
        targetTranslation = "Dokter bilang saya tidak ada masalah.",
        correctAnswer = "Dokter bilang saya tidak ada masalah.",
        audioToSpeak = "大夫说我没问题。",
        options = listOf(
            "Dokter bilang saya tidak ada masalah.",
            "Silakan tinggalkan nomor teleponmu.",
            "Tolong sisakan secangkir teh untuk saya.",
            "Perjalanan kali ini meninggalkan kesan baik."
        )
    ),

    Exercise(
        id = "u93_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "雨天 出门 很 不便。",
        targetPinyin = "Yǔtiān chūmén hěn búbiàn.",
        targetTranslation = "Saat hujan keluar rumah sangat merepotkan.",
        correctAnswer = "Saat hujan keluar rumah sangat merepotkan.",
        illustrationRes = 0,
        audioToSpeak = "雨天出门很不便。",
        options = listOf(
            "Saat hujan keluar rumah sangat merepotkan.",
            "Dokter bilang saya tidak ada masalah.",
            "Semua orang harus menjauhi tempat yang berbahaya.",
            "Kalau sakit harus cepat periksa ke dokter."
        )
    ),

    Exercise(
        id = "u93_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter bilang saya tidak ada masalah.",
        targetHanzi = "大夫 说 我 没 问题。",
        targetPinyin = "Dàifu shuō wǒ méi wèntí.",
        wordChips = listOf("没:méi", "我:wǒ", "说:shuō", "问题。:wèntí.", "大夫:Dàifu"),
        correctAnswer = "大夫,说,我,没,问题。",
        illustrationRes = 0,
        audioToSpeak = "大夫说我没问题。"
    ),

    Exercise(
        id = "u93_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat hujan keluar rumah sangat merepotkan.",
        targetHanzi = "雨天 出门 很 不便。",
        targetPinyin = "Yǔtiān chūmén hěn búbiàn.",
        wordChips = listOf("不便。:búbiàn.", "很:hěn", "雨天:Yǔtiān", "出门:chūmén"),
        correctAnswer = "雨天,出门,很,不便。",
        audioToSpeak = "雨天出门很不便。"
    )
)

val bab93Stage6Part2Exercises = listOf(
    Exercise(
        id = "u93_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不便",
        targetPinyin = "búbiàn",
        targetTranslation = "Tidak praktis / merepotkan",
        correctAnswer = "Tidak praktis / merepotkan",
        audioToSpeak = "不便",
        pictureOptions = listOf(
            PictureOption("u93_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u93_s6_p2_opt1_1", "Tidak praktis / merepotkan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u93_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u93_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u93_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "远离",
        targetPinyin = "yuǎnlí",
        targetTranslation = "Menjauhi / jauh dari",
        correctAnswer = "Menjauhi / jauh dari",
        audioToSpeak = "远离",
        pictureOptions = listOf(
            PictureOption("u93_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u93_s6_p2_opt2_1", "Menjauhi / jauh dari", "", R.drawable.art_tour_travel, true),
            PictureOption("u93_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u93_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u93_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大夫",
        targetPinyin = "dàifu",
        targetTranslation = "Dokter / tabib",
        correctAnswer = "Dokter / tabib",
        audioToSpeak = "大夫",
        pictureOptions = listOf(
            PictureOption("u93_s6_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u93_s6_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u93_s6_p2_q3_pc1_opt2", "Dokter / tabib", "", R.drawable.art_person_dokter, true),
            PictureOption("u93_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u93_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s6_p2_m3_1", "大夫", "dàifu", "Dokter / tabib"),
            MatchPairItem("u93_s6_p2_m3_2", "不便", "búbiàn", "Tidak praktis / merepotkan"),
            MatchPairItem("u93_s6_p2_m3_3", "远离", "yuǎnlí", "Menjauhi / jauh dari")
        )
    ),

    Exercise(
        id = "u93_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak praktis / merepotkan",
        sentenceWithBlank = "不便 (________)",
        targetHanzi = "不便",
        targetPinyin = "búbiàn",
        correctAnswer = "bubian",
        keyboardKeys = listOf("b", "u", "i", "a", "n", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "不便"
    ),

    Exercise(
        id = "u93_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjauhi / jauh dari",
        sentenceWithBlank = "远离 (________)",
        targetHanzi = "远离",
        targetPinyin = "yuǎnlí",
        correctAnswer = "yuanli",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "远离"
    ),

    Exercise(
        id = "u93_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 要 远离 危险 的 地方。",
        targetPinyin = "Dàjiā yào yuǎnlí wēixiǎn de dìfang.",
        targetTranslation = "Semua orang harus menjauhi tempat yang berbahaya.",
        correctAnswer = "Semua orang harus menjauhi tempat yang berbahaya.",
        audioToSpeak = "大家要远离危险的地方。",
        options = listOf(
            "Semua orang harus menjauhi tempat yang berbahaya.",
            "Tolong sisakan secangkir teh untuk saya.",
            "Perjalanan kali ini meninggalkan kesan baik.",
            "Saya percaya diri pada diri sendiri."
        )
    ),

    Exercise(
        id = "u93_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "生病 了 要 快 看 大夫。",
        targetPinyin = "Shēngbìng le yào kuài kàn dàifu.",
        targetTranslation = "Kalau sakit harus cepat periksa ke dokter.",
        correctAnswer = "Kalau sakit harus cepat periksa ke dokter.",
        illustrationRes = 0,
        audioToSpeak = "生病了要快看大夫。",
        options = listOf(
            "Kalau sakit harus cepat periksa ke dokter.",
            "Saat hujan keluar rumah sangat merepotkan.",
            "Semua orang harus menjauhi tempat yang berbahaya.",
            "Lari saya tidak secepat dia."
        )
    ),

    Exercise(
        id = "u93_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang harus menjauhi tempat yang berbahaya.",
        targetHanzi = "大家 要 远离 危险 的 地方。",
        targetPinyin = "Dàjiā yào yuǎnlí wēixiǎn de dìfang.",
        wordChips = listOf("危险:wēixiǎn", "要:yào", "的:de", "地方。:dìfang.", "远离:yuǎnlí", "大家:Dàjiā"),
        correctAnswer = "大家,要,远离,危险,的,地方。",
        illustrationRes = 0,
        audioToSpeak = "大家要远离危险的地方。"
    ),

    Exercise(
        id = "u93_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau sakit harus cepat periksa ke dokter.",
        targetHanzi = "生病 了 要 快 看 大夫。",
        targetPinyin = "Shēngbìng le yào kuài kàn dàifu.",
        wordChips = listOf("生病:Shēngbìng", "要:yào", "看:kàn", "了:le", "大夫。:dàifu.", "快:kuài"),
        correctAnswer = "生病,了,要,快,看,大夫。",
        audioToSpeak = "生病了要快看大夫。"
    )
)
