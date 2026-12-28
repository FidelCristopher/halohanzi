package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 261 - Stage 1: Konsep, Alur Pikir & Bayangan
 * Kosakata: 理念 (lǐniàn), 思路 (sīlù), 设想 (shèxiǎng)
 */

val bab261Stage1Part1Exercises = listOf(
    Exercise(
        id = "u261_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s1_p1_p1_1", "konsep / prinsip", "", R.drawable.art_tour_travel, true),
            PictureOption("u261_s1_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u261_s1_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u261_s1_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u261_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s1_p1_p2_1", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s1_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u261_s1_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u261_s1_p1_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u261_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s1_p1_q3_1", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s1_p1_q3_2", "思路", "sīlù", "alur pemikiran"),
            MatchPairItem("u261_s1_p1_q3_3", "设想", "shèxiǎng", "membayangkan / gagasan"),
            MatchPairItem("u261_s1_p1_q3_4", "怀念", "huáiniàn", "mengenang dengan rindu")
        )
    ),
    Exercise(
        id = "u261_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsep / prinsip",
        sentenceWithBlank = "理念 (________)",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        correctAnswer = "linian",
        keyboardKeys = listOf("l", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "理念"
    ),
    Exercise(
        id = "u261_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alur pemikiran",
        sentenceWithBlank = "思路 (________)",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        correctAnswer = "silu",
        keyboardKeys = listOf("s", "i", "l", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "思路"
    ),
    Exercise(
        id = "u261_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 餐厅 坚持 健康 环保 的 经营 理念",
        targetPinyin = "Zhèjiā cāntīng jiānchí jiànkāng huánbǎo de jīngyíng lǐniàn",
        targetTranslation = "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan.",
        options = listOf(
            "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan.",
        audioToSpeak = "这家餐厅坚持健康环保的经营理念。"
    ),
    Exercise(
        id = "u261_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 说话 思路 非常 清晰 大家 一听 就懂",
        targetPinyin = "Tā shuōhuà sīlù fēicháng qīngxī dàjiā yìtīng jiùdǒng",
        targetTranslation = "Alur pemikirannya saat bicara sangat jelas sehingga semua langsung paham.",
        options = listOf(
            "Alur pemikirannya saat bicara sangat jelas sehingga semua langsung paham.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Alur pemikirannya saat bicara sangat jelas sehingga semua langsung paham.",
        audioToSpeak = "他说话思路非常清晰大家一听就懂。"
    ),
    Exercise(
        id = "u261_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 餐厅 坚持 健康 环保 的 经营 理念",
        targetPinyin = "Zhèjiā cāntīng jiānchí jiànkāng huánbǎo de jīngyíng lǐniàn",
        targetTranslation = "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan.",
        sentenceWithBlank = "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan. (arti 理念 = ________)",
        options = listOf("konsep", "alur pemikiran", "membayangkan", "mengenang dengan rindu"),
        correctAnswer = "konsep",
        audioToSpeak = "这家餐厅坚持健康环保的经营理念。"
    ),
    Exercise(
        id = "u261_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan.",
        targetHanzi = "这家 餐厅 坚持 健康 环保 的 经营 理念",
        targetPinyin = "Zhèjiā cāntīng jiānchí jiànkāng huánbǎo de jīngyíng lǐniàn",
        wordChips = listOf("这家:Zhèjiā", "餐厅:cāntīng", "坚持:jiānchí", "健康:jiànkāng", "环保:huánbǎo", "的:de", "经营:jīngyíng", "理念:lǐniàn"),
        correctAnswer = "这家,餐厅,坚持,健康,环保,的,经营,理念",
        illustrationRes = 0,
        audioToSpeak = "这家餐厅坚持健康环保的经营理念。"
    ),
    Exercise(
        id = "u261_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Alur pemikirannya saat bicara sangat jelas sehingga semua langsung paham.",
        targetHanzi = "他 说话 思路 非常 清晰 大家 一听 就懂",
        targetPinyin = "Tā shuōhuà sīlù fēicháng qīngxī dàjiā yìtīng jiùdǒng",
        wordChips = listOf("他:Tā", "说话:shuōhuà", "思路:sīlù", "非常:fēicháng", "清晰:qīngxī", "大家:dàjiā", "一听:yìtīng", "就懂:jiùdǒng"),
        correctAnswer = "他,说话,思路,非常,清晰,大家,一听,就懂",
        audioToSpeak = "他说话思路非常清晰大家一听就懂。"
    )
)

val bab261Stage1Part2Exercises = listOf(
    Exercise(
        id = "u261_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s1_p2_p1_1", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s1_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u261_s1_p2_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u261_s1_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u261_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设想",
        targetPinyin = "shèxiǎng",
        targetTranslation = "membayangkan / gagasan",
        correctAnswer = "membayangkan / gagasan",
        audioToSpeak = "设想",
        pictureOptions = listOf(
            PictureOption("u261_s1_p2_p2_1", "membayangkan / gagasan", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u261_s1_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u261_s1_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u261_s1_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u261_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s1_p2_q3_1", "思路", "sīlù", "alur pemikiran"),
            MatchPairItem("u261_s1_p2_q3_2", "设想", "shèxiǎng", "membayangkan / gagasan"),
            MatchPairItem("u261_s1_p2_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s1_p2_q3_4", "怀念", "huáiniàn", "mengenang dengan rindu")
        )
    ),
    Exercise(
        id = "u261_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alur pemikiran",
        sentenceWithBlank = "思路 (________)",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        correctAnswer = "silu",
        keyboardKeys = listOf("s", "i", "l", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "思路"
    ),
    Exercise(
        id = "u261_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membayangkan / gagasan",
        sentenceWithBlank = "设想 (________)",
        targetHanzi = "设想",
        targetPinyin = "shèxiǎng",
        correctAnswer = "shexiang",
        keyboardKeys = listOf("s", "h", "e", "x", "i", "a", "n", "g", "o", "u", "b", "d"),
        audioToSpeak = "设想"
    ),
    Exercise(
        id = "u261_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 改造 设想 很 有趣 我们可以 试试看",
        targetPinyin = "Zhège gǎizào shèxiǎng hěn yǒuqù wǒmenkěyǐ shìshìkàn",
        targetTranslation = "Gagasan renovasi ini sangat menarik, kita bisa mencobanya.",
        options = listOf(
            "Gagasan renovasi ini sangat menarik, kita bisa mencobanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gagasan renovasi ini sangat menarik, kita bisa mencobanya.",
        audioToSpeak = "这个改造设想很有趣我们可以试试看。"
    ),
    Exercise(
        id = "u261_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "换个 角度 思考 也许 会 打开 新的 思路",
        targetPinyin = "Huàngè jiǎodù sīkǎo yěxǔ huì dǎkāi xīnde sīlù",
        targetTranslation = "Berpikir dari sudut pandang lain mungkin membuka alur pikir baru.",
        options = listOf(
            "Berpikir dari sudut pandang lain mungkin membuka alur pikir baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berpikir dari sudut pandang lain mungkin membuka alur pikir baru.",
        audioToSpeak = "换个角度思考也许会打开新的思路。"
    ),
    Exercise(
        id = "u261_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 改造 设想 很 有趣 我们可以 试试看",
        targetPinyin = "Zhège gǎizào shèxiǎng hěn yǒuqù wǒmenkěyǐ shìshìkàn",
        targetTranslation = "Gagasan renovasi ini sangat menarik, kita bisa mencobanya.",
        sentenceWithBlank = "Gagasan renovasi ini sangat menarik, kita bisa mencobanya. (arti 思路 = ________)",
        options = listOf("alur pemikiran", "konsep", "membayangkan", "mengenang dengan rindu"),
        correctAnswer = "alur pemikiran",
        audioToSpeak = "这个改造设想很有趣我们可以试试看。"
    ),
    Exercise(
        id = "u261_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gagasan renovasi ini sangat menarik, kita bisa mencobanya.",
        targetHanzi = "这个 改造 设想 很 有趣 我们可以 试试看",
        targetPinyin = "Zhège gǎizào shèxiǎng hěn yǒuqù wǒmenkěyǐ shìshìkàn",
        wordChips = listOf("这个:Zhège", "改造:gǎizào", "设想:shèxiǎng", "很:hěn", "有趣:yǒuqù", "我们可以:wǒmenkěyǐ", "试试看:shìshìkàn"),
        correctAnswer = "这个,改造,设想,很,有趣,我们可以,试试看",
        illustrationRes = 0,
        audioToSpeak = "这个改造设想很有趣我们可以试试看。"
    ),
    Exercise(
        id = "u261_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berpikir dari sudut pandang lain mungkin membuka alur pikir baru.",
        targetHanzi = "换个 角度 思考 也许 会 打开 新的 思路",
        targetPinyin = "Huàngè jiǎodù sīkǎo yěxǔ huì dǎkāi xīnde sīlù",
        wordChips = listOf("换个:Huàngè", "角度:jiǎodù", "思考:sīkǎo", "也许:yěxǔ", "会:huì", "打开:dǎkāi", "新的:xīnde", "思路:sīlù"),
        correctAnswer = "换个,角度,思考,也许,会,打开,新的,思路",
        audioToSpeak = "换个角度思考也许会打开新的思路。"
    )
)
