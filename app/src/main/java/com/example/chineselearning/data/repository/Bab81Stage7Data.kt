package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage7Part1Exercises = listOf(
    Exercise(
        id = "u81_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去取行李。",
        targetPinyin = "Wǒ qù qǔ xíngli.",
        targetTranslation = "Saya pergi mengambil bagasi.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("取:qǔ", "我:Wǒ", "行李。:xíngli.", "去:qù"),
        correctAnswer = "我,去,取,行李。",
        audioToSpeak = "我去取行李。"
    ),
    Exercise(
        id = "u81_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "树叶落了一地。",
        targetPinyin = "Shùyè luò le yídì.",
        targetTranslation = "Daun-daun berguguran memenuhi tanah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("落:luò", "一地。:yídì.", "树叶:Shùyè", "了:le"),
        correctAnswer = "树叶,落,了,一地。",
        audioToSpeak = "树叶落了一地。"
    ),
    Exercise(
        id = "u81_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去取行李。",
        targetPinyin = "Wǒ qù qǔ xíngli.",
        targetTranslation = "Saya pergi mengambil bagasi.",
        sentenceWithBlank = "____ 去 取 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "行李。:xíngli.", "取:qǔ", "去:qù"),
        correctAnswer = "我,行李。",
        audioToSpeak = "我去取行李。"
    ),
    Exercise(
        id = "u81_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "树叶落了一地。",
        targetPinyin = "Shùyè luò le yídì.",
        targetTranslation = "Daun-daun berguguran memenuhi tanah.",
        sentenceWithBlank = "____ 落 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("树叶:Shùyè", "一地。:yídì.", "落:luò", "了:le"),
        correctAnswer = "树叶,一地。",
        audioToSpeak = "树叶落了一地。"
    ),
    Exercise(
        id = "u81_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取",
        targetPinyin = "qǔ",
        targetTranslation = "Mengambil",
        correctAnswer = "Mengambil",
        audioToSpeak = "取",
        pictureOptions = listOf(
            PictureOption("u81_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u81_s7_p1_opt1_1", "Mengambil", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u81_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u81_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u81_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "落",
        targetPinyin = "luò",
        targetTranslation = "Jatuh / tertinggal",
        correctAnswer = "Jatuh / tertinggal",
        audioToSpeak = "落",
        pictureOptions = listOf(
            PictureOption("u81_s7_p1_opt2_1", "Jatuh / tertinggal", "", R.drawable.art_tour_hotel, true),
            PictureOption("u81_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u81_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u81_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u81_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s7_p1_m3_1", "取", "qǔ", "Mengambil"),
            MatchPairItem("u81_s7_p1_m3_2", "落", "luò", "Jatuh / tertinggal")
        )
    ),

    Exercise(
        id = "u81_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengambil",
        sentenceWithBlank = "取 (________)",
        targetHanzi = "取",
        targetPinyin = "qǔ",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "取"
    ),

    Exercise(
        id = "u81_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jatuh / tertinggal",
        sentenceWithBlank = "落 (________)",
        targetHanzi = "落",
        targetPinyin = "luò",
        correctAnswer = "luo",
        keyboardKeys = listOf("l", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "落"
    ),

    Exercise(
        id = "u81_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 取 行李。",
        targetPinyin = "Wǒ qù qǔ xíngli.",
        targetTranslation = "Saya pergi mengambil bagasi.",
        correctAnswer = "Saya pergi mengambil bagasi.",
        audioToSpeak = "我去取行李。",
        options = listOf(
            "Saya pergi mengambil bagasi.",
            "Penerbangan kita akan mendarat sepuluh menit lagi.",
            "Rapat ditunda satu jam.",
            "Penerbangan hari ini dibatalkan."
        )
    ),

    Exercise(
        id = "u81_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "树叶 落 了 一地。",
        targetPinyin = "Shùyè luò le yídì.",
        targetTranslation = "Daun-daun berguguran memenuhi tanah.",
        correctAnswer = "Daun-daun berguguran memenuhi tanah.",
        illustrationRes = 0,
        audioToSpeak = "树叶落了一地。",
        options = listOf(
            "Daun-daun berguguran memenuhi tanah.",
            "Kedatangan musim semi membuat semua orang sangat senang.",
            "Saya pergi mengambil bagasi.",
            "Ponsel saya tertinggal di dalam mobil."
        )
    ),

    Exercise(
        id = "u81_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi mengambil bagasi.",
        targetHanzi = "我 去 取 行李。",
        targetPinyin = "Wǒ qù qǔ xíngli.",
        wordChips = listOf("取:qǔ", "我:Wǒ", "行李。:xíngli.", "去:qù"),
        correctAnswer = "我,去,取,行李。",
        illustrationRes = 0,
        audioToSpeak = "我去取行李。"
    ),

    Exercise(
        id = "u81_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daun-daun berguguran memenuhi tanah.",
        targetHanzi = "树叶 落 了 一地。",
        targetPinyin = "Shùyè luò le yídì.",
        wordChips = listOf("落:luò", "一地。:yídì.", "树叶:Shùyè", "了:le"),
        correctAnswer = "树叶,落,了,一地。",
        audioToSpeak = "树叶落了一地。"
    )
)

val bab81Stage7Part2Exercises = listOf(
    Exercise(
        id = "u81_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "落",
        targetPinyin = "luò",
        targetTranslation = "Jatuh / tertinggal",
        correctAnswer = "Jatuh / tertinggal",
        audioToSpeak = "落",
        pictureOptions = listOf(
            PictureOption("u81_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u81_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u81_s7_p2_opt1_1", "Jatuh / tertinggal", "", R.drawable.art_tour_hotel, true),
            PictureOption("u81_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u81_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取",
        targetPinyin = "qǔ",
        targetTranslation = "Mengambil",
        correctAnswer = "Mengambil",
        audioToSpeak = "取",
        pictureOptions = listOf(
            PictureOption("u81_s7_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u81_s7_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u81_s7_p2_q2_pc1_opt3", "Mengambil", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u81_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u81_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s7_p2_m2_1", "取", "qǔ", "Mengambil"),
            MatchPairItem("u81_s7_p2_m2_2", "落", "luò", "Jatuh / tertinggal")
        )
    ),

    Exercise(
        id = "u81_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jatuh / tertinggal",
        sentenceWithBlank = "落 (________)",
        targetHanzi = "落",
        targetPinyin = "luò",
        correctAnswer = "luo",
        keyboardKeys = listOf("l", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "落"
    ),

    Exercise(
        id = "u81_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 手机 落在 车上 了。",
        targetPinyin = "Wǒ bǎ shǒujī luòzài chēshàng le.",
        targetTranslation = "Ponsel saya tertinggal di dalam mobil.",
        correctAnswer = "Ponsel saya tertinggal di dalam mobil.",
        audioToSpeak = "我把手机落在车上了。",
        options = listOf(
            "Ponsel saya tertinggal di dalam mobil.",
            "Rapat ditunda satu jam.",
            "Penerbangan hari ini dibatalkan.",
            "Terima kasih kamu segera memberi tahu saya."
        )
    ),

    Exercise(
        id = "u81_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 到 前台 取 你的 房卡。",
        targetPinyin = "Qǐng dào qiántái qǔ nǐde fángkǎ.",
        targetTranslation = "Silakan ke resepsionis untuk mengambil kartu kamarmu.",
        correctAnswer = "Silakan ke resepsionis untuk mengambil kartu kamarmu.",
        illustrationRes = 0,
        audioToSpeak = "请到前台取你的房卡。",
        options = listOf(
            "Silakan ke resepsionis untuk mengambil kartu kamarmu.",
            "Saya pergi mengambil bagasi.",
            "Daun-daun berguguran memenuhi tanah.",
            "Ponsel saya tertinggal di dalam mobil."
        )
    ),

    Exercise(
        id = "u81_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel saya tertinggal di dalam mobil.",
        targetHanzi = "我 把 手机 落在 车上 了。",
        targetPinyin = "Wǒ bǎ shǒujī luòzài chēshàng le.",
        wordChips = listOf("手机:shǒujī", "落在:luòzài", "把:bǎ", "车上:chēshàng", "我:Wǒ", "了。:le."),
        correctAnswer = "我,把,手机,落在,车上,了。",
        illustrationRes = 0,
        audioToSpeak = "我把手机落在车上了。"
    ),

    Exercise(
        id = "u81_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan ke resepsionis untuk mengambil kartu kamarmu.",
        targetHanzi = "请 到 前台 取 你的 房卡。",
        targetPinyin = "Qǐng dào qiántái qǔ nǐde fángkǎ.",
        wordChips = listOf("请:Qǐng", "房卡。:fángkǎ.", "到:dào", "取:qǔ", "前台:qiántái", "你的:nǐde"),
        correctAnswer = "请,到,前台,取,你的,房卡。",
        audioToSpeak = "请到前台取你的房卡。"
    )
)
