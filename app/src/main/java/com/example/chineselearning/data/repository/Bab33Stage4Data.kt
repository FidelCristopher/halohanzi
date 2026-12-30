package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 33 - Stage 4: Sepasang, Menyikat & Menukar
 * Kosakata: 双 (shuāng), 刷 (shuā), 换 (huàn)
 */

val bab33Stage4Part1Exercises = listOf(
    Exercise(
        id = "u33_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了一双新鞋",
        targetPinyin = "Wǒ mǎile yì shuāng xīnxié",
        targetTranslation = "Saya membeli sepasang sepatu baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:yì", "买了:mǎile", "双:shuāng", "新鞋:xīnxié", "我:Wǒ"),
        correctAnswer = "我,买了,一,双,新鞋",
        audioToSpeak = "我买了一双新鞋。"
    ),
    Exercise(
        id = "u33_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我换个大号",
        targetPinyin = "Qǐngbāng wǒ huàn gè dàhào",
        targetTranslation = "Tolong tukarkan saya dengan ukuran lebih besar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("个:gè", "请帮:Qǐngbāng", "换:huàn", "大号:dàhào", "我:wǒ"),
        correctAnswer = "请帮,我,换,个,大号",
        audioToSpeak = "请帮我换个大号。"
    ),
    Exercise(
        id = "u33_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了一双新鞋",
        targetPinyin = "Wǒ mǎile yì shuāng xīnxié",
        targetTranslation = "Saya membeli sepasang sepatu baru.",
        sentenceWithBlank = "____ 买了 一 双 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "新鞋:xīnxié", "一:yì", "买了:mǎile"),
        correctAnswer = "我,新鞋",
        audioToSpeak = "我买了一双新鞋。"
    ),
    Exercise(
        id = "u33_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我换个大号",
        targetPinyin = "Qǐngbāng wǒ huàn gè dàhào",
        targetTranslation = "Tolong tukarkan saya dengan ukuran lebih besar.",
        sentenceWithBlank = "____ 我 换 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请帮:Qǐngbāng", "大号:dàhào", "个:gè", "换:huàn"),
        correctAnswer = "请帮,大号",
        audioToSpeak = "请帮我换个大号。"
    ),
    Exercise(
        id = "u33_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "双",
        targetPinyin = "shuāng",
        targetTranslation = "pasang (sepatu/kaus kaki)",
        correctAnswer = "pasang (sepatu/kaus kaki)",
        audioToSpeak = "双",
        pictureOptions = listOf(
            PictureOption("u33_s4_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s4_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u33_s4_p1_p1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u33_s4_p1_p1_1", "pasang (sepatu/kaus kaki)", "", R.drawable.art_cloth_shoes, true)
        )
    ),
    Exercise(
        id = "u33_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刷",
        targetPinyin = "shuā",
        targetTranslation = "menyikat / menggesek kartu",
        correctAnswer = "menyikat / menggesek kartu",
        audioToSpeak = "刷",
        pictureOptions = listOf(
            PictureOption("u33_s4_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s4_p1_p2_1", "menyikat / menggesek kartu", "", R.drawable.art_tour_passport, true),
            PictureOption("u33_s4_p1_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u33_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u33_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s4_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u33_s4_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u33_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u33_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s4_p1_q3_pc2_opt2", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s4_p1_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u33_s4_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u33_s4_p1_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u33_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p1_q3_1", "双", "shuāng", "pasang (sepatu/kaus kaki)"),
            MatchPairItem("u33_s4_p1_q3_2", "刷", "shuā", "menyikat / menggesek kartu"),
            MatchPairItem("u33_s4_p1_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s4_p1_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasang (sepatu/kaus kaki)",
        sentenceWithBlank = "双 (________)",
        targetHanzi = "双",
        targetPinyin = "shuāng",
        correctAnswer = "shuang",
        keyboardKeys = listOf("s", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "双"
    ),
    Exercise(
        id = "u33_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyikat / menggesek kartu",
        sentenceWithBlank = "刷 (________)",
        targetHanzi = "刷",
        targetPinyin = "shuā",
        correctAnswer = "shua",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "刷"
    ),
    Exercise(
        id = "u33_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买了 一 双 新鞋",
        targetPinyin = "Wǒ mǎile yì shuāng xīnxié",
        targetTranslation = "Saya membeli sepasang sepatu baru.",
        options = listOf(
            "Saya membeli sepasang sepatu baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli sepasang sepatu baru.",
        audioToSpeak = "我买了一双新鞋。"
    ),
    Exercise(
        id = "u33_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请帮 我 换 个 大号",
        targetPinyin = "Qǐngbāng wǒ huàn gè dàhào",
        targetTranslation = "Tolong tukarkan saya dengan ukuran lebih besar.",
        options = listOf(
            "Tolong tukarkan saya dengan ukuran lebih besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tukarkan saya dengan ukuran lebih besar.",
        audioToSpeak = "请帮我换个大号。"
    ),
    Exercise(
        id = "u33_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 买了 一 双 新鞋",
        targetPinyin = "Wǒ mǎile yì shuāng xīnxié",
        targetTranslation = "Saya membeli sepasang sepatu baru.",
        sentenceWithBlank = "Saya membeli sepasang ________ baru.",
        options = listOf("mantel panjang", "baju atasan", "pasang (sepatu", "kemeja"),
        correctAnswer = "pasang (sepatu",
        audioToSpeak = "我买了一双新鞋。"
    ),
    Exercise(
        id = "u33_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli sepasang sepatu baru.",
        targetHanzi = "我 买了 一 双 新鞋",
        targetPinyin = "Wǒ mǎile yì shuāng xīnxié",
        wordChips = listOf("一:yì", "买了:mǎile", "双:shuāng", "新鞋:xīnxié", "我:Wǒ"),
        correctAnswer = "我,买了,一,双,新鞋",
        illustrationRes = 0,
        audioToSpeak = "我买了一双新鞋。"
    ),
    Exercise(
        id = "u33_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong tukarkan saya dengan ukuran lebih besar.",
        targetHanzi = "请帮 我 换 个 大号",
        targetPinyin = "Qǐngbāng wǒ huàn gè dàhào",
        wordChips = listOf("个:gè", "请帮:Qǐngbāng", "换:huàn", "大号:dàhào", "我:wǒ"),
        correctAnswer = "请帮,我,换,个,大号",
        audioToSpeak = "请帮我换个大号。"
    )
)

val bab33Stage4Part2Exercises = listOf(
    Exercise(
        id = "u33_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刷",
        targetPinyin = "shuā",
        targetTranslation = "menyikat / menggesek kartu",
        correctAnswer = "menyikat / menggesek kartu",
        audioToSpeak = "刷",
        pictureOptions = listOf(
            PictureOption("u33_s4_p2_p1_1", "menyikat / menggesek kartu", "", R.drawable.art_tour_passport, true),
            PictureOption("u33_s4_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s4_p2_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u33_s4_p2_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u33_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "换",
        targetPinyin = "huàn",
        targetTranslation = "mengganti / menukar",
        correctAnswer = "mengganti / menukar",
        audioToSpeak = "换",
        pictureOptions = listOf(
            PictureOption("u33_s4_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u33_s4_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u33_s4_p2_p2_1", "mengganti / menukar", "", R.drawable.art_food_restaurant, true),
            PictureOption("u33_s4_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u33_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s4_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s4_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u33_s4_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u33_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u33_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s4_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u33_s4_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u33_s4_p2_q3_pc2_opt1", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s4_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u33_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p2_q3_1", "刷", "shuā", "menyikat / menggesek kartu"),
            MatchPairItem("u33_s4_p2_q3_2", "换", "huàn", "mengganti / menukar"),
            MatchPairItem("u33_s4_p2_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s4_p2_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyikat / menggesek kartu",
        sentenceWithBlank = "刷 (________)",
        targetHanzi = "刷",
        targetPinyin = "shuā",
        correctAnswer = "shua",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "刷"
    ),
    Exercise(
        id = "u33_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengganti / menukar",
        sentenceWithBlank = "换 (________)",
        targetHanzi = "换",
        targetPinyin = "huàn",
        correctAnswer = "huan",
        keyboardKeys = listOf("h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "换"
    ),
    Exercise(
        id = "u33_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐地铁 可以 直接刷 手机进站 非常 方便",
        targetPinyin = "Zuòdìtiě kěyǐ zhíjiēshuā shǒujījìnzhàn fēicháng fāngbiàn",
        targetTranslation = "Naik MRT bisa langsung tap ponsel masuk stasiun, sangat praktis.",
        options = listOf(
            "Naik MRT bisa langsung tap ponsel masuk stasiun, sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik MRT bisa langsung tap ponsel masuk stasiun, sangat praktis.",
        audioToSpeak = "坐地铁可以直接刷手机进站非常方便。"
    ),
    Exercise(
        id = "u33_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "淋了雨 回家 赶紧 换一 身干 衣服",
        targetPinyin = "Línleyǔ huíjiā gǎnjǐn huànyì shēngān yīfu",
        targetTranslation = "Setelah kehujanan pulang ke rumah cepat ganti baju kering.",
        options = listOf(
            "Setelah kehujanan pulang ke rumah cepat ganti baju kering.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kehujanan pulang ke rumah cepat ganti baju kering.",
        audioToSpeak = "淋了雨回家赶紧换一身干衣服。"
    ),
    Exercise(
        id = "u33_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坐地铁 可以 直接刷 手机进站 非常 方便",
        targetPinyin = "Zuòdìtiě kěyǐ zhíjiēshuā shǒujījìnzhàn fēicháng fāngbiàn",
        targetTranslation = "Naik MRT bisa langsung tap ponsel masuk stasiun, sangat praktis.",
        sentenceWithBlank = "Arti dari 「刷」 adalah ________.",
        options = listOf("baju atasan", "menyikat", "mantel panjang", "kemeja"),
        correctAnswer = "menyikat",
        audioToSpeak = "坐地铁可以直接刷手机进站非常方便。"
    ),
    Exercise(
        id = "u33_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik MRT bisa langsung tap ponsel masuk stasiun, sangat praktis.",
        targetHanzi = "坐地铁 可以 直接刷 手机进站 非常 方便",
        targetPinyin = "Zuòdìtiě kěyǐ zhíjiēshuā shǒujījìnzhàn fēicháng fāngbiàn",
        wordChips = listOf("非常:fēicháng", "可以:kěyǐ", "手机进站:shǒujījìnzhàn", "坐地铁:Zuòdìtiě", "方便:fāngbiàn", "直接刷:zhíjiēshuā"),
        correctAnswer = "坐地铁,可以,直接刷,手机进站,非常,方便",
        illustrationRes = 0,
        audioToSpeak = "坐地铁可以直接刷手机进站非常方便。"
    ),
    Exercise(
        id = "u33_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah kehujanan pulang ke rumah cepat ganti baju kering.",
        targetHanzi = "淋了雨 回家 赶紧 换一 身干 衣服",
        targetPinyin = "Línleyǔ huíjiā gǎnjǐn huànyì shēngān yīfu",
        wordChips = listOf("身干:shēngān", "淋了雨:Línleyǔ", "赶紧:gǎnjǐn", "换一:huànyì", "回家:huíjiā", "衣服:yīfu"),
        correctAnswer = "淋了雨,回家,赶紧,换一,身干,衣服",
        audioToSpeak = "淋了雨回家赶紧换一身干衣服。"
    )
)
