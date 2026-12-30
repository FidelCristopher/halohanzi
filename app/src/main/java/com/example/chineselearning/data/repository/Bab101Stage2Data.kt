package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage2Part1Exercises = listOf(
    Exercise(
        id = "u101_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在去还来得及。",
        targetPinyin = "Xiànzài qù hái láidejí.",
        targetTranslation = "Pergi sekarang masih sempat.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "还:hái", "来得及。:láidejí.", "现在:Xiànzài"),
        correctAnswer = "现在,去,还,来得及。",
        audioToSpeak = "现在去还来得及。"
    ),
    Exercise(
        id = "u101_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天你有空吗？",
        targetPinyin = "Míngtiān nǐ yǒu kòng ma?",
        targetTranslation = "Besok kamu ada waktu luang?",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "明天:Míngtiān", "吗？:ma?", "你:nǐ", "空:kòng"),
        correctAnswer = "明天,你,有,空,吗？",
        audioToSpeak = "明天你有空吗？"
    ),
    Exercise(
        id = "u101_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在去还来得及。",
        targetPinyin = "Xiànzài qù hái láidejí.",
        targetTranslation = "Pergi sekarang masih sempat.",
        sentenceWithBlank = "____ 去 还 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "来得及。:láidejí.", "去:qù", "还:hái"),
        correctAnswer = "现在,来得及。",
        audioToSpeak = "现在去还来得及。"
    ),
    Exercise(
        id = "u101_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天你有空吗？",
        targetPinyin = "Míngtiān nǐ yǒu kòng ma?",
        targetTranslation = "Besok kamu ada waktu luang?",
        sentenceWithBlank = "____ 你 有 空 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "吗？:ma?", "有:yǒu", "你:nǐ"),
        correctAnswer = "明天,吗？",
        audioToSpeak = "明天你有空吗？"
    ),
    Exercise(
        id = "u101_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迟",
        targetPinyin = "chí",
        targetTranslation = "Terlambat / tertunda",
        correctAnswer = "Terlambat / tertunda",
        audioToSpeak = "迟",
        pictureOptions = listOf(
            PictureOption("u101_s2_p1_opt1_1", "Terlambat / tertunda", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u101_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u101_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u101_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来得及",
        targetPinyin = "láidejí",
        targetTranslation = "Masih sempat",
        correctAnswer = "Masih sempat",
        audioToSpeak = "来得及",
        pictureOptions = listOf(
            PictureOption("u101_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u101_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u101_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u101_s2_p1_opt2_1", "Masih sempat", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u101_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空",
        targetPinyin = "kòng",
        targetTranslation = "Waktu luang / kosong",
        correctAnswer = "Waktu luang / kosong",
        audioToSpeak = "空",
        pictureOptions = listOf(
            PictureOption("u101_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u101_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u101_s2_p1_q3_pc1_opt2", "Waktu luang / kosong", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u101_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s2_p1_m3_1", "迟", "chí", "Terlambat / tertunda"),
            MatchPairItem("u101_s2_p1_m3_2", "来得及", "láidejí", "Masih sempat"),
            MatchPairItem("u101_s2_p1_m3_3", "空", "kòng", "Waktu luang / kosong")
        )
    ),

    Exercise(
        id = "u101_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terlambat / tertunda",
        sentenceWithBlank = "迟 (________)",
        targetHanzi = "迟",
        targetPinyin = "chí",
        correctAnswer = "chi",
        keyboardKeys = listOf("c", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "迟"
    ),

    Exercise(
        id = "u101_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masih sempat",
        sentenceWithBlank = "来得及 (________)",
        targetHanzi = "来得及",
        targetPinyin = "láidejí",
        correctAnswer = "laideji",
        keyboardKeys = listOf("l", "a", "i", "d", "e", "j", "o", "u", "n", "g", "h", "s"),
        audioToSpeak = "来得及"
    ),

    Exercise(
        id = "u101_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 去 还 来得及。",
        targetPinyin = "Xiànzài qù hái láidejí.",
        targetTranslation = "Pergi sekarang masih sempat.",
        correctAnswer = "Pergi sekarang masih sempat.",
        audioToSpeak = "现在去还来得及。",
        options = listOf(
            "Pergi sekarang masih sempat.",
            "Maaf, aku datang terlambat.",
            "Kalau ada waktu luang, mainlah ke rumahku.",
            "Tolong tunggu aku tiga puluh detik."
        )
    ),

    Exercise(
        id = "u101_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 你 有 空 吗？",
        targetPinyin = "Míngtiān nǐ yǒu kòng ma?",
        targetTranslation = "Besok kamu ada waktu luang?",
        correctAnswer = "Besok kamu ada waktu luang?",
        illustrationRes = 0,
        audioToSpeak = "明天你有空吗？",
        options = listOf(
            "Besok kamu ada waktu luang?",
            "Malam sudah larut, cepat tidur.",
            "Untuk sementara aku tinggal di rumah teman.",
            "Semalam hujan turun semalaman penuh."
        )
    ),

    Exercise(
        id = "u101_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pergi sekarang masih sempat.",
        targetHanzi = "现在 去 还 来得及。",
        targetPinyin = "Xiànzài qù hái láidejí.",
        wordChips = listOf("去:qù", "还:hái", "来得及。:láidejí.", "现在:Xiànzài"),
        correctAnswer = "现在,去,还,来得及。",
        illustrationRes = 0,
        audioToSpeak = "现在去还来得及。"
    ),

    Exercise(
        id = "u101_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok kamu ada waktu luang?",
        targetHanzi = "明天 你 有 空 吗？",
        targetPinyin = "Míngtiān nǐ yǒu kòng ma?",
        wordChips = listOf("有:yǒu", "明天:Míngtiān", "吗？:ma?", "你:nǐ", "空:kòng"),
        correctAnswer = "明天,你,有,空,吗？",
        audioToSpeak = "明天你有空吗？"
    )
)

val bab101Stage2Part2Exercises = listOf(
    Exercise(
        id = "u101_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来得及",
        targetPinyin = "láidejí",
        targetTranslation = "Masih sempat",
        correctAnswer = "Masih sempat",
        audioToSpeak = "来得及",
        pictureOptions = listOf(
            PictureOption("u101_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u101_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u101_s2_p2_opt1_1", "Masih sempat", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u101_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u101_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空",
        targetPinyin = "kòng",
        targetTranslation = "Waktu luang / kosong",
        correctAnswer = "Waktu luang / kosong",
        audioToSpeak = "空",
        pictureOptions = listOf(
            PictureOption("u101_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u101_s2_p2_opt2_1", "Waktu luang / kosong", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u101_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u101_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迟",
        targetPinyin = "chí",
        targetTranslation = "Terlambat / tertunda",
        correctAnswer = "Terlambat / tertunda",
        audioToSpeak = "迟",
        pictureOptions = listOf(
            PictureOption("u101_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u101_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u101_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u101_s2_p2_q3_pc1_opt4", "Terlambat / tertunda", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u101_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s2_p2_m3_1", "迟", "chí", "Terlambat / tertunda"),
            MatchPairItem("u101_s2_p2_m3_2", "来得及", "láidejí", "Masih sempat"),
            MatchPairItem("u101_s2_p2_m3_3", "空", "kòng", "Waktu luang / kosong")
        )
    ),

    Exercise(
        id = "u101_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masih sempat",
        sentenceWithBlank = "来得及 (________)",
        targetHanzi = "来得及",
        targetPinyin = "láidejí",
        correctAnswer = "laideji",
        keyboardKeys = listOf("l", "a", "i", "d", "e", "j", "o", "u", "n", "g", "h", "s"),
        audioToSpeak = "来得及"
    ),

    Exercise(
        id = "u101_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Waktu luang / kosong",
        sentenceWithBlank = "空 (________)",
        targetHanzi = "空",
        targetPinyin = "kòng",
        correctAnswer = "kong",
        keyboardKeys = listOf("k", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "空"
    ),

    Exercise(
        id = "u101_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对不起， 我 来 迟 了。",
        targetPinyin = "Duìbuqǐ, wǒ lái chí le.",
        targetTranslation = "Maaf, aku datang terlambat.",
        correctAnswer = "Maaf, aku datang terlambat.",
        audioToSpeak = "对不起，我来迟了。",
        options = listOf(
            "Maaf, aku datang terlambat.",
            "Kalau ada waktu luang, mainlah ke rumahku.",
            "Tolong tunggu aku tiga puluh detik.",
            "Malam sudah larut, cepat tidur."
        )
    ),

    Exercise(
        id = "u101_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 空的 时候 来 我家 玩。",
        targetPinyin = "Yǒu kòngde shíhou lái wǒjiā wán.",
        targetTranslation = "Kalau ada waktu luang, mainlah ke rumahku.",
        correctAnswer = "Kalau ada waktu luang, mainlah ke rumahku.",
        illustrationRes = 0,
        audioToSpeak = "有空的时候来我家玩。",
        options = listOf(
            "Kalau ada waktu luang, mainlah ke rumahku.",
            "Untuk sementara aku tinggal di rumah teman.",
            "Semalam hujan turun semalaman penuh.",
            "Aku akan mengingatmu selamanya."
        )
    ),

    Exercise(
        id = "u101_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf, aku datang terlambat.",
        targetHanzi = "对不起， 我 来 迟 了。",
        targetPinyin = "Duìbuqǐ, wǒ lái chí le.",
        wordChips = listOf("来:lái", "迟:chí", "对不起，:Duìbuqǐ,", "我:wǒ", "了。:le."),
        correctAnswer = "对不起，,我,来,迟,了。",
        illustrationRes = 0,
        audioToSpeak = "对不起，我来迟了。"
    ),

    Exercise(
        id = "u101_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau ada waktu luang, mainlah ke rumahku.",
        targetHanzi = "有 空的 时候 来 我家 玩。",
        targetPinyin = "Yǒu kòngde shíhou lái wǒjiā wán.",
        wordChips = listOf("来:lái", "有:Yǒu", "玩。:wán.", "我家:wǒjiā", "时候:shíhou", "空的:kòngde"),
        correctAnswer = "有,空的,时候,来,我家,玩。",
        audioToSpeak = "有空的时候来我家玩。"
    )
)
