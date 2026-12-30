package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage4Part1Exercises = listOf(
    Exercise(
        id = "u56_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那位姑娘很好。",
        targetPinyin = "Nà wèi gūniang hěn hǎo.",
        targetTranslation = "Gadis itu sangat baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("那:Nà", "好。:hǎo.", "姑娘:gūniang", "位:wèi", "很:hěn"),
        correctAnswer = "那,位,姑娘,很,好。",
        audioToSpeak = "那位姑娘很好。"
    ),
    Exercise(
        id = "u56_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去看亲戚。",
        targetPinyin = "Wǒ qù kàn qīnqi.",
        targetTranslation = "Saya pergi mengunjungi kerabat.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看:kàn", "我:Wǒ", "去:qù", "亲戚。:qīnqi."),
        correctAnswer = "我,去,看,亲戚。",
        audioToSpeak = "我去看亲戚。"
    ),
    Exercise(
        id = "u56_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那位姑娘很好。",
        targetPinyin = "Nà wèi gūniang hěn hǎo.",
        targetTranslation = "Gadis itu sangat baik.",
        sentenceWithBlank = "____ 位 姑娘 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "好。:hǎo.", "姑娘:gūniang", "位:wèi"),
        correctAnswer = "那,好。",
        audioToSpeak = "那位姑娘很好。"
    ),
    Exercise(
        id = "u56_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去看亲戚。",
        targetPinyin = "Wǒ qù kàn qīnqi.",
        targetTranslation = "Saya pergi mengunjungi kerabat.",
        sentenceWithBlank = "____ 去 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "亲戚。:qīnqi.", "看:kàn", "去:qù"),
        correctAnswer = "我,亲戚。",
        audioToSpeak = "我去看亲戚。"
    ),
    Exercise(
        id = "u56_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家长",
        targetPinyin = "jiāzhǎng",
        targetTranslation = "Orang tua / wali",
        correctAnswer = "Orang tua / wali",
        audioToSpeak = "家长",
        pictureOptions = listOf(
            PictureOption("u56_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u56_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u56_s4_p1_opt1_1", "Orang tua / wali", "", R.drawable.art_body_height, true),
            PictureOption("u56_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u56_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲戚",
        targetPinyin = "qīnqi",
        targetTranslation = "Kerabat",
        correctAnswer = "Kerabat",
        audioToSpeak = "亲戚",
        pictureOptions = listOf(
            PictureOption("u56_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u56_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u56_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u56_s4_p1_opt2_1", "Kerabat", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u56_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姑娘",
        targetPinyin = "gūniang",
        targetTranslation = "Gadis",
        correctAnswer = "Gadis",
        audioToSpeak = "姑娘",
        pictureOptions = listOf(
            PictureOption("u56_s4_p1_q3_pc1_opt1", "Gadis", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s4_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u56_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u56_s4_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u56_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s4_p1_m3_1", "家长", "jiāzhǎng", "Orang tua / wali"),
            MatchPairItem("u56_s4_p1_m3_2", "亲戚", "qīnqi", "Kerabat"),
            MatchPairItem("u56_s4_p1_m3_3", "姑娘", "gūniang", "Gadis")
        )
    ),

    Exercise(
        id = "u56_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Orang tua / wali",
        sentenceWithBlank = "家长 (________)",
        targetHanzi = "家长",
        targetPinyin = "jiāzhǎng",
        correctAnswer = "jiazhang",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "家长"
    ),

    Exercise(
        id = "u56_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kerabat",
        sentenceWithBlank = "亲戚 (________)",
        targetHanzi = "亲戚",
        targetPinyin = "qīnqi",
        correctAnswer = "qinqi",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "亲戚"
    ),

    Exercise(
        id = "u56_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 姑娘 很 好。",
        targetPinyin = "Nà wèi gūniang hěn hǎo.",
        targetTranslation = "Gadis itu sangat baik.",
        correctAnswer = "Gadis itu sangat baik.",
        audioToSpeak = "那位姑娘很好。",
        options = listOf(
            "Gadis itu sangat baik.",
            "Mereka adalah ibu dan putri.",
            "Ibu dan putra itu pulang bersama.",
            "Saya sangat menyayangi ibu saya."
        )
    ),

    Exercise(
        id = "u56_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 去 看 亲戚。",
        targetPinyin = "Wǒ qù kàn qīnqi.",
        targetTranslation = "Saya pergi mengunjungi kerabat.",
        correctAnswer = "Saya pergi mengunjungi kerabat.",
        illustrationRes = 0,
        audioToSpeak = "我去看亲戚。",
        options = listOf(
            "Saya pergi mengunjungi kerabat.",
            "Hari ini banyak kerabat datang ke rumah kami.",
            "Dia adalah cucu laki-laki saya.",
            "Cucu perempuan sangat suka membaca buku."
        )
    ),

    Exercise(
        id = "u56_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gadis itu sangat baik.",
        targetHanzi = "那 位 姑娘 很 好。",
        targetPinyin = "Nà wèi gūniang hěn hǎo.",
        wordChips = listOf("那:Nà", "好。:hǎo.", "姑娘:gūniang", "位:wèi", "很:hěn"),
        correctAnswer = "那,位,姑娘,很,好。",
        illustrationRes = 0,
        audioToSpeak = "那位姑娘很好。"
    ),

    Exercise(
        id = "u56_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya pergi mengunjungi kerabat.",
        targetHanzi = "我 去 看 亲戚。",
        targetPinyin = "Wǒ qù kàn qīnqi.",
        wordChips = listOf("看:kàn", "我:Wǒ", "去:qù", "亲戚。:qīnqi."),
        correctAnswer = "我,去,看,亲戚。",
        audioToSpeak = "我去看亲戚。"
    )
)

val bab56Stage4Part2Exercises = listOf(
    Exercise(
        id = "u56_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲戚",
        targetPinyin = "qīnqi",
        targetTranslation = "Kerabat",
        correctAnswer = "Kerabat",
        audioToSpeak = "亲戚",
        pictureOptions = listOf(
            PictureOption("u56_s4_p2_opt1_1", "Kerabat", "", R.drawable.art_rel_couple, true),
            PictureOption("u56_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u56_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u56_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u56_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姑娘",
        targetPinyin = "gūniang",
        targetTranslation = "Gadis",
        correctAnswer = "Gadis",
        audioToSpeak = "姑娘",
        pictureOptions = listOf(
            PictureOption("u56_s4_p2_opt2_1", "Gadis", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u56_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u56_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u56_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家长",
        targetPinyin = "jiāzhǎng",
        targetTranslation = "Orang tua / wali",
        correctAnswer = "Orang tua / wali",
        audioToSpeak = "家长",
        pictureOptions = listOf(
            PictureOption("u56_s4_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u56_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u56_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u56_s4_p2_q3_pc1_opt3", "Orang tua / wali", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u56_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s4_p2_m3_1", "家长", "jiāzhǎng", "Orang tua / wali"),
            MatchPairItem("u56_s4_p2_m3_2", "亲戚", "qīnqi", "Kerabat"),
            MatchPairItem("u56_s4_p2_m3_3", "姑娘", "gūniang", "Gadis")
        )
    ),

    Exercise(
        id = "u56_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kerabat",
        sentenceWithBlank = "亲戚 (________)",
        targetHanzi = "亲戚",
        targetPinyin = "qīnqi",
        correctAnswer = "qinqi",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "亲戚"
    ),

    Exercise(
        id = "u56_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gadis",
        sentenceWithBlank = "姑娘 (________)",
        targetHanzi = "姑娘",
        targetPinyin = "gūniang",
        correctAnswer = "guniang",
        keyboardKeys = listOf("g", "u", "n", "i", "a", "e", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "姑娘"
    ),

    Exercise(
        id = "u56_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 想 见 学生 的 家长。",
        targetPinyin = "Lǎoshī xiǎng jiàn xuésheng de jiāzhǎng.",
        targetTranslation = "Guru ingin bertemu orang tua murid.",
        correctAnswer = "Guru ingin bertemu orang tua murid.",
        audioToSpeak = "老师想见学生的家长。",
        options = listOf(
            "Guru ingin bertemu orang tua murid.",
            "Ibu dan putra itu pulang bersama.",
            "Saya sangat menyayangi ibu saya.",
            "Gadis itu sangat baik."
        )
    ),

    Exercise(
        id = "u56_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 很多 亲戚 来 我们 家。",
        targetPinyin = "Jīntiān hěnduō qīnqi lái wǒmen jiā.",
        targetTranslation = "Hari ini banyak kerabat datang ke rumah kami.",
        correctAnswer = "Hari ini banyak kerabat datang ke rumah kami.",
        illustrationRes = 0,
        audioToSpeak = "今天很多亲戚来我们家。",
        options = listOf(
            "Hari ini banyak kerabat datang ke rumah kami.",
            "Dia adalah cucu laki-laki saya.",
            "Cucu perempuan sangat suka membaca buku.",
            "Nenek sangat menyayangi cucu laki-lakinya."
        )
    ),

    Exercise(
        id = "u56_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru ingin bertemu orang tua murid.",
        targetHanzi = "老师 想 见 学生 的 家长。",
        targetPinyin = "Lǎoshī xiǎng jiàn xuésheng de jiāzhǎng.",
        wordChips = listOf("老师:Lǎoshī", "家长。:jiāzhǎng.", "的:de", "学生:xuésheng", "见:jiàn", "想:xiǎng"),
        correctAnswer = "老师,想,见,学生,的,家长。",
        illustrationRes = 0,
        audioToSpeak = "老师想见学生的家长。"
    ),

    Exercise(
        id = "u56_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini banyak kerabat datang ke rumah kami.",
        targetHanzi = "今天 很多 亲戚 来 我们 家。",
        targetPinyin = "Jīntiān hěnduō qīnqi lái wǒmen jiā.",
        wordChips = listOf("家。:jiā.", "来:lái", "今天:Jīntiān", "我们:wǒmen", "亲戚:qīnqi", "很多:hěnduō"),
        correctAnswer = "今天,很多,亲戚,来,我们,家。",
        audioToSpeak = "今天很多亲戚来我们家。"
    )
)
