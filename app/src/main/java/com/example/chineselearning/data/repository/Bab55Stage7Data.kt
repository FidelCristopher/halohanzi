package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 55 - Stage 7: Berbeda & Yang Lain
 * Kosakata: 不同 (bùtóng), 别的 (biéde)
 */

val bab55Stage7Part1Exercises = listOf(
    Exercise(
        id = "u55_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个人的想法都不同",
        targetPinyin = "Měigèrén de xiǎngfǎ dōu bùtóng",
        targetTranslation = "Pemikiran setiap orang berbeda-beda.",
        dialogueSpeakerText = "除了这本你还要别的吗",
        dialogueSpeakerPinyin = "Chúle zhèběn nǐháiyào biéde ma",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不同:bùtóng", "每个人:Měigèrén", "想法:xiǎngfǎ", "都:dōu", "的:de"),
        correctAnswer = "每个人,的,想法,都,不同",
        audioToSpeak = "每个人的想法都不同。"
    ),
    Exercise(
        id = "u55_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "除了这本你还要别的吗",
        targetPinyin = "Chúle zhèběn nǐháiyào biéde ma",
        targetTranslation = "Selain buku ini apakah kamu masih mau yang lain?",
        dialogueSpeakerText = "每个人的想法都不同",
        dialogueSpeakerPinyin = "Měigèrén de xiǎngfǎ dōu bùtóng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("别的:biéde", "吗:ma", "这本:zhèběn", "你还要:nǐháiyào", "除了:Chúle"),
        correctAnswer = "除了,这本,你还要,别的,吗",
        audioToSpeak = "除了这本你还要别的吗。"
    ),
    Exercise(
        id = "u55_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个人的想法都不同",
        targetPinyin = "Měigèrén de xiǎngfǎ dōu bùtóng",
        targetTranslation = "Pemikiran setiap orang berbeda-beda.",
        sentenceWithBlank = "____ 的 想法 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每个人:Měigèrén", "不同:bùtóng", "想法:xiǎngfǎ", "都:dōu"),
        correctAnswer = "每个人,不同",
        audioToSpeak = "每个人的想法都不同。"
    ),
    Exercise(
        id = "u55_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "除了这本你还要别的吗",
        targetPinyin = "Chúle zhèběn nǐháiyào biéde ma",
        targetTranslation = "Selain buku ini apakah kamu masih mau yang lain?",
        sentenceWithBlank = "____ 这本 你还要 别的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("除了:Chúle", "吗:ma", "别的:biéde", "这本:zhèběn"),
        correctAnswer = "除了,吗",
        audioToSpeak = "除了这本你还要别的吗。"
    ),
    Exercise(
        id = "u55_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不同",
        targetPinyin = "bùtóng",
        targetTranslation = "berbeda",
        correctAnswer = "berbeda",
        audioToSpeak = "不同",
        pictureOptions = listOf(
            PictureOption("u55_s7_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u55_s7_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u55_s7_p1_p1_1", "berbeda", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s7_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u55_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别的",
        targetPinyin = "biéde",
        targetTranslation = "yang lain",
        correctAnswer = "yang lain",
        audioToSpeak = "别的",
        pictureOptions = listOf(
            PictureOption("u55_s7_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u55_s7_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u55_s7_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u55_s7_p1_p2_1", "yang lain", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u55_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s7_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s7_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u55_s7_p1_q3_pc1_opt1", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s7_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u55_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s7_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u55_s7_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u55_s7_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u55_s7_p1_q3_pc2_opt1", "umumnya / biasanya", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u55_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s7_p1_q3_1", "不同", "bùtóng", "berbeda"),
            MatchPairItem("u55_s7_p1_q3_2", "别的", "biéde", "yang lain"),
            MatchPairItem("u55_s7_p1_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s7_p1_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbeda",
        sentenceWithBlank = "不同 (________)",
        targetHanzi = "不同",
        targetPinyin = "bùtóng",
        correctAnswer = "butong",
        keyboardKeys = listOf("b", "u", "t", "o", "n", "g", "a", "e", "i", "d", "h", "j"),
        audioToSpeak = "不同"
    ),
    Exercise(
        id = "u55_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang lain",
        sentenceWithBlank = "别的 (________)",
        targetHanzi = "别的",
        targetPinyin = "biéde",
        correctAnswer = "biede",
        keyboardKeys = listOf("b", "i", "e", "d", "a", "o", "u", "g", "h", "j", "l", "m"),
        audioToSpeak = "别的"
    ),
    Exercise(
        id = "u55_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个人 的 想法 都 不同",
        targetPinyin = "Měigèrén de xiǎngfǎ dōu bùtóng",
        targetTranslation = "Pemikiran setiap orang berbeda-beda.",
        options = listOf(
            "Pemikiran setiap orang berbeda-beda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemikiran setiap orang berbeda-beda.",
        audioToSpeak = "每个人的想法都不同。"
    ),
    Exercise(
        id = "u55_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除了 这本 你还要 别的 吗",
        targetPinyin = "Chúle zhèběn nǐháiyào biéde ma",
        targetTranslation = "Selain buku ini apakah kamu masih mau yang lain?",
        options = listOf(
            "Selain buku ini apakah kamu masih mau yang lain?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selain buku ini apakah kamu masih mau yang lain?",
        audioToSpeak = "除了这本你还要别的吗。"
    ),
    Exercise(
        id = "u55_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每个人 的 想法 都 不同",
        targetPinyin = "Měigèrén de xiǎngfǎ dōu bùtóng",
        targetTranslation = "Pemikiran setiap orang berbeda-beda.",
        sentenceWithBlank = "Pemikiran setiap orang ________-beda.",
        options = listOf("umumnya", "berbeda", "utama", "terus-menerus"),
        correctAnswer = "berbeda",
        audioToSpeak = "每个人的想法都不同。"
    ),
    Exercise(
        id = "u55_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemikiran setiap orang berbeda-beda.",
        targetHanzi = "每个人 的 想法 都 不同",
        targetPinyin = "Měigèrén de xiǎngfǎ dōu bùtóng",
        wordChips = listOf("不同:bùtóng", "每个人:Měigèrén", "想法:xiǎngfǎ", "都:dōu", "的:de"),
        correctAnswer = "每个人,的,想法,都,不同",
        illustrationRes = 0,
        audioToSpeak = "每个人的想法都不同。"
    ),
    Exercise(
        id = "u55_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selain buku ini apakah kamu masih mau yang lain?",
        targetHanzi = "除了 这本 你还要 别的 吗",
        targetPinyin = "Chúle zhèběn nǐháiyào biéde ma",
        wordChips = listOf("别的:biéde", "吗:ma", "这本:zhèběn", "你还要:nǐháiyào", "除了:Chúle"),
        correctAnswer = "除了,这本,你还要,别的,吗",
        audioToSpeak = "除了这本你还要别的吗。"
    )
)

val bab55Stage7Part2Exercises = listOf(
    Exercise(
        id = "u55_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不同",
        targetPinyin = "bùtóng",
        targetTranslation = "berbeda",
        correctAnswer = "berbeda",
        audioToSpeak = "不同",
        pictureOptions = listOf(
            PictureOption("u55_s7_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u55_s7_p2_p1_1", "berbeda", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s7_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u55_s7_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u55_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别的",
        targetPinyin = "biéde",
        targetTranslation = "yang lain",
        correctAnswer = "yang lain",
        audioToSpeak = "别的",
        pictureOptions = listOf(
            PictureOption("u55_s7_p2_p2_1", "yang lain", "", R.drawable.art_mod_wrong, true),
            PictureOption("u55_s7_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u55_s7_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u55_s7_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u55_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s7_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u55_s7_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u55_s7_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u55_s7_p2_q3_pc1_opt1", "utama / pokok", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u55_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s7_p2_q3_pc2_opt4", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s7_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u55_s7_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u55_s7_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u55_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s7_p2_q3_1", "不同", "bùtóng", "berbeda"),
            MatchPairItem("u55_s7_p2_q3_2", "别的", "biéde", "yang lain"),
            MatchPairItem("u55_s7_p2_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s7_p2_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbeda",
        sentenceWithBlank = "不同 (________)",
        targetHanzi = "不同",
        targetPinyin = "bùtóng",
        correctAnswer = "butong",
        keyboardKeys = listOf("b", "u", "t", "o", "n", "g", "a", "e", "i", "d", "h", "j"),
        audioToSpeak = "不同"
    ),
    Exercise(
        id = "u55_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang lain",
        sentenceWithBlank = "别的 (________)",
        targetHanzi = "别的",
        targetPinyin = "biéde",
        correctAnswer = "biede",
        keyboardKeys = listOf("b", "i", "e", "d", "a", "o", "u", "g", "h", "j", "l", "m"),
        audioToSpeak = "别的"
    ),
    Exercise(
        id = "u55_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "尊重不同 文化之间的 差异能让 世界变得 更加丰富 多彩",
        targetPinyin = "Zūnzhòngbùtóng wénhuàzhījiānde chāyìnéngràng shìjièbiànde gèngjiāfēngfù duōcǎi",
        targetTranslation = "Menghormati perbedaan antar budaya membuat dunia menjadi jauh lebih kaya warna.",
        options = listOf(
            "Menghormati perbedaan antar budaya membuat dunia menjadi jauh lebih kaya warna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menghormati perbedaan antar budaya membuat dunia menjadi jauh lebih kaya warna.",
        audioToSpeak = "尊重不同文化之间的差异能让世界变得更加丰富多彩。"
    ),
    Exercise(
        id = "u55_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果没有 别的补充 意见今天的 HSK三级总 复习就到 这里",
        targetPinyin = "Rúguǒméiyǒu biédebǔchōng yìjiànjīntiānde HSKsānjízǒng fùxíjiùdào zhèlǐ",
        targetTranslation = "Jika tidak ada masukan lain, rangkuman HSK 3 hari ini cukup sampai di sini.",
        options = listOf(
            "Jika tidak ada masukan lain, rangkuman HSK 3 hari ini cukup sampai di sini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika tidak ada masukan lain, rangkuman HSK 3 hari ini cukup sampai di sini.",
        audioToSpeak = "如果没有别的补充意见今天的HSK三级总复习就到这里。"
    ),
    Exercise(
        id = "u55_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "尊重不同 文化之间的 差异能让 世界变得 更加丰富 多彩",
        targetPinyin = "Zūnzhòngbùtóng wénhuàzhījiānde chāyìnéngràng shìjièbiànde gèngjiāfēngfù duōcǎi",
        targetTranslation = "Menghormati perbedaan antar budaya membuat dunia menjadi jauh lebih kaya warna.",
        sentenceWithBlank = "Arti dari 「不同」 adalah ________.",
        options = listOf("utama", "terus-menerus", "berbeda", "umumnya"),
        correctAnswer = "berbeda",
        audioToSpeak = "尊重不同文化之间的差异能让世界变得更加丰富多彩。"
    ),
    Exercise(
        id = "u55_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghormati perbedaan antar budaya membuat dunia menjadi jauh lebih kaya warna.",
        targetHanzi = "尊重不同 文化之间的 差异能让 世界变得 更加丰富 多彩",
        targetPinyin = "Zūnzhòngbùtóng wénhuàzhījiānde chāyìnéngràng shìjièbiànde gèngjiāfēngfù duōcǎi",
        wordChips = listOf("尊重不同:Zūnzhòngbùtóng", "文化之间的:wénhuàzhījiānde", "更加丰富:gèngjiāfēngfù", "多彩:duōcǎi", "世界变得:shìjièbiànde", "差异能让:chāyìnéngràng"),
        correctAnswer = "尊重不同,文化之间的,差异能让,世界变得,更加丰富,多彩",
        illustrationRes = 0,
        audioToSpeak = "尊重不同文化之间的差异能让世界变得更加丰富多彩。"
    ),
    Exercise(
        id = "u55_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika tidak ada masukan lain, rangkuman HSK 3 hari ini cukup sampai di sini.",
        targetHanzi = "如果没有 别的补充 意见今天的 HSK三级总 复习就到 这里",
        targetPinyin = "Rúguǒméiyǒu biédebǔchōng yìjiànjīntiānde HSKsānjízǒng fùxíjiùdào zhèlǐ",
        wordChips = listOf("意见今天的:yìjiànjīntiānde", "复习就到:fùxíjiùdào", "这里:zhèlǐ", "如果没有:Rúguǒméiyǒu", "HSK三级总:HSKsānjízǒng", "别的补充:biédebǔchōng"),
        correctAnswer = "如果没有,别的补充,意见今天的,HSK三级总,复习就到,这里",
        audioToSpeak = "如果没有别的补充意见今天的HSK三级总复习就到这里。"
    )
)
