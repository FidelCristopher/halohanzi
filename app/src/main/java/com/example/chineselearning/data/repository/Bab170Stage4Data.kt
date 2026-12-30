package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage4Part1Exercises = listOf(
    Exercise(
        id = "u170_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的成绩很突出。",
        targetPinyin = "Tā de chéngjì hěntūchū.",
        targetTranslation = "Prestasinya sangat menonjol.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("成绩:chéngjì", "他:Tā", "的:de", "很突出。:hěntūchū."),
        correctAnswer = "他,的,成绩,很突出。",
        audioToSpeak = "他的成绩很突出。"
    ),
    Exercise(
        id = "u170_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他认识的人很广。",
        targetPinyin = "Tā rènshi derén hěnguǎng.",
        targetTranslation = "Orang yang dia kenal sangat luas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("认识:rènshi", "他:Tā", "很广。:hěnguǎng.", "的人:derén"),
        correctAnswer = "他,认识,的人,很广。",
        audioToSpeak = "他认识的人很广。"
    ),
    Exercise(
        id = "u170_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的成绩很突出。",
        targetPinyin = "Tā de chéngjì hěntūchū.",
        targetTranslation = "Prestasinya sangat menonjol.",
        sentenceWithBlank = "____ 的 成绩 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "很突出。:hěntūchū.", "成绩:chéngjì", "的:de"),
        correctAnswer = "他,很突出。",
        audioToSpeak = "他的成绩很突出。"
    ),
    Exercise(
        id = "u170_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他认识的人很广。",
        targetPinyin = "Tā rènshi derén hěnguǎng.",
        targetTranslation = "Orang yang dia kenal sangat luas.",
        sentenceWithBlank = "____ 认识 的人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "很广。:hěnguǎng.", "认识:rènshi", "的人:derén"),
        correctAnswer = "他,很广。",
        audioToSpeak = "他认识的人很广。"
    ),
    Exercise(
        id = "u170_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广",
        targetPinyin = "guǎng",
        targetTranslation = "Luas",
        correctAnswer = "Luas",
        audioToSpeak = "广",
        pictureOptions = listOf(
            PictureOption("u170_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u170_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u170_s4_p1_opt1_1", "Luas", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u170_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u170_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广大",
        targetPinyin = "guǎngdà",
        targetTranslation = "Luas / sangat banyak",
        correctAnswer = "Luas / sangat banyak",
        audioToSpeak = "广大",
        pictureOptions = listOf(
            PictureOption("u170_s4_p1_opt2_1", "Luas / sangat banyak", "", R.drawable.art_work_gentleman, true),
            PictureOption("u170_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u170_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u170_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u170_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突出",
        targetPinyin = "tūchū",
        targetTranslation = "Menonjol / luar biasa",
        correctAnswer = "Menonjol / luar biasa",
        audioToSpeak = "突出",
        pictureOptions = listOf(
            PictureOption("u170_s4_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s4_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u170_s4_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u170_s4_p1_q3_pc1_opt1", "Menonjol / luar biasa", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u170_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s4_p1_m3_1", "广", "guǎng", "Luas"),
            MatchPairItem("u170_s4_p1_m3_2", "广大", "guǎngdà", "Luas / sangat banyak"),
            MatchPairItem("u170_s4_p1_m3_3", "突出", "tūchū", "Menonjol / luar biasa")
        )
    ),

    Exercise(
        id = "u170_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luas",
        sentenceWithBlank = "广 (________)",
        targetHanzi = "广",
        targetPinyin = "guǎng",
        correctAnswer = "guang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "广"
    ),

    Exercise(
        id = "u170_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luas / sangat banyak",
        sentenceWithBlank = "广大 (________)",
        targetHanzi = "广大",
        targetPinyin = "guǎngdà",
        correctAnswer = "guangda",
        keyboardKeys = listOf("g", "u", "a", "n", "d", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "广大"
    ),

    Exercise(
        id = "u170_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 成绩 很突出。",
        targetPinyin = "Tā de chéngjì hěntūchū.",
        targetTranslation = "Prestasinya sangat menonjol.",
        correctAnswer = "Prestasinya sangat menonjol.",
        audioToSpeak = "他的成绩很突出。",
        options = listOf(
            "Prestasinya sangat menonjol.",
            "Kabar menyebar dengan sangat cepat.",
            "Kami ingin menyebarkan budaya yang indah.",
            "Silakan unggah pekerjaan rumah ke internet."
        )
    ),

    Exercise(
        id = "u170_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 认识 的人 很广。",
        targetPinyin = "Tā rènshi derén hěnguǎng.",
        targetTranslation = "Orang yang dia kenal sangat luas.",
        correctAnswer = "Orang yang dia kenal sangat luas.",
        illustrationRes = 0,
        audioToSpeak = "他认识的人很广。",
        options = listOf(
            "Orang yang dia kenal sangat luas.",
            "Penampilannya di kelas sangat menonjol.",
            "Dia adalah seorang sukarelawan.",
            "Hari ini dia menghadiri rapat."
        )
    ),

    Exercise(
        id = "u170_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Prestasinya sangat menonjol.",
        targetHanzi = "他 的 成绩 很突出。",
        targetPinyin = "Tā de chéngjì hěntūchū.",
        wordChips = listOf("成绩:chéngjì", "他:Tā", "的:de", "很突出。:hěntūchū."),
        correctAnswer = "他,的,成绩,很突出。",
        illustrationRes = 0,
        audioToSpeak = "他的成绩很突出。"
    ),

    Exercise(
        id = "u170_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang yang dia kenal sangat luas.",
        targetHanzi = "他 认识 的人 很广。",
        targetPinyin = "Tā rènshi derén hěnguǎng.",
        wordChips = listOf("认识:rènshi", "他:Tā", "很广。:hěnguǎng.", "的人:derén"),
        correctAnswer = "他,认识,的人,很广。",
        audioToSpeak = "他认识的人很广。"
    )
)

val bab170Stage4Part2Exercises = listOf(
    Exercise(
        id = "u170_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广大",
        targetPinyin = "guǎngdà",
        targetTranslation = "Luas / sangat banyak",
        correctAnswer = "Luas / sangat banyak",
        audioToSpeak = "广大",
        pictureOptions = listOf(
            PictureOption("u170_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s4_p2_opt1_1", "Luas / sangat banyak", "", R.drawable.art_work_gentleman, true),
            PictureOption("u170_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u170_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u170_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突出",
        targetPinyin = "tūchū",
        targetTranslation = "Menonjol / luar biasa",
        correctAnswer = "Menonjol / luar biasa",
        audioToSpeak = "突出",
        pictureOptions = listOf(
            PictureOption("u170_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s4_p2_opt2_1", "Menonjol / luar biasa", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u170_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u170_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广",
        targetPinyin = "guǎng",
        targetTranslation = "Luas",
        correctAnswer = "Luas",
        audioToSpeak = "广",
        pictureOptions = listOf(
            PictureOption("u170_s4_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u170_s4_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u170_s4_p2_q3_pc1_opt1", "Luas", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u170_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u170_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s4_p2_m3_1", "广", "guǎng", "Luas"),
            MatchPairItem("u170_s4_p2_m3_2", "广大", "guǎngdà", "Luas / sangat banyak"),
            MatchPairItem("u170_s4_p2_m3_3", "突出", "tūchū", "Menonjol / luar biasa")
        )
    ),

    Exercise(
        id = "u170_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luas / sangat banyak",
        sentenceWithBlank = "广大 (________)",
        targetHanzi = "广大",
        targetPinyin = "guǎngdà",
        correctAnswer = "guangda",
        keyboardKeys = listOf("g", "u", "a", "n", "d", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "广大"
    ),

    Exercise(
        id = "u170_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menonjol / luar biasa",
        sentenceWithBlank = "突出 (________)",
        targetHanzi = "突出",
        targetPinyin = "tūchū",
        correctAnswer = "tuchu",
        keyboardKeys = listOf("t", "u", "c", "h", "a", "e", "i", "o", "n", "g", "s", "l"),
        audioToSpeak = "突出"
    ),

    Exercise(
        id = "u170_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 节目 受到 广大 观众 喜欢。",
        targetPinyin = "Zhège jiémù shòudào guǎngdà guānzhòng xǐhuan.",
        targetTranslation = "Acara ini disukai oleh penonton yang luas.",
        correctAnswer = "Acara ini disukai oleh penonton yang luas.",
        audioToSpeak = "这个节目受到广大观众喜欢。",
        options = listOf(
            "Acara ini disukai oleh penonton yang luas.",
            "Kami ingin menyebarkan budaya yang indah.",
            "Silakan unggah pekerjaan rumah ke internet.",
            "Prestasinya sangat menonjol."
        )
    ),

    Exercise(
        id = "u170_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 在 班里 表现 非常 突出。",
        targetPinyin = "Tā zài bānlǐ biǎoxiàn fēicháng tūchū.",
        targetTranslation = "Penampilannya di kelas sangat menonjol.",
        correctAnswer = "Penampilannya di kelas sangat menonjol.",
        illustrationRes = 0,
        audioToSpeak = "她在班里表现非常突出。",
        options = listOf(
            "Penampilannya di kelas sangat menonjol.",
            "Dia adalah seorang sukarelawan.",
            "Hari ini dia menghadiri rapat.",
            "Di sini dipamerkan banyak lukisan yang indah."
        )
    ),

    Exercise(
        id = "u170_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Acara ini disukai oleh penonton yang luas.",
        targetHanzi = "这个 节目 受到 广大 观众 喜欢。",
        targetPinyin = "Zhège jiémù shòudào guǎngdà guānzhòng xǐhuan.",
        wordChips = listOf("节目:jiémù", "观众:guānzhòng", "受到:shòudào", "广大:guǎngdà", "这个:Zhège", "喜欢。:xǐhuan."),
        correctAnswer = "这个,节目,受到,广大,观众,喜欢。",
        illustrationRes = 0,
        audioToSpeak = "这个节目受到广大观众喜欢。"
    ),

    Exercise(
        id = "u170_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penampilannya di kelas sangat menonjol.",
        targetHanzi = "她 在 班里 表现 非常 突出。",
        targetPinyin = "Tā zài bānlǐ biǎoxiàn fēicháng tūchū.",
        wordChips = listOf("在:zài", "表现:biǎoxiàn", "非常:fēicháng", "班里:bānlǐ", "她:Tā", "突出。:tūchū."),
        correctAnswer = "她,在,班里,表现,非常,突出。",
        audioToSpeak = "她在班里表现非常突出。"
    )
)
