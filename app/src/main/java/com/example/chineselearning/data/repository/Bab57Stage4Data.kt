package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage4Part1Exercises = listOf(
    Exercise(
        id = "u57_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起干杯！",
        targetPinyin = "Wǒmen yìqǐ gānbēi!",
        targetTranslation = "Mari kita bersulang bersama!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("干杯！:gānbēi!", "我们:Wǒmen", "一起:yìqǐ"),
        correctAnswer = "我们,一起,干杯！",
        audioToSpeak = "我们一起干杯！"
    ),
    Exercise(
        id = "u57_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请明天联系我。",
        targetPinyin = "Qǐng míngtiān liánxì wǒ.",
        targetTranslation = "Tolong hubungi saya besok.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("联系:liánxì", "我。:wǒ.", "明天:míngtiān", "请:Qǐng"),
        correctAnswer = "请,明天,联系,我。",
        audioToSpeak = "请明天联系我。"
    ),
    Exercise(
        id = "u57_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起干杯！",
        targetPinyin = "Wǒmen yìqǐ gānbēi!",
        targetTranslation = "Mari kita bersulang bersama!",
        sentenceWithBlank = "____ 一起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "干杯！:gānbēi!", "一起:yìqǐ", "联系:liánxì"),
        correctAnswer = "我们,干杯！",
        audioToSpeak = "我们一起干杯！"
    ),
    Exercise(
        id = "u57_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请明天联系我。",
        targetPinyin = "Qǐng míngtiān liánxì wǒ.",
        targetTranslation = "Tolong hubungi saya besok.",
        sentenceWithBlank = "____ 明天 联系 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "我。:wǒ.", "联系:liánxì", "明天:míngtiān"),
        correctAnswer = "请,我。",
        audioToSpeak = "请明天联系我。"
    ),
    Exercise(
        id = "u57_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邀请",
        targetPinyin = "yāoqǐng",
        targetTranslation = "Mengundang",
        correctAnswer = "Mengundang",
        audioToSpeak = "邀请",
        pictureOptions = listOf(
            PictureOption("u57_s4_p1_opt1_1", "Mengundang", "", R.drawable.art_edu_classroom, true),
            PictureOption("u57_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u57_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u57_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u57_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干杯",
        targetPinyin = "gānbēi",
        targetTranslation = "Bersulang",
        correctAnswer = "Bersulang",
        audioToSpeak = "干杯",
        pictureOptions = listOf(
            PictureOption("u57_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u57_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u57_s4_p1_opt2_1", "Bersulang", "", R.drawable.art_weather_hot, true),
            PictureOption("u57_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u57_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联系",
        targetPinyin = "liánxì",
        targetTranslation = "Menghubungi",
        correctAnswer = "Menghubungi",
        audioToSpeak = "联系",
        pictureOptions = listOf(
            PictureOption("u57_s4_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u57_s4_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u57_s4_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u57_s4_p1_q3_pc1_opt3", "Menghubungi", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u57_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s4_p1_m3_1", "邀请", "yāoqǐng", "Mengundang"),
            MatchPairItem("u57_s4_p1_m3_2", "干杯", "gānbēi", "Bersulang"),
            MatchPairItem("u57_s4_p1_m3_3", "联系", "liánxì", "Menghubungi")
        )
    ),

    Exercise(
        id = "u57_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengundang",
        sentenceWithBlank = "邀请 (________)",
        targetHanzi = "邀请",
        targetPinyin = "yāoqǐng",
        correctAnswer = "yaoqing",
        keyboardKeys = listOf("y", "a", "o", "q", "i", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "邀请"
    ),

    Exercise(
        id = "u57_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersulang",
        sentenceWithBlank = "干杯 (________)",
        targetHanzi = "干杯",
        targetPinyin = "gānbēi",
        correctAnswer = "ganbei",
        keyboardKeys = listOf("g", "a", "n", "b", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "干杯"
    ),

    Exercise(
        id = "u57_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 干杯！",
        targetPinyin = "Wǒmen yìqǐ gānbēi!",
        targetTranslation = "Mari kita bersulang bersama!",
        correctAnswer = "Mari kita bersulang bersama!",
        audioToSpeak = "我们一起干杯！",
        options = listOf(
            "Mari kita bersulang bersama!",
            "Semua orang berkumpul bersama.",
            "Akhir pekan ini kami ada acara reuni teman sekolah.",
            "Teman lama sering makan bersama."
        )
    ),

    Exercise(
        id = "u57_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 明天 联系 我。",
        targetPinyin = "Qǐng míngtiān liánxì wǒ.",
        targetTranslation = "Tolong hubungi saya besok.",
        correctAnswer = "Tolong hubungi saya besok.",
        illustrationRes = 0,
        audioToSpeak = "请明天联系我。",
        options = listOf(
            "Tolong hubungi saya besok.",
            "Saya sering menggunakan ponsel untuk menghubungi teman.",
            "Saya sangat mengenal tempat ini.",
            "Kesannya sangat baik."
        )
    ),

    Exercise(
        id = "u57_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita bersulang bersama!",
        targetHanzi = "我们 一起 干杯！",
        targetPinyin = "Wǒmen yìqǐ gānbēi!",
        wordChips = listOf("干杯！:gānbēi!", "我们:Wǒmen", "一起:yìqǐ"),
        correctAnswer = "我们,一起,干杯！",
        illustrationRes = 0,
        audioToSpeak = "我们一起干杯！"
    ),

    Exercise(
        id = "u57_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong hubungi saya besok.",
        targetHanzi = "请 明天 联系 我。",
        targetPinyin = "Qǐng míngtiān liánxì wǒ.",
        wordChips = listOf("联系:liánxì", "我。:wǒ.", "明天:míngtiān", "请:Qǐng"),
        correctAnswer = "请,明天,联系,我。",
        audioToSpeak = "请明天联系我。"
    )
)

val bab57Stage4Part2Exercises = listOf(
    Exercise(
        id = "u57_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干杯",
        targetPinyin = "gānbēi",
        targetTranslation = "Bersulang",
        correctAnswer = "Bersulang",
        audioToSpeak = "干杯",
        pictureOptions = listOf(
            PictureOption("u57_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u57_s4_p2_opt1_1", "Bersulang", "", R.drawable.art_weather_hot, true),
            PictureOption("u57_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u57_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u57_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联系",
        targetPinyin = "liánxì",
        targetTranslation = "Menghubungi",
        correctAnswer = "Menghubungi",
        audioToSpeak = "联系",
        pictureOptions = listOf(
            PictureOption("u57_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u57_s4_p2_opt2_1", "Menghubungi", "", R.drawable.art_edu_school, true),
            PictureOption("u57_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u57_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u57_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邀请",
        targetPinyin = "yāoqǐng",
        targetTranslation = "Mengundang",
        correctAnswer = "Mengundang",
        audioToSpeak = "邀请",
        pictureOptions = listOf(
            PictureOption("u57_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u57_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u57_s4_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u57_s4_p2_q3_pc1_opt1", "Mengundang", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u57_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s4_p2_m3_1", "邀请", "yāoqǐng", "Mengundang"),
            MatchPairItem("u57_s4_p2_m3_2", "干杯", "gānbēi", "Bersulang"),
            MatchPairItem("u57_s4_p2_m3_3", "联系", "liánxì", "Menghubungi")
        )
    ),

    Exercise(
        id = "u57_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersulang",
        sentenceWithBlank = "干杯 (________)",
        targetHanzi = "干杯",
        targetPinyin = "gānbēi",
        correctAnswer = "ganbei",
        keyboardKeys = listOf("g", "a", "n", "b", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "干杯"
    ),

    Exercise(
        id = "u57_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghubungi",
        sentenceWithBlank = "联系 (________)",
        targetHanzi = "联系",
        targetPinyin = "liánxì",
        correctAnswer = "lianxi",
        keyboardKeys = listOf("l", "i", "a", "n", "x", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "联系"
    ),

    Exercise(
        id = "u57_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 邀请 我 去 他 家。",
        targetPinyin = "Tā yāoqǐng wǒ qù tā jiā.",
        targetTranslation = "Dia mengundang saya pergi ke rumahnya.",
        correctAnswer = "Dia mengundang saya pergi ke rumahnya.",
        audioToSpeak = "他邀请我去他家。",
        options = listOf(
            "Dia mengundang saya pergi ke rumahnya.",
            "Akhir pekan ini kami ada acara reuni teman sekolah.",
            "Teman lama sering makan bersama.",
            "Mari kita bersulang bersama!"
        )
    ),

    Exercise(
        id = "u57_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 常常 用 手机 联系 朋友。",
        targetPinyin = "Wǒ chángcháng yòng shǒujī liánxì péngyou.",
        targetTranslation = "Saya sering menggunakan ponsel untuk menghubungi teman.",
        correctAnswer = "Saya sering menggunakan ponsel untuk menghubungi teman.",
        illustrationRes = 0,
        audioToSpeak = "我常常用手机联系朋友。",
        options = listOf(
            "Saya sering menggunakan ponsel untuk menghubungi teman.",
            "Saya sangat mengenal tempat ini.",
            "Kesannya sangat baik.",
            "Kita harus mendengarkan perkataan pihak lain."
        )
    ),

    Exercise(
        id = "u57_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mengundang saya pergi ke rumahnya.",
        targetHanzi = "他 邀请 我 去 他 家。",
        targetPinyin = "Tā yāoqǐng wǒ qù tā jiā.",
        wordChips = listOf("家。:jiā.", "他:Tā", "邀请:yāoqǐng", "我:wǒ", "他:tā", "去:qù"),
        correctAnswer = "他,邀请,我,去,他,家。",
        illustrationRes = 0,
        audioToSpeak = "他邀请我去他家。"
    ),

    Exercise(
        id = "u57_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sering menggunakan ponsel untuk menghubungi teman.",
        targetHanzi = "我 常常 用 手机 联系 朋友。",
        targetPinyin = "Wǒ chángcháng yòng shǒujī liánxì péngyou.",
        wordChips = listOf("朋友。:péngyou.", "手机:shǒujī", "我:Wǒ", "用:yòng", "常常:chángcháng", "联系:liánxì"),
        correctAnswer = "我,常常,用,手机,联系,朋友。",
        audioToSpeak = "我常常用手机联系朋友。"
    )
)
