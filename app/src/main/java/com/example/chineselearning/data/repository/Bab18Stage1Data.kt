package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 18 - Stage 1: Warna & Merah
 * Kosakata: 颜色 (yánsè), 红色 (hóngsè)
 */

val bab18Stage1Part1Exercises = listOf(
    Exercise(
        id = "u18_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你喜欢什么颜色",
        targetPinyin = "Nǐ xǐhuan shénme yánsè",
        targetTranslation = "Kamu suka warna apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("什么:shénme", "颜色:yánsè", "你:Nǐ", "喜欢:xǐhuan"),
        correctAnswer = "你,喜欢,什么,颜色",
        audioToSpeak = "你喜欢什么颜色。"
    ),
    Exercise(
        id = "u18_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "红色显得很喜庆",
        targetPinyin = "Hóngsè xiǎnde hěn xǐqìng",
        targetTranslation = "Warna merah terlihat sangat meriah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "红色:Hóngsè", "显得:xiǎnde", "喜庆:xǐqìng"),
        correctAnswer = "红色,显得,很,喜庆",
        audioToSpeak = "红色显得很喜庆。"
    ),
    Exercise(
        id = "u18_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你喜欢什么颜色",
        targetPinyin = "Nǐ xǐhuan shénme yánsè",
        targetTranslation = "Kamu suka warna apa?",
        sentenceWithBlank = "____ 喜欢 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "颜色:yánsè", "什么:shénme", "喜欢:xǐhuan"),
        correctAnswer = "你,颜色",
        audioToSpeak = "你喜欢什么颜色。"
    ),
    Exercise(
        id = "u18_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "红色显得很喜庆",
        targetPinyin = "Hóngsè xiǎnde hěn xǐqìng",
        targetTranslation = "Warna merah terlihat sangat meriah.",
        sentenceWithBlank = "____ 显得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("红色:Hóngsè", "喜庆:xǐqìng", "很:hěn", "显得:xiǎnde"),
        correctAnswer = "红色,喜庆",
        audioToSpeak = "红色显得很喜庆。"
    ),
    Exercise(
        id = "u18_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s1_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u18_s1_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u18_s1_p1_p1_1", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s1_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u18_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s1_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u18_s1_p1_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u18_s1_p1_p2_1", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s1_p1_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u18_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白色",
        targetPinyin = "báisè",
        targetTranslation = "warna putih",
        correctAnswer = "warna putih",
        audioToSpeak = "白色",
        pictureOptions = listOf(
            PictureOption("u18_s1_p1_q3_pc1_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u18_s1_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u18_s1_p1_q3_pc1_opt3", "warna putih", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s1_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u18_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑色",
        targetPinyin = "hēisè",
        targetTranslation = "warna hitam",
        correctAnswer = "warna hitam",
        audioToSpeak = "黑色",
        pictureOptions = listOf(
            PictureOption("u18_s1_p1_q3_pc2_opt4", "warna hitam", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s1_p1_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u18_s1_p1_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u18_s1_p1_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u18_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s1_p1_q3_1", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s1_p1_q3_2", "红色", "hóngsè", "warna merah"),
            MatchPairItem("u18_s1_p1_q3_3", "白色", "báisè", "warna putih"),
            MatchPairItem("u18_s1_p1_q3_4", "黑色", "hēisè", "warna hitam")
        )
    ),
    Exercise(
        id = "u18_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna",
        sentenceWithBlank = "颜色 (________)",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        correctAnswer = "yanse",
        keyboardKeys = listOf("y", "a", "n", "s", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "颜色"
    ),
    Exercise(
        id = "u18_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna merah",
        sentenceWithBlank = "红色 (________)",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        correctAnswer = "hongse",
        keyboardKeys = listOf("h", "o", "n", "g", "s", "e", "a", "i", "u", "b", "d", "j"),
        audioToSpeak = "红色"
    ),
    Exercise(
        id = "u18_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 喜欢 什么 颜色",
        targetPinyin = "Nǐ xǐhuan shénme yánsè",
        targetTranslation = "Kamu suka warna apa?",
        options = listOf(
            "Kamu suka warna apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu suka warna apa?",
        audioToSpeak = "你喜欢什么颜色。"
    ),
    Exercise(
        id = "u18_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "红色 显得 很 喜庆",
        targetPinyin = "Hóngsè xiǎnde hěn xǐqìng",
        targetTranslation = "Warna merah terlihat sangat meriah.",
        options = listOf(
            "Warna merah terlihat sangat meriah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Warna merah terlihat sangat meriah.",
        audioToSpeak = "红色显得很喜庆。"
    ),
    Exercise(
        id = "u18_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 喜欢 什么 颜色",
        targetPinyin = "Nǐ xǐhuan shénme yánsè",
        targetTranslation = "Kamu suka warna apa?",
        sentenceWithBlank = "Kamu suka ________ apa?",
        options = listOf("warna", "warna putih", "warna hitam", "warna merah"),
        correctAnswer = "warna",
        audioToSpeak = "你喜欢什么颜色。"
    ),
    Exercise(
        id = "u18_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu suka warna apa?",
        targetHanzi = "你 喜欢 什么 颜色",
        targetPinyin = "Nǐ xǐhuan shénme yánsè",
        wordChips = listOf("什么:shénme", "颜色:yánsè", "你:Nǐ", "喜欢:xǐhuan"),
        correctAnswer = "你,喜欢,什么,颜色",
        illustrationRes = 0,
        audioToSpeak = "你喜欢什么颜色。"
    ),
    Exercise(
        id = "u18_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Warna merah terlihat sangat meriah.",
        targetHanzi = "红色 显得 很 喜庆",
        targetPinyin = "Hóngsè xiǎnde hěn xǐqìng",
        wordChips = listOf("很:hěn", "红色:Hóngsè", "显得:xiǎnde", "喜庆:xǐqìng"),
        correctAnswer = "红色,显得,很,喜庆",
        audioToSpeak = "红色显得很喜庆。"
    )
)

val bab18Stage1Part2Exercises = listOf(
    Exercise(
        id = "u18_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s1_p2_p1_1", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s1_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u18_s1_p2_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u18_s1_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u18_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s1_p2_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u18_s1_p2_p2_1", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s1_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u18_s1_p2_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u18_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白色",
        targetPinyin = "báisè",
        targetTranslation = "warna putih",
        correctAnswer = "warna putih",
        audioToSpeak = "白色",
        pictureOptions = listOf(
            PictureOption("u18_s1_p2_q3_pc1_opt2", "warna putih", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s1_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u18_s1_p2_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u18_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u18_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑色",
        targetPinyin = "hēisè",
        targetTranslation = "warna hitam",
        correctAnswer = "warna hitam",
        audioToSpeak = "黑色",
        pictureOptions = listOf(
            PictureOption("u18_s1_p2_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u18_s1_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u18_s1_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u18_s1_p2_q3_pc2_opt1", "warna hitam", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s1_p2_q3_1", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s1_p2_q3_2", "红色", "hóngsè", "warna merah"),
            MatchPairItem("u18_s1_p2_q3_3", "白色", "báisè", "warna putih"),
            MatchPairItem("u18_s1_p2_q3_4", "黑色", "hēisè", "warna hitam")
        )
    ),
    Exercise(
        id = "u18_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna",
        sentenceWithBlank = "颜色 (________)",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        correctAnswer = "yanse",
        keyboardKeys = listOf("y", "a", "n", "s", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "颜色"
    ),
    Exercise(
        id = "u18_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna merah",
        sentenceWithBlank = "红色 (________)",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        correctAnswer = "hongse",
        keyboardKeys = listOf("h", "o", "n", "g", "s", "e", "a", "i", "u", "b", "d", "j"),
        audioToSpeak = "红色"
    ),
    Exercise(
        id = "u18_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 外套 有三 种 不同 颜色",
        targetPinyin = "Zhèjiàn wàitào yǒusān zhǒng bùtóng yánsè",
        targetTranslation = "Jaket ini tersedia dalam tiga warna berbeda.",
        options = listOf(
            "Jaket ini tersedia dalam tiga warna berbeda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jaket ini tersedia dalam tiga warna berbeda.",
        audioToSpeak = "这件外套有三种不同颜色。"
    ),
    Exercise(
        id = "u18_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节时 大家 喜欢 穿 红色 衣服",
        targetPinyin = "Chūnjiéshí dàjiā xǐhuan chuān hóngsè yīfu",
        targetTranslation = "Saat Imlek orang-orang suka memakai baju warna merah.",
        options = listOf(
            "Saat Imlek orang-orang suka memakai baju warna merah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat Imlek orang-orang suka memakai baju warna merah.",
        audioToSpeak = "春节时大家喜欢穿红色衣服。"
    ),
    Exercise(
        id = "u18_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这件 外套 有三 种 不同 颜色",
        targetPinyin = "Zhèjiàn wàitào yǒusān zhǒng bùtóng yánsè",
        targetTranslation = "Jaket ini tersedia dalam tiga warna berbeda.",
        sentenceWithBlank = "Jaket ini tersedia dalam tiga ________ berbeda.",
        options = listOf("warna merah", "warna putih", "warna hitam", "warna"),
        correctAnswer = "warna",
        audioToSpeak = "这件外套有三种不同颜色。"
    ),
    Exercise(
        id = "u18_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jaket ini tersedia dalam tiga warna berbeda.",
        targetHanzi = "这件 外套 有三 种 不同 颜色",
        targetPinyin = "Zhèjiàn wàitào yǒusān zhǒng bùtóng yánsè",
        wordChips = listOf("这件:Zhèjiàn", "有三:yǒusān", "颜色:yánsè", "种:zhǒng", "外套:wàitào", "不同:bùtóng"),
        correctAnswer = "这件,外套,有三,种,不同,颜色",
        illustrationRes = 0,
        audioToSpeak = "这件外套有三种不同颜色。"
    ),
    Exercise(
        id = "u18_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat Imlek orang-orang suka memakai baju warna merah.",
        targetHanzi = "春节时 大家 喜欢 穿 红色 衣服",
        targetPinyin = "Chūnjiéshí dàjiā xǐhuan chuān hóngsè yīfu",
        wordChips = listOf("衣服:yīfu", "春节时:Chūnjiéshí", "穿:chuān", "大家:dàjiā", "喜欢:xǐhuan", "红色:hóngsè"),
        correctAnswer = "春节时,大家,喜欢,穿,红色,衣服",
        audioToSpeak = "春节时大家喜欢穿红色衣服。"
    )
)
