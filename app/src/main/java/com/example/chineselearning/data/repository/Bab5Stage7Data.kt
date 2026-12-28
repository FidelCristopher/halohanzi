package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 7: Sedang Berlangsung & Sebentar
 * Kosakata: 正在 (zhèngzài), 在 (zài), 一下 (yíxià)
 */

val bab5Stage7Part1Exercises = listOf(
    Exercise(
        id = "u5_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正在",
        targetPinyin = "zhèngzài",
        targetTranslation = "sedang",
        correctAnswer = "sedang",
        audioToSpeak = "正在",
        pictureOptions = listOf(
            PictureOption("u5_s7_p1_p1_1", "sedang", "", R.drawable.art_tour_travel, true),
            PictureOption("u5_s7_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u5_s7_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u5_s7_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u5_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在",
        targetPinyin = "zài",
        targetTranslation = "sedang / di",
        correctAnswer = "sedang / di",
        audioToSpeak = "在",
        pictureOptions = listOf(
            PictureOption("u5_s7_p1_p2_1", "sedang / di", "", R.drawable.art_two_friends, true),
            PictureOption("u5_s7_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u5_s7_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u5_s7_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u5_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s7_p1_q3_1", "正在", "zhèngzài", "sedang"),
            MatchPairItem("u5_s7_p1_q3_2", "在", "zài", "sedang / di"),
            MatchPairItem("u5_s7_p1_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s7_p1_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang",
        sentenceWithBlank = "正在 (________)",
        targetHanzi = "正在",
        targetPinyin = "zhèngzài",
        correctAnswer = "zhengzai",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "正在"
    ),
    Exercise(
        id = "u5_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang / di",
        sentenceWithBlank = "在 (________)",
        targetHanzi = "在",
        targetPinyin = "zài",
        correctAnswer = "zai",
        keyboardKeys = listOf("z", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "在"
    ),
    Exercise(
        id = "u5_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 正在 看 书 呢",
        targetPinyin = "Tā zhèngzài kàn shū ne",
        targetTranslation = "Dia sedang membaca buku.",
        options = listOf(
            "Dia sedang membaca buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia sedang membaca buku.",
        audioToSpeak = "他正在看书呢。"
    ),
    Exercise(
        id = "u5_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 稍微 等 一下",
        targetPinyin = "Qǐng shāowēi děng yíxià",
        targetTranslation = "Tolong tunggu sebentar.",
        options = listOf(
            "Tolong tunggu sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tunggu sebentar.",
        audioToSpeak = "请稍微等一下。"
    ),
    Exercise(
        id = "u5_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 正在 看 书 呢",
        targetPinyin = "Tā zhèngzài kàn shū ne",
        targetTranslation = "Dia sedang membaca buku.",
        sentenceWithBlank = "Dia sedang membaca buku. (arti 正在 = ________)",
        options = listOf("sedang", "pagi hari", "pagi", "pagi menjelang siang"),
        correctAnswer = "sedang",
        audioToSpeak = "他正在看书呢。"
    ),
    Exercise(
        id = "u5_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sedang membaca buku.",
        targetHanzi = "他 正在 看 书 呢",
        targetPinyin = "Tā zhèngzài kàn shū ne",
        wordChips = listOf("他:Tā", "正在:zhèngzài", "看:kàn", "书:shū", "呢:ne"),
        correctAnswer = "他,正在,看,书,呢",
        illustrationRes = 0,
        audioToSpeak = "他正在看书呢。"
    ),
    Exercise(
        id = "u5_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong tunggu sebentar.",
        targetHanzi = "请 稍微 等 一下",
        targetPinyin = "Qǐng shāowēi děng yíxià",
        wordChips = listOf("请:Qǐng", "稍微:shāowēi", "等:děng", "一下:yíxià"),
        correctAnswer = "请,稍微,等,一下",
        audioToSpeak = "请稍微等一下。"
    )
)

val bab5Stage7Part2Exercises = listOf(
    Exercise(
        id = "u5_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在",
        targetPinyin = "zài",
        targetTranslation = "sedang / di",
        correctAnswer = "sedang / di",
        audioToSpeak = "在",
        pictureOptions = listOf(
            PictureOption("u5_s7_p2_p1_1", "sedang / di", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u5_s7_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u5_s7_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u5_s7_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u5_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一下",
        targetPinyin = "yíxià",
        targetTranslation = "sebentar / sekali",
        correctAnswer = "sebentar / sekali",
        audioToSpeak = "一下",
        pictureOptions = listOf(
            PictureOption("u5_s7_p2_p2_1", "sebentar / sekali", "", R.drawable.art_work_clipboard, true),
            PictureOption("u5_s7_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u5_s7_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u5_s7_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u5_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s7_p2_q3_1", "在", "zài", "sedang / di"),
            MatchPairItem("u5_s7_p2_q3_2", "一下", "yíxià", "sebentar / sekali"),
            MatchPairItem("u5_s7_p2_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s7_p2_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang / di",
        sentenceWithBlank = "在 (________)",
        targetHanzi = "在",
        targetPinyin = "zài",
        correctAnswer = "zai",
        keyboardKeys = listOf("z", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "在"
    ),
    Exercise(
        id = "u5_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebentar / sekali",
        sentenceWithBlank = "一下 (________)",
        targetHanzi = "一下",
        targetPinyin = "yíxià",
        correctAnswer = "yixia",
        keyboardKeys = listOf("y", "i", "x", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "一下"
    ),
    Exercise(
        id = "u5_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 正在 厨房 里做 晚饭 呢",
        targetPinyin = "Māma zhèngzài chúfáng lǐzuò wǎnfàn ne",
        targetTranslation = "Ibu sedang memasak makan malam di dapur.",
        options = listOf(
            "Ibu sedang memasak makan malam di dapur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu sedang memasak makan malam di dapur.",
        audioToSpeak = "妈妈正在厨房里做晚饭呢。"
    ),
    Exercise(
        id = "u5_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在 听 音乐 你先 坐 一下",
        targetPinyin = "Wǒzài tīng yīnyuè nǐxiān zuò yíxià",
        targetTranslation = "Saya sedang dengar musik, silakan duduk sebentar.",
        options = listOf(
            "Saya sedang dengar musik, silakan duduk sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sedang dengar musik, silakan duduk sebentar.",
        audioToSpeak = "我在听音乐你先坐一下。"
    ),
    Exercise(
        id = "u5_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 正在 厨房 里做 晚饭 呢",
        targetPinyin = "Māma zhèngzài chúfáng lǐzuò wǎnfàn ne",
        targetTranslation = "Ibu sedang memasak makan malam di dapur.",
        sentenceWithBlank = "Ibu sedang memasak makan malam di dapur. (arti 在 = ________)",
        options = listOf("sedang", "pagi hari", "pagi", "pagi menjelang siang"),
        correctAnswer = "sedang",
        audioToSpeak = "妈妈正在厨房里做晚饭呢。"
    ),
    Exercise(
        id = "u5_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu sedang memasak makan malam di dapur.",
        targetHanzi = "妈妈 正在 厨房 里做 晚饭 呢",
        targetPinyin = "Māma zhèngzài chúfáng lǐzuò wǎnfàn ne",
        wordChips = listOf("妈妈:Māma", "正在:zhèngzài", "厨房:chúfáng", "里做:lǐzuò", "晚饭:wǎnfàn", "呢:ne"),
        correctAnswer = "妈妈,正在,厨房,里做,晚饭,呢",
        illustrationRes = 0,
        audioToSpeak = "妈妈正在厨房里做晚饭呢。"
    ),
    Exercise(
        id = "u5_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sedang dengar musik, silakan duduk sebentar.",
        targetHanzi = "我在 听 音乐 你先 坐 一下",
        targetPinyin = "Wǒzài tīng yīnyuè nǐxiān zuò yíxià",
        wordChips = listOf("我在:Wǒzài", "听:tīng", "音乐:yīnyuè", "你先:nǐxiān", "坐:zuò", "一下:yíxià"),
        correctAnswer = "我在,听,音乐,你先,坐,一下",
        audioToSpeak = "我在听音乐你先坐一下。"
    )
)
