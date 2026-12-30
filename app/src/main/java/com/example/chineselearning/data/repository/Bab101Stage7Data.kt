package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage7Part1Exercises = listOf(
    Exercise(
        id = "u101_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他来自北京。",
        targetPinyin = "Tā lái zì Běijīng.",
        targetTranslation = "Dia berasal dari Beijing.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "自:zì", "来:lái", "北京。:Běijīng."),
        correctAnswer = "他,来,自,北京。",
        audioToSpeak = "他来自北京。"
    ),
    Exercise(
        id = "u101_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "三分之一。",
        targetPinyin = "Sān fēn zhī yī.",
        targetTranslation = "Satu per tiga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("分:fēn", "三:Sān", "之:zhī", "一。:yī."),
        correctAnswer = "三,分,之,一。",
        audioToSpeak = "三分之一。"
    ),
    Exercise(
        id = "u101_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他来自北京。",
        targetPinyin = "Tā lái zì Běijīng.",
        targetTranslation = "Dia berasal dari Beijing.",
        sentenceWithBlank = "____ 来 自 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "北京。:Běijīng.", "自:zì", "来:lái"),
        correctAnswer = "他,北京。",
        audioToSpeak = "他来自北京。"
    ),
    Exercise(
        id = "u101_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "三分之一。",
        targetPinyin = "Sān fēn zhī yī.",
        targetTranslation = "Satu per tiga.",
        sentenceWithBlank = "____ 分 之 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("三:Sān", "一。:yī.", "分:fēn", "之:zhī"),
        correctAnswer = "三,一。",
        audioToSpeak = "三分之一。"
    ),
    Exercise(
        id = "u101_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自",
        targetPinyin = "zì",
        targetTranslation = "Sejak / dari",
        correctAnswer = "Sejak / dari",
        audioToSpeak = "自",
        pictureOptions = listOf(
            PictureOption("u101_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u101_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u101_s7_p1_opt1_1", "Sejak / dari", "", R.drawable.art_person_single, true)
        )
    ),

    Exercise(
        id = "u101_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之",
        targetPinyin = "zhī",
        targetTranslation = "Dari / partikel penghubung",
        correctAnswer = "Dari / partikel penghubung",
        audioToSpeak = "之",
        pictureOptions = listOf(
            PictureOption("u101_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u101_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u101_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u101_s7_p1_opt2_1", "Dari / partikel penghubung", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u101_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s7_p1_m3_1", "自", "zì", "Sejak / dari"),
            MatchPairItem("u101_s7_p1_m3_2", "之", "zhī", "Dari / partikel penghubung")
        )
    ),

    Exercise(
        id = "u101_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sejak / dari",
        sentenceWithBlank = "自 (________)",
        targetHanzi = "自",
        targetPinyin = "zì",
        correctAnswer = "zi",
        keyboardKeys = listOf("z", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "自"
    ),

    Exercise(
        id = "u101_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dari / partikel penghubung",
        sentenceWithBlank = "之 (________)",
        targetHanzi = "之",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "之"
    ),

    Exercise(
        id = "u101_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 来 自 北京。",
        targetPinyin = "Tā lái zì Běijīng.",
        targetTranslation = "Dia berasal dari Beijing.",
        correctAnswer = "Dia berasal dari Beijing.",
        audioToSpeak = "他来自北京。",
        options = listOf(
            "Dia berasal dari Beijing.",
            "Kita selamanya adalah teman baik.",
            "Tolong kamu tulis ulang sekali lagi.",
            "Waktu sudah tidak pagi lagi."
        )
    ),

    Exercise(
        id = "u101_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "三 分 之 一。",
        targetPinyin = "Sān fēn zhī yī.",
        targetTranslation = "Satu per tiga.",
        correctAnswer = "Satu per tiga.",
        illustrationRes = 0,
        audioToSpeak = "三分之一。",
        options = listOf(
            "Satu per tiga.",
            "Semudah ini, kamu ternyata salah mengerjakan.",
            "Dia berasal dari Beijing.",
            "Ini adalah salah satu buku terbaik."
        )
    ),

    Exercise(
        id = "u101_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berasal dari Beijing.",
        targetHanzi = "他 来 自 北京。",
        targetPinyin = "Tā lái zì Běijīng.",
        wordChips = listOf("他:Tā", "自:zì", "来:lái", "北京。:Běijīng."),
        correctAnswer = "他,来,自,北京。",
        illustrationRes = 0,
        audioToSpeak = "他来自北京。"
    ),

    Exercise(
        id = "u101_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Satu per tiga.",
        targetHanzi = "三 分 之 一。",
        targetPinyin = "Sān fēn zhī yī.",
        wordChips = listOf("分:fēn", "三:Sān", "之:zhī", "一。:yī."),
        correctAnswer = "三,分,之,一。",
        audioToSpeak = "三分之一。"
    )
)

val bab101Stage7Part2Exercises = listOf(
    Exercise(
        id = "u101_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之",
        targetPinyin = "zhī",
        targetTranslation = "Dari / partikel penghubung",
        correctAnswer = "Dari / partikel penghubung",
        audioToSpeak = "之",
        pictureOptions = listOf(
            PictureOption("u101_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u101_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u101_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u101_s7_p2_opt1_1", "Dari / partikel penghubung", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u101_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自",
        targetPinyin = "zì",
        targetTranslation = "Sejak / dari",
        correctAnswer = "Sejak / dari",
        audioToSpeak = "自",
        pictureOptions = listOf(
            PictureOption("u101_s7_p2_q2_pc1_opt4", "Sejak / dari", "", R.drawable.art_person_single, true),
            PictureOption("u101_s7_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u101_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s7_p2_q2_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u101_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s7_p2_m2_1", "自", "zì", "Sejak / dari"),
            MatchPairItem("u101_s7_p2_m2_2", "之", "zhī", "Dari / partikel penghubung")
        )
    ),

    Exercise(
        id = "u101_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dari / partikel penghubung",
        sentenceWithBlank = "之 (________)",
        targetHanzi = "之",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "之"
    ),

    Exercise(
        id = "u101_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 最好 的 书 之一。",
        targetPinyin = "Zhè shì zuìhǎo de shū zhīyī.",
        targetTranslation = "Ini adalah salah satu buku terbaik.",
        correctAnswer = "Ini adalah salah satu buku terbaik.",
        audioToSpeak = "这是最好的书之一。",
        options = listOf(
            "Ini adalah salah satu buku terbaik.",
            "Tolong kamu tulis ulang sekali lagi.",
            "Waktu sudah tidak pagi lagi.",
            "Mereka berdua mengucapkan jawaban bersamaan."
        )
    ),

    Exercise(
        id = "u101_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "自 去年 开始， 我 每天 跑步。",
        targetPinyin = "Zì qùnián kāishǐ, wǒ měitiān pǎobù.",
        targetTranslation = "Sejak tahun lalu, aku berlari setiap hari.",
        correctAnswer = "Sejak tahun lalu, aku berlari setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "自去年开始，我每天跑步。",
        options = listOf(
            "Sejak tahun lalu, aku berlari setiap hari.",
            "Dia berasal dari Beijing.",
            "Satu per tiga.",
            "Ini adalah salah satu buku terbaik."
        )
    ),

    Exercise(
        id = "u101_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah salah satu buku terbaik.",
        targetHanzi = "这 是 最好 的 书 之一。",
        targetPinyin = "Zhè shì zuìhǎo de shū zhīyī.",
        wordChips = listOf("这:Zhè", "的:de", "之一。:zhīyī.", "最好:zuìhǎo", "书:shū", "是:shì"),
        correctAnswer = "这,是,最好,的,书,之一。",
        illustrationRes = 0,
        audioToSpeak = "这是最好的书之一。"
    ),

    Exercise(
        id = "u101_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak tahun lalu, aku berlari setiap hari.",
        targetHanzi = "自 去年 开始， 我 每天 跑步。",
        targetPinyin = "Zì qùnián kāishǐ, wǒ měitiān pǎobù.",
        wordChips = listOf("跑步。:pǎobù.", "开始，:kāishǐ,", "自:Zì", "去年:qùnián", "我:wǒ", "每天:měitiān"),
        correctAnswer = "自,去年,开始，,我,每天,跑步。",
        audioToSpeak = "自去年开始，我每天跑步。"
    )
)
