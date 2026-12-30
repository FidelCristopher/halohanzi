package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 5: Terlalu, Pakaian & Memakai
 * Kosakata: 太 (tài), 衣服 (yīfu), 穿 (chuān)
 */

val bab8Stage5Part1Exercises = listOf(
    Exercise(
        id = "u8_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个太贵了",
        targetPinyin = "Zhè gè tài guì le",
        targetTranslation = "Ini terlalu mahal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "个:gè", "太:tài", "贵:guì", "这:Zhè"),
        correctAnswer = "这,个,太,贵,了",
        audioToSpeak = "这个太贵了。"
    ),
    Exercise(
        id = "u8_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天穿什么衣服",
        targetPinyin = "Jīntiān chuān shénme yīfu",
        targetTranslation = "Hari ini pakai baju apa?",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("穿:chuān", "今天:Jīntiān", "什么:shénme", "衣服:yīfu"),
        correctAnswer = "今天,穿,什么,衣服",
        audioToSpeak = "今天穿什么衣服。"
    ),
    Exercise(
        id = "u8_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个太贵了",
        targetPinyin = "Zhè gè tài guì le",
        targetTranslation = "Ini terlalu mahal.",
        sentenceWithBlank = "____ 个 太 贵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "了:le", "个:gè", "太:tài"),
        correctAnswer = "这,了",
        audioToSpeak = "这个太贵了。"
    ),
    Exercise(
        id = "u8_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天穿什么衣服",
        targetPinyin = "Jīntiān chuān shénme yīfu",
        targetTranslation = "Hari ini pakai baju apa?",
        sentenceWithBlank = "____ 穿 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "衣服:yīfu", "穿:chuān", "什么:shénme"),
        correctAnswer = "今天,衣服",
        audioToSpeak = "今天穿什么衣服。"
    ),
    Exercise(
        id = "u8_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太",
        targetPinyin = "tài",
        targetTranslation = "terlalu / sangat",
        correctAnswer = "terlalu / sangat",
        audioToSpeak = "太",
        pictureOptions = listOf(
            PictureOption("u8_s5_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u8_s5_p1_p1_1", "terlalu / sangat", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u8_s5_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u8_s5_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u8_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衣服",
        targetPinyin = "yīfu",
        targetTranslation = "pakaian / baju",
        correctAnswer = "pakaian / baju",
        audioToSpeak = "衣服",
        pictureOptions = listOf(
            PictureOption("u8_s5_p1_p2_1", "pakaian / baju", "", R.drawable.art_cloth_coat, true),
            PictureOption("u8_s5_p1_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u8_s5_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u8_s5_p1_p2_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u8_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s5_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u8_s5_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u8_s5_p1_q3_pc1_opt2", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s5_p1_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u8_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s5_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u8_s5_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u8_s5_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u8_s5_p1_q3_pc2_opt2", "menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s5_p1_q3_1", "太", "tài", "terlalu / sangat"),
            MatchPairItem("u8_s5_p1_q3_2", "衣服", "yīfu", "pakaian / baju"),
            MatchPairItem("u8_s5_p1_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s5_p1_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlalu / sangat",
        sentenceWithBlank = "太 (________)",
        targetHanzi = "太",
        targetPinyin = "tài",
        correctAnswer = "tai",
        keyboardKeys = listOf("t", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "太"
    ),
    Exercise(
        id = "u8_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pakaian / baju",
        sentenceWithBlank = "衣服 (________)",
        targetHanzi = "衣服",
        targetPinyin = "yīfu",
        correctAnswer = "yifu",
        keyboardKeys = listOf("y", "i", "f", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "衣服"
    ),
    Exercise(
        id = "u8_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 太 贵 了",
        targetPinyin = "Zhè gè tài guì le",
        targetTranslation = "Ini terlalu mahal.",
        options = listOf(
            "Ini terlalu mahal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini terlalu mahal.",
        audioToSpeak = "这个太贵了。"
    ),
    Exercise(
        id = "u8_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 穿 什么 衣服",
        targetPinyin = "Jīntiān chuān shénme yīfu",
        targetTranslation = "Hari ini pakai baju apa?",
        options = listOf(
            "Hari ini pakai baju apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini pakai baju apa?",
        audioToSpeak = "今天穿什么衣服。"
    ),
    Exercise(
        id = "u8_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 个 太 贵 了",
        targetPinyin = "Zhè gè tài guì le",
        targetTranslation = "Ini terlalu mahal.",
        sentenceWithBlank = "Ini ________ mahal.",
        options = listOf("menjual", "membeli", "barang", "terlalu"),
        correctAnswer = "terlalu",
        audioToSpeak = "这个太贵了。"
    ),
    Exercise(
        id = "u8_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini terlalu mahal.",
        targetHanzi = "这 个 太 贵 了",
        targetPinyin = "Zhè gè tài guì le",
        wordChips = listOf("了:le", "个:gè", "太:tài", "贵:guì", "这:Zhè"),
        correctAnswer = "这,个,太,贵,了",
        illustrationRes = 0,
        audioToSpeak = "这个太贵了。"
    ),
    Exercise(
        id = "u8_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini pakai baju apa?",
        targetHanzi = "今天 穿 什么 衣服",
        targetPinyin = "Jīntiān chuān shénme yīfu",
        wordChips = listOf("穿:chuān", "今天:Jīntiān", "什么:shénme", "衣服:yīfu"),
        correctAnswer = "今天,穿,什么,衣服",
        audioToSpeak = "今天穿什么衣服。"
    )
)

val bab8Stage5Part2Exercises = listOf(
    Exercise(
        id = "u8_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衣服",
        targetPinyin = "yīfu",
        targetTranslation = "pakaian / baju",
        correctAnswer = "pakaian / baju",
        audioToSpeak = "衣服",
        pictureOptions = listOf(
            PictureOption("u8_s5_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u8_s5_p2_p1_1", "pakaian / baju", "", R.drawable.art_cloth_coat, true),
            PictureOption("u8_s5_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u8_s5_p2_p1_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u8_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "穿",
        targetPinyin = "chuān",
        targetTranslation = "memakai (baju)",
        correctAnswer = "memakai (baju)",
        audioToSpeak = "穿",
        pictureOptions = listOf(
            PictureOption("u8_s5_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u8_s5_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u8_s5_p2_p2_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u8_s5_p2_p2_1", "memakai (baju)", "", R.drawable.art_cloth_coat, true)
        )
    ),
    Exercise(
        id = "u8_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s5_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u8_s5_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u8_s5_p2_q3_pc1_opt4", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s5_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u8_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s5_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u8_s5_p2_q3_pc2_opt2", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s5_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u8_s5_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u8_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s5_p2_q3_1", "衣服", "yīfu", "pakaian / baju"),
            MatchPairItem("u8_s5_p2_q3_2", "穿", "chuān", "memakai (baju)"),
            MatchPairItem("u8_s5_p2_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s5_p2_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pakaian / baju",
        sentenceWithBlank = "衣服 (________)",
        targetHanzi = "衣服",
        targetPinyin = "yīfu",
        correctAnswer = "yifu",
        keyboardKeys = listOf("y", "i", "f", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "衣服"
    ),
    Exercise(
        id = "u8_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memakai (baju)",
        sentenceWithBlank = "穿 (________)",
        targetHanzi = "穿",
        targetPinyin = "chuān",
        correctAnswer = "chuan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "穿"
    ),
    Exercise(
        id = "u8_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 衣服太 好看 了我 想 试穿",
        targetPinyin = "Zhèjiàn yīfutài hǎokàn lewǒ xiǎng shìchuān",
        targetTranslation = "Baju ini bagus sekali, saya ingin mencobanya.",
        options = listOf(
            "Baju ini bagus sekali, saya ingin mencobanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Baju ini bagus sekali, saya ingin mencobanya.",
        audioToSpeak = "这件衣服太好看了我想试穿。"
    ),
    Exercise(
        id = "u8_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 有点儿 冷多 穿一 件 衣服",
        targetPinyin = "Wàimiàn yǒudiǎnr lěngduō chuānyí jiàn yīfu",
        targetTranslation = "Di luar agak dingin, pakailah satu lapis baju lagi.",
        options = listOf(
            "Di luar agak dingin, pakailah satu lapis baju lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar agak dingin, pakailah satu lapis baju lagi.",
        audioToSpeak = "外面有点儿冷多穿一件衣服。"
    ),
    Exercise(
        id = "u8_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这件 衣服太 好看 了我 想 试穿",
        targetPinyin = "Zhèjiàn yīfutài hǎokàn lewǒ xiǎng shìchuān",
        targetTranslation = "Baju ini bagus sekali, saya ingin mencobanya.",
        sentenceWithBlank = "Arti dari 「衣服」 adalah ________.",
        options = listOf("membeli", "pakaian", "barang", "menjual"),
        correctAnswer = "pakaian",
        audioToSpeak = "这件衣服太好看了我想试穿。"
    ),
    Exercise(
        id = "u8_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baju ini bagus sekali, saya ingin mencobanya.",
        targetHanzi = "这件 衣服太 好看 了我 想 试穿",
        targetPinyin = "Zhèjiàn yīfutài hǎokàn lewǒ xiǎng shìchuān",
        wordChips = listOf("试穿:shìchuān", "想:xiǎng", "衣服太:yīfutài", "这件:Zhèjiàn", "好看:hǎokàn", "了我:lewǒ"),
        correctAnswer = "这件,衣服太,好看,了我,想,试穿",
        illustrationRes = 0,
        audioToSpeak = "这件衣服太好看了我想试穿。"
    ),
    Exercise(
        id = "u8_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar agak dingin, pakailah satu lapis baju lagi.",
        targetHanzi = "外面 有点儿 冷多 穿一 件 衣服",
        targetPinyin = "Wàimiàn yǒudiǎnr lěngduō chuānyí jiàn yīfu",
        wordChips = listOf("衣服:yīfu", "冷多:lěngduō", "外面:Wàimiàn", "件:jiàn", "有点儿:yǒudiǎnr", "穿一:chuānyí"),
        correctAnswer = "外面,有点儿,冷多,穿一,件,衣服",
        audioToSpeak = "外面有点儿冷多穿一件衣服。"
    )
)
