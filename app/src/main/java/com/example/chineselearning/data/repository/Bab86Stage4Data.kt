package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage4Part1Exercises = listOf(
    Exercise(
        id = "u86_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的脚受伤了。",
        targetPinyin = "Tā de jiǎo shòushāng le.",
        targetTranslation = "Kakinya terluka.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("脚:jiǎo", "了。:le.", "受伤:shòushāng", "的:de", "他:Tā"),
        correctAnswer = "他,的,脚,受伤,了。",
        audioToSpeak = "他的脚受伤了。"
    ),
    Exercise(
        id = "u86_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的头很痛。",
        targetPinyin = "Wǒ de tóu hěn tòng.",
        targetTranslation = "Kepala saya sangat sakit.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("头:tóu", "痛。:tòng.", "的:de", "我:Wǒ", "很:hěn"),
        correctAnswer = "我,的,头,很,痛。",
        audioToSpeak = "我的头很痛。"
    ),
    Exercise(
        id = "u86_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的脚受伤了。",
        targetPinyin = "Tā de jiǎo shòushāng le.",
        targetTranslation = "Kakinya terluka.",
        sentenceWithBlank = "____ 的 脚 受伤 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "脚:jiǎo", "受伤:shòushāng"),
        correctAnswer = "他,了。",
        audioToSpeak = "他的脚受伤了。"
    ),
    Exercise(
        id = "u86_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的头很痛。",
        targetPinyin = "Wǒ de tóu hěn tòng.",
        targetTranslation = "Kepala saya sangat sakit.",
        sentenceWithBlank = "____ 的 头 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "痛。:tòng.", "头:tóu", "的:de"),
        correctAnswer = "我,痛。",
        audioToSpeak = "我的头很痛。"
    ),
    Exercise(
        id = "u86_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受伤",
        targetPinyin = "shòushāng",
        targetTranslation = "Terluka / cedera",
        correctAnswer = "Terluka / cedera",
        audioToSpeak = "受伤",
        pictureOptions = listOf(
            PictureOption("u86_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u86_s4_p1_opt1_1", "Terluka / cedera", "", R.drawable.art_med_headache, true),
            PictureOption("u86_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u86_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u86_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血",
        targetPinyin = "xiě",
        targetTranslation = "Darah",
        correctAnswer = "Darah",
        audioToSpeak = "血",
        pictureOptions = listOf(
            PictureOption("u86_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u86_s4_p1_opt2_1", "Darah", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u86_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u86_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痛",
        targetPinyin = "tòng",
        targetTranslation = "Sakit / perih",
        correctAnswer = "Sakit / perih",
        audioToSpeak = "痛",
        pictureOptions = listOf(
            PictureOption("u86_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u86_s4_p1_q3_pc1_opt3", "Sakit / perih", "", R.drawable.art_med_headache, true),
            PictureOption("u86_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u86_s4_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u86_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s4_p1_m3_1", "受伤", "shòushāng", "Terluka / cedera"),
            MatchPairItem("u86_s4_p1_m3_2", "血", "xiě", "Darah"),
            MatchPairItem("u86_s4_p1_m3_3", "痛", "tòng", "Sakit / perih")
        )
    ),

    Exercise(
        id = "u86_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terluka / cedera",
        sentenceWithBlank = "受伤 (________)",
        targetHanzi = "受伤",
        targetPinyin = "shòushāng",
        correctAnswer = "shoushang",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "n", "g", "e", "i", "t", "l", "m"),
        audioToSpeak = "受伤"
    ),

    Exercise(
        id = "u86_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Darah",
        sentenceWithBlank = "血 (________)",
        targetHanzi = "血",
        targetPinyin = "xiě",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "血"
    ),

    Exercise(
        id = "u86_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 脚 受伤 了。",
        targetPinyin = "Tā de jiǎo shòushāng le.",
        targetTranslation = "Kakinya terluka.",
        correctAnswer = "Kakinya terluka.",
        audioToSpeak = "他的脚受伤了。",
        options = listOf(
            "Kakinya terluka.",
            "Tarik napas dalam-dalam.",
            "Kakak masuk angin, batuknya sangat parah.",
            "Kamu batuk, cepat minum air hangat."
        )
    ),

    Exercise(
        id = "u86_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 的 头 很 痛。",
        targetPinyin = "Wǒ de tóu hěn tòng.",
        targetTranslation = "Kepala saya sangat sakit.",
        correctAnswer = "Kepala saya sangat sakit.",
        illustrationRes = 0,
        audioToSpeak = "我的头很痛。",
        options = listOf(
            "Kepala saya sangat sakit.",
            "Saat bermain bola hati-hati jangan sampai cedera.",
            "Hatinya sangat baik.",
            "Di dalam hatinya dia sangat senang."
        )
    ),

    Exercise(
        id = "u86_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakinya terluka.",
        targetHanzi = "他 的 脚 受伤 了。",
        targetPinyin = "Tā de jiǎo shòushāng le.",
        wordChips = listOf("脚:jiǎo", "了。:le.", "受伤:shòushāng", "的:de", "他:Tā"),
        correctAnswer = "他,的,脚,受伤,了。",
        illustrationRes = 0,
        audioToSpeak = "他的脚受伤了。"
    ),

    Exercise(
        id = "u86_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kepala saya sangat sakit.",
        targetHanzi = "我 的 头 很 痛。",
        targetPinyin = "Wǒ de tóu hěn tòng.",
        wordChips = listOf("头:tóu", "痛。:tòng.", "的:de", "我:Wǒ", "很:hěn"),
        correctAnswer = "我,的,头,很,痛。",
        audioToSpeak = "我的头很痛。"
    )
)

val bab86Stage4Part2Exercises = listOf(
    Exercise(
        id = "u86_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血",
        targetPinyin = "xiě",
        targetTranslation = "Darah",
        correctAnswer = "Darah",
        audioToSpeak = "血",
        pictureOptions = listOf(
            PictureOption("u86_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u86_s4_p2_opt1_1", "Darah", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u86_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u86_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痛",
        targetPinyin = "tòng",
        targetTranslation = "Sakit / perih",
        correctAnswer = "Sakit / perih",
        audioToSpeak = "痛",
        pictureOptions = listOf(
            PictureOption("u86_s4_p2_opt2_1", "Sakit / perih", "", R.drawable.art_med_headache, true),
            PictureOption("u86_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u86_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u86_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u86_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受伤",
        targetPinyin = "shòushāng",
        targetTranslation = "Terluka / cedera",
        correctAnswer = "Terluka / cedera",
        audioToSpeak = "受伤",
        pictureOptions = listOf(
            PictureOption("u86_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u86_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u86_s4_p2_q3_pc1_opt4", "Terluka / cedera", "", R.drawable.art_med_headache, true),
            PictureOption("u86_s4_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u86_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s4_p2_m3_1", "受伤", "shòushāng", "Terluka / cedera"),
            MatchPairItem("u86_s4_p2_m3_2", "血", "xiě", "Darah"),
            MatchPairItem("u86_s4_p2_m3_3", "痛", "tòng", "Sakit / perih")
        )
    ),

    Exercise(
        id = "u86_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Darah",
        sentenceWithBlank = "血 (________)",
        targetHanzi = "血",
        targetPinyin = "xiě",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "血"
    ),

    Exercise(
        id = "u86_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sakit / perih",
        sentenceWithBlank = "痛 (________)",
        targetHanzi = "痛",
        targetPinyin = "tòng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "h", "s", "l", "m"),
        audioToSpeak = "痛"
    ),

    Exercise(
        id = "u86_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 手 流 血 了！",
        targetPinyin = "Nǐ de shǒu liú xiě le!",
        targetTranslation = "Tanganmu berdarah!",
        correctAnswer = "Tanganmu berdarah!",
        audioToSpeak = "你的手流血了！",
        options = listOf(
            "Tanganmu berdarah!",
            "Kakak masuk angin, batuknya sangat parah.",
            "Kamu batuk, cepat minum air hangat.",
            "Kakinya terluka."
        )
    ),

    Exercise(
        id = "u86_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "打球 的 时候 小心 别 受伤。",
        targetPinyin = "Dǎqiú de shíhou xiǎoxīn bié shòushāng.",
        targetTranslation = "Saat bermain bola hati-hati jangan sampai cedera.",
        correctAnswer = "Saat bermain bola hati-hati jangan sampai cedera.",
        illustrationRes = 0,
        audioToSpeak = "打球的时候小心别受伤。",
        options = listOf(
            "Saat bermain bola hati-hati jangan sampai cedera.",
            "Hatinya sangat baik.",
            "Di dalam hatinya dia sangat senang.",
            "Tempat ini memberi saya rasa aman."
        )
    ),

    Exercise(
        id = "u86_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tanganmu berdarah!",
        targetHanzi = "你 的 手 流 血 了！",
        targetPinyin = "Nǐ de shǒu liú xiě le!",
        wordChips = listOf("的:de", "流:liú", "手:shǒu", "了！:le!", "你:Nǐ", "血:xiě"),
        correctAnswer = "你,的,手,流,血,了！",
        illustrationRes = 0,
        audioToSpeak = "你的手流血了！"
    ),

    Exercise(
        id = "u86_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat bermain bola hati-hati jangan sampai cedera.",
        targetHanzi = "打球 的 时候 小心 别 受伤。",
        targetPinyin = "Dǎqiú de shíhou xiǎoxīn bié shòushāng.",
        wordChips = listOf("别:bié", "受伤。:shòushāng.", "的:de", "时候:shíhou", "小心:xiǎoxīn", "打球:Dǎqiú"),
        correctAnswer = "打球,的,时候,小心,别,受伤。",
        audioToSpeak = "打球的时候小心别受伤。"
    )
)
