package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage7Part1Exercises = listOf(
    Exercise(
        id = "u58_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请你不要伤心。",
        targetPinyin = "Qǐng nǐ búyào shāngxīn.",
        targetTranslation = "Tolong jangan bersedih.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不要:búyào", "你:nǐ", "伤心。:shāngxīn.", "请:Qǐng"),
        correctAnswer = "请,你,不要,伤心。",
        audioToSpeak = "请你不要伤心。"
    ),
    Exercise(
        id = "u58_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他失去了工作。",
        targetPinyin = "Tā shīqù le gōngzuò.",
        targetTranslation = "Dia kehilangan pekerjaannya.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("工作。:gōngzuò.", "了:le", "失去:shīqù", "他:Tā"),
        correctAnswer = "他,失去,了,工作。",
        audioToSpeak = "他失去了工作。"
    ),
    Exercise(
        id = "u58_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请你不要伤心。",
        targetPinyin = "Qǐng nǐ búyào shāngxīn.",
        targetTranslation = "Tolong jangan bersedih.",
        sentenceWithBlank = "____ 你 不要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "伤心。:shāngxīn.", "不要:búyào", "你:nǐ"),
        correctAnswer = "请,伤心。",
        audioToSpeak = "请你不要伤心。"
    ),
    Exercise(
        id = "u58_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他失去了工作。",
        targetPinyin = "Tā shīqù le gōngzuò.",
        targetTranslation = "Dia kehilangan pekerjaannya.",
        sentenceWithBlank = "____ 失去 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "工作。:gōngzuò.", "了:le", "失去:shīqù"),
        correctAnswer = "他,工作。",
        audioToSpeak = "他失去了工作。"
    ),
    Exercise(
        id = "u58_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤心",
        targetPinyin = "shāngxīn",
        targetTranslation = "Sedih / patah hati",
        correctAnswer = "Sedih / patah hati",
        audioToSpeak = "伤心",
        pictureOptions = listOf(
            PictureOption("u58_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u58_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u58_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s7_p1_opt1_1", "Sedih / patah hati", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u58_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失去",
        targetPinyin = "shīqù",
        targetTranslation = "Kehilangan",
        correctAnswer = "Kehilangan",
        audioToSpeak = "失去",
        pictureOptions = listOf(
            PictureOption("u58_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u58_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u58_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u58_s7_p1_opt2_1", "Kehilangan", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u58_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s7_p1_m3_1", "伤心", "shāngxīn", "Sedih / patah hati"),
            MatchPairItem("u58_s7_p1_m3_2", "失去", "shīqù", "Kehilangan")
        )
    ),

    Exercise(
        id = "u58_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sedih / patah hati",
        sentenceWithBlank = "伤心 (________)",
        targetHanzi = "伤心",
        targetPinyin = "shāngxīn",
        correctAnswer = "shangxin",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "x", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "伤心"
    ),

    Exercise(
        id = "u58_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kehilangan",
        sentenceWithBlank = "失去 (________)",
        targetHanzi = "失去",
        targetPinyin = "shīqù",
        correctAnswer = "shiqu",
        keyboardKeys = listOf("s", "h", "i", "q", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "失去"
    ),

    Exercise(
        id = "u58_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 你 不要 伤心。",
        targetPinyin = "Qǐng nǐ búyào shāngxīn.",
        targetTranslation = "Tolong jangan bersedih.",
        correctAnswer = "Tolong jangan bersedih.",
        audioToSpeak = "请你不要伤心。",
        options = listOf(
            "Tolong jangan bersedih.",
            "Akhir pekan saya ingin bersantai di rumah.",
            "Hari ini saya sedikit sakit kepala.",
            "Tekanannya sangat besar."
        )
    ),

    Exercise(
        id = "u58_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 失去 了 工作。",
        targetPinyin = "Tā shīqù le gōngzuò.",
        targetTranslation = "Dia kehilangan pekerjaannya.",
        correctAnswer = "Dia kehilangan pekerjaannya.",
        illustrationRes = 0,
        audioToSpeak = "他失去了工作。",
        options = listOf(
            "Dia kehilangan pekerjaannya.",
            "Tidak pergi menjenguknya, saya sangat menyesal.",
            "Tolong jangan bersedih.",
            "Kehilangan teman membuatnya sangat sedih."
        )
    ),

    Exercise(
        id = "u58_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jangan bersedih.",
        targetHanzi = "请 你 不要 伤心。",
        targetPinyin = "Qǐng nǐ búyào shāngxīn.",
        wordChips = listOf("不要:búyào", "你:nǐ", "伤心。:shāngxīn.", "请:Qǐng"),
        correctAnswer = "请,你,不要,伤心。",
        illustrationRes = 0,
        audioToSpeak = "请你不要伤心。"
    ),

    Exercise(
        id = "u58_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia kehilangan pekerjaannya.",
        targetHanzi = "他 失去 了 工作。",
        targetPinyin = "Tā shīqù le gōngzuò.",
        wordChips = listOf("工作。:gōngzuò.", "了:le", "失去:shīqù", "他:Tā"),
        correctAnswer = "他,失去,了,工作。",
        audioToSpeak = "他失去了工作。"
    )
)

val bab58Stage7Part2Exercises = listOf(
    Exercise(
        id = "u58_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失去",
        targetPinyin = "shīqù",
        targetTranslation = "Kehilangan",
        correctAnswer = "Kehilangan",
        audioToSpeak = "失去",
        pictureOptions = listOf(
            PictureOption("u58_s7_p2_opt1_1", "Kehilangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u58_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u58_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u58_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u58_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤心",
        targetPinyin = "shāngxīn",
        targetTranslation = "Sedih / patah hati",
        correctAnswer = "Sedih / patah hati",
        audioToSpeak = "伤心",
        pictureOptions = listOf(
            PictureOption("u58_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s7_p2_q2_pc1_opt4", "Sedih / patah hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u58_s7_p2_q2_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u58_s7_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u58_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s7_p2_m2_1", "伤心", "shāngxīn", "Sedih / patah hati"),
            MatchPairItem("u58_s7_p2_m2_2", "失去", "shīqù", "Kehilangan")
        )
    ),

    Exercise(
        id = "u58_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kehilangan",
        sentenceWithBlank = "失去 (________)",
        targetHanzi = "失去",
        targetPinyin = "shīqù",
        correctAnswer = "shiqu",
        keyboardKeys = listOf("s", "h", "i", "q", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "失去"
    ),

    Exercise(
        id = "u58_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "失去 朋友 让 她 很 伤心。",
        targetPinyin = "Shīqù péngyou ràng tā hěn shāngxīn.",
        targetTranslation = "Kehilangan teman membuatnya sangat sedih.",
        correctAnswer = "Kehilangan teman membuatnya sangat sedih.",
        audioToSpeak = "失去朋友让她很伤心。",
        options = listOf(
            "Kehilangan teman membuatnya sangat sedih.",
            "Hari ini saya sedikit sakit kepala.",
            "Tekanannya sangat besar.",
            "Jangan menindih ponsel dengan buku."
        )
    ),

    Exercise(
        id = "u58_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 伤心 时 喜欢 听 歌。",
        targetPinyin = "Tā shāngxīn shí xǐhuan tīng gē.",
        targetTranslation = "Saat sedih dia suka mendengarkan lagu.",
        correctAnswer = "Saat sedih dia suka mendengarkan lagu.",
        illustrationRes = 0,
        audioToSpeak = "她伤心时喜欢听歌。",
        options = listOf(
            "Saat sedih dia suka mendengarkan lagu.",
            "Tolong jangan bersedih.",
            "Dia kehilangan pekerjaannya.",
            "Kehilangan teman membuatnya sangat sedih."
        )
    ),

    Exercise(
        id = "u58_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kehilangan teman membuatnya sangat sedih.",
        targetHanzi = "失去 朋友 让 她 很 伤心。",
        targetPinyin = "Shīqù péngyou ràng tā hěn shāngxīn.",
        wordChips = listOf("失去:Shīqù", "很:hěn", "朋友:péngyou", "伤心。:shāngxīn.", "让:ràng", "她:tā"),
        correctAnswer = "失去,朋友,让,她,很,伤心。",
        illustrationRes = 0,
        audioToSpeak = "失去朋友让她很伤心。"
    ),

    Exercise(
        id = "u58_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat sedih dia suka mendengarkan lagu.",
        targetHanzi = "她 伤心 时 喜欢 听 歌。",
        targetPinyin = "Tā shāngxīn shí xǐhuan tīng gē.",
        wordChips = listOf("听:tīng", "时:shí", "她:Tā", "喜欢:xǐhuan", "伤心:shāngxīn", "歌。:gē."),
        correctAnswer = "她,伤心,时,喜欢,听,歌。",
        audioToSpeak = "她伤心时喜欢听歌。"
    )
)
