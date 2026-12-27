package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 8: Bertemu & Sampai Jumpa
 * Kosakata: 见 (jiàn), 再见 (zàijiàn)
 */

val bab4Stage8Part1Exercises = listOf(
    Exercise(
        id = "u4_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "见",
        targetPinyin = "jiàn",
        targetTranslation = "bertemu",
        correctAnswer = "bertemu",
        audioToSpeak = "见",
        pictureOptions = listOf(
            PictureOption("u4_s8_p1_p1_1", "bertemu", "", R.drawable.art_tour_travel, true),
            PictureOption("u4_s8_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u4_s8_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u4_s8_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u4_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        targetTranslation = "sampai jumpa",
        correctAnswer = "sampai jumpa",
        audioToSpeak = "再见",
        pictureOptions = listOf(
            PictureOption("u4_s8_p1_p2_1", "sampai jumpa", "", R.drawable.art_two_friends, true),
            PictureOption("u4_s8_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u4_s8_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u4_s8_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u4_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s8_p1_q3_1", "见", "jiàn", "bertemu"),
            MatchPairItem("u4_s8_p1_q3_2", "再见", "zàijiàn", "sampai jumpa"),
            MatchPairItem("u4_s8_p1_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s8_p1_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu",
        sentenceWithBlank = "见 (________)",
        targetHanzi = "见",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "见"
    ),
    Exercise(
        id = "u4_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai jumpa",
        sentenceWithBlank = "再见 (________)",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "再见"
    ),
    Exercise(
        id = "u4_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        options = listOf(
            "Sampai jumpa pukul tiga sore.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sampai jumpa pukul tiga sore.",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u4_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 们 明天 再见",
        targetPinyin = "Péngyou men míngtiān zàijiàn",
        targetTranslation = "Teman-teman, sampai jumpa besok.",
        options = listOf(
            "Teman-teman, sampai jumpa besok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman-teman, sampai jumpa besok.",
        audioToSpeak = "朋友们明天再见。"
    ),
    Exercise(
        id = "u4_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        sentenceWithBlank = "Sampai jumpa pukul tiga sore. (arti 见 = ________)",
        options = listOf("bertemu", "hari ini", "besok", "kemarin"),
        correctAnswer = "bertemu",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u4_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        wordChips = listOf("下午:Xiàwǔ", "三:sān", "点:diǎn", "见:jiàn"),
        correctAnswer = "下午,三,点,见",
        illustrationRes = 0,
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u4_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teman-teman, sampai jumpa besok.",
        targetHanzi = "朋友 们 明天 再见",
        targetPinyin = "Péngyou men míngtiān zàijiàn",
        wordChips = listOf("朋友:Péngyou", "们:men", "明天:míngtiān", "再见:zàijiàn"),
        correctAnswer = "朋友,们,明天,再见",
        audioToSpeak = "朋友们明天再见。"
    )
)

val bab4Stage8Part2Exercises = listOf(
    Exercise(
        id = "u4_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "见",
        targetPinyin = "jiàn",
        targetTranslation = "bertemu",
        correctAnswer = "bertemu",
        audioToSpeak = "见",
        pictureOptions = listOf(
            PictureOption("u4_s8_p2_p1_1", "bertemu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u4_s8_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u4_s8_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u4_s8_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u4_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        targetTranslation = "sampai jumpa",
        correctAnswer = "sampai jumpa",
        audioToSpeak = "再见",
        pictureOptions = listOf(
            PictureOption("u4_s8_p2_p2_1", "sampai jumpa", "", R.drawable.art_work_clipboard, true),
            PictureOption("u4_s8_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u4_s8_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u4_s8_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u4_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s8_p2_q3_1", "见", "jiàn", "bertemu"),
            MatchPairItem("u4_s8_p2_q3_2", "再见", "zàijiàn", "sampai jumpa"),
            MatchPairItem("u4_s8_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s8_p2_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu",
        sentenceWithBlank = "见 (________)",
        targetHanzi = "见",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "见"
    ),
    Exercise(
        id = "u4_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai jumpa",
        sentenceWithBlank = "再见 (________)",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "再见"
    ),
    Exercise(
        id = "u4_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 明天 早上 在 校门口 见",
        targetPinyin = "Wǒmen míngtiān zǎoshang zài xiàoménkǒu jiàn",
        targetTranslation = "Besok pagi kita bertemu di depan gerbang sekolah.",
        options = listOf(
            "Besok pagi kita bertemu di depan gerbang sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok pagi kita bertemu di depan gerbang sekolah.",
        audioToSpeak = "我们明天早上在校门口见。"
    ),
    Exercise(
        id = "u4_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 不早 了 咱们 明天 再见",
        targetPinyin = "Shíjiān bùzǎo le zánmen míngtiān zàijiàn",
        targetTranslation = "Hari sudah larut, sampai jumpa besok ya.",
        options = listOf(
            "Hari sudah larut, sampai jumpa besok ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari sudah larut, sampai jumpa besok ya.",
        audioToSpeak = "时间不早了咱们明天再见。"
    ),
    Exercise(
        id = "u4_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 明天 早上 在 校门口 见",
        targetPinyin = "Wǒmen míngtiān zǎoshang zài xiàoménkǒu jiàn",
        targetTranslation = "Besok pagi kita bertemu di depan gerbang sekolah.",
        sentenceWithBlank = "Besok pagi kita bertemu di depan gerbang sekolah. (arti 见 = ________)",
        options = listOf("bertemu", "hari ini", "besok", "kemarin"),
        correctAnswer = "bertemu",
        audioToSpeak = "我们明天早上在校门口见。"
    ),
    Exercise(
        id = "u4_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi kita bertemu di depan gerbang sekolah.",
        targetHanzi = "我们 明天 早上 在 校门口 见",
        targetPinyin = "Wǒmen míngtiān zǎoshang zài xiàoménkǒu jiàn",
        wordChips = listOf("我们:Wǒmen", "明天:míngtiān", "早上:zǎoshang", "在:zài", "校门口:xiàoménkǒu", "见:jiàn"),
        correctAnswer = "我们,明天,早上,在,校门口,见",
        illustrationRes = 0,
        audioToSpeak = "我们明天早上在校门口见。"
    ),
    Exercise(
        id = "u4_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari sudah larut, sampai jumpa besok ya.",
        targetHanzi = "时间 不早 了 咱们 明天 再见",
        targetPinyin = "Shíjiān bùzǎo le zánmen míngtiān zàijiàn",
        wordChips = listOf("时间:Shíjiān", "不早:bùzǎo", "了:le", "咱们:zánmen", "明天:míngtiān", "再见:zàijiàn"),
        correctAnswer = "时间,不早,了,咱们,明天,再见",
        audioToSpeak = "时间不早了咱们明天再见。"
    )
)
