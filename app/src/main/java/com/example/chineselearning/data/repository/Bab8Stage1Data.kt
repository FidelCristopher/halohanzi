package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 1: Membeli, Menjual & Barang
 * Kosakata: 买 (mǎi), 卖 (mài), 东西 (dōngxi)
 */

val bab8Stage1Part1Exercises = listOf(
    Exercise(
        id = "u8_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想买些水果",
        targetPinyin = "Wǒ xiǎng mǎi xiē shuǐguǒ",
        targetTranslation = "Saya ingin membeli sedikit buah.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("买:mǎi", "水果:shuǐguǒ", "想:xiǎng", "我:Wǒ", "些:xiē"),
        correctAnswer = "我,想,买,些,水果",
        audioToSpeak = "我想买些水果。"
    ),
    Exercise(
        id = "u8_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店卖什么",
        targetPinyin = "Zhè jiā diàn mài shénme",
        targetTranslation = "Toko ini menjual apa?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("家:jiā", "店:diàn", "卖:mài", "这:Zhè", "什么:shénme"),
        correctAnswer = "这,家,店,卖,什么",
        audioToSpeak = "这家店卖什么。"
    ),
    Exercise(
        id = "u8_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想买些水果",
        targetPinyin = "Wǒ xiǎng mǎi xiē shuǐguǒ",
        targetTranslation = "Saya ingin membeli sedikit buah.",
        sentenceWithBlank = "____ 想 买 些 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "水果:shuǐguǒ", "买:mǎi", "想:xiǎng"),
        correctAnswer = "我,水果",
        audioToSpeak = "我想买些水果。"
    ),
    Exercise(
        id = "u8_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店卖什么",
        targetPinyin = "Zhè jiā diàn mài shénme",
        targetTranslation = "Toko ini menjual apa?",
        sentenceWithBlank = "____ 家 店 卖 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "什么:shénme", "家:jiā", "店:diàn"),
        correctAnswer = "这,什么",
        audioToSpeak = "这家店卖什么。"
    ),
    Exercise(
        id = "u8_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s1_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u8_s1_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u8_s1_p1_p1_1", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s1_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u8_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s1_p1_p2_1", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s1_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u8_s1_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u8_s1_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u8_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东西",
        targetPinyin = "dōngxi",
        targetTranslation = "barang / sesuatu",
        correctAnswer = "barang / sesuatu",
        audioToSpeak = "东西",
        pictureOptions = listOf(
            PictureOption("u8_s1_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u8_s1_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u8_s1_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u8_s1_p1_q3_pc1_opt2", "barang / sesuatu", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商店",
        targetPinyin = "shāngdiàn",
        targetTranslation = "toko",
        correctAnswer = "toko",
        audioToSpeak = "商店",
        pictureOptions = listOf(
            PictureOption("u8_s1_p1_q3_pc2_opt1", "toko", "", R.drawable.art_shop_store, true),
            PictureOption("u8_s1_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u8_s1_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s1_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u8_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s1_p1_q3_1", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s1_p1_q3_2", "卖", "mài", "menjual"),
            MatchPairItem("u8_s1_p1_q3_3", "东西", "dōngxi", "barang / sesuatu"),
            MatchPairItem("u8_s1_p1_q3_4", "商店", "shāngdiàn", "toko")
        )
    ),
    Exercise(
        id = "u8_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membeli",
        sentenceWithBlank = "买 (________)",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "买"
    ),
    Exercise(
        id = "u8_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjual",
        sentenceWithBlank = "卖 (________)",
        targetHanzi = "卖",
        targetPinyin = "mài",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "卖"
    ),
    Exercise(
        id = "u8_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 买 些 水果",
        targetPinyin = "Wǒ xiǎng mǎi xiē shuǐguǒ",
        targetTranslation = "Saya ingin membeli sedikit buah.",
        options = listOf(
            "Saya ingin membeli sedikit buah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya ingin membeli sedikit buah.",
        audioToSpeak = "我想买些水果。"
    ),
    Exercise(
        id = "u8_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 店 卖 什么",
        targetPinyin = "Zhè jiā diàn mài shénme",
        targetTranslation = "Toko ini menjual apa?",
        options = listOf(
            "Toko ini menjual apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko ini menjual apa?",
        audioToSpeak = "这家店卖什么。"
    ),
    Exercise(
        id = "u8_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 想 买 些 水果",
        targetPinyin = "Wǒ xiǎng mǎi xiē shuǐguǒ",
        targetTranslation = "Saya ingin membeli sedikit buah.",
        sentenceWithBlank = "Saya ingin ________ sedikit buah.",
        options = listOf("toko", "barang", "menjual", "membeli"),
        correctAnswer = "membeli",
        audioToSpeak = "我想买些水果。"
    ),
    Exercise(
        id = "u8_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin membeli sedikit buah.",
        targetHanzi = "我 想 买 些 水果",
        targetPinyin = "Wǒ xiǎng mǎi xiē shuǐguǒ",
        wordChips = listOf("买:mǎi", "水果:shuǐguǒ", "想:xiǎng", "我:Wǒ", "些:xiē"),
        correctAnswer = "我,想,买,些,水果",
        illustrationRes = 0,
        audioToSpeak = "我想买些水果。"
    ),
    Exercise(
        id = "u8_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toko ini menjual apa?",
        targetHanzi = "这 家 店 卖 什么",
        targetPinyin = "Zhè jiā diàn mài shénme",
        wordChips = listOf("家:jiā", "店:diàn", "卖:mài", "这:Zhè", "什么:shénme"),
        correctAnswer = "这,家,店,卖,什么",
        audioToSpeak = "这家店卖什么。"
    )
)

val bab8Stage1Part2Exercises = listOf(
    Exercise(
        id = "u8_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s1_p2_p1_1", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s1_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u8_s1_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u8_s1_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u8_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东西",
        targetPinyin = "dōngxi",
        targetTranslation = "barang / sesuatu",
        correctAnswer = "barang / sesuatu",
        audioToSpeak = "东西",
        pictureOptions = listOf(
            PictureOption("u8_s1_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u8_s1_p2_p2_1", "barang / sesuatu", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s1_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u8_s1_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u8_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s1_p2_q3_pc1_opt1", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s1_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u8_s1_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s1_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u8_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商店",
        targetPinyin = "shāngdiàn",
        targetTranslation = "toko",
        correctAnswer = "toko",
        audioToSpeak = "商店",
        pictureOptions = listOf(
            PictureOption("u8_s1_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u8_s1_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u8_s1_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u8_s1_p2_q3_pc2_opt3", "toko", "", R.drawable.art_shop_store, true)
        )
    ),
    Exercise(
        id = "u8_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s1_p2_q3_1", "卖", "mài", "menjual"),
            MatchPairItem("u8_s1_p2_q3_2", "东西", "dōngxi", "barang / sesuatu"),
            MatchPairItem("u8_s1_p2_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s1_p2_q3_4", "商店", "shāngdiàn", "toko")
        )
    ),
    Exercise(
        id = "u8_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjual",
        sentenceWithBlank = "卖 (________)",
        targetHanzi = "卖",
        targetPinyin = "mài",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "卖"
    ),
    Exercise(
        id = "u8_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barang / sesuatu",
        sentenceWithBlank = "东西 (________)",
        targetHanzi = "东西",
        targetPinyin = "dōngxi",
        correctAnswer = "dongxi",
        keyboardKeys = listOf("d", "o", "n", "g", "x", "i", "a", "e", "u", "b", "h", "j"),
        audioToSpeak = "东西"
    ),
    Exercise(
        id = "u8_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我和 朋友去 商场 买 东西",
        targetPinyin = "Zhōumò wǒhé péngyouqù shāngchǎng mǎi dōngxi",
        targetTranslation = "Akhir pekan saya dan teman pergi belanja ke mal.",
        options = listOf(
            "Akhir pekan saya dan teman pergi belanja ke mal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya dan teman pergi belanja ke mal.",
        audioToSpeak = "周末我和朋友去商场买东西。"
    ),
    Exercise(
        id = "u8_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那家 小店 卖的 东西 又好又 便宜",
        targetPinyin = "Nàjiā xiǎodiàn màide dōngxi yòuhǎoyòu piányi",
        targetTranslation = "Barang yang dijual toko kecil itu bagus sekaligus murah.",
        options = listOf(
            "Barang yang dijual toko kecil itu bagus sekaligus murah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barang yang dijual toko kecil itu bagus sekaligus murah.",
        audioToSpeak = "那家小店卖的东西又好又便宜。"
    ),
    Exercise(
        id = "u8_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我和 朋友去 商场 买 东西",
        targetPinyin = "Zhōumò wǒhé péngyouqù shāngchǎng mǎi dōngxi",
        targetTranslation = "Akhir pekan saya dan teman pergi belanja ke mal.",
        sentenceWithBlank = "Arti dari 「卖」 adalah ________.",
        options = listOf("barang", "menjual", "membeli", "toko"),
        correctAnswer = "menjual",
        audioToSpeak = "周末我和朋友去商场买东西。"
    ),
    Exercise(
        id = "u8_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya dan teman pergi belanja ke mal.",
        targetHanzi = "周末 我和 朋友去 商场 买 东西",
        targetPinyin = "Zhōumò wǒhé péngyouqù shāngchǎng mǎi dōngxi",
        wordChips = listOf("商场:shāngchǎng", "买:mǎi", "东西:dōngxi", "朋友去:péngyouqù", "周末:Zhōumò", "我和:wǒhé"),
        correctAnswer = "周末,我和,朋友去,商场,买,东西",
        illustrationRes = 0,
        audioToSpeak = "周末我和朋友去商场买东西。"
    ),
    Exercise(
        id = "u8_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Barang yang dijual toko kecil itu bagus sekaligus murah.",
        targetHanzi = "那家 小店 卖的 东西 又好又 便宜",
        targetPinyin = "Nàjiā xiǎodiàn màide dōngxi yòuhǎoyòu piányi",
        wordChips = listOf("小店:xiǎodiàn", "东西:dōngxi", "便宜:piányi", "那家:Nàjiā", "又好又:yòuhǎoyòu", "卖的:màide"),
        correctAnswer = "那家,小店,卖的,东西,又好又,便宜",
        audioToSpeak = "那家小店卖的东西又好又便宜。"
    )
)
