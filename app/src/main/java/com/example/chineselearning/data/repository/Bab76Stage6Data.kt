package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab76Stage6Part1Exercises = listOf(
    Exercise(
        id = "u76_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请你接着说。",
        targetPinyin = "Qǐng nǐ jiēzhe shuō.",
        targetTranslation = "Silakan kamu lanjutkan berbicara.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("说。:shuō.", "你:nǐ", "接着:jiēzhe", "请:Qǐng"),
        correctAnswer = "请,你,接着,说。",
        audioToSpeak = "请你接着说。"
    ),
    Exercise(
        id = "u76_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他连水都不喝。",
        targetPinyin = "Tā lián shuǐ dōu bùhē.",
        targetTranslation = "Dia bahkan air pun tidak minum.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("连:lián", "他:Tā", "都:dōu", "水:shuǐ", "不喝。:bùhē."),
        correctAnswer = "他,连,水,都,不喝。",
        audioToSpeak = "他连水都不喝。"
    ),
    Exercise(
        id = "u76_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请你接着说。",
        targetPinyin = "Qǐng nǐ jiēzhe shuō.",
        targetTranslation = "Silakan kamu lanjutkan berbicara.",
        sentenceWithBlank = "____ 你 接着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "说。:shuō.", "你:nǐ", "接着:jiēzhe"),
        correctAnswer = "请,说。",
        audioToSpeak = "请你接着说。"
    ),
    Exercise(
        id = "u76_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他连水都不喝。",
        targetPinyin = "Tā lián shuǐ dōu bùhē.",
        targetTranslation = "Dia bahkan air pun tidak minum.",
        sentenceWithBlank = "____ 连 水 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "不喝。:bùhē.", "连:lián", "都:dōu"),
        correctAnswer = "他,不喝。",
        audioToSpeak = "他连水都不喝。"
    ),
    Exercise(
        id = "u76_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连",
        targetPinyin = "lián",
        targetTranslation = "Bahkan / menghubungkan",
        correctAnswer = "Bahkan / menghubungkan",
        audioToSpeak = "连",
        pictureOptions = listOf(
            PictureOption("u76_s6_p1_opt1_1", "Bahkan / menghubungkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u76_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u76_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u76_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u76_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接着",
        targetPinyin = "jiēzhe",
        targetTranslation = "Lalu / melanjutkan",
        correctAnswer = "Lalu / melanjutkan",
        audioToSpeak = "接着",
        pictureOptions = listOf(
            PictureOption("u76_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u76_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u76_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u76_s6_p1_opt2_1", "Lalu / melanjutkan", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u76_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随着",
        targetPinyin = "suízhe",
        targetTranslation = "Seiring dengan",
        correctAnswer = "Seiring dengan",
        audioToSpeak = "随着",
        pictureOptions = listOf(
            PictureOption("u76_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u76_s6_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u76_s6_p1_q3_pc1_opt2", "Seiring dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u76_s6_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u76_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s6_p1_m3_1", "连", "lián", "Bahkan / menghubungkan"),
            MatchPairItem("u76_s6_p1_m3_2", "接着", "jiēzhe", "Lalu / melanjutkan"),
            MatchPairItem("u76_s6_p1_m3_3", "随着", "suízhe", "Seiring dengan")
        )
    ),

    Exercise(
        id = "u76_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahkan / menghubungkan",
        sentenceWithBlank = "连 (________)",
        targetHanzi = "连",
        targetPinyin = "lián",
        correctAnswer = "lian",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "连"
    ),

    Exercise(
        id = "u76_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lalu / melanjutkan",
        sentenceWithBlank = "接着 (________)",
        targetHanzi = "接着",
        targetPinyin = "jiēzhe",
        correctAnswer = "jiezhe",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "接着"
    ),

    Exercise(
        id = "u76_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 你 接着 说。",
        targetPinyin = "Qǐng nǐ jiēzhe shuō.",
        targetTranslation = "Silakan kamu lanjutkan berbicara.",
        correctAnswer = "Silakan kamu lanjutkan berbicara.",
        audioToSpeak = "请你接着说。",
        options = listOf(
            "Silakan kamu lanjutkan berbicara.",
            "Saya sedang menonton video.",
            "Guru memberi kami banyak bahan belajar.",
            "Sinyal ponsel di tempat ini kurang bagus."
        )
    ),

    Exercise(
        id = "u76_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 连 水 都 不喝。",
        targetPinyin = "Tā lián shuǐ dōu bùhē.",
        targetTranslation = "Dia bahkan air pun tidak minum.",
        correctAnswer = "Dia bahkan air pun tidak minum.",
        illustrationRes = 0,
        audioToSpeak = "他连水都不喝。",
        options = listOf(
            "Dia bahkan air pun tidak minum.",
            "Silakan kamu lanjutkan berbicara.",
            "Seiring waktu berlalu, cuaca menjadi dingin.",
            "Setelah selesai makan, kami lanjut berjalan-jalan."
        )
    ),

    Exercise(
        id = "u76_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan kamu lanjutkan berbicara.",
        targetHanzi = "请 你 接着 说。",
        targetPinyin = "Qǐng nǐ jiēzhe shuō.",
        wordChips = listOf("说。:shuō.", "你:nǐ", "接着:jiēzhe", "请:Qǐng"),
        correctAnswer = "请,你,接着,说。",
        illustrationRes = 0,
        audioToSpeak = "请你接着说。"
    ),

    Exercise(
        id = "u76_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bahkan air pun tidak minum.",
        targetHanzi = "他 连 水 都 不喝。",
        targetPinyin = "Tā lián shuǐ dōu bùhē.",
        wordChips = listOf("连:lián", "他:Tā", "都:dōu", "水:shuǐ", "不喝。:bùhē."),
        correctAnswer = "他,连,水,都,不喝。",
        audioToSpeak = "他连水都不喝。"
    )
)

val bab76Stage6Part2Exercises = listOf(
    Exercise(
        id = "u76_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接着",
        targetPinyin = "jiēzhe",
        targetTranslation = "Lalu / melanjutkan",
        correctAnswer = "Lalu / melanjutkan",
        audioToSpeak = "接着",
        pictureOptions = listOf(
            PictureOption("u76_s6_p2_opt1_1", "Lalu / melanjutkan", "", R.drawable.art_trans_go, true),
            PictureOption("u76_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u76_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u76_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u76_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随着",
        targetPinyin = "suízhe",
        targetTranslation = "Seiring dengan",
        correctAnswer = "Seiring dengan",
        audioToSpeak = "随着",
        pictureOptions = listOf(
            PictureOption("u76_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u76_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u76_s6_p2_opt2_1", "Seiring dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u76_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u76_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连",
        targetPinyin = "lián",
        targetTranslation = "Bahkan / menghubungkan",
        correctAnswer = "Bahkan / menghubungkan",
        audioToSpeak = "连",
        pictureOptions = listOf(
            PictureOption("u76_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u76_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u76_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u76_s6_p2_q3_pc1_opt4", "Bahkan / menghubungkan", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u76_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s6_p2_m3_1", "连", "lián", "Bahkan / menghubungkan"),
            MatchPairItem("u76_s6_p2_m3_2", "接着", "jiēzhe", "Lalu / melanjutkan"),
            MatchPairItem("u76_s6_p2_m3_3", "随着", "suízhe", "Seiring dengan")
        )
    ),

    Exercise(
        id = "u76_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lalu / melanjutkan",
        sentenceWithBlank = "接着 (________)",
        targetHanzi = "接着",
        targetPinyin = "jiēzhe",
        correctAnswer = "jiezhe",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "接着"
    ),

    Exercise(
        id = "u76_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seiring dengan",
        sentenceWithBlank = "随着 (________)",
        targetHanzi = "随着",
        targetPinyin = "suízhe",
        correctAnswer = "suizhe",
        keyboardKeys = listOf("s", "u", "i", "z", "h", "e", "a", "o", "n", "g", "t", "l"),
        audioToSpeak = "随着"
    ),

    Exercise(
        id = "u76_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着 时间 过去， 天气 变 冷了。",
        targetPinyin = "Suízhe shíjiān guòqù, tiānqì biàn lěngle.",
        targetTranslation = "Seiring waktu berlalu, cuaca menjadi dingin.",
        correctAnswer = "Seiring waktu berlalu, cuaca menjadi dingin.",
        audioToSpeak = "随着时间过去，天气变冷了。",
        options = listOf(
            "Seiring waktu berlalu, cuaca menjadi dingin.",
            "Guru memberi kami banyak bahan belajar.",
            "Sinyal ponsel di tempat ini kurang bagus.",
            "Saya lupa kata sandi."
        )
    ),

    Exercise(
        id = "u76_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 吃完 饭 接着 去 散步。",
        targetPinyin = "Wǒmen chīwán fàn jiēzhe qù sànbù.",
        targetTranslation = "Setelah selesai makan, kami lanjut berjalan-jalan.",
        correctAnswer = "Setelah selesai makan, kami lanjut berjalan-jalan.",
        illustrationRes = 0,
        audioToSpeak = "我们吃完饭接着去散步。",
        options = listOf(
            "Setelah selesai makan, kami lanjut berjalan-jalan.",
            "Dia bahkan air pun tidak minum.",
            "Seiring waktu berlalu, cuaca menjadi dingin.",
            "Guru mulai memanggil absen."
        )
    ),

    Exercise(
        id = "u76_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seiring waktu berlalu, cuaca menjadi dingin.",
        targetHanzi = "随着 时间 过去， 天气 变 冷了。",
        targetPinyin = "Suízhe shíjiān guòqù, tiānqì biàn lěngle.",
        wordChips = listOf("随着:Suízhe", "时间:shíjiān", "天气:tiānqì", "冷了。:lěngle.", "变:biàn", "过去，:guòqù,"),
        correctAnswer = "随着,时间,过去，,天气,变,冷了。",
        illustrationRes = 0,
        audioToSpeak = "随着时间过去，天气变冷了。"
    ),

    Exercise(
        id = "u76_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah selesai makan, kami lanjut berjalan-jalan.",
        targetHanzi = "我们 吃完 饭 接着 去 散步。",
        targetPinyin = "Wǒmen chīwán fàn jiēzhe qù sànbù.",
        wordChips = listOf("去:qù", "散步。:sànbù.", "吃完:chīwán", "饭:fàn", "接着:jiēzhe", "我们:Wǒmen"),
        correctAnswer = "我们,吃完,饭,接着,去,散步。",
        audioToSpeak = "我们吃完饭接着去散步。"
    )
)
