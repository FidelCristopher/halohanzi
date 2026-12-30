package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab113Stage6Part1Exercises = listOf(
    Exercise(
        id = "u113_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你喜欢什么类型？",
        targetPinyin = "Nǐ xǐhuan shénme lèixíng?",
        targetTranslation = "Kamu suka jenis yang mana?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("什么:shénme", "喜欢:xǐhuan", "你:Nǐ", "类型？:lèixíng?"),
        correctAnswer = "你,喜欢,什么,类型？",
        audioToSpeak = "你喜欢什么类型？"
    ),
    Exercise(
        id = "u113_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书属于我。",
        targetPinyin = "Zhè běn shū shǔyú wǒ.",
        targetTranslation = "Buku ini milikku.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "书:shū", "属于:shǔyú", "本:běn", "我。:wǒ."),
        correctAnswer = "这,本,书,属于,我。",
        audioToSpeak = "这本书属于我。"
    ),
    Exercise(
        id = "u113_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你喜欢什么类型？",
        targetPinyin = "Nǐ xǐhuan shénme lèixíng?",
        targetTranslation = "Kamu suka jenis yang mana?",
        sentenceWithBlank = "____ 喜欢 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "类型？:lèixíng?", "什么:shénme", "喜欢:xǐhuan"),
        correctAnswer = "你,类型？",
        audioToSpeak = "你喜欢什么类型？"
    ),
    Exercise(
        id = "u113_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书属于我。",
        targetPinyin = "Zhè běn shū shǔyú wǒ.",
        targetTranslation = "Buku ini milikku.",
        sentenceWithBlank = "____ 本 书 属于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "我。:wǒ.", "书:shū", "属于:shǔyú"),
        correctAnswer = "这,我。",
        audioToSpeak = "这本书属于我。"
    ),
    Exercise(
        id = "u113_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类型",
        targetPinyin = "lèixíng",
        targetTranslation = "Jenis / tipe",
        correctAnswer = "Jenis / tipe",
        audioToSpeak = "类型",
        pictureOptions = listOf(
            PictureOption("u113_s6_p1_opt1_1", "Jenis / tipe", "", R.drawable.art_work_clipboard, true),
            PictureOption("u113_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u113_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u113_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u113_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "属于",
        targetPinyin = "shǔyú",
        targetTranslation = "Milik / termasuk",
        correctAnswer = "Milik / termasuk",
        audioToSpeak = "属于",
        pictureOptions = listOf(
            PictureOption("u113_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u113_s6_p1_opt2_1", "Milik / termasuk", "", R.drawable.art_pos_in, true),
            PictureOption("u113_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u113_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u113_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s6_p1_m3_1", "类型", "lèixíng", "Jenis / tipe"),
            MatchPairItem("u113_s6_p1_m3_2", "属于", "shǔyú", "Milik / termasuk")
        )
    ),

    Exercise(
        id = "u113_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jenis / tipe",
        sentenceWithBlank = "类型 (________)",
        targetHanzi = "类型",
        targetPinyin = "lèixíng",
        correctAnswer = "leixing",
        keyboardKeys = listOf("l", "e", "i", "x", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "类型"
    ),

    Exercise(
        id = "u113_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Milik / termasuk",
        sentenceWithBlank = "属于 (________)",
        targetHanzi = "属于",
        targetPinyin = "shǔyú",
        correctAnswer = "shuyu",
        keyboardKeys = listOf("s", "h", "u", "y", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "属于"
    ),

    Exercise(
        id = "u113_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 喜欢 什么 类型？",
        targetPinyin = "Nǐ xǐhuan shénme lèixíng?",
        targetTranslation = "Kamu suka jenis yang mana?",
        correctAnswer = "Kamu suka jenis yang mana?",
        audioToSpeak = "你喜欢什么类型？",
        options = listOf(
            "Kamu suka jenis yang mana?",
            "Kamu salah mengerti.",
            "Kami berusaha meraih nilai lebih baik lain kali.",
            "Sekolah akan mengadakan acara malam akhir pekan ini."
        )
    ),

    Exercise(
        id = "u113_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 本 书 属于 我。",
        targetPinyin = "Zhè běn shū shǔyú wǒ.",
        targetTranslation = "Buku ini milikku.",
        correctAnswer = "Buku ini milikku.",
        illustrationRes = 0,
        audioToSpeak = "这本书属于我。",
        options = listOf(
            "Buku ini milikku.",
            "Kamu suka jenis yang mana?",
            "Aku paling suka film jenis ini.",
            "Keberhasilan milik orang yang belajar dengan giat."
        )
    ),

    Exercise(
        id = "u113_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu suka jenis yang mana?",
        targetHanzi = "你 喜欢 什么 类型？",
        targetPinyin = "Nǐ xǐhuan shénme lèixíng?",
        wordChips = listOf("什么:shénme", "喜欢:xǐhuan", "你:Nǐ", "类型？:lèixíng?"),
        correctAnswer = "你,喜欢,什么,类型？",
        illustrationRes = 0,
        audioToSpeak = "你喜欢什么类型？"
    ),

    Exercise(
        id = "u113_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini milikku.",
        targetHanzi = "这 本 书 属于 我。",
        targetPinyin = "Zhè běn shū shǔyú wǒ.",
        wordChips = listOf("这:Zhè", "书:shū", "属于:shǔyú", "本:běn", "我。:wǒ."),
        correctAnswer = "这,本,书,属于,我。",
        audioToSpeak = "这本书属于我。"
    )
)

val bab113Stage6Part2Exercises = listOf(
    Exercise(
        id = "u113_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "属于",
        targetPinyin = "shǔyú",
        targetTranslation = "Milik / termasuk",
        correctAnswer = "Milik / termasuk",
        audioToSpeak = "属于",
        pictureOptions = listOf(
            PictureOption("u113_s6_p2_opt1_1", "Milik / termasuk", "", R.drawable.art_pos_in, true),
            PictureOption("u113_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u113_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u113_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u113_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类型",
        targetPinyin = "lèixíng",
        targetTranslation = "Jenis / tipe",
        correctAnswer = "Jenis / tipe",
        audioToSpeak = "类型",
        pictureOptions = listOf(
            PictureOption("u113_s6_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u113_s6_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u113_s6_p2_q2_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u113_s6_p2_q2_pc1_opt4", "Jenis / tipe", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u113_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s6_p2_m2_1", "类型", "lèixíng", "Jenis / tipe"),
            MatchPairItem("u113_s6_p2_m2_2", "属于", "shǔyú", "Milik / termasuk")
        )
    ),

    Exercise(
        id = "u113_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Milik / termasuk",
        sentenceWithBlank = "属于 (________)",
        targetHanzi = "属于",
        targetPinyin = "shǔyú",
        correctAnswer = "shuyu",
        keyboardKeys = listOf("s", "h", "u", "y", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "属于"
    ),

    Exercise(
        id = "u113_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最 喜欢 这种 类型 电影。",
        targetPinyin = "Wǒ zuì xǐhuan zhèzhǒng lèixíng diànyǐng.",
        targetTranslation = "Aku paling suka film jenis ini.",
        correctAnswer = "Aku paling suka film jenis ini.",
        audioToSpeak = "我最喜欢这种类型电影。",
        options = listOf(
            "Aku paling suka film jenis ini.",
            "Kami berusaha meraih nilai lebih baik lain kali.",
            "Sekolah akan mengadakan acara malam akhir pekan ini.",
            "Aku belum pernah datang sebelum ini."
        )
    ),

    Exercise(
        id = "u113_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "成功 属于 努力 学习 的 人。",
        targetPinyin = "Chénggōng shǔyú nǔlì xuéxí de rén.",
        targetTranslation = "Keberhasilan milik orang yang belajar dengan giat.",
        correctAnswer = "Keberhasilan milik orang yang belajar dengan giat.",
        illustrationRes = 0,
        audioToSpeak = "成功属于努力学习的人。",
        options = listOf(
            "Keberhasilan milik orang yang belajar dengan giat.",
            "Buku ini milikku.",
            "Aku paling suka film jenis ini.",
            "Gelas jatuh ke lantai dan pecah."
        )
    ),

    Exercise(
        id = "u113_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku paling suka film jenis ini.",
        targetHanzi = "我 最 喜欢 这种 类型 电影。",
        targetPinyin = "Wǒ zuì xǐhuan zhèzhǒng lèixíng diànyǐng.",
        wordChips = listOf("我:Wǒ", "类型:lèixíng", "这种:zhèzhǒng", "最:zuì", "电影。:diànyǐng.", "喜欢:xǐhuan"),
        correctAnswer = "我,最,喜欢,这种,类型,电影。",
        illustrationRes = 0,
        audioToSpeak = "我最喜欢这种类型电影。"
    ),

    Exercise(
        id = "u113_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keberhasilan milik orang yang belajar dengan giat.",
        targetHanzi = "成功 属于 努力 学习 的 人。",
        targetPinyin = "Chénggōng shǔyú nǔlì xuéxí de rén.",
        wordChips = listOf("努力:nǔlì", "的:de", "属于:shǔyú", "学习:xuéxí", "成功:Chénggōng", "人。:rén."),
        correctAnswer = "成功,属于,努力,学习,的,人。",
        audioToSpeak = "成功属于努力学习的人。"
    )
)
