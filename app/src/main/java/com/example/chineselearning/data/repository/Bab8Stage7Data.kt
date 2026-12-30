package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 7: Sedikit & Agak
 * Kosakata: 一点儿 (yìdiǎnr), 有点儿 (yǒudiǎnr)
 */

val bab8Stage7Part1Exercises = listOf(
    Exercise(
        id = "u8_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请便宜一点儿吧",
        targetPinyin = "Qǐng piányi yìdiǎnr ba",
        targetTranslation = "Tolong murahkan sedikit ya.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一点儿:yìdiǎnr", "吧:ba", "请:Qǐng", "便宜:piányi"),
        correctAnswer = "请,便宜,一点儿,吧",
        audioToSpeak = "请便宜一点儿吧。"
    ),
    Exercise(
        id = "u8_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这双鞋有点儿大",
        targetPinyin = "Zhè shuāng xié yǒudiǎnr dà",
        targetTranslation = "Sepatu ini agak kebesaran.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("双:shuāng", "有点儿:yǒudiǎnr", "大:dà", "这:Zhè", "鞋:xié"),
        correctAnswer = "这,双,鞋,有点儿,大",
        audioToSpeak = "这双鞋有点儿大。"
    ),
    Exercise(
        id = "u8_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请便宜一点儿吧",
        targetPinyin = "Qǐng piányi yìdiǎnr ba",
        targetTranslation = "Tolong murahkan sedikit ya.",
        sentenceWithBlank = "____ 便宜 一点儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "吧:ba", "一点儿:yìdiǎnr", "便宜:piányi"),
        correctAnswer = "请,吧",
        audioToSpeak = "请便宜一点儿吧。"
    ),
    Exercise(
        id = "u8_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这双鞋有点儿大",
        targetPinyin = "Zhè shuāng xié yǒudiǎnr dà",
        targetTranslation = "Sepatu ini agak kebesaran.",
        sentenceWithBlank = "____ 双 鞋 有点儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "大:dà", "双:shuāng", "有点儿:yǒudiǎnr"),
        correctAnswer = "这,大",
        audioToSpeak = "这双鞋有点儿大。"
    ),
    Exercise(
        id = "u8_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一点儿",
        targetPinyin = "yìdiǎnr",
        targetTranslation = "sedikit",
        correctAnswer = "sedikit",
        audioToSpeak = "一点儿",
        pictureOptions = listOf(
            PictureOption("u8_s7_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u8_s7_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u8_s7_p1_p1_1", "sedikit", "", R.drawable.art_num_digits, true),
            PictureOption("u8_s7_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u8_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有点儿",
        targetPinyin = "yǒudiǎnr",
        targetTranslation = "agak",
        correctAnswer = "agak",
        audioToSpeak = "有点儿",
        pictureOptions = listOf(
            PictureOption("u8_s7_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u8_s7_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u8_s7_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u8_s7_p1_p2_1", "agak", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u8_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s7_p1_q3_pc1_opt3", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s7_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u8_s7_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u8_s7_p1_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u8_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s7_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u8_s7_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u8_s7_p1_q3_pc2_opt2", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s7_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u8_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s7_p1_q3_1", "一点儿", "yìdiǎnr", "sedikit"),
            MatchPairItem("u8_s7_p1_q3_2", "有点儿", "yǒudiǎnr", "agak"),
            MatchPairItem("u8_s7_p1_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s7_p1_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedikit",
        sentenceWithBlank = "一点儿 (________)",
        targetHanzi = "一点儿",
        targetPinyin = "yìdiǎnr",
        correctAnswer = "yidianr",
        keyboardKeys = listOf("y", "i", "d", "a", "n", "r", "e", "o", "u", "b", "g", "h"),
        audioToSpeak = "一点儿"
    ),
    Exercise(
        id = "u8_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agak",
        sentenceWithBlank = "有点儿 (________)",
        targetHanzi = "有点儿",
        targetPinyin = "yǒudiǎnr",
        correctAnswer = "youdianr",
        keyboardKeys = listOf("y", "o", "u", "d", "i", "a", "n", "r", "e", "b", "g", "h"),
        audioToSpeak = "有点儿"
    ),
    Exercise(
        id = "u8_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 便宜 一点儿 吧",
        targetPinyin = "Qǐng piányi yìdiǎnr ba",
        targetTranslation = "Tolong murahkan sedikit ya.",
        options = listOf(
            "Tolong murahkan sedikit ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong murahkan sedikit ya.",
        audioToSpeak = "请便宜一点儿吧。"
    ),
    Exercise(
        id = "u8_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 双 鞋 有点儿 大",
        targetPinyin = "Zhè shuāng xié yǒudiǎnr dà",
        targetTranslation = "Sepatu ini agak kebesaran.",
        options = listOf(
            "Sepatu ini agak kebesaran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepatu ini agak kebesaran.",
        audioToSpeak = "这双鞋有点儿大。"
    ),
    Exercise(
        id = "u8_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 便宜 一点儿 吧",
        targetPinyin = "Qǐng piányi yìdiǎnr ba",
        targetTranslation = "Tolong murahkan sedikit ya.",
        sentenceWithBlank = "Tolong murahkan ________ ya.",
        options = listOf("menjual", "barang", "sedikit", "membeli"),
        correctAnswer = "sedikit",
        audioToSpeak = "请便宜一点儿吧。"
    ),
    Exercise(
        id = "u8_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong murahkan sedikit ya.",
        targetHanzi = "请 便宜 一点儿 吧",
        targetPinyin = "Qǐng piányi yìdiǎnr ba",
        wordChips = listOf("一点儿:yìdiǎnr", "吧:ba", "请:Qǐng", "便宜:piányi"),
        correctAnswer = "请,便宜,一点儿,吧",
        illustrationRes = 0,
        audioToSpeak = "请便宜一点儿吧。"
    ),
    Exercise(
        id = "u8_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepatu ini agak kebesaran.",
        targetHanzi = "这 双 鞋 有点儿 大",
        targetPinyin = "Zhè shuāng xié yǒudiǎnr dà",
        wordChips = listOf("双:shuāng", "有点儿:yǒudiǎnr", "大:dà", "这:Zhè", "鞋:xié"),
        correctAnswer = "这,双,鞋,有点儿,大",
        audioToSpeak = "这双鞋有点儿大。"
    )
)

val bab8Stage7Part2Exercises = listOf(
    Exercise(
        id = "u8_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一点儿",
        targetPinyin = "yìdiǎnr",
        targetTranslation = "sedikit",
        correctAnswer = "sedikit",
        audioToSpeak = "一点儿",
        pictureOptions = listOf(
            PictureOption("u8_s7_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u8_s7_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u8_s7_p2_p1_1", "sedikit", "", R.drawable.art_num_digits, true),
            PictureOption("u8_s7_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u8_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有点儿",
        targetPinyin = "yǒudiǎnr",
        targetTranslation = "agak",
        correctAnswer = "agak",
        audioToSpeak = "有点儿",
        pictureOptions = listOf(
            PictureOption("u8_s7_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u8_s7_p2_p2_1", "agak", "", R.drawable.art_time_clock, true),
            PictureOption("u8_s7_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u8_s7_p2_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u8_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s7_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u8_s7_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u8_s7_p2_q3_pc1_opt3", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s7_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u8_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s7_p2_q3_pc2_opt1", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s7_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s7_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u8_s7_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u8_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s7_p2_q3_1", "一点儿", "yìdiǎnr", "sedikit"),
            MatchPairItem("u8_s7_p2_q3_2", "有点儿", "yǒudiǎnr", "agak"),
            MatchPairItem("u8_s7_p2_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s7_p2_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedikit",
        sentenceWithBlank = "一点儿 (________)",
        targetHanzi = "一点儿",
        targetPinyin = "yìdiǎnr",
        correctAnswer = "yidianr",
        keyboardKeys = listOf("y", "i", "d", "a", "n", "r", "e", "o", "u", "b", "g", "h"),
        audioToSpeak = "一点儿"
    ),
    Exercise(
        id = "u8_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agak",
        sentenceWithBlank = "有点儿 (________)",
        targetHanzi = "有点儿",
        targetPinyin = "yǒudiǎnr",
        correctAnswer = "youdianr",
        keyboardKeys = listOf("y", "o", "u", "d", "i", "a", "n", "r", "e", "b", "g", "h"),
        audioToSpeak = "有点儿"
    ),
    Exercise(
        id = "u8_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件衣服 有点儿 贵能 便宜 一点儿 吗",
        targetPinyin = "Zhèjiànyīfu yǒudiǎnr guìnéng piányi yìdiǎnr ma",
        targetTranslation = "Baju ini agak mahal, bisa kurang sedikit harganya?",
        options = listOf(
            "Baju ini agak mahal, bisa kurang sedikit harganya?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Baju ini agak mahal, bisa kurang sedikit harganya?",
        audioToSpeak = "这件衣服有点儿贵能便宜一点儿吗。"
    ),
    Exercise(
        id = "u8_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我渴 了 想 喝 一点儿 温水",
        targetPinyin = "Wǒkě le xiǎng hē yìdiǎnr wēnshuǐ",
        targetTranslation = "Saya haus, ingin minum sedikit air hangat.",
        options = listOf(
            "Saya haus, ingin minum sedikit air hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya haus, ingin minum sedikit air hangat.",
        audioToSpeak = "我渴了想喝一点儿温水。"
    ),
    Exercise(
        id = "u8_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这件衣服 有点儿 贵能 便宜 一点儿 吗",
        targetPinyin = "Zhèjiànyīfu yǒudiǎnr guìnéng piányi yìdiǎnr ma",
        targetTranslation = "Baju ini agak mahal, bisa kurang sedikit harganya?",
        sentenceWithBlank = "Baju ini agak mahal, bisa kurang ________ harganya?",
        options = listOf("barang", "menjual", "membeli", "sedikit"),
        correctAnswer = "sedikit",
        audioToSpeak = "这件衣服有点儿贵能便宜一点儿吗。"
    ),
    Exercise(
        id = "u8_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baju ini agak mahal, bisa kurang sedikit harganya?",
        targetHanzi = "这件衣服 有点儿 贵能 便宜 一点儿 吗",
        targetPinyin = "Zhèjiànyīfu yǒudiǎnr guìnéng piányi yìdiǎnr ma",
        wordChips = listOf("便宜:piányi", "吗:ma", "有点儿:yǒudiǎnr", "一点儿:yìdiǎnr", "贵能:guìnéng", "这件衣服:Zhèjiànyīfu"),
        correctAnswer = "这件衣服,有点儿,贵能,便宜,一点儿,吗",
        illustrationRes = 0,
        audioToSpeak = "这件衣服有点儿贵能便宜一点儿吗。"
    ),
    Exercise(
        id = "u8_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya haus, ingin minum sedikit air hangat.",
        targetHanzi = "我渴 了 想 喝 一点儿 温水",
        targetPinyin = "Wǒkě le xiǎng hē yìdiǎnr wēnshuǐ",
        wordChips = listOf("想:xiǎng", "喝:hē", "一点儿:yìdiǎnr", "温水:wēnshuǐ", "我渴:Wǒkě", "了:le"),
        correctAnswer = "我渴,了,想,喝,一点儿,温水",
        audioToSpeak = "我渴了想喝一点儿温水。"
    )
)
