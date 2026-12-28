package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 33 - Stage 7: Sikat Gigi & Mandi
 * Kosakata: 牙刷 (yáshuā), 洗澡 (xǐzǎo)
 */

val bab33Stage7Part1Exercises = listOf(
    Exercise(
        id = "u33_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        targetTranslation = "sikat gigi",
        correctAnswer = "sikat gigi",
        audioToSpeak = "牙刷",
        pictureOptions = listOf(
            PictureOption("u33_s7_p1_p1_1", "sikat gigi", "", R.drawable.art_two_friends, true),
            PictureOption("u33_s7_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u33_s7_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u33_s7_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u33_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        targetTranslation = "mandi",
        correctAnswer = "mandi",
        audioToSpeak = "洗澡",
        pictureOptions = listOf(
            PictureOption("u33_s7_p1_p2_1", "mandi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u33_s7_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u33_s7_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u33_s7_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u33_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s7_p1_q3_1", "牙刷", "yáshuā", "sikat gigi"),
            MatchPairItem("u33_s7_p1_q3_2", "洗澡", "xǐzǎo", "mandi"),
            MatchPairItem("u33_s7_p1_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s7_p1_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sikat gigi",
        sentenceWithBlank = "牙刷 (________)",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        correctAnswer = "yashua",
        keyboardKeys = listOf("y", "a", "s", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "牙刷"
    ),
    Exercise(
        id = "u33_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mandi",
        sentenceWithBlank = "洗澡 (________)",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        correctAnswer = "xizao",
        keyboardKeys = listOf("x", "i", "z", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "洗澡"
    ),
    Exercise(
        id = "u33_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "旅游 要 自带 牙刷",
        targetPinyin = "Lǚyóu yào zìdài yáshuā",
        targetTranslation = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        options = listOf(
            "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        audioToSpeak = "旅游要自带牙刷。"
    ),
    Exercise(
        id = "u33_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动 后 洗澡 很 舒服",
        targetPinyin = "Yùndòng hòu xǐzǎo hěn shūfu",
        targetTranslation = "Mandi setelah olahraga terasa sangat segar.",
        options = listOf(
            "Mandi setelah olahraga terasa sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mandi setelah olahraga terasa sangat segar.",
        audioToSpeak = "运动后洗澡很舒服。"
    ),
    Exercise(
        id = "u33_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "旅游 要 自带 牙刷",
        targetPinyin = "Lǚyóu yào zìdài yáshuā",
        targetTranslation = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        sentenceWithBlank = "Saat berwisata sebaiknya bawa sikat gigi sendiri. (arti 牙刷 = ________)",
        options = listOf("sikat gigi", "kemeja", "mantel panjang", "baju atasan"),
        correctAnswer = "sikat gigi",
        audioToSpeak = "旅游要自带牙刷。"
    ),
    Exercise(
        id = "u33_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        targetHanzi = "旅游 要 自带 牙刷",
        targetPinyin = "Lǚyóu yào zìdài yáshuā",
        wordChips = listOf("旅游:Lǚyóu", "要:yào", "自带:zìdài", "牙刷:yáshuā"),
        correctAnswer = "旅游,要,自带,牙刷",
        illustrationRes = 0,
        audioToSpeak = "旅游要自带牙刷。"
    ),
    Exercise(
        id = "u33_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mandi setelah olahraga terasa sangat segar.",
        targetHanzi = "运动 后 洗澡 很 舒服",
        targetPinyin = "Yùndòng hòu xǐzǎo hěn shūfu",
        wordChips = listOf("运动:Yùndòng", "后:hòu", "洗澡:xǐzǎo", "很:hěn", "舒服:shūfu"),
        correctAnswer = "运动,后,洗澡,很,舒服",
        audioToSpeak = "运动后洗澡很舒服。"
    )
)

val bab33Stage7Part2Exercises = listOf(
    Exercise(
        id = "u33_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        targetTranslation = "sikat gigi",
        correctAnswer = "sikat gigi",
        audioToSpeak = "牙刷",
        pictureOptions = listOf(
            PictureOption("u33_s7_p2_p1_1", "sikat gigi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u33_s7_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u33_s7_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u33_s7_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u33_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        targetTranslation = "mandi",
        correctAnswer = "mandi",
        audioToSpeak = "洗澡",
        pictureOptions = listOf(
            PictureOption("u33_s7_p2_p2_1", "mandi", "", R.drawable.art_edu_study, true),
            PictureOption("u33_s7_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u33_s7_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u33_s7_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u33_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s7_p2_q3_1", "牙刷", "yáshuā", "sikat gigi"),
            MatchPairItem("u33_s7_p2_q3_2", "洗澡", "xǐzǎo", "mandi"),
            MatchPairItem("u33_s7_p2_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s7_p2_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sikat gigi",
        sentenceWithBlank = "牙刷 (________)",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        correctAnswer = "yashua",
        keyboardKeys = listOf("y", "a", "s", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "牙刷"
    ),
    Exercise(
        id = "u33_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mandi",
        sentenceWithBlank = "洗澡 (________)",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        correctAnswer = "xizao",
        keyboardKeys = listOf("x", "i", "z", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "洗澡"
    ),
    Exercise(
        id = "u33_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生建议 每三 个月 换一 把新 牙刷",
        targetPinyin = "Yīshēngjiànyì měisān gèyuè huànyì bǎxīn yáshuā",
        targetTranslation = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
        options = listOf(
            "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
        audioToSpeak = "医生建议每三个月换一把新牙刷。"
    ),
    Exercise(
        id = "u33_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "忙了一天 回家 洗个 热水澡 特别 解乏",
        targetPinyin = "Mángleyìtiān huíjiā xǐgè rèshuǐzǎo tèbié jiěfá",
        targetTranslation = "Sibuk seharian, pulang mandi air hangat sangat menghilangkan lelah.",
        options = listOf(
            "Sibuk seharian, pulang mandi air hangat sangat menghilangkan lelah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sibuk seharian, pulang mandi air hangat sangat menghilangkan lelah.",
        audioToSpeak = "忙了一天回家洗个热水澡特别解乏。"
    ),
    Exercise(
        id = "u33_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "医生建议 每三 个月 换一 把新 牙刷",
        targetPinyin = "Yīshēngjiànyì měisān gèyuè huànyì bǎxīn yáshuā",
        targetTranslation = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
        sentenceWithBlank = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan. (arti 牙刷 = ________)",
        options = listOf("sikat gigi", "kemeja", "mantel panjang", "baju atasan"),
        correctAnswer = "sikat gigi",
        audioToSpeak = "医生建议每三个月换一把新牙刷。"
    ),
    Exercise(
        id = "u33_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
        targetHanzi = "医生建议 每三 个月 换一 把新 牙刷",
        targetPinyin = "Yīshēngjiànyì měisān gèyuè huànyì bǎxīn yáshuā",
        wordChips = listOf("医生建议:Yīshēngjiànyì", "每三:měisān", "个月:gèyuè", "换一:huànyì", "把新:bǎxīn", "牙刷:yáshuā"),
        correctAnswer = "医生建议,每三,个月,换一,把新,牙刷",
        illustrationRes = 0,
        audioToSpeak = "医生建议每三个月换一把新牙刷。"
    ),
    Exercise(
        id = "u33_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sibuk seharian, pulang mandi air hangat sangat menghilangkan lelah.",
        targetHanzi = "忙了一天 回家 洗个 热水澡 特别 解乏",
        targetPinyin = "Mángleyìtiān huíjiā xǐgè rèshuǐzǎo tèbié jiěfá",
        wordChips = listOf("忙了一天:Mángleyìtiān", "回家:huíjiā", "洗个:xǐgè", "热水澡:rèshuǐzǎo", "特别:tèbié", "解乏:jiěfá"),
        correctAnswer = "忙了一天,回家,洗个,热水澡,特别,解乏",
        audioToSpeak = "忙了一天回家洗个热水澡特别解乏。"
    )
)
