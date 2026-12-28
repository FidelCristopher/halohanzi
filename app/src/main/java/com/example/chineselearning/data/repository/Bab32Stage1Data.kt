package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 32 - Stage 1: Pendek, Gemuk & Kurus
 * Kosakata: 矮 (ǎi), 胖 (pàng), 瘦 (shòu)
 */

val bab32Stage1Part1Exercises = listOf(
    Exercise(
        id = "u32_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s1_p1_p1_1", "pendek (tinggi)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u32_s1_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u32_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u32_s1_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u32_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s1_p1_p2_1", "gemuk", "", R.drawable.art_work_clipboard, true),
            PictureOption("u32_s1_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u32_s1_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u32_s1_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u32_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p1_q3_1", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s1_p1_q3_2", "胖", "pàng", "gemuk"),
            MatchPairItem("u32_s1_p1_q3_3", "瘦", "shòu", "kurus / ramping"),
            MatchPairItem("u32_s1_p1_q3_4", "身高", "shēngāo", "tinggi badan")
        )
    ),
    Exercise(
        id = "u32_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendek (tinggi)",
        sentenceWithBlank = "矮 (________)",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "矮"
    ),
    Exercise(
        id = "u32_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gemuk",
        sentenceWithBlank = "胖 (________)",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        correctAnswer = "pang",
        keyboardKeys = listOf("p", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "胖"
    ),
    Exercise(
        id = "u32_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 比 哥哥 矮 一点",
        targetPinyin = "Dìdi bǐ gēge ǎi yìdiǎn",
        targetTranslation = "Adik sedikit lebih pendek dari kakak.",
        options = listOf(
            "Adik sedikit lebih pendek dari kakak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik sedikit lebih pendek dari kakak.",
        audioToSpeak = "弟弟比哥哥矮一点。"
    ),
    Exercise(
        id = "u32_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 坚持 跑步 瘦 了",
        targetPinyin = "Zuìjìn jiānchí pǎobù shòu le",
        targetTranslation = "Belakangan rutin lari jadi lebih ramping.",
        options = listOf(
            "Belakangan rutin lari jadi lebih ramping.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belakangan rutin lari jadi lebih ramping.",
        audioToSpeak = "最近坚持跑步瘦了。"
    ),
    Exercise(
        id = "u32_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "弟弟 比 哥哥 矮 一点",
        targetPinyin = "Dìdi bǐ gēge ǎi yìdiǎn",
        targetTranslation = "Adik sedikit lebih pendek dari kakak.",
        sentenceWithBlank = "Adik sedikit lebih pendek dari kakak. (arti 矮 = ________)",
        options = listOf("pendek (tinggi)", "gemuk", "kurus", "tinggi badan"),
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "弟弟比哥哥矮一点。"
    ),
    Exercise(
        id = "u32_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik sedikit lebih pendek dari kakak.",
        targetHanzi = "弟弟 比 哥哥 矮 一点",
        targetPinyin = "Dìdi bǐ gēge ǎi yìdiǎn",
        wordChips = listOf("弟弟:Dìdi", "比:bǐ", "哥哥:gēge", "矮:ǎi", "一点:yìdiǎn"),
        correctAnswer = "弟弟,比,哥哥,矮,一点",
        illustrationRes = 0,
        audioToSpeak = "弟弟比哥哥矮一点。"
    ),
    Exercise(
        id = "u32_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Belakangan rutin lari jadi lebih ramping.",
        targetHanzi = "最近 坚持 跑步 瘦 了",
        targetPinyin = "Zuìjìn jiānchí pǎobù shòu le",
        wordChips = listOf("最近:Zuìjìn", "坚持:jiānchí", "跑步:pǎobù", "瘦:shòu", "了:le"),
        correctAnswer = "最近,坚持,跑步,瘦,了",
        audioToSpeak = "最近坚持跑步瘦了。"
    )
)

val bab32Stage1Part2Exercises = listOf(
    Exercise(
        id = "u32_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s1_p2_p1_1", "gemuk", "", R.drawable.art_edu_study, true),
            PictureOption("u32_s1_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u32_s1_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u32_s1_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u32_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瘦",
        targetPinyin = "shòu",
        targetTranslation = "kurus / ramping",
        correctAnswer = "kurus / ramping",
        audioToSpeak = "瘦",
        pictureOptions = listOf(
            PictureOption("u32_s1_p2_p2_1", "kurus / ramping", "", R.drawable.art_tour_travel, true),
            PictureOption("u32_s1_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u32_s1_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u32_s1_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u32_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p2_q3_1", "胖", "pàng", "gemuk"),
            MatchPairItem("u32_s1_p2_q3_2", "瘦", "shòu", "kurus / ramping"),
            MatchPairItem("u32_s1_p2_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s1_p2_q3_4", "身高", "shēngāo", "tinggi badan")
        )
    ),
    Exercise(
        id = "u32_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gemuk",
        sentenceWithBlank = "胖 (________)",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        correctAnswer = "pang",
        keyboardKeys = listOf("p", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "胖"
    ),
    Exercise(
        id = "u32_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurus / ramping",
        sentenceWithBlank = "瘦 (________)",
        targetHanzi = "瘦",
        targetPinyin = "shòu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "瘦"
    ),
    Exercise(
        id = "u32_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不胖 不瘦 身体 健康 才是最 重要的",
        targetPinyin = "Búpàng búshòu shēntǐ jiànkāng cáishìzuì zhòngyàode",
        targetTranslation = "Tidak terlalu gemuk atau kurus, tubuh sehatlah yang paling penting.",
        options = listOf(
            "Tidak terlalu gemuk atau kurus, tubuh sehatlah yang paling penting.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak terlalu gemuk atau kurus, tubuh sehatlah yang paling penting.",
        audioToSpeak = "不胖不瘦身体健康才是最重要的。"
    ),
    Exercise(
        id = "u32_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "以前 那棵矮 小树现在 已经 长得 很高了",
        targetPinyin = "Yǐqián nàkēǎi xiǎoshùxiànzài yǐjīng zhǎngde hěngāole",
        targetTranslation = "Pohon kecil pendek itu sekarang sudah tumbuh sangat tinggi.",
        options = listOf(
            "Pohon kecil pendek itu sekarang sudah tumbuh sangat tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pohon kecil pendek itu sekarang sudah tumbuh sangat tinggi.",
        audioToSpeak = "以前那棵矮小树现在已经长得很高了。"
    ),
    Exercise(
        id = "u32_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "不胖 不瘦 身体 健康 才是最 重要的",
        targetPinyin = "Búpàng búshòu shēntǐ jiànkāng cáishìzuì zhòngyàode",
        targetTranslation = "Tidak terlalu gemuk atau kurus, tubuh sehatlah yang paling penting.",
        sentenceWithBlank = "Tidak terlalu gemuk atau kurus, tubuh sehatlah yang paling penting. (arti 胖 = ________)",
        options = listOf("gemuk", "pendek (tinggi)", "kurus", "tinggi badan"),
        correctAnswer = "gemuk",
        audioToSpeak = "不胖不瘦身体健康才是最重要的。"
    ),
    Exercise(
        id = "u32_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak terlalu gemuk atau kurus, tubuh sehatlah yang paling penting.",
        targetHanzi = "不胖 不瘦 身体 健康 才是最 重要的",
        targetPinyin = "Búpàng búshòu shēntǐ jiànkāng cáishìzuì zhòngyàode",
        wordChips = listOf("不胖:Búpàng", "不瘦:búshòu", "身体:shēntǐ", "健康:jiànkāng", "才是最:cáishìzuì", "重要的:zhòngyàode"),
        correctAnswer = "不胖,不瘦,身体,健康,才是最,重要的",
        illustrationRes = 0,
        audioToSpeak = "不胖不瘦身体健康才是最重要的。"
    ),
    Exercise(
        id = "u32_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pohon kecil pendek itu sekarang sudah tumbuh sangat tinggi.",
        targetHanzi = "以前 那棵矮 小树现在 已经 长得 很高了",
        targetPinyin = "Yǐqián nàkēǎi xiǎoshùxiànzài yǐjīng zhǎngde hěngāole",
        wordChips = listOf("以前:Yǐqián", "那棵矮:nàkēǎi", "小树现在:xiǎoshùxiànzài", "已经:yǐjīng", "长得:zhǎngde", "很高了:hěngāole"),
        correctAnswer = "以前,那棵矮,小树现在,已经,长得,很高了",
        audioToSpeak = "以前那棵矮小树现在已经长得很高了。"
    )
)
