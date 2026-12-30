package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab144Stage6Part1Exercises = listOf(
    Exercise(
        id = "u144_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地面非常干净。",
        targetPinyin = "Dìmiàn fēicháng gānjìng.",
        targetTranslation = "Lantai sangat bersih.",
        dialogueSpeakerText = "地铁在地下运行。",
        dialogueSpeakerPinyin = "Dìtiě zài dìxià yùnxíng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("干净。:gānjìng.", "地面:Dìmiàn", "非常:fēicháng"),
        correctAnswer = "地面,非常,干净。",
        audioToSpeak = "地面非常干净。"
    ),
    Exercise(
        id = "u144_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地铁在地下运行。",
        targetPinyin = "Dìtiě zài dìxià yùnxíng.",
        targetTranslation = "Kereta bawah tanah berjalan di bawah tanah.",
        dialogueSpeakerText = "地面非常干净。",
        dialogueSpeakerPinyin = "Dìmiàn fēicháng gānjìng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("运行。:yùnxíng.", "地下:dìxià", "在:zài", "地铁:Dìtiě"),
        correctAnswer = "地铁,在,地下,运行。",
        audioToSpeak = "地铁在地下运行。"
    ),
    Exercise(
        id = "u144_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地面非常干净。",
        targetPinyin = "Dìmiàn fēicháng gānjìng.",
        targetTranslation = "Lantai sangat bersih.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地面:Dìmiàn", "干净。:gānjìng.", "非常:fēicháng", "运行。:yùnxíng."),
        correctAnswer = "地面,干净。",
        audioToSpeak = "地面非常干净。"
    ),
    Exercise(
        id = "u144_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地铁在地下运行。",
        targetPinyin = "Dìtiě zài dìxià yùnxíng.",
        targetTranslation = "Kereta bawah tanah berjalan di bawah tanah.",
        sentenceWithBlank = "____ 在 地下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地铁:Dìtiě", "运行。:yùnxíng.", "地下:dìxià", "在:zài"),
        correctAnswer = "地铁,运行。",
        audioToSpeak = "地铁在地下运行。"
    ),
    Exercise(
        id = "u144_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地面",
        targetPinyin = "dìmiàn",
        targetTranslation = "permukaan tanah, lantai",
        correctAnswer = "permukaan tanah, lantai",
        audioToSpeak = "地面",
        pictureOptions = listOf(
            PictureOption("u144_s6_p1_opt1_1", "permukaan tanah, lantai", "", R.drawable.art_body_face, true),
            PictureOption("u144_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u144_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u144_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u144_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地下",
        targetPinyin = "dìxià",
        targetTranslation = "bawah tanah",
        correctAnswer = "bawah tanah",
        audioToSpeak = "地下",
        pictureOptions = listOf(
            PictureOption("u144_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u144_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u144_s6_p1_opt2_1", "bawah tanah", "", R.drawable.art_pos_down, true),
            PictureOption("u144_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u144_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地区",
        targetPinyin = "dìqū",
        targetTranslation = "wilayah, daerah",
        correctAnswer = "wilayah, daerah",
        audioToSpeak = "地区",
        pictureOptions = listOf(
            PictureOption("u144_s6_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u144_s6_p1_q3_pc1_opt1", "wilayah, daerah", "", R.drawable.art_tour_travel, true),
            PictureOption("u144_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s6_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u144_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s6_p1_m3_1", "地面", "dìmiàn", "permukaan tanah, lantai"),
            MatchPairItem("u144_s6_p1_m3_2", "地下", "dìxià", "bawah tanah"),
            MatchPairItem("u144_s6_p1_m3_3", "地区", "dìqū", "wilayah, daerah")
        )
    ),

    Exercise(
        id = "u144_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan tanah, lantai",
        sentenceWithBlank = "地面 (________)",
        targetHanzi = "地面",
        targetPinyin = "dìmiàn",
        correctAnswer = "dimian",
        keyboardKeys = listOf("d", "i", "m", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "地面"
    ),

    Exercise(
        id = "u144_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bawah tanah",
        sentenceWithBlank = "地下 (________)",
        targetHanzi = "地下",
        targetPinyin = "dìxià",
        correctAnswer = "dixia",
        keyboardKeys = listOf("d", "i", "x", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "地下"
    ),

    Exercise(
        id = "u144_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地面 非常 干净。",
        targetPinyin = "Dìmiàn fēicháng gānjìng.",
        targetTranslation = "Lantai sangat bersih.",
        correctAnswer = "Lantai sangat bersih.",
        audioToSpeak = "地面非常干净。",
        options = listOf(
            "Lantai sangat bersih.",
            "Dunia penuh dengan hal-hal baru.",
            "Anak-anak suka bermain balon warna-warni.",
            "Kita membutuhkan materi dan juga kebahagiaan."
        )
    ),

    Exercise(
        id = "u144_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "地铁 在 地下 运行。",
        targetPinyin = "Dìtiě zài dìxià yùnxíng.",
        targetTranslation = "Kereta bawah tanah berjalan di bawah tanah.",
        correctAnswer = "Kereta bawah tanah berjalan di bawah tanah.",
        illustrationRes = 0,
        audioToSpeak = "地铁在地下运行。",
        options = listOf(
            "Kereta bawah tanah berjalan di bawah tanah.",
            "Lantai sangat bersih.",
            "Cuaca di wilayah ini sangat hangat.",
            "Setelah hujan di permukaan tanah ada banyak air."
        )
    ),

    Exercise(
        id = "u144_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lantai sangat bersih.",
        targetHanzi = "地面 非常 干净。",
        targetPinyin = "Dìmiàn fēicháng gānjìng.",
        wordChips = listOf("干净。:gānjìng.", "地面:Dìmiàn", "非常:fēicháng"),
        correctAnswer = "地面,非常,干净。",
        illustrationRes = 0,
        audioToSpeak = "地面非常干净。"
    ),

    Exercise(
        id = "u144_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta bawah tanah berjalan di bawah tanah.",
        targetHanzi = "地铁 在 地下 运行。",
        targetPinyin = "Dìtiě zài dìxià yùnxíng.",
        wordChips = listOf("运行。:yùnxíng.", "地下:dìxià", "在:zài", "地铁:Dìtiě"),
        correctAnswer = "地铁,在,地下,运行。",
        audioToSpeak = "地铁在地下运行。"
    )
)

val bab144Stage6Part2Exercises = listOf(
    Exercise(
        id = "u144_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地下",
        targetPinyin = "dìxià",
        targetTranslation = "bawah tanah",
        correctAnswer = "bawah tanah",
        audioToSpeak = "地下",
        pictureOptions = listOf(
            PictureOption("u144_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u144_s6_p2_opt1_1", "bawah tanah", "", R.drawable.art_pos_down, true),
            PictureOption("u144_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u144_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地区",
        targetPinyin = "dìqū",
        targetTranslation = "wilayah, daerah",
        correctAnswer = "wilayah, daerah",
        audioToSpeak = "地区",
        pictureOptions = listOf(
            PictureOption("u144_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u144_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s6_p2_opt2_1", "wilayah, daerah", "", R.drawable.art_tour_travel, true),
            PictureOption("u144_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u144_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地面",
        targetPinyin = "dìmiàn",
        targetTranslation = "permukaan tanah, lantai",
        correctAnswer = "permukaan tanah, lantai",
        audioToSpeak = "地面",
        pictureOptions = listOf(
            PictureOption("u144_s6_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u144_s6_p2_q3_pc1_opt4", "permukaan tanah, lantai", "", R.drawable.art_body_face, true),
            PictureOption("u144_s6_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u144_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u144_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s6_p2_m3_1", "地面", "dìmiàn", "permukaan tanah, lantai"),
            MatchPairItem("u144_s6_p2_m3_2", "地下", "dìxià", "bawah tanah"),
            MatchPairItem("u144_s6_p2_m3_3", "地区", "dìqū", "wilayah, daerah")
        )
    ),

    Exercise(
        id = "u144_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bawah tanah",
        sentenceWithBlank = "地下 (________)",
        targetHanzi = "地下",
        targetPinyin = "dìxià",
        correctAnswer = "dixia",
        keyboardKeys = listOf("d", "i", "x", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "地下"
    ),

    Exercise(
        id = "u144_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wilayah, daerah",
        sentenceWithBlank = "地区 (________)",
        targetHanzi = "地区",
        targetPinyin = "dìqū",
        correctAnswer = "diqu",
        keyboardKeys = listOf("d", "i", "q", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "地区"
    ),

    Exercise(
        id = "u144_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 地区 的 天气 很 温暖。",
        targetPinyin = "Zhège dìqū de tiānqì hěn wēnnuǎn.",
        targetTranslation = "Cuaca di wilayah ini sangat hangat.",
        correctAnswer = "Cuaca di wilayah ini sangat hangat.",
        audioToSpeak = "这个地区的天气很温暖。",
        options = listOf(
            "Cuaca di wilayah ini sangat hangat.",
            "Anak-anak suka bermain balon warna-warni.",
            "Kita membutuhkan materi dan juga kebahagiaan.",
            "Di langit ada sebutir bintang."
        )
    ),

    Exercise(
        id = "u144_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "雨 后 地面 有 很多 水。",
        targetPinyin = "Yǔ hòu dìmiàn yǒu hěnduō shuǐ.",
        targetTranslation = "Setelah hujan di permukaan tanah ada banyak air.",
        correctAnswer = "Setelah hujan di permukaan tanah ada banyak air.",
        illustrationRes = 0,
        audioToSpeak = "雨后地面有很多水。",
        options = listOf(
            "Setelah hujan di permukaan tanah ada banyak air.",
            "Kereta bawah tanah berjalan di bawah tanah.",
            "Cuaca di wilayah ini sangat hangat.",
            "Saya adalah orang lokal."
        )
    ),

    Exercise(
        id = "u144_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca di wilayah ini sangat hangat.",
        targetHanzi = "这个 地区 的 天气 很 温暖。",
        targetPinyin = "Zhège dìqū de tiānqì hěn wēnnuǎn.",
        wordChips = listOf("这个:Zhège", "很:hěn", "地区:dìqū", "的:de", "温暖。:wēnnuǎn.", "天气:tiānqì"),
        correctAnswer = "这个,地区,的,天气,很,温暖。",
        illustrationRes = 0,
        audioToSpeak = "这个地区的天气很温暖。"
    ),

    Exercise(
        id = "u144_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah hujan di permukaan tanah ada banyak air.",
        targetHanzi = "雨 后 地面 有 很多 水。",
        targetPinyin = "Yǔ hòu dìmiàn yǒu hěnduō shuǐ.",
        wordChips = listOf("很多:hěnduō", "后:hòu", "有:yǒu", "地面:dìmiàn", "雨:Yǔ", "水。:shuǐ."),
        correctAnswer = "雨,后,地面,有,很多,水。",
        audioToSpeak = "雨后地面有很多水。"
    )
)
