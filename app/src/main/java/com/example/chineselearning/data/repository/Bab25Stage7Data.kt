package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 25 - Stage 7: Bergerak, Tubuh & Lelah
 * Kosakata: 动 (dòng), 身体 (shēntǐ), 累 (lèi)
 */

val bab25Stage7Part1Exercises = listOf(
    Exercise(
        id = "u25_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动",
        targetPinyin = "dòng",
        targetTranslation = "bergerak",
        correctAnswer = "bergerak",
        audioToSpeak = "动",
        pictureOptions = listOf(
            PictureOption("u25_s7_p1_p1_1", "bergerak", "", R.drawable.art_tour_travel, true),
            PictureOption("u25_s7_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u25_s7_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u25_s7_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u25_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身体",
        targetPinyin = "shēntǐ",
        targetTranslation = "tubuh / kesehatan",
        correctAnswer = "tubuh / kesehatan",
        audioToSpeak = "身体",
        pictureOptions = listOf(
            PictureOption("u25_s7_p1_p2_1", "tubuh / kesehatan", "", R.drawable.art_two_friends, true),
            PictureOption("u25_s7_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u25_s7_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u25_s7_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u25_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s7_p1_q3_1", "动", "dòng", "bergerak"),
            MatchPairItem("u25_s7_p1_q3_2", "身体", "shēntǐ", "tubuh / kesehatan"),
            MatchPairItem("u25_s7_p1_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s7_p1_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergerak",
        sentenceWithBlank = "动 (________)",
        targetHanzi = "动",
        targetPinyin = "dòng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "动"
    ),
    Exercise(
        id = "u25_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tubuh / kesehatan",
        sentenceWithBlank = "身体 (________)",
        targetHanzi = "身体",
        targetPinyin = "shēntǐ",
        correctAnswer = "shenti",
        keyboardKeys = listOf("s", "h", "e", "n", "t", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "身体"
    ),
    Exercise(
        id = "u25_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐久 了 起来 动一 动",
        targetPinyin = "Zuòjiǔ le qǐlái dòngyí dòng",
        targetTranslation = "Sudah lama duduk, berdirilah bergerak sebentar.",
        options = listOf(
            "Sudah lama duduk, berdirilah bergerak sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah lama duduk, berdirilah bergerak sebentar.",
        audioToSpeak = "坐久了起来动一动。"
    ),
    Exercise(
        id = "u25_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 爬山 有点儿 累",
        targetPinyin = "Jīntiān páshān yǒudiǎnr lèi",
        targetTranslation = "Hari ini mendaki gunung agak lelah.",
        options = listOf(
            "Hari ini mendaki gunung agak lelah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini mendaki gunung agak lelah.",
        audioToSpeak = "今天爬山有点儿累。"
    ),
    Exercise(
        id = "u25_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坐久 了 起来 动一 动",
        targetPinyin = "Zuòjiǔ le qǐlái dòngyí dòng",
        targetTranslation = "Sudah lama duduk, berdirilah bergerak sebentar.",
        sentenceWithBlank = "Sudah lama duduk, berdirilah bergerak sebentar. (arti 动 = ________)",
        options = listOf("bergerak", "olahraga", "berlari", "lari pagi"),
        correctAnswer = "bergerak",
        audioToSpeak = "坐久了起来动一动。"
    ),
    Exercise(
        id = "u25_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah lama duduk, berdirilah bergerak sebentar.",
        targetHanzi = "坐久 了 起来 动一 动",
        targetPinyin = "Zuòjiǔ le qǐlái dòngyí dòng",
        wordChips = listOf("坐久:Zuòjiǔ", "了:le", "起来:qǐlái", "动一:dòngyí", "动:dòng"),
        correctAnswer = "坐久,了,起来,动一,动",
        illustrationRes = 0,
        audioToSpeak = "坐久了起来动一动。"
    ),
    Exercise(
        id = "u25_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini mendaki gunung agak lelah.",
        targetHanzi = "今天 爬山 有点儿 累",
        targetPinyin = "Jīntiān páshān yǒudiǎnr lèi",
        wordChips = listOf("今天:Jīntiān", "爬山:páshān", "有点儿:yǒudiǎnr", "累:lèi"),
        correctAnswer = "今天,爬山,有点儿,累",
        audioToSpeak = "今天爬山有点儿累。"
    )
)

val bab25Stage7Part2Exercises = listOf(
    Exercise(
        id = "u25_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身体",
        targetPinyin = "shēntǐ",
        targetTranslation = "tubuh / kesehatan",
        correctAnswer = "tubuh / kesehatan",
        audioToSpeak = "身体",
        pictureOptions = listOf(
            PictureOption("u25_s7_p2_p1_1", "tubuh / kesehatan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u25_s7_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u25_s7_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u25_s7_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u25_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "累",
        targetPinyin = "lèi",
        targetTranslation = "lelah / capek",
        correctAnswer = "lelah / capek",
        audioToSpeak = "累",
        pictureOptions = listOf(
            PictureOption("u25_s7_p2_p2_1", "lelah / capek", "", R.drawable.art_work_clipboard, true),
            PictureOption("u25_s7_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u25_s7_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u25_s7_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u25_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s7_p2_q3_1", "身体", "shēntǐ", "tubuh / kesehatan"),
            MatchPairItem("u25_s7_p2_q3_2", "累", "lèi", "lelah / capek"),
            MatchPairItem("u25_s7_p2_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s7_p2_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tubuh / kesehatan",
        sentenceWithBlank = "身体 (________)",
        targetHanzi = "身体",
        targetPinyin = "shēntǐ",
        correctAnswer = "shenti",
        keyboardKeys = listOf("s", "h", "e", "n", "t", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "身体"
    ),
    Exercise(
        id = "u25_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lelah / capek",
        sentenceWithBlank = "累 (________)",
        targetHanzi = "累",
        targetPinyin = "lèi",
        correctAnswer = "lei",
        keyboardKeys = listOf("l", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "累"
    ),
    Exercise(
        id = "u25_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "规律锻炼 能让 我们的 身体 越来越 强壮",
        targetPinyin = "Guīlǜduànliàn néngràng wǒmende shēntǐ yuèláiyuè qiángzhuàng",
        targetTranslation = "Olahraga teratur membuat tubuh kita semakin kuat.",
        options = listOf(
            "Olahraga teratur membuat tubuh kita semakin kuat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Olahraga teratur membuat tubuh kita semakin kuat.",
        audioToSpeak = "规律锻炼能让我们的身体越来越强壮。"
    ),
    Exercise(
        id = "u25_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作一天 累了 洗个 热水澡 早点 休息",
        targetPinyin = "Gōngzuòyìtiān lèile xǐgè rèshuǐzǎo zǎodiǎn xiūxi",
        targetTranslation = "Seharian kerja lelah, mandi air hangat lalu istirahat lebih awal.",
        options = listOf(
            "Seharian kerja lelah, mandi air hangat lalu istirahat lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Seharian kerja lelah, mandi air hangat lalu istirahat lebih awal.",
        audioToSpeak = "工作一天累了洗个热水澡早点休息。"
    ),
    Exercise(
        id = "u25_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "规律锻炼 能让 我们的 身体 越来越 强壮",
        targetPinyin = "Guīlǜduànliàn néngràng wǒmende shēntǐ yuèláiyuè qiángzhuàng",
        targetTranslation = "Olahraga teratur membuat tubuh kita semakin kuat.",
        sentenceWithBlank = "Olahraga teratur membuat tubuh kita semakin kuat. (arti 身体 = ________)",
        options = listOf("tubuh", "olahraga", "berlari", "lari pagi"),
        correctAnswer = "tubuh",
        audioToSpeak = "规律锻炼能让我们的身体越来越强壮。"
    ),
    Exercise(
        id = "u25_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga teratur membuat tubuh kita semakin kuat.",
        targetHanzi = "规律锻炼 能让 我们的 身体 越来越 强壮",
        targetPinyin = "Guīlǜduànliàn néngràng wǒmende shēntǐ yuèláiyuè qiángzhuàng",
        wordChips = listOf("规律锻炼:Guīlǜduànliàn", "能让:néngràng", "我们的:wǒmende", "身体:shēntǐ", "越来越:yuèláiyuè", "强壮:qiángzhuàng"),
        correctAnswer = "规律锻炼,能让,我们的,身体,越来越,强壮",
        illustrationRes = 0,
        audioToSpeak = "规律锻炼能让我们的身体越来越强壮。"
    ),
    Exercise(
        id = "u25_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Seharian kerja lelah, mandi air hangat lalu istirahat lebih awal.",
        targetHanzi = "工作一天 累了 洗个 热水澡 早点 休息",
        targetPinyin = "Gōngzuòyìtiān lèile xǐgè rèshuǐzǎo zǎodiǎn xiūxi",
        wordChips = listOf("工作一天:Gōngzuòyìtiān", "累了:lèile", "洗个:xǐgè", "热水澡:rèshuǐzǎo", "早点:zǎodiǎn", "休息:xiūxi"),
        correctAnswer = "工作一天,累了,洗个,热水澡,早点,休息",
        audioToSpeak = "工作一天累了洗个热水澡早点休息。"
    )
)
