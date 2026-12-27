package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 34 - Stage 2: Lapar, Manis & Gula
 * Kosakata: 饿 (è), 甜 (tián), 糖 (táng)
 */

val bab34Stage2Part1Exercises = listOf(
    Exercise(
        id = "u34_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饿",
        targetPinyin = "è",
        targetTranslation = "lapar",
        correctAnswer = "lapar",
        audioToSpeak = "饿",
        pictureOptions = listOf(
            PictureOption("u34_s2_p1_p1_1", "lapar", "", R.drawable.art_work_clipboard, true),
            PictureOption("u34_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u34_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u34_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u34_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甜",
        targetPinyin = "tián",
        targetTranslation = "manis",
        correctAnswer = "manis",
        audioToSpeak = "甜",
        pictureOptions = listOf(
            PictureOption("u34_s2_p1_p2_1", "manis", "", R.drawable.art_edu_study, true),
            PictureOption("u34_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u34_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u34_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u34_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p1_q3_1", "饿", "è", "lapar"),
            MatchPairItem("u34_s2_p1_q3_2", "甜", "tián", "manis"),
            MatchPairItem("u34_s2_p1_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s2_p1_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lapar",
        sentenceWithBlank = "饿 (________)",
        targetHanzi = "饿",
        targetPinyin = "è",
        correctAnswer = "e",
        keyboardKeys = listOf("e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "饿"
    ),
    Exercise(
        id = "u34_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manis",
        sentenceWithBlank = "甜 (________)",
        targetHanzi = "甜",
        targetPinyin = "tián",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "甜"
    ),
    Exercise(
        id = "u34_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我饿 了 先 吃饭 吧",
        targetPinyin = "Wǒè le xiān chīfàn ba",
        targetTranslation = "Saya lapar, makan dulu yuk.",
        options = listOf(
            "Saya lapar, makan dulu yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya lapar, makan dulu yuk.",
        audioToSpeak = "我饿了先吃饭吧。"
    ),
    Exercise(
        id = "u34_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 西瓜 真 甜",
        targetPinyin = "Zhè gè xīguā zhēn tián",
        targetTranslation = "Semangka ini manis sekali.",
        options = listOf(
            "Semangka ini manis sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semangka ini manis sekali.",
        audioToSpeak = "这个西瓜真甜。"
    ),
    Exercise(
        id = "u34_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我饿 了 先 吃饭 吧",
        targetPinyin = "Wǒè le xiān chīfàn ba",
        targetTranslation = "Saya lapar, makan dulu yuk.",
        sentenceWithBlank = "Saya lapar, makan dulu yuk. (arti 饿 = ________)",
        options = listOf("lapar", "kue tart", "kenyang", "haus"),
        correctAnswer = "lapar",
        audioToSpeak = "我饿了先吃饭吧。"
    ),
    Exercise(
        id = "u34_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya lapar, makan dulu yuk.",
        targetHanzi = "我饿 了 先 吃饭 吧",
        targetPinyin = "Wǒè le xiān chīfàn ba",
        wordChips = listOf("我饿:Wǒè", "了:le", "先:xiān", "吃饭:chīfàn", "吧:ba"),
        correctAnswer = "我饿,了,先,吃饭,吧",
        illustrationRes = 0,
        audioToSpeak = "我饿了先吃饭吧。"
    ),
    Exercise(
        id = "u34_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semangka ini manis sekali.",
        targetHanzi = "这 个 西瓜 真 甜",
        targetPinyin = "Zhè gè xīguā zhēn tián",
        wordChips = listOf("这:Zhè", "个:gè", "西瓜:xīguā", "真:zhēn", "甜:tián"),
        correctAnswer = "这,个,西瓜,真,甜",
        audioToSpeak = "这个西瓜真甜。"
    )
)

val bab34Stage2Part2Exercises = listOf(
    Exercise(
        id = "u34_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甜",
        targetPinyin = "tián",
        targetTranslation = "manis",
        correctAnswer = "manis",
        audioToSpeak = "甜",
        pictureOptions = listOf(
            PictureOption("u34_s2_p2_p1_1", "manis", "", R.drawable.art_tour_travel, true),
            PictureOption("u34_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u34_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u34_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u34_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糖",
        targetPinyin = "táng",
        targetTranslation = "gula / permen",
        correctAnswer = "gula / permen",
        audioToSpeak = "糖",
        pictureOptions = listOf(
            PictureOption("u34_s2_p2_p2_1", "gula / permen", "", R.drawable.art_two_friends, true),
            PictureOption("u34_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u34_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u34_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u34_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p2_q3_1", "甜", "tián", "manis"),
            MatchPairItem("u34_s2_p2_q3_2", "糖", "táng", "gula / permen"),
            MatchPairItem("u34_s2_p2_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s2_p2_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manis",
        sentenceWithBlank = "甜 (________)",
        targetHanzi = "甜",
        targetPinyin = "tián",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "甜"
    ),
    Exercise(
        id = "u34_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gula / permen",
        sentenceWithBlank = "糖 (________)",
        targetHanzi = "糖",
        targetPinyin = "táng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "糖"
    ),
    Exercise(
        id = "u34_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这杯 咖啡 我不 加糖 喜欢 原味的",
        targetPinyin = "Zhèbēi kāfēi wǒbù jiātáng xǐhuan yuánwèide",
        targetTranslation = "Kopi ini saya tidak pakai gula, suka rasa aslinya.",
        options = listOf(
            "Kopi ini saya tidak pakai gula, suka rasa aslinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kopi ini saya tidak pakai gula, suka rasa aslinya.",
        audioToSpeak = "这杯咖啡我不加糖喜欢原味的。"
    ),
    Exercise(
        id = "u34_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动完 特别饿 一口气 吃了 两碗 饭",
        targetPinyin = "Yùndòngwán tèbiéè yìkǒuqì chīle liǎngwǎn fàn",
        targetTranslation = "Selesai olahraga sangat lapar, langsung habis dua mangkuk nasi.",
        options = listOf(
            "Selesai olahraga sangat lapar, langsung habis dua mangkuk nasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selesai olahraga sangat lapar, langsung habis dua mangkuk nasi.",
        audioToSpeak = "运动完特别饿一口气吃了两碗饭。"
    ),
    Exercise(
        id = "u34_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这杯 咖啡 我不 加糖 喜欢 原味的",
        targetPinyin = "Zhèbēi kāfēi wǒbù jiātáng xǐhuan yuánwèide",
        targetTranslation = "Kopi ini saya tidak pakai gula, suka rasa aslinya.",
        sentenceWithBlank = "Kopi ini saya tidak pakai gula, suka rasa aslinya. (arti 甜 = ________)",
        options = listOf("manis", "kue tart", "kenyang", "haus"),
        correctAnswer = "manis",
        audioToSpeak = "这杯咖啡我不加糖喜欢原味的。"
    ),
    Exercise(
        id = "u34_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kopi ini saya tidak pakai gula, suka rasa aslinya.",
        targetHanzi = "这杯 咖啡 我不 加糖 喜欢 原味的",
        targetPinyin = "Zhèbēi kāfēi wǒbù jiātáng xǐhuan yuánwèide",
        wordChips = listOf("这杯:Zhèbēi", "咖啡:kāfēi", "我不:wǒbù", "加糖:jiātáng", "喜欢:xǐhuan", "原味的:yuánwèide"),
        correctAnswer = "这杯,咖啡,我不,加糖,喜欢,原味的",
        illustrationRes = 0,
        audioToSpeak = "这杯咖啡我不加糖喜欢原味的。"
    ),
    Exercise(
        id = "u34_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selesai olahraga sangat lapar, langsung habis dua mangkuk nasi.",
        targetHanzi = "运动完 特别饿 一口气 吃了 两碗 饭",
        targetPinyin = "Yùndòngwán tèbiéè yìkǒuqì chīle liǎngwǎn fàn",
        wordChips = listOf("运动完:Yùndòngwán", "特别饿:tèbiéè", "一口气:yìkǒuqì", "吃了:chīle", "两碗:liǎngwǎn", "饭:fàn"),
        correctAnswer = "运动完,特别饿,一口气,吃了,两碗,饭",
        audioToSpeak = "运动完特别饿一口气吃了两碗饭。"
    )
)
