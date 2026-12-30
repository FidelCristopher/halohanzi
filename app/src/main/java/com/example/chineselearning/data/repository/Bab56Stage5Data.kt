package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage5Part1Exercises = listOf(
    Exercise(
        id = "u56_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是我孙子。",
        targetPinyin = "Tā shì wǒ sūnzi.",
        targetTranslation = "Dia adalah cucu laki-laki saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "是:shì", "孙子。:sūnzi.", "我:wǒ"),
        correctAnswer = "他,是,我,孙子。",
        audioToSpeak = "他是我孙子。"
    ),
    Exercise(
        id = "u56_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孙女很喜欢读书。",
        targetPinyin = "Sūnnǚ hěn xǐhuan dúshū.",
        targetTranslation = "Cucu perempuan sangat suka membaca buku.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "读书。:dúshū.", "孙女:Sūnnǚ", "喜欢:xǐhuan"),
        correctAnswer = "孙女,很,喜欢,读书。",
        audioToSpeak = "孙女很喜欢读书。"
    ),
    Exercise(
        id = "u56_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是我孙子。",
        targetPinyin = "Tā shì wǒ sūnzi.",
        targetTranslation = "Dia adalah cucu laki-laki saya.",
        sentenceWithBlank = "____ 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "孙子。:sūnzi.", "是:shì", "我:wǒ"),
        correctAnswer = "他,孙子。",
        audioToSpeak = "他是我孙子。"
    ),
    Exercise(
        id = "u56_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孙女很喜欢读书。",
        targetPinyin = "Sūnnǚ hěn xǐhuan dúshū.",
        targetTranslation = "Cucu perempuan sangat suka membaca buku.",
        sentenceWithBlank = "____ 很 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孙女:Sūnnǚ", "读书。:dúshū.", "很:hěn", "喜欢:xǐhuan"),
        correctAnswer = "孙女,读书。",
        audioToSpeak = "孙女很喜欢读书。"
    ),
    Exercise(
        id = "u56_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孙子",
        targetPinyin = "sūnzi",
        targetTranslation = "Cucu laki-laki",
        correctAnswer = "Cucu laki-laki",
        audioToSpeak = "孙子",
        pictureOptions = listOf(
            PictureOption("u56_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u56_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u56_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u56_s5_p1_opt1_1", "Cucu laki-laki", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u56_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孙女",
        targetPinyin = "sūnnǚ",
        targetTranslation = "Cucu perempuan",
        correctAnswer = "Cucu perempuan",
        audioToSpeak = "孙女",
        pictureOptions = listOf(
            PictureOption("u56_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u56_s5_p1_opt2_1", "Cucu perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u56_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u56_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u56_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s5_p1_m3_1", "孙子", "sūnzi", "Cucu laki-laki"),
            MatchPairItem("u56_s5_p1_m3_2", "孙女", "sūnnǚ", "Cucu perempuan")
        )
    ),

    Exercise(
        id = "u56_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cucu laki-laki",
        sentenceWithBlank = "孙子 (________)",
        targetHanzi = "孙子",
        targetPinyin = "sūnzi",
        correctAnswer = "sunzi",
        keyboardKeys = listOf("s", "u", "n", "z", "i", "a", "e", "o", "g", "h", "t", "l"),
        audioToSpeak = "孙子"
    ),

    Exercise(
        id = "u56_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cucu perempuan",
        sentenceWithBlank = "孙女 (________)",
        targetHanzi = "孙女",
        targetPinyin = "sūnnǚ",
        correctAnswer = "sunnu",
        keyboardKeys = listOf("s", "u", "n", "a", "e", "i", "o", "g", "h", "t", "l", "m"),
        audioToSpeak = "孙女"
    ),

    Exercise(
        id = "u56_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 我 孙子。",
        targetPinyin = "Tā shì wǒ sūnzi.",
        targetTranslation = "Dia adalah cucu laki-laki saya.",
        correctAnswer = "Dia adalah cucu laki-laki saya.",
        audioToSpeak = "他是我孙子。",
        options = listOf(
            "Dia adalah cucu laki-laki saya.",
            "Saya sangat menyayangi ibu saya.",
            "Gadis itu sangat baik.",
            "Saya pergi mengunjungi kerabat."
        )
    ),

    Exercise(
        id = "u56_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孙女 很 喜欢 读书。",
        targetPinyin = "Sūnnǚ hěn xǐhuan dúshū.",
        targetTranslation = "Cucu perempuan sangat suka membaca buku.",
        correctAnswer = "Cucu perempuan sangat suka membaca buku.",
        illustrationRes = 0,
        audioToSpeak = "孙女很喜欢读书。",
        options = listOf(
            "Cucu perempuan sangat suka membaca buku.",
            "Nenek sangat menyayangi cucu laki-lakinya.",
            "Kakek mengajak cucu perempuannya bermain ke taman.",
            "Saya menemanimu pergi."
        )
    ),

    Exercise(
        id = "u56_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah cucu laki-laki saya.",
        targetHanzi = "他 是 我 孙子。",
        targetPinyin = "Tā shì wǒ sūnzi.",
        wordChips = listOf("他:Tā", "是:shì", "孙子。:sūnzi.", "我:wǒ"),
        correctAnswer = "他,是,我,孙子。",
        illustrationRes = 0,
        audioToSpeak = "他是我孙子。"
    ),

    Exercise(
        id = "u56_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cucu perempuan sangat suka membaca buku.",
        targetHanzi = "孙女 很 喜欢 读书。",
        targetPinyin = "Sūnnǚ hěn xǐhuan dúshū.",
        wordChips = listOf("很:hěn", "读书。:dúshū.", "孙女:Sūnnǚ", "喜欢:xǐhuan"),
        correctAnswer = "孙女,很,喜欢,读书。",
        audioToSpeak = "孙女很喜欢读书。"
    )
)

val bab56Stage5Part2Exercises = listOf(
    Exercise(
        id = "u56_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孙女",
        targetPinyin = "sūnnǚ",
        targetTranslation = "Cucu perempuan",
        correctAnswer = "Cucu perempuan",
        audioToSpeak = "孙女",
        pictureOptions = listOf(
            PictureOption("u56_s5_p2_opt1_1", "Cucu perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u56_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u56_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u56_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u56_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孙子",
        targetPinyin = "sūnzi",
        targetTranslation = "Cucu laki-laki",
        correctAnswer = "Cucu laki-laki",
        audioToSpeak = "孙子",
        pictureOptions = listOf(
            PictureOption("u56_s5_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u56_s5_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u56_s5_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u56_s5_p2_q2_pc1_opt2", "Cucu laki-laki", "", R.drawable.art_child_boy, true)
        )
    ),
    Exercise(
        id = "u56_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s5_p2_m2_1", "孙子", "sūnzi", "Cucu laki-laki"),
            MatchPairItem("u56_s5_p2_m2_2", "孙女", "sūnnǚ", "Cucu perempuan")
        )
    ),

    Exercise(
        id = "u56_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cucu perempuan",
        sentenceWithBlank = "孙女 (________)",
        targetHanzi = "孙女",
        targetPinyin = "sūnnǚ",
        correctAnswer = "sunnu",
        keyboardKeys = listOf("s", "u", "n", "a", "e", "i", "o", "g", "h", "t", "l", "m"),
        audioToSpeak = "孙女"
    ),

    Exercise(
        id = "u56_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 很 爱 她 的 孙子。",
        targetPinyin = "Nǎinai hěn ài tā de sūnzi.",
        targetTranslation = "Nenek sangat menyayangi cucu laki-lakinya.",
        correctAnswer = "Nenek sangat menyayangi cucu laki-lakinya.",
        audioToSpeak = "奶奶很爱她的孙子。",
        options = listOf(
            "Nenek sangat menyayangi cucu laki-lakinya.",
            "Gadis itu sangat baik.",
            "Saya pergi mengunjungi kerabat.",
            "Guru ingin bertemu orang tua murid."
        )
    ),

    Exercise(
        id = "u56_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 带 孙女 去 公园 玩。",
        targetPinyin = "Yéye dài sūnnǚ qù gōngyuán wán.",
        targetTranslation = "Kakek mengajak cucu perempuannya bermain ke taman.",
        correctAnswer = "Kakek mengajak cucu perempuannya bermain ke taman.",
        illustrationRes = 0,
        audioToSpeak = "爷爷带孙女去公园玩。",
        options = listOf(
            "Kakek mengajak cucu perempuannya bermain ke taman.",
            "Nenek sangat menyayangi cucu laki-lakinya.",
            "Saya menemanimu pergi.",
            "Kami memiliki persahabatan sejati."
        )
    ),

    Exercise(
        id = "u56_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek sangat menyayangi cucu laki-lakinya.",
        targetHanzi = "奶奶 很 爱 她 的 孙子。",
        targetPinyin = "Nǎinai hěn ài tā de sūnzi.",
        wordChips = listOf("孙子。:sūnzi.", "很:hěn", "她:tā", "奶奶:Nǎinai", "爱:ài", "的:de"),
        correctAnswer = "奶奶,很,爱,她,的,孙子。",
        illustrationRes = 0,
        audioToSpeak = "奶奶很爱她的孙子。"
    ),

    Exercise(
        id = "u56_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek mengajak cucu perempuannya bermain ke taman.",
        targetHanzi = "爷爷 带 孙女 去 公园 玩。",
        targetPinyin = "Yéye dài sūnnǚ qù gōngyuán wán.",
        wordChips = listOf("带:dài", "爷爷:Yéye", "去:qù", "孙女:sūnnǚ", "玩。:wán.", "公园:gōngyuán"),
        correctAnswer = "爷爷,带,孙女,去,公园,玩。",
        audioToSpeak = "爷爷带孙女去公园玩。"
    )
)
