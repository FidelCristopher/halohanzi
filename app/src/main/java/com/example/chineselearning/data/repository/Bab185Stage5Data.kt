package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage5Part1Exercises = listOf(
    Exercise(
        id = "u185_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢这个角色。",
        targetPinyin = "Wǒ xǐhuan zhè gè juésè.",
        targetTranslation = "Saya suka tokoh ini.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:zhè", "喜欢:xǐhuan", "我:Wǒ", "个:gè", "角色。:juésè."),
        correctAnswer = "我,喜欢,这,个,角色。",
        audioToSpeak = "我喜欢这个角色。"
    ),
    Exercise(
        id = "u185_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家一起参加劳动。",
        targetPinyin = "Dàjiā yìqǐ cānjiā láodòng.",
        targetTranslation = "Semua orang bersama-sama ikut bekerja bakti.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大家:Dàjiā", "劳动。:láodòng.", "参加:cānjiā", "一起:yìqǐ"),
        correctAnswer = "大家,一起,参加,劳动。",
        audioToSpeak = "大家一起参加劳动。"
    ),
    Exercise(
        id = "u185_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢这个角色。",
        targetPinyin = "Wǒ xǐhuan zhè gè juésè.",
        targetTranslation = "Saya suka tokoh ini.",
        sentenceWithBlank = "____ 喜欢 这 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "角色。:juésè.", "这:zhè", "喜欢:xǐhuan"),
        correctAnswer = "我,角色。",
        audioToSpeak = "我喜欢这个角色。"
    ),
    Exercise(
        id = "u185_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家一起参加劳动。",
        targetPinyin = "Dàjiā yìqǐ cānjiā láodòng.",
        targetTranslation = "Semua orang bersama-sama ikut bekerja bakti.",
        sentenceWithBlank = "____ 一起 参加 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "劳动。:láodòng.", "参加:cānjiā", "一起:yìqǐ"),
        correctAnswer = "大家,劳动。",
        audioToSpeak = "大家一起参加劳动。"
    ),
    Exercise(
        id = "u185_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各行各业",
        targetPinyin = "gèháng gèyè",
        targetTranslation = "berbagai bidang profesi",
        correctAnswer = "berbagai bidang profesi",
        audioToSpeak = "各行各业",
        pictureOptions = listOf(
            PictureOption("u185_s5_p1_opt1_1", "berbagai bidang profesi", "", R.drawable.art_trans_go, true),
            PictureOption("u185_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u185_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u185_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u185_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角色",
        targetPinyin = "juésè",
        targetTranslation = "peran, tokoh",
        correctAnswer = "peran, tokoh",
        audioToSpeak = "角色",
        pictureOptions = listOf(
            PictureOption("u185_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u185_s5_p1_opt2_1", "peran, tokoh", "", R.drawable.art_rel_uncle, true),
            PictureOption("u185_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u185_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u185_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "劳verb",
        targetPinyin = "láodòng",
        targetTranslation = "bekerja, tenaga kerja",
        correctAnswer = "bekerja, tenaga kerja",
        audioToSpeak = "劳verb",
        pictureOptions = listOf(
            PictureOption("u185_s5_p1_q3_pc1_opt3", "bekerja, tenaga kerja", "", R.drawable.art_work_office, true),
            PictureOption("u185_s5_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u185_s5_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u185_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u185_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s5_p1_m3_1", "各行各业", "gèháng gèyè", "berbagai bidang profesi"),
            MatchPairItem("u185_s5_p1_m3_2", "角色", "juésè", "peran, tokoh"),
            MatchPairItem("u185_s5_p1_m3_3", "劳verb", "láodòng", "bekerja, tenaga kerja")
        )
    ),

    Exercise(
        id = "u185_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbagai bidang profesi",
        sentenceWithBlank = "各行各业 (________)",
        targetHanzi = "各行各业",
        targetPinyin = "gèháng gèyè",
        correctAnswer = "gehanggeye",
        keyboardKeys = listOf("g", "e", "h", "a", "n", "y", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "各行各业"
    ),

    Exercise(
        id = "u185_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peran, tokoh",
        sentenceWithBlank = "角色 (________)",
        targetHanzi = "角色",
        targetPinyin = "juésè",
        correctAnswer = "juese",
        keyboardKeys = listOf("j", "u", "e", "s", "a", "i", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "角色"
    ),

    Exercise(
        id = "u185_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 这 个 角色。",
        targetPinyin = "Wǒ xǐhuan zhè gè juésè.",
        targetTranslation = "Saya suka tokoh ini.",
        correctAnswer = "Saya suka tokoh ini.",
        audioToSpeak = "我喜欢这个角色。",
        options = listOf(
            "Saya suka tokoh ini.",
            "Semua orang sangat memperhatikan pendatang baru ini.",
            "Masakan ini sangat berciri khas.",
            "Keluarganya sangat kaya."
        )
    ),

    Exercise(
        id = "u185_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 一起 参加 劳动。",
        targetPinyin = "Dàjiā yìqǐ cānjiā láodòng.",
        targetTranslation = "Semua orang bersama-sama ikut bekerja bakti.",
        correctAnswer = "Semua orang bersama-sama ikut bekerja bakti.",
        illustrationRes = 0,
        audioToSpeak = "大家一起参加劳动。",
        options = listOf(
            "Semua orang bersama-sama ikut bekerja bakti.",
            "Berbagai bidang profesi membutuhkan orang yang giat.",
            "Ia memerankan tokoh penting dalam film.",
            "Ini adalah satu-satunya cara."
        )
    ),

    Exercise(
        id = "u185_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka tokoh ini.",
        targetHanzi = "我 喜欢 这 个 角色。",
        targetPinyin = "Wǒ xǐhuan zhè gè juésè.",
        wordChips = listOf("这:zhè", "喜欢:xǐhuan", "我:Wǒ", "个:gè", "角色。:juésè."),
        correctAnswer = "我,喜欢,这,个,角色。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢这个角色。"
    ),

    Exercise(
        id = "u185_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang bersama-sama ikut bekerja bakti.",
        targetHanzi = "大家 一起 参加 劳动。",
        targetPinyin = "Dàjiā yìqǐ cānjiā láodòng.",
        wordChips = listOf("大家:Dàjiā", "劳动。:láodòng.", "参加:cānjiā", "一起:yìqǐ"),
        correctAnswer = "大家,一起,参加,劳动。",
        audioToSpeak = "大家一起参加劳动。"
    )
)

val bab185Stage5Part2Exercises = listOf(
    Exercise(
        id = "u185_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角色",
        targetPinyin = "juésè",
        targetTranslation = "peran, tokoh",
        correctAnswer = "peran, tokoh",
        audioToSpeak = "角色",
        pictureOptions = listOf(
            PictureOption("u185_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u185_s5_p2_opt1_1", "peran, tokoh", "", R.drawable.art_rel_uncle, true),
            PictureOption("u185_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u185_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u185_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "劳verb",
        targetPinyin = "láodòng",
        targetTranslation = "bekerja, tenaga kerja",
        correctAnswer = "bekerja, tenaga kerja",
        audioToSpeak = "劳verb",
        pictureOptions = listOf(
            PictureOption("u185_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u185_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u185_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u185_s5_p2_opt2_1", "bekerja, tenaga kerja", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u185_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各行各业",
        targetPinyin = "gèháng gèyè",
        targetTranslation = "berbagai bidang profesi",
        correctAnswer = "berbagai bidang profesi",
        audioToSpeak = "各行各业",
        pictureOptions = listOf(
            PictureOption("u185_s5_p2_q3_pc1_opt1", "berbagai bidang profesi", "", R.drawable.art_trans_go, true),
            PictureOption("u185_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u185_s5_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u185_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u185_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s5_p2_m3_1", "各行各业", "gèháng gèyè", "berbagai bidang profesi"),
            MatchPairItem("u185_s5_p2_m3_2", "角色", "juésè", "peran, tokoh"),
            MatchPairItem("u185_s5_p2_m3_3", "劳verb", "láodòng", "bekerja, tenaga kerja")
        )
    ),

    Exercise(
        id = "u185_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peran, tokoh",
        sentenceWithBlank = "角色 (________)",
        targetHanzi = "角色",
        targetPinyin = "juésè",
        correctAnswer = "juese",
        keyboardKeys = listOf("j", "u", "e", "s", "a", "i", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "角色"
    ),

    Exercise(
        id = "u185_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja, tenaga kerja",
        sentenceWithBlank = "劳verb (________)",
        targetHanzi = "劳verb",
        targetPinyin = "láodòng",
        correctAnswer = "laodong",
        keyboardKeys = listOf("l", "a", "o", "d", "n", "g", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "劳verb"
    ),

    Exercise(
        id = "u185_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "各行各业 都 需要 努力 的 人。",
        targetPinyin = "Gèhánggèyè dōu xūyào nǔlì de rén.",
        targetTranslation = "Berbagai bidang profesi membutuhkan orang yang giat.",
        correctAnswer = "Berbagai bidang profesi membutuhkan orang yang giat.",
        audioToSpeak = "各行各业都需要努力的人。",
        options = listOf(
            "Berbagai bidang profesi membutuhkan orang yang giat.",
            "Masakan ini sangat berciri khas.",
            "Keluarganya sangat kaya.",
            "Ia adalah guru yang kaya pengalaman."
        )
    ),

    Exercise(
        id = "u185_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 在 电影里 演 重要 角色。",
        targetPinyin = "Tā zài diànyǐnglǐ yǎn zhòngyào juésè.",
        targetTranslation = "Ia memerankan tokoh penting dalam film.",
        correctAnswer = "Ia memerankan tokoh penting dalam film.",
        illustrationRes = 0,
        audioToSpeak = "他在电影里演重要角色。",
        options = listOf(
            "Ia memerankan tokoh penting dalam film.",
            "Berbagai bidang profesi membutuhkan orang yang giat.",
            "Ini adalah satu-satunya cara.",
            "Menu di sini sangat monoton."
        )
    ),

    Exercise(
        id = "u185_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berbagai bidang profesi membutuhkan orang yang giat.",
        targetHanzi = "各行各业 都 需要 努力 的 人。",
        targetPinyin = "Gèhánggèyè dōu xūyào nǔlì de rén.",
        wordChips = listOf("的:de", "努力:nǔlì", "各行各业:Gèhánggèyè", "人。:rén.", "都:dōu", "需要:xūyào"),
        correctAnswer = "各行各业,都,需要,努力,的,人。",
        illustrationRes = 0,
        audioToSpeak = "各行各业都需要努力的人。"
    ),

    Exercise(
        id = "u185_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia memerankan tokoh penting dalam film.",
        targetHanzi = "他 在 电影里 演 重要 角色。",
        targetPinyin = "Tā zài diànyǐnglǐ yǎn zhòngyào juésè.",
        wordChips = listOf("角色。:juésè.", "电影里:diànyǐnglǐ", "重要:zhòngyào", "演:yǎn", "他:Tā", "在:zài"),
        correctAnswer = "他,在,电影里,演,重要,角色。",
        audioToSpeak = "他在电影里演重要角色。"
    )
)
