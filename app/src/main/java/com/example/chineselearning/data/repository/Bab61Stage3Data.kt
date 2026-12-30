package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage3Part1Exercises = listOf(
    Exercise(
        id = "u61_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "李教授很有名。",
        targetPinyin = "Lǐ jiàoshòu hěn yǒumíng.",
        targetTranslation = "Profesor Li sangat terkenal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有名。:yǒumíng.", "李:Lǐ", "很:hěn", "教授:jiàoshòu"),
        correctAnswer = "李,教授,很,有名。",
        audioToSpeak = "李教授很有名。"
    ),
    Exercise(
        id = "u61_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "课堂里很安静。",
        targetPinyin = "Kètáng lǐ hěn ānjìng.",
        targetTranslation = "Di dalam ruang kelas sangat tenang.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "里:lǐ", "课堂:Kètáng", "安静。:ānjìng."),
        correctAnswer = "课堂,里,很,安静。",
        audioToSpeak = "课堂里很安静。"
    ),
    Exercise(
        id = "u61_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "李教授很有名。",
        targetPinyin = "Lǐ jiàoshòu hěn yǒumíng.",
        targetTranslation = "Profesor Li sangat terkenal.",
        sentenceWithBlank = "____ 教授 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("李:Lǐ", "有名。:yǒumíng.", "很:hěn", "教授:jiàoshòu"),
        correctAnswer = "李,有名。",
        audioToSpeak = "李教授很有名。"
    ),
    Exercise(
        id = "u61_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "课堂里很安静。",
        targetPinyin = "Kètáng lǐ hěn ānjìng.",
        targetTranslation = "Di dalam ruang kelas sangat tenang.",
        sentenceWithBlank = "____ 里 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("课堂:Kètáng", "安静。:ānjìng.", "很:hěn", "里:lǐ"),
        correctAnswer = "课堂,安静。",
        audioToSpeak = "课堂里很安静。"
    ),
    Exercise(
        id = "u61_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教授",
        targetPinyin = "jiàoshòu",
        targetTranslation = "Profesor",
        correctAnswer = "Profesor",
        audioToSpeak = "教授",
        pictureOptions = listOf(
            PictureOption("u61_s3_p1_opt1_1", "Profesor", "", R.drawable.art_person_guru, true),
            PictureOption("u61_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u61_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u61_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u61_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "师生",
        targetPinyin = "shīshēng",
        targetTranslation = "Guru dan murid",
        correctAnswer = "Guru dan murid",
        audioToSpeak = "师生",
        pictureOptions = listOf(
            PictureOption("u61_s3_p1_opt2_1", "Guru dan murid", "", R.drawable.art_person_murid, true),
            PictureOption("u61_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u61_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u61_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u61_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课堂",
        targetPinyin = "kètáng",
        targetTranslation = "Ruang kelas",
        correctAnswer = "Ruang kelas",
        audioToSpeak = "课堂",
        pictureOptions = listOf(
            PictureOption("u61_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u61_s3_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u61_s3_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s3_p1_q3_pc1_opt2", "Ruang kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u61_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s3_p1_m3_1", "教授", "jiàoshòu", "Profesor"),
            MatchPairItem("u61_s3_p1_m3_2", "师生", "shīshēng", "Guru dan murid"),
            MatchPairItem("u61_s3_p1_m3_3", "课堂", "kètáng", "Ruang kelas")
        )
    ),

    Exercise(
        id = "u61_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Profesor",
        sentenceWithBlank = "教授 (________)",
        targetHanzi = "教授",
        targetPinyin = "jiàoshòu",
        correctAnswer = "jiaoshou",
        keyboardKeys = listOf("j", "i", "a", "o", "s", "h", "u", "e", "n", "g", "t", "l"),
        audioToSpeak = "教授"
    ),

    Exercise(
        id = "u61_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Guru dan murid",
        sentenceWithBlank = "师生 (________)",
        targetHanzi = "师生",
        targetPinyin = "shīshēng",
        correctAnswer = "shisheng",
        keyboardKeys = listOf("s", "h", "i", "e", "n", "g", "a", "o", "u", "t", "l", "m"),
        audioToSpeak = "师生"
    ),

    Exercise(
        id = "u61_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "李 教授 很 有名。",
        targetPinyin = "Lǐ jiàoshòu hěn yǒumíng.",
        targetTranslation = "Profesor Li sangat terkenal.",
        correctAnswer = "Profesor Li sangat terkenal.",
        audioToSpeak = "李教授很有名。",
        options = listOf(
            "Profesor Li sangat terkenal.",
            "Dia sangat menyukai jurusannya sendiri.",
            "Di dalam ruang kelas sangat tenang.",
            "Hubungan guru dan murid di sekolah sangat baik."
        )
    ),

    Exercise(
        id = "u61_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "课堂 里 很 安静。",
        targetPinyin = "Kètáng lǐ hěn ānjìng.",
        targetTranslation = "Di dalam ruang kelas sangat tenang.",
        correctAnswer = "Di dalam ruang kelas sangat tenang.",
        illustrationRes = 0,
        audioToSpeak = "课堂里很安静。",
        options = listOf(
            "Di dalam ruang kelas sangat tenang.",
            "Pendidikan sangat penting.",
            "Mayoritas orang semuanya setuju.",
            "Pengajaran di sekolah ini sangat baik."
        )
    ),

    Exercise(
        id = "u61_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Profesor Li sangat terkenal.",
        targetHanzi = "李 教授 很 有名。",
        targetPinyin = "Lǐ jiàoshòu hěn yǒumíng.",
        wordChips = listOf("有名。:yǒumíng.", "李:Lǐ", "很:hěn", "教授:jiàoshòu"),
        correctAnswer = "李,教授,很,有名。",
        illustrationRes = 0,
        audioToSpeak = "李教授很有名。"
    ),

    Exercise(
        id = "u61_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam ruang kelas sangat tenang.",
        targetHanzi = "课堂 里 很 安静。",
        targetPinyin = "Kètáng lǐ hěn ānjìng.",
        wordChips = listOf("很:hěn", "里:lǐ", "课堂:Kètáng", "安静。:ānjìng."),
        correctAnswer = "课堂,里,很,安静。",
        audioToSpeak = "课堂里很安静。"
    )
)

val bab61Stage3Part2Exercises = listOf(
    Exercise(
        id = "u61_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "师生",
        targetPinyin = "shīshēng",
        targetTranslation = "Guru dan murid",
        correctAnswer = "Guru dan murid",
        audioToSpeak = "师生",
        pictureOptions = listOf(
            PictureOption("u61_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u61_s3_p2_opt1_1", "Guru dan murid", "", R.drawable.art_person_murid, true),
            PictureOption("u61_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u61_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u61_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课堂",
        targetPinyin = "kètáng",
        targetTranslation = "Ruang kelas",
        correctAnswer = "Ruang kelas",
        audioToSpeak = "课堂",
        pictureOptions = listOf(
            PictureOption("u61_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u61_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u61_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s3_p2_opt2_1", "Ruang kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u61_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教授",
        targetPinyin = "jiàoshòu",
        targetTranslation = "Profesor",
        correctAnswer = "Profesor",
        audioToSpeak = "教授",
        pictureOptions = listOf(
            PictureOption("u61_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u61_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u61_s3_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u61_s3_p2_q3_pc1_opt4", "Profesor", "", R.drawable.art_person_guru, true)
        )
    ),
    Exercise(
        id = "u61_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s3_p2_m3_1", "教授", "jiàoshòu", "Profesor"),
            MatchPairItem("u61_s3_p2_m3_2", "师生", "shīshēng", "Guru dan murid"),
            MatchPairItem("u61_s3_p2_m3_3", "课堂", "kètáng", "Ruang kelas")
        )
    ),

    Exercise(
        id = "u61_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Guru dan murid",
        sentenceWithBlank = "师生 (________)",
        targetHanzi = "师生",
        targetPinyin = "shīshēng",
        correctAnswer = "shisheng",
        keyboardKeys = listOf("s", "h", "i", "e", "n", "g", "a", "o", "u", "t", "l", "m"),
        audioToSpeak = "师生"
    ),

    Exercise(
        id = "u61_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ruang kelas",
        sentenceWithBlank = "课堂 (________)",
        targetHanzi = "课堂",
        targetPinyin = "kètáng",
        correctAnswer = "ketang",
        keyboardKeys = listOf("k", "e", "t", "a", "n", "g", "i", "o", "u", "h", "s", "l"),
        audioToSpeak = "课堂"
    ),

    Exercise(
        id = "u61_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 的 师生 关系 很 好。",
        targetPinyin = "Xuéxiào de shīshēng guānxi hěn hǎo.",
        targetTranslation = "Hubungan guru dan murid di sekolah sangat baik.",
        correctAnswer = "Hubungan guru dan murid di sekolah sangat baik.",
        audioToSpeak = "学校的师生关系很好。",
        options = listOf(
            "Hubungan guru dan murid di sekolah sangat baik.",
            "Profesor Li sangat terkenal.",
            "Di dalam ruang kelas sangat tenang.",
            "Profesor mengajar dengan sangat baik di kelas."
        )
    ),

    Exercise(
        id = "u61_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "教授 在 课堂 讲得 很 好。",
        targetPinyin = "Jiàoshòu zài kètáng jiǎngde hěn hǎo.",
        targetTranslation = "Profesor mengajar dengan sangat baik di kelas.",
        correctAnswer = "Profesor mengajar dengan sangat baik di kelas.",
        illustrationRes = 0,
        audioToSpeak = "教授在课堂讲得很好。",
        options = listOf(
            "Profesor mengajar dengan sangat baik di kelas.",
            "Mayoritas orang semuanya setuju.",
            "Pengajaran di sekolah ini sangat baik.",
            "Mayoritas mahasiswa menyukai mata kuliah ini."
        )
    ),

    Exercise(
        id = "u61_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hubungan guru dan murid di sekolah sangat baik.",
        targetHanzi = "学校 的 师生 关系 很 好。",
        targetPinyin = "Xuéxiào de shīshēng guānxi hěn hǎo.",
        wordChips = listOf("师生:shīshēng", "好。:hǎo.", "的:de", "很:hěn", "关系:guānxi", "学校:Xuéxiào"),
        correctAnswer = "学校,的,师生,关系,很,好。",
        illustrationRes = 0,
        audioToSpeak = "学校的师生关系很好。"
    ),

    Exercise(
        id = "u61_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Profesor mengajar dengan sangat baik di kelas.",
        targetHanzi = "教授 在 课堂 讲得 很 好。",
        targetPinyin = "Jiàoshòu zài kètáng jiǎngde hěn hǎo.",
        wordChips = listOf("课堂:kètáng", "很:hěn", "在:zài", "教授:Jiàoshòu", "好。:hǎo.", "讲得:jiǎngde"),
        correctAnswer = "教授,在,课堂,讲得,很,好。",
        audioToSpeak = "教授在课堂讲得很好。"
    )
)
