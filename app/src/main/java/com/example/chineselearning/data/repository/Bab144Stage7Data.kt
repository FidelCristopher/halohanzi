package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab144Stage7Part1Exercises = listOf(
    Exercise(
        id = "u144_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我是本地人。",
        targetPinyin = "Wǒ shì běndì rén.",
        targetTranslation = "Saya adalah orang lokal.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "本地:běndì", "人。:rén.", "我:Wǒ"),
        correctAnswer = "我,是,本地,人。",
        audioToSpeak = "我是本地人。"
    ),
    Exercise(
        id = "u144_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "当地菜很好吃。",
        targetPinyin = "Dāngdì cài hěn hǎochī.",
        targetTranslation = "Masakan setempat sangat enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("菜:cài", "好吃。:hǎochī.", "当地:Dāngdì", "很:hěn"),
        correctAnswer = "当地,菜,很,好吃。",
        audioToSpeak = "当地菜很好吃。"
    ),
    Exercise(
        id = "u144_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我是本地人。",
        targetPinyin = "Wǒ shì běndì rén.",
        targetTranslation = "Saya adalah orang lokal.",
        sentenceWithBlank = "____ 是 本地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "人。:rén.", "是:shì", "本地:běndì"),
        correctAnswer = "我,人。",
        audioToSpeak = "我是本地人。"
    ),
    Exercise(
        id = "u144_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "当地菜很好吃。",
        targetPinyin = "Dāngdì cài hěn hǎochī.",
        targetTranslation = "Masakan setempat sangat enak.",
        sentenceWithBlank = "____ 菜 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("当地:Dāngdì", "好吃。:hǎochī.", "菜:cài", "很:hěn"),
        correctAnswer = "当地,好吃。",
        audioToSpeak = "当地菜很好吃。"
    ),
    Exercise(
        id = "u144_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本地",
        targetPinyin = "běndì",
        targetTranslation = "lokal, daerah sendiri",
        correctAnswer = "lokal, daerah sendiri",
        audioToSpeak = "本地",
        pictureOptions = listOf(
            PictureOption("u144_s7_p1_opt1_1", "lokal, daerah sendiri", "", R.drawable.art_tour_travel, true),
            PictureOption("u144_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u144_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u144_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u144_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当地",
        targetPinyin = "dāngdì",
        targetTranslation = "setempat, daerah tersebut",
        correctAnswer = "setempat, daerah tersebut",
        audioToSpeak = "当地",
        pictureOptions = listOf(
            PictureOption("u144_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s7_p1_opt2_1", "setempat, daerah tersebut", "", R.drawable.art_tour_travel, true),
            PictureOption("u144_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u144_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u144_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s7_p1_m3_1", "本地", "běndì", "lokal, daerah sendiri"),
            MatchPairItem("u144_s7_p1_m3_2", "当地", "dāngdì", "setempat, daerah tersebut")
        )
    ),

    Exercise(
        id = "u144_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lokal, daerah sendiri",
        sentenceWithBlank = "本地 (________)",
        targetHanzi = "本地",
        targetPinyin = "běndì",
        correctAnswer = "bendi",
        keyboardKeys = listOf("b", "e", "n", "d", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "本地"
    ),

    Exercise(
        id = "u144_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setempat, daerah tersebut",
        sentenceWithBlank = "当地 (________)",
        targetHanzi = "当地",
        targetPinyin = "dāngdì",
        correctAnswer = "dangdi",
        keyboardKeys = listOf("d", "a", "n", "g", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "当地"
    ),

    Exercise(
        id = "u144_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 是 本地 人。",
        targetPinyin = "Wǒ shì běndì rén.",
        targetTranslation = "Saya adalah orang lokal.",
        correctAnswer = "Saya adalah orang lokal.",
        audioToSpeak = "我是本地人。",
        options = listOf(
            "Saya adalah orang lokal.",
            "Kita membutuhkan materi dan juga kebahagiaan.",
            "Di langit ada sebutir bintang.",
            "Platform belajar ini sangat bagus."
        )
    ),

    Exercise(
        id = "u144_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "当地 菜 很 好吃。",
        targetPinyin = "Dāngdì cài hěn hǎochī.",
        targetTranslation = "Masakan setempat sangat enak.",
        correctAnswer = "Masakan setempat sangat enak.",
        illustrationRes = 0,
        audioToSpeak = "当地菜很好吃。",
        options = listOf(
            "Masakan setempat sangat enak.",
            "Setelah hujan di permukaan tanah ada banyak air.",
            "Saya adalah orang lokal.",
            "Saat berwisata semua orang suka mencicipi masakan setempat."
        )
    ),

    Exercise(
        id = "u144_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya adalah orang lokal.",
        targetHanzi = "我 是 本地 人。",
        targetPinyin = "Wǒ shì běndì rén.",
        wordChips = listOf("是:shì", "本地:běndì", "人。:rén.", "我:Wǒ"),
        correctAnswer = "我,是,本地,人。",
        illustrationRes = 0,
        audioToSpeak = "我是本地人。"
    ),

    Exercise(
        id = "u144_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan setempat sangat enak.",
        targetHanzi = "当地 菜 很 好吃。",
        targetPinyin = "Dāngdì cài hěn hǎochī.",
        wordChips = listOf("菜:cài", "好吃。:hǎochī.", "当地:Dāngdì", "很:hěn"),
        correctAnswer = "当地,菜,很,好吃。",
        audioToSpeak = "当地菜很好吃。"
    )
)

val bab144Stage7Part2Exercises = listOf(
    Exercise(
        id = "u144_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当地",
        targetPinyin = "dāngdì",
        targetTranslation = "setempat, daerah tersebut",
        correctAnswer = "setempat, daerah tersebut",
        audioToSpeak = "当地",
        pictureOptions = listOf(
            PictureOption("u144_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u144_s7_p2_opt1_1", "setempat, daerah tersebut", "", R.drawable.art_tour_travel, true),
            PictureOption("u144_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u144_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本地",
        targetPinyin = "běndì",
        targetTranslation = "lokal, daerah sendiri",
        correctAnswer = "lokal, daerah sendiri",
        audioToSpeak = "本地",
        pictureOptions = listOf(
            PictureOption("u144_s7_p2_q2_pc1_opt4", "lokal, daerah sendiri", "", R.drawable.art_tour_travel, true),
            PictureOption("u144_s7_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u144_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u144_s7_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u144_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s7_p2_m2_1", "本地", "běndì", "lokal, daerah sendiri"),
            MatchPairItem("u144_s7_p2_m2_2", "当地", "dāngdì", "setempat, daerah tersebut")
        )
    ),

    Exercise(
        id = "u144_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setempat, daerah tersebut",
        sentenceWithBlank = "当地 (________)",
        targetHanzi = "当地",
        targetPinyin = "dāngdì",
        correctAnswer = "dangdi",
        keyboardKeys = listOf("d", "a", "n", "g", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "当地"
    ),

    Exercise(
        id = "u144_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "旅游 时 大家 爱 尝 当地菜。",
        targetPinyin = "Lǚyóu shí dàjiā ài cháng dāngdìcài.",
        targetTranslation = "Saat berwisata semua orang suka mencicipi masakan setempat.",
        correctAnswer = "Saat berwisata semua orang suka mencicipi masakan setempat.",
        audioToSpeak = "旅游时大家爱尝当地菜。",
        options = listOf(
            "Saat berwisata semua orang suka mencicipi masakan setempat.",
            "Di langit ada sebutir bintang.",
            "Platform belajar ini sangat bagus.",
            "Adik laki-laki memberi saya sebutir permen manis."
        )
    ),

    Exercise(
        id = "u144_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "本地 水果 非常 新鲜 又 便宜。",
        targetPinyin = "Běndì shuǐguǒ fēicháng xīnxiān yòu piányi.",
        targetTranslation = "Buah lokal sangat segar dan murah.",
        correctAnswer = "Buah lokal sangat segar dan murah.",
        illustrationRes = 0,
        audioToSpeak = "本地水果非常新鲜又便宜。",
        options = listOf(
            "Buah lokal sangat segar dan murah.",
            "Saya adalah orang lokal.",
            "Masakan setempat sangat enak.",
            "Saat berwisata semua orang suka mencicipi masakan setempat."
        )
    ),

    Exercise(
        id = "u144_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berwisata semua orang suka mencicipi masakan setempat.",
        targetHanzi = "旅游 时 大家 爱 尝 当地菜。",
        targetPinyin = "Lǚyóu shí dàjiā ài cháng dāngdìcài.",
        wordChips = listOf("时:shí", "旅游:Lǚyóu", "爱:ài", "大家:dàjiā", "尝:cháng", "当地菜。:dāngdìcài."),
        correctAnswer = "旅游,时,大家,爱,尝,当地菜。",
        illustrationRes = 0,
        audioToSpeak = "旅游时大家爱尝当地菜。"
    ),

    Exercise(
        id = "u144_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buah lokal sangat segar dan murah.",
        targetHanzi = "本地 水果 非常 新鲜 又 便宜。",
        targetPinyin = "Běndì shuǐguǒ fēicháng xīnxiān yòu piányi.",
        wordChips = listOf("新鲜:xīnxiān", "便宜。:piányi.", "又:yòu", "非常:fēicháng", "水果:shuǐguǒ", "本地:Běndì"),
        correctAnswer = "本地,水果,非常,新鲜,又,便宜。",
        audioToSpeak = "本地水果非常新鲜又便宜。"
    )
)
